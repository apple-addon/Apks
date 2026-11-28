.class public final LI9/y;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:LK9/h;

.field public final b:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;I)V
    .locals 1

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p2, :cond_0

    .line 5
    .line 6
    move-object p1, v0

    .line 7
    :cond_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    sget-object p2, LK9/f;->a:LK9/f;

    .line 11
    .line 12
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    const/4 p2, 0x0

    .line 16
    invoke-static {p1, v0, p2}, LK9/f;->b(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;LEe/f;Z)LK9/h;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, LI9/y;->a:LK9/h;

    .line 21
    .line 22
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, LI9/y;->a:LK9/h;

    .line 26
    .line 27
    iget-object p1, p1, LK9/h;->b:Lo8/b;

    .line 28
    .line 29
    invoke-interface {p1}, Lo8/b;->b()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Ljava/lang/Iterable;

    .line 34
    .line 35
    new-instance p2, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    check-cast v0, LK9/g;

    .line 55
    .line 56
    iget-object v0, v0, LK9/g;->d:Ljava/lang/Long;

    .line 57
    .line 58
    if-eqz v0, :cond_1

    .line 59
    .line 60
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    iput-object p2, p0, LI9/y;->b:Ljava/util/ArrayList;

    .line 65
    .line 66
    return-void
.end method

