.class Lcom/apple/android/music/library/fragments/LibraryFragment$13;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/fragments/LibraryFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$13;->this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/fragments/LibraryFragment$13;->onChanged(Ljava/lang/String;)V

    return-void
.end method

.method public onChanged(Ljava/lang/String;)V
    .locals 1

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$13;->this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;

    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->d0:Lcom/apple/android/music/library/fragments/LibraryFragment$b;

    if-eqz v0, :cond_0

    .line 3
    iput-object p1, v0, Lcom/apple/android/music/library/fragments/LibraryFragment$b;->b:Ljava/lang/String;

    .line 4
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->T:Ld9/d;

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$f;->h(I)V

    :cond_0
    return-void
.end method
