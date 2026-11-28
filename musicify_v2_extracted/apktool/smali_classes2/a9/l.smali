.class public final La9/l;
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
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:LH0/h;

.field public final synthetic c:La9/i;


# direct methods
.method public constructor <init>(Ljava/lang/String;LH0/h;La9/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, La9/l;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, La9/l;->b:LH0/h;

    .line 7
    .line 8
    iput-object p3, p0, La9/l;->c:La9/i;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, LU/d;

    .line 2
    .line 3
    move-object v3, p2

    .line 4
    check-cast v3, Lz0/n;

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
    invoke-interface {v3}, Lz0/n;->j()Z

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
    invoke-interface {v3}, Lz0/n;->I()V

    .line 31
    .line 32
    .line 33
    goto/16 :goto_3

    .line 34
    .line 35
    :cond_1
    :goto_0
    sget-object v0, LBa/C;->a:LBa/C;

    .line 36
    .line 37
    const/16 v4, 0x180

    .line 38
    .line 39
    const/4 v5, 0x2

    .line 40
    iget-object v1, p0, La9/l;->a:Ljava/lang/String;

    .line 41
    .line 42
    const/4 v2, 0x0

    .line 43
    invoke-virtual/range {v0 .. v5}, LBa/C;->d(Ljava/lang/String;ILz0/n;II)V

    .line 44
    .line 45
    .line 46
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 47
    .line 48
    sget-object p2, LS/e;->c:LS/e$l;

    .line 49
    .line 50
    sget-object p3, LO0/c$a;->m:LO0/e$a;

    .line 51
    .line 52
    const/4 v0, 0x0

    .line 53
    invoke-static {p2, p3, v3, v0}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    invoke-interface {v3}, Lz0/n;->m()J

    .line 58
    .line 59
    .line 60
    move-result-wide v0

    .line 61
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 62
    .line 63
    .line 64
    move-result p3

    .line 65
    invoke-interface {v3}, Lz0/n;->q()Lz0/J0;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-static {p1, v3}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    sget-object v1, Lo1/g;->I:Lo1/g$a;

    .line 74
    .line 75
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    sget-object v1, Lo1/g$a;->b:Lo1/E$a;

    .line 79
    .line 80
    invoke-interface {v3}, Lz0/n;->k()Lz0/c;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    if-eqz v2, :cond_4

    .line 85
    .line 86
    invoke-interface {v3}, Lz0/n;->G()V

    .line 87
    .line 88
    .line 89
    invoke-interface {v3}, Lz0/n;->g()Z

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    if-eqz v2, :cond_2

    .line 94
    .line 95
    invoke-interface {v3, v1}, Lz0/n;->H(Loi/a;)V

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_2
    invoke-interface {v3}, Lz0/n;->r()V

    .line 100
    .line 101
    .line 102
    :goto_1
    sget-object v1, Lo1/g$a;->f:Lo1/g$a$c;

    .line 103
    .line 104
    invoke-static {p2, v1, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 105
    .line 106
    .line 107
    sget-object p2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 108
    .line 109
    invoke-static {v0, p2, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 110
    .line 111
    .line 112
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    sget-object p3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 117
    .line 118
    invoke-static {v3, p2, p3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 119
    .line 120
    .line 121
    sget-object p2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 122
    .line 123
    invoke-static {v3, p2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 124
    .line 125
    .line 126
    sget-object p2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 127
    .line 128
    invoke-static {p1, p2, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 129
    .line 130
    .line 131
    sget-object p1, LS/B;->a:LS/B;

    .line 132
    .line 133
    const/4 p2, 0x6

    .line 134
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 135
    .line 136
    .line 137
    move-result-object p2

    .line 138
    iget-object p3, p0, La9/l;->b:LH0/h;

    .line 139
    .line 140
    invoke-virtual {p3, p1, v3, p2}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    invoke-interface {v3}, Lz0/n;->u()V

    .line 144
    .line 145
    .line 146
    const p1, 0x393920d

    .line 147
    .line 148
    .line 149
    invoke-interface {v3, p1}, Lz0/n;->P(I)V

    .line 150
    .line 151
    .line 152
    iget-object p0, p0, La9/l;->c:La9/i;

    .line 153
    .line 154
    if-nez p0, :cond_3

    .line 155
    .line 156
    goto :goto_2

    .line 157
    :cond_3
    const/4 v5, 0x0

    .line 158
    const/4 v6, 0x4

    .line 159
    iget-object v0, p0, La9/i;->a:Ljava/lang/String;

    .line 160
    .line 161
    iget-boolean v1, p0, La9/i;->b:Z

    .line 162
    .line 163
    const/4 v2, 0x0

    .line 164
    iget-object p0, p0, La9/i;->c:Loi/a;

    .line 165
    .line 166
    move-object v4, v3

    .line 167
    move-object v3, p0

    .line 168
    invoke-static/range {v0 .. v6}, La9/o;->a(Ljava/lang/String;ZILoi/a;Lz0/n;II)V

    .line 169
    .line 170
    .line 171
    move-object v3, v4

    .line 172
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 173
    .line 174
    :goto_2
    invoke-interface {v3}, Lz0/n;->J()V

    .line 175
    .line 176
    .line 177
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 178
    .line 179
    return-object p0

    .line 180
    :cond_4
    invoke-static {}, LNj/K;->g()V

    .line 181
    .line 182
    .line 183
    const/4 p0, 0x0

    .line 184
    throw p0
.end method
