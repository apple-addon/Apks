.class public final synthetic Lw0/d2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:LI/b0;

.field public final synthetic c:Lz0/t0;

.field public final synthetic d:LI/C0$d;

.field public final synthetic e:LI/C0$d;


# direct methods
.method public synthetic constructor <init>(ZLI/b0;Lz0/t0;LI/C0$d;LI/C0$d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lw0/d2;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lw0/d2;->b:LI/b0;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/d2;->c:Lz0/t0;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/d2;->d:LI/C0$d;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/d2;->e:LI/C0$d;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LV0/M;

    .line 2
    .line 3
    iget-object v0, p0, Lw0/d2;->b:LI/b0;

    .line 4
    .line 5
    iget-boolean v1, p0, Lw0/d2;->a:Z

    .line 6
    .line 7
    iget-object v0, v0, LI/b0;->c:Lz0/C0;

    .line 8
    .line 9
    iget-object v2, p0, Lw0/d2;->d:LI/C0$d;

    .line 10
    .line 11
    const v3, 0x3f4ccccd    # 0.8f

    .line 12
    .line 13
    .line 14
    const/high16 v4, 0x3f800000    # 1.0f

    .line 15
    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    iget-object v5, v2, LI/C0$d;->h:Lz0/C0;

    .line 19
    .line 20
    invoke-virtual {v5}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    check-cast v5, Ljava/lang/Number;

    .line 25
    .line 26
    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    check-cast v5, Ljava/lang/Boolean;

    .line 36
    .line 37
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    if-eqz v5, :cond_1

    .line 42
    .line 43
    move v5, v4

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    move v5, v3

    .line 46
    :goto_0
    invoke-interface {p1, v5}, LV0/M;->r0(F)V

    .line 47
    .line 48
    .line 49
    if-nez v1, :cond_2

    .line 50
    .line 51
    iget-object v2, v2, LI/C0$d;->h:Lz0/C0;

    .line 52
    .line 53
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    check-cast v2, Ljava/lang/Number;

    .line 58
    .line 59
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    goto :goto_1

    .line 64
    :cond_2
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    check-cast v2, Ljava/lang/Boolean;

    .line 69
    .line 70
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    if-eqz v2, :cond_3

    .line 75
    .line 76
    move v3, v4

    .line 77
    :cond_3
    :goto_1
    invoke-interface {p1, v3}, LV0/M;->f1(F)V

    .line 78
    .line 79
    .line 80
    if-nez v1, :cond_4

    .line 81
    .line 82
    iget-object v0, p0, Lw0/d2;->e:LI/C0$d;

    .line 83
    .line 84
    iget-object v0, v0, LI/C0$d;->h:Lz0/C0;

    .line 85
    .line 86
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    check-cast v0, Ljava/lang/Number;

    .line 91
    .line 92
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    goto :goto_2

    .line 97
    :cond_4
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    check-cast v0, Ljava/lang/Boolean;

    .line 102
    .line 103
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-eqz v0, :cond_5

    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_5
    const/4 v4, 0x0

    .line 111
    :goto_2
    invoke-interface {p1, v4}, LV0/M;->r(F)V

    .line 112
    .line 113
    .line 114
    iget-object p0, p0, Lw0/d2;->c:Lz0/t0;

    .line 115
    .line 116
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    check-cast p0, LV0/l0;

    .line 121
    .line 122
    iget-wide v0, p0, LV0/l0;->a:J

    .line 123
    .line 124
    invoke-interface {p1, v0, v1}, LV0/M;->y0(J)V

    .line 125
    .line 126
    .line 127
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 128
    .line 129
    return-object p0
.end method
