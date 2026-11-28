.class public final Lo1/F;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lo1/E;

.field public final synthetic b:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Lw1/q;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lo1/E;Lkotlin/jvm/internal/F;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo1/E;",
            "Lkotlin/jvm/internal/F<",
            "Lw1/q;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lo1/F;->a:Lo1/E;

    .line 2
    .line 3
    iput-object p2, p0, Lo1/F;->b:Lkotlin/jvm/internal/F;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 9

    .line 1
    iget-object v0, p0, Lo1/F;->a:Lo1/E;

    .line 2
    .line 3
    iget-object v0, v0, Lo1/E;->i0:Lo1/b0;

    .line 4
    .line 5
    iget-object v1, v0, Lo1/b0;->f:LO0/i$c;

    .line 6
    .line 7
    iget v1, v1, LO0/i$c;->d:I

    .line 8
    .line 9
    and-int/lit8 v1, v1, 0x8

    .line 10
    .line 11
    if-eqz v1, :cond_a

    .line 12
    .line 13
    iget-object v0, v0, Lo1/b0;->e:Lo1/I0;

    .line 14
    .line 15
    :goto_0
    if-eqz v0, :cond_a

    .line 16
    .line 17
    iget v1, v0, LO0/i$c;->c:I

    .line 18
    .line 19
    and-int/lit8 v1, v1, 0x8

    .line 20
    .line 21
    if-eqz v1, :cond_9

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    move-object v2, v0

    .line 25
    move-object v3, v1

    .line 26
    :goto_1
    if-eqz v2, :cond_9

    .line 27
    .line 28
    instance-of v4, v2, Lo1/G0;

    .line 29
    .line 30
    const/4 v5, 0x1

    .line 31
    if-eqz v4, :cond_2

    .line 32
    .line 33
    check-cast v2, Lo1/G0;

    .line 34
    .line 35
    invoke-interface {v2}, Lo1/G0;->T()Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    iget-object v6, p0, Lo1/F;->b:Lkotlin/jvm/internal/F;

    .line 40
    .line 41
    if-eqz v4, :cond_0

    .line 42
    .line 43
    new-instance v4, Lw1/q;

    .line 44
    .line 45
    invoke-direct {v4}, Lw1/q;-><init>()V

    .line 46
    .line 47
    .line 48
    iput-object v4, v6, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 49
    .line 50
    iput-boolean v5, v4, Lw1/q;->d:Z

    .line 51
    .line 52
    :cond_0
    invoke-interface {v2}, Lo1/G0;->X1()Z

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    if-eqz v4, :cond_1

    .line 57
    .line 58
    iget-object v4, v6, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v4, Lw1/q;

    .line 61
    .line 62
    iput-boolean v5, v4, Lw1/q;->c:Z

    .line 63
    .line 64
    :cond_1
    iget-object v4, v6, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v4, Lw1/L;

    .line 67
    .line 68
    invoke-interface {v2, v4}, Lo1/G0;->I0(Lw1/L;)V

    .line 69
    .line 70
    .line 71
    goto :goto_4

    .line 72
    :cond_2
    iget v4, v2, LO0/i$c;->c:I

    .line 73
    .line 74
    and-int/lit8 v4, v4, 0x8

    .line 75
    .line 76
    if-eqz v4, :cond_8

    .line 77
    .line 78
    instance-of v4, v2, Lo1/m;

    .line 79
    .line 80
    if-eqz v4, :cond_8

    .line 81
    .line 82
    move-object v4, v2

    .line 83
    check-cast v4, Lo1/m;

    .line 84
    .line 85
    iget-object v4, v4, Lo1/m;->M:LO0/i$c;

    .line 86
    .line 87
    const/4 v6, 0x0

    .line 88
    move v7, v6

    .line 89
    :goto_2
    if-eqz v4, :cond_7

    .line 90
    .line 91
    iget v8, v4, LO0/i$c;->c:I

    .line 92
    .line 93
    and-int/lit8 v8, v8, 0x8

    .line 94
    .line 95
    if-eqz v8, :cond_6

    .line 96
    .line 97
    add-int/lit8 v7, v7, 0x1

    .line 98
    .line 99
    if-ne v7, v5, :cond_3

    .line 100
    .line 101
    move-object v2, v4

    .line 102
    goto :goto_3

    .line 103
    :cond_3
    if-nez v3, :cond_4

    .line 104
    .line 105
    new-instance v3, LB0/c;

    .line 106
    .line 107
    const/16 v8, 0x10

    .line 108
    .line 109
    new-array v8, v8, [LO0/i$c;

    .line 110
    .line 111
    invoke-direct {v3, v6, v8}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    :cond_4
    if-eqz v2, :cond_5

    .line 115
    .line 116
    invoke-virtual {v3, v2}, LB0/c;->e(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    move-object v2, v1

    .line 120
    :cond_5
    invoke-virtual {v3, v4}, LB0/c;->e(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    :cond_6
    :goto_3
    iget-object v4, v4, LO0/i$c;->f:LO0/i$c;

    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_7
    if-ne v7, v5, :cond_8

    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_8
    :goto_4
    invoke-static {v3}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    goto :goto_1

    .line 134
    :cond_9
    iget-object v0, v0, LO0/i$c;->e:LO0/i$c;

    .line 135
    .line 136
    goto :goto_0

    .line 137
    :cond_a
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 138
    .line 139
    return-object p0
.end method
