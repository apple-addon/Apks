.class Lcom/apple/android/music/library/fragments/LibraryFragment$3;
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
        "Lcom/apple/android/music/library/LibraryPrimaryViewModel$f<",
        "Lf9/g;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$3;->this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChanged(Lcom/apple/android/music/library/LibraryPrimaryViewModel$f;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/library/LibraryPrimaryViewModel$f<",
            "Lf9/g;",
            ">;)V"
        }
    .end annotation

    .line 2
    iget-object v0, p1, Lcom/apple/android/music/library/LibraryPrimaryViewModel$f;->b:Lcom/apple/android/music/common/w0;

    .line 3
    check-cast v0, Lf9/g;

    .line 4
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$3;->this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;

    iget-object v1, v1, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    invoke-virtual {v1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCanViewLibraryLiveData()Landroidx/lifecycle/MutableLiveData;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v0, :cond_4

    if-eqz v1, :cond_3

    .line 5
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$3;->this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;

    iget-object v2, v1, Lcom/apple/android/music/library/fragments/LibraryFragment;->V:Lcom/apple/android/music/common/x;

    if-eqz v2, :cond_0

    iget-object v2, v1, Lcom/apple/android/music/library/fragments/LibraryFragment;->T:Ld9/d;

    if-nez v2, :cond_2

    .line 6
    :cond_0
    iget-object v2, v1, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    invoke-virtual {v2}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->updateViewLibraryStatus()V

    .line 7
    iget-object v2, v1, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    invoke-virtual {v2}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCanViewLibraryLiveData()Landroidx/lifecycle/MutableLiveData;

    move-result-object v2

    invoke-virtual {v2}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 8
    invoke-virtual {v1}, Lcom/apple/android/music/library/fragments/LibraryFragment;->G1()V

    goto :goto_0

    .line 9
    :cond_1
    invoke-virtual {v1}, Lcom/apple/android/music/library/fragments/LibraryFragment;->H1()V

    .line 10
    :cond_2
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$3;->this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;

    iget-boolean p1, p1, Lcom/apple/android/music/library/LibraryPrimaryViewModel$f;->a:Z

    invoke-static {p0, v0, p1}, Lcom/apple/android/music/library/fragments/LibraryFragment;->B1(Lcom/apple/android/music/library/fragments/LibraryFragment;Lf9/g;Z)V

    return-void

    .line 11
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$3;->this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;

    invoke-static {p0, v0}, Lcom/apple/android/music/library/fragments/LibraryFragment;->C1(Lcom/apple/android/music/library/fragments/LibraryFragment;Lcom/apple/android/music/common/g;)V

    :cond_4
    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/library/LibraryPrimaryViewModel$f;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/fragments/LibraryFragment$3;->onChanged(Lcom/apple/android/music/library/LibraryPrimaryViewModel$f;)V

    return-void
.end method
