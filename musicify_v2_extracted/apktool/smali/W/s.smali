.class public final LW/s;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final s:J

.field public static final synthetic t:I


# instance fields
.field public final a:LNj/G;

.field public final b:LV0/I;

.field public final c:LN5/P;

.field public d:LI/l0;

.field public e:LI/l0;

.field public f:LI/l0;

.field public g:Z

.field public final h:Lz0/C0;

.field public final i:Lz0/C0;

.field public final j:Lz0/C0;

.field public final k:Lz0/C0;

.field public l:J

.field public m:J

.field public n:LY0/e;

.field public final o:LI/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/c<",
            "LO1/j;",
            "LI/p;",
            ">;"
        }
    .end annotation
.end field

.field public final p:LI/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/c<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;"
        }
    .end annotation
.end field

.field public final q:Lz0/C0;

.field public r:J


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    const v0, 0x7fffffff

    .line 2
    .line 3
    .line 4
    int-to-long v0, v0

    .line 5
    const/16 v2, 0x20

    .line 6
    .line 7
    shl-long v2, v0, v2

    .line 8
    .line 9
    const-wide v4, 0xffffffffL

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    and-long/2addr v0, v4

    .line 15
    or-long/2addr v0, v2

    .line 16
    sput-wide v0, LW/s;->s:J

    .line 17
    .line 18
    return-void
.end method

