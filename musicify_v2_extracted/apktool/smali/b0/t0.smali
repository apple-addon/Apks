.class public final synthetic Lb0/t0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lb0/U0;

.field public final synthetic b:Z

.field public final synthetic c:LE1/N;

.field public final synthetic d:LE1/L;

.field public final synthetic e:LE1/q;

.field public final synthetic f:LE1/B;

.field public final synthetic g:Lp0/p0;

.field public final synthetic h:LNj/G;

.field public final synthetic j:LY/a;


# direct methods
.method public synthetic constructor <init>(Lb0/U0;ZLE1/N;LE1/L;LE1/q;LE1/B;Lp0/p0;LNj/G;LY/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/t0;->a:Lb0/U0;

    .line 5
    .line 6
    iput-boolean p2, p0, Lb0/t0;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lb0/t0;->c:LE1/N;

    .line 9
    .line 10
    iput-object p4, p0, Lb0/t0;->d:LE1/L;

    .line 11
    .line 12
    iput-object p5, p0, Lb0/t0;->e:LE1/q;

    .line 13
    .line 14
    iput-object p6, p0, Lb0/t0;->f:LE1/B;

    .line 15
    .line 16
    iput-object p7, p0, Lb0/t0;->g:Lp0/p0;

    .line 17
    .line 18
    iput-object p8, p0, Lb0/t0;->h:LNj/G;

    .line 19
    .line 20
    iput-object p9, p0, Lb0/t0;->j:LY/a;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, LT0/G;

    .line 2
    .line 3
    iget-object v3, p0, Lb0/t0;->a:Lb0/U0;

    .line 4
    .line 5
    invoke-virtual {v3}, Lb0/U0;->b()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-interface {p1}, LT0/G;->a()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    invoke-interface {p1}, LT0/G;->a()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object v1, v3, Lb0/U0;->f:Lz0/C0;

    .line 27
    .line 28
    invoke-virtual {v1, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v3}, Lb0/U0;->b()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    iget-object v2, p0, Lb0/t0;->d:LE1/L;

    .line 36
    .line 37
    iget-object v5, p0, Lb0/t0;->f:LE1/B;

    .line 38
    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    iget-boolean v0, p0, Lb0/t0;->b:Z

    .line 42
    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    iget-object v0, p0, Lb0/t0;->c:LE1/N;

    .line 46
    .line 47
    iget-object v1, p0, Lb0/t0;->e:LE1/q;

    .line 48
    .line 49
    invoke-static {v0, v3, v2, v1, v5}, Lb0/B0;->g(LE1/N;Lb0/U0;LE1/L;LE1/q;LE1/B;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    invoke-static {v3}, Lb0/B0;->e(Lb0/U0;)V

    .line 54
    .line 55
    .line 56
    :goto_0
    invoke-interface {p1}, LT0/G;->a()Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    const/4 v7, 0x0

    .line 61
    if-eqz v0, :cond_2

    .line 62
    .line 63
    invoke-virtual {v3}, Lb0/U0;->d()Lb0/O1;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    if-eqz v4, :cond_2

    .line 68
    .line 69
    new-instance v0, Lb0/x0;

    .line 70
    .line 71
    const/4 v6, 0x0

    .line 72
    iget-object v1, p0, Lb0/t0;->j:LY/a;

    .line 73
    .line 74
    invoke-direct/range {v0 .. v6}, Lb0/x0;-><init>(LY/a;LE1/L;Lb0/U0;Lb0/O1;LE1/B;Lkotlin/coroutines/Continuation;)V

    .line 75
    .line 76
    .line 77
    const/4 v1, 0x3

    .line 78
    iget-object v2, p0, Lb0/t0;->h:LNj/G;

    .line 79
    .line 80
    invoke-static {v2, v7, v7, v0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 81
    .line 82
    .line 83
    :cond_2
    invoke-interface {p1}, LT0/G;->a()Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-nez p1, :cond_3

    .line 88
    .line 89
    iget-object p0, p0, Lb0/t0;->g:Lp0/p0;

    .line 90
    .line 91
    invoke-virtual {p0, v7}, Lp0/p0;->g(LU0/c;)V

    .line 92
    .line 93
    .line 94
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 95
    .line 96
    return-object p0
.end method
