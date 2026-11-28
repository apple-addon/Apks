.class Lcom/apple/android/music/library/fragments/LibraryFragment$2;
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
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$2;->this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/library/fragments/LibraryFragment$2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/fragments/LibraryFragment$2;->lambda$onChanged$0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$onChanged$0()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$2;->this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->onPageContentReady(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public onChanged(Ljava/lang/Boolean;)V
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$2;->this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;

    iget-object v0, v0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getMainDataSourceMutableLiveData()Landroidx/lifecycle/MutableLiveData;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$2;->this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;

    iget-object v0, v0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getMainDataSourceMutableLiveData()Landroidx/lifecycle/MutableLiveData;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/apple/android/music/library/LibraryPrimaryViewModel$f;

    .line 4
    iget-object v0, v0, Lcom/apple/android/music/library/LibraryPrimaryViewModel$f;->b:Lcom/apple/android/music/common/w0;

    .line 5
    check-cast v0, Lf9/g;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 6
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_1

    const/4 p1, 0x1

    .line 7
    const-string v1, "LF_CanViewLib"

    const-string v2, "initializePageForActiveLibrary: "

    invoke-static {v1, v2, p1}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 8
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$2;->this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;

    invoke-virtual {p1}, Lcom/apple/android/music/library/fragments/LibraryFragment;->G1()V

    if-eqz v0, :cond_2

    .line 9
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$2;->this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;

    const/4 v1, 0x0

    invoke-static {p1, v0, v1}, Lcom/apple/android/music/library/fragments/LibraryFragment;->B1(Lcom/apple/android/music/library/fragments/LibraryFragment;Lf9/g;Z)V

    goto :goto_1

    .line 10
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$2;->this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;

    invoke-virtual {p1}, Lcom/apple/android/music/library/fragments/LibraryFragment;->H1()V

    if-eqz v0, :cond_2

    .line 11
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$2;->this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;

    invoke-static {p1, v0}, Lcom/apple/android/music/library/fragments/LibraryFragment;->C1(Lcom/apple/android/music/library/fragments/LibraryFragment;Lcom/apple/android/music/common/g;)V

    .line 12
    :cond_2
    :goto_1
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$2;->this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;

    invoke-virtual {p1}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    move-result-object p1

    if-eqz p1, :cond_3

    .line 13
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$2;->this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;

    invoke-virtual {p1}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    move-result-object p1

    new-instance v0, Lcom/apple/android/music/library/fragments/J;

    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/J;-><init>(Lcom/apple/android/music/library/fragments/LibraryFragment$2;)V

    invoke-virtual {p1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    :cond_3
    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/fragments/LibraryFragment$2;->onChanged(Ljava/lang/Boolean;)V

    return-void
.end method
