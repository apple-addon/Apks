.class public abstract Lq8/g;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# static fields
.field public static final synthetic i0:I


# instance fields
.field public final X:Landroid/widget/LinearLayout;

.field public final Y:Landroid/widget/LinearLayout;

.field public final Z:Lq8/Ld;

.field public final a0:Lq8/Ld;

.field public final b0:Landroid/widget/ImageView;

.field public final c0:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

.field public final d0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

.field public final e0:Landroid/view/View;

.field public f0:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation
.end field

.field public g0:I

.field public h0:Lcom/apple/android/music/common/R0;


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Lq8/Ld;Lq8/Ld;Landroid/widget/ImageView;Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;Landroid/view/View;)V
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    iput-object p3, p0, Lq8/g;->X:Landroid/widget/LinearLayout;

    .line 6
    .line 7
    iput-object p4, p0, Lq8/g;->Y:Landroid/widget/LinearLayout;

    .line 8
    .line 9
    iput-object p5, p0, Lq8/g;->Z:Lq8/Ld;

    .line 10
    .line 11
    iput-object p6, p0, Lq8/g;->a0:Lq8/Ld;

    .line 12
    .line 13
    iput-object p7, p0, Lq8/g;->b0:Landroid/widget/ImageView;

    .line 14
    .line 15
    iput-object p8, p0, Lq8/g;->c0:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 16
    .line 17
    iput-object p9, p0, Lq8/g;->d0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 18
    .line 19
    iput-object p10, p0, Lq8/g;->e0:Landroid/view/View;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public abstract o0(Lcom/apple/android/music/common/R0;)V
.end method

.method public abstract p0(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract q0(I)V
.end method
