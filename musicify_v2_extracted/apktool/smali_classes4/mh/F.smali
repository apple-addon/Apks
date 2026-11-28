.class public final Lmh/F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lmh/a;


# instance fields
.field public final a:Lmh/k;

.field public b:LV0/b0;


# direct methods
.method public constructor <init>(Lmh/k;)V
    .locals 1

    .line 1
    const-string v0, "node"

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
    iput-object p1, p0, Lmh/F;->a:Lmh/k;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(LX0/c;)V
    .locals 11

    .line 1
    new-instance v0, Lcom/apple/android/music/library3/O;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/library3/O;-><init>(Lmh/F;)V

    .line 4
    .line 5
    .line 6
    iget-object v2, p0, Lmh/F;->a:Lmh/k;

    .line 7
    .line 8
    invoke-static {v2}, Lmh/m;->a(Lmh/k;)F

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    invoke-static {v2}, Lmh/m;->i(Lmh/k;)Z

    .line 13
    .line 14
    .line 15
    move-result v9

    .line 16
    sget-object p0, Lp1/o0;->g:Lz0/E1;

    .line 17
    .line 18
    invoke-static {v2, p0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, LV0/I;

    .line 23
    .line 24
    iget-wide v4, v2, Lmh/k;->a0:J

    .line 25
    .line 26
    iget-wide v6, v2, Lmh/k;->b0:J

    .line 27
    .line 28
    move-object v1, p1

    .line 29
    invoke-static/range {v1 .. v7}, Lmh/d;->a(LX0/c;Lmh/k;FJJ)LY0/e;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-eqz p1, :cond_0

    .line 34
    .line 35
    invoke-virtual {p1, v9}, LY0/e;->i(Z)V

    .line 36
    .line 37
    .line 38
    iget-wide v4, v2, Lmh/k;->b0:J

    .line 39
    .line 40
    const-wide v6, -0x7fffffff80000000L    # -1.0609978955E-314

    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    xor-long v5, v4, v6

    .line 46
    .line 47
    invoke-interface {v1}, LX0/e;->c()J

    .line 48
    .line 49
    .line 50
    move-result-wide v7

    .line 51
    invoke-static {v7, v8, v3}, LU0/f;->f(JF)J

    .line 52
    .line 53
    .line 54
    move-result-wide v7

    .line 55
    new-instance v10, LAa/i;

    .line 56
    .line 57
    const/4 v2, 0x5

    .line 58
    invoke-direct {v10, v0, v2, p1}, LAa/i;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    move-object v4, v1

    .line 62
    invoke-static/range {v4 .. v10}, Lmh/d;->b(LX0/e;JJZLoi/l;)V

    .line 63
    .line 64
    .line 65
    invoke-interface {p0, p1}, LV0/I;->a(LY0/e;)V

    .line 66
    .line 67
    .line 68
    :cond_0
    return-void
.end method

.method public final b()V
    .locals 0

    .line 1
    return-void
.end method
