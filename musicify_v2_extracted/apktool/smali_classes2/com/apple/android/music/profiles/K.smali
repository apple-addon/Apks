.class public final Lcom/apple/android/music/profiles/K;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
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
.field public final synthetic a:Lcom/apple/android/music/profiles/W$d;

.field public final synthetic b:Lz1/c;

.field public final synthetic c:Lcom/apple/android/music/profiles/D;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/profiles/W$d;Lz1/c;Lcom/apple/android/music/profiles/D;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/profiles/K;->a:Lcom/apple/android/music/profiles/W$d;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/profiles/K;->b:Lz1/c;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/profiles/K;->c:Lcom/apple/android/music/profiles/D;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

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
    goto/16 :goto_2

    .line 34
    .line 35
    :cond_1
    :goto_0
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 36
    .line 37
    sget-object p2, LS/e;->c:LS/e$l;

    .line 38
    .line 39
    sget-object p3, LO0/c$a;->m:LO0/e$a;

    .line 40
    .line 41
    const/4 v0, 0x0

    .line 42
    invoke-static {p2, p3, v4, v0}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    invoke-interface {v4}, Lz0/n;->m()J

    .line 47
    .line 48
    .line 49
    move-result-wide v1

    .line 50
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 51
    .line 52
    .line 53
    move-result p3

    .line 54
    invoke-interface {v4}, Lz0/n;->q()Lz0/J0;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-static {p1, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    sget-object v2, Lo1/g;->I:Lo1/g$a;

    .line 63
    .line 64
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    sget-object v2, Lo1/g$a;->b:Lo1/E$a;

    .line 68
    .line 69
    invoke-interface {v4}, Lz0/n;->k()Lz0/c;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    if-eqz v3, :cond_6

    .line 74
    .line 75
    invoke-interface {v4}, Lz0/n;->G()V

    .line 76
    .line 77
    .line 78
    invoke-interface {v4}, Lz0/n;->g()Z

    .line 79
    .line 80
    .line 81
    move-result v3

    .line 82
    if-eqz v3, :cond_2

    .line 83
    .line 84
    invoke-interface {v4, v2}, Lz0/n;->H(Loi/a;)V

    .line 85
    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_2
    invoke-interface {v4}, Lz0/n;->r()V

    .line 89
    .line 90
    .line 91
    :goto_1
    sget-object v2, Lo1/g$a;->f:Lo1/g$a$c;

    .line 92
    .line 93
    invoke-static {p2, v2, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 94
    .line 95
    .line 96
    sget-object p2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 97
    .line 98
    invoke-static {v1, p2, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 99
    .line 100
    .line 101
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    sget-object p3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 106
    .line 107
    invoke-static {v4, p2, p3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 108
    .line 109
    .line 110
    sget-object p2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 111
    .line 112
    invoke-static {v4, p2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 113
    .line 114
    .line 115
    sget-object p2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 116
    .line 117
    invoke-static {p1, p2, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 118
    .line 119
    .line 120
    const p1, 0x591250bc

    .line 121
    .line 122
    .line 123
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 124
    .line 125
    .line 126
    iget-object p1, p0, Lcom/apple/android/music/profiles/K;->a:Lcom/apple/android/music/profiles/W$d;

    .line 127
    .line 128
    iget-object p2, p1, Lcom/apple/android/music/profiles/W$d;->c:Lcom/apple/android/music/profiles/d0;

    .line 129
    .line 130
    iget-boolean p3, p2, Lcom/apple/android/music/profiles/d0;->f:Z

    .line 131
    .line 132
    if-eqz p3, :cond_3

    .line 133
    .line 134
    invoke-static {p2, v4, v0}, Lcom/apple/android/music/profiles/e0;->b(Lcom/apple/android/music/profiles/d0;Lz0/n;I)V

    .line 135
    .line 136
    .line 137
    :cond_3
    invoke-interface {v4}, Lz0/n;->J()V

    .line 138
    .line 139
    .line 140
    const p2, 0x59127471

    .line 141
    .line 142
    .line 143
    invoke-interface {v4, p2}, Lz0/n;->P(I)V

    .line 144
    .line 145
    .line 146
    invoke-interface {v4, p1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result p2

    .line 150
    iget-object p3, p0, Lcom/apple/android/music/profiles/K;->c:Lcom/apple/android/music/profiles/D;

    .line 151
    .line 152
    invoke-interface {v4, p3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    or-int/2addr p2, v0

    .line 157
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    if-nez p2, :cond_4

    .line 162
    .line 163
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 164
    .line 165
    if-ne v0, p2, :cond_5

    .line 166
    .line 167
    :cond_4
    new-instance v0, Lcom/apple/android/music/profiles/J;

    .line 168
    .line 169
    const/4 p2, 0x0

    .line 170
    invoke-direct {v0, p1, p2, p3}, Lcom/apple/android/music/profiles/J;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    invoke-interface {v4, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    :cond_5
    move-object v3, v0

    .line 177
    check-cast v3, Loi/a;

    .line 178
    .line 179
    invoke-interface {v4}, Lz0/n;->J()V

    .line 180
    .line 181
    .line 182
    const/4 v0, 0x0

    .line 183
    const/4 v5, 0x0

    .line 184
    iget-object v1, p1, Lcom/apple/android/music/profiles/W$d;->c:Lcom/apple/android/music/profiles/d0;

    .line 185
    .line 186
    iget-object v2, p0, Lcom/apple/android/music/profiles/K;->b:Lz1/c;

    .line 187
    .line 188
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/profiles/e0;->a(LO0/i$a;Lcom/apple/android/music/profiles/d0;Lz1/c;Loi/a;Lz0/n;I)V

    .line 189
    .line 190
    .line 191
    invoke-interface {v4}, Lz0/n;->u()V

    .line 192
    .line 193
    .line 194
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 195
    .line 196
    return-object p0

    .line 197
    :cond_6
    invoke-static {}, LNj/K;->g()V

    .line 198
    .line 199
    .line 200
    const/4 p0, 0x0

    .line 201
    throw p0
.end method
