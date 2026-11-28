.class public final Lb1/n;
.super LZ0/c;
.source "MusicApp"


# instance fields
.field public final f:Lz0/C0;

.field public final g:Lz0/C0;

.field public final h:Lb1/j;

.field public final j:Lz0/C0;

.field public k:F

.field public l:LV0/z;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    new-instance v0, Lb1/c;

    invoke-direct {v0}, Lb1/c;-><init>()V

    invoke-direct {p0, v0}, Lb1/n;-><init>(Lb1/c;)V

    return-void
.end method

.method public constructor <init>(Lb1/c;)V
    .locals 3

    .line 2
    invoke-direct {p0}, LZ0/c;-><init>()V

    .line 3
    new-instance v0, LU0/f;

    const-wide/16 v1, 0x0

    invoke-direct {v0, v1, v2}, LU0/f;-><init>(J)V

    .line 4
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object v0

    iput-object v0, p0, Lb1/n;->f:Lz0/C0;

    .line 5
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object v0

    iput-object v0, p0, Lb1/n;->g:Lz0/C0;

    .line 6
    new-instance v0, Lb1/j;

    invoke-direct {v0, p1}, Lb1/j;-><init>(Lb1/c;)V

    .line 7
    new-instance p1, Lb1/n$a;

    invoke-direct {p1, p0}, Lb1/n$a;-><init>(Lb1/n;)V

    .line 8
    iput-object p1, v0, Lb1/j;->f:Lkotlin/jvm/internal/n;

    .line 9
    iput-object v0, p0, Lb1/n;->h:Lb1/j;

    .line 10
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    sget-object v0, Lz0/v0;->a:Lz0/v0;

    .line 11
    new-instance v1, Lz0/C0;

    .line 12
    invoke-direct {v1, p1, v0}, Lz0/s1;-><init>(Ljava/lang/Object;Lz0/t1;)V

    .line 13
    iput-object v1, p0, Lb1/n;->j:Lz0/C0;

    const/high16 p1, 0x3f800000    # 1.0f

    .line 14
    iput p1, p0, Lb1/n;->k:F

    return-void
.end method


# virtual methods
.method public final a(F)Z
    .locals 0

    .line 1
    iput p1, p0, Lb1/n;->k:F

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0
.end method

.method public final b(LV0/z;)Z
    .locals 0

    .line 1
    iput-object p1, p0, Lb1/n;->l:LV0/z;

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0
.end method

.method public final h()J
    .locals 2

    .line 1
    iget-object p0, p0, Lb1/n;->f:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LU0/f;

    .line 8
    .line 9
    iget-wide v0, p0, LU0/f;->a:J

    .line 10
    .line 11
    return-wide v0
.end method

.method public final i(LX0/e;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lb1/n;->l:LV0/z;

    .line 2
    .line 3
    iget-object v1, p0, Lb1/n;->h:Lb1/j;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, v1, Lb1/j;->g:Lz0/C0;

    .line 8
    .line 9
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, LV0/z;

    .line 14
    .line 15
    :cond_0
    iget-object v2, p0, Lb1/n;->g:Lz0/C0;

    .line 16
    .line 17
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Ljava/lang/Boolean;

    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    invoke-interface {p1}, LX0/e;->getLayoutDirection()LO1/n;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    sget-object v3, LO1/n;->Rtl:LO1/n;

    .line 34
    .line 35
    if-ne v2, v3, :cond_1

    .line 36
    .line 37
    invoke-interface {p1}, LX0/e;->t()J

    .line 38
    .line 39
    .line 40
    move-result-wide v2

    .line 41
    invoke-interface {p1}, LX0/e;->E1()LX0/a$b;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    invoke-virtual {v4}, LX0/a$b;->d()J

    .line 46
    .line 47
    .line 48
    move-result-wide v5

    .line 49
    invoke-virtual {v4}, LX0/a$b;->a()LV0/x;

    .line 50
    .line 51
    .line 52
    move-result-object v7

    .line 53
    invoke-interface {v7}, LV0/x;->save()V

    .line 54
    .line 55
    .line 56
    :try_start_0
    iget-object v7, v4, LX0/a$b;->a:LX0/b;

    .line 57
    .line 58
    const/high16 v8, -0x40800000    # -1.0f

    .line 59
    .line 60
    const/high16 v9, 0x3f800000    # 1.0f

    .line 61
    .line 62
    invoke-virtual {v7, v8, v9, v2, v3}, LX0/b;->b(FFJ)V

    .line 63
    .line 64
    .line 65
    iget v2, p0, Lb1/n;->k:F

    .line 66
    .line 67
    invoke-virtual {v1, p1, v2, v0}, Lb1/j;->e(LX0/e;FLV0/z;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 68
    .line 69
    .line 70
    invoke-static {v4, v5, v6}, LH/a;->i(LX0/a$b;J)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :catchall_0
    move-exception p0

    .line 75
    invoke-static {v4, v5, v6}, LH/a;->i(LX0/a$b;J)V

    .line 76
    .line 77
    .line 78
    throw p0

    .line 79
    :cond_1
    iget v2, p0, Lb1/n;->k:F

    .line 80
    .line 81
    invoke-virtual {v1, p1, v2, v0}, Lb1/j;->e(LX0/e;FLV0/z;)V

    .line 82
    .line 83
    .line 84
    :goto_0
    iget-object p0, p0, Lb1/n;->j:Lz0/C0;

    .line 85
    .line 86
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 90
    .line 91
    return-void
.end method
