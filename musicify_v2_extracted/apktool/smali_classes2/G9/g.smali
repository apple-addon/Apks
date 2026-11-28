.class public final LG9/g;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LG9/g$a;
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/util/LinkedHashMap;

.field public final c:Ljava/util/ArrayList;

.field public final d:LG9/s;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class v0, LG9/g;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, LG9/g;->a:Ljava/lang/String;

    .line 11
    .line 12
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, LG9/g;->b:Ljava/util/LinkedHashMap;

    .line 18
    .line 19
    new-instance v0, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, LG9/g;->c:Ljava/util/ArrayList;

    .line 25
    .line 26
    new-instance v0, LG9/s;

    .line 27
    .line 28
    invoke-direct {v0}, LG9/s;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, LG9/g;->d:LG9/s;

    .line 32
    .line 33
    return-void
.end method

.method public static b(Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;)LG9/f;
    .locals 5

    .line 1
    if-eqz p0, :cond_5

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->getResults()Lcom/apple/android/music/mediaapi/models/anthem/Results;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_5

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/Results;->getSafety()Lcom/apple/android/music/mediaapi/models/anthem/Safety;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_5

    .line 14
    .line 15
    new-instance v0, LG9/f;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/Safety;->getText()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const-string v2, ""

    .line 22
    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    move-object v1, v2

    .line 26
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/Safety;->getLinks()Ljava/util/ArrayList;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    const/4 v4, 0x0

    .line 31
    if-eqz v3, :cond_1

    .line 32
    .line 33
    invoke-static {v4, v3}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    check-cast v3, Lcom/apple/android/music/mediaapi/models/anthem/Link;

    .line 38
    .line 39
    if-eqz v3, :cond_1

    .line 40
    .line 41
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/anthem/Link;->getLabel()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    if-nez v3, :cond_2

    .line 46
    .line 47
    :cond_1
    move-object v3, v2

    .line 48
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/Safety;->getLinks()Ljava/util/ArrayList;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    if-eqz p0, :cond_4

    .line 53
    .line 54
    invoke-static {v4, p0}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    check-cast p0, Lcom/apple/android/music/mediaapi/models/anthem/Link;

    .line 59
    .line 60
    if-eqz p0, :cond_4

    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/Link;->getUrl()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    if-nez p0, :cond_3

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_3
    move-object v2, p0

    .line 70
    :cond_4
    :goto_0
    invoke-direct {v0, v1, v3, v2}, LG9/f;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    return-object v0

    .line 74
    :cond_5
    const/4 p0, 0x0

    .line 75
    return-object p0
.end method

