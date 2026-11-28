.class public final Lsc/o;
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
.field public final synthetic a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lsc/k;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lsc/k;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lsc/o;->a:Ljava/util/List;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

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
    goto/16 :goto_3

    .line 26
    .line 27
    :cond_1
    :goto_0
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 28
    .line 29
    sget p1, Loc/b;->j:F

    .line 30
    .line 31
    sget p2, Loc/b;->m:F

    .line 32
    .line 33
    sub-float v9, p1, p2

    .line 34
    .line 35
    const/4 v6, 0x0

    .line 36
    const/4 v10, 0x7

    .line 37
    const/4 v7, 0x0

    .line 38
    const/4 v8, 0x0

    .line 39
    invoke-static/range {v5 .. v10}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    sget-object p2, LS/e;->c:LS/e$l;

    .line 44
    .line 45
    sget-object v0, LO0/c$a;->m:LO0/e$a;

    .line 46
    .line 47
    const/4 v1, 0x0

    .line 48
    invoke-static {p2, v0, v4, v1}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-interface {v4}, Lz0/n;->m()J

    .line 53
    .line 54
    .line 55
    move-result-wide v0

    .line 56
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    invoke-interface {v4}, Lz0/n;->q()Lz0/J0;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-static {p1, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    sget-object v2, Lo1/g;->I:Lo1/g$a;

    .line 69
    .line 70
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    sget-object v2, Lo1/g$a;->b:Lo1/E$a;

    .line 74
    .line 75
    invoke-interface {v4}, Lz0/n;->k()Lz0/c;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    if-eqz v3, :cond_4

    .line 80
    .line 81
    invoke-interface {v4}, Lz0/n;->G()V

    .line 82
    .line 83
    .line 84
    invoke-interface {v4}, Lz0/n;->g()Z

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    if-eqz v3, :cond_2

    .line 89
    .line 90
    invoke-interface {v4, v2}, Lz0/n;->H(Loi/a;)V

    .line 91
    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_2
    invoke-interface {v4}, Lz0/n;->r()V

    .line 95
    .line 96
    .line 97
    :goto_1
    sget-object v2, Lo1/g$a;->f:Lo1/g$a$c;

    .line 98
    .line 99
    invoke-static {p2, v2, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 100
    .line 101
    .line 102
    sget-object p2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 103
    .line 104
    invoke-static {v1, p2, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 105
    .line 106
    .line 107
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 108
    .line 109
    .line 110
    move-result-object p2

    .line 111
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 112
    .line 113
    invoke-static {v4, p2, v0}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 114
    .line 115
    .line 116
    sget-object p2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 117
    .line 118
    invoke-static {v4, p2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 119
    .line 120
    .line 121
    sget-object p2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 122
    .line 123
    invoke-static {p1, p2, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 124
    .line 125
    .line 126
    const p1, -0x638ea903

    .line 127
    .line 128
    .line 129
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 130
    .line 131
    .line 132
    iget-object p0, p0, Lsc/o;->a:Ljava/util/List;

    .line 133
    .line 134
    check-cast p0, Ljava/lang/Iterable;

    .line 135
    .line 136
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    if-eqz p1, :cond_3

    .line 145
    .line 146
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    move-object v0, p1

    .line 151
    check-cast v0, Lsc/k;

    .line 152
    .line 153
    sget v1, Loc/b;->y:F

    .line 154
    .line 155
    const/16 v5, 0x30

    .line 156
    .line 157
    const/16 v6, 0xc

    .line 158
    .line 159
    const/4 v2, 0x0

    .line 160
    const/4 v3, 0x0

    .line 161
    invoke-static/range {v0 .. v6}, Lsc/y;->d(Lsc/k;FZZLz0/n;II)V

    .line 162
    .line 163
    .line 164
    goto :goto_2

    .line 165
    :cond_3
    invoke-interface {v4}, Lz0/n;->J()V

    .line 166
    .line 167
    .line 168
    invoke-interface {v4}, Lz0/n;->u()V

    .line 169
    .line 170
    .line 171
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 172
    .line 173
    return-object p0

    .line 174
    :cond_4
    invoke-static {}, LNj/K;->g()V

    .line 175
    .line 176
    .line 177
    const/4 p0, 0x0

    .line 178
    throw p0
.end method
