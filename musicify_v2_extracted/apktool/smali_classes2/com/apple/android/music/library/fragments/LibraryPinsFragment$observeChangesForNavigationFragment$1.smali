.class public final Lcom/apple/android/music/library/fragments/LibraryPinsFragment$observeChangesForNavigationFragment$1;
.super Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->observeChangesForNavigationFragment()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver<",
        "Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002*\u0001\u0000\u0008\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016\u00a8\u0006\u0006"
    }
    d2 = {
        "com/apple/android/music/library/fragments/LibraryPinsFragment$observeChangesForNavigationFragment$1",
        "Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;",
        "Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;",
        "onUpdate",
        "",
        "event",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/library/fragments/LibraryPinsFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryPinsFragment;Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$observeChangesForNavigationFragment$1;->this$0:Lcom/apple/android/music/library/fragments/LibraryPinsFragment;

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
    .locals 3

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$observeChangesForNavigationFragment$1;->this$0:Lcom/apple/android/music/library/fragments/LibraryPinsFragment;

    sget v0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->Q:I

    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz p1, :cond_0

    .line 4
    iget p1, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-nez p1, :cond_1

    goto :goto_1

    .line 5
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v1, 0x33

    if-eq v0, v1, :cond_9

    :goto_1
    if-nez p1, :cond_2

    goto :goto_2

    .line 6
    :cond_2
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v1, 0x32

    if-ne v0, v1, :cond_3

    goto :goto_7

    :cond_3
    :goto_2
    if-nez p1, :cond_4

    goto :goto_3

    .line 7
    :cond_4
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v1, 0x3c

    if-eq v0, v1, :cond_8

    :goto_3
    if-nez p1, :cond_5

    goto :goto_4

    .line 8
    :cond_5
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v1, 0x3d

    if-eq v0, v1, :cond_8

    :goto_4
    if-nez p1, :cond_6

    goto :goto_5

    .line 9
    :cond_6
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    const/16 v0, 0x1e

    if-ne p1, v0, :cond_7

    goto :goto_6

    :cond_7
    :goto_5
    return-void

    .line 10
    :cond_8
    :goto_6
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->loadData()V

    return-void

    .line 11
    :cond_9
    :goto_7
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->z1()Lcom/apple/android/music/library/LibraryPinsViewModel;

    move-result-object p1

    .line 12
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f14049b

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    const-string v1, "getString(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    const v2, 0x7f140499

    invoke-virtual {p0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    invoke-virtual {p1, v0, p0}, Lcom/apple/android/music/library/LibraryPinsViewModel;->setError(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic onUpdate(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$observeChangesForNavigationFragment$1;->onUpdate(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    return-void
.end method
