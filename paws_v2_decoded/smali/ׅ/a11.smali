.class public final Lׅ/a11;
.super Landroid/media/AudioDeviceCallback;
.source "_"


# instance fields
.field public final В:Lׅ/z01;


# direct methods
.method public constructor <init>(Lׅ/z01;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/media/AudioDeviceCallback;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/a11;->В:Lׅ/z01;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onAudioDevicesAdded([Landroid/media/AudioDeviceInfo;)V
    .locals 5

    .line 1
    if-eqz p1, :cond_7

    .line 2
    .line 3
    invoke-static {p1}, Lׅ/f11;->H([Landroid/media/AudioDeviceInfo;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_3

    .line 10
    :cond_0
    iget-object v0, p0, Lׅ/a11;->В:Lׅ/z01;

    .line 11
    .line 12
    iget v0, v0, Lׅ/z01;->р:I

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    if-ne v0, v1, :cond_2

    .line 16
    .line 17
    sget-boolean v0, Lׅ/p31;->В:Z

    .line 18
    .line 19
    if-eqz v0, :cond_3

    .line 20
    .line 21
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 22
    .line 23
    const/16 v1, 0x1d

    .line 24
    .line 25
    if-gt v0, v1, :cond_3

    .line 26
    .line 27
    sget-object v0, Lׅ/f11;->A:[I

    .line 28
    .line 29
    invoke-static {p1}, Lkotlin/collections/ArraysKt;->P([Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-static {v1}, Lׅ/kw0;->А(Ljava/lang/Object;)Landroid/media/AudioDeviceInfo;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    invoke-virtual {v1}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    const/4 v1, -0x1

    .line 45
    :goto_0
    invoke-static {v0, v1}, Lkotlin/collections/ArraysKt;->A([II)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_3

    .line 50
    .line 51
    :cond_2
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 52
    .line 53
    const/16 v1, 0x23

    .line 54
    .line 55
    const/4 v2, 0x0

    .line 56
    if-lt v0, v1, :cond_6

    .line 57
    .line 58
    array-length v0, p1

    .line 59
    const/4 v1, 0x0

    .line 60
    :goto_1
    if-ge v1, v0, :cond_6

    .line 61
    .line 62
    aget-object v3, p1, v1

    .line 63
    .line 64
    sget-object v4, Lׅ/f11;->B:[I

    .line 65
    .line 66
    invoke-virtual {v3}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    invoke-static {v4, v3}, Lkotlin/collections/ArraysKt;->A([II)Z

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    if-eqz v3, :cond_5

    .line 75
    .line 76
    :cond_3
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 77
    .line 78
    const/16 v0, 0x1e

    .line 79
    .line 80
    if-lt p1, v0, :cond_4

    .line 81
    .line 82
    const/16 p1, 0x1f4

    .line 83
    .line 84
    const/16 v2, 0x1f4

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_4
    const/16 p1, 0x3e8

    .line 88
    .line 89
    const/16 v2, 0x3e8

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_5
    add-int/lit8 v1, v1, 0x1

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_6
    :goto_2
    iget-object p1, p0, Lׅ/a11;->В:Lׅ/z01;

    .line 96
    .line 97
    iget-object p1, p1, Lׅ/z01;->у:Lׅ/v8;

    .line 98
    .line 99
    const/4 v0, 0x1

    .line 100
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 101
    .line 102
    .line 103
    iget-object p1, p0, Lׅ/a11;->В:Lׅ/z01;

    .line 104
    .line 105
    iget-object p1, p1, Lׅ/z01;->у:Lׅ/v8;

    .line 106
    .line 107
    int-to-long v1, v2

    .line 108
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 109
    .line 110
    .line 111
    :cond_7
    :goto_3
    return-void
.end method

.method public final onAudioDevicesRemoved([Landroid/media/AudioDeviceInfo;)V
    .locals 3

    .line 1
    invoke-static {p1}, Lׅ/f11;->H([Landroid/media/AudioDeviceInfo;)Z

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
    iget-object p1, p0, Lׅ/a11;->В:Lׅ/z01;

    .line 9
    .line 10
    iget-object p1, p1, Lׅ/z01;->у:Lׅ/v8;

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lׅ/a11;->В:Lׅ/z01;

    .line 17
    .line 18
    iget v1, p1, Lׅ/z01;->р:I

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
    sget-boolean v1, Lׅ/r9;->B:Z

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
    iget-object p1, p1, Lׅ/z01;->у:Lׅ/v8;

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
