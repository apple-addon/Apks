.class public final LP/d;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior"
    f = "SnapFlingBehavior.kt"
    l = {
        0x72
    }
    m = "fling"
    v = 0x1
.end annotation


# instance fields
.field public a:Loi/l;

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:LP/i;

.field public d:I


# direct methods
.method public constructor <init>(LP/i;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP/d;->c:LP/i;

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
    .locals 2

    .line 1
    iput-object p1, p0, LP/d;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LP/d;->d:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LP/d;->d:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    const/4 v0, 0x0

    .line 12
    iget-object v1, p0, LP/d;->c:LP/i;

    .line 13
    .line 14
    invoke-virtual {v1, p1, v0, p1, p0}, LP/i;->d(LO/i1$a;FLoi/l;Lgi/c;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
