.class public final Lw0/f3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic H:LV0/f0;

.field public final synthetic a:LO0/i;

.field public final synthetic b:Lw0/u5;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Z

.field public final synthetic f:Lz1/X;

.field public final synthetic g:Lb0/T0;

.field public final synthetic h:Lb0/S0;

.field public final synthetic j:I

.field public final synthetic k:I

.field public final synthetic l:LA/c;

.field public final synthetic x:LQ/k;

.field public final synthetic y:LH0/h;


# direct methods
.method public constructor <init>(LO0/i;Lw0/u5;Ljava/lang/String;Loi/l;ZLz1/X;Lb0/T0;Lb0/S0;IILA/c;LQ/k;LH0/h;LV0/f0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/f3;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/f3;->b:Lw0/u5;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/f3;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/f3;->d:Loi/l;

    .line 11
    .line 12
    iput-boolean p5, p0, Lw0/f3;->e:Z

    .line 13
    .line 14
    iput-object p6, p0, Lw0/f3;->f:Lz1/X;

    .line 15
    .line 16
    iput-object p7, p0, Lw0/f3;->g:Lb0/T0;

    .line 17
    .line 18
    iput-object p8, p0, Lw0/f3;->h:Lb0/S0;

    .line 19
    .line 20
    iput p9, p0, Lw0/f3;->j:I

    .line 21
    .line 22
    iput p10, p0, Lw0/f3;->k:I

    .line 23
    .line 24
    iput-object p11, p0, Lw0/f3;->l:LA/c;

    .line 25
    .line 26
    iput-object p12, p0, Lw0/f3;->x:LQ/k;

    .line 27
    .line 28
    iput-object p13, p0, Lw0/f3;->y:LH0/h;

    .line 29
    .line 30
    iput-object p14, p0, Lw0/f3;->H:LV0/f0;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v15, p1

    .line 4
    .line 5
    check-cast v15, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    and-int/lit8 v2, v1, 0x3

    .line 16
    .line 17
    const/4 v3, 0x2

    .line 18
    const/4 v4, 0x1

    .line 19
    if-eq v2, v3, :cond_0

    .line 20
    .line 21
    move v2, v4

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v2, 0x0

    .line 24
    :goto_0
    and-int/2addr v1, v4

    .line 25
    invoke-interface {v15, v1, v2}, Lz0/n;->s(IZ)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    const v1, -0x35d45166    # -2812838.5f

    .line 32
    .line 33
    .line 34
    invoke-interface {v15, v1}, Lz0/n;->P(I)V

    .line 35
    .line 36
    .line 37
    invoke-interface {v15}, Lz0/n;->J()V

    .line 38
    .line 39
    .line 40
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 41
    .line 42
    iget-object v2, v0, Lw0/f3;->a:LO0/i;

    .line 43
    .line 44
    invoke-interface {v2, v1}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    const v2, 0x7f140408

    .line 49
    .line 50
    .line 51
    invoke-static {v15, v2}, LB3/h;->l(Lz0/n;I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    sget v2, Lx0/G0;->a:F

    .line 55
    .line 56
    sget v2, Lw0/Y2;->c:F

    .line 57
    .line 58
    sget v3, Lw0/Y2;->b:F

    .line 59
    .line 60
    invoke-static {v1, v2, v3}, LS/f1;->a(LO0/i;FF)LO0/i;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    new-instance v13, LV0/i0;

    .line 65
    .line 66
    iget-object v11, v0, Lw0/f3;->b:Lw0/u5;

    .line 67
    .line 68
    iget-wide v5, v11, Lw0/u5;->i:J

    .line 69
    .line 70
    invoke-direct {v13, v5, v6}, LV0/i0;-><init>(J)V

    .line 71
    .line 72
    .line 73
    new-instance v5, Lw0/e3;

    .line 74
    .line 75
    iget-object v12, v0, Lw0/f3;->H:LV0/f0;

    .line 76
    .line 77
    iget-object v6, v0, Lw0/f3;->c:Ljava/lang/String;

    .line 78
    .line 79
    iget-boolean v3, v0, Lw0/f3;->e:Z

    .line 80
    .line 81
    iget-object v8, v0, Lw0/f3;->l:LA/c;

    .line 82
    .line 83
    iget-object v9, v0, Lw0/f3;->x:LQ/k;

    .line 84
    .line 85
    iget-object v10, v0, Lw0/f3;->y:LH0/h;

    .line 86
    .line 87
    move v7, v3

    .line 88
    invoke-direct/range {v5 .. v12}, Lw0/e3;-><init>(Ljava/lang/String;ZLA/c;LQ/k;LH0/h;Lw0/u5;LV0/f0;)V

    .line 89
    .line 90
    .line 91
    const v1, -0x46e2e35b

    .line 92
    .line 93
    .line 94
    invoke-static {v1, v4, v5, v15}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 95
    .line 96
    .line 97
    move-result-object v14

    .line 98
    iget-object v4, v0, Lw0/f3;->f:Lz1/X;

    .line 99
    .line 100
    const/high16 v17, 0x30000

    .line 101
    .line 102
    const/16 v18, 0x1000

    .line 103
    .line 104
    iget-object v1, v0, Lw0/f3;->d:Loi/l;

    .line 105
    .line 106
    iget-object v5, v0, Lw0/f3;->g:Lb0/T0;

    .line 107
    .line 108
    move-object v7, v6

    .line 109
    iget-object v6, v0, Lw0/f3;->h:Lb0/S0;

    .line 110
    .line 111
    move-object v10, v7

    .line 112
    const/4 v7, 0x0

    .line 113
    move-object v11, v10

    .line 114
    move-object v10, v8

    .line 115
    iget v8, v0, Lw0/f3;->j:I

    .line 116
    .line 117
    iget v0, v0, Lw0/f3;->k:I

    .line 118
    .line 119
    move-object v12, v9

    .line 120
    move v9, v0

    .line 121
    move-object v0, v11

    .line 122
    const/4 v11, 0x0

    .line 123
    const/16 v16, 0x0

    .line 124
    .line 125
    invoke-static/range {v0 .. v18}, Lb0/J;->b(Ljava/lang/String;Loi/l;LO0/i;ZLz1/X;Lb0/T0;Lb0/S0;ZIILE1/Z;Loi/l;LQ/k;LV0/i0;LH0/h;Lz0/n;III)V

    .line 126
    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_1
    invoke-interface {v15}, Lz0/n;->I()V

    .line 130
    .line 131
    .line 132
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 133
    .line 134
    return-object v0
.end method
