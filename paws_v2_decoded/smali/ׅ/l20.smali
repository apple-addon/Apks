.class public abstract Lׅ/l20;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/SharedPreferences;


# instance fields
.field public final A:Lׅ/y10;

.field public final B:Ljava/lang/String;

.field public X:[B

.field public final А:Z

.field public final Х:Ljava/util/concurrent/ConcurrentLinkedDeque;

.field public final х:Lj$/util/concurrent/ConcurrentHashMap;


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLׅ/y10;I)V
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x8

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    new-instance p3, Lׅ/y10;

    .line 6
    .line 7
    invoke-direct {p3}, Lׅ/y10;-><init>()V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lׅ/l20;->B:Ljava/lang/String;

    .line 14
    .line 15
    iput-boolean p2, p0, Lׅ/l20;->А:Z

    .line 16
    .line 17
    iput-object p3, p0, Lׅ/l20;->A:Lׅ/y10;

    .line 18
    .line 19
    new-instance p1, Lj$/util/concurrent/ConcurrentHashMap;

    .line 20
    .line 21
    const p3, 0x3f666666    # 0.9f

    .line 22
    .line 23
    .line 24
    const/16 p4, 0x20

    .line 25
    .line 26
    invoke-direct {p1, p4, p3}, Lj$/util/concurrent/ConcurrentHashMap;-><init>(IF)V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lׅ/l20;->х:Lj$/util/concurrent/ConcurrentHashMap;

    .line 30
    .line 31
    if-eqz p2, :cond_1

    .line 32
    .line 33
    new-instance p1, Ljava/util/concurrent/ConcurrentLinkedDeque;

    .line 34
    .line 35
    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentLinkedDeque;-><init>()V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const/4 p1, 0x0

    .line 40
    :goto_0
    iput-object p1, p0, Lׅ/l20;->Х:Ljava/util/concurrent/ConcurrentLinkedDeque;

    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public abstract A()Z
.end method

.method public final B(Ljava/lang/String;F)Lׅ/f20;
    .locals 5

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x400

    .line 6
    .line 7
    if-le v0, v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lׅ/l20;->х:Lj$/util/concurrent/ConcurrentHashMap;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lׅ/k20;

    .line 17
    .line 18
    instance-of v2, v1, Lׅ/f20;

    .line 19
    .line 20
    iget-object v3, p0, Lׅ/l20;->A:Lׅ/y10;

    .line 21
    .line 22
    if-eqz v2, :cond_2

    .line 23
    .line 24
    move-object v2, v1

    .line 25
    check-cast v2, Lׅ/f20;

    .line 26
    .line 27
    iget v4, v2, Lׅ/f20;->А:F

    .line 28
    .line 29
    cmpg-float v4, v4, p2

    .line 30
    .line 31
    if-nez v4, :cond_1

    .line 32
    .line 33
    :goto_0
    const/4 p1, 0x0

    .line 34
    return-object p1

    .line 35
    :cond_1
    invoke-virtual {v2, p2}, Lׅ/f20;->х(F)V

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    new-instance v2, Lׅ/f20;

    .line 40
    .line 41
    invoke-direct {v2, p2, v3}, Lׅ/f20;-><init>(FLׅ/y10;)V

    .line 42
    .line 43
    .line 44
    :goto_1
    invoke-virtual {v0, p1, v2}, Lj$/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    if-eq v1, v2, :cond_3

    .line 48
    .line 49
    invoke-virtual {v3}, Lׅ/y10;->А()V

    .line 50
    .line 51
    .line 52
    :cond_3
    return-object v2
.end method

