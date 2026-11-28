.class public final Lw0/T3;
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
.field public final synthetic a:LO0/i$a;

.field public final synthetic b:Lw0/u5;

.field public final synthetic c:Lk0/e;

.field public final synthetic d:Z

.field public final synthetic e:LQ/k;

.field public final synthetic f:Lw0/J5$b;

.field public final synthetic g:LH0/h;

.field public final synthetic h:LS/T0;

.field public final synthetic j:Lz1/X;

.field public final synthetic k:Lb0/T0;

.field public final synthetic l:I

.field public final synthetic x:C

.field public final synthetic y:LV0/f0;


# direct methods
.method public constructor <init>(LO0/i$a;Lw0/u5;Lk0/e;ZLQ/k;Lw0/J5$b;LH0/h;LS/T0;Lz1/X;Lb0/T0;ICLV0/f0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/T3;->a:LO0/i$a;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/T3;->b:Lw0/u5;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/T3;->c:Lk0/e;

    .line 9
    .line 10
    iput-boolean p4, p0, Lw0/T3;->d:Z

    .line 11
    .line 12
    iput-object p5, p0, Lw0/T3;->e:LQ/k;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/T3;->f:Lw0/J5$b;

    .line 15
    .line 16
    iput-object p7, p0, Lw0/T3;->g:LH0/h;

    .line 17
    .line 18
    iput-object p8, p0, Lw0/T3;->h:LS/T0;

    .line 19
    .line 20
    iput-object p9, p0, Lw0/T3;->j:Lz1/X;

    .line 21
    .line 22
    iput-object p10, p0, Lw0/T3;->k:Lb0/T0;

    .line 23
    .line 24
    iput p11, p0, Lw0/T3;->l:I

    .line 25
    .line 26
    iput-char p12, p0, Lw0/T3;->x:C

    .line 27
    .line 28
    iput-object p13, p0, Lw0/T3;->y:LV0/f0;

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v10, p1

    .line 4
    .line 5
    check-cast v10, Lz0/n;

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
    invoke-interface {v10, v1, v2}, Lz0/n;->s(IZ)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    const v1, 0x7f140408

    .line 32
    .line 33
    .line 34
    invoke-static {v10, v1}, LB3/h;->l(Lz0/n;I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    sget v1, Lx0/G0;->a:F

    .line 38
    .line 39
    sget-object v1, Lw0/B5;->a:Lw0/B5;

    .line 40
    .line 41
    sget v1, Lw0/B5;->c:F

    .line 42
    .line 43
    sget v2, Lw0/B5;->b:F

    .line 44
    .line 45
    iget-object v3, v0, Lw0/T3;->a:LO0/i$a;

    .line 46
    .line 47
    invoke-static {v3, v1, v2}, LS/f1;->a(LO0/i;FF)LO0/i;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    new-instance v6, LV0/i0;

    .line 52
    .line 53
    iget-object v14, v0, Lw0/T3;->b:Lw0/u5;

    .line 54
    .line 55
    iget-wide v2, v14, Lw0/u5;->i:J

    .line 56
    .line 57
    invoke-direct {v6, v2, v3}, LV0/i0;-><init>(J)V

    .line 58
    .line 59
    .line 60
    sget-object v2, Lk0/d$c;->b:Lk0/d$c;

    .line 61
    .line 62
    new-instance v11, Lw0/S3;

    .line 63
    .line 64
    iget-object v15, v0, Lw0/T3;->y:LV0/f0;

    .line 65
    .line 66
    iget-boolean v12, v0, Lw0/T3;->d:Z

    .line 67
    .line 68
    iget-object v13, v0, Lw0/T3;->e:LQ/k;

    .line 69
    .line 70
    const/16 v16, 0x0

    .line 71
    .line 72
    invoke-direct/range {v11 .. v16}, Lw0/S3;-><init>(ZLQ/k;Lw0/u5;LV0/f0;I)V

    .line 73
    .line 74
    .line 75
    move/from16 v16, v12

    .line 76
    .line 77
    const v3, -0x29c0eb3

    .line 78
    .line 79
    .line 80
    invoke-static {v3, v4, v11, v10}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 81
    .line 82
    .line 83
    move-result-object v20

    .line 84
    new-instance v7, Lw0/A5;

    .line 85
    .line 86
    iget-object v12, v0, Lw0/T3;->c:Lk0/e;

    .line 87
    .line 88
    move-object/from16 v19, v14

    .line 89
    .line 90
    iget-object v14, v0, Lw0/T3;->f:Lw0/J5$b;

    .line 91
    .line 92
    iget-object v15, v0, Lw0/T3;->g:LH0/h;

    .line 93
    .line 94
    iget-object v3, v0, Lw0/T3;->h:LS/T0;

    .line 95
    .line 96
    move-object/from16 v18, v3

    .line 97
    .line 98
    move-object v11, v7

    .line 99
    move-object/from16 v17, v13

    .line 100
    .line 101
    move-object v13, v2

    .line 102
    invoke-direct/range {v11 .. v20}, Lw0/A5;-><init>(Lk0/e;Lk0/d;Lw0/J5$b;LH0/h;ZLQ/k;LS/T0;Lw0/u5;LH0/h;)V

    .line 103
    .line 104
    .line 105
    iget-object v3, v0, Lw0/T3;->j:Lz1/X;

    .line 106
    .line 107
    iget-object v5, v0, Lw0/T3;->e:LQ/k;

    .line 108
    .line 109
    iget v8, v0, Lw0/T3;->l:I

    .line 110
    .line 111
    iget-boolean v2, v0, Lw0/T3;->d:Z

    .line 112
    .line 113
    iget-object v4, v0, Lw0/T3;->k:Lb0/T0;

    .line 114
    .line 115
    iget-char v9, v0, Lw0/T3;->x:C

    .line 116
    .line 117
    const/4 v11, 0x0

    .line 118
    move-object v0, v12

    .line 119
    invoke-static/range {v0 .. v11}, Lb0/r;->a(Lk0/e;LO0/i;ZLz1/X;Lb0/T0;LQ/k;LV0/i0;Lw0/A5;ICLz0/n;I)V

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_1
    invoke-interface {v10}, Lz0/n;->I()V

    .line 124
    .line 125
    .line 126
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 127
    .line 128
    return-object v0
.end method
