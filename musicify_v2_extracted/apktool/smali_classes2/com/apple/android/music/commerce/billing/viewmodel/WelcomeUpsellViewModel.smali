.class public final Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;
.super Landroidx/lifecycle/b0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u000b\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u0000 X2\u00020\u0001:\u0001XB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0013\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\u0008\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\u0008\u0016\u0010\u0013J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\u0008\u0017\u0010\u0013J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\u0008\u0018\u0010\u0013J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00192\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\u0008\u001f\u0010\u0013J\u000f\u0010 \u001a\u0004\u0018\u00010\u0019\u00a2\u0006\u0004\u0008 \u0010\u001bJ\u000f\u0010!\u001a\u0004\u0018\u00010\u0019\u00a2\u0006\u0004\u0008!\u0010\u001bJ\u000f\u0010\"\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\u0008\"\u0010\u0013J\u0017\u0010%\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#H\u0002\u00a2\u0006\u0004\u0008%\u0010&J\u001b\u0010(\u001a\u0004\u0018\u00010\u00112\u0008\u0010\'\u001a\u0004\u0018\u00010\u0019H\u0002\u00a2\u0006\u0004\u0008(\u0010)J\u0019\u0010*\u001a\u00020\u00112\u0008\u0010\'\u001a\u0004\u0018\u00010\u0019H\u0002\u00a2\u0006\u0004\u0008*\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008+\u0010,R\u001a\u0010.\u001a\u0008\u0012\u0004\u0012\u00020\n0-8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008.\u0010/R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000e\u00100R$\u00101\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00081\u00102\u001a\u0004\u00083\u0010\u0013\"\u0004\u00084\u00105R$\u00106\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00086\u00102\u001a\u0004\u00087\u0010\u0013\"\u0004\u00088\u00105R$\u00109\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00089\u00102\u001a\u0004\u0008:\u0010\u0013\"\u0004\u0008;\u00105RB\u0010>\u001a\"\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010<j\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u0001`=8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008>\u0010?\u001a\u0004\u0008@\u0010A\"\u0004\u0008B\u0010CR\u0018\u0010D\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008D\u0010,R\"\u0010E\u001a\u00020#8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008E\u0010F\u001a\u0004\u0008G\u0010H\"\u0004\u0008I\u0010JR\u0014\u0010K\u001a\u00020\u00118\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008K\u00102R\"\u0010M\u001a\u00020L8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008M\u0010N\u001a\u0004\u0008O\u0010P\"\u0004\u0008Q\u0010RR\u001f\u0010T\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110S8\u0006\u00a2\u0006\u000c\n\u0004\u0008T\u0010U\u001a\u0004\u0008V\u0010W\u00a8\u0006Y"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;",
        "Landroidx/lifecycle/b0;",
        "<init>",
        "()V",
        "Landroid/os/Bundle;",
        "bundle",
        "",
        "parseArguments",
        "(Landroid/os/Bundle;)V",
        "Landroidx/lifecycle/MutableLiveData;",
        "",
        "getUIActionLiveData",
        "()Landroidx/lifecycle/MutableLiveData;",
        "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;",
        "skuDetailResponse",
        "setData",
        "(Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;)V",
        "",
        "getMainTitle",
        "()Ljava/lang/String;",
        "getMainDescription",
        "getFootNotes",
        "getCaption",
        "getButtonText",
        "getSecondaryButtonText",
        "Lcom/apple/android/music/commerce/model/FuseSkuDetails;",
        "getStudentOffer",
        "()Lcom/apple/android/music/commerce/model/FuseSkuDetails;",
        "skuId",
        "getFuseSkuDetailById",
        "(Ljava/lang/String;)Lcom/apple/android/music/commerce/model/FuseSkuDetails;",
        "getStudentVerificationUrl",
        "getSkuDetailToBuy",
        "getIndividualOffer",
        "getItemId",
        "",
        "isFreeTrial",
        "getBaseDescriptionString",
        "(Z)Ljava/lang/String;",
        "fuseSku",
        "getPriceStringForDisplay",
        "(Lcom/apple/android/music/commerce/model/FuseSkuDetails;)Ljava/lang/String;",
        "getStudentPriceStringForDisplay",
        "contentType",
        "Ljava/lang/Integer;",
        "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "uiActionLiveData",
        "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;",
        "pageType",
        "Ljava/lang/String;",
        "getPageType",
        "setPageType",
        "(Ljava/lang/String;)V",
        "artworkUrl",
        "getArtworkUrl",
        "setArtworkUrl",
        "itemAdamId",
        "getItemAdamId",
        "setItemAdamId",
        "Ljava/util/HashMap;",
        "Lkotlin/collections/HashMap;",
        "params",
        "Ljava/util/HashMap;",
        "getParams",
        "()Ljava/util/HashMap;",
        "setParams",
        "(Ljava/util/HashMap;)V",
        "daysUntilReverification",
        "noLongerStudentFlow",
        "Z",
        "getNoLongerStudentFlow",
        "()Z",
        "setNoLongerStudentFlow",
        "(Z)V",
        "TAG",
        "Landroid/content/Context;",
        "appContext",
        "Landroid/content/Context;",
        "getAppContext",
        "()Landroid/content/Context;",
        "setAppContext",
        "(Landroid/content/Context;)V",
        "Landroidx/lifecycle/H;",
        "cipEligibleLiveResult",
        "Landroidx/lifecycle/H;",
        "getCipEligibleLiveResult",
        "()Landroidx/lifecycle/H;",
        "Companion",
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
.field public static final $stable:I

