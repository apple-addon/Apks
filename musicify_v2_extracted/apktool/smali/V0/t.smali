.class public final LV0/t;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/B;
.implements Lo1/G0;


# instance fields
.field public L:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "LV0/M;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "LV0/M;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LO0/i$c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LV0/t;->L:Loi/l;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final I0(Lw1/L;)V
    .locals 4

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-static {p0, v0}, Lo1/k;->e(Lo1/j;I)Lo1/d0;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    iget-boolean v1, v0, Lo1/d0;->k0:Z

    .line 7
    .line 8
    if-nez v1, :cond_2

    .line 9
    .line 10
    sget-object v1, LV0/L;->a:LV0/c0;

    .line 11
    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    new-instance v1, LV0/c0;

    .line 15
    .line 16
    invoke-direct {v1}, LV0/c0;-><init>()V

    .line 17
    .line 18
    .line 19
    sput-object v1, LV0/L;->a:LV0/c0;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {v1}, LV0/c0;->b()V

    .line 23
    .line 24
    .line 25
    :goto_0
    sget-object v1, LV0/L;->a:LV0/c0;

    .line 26
    .line 27
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget-object v2, v0, Lo1/d0;->M:Lo1/E;

    .line 31
    .line 32
    iget-object v2, v2, Lo1/E;->b0:LO1/c;

    .line 33
    .line 34
    iput-object v2, v1, LV0/c0;->U:LO1/c;

    .line 35
    .line 36
    iget-wide v2, v0, Lm1/y0;->c:J

    .line 37
    .line 38
    invoke-static {v2, v3}, LO1/m;->c(J)J

    .line 39
    .line 40
    .line 41
    move-result-wide v2

    .line 42
    iput-wide v2, v1, LV0/c0;->T:J

    .line 43
    .line 44
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-eqz v0, :cond_1

    .line 49
    .line 50
    invoke-virtual {v0}, LM0/g;->e()Loi/l;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    goto :goto_1

    .line 55
    :cond_1
    const/4 v2, 0x0

    .line 56
    :goto_1
    invoke-static {v0}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    :try_start_0
    iget-object p0, p0, LV0/t;->L:Loi/l;

    .line 61
    .line 62
    invoke-interface {p0, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 66
    .line 67
    invoke-static {v0, v3, v2}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 68
    .line 69
    .line 70
    iget-object p0, v1, LV0/c0;->L:LV0/f0;

    .line 71
    .line 72
    iget-boolean v0, v1, LV0/c0;->M:Z

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :catchall_0
    move-exception p0

    .line 76
    invoke-static {v0, v3, v2}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 77
    .line 78
    .line 79
    throw p0

    .line 80
    :cond_2
    iget-object p0, v0, Lo1/d0;->i0:LV0/f0;

    .line 81
    .line 82
    iget-boolean v0, v0, Lo1/d0;->j0:Z

    .line 83
    .line 84
    :goto_2
    if-nez v0, :cond_3

    .line 85
    .line 86
    return-void

    .line 87
    :cond_3
    invoke-static {p1, p0}, Lw1/H;->o(Lw1/L;LV0/f0;)V

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public final g2()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final o(Lm1/d0;Lm1/Z;J)Lm1/b0;
    .locals 1

    .line 1
    invoke-interface {p2, p3, p4}, Lm1/Z;->z(J)Lm1/y0;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    iget p3, p2, Lm1/y0;->a:I

    .line 6
    .line 7
    iget p4, p2, Lm1/y0;->b:I

    .line 8
    .line 9
    new-instance v0, LV0/t$a;

    .line 10
    .line 11
    invoke-direct {v0, p2, p0}, LV0/t$a;-><init>(Lm1/y0;LV0/t;)V

    .line 12
    .line 13
    .line 14
    sget-object p0, Lbi/y;->a:Lbi/y;

    .line 15
    .line 16
    invoke-interface {p1, p3, p4, p0, v0}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "BlockGraphicsLayerModifier(block="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LV0/t;->L:Loi/l;

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const/16 p0, 0x29

    .line 14
    .line 15
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public final w()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method
