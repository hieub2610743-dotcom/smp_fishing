package com.smp.fishing.model;

import java.util.UUID;

public class FishingSessionStart {
    public UUID sessionId;
    public long seed;
    public int tier;
    public int passScore;
    public int minStageScore;
    public boolean hasLandStep;
    public int landRounds;
    public float barHeight;
    public int slackCharges;
    public int brakeCharges;
    public BossMechanic bossMechanic = BossMechanic.NONE;
    public FishBehavior behavior = FishBehavior.MIXED;
    public float maxTimeSec;
    public float htCapPct;
    public String shadowTitle;
    public int luckLevel;
    public float shrinkMul = 1.0f;
    public float currentMul = 1.0f;
    public float freezeMul = 1.0f;
    public float reverseMul = 1.0f;
    public float decoyMul = 1.0f;
    public float darkMul = 1.0f;
    public float viewMul = 1.0f;
    public float driftMul = 1.0f;
    public float samsaraPenalty = 0.40f;
    public float fishSpeedMul = 1.0f;
    public boolean fakeBitesEnabled = true;
    public boolean loseFishOnStage1MissHighTier = true;
}
