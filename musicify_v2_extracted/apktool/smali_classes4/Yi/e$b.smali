.class public final LYi/e$b;
.super Lej/h$b;
.source "MusicApp"

# interfaces
.implements Lej/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LYi/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lej/h$b<",
        "LYi/e;",
        "LYi/e$b;",
        ">;",
        "Lej/q;"
    }
.end annotation


# instance fields
.field public b:I

.field public c:LYi/e$c;

.field public d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LYi/g;",
            ">;"
        }
    .end annotation
.end field

.field public e:LYi/g;

.field public f:LYi/e$d;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lej/h$b;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LYi/e$c;->RETURNS_CONSTANT:LYi/e$c;

    .line 5
    .line 6
    iput-object v0, p0, LYi/e$b;->c:LYi/e$c;

    .line 7
    .line 8
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 9
    .line 10
    iput-object v0, p0, LYi/e$b;->d:Ljava/util/List;

    .line 11
    .line 12
    sget-object v0, LYi/g;->x:LYi/g;

    .line 13
    .line 14
    iput-object v0, p0, LYi/e$b;->e:LYi/g;

    .line 15
    .line 16
    sget-object v0, LYi/e$d;->AT_MOST_ONCE:LYi/e$d;

    .line 17
    .line 18
    iput-object v0, p0, LYi/e$b;->f:LYi/e$d;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final bridge synthetic b(Lej/d;Lej/f;)Lej/a$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LYi/e$b;->h(Lej/d;Lej/f;)V

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public final build()Lej/p;
    .locals 1

    .line 1
    invoke-virtual {p0}, LYi/e$b;->f()LYi/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LYi/e;->isInitialized()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance p0, Lej/v;

    .line 13
    .line 14
    invoke-direct {p0}, Lej/v;-><init>()V

    .line 15
    .line 16
    .line 17
    throw p0
.end method

