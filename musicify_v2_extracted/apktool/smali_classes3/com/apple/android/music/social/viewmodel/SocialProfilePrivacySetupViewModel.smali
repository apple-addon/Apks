.class public final Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;
.super Lcom/apple/android/music/social/viewmodel/SocialViewModel;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\"\u0010\u000f\u001a\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e0\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016R\u001f\u0010\u001a\u001a\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e0\u00178F\u00a2\u0006\u0006\u001a\u0004\u0008\u0018\u0010\u0019\u00a8\u0006\u001b"
    }
    d2 = {
        "Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;",
        "Lcom/apple/android/music/social/viewmodel/SocialViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "",
        "isPrivate",
        "isDiscoverableByContact",
        "isContactsCheckAllowed",
        "",
        "commitPrivacyAndOnboard",
        "(ZZZ)V",
        "Landroidx/lifecycle/MutableLiveData;",
        "Lcom/apple/android/music/common/T0;",
        "_updateResult",
        "Landroidx/lifecycle/MutableLiveData;",
        "LNj/r0;",
        "updateJob",
        "LNj/r0;",
        "LNj/D;",
        "updateErrorHandler",
        "LNj/D;",
        "Landroidx/lifecycle/H;",
        "getUpdateResult",
        "()Landroidx/lifecycle/H;",
        "updateResult",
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
.field private final _updateResult:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation
.end field

.field private final updateErrorHandler:LNj/D;

.field private updateJob:LNj/r0;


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
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;->_updateResult:Landroidx/lifecycle/MutableLiveData;

    .line 15
    .line 16
    new-instance p1, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel$b;

    .line 17
    .line 18
    invoke-direct {p1, p0}, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel$b;-><init>(Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;->updateErrorHandler:LNj/D;

    .line 22
    .line 23
    return-void
.end method

.method public static final synthetic access$get_updateResult$p(Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;->_updateResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final commitPrivacyAndOnboard(ZZZ)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;->updateJob:LNj/r0;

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
    iget-object v2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;->updateErrorHandler:LNj/D;

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    new-instance v2, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel$a;

    .line 28
    .line 29
    const/4 v7, 0x0

    .line 30
    move-object v3, p0

    .line 31
    move v4, p1

    .line 32
    move v5, p2

    .line 33
    move v6, p3

    .line 34
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel$a;-><init>(Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;ZZZLkotlin/coroutines/Continuation;)V

    .line 35
    .line 36
    .line 37
    const/4 p0, 0x2

    .line 38
    const/4 p1, 0x0

    .line 39
    invoke-static {v0, v1, p1, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    iput-object p0, v3, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;->updateJob:LNj/r0;

    .line 44
    .line 45
    return-void
.end method

.method public final getUpdateResult()Landroidx/lifecycle/H;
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
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;->_updateResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method
