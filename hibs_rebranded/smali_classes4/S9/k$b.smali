.class public LS9/k$b;
.super LS9/k$c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS9/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public final c:LS9/k;

.field public final d:Ljava/lang/String;

.field public final e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public g:Ljava/lang/Integer;

.field public h:Ljava/lang/Long;

.field public i:Ljava/lang/Integer;

.field public j:Ljava/lang/Long;

.field public k:Ljava/lang/String;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public l:Ljava/lang/Integer;

.field public m:LS9/k$d;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public n:LS9/k$e;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field


# direct methods
.method public constructor <init>(LS9/k;LX9/i;Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0, p2}, LS9/k$c;-><init>(LX9/i;)V

    .line 3
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    iput-object p2, p0, LS9/k$b;->e:Ljava/util/List;

    .line 4
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    iput-object p2, p0, LS9/k$b;->f:Ljava/util/List;

    .line 5
    iput-object p1, p0, LS9/k$b;->c:LS9/k;

    .line 6
    iput-object p3, p0, LS9/k$b;->d:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(LS9/k;LX9/i;Ljava/lang/String;LS9/k$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, LS9/k$b;-><init>(LS9/k;LX9/i;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public b(LX9/i;)I
    .locals 6

    .line 1
    iget-object v0, p0, LS9/k$b;->d:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, LX9/i;->y(Ljava/lang/CharSequence;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, LS9/k$b;->k:Ljava/lang/String;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1, v1}, LX9/i;->y(Ljava/lang/CharSequence;)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v1, 0x0

    .line 18
    :goto_0
    iget-object v3, p0, LS9/k$b;->c:LS9/k;

    .line 19
    .line 20
    iget-object v4, p0, LS9/k$b;->e:Ljava/util/List;

    .line 21
    .line 22
    invoke-static {v3, v4}, LS9/k;->b(LS9/k;Ljava/util/List;)I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    iget-object v4, p0, LS9/k$b;->f:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    iget-object v2, p0, LS9/k$b;->c:LS9/k;

    .line 36
    .line 37
    iget-object v4, p0, LS9/k$b;->f:Ljava/util/List;

    .line 38
    .line 39
    invoke-static {v2, v4}, LS9/k;->b(LS9/k;Ljava/util/List;)I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    :goto_1
    invoke-static {p1}, Laa/h;->j0(LX9/i;)V

    .line 44
    .line 45
    .line 46
    invoke-static {p1, v0}, Laa/h;->C(LX9/i;I)V

    .line 47
    .line 48
    .line 49
    invoke-static {p1, v3}, Laa/h;->E(LX9/i;I)V

    .line 50
    .line 51
    .line 52
    if-eqz v2, :cond_2

    .line 53
    .line 54
    invoke-static {p1, v2}, Laa/h;->F(LX9/i;I)V

    .line 55
    .line 56
    .line 57
    :cond_2
    iget-object v0, p0, LS9/k$b;->g:Ljava/lang/Integer;

    .line 58
    .line 59
    if-eqz v0, :cond_3

    .line 60
    .line 61
    iget-object v2, p0, LS9/k$b;->h:Ljava/lang/Long;

    .line 62
    .line 63
    if-eqz v2, :cond_3

    .line 64
    .line 65
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    int-to-long v2, v0

    .line 70
    iget-object v0, p0, LS9/k$b;->h:Ljava/lang/Long;

    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 73
    .line 74
    .line 75
    move-result-wide v4

    .line 76
    invoke-static {p1, v2, v3, v4, v5}, Laa/f;->e(LX9/i;JJ)I

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    invoke-static {p1, v0}, Laa/h;->A(LX9/i;I)V

    .line 81
    .line 82
    .line 83
    :cond_3
    iget-object v0, p0, LS9/k$b;->i:Ljava/lang/Integer;

    .line 84
    .line 85
    if-eqz v0, :cond_4

    .line 86
    .line 87
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    int-to-long v2, v0

    .line 92
    iget-object v0, p0, LS9/k$b;->j:Ljava/lang/Long;

    .line 93
    .line 94
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 95
    .line 96
    .line 97
    move-result-wide v4

    .line 98
    invoke-static {p1, v2, v3, v4, v5}, Laa/f;->e(LX9/i;JJ)I

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    invoke-static {p1, v0}, Laa/h;->B(LX9/i;I)V

    .line 103
    .line 104
    .line 105
    :cond_4
    if-eqz v1, :cond_5

    .line 106
    .line 107
    invoke-static {p1, v1}, Laa/h;->y(LX9/i;I)V

    .line 108
    .line 109
    .line 110
    :cond_5
    iget-object v0, p0, LS9/k$b;->l:Ljava/lang/Integer;

    .line 111
    .line 112
    if-eqz v0, :cond_6

    .line 113
    .line 114
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    int-to-long v0, v0

    .line 119
    invoke-static {p1, v0, v1}, Laa/h;->z(LX9/i;J)V

    .line 120
    .line 121
    .line 122
    :cond_6
    invoke-static {p1}, Laa/h;->I(LX9/i;)I

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    return p1
.end method

.method public e()LS9/k;
    .locals 2

    .line 1
    invoke-virtual {p0}, LS9/k$c;->a()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LS9/k$b;->g()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LS9/k$b;->c:LS9/k;

    .line 8
    .line 9
    invoke-static {v0}, LS9/k;->a(LS9/k;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p0}, LS9/k$c;->c()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, LS9/k$b;->c:LS9/k;

    .line 25
    .line 26
    return-object v0
.end method

.method public f(Ljava/lang/String;)LS9/k$b;
    .locals 0

    .line 1
    invoke-virtual {p0}, LS9/k$c;->a()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS9/k$b;->k:Ljava/lang/String;

    .line 5
    .line 6
    return-object p0
.end method

.method public final g()V
    .locals 3

    .line 1
    iget-object v0, p0, LS9/k$b;->m:LS9/k$d;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v1, p0, LS9/k$b;->n:LS9/k$e;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 11
    .line 12
    const-string v1, "Must not build property and relation at the same time."

    .line 13
    .line 14
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw v0

    .line 18
    :cond_1
    :goto_0
    const/4 v1, 0x0

    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    iget-object v2, p0, LS9/k$b;->e:Ljava/util/List;

    .line 22
    .line 23
    invoke-virtual {v0}, LS9/k$c;->c()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    iput-object v1, p0, LS9/k$b;->m:LS9/k$d;

    .line 35
    .line 36
    :cond_2
    iget-object v0, p0, LS9/k$b;->n:LS9/k$e;

    .line 37
    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    iget-object v2, p0, LS9/k$b;->f:Ljava/util/List;

    .line 41
    .line 42
    invoke-virtual {v0}, LS9/k$c;->c()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    iput-object v1, p0, LS9/k$b;->n:LS9/k$e;

    .line 54
    .line 55
    :cond_3
    return-void
.end method

.method public h(I)LS9/k$b;
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, LS9/k$b;->l:Ljava/lang/Integer;

    .line 6
    .line 7
    return-object p0
.end method

.method public i(IJ)LS9/k$b;
    .locals 0

    .line 1
    invoke-virtual {p0}, LS9/k$c;->a()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, LS9/k$b;->g:Ljava/lang/Integer;

    .line 9
    .line 10
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, LS9/k$b;->h:Ljava/lang/Long;

    .line 15
    .line 16
    return-object p0
.end method

.method public j(IJ)LS9/k$b;
    .locals 0

    .line 1
    invoke-virtual {p0}, LS9/k$c;->a()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, LS9/k$b;->i:Ljava/lang/Integer;

    .line 9
    .line 10
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, LS9/k$b;->j:Ljava/lang/Long;

    .line 15
    .line 16
    return-object p0
.end method

.method public k(Ljava/lang/String;I)LS9/k$d;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, p2}, LS9/k$b;->l(Ljava/lang/String;Ljava/lang/String;I)LS9/k$d;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public l(Ljava/lang/String;Ljava/lang/String;I)LS9/k$d;
    .locals 1
    .param p2    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0, p3}, LS9/k$b;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LS9/k$d;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LS9/k$d;
    .locals 8
    .param p2    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, LS9/k$c;->a()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LS9/k$b;->g()V

    .line 5
    .line 6
    .line 7
    new-instance v7, LS9/k$d;

    .line 8
    .line 9
    invoke-virtual {p0}, LS9/k$c;->d()LX9/i;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const/4 v6, 0x0

    .line 14
    move-object v0, v7

    .line 15
    move-object v2, p1

    .line 16
    move-object v3, p2

    .line 17
    move-object v4, p3

    .line 18
    move v5, p4

    .line 19
    invoke-direct/range {v0 .. v6}, LS9/k$d;-><init>(LX9/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILS9/k$a;)V

    .line 20
    .line 21
    .line 22
    iput-object v7, p0, LS9/k$b;->m:LS9/k$d;

    .line 23
    .line 24
    return-object v7
.end method

.method public n(Ljava/lang/String;IJIJ)LS9/k$e;
    .locals 11

    .line 1
    invoke-virtual {p0}, LS9/k$c;->a()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LS9/k$b;->g()V

    .line 5
    .line 6
    .line 7
    new-instance v10, LS9/k$e;

    .line 8
    .line 9
    invoke-virtual {p0}, LS9/k$c;->d()LX9/i;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const/4 v9, 0x0

    .line 14
    move-object v0, v10

    .line 15
    move-object v2, p1

    .line 16
    move v3, p2

    .line 17
    move-wide v4, p3

    .line 18
    move/from16 v6, p5

    .line 19
    .line 20
    move-wide/from16 v7, p6

    .line 21
    .line 22
    invoke-direct/range {v0 .. v9}, LS9/k$e;-><init>(LX9/i;Ljava/lang/String;IJIJLS9/k$a;)V

    .line 23
    .line 24
    .line 25
    move-object v0, p0

    .line 26
    iput-object v10, v0, LS9/k$b;->n:LS9/k$e;

    .line 27
    .line 28
    return-object v10
.end method
