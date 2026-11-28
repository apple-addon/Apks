.class public LO4/I;
.super LO4/S;
.source "MusicApp"


# annotations
.annotation runtime LO4/S$b;
    value = "navigation"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LO4/S<",
        "LO4/H;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0017\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "LO4/I;",
        "LO4/S;",
        "LO4/H;",
        "navigation-common_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final c:LO4/T;


# direct methods
.method public constructor <init>(LO4/T;)V
    .locals 1

    .line 1
    const-string v0, "navigatorProvider"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LO4/I;->c:LO4/T;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()LO4/G;
    .locals 1

    .line 1
    new-instance v0, LO4/H;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LO4/H;-><init>(LO4/I;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final d(Ljava/util/List;LO4/L;LO4/S$a;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LO4/s;",
            ">;",
            "LO4/L;",
            "LO4/S$a;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_5

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, LO4/s;

    .line 16
    .line 17
    iget-object v1, v0, LO4/s;->b:LO4/G;

    .line 18
    .line 19
    const-string v2, "null cannot be cast to non-null type androidx.navigation.NavGraph"

    .line 20
    .line 21
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    check-cast v1, LO4/H;

    .line 25
    .line 26
    new-instance v2, Lkotlin/jvm/internal/F;

    .line 27
    .line 28
    invoke-direct {v2}, Lkotlin/jvm/internal/F;-><init>()V

    .line 29
    .line 30
    .line 31
    iget-object v0, v0, LO4/s;->h:LR4/c;

    .line 32
    .line 33
    invoke-virtual {v0}, LR4/c;->a()Landroid/os/Bundle;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iput-object v0, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 38
    .line 39
    iget-object v0, v1, LO4/H;->g:LR4/q;

    .line 40
    .line 41
    iget v3, v0, LR4/q;->c:I

    .line 42
    .line 43
    if-nez v3, :cond_2

    .line 44
    .line 45
    iget-object p0, v1, LO4/G;->b:LR4/o;

    .line 46
    .line 47
    iget-object p1, p0, LR4/o;->b:Ljava/lang/String;

    .line 48
    .line 49
    if-nez p1, :cond_0

    .line 50
    .line 51
    iget p0, p0, LR4/o;->e:I

    .line 52
    .line 53
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    :cond_0
    const-string p0, "superName"

    .line 58
    .line 59
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    iget-object p0, v0, LR4/q;->a:LO4/H;

    .line 63
    .line 64
    iget-object p0, p0, LO4/G;->b:LR4/o;

    .line 65
    .line 66
    iget p0, p0, LR4/o;->e:I

    .line 67
    .line 68
    if-eqz p0, :cond_1

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_1
    const-string p1, "the root navigation"

    .line 72
    .line 73
    :goto_1
    const-string p0, "no start destination defined via app:startDestination for "

    .line 74
    .line 75
    invoke-virtual {p0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 80
    .line 81
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    throw p1

    .line 89
    :cond_2
    iget-object v1, v0, LR4/q;->b:LF/c0;

    .line 90
    .line 91
    invoke-virtual {v1, v3}, LF/c0;->e(I)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    check-cast v1, LO4/G;

    .line 96
    .line 97
    if-nez v1, :cond_4

    .line 98
    .line 99
    iget-object p0, v0, LR4/q;->d:Ljava/lang/String;

    .line 100
    .line 101
    if-nez p0, :cond_3

    .line 102
    .line 103
    iget p0, v0, LR4/q;->c:I

    .line 104
    .line 105
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    iput-object p0, v0, LR4/q;->d:Ljava/lang/String;

    .line 110
    .line 111
    :cond_3
    iget-object p0, v0, LR4/q;->d:Ljava/lang/String;

    .line 112
    .line 113
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 117
    .line 118
    const-string p2, "navigation destination "

    .line 119
    .line 120
    const-string p3, " is not a direct child of this NavGraph"

    .line 121
    .line 122
    invoke-static {p2, p0, p3}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    throw p1

    .line 130
    :cond_4
    iget-object v0, p0, LO4/I;->c:LO4/T;

    .line 131
    .line 132
    iget-object v3, v1, LO4/G;->a:Ljava/lang/String;

    .line 133
    .line 134
    invoke-virtual {v0, v3}, LO4/T;->b(Ljava/lang/String;)LO4/S;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    invoke-virtual {p0}, LO4/S;->b()LO4/U;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    iget-object v2, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 143
    .line 144
    check-cast v2, Landroid/os/Bundle;

    .line 145
    .line 146
    invoke-virtual {v1, v2}, LO4/G;->d(Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    invoke-virtual {v3, v1, v2}, LO4/U;->a(LO4/G;Landroid/os/Bundle;)LO4/s;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    invoke-static {v1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    invoke-virtual {v0, v1, p2, p3}, LO4/S;->d(Ljava/util/List;LO4/L;LO4/S$a;)V

    .line 159
    .line 160
    .line 161
    goto/16 :goto_0

    .line 162
    .line 163
    :cond_5
    return-void
.end method
