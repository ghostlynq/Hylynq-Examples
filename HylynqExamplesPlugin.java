package com.example.hylynqaddon;

import com.ghostlynq.hylynq.api.HylynqAPI;
import com.ghostlynq.hylynq.api.HylynqEventBus;
import com.ghostlynq.hylynq.api.events.*;
import com.ghostlynq.hylynq.PlayerProfile;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.PlayerRef;

import javax.annotation.Nonnull;
import java.util.UUID;

/**
 * ═══════════════════════════════════════════════════════════════════════════
 * HYLYNQ EVENT API - COMPLETE REFERENCE EXAMPLE
 * ═══════════════════════════════════════════════════════════════════════════
 * 
 * This class demonstrates ALL available events from the HylynqEventBus.
 * Use this as a reference to understand:
 * - Complete method signatures for each event
 * - All available parameters and payloads
 * - Data types and return values
 * - Proper null checking patterns
 * - Enum values and helper methods
 * 
 * Each event listener includes extensive documentation showing:
 * → All available getter methods
 * → Parameter types and descriptions
 * → Enum values where applicable
 * → Helper/utility methods
 * → Common use case examples
 * 
 * @author Hylynq Development Team
 * @version 1.0.0
 */
public class HylynqAddonPlugin extends JavaPlugin {

    private static final HytaleLogger LOGGER = HytaleLogger.forEnclosingClass();

    public HylynqAddonPlugin(@Nonnull JavaPluginInit init) {
        super(init);
    }

    @Override
    protected void setup() {

        // Check if Hylynq is available
        if (!HylynqAPI.isAvailable()) {
            LOGGER.atWarning().log("Hylynq is not installed! This plugin requires Hylynq.");
            return;
        }

        // Get the event bus
        HylynqEventBus eventBus = HylynqAPI.getEventBus();

        // Register all event listeners
        registerPlayerAuthListener(eventBus);
        registerPlayerMeReceivedListener(eventBus);
        registerStatListener(eventBus);
        registerQuestListener(eventBus);
        registerLeaderboardListener(eventBus);
        registerDailyRewardUpdatedListener(eventBus);
        registerDailyRewardReceivedListener(eventBus);
        registerExperienceReceivedListener(eventBus);
        registerCustomEventTriggeredListener(eventBus);
        registerCustomEventReceivedListener(eventBus);

    }

    /**
     * ═══════════════════════════════════════════════════════════════════════
     * EVENT 1: PlayerAuthenticatedEvent
     * ═══════════════════════════════════════════════════════════════════════
     * FIRED: When a player successfully authenticates with the Hylynq backend
     * 
     * AVAILABLE METHODS:
     * ┌─────────────────────────────┬──────────────────┬────────────────────────────────┐
     * │ Method │ Return Type │ Description │
     * ├─────────────────────────────┼──────────────────┼────────────────────────────────┤
     * │ getPlayerRef() │ PlayerRef │ Hytale player reference │
     * │ getPlayerUuid() │ UUID │ Player's unique identifier │
     * │ getUsername() │ String │ Player's username │
     * │ getProfile() │ PlayerProfile │ Hylynq profile with data │
     * │ isNewPlayer() │ boolean │ First time connecting? │
     * └─────────────────────────────┴──────────────────┴────────────────────────────────┘
     * 
     * USE CASES:
     * - Welcome messages for authenticated players
     * - First-time player setup (tutorials, starter items)
     * - Permission grants based on authentication
     * - Profile data synchronization
     */
    private void registerPlayerAuthListener(HylynqEventBus eventBus) {
        eventBus.subscribe(PlayerAuthenticatedEvent.class, event -> {

            // ACCESS: Hytale's PlayerRef object for the authenticated player
            PlayerRef playerRef = event.getPlayerRef();

            // ACCESS: Player's UUID (java.util.UUID)
            UUID playerUuid = event.getPlayerUuid();

            // ACCESS: Player's username (String)
            String username = event.getUsername();

            // ACCESS: Hylynq PlayerProfile object containing backend data
            // Contains: level, experience, stats, achievements, etc.
            PlayerProfile profile = event.getProfile();

            // ACCESS: Check if this is the player's first time connecting (boolean)
            boolean isNewPlayer = event.isNewPlayer();

            // EXAMPLE: Handle new player setup
            if (isNewPlayer) {
                // TODO: Send welcome message
                // TODO: Grant starter items
                // TODO: Begin tutorial sequence
                // TODO: Set default permissions
            }

            // EXAMPLE: Handle returning player
            else {
                // TODO: Send "welcome back" message
                // TODO: Check for missed rewards
                // TODO: Display achievements since last login
            }
        });
    }