.method public constructor <init>(LNj/G;LV0/I;LN5/P;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LW/s;->a:LNj/G;

    .line 5
    .line 6
    iput-object p2, p0, LW/s;->b:LV0/I;

    .line 7
    .line 8
    iput-object p3, p0, LW/s;->c:LN5/P;

    .line 9
    .line 10
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 11
    .line 12
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 13
    .line 14
    .line 15
    move-result-object p3

    .line 16
    iput-object p3, p0, LW/s;->h:Lz0/C0;

    .line 17
    .line 18
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 19
    .line 20
    .line 21
    move-result-object p3

    .line 22
    iput-object p3, p0, LW/s;->i:Lz0/C0;

    .line 23
    .line 24
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    iput-object p3, p0, LW/s;->j:Lz0/C0;

    .line 29
    .line 30
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, LW/s;->k:Lz0/C0;

    .line 35
    .line 36
    sget-wide v0, LW/s;->s:J

    .line 37
    .line 38
    iput-wide v0, p0, LW/s;->l:J

    .line 39
    .line 40
    const-wide/16 v2, 0x0

    .line 41
    .line 42
    iput-wide v2, p0, LW/s;->m:J

    .line 43
    .line 44
    const/4 p1, 0x0

    .line 45
    if-eqz p2, :cond_0

    .line 46
    .line 47
    invoke-interface {p2}, LV0/I;->c()LY0/e;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    move-object p2, p1

    .line 53
    :goto_0
    iput-object p2, p0, LW/s;->n:LY0/e;

    .line 54
    .line 55
    new-instance p2, LI/c;

    .line 56
    .line 57
    new-instance p3, LO1/j;

    .line 58
    .line 59
    invoke-direct {p3, v2, v3}, LO1/j;-><init>(J)V

    .line 60
    .line 61
    .line 62
    sget-object v4, LI/i1;->g:LI/T0;

    .line 63
    .line 64
    const/16 v5, 0xc

    .line 65
    .line 66
    invoke-direct {p2, p3, v4, p1, v5}, LI/c;-><init>(Ljava/lang/Object;LI/S0;Ljava/lang/Object;I)V

    .line 67
    .line 68
    .line 69
    iput-object p2, p0, LW/s;->o:LI/c;

    .line 70
    .line 71
    new-instance p2, LI/c;

    .line 72
    .line 73
    const/high16 p3, 0x3f800000    # 1.0f

    .line 74
    .line 75
    invoke-static {p3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 76
    .line 77
    .line 78
    move-result-object p3

    .line 79
    sget-object v4, LI/i1;->a:LI/T0;

    .line 80
    .line 81
    invoke-direct {p2, p3, v4, p1, v5}, LI/c;-><init>(Ljava/lang/Object;LI/S0;Ljava/lang/Object;I)V

    .line 82
    .line 83
    .line 84
    iput-object p2, p0, LW/s;->p:LI/c;

    .line 85
    .line 86
    new-instance p1, LO1/j;

    .line 87
    .line 88
    invoke-direct {p1, v2, v3}, LO1/j;-><init>(J)V

    .line 89
    .line 90
    .line 91
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    iput-object p1, p0, LW/s;->q:Lz0/C0;

    .line 96
    .line 97
    iput-wide v0, p0, LW/s;->r:J

    .line 98
    .line 99
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 9

    .line 1
    iget-object v4, p0, LW/s;->n:LY0/e;

    .line 2
    .line 3
    iget-object v3, p0, LW/s;->d:LI/l0;

    .line 4
    .line 5
    iget-object v0, p0, LW/s;->i:Lz0/C0;

    .line 6
    .line 7
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/Boolean;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iget-object v6, p0, LW/s;->a:LNj/G;

    .line 18
    .line 19
    const/4 v7, 0x3

    .line 20
    const/4 v8, 0x0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    if-nez v4, :cond_1

    .line 26
    .line 27
    :cond_0
    move-object v2, p0

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v0, 0x1

    .line 30
    invoke-virtual {p0, v0}, LW/s;->d(Z)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, LW/s;->b()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    xor-int/lit8 v1, v0, 0x1

    .line 38
    .line 39
    if-nez v0, :cond_2

    .line 40
    .line 41
    const/4 v0, 0x0

    .line 42
    invoke-virtual {v4, v0}, LY0/e;->h(F)V

    .line 43
    .line 44
    .line 45
    :cond_2
    new-instance v0, LW/s$b;

    .line 46
    .line 47
    const/4 v5, 0x0

    .line 48
    move-object v2, p0

    .line 49
    invoke-direct/range {v0 .. v5}, LW/s$b;-><init>(ZLW/s;LI/l0;LY0/e;Lkotlin/coroutines/Continuation;)V

    .line 50
    .line 51
    .line 52
    invoke-static {v6, v8, v8, v0, v7}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :goto_0
    invoke-virtual {v2}, LW/s;->b()Z

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    if-eqz p0, :cond_4

    .line 61
    .line 62
    if-eqz v4, :cond_3

    .line 63
    .line 64
    const/high16 p0, 0x3f800000    # 1.0f

    .line 65
    .line 66
    invoke-virtual {v4, p0}, LY0/e;->h(F)V

    .line 67
    .line 68
    .line 69
    :cond_3
    new-instance p0, LW/s$a;

    .line 70
    .line 71
    invoke-direct {p0, v2, v8}, LW/s$a;-><init>(LW/s;Lkotlin/coroutines/Continuation;)V

    .line 72
    .line 73
    .line 74
    invoke-static {v6, v8, v8, p0, v7}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 75
    .line 76
    .line 77
    :cond_4
    return-void
.end method

.method public final b()Z
    .locals 0

    .line 1
    iget-object p0, p0, LW/s;->j:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final c()V
    .locals 5

    .line 1
    iget-object v0, p0, LW/s;->h:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iget-object v1, p0, LW/s;->a:LNj/G;

    .line 14
    .line 15
    const/4 v2, 0x3

    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v4, 0x0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0, v4}, LW/s;->f(Z)V

    .line 21
    .line 22
    .line 23
    new-instance v0, LW/s$c;

    .line 24
    .line 25
    invoke-direct {v0, p0, v3}, LW/s$c;-><init>(LW/s;Lkotlin/coroutines/Continuation;)V

    .line 26
    .line 27
    .line 28
    invoke-static {v1, v3, v3, v0, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 29
    .line 30
    .line 31
    :cond_0
    iget-object v0, p0, LW/s;->i:Lz0/C0;

    .line 32
    .line 33
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Ljava/lang/Boolean;

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    invoke-virtual {p0, v4}, LW/s;->d(Z)V

    .line 46
    .line 47
    .line 48
    new-instance v0, LW/s$d;

    .line 49
    .line 50
    invoke-direct {v0, p0, v3}, LW/s$d;-><init>(LW/s;Lkotlin/coroutines/Continuation;)V

    .line 51
    .line 52
    .line 53
    invoke-static {v1, v3, v3, v0, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 54
    .line 55
    .line 56
    :cond_1
    invoke-virtual {p0}, LW/s;->b()Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_2

    .line 61
    .line 62
    invoke-virtual {p0, v4}, LW/s;->e(Z)V

    .line 63
    .line 64
    .line 65
    new-instance v0, LW/s$e;

    .line 66
    .line 67
    invoke-direct {v0, p0, v3}, LW/s$e;-><init>(LW/s;Lkotlin/coroutines/Continuation;)V

    .line 68
    .line 69
    .line 70
    invoke-static {v1, v3, v3, v0, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 71
    .line 72
    .line 73
    :cond_2
    iput-boolean v4, p0, LW/s;->g:Z

    .line 74
    .line 75
    const-wide/16 v0, 0x0

    .line 76
    .line 77
    invoke-virtual {p0, v0, v1}, LW/s;->g(J)V

    .line 78
    .line 79
    .line 80
    sget-wide v0, LW/s;->s:J

    .line 81
    .line 82
    iput-wide v0, p0, LW/s;->l:J

    .line 83
    .line 84
    iget-object v0, p0, LW/s;->n:LY0/e;

    .line 85
    .line 86
    if-eqz v0, :cond_3

    .line 87
    .line 88
    iget-object v1, p0, LW/s;->b:LV0/I;

    .line 89
    .line 90
    if-eqz v1, :cond_3

    .line 91
    .line 92
    invoke-interface {v1, v0}, LV0/I;->a(LY0/e;)V

    .line 93
    .line 94
    .line 95
    :cond_3
    iput-object v3, p0, LW/s;->n:LY0/e;

    .line 96
    .line 97
    iput-object v3, p0, LW/s;->d:LI/l0;

    .line 98
    .line 99
    iput-object v3, p0, LW/s;->f:LI/l0;

    .line 100
    .line 101
    iput-object v3, p0, LW/s;->e:LI/l0;

    .line 102
    .line 103
    return-void
.end method

.method public final d(Z)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p0, p0, LW/s;->i:Lz0/C0;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final e(Z)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p0, p0, LW/s;->j:Lz0/C0;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final f(Z)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p0, p0, LW/s;->h:Lz0/C0;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final g(J)V
    .locals 1

    .line 1
    new-instance v0, LO1/j;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, LO1/j;-><init>(J)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LW/s;->q:Lz0/C0;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
