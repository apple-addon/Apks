.class public final LX/P;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.pager.PagerState"
    f = "PagerState.kt"
    l = {
        0x297,
        0x29e
    }
    m = "animateScrollToPage"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public b:LI/l;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:LX/U;

.field public e:I


# direct methods
.method public constructor <init>(LX/U;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX/P;->d:LX/U;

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
    iput-object p1, p0, LX/P;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LX/P;->e:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LX/P;->e:I

    .line 9
    .line 10
    iget-object p1, p0, LX/P;->d:LX/U;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {p1, v0, v1, p0}, LX/U;->f(ILI/l0;Lgi/c;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
