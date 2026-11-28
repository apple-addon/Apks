.class public final LQj/p0;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lgi/c;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "kotlinx.coroutines.flow.SharedFlowImpl"
    f = "SharedFlow.kt"
    l = {
        0x183,
        0x18a,
        0x18d
    }
    m = "collect$suspendImpl"
.end annotation


# instance fields
.field public a:LQj/o0;

.field public b:LQj/h;

.field public c:LQj/r0;

.field public d:LNj/r0;

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LQj/o0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/o0<",
            "TT;>;"
        }
    .end annotation
.end field

.field public g:I


# direct methods
.method public constructor <init>(LQj/o0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQj/o0<",
            "TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LQj/p0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LQj/p0;->f:LQj/o0;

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
    iput-object p1, p0, LQj/p0;->e:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LQj/p0;->g:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LQj/p0;->g:I

    .line 9
    .line 10
    iget-object p1, p0, LQj/p0;->f:LQj/o0;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {p1, v0, p0}, LQj/o0;->l(LQj/o0;LQj/h;Lkotlin/coroutines/Continuation;)Lfi/a;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
