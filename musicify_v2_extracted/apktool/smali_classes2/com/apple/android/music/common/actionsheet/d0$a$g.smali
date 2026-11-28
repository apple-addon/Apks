.class public final Lcom/apple/android/music/common/actionsheet/d0$a$g;
.super Lcom/apple/android/music/common/actionsheet/d0$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/actionsheet/d0$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "g"
.end annotation


# virtual methods
.method public final p(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "TurnOff"

    .line 2
    .line 3
    return-object p0
.end method

.method public final q(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, ""

    .line 2
    .line 3
    return-object p0
.end method

.method public final r(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    const p0, 0x7f140a2e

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
    sget-object p1, Lcom/apple/android/music/playback/SleepTimer;->Companion:Lcom/apple/android/music/playback/SleepTimer$Companion;

    .line 2
    .line 3
    sget-object p2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p1, p2}, Lcom/apple/android/music/playback/SleepTimer$Companion;->getInstance(Landroid/app/Application;)Lcom/apple/android/music/playback/SleepTimer;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-virtual {p2}, Lcom/apple/android/music/playback/SleepTimer;->cleanup()V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-virtual {p1, p2}, Lcom/apple/android/music/playback/SleepTimer$Companion;->getInstance(Landroid/app/Application;)Lcom/apple/android/music/playback/SleepTimer;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1, p0}, Lcom/apple/android/music/playback/SleepTimer;->setCurrentlySelectedOption(Lcom/apple/android/music/common/actionsheet/d0$a;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
