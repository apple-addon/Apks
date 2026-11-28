.class public final Lcom/apple/android/music/library2/LibraryEditEpoxyController;
.super Lcom/airbnb/epoxy/TypedEpoxyController;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/library2/LibraryEditEpoxyController$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/TypedEpoxyController<",
        "Ljava/util/List<",
        "+",
        "Lcom/apple/android/music/library/model/LibrarySections;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0008\n\u0002\u0008\n\u0008\u0007\u0018\u0000 +2\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001:\u0001,B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\'\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u000e2\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0014\u00a2\u0006\u0004\u0008\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u001bR$\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001d\u0010\u001e\u001a\u0004\u0008\u001f\u0010 \"\u0004\u0008!\u0010\"R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008$\u0010%\u001a\u0004\u0008&\u0010\'\"\u0004\u0008(\u0010)R\u0016\u0010*\u001a\u00020#8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008*\u0010%\u00a8\u0006-"
    }
    d2 = {
        "Lcom/apple/android/music/library2/LibraryEditEpoxyController;",
        "Lcom/airbnb/epoxy/TypedEpoxyController;",
        "",
        "Lcom/apple/android/music/library/model/LibrarySections;",
        "Landroid/content/Context;",
        "ctx",
        "Lcom/apple/android/music/library2/LibraryViewModel;",
        "viewModel",
        "<init>",
        "(Landroid/content/Context;Lcom/apple/android/music/library2/LibraryViewModel;)V",
        "Lcom/apple/android/music/k0;",
        "model",
        "Landroid/view/View;",
        "clickedView",
        "",
        "onLinkClicked",
        "(Lcom/apple/android/music/k0;Landroid/view/View;)V",
        "Landroid/widget/CompoundButton;",
        "checkedView",
        "",
        "isChecked",
        "onLinkChecked",
        "(Lcom/apple/android/music/k0;Landroid/widget/CompoundButton;Z)V",
        "displayHeaders",
        "buildModels",
        "(Ljava/util/List;)V",
        "Landroid/content/Context;",
        "Lcom/apple/android/music/library2/LibraryViewModel;",
        "Landroidx/recyclerview/widget/p;",
        "itemTouchHelper",
        "Landroidx/recyclerview/widget/p;",
        "getItemTouchHelper",
        "()Landroidx/recyclerview/widget/p;",
        "setItemTouchHelper",
        "(Landroidx/recyclerview/widget/p;)V",
        "",
        "numModelsBeforeLibrarySections",
        "I",
        "getNumModelsBeforeLibrarySections",
        "()I",
        "setNumModelsBeforeLibrarySections",
        "(I)V",
        "numChecked",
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

.field public static final Companion:Lcom/apple/android/music/library2/LibraryEditEpoxyController$a;

.field private static final TAG:Ljava/lang/String; = "LibraryEditEpoxyController"


# instance fields
.field private final ctx:Landroid/content/Context;

.field private itemTouchHelper:Landroidx/recyclerview/widget/p;

.field private numChecked:I

.field private numModelsBeforeLibrarySections:I

.field private final viewModel:Lcom/apple/android/music/library2/LibraryViewModel;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/library2/LibraryEditEpoxyController$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/library2/LibraryEditEpoxyController;->Companion:Lcom/apple/android/music/library2/LibraryEditEpoxyController$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/library2/LibraryViewModel;)V
    .locals 1

    .line 1
    const-string v0, "ctx"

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
    invoke-direct {p0}, Lcom/airbnb/epoxy/TypedEpoxyController;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryEditEpoxyController;->ctx:Landroid/content/Context;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/android/music/library2/LibraryEditEpoxyController;->viewModel:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/library2/LibraryEditEpoxyController;Lcom/apple/android/music/k0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/library2/LibraryEditEpoxyController;->buildModels$lambda$7$lambda$6$lambda$5(Lcom/apple/android/music/library2/LibraryEditEpoxyController;Lcom/apple/android/music/k0;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/apple/android/music/library2/LibraryEditEpoxyController;Lcom/apple/android/music/k0;Lcom/airbnb/epoxy/l$a;Landroid/widget/CompoundButton;ZI)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/library2/LibraryEditEpoxyController;->buildModels$lambda$7$lambda$6$lambda$2(Lcom/apple/android/music/library2/LibraryEditEpoxyController;Lcom/apple/android/music/k0;Lcom/airbnb/epoxy/l$a;Landroid/widget/CompoundButton;ZI)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final buildModels$lambda$7$lambda$6$lambda$1(Lcom/apple/android/music/library2/LibraryEditEpoxyController;Lcom/apple/android/music/k0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0, p1, p3}, Lcom/apple/android/music/library2/LibraryEditEpoxyController;->onLinkClicked(Lcom/apple/android/music/k0;Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private static final buildModels$lambda$7$lambda$6$lambda$2(Lcom/apple/android/music/library2/LibraryEditEpoxyController;Lcom/apple/android/music/k0;Lcom/airbnb/epoxy/l$a;Landroid/widget/CompoundButton;ZI)V
    .locals 0

    .line 1
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0, p1, p3, p4}, Lcom/apple/android/music/library2/LibraryEditEpoxyController;->onLinkChecked(Lcom/apple/android/music/k0;Landroid/widget/CompoundButton;Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private static final buildModels$lambda$7$lambda$6$lambda$5(Lcom/apple/android/music/library2/LibraryEditEpoxyController;Lcom/apple/android/music/k0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    iget-object p2, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    instance-of p3, p2, Lq8/z7;

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    check-cast p2, Lq8/z7;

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
    new-instance p3, Lcom/apple/android/music/library2/c;

    .line 14
    .line 15
    invoke-direct {p3, p0, p1}, Lcom/apple/android/music/library2/c;-><init>(Lcom/apple/android/music/library2/LibraryEditEpoxyController;Lcom/apple/android/music/k0;)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p2, Lq8/z7;->Y:Landroid/widget/ImageView;

    .line 19
    .line 20
    invoke-virtual {p0, p3}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 21
    .line 22
    .line 23
    :cond_1
    return-void
.end method

.method private static final buildModels$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(Lcom/apple/android/music/library2/LibraryEditEpoxyController;Lcom/apple/android/music/k0;Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    invoke-virtual {p3}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    if-nez p2, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    iget-object p2, p2, Lcom/airbnb/epoxy/f;->f:Lcom/airbnb/epoxy/h;

    .line 12
    .line 13
    iget-object p2, p2, Lcom/airbnb/epoxy/h;->a:LF/u;

    .line 14
    .line 15
    iget-wide v0, p1, Lcom/airbnb/epoxy/w;->a:J

    .line 16
    .line 17
    invoke-virtual {p2, v0, v1}, LF/u;->b(J)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    check-cast p2, Lcom/airbnb/epoxy/J;

    .line 22
    .line 23
    if-eqz p2, :cond_0

    .line 24
    .line 25
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryEditEpoxyController;->itemTouchHelper:Landroidx/recyclerview/widget/p;

    .line 26
    .line 27
    if-eqz p0, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/p;->t(Landroidx/recyclerview/widget/RecyclerView$D;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-object p0, p1, Lcom/apple/android/music/k0;->l:Lcom/apple/android/music/library/model/LibrarySections;

    .line 34
    .line 35
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 39
    return p0
.end method

.method public static synthetic c(Lcom/apple/android/music/library2/LibraryEditEpoxyController;Lcom/apple/android/music/k0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/library2/LibraryEditEpoxyController;->buildModels$lambda$7$lambda$6$lambda$1(Lcom/apple/android/music/library2/LibraryEditEpoxyController;Lcom/apple/android/music/k0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Lcom/apple/android/music/library2/LibraryEditEpoxyController;Lcom/apple/android/music/k0;Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/library2/LibraryEditEpoxyController;->buildModels$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(Lcom/apple/android/music/library2/LibraryEditEpoxyController;Lcom/apple/android/music/k0;Landroid/view/View;Landroid/view/MotionEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final onLinkChecked(Lcom/apple/android/music/k0;Landroid/widget/CompoundButton;Z)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/library2/LibraryEditEpoxyController;->numChecked:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-gt v0, v1, :cond_4

    .line 5
    .line 6
    if-eqz p3, :cond_0

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_0
    invoke-virtual {p2, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    instance-of p1, p0, Landroid/view/ContextThemeWrapper;

    .line 17
    .line 18
    const/4 p3, 0x0

    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    check-cast p0, Landroid/view/ContextThemeWrapper;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    move-object p0, p3

    .line 25
    :goto_0
    if-eqz p0, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    if-nez p0, :cond_3

    .line 32
    .line 33
    :cond_2
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    :cond_3
    new-instance p1, Landroidx/appcompat/app/d$a;

    .line 38
    .line 39
    invoke-direct {p1, p0}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;)V

    .line 40
    .line 41
    .line 42
    const p0, 0x7f14061e

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, p0}, Landroidx/appcompat/app/d$a;->a(I)V

    .line 46
    .line 47
    .line 48
    const p0, 0x7f1407a7

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, p0, p3}, Landroidx/appcompat/app/d$a;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {p0}, Landroidx/appcompat/app/d$a;->d()Landroidx/appcompat/app/d;

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_4
    :goto_1
    iget-object p2, p1, Lcom/apple/android/music/k0;->l:Lcom/apple/android/music/library/model/LibrarySections;

    .line 60
    .line 61
    invoke-virtual {p2, p3}, Lcom/apple/android/music/library/model/LibrarySections;->setEnabled(Z)V

    .line 62
    .line 63
    .line 64
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryEditEpoxyController;->viewModel:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->refreshHeaders()V

    .line 67
    .line 68
    .line 69
    iget-object p0, p1, Lcom/apple/android/music/k0;->l:Lcom/apple/android/music/library/model/LibrarySections;

    .line 70
    .line 71
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 72
    .line 73
    if-ne p0, p1, :cond_5

    .line 74
    .line 75
    invoke-static {}, Lja/Y;->s()V

    .line 76
    .line 77
    .line 78
    :cond_5
    return-void
.end method

.method private final onLinkClicked(Lcom/apple/android/music/k0;Landroid/view/View;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/library2/LibraryEditEpoxyController;->numChecked:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-gt v0, v1, :cond_1

    .line 5
    .line 6
    iget-object v0, p1, Lcom/apple/android/music/k0;->l:Lcom/apple/android/music/library/model/LibrarySections;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/library/model/LibrarySections;->isEnabled()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance p0, Landroidx/appcompat/app/d$a;

    .line 16
    .line 17
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-direct {p0, p1}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;)V

    .line 22
    .line 23
    .line 24
    const p1, 0x7f14061e

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/d$a;->a(I)V

    .line 28
    .line 29
    .line 30
    const p1, 0x7f1407a7

    .line 31
    .line 32
    .line 33
    const/4 p2, 0x0

    .line 34
    invoke-virtual {p0, p1, p2}, Landroidx/appcompat/app/d$a;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p0}, Landroidx/appcompat/app/d$a;->d()Landroidx/appcompat/app/d;

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_1
    :goto_0
    iget-object p2, p1, Lcom/apple/android/music/k0;->l:Lcom/apple/android/music/library/model/LibrarySections;

    .line 43
    .line 44
    invoke-virtual {p2}, Lcom/apple/android/music/library/model/LibrarySections;->isEnabled()Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    xor-int/2addr v0, v1

    .line 49
    invoke-virtual {p2, v0}, Lcom/apple/android/music/library/model/LibrarySections;->setEnabled(Z)V

    .line 50
    .line 51
    .line 52
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryEditEpoxyController;->viewModel:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 53
    .line 54
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->refreshHeaders()V

    .line 55
    .line 56
    .line 57
    iget-object p0, p1, Lcom/apple/android/music/k0;->l:Lcom/apple/android/music/library/model/LibrarySections;

    .line 58
    .line 59
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 60
    .line 61
    if-ne p0, p1, :cond_2

    .line 62
    .line 63
    invoke-static {}, Lja/Y;->s()V

    .line 64
    .line 65
    .line 66
    :cond_2
    return-void
.end method


# virtual methods
.method public bridge synthetic buildModels(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/library2/LibraryEditEpoxyController;->buildModels(Ljava/util/List;)V

    return-void
.end method

.method public buildModels(Ljava/util/List;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;)V"
        }
    .end annotation

    .line 2
    new-instance v0, Lcom/apple/android/music/V;

    invoke-direct {v0}, Lcom/apple/android/music/V;-><init>()V

    .line 3
    const-string v1, "header-divider"

    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 4
    iget-object v1, p0, Lcom/apple/android/music/library2/LibraryEditEpoxyController;->ctx:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f07013a

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v1

    .line 5
    invoke-virtual {v0, v1}, Lcom/apple/android/music/V;->O(F)Lcom/apple/android/music/V;

    .line 6
    invoke-virtual {v0, v1}, Lcom/apple/android/music/V;->N(F)Lcom/apple/android/music/V;

    .line 7
    invoke-interface {p0, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/library2/LibraryEditEpoxyController;->numChecked:I

    if-eqz p1, :cond_4

    .line 9
    move-object v1, p1

    check-cast v1, Ljava/lang/Iterable;

    .line 10
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    move v2, v0

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    add-int/lit8 v4, v2, 0x1

    if-ltz v2, :cond_3

    check-cast v3, Lcom/apple/android/music/library/model/LibrarySections;

    if-nez v2, :cond_0

    .line 11
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getModelCountBuiltSoFar()I

    move-result v5

    iput v5, p0, Lcom/apple/android/music/library2/LibraryEditEpoxyController;->numModelsBeforeLibrarySections:I

    .line 12
    :cond_0
    invoke-virtual {v3}, Lcom/apple/android/music/library/model/LibrarySections;->isEnabled()Z

    move-result v5

    const/4 v6, 0x1

    if-eqz v5, :cond_1

    .line 13
    iget v5, p0, Lcom/apple/android/music/library2/LibraryEditEpoxyController;->numChecked:I

    add-int/2addr v5, v6

    iput v5, p0, Lcom/apple/android/music/library2/LibraryEditEpoxyController;->numChecked:I

    .line 14
    :cond_1
    new-instance v5, Lcom/apple/android/music/k0;

    invoke-direct {v5}, Lcom/apple/android/music/k0;-><init>()V

    .line 15
    invoke-virtual {v3}, Lcom/apple/android/music/library/model/LibrarySections;->getPosition()I

    move-result v7

    invoke-virtual {v3}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v8

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v7, "-"

    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    .line 16
    invoke-virtual {v5, v7}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 17
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 18
    iput-object v3, v5, Lcom/apple/android/music/k0;->l:Lcom/apple/android/music/library/model/LibrarySections;

    .line 19
    invoke-static {p1}, Lbi/o;->s(Ljava/util/List;)I

    move-result v7

    if-ne v2, v7, :cond_2

    move v2, v6

    goto :goto_1

    :cond_2
    move v2, v0

    .line 20
    :goto_1
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 21
    iput-boolean v2, v5, Lcom/apple/android/music/k0;->x:Z

    .line 22
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 23
    iput-boolean v6, v5, Lcom/apple/android/music/k0;->y:Z

    .line 24
    invoke-virtual {v3}, Lcom/apple/android/music/library/model/LibrarySections;->isEnabled()Z

    move-result v2

    .line 25
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 26
    iput-boolean v2, v5, Lcom/apple/android/music/k0;->H:Z

    .line 27
    new-instance v2, LC2/d;

    invoke-direct {v2, p0}, LC2/d;-><init>(Ljava/lang/Object;)V

    .line 28
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 29
    new-instance v3, Lcom/airbnb/epoxy/q0;

    invoke-direct {v3, v2}, Lcom/airbnb/epoxy/q0;-><init>(Lcom/airbnb/epoxy/e0;)V

    iput-object v3, v5, Lcom/apple/android/music/k0;->M:Lcom/airbnb/epoxy/q0;

    .line 30
    new-instance v2, LC2/e;

    const/4 v3, 0x6

    invoke-direct {v2, p0, v3}, LC2/e;-><init>(Ljava/lang/Object;I)V

    .line 31
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 32
    new-instance v3, Lcom/airbnb/epoxy/p0;

    invoke-direct {v3, v2}, Lcom/airbnb/epoxy/p0;-><init>(Lcom/airbnb/epoxy/d0;)V

    iput-object v3, v5, Lcom/apple/android/music/k0;->Q:Lcom/airbnb/epoxy/p0;

    .line 33
    new-instance v2, LC2/f;

    invoke-direct {v2, p0}, LC2/f;-><init>(Ljava/lang/Object;)V

    .line 34
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 35
    iput-object v2, v5, Lcom/apple/android/music/k0;->k:Lcom/airbnb/epoxy/b0;

    .line 36
    invoke-interface {p0, v5}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    move v2, v4

    goto/16 :goto_0

    .line 37
    :cond_3
    invoke-static {}, Lbi/o;->z()V

    const/4 p0, 0x0

    throw p0

    :cond_4
    return-void
.end method

.method public final getItemTouchHelper()Landroidx/recyclerview/widget/p;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryEditEpoxyController;->itemTouchHelper:Landroidx/recyclerview/widget/p;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getNumModelsBeforeLibrarySections()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/library2/LibraryEditEpoxyController;->numModelsBeforeLibrarySections:I

    .line 2
    .line 3
    return p0
.end method

.method public final setItemTouchHelper(Landroidx/recyclerview/widget/p;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryEditEpoxyController;->itemTouchHelper:Landroidx/recyclerview/widget/p;

    .line 2
    .line 3
    return-void
.end method

.method public final setNumModelsBeforeLibrarySections(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/library2/LibraryEditEpoxyController;->numModelsBeforeLibrarySections:I

    .line 2
    .line 3
    return-void
.end method
