.class public final Ls7/j;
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
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Z

.field public final synthetic c:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:J


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLoi/l;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z",
            "Loi/l<",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;J)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls7/j;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-boolean p2, p0, Ls7/j;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Ls7/j;->c:Loi/l;

    .line 9
    .line 10
    iput-wide p4, p0, Ls7/j;->d:J

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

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
    invoke-interface {v5}, Lz0/n;->j()Z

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
    invoke-interface {v5}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_2

    .line 26
    .line 27
    :cond_1
    :goto_0
    iget-object p1, p0, Ls7/j;->a:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-lez p1, :cond_7

    .line 34
    .line 35
    sget-object p1, LO0/c$a;->e:LO0/e;

    .line 36
    .line 37
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 38
    .line 39
    iget-boolean v0, p0, Ls7/j;->b:Z

    .line 40
    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    const/high16 v0, 0x3f800000    # 1.0f

    .line 44
    .line 45
    invoke-static {p2, v0}, LS/f1;->c(LO0/i;F)LO0/i;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    :cond_2
    move-object v6, p2

    .line 50
    const p2, 0x30046182

    .line 51
    .line 52
    .line 53
    invoke-interface {v5, p2}, Lz0/n;->P(I)V

    .line 54
    .line 55
    .line 56
    iget-object p2, p0, Ls7/j;->c:Loi/l;

    .line 57
    .line 58
    invoke-interface {v5, p2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    if-nez v0, :cond_3

    .line 67
    .line 68
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 69
    .line 70
    if-ne v1, v0, :cond_4

    .line 71
    .line 72
    :cond_3
    new-instance v1, LCk/e0;

    .line 73
    .line 74
    const/16 v0, 0xd

    .line 75
    .line 76
    invoke-direct {v1, p2, v0}, LCk/e0;-><init>(Ljava/lang/Object;I)V

    .line 77
    .line 78
    .line 79
    invoke-interface {v5, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    :cond_4
    move-object v10, v1

    .line 83
    check-cast v10, Loi/a;

    .line 84
    .line 85
    invoke-interface {v5}, Lz0/n;->J()V

    .line 86
    .line 87
    .line 88
    const/4 v8, 0x0

    .line 89
    const/16 v11, 0xf

    .line 90
    .line 91
    const/4 v7, 0x0

    .line 92
    const/4 v9, 0x0

    .line 93
    invoke-static/range {v6 .. v11}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    const/4 v0, 0x0

    .line 98
    invoke-static {p1, v0}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-interface {v5}, Lz0/n;->m()J

    .line 103
    .line 104
    .line 105
    move-result-wide v0

    .line 106
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    invoke-interface {v5}, Lz0/n;->q()Lz0/J0;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-static {p2, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 115
    .line 116
    .line 117
    move-result-object p2

    .line 118
    sget-object v2, Lo1/g;->I:Lo1/g$a;

    .line 119
    .line 120
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 121
    .line 122
    .line 123
    sget-object v2, Lo1/g$a;->b:Lo1/E$a;

    .line 124
    .line 125
    invoke-interface {v5}, Lz0/n;->k()Lz0/c;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    if-eqz v3, :cond_6

    .line 130
    .line 131
    invoke-interface {v5}, Lz0/n;->G()V

    .line 132
    .line 133
    .line 134
    invoke-interface {v5}, Lz0/n;->g()Z

    .line 135
    .line 136
    .line 137
    move-result v3

    .line 138
    if-eqz v3, :cond_5

    .line 139
    .line 140
    invoke-interface {v5, v2}, Lz0/n;->H(Loi/a;)V

    .line 141
    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_5
    invoke-interface {v5}, Lz0/n;->r()V

    .line 145
    .line 146
    .line 147
    :goto_1
    sget-object v2, Lo1/g$a;->f:Lo1/g$a$c;

    .line 148
    .line 149
    invoke-static {p1, v2, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 150
    .line 151
    .line 152
    sget-object p1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 153
    .line 154
    invoke-static {v1, p1, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 155
    .line 156
    .line 157
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 162
    .line 163
    invoke-static {v5, p1, v0}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 164
    .line 165
    .line 166
    sget-object p1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 167
    .line 168
    invoke-static {v5, p1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 169
    .line 170
    .line 171
    sget-object p1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 172
    .line 173
    invoke-static {p2, p1, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 174
    .line 175
    .line 176
    const p1, 0x7f080867

    .line 177
    .line 178
    .line 179
    const/4 p2, 0x6

    .line 180
    invoke-static {p1, v5, p2}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    const/16 v6, 0x38

    .line 185
    .line 186
    const/4 v7, 0x4

    .line 187
    const/4 v1, 0x0

    .line 188
    const/4 v2, 0x0

    .line 189
    iget-wide v3, p0, Ls7/j;->d:J

    .line 190
    .line 191
    invoke-static/range {v0 .. v7}, Lw0/R1;->b(LZ0/c;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 192
    .line 193
    .line 194
    invoke-interface {v5}, Lz0/n;->u()V

    .line 195
    .line 196
    .line 197
    goto :goto_2

    .line 198
    :cond_6
    invoke-static {}, LNj/K;->g()V

    .line 199
    .line 200
    .line 201
    const/4 p0, 0x0

    .line 202
    throw p0

    .line 203
    :cond_7
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 204
    .line 205
    return-object p0
.end method