    /**
     * ═══════════════════════════════════════════════════════════════════════
     * EVENT 2: PlayerMeReceivedEvent
     * ═══════════════════════════════════════════════════════════════════════
     * FIRED: When complete player profile data is fetched from /me endpoint
     * 
     * AVAILABLE METHODS:
     * ┌─────────────────────────────┬──────────────────┬────────────────────────────────┐
     * │ Method │ Return Type │ Description │
     * ├─────────────────────────────┼──────────────────┼────────────────────────────────┤
     * │ getPlayerUuid() │ UUID │ Player's unique identifier │
     * │ getRawJsonResponse() │ String (nullable)│ Raw JSON from /me endpoint │
     * │ isSuccess() │ boolean │ Did fetch succeed? │
     * │ extractIntValue(key) │ int │ Extract int from JSON │
     * │ extractStringValue(key) │ String (nullable)│ Extract string from JSON │
     * └─────────────────────────────┴──────────────────┴────────────────────────────────┘
     * 
     * JSON RESPONSE CONTAINS:
     * - Player profile (username, level, experience_points, etc.)
     * - All statistics (blocks_mined, kills, deaths, etc.)
     * - Active auctions
     * - Quest data (active, completed, failed)
     * - Achievements
     * - Server information
     * 
     * USE CASES:
     * - Display complete player profile UI
     * - Parse custom statistics
     * - Check achievement progress
     * - Access quest status
     */
    private void registerPlayerMeReceivedListener(HylynqEventBus eventBus) {
        eventBus.subscribe(PlayerMeReceivedEvent.class, event -> {

            // ACCESS: Player's UUID
            UUID playerUuid = event.getPlayerUuid();

            // ACCESS: Raw JSON response from /me endpoint (String, may be null if request
            // failed)
            String rawJsonResponse = event.getRawJsonResponse();

            // ACCESS: Helper method - check if request was successful (boolean)
            boolean isSuccess = event.isSuccess();

            if (isSuccess) {

                // HELPER METHODS: Extract common values from JSON
                // These methods handle null checks and parse errors automatically

                // Extract integer values (returns 0 if not found)
                int level = event.extractIntValue("level");
                int experiencePoints = event.extractIntValue("experience_points");
                int blocksMined = event.extractIntValue("blocks_mined");

                // Extract string values (returns null if not found)
                String username = event.extractStringValue("username");
                String profileStatus = event.extractStringValue("status");

                // EXAMPLE: Access player reference for interaction
                PlayerRef player = Universe.get().getPlayer(playerUuid);
                if (player != null) {
                    // TODO: Display profile stats to player
                    // TODO: Show level and XP progress
                }

                // EXAMPLE: Parse raw JSON for complex data
                if (rawJsonResponse != null) {
                    // Check for specific data sections
                    if (rawJsonResponse.contains("\"achievements\"")) {
                        // TODO: Parse achievements array
                        // TODO: Show achievement progress
                    }

                    if (rawJsonResponse.contains("\"quests\"")) {
                        // TODO: Parse active quests
                        // TODO: Display quest UI
                    }

                    if (rawJsonResponse.contains("\"auctions\"")) {
                        // TODO: Parse auction data
                        // TODO: Show auction notifications
                    }
                }
            } else {
                // Failed to fetch profile data
                // TODO: Handle error, retry, or use cached data
            }
        });
    }

    /**
     * ═══════════════════════════════════════════════════════════════════════
     * EVENT 3: StatUpdatedEvent
     * ═══════════════════════════════════════════════════════════════════════
     * FIRED: When a player's statistic is updated and synced with backend
     * 
     * AVAILABLE METHODS:
     * ┌─────────────────────────────┬──────────────────┬────────────────────────────────┐
     * │ Method │ Return Type │ Description │
     * ├─────────────────────────────┼──────────────────┼────────────────────────────────┤
     * │ getPlayerUuid() │ UUID │ Player's unique identifier │
     * │ getStatName() │ String │ Stat name (e.g. blocks_mined) │
     * │ getOldValue() │ long │ Previous stat value │
     * │ getNewValue() │ long │ Updated stat value │
     * │ getDelta() │ long │ Change amount (new - old) │
     * │ getCategory() │ String │ Category (mining, combat, etc) │
     * └─────────────────────────────┴──────────────────┴────────────────────────────────┘
     * 
     * COMMON STAT NAMES:
     * - blocks_mined, blocks_placed, blocks_broken
     * - kills, deaths, player_kills, mob_kills
     * - damage_dealt, damage_taken
     * - distance_walked, distance_sprinted, distance_flown
     * - items_crafted, items_used
     * - time_played
     * 
     * USE CASES:
     * - Milestone rewards (every 1000 blocks mined)
     * - Stat-based achievements
     * - Kill streak tracking
     * - Progress notifications
     */
    private void registerStatListener(HylynqEventBus eventBus) {
        eventBus.subscribe(StatUpdatedEvent.class, event -> {

            // ACCESS: Player's UUID
            UUID playerUuid = event.getPlayerUuid();

            // ACCESS: Name of the stat that changed (String)
            // Examples: "blocks_mined", "kills", "deaths", "distance_walked"
            String statName = event.getStatName();

            // ACCESS: Previous value of the stat (long)
            long oldValue = event.getOldValue();

            // ACCESS: New/current value of the stat (long)
            long newValue = event.getNewValue();

            // ACCESS: Calculated difference between old and new (long)
            // Positive = increased, Negative = decreased (though stats rarely decrease)
            long delta = event.getDelta();

            // ACCESS: Category classification of the stat (String)
            // Examples: "mining", "combat", "social", "exploration", "crafting"
            String category = event.getCategory();

            // EXAMPLE: Check for milestone values
            if (statName.equals("blocks_mined")) {
                if (newValue % 1000 == 0) {
                    // TODO: Grant mining milestone reward
                }
            }

            // EXAMPLE: Track kill streaks
            if (statName.equals("kills") && delta >= 5) {
                // TODO: Announce killing spree
                // TODO: Grant bonus rewards
            }

            // EXAMPLE: Send notification to player
            PlayerRef player = Universe.get().getPlayer(playerUuid);
            if (player != null) {
                // TODO: Display stat update message
                // TODO: Play sound effect for milestones
            }
        });
    }

