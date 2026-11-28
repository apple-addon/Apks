.class public final Lcom/apple/android/music/ui/modal/o;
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
.field public final synthetic a:LH0/h;

.field public final synthetic b:Loi/p;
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

.field public final synthetic c:LH0/h;


# direct methods
.method public constructor <init>(LH0/h;Loi/p;LH0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/ui/modal/o;->a:LH0/h;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/ui/modal/o;->b:Loi/p;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/ui/modal/o;->c:LH0/h;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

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
    goto/16 :goto_2

    .line 25
    .line 26
    :cond_1
    :goto_0
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 27
    .line 28
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 29
    .line 30
    invoke-interface {p1, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Lbc/a;

    .line 35
    .line 36
    iget-wide v0, v0, Lbc/a;->q:J

    .line 37
    .line 38
    sget-object v2, LRb/n;->f:Lz0/E1;

    .line 39
    .line 40
    invoke-interface {p1, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast v2, Lbc/f;

    .line 45
    .line 46
    iget-object v2, v2, Lbc/f;->a:La0/g;

    .line 47
    .line 48
    invoke-static {p2, v0, v1, v2}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    sget v1, Lac/c;->a:F

    .line 53
    .line 54
    invoke-static {v0, v1}, LS/O0;->f(LO0/i;F)LO0/i;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    sget-object v1, LS/e;->c:LS/e$l;

    .line 59
    .line 60
    sget-object v2, LO0/c$a;->m:LO0/e$a;

    .line 61
    .line 62
    const/4 v3, 0x0

    .line 63
    invoke-static {v1, v2, p1, v3}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-interface {p1}, Lz0/n;->m()J

    .line 68
    .line 69
    .line 70
    move-result-wide v4

    .line 71
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    invoke-static {v0, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    sget-object v5, Lo1/g;->I:Lo1/g$a;

    .line 84
    .line 85
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    .line 87
    .line 88
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 89
    .line 90
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    if-eqz v6, :cond_5

    .line 95
    .line 96
    invoke-interface {p1}, Lz0/n;->G()V

    .line 97
    .line 98
    .line 99
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 100
    .line 101
    .line 102
    move-result v6

    .line 103
    if-eqz v6, :cond_2

    .line 104
    .line 105
    invoke-interface {p1, v5}, Lz0/n;->H(Loi/a;)V

    .line 106
    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_2
    invoke-interface {p1}, Lz0/n;->r()V

    .line 110
    .line 111
    .line 112
    :goto_1
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 113
    .line 114
    invoke-static {v1, v5, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 115
    .line 116
    .line 117
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 118
    .line 119
    invoke-static {v4, v1, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 120
    .line 121
    .line 122
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 127
    .line 128
    invoke-static {p1, v1, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 129
    .line 130
    .line 131
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 132
    .line 133
    invoke-static {p1, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 134
    .line 135
    .line 136
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 137
    .line 138
    invoke-static {v0, v1, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 139
    .line 140
    .line 141
    sget-object v0, LS/B;->a:LS/B;

    .line 142
    .line 143
    const v1, 0x236574fe

    .line 144
    .line 145
    .line 146
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 147
    .line 148
    .line 149
    const/high16 v1, 0x3f800000    # 1.0f

    .line 150
    .line 151
    iget-object v2, p0, Lcom/apple/android/music/ui/modal/o;->a:LH0/h;

    .line 152
    .line 153
    if-eqz v2, :cond_3

    .line 154
    .line 155
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 156
    .line 157
    .line 158
    move-result-object v4

    .line 159
    invoke-virtual {v2, p1, v4}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    invoke-static {p2, v1}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    sget v4, Lac/c;->b:F

    .line 167
    .line 168
    invoke-static {v2, v4}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 169
    .line 170
    .line 171
    move-result-object v2

    .line 172
    invoke-static {v2, p1}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 173
    .line 174
    .line 175
    :cond_3
    invoke-interface {p1}, Lz0/n;->J()V

    .line 176
    .line 177
    .line 178
    const v2, 0x2365971b

    .line 179
    .line 180
    .line 181
    invoke-interface {p1, v2}, Lz0/n;->P(I)V

    .line 182
    .line 183
    .line 184
    iget-object v2, p0, Lcom/apple/android/music/ui/modal/o;->b:Loi/p;

    .line 185
    .line 186
    if-eqz v2, :cond_4

    .line 187
    .line 188
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 189
    .line 190
    .line 191
    move-result-object v3

    .line 192
    invoke-interface {v2, p1, v3}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    invoke-static {p2, v1}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 196
    .line 197
    .line 198
    move-result-object p2

    .line 199
    sget v1, Lac/c;->c:F

    .line 200
    .line 201
    invoke-static {p2, v1}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 202
    .line 203
    .line 204
    move-result-object p2

    .line 205
    invoke-static {p2, p1}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 206
    .line 207
    .line 208
    :cond_4
    invoke-interface {p1}, Lz0/n;->J()V

    .line 209
    .line 210
    .line 211
    const/4 p2, 0x6

    .line 212
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 213
    .line 214
    .line 215
    move-result-object p2

    .line 216
    iget-object p0, p0, Lcom/apple/android/music/ui/modal/o;->c:LH0/h;

    .line 217
    .line 218
    invoke-virtual {p0, v0, p1, p2}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    invoke-interface {p1}, Lz0/n;->u()V

    .line 222
    .line 223
    .line 224
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 225
    .line 226
    return-object p0

    .line 227
    :cond_5
    invoke-static {}, LNj/K;->g()V

    .line 228
    .line 229
    .line 230
    const/4 p0, 0x0

    .line 231
    throw p0
.end method
