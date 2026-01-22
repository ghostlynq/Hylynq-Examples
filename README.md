# Hylynq Event API - Example Reference

A comprehensive reference implementation demonstrating all available events from the **Hylynq Event API**. This is a single Java file with extensive inline documentation showing every event type, method, and use case.

## Overview

**This is NOT a standalone plugin** - it's a **reference example** showing how to use Hylynq events in your own plugins.

### What's Included

One main file: **[HylynqExamplesPlugin.java](HylynqExamplesPlugin.java)** with:

- ✅ All 10 Hylynq event types with complete documentation
- ✅ Method signatures and return types in table format
- ✅ Enum value listings with descriptions
- ✅ Helper method explanations
- ✅ Practical code examples and TODO templates
- ✅ Best practices for event handling

## Event Coverage

This example demonstrates **100% of available Hylynq events as of today (more in the future)**:

1. **PlayerAuthenticatedEvent** - Player login authentication
2. **PlayerMeReceivedEvent** - Complete profile data from API
3. **StatUpdatedEvent** - Player statistics updates
4. **QuestUpdatedEvent** - Quest progress changes
5. **LeaderboardUpdatedEvent** - Rank changes
6. **DailyRewardUpdatedEvent** - Daily reward status
7. **DailyRewardReceivedEvent** - Login reward info
8. **ExperienceReceivedEvent** - XP and level-ups
9. **CustomEventTriggeredEvent** - Send cross-server events
10. **CustomEventReceivedEvent** - Receive cross-server events

## Prerequisites

Before using this example, you need:

1. **Hylynq Plugin Installed** - Download from [CurseForge](link-here)
2. **Your Hytale Plugin Project** - Created and configured
3. **Hylynq API Dependency** - Added to your build.gradle

### Step 1: Add Dependency

In your plugin's `build.gradle`:

```gradle
dependencies {
    // Your Hytale Server API dependency
    compileOnly files("$hytaleHome/install/release/package/game/latest/Server/HytaleServer.jar")
    
    // Add Hylynq API
    compileOnly files('../Hylynq/build/libs/Hylynq-0.1.0.jar')
}
```

### Step 2: Check Availability

Always check if Hylynq is installed:

```java
if (!HylynqAPI.isAvailable()) {
    LOGGER.atWarning().log("Hylynq is not installed!");
    return;
}
```

### Step 3: Subscribe to Events

Get the event bus and register listeners:

```java
HylynqEventBus eventBus = HylynqAPI.getEventBus();

eventBus.subscribe(PlayerAuthenticatedEvent.class, event -> {
    // Your code here
});
```

### Step 4: Build and Test

```bash
./gradlew build
```

## Quick Event Reference

### Player Events

| Event | Fired When | Key Methods |
|-------|-----------|-------------|
| **PlayerAuthenticatedEvent** | Player logs in | `getPlayerRef()`, `getUsername()`, `isNewPlayer()` |
| **PlayerMeReceivedEvent** | Profile fetched from API | `getRawJsonResponse()`, `extractIntValue()`, `isSuccess()` |

### Progression Events

| Event | Fired When | Key Methods |
|-------|-----------|-------------|
| **StatUpdatedEvent** | Stats change | `getStatName()`, `getDelta()`, `getCategory()` |
| **QuestUpdatedEvent** | Quest progress changes | `getQuestName()`, `getStatus()`, `isCompleted()` |
| **ExperienceReceivedEvent** | Player gains XP | `getXpGained()`, `hasLeveledUp()`, `getNewLevel()` |

### Reward Events

| Event | Fired When | Key Methods |
|-------|-----------|-------------|
| **DailyRewardUpdatedEvent** | Reward status changes | `getStatus()`, `getCurrentStreak()`, `wasClaimed()` |
| **DailyRewardReceivedEvent** | Player logs in | `canClaim()`, `getNextReward()`, `justClaimed()` |

### Competitive Events

| Event | Fired When | Key Methods |
|-------|-----------|-------------|
| **LeaderboardUpdatedEvent** | Rank changes | `getNewRank()`, `hasImproved()`, `getScore()` |

### Cross-Server Events

| Event | Fired When | Key Methods |
|-------|-----------|-------------|
| **CustomEventTriggeredEvent** | You fire an event | `getEventName()`, `getEventPayload()`, `isRegistered()` |
| **CustomEventReceivedEvent** | Event received from other server | `getEventPayload()`, `hasLocation()`, `hasPlayer()` |

**That's it!** One file with everything documented.

<div align="center">

**This is a reference example - integrate it into YOUR plugin**

</div>


