.class Lcom/apple/android/music/library/fragments/LibraryActivityFragment$5;
.super Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->observeChangesForNavigationFragment()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/library/fragments/LibraryActivityFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryActivityFragment;Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment$5;->this$0:Lcom/apple/android/music/library/fragments/LibraryActivityFragment;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;-><init>(Landroidx/lifecycle/C;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onUpdate(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment$5;->this$0:Lcom/apple/android/music/library/fragments/LibraryActivityFragment;

    .line 2
    .line 3
    sget p1, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->j:I

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const v0, 0x7f0a0646

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Landroidx/appcompat/widget/SwitchCompat;

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    sget-object v0, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 23
    .line 24
    if-ne p1, v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const-string v0, "G"

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Lcom/apple/android/music/library/fragments/G;

    .line 37
    .line 38
    if-eqz p1, :cond_0

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/apple/android/music/library/fragments/G;->g1()V

    .line 41
    .line 42
    .line 43
    :cond_0
    const/4 p1, 0x0

    .line 44
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->setIsShowLibrarySectionEditMode(Z)V

    .line 45
    .line 46
    .line 47
    :cond_1
    return-void
.end method
