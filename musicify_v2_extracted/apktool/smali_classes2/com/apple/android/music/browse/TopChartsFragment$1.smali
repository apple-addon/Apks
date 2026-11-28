.class Lcom/apple/android/music/browse/TopChartsFragment$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/browse/TopChartsFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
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
.field final synthetic this$0:Lcom/apple/android/music/browse/TopChartsFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/browse/TopChartsFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/browse/TopChartsFragment$1;->this$0:Lcom/apple/android/music/browse/TopChartsFragment;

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
    .locals 3

    if-nez p1, :cond_0

    .line 2
    sget p0, Lcom/apple/android/music/browse/TopChartsFragment;->x:I

    return-void

    .line 3
    :cond_0
    sget v0, Lcom/apple/android/music/browse/TopChartsFragment;->x:I

    iget-object v0, p1, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    sget-object v1, Lcom/apple/android/music/common/U0;->LOADING:Lcom/apple/android/music/common/U0;

    if-ne v0, v1, :cond_1

    .line 5
    iget-object p0, p0, Lcom/apple/android/music/browse/TopChartsFragment$1;->this$0:Lcom/apple/android/music/browse/TopChartsFragment;

    iget-object p0, p0, Lcom/apple/android/music/browse/TopChartsFragment;->a:Lcom/apple/android/music/common/views/Loader;

    const/4 p1, 0x1

    .line 6
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/views/Loader;->e(Z)V

    return-void

    .line 7
    :cond_1
    sget-object v1, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    if-ne v0, v1, :cond_3

    .line 8
    iget-object v0, p0, Lcom/apple/android/music/browse/TopChartsFragment$1;->this$0:Lcom/apple/android/music/browse/TopChartsFragment;

    iget-object p1, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    check-cast p1, Lcom/apple/android/music/browse/q;

    .line 9
    iget-object v1, v0, Lcom/apple/android/music/browse/TopChartsFragment;->j:Lcom/apple/android/music/browse/q;

    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    iget-object v1, v0, Lcom/apple/android/music/browse/TopChartsFragment;->j:Lcom/apple/android/music/browse/q;

    if-eqz v1, :cond_2

    goto :goto_0

    .line 11
    :cond_2
    iput-object p1, v0, Lcom/apple/android/music/browse/TopChartsFragment;->j:Lcom/apple/android/music/browse/q;

    .line 12
    iget-object v1, v0, Lcom/apple/android/music/browse/TopChartsFragment;->g:Lcom/apple/android/music/browse/c;

    .line 13
    iput-object p1, v1, Lcom/apple/android/music/common/x;->b:Lcom/apple/android/music/L1;

    .line 14
    iget-object v1, v0, Lcom/apple/android/music/browse/TopChartsFragment;->h:LZ6/d;

    iget-object v2, v0, Lcom/apple/android/music/browse/TopChartsFragment;->c:Lcom/apple/android/music/browse/d;

    .line 15
    iput-object v2, v1, LZ6/d;->l:Lq8/w0;

    .line 16
    invoke-virtual {v1, p1}, LZ6/d;->A(LZ6/f;)V

    .line 17
    iget-object p1, v0, Lcom/apple/android/music/browse/TopChartsFragment;->h:LZ6/d;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 18
    iget-object p1, v0, Lcom/apple/android/music/browse/TopChartsFragment;->k:Ljava/lang/String;

    invoke-virtual {v0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onPageContentReady(Ljava/lang/String;)V

    .line 19
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/Activity;->invalidateOptionsMenu()V

    .line 20
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/browse/TopChartsFragment$1;->this$0:Lcom/apple/android/music/browse/TopChartsFragment;

    iget-object p0, p0, Lcom/apple/android/music/browse/TopChartsFragment;->a:Lcom/apple/android/music/common/views/Loader;

    invoke-virtual {p0}, Lcom/apple/android/music/common/views/Loader;->b()V

    return-void

    .line 21
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/browse/TopChartsFragment$1;->this$0:Lcom/apple/android/music/browse/TopChartsFragment;

    iget-object p1, p1, Lcom/apple/android/music/common/T0;->b:Ljava/lang/Throwable;

    invoke-virtual {v0, p1}, Lcom/apple/android/music/common/fragment/a;->onResponseError(Ljava/lang/Throwable;)V

    .line 22
    iget-object p0, p0, Lcom/apple/android/music/browse/TopChartsFragment$1;->this$0:Lcom/apple/android/music/browse/TopChartsFragment;

    iget-object p0, p0, Lcom/apple/android/music/browse/TopChartsFragment;->a:Lcom/apple/android/music/common/views/Loader;

    invoke-virtual {p0}, Lcom/apple/android/music/common/views/Loader;->b()V

    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/common/T0;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/browse/TopChartsFragment$1;->onChanged(Lcom/apple/android/music/common/T0;)V

    return-void
.end method
