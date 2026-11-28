.class public final LI7/b;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:Lcom/apple/android/music/model/subscription/MusicStatus;

.field public b:Lcom/apple/android/music/model/subscription/MusicStatus;


# virtual methods
.method public final a()Z
    .locals 1

    .line 1
    iget-object p0, p0, LI7/b;->a:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/model/subscription/MusicStatus;->ENABLED:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 4
    .line 5
    if-ne p0, v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public final b()Z
    .locals 1

    .line 1
    iget-object v0, p0, LI7/b;->b:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 2
    .line 3
    iget-object p0, p0, LI7/b;->a:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 4
    .line 5
    if-eq v0, p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public final c()Z
    .locals 1

    .line 1
    iget-object p0, p0, LI7/b;->a:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/model/subscription/MusicStatus;->DISABLED:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 4
    .line 5
    if-eq p0, v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public final d()Z
    .locals 1

    .line 1
    iget-object p0, p0, LI7/b;->a:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/model/subscription/MusicStatus;->UNLINKED:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 4
    .line 5
    if-ne p0, v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method