.field public static final Companion:Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel$Companion;

.field public static final WELCOMEPAGE_UI_ACTION_REFRESH:I = 0x2

.field public static final WELCOMEPAGE_UI_CLOSE:I = 0x3

.field public static final WELCOMEPAGE_UI_HIDE_LOADER:I = 0x0

.field public static final WELCOMEPAGE_UI_SHOW_LOADER:I = 0x1


# instance fields
.field private final TAG:Ljava/lang/String;

.field private appContext:Landroid/content/Context;

.field private artworkUrl:Ljava/lang/String;

.field private final cipEligibleLiveResult:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private contentType:Ljava/lang/Integer;

.field private daysUntilReverification:Ljava/lang/Integer;

.field private itemAdamId:Ljava/lang/String;

.field private noLongerStudentFlow:Z

.field private pageType:Ljava/lang/String;

.field private params:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private skuDetailResponse:Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

.field private final uiActionLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->Companion:Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel$Companion;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->$stable:I

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/b0;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->contentType:Ljava/lang/Integer;

    .line 10
    .line 11
    new-instance v1, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 12
    .line 13
    invoke-direct {v1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->uiActionLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 17
    .line 18
    const-string v1, ""

    .line 19
    .line 20
    iput-object v1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->pageType:Ljava/lang/String;

    .line 21
    .line 22
    iput-object v1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->artworkUrl:Ljava/lang/String;

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->itemAdamId:Ljava/lang/String;

    .line 25
    .line 26
    iput-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->daysUntilReverification:Ljava/lang/Integer;

    .line 27
    .line 28
    const-string v0, "WelcomeUpsellViewModel"

    .line 29
    .line 30
    iput-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->TAG:Ljava/lang/String;

    .line 31
    .line 32
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 33
    .line 34
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 39
    .line 40
    sget-object v0, Lja/a1;->a:Lja/a1;

    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    invoke-static {}, Lja/a1;->a()LQj/g;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    new-instance v1, Lja/c1;

    .line 50
    .line 51
    invoke-direct {v1, v0}, Lja/c1;-><init>(LQj/g;)V

    .line 52
    .line 53
    .line 54
    const/4 v0, 0x3

    .line 55
    const/4 v2, 0x0

    .line 56
    invoke-static {v1, v2, v0}, Landroidx/lifecycle/n;->b(LQj/g;Lei/e;I)Landroidx/lifecycle/CoroutineLiveData;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iput-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->cipEligibleLiveResult:Landroidx/lifecycle/H;

    .line 61
    .line 62
    return-void
.end method

.method private final getBaseDescriptionString(Z)Ljava/lang/String;
    .locals 7

    .line 1
    const-string v0, "upsell"

    .line 2
    .line 3
    const-string v1, "contextualUpsell"

    .line 4
    .line 5
    const-string v2, "subscribe"

    .line 6
    .line 7
    const-string v3, "sonosauth"

    .line 8
    .line 9
    const v4, 0x7f140be1

    .line 10
    .line 11
    .line 12
    const-string v5, "getString(...)"

    .line 13
    .line 14
    if-eqz p1, :cond_4

    .line 15
    .line 16
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->pageType:Ljava/lang/String;

    .line 17
    .line 18
    if-eqz p1, :cond_3

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result v6

    .line 24
    sparse-switch v6, :sswitch_data_0

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :sswitch_0
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-nez p1, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 36
    .line 37
    const p1, 0x7f140abc

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-static {p0, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    return-object p0

    .line 48
    :sswitch_1
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-nez p1, :cond_2

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :sswitch_2
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-nez p1, :cond_1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 63
    .line 64
    const p1, 0x7f140394

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    invoke-static {p0, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    return-object p0

    .line 75
    :sswitch_3
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    if-eqz p1, :cond_3

    .line 80
    .line 81
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 82
    .line 83
    const p1, 0x7f140be2

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    invoke-static {p0, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    return-object p0

    .line 94
    :cond_3
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 95
    .line 96
    invoke-virtual {p0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    invoke-static {p0, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    return-object p0

    .line 104
    :cond_4
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->pageType:Ljava/lang/String;

    .line 105
    .line 106
    if-eqz p1, :cond_8

    .line 107
    .line 108
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 109
    .line 110
    .line 111
    move-result v6

    .line 112
    sparse-switch v6, :sswitch_data_1

    .line 113
    .line 114
    .line 115
    goto :goto_1

    .line 116
    :sswitch_4
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    if-nez p1, :cond_5

    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_5
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 124
    .line 125
    const p1, 0x7f140abb

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    invoke-static {p0, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    return-object p0

    .line 136
    :sswitch_5
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result p1

    .line 140
    if-nez p1, :cond_7

    .line 141
    .line 142
    goto :goto_1

    .line 143
    :sswitch_6
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result p1

    .line 147
    if-nez p1, :cond_6

    .line 148
    .line 149
    goto :goto_1

    .line 150
    :cond_6
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 151
    .line 152
    const p1, 0x7f140393

    .line 153
    .line 154
    .line 155
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    invoke-static {p0, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    return-object p0

    .line 163
    :sswitch_7
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result p1

    .line 167
    if-eqz p1, :cond_8

    .line 168
    .line 169
    :cond_7
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 170
    .line 171
    invoke-virtual {p0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    invoke-static {p0, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    return-object p0

    .line 179
    :cond_8
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 180
    .line 181
    invoke-virtual {p0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    invoke-static {p0, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    return-object p0

    .line 189
    :sswitch_data_0
    .sparse-switch
        -0x31f8e793 -> :sswitch_3
        -0x201180e2 -> :sswitch_2
        0x1eafdd4a -> :sswitch_1
        0x243a219e -> :sswitch_0
    .end sparse-switch

    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    :sswitch_data_1
    .sparse-switch
        -0x31f8e793 -> :sswitch_7
        -0x201180e2 -> :sswitch_6
        0x1eafdd4a -> :sswitch_5
        0x243a219e -> :sswitch_4
    .end sparse-switch
.end method

.method private final getPriceStringForDisplay(Lcom/apple/android/music/commerce/model/FuseSkuDetails;)Ljava/lang/String;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-interface {p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getPriceFormatTemplate()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object v1, v0

    .line 10
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getSkuDetailToBuy()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    invoke-interface {v2}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getOfferType()Lcom/apple/android/music/commerce/model/OfferType;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-object v2, v0

    .line 22
    :goto_1
    sget-object v3, Lcom/apple/android/music/commerce/model/OfferType;->FREE_TRIAL:Lcom/apple/android/music/commerce/model/OfferType;

    .line 23
    .line 24
    const/4 v4, 0x1

    .line 25
    if-ne v2, v3, :cond_2

    .line 26
    .line 27
    move v2, v4

    .line 28
    goto :goto_2

    .line 29
    :cond_2
    const/4 v2, 0x0

    .line 30
    :goto_2
    if-eqz v1, :cond_4

    .line 31
    .line 32
    invoke-interface {p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getOriginalPrice()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    if-nez p1, :cond_3

    .line 37
    .line 38
    const-string p1, ""

    .line 39
    .line 40
    :cond_3
    const-string v0, "@@price@@"

    .line 41
    .line 42
    invoke-static {v1, v0, p1}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    :cond_4
    if-eqz v2, :cond_5

    .line 47
    .line 48
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 49
    .line 50
    const p1, 0x7f14081e

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    const-string p1, "getString(...)"

    .line 58
    .line 59
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-static {p1, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-static {p0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    return-object p0

    .line 75
    :cond_5
    return-object v0
.end method

.method private final getStudentPriceStringForDisplay(Lcom/apple/android/music/commerce/model/FuseSkuDetails;)Ljava/lang/String;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-interface {p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getPriceFormatTemplate()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object v1, v0

    .line 10
    :goto_0
    if-eqz v1, :cond_2

    .line 11
    .line 12
    invoke-interface {p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getOriginalPrice()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-nez p1, :cond_1

    .line 17
    .line 18
    const-string p1, ""

    .line 19
    .line 20
    :cond_1
    const-string v0, "@@price@@"

    .line 21
    .line 22
    invoke-static {v1, v0, p1}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    :cond_2
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const/4 v1, 0x1

    .line 31
    if-eqz p1, :cond_3

    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/BagConfig;->isAppleTVAvailable()Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    goto :goto_1

    .line 38
    :cond_3
    move p1, v1

    .line 39
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getSkuDetailToBuy()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    if-eqz v2, :cond_4

    .line 44
    .line 45
    invoke-interface {v2}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getOfferType()Lcom/apple/android/music/commerce/model/OfferType;

    .line 46
    .line 47
    .line 48
    :cond_4
    sget-object v2, Lcom/apple/android/music/commerce/model/OfferType;->Companion:Lcom/apple/android/music/commerce/model/OfferType$Companion;

    .line 49
    .line 50
    const-string v2, "getString(...)"

    .line 51
    .line 52
    if-eqz p1, :cond_5

    .line 53
    .line 54
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 55
    .line 56
    const p1, 0x7f140af0

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-static {p1, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-static {p0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    return-object p0

    .line 79
    :cond_5
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p1}, Llb/b;->k()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    sget-object v3, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;->STOREFRONTID_CHINA:Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;

    .line 88
    .line 89
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;->getStoreFrontId()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    if-eqz p1, :cond_6

    .line 98
    .line 99
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 100
    .line 101
    const p1, 0x7f140af1

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-static {p1, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-static {p0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    return-object p0

    .line 124
    :cond_6
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 125
    .line 126
    const p1, 0x7f140af3

    .line 127
    .line 128
    .line 129
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    invoke-static {p1, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    invoke-static {p0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    return-object p0
.end method


# virtual methods
.method public final getAppContext()Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getArtworkUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->artworkUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getButtonText()Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->skuDetailResponse:Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->getDefaultSkuId()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v0, v1

    .line 12
    :goto_0
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getFuseSkuDetailById(Ljava/lang/String;)Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getOfferType()Lcom/apple/android/music/commerce/model/OfferType;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    :cond_1
    sget-object v0, Lcom/apple/android/music/commerce/model/OfferType;->FREE_TRIAL:Lcom/apple/android/music/commerce/model/OfferType;

    .line 23
    .line 24
    if-ne v1, v0, :cond_2

    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    goto :goto_1

    .line 28
    :cond_2
    const/4 v0, 0x0

    .line 29
    :goto_1
    iget-object v1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->pageType:Ljava/lang/String;

    .line 30
    .line 31
    const-string v2, "subscribe"

    .line 32
    .line 33
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    const v2, 0x7f140ba3

    .line 38
    .line 39
    .line 40
    if-nez v1, :cond_8

    .line 41
    .line 42
    iget-object v1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->pageType:Ljava/lang/String;

    .line 43
    .line 44
    const-string v3, "upsell"

    .line 45
    .line 46
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_8

    .line 51
    .line 52
    iget-object v1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->pageType:Ljava/lang/String;

    .line 53
    .line 54
    const-string v3, "sonosauth"

    .line 55
    .line 56
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_3

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->pageType:Ljava/lang/String;

    .line 64
    .line 65
    const-string v1, "student"

    .line 66
    .line 67
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-nez v0, :cond_7

    .line 72
    .line 73
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->pageType:Ljava/lang/String;

    .line 74
    .line 75
    const-string v1, "studentreverification"

    .line 76
    .line 77
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-eqz v0, :cond_4

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->pageType:Ljava/lang/String;

    .line 85
    .line 86
    const-string v1, "studentsubscriptionoffers"

    .line 87
    .line 88
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    if-eqz v0, :cond_5

    .line 93
    .line 94
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 95
    .line 96
    const v0, 0x7f140ae5

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    return-object p0

    .line 104
    :cond_5
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->pageType:Ljava/lang/String;

    .line 105
    .line 106
    sget-object v1, Lcom/apple/android/music/utils/J0;->a:Ljava/lang/String;

    .line 107
    .line 108
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-eqz v0, :cond_6

    .line 113
    .line 114
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 115
    .line 116
    const v0, 0x7f1407a7

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    return-object p0

    .line 124
    :cond_6
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 125
    .line 126
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    return-object p0

    .line 131
    :cond_7
    :goto_2
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 132
    .line 133
    const v0, 0x7f140aef

    .line 134
    .line 135
    .line 136
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    return-object p0

    .line 141
    :cond_8
    :goto_3
    if-eqz v0, :cond_9

    .line 142
    .line 143
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 144
    .line 145
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    return-object p0

    .line 150
    :cond_9
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 151
    .line 152
    const v0, 0x7f140ba4

    .line 153
    .line 154
    .line 155
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    return-object p0
.end method

.method public final getCaption()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->pageType:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "subscribe"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->pageType:Ljava/lang/String;

    .line 12
    .line 13
    const-string v1, "contextualUpsell"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->pageType:Ljava/lang/String;

    .line 22
    .line 23
    const-string v1, "upsell"

    .line 24
    .line 25
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->pageType:Ljava/lang/String;

    .line 33
    .line 34
    const-string v0, "student"

    .line 35
    .line 36
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    const/4 p0, 0x0

    .line 40
    return-object p0

    .line 41
    :cond_1
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 42
    .line 43
    const v0, 0x7f140904

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0
.end method

.method public final getCipEligibleLiveResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->cipEligibleLiveResult:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFootNotes()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->pageType:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "student"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 12
    .line 13
    const v0, 0x7f140af2

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->pageType:Ljava/lang/String;

    .line 22
    .line 23
    const-string v1, "studentreverification"

    .line 24
    .line 25
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 32
    .line 33
    const v0, 0x7f140ae8

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0

    .line 41
    :cond_1
    const/4 p0, 0x0

    .line 42
    return-object p0
.end method

.method public final getFuseSkuDetailById(Ljava/lang/String;)Lcom/apple/android/music/commerce/model/FuseSkuDetails;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->skuDetailResponse:Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 6
    .line 7
    if-eqz p0, :cond_2

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->getSkuList()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_2

    .line 14
    .line 15
    check-cast p0, Ljava/lang/Iterable;

    .line 16
    .line 17
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 32
    .line 33
    invoke-interface {v1}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getSku()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    invoke-interface {v1}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getSku()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-eqz v2, :cond_1

    .line 45
    .line 46
    return-object v1

    .line 47
    :cond_2
    return-object v0
.end method

.method public final getIndividualOffer()Lcom/apple/android/music/commerce/model/FuseSkuDetails;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->skuDetailResponse:Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->getSkuList()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    check-cast p0, Ljava/lang/Iterable;

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 28
    .line 29
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->isStudent()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-nez v1, :cond_0

    .line 34
    .line 35
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->isFamily()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_0

    .line 40
    .line 41
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getSku()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    return-object v0

    .line 45
    :cond_1
    const/4 p0, 0x0

    .line 46
    return-object p0
.end method

.method public final getItemAdamId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->itemAdamId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getItemId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->itemAdamId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMainDescription()Ljava/lang/String;
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->pageType:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "subscribe"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const-string v2, "@@price@@"

    .line 10
    .line 11
    const/4 v3, 0x2

    .line 12
    const/4 v4, 0x1

    .line 13
    const/4 v5, 0x0

    .line 14
    const-string v6, ""

    .line 15
    .line 16
    if-nez v1, :cond_c

    .line 17
    .line 18
    const-string v1, "contextualUpsell"

    .line 19
    .line 20
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_c

    .line 25
    .line 26
    const-string v1, "sonosauth"

    .line 27
    .line 28
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_c

    .line 33
    .line 34
    const-string v1, "upsell"

    .line 35
    .line 36
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    goto/16 :goto_3

    .line 43
    .line 44
    :cond_0
    const-string v1, "student"

    .line 45
    .line 46
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_1

    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getStudentOffer()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-direct {p0, v0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getStudentPriceStringForDisplay(Lcom/apple/android/music/commerce/model/FuseSkuDetails;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    return-object p0

    .line 61
    :cond_1
    const-string v1, "studentsubscriptionoffers"

    .line 62
    .line 63
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    const-string v7, "getString(...)"

    .line 68
    .line 69
    if-eqz v1, :cond_5

    .line 70
    .line 71
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getStudentOffer()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    if-eqz v0, :cond_2

    .line 76
    .line 77
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getPriceFormatTemplate()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    goto :goto_0

    .line 82
    :cond_2
    move-object v1, v5

    .line 83
    :goto_0
    if-eqz v1, :cond_4

    .line 84
    .line 85
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getOriginalPrice()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    if-nez v4, :cond_3

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_3
    move-object v6, v4

    .line 93
    :goto_1
    invoke-static {v1, v2, v6}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 98
    .line 99
    const v2, 0x7f140ae6

    .line 100
    .line 101
    .line 102
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-static {v1, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-direct {p0, v0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getPriceStringForDisplay(Lcom/apple/android/music/commerce/model/FuseSkuDetails;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    filled-new-array {p0, v5}, [Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    invoke-static {p0, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    invoke-static {v1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    return-object p0

    .line 126
    :cond_5
    const-string v1, "sdk_upsell"

    .line 127
    .line 128
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    if-eqz v1, :cond_9

    .line 133
    .line 134
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->skuDetailResponse:Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 135
    .line 136
    if-eqz v0, :cond_6

    .line 137
    .line 138
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->getDefaultSkuId()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v5

    .line 142
    :cond_6
    invoke-virtual {p0, v5}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getFuseSkuDetailById(Ljava/lang/String;)Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    if-eqz v0, :cond_8

    .line 147
    .line 148
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getPriceFormatTemplate()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    if-eqz v1, :cond_8

    .line 153
    .line 154
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getOriginalPrice()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    if-nez v0, :cond_7

    .line 159
    .line 160
    goto :goto_2

    .line 161
    :cond_7
    move-object v6, v0

    .line 162
    :goto_2
    invoke-static {v1, v2, v6}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v6

    .line 166
    :cond_8
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 167
    .line 168
    const v0, 0x7f1408cc

    .line 169
    .line 170
    .line 171
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    invoke-static {p0, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    invoke-static {v0, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    invoke-static {p0, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object p0

    .line 190
    return-object p0

    .line 191
    :cond_9
    const-string v1, "studentreverification"

    .line 192
    .line 193
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    move-result v1

    .line 197
    if-eqz v1, :cond_a

    .line 198
    .line 199
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 200
    .line 201
    const v0, 0x7f140ae9

    .line 202
    .line 203
    .line 204
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object p0

    .line 208
    invoke-static {p0, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    return-object p0

    .line 212
    :cond_a
    sget-object v1, Lcom/apple/android/music/utils/J0;->a:Ljava/lang/String;

    .line 213
    .line 214
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 215
    .line 216
    .line 217
    move-result v0

    .line 218
    if-eqz v0, :cond_b

    .line 219
    .line 220
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 221
    .line 222
    const v0, 0x7f140aeb

    .line 223
    .line 224
    .line 225
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object p0

    .line 229
    invoke-static {p0, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    return-object p0

    .line 233
    :cond_b
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 234
    .line 235
    const v0, 0x7f140be1

    .line 236
    .line 237
    .line 238
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object p0

    .line 242
    invoke-static {p0, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    return-object p0

    .line 246
    :cond_c
    :goto_3
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->skuDetailResponse:Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 247
    .line 248
    if-eqz v0, :cond_d

    .line 249
    .line 250
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->getDefaultSkuId()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v5

    .line 254
    :cond_d
    invoke-virtual {p0, v5}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getFuseSkuDetailById(Ljava/lang/String;)Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    iget-object v1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->skuDetailResponse:Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 259
    .line 260
    if-eqz v1, :cond_e

    .line 261
    .line 262
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->getDefaultSkuId()Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    :cond_e
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    if-eqz v0, :cond_f

    .line 269
    .line 270
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getFreeTrialPeriod()Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    :cond_f
    if-eqz v0, :cond_10

    .line 274
    .line 275
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getOriginalPriceFormatted()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    :cond_10
    if-eqz v0, :cond_13

    .line 279
    .line 280
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getOfferType()Lcom/apple/android/music/commerce/model/OfferType;

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    sget-object v5, Lcom/apple/android/music/commerce/model/OfferType;->FREE_TRIAL:Lcom/apple/android/music/commerce/model/OfferType;

    .line 285
    .line 286
    if-ne v1, v5, :cond_13

    .line 287
    .line 288
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getPriceFormatTemplate()Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v1

    .line 292
    if-eqz v1, :cond_12

    .line 293
    .line 294
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getOriginalPrice()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v5

    .line 298
    if-nez v5, :cond_11

    .line 299
    .line 300
    goto :goto_4

    .line 301
    :cond_11
    move-object v6, v5

    .line 302
    :goto_4
    invoke-static {v1, v2, v6}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v6

    .line 306
    :cond_12
    invoke-direct {p0, v4}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getBaseDescriptionString(Z)Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object p0

    .line 310
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getFreeTrialPeriod()Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    filled-new-array {v0, v6}, [Ljava/lang/Object;

    .line 315
    .line 316
    .line 317
    move-result-object v0

    .line 318
    invoke-static {v0, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 319
    .line 320
    .line 321
    move-result-object v0

    .line 322
    invoke-static {p0, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object p0

    .line 326
    return-object p0

    .line 327
    :cond_13
    const/4 v1, 0x0

    .line 328
    invoke-direct {p0, v1}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getBaseDescriptionString(Z)Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v1

    .line 332
    invoke-direct {p0, v0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getPriceStringForDisplay(Lcom/apple/android/music/commerce/model/FuseSkuDetails;)Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object p0

    .line 336
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object p0

    .line 340
    invoke-static {p0, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 341
    .line 342
    .line 343
    move-result-object p0

    .line 344
    invoke-static {v1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object p0

    .line 348
    return-object p0
.end method

.method public final getMainTitle()Ljava/lang/String;
    .locals 9

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getSkuDetailToBuy()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getOfferType()Lcom/apple/android/music/commerce/model/OfferType;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v1

    .line 14
    :goto_0
    sget-object v2, Lcom/apple/android/music/commerce/model/OfferType;->FREE_TRIAL:Lcom/apple/android/music/commerce/model/OfferType;

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v4, 0x1

    .line 18
    if-ne v0, v2, :cond_1

    .line 19
    .line 20
    move v0, v4

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    move v0, v3

    .line 23
    :goto_1
    iget-object v2, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->pageType:Ljava/lang/String;

    .line 24
    .line 25
    const-string v5, "subscribe"

    .line 26
    .line 27
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    const v6, 0x7f140be4

    .line 32
    .line 33
    .line 34
    const v7, 0x7f140be3

    .line 35
    .line 36
    .line 37
    const-string v8, "getString(...)"

    .line 38
    .line 39
    if-nez v5, :cond_17

    .line 40
    .line 41
    const-string v5, "upsell"

    .line 42
    .line 43
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    if-nez v5, :cond_17

    .line 48
    .line 49
    const-string v5, "sonosauth"

    .line 50
    .line 51
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    if-eqz v5, :cond_2

    .line 56
    .line 57
    goto/16 :goto_8

    .line 58
    .line 59
    :cond_2
    const-string v5, "contextualUpsell"

    .line 60
    .line 61
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    if-eqz v5, :cond_c

    .line 66
    .line 67
    iget-object v2, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->contentType:Ljava/lang/Integer;

    .line 68
    .line 69
    if-nez v2, :cond_3

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_3
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    if-eq v2, v4, :cond_9

    .line 77
    .line 78
    :goto_2
    iget-object v2, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->contentType:Ljava/lang/Integer;

    .line 79
    .line 80
    if-nez v2, :cond_4

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_4
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    const/4 v3, 0x3

    .line 88
    if-ne v2, v3, :cond_5

    .line 89
    .line 90
    goto :goto_5

    .line 91
    :cond_5
    :goto_3
    iget-object v1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->contentType:Ljava/lang/Integer;

    .line 92
    .line 93
    if-nez v1, :cond_6

    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_6
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    const/4 v2, 0x4

    .line 101
    if-ne v1, v2, :cond_8

    .line 102
    .line 103
    if-eqz v0, :cond_7

    .line 104
    .line 105
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 106
    .line 107
    const v0, 0x7f140398

    .line 108
    .line 109
    .line 110
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    return-object p0

    .line 115
    :cond_7
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 116
    .line 117
    const v0, 0x7f140397

    .line 118
    .line 119
    .line 120
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    return-object p0

    .line 125
    :cond_8
    :goto_4
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 126
    .line 127
    invoke-virtual {p0, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    return-object p0

    .line 132
    :cond_9
    :goto_5
    if-eqz v0, :cond_b

    .line 133
    .line 134
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 135
    .line 136
    invoke-virtual {v0, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    invoke-static {v0, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getSkuDetailToBuy()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    if-eqz p0, :cond_a

    .line 148
    .line 149
    invoke-interface {p0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getFreeTrialPeriod()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    :cond_a
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    invoke-static {p0, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    return-object p0

    .line 166
    :cond_b
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 167
    .line 168
    const v0, 0x7f140396

    .line 169
    .line 170
    .line 171
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    return-object p0

    .line 176
    :cond_c
    const-string v0, "student"

    .line 177
    .line 178
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result v0

    .line 182
    if-eqz v0, :cond_d

    .line 183
    .line 184
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    invoke-virtual {v0}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->lastBagConfig()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 200
    .line 201
    const v0, 0x7f140af4

    .line 202
    .line 203
    .line 204
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object p0

    .line 208
    return-object p0

    .line 209
    :cond_d
    const-string v0, "studentsubscriptionoffers"

    .line 210
    .line 211
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    if-eqz v0, :cond_e

    .line 216
    .line 217
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 218
    .line 219
    const v0, 0x7f140ae7

    .line 220
    .line 221
    .line 222
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object p0

    .line 226
    return-object p0

    .line 227
    :cond_e
    const-string v0, "sdk_upsell"

    .line 228
    .line 229
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    move-result v0

    .line 233
    if-eqz v0, :cond_f

    .line 234
    .line 235
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 236
    .line 237
    const v0, 0x7f1408cd

    .line 238
    .line 239
    .line 240
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object p0

    .line 244
    return-object p0

    .line 245
    :cond_f
    const-string v0, "studentreverification"

    .line 246
    .line 247
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 248
    .line 249
    .line 250
    move-result v0

    .line 251
    if-eqz v0, :cond_15

    .line 252
    .line 253
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->daysUntilReverification:Ljava/lang/Integer;

    .line 254
    .line 255
    if-nez v0, :cond_10

    .line 256
    .line 257
    goto :goto_6

    .line 258
    :cond_10
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 259
    .line 260
    .line 261
    move-result v1

    .line 262
    if-ne v1, v4, :cond_11

    .line 263
    .line 264
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 265
    .line 266
    const v0, 0x7f140aed

    .line 267
    .line 268
    .line 269
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object p0

    .line 273
    invoke-static {p0, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    return-object p0

    .line 277
    :cond_11
    :goto_6
    if-nez v0, :cond_12

    .line 278
    .line 279
    goto :goto_7

    .line 280
    :cond_12
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 281
    .line 282
    .line 283
    move-result v0

    .line 284
    const/4 v1, 0x2

    .line 285
    if-ne v0, v1, :cond_13

    .line 286
    .line 287
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 288
    .line 289
    const v0, 0x7f140aee

    .line 290
    .line 291
    .line 292
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object p0

    .line 296
    invoke-static {p0, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 297
    .line 298
    .line 299
    return-object p0

    .line 300
    :cond_13
    :goto_7
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 301
    .line 302
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    iget-object v1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->daysUntilReverification:Ljava/lang/Integer;

    .line 307
    .line 308
    if-eqz v1, :cond_14

    .line 309
    .line 310
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 311
    .line 312
    .line 313
    move-result v3

    .line 314
    :cond_14
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->daysUntilReverification:Ljava/lang/Integer;

    .line 315
    .line 316
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object p0

    .line 320
    const v1, 0x7f120033

    .line 321
    .line 322
    .line 323
    invoke-virtual {v0, v1, v3, p0}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object p0

    .line 327
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 328
    .line 329
    .line 330
    return-object p0

    .line 331
    :cond_15
    sget-object v0, Lcom/apple/android/music/utils/J0;->a:Ljava/lang/String;

    .line 332
    .line 333
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 334
    .line 335
    .line 336
    move-result v0

    .line 337
    if-eqz v0, :cond_16

    .line 338
    .line 339
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 340
    .line 341
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 342
    .line 343
    .line 344
    move-result-object p0

    .line 345
    const v0, 0x7f140aec

    .line 346
    .line 347
    .line 348
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object p0

    .line 352
    return-object p0

    .line 353
    :cond_16
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 354
    .line 355
    invoke-virtual {p0, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object p0

    .line 359
    return-object p0

    .line 360
    :cond_17
    :goto_8
    if-eqz v0, :cond_19

    .line 361
    .line 362
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 363
    .line 364
    invoke-virtual {v0, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v0

    .line 368
    invoke-static {v0, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getSkuDetailToBuy()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 372
    .line 373
    .line 374
    move-result-object p0

    .line 375
    if-eqz p0, :cond_18

    .line 376
    .line 377
    invoke-interface {p0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getFreeTrialPeriod()Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object v1

    .line 381
    :cond_18
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 382
    .line 383
    .line 384
    move-result-object p0

    .line 385
    invoke-static {p0, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 386
    .line 387
    .line 388
    move-result-object p0

    .line 389
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 390
    .line 391
    .line 392
    move-result-object p0

    .line 393
    return-object p0

    .line 394
    :cond_19
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 395
    .line 396
    invoke-virtual {p0, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 397
    .line 398
    .line 399
    move-result-object p0

    .line 400
    return-object p0
.end method

.method public final getNoLongerStudentFlow()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->noLongerStudentFlow:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getPageType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->pageType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getParams()Ljava/util/HashMap;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->params:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSecondaryButtonText()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->pageType:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "studentreverification"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 12
    .line 13
    const v0, 0x7f140aea

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    return-object p0
.end method

.method public final getSkuDetailToBuy()Lcom/apple/android/music/commerce/model/FuseSkuDetails;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->pageType:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "subscribe"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_3

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->pageType:Ljava/lang/String;

    .line 13
    .line 14
    const-string v2, "contextualUpsell"

    .line 15
    .line 16
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_3

    .line 21
    .line 22
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->pageType:Ljava/lang/String;

    .line 23
    .line 24
    const-string v2, "upsell"

    .line 25
    .line 26
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_3

    .line 31
    .line 32
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->pageType:Ljava/lang/String;

    .line 33
    .line 34
    const-string v2, "sdk_upsell"

    .line 35
    .line 36
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_3

    .line 41
    .line 42
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->pageType:Ljava/lang/String;

    .line 43
    .line 44
    const-string v2, "sonosauth"

    .line 45
    .line 46
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_0

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->pageType:Ljava/lang/String;

    .line 54
    .line 55
    const-string v2, "studentsubscriptionoffers"

    .line 56
    .line 57
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_1

    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getStudentOffer()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    return-object p0

    .line 68
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->pageType:Ljava/lang/String;

    .line 69
    .line 70
    const-string v2, "studentreverification"

    .line 71
    .line 72
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_2

    .line 77
    .line 78
    iget-boolean v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->noLongerStudentFlow:Z

    .line 79
    .line 80
    if-eqz v0, :cond_2

    .line 81
    .line 82
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getIndividualOffer()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    return-object p0

    .line 87
    :cond_2
    return-object v1

    .line 88
    :cond_3
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->skuDetailResponse:Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 89
    .line 90
    if-eqz v0, :cond_4

    .line 91
    .line 92
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->getDefaultSkuId()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    :cond_4
    invoke-virtual {p0, v1}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getFuseSkuDetailById(Ljava/lang/String;)Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    return-object p0
.end method

.method public final getStudentOffer()Lcom/apple/android/music/commerce/model/FuseSkuDetails;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->skuDetailResponse:Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->getSkuList()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    check-cast p0, Ljava/lang/Iterable;

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 28
    .line 29
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->isStudent()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    return-object v0

    .line 36
    :cond_1
    const/4 p0, 0x0

    .line 37
    return-object p0
.end method

.method public final getStudentVerificationUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->skuDetailResponse:Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->getStudentVerificationUrl()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public final getUIActionLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->uiActionLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    return-object p0
.end method

.method public final parseArguments(Landroid/os/Bundle;)V
    .locals 4

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    const-string v2, "pageType"

    .line 7
    .line 8
    invoke-virtual {p1, v2, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v2, v1

    .line 14
    :goto_0
    iput-object v2, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->pageType:Ljava/lang/String;

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    const-string v2, "pageParams"

    .line 19
    .line 20
    invoke-virtual {p1, v2}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move-object v2, v1

    .line 26
    :goto_1
    check-cast v2, Ljava/util/HashMap;

    .line 27
    .line 28
    iput-object v2, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->params:Ljava/util/HashMap;

    .line 29
    .line 30
    if-eqz p1, :cond_2

    .line 31
    .line 32
    const-string v2, "artwork_url"

    .line 33
    .line 34
    invoke-virtual {p1, v2, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    move-object v2, v1

    .line 40
    :goto_2
    iput-object v2, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->artworkUrl:Ljava/lang/String;

    .line 41
    .line 42
    if-eqz p1, :cond_3

    .line 43
    .line 44
    const-string v2, "intent_key_content_type"

    .line 45
    .line 46
    const/4 v3, 0x0

    .line 47
    invoke-virtual {p1, v2, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    goto :goto_3

    .line 56
    :cond_3
    move-object v2, v1

    .line 57
    :goto_3
    iput-object v2, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->contentType:Ljava/lang/Integer;

    .line 58
    .line 59
    if-eqz p1, :cond_4

    .line 60
    .line 61
    const-string v2, "adamId"

    .line 62
    .line 63
    invoke-virtual {p1, v2, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    goto :goto_4

    .line 68
    :cond_4
    move-object p1, v1

    .line 69
    :goto_4
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->itemAdamId:Ljava/lang/String;

    .line 70
    .line 71
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->params:Ljava/util/HashMap;

    .line 72
    .line 73
    if-eqz p1, :cond_6

    .line 74
    .line 75
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    const-string v0, "days_pending_reverification"

    .line 79
    .line 80
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    if-eqz p1, :cond_6

    .line 85
    .line 86
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->params:Ljava/util/HashMap;

    .line 87
    .line 88
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    check-cast p1, Ljava/lang/String;

    .line 96
    .line 97
    if-eqz p1, :cond_5

    .line 98
    .line 99
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    :cond_5
    iput-object v1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->daysUntilReverification:Ljava/lang/Integer;

    .line 108
    .line 109
    :cond_6
    return-void
.end method

.method public final setAppContext(Landroid/content/Context;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->appContext:Landroid/content/Context;

    .line 7
    .line 8
    return-void
.end method

.method public final setArtworkUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->artworkUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setData(Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;)V
    .locals 1

    .line 1
    const-string v0, "skuDetailResponse"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->skuDetailResponse:Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 7
    .line 8
    return-void
.end method

.method public final setItemAdamId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->itemAdamId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setNoLongerStudentFlow(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->noLongerStudentFlow:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setPageType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->pageType:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setParams(Ljava/util/HashMap;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->params:Ljava/util/HashMap;

    .line 2
    .line 3
    return-void
.end method
