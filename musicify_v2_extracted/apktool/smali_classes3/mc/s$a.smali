.class public final Lmc/s$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lmc/s;->f1(Lz0/n;I)V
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


# instance fields
.field public final synthetic a:Lmc/s;


# direct methods
.method public constructor <init>(Lmc/s;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lmc/s$a;->a:Lmc/s;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    and-int/lit8 p2, p2, 0x3

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    if-ne p2, v0, :cond_1

    .line 13
    .line 14
    invoke-interface {p1}, Lz0/n;->j()Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-nez p2, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-interface {p1}, Lz0/n;->I()V

    .line 22
    .line 23
    .line 24
    goto/16 :goto_3

    .line 25
    .line 26
    :cond_1
    :goto_0
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 27
    .line 28
    const/high16 v0, 0x3f800000    # 1.0f

    .line 29
    .line 30
    invoke-static {p2, v0}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    sget v1, Loc/b;->b:F

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    const/4 v3, 0x1

    .line 38
    invoke-static {v0, v2, v1, v3}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    sget-object v1, LO0/c$a;->e:LO0/e;

    .line 43
    .line 44
    const/4 v4, 0x0

    .line 45
    invoke-static {v1, v4}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-interface {p1}, Lz0/n;->m()J

    .line 50
    .line 51
    .line 52
    move-result-wide v5

    .line 53
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    invoke-static {v0, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    sget-object v7, Lo1/g;->I:Lo1/g$a;

    .line 66
    .line 67
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 71
    .line 72
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 73
    .line 74
    .line 75
    move-result-object v8

    .line 76
    const/4 v9, 0x0

    .line 77
    if-eqz v8, :cond_5

    .line 78
    .line 79
    invoke-interface {p1}, Lz0/n;->G()V

    .line 80
    .line 81
    .line 82
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 83
    .line 84
    .line 85
    move-result v8

    .line 86
    if-eqz v8, :cond_2

    .line 87
    .line 88
    invoke-interface {p1, v7}, Lz0/n;->H(Loi/a;)V

    .line 89
    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_2
    invoke-interface {p1}, Lz0/n;->r()V

    .line 93
    .line 94
    .line 95
    :goto_1
    sget-object v8, Lo1/g$a;->f:Lo1/g$a$c;

    .line 96
    .line 97
    invoke-static {v1, v8, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 98
    .line 99
    .line 100
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 101
    .line 102
    invoke-static {v6, v1, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 103
    .line 104
    .line 105
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 110
    .line 111
    invoke-static {p1, v5, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 112
    .line 113
    .line 114
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 115
    .line 116
    invoke-static {p1, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 117
    .line 118
    .line 119
    sget-object v10, Lo1/g$a;->d:Lo1/g$a$d;

    .line 120
    .line 121
    invoke-static {v0, v10, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 122
    .line 123
    .line 124
    sget v0, Loc/b;->a:F

    .line 125
    .line 126
    invoke-static {p2, v2, v0, v3}, LS/f1;->t(LO0/i;FFI)LO0/i;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    const v0, 0x3f59999a    # 0.85f

    .line 131
    .line 132
    .line 133
    invoke-static {p2, v0}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 134
    .line 135
    .line 136
    move-result-object p2

    .line 137
    sget-object v0, LO0/c$a;->a:LO0/e;

    .line 138
    .line 139
    invoke-static {v0, v4}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    invoke-interface {p1}, Lz0/n;->m()J

    .line 144
    .line 145
    .line 146
    move-result-wide v2

    .line 147
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 148
    .line 149
    .line 150
    move-result v2

    .line 151
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    invoke-static {p2, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 156
    .line 157
    .line 158
    move-result-object p2

    .line 159
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 160
    .line 161
    .line 162
    move-result-object v4

    .line 163
    if-eqz v4, :cond_4

    .line 164
    .line 165
    invoke-interface {p1}, Lz0/n;->G()V

    .line 166
    .line 167
    .line 168
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 169
    .line 170
    .line 171
    move-result v4

    .line 172
    if-eqz v4, :cond_3

    .line 173
    .line 174
    invoke-interface {p1, v7}, Lz0/n;->H(Loi/a;)V

    .line 175
    .line 176
    .line 177
    goto :goto_2

    .line 178
    :cond_3
    invoke-interface {p1}, Lz0/n;->r()V

    .line 179
    .line 180
    .line 181
    :goto_2
    invoke-static {v0, v8, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 182
    .line 183
    .line 184
    invoke-static {v3, v1, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 185
    .line 186
    .line 187
    invoke-static {v2, p1, v6, p1, v5}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 188
    .line 189
    .line 190
    invoke-static {p2, v10, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 191
    .line 192
    .line 193
    iget-object p0, p0, Lmc/s$a;->a:Lmc/s;

    .line 194
    .line 195
    invoke-virtual {p0, p1}, Lmc/s;->g1(Lz0/n;)V

    .line 196
    .line 197
    .line 198
    invoke-interface {p1}, Lz0/n;->u()V

    .line 199
    .line 200
    .line 201
    invoke-interface {p1}, Lz0/n;->u()V

    .line 202
    .line 203
    .line 204
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 205
    .line 206
    return-object p0

    .line 207
    :cond_4
    invoke-static {}, LNj/K;->g()V

    .line 208
    .line 209
    .line 210
    throw v9

    .line 211
    :cond_5
    invoke-static {}, LNj/K;->g()V

    .line 212
    .line 213
    .line 214
    throw v9
.end method