    /**
     * ═══════════════════════════════════════════════════════════════════════
     * EVENT 4: QuestUpdatedEvent
     * ═══════════════════════════════════════════════════════════════════════
     * FIRED: When quest status or progress changes
     * 
     * AVAILABLE METHODS:
     * ┌─────────────────────────────┬──────────────────┬────────────────────────────────┐
     * │ Method │ Return Type │ Description │
     * ├─────────────────────────────┼──────────────────┼────────────────────────────────┤
     * │ getPlayerUuid() │ UUID │ Player's unique identifier │
     * │ getQuestId() │ String │ Unique quest identifier │
     * │ getQuestName() │ String │ Display name of quest │
     * │ getStatus() │ QuestStatus │ Current status (enum) │
     * │ getProgress() │ int │ Current progress value │
     * │ getMaxProgress() │ int │ Maximum progress (goal) │
     * │ isCompleted() │ boolean │ Is quest completed? │
     * │ getCompletionPercentage() │ double │ Progress percentage (0-100) │
     * │ getRewardDescription() │ String (nullable)│ Description of reward │
     * └─────────────────────────────┴──────────────────┴────────────────────────────────┘
     * 
     * QuestStatus ENUM VALUES:
     * ┌─────────────────┬─────────────────────────────────────────────────────┐
     * │ STARTED │ Quest just started │
     * │ IN_PROGRESS │ Quest is active, player making progress │
     * │ COMPLETED │ Quest finished successfully │
     * │ FAILED │ Quest failed (time limit, death, etc.) │
     * │ ABANDONED │ Quest abandoned by player │
     * └─────────────────┴─────────────────────────────────────────────────────┘
     * 
     * USE CASES:
     * - Quest completion effects (fireworks, sounds, titles)
     * - Progress bar UI updates
     * - Quest notifications
     * - Reward distribution
     */
    private void registerQuestListener(HylynqEventBus eventBus) {
        eventBus.subscribe(QuestUpdatedEvent.class, event -> {

            // ACCESS: Player's UUID
            UUID playerUuid = event.getPlayerUuid();

            // ACCESS: Unique quest identifier (String)
            String questId = event.getQuestId();

            // ACCESS: Quest display name (String)
            String questName = event.getQuestName();

            // ACCESS: Quest status (QuestStatus enum)
            // Possible values: STARTED, IN_PROGRESS, COMPLETED, FAILED, ABANDONED
            QuestUpdatedEvent.QuestStatus status = event.getStatus();

            // ACCESS: Current progress value (int)
            int progress = event.getProgress();

            // ACCESS: Maximum progress value / goal (int)
            int maxProgress = event.getMaxProgress();

            // ACCESS: Helper - is quest completed? (boolean)
            boolean isCompleted = event.isCompleted();

            // ACCESS: Completion percentage (double, 0.0 to 100.0)
            double completionPercentage = event.getCompletionPercentage();

            // ACCESS: Reward description text (String, may be null)
            String rewardDescription = event.getRewardDescription();

            // EXAMPLE: Handle quest completion
            if (isCompleted) {
                // TODO: Spawn fireworks
                // TODO: Play completion sound
                // TODO: Grant rewards (items, xp, currency)
                // TODO: Unlock next quest in chain

                if (rewardDescription != null) {
                    // TODO: Display reward description to player
                }
            }

            // EXAMPLE: Update progress UI for active quests
            else if (status == QuestUpdatedEvent.QuestStatus.IN_PROGRESS) {
                // TODO: Update progress bar: progress / maxProgress
                // TODO: Show percentage: completionPercentage
                // TODO: Send progress notification
            }

            // EXAMPLE: Handle quest failure
            else if (status == QuestUpdatedEvent.QuestStatus.FAILED) {
                // TODO: Send failure message
                // TODO: Offer quest retry option
            }
        });
    }

