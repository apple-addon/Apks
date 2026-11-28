.class public final LG9/s;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class v0, LG9/s;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, LG9/s;->a:Ljava/lang/String;

    .line 11
    .line 12
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, LG9/s;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 18
    .line 19
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, LG9/s;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 25
    .line 26
    return-void
.end method

.method public static d(Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_0

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->getResults()Lcom/apple/android/music/mediaapi/models/anthem/Results;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/anthem/Results;->getEdit()Lcom/apple/android/music/mediaapi/models/anthem/Edit;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/anthem/Edit;->getRevision()Lcom/apple/android/music/mediaapi/models/anthem/Revision;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object v1, v0

    .line 22
    :goto_0
    const/4 v2, 0x0

    .line 23
    if-eqz p0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->getResults()Lcom/apple/android/music/mediaapi/models/anthem/Results;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    if-eqz v3, :cond_1

    .line 30
    .line 31
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/anthem/Results;->getEdit()Lcom/apple/android/music/mediaapi/models/anthem/Edit;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    if-eqz v3, :cond_1

    .line 36
    .line 37
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/anthem/Edit;->getRevision()Lcom/apple/android/music/mediaapi/models/anthem/Revision;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    if-eqz v3, :cond_1

    .line 42
    .line 43
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/anthem/Revision;->getOperations()Ljava/util/ArrayList;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    if-eqz v3, :cond_1

    .line 48
    .line 49
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    check-cast v3, Lcom/apple/android/music/mediaapi/models/anthem/Operation;

    .line 54
    .line 55
    if-eqz v3, :cond_1

    .line 56
    .line 57
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/anthem/Operation;->getAction()I

    .line 58
    .line 59
    .line 60
    :cond_1
    if-eqz p0, :cond_2

    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->getResults()Lcom/apple/android/music/mediaapi/models/anthem/Results;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    if-eqz v3, :cond_2

    .line 67
    .line 68
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/anthem/Results;->getSession()Lcom/apple/android/music/mediaapi/models/anthem/Session;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    goto :goto_1

    .line 73
    :cond_2
    move-object v3, v0

    .line 74
    :goto_1
    if-eqz p0, :cond_3

    .line 75
    .line 76
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->getResults()Lcom/apple/android/music/mediaapi/models/anthem/Results;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    if-eqz v4, :cond_3

    .line 81
    .line 82
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/anthem/Results;->getWith()Lcom/apple/android/music/mediaapi/models/anthem/With;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    if-eqz v4, :cond_3

    .line 87
    .line 88
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/anthem/With;->getSuggestedEdits()Lcom/apple/android/music/mediaapi/models/anthem/SuggestedEdits;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    if-eqz v4, :cond_3

    .line 93
    .line 94
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/anthem/SuggestedEdits;->getEdits()Ljava/util/ArrayList;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    if-eqz v4, :cond_3

    .line 99
    .line 100
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    check-cast v4, Lcom/apple/android/music/mediaapi/models/anthem/Edits;

    .line 105
    .line 106
    goto :goto_2

    .line 107
    :cond_3
    move-object v4, v0

    .line 108
    :goto_2
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    if-eqz p0, :cond_4

    .line 112
    .line 113
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->getResults()Lcom/apple/android/music/mediaapi/models/anthem/Results;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    :cond_4
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    if-eqz v1, :cond_5

    .line 121
    .line 122
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/anthem/Revision;->getId()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    :cond_5
    if-eqz v1, :cond_6

    .line 126
    .line 127
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/anthem/Revision;->getOperations()Ljava/util/ArrayList;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    if-eqz v0, :cond_6

    .line 132
    .line 133
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 134
    .line 135
    .line 136
    :cond_6
    if-eqz v3, :cond_7

    .line 137
    .line 138
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/anthem/Session;->getId()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    :cond_7
    if-eqz v4, :cond_8

    .line 142
    .line 143
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/anthem/Edits;->getDisplayText()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    :cond_8
    if-eqz p0, :cond_9

    .line 147
    .line 148
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->getResults()Lcom/apple/android/music/mediaapi/models/anthem/Results;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    if-eqz v0, :cond_9

    .line 153
    .line 154
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/anthem/Results;->getEdit()Lcom/apple/android/music/mediaapi/models/anthem/Edit;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    if-eqz v0, :cond_9

    .line 159
    .line 160
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/anthem/Edit;->getRationale()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    :cond_9
    if-eqz p0, :cond_a

    .line 164
    .line 165
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    :cond_a
    if-eqz p0, :cond_b

    .line 170
    .line 171
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->getResults()Lcom/apple/android/music/mediaapi/models/anthem/Results;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    if-eqz v0, :cond_b

    .line 176
    .line 177
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/anthem/Results;->getSafety()Lcom/apple/android/music/mediaapi/models/anthem/Safety;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    if-eqz v0, :cond_b

    .line 182
    .line 183
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/anthem/Safety;->getText()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    :cond_b
    if-eqz p0, :cond_c

    .line 187
    .line 188
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->getResults()Lcom/apple/android/music/mediaapi/models/anthem/Results;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    if-eqz v0, :cond_c

    .line 193
    .line 194
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/anthem/Results;->getSafety()Lcom/apple/android/music/mediaapi/models/anthem/Safety;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    if-eqz v0, :cond_c

    .line 199
    .line 200
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/anthem/Safety;->getLinks()Ljava/util/ArrayList;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    if-eqz v0, :cond_c

    .line 205
    .line 206
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    check-cast v0, Lcom/apple/android/music/mediaapi/models/anthem/Link;

    .line 211
    .line 212
    if-eqz v0, :cond_c

    .line 213
    .line 214
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/anthem/Link;->getText()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    :cond_c
    if-eqz p0, :cond_d

    .line 218
    .line 219
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 220
    .line 221
    .line 222
    move-result-object p0

    .line 223
    if-eqz p0, :cond_d

    .line 224
    .line 225
    array-length v0, p0

    .line 226
    :goto_3
    if-ge v2, v0, :cond_d

    .line 227
    .line 228
    aget-object v1, p0, v2

    .line 229
    .line 230
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/Error;->getStatus()Ljava/lang/Integer;

    .line 231
    .line 232
    .line 233
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/Error;->getCode()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/Error;->getTitle()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/Error;->getDetail()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    add-int/lit8 v2, v2, 0x1

    .line 243
    .line 244
    goto :goto_3

    .line 245
    :cond_d
    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;Lgi/c;)Ljava/io/Serializable;
    .locals 5

    .line 1
    instance-of v0, p2, LG9/o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LG9/o;

    .line 7
    .line 8
    iget v1, v0, LG9/o;->d:I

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
    iput v1, v0, LG9/o;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LG9/o;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LG9/o;-><init>(LG9/s;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LG9/o;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LG9/o;->d:I

    .line 30
    .line 31
    sget-object v3, Lbi/y;->a:Lbi/y;

    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v4, :cond_1

    .line 37
    .line 38
    iget-object p0, v0, LG9/o;->a:LG9/s;

    .line 39
    .line 40
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 56
    .line 57
    .line 58
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    invoke-virtual {p2}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    sget-object p2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 66
    .line 67
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApi()Lw9/a;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    iput-object p0, v0, LG9/o;->a:LG9/s;

    .line 72
    .line 73
    iput v4, v0, LG9/o;->d:I

    .line 74
    .line 75
    const-string v2, "songs"

    .line 76
    .line 77
    invoke-interface {p2, v2, p1, v3, v0}, Lw9/a;->H(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    if-ne p2, v1, :cond_3

    .line 82
    .line 83
    return-object v1

    .line 84
    :cond_3
    :goto_1
    check-cast p2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 85
    .line 86
    iget-object p0, p0, LG9/s;->a:Ljava/lang/String;

    .line 87
    .line 88
    if-eqz p2, :cond_4

    .line 89
    .line 90
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    if-eqz p0, :cond_4

    .line 95
    .line 96
    array-length p0, p0

    .line 97
    new-instance p1, Ljava/lang/Integer;

    .line 98
    .line 99
    invoke-direct {p1, p0}, Ljava/lang/Integer;-><init>(I)V

    .line 100
    .line 101
    .line 102
    :cond_4
    const/4 p0, 0x0

    .line 103
    if-eqz p2, :cond_5

    .line 104
    .line 105
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    if-nez p1, :cond_6

    .line 110
    .line 111
    :cond_5
    new-array p1, p0, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 112
    .line 113
    :cond_6
    if-eqz p2, :cond_7

    .line 114
    .line 115
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getIdsToIndex()Ljava/util/Map;

    .line 116
    .line 117
    .line 118
    move-result-object p2

    .line 119
    goto :goto_2

    .line 120
    :cond_7
    const/4 p2, 0x0

    .line 121
    :goto_2
    if-eqz p2, :cond_8

    .line 122
    .line 123
    invoke-interface {p2}, Ljava/util/Map;->size()I

    .line 124
    .line 125
    .line 126
    move-result p2

    .line 127
    new-instance v0, Ljava/lang/Integer;

    .line 128
    .line 129
    invoke-direct {v0, p2}, Ljava/lang/Integer;-><init>(I)V

    .line 130
    .line 131
    .line 132
    :cond_8
    array-length p2, p1

    .line 133
    if-nez p2, :cond_9

    .line 134
    .line 135
    return-object v3

    .line 136
    :cond_9
    new-instance p2, Ljava/util/ArrayList;

    .line 137
    .line 138
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 139
    .line 140
    .line 141
    array-length v0, p1

    .line 142
    :goto_3
    if-ge p0, v0, :cond_b

    .line 143
    .line 144
    aget-object v1, p1, p0

    .line 145
    .line 146
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    if-eqz v2, :cond_a

    .line 151
    .line 152
    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    :cond_a
    add-int/lit8 p0, p0, 0x1

    .line 156
    .line 157
    goto :goto_3

    .line 158
    :cond_b
    const/16 p0, 0xa

    .line 159
    .line 160
    invoke-static {p2, p0}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 161
    .line 162
    .line 163
    move-result p0

    .line 164
    invoke-static {p0}, Lbi/G;->n(I)I

    .line 165
    .line 166
    .line 167
    move-result p0

    .line 168
    const/16 p1, 0x10

    .line 169
    .line 170
    if-ge p0, p1, :cond_c

    .line 171
    .line 172
    move p0, p1

    .line 173
    :cond_c
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 174
    .line 175
    invoke-direct {p1, p0}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 179
    .line 180
    .line 181
    move-result-object p0

    .line 182
    :goto_4
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 183
    .line 184
    .line 185
    move-result p2

    .line 186
    if-eqz p2, :cond_d

    .line 187
    .line 188
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object p2

    .line 192
    move-object v0, p2

    .line 193
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 194
    .line 195
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 200
    .line 201
    .line 202
    invoke-interface {p1, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    goto :goto_4

    .line 206
    :cond_d
    return-object p1
.end method

.method public final b(Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p1, LG9/p;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LG9/p;

    .line 7
    .line 8
    iget v1, v0, LG9/p;->c:I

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
    iput v1, v0, LG9/p;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LG9/p;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LG9/p;-><init>(LG9/s;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LG9/p;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, LG9/p;->c:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-static {}, LE/a;->h()Lw9/a;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    iput v2, v0, LG9/p;->c:I

    .line 56
    .line 57
    sget-object v1, Lbi/y;->a:Lbi/y;

    .line 58
    .line 59
    check-cast p0, Lw9/Q;

    .line 60
    .line 61
    invoke-virtual {p0, v1, v0}, Lw9/Q;->A0(Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    if-ne p0, p1, :cond_3

    .line 66
    .line 67
    return-object p1

    .line 68
    :cond_3
    :goto_1
    check-cast p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;

    .line 69
    .line 70
    return-object p0
.end method

.method public final c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Lgi/c;)Ljava/lang/Object;
    .locals 10

    .line 1
    instance-of p1, p5, LG9/q;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    move-object p1, p5

    .line 6
    check-cast p1, LG9/q;

    .line 7
    .line 8
    iget v0, p1, LG9/q;->d:I

    .line 9
    .line 10
    const/high16 v1, -0x80000000

    .line 11
    .line 12
    and-int v2, v0, v1

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    sub-int/2addr v0, v1

    .line 17
    iput v0, p1, LG9/q;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p1, LG9/q;

    .line 21
    .line 22
    invoke-direct {p1, p0, p5}, LG9/q;-><init>(LG9/s;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p5, p1, LG9/q;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, p1, LG9/q;->d:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    iget-object p0, p1, LG9/q;->a:LG9/s;

    .line 37
    .line 38
    invoke-static {p5}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p5}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 54
    .line 55
    .line 56
    move-result-object p5

    .line 57
    invoke-virtual {p5}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    invoke-static {}, LE/a;->h()Lw9/a;

    .line 61
    .line 62
    .line 63
    move-result-object p5

    .line 64
    new-instance v4, Lcom/apple/android/music/mediaapi/models/anthem/InitializeActionAnthem;

    .line 65
    .line 66
    new-instance v1, Ljava/util/ArrayList;

    .line 67
    .line 68
    if-nez p4, :cond_3

    .line 69
    .line 70
    sget-object p4, Lbi/x;->a:Lbi/x;

    .line 71
    .line 72
    :cond_3
    check-cast p4, Ljava/util/Collection;

    .line 73
    .line 74
    invoke-direct {v1, p4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 75
    .line 76
    .line 77
    invoke-direct {v4, p2, v1, p3}, Lcom/apple/android/music/mediaapi/models/anthem/InitializeActionAnthem;-><init>(Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    new-instance v3, Lcom/apple/android/music/mediaapi/models/anthem/AnthemRequest;

    .line 81
    .line 82
    const/4 v6, 0x0

    .line 83
    const/4 v7, 0x0

    .line 84
    const/4 v5, 0x0

    .line 85
    const/16 v8, 0xe

    .line 86
    .line 87
    const/4 v9, 0x0

    .line 88
    invoke-direct/range {v3 .. v9}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemRequest;-><init>(Lcom/apple/android/music/mediaapi/models/anthem/InitializeActionAnthem;Lcom/apple/android/music/mediaapi/models/anthem/Form;Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 89
    .line 90
    .line 91
    sget-object p2, Lgk/c;->d:Lgk/c$a;

    .line 92
    .line 93
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    .line 95
    .line 96
    sget-object p3, Lcom/apple/android/music/mediaapi/models/anthem/AnthemRequest;->Companion:Lcom/apple/android/music/mediaapi/models/anthem/AnthemRequest$Companion;

    .line 97
    .line 98
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemRequest$Companion;->serializer()Lbk/c;

    .line 99
    .line 100
    .line 101
    move-result-object p3

    .line 102
    invoke-virtual {p2, p3, v3}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    sget-object p3, Ljk/w;->e:Ljava/util/regex/Pattern;

    .line 107
    .line 108
    const-string p3, "application/json"

    .line 109
    .line 110
    invoke-static {p3}, Ljk/w$a;->b(Ljava/lang/String;)Ljk/w;

    .line 111
    .line 112
    .line 113
    move-result-object p3

    .line 114
    invoke-static {p2, p3}, Ljk/C$a;->b(Ljava/lang/String;Ljk/w;)Ljk/B;

    .line 115
    .line 116
    .line 117
    move-result-object p2

    .line 118
    iput-object p0, p1, LG9/q;->a:LG9/s;

    .line 119
    .line 120
    iput v2, p1, LG9/q;->d:I

    .line 121
    .line 122
    check-cast p5, Lw9/Q;

    .line 123
    .line 124
    invoke-virtual {p5, p2, p1}, Lw9/Q;->H0(Ljk/B;Lgi/c;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object p5

    .line 128
    if-ne p5, v0, :cond_4

    .line 129
    .line 130
    return-object v0

    .line 131
    :cond_4
    :goto_1
    check-cast p5, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;

    .line 132
    .line 133
    if-eqz p5, :cond_5

    .line 134
    .line 135
    invoke-virtual {p0, p5}, LG9/s;->f(Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;)V

    .line 136
    .line 137
    .line 138
    :cond_5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 139
    .line 140
    .line 141
    invoke-static {p5}, LG9/s;->d(Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;)V

    .line 142
    .line 143
    .line 144
    return-object p5
.end method

.method public final e(Ljava/lang/String;LK9/a;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object/from16 p1, p9

    .line 2
    .line 3
    move-object/from16 v0, p10

    .line 4
    .line 5
    instance-of v1, v0, LG9/r;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    move-object v1, v0

    .line 10
    check-cast v1, LG9/r;

    .line 11
    .line 12
    iget v2, v1, LG9/r;->d:I

    .line 13
    .line 14
    const/high16 v3, -0x80000000

    .line 15
    .line 16
    and-int v4, v2, v3

    .line 17
    .line 18
    if-eqz v4, :cond_0

    .line 19
    .line 20
    sub-int/2addr v2, v3

    .line 21
    iput v2, v1, LG9/r;->d:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v1, LG9/r;

    .line 25
    .line 26
    invoke-direct {v1, p0, v0}, LG9/r;-><init>(LG9/s;Lgi/c;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v0, v1, LG9/r;->b:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v3, v1, LG9/r;->d:I

    .line 34
    .line 35
    const/4 v4, 0x1

    .line 36
    if-eqz v3, :cond_2

    .line 37
    .line 38
    if-ne v3, v4, :cond_1

    .line 39
    .line 40
    iget-object p0, v1, LG9/r;->a:LG9/s;

    .line 41
    .line 42
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto/16 :goto_2

    .line 46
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
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    invoke-static {}, LE/a;->h()Lw9/a;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    new-instance v6, Lcom/apple/android/music/mediaapi/models/anthem/InitializeActionAnthem;

    .line 70
    .line 71
    new-instance v3, Ljava/util/ArrayList;

    .line 72
    .line 73
    if-nez p5, :cond_3

    .line 74
    .line 75
    sget-object v5, Lbi/x;->a:Lbi/x;

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_3
    move-object/from16 v5, p5

    .line 79
    .line 80
    :goto_1
    check-cast v5, Ljava/util/Collection;

    .line 81
    .line 82
    invoke-direct {v3, v5}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 83
    .line 84
    .line 85
    move-object/from16 v7, p4

    .line 86
    .line 87
    invoke-direct {v6, p3, v3, v7}, Lcom/apple/android/music/mediaapi/models/anthem/InitializeActionAnthem;-><init>(Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    new-instance v5, Lcom/apple/android/music/mediaapi/models/anthem/AnthemRequest;

    .line 91
    .line 92
    new-instance v7, Lcom/apple/android/music/mediaapi/models/anthem/Form;

    .line 93
    .line 94
    move-object/from16 v3, p6

    .line 95
    .line 96
    move-object/from16 v8, p7

    .line 97
    .line 98
    invoke-direct {v7, v3, v8}, Lcom/apple/android/music/mediaapi/models/anthem/Form;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    const/4 v11, 0x0

    .line 102
    const/4 v9, 0x0

    .line 103
    const/16 v10, 0x8

    .line 104
    .line 105
    move-object/from16 v8, p8

    .line 106
    .line 107
    invoke-direct/range {v5 .. v11}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemRequest;-><init>(Lcom/apple/android/music/mediaapi/models/anthem/InitializeActionAnthem;Lcom/apple/android/music/mediaapi/models/anthem/Form;Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 108
    .line 109
    .line 110
    sget-object v3, Lgk/c;->d:Lgk/c$a;

    .line 111
    .line 112
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 113
    .line 114
    .line 115
    sget-object v6, Lcom/apple/android/music/mediaapi/models/anthem/AnthemRequest;->Companion:Lcom/apple/android/music/mediaapi/models/anthem/AnthemRequest$Companion;

    .line 116
    .line 117
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemRequest$Companion;->serializer()Lbk/c;

    .line 118
    .line 119
    .line 120
    move-result-object v6

    .line 121
    invoke-virtual {v3, v6, v5}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    sget-object v5, Ljk/w;->e:Ljava/util/regex/Pattern;

    .line 126
    .line 127
    const-string v5, "application/json"

    .line 128
    .line 129
    invoke-static {v5}, Ljk/w$a;->b(Ljava/lang/String;)Ljk/w;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    invoke-static {v3, v5}, Ljk/C$a;->b(Ljava/lang/String;Ljk/w;)Ljk/B;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    new-instance v5, Lci/c;

    .line 138
    .line 139
    invoke-direct {v5}, Lci/c;-><init>()V

    .line 140
    .line 141
    .line 142
    if-eqz p1, :cond_4

    .line 143
    .line 144
    const-string v6, "revision"

    .line 145
    .line 146
    invoke-virtual {v5, v6, p1}, Lci/c;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    check-cast p1, Ljava/lang/String;

    .line 151
    .line 152
    :cond_4
    iget-object p1, p0, LG9/s;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 153
    .line 154
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    check-cast p1, Ljava/lang/String;

    .line 159
    .line 160
    if-eqz p1, :cond_5

    .line 161
    .line 162
    const-string v6, "session"

    .line 163
    .line 164
    invoke-virtual {v5, v6, p1}, Lci/c;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    :cond_5
    invoke-virtual {v5}, Lci/c;->b()Lci/c;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    invoke-virtual {p2}, LK9/a;->getTitle()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v5

    .line 175
    iput-object p0, v1, LG9/r;->a:LG9/s;

    .line 176
    .line 177
    iput v4, v1, LG9/r;->d:I

    .line 178
    .line 179
    check-cast v0, Lw9/Q;

    .line 180
    .line 181
    invoke-virtual {v0, v5, p1, v3, v1}, Lw9/Q;->J0(Ljava/lang/String;Lci/c;Ljk/B;Lgi/c;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    if-ne v0, v2, :cond_6

    .line 186
    .line 187
    return-object v2

    .line 188
    :cond_6
    :goto_2
    check-cast v0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;

    .line 189
    .line 190
    iget-object p1, p0, LG9/s;->a:Ljava/lang/String;

    .line 191
    .line 192
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    invoke-virtual {p1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    if-eqz v0, :cond_a

    .line 200
    .line 201
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 202
    .line 203
    .line 204
    move-result-object p1

    .line 205
    invoke-virtual {p1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    invoke-virtual {p0, v0}, LG9/s;->f(Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->getResults()Lcom/apple/android/music/mediaapi/models/anthem/Results;

    .line 212
    .line 213
    .line 214
    move-result-object p1

    .line 215
    if-eqz p1, :cond_7

    .line 216
    .line 217
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/Results;->getEdit()Lcom/apple/android/music/mediaapi/models/anthem/Edit;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    if-eqz p1, :cond_7

    .line 222
    .line 223
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/Edit;->getRevision()Lcom/apple/android/music/mediaapi/models/anthem/Revision;

    .line 224
    .line 225
    .line 226
    move-result-object p1

    .line 227
    if-eqz p1, :cond_7

    .line 228
    .line 229
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/Revision;->getId()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    goto :goto_3

    .line 234
    :cond_7
    const/4 p1, 0x0

    .line 235
    :goto_3
    iget-object v1, p0, LG9/s;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 236
    .line 237
    if-eqz p1, :cond_9

    .line 238
    .line 239
    invoke-static {p1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 240
    .line 241
    .line 242
    move-result v2

    .line 243
    if-eqz v2, :cond_8

    .line 244
    .line 245
    goto :goto_4

    .line 246
    :cond_8
    invoke-virtual {v1, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 247
    .line 248
    .line 249
    :cond_9
    :goto_4
    iget-object p0, p0, LG9/s;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 250
    .line 251
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object p0

    .line 255
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object p1

    .line 259
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    :cond_a
    invoke-static {v0}, LG9/s;->d(Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;)V

    .line 266
    .line 267
    .line 268
    return-object v0
.end method

.method public final f(Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->getResults()Lcom/apple/android/music/mediaapi/models/anthem/Results;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/Results;->getSession()Lcom/apple/android/music/mediaapi/models/anthem/Session;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/Session;->getId()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object p1, v0

    .line 20
    :goto_0
    if-eqz p1, :cond_6

    .line 21
    .line 22
    invoke-static {p1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    iget-object p0, p0, LG9/s;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 30
    .line 31
    :cond_2
    invoke-virtual {p0, v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_3

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_3
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    if-eqz v1, :cond_2

    .line 43
    .line 44
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    move-object v1, v0

    .line 49
    check-cast v1, Ljava/lang/String;

    .line 50
    .line 51
    if-eqz v1, :cond_4

    .line 52
    .line 53
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_6

    .line 58
    .line 59
    :cond_4
    invoke-virtual {p0, v1, p1}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_5

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_5
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    if-eq v0, v1, :cond_4

    .line 71
    .line 72
    :cond_6
    :goto_1
    return-void
.end method