.method public final H(Lׅ/iv0;)V
    .locals 9

    .line 1
    const v0, -0xa32edcc

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Lׅ/iv0;->A(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lׅ/l20;->х:Lj$/util/concurrent/ConcurrentHashMap;

    .line 8
    .line 9
    invoke-virtual {v0}, Lj$/util/concurrent/ConcurrentHashMap;->entrySet()Ljava/util/Set;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_6

    .line 22
    .line 23
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    move-object v2, v0

    .line 28
    check-cast v2, Ljava/util/Map$Entry;

    .line 29
    .line 30
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Lׅ/k20;

    .line 35
    .line 36
    :try_start_0
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    check-cast v3, Ljava/lang/String;

    .line 41
    .line 42
    invoke-static {v3}, Lkotlin/text/StringsKt;->encodeToByteArray(Ljava/lang/String;)[B

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    array-length v4, v3

    .line 47
    invoke-virtual {p1, v4}, Lׅ/iv0;->A(I)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v3}, Lׅ/iv0;->B([B)V

    .line 51
    .line 52
    .line 53
    instance-of v3, v0, Lׅ/j20;

    .line 54
    .line 55
    if-eqz v3, :cond_1

    .line 56
    .line 57
    const v3, 0x10001000

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, v3}, Lׅ/iv0;->A(I)V

    .line 61
    .line 62
    .line 63
    check-cast v0, Lׅ/j20;

    .line 64
    .line 65
    iget-object v3, v0, Lׅ/j20;->А:Ljava/util/Set;

    .line 66
    .line 67
    const-string v4, "\u0000"

    .line 68
    .line 69
    const/4 v7, 0x0

    .line 70
    const/16 v8, 0x3e

    .line 71
    .line 72
    const/4 v5, 0x0

    .line 73
    const/4 v6, 0x0

    .line 74
    invoke-static/range {v3 .. v8}, Lkotlin/collections/CollectionsKt;->р(Ljava/util/Collection;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-static {v0}, Lkotlin/text/StringsKt;->encodeToByteArray(Ljava/lang/String;)[B

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    array-length v3, v0

    .line 83
    invoke-virtual {p1, v3}, Lׅ/iv0;->A(I)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1, v0}, Lׅ/iv0;->B([B)V

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :catch_0
    move-exception v0

    .line 91
    goto :goto_1

    .line 92
    :cond_1
    instance-of v3, v0, Lׅ/i20;

    .line 93
    .line 94
    if-eqz v3, :cond_2

    .line 95
    .line 96
    const/high16 v3, 0x10000000

    .line 97
    .line 98
    invoke-virtual {p1, v3}, Lׅ/iv0;->A(I)V

    .line 99
    .line 100
    .line 101
    check-cast v0, Lׅ/i20;

    .line 102
    .line 103
    iget-object v0, v0, Lׅ/i20;->А:Ljava/lang/String;

    .line 104
    .line 105
    invoke-static {v0}, Lkotlin/text/StringsKt;->encodeToByteArray(Ljava/lang/String;)[B

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    array-length v3, v0

    .line 110
    invoke-virtual {p1, v3}, Lׅ/iv0;->A(I)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p1, v0}, Lׅ/iv0;->B([B)V

    .line 114
    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_2
    instance-of v3, v0, Lׅ/g20;

    .line 118
    .line 119
    if-eqz v3, :cond_3

    .line 120
    .line 121
    const/4 v3, 0x1

    .line 122
    invoke-virtual {p1, v3}, Lׅ/iv0;->A(I)V

    .line 123
    .line 124
    .line 125
    check-cast v0, Lׅ/g20;

    .line 126
    .line 127
    iget v0, v0, Lׅ/g20;->А:I

    .line 128
    .line 129
    invoke-virtual {p1, v0}, Lׅ/iv0;->A(I)V

    .line 130
    .line 131
    .line 132
    goto :goto_0

    .line 133
    :cond_3
    instance-of v3, v0, Lׅ/f20;

    .line 134
    .line 135
    if-eqz v3, :cond_4

    .line 136
    .line 137
    const/4 v3, 0x4

    .line 138
    invoke-virtual {p1, v3}, Lׅ/iv0;->A(I)V

    .line 139
    .line 140
    .line 141
    check-cast v0, Lׅ/f20;

    .line 142
    .line 143
    iget v0, v0, Lׅ/f20;->А:F

    .line 144
    .line 145
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 146
    .line 147
    .line 148
    move-result v0

    .line 149
    invoke-virtual {p1, v0}, Lׅ/iv0;->A(I)V

    .line 150
    .line 151
    .line 152
    goto/16 :goto_0

    .line 153
    .line 154
    :cond_4
    instance-of v3, v0, Lׅ/h20;

    .line 155
    .line 156
    if-eqz v3, :cond_5

    .line 157
    .line 158
    const/4 v3, 0x2

    .line 159
    invoke-virtual {p1, v3}, Lׅ/iv0;->A(I)V

    .line 160
    .line 161
    .line 162
    check-cast v0, Lׅ/h20;

    .line 163
    .line 164
    iget-wide v3, v0, Lׅ/h20;->А:J

    .line 165
    .line 166
    invoke-virtual {p1, v3, v4}, Lׅ/iv0;->х(J)V

    .line 167
    .line 168
    .line 169
    goto/16 :goto_0

    .line 170
    .line 171
    :cond_5
    instance-of v3, v0, Lׅ/e20;

    .line 172
    .line 173
    if-eqz v3, :cond_0

    .line 174
    .line 175
    const/4 v3, 0x3

    .line 176
    invoke-virtual {p1, v3}, Lׅ/iv0;->A(I)V

    .line 177
    .line 178
    .line 179
    check-cast v0, Lׅ/e20;

    .line 180
    .line 181
    iget-boolean v0, v0, Lׅ/e20;->А:Z

    .line 182
    .line 183
    invoke-virtual {p1, v0}, Lׅ/iv0;->A(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 184
    .line 185
    .line 186
    goto/16 :goto_0

    .line 187
    .line 188
    :goto_1
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    new-instance v3, Ljava/lang/StringBuilder;

    .line 193
    .line 194
    const-string v4, "key="

    .line 195
    .line 196
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    const-string v3, "FSPrefs"

    .line 207
    .line 208
    invoke-static {v3, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 209
    .line 210
    .line 211
    goto/16 :goto_0

    .line 212
    .line 213
    :cond_6
    const v0, -0x230abcdf

    .line 214
    .line 215
    .line 216
    invoke-virtual {p1, v0}, Lׅ/iv0;->A(I)V

    .line 217
    .line 218
    .line 219
    return-void
.end method

.method public final K(Ljava/lang/String;)Z
    .locals 3

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x400

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-le v0, v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v0, p0, Lׅ/l20;->х:Lj$/util/concurrent/ConcurrentHashMap;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    :cond_1
    if-eqz v2, :cond_2

    .line 21
    .line 22
    iget-object v0, p0, Lׅ/l20;->A:Lׅ/y10;

    .line 23
    .line 24
    invoke-virtual {v0}, Lׅ/y10;->А()V

    .line 25
    .line 26
    .line 27
    :cond_2
    :goto_0
    if-eqz v2, :cond_3

    .line 28
    .line 29
    iget-object v0, p0, Lׅ/l20;->Х:Ljava/util/concurrent/ConcurrentLinkedDeque;

    .line 30
    .line 31
    if-eqz v0, :cond_3

    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentLinkedDeque;->iterator()Ljava/util/Iterator;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_3

    .line 42
    .line 43
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    check-cast v1, Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;

    .line 48
    .line 49
    invoke-interface {v1, p0, p1}, Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;->onSharedPreferenceChanged(Landroid/content/SharedPreferences;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_3
    return v2
.end method

.method public final X(Ljava/lang/String;J)Lׅ/h20;
    .locals 7

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x400

    .line 6
    .line 7
    if-le v0, v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lׅ/l20;->х:Lj$/util/concurrent/ConcurrentHashMap;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lׅ/k20;

    .line 17
    .line 18
    instance-of v2, v1, Lׅ/h20;

    .line 19
    .line 20
    iget-object v3, p0, Lׅ/l20;->A:Lׅ/y10;

    .line 21
    .line 22
    if-eqz v2, :cond_2

    .line 23
    .line 24
    move-object v2, v1

    .line 25
    check-cast v2, Lׅ/h20;

    .line 26
    .line 27
    iget-wide v4, v2, Lׅ/h20;->А:J

    .line 28
    .line 29
    cmp-long v6, v4, p2

    .line 30
    .line 31
    if-nez v6, :cond_1

    .line 32
    .line 33
    :goto_0
    const/4 p1, 0x0

    .line 34
    return-object p1

    .line 35
    :cond_1
    iput-wide p2, v2, Lׅ/h20;->А:J

    .line 36
    .line 37
    iget-object p2, v2, Lׅ/k20;->B:Lׅ/y10;

    .line 38
    .line 39
    invoke-virtual {p2}, Lׅ/y10;->А()V

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_2
    new-instance v2, Lׅ/h20;

    .line 44
    .line 45
    invoke-direct {v2, p2, p3, v3}, Lׅ/h20;-><init>(JLׅ/y10;)V

    .line 46
    .line 47
    .line 48
    :goto_1
    invoke-virtual {v0, p1, v2}, Lj$/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    if-eq v1, v2, :cond_3

    .line 52
    .line 53
    invoke-virtual {v3}, Lׅ/y10;->А()V

    .line 54
    .line 55
    .line 56
    :cond_3
    return-object v2
.end method

.method public final contains(Ljava/lang/String;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/16 v2, 0x400

    .line 10
    .line 11
    if-le v1, v2, :cond_1

    .line 12
    .line 13
    return v0

    .line 14
    :cond_1
    iget-object v0, p0, Lׅ/l20;->х:Lj$/util/concurrent/ConcurrentHashMap;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    return p1
.end method

.method public final edit()Landroid/content/SharedPreferences$Editor;
    .locals 1

    .line 1
    new-instance v0, Lׅ/d20;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lׅ/d20;-><init>(Lׅ/l20;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final getAll()Ljava/util/Map;
    .locals 5

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/l20;->х:Lj$/util/concurrent/ConcurrentHashMap;

    .line 4
    .line 5
    invoke-virtual {v1}, Lj$/util/concurrent/ConcurrentHashMap;->size()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    invoke-direct {v0, v2}, Ljava/util/HashMap;-><init>(I)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_6

    .line 25
    .line 26
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Ljava/util/Map$Entry;

    .line 31
    .line 32
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    check-cast v3, Lׅ/k20;

    .line 37
    .line 38
    instance-of v4, v3, Lׅ/j20;

    .line 39
    .line 40
    if-eqz v4, :cond_1

    .line 41
    .line 42
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    check-cast v3, Lׅ/j20;

    .line 47
    .line 48
    iget-object v3, v3, Lׅ/j20;->А:Ljava/util/Set;

    .line 49
    .line 50
    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    instance-of v4, v3, Lׅ/i20;

    .line 55
    .line 56
    if-eqz v4, :cond_2

    .line 57
    .line 58
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    check-cast v3, Lׅ/i20;

    .line 63
    .line 64
    iget-object v3, v3, Lׅ/i20;->А:Ljava/lang/String;

    .line 65
    .line 66
    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_2
    instance-of v4, v3, Lׅ/g20;

    .line 71
    .line 72
    if-eqz v4, :cond_3

    .line 73
    .line 74
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    check-cast v3, Lׅ/g20;

    .line 79
    .line 80
    iget v3, v3, Lׅ/g20;->А:I

    .line 81
    .line 82
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_3
    instance-of v4, v3, Lׅ/h20;

    .line 91
    .line 92
    if-eqz v4, :cond_4

    .line 93
    .line 94
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    check-cast v3, Lׅ/h20;

    .line 99
    .line 100
    iget-wide v3, v3, Lׅ/h20;->А:J

    .line 101
    .line 102
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_4
    instance-of v4, v3, Lׅ/f20;

    .line 111
    .line 112
    if-eqz v4, :cond_5

    .line 113
    .line 114
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    check-cast v3, Lׅ/f20;

    .line 119
    .line 120
    iget v3, v3, Lׅ/f20;->А:F

    .line 121
    .line 122
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_5
    instance-of v4, v3, Lׅ/e20;

    .line 131
    .line 132
    if-eqz v4, :cond_0

    .line 133
    .line 134
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    check-cast v3, Lׅ/e20;

    .line 139
    .line 140
    iget-boolean v3, v3, Lׅ/e20;->А:Z

    .line 141
    .line 142
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    goto/16 :goto_0

    .line 150
    .line 151
    :cond_6
    return-object v0
.end method

.method public final getBoolean(Ljava/lang/String;Z)Z
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/16 v1, 0x400

    .line 9
    .line 10
    if-le v0, v1, :cond_1

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_1
    iget-object v0, p0, Lׅ/l20;->х:Lj$/util/concurrent/ConcurrentHashMap;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lׅ/k20;

    .line 20
    .line 21
    instance-of v0, p1, Lׅ/e20;

    .line 22
    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    check-cast p1, Lׅ/e20;

    .line 26
    .line 27
    iget-boolean p1, p1, Lׅ/e20;->А:Z

    .line 28
    .line 29
    return p1

    .line 30
    :cond_2
    :goto_0
    return p2
.end method

.method public final getFloat(Ljava/lang/String;F)F
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/16 v1, 0x400

    .line 9
    .line 10
    if-le v0, v1, :cond_1

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_1
    iget-object v0, p0, Lׅ/l20;->х:Lj$/util/concurrent/ConcurrentHashMap;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lׅ/k20;

    .line 20
    .line 21
    instance-of v0, p1, Lׅ/f20;

    .line 22
    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    check-cast p1, Lׅ/f20;

    .line 26
    .line 27
    iget p1, p1, Lׅ/f20;->А:F

    .line 28
    .line 29
    return p1

    .line 30
    :cond_2
    :goto_0
    return p2
.end method

.method public final getInt(Ljava/lang/String;I)I
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/16 v1, 0x400

    .line 9
    .line 10
    if-le v0, v1, :cond_1

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_1
    iget-object v0, p0, Lׅ/l20;->х:Lj$/util/concurrent/ConcurrentHashMap;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lׅ/k20;

    .line 20
    .line 21
    instance-of v0, p1, Lׅ/g20;

    .line 22
    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    check-cast p1, Lׅ/g20;

    .line 26
    .line 27
    iget p1, p1, Lׅ/g20;->А:I

    .line 28
    .line 29
    return p1

    .line 30
    :cond_2
    :goto_0
    return p2
.end method

.method public final getLong(Ljava/lang/String;J)J
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/16 v1, 0x400

    .line 9
    .line 10
    if-le v0, v1, :cond_1

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_1
    iget-object v0, p0, Lׅ/l20;->х:Lj$/util/concurrent/ConcurrentHashMap;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lׅ/k20;

    .line 20
    .line 21
    instance-of v0, p1, Lׅ/h20;

    .line 22
    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    check-cast p1, Lׅ/h20;

    .line 26
    .line 27
    iget-wide p1, p1, Lׅ/h20;->А:J

    .line 28
    .line 29
    return-wide p1

    .line 30
    :cond_2
    :goto_0
    return-wide p2
.end method

.method public final getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/16 v1, 0x400

    .line 9
    .line 10
    if-le v0, v1, :cond_1

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_1
    iget-object v0, p0, Lׅ/l20;->х:Lj$/util/concurrent/ConcurrentHashMap;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lׅ/k20;

    .line 20
    .line 21
    instance-of v0, p1, Lׅ/i20;

    .line 22
    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    check-cast p1, Lׅ/i20;

    .line 26
    .line 27
    iget-object p1, p1, Lׅ/i20;->А:Ljava/lang/String;

    .line 28
    .line 29
    return-object p1

    .line 30
    :cond_2
    :goto_0
    return-object p2
.end method

.method public final getStringSet(Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set;
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/16 v1, 0x400

    .line 9
    .line 10
    if-le v0, v1, :cond_1

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_1
    iget-object v0, p0, Lׅ/l20;->х:Lj$/util/concurrent/ConcurrentHashMap;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lׅ/k20;

    .line 20
    .line 21
    instance-of v0, p1, Lׅ/j20;

    .line 22
    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    check-cast p1, Lׅ/j20;

    .line 26
    .line 27
    iget-object p1, p1, Lׅ/j20;->А:Ljava/util/Set;

    .line 28
    .line 29
    return-object p1

    .line 30
    :cond_2
    :goto_0
    return-object p2
.end method

.method public final registerOnSharedPreferenceChangeListener(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/l20;->А:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/l20;->Х:Ljava/util/concurrent/ConcurrentLinkedDeque;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentLinkedDeque;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lׅ/l20;->B:Ljava/lang/String;

    .line 6
    .line 7
    const-string v2, " name="

    .line 8
    .line 9
    invoke-static {v0, v2, v1}, Lׅ/hw1;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public final unregisterOnSharedPreferenceChangeListener(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/l20;->А:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/l20;->Х:Ljava/util/concurrent/ConcurrentLinkedDeque;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentLinkedDeque;->remove(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final x(Ljava/lang/String;Ljava/lang/String;)Lׅ/i20;
    .locals 5

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x400

    .line 6
    .line 7
    if-le v0, v1, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    iget-object v0, p0, Lׅ/l20;->х:Lj$/util/concurrent/ConcurrentHashMap;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lׅ/k20;

    .line 17
    .line 18
    if-eqz p2, :cond_4

    .line 19
    .line 20
    iget-object v2, p0, Lׅ/l20;->A:Lׅ/y10;

    .line 21
    .line 22
    if-eqz v1, :cond_2

    .line 23
    .line 24
    iget v3, v1, Lׅ/k20;->В:I

    .line 25
    .line 26
    const/high16 v4, 0x10000000

    .line 27
    .line 28
    if-ne v3, v4, :cond_2

    .line 29
    .line 30
    move-object v3, v1

    .line 31
    check-cast v3, Lׅ/i20;

    .line 32
    .line 33
    iget-object v4, v3, Lׅ/i20;->А:Ljava/lang/String;

    .line 34
    .line 35
    invoke-static {v4, p2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-eqz v4, :cond_1

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    iput-object p2, v3, Lׅ/i20;->А:Ljava/lang/String;

    .line 43
    .line 44
    iget-object p2, v3, Lׅ/k20;->B:Lׅ/y10;

    .line 45
    .line 46
    invoke-virtual {p2}, Lׅ/y10;->А()V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    new-instance v3, Lׅ/i20;

    .line 51
    .line 52
    invoke-direct {v3, p2, v2}, Lׅ/i20;-><init>(Ljava/lang/String;Lׅ/y10;)V

    .line 53
    .line 54
    .line 55
    :goto_0
    invoke-virtual {v0, p1, v3}, Lj$/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    if-eq v1, v3, :cond_3

    .line 59
    .line 60
    invoke-virtual {v2}, Lׅ/y10;->А()V

    .line 61
    .line 62
    .line 63
    :cond_3
    return-object v3

    .line 64
    :cond_4
    :goto_1
    const/4 p1, 0x0

    .line 65
    return-object p1
.end method

.method public final y(Ljava/lang/String;Ljava/util/Set;)Lׅ/j20;
    .locals 5

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x400

    .line 6
    .line 7
    if-le v0, v1, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    iget-object v0, p0, Lׅ/l20;->х:Lj$/util/concurrent/ConcurrentHashMap;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lׅ/k20;

    .line 17
    .line 18
    if-eqz p2, :cond_4

    .line 19
    .line 20
    iget-object v2, p0, Lׅ/l20;->A:Lׅ/y10;

    .line 21
    .line 22
    if-eqz v1, :cond_2

    .line 23
    .line 24
    iget v3, v1, Lׅ/k20;->В:I

    .line 25
    .line 26
    const v4, 0x10001000

    .line 27
    .line 28
    .line 29
    if-ne v3, v4, :cond_2

    .line 30
    .line 31
    move-object v3, v1

    .line 32
    check-cast v3, Lׅ/j20;

    .line 33
    .line 34
    iget-object v4, v3, Lׅ/j20;->А:Ljava/util/Set;

    .line 35
    .line 36
    invoke-static {v4, p2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    if-eqz v4, :cond_1

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    iput-object p2, v3, Lׅ/j20;->А:Ljava/util/Set;

    .line 44
    .line 45
    iget-object p2, v3, Lׅ/k20;->B:Lׅ/y10;

    .line 46
    .line 47
    invoke-virtual {p2}, Lׅ/y10;->А()V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    new-instance v3, Lׅ/j20;

    .line 52
    .line 53
    invoke-direct {v3, p2, v2}, Lׅ/j20;-><init>(Ljava/util/Set;Lׅ/y10;)V

    .line 54
    .line 55
    .line 56
    :goto_0
    invoke-virtual {v0, p1, v3}, Lj$/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    if-eq v1, v3, :cond_3

    .line 60
    .line 61
    invoke-virtual {v2}, Lׅ/y10;->А()V

    .line 62
    .line 63
    .line 64
    :cond_3
    return-object v3

    .line 65
    :cond_4
    :goto_1
    const/4 p1, 0x0

    .line 66
    return-object p1
.end method

.method public final А()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/l20;->х:Lj$/util/concurrent/ConcurrentHashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Lj$/util/concurrent/ConcurrentHashMap;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-lez v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lj$/util/concurrent/ConcurrentHashMap;->clear()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lׅ/l20;->A:Lׅ/y10;

    .line 13
    .line 14
    invoke-virtual {v0}, Lׅ/y10;->А()V

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return v0
.end method

.method public final В(Ljava/lang/String;Z)Lׅ/e20;
    .locals 5

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x400

    .line 6
    .line 7
    if-le v0, v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lׅ/l20;->х:Lj$/util/concurrent/ConcurrentHashMap;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lׅ/k20;

    .line 17
    .line 18
    instance-of v2, v1, Lׅ/e20;

    .line 19
    .line 20
    iget-object v3, p0, Lׅ/l20;->A:Lׅ/y10;

    .line 21
    .line 22
    if-eqz v2, :cond_2

    .line 23
    .line 24
    move-object v2, v1

    .line 25
    check-cast v2, Lׅ/e20;

    .line 26
    .line 27
    iget-boolean v4, v2, Lׅ/e20;->А:Z

    .line 28
    .line 29
    if-ne v4, p2, :cond_1

    .line 30
    .line 31
    :goto_0
    const/4 p1, 0x0

    .line 32
    return-object p1

    .line 33
    :cond_1
    invoke-virtual {v2, p2}, Lׅ/e20;->X(Z)V

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_2
    new-instance v2, Lׅ/e20;

    .line 38
    .line 39
    invoke-direct {v2, p2, v3}, Lׅ/e20;-><init>(ZLׅ/y10;)V

    .line 40
    .line 41
    .line 42
    :goto_1
    invoke-virtual {v0, p1, v2}, Lj$/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    if-eq v1, v2, :cond_3

    .line 46
    .line 47
    invoke-virtual {v3}, Lׅ/y10;->А()V

    .line 48
    .line 49
    .line 50
    :cond_3
    return-object v2
.end method

.method public final К(Ljava/nio/ByteBuffer;)V
    .locals 11

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/16 v2, 0x8

    .line 11
    .line 12
    if-lt v1, v2, :cond_14

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    const v4, -0xa32edcc

    .line 19
    .line 20
    .line 21
    if-ne v3, v4, :cond_13

    .line 22
    .line 23
    add-int/lit8 v3, v1, -0x4

    .line 24
    .line 25
    :goto_0
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    const v5, -0x230abcdf

    .line 30
    .line 31
    .line 32
    const/4 v6, 0x4

    .line 33
    if-ge v4, v3, :cond_10

    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    add-int/2addr v4, v6

    .line 40
    if-gt v4, v1, :cond_f

    .line 41
    .line 42
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    if-ne v4, v5, :cond_0

    .line 47
    .line 48
    goto/16 :goto_3

    .line 49
    .line 50
    :cond_0
    invoke-virtual {p0, p1, v4, v3}, Lׅ/l20;->у(Ljava/nio/ByteBuffer;II)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    const/4 v7, 0x1

    .line 59
    iget-object v8, p0, Lׅ/l20;->A:Lׅ/y10;

    .line 60
    .line 61
    if-eq v5, v7, :cond_d

    .line 62
    .line 63
    const/4 v9, 0x2

    .line 64
    if-eq v5, v9, :cond_b

    .line 65
    .line 66
    const/4 v9, 0x3

    .line 67
    const/4 v10, 0x0

    .line 68
    if-eq v5, v9, :cond_8

    .line 69
    .line 70
    if-eq v5, v6, :cond_6

    .line 71
    .line 72
    const/high16 v9, 0x10000000

    .line 73
    .line 74
    if-eq v5, v9, :cond_4

    .line 75
    .line 76
    const v9, 0x10001000

    .line 77
    .line 78
    .line 79
    if-ne v5, v9, :cond_3

    .line 80
    .line 81
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    add-int/2addr v5, v6

    .line 86
    if-gt v5, v3, :cond_2

    .line 87
    .line 88
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 89
    .line 90
    .line 91
    move-result v5

    .line 92
    invoke-virtual {p0, p1, v5, v3}, Lׅ/l20;->у(Ljava/nio/ByteBuffer;II)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    new-instance v6, Ljava/util/HashSet;

    .line 97
    .line 98
    invoke-direct {v6}, Ljava/util/HashSet;-><init>()V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 102
    .line 103
    .line 104
    move-result v9

    .line 105
    if-lez v9, :cond_1

    .line 106
    .line 107
    new-array v7, v7, [C

    .line 108
    .line 109
    aput-char v10, v7, v10

    .line 110
    .line 111
    invoke-static {v5, v7}, Lkotlin/text/StringsKt;->g(Ljava/lang/CharSequence;[C)Ljava/util/List;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    invoke-virtual {v6, v5}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    .line 116
    .line 117
    .line 118
    :cond_1
    new-instance v5, Lׅ/j20;

    .line 119
    .line 120
    invoke-direct {v5, v6, v8}, Lׅ/j20;-><init>(Ljava/util/Set;Lׅ/y10;)V

    .line 121
    .line 122
    .line 123
    goto/16 :goto_2

    .line 124
    .line 125
    :cond_2
    new-instance p1, Ljava/lang/RuntimeException;

    .line 126
    .line 127
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 128
    .line 129
    .line 130
    throw p1

    .line 131
    :cond_3
    new-instance p1, Ljava/lang/RuntimeException;

    .line 132
    .line 133
    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    throw p1

    .line 141
    :cond_4
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 142
    .line 143
    .line 144
    move-result v5

    .line 145
    add-int/2addr v5, v6

    .line 146
    if-gt v5, v3, :cond_5

    .line 147
    .line 148
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 149
    .line 150
    .line 151
    move-result v5

    .line 152
    invoke-virtual {p0, p1, v5, v3}, Lׅ/l20;->у(Ljava/nio/ByteBuffer;II)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v5

    .line 156
    new-instance v6, Lׅ/i20;

    .line 157
    .line 158
    invoke-direct {v6, v5, v8}, Lׅ/i20;-><init>(Ljava/lang/String;Lׅ/y10;)V

    .line 159
    .line 160
    .line 161
    move-object v5, v6

    .line 162
    goto :goto_2

    .line 163
    :cond_5
    new-instance p1, Ljava/lang/RuntimeException;

    .line 164
    .line 165
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 166
    .line 167
    .line 168
    throw p1

    .line 169
    :cond_6
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 170
    .line 171
    .line 172
    move-result v5

    .line 173
    add-int/2addr v5, v6

    .line 174
    if-gt v5, v3, :cond_7

    .line 175
    .line 176
    new-instance v5, Lׅ/f20;

    .line 177
    .line 178
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->getFloat()F

    .line 179
    .line 180
    .line 181
    move-result v6

    .line 182
    invoke-direct {v5, v6, v8}, Lׅ/f20;-><init>(FLׅ/y10;)V

    .line 183
    .line 184
    .line 185
    goto :goto_2

    .line 186
    :cond_7
    new-instance p1, Ljava/lang/RuntimeException;

    .line 187
    .line 188
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 189
    .line 190
    .line 191
    throw p1

    .line 192
    :cond_8
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 193
    .line 194
    .line 195
    move-result v5

    .line 196
    add-int/2addr v5, v6

    .line 197
    if-gt v5, v3, :cond_a

    .line 198
    .line 199
    new-instance v5, Lׅ/e20;

    .line 200
    .line 201
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 202
    .line 203
    .line 204
    move-result v6

    .line 205
    if-ne v6, v7, :cond_9

    .line 206
    .line 207
    goto :goto_1

    .line 208
    :cond_9
    const/4 v7, 0x0

    .line 209
    :goto_1
    invoke-direct {v5, v7, v8}, Lׅ/e20;-><init>(ZLׅ/y10;)V

    .line 210
    .line 211
    .line 212
    goto :goto_2

    .line 213
    :cond_a
    new-instance p1, Ljava/lang/RuntimeException;

    .line 214
    .line 215
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 216
    .line 217
    .line 218
    throw p1

    .line 219
    :cond_b
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 220
    .line 221
    .line 222
    move-result v5

    .line 223
    add-int/2addr v5, v2

    .line 224
    if-gt v5, v3, :cond_c

    .line 225
    .line 226
    new-instance v5, Lׅ/h20;

    .line 227
    .line 228
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->getLong()J

    .line 229
    .line 230
    .line 231
    move-result-wide v6

    .line 232
    invoke-direct {v5, v6, v7, v8}, Lׅ/h20;-><init>(JLׅ/y10;)V

    .line 233
    .line 234
    .line 235
    goto :goto_2

    .line 236
    :cond_c
    new-instance p1, Ljava/lang/RuntimeException;

    .line 237
    .line 238
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 239
    .line 240
    .line 241
    throw p1

    .line 242
    :cond_d
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 243
    .line 244
    .line 245
    move-result v5

    .line 246
    add-int/2addr v5, v6

    .line 247
    if-gt v5, v3, :cond_e

    .line 248
    .line 249
    new-instance v5, Lׅ/g20;

    .line 250
    .line 251
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 252
    .line 253
    .line 254
    move-result v6

    .line 255
    invoke-direct {v5, v6, v8}, Lׅ/g20;-><init>(ILׅ/y10;)V

    .line 256
    .line 257
    .line 258
    :goto_2
    invoke-virtual {v0, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    goto/16 :goto_0

    .line 262
    .line 263
    :cond_e
    new-instance p1, Ljava/lang/RuntimeException;

    .line 264
    .line 265
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 266
    .line 267
    .line 268
    throw p1

    .line 269
    :cond_f
    new-instance p1, Ljava/lang/RuntimeException;

    .line 270
    .line 271
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 272
    .line 273
    .line 274
    throw p1

    .line 275
    :cond_10
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 276
    .line 277
    .line 278
    move-result v2

    .line 279
    add-int/2addr v2, v6

    .line 280
    if-gt v2, v1, :cond_12

    .line 281
    .line 282
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 283
    .line 284
    .line 285
    move-result p1

    .line 286
    if-ne p1, v5, :cond_11

    .line 287
    .line 288
    :goto_3
    iget-object p1, p0, Lׅ/l20;->х:Lj$/util/concurrent/ConcurrentHashMap;

    .line 289
    .line 290
    invoke-virtual {p1, v0}, Lj$/util/concurrent/ConcurrentHashMap;->putAll(Ljava/util/Map;)V

    .line 291
    .line 292
    .line 293
    return-void

    .line 294
    :cond_11
    new-instance p1, Ljava/lang/RuntimeException;

    .line 295
    .line 296
    const-string v0, "!MAGIC_FOOTER"

    .line 297
    .line 298
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 299
    .line 300
    .line 301
    throw p1

    .line 302
    :cond_12
    new-instance v0, Ljava/lang/RuntimeException;

    .line 303
    .line 304
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 305
    .line 306
    .line 307
    move-result p1

    .line 308
    const-string v2, "pos="

    .line 309
    .line 310
    const-string v3, " limit="

    .line 311
    .line 312
    invoke-static {p1, v2, v1, v3}, Lׅ/cz0;->H(ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object p1

    .line 316
    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 317
    .line 318
    .line 319
    throw v0

    .line 320
    :cond_13
    new-instance p1, Ljava/lang/RuntimeException;

    .line 321
    .line 322
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 323
    .line 324
    .line 325
    move-result-object v0

    .line 326
    invoke-static {v3, v0}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 331
    .line 332
    .line 333
    throw p1

    .line 334
    :cond_14
    new-instance p1, Ljava/lang/RuntimeException;

    .line 335
    .line 336
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 341
    .line 342
    .line 343
    throw p1
.end method

.method public abstract Н()V
.end method

.method public final Х(ILjava/lang/String;)Lׅ/g20;
    .locals 5

    .line 1
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x400

    .line 6
    .line 7
    if-le v0, v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lׅ/l20;->х:Lj$/util/concurrent/ConcurrentHashMap;

    .line 11
    .line 12
    invoke-virtual {v0, p2}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lׅ/k20;

    .line 17
    .line 18
    instance-of v2, v1, Lׅ/g20;

    .line 19
    .line 20
    iget-object v3, p0, Lׅ/l20;->A:Lׅ/y10;

    .line 21
    .line 22
    if-eqz v2, :cond_2

    .line 23
    .line 24
    move-object v2, v1

    .line 25
    check-cast v2, Lׅ/g20;

    .line 26
    .line 27
    iget v4, v2, Lׅ/g20;->А:I

    .line 28
    .line 29
    if-ne v4, p1, :cond_1

    .line 30
    .line 31
    :goto_0
    const/4 p1, 0x0

    .line 32
    return-object p1

    .line 33
    :cond_1
    invoke-virtual {v2, p1}, Lׅ/g20;->A(I)V

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_2
    new-instance v2, Lׅ/g20;

    .line 38
    .line 39
    invoke-direct {v2, p1, v3}, Lׅ/g20;-><init>(ILׅ/y10;)V

    .line 40
    .line 41
    .line 42
    :goto_1
    invoke-virtual {v0, p2, v2}, Lj$/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    if-eq v1, v2, :cond_3

    .line 46
    .line 47
    invoke-virtual {v3}, Lׅ/y10;->А()V

    .line 48
    .line 49
    .line 50
    :cond_3
    return-object v2
.end method

.method public final у(Ljava/nio/ByteBuffer;II)Ljava/lang/String;
    .locals 4

    .line 1
    if-lez p2, :cond_3

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int v1, v0, p2

    .line 8
    .line 9
    if-gt v1, p3, :cond_2

    .line 10
    .line 11
    iget-object p3, p0, Lׅ/l20;->X:[B

    .line 12
    .line 13
    if-eqz p3, :cond_0

    .line 14
    .line 15
    array-length v0, p3

    .line 16
    if-ge v0, p2, :cond_1

    .line 17
    .line 18
    :cond_0
    new-array p3, p2, [B

    .line 19
    .line 20
    iput-object p3, p0, Lׅ/l20;->X:[B

    .line 21
    .line 22
    :cond_1
    const/4 v0, 0x0

    .line 23
    invoke-virtual {p1, p3, v0, p2}, Ljava/nio/ByteBuffer;->get([BII)Ljava/nio/ByteBuffer;

    .line 24
    .line 25
    .line 26
    new-instance v2, Ljava/lang/String;

    .line 27
    .line 28
    sget-object v3, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 29
    .line 30
    invoke-direct {v2, p3, v0, p2, v3}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v1}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 34
    .line 35
    .line 36
    return-object v2

    .line 37
    :cond_2
    new-instance p1, Ljava/lang/RuntimeException;

    .line 38
    .line 39
    const-string v1, " strLen="

    .line 40
    .line 41
    const-string v2, " tail="

    .line 42
    .line 43
    const-string v3, "pos="

    .line 44
    .line 45
    invoke-static {v0, p2, v3, v1, v2}, Lׅ/hw1;->o(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p1

    .line 60
    :cond_3
    if-nez p2, :cond_4

    .line 61
    .line 62
    const-string p1, ""

    .line 63
    .line 64
    return-object p1

    .line 65
    :cond_4
    new-instance p1, Ljava/lang/RuntimeException;

    .line 66
    .line 67
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    throw p1
.end method
