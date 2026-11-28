.class public final LO/U;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.gestures.DragGestureNode"
    f = "Draggable.kt"
    l = {
        0x29b
    }
    m = "processDragCancel"
    v = 0x1
.end annotation


# instance fields
.field public synthetic a:Ljava/lang/Object;

.field public final synthetic b:LO/T;

.field public c:I


# direct methods
.method public constructor <init>(LO/T;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO/U;->b:LO/T;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, LO/U;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LO/U;->c:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LO/U;->c:I

    .line 9
    .line 10
    iget-object p1, p0, LO/U;->b:LO/T;

    .line 11
    .line 12
    invoke-static {p1, p0}, LO/T;->u2(LO/T;Lgi/c;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
