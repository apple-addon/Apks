.class public final Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0013\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0008\u00a2\u0006\u0004\u0008\t\u0010\nR\u0014\u0010\u000c\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers$Companion;",
        "",
        "<init>",
        "()V",
        "Lcom/apple/android/music/storeapi/modelprivate/Response;",
        "Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;",
        "toSubscriptionoffers",
        "(Lcom/apple/android/music/storeapi/modelprivate/Response;)Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;",
        "Lbk/c;",
        "serializer",
        "()Lbk/c;",
        "Lgk/c;",
        "json",
        "Lgk/c;",
        "SV_MediaApi_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final serializer()Lbk/c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lbk/c<",
            "Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers$$serializer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final toSubscriptionoffers(Lcom/apple/android/music/storeapi/modelprivate/Response;)Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;
    .locals 1

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->access$getJson$cp()Lgk/c;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyAsString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->Companion:Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers$Companion;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers$Companion;->serializer()Lbk/c;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p0, v0, p1}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;

    .line 28
    .line 29
    return-object p0
.end method
