.class public final Lcom/apple/android/music/common/fragment/p;
.super Landroidx/recyclerview/widget/RecyclerView$h;
.source "MusicApp"


# instance fields
.field public final synthetic a:Landroidx/recyclerview/widget/RecyclerView;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/p;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$h;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "RestrictedApi"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/common/fragment/p$a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/p;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    invoke-direct {v0, p0, p0}, Lcom/apple/android/music/common/fragment/p$a;-><init>(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0, v0}, Lx2/t;->a(Landroid/view/View;Ljava/lang/Runnable;)Lx2/t;

    .line 9
    .line 10
    .line 11
    return-void
.end method
