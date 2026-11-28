.class public final La2/b;
.super LZ1/d;
.source "MusicApp"


# instance fields
.field public n0:F


# virtual methods
.method public final apply()V
    .locals 5

    .line 1
    iget-object v0, p0, LZ1/d;->m0:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_5

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget-object v2, p0, LZ1/d;->k0:LZ1/f;

    .line 18
    .line 19
    invoke-virtual {v2, v1}, LZ1/f;->b(Ljava/lang/Object;)LZ1/a;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, LZ1/a;->h()V

    .line 24
    .line 25
    .line 26
    iget-object v2, p0, LZ1/a;->R:Ljava/lang/Object;

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    invoke-virtual {v1, v2}, LZ1/a;->p(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    iget-object v2, p0, LZ1/a;->S:Ljava/lang/Object;

    .line 36
    .line 37
    if-eqz v2, :cond_2

    .line 38
    .line 39
    sget-object v4, LZ1/f$b;->TOP_TO_BOTTOM:LZ1/f$b;

    .line 40
    .line 41
    iput-object v4, v1, LZ1/a;->d0:LZ1/f$b;

    .line 42
    .line 43
    iput-object v2, v1, LZ1/a;->S:Ljava/lang/Object;

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {v1, v2}, LZ1/a;->p(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :goto_1
    iget-object v2, p0, LZ1/a;->U:Ljava/lang/Object;

    .line 54
    .line 55
    if-eqz v2, :cond_3

    .line 56
    .line 57
    sget-object v3, LZ1/f$b;->BOTTOM_TO_TOP:LZ1/f$b;

    .line 58
    .line 59
    iput-object v3, v1, LZ1/a;->d0:LZ1/f$b;

    .line 60
    .line 61
    iput-object v2, v1, LZ1/a;->U:Ljava/lang/Object;

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_3
    iget-object v2, p0, LZ1/a;->V:Ljava/lang/Object;

    .line 65
    .line 66
    if-eqz v2, :cond_4

    .line 67
    .line 68
    invoke-virtual {v1, v2}, LZ1/a;->e(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_4
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-virtual {v1, v2}, LZ1/a;->e(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    :goto_2
    iget v2, p0, La2/b;->n0:F

    .line 80
    .line 81
    const/high16 v3, 0x3f000000    # 0.5f

    .line 82
    .line 83
    cmpl-float v3, v2, v3

    .line 84
    .line 85
    if-eqz v3, :cond_0

    .line 86
    .line 87
    iput v2, v1, LZ1/a;->i:F

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_5
    return-void
.end method