    /**
     * ═══════════════════════════════════════════════════════════════════════
     * EVENT 5: LeaderboardUpdatedEvent
     * ═══════════════════════════════════════════════════════════════════════
     * FIRED: When player's leaderboard position/rank changes
     * 
     * AVAILABLE METHODS:
     * ┌─────────────────────────────┬──────────────────┬────────────────────────────────┐
     * │ Method │ Return Type │ Description │
     * ├─────────────────────────────┼──────────────────┼────────────────────────────────┤
     * │ getPlayerUuid() │ UUID │ Player's unique identifier │
     * │ getLeaderboardId() │ String │ Unique leaderboard ID │
     * │ getLeaderboardName() │ String │ Display name │
     * │ getType() │ LeaderboardType │ Type enum (GLOBAL, WEEKLY...) │
     * │ getOldRank() │ int │ Previous rank (0 if unranked) │
     * │ getNewRank() │ int │ Current rank │
     * │ getScore() │ long │ Player's score value │
     * │ getCategory() │ String (nullable)│ Category (mining, combat...) │
     * │ hasImproved() │ boolean │ Did rank improve? │
     * │ getRankChange() │ int │ Rank difference (old - new) │
     * └─────────────────────────────┴──────────────────┴────────────────────────────────┘
     * 
     * LeaderboardType ENUM VALUES:
     * ┌─────────────────┬─────────────────────────────────────────────────────┐
     * │ GLOBAL │ All-time global leaderboard │
     * │ WEEKLY │ Weekly leaderboard (resets weekly) │
     * │ MONTHLY │ Monthly leaderboard (resets monthly) │
     * │ SEASON │ Seasonal leaderboard │
     * │ CATEGORY │ Category-specific leaderboard │
     * └─────────────────┴─────────────────────────────────────────────────────┘
     * 
     * RANK NOTES:
     * - Lower rank number = better position (Rank 1 is first place)
     * - oldRank = 0 means player was not previously ranked
     * - hasImproved() returns true if newRank < oldRank (or first time ranking)
     * 
     * USE CASES:
     * - Top player announcements
     * - Rank improvement celebrations
     * - Rank-based rewards
     * - Leaderboard position titles
     */
    private void registerLeaderboardListener(HylynqEventBus eventBus) {
        eventBus.subscribe(LeaderboardUpdatedEvent.class, event -> {

            // ACCESS: Player's UUID
            UUID playerUuid = event.getPlayerUuid();

            // ACCESS: Leaderboard unique identifier (String)
            String leaderboardId = event.getLeaderboardId();

            // ACCESS: Leaderboard display name (String)
            String leaderboardName = event.getLeaderboardName();

            // ACCESS: Leaderboard type (LeaderboardType enum)
            // Possible values: GLOBAL, WEEKLY, MONTHLY, SEASON, CATEGORY
            LeaderboardUpdatedEvent.LeaderboardType type = event.getType();

            // ACCESS: Previous rank (int, 0 if player was not previously ranked)
            int oldRank = event.getOldRank();

            // ACCESS: Current/new rank (int, lower number = better position)
            int newRank = event.getNewRank();

            // ACCESS: Player's score on this leaderboard (long)
            long score = event.getScore();

            // ACCESS: Category classification (String, may be null)
            // Examples: "mining", "combat", "building", etc.
            String category = event.getCategory();

            // ACCESS: Helper - did rank improve? (boolean)
            // Returns true if newRank < oldRank, or if this is first time ranking
            boolean hasImproved = event.hasImproved();

            // ACCESS: Calculated rank change (int)
            // Positive = improved, Negative = worsened, 0 = no change or first rank
            int rankChange = event.getRankChange();

            // EXAMPLE: Celebrate top 3 rankings
            if (hasImproved && newRank <= 3) {
                // TODO: Broadcast achievement to server
                // TODO: Grant special title (e.g., "Champion", "Master")
                // TODO: Play special effects (fireworks, particles)
                // TODO: Add leaderboard crown cosmetic
            }

            // EXAMPLE: Announce significant rank improvements
            else if (hasImproved && rankChange >= 10) {
                // TODO: Send congratulatory message
                // TODO: Grant rank improvement reward
            }

            // EXAMPLE: Handle rank loss
            else if (!hasImproved && rankChange < 0) {
                // TODO: Send notification about rank drop
                // TODO: Motivate player to improve
            }
        });
    }

