.class public final Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;
.super Lcom/apple/android/music/social/viewmodel/SocialViewModel;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001d\u0010\u000c\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010R \u0010\u0013\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000e0\u00120\u00118\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014R \u0010\u0015\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00060\u00120\u00118\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0014R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u001cR\u001d\u0010!\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000e0\u00120\u001e8F\u00a2\u0006\u0006\u001a\u0004\u0008\u001f\u0010 R\u001d\u0010#\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00060\u00120\u001e8F\u00a2\u0006\u0006\u001a\u0004\u0008\"\u0010 \u00a8\u0006$"
    }
    d2 = {
        "Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;",
        "Lcom/apple/android/music/social/viewmodel/SocialViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "",
        "loadUserProfile",
        "()V",
        "",
        "isDiscoverable",
        "isContactCheckAllowed",
        "updateUserPrivacyPreference",
        "(ZZ)V",
        "Lcom/apple/android/music/storeapi/model/UserProfile;",
        "cachedUserProfile",
        "Lcom/apple/android/music/storeapi/model/UserProfile;",
        "Landroidx/lifecycle/MutableLiveData;",
        "Lcom/apple/android/music/common/T0;",
        "_userProfileResult",
        "Landroidx/lifecycle/MutableLiveData;",
        "_updatePrivacyResult",
        "LNj/r0;",
        "loadProfileJob",
        "LNj/r0;",
        "updatePrivacyJob",
        "LNj/D;",
        "userProfileErrorHandler",
        "LNj/D;",
        "updatePrivacyErrorHandler",
        "Landroidx/lifecycle/H;",
        "getUserProfileResult",
        "()Landroidx/lifecycle/H;",
        "userProfileResult",
        "getUpdatePrivacyResult",
        "updatePrivacyResult",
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


# instance fields
.field private final _updatePrivacyResult:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation
.end field

.field private final _userProfileResult:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "Lcom/apple/android/music/storeapi/model/UserProfile;",
            ">;>;"
        }
    .end annotation
.end field

.field private volatile cachedUserProfile:Lcom/apple/android/music/storeapi/model/UserProfile;

.field private loadProfileJob:LNj/r0;

.field private final updatePrivacyErrorHandler:LNj/D;

.field private updatePrivacyJob:LNj/r0;

.field private final userProfileErrorHandler:LNj/D;


# direct methods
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
    invoke-direct {p0, p1}, Lcom/apple/android/music/social/viewmodel/SocialViewModel;-><init>(Landroid/app/Application;)V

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
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;->_userProfileResult:Landroidx/lifecycle/MutableLiveData;

    .line 15
    .line 16
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 17
    .line 18
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;->_updatePrivacyResult:Landroidx/lifecycle/MutableLiveData;

    .line 22
    .line 23
    new-instance p1, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel$b;

    .line 24
    .line 25
    invoke-direct {p1, p0}, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel$b;-><init>(Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;)V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;->userProfileErrorHandler:LNj/D;

    .line 29
    .line 30
    new-instance p1, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel$c;

    .line 31
    .line 32
    invoke-direct {p1, p0}, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel$c;-><init>(Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;)V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;->updatePrivacyErrorHandler:LNj/D;

    .line 36
    .line 37
    return-void
.end method

.method public static final synthetic access$getCachedUserProfile$p(Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;)Lcom/apple/android/music/storeapi/model/UserProfile;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;->cachedUserProfile:Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_updatePrivacyResult$p(Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;->_updatePrivacyResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_userProfileResult$p(Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;->_userProfileResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$setCachedUserProfile$p(Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;Lcom/apple/android/music/storeapi/model/UserProfile;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;->cachedUserProfile:Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public final getUpdatePrivacyResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/common/T0<",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;->_updatePrivacyResult:Landroidx/lifecycle/MutableLiveData;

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
            "Lcom/apple/android/music/storeapi/model/UserProfile;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;->_userProfileResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final loadUserProfile()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;->loadProfileJob:LNj/r0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;->cachedUserProfile:Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    :goto_0
    return-void

    .line 18
    :cond_1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 23
    .line 24
    sget-object v1, LXj/b;->b:LXj/b;

    .line 25
    .line 26
    iget-object v2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;->userProfileErrorHandler:LNj/D;

    .line 27
    .line 28
    invoke-virtual {v1, v2}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    new-instance v2, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel$a;

    .line 33
    .line 34
    const/4 v3, 0x0

    .line 35
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel$a;-><init>(Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;Lkotlin/coroutines/Continuation;)V

    .line 36
    .line 37
    .line 38
    const/4 v4, 0x2

    .line 39
    invoke-static {v0, v1, v3, v2, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iput-object v0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;->loadProfileJob:LNj/r0;

    .line 44
    .line 45
    return-void
.end method

.method public final updateUserPrivacyPreference(ZZ)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;->updatePrivacyJob:LNj/r0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 18
    .line 19
    sget-object v1, LXj/b;->b:LXj/b;

    .line 20
    .line 21
    iget-object v2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;->updatePrivacyErrorHandler:LNj/D;

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    new-instance v2, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel$e;

    .line 28
    .line 29
    const/4 v3, 0x0

    .line 30
    invoke-direct {v2, p0, p1, p2, v3}, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel$e;-><init>(Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;ZZLkotlin/coroutines/Continuation;)V

    .line 31
    .line 32
    .line 33
    const/4 p1, 0x2

    .line 34
    invoke-static {v0, v1, v3, v2, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacyConfirmationViewModel;->updatePrivacyJob:LNj/r0;

    .line 39
    .line 40
    return-void
.end method
