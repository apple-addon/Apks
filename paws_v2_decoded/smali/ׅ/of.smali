.class public abstract Lׅ/of;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/u82;


# instance fields
.field public A:I

.field public final B:Lׅ/ju;

.field public X:[F

.field public x:Z

.field public y:Z


# direct methods
.method public constructor <init>(Lׅ/ju;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/of;->B:Lׅ/ju;

    .line 5
    .line 6
    const/16 p1, 0xff

    .line 7
    .line 8
    iput p1, p0, Lׅ/of;->A:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public A(JZI)V
    .locals 0

    .line 1
    return-void
.end method

.method public synthetic B()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final K(F)F
    .locals 6

    .line 1
    iget-boolean v0, p0, Lׅ/of;->x:Z

    .line 2
    .line 3
    const/high16 v1, -0x39ea0000    # -9600.0f

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    const v0, 0x358637bd    # 1.0E-6f

    .line 8
    .line 9
    .line 10
    cmpg-float v0, p1, v0

    .line 11
    .line 12
    if-gez v0, :cond_0

    .line 13
    .line 14
    const/high16 p1, -0x39ea0000    # -9600.0f

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    float-to-double v2, p1

    .line 18
    invoke-static {v2, v3}, Ljava/lang/Math;->log10(D)D

    .line 19
    .line 20
    .line 21
    move-result-wide v2

    .line 22
    const-wide/high16 v4, 0x4034000000000000L    # 20.0

    .line 23
    .line 24
    mul-double v2, v2, v4

    .line 25
    .line 26
    const-wide/high16 v4, 0x4059000000000000L    # 100.0

    .line 27
    .line 28
    mul-double v2, v2, v4

    .line 29
    .line 30
    double-to-float p1, v2

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/high16 v0, 0x42c80000    # 100.0f

    .line 33
    .line 34
    mul-float p1, p1, v0

    .line 35
    .line 36
    :goto_0
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    const v2, 0x7f7fffff    # Float.MAX_VALUE

    .line 41
    .line 42
    .line 43
    cmpg-float v0, v0, v2

    .line 44
    .line 45
    if-gtz v0, :cond_2

    .line 46
    .line 47
    const/4 v0, 0x0

    .line 48
    invoke-static {p1, v1, v0}, Lcom/maxmpz/utils/Utils;->y(FFF)F

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    return p1

    .line 53
    :cond_2
    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 54
    .line 55
    return p1
.end method

.method public X()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lׅ/of;->y:Z

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    iput-object v1, p0, Lׅ/of;->X:[F

    .line 6
    .line 7
    iput-boolean v0, p0, Lׅ/of;->x:Z

    .line 8
    .line 9
    return-void
.end method

.method public x(II)V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lׅ/of;->B:Lׅ/ju;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ju;->В:Landroid/media/AudioManager;

    .line 4
    .line 5
    const/4 v1, 0x3

    .line 6
    invoke-virtual {v0, v1, p1, p2}, Landroid/media/AudioManager;->setStreamVolume(III)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    const-string p2, "BaseVolumeControllerHelper"

    .line 12
    .line 13
    const-string v0, ""

    .line 14
    .line 15
    invoke-static {p2, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public synthetic y(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final А(II)F
    .locals 12

    .line 1
    iget-boolean v0, p0, Lׅ/of;->y:Z

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/of;->B:Lׅ/ju;

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    const/4 v3, 0x1

    .line 7
    if-nez v0, :cond_8

    .line 8
    .line 9
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 10
    .line 11
    const/16 v4, 0x1c

    .line 12
    .line 13
    if-lt v0, v4, :cond_8

    .line 14
    .line 15
    const-string v0, "BaseVolumeControllerHelper"

    .line 16
    .line 17
    iget-object v4, v1, Lׅ/ju;->В:Landroid/media/AudioManager;

    .line 18
    .line 19
    const-string v5, "ensureVolumeCurve FAIL probe="

    .line 20
    .line 21
    iget v6, p0, Lׅ/of;->A:I

    .line 22
    .line 23
    if-ne p1, v6, :cond_0

    .line 24
    .line 25
    iget-object v6, p0, Lׅ/of;->X:[F

    .line 26
    .line 27
    if-eqz v6, :cond_0

    .line 28
    .line 29
    goto/16 :goto_3

    .line 30
    .line 31
    :cond_0
    iput p1, p0, Lׅ/of;->A:I

    .line 32
    .line 33
    invoke-virtual {v4, v2}, Landroid/media/AudioManager;->getStreamMaxVolume(I)I

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    const/4 v7, 0x2

    .line 38
    const/4 v8, 0x0

    .line 39
    if-ge v6, v7, :cond_1

    .line 40
    .line 41
    :goto_0
    move-object v6, v8

    .line 42
    goto :goto_3

    .line 43
    :cond_1
    if-eq p1, v3, :cond_5

    .line 44
    .line 45
    if-eq p1, v7, :cond_4

    .line 46
    .line 47
    if-eq p1, v2, :cond_3

    .line 48
    .line 49
    const/4 v7, 0x5

    .line 50
    if-eq p1, v7, :cond_2

    .line 51
    .line 52
    const/4 v7, 0x3

    .line 53
    goto :goto_1

    .line 54
    :cond_2
    const/16 v7, 0x14

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_3
    const/16 v7, 0xb

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_4
    const/16 v7, 0x8

    .line 61
    .line 62
    :cond_5
    :goto_1
    add-int/lit8 v9, v6, 0x1

    .line 63
    .line 64
    :try_start_0
    new-array v9, v9, [F

    .line 65
    .line 66
    const/high16 v10, -0x39ea0000    # -9600.0f

    .line 67
    .line 68
    const/4 v11, 0x0

    .line 69
    aput v10, v9, v11

    .line 70
    .line 71
    invoke-virtual {v4, v2, v6, v7}, Landroid/media/AudioManager;->getStreamVolumeDb(III)F

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    const v7, 0x3dcccccd    # 0.1f

    .line 76
    .line 77
    .line 78
    cmpl-float v7, v4, v7

    .line 79
    .line 80
    if-lez v7, :cond_6

    .line 81
    .line 82
    const/4 v11, 0x1

    .line 83
    :cond_6
    iput-boolean v11, p0, Lׅ/of;->x:Z

    .line 84
    .line 85
    invoke-virtual {p0, v4}, Lׅ/of;->K(F)F

    .line 86
    .line 87
    .line 88
    move-result v7

    .line 89
    invoke-static {v7}, Ljava/lang/Float;->isNaN(F)Z

    .line 90
    .line 91
    .line 92
    move-result v10

    .line 93
    if-eqz v10, :cond_7

    .line 94
    .line 95
    new-instance v7, Ljava/lang/StringBuilder;

    .line 96
    .line 97
    invoke-direct {v7, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v4, " maxLevel="

    .line 104
    .line 105
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    invoke-static {v0, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 116
    .line 117
    .line 118
    goto :goto_0

    .line 119
    :catchall_0
    move-exception v4

    .line 120
    goto :goto_2

    .line 121
    :cond_7
    aput v7, v9, v6

    .line 122
    .line 123
    iput-object v9, p0, Lׅ/of;->X:[F
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 124
    .line 125
    move-object v6, v9

    .line 126
    goto :goto_3

    .line 127
    :goto_2
    const-string v5, ""

    .line 128
    .line 129
    invoke-static {v0, v5, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 130
    .line 131
    .line 132
    goto :goto_0

    .line 133
    :goto_3
    if-eqz v6, :cond_8

    .line 134
    .line 135
    invoke-virtual {p0, p1, p2, v6}, Lׅ/of;->В(II[F)F

    .line 136
    .line 137
    .line 138
    move-result p1

    .line 139
    return p1

    .line 140
    :cond_8
    iput-boolean v3, p0, Lׅ/of;->y:Z

    .line 141
    .line 142
    if-ne p1, v3, :cond_9

    .line 143
    .line 144
    const/4 v2, 0x4

    .line 145
    :cond_9
    iget p1, v1, Lׅ/ju;->р:I

    .line 146
    .line 147
    invoke-static {v2, p2, p1}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_android_index_to_millib(III)F

    .line 148
    .line 149
    .line 150
    move-result p1

    .line 151
    return p1
.end method

.method public В(II[F)F
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/of;->B:Lׅ/ju;

    .line 2
    .line 3
    array-length v1, p3

    .line 4
    const/4 v2, 0x1

    .line 5
    sub-int/2addr v1, v2

    .line 6
    if-gtz p2, :cond_0

    .line 7
    .line 8
    const/high16 p1, -0x39ea0000    # -9600.0f

    .line 9
    .line 10
    return p1

    .line 11
    :cond_0
    if-lt p2, v1, :cond_1

    .line 12
    .line 13
    aget p1, p3, v1

    .line 14
    .line 15
    return p1

    .line 16
    :cond_1
    aget v1, p3, p2

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    cmpg-float v3, v1, v3

    .line 20
    .line 21
    if-nez v3, :cond_8

    .line 22
    .line 23
    const/4 v1, 0x3

    .line 24
    const/4 v3, 0x2

    .line 25
    if-eq p1, v2, :cond_5

    .line 26
    .line 27
    if-eq p1, v3, :cond_4

    .line 28
    .line 29
    if-eq p1, v1, :cond_3

    .line 30
    .line 31
    const/4 v3, 0x5

    .line 32
    if-eq p1, v3, :cond_2

    .line 33
    .line 34
    const/4 v3, 0x3

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    const/16 v3, 0x14

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_3
    const/16 v3, 0xb

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_4
    const/16 v3, 0x8

    .line 43
    .line 44
    :cond_5
    :goto_0
    :try_start_0
    iget-object v4, v0, Lׅ/ju;->В:Landroid/media/AudioManager;

    .line 45
    .line 46
    invoke-virtual {v4, v1, p2, v3}, Landroid/media/AudioManager;->getStreamVolumeDb(III)F

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    invoke-virtual {p0, v3}, Lׅ/of;->K(F)F

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-nez v4, :cond_6

    .line 59
    .line 60
    aput v3, p3, p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    .line 62
    return v3

    .line 63
    :catchall_0
    move-exception p3

    .line 64
    new-instance v3, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    const-string v4, "volumeIndex="

    .line 67
    .line 68
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    const-string v4, "BaseVolumeControllerHelper"

    .line 79
    .line 80
    invoke-static {v4, v3, p3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 81
    .line 82
    .line 83
    :cond_6
    iput-boolean v2, p0, Lׅ/of;->y:Z

    .line 84
    .line 85
    if-ne p1, v2, :cond_7

    .line 86
    .line 87
    const/4 v1, 0x4

    .line 88
    :cond_7
    iget p1, v0, Lׅ/ju;->р:I

    .line 89
    .line 90
    invoke-static {v1, p2, p1}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_android_index_to_millib(III)F

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    return p1

    .line 95
    :cond_8
    return v1
.end method

.method public К(Landroid/content/Intent;I)V
    .locals 2

    .line 1
    iget-object p1, p0, Lׅ/of;->B:Lׅ/ju;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/16 v1, 0xb0

    .line 5
    .line 6
    invoke-virtual {p1, p2, v1, v0}, Lׅ/ju;->P(IILcom/maxmpz/audioplayer/plugin/NativePluginInfo;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public Х()I
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lׅ/of;->B:Lׅ/ju;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ju;->В:Landroid/media/AudioManager;

    .line 4
    .line 5
    const/4 v1, 0x3

    .line 6
    invoke-virtual {v0, v1}, Landroid/media/AudioManager;->getStreamVolume(I)I

    .line 7
    .line 8
    .line 9
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    return v0

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    const-string v1, "BaseVolumeControllerHelper"

    .line 13
    .line 14
    const-string v2, ""

    .line 15
    .line 16
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    return v0
.end method

.method public у(I)I
    .locals 0

    .line 1
    return p1
.end method

.method public х(IZ)I
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/of;->B:Lׅ/ju;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ju;->х:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget-object v1, p0, Lׅ/of;->B:Lׅ/ju;

    .line 7
    .line 8
    iget v2, v1, Lׅ/ju;->X:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    const/4 p2, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p2, -0x1

    .line 15
    :goto_0
    add-int/2addr v2, p2

    .line 16
    monitor-exit v0

    .line 17
    or-int/lit16 p1, p1, 0x80

    .line 18
    .line 19
    const/4 p2, 0x0

    .line 20
    invoke-virtual {v1, v2, p1, p2}, Lׅ/ju;->P(IILcom/maxmpz/audioplayer/plugin/NativePluginInfo;)V

    .line 21
    .line 22
    .line 23
    return v2

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    monitor-exit v0

    .line 26
    throw p1
.end method
