.class public final Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;
.super Lcom/apple/android/music/commerce/model/CommerceBaseResponse;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
    with = Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$RedeemCodeDetailsResponseSerializer;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$Companion;,
        Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$RedeemCodeDetailsResponseSerializer;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\n\u0008\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u0019\u001aB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\"\u0004\u0008\u0008\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u000c\u0010\r\"\u0004\u0008\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0012\u0010\u0013\"\u0004\u0008\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0017\u0010\u0007\"\u0004\u0008\u0018\u0010\t\u00a8\u0006\u001b"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;",
        "Lcom/apple/android/music/commerce/model/CommerceBaseResponse;",
        "<init>",
        "()V",
        "buyParams",
        "",
        "getBuyParams",
        "()Ljava/lang/String;",
        "setBuyParams",
        "(Ljava/lang/String;)V",
        "redeemActionType",
        "Lcom/apple/android/music/commerce/model/RedeemActionType;",
        "getRedeemActionType",
        "()Lcom/apple/android/music/commerce/model/RedeemActionType;",
        "setRedeemActionType",
        "(Lcom/apple/android/music/commerce/model/RedeemActionType;)V",
        "hasError",
        "",
        "getHasError",
        "()Z",
        "setHasError",
        "(Z)V",
        "code",
        "getCode",
        "setCode",
        "RedeemCodeDetailsResponseSerializer",
        "Companion",
        "StoreApi_musicRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$Companion;

.field private static final json:Lgk/c;


# instance fields
.field private buyParams:Ljava/lang/String;

.field private code:Ljava/lang/String;

.field private hasError:Z

.field private redeemActionType:Lcom/apple/android/music/commerce/model/RedeemActionType;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->Companion:Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$Companion;

    .line 8
    .line 9
    new-instance v0, LU5/D;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-direct {v0, v1}, LU5/D;-><init>(I)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, Lgk/s;->a(Loi/l;)Lgk/r;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->json:Lgk/c;

    .line 20
    .line 21
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/apple/android/music/commerce/model/RedeemActionType;->REDEEM_CODE_SRV:Lcom/apple/android/music/commerce/model/RedeemActionType;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->redeemActionType:Lcom/apple/android/music/commerce/model/RedeemActionType;

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(Lgk/g;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->json$lambda$0(Lgk/g;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getJson$cp()Lgk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->json:Lgk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final json$lambda$0(Lgk/g;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "$this$Json"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lgk/g;->c:Z

    .line 8
    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    return-object p0
.end method


# virtual methods
.method public final getBuyParams()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->buyParams:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCode()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->code:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getHasError()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->hasError:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getRedeemActionType()Lcom/apple/android/music/commerce/model/RedeemActionType;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->redeemActionType:Lcom/apple/android/music/commerce/model/RedeemActionType;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setBuyParams(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->buyParams:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setCode(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->code:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setHasError(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->hasError:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setRedeemActionType(Lcom/apple/android/music/commerce/model/RedeemActionType;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->redeemActionType:Lcom/apple/android/music/commerce/model/RedeemActionType;

    .line 7
    .line 8
    return-void
.end method