    /**
     * ═══════════════════════════════════════════════════════════════════════
     * EVENT 6: DailyRewardUpdatedEvent
     * ═══════════════════════════════════════════════════════════════════════
     * FIRED: When daily reward status changes (claimed, bonus earned, etc.)
     * 
     * AVAILABLE METHODS:
     * ┌─────────────────────────────┬──────────────────┬────────────────────────────────┐
     * │ Method │ Return Type │ Description │
     * ├─────────────────────────────┼──────────────────┼────────────────────────────────┤
     * │ getPlayerUuid() │ UUID │ Player's unique identifier │
     * │ getStatus() │ RewardStatus │ Status enum │
     * │ getCurrentStreak() │ int │ Current login streak │
     * │ getMaxStreak() │ int │ Maximum streak achieved │
     * │ getRewardType() │ String (nullable)│ Type (coins, xp, item) │
     * │ getRewardAmount() │ int │ Amount of reward │
     * │ isBonusReward() │ boolean │ Is this a bonus reward? │
     * │ wasClaimed() │ boolean │ Was reward just claimed? │
     * │ isNewStreakRecord() │ boolean │ New personal best streak? │
     * └─────────────────────────────┴──────────────────┴────────────────────────────────┘
     * 
     * RewardStatus ENUM VALUES:
     * ┌─────────────────┬─────────────────────────────────────────────────────┐
     * │ AVAILABLE │ Reward is ready to be claimed │
     * │ CLAIMED │ Reward was just claimed │
     * │ STREAK_BONUS │ Bonus reward earned from streak │
     * │ EXPIRED │ Reward expired (player missed a day) │
     * └─────────────────┴─────────────────────────────────────────────────────┘
     * 
     * USE CASES:
     * - Reward claim notifications
     * - Streak milestone celebrations
     * - Bonus reward effects
     * - Streak loss warnings
     */
    private void registerDailyRewardUpdatedListener(HylynqEventBus eventBus) {
        eventBus.subscribe(DailyRewardUpdatedEvent.class, event -> {

            // ACCESS: Player's UUID
            UUID playerUuid = event.getPlayerUuid();

            // ACCESS: Reward status (RewardStatus enum)
            // Possible values: AVAILABLE, CLAIMED, STREAK_BONUS, EXPIRED
            DailyRewardUpdatedEvent.RewardStatus status = event.getStatus();

            // ACCESS: Current login streak count (int)
            int currentStreak = event.getCurrentStreak();

            // ACCESS: Maximum streak ever achieved (int)
            int maxStreak = event.getMaxStreak();

            // ACCESS: Reward type identifier (String, may be null)
            // Examples: "coins", "xp", "item", "currency"
            String rewardType = event.getRewardType();

            // ACCESS: Reward amount/quantity (int)
            int rewardAmount = event.getRewardAmount();

            // ACCESS: Is this a bonus/streak reward? (boolean)
            boolean isBonusReward = event.isBonusReward();

            // ACCESS: Helper - was reward just claimed? (boolean)
            // Returns true if status is CLAIMED or STREAK_BONUS
            boolean wasClaimed = event.wasClaimed();

            // ACCESS: Helper - is this a new streak record? (boolean)
            // Returns true if currentStreak > 0 and currentStreak == maxStreak
            boolean isNewStreakRecord = event.isNewStreakRecord();

            // EXAMPLE: Celebrate new streak records
            if (isNewStreakRecord) {
                // TODO: Display streak record notification
                // TODO: Play celebration effects

                // Check for weekly milestones (7, 14, 21 days, etc.)
                if (currentStreak % 7 == 0) {
                    // TODO: Grant special weekly bonus
                    // TODO: Unlock special cosmetics
                }
            }

            // EXAMPLE: Handle reward claims
            if (wasClaimed) {
                if (isBonusReward) {
                    // TODO: Display bonus reward notification with extra flair
                    // TODO: Play special bonus effects
                } else {
                    // TODO: Display standard reward notification
                }

                // TODO: Update player's inventory/balance
                // TODO: Save reward history
            }

            // EXAMPLE: Handle expired rewards
            if (status == DailyRewardUpdatedEvent.RewardStatus.EXPIRED) {
                // TODO: Notify player about lost streak
                // TODO: Reset streak counter
                // TODO: Send encouraging message
            }
        });
    }

