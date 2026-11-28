.class public final Lcom/apple/android/music/library/fragments/LibraryFragment$b$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/fragments/LibraryFragment$b;->l(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/fragments/LibraryFragment$b;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryFragment$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$b$a;->a:Lcom/apple/android/music/library/fragments/LibraryFragment$b;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$b$a;->a:Lcom/apple/android/music/library/fragments/LibraryFragment$b;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$b;->c:Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 4
    .line 5
    iget-object p1, p1, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getIsEditButtonEnabledLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Ljava/lang/Boolean;

    .line 16
    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$b;->c:Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 26
    .line 27
    iget-object p1, p1, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getIsEditButtonEnabledLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 34
    .line 35
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    sget-object p1, Lcom/apple/android/music/library/fragments/LibraryFragment;->m0:Ljava/util/ArrayList;

    .line 39
    .line 40
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$b;->c:Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 41
    .line 42
    iget-object p1, p1, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 43
    .line 44
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$b;->c:Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 52
    .line 53
    iget-object p1, p1, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    sget-object v0, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 60
    .line 61
    if-ne p1, v0, :cond_0

    .line 62
    .line 63
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$b;->c:Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 64
    .line 65
    iget-object p1, p1, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 66
    .line 67
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->commitChangesToLibraryHeader()V

    .line 68
    .line 69
    .line 70
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$b;->c:Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 71
    .line 72
    const/4 p1, 0x0

    .line 73
    invoke-virtual {p0, p1}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->setIsShowLibrarySectionEditMode(Z)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$b;->c:Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 78
    .line 79
    const/4 p1, 0x1

    .line 80
    invoke-virtual {p0, p1}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->setIsShowLibrarySectionEditMode(Z)V

    .line 81
    .line 82
    .line 83
    :cond_1
    return-void
.end method
