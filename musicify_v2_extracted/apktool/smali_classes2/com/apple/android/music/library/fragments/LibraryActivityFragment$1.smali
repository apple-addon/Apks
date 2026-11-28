.class Lcom/apple/android/music/library/fragments/LibraryActivityFragment$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Lcom/apple/android/music/library/model/LibraryState;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/library/fragments/LibraryActivityFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryActivityFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment$1;->this$0:Lcom/apple/android/music/library/fragments/LibraryActivityFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChanged(Lcom/apple/android/music/library/model/LibraryState;)V
    .locals 5

    .line 2
    sget-object v0, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    const-string v1, "G"

    if-ne p1, v0, :cond_1

    .line 3
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment$1;->this$0:Lcom/apple/android/music/library/fragments/LibraryActivityFragment;

    sget v0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->j:I

    .line 4
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_4

    .line 5
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    move-result-object v0

    check-cast v0, Lcom/apple/android/music/library/fragments/G;

    if-nez v0, :cond_0

    .line 6
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/fragment/app/G;->Q()Z

    move-result v0

    if-nez v0, :cond_0

    .line 7
    new-instance v0, Lcom/apple/android/music/library/fragments/G;

    invoke-direct {v0}, Lcom/apple/android/music/library/fragments/G;-><init>()V

    .line 8
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    new-instance v3, Landroidx/fragment/app/a;

    invoke-direct {v3, v2}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/G;)V

    const/4 v2, 0x1

    const v4, 0x7f0a06d2

    .line 10
    invoke-virtual {v3, v4, v0, v1, v2}, Landroidx/fragment/app/a;->d(ILandroidx/fragment/app/o;Ljava/lang/String;I)V

    const/4 v0, 0x0

    .line 11
    invoke-virtual {v3, v0}, Landroidx/fragment/app/S;->c(Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 12
    invoke-virtual {v3, v0}, Landroidx/fragment/app/a;->h(Z)I

    .line 13
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/common/BaseActivityFragment;->invalidateOptionsMenu()V

    goto :goto_0

    .line 14
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment$1;->this$0:Lcom/apple/android/music/library/fragments/LibraryActivityFragment;

    sget v0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->j:I

    .line 15
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    move-result-object v0

    check-cast v0, Lcom/apple/android/music/library/fragments/G;

    if-nez v0, :cond_2

    goto :goto_0

    .line 16
    :cond_2
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/fragment/app/G;->Q()Z

    move-result v0

    if-eqz v0, :cond_3

    goto :goto_0

    .line 17
    :cond_3
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/fragment/app/G;->U()Z

    .line 18
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    move-result-object v0

    sget-object v1, Lcom/apple/android/music/library/fragments/LibraryFragment;->m0:Ljava/util/ArrayList;

    const-string v1, "LibraryFragment"

    invoke-virtual {v0, v1}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/common/BaseActivityFragment;->invalidateOptionsMenu()V

    .line 20
    :cond_4
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment$1;->this$0:Lcom/apple/android/music/library/fragments/LibraryActivityFragment;

    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->r1()Lkc/a;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->initializeToolbarCollapseViewVisible(Lkc/a;)V

    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/library/model/LibraryState;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/fragments/LibraryActivityFragment$1;->onChanged(Lcom/apple/android/music/library/model/LibraryState;)V

    return-void
.end method
