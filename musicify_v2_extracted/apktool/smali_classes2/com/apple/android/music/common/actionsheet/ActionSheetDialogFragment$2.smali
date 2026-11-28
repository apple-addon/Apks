.class Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$2;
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
        "Lkotlin/Pair<",
        "Ljava/lang/Integer;",
        "Ljava/lang/Integer;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$2;->this$0:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lkotlin/Pair;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$2;->onChanged(Lkotlin/Pair;)V

    return-void
.end method

.method public onChanged(Lkotlin/Pair;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$2;->this$0:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;

    iget-object v0, v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->b:LZ6/b;

    if-eqz v0, :cond_1

    if-eqz p1, :cond_1

    .line 3
    invoke-virtual {p1}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$2;->this$0:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;

    iget p1, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->h:I

    const/4 v0, -0x1

    if-le p1, v0, :cond_0

    .line 4
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->b:LZ6/b;

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$f;->h(I)V

    return-void

    .line 5
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->b:LZ6/b;

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    :cond_1
    return-void
.end method
