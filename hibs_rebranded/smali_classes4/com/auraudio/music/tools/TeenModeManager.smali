.class public Lcom/auraudio/music/tools/TeenModeManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/tools/TeenModeManager$InstanceHolder;,
        Lcom/auraudio/music/tools/TeenModeManager$TimeRangeException;,
        Lcom/auraudio/music/tools/TeenModeManager$OverException;,
        Lcom/auraudio/music/tools/TeenModeManager$TeenModeException;
    }
.end annotation


# static fields
.field private static final TEEN_MODE_CONSUME_AT:Ljava/lang/String; = "teenModeConsumeAt"

.field private static final TEEN_MODE_CONSUME_TOTAL:Ljava/lang/String; = "teenModeConsumeTotal"

.field private static final TEEN_MODE_ENABLE_KEY:Ljava/lang/String; = "TEEN_MODE_ENABLE_KEY"

.field private static final TEEN_MODE_PWD_KEY:Ljava/lang/String; = "TEEN_MODE_PWD_KEY"

.field private static final TEEN_MODE_STARTED_AT_KEY:Ljava/lang/String; = "TEEN_MODE_STARTED_AT_KEY"


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/tools/TeenModeManager$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/TeenModeManager;-><init>()V

    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/tools/TeenModeManager;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/TeenModeManager$InstanceHolder;->access$100()Lcom/auraudio/music/tools/TeenModeManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method


