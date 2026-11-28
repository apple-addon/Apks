.class public final LD3/j;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LD3/j$b;,
        LD3/j$a;
    }
.end annotation


# instance fields
.field public final a:LD3/j$b;

.field public final b:Ljava/util/ArrayDeque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayDeque<",
            "LC3/K;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Ljava/util/ArrayDeque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayDeque<",
            "LD3/j$a;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Ljava/util/PriorityQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/PriorityQueue<",
            "LD3/j$a;",
            ">;"
        }
    .end annotation
.end field

.field public e:I

.field public f:LD3/j$a;


# direct methods
.method public constructor <init>(LD3/j$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LD3/j;->a:LD3/j$b;

    .line 5
    .line 6
    new-instance p1, Ljava/util/ArrayDeque;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LD3/j;->b:Ljava/util/ArrayDeque;

    .line 12
    .line 13
    new-instance p1, Ljava/util/ArrayDeque;

    .line 14
    .line 15
    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, LD3/j;->c:Ljava/util/ArrayDeque;

    .line 19
    .line 20
    new-instance p1, Ljava/util/PriorityQueue;

    .line 21
    .line 22
    invoke-direct {p1}, Ljava/util/PriorityQueue;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, LD3/j;->d:Ljava/util/PriorityQueue;

    .line 26
    .line 27
    const/4 p1, -0x1

    .line 28
    iput p1, p0, LD3/j;->e:I

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public final a(JLC3/K;)V
    .locals 8

    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    cmp-long v0, p1, v0

    .line 7
    .line 8
    if-eqz v0, :cond_6

    .line 9
    .line 10
    iget v1, p0, LD3/j;->e:I

    .line 11
    .line 12
    if-eqz v1, :cond_6

    .line 13
    .line 14
    iget-object v2, p0, LD3/j;->d:Ljava/util/PriorityQueue;

    .line 15
    .line 16
    const/4 v3, -0x1

    .line 17
    if-eq v1, v3, :cond_0

    .line 18
    .line 19
    invoke-virtual {v2}, Ljava/util/PriorityQueue;->size()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    iget v4, p0, LD3/j;->e:I

    .line 24
    .line 25
    if-lt v1, v4, :cond_0

    .line 26
    .line 27
    invoke-virtual {v2}, Ljava/util/PriorityQueue;->peek()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, LD3/j$a;

    .line 32
    .line 33
    sget v4, LC3/d0;->a:I

    .line 34
    .line 35
    iget-wide v4, v1, LD3/j$a;->b:J

    .line 36
    .line 37
    cmp-long v1, p1, v4

    .line 38
    .line 39
    if-gez v1, :cond_0

    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_0
    iget-object v1, p0, LD3/j;->b:Ljava/util/ArrayDeque;

    .line 43
    .line 44
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-eqz v4, :cond_1

    .line 49
    .line 50
    new-instance v1, LC3/K;

    .line 51
    .line 52
    invoke-direct {v1}, LC3/K;-><init>()V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    check-cast v1, LC3/K;

    .line 61
    .line 62
    :goto_0
    invoke-virtual {p3}, LC3/K;->a()I

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    invoke-virtual {v1, v4}, LC3/K;->K(I)V

    .line 67
    .line 68
    .line 69
    iget-object v4, p3, LC3/K;->a:[B

    .line 70
    .line 71
    iget p3, p3, LC3/K;->b:I

    .line 72
    .line 73
    iget-object v5, v1, LC3/K;->a:[B

    .line 74
    .line 75
    invoke-virtual {v1}, LC3/K;->a()I

    .line 76
    .line 77
    .line 78
    move-result v6

    .line 79
    const/4 v7, 0x0

    .line 80
    invoke-static {v4, p3, v5, v7, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 81
    .line 82
    .line 83
    iget-object p3, p0, LD3/j;->f:LD3/j$a;

    .line 84
    .line 85
    if-eqz p3, :cond_2

    .line 86
    .line 87
    iget-wide v4, p3, LD3/j$a;->b:J

    .line 88
    .line 89
    cmp-long v4, p1, v4

    .line 90
    .line 91
    if-nez v4, :cond_2

    .line 92
    .line 93
    iget-object p0, p3, LD3/j$a;->a:Ljava/util/ArrayList;

    .line 94
    .line 95
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :cond_2
    iget-object p3, p0, LD3/j;->c:Ljava/util/ArrayDeque;

    .line 100
    .line 101
    invoke-virtual {p3}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 102
    .line 103
    .line 104
    move-result v4

    .line 105
    if-eqz v4, :cond_3

    .line 106
    .line 107
    new-instance p3, LD3/j$a;

    .line 108
    .line 109
    invoke-direct {p3}, LD3/j$a;-><init>()V

    .line 110
    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_3
    invoke-virtual {p3}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p3

    .line 117
    check-cast p3, LD3/j$a;

    .line 118
    .line 119
    :goto_1
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 120
    .line 121
    .line 122
    if-eqz v0, :cond_4

    .line 123
    .line 124
    const/4 v7, 0x1

    .line 125
    :cond_4
    invoke-static {v7}, LF3/m;->n(Z)V

    .line 126
    .line 127
    .line 128
    iget-object v0, p3, LD3/j$a;->a:Ljava/util/ArrayList;

    .line 129
    .line 130
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 131
    .line 132
    .line 133
    move-result v4

    .line 134
    invoke-static {v4}, LF3/m;->y(Z)V

    .line 135
    .line 136
    .line 137
    iput-wide p1, p3, LD3/j$a;->b:J

    .line 138
    .line 139
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    invoke-virtual {v2, p3}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    iput-object p3, p0, LD3/j;->f:LD3/j$a;

    .line 146
    .line 147
    iget p1, p0, LD3/j;->e:I

    .line 148
    .line 149
    if-eq p1, v3, :cond_5

    .line 150
    .line 151
    invoke-virtual {p0, p1}, LD3/j;->b(I)V

    .line 152
    .line 153
    .line 154
    :cond_5
    return-void

    .line 155
    :cond_6
    :goto_2
    iget-object p0, p0, LD3/j;->a:LD3/j$b;

    .line 156
    .line 157
    invoke-interface {p0, p1, p2, p3}, LD3/j$b;->b(JLC3/K;)V

    .line 158
    .line 159
    .line 160
    return-void
.end method

.method public final b(I)V
    .locals 7

    .line 1
    :goto_0
    iget-object v0, p0, LD3/j;->d:Ljava/util/PriorityQueue;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/PriorityQueue;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-le v1, p1, :cond_2

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/PriorityQueue;->poll()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, LD3/j$a;

    .line 14
    .line 15
    sget v1, LC3/d0;->a:I

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    :goto_1
    iget-object v2, v0, LD3/j$a;->a:Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    iget-object v3, v0, LD3/j$a;->a:Ljava/util/ArrayList;

    .line 25
    .line 26
    if-ge v1, v2, :cond_0

    .line 27
    .line 28
    iget-wide v4, v0, LD3/j$a;->b:J

    .line 29
    .line 30
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    check-cast v2, LC3/K;

    .line 35
    .line 36
    iget-object v6, p0, LD3/j;->a:LD3/j$b;

    .line 37
    .line 38
    invoke-interface {v6, v4, v5, v2}, LD3/j$b;->b(JLC3/K;)V

    .line 39
    .line 40
    .line 41
    iget-object v2, p0, LD3/j;->b:Ljava/util/ArrayDeque;

    .line 42
    .line 43
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    check-cast v3, LC3/K;

    .line 48
    .line 49
    invoke-virtual {v2, v3}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    add-int/lit8 v1, v1, 0x1

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_0
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 56
    .line 57
    .line 58
    iget-object v1, p0, LD3/j;->f:LD3/j$a;

    .line 59
    .line 60
    if-eqz v1, :cond_1

    .line 61
    .line 62
    iget-wide v1, v1, LD3/j$a;->b:J

    .line 63
    .line 64
    iget-wide v3, v0, LD3/j$a;->b:J

    .line 65
    .line 66
    cmp-long v1, v1, v3

    .line 67
    .line 68
    if-nez v1, :cond_1

    .line 69
    .line 70
    const/4 v1, 0x0

    .line 71
    iput-object v1, p0, LD3/j;->f:LD3/j$a;

    .line 72
    .line 73
    :cond_1
    iget-object v1, p0, LD3/j;->c:Ljava/util/ArrayDeque;

    .line 74
    .line 75
    invoke-virtual {v1, v0}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_2
    return-void
.end method

.method public final c(I)V
    .locals 1

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 v0, 0x0

    .line 6
    :goto_0
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 7
    .line 8
    .line 9
    iput p1, p0, LD3/j;->e:I

    .line 10
    .line 11
    invoke-virtual {p0, p1}, LD3/j;->b(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