.method public static c(LK9/a;Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;)LG9/b;
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    new-instance p0, LG9/b;

    .line 4
    .line 5
    sget-object p1, LK6/a;->ANTHEM_NETWORK:LK6/a;

    .line 6
    .line 7
    const-string v0, "Timeout"

    .line 8
    .line 9
    invoke-direct {p0, p1, v0}, LG9/b;-><init>(LK6/a;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    sget-object v0, LG9/g$a;->a:[I

    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    aget v0, v0, v1

    .line 20
    .line 21
    packed-switch v0, :pswitch_data_0

    .line 22
    .line 23
    .line 24
    new-instance p0, Lai/n;

    .line 25
    .line 26
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :pswitch_0
    sget-object v0, LK6/a;->ANTHEM_INIT:LK6/a;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :pswitch_1
    sget-object v0, LK6/a;->ANTHEM_QUICK_ACTION_TITLE:LK6/a;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :pswitch_2
    sget-object v0, LK6/a;->ANTHEM_QUICK_ACTION_REORDER:LK6/a;

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :pswitch_3
    sget-object v0, LK6/a;->ANTHEM_QUICK_ACTION_REFRESH:LK6/a;

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :pswitch_4
    sget-object v0, LK6/a;->ANTHEM_QUICK_ACTION_ADD:LK6/a;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :pswitch_5
    sget-object v0, LK6/a;->ANTHEM_QUERY:LK6/a;

    .line 46
    .line 47
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    if-eqz p1, :cond_1

    .line 52
    .line 53
    const/4 v1, 0x0

    .line 54
    invoke-static {v1, p1}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Error;

    .line 59
    .line 60
    if-eqz p1, :cond_1

    .line 61
    .line 62
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Error;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    new-instance v1, Ljava/lang/Exception;

    .line 66
    .line 67
    new-instance v2, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    const-string v3, "ErrorType:"

    .line 70
    .line 71
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    const-string v3, " , action = "

    .line 78
    .line 79
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    const-string p0, " ,  Message="

    .line 86
    .line 87
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    invoke-direct {v1, p0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    invoke-static {v1}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 101
    .line 102
    .line 103
    new-instance p0, LG9/b;

    .line 104
    .line 105
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Error;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    invoke-direct {p0, v0, p1}, LG9/b;-><init>(LK6/a;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    return-object p0

    .line 113
    :cond_1
    const/4 p0, 0x0

    .line 114
    return-object p0

    .line 115
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final a(Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;Lgi/c;)Ljava/lang/Object;
    .locals 13

    .line 1
    instance-of v0, p2, LG9/h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LG9/h;

    .line 7
    .line 8
    iget v1, v0, LG9/h;->e:I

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
    iput v1, v0, LG9/h;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LG9/h;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LG9/h;-><init>(LG9/g;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LG9/h;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LG9/h;->e:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    if-ne v2, v4, :cond_1

    .line 36
    .line 37
    iget-object p0, v0, LG9/h;->b:Lcom/apple/android/music/mediaapi/models/anthem/Revision;

    .line 38
    .line 39
    iget-object p1, v0, LG9/h;->a:LG9/g;

    .line 40
    .line 41
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    move-object v12, p1

    .line 45
    move-object p1, p0

    .line 46
    move-object p0, v12

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    if-eqz p1, :cond_12

    .line 60
    .line 61
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->getResults()Lcom/apple/android/music/mediaapi/models/anthem/Results;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    if-eqz p1, :cond_12

    .line 66
    .line 67
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/Results;->getEdit()Lcom/apple/android/music/mediaapi/models/anthem/Edit;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    if-eqz p1, :cond_12

    .line 72
    .line 73
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/Edit;->getRevision()Lcom/apple/android/music/mediaapi/models/anthem/Revision;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    if-eqz p1, :cond_12

    .line 78
    .line 79
    iput-object p0, v0, LG9/h;->a:LG9/g;

    .line 80
    .line 81
    iput-object p1, v0, LG9/h;->b:Lcom/apple/android/music/mediaapi/models/anthem/Revision;

    .line 82
    .line 83
    iput v4, v0, LG9/h;->e:I

    .line 84
    .line 85
    invoke-virtual {p0, p1, v0}, LG9/g;->i(Lcom/apple/android/music/mediaapi/models/anthem/Revision;Lgi/c;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    if-ne p2, v1, :cond_3

    .line 90
    .line 91
    return-object v1

    .line 92
    :cond_3
    :goto_1
    check-cast p2, Ljava/util/Map;

    .line 93
    .line 94
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/Revision;->getId()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/Revision;->getOperations()Ljava/util/ArrayList;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 105
    .line 106
    .line 107
    new-instance v0, LF7/e;

    .line 108
    .line 109
    invoke-direct {v0, p0, p2}, LF7/e;-><init>(LG9/g;Ljava/util/Map;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/Revision;->getOperations()Ljava/util/ArrayList;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    new-instance v2, Ljava/util/ArrayList;

    .line 117
    .line 118
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 119
    .line 120
    .line 121
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    :cond_4
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 126
    .line 127
    .line 128
    move-result v4

    .line 129
    if-eqz v4, :cond_11

    .line 130
    .line 131
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v4

    .line 135
    check-cast v4, Lcom/apple/android/music/mediaapi/models/anthem/Operation;

    .line 136
    .line 137
    instance-of v5, v4, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;

    .line 138
    .line 139
    if-eqz v5, :cond_6

    .line 140
    .line 141
    invoke-virtual {v0, v4}, LF7/e;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v5

    .line 145
    if-nez v5, :cond_5

    .line 146
    .line 147
    move-object v6, v3

    .line 148
    goto/16 :goto_6

    .line 149
    .line 150
    :cond_5
    move-object v9, v5

    .line 151
    goto :goto_3

    .line 152
    :cond_6
    move-object v9, v3

    .line 153
    :goto_3
    const-string v5, "anthemOp"

    .line 154
    .line 155
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    instance-of v5, v4, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;

    .line 159
    .line 160
    if-eqz v5, :cond_a

    .line 161
    .line 162
    if-eqz v9, :cond_9

    .line 163
    .line 164
    check-cast v4, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;

    .line 165
    .line 166
    new-instance v6, Lo8/a$a;

    .line 167
    .line 168
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->getItemUUID()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v7

    .line 172
    if-eqz v7, :cond_8

    .line 173
    .line 174
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->getPositionUUID()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v8

    .line 178
    if-eqz v8, :cond_7

    .line 179
    .line 180
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->getPositionType()I

    .line 181
    .line 182
    .line 183
    move-result v5

    .line 184
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->getInsertUUID()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v4

    .line 188
    invoke-static {v5, v4}, LG9/d;->a(ILjava/lang/String;)Lo8/f;

    .line 189
    .line 190
    .line 191
    move-result-object v10

    .line 192
    const/4 v11, 0x0

    .line 193
    invoke-direct/range {v6 .. v11}, Lo8/a$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Lo8/f;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    goto/16 :goto_6

    .line 197
    .line 198
    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 199
    .line 200
    const-string p1, "AddOperation.positionUUID must not be null"

    .line 201
    .line 202
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    throw p0

    .line 206
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 207
    .line 208
    const-string p1, "AddOperation.itemUUID must not be null"

    .line 209
    .line 210
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    throw p0

    .line 214
    :cond_9
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 215
    .line 216
    const-string p1, "value must be provided for AddOperation"

    .line 217
    .line 218
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    throw p0

    .line 222
    :cond_a
    instance-of v5, v4, Lcom/apple/android/music/mediaapi/models/anthem/RemoveOperation;

    .line 223
    .line 224
    const/16 v6, 0xe

    .line 225
    .line 226
    if-eqz v5, :cond_b

    .line 227
    .line 228
    check-cast v4, Lcom/apple/android/music/mediaapi/models/anthem/RemoveOperation;

    .line 229
    .line 230
    new-instance v5, Lo8/a$d;

    .line 231
    .line 232
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/anthem/RemoveOperation;->getItemUUID()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v4

    .line 236
    invoke-direct {v5, v6, v3, v4, v3}, Lo8/a$d;-><init>(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    :goto_4
    move-object v6, v5

    .line 240
    goto/16 :goto_6

    .line 241
    .line 242
    :cond_b
    instance-of v5, v4, Lcom/apple/android/music/mediaapi/models/anthem/MoveOperation;

    .line 243
    .line 244
    if-eqz v5, :cond_c

    .line 245
    .line 246
    check-cast v4, Lcom/apple/android/music/mediaapi/models/anthem/MoveOperation;

    .line 247
    .line 248
    new-instance v5, Lo8/a$c;

    .line 249
    .line 250
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/anthem/MoveOperation;->getItemUUID()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v6

    .line 254
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/anthem/MoveOperation;->getPositionUUID()Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v7

    .line 258
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/anthem/MoveOperation;->getPositionType()I

    .line 259
    .line 260
    .line 261
    move-result v8

    .line 262
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/anthem/MoveOperation;->getInsertUUID()Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v4

    .line 266
    invoke-static {v8, v4}, LG9/d;->a(ILjava/lang/String;)Lo8/f;

    .line 267
    .line 268
    .line 269
    move-result-object v8

    .line 270
    const/4 v9, 0x0

    .line 271
    const/4 v10, 0x0

    .line 272
    invoke-direct/range {v5 .. v10}, Lo8/a$c;-><init>(Ljava/lang/String;Ljava/lang/String;Lo8/f;Ljava/lang/String;Ljava/lang/String;)V

    .line 273
    .line 274
    .line 275
    goto :goto_4

    .line 276
    :cond_c
    instance-of v5, v4, Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;

    .line 277
    .line 278
    if-eqz v5, :cond_e

    .line 279
    .line 280
    check-cast v4, Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;

    .line 281
    .line 282
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;->getIdsList()Ljava/util/List;

    .line 283
    .line 284
    .line 285
    move-result-object v4

    .line 286
    check-cast v4, Ljava/lang/Iterable;

    .line 287
    .line 288
    new-instance v5, Ljava/util/ArrayList;

    .line 289
    .line 290
    const/16 v7, 0xa

    .line 291
    .line 292
    invoke-static {v4, v7}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 293
    .line 294
    .line 295
    move-result v7

    .line 296
    invoke-direct {v5, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 297
    .line 298
    .line 299
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 300
    .line 301
    .line 302
    move-result-object v4

    .line 303
    :goto_5
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 304
    .line 305
    .line 306
    move-result v7

    .line 307
    if-eqz v7, :cond_d

    .line 308
    .line 309
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object v7

    .line 313
    check-cast v7, Ljava/lang/String;

    .line 314
    .line 315
    new-instance v8, Lo8/a$d;

    .line 316
    .line 317
    invoke-direct {v8, v6, v3, v7, v3}, Lo8/a$d;-><init>(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 318
    .line 319
    .line 320
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 321
    .line 322
    .line 323
    goto :goto_5

    .line 324
    :cond_d
    new-instance v6, Lo8/a$e;

    .line 325
    .line 326
    invoke-direct {v6, v5}, Lo8/a$e;-><init>(Ljava/util/List;)V

    .line 327
    .line 328
    .line 329
    goto :goto_6

    .line 330
    :cond_e
    instance-of v5, v4, Lcom/apple/android/music/mediaapi/models/anthem/UpdateOperation;

    .line 331
    .line 332
    if-eqz v5, :cond_10

    .line 333
    .line 334
    check-cast v4, Lcom/apple/android/music/mediaapi/models/anthem/UpdateOperation;

    .line 335
    .line 336
    new-instance v5, Lci/c;

    .line 337
    .line 338
    invoke-direct {v5}, Lci/c;-><init>()V

    .line 339
    .line 340
    .line 341
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/anthem/UpdateOperation;->getName()Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object v4

    .line 345
    if-eqz v4, :cond_f

    .line 346
    .line 347
    const-string v6, "playlist_name_key"

    .line 348
    .line 349
    invoke-virtual {v5, v6, v4}, Lci/c;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 350
    .line 351
    .line 352
    :cond_f
    invoke-virtual {v5}, Lci/c;->b()Lci/c;

    .line 353
    .line 354
    .line 355
    move-result-object v4

    .line 356
    new-instance v6, Lo8/a$f;

    .line 357
    .line 358
    invoke-direct {v6, v4}, Lo8/a$f;-><init>(Lci/c;)V

    .line 359
    .line 360
    .line 361
    :goto_6
    if-eqz v6, :cond_4

    .line 362
    .line 363
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 364
    .line 365
    .line 366
    goto/16 :goto_2

    .line 367
    .line 368
    :cond_10
    new-instance p0, Lai/n;

    .line 369
    .line 370
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 371
    .line 372
    .line 373
    throw p0

    .line 374
    :cond_11
    new-instance v0, Lo8/h;

    .line 375
    .line 376
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/Revision;->getId()Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object p1

    .line 380
    invoke-direct {v0, p1, v2}, Lo8/h;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 381
    .line 382
    .line 383
    iget-object p0, p0, LG9/g;->b:Ljava/util/LinkedHashMap;

    .line 384
    .line 385
    invoke-interface {p0, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 386
    .line 387
    .line 388
    new-instance p0, LG9/e;

    .line 389
    .line 390
    invoke-direct {p0, v0, p2}, LG9/e;-><init>(Lo8/h;Ljava/util/Map;)V

    .line 391
    .line 392
    .line 393
    return-object p0

    .line 394
    :cond_12
    return-object v3
.end method

.method public final d(Lgi/c;)Ljava/io/Serializable;
    .locals 4

    .line 1
    instance-of v0, p1, LG9/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LG9/i;

    .line 7
    .line 8
    iget v1, v0, LG9/i;->c:I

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
    iput v1, v0, LG9/i;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LG9/i;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LG9/i;-><init>(LG9/g;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LG9/i;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LG9/i;->c:I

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iput v3, v0, LG9/i;->c:I

    .line 52
    .line 53
    iget-object p0, p0, LG9/g;->d:LG9/s;

    .line 54
    .line 55
    invoke-virtual {p0, v0}, LG9/s;->b(Lgi/c;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    if-ne p1, v1, :cond_3

    .line 60
    .line 61
    return-object v1

    .line 62
    :cond_3
    :goto_1
    check-cast p1, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;

    .line 63
    .line 64
    if-eqz p1, :cond_5

    .line 65
    .line 66
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->getPlaylistIdeas()Ljava/util/ArrayList;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    if-eqz p0, :cond_5

    .line 71
    .line 72
    new-instance p1, Ljava/util/ArrayList;

    .line 73
    .line 74
    const/16 v0, 0xa

    .line 75
    .line 76
    invoke-static {p0, v0}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 81
    .line 82
    .line 83
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-eqz v0, :cond_4

    .line 92
    .line 93
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    check-cast v0, Lcom/apple/android/music/mediaapi/models/anthem/Idea;

    .line 98
    .line 99
    new-instance v1, LG9/c;

    .line 100
    .line 101
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/anthem/Idea;->getDisplayText()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/anthem/Idea;->getQueryText()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-direct {v1, v2, v0}, LG9/c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_4
    return-object p1

    .line 117
    :cond_5
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 118
    .line 119
    return-object p0
.end method

.method public final e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lgi/c;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p5

    .line 4
    .line 5
    instance-of v2, v1, LG9/j;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, LG9/j;

    .line 11
    .line 12
    iget v3, v2, LG9/j;->d:I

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
    iput v3, v2, LG9/j;->d:I

    .line 22
    .line 23
    :goto_0
    move-object v8, v2

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    new-instance v2, LG9/j;

    .line 26
    .line 27
    invoke-direct {v2, v0, v1}, LG9/j;-><init>(LG9/g;Lgi/c;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :goto_1
    iget-object v1, v8, LG9/j;->b:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 34
    .line 35
    iget v3, v8, LG9/j;->d:I

    .line 36
    .line 37
    const/4 v4, 0x1

    .line 38
    if-eqz v3, :cond_2

    .line 39
    .line 40
    if-ne v3, v4, :cond_1

    .line 41
    .line 42
    iget-object v0, v8, LG9/j;->a:LG9/g;

    .line 43
    .line 44
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_5

    .line 48
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw v0

    .line 56
    :cond_2
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    if-eqz p4, :cond_5

    .line 60
    .line 61
    move-object/from16 v1, p4

    .line 62
    .line 63
    check-cast v1, Ljava/lang/Iterable;

    .line 64
    .line 65
    new-instance v3, Ljava/util/ArrayList;

    .line 66
    .line 67
    const/16 v5, 0xa

    .line 68
    .line 69
    invoke-static {v1, v5}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    invoke-direct {v3, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 74
    .line 75
    .line 76
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 81
    .line 82
    .line 83
    move-result v5

    .line 84
    if-eqz v5, :cond_4

    .line 85
    .line 86
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    check-cast v5, LK9/g;

    .line 91
    .line 92
    const-string v6, "playlistEditItem"

    .line 93
    .line 94
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    new-instance v9, Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;

    .line 98
    .line 99
    iget-object v6, v5, LK9/g;->e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 100
    .line 101
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v6

    .line 105
    if-nez v6, :cond_3

    .line 106
    .line 107
    const-string v6, ""

    .line 108
    .line 109
    :cond_3
    move-object v10, v6

    .line 110
    iget-object v12, v5, LK9/g;->a:Ljava/lang/String;

    .line 111
    .line 112
    iget-object v13, v5, LK9/g;->b:Ljava/lang/String;

    .line 113
    .line 114
    const/4 v14, 0x2

    .line 115
    const/4 v15, 0x0

    .line 116
    const/4 v11, 0x0

    .line 117
    invoke-direct/range {v9 .. v15}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_4
    :goto_3
    move-object v7, v3

    .line 125
    goto :goto_4

    .line 126
    :cond_5
    const/4 v3, 0x0

    .line 127
    goto :goto_3

    .line 128
    :goto_4
    iput-object v0, v8, LG9/j;->a:LG9/g;

    .line 129
    .line 130
    iput v4, v8, LG9/j;->d:I

    .line 131
    .line 132
    iget-object v3, v0, LG9/g;->d:LG9/s;

    .line 133
    .line 134
    move-object/from16 v4, p1

    .line 135
    .line 136
    move-object/from16 v5, p2

    .line 137
    .line 138
    move-object/from16 v6, p3

    .line 139
    .line 140
    invoke-virtual/range {v3 .. v8}, LG9/s;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Lgi/c;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    if-ne v1, v2, :cond_6

    .line 145
    .line 146
    return-object v2

    .line 147
    :cond_6
    :goto_5
    check-cast v1, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;

    .line 148
    .line 149
    if-eqz v1, :cond_7

    .line 150
    .line 151
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->getResults()Lcom/apple/android/music/mediaapi/models/anthem/Results;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    if-eqz v2, :cond_7

    .line 156
    .line 157
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/anthem/Results;->getEdit()Lcom/apple/android/music/mediaapi/models/anthem/Edit;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    if-eqz v2, :cond_7

    .line 162
    .line 163
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/anthem/Edit;->getRationale()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    if-eqz v2, :cond_7

    .line 168
    .line 169
    iget-object v3, v0, LG9/g;->c:Ljava/util/ArrayList;

    .line 170
    .line 171
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    :cond_7
    sget-object v2, LK9/a;->INIT:LK9/a;

    .line 175
    .line 176
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 177
    .line 178
    .line 179
    invoke-static {v2, v1}, LG9/g;->c(LK9/a;Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;)LG9/b;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    invoke-static {v1}, LG9/g;->b(Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;)LG9/f;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    new-instance v2, LG9/a;

    .line 188
    .line 189
    const/4 v3, 0x4

    .line 190
    invoke-direct {v2, v0, v1, v3}, LG9/a;-><init>(LG9/b;LG9/f;I)V

    .line 191
    .line 192
    .line 193
    return-object v2
.end method

.method public final f(LK9/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lgi/c;)Ljava/lang/Object;
    .locals 36

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p10

    .line 4
    .line 5
    instance-of v2, v1, LG9/k;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, LG9/k;

    .line 11
    .line 12
    iget v3, v2, LG9/k;->h:I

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
    iput v3, v2, LG9/k;->h:I

    .line 22
    .line 23
    :goto_0
    move-object v13, v2

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    new-instance v2, LG9/k;

    .line 26
    .line 27
    invoke-direct {v2, v0, v1}, LG9/k;-><init>(LG9/g;Lgi/c;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :goto_1
    iget-object v1, v13, LG9/k;->f:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 34
    .line 35
    iget v3, v13, LG9/k;->h:I

    .line 36
    .line 37
    const-string v15, ""

    .line 38
    .line 39
    const/4 v4, 0x2

    .line 40
    const/4 v5, 0x1

    .line 41
    if-eqz v3, :cond_3

    .line 42
    .line 43
    if-eq v3, v5, :cond_2

    .line 44
    .line 45
    if-ne v3, v4, :cond_1

    .line 46
    .line 47
    iget-object v0, v13, LG9/k;->e:LG9/f;

    .line 48
    .line 49
    iget-object v2, v13, LG9/k;->d:LG9/b;

    .line 50
    .line 51
    iget-object v3, v13, LG9/k;->c:Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;

    .line 52
    .line 53
    iget-object v4, v13, LG9/k;->b:LK9/a;

    .line 54
    .line 55
    iget-object v5, v13, LG9/k;->a:LG9/g;

    .line 56
    .line 57
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    goto/16 :goto_14

    .line 61
    .line 62
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 63
    .line 64
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 65
    .line 66
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw v0

    .line 70
    :cond_2
    iget-object v0, v13, LG9/k;->b:LK9/a;

    .line 71
    .line 72
    iget-object v3, v13, LG9/k;->a:LG9/g;

    .line 73
    .line 74
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    move-object/from16 v35, v3

    .line 78
    .line 79
    move-object v3, v0

    .line 80
    move-object/from16 v0, v35

    .line 81
    .line 82
    move/from16 v35, v4

    .line 83
    .line 84
    move-object v4, v1

    .line 85
    move/from16 v1, v35

    .line 86
    .line 87
    goto/16 :goto_12

    .line 88
    .line 89
    :cond_3
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    iput-object v0, v13, LG9/k;->a:LG9/g;

    .line 93
    .line 94
    move-object/from16 v1, p1

    .line 95
    .line 96
    iput-object v1, v13, LG9/k;->b:LK9/a;

    .line 97
    .line 98
    iput v5, v13, LG9/k;->h:I

    .line 99
    .line 100
    const/16 v3, 0xa

    .line 101
    .line 102
    if-eqz p7, :cond_6

    .line 103
    .line 104
    move-object/from16 v5, p7

    .line 105
    .line 106
    check-cast v5, Ljava/lang/Iterable;

    .line 107
    .line 108
    new-instance v6, Ljava/util/ArrayList;

    .line 109
    .line 110
    invoke-static {v5, v3}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 111
    .line 112
    .line 113
    move-result v7

    .line 114
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 115
    .line 116
    .line 117
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 122
    .line 123
    .line 124
    move-result v7

    .line 125
    if-eqz v7, :cond_5

    .line 126
    .line 127
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v7

    .line 131
    check-cast v7, LK9/g;

    .line 132
    .line 133
    const-string v8, "playlistEditItem"

    .line 134
    .line 135
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    new-instance v16, Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;

    .line 139
    .line 140
    iget-object v8, v7, LK9/g;->e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 141
    .line 142
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v8

    .line 146
    if-nez v8, :cond_4

    .line 147
    .line 148
    move-object/from16 v17, v15

    .line 149
    .line 150
    goto :goto_3

    .line 151
    :cond_4
    move-object/from16 v17, v8

    .line 152
    .line 153
    :goto_3
    iget-object v8, v7, LK9/g;->a:Ljava/lang/String;

    .line 154
    .line 155
    iget-object v7, v7, LK9/g;->b:Ljava/lang/String;

    .line 156
    .line 157
    const/16 v18, 0x0

    .line 158
    .line 159
    const/16 v21, 0x2

    .line 160
    .line 161
    const/16 v22, 0x0

    .line 162
    .line 163
    move-object/from16 v20, v7

    .line 164
    .line 165
    move-object/from16 v19, v8

    .line 166
    .line 167
    invoke-direct/range {v16 .. v22}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 168
    .line 169
    .line 170
    move-object/from16 v7, v16

    .line 171
    .line 172
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    goto :goto_2

    .line 176
    :cond_5
    move-object v8, v6

    .line 177
    goto :goto_4

    .line 178
    :cond_6
    const/4 v8, 0x0

    .line 179
    :goto_4
    if-eqz p9, :cond_18

    .line 180
    .line 181
    move-object/from16 v5, p9

    .line 182
    .line 183
    check-cast v5, Ljava/lang/Iterable;

    .line 184
    .line 185
    new-instance v6, Ljava/util/ArrayList;

    .line 186
    .line 187
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 188
    .line 189
    .line 190
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 191
    .line 192
    .line 193
    move-result-object v5

    .line 194
    :goto_5
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 195
    .line 196
    .line 197
    move-result v7

    .line 198
    if-eqz v7, :cond_17

    .line 199
    .line 200
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v7

    .line 204
    check-cast v7, Lo8/h;

    .line 205
    .line 206
    const-string v9, "crdtRevision"

    .line 207
    .line 208
    invoke-static {v7, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    iget-object v9, v7, Lo8/h;->b:Ljava/util/List;

    .line 212
    .line 213
    check-cast v9, Ljava/lang/Iterable;

    .line 214
    .line 215
    new-instance v10, Ljava/util/ArrayList;

    .line 216
    .line 217
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 218
    .line 219
    .line 220
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 221
    .line 222
    .line 223
    move-result-object v9

    .line 224
    :goto_6
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 225
    .line 226
    .line 227
    move-result v11

    .line 228
    if-eqz v11, :cond_14

    .line 229
    .line 230
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v11

    .line 234
    check-cast v11, Lo8/a;

    .line 235
    .line 236
    instance-of v12, v11, Lo8/a$b;

    .line 237
    .line 238
    const-string v4, "op"

    .line 239
    .line 240
    if-eqz v12, :cond_c

    .line 241
    .line 242
    check-cast v11, Lo8/a$b;

    .line 243
    .line 244
    invoke-static {v11, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    iget-object v4, v11, Lo8/a$b;->a:Ljava/util/List;

    .line 248
    .line 249
    check-cast v4, Ljava/lang/Iterable;

    .line 250
    .line 251
    new-instance v11, Ljava/util/ArrayList;

    .line 252
    .line 253
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 254
    .line 255
    .line 256
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 257
    .line 258
    .line 259
    move-result-object v4

    .line 260
    :goto_7
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 261
    .line 262
    .line 263
    move-result v12

    .line 264
    if-eqz v12, :cond_b

    .line 265
    .line 266
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v12

    .line 270
    check-cast v12, Lo8/a$d;

    .line 271
    .line 272
    iget-object v14, v12, Lo8/a$d;->c:Ljava/lang/String;

    .line 273
    .line 274
    if-nez v14, :cond_7

    .line 275
    .line 276
    :goto_8
    const/4 v1, 0x0

    .line 277
    goto :goto_b

    .line 278
    :cond_7
    iget-object v3, v12, Lo8/a$d;->b:Ljava/lang/Object;

    .line 279
    .line 280
    move-object/from16 v16, v3

    .line 281
    .line 282
    check-cast v16, LK9/g;

    .line 283
    .line 284
    if-nez v16, :cond_8

    .line 285
    .line 286
    goto :goto_8

    .line 287
    :cond_8
    iget-object v1, v12, Lo8/a$d;->d:Ljava/lang/String;

    .line 288
    .line 289
    move-object/from16 v19, v3

    .line 290
    .line 291
    if-eqz v1, :cond_9

    .line 292
    .line 293
    new-instance v3, Lo8/f$a;

    .line 294
    .line 295
    invoke-direct {v3, v1}, Lo8/f$a;-><init>(Ljava/lang/String;)V

    .line 296
    .line 297
    .line 298
    :goto_9
    move-object/from16 v20, v3

    .line 299
    .line 300
    goto :goto_a

    .line 301
    :cond_9
    sget-object v3, Lo8/f$c;->a:Lo8/f$c;

    .line 302
    .line 303
    goto :goto_9

    .line 304
    :goto_a
    new-instance v16, Lo8/a$a;

    .line 305
    .line 306
    const/16 v21, 0x0

    .line 307
    .line 308
    iget-object v1, v12, Lo8/a$d;->a:Ljava/lang/String;

    .line 309
    .line 310
    move-object/from16 v17, v1

    .line 311
    .line 312
    move-object/from16 v18, v14

    .line 313
    .line 314
    invoke-direct/range {v16 .. v21}, Lo8/a$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Lo8/f;Ljava/lang/String;)V

    .line 315
    .line 316
    .line 317
    invoke-static/range {v16 .. v16}, LG9/d;->b(Lo8/a$a;)Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;

    .line 318
    .line 319
    .line 320
    move-result-object v1

    .line 321
    :goto_b
    if-eqz v1, :cond_a

    .line 322
    .line 323
    invoke-virtual {v11, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 324
    .line 325
    .line 326
    :cond_a
    move-object/from16 v1, p1

    .line 327
    .line 328
    const/16 v3, 0xa

    .line 329
    .line 330
    goto :goto_7

    .line 331
    :cond_b
    move v4, v3

    .line 332
    goto/16 :goto_f

    .line 333
    .line 334
    :cond_c
    invoke-static {v11, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    instance-of v1, v11, Lo8/a$a;

    .line 338
    .line 339
    if-eqz v1, :cond_d

    .line 340
    .line 341
    check-cast v11, Lo8/a$a;

    .line 342
    .line 343
    invoke-static {v11}, LG9/d;->b(Lo8/a$a;)Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;

    .line 344
    .line 345
    .line 346
    move-result-object v1

    .line 347
    :goto_c
    const/16 v4, 0xa

    .line 348
    .line 349
    goto/16 :goto_e

    .line 350
    .line 351
    :cond_d
    instance-of v1, v11, Lo8/a$d;

    .line 352
    .line 353
    if-eqz v1, :cond_e

    .line 354
    .line 355
    check-cast v11, Lo8/a$d;

    .line 356
    .line 357
    new-instance v16, Lcom/apple/android/music/mediaapi/models/anthem/RemoveOperation;

    .line 358
    .line 359
    const/16 v18, 0x0

    .line 360
    .line 361
    const/16 v19, 0x0

    .line 362
    .line 363
    iget-object v1, v11, Lo8/a$d;->a:Ljava/lang/String;

    .line 364
    .line 365
    const/16 v20, 0x6

    .line 366
    .line 367
    const/16 v21, 0x0

    .line 368
    .line 369
    move-object/from16 v17, v1

    .line 370
    .line 371
    invoke-direct/range {v16 .. v21}, Lcom/apple/android/music/mediaapi/models/anthem/RemoveOperation;-><init>(Ljava/lang/String;Ljava/lang/String;IILkotlin/jvm/internal/g;)V

    .line 372
    .line 373
    .line 374
    move-object/from16 v1, v16

    .line 375
    .line 376
    goto :goto_c

    .line 377
    :cond_e
    instance-of v1, v11, Lo8/a$c;

    .line 378
    .line 379
    if-eqz v1, :cond_f

    .line 380
    .line 381
    check-cast v11, Lo8/a$c;

    .line 382
    .line 383
    iget-object v1, v11, Lo8/a$c;->c:Lo8/f;

    .line 384
    .line 385
    invoke-static {v1}, LG9/d;->c(Lo8/f;)Lkotlin/Pair;

    .line 386
    .line 387
    .line 388
    move-result-object v1

    .line 389
    invoke-virtual {v1}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 390
    .line 391
    .line 392
    move-result-object v3

    .line 393
    check-cast v3, Ljava/lang/Number;

    .line 394
    .line 395
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 396
    .line 397
    .line 398
    move-result v3

    .line 399
    invoke-virtual {v1}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 400
    .line 401
    .line 402
    move-result-object v1

    .line 403
    check-cast v1, Ljava/lang/String;

    .line 404
    .line 405
    new-instance v4, Lcom/apple/android/music/mediaapi/models/anthem/MoveOperation;

    .line 406
    .line 407
    iget-object v12, v11, Lo8/a$c;->a:Ljava/lang/String;

    .line 408
    .line 409
    iget-object v11, v11, Lo8/a$c;->b:Ljava/lang/String;

    .line 410
    .line 411
    invoke-direct {v4, v12, v11, v3, v1}, Lcom/apple/android/music/mediaapi/models/anthem/MoveOperation;-><init>(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    .line 412
    .line 413
    .line 414
    move-object v1, v4

    .line 415
    goto :goto_c

    .line 416
    :cond_f
    instance-of v1, v11, Lo8/a$e;

    .line 417
    .line 418
    if-eqz v1, :cond_11

    .line 419
    .line 420
    check-cast v11, Lo8/a$e;

    .line 421
    .line 422
    iget-object v1, v11, Lo8/a$e;->a:Ljava/util/List;

    .line 423
    .line 424
    check-cast v1, Ljava/lang/Iterable;

    .line 425
    .line 426
    new-instance v3, Ljava/util/ArrayList;

    .line 427
    .line 428
    const/16 v4, 0xa

    .line 429
    .line 430
    invoke-static {v1, v4}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 431
    .line 432
    .line 433
    move-result v11

    .line 434
    invoke-direct {v3, v11}, Ljava/util/ArrayList;-><init>(I)V

    .line 435
    .line 436
    .line 437
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 438
    .line 439
    .line 440
    move-result-object v1

    .line 441
    :goto_d
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 442
    .line 443
    .line 444
    move-result v11

    .line 445
    if-eqz v11, :cond_10

    .line 446
    .line 447
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 448
    .line 449
    .line 450
    move-result-object v11

    .line 451
    check-cast v11, Lo8/a$d;

    .line 452
    .line 453
    iget-object v11, v11, Lo8/a$d;->a:Ljava/lang/String;

    .line 454
    .line 455
    invoke-virtual {v3, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 456
    .line 457
    .line 458
    goto :goto_d

    .line 459
    :cond_10
    new-instance v1, Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;

    .line 460
    .line 461
    invoke-direct {v1, v3}, Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;-><init>(Ljava/util/List;)V

    .line 462
    .line 463
    .line 464
    goto :goto_e

    .line 465
    :cond_11
    const/16 v4, 0xa

    .line 466
    .line 467
    instance-of v1, v11, Lo8/a$f;

    .line 468
    .line 469
    if-eqz v1, :cond_13

    .line 470
    .line 471
    check-cast v11, Lo8/a$f;

    .line 472
    .line 473
    const-string v1, "playlist_name_key"

    .line 474
    .line 475
    iget-object v3, v11, Lo8/a$f;->a:Lci/c;

    .line 476
    .line 477
    invoke-virtual {v3, v1}, Lci/c;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 478
    .line 479
    .line 480
    move-result-object v1

    .line 481
    move-object/from16 v24, v1

    .line 482
    .line 483
    check-cast v24, Ljava/lang/String;

    .line 484
    .line 485
    if-nez v24, :cond_12

    .line 486
    .line 487
    const/4 v1, 0x0

    .line 488
    goto :goto_e

    .line 489
    :cond_12
    new-instance v23, Lcom/apple/android/music/mediaapi/models/anthem/UpdateOperation;

    .line 490
    .line 491
    const/16 v30, 0x0

    .line 492
    .line 493
    const/16 v31, 0x0

    .line 494
    .line 495
    const/16 v25, 0x0

    .line 496
    .line 497
    const/16 v26, 0x0

    .line 498
    .line 499
    const/16 v27, 0x0

    .line 500
    .line 501
    const/16 v28, 0x0

    .line 502
    .line 503
    const/16 v29, 0x0

    .line 504
    .line 505
    const/16 v32, 0xfe

    .line 506
    .line 507
    const/16 v33, 0x0

    .line 508
    .line 509
    invoke-direct/range {v23 .. v33}, Lcom/apple/android/music/mediaapi/models/anthem/UpdateOperation;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;ILkotlin/jvm/internal/g;)V

    .line 510
    .line 511
    .line 512
    move-object/from16 v1, v23

    .line 513
    .line 514
    :goto_e
    invoke-static {v1}, Lbi/o;->u(Ljava/lang/Object;)Ljava/util/List;

    .line 515
    .line 516
    .line 517
    move-result-object v11

    .line 518
    :goto_f
    check-cast v11, Ljava/lang/Iterable;

    .line 519
    .line 520
    invoke-static {v11, v10}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 521
    .line 522
    .line 523
    move-object/from16 v1, p1

    .line 524
    .line 525
    move v3, v4

    .line 526
    const/4 v4, 0x2

    .line 527
    goto/16 :goto_6

    .line 528
    .line 529
    :cond_13
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 530
    .line 531
    const-string v1, "Unsupported Operation"

    .line 532
    .line 533
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 534
    .line 535
    .line 536
    throw v0

    .line 537
    :cond_14
    move v4, v3

    .line 538
    new-instance v1, Ljava/util/ArrayList;

    .line 539
    .line 540
    invoke-direct {v1, v10}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 541
    .line 542
    .line 543
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 544
    .line 545
    .line 546
    move-result v3

    .line 547
    if-eqz v3, :cond_15

    .line 548
    .line 549
    const/4 v1, 0x0

    .line 550
    goto :goto_10

    .line 551
    :cond_15
    new-instance v23, Lcom/apple/android/music/mediaapi/models/anthem/Revision;

    .line 552
    .line 553
    const/16 v31, 0x0

    .line 554
    .line 555
    const/16 v32, 0x0

    .line 556
    .line 557
    iget-object v3, v7, Lo8/h;->a:Ljava/lang/String;

    .line 558
    .line 559
    const/16 v26, 0x0

    .line 560
    .line 561
    const/16 v27, 0x0

    .line 562
    .line 563
    const/16 v28, 0x0

    .line 564
    .line 565
    const/16 v29, 0x0

    .line 566
    .line 567
    const/16 v30, 0x0

    .line 568
    .line 569
    const/16 v33, 0x1fc

    .line 570
    .line 571
    const/16 v34, 0x0

    .line 572
    .line 573
    move-object/from16 v25, v1

    .line 574
    .line 575
    move-object/from16 v24, v3

    .line 576
    .line 577
    invoke-direct/range {v23 .. v34}, Lcom/apple/android/music/mediaapi/models/anthem/Revision;-><init>(Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;LK6/b;ZZILkotlin/jvm/internal/g;)V

    .line 578
    .line 579
    .line 580
    move-object/from16 v1, v23

    .line 581
    .line 582
    :goto_10
    if-eqz v1, :cond_16

    .line 583
    .line 584
    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 585
    .line 586
    .line 587
    :cond_16
    move-object/from16 v1, p1

    .line 588
    .line 589
    move v3, v4

    .line 590
    const/4 v4, 0x2

    .line 591
    goto/16 :goto_5

    .line 592
    .line 593
    :cond_17
    move-object v11, v6

    .line 594
    goto :goto_11

    .line 595
    :cond_18
    const/4 v11, 0x0

    .line 596
    :goto_11
    iget-object v3, v0, LG9/g;->d:LG9/s;

    .line 597
    .line 598
    move-object/from16 v5, p1

    .line 599
    .line 600
    move-object/from16 v9, p2

    .line 601
    .line 602
    move-object/from16 v10, p3

    .line 603
    .line 604
    move-object/from16 v4, p4

    .line 605
    .line 606
    move-object/from16 v6, p5

    .line 607
    .line 608
    move-object/from16 v7, p6

    .line 609
    .line 610
    move-object/from16 v12, p8

    .line 611
    .line 612
    const/4 v1, 0x2

    .line 613
    invoke-virtual/range {v3 .. v13}, LG9/s;->e(Ljava/lang/String;LK9/a;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 614
    .line 615
    .line 616
    move-result-object v3

    .line 617
    if-ne v3, v2, :cond_19

    .line 618
    .line 619
    goto :goto_13

    .line 620
    :cond_19
    move-object v4, v3

    .line 621
    move-object/from16 v3, p1

    .line 622
    .line 623
    :goto_12
    check-cast v4, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;

    .line 624
    .line 625
    if-eqz v4, :cond_1a

    .line 626
    .line 627
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->getResults()Lcom/apple/android/music/mediaapi/models/anthem/Results;

    .line 628
    .line 629
    .line 630
    move-result-object v5

    .line 631
    if-eqz v5, :cond_1a

    .line 632
    .line 633
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/anthem/Results;->getEdit()Lcom/apple/android/music/mediaapi/models/anthem/Edit;

    .line 634
    .line 635
    .line 636
    move-result-object v5

    .line 637
    if-eqz v5, :cond_1a

    .line 638
    .line 639
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/anthem/Edit;->getRationale()Ljava/lang/String;

    .line 640
    .line 641
    .line 642
    move-result-object v5

    .line 643
    if-eqz v5, :cond_1a

    .line 644
    .line 645
    iget-object v6, v0, LG9/g;->c:Ljava/util/ArrayList;

    .line 646
    .line 647
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 648
    .line 649
    .line 650
    :cond_1a
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 651
    .line 652
    .line 653
    invoke-static {v3, v4}, LG9/g;->c(LK9/a;Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;)LG9/b;

    .line 654
    .line 655
    .line 656
    move-result-object v5

    .line 657
    invoke-static {v4}, LG9/g;->b(Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;)LG9/f;

    .line 658
    .line 659
    .line 660
    move-result-object v6

    .line 661
    iput-object v0, v13, LG9/k;->a:LG9/g;

    .line 662
    .line 663
    iput-object v3, v13, LG9/k;->b:LK9/a;

    .line 664
    .line 665
    iput-object v4, v13, LG9/k;->c:Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;

    .line 666
    .line 667
    iput-object v5, v13, LG9/k;->d:LG9/b;

    .line 668
    .line 669
    iput-object v6, v13, LG9/k;->e:LG9/f;

    .line 670
    .line 671
    iput v1, v13, LG9/k;->h:I

    .line 672
    .line 673
    invoke-virtual {v0, v4, v13}, LG9/g;->a(Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;Lgi/c;)Ljava/lang/Object;

    .line 674
    .line 675
    .line 676
    move-result-object v1

    .line 677
    if-ne v1, v2, :cond_1b

    .line 678
    .line 679
    :goto_13
    return-object v2

    .line 680
    :cond_1b
    move-object v2, v4

    .line 681
    move-object v4, v3

    .line 682
    move-object v3, v2

    .line 683
    move-object v2, v5

    .line 684
    move-object v5, v0

    .line 685
    move-object v0, v6

    .line 686
    :goto_14
    check-cast v1, LG9/e;

    .line 687
    .line 688
    if-nez v2, :cond_1d

    .line 689
    .line 690
    if-nez v0, :cond_1d

    .line 691
    .line 692
    if-nez v1, :cond_1d

    .line 693
    .line 694
    new-instance v0, LG9/a;

    .line 695
    .line 696
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 697
    .line 698
    .line 699
    if-eqz v3, :cond_1c

    .line 700
    .line 701
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->getResults()Lcom/apple/android/music/mediaapi/models/anthem/Results;

    .line 702
    .line 703
    .line 704
    move-result-object v1

    .line 705
    goto :goto_15

    .line 706
    :cond_1c
    const/4 v1, 0x0

    .line 707
    :goto_15
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 708
    .line 709
    .line 710
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 711
    .line 712
    .line 713
    new-instance v1, LG9/b;

    .line 714
    .line 715
    sget-object v2, LG9/g$a;->a:[I

    .line 716
    .line 717
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 718
    .line 719
    .line 720
    move-result v3

    .line 721
    aget v2, v2, v3

    .line 722
    .line 723
    packed-switch v2, :pswitch_data_0

    .line 724
    .line 725
    .line 726
    new-instance v0, Lai/n;

    .line 727
    .line 728
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 729
    .line 730
    .line 731
    throw v0

    .line 732
    :pswitch_0
    sget-object v2, LK6/a;->ANTHEM_INIT:LK6/a;

    .line 733
    .line 734
    goto :goto_16

    .line 735
    :pswitch_1
    sget-object v2, LK6/a;->ANTHEM_QUICK_ACTION_TITLE:LK6/a;

    .line 736
    .line 737
    goto :goto_16

    .line 738
    :pswitch_2
    sget-object v2, LK6/a;->ANTHEM_QUICK_ACTION_REORDER:LK6/a;

    .line 739
    .line 740
    goto :goto_16

    .line 741
    :pswitch_3
    sget-object v2, LK6/a;->ANTHEM_QUICK_ACTION_REFRESH:LK6/a;

    .line 742
    .line 743
    goto :goto_16

    .line 744
    :pswitch_4
    sget-object v2, LK6/a;->ANTHEM_QUICK_ACTION_ADD:LK6/a;

    .line 745
    .line 746
    goto :goto_16

    .line 747
    :pswitch_5
    sget-object v2, LK6/a;->ANTHEM_QUERY:LK6/a;

    .line 748
    .line 749
    :goto_16
    invoke-direct {v1, v2, v15}, LG9/b;-><init>(LK6/a;Ljava/lang/String;)V

    .line 750
    .line 751
    .line 752
    const/4 v2, 0x6

    .line 753
    const/4 v3, 0x0

    .line 754
    invoke-direct {v0, v1, v3, v2}, LG9/a;-><init>(LG9/b;LG9/f;I)V

    .line 755
    .line 756
    .line 757
    return-object v0

    .line 758
    :cond_1d
    new-instance v3, LG9/a;

    .line 759
    .line 760
    invoke-direct {v3, v2, v0, v1}, LG9/a;-><init>(LG9/b;LG9/f;LG9/e;)V

    .line 761
    .line 762
    .line 763
    return-object v3

    .line 764
    nop

    .line 765
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final g(Ljava/util/ArrayList;Ljava/util/ArrayList;Lgi/c;)Ljava/io/Serializable;
    .locals 10

    .line 1
    instance-of v0, p3, LG9/l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LG9/l;

    .line 7
    .line 8
    iget v1, v0, LG9/l;->e:I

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
    iput v1, v0, LG9/l;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LG9/l;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LG9/l;-><init>(LG9/g;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LG9/l;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LG9/l;->e:I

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
    iget-object p0, v0, LG9/l;->b:Ljava/util/List;

    .line 37
    .line 38
    move-object p1, p0

    .line 39
    check-cast p1, Ljava/util/List;

    .line 40
    .line 41
    iget-object p0, v0, LG9/l;->a:LG9/g;

    .line 42
    .line 43
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto/16 :goto_3

    .line 47
    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    new-instance p3, Ljava/util/ArrayList;

    .line 60
    .line 61
    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 62
    .line 63
    .line 64
    new-instance v2, LN6/f$a;

    .line 65
    .line 66
    invoke-direct {v2}, LN6/f$a;-><init>()V

    .line 67
    .line 68
    .line 69
    const/4 v4, 0x0

    .line 70
    iput-boolean v4, v2, LN6/h$a;->f:Z

    .line 71
    .line 72
    sget-object v4, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 73
    .line 74
    invoke-virtual {v2, v4}, LN6/f$a;->b(LN6/g$c;)V

    .line 75
    .line 76
    .line 77
    sget-object v4, LN6/g$c;->MediaTypeMusicVideo:LN6/g$c;

    .line 78
    .line 79
    invoke-virtual {v2, v4}, LN6/f$a;->b(LN6/g$c;)V

    .line 80
    .line 81
    .line 82
    if-eqz p1, :cond_4

    .line 83
    .line 84
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    :cond_3
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 89
    .line 90
    .line 91
    move-result v5

    .line 92
    if-eqz v5, :cond_4

    .line 93
    .line 94
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    check-cast v5, Ljava/lang/String;

    .line 99
    .line 100
    invoke-static {v5}, LGj/v;->r(Ljava/lang/String;)Ljava/lang/Long;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    if-eqz v5, :cond_3

    .line 105
    .line 106
    invoke-virtual {v5}, Ljava/lang/Number;->longValue()J

    .line 107
    .line 108
    .line 109
    move-result-wide v5

    .line 110
    sget-object v7, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeTrack:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 111
    .line 112
    sget-object v8, LM6/d$b;->ID_TYPE_STORE_ID:LM6/d$b;

    .line 113
    .line 114
    new-instance v9, LM6/d;

    .line 115
    .line 116
    invoke-direct {v9, v7, v8, v5, v6}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p3, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_4
    if-eqz p2, :cond_6

    .line 124
    .line 125
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    :cond_5
    :goto_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 130
    .line 131
    .line 132
    move-result v4

    .line 133
    if-eqz v4, :cond_6

    .line 134
    .line 135
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v4

    .line 139
    check-cast v4, Ljava/lang/String;

    .line 140
    .line 141
    invoke-static {v4}, LGj/v;->r(Ljava/lang/String;)Ljava/lang/Long;

    .line 142
    .line 143
    .line 144
    move-result-object v4

    .line 145
    if-eqz v4, :cond_5

    .line 146
    .line 147
    invoke-virtual {v4}, Ljava/lang/Number;->longValue()J

    .line 148
    .line 149
    .line 150
    move-result-wide v4

    .line 151
    sget-object v6, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeTrack:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 152
    .line 153
    sget-object v7, LM6/d$b;->ID_TYPE_SAGA_ID:LM6/d$b;

    .line 154
    .line 155
    new-instance v8, LM6/d;

    .line 156
    .line 157
    invoke-direct {v8, v6, v7, v4, v5}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p3, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    goto :goto_2

    .line 164
    :cond_6
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 165
    .line 166
    .line 167
    move-result-object p2

    .line 168
    if-eqz p2, :cond_9

    .line 169
    .line 170
    new-instance v4, LN6/f;

    .line 171
    .line 172
    invoke-direct {v4, v2}, LN6/f;-><init>(LN6/f$a;)V

    .line 173
    .line 174
    .line 175
    check-cast p2, Lcom/apple/android/medialibrary/library/a;

    .line 176
    .line 177
    invoke-virtual {p2, p3, v4}, Lcom/apple/android/medialibrary/library/a;->j0(Ljava/util/List;LN6/g;)Lzh/m;

    .line 178
    .line 179
    .line 180
    move-result-object p2

    .line 181
    iput-object p0, v0, LG9/l;->a:LG9/g;

    .line 182
    .line 183
    iput-object p1, v0, LG9/l;->b:Ljava/util/List;

    .line 184
    .line 185
    iput v3, v0, LG9/l;->e:I

    .line 186
    .line 187
    invoke-static {p2, v0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object p3

    .line 191
    if-ne p3, v1, :cond_7

    .line 192
    .line 193
    return-object v1

    .line 194
    :cond_7
    :goto_3
    const-string p2, "toSuspendable(...)"

    .line 195
    .line 196
    invoke-static {p3, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    check-cast p3, Lcom/apple/android/medialibrary/results/l;

    .line 200
    .line 201
    iget-object p0, p0, LG9/g;->a:Ljava/lang/String;

    .line 202
    .line 203
    invoke-virtual {p3}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 204
    .line 205
    .line 206
    if-eqz p1, :cond_8

    .line 207
    .line 208
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 209
    .line 210
    .line 211
    move-result p0

    .line 212
    new-instance p1, Ljava/lang/Integer;

    .line 213
    .line 214
    invoke-direct {p1, p0}, Ljava/lang/Integer;-><init>(I)V

    .line 215
    .line 216
    .line 217
    :cond_8
    invoke-virtual {p3}, Lcom/apple/android/medialibrary/results/l;->j()[J

    .line 218
    .line 219
    .line 220
    return-object p3

    .line 221
    :cond_9
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 222
    .line 223
    iget-object p0, p0, LG9/g;->a:Ljava/lang/String;

    .line 224
    .line 225
    const-string p2, " : queryIds: MediaLibrary is null"

    .line 226
    .line 227
    invoke-virtual {p0, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object p0

    .line 231
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object p0

    .line 235
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    throw p1
.end method

.method public final h(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/io/Serializable;
    .locals 5

    .line 1
    instance-of v0, p4, LG9/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, LG9/m;

    .line 7
    .line 8
    iget v1, v0, LG9/m;->h:I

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
    iput v1, v0, LG9/m;->h:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LG9/m;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, LG9/m;-><init>(LG9/g;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, LG9/m;->f:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LG9/m;->h:I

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
    iget-object p0, v0, LG9/m;->e:Ljava/util/HashSet;

    .line 37
    .line 38
    iget-object p1, v0, LG9/m;->d:Ljava/util/Map;

    .line 39
    .line 40
    move-object p3, p1

    .line 41
    check-cast p3, Ljava/util/Map;

    .line 42
    .line 43
    iget-object p1, v0, LG9/m;->c:Ljava/util/List;

    .line 44
    .line 45
    move-object p2, p1

    .line 46
    check-cast p2, Ljava/util/List;

    .line 47
    .line 48
    iget-object p1, v0, LG9/m;->b:Ljava/util/List;

    .line 49
    .line 50
    check-cast p1, Ljava/util/List;

    .line 51
    .line 52
    iget-object v0, v0, LG9/m;->a:LG9/g;

    .line 53
    .line 54
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    move-object v4, p4

    .line 58
    move-object p4, p0

    .line 59
    move-object p0, v0

    .line 60
    move-object v0, v4

    .line 61
    goto :goto_1

    .line 62
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 63
    .line 64
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 65
    .line 66
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw p0

    .line 70
    :cond_2
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    new-instance p4, Ljava/util/HashSet;

    .line 74
    .line 75
    invoke-direct {p4}, Ljava/util/HashSet;-><init>()V

    .line 76
    .line 77
    .line 78
    iput-object p0, v0, LG9/m;->a:LG9/g;

    .line 79
    .line 80
    iput-object p1, v0, LG9/m;->b:Ljava/util/List;

    .line 81
    .line 82
    iput-object p2, v0, LG9/m;->c:Ljava/util/List;

    .line 83
    .line 84
    iput-object p3, v0, LG9/m;->d:Ljava/util/Map;

    .line 85
    .line 86
    iput-object p4, v0, LG9/m;->e:Ljava/util/HashSet;

    .line 87
    .line 88
    iput v3, v0, LG9/m;->h:I

    .line 89
    .line 90
    invoke-virtual {p0, p1, p2, v0}, LG9/g;->g(Ljava/util/ArrayList;Ljava/util/ArrayList;Lgi/c;)Ljava/io/Serializable;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    if-ne v0, v1, :cond_3

    .line 95
    .line 96
    return-object v1

    .line 97
    :cond_3
    :goto_1
    check-cast v0, Lcom/apple/android/medialibrary/results/l;

    .line 98
    .line 99
    iget-object p0, p0, LG9/g;->a:Ljava/lang/String;

    .line 100
    .line 101
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 102
    .line 103
    .line 104
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 108
    .line 109
    .line 110
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 111
    .line 112
    .line 113
    move-result p0

    .line 114
    if-lez p0, :cond_5

    .line 115
    .line 116
    new-instance p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 117
    .line 118
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    const/4 p2, 0x0

    .line 123
    invoke-direct {p0, p2, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;-><init>(II)V

    .line 124
    .line 125
    .line 126
    invoke-static {v0, v3, p0}, LC9/G;->o(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    if-eqz p0, :cond_5

    .line 131
    .line 132
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    if-eqz p0, :cond_5

    .line 137
    .line 138
    array-length p1, p0

    .line 139
    :goto_2
    if-ge p2, p1, :cond_5

    .line 140
    .line 141
    aget-object v0, p0, p2

    .line 142
    .line 143
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    if-eqz v1, :cond_4

    .line 148
    .line 149
    invoke-interface {p3, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    invoke-virtual {p4, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    :cond_4
    add-int/lit8 p2, p2, 0x1

    .line 156
    .line 157
    goto :goto_2

    .line 158
    :cond_5
    return-object p4
.end method

.method public final i(Lcom/apple/android/music/mediaapi/models/anthem/Revision;Lgi/c;)Ljava/lang/Object;
    .locals 10

    .line 1
    instance-of v0, p2, LG9/n;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LG9/n;

    .line 7
    .line 8
    iget v1, v0, LG9/n;->j:I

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
    iput v1, v0, LG9/n;->j:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LG9/n;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LG9/n;-><init>(LG9/g;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LG9/n;->g:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LG9/n;->j:I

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
    iget-object p0, v0, LG9/n;->d:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p0, Ljava/util/Map;

    .line 42
    .line 43
    iget-object p1, v0, LG9/n;->c:Ljava/util/List;

    .line 44
    .line 45
    check-cast p1, Ljava/util/List;

    .line 46
    .line 47
    iget-object v1, v0, LG9/n;->b:Lcom/apple/android/music/mediaapi/models/anthem/Revision;

    .line 48
    .line 49
    iget-object v0, v0, LG9/n;->a:LG9/g;

    .line 50
    .line 51
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    goto/16 :goto_5

    .line 55
    .line 56
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 57
    .line 58
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 59
    .line 60
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p0

    .line 64
    :cond_2
    iget-object p0, v0, LG9/n;->f:Ljava/util/LinkedHashMap;

    .line 65
    .line 66
    iget-object p1, v0, LG9/n;->e:Ljava/util/ArrayList;

    .line 67
    .line 68
    iget-object v2, v0, LG9/n;->d:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v2, Ljava/util/List;

    .line 71
    .line 72
    iget-object v4, v0, LG9/n;->c:Ljava/util/List;

    .line 73
    .line 74
    check-cast v4, Ljava/util/List;

    .line 75
    .line 76
    iget-object v5, v0, LG9/n;->b:Lcom/apple/android/music/mediaapi/models/anthem/Revision;

    .line 77
    .line 78
    iget-object v6, v0, LG9/n;->a:LG9/g;

    .line 79
    .line 80
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    move-object v9, v5

    .line 84
    move-object v5, p0

    .line 85
    move-object p0, v6

    .line 86
    move-object v6, p1

    .line 87
    move-object p1, v9

    .line 88
    goto/16 :goto_3

    .line 89
    .line 90
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    new-instance p2, Ljava/util/ArrayList;

    .line 94
    .line 95
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 96
    .line 97
    .line 98
    new-instance v2, Ljava/util/ArrayList;

    .line 99
    .line 100
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/Revision;->getOperations()Ljava/util/ArrayList;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    new-instance v6, Ljava/util/ArrayList;

    .line 108
    .line 109
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 110
    .line 111
    .line 112
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    :cond_4
    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 117
    .line 118
    .line 119
    move-result v7

    .line 120
    if-eqz v7, :cond_5

    .line 121
    .line 122
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v7

    .line 126
    instance-of v8, v7, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;

    .line 127
    .line 128
    if-eqz v8, :cond_4

    .line 129
    .line 130
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_5
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 135
    .line 136
    .line 137
    move-result-object v5

    .line 138
    :cond_6
    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 139
    .line 140
    .line 141
    move-result v7

    .line 142
    if-eqz v7, :cond_8

    .line 143
    .line 144
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v7

    .line 148
    check-cast v7, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;

    .line 149
    .line 150
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->getCatalogId()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v8

    .line 154
    if-eqz v8, :cond_7

    .line 155
    .line 156
    invoke-virtual {p2, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    :cond_7
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->getCloudID()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v7

    .line 163
    if-eqz v7, :cond_6

    .line 164
    .line 165
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    goto :goto_2

    .line 169
    :cond_8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/Revision;->getId()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 173
    .line 174
    .line 175
    new-instance v5, Ljava/util/LinkedHashMap;

    .line 176
    .line 177
    invoke-direct {v5}, Ljava/util/LinkedHashMap;-><init>()V

    .line 178
    .line 179
    .line 180
    iput-object p0, v0, LG9/n;->a:LG9/g;

    .line 181
    .line 182
    iput-object p1, v0, LG9/n;->b:Lcom/apple/android/music/mediaapi/models/anthem/Revision;

    .line 183
    .line 184
    iput-object p2, v0, LG9/n;->c:Ljava/util/List;

    .line 185
    .line 186
    iput-object v2, v0, LG9/n;->d:Ljava/lang/Object;

    .line 187
    .line 188
    iput-object v6, v0, LG9/n;->e:Ljava/util/ArrayList;

    .line 189
    .line 190
    iput-object v5, v0, LG9/n;->f:Ljava/util/LinkedHashMap;

    .line 191
    .line 192
    iput v4, v0, LG9/n;->j:I

    .line 193
    .line 194
    invoke-virtual {p0, p2, v2, v5, v0}, LG9/g;->h(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/io/Serializable;

    .line 195
    .line 196
    .line 197
    move-result-object v4

    .line 198
    if-ne v4, v1, :cond_9

    .line 199
    .line 200
    goto :goto_4

    .line 201
    :cond_9
    move-object v9, v4

    .line 202
    move-object v4, p2

    .line 203
    move-object p2, v9

    .line 204
    :goto_3
    check-cast p2, Ljava/util/Set;

    .line 205
    .line 206
    check-cast v4, Ljava/lang/Iterable;

    .line 207
    .line 208
    move-object v7, p2

    .line 209
    check-cast v7, Ljava/lang/Iterable;

    .line 210
    .line 211
    invoke-static {v4, v7}, Lbi/v;->r0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;

    .line 212
    .line 213
    .line 214
    move-result-object v4

    .line 215
    check-cast v2, Ljava/lang/Iterable;

    .line 216
    .line 217
    invoke-static {v2, v7}, Lbi/v;->r0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;

    .line 218
    .line 219
    .line 220
    move-result-object v2

    .line 221
    iget-object v7, p0, LG9/g;->a:Ljava/lang/String;

    .line 222
    .line 223
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/Revision;->getId()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 227
    .line 228
    .line 229
    invoke-interface {p2}, Ljava/util/Set;->size()I

    .line 230
    .line 231
    .line 232
    invoke-interface {v5}, Ljava/util/Map;->size()I

    .line 233
    .line 234
    .line 235
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 242
    .line 243
    .line 244
    move-result p2

    .line 245
    if-eqz p2, :cond_a

    .line 246
    .line 247
    return-object v5

    .line 248
    :cond_a
    iput-object p0, v0, LG9/n;->a:LG9/g;

    .line 249
    .line 250
    iput-object p1, v0, LG9/n;->b:Lcom/apple/android/music/mediaapi/models/anthem/Revision;

    .line 251
    .line 252
    iput-object v6, v0, LG9/n;->c:Ljava/util/List;

    .line 253
    .line 254
    iput-object v5, v0, LG9/n;->d:Ljava/lang/Object;

    .line 255
    .line 256
    const/4 p2, 0x0

    .line 257
    iput-object p2, v0, LG9/n;->e:Ljava/util/ArrayList;

    .line 258
    .line 259
    iput-object p2, v0, LG9/n;->f:Ljava/util/LinkedHashMap;

    .line 260
    .line 261
    iput v3, v0, LG9/n;->j:I

    .line 262
    .line 263
    iget-object p2, p0, LG9/g;->d:LG9/s;

    .line 264
    .line 265
    invoke-virtual {p2, v4, v0}, LG9/s;->a(Ljava/util/List;Lgi/c;)Ljava/io/Serializable;

    .line 266
    .line 267
    .line 268
    move-result-object p2

    .line 269
    if-ne p2, v1, :cond_b

    .line 270
    .line 271
    :goto_4
    return-object v1

    .line 272
    :cond_b
    move-object v0, p0

    .line 273
    move-object v1, p1

    .line 274
    move-object p0, v5

    .line 275
    move-object p1, v6

    .line 276
    :goto_5
    check-cast p2, Ljava/util/Map;

    .line 277
    .line 278
    invoke-interface {p0, p2}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 279
    .line 280
    .line 281
    iget-object p2, v0, LG9/g;->a:Ljava/lang/String;

    .line 282
    .line 283
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/anthem/Revision;->getId()Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 287
    .line 288
    .line 289
    invoke-interface {p0}, Ljava/util/Map;->size()I

    .line 290
    .line 291
    .line 292
    return-object p0
.end method