    /**
     * ═══════════════════════════════════════════════════════════════════════
     * EVENT 7: DailyRewardReceivedEvent
     * ═══════════════════════════════════════════════════════════════════════
     * FIRED: When player logs in and receives reward information (NOT on claim)
     * 
     * AVAILABLE METHODS:
     * ┌─────────────────────────────┬──────────────────┬────────────────────────────────┐
     * │ Method │ Return Type │ Description │
     * ├─────────────────────────────┼──────────────────┼────────────────────────────────┤
     * │ getPlayerUuid() │ UUID │ Player's unique identifier │
     * │ canClaim() │ boolean │ Can player claim today? │
     * │ justClaimed() │ boolean │ Was auto-claimed on login? │
     * │ getCurrentStreak() │ int │ Current login streak │
     * │ getNextRewardDay() │ int │ Next reward day (1-based) │
     * │ getTotalDays() │ int │ Total days in reward cycle │
     * │ getNextReward() │ RewardDetails │ Next reward details (nullable) │
     * │ getClaimedReward() │ RewardDetails │ Claimed reward (nullable) │
     * └─────────────────────────────┴──────────────────┴────────────────────────────────┘
     * 
     * RewardDetails CLASS METHODS:
     * ┌─────────────────────────────┬──────────────────┬────────────────────────────────┐
     * │ Method │ Return Type │ Description │
     * ├─────────────────────────────┼──────────────────┼────────────────────────────────┤
     * │ getDayNumber() │ int │ Day number in cycle │
     * │ getItemId() │ String │ Item identifier │
     * │ getItemQuantity() │ int │ Quantity of item │
     * │ getDisplayName() │ String │ Display name │
     * │ getDescription() │ String │ Description text │
     * └─────────────────────────────┴──────────────────┴────────────────────────────────┘
     * 
     * USE CASES:
     * - Display reward UI on login
     * - Show available rewards
     * - Notify about streak status
     * - Display reward calendar
     */
    private void registerDailyRewardReceivedListener(HylynqEventBus eventBus) {
        eventBus.subscribe(DailyRewardReceivedEvent.class, event -> {

            // ACCESS: Player's UUID
            UUID playerUuid = event.getPlayerUuid();

            // ACCESS: Can player claim their reward today? (boolean)
            boolean canClaim = event.canClaim();

            // ACCESS: Was reward automatically claimed on login? (boolean)
            boolean justClaimed = event.justClaimed();

            // ACCESS: Current login streak count (int)
            int currentStreak = event.getCurrentStreak();

            // ACCESS: Next reward day number (int, 1-based)
            int nextRewardDay = event.getNextRewardDay();

            // ACCESS: Total number of days in the reward cycle (int)
            int totalDays = event.getTotalDays();

            // ACCESS: Details about the next available reward (RewardDetails, may be null)
            DailyRewardReceivedEvent.RewardDetails nextReward = event.getNextReward();

            // ACCESS: Details about the reward that was just claimed (RewardDetails, may be
            // null)
            // Only available when justClaimed() returns true
            DailyRewardReceivedEvent.RewardDetails claimedReward = event.getClaimedReward();

            // EXAMPLE: Show reward availability UI
            if (canClaim && nextReward != null) {
                // Parse reward details
                int dayNumber = nextReward.getDayNumber();
                String itemId = nextReward.getItemId();
                int itemQuantity = nextReward.getItemQuantity();
                String displayName = nextReward.getDisplayName();
                String description = nextReward.getDescription();

                // TODO: Display reward UI with details
                // TODO: Show "Claim Reward" button
                // TODO: Display streak counter
                // TODO: Show reward calendar progress
            }

            // EXAMPLE: Handle auto-claimed rewards
            else if (justClaimed && claimedReward != null) {
                // Parse claimed reward details
                String itemId = claimedReward.getItemId();
                int quantity = claimedReward.getItemQuantity();
                String displayName = claimedReward.getDisplayName();

                // TODO: Display "Reward Claimed" notification
                // TODO: Show what was received
                // TODO: Give item to player
            }

            // EXAMPLE: Show already claimed status
            else if (!canClaim) {
                // TODO: Display "Come back tomorrow" message
                // TODO: Show time until next reward
            }

            // EXAMPLE: Celebrate streak milestones
            if (currentStreak > 0 && currentStreak % 7 == 0) {
                // TODO: Display weekly streak celebration
            }
        });
    }

    /**
     * ═══════════════════════════════════════════════════════════════════════
     * EVENT 8: ExperienceReceivedEvent
     * ═══════════════════════════════════════════════════════════════════════
     * FIRED: When player gains experience points and potentially levels up
     * 
     * AVAILABLE METHODS:
     * ┌─────────────────────────────┬──────────────────┬────────────────────────────────┐
     * │ Method │ Return Type │ Description │
     * ├─────────────────────────────┼──────────────────┼────────────────────────────────┤
     * │ getPlayerUuid() │ UUID │ Player's unique identifier │
     * │ getXpGained() │ int │ XP gained in this event │
     * │ getOldXP() │ int │ XP before gain │
     * │ getNewXP() │ int │ XP after gain │
     * │ getOldLevel() │ int │ Level before gain │
     * │ getNewLevel() │ int │ Level after gain │
     * │ hasLeveledUp() │ boolean │ Did player level up? │
     * │ getCurrentProgress() │ ProgressDetails │ Progress toward next level │
     * │ getMaxLevel() │ int │ Server maximum level │
     * └─────────────────────────────┴──────────────────┴────────────────────────────────┘
     * 
     * ProgressDetails CLASS METHODS:
     * ┌─────────────────────────────┬──────────────────┬────────────────────────────────┐
     * │ Method │ Return Type │ Description │
     * ├─────────────────────────────┼──────────────────┼────────────────────────────────┤
     * │ getXpIntoLevel() │ int │ XP earned toward next level │
     * │ getXpRequiredForNext() │ int │ XP required for next level │
     * │ getProgressPercentage() │ double │ Progress percentage (0-100) │
     * └─────────────────────────────┴──────────────────┴────────────────────────────────┘
     * 
     * USE CASES:
     * - Level-up effects (fireworks, sounds, titles)
     * - XP progress bars
     * - Level-based rewards
     * - Milestone level bonuses
     */
    private void registerExperienceReceivedListener(HylynqEventBus eventBus) {
        eventBus.subscribe(ExperienceReceivedEvent.class, event -> {

            // ACCESS: Player's UUID
            UUID playerUuid = event.getPlayerUuid();

            // ACCESS: Amount of XP gained in this event (int)
            int xpGained = event.getXpGained();

            // ACCESS: Player's XP before this gain (int)
            int oldXP = event.getOldXP();

            // ACCESS: Player's XP after this gain (int)
            int newXP = event.getNewXP();

            // ACCESS: Player's level before this XP gain (int)
            int oldLevel = event.getOldLevel();

            // ACCESS: Player's level after this XP gain (int)
            int newLevel = event.getNewLevel();

            // ACCESS: Did the player level up from this XP gain? (boolean)
            boolean hasLeveledUp = event.hasLeveledUp();

            // ACCESS: Progress details toward the next level (ProgressDetails, may be null)
            ExperienceReceivedEvent.ProgressDetails currentProgress = event.getCurrentProgress();

            // ACCESS: Maximum level configured for this server (int)
            int maxLevel = event.getMaxLevel();

            // EXAMPLE: Handle level-up
            if (hasLeveledUp) {
                // TODO: Spawn fireworks at player location
                // TODO: Play level-up sound effect
                // TODO: Display level-up title/actionbar
                // TODO: Grant level-up rewards

                // Check for milestone levels (every 10 levels)
                if (newLevel % 10 == 0) {
                    // TODO: Grant special milestone rewards
                    // TODO: Unlock new features/areas
                    // TODO: Play special effects
                }

                // Check if player reached max level
                if (newLevel == maxLevel) {
                    // TODO: Display max level achievement
                    // TODO: Grant max level rewards
                    // TODO: Broadcast to server
                }

                // Warn if close to max level
                else if (maxLevel - newLevel <= 5) {
                    // TODO: Display "approaching max level" message
                }
            }

            // EXAMPLE: Update progress UI
            if (currentProgress != null) {
                // Parse progress details
                int xpIntoLevel = currentProgress.getXpIntoLevel();
                int xpRequiredForNext = currentProgress.getXpRequiredForNext();
                double progressPercentage = currentProgress.getProgressPercentage();

                // TODO: Update progress bar UI
                // TODO: Display: xpIntoLevel / xpRequiredForNext
                // TODO: Show percentage: progressPercentage
            }
        });
    }

