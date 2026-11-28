.class public final Lbj/a$d$c$b;
.super Lej/h$b;
.source "MusicApp"

# interfaces
.implements Lej/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lbj/a$d$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lej/h$b<",
        "Lbj/a$d$c;",
        "Lbj/a$d$c$b;",
        ">;",
        "Lej/q;"
    }
.end annotation


# instance fields
.field public b:I

.field public c:I

.field public d:I

.field public e:Ljava/lang/Object;

.field public f:Lbj/a$d$c$c;

.field public g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lej/h$b;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput v0, p0, Lbj/a$d$c$b;->c:I

    .line 6
    .line 7
    const-string v0, ""

    .line 8
    .line 9
    iput-object v0, p0, Lbj/a$d$c$b;->e:Ljava/lang/Object;

    .line 10
    .line 11
    sget-object v0, Lbj/a$d$c$c;->NONE:Lbj/a$d$c$c;

    .line 12
    .line 13
    iput-object v0, p0, Lbj/a$d$c$b;->f:Lbj/a$d$c$c;

    .line 14
    .line 15
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 16
    .line 17
    iput-object v0, p0, Lbj/a$d$c$b;->g:Ljava/util/List;

    .line 18
    .line 19
    iput-object v0, p0, Lbj/a$d$c$b;->h:Ljava/util/List;

    .line 20
    .line 21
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
    invoke-virtual {p0, p1, p2}, Lbj/a$d$c$b;->h(Lej/d;Lej/f;)V

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public final build()Lej/p;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lbj/a$d$c$b;->f()Lbj/a$d$c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lbj/a$d$c;->isInitialized()Z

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
    new-instance v0, Lbj/a$d$c$b;

    .line 2
    .line 3
    invoke-direct {v0}, Lbj/a$d$c$b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lbj/a$d$c$b;->f()Lbj/a$d$c;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {v0, p0}, Lbj/a$d$c$b;->g(Lbj/a$d$c;)V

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
    new-instance v0, Lbj/a$d$c$b;

    .line 2
    .line 3
    invoke-direct {v0}, Lbj/a$d$c$b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lbj/a$d$c$b;->f()Lbj/a$d$c;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {v0, p0}, Lbj/a$d$c$b;->g(Lbj/a$d$c;)V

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
    invoke-virtual {p0, p1, p2}, Lbj/a$d$c$b;->h(Lej/d;Lej/f;)V

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public final bridge synthetic e(Lej/h;)Lej/h$b;
    .locals 0

    .line 1
    check-cast p1, Lbj/a$d$c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lbj/a$d$c$b;->g(Lbj/a$d$c;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final f()Lbj/a$d$c;
    .locals 5

    .line 1
    new-instance v0, Lbj/a$d$c;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lbj/a$d$c;-><init>(Lbj/a$d$c$b;)V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lbj/a$d$c$b;->b:I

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
    iget v2, p0, Lbj/a$d$c$b;->c:I

    .line 16
    .line 17
    iput v2, v0, Lbj/a$d$c;->c:I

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
    or-int/lit8 v3, v3, 0x2

    .line 25
    .line 26
    :cond_1
    iget v2, p0, Lbj/a$d$c$b;->d:I

    .line 27
    .line 28
    iput v2, v0, Lbj/a$d$c;->d:I

    .line 29
    .line 30
    and-int/lit8 v2, v1, 0x4

    .line 31
    .line 32
    const/4 v4, 0x4

    .line 33
    if-ne v2, v4, :cond_2

    .line 34
    .line 35
    or-int/lit8 v3, v3, 0x4

    .line 36
    .line 37
    :cond_2
    iget-object v2, p0, Lbj/a$d$c$b;->e:Ljava/lang/Object;

    .line 38
    .line 39
    iput-object v2, v0, Lbj/a$d$c;->e:Ljava/lang/Object;

    .line 40
    .line 41
    and-int/lit8 v2, v1, 0x8

    .line 42
    .line 43
    const/16 v4, 0x8

    .line 44
    .line 45
    if-ne v2, v4, :cond_3

    .line 46
    .line 47
    or-int/lit8 v3, v3, 0x8

    .line 48
    .line 49
    :cond_3
    iget-object v2, p0, Lbj/a$d$c$b;->f:Lbj/a$d$c$c;

    .line 50
    .line 51
    iput-object v2, v0, Lbj/a$d$c;->f:Lbj/a$d$c$c;

    .line 52
    .line 53
    const/16 v2, 0x10

    .line 54
    .line 55
    and-int/2addr v1, v2

    .line 56
    if-ne v1, v2, :cond_4

    .line 57
    .line 58
    iget-object v1, p0, Lbj/a$d$c$b;->g:Ljava/util/List;

    .line 59
    .line 60
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    iput-object v1, p0, Lbj/a$d$c$b;->g:Ljava/util/List;

    .line 65
    .line 66
    iget v1, p0, Lbj/a$d$c$b;->b:I

    .line 67
    .line 68
    and-int/lit8 v1, v1, -0x11

    .line 69
    .line 70
    iput v1, p0, Lbj/a$d$c$b;->b:I

    .line 71
    .line 72
    :cond_4
    iget-object v1, p0, Lbj/a$d$c$b;->g:Ljava/util/List;

    .line 73
    .line 74
    iput-object v1, v0, Lbj/a$d$c;->g:Ljava/util/List;

    .line 75
    .line 76
    iget v1, p0, Lbj/a$d$c$b;->b:I

    .line 77
    .line 78
    const/16 v2, 0x20

    .line 79
    .line 80
    and-int/2addr v1, v2

    .line 81
    if-ne v1, v2, :cond_5

    .line 82
    .line 83
    iget-object v1, p0, Lbj/a$d$c$b;->h:Ljava/util/List;

    .line 84
    .line 85
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    iput-object v1, p0, Lbj/a$d$c$b;->h:Ljava/util/List;

    .line 90
    .line 91
    iget v1, p0, Lbj/a$d$c$b;->b:I

    .line 92
    .line 93
    and-int/lit8 v1, v1, -0x21

    .line 94
    .line 95
    iput v1, p0, Lbj/a$d$c$b;->b:I

    .line 96
    .line 97
    :cond_5
    iget-object p0, p0, Lbj/a$d$c$b;->h:Ljava/util/List;

    .line 98
    .line 99
    iput-object p0, v0, Lbj/a$d$c;->j:Ljava/util/List;

    .line 100
    .line 101
    iput v3, v0, Lbj/a$d$c;->b:I

    .line 102
    .line 103
    return-object v0
.end method

.method public final g(Lbj/a$d$c;)V
    .locals 4

    .line 1
    sget-object v0, Lbj/a$d$c;->y:Lbj/a$d$c;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p1, Lbj/a$d$c;->b:I

    .line 7
    .line 8
    and-int/lit8 v1, v0, 0x1

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    if-ne v1, v2, :cond_1

    .line 12
    .line 13
    iget v1, p1, Lbj/a$d$c;->c:I

    .line 14
    .line 15
    iget v3, p0, Lbj/a$d$c$b;->b:I

    .line 16
    .line 17
    or-int/2addr v2, v3

    .line 18
    iput v2, p0, Lbj/a$d$c$b;->b:I

    .line 19
    .line 20
    iput v1, p0, Lbj/a$d$c$b;->c:I

    .line 21
    .line 22
    :cond_1
    and-int/lit8 v1, v0, 0x2

    .line 23
    .line 24
    const/4 v2, 0x2

    .line 25
    if-ne v1, v2, :cond_2

    .line 26
    .line 27
    iget v1, p1, Lbj/a$d$c;->d:I

    .line 28
    .line 29
    iget v3, p0, Lbj/a$d$c$b;->b:I

    .line 30
    .line 31
    or-int/2addr v2, v3

    .line 32
    iput v2, p0, Lbj/a$d$c$b;->b:I

    .line 33
    .line 34
    iput v1, p0, Lbj/a$d$c$b;->d:I

    .line 35
    .line 36
    :cond_2
    and-int/lit8 v1, v0, 0x4

    .line 37
    .line 38
    const/4 v2, 0x4

    .line 39
    if-ne v1, v2, :cond_3

    .line 40
    .line 41
    iget v1, p0, Lbj/a$d$c$b;->b:I

    .line 42
    .line 43
    or-int/2addr v1, v2

    .line 44
    iput v1, p0, Lbj/a$d$c$b;->b:I

    .line 45
    .line 46
    iget-object v1, p1, Lbj/a$d$c;->e:Ljava/lang/Object;

    .line 47
    .line 48
    iput-object v1, p0, Lbj/a$d$c$b;->e:Ljava/lang/Object;

    .line 49
    .line 50
    :cond_3
    const/16 v1, 0x8

    .line 51
    .line 52
    and-int/2addr v0, v1

    .line 53
    if-ne v0, v1, :cond_4

    .line 54
    .line 55
    iget-object v0, p1, Lbj/a$d$c;->f:Lbj/a$d$c$c;

    .line 56
    .line 57
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    .line 59
    .line 60
    iget v2, p0, Lbj/a$d$c$b;->b:I

    .line 61
    .line 62
    or-int/2addr v1, v2

    .line 63
    iput v1, p0, Lbj/a$d$c$b;->b:I

    .line 64
    .line 65
    iput-object v0, p0, Lbj/a$d$c$b;->f:Lbj/a$d$c$c;

    .line 66
    .line 67
    :cond_4
    iget-object v0, p1, Lbj/a$d$c;->g:Ljava/util/List;

    .line 68
    .line 69
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-nez v0, :cond_7

    .line 74
    .line 75
    iget-object v0, p0, Lbj/a$d$c$b;->g:Ljava/util/List;

    .line 76
    .line 77
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-eqz v0, :cond_5

    .line 82
    .line 83
    iget-object v0, p1, Lbj/a$d$c;->g:Ljava/util/List;

    .line 84
    .line 85
    iput-object v0, p0, Lbj/a$d$c$b;->g:Ljava/util/List;

    .line 86
    .line 87
    iget v0, p0, Lbj/a$d$c$b;->b:I

    .line 88
    .line 89
    and-int/lit8 v0, v0, -0x11

    .line 90
    .line 91
    iput v0, p0, Lbj/a$d$c$b;->b:I

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_5
    iget v0, p0, Lbj/a$d$c$b;->b:I

    .line 95
    .line 96
    const/16 v1, 0x10

    .line 97
    .line 98
    and-int/2addr v0, v1

    .line 99
    if-eq v0, v1, :cond_6

    .line 100
    .line 101
    new-instance v0, Ljava/util/ArrayList;

    .line 102
    .line 103
    iget-object v2, p0, Lbj/a$d$c$b;->g:Ljava/util/List;

    .line 104
    .line 105
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 106
    .line 107
    .line 108
    iput-object v0, p0, Lbj/a$d$c$b;->g:Ljava/util/List;

    .line 109
    .line 110
    iget v0, p0, Lbj/a$d$c$b;->b:I

    .line 111
    .line 112
    or-int/2addr v0, v1

    .line 113
    iput v0, p0, Lbj/a$d$c$b;->b:I

    .line 114
    .line 115
    :cond_6
    iget-object v0, p0, Lbj/a$d$c$b;->g:Ljava/util/List;

    .line 116
    .line 117
    iget-object v1, p1, Lbj/a$d$c;->g:Ljava/util/List;

    .line 118
    .line 119
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 120
    .line 121
    .line 122
    :cond_7
    :goto_0
    iget-object v0, p1, Lbj/a$d$c;->j:Ljava/util/List;

    .line 123
    .line 124
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    if-nez v0, :cond_a

    .line 129
    .line 130
    iget-object v0, p0, Lbj/a$d$c$b;->h:Ljava/util/List;

    .line 131
    .line 132
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    if-eqz v0, :cond_8

    .line 137
    .line 138
    iget-object v0, p1, Lbj/a$d$c;->j:Ljava/util/List;

    .line 139
    .line 140
    iput-object v0, p0, Lbj/a$d$c$b;->h:Ljava/util/List;

    .line 141
    .line 142
    iget v0, p0, Lbj/a$d$c$b;->b:I

    .line 143
    .line 144
    and-int/lit8 v0, v0, -0x21

    .line 145
    .line 146
    iput v0, p0, Lbj/a$d$c$b;->b:I

    .line 147
    .line 148
    goto :goto_1

    .line 149
    :cond_8
    iget v0, p0, Lbj/a$d$c$b;->b:I

    .line 150
    .line 151
    const/16 v1, 0x20

    .line 152
    .line 153
    and-int/2addr v0, v1

    .line 154
    if-eq v0, v1, :cond_9

    .line 155
    .line 156
    new-instance v0, Ljava/util/ArrayList;

    .line 157
    .line 158
    iget-object v2, p0, Lbj/a$d$c$b;->h:Ljava/util/List;

    .line 159
    .line 160
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 161
    .line 162
    .line 163
    iput-object v0, p0, Lbj/a$d$c$b;->h:Ljava/util/List;

    .line 164
    .line 165
    iget v0, p0, Lbj/a$d$c$b;->b:I

    .line 166
    .line 167
    or-int/2addr v0, v1

    .line 168
    iput v0, p0, Lbj/a$d$c$b;->b:I

    .line 169
    .line 170
    :cond_9
    iget-object v0, p0, Lbj/a$d$c$b;->h:Ljava/util/List;

    .line 171
    .line 172
    iget-object v1, p1, Lbj/a$d$c;->j:Ljava/util/List;

    .line 173
    .line 174
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 175
    .line 176
    .line 177
    :cond_a
    :goto_1
    iget-object v0, p0, Lej/h$b;->a:Lej/c;

    .line 178
    .line 179
    iget-object p1, p1, Lbj/a$d$c;->a:Lej/c;

    .line 180
    .line 181
    invoke-virtual {v0, p1}, Lej/c;->e(Lej/c;)Lej/c;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    iput-object p1, p0, Lej/h$b;->a:Lej/c;

    .line 186
    .line 187
    return-void
.end method

.method public final h(Lej/d;Lej/f;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 p2, 0x0

    .line 2
    :try_start_0
    sget-object v0, Lbj/a$d$c;->H:Lbj/a$d$c$a;

    .line 3
    .line 4
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    new-instance v0, Lbj/a$d$c;

    .line 8
    .line 9
    invoke-direct {v0, p1}, Lbj/a$d$c;-><init>(Lej/d;)V
    :try_end_0
    .catch Lej/j; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lbj/a$d$c$b;->g(Lbj/a$d$c;)V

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
    iget-object v0, p1, Lej/j;->a:Lej/p;

    .line 20
    .line 21
    check-cast v0, Lbj/a$d$c;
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
    move-object p2, v0

    .line 26
    :goto_0
    if-eqz p2, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0, p2}, Lbj/a$d$c$b;->g(Lbj/a$d$c;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    throw p1
.end method