.method public final c()Lej/h$b;
    .locals 1

    .line 1
    new-instance v0, LYi/e$b;

    .line 2
    .line 3
    invoke-direct {v0}, LYi/e$b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LYi/e$b;->f()LYi/e;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {v0, p0}, LYi/e$b;->g(LYi/e;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public final clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    new-instance v0, LYi/e$b;

    .line 2
    .line 3
    invoke-direct {v0}, LYi/e$b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LYi/e$b;->f()LYi/e;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {v0, p0}, LYi/e$b;->g(LYi/e;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public final bridge synthetic d0(Lej/d;Lej/f;)Lej/p$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LYi/e$b;->h(Lej/d;Lej/f;)V

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public final bridge synthetic e(Lej/h;)Lej/h$b;
    .locals 0

    .line 1
    check-cast p1, LYi/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LYi/e$b;->g(LYi/e;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final f()LYi/e;
    .locals 5

    .line 1
    new-instance v0, LYi/e;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LYi/e;-><init>(LYi/e$b;)V

    .line 4
    .line 5
    .line 6
    iget v1, p0, LYi/e$b;->b:I

    .line 7
    .line 8
    and-int/lit8 v2, v1, 0x1

    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    if-ne v2, v3, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v3, 0x0

    .line 15
    :goto_0
    iget-object v2, p0, LYi/e$b;->c:LYi/e$c;

    .line 16
    .line 17
    iput-object v2, v0, LYi/e;->c:LYi/e$c;

    .line 18
    .line 19
    and-int/lit8 v2, v1, 0x2

    .line 20
    .line 21
    const/4 v4, 0x2

    .line 22
    if-ne v2, v4, :cond_1

    .line 23
    .line 24
    iget-object v2, p0, LYi/e$b;->d:Ljava/util/List;

    .line 25
    .line 26
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    iput-object v2, p0, LYi/e$b;->d:Ljava/util/List;

    .line 31
    .line 32
    iget v2, p0, LYi/e$b;->b:I

    .line 33
    .line 34
    and-int/lit8 v2, v2, -0x3

    .line 35
    .line 36
    iput v2, p0, LYi/e$b;->b:I

    .line 37
    .line 38
    :cond_1
    iget-object v2, p0, LYi/e$b;->d:Ljava/util/List;

    .line 39
    .line 40
    iput-object v2, v0, LYi/e;->d:Ljava/util/List;

    .line 41
    .line 42
    and-int/lit8 v2, v1, 0x4

    .line 43
    .line 44
    const/4 v4, 0x4

    .line 45
    if-ne v2, v4, :cond_2

    .line 46
    .line 47
    or-int/lit8 v3, v3, 0x2

    .line 48
    .line 49
    :cond_2
    iget-object v2, p0, LYi/e$b;->e:LYi/g;

    .line 50
    .line 51
    iput-object v2, v0, LYi/e;->e:LYi/g;

    .line 52
    .line 53
    const/16 v2, 0x8

    .line 54
    .line 55
    and-int/2addr v1, v2

    .line 56
    if-ne v1, v2, :cond_3

    .line 57
    .line 58
    or-int/lit8 v3, v3, 0x4

    .line 59
    .line 60
    :cond_3
    iget-object p0, p0, LYi/e$b;->f:LYi/e$d;

    .line 61
    .line 62
    iput-object p0, v0, LYi/e;->f:LYi/e$d;

    .line 63
    .line 64
    iput v3, v0, LYi/e;->b:I

    .line 65
    .line 66
    return-object v0
.end method

.method public final g(LYi/e;)V
    .locals 4

    .line 1
    sget-object v0, LYi/e;->j:LYi/e;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p1, LYi/e;->b:I

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    and-int/2addr v0, v1

    .line 10
    if-ne v0, v1, :cond_1

    .line 11
    .line 12
    iget-object v0, p1, LYi/e;->c:LYi/e$c;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    iget v2, p0, LYi/e$b;->b:I

    .line 18
    .line 19
    or-int/2addr v2, v1

    .line 20
    iput v2, p0, LYi/e$b;->b:I

    .line 21
    .line 22
    iput-object v0, p0, LYi/e$b;->c:LYi/e$c;

    .line 23
    .line 24
    :cond_1
    iget-object v0, p1, LYi/e;->d:Ljava/util/List;

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    const/4 v2, 0x2

    .line 31
    if-nez v0, :cond_4

    .line 32
    .line 33
    iget-object v0, p0, LYi/e$b;->d:Ljava/util/List;

    .line 34
    .line 35
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    iget-object v0, p1, LYi/e;->d:Ljava/util/List;

    .line 42
    .line 43
    iput-object v0, p0, LYi/e$b;->d:Ljava/util/List;

    .line 44
    .line 45
    iget v0, p0, LYi/e$b;->b:I

    .line 46
    .line 47
    and-int/lit8 v0, v0, -0x3

    .line 48
    .line 49
    iput v0, p0, LYi/e$b;->b:I

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    iget v0, p0, LYi/e$b;->b:I

    .line 53
    .line 54
    and-int/2addr v0, v2

    .line 55
    if-eq v0, v2, :cond_3

    .line 56
    .line 57
    new-instance v0, Ljava/util/ArrayList;

    .line 58
    .line 59
    iget-object v3, p0, LYi/e$b;->d:Ljava/util/List;

    .line 60
    .line 61
    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 62
    .line 63
    .line 64
    iput-object v0, p0, LYi/e$b;->d:Ljava/util/List;

    .line 65
    .line 66
    iget v0, p0, LYi/e$b;->b:I

    .line 67
    .line 68
    or-int/2addr v0, v2

    .line 69
    iput v0, p0, LYi/e$b;->b:I

    .line 70
    .line 71
    :cond_3
    iget-object v0, p0, LYi/e$b;->d:Ljava/util/List;

    .line 72
    .line 73
    iget-object v3, p1, LYi/e;->d:Ljava/util/List;

    .line 74
    .line 75
    invoke-interface {v0, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 76
    .line 77
    .line 78
    :cond_4
    :goto_0
    iget v0, p1, LYi/e;->b:I

    .line 79
    .line 80
    and-int/2addr v0, v2

    .line 81
    if-ne v0, v2, :cond_5

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_5
    const/4 v1, 0x0

    .line 85
    :goto_1
    const/4 v0, 0x4

    .line 86
    if-eqz v1, :cond_7

    .line 87
    .line 88
    iget-object v1, p1, LYi/e;->e:LYi/g;

    .line 89
    .line 90
    iget v2, p0, LYi/e$b;->b:I

    .line 91
    .line 92
    and-int/2addr v2, v0

    .line 93
    if-ne v2, v0, :cond_6

    .line 94
    .line 95
    iget-object v2, p0, LYi/e$b;->e:LYi/g;

    .line 96
    .line 97
    sget-object v3, LYi/g;->x:LYi/g;

    .line 98
    .line 99
    if-eq v2, v3, :cond_6

    .line 100
    .line 101
    new-instance v3, LYi/g$b;

    .line 102
    .line 103
    invoke-direct {v3}, LYi/g$b;-><init>()V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v3, v2}, LYi/g$b;->g(LYi/g;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v3, v1}, LYi/g$b;->g(LYi/g;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v3}, LYi/g$b;->f()LYi/g;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    iput-object v1, p0, LYi/e$b;->e:LYi/g;

    .line 117
    .line 118
    goto :goto_2

    .line 119
    :cond_6
    iput-object v1, p0, LYi/e$b;->e:LYi/g;

    .line 120
    .line 121
    :goto_2
    iget v1, p0, LYi/e$b;->b:I

    .line 122
    .line 123
    or-int/2addr v1, v0

    .line 124
    iput v1, p0, LYi/e$b;->b:I

    .line 125
    .line 126
    :cond_7
    iget v1, p1, LYi/e;->b:I

    .line 127
    .line 128
    and-int/2addr v1, v0

    .line 129
    if-ne v1, v0, :cond_8

    .line 130
    .line 131
    iget-object v0, p1, LYi/e;->f:LYi/e$d;

    .line 132
    .line 133
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 134
    .line 135
    .line 136
    iget v1, p0, LYi/e$b;->b:I

    .line 137
    .line 138
    or-int/lit8 v1, v1, 0x8

    .line 139
    .line 140
    iput v1, p0, LYi/e$b;->b:I

    .line 141
    .line 142
    iput-object v0, p0, LYi/e$b;->f:LYi/e$d;

    .line 143
    .line 144
    :cond_8
    iget-object v0, p0, Lej/h$b;->a:Lej/c;

    .line 145
    .line 146
    iget-object p1, p1, LYi/e;->a:Lej/c;

    .line 147
    .line 148
    invoke-virtual {v0, p1}, Lej/c;->e(Lej/c;)Lej/c;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    iput-object p1, p0, Lej/h$b;->a:Lej/c;

    .line 153
    .line 154
    return-void
.end method

.method public final h(Lej/d;Lej/f;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget-object v1, LYi/e;->k:LYi/e$a;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    new-instance v1, LYi/e;

    .line 8
    .line 9
    invoke-direct {v1, p1, p2}, LYi/e;-><init>(Lej/d;Lej/f;)V
    :try_end_0
    .catch Lej/j; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v1}, LYi/e$b;->g(LYi/e;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    goto :goto_0

    .line 18
    :catch_0
    move-exception p1

    .line 19
    :try_start_1
    iget-object p2, p1, Lej/j;->a:Lej/p;

    .line 20
    .line 21
    check-cast p2, LYi/e;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    .line 23
    :try_start_2
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 24
    :catchall_1
    move-exception p1

    .line 25
    move-object v0, p2

    .line 26
    :goto_0
    if-eqz v0, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0, v0}, LYi/e$b;->g(LYi/e;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    throw p1
.end method
