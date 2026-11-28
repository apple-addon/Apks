.class Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$3;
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
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$3;->this$0:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChanged(Ljava/lang/Boolean;)V
    .locals 2

    .line 2
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$3;->this$0:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;

    iget v0, p1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->h:I

    .line 3
    iget-object p1, p1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->b:LZ6/b;

    if-eqz p1, :cond_1

    const/4 v1, -0x1

    if-le v0, v1, :cond_0

    .line 4
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView$f;->h(I)V

    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 6
    :cond_1
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$3;->this$0:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->j:Ljava/util/HashMap;

    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$3;->onChanged(Ljava/lang/Boolean;)V

    return-void
.end method
