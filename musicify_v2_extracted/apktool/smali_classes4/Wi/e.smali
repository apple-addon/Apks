.class public abstract LWi/e;
.super LWi/f;
.source "MusicApp"

# interfaces
.implements Lqj/d;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<A:",
        "Ljava/lang/Object;",
        "C:",
        "Ljava/lang/Object;",
        ">",
        "LWi/f<",
        "TA;",
        "LWi/i<",
        "+TA;+TC;>;>;",
        "Lqj/d<",
        "TA;TC;>;"
    }
.end annotation


# instance fields
.field public final b:Ltj/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/g<",
            "LWi/u;",
            "LWi/i<",
            "TA;TC;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ltj/c;LJi/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, LWi/f;-><init>(LJi/g;)V

    .line 2
    .line 3
    .line 4
    new-instance p2, LWi/a;

    .line 5
    .line 6
    invoke-direct {p2, p0}, LWi/a;-><init>(LWi/e;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1, p2}, Ltj/c;->e(Loi/l;)Ltj/c$k;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, LWi/e;->b:Ltj/g;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final e(Lqj/H;LYi/m;Luj/z;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqj/H;",
            "LYi/m;",
            "Luj/z;",
            ")TC;"
        }
    .end annotation

    .line 1
    const-string v0, "proto"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v4, Lqj/c;->PROPERTY_GETTER:Lqj/c;

    .line 7
    .line 8
    sget-object v6, LWi/b;->a:LWi/b;

    .line 9
    .line 10
    move-object v1, p0

    .line 11
    move-object v2, p1

    .line 12
    move-object v3, p2

    .line 13
    move-object v5, p3

    .line 14
    invoke-virtual/range {v1 .. v6}, LWi/e;->s(Lqj/H;LYi/m;Lqj/c;Luj/z;Loi/p;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public final g(Lqj/H;LYi/m;Luj/z;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqj/H;",
            "LYi/m;",
            "Luj/z;",
            ")TC;"
        }
    .end annotation

    .line 1
    const-string v0, "proto"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v4, Lqj/c;->PROPERTY:Lqj/c;

    .line 7
    .line 8
    sget-object v6, LWi/c;->a:LWi/c;

    .line 9
    .line 10
    move-object v1, p0

    .line 11
    move-object v2, p1

    .line 12
    move-object v3, p2

    .line 13
    move-object v5, p3

    .line 14
    invoke-virtual/range {v1 .. v6}, LWi/e;->s(Lqj/H;LYi/m;Lqj/c;Luj/z;Loi/p;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public final s(Lqj/H;LYi/m;Lqj/c;Luj/z;Loi/p;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqj/H;",
            "LYi/m;",
            "Lqj/c;",
            "Luj/z;",
            "Loi/p<",
            "-",
            "LWi/i<",
            "+TA;+TC;>;-",
            "LWi/x;",
            "+TC;>;)TC;"
        }
    .end annotation

    .line 1
    sget-object v0, Laj/b;->B:Laj/b$a;

    .line 2
    .line 3
    iget v1, p2, LYi/m;->d:I

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object v5

    .line 9
    invoke-static {p2}, Lcj/h;->d(LYi/m;)Z

    .line 10
    .line 11
    .line 12
    move-result v6

    .line 13
    move-object v0, p0

    .line 14
    check-cast v0, LWi/j;

    .line 15
    .line 16
    iget-object v8, v0, LWi/j;->f:Lcj/e;

    .line 17
    .line 18
    iget-object v7, p0, LWi/f;->a:LJi/g;

    .line 19
    .line 20
    const/4 v3, 0x1

    .line 21
    const/4 v4, 0x1

    .line 22
    move-object v2, p1

    .line 23
    invoke-static/range {v2 .. v8}, LWi/f$b;->a(Lqj/H;ZZLjava/lang/Boolean;ZLJi/g;Lcj/e;)LWi/u;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const/4 v0, 0x0

    .line 28
    if-nez p1, :cond_2

    .line 29
    .line 30
    instance-of p1, v2, Lqj/H$a;

    .line 31
    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    move-object p1, v2

    .line 35
    check-cast p1, Lqj/H$a;

    .line 36
    .line 37
    iget-object p1, p1, Lqj/H;->c:LEi/b0;

    .line 38
    .line 39
    instance-of v1, p1, LWi/w;

    .line 40
    .line 41
    if-eqz v1, :cond_0

    .line 42
    .line 43
    check-cast p1, LWi/w;

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    move-object p1, v0

    .line 47
    :goto_0
    if-eqz p1, :cond_1

    .line 48
    .line 49
    iget-object p1, p1, LWi/w;->b:LWi/u;

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    move-object p1, v0

    .line 53
    :cond_2
    :goto_1
    if-nez p1, :cond_3

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_3
    invoke-interface {p1}, LWi/u;->b()LXi/a;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    iget-object v1, v1, LXi/a;->b:Lcj/e;

    .line 61
    .line 62
    sget-object v3, LWi/m;->e:Lcj/e;

    .line 63
    .line 64
    const-string v4, "version"

    .line 65
    .line 66
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    iget v4, v3, Laj/a;->b:I

    .line 70
    .line 71
    iget v5, v3, Laj/a;->c:I

    .line 72
    .line 73
    iget v3, v3, Laj/a;->d:I

    .line 74
    .line 75
    invoke-virtual {v1, v4, v5, v3}, Laj/a;->a(III)Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    iget-object v3, v2, Lqj/H;->b:Laj/g;

    .line 80
    .line 81
    iget-object v2, v2, Lqj/H;->a:Laj/c;

    .line 82
    .line 83
    invoke-static {p2, v2, v3, p3, v1}, LWi/f;->n(Lej/h$d;Laj/c;Laj/g;Lqj/c;Z)LWi/x;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    if-nez p2, :cond_4

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_4
    iget-object p0, p0, LWi/e;->b:Ltj/g;

    .line 91
    .line 92
    check-cast p0, Ltj/c$k;

    .line 93
    .line 94
    invoke-virtual {p0, p1}, Ltj/c$k;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    invoke-interface {p5, p0, p2}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    if-nez p0, :cond_5

    .line 103
    .line 104
    :goto_2
    return-object v0

    .line 105
    :cond_5
    invoke-static {p4}, LBi/w;->a(Luj/z;)Z

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    if-eqz p1, :cond_9

    .line 110
    .line 111
    check-cast p0, Lij/g;

    .line 112
    .line 113
    instance-of p1, p0, Lij/d;

    .line 114
    .line 115
    if-eqz p1, :cond_6

    .line 116
    .line 117
    new-instance p1, Lij/z;

    .line 118
    .line 119
    check-cast p0, Lij/d;

    .line 120
    .line 121
    iget-object p0, p0, Lij/g;->a:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast p0, Ljava/lang/Number;

    .line 124
    .line 125
    invoke-virtual {p0}, Ljava/lang/Number;->byteValue()B

    .line 126
    .line 127
    .line 128
    move-result p0

    .line 129
    invoke-direct {p1, p0}, Lij/z;-><init>(B)V

    .line 130
    .line 131
    .line 132
    return-object p1

    .line 133
    :cond_6
    instance-of p1, p0, Lij/w;

    .line 134
    .line 135
    if-eqz p1, :cond_7

    .line 136
    .line 137
    new-instance p1, Lij/C;

    .line 138
    .line 139
    check-cast p0, Lij/w;

    .line 140
    .line 141
    iget-object p0, p0, Lij/g;->a:Ljava/lang/Object;

    .line 142
    .line 143
    check-cast p0, Ljava/lang/Number;

    .line 144
    .line 145
    invoke-virtual {p0}, Ljava/lang/Number;->shortValue()S

    .line 146
    .line 147
    .line 148
    move-result p0

    .line 149
    invoke-direct {p1, p0}, Lij/C;-><init>(S)V

    .line 150
    .line 151
    .line 152
    return-object p1

    .line 153
    :cond_7
    instance-of p1, p0, Lij/m;

    .line 154
    .line 155
    if-eqz p1, :cond_8

    .line 156
    .line 157
    new-instance p1, Lij/A;

    .line 158
    .line 159
    check-cast p0, Lij/m;

    .line 160
    .line 161
    iget-object p0, p0, Lij/g;->a:Ljava/lang/Object;

    .line 162
    .line 163
    check-cast p0, Ljava/lang/Number;

    .line 164
    .line 165
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 166
    .line 167
    .line 168
    move-result p0

    .line 169
    invoke-direct {p1, p0}, Lij/A;-><init>(I)V

    .line 170
    .line 171
    .line 172
    return-object p1

    .line 173
    :cond_8
    instance-of p1, p0, Lij/u;

    .line 174
    .line 175
    if-eqz p1, :cond_9

    .line 176
    .line 177
    new-instance p1, Lij/B;

    .line 178
    .line 179
    check-cast p0, Lij/u;

    .line 180
    .line 181
    iget-object p0, p0, Lij/g;->a:Ljava/lang/Object;

    .line 182
    .line 183
    check-cast p0, Ljava/lang/Number;

    .line 184
    .line 185
    invoke-virtual {p0}, Ljava/lang/Number;->longValue()J

    .line 186
    .line 187
    .line 188
    move-result-wide p2

    .line 189
    invoke-direct {p1, p2, p3}, Lij/B;-><init>(J)V

    .line 190
    .line 191
    .line 192
    return-object p1

    .line 193
    :cond_9
    return-object p0
.end method
