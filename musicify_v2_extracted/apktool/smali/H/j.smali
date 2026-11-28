.class public final LH/j;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/q<",
        "LH/U;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LM0/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM0/q<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Object;"
        }
    .end annotation
.end field

.field public final synthetic c:LH/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LH/r<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Loi/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/r<",
            "LH/m;",
            "Ljava/lang/Object;",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LM0/q;Ljava/lang/Object;LH/r;Loi/r;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM0/q<",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/Object;",
            "LH/r<",
            "Ljava/lang/Object;",
            ">;",
            "Loi/r<",
            "-",
            "LH/m;",
            "Ljava/lang/Object;",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LH/j;->a:LM0/q;

    .line 2
    .line 3
    iput-object p2, p0, LH/j;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LH/j;->c:LH/r;

    .line 6
    .line 7
    iput-object p4, p0, LH/j;->d:Loi/r;

    .line 8
    .line 9
    const/4 p1, 0x3

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LH/U;

    .line 2
    .line 3
    check-cast p2, Lz0/n;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    and-int/lit8 v0, p3, 0x6

    .line 12
    .line 13
    if-nez v0, :cond_2

    .line 14
    .line 15
    and-int/lit8 v0, p3, 0x8

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    invoke-interface {p2, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-interface {p2, p1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    :goto_0
    if-eqz v0, :cond_1

    .line 29
    .line 30
    const/4 v0, 0x4

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    const/4 v0, 0x2

    .line 33
    :goto_1
    or-int/2addr p3, v0

    .line 34
    :cond_2
    and-int/lit8 v0, p3, 0x13

    .line 35
    .line 36
    const/4 v1, 0x1

    .line 37
    const/16 v2, 0x12

    .line 38
    .line 39
    const/4 v3, 0x0

    .line 40
    if-eq v0, v2, :cond_3

    .line 41
    .line 42
    move v0, v1

    .line 43
    goto :goto_2

    .line 44
    :cond_3
    move v0, v3

    .line 45
    :goto_2
    and-int/2addr p3, v1

    .line 46
    invoke-interface {p2, p3, v0}, Lz0/n;->s(IZ)Z

    .line 47
    .line 48
    .line 49
    move-result p3

    .line 50
    if-eqz p3, :cond_7

    .line 51
    .line 52
    iget-object p3, p0, LH/j;->a:LM0/q;

    .line 53
    .line 54
    invoke-interface {p2, p3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    iget-object v1, p0, LH/j;->b:Ljava/lang/Object;

    .line 59
    .line 60
    invoke-interface {p2, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    or-int/2addr v0, v2

    .line 65
    iget-object v2, p0, LH/j;->c:LH/r;

    .line 66
    .line 67
    invoke-interface {p2, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    or-int/2addr v0, v4

    .line 72
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 77
    .line 78
    if-nez v0, :cond_4

    .line 79
    .line 80
    if-ne v4, v5, :cond_5

    .line 81
    .line 82
    :cond_4
    new-instance v4, LH/i;

    .line 83
    .line 84
    invoke-direct {v4, p3, v1, v2}, LH/i;-><init>(LM0/q;Ljava/lang/Object;LH/r;)V

    .line 85
    .line 86
    .line 87
    invoke-interface {p2, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    :cond_5
    check-cast v4, Loi/l;

    .line 91
    .line 92
    invoke-static {p1, v4, p2}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 93
    .line 94
    .line 95
    iget-object p3, v2, LH/r;->e:LF/K;

    .line 96
    .line 97
    const-string v0, "null cannot be cast to non-null type androidx.compose.animation.AnimatedVisibilityScopeImpl"

    .line 98
    .line 99
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    move-object v0, p1

    .line 103
    check-cast v0, LH/V;

    .line 104
    .line 105
    iget-object v0, v0, LH/V;->b:Lz0/C0;

    .line 106
    .line 107
    invoke-virtual {p3, v1, v0}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p3

    .line 114
    if-ne p3, v5, :cond_6

    .line 115
    .line 116
    new-instance p3, LH/n;

    .line 117
    .line 118
    invoke-direct {p3, p1}, LH/n;-><init>(LH/U;)V

    .line 119
    .line 120
    .line 121
    invoke-interface {p2, p3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    :cond_6
    check-cast p3, LH/n;

    .line 125
    .line 126
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    iget-object p0, p0, LH/j;->d:Loi/r;

    .line 131
    .line 132
    invoke-interface {p0, p3, v1, p2, p1}, Loi/r;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    goto :goto_3

    .line 136
    :cond_7
    invoke-interface {p2}, Lz0/n;->I()V

    .line 137
    .line 138
    .line 139
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 140
    .line 141
    return-object p0
.end method
