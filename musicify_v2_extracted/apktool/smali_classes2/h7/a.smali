.class public final Lh7/a;
.super Lcom/apple/android/music/typeadapter/FcStructureTypeAdapter;
.source "MusicApp"

# interfaces
.implements LX8/n0;


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# virtual methods
.method public final a([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final isValidFcKind(I)Z
    .locals 1

    .line 1
    const/16 v0, 0x142

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x143

    .line 6
    .line 7
    if-eq p1, v0, :cond_0

    .line 8
    .line 9
    invoke-super {p0, p1}, Lcom/apple/android/music/typeadapter/FcStructureTypeAdapter;->isValidFcKind(I)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0
.end method
