.class public final Lׅ/d21;
.super Landroid/media/AudioDeviceCallback;
.source "_"


# instance fields
.field public final В:Lׅ/c21;


# direct methods
.method public constructor <init>(Lׅ/c21;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/media/AudioDeviceCallback;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/d21;->В:Lׅ/c21;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onAudioDevicesAdded([Landroid/media/AudioDeviceInfo;)V
    .locals 5

    .line 1
    if-eqz p1, :cond_8

    .line 2
    .line 3
    invoke-static {p1}, Lׅ/i21;->H([Landroid/media/AudioDeviceInfo;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_4

    .line 10
    :cond_0
    iget-object v0, p0, Lׅ/d21;->В:Lׅ/c21;

    .line 11
    .line 12
    iget v0, v0, Lׅ/c21;->р:I

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    const/4 v2, 0x0

    .line 16
    if-ne v0, v1, :cond_3

    .line 17
    .line 18
    sget-boolean v0, Lׅ/s41;->В:Z

    .line 19
    .line 20
    if-eqz v0, :cond_4

    .line 21
    .line 22
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 23
    .line 24
    const/16 v1, 0x1d

    .line 25
    .line 26
    if-gt v0, v1, :cond_4

    .line 27
    .line 28
    sget-object v0, Lׅ/i21;->А:[I

    .line 29
    .line 30
    array-length v1, p1

    .line 31
    if-nez v1, :cond_1

    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    aget-object v1, p1, v2

    .line 36
    .line 37
    :goto_0
    if-eqz v1, :cond_2

    .line 38
    .line 39
    invoke-virtual {v1}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    const/4 v1, -0x1

    .line 45
    :goto_1
    invoke-static {v0, v1}, Lkotlin/collections/ArraysKt;->A([II)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_4

    .line 50
    .line 51
    :cond_3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 52
    .line 53
    const/16 v1, 0x23

    .line 54
    .line 55
    if-lt v0, v1, :cond_7

    .line 56
    .line 57
    array-length v0, p1

    .line 58
    const/4 v1, 0x0

    .line 59
    :goto_2
    if-ge v1, v0, :cond_7

    .line 60
    .line 61
    aget-object v3, p1, v1

    .line 62
    .line 63
    sget-object v4, Lׅ/i21;->В:[I

    .line 64
    .line 65
    invoke-virtual {v3}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    invoke-static {v4, v3}, Lkotlin/collections/ArraysKt;->A([II)Z

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    if-eqz v3, :cond_6

    .line 74
    .line 75
    :cond_4
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 76
    .line 77
    const/16 v0, 0x1e

    .line 78
    .line 79
    if-lt p1, v0, :cond_5

    .line 80
    .line 81
    const/16 p1, 0x1f4

    .line 82
    .line 83
    const/16 v2, 0x1f4

    .line 84
    .line 85
    goto :goto_3

    .line 86
    :cond_5
    const/16 p1, 0x3e8

    .line 87
    .line 88
    const/16 v2, 0x3e8

    .line 89
    .line 90
    goto :goto_3

    .line 91
    :cond_6
    add-int/lit8 v1, v1, 0x1

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_7
    :goto_3
    iget-object p1, p0, Lׅ/d21;->В:Lׅ/c21;

    .line 95
    .line 96
    iget-object p1, p1, Lׅ/c21;->у:Lׅ/x8;

    .line 97
    .line 98
    const/4 v0, 0x1

    .line 99
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 100
    .line 101
    .line 102
    iget-object p1, p0, Lׅ/d21;->В:Lׅ/c21;

    .line 103
    .line 104
    iget-object p1, p1, Lׅ/c21;->у:Lׅ/x8;

    .line 105
    .line 106
    int-to-long v1, v2

    .line 107
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 108
    .line 109
    .line 110
    :cond_8
    :goto_4
    return-void
.end method

.method public final onAudioDevicesRemoved([Landroid/media/AudioDeviceInfo;)V
    .locals 3

    .line 1
    invoke-static {p1}, Lׅ/i21;->H([Landroid/media/AudioDeviceInfo;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object p1, p0, Lׅ/d21;->В:Lׅ/c21;

    .line 9
    .line 10
    iget-object p1, p1, Lׅ/c21;->у:Lׅ/x8;

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lׅ/d21;->В:Lׅ/c21;

    .line 17
    .line 18
    iget v1, p1, Lׅ/c21;->р:I

    .line 19
    .line 20
    const/4 v2, 0x2

    .line 21
    if-ne v1, v2, :cond_2

    .line 22
    .line 23
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 24
    .line 25
    const/16 v2, 0x1e

    .line 26
    .line 27
    if-lt v1, v2, :cond_1

    .line 28
    .line 29
    const/16 v1, 0x1f4

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/16 v1, 0xbb8

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    sget-boolean v1, Lׅ/w9;->B:Z

    .line 36
    .line 37
    if-eqz v1, :cond_3

    .line 38
    .line 39
    const/16 v1, 0x7d0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_3
    const/4 v1, 0x0

    .line 43
    :goto_0
    iget-object p1, p1, Lׅ/c21;->у:Lׅ/x8;

    .line 44
    .line 45
    int-to-long v1, v1

    .line 46
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 47
    .line 48
    .line 49
    return-void
.end method
