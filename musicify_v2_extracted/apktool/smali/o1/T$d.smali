.class public final Lo1/T$d;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo1/T;-><init>(Lo1/J;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lo1/T;


# direct methods
.method public constructor <init>(Lo1/T;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo1/T$d;->a:Lo1/T;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object p0, p0, Lo1/T$d;->a:Lo1/T;

    .line 2
    .line 3
    iget-object v0, p0, Lo1/T;->f:Lo1/J;

    .line 4
    .line 5
    invoke-virtual {v0}, Lo1/J;->a()Lo1/d0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v0, v0, Lo1/d0;->V:Lo1/d0;

    .line 10
    .line 11
    iget-object v1, p0, Lo1/T;->f:Lo1/J;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, v0, Lo1/L;->x:Lm1/X;

    .line 16
    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    :cond_0
    iget-object v0, v1, Lo1/J;->a:Lo1/E;

    .line 20
    .line 21
    invoke-static {v0}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0}, Lo1/q0;->getPlacementScope()Lm1/y0$a;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    :cond_1
    iget-object v2, p0, Lo1/T;->j0:Loi/l;

    .line 30
    .line 31
    iget-object v3, p0, Lo1/T;->k0:LY0/e;

    .line 32
    .line 33
    if-eqz v3, :cond_2

    .line 34
    .line 35
    invoke-virtual {v1}, Lo1/J;->a()Lo1/d0;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    iget-wide v4, p0, Lo1/T;->l0:J

    .line 40
    .line 41
    iget p0, p0, Lo1/T;->m0:F

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    invoke-static {v0, v1}, Lm1/y0$a;->b(Lm1/y0$a;Lm1/y0;)V

    .line 47
    .line 48
    .line 49
    iget-wide v6, v1, Lm1/y0;->e:J

    .line 50
    .line 51
    invoke-static {v4, v5, v6, v7}, LO1/j;->d(JJ)J

    .line 52
    .line 53
    .line 54
    move-result-wide v4

    .line 55
    invoke-virtual {v1, v4, v5, p0, v3}, Lo1/d0;->W(JFLY0/e;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    if-nez v2, :cond_3

    .line 60
    .line 61
    invoke-virtual {v1}, Lo1/J;->a()Lo1/d0;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    iget-wide v2, p0, Lo1/T;->l0:J

    .line 66
    .line 67
    iget p0, p0, Lo1/T;->m0:F

    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    invoke-static {v0, v1}, Lm1/y0$a;->b(Lm1/y0$a;Lm1/y0;)V

    .line 73
    .line 74
    .line 75
    iget-wide v4, v1, Lm1/y0;->e:J

    .line 76
    .line 77
    invoke-static {v2, v3, v4, v5}, LO1/j;->d(JJ)J

    .line 78
    .line 79
    .line 80
    move-result-wide v2

    .line 81
    const/4 v0, 0x0

    .line 82
    invoke-virtual {v1, v2, v3, p0, v0}, Lo1/d0;->X(JFLoi/l;)V

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_3
    invoke-virtual {v1}, Lo1/J;->a()Lo1/d0;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    iget-wide v3, p0, Lo1/T;->l0:J

    .line 91
    .line 92
    iget p0, p0, Lo1/T;->m0:F

    .line 93
    .line 94
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    .line 96
    .line 97
    invoke-static {v0, v1}, Lm1/y0$a;->b(Lm1/y0$a;Lm1/y0;)V

    .line 98
    .line 99
    .line 100
    iget-wide v5, v1, Lm1/y0;->e:J

    .line 101
    .line 102
    invoke-static {v3, v4, v5, v6}, LO1/j;->d(JJ)J

    .line 103
    .line 104
    .line 105
    move-result-wide v3

    .line 106
    invoke-virtual {v1, v3, v4, p0, v2}, Lo1/d0;->X(JFLoi/l;)V

    .line 107
    .line 108
    .line 109
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 110
    .line 111
    return-object p0
.end method
