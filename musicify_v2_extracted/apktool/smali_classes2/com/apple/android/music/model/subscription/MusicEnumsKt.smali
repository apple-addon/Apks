.class public final Lcom/apple/android/music/model/subscription/MusicEnumsKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u000c\u0010\u0003\u001a\u0004\u0018\u00010\u0004*\u00020\u0002\u001a\u000c\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u0002\u00a8\u0006\u0007"
    }
    d2 = {
        "toMusicStatus",
        "Lcom/apple/android/music/model/subscription/MusicStatus;",
        "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;",
        "toMusicReason",
        "Lcom/apple/android/music/model/subscription/MusicReason;",
        "toMusicSource",
        "Lcom/apple/android/music/model/subscription/MusicSource;",
        "app_fuseRelease"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final toMusicReason(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;)Lcom/apple/android/music/model/subscription/MusicReason;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/model/subscription/MusicReason;->Companion:Lcom/apple/android/music/model/subscription/MusicReason$Companion;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;->getReason()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {v0, p0}, Lcom/apple/android/music/model/subscription/MusicReason$Companion;->fromString(Ljava/lang/String;)Lcom/apple/android/music/model/subscription/MusicReason;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static final toMusicSource(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;)Lcom/apple/android/music/model/subscription/MusicSource;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/model/subscription/MusicSource;->Companion:Lcom/apple/android/music/model/subscription/MusicSource$Companion;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;->getSource()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {v0, p0}, Lcom/apple/android/music/model/subscription/MusicSource$Companion;->fromString(Ljava/lang/String;)Lcom/apple/android/music/model/subscription/MusicSource;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static final toMusicStatus(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;)Lcom/apple/android/music/model/subscription/MusicStatus;
    .locals 3

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/model/subscription/MusicStatus;->Companion:Lcom/apple/android/music/model/subscription/MusicStatus$Companion;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;->getStatus()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const/4 v1, 0x0

    .line 13
    const/4 v2, 0x2

    .line 14
    invoke-static {v0, p0, v1, v2, v1}, Lcom/apple/android/music/model/subscription/MusicStatus$Companion;->fromString$default(Lcom/apple/android/music/model/subscription/MusicStatus$Companion;Ljava/lang/String;Lcom/apple/android/music/model/subscription/MusicStatus;ILjava/lang/Object;)Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
