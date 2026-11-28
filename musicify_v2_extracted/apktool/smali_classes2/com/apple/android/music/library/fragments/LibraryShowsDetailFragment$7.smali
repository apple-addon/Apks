.class Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$7;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Lf9/b;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$7;->this$0:Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChanged(Lf9/b;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$7;->this$0:Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;

    iget-object v0, v0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->W:Lh9/c;

    invoke-virtual {v0, p1}, Lh9/c;->A0(Lf9/b;)V

    .line 3
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$7;->this$0:Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;

    iget-object v0, v0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->V:LZ6/d;

    invoke-virtual {v0, p1}, LZ6/d;->A(LZ6/f;)V

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$7;->this$0:Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;

    iget-object v0, v0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->X:Lcom/apple/android/music/library/fragments/e0;

    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p1}, Lh9/c;->A0(Lf9/b;)V

    .line 6
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$7;->this$0:Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;

    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->V:LZ6/d;

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lf9/b;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$7;->onChanged(Lf9/b;)V

    return-void
.end method
