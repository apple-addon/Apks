.class public final Lk8/k1$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk8/k1;->b(Lj8/c;Loi/a;Loi/a;Lz0/n;I)V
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
.field public final synthetic a:Lj8/c;

.field public final synthetic b:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lj8/c;Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lj8/c;",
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
    iput-object p1, p0, Lk8/k1$b;->a:Lj8/c;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/k1$b;->b:Loi/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v4}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v4}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_2

    .line 26
    .line 27
    :cond_1
    :goto_0
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 28
    .line 29
    sget p2, Lk8/Y0;->a:F

    .line 30
    .line 31
    sget v0, Lk8/Y0;->b:F

    .line 32
    .line 33
    invoke-static {p1, p2, v0}, LS/f1;->a(LO0/i;FF)LO0/i;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 38
    .line 39
    invoke-interface {v4, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Lbc/a;

    .line 44
    .line 45
    iget-wide v0, v0, Lbc/a;->q:J

    .line 46
    .line 47
    sget-object v2, LRb/n;->f:Lz0/E1;

    .line 48
    .line 49
    invoke-interface {v4, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    check-cast v2, Lbc/f;

    .line 54
    .line 55
    iget-object v2, v2, Lbc/f;->a:La0/g;

    .line 56
    .line 57
    invoke-static {p2, v0, v1, v2}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    sget-object v0, LS/e;->c:LS/e$l;

    .line 62
    .line 63
    sget-object v1, LO0/c$a;->m:LO0/e$a;

    .line 64
    .line 65
    const/4 v2, 0x0

    .line 66
    invoke-static {v0, v1, v4, v2}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-interface {v4}, Lz0/n;->m()J

    .line 71
    .line 72
    .line 73
    move-result-wide v1

    .line 74
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    invoke-interface {v4}, Lz0/n;->q()Lz0/J0;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-static {p2, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    sget-object v3, Lo1/g;->I:Lo1/g$a;

    .line 87
    .line 88
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 89
    .line 90
    .line 91
    sget-object v3, Lo1/g$a;->b:Lo1/E$a;

    .line 92
    .line 93
    invoke-interface {v4}, Lz0/n;->k()Lz0/c;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    if-eqz v5, :cond_5

    .line 98
    .line 99
    invoke-interface {v4}, Lz0/n;->G()V

    .line 100
    .line 101
    .line 102
    invoke-interface {v4}, Lz0/n;->g()Z

    .line 103
    .line 104
    .line 105
    move-result v5

    .line 106
    if-eqz v5, :cond_2

    .line 107
    .line 108
    invoke-interface {v4, v3}, Lz0/n;->H(Loi/a;)V

    .line 109
    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_2
    invoke-interface {v4}, Lz0/n;->r()V

    .line 113
    .line 114
    .line 115
    :goto_1
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 116
    .line 117
    invoke-static {v0, v3, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 118
    .line 119
    .line 120
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 121
    .line 122
    invoke-static {v2, v0, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 123
    .line 124
    .line 125
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 130
    .line 131
    invoke-static {v4, v0, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 132
    .line 133
    .line 134
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 135
    .line 136
    invoke-static {v4, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 137
    .line 138
    .line 139
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 140
    .line 141
    invoke-static {p2, v0, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 142
    .line 143
    .line 144
    sget-object p2, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 145
    .line 146
    invoke-interface {v4, p2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object p2

    .line 150
    check-cast p2, Landroid/content/res/Configuration;

    .line 151
    .line 152
    const v0, 0x9d303a

    .line 153
    .line 154
    .line 155
    invoke-interface {v4, v0}, Lz0/n;->P(I)V

    .line 156
    .line 157
    .line 158
    invoke-interface {v4, p2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    if-nez v0, :cond_3

    .line 167
    .line 168
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 169
    .line 170
    if-ne v1, v0, :cond_4

    .line 171
    .line 172
    :cond_3
    iget p2, p2, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 173
    .line 174
    int-to-float p2, p2

    .line 175
    const v0, 0x3f4ccccd    # 0.8f

    .line 176
    .line 177
    .line 178
    mul-float/2addr p2, v0

    .line 179
    new-instance v1, LO1/f;

    .line 180
    .line 181
    invoke-direct {v1, p2}, LO1/f;-><init>(F)V

    .line 182
    .line 183
    .line 184
    invoke-interface {v4, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    :cond_4
    check-cast v1, LO1/f;

    .line 188
    .line 189
    iget v2, v1, LO1/f;->a:F

    .line 190
    .line 191
    invoke-interface {v4}, Lz0/n;->J()V

    .line 192
    .line 193
    .line 194
    const/4 v1, 0x1

    .line 195
    const/16 v5, 0x30

    .line 196
    .line 197
    iget-object v0, p0, Lk8/k1$b;->a:Lj8/c;

    .line 198
    .line 199
    iget-object v3, p0, Lk8/k1$b;->b:Loi/a;

    .line 200
    .line 201
    invoke-static/range {v0 .. v5}, Lk8/W0;->a(Lj8/c;ZFLoi/a;Lz0/n;I)V

    .line 202
    .line 203
    .line 204
    sget p0, Lac/c;->a:F

    .line 205
    .line 206
    invoke-static {p1, p0}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 207
    .line 208
    .line 209
    move-result-object p0

    .line 210
    invoke-static {p0, v4}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 211
    .line 212
    .line 213
    invoke-interface {v4}, Lz0/n;->u()V

    .line 214
    .line 215
    .line 216
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 217
    .line 218
    return-object p0

    .line 219
    :cond_5
    invoke-static {}, LNj/K;->g()V

    .line 220
    .line 221
    .line 222
    const/4 p0, 0x0

    .line 223
    throw p0
.end method