# virtual methods
.method public consume()V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/music/tools/TeenModeManager$TeenModeException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/tools/TeenModeManager;->isTeenModeEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 17
    .line 18
    .line 19
    move-result-wide v2

    .line 20
    const-string v4, "teenModeConsumeAt"

    .line 21
    .line 22
    invoke-virtual {v0, v4, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getLongShareprefence(Ljava/lang/String;Landroid/content/Context;J)J

    .line 23
    .line 24
    .line 25
    move-result-wide v0

    .line 26
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 31
    .line 32
    .line 33
    move-result-wide v5

    .line 34
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-virtual {v2, v4, v5, v6, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setLongSharedPreference(Ljava/lang/String;JLandroid/content/Context;)V

    .line 39
    .line 40
    .line 41
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 42
    .line 43
    .line 44
    move-result-wide v2

    .line 45
    sub-long/2addr v2, v0

    .line 46
    const-wide/16 v4, 0xc8

    .line 47
    .line 48
    cmp-long v6, v2, v4

    .line 49
    .line 50
    if-gez v6, :cond_1

    .line 51
    .line 52
    return-void

    .line 53
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    const-string v4, "teenModeConsumeTotal"

    .line 62
    .line 63
    const-wide/16 v5, 0x0

    .line 64
    .line 65
    invoke-virtual {v2, v4, v3, v5, v6}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getLongShareprefence(Ljava/lang/String;Landroid/content/Context;J)J

    .line 66
    .line 67
    .line 68
    move-result-wide v2

    .line 69
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 70
    .line 71
    .line 72
    move-result-wide v7

    .line 73
    sub-long/2addr v7, v0

    .line 74
    add-long/2addr v2, v7

    .line 75
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-virtual {v0, v4, v2, v3, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setLongSharedPreference(Ljava/lang/String;JLandroid/content/Context;)V

    .line 84
    .line 85
    .line 86
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    const-string v7, "TEEN_MODE_STARTED_AT_KEY"

    .line 95
    .line 96
    invoke-virtual {v0, v7, v1, v5, v6}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getLongShareprefence(Ljava/lang/String;Landroid/content/Context;J)J

    .line 97
    .line 98
    .line 99
    move-result-wide v0

    .line 100
    new-instance v8, Ljava/util/Date;

    .line 101
    .line 102
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 103
    .line 104
    .line 105
    move-result-wide v9

    .line 106
    invoke-direct {v8, v9, v10}, Ljava/util/Date;-><init>(J)V

    .line 107
    .line 108
    .line 109
    new-instance v9, Ljava/util/Date;

    .line 110
    .line 111
    invoke-direct {v9, v0, v1}, Ljava/util/Date;-><init>(J)V

    .line 112
    .line 113
    .line 114
    invoke-static {v8, v9}, Lorg/apache/commons/lang3/time/DateUtils;->isSameDay(Ljava/util/Date;Ljava/util/Date;)Z

    .line 115
    .line 116
    .line 117
    move-result v8

    .line 118
    cmp-long v9, v0, v5

    .line 119
    .line 120
    if-eqz v9, :cond_5

    .line 121
    .line 122
    if-nez v8, :cond_2

    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_2
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    const/16 v1, 0xb

    .line 130
    .line 131
    invoke-virtual {v0, v1}, Ljava/util/Calendar;->get(I)I

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    const/16 v1, 0x16

    .line 136
    .line 137
    if-ge v0, v1, :cond_4

    .line 138
    .line 139
    const/4 v1, 0x5

    .line 140
    if-le v0, v1, :cond_4

    .line 141
    .line 142
    const-wide/32 v0, 0x249f00

    .line 143
    .line 144
    .line 145
    cmp-long v4, v2, v0

    .line 146
    .line 147
    if-gez v4, :cond_3

    .line 148
    .line 149
    return-void

    .line 150
    :cond_3
    new-instance v0, Lcom/auraudio/music/tools/TeenModeManager$OverException;

    .line 151
    .line 152
    invoke-direct {v0}, Lcom/auraudio/music/tools/TeenModeManager$OverException;-><init>()V

    .line 153
    .line 154
    .line 155
    throw v0

    .line 156
    :cond_4
    new-instance v0, Lcom/auraudio/music/tools/TeenModeManager$TimeRangeException;

    .line 157
    .line 158
    invoke-direct {v0}, Lcom/auraudio/music/tools/TeenModeManager$TimeRangeException;-><init>()V

    .line 159
    .line 160
    .line 161
    throw v0

    .line 162
    :cond_5
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 167
    .line 168
    .line 169
    move-result-wide v1

    .line 170
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 171
    .line 172
    .line 173
    move-result-object v3

    .line 174
    invoke-virtual {v0, v7, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setLongSharedPreference(Ljava/lang/String;JLandroid/content/Context;)V

    .line 175
    .line 176
    .line 177
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    invoke-virtual {v0, v4, v5, v6, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setLongSharedPreference(Ljava/lang/String;JLandroid/content/Context;)V

    .line 186
    .line 187
    .line 188
    return-void
.end method

.method public getTeenModePwd()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, ""

    .line 10
    .line 11
    const-string v3, "TEEN_MODE_PWD_KEY"

    .line 12
    .line 13
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public isAllTeenModeOk()Z
    .locals 7

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/tools/TeenModeManager;->isTeenModeEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    const-wide/16 v3, 0x0

    .line 18
    .line 19
    const-string v5, "teenModeConsumeTotal"

    .line 20
    .line 21
    invoke-virtual {v0, v5, v2, v3, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getLongShareprefence(Ljava/lang/String;Landroid/content/Context;J)J

    .line 22
    .line 23
    .line 24
    move-result-wide v2

    .line 25
    const-wide/32 v4, 0x249f00

    .line 26
    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    cmp-long v6, v2, v4

    .line 30
    .line 31
    if-ltz v6, :cond_1

    .line 32
    .line 33
    const/4 v2, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v2, 0x0

    .line 36
    :goto_0
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    const/16 v4, 0xb

    .line 41
    .line 42
    invoke-virtual {v3, v4}, Ljava/util/Calendar;->get(I)I

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    const/16 v4, 0x16

    .line 47
    .line 48
    if-ge v3, v4, :cond_3

    .line 49
    .line 50
    const/4 v4, 0x5

    .line 51
    if-gt v3, v4, :cond_2

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_2
    const/4 v3, 0x0

    .line 55
    goto :goto_2

    .line 56
    :cond_3
    :goto_1
    const/4 v3, 0x1

    .line 57
    :goto_2
    if-nez v2, :cond_4

    .line 58
    .line 59
    if-nez v3, :cond_4

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_4
    const/4 v1, 0x0

    .line 63
    :goto_3
    return v1
.end method

.method public isTeenModeEnabled()Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    const-string v2, "TEEN_MODE_ENABLE_KEY"

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    invoke-virtual {v1, v2, v3, v0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 13
    .line 14
    .line 15
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    return v0

    .line 17
    :catchall_0
    move-exception v1

    .line 18
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    return v0
.end method

.method public reset()V
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "TEEN_MODE_STARTED_AT_KEY"

    .line 10
    .line 11
    const-wide/16 v3, 0x0

    .line 12
    .line 13
    invoke-virtual {v0, v2, v3, v4, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setLongSharedPreference(Ljava/lang/String;JLandroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const-string v1, "teenModeConsumeTotal"

    .line 21
    .line 22
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v0, v1, v3, v4, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setLongSharedPreference(Ljava/lang/String;JLandroid/content/Context;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public setTeenModeEnable(Z)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "TEEN_MODE_ENABLE_KEY"

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/auraudio/music/tools/TeenModeManager;->reset()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public setTeenModePwd(Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "TEEN_MODE_PWD_KEY"

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
