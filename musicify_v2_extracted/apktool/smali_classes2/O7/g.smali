.class public final LO7/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/e<",
        "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;",
        ">;"
    }
.end annotation


# static fields
.field public static volatile f:LO7/g;


# instance fields
.field public a:LHh/i;

.field public b:LAh/b;

.field public c:[LO7/e;

.field public d:I

.field public final e:LXh/b;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, LO7/g;->d:I

    .line 6
    .line 7
    new-instance v0, LXh/b;

    .line 8
    .line 9
    invoke-direct {v0}, LXh/b;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, LO7/g;->e:LXh/b;

    .line 13
    .line 14
    return-void
.end method

.method public static a(Lv6/a;)Ljava/util/LinkedList;
    .locals 8

    .line 1
    new-instance v0, Ljava/util/LinkedList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lv6/a;->a:Ljava/util/HashMap;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_2

    .line 21
    .line 22
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, LM6/d;

    .line 27
    .line 28
    invoke-virtual {p0, v2}, Lv6/a;->a(LM6/d;)Ljava/util/Vector;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    const/4 v4, 0x0

    .line 33
    :goto_0
    invoke-virtual {v3}, Ljava/util/Vector;->size()I

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    if-ge v4, v5, :cond_0

    .line 38
    .line 39
    invoke-virtual {v3, v4}, Ljava/util/Vector;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    check-cast v5, Lv6/a$a;

    .line 44
    .line 45
    iget-object v6, v2, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 46
    .line 47
    invoke-virtual {v6}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNative;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    invoke-virtual {v6}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNative;->itemID()J

    .line 52
    .line 53
    .line 54
    move-result-wide v6

    .line 55
    iput-wide v6, v5, Lv6/a$a;->d:J

    .line 56
    .line 57
    invoke-virtual {v2}, LM6/d;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    iget-object v6, v5, Lv6/a$a;->c:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 61
    .line 62
    invoke-static {v6}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    sget-object v7, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 66
    .line 67
    if-ne v6, v7, :cond_1

    .line 68
    .line 69
    invoke-virtual {v0, v5}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_2
    return-object v0
.end method

.method public static b(Lcom/apple/android/medialibrary/results/l;)Ljava/util/LinkedList;
    .locals 11

    .line 1
    new-instance v0, Ljava/util/LinkedList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 4
    .line 5
    .line 6
    if-eqz p0, :cond_b

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    iget-object v2, p0, Lcom/apple/android/medialibrary/results/l;->a:Lcom/apple/android/medialibrary/results/l$a;

    .line 13
    .line 14
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    move v3, v2

    .line 19
    :goto_0
    if-ge v3, v1, :cond_b

    .line 20
    .line 21
    invoke-virtual {p0, v3}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 26
    .line 27
    .line 28
    move-result-wide v5

    .line 29
    invoke-static {v5, v6}, Li7/a;->i(J)Z

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    const/4 v6, 0x1

    .line 34
    if-eqz v5, :cond_9

    .line 35
    .line 36
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 37
    .line 38
    .line 39
    move-result-wide v7

    .line 40
    const-wide/16 v9, 0x0

    .line 41
    .line 42
    cmp-long v5, v7, v9

    .line 43
    .line 44
    if-nez v5, :cond_1

    .line 45
    .line 46
    :cond_0
    move v5, v2

    .line 47
    goto :goto_5

    .line 48
    :cond_1
    invoke-static {v7, v8}, Li7/a;->c(J)Ljava/io/File;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    invoke-virtual {v5}, Ljava/io/File;->exists()Z

    .line 53
    .line 54
    .line 55
    move-result v7

    .line 56
    if-eqz v7, :cond_0

    .line 57
    .line 58
    invoke-virtual {v5}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    if-eqz v5, :cond_0

    .line 63
    .line 64
    array-length v7, v5

    .line 65
    if-lez v7, :cond_0

    .line 66
    .line 67
    move v7, v2

    .line 68
    :goto_1
    array-length v8, v5

    .line 69
    if-ge v7, v8, :cond_0

    .line 70
    .line 71
    aget-object v8, v5, v7

    .line 72
    .line 73
    if-eqz v8, :cond_5

    .line 74
    .line 75
    invoke-virtual {v8}, Ljava/io/File;->canRead()Z

    .line 76
    .line 77
    .line 78
    move-result v9

    .line 79
    if-nez v9, :cond_2

    .line 80
    .line 81
    goto :goto_3

    .line 82
    :cond_2
    :try_start_0
    invoke-virtual {v8}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v9

    .line 86
    const-string v10, ".jpg"

    .line 87
    .line 88
    invoke-virtual {v9, v10}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 89
    .line 90
    .line 91
    move-result v10

    .line 92
    if-nez v10, :cond_4

    .line 93
    .line 94
    const-string v10, ".jpeg"

    .line 95
    .line 96
    invoke-virtual {v9, v10}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 97
    .line 98
    .line 99
    move-result v9

    .line 100
    if-eqz v9, :cond_3

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_3
    move v8, v2

    .line 104
    goto :goto_4

    .line 105
    :cond_4
    :goto_2
    invoke-static {v8}, Li7/a;->j(Ljava/io/File;)Z

    .line 106
    .line 107
    .line 108
    move-result v8
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 109
    goto :goto_4

    .line 110
    :catch_0
    move-exception v8

    .line 111
    invoke-virtual {v8}, Ljava/lang/Throwable;->printStackTrace()V

    .line 112
    .line 113
    .line 114
    :cond_5
    :goto_3
    move v8, v6

    .line 115
    :goto_4
    if-eqz v8, :cond_6

    .line 116
    .line 117
    move v5, v6

    .line 118
    goto :goto_5

    .line 119
    :cond_6
    add-int/lit8 v7, v7, 0x1

    .line 120
    .line 121
    goto :goto_1

    .line 122
    :goto_5
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 123
    .line 124
    .line 125
    move-result-wide v7

    .line 126
    invoke-static {v7, v8}, Li7/a;->h(J)Z

    .line 127
    .line 128
    .line 129
    move-result v7

    .line 130
    if-nez v5, :cond_8

    .line 131
    .line 132
    if-nez v7, :cond_7

    .line 133
    .line 134
    goto :goto_6

    .line 135
    :cond_7
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 136
    .line 137
    .line 138
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 139
    .line 140
    .line 141
    move v6, v2

    .line 142
    goto :goto_7

    .line 143
    :cond_8
    :goto_6
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 144
    .line 145
    .line 146
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 147
    .line 148
    .line 149
    goto :goto_7

    .line 150
    :cond_9
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 151
    .line 152
    .line 153
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 154
    .line 155
    .line 156
    :goto_7
    if-eqz v6, :cond_a

    .line 157
    .line 158
    invoke-static {v4}, LM6/d;->a(Lcom/apple/android/music/model/CollectionItemView;)LM6/d;

    .line 159
    .line 160
    .line 161
    move-result-object v4

    .line 162
    invoke-virtual {v0, v4}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    :cond_a
    add-int/lit8 v3, v3, 0x1

    .line 166
    .line 167
    goto/16 :goto_0

    .line 168
    .line 169
    :cond_b
    return-object v0
.end method

.method public static c()LO7/g;
    .locals 2

    .line 1
    sget-object v0, LO7/g;->f:LO7/g;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-class v0, LO7/g;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    new-instance v1, LO7/g;

    .line 9
    .line 10
    invoke-direct {v1}, LO7/g;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v1, LO7/g;->f:LO7/g;

    .line 14
    .line 15
    monitor-exit v0

    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception v1

    .line 18
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    throw v1

    .line 20
    :cond_0
    :goto_0
    sget-object v0, LO7/g;->f:LO7/g;

    .line 21
    .line 22
    return-object v0
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 7
    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, LO7/g;->f()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final d(Ljava/util/List;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lv6/a$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LO7/g;->e:LXh/b;

    .line 3
    .line 4
    if-eqz p1, :cond_9

    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    goto/16 :goto_5

    .line 13
    .line 14
    :cond_0
    iget v2, p0, LO7/g;->d:I

    .line 15
    .line 16
    const/4 v3, 0x2

    .line 17
    if-eq v2, v3, :cond_1

    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    new-instance v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 21
    .line 22
    invoke-direct {v2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 23
    .line 24
    .line 25
    const/4 v3, 0x3

    .line 26
    iput v3, p0, LO7/g;->d:I

    .line 27
    .line 28
    new-instance v4, LO7/d;

    .line 29
    .line 30
    invoke-direct {v4, v3}, LO7/d;-><init>(I)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1, v4}, LXh/b;->c(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    move-object v1, p1

    .line 37
    check-cast v1, Ljava/util/List;

    .line 38
    .line 39
    sget v3, Lzh/c;->a:I

    .line 40
    .line 41
    new-instance v3, LIh/j;

    .line 42
    .line 43
    check-cast v1, Ljava/util/List;

    .line 44
    .line 45
    invoke-direct {v3, v1}, LIh/j;-><init>(Ljava/util/List;)V

    .line 46
    .line 47
    .line 48
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v1}, Ljava/lang/Runtime;->availableProcessors()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    const-string v4, "parallelism"

    .line 57
    .line 58
    invoke-static {v1, v4}, Lcom/apple/android/music/library3/librarypin/j;->i(ILjava/lang/String;)V

    .line 59
    .line 60
    .line 61
    sget v4, Lzh/c;->a:I

    .line 62
    .line 63
    const-string v5, "prefetch"

    .line 64
    .line 65
    invoke-static {v4, v5}, Lcom/apple/android/music/library3/librarypin/j;->i(ILjava/lang/String;)V

    .line 66
    .line 67
    .line 68
    new-instance v6, LLh/a;

    .line 69
    .line 70
    invoke-direct {v6, v3, v1, v4}, LLh/a;-><init>(LIh/j;II)V

    .line 71
    .line 72
    .line 73
    sget-object v1, LWh/a;->c:LOh/f;

    .line 74
    .line 75
    const-string v3, "scheduler is null"

    .line 76
    .line 77
    invoke-static {v1, v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    invoke-static {v4, v5}, Lcom/apple/android/music/library3/librarypin/j;->i(ILjava/lang/String;)V

    .line 81
    .line 82
    .line 83
    new-instance v3, LLh/c;

    .line 84
    .line 85
    invoke-direct {v3, v6, v1, v4}, LLh/c;-><init>(LLh/a;LOh/f;I)V

    .line 86
    .line 87
    .line 88
    new-instance v1, LO7/f;

    .line 89
    .line 90
    invoke-direct {v1, p0, v2, p1}, LO7/f;-><init>(LO7/g;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/List;)V

    .line 91
    .line 92
    .line 93
    new-instance v4, LLh/b;

    .line 94
    .line 95
    invoke-direct {v4, v3, v1}, LLh/b;-><init>(LLh/c;LO7/f;)V

    .line 96
    .line 97
    .line 98
    iget-object v1, v4, LLh/b;->b:LLh/c;

    .line 99
    .line 100
    iget-object v3, v1, LLh/c;->b:LLh/a;

    .line 101
    .line 102
    iget v3, v3, LLh/a;->c:I

    .line 103
    .line 104
    invoke-virtual {v2, v3}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 105
    .line 106
    .line 107
    new-array v2, v3, [LO7/e;

    .line 108
    .line 109
    iput-object v2, p0, LO7/g;->c:[LO7/e;

    .line 110
    .line 111
    move v2, v0

    .line 112
    :goto_0
    if-ge v2, v3, :cond_2

    .line 113
    .line 114
    iget-object v5, p0, LO7/g;->c:[LO7/e;

    .line 115
    .line 116
    new-instance v6, LO7/e;

    .line 117
    .line 118
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 119
    .line 120
    .line 121
    aput-object v6, v5, v2

    .line 122
    .line 123
    add-int/lit8 v2, v2, 0x1

    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_2
    iget-object p0, p0, LO7/g;->c:[LO7/e;

    .line 127
    .line 128
    invoke-virtual {v4, p0}, Lde/f;->g1([Lzk/b;)Z

    .line 129
    .line 130
    .line 131
    move-result v2

    .line 132
    if-nez v2, :cond_3

    .line 133
    .line 134
    goto :goto_4

    .line 135
    :cond_3
    array-length v2, p0

    .line 136
    new-array v3, v2, [Lzk/b;

    .line 137
    .line 138
    move v5, v0

    .line 139
    :goto_1
    if-ge v5, v2, :cond_4

    .line 140
    .line 141
    new-instance v6, LLh/b$a;

    .line 142
    .line 143
    aget-object v7, p0, v5

    .line 144
    .line 145
    invoke-direct {v6, v7, v4}, LLh/b$a;-><init>(Lzk/b;LLh/b;)V

    .line 146
    .line 147
    .line 148
    aput-object v6, v3, v5

    .line 149
    .line 150
    add-int/lit8 v5, v5, 0x1

    .line 151
    .line 152
    goto :goto_1

    .line 153
    :cond_4
    invoke-virtual {v1, v3}, Lde/f;->g1([Lzk/b;)Z

    .line 154
    .line 155
    .line 156
    move-result p0

    .line 157
    if-nez p0, :cond_5

    .line 158
    .line 159
    goto :goto_4

    .line 160
    :cond_5
    array-length p0, v3

    .line 161
    new-array v2, p0, [Lzk/b;

    .line 162
    .line 163
    iget-object v4, v1, LLh/c;->c:LOh/f;

    .line 164
    .line 165
    instance-of v5, v4, LOh/m;

    .line 166
    .line 167
    if-eqz v5, :cond_6

    .line 168
    .line 169
    check-cast v4, LOh/m;

    .line 170
    .line 171
    new-instance v0, LLh/c$b;

    .line 172
    .line 173
    invoke-direct {v0, v1, v3, v2}, LLh/c$b;-><init>(LLh/c;[Lzk/b;[Lzk/b;)V

    .line 174
    .line 175
    .line 176
    invoke-interface {v4, p0, v0}, LOh/m;->a(ILLh/c$b;)V

    .line 177
    .line 178
    .line 179
    goto :goto_3

    .line 180
    :cond_6
    :goto_2
    if-ge v0, p0, :cond_7

    .line 181
    .line 182
    invoke-virtual {v4}, LOh/f;->b()Lzh/l$b;

    .line 183
    .line 184
    .line 185
    move-result-object v5

    .line 186
    invoke-virtual {v1, v0, v3, v2, v5}, LLh/c;->h1(I[Lzk/b;[Lzk/b;Lzh/l$b;)V

    .line 187
    .line 188
    .line 189
    add-int/lit8 v0, v0, 0x1

    .line 190
    .line 191
    goto :goto_2

    .line 192
    :cond_7
    :goto_3
    iget-object p0, v1, LLh/c;->b:LLh/a;

    .line 193
    .line 194
    invoke-virtual {p0, v2}, Lde/f;->g1([Lzk/b;)Z

    .line 195
    .line 196
    .line 197
    move-result v0

    .line 198
    if-nez v0, :cond_8

    .line 199
    .line 200
    goto :goto_4

    .line 201
    :cond_8
    new-instance v0, LLh/a$a;

    .line 202
    .line 203
    iget v1, p0, LLh/a;->d:I

    .line 204
    .line 205
    invoke-direct {v0, v2, v1}, LLh/a$a;-><init>([Lzk/b;I)V

    .line 206
    .line 207
    .line 208
    iget-object p0, p0, LLh/a;->b:LIh/j;

    .line 209
    .line 210
    invoke-virtual {p0, v0}, Lzh/c;->g(Lzh/f;)V

    .line 211
    .line 212
    .line 213
    :goto_4
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 214
    .line 215
    .line 216
    return-void

    .line 217
    :cond_9
    :goto_5
    const/4 p1, 0x4

    .line 218
    iput p1, p0, LO7/g;->d:I

    .line 219
    .line 220
    new-instance p0, LO7/d;

    .line 221
    .line 222
    invoke-direct {p0, p1}, LO7/d;-><init>(I)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v1, p0}, LXh/b;->c(Ljava/lang/Object;)V

    .line 226
    .line 227
    .line 228
    return-void
.end method

.method public final e()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 9
    .line 10
    iget-object v1, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 11
    .line 12
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    sget-object v2, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 16
    .line 17
    if-ne v1, v2, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, LO7/g;->f()V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->p:LXh/c;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sget-object v1, LFh/a;->e:LFh/a$j;

    .line 34
    .line 35
    invoke-virtual {v0, p0, v1}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iput-object v0, p0, LO7/g;->a:LHh/i;

    .line 40
    .line 41
    return-void
.end method

.method public final f()V
    .locals 10

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LO7/g;->e:LXh/b;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    iput v2, p0, LO7/g;->d:I

    .line 11
    .line 12
    new-instance p0, LO7/d;

    .line 13
    .line 14
    invoke-direct {p0, v2}, LO7/d;-><init>(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, p0}, LXh/b;->c(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    const/4 v3, 0x1

    .line 22
    iput v3, p0, LO7/g;->d:I

    .line 23
    .line 24
    new-instance v4, LO7/d;

    .line 25
    .line 26
    invoke-direct {v4, v3}, LO7/d;-><init>(I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, v4}, LXh/b;->c(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    new-instance v1, LN6/f$a;

    .line 33
    .line 34
    invoke-direct {v1}, LN6/f$a;-><init>()V

    .line 35
    .line 36
    .line 37
    sget-object v3, LN6/g$c;->MediaTypeMusicVideo:LN6/g$c;

    .line 38
    .line 39
    invoke-virtual {v1, v3}, LN6/f$a;->c(LN6/g$c;)V

    .line 40
    .line 41
    .line 42
    sget-object v4, LN6/g$c;->MediaTypeMovie:LN6/g$c;

    .line 43
    .line 44
    invoke-virtual {v1, v4}, LN6/f$a;->b(LN6/g$c;)V

    .line 45
    .line 46
    .line 47
    sget-object v5, LN6/g$c;->MediaTypeTVShow:LN6/g$c;

    .line 48
    .line 49
    invoke-virtual {v1, v5}, LN6/f$a;->b(LN6/g$c;)V

    .line 50
    .line 51
    .line 52
    iput-boolean v2, v1, LN6/h$a;->f:Z

    .line 53
    .line 54
    sget-object v6, LN6/g$a;->Downloaded:LN6/g$a;

    .line 55
    .line 56
    iput-object v6, v1, LN6/h$a;->c:LN6/g$a;

    .line 57
    .line 58
    new-instance v7, LN6/f;

    .line 59
    .line 60
    invoke-direct {v7, v1}, LN6/f;-><init>(LN6/f$a;)V

    .line 61
    .line 62
    .line 63
    move-object v1, v0

    .line 64
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    .line 65
    .line 66
    invoke-virtual {v1, v7}, Lcom/apple/android/medialibrary/library/a;->g(LN6/g;)Lzh/m;

    .line 67
    .line 68
    .line 69
    move-result-object v7

    .line 70
    new-instance v8, LN6/a$b;

    .line 71
    .line 72
    invoke-direct {v8}, LN6/a$b;-><init>()V

    .line 73
    .line 74
    .line 75
    sget-object v9, LN6/a$a;->COMPILATION:LN6/a$a;

    .line 76
    .line 77
    invoke-virtual {v8, v9}, LN6/a$b;->b(LN6/a$a;)V

    .line 78
    .line 79
    .line 80
    iput-object v6, v8, LN6/a$b;->o:LN6/g$a;

    .line 81
    .line 82
    iput-boolean v2, v8, LN6/h$a;->f:Z

    .line 83
    .line 84
    invoke-virtual {v8, v4}, LN6/a$b;->c(LN6/g$c;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v8, v3}, LN6/a$b;->c(LN6/g$c;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v8, v5}, LN6/a$b;->c(LN6/g$c;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v8}, LN6/a$b;->a()LN6/g;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    invoke-virtual {v1, v3}, Lcom/apple/android/medialibrary/library/a;->v(LN6/g;)Lzh/m;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    new-instance v4, LN6/b$a;

    .line 102
    .line 103
    invoke-direct {v4}, LN6/b$a;-><init>()V

    .line 104
    .line 105
    .line 106
    iput-boolean v2, v4, LN6/b$a;->n:Z

    .line 107
    .line 108
    iput-boolean v2, v4, LN6/h$a;->f:Z

    .line 109
    .line 110
    iput-object v6, v4, LN6/h$a;->c:LN6/g$a;

    .line 111
    .line 112
    new-instance v2, LN6/b;

    .line 113
    .line 114
    invoke-direct {v2, v4}, LN6/b;-><init>(LN6/b$a;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/library/a;->h(LN6/g;)Lzh/m;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    new-instance v4, LN6/i$a;

    .line 122
    .line 123
    invoke-direct {v4}, LN6/i$a;-><init>()V

    .line 124
    .line 125
    .line 126
    iput-object v6, v4, LN6/h$a;->c:LN6/g$a;

    .line 127
    .line 128
    invoke-virtual {v4}, LN6/i$a;->a()LN6/g;

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    invoke-virtual {v1, v4}, Lcom/apple/android/medialibrary/library/a;->R(LN6/g;)Lzh/m;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    new-instance v4, LJ4/I0;

    .line 137
    .line 138
    invoke-direct {v4, p0}, LJ4/I0;-><init>(Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    invoke-static {v3, v2, v1, v7, v4}, Lzh/m;->n(Lzh/m;Lzh/m;Lzh/m;Lzh/m;LDh/f;)Lzh/m;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    new-instance v2, LJ4/X3;

    .line 146
    .line 147
    invoke-direct {v2, p0, v0}, LJ4/X3;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v1, v2}, Lzh/m;->f(LDh/g;)LMh/i;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    sget-object v1, LWh/a;->c:LOh/f;

    .line 155
    .line 156
    invoke-virtual {v0, v1}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    invoke-virtual {v0, v1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    new-instance v1, LO7/g$a;

    .line 169
    .line 170
    invoke-direct {v1, p0}, LO7/g$a;-><init>(LO7/g;)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v0, v1}, Lzh/m;->b(Lzh/o;)V

    .line 174
    .line 175
    .line 176
    return-void
.end method

.method public final g()V
    .locals 4

    .line 1
    iget-object v0, p0, LO7/g;->a:LHh/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LHh/i;->e()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LO7/g;->a:LHh/i;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, LO7/g;->b:LAh/b;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-interface {v0}, LAh/b;->e()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    iget-object v0, p0, LO7/g;->b:LAh/b;

    .line 30
    .line 31
    invoke-interface {v0}, LAh/b;->dispose()V

    .line 32
    .line 33
    .line 34
    :cond_1
    iget-object v0, p0, LO7/g;->c:[LO7/e;

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    move v0, v1

    .line 40
    :goto_0
    iget-object v2, p0, LO7/g;->c:[LO7/e;

    .line 41
    .line 42
    array-length v3, v2

    .line 43
    if-ge v0, v3, :cond_3

    .line 44
    .line 45
    aget-object v2, v2, v0

    .line 46
    .line 47
    if-eqz v2, :cond_2

    .line 48
    .line 49
    iget-object v2, v2, LO7/e;->a:Lzk/c;

    .line 50
    .line 51
    if-eqz v2, :cond_2

    .line 52
    .line 53
    invoke-interface {v2}, Lzk/c;->cancel()V

    .line 54
    .line 55
    .line 56
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_3
    iput v1, p0, LO7/g;->d:I

    .line 60
    .line 61
    iget-object p0, p0, LO7/g;->e:LXh/b;

    .line 62
    .line 63
    new-instance v0, LO7/d;

    .line 64
    .line 65
    invoke-direct {v0, v1}, LO7/d;-><init>(I)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, v0}, LXh/b;->c(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    return-void
.end method
