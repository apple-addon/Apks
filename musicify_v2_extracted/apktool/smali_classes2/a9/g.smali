.class public final La9/g;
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


# direct methods
.method public constructor <init>(Ljava/lang/String;LH0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, La9/g;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, La9/g;->b:LH0/h;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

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
    goto :goto_2

    .line 34
    :cond_1
    :goto_0
    sget-object v0, LBa/C;->a:LBa/C;

    .line 35
    .line 36
    const/16 v4, 0x180

    .line 37
    .line 38
    const/4 v5, 0x2

    .line 39
    iget-object v1, p0, La9/g;->a:Ljava/lang/String;

    .line 40
    .line 41
    const/4 v2, 0x0

    .line 42
    invoke-virtual/range {v0 .. v5}, LBa/C;->d(Ljava/lang/String;ILz0/n;II)V

    .line 43
    .line 44
    .line 45
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 46
    .line 47
    sget-object p2, LS/e;->c:LS/e$l;

    .line 48
    .line 49
    sget-object p3, LO0/c$a;->m:LO0/e$a;

    .line 50
    .line 51
    const/4 v0, 0x0

    .line 52
    invoke-static {p2, p3, v3, v0}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    invoke-interface {v3}, Lz0/n;->m()J

    .line 57
    .line 58
    .line 59
    move-result-wide v0

    .line 60
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 61
    .line 62
    .line 63
    move-result p3

    .line 64
    invoke-interface {v3}, Lz0/n;->q()Lz0/J0;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-static {p1, v3}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    sget-object v1, Lo1/g;->I:Lo1/g$a;

    .line 73
    .line 74
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    sget-object v1, Lo1/g$a;->b:Lo1/E$a;

    .line 78
    .line 79
    invoke-interface {v3}, Lz0/n;->k()Lz0/c;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    if-eqz v2, :cond_3

    .line 84
    .line 85
    invoke-interface {v3}, Lz0/n;->G()V

    .line 86
    .line 87
    .line 88
    invoke-interface {v3}, Lz0/n;->g()Z

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    if-eqz v2, :cond_2

    .line 93
    .line 94
    invoke-interface {v3, v1}, Lz0/n;->H(Loi/a;)V

    .line 95
    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_2
    invoke-interface {v3}, Lz0/n;->r()V

    .line 99
    .line 100
    .line 101
    :goto_1
    sget-object v1, Lo1/g$a;->f:Lo1/g$a$c;

    .line 102
    .line 103
    invoke-static {p2, v1, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 104
    .line 105
    .line 106
    sget-object p2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 107
    .line 108
    invoke-static {v0, p2, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 109
    .line 110
    .line 111
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    sget-object p3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 116
    .line 117
    invoke-static {v3, p2, p3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 118
    .line 119
    .line 120
    sget-object p2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 121
    .line 122
    invoke-static {v3, p2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 123
    .line 124
    .line 125
    sget-object p2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 126
    .line 127
    invoke-static {p1, p2, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 128
    .line 129
    .line 130
    sget-object p1, LS/B;->a:LS/B;

    .line 131
    .line 132
    const/4 p2, 0x6

    .line 133
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 134
    .line 135
    .line 136
    move-result-object p2

    .line 137
    iget-object p0, p0, La9/g;->b:LH0/h;

    .line 138
    .line 139
    invoke-virtual {p0, p1, v3, p2}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    invoke-interface {v3}, Lz0/n;->u()V

    .line 143
    .line 144
    .line 145
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 146
    .line 147
    return-object p0

    .line 148
    :cond_3
    invoke-static {}, LNj/K;->g()V

    .line 149
    .line 150
    .line 151
    const/4 p0, 0x0

    .line 152
    throw p0
.end method
