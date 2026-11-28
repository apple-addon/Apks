.class public final Lcom/apple/android/music/player2/d0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/a0;


# instance fields
.field public final synthetic a:Lz0/t0;

.field public final synthetic b:LU1/F;

.field public final synthetic c:LU1/x;


# direct methods
.method public constructor <init>(Lz0/t0;LU1/F;LU1/x;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player2/d0;->a:Lz0/t0;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player2/d0;->b:LU1/F;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player2/d0;->c:LU1/x;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final h(Lm1/d0;Ljava/util/List;J)Lm1/b0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/d0;",
            "Ljava/util/List<",
            "+",
            "Lm1/Z;",
            ">;J)",
            "Lm1/b0;"
        }
    .end annotation

    .line 1
    new-instance v6, Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-direct {v6}, Ljava/util/LinkedHashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/player2/d0;->a:Lz0/t0;

    .line 7
    .line 8
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    invoke-interface {p1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    iget-object v4, p0, Lcom/apple/android/music/player2/d0;->c:LU1/x;

    .line 16
    .line 17
    iget-object v0, p0, Lcom/apple/android/music/player2/d0;->b:LU1/F;

    .line 18
    .line 19
    move-object v5, p2

    .line 20
    move-wide v1, p3

    .line 21
    invoke-virtual/range {v0 .. v6}, LU1/F;->f(JLO1/n;LU1/p;Ljava/util/List;Ljava/util/LinkedHashMap;)J

    .line 22
    .line 23
    .line 24
    move-result-wide p2

    .line 25
    const/16 p4, 0x20

    .line 26
    .line 27
    shr-long v0, p2, p4

    .line 28
    .line 29
    long-to-int p4, v0

    .line 30
    const-wide v0, 0xffffffffL

    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    and-long/2addr p2, v0

    .line 36
    long-to-int p2, p2

    .line 37
    new-instance p3, Lcom/apple/android/music/player2/d0$a;

    .line 38
    .line 39
    iget-object p0, p0, Lcom/apple/android/music/player2/d0;->b:LU1/F;

    .line 40
    .line 41
    invoke-direct {p3, p0, v5, v6}, Lcom/apple/android/music/player2/d0$a;-><init>(LU1/F;Ljava/util/List;Ljava/util/LinkedHashMap;)V

    .line 42
    .line 43
    .line 44
    sget-object p0, Lbi/y;->a:Lbi/y;

    .line 45
    .line 46
    invoke-interface {p1, p4, p2, p0, p3}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0
.end method
