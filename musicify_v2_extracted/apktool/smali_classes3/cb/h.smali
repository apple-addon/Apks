.class public final Lcb/h;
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
.field public final synthetic a:LQ/k;

.field public final synthetic b:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LQ/k;Lz0/t0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQ/k;",
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcb/h;->a:LQ/k;

    .line 5
    .line 6
    iput-object p2, p0, Lcb/h;->b:Lz0/t0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 44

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
    const-string v4, "innerTextField"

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
    move/from16 v40, v3

    .line 39
    .line 40
    and-int/lit8 v3, v40, 0x13

    .line 41
    .line 42
    const/16 v4, 0x12

    .line 43
    .line 44
    if-ne v3, v4, :cond_3

    .line 45
    .line 46
    invoke-interface {v1}, Lz0/n;->j()Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-nez v3, :cond_2

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    invoke-interface {v1}, Lz0/n;->I()V

    .line 54
    .line 55
    .line 56
    goto/16 :goto_2

    .line 57
    .line 58
    :cond_3
    :goto_1
    sget-object v41, Lw0/B5;->a:Lw0/B5;

    .line 59
    .line 60
    iget-object v3, v0, Lcb/h;->b:Lz0/t0;

    .line 61
    .line 62
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    move-object/from16 v42, v3

    .line 67
    .line 68
    check-cast v42, Ljava/lang/String;

    .line 69
    .line 70
    sget-object v43, LE1/Z$a;->a:LA/c;

    .line 71
    .line 72
    sget-wide v7, LV0/y;->h:J

    .line 73
    .line 74
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 75
    .line 76
    invoke-interface {v1, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    check-cast v4, Lbc/a;

    .line 81
    .line 82
    iget-wide v4, v4, Lbc/a;->J:J

    .line 83
    .line 84
    invoke-interface {v1, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    check-cast v3, Lbc/a;

    .line 89
    .line 90
    iget-wide v9, v3, Lbc/a;->G:J

    .line 91
    .line 92
    const v38, 0x7fffe7cf

    .line 93
    .line 94
    .line 95
    const/16 v39, 0xfff

    .line 96
    .line 97
    move-wide/from16 v17, v4

    .line 98
    .line 99
    const-wide/16 v3, 0x0

    .line 100
    .line 101
    const-wide/16 v5, 0x0

    .line 102
    .line 103
    const-wide/16 v11, 0x0

    .line 104
    .line 105
    const-wide/16 v13, 0x0

    .line 106
    .line 107
    const-wide/16 v15, 0x0

    .line 108
    .line 109
    const-wide/16 v21, 0x0

    .line 110
    .line 111
    const-wide/16 v23, 0x0

    .line 112
    .line 113
    const-wide/16 v25, 0x0

    .line 114
    .line 115
    const-wide/16 v27, 0x0

    .line 116
    .line 117
    const-wide/16 v29, 0x0

    .line 118
    .line 119
    const-wide/16 v31, 0x0

    .line 120
    .line 121
    const-wide/16 v33, 0x0

    .line 122
    .line 123
    const-wide/16 v35, 0x0

    .line 124
    .line 125
    move-wide/from16 v19, v9

    .line 126
    .line 127
    move-wide v9, v7

    .line 128
    move-object/from16 v37, v1

    .line 129
    .line 130
    invoke-static/range {v3 .. v39}, Lw0/B5;->d(JJJJJJJJJJJJJJJJJLz0/n;II)Lw0/u5;

    .line 131
    .line 132
    .line 133
    move-result-object v14

    .line 134
    move-object/from16 v17, v37

    .line 135
    .line 136
    const/4 v1, 0x0

    .line 137
    int-to-float v1, v1

    .line 138
    const/16 v3, 0x8

    .line 139
    .line 140
    int-to-float v3, v3

    .line 141
    new-instance v15, LS/T0;

    .line 142
    .line 143
    invoke-direct {v15, v1, v3, v1, v3}, LS/T0;-><init>(FFFF)V

    .line 144
    .line 145
    .line 146
    shl-int/lit8 v1, v40, 0x3

    .line 147
    .line 148
    and-int/lit8 v1, v1, 0x70

    .line 149
    .line 150
    const v3, 0x36d80

    .line 151
    .line 152
    .line 153
    or-int v18, v1, v3

    .line 154
    .line 155
    const/high16 v19, 0x6000000

    .line 156
    .line 157
    const v20, 0x27fc0

    .line 158
    .line 159
    .line 160
    const/4 v3, 0x1

    .line 161
    const/4 v4, 0x1

    .line 162
    iget-object v6, v0, Lcb/h;->a:LQ/k;

    .line 163
    .line 164
    const/4 v7, 0x0

    .line 165
    const/4 v8, 0x0

    .line 166
    const/4 v9, 0x0

    .line 167
    const/4 v10, 0x0

    .line 168
    const/4 v11, 0x0

    .line 169
    const/4 v12, 0x0

    .line 170
    const/4 v13, 0x0

    .line 171
    const/16 v16, 0x0

    .line 172
    .line 173
    move-object/from16 v0, v41

    .line 174
    .line 175
    move-object/from16 v1, v42

    .line 176
    .line 177
    move-object/from16 v5, v43

    .line 178
    .line 179
    invoke-virtual/range {v0 .. v20}, Lw0/B5;->b(Ljava/lang/String;Loi/p;ZZLE1/Z;LQ/k;ZLH0/h;Loi/p;LH0/h;Loi/p;Loi/p;LV0/f0;Lw0/u5;LS/T0;LH0/h;Lz0/n;III)V

    .line 180
    .line 181
    .line 182
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 183
    .line 184
    return-object v0
.end method
