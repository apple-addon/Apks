.class public final LK2/g0;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:LNj/G;

.field public final b:LK2/H;

.field public final c:LPj/c;

.field public final d:LE1/S;


# direct methods
.method public constructor <init>(LNj/G;LK2/F;LK2/G;LK2/H;)V
    .locals 2

    .line 1
    const-string v0, "onUndeliveredElement"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LK2/g0;->a:LNj/G;

    .line 10
    .line 11
    iput-object p4, p0, LK2/g0;->b:LK2/H;

    .line 12
    .line 13
    const/4 p4, 0x6

    .line 14
    const v0, 0x7fffffff

    .line 15
    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-static {v0, p4, v1}, LPj/k;->a(IILPj/a;)LPj/c;

    .line 19
    .line 20
    .line 21
    move-result-object p4

    .line 22
    iput-object p4, p0, LK2/g0;->c:LPj/c;

    .line 23
    .line 24
    new-instance p4, LE1/S;

    .line 25
    .line 26
    invoke-direct {p4}, LE1/S;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p4, p0, LK2/g0;->d:LE1/S;

    .line 30
    .line 31
    invoke-interface {p1}, LNj/G;->getCoroutineContext()Lei/e;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    sget-object p4, LNj/r0$a;->a:LNj/r0$a;

    .line 36
    .line 37
    invoke-interface {p1, p4}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    check-cast p1, LNj/r0;

    .line 42
    .line 43
    if-eqz p1, :cond_0

    .line 44
    .line 45
    new-instance p4, LK2/e0;

    .line 46
    .line 47
    invoke-direct {p4, p2, p0, p3}, LK2/e0;-><init>(LK2/F;LK2/g0;LK2/G;)V

    .line 48
    .line 49
    .line 50
    invoke-interface {p1, p4}, LNj/r0;->G(Loi/l;)LNj/a0;

    .line 51
    .line 52
    .line 53
    :cond_0
    return-void
.end method
