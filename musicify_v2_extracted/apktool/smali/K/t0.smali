.class public final LK/t0;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.HoverableNode"
    f = "Hoverable.kt"
    l = {
        0x6a
    }
    m = "emitEnter"
    v = 0x1
.end annotation


# instance fields
.field public a:LQ/g;

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:LK/v0;

.field public d:I


# direct methods
.method public constructor <init>(LK/v0;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK/t0;->c:LK/v0;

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
    iput-object p1, p0, LK/t0;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LK/t0;->d:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LK/t0;->d:I

    .line 9
    .line 10
    iget-object p1, p0, LK/t0;->c:LK/v0;

    .line 11
    .line 12
    invoke-static {p1, p0}, LK/v0;->r2(LK/v0;Lgi/c;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
