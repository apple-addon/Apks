.class public final Lcom/apple/android/music/common/fragment/b$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/fragment/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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


# static fields
.field public static final a:Lcom/apple/android/music/common/fragment/b$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/common/fragment/b$c;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/common/fragment/b$c;->a:Lcom/apple/android/music/common/fragment/b$c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v5, p1

    .line 2
    .line 3
    check-cast v5, Lz0/n;

    .line 4
    .line 5
    move-object/from16 v0, p2

    .line 6
    .line 7
    check-cast v0, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    and-int/lit8 v0, v0, 0x3

    .line 14
    .line 15
    const/4 v1, 0x2

    .line 16
    if-ne v0, v1, :cond_1

    .line 17
    .line 18
    invoke-interface {v5}, Lz0/n;->j()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-interface {v5}, Lz0/n;->I()V

    .line 26
    .line 27
    .line 28
    goto/16 :goto_2

    .line 29
    .line 30
    :cond_1
    :goto_0
    sget-object v0, Ls0/d;->a:Lb1/d;

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_2
    new-instance v6, Lb1/d$a;

    .line 36
    .line 37
    const/4 v14, 0x0

    .line 38
    const/4 v15, 0x0

    .line 39
    const-string v7, "Filled.Menu"

    .line 40
    .line 41
    const/high16 v8, 0x41c00000    # 24.0f

    .line 42
    .line 43
    const/high16 v9, 0x41c00000    # 24.0f

    .line 44
    .line 45
    const/high16 v10, 0x41c00000    # 24.0f

    .line 46
    .line 47
    const/high16 v11, 0x41c00000    # 24.0f

    .line 48
    .line 49
    const-wide/16 v12, 0x0

    .line 50
    .line 51
    const/16 v16, 0x60

    .line 52
    .line 53
    invoke-direct/range {v6 .. v16}, Lb1/d$a;-><init>(Ljava/lang/String;FFFFJIZI)V

    .line 54
    .line 55
    .line 56
    sget v0, Lb1/l;->a:I

    .line 57
    .line 58
    new-instance v0, LV0/i0;

    .line 59
    .line 60
    sget-wide v1, LV0/y;->b:J

    .line 61
    .line 62
    invoke-direct {v0, v1, v2}, LV0/i0;-><init>(J)V

    .line 63
    .line 64
    .line 65
    new-instance v1, Lb1/e;

    .line 66
    .line 67
    invoke-direct {v1}, Lb1/e;-><init>()V

    .line 68
    .line 69
    .line 70
    const/high16 v2, 0x40400000    # 3.0f

    .line 71
    .line 72
    const/high16 v3, 0x41900000    # 18.0f

    .line 73
    .line 74
    invoke-virtual {v1, v2, v3}, Lb1/e;->f(FF)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1, v3}, Lb1/e;->c(F)V

    .line 78
    .line 79
    .line 80
    const/high16 v4, -0x40000000    # -2.0f

    .line 81
    .line 82
    invoke-virtual {v1, v4}, Lb1/e;->i(F)V

    .line 83
    .line 84
    .line 85
    const/high16 v7, 0x41800000    # 16.0f

    .line 86
    .line 87
    invoke-virtual {v1, v2, v7}, Lb1/e;->d(FF)V

    .line 88
    .line 89
    .line 90
    const/high16 v7, 0x40000000    # 2.0f

    .line 91
    .line 92
    invoke-virtual {v1, v7}, Lb1/e;->i(F)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v1}, Lb1/e;->a()V

    .line 96
    .line 97
    .line 98
    const/high16 v8, 0x41500000    # 13.0f

    .line 99
    .line 100
    invoke-virtual {v1, v2, v8}, Lb1/e;->f(FF)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v1, v3}, Lb1/e;->c(F)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v1, v4}, Lb1/e;->i(F)V

    .line 107
    .line 108
    .line 109
    const/high16 v4, 0x41300000    # 11.0f

    .line 110
    .line 111
    invoke-virtual {v1, v2, v4}, Lb1/e;->d(FF)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v1, v7}, Lb1/e;->i(F)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v1}, Lb1/e;->a()V

    .line 118
    .line 119
    .line 120
    const/high16 v4, 0x40c00000    # 6.0f

    .line 121
    .line 122
    invoke-virtual {v1, v2, v4}, Lb1/e;->f(FF)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v1, v7}, Lb1/e;->i(F)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v1, v3}, Lb1/e;->c(F)V

    .line 129
    .line 130
    .line 131
    const/high16 v3, 0x41a80000    # 21.0f

    .line 132
    .line 133
    invoke-virtual {v1, v3, v4}, Lb1/e;->d(FF)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v1, v2, v4}, Lb1/e;->d(FF)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v1}, Lb1/e;->a()V

    .line 140
    .line 141
    .line 142
    iget-object v1, v1, Lb1/e;->a:Ljava/util/ArrayList;

    .line 143
    .line 144
    invoke-static {v6, v1, v0}, Lb1/d$a;->a(Lb1/d$a;Ljava/util/ArrayList;LV0/i0;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v6}, Lb1/d$a;->b()Lb1/d;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    sput-object v0, Ls0/d;->a:Lb1/d;

    .line 152
    .line 153
    :goto_1
    const v1, 0x7f1409f7

    .line 154
    .line 155
    .line 156
    invoke-static {v5, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 161
    .line 162
    invoke-interface {v5, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    check-cast v2, Lbc/a;

    .line 167
    .line 168
    iget-wide v3, v2, Lbc/a;->z:J

    .line 169
    .line 170
    const/4 v2, 0x0

    .line 171
    const/4 v6, 0x0

    .line 172
    const/4 v7, 0x4

    .line 173
    invoke-static/range {v0 .. v7}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 174
    .line 175
    .line 176
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 177
    .line 178
    return-object v0
.end method
