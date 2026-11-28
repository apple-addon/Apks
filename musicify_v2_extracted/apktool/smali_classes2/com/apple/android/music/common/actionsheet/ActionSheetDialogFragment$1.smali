.class Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Ljava/lang/Long;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$1;->this$0:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChanged(Ljava/lang/Long;)V
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$1;->this$0:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;

    iget-object v1, v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->b:LZ6/b;

    if-eqz v1, :cond_2

    if-eqz p1, :cond_2

    .line 3
    iget v2, v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->h:I

    const/4 v3, -0x1

    if-le v2, v3, :cond_1

    .line 4
    iget-object v1, v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->j:Ljava/util/HashMap;

    if-nez v1, :cond_0

    .line 5
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->j:Ljava/util/HashMap;

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$1;->this$0:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;

    iget-object v1, v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->j:Ljava/util/HashMap;

    iget v0, v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->h:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, v0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$1;->this$0:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;

    iget-object v0, p1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->b:LZ6/b;

    iget v1, p1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->h:I

    iget-object p1, p1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->j:Ljava/util/HashMap;

    .line 8
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView$f;->a:Landroidx/recyclerview/widget/RecyclerView$g;

    const/4 v2, 0x1

    .line 9
    invoke-virtual {v0, v1, v2, p1}, Landroidx/recyclerview/widget/RecyclerView$g;->d(IILjava/lang/Object;)V

    goto :goto_0

    .line 10
    :cond_1
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 11
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$1;->this$0:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;

    iget p0, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->h:I

    :cond_2
    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Long;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$1;->onChanged(Ljava/lang/Long;)V

    return-void
.end method
