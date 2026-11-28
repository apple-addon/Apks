.class public final Lcom/apple/android/music/newtab/e$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/newtab/e;->a(Lcom/apple/android/music/newtab/f;Loi/p;Loi/q;Loi/q;Loi/a;Loi/a;LZb/g;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LU/d;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/newtab/e$b;->a:Loi/a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, LU/d;

    .line 2
    .line 3
    move-object v4, p2

    .line 4
    check-cast v4, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const-string p3, "$this$item"

    .line 13
    .line 14
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    and-int/lit8 p1, p2, 0x11

    .line 18
    .line 19
    const/16 p2, 0x10

    .line 20
    .line 21
    if-ne p1, p2, :cond_1

    .line 22
    .line 23
    invoke-interface {v4}, Lz0/n;->j()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-interface {v4}, Lz0/n;->I()V

    .line 31
    .line 32
    .line 33
    goto/16 :goto_4

    .line 34
    .line 35
    :cond_1
    :goto_0
    const p1, 0x47384f3

    .line 36
    .line 37
    .line 38
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 39
    .line 40
    .line 41
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 46
    .line 47
    if-ne p1, p2, :cond_2

    .line 48
    .line 49
    sget-object p1, Lja/a1;->a:Lja/a1;

    .line 50
    .line 51
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    sget-object p3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 59
    .line 60
    sget-object v0, Lja/a1;->u:LO2/e$a;

    .line 61
    .line 62
    invoke-virtual {p1, v0, p3}, Lja/E0;->c(LO2/e$a;Ljava/lang/Object;)LQj/g;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-interface {v4, p1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    :cond_2
    check-cast p1, LQj/g;

    .line 70
    .line 71
    invoke-interface {v4}, Lz0/n;->J()V

    .line 72
    .line 73
    .line 74
    sget-object p3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 75
    .line 76
    const/16 v0, 0x30

    .line 77
    .line 78
    invoke-static {p1, p3, v4, v0}, Lq3/b;->b(LQj/g;Ljava/lang/Object;Lz0/n;I)Lz0/t0;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    const p3, 0x4739eb6

    .line 83
    .line 84
    .line 85
    invoke-interface {v4, p3}, Lz0/n;->P(I)V

    .line 86
    .line 87
    .line 88
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p3

    .line 92
    const-string v1, ""

    .line 93
    .line 94
    if-ne p3, p2, :cond_3

    .line 95
    .line 96
    sget-object p2, Lja/a1;->a:Lja/a1;

    .line 97
    .line 98
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    .line 100
    .line 101
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    sget-object p3, Lja/a1;->r:LO2/e$a;

    .line 106
    .line 107
    invoke-virtual {p2, p3, v1}, Lja/E0;->c(LO2/e$a;Ljava/lang/Object;)LQj/g;

    .line 108
    .line 109
    .line 110
    move-result-object p3

    .line 111
    invoke-interface {v4, p3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    :cond_3
    check-cast p3, LQj/g;

    .line 115
    .line 116
    invoke-interface {v4}, Lz0/n;->J()V

    .line 117
    .line 118
    .line 119
    invoke-static {p3, v1, v4, v0}, Lq3/b;->b(LQj/g;Ljava/lang/Object;Lz0/n;I)Lz0/t0;

    .line 120
    .line 121
    .line 122
    move-result-object p2

    .line 123
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    check-cast p1, Ljava/lang/Boolean;

    .line 128
    .line 129
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 130
    .line 131
    .line 132
    move-result p1

    .line 133
    if-nez p1, :cond_5

    .line 134
    .line 135
    const p1, -0x75fc1bc8

    .line 136
    .line 137
    .line 138
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 139
    .line 140
    .line 141
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    check-cast p1, Ljava/lang/String;

    .line 146
    .line 147
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 148
    .line 149
    .line 150
    move-result p2

    .line 151
    if-nez p2, :cond_4

    .line 152
    .line 153
    const p1, 0x7f14040e

    .line 154
    .line 155
    .line 156
    invoke-static {v4, p1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    :cond_4
    invoke-interface {v4}, Lz0/n;->J()V

    .line 161
    .line 162
    .line 163
    :goto_1
    move-object v1, p1

    .line 164
    goto :goto_2

    .line 165
    :cond_5
    const p1, -0x75f9a8c2

    .line 166
    .line 167
    .line 168
    const p2, 0x7f14040d

    .line 169
    .line 170
    .line 171
    invoke-static {v4, p1, p2, v4}, LC3/k;->b(Lz0/n;IILz0/n;)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    goto :goto_1

    .line 176
    :goto_2
    sget p1, LSb/f4;->a:F

    .line 177
    .line 178
    invoke-static {v4}, LRb/I;->a(Lz0/n;)Z

    .line 179
    .line 180
    .line 181
    move-result p2

    .line 182
    if-eqz p2, :cond_6

    .line 183
    .line 184
    sget p2, Lw0/k6;->a:F

    .line 185
    .line 186
    goto :goto_3

    .line 187
    :cond_6
    const/4 p2, 0x0

    .line 188
    int-to-float p2, p2

    .line 189
    :goto_3
    add-float/2addr p2, p1

    .line 190
    sget-object p3, LO0/i$a;->a:LO0/i$a;

    .line 191
    .line 192
    sget-object v0, LRb/n;->c:Lz0/E1;

    .line 193
    .line 194
    invoke-interface {v4, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    check-cast v2, Lbc/l;

    .line 199
    .line 200
    iget v2, v2, Lbc/l;->b:F

    .line 201
    .line 202
    invoke-interface {v4, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    check-cast v0, Lbc/l;

    .line 207
    .line 208
    iget v0, v0, Lbc/l;->b:F

    .line 209
    .line 210
    invoke-static {p3, v2, p2, v0, p1}, LS/O0;->i(LO0/i;FFFF)LO0/i;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    const/high16 p2, 0x3f800000    # 1.0f

    .line 215
    .line 216
    invoke-static {p1, p2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    const/4 v5, 0x0

    .line 221
    const/4 v6, 0x4

    .line 222
    const/4 v2, 0x0

    .line 223
    iget-object v3, p0, Lcom/apple/android/music/newtab/e$b;->a:Loi/a;

    .line 224
    .line 225
    invoke-static/range {v0 .. v6}, LSb/e4;->a(LO0/i;Ljava/lang/String;LSb/g4;Loi/a;Lz0/n;II)V

    .line 226
    .line 227
    .line 228
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 229
    .line 230
    return-object p0
.end method
