.class public final Lw0/m5$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw0/m5;->a(LO0/i;LV0/f0;JJFFLK/M;Loi/p;Lz0/n;II)V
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
.field public final synthetic a:LO0/i;

.field public final synthetic b:LV0/f0;

.field public final synthetic c:J

.field public final synthetic d:F

.field public final synthetic e:LK/M;

.field public final synthetic f:F

.field public final synthetic g:Loi/p;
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


# direct methods
.method public constructor <init>(LO0/i;LV0/f0;JFLK/M;FLoi/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "LV0/f0;",
            "JF",
            "LK/M;",
            "F",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/m5$a;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/m5$a;->b:LV0/f0;

    .line 7
    .line 8
    iput-wide p3, p0, Lw0/m5$a;->c:J

    .line 9
    .line 10
    iput p5, p0, Lw0/m5$a;->d:F

    .line 11
    .line 12
    iput-object p6, p0, Lw0/m5$a;->e:LK/M;

    .line 13
    .line 14
    iput p7, p0, Lw0/m5$a;->f:F

    .line 15
    .line 16
    iput-object p8, p0, Lw0/m5$a;->g:Loi/p;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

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
    and-int/lit8 v0, p2, 0x3

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    const/4 v2, 0x1

    .line 13
    const/4 v3, 0x0

    .line 14
    if-eq v0, v1, :cond_0

    .line 15
    .line 16
    move v0, v2

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v0, v3

    .line 19
    :goto_0
    and-int/2addr p2, v2

    .line 20
    invoke-interface {p1, p2, v0}, Lz0/n;->s(IZ)Z

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    if-eqz p2, :cond_7

    .line 25
    .line 26
    iget-wide v0, p0, Lw0/m5$a;->c:J

    .line 27
    .line 28
    iget p2, p0, Lw0/m5$a;->d:F

    .line 29
    .line 30
    invoke-static {v0, v1, p2, p1}, Lw0/m5;->e(JFLz0/n;)J

    .line 31
    .line 32
    .line 33
    move-result-wide v6

    .line 34
    sget-object p2, Lp1/o0;->h:Lz0/E1;

    .line 35
    .line 36
    invoke-interface {p1, p2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    iget v0, p0, Lw0/m5$a;->f:F

    .line 41
    .line 42
    check-cast p2, LO1/c;

    .line 43
    .line 44
    invoke-interface {p2, v0}, LO1/c;->A1(F)F

    .line 45
    .line 46
    .line 47
    move-result v9

    .line 48
    iget-object v8, p0, Lw0/m5$a;->e:LK/M;

    .line 49
    .line 50
    iget-object v4, p0, Lw0/m5$a;->a:LO0/i;

    .line 51
    .line 52
    iget-object v5, p0, Lw0/m5$a;->b:LV0/f0;

    .line 53
    .line 54
    invoke-static/range {v4 .. v9}, Lw0/m5;->d(LO0/i;LV0/f0;JLK/M;F)LO0/i;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 63
    .line 64
    if-ne v0, v1, :cond_1

    .line 65
    .line 66
    new-instance v0, LK/D;

    .line 67
    .line 68
    const/16 v4, 0x8

    .line 69
    .line 70
    invoke-direct {v0, v4}, LK/D;-><init>(I)V

    .line 71
    .line 72
    .line 73
    invoke-interface {p1, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    :cond_1
    check-cast v0, Loi/l;

    .line 77
    .line 78
    invoke-static {p2, v3, v0}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 83
    .line 84
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    if-ne v4, v1, :cond_2

    .line 89
    .line 90
    sget-object v4, Lw0/l5;->a:Lw0/l5;

    .line 91
    .line 92
    invoke-interface {p1, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    :cond_2
    check-cast v4, Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

    .line 96
    .line 97
    invoke-static {p2, v0, v4}, Li1/M;->b(LO0/i;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)LO0/i;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    sget-object v0, LO0/c$a;->a:LO0/e;

    .line 102
    .line 103
    invoke-static {v0, v2}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-interface {p1}, Lz0/n;->K()I

    .line 108
    .line 109
    .line 110
    move-result v1

    .line 111
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    invoke-static {p2, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 116
    .line 117
    .line 118
    move-result-object p2

    .line 119
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 120
    .line 121
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 122
    .line 123
    .line 124
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 125
    .line 126
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 127
    .line 128
    .line 129
    move-result-object v5

    .line 130
    if-eqz v5, :cond_6

    .line 131
    .line 132
    invoke-interface {p1}, Lz0/n;->G()V

    .line 133
    .line 134
    .line 135
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 136
    .line 137
    .line 138
    move-result v5

    .line 139
    if-eqz v5, :cond_3

    .line 140
    .line 141
    invoke-interface {p1, v4}, Lz0/n;->H(Loi/a;)V

    .line 142
    .line 143
    .line 144
    goto :goto_1

    .line 145
    :cond_3
    invoke-interface {p1}, Lz0/n;->r()V

    .line 146
    .line 147
    .line 148
    :goto_1
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 149
    .line 150
    invoke-static {v0, v4, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 151
    .line 152
    .line 153
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 154
    .line 155
    invoke-static {v2, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 156
    .line 157
    .line 158
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 159
    .line 160
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 161
    .line 162
    .line 163
    move-result v2

    .line 164
    if-nez v2, :cond_4

    .line 165
    .line 166
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 171
    .line 172
    .line 173
    move-result-object v4

    .line 174
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v2

    .line 178
    if-nez v2, :cond_5

    .line 179
    .line 180
    :cond_4
    invoke-static {v1, p1, v1, v0}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 181
    .line 182
    .line 183
    :cond_5
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 184
    .line 185
    invoke-static {p2, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 186
    .line 187
    .line 188
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 189
    .line 190
    .line 191
    move-result-object p2

    .line 192
    iget-object p0, p0, Lw0/m5$a;->g:Loi/p;

    .line 193
    .line 194
    invoke-interface {p0, p1, p2}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    invoke-interface {p1}, Lz0/n;->u()V

    .line 198
    .line 199
    .line 200
    goto :goto_2

    .line 201
    :cond_6
    invoke-static {}, LNj/K;->g()V

    .line 202
    .line 203
    .line 204
    const/4 p0, 0x0

    .line 205
    throw p0

    .line 206
    :cond_7
    invoke-interface {p1}, Lz0/n;->I()V

    .line 207
    .line 208
    .line 209
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 210
    .line 211
    return-object p0
.end method
