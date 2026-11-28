.class public abstract Lq8/H4;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Landroid/widget/FrameLayout;

.field public final Y:Lcom/apple/android/music/common/views/Loader;

.field public final Z:Landroid/widget/FrameLayout;

.field public final a0:Landroidx/viewpager2/widget/ViewPager2;

.field public final b0:Lcom/google/android/material/tabs/TabLayout;

.field public c0:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/FrameLayout;Lcom/apple/android/music/common/views/Loader;Landroid/widget/FrameLayout;Landroidx/viewpager2/widget/ViewPager2;Lcom/google/android/material/tabs/TabLayout;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    iput-object p3, p0, Lq8/H4;->X:Landroid/widget/FrameLayout;

    .line 6
    .line 7
    iput-object p4, p0, Lq8/H4;->Y:Lcom/apple/android/music/common/views/Loader;

    .line 8
    .line 9
    iput-object p5, p0, Lq8/H4;->Z:Landroid/widget/FrameLayout;

    .line 10
    .line 11
    iput-object p6, p0, Lq8/H4;->a0:Landroidx/viewpager2/widget/ViewPager2;

    .line 12
    .line 13
    iput-object p7, p0, Lq8/H4;->b0:Lcom/google/android/material/tabs/TabLayout;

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
