.class public final Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0011\u0008\u0007\u0018\u0000 F2\u00020\u0001:\u0001GB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00082\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\u000b\u0010\nJ\r\u0010\u000c\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\r\u0010\u000e\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000e\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u00082\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\nJ\u0019\u0010\u0011\u001a\u00020\u00082\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0003\u00a2\u0006\u0004\u0008\u0011\u0010\nJ\u0019\u0010\u0012\u001a\u00020\u00082\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\nR\u001c\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00138\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00178\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u0019R\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001d\u0010\u001e\u001a\u0004\u0008\u001f\u0010 \"\u0004\u0008!\u0010\"R\"\u0010#\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008#\u0010\u0019\u001a\u0004\u0008$\u0010%\"\u0004\u0008&\u0010\'R\"\u0010(\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008(\u0010\u001e\u001a\u0004\u0008)\u0010 \"\u0004\u0008*\u0010\"R\"\u0010+\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008+\u0010\u001e\u001a\u0004\u0008,\u0010 \"\u0004\u0008-\u0010\"R\u0018\u0010.\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008.\u0010/R\u001c\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000\u00138\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00081\u0010\u0016R\u001c\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020\u00138\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00083\u0010\u0016R\u001c\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001040\u00138\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00085\u0010\u0016R\u001a\u00106\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\u00138\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00086\u0010\u0016R#\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0014078FX\u0086\u0084\u0002\u00a2\u0006\u000c\u001a\u0004\u00088\u00109*\u0004\u0008:\u0010;R\u0019\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u000100078F\u00a2\u0006\u0006\u001a\u0004\u0008=\u00109R\u0019\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u000102078F\u00a2\u0006\u0006\u001a\u0004\u0008?\u00109R\u0019\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u000104078F\u00a2\u0006\u0006\u001a\u0004\u0008A\u00109R!\u0010E\u001a\u0008\u0012\u0004\u0012\u00020\u001c078FX\u0086\u0084\u0002\u00a2\u0006\u000c\u001a\u0004\u0008C\u00109*\u0004\u0008D\u0010;\u00a8\u0006H"
    }
    d2 = {
        "Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "",
        "code",
        "",
        "redeemCode",
        "(Ljava/lang/String;)V",
        "getRedeemCodeDetails",
        "postRedeemCodeDetails",
        "()V",
        "resumeRedeemFlow",
        "redeemCodeSrv",
        "body",
        "redeemCodeWithBody",
        "redeemCodeSrv_New",
        "Landroidx/lifecycle/MutableLiveData;",
        "Lcom/apple/android/music/commerce/model/IAPRedeemCodeResponse;",
        "responseMutableLiveData",
        "Landroidx/lifecycle/MutableLiveData;",
        "",
        "MZFreeProductCodeAlreadyClaimed",
        "I",
        "MZFreeProductCodeMaximumReached",
        "MZFreeProductCodeNoSuchExplanation",
        "",
        "dismissOnError",
        "Z",
        "getDismissOnError",
        "()Z",
        "setDismissOnError",
        "(Z)V",
        "retryRedeem",
        "getRetryRedeem",
        "()I",
        "setRetryRedeem",
        "(I)V",
        "flowInterrupted",
        "getFlowInterrupted",
        "setFlowInterrupted",
        "hasNavigatedToGoslo",
        "getHasNavigatedToGoslo",
        "setHasNavigatedToGoslo",
        "codeToUse",
        "Ljava/lang/String;",
        "Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;",
        "_codeDetailsResponseLiveData",
        "Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;",
        "_redeemCodeSrvResponseLiveData",
        "",
        "_redeemCodeSrvErrorResponseLiveData",
        "loadingMutableLiveData",
        "Landroidx/lifecycle/H;",
        "getResponseLiveData",
        "()Landroidx/lifecycle/H;",
        "getResponseLiveData$delegate",
        "(Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;)Ljava/lang/Object;",
        "responseLiveData",
        "getCodeDetailsResponseLiveData",
        "codeDetailsResponseLiveData",
        "getRedeemCodeSrvResponseLiveData",
        "redeemCodeSrvResponseLiveData",
        "getRedeemCodeSrvErrorResponseLiveData",
        "redeemCodeSrvErrorResponseLiveData",
        "getLoadingLiveData",
        "getLoadingLiveData$delegate",
        "loadingLiveData",
        "Companion",
        "a",
        "app_fuseRelease"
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
.field public static final $stable:I = 0x8

.field public static final Companion:Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$a;

.field private static final TAG:Ljava/lang/String; = "AmplifyLoadingViewModel"


# instance fields
.field private final MZFreeProductCodeAlreadyClaimed:I

.field private final MZFreeProductCodeMaximumReached:I

.field private final MZFreeProductCodeNoSuchExplanation:I

.field private final _codeDetailsResponseLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;",
            ">;"
        }
    .end annotation
