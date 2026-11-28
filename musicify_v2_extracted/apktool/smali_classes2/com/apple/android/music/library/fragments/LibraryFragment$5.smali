.class Lcom/apple/android/music/library/fragments/LibraryFragment$5;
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
        "Lf9/a;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$5;->this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;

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
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/library/LibraryPrimaryViewModel$f<",
            "Lf9/a;",
            ">;)V"
        }
    .end annotation

    .line 2
    iget-object p1, p1, Lcom/apple/android/music/library/LibraryPrimaryViewModel$f;->b:Lcom/apple/android/music/common/w0;

    .line 3
    check-cast p1, Lf9/a;

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$5;->this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;

    sget-object v1, Lcom/apple/android/music/library/fragments/LibraryFragment;->m0:Ljava/util/ArrayList;

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 6
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$5;->this$0:Lcom/apple/android/music/library/fragments/LibraryFragment;

    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->a0:Ld9/f;

    if-eqz p0, :cond_1

    .line 7
    iput-object p1, p0, Ld9/f;->i:Lcom/apple/android/music/common/w0;

    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-object p1, p0, Ly5/a;->b:Landroid/database/DataSetObserver;

    if-eqz p1, :cond_0

    .line 10
    invoke-virtual {p1}, Landroid/database/DataSetObserver;->onChanged()V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    .line 11
    :cond_0
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    iget-object p0, p0, Ly5/a;->a:Landroid/database/DataSetObservable;

    invoke-virtual {p0}, Landroid/database/DataSetObservable;->notifyChanged()V

    return-void

    .line 13
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1

    :cond_1
    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/library/LibraryPrimaryViewModel$f;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/fragments/LibraryFragment$5;->onChanged(Lcom/apple/android/music/library/LibraryPrimaryViewModel$f;)V

    return-void
.end method
