.class public abstract LU/B;
.super LI/Q0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LI/Q0;"
    }
.end annotation


# instance fields
.field public final b:LU/m;

.field public final c:LW/X;

.field public final d:J


# direct methods
.method public constructor <init>(JZLU/m;LW/X;)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, LI/Q0;-><init>(I)V

    .line 3
    .line 4
    .line 5
    iput-object p4, p0, LU/B;->b:LU/m;

    .line 6
    .line 7
    iput-object p5, p0, LU/B;->c:LW/X;

    .line 8
    .line 9
    const p4, 0x7fffffff

    .line 10
    .line 11
    .line 12
    if-eqz p3, :cond_0

    .line 13
    .line 14
    invoke-static {p1, p2}, LO1/a;->h(J)I

    .line 15
    .line 16
    .line 17
    move-result p5

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move p5, p4

    .line 20
    :goto_0
    if-nez p3, :cond_1

    .line 21
    .line 22
    invoke-static {p1, p2}, LO1/a;->g(J)I

    .line 23
    .line 24
    .line 25
    move-result p4

    .line 26
    :cond_1
    const/4 p1, 0x5

    .line 27
    invoke-static {p5, p4, p1}, LO1/b;->b(III)J

    .line 28
    .line 29
    .line 30
    move-result-wide p1

    .line 31
    iput-wide p1, p0, LU/B;->d:J

    .line 32
    .line 33
    return-void
.end method

.method public static F(LU/t;I)LU/A;
    .locals 8

    .line 1
    iget-object v0, p0, LU/B;->b:LU/m;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LW/L;->f(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    invoke-interface {v0, p1}, LW/L;->d(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v4

    .line 11
    iget-object v0, p0, LU/B;->c:LW/X;

    .line 12
    .line 13
    iget-wide v6, p0, LU/B;->d:J

    .line 14
    .line 15
    invoke-virtual {p0, v0, p1, v6, v7}, LI/Q0;->u(LW/X;IJ)Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    move-object v1, p0

    .line 20
    move v2, p1

    .line 21
    invoke-virtual/range {v1 .. v7}, LU/t;->C(ILjava/lang/Object;Ljava/lang/Object;Ljava/util/List;J)LU/A;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method


# virtual methods
.method public abstract C(ILjava/lang/Object;Ljava/lang/Object;Ljava/util/List;J)LU/A;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Ljava/util/List<",
            "+",
            "Lm1/y0;",
            ">;J)",
            "LU/A;"
        }
    .end annotation
.end method

.method public final s(IIJI)LW/Y;
    .locals 7

    .line 1
    iget-object p2, p0, LU/B;->b:LU/m;

    .line 2
    .line 3
    invoke-interface {p2, p1}, LW/L;->f(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    invoke-interface {p2, p1}, LW/L;->d(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    iget-object p2, p0, LU/B;->c:LW/X;

    .line 12
    .line 13
    invoke-virtual {p0, p2, p1, p3, p4}, LI/Q0;->u(LW/X;IJ)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    move-object v0, p0

    .line 18
    move v1, p1

    .line 19
    move-wide v5, p3

    .line 20
    invoke-virtual/range {v0 .. v6}, LU/B;->C(ILjava/lang/Object;Ljava/lang/Object;Ljava/util/List;J)LU/A;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method