    /**
     * ═══════════════════════════════════════════════════════════════════════
     * EVENT 9: CustomEventTriggeredEvent (OUTGOING)
     * ═══════════════════════════════════════════════════════════════════════
     * USAGE: Fire this event to send custom events to other servers via Hylynq
     * 
     * CONSTRUCTOR SIGNATURES:
     * 
     * 1. Minimal (event name + payload only):
     * new CustomEventTriggeredEvent(String eventName, String eventPayload)
     * 
     * 2. With player data:
     * new CustomEventTriggeredEvent(String eventName, String eventPayload,
     * UUID playerUuid)
     * 
     * 3. Full with location:
     * new CustomEventTriggeredEvent(String eventName, String eventPayload,
     * UUID playerUuid, Double x, Double y,
     * Double z, String worldName)
     * 
     * AVAILABLE METHODS:
     * ┌─────────────────────────────┬──────────────────┬────────────────────────────────┐
     * │ Method │ Return Type │ Description │
     * ├─────────────────────────────┼──────────────────┼────────────────────────────────┤
     * │ getEventName() │ String │ Name of custom event │
     * │ getEventPayload() │ String │ JSON payload data │
     * │ getPlayerUuid() │ UUID (nullable) │ Associated player UUID │
     * │ getLocationX/Y/Z() │ Double (nullable)│ Event coordinates │
     * │ getWorldName() │ String (nullable)│ World/dimension name │
     * │ isRegistered() │ boolean │ Successfully registered? │
     * │ hasLocation() │ boolean │ Has location data? │
     * └─────────────────────────────┴──────────────────┴────────────────────────────────┘
     * 
     * HOW TO FIRE CUSTOM EVENTS:
     * 
     * 1. Create JSON payload with your custom data
     * 2. Create CustomEventTriggeredEvent instance
     * 3. Fire the event using HylynqAPI.getEventBus().fire(event)
     * 4. Check event.isRegistered() to confirm success
     * 5. Other servers will receive it via CustomEventReceivedEvent
     * 
     * USE CASES:
     * - Cross-server boss defeats
     * - Global announcements
     * - Server-wide events
     * - Cross-server player interactions
     */
    private void registerCustomEventTriggeredListener(HylynqEventBus eventBus) {

        // This event type is typically FIRED by your plugin, not subscribed to
        // However, you can subscribe to it to track what events your server sends

        eventBus.subscribe(CustomEventTriggeredEvent.class, event -> {

            // ACCESS: Custom event name (String)
            String eventName = event.getEventName();

            // ACCESS: JSON payload containing event data (String)
            String eventPayload = event.getEventPayload();

            // ACCESS: Associated player UUID if event is player-related (UUID, may be null)
            UUID playerUuid = event.getPlayerUuid();

            // ACCESS: Event location coordinates (Double, may be null)
            Double locationX = event.getLocationX();
            Double locationY = event.getLocationY();
            Double locationZ = event.getLocationZ();

            // ACCESS: World/dimension name where event occurred (String, may be null)
            String worldName = event.getWorldName();

            // ACCESS: Helper - was event successfully registered with backend? (boolean)
            boolean isRegistered = event.isRegistered();

            // ACCESS: Helper - does event have location data? (boolean)
            boolean hasLocation = event.hasLocation();

            // EXAMPLE: Track sent events
            if (isRegistered) {
                // TODO: Log successful event transmission
                // TODO: Update analytics
            }
        });

        // ───────────────────────────────────────────────────────────────────
        // EXAMPLE: How to fire a custom event
        // ───────────────────────────────────────────────────────────────────
        // This demonstrates HOW to create and fire custom events

        // Step 1: Create JSON payload
        JsonObject payload = new JsonObject();
        payload.addProperty("message", "Example custom event");
        payload.addProperty("timestamp", System.currentTimeMillis());
        payload.addProperty("severity", "info");

        // Step 2: Create the event (choose appropriate constructor)
        CustomEventTriggeredEvent customEvent = new CustomEventTriggeredEvent(
                "example_event", // Event name
                payload.toString() // JSON payload
        );

        // Step 3: Fire the event
        // eventBus.fire(customEvent);

        // Step 4: Check if registered
        // if (customEvent.isRegistered()) {
        // // Event was successfully sent to backend
        // }
    }

