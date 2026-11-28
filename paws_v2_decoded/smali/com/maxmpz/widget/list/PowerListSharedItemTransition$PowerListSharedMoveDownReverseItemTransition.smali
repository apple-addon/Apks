.class public final Lcom/maxmpz/widget/list/PowerListSharedItemTransition$PowerListSharedMoveDownReverseItemTransition;
.super Lcom/maxmpz/widget/list/PowerListSharedItemTransition$PowerListSharedMoveItemTransitionBase;
.source "_"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/maxmpz/widget/list/PowerListSharedItemTransition;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "PowerListSharedMoveDownReverseItemTransition"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/widget/list/PowerListSharedItemTransition$PowerListSharedMoveItemTransitionBase;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/maxmpz/widget/list/PowerListSharedItemTransition;->y:Z

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Lcom/maxmpz/widget/list/PowerListSharedItemTransition$PowerListSharedMoveItemTransitionBase;->H:Z

    .line 9
    .line 10
    return-void
.end method
