.class public LO4/G;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO4/G$a;,
        LO4/G$b;
    }
.end annotation


# static fields
.field public static final synthetic f:I


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:LR4/o;

.field public c:LO4/H;

.field public d:Ljava/lang/CharSequence;

.field public final e:LF/c0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/c0<",
            "LO4/q;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public constructor <init>(LO4/S;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO4/S<",
            "+",
            "LO4/G;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "navigator"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LO4/T;->b:Ljava/util/LinkedHashMap;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-static {p1}, LO4/T$a;->a(Ljava/lang/Class;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LO4/G;->a:Ljava/lang/String;

    .line 20
    .line 21
    new-instance p1, LR4/o;

    .line 22
    .line 23
    invoke-direct {p1, p0}, LR4/o;-><init>(LO4/G;)V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, LO4/G;->b:LR4/o;

    .line 27
    .line 28
    new-instance p1, LF/c0;

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    invoke-direct {p1, v0}, LF/c0;-><init>(I)V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, LO4/G;->e:LF/c0;

    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public final d(Landroid/os/Bundle;)Landroid/os/Bundle;
    .locals 5

    .line 1
    iget-object p0, p0, LO4/G;->b:LR4/o;

    .line 2
    .line 3
    iget-object p0, p0, LR4/o;->d:Ljava/util/LinkedHashMap;

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    invoke-interface {p0}, Ljava/util/Map;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    return-object p0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    new-array v1, v0, [Lkotlin/Pair;

    .line 17
    .line 18
    invoke-static {v1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, [Lkotlin/Pair;

    .line 23
    .line 24
    invoke-static {v0}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {p0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    const-string v3, "name"

    .line 41
    .line 42
    if-eqz v2, :cond_2

    .line 43
    .line 44
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    check-cast v2, Ljava/util/Map$Entry;

    .line 49
    .line 50
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    check-cast v4, Ljava/lang/String;

    .line 55
    .line 56
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    check-cast v2, LO4/r;

    .line 61
    .line 62
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    iget-boolean v3, v2, LO4/r;->c:Z

    .line 69
    .line 70
    if-eqz v3, :cond_1

    .line 71
    .line 72
    iget-object v3, v2, LO4/r;->d:Ljava/lang/Object;

    .line 73
    .line 74
    if-eqz v3, :cond_1

    .line 75
    .line 76
    iget-object v2, v2, LO4/r;->a:LO4/N;

    .line 77
    .line 78
    invoke-virtual {v2, v0, v4, v3}, LO4/N;->e(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_2
    if-eqz p1, :cond_5

    .line 83
    .line 84
    invoke-virtual {v0, p1}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    if-eqz p1, :cond_5

    .line 100
    .line 101
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    check-cast p1, Ljava/util/Map$Entry;

    .line 106
    .line 107
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    check-cast v1, Ljava/lang/String;

    .line 112
    .line 113
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    check-cast p1, LO4/r;

    .line 118
    .line 119
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 120
    .line 121
    .line 122
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    iget-object v2, p1, LO4/r;->a:LO4/N;

    .line 126
    .line 127
    iget-boolean p1, p1, LO4/r;->b:Z

    .line 128
    .line 129
    if-nez p1, :cond_3

    .line 130
    .line 131
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 132
    .line 133
    .line 134
    move-result p1

    .line 135
    if-eqz p1, :cond_3

    .line 136
    .line 137
    invoke-static {v1, v0}, Lk5/b;->d(Ljava/lang/String;Landroid/os/Bundle;)Z

    .line 138
    .line 139
    .line 140
    move-result p1

    .line 141
    if-nez p1, :cond_4

    .line 142
    .line 143
    :cond_3
    :try_start_0
    invoke-virtual {v2, v1, v0}, LO4/N;->a(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 144
    .line 145
    .line 146
    goto :goto_1

    .line 147
    :catch_0
    :cond_4
    const-string p0, "Wrong argument type for \'"

    .line 148
    .line 149
    const-string p1, "\' in argument savedState. "

    .line 150
    .line 151
    invoke-static {p0, v1, p1}, LH/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    invoke-virtual {v2}, LO4/N;->b()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    const-string p1, " expected."

    .line 163
    .line 164
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 172
    .line 173
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    throw p1

    .line 181
    :cond_5
    return-object v0
.end method

.method public final e(LO4/G;)[I
    .locals 5

    .line 1
    new-instance v0, Lbi/l;

    .line 2
    .line 3
    invoke-direct {v0}, Lbi/l;-><init>()V

    .line 4
    .line 5
    .line 6
    :goto_0
    iget-object v1, p0, LO4/G;->c:LO4/H;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget-object v2, p1, LO4/G;->c:LO4/H;

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    const/4 v2, 0x0

    .line 14
    :goto_1
    iget-object v3, p0, LO4/G;->b:LR4/o;

    .line 15
    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    iget-object v2, p1, LO4/G;->c:LO4/H;

    .line 19
    .line 20
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iget v4, v3, LR4/o;->e:I

    .line 24
    .line 25
    invoke-virtual {v2, v4}, LO4/H;->y(I)LO4/G;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    if-ne v2, p0, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0, p0}, Lbi/l;->addFirst(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    goto :goto_2

    .line 35
    :cond_1
    if-eqz v1, :cond_2

    .line 36
    .line 37
    iget-object v2, v1, LO4/H;->g:LR4/q;

    .line 38
    .line 39
    iget v2, v2, LR4/q;->c:I

    .line 40
    .line 41
    iget v3, v3, LR4/o;->e:I

    .line 42
    .line 43
    if-eq v2, v3, :cond_3

    .line 44
    .line 45
    :cond_2
    invoke-virtual {v0, p0}, Lbi/l;->addFirst(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    :cond_3
    invoke-static {v1, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    if-eqz p0, :cond_4

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_4
    if-nez v1, :cond_6

    .line 56
    .line 57
    :goto_2
    invoke-static {v0}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    check-cast p0, Ljava/lang/Iterable;

    .line 62
    .line 63
    new-instance p1, Ljava/util/ArrayList;

    .line 64
    .line 65
    const/16 v0, 0xa

    .line 66
    .line 67
    invoke-static {p0, v0}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 72
    .line 73
    .line 74
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    :goto_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-eqz v0, :cond_5

    .line 83
    .line 84
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    check-cast v0, LO4/G;

    .line 89
    .line 90
    iget-object v0, v0, LO4/G;->b:LR4/o;

    .line 91
    .line 92
    iget v0, v0, LR4/o;->e:I

    .line 93
    .line 94
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-interface {p1, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    goto :goto_3

    .line 102
    :cond_5
    invoke-static {p1}, Lbi/v;->L0(Ljava/util/Collection;)[I

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    return-object p0

    .line 107
    :cond_6
    move-object p0, v1

    .line 108
    goto :goto_0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 10

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    goto/16 :goto_4

    .line 5
    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    if-eqz p1, :cond_7

    .line 8
    .line 9
    instance-of v2, p1, LO4/G;

    .line 10
    .line 11
    if-nez v2, :cond_1

    .line 12
    .line 13
    goto/16 :goto_5

    .line 14
    .line 15
    :cond_1
    iget-object v2, p0, LO4/G;->b:LR4/o;

    .line 16
    .line 17
    iget-object v3, v2, LR4/o;->c:Ljava/util/ArrayList;

    .line 18
    .line 19
    check-cast p1, LO4/G;

    .line 20
    .line 21
    iget-object v4, p1, LO4/G;->b:LR4/o;

    .line 22
    .line 23
    iget-object v5, v4, LR4/o;->c:Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    iget-object v5, p0, LO4/G;->e:LF/c0;

    .line 30
    .line 31
    invoke-virtual {v5}, LF/c0;->h()I

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    iget-object v7, p1, LO4/G;->e:LF/c0;

    .line 36
    .line 37
    invoke-virtual {v7}, LF/c0;->h()I

    .line 38
    .line 39
    .line 40
    move-result v8

    .line 41
    if-ne v6, v8, :cond_4

    .line 42
    .line 43
    new-instance v6, LF/e0;

    .line 44
    .line 45
    invoke-direct {v6, v5}, LF/e0;-><init>(LF/c0;)V

    .line 46
    .line 47
    .line 48
    invoke-static {v6}, LFj/p;->t(Ljava/util/Iterator;)LFj/i;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    check-cast v6, LFj/a;

    .line 53
    .line 54
    invoke-virtual {v6}, LFj/a;->iterator()Ljava/util/Iterator;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    :cond_2
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 59
    .line 60
    .line 61
    move-result v8

    .line 62
    if-eqz v8, :cond_3

    .line 63
    .line 64
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v8

    .line 68
    check-cast v8, Ljava/lang/Number;

    .line 69
    .line 70
    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    .line 71
    .line 72
    .line 73
    move-result v8

    .line 74
    invoke-virtual {v5, v8}, LF/c0;->e(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v9

    .line 78
    invoke-virtual {v7, v8}, LF/c0;->e(I)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v8

    .line 82
    invoke-static {v9, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v8

    .line 86
    if-nez v8, :cond_2

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_3
    move v5, v0

    .line 90
    goto :goto_1

    .line 91
    :cond_4
    :goto_0
    move v5, v1

    .line 92
    :goto_1
    invoke-virtual {p0}, LO4/G;->g()Ljava/util/Map;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    invoke-interface {v6}, Ljava/util/Map;->size()I

    .line 97
    .line 98
    .line 99
    move-result v6

    .line 100
    invoke-virtual {p1}, LO4/G;->g()Ljava/util/Map;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    invoke-interface {v7}, Ljava/util/Map;->size()I

    .line 105
    .line 106
    .line 107
    move-result v7

    .line 108
    if-ne v6, v7, :cond_6

    .line 109
    .line 110
    invoke-virtual {p0}, LO4/G;->g()Ljava/util/Map;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    check-cast p0, Ljava/lang/Iterable;

    .line 119
    .line 120
    invoke-static {p0}, Lbi/v;->Q(Ljava/lang/Iterable;)Lbi/u;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    iget-object p0, p0, Lbi/u;->b:Ljava/lang/Iterable;

    .line 125
    .line 126
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 131
    .line 132
    .line 133
    move-result v6

    .line 134
    if-eqz v6, :cond_5

    .line 135
    .line 136
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    check-cast v6, Ljava/util/Map$Entry;

    .line 141
    .line 142
    invoke-virtual {p1}, LO4/G;->g()Ljava/util/Map;

    .line 143
    .line 144
    .line 145
    move-result-object v7

    .line 146
    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v8

    .line 150
    invoke-interface {v7, v8}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v7

    .line 154
    if-eqz v7, :cond_6

    .line 155
    .line 156
    invoke-virtual {p1}, LO4/G;->g()Ljava/util/Map;

    .line 157
    .line 158
    .line 159
    move-result-object v7

    .line 160
    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v8

    .line 164
    invoke-interface {v7, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v7

    .line 168
    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v6

    .line 172
    invoke-static {v7, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result v6

    .line 176
    if-eqz v6, :cond_6

    .line 177
    .line 178
    goto :goto_2

    .line 179
    :cond_5
    move p0, v0

    .line 180
    goto :goto_3

    .line 181
    :cond_6
    move p0, v1

    .line 182
    :goto_3
    iget p1, v2, LR4/o;->e:I

    .line 183
    .line 184
    iget v6, v4, LR4/o;->e:I

    .line 185
    .line 186
    if-ne p1, v6, :cond_7

    .line 187
    .line 188
    iget-object p1, v2, LR4/o;->f:Ljava/lang/String;

    .line 189
    .line 190
    iget-object v2, v4, LR4/o;->f:Ljava/lang/String;

    .line 191
    .line 192
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result p1

    .line 196
    if-eqz p1, :cond_7

    .line 197
    .line 198
    if-eqz v3, :cond_7

    .line 199
    .line 200
    if-eqz v5, :cond_7

    .line 201
    .line 202
    if-eqz p0, :cond_7

    .line 203
    .line 204
    :goto_4
    return v0

    .line 205
    :cond_7
    :goto_5
    return v1
.end method

.method public final f(I)LO4/q;
    .locals 3

    .line 1
    iget-object v0, p0, LO4/G;->e:LF/c0;

    .line 2
    .line 3
    invoke-virtual {v0}, LF/c0;->h()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    move-object v0, v2

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {v0, p1}, LF/c0;->e(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, LO4/q;

    .line 17
    .line 18
    :goto_0
    if-nez v0, :cond_2

    .line 19
    .line 20
    iget-object p0, p0, LO4/G;->c:LO4/H;

    .line 21
    .line 22
    if-eqz p0, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0, p1}, LO4/G;->f(I)LO4/q;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :cond_1
    return-object v2

    .line 30
    :cond_2
    return-object v0
.end method

.method public final g()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "LO4/r;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LO4/G;->b:LR4/o;

    .line 2
    .line 3
    iget-object p0, p0, LR4/o;->d:Ljava/util/LinkedHashMap;

    .line 4
    .line 5
    invoke-static {p0}, Lbi/H;->z(Ljava/util/Map;)Ljava/util/Map;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public hashCode()I
    .locals 7

    .line 1
    iget-object v0, p0, LO4/G;->b:LR4/o;

    .line 2
    .line 3
    iget v1, v0, LR4/o;->e:I

    .line 4
    .line 5
    const/16 v2, 0x1f

    .line 6
    .line 7
    mul-int/2addr v1, v2

    .line 8
    iget-object v3, v0, LR4/o;->f:Ljava/lang/String;

    .line 9
    .line 10
    const/4 v4, 0x0

    .line 11
    if-eqz v3, :cond_0

    .line 12
    .line 13
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v3, v4

    .line 19
    :goto_0
    add-int/2addr v1, v3

    .line 20
    iget-object v0, v0, LR4/o;->c:Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_4

    .line 31
    .line 32
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    check-cast v3, LO4/E;

    .line 37
    .line 38
    mul-int/lit8 v1, v1, 0x1f

    .line 39
    .line 40
    iget-object v5, v3, LO4/E;->a:Ljava/lang/String;

    .line 41
    .line 42
    if-eqz v5, :cond_1

    .line 43
    .line 44
    invoke-virtual {v5}, Ljava/lang/Object;->hashCode()I

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    goto :goto_2

    .line 49
    :cond_1
    move v5, v4

    .line 50
    :goto_2
    add-int/2addr v1, v5

    .line 51
    mul-int/2addr v1, v2

    .line 52
    iget-object v5, v3, LO4/E;->b:Ljava/lang/String;

    .line 53
    .line 54
    if-eqz v5, :cond_2

    .line 55
    .line 56
    invoke-virtual {v5}, Ljava/lang/Object;->hashCode()I

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    goto :goto_3

    .line 61
    :cond_2
    move v5, v4

    .line 62
    :goto_3
    add-int/2addr v1, v5

    .line 63
    mul-int/2addr v1, v2

    .line 64
    iget-object v3, v3, LO4/E;->c:Ljava/lang/String;

    .line 65
    .line 66
    if-eqz v3, :cond_3

    .line 67
    .line 68
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    goto :goto_4

    .line 73
    :cond_3
    move v3, v4

    .line 74
    :goto_4
    add-int/2addr v1, v3

    .line 75
    goto :goto_1

    .line 76
    :cond_4
    const-string v0, "<this>"

    .line 77
    .line 78
    iget-object v3, p0, LO4/G;->e:LF/c0;

    .line 79
    .line 80
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    move v0, v4

    .line 84
    :goto_5
    invoke-virtual {v3}, LF/c0;->h()I

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    if-ge v0, v5, :cond_5

    .line 89
    .line 90
    const/4 v5, 0x1

    .line 91
    goto :goto_6

    .line 92
    :cond_5
    move v5, v4

    .line 93
    :goto_6
    if-eqz v5, :cond_8

    .line 94
    .line 95
    add-int/lit8 v5, v0, 0x1

    .line 96
    .line 97
    invoke-virtual {v3, v0}, LF/c0;->i(I)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    check-cast v0, LO4/q;

    .line 102
    .line 103
    mul-int/lit8 v1, v1, 0x1f

    .line 104
    .line 105
    iget v6, v0, LO4/q;->a:I

    .line 106
    .line 107
    add-int/2addr v1, v6

    .line 108
    mul-int/2addr v1, v2

    .line 109
    iget-object v6, v0, LO4/q;->b:LO4/L;

    .line 110
    .line 111
    if-eqz v6, :cond_6

    .line 112
    .line 113
    invoke-virtual {v6}, LO4/L;->hashCode()I

    .line 114
    .line 115
    .line 116
    move-result v6

    .line 117
    goto :goto_7

    .line 118
    :cond_6
    move v6, v4

    .line 119
    :goto_7
    add-int/2addr v1, v6

    .line 120
    iget-object v0, v0, LO4/q;->c:Landroid/os/Bundle;

    .line 121
    .line 122
    if-eqz v0, :cond_7

    .line 123
    .line 124
    mul-int/lit8 v1, v1, 0x1f

    .line 125
    .line 126
    invoke-static {v0}, LBf/d;->b(Landroid/os/Bundle;)I

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    add-int/2addr v0, v1

    .line 131
    move v1, v0

    .line 132
    :cond_7
    move v0, v5

    .line 133
    goto :goto_5

    .line 134
    :cond_8
    invoke-virtual {p0}, LO4/G;->g()Ljava/util/Map;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    check-cast v0, Ljava/lang/Iterable;

    .line 143
    .line 144
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    :goto_8
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 149
    .line 150
    .line 151
    move-result v3

    .line 152
    if-eqz v3, :cond_a

    .line 153
    .line 154
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v3

    .line 158
    check-cast v3, Ljava/lang/String;

    .line 159
    .line 160
    mul-int/lit8 v1, v1, 0x1f

    .line 161
    .line 162
    invoke-static {v1, v2, v3}, LJ3/C;->a(IILjava/lang/String;)I

    .line 163
    .line 164
    .line 165
    move-result v1

    .line 166
    invoke-virtual {p0}, LO4/G;->g()Ljava/util/Map;

    .line 167
    .line 168
    .line 169
    move-result-object v5

    .line 170
    invoke-interface {v5, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v3

    .line 174
    if-eqz v3, :cond_9

    .line 175
    .line 176
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 177
    .line 178
    .line 179
    move-result v3

    .line 180
    goto :goto_9

    .line 181
    :cond_9
    move v3, v4

    .line 182
    :goto_9
    add-int/2addr v1, v3

    .line 183
    goto :goto_8

    .line 184
    :cond_a
    return v1
.end method

.method public q(LEi/S;)LO4/G$b;
    .locals 27

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p0

    .line 4
    .line 5
    iget-object v1, v1, LO4/G;->b:LR4/o;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-object v2, v1, LR4/o;->c:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    const/4 v4, 0x0

    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    return-object v4

    .line 20
    :cond_0
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    move-object v3, v4

    .line 25
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    if-eqz v5, :cond_27

    .line 30
    .line 31
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    check-cast v5, LO4/E;

    .line 36
    .line 37
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    iget-object v6, v5, LO4/E;->f:Lai/t;

    .line 41
    .line 42
    invoke-virtual {v6}, Lai/t;->getValue()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v7

    .line 46
    check-cast v7, LGj/n;

    .line 47
    .line 48
    iget-object v10, v0, LEi/S;->b:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v10, Landroid/net/Uri;

    .line 51
    .line 52
    if-nez v7, :cond_1

    .line 53
    .line 54
    const/4 v7, 0x1

    .line 55
    goto :goto_1

    .line 56
    :cond_1
    if-nez v10, :cond_2

    .line 57
    .line 58
    const/4 v7, 0x0

    .line 59
    goto :goto_1

    .line 60
    :cond_2
    invoke-virtual {v6}, Lai/t;->getValue()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    check-cast v7, LGj/n;

    .line 65
    .line 66
    invoke-static {v7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v10}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v11

    .line 73
    invoke-virtual {v7, v11}, LGj/n;->e(Ljava/lang/CharSequence;)Z

    .line 74
    .line 75
    .line 76
    move-result v7

    .line 77
    :goto_1
    iget-object v11, v5, LO4/E;->o:Lai/t;

    .line 78
    .line 79
    iget-object v12, v0, LEi/S;->d:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v12, Ljava/lang/String;

    .line 82
    .line 83
    iget-object v13, v0, LEi/S;->c:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v13, Ljava/lang/String;

    .line 86
    .line 87
    iget-object v14, v5, LO4/E;->c:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v15, v5, LO4/E;->b:Ljava/lang/String;

    .line 90
    .line 91
    if-eqz v7, :cond_7

    .line 92
    .line 93
    if-nez v15, :cond_3

    .line 94
    .line 95
    const/4 v7, 0x1

    .line 96
    goto :goto_2

    .line 97
    :cond_3
    if-nez v13, :cond_4

    .line 98
    .line 99
    const/4 v7, 0x0

    .line 100
    goto :goto_2

    .line 101
    :cond_4
    invoke-virtual {v15, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v7

    .line 105
    :goto_2
    if-eqz v7, :cond_7

    .line 106
    .line 107
    if-nez v14, :cond_5

    .line 108
    .line 109
    const/4 v7, 0x1

    .line 110
    goto :goto_3

    .line 111
    :cond_5
    if-nez v12, :cond_6

    .line 112
    .line 113
    const/4 v7, 0x0

    .line 114
    goto :goto_3

    .line 115
    :cond_6
    invoke-virtual {v11}, Lai/t;->getValue()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v7

    .line 119
    check-cast v7, LGj/n;

    .line 120
    .line 121
    invoke-static {v7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v7, v12}, LGj/n;->e(Ljava/lang/CharSequence;)Z

    .line 125
    .line 126
    .line 127
    move-result v7

    .line 128
    :goto_3
    if-eqz v7, :cond_7

    .line 129
    .line 130
    const/4 v7, 0x1

    .line 131
    goto :goto_4

    .line 132
    :cond_7
    const/4 v7, 0x0

    .line 133
    :goto_4
    if-eqz v7, :cond_25

    .line 134
    .line 135
    iget-object v7, v1, LR4/o;->d:Ljava/util/LinkedHashMap;

    .line 136
    .line 137
    if-eqz v10, :cond_13

    .line 138
    .line 139
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    .line 141
    .line 142
    const-string v4, "deepLink"

    .line 143
    .line 144
    invoke-static {v10, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    const-string v4, "arguments"

    .line 148
    .line 149
    invoke-static {v7, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    iget-object v4, v5, LO4/E;->f:Lai/t;

    .line 153
    .line 154
    invoke-virtual {v4}, Lai/t;->getValue()Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v4

    .line 158
    check-cast v4, LGj/n;

    .line 159
    .line 160
    const/16 v16, 0x0

    .line 161
    .line 162
    if-eqz v4, :cond_12

    .line 163
    .line 164
    const/16 v17, 0x1

    .line 165
    .line 166
    invoke-virtual {v10}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v8

    .line 170
    invoke-virtual {v4, v8}, LGj/n;->d(Ljava/lang/CharSequence;)LGj/k;

    .line 171
    .line 172
    .line 173
    move-result-object v4

    .line 174
    if-nez v4, :cond_8

    .line 175
    .line 176
    :goto_5
    move-object/from16 v19, v2

    .line 177
    .line 178
    move-object/from16 v18, v6

    .line 179
    .line 180
    goto/16 :goto_9

    .line 181
    .line 182
    :cond_8
    const/4 v8, 0x0

    .line 183
    new-array v9, v8, [Lkotlin/Pair;

    .line 184
    .line 185
    invoke-static {v9, v8}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v9

    .line 189
    check-cast v9, [Lkotlin/Pair;

    .line 190
    .line 191
    invoke-static {v9}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 192
    .line 193
    .line 194
    move-result-object v9

    .line 195
    invoke-virtual {v5, v4, v9, v7}, LO4/E;->c(LGj/k;Landroid/os/Bundle;Ljava/util/LinkedHashMap;)Z

    .line 196
    .line 197
    .line 198
    move-result v4

    .line 199
    if-nez v4, :cond_9

    .line 200
    .line 201
    goto :goto_5

    .line 202
    :cond_9
    iget-object v4, v5, LO4/E;->g:Lai/t;

    .line 203
    .line 204
    invoke-virtual {v4}, Lai/t;->getValue()Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v4

    .line 208
    check-cast v4, Ljava/lang/Boolean;

    .line 209
    .line 210
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 211
    .line 212
    .line 213
    move-result v4

    .line 214
    if-eqz v4, :cond_a

    .line 215
    .line 216
    invoke-virtual {v5, v10, v9, v7}, LO4/E;->d(Landroid/net/Uri;Landroid/os/Bundle;Ljava/util/LinkedHashMap;)Z

    .line 217
    .line 218
    .line 219
    move-result v4

    .line 220
    if-nez v4, :cond_a

    .line 221
    .line 222
    goto :goto_5

    .line 223
    :cond_a
    invoke-virtual {v10}, Landroid/net/Uri;->getFragment()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v4

    .line 227
    iget-object v8, v5, LO4/E;->m:Lai/t;

    .line 228
    .line 229
    invoke-virtual {v8}, Lai/t;->getValue()Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v8

    .line 233
    check-cast v8, LGj/n;

    .line 234
    .line 235
    if-eqz v8, :cond_b

    .line 236
    .line 237
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v4

    .line 241
    invoke-virtual {v8, v4}, LGj/n;->d(Ljava/lang/CharSequence;)LGj/k;

    .line 242
    .line 243
    .line 244
    move-result-object v4

    .line 245
    if-nez v4, :cond_d

    .line 246
    .line 247
    :cond_b
    move-object/from16 v19, v2

    .line 248
    .line 249
    :cond_c
    move-object/from16 v18, v6

    .line 250
    .line 251
    goto :goto_8

    .line 252
    :cond_d
    iget-object v8, v5, LO4/E;->k:Ljava/lang/Object;

    .line 253
    .line 254
    invoke-interface {v8}, Lai/k;->getValue()Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v8

    .line 258
    check-cast v8, Ljava/util/List;

    .line 259
    .line 260
    check-cast v8, Ljava/lang/Iterable;

    .line 261
    .line 262
    new-instance v0, Ljava/util/ArrayList;

    .line 263
    .line 264
    move-object/from16 v19, v2

    .line 265
    .line 266
    const/16 v2, 0xa

    .line 267
    .line 268
    invoke-static {v8, v2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 269
    .line 270
    .line 271
    move-result v2

    .line 272
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 273
    .line 274
    .line 275
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 276
    .line 277
    .line 278
    move-result-object v2

    .line 279
    const/4 v8, 0x0

    .line 280
    :goto_6
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 281
    .line 282
    .line 283
    move-result v18

    .line 284
    if-eqz v18, :cond_c

    .line 285
    .line 286
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    move-result-object v18

    .line 290
    move-object/from16 v20, v2

    .line 291
    .line 292
    add-int/lit8 v2, v8, 0x1

    .line 293
    .line 294
    if-ltz v8, :cond_10

    .line 295
    .line 296
    move-object/from16 v8, v18

    .line 297
    .line 298
    check-cast v8, Ljava/lang/String;

    .line 299
    .line 300
    move-object/from16 v18, v6

    .line 301
    .line 302
    iget-object v6, v4, LGj/k;->c:LGj/k$b;

    .line 303
    .line 304
    invoke-virtual {v6, v2}, LGj/k$b;->e(I)LGj/h;

    .line 305
    .line 306
    .line 307
    move-result-object v6

    .line 308
    if-eqz v6, :cond_e

    .line 309
    .line 310
    iget-object v6, v6, LGj/h;->a:Ljava/lang/String;

    .line 311
    .line 312
    invoke-static {v6}, Landroid/net/Uri;->decode(Ljava/lang/String;)Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v6

    .line 316
    move/from16 v21, v2

    .line 317
    .line 318
    const-string v2, "decode(...)"

    .line 319
    .line 320
    invoke-static {v6, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 321
    .line 322
    .line 323
    goto :goto_7

    .line 324
    :cond_e
    move/from16 v21, v2

    .line 325
    .line 326
    move-object/from16 v6, v16

    .line 327
    .line 328
    :goto_7
    if-nez v6, :cond_f

    .line 329
    .line 330
    const-string v6, ""

    .line 331
    .line 332
    :cond_f
    invoke-virtual {v7, v8}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object v2

    .line 336
    check-cast v2, LO4/r;

    .line 337
    .line 338
    :try_start_0
    invoke-static {v9, v8, v6, v2}, LO4/E;->e(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;LO4/r;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 339
    .line 340
    .line 341
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 342
    .line 343
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 344
    .line 345
    .line 346
    move-object/from16 v6, v18

    .line 347
    .line 348
    move-object/from16 v2, v20

    .line 349
    .line 350
    move/from16 v8, v21

    .line 351
    .line 352
    goto :goto_6

    .line 353
    :cond_10
    invoke-static {}, Lbi/o;->z()V

    .line 354
    .line 355
    .line 356
    throw v16

    .line 357
    :catch_0
    :goto_8
    new-instance v0, LO4/D;

    .line 358
    .line 359
    const/4 v2, 0x0

    .line 360
    invoke-direct {v0, v9, v2}, LO4/D;-><init>(Ljava/lang/Object;I)V

    .line 361
    .line 362
    .line 363
    invoke-static {v7, v0}, LBi/e;->j(Ljava/util/Map;Loi/l;)Ljava/util/ArrayList;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 368
    .line 369
    .line 370
    move-result v0

    .line 371
    if-nez v0, :cond_11

    .line 372
    .line 373
    goto :goto_9

    .line 374
    :cond_11
    move-object/from16 v16, v9

    .line 375
    .line 376
    goto :goto_9

    .line 377
    :cond_12
    move-object/from16 v19, v2

    .line 378
    .line 379
    move-object/from16 v18, v6

    .line 380
    .line 381
    const/16 v17, 0x1

    .line 382
    .line 383
    :goto_9
    move-object/from16 v22, v16

    .line 384
    .line 385
    goto :goto_a

    .line 386
    :cond_13
    move-object/from16 v19, v2

    .line 387
    .line 388
    move-object/from16 v18, v6

    .line 389
    .line 390
    const/16 v17, 0x1

    .line 391
    .line 392
    const/16 v22, 0x0

    .line 393
    .line 394
    :goto_a
    if-eqz v10, :cond_15

    .line 395
    .line 396
    iget-object v0, v5, LO4/E;->a:Ljava/lang/String;

    .line 397
    .line 398
    if-nez v0, :cond_14

    .line 399
    .line 400
    goto :goto_c

    .line 401
    :cond_14
    invoke-virtual {v10}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    .line 402
    .line 403
    .line 404
    move-result-object v2

    .line 405
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 406
    .line 407
    .line 408
    move-result-object v0

    .line 409
    const-string v4, "parse(...)"

    .line 410
    .line 411
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 412
    .line 413
    .line 414
    invoke-virtual {v0}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    .line 415
    .line 416
    .line 417
    move-result-object v0

    .line 418
    check-cast v2, Ljava/lang/Iterable;

    .line 419
    .line 420
    check-cast v0, Ljava/lang/Iterable;

    .line 421
    .line 422
    invoke-static {v2, v0}, Lbi/v;->f0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/Set;

    .line 423
    .line 424
    .line 425
    move-result-object v0

    .line 426
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 427
    .line 428
    .line 429
    move-result v0

    .line 430
    :goto_b
    move/from16 v24, v0

    .line 431
    .line 432
    goto :goto_d

    .line 433
    :cond_15
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 434
    .line 435
    .line 436
    :goto_c
    const/4 v0, 0x0

    .line 437
    goto :goto_b

    .line 438
    :goto_d
    if-eqz v13, :cond_16

    .line 439
    .line 440
    invoke-virtual {v13, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 441
    .line 442
    .line 443
    move-result v0

    .line 444
    if-eqz v0, :cond_16

    .line 445
    .line 446
    move/from16 v25, v17

    .line 447
    .line 448
    goto :goto_e

    .line 449
    :cond_16
    const/16 v25, 0x0

    .line 450
    .line 451
    :goto_e
    const/4 v0, -0x1

    .line 452
    if-eqz v12, :cond_1d

    .line 453
    .line 454
    if-eqz v14, :cond_1d

    .line 455
    .line 456
    invoke-virtual {v11}, Lai/t;->getValue()Ljava/lang/Object;

    .line 457
    .line 458
    .line 459
    move-result-object v2

    .line 460
    check-cast v2, LGj/n;

    .line 461
    .line 462
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 463
    .line 464
    .line 465
    invoke-virtual {v2, v12}, LGj/n;->e(Ljava/lang/CharSequence;)Z

    .line 466
    .line 467
    .line 468
    move-result v2

    .line 469
    if-nez v2, :cond_17

    .line 470
    .line 471
    goto/16 :goto_16

    .line 472
    .line 473
    :cond_17
    new-instance v2, LGj/n;

    .line 474
    .line 475
    const-string v4, "/"

    .line 476
    .line 477
    invoke-direct {v2, v4}, LGj/n;-><init>(Ljava/lang/String;)V

    .line 478
    .line 479
    .line 480
    const/4 v6, 0x0

    .line 481
    invoke-virtual {v2, v6, v14}, LGj/n;->h(ILjava/lang/CharSequence;)Ljava/util/List;

    .line 482
    .line 483
    .line 484
    move-result-object v2

    .line 485
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 486
    .line 487
    .line 488
    move-result v6

    .line 489
    sget-object v8, Lbi/x;->a:Lbi/x;

    .line 490
    .line 491
    if-nez v6, :cond_19

    .line 492
    .line 493
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 494
    .line 495
    .line 496
    move-result v6

    .line 497
    invoke-interface {v2, v6}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 498
    .line 499
    .line 500
    move-result-object v6

    .line 501
    :goto_f
    invoke-interface {v6}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 502
    .line 503
    .line 504
    move-result v9

    .line 505
    if-eqz v9, :cond_19

    .line 506
    .line 507
    invoke-interface {v6}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 508
    .line 509
    .line 510
    move-result-object v9

    .line 511
    check-cast v9, Ljava/lang/String;

    .line 512
    .line 513
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 514
    .line 515
    .line 516
    move-result v9

    .line 517
    if-nez v9, :cond_18

    .line 518
    .line 519
    goto :goto_f

    .line 520
    :cond_18
    check-cast v2, Ljava/lang/Iterable;

    .line 521
    .line 522
    invoke-interface {v6}, Ljava/util/ListIterator;->nextIndex()I

    .line 523
    .line 524
    .line 525
    move-result v6

    .line 526
    add-int/lit8 v6, v6, 0x1

    .line 527
    .line 528
    invoke-static {v2, v6}, Lbi/v;->G0(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 529
    .line 530
    .line 531
    move-result-object v2

    .line 532
    :goto_10
    const/4 v6, 0x0

    .line 533
    goto :goto_11

    .line 534
    :cond_19
    move-object v2, v8

    .line 535
    goto :goto_10

    .line 536
    :goto_11
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 537
    .line 538
    .line 539
    move-result-object v9

    .line 540
    check-cast v9, Ljava/lang/String;

    .line 541
    .line 542
    move/from16 v11, v17

    .line 543
    .line 544
    invoke-interface {v2, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 545
    .line 546
    .line 547
    move-result-object v2

    .line 548
    check-cast v2, Ljava/lang/String;

    .line 549
    .line 550
    new-instance v11, LGj/n;

    .line 551
    .line 552
    invoke-direct {v11, v4}, LGj/n;-><init>(Ljava/lang/String;)V

    .line 553
    .line 554
    .line 555
    invoke-virtual {v11, v6, v12}, LGj/n;->h(ILjava/lang/CharSequence;)Ljava/util/List;

    .line 556
    .line 557
    .line 558
    move-result-object v4

    .line 559
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 560
    .line 561
    .line 562
    move-result v6

    .line 563
    if-nez v6, :cond_1b

    .line 564
    .line 565
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 566
    .line 567
    .line 568
    move-result v6

    .line 569
    invoke-interface {v4, v6}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 570
    .line 571
    .line 572
    move-result-object v6

    .line 573
    :goto_12
    invoke-interface {v6}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 574
    .line 575
    .line 576
    move-result v11

    .line 577
    if-eqz v11, :cond_1b

    .line 578
    .line 579
    invoke-interface {v6}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 580
    .line 581
    .line 582
    move-result-object v11

    .line 583
    check-cast v11, Ljava/lang/String;

    .line 584
    .line 585
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 586
    .line 587
    .line 588
    move-result v11

    .line 589
    if-nez v11, :cond_1a

    .line 590
    .line 591
    goto :goto_12

    .line 592
    :cond_1a
    check-cast v4, Ljava/lang/Iterable;

    .line 593
    .line 594
    invoke-interface {v6}, Ljava/util/ListIterator;->nextIndex()I

    .line 595
    .line 596
    .line 597
    move-result v6

    .line 598
    const/4 v11, 0x1

    .line 599
    add-int/2addr v6, v11

    .line 600
    invoke-static {v4, v6}, Lbi/v;->G0(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 601
    .line 602
    .line 603
    move-result-object v8

    .line 604
    :goto_13
    const/4 v6, 0x0

    .line 605
    goto :goto_14

    .line 606
    :cond_1b
    const/4 v11, 0x1

    .line 607
    goto :goto_13

    .line 608
    :goto_14
    invoke-interface {v8, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 609
    .line 610
    .line 611
    move-result-object v4

    .line 612
    check-cast v4, Ljava/lang/String;

    .line 613
    .line 614
    invoke-interface {v8, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 615
    .line 616
    .line 617
    move-result-object v6

    .line 618
    check-cast v6, Ljava/lang/String;

    .line 619
    .line 620
    invoke-static {v9, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 621
    .line 622
    .line 623
    move-result v4

    .line 624
    if-eqz v4, :cond_1c

    .line 625
    .line 626
    const/4 v4, 0x2

    .line 627
    goto :goto_15

    .line 628
    :cond_1c
    const/4 v4, 0x0

    .line 629
    :goto_15
    invoke-static {v2, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 630
    .line 631
    .line 632
    move-result v2

    .line 633
    if-eqz v2, :cond_1e

    .line 634
    .line 635
    add-int/lit8 v4, v4, 0x1

    .line 636
    .line 637
    goto :goto_17

    .line 638
    :cond_1d
    :goto_16
    move v4, v0

    .line 639
    :cond_1e
    :goto_17
    if-nez v22, :cond_23

    .line 640
    .line 641
    if-nez v25, :cond_1f

    .line 642
    .line 643
    if-le v4, v0, :cond_26

    .line 644
    .line 645
    :cond_1f
    const-string v0, "arguments"

    .line 646
    .line 647
    invoke-static {v7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 648
    .line 649
    .line 650
    const/4 v6, 0x0

    .line 651
    new-array v0, v6, [Lkotlin/Pair;

    .line 652
    .line 653
    invoke-static {v0, v6}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 654
    .line 655
    .line 656
    move-result-object v0

    .line 657
    check-cast v0, [Lkotlin/Pair;

    .line 658
    .line 659
    invoke-static {v0}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 660
    .line 661
    .line 662
    move-result-object v0

    .line 663
    if-nez v10, :cond_20

    .line 664
    .line 665
    goto :goto_18

    .line 666
    :cond_20
    invoke-virtual/range {v18 .. v18}, Lai/t;->getValue()Ljava/lang/Object;

    .line 667
    .line 668
    .line 669
    move-result-object v2

    .line 670
    check-cast v2, LGj/n;

    .line 671
    .line 672
    if-eqz v2, :cond_22

    .line 673
    .line 674
    invoke-virtual {v10}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 675
    .line 676
    .line 677
    move-result-object v6

    .line 678
    invoke-virtual {v2, v6}, LGj/n;->d(Ljava/lang/CharSequence;)LGj/k;

    .line 679
    .line 680
    .line 681
    move-result-object v2

    .line 682
    if-nez v2, :cond_21

    .line 683
    .line 684
    goto :goto_18

    .line 685
    :cond_21
    invoke-virtual {v5, v2, v0, v7}, LO4/E;->c(LGj/k;Landroid/os/Bundle;Ljava/util/LinkedHashMap;)Z

    .line 686
    .line 687
    .line 688
    iget-object v2, v5, LO4/E;->g:Lai/t;

    .line 689
    .line 690
    invoke-virtual {v2}, Lai/t;->getValue()Ljava/lang/Object;

    .line 691
    .line 692
    .line 693
    move-result-object v2

    .line 694
    check-cast v2, Ljava/lang/Boolean;

    .line 695
    .line 696
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 697
    .line 698
    .line 699
    move-result v2

    .line 700
    if-eqz v2, :cond_22

    .line 701
    .line 702
    invoke-virtual {v5, v10, v0, v7}, LO4/E;->d(Landroid/net/Uri;Landroid/os/Bundle;Ljava/util/LinkedHashMap;)Z

    .line 703
    .line 704
    .line 705
    :cond_22
    :goto_18
    new-instance v2, LBa/X;

    .line 706
    .line 707
    const/4 v6, 0x1

    .line 708
    invoke-direct {v2, v0, v6}, LBa/X;-><init>(Ljava/lang/Object;I)V

    .line 709
    .line 710
    .line 711
    invoke-static {v7, v2}, LBi/e;->j(Ljava/util/Map;Loi/l;)Ljava/util/ArrayList;

    .line 712
    .line 713
    .line 714
    move-result-object v0

    .line 715
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 716
    .line 717
    .line 718
    move-result v0

    .line 719
    if-eqz v0, :cond_26

    .line 720
    .line 721
    :cond_23
    new-instance v20, LO4/G$b;

    .line 722
    .line 723
    iget-boolean v0, v5, LO4/E;->p:Z

    .line 724
    .line 725
    iget-object v2, v1, LR4/o;->a:LO4/G;

    .line 726
    .line 727
    move/from16 v23, v0

    .line 728
    .line 729
    move-object/from16 v21, v2

    .line 730
    .line 731
    move/from16 v26, v4

    .line 732
    .line 733
    invoke-direct/range {v20 .. v26}, LO4/G$b;-><init>(LO4/G;Landroid/os/Bundle;ZIZI)V

    .line 734
    .line 735
    .line 736
    move-object/from16 v0, v20

    .line 737
    .line 738
    if-eqz v3, :cond_24

    .line 739
    .line 740
    invoke-virtual {v0, v3}, LO4/G$b;->a(LO4/G$b;)I

    .line 741
    .line 742
    .line 743
    move-result v2

    .line 744
    if-lez v2, :cond_26

    .line 745
    .line 746
    :cond_24
    move-object v3, v0

    .line 747
    move-object/from16 v2, v19

    .line 748
    .line 749
    const/4 v4, 0x0

    .line 750
    move-object/from16 v0, p1

    .line 751
    .line 752
    goto/16 :goto_0

    .line 753
    .line 754
    :cond_25
    move-object/from16 v19, v2

    .line 755
    .line 756
    :cond_26
    move-object/from16 v0, p1

    .line 757
    .line 758
    move-object/from16 v2, v19

    .line 759
    .line 760
    const/4 v4, 0x0

    .line 761
    goto/16 :goto_0

    .line 762
    .line 763
    :cond_27
    return-object v3
.end method

.method public s(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    sget-object v2, LP4/a;->e:[I

    .line 7
    .line 8
    invoke-virtual {v1, p2, v2}, Landroid/content/res/Resources;->obtainAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    const-string v1, "obtainAttributes(...)"

    .line 13
    .line 14
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    invoke-virtual {p2, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iget-object v2, p0, LO4/G;->b:LR4/o;

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    const/4 v4, 0x0

    .line 26
    if-nez v1, :cond_0

    .line 27
    .line 28
    iput v4, v2, LR4/o;->e:I

    .line 29
    .line 30
    iput-object v3, v2, LR4/o;->b:Ljava/lang/String;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    if-nez v5, :cond_3

    .line 41
    .line 42
    const-string v5, "android-app://androidx.navigation/"

    .line 43
    .line 44
    invoke-virtual {v5, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    const-string v6, "uriPattern"

    .line 49
    .line 50
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    new-instance v6, LO4/E;

    .line 54
    .line 55
    invoke-direct {v6, v5, v3, v3}, LO4/E;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget-object v7, v2, LR4/o;->d:Ljava/util/LinkedHashMap;

    .line 59
    .line 60
    new-instance v8, LAc/a;

    .line 61
    .line 62
    invoke-direct {v8, v6, v0}, LAc/a;-><init>(Ljava/lang/Object;I)V

    .line 63
    .line 64
    .line 65
    invoke-static {v7, v8}, LBi/e;->j(Ljava/util/Map;Loi/l;)Ljava/util/ArrayList;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 70
    .line 71
    .line 72
    move-result v7

    .line 73
    if-eqz v7, :cond_2

    .line 74
    .line 75
    new-instance v6, LCk/C;

    .line 76
    .line 77
    const/4 v7, 0x3

    .line 78
    invoke-direct {v6, v5, v7}, LCk/C;-><init>(Ljava/lang/Object;I)V

    .line 79
    .line 80
    .line 81
    invoke-static {v6}, Lai/l;->b(Loi/a;)Lai/t;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    iput v5, v2, LR4/o;->e:I

    .line 89
    .line 90
    iput-object v3, v2, LR4/o;->b:Ljava/lang/String;

    .line 91
    .line 92
    :goto_0
    iput-object v1, v2, LR4/o;->f:Ljava/lang/String;

    .line 93
    .line 94
    invoke-virtual {p2, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    if-eqz v1, :cond_1

    .line 99
    .line 100
    invoke-virtual {p2, v0, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    iput v0, v2, LR4/o;->e:I

    .line 105
    .line 106
    iput-object v3, v2, LR4/o;->b:Ljava/lang/String;

    .line 107
    .line 108
    new-instance v0, LR4/e;

    .line 109
    .line 110
    invoke-direct {v0, p1}, LR4/e;-><init>(Landroid/content/Context;)V

    .line 111
    .line 112
    .line 113
    iget p1, v2, LR4/o;->e:I

    .line 114
    .line 115
    invoke-static {v0, p1}, LO4/G$a;->a(LR4/e;I)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    iput-object p1, v2, LR4/o;->b:Ljava/lang/String;

    .line 120
    .line 121
    :cond_1
    invoke-virtual {p2, v4}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    iput-object p1, p0, LO4/G;->d:Ljava/lang/CharSequence;

    .line 126
    .line 127
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 128
    .line 129
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 130
    .line 131
    .line 132
    return-void

    .line 133
    :cond_2
    const-string p0, "Cannot set route \""

    .line 134
    .line 135
    const-string p1, "\" for destination "

    .line 136
    .line 137
    invoke-static {p0, v1, p1}, LH/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    iget-object p1, v2, LR4/o;->a:LO4/G;

    .line 142
    .line 143
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    const-string p1, ". Following required arguments are missing: "

    .line 147
    .line 148
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 159
    .line 160
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    throw p1

    .line 168
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 169
    .line 170
    const-string p1, "Cannot have an empty route"

    .line 171
    .line 172
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    throw p0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v1, "("

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, LO4/G;->b:LR4/o;

    .line 23
    .line 24
    iget-object v2, v1, LR4/o;->b:Ljava/lang/String;

    .line 25
    .line 26
    if-nez v2, :cond_0

    .line 27
    .line 28
    const-string v2, "0x"

    .line 29
    .line 30
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    iget v2, v1, LR4/o;->e:I

    .line 34
    .line 35
    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    :goto_0
    const-string v2, ")"

    .line 47
    .line 48
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    iget-object v2, v1, LR4/o;->f:Ljava/lang/String;

    .line 52
    .line 53
    if-eqz v2, :cond_2

    .line 54
    .line 55
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-eqz v2, :cond_1

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_1
    const-string v2, " route="

    .line 63
    .line 64
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    iget-object v1, v1, LR4/o;->f:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    :cond_2
    :goto_1
    iget-object v1, p0, LO4/G;->d:Ljava/lang/CharSequence;

    .line 73
    .line 74
    if-eqz v1, :cond_3

    .line 75
    .line 76
    const-string v1, " label="

    .line 77
    .line 78
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    iget-object p0, p0, LO4/G;->d:Ljava/lang/CharSequence;

    .line 82
    .line 83
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    :cond_3
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    const-string v0, "toString(...)"

    .line 91
    .line 92
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    return-object p0
.end method
