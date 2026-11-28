.class public final LCk/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LCk/q;


# instance fields
.field public final a:LCk/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LCk/K<",
            "*>;"
        }
    .end annotation
.end field

.field public final b:Ljava/lang/Object;

.field public final c:LCk/w;


# direct methods
.method public constructor <init>(LCk/K;Ljava/lang/Object;LCk/w;)V
    .locals 1

    .line 1
    const-string v0, "reorderableLazyCollectionState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "key"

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
    iput-object p1, p0, LCk/t;->a:LCk/K;

    .line 15
    .line 16
    iput-object p2, p0, LCk/t;->b:Ljava/lang/Object;

    .line 17
    .line 18
    iput-object p3, p0, LCk/t;->c:LCk/w;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final a(LO0/i;ZLQ/k;Loi/l;Loi/a;LCk/c;)LO0/i;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "Z",
            "LQ/k;",
            "Loi/l<",
            "-",
            "LU0/c;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "LCk/c;",
            ")",
            "LO0/i;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onDragStarted"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "onDragStopped"

    .line 12
    .line 13
    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v1, LCk/t$a;

    .line 17
    .line 18
    move-object v2, p0

    .line 19
    move v3, p2

    .line 20
    move-object v4, p3

    .line 21
    move-object v6, p4

    .line 22
    move-object v7, p5

    .line 23
    move-object v5, p6

    .line 24
    invoke-direct/range {v1 .. v7}, LCk/t$a;-><init>(LCk/t;ZLQ/k;LCk/c;Loi/l;Loi/a;)V

    .line 25
    .line 26
    .line 27
    sget-object p0, Lp1/G0;->a:Lp1/G0$a;

    .line 28
    .line 29
    invoke-static {p1, p0, v1}, LO0/h;->a(LO0/i;Lp1/G0$a;Loi/q;)LO0/i;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method public final b(LO0/i;Loi/l;Loi/a;)LO0/i;
    .locals 8

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onDragStarted"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "onDragStopped"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object v7, LCk/c$a;->a:LCk/c$a;

    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    const/4 v4, 0x0

    .line 20
    move-object v1, p0

    .line 21
    move-object v2, p1

    .line 22
    move-object v5, p2

    .line 23
    move-object v6, p3

    .line 24
    invoke-virtual/range {v1 .. v7}, LCk/t;->a(LO0/i;ZLQ/k;Loi/l;Loi/a;LCk/c;)LO0/i;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method
