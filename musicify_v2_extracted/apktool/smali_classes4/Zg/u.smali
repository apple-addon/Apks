.class public final LZg/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZg/t;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LZg/u$c;,
        LZg/u$d;
    }
.end annotation


# static fields
.field public static final e:LZg/u$c;

.field public static final f:LN2/c;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lei/e;

.field public final c:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "LZg/m;",
            ">;"
        }
    .end annotation
.end field

.field public final d:LZg/u$f;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LZg/u$c;

    .line 2
    .line 3
    invoke-direct {v0}, LZg/u$c;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LZg/u;->e:LZg/u$c;

    .line 7
    .line 8
    sget-object v0, LZg/s;->a:Ljava/lang/String;

    .line 9
    .line 10
    new-instance v1, LL2/b;

    .line 11
    .line 12
    sget-object v2, LZg/u$b;->a:LZg/u$b;

    .line 13
    .line 14
    invoke-direct {v1, v2}, LL2/b;-><init>(Loi/l;)V

    .line 15
    .line 16
    .line 17
    const/16 v2, 0xc

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    invoke-static {v0, v1, v3, v2}, LEg/b;->e(Ljava/lang/String;LL2/b;Loi/l;I)LN2/c;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sput-object v0, LZg/u;->f:LN2/c;

    .line 25
    .line 26
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lei/e;)V
    .locals 4

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LZg/u;->a:Landroid/content/Context;

    .line 10
    .line 11
    iput-object p2, p0, LZg/u;->b:Lei/e;

    .line 12
    .line 13
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, LZg/u;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 19
    .line 20
    sget-object v0, LZg/u;->e:LZg/u$c;

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    sget-object v0, LZg/u$c;->a:[Lvi/l;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    aget-object v0, v0, v1

    .line 29
    .line 30
    sget-object v1, LZg/u;->f:LN2/c;

    .line 31
    .line 32
    invoke-virtual {v1, p1, v0}, LN2/c;->a(Ljava/lang/Object;Lvi/l;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    check-cast p1, LK2/i;

    .line 37
    .line 38
    invoke-interface {p1}, LK2/i;->getData()LQj/g;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    new-instance v0, LZg/u$e;

    .line 43
    .line 44
    const/4 v1, 0x3

    .line 45
    const/4 v2, 0x0

    .line 46
    invoke-direct {v0, v1, v2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 47
    .line 48
    .line 49
    new-instance v3, LQj/z;

    .line 50
    .line 51
    invoke-direct {v3, p1, v0}, LQj/z;-><init>(LQj/g;Loi/q;)V

    .line 52
    .line 53
    .line 54
    new-instance p1, LZg/u$f;

    .line 55
    .line 56
    invoke-direct {p1, v3, p0}, LZg/u$f;-><init>(LQj/z;LZg/u;)V

    .line 57
    .line 58
    .line 59
    iput-object p1, p0, LZg/u;->d:LZg/u$f;

    .line 60
    .line 61
    invoke-static {p2}, LNj/H;->a(Lei/e;)LUj/d;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    new-instance p2, LZg/u$a;

    .line 66
    .line 67
    invoke-direct {p2, p0, v2}, LZg/u$a;-><init>(LZg/u;Lkotlin/coroutines/Continuation;)V

    .line 68
    .line 69
    .line 70
    invoke-static {p1, v2, v2, p2, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 71
    .line 72
    .line 73
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LZg/u;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LZg/m;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, LZg/m;->a:Ljava/lang/String;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method public final b(Ljava/lang/String;)V
    .locals 3

    .line 1
    const-string v0, "sessionId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LZg/u;->b:Lei/e;

    .line 7
    .line 8
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, LZg/u$g;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-direct {v1, p0, p1, v2}, LZg/u$g;-><init>(LZg/u;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x3

    .line 19
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 20
    .line 21
    .line 22
    return-void
.end method