.end field

.field private final _redeemCodeSrvErrorResponseLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field

.field private final _redeemCodeSrvResponseLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;",
            ">;"
        }
    .end annotation
.end field

.field private codeToUse:Ljava/lang/String;

.field private dismissOnError:Z

.field private flowInterrupted:Z

.field private hasNavigatedToGoslo:Z

.field private final loadingMutableLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final responseMutableLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/commerce/model/IAPRedeemCodeResponse;",
            ">;"
        }
    .end annotation
.end field

.field private retryRedeem:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->Companion:Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 1

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 10
    .line 11
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->responseMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 15
    .line 16
    const/16 p1, 0x251f

    .line 17
    .line 18
    iput p1, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->MZFreeProductCodeAlreadyClaimed:I

    .line 19
    .line 20
    const/16 p1, 0x2526

    .line 21
    .line 22
    iput p1, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->MZFreeProductCodeMaximumReached:I

    .line 23
    .line 24
    const/16 p1, 0x251e

    .line 25
    .line 26
    iput p1, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->MZFreeProductCodeNoSuchExplanation:I

    .line 27
    .line 28
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 29
    .line 30
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->_codeDetailsResponseLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 34
    .line 35
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 36
    .line 37
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 38
    .line 39
    .line 40
    iput-object p1, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->_redeemCodeSrvResponseLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 41
    .line 42
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 43
    .line 44
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 45
    .line 46
    .line 47
    iput-object p1, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->_redeemCodeSrvErrorResponseLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 48
    .line 49
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 50
    .line 51
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 52
    .line 53
    .line 54
    iput-object p1, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->loadingMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 55
    .line 56
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->redeemCodeWithBody$lambda$5(Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getCodeToUse$p(Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->codeToUse:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getLoadingMutableLiveData$p(Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->loadingMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getResponseMutableLiveData$p(Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->responseMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$get_codeDetailsResponseLiveData$p(Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->_codeDetailsResponseLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_redeemCodeSrvResponseLiveData$p(Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->_redeemCodeSrvResponseLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$redeemCodeSrv(Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->redeemCodeSrv(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$setCodeToUse$p(Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->codeToUse:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method private static getLoadingLiveData$delegate(Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;)Ljava/lang/Object;
    .locals 6

    .line 1
    new-instance v0, Lkotlin/jvm/internal/v;

    .line 2
    .line 3
    const-string v4, "getLoadingMutableLiveData()Landroidx/lifecycle/MutableLiveData;"

    .line 4
    .line 5
    const/4 v5, 0x0

    .line 6
    const-class v2, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;

    .line 7
    .line 8
    const-string v3, "loadingMutableLiveData"

    .line 9
    .line 10
    move-object v1, p0

    .line 11
    invoke-direct/range {v0 .. v5}, Lkotlin/jvm/internal/A;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 12
    .line 13
    .line 14
    sget-object p0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lkotlin/jvm/internal/H;->f(Lkotlin/jvm/internal/u;)Lvi/m;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method private static getResponseLiveData$delegate(Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;)Ljava/lang/Object;
    .locals 6

    .line 1
    new-instance v0, Lkotlin/jvm/internal/v;

    .line 2
    .line 3
    const-string v4, "getResponseMutableLiveData()Landroidx/lifecycle/MutableLiveData;"

    .line 4
    .line 5
    const/4 v5, 0x0

    .line 6
    const-class v2, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;

    .line 7
    .line 8
    const-string v3, "responseMutableLiveData"

    .line 9
    .line 10
    move-object v1, p0

    .line 11
    invoke-direct/range {v0 .. v5}, Lkotlin/jvm/internal/A;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 12
    .line 13
    .line 14
    sget-object p0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lkotlin/jvm/internal/H;->f(Lkotlin/jvm/internal/u;)Lvi/m;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method private final redeemCodeSrv(Ljava/lang/String;)V
    .locals 11

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->codeToUse:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz p1, :cond_d

    .line 4
    .line 5
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    sub-int/2addr v0, v1

    .line 11
    const/4 v2, 0x0

    .line 12
    move v3, v2

    .line 13
    move v4, v3

    .line 14
    :goto_0
    const/16 v5, 0x20

    .line 15
    .line 16
    if-gt v3, v0, :cond_5

    .line 17
    .line 18
    if-nez v4, :cond_0

    .line 19
    .line 20
    move v6, v3

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    move v6, v0

    .line 23
    :goto_1
    invoke-interface {p1, v6}, Ljava/lang/CharSequence;->charAt(I)C

    .line 24
    .line 25
    .line 26
    move-result v6

    .line 27
    invoke-static {v6, v5}, Lkotlin/jvm/internal/l;->h(II)I

    .line 28
    .line 29
    .line 30
    move-result v6

    .line 31
    if-gtz v6, :cond_1

    .line 32
    .line 33
    move v6, v1

    .line 34
    goto :goto_2

    .line 35
    :cond_1
    move v6, v2

    .line 36
    :goto_2
    if-nez v4, :cond_3

    .line 37
    .line 38
    if-nez v6, :cond_2

    .line 39
    .line 40
    move v4, v1

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_3
    if-nez v6, :cond_4

    .line 46
    .line 47
    goto :goto_3

    .line 48
    :cond_4
    add-int/lit8 v0, v0, -0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_5
    :goto_3
    add-int/2addr v0, v1

    .line 52
    invoke-interface {p1, v3, v0}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-nez v0, :cond_6

    .line 65
    .line 66
    goto :goto_8

    .line 67
    :cond_6
    new-instance v0, Lorg/json/JSONObject;

    .line 68
    .line 69
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 70
    .line 71
    .line 72
    :try_start_0
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    invoke-virtual {v3}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-interface {v3}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->dsid()J

    .line 81
    .line 82
    .line 83
    move-result-wide v3

    .line 84
    const-string v6, "code"

    .line 85
    .line 86
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 87
    .line 88
    .line 89
    move-result v7

    .line 90
    sub-int/2addr v7, v1

    .line 91
    move v8, v2

    .line 92
    move v9, v8

    .line 93
    :goto_4
    if-gt v8, v7, :cond_c

    .line 94
    .line 95
    if-nez v9, :cond_7

    .line 96
    .line 97
    move v10, v8

    .line 98
    goto :goto_5

    .line 99
    :cond_7
    move v10, v7

    .line 100
    :goto_5
    invoke-interface {p1, v10}, Ljava/lang/CharSequence;->charAt(I)C

    .line 101
    .line 102
    .line 103
    move-result v10

    .line 104
    invoke-static {v10, v5}, Lkotlin/jvm/internal/l;->h(II)I

    .line 105
    .line 106
    .line 107
    move-result v10

    .line 108
    if-gtz v10, :cond_8

    .line 109
    .line 110
    move v10, v1

    .line 111
    goto :goto_6

    .line 112
    :cond_8
    move v10, v2

    .line 113
    :goto_6
    if-nez v9, :cond_a

    .line 114
    .line 115
    if-nez v10, :cond_9

    .line 116
    .line 117
    move v9, v1

    .line 118
    goto :goto_4

    .line 119
    :cond_9
    add-int/lit8 v8, v8, 0x1

    .line 120
    .line 121
    goto :goto_4

    .line 122
    :cond_a
    if-nez v10, :cond_b

    .line 123
    .line 124
    goto :goto_7

    .line 125
    :cond_b
    add-int/lit8 v7, v7, -0x1

    .line 126
    .line 127
    goto :goto_4

    .line 128
    :cond_c
    :goto_7
    add-int/2addr v7, v1

    .line 129
    invoke-interface {p1, v8, v7}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    invoke-virtual {v0, v6, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 138
    .line 139
    .line 140
    const-string p1, "dsPersonId"

    .line 141
    .line 142
    invoke-virtual {v0, p1, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 143
    .line 144
    .line 145
    :catch_0
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    invoke-direct {p0, p1}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->redeemCodeWithBody(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    :cond_d
    :goto_8
    return-void
.end method

.method private final redeemCodeSrv_New(Ljava/lang/String;)V
    .locals 11

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_d

    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    sub-int/2addr v1, v0

    .line 9
    const/4 v2, 0x0

    .line 10
    move v3, v2

    .line 11
    move v4, v3

    .line 12
    :goto_0
    const/16 v5, 0x20

    .line 13
    .line 14
    if-gt v3, v1, :cond_5

    .line 15
    .line 16
    if-nez v4, :cond_0

    .line 17
    .line 18
    move v6, v3

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    move v6, v1

    .line 21
    :goto_1
    invoke-virtual {p1, v6}, Ljava/lang/String;->charAt(I)C

    .line 22
    .line 23
    .line 24
    move-result v6

    .line 25
    invoke-static {v6, v5}, Lkotlin/jvm/internal/l;->h(II)I

    .line 26
    .line 27
    .line 28
    move-result v6

    .line 29
    if-gtz v6, :cond_1

    .line 30
    .line 31
    move v6, v0

    .line 32
    goto :goto_2

    .line 33
    :cond_1
    move v6, v2

    .line 34
    :goto_2
    if-nez v4, :cond_3

    .line 35
    .line 36
    if-nez v6, :cond_2

    .line 37
    .line 38
    move v4, v0

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    add-int/2addr v3, v0

    .line 41
    goto :goto_0

    .line 42
    :cond_3
    if-nez v6, :cond_4

    .line 43
    .line 44
    goto :goto_3

    .line 45
    :cond_4
    add-int/lit8 v1, v1, -0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_5
    :goto_3
    add-int/2addr v1, v0

    .line 49
    invoke-virtual {p1, v3, v1}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-nez v1, :cond_6

    .line 62
    .line 63
    goto/16 :goto_8

    .line 64
    .line 65
    :cond_6
    new-instance v1, Ljava/util/HashMap;

    .line 66
    .line 67
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 68
    .line 69
    .line 70
    :try_start_0
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    invoke-virtual {v3}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-interface {v3}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->dsid()J

    .line 79
    .line 80
    .line 81
    move-result-wide v3

    .line 82
    const-string v6, "code"

    .line 83
    .line 84
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 85
    .line 86
    .line 87
    move-result v7

    .line 88
    sub-int/2addr v7, v0

    .line 89
    move v8, v2

    .line 90
    move v9, v8

    .line 91
    :goto_4
    if-gt v8, v7, :cond_c

    .line 92
    .line 93
    if-nez v9, :cond_7

    .line 94
    .line 95
    move v10, v8

    .line 96
    goto :goto_5

    .line 97
    :cond_7
    move v10, v7

    .line 98
    :goto_5
    invoke-virtual {p1, v10}, Ljava/lang/String;->charAt(I)C

    .line 99
    .line 100
    .line 101
    move-result v10

    .line 102
    invoke-static {v10, v5}, Lkotlin/jvm/internal/l;->h(II)I

    .line 103
    .line 104
    .line 105
    move-result v10

    .line 106
    if-gtz v10, :cond_8

    .line 107
    .line 108
    move v10, v0

    .line 109
    goto :goto_6

    .line 110
    :cond_8
    move v10, v2

    .line 111
    :goto_6
    if-nez v9, :cond_a

    .line 112
    .line 113
    if-nez v10, :cond_9

    .line 114
    .line 115
    move v9, v0

    .line 116
    goto :goto_4

    .line 117
    :cond_9
    add-int/2addr v8, v0

    .line 118
    goto :goto_4

    .line 119
    :cond_a
    if-nez v10, :cond_b

    .line 120
    .line 121
    goto :goto_7

    .line 122
    :cond_b
    add-int/lit8 v7, v7, -0x1

    .line 123
    .line 124
    goto :goto_4

    .line 125
    :cond_c
    :goto_7
    add-int/2addr v7, v0

    .line 126
    invoke-virtual {p1, v8, v7}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    invoke-virtual {v1, v6, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    const-string p1, "guid"

    .line 138
    .line 139
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    invoke-virtual {v0}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    invoke-virtual {v0}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    const-string p1, "dsPersonId"

    .line 155
    .line 156
    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    const-string p1, "response-content-type"

    .line 164
    .line 165
    const-string v0, "application\\/json"

    .line 166
    .line 167
    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 168
    .line 169
    .line 170
    :catch_0
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    invoke-direct {p0, p1}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->redeemCodeWithBody(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 182
    .line 183
    sget-object p1, LXj/b;->b:LXj/b;

    .line 184
    .line 185
    new-instance v0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$e;

    .line 186
    .line 187
    const/4 v1, 0x2

    .line 188
    const/4 v2, 0x0

    .line 189
    invoke-direct {v0, v1, v2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 190
    .line 191
    .line 192
    invoke-static {p0, p1, v2, v0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 193
    .line 194
    .line 195
    :cond_d
    :goto_8
    return-void
.end method

.method private final redeemCodeWithBody(Ljava/lang/String;)V
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "CheckResult"
        }
    .end annotation

    .line 1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 10
    .line 11
    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance v0, La7/l;

    .line 22
    .line 23
    invoke-direct {v0, p1}, La7/l;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    new-instance v1, LMh/a;

    .line 27
    .line 28
    invoke-direct {v1, v0}, LMh/a;-><init>(Lzh/p;)V

    .line 29
    .line 30
    .line 31
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v1, v0}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    new-instance v1, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$f;

    .line 40
    .line 41
    invoke-direct {v1, p0}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$f;-><init>(Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;)V

    .line 42
    .line 43
    .line 44
    new-instance v2, La7/a;

    .line 45
    .line 46
    const/4 v3, 0x0

    .line 47
    invoke-direct {v2, p0, v3, p1}, La7/a;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v1, v2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 51
    .line 52
    .line 53
    :cond_1
    :goto_0
    return-void
.end method

.method private static final redeemCodeWithBody$lambda$5(Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 4

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    instance-of v0, p2, Ltb/g;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    if-eqz v0, :cond_6

    .line 15
    .line 16
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-object v0, p2

    .line 27
    check-cast v0, Ltb/g;

    .line 28
    .line 29
    iget v2, v0, Ltb/g;->a:I

    .line 30
    .line 31
    const/16 v3, 0x195

    .line 32
    .line 33
    if-ne v2, v3, :cond_0

    .line 34
    .line 35
    iget v2, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->retryRedeem:I

    .line 36
    .line 37
    const/4 v3, 0x2

    .line 38
    if-ge v2, v3, :cond_0

    .line 39
    .line 40
    add-int/2addr v2, v1

    .line 41
    iput v2, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->retryRedeem:I

    .line 42
    .line 43
    invoke-direct {p0, p1}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->redeemCodeWithBody(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    goto :goto_3

    .line 47
    :cond_0
    if-eqz v0, :cond_2

    .line 48
    .line 49
    iget p1, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->MZFreeProductCodeAlreadyClaimed:I

    .line 50
    .line 51
    iget-object v2, v0, Ltb/g;->b:Ljava/lang/Integer;

    .line 52
    .line 53
    if-nez v2, :cond_1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-ne v2, p1, :cond_2

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_2
    :goto_0
    if-eqz v0, :cond_4

    .line 64
    .line 65
    iget p1, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->MZFreeProductCodeMaximumReached:I

    .line 66
    .line 67
    iget-object v2, v0, Ltb/g;->b:Ljava/lang/Integer;

    .line 68
    .line 69
    if-nez v2, :cond_3

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_3
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    if-ne v2, p1, :cond_4

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_4
    :goto_1
    if-eqz v0, :cond_6

    .line 80
    .line 81
    iget p1, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->MZFreeProductCodeNoSuchExplanation:I

    .line 82
    .line 83
    iget-object v0, v0, Ltb/g;->b:Ljava/lang/Integer;

    .line 84
    .line 85
    if-nez v0, :cond_5

    .line 86
    .line 87
    goto :goto_3

    .line 88
    :cond_5
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    if-ne v0, p1, :cond_6

    .line 93
    .line 94
    :goto_2
    iput-boolean v1, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->dismissOnError:Z

    .line 95
    .line 96
    :cond_6
    :goto_3
    iput-boolean v1, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->flowInterrupted:Z

    .line 97
    .line 98
    iget-object p0, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->_redeemCodeSrvErrorResponseLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 99
    .line 100
    invoke-virtual {p0, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    return-void
.end method


# virtual methods
.method public final getCodeDetailsResponseLiveData()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->_codeDetailsResponseLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDismissOnError()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->dismissOnError:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getFlowInterrupted()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->flowInterrupted:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getHasNavigatedToGoslo()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->hasNavigatedToGoslo:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getLoadingLiveData()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->loadingMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRedeemCodeDetails(Ljava/lang/String;)V
    .locals 4

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 19
    .line 20
    .line 21
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-interface {v0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const/4 v1, 0x0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    iget-object v0, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->loadingMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 37
    .line 38
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 39
    .line 40
    invoke-virtual {v0, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 48
    .line 49
    sget-object v2, LXj/b;->b:LXj/b;

    .line 50
    .line 51
    new-instance v3, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$b;

    .line 52
    .line 53
    invoke-direct {v3, p1, p0, v1}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$b;-><init>(Ljava/lang/String;Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;Lkotlin/coroutines/Continuation;)V

    .line 54
    .line 55
    .line 56
    const/4 p0, 0x2

    .line 57
    invoke-static {v0, v2, v1, v3, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_1
    new-instance p0, Lcom/apple/android/music/utils/StoreListener$c;

    .line 62
    .line 63
    invoke-direct {p0, v1}, Lcom/apple/android/music/utils/StoreListener$c;-><init>(Landroid/os/Bundle;)V

    .line 64
    .line 65
    .line 66
    invoke-static {p0}, Lcom/apple/android/music/utils/StoreListener;->c(Lcom/apple/android/music/utils/StoreListener$c;)V

    .line 67
    .line 68
    .line 69
    :cond_2
    :goto_0
    return-void
.end method

.method public final getRedeemCodeSrvErrorResponseLiveData()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->_redeemCodeSrvErrorResponseLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRedeemCodeSrvResponseLiveData()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->_redeemCodeSrvResponseLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getResponseLiveData()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/commerce/model/IAPRedeemCodeResponse;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->responseMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRetryRedeem()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->retryRedeem:I

    .line 2
    .line 3
    return p0
.end method

.method public final postRedeemCodeDetails()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->codeToUse:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 10
    .line 11
    sget-object v2, LXj/b;->b:LXj/b;

    .line 12
    .line 13
    new-instance v3, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$c;

    .line 14
    .line 15
    const/4 v4, 0x0

    .line 16
    invoke-direct {v3, v0, p0, v4}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$c;-><init>(Ljava/lang/String;Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;Lkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    const/4 p0, 0x2

    .line 20
    invoke-static {v1, v2, v4, v3, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public final redeemCode(Ljava/lang/String;)V
    .locals 4

    .line 1
    const-string v0, "code"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 15
    .line 16
    .line 17
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    const/4 v0, 0x0

    .line 33
    iput-boolean v0, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->hasNavigatedToGoslo:Z

    .line 34
    .line 35
    iget-object v0, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->loadingMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 36
    .line 37
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 47
    .line 48
    sget-object v1, LXj/b;->b:LXj/b;

    .line 49
    .line 50
    new-instance v2, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$d;

    .line 51
    .line 52
    const/4 v3, 0x0

    .line 53
    invoke-direct {v2, p1, p0, v3}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$d;-><init>(Ljava/lang/String;Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;Lkotlin/coroutines/Continuation;)V

    .line 54
    .line 55
    .line 56
    const/4 p0, 0x2

    .line 57
    invoke-static {v0, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public final resumeRedeemFlow()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->codeToUse:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0, v0}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->redeemCodeSrv(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final setDismissOnError(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->dismissOnError:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setFlowInterrupted(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->flowInterrupted:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setHasNavigatedToGoslo(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->hasNavigatedToGoslo:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setRetryRedeem(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->retryRedeem:I

    .line 2
    .line 3
    return-void
.end method
