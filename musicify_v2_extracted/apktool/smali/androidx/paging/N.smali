.class public final Landroidx/paging/N;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/paging/N$a;,
        Landroidx/paging/N$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Key:",
        "Ljava/lang/Object;",
        "Value:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:LT4/b0;

.field public final b:Ljava/util/ArrayList;

.field public final c:Ljava/util/ArrayList;

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:I

.field public final i:LPj/c;

.field public final j:LPj/c;

.field public final k:Ljava/util/LinkedHashMap;

.field public final l:Landroidx/paging/B;


# direct methods
.method public constructor <init>(LT4/b0;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/paging/N;->a:LT4/b0;

    .line 5
    .line 6
    new-instance p1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Landroidx/paging/N;->b:Ljava/util/ArrayList;

    .line 12
    .line 13
    iput-object p1, p0, Landroidx/paging/N;->c:Ljava/util/ArrayList;

    .line 14
    .line 15
    const/4 p1, -0x1

    .line 16
    const/4 v0, 0x0

    .line 17
    const/4 v1, 0x6

    .line 18
    invoke-static {p1, v1, v0}, LPj/k;->a(IILPj/a;)LPj/c;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    iput-object v2, p0, Landroidx/paging/N;->i:LPj/c;

    .line 23
    .line 24
    invoke-static {p1, v1, v0}, LPj/k;->a(IILPj/a;)LPj/c;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, Landroidx/paging/N;->j:LPj/c;

    .line 29
    .line 30
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 31
    .line 32
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, Landroidx/paging/N;->k:Ljava/util/LinkedHashMap;

    .line 36
    .line 37
    new-instance p1, Landroidx/paging/B;

    .line 38
    .line 39
    invoke-direct {p1}, Landroidx/paging/B;-><init>()V

    .line 40
    .line 41
    .line 42
    sget-object v0, LT4/D;->REFRESH:LT4/D;

    .line 43
    .line 44
    sget-object v1, Landroidx/paging/x$b;->b:Landroidx/paging/x$b;

    .line 45
    .line 46
    invoke-virtual {p1, v0, v1}, Landroidx/paging/B;->b(LT4/D;Landroidx/paging/x;)V

    .line 47
    .line 48
    .line 49
    iput-object p1, p0, Landroidx/paging/N;->l:Landroidx/paging/B;

    .line 50
    .line 51
    return-void
.end method


# virtual methods
.method public final a(Landroidx/paging/o0$a;)Landroidx/paging/d0;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/o0$a;",
            ")",
            "Landroidx/paging/d0<",
            "TKey;TValue;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/paging/N;->c:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-static {v0}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, p0, Landroidx/paging/N;->a:LT4/b0;

    .line 8
    .line 9
    if-eqz p1, :cond_3

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/paging/N;->d()I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    iget v4, p0, Landroidx/paging/N;->d:I

    .line 16
    .line 17
    neg-int v4, v4

    .line 18
    invoke-static {v0}, Lbi/o;->s(Ljava/util/List;)I

    .line 19
    .line 20
    .line 21
    move-result v5

    .line 22
    iget v6, p0, Landroidx/paging/N;->d:I

    .line 23
    .line 24
    sub-int/2addr v5, v6

    .line 25
    move v6, v4

    .line 26
    :goto_0
    iget v7, v2, LT4/b0;->a:I

    .line 27
    .line 28
    iget v8, p1, Landroidx/paging/o0$a;->e:I

    .line 29
    .line 30
    if-ge v6, v8, :cond_1

    .line 31
    .line 32
    if-le v6, v5, :cond_0

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_0
    iget v7, p0, Landroidx/paging/N;->d:I

    .line 36
    .line 37
    add-int/2addr v7, v6

    .line 38
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v7

    .line 42
    check-cast v7, Landroidx/paging/b0$b$b;

    .line 43
    .line 44
    iget-object v7, v7, Landroidx/paging/b0$b$b;->a:Ljava/util/List;

    .line 45
    .line 46
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 47
    .line 48
    .line 49
    move-result v7

    .line 50
    :goto_1
    add-int/2addr v3, v7

    .line 51
    add-int/lit8 v6, v6, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    iget p1, p1, Landroidx/paging/o0$a;->f:I

    .line 55
    .line 56
    add-int/2addr v3, p1

    .line 57
    if-ge v8, v4, :cond_2

    .line 58
    .line 59
    sub-int/2addr v3, v7

    .line 60
    :cond_2
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    goto :goto_2

    .line 65
    :cond_3
    const/4 p1, 0x0

    .line 66
    :goto_2
    invoke-virtual {p0}, Landroidx/paging/N;->d()I

    .line 67
    .line 68
    .line 69
    move-result p0

    .line 70
    new-instance v0, Landroidx/paging/d0;

    .line 71
    .line 72
    invoke-direct {v0, v1, p1, v2, p0}, Landroidx/paging/d0;-><init>(Ljava/util/List;Ljava/lang/Integer;LT4/b0;I)V

    .line 73
    .line 74
    .line 75
    return-object v0
.end method

.method public final b(Landroidx/paging/C$a;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/C$a<",
            "TValue;>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroidx/paging/C$a;->b()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Landroidx/paging/N;->c:Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-gt v0, v2, :cond_6

    .line 12
    .line 13
    iget-object v0, p0, Landroidx/paging/N;->k:Ljava/util/LinkedHashMap;

    .line 14
    .line 15
    iget-object v2, p1, Landroidx/paging/C$a;->a:LT4/D;

    .line 16
    .line 17
    invoke-interface {v0, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    sget-object v0, Landroidx/paging/x$c;->c:Landroidx/paging/x$c;

    .line 21
    .line 22
    iget-object v3, p0, Landroidx/paging/N;->l:Landroidx/paging/B;

    .line 23
    .line 24
    invoke-virtual {v3, v2, v0}, Landroidx/paging/B;->b(LT4/D;Landroidx/paging/x;)V

    .line 25
    .line 26
    .line 27
    sget-object v0, Landroidx/paging/N$b;->a:[I

    .line 28
    .line 29
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    aget v0, v0, v3

    .line 34
    .line 35
    iget-object v3, p0, Landroidx/paging/N;->b:Ljava/util/ArrayList;

    .line 36
    .line 37
    const/high16 v4, -0x80000000

    .line 38
    .line 39
    const/4 v5, 0x0

    .line 40
    const/4 v6, 0x2

    .line 41
    iget v7, p1, Landroidx/paging/C$a;->d:I

    .line 42
    .line 43
    if-eq v0, v6, :cond_3

    .line 44
    .line 45
    const/4 v6, 0x3

    .line 46
    if-ne v0, v6, :cond_2

    .line 47
    .line 48
    invoke-virtual {p1}, Landroidx/paging/C$a;->b()I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    move v0, v5

    .line 53
    :goto_0
    if-ge v0, p1, :cond_0

    .line 54
    .line 55
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    add-int/lit8 v2, v2, -0x1

    .line 60
    .line 61
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    add-int/lit8 v0, v0, 0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_0
    if-ne v7, v4, :cond_1

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_1
    move v5, v7

    .line 71
    :goto_1
    iput v5, p0, Landroidx/paging/N;->f:I

    .line 72
    .line 73
    iget p1, p0, Landroidx/paging/N;->h:I

    .line 74
    .line 75
    add-int/lit8 p1, p1, 0x1

    .line 76
    .line 77
    iput p1, p0, Landroidx/paging/N;->h:I

    .line 78
    .line 79
    iget-object p0, p0, Landroidx/paging/N;->j:LPj/c;

    .line 80
    .line 81
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-interface {p0, p1}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 90
    .line 91
    new-instance p1, Ljava/lang/StringBuilder;

    .line 92
    .line 93
    const-string v0, "cannot drop "

    .line 94
    .line 95
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    throw p0

    .line 109
    :cond_3
    invoke-virtual {p1}, Landroidx/paging/C$a;->b()I

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    move v1, v5

    .line 114
    :goto_2
    if-ge v1, v0, :cond_4

    .line 115
    .line 116
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    add-int/lit8 v1, v1, 0x1

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_4
    iget v0, p0, Landroidx/paging/N;->d:I

    .line 123
    .line 124
    invoke-virtual {p1}, Landroidx/paging/C$a;->b()I

    .line 125
    .line 126
    .line 127
    move-result p1

    .line 128
    sub-int/2addr v0, p1

    .line 129
    iput v0, p0, Landroidx/paging/N;->d:I

    .line 130
    .line 131
    if-ne v7, v4, :cond_5

    .line 132
    .line 133
    goto :goto_3

    .line 134
    :cond_5
    move v5, v7

    .line 135
    :goto_3
    iput v5, p0, Landroidx/paging/N;->e:I

    .line 136
    .line 137
    iget p1, p0, Landroidx/paging/N;->g:I

    .line 138
    .line 139
    add-int/lit8 p1, p1, 0x1

    .line 140
    .line 141
    iput p1, p0, Landroidx/paging/N;->g:I

    .line 142
    .line 143
    iget-object p0, p0, Landroidx/paging/N;->i:LPj/c;

    .line 144
    .line 145
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    invoke-interface {p0, p1}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    return-void

    .line 153
    :cond_6
    new-instance p0, Ljava/lang/StringBuilder;

    .line 154
    .line 155
    const-string v0, "invalid drop count. have "

    .line 156
    .line 157
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    const-string v0, " but wanted to drop "

    .line 168
    .line 169
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    invoke-virtual {p1}, Landroidx/paging/C$a;->b()I

    .line 173
    .line 174
    .line 175
    move-result p1

    .line 176
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object p0

    .line 183
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 184
    .line 185
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object p0

    .line 189
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    throw p1
.end method

.method public final c(LT4/D;Landroidx/paging/o0;)Landroidx/paging/C$a;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT4/D;",
            "Landroidx/paging/o0;",
            ")",
            "Landroidx/paging/C$a<",
            "TValue;>;"
        }
    .end annotation

    .line 1
    const-string v0, "loadType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "hint"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Landroidx/paging/N;->a:LT4/b0;

    .line 12
    .line 13
    iget v1, v0, LT4/b0;->e:I

    .line 14
    .line 15
    const v2, 0x7fffffff

    .line 16
    .line 17
    .line 18
    if-ne v1, v2, :cond_0

    .line 19
    .line 20
    goto/16 :goto_6

    .line 21
    .line 22
    :cond_0
    iget-object v2, p0, Landroidx/paging/N;->c:Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    const/4 v4, 0x2

    .line 29
    if-gt v3, v4, :cond_1

    .line 30
    .line 31
    goto/16 :goto_6

    .line 32
    .line 33
    :cond_1
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    const/4 v5, 0x0

    .line 38
    move v6, v5

    .line 39
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 40
    .line 41
    .line 42
    move-result v7

    .line 43
    if-eqz v7, :cond_2

    .line 44
    .line 45
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v7

    .line 49
    check-cast v7, Landroidx/paging/b0$b$b;

    .line 50
    .line 51
    iget-object v7, v7, Landroidx/paging/b0$b$b;->a:Ljava/util/List;

    .line 52
    .line 53
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 54
    .line 55
    .line 56
    move-result v7

    .line 57
    add-int/2addr v6, v7

    .line 58
    goto :goto_0

    .line 59
    :cond_2
    if-gt v6, v1, :cond_3

    .line 60
    .line 61
    goto/16 :goto_6

    .line 62
    .line 63
    :cond_3
    sget-object v3, LT4/D;->REFRESH:LT4/D;

    .line 64
    .line 65
    if-eq p1, v3, :cond_e

    .line 66
    .line 67
    move v3, v5

    .line 68
    move v6, v3

    .line 69
    :goto_1
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 70
    .line 71
    .line 72
    move-result v7

    .line 73
    if-ge v3, v7, :cond_7

    .line 74
    .line 75
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 76
    .line 77
    .line 78
    move-result-object v7

    .line 79
    move v8, v5

    .line 80
    :goto_2
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 81
    .line 82
    .line 83
    move-result v9

    .line 84
    if-eqz v9, :cond_4

    .line 85
    .line 86
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v9

    .line 90
    check-cast v9, Landroidx/paging/b0$b$b;

    .line 91
    .line 92
    iget-object v9, v9, Landroidx/paging/b0$b$b;->a:Ljava/util/List;

    .line 93
    .line 94
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 95
    .line 96
    .line 97
    move-result v9

    .line 98
    add-int/2addr v8, v9

    .line 99
    goto :goto_2

    .line 100
    :cond_4
    sub-int/2addr v8, v6

    .line 101
    if-le v8, v1, :cond_7

    .line 102
    .line 103
    sget-object v7, Landroidx/paging/N$b;->a:[I

    .line 104
    .line 105
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 106
    .line 107
    .line 108
    move-result v8

    .line 109
    aget v8, v7, v8

    .line 110
    .line 111
    if-ne v8, v4, :cond_5

    .line 112
    .line 113
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v8

    .line 117
    check-cast v8, Landroidx/paging/b0$b$b;

    .line 118
    .line 119
    iget-object v8, v8, Landroidx/paging/b0$b$b;->a:Ljava/util/List;

    .line 120
    .line 121
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 122
    .line 123
    .line 124
    move-result v8

    .line 125
    goto :goto_3

    .line 126
    :cond_5
    invoke-static {v2}, Lbi/o;->s(Ljava/util/List;)I

    .line 127
    .line 128
    .line 129
    move-result v8

    .line 130
    sub-int/2addr v8, v3

    .line 131
    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v8

    .line 135
    check-cast v8, Landroidx/paging/b0$b$b;

    .line 136
    .line 137
    iget-object v8, v8, Landroidx/paging/b0$b$b;->a:Ljava/util/List;

    .line 138
    .line 139
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 140
    .line 141
    .line 142
    move-result v8

    .line 143
    :goto_3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 144
    .line 145
    .line 146
    move-result v9

    .line 147
    aget v7, v7, v9

    .line 148
    .line 149
    if-ne v7, v4, :cond_6

    .line 150
    .line 151
    iget v7, p2, Landroidx/paging/o0;->a:I

    .line 152
    .line 153
    :goto_4
    sub-int/2addr v7, v6

    .line 154
    sub-int/2addr v7, v8

    .line 155
    goto :goto_5

    .line 156
    :cond_6
    iget v7, p2, Landroidx/paging/o0;->b:I

    .line 157
    .line 158
    goto :goto_4

    .line 159
    :goto_5
    iget v9, v0, LT4/b0;->b:I

    .line 160
    .line 161
    if-lt v7, v9, :cond_7

    .line 162
    .line 163
    add-int/2addr v6, v8

    .line 164
    add-int/lit8 v3, v3, 0x1

    .line 165
    .line 166
    goto :goto_1

    .line 167
    :cond_7
    if-nez v3, :cond_8

    .line 168
    .line 169
    :goto_6
    const/4 p0, 0x0

    .line 170
    return-object p0

    .line 171
    :cond_8
    new-instance p2, Landroidx/paging/C$a;

    .line 172
    .line 173
    sget-object v1, Landroidx/paging/N$b;->a:[I

    .line 174
    .line 175
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 176
    .line 177
    .line 178
    move-result v7

    .line 179
    aget v7, v1, v7

    .line 180
    .line 181
    if-ne v7, v4, :cond_9

    .line 182
    .line 183
    iget v7, p0, Landroidx/paging/N;->d:I

    .line 184
    .line 185
    neg-int v7, v7

    .line 186
    goto :goto_7

    .line 187
    :cond_9
    invoke-static {v2}, Lbi/o;->s(Ljava/util/List;)I

    .line 188
    .line 189
    .line 190
    move-result v7

    .line 191
    iget v8, p0, Landroidx/paging/N;->d:I

    .line 192
    .line 193
    sub-int/2addr v7, v8

    .line 194
    add-int/lit8 v8, v3, -0x1

    .line 195
    .line 196
    sub-int/2addr v7, v8

    .line 197
    :goto_7
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 198
    .line 199
    .line 200
    move-result v8

    .line 201
    aget v1, v1, v8

    .line 202
    .line 203
    if-ne v1, v4, :cond_a

    .line 204
    .line 205
    add-int/lit8 v3, v3, -0x1

    .line 206
    .line 207
    iget v1, p0, Landroidx/paging/N;->d:I

    .line 208
    .line 209
    sub-int/2addr v3, v1

    .line 210
    goto :goto_8

    .line 211
    :cond_a
    invoke-static {v2}, Lbi/o;->s(Ljava/util/List;)I

    .line 212
    .line 213
    .line 214
    move-result v1

    .line 215
    iget v2, p0, Landroidx/paging/N;->d:I

    .line 216
    .line 217
    sub-int v3, v1, v2

    .line 218
    .line 219
    :goto_8
    iget-boolean v1, v0, LT4/b0;->c:Z

    .line 220
    .line 221
    if-nez v1, :cond_b

    .line 222
    .line 223
    goto :goto_9

    .line 224
    :cond_b
    sget-object v1, LT4/D;->PREPEND:LT4/D;

    .line 225
    .line 226
    if-ne p1, v1, :cond_c

    .line 227
    .line 228
    invoke-virtual {p0}, Landroidx/paging/N;->d()I

    .line 229
    .line 230
    .line 231
    move-result p0

    .line 232
    add-int v5, p0, v6

    .line 233
    .line 234
    goto :goto_9

    .line 235
    :cond_c
    iget-boolean v0, v0, LT4/b0;->c:Z

    .line 236
    .line 237
    if-eqz v0, :cond_d

    .line 238
    .line 239
    iget v5, p0, Landroidx/paging/N;->f:I

    .line 240
    .line 241
    :cond_d
    add-int/2addr v5, v6

    .line 242
    :goto_9
    invoke-direct {p2, p1, v7, v3, v5}, Landroidx/paging/C$a;-><init>(LT4/D;III)V

    .line 243
    .line 244
    .line 245
    return-object p2

    .line 246
    :cond_e
    new-instance p0, Ljava/lang/StringBuilder;

    .line 247
    .line 248
    const-string p2, "Drop LoadType must be PREPEND or APPEND, but got "

    .line 249
    .line 250
    invoke-direct {p0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 254
    .line 255
    .line 256
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object p0

    .line 260
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 261
    .line 262
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object p0

    .line 266
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    throw p1
.end method

.method public final d()I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/paging/N;->a:LT4/b0;

    .line 2
    .line 3
    iget-boolean v0, v0, LT4/b0;->c:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget p0, p0, Landroidx/paging/N;->e:I

    .line 8
    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public final e(ILT4/D;Landroidx/paging/b0$b$b;)Z
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "LT4/D;",
            "Landroidx/paging/b0$b$b<",
            "TKey;TValue;>;)Z"
        }
    .end annotation

    .line 1
    const-string v0, "loadType"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "page"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Landroidx/paging/N$b;->a:[I

    .line 12
    .line 13
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    aget p2, v0, p2

    .line 18
    .line 19
    iget-object v0, p0, Landroidx/paging/N;->b:Ljava/util/ArrayList;

    .line 20
    .line 21
    iget-object v1, p0, Landroidx/paging/N;->c:Ljava/util/ArrayList;

    .line 22
    .line 23
    const/high16 v2, -0x80000000

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    const/4 v4, 0x1

    .line 27
    iget v5, p3, Landroidx/paging/b0$b$b;->d:I

    .line 28
    .line 29
    iget v6, p3, Landroidx/paging/b0$b$b;->e:I

    .line 30
    .line 31
    if-eq p2, v4, :cond_d

    .line 32
    .line 33
    iget-object v7, p0, Landroidx/paging/N;->k:Ljava/util/LinkedHashMap;

    .line 34
    .line 35
    const/4 v8, 0x2

    .line 36
    iget-object v9, p3, Landroidx/paging/b0$b$b;->a:Ljava/util/List;

    .line 37
    .line 38
    if-eq p2, v8, :cond_7

    .line 39
    .line 40
    const/4 v5, 0x3

    .line 41
    if-eq p2, v5, :cond_0

    .line 42
    .line 43
    return v4

    .line 44
    :cond_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    if-nez p2, :cond_6

    .line 49
    .line 50
    iget p2, p0, Landroidx/paging/N;->h:I

    .line 51
    .line 52
    if-eq p1, p2, :cond_1

    .line 53
    .line 54
    goto :goto_3

    .line 55
    :cond_1
    invoke-virtual {v0, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    if-ne v6, v2, :cond_4

    .line 59
    .line 60
    iget-object p1, p0, Landroidx/paging/N;->a:LT4/b0;

    .line 61
    .line 62
    iget-boolean p1, p1, LT4/b0;->c:Z

    .line 63
    .line 64
    if-eqz p1, :cond_2

    .line 65
    .line 66
    iget p1, p0, Landroidx/paging/N;->f:I

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    move p1, v3

    .line 70
    :goto_0
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 71
    .line 72
    .line 73
    move-result p2

    .line 74
    sub-int/2addr p1, p2

    .line 75
    if-gez p1, :cond_3

    .line 76
    .line 77
    move v6, v3

    .line 78
    goto :goto_1

    .line 79
    :cond_3
    move v6, p1

    .line 80
    :cond_4
    :goto_1
    if-ne v6, v2, :cond_5

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_5
    move v3, v6

    .line 84
    :goto_2
    iput v3, p0, Landroidx/paging/N;->f:I

    .line 85
    .line 86
    sget-object p0, LT4/D;->APPEND:LT4/D;

    .line 87
    .line 88
    invoke-interface {v7, p0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    return v4

    .line 92
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 93
    .line 94
    const-string p1, "should\'ve received an init before append"

    .line 95
    .line 96
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    throw p0

    .line 100
    :cond_7
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 101
    .line 102
    .line 103
    move-result p2

    .line 104
    if-nez p2, :cond_c

    .line 105
    .line 106
    iget p2, p0, Landroidx/paging/N;->g:I

    .line 107
    .line 108
    if-eq p1, p2, :cond_8

    .line 109
    .line 110
    :goto_3
    return v3

    .line 111
    :cond_8
    invoke-virtual {v0, v3, p3}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    iget p1, p0, Landroidx/paging/N;->d:I

    .line 115
    .line 116
    add-int/2addr p1, v4

    .line 117
    iput p1, p0, Landroidx/paging/N;->d:I

    .line 118
    .line 119
    if-ne v5, v2, :cond_a

    .line 120
    .line 121
    invoke-virtual {p0}, Landroidx/paging/N;->d()I

    .line 122
    .line 123
    .line 124
    move-result p1

    .line 125
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 126
    .line 127
    .line 128
    move-result p2

    .line 129
    sub-int/2addr p1, p2

    .line 130
    if-gez p1, :cond_9

    .line 131
    .line 132
    move v5, v3

    .line 133
    goto :goto_4

    .line 134
    :cond_9
    move v5, p1

    .line 135
    :cond_a
    :goto_4
    if-ne v5, v2, :cond_b

    .line 136
    .line 137
    goto :goto_5

    .line 138
    :cond_b
    move v3, v5

    .line 139
    :goto_5
    iput v3, p0, Landroidx/paging/N;->e:I

    .line 140
    .line 141
    sget-object p0, LT4/D;->PREPEND:LT4/D;

    .line 142
    .line 143
    invoke-interface {v7, p0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    return v4

    .line 147
    :cond_c
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 148
    .line 149
    const-string p1, "should\'ve received an init before prepend"

    .line 150
    .line 151
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    throw p0

    .line 155
    :cond_d
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 156
    .line 157
    .line 158
    move-result p2

    .line 159
    if-eqz p2, :cond_11

    .line 160
    .line 161
    if-nez p1, :cond_10

    .line 162
    .line 163
    invoke-virtual {v0, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    iput v3, p0, Landroidx/paging/N;->d:I

    .line 167
    .line 168
    if-ne v6, v2, :cond_e

    .line 169
    .line 170
    move v6, v3

    .line 171
    :cond_e
    iput v6, p0, Landroidx/paging/N;->f:I

    .line 172
    .line 173
    if-ne v5, v2, :cond_f

    .line 174
    .line 175
    goto :goto_6

    .line 176
    :cond_f
    move v3, v5

    .line 177
    :goto_6
    iput v3, p0, Landroidx/paging/N;->e:I

    .line 178
    .line 179
    return v4

    .line 180
    :cond_10
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 181
    .line 182
    const-string p1, "init loadId must be the initial value, 0"

    .line 183
    .line 184
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    throw p0

    .line 188
    :cond_11
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 189
    .line 190
    const-string p1, "cannot receive multiple init calls"

    .line 191
    .line 192
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    throw p0
.end method

.method public final f(LT4/D;Landroidx/paging/b0$b$b;)Landroidx/paging/C$b;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const-string v2, "<this>"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v2, "loadType"

    .line 11
    .line 12
    move-object/from16 v3, p1

    .line 13
    .line 14
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sget-object v2, Landroidx/paging/N$b;->a:[I

    .line 18
    .line 19
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    aget v4, v2, v4

    .line 24
    .line 25
    const/4 v5, 0x0

    .line 26
    const/4 v6, 0x3

    .line 27
    const/4 v7, 0x2

    .line 28
    const/4 v8, 0x1

    .line 29
    if-eq v4, v8, :cond_2

    .line 30
    .line 31
    if-eq v4, v7, :cond_1

    .line 32
    .line 33
    if-ne v4, v6, :cond_0

    .line 34
    .line 35
    iget-object v4, v0, Landroidx/paging/N;->c:Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    iget v9, v0, Landroidx/paging/N;->d:I

    .line 42
    .line 43
    sub-int/2addr v4, v9

    .line 44
    sub-int/2addr v4, v8

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    new-instance v0, Lai/n;

    .line 47
    .line 48
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 49
    .line 50
    .line 51
    throw v0

    .line 52
    :cond_1
    iget v4, v0, Landroidx/paging/N;->d:I

    .line 53
    .line 54
    rsub-int/lit8 v4, v4, 0x0

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    move v4, v5

    .line 58
    :goto_0
    new-instance v9, Landroidx/paging/n0;

    .line 59
    .line 60
    iget-object v1, v1, Landroidx/paging/b0$b$b;->a:Ljava/util/List;

    .line 61
    .line 62
    invoke-direct {v9, v4, v1}, Landroidx/paging/n0;-><init>(ILjava/util/List;)V

    .line 63
    .line 64
    .line 65
    invoke-static {v9}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v12

    .line 69
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    aget v1, v2, v1

    .line 74
    .line 75
    iget-object v2, v0, Landroidx/paging/N;->l:Landroidx/paging/B;

    .line 76
    .line 77
    iget-object v3, v0, Landroidx/paging/N;->a:LT4/b0;

    .line 78
    .line 79
    if-eq v1, v8, :cond_6

    .line 80
    .line 81
    const/16 v16, 0x0

    .line 82
    .line 83
    if-eq v1, v7, :cond_5

    .line 84
    .line 85
    if-ne v1, v6, :cond_4

    .line 86
    .line 87
    sget-object v1, Landroidx/paging/C$b;->g:Landroidx/paging/C$b;

    .line 88
    .line 89
    iget-boolean v1, v3, LT4/b0;->c:Z

    .line 90
    .line 91
    if-eqz v1, :cond_3

    .line 92
    .line 93
    iget v5, v0, Landroidx/paging/N;->f:I

    .line 94
    .line 95
    :cond_3
    move v14, v5

    .line 96
    invoke-virtual {v2}, Landroidx/paging/B;->d()Landroidx/paging/y;

    .line 97
    .line 98
    .line 99
    move-result-object v15

    .line 100
    new-instance v10, Landroidx/paging/C$b;

    .line 101
    .line 102
    sget-object v11, LT4/D;->APPEND:LT4/D;

    .line 103
    .line 104
    const/4 v13, -0x1

    .line 105
    invoke-direct/range {v10 .. v16}, Landroidx/paging/C$b;-><init>(LT4/D;Ljava/util/List;IILandroidx/paging/y;Landroidx/paging/y;)V

    .line 106
    .line 107
    .line 108
    return-object v10

    .line 109
    :cond_4
    new-instance v0, Lai/n;

    .line 110
    .line 111
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 112
    .line 113
    .line 114
    throw v0

    .line 115
    :cond_5
    sget-object v1, Landroidx/paging/C$b;->g:Landroidx/paging/C$b;

    .line 116
    .line 117
    invoke-virtual {v0}, Landroidx/paging/N;->d()I

    .line 118
    .line 119
    .line 120
    move-result v13

    .line 121
    invoke-virtual {v2}, Landroidx/paging/B;->d()Landroidx/paging/y;

    .line 122
    .line 123
    .line 124
    move-result-object v15

    .line 125
    new-instance v10, Landroidx/paging/C$b;

    .line 126
    .line 127
    sget-object v11, LT4/D;->PREPEND:LT4/D;

    .line 128
    .line 129
    const/4 v14, -0x1

    .line 130
    invoke-direct/range {v10 .. v16}, Landroidx/paging/C$b;-><init>(LT4/D;Ljava/util/List;IILandroidx/paging/y;Landroidx/paging/y;)V

    .line 131
    .line 132
    .line 133
    return-object v10

    .line 134
    :cond_6
    sget-object v1, Landroidx/paging/C$b;->g:Landroidx/paging/C$b;

    .line 135
    .line 136
    invoke-virtual {v0}, Landroidx/paging/N;->d()I

    .line 137
    .line 138
    .line 139
    move-result v13

    .line 140
    iget-boolean v1, v3, LT4/b0;->c:Z

    .line 141
    .line 142
    if-eqz v1, :cond_7

    .line 143
    .line 144
    iget v5, v0, Landroidx/paging/N;->f:I

    .line 145
    .line 146
    :cond_7
    move v14, v5

    .line 147
    invoke-virtual {v2}, Landroidx/paging/B;->d()Landroidx/paging/y;

    .line 148
    .line 149
    .line 150
    move-result-object v15

    .line 151
    new-instance v10, Landroidx/paging/C$b;

    .line 152
    .line 153
    sget-object v11, LT4/D;->REFRESH:LT4/D;

    .line 154
    .line 155
    const/16 v16, 0x0

    .line 156
    .line 157
    invoke-direct/range {v10 .. v16}, Landroidx/paging/C$b;-><init>(LT4/D;Ljava/util/List;IILandroidx/paging/y;Landroidx/paging/y;)V

    .line 158
    .line 159
    .line 160
    return-object v10
.end method
