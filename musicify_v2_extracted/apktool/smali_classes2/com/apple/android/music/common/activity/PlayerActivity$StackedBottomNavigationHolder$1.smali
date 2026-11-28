.class Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder;-><init>(Lcom/apple/android/music/common/activity/PlayerActivity;Landroid/view/View;Lcom/apple/android/music/player/PlayerBottomSheetBehavior;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$1:Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder;

.field final synthetic val$behavior:Lcom/apple/android/music/player/PlayerBottomSheetBehavior;

.field final synthetic val$this$0:Lcom/apple/android/music/common/activity/PlayerActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder;Lcom/apple/android/music/common/activity/PlayerActivity;Lcom/apple/android/music/player/PlayerBottomSheetBehavior;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder$1;->this$1:Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder$1;->val$this$0:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder$1;->val$behavior:Lcom/apple/android/music/player/PlayerBottomSheetBehavior;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onChanged(Ljava/lang/Integer;)V
    .locals 3

    if-eqz p1, :cond_0

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder$1;->this$1:Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder;

    iget-object v0, v0, Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder;->h:Lcom/apple/android/music/common/activity/PlayerActivity;

    invoke-virtual {v0}, Lk/d;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f070406

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v0

    .line 3
    iget-object v1, p0, Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder$1;->this$1:Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder;

    iget-object v1, v1, Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder;->h:Lcom/apple/android/music/common/activity/PlayerActivity;

    invoke-virtual {v1}, Lk/d;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f0704ef

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v1

    .line 4
    iget-object p0, p0, Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder$1;->val$behavior:Lcom/apple/android/music/player/PlayerBottomSheetBehavior;

    add-int/2addr v0, v1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    add-int/2addr p1, v0

    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->L(IZ)V

    :cond_0
    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder$1;->onChanged(Ljava/lang/Integer;)V

    return-void
.end method
