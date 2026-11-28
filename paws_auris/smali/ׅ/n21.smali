.class public final Lׅ/n21;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final K:[J


# instance fields
.field public A:Landroid/media/AudioTrack;

.field public final B:Lׅ/k21;

.field public X:I

.field public x:Lׅ/m21;

.field public y:I

.field public final А:Lׅ/a60;

.field public final В:Landroid/media/AudioManager;

.field public final К:Lׅ/l21;

.field public Х:Z

.field public у:Lׅ/m21;

.field public х:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x7

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    fill-array-data v0, :array_0

    .line 5
    .line 6
    .line 7
    sput-object v0, Lׅ/n21;->K:[J

    .line 8
    .line 9
    return-void

    .line 10
    nop

    .line 11
    :array_0
    .array-data 8
        0x3e8
        0x3e8
        0x7d0
        0x7d0
        0xfa0
        0x1f40
        0x1f40
    .end array-data
.end method

.method public constructor <init>(Landroid/media/AudioManager;Lׅ/k21;Lׅ/a60;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/n21;->В:Landroid/media/AudioManager;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/n21;->B:Lׅ/k21;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/n21;->А:Lׅ/a60;

    .line 9
    .line 10
    new-instance p1, Lׅ/l21;

    .line 11
    .line 12
    invoke-direct {p1, p0}, Lׅ/l21;-><init>(Lׅ/n21;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lׅ/n21;->К:Lׅ/l21;

    .line 16
    .line 17
    invoke-virtual {p0}, Lׅ/n21;->А()Landroid/media/AudioTrack;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Lׅ/n21;->A:Landroid/media/AudioTrack;

    .line 22
    .line 23
    return-void
.end method

.method public static В(ILׅ/n21;)V
    .locals 3

    .line 1
    iget v0, p1, Lׅ/n21;->X:I

    .line 2
    .line 3
    if-eq p0, v0, :cond_0

    .line 4
    .line 5
    goto :goto_2

    .line 6
    :cond_0
    const/4 p0, 0x0

    .line 7
    iput-object p0, p1, Lׅ/n21;->x:Lׅ/m21;

    .line 8
    .line 9
    iget-boolean v0, p1, Lׅ/n21;->х:Z

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    goto :goto_2

    .line 14
    :cond_1
    :try_start_0
    iget-object v0, p1, Lׅ/n21;->A:Landroid/media/AudioTrack;

    .line 15
    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/media/AudioTrack;->getRoutedDevice()Landroid/media/AudioDeviceInfo;

    .line 19
    .line 20
    .line 21
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception p0

    .line 24
    goto :goto_3

    .line 25
    :cond_2
    :goto_0
    if-nez p0, :cond_3

    .line 26
    .line 27
    const-string p0, "Silent media AudioTrack route did not resolve"

    .line 28
    .line 29
    invoke-virtual {p1, p0}, Lׅ/n21;->х(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_3
    invoke-virtual {p0}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    const/4 v1, 0x1

    .line 38
    if-eq v0, v1, :cond_5

    .line 39
    .line 40
    invoke-virtual {p0}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    const/4 v1, 0x2

    .line 45
    if-ne v0, v1, :cond_4

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_4
    invoke-virtual {p0}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    invoke-virtual {p0}, Landroid/media/AudioDeviceInfo;->getProductName()Ljava/lang/CharSequence;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    new-instance v1, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    const-string v2, "Unsafe delayed silent media AudioTrack route type="

    .line 59
    .line 60
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string v0, " product="

    .line 67
    .line 68
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    invoke-virtual {p1, p0}, Lׅ/n21;->х(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    return-void

    .line 82
    :cond_5
    :goto_1
    iget p0, p1, Lׅ/n21;->y:I

    .line 83
    .line 84
    if-nez p0, :cond_6

    .line 85
    .line 86
    :goto_2
    return-void

    .line 87
    :cond_6
    new-instance v0, Ljava/lang/StringBuilder;

    .line 88
    .line 89
    const-string v1, "Silent media AudioTrack route recovered after "

    .line 90
    .line 91
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    const-string p0, " rebuild attempts"

    .line 98
    .line 99
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    const-string v0, "PSSilentMediaTrack"

    .line 107
    .line 108
    invoke-static {v0, p0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 109
    .line 110
    .line 111
    const/4 p0, 0x0

    .line 112
    iput p0, p1, Lׅ/n21;->y:I

    .line 113
    .line 114
    return-void

    .line 115
    :goto_3
    iget-object p1, p1, Lׅ/n21;->А:Lׅ/a60;

    .line 116
    .line 117
    const-string v0, "Failed to query delayed silent media AudioTrack route"

    .line 118
    .line 119
    invoke-virtual {p1, v0, p0}, Lׅ/a60;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/n21;->X:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lׅ/n21;->X:I

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/n21;->x:Lׅ/m21;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    iput-object v1, p0, Lׅ/n21;->x:Lׅ/m21;

    .line 14
    .line 15
    iget-object v1, p0, Lׅ/n21;->B:Lׅ/k21;

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final B()V
    .locals 5

    .line 1
    const-string v0, "playState="

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/n21;->A:Landroid/media/AudioTrack;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/n21;->А:Lׅ/a60;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    :try_start_0
    invoke-virtual {p0}, Lׅ/n21;->А()Landroid/media/AudioTrack;

    .line 10
    .line 11
    .line 12
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    iput-object v1, p0, Lׅ/n21;->A:Landroid/media/AudioTrack;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    const-string v1, "Failed to prepare silent media AudioTrack"

    .line 18
    .line 19
    invoke-virtual {v2, v1, v0}, Lׅ/a60;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    :goto_0
    :try_start_1
    invoke-virtual {v1}, Landroid/media/AudioTrack;->play()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Landroid/media/AudioTrack;->getPlayState()I

    .line 27
    .line 28
    .line 29
    move-result v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 30
    const/4 v4, 0x3

    .line 31
    if-ne v3, v4, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0}, Lׅ/n21;->y()V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    :try_start_2
    new-instance v3, Ljava/lang/IllegalStateException;

    .line 38
    .line 39
    invoke-virtual {v1}, Landroid/media/AudioTrack;->getPlayState()I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    new-instance v4, Ljava/lang/StringBuilder;

    .line 44
    .line 45
    invoke-direct {v4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-direct {v3, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 59
    :catchall_1
    move-exception v0

    .line 60
    const-string v1, "Failed to play silent media AudioTrack"

    .line 61
    .line 62
    invoke-virtual {v2, v1, v0}, Lׅ/a60;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public final X()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lׅ/n21;->A()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/n21;->A:Landroid/media/AudioTrack;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_0
    const/4 v1, 0x0

    .line 10
    iput-object v1, p0, Lׅ/n21;->A:Landroid/media/AudioTrack;

    .line 11
    .line 12
    iget-boolean v1, p0, Lׅ/n21;->Х:Z

    .line 13
    .line 14
    const-string v2, "PSSilentMediaTrack"

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    iput-boolean v1, p0, Lׅ/n21;->Х:Z

    .line 20
    .line 21
    :try_start_0
    iget-object v1, p0, Lׅ/n21;->К:Lׅ/l21;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroid/media/AudioTrack;->removeOnRoutingChangedListener(Landroid/media/AudioTrack$OnRoutingChangedListener;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception v1

    .line 28
    const-string v3, "Failed to remove silent media AudioTrack routing listener"

    .line 29
    .line 30
    invoke-static {v2, v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 31
    .line 32
    .line 33
    :cond_1
    :goto_0
    :try_start_1
    invoke-virtual {v0}, Landroid/media/AudioTrack;->release()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :catchall_1
    move-exception v0

    .line 38
    const-string v1, "Failed to release silent media AudioTrack"

    .line 39
    .line 40
    invoke-static {v2, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 41
    .line 42
    .line 43
    :goto_1
    return-void
.end method

.method public final x(Landroid/media/AudioTrack;)Z
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/n21;->В:Landroid/media/AudioManager;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-virtual {v0, v1}, Landroid/media/AudioManager;->getDevices(I)[Landroid/media/AudioDeviceInfo;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    new-instance v2, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    array-length v3, v0

    .line 14
    const/4 v4, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    :goto_0
    if-ge v5, v3, :cond_1

    .line 17
    .line 18
    aget-object v6, v0, v5

    .line 19
    .line 20
    invoke-virtual {v6}, Landroid/media/AudioDeviceInfo;->isSink()Z

    .line 21
    .line 22
    .line 23
    move-result v7

    .line 24
    if-eqz v7, :cond_0

    .line 25
    .line 26
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    :cond_0
    add-int/lit8 v5, v5, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    const/4 v3, 0x0

    .line 37
    :cond_2
    const/4 v5, 0x0

    .line 38
    const/4 v6, 0x1

    .line 39
    if-ge v3, v0, :cond_3

    .line 40
    .line 41
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v7

    .line 45
    add-int/lit8 v3, v3, 0x1

    .line 46
    .line 47
    invoke-static {v7}, Lׅ/qx0;->А(Ljava/lang/Object;)Landroid/media/AudioDeviceInfo;

    .line 48
    .line 49
    .line 50
    move-result-object v8

    .line 51
    invoke-virtual {v8}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 52
    .line 53
    .line 54
    move-result v8

    .line 55
    if-ne v8, v6, :cond_2

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    move-object v7, v5

    .line 59
    :goto_1
    invoke-static {v7}, Lׅ/qx0;->А(Ljava/lang/Object;)Landroid/media/AudioDeviceInfo;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    const/4 v7, 0x0

    .line 68
    :cond_4
    if-ge v7, v3, :cond_5

    .line 69
    .line 70
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v8

    .line 74
    add-int/lit8 v7, v7, 0x1

    .line 75
    .line 76
    invoke-static {v8}, Lׅ/qx0;->А(Ljava/lang/Object;)Landroid/media/AudioDeviceInfo;

    .line 77
    .line 78
    .line 79
    move-result-object v9

    .line 80
    invoke-virtual {v9}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 81
    .line 82
    .line 83
    move-result v9

    .line 84
    if-ne v9, v1, :cond_4

    .line 85
    .line 86
    move-object v5, v8

    .line 87
    :cond_5
    invoke-static {v5}, Lׅ/qx0;->А(Ljava/lang/Object;)Landroid/media/AudioDeviceInfo;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    if-eqz v0, :cond_6

    .line 92
    .line 93
    invoke-virtual {p1, v0}, Landroid/media/AudioTrack;->setPreferredDevice(Landroid/media/AudioDeviceInfo;)Z

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    if-eqz v0, :cond_6

    .line 98
    .line 99
    goto :goto_2

    .line 100
    :cond_6
    if-eqz v1, :cond_7

    .line 101
    .line 102
    invoke-virtual {p1, v1}, Landroid/media/AudioTrack;->setPreferredDevice(Landroid/media/AudioDeviceInfo;)Z

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    if-eqz p1, :cond_7

    .line 107
    .line 108
    :goto_2
    return v6

    .line 109
    :cond_7
    return v4
.end method

.method public final y()V
    .locals 7

    .line 1
    iget-boolean v0, p0, Lׅ/n21;->х:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_2

    .line 6
    :cond_0
    :try_start_0
    iget-object v0, p0, Lׅ/n21;->A:Landroid/media/AudioTrack;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/media/AudioTrack;->getRoutedDevice()Landroid/media/AudioDeviceInfo;

    .line 11
    .line 12
    .line 13
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    goto :goto_3

    .line 17
    :cond_1
    const/4 v0, 0x0

    .line 18
    :goto_0
    const-wide/16 v1, 0x3e8

    .line 19
    .line 20
    iget-object v3, p0, Lׅ/n21;->B:Lׅ/k21;

    .line 21
    .line 22
    const/4 v4, 0x1

    .line 23
    if-nez v0, :cond_3

    .line 24
    .line 25
    iget-object v0, p0, Lׅ/n21;->x:Lׅ/m21;

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    goto :goto_2

    .line 30
    :cond_2
    iget v0, p0, Lׅ/n21;->X:I

    .line 31
    .line 32
    add-int/2addr v0, v4

    .line 33
    iput v0, p0, Lׅ/n21;->X:I

    .line 34
    .line 35
    new-instance v4, Lׅ/m21;

    .line 36
    .line 37
    const/4 v5, 0x0

    .line 38
    invoke-direct {v4, v0, p0, v5}, Lׅ/m21;-><init>(ILׅ/n21;I)V

    .line 39
    .line 40
    .line 41
    iput-object v4, p0, Lׅ/n21;->x:Lׅ/m21;

    .line 42
    .line 43
    invoke-virtual {v3, v4, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_3
    invoke-virtual {v0}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    if-eq v5, v4, :cond_5

    .line 52
    .line 53
    invoke-virtual {v0}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    const/4 v6, 0x2

    .line 58
    if-ne v5, v6, :cond_4

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_4
    invoke-virtual {v0}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    invoke-virtual {v0}, Landroid/media/AudioDeviceInfo;->getProductName()Ljava/lang/CharSequence;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    new-instance v2, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    const-string v3, "Unsafe silent media AudioTrack route type="

    .line 72
    .line 73
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    const-string v1, " product="

    .line 80
    .line 81
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {p0, v0}, Lׅ/n21;->х(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    return-void

    .line 95
    :cond_5
    :goto_1
    iget v0, p0, Lׅ/n21;->y:I

    .line 96
    .line 97
    if-lez v0, :cond_7

    .line 98
    .line 99
    iget-object v0, p0, Lׅ/n21;->x:Lׅ/m21;

    .line 100
    .line 101
    if-eqz v0, :cond_6

    .line 102
    .line 103
    :goto_2
    return-void

    .line 104
    :cond_6
    iget v0, p0, Lׅ/n21;->X:I

    .line 105
    .line 106
    add-int/2addr v0, v4

    .line 107
    iput v0, p0, Lׅ/n21;->X:I

    .line 108
    .line 109
    new-instance v4, Lׅ/m21;

    .line 110
    .line 111
    const/4 v5, 0x0

    .line 112
    invoke-direct {v4, v0, p0, v5}, Lׅ/m21;-><init>(ILׅ/n21;I)V

    .line 113
    .line 114
    .line 115
    iput-object v4, p0, Lׅ/n21;->x:Lׅ/m21;

    .line 116
    .line 117
    invoke-virtual {v3, v4, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 118
    .line 119
    .line 120
    return-void

    .line 121
    :cond_7
    invoke-virtual {p0}, Lׅ/n21;->A()V

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :goto_3
    iget-object v1, p0, Lׅ/n21;->А:Lׅ/a60;

    .line 126
    .line 127
    const-string v2, "Failed to query silent media AudioTrack route"

    .line 128
    .line 129
    invoke-virtual {v1, v2, v0}, Lׅ/a60;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    return-void
.end method

.method public final А()Landroid/media/AudioTrack;
    .locals 14

    .line 1
    iget-object v0, p0, Lׅ/n21;->К:Lׅ/l21;

    .line 2
    .line 3
    const-string v1, "setVolume="

    .line 4
    .line 5
    const-string v2, "setLoopPoints="

    .line 6
    .line 7
    const-string v3, "state after write="

    .line 8
    .line 9
    const-string v4, "written="

    .line 10
    .line 11
    const-string v5, "initial state="

    .line 12
    .line 13
    const v6, 0xbb80

    .line 14
    .line 15
    .line 16
    const/16 v7, 0xc

    .line 17
    .line 18
    const/4 v8, 0x2

    .line 19
    invoke-static {v6, v7, v8}, Landroid/media/AudioTrack;->getMinBufferSize(III)I

    .line 20
    .line 21
    .line 22
    move-result v9

    .line 23
    const/4 v10, 0x0

    .line 24
    invoke-static {v10, v9}, Ljava/lang/Math;->max(II)I

    .line 25
    .line 26
    .line 27
    move-result v9

    .line 28
    const v11, 0x17700

    .line 29
    .line 30
    .line 31
    invoke-static {v11, v9}, Ljava/lang/Math;->max(II)I

    .line 32
    .line 33
    .line 34
    move-result v9

    .line 35
    add-int/lit8 v9, v9, 0x3

    .line 36
    .line 37
    div-int/lit8 v9, v9, 0x4

    .line 38
    .line 39
    mul-int/lit8 v9, v9, 0x4

    .line 40
    .line 41
    new-instance v11, Landroid/media/AudioTrack$Builder;

    .line 42
    .line 43
    invoke-direct {v11}, Landroid/media/AudioTrack$Builder;-><init>()V

    .line 44
    .line 45
    .line 46
    new-instance v12, Landroid/media/AudioAttributes$Builder;

    .line 47
    .line 48
    invoke-direct {v12}, Landroid/media/AudioAttributes$Builder;-><init>()V

    .line 49
    .line 50
    .line 51
    const/4 v13, 0x1

    .line 52
    invoke-virtual {v12, v13}, Landroid/media/AudioAttributes$Builder;->setUsage(I)Landroid/media/AudioAttributes$Builder;

    .line 53
    .line 54
    .line 55
    move-result-object v12

    .line 56
    invoke-virtual {v12, v8}, Landroid/media/AudioAttributes$Builder;->setContentType(I)Landroid/media/AudioAttributes$Builder;

    .line 57
    .line 58
    .line 59
    move-result-object v12

    .line 60
    invoke-virtual {v12}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    .line 61
    .line 62
    .line 63
    move-result-object v12

    .line 64
    invoke-virtual {v11, v12}, Landroid/media/AudioTrack$Builder;->setAudioAttributes(Landroid/media/AudioAttributes;)Landroid/media/AudioTrack$Builder;

    .line 65
    .line 66
    .line 67
    move-result-object v11

    .line 68
    new-instance v12, Landroid/media/AudioFormat$Builder;

    .line 69
    .line 70
    invoke-direct {v12}, Landroid/media/AudioFormat$Builder;-><init>()V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v12, v8}, Landroid/media/AudioFormat$Builder;->setEncoding(I)Landroid/media/AudioFormat$Builder;

    .line 74
    .line 75
    .line 76
    move-result-object v12

    .line 77
    invoke-virtual {v12, v6}, Landroid/media/AudioFormat$Builder;->setSampleRate(I)Landroid/media/AudioFormat$Builder;

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    invoke-virtual {v6, v7}, Landroid/media/AudioFormat$Builder;->setChannelMask(I)Landroid/media/AudioFormat$Builder;

    .line 82
    .line 83
    .line 84
    move-result-object v6

    .line 85
    invoke-virtual {v6}, Landroid/media/AudioFormat$Builder;->build()Landroid/media/AudioFormat;

    .line 86
    .line 87
    .line 88
    move-result-object v6

    .line 89
    invoke-virtual {v11, v6}, Landroid/media/AudioTrack$Builder;->setAudioFormat(Landroid/media/AudioFormat;)Landroid/media/AudioTrack$Builder;

    .line 90
    .line 91
    .line 92
    move-result-object v6

    .line 93
    invoke-virtual {v6, v10}, Landroid/media/AudioTrack$Builder;->setTransferMode(I)Landroid/media/AudioTrack$Builder;

    .line 94
    .line 95
    .line 96
    move-result-object v6

    .line 97
    invoke-virtual {v6, v9}, Landroid/media/AudioTrack$Builder;->setBufferSizeInBytes(I)Landroid/media/AudioTrack$Builder;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 102
    .line 103
    const/16 v11, 0x1a

    .line 104
    .line 105
    if-lt v7, v11, :cond_0

    .line 106
    .line 107
    invoke-virtual {v6, v8}, Landroid/media/AudioTrack$Builder;->setPerformanceMode(I)Landroid/media/AudioTrack$Builder;

    .line 108
    .line 109
    .line 110
    :cond_0
    invoke-virtual {v6}, Landroid/media/AudioTrack$Builder;->build()Landroid/media/AudioTrack;

    .line 111
    .line 112
    .line 113
    move-result-object v6

    .line 114
    :try_start_0
    invoke-virtual {v6}, Landroid/media/AudioTrack;->getState()I

    .line 115
    .line 116
    .line 117
    move-result v7

    .line 118
    if-ne v7, v8, :cond_6

    .line 119
    .line 120
    invoke-virtual {p0, v6}, Lׅ/n21;->x(Landroid/media/AudioTrack;)Z

    .line 121
    .line 122
    .line 123
    move-result v5

    .line 124
    if-eqz v5, :cond_5

    .line 125
    .line 126
    new-array v5, v9, [B

    .line 127
    .line 128
    invoke-virtual {v6, v5, v10, v9, v10}, Landroid/media/AudioTrack;->write([BIII)I

    .line 129
    .line 130
    .line 131
    move-result v5

    .line 132
    if-ne v5, v9, :cond_4

    .line 133
    .line 134
    invoke-virtual {v6}, Landroid/media/AudioTrack;->getState()I

    .line 135
    .line 136
    .line 137
    move-result v4

    .line 138
    if-ne v4, v13, :cond_3

    .line 139
    .line 140
    div-int/lit8 v9, v9, 0x4

    .line 141
    .line 142
    const/4 v3, -0x1

    .line 143
    invoke-virtual {v6, v10, v9, v3}, Landroid/media/AudioTrack;->setLoopPoints(III)I

    .line 144
    .line 145
    .line 146
    move-result v3

    .line 147
    if-nez v3, :cond_2

    .line 148
    .line 149
    const v2, 0x3dcccccd    # 0.1f

    .line 150
    .line 151
    .line 152
    invoke-virtual {v6, v2}, Landroid/media/AudioTrack;->setVolume(F)I

    .line 153
    .line 154
    .line 155
    move-result v2

    .line 156
    if-nez v2, :cond_1

    .line 157
    .line 158
    iget-object v1, p0, Lׅ/n21;->B:Lׅ/k21;

    .line 159
    .line 160
    invoke-virtual {v6, v0, v1}, Landroid/media/AudioTrack;->addOnRoutingChangedListener(Landroid/media/AudioTrack$OnRoutingChangedListener;Landroid/os/Handler;)V

    .line 161
    .line 162
    .line 163
    iput-boolean v13, p0, Lׅ/n21;->Х:Z

    .line 164
    .line 165
    return-object v6

    .line 166
    :catchall_0
    move-exception v1

    .line 167
    goto :goto_0

    .line 168
    :cond_1
    new-instance v3, Ljava/lang/IllegalStateException;

    .line 169
    .line 170
    new-instance v4, Ljava/lang/StringBuilder;

    .line 171
    .line 172
    invoke-direct {v4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v1

    .line 182
    invoke-direct {v3, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    throw v3

    .line 186
    :cond_2
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 187
    .line 188
    new-instance v4, Ljava/lang/StringBuilder;

    .line 189
    .line 190
    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 194
    .line 195
    .line 196
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    throw v1

    .line 204
    :cond_3
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 205
    .line 206
    invoke-virtual {v6}, Landroid/media/AudioTrack;->getState()I

    .line 207
    .line 208
    .line 209
    move-result v2

    .line 210
    new-instance v4, Ljava/lang/StringBuilder;

    .line 211
    .line 212
    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v2

    .line 222
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    throw v1

    .line 226
    :cond_4
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 227
    .line 228
    new-instance v2, Ljava/lang/StringBuilder;

    .line 229
    .line 230
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    const-string v3, " expected="

    .line 237
    .line 238
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 239
    .line 240
    .line 241
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 242
    .line 243
    .line 244
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v2

    .line 248
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    throw v1

    .line 252
    :cond_5
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 253
    .line 254
    const-string v2, "No accepted built-in AudioTrack route"

    .line 255
    .line 256
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    throw v1

    .line 260
    :cond_6
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 261
    .line 262
    invoke-virtual {v6}, Landroid/media/AudioTrack;->getState()I

    .line 263
    .line 264
    .line 265
    move-result v2

    .line 266
    new-instance v3, Ljava/lang/StringBuilder;

    .line 267
    .line 268
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 272
    .line 273
    .line 274
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v2

    .line 278
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    throw v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 282
    :goto_0
    iget-boolean v2, p0, Lׅ/n21;->Х:Z

    .line 283
    .line 284
    if-eqz v2, :cond_7

    .line 285
    .line 286
    iput-boolean v10, p0, Lׅ/n21;->Х:Z

    .line 287
    .line 288
    :try_start_1
    invoke-virtual {v6, v0}, Landroid/media/AudioTrack;->removeOnRoutingChangedListener(Landroid/media/AudioTrack$OnRoutingChangedListener;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 289
    .line 290
    .line 291
    goto :goto_1

    .line 292
    :catchall_1
    move-exception v0

    .line 293
    invoke-static {v1, v0}, Lkotlin/LazyKt;->В(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 294
    .line 295
    .line 296
    :cond_7
    :goto_1
    :try_start_2
    invoke-virtual {v6}, Landroid/media/AudioTrack;->release()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 297
    .line 298
    .line 299
    goto :goto_2

    .line 300
    :catchall_2
    move-exception v0

    .line 301
    invoke-static {v1, v0}, Lkotlin/LazyKt;->В(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 302
    .line 303
    .line 304
    :goto_2
    throw v1
.end method

.method public final Х()V
    .locals 4

    .line 1
    const-string v0, "playState="

    .line 2
    .line 3
    iget-boolean v1, p0, Lׅ/n21;->х:Z

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    const/4 v1, 0x0

    .line 9
    iput-boolean v1, p0, Lׅ/n21;->х:Z

    .line 10
    .line 11
    iget v2, p0, Lׅ/n21;->X:I

    .line 12
    .line 13
    add-int/lit8 v2, v2, 0x1

    .line 14
    .line 15
    iput v2, p0, Lׅ/n21;->X:I

    .line 16
    .line 17
    iget-object v2, p0, Lׅ/n21;->у:Lׅ/m21;

    .line 18
    .line 19
    if-nez v2, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 v3, 0x0

    .line 23
    iput-object v3, p0, Lׅ/n21;->у:Lׅ/m21;

    .line 24
    .line 25
    iget-object v3, p0, Lׅ/n21;->B:Lׅ/k21;

    .line 26
    .line 27
    invoke-virtual {v3, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    invoke-virtual {p0}, Lׅ/n21;->A()V

    .line 31
    .line 32
    .line 33
    iput v1, p0, Lׅ/n21;->y:I

    .line 34
    .line 35
    iget-object v1, p0, Lׅ/n21;->A:Landroid/media/AudioTrack;

    .line 36
    .line 37
    if-nez v1, :cond_2

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    :try_start_0
    invoke-virtual {v1}, Landroid/media/AudioTrack;->pause()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1}, Landroid/media/AudioTrack;->getPlayState()I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    const/4 v3, 0x2

    .line 48
    if-ne v2, v3, :cond_3

    .line 49
    .line 50
    :goto_1
    return-void

    .line 51
    :cond_3
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 52
    .line 53
    invoke-virtual {v1}, Landroid/media/AudioTrack;->getPlayState()I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    new-instance v3, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    throw v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 73
    :catchall_0
    move-exception v0

    .line 74
    iget-object v1, p0, Lׅ/n21;->А:Lׅ/a60;

    .line 75
    .line 76
    const-string v2, "Failed to pause silent media AudioTrack"

    .line 77
    .line 78
    invoke-virtual {v1, v2, v0}, Lׅ/a60;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    return-void
.end method

.method public final х(Ljava/lang/String;)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lׅ/n21;->X()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lׅ/n21;->y:I

    .line 5
    .line 6
    const/4 v1, 0x7

    .line 7
    if-lt v0, v1, :cond_0

    .line 8
    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string p1, " - exhausted "

    .line 18
    .line 19
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string p1, " rebuild attempts"

    .line 26
    .line 27
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    const/4 v0, 0x0

    .line 35
    iget-object v1, p0, Lׅ/n21;->А:Lׅ/a60;

    .line 36
    .line 37
    invoke-virtual {v1, p1, v0}, Lׅ/a60;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_0
    iget p1, p0, Lׅ/n21;->X:I

    .line 42
    .line 43
    add-int/lit8 p1, p1, 0x1

    .line 44
    .line 45
    iput p1, p0, Lׅ/n21;->X:I

    .line 46
    .line 47
    new-instance v1, Lׅ/m21;

    .line 48
    .line 49
    const/4 v2, 0x1

    .line 50
    invoke-direct {v1, p1, p0, v2}, Lׅ/m21;-><init>(ILׅ/n21;I)V

    .line 51
    .line 52
    .line 53
    iput-object v1, p0, Lׅ/n21;->у:Lׅ/m21;

    .line 54
    .line 55
    iget-object p1, p0, Lׅ/n21;->B:Lׅ/k21;

    .line 56
    .line 57
    sget-object v2, Lׅ/n21;->K:[J

    .line 58
    .line 59
    aget-wide v3, v2, v0

    .line 60
    .line 61
    invoke-virtual {p1, v1, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 62
    .line 63
    .line 64
    return-void
.end method
