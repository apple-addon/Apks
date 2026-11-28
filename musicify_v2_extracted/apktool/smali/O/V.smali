.class public final LO/V;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.gestures.DragGestureNode"
    f = "Draggable.kt"
    l = {
        0x289,
        0x28c
    }
    m = "processDragStart"
    v = 0x1
.end annotation


# instance fields
.field public a:LO/F$c;

.field public b:LQ/b;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:LO/T;

.field public e:I


# direct methods
.method public constructor <init>(LO/T;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO/V;->d:LO/T;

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
    iput-object p1, p0, LO/V;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LO/V;->e:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LO/V;->e:I

    .line 9
    .line 10
    iget-object p1, p0, LO/V;->d:LO/T;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {p1, v0, p0}, LO/T;->v2(LO/T;LO/F$c;Lgi/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
