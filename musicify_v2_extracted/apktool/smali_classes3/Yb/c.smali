.class public final LYb/c;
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
.field public final synthetic a:LYb/e;


# direct methods
.method public constructor <init>(LYb/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LYb/c;->a:LYb/e;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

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
    sget-object v0, LRb/n;->f:Lz0/E1;

    .line 29
    .line 30
    invoke-interface {p1, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Lbc/f;

    .line 35
    .line 36
    iget-object v0, v0, Lbc/f;->c:La0/g;

    .line 37
    .line 38
    invoke-static {p2, v0}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    const v0, 0x7f060032

    .line 43
    .line 44
    .line 45
    invoke-static {p1, v0}, Lu1/a;->a(Lz0/n;I)J

    .line 46
    .line 47
    .line 48
    move-result-wide v0

    .line 49
    sget-object v2, LV0/a0;->a:LV0/a0$a;

    .line 50
    .line 51
    invoke-static {p2, v0, v1, v2}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/q;->n(Lz0/n;)Lp1/M0;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const/4 v1, 0x0

    .line 60
    invoke-static {p2, v0, v1}, Lh1/f;->a(LO0/i;Lh1/a;Lh1/b;)LO0/i;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    sget-object v0, LO0/c$a;->a:LO0/e;

    .line 65
    .line 66
    const/4 v2, 0x0

    .line 67
    invoke-static {v0, v2}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-interface {p1}, Lz0/n;->m()J

    .line 72
    .line 73
    .line 74
    move-result-wide v2

    .line 75
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    invoke-static {p2, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 88
    .line 89
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    .line 91
    .line 92
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 93
    .line 94
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    if-eqz v5, :cond_3

    .line 99
    .line 100
    invoke-interface {p1}, Lz0/n;->G()V

    .line 101
    .line 102
    .line 103
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    if-eqz v1, :cond_2

    .line 108
    .line 109
    invoke-interface {p1, v4}, Lz0/n;->H(Loi/a;)V

    .line 110
    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_2
    invoke-interface {p1}, Lz0/n;->r()V

    .line 114
    .line 115
    .line 116
    :goto_1
    sget-object v1, Lo1/g$a;->f:Lo1/g$a$c;

    .line 117
    .line 118
    invoke-static {v0, v1, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 119
    .line 120
    .line 121
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 122
    .line 123
    invoke-static {v3, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 124
    .line 125
    .line 126
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 131
    .line 132
    invoke-static {p1, v0, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 133
    .line 134
    .line 135
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 136
    .line 137
    invoke-static {p1, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 138
    .line 139
    .line 140
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 141
    .line 142
    invoke-static {p2, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 143
    .line 144
    .line 145
    iget-object p0, p0, LYb/c;->a:LYb/e;

    .line 146
    .line 147
    invoke-virtual {p0, p1}, LYb/e;->d1(Lz0/n;)V

    .line 148
    .line 149
    .line 150
    invoke-interface {p1}, Lz0/n;->u()V

    .line 151
    .line 152
    .line 153
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 154
    .line 155
    return-object p0

    .line 156
    :cond_3
    invoke-static {}, LNj/K;->g()V

    .line 157
    .line 158
    .line 159
    throw v1
.end method
