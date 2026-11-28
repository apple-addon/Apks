.class public final Lw0/S;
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
.field public final synthetic a:LH0/h;


# direct methods
.method public constructor <init>(LH0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/S;->a:LH0/h;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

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
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x1

    .line 14
    if-eq v0, v1, :cond_0

    .line 15
    .line 16
    move v0, v3

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v0, v2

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
    if-eqz p2, :cond_5

    .line 25
    .line 26
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 27
    .line 28
    sget-object v0, LS/e;->c:LS/e$l;

    .line 29
    .line 30
    sget-object v1, LO0/c$a;->m:LO0/e$a;

    .line 31
    .line 32
    invoke-static {v0, v1, p1, v2}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-interface {p1}, Lz0/n;->K()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-static {p2, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    sget-object v3, Lo1/g;->I:Lo1/g$a;

    .line 49
    .line 50
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    sget-object v3, Lo1/g$a;->b:Lo1/E$a;

    .line 54
    .line 55
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    if-eqz v4, :cond_4

    .line 60
    .line 61
    invoke-interface {p1}, Lz0/n;->G()V

    .line 62
    .line 63
    .line 64
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    if-eqz v4, :cond_1

    .line 69
    .line 70
    invoke-interface {p1, v3}, Lz0/n;->H(Loi/a;)V

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_1
    invoke-interface {p1}, Lz0/n;->r()V

    .line 75
    .line 76
    .line 77
    :goto_1
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 78
    .line 79
    invoke-static {v0, v3, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 80
    .line 81
    .line 82
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 83
    .line 84
    invoke-static {v2, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 85
    .line 86
    .line 87
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 88
    .line 89
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    if-nez v2, :cond_2

    .line 94
    .line 95
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    if-nez v2, :cond_3

    .line 108
    .line 109
    :cond_2
    invoke-static {v1, p1, v1, v0}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 110
    .line 111
    .line 112
    :cond_3
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 113
    .line 114
    invoke-static {p2, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 115
    .line 116
    .line 117
    sget-object p2, LS/B;->a:LS/B;

    .line 118
    .line 119
    const/4 v0, 0x6

    .line 120
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    iget-object p0, p0, Lw0/S;->a:LH0/h;

    .line 125
    .line 126
    invoke-virtual {p0, p2, p1, v0}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    invoke-interface {p1}, Lz0/n;->u()V

    .line 130
    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_4
    invoke-static {}, LNj/K;->g()V

    .line 134
    .line 135
    .line 136
    const/4 p0, 0x0

    .line 137
    throw p0

    .line 138
    :cond_5
    invoke-interface {p1}, Lz0/n;->I()V

    .line 139
    .line 140
    .line 141
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 142
    .line 143
    return-object p0
.end method
