.class public final Lcom/apple/android/music/utils/N0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lgk/r;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LBc/a;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-direct {v0, v1}, LBc/a;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, Lgk/s;->a(Loi/l;)Lgk/r;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/apple/android/music/utils/N0;->a:Lgk/r;

    .line 12
    .line 13
    return-void
.end method

.method public static final a(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;
    .locals 2

    .line 1
    :try_start_0
    sget-object v0, Lcom/apple/android/music/utils/N0;->a:Lgk/r;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->Companion:Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers$Companion;

    .line 7
    .line 8
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers$Companion;->serializer()Lbk/c;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    return-object p0

    .line 19
    :catch_0
    move-exception p0

    .line 20
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    throw p0
.end method
