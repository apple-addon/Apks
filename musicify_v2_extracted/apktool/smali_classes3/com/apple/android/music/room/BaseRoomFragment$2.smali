.class Lcom/apple/android/music/room/BaseRoomFragment$2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/room/BaseRoomFragment;->B1(Lcom/apple/android/music/common/w0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Landroidx/paging/T<",
        "*>;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/room/BaseRoomFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/room/BaseRoomFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/room/BaseRoomFragment$2;->this$0:Lcom/apple/android/music/room/BaseRoomFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChanged(Landroidx/paging/T;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/T<",
            "*>;)V"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomFragment$2;->this$0:Lcom/apple/android/music/room/BaseRoomFragment;

    iget-object v0, v0, Lcom/apple/android/music/room/BaseRoomFragment;->c:LZ6/e;

    .line 3
    iget-object v0, v0, LT4/Y;->d:Landroidx/paging/a;

    .line 4
    invoke-virtual {v0, p1}, Landroidx/paging/a;->d(Landroidx/paging/T;)V

    .line 5
    iget-object p0, p0, Lcom/apple/android/music/room/BaseRoomFragment$2;->this$0:Lcom/apple/android/music/room/BaseRoomFragment;

    iget-object p1, p0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    iget-object p0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->a:Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {p1, p0}, Lcom/apple/android/music/room/BaseRoomViewModel;->onRestoreInstaceState(Landroidx/recyclerview/widget/LinearLayoutManager;)V

    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Landroidx/paging/T;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/room/BaseRoomFragment$2;->onChanged(Landroidx/paging/T;)V

    return-void
.end method
