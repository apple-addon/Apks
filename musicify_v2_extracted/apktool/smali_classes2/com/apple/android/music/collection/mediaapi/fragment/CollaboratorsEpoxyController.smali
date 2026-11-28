.class public final Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;
.super Lcom/airbnb/epoxy/Typed2EpoxyController;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/Typed2EpoxyController<",
        "Ljava/lang/String;",
        "Ljava/util/List<",
        "+",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00009\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0008\n\u0002\u0008\u0006*\u0001\u001b\u0008\u0007\u0018\u0000 \u001e2\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00040\u00030\u0001:\u0001\u001fB\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ!\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J)\u0010\u0017\u001a\u00020\u000c2\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u0014\u00a2\u0006\u0004\u0008\u0017\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0019R\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001d\u00a8\u0006 "
    }
    d2 = {
        "Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;",
        "Lcom/airbnb/epoxy/Typed2EpoxyController;",
        "",
        "",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Landroid/content/Context;",
        "context",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;",
        "viewModel",
        "<init>",
        "(Landroid/content/Context;Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;)V",
        "pageTitle",
        "",
        "buildTitleModel",
        "(Ljava/lang/String;)V",
        "socialProfile",
        "getButtonText",
        "(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;",
        "",
        "enableFollowButton",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z",
        "headerTitle",
        "data",
        "buildModels",
        "(Ljava/lang/String;Ljava/util/List;)V",
        "Landroid/content/Context;",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;",
        "com/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController$b",
        "baseViewController",
        "Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController$b;",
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

.field public static final Companion:Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController$a;

.field private static final TAG:Ljava/lang/String; = "CollaboratorsEpoxyController"


# instance fields
.field private final baseViewController:Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController$b;

.field private final context:Landroid/content/Context;

.field private final viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->Companion:Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;)V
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
    invoke-direct {p0}, Lcom/airbnb/epoxy/Typed2EpoxyController;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->context:Landroid/content/Context;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 17
    .line 18
    new-instance p2, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController$b;

    .line 19
    .line 20
    invoke-direct {p2, p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController$b;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;Landroid/content/Context;)V

    .line 21
    .line 22
    .line 23
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->baseViewController:Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController$b;

    .line 24
    .line 25
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;Lcom/apple/android/music/v0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->buildModels$lambda$6$lambda$5$lambda$4(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;Lcom/apple/android/music/v0;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getViewModel$p(Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;)Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lq8/M8;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->buildModels$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lq8/M8;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final buildModels$lambda$10$lambda$9(Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;Lcom/apple/android/music/I;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    iget-object p1, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    instance-of p2, p1, Lq8/X0;

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    check-cast p1, Lq8/X0;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    if-eqz p1, :cond_1

    .line 12
    .line 13
    new-instance p2, Lcom/apple/android/music/collection/mediaapi/fragment/u;

    .line 14
    .line 15
    const/4 p3, 0x0

    .line 16
    invoke-direct {p2, p0, p3}, Lcom/apple/android/music/collection/mediaapi/fragment/u;-><init>(Ljava/lang/Object;I)V

    .line 17
    .line 18
    .line 19
    iget-object p0, p1, Lq8/X0;->X:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 20
    .line 21
    invoke-virtual {p0, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    return-void
.end method

.method private static final buildModels$lambda$10$lambda$9$lambda$8$lambda$7(Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getCollaboratorItem()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 13
    .line 14
    const/4 p1, 0x5

    .line 15
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->postCollabEvent(I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method private static final buildModels$lambda$14$lambda$13(Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;Lcom/apple/android/music/I;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    iget-object p1, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    instance-of p2, p1, Lq8/X0;

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    check-cast p1, Lq8/X0;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    if-eqz p1, :cond_1

    .line 12
    .line 13
    new-instance p2, LD9/h;

    .line 14
    .line 15
    const/4 p3, 0x1

    .line 16
    invoke-direct {p2, p0, p3}, LD9/h;-><init>(Ljava/lang/Object;I)V

    .line 17
    .line 18
    .line 19
    iget-object p0, p1, Lq8/X0;->X:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 20
    .line 21
    invoke-virtual {p0, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    return-void
.end method

.method private static final buildModels$lambda$14$lambda$13$lambda$12$lambda$11(Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 2
    .line 3
    const/4 p1, 0x4

    .line 4
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->postCollabEvent(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private static final buildModels$lambda$6$lambda$5$lambda$4(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;Lcom/apple/android/music/v0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 2

    .line 1
    iget-object p2, p3, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    iget-object p2, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/v;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/v;-><init>(Ljava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 12
    .line 13
    .line 14
    iget-object p2, p3, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 15
    .line 16
    iget-object p2, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 17
    .line 18
    new-instance v0, LX8/S;

    .line 19
    .line 20
    invoke-direct {v0, p0, p1, p4}, LX8/S;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 24
    .line 25
    .line 26
    iget-object p2, p3, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 27
    .line 28
    instance-of p3, p2, Lq8/M8;

    .line 29
    .line 30
    if-eqz p3, :cond_0

    .line 31
    .line 32
    check-cast p2, Lq8/M8;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 p2, 0x0

    .line 36
    :goto_0
    if-eqz p2, :cond_1

    .line 37
    .line 38
    new-instance p3, Lcom/apple/android/music/collection/mediaapi/fragment/w;

    .line 39
    .line 40
    invoke-direct {p3, p1, p0, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/w;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lq8/M8;)V

    .line 41
    .line 42
    .line 43
    iget-object p0, p2, Lq8/M8;->Z:Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 44
    .line 45
    invoke-virtual {p0, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 46
    .line 47
    .line 48
    :cond_1
    return-void
.end method

.method private static final buildModels$lambda$6$lambda$5$lambda$4$lambda$0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V
    .locals 8

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isLightSocialProfile()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const-string v0, "intent_destination_id"

    .line 14
    .line 15
    const v1, 0x7f0a0096

    .line 16
    .line 17
    .line 18
    invoke-static {v1, v0}, LF9/f;->b(ILjava/lang/String;)Landroid/os/Bundle;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    const-string v0, "key_profile_id"

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v4, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    check-cast p0, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/SocialProfile;->getTitle()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    const-string v0, "titleOfPage"

    .line 38
    .line 39
    invoke-virtual {v4, v0, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    sget-object p0, LM9/p;->a:LM9/p;

    .line 43
    .line 44
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    const/4 p0, 0x0

    .line 51
    invoke-static {p1, p0}, LM9/p;->f(Landroid/view/View;Z)LO4/w;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    if-eqz v2, :cond_0

    .line 56
    .line 57
    const/4 v5, 0x0

    .line 58
    const/4 v6, 0x0

    .line 59
    const v3, 0x7f0a0096

    .line 60
    .line 61
    .line 62
    const/16 v7, 0xc

    .line 63
    .line 64
    invoke-static/range {v2 .. v7}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 65
    .line 66
    .line 67
    :cond_0
    return-void
.end method

.method private static final buildModels$lambda$6$lambda$5$lambda$4$lambda$1(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;ILandroid/view/View;)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isLightSocialProfile()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    iget-object v0, p1, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->isCollaboratorDetailPage()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    iget-object p1, p1, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->baseViewController:Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController$b;

    .line 23
    .line 24
    invoke-static {p3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    invoke-virtual {p1, p0, p3, p2, v0}, Lcom/apple/android/music/common/t0;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 29
    .line 30
    .line 31
    :cond_0
    return v1
.end method

.method private static final buildModels$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lq8/M8;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->actOnProfileButtonClick(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p2, Lq8/M8;->Z:Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    invoke-virtual {p0, p1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private final buildTitleModel(Ljava/lang/String;)V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/f1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/f1;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    new-array v1, v1, [Ljava/lang/CharSequence;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    aput-object p1, v1, v2

    .line 11
    .line 12
    const-string v2, "pageTitle:"

    .line 13
    .line 14
    invoke-virtual {v0, v2, v1}, Lcom/airbnb/epoxy/w;->q(Ljava/lang/CharSequence;[Ljava/lang/CharSequence;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 18
    .line 19
    .line 20
    iput-object p1, v0, Lcom/apple/android/music/f1;->k:Ljava/lang/String;

    .line 21
    .line 22
    invoke-interface {p0, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public static synthetic c(Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;Lcom/apple/android/music/I;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->buildModels$lambda$14$lambda$13(Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;Lcom/apple/android/music/I;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;ILandroid/view/View;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->buildModels$lambda$6$lambda$5$lambda$4$lambda$1(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;ILandroid/view/View;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic e(Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->buildModels$lambda$14$lambda$13$lambda$12$lambda$11(Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final enableFollowButton(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->isSelfProfile(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-nez p0, :cond_1

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isLightSocialProfile()Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-nez p0, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getFollowState()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    sget-object p1, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_NOT_FOLLOWING:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/apple/android/music/model/SocialProfileStatus;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    if-nez p0, :cond_0

    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getFollowState()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    sget-object p1, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_FOLLOW_REQUESTED:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 46
    .line 47
    invoke-virtual {p1}, Lcom/apple/android/music/model/SocialProfileStatus;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    if-nez p0, :cond_0

    .line 56
    .line 57
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getFollowState()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    sget-object p1, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_FOLLOWING:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/apple/android/music/model/SocialProfileStatus;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    if-eqz p0, :cond_1

    .line 72
    .line 73
    :cond_0
    const/4 p0, 0x1

    .line 74
    return p0

    .line 75
    :cond_1
    const/4 p0, 0x0

    .line 76
    return p0
.end method

.method public static synthetic f(Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;Lcom/apple/android/music/I;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->buildModels$lambda$10$lambda$9(Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;Lcom/apple/android/music/I;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->buildModels$lambda$6$lambda$5$lambda$4$lambda$0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final getButtonText(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 2
    .line 3
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->isSelfProfile(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    const/4 v0, 0x0

    .line 12
    if-nez p0, :cond_3

    .line 13
    .line 14
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getFollowState()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move-object p0, v0

    .line 26
    :goto_0
    sget-object p2, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_FOLLOW_REQUESTED:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 27
    .line 28
    invoke-virtual {p2}, Lcom/apple/android/music/model/SocialProfileStatus;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    if-eqz p2, :cond_1

    .line 37
    .line 38
    const p0, 0x7f140aad

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0

    .line 46
    :cond_1
    sget-object p2, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_NOT_FOLLOWING:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 47
    .line 48
    invoke-virtual {p2}, Lcom/apple/android/music/model/SocialProfileStatus;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result p2

    .line 56
    if-eqz p2, :cond_2

    .line 57
    .line 58
    const p0, 0x7f140ab0

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    return-object p0

    .line 66
    :cond_2
    sget-object p2, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_FOLLOWING:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 67
    .line 68
    invoke-virtual {p2}, Lcom/apple/android/music/model/SocialProfileStatus;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result p0

    .line 76
    if-eqz p0, :cond_3

    .line 77
    .line 78
    const p0, 0x7f140aae

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    return-object p0

    .line 86
    :cond_3
    return-object v0
.end method

.method public static synthetic h(Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->buildModels$lambda$10$lambda$9$lambda$8$lambda$7(Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic buildModels(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    check-cast p2, Ljava/util/List;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->buildModels(Ljava/lang/String;Ljava/util/List;)V

    return-void
.end method

.method public buildModels(Ljava/lang/String;Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;)V"
        }
    .end annotation

    if-eqz p1, :cond_0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->buildTitleModel(Ljava/lang/String;)V

    :cond_0
    if-eqz p2, :cond_6

    .line 3
    check-cast p2, Ljava/lang/Iterable;

    .line 4
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_6

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    new-instance v0, Lcom/apple/android/music/v0;

    invoke-direct {v0}, Lcom/apple/android/music/v0;-><init>()V

    .line 6
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 8
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    move-result-object v1

    .line 9
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 10
    iput-object v1, v0, Lcom/apple/android/music/v0;->l:Ljava/lang/String;

    .line 11
    move-object v1, p2

    check-cast v1, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/SocialProfile;->getSubtitle()Ljava/lang/String;

    move-result-object v1

    .line 12
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 13
    iput-object v1, v0, Lcom/apple/android/music/v0;->x:Ljava/lang/String;

    .line 14
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 15
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 16
    iput-object v1, v0, Lcom/apple/android/music/v0;->H:Ljava/lang/Boolean;

    .line 17
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtwork()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    move-result-object v1

    goto :goto_1

    :cond_1
    move-object v1, v2

    :goto_1
    if-eqz v1, :cond_2

    .line 18
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    move-result-object v1

    .line 19
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 20
    iput-object v1, v0, Lcom/apple/android/music/v0;->y:Ljava/lang/String;

    .line 21
    :cond_2
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v1

    if-eqz v1, :cond_3

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getFollowState()Ljava/lang/String;

    move-result-object v2

    .line 22
    :cond_3
    sget-object v1, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_FOLLOW_REQUESTED:Lcom/apple/android/music/model/SocialProfileStatus;

    invoke-virtual {v1}, Lcom/apple/android/music/model/SocialProfileStatus;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    sget-object v1, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_FOLLOWING:Lcom/apple/android/music/model/SocialProfileStatus;

    invoke-virtual {v1}, Lcom/apple/android/music/model/SocialProfileStatus;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    goto :goto_2

    :cond_4
    const/4 v1, 0x0

    goto :goto_3

    :cond_5
    :goto_2
    const/4 v1, 0x1

    :goto_3
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    .line 23
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 24
    iput-object v1, v0, Lcom/apple/android/music/v0;->U:Ljava/lang/Boolean;

    .line 25
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->context:Landroid/content/Context;

    invoke-direct {p0, v1, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->getButtonText(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    move-result-object v1

    .line 26
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 27
    iput-object v1, v0, Lcom/apple/android/music/v0;->T:Ljava/lang/String;

    .line 28
    invoke-direct {p0, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->enableFollowButton(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    .line 29
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 30
    iput-object v1, v0, Lcom/apple/android/music/v0;->L:Ljava/lang/Boolean;

    .line 31
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/x;

    invoke-direct {v1, p2, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/x;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;)V

    .line 32
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 33
    iput-object v1, v0, Lcom/apple/android/music/v0;->k:Lcom/airbnb/epoxy/b0;

    .line 34
    invoke-interface {p0, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    goto/16 :goto_0

    .line 35
    :cond_6
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->isCollaboratorDetailPage()Z

    move-result p1

    if-eqz p1, :cond_8

    .line 36
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->isHost()Z

    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->isSelfProfile()Z

    .line 37
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->isHost()Z

    move-result p1

    const-string p2, "ResetCollabButton"

    const v0, 0x7f07050c

    if-eqz p1, :cond_7

    .line 38
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->isSelfProfile()Z

    move-result p1

    if-nez p1, :cond_8

    .line 39
    new-instance p1, Lcom/apple/android/music/I;

    invoke-direct {p1}, Lcom/apple/android/music/I;-><init>()V

    .line 40
    invoke-virtual {p1, p2}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 41
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->context:Landroid/content/Context;

    const v1, 0x7f140874

    invoke-virtual {p2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p2

    .line 42
    invoke-virtual {p1}, Lcom/airbnb/epoxy/w;->t()V

    .line 43
    iput-object p2, p1, Lcom/apple/android/music/I;->l:Ljava/lang/String;

    .line 44
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->context:Landroid/content/Context;

    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getDimension(I)F

    move-result p2

    float-to-int p2, p2

    .line 45
    invoke-virtual {p1}, Lcom/airbnb/epoxy/w;->t()V

    .line 46
    iput p2, p1, Lcom/apple/android/music/I;->x:I

    .line 47
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->context:Landroid/content/Context;

    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getDimension(I)F

    move-result p2

    float-to-int p2, p2

    .line 48
    invoke-virtual {p1}, Lcom/airbnb/epoxy/w;->t()V

    .line 49
    iput p2, p1, Lcom/apple/android/music/I;->y:I

    .line 50
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->context:Landroid/content/Context;

    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const v0, 0x7f0701cf

    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getDimension(I)F

    move-result p2

    float-to-int p2, p2

    .line 51
    invoke-virtual {p1}, Lcom/airbnb/epoxy/w;->t()V

    .line 52
    iput p2, p1, Lcom/apple/android/music/I;->H:I

    .line 53
    new-instance p2, LC2/b;

    const/4 v0, 0x5

    invoke-direct {p2, p0, v0}, LC2/b;-><init>(Ljava/lang/Object;I)V

    .line 54
    invoke-virtual {p1}, Lcom/airbnb/epoxy/w;->t()V

    .line 55
    iput-object p2, p1, Lcom/apple/android/music/I;->k:Lcom/airbnb/epoxy/b0;

    .line 56
    invoke-interface {p0, p1}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    return-void

    .line 57
    :cond_7
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->isSelfProfile()Z

    move-result p1

    if-eqz p1, :cond_8

    .line 58
    new-instance p1, Lcom/apple/android/music/I;

    invoke-direct {p1}, Lcom/apple/android/music/I;-><init>()V

    .line 59
    invoke-virtual {p1, p2}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 60
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->context:Landroid/content/Context;

    const v1, 0x7f140875

    invoke-virtual {p2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p2

    .line 61
    invoke-virtual {p1}, Lcom/airbnb/epoxy/w;->t()V

    .line 62
    iput-object p2, p1, Lcom/apple/android/music/I;->l:Ljava/lang/String;

    .line 63
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->context:Landroid/content/Context;

    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getDimension(I)F

    move-result p2

    float-to-int p2, p2

    .line 64
    invoke-virtual {p1}, Lcom/airbnb/epoxy/w;->t()V

    .line 65
    iput p2, p1, Lcom/apple/android/music/I;->x:I

    .line 66
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->context:Landroid/content/Context;

    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getDimension(I)F

    move-result p2

    float-to-int p2, p2

    .line 67
    invoke-virtual {p1}, Lcom/airbnb/epoxy/w;->t()V

    .line 68
    iput p2, p1, Lcom/apple/android/music/I;->y:I

    .line 69
    new-instance p2, LC2/c;

    const/4 v0, 0x7

    invoke-direct {p2, p0, v0}, LC2/c;-><init>(Ljava/lang/Object;I)V

    .line 70
    invoke-virtual {p1}, Lcom/airbnb/epoxy/w;->t()V

    .line 71
    iput-object p2, p1, Lcom/apple/android/music/I;->k:Lcom/airbnb/epoxy/b0;

    .line 72
    invoke-interface {p0, p1}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    :cond_8
    return-void
.end method
