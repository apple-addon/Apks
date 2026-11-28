.class public final Lw0/H5;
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
.field public final synthetic H:LQ/k;

.field public final synthetic L:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic M:LV0/f0;

.field public final synthetic a:LO0/i;

.field public final synthetic b:Z

.field public final synthetic c:Lw0/u5;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:Z

.field public final synthetic g:Lz1/X;

.field public final synthetic h:Lb0/T0;

.field public final synthetic j:Lb0/S0;

.field public final synthetic k:Z

.field public final synthetic l:I

.field public final synthetic x:I

.field public final synthetic y:LA/c;


# direct methods
.method public constructor <init>(LO0/i;ZLw0/u5;Ljava/lang/String;Loi/l;ZLz1/X;Lb0/T0;Lb0/S0;ZIILA/c;LQ/k;Loi/p;LV0/f0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/H5;->a:LO0/i;

    .line 5
    .line 6
    iput-boolean p2, p0, Lw0/H5;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lw0/H5;->c:Lw0/u5;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/H5;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/H5;->e:Loi/l;

    .line 13
    .line 14
    iput-boolean p6, p0, Lw0/H5;->f:Z

    .line 15
    .line 16
    iput-object p7, p0, Lw0/H5;->g:Lz1/X;

    .line 17
    .line 18
    iput-object p8, p0, Lw0/H5;->h:Lb0/T0;

    .line 19
    .line 20
    iput-object p9, p0, Lw0/H5;->j:Lb0/S0;

    .line 21
    .line 22
    iput-boolean p10, p0, Lw0/H5;->k:Z

    .line 23
    .line 24
    iput p11, p0, Lw0/H5;->l:I

    .line 25
    .line 26
    iput p12, p0, Lw0/H5;->x:I

    .line 27
    .line 28
    iput-object p13, p0, Lw0/H5;->y:LA/c;

    .line 29
    .line 30
    iput-object p14, p0, Lw0/H5;->H:LQ/k;

    .line 31
    .line 32
    iput-object p15, p0, Lw0/H5;->L:Loi/p;

    .line 33
    .line 34
    move-object/from16 p1, p16

    .line 35
    .line 36
    iput-object p1, p0, Lw0/H5;->M:LV0/f0;

    .line 37
    .line 38
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 26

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
    if-eqz v1, :cond_2

    .line 30
    .line 31
    const v1, 0x7f140408

    .line 32
    .line 33
    .line 34
    invoke-static {v15, v1}, LB3/h;->l(Lz0/n;I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    iget-object v2, v0, Lw0/H5;->a:LO0/i;

    .line 39
    .line 40
    iget-boolean v3, v0, Lw0/H5;->b:Z

    .line 41
    .line 42
    invoke-static {v2, v3, v1}, Lx0/G0;->d(LO0/i;ZLjava/lang/String;)LO0/i;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    sget v2, Lw0/B5;->c:F

    .line 47
    .line 48
    sget v5, Lw0/B5;->b:F

    .line 49
    .line 50
    invoke-static {v1, v2, v5}, LS/f1;->a(LO0/i;FF)LO0/i;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    new-instance v13, LV0/i0;

    .line 55
    .line 56
    iget-object v1, v0, Lw0/H5;->c:Lw0/u5;

    .line 57
    .line 58
    if-eqz v3, :cond_1

    .line 59
    .line 60
    iget-wide v5, v1, Lw0/u5;->j:J

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_1
    iget-wide v5, v1, Lw0/u5;->i:J

    .line 64
    .line 65
    :goto_1
    invoke-direct {v13, v5, v6}, LV0/i0;-><init>(J)V

    .line 66
    .line 67
    .line 68
    new-instance v16, Lw0/G5;

    .line 69
    .line 70
    iget-object v3, v0, Lw0/H5;->M:LV0/f0;

    .line 71
    .line 72
    iget-object v5, v0, Lw0/H5;->d:Ljava/lang/String;

    .line 73
    .line 74
    iget-boolean v6, v0, Lw0/H5;->f:Z

    .line 75
    .line 76
    iget-boolean v7, v0, Lw0/H5;->k:Z

    .line 77
    .line 78
    iget-object v10, v0, Lw0/H5;->y:LA/c;

    .line 79
    .line 80
    iget-object v12, v0, Lw0/H5;->H:LQ/k;

    .line 81
    .line 82
    iget-boolean v8, v0, Lw0/H5;->b:Z

    .line 83
    .line 84
    iget-object v9, v0, Lw0/H5;->L:Loi/p;

    .line 85
    .line 86
    move-object/from16 v25, v1

    .line 87
    .line 88
    move-object/from16 v24, v3

    .line 89
    .line 90
    move-object/from16 v17, v5

    .line 91
    .line 92
    move/from16 v18, v6

    .line 93
    .line 94
    move/from16 v19, v7

    .line 95
    .line 96
    move/from16 v22, v8

    .line 97
    .line 98
    move-object/from16 v23, v9

    .line 99
    .line 100
    move-object/from16 v20, v10

    .line 101
    .line 102
    move-object/from16 v21, v12

    .line 103
    .line 104
    invoke-direct/range {v16 .. v25}, Lw0/G5;-><init>(Ljava/lang/String;ZZLA/c;LQ/k;ZLoi/p;LV0/f0;Lw0/u5;)V

    .line 105
    .line 106
    .line 107
    move-object/from16 v1, v16

    .line 108
    .line 109
    const v3, 0x568400e5

    .line 110
    .line 111
    .line 112
    invoke-static {v3, v4, v1, v15}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 113
    .line 114
    .line 115
    move-result-object v14

    .line 116
    iget-object v4, v0, Lw0/H5;->g:Lz1/X;

    .line 117
    .line 118
    move-object/from16 v1, v17

    .line 119
    .line 120
    const/high16 v17, 0x30000

    .line 121
    .line 122
    move/from16 v3, v18

    .line 123
    .line 124
    const/16 v18, 0x1000

    .line 125
    .line 126
    move-object v5, v1

    .line 127
    iget-object v1, v0, Lw0/H5;->e:Loi/l;

    .line 128
    .line 129
    move-object v6, v5

    .line 130
    iget-object v5, v0, Lw0/H5;->h:Lb0/T0;

    .line 131
    .line 132
    move-object v7, v6

    .line 133
    iget-object v6, v0, Lw0/H5;->j:Lb0/S0;

    .line 134
    .line 135
    iget v8, v0, Lw0/H5;->l:I

    .line 136
    .line 137
    iget v9, v0, Lw0/H5;->x:I

    .line 138
    .line 139
    const/4 v11, 0x0

    .line 140
    const/16 v16, 0x0

    .line 141
    .line 142
    move-object v0, v7

    .line 143
    move/from16 v7, v19

    .line 144
    .line 145
    invoke-static/range {v0 .. v18}, Lb0/J;->b(Ljava/lang/String;Loi/l;LO0/i;ZLz1/X;Lb0/T0;Lb0/S0;ZIILE1/Z;Loi/l;LQ/k;LV0/i0;LH0/h;Lz0/n;III)V

    .line 146
    .line 147
    .line 148
    goto :goto_2

    .line 149
    :cond_2
    invoke-interface {v15}, Lz0/n;->I()V

    .line 150
    .line 151
    .line 152
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 153
    .line 154
    return-object v0
.end method
