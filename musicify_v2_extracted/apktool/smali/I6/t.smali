.class public final synthetic LI6/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LG6/k;
.implements LJ4/e1$c;
.implements LDh/g;
.implements LDh/e;
.implements Lcom/airbnb/epoxy/g0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LI6/t;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LI6/t;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, LI6/t;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/Throwable;

    .line 7
    .line 8
    instance-of v0, p1, Lcom/apple/android/music/model/ServerException;

    .line 9
    .line 10
    iget-object p0, p0, LI6/t;->b:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Lcom/apple/android/music/utils/y;

    .line 13
    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    check-cast p1, Lcom/apple/android/music/model/ServerException;

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/apple/android/music/model/ServerException;->getErrorCode()I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    const v0, -0xc350

    .line 23
    .line 24
    .line 25
    if-ne v0, p1, :cond_0

    .line 26
    .line 27
    iget v0, p0, Lcom/apple/android/music/utils/y;->i:I

    .line 28
    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/utils/y;->c()V

    .line 32
    .line 33
    .line 34
    iget p1, p0, Lcom/apple/android/music/utils/y;->i:I

    .line 35
    .line 36
    add-int/lit8 p1, p1, 0x1

    .line 37
    .line 38
    iput p1, p0, Lcom/apple/android/music/utils/y;->i:I

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_0
    if-eqz p1, :cond_1

    .line 42
    .line 43
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    const-string p1, ""

    .line 49
    .line 50
    :goto_0
    sget-object v0, Lcom/apple/android/music/utils/y$c;->STATUS_UNKNOWN:Lcom/apple/android/music/utils/y$c;

    .line 51
    .line 52
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/utils/y;->e(Lcom/apple/android/music/utils/y$c;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    sget-object p1, Lcom/apple/android/music/utils/y$c;->STATUS_UNKNOWN:Lcom/apple/android/music/utils/y$c;

    .line 57
    .line 58
    invoke-virtual {p0, p1}, Lcom/apple/android/music/utils/y;->d(Lcom/apple/android/music/utils/y$c;)V

    .line 59
    .line 60
    .line 61
    :goto_1
    return-void

    .line 62
    :pswitch_0
    iget-object p0, p0, LI6/t;->b:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast p0, Lcom/apple/android/music/connect/activity/UserFollowViewModel;

    .line 65
    .line 66
    check-cast p1, Ljava/lang/Throwable;

    .line 67
    .line 68
    invoke-static {p0, p1}, Lcom/apple/android/music/connect/activity/UserFollowViewModel;->b(Lcom/apple/android/music/connect/activity/UserFollowViewModel;Ljava/lang/Throwable;)V

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    nop

    .line 73
    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_0
    .end packed-switch
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    iget-object p0, p0, LI6/t;->b:Ljava/lang/Object;

    .line 4
    .line 5
    move-object v1, p0

    .line 6
    check-cast v1, Lcom/apple/android/music/common/N;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    new-instance p0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lcom/apple/android/music/common/K;

    .line 31
    .line 32
    iget v3, v2, Lcom/apple/android/music/common/K;->c:I

    .line 33
    .line 34
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-virtual {p0, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-nez v3, :cond_0

    .line 43
    .line 44
    iget v3, v2, Lcom/apple/android/music/common/K;->c:I

    .line 45
    .line 46
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    new-instance v4, Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    :cond_0
    iget v3, v2, Lcom/apple/android/music/common/K;->c:I

    .line 59
    .line 60
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-virtual {p0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    check-cast v3, Ljava/util/List;

    .line 69
    .line 70
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    new-instance v5, Ljava/util/concurrent/CountDownLatch;

    .line 75
    .line 76
    invoke-virtual {p0}, Ljava/util/HashMap;->size()I

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    invoke-direct {v5, v0}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p0}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 88
    .line 89
    .line 90
    move-result-object v6

    .line 91
    :goto_1
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-eqz v0, :cond_3

    .line 96
    .line 97
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    check-cast v0, Ljava/util/Map$Entry;

    .line 102
    .line 103
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    check-cast v2, Ljava/lang/Integer;

    .line 108
    .line 109
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    new-instance v4, Ljava/util/ArrayList;

    .line 114
    .line 115
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 116
    .line 117
    .line 118
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    check-cast v0, Ljava/util/List;

    .line 123
    .line 124
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 129
    .line 130
    .line 131
    move-result v7

    .line 132
    if-eqz v7, :cond_2

    .line 133
    .line 134
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v7

    .line 138
    check-cast v7, Lcom/apple/android/music/common/K;

    .line 139
    .line 140
    iget-wide v7, v7, Lcom/apple/android/music/common/K;->a:J

    .line 141
    .line 142
    invoke-static {v2, v7, v8}, LF9/o;->h(IJ)LM6/d;

    .line 143
    .line 144
    .line 145
    move-result-object v7

    .line 146
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    goto :goto_2

    .line 150
    :cond_2
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 151
    .line 152
    .line 153
    invoke-virtual {p0}, Ljava/util/HashMap;->size()I

    .line 154
    .line 155
    .line 156
    invoke-static {}, LF9/o;->t()Z

    .line 157
    .line 158
    .line 159
    move-result v3

    .line 160
    move-object v2, v0

    .line 161
    new-instance v0, Lcom/apple/android/music/common/L;

    .line 162
    .line 163
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/common/L;-><init>(Lcom/apple/android/music/common/N;Ljava/util/List;ZLjava/util/ArrayList;Ljava/util/concurrent/CountDownLatch;)V

    .line 164
    .line 165
    .line 166
    const/4 v3, 0x0

    .line 167
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    check-cast v2, Lcom/apple/android/music/common/K;

    .line 172
    .line 173
    iget-boolean v2, v2, Lcom/apple/android/music/common/K;->e:Z

    .line 174
    .line 175
    invoke-static {v4, v2}, Lcom/apple/android/music/common/N;->z(Ljava/util/List;Z)Lzh/m;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    new-instance v3, Lcom/apple/android/music/common/D0;

    .line 180
    .line 181
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 182
    .line 183
    .line 184
    new-instance v7, LEa/l;

    .line 185
    .line 186
    const/4 v8, 0x1

    .line 187
    invoke-direct {v7, v4, v8, v5}, LEa/l;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    iput-object v7, v3, Lcom/apple/android/music/common/D0;->a:LDh/e;

    .line 191
    .line 192
    invoke-virtual {v3}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 193
    .line 194
    .line 195
    move-result-object v3

    .line 196
    invoke-virtual {v2, v0, v3}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 197
    .line 198
    .line 199
    goto :goto_1

    .line 200
    :cond_3
    :try_start_0
    sget-object p0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 201
    .line 202
    const-wide/16 v0, 0xa

    .line 203
    .line 204
    invoke-virtual {v5, v0, v1, p0}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 205
    .line 206
    .line 207
    goto :goto_3

    .line 208
    :catch_0
    move-exception v0

    .line 209
    move-object p0, v0

    .line 210
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 211
    .line 212
    .line 213
    :goto_3
    check-cast p1, Ljava/util/List;

    .line 214
    .line 215
    new-instance p0, LIh/j;

    .line 216
    .line 217
    check-cast p1, Ljava/util/List;

    .line 218
    .line 219
    invoke-direct {p0, p1}, LIh/j;-><init>(Ljava/util/List;)V

    .line 220
    .line 221
    .line 222
    return-object p0
.end method

.method public b(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V
    .locals 2

    .line 1
    iget-object p0, p0, LI6/t;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LI6/u;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-object v0, p1

    .line 9
    check-cast v0, Ly6/b;

    .line 10
    .line 11
    iget-wide v0, v0, Ly6/b;->d:D

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LI6/u;->x(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public d(Lcom/airbnb/epoxy/w;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc8/a;

    .line 2
    .line 3
    check-cast p2, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 4
    .line 5
    iget-object p0, p0, LI6/t;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lc8/b;

    .line 8
    .line 9
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->v(Lc8/b;Lc8/a;Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public e(LJ4/r;I)V
    .locals 0

    .line 1
    iget-object p0, p0, LI6/t;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LJ4/e1;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/e1;->c:LJ4/z1;

    .line 6
    .line 7
    invoke-interface {p1, p0, p2}, LJ4/r;->e0(LJ4/q;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