.method public static d(Lo8/b;)V
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p0, v0}, Lo8/b;->a(Ljava/lang/String;)Ljava/util/List;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    invoke-static {v1}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    check-cast v2, Lo8/h;

    .line 11
    .line 12
    invoke-static {v1}, Lbi/s;->F(Ljava/util/List;)Lbi/J;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Lbi/J;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    :cond_0
    move-object v3, v1

    .line 21
    check-cast v3, Lbi/J$a;

    .line 22
    .line 23
    iget-object v3, v3, Lbi/J$a;->a:Ljava/util/ListIterator;

    .line 24
    .line 25
    invoke-interface {v3}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    if-eqz v4, :cond_1

    .line 30
    .line 31
    invoke-interface {v3}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    move-object v4, v3

    .line 36
    check-cast v4, Lo8/h;

    .line 37
    .line 38
    iget-object v5, v4, Lo8/h;->a:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v4, v2}, Lo8/h;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    if-nez v5, :cond_0

    .line 45
    .line 46
    const/4 v5, 0x0

    .line 47
    iget-object v4, v4, Lo8/h;->a:Ljava/lang/String;

    .line 48
    .line 49
    const-string v6, "Rev"

    .line 50
    .line 51
    invoke-static {v4, v6, v5}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    if-nez v4, :cond_0

    .line 56
    .line 57
    move-object v0, v3

    .line 58
    :cond_1
    check-cast v0, Lo8/h;

    .line 59
    .line 60
    const/16 v1, 0xa

    .line 61
    .line 62
    if-eqz v0, :cond_5

    .line 63
    .line 64
    iget-object v0, v0, Lo8/h;->b:Ljava/util/List;

    .line 65
    .line 66
    check-cast v0, Ljava/lang/Iterable;

    .line 67
    .line 68
    new-instance v2, Ljava/util/ArrayList;

    .line 69
    .line 70
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 71
    .line 72
    .line 73
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    :cond_2
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    if-eqz v3, :cond_3

    .line 82
    .line 83
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    instance-of v4, v3, Lo8/a$a;

    .line 88
    .line 89
    if-eqz v4, :cond_2

    .line 90
    .line 91
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_3
    new-instance v0, Ljava/util/ArrayList;

    .line 96
    .line 97
    invoke-static {v2, v1}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 109
    .line 110
    .line 111
    move-result v3

    .line 112
    if-eqz v3, :cond_4

    .line 113
    .line 114
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    check-cast v3, Lo8/a$a;

    .line 119
    .line 120
    iget-object v3, v3, Lo8/a$a;->a:Ljava/lang/String;

    .line 121
    .line 122
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_4
    invoke-static {v0}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    goto :goto_2

    .line 131
    :cond_5
    sget-object v0, Lbi/z;->a:Lbi/z;

    .line 132
    .line 133
    :goto_2
    invoke-interface {p0}, Lo8/b;->b()Ljava/util/List;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    check-cast p0, Ljava/lang/Iterable;

    .line 138
    .line 139
    new-instance v2, Ljava/util/ArrayList;

    .line 140
    .line 141
    invoke-static {p0, v1}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    invoke-direct {v2, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 146
    .line 147
    .line 148
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    :goto_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 153
    .line 154
    .line 155
    move-result v1

    .line 156
    if-eqz v1, :cond_7

    .line 157
    .line 158
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    check-cast v1, LK9/g;

    .line 163
    .line 164
    iget-object v3, v1, LK9/g;->a:Ljava/lang/String;

    .line 165
    .line 166
    invoke-interface {v0, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v3

    .line 170
    iget-object v4, v1, LK9/g;->e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 171
    .line 172
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->shallowCopy()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 173
    .line 174
    .line 175
    move-result-object v10

    .line 176
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 177
    .line 178
    .line 179
    move-result-object v4

    .line 180
    if-eqz v4, :cond_6

    .line 181
    .line 182
    invoke-virtual {v4, v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setHasSparkle(Z)V

    .line 183
    .line 184
    .line 185
    :cond_6
    iget-object v6, v1, LK9/g;->a:Ljava/lang/String;

    .line 186
    .line 187
    iget-object v7, v1, LK9/g;->b:Ljava/lang/String;

    .line 188
    .line 189
    iget-object v8, v1, LK9/g;->c:Ljava/lang/String;

    .line 190
    .line 191
    new-instance v5, LK9/g;

    .line 192
    .line 193
    iget-object v9, v1, LK9/g;->d:Ljava/lang/Long;

    .line 194
    .line 195
    invoke-direct/range {v5 .. v10}, LK9/g;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    goto :goto_3

    .line 202
    :cond_7
    return-void
.end method


# virtual methods
.method public final a(LK9/j;)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "selectedEntities"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v2, v1, LK9/j;->b:Ljava/util/LinkedHashMap;

    .line 11
    .line 12
    iget-object v3, v1, LK9/j;->d:Ljava/util/HashMap;

    .line 13
    .line 14
    iget-object v4, v1, LK9/j;->c:Ljava/util/LinkedHashMap;

    .line 15
    .line 16
    new-instance v5, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    new-instance v6, Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v2}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    .line 36
    .line 37
    move-result v7

    .line 38
    const/4 v8, 0x0

    .line 39
    if-eqz v7, :cond_6

    .line 40
    .line 41
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v7

    .line 45
    check-cast v7, Ljava/util/Map$Entry;

    .line 46
    .line 47
    invoke-interface {v7}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v9

    .line 51
    check-cast v9, Ljava/lang/String;

    .line 52
    .line 53
    invoke-interface {v7}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v7

    .line 57
    check-cast v7, Ljava/util/ArrayList;

    .line 58
    .line 59
    invoke-virtual {v3, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v10

    .line 63
    check-cast v10, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 64
    .line 65
    if-eqz v10, :cond_0

    .line 66
    .line 67
    iget-object v11, v0, LI9/y;->a:LK9/h;

    .line 68
    .line 69
    iget-object v11, v11, LK9/h;->f:Ljava/util/Map;

    .line 70
    .line 71
    invoke-interface {v11, v9, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    :cond_0
    new-instance v9, Ljava/util/ArrayList;

    .line 75
    .line 76
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 77
    .line 78
    .line 79
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 80
    .line 81
    .line 82
    move-result-object v7

    .line 83
    :cond_1
    :goto_1
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 84
    .line 85
    .line 86
    move-result v10

    .line 87
    if-eqz v10, :cond_5

    .line 88
    .line 89
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v10

    .line 93
    check-cast v10, Ljava/lang/String;

    .line 94
    .line 95
    invoke-virtual {v4, v10}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v10

    .line 99
    check-cast v10, LK9/j$a;

    .line 100
    .line 101
    if-eqz v10, :cond_4

    .line 102
    .line 103
    iget-object v10, v10, LK9/j$a;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 104
    .line 105
    if-eqz v10, :cond_4

    .line 106
    .line 107
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v11

    .line 111
    if-nez v11, :cond_3

    .line 112
    .line 113
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v11

    .line 117
    if-nez v11, :cond_3

    .line 118
    .line 119
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUniversalCloudLibraryId()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v11

    .line 123
    if-nez v11, :cond_3

    .line 124
    .line 125
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 126
    .line 127
    .line 128
    move-result-object v11

    .line 129
    if-eqz v11, :cond_2

    .line 130
    .line 131
    invoke-virtual {v11}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v11

    .line 135
    goto :goto_2

    .line 136
    :cond_2
    move-object v11, v8

    .line 137
    :goto_2
    if-nez v11, :cond_3

    .line 138
    .line 139
    invoke-virtual {v10}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    goto :goto_3

    .line 146
    :cond_3
    move-object v14, v11

    .line 147
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 148
    .line 149
    .line 150
    move-result-object v11

    .line 151
    invoke-virtual {v11}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v12

    .line 155
    const-string v11, "toString(...)"

    .line 156
    .line 157
    invoke-static {v12, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 161
    .line 162
    .line 163
    move-result-object v13

    .line 164
    invoke-virtual {v13}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v13

    .line 168
    invoke-static {v13, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    new-instance v18, LK9/g;

    .line 172
    .line 173
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 174
    .line 175
    .line 176
    move-result-object v15

    .line 177
    move-object/from16 v16, v10

    .line 178
    .line 179
    move-object/from16 v11, v18

    .line 180
    .line 181
    invoke-direct/range {v11 .. v16}, LK9/g;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 182
    .line 183
    .line 184
    move-object/from16 v16, v12

    .line 185
    .line 186
    move-object/from16 v17, v13

    .line 187
    .line 188
    iget-object v10, v0, LI9/y;->a:LK9/h;

    .line 189
    .line 190
    iget-object v10, v10, LK9/h;->c:Ljava/util/LinkedHashMap;

    .line 191
    .line 192
    invoke-interface {v10, v14, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    new-instance v15, Lo8/a$a;

    .line 196
    .line 197
    sget-object v19, Lo8/f$c;->a:Lo8/f$c;

    .line 198
    .line 199
    const/16 v20, 0x0

    .line 200
    .line 201
    move-object/from16 v18, v11

    .line 202
    .line 203
    invoke-direct/range {v15 .. v20}, Lo8/a$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Lo8/f;Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    goto :goto_4

    .line 207
    :cond_4
    :goto_3
    move-object v15, v8

    .line 208
    :goto_4
    if-eqz v15, :cond_1

    .line 209
    .line 210
    invoke-virtual {v9, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    goto/16 :goto_1

    .line 214
    .line 215
    :cond_5
    invoke-static {v9, v6}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 216
    .line 217
    .line 218
    goto/16 :goto_0

    .line 219
    .line 220
    :cond_6
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 221
    .line 222
    .line 223
    move-result v2

    .line 224
    if-nez v2, :cond_7

    .line 225
    .line 226
    new-instance v2, Lo8/h;

    .line 227
    .line 228
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 229
    .line 230
    .line 231
    move-result-wide v3

    .line 232
    const-string v7, "Rev"

    .line 233
    .line 234
    invoke-static {v3, v4, v7}, LC3/J;->b(JLjava/lang/String;)Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v3

    .line 238
    invoke-direct {v2, v3, v6}, Lo8/h;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v0, v2, v8}, LI9/y;->b(Lo8/h;Lci/c;)V

    .line 242
    .line 243
    .line 244
    :cond_7
    invoke-virtual {v1}, LK9/j;->b()LK9/i;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    invoke-virtual {v0}, LK9/i;->a()I

    .line 249
    .line 250
    .line 251
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 252
    .line 253
    .line 254
    return-void
.end method

.method public final b(Lo8/h;Lci/c;)V
    .locals 5

    .line 1
    invoke-static {}, LBd/c;->i()Lci/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz p2, :cond_1

    .line 6
    .line 7
    invoke-virtual {p2}, Lci/c;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance v1, Lo8/a$f;

    .line 15
    .line 16
    invoke-direct {v1, p2}, Lo8/a$f;-><init>(Lci/c;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    :cond_1
    :goto_0
    iget-object p2, p1, Lo8/h;->b:Ljava/util/List;

    .line 23
    .line 24
    check-cast p2, Ljava/util/Collection;

    .line 25
    .line 26
    invoke-virtual {v0, p2}, Lci/b;->addAll(Ljava/util/Collection;)Z

    .line 27
    .line 28
    .line 29
    invoke-static {v0}, LBd/c;->d(Lci/b;)Lci/b;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-virtual {p2}, Lci/b;->isEmpty()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_7

    .line 38
    .line 39
    iget-object v0, p0, LI9/y;->a:LK9/h;

    .line 40
    .line 41
    iget-object v0, v0, LK9/h;->b:Lo8/b;

    .line 42
    .line 43
    new-instance v1, Lo8/h;

    .line 44
    .line 45
    iget-object p1, p1, Lo8/h;->a:Ljava/lang/String;

    .line 46
    .line 47
    invoke-direct {v1, p1, p2}, Lo8/h;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 48
    .line 49
    .line 50
    invoke-interface {v0, v1}, Lo8/b;->e(Lo8/h;)V

    .line 51
    .line 52
    .line 53
    new-instance p1, Ljava/util/ArrayList;

    .line 54
    .line 55
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 56
    .line 57
    .line 58
    const/4 v0, 0x0

    .line 59
    invoke-virtual {p2, v0}, Lci/b;->listIterator(I)Ljava/util/ListIterator;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    :cond_2
    :goto_1
    move-object v0, p2

    .line 64
    check-cast v0, Lci/b$b;

    .line 65
    .line 66
    invoke-virtual {v0}, Lci/b$b;->hasNext()Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-eqz v1, :cond_3

    .line 71
    .line 72
    invoke-virtual {v0}, Lci/b$b;->next()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    instance-of v1, v0, Lo8/a$a;

    .line 77
    .line 78
    if-eqz v1, :cond_2

    .line 79
    .line 80
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_3
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    :cond_4
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 89
    .line 90
    .line 91
    move-result p2

    .line 92
    if-eqz p2, :cond_6

    .line 93
    .line 94
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    check-cast p2, Lo8/a$a;

    .line 99
    .line 100
    iget-object p2, p2, Lo8/a$a;->c:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast p2, LK9/g;

    .line 103
    .line 104
    iget-object v0, p0, LI9/y;->a:LK9/h;

    .line 105
    .line 106
    iget-object v0, v0, LK9/h;->d:Ljava/util/HashMap;

    .line 107
    .line 108
    iget-object v1, p2, LK9/g;->c:Ljava/lang/String;

    .line 109
    .line 110
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    if-nez v0, :cond_4

    .line 115
    .line 116
    iget-object v0, p2, LK9/g;->d:Ljava/lang/Long;

    .line 117
    .line 118
    if-eqz v0, :cond_5

    .line 119
    .line 120
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 121
    .line 122
    .line 123
    move-result-wide v1

    .line 124
    const-wide/16 v3, 0x0

    .line 125
    .line 126
    cmp-long v1, v1, v3

    .line 127
    .line 128
    if-lez v1, :cond_5

    .line 129
    .line 130
    iget-object v1, p0, LI9/y;->a:LK9/h;

    .line 131
    .line 132
    iget-object v1, v1, LK9/h;->d:Ljava/util/HashMap;

    .line 133
    .line 134
    iget-object p2, p2, LK9/g;->c:Ljava/lang/String;

    .line 135
    .line 136
    invoke-interface {v1, p2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    goto :goto_2

    .line 140
    :cond_5
    invoke-virtual {p2}, LK9/g;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    goto :goto_2

    .line 144
    :cond_6
    iget-object p1, p0, LI9/y;->a:LK9/h;

    .line 145
    .line 146
    iget-object p1, p1, LK9/h;->b:Lo8/b;

    .line 147
    .line 148
    invoke-interface {p1}, Lo8/b;->size()I

    .line 149
    .line 150
    .line 151
    iget-object p1, p0, LI9/y;->a:LK9/h;

    .line 152
    .line 153
    iget-object p1, p1, LK9/h;->d:Ljava/util/HashMap;

    .line 154
    .line 155
    invoke-interface {p1}, Ljava/util/Map;->size()I

    .line 156
    .line 157
    .line 158
    iget-object p0, p0, LI9/y;->a:LK9/h;

    .line 159
    .line 160
    iget-object p0, p0, LK9/h;->b:Lo8/b;

    .line 161
    .line 162
    invoke-static {p0}, LI9/y;->d(Lo8/b;)V

    .line 163
    .line 164
    .line 165
    :cond_7
    return-void
.end method

.method public final c()Ljava/util/ArrayList;
    .locals 6

    .line 1
    iget-object v0, p0, LI9/y;->a:LK9/h;

    .line 2
    .line 3
    iget-object v0, v0, LK9/h;->b:Lo8/b;

    .line 4
    .line 5
    invoke-interface {v0}, Lo8/b;->b()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/Iterable;

    .line 10
    .line 11
    new-instance v1, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_4

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, LK9/g;

    .line 31
    .line 32
    iget-object v3, v2, LK9/g;->d:Ljava/lang/Long;

    .line 33
    .line 34
    invoke-static {v3}, LGj/r;->i(Ljava/lang/Long;)Ljava/lang/Long;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    if-nez v3, :cond_3

    .line 39
    .line 40
    iget-object v2, v2, LK9/g;->e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 41
    .line 42
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    const/4 v4, 0x0

    .line 47
    if-eqz v3, :cond_1

    .line 48
    .line 49
    iget-object v5, p0, LI9/y;->a:LK9/h;

    .line 50
    .line 51
    iget-object v5, v5, LK9/h;->d:Ljava/util/HashMap;

    .line 52
    .line 53
    invoke-interface {v5, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    check-cast v3, Ljava/lang/Long;

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_1
    move-object v3, v4

    .line 61
    :goto_1
    invoke-static {v3}, LGj/r;->i(Ljava/lang/Long;)Ljava/lang/Long;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    if-nez v3, :cond_3

    .line 66
    .line 67
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    if-eqz v2, :cond_2

    .line 78
    .line 79
    iget-object v3, p0, LI9/y;->a:LK9/h;

    .line 80
    .line 81
    iget-object v3, v3, LK9/h;->d:Ljava/util/HashMap;

    .line 82
    .line 83
    invoke-interface {v3, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    check-cast v2, Ljava/lang/Long;

    .line 88
    .line 89
    :cond_2
    move-object v3, v4

    .line 90
    :cond_3
    if-eqz v3, :cond_0

    .line 91
    .line 92
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 97
    .line 98
    .line 99
    return-object v1
.end method

.method public final e(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LI9/y;->a:LK9/h;

    .line 2
    .line 3
    iget-object p0, p0, LK9/h;->b:Lo8/b;

    .line 4
    .line 5
    invoke-interface {p0}, Lo8/b;->getMetadata()Ljava/util/Map;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Ljava/lang/String;

    .line 14
    .line 15
    return-object p0
.end method

.method public final f(II)V
    .locals 7

    .line 1
    iget-object v0, p0, LI9/y;->a:LK9/h;

    .line 2
    .line 3
    iget-object v0, v0, LK9/h;->b:Lo8/b;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lo8/b;->d(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, LK9/g;

    .line 10
    .line 11
    if-eqz v0, :cond_4

    .line 12
    .line 13
    if-ge p1, p2, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    add-int/lit8 p2, p2, -0x1

    .line 17
    .line 18
    :goto_0
    if-gez p2, :cond_1

    .line 19
    .line 20
    sget-object p1, Lo8/f$b;->a:Lo8/f$b;

    .line 21
    .line 22
    :goto_1
    move-object v4, p1

    .line 23
    goto :goto_2

    .line 24
    :cond_1
    iget-object p1, p0, LI9/y;->a:LK9/h;

    .line 25
    .line 26
    iget-object p1, p1, LK9/h;->b:Lo8/b;

    .line 27
    .line 28
    invoke-interface {p1, p2}, Lo8/b;->d(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, LK9/g;

    .line 33
    .line 34
    if-eqz p1, :cond_3

    .line 35
    .line 36
    iget-object p2, p0, LI9/y;->a:LK9/h;

    .line 37
    .line 38
    iget-object p2, p2, LK9/h;->b:Lo8/b;

    .line 39
    .line 40
    iget-object p1, p1, LK9/g;->a:Ljava/lang/String;

    .line 41
    .line 42
    invoke-interface {p2, p1}, Lo8/b;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    if-nez p1, :cond_2

    .line 47
    .line 48
    return-void

    .line 49
    :cond_2
    new-instance p2, Lo8/f$a;

    .line 50
    .line 51
    invoke-direct {p2, p1}, Lo8/f$a;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    move-object v4, p2

    .line 55
    goto :goto_2

    .line 56
    :cond_3
    sget-object p1, Lo8/f$c;->a:Lo8/f$c;

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :goto_2
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    const-string p1, "toString(...)"

    .line 68
    .line 69
    invoke-static {v3, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    iget-object p0, p0, LI9/y;->a:LK9/h;

    .line 73
    .line 74
    iget-object p0, p0, LK9/h;->b:Lo8/b;

    .line 75
    .line 76
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 77
    .line 78
    .line 79
    move-result-wide p1

    .line 80
    new-instance v1, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    const-string v2, "Rev"

    .line 83
    .line 84
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    const-string p2, "revisionId"

    .line 95
    .line 96
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    iget-object v2, v0, LK9/g;->a:Ljava/lang/String;

    .line 100
    .line 101
    const-string p2, "position"

    .line 102
    .line 103
    invoke-static {v4, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    new-instance p2, Lo8/h;

    .line 107
    .line 108
    new-instance v1, Lo8/a$c;

    .line 109
    .line 110
    const/4 v5, 0x0

    .line 111
    const/4 v6, 0x0

    .line 112
    invoke-direct/range {v1 .. v6}, Lo8/a$c;-><init>(Ljava/lang/String;Ljava/lang/String;Lo8/f;Ljava/lang/String;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    invoke-static {v1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-direct {p2, p1, v0}, Lo8/h;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 120
    .line 121
    .line 122
    invoke-interface {p0, p2}, Lo8/b;->e(Lo8/h;)V

    .line 123
    .line 124
    .line 125
    return-void

    .line 126
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 127
    .line 128
    const-string p1, "Attempt to move an item that no longer exists!"

    .line 129
    .line 130
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    throw p0
.end method

.method public final g()I
    .locals 0

    .line 1
    iget-object p0, p0, LI9/y;->a:LK9/h;

    .line 2
    .line 3
    iget-object p0, p0, LK9/h;->b:Lo8/b;

    .line 4
    .line 5
    invoke-interface {p0}, Lo8/b;->size()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final h(Ljava/util/List;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Iterable;

    .line 2
    .line 3
    new-instance v0, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_2

    .line 17
    .line 18
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Ljava/lang/Number;

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    iget-object v2, p0, LI9/y;->a:LK9/h;

    .line 29
    .line 30
    iget-object v2, v2, LK9/h;->b:Lo8/b;

    .line 31
    .line 32
    invoke-interface {v2, v1}, Lo8/b;->d(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, LK9/g;

    .line 37
    .line 38
    const/4 v2, 0x0

    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    new-instance v3, Lo8/a$d;

    .line 42
    .line 43
    iget-object v1, v1, LK9/g;->a:Ljava/lang/String;

    .line 44
    .line 45
    const/16 v4, 0xe

    .line 46
    .line 47
    invoke-direct {v3, v4, v2, v1, v2}, Lo8/a$d;-><init>(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    move-object v2, v3

    .line 51
    :cond_1
    if-eqz v2, :cond_0

    .line 52
    .line 53
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-nez p1, :cond_3

    .line 62
    .line 63
    iget-object p0, p0, LI9/y;->a:LK9/h;

    .line 64
    .line 65
    iget-object p0, p0, LK9/h;->b:Lo8/b;

    .line 66
    .line 67
    new-instance p1, Lo8/h;

    .line 68
    .line 69
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 70
    .line 71
    .line 72
    move-result-wide v1

    .line 73
    const-string v3, "Rev"

    .line 74
    .line 75
    invoke-static {v1, v2, v3}, LC3/J;->b(JLjava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-direct {p1, v1, v0}, Lo8/h;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 80
    .line 81
    .line 82
    invoke-interface {p0, p1}, Lo8/b;->e(Lo8/h;)V

    .line 83
    .line 84
    .line 85
    :cond_3
    return-void
.end method

.method public final i(Lci/c;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Lci/c;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, LI9/y;->a:LK9/h;

    .line 8
    .line 9
    iget-object p0, p0, LK9/h;->b:Lo8/b;

    .line 10
    .line 11
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    new-instance v2, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    const-string v3, "Rev"

    .line 18
    .line 19
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v1, "revisionId"

    .line 30
    .line 31
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    new-instance v1, Lo8/h;

    .line 35
    .line 36
    new-instance v2, Lo8/a$f;

    .line 37
    .line 38
    invoke-direct {v2, p1}, Lo8/a$f;-><init>(Lci/c;)V

    .line 39
    .line 40
    .line 41
    invoke-static {v2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-direct {v1, v0, p1}, Lo8/h;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 46
    .line 47
    .line 48
    invoke-interface {p0, v1}, Lo8/b;->e(Lo8/h;)V

    .line 49
    .line 50
    .line 51
    :cond_0
    return-void
.end method
