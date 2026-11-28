.class public final Ls7/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Loi/p<",
        "-",
        "Lz0/n;",
        "-",
        "Ljava/lang/Integer;",
        "+",
        "Lkotlin/Unit;",
        ">;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Z

.field public final synthetic c:LQ/k;

.field public final synthetic d:LH0/h;

.field public final synthetic e:Lw0/u5;

.field public final synthetic f:I

.field public final synthetic g:J

.field public final synthetic h:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLQ/k;LH0/h;Lw0/u5;IJLoi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls7/k;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-boolean p2, p0, Ls7/k;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Ls7/k;->c:LQ/k;

    .line 9
    .line 10
    iput-object p4, p0, Ls7/k;->d:LH0/h;

    .line 11
    .line 12
    iput-object p5, p0, Ls7/k;->e:Lw0/u5;

    .line 13
    .line 14
    iput p6, p0, Ls7/k;->f:I

    .line 15
    .line 16
    iput-wide p7, p0, Ls7/k;->g:J

    .line 17
    .line 18
    iput-object p9, p0, Ls7/k;->h:Loi/l;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    check-cast v2, Loi/p;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v3, p3

    .line 12
    .line 13
    check-cast v3, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const-string v4, "innerText"

    .line 20
    .line 21
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v4, v3, 0x6

    .line 25
    .line 26
    if-nez v4, :cond_1

    .line 27
    .line 28
    invoke-interface {v1, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_0

    .line 33
    .line 34
    const/4 v4, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v4, 0x2

    .line 37
    :goto_0
    or-int/2addr v3, v4

    .line 38
    :cond_1
    and-int/lit8 v4, v3, 0x13

    .line 39
    .line 40
    const/16 v5, 0x12

    .line 41
    .line 42
    if-ne v4, v5, :cond_3

    .line 43
    .line 44
    invoke-interface {v1}, Lz0/n;->j()Z

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-nez v4, :cond_2

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    invoke-interface {v1}, Lz0/n;->I()V

    .line 52
    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_3
    :goto_1
    sget-object v4, Lw0/B5;->a:Lw0/B5;

    .line 56
    .line 57
    sget-object v5, LE1/Z$a;->a:LA/c;

    .line 58
    .line 59
    const/4 v6, 0x0

    .line 60
    int-to-float v6, v6

    .line 61
    sget v7, Ls7/n;->a:F

    .line 62
    .line 63
    new-instance v15, LS/T0;

    .line 64
    .line 65
    invoke-direct {v15, v6, v7, v6, v7}, LS/T0;-><init>(FFFF)V

    .line 66
    .line 67
    .line 68
    new-instance v6, Ls7/i;

    .line 69
    .line 70
    iget v7, v0, Ls7/k;->f:I

    .line 71
    .line 72
    iget-wide v8, v0, Ls7/k;->g:J

    .line 73
    .line 74
    invoke-direct {v6, v7, v8, v9}, Ls7/i;-><init>(IJ)V

    .line 75
    .line 76
    .line 77
    const v7, -0x10e26544

    .line 78
    .line 79
    .line 80
    const/4 v8, 0x1

    .line 81
    invoke-static {v7, v8, v6, v1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 82
    .line 83
    .line 84
    move-result-object v10

    .line 85
    new-instance v16, Ls7/j;

    .line 86
    .line 87
    iget-object v6, v0, Ls7/k;->h:Loi/l;

    .line 88
    .line 89
    iget-wide v11, v0, Ls7/k;->g:J

    .line 90
    .line 91
    iget-object v7, v0, Ls7/k;->a:Ljava/lang/String;

    .line 92
    .line 93
    iget-boolean v9, v0, Ls7/k;->b:Z

    .line 94
    .line 95
    move-object/from16 v19, v6

    .line 96
    .line 97
    move-object/from16 v17, v7

    .line 98
    .line 99
    move/from16 v18, v9

    .line 100
    .line 101
    move-wide/from16 v20, v11

    .line 102
    .line 103
    invoke-direct/range {v16 .. v21}, Ls7/j;-><init>(Ljava/lang/String;ZLoi/l;J)V

    .line 104
    .line 105
    .line 106
    move-object/from16 v6, v16

    .line 107
    .line 108
    const v7, 0x4391800a    # 291.0003f

    .line 109
    .line 110
    .line 111
    invoke-static {v7, v8, v6, v1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 112
    .line 113
    .line 114
    move-result-object v11

    .line 115
    shl-int/lit8 v3, v3, 0x3

    .line 116
    .line 117
    and-int/lit8 v3, v3, 0x70

    .line 118
    .line 119
    const v6, 0x30036180

    .line 120
    .line 121
    .line 122
    or-int v18, v3, v6

    .line 123
    .line 124
    iget-object v14, v0, Ls7/k;->e:Lw0/u5;

    .line 125
    .line 126
    iget-object v9, v0, Ls7/k;->d:LH0/h;

    .line 127
    .line 128
    const v19, 0x6000006

    .line 129
    .line 130
    .line 131
    const v20, 0x278c0

    .line 132
    .line 133
    .line 134
    move-object/from16 v17, v1

    .line 135
    .line 136
    iget-object v1, v0, Ls7/k;->a:Ljava/lang/String;

    .line 137
    .line 138
    const/4 v3, 0x1

    .line 139
    move-object v6, v4

    .line 140
    iget-boolean v4, v0, Ls7/k;->b:Z

    .line 141
    .line 142
    iget-object v0, v0, Ls7/k;->c:LQ/k;

    .line 143
    .line 144
    const/4 v7, 0x0

    .line 145
    const/4 v8, 0x0

    .line 146
    const/4 v12, 0x0

    .line 147
    const/4 v13, 0x0

    .line 148
    const/16 v16, 0x0

    .line 149
    .line 150
    move-object/from16 v22, v6

    .line 151
    .line 152
    move-object v6, v0

    .line 153
    move-object/from16 v0, v22

    .line 154
    .line 155
    invoke-virtual/range {v0 .. v20}, Lw0/B5;->b(Ljava/lang/String;Loi/p;ZZLE1/Z;LQ/k;ZLH0/h;Loi/p;LH0/h;Loi/p;Loi/p;LV0/f0;Lw0/u5;LS/T0;LH0/h;Lz0/n;III)V

    .line 156
    .line 157
    .line 158
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 159
    .line 160
    return-object v0
.end method
