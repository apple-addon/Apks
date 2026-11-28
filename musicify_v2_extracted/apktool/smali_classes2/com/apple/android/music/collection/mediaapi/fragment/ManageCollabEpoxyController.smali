.class public final Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;
.super Lcom/airbnb/epoxy/Typed2EpoxyController;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/Typed2EpoxyController<",
        "Lcom/apple/android/music/model/Playlist;",
        "Lr9/c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0008\u0005\u0008\u0007\u0018\u0000 42\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u00015B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u0003H\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0019\u0010\u0017\u001a\u00020\u00162\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u0013J!\u0010 \u001a\u00020\u001f2\u0006\u0010\u0010\u001a\u00020\u00022\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u0003H\u0014\u00a2\u0006\u0004\u0008 \u0010!J\u0015\u0010#\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u0016\u00a2\u0006\u0004\u0008#\u0010$J\u0015\u0010#\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u0014\u00a2\u0006\u0004\u0008#\u0010&R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\'\u001a\u0004\u0008(\u0010)R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010*\u001a\u0004\u0008+\u0010,R\u0017\u0010\t\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010-\u001a\u0004\u0008.\u0010/R \u00102\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\r01008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00082\u00103\u00a8\u00066"
    }
    d2 = {
        "Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;",
        "Lcom/airbnb/epoxy/Typed2EpoxyController;",
        "Lcom/apple/android/music/model/Playlist;",
        "Lr9/c;",
        "Landroid/content/Context;",
        "context",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;",
        "viewModel",
        "Landroidx/lifecycle/C;",
        "owner",
        "<init>",
        "(Landroid/content/Context;Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Landroidx/lifecycle/C;)V",
        "collabResponse",
        "",
        "getSubtext",
        "(Lr9/c;)Ljava/lang/String;",
        "playlistCollectionItemView",
        "",
        "showShareLink",
        "(Lcom/apple/android/music/model/Playlist;)Z",
        "",
        "collaborationInviteExpiry",
        "",
        "getDaysUntilExpiration",
        "(Ljava/lang/Long;)I",
        "Landroid/text/SpannableString;",
        "getExpiryString",
        "(Lcom/apple/android/music/model/Playlist;)Landroid/text/SpannableString;",
        "getExpiryStringWithResetLink",
        "playlist",
        "isInviteExpired",
        "",
        "buildModels",
        "(Lcom/apple/android/music/model/Playlist;Lr9/c;)V",
        "position",
        "putBackSwipedItem",
        "(I)V",
        "modelId",
        "(J)V",
        "Landroid/content/Context;",
        "getContext",
        "()Landroid/content/Context;",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;",
        "getViewModel",
        "()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;",
        "Landroidx/lifecycle/C;",
        "getOwner",
        "()Landroidx/lifecycle/C;",
        "Landroidx/lifecycle/MutableLiveData;",
        "",
        "headerLiveImageUrls",
        "Landroidx/lifecycle/MutableLiveData;",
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

.field public static final Companion:Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController$a;

.field private static final TAG:Ljava/lang/String; = "ManageCollabEpoxyController"


# instance fields
.field private final context:Landroid/content/Context;

.field private final headerLiveImageUrls:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "[",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final owner:Landroidx/lifecycle/C;

.field private final viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->Companion:Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Landroidx/lifecycle/C;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "viewModel"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "owner"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/airbnb/epoxy/Typed2EpoxyController;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->context:Landroid/content/Context;

    .line 20
    .line 21
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 22
    .line 23
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->owner:Landroidx/lifecycle/C;

    .line 24
    .line 25
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 26
    .line 27
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->headerLiveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 31
    .line 32
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Lcom/apple/android/music/n1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->buildModels$lambda$9$lambda$8(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Lcom/apple/android/music/n1;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->buildModels$lambda$9$lambda$8$lambda$7(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final buildModels$lambda$20$lambda$19$lambda$18$lambda$17(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/u0;Lcom/apple/android/music/v0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    iget-object p3, p4, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    instance-of p4, p3, Lq8/M8;

    .line 4
    .line 5
    if-eqz p4, :cond_0

    .line 6
    .line 7
    check-cast p3, Lq8/M8;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p3, 0x0

    .line 11
    :goto_0
    if-eqz p3, :cond_1

    .line 12
    .line 13
    new-instance p4, Lcom/apple/android/music/collection/mediaapi/fragment/L;

    .line 14
    .line 15
    invoke-direct {p4, p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/L;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/u0;)V

    .line 16
    .line 17
    .line 18
    iget-object p5, p3, Lq8/M8;->X:Landroid/widget/ImageButton;

    .line 19
    .line 20
    invoke-virtual {p5, p4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 21
    .line 22
    .line 23
    new-instance p4, Lcom/apple/android/music/collection/mediaapi/fragment/M;

    .line 24
    .line 25
    invoke-direct {p4, p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/M;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/u0;)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p3, Lq8/M8;->Y:Landroid/widget/ImageButton;

    .line 29
    .line 30
    invoke-virtual {p0, p4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method

.method private static final buildModels$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$12(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/u0;Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    iget-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->context:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-static {p3}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    if-nez p2, :cond_0

    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 17
    .line 18
    const/16 p1, 0xb

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->postCollabEvent(I)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 31
    .line 32
    invoke-virtual {p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getActOnRequestList()Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    new-instance p3, Lkotlin/Pair;

    .line 37
    .line 38
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 39
    .line 40
    invoke-direct {p3, p1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    invoke-interface {p2, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 47
    .line 48
    const/4 p2, 0x1

    .line 49
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->actOnCollabRequest(Ljava/lang/String;Z)V

    .line 50
    .line 51
    .line 52
    :cond_1
    return-void
.end method

.method private static final buildModels$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/u0;Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    iget-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->context:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-static {p3}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    if-nez p2, :cond_0

    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 17
    .line 18
    const/16 p1, 0xb

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->postCollabEvent(I)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 31
    .line 32
    invoke-virtual {p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getActOnRequestList()Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    new-instance p3, Lkotlin/Pair;

    .line 37
    .line 38
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 39
    .line 40
    invoke-direct {p3, p1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    invoke-interface {p2, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 47
    .line 48
    const/4 p2, 0x0

    .line 49
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->actOnCollabRequest(Ljava/lang/String;Z)V

    .line 50
    .line 51
    .line 52
    :cond_1
    return-void
.end method

.method private static final buildModels$lambda$25$lambda$24$lambda$23(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/v0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    iget-object p2, p3, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    iget-object p2, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 4
    .line 5
    new-instance p3, Lcom/apple/android/music/collection/mediaapi/fragment/N;

    .line 6
    .line 7
    invoke-direct {p3, p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/N;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private static final buildModels$lambda$25$lambda$24$lambda$23$lambda$22(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 2
    .line 3
    check-cast p1, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->onCollaboratorSelected(Lcom/apple/android/music/mediaapi/models/SocialProfile;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private static final buildModels$lambda$35$lambda$32(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Lcom/apple/android/music/k1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    if-eqz p2, :cond_0

    .line 3
    .line 4
    iget-object p2, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move-object p2, p1

    .line 8
    :goto_0
    instance-of p3, p2, Lq8/Pd;

    .line 9
    .line 10
    if-eqz p3, :cond_1

    .line 11
    .line 12
    move-object p1, p2

    .line 13
    check-cast p1, Lq8/Pd;

    .line 14
    .line 15
    :cond_1
    if-eqz p1, :cond_2

    .line 16
    .line 17
    new-instance p2, Lcom/apple/android/music/collection/mediaapi/fragment/S;

    .line 18
    .line 19
    invoke-direct {p2, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/S;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;)V

    .line 20
    .line 21
    .line 22
    iget-object p0, p1, Lq8/Pd;->Z:Landroidx/appcompat/widget/SwitchCompat;

    .line 23
    .line 24
    invoke-virtual {p0, p2}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 25
    .line 26
    .line 27
    :cond_2
    return-void
.end method

.method private static final buildModels$lambda$35$lambda$32$lambda$31$lambda$30(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Landroid/widget/CompoundButton;Z)V
    .locals 2

    .line 1
    const-string v0, "buttonView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->context:Landroid/content/Context;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    invoke-static {v1}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 22
    .line 23
    const/16 v0, 0xb

    .line 24
    .line 25
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->postCollabEvent(I)V

    .line 26
    .line 27
    .line 28
    xor-int/lit8 p0, p2, 0x1

    .line 29
    .line 30
    invoke-virtual {p1, p0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    const/4 v0, 0x0

    .line 35
    invoke-virtual {p1, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 36
    .line 37
    .line 38
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 39
    .line 40
    xor-int/lit8 p2, p2, 0x1

    .line 41
    .line 42
    invoke-virtual {p0, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->changeInvitationType(Z)LNj/r0;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    new-instance p2, LBa/a0;

    .line 47
    .line 48
    const/4 v0, 0x3

    .line 49
    invoke-direct {p2, p1, v0}, LBa/a0;-><init>(Ljava/lang/Object;I)V

    .line 50
    .line 51
    .line 52
    invoke-interface {p0, p2}, LNj/r0;->G(Loi/l;)LNj/a0;

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method private static final buildModels$lambda$35$lambda$32$lambda$31$lambda$30$lambda$29(Landroid/widget/CompoundButton;Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 2

    .line 1
    new-instance p1, Landroid/os/Handler;

    .line 2
    .line 3
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 8
    .line 9
    .line 10
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/K;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/K;-><init>(Landroid/view/View;I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    .line 21
    return-object p0
.end method

.method private static final buildModels$lambda$35$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28(Landroid/widget/CompoundButton;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method private static final buildModels$lambda$35$lambda$34(Lcom/apple/android/music/k1;Lcom/airbnb/epoxy/l$a;)V
    .locals 1

    .line 1
    const/4 p0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    iget-object p1, p1, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move-object p1, p0

    .line 8
    :goto_0
    instance-of v0, p1, Lq8/Pd;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    move-object p0, p1

    .line 13
    check-cast p0, Lq8/Pd;

    .line 14
    .line 15
    :cond_1
    if-eqz p0, :cond_2

    .line 16
    .line 17
    iget-object p0, p0, Lq8/Pd;->Z:Landroidx/appcompat/widget/SwitchCompat;

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    invoke-virtual {p0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 21
    .line 22
    .line 23
    :cond_2
    return-void
.end method

.method private static final buildModels$lambda$5$lambda$4(Lcom/apple/android/music/model/Playlist;Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Lcom/apple/android/music/A0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    iget-object p2, p3, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    instance-of p3, p2, Lq8/M9;

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    check-cast p2, Lq8/M9;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p2, 0x0

    .line 11
    :goto_0
    if-eqz p2, :cond_1

    .line 12
    .line 13
    iget-object p3, p2, Lq8/M9;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 14
    .line 15
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 16
    .line 17
    .line 18
    move-result-object p4

    .line 19
    invoke-virtual {p3, p4}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 20
    .line 21
    .line 22
    new-instance p3, Lcom/apple/android/music/collection/mediaapi/fragment/O;

    .line 23
    .line 24
    const/4 p4, 0x0

    .line 25
    invoke-direct {p3, p1, p4}, Lcom/apple/android/music/collection/mediaapi/fragment/O;-><init>(Ljava/lang/Object;I)V

    .line 26
    .line 27
    .line 28
    iget-object p4, p2, Lq8/M9;->Y:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 29
    .line 30
    invoke-virtual {p4, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 31
    .line 32
    .line 33
    new-instance p3, Lcom/apple/android/music/collection/mediaapi/fragment/P;

    .line 34
    .line 35
    const/4 p4, 0x0

    .line 36
    invoke-direct {p3, p1, p4}, Lcom/apple/android/music/collection/mediaapi/fragment/P;-><init>(Ljava/lang/Object;I)V

    .line 37
    .line 38
    .line 39
    iget-object p4, p2, Lq8/M9;->Z:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 40
    .line 41
    invoke-virtual {p4, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 42
    .line 43
    .line 44
    iget-object p3, p1, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->owner:Landroidx/lifecycle/C;

    .line 45
    .line 46
    invoke-virtual {p2, p3}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 47
    .line 48
    .line 49
    new-instance p2, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 50
    .line 51
    iget-object p1, p1, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->headerLiveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 52
    .line 53
    const/4 p3, 0x1

    .line 54
    invoke-direct {p2, p0, p1, p3}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;-><init>(Lcom/apple/android/music/model/CollectionItemView;Landroidx/lifecycle/MutableLiveData;Z)V

    .line 55
    .line 56
    .line 57
    sget-object p1, Lcom/apple/android/music/common/N;->INSTANCE:Lcom/apple/android/music/common/N;

    .line 58
    .line 59
    invoke-virtual {p1, p2}, Lcom/apple/android/music/common/N;->w(Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;)V

    .line 60
    .line 61
    .line 62
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getCollaborationInviteUrl()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method private static final buildModels$lambda$5$lambda$4$lambda$3$lambda$1(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->showQRCode()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private static final buildModels$lambda$5$lambda$4$lambda$3$lambda$2(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->showShareLink()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private static final buildModels$lambda$9$lambda$8(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Lcom/apple/android/music/n1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    iget-object p1, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 4
    .line 5
    new-instance p2, Lcom/apple/android/music/collection/mediaapi/fragment/Q;

    .line 6
    .line 7
    const/4 p3, 0x0

    .line 8
    invoke-direct {p2, p0, p3}, Lcom/apple/android/music/collection/mediaapi/fragment/Q;-><init>(Ljava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private static final buildModels$lambda$9$lambda$8$lambda$7(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->context:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 17
    .line 18
    const/16 p1, 0xb

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->postCollabEvent(I)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->isHost()Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 33
    .line 34
    const/4 p1, 0x6

    .line 35
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->postCollabEvent(I)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 40
    .line 41
    const/4 p1, 0x4

    .line 42
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->postCollabEvent(I)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public static synthetic c(Lcom/apple/android/music/model/Playlist;Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Lcom/apple/android/music/A0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->buildModels$lambda$5$lambda$4(Lcom/apple/android/music/model/Playlist;Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Lcom/apple/android/music/A0;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/u0;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->buildModels$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$12(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/u0;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->buildModels$lambda$5$lambda$4$lambda$3$lambda$2(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/v0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->buildModels$lambda$25$lambda$24$lambda$23(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/v0;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g(Landroid/widget/CompoundButton;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->buildModels$lambda$35$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28(Landroid/widget/CompoundButton;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final getDaysUntilExpiration(Ljava/lang/Long;)I
    .locals 4

    .line 1
    const/4 p0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 5
    .line 6
    .line 7
    move-result-wide v0

    .line 8
    const/16 p1, 0x3e8

    .line 9
    .line 10
    int-to-long v2, p1

    .line 11
    mul-long/2addr v0, v2

    .line 12
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 13
    .line 14
    .line 15
    move-result-wide v2

    .line 16
    cmp-long p1, v0, v2

    .line 17
    .line 18
    if-lez p1, :cond_0

    .line 19
    .line 20
    invoke-static {v0, v1}, Lcom/apple/android/music/utils/O0;->a(J)I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    :cond_0
    return p0
.end method

.method private final getExpiryString(Lcom/apple/android/music/model/Playlist;)Landroid/text/SpannableString;
    .locals 3

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->isInviteExpired(Lcom/apple/android/music/model/Playlist;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance p1, Landroid/text/SpannableString;

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->context:Landroid/content/Context;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const v0, 0x7f140331

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-direct {p1, p0}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 23
    .line 24
    .line 25
    return-object p1

    .line 26
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getCollaborationInviteExpiry()J

    .line 27
    .line 28
    .line 29
    move-result-wide v0

    .line 30
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->getDaysUntilExpiration(Ljava/lang/Long;)I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    new-instance v0, Landroid/text/SpannableString;

    .line 39
    .line 40
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->context:Landroid/content/Context;

    .line 41
    .line 42
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    const v2, 0x7f12000c

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0, v2, p1, v1}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-direct {v0, p0}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 62
    .line 63
    .line 64
    return-object v0
.end method

.method private final getExpiryStringWithResetLink(Lcom/apple/android/music/model/Playlist;)Landroid/text/SpannableString;
    .locals 5

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->getExpiryString(Lcom/apple/android/music/model/Playlist;)Landroid/text/SpannableString;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->context:Landroid/content/Context;

    .line 6
    .line 7
    const v2, 0x7f1408b8

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const-string v3, "getString(...)"

    .line 15
    .line 16
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->isInviteExpired(Lcom/apple/android/music/model/Playlist;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->context:Landroid/content/Context;

    .line 26
    .line 27
    const v4, 0x7f1408b9

    .line 28
    .line 29
    .line 30
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {p1, v4, v1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->context:Landroid/content/Context;

    .line 40
    .line 41
    const v4, 0x7f1408ba

    .line 42
    .line 43
    .line 44
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {p1, v4, v1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    :goto_0
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    new-instance v1, Landroid/text/SpannableString;

    .line 56
    .line 57
    new-instance v4, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string v0, " "

    .line 66
    .line 67
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-direct {v1, p1}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 78
    .line 79
    .line 80
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->context:Landroid/content/Context;

    .line 81
    .line 82
    invoke-virtual {p1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    const/4 v0, 0x6

    .line 90
    const/4 v3, 0x0

    .line 91
    invoke-static {v1, p1, v3, v3, v0}, LGj/A;->O(Ljava/lang/CharSequence;Ljava/lang/String;IZI)I

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->context:Landroid/content/Context;

    .line 96
    .line 97
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    add-int/2addr v0, p1

    .line 106
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController$b;

    .line 107
    .line 108
    invoke-direct {v2, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController$b;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;)V

    .line 109
    .line 110
    .line 111
    const/16 p0, 0x21

    .line 112
    .line 113
    invoke-virtual {v1, v2, p1, v0, p0}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 114
    .line 115
    .line 116
    return-object v1
.end method

.method private final getSubtext(Lr9/c;)Ljava/lang/String;
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto/16 :goto_1

    .line 4
    .line 5
    :cond_0
    iget-object v0, p1, Lr9/c;->a:Ljava/util/ArrayList;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    move v0, v1

    .line 16
    :goto_0
    iget-object p1, p1, Lr9/c;->b:Ljava/util/ArrayList;

    .line 17
    .line 18
    if-eqz p1, :cond_2

    .line 19
    .line 20
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getPlaylistCollectionItemView()Lcom/apple/android/music/model/Playlist;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->containerCollaboratorStatus()I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    sget-object v2, LB6/a;->PendingApproval:LB6/a;

    .line 35
    .line 36
    invoke-virtual {v2}, LB6/a;->a()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-ne p1, v2, :cond_3

    .line 41
    .line 42
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->context:Landroid/content/Context;

    .line 43
    .line 44
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    const v1, 0x7f120034

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, v1, v0, p1}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    return-object p0

    .line 64
    :cond_3
    sget-object v2, LB6/a;->ActiveCollaborator:LB6/a;

    .line 65
    .line 66
    invoke-virtual {v2}, LB6/a;->a()I

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    const v3, 0x7f140b0c

    .line 71
    .line 72
    .line 73
    if-ne p1, v2, :cond_4

    .line 74
    .line 75
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->context:Landroid/content/Context;

    .line 76
    .line 77
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {p0, v3, p1}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    return-object p0

    .line 94
    :cond_4
    sget-object v2, LB6/a;->Host:LB6/a;

    .line 95
    .line 96
    invoke-virtual {v2}, LB6/a;->a()I

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    if-ne p1, v2, :cond_7

    .line 101
    .line 102
    if-eqz v0, :cond_7

    .line 103
    .line 104
    const/4 p1, 0x1

    .line 105
    if-eq v0, p1, :cond_6

    .line 106
    .line 107
    if-lez v1, :cond_5

    .line 108
    .line 109
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->context:Landroid/content/Context;

    .line 110
    .line 111
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    filled-new-array {p1, v0}, [Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    const v0, 0x7f140b0e

    .line 124
    .line 125
    .line 126
    invoke-virtual {p0, v0, p1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    return-object p0

    .line 131
    :cond_5
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->context:Landroid/content/Context;

    .line 132
    .line 133
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    invoke-virtual {p0, v3, p1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    return-object p0

    .line 146
    :cond_6
    if-lez v1, :cond_7

    .line 147
    .line 148
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->context:Landroid/content/Context;

    .line 149
    .line 150
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    const v0, 0x7f140b0d

    .line 159
    .line 160
    .line 161
    invoke-virtual {p0, v0, p1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    return-object p0

    .line 166
    :cond_7
    :goto_1
    const/4 p0, 0x0

    .line 167
    return-object p0
.end method

.method public static synthetic h(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->buildModels$lambda$35$lambda$32$lambda$31$lambda$30(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Landroid/widget/CompoundButton;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic i(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/u0;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->buildModels$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/u0;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final isInviteExpired(Lcom/apple/android/music/model/Playlist;)Z
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getCollaborationInviteExpiry()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->getDaysUntilExpiration(Ljava/lang/Long;)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-gtz p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method public static synthetic j(Landroid/widget/CompoundButton;Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->buildModels$lambda$35$lambda$32$lambda$31$lambda$30$lambda$29(Landroid/widget/CompoundButton;Ljava/lang/Throwable;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k(Lcom/apple/android/music/k1;Lcom/airbnb/epoxy/l$a;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->buildModels$lambda$35$lambda$34(Lcom/apple/android/music/k1;Lcom/airbnb/epoxy/l$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic l(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->buildModels$lambda$5$lambda$4$lambda$3$lambda$1(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic m(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Lcom/apple/android/music/k1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->buildModels$lambda$35$lambda$32(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Lcom/apple/android/music/k1;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic n(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/v0;Lcom/apple/android/music/v0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->buildModels$lambda$20$lambda$19$lambda$18$lambda$17(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/u0;Lcom/apple/android/music/v0;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic o(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->buildModels$lambda$25$lambda$24$lambda$23$lambda$22(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final showShareLink(Lcom/apple/android/music/model/Playlist;)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->isHost()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-nez p0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getCollaborationInviteType()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    sget-object p1, Lq9/m;->AnyoneWithLink:Lq9/m;

    .line 14
    .line 15
    invoke-virtual {p1}, Lq9/m;->a()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-ne p0, p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return p0

    .line 24
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 25
    return p0
.end method


# virtual methods
.method public buildModels(Lcom/apple/android/music/model/Playlist;Lr9/c;)V
    .locals 12

    const-string v0, "playlistCollectionItemView"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Lcom/apple/android/music/A0;

    invoke-direct {v0}, Lcom/apple/android/music/A0;-><init>()V

    .line 3
    const-string v1, "artwork"

    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    const/4 v1, 0x4

    .line 4
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    .line 5
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 6
    iput-object v1, v0, Lcom/apple/android/music/A0;->y:Ljava/lang/Integer;

    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/model/Playlist;->getCloudId()Ljava/lang/String;

    move-result-object v1

    .line 8
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 9
    iput-object v1, v0, Lcom/apple/android/music/A0;->H:Ljava/lang/String;

    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/model/Playlist;->getTitle()Ljava/lang/String;

    move-result-object v1

    .line 11
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 12
    iput-object v1, v0, Lcom/apple/android/music/A0;->x:Ljava/lang/String;

    .line 13
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->headerLiveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 14
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 15
    iput-object v1, v0, Lcom/apple/android/music/A0;->l:Landroidx/lifecycle/H;

    .line 16
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->isHost()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    .line 17
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->getExpiryStringWithResetLink(Lcom/apple/android/music/model/Playlist;)Landroid/text/SpannableString;

    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 19
    iput-object v1, v0, Lcom/apple/android/music/A0;->L:Landroid/text/SpannableString;

    goto :goto_0

    .line 20
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->showShareLink(Lcom/apple/android/music/model/Playlist;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 21
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->getExpiryString(Lcom/apple/android/music/model/Playlist;)Landroid/text/SpannableString;

    move-result-object v1

    .line 22
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 23
    iput-object v1, v0, Lcom/apple/android/music/A0;->L:Landroid/text/SpannableString;

    goto :goto_0

    .line 24
    :cond_1
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 25
    iput-object v2, v0, Lcom/apple/android/music/A0;->L:Landroid/text/SpannableString;

    .line 26
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getCollaborationInviteUrl()Ljava/lang/String;

    move-result-object v1

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v1, :cond_3

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_2

    goto :goto_1

    :cond_2
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->isInviteExpired(Lcom/apple/android/music/model/Playlist;)Z

    move-result v1

    if-nez v1, :cond_3

    move v1, v3

    goto :goto_2

    :cond_3
    :goto_1
    move v1, v4

    :goto_2
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    .line 27
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 28
    iput-object v1, v0, Lcom/apple/android/music/A0;->M:Ljava/lang/Boolean;

    .line 29
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->showShareLink(Lcom/apple/android/music/model/Playlist;)Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    .line 30
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 31
    iput-object v1, v0, Lcom/apple/android/music/A0;->Q:Ljava/lang/Boolean;

    .line 32
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getImageUrl()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_4

    .line 33
    iget-object v5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->headerLiveImageUrls:Landroidx/lifecycle/MutableLiveData;

    filled-new-array {v1}, [Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v5, v1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 34
    :cond_4
    new-instance v1, LJ4/M;

    const/4 v5, 0x1

    invoke-direct {v1, p1, v5, p0}, LJ4/M;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 35
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 36
    iput-object v1, v0, Lcom/apple/android/music/A0;->k:LJ4/M;

    .line 37
    invoke-interface {p0, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 38
    new-instance v0, Lcom/apple/android/music/V;

    invoke-direct {v0}, Lcom/apple/android/music/V;-><init>()V

    .line 39
    const-string v1, "header_divider"

    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 40
    invoke-interface {p0, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    if-eqz p2, :cond_5

    .line 41
    iget-object v0, p2, Lr9/c;->a:Ljava/util/ArrayList;

    goto :goto_3

    :cond_5
    move-object v0, v2

    .line 42
    :goto_3
    new-instance v1, Lcom/apple/android/music/n1;

    invoke-direct {v1}, Lcom/apple/android/music/n1;-><init>()V

    .line 43
    const-string v5, "collabHeader"

    invoke-virtual {v1, v5}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 44
    iget-object v5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->context:Landroid/content/Context;

    const v6, 0x7f140346

    invoke-virtual {v5, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v5

    .line 45
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 46
    iput-object v5, v1, Lcom/apple/android/music/n1;->l:Ljava/lang/String;

    .line 47
    iget-object v5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->isHost()Z

    move-result v5

    if-eqz v5, :cond_6

    .line 48
    iget-object v5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->context:Landroid/content/Context;

    const v6, 0x7f140347

    invoke-virtual {v5, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v5

    .line 49
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 50
    iput-object v5, v1, Lcom/apple/android/music/n1;->y:Ljava/lang/String;

    goto :goto_4

    .line 51
    :cond_6
    iget-object v5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->isSelfProfile()Z

    move-result v5

    if-eqz v5, :cond_7

    .line 52
    iget-object v5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->context:Landroid/content/Context;

    const v6, 0x7f140348

    invoke-virtual {v5, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v5

    .line 53
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 54
    iput-object v5, v1, Lcom/apple/android/music/n1;->y:Ljava/lang/String;

    .line 55
    :cond_7
    :goto_4
    invoke-direct {p0, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->getSubtext(Lr9/c;)Ljava/lang/String;

    move-result-object v5

    .line 56
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 57
    iput-object v5, v1, Lcom/apple/android/music/n1;->x:Ljava/lang/String;

    .line 58
    new-instance v5, LJ4/L0;

    invoke-direct {v5, p0}, LJ4/L0;-><init>(Ljava/lang/Object;)V

    .line 59
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 60
    iput-object v5, v1, Lcom/apple/android/music/n1;->k:LJ4/L0;

    .line 61
    invoke-interface {p0, v1}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 62
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->isHost()Z

    move-result v1

    if-eqz v1, :cond_c

    if-eqz p2, :cond_c

    .line 63
    iget-object v1, p2, Lr9/c;->b:Ljava/util/ArrayList;

    if-eqz v1, :cond_c

    .line 64
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_c

    .line 65
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v5

    .line 66
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    move v6, v4

    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_c

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    add-int/lit8 v8, v6, 0x1

    if-ltz v6, :cond_b

    check-cast v7, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 67
    new-instance v9, Lcom/apple/android/music/v0;

    invoke-direct {v9}, Lcom/apple/android/music/v0;-><init>()V

    .line 68
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v10

    .line 69
    invoke-virtual {v9, v10}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 70
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    move-result-object v10

    .line 71
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 72
    iput-object v10, v9, Lcom/apple/android/music/v0;->l:Ljava/lang/String;

    .line 73
    iget-object v10, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->context:Landroid/content/Context;

    const v11, 0x7f1407b8

    invoke-virtual {v10, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v10

    .line 74
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 75
    iput-object v10, v9, Lcom/apple/android/music/v0;->x:Ljava/lang/String;

    .line 76
    sget-object v10, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 77
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 78
    iput-object v10, v9, Lcom/apple/android/music/v0;->H:Ljava/lang/Boolean;

    add-int/lit8 v10, v5, -0x1

    if-eq v6, v10, :cond_8

    move v6, v3

    goto :goto_6

    :cond_8
    move v6, v4

    .line 79
    :goto_6
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v6

    .line 80
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 81
    iput-object v6, v9, Lcom/apple/android/music/v0;->M:Ljava/lang/Boolean;

    .line 82
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v6

    if-eqz v6, :cond_9

    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtwork()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    move-result-object v6

    if-eqz v6, :cond_9

    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    move-result-object v6

    goto :goto_7

    :cond_9
    move-object v6, v2

    :goto_7
    if-eqz v6, :cond_a

    .line 83
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    move-result-object v6

    .line 84
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 85
    iput-object v6, v9, Lcom/apple/android/music/v0;->y:Ljava/lang/String;

    .line 86
    :cond_a
    new-instance v6, Lcom/apple/android/music/collection/mediaapi/fragment/T;

    invoke-direct {v6, p0, v7, v9}, Lcom/apple/android/music/collection/mediaapi/fragment/T;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/v0;)V

    .line 87
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 88
    iput-object v6, v9, Lcom/apple/android/music/v0;->k:Lcom/airbnb/epoxy/b0;

    .line 89
    invoke-interface {p0, v9}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    move v6, v8

    goto :goto_5

    .line 90
    :cond_b
    invoke-static {}, Lbi/o;->z()V

    throw v2

    :cond_c
    if-eqz v0, :cond_d

    .line 91
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    goto :goto_8

    :cond_d
    move v1, v4

    :goto_8
    if-lez v1, :cond_e

    .line 92
    new-instance v5, Lcom/apple/android/music/V;

    invoke-direct {v5}, Lcom/apple/android/music/V;-><init>()V

    .line 93
    const-string v6, "pending_header_divider"

    invoke-virtual {v5, v6}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 94
    invoke-interface {p0, v5}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    :cond_e
    if-eqz v0, :cond_15

    .line 95
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move v5, v4

    :goto_9
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_15

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    add-int/lit8 v7, v5, 0x1

    if-ltz v5, :cond_14

    check-cast v6, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 96
    new-instance v8, Lcom/apple/android/music/v0;

    invoke-direct {v8}, Lcom/apple/android/music/v0;-><init>()V

    .line 97
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v9

    .line 98
    invoke-virtual {v8, v9}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 99
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 100
    iput v5, v8, Lcom/apple/android/music/v0;->V:I

    .line 101
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    move-result-object v9

    if-eqz v9, :cond_f

    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getRole()Ljava/lang/String;

    move-result-object v9

    goto :goto_a

    :cond_f
    move-object v9, v2

    :goto_a
    const-string v10, "Host"

    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_10

    .line 102
    iget-object v9, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->context:Landroid/content/Context;

    const v10, 0x7f1406af

    invoke-virtual {v9, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v9

    const-string v10, "getString(...)"

    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    move-result-object v10

    filled-new-array {v10}, [Ljava/lang/Object;

    move-result-object v10

    invoke-static {v10, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v10

    invoke-static {v9, v10}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    .line 103
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 104
    iput-object v9, v8, Lcom/apple/android/music/v0;->l:Ljava/lang/String;

    goto :goto_b

    .line 105
    :cond_10
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    move-result-object v9

    .line 106
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 107
    iput-object v9, v8, Lcom/apple/android/music/v0;->l:Ljava/lang/String;

    .line 108
    :goto_b
    move-object v9, v6

    check-cast v9, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/SocialProfile;->getSubtitle()Ljava/lang/String;

    move-result-object v9

    .line 109
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 110
    iput-object v9, v8, Lcom/apple/android/music/v0;->x:Ljava/lang/String;

    .line 111
    sget-object v9, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 112
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 113
    iput-object v9, v8, Lcom/apple/android/music/v0;->H:Ljava/lang/Boolean;

    .line 114
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v9

    .line 115
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 116
    iput-object v9, v8, Lcom/apple/android/music/v0;->Q:Ljava/lang/String;

    add-int/lit8 v9, v1, -0x1

    if-eq v5, v9, :cond_11

    move v5, v3

    goto :goto_c

    :cond_11
    move v5, v4

    .line 117
    :goto_c
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    .line 118
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 119
    iput-object v5, v8, Lcom/apple/android/music/v0;->M:Ljava/lang/Boolean;

    .line 120
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v5

    if-eqz v5, :cond_12

    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtwork()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    move-result-object v5

    if-eqz v5, :cond_12

    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    move-result-object v5

    goto :goto_d

    :cond_12
    move-object v5, v2

    :goto_d
    if-eqz v5, :cond_13

    .line 121
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    move-result-object v5

    .line 122
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 123
    iput-object v5, v8, Lcom/apple/android/music/v0;->y:Ljava/lang/String;

    .line 124
    :cond_13
    new-instance v5, LJ4/P;

    invoke-direct {v5, p0, v6}, LJ4/P;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 125
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 126
    iput-object v5, v8, Lcom/apple/android/music/v0;->k:Lcom/airbnb/epoxy/b0;

    .line 127
    invoke-interface {p0, v8}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    move v5, v7

    goto/16 :goto_9

    .line 128
    :cond_14
    invoke-static {}, Lbi/o;->z()V

    throw v2

    .line 129
    :cond_15
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->isHost()Z

    move-result v0

    if-eqz v0, :cond_1b

    .line 130
    new-instance v0, Lcom/apple/android/music/V;

    invoke-direct {v0}, Lcom/apple/android/music/V;-><init>()V

    .line 131
    const-string v1, "switch_divider"

    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 132
    invoke-interface {p0, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 133
    new-instance v0, Lcom/apple/android/music/B0;

    invoke-direct {v0}, Lcom/apple/android/music/B0;-><init>()V

    .line 134
    const-string v1, "sharing_options_divider"

    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 135
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->context:Landroid/content/Context;

    const v5, 0x7f1409d1

    invoke-virtual {v1, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    .line 136
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 137
    iput-object v1, v0, Lcom/apple/android/music/B0;->k:Ljava/lang/String;

    .line 138
    invoke-interface {p0, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 139
    new-instance v0, Lcom/apple/android/music/k1;

    invoke-direct {v0}, Lcom/apple/android/music/k1;-><init>()V

    .line 140
    const-string v1, "approve_collab_switch"

    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 141
    invoke-virtual {p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getCollaborationInviteType()I

    move-result v1

    sget-object v5, Lq9/m;->InviteOnly:Lq9/m;

    invoke-virtual {v5}, Lq9/m;->a()I

    move-result v5

    if-ne v1, v5, :cond_16

    move v4, v3

    .line 142
    :cond_16
    invoke-virtual {p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getCollaborationInviteType()I

    .line 143
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    .line 144
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 145
    iput-object p1, v0, Lcom/apple/android/music/k1;->H:Ljava/lang/Boolean;

    .line 146
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->context:Landroid/content/Context;

    const v1, 0x7f1401e4

    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    .line 147
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 148
    iput-object p1, v0, Lcom/apple/android/music/k1;->x:Ljava/lang/String;

    if-eqz v4, :cond_1a

    if-eqz p2, :cond_17

    .line 149
    iget-object v2, p2, Lr9/c;->b:Ljava/util/ArrayList;

    :cond_17
    if-eqz v2, :cond_19

    .line 150
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_18

    goto :goto_e

    .line 151
    :cond_18
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->context:Landroid/content/Context;

    const p2, 0x7f1406ae

    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    .line 152
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 153
    iput-object p1, v0, Lcom/apple/android/music/k1;->y:Ljava/lang/String;

    goto :goto_f

    .line 154
    :cond_19
    :goto_e
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->context:Landroid/content/Context;

    const p2, 0x7f1406ac

    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    .line 155
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 156
    iput-object p1, v0, Lcom/apple/android/music/k1;->y:Ljava/lang/String;

    goto :goto_f

    .line 157
    :cond_1a
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->context:Landroid/content/Context;

    const p2, 0x7f1406ad

    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    .line 158
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 159
    iput-object p1, v0, Lcom/apple/android/music/k1;->y:Ljava/lang/String;

    .line 160
    :goto_f
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 161
    iput-boolean v3, v0, Lcom/apple/android/music/k1;->L:Z

    .line 162
    new-instance p1, LI3/W;

    const/4 p2, 0x3

    invoke-direct {p1, p0, p2}, LI3/W;-><init>(Ljava/lang/Object;I)V

    .line 163
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 164
    iput-object p1, v0, Lcom/apple/android/music/k1;->k:Lcom/airbnb/epoxy/b0;

    .line 165
    new-instance p1, LC3/k;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 166
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 167
    iput-object p1, v0, Lcom/apple/android/music/k1;->l:LC3/k;

    .line 168
    invoke-interface {p0, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    :cond_1b
    return-void
.end method

.method public bridge synthetic buildModels(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/model/Playlist;

    check-cast p2, Lr9/c;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->buildModels(Lcom/apple/android/music/model/Playlist;Lr9/c;)V

    return-void
.end method

.method public final getContext()Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->context:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getOwner()Landroidx/lifecycle/C;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->owner:Landroidx/lifecycle/C;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 2
    .line 3
    return-object p0
.end method

.method public final putBackSwipedItem(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    move-result-object v0

    .line 2
    iget v0, v0, Lcom/airbnb/epoxy/s;->l:I

    .line 3
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->isBuildingModels()Z

    move-result v0

    if-nez v0, :cond_0

    .line 4
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->notifyModelChanged(I)V

    :cond_0
    return-void
.end method

.method public final putBackSwipedItem(J)V
    .locals 5

    .line 5
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    move-result-object v0

    .line 6
    iget v0, v0, Lcom/airbnb/epoxy/s;->l:I

    .line 7
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->isBuildingModels()Z

    move-result v0

    if-nez v0, :cond_2

    .line 8
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    move-result-object v0

    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    move-result-object v1

    .line 9
    iget-object v1, v1, Lcom/airbnb/epoxy/s;->j:Lcom/airbnb/epoxy/e;

    .line 10
    iget-object v1, v1, Lcom/airbnb/epoxy/e;->f:Ljava/util/List;

    .line 11
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/airbnb/epoxy/w;

    .line 12
    iget-wide v3, v2, Lcom/airbnb/epoxy/w;->a:J

    cmp-long v3, v3, p1

    if-nez v3, :cond_0

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    .line 13
    :goto_0
    const-string p1, "null cannot be cast to non-null type com.apple.android.music.ListItemCollabInviteeBindingModel_"

    invoke-static {v2, p1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Lcom/apple/android/music/v0;

    invoke-virtual {v0, v2}, Lcom/airbnb/epoxy/s;->I(Lcom/airbnb/epoxy/w;)I

    move-result p1

    .line 14
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->notifyModelChanged(I)V

    :cond_2
    return-void
.end method