    /**
     * ═══════════════════════════════════════════════════════════════════════
     * EVENT 10: CustomEventReceivedEvent (INCOMING)
     * ═══════════════════════════════════════════════════════════════════════
     * FIRED: When custom events from OTHER servers are received from backend
     * 
     * NOTE: Events created by the same server are automatically filtered out.
     * You will only receive events triggered by OTHER servers.
     * 
     * AVAILABLE METHODS:
     * ┌─────────────────────────────┬──────────────────┬────────────────────────────────┐
     * │ Method │ Return Type │ Description │
     * ├─────────────────────────────┼──────────────────┼────────────────────────────────┤
     * │ getEventId() │ String │ Unique event instance ID │
     * │ getCustomEventId() │ String │ Custom event definition ID │
     * │ getEventName() │ String │ Name of custom event │
     * │ getEventPayload() │ String │ JSON payload data │
     * │ getPlayerUuid() │ UUID (nullable) │ Associated player UUID │
     * │ getLocationX/Y/Z() │ Double (nullable)│ Event coordinates │
     * │ getWorldName() │ String (nullable)│ World/dimension name │
     * │ getCustomIcon() │ String (nullable)│ Icon identifier │
     * │ getEventDescription() │ String (nullable)│ Event description │
     * │ getCreatedAt() │ long │ Creation timestamp (millis) │
     * │ hasLocation() │ boolean │ Has location data? │
     * │ hasPlayer() │ boolean │ Has player data? │
     * └─────────────────────────────┴──────────────────┴────────────────────────────────┘
     * 
     * USE CASES:
     * - React to cross-server events
     * - Broadcast messages from other servers
     * - Synchronize global game state
     * - Track cross-server achievements
     */
    private void registerCustomEventReceivedListener(HylynqEventBus eventBus) {
        eventBus.subscribe(CustomEventReceivedEvent.class, event -> {
            
            // ACCESS: Unique event instance identifier (String)
            String eventId = event.getEventId();

            // ACCESS: Custom event definition identifier (String)
            String customEventId = event.getCustomEventId();

            // ACCESS: Name of the custom event (String)
            String eventName = event.getEventName();

            // ACCESS: JSON payload containing event data (String)
            String eventPayload = event.getEventPayload();

            // ACCESS: Associated player UUID if event is player-related (UUID, may be null)
            UUID playerUuid = event.getPlayerUuid();

            // ACCESS: Event location coordinates (Double, may be null)
            Double locationX = event.getLocationX();
            Double locationY = event.getLocationY();
            Double locationZ = event.getLocationZ();

            // ACCESS: World/dimension name where event occurred (String, may be null)
            String worldName = event.getWorldName();

            // ACCESS: Custom icon identifier for this event (String, may be null)
            String customIcon = event.getCustomIcon();

            // ACCESS: Description from the event definition (String, may be null)
            String eventDescription = event.getEventDescription();

            // ACCESS: When this event was created - Unix timestamp in milliseconds (long)
            long createdAt = event.getCreatedAt();

            // ACCESS: Helper - does event have location data? (boolean)
            boolean hasLocation = event.hasLocation();

            // ACCESS: Helper - does event have player data? (boolean)
            boolean hasPlayer = event.hasPlayer();

            // EXAMPLE: Parse and handle specific event types
            if (eventName.equals("boss_defeated")) {
                // Parse the JSON payload
                JsonObject payload = JsonParser.parseString(eventPayload).getAsJsonObject();
                String bossName = payload.get("bossName").getAsString();
                int damage = payload.get("damage").getAsInt();

                // TODO: Broadcast to all players on this server
                // TODO: Grant cross-server achievement
                // TODO: Display boss defeat notification
            }

            else if (eventName.equals("auction_sold")) {
                // TODO: Handle auction sold notification
                // TODO: Notify relevant players
            }

            else if (eventName.equals("global_announcement")) {
                // TODO: Display announcement to all players
                // TODO: Play notification sound
            }

            // EXAMPLE: Use location data if available
            if (hasLocation) {
                // TODO: Show event marker on map
                // TODO: Teleport players to location
            }

            // EXAMPLE: Use player data if available
            if (hasPlayer) {
                // TODO: Check if player is online on this server
                // TODO: Send notification to specific player
            }
        });
    }
}
