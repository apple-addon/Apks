.class public final Landroidx/room/o;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Landroidx/room/j;

.field public final c:Landroid/content/Context;

.field public final d:LNj/G;

.field public final e:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public f:I

.field public g:Landroidx/room/h;

.field public final h:LQj/o0;

.field public final i:Landroidx/room/o$b;

.field public final j:Landroidx/room/o$a;

.field public final k:Landroidx/room/o$c;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Landroidx/room/j;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "name"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, Landroidx/room/o;->a:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p3, p0, Landroidx/room/o;->b:Landroidx/room/j;

    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Landroidx/room/o;->c:Landroid/content/Context;

    .line 23
    .line 24
    iget-object p1, p3, Landroidx/room/j;->a:Landroidx/room/w;

    .line 25
    .line 26
    invoke-virtual {p1}, Landroidx/room/w;->getCoroutineScope()LNj/G;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, Landroidx/room/o;->d:LNj/G;

    .line 31
    .line 32
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 33
    .line 34
    const/4 p2, 0x1

    .line 35
    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, Landroidx/room/o;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 39
    .line 40
    sget-object p1, LPj/a;->SUSPEND:LPj/a;

    .line 41
    .line 42
    const/4 p2, 0x0

    .line 43
    invoke-static {p2, p2, p1}, LQj/q0;->a(IILPj/a;)LQj/o0;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iput-object p1, p0, Landroidx/room/o;->h:LQj/o0;

    .line 48
    .line 49
    new-instance p1, Landroidx/room/o$b;

    .line 50
    .line 51
    iget-object p2, p3, Landroidx/room/j;->b:[Ljava/lang/String;

    .line 52
    .line 53
    invoke-direct {p1, p0, p2}, Landroidx/room/o$b;-><init>(Landroidx/room/o;[Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    iput-object p1, p0, Landroidx/room/o;->i:Landroidx/room/o$b;

    .line 57
    .line 58
    new-instance p1, Landroidx/room/o$a;

    .line 59
    .line 60
    invoke-direct {p1, p0}, Landroidx/room/o$a;-><init>(Landroidx/room/o;)V

    .line 61
    .line 62
    .line 63
    iput-object p1, p0, Landroidx/room/o;->j:Landroidx/room/o$a;

    .line 64
    .line 65
    new-instance p1, Landroidx/room/o$c;

    .line 66
    .line 67
    invoke-direct {p1, p0}, Landroidx/room/o$c;-><init>(Landroidx/room/o;)V

    .line 68
    .line 69
    .line 70
    iput-object p1, p0, Landroidx/room/o;->k:Landroidx/room/o$c;

    .line 71
    .line 72
    return-void
.end method
