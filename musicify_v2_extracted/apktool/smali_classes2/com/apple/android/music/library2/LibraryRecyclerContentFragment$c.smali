.class public final Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/common/F0$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

.field public final synthetic b:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$c;->a:Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$c;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(I)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$c;->a:Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->y:Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/airbnb/epoxy/r;->getSpanSizeLookup()Landroidx/recyclerview/widget/GridLayoutManager$c;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/GridLayoutManager$c;->f(I)I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/4 v2, 0x1

    .line 18
    if-ne v1, v2, :cond_0

    .line 19
    .line 20
    iget p0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$c;->b:I

    .line 21
    .line 22
    sub-int/2addr p1, p0

    .line 23
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/GridLayoutManager$c;->f(I)I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-ne p0, v2, :cond_0

    .line 28
    .line 29
    return v2

    .line 30
    :cond_0
    const/4 p0, 0x0

    .line 31
    return p0
.end method
