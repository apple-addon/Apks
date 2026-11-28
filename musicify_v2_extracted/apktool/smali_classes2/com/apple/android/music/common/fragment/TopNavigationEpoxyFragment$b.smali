.class public final Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment$b;
.super Landroidx/recyclerview/widget/RecyclerView$s;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment$b;->a:Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$s;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment$b;->a:Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->a:Landroidx/lifecycle/MutableLiveData;

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
