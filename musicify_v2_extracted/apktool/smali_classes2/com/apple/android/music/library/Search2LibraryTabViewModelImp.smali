.class public final Lcom/apple/android/music/library/Search2LibraryTabViewModelImp;
.super Lcom/apple/android/music/library/LibraryBaseViewModelIMPL;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/library/Search2LibraryTabViewModelImp$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0003J\u0019\u0010\u0008\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\t\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/android/music/library/Search2LibraryTabViewModelImp;",
        "Lcom/apple/android/music/library/LibraryBaseViewModelIMPL;",
        "<init>",
        "()V",
        "",
        "showSearchLibraryTabNoSignedUserError",
        "Lcom/apple/android/medialibrary/results/SVMediaError$a;",
        "errorCode",
        "showErrorView",
        "(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V",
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
.field public static final $stable:I = 0x0

.field public static final Companion:Lcom/apple/android/music/library/Search2LibraryTabViewModelImp$a;

.field private static final TAG:Ljava/lang/String; = "Search2LibraryTabViewModelImp"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/library/Search2LibraryTabViewModelImp$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/library/Search2LibraryTabViewModelImp;->Companion:Lcom/apple/android/music/library/Search2LibraryTabViewModelImp$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryBaseViewModelIMPL;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final showSearchLibraryTabNoSignedUserError()V
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/library/Search2LibraryTabViewModelImp;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "showSearchLibraryTabNoSignedUserError()"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->initErrorLayout()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getErrorTitleTextLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const v1, 0x7f1408f1

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getErrorDescriptionTextLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const v1, 0x7f1408f0

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {v0, p0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public showErrorView(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/library/Search2LibraryTabViewModelImp;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, " showErrorView showErrorView"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    sget-object v0, LQb/a;->a:LQb/a;

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    invoke-static {}, LQb/a;->j()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-super {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showErrorView(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_1
    :goto_0
    invoke-direct {p0}, Lcom/apple/android/music/library/Search2LibraryTabViewModelImp;->showSearchLibraryTabNoSignedUserError()V

    .line 39
    .line 40
    .line 41
    return-void
.end method
