.class public final Lob/e;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lob/e$a;,
        Lob/e$b;
    }
.end annotation


# static fields
.field public static final d:LZj/c;


# instance fields
.field public final a:Lcom/apple/android/music/foothill/impl/e;

.field public final b:Lob/e$b;

.field public final c:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, LZj/d;->a()LZj/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lob/e;->d:LZj/c;

    .line 6
    .line 7
    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/foothill/impl/e;)V
    .locals 1

    .line 5
    sget-object v0, Lob/e$b;->Default:Lob/e$b;

    .line 6
    invoke-direct {p0, p1, v0}, Lob/e;-><init>(Lcom/apple/android/music/foothill/impl/e;Lob/e$b;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/foothill/impl/e;Lob/e$b;)V
    .locals 1

    const-string v0, "type"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lob/e;->a:Lcom/apple/android/music/foothill/impl/e;

    .line 3
    iput-object p2, p0, Lob/e;->b:Lob/e$b;

    .line 4
    const-class p1, Lob/e;

    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lob/e;->c:Ljava/lang/String;

    return-void
.end method

.method public static h([Ljava/lang/String;[Ljava/lang/String;Lcom/apple/android/music/storeapi/modelprivate/Headers;Ljava/util/Map;)Ljava/lang/String;
    .locals 9

    .line 1
    const-string v0, "bagHeadersArray"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "bagParamsArray"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "headers"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "params"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    array-length v0, p0

    .line 22
    const-string v1, ""

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    move v3, v2

    .line 26
    :goto_0
    const/4 v4, 0x1

    .line 27
    if-ge v3, v0, :cond_2

    .line 28
    .line 29
    aget-object v5, p0, v3

    .line 30
    .line 31
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    :cond_0
    :goto_1
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 36
    .line 37
    .line 38
    move-result v7

    .line 39
    if-eqz v7, :cond_1

    .line 40
    .line 41
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v7

    .line 45
    check-cast v7, Lkotlin/Pair;

    .line 46
    .line 47
    invoke-virtual {v7}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v8

    .line 51
    check-cast v8, Ljava/lang/String;

    .line 52
    .line 53
    invoke-static {v8}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 54
    .line 55
    .line 56
    move-result-object v8

    .line 57
    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v8

    .line 61
    invoke-static {v5, v8, v4}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 62
    .line 63
    .line 64
    move-result v8

    .line 65
    if-eqz v8, :cond_0

    .line 66
    .line 67
    invoke-virtual {v7}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v7

    .line 71
    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v7

    .line 75
    invoke-static {v7}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 76
    .line 77
    .line 78
    move-result-object v7

    .line 79
    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v7

    .line 83
    new-instance v8, Ljava/lang/StringBuilder;

    .line 84
    .line 85
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    goto :goto_1

    .line 99
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_2
    array-length p0, p1

    .line 103
    :goto_2
    if-ge v2, p0, :cond_5

    .line 104
    .line 105
    aget-object p2, p1, v2

    .line 106
    .line 107
    invoke-interface {p3}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    :cond_3
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 116
    .line 117
    .line 118
    move-result v3

    .line 119
    if-eqz v3, :cond_4

    .line 120
    .line 121
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    check-cast v3, Ljava/util/Map$Entry;

    .line 126
    .line 127
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    check-cast v5, Ljava/lang/String;

    .line 132
    .line 133
    invoke-static {v5}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    invoke-static {p2, v5, v4}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 142
    .line 143
    .line 144
    move-result v5

    .line 145
    if-eqz v5, :cond_3

    .line 146
    .line 147
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    check-cast v3, Ljava/lang/String;

    .line 152
    .line 153
    invoke-static {v3}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 154
    .line 155
    .line 156
    move-result-object v3

    .line 157
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v3

    .line 161
    new-instance v5, Ljava/lang/StringBuilder;

    .line 162
    .line 163
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    goto :goto_3

    .line 177
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 178
    .line 179
    goto :goto_2

    .line 180
    :cond_5
    return-object v1
.end method

.method public static i(Landroid/net/Uri;Ljava/util/Map;)Z
    .locals 9

    .line 1
    invoke-virtual {p0}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    goto/16 :goto_5

    .line 15
    .line 16
    :cond_0
    invoke-virtual {p0}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-nez v2, :cond_1

    .line 27
    .line 28
    goto/16 :goto_5

    .line 29
    .line 30
    :cond_1
    const-string v2, "MZDaap"

    .line 31
    .line 32
    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-static {v2}, Lkotlin/jvm/internal/J;->f(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    const/4 v4, 0x0

    .line 41
    if-eqz v3, :cond_2

    .line 42
    .line 43
    check-cast v2, Ljava/util/List;

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    move-object v2, v4

    .line 47
    :goto_0
    if-eqz v2, :cond_6

    .line 48
    .line 49
    move-object v3, v2

    .line 50
    check-cast v3, Ljava/lang/Iterable;

    .line 51
    .line 52
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    move v5, v1

    .line 57
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    if-eqz v6, :cond_6

    .line 62
    .line 63
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    add-int/lit8 v7, v5, 0x1

    .line 68
    .line 69
    if-ltz v5, :cond_5

    .line 70
    .line 71
    check-cast v6, Ljava/lang/String;

    .line 72
    .line 73
    const-string v8, "cloudArtworkInfo"

    .line 74
    .line 75
    invoke-static {v6, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v8

    .line 79
    if-eqz v8, :cond_3

    .line 80
    .line 81
    const-string v6, "cloud-artwork-info"

    .line 82
    .line 83
    invoke-interface {v2, v5, v6}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_3
    const-string v8, "cloudLyricsInfo"

    .line 88
    .line 89
    invoke-static {v6, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v6

    .line 93
    if-eqz v6, :cond_4

    .line 94
    .line 95
    const-string v6, "cloud-lyrics-info"

    .line 96
    .line 97
    invoke-interface {v2, v5, v6}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    :cond_4
    :goto_2
    move v5, v7

    .line 101
    goto :goto_1

    .line 102
    :cond_5
    invoke-static {}, Lbi/o;->z()V

    .line 103
    .line 104
    .line 105
    throw v4

    .line 106
    :cond_6
    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    check-cast v2, Ljava/lang/Iterable;

    .line 111
    .line 112
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    :cond_7
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 117
    .line 118
    .line 119
    move-result v3

    .line 120
    if-eqz v3, :cond_b

    .line 121
    .line 122
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    check-cast v3, Ljava/lang/String;

    .line 127
    .line 128
    invoke-virtual {p0}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v5

    .line 132
    if-eqz v5, :cond_7

    .line 133
    .line 134
    invoke-static {v5, v3, v1}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 135
    .line 136
    .line 137
    move-result v5

    .line 138
    const/4 v6, 0x1

    .line 139
    if-ne v5, v6, :cond_7

    .line 140
    .line 141
    invoke-interface {p1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    instance-of v5, v3, Ljava/util/ArrayList;

    .line 146
    .line 147
    if-eqz v5, :cond_8

    .line 148
    .line 149
    check-cast v3, Ljava/util/ArrayList;

    .line 150
    .line 151
    goto :goto_3

    .line 152
    :cond_8
    move-object v3, v4

    .line 153
    :goto_3
    if-eqz v3, :cond_7

    .line 154
    .line 155
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 156
    .line 157
    .line 158
    move-result-object v3

    .line 159
    :cond_9
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 160
    .line 161
    .line 162
    move-result v5

    .line 163
    if-eqz v5, :cond_7

    .line 164
    .line 165
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v5

    .line 169
    check-cast v5, Ljava/lang/String;

    .line 170
    .line 171
    invoke-static {v0, v5, v1}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 172
    .line 173
    .line 174
    move-result v7

    .line 175
    if-eqz v7, :cond_a

    .line 176
    .line 177
    goto :goto_4

    .line 178
    :cond_a
    const-string v7, "([A-Z])"

    .line 179
    .line 180
    const-string v8, " $1"

    .line 181
    .line 182
    invoke-static {v5, v7, v8}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v5

    .line 186
    invoke-static {v0, v5, v1}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 187
    .line 188
    .line 189
    move-result v5

    .line 190
    if-eqz v5, :cond_9

    .line 191
    .line 192
    :goto_4
    return v6

    .line 193
    :cond_b
    :goto_5
    return v1
.end method


# virtual methods
.method public final a(Lgi/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p1, Lob/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lob/f;

    .line 7
    .line 8
    iget v1, v0, Lob/f;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lob/f;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lob/f;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lob/f;-><init>(Lob/e;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lob/f;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lob/f;->e:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x2

    .line 34
    const/4 v6, 0x1

    .line 35
    if-eqz v2, :cond_3

    .line 36
    .line 37
    if-eq v2, v6, :cond_2

    .line 38
    .line 39
    if-ne v2, v5, :cond_1

    .line 40
    .line 41
    iget-object p0, v0, Lob/f;->b:LZj/a;

    .line 42
    .line 43
    iget-object v0, v0, Lob/f;->a:Lob/e;

    .line 44
    .line 45
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    .line 47
    .line 48
    goto :goto_3

    .line 49
    :catchall_0
    move-exception p1

    .line 50
    goto/16 :goto_5

    .line 51
    .line 52
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p0

    .line 60
    :cond_2
    iget-object p0, v0, Lob/f;->b:LZj/a;

    .line 61
    .line 62
    iget-object v2, v0, Lob/f;->a:Lob/e;

    .line 63
    .line 64
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    move-object p1, p0

    .line 68
    move-object p0, v2

    .line 69
    goto :goto_1

    .line 70
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    iget-object p1, p0, Lob/e;->a:Lcom/apple/android/music/foothill/impl/e;

    .line 74
    .line 75
    iget-boolean p1, p1, Lcom/apple/android/music/foothill/impl/e;->d:Z

    .line 76
    .line 77
    if-nez p1, :cond_e

    .line 78
    .line 79
    iput-object p0, v0, Lob/f;->a:Lob/e;

    .line 80
    .line 81
    sget-object p1, Lob/e;->d:LZj/c;

    .line 82
    .line 83
    iput-object p1, v0, Lob/f;->b:LZj/a;

    .line 84
    .line 85
    iput v6, v0, Lob/f;->e:I

    .line 86
    .line 87
    invoke-virtual {p1, v0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    if-ne v2, v1, :cond_4

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_4
    :goto_1
    :try_start_1
    iget-object v2, p0, Lob/e;->a:Lcom/apple/android/music/foothill/impl/e;

    .line 95
    .line 96
    iget-boolean v2, v2, Lcom/apple/android/music/foothill/impl/e;->d:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 97
    .line 98
    if-nez v2, :cond_d

    .line 99
    .line 100
    :try_start_2
    iput-object p0, v0, Lob/f;->a:Lob/e;

    .line 101
    .line 102
    iput-object p1, v0, Lob/f;->b:LZj/a;

    .line 103
    .line 104
    iput v5, v0, Lob/f;->e:I

    .line 105
    .line 106
    invoke-virtual {p0, v0}, Lob/e;->b(Lgi/c;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 110
    if-ne v0, v1, :cond_5

    .line 111
    .line 112
    :goto_2
    return-object v1

    .line 113
    :cond_5
    move-object v7, v0

    .line 114
    move-object v0, p0

    .line 115
    move-object p0, p1

    .line 116
    move-object p1, v7

    .line 117
    :goto_3
    :try_start_3
    check-cast p1, Ljava/lang/Boolean;

    .line 118
    .line 119
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 120
    .line 121
    .line 122
    move-result p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 123
    if-nez p1, :cond_9

    .line 124
    .line 125
    :try_start_4
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 126
    .line 127
    .line 128
    :try_start_5
    iget-object p1, v0, Lob/e;->a:Lcom/apple/android/music/foothill/impl/e;

    .line 129
    .line 130
    iget-object v0, p1, Lcom/apple/android/music/foothill/impl/e;->b:Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;

    .line 131
    .line 132
    if-eqz v0, :cond_6

    .line 133
    .line 134
    sget-object v1, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->Companion:Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;

    .line 135
    .line 136
    invoke-virtual {v1, v0}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlaySAPTeardown(Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;)I

    .line 137
    .line 138
    .line 139
    :cond_6
    iput-boolean v3, p1, Lcom/apple/android/music/foothill/impl/e;->d:Z

    .line 140
    .line 141
    iget-object v0, p1, Lcom/apple/android/music/foothill/impl/e;->c:Lcom/apple/android/music/foothill/javanative/FairPlayHWInfo;

    .line 142
    .line 143
    if-eqz v0, :cond_7

    .line 144
    .line 145
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 146
    .line 147
    .line 148
    :cond_7
    iput-object v4, p1, Lcom/apple/android/music/foothill/impl/e;->c:Lcom/apple/android/music/foothill/javanative/FairPlayHWInfo;

    .line 149
    .line 150
    iget-object v0, p1, Lcom/apple/android/music/foothill/impl/e;->b:Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;

    .line 151
    .line 152
    if-eqz v0, :cond_8

    .line 153
    .line 154
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 155
    .line 156
    .line 157
    :cond_8
    iput-object v4, p1, Lcom/apple/android/music/foothill/impl/e;->b:Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;

    .line 158
    .line 159
    invoke-virtual {p1}, Lcom/apple/android/music/foothill/impl/e;->f()V
    :try_end_5
    .catch LR8/b; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 160
    .line 161
    .line 162
    :catch_0
    :cond_9
    move-object p1, p0

    .line 163
    goto :goto_6

    .line 164
    :goto_4
    move-object v7, v0

    .line 165
    move-object v0, p0

    .line 166
    move-object p0, p1

    .line 167
    move-object p1, v7

    .line 168
    goto :goto_5

    .line 169
    :catchall_1
    move-exception v0

    .line 170
    goto :goto_4

    .line 171
    :goto_5
    :try_start_6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 172
    .line 173
    .line 174
    :try_start_7
    iget-object v0, v0, Lob/e;->a:Lcom/apple/android/music/foothill/impl/e;

    .line 175
    .line 176
    iget-object v1, v0, Lcom/apple/android/music/foothill/impl/e;->b:Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;

    .line 177
    .line 178
    if-eqz v1, :cond_a

    .line 179
    .line 180
    sget-object v2, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->Companion:Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;

    .line 181
    .line 182
    invoke-virtual {v2, v1}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlaySAPTeardown(Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;)I

    .line 183
    .line 184
    .line 185
    :cond_a
    iput-boolean v3, v0, Lcom/apple/android/music/foothill/impl/e;->d:Z

    .line 186
    .line 187
    iget-object v1, v0, Lcom/apple/android/music/foothill/impl/e;->c:Lcom/apple/android/music/foothill/javanative/FairPlayHWInfo;

    .line 188
    .line 189
    if-eqz v1, :cond_b

    .line 190
    .line 191
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 192
    .line 193
    .line 194
    :cond_b
    iput-object v4, v0, Lcom/apple/android/music/foothill/impl/e;->c:Lcom/apple/android/music/foothill/javanative/FairPlayHWInfo;

    .line 195
    .line 196
    iget-object v1, v0, Lcom/apple/android/music/foothill/impl/e;->b:Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;

    .line 197
    .line 198
    if-eqz v1, :cond_c

    .line 199
    .line 200
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 201
    .line 202
    .line 203
    :cond_c
    iput-object v4, v0, Lcom/apple/android/music/foothill/impl/e;->b:Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;

    .line 204
    .line 205
    invoke-virtual {v0}, Lcom/apple/android/music/foothill/impl/e;->f()V
    :try_end_7
    .catch LR8/b; {:try_start_7 .. :try_end_7} :catch_1
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 206
    .line 207
    .line 208
    :catch_1
    :try_start_8
    throw p1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 209
    :catchall_2
    move-exception p1

    .line 210
    goto :goto_7

    .line 211
    :cond_d
    :goto_6
    :try_start_9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 212
    .line 213
    invoke-interface {p1, v4}, LZj/a;->b(Ljava/lang/Object;)V

    .line 214
    .line 215
    .line 216
    goto :goto_8

    .line 217
    :catchall_3
    move-exception p0

    .line 218
    move-object v7, p1

    .line 219
    move-object p1, p0

    .line 220
    move-object p0, v7

    .line 221
    :goto_7
    invoke-interface {p0, v4}, LZj/a;->b(Ljava/lang/Object;)V

    .line 222
    .line 223
    .line 224
    throw p1

    .line 225
    :cond_e
    :goto_8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 226
    .line 227
    return-object p0
.end method

.method public final b(Lgi/c;)Ljava/lang/Object;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    instance-of v2, v1, Lob/g;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lob/g;

    .line 11
    .line 12
    iget v3, v2, Lob/g;->h:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Lob/g;->h:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Lob/g;

    .line 25
    .line 26
    invoke-direct {v2, v0, v1}, Lob/g;-><init>(Lob/e;Lgi/c;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v1, v2, Lob/g;->f:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v4, v2, Lob/g;->h:I

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    const/4 v6, 0x1

    .line 37
    const/4 v7, 0x0

    .line 38
    const/4 v8, 0x2

    .line 39
    const/4 v9, 0x0

    .line 40
    if-eqz v4, :cond_4

    .line 41
    .line 42
    if-eq v4, v6, :cond_3

    .line 43
    .line 44
    if-eq v4, v8, :cond_2

    .line 45
    .line 46
    if-ne v4, v5, :cond_1

    .line 47
    .line 48
    iget v0, v2, Lob/g;->e:I

    .line 49
    .line 50
    iget v4, v2, Lob/g;->d:I

    .line 51
    .line 52
    iget-object v8, v2, Lob/g;->c:Ljava/lang/String;

    .line 53
    .line 54
    iget-object v10, v2, Lob/g;->b:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v10, [B

    .line 57
    .line 58
    iget-object v11, v2, Lob/g;->a:Lob/e;

    .line 59
    .line 60
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    goto/16 :goto_7

    .line 64
    .line 65
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 66
    .line 67
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 68
    .line 69
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    throw v0

    .line 73
    :cond_2
    iget-object v0, v2, Lob/g;->b:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v0, Lcom/apple/android/music/storeapi/model/Bag;

    .line 76
    .line 77
    iget-object v4, v2, Lob/g;->a:Lob/e;

    .line 78
    .line 79
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_3
    iget-object v0, v2, Lob/g;->a:Lob/e;

    .line 84
    .line 85
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_4
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    iput-object v0, v2, Lob/g;->a:Lob/e;

    .line 97
    .line 98
    iput v6, v2, Lob/g;->h:I

    .line 99
    .line 100
    invoke-static {v1, v7, v2, v5}, Llb/b;->b(Llb/b;Llb/b$a;Lgi/c;I)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    if-ne v1, v3, :cond_5

    .line 105
    .line 106
    goto/16 :goto_6

    .line 107
    .line 108
    :cond_5
    :goto_1
    check-cast v1, Lcom/apple/android/music/storeapi/model/Bag;

    .line 109
    .line 110
    const-string v4, "sign-sap-setup-cert"

    .line 111
    .line 112
    invoke-virtual {v1, v7, v4}, Lcom/apple/android/music/storeapi/model/Bag;->valueFromPath(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    check-cast v4, Ljava/lang/String;

    .line 117
    .line 118
    iput-object v0, v2, Lob/g;->a:Lob/e;

    .line 119
    .line 120
    iput-object v1, v2, Lob/g;->b:Ljava/lang/Object;

    .line 121
    .line 122
    iput v8, v2, Lob/g;->h:I

    .line 123
    .line 124
    invoke-virtual {v0, v4, v2}, Lob/e;->c(Ljava/lang/String;Lgi/c;)Ljava/io/Serializable;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    if-ne v4, v3, :cond_6

    .line 129
    .line 130
    goto/16 :goto_6

    .line 131
    .line 132
    :cond_6
    move-object/from16 v22, v4

    .line 133
    .line 134
    move-object v4, v0

    .line 135
    move-object v0, v1

    .line 136
    move-object/from16 v1, v22

    .line 137
    .line 138
    :goto_2
    move-object v14, v1

    .line 139
    check-cast v14, [B

    .line 140
    .line 141
    if-eqz v14, :cond_12

    .line 142
    .line 143
    iget-object v1, v4, Lob/e;->c:Ljava/lang/String;

    .line 144
    .line 145
    iget-object v1, v4, Lob/e;->b:Lob/e$b;

    .line 146
    .line 147
    sget-object v8, Lob/e$b;->TimeLimited:Lob/e$b;

    .line 148
    .line 149
    if-ne v1, v8, :cond_7

    .line 150
    .line 151
    move v1, v6

    .line 152
    goto :goto_3

    .line 153
    :cond_7
    move v1, v9

    .line 154
    :goto_3
    iget-object v8, v4, Lob/e;->a:Lcom/apple/android/music/foothill/impl/e;

    .line 155
    .line 156
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 157
    .line 158
    .line 159
    new-instance v16, Lorg/bytedeco/javacpp/BytePointer;

    .line 160
    .line 161
    invoke-direct/range {v16 .. v16}, Lorg/bytedeco/javacpp/BytePointer;-><init>()V

    .line 162
    .line 163
    .line 164
    new-instance v10, Lorg/bytedeco/javacpp/IntPointer;

    .line 165
    .line 166
    filled-new-array {v6}, [I

    .line 167
    .line 168
    .line 169
    move-result-object v11

    .line 170
    invoke-direct {v10, v11}, Lorg/bytedeco/javacpp/IntPointer;-><init>([I)V

    .line 171
    .line 172
    .line 173
    new-instance v11, Lorg/bytedeco/javacpp/IntPointer;

    .line 174
    .line 175
    filled-new-array {v6}, [I

    .line 176
    .line 177
    .line 178
    move-result-object v12

    .line 179
    invoke-direct {v11, v12}, Lorg/bytedeco/javacpp/IntPointer;-><init>([I)V

    .line 180
    .line 181
    .line 182
    move-object/from16 v17, v10

    .line 183
    .line 184
    sget-object v10, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->Companion:Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;

    .line 185
    .line 186
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 187
    .line 188
    .line 189
    if-eqz v1, :cond_8

    .line 190
    .line 191
    invoke-static {}, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->access$getKFPSAP_STORE_PRIME$cp()I

    .line 192
    .line 193
    .line 194
    move-result v12

    .line 195
    goto :goto_4

    .line 196
    :cond_8
    invoke-static {}, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->access$getKFPSAP_STORE$cp()I

    .line 197
    .line 198
    .line 199
    move-result v12

    .line 200
    :goto_4
    iget-object v13, v8, Lcom/apple/android/music/foothill/impl/e;->c:Lcom/apple/android/music/foothill/javanative/FairPlayHWInfo;

    .line 201
    .line 202
    iget-object v8, v8, Lcom/apple/android/music/foothill/impl/e;->b:Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;

    .line 203
    .line 204
    array-length v15, v14

    .line 205
    move-object/from16 v18, v11

    .line 206
    .line 207
    move v11, v12

    .line 208
    move-object v12, v13

    .line 209
    move-object v13, v8

    .line 210
    invoke-virtual/range {v10 .. v18}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlaySAPExchange(ILcom/apple/android/music/foothill/javanative/FairPlayHWInfo;Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;[BILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;Lorg/bytedeco/javacpp/IntPointer;)I

    .line 211
    .line 212
    .line 213
    move-result v8

    .line 214
    move-object v11, v10

    .line 215
    move-object/from16 v10, v16

    .line 216
    .line 217
    invoke-static {v8}, LH1/a;->n(I)V

    .line 218
    .line 219
    .line 220
    invoke-virtual/range {v18 .. v18}, Lorg/bytedeco/javacpp/IntPointer;->get()I

    .line 221
    .line 222
    .line 223
    move-result v8

    .line 224
    invoke-static {}, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->access$getKFPSAPMSGNegotiating$cp()I

    .line 225
    .line 226
    .line 227
    move-result v12

    .line 228
    if-ne v8, v12, :cond_11

    .line 229
    .line 230
    invoke-virtual/range {v17 .. v17}, Lorg/bytedeco/javacpp/IntPointer;->get()I

    .line 231
    .line 232
    .line 233
    move-result v8

    .line 234
    int-to-long v12, v8

    .line 235
    invoke-static {v10, v12, v13}, LPb/e;->f(Lorg/bytedeco/javacpp/BytePointer;J)[B

    .line 236
    .line 237
    .line 238
    move-result-object v8

    .line 239
    invoke-virtual {v11, v10}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlayDisposeStorage(Lorg/bytedeco/javacpp/Pointer;)I

    .line 240
    .line 241
    .line 242
    const-string v10, "sign-sap-setup"

    .line 243
    .line 244
    invoke-virtual {v0, v7, v10}, Lcom/apple/android/music/storeapi/model/Bag;->valueFromPath(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    check-cast v0, Ljava/lang/String;

    .line 249
    .line 250
    move-object v11, v4

    .line 251
    move-object v10, v8

    .line 252
    move-object v8, v0

    .line 253
    move v4, v1

    .line 254
    move v0, v9

    .line 255
    :goto_5
    iget-object v1, v11, Lob/e;->a:Lcom/apple/android/music/foothill/impl/e;

    .line 256
    .line 257
    iget-boolean v1, v1, Lcom/apple/android/music/foothill/impl/e;->d:Z

    .line 258
    .line 259
    if-nez v1, :cond_f

    .line 260
    .line 261
    if-eqz v8, :cond_f

    .line 262
    .line 263
    array-length v1, v10

    .line 264
    iput-object v11, v2, Lob/g;->a:Lob/e;

    .line 265
    .line 266
    iput-object v10, v2, Lob/g;->b:Ljava/lang/Object;

    .line 267
    .line 268
    iput-object v8, v2, Lob/g;->c:Ljava/lang/String;

    .line 269
    .line 270
    iput v4, v2, Lob/g;->d:I

    .line 271
    .line 272
    iput v0, v2, Lob/g;->e:I

    .line 273
    .line 274
    iput v5, v2, Lob/g;->h:I

    .line 275
    .line 276
    invoke-virtual {v11, v2, v8, v10}, Lob/e;->d(Lgi/c;Ljava/lang/String;[B)Ljava/io/Serializable;

    .line 277
    .line 278
    .line 279
    move-result-object v1

    .line 280
    if-ne v1, v3, :cond_9

    .line 281
    .line 282
    :goto_6
    return-object v3

    .line 283
    :cond_9
    :goto_7
    check-cast v1, [B

    .line 284
    .line 285
    if-eqz v1, :cond_d

    .line 286
    .line 287
    iget-object v12, v11, Lob/e;->a:Lcom/apple/android/music/foothill/impl/e;

    .line 288
    .line 289
    if-eqz v4, :cond_a

    .line 290
    .line 291
    move v13, v6

    .line 292
    goto :goto_8

    .line 293
    :cond_a
    move v13, v9

    .line 294
    :goto_8
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 295
    .line 296
    .line 297
    new-instance v18, Lorg/bytedeco/javacpp/BytePointer;

    .line 298
    .line 299
    invoke-direct/range {v18 .. v18}, Lorg/bytedeco/javacpp/BytePointer;-><init>()V

    .line 300
    .line 301
    .line 302
    new-instance v14, Lorg/bytedeco/javacpp/IntPointer;

    .line 303
    .line 304
    filled-new-array {v6}, [I

    .line 305
    .line 306
    .line 307
    move-result-object v15

    .line 308
    invoke-direct {v14, v15}, Lorg/bytedeco/javacpp/IntPointer;-><init>([I)V

    .line 309
    .line 310
    .line 311
    new-instance v15, Lorg/bytedeco/javacpp/IntPointer;

    .line 312
    .line 313
    filled-new-array {v6}, [I

    .line 314
    .line 315
    .line 316
    move-result-object v5

    .line 317
    invoke-direct {v15, v5}, Lorg/bytedeco/javacpp/IntPointer;-><init>([I)V

    .line 318
    .line 319
    .line 320
    sget-object v5, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->Companion:Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;

    .line 321
    .line 322
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 323
    .line 324
    .line 325
    if-eqz v13, :cond_b

    .line 326
    .line 327
    invoke-static {}, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->access$getKFPSAP_STORE_PRIME$cp()I

    .line 328
    .line 329
    .line 330
    move-result v13

    .line 331
    :goto_9
    move-object/from16 v19, v14

    .line 332
    .line 333
    goto :goto_a

    .line 334
    :cond_b
    invoke-static {}, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->access$getKFPSAP_STORE$cp()I

    .line 335
    .line 336
    .line 337
    move-result v13

    .line 338
    goto :goto_9

    .line 339
    :goto_a
    iget-object v14, v12, Lcom/apple/android/music/foothill/impl/e;->c:Lcom/apple/android/music/foothill/javanative/FairPlayHWInfo;

    .line 340
    .line 341
    move-object/from16 v20, v15

    .line 342
    .line 343
    iget-object v15, v12, Lcom/apple/android/music/foothill/impl/e;->b:Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;

    .line 344
    .line 345
    move-object/from16 v21, v7

    .line 346
    .line 347
    array-length v7, v1

    .line 348
    move-object/from16 v16, v1

    .line 349
    .line 350
    move/from16 v17, v7

    .line 351
    .line 352
    move-object v1, v12

    .line 353
    move-object v12, v5

    .line 354
    invoke-virtual/range {v12 .. v20}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlaySAPExchange(ILcom/apple/android/music/foothill/javanative/FairPlayHWInfo;Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;[BILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;Lorg/bytedeco/javacpp/IntPointer;)I

    .line 355
    .line 356
    .line 357
    move-result v5

    .line 358
    move-object/from16 v7, v18

    .line 359
    .line 360
    invoke-static {v5}, LH1/a;->n(I)V

    .line 361
    .line 362
    .line 363
    invoke-virtual/range {v20 .. v20}, Lorg/bytedeco/javacpp/IntPointer;->get()I

    .line 364
    .line 365
    .line 366
    move-result v5

    .line 367
    invoke-static {}, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->access$getKFPSAPComplete$cp()I

    .line 368
    .line 369
    .line 370
    move-result v13

    .line 371
    if-ne v5, v13, :cond_c

    .line 372
    .line 373
    invoke-virtual {v12, v7}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlayDisposeStorage(Lorg/bytedeco/javacpp/Pointer;)I

    .line 374
    .line 375
    .line 376
    iput-boolean v6, v1, Lcom/apple/android/music/foothill/impl/e;->d:Z

    .line 377
    .line 378
    goto :goto_b

    .line 379
    :cond_c
    sget-object v0, LR8/a;->UnexpectedState:LR8/a;

    .line 380
    .line 381
    invoke-virtual/range {v20 .. v20}, Lorg/bytedeco/javacpp/IntPointer;->get()I

    .line 382
    .line 383
    .line 384
    move-result v1

    .line 385
    new-instance v2, Ljava/lang/StringBuilder;

    .line 386
    .line 387
    const-string v3, "Must be complete, but instead is "

    .line 388
    .line 389
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 390
    .line 391
    .line 392
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 393
    .line 394
    .line 395
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 396
    .line 397
    .line 398
    move-result-object v1

    .line 399
    invoke-static {v0, v1}, LH1/a;->m(LR8/a;Ljava/lang/String;)V

    .line 400
    .line 401
    .line 402
    throw v21

    .line 403
    :cond_d
    move-object/from16 v21, v7

    .line 404
    .line 405
    :goto_b
    const/4 v1, 0x5

    .line 406
    if-le v0, v1, :cond_e

    .line 407
    .line 408
    iget-object v0, v11, Lob/e;->c:Ljava/lang/String;

    .line 409
    .line 410
    goto :goto_c

    .line 411
    :cond_e
    add-int/lit8 v0, v0, 0x1

    .line 412
    .line 413
    move-object/from16 v7, v21

    .line 414
    .line 415
    const/4 v5, 0x3

    .line 416
    goto/16 :goto_5

    .line 417
    .line 418
    :cond_f
    :goto_c
    iget-object v0, v11, Lob/e;->a:Lcom/apple/android/music/foothill/impl/e;

    .line 419
    .line 420
    iget-boolean v0, v0, Lcom/apple/android/music/foothill/impl/e;->d:Z

    .line 421
    .line 422
    if-eqz v0, :cond_10

    .line 423
    .line 424
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 425
    .line 426
    return-object v0

    .line 427
    :cond_10
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 428
    .line 429
    return-object v0

    .line 430
    :cond_11
    move-object/from16 v21, v7

    .line 431
    .line 432
    sget-object v0, LR8/a;->UnexpectedState:LR8/a;

    .line 433
    .line 434
    invoke-virtual/range {v18 .. v18}, Lorg/bytedeco/javacpp/IntPointer;->get()I

    .line 435
    .line 436
    .line 437
    move-result v1

    .line 438
    new-instance v2, Ljava/lang/StringBuilder;

    .line 439
    .line 440
    const-string v3, "Must be negotiating, but instead is "

    .line 441
    .line 442
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 443
    .line 444
    .line 445
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 446
    .line 447
    .line 448
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 449
    .line 450
    .line 451
    move-result-object v1

    .line 452
    invoke-static {v0, v1}, LH1/a;->m(LR8/a;Ljava/lang/String;)V

    .line 453
    .line 454
    .line 455
    throw v21

    .line 456
    :cond_12
    iget-object v0, v4, Lob/e;->c:Ljava/lang/String;

    .line 457
    .line 458
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 459
    .line 460
    return-object v0
.end method

.method public final c(Ljava/lang/String;Lgi/c;)Ljava/io/Serializable;
    .locals 5

    .line 1
    instance-of v0, p2, Lob/h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lob/h;

    .line 7
    .line 8
    iget v1, v0, Lob/h;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lob/h;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lob/h;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lob/h;-><init>(Lob/e;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lob/h;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lob/h;->d:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x0

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    if-ne v2, v3, :cond_1

    .line 36
    .line 37
    iget-object p0, v0, Lob/h;->a:Lob/e;

    .line 38
    .line 39
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    :try_start_0
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 55
    .line 56
    .line 57
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 58
    goto :goto_1

    .line 59
    :catch_0
    move-object p1, v4

    .line 60
    :goto_1
    if-nez p1, :cond_3

    .line 61
    .line 62
    return-object v4

    .line 63
    :cond_3
    new-instance p2, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 64
    .line 65
    invoke-direct {p2}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;-><init>()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p2, p1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->setUri(Landroid/net/Uri;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->build()Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    sget-object p2, Lsb/d;->a:Lsb/d$b;

    .line 77
    .line 78
    invoke-static {}, Lsb/d$a;->a()Lsb/c;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    iput-object p0, v0, Lob/h;->a:Lob/e;

    .line 83
    .line 84
    iput v3, v0, Lob/h;->d:I

    .line 85
    .line 86
    invoke-interface {p2, p1, v0}, Lsb/c;->a(Lcom/apple/android/music/storeapi/modelprivate/Request;Lgi/c;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    if-ne p2, v1, :cond_4

    .line 91
    .line 92
    return-object v1

    .line 93
    :cond_4
    :goto_2
    check-cast p2, Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 94
    .line 95
    new-instance p1, Ljava/io/ByteArrayInputStream;

    .line 96
    .line 97
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getBody()[B

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    invoke-direct {p1, p2}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 102
    .line 103
    .line 104
    invoke-static {p1}, Lcom/apple/android/music/storeapi/bplist/h;->a(Ljava/io/InputStream;)Lcom/apple/android/music/storeapi/bplist/a;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    iget-object p2, p1, Lcom/apple/android/music/storeapi/bplist/a;->a:Ljava/util/ArrayList;

    .line 109
    .line 110
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 111
    .line 112
    .line 113
    move-result p2

    .line 114
    if-lez p2, :cond_7

    .line 115
    .line 116
    iget-object p1, p1, Lcom/apple/android/music/storeapi/bplist/a;->a:Ljava/util/ArrayList;

    .line 117
    .line 118
    const/4 p2, 0x0

    .line 119
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    instance-of v0, v0, Ljava/util/Map;

    .line 124
    .line 125
    if-eqz v0, :cond_7

    .line 126
    .line 127
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    instance-of p2, p1, Ljava/util/Map;

    .line 132
    .line 133
    if-eqz p2, :cond_5

    .line 134
    .line 135
    check-cast p1, Ljava/util/Map;

    .line 136
    .line 137
    goto :goto_3

    .line 138
    :cond_5
    move-object p1, v4

    .line 139
    :goto_3
    if-eqz p1, :cond_7

    .line 140
    .line 141
    const-string p2, "sign-sap-setup-cert"

    .line 142
    .line 143
    invoke-interface {p1, p2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    if-eqz v0, :cond_7

    .line 148
    .line 149
    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    instance-of p2, p1, [B

    .line 154
    .line 155
    if-eqz p2, :cond_6

    .line 156
    .line 157
    check-cast p1, [B

    .line 158
    .line 159
    goto :goto_4

    .line 160
    :cond_6
    move-object p1, v4

    .line 161
    :goto_4
    if-eqz p1, :cond_7

    .line 162
    .line 163
    return-object p1

    .line 164
    :cond_7
    iget-object p0, p0, Lob/e;->c:Ljava/lang/String;

    .line 165
    .line 166
    return-object v4
.end method

.method public final d(Lgi/c;Ljava/lang/String;[B)Ljava/io/Serializable;
    .locals 5

    .line 1
    instance-of v0, p1, Lob/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lob/i;

    .line 7
    .line 8
    iget v1, v0, Lob/i;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lob/i;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lob/i;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lob/i;-><init>(Lob/e;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lob/i;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lob/i;->c:I

    .line 30
    .line 31
    const-string v2, "sign-sap-setup-buffer"

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    const/4 v4, 0x0

    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    if-ne v1, v3, :cond_1

    .line 38
    .line 39
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    :try_start_0
    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 55
    .line 56
    .line 57
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 58
    goto :goto_1

    .line 59
    :catch_0
    move-object p0, v4

    .line 60
    :goto_1
    if-nez p0, :cond_3

    .line 61
    .line 62
    goto/16 :goto_4

    .line 63
    .line 64
    :cond_3
    new-instance p2, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 65
    .line 66
    invoke-direct {p2}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;-><init>()V

    .line 67
    .line 68
    .line 69
    sget-object v1, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 70
    .line 71
    invoke-virtual {p2, v1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->setMethod(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    invoke-virtual {p2, p0}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->setUri(Landroid/net/Uri;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    const-string p2, "Content-Type"

    .line 80
    .line 81
    const-string v1, "application/x-www-form-urlencoded"

    .line 82
    .line 83
    invoke-virtual {p0, p2, v1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->addHeader(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->build()Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    new-instance p2, Lcom/apple/android/music/storeapi/bplist/a;

    .line 92
    .line 93
    invoke-direct {p2}, Lcom/apple/android/music/storeapi/bplist/a;-><init>()V

    .line 94
    .line 95
    .line 96
    new-instance v1, Lkotlin/Pair;

    .line 97
    .line 98
    invoke-direct {v1, v2, p3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    invoke-static {v1}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 102
    .line 103
    .line 104
    move-result-object p3

    .line 105
    invoke-virtual {p2, p3}, Lcom/apple/android/music/storeapi/bplist/a;->a(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    invoke-static {p2}, Lcom/apple/android/music/storeapi/bplist/i;->a(Lcom/apple/android/music/storeapi/bplist/a;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    const-string p3, "serialize(...)"

    .line 113
    .line 114
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    sget-object p3, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 118
    .line 119
    invoke-virtual {p2, p3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 120
    .line 121
    .line 122
    move-result-object p2

    .line 123
    const-string p3, "getBytes(...)"

    .line 124
    .line 125
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0, p2}, Lcom/apple/android/music/storeapi/modelprivate/Request;->setBody([B)V

    .line 129
    .line 130
    .line 131
    sget-object p2, Lsb/d;->a:Lsb/d$b;

    .line 132
    .line 133
    invoke-static {}, Lsb/d$a;->a()Lsb/c;

    .line 134
    .line 135
    .line 136
    move-result-object p2

    .line 137
    iput v3, v0, Lob/i;->c:I

    .line 138
    .line 139
    invoke-interface {p2, p0, v0}, Lsb/c;->a(Lcom/apple/android/music/storeapi/modelprivate/Request;Lgi/c;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    if-ne p0, p1, :cond_4

    .line 144
    .line 145
    return-object p1

    .line 146
    :cond_4
    :goto_2
    check-cast p0, Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 147
    .line 148
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getBody()[B

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    array-length p1, p1

    .line 153
    if-nez p1, :cond_5

    .line 154
    .line 155
    goto :goto_4

    .line 156
    :cond_5
    new-instance p1, Ljava/io/ByteArrayInputStream;

    .line 157
    .line 158
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getBody()[B

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    invoke-direct {p1, p0}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 163
    .line 164
    .line 165
    invoke-static {p1}, Lcom/apple/android/music/storeapi/bplist/h;->a(Ljava/io/InputStream;)Lcom/apple/android/music/storeapi/bplist/a;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    iget-object p1, p0, Lcom/apple/android/music/storeapi/bplist/a;->a:Ljava/util/ArrayList;

    .line 170
    .line 171
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 172
    .line 173
    .line 174
    move-result p1

    .line 175
    if-lez p1, :cond_7

    .line 176
    .line 177
    iget-object p0, p0, Lcom/apple/android/music/storeapi/bplist/a;->a:Ljava/util/ArrayList;

    .line 178
    .line 179
    const/4 p1, 0x0

    .line 180
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object p2

    .line 184
    instance-of p2, p2, Ljava/util/Map;

    .line 185
    .line 186
    if-eqz p2, :cond_7

    .line 187
    .line 188
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    instance-of p1, p0, Ljava/util/Map;

    .line 193
    .line 194
    if-eqz p1, :cond_6

    .line 195
    .line 196
    check-cast p0, Ljava/util/Map;

    .line 197
    .line 198
    goto :goto_3

    .line 199
    :cond_6
    move-object p0, v4

    .line 200
    :goto_3
    if-eqz p0, :cond_7

    .line 201
    .line 202
    invoke-interface {p0, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result p1

    .line 206
    if-eqz p1, :cond_7

    .line 207
    .line 208
    invoke-interface {p0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    instance-of p1, p0, [B

    .line 213
    .line 214
    if-eqz p1, :cond_7

    .line 215
    .line 216
    move-object v4, p0

    .line 217
    check-cast v4, [B

    .line 218
    .line 219
    :cond_7
    :goto_4
    return-object v4
.end method

.method public final e(Lob/e$a;[BLgi/c;)Ljava/io/Serializable;
    .locals 12

    .line 1
    instance-of v0, p3, Lob/j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lob/j;

    .line 7
    .line 8
    iget v1, v0, Lob/j;->f:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lob/j;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lob/j;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lob/j;-><init>(Lob/e;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lob/j;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lob/j;->f:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x2

    .line 33
    if-eqz v2, :cond_4

    .line 34
    .line 35
    if-eq v2, v3, :cond_2

    .line 36
    .line 37
    if-ne v2, v4, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, Lob/j;->a:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p0, [B

    .line 42
    .line 43
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    return-object p0

    .line 47
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    .line 51
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p0

    .line 55
    :cond_2
    iget-object p2, v0, Lob/j;->c:[B

    .line 56
    .line 57
    iget-object p1, v0, Lob/j;->b:Lob/e$a;

    .line 58
    .line 59
    iget-object p0, v0, Lob/j;->a:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast p0, Lob/e;

    .line 62
    .line 63
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    :cond_3
    move-object v8, p2

    .line 67
    goto :goto_1

    .line 68
    :cond_4
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    iput-object p0, v0, Lob/j;->a:Ljava/lang/Object;

    .line 72
    .line 73
    iput-object p1, v0, Lob/j;->b:Lob/e$a;

    .line 74
    .line 75
    iput-object p2, v0, Lob/j;->c:[B

    .line 76
    .line 77
    iput v3, v0, Lob/j;->f:I

    .line 78
    .line 79
    invoke-virtual {p0, v0}, Lob/e;->a(Lgi/c;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p3

    .line 83
    if-ne p3, v1, :cond_3

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :goto_1
    iget-object p2, p0, Lob/e;->a:Lcom/apple/android/music/foothill/impl/e;

    .line 87
    .line 88
    invoke-virtual {p1}, Lob/e$a;->a()I

    .line 89
    .line 90
    .line 91
    move-result v7

    .line 92
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 93
    .line 94
    .line 95
    const-string p1, "data"

    .line 96
    .line 97
    invoke-static {v8, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    new-instance v10, Lorg/bytedeco/javacpp/BytePointer;

    .line 101
    .line 102
    invoke-direct {v10}, Lorg/bytedeco/javacpp/BytePointer;-><init>()V

    .line 103
    .line 104
    .line 105
    new-instance v11, Lorg/bytedeco/javacpp/IntPointer;

    .line 106
    .line 107
    filled-new-array {v3}, [I

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    invoke-direct {v11, p1}, Lorg/bytedeco/javacpp/IntPointer;-><init>([I)V

    .line 112
    .line 113
    .line 114
    sget-object v5, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->Companion:Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;

    .line 115
    .line 116
    iget-object v6, p2, Lcom/apple/android/music/foothill/impl/e;->b:Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;

    .line 117
    .line 118
    array-length v9, v8

    .line 119
    invoke-virtual/range {v5 .. v11}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlaySAPPrimeForAction(Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;I[BILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I

    .line 120
    .line 121
    .line 122
    move-result p1

    .line 123
    invoke-static {p1}, LH1/a;->n(I)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v11}, Lorg/bytedeco/javacpp/IntPointer;->get()I

    .line 127
    .line 128
    .line 129
    move-result p1

    .line 130
    int-to-long p1, p1

    .line 131
    invoke-static {v10, p1, p2}, LPb/e;->f(Lorg/bytedeco/javacpp/BytePointer;J)[B

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    array-length p2, p1

    .line 136
    if-nez p2, :cond_5

    .line 137
    .line 138
    iput-object p1, v0, Lob/j;->a:Ljava/lang/Object;

    .line 139
    .line 140
    const/4 p2, 0x0

    .line 141
    iput-object p2, v0, Lob/j;->b:Lob/e$a;

    .line 142
    .line 143
    iput-object p2, v0, Lob/j;->c:[B

    .line 144
    .line 145
    iput v4, v0, Lob/j;->f:I

    .line 146
    .line 147
    invoke-virtual {p0, v0}, Lob/e;->f(Lgi/c;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    if-ne p0, v1, :cond_5

    .line 152
    .line 153
    :goto_2
    return-object v1

    .line 154
    :cond_5
    return-object p1
.end method

.method public final f(Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p1, Lob/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lob/k;

    .line 7
    .line 8
    iget v1, v0, Lob/k;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lob/k;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lob/k;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lob/k;-><init>(Lob/e;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lob/k;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lob/k;->e:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lob/k;->b:LZj/c;

    .line 37
    .line 38
    iget-object v0, v0, Lob/k;->a:Lob/e;

    .line 39
    .line 40
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    move-object p1, p0

    .line 44
    move-object p0, v0

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iput-object p0, v0, Lob/k;->a:Lob/e;

    .line 58
    .line 59
    sget-object p1, Lob/e;->d:LZj/c;

    .line 60
    .line 61
    iput-object p1, v0, Lob/k;->b:LZj/c;

    .line 62
    .line 63
    iput v3, v0, Lob/k;->e:I

    .line 64
    .line 65
    invoke-virtual {p1, v0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    if-ne v0, v1, :cond_3

    .line 70
    .line 71
    return-object v1

    .line 72
    :cond_3
    :goto_1
    const/4 v0, 0x0

    .line 73
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 74
    .line 75
    .line 76
    :try_start_1
    iget-object p0, p0, Lob/e;->a:Lcom/apple/android/music/foothill/impl/e;

    .line 77
    .line 78
    iget-object v1, p0, Lcom/apple/android/music/foothill/impl/e;->b:Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;

    .line 79
    .line 80
    if-eqz v1, :cond_4

    .line 81
    .line 82
    sget-object v2, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->Companion:Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;

    .line 83
    .line 84
    invoke-virtual {v2, v1}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlaySAPTeardown(Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;)I

    .line 85
    .line 86
    .line 87
    :cond_4
    const/4 v1, 0x0

    .line 88
    iput-boolean v1, p0, Lcom/apple/android/music/foothill/impl/e;->d:Z

    .line 89
    .line 90
    iget-object v1, p0, Lcom/apple/android/music/foothill/impl/e;->c:Lcom/apple/android/music/foothill/javanative/FairPlayHWInfo;

    .line 91
    .line 92
    if-eqz v1, :cond_5

    .line 93
    .line 94
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 95
    .line 96
    .line 97
    :cond_5
    iput-object v0, p0, Lcom/apple/android/music/foothill/impl/e;->c:Lcom/apple/android/music/foothill/javanative/FairPlayHWInfo;

    .line 98
    .line 99
    iget-object v1, p0, Lcom/apple/android/music/foothill/impl/e;->b:Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;

    .line 100
    .line 101
    if-eqz v1, :cond_6

    .line 102
    .line 103
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 104
    .line 105
    .line 106
    :cond_6
    iput-object v0, p0, Lcom/apple/android/music/foothill/impl/e;->b:Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;

    .line 107
    .line 108
    invoke-virtual {p0}, Lcom/apple/android/music/foothill/impl/e;->f()V
    :try_end_1
    .catch LR8/b; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 109
    .line 110
    .line 111
    :catch_0
    :try_start_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 112
    .line 113
    invoke-interface {p1, v0}, LZj/a;->b(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 117
    .line 118
    return-object p0

    .line 119
    :catchall_0
    move-exception p0

    .line 120
    invoke-interface {p1, v0}, LZj/a;->b(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    throw p0
.end method

.method public final g([BLgi/c;)Ljava/io/Serializable;
    .locals 5

    .line 1
    instance-of v0, p2, Lob/l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lob/l;

    .line 7
    .line 8
    iget v1, v0, Lob/l;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lob/l;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lob/l;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lob/l;-><init>(Lob/e;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lob/l;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lob/l;->e:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, Lob/l;->a:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p0, [B

    .line 42
    .line 43
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    return-object p0

    .line 47
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    .line 51
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p0

    .line 55
    :cond_2
    iget-object p1, v0, Lob/l;->b:[B

    .line 56
    .line 57
    iget-object p0, v0, Lob/l;->a:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast p0, Lob/e;

    .line 60
    .line 61
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    iput-object p0, v0, Lob/l;->a:Ljava/lang/Object;

    .line 69
    .line 70
    iput-object p1, v0, Lob/l;->b:[B

    .line 71
    .line 72
    iput v4, v0, Lob/l;->e:I

    .line 73
    .line 74
    invoke-virtual {p0, v0}, Lob/e;->a(Lgi/c;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    if-ne p2, v1, :cond_4

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_4
    :goto_1
    iget-object p2, p0, Lob/e;->a:Lcom/apple/android/music/foothill/impl/e;

    .line 82
    .line 83
    invoke-virtual {p2, p1}, Lcom/apple/android/music/foothill/impl/e;->i([B)[B

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    array-length p2, p1

    .line 88
    if-nez p2, :cond_5

    .line 89
    .line 90
    iput-object p1, v0, Lob/l;->a:Ljava/lang/Object;

    .line 91
    .line 92
    const/4 p2, 0x0

    .line 93
    iput-object p2, v0, Lob/l;->b:[B

    .line 94
    .line 95
    iput v3, v0, Lob/l;->e:I

    .line 96
    .line 97
    invoke-virtual {p0, v0}, Lob/e;->f(Lgi/c;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    if-ne p0, v1, :cond_5

    .line 102
    .line 103
    :goto_2
    return-object v1

    .line 104
    :cond_5
    return-object p1
.end method
