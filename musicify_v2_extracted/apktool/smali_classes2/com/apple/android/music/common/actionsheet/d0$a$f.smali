.class public final Lcom/apple/android/music/common/actionsheet/d0$a$f;
.super Lcom/apple/android/music/common/actionsheet/d0$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/actionsheet/d0$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "f"
.end annotation


# virtual methods
.method public final p(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "1hour"

    .line 2
    .line 3
    return-object p0
.end method

.method public final q(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    const p0, 0x7f140a33

    .line 4
    .line 5
    .line 6
    const-string p1, "getString(...)"

    .line 7
    .line 8
    invoke-static {p0, p1}, LJ3/r;->e(ILjava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final r(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    const p0, 0x7f140a26

    .line 4
    .line 5
    .line 6
    const-string p1, "getString(...)"

    .line 7
    .line 8
    invoke-static {p0, p1}, LJ3/r;->e(ILjava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final s(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/d0$a;->o()J

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/common/actionsheet/d0$a;->t(Lcom/apple/android/music/common/actionsheet/d0$a;J)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
