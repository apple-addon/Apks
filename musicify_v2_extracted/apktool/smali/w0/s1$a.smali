.class public final Lw0/s1$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw0/s1;->a(Lw0/x;Lz0/n;I)V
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
.field public final synthetic a:Lw0/x;


# direct methods
.method public constructor <init>(Lw0/x;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/s1$a;->a:Lw0/x;

    .line 5
    .line 6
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
    and-int/lit8 v0, p2, 0x3

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    const/4 v2, 0x2

    .line 13
    const/4 v3, 0x1

    .line 14
    if-eq v0, v2, :cond_0

    .line 15
    .line 16
    move v0, v3

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v0, v1

    .line 19
    :goto_0
    and-int/2addr p2, v3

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
    const p2, 0x7f14068c

    .line 27
    .line 28
    .line 29
    invoke-static {p1, p2}, LB3/h;->l(Lz0/n;I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    iget-object p0, p0, Lw0/s1$a;->a:Lw0/x;

    .line 34
    .line 35
    sget v0, Lw0/l;->a:F

    .line 36
    .line 37
    sget v2, Lw0/l;->b:F

    .line 38
    .line 39
    const/4 v4, 0x0

    .line 40
    const/16 v5, 0xa

    .line 41
    .line 42
    iget-object v6, p0, Lw0/x;->b:LO0/i;

    .line 43
    .line 44
    invoke-static {v6, v0, v4, v2, v5}, LS/f1;->r(LO0/i;FFFI)LO0/i;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 49
    .line 50
    invoke-interface {p1, p2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    if-nez v4, :cond_1

    .line 59
    .line 60
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 61
    .line 62
    if-ne v5, v4, :cond_2

    .line 63
    .line 64
    :cond_1
    new-instance v5, Lcom/apple/android/music/collection/mediaapi/fragment/f0;

    .line 65
    .line 66
    const/4 v4, 0x1

    .line 67
    invoke-direct {v5, p2, v4}, Lcom/apple/android/music/collection/mediaapi/fragment/f0;-><init>(Ljava/lang/String;I)V

    .line 68
    .line 69
    .line 70
    invoke-interface {p1, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    :cond_2
    check-cast v5, Loi/l;

    .line 74
    .line 75
    invoke-static {v2, v1, v5}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    invoke-interface {v0, p2}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    sget-object v0, LO0/c$a;->a:LO0/e;

    .line 84
    .line 85
    invoke-static {v0, v3}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-interface {p1}, Lz0/n;->K()I

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    invoke-static {p2, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 102
    .line 103
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 104
    .line 105
    .line 106
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 107
    .line 108
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 109
    .line 110
    .line 111
    move-result-object v5

    .line 112
    if-eqz v5, :cond_6

    .line 113
    .line 114
    invoke-interface {p1}, Lz0/n;->G()V

    .line 115
    .line 116
    .line 117
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 118
    .line 119
    .line 120
    move-result v5

    .line 121
    if-eqz v5, :cond_3

    .line 122
    .line 123
    invoke-interface {p1, v4}, Lz0/n;->H(Loi/a;)V

    .line 124
    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_3
    invoke-interface {p1}, Lz0/n;->r()V

    .line 128
    .line 129
    .line 130
    :goto_1
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 131
    .line 132
    invoke-static {v0, v4, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 133
    .line 134
    .line 135
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 136
    .line 137
    invoke-static {v3, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 138
    .line 139
    .line 140
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 141
    .line 142
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 143
    .line 144
    .line 145
    move-result v3

    .line 146
    if-nez v3, :cond_4

    .line 147
    .line 148
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v3

    .line 160
    if-nez v3, :cond_5

    .line 161
    .line 162
    :cond_4
    invoke-static {v2, p1, v2, v0}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 163
    .line 164
    .line 165
    :cond_5
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 166
    .line 167
    invoke-static {p2, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 168
    .line 169
    .line 170
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 171
    .line 172
    .line 173
    move-result-object p2

    .line 174
    iget-object p0, p0, Lw0/x;->d:LH0/h;

    .line 175
    .line 176
    invoke-virtual {p0, p1, p2}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    invoke-interface {p1}, Lz0/n;->u()V

    .line 180
    .line 181
    .line 182
    goto :goto_2

    .line 183
    :cond_6
    invoke-static {}, LNj/K;->g()V

    .line 184
    .line 185
    .line 186
    const/4 p0, 0x0

    .line 187
    throw p0

    .line 188
    :cond_7
    invoke-interface {p1}, Lz0/n;->I()V

    .line 189
    .line 190
    .line 191
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 192
    .line 193
    return-object p0
.end method
