.class Lcom/apple/android/music/room/BaseRoomFragment$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/room/BaseRoomFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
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
.field final synthetic this$0:Lcom/apple/android/music/room/BaseRoomFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/room/BaseRoomFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/room/BaseRoomFragment$1;->this$0:Lcom/apple/android/music/room/BaseRoomFragment;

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
    sget p0, Lcom/apple/android/music/room/BaseRoomFragment;->h:I

    return-void

    .line 3
    :cond_0
    sget-object v0, Lcom/apple/android/music/common/U0;->LOADING:Lcom/apple/android/music/common/U0;

    iget-object v1, p1, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    if-ne v1, v0, :cond_1

    .line 4
    iget-object p0, p0, Lcom/apple/android/music/room/BaseRoomFragment$1;->this$0:Lcom/apple/android/music/room/BaseRoomFragment;

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/room/BaseRoomFragment;->showLoader(Z)V

    return-void

    .line 5
    :cond_1
    sget-object v0, Lcom/apple/android/music/common/U0;->CACHED:Lcom/apple/android/music/common/U0;

    iget-object v2, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    const/4 v3, 0x0

    if-ne v1, v0, :cond_3

    .line 6
    iget-object p1, p0, Lcom/apple/android/music/room/BaseRoomFragment$1;->this$0:Lcom/apple/android/music/room/BaseRoomFragment;

    iget-object v0, p1, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    iget-object v0, v0, Lcom/apple/android/music/room/BaseRoomViewModel;->response:Lcom/apple/android/music/model/BaseResponse;

    if-eqz v0, :cond_2

    .line 7
    invoke-virtual {p1, v0}, Lcom/apple/android/music/room/BaseRoomFragment;->A1(Lcom/apple/android/music/model/BaseResponse;)V

    .line 8
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/room/BaseRoomFragment$1;->this$0:Lcom/apple/android/music/room/BaseRoomFragment;

    check-cast v2, Lcom/apple/android/music/common/w0;

    invoke-virtual {p1, v2}, Lcom/apple/android/music/room/BaseRoomFragment;->B1(Lcom/apple/android/music/common/w0;)V

    .line 9
    iget-object p0, p0, Lcom/apple/android/music/room/BaseRoomFragment$1;->this$0:Lcom/apple/android/music/room/BaseRoomFragment;

    invoke-virtual {p0, v3}, Lcom/apple/android/music/room/BaseRoomFragment;->showLoader(Z)V

    return-void

    .line 10
    :cond_3
    sget-object v0, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    if-ne v1, v0, :cond_5

    .line 11
    iget-object p1, p0, Lcom/apple/android/music/room/BaseRoomFragment$1;->this$0:Lcom/apple/android/music/room/BaseRoomFragment;

    iget-object v0, p1, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    iget-object v0, v0, Lcom/apple/android/music/room/BaseRoomViewModel;->response:Lcom/apple/android/music/model/BaseResponse;

    if-eqz v0, :cond_4

    .line 12
    invoke-virtual {p1, v0}, Lcom/apple/android/music/room/BaseRoomFragment;->A1(Lcom/apple/android/music/model/BaseResponse;)V

    .line 13
    :cond_4
    iget-object p1, p0, Lcom/apple/android/music/room/BaseRoomFragment$1;->this$0:Lcom/apple/android/music/room/BaseRoomFragment;

    check-cast v2, Lcom/apple/android/music/common/w0;

    invoke-virtual {p1, v2}, Lcom/apple/android/music/room/BaseRoomFragment;->B1(Lcom/apple/android/music/common/w0;)V

    .line 14
    iget-object p0, p0, Lcom/apple/android/music/room/BaseRoomFragment$1;->this$0:Lcom/apple/android/music/room/BaseRoomFragment;

    invoke-virtual {p0, v3}, Lcom/apple/android/music/room/BaseRoomFragment;->showLoader(Z)V

    return-void

    .line 15
    :cond_5
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomFragment$1;->this$0:Lcom/apple/android/music/room/BaseRoomFragment;

    invoke-virtual {v0, v3}, Lcom/apple/android/music/room/BaseRoomFragment;->showLoader(Z)V

    .line 16
    iget-object p0, p0, Lcom/apple/android/music/room/BaseRoomFragment$1;->this$0:Lcom/apple/android/music/room/BaseRoomFragment;

    iget-object p1, p1, Lcom/apple/android/music/common/T0;->b:Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/fragment/a;->onResponseError(Ljava/lang/Throwable;)V

    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/common/T0;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/room/BaseRoomFragment$1;->onChanged(Lcom/apple/android/music/common/T0;)V

    return-void
.end method
