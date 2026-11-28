.class public final Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0007\u0018\u0000 82\u00020\u0001:\u00019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\r\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\r\u0010\u000c\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000c\u0010\u000bJ\r\u0010\r\u001a\u00020\t\u00a2\u0006\u0004\u0008\r\u0010\u000bJ\u001b\u0010\u0010\u001a\u00020\t2\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\t0\u000e\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R \u0010\u001a\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00190\u00180\u00178\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001bR\"\u0010\u001e\u001a\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c0\u00178\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001bR\u001a\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\u001f0\u00178\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008 \u0010\u001bR\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\"\u0010#\u001a\u0004\u0008$\u0010%R\u001b\u0010)\u001a\u00020!8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\'\u0010#\u001a\u0004\u0008(\u0010%R$\u0010+\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008+\u0010,\u001a\u0004\u0008-\u0010.\"\u0004\u0008/\u00100R\u001d\u00104\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00190\u0018018F\u00a2\u0006\u0006\u001a\u0004\u00082\u00103R\u001f\u00106\u001a\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c018F\u00a2\u0006\u0006\u001a\u0004\u00085\u00103R\u0017\u00107\u001a\u0008\u0012\u0004\u0012\u00020\u001f018F\u00a2\u0006\u0006\u001a\u0004\u00087\u00103\u00a8\u0006:"
    }
    d2 = {
        "Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "Lcom/apple/android/music/storeapi/model/UserProfile;",
        "getProfile",
        "()Lcom/apple/android/music/storeapi/model/UserProfile;",
        "",
        "loadSocialProfile",
        "()V",
        "getCommerceOffers",
        "getLinkedApps",
        "Lkotlin/Function0;",
        "onSignOut",
        "signOut",
        "(Loi/a;)V",
        "",
        "musicId",
        "Lcom/apple/android/music/model/BaseResponse;",
        "revokeAppPermissions",
        "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/lifecycle/MutableLiveData;",
        "Lcom/apple/android/music/common/T0;",
        "Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;",
        "_userProfileResult",
        "Landroidx/lifecycle/MutableLiveData;",
        "",
        "LS9/e;",
        "_musicSDKAccessList",
        "",
        "_isUserEligibleFreeTrial",
        "Lw9/a;",
        "mediaApi$delegate",
        "Lai/k;",
        "getMediaApi",
        "()Lw9/a;",
        "mediaApi",
        "socialProfileApi$delegate",
        "getSocialProfileApi",
        "socialProfileApi",
        "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
        "socialProfile",
        "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
        "getSocialProfile",
        "()Lcom/apple/android/music/mediaapi/models/SocialProfile;",
        "setSocialProfile",
        "(Lcom/apple/android/music/mediaapi/models/SocialProfile;)V",
        "Landroidx/lifecycle/H;",
        "getUserProfileResult",
        "()Landroidx/lifecycle/H;",
        "userProfileResult",
        "getMusicSDKAccessList",
        "musicSDKAccessList",
        "isUserEligibleFreeTrial",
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

.field public static final Companion:Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel$a;

.field private static final TAG:Ljava/lang/String; = "AccountSettingsViewModel"

.field private static final gson:Lcom/google/gson/Gson;


# instance fields
.field private final _isUserEligibleFreeTrial:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final _musicSDKAccessList:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/util/List<",
            "LS9/e;",
            ">;>;"
        }
    .end annotation
.end field

.field private final _userProfileResult:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;",
            ">;>;"
        }
    .end annotation
.end field

.field private final mediaApi$delegate:Lai/k;

.field private socialProfile:Lcom/apple/android/music/mediaapi/models/SocialProfile;

.field private final socialProfileApi$delegate:Lai/k;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;->Companion:Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel$a;

    .line 7
    .line 8
    new-instance v0, Lcom/google/gson/Gson;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;->gson:Lcom/google/gson/Gson;

    .line 14
    .line 15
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
    iput-object p1, p0, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;->_userProfileResult:Landroidx/lifecycle/MutableLiveData;

    .line 15
    .line 16
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 17
    .line 18
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;->_musicSDKAccessList:Landroidx/lifecycle/MutableLiveData;

    .line 22
    .line 23
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 24
    .line 25
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 26
    .line 27
    invoke-direct {p1, v0}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;->_isUserEligibleFreeTrial:Landroidx/lifecycle/MutableLiveData;

    .line 31
    .line 32
    new-instance p1, LQa/a;

    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    invoke-direct {p1, v0}, LQa/a;-><init>(I)V

    .line 36
    .line 37
    .line 38
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iput-object p1, p0, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;->mediaApi$delegate:Lai/k;

    .line 43
    .line 44
    new-instance p1, LQa/b;

    .line 45
    .line 46
    const/4 v0, 0x0

    .line 47
    invoke-direct {p1, v0}, LQa/b;-><init>(I)V

    .line 48
    .line 49
    .line 50
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iput-object p1, p0, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;->socialProfileApi$delegate:Lai/k;

    .line 55
    .line 56
    return-void
