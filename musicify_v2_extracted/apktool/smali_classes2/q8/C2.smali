.class public abstract Lq8/C2;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Landroid/widget/LinearLayout;

.field public final Y:Landroidx/viewpager2/widget/ViewPager2;

.field public final Z:Lcom/google/android/material/tabs/TabLayout;

.field public a0:Ljava/lang/Float;


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/LinearLayout;Landroidx/viewpager2/widget/ViewPager2;Lcom/google/android/material/tabs/TabLayout;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    iput-object p3, p0, Lq8/C2;->X:Landroid/widget/LinearLayout;

    .line 6
    .line 7
    iput-object p4, p0, Lq8/C2;->Y:Landroidx/viewpager2/widget/ViewPager2;

    .line 8
    .line 9
    iput-object p5, p0, Lq8/C2;->Z:Lcom/google/android/material/tabs/TabLayout;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public abstract o0(Ljava/lang/Float;)V
.end method
