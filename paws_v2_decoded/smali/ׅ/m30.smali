.class public abstract Lׅ/m30;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/j3;


# static fields
.field public static K:Ljava/lang/ref/WeakReference;

.field public static К:Z

.field public static у:Ljava/io/File;


# instance fields
.field public final A:Lׅ/y10;

.field public final B:Ljava/lang/String;

.field public final X:Ljava/util/ArrayList;

.field public final x:Ljava/io/File;

.field public y:Lׅ/l30;

.field public А:I

.field public final Х:Ljava/lang/Object;

.field public х:I


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/m30;->B:Ljava/lang/String;

    .line 5
    .line 6
    new-instance v0, Lׅ/y10;

    .line 7
    .line 8
    invoke-direct {v0}, Lׅ/y10;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lׅ/m30;->A:Lׅ/y10;

    .line 12
    .line 13
    new-instance v0, Ljava/lang/Object;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lׅ/m30;->Х:Ljava/lang/Object;

    .line 19
    .line 20
    new-instance v0, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 26
    .line 27
    iget-object v0, p0, Lׅ/m30;->x:Ljava/io/File;

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    sget-object v0, Lׅ/m30;->у:Ljava/io/File;

    .line 33
    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    new-instance v2, Ljava/io/File;

    .line 37
    .line 38
    invoke-direct {v2, v0, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    move-object v0, v2

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    move-object v0, v1

    .line 44
    :cond_1
    :goto_0
    iput-object v0, p0, Lׅ/m30;->x:Ljava/io/File;

    .line 45
    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    new-instance v1, Lׅ/l30;

    .line 49
    .line 50
    invoke-direct {v1, v0}, Lׅ/l30;-><init>(Ljava/io/File;)V

    .line 51
    .line 52
    .line 53
    iget p1, v1, Lׅ/l30;->x:I

    .line 54
    .line 55
    iput p1, p0, Lׅ/m30;->А:I

    .line 56
    .line 57
    :cond_2
    iput-object v1, p0, Lׅ/m30;->y:Lׅ/l30;

    .line 58
    .line 59
    return-void
.end method

.method public static O(Lׅ/m30;Ljava/lang/String;)Lׅ/fi0;
    .locals 3

    .line 1
    new-instance v0, Lׅ/fi0;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/m30;->A:Lׅ/y10;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/m30;->y:Lׅ/l30;

    .line 6
    .line 7
    invoke-direct {v0, p1, v1, v2}, Lׅ/fi0;-><init>(Ljava/lang/String;Lׅ/y10;Lׅ/l30;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public static o(Lׅ/m30;Ljava/lang/String;)Lׅ/di0;
    .locals 3

    .line 1
    new-instance v0, Lׅ/di0;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/m30;->A:Lׅ/y10;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/m30;->y:Lׅ/l30;

    .line 6
    .line 7
    invoke-direct {v0, p1, v1, v2}, Lׅ/di0;-><init>(Ljava/lang/String;Lׅ/y10;Lׅ/l30;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public static у(Lׅ/kq;Ljava/lang/String;)Lׅ/ai0;
    .locals 3

    .line 1
    new-instance v0, Lׅ/ai0;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/m30;->A:Lׅ/y10;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/m30;->y:Lׅ/l30;

    .line 6
    .line 7
    invoke-direct {v0, p1, v1, v2}, Lׅ/ai0;-><init>(Ljava/lang/String;Lׅ/y10;Lׅ/l30;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-object v0
.end method


# virtual methods
.method public final A()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, v0}, Lׅ/m30;->С(ZZ)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    return v0
.end method

.method public final C(Landroid/content/Context;Ljava/lang/String;)Lkotlin/Pair;
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object p2, p0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    :cond_0
    :goto_0
    if-ge v2, v1, :cond_5

    .line 14
    .line 15
    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    add-int/lit8 v2, v2, 0x1

    .line 20
    .line 21
    check-cast v3, Lׅ/ce;

    .line 22
    .line 23
    instance-of v4, v3, Lׅ/ei0;

    .line 24
    .line 25
    if-eqz v4, :cond_0

    .line 26
    .line 27
    :try_start_0
    instance-of v4, v3, Lׅ/zf0;

    .line 28
    .line 29
    if-eqz v4, :cond_1

    .line 30
    .line 31
    move-object v4, v3

    .line 32
    check-cast v4, Lׅ/zf0;

    .line 33
    .line 34
    move-object v5, v3

    .line 35
    check-cast v5, Lׅ/ei0;

    .line 36
    .line 37
    invoke-interface {v5}, Lׅ/ei0;->getKey()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    move-object v6, v3

    .line 42
    check-cast v6, Lׅ/zf0;

    .line 43
    .line 44
    iget v6, v6, Lׅ/zf0;->B:I

    .line 45
    .line 46
    invoke-interface {p1, v5, v6}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    invoke-virtual {v4, v5}, Lׅ/zf0;->у(I)V

    .line 51
    .line 52
    .line 53
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :catchall_0
    move-exception v4

    .line 57
    goto :goto_2

    .line 58
    :cond_1
    instance-of v4, v3, Lׅ/hh;

    .line 59
    .line 60
    if-eqz v4, :cond_2

    .line 61
    .line 62
    move-object v4, v3

    .line 63
    check-cast v4, Lׅ/hh;

    .line 64
    .line 65
    move-object v5, v3

    .line 66
    check-cast v5, Lׅ/ei0;

    .line 67
    .line 68
    invoke-interface {v5}, Lׅ/ei0;->getKey()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    move-object v6, v3

    .line 73
    check-cast v6, Lׅ/hh;

    .line 74
    .line 75
    iget-boolean v6, v6, Lׅ/hh;->B:Z

    .line 76
    .line 77
    invoke-interface {p1, v5, v6}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 78
    .line 79
    .line 80
    move-result v5

    .line 81
    invoke-virtual {v4, v5}, Lׅ/hh;->у(Z)V

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_2
    instance-of v4, v3, Lׅ/gn0;

    .line 86
    .line 87
    if-eqz v4, :cond_3

    .line 88
    .line 89
    move-object v4, v3

    .line 90
    check-cast v4, Lׅ/gn0;

    .line 91
    .line 92
    move-object v5, v3

    .line 93
    check-cast v5, Lׅ/ei0;

    .line 94
    .line 95
    invoke-interface {v5}, Lׅ/ei0;->getKey()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    const-wide/16 v6, 0x0

    .line 100
    .line 101
    invoke-interface {p1, v5, v6, v7}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 102
    .line 103
    .line 104
    move-result-wide v5

    .line 105
    invoke-virtual {v4, v5, v6}, Lׅ/gn0;->у(J)V

    .line 106
    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_3
    instance-of v4, v3, Lׅ/i40;

    .line 110
    .line 111
    if-eqz v4, :cond_4

    .line 112
    .line 113
    move-object v4, v3

    .line 114
    check-cast v4, Lׅ/i40;

    .line 115
    .line 116
    move-object v5, v3

    .line 117
    check-cast v5, Lׅ/ei0;

    .line 118
    .line 119
    invoke-interface {v5}, Lׅ/ei0;->getKey()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    move-object v6, v3

    .line 124
    check-cast v6, Lׅ/i40;

    .line 125
    .line 126
    iget v6, v6, Lׅ/i40;->B:F

    .line 127
    .line 128
    invoke-interface {p1, v5, v6}, Landroid/content/SharedPreferences;->getFloat(Ljava/lang/String;F)F

    .line 129
    .line 130
    .line 131
    move-result v5

    .line 132
    invoke-virtual {v4, v5}, Lׅ/i40;->у(F)V

    .line 133
    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_4
    instance-of v4, v3, Lׅ/zx1;

    .line 137
    .line 138
    if-eqz v4, :cond_0

    .line 139
    .line 140
    move-object v4, v3

    .line 141
    check-cast v4, Lׅ/zx1;

    .line 142
    .line 143
    move-object v5, v3

    .line 144
    check-cast v5, Lׅ/ei0;

    .line 145
    .line 146
    invoke-interface {v5}, Lׅ/ei0;->getKey()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v5

    .line 150
    move-object v6, v3

    .line 151
    check-cast v6, Lׅ/zx1;

    .line 152
    .line 153
    iget-object v6, v6, Lׅ/zx1;->B:Ljava/lang/String;

    .line 154
    .line 155
    invoke-interface {p1, v5, v6}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    invoke-virtual {v4, v5}, Lׅ/zx1;->у(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 160
    .line 161
    .line 162
    goto :goto_1

    .line 163
    :goto_2
    new-instance v5, Ljava/lang/StringBuilder;

    .line 164
    .line 165
    const-string v6, "pref="

    .line 166
    .line 167
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v3

    .line 177
    const-string v5, "FastStaticPrefs"

    .line 178
    .line 179
    invoke-static {v5, v3, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 180
    .line 181
    .line 182
    goto/16 :goto_0

    .line 183
    .line 184
    :cond_5
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 185
    .line 186
    .line 187
    move-result-object p2

    .line 188
    new-instance v0, Lkotlin/Pair;

    .line 189
    .line 190
    invoke-direct {v0, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    return-object v0
.end method

.method public final H()Ljava/util/LinkedHashMap;
    .locals 5

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lkotlin/collections/CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1;

    .line 9
    .line 10
    invoke-direct {v0, v1}, Lkotlin/collections/CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1;-><init>(Ljava/lang/Iterable;)V

    .line 11
    .line 12
    .line 13
    new-instance v1, Lׅ/x9;

    .line 14
    .line 15
    const/16 v2, 0xb

    .line 16
    .line 17
    invoke-direct {v1, v2}, Lׅ/x9;-><init>(I)V

    .line 18
    .line 19
    .line 20
    new-instance v2, Lkotlin/sequences/FilteringSequence;

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    invoke-direct {v2, v0, v1, v3}, Lkotlin/sequences/FilteringSequence;-><init>(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;I)V

    .line 24
    .line 25
    .line 26
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 27
    .line 28
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 29
    .line 30
    .line 31
    new-instance v1, Lkotlin/sequences/FilteringSequence$iterator$1;

    .line 32
    .line 33
    invoke-direct {v1, v2}, Lkotlin/sequences/FilteringSequence$iterator$1;-><init>(Lkotlin/sequences/FilteringSequence;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    invoke-virtual {v1}, Lkotlin/sequences/FilteringSequence$iterator$1;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_0

    .line 41
    .line 42
    invoke-virtual {v1}, Lkotlin/sequences/FilteringSequence$iterator$1;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    move-object v3, v2

    .line 47
    check-cast v3, Lׅ/ce;

    .line 48
    .line 49
    const-string v4, "null cannot be cast to non-null type com.maxmpz.preference.fastprefs.KeyedPref"

    .line 50
    .line 51
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    check-cast v3, Lׅ/ei0;

    .line 55
    .line 56
    invoke-interface {v3}, Lׅ/ei0;->getKey()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    return-object v0
.end method

.method public final K()Lׅ/gh;
    .locals 4

    .line 1
    new-instance v0, Lׅ/gh;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/m30;->y:Lׅ/l30;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    iget-object v3, p0, Lׅ/m30;->A:Lׅ/y10;

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lׅ/hh;-><init>(Lׅ/y10;Lׅ/l30;Z)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public final P()Lׅ/fn0;
    .locals 3

    .line 1
    new-instance v0, Lׅ/fn0;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/m30;->A:Lׅ/y10;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/m30;->y:Lׅ/l30;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lׅ/gn0;-><init>(Lׅ/y10;Lׅ/l30;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final X(Ljava/lang/String;Z)Lׅ/zh0;
    .locals 3

    .line 1
    new-instance v0, Lׅ/zh0;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/m30;->A:Lׅ/y10;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/m30;->y:Lׅ/l30;

    .line 6
    .line 7
    invoke-direct {v0, p1, v1, v2, p2}, Lׅ/zh0;-><init>(Ljava/lang/String;Lׅ/y10;Lׅ/l30;Z)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final a(Ljava/lang/String;F)Lׅ/ot1;
    .locals 3

    .line 1
    new-instance v0, Lׅ/ot1;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/m30;->A:Lׅ/y10;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/m30;->y:Lׅ/l30;

    .line 6
    .line 7
    invoke-direct {v0, p1, v1, v2, p2}, Lׅ/ot1;-><init>(Ljava/lang/String;Lׅ/y10;Lׅ/l30;F)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final b(ILjava/lang/String;)Lׅ/pt1;
    .locals 3

    .line 1
    new-instance v0, Lׅ/pt1;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/m30;->A:Lׅ/y10;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/m30;->y:Lׅ/l30;

    .line 6
    .line 7
    invoke-direct {v0, p2, v1, v2, p1}, Lׅ/pt1;-><init>(Ljava/lang/String;Lׅ/y10;Lׅ/l30;I)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final c(Z)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lׅ/a12;->B:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 4
    .line 5
    new-instance v0, Lׅ/k30;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, p0, v1}, Lׅ/k30;-><init>(Lׅ/m30;I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, v0}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    sget-object p1, Lׅ/a12;->B:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 16
    .line 17
    new-instance v0, Lׅ/k30;

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-direct {v0, p0, v1}, Lׅ/k30;-><init>(Lׅ/m30;I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v0}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final d(Ljava/lang/String;Ljava/lang/String;)Lׅ/st1;
    .locals 3

    .line 1
    new-instance v0, Lׅ/st1;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/m30;->A:Lׅ/y10;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/m30;->y:Lׅ/l30;

    .line 6
    .line 7
    invoke-direct {v0, p1, v1, v2, p2}, Lׅ/st1;-><init>(Ljava/lang/String;Lׅ/y10;Lׅ/l30;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final p(I)Lׅ/yf0;
    .locals 3

    .line 1
    new-instance v0, Lׅ/yf0;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/m30;->A:Lׅ/y10;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/m30;->y:Lׅ/l30;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p1}, Lׅ/zf0;-><init>(Lׅ/y10;Lׅ/l30;I)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v0, " name="

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lׅ/m30;->B:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v0, " file="

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lׅ/m30;->x:Ljava/io/File;

    .line 29
    .line 30
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    return-object v0
.end method

.method public x(I)Lׅ/q71;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public final y()Lׅ/h40;
    .locals 4

    .line 1
    new-instance v0, Lׅ/h40;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/m30;->A:Lׅ/y10;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/m30;->y:Lׅ/l30;

    .line 6
    .line 7
    const/high16 v3, -0x40800000    # -1.0f

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3}, Lׅ/i40;-><init>(Lׅ/y10;Lׅ/l30;F)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final А()Z
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/m30;->A:Lׅ/y10;

    .line 2
    .line 3
    iget v1, v0, Lׅ/y10;->B:I

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    const/4 v4, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    :goto_0
    if-ge v5, v3, :cond_0

    .line 14
    .line 15
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v6

    .line 19
    add-int/lit8 v5, v5, 0x1

    .line 20
    .line 21
    check-cast v6, Lׅ/ce;

    .line 22
    .line 23
    invoke-virtual {v6}, Lׅ/ce;->y()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget v0, v0, Lׅ/y10;->B:I

    .line 28
    .line 29
    if-eq v0, v1, :cond_1

    .line 30
    .line 31
    const/4 v0, 0x1

    .line 32
    return v0

    .line 33
    :cond_1
    return v4
.end method

.method public final К(Z)Ljava/util/LinkedHashMap;
    .locals 6

    .line 1
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/4 v3, 0x0

    .line 13
    :cond_0
    :goto_0
    if-ge v3, v2, :cond_2

    .line 14
    .line 15
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    add-int/lit8 v3, v3, 0x1

    .line 20
    .line 21
    check-cast v4, Lׅ/ce;

    .line 22
    .line 23
    instance-of v5, v4, Lׅ/ei0;

    .line 24
    .line 25
    if-eqz v5, :cond_0

    .line 26
    .line 27
    invoke-virtual {v4}, Lׅ/ce;->x()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    if-nez v5, :cond_1

    .line 32
    .line 33
    if-eqz p1, :cond_0

    .line 34
    .line 35
    :cond_1
    check-cast v4, Lׅ/ei0;

    .line 36
    .line 37
    invoke-interface {v4}, Lׅ/ei0;->getKey()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    invoke-interface {v0, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    return-object v0
.end method

.method public final Н()Lׅ/yf0;
    .locals 4

    .line 1
    new-instance v0, Lׅ/yf0;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/m30;->y:Lׅ/l30;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    iget-object v3, p0, Lׅ/m30;->A:Lׅ/y10;

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lׅ/zf0;-><init>(Lׅ/y10;Lׅ/l30;I)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public final О(ILjava/lang/String;)Lׅ/ci0;
    .locals 3

    .line 1
    new-instance v0, Lׅ/ci0;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/m30;->A:Lׅ/y10;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/m30;->y:Lׅ/l30;

    .line 6
    .line 7
    invoke-direct {v0, p2, v1, v2, p1}, Lׅ/ci0;-><init>(Ljava/lang/String;Lׅ/y10;Lׅ/l30;I)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final Р()Lׅ/ce;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->p(Ljava/util/List;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/ce;

    .line 8
    .line 9
    return-object v0
.end method

.method public final С(ZZ)Z
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v0, "loadingDone not called me="

    .line 4
    .line 5
    sget-object v2, Lׅ/m30;->у:Ljava/io/File;

    .line 6
    .line 7
    iget-object v3, v1, Lׅ/m30;->x:Ljava/io/File;

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    if-eqz v2, :cond_19

    .line 11
    .line 12
    if-nez v3, :cond_0

    .line 13
    .line 14
    goto/16 :goto_b

    .line 15
    .line 16
    :cond_0
    iget-object v5, v1, Lׅ/m30;->Х:Ljava/lang/Object;

    .line 17
    .line 18
    monitor-enter v5

    .line 19
    :try_start_0
    iget-object v6, v1, Lׅ/m30;->A:Lׅ/y10;

    .line 20
    .line 21
    iget v6, v6, Lׅ/y10;->B:I

    .line 22
    .line 23
    if-nez p1, :cond_1

    .line 24
    .line 25
    iget v7, v1, Lׅ/m30;->х:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    .line 27
    if-ne v7, v6, :cond_1

    .line 28
    .line 29
    monitor-exit v5

    .line 30
    return v4

    .line 31
    :catchall_0
    move-exception v0

    .line 32
    goto/16 :goto_a

    .line 33
    .line 34
    :cond_1
    :try_start_1
    iget-object v7, v1, Lׅ/m30;->y:Lׅ/l30;

    .line 35
    .line 36
    if-eqz v7, :cond_3

    .line 37
    .line 38
    iget-object v7, v7, Lׅ/l30;->A:Ljava/nio/MappedByteBuffer;

    .line 39
    .line 40
    if-nez v7, :cond_2

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    new-instance v2, Ljava/lang/AssertionError;

    .line 44
    .line 45
    new-instance v3, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-direct {v2, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    throw v2

    .line 61
    :cond_3
    :goto_0
    new-instance v0, Lׅ/iv0;

    .line 62
    .line 63
    invoke-direct {v0}, Lׅ/iv0;-><init>()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 64
    .line 65
    .line 66
    const v7, -0xa10edcc

    .line 67
    .line 68
    .line 69
    const/4 v8, 0x0

    .line 70
    :try_start_2
    invoke-virtual {v0, v7}, Lׅ/iv0;->A(I)V

    .line 71
    .line 72
    .line 73
    iget v7, v1, Lׅ/m30;->А:I

    .line 74
    .line 75
    invoke-virtual {v0, v7}, Lׅ/iv0;->A(I)V

    .line 76
    .line 77
    .line 78
    iget-object v7, v1, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 79
    .line 80
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 81
    .line 82
    .line 83
    move-result v9

    .line 84
    const/4 v10, 0x0

    .line 85
    :cond_4
    :goto_1
    if-ge v10, v9, :cond_e

    .line 86
    .line 87
    invoke-virtual {v7, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v11

    .line 91
    add-int/lit8 v10, v10, 0x1

    .line 92
    .line 93
    check-cast v11, Lׅ/ce;

    .line 94
    .line 95
    instance-of v12, v11, Lׅ/zf0;

    .line 96
    .line 97
    if-eqz v12, :cond_5

    .line 98
    .line 99
    check-cast v11, Lׅ/zf0;

    .line 100
    .line 101
    iget v11, v11, Lׅ/zf0;->А:I

    .line 102
    .line 103
    invoke-virtual {v0, v11}, Lׅ/iv0;->A(I)V

    .line 104
    .line 105
    .line 106
    goto :goto_1

    .line 107
    :catchall_1
    move-exception v0

    .line 108
    goto/16 :goto_7

    .line 109
    .line 110
    :catch_0
    move-exception v0

    .line 111
    goto/16 :goto_8

    .line 112
    .line 113
    :cond_5
    instance-of v12, v11, Lׅ/hh;

    .line 114
    .line 115
    if-eqz v12, :cond_6

    .line 116
    .line 117
    check-cast v11, Lׅ/hh;

    .line 118
    .line 119
    iget-boolean v11, v11, Lׅ/hh;->А:Z

    .line 120
    .line 121
    invoke-virtual {v0, v11}, Lׅ/iv0;->A(I)V

    .line 122
    .line 123
    .line 124
    goto :goto_1

    .line 125
    :cond_6
    instance-of v12, v11, Lׅ/i40;

    .line 126
    .line 127
    if-eqz v12, :cond_7

    .line 128
    .line 129
    check-cast v11, Lׅ/i40;

    .line 130
    .line 131
    iget v11, v11, Lׅ/i40;->А:F

    .line 132
    .line 133
    invoke-static {v11}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 134
    .line 135
    .line 136
    move-result v11

    .line 137
    invoke-virtual {v0, v11}, Lׅ/iv0;->A(I)V

    .line 138
    .line 139
    .line 140
    goto :goto_1

    .line 141
    :cond_7
    instance-of v12, v11, Lׅ/gn0;

    .line 142
    .line 143
    if-eqz v12, :cond_8

    .line 144
    .line 145
    check-cast v11, Lׅ/gn0;

    .line 146
    .line 147
    iget-wide v11, v11, Lׅ/gn0;->B:J

    .line 148
    .line 149
    invoke-virtual {v0, v11, v12}, Lׅ/iv0;->х(J)V

    .line 150
    .line 151
    .line 152
    goto :goto_1

    .line 153
    :cond_8
    instance-of v12, v11, Lׅ/zx1;

    .line 154
    .line 155
    if-eqz v12, :cond_c

    .line 156
    .line 157
    check-cast v11, Lׅ/zx1;

    .line 158
    .line 159
    iget-object v11, v11, Lׅ/zx1;->А:Ljava/lang/String;

    .line 160
    .line 161
    if-eqz v11, :cond_b

    .line 162
    .line 163
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 164
    .line 165
    .line 166
    move-result v12

    .line 167
    if-lez v12, :cond_a

    .line 168
    .line 169
    sget-object v12, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 170
    .line 171
    invoke-virtual {v11, v12}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 172
    .line 173
    .line 174
    move-result-object v11

    .line 175
    array-length v12, v11

    .line 176
    const/high16 v13, 0x100000

    .line 177
    .line 178
    if-le v12, v13, :cond_9

    .line 179
    .line 180
    const/high16 v12, 0x100000

    .line 181
    .line 182
    :cond_9
    invoke-virtual {v0, v12}, Lׅ/iv0;->A(I)V

    .line 183
    .line 184
    .line 185
    if-lez v12, :cond_4

    .line 186
    .line 187
    invoke-virtual {v0, v11, v12}, Lׅ/iv0;->А([BI)V

    .line 188
    .line 189
    .line 190
    goto :goto_1

    .line 191
    :cond_a
    invoke-virtual {v0, v4}, Lׅ/iv0;->A(I)V

    .line 192
    .line 193
    .line 194
    goto :goto_1

    .line 195
    :cond_b
    const/4 v11, -0x1

    .line 196
    invoke-virtual {v0, v11}, Lׅ/iv0;->A(I)V

    .line 197
    .line 198
    .line 199
    goto :goto_1

    .line 200
    :cond_c
    instance-of v12, v11, Lׅ/wk1;

    .line 201
    .line 202
    if-eqz v12, :cond_d

    .line 203
    .line 204
    check-cast v11, Lׅ/wk1;

    .line 205
    .line 206
    invoke-interface {v11, v0}, Lׅ/wk1;->А(Lׅ/iv0;)V

    .line 207
    .line 208
    .line 209
    goto :goto_1

    .line 210
    :cond_d
    new-instance v0, Ljava/lang/AssertionError;

    .line 211
    .line 212
    invoke-direct {v0, v11}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    throw v0

    .line 216
    :cond_e
    const v7, -0x1000bcdf    # -1.5799966E29f

    .line 217
    .line 218
    .line 219
    invoke-virtual {v0, v7}, Lׅ/iv0;->A(I)V

    .line 220
    .line 221
    .line 222
    sget-boolean v7, Lׅ/m30;->К:Z

    .line 223
    .line 224
    const/4 v9, 0x1

    .line 225
    if-nez v7, :cond_f

    .line 226
    .line 227
    sput-boolean v9, Lׅ/m30;->К:Z

    .line 228
    .line 229
    invoke-virtual {v2}, Ljava/io/File;->mkdirs()Z

    .line 230
    .line 231
    .line 232
    :cond_f
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 233
    .line 234
    .line 235
    move-result v7

    .line 236
    if-nez v7, :cond_10

    .line 237
    .line 238
    if-eqz p2, :cond_10

    .line 239
    .line 240
    const-wide/16 v10, 0x5

    .line 241
    .line 242
    invoke-static {v10, v11}, Landroid/os/SystemClock;->sleep(J)V

    .line 243
    .line 244
    .line 245
    :cond_10
    new-instance v7, Ljava/io/File;

    .line 246
    .line 247
    iget-object v10, v1, Lׅ/m30;->B:Ljava/lang/String;

    .line 248
    .line 249
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 250
    .line 251
    .line 252
    move-result-wide v11

    .line 253
    new-instance v13, Ljava/lang/StringBuilder;

    .line 254
    .line 255
    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 256
    .line 257
    .line 258
    invoke-virtual {v13, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 259
    .line 260
    .line 261
    invoke-virtual {v13, v11, v12}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 262
    .line 263
    .line 264
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v10

    .line 268
    invoke-direct {v7, v2, v10}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 269
    .line 270
    .line 271
    :goto_2
    invoke-virtual {v7}, Ljava/io/File;->createNewFile()Z

    .line 272
    .line 273
    .line 274
    move-result v10

    .line 275
    if-nez v10, :cond_11

    .line 276
    .line 277
    new-instance v7, Ljava/io/File;

    .line 278
    .line 279
    iget-object v10, v1, Lׅ/m30;->B:Ljava/lang/String;

    .line 280
    .line 281
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 282
    .line 283
    .line 284
    move-result-wide v11

    .line 285
    new-instance v13, Ljava/lang/StringBuilder;

    .line 286
    .line 287
    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v13, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 291
    .line 292
    .line 293
    invoke-virtual {v13, v11, v12}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 294
    .line 295
    .line 296
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v10

    .line 300
    invoke-direct {v7, v2, v10}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 301
    .line 302
    .line 303
    goto :goto_2

    .line 304
    :cond_11
    :try_start_3
    new-instance v8, Ljava/io/RandomAccessFile;

    .line 305
    .line 306
    const-string v10, "rw"

    .line 307
    .line 308
    invoke-direct {v8, v7, v10}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_5

    .line 309
    .line 310
    .line 311
    :try_start_4
    invoke-virtual {v8}, Ljava/io/RandomAccessFile;->getChannel()Ljava/nio/channels/FileChannel;

    .line 312
    .line 313
    .line 314
    move-result-object v11
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 315
    if-eqz v11, :cond_13

    .line 316
    .line 317
    :try_start_5
    sget-object v12, Ljava/nio/channels/FileChannel$MapMode;->READ_WRITE:Ljava/nio/channels/FileChannel$MapMode;

    .line 318
    .line 319
    iget v10, v0, Lׅ/iv0;->B:I

    .line 320
    .line 321
    int-to-long v13, v10

    .line 322
    move-wide v15, v13

    .line 323
    const-wide/16 v13, 0x0

    .line 324
    .line 325
    invoke-virtual/range {v11 .. v16}, Ljava/nio/channels/FileChannel;->map(Ljava/nio/channels/FileChannel$MapMode;JJ)Ljava/nio/MappedByteBuffer;

    .line 326
    .line 327
    .line 328
    move-result-object v10

    .line 329
    if-eqz v10, :cond_12

    .line 330
    .line 331
    iget-object v12, v0, Lׅ/iv0;->В:[B

    .line 332
    .line 333
    iget v0, v0, Lׅ/iv0;->B:I

    .line 334
    .line 335
    invoke-virtual {v10, v12, v4, v0}, Ljava/nio/ByteBuffer;->put([BII)Ljava/nio/ByteBuffer;

    .line 336
    .line 337
    .line 338
    invoke-virtual {v10}, Ljava/nio/MappedByteBuffer;->force()Ljava/nio/MappedByteBuffer;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 339
    .line 340
    .line 341
    goto :goto_3

    .line 342
    :catchall_2
    move-exception v0

    .line 343
    move-object v3, v0

    .line 344
    goto :goto_4

    .line 345
    :cond_12
    :goto_3
    :try_start_6
    invoke-interface {v11}, Ljava/io/Closeable;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 346
    .line 347
    .line 348
    goto :goto_5

    .line 349
    :catchall_3
    move-exception v0

    .line 350
    move-object v3, v0

    .line 351
    goto :goto_6

    .line 352
    :goto_4
    :try_start_7
    throw v3
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 353
    :catchall_4
    move-exception v0

    .line 354
    :try_start_8
    invoke-static {v11, v3}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 355
    .line 356
    .line 357
    throw v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 358
    :cond_13
    :goto_5
    :try_start_9
    invoke-virtual {v8}, Ljava/io/RandomAccessFile;->close()V

    .line 359
    .line 360
    .line 361
    invoke-virtual {v7, v3}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    .line 362
    .line 363
    .line 364
    move-result v0

    .line 365
    if-nez v0, :cond_15

    .line 366
    .line 367
    const-string v0, "FastStaticPrefs"

    .line 368
    .line 369
    iget-object v6, v1, Lׅ/m30;->B:Ljava/lang/String;

    .line 370
    .line 371
    new-instance v8, Ljava/lang/StringBuilder;

    .line 372
    .line 373
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 374
    .line 375
    .line 376
    const-string v9, "failed rename prefs.name="

    .line 377
    .line 378
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 379
    .line 380
    .line 381
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 382
    .line 383
    .line 384
    const-string v6, " tmpFile="

    .line 385
    .line 386
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 387
    .line 388
    .line 389
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 390
    .line 391
    .line 392
    const-string v6, " file="

    .line 393
    .line 394
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 395
    .line 396
    .line 397
    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 398
    .line 399
    .line 400
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object v3

    .line 404
    invoke-static {v0, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_9
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_9 .. :try_end_9} :catch_1
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 405
    .line 406
    .line 407
    :try_start_a
    invoke-virtual {v7}, Ljava/io/File;->delete()Z

    .line 408
    .line 409
    .line 410
    move-result v0

    .line 411
    if-nez v0, :cond_14

    .line 412
    .line 413
    const-string v0, "FastStaticPrefs"

    .line 414
    .line 415
    new-instance v2, Ljava/lang/StringBuilder;

    .line 416
    .line 417
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 418
    .line 419
    .line 420
    const-string v3, "Failed to delete "

    .line 421
    .line 422
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 423
    .line 424
    .line 425
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 426
    .line 427
    .line 428
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 429
    .line 430
    .line 431
    move-result-object v2

    .line 432
    invoke-static {v0, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 433
    .line 434
    .line 435
    :cond_14
    monitor-exit v5

    .line 436
    return v4

    .line 437
    :catchall_5
    move-exception v0

    .line 438
    move-object v8, v7

    .line 439
    goto :goto_7

    .line 440
    :catch_1
    move-exception v0

    .line 441
    move-object v8, v7

    .line 442
    goto :goto_8

    .line 443
    :cond_15
    :try_start_b
    iput v6, v1, Lׅ/m30;->х:I
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 444
    .line 445
    monitor-exit v5

    .line 446
    return v9

    .line 447
    :goto_6
    :try_start_c
    throw v3
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 448
    :catchall_6
    move-exception v0

    .line 449
    :try_start_d
    invoke-static {v8, v3}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 450
    .line 451
    .line 452
    throw v0
    :try_end_d
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_d .. :try_end_d} :catch_1
    .catchall {:try_start_d .. :try_end_d} :catchall_5

    .line 453
    :goto_7
    :try_start_e
    const-string v3, "FastStaticPrefs"

    .line 454
    .line 455
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 456
    .line 457
    .line 458
    move-result-object v2

    .line 459
    iget-object v6, v1, Lׅ/m30;->B:Ljava/lang/String;

    .line 460
    .line 461
    new-instance v7, Ljava/lang/StringBuilder;

    .line 462
    .line 463
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 464
    .line 465
    .line 466
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 467
    .line 468
    .line 469
    const-string v2, "/"

    .line 470
    .line 471
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 472
    .line 473
    .line 474
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 475
    .line 476
    .line 477
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 478
    .line 479
    .line 480
    move-result-object v2

    .line 481
    invoke-static {v3, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 482
    .line 483
    .line 484
    if-eqz v8, :cond_16

    .line 485
    .line 486
    :try_start_f
    invoke-virtual {v8}, Ljava/io/File;->delete()Z

    .line 487
    .line 488
    .line 489
    move-result v0

    .line 490
    if-nez v0, :cond_16

    .line 491
    .line 492
    const-string v0, "FastStaticPrefs"

    .line 493
    .line 494
    new-instance v2, Ljava/lang/StringBuilder;

    .line 495
    .line 496
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 497
    .line 498
    .line 499
    const-string v3, "Failed to delete "

    .line 500
    .line 501
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 502
    .line 503
    .line 504
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 505
    .line 506
    .line 507
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 508
    .line 509
    .line 510
    move-result-object v2

    .line 511
    invoke-static {v0, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_0

    .line 512
    .line 513
    .line 514
    :cond_16
    monitor-exit v5

    .line 515
    return v4

    .line 516
    :catchall_7
    move-exception v0

    .line 517
    goto :goto_9

    .line 518
    :goto_8
    :try_start_10
    const-string v3, "FastStaticPrefs"

    .line 519
    .line 520
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 521
    .line 522
    .line 523
    move-result-object v2

    .line 524
    iget-object v6, v1, Lׅ/m30;->B:Ljava/lang/String;

    .line 525
    .line 526
    new-instance v7, Ljava/lang/StringBuilder;

    .line 527
    .line 528
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 529
    .line 530
    .line 531
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 532
    .line 533
    .line 534
    const-string v2, "/"

    .line 535
    .line 536
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 537
    .line 538
    .line 539
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 540
    .line 541
    .line 542
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 543
    .line 544
    .line 545
    move-result-object v2

    .line 546
    invoke-static {v3, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_7

    .line 547
    .line 548
    .line 549
    if-eqz v8, :cond_17

    .line 550
    .line 551
    :try_start_11
    invoke-virtual {v8}, Ljava/io/File;->delete()Z

    .line 552
    .line 553
    .line 554
    move-result v0

    .line 555
    if-nez v0, :cond_17

    .line 556
    .line 557
    const-string v0, "FastStaticPrefs"

    .line 558
    .line 559
    new-instance v2, Ljava/lang/StringBuilder;

    .line 560
    .line 561
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 562
    .line 563
    .line 564
    const-string v3, "Failed to delete "

    .line 565
    .line 566
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 567
    .line 568
    .line 569
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 570
    .line 571
    .line 572
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 573
    .line 574
    .line 575
    move-result-object v2

    .line 576
    invoke-static {v0, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_0

    .line 577
    .line 578
    .line 579
    :cond_17
    monitor-exit v5

    .line 580
    return v4

    .line 581
    :goto_9
    if-eqz v8, :cond_18

    .line 582
    .line 583
    :try_start_12
    invoke-virtual {v8}, Ljava/io/File;->delete()Z

    .line 584
    .line 585
    .line 586
    move-result v2

    .line 587
    if-nez v2, :cond_18

    .line 588
    .line 589
    const-string v2, "FastStaticPrefs"

    .line 590
    .line 591
    new-instance v3, Ljava/lang/StringBuilder;

    .line 592
    .line 593
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 594
    .line 595
    .line 596
    const-string v4, "Failed to delete "

    .line 597
    .line 598
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 599
    .line 600
    .line 601
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 602
    .line 603
    .line 604
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 605
    .line 606
    .line 607
    move-result-object v3

    .line 608
    invoke-static {v2, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 609
    .line 610
    .line 611
    :cond_18
    throw v0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_0

    .line 612
    :goto_a
    monitor-exit v5

    .line 613
    throw v0

    .line 614
    :cond_19
    :goto_b
    return v4
.end method

.method public final о()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/m30;->y:Lׅ/l30;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iput-object v1, v0, Lׅ/l30;->A:Ljava/nio/MappedByteBuffer;

    .line 7
    .line 8
    iput-object v1, p0, Lׅ/m30;->y:Lׅ/l30;

    .line 9
    .line 10
    :cond_0
    iget v0, p0, Lׅ/m30;->А:I

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lׅ/m30;->x(I)Lׅ/q71;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    sget-object v2, Lׅ/m30;->K:Ljava/lang/ref/WeakReference;

    .line 19
    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Landroid/content/Context;

    .line 27
    .line 28
    :cond_1
    if-eqz v1, :cond_2

    .line 29
    .line 30
    invoke-interface {v0, v1}, Lׅ/q71;->B(Landroid/content/Context;)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iget v1, p0, Lׅ/m30;->А:I

    .line 35
    .line 36
    if-eq v0, v1, :cond_2

    .line 37
    .line 38
    iput v0, p0, Lׅ/m30;->А:I

    .line 39
    .line 40
    :cond_2
    sget-object v0, Lׅ/j3;->В:Lׅ/i3;

    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    invoke-static {p0}, Lׅ/i3;->В(Lׅ/j3;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final р()Lׅ/yx1;
    .locals 4

    .line 1
    new-instance v0, Lׅ/yx1;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/m30;->A:Lׅ/y10;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/m30;->y:Lׅ/l30;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v3, v1, v2}, Lׅ/zx1;-><init>(Ljava/lang/String;Lׅ/y10;Lׅ/l30;)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public final с(Ljava/lang/String;Z)Lׅ/mt1;
    .locals 3

    .line 1
    new-instance v0, Lׅ/mt1;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/m30;->A:Lׅ/y10;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/m30;->y:Lׅ/l30;

    .line 6
    .line 7
    invoke-direct {v0, p1, v1, v2, p2}, Lׅ/mt1;-><init>(Ljava/lang/String;Lׅ/y10;Lׅ/l30;Z)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final х(Lj$/util/concurrent/ConcurrentHashMap;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :cond_0
    :goto_0
    if-ge v2, v1, :cond_1

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 15
    .line 16
    check-cast v3, Lׅ/ce;

    .line 17
    .line 18
    instance-of v4, v3, Lׅ/rt1;

    .line 19
    .line 20
    if-eqz v4, :cond_0

    .line 21
    .line 22
    move-object v4, v3

    .line 23
    check-cast v4, Lׅ/ei0;

    .line 24
    .line 25
    invoke-interface {v4}, Lׅ/ei0;->getKey()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    invoke-virtual {p1, v5, v3}, Lj$/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    check-cast v3, Lׅ/h3;

    .line 34
    .line 35
    if-eqz v3, :cond_0

    .line 36
    .line 37
    invoke-interface {v4}, Lׅ/ei0;->getKey()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    const-string v4, "FAIL key exists="

    .line 42
    .line 43
    invoke-static {v4, v3}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    const-string v4, "FastStaticPrefs"

    .line 48
    .line 49
    invoke-static {v4, v3}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    return-void
.end method
