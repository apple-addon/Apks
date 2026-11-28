.class public abstract Lq8/l3;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Landroidx/viewpager2/widget/ViewPager2;

.field public final Y:Lcom/google/android/material/tabs/TabLayout;

.field public final Z:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public a0:Ljava/lang/String;

.field public b0:[Ljava/lang/String;

.field public c0:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public d0:Z


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Landroidx/viewpager2/widget/ViewPager2;Lcom/google/android/material/tabs/TabLayout;Landroidx/constraintlayout/widget/ConstraintLayout;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    iput-object p3, p0, Lq8/l3;->X:Landroidx/viewpager2/widget/ViewPager2;

    .line 6
    .line 7
    iput-object p4, p0, Lq8/l3;->Y:Lcom/google/android/material/tabs/TabLayout;

    .line 8
    .line 9
    iput-object p5, p0, Lq8/l3;->Z:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 10
    .line 11
    return-void
.end method
