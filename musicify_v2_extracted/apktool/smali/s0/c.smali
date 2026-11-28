.class public final Ls0/c;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static a:Lb1/d;


# direct methods
.method public static final a()Lb1/d;
    .locals 12

    .line 1
    sget-object v0, Ls0/c;->a:Lb1/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v1, Lb1/d$a;

    .line 7
    .line 8
    const/4 v9, 0x0

    .line 9
    const/4 v10, 0x0

    .line 10
    const-string v2, "Filled.LocationOn"

    .line 11
    .line 12
    const/high16 v3, 0x41c00000    # 24.0f

    .line 13
    .line 14
    const/high16 v4, 0x41c00000    # 24.0f

    .line 15
    .line 16
    const/high16 v5, 0x41c00000    # 24.0f

    .line 17
    .line 18
    const/high16 v6, 0x41c00000    # 24.0f

    .line 19
    .line 20
    const-wide/16 v7, 0x0

    .line 21
    .line 22
    const/16 v11, 0x60

    .line 23
    .line 24
    invoke-direct/range {v1 .. v11}, Lb1/d$a;-><init>(Ljava/lang/String;FFFFJIZI)V

    .line 25
    .line 26
    .line 27
    sget v0, Lb1/l;->a:I

    .line 28
    .line 29
    new-instance v0, LV0/i0;

    .line 30
    .line 31
    sget-wide v2, LV0/y;->b:J

    .line 32
    .line 33
    invoke-direct {v0, v2, v3}, LV0/i0;-><init>(J)V

    .line 34
    .line 35
    .line 36
    new-instance v4, Lb1/e;

    .line 37
    .line 38
    invoke-direct {v4}, Lb1/e;-><init>()V

    .line 39
    .line 40
    .line 41
    const/high16 v2, 0x41400000    # 12.0f

    .line 42
    .line 43
    const/high16 v3, 0x40000000    # 2.0f

    .line 44
    .line 45
    invoke-virtual {v4, v2, v3}, Lb1/e;->f(FF)V

    .line 46
    .line 47
    .line 48
    iget-object v3, v4, Lb1/e;->a:Ljava/util/ArrayList;

    .line 49
    .line 50
    new-instance v5, Lb1/g$c;

    .line 51
    .line 52
    const v6, 0x4102147b    # 8.13f

    .line 53
    .line 54
    .line 55
    const/high16 v7, 0x40000000    # 2.0f

    .line 56
    .line 57
    const/high16 v8, 0x40a00000    # 5.0f

    .line 58
    .line 59
    const v9, 0x40a428f6    # 5.13f

    .line 60
    .line 61
    .line 62
    const/high16 v10, 0x40a00000    # 5.0f

    .line 63
    .line 64
    const/high16 v11, 0x41100000    # 9.0f

    .line 65
    .line 66
    invoke-direct/range {v5 .. v11}, Lb1/g$c;-><init>(FFFFFF)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    const/high16 v7, 0x40e00000    # 7.0f

    .line 73
    .line 74
    const/high16 v8, 0x41500000    # 13.0f

    .line 75
    .line 76
    const/4 v5, 0x0

    .line 77
    const/high16 v6, 0x40a80000    # 5.25f

    .line 78
    .line 79
    const/high16 v9, 0x40e00000    # 7.0f

    .line 80
    .line 81
    const/high16 v10, 0x41500000    # 13.0f

    .line 82
    .line 83
    invoke-virtual/range {v4 .. v10}, Lb1/e;->b(FFFFFF)V

    .line 84
    .line 85
    .line 86
    const/high16 v5, -0x3eb00000    # -13.0f

    .line 87
    .line 88
    const/high16 v6, 0x40e00000    # 7.0f

    .line 89
    .line 90
    const/high16 v7, -0x3f080000    # -7.75f

    .line 91
    .line 92
    invoke-virtual {v4, v6, v7, v6, v5}, Lb1/e;->h(FFFF)V

    .line 93
    .line 94
    .line 95
    const v7, -0x3fb7ae14    # -3.13f

    .line 96
    .line 97
    .line 98
    const/high16 v8, -0x3f200000    # -7.0f

    .line 99
    .line 100
    const/4 v5, 0x0

    .line 101
    const v6, -0x3f8851ec    # -3.87f

    .line 102
    .line 103
    .line 104
    const/high16 v9, -0x3f200000    # -7.0f

    .line 105
    .line 106
    const/high16 v10, -0x3f200000    # -7.0f

    .line 107
    .line 108
    invoke-virtual/range {v4 .. v10}, Lb1/e;->b(FFFFFF)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v4}, Lb1/e;->a()V

    .line 112
    .line 113
    .line 114
    const/high16 v5, 0x41380000    # 11.5f

    .line 115
    .line 116
    invoke-virtual {v4, v2, v5}, Lb1/e;->f(FF)V

    .line 117
    .line 118
    .line 119
    const/high16 v7, -0x3fe00000    # -2.5f

    .line 120
    .line 121
    const v8, -0x4070a3d7    # -1.12f

    .line 122
    .line 123
    .line 124
    const v5, -0x404f5c29    # -1.38f

    .line 125
    .line 126
    .line 127
    const/4 v6, 0x0

    .line 128
    const/high16 v9, -0x3fe00000    # -2.5f

    .line 129
    .line 130
    const/high16 v10, -0x3fe00000    # -2.5f

    .line 131
    .line 132
    invoke-virtual/range {v4 .. v10}, Lb1/e;->b(FFFFFF)V

    .line 133
    .line 134
    .line 135
    const v2, 0x3f8f5c29    # 1.12f

    .line 136
    .line 137
    .line 138
    const/high16 v5, -0x3fe00000    # -2.5f

    .line 139
    .line 140
    const/high16 v6, 0x40200000    # 2.5f

    .line 141
    .line 142
    invoke-virtual {v4, v2, v5, v6, v5}, Lb1/e;->h(FFFF)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v4, v6, v2, v6, v6}, Lb1/e;->h(FFFF)V

    .line 146
    .line 147
    .line 148
    const v2, -0x4070a3d7    # -1.12f

    .line 149
    .line 150
    .line 151
    invoke-virtual {v4, v2, v6, v5, v6}, Lb1/e;->h(FFFF)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v4}, Lb1/e;->a()V

    .line 155
    .line 156
    .line 157
    invoke-static {v1, v3, v0}, Lb1/d$a;->a(Lb1/d$a;Ljava/util/ArrayList;LV0/i0;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v1}, Lb1/d$a;->b()Lb1/d;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    sput-object v0, Ls0/c;->a:Lb1/d;

    .line 165
    .line 166
    return-object v0
.end method
