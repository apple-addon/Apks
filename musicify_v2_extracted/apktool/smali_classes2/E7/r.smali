.class public final LE7/r;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lu3/a;

.field public final b:LF7/y;

.field public final c:LF7/r;

.field public final d:LQj/o0;

.field public final e:LQj/k0;

.field public f:LNj/J0;


# direct methods
.method public constructor <init>(Lu3/a;LF7/y;LF7/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LE7/r;->a:Lu3/a;

    .line 5
    .line 6
    iput-object p2, p0, LE7/r;->b:LF7/y;

    .line 7
    .line 8
    iput-object p3, p0, LE7/r;->c:LF7/r;

    .line 9
    .line 10
    const/4 p1, 0x4

    .line 11
    const/4 p2, 0x1

    .line 12
    const/4 p3, 0x0

    .line 13
    invoke-static {p2, p2, p3, p1}, LQj/q0;->b(IILPj/a;I)LQj/o0;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, LE7/r;->d:LQj/o0;

    .line 18
    .line 19
    invoke-static {p1}, Lcom/apple/android/music/library3/Q0;->e(LQj/o0;)LQj/k0;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, LE7/r;->e:LQj/k0;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final a()LNj/J0;
    .locals 4

    .line 1
    iget-object v0, p0, LE7/r;->f:LNj/J0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0, v1}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    new-instance v0, LE7/p;

    .line 10
    .line 11
    invoke-direct {v0, p0, v1}, LE7/p;-><init>(LE7/r;Lkotlin/coroutines/Continuation;)V

    .line 12
    .line 13
    .line 14
    iget-object v2, p0, LE7/r;->a:Lu3/a;

    .line 15
    .line 16
    const/4 v3, 0x3

    .line 17
    invoke-static {v2, v1, v1, v0, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, LE7/r;->f:LNj/J0;

    .line 22
    .line 23
    return-object v0
.end method
