.class public final synthetic LJ4/r3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/i4$f;


# instance fields
.field public final synthetic a:Lz3/w;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(Lz3/w;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/r3;->a:Lz3/w;

    .line 5
    .line 6
    iput-boolean p2, p0, LJ4/r3;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final g(LJ4/G2;LJ4/q2$e;I)Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object p3, p0, LJ4/r3;->a:Lz3/w;

    .line 2
    .line 3
    invoke-static {p3}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    iget-boolean p0, p0, LJ4/r3;->b:Z

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    const/4 p3, -0x1

    .line 12
    :goto_0
    move v3, p3

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget-object p3, p1, LJ4/G2;->t:LJ4/n4;

    .line 15
    .line 16
    invoke-virtual {p3}, LJ4/n4;->Z()I

    .line 17
    .line 18
    .line 19
    move-result p3

    .line 20
    goto :goto_0

    .line 21
    :goto_1
    if-eqz p0, :cond_1

    .line 22
    .line 23
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    :goto_2
    move-wide v4, v0

    .line 29
    move-object v0, p1

    .line 30
    move-object v1, p2

    .line 31
    goto :goto_3

    .line 32
    :cond_1
    iget-object p0, p1, LJ4/G2;->t:LJ4/n4;

    .line 33
    .line 34
    invoke-virtual {p0}, LJ4/n4;->getCurrentPosition()J

    .line 35
    .line 36
    .line 37
    move-result-wide v0

    .line 38
    goto :goto_2

    .line 39
    :goto_3
    invoke-virtual/range {v0 .. v5}, LJ4/G2;->x(LJ4/q2$e;LUf/l0;IJ)LZf/q;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method
