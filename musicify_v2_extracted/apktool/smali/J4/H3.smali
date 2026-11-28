.class public final synthetic LJ4/H3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/i4$f;


# instance fields
.field public final synthetic a:LUf/l0;

.field public final synthetic b:I

.field public final synthetic c:J


# direct methods
.method public synthetic constructor <init>(LUf/l0;IJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/H3;->a:LUf/l0;

    .line 5
    .line 6
    iput p2, p0, LJ4/H3;->b:I

    .line 7
    .line 8
    iput-wide p3, p0, LJ4/H3;->c:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final g(LJ4/G2;LJ4/q2$e;I)Ljava/lang/Object;
    .locals 8

    .line 1
    iget p3, p0, LJ4/H3;->b:I

    .line 2
    .line 3
    const/4 v0, -0x1

    .line 4
    if-ne p3, v0, :cond_0

    .line 5
    .line 6
    iget-object v1, p1, LJ4/G2;->t:LJ4/n4;

    .line 7
    .line 8
    invoke-virtual {v1}, LJ4/n4;->Z()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    move v5, v1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v5, p3

    .line 15
    :goto_0
    if-ne p3, v0, :cond_1

    .line 16
    .line 17
    iget-object p3, p1, LJ4/G2;->t:LJ4/n4;

    .line 18
    .line 19
    invoke-virtual {p3}, LJ4/n4;->getCurrentPosition()J

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    :goto_1
    move-wide v6, v0

    .line 24
    goto :goto_2

    .line 25
    :cond_1
    iget-wide v0, p0, LJ4/H3;->c:J

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :goto_2
    iget-object v4, p0, LJ4/H3;->a:LUf/l0;

    .line 29
    .line 30
    move-object v2, p1

    .line 31
    move-object v3, p2

    .line 32
    invoke-virtual/range {v2 .. v7}, LJ4/G2;->x(LJ4/q2$e;LUf/l0;IJ)LZf/q;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method
