.class public final Landroidx/paging/l;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/paging/l$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public a:I

.field public b:I

.field public final c:Lbi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lbi/l<",
            "Landroidx/paging/n0<",
            "TT;>;>;"
        }
    .end annotation
.end field

.field public final d:Landroidx/paging/B;

.field public e:Landroidx/paging/y;

.field public f:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lbi/l;

    .line 5
    .line 6
    invoke-direct {v0}, Lbi/l;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Landroidx/paging/l;->c:Lbi/l;

    .line 10
    .line 11
    new-instance v0, Landroidx/paging/B;

    .line 12
    .line 13
    invoke-direct {v0}, Landroidx/paging/B;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Landroidx/paging/l;->d:Landroidx/paging/B;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a(Landroidx/paging/C;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/C<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Landroidx/paging/l;->f:Z

    .line 8
    .line 9
    instance-of v1, p1, Landroidx/paging/C$b;

    .line 10
    .line 11
    const/4 v2, 0x2

    .line 12
    const/4 v3, 0x0

    .line 13
    iget-object v4, p0, Landroidx/paging/l;->c:Lbi/l;

    .line 14
    .line 15
    iget-object v5, p0, Landroidx/paging/l;->d:Landroidx/paging/B;

    .line 16
    .line 17
    if-eqz v1, :cond_3

    .line 18
    .line 19
    check-cast p1, Landroidx/paging/C$b;

    .line 20
    .line 21
    iget-object v1, p1, Landroidx/paging/C$b;->e:Landroidx/paging/y;

    .line 22
    .line 23
    invoke-virtual {v5, v1}, Landroidx/paging/B;->c(Landroidx/paging/y;)V

    .line 24
    .line 25
    .line 26
    iget-object v1, p1, Landroidx/paging/C$b;->f:Landroidx/paging/y;

    .line 27
    .line 28
    iput-object v1, p0, Landroidx/paging/l;->e:Landroidx/paging/y;

    .line 29
    .line 30
    sget-object v1, Landroidx/paging/l$a;->a:[I

    .line 31
    .line 32
    iget-object v5, p1, Landroidx/paging/C$b;->a:LT4/D;

    .line 33
    .line 34
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    aget v1, v1, v5

    .line 39
    .line 40
    iget v5, p1, Landroidx/paging/C$b;->c:I

    .line 41
    .line 42
    iget-object v6, p1, Landroidx/paging/C$b;->b:Ljava/util/List;

    .line 43
    .line 44
    if-eq v1, v0, :cond_2

    .line 45
    .line 46
    iget p1, p1, Landroidx/paging/C$b;->d:I

    .line 47
    .line 48
    if-eq v1, v2, :cond_1

    .line 49
    .line 50
    const/4 v0, 0x3

    .line 51
    if-eq v1, v0, :cond_0

    .line 52
    .line 53
    goto/16 :goto_3

    .line 54
    .line 55
    :cond_0
    invoke-virtual {v4}, Lbi/l;->clear()V

    .line 56
    .line 57
    .line 58
    iput p1, p0, Landroidx/paging/l;->b:I

    .line 59
    .line 60
    iput v5, p0, Landroidx/paging/l;->a:I

    .line 61
    .line 62
    check-cast v6, Ljava/util/Collection;

    .line 63
    .line 64
    invoke-virtual {v4, v6}, Lbi/l;->addAll(Ljava/util/Collection;)Z

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_1
    iput p1, p0, Landroidx/paging/l;->b:I

    .line 69
    .line 70
    check-cast v6, Ljava/util/Collection;

    .line 71
    .line 72
    invoke-virtual {v4, v6}, Lbi/l;->addAll(Ljava/util/Collection;)Z

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :cond_2
    iput v5, p0, Landroidx/paging/l;->a:I

    .line 77
    .line 78
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 79
    .line 80
    .line 81
    move-result p0

    .line 82
    sub-int/2addr p0, v0

    .line 83
    const/4 p1, -0x1

    .line 84
    invoke-static {p0, v3, p1}, LP0/o;->k(III)I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    new-instance v1, Lui/e;

    .line 89
    .line 90
    invoke-direct {v1, p0, v0, p1}, Lui/e;-><init>(III)V

    .line 91
    .line 92
    .line 93
    :goto_0
    iget-boolean p0, v1, Lui/e;->c:Z

    .line 94
    .line 95
    if-eqz p0, :cond_8

    .line 96
    .line 97
    invoke-virtual {v1}, Lbi/D;->a()I

    .line 98
    .line 99
    .line 100
    move-result p0

    .line 101
    invoke-interface {v6, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    invoke-virtual {v4, p0}, Lbi/l;->addFirst(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_3
    instance-of v1, p1, Landroidx/paging/C$a;

    .line 110
    .line 111
    if-eqz v1, :cond_6

    .line 112
    .line 113
    check-cast p1, Landroidx/paging/C$a;

    .line 114
    .line 115
    sget-object v1, Landroidx/paging/x$c;->c:Landroidx/paging/x$c;

    .line 116
    .line 117
    iget-object v6, p1, Landroidx/paging/C$a;->a:LT4/D;

    .line 118
    .line 119
    invoke-virtual {v5, v6, v1}, Landroidx/paging/B;->b(LT4/D;Landroidx/paging/x;)V

    .line 120
    .line 121
    .line 122
    sget-object v1, Landroidx/paging/l$a;->a:[I

    .line 123
    .line 124
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 125
    .line 126
    .line 127
    move-result v5

    .line 128
    aget v1, v1, v5

    .line 129
    .line 130
    iget v5, p1, Landroidx/paging/C$a;->d:I

    .line 131
    .line 132
    if-eq v1, v0, :cond_5

    .line 133
    .line 134
    if-ne v1, v2, :cond_4

    .line 135
    .line 136
    iput v5, p0, Landroidx/paging/l;->b:I

    .line 137
    .line 138
    invoke-virtual {p1}, Landroidx/paging/C$a;->b()I

    .line 139
    .line 140
    .line 141
    move-result p0

    .line 142
    :goto_1
    if-ge v3, p0, :cond_8

    .line 143
    .line 144
    invoke-virtual {v4}, Lbi/l;->removeLast()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    add-int/lit8 v3, v3, 0x1

    .line 148
    .line 149
    goto :goto_1

    .line 150
    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 151
    .line 152
    const-string p1, "Page drop type must be prepend or append"

    .line 153
    .line 154
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    throw p0

    .line 158
    :cond_5
    iput v5, p0, Landroidx/paging/l;->a:I

    .line 159
    .line 160
    invoke-virtual {p1}, Landroidx/paging/C$a;->b()I

    .line 161
    .line 162
    .line 163
    move-result p0

    .line 164
    :goto_2
    if-ge v3, p0, :cond_8

    .line 165
    .line 166
    invoke-virtual {v4}, Lbi/l;->removeFirst()Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    add-int/lit8 v3, v3, 0x1

    .line 170
    .line 171
    goto :goto_2

    .line 172
    :cond_6
    instance-of v0, p1, Landroidx/paging/C$c;

    .line 173
    .line 174
    if-eqz v0, :cond_7

    .line 175
    .line 176
    check-cast p1, Landroidx/paging/C$c;

    .line 177
    .line 178
    iget-object v0, p1, Landroidx/paging/C$c;->a:Landroidx/paging/y;

    .line 179
    .line 180
    invoke-virtual {v5, v0}, Landroidx/paging/B;->c(Landroidx/paging/y;)V

    .line 181
    .line 182
    .line 183
    iget-object p1, p1, Landroidx/paging/C$c;->b:Landroidx/paging/y;

    .line 184
    .line 185
    iput-object p1, p0, Landroidx/paging/l;->e:Landroidx/paging/y;

    .line 186
    .line 187
    return-void

    .line 188
    :cond_7
    instance-of v0, p1, Landroidx/paging/C$d;

    .line 189
    .line 190
    if-eqz v0, :cond_8

    .line 191
    .line 192
    check-cast p1, Landroidx/paging/C$d;

    .line 193
    .line 194
    invoke-virtual {v4}, Lbi/l;->clear()V

    .line 195
    .line 196
    .line 197
    iput v3, p0, Landroidx/paging/l;->b:I

    .line 198
    .line 199
    iput v3, p0, Landroidx/paging/l;->a:I

    .line 200
    .line 201
    new-instance p0, Landroidx/paging/n0;

    .line 202
    .line 203
    iget-object p1, p1, Landroidx/paging/C$d;->a:Ljava/util/List;

    .line 204
    .line 205
    invoke-direct {p0, v3, p1}, Landroidx/paging/n0;-><init>(ILjava/util/List;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v4, p0}, Lbi/l;->addLast(Ljava/lang/Object;)V

    .line 209
    .line 210
    .line 211
    :cond_8
    :goto_3
    return-void
.end method

.method public final b()Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/paging/C<",
            "TT;>;>;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Landroidx/paging/l;->f:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Landroidx/paging/l;->d:Landroidx/paging/B;

    .line 14
    .line 15
    invoke-virtual {v1}, Landroidx/paging/B;->d()Landroidx/paging/y;

    .line 16
    .line 17
    .line 18
    move-result-object v7

    .line 19
    iget-object v1, p0, Landroidx/paging/l;->c:Lbi/l;

    .line 20
    .line 21
    invoke-virtual {v1}, Lbi/l;->isEmpty()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-nez v2, :cond_1

    .line 26
    .line 27
    sget-object v2, Landroidx/paging/C$b;->g:Landroidx/paging/C$b;

    .line 28
    .line 29
    invoke-static {v1}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    iget v5, p0, Landroidx/paging/l;->a:I

    .line 34
    .line 35
    iget v6, p0, Landroidx/paging/l;->b:I

    .line 36
    .line 37
    iget-object v8, p0, Landroidx/paging/l;->e:Landroidx/paging/y;

    .line 38
    .line 39
    new-instance v2, Landroidx/paging/C$b;

    .line 40
    .line 41
    sget-object v3, LT4/D;->REFRESH:LT4/D;

    .line 42
    .line 43
    invoke-direct/range {v2 .. v8}, Landroidx/paging/C$b;-><init>(LT4/D;Ljava/util/List;IILandroidx/paging/y;Landroidx/paging/y;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    return-object v0

    .line 50
    :cond_1
    new-instance v1, Landroidx/paging/C$c;

    .line 51
    .line 52
    iget-object p0, p0, Landroidx/paging/l;->e:Landroidx/paging/y;

    .line 53
    .line 54
    invoke-direct {v1, v7, p0}, Landroidx/paging/C$c;-><init>(Landroidx/paging/y;Landroidx/paging/y;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    return-object v0
.end method
