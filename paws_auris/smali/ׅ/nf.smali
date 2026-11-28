.class public abstract Lׅ/nf;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/e92;


# instance fields
.field public A:I

.field public final B:Lׅ/wv;

.field public X:[F

.field public x:Z

.field public y:Z


# direct methods
.method public constructor <init>(Lׅ/wv;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/nf;->B:Lׅ/wv;

    .line 5
    .line 6
    const/16 p1, 0xff

    .line 7
    .line 8
    iput p1, p0, Lׅ/nf;->A:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final A(II)F
    .locals 10

    .line 1
    iget-boolean v0, p0, Lׅ/nf;->y:Z

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/nf;->B:Lׅ/wv;

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    const/4 v3, 0x1

    .line 7
    if-nez v0, :cond_7

    .line 8
    .line 9
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 10
    .line 11
    const/16 v4, 0x1c

    .line 12
    .line 13
    if-lt v0, v4, :cond_7

    .line 14
    .line 15
    iget-object v0, v1, Lׅ/wv;->В:Landroid/media/AudioManager;

    .line 16
    .line 17
    iget v4, p0, Lׅ/nf;->A:I

    .line 18
    .line 19
    if-ne p1, v4, :cond_0

    .line 20
    .line 21
    iget-object v4, p0, Lׅ/nf;->X:[F

    .line 22
    .line 23
    if-eqz v4, :cond_0

    .line 24
    .line 25
    goto :goto_2

    .line 26
    :cond_0
    iput p1, p0, Lׅ/nf;->A:I

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Landroid/media/AudioManager;->getStreamMaxVolume(I)I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    const/4 v5, 0x2

    .line 33
    const/4 v6, 0x0

    .line 34
    if-ge v4, v5, :cond_1

    .line 35
    .line 36
    :goto_0
    move-object v4, v6

    .line 37
    goto :goto_2

    .line 38
    :cond_1
    if-eq p1, v3, :cond_5

    .line 39
    .line 40
    if-eq p1, v5, :cond_4

    .line 41
    .line 42
    if-eq p1, v2, :cond_3

    .line 43
    .line 44
    const/4 v5, 0x5

    .line 45
    if-eq p1, v5, :cond_2

    .line 46
    .line 47
    const/4 v5, 0x3

    .line 48
    goto :goto_1

    .line 49
    :cond_2
    const/16 v5, 0x14

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_3
    const/16 v5, 0xb

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_4
    const/16 v5, 0x8

    .line 56
    .line 57
    :cond_5
    :goto_1
    add-int/lit8 v7, v4, 0x1

    .line 58
    .line 59
    :try_start_0
    new-array v7, v7, [F

    .line 60
    .line 61
    const/high16 v8, -0x39ea0000    # -9600.0f

    .line 62
    .line 63
    const/4 v9, 0x0

    .line 64
    aput v8, v7, v9

    .line 65
    .line 66
    const/4 v8, 0x0

    .line 67
    aput v8, v7, v4

    .line 68
    .line 69
    invoke-virtual {v0, v2, v4, v5}, Landroid/media/AudioManager;->getStreamVolumeDb(III)F

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    const v4, 0x3dcccccd    # 0.1f

    .line 74
    .line 75
    .line 76
    cmpl-float v0, v0, v4

    .line 77
    .line 78
    if-lez v0, :cond_6

    .line 79
    .line 80
    const/4 v9, 0x1

    .line 81
    :cond_6
    iput-boolean v9, p0, Lׅ/nf;->x:Z

    .line 82
    .line 83
    iput-object v7, p0, Lׅ/nf;->X:[F
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 84
    .line 85
    move-object v4, v7

    .line 86
    goto :goto_2

    .line 87
    :catchall_0
    move-exception v0

    .line 88
    const-string v4, "BaseVolumeControllerHelper"

    .line 89
    .line 90
    const-string v5, ""

    .line 91
    .line 92
    invoke-static {v4, v5, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :goto_2
    if-eqz v4, :cond_7

    .line 97
    .line 98
    invoke-virtual {p0, p1, p2, v4}, Lׅ/nf;->В(II[F)F

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    return p1

    .line 103
    :cond_7
    iput-boolean v3, p0, Lׅ/nf;->y:Z

    .line 104
    .line 105
    if-ne p1, v3, :cond_8

    .line 106
    .line 107
    const/4 v2, 0x4

    .line 108
    :cond_8
    iget p1, v1, Lׅ/wv;->H:I

    .line 109
    .line 110
    invoke-static {v2, p2, p1}, Lcom/auris/audioplayer/jni/NativeUtils;->native_android_index_to_millib(III)F

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    return p1
.end method

.method public synthetic B()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public x()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lׅ/nf;->y:Z

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    iput-object v1, p0, Lׅ/nf;->X:[F

    .line 6
    .line 7
    iput-boolean v0, p0, Lׅ/nf;->x:Z

    .line 8
    .line 9
    return-void
.end method

.method public y(II)V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lׅ/nf;->B:Lׅ/wv;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/wv;->В:Landroid/media/AudioManager;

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

.method public А(JZI)V
    .locals 0

    .line 1
    return-void
.end method

.method public В(II[F)F
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/nf;->B:Lׅ/wv;

    .line 2
    .line 3
    array-length v1, p3

    .line 4
    const/4 v2, 0x1

    .line 5
    sub-int/2addr v1, v2

    .line 6
    const/high16 v3, -0x39ea0000    # -9600.0f

    .line 7
    .line 8
    if-gtz p2, :cond_0

    .line 9
    .line 10
    return v3

    .line 11
    :cond_0
    const/4 v4, 0x0

    .line 12
    if-lt p2, v1, :cond_1

    .line 13
    .line 14
    return v4

    .line 15
    :cond_1
    aget v1, p3, p2

    .line 16
    .line 17
    cmpg-float v5, v1, v4

    .line 18
    .line 19
    if-nez v5, :cond_a

    .line 20
    .line 21
    const/4 v1, 0x3

    .line 22
    const/4 v5, 0x2

    .line 23
    if-eq p1, v2, :cond_5

    .line 24
    .line 25
    if-eq p1, v5, :cond_4

    .line 26
    .line 27
    if-eq p1, v1, :cond_3

    .line 28
    .line 29
    const/4 v5, 0x5

    .line 30
    if-eq p1, v5, :cond_2

    .line 31
    .line 32
    const/4 v5, 0x3

    .line 33
    goto :goto_0

    .line 34
    :cond_2
    const/16 v5, 0x14

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_3
    const/16 v5, 0xb

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_4
    const/16 v5, 0x8

    .line 41
    .line 42
    :cond_5
    :goto_0
    :try_start_0
    iget-object v6, v0, Lׅ/wv;->В:Landroid/media/AudioManager;

    .line 43
    .line 44
    invoke-virtual {v6, v1, p2, v5}, Landroid/media/AudioManager;->getStreamVolumeDb(III)F

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    iget-boolean v6, p0, Lׅ/nf;->x:Z

    .line 49
    .line 50
    if-eqz v6, :cond_7

    .line 51
    .line 52
    const v6, 0x358637bd    # 1.0E-6f

    .line 53
    .line 54
    .line 55
    cmpg-float v6, v5, v6

    .line 56
    .line 57
    if-gez v6, :cond_6

    .line 58
    .line 59
    const/high16 v5, -0x39ea0000    # -9600.0f

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_6
    float-to-double v5, v5

    .line 63
    invoke-static {v5, v6}, Ljava/lang/Math;->log10(D)D

    .line 64
    .line 65
    .line 66
    move-result-wide v5

    .line 67
    const-wide/high16 v7, 0x4034000000000000L    # 20.0

    .line 68
    .line 69
    mul-double v5, v5, v7

    .line 70
    .line 71
    const-wide/high16 v7, 0x4059000000000000L    # 100.0

    .line 72
    .line 73
    mul-double v5, v5, v7

    .line 74
    .line 75
    double-to-float v5, v5

    .line 76
    goto :goto_1

    .line 77
    :catchall_0
    move-exception p3

    .line 78
    goto :goto_2

    .line 79
    :cond_7
    const/high16 v6, 0x42c80000    # 100.0f

    .line 80
    .line 81
    mul-float v5, v5, v6

    .line 82
    .line 83
    :goto_1
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    .line 84
    .line 85
    .line 86
    move-result v6

    .line 87
    const v7, 0x7f7fffff    # Float.MAX_VALUE

    .line 88
    .line 89
    .line 90
    cmpg-float v6, v6, v7

    .line 91
    .line 92
    if-gtz v6, :cond_8

    .line 93
    .line 94
    invoke-static {v5, v3, v4}, Lcom/auris/utils/Utils;->y(FFF)F

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    aput v3, p3, p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 99
    .line 100
    return v3

    .line 101
    :goto_2
    new-instance v3, Ljava/lang/StringBuilder;

    .line 102
    .line 103
    const-string v4, "volumeIndex="

    .line 104
    .line 105
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    const-string v4, "BaseVolumeControllerHelper"

    .line 116
    .line 117
    invoke-static {v4, v3, p3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 118
    .line 119
    .line 120
    :cond_8
    iput-boolean v2, p0, Lׅ/nf;->y:Z

    .line 121
    .line 122
    if-ne p1, v2, :cond_9

    .line 123
    .line 124
    const/4 v1, 0x4

    .line 125
    :cond_9
    iget p1, v0, Lׅ/wv;->H:I

    .line 126
    .line 127
    invoke-static {v1, p2, p1}, Lcom/auris/audioplayer/jni/NativeUtils;->native_android_index_to_millib(III)F

    .line 128
    .line 129
    .line 130
    move-result p1

    .line 131
    return p1

    .line 132
    :cond_a
    return v1
.end method

.method public К(Landroid/content/Intent;I)V
    .locals 2

    .line 1
    iget-object p1, p0, Lׅ/nf;->B:Lׅ/wv;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/16 v1, 0xb0

    .line 5
    .line 6
    invoke-virtual {p1, p2, v1, v0}, Lׅ/wv;->К(IILcom/auris/audioplayer/plugin/NativePluginInfo;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public Х()I
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lׅ/nf;->B:Lׅ/wv;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/wv;->В:Landroid/media/AudioManager;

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

.method public synthetic у(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public х(IZ)I
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/nf;->B:Lׅ/wv;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/wv;->х:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget-object v1, p0, Lׅ/nf;->B:Lׅ/wv;

    .line 7
    .line 8
    iget v2, v1, Lׅ/wv;->X:I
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
    invoke-virtual {v1, v2, p1, p2}, Lׅ/wv;->К(IILcom/auris/audioplayer/plugin/NativePluginInfo;)V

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
