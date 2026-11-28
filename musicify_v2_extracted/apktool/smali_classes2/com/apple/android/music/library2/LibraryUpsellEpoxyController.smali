.class public final Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;
.super Lcom/airbnb/epoxy/r;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000-\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0008\n\u0002\u0008\u0004*\u0001\u0012\u0008\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\r\u001a\u00020\tH\u0014\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0010R\u001a\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010\u0011R\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;",
        "Lcom/airbnb/epoxy/r;",
        "Landroid/content/Context;",
        "context",
        "Lcom/apple/android/music/viewmodel/c;",
        "notifyActivityOfChanges",
        "Lkotlin/Function0;",
        "",
        "canLoadContent",
        "",
        "showNetworkErrorPage",
        "<init>",
        "(Landroid/content/Context;Lcom/apple/android/music/viewmodel/c;Loi/a;Loi/a;)V",
        "buildModels",
        "()V",
        "Landroid/content/Context;",
        "Lcom/apple/android/music/viewmodel/c;",
        "Loi/a;",
        "com/apple/android/music/library2/LibraryUpsellEpoxyController$a",
        "upsellItem",
        "Lcom/apple/android/music/library2/LibraryUpsellEpoxyController$a;",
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
.field private final canLoadContent:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final context:Landroid/content/Context;

.field private final notifyActivityOfChanges:Lcom/apple/android/music/viewmodel/c;

.field private final showNetworkErrorPage:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field private final upsellItem:Lcom/apple/android/music/library2/LibraryUpsellEpoxyController$a;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/viewmodel/c;Loi/a;Loi/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/apple/android/music/viewmodel/c;",
            "Loi/a<",
            "Ljava/lang/Boolean;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "notifyActivityOfChanges"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "canLoadContent"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/airbnb/epoxy/r;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;->context:Landroid/content/Context;

    .line 20
    .line 21
    iput-object p2, p0, Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;->notifyActivityOfChanges:Lcom/apple/android/music/viewmodel/c;

    .line 22
    .line 23
    iput-object p3, p0, Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;->canLoadContent:Loi/a;

    .line 24
    .line 25
    iput-object p4, p0, Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;->showNetworkErrorPage:Loi/a;

    .line 26
    .line 27
    new-instance p1, Lcom/apple/android/music/library2/LibraryUpsellEpoxyController$a;

    .line 28
    .line 29
    invoke-direct {p1, p0}, Lcom/apple/android/music/library2/LibraryUpsellEpoxyController$a;-><init>(Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;)V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;->upsellItem:Lcom/apple/android/music/library2/LibraryUpsellEpoxyController$a;

    .line 33
    .line 34
    return-void
.end method

