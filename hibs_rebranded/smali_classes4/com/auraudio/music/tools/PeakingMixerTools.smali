.class public Lcom/auraudio/music/tools/PeakingMixerTools;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static FOLDER_NAME:Ljava/lang/String;

.field private static mContext:Landroid/content/Context;

.field private static mDataRootPath:Ljava/lang/String;

.field private static mSdRootPath:Ljava/lang/String;

.field private static peakingsJniTools:Lcom/auraudio/music/tools/PeakingMixerTools;


# instance fields
.field private final Key:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lcom/auraudio/music/tools/PeakingMixerTools;->mSdRootPath:Ljava/lang/String;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    sput-object v0, Lcom/auraudio/music/tools/PeakingMixerTools;->mDataRootPath:Ljava/lang/String;

    .line 13
    .line 14
    const-string v0, "/HiByMusic/Plugins"

    .line 15
    .line 16
    sput-object v0, Lcom/auraudio/music/tools/PeakingMixerTools;->FOLDER_NAME:Ljava/lang/String;

    .line 17
    .line 18
    return-void
.end method

.method public constructor <init>()V
    .locals 10

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v8, "mseb_instruments"

    .line 5
    .line 6
    const-string v9, "mseb_air"

    .line 7
    .line 8
    const-string v0, "mseb_master_temp"

    .line 9
    .line 10
    const-string v1, "mseb_bass0"

    .line 11
    .line 12
    const-string v2, "mseb_bass1"

    .line 13
    .line 14
    const-string v3, "mseb_thickness"

    .line 15
    .line 16
    const-string v4, "mseb_vocal"

    .line 17
    .line 18
    const-string v5, "mseb_female"

    .line 19
    .line 20
    const-string v6, "mseb_male_vocal"

    .line 21
    .line 22
    const-string v7, "mseb_female_vocal"

    .line 23
    .line 24
    filled-new-array/range {v0 .. v9}, [Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Lcom/auraudio/music/tools/PeakingMixerTools;->Key:[Ljava/lang/String;

    .line 29
    .line 30
    return-void
.end method

.method public static AccordingLogCalculationX(D)F
    .locals 8

    .line 1
    const-wide/high16 v0, 0x4024000000000000L    # 10.0

    .line 2
    .line 3
    invoke-static {p0, p1, v0, v1}, Lcom/auraudio/music/tools/PeakingMixerTools;->log(DD)D

    .line 4
    .line 5
    .line 6
    move-result-wide v6

    .line 7
    const-wide p0, 0x40d3880000000000L    # 20000.0

    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    invoke-static {p0, p1, v0, v1}, Lcom/auraudio/music/tools/PeakingMixerTools;->log(DD)D

    .line 13
    .line 14
    .line 15
    move-result-wide v2

    .line 16
    const-wide/high16 p0, 0x4034000000000000L    # 20.0

    .line 17
    .line 18
    invoke-static {p0, p1, v0, v1}, Lcom/auraudio/music/tools/PeakingMixerTools;->log(DD)D

    .line 19
    .line 20
    .line 21
    move-result-wide v4

    .line 22
    invoke-static/range {v2 .. v7}, Lcom/auraudio/music/tools/PeakingMixerTools;->conversionX(DDD)Ljava/lang/Double;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    .line 27
    .line 28
    .line 29
    move-result-wide p0

    .line 30
    double-to-float p0, p0

    .line 31
    return p0
.end method

.method public static conversionX(DDD)Ljava/lang/Double;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/PeakingMixerTools;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget v1, v0, Landroid/util/DisplayMetrics;->density:F

    .line 12
    .line 13
    iget v0, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 14
    .line 15
    sub-double/2addr p4, p2

    .line 16
    int-to-double v0, v0

    .line 17
    mul-double p4, p4, v0

    .line 18
    .line 19
    sub-double/2addr p0, p2

    .line 20
    div-double/2addr p4, p0

    .line 21
    invoke-static {p4, p5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public static dip2px(Landroid/content/Context;F)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    iget p0, p0, Landroid/util/DisplayMetrics;->density:F

    .line 10
    .line 11
    mul-float p1, p1, p0

    .line 12
    .line 13
    const/high16 p0, 0x3f000000    # 0.5f

    .line 14
    .line 15
    add-float/2addr p1, p0

    .line 16
    float-to-int p0, p1

    .line 17
    return p0
.end method

.method public static getInstance()Lcom/auraudio/music/tools/PeakingMixerTools;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/PeakingMixerTools;->peakingsJniTools:Lcom/auraudio/music/tools/PeakingMixerTools;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/tools/PeakingMixerTools;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/tools/PeakingMixerTools;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/tools/PeakingMixerTools;->peakingsJniTools:Lcom/auraudio/music/tools/PeakingMixerTools;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/auraudio/music/tools/PeakingMixerTools;->peakingsJniTools:Lcom/auraudio/music/tools/PeakingMixerTools;

    .line 13
    .line 14
    return-object v0
.end method

.method public static getNum(F)D
    .locals 4

    .line 1
    const-wide/high16 v0, 0x4024000000000000L    # 10.0

    .line 2
    .line 3
    float-to-double v2, p0

    .line 4
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->pow(DD)D

    .line 5
    .line 6
    .line 7
    move-result-wide v0

    .line 8
    return-wide v0
.end method

.method public static log(DD)D
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ljava/lang/Math;->log(D)D

    .line 2
    .line 3
    .line 4
    move-result-wide p0

    .line 5
    invoke-static {p2, p3}, Ljava/lang/Math;->log(D)D

    .line 6
    .line 7
    .line 8
    move-result-wide p2

    .line 9
    div-double/2addr p0, p2

    .line 10
    return-wide p0
.end method


# virtual methods
.method public CalculationPeakingY(F)F
    .locals 4

    .line 1
    const-wide/high16 v0, 0x4024000000000000L    # 10.0

    .line 2
    .line 3
    const-wide/high16 v2, 0x4010000000000000L    # 4.0

    .line 4
    .line 5
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->pow(DD)D

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    double-to-float v0, v0

    .line 10
    mul-float v0, v0, p1

    .line 11
    .line 12
    return v0
.end method

.method public closeMixer()V
    .locals 3

    .line 1
    const/4 v0, 0x3

    .line 2
    new-array v0, v0, [F

    .line 3
    .line 4
    fill-array-data v0, :array_0

    .line 5
    .line 6
    .line 7
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "peq_global_param"

    .line 12
    .line 13
    invoke-virtual {v1, v2, v0}, Lcom/hiby/music/sdk/SmartAv;->native_setObjectAttr(Ljava/lang/String;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :array_0
    .array-data 4
        0x0
        0x0
        0x0
    .end array-data
.end method

.method public dataProc([F)V
    .locals 12

    .line 1
    if-eqz p1, :cond_7

    .line 2
    .line 3
    array-length v0, p1

    .line 4
    div-int/lit8 v0, v0, 0x2

    .line 5
    .line 6
    array-length v1, p1

    .line 7
    new-array v2, v0, [F

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    :goto_0
    if-ge v3, v0, :cond_0

    .line 11
    .line 12
    int-to-double v4, v0

    .line 13
    const-wide v6, 0x3feb333333333333L    # 0.85

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    mul-double v6, v6, v4

    .line 19
    .line 20
    int-to-double v8, v3

    .line 21
    const-wide v10, 0x3fc3333333333333L    # 0.15

    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    mul-double v10, v10, v4

    .line 27
    .line 28
    sub-double/2addr v8, v10

    .line 29
    invoke-static {v8, v9}, Ljava/lang/Math;->abs(D)D

    .line 30
    .line 31
    .line 32
    move-result-wide v8

    .line 33
    sub-double/2addr v6, v8

    .line 34
    div-double/2addr v6, v4

    .line 35
    const-wide/high16 v4, 0x3ff8000000000000L    # 1.5

    .line 36
    .line 37
    mul-double v6, v6, v4

    .line 38
    .line 39
    const-wide/high16 v4, 0x3ff0000000000000L    # 1.0

    .line 40
    .line 41
    add-double/2addr v6, v4

    .line 42
    double-to-float v4, v6

    .line 43
    aput v4, v2, v3

    .line 44
    .line 45
    add-int/lit8 v3, v3, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    const/4 v3, 0x0

    .line 49
    move v4, v0

    .line 50
    const/4 v5, 0x0

    .line 51
    :goto_1
    if-ge v4, v1, :cond_2

    .line 52
    .line 53
    aget v6, p1, v4

    .line 54
    .line 55
    cmpl-float v7, v5, v6

    .line 56
    .line 57
    if-lez v7, :cond_1

    .line 58
    .line 59
    move v5, v6

    .line 60
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_2
    move v4, v0

    .line 64
    const/4 v6, 0x0

    .line 65
    const/4 v7, 0x0

    .line 66
    :goto_2
    if-ge v4, v1, :cond_4

    .line 67
    .line 68
    aget v8, p1, v4

    .line 69
    .line 70
    cmpl-float v9, v8, v5

    .line 71
    .line 72
    if-lez v9, :cond_3

    .line 73
    .line 74
    sub-float/2addr v8, v5

    .line 75
    sub-int v9, v4, v0

    .line 76
    .line 77
    aget v9, v2, v9

    .line 78
    .line 79
    mul-float v8, v8, v9

    .line 80
    .line 81
    add-float/2addr v7, v8

    .line 82
    goto :goto_3

    .line 83
    :cond_3
    sub-float v8, v5, v8

    .line 84
    .line 85
    sub-int v9, v4, v0

    .line 86
    .line 87
    aget v9, v2, v9

    .line 88
    .line 89
    mul-float v8, v8, v9

    .line 90
    .line 91
    add-float/2addr v6, v8

    .line 92
    :goto_3
    add-int/lit8 v4, v4, 0x1

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_4
    float-to-double v8, v6

    .line 96
    add-float/2addr v6, v7

    .line 97
    float-to-double v6, v6

    .line 98
    const-wide v10, 0x3fe999999999999aL    # 0.8

    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    mul-double v6, v6, v10

    .line 104
    .line 105
    cmpg-double v4, v8, v6

    .line 106
    .line 107
    if-gez v4, :cond_6

    .line 108
    .line 109
    float-to-double v4, v5

    .line 110
    const-wide/high16 v6, 0x3fe0000000000000L    # 0.5

    .line 111
    .line 112
    add-double/2addr v4, v6

    .line 113
    double-to-float v5, v4

    .line 114
    move v4, v0

    .line 115
    const/4 v6, 0x0

    .line 116
    const/4 v7, 0x0

    .line 117
    :goto_4
    if-ge v4, v1, :cond_4

    .line 118
    .line 119
    aget v8, p1, v4

    .line 120
    .line 121
    cmpl-float v9, v8, v5

    .line 122
    .line 123
    if-lez v9, :cond_5

    .line 124
    .line 125
    sub-float/2addr v8, v5

    .line 126
    sub-int v9, v4, v0

    .line 127
    .line 128
    aget v9, v2, v9

    .line 129
    .line 130
    mul-float v8, v8, v9

    .line 131
    .line 132
    add-float/2addr v7, v8

    .line 133
    goto :goto_5

    .line 134
    :cond_5
    sub-float v8, v5, v8

    .line 135
    .line 136
    sub-int v9, v4, v0

    .line 137
    .line 138
    aget v9, v2, v9

    .line 139
    .line 140
    mul-float v8, v8, v9

    .line 141
    .line 142
    add-float/2addr v6, v8

    .line 143
    :goto_5
    add-int/lit8 v4, v4, 0x1

    .line 144
    .line 145
    goto :goto_4

    .line 146
    :cond_6
    neg-float p1, v5

    .line 147
    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/PeakingMixerTools;->setApplicationSeetingPreamp(F)V

    .line 148
    .line 149
    .line 150
    :cond_7
    return-void
.end method

.method public getCurrentIndexData(I)[F
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "peq_param"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/SmartAv;->getObjectAttr(Ljava/lang/String;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, [F

    .line 27
    .line 28
    return-object p1
.end method

.method public getPEQSettingsData(I[Ljava/lang/String;I)[F
    .locals 6

    .line 1
    int-to-float p1, p1

    .line 2
    const/4 v0, 0x0

    .line 3
    aget-object v1, p2, v0

    .line 4
    .line 5
    invoke-static {v1}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x2

    .line 10
    aget-object v3, p2, v2

    .line 11
    .line 12
    invoke-static {v3}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    const/4 v4, 0x1

    .line 17
    aget-object p2, p2, v4

    .line 18
    .line 19
    invoke-static {p2}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    int-to-float p3, p3

    .line 24
    const/4 v5, 0x6

    .line 25
    new-array v5, v5, [F

    .line 26
    .line 27
    aput p1, v5, v0

    .line 28
    .line 29
    const/high16 p1, 0x3f800000    # 1.0f

    .line 30
    .line 31
    aput p1, v5, v4

    .line 32
    .line 33
    aput v1, v5, v2

    .line 34
    .line 35
    const/4 p1, 0x3

    .line 36
    aput v3, v5, p1

    .line 37
    .line 38
    const/4 p1, 0x4

    .line 39
    aput p2, v5, p1

    .line 40
    .line 41
    const/4 p1, 0x5

    .line 42
    aput p3, v5, p1

    .line 43
    .line 44
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    const-string p2, "peq_param"

    .line 49
    .line 50
    invoke-virtual {p1, p2, v5}, Lcom/hiby/music/sdk/SmartAv;->native_setObjectAttr(Ljava/lang/String;Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    const-string p2, "peq_response"

    .line 58
    .line 59
    invoke-virtual {p1, p2}, Lcom/hiby/music/sdk/SmartAv;->getObjectAttr(Ljava/lang/String;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    check-cast p1, [F

    .line 64
    .line 65
    return-object p1
.end method

.method public initPeq()V
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/PeakingMixerTools;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    const-string v1, "window"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroid/view/WindowManager;

    .line 10
    .line 11
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Landroid/view/Display;->getWidth()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Landroid/view/Display;->getHeight()I

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const-string v2, "PEQ_ViewWidth"

    .line 31
    .line 32
    invoke-virtual {v0, v2, v1}, Lcom/hiby/music/sdk/SmartAv;->native_setIntAttr(Ljava/lang/String;I)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public isEnlable(Landroid/content/Context;)Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "sliding_eq"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method public isPluginsExit()Z
    .locals 6

    .line 1
    invoke-static {}, Landroid/os/Environment;->getExternalStorageState()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "mounted"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    sget-object v1, Lcom/auraudio/music/tools/PeakingMixerTools;->mSdRootPath:Ljava/lang/String;

    .line 19
    .line 20
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    sget-object v1, Lcom/auraudio/music/tools/PeakingMixerTools;->FOLDER_NAME:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    sget-object v1, Lcom/auraudio/music/tools/PeakingMixerTools;->mDataRootPath:Ljava/lang/String;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :goto_1
    new-instance v1, Ljava/io/File;

    .line 42
    .line 43
    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    const/4 v3, 0x0

    .line 51
    if-eqz v2, :cond_1

    .line 52
    .line 53
    invoke-virtual {v1}, Ljava/io/File;->isDirectory()Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_1

    .line 58
    .line 59
    new-instance v1, Ljava/io/File;

    .line 60
    .line 61
    new-instance v2, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    sget-object v4, Ljava/io/File;->separator:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string v5, "libmseb.so"

    .line 75
    .line 76
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-direct {v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-eqz v1, :cond_1

    .line 91
    .line 92
    new-instance v1, Ljava/io/File;

    .line 93
    .line 94
    new-instance v2, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v1}, Ljava/io/File;->isFile()Z

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    if-eqz v0, :cond_1

    .line 120
    .line 121
    const/4 v0, 0x1

    .line 122
    return v0

    .line 123
    :cond_1
    return v3
.end method

.method public resetPEQAttribute()V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, v1}, Lcom/auraudio/music/tools/PeakingMixerTools;->setApplicationSeetingPreamp(F)V

    .line 4
    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    :goto_0
    const/16 v4, 0x20

    .line 9
    .line 10
    if-ge v3, v4, :cond_0

    .line 11
    .line 12
    int-to-float v4, v3

    .line 13
    const/4 v5, 0x6

    .line 14
    new-array v5, v5, [F

    .line 15
    .line 16
    aput v4, v5, v2

    .line 17
    .line 18
    aput v1, v5, v0

    .line 19
    .line 20
    const/4 v4, 0x2

    .line 21
    aput v1, v5, v4

    .line 22
    .line 23
    const/4 v4, 0x3

    .line 24
    aput v1, v5, v4

    .line 25
    .line 26
    const/4 v4, 0x4

    .line 27
    aput v1, v5, v4

    .line 28
    .line 29
    const/4 v4, 0x5

    .line 30
    aput v1, v5, v4

    .line 31
    .line 32
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    const-string v6, "peq_param"

    .line 37
    .line 38
    invoke-virtual {v4, v6, v5}, Lcom/hiby/music/sdk/SmartAv;->native_setObjectAttr(Ljava/lang/String;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    add-int/2addr v3, v0

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    return-void
.end method

.method public setApplicationSeetingPreamp(F)V
    .locals 3

    .line 1
    const/4 v0, 0x3

    .line 2
    new-array v0, v0, [F

    .line 3
    .line 4
    const/high16 v1, 0x3f800000    # 1.0f

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput v1, v0, v2

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    aput p1, v0, v2

    .line 11
    .line 12
    const/4 p1, 0x2

    .line 13
    aput v1, v0, p1

    .line 14
    .line 15
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const-string v1, "peq_global_param"

    .line 20
    .line 21
    invoke-virtual {p1, v1, v0}, Lcom/hiby/music/sdk/SmartAv;->native_setObjectAttr(Ljava/lang/String;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public setApplicationSetting(I)V
    .locals 0

    return-void
.end method

.method public setContext(Landroid/content/Context;)V
    .locals 0

    .line 1
    sput-object p1, Lcom/auraudio/music/tools/PeakingMixerTools;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-void
.end method

.method public setInitializationValue()V
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0}, Lcom/auraudio/music/tools/PeakingMixerTools;->initPeq()V

    .line 3
    .line 4
    .line 5
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-virtual {v1, v2}, Lcom/hiby/music/sdk/MediaPlayer;->enableMseb(Z)V

    .line 11
    .line 12
    .line 13
    const-string v1, "getMixer"

    .line 14
    .line 15
    sget-object v3, Lcom/auraudio/music/tools/PeakingMixerTools;->mContext:Landroid/content/Context;

    .line 16
    .line 17
    invoke-static {v1, v3}, Lcom/auraudio/music/tools/Util;->getMixerData(Ljava/lang/String;Landroid/content/Context;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-lez v3, :cond_0

    .line 28
    .line 29
    const/4 v3, 0x0

    .line 30
    :goto_0
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    if-ge v3, v4, :cond_0

    .line 35
    .line 36
    int-to-float v4, v3

    .line 37
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    check-cast v5, LH4/x;

    .line 42
    .line 43
    invoke-virtual {v5}, LH4/x;->c()F

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    check-cast v6, LH4/x;

    .line 52
    .line 53
    invoke-virtual {v6}, LH4/x;->f()F

    .line 54
    .line 55
    .line 56
    move-result v6

    .line 57
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v7

    .line 61
    check-cast v7, LH4/x;

    .line 62
    .line 63
    invoke-virtual {v7}, LH4/x;->a()F

    .line 64
    .line 65
    .line 66
    move-result v7

    .line 67
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v8

    .line 71
    check-cast v8, LH4/x;

    .line 72
    .line 73
    invoke-virtual {v8}, LH4/x;->b()I

    .line 74
    .line 75
    .line 76
    move-result v8

    .line 77
    int-to-float v8, v8

    .line 78
    const/4 v9, 0x6

    .line 79
    new-array v9, v9, [F

    .line 80
    .line 81
    aput v4, v9, v0

    .line 82
    .line 83
    const/high16 v4, 0x3f800000    # 1.0f

    .line 84
    .line 85
    aput v4, v9, v2

    .line 86
    .line 87
    const/4 v4, 0x2

    .line 88
    aput v5, v9, v4

    .line 89
    .line 90
    const/4 v4, 0x3

    .line 91
    aput v6, v9, v4

    .line 92
    .line 93
    const/4 v4, 0x4

    .line 94
    aput v7, v9, v4

    .line 95
    .line 96
    const/4 v4, 0x5

    .line 97
    aput v8, v9, v4

    .line 98
    .line 99
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    const-string v5, "peq_param"

    .line 104
    .line 105
    invoke-static {v9}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->l4([F)[F

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    invoke-virtual {v4, v5, v6}, Lcom/hiby/music/sdk/SmartAv;->native_setObjectAttr(Ljava/lang/String;Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    add-int/2addr v3, v2

    .line 113
    goto :goto_0

    .line 114
    :cond_0
    if-eqz v1, :cond_2

    .line 115
    .line 116
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-lez v0, :cond_2

    .line 121
    .line 122
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    const-string v1, "mixer_preamp"

    .line 127
    .line 128
    sget-object v2, Lcom/auraudio/music/tools/PeakingMixerTools;->mContext:Landroid/content/Context;

    .line 129
    .line 130
    const-string v3, ""

    .line 131
    .line 132
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    if-eq v0, v3, :cond_1

    .line 137
    .line 138
    invoke-static {v0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    invoke-virtual {p0, v0}, Lcom/auraudio/music/tools/PeakingMixerTools;->setApplicationSeetingPreamp(F)V

    .line 143
    .line 144
    .line 145
    goto :goto_1

    .line 146
    :cond_1
    const/4 v0, 0x0

    .line 147
    invoke-virtual {p0, v0}, Lcom/auraudio/music/tools/PeakingMixerTools;->setApplicationSeetingPreamp(F)V

    .line 148
    .line 149
    .line 150
    :cond_2
    :goto_1
    return-void
.end method

.method public setMsebDataFromLocal(Landroid/content/Context;)V
    .locals 4

    .line 1
    sput-object p1, Lcom/auraudio/music/tools/PeakingMixerTools;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/tools/PeakingMixerTools;->initPeq()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->enableMseb(Z)V

    .line 12
    .line 13
    .line 14
    const-string v0, "mseb_data_in_local"

    .line 15
    .line 16
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/Util;->getMSebDataFromLocal(Ljava/lang/String;Landroid/content/Context;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const/4 v0, 0x0

    .line 21
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-ge v0, v1, :cond_0

    .line 26
    .line 27
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget-object v2, p0, Lcom/auraudio/music/tools/PeakingMixerTools;->Key:[Ljava/lang/String;

    .line 32
    .line 33
    aget-object v2, v2, v0

    .line 34
    .line 35
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    check-cast v3, Ljava/lang/Integer;

    .line 40
    .line 41
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    invoke-virtual {v1, v2, v3}, Lcom/hiby/music/sdk/MediaPlayer;->setMSebData(Ljava/lang/String;I)V

    .line 46
    .line 47
    .line 48
    add-int/lit8 v0, v0, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    return-void
.end method

.method public setPeakingSwitch(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/PeakingMixerTools;->setApplicationSetting(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public verificationMixerIsOpen()Z
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/tools/PeakingMixerTools;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    const-string v2, "sliding_eq"

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-virtual {v0, v2, v1, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const-string v2, "peaking"

    .line 19
    .line 20
    sget-object v4, Lcom/auraudio/music/tools/PeakingMixerTools;->mContext:Landroid/content/Context;

    .line 21
    .line 22
    invoke-virtual {v1, v2, v4, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    return v0

    .line 32
    :cond_0
    return v3
.end method

.method public verificationPEQIsOpen()Z
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/tools/PeakingMixerTools;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    const-string v2, "sliding_eq"

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-virtual {v0, v2, v1, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const-string v2, "peaking"

    .line 19
    .line 20
    sget-object v4, Lcom/auraudio/music/tools/PeakingMixerTools;->mContext:Landroid/content/Context;

    .line 21
    .line 22
    invoke-virtual {v1, v2, v4, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    return v0

    .line 32
    :cond_0
    return v3
.end method

.method public verifyIsNeedResetPEQ()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/tools/PeakingMixerTools;->verificationMixerIsOpen()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 6
    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v3, "\u9a8c\u8bc1\u7684\u7ed3\u679c\u662f\uff1a"

    .line 13
    .line 14
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/auraudio/music/tools/PeakingMixerTools;->resetPEQAttribute()V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method
