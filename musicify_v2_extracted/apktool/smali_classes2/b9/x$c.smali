.class public final Lb9/x$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb9/x;->s1(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/A;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lb9/x;

.field public final synthetic b:Lw0/W4;


# direct methods
.method public constructor <init>(Lb9/x;Lw0/W4;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb9/x$c;->a:Lb9/x;

    .line 5
    .line 6
    iput-object p2, p0, Lb9/x$c;->b:Lw0/W4;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LS/A;

    .line 6
    .line 7
    move-object/from16 v2, p2

    .line 8
    .line 9
    check-cast v2, Lz0/n;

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
    const-string v4, "$this$DocumentFlowScaffold"

    .line 20
    .line 21
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v1, v3, 0x11

    .line 25
    .line 26
    const/16 v3, 0x10

    .line 27
    .line 28
    if-ne v1, v3, :cond_1

    .line 29
    .line 30
    invoke-interface {v2}, Lz0/n;->j()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-interface {v2}, Lz0/n;->I()V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_1

    .line 41
    .line 42
    :cond_1
    :goto_0
    new-instance v1, Lb9/z;

    .line 43
    .line 44
    iget-object v3, v0, Lb9/x$c;->b:Lw0/W4;

    .line 45
    .line 46
    iget-object v0, v0, Lb9/x$c;->a:Lb9/x;

    .line 47
    .line 48
    invoke-direct {v1, v0, v3}, Lb9/z;-><init>(Lb9/x;Lw0/W4;)V

    .line 49
    .line 50
    .line 51
    const v3, -0x7b3b77cf

    .line 52
    .line 53
    .line 54
    const/4 v4, 0x1

    .line 55
    invoke-static {v3, v4, v1, v2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    const/16 v3, 0x30

    .line 60
    .line 61
    const/4 v5, 0x0

    .line 62
    invoke-static {v5, v1, v2, v3, v4}, La9/s;->a(LO0/i;LH0/h;Lz0/n;II)V

    .line 63
    .line 64
    .line 65
    iget-object v0, v0, Lb9/x;->e:Lz0/C0;

    .line 66
    .line 67
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Ljava/lang/String;

    .line 72
    .line 73
    if-nez v0, :cond_2

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_2
    const v1, 0x24bd02e8

    .line 77
    .line 78
    .line 79
    invoke-interface {v2, v1}, Lz0/n;->P(I)V

    .line 80
    .line 81
    .line 82
    invoke-interface {v2, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    if-nez v1, :cond_3

    .line 91
    .line 92
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 93
    .line 94
    if-ne v3, v1, :cond_4

    .line 95
    .line 96
    :cond_3
    sget v1, Lz1/c;->e:I

    .line 97
    .line 98
    const/4 v1, 0x6

    .line 99
    invoke-static {v0, v5, v1}, Lz1/n;->a(Ljava/lang/String;Lz1/S;I)Lz1/c;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    invoke-interface {v2, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    :cond_4
    check-cast v3, Lz1/c;

    .line 107
    .line 108
    invoke-interface {v2}, Lz0/n;->J()V

    .line 109
    .line 110
    .line 111
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 112
    .line 113
    const/high16 v1, 0x3f800000    # 1.0f

    .line 114
    .line 115
    invoke-static {v0, v1}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    const v1, 0x7f0700e6

    .line 120
    .line 121
    .line 122
    invoke-static {v2, v1}, LE1/M;->f(Lz0/n;I)F

    .line 123
    .line 124
    .line 125
    move-result v4

    .line 126
    invoke-static {v2, v1}, LE1/M;->f(Lz0/n;I)F

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    invoke-static {v0, v4, v1}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    sget-object v1, LRb/n;->e:Lz0/E1;

    .line 135
    .line 136
    invoke-interface {v2, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    check-cast v1, Lbc/g;

    .line 141
    .line 142
    iget-object v1, v1, Lbc/g;->w:Lg8/a;

    .line 143
    .line 144
    invoke-virtual {v1, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 145
    .line 146
    .line 147
    move-result-object v19

    .line 148
    sget-object v1, LRb/n;->d:Lz0/E1;

    .line 149
    .line 150
    invoke-interface {v2, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    check-cast v1, Lbc/a;

    .line 155
    .line 156
    iget-wide v4, v1, Lbc/a;->z:J

    .line 157
    .line 158
    const/16 v22, 0x0

    .line 159
    .line 160
    const v23, 0x3fff8

    .line 161
    .line 162
    .line 163
    const-wide/16 v6, 0x0

    .line 164
    .line 165
    const-wide/16 v8, 0x0

    .line 166
    .line 167
    const/4 v10, 0x0

    .line 168
    const-wide/16 v11, 0x0

    .line 169
    .line 170
    const/4 v13, 0x0

    .line 171
    const/4 v14, 0x0

    .line 172
    const/4 v15, 0x0

    .line 173
    const/16 v16, 0x0

    .line 174
    .line 175
    const/16 v17, 0x0

    .line 176
    .line 177
    const/16 v18, 0x0

    .line 178
    .line 179
    const/16 v21, 0x0

    .line 180
    .line 181
    move-object/from16 v20, v2

    .line 182
    .line 183
    move-object v2, v3

    .line 184
    move-object v3, v0

    .line 185
    invoke-static/range {v2 .. v23}, Lw0/S5;->c(Lz1/c;LO0/i;JJJLK1/h;JIZIILjava/util/Map;Loi/l;Lz1/X;Lz0/n;III)V

    .line 186
    .line 187
    .line 188
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 189
    .line 190
    return-object v0
.end method