.method public static synthetic a(III)I
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;->buildModels$lambda$1$lambda$0(III)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$getContext$p(Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;->context:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(III)I
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;->buildModels$lambda$6$lambda$2(III)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final buildModels$lambda$1$lambda$0(III)I
    .locals 0

    .line 1
    return p0
.end method

.method private static final buildModels$lambda$6$lambda$2(III)I
    .locals 0

    .line 1
    return p0
.end method

.method private static final buildModels$lambda$6$lambda$5(Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;Lcom/apple/android/music/p0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 1

    .line 1
    iget-object p1, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    instance-of p2, p1, Lq8/j8;

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    check-cast p1, Lq8/j8;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    if-eqz p1, :cond_2

    .line 12
    .line 13
    iget-object p1, p1, Lq8/j8;->X:Lq8/V0;

    .line 14
    .line 15
    iget-object p2, p1, Lq8/V0;->X:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 16
    .line 17
    invoke-static {}, Lcom/apple/android/music/utils/i;->s()Lcom/apple/android/music/utils/x;

    .line 18
    .line 19
    .line 20
    move-result-object p3

    .line 21
    sget-object v0, Lcom/apple/android/music/utils/x;->NOT_CIP_ELIGIBLE:Lcom/apple/android/music/utils/x;

    .line 22
    .line 23
    if-ne p3, v0, :cond_1

    .line 24
    .line 25
    const/4 p3, 0x1

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/4 p3, 0x0

    .line 28
    :goto_1
    invoke-virtual {p2, p3}, Landroid/view/View;->setEnabled(Z)V

    .line 29
    .line 30
    .line 31
    new-instance p2, Lcom/apple/android/music/library2/T;

    .line 32
    .line 33
    invoke-direct {p2, p0}, Lcom/apple/android/music/library2/T;-><init>(Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;)V

    .line 34
    .line 35
    .line 36
    iget-object p0, p1, Lq8/V0;->X:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 37
    .line 38
    invoke-virtual {p0, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 39
    .line 40
    .line 41
    :cond_2
    return-void
.end method

.method private static final buildModels$lambda$6$lambda$5$lambda$4$lambda$3(Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;Landroid/view/View;)V
    .locals 3

    .line 1
    sget-object p1, LQb/a;->a:LQb/a;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, LQb/a;->k()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    const/4 v0, 0x0

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    new-instance p0, Lcom/apple/android/music/utils/StoreListener$c;

    .line 14
    .line 15
    invoke-direct {p0, v0}, Lcom/apple/android/music/utils/StoreListener$c;-><init>(Landroid/os/Bundle;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p0}, Lcom/apple/android/music/utils/StoreListener;->c(Lcom/apple/android/music/utils/StoreListener$c;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;->canLoadContent:Loi/a;

    .line 23
    .line 24
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Ljava/lang/Boolean;

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_4

    .line 35
    .line 36
    new-instance p1, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;

    .line 37
    .line 38
    iget-object v1, p0, Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;->context:Landroid/content/Context;

    .line 39
    .line 40
    instance-of v2, v1, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 41
    .line 42
    if-eqz v2, :cond_1

    .line 43
    .line 44
    move-object v0, v1

    .line 45
    check-cast v0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 46
    .line 47
    :cond_1
    if-eqz v0, :cond_2

    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/apple/android/music/common/activity/BaseActivity;->x0()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    if-nez v0, :cond_3

    .line 54
    .line 55
    :cond_2
    const-string v0, "library"

    .line 56
    .line 57
    :cond_3
    const-string v1, "LibraryCTA"

    .line 58
    .line 59
    const-string v2, "subscriptionoffers"

    .line 60
    .line 61
    invoke-direct {p1, v2, v0, v1}, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;->notifyActivityOfChanges:Lcom/apple/android/music/viewmodel/c;

    .line 65
    .line 66
    const/16 v0, 0xf

    .line 67
    .line 68
    invoke-interface {p0, v0, p1}, Lcom/apple/android/music/viewmodel/c;->notifyEvent(ILjava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :cond_4
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;->showNetworkErrorPage:Loi/a;

    .line 73
    .line 74
    if-eqz p0, :cond_5

    .line 75
    .line 76
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    :cond_5
    return-void
.end method

.method public static synthetic c(Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;Lcom/apple/android/music/p0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;->buildModels$lambda$6$lambda$5(Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;Lcom/apple/android/music/p0;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;->buildModels$lambda$6$lambda$5$lambda$4$lambda$3(Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public buildModels()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;->context:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const v1, 0x7f050015

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    new-instance v0, Lcom/apple/android/music/x0;

    .line 17
    .line 18
    invoke-direct {v0}, Lcom/apple/android/music/x0;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v1, "header"

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;->context:Landroid/content/Context;

    .line 27
    .line 28
    const v2, 0x7f14092e

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 36
    .line 37
    .line 38
    iput-object v1, v0, Lcom/apple/android/music/x0;->y:Ljava/lang/String;

    .line 39
    .line 40
    new-instance v1, LA/c;

    .line 41
    .line 42
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object v1, v0, Lcom/airbnb/epoxy/w;->h:Lcom/airbnb/epoxy/w$b;

    .line 46
    .line 47
    invoke-interface {p0, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 48
    .line 49
    .line 50
    :cond_0
    new-instance v0, Lcom/apple/android/music/p0;

    .line 51
    .line 52
    invoke-direct {v0}, Lcom/apple/android/music/p0;-><init>()V

    .line 53
    .line 54
    .line 55
    const-string v1, "library_upsell"

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 58
    .line 59
    .line 60
    iget-object v1, p0, Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;->upsellItem:Lcom/apple/android/music/library2/LibraryUpsellEpoxyController$a;

    .line 61
    .line 62
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 63
    .line 64
    .line 65
    iput-object v1, v0, Lcom/apple/android/music/p0;->l:Lcom/apple/android/music/model/CollectionItemView;

    .line 66
    .line 67
    new-instance v1, LA/e;

    .line 68
    .line 69
    const/4 v2, 0x6

    .line 70
    invoke-direct {v1, v2}, LA/e;-><init>(I)V

    .line 71
    .line 72
    .line 73
    iput-object v1, v0, Lcom/airbnb/epoxy/w;->h:Lcom/airbnb/epoxy/w$b;

    .line 74
    .line 75
    new-instance v1, LFd/b;

    .line 76
    .line 77
    const/4 v2, 0x6

    .line 78
    invoke-direct {v1, p0, v2}, LFd/b;-><init>(Ljava/lang/Object;I)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 82
    .line 83
    .line 84
    iput-object v1, v0, Lcom/apple/android/music/p0;->k:LFd/b;

    .line 85
    .line 86
    invoke-interface {p0, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 87
    .line 88
    .line 89
    return-void
.end method
