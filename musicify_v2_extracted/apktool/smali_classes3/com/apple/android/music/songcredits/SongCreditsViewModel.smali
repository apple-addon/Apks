.class public final Lcom/apple/android/music/songcredits/SongCreditsViewModel;
.super Landroidx/lifecycle/b0;
.source "MusicApp"


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/songcredits/SongCreditsViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u0000 \'2\u00020\u0001:\u0001(B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\r\u0010\t\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\u0003J\u0017\u0010\u000c\u001a\u00020\u00062\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\u0008\u000e\u0010\rR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011R\'\u0010\u0019\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00140\u00130\u00128BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u0016\u001a\u0004\u0008\u001c\u0010\u001dR\u001b\u0010\"\u001a\u00020\u00048BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010\u0016\u001a\u0004\u0008 \u0010!R\u001d\u0010&\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00140\u00130#8F\u00a2\u0006\u0006\u001a\u0004\u0008$\u0010%\u00a8\u0006)"
    }
    d2 = {
        "Lcom/apple/android/music/songcredits/SongCreditsViewModel;",
        "Landroidx/lifecycle/b0;",
        "<init>",
        "()V",
        "Landroid/os/Bundle;",
        "arguments",
        "",
        "setArguments",
        "(Landroid/os/Bundle;)V",
        "loadSongCredits",
        "Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;",
        "epoxyController",
        "onSaveInstanceState",
        "(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;)V",
        "onRestoreInstanceState",
        "",
        "songId",
        "Ljava/lang/String;",
        "Landroidx/lifecycle/MutableLiveData;",
        "Lcom/apple/android/music/common/T0;",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "_songCreditsLiveData$delegate",
        "Lai/k;",
        "get_songCreditsLiveData",
        "()Landroidx/lifecycle/MutableLiveData;",
        "_songCreditsLiveData",
        "Lw9/a;",
        "mediaApi$delegate",
        "getMediaApi",
        "()Lw9/a;",
        "mediaApi",
        "epoxyBundle$delegate",
        "getEpoxyBundle",
        "()Landroid/os/Bundle;",
        "epoxyBundle",
        "Landroidx/lifecycle/H;",
        "getSongCreditsLiveData",
        "()Landroidx/lifecycle/H;",
        "songCreditsLiveData",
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

.field public static final Companion:Lcom/apple/android/music/songcredits/SongCreditsViewModel$a;

.field private static final TAG:Ljava/lang/String; = "SongCreditsViewModel"


# instance fields
.field private final _songCreditsLiveData$delegate:Lai/k;

.field private final epoxyBundle$delegate:Lai/k;

.field private final mediaApi$delegate:Lai/k;

.field private songId:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/songcredits/SongCreditsViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/songcredits/SongCreditsViewModel;->Companion:Lcom/apple/android/music/songcredits/SongCreditsViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/b0;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LSa/j;

    .line 5
    .line 6
    const/4 v1, 0x3

    .line 7
    invoke-direct {v0, v1}, LSa/j;-><init>(I)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lcom/apple/android/music/songcredits/SongCreditsViewModel;->_songCreditsLiveData$delegate:Lai/k;

    .line 15
    .line 16
    new-instance v0, LG5/h;

    .line 17
    .line 18
    const/4 v1, 0x6

    .line 19
    invoke-direct {v0, v1}, LG5/h;-><init>(I)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iput-object v0, p0, Lcom/apple/android/music/songcredits/SongCreditsViewModel;->mediaApi$delegate:Lai/k;

    .line 27
    .line 28
    new-instance v0, LM/b;

    .line 29
    .line 30
    const/4 v1, 0x4

    .line 31
    invoke-direct {v0, v1}, LM/b;-><init>(I)V

    .line 32
    .line 33
    .line 34
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p0, Lcom/apple/android/music/songcredits/SongCreditsViewModel;->epoxyBundle$delegate:Lai/k;

    .line 39
    .line 40
    return-void
.end method

.method private static final _songCreditsLiveData_delegate$lambda$0()Landroidx/lifecycle/MutableLiveData;
    .locals 1

    .line 1
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static synthetic a()Landroidx/lifecycle/MutableLiveData;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/songcredits/SongCreditsViewModel;->_songCreditsLiveData_delegate$lambda$0()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final synthetic access$getMediaApi(Lcom/apple/android/music/songcredits/SongCreditsViewModel;)Lw9/a;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/songcredits/SongCreditsViewModel;->getMediaApi()Lw9/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$get_songCreditsLiveData(Lcom/apple/android/music/songcredits/SongCreditsViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/songcredits/SongCreditsViewModel;->get_songCreditsLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b()Lw9/a;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/songcredits/SongCreditsViewModel;->mediaApi_delegate$lambda$1()Lw9/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic c()Landroid/os/Bundle;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/songcredits/SongCreditsViewModel;->epoxyBundle_delegate$lambda$2()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static final epoxyBundle_delegate$lambda$2()Landroid/os/Bundle;
    .locals 1

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private final getEpoxyBundle()Landroid/os/Bundle;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/songcredits/SongCreditsViewModel;->epoxyBundle$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/os/Bundle;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getMediaApi()Lw9/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/songcredits/SongCreditsViewModel;->mediaApi$delegate:Lai/k;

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

.method private final get_songCreditsLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/songcredits/SongCreditsViewModel;->_songCreditsLiveData$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/lifecycle/MutableLiveData;

    .line 8
    .line 9
    return-object p0
.end method

.method private static final mediaApi_delegate$lambda$1()Lw9/a;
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


# virtual methods
.method public final getSongCreditsLiveData()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/common/T0<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/songcredits/SongCreditsViewModel;->get_songCreditsLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final loadSongCredits()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/songcredits/SongCreditsViewModel;->songId:Ljava/lang/String;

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
    new-instance v2, Lcom/apple/android/music/songcredits/SongCreditsViewModel$b;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-direct {v2, p0, v0, v3}, Lcom/apple/android/music/songcredits/SongCreditsViewModel$b;-><init>(Lcom/apple/android/music/songcredits/SongCreditsViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    const/4 p0, 0x3

    .line 16
    invoke-static {v1, v3, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final onRestoreInstanceState(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/songcredits/SongCreditsViewModel;->getEpoxyBundle()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "saved_state_view_holders"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-direct {p0}, Lcom/apple/android/music/songcredits/SongCreditsViewModel;->getEpoxyBundle()Landroid/os/Bundle;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {p1, p0}, Lcom/airbnb/epoxy/r;->onRestoreInstanceState(Landroid/os/Bundle;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public final onSaveInstanceState(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/songcredits/SongCreditsViewModel;->getEpoxyBundle()Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p1, p0}, Lcom/airbnb/epoxy/r;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final setArguments(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const-string v0, "arguments"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "item_id"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lcom/apple/android/music/songcredits/SongCreditsViewModel;->songId:Ljava/lang/String;

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    const-string v0, "adamId"

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Lcom/apple/android/music/songcredits/SongCreditsViewModel;->songId:Ljava/lang/String;

    .line 28
    .line 29
    return-void
.end method
