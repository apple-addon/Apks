.class public final Lcom/apple/android/music/common/O0;
.super Lcom/apple/android/music/common/w0;
.source "MusicApp"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field public static final synthetic h:I


# instance fields
.field public c:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

.field public d:Lcom/apple/android/music/common/N0;

.field public e:I

.field public f:Z

.field public g:Lcom/apple/android/music/model/notifications/InappPayload;


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto/16 :goto_0

    .line 4
    .line 5
    :cond_0
    instance-of v0, p1, Lcom/apple/android/music/common/O0;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    goto/16 :goto_0

    .line 10
    .line 11
    :cond_1
    check-cast p1, Lcom/apple/android/music/common/O0;

    .line 12
    .line 13
    iget-object v0, p1, Lcom/apple/android/music/common/O0;->c:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/apple/android/music/common/O0;->c:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 16
    .line 17
    if-eq v0, v1, :cond_2

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_2
    iget-object v0, p1, Lcom/apple/android/music/common/O0;->d:Lcom/apple/android/music/common/N0;

    .line 21
    .line 22
    if-eqz v0, :cond_3

    .line 23
    .line 24
    iget-object v1, p0, Lcom/apple/android/music/common/O0;->d:Lcom/apple/android/music/common/N0;

    .line 25
    .line 26
    if-nez v1, :cond_5

    .line 27
    .line 28
    :cond_3
    if-eqz v0, :cond_4

    .line 29
    .line 30
    iget-object v1, p0, Lcom/apple/android/music/common/O0;->d:Lcom/apple/android/music/common/N0;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_4

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/common/O0;->d:Lcom/apple/android/music/common/N0;

    .line 40
    .line 41
    if-eqz v0, :cond_5

    .line 42
    .line 43
    iget-object v1, p1, Lcom/apple/android/music/common/O0;->d:Lcom/apple/android/music/common/N0;

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_5

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_5
    iget v0, p1, Lcom/apple/android/music/common/O0;->e:I

    .line 53
    .line 54
    iget v1, p0, Lcom/apple/android/music/common/O0;->e:I

    .line 55
    .line 56
    if-eq v0, v1, :cond_6

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_6
    iget-boolean v0, p1, Lcom/apple/android/music/common/O0;->f:Z

    .line 60
    .line 61
    iget-boolean v1, p0, Lcom/apple/android/music/common/O0;->f:Z

    .line 62
    .line 63
    if-eq v0, v1, :cond_7

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_7
    iget-object v0, p1, Lcom/apple/android/music/common/O0;->g:Lcom/apple/android/music/model/notifications/InappPayload;

    .line 67
    .line 68
    if-eqz v0, :cond_8

    .line 69
    .line 70
    iget-object v1, p0, Lcom/apple/android/music/common/O0;->g:Lcom/apple/android/music/model/notifications/InappPayload;

    .line 71
    .line 72
    if-nez v1, :cond_a

    .line 73
    .line 74
    :cond_8
    if-eqz v0, :cond_9

    .line 75
    .line 76
    iget-object v1, p0, Lcom/apple/android/music/common/O0;->g:Lcom/apple/android/music/model/notifications/InappPayload;

    .line 77
    .line 78
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-nez v0, :cond_9

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_9
    iget-object v0, p0, Lcom/apple/android/music/common/O0;->g:Lcom/apple/android/music/model/notifications/InappPayload;

    .line 86
    .line 87
    if-eqz v0, :cond_a

    .line 88
    .line 89
    iget-object v1, p1, Lcom/apple/android/music/common/O0;->g:Lcom/apple/android/music/model/notifications/InappPayload;

    .line 90
    .line 91
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-nez v0, :cond_a

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_a
    invoke-virtual {p1}, Lcom/apple/android/music/common/O0;->getItemCount()I

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    invoke-virtual {p0}, Lcom/apple/android/music/common/O0;->getItemCount()I

    .line 103
    .line 104
    .line 105
    move-result p0

    .line 106
    if-eq p1, p0, :cond_b

    .line 107
    .line 108
    :goto_0
    const/4 p0, 0x0

    .line 109
    return p0

    .line 110
    :cond_b
    const/4 p0, 0x1

    .line 111
    return p0
.end method

.method public final f(I)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/common/O0;->e:I

    .line 2
    .line 3
    return p0
.end method

.method public final getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;
    .locals 0

    .line 1
    iget-boolean p1, p0, Lcom/apple/android/music/common/O0;->f:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/common/O0;->g:Lcom/apple/android/music/model/notifications/InappPayload;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/O0;->d:Lcom/apple/android/music/common/N0;

    .line 9
    .line 10
    return-object p0
.end method

.method public final getItemCount()I
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/common/w0;->b:Z

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method
