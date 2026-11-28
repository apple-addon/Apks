.class public abstract Lq8/V;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Lq8/yf;

.field public final Y:Landroidx/compose/ui/platform/ComposeView;

.field public final Z:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

.field public final a0:Lcom/apple/android/music/common/views/DialogFrameLayout;

.field public final b0:Landroid/widget/FrameLayout;

.field public c0:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public d0:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public e0:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Lq8/yf;Landroidx/compose/ui/platform/ComposeView;Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/apple/android/music/common/views/DialogFrameLayout;Landroid/widget/FrameLayout;)V
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    iput-object p3, p0, Lq8/V;->X:Lq8/yf;

    .line 6
    .line 7
    iput-object p4, p0, Lq8/V;->Y:Landroidx/compose/ui/platform/ComposeView;

    .line 8
    .line 9
    iput-object p5, p0, Lq8/V;->Z:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 10
    .line 11
    iput-object p6, p0, Lq8/V;->a0:Lcom/apple/android/music/common/views/DialogFrameLayout;

    .line 12
    .line 13
    iput-object p7, p0, Lq8/V;->b0:Landroid/widget/FrameLayout;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public abstract o0(Landroidx/lifecycle/H;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract p0(Landroidx/lifecycle/H;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation
.end method
