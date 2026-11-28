.class public abstract Lq8/d0;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Lcom/google/android/material/appbar/CollapsingToolbarLayout;

.field public final Y:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

.field public final Z:Landroid/widget/FrameLayout;

.field public final a0:Landroidx/recyclerview/widget/RecyclerView;

.field public final b0:Lq8/Wc;

.field public c0:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public d0:I

.field public e0:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Lcom/google/android/material/appbar/CollapsingToolbarLayout;Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/widget/FrameLayout;Landroidx/recyclerview/widget/RecyclerView;Lq8/Wc;)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    iput-object p3, p0, Lq8/d0;->X:Lcom/google/android/material/appbar/CollapsingToolbarLayout;

    .line 6
    .line 7
    iput-object p4, p0, Lq8/d0;->Y:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 8
    .line 9
    iput-object p5, p0, Lq8/d0;->Z:Landroid/widget/FrameLayout;

    .line 10
    .line 11
    iput-object p6, p0, Lq8/d0;->a0:Landroidx/recyclerview/widget/RecyclerView;

    .line 12
    .line 13
    iput-object p7, p0, Lq8/d0;->b0:Lq8/Wc;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public abstract o0(I)V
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

.method public abstract setTitle(Ljava/lang/String;)V
.end method
