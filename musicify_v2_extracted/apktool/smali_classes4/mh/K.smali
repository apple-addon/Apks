.class public final synthetic Lmh/K;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lmh/M;

.field public final synthetic b:LX0/c;

.field public final synthetic c:J

.field public final synthetic d:Lkotlin/jvm/internal/C;

.field public final synthetic e:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Lmh/M;LX0/c;JLkotlin/jvm/internal/C;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lmh/K;->a:Lmh/M;

    .line 5
    .line 6
    iput-object p2, p0, Lmh/K;->b:LX0/c;

    .line 7
    .line 8
    iput-wide p3, p0, Lmh/K;->c:J

    .line 9
    .line 10
    iput-object p5, p0, Lmh/K;->d:Lkotlin/jvm/internal/C;

    .line 11
    .line 12
    iput-object p6, p0, Lmh/K;->e:Landroid/content/Context;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p1, LY0/e;

    .line 2
    .line 3
    const-string v0, "layer"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v5, p0, Lmh/K;->a:Lmh/M;

    .line 9
    .line 10
    iget-object v0, v5, Lmh/M;->a:Lmh/k;

    .line 11
    .line 12
    iget v0, v0, Lmh/k;->h0:F

    .line 13
    .line 14
    invoke-virtual {p1, v0}, LY0/e;->h(F)V

    .line 15
    .line 16
    .line 17
    iget-object v0, v5, Lmh/M;->a:Lmh/k;

    .line 18
    .line 19
    invoke-static {v0}, Lmh/m;->i(Lmh/k;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    invoke-virtual {p1, v1}, LY0/e;->i(Z)V

    .line 24
    .line 25
    .line 26
    iget-object v0, v0, Lmh/k;->i0:Lmh/q$a;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-static {v0}, Lmh/f;->a(Lmh/q;)LV0/v;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-nez v0, :cond_0

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_0
    :goto_0
    move-object v6, v0

    .line 38
    goto :goto_2

    .line 39
    :cond_1
    :goto_1
    const/4 v0, 0x0

    .line 40
    goto :goto_0

    .line 41
    :goto_2
    if-eqz v6, :cond_3

    .line 42
    .line 43
    iget-object v0, p1, LY0/e;->a:LY0/h;

    .line 44
    .line 45
    iget v1, v0, LY0/h;->y:I

    .line 46
    .line 47
    const/4 v2, 0x1

    .line 48
    if-ne v1, v2, :cond_2

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_2
    iput v2, v0, LY0/h;->y:I

    .line 52
    .line 53
    invoke-virtual {v0}, LY0/h;->f()V

    .line 54
    .line 55
    .line 56
    :cond_3
    :goto_3
    iget-object v0, p0, Lmh/K;->b:LX0/c;

    .line 57
    .line 58
    invoke-interface {v0}, LX0/e;->c()J

    .line 59
    .line 60
    .line 61
    move-result-wide v1

    .line 62
    invoke-static {v1, v2}, LO1/m;->b(J)J

    .line 63
    .line 64
    .line 65
    move-result-wide v8

    .line 66
    new-instance v1, Lmh/L;

    .line 67
    .line 68
    iget-object v4, p0, Lmh/K;->d:Lkotlin/jvm/internal/C;

    .line 69
    .line 70
    iget-object v7, p0, Lmh/K;->e:Landroid/content/Context;

    .line 71
    .line 72
    iget-wide v2, p0, Lmh/K;->c:J

    .line 73
    .line 74
    invoke-direct/range {v1 .. v7}, Lmh/L;-><init>(JLkotlin/jvm/internal/C;Lmh/M;LV0/v;Landroid/content/Context;)V

    .line 75
    .line 76
    .line 77
    invoke-interface {v0, v8, v9, p1, v1}, LX0/e;->h1(JLY0/e;Loi/l;)V

    .line 78
    .line 79
    .line 80
    invoke-static {v0, p1}, LY0/g;->a(LX0/e;LY0/e;)V

    .line 81
    .line 82
    .line 83
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 84
    .line 85
    return-object p0
.end method
