.class Lcom/apple/android/music/shows/ShowsFragment$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/shows/ShowsFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Lcom/apple/android/music/common/T0;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/shows/ShowsFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/shows/ShowsFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/shows/ShowsFragment$1;->this$0:Lcom/apple/android/music/shows/ShowsFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChanged(Lcom/apple/android/music/common/T0;)V
    .locals 4

    if-nez p1, :cond_0

    .line 2
    sget-object p1, Lcom/apple/android/music/shows/ShowsFragment;->f:Ljava/util/ArrayList;

    const-string p1, "ShowsFragment"

    const-string v0, "getPageResponse() ViewModelResult result is null, showing response error message"

    invoke-static {p1, v0}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    iget-object p0, p0, Lcom/apple/android/music/shows/ShowsFragment$1;->this$0:Lcom/apple/android/music/shows/ShowsFragment;

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->showResponseErrorPage()V

    return-void

    .line 5
    :cond_0
    sget-object v0, Lcom/apple/android/music/common/U0;->LOADING:Lcom/apple/android/music/common/U0;

    iget-object v1, p1, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    if-ne v1, v0, :cond_1

    .line 6
    iget-object p0, p0, Lcom/apple/android/music/shows/ShowsFragment$1;->this$0:Lcom/apple/android/music/shows/ShowsFragment;

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/fragment/a;->showLoader(Z)V

    return-void

    .line 7
    :cond_1
    sget-object v0, Lcom/apple/android/music/common/U0;->CACHED:Lcom/apple/android/music/common/U0;

    const/4 v2, 0x0

    iget-object v3, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    if-ne v1, v0, :cond_2

    .line 8
    iget-object p1, p0, Lcom/apple/android/music/shows/ShowsFragment$1;->this$0:Lcom/apple/android/music/shows/ShowsFragment;

    check-cast v3, Lcom/apple/android/music/shows/c;

    invoke-static {p1, v3}, Lcom/apple/android/music/shows/ShowsFragment;->r1(Lcom/apple/android/music/shows/ShowsFragment;Lcom/apple/android/music/shows/c;)V

    .line 9
    iget-object p0, p0, Lcom/apple/android/music/shows/ShowsFragment$1;->this$0:Lcom/apple/android/music/shows/ShowsFragment;

    invoke-virtual {p0, v2}, Lcom/apple/android/music/common/fragment/a;->showLoader(Z)V

    return-void

    .line 10
    :cond_2
    sget-object v0, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    if-ne v1, v0, :cond_3

    .line 11
    iget-object p1, p0, Lcom/apple/android/music/shows/ShowsFragment$1;->this$0:Lcom/apple/android/music/shows/ShowsFragment;

    check-cast v3, Lcom/apple/android/music/shows/c;

    invoke-static {p1, v3}, Lcom/apple/android/music/shows/ShowsFragment;->r1(Lcom/apple/android/music/shows/ShowsFragment;Lcom/apple/android/music/shows/c;)V

    .line 12
    iget-object p0, p0, Lcom/apple/android/music/shows/ShowsFragment$1;->this$0:Lcom/apple/android/music/shows/ShowsFragment;

    invoke-virtual {p0, v2}, Lcom/apple/android/music/common/fragment/a;->showLoader(Z)V

    return-void

    .line 13
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/shows/ShowsFragment$1;->this$0:Lcom/apple/android/music/shows/ShowsFragment;

    invoke-virtual {v0, v2}, Lcom/apple/android/music/common/fragment/a;->showLoader(Z)V

    .line 14
    iget-object p0, p0, Lcom/apple/android/music/shows/ShowsFragment$1;->this$0:Lcom/apple/android/music/shows/ShowsFragment;

    iget-object p1, p1, Lcom/apple/android/music/common/T0;->b:Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/fragment/a;->onResponseError(Ljava/lang/Throwable;)V

    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/common/T0;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/shows/ShowsFragment$1;->onChanged(Lcom/apple/android/music/common/T0;)V

    return-void
.end method