.end method

.method public static synthetic a()Lw9/a;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;->socialProfileApi_delegate$lambda$1()Lw9/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final synthetic access$getMediaApi(Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;)Lw9/a;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;->getMediaApi()Lw9/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getSocialProfileApi(Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;)Lw9/a;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;->getSocialProfileApi()Lw9/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$get_isUserEligibleFreeTrial$p(Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;->_isUserEligibleFreeTrial:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_musicSDKAccessList$p(Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;->_musicSDKAccessList:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_userProfileResult$p(Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;->_userProfileResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b()Lw9/a;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;->mediaApi_delegate$lambda$0()Lw9/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private final getMediaApi()Lw9/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;->mediaApi$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lw9/a;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getSocialProfileApi()Lw9/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;->socialProfileApi$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lw9/a;

    .line 8
    .line 9
    return-object p0
.end method

.method private static final mediaApi_delegate$lambda$0()Lw9/a;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApiWithHTTPCache()Lw9/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private static final socialProfileApi_delegate$lambda$1()Lw9/a;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApi()Lw9/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method


# virtual methods
.method public final getCommerceOffers()V
    .locals 4

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 6
    .line 7
    sget-object v1, LXj/b;->b:LXj/b;

    .line 8
    .line 9
    new-instance v2, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel$b;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel$b;-><init>(Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    const/4 p0, 0x2

    .line 16
    invoke-static {v0, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final getLinkedApps()V
    .locals 4

    .line 1
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel$c;

    .line 4
    .line 5
    invoke-direct {v1, v0}, Lei/a;-><init>(Lei/e$b;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 13
    .line 14
    sget-object v2, LXj/b;->b:LXj/b;

    .line 15
    .line 16
    invoke-virtual {v2, v1}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    new-instance v2, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel$d;

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel$d;-><init>(Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    const/4 p0, 0x2

    .line 27
    invoke-static {v0, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final getMusicSDKAccessList()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/util/List<",
            "LS9/e;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;->_musicSDKAccessList:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getProfile()Lcom/apple/android/music/storeapi/model/UserProfile;
    .locals 2

    .line 1
    invoke-static {}, LJ3/F;->b()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Llb/b;->i()Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-interface {p0, v0, v1}, Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;->userProfile(J)Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final getSocialProfile()Lcom/apple/android/music/mediaapi/models/SocialProfile;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;->socialProfile:Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getUserProfileResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/common/T0<",
            "Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;->_userProfileResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isUserEligibleFreeTrial()Landroidx/lifecycle/H;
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
    iget-object p0, p0, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;->_isUserEligibleFreeTrial:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final loadSocialProfile()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel$e;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel$e;-><init>(Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 11
    .line 12
    sget-object v2, LXj/b;->b:LXj/b;

    .line 13
    .line 14
    invoke-virtual {v2, v0}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v2, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel$f;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel$f;-><init>(Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 22
    .line 23
    .line 24
    const/4 p0, 0x2

    .line 25
    invoke-static {v1, v0, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final revokeAppPermissions(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/model/BaseResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel$g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel$g;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel$g;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel$g;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel$g;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel$g;-><init>(Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel$g;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel$g;->c:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    :try_start_0
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    :try_start_1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 52
    .line 53
    .line 54
    iput v2, v0, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel$g;->c:I

    .line 55
    .line 56
    invoke-static {p1, v0}, LLb/b;->a(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    if-ne p0, p2, :cond_3

    .line 61
    .line 62
    return-object p2

    .line 63
    :cond_3
    :goto_1
    check-cast p0, Ljava/lang/String;

    .line 64
    .line 65
    sget-object p1, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;->gson:Lcom/google/gson/Gson;

    .line 66
    .line 67
    const-class p2, Lcom/apple/android/music/model/BaseResponse;

    .line 68
    .line 69
    invoke-virtual {p1, p0, p2}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    check-cast p0, Lcom/apple/android/music/model/BaseResponse;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 74
    .line 75
    return-object p0

    .line 76
    :catch_0
    const/4 p0, 0x0

    .line 77
    return-object p0
.end method

.method public final setSocialProfile(Lcom/apple/android/music/mediaapi/models/SocialProfile;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;->socialProfile:Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 2
    .line 3
    return-void
.end method

.method public final signOut(Loi/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "onSignOut"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    new-instance v0, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel$h;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {v0, p1, v1}, Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel$h;-><init>(Loi/a;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x3

    .line 17
    invoke-static {p0, v1, v1, v0, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 18
    .line 19
    .line 20
    return-void
.end method
