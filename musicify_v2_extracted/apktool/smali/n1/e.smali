.class public final Ln1/e;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Landroidx/compose/ui/platform/a;

.field public final b:LB0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB0/c<",
            "Lo1/c;",
            ">;"
        }
    .end annotation
.end field

.field public final c:LB0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB0/c<",
            "Ln1/c<",
            "*>;>;"
        }
    .end annotation
.end field

.field public final d:LB0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB0/c<",
            "Lo1/E;",
            ">;"
        }
    .end annotation
.end field

.field public final e:LB0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB0/c<",
            "Ln1/c<",
            "*>;>;"
        }
    .end annotation
.end field

.field public f:Z


# direct methods
.method public constructor <init>(Landroidx/compose/ui/platform/a;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ln1/e;->a:Landroidx/compose/ui/platform/a;

    .line 5
    .line 6
    new-instance p1, LB0/c;

    .line 7
    .line 8
    const/16 v0, 0x10

    .line 9
    .line 10
    new-array v1, v0, [Lo1/c;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {p1, v2, v1}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Ln1/e;->b:LB0/c;

    .line 17
    .line 18
    new-instance p1, LB0/c;

    .line 19
    .line 20
    new-array v1, v0, [Ln1/c;

    .line 21
    .line 22
    invoke-direct {p1, v2, v1}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, Ln1/e;->c:LB0/c;

    .line 26
    .line 27
    new-instance p1, LB0/c;

    .line 28
    .line 29
    new-array v1, v0, [Lo1/E;

    .line 30
    .line 31
    invoke-direct {p1, v2, v1}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Ln1/e;->d:LB0/c;

    .line 35
    .line 36
    new-instance p1, LB0/c;

    .line 37
    .line 38
    new-array v0, v0, [Ln1/c;

    .line 39
    .line 40
    invoke-direct {p1, v2, v0}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    iput-object p1, p0, Ln1/e;->e:LB0/c;

    .line 44
    .line 45
    return-void
.end method

.method public static b(LO0/i$c;Ln1/c;Ljava/util/HashSet;)V
    .locals 11

    .line 1
    iget-object v0, p0, LO0/i$c;->a:LO0/i$c;

    .line 2
    .line 3
    iget-boolean v0, v0, LO0/i$c;->H:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string v0, "visitSubtreeIf called on an unattached node"

    .line 8
    .line 9
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    new-instance v0, LB0/c;

    .line 13
    .line 14
    const/16 v1, 0x10

    .line 15
    .line 16
    new-array v2, v1, [LO0/i$c;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-direct {v0, v3, v2}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, LO0/i$c;->a:LO0/i$c;

    .line 23
    .line 24
    iget-object v2, p0, LO0/i$c;->f:LO0/i$c;

    .line 25
    .line 26
    if-nez v2, :cond_1

    .line 27
    .line 28
    invoke-static {v0, p0}, Lo1/k;->a(LB0/c;LO0/i$c;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-virtual {v0, v2}, LB0/c;->e(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    iget p0, v0, LB0/c;->c:I

    .line 36
    .line 37
    if-eqz p0, :cond_c

    .line 38
    .line 39
    add-int/lit8 p0, p0, -0x1

    .line 40
    .line 41
    invoke-virtual {v0, p0}, LB0/c;->t(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    check-cast p0, LO0/i$c;

    .line 46
    .line 47
    iget v2, p0, LO0/i$c;->d:I

    .line 48
    .line 49
    and-int/lit8 v2, v2, 0x20

    .line 50
    .line 51
    if-eqz v2, :cond_b

    .line 52
    .line 53
    move-object v2, p0

    .line 54
    :goto_1
    if-eqz v2, :cond_b

    .line 55
    .line 56
    iget-boolean v4, v2, LO0/i$c;->H:Z

    .line 57
    .line 58
    if-eqz v4, :cond_b

    .line 59
    .line 60
    iget v4, v2, LO0/i$c;->c:I

    .line 61
    .line 62
    and-int/lit8 v4, v4, 0x20

    .line 63
    .line 64
    if-eqz v4, :cond_a

    .line 65
    .line 66
    const/4 v4, 0x0

    .line 67
    move-object v5, v2

    .line 68
    move-object v6, v4

    .line 69
    :goto_2
    if-eqz v5, :cond_a

    .line 70
    .line 71
    instance-of v7, v5, Ln1/f;

    .line 72
    .line 73
    if-eqz v7, :cond_3

    .line 74
    .line 75
    check-cast v5, Ln1/f;

    .line 76
    .line 77
    instance-of v7, v5, Lo1/c;

    .line 78
    .line 79
    if-eqz v7, :cond_2

    .line 80
    .line 81
    move-object v7, v5

    .line 82
    check-cast v7, Lo1/c;

    .line 83
    .line 84
    iget-object v8, v7, Lo1/c;->L:LO0/i$b;

    .line 85
    .line 86
    instance-of v8, v8, Ln1/d;

    .line 87
    .line 88
    if-eqz v8, :cond_2

    .line 89
    .line 90
    iget-object v7, v7, Lo1/c;->T:Ljava/util/HashSet;

    .line 91
    .line 92
    invoke-virtual {v7, p1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v7

    .line 96
    if-eqz v7, :cond_2

    .line 97
    .line 98
    invoke-virtual {p2, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    :cond_2
    invoke-interface {v5}, Ln1/f;->e0()Lde/f;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    invoke-virtual {v5, p1}, Lde/f;->H0(Ln1/c;)Z

    .line 106
    .line 107
    .line 108
    move-result v5

    .line 109
    if-eqz v5, :cond_9

    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_3
    iget v7, v5, LO0/i$c;->c:I

    .line 113
    .line 114
    and-int/lit8 v7, v7, 0x20

    .line 115
    .line 116
    if-eqz v7, :cond_9

    .line 117
    .line 118
    instance-of v7, v5, Lo1/m;

    .line 119
    .line 120
    if-eqz v7, :cond_9

    .line 121
    .line 122
    move-object v7, v5

    .line 123
    check-cast v7, Lo1/m;

    .line 124
    .line 125
    iget-object v7, v7, Lo1/m;->M:LO0/i$c;

    .line 126
    .line 127
    move v8, v3

    .line 128
    :goto_3
    const/4 v9, 0x1

    .line 129
    if-eqz v7, :cond_8

    .line 130
    .line 131
    iget v10, v7, LO0/i$c;->c:I

    .line 132
    .line 133
    and-int/lit8 v10, v10, 0x20

    .line 134
    .line 135
    if-eqz v10, :cond_7

    .line 136
    .line 137
    add-int/lit8 v8, v8, 0x1

    .line 138
    .line 139
    if-ne v8, v9, :cond_4

    .line 140
    .line 141
    move-object v5, v7

    .line 142
    goto :goto_4

    .line 143
    :cond_4
    if-nez v6, :cond_5

    .line 144
    .line 145
    new-instance v6, LB0/c;

    .line 146
    .line 147
    new-array v9, v1, [LO0/i$c;

    .line 148
    .line 149
    invoke-direct {v6, v3, v9}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    :cond_5
    if-eqz v5, :cond_6

    .line 153
    .line 154
    invoke-virtual {v6, v5}, LB0/c;->e(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    move-object v5, v4

    .line 158
    :cond_6
    invoke-virtual {v6, v7}, LB0/c;->e(Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    :cond_7
    :goto_4
    iget-object v7, v7, LO0/i$c;->f:LO0/i$c;

    .line 162
    .line 163
    goto :goto_3

    .line 164
    :cond_8
    if-ne v8, v9, :cond_9

    .line 165
    .line 166
    goto :goto_2

    .line 167
    :cond_9
    invoke-static {v6}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 168
    .line 169
    .line 170
    move-result-object v5

    .line 171
    goto :goto_2

    .line 172
    :cond_a
    iget-object v2, v2, LO0/i$c;->f:LO0/i$c;

    .line 173
    .line 174
    goto :goto_1

    .line 175
    :cond_b
    invoke-static {v0, p0}, Lo1/k;->a(LB0/c;LO0/i$c;)V

    .line 176
    .line 177
    .line 178
    goto/16 :goto_0

    .line 179
    .line 180
    :cond_c
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Ln1/e;->f:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Ln1/e;->f:Z

    .line 7
    .line 8
    new-instance v0, Ln1/e$a;

    .line 9
    .line 10
    invoke-direct {v0, p0}, Ln1/e$a;-><init>(Ln1/e;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Ln1/e;->a:Landroidx/compose/ui/platform/a;

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroidx/compose/ui/platform/a;->I(Loi/a;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method
