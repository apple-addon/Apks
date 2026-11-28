.class Lcom/apple/android/music/library/fragments/LibraryFragment$15;
.super Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;
.source "MusicApp"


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
        "Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver<",
        "Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryFragment;Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$15;->this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;-><init>(Landroidx/lifecycle/C;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onUpdate(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$15;->this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 3
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 4
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->onUpdateLibraryEvent(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    return-void
.end method

.method public bridge synthetic onUpdate(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/fragments/LibraryFragment$15;->onUpdate(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    return-void
.end method
