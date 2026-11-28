.class public final Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/data/emoji/repository/EmojiRepository;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0017\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0082@\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0019\u0010\u000f\u001a\u00020\r2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010JI\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\u00190\u00182\u000c\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\r0\u00112\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0015\u001a\u00020\u00082\u0006\u0010\u0016\u001a\u00020\u00082\u0006\u0010\u0017\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJO\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u00190\u00182\u000c\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\r0\u00112\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u00112\u000c\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0016\u001a\u00020\u00082\u0006\u0010\u0017\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJG\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00020\u00190\u00182\u000c\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\r0\u00112\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u00112\u000c\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0017\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0008H\u0096@\u00a2\u0006\u0004\u0008!\u0010\"J\u0017\u0010$\u001a\u00020\n2\u0006\u0010#\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008$\u0010%J\u0015\u0010&\u001a\u0008\u0012\u0004\u0012\u00020\u00190\u0018H\u0016\u00a2\u0006\u0004\u0008&\u0010\'J\u0010\u0010(\u001a\u00020\u0008H\u0096@\u00a2\u0006\u0004\u0008(\u0010\"J\u0018\u0010)\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0096@\u00a2\u0006\u0004\u0008)\u0010\u000cJ\u000f\u0010*\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010-R\u001c\u0010/\u001a\n .*\u0004\u0018\u00010\r0\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008/\u00100R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00082\u00103R\u0016\u00104\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00084\u00105\u00a8\u00066"
    }
    d2 = {
        "Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;",
        "Lcom/apple/android/music/data/emoji/repository/EmojiRepository;",
        "Landroid/content/Context;",
        "context",
        "Lcom/apple/android/music/data/emoji/remote/EmojiCollector;",
        "emojiCollector",
        "<init>",
        "(Landroid/content/Context;Lcom/apple/android/music/data/emoji/remote/EmojiCollector;)V",
        "",
        "fromLocalAsset",
        "",
        "fetchEmoji",
        "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "query",
        "sanitizeQuery",
        "(Ljava/lang/String;)Ljava/lang/String;",
        "",
        "names",
        "",
        "groupIds",
        "withSubGroups",
        "withEmojis",
        "combination",
        "LQj/g;",
        "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;",
        "getEmojiGroups",
        "([Ljava/lang/String;[Ljava/lang/Integer;ZZLjava/lang/String;)LQj/g;",
        "subGroupIds",
        "getEmojiSubGroups",
        "([Ljava/lang/String;[Ljava/lang/Integer;[Ljava/lang/Integer;ZLjava/lang/String;)LQj/g;",
        "getEmojis",
        "([Ljava/lang/String;[Ljava/lang/Integer;[Ljava/lang/Integer;Ljava/lang/String;)LQj/g;",
        "isLastEmojiFetchComplete",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "codePoint",
        "insertRecentlyUsed",
        "(Ljava/lang/String;)V",
        "getRecentlyUsed",
        "()LQj/g;",
        "isEmojiAvailableLocally",
        "importEmojis",
        "ensureEmojiWorkerIsRunning",
        "()V",
        "Landroid/content/Context;",
        "Lcom/apple/android/music/data/emoji/remote/EmojiCollector;",
        "kotlin.jvm.PlatformType",
        "TAG",
        "Ljava/lang/String;",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "isFetchingRemoteEmoji",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "retryFetchEmojiCount",
        "I",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final TAG:Ljava/lang/String;

.field private final context:Landroid/content/Context;

.field private final emojiCollector:Lcom/apple/android/music/data/emoji/remote/EmojiCollector;

.field private isFetchingRemoteEmoji:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private retryFetchEmojiCount:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/data/emoji/remote/EmojiCollector;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "emojiCollector"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->context:Landroid/content/Context;

    iput-object p2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->emojiCollector:Lcom/apple/android/music/data/emoji/remote/EmojiCollector;

    .line 2
    const-string p1, "EmojiRepositoryImpl"

    iput-object p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 3
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->isFetchingRemoteEmoji:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Lcom/apple/android/music/data/emoji/remote/EmojiCollector;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    .line 4
    new-instance p2, Lcom/apple/android/music/data/emoji/remote/EmojiCollector;

    invoke-direct {p2, p1}, Lcom/apple/android/music/data/emoji/remote/EmojiCollector;-><init>(Landroid/content/Context;)V

    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;-><init>(Landroid/content/Context;Lcom/apple/android/music/data/emoji/remote/EmojiCollector;)V

    return-void
.end method

.method public static final synthetic access$fetchEmoji(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->fetchEmoji(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getContext$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->context:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$p(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method private final fetchEmoji(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$1;->label:I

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
    iput v1, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$1;-><init>(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x3

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_4

    .line 35
    .line 36
    if-eq v2, v5, :cond_3

    .line 37
    .line 38
    if-eq v2, v4, :cond_2

    .line 39
    .line 40
    if-ne v2, v3, :cond_1

    .line 41
    .line 42
    goto :goto_1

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
    :goto_1
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    goto :goto_4

    .line 55
    :cond_3
    iget-boolean p1, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$1;->Z$0:Z

    .line 56
    .line 57
    iget-object p0, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$1;->L$0:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 60
    .line 61
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 62
    .line 63
    .line 64
    goto :goto_4

    .line 65
    :catch_0
    move-exception p2

    .line 66
    goto :goto_2

    .line 67
    :cond_4
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    new-instance p2, Ljava/util/HashMap;

    .line 71
    .line 72
    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    .line 73
    .line 74
    .line 75
    new-instance v2, Lkotlin/jvm/internal/B;

    .line 76
    .line 77
    invoke-direct {v2}, Lkotlin/jvm/internal/B;-><init>()V

    .line 78
    .line 79
    .line 80
    :try_start_1
    iget-object v6, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->emojiCollector:Lcom/apple/android/music/data/emoji/remote/EmojiCollector;

    .line 81
    .line 82
    invoke-virtual {v6, p1}, Lcom/apple/android/music/data/emoji/remote/EmojiCollector;->fetchData(Z)LQj/g;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    new-instance v7, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2;

    .line 87
    .line 88
    invoke-direct {v7, v2, p0, p2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$2;-><init>(Lkotlin/jvm/internal/B;Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;Ljava/util/HashMap;)V

    .line 89
    .line 90
    .line 91
    iput-object p0, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$1;->L$0:Ljava/lang/Object;

    .line 92
    .line 93
    iput-boolean p1, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$1;->Z$0:Z

    .line 94
    .line 95
    iput v5, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$1;->label:I

    .line 96
    .line 97
    invoke-interface {v6, v7, v0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p0
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 101
    if-ne p0, v1, :cond_7

    .line 102
    .line 103
    goto :goto_3

    .line 104
    :goto_2
    iget-object v2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 105
    .line 106
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    iget p2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->retryFetchEmojiCount:I

    .line 110
    .line 111
    const/4 v2, 0x0

    .line 112
    if-ge p2, v4, :cond_5

    .line 113
    .line 114
    add-int/2addr p2, v5

    .line 115
    iput p2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->retryFetchEmojiCount:I

    .line 116
    .line 117
    iput-object v2, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$1;->L$0:Ljava/lang/Object;

    .line 118
    .line 119
    iput v4, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$1;->label:I

    .line 120
    .line 121
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->fetchEmoji(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    if-ne p0, v1, :cond_7

    .line 126
    .line 127
    goto :goto_3

    .line 128
    :cond_5
    iget-object p2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 129
    .line 130
    if-nez p1, :cond_6

    .line 131
    .line 132
    sget-object p1, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    .line 133
    .line 134
    iget-object p2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->context:Landroid/content/Context;

    .line 135
    .line 136
    invoke-virtual {p1, p2}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->recreateDatabase(Landroid/content/Context;)V

    .line 137
    .line 138
    .line 139
    iget-object p1, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->isFetchingRemoteEmoji:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 140
    .line 141
    const/4 p2, 0x0

    .line 142
    invoke-virtual {p1, v5, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 143
    .line 144
    .line 145
    iput-object v2, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$1;->L$0:Ljava/lang/Object;

    .line 146
    .line 147
    iput v3, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$fetchEmoji$1;->label:I

    .line 148
    .line 149
    invoke-virtual {p0, v5, v0}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->importEmojis(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    if-ne p0, v1, :cond_7

    .line 154
    .line 155
    :goto_3
    return-object v1

    .line 156
    :cond_6
    const-string p0, "fetching emojis() crashed while loading from local asset."

    .line 157
    .line 158
    invoke-static {p2, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 159
    .line 160
    .line 161
    move-result p0

    .line 162
    invoke-static {p0}, LNj/K;->c(I)V

    .line 163
    .line 164
    .line 165
    :cond_7
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 166
    .line 167
    return-object p0

    .line 168
    :catch_1
    move-exception p0

    .line 169
    throw p0
.end method

.method private final sanitizeQuery(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-string p0, ""

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    sget-object p0, LGj/q;->LITERAL:LGj/q;

    .line 7
    .line 8
    const-string v0, "option"

    .line 9
    .line 10
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, LGj/q;->a()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    and-int/lit8 v0, p0, 0x2

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    or-int/lit8 p0, p0, 0x40

    .line 22
    .line 23
    :cond_1
    const-string v0, "\""

    .line 24
    .line 25
    invoke-static {v0, p0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    const-string v0, "compile(...)"

    .line 30
    .line 31
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    const-string p1, "\"\""

    .line 39
    .line 40
    invoke-virtual {p0, p1}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    const-string p1, "replaceAll(...)"

    .line 45
    .line 46
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    new-instance p1, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    const-string v0, "\"*"

    .line 52
    .line 53
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    const-string p0, "*\""

    .line 60
    .line 61
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    sget-object p1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 69
    .line 70
    invoke-virtual {p0, p1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    const-string p1, "toLowerCase(...)"

    .line 75
    .line 76
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    return-object p0
.end method


# virtual methods
.method public ensureEmojiWorkerIsRunning()V
    .locals 13

    .line 1
    new-instance v0, Landroidx/work/impl/utils/h;

    .line 2
    .line 3
    sget-object v0, LM5/s;->NOT_REQUIRED:LM5/s;

    .line 4
    .line 5
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 8
    .line 9
    .line 10
    sget-object v3, LM5/s;->CONNECTED:LM5/s;

    .line 11
    .line 12
    const-string v1, "networkType"

    .line 13
    .line 14
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance v2, Landroidx/work/impl/utils/h;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-direct {v2, v1}, Landroidx/work/impl/utils/h;-><init>(Landroid/net/NetworkRequest;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v0}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 24
    .line 25
    .line 26
    move-result-object v12

    .line 27
    new-instance v1, LM5/e;

    .line 28
    .line 29
    const/4 v5, 0x0

    .line 30
    const-wide/16 v8, -0x1

    .line 31
    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v6, 0x0

    .line 34
    const/4 v7, 0x0

    .line 35
    move-wide v10, v8

    .line 36
    invoke-direct/range {v1 .. v12}, LM5/e;-><init>(Landroidx/work/impl/utils/h;LM5/s;ZZZZJJLjava/util/Set;)V

    .line 37
    .line 38
    .line 39
    new-instance v0, LM5/B$a;

    .line 40
    .line 41
    sget-object v2, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker;->Companion:Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker$Companion;

    .line 42
    .line 43
    invoke-virtual {v2}, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker$Companion;->getREPEAT_DOWNLOAD_DAYS()J

    .line 44
    .line 45
    .line 46
    move-result-wide v3

    .line 47
    sget-object v5, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    .line 48
    .line 49
    const-class v6, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker;

    .line 50
    .line 51
    invoke-direct {v0, v6, v3, v4, v5}, LM5/B$a;-><init>(Ljava/lang/Class;JLjava/util/concurrent/TimeUnit;)V

    .line 52
    .line 53
    .line 54
    iget-object v3, v0, LM5/E$a;->b:LU5/z;

    .line 55
    .line 56
    iput-object v1, v3, LU5/z;->j:LM5/e;

    .line 57
    .line 58
    invoke-virtual {v0}, LM5/E$a;->a()LM5/E;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, LM5/B;

    .line 63
    .line 64
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->context:Landroid/content/Context;

    .line 65
    .line 66
    const-string v1, "context"

    .line 67
    .line 68
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-static {p0}, LN5/Z;->f(Landroid/content/Context;)LN5/Z;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    const-string v1, "getInstance(...)"

    .line 76
    .line 77
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v2}, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker$Companion;->getTAG()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    sget-object v2, LM5/i;->KEEP:LM5/i;

    .line 85
    .line 86
    invoke-virtual {p0, v1, v2, v0}, LN5/Z;->d(Ljava/lang/String;LM5/i;LM5/B;)LM5/v;

    .line 87
    .line 88
    .line 89
    return-void
.end method

.method public getEmojiGroups([Ljava/lang/String;[Ljava/lang/Integer;ZZLjava/lang/String;)LQj/g;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/Integer;",
            "ZZ",
            "Ljava/lang/String;",
            ")",
            "LQj/g<",
            "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "names"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "groupIds"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "combination"

    .line 12
    .line 13
    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v4, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    array-length v0, p2

    .line 22
    const/4 v1, 0x0

    .line 23
    move v2, v1

    .line 24
    :goto_0
    if-ge v2, v0, :cond_1

    .line 25
    .line 26
    aget-object v3, p2, v2

    .line 27
    .line 28
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 29
    .line 30
    .line 31
    move-result v6

    .line 32
    if-eqz v6, :cond_0

    .line 33
    .line 34
    invoke-interface {v4, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    new-instance p2, Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 43
    .line 44
    .line 45
    array-length v0, p1

    .line 46
    move v2, v1

    .line 47
    :goto_1
    if-ge v2, v0, :cond_3

    .line 48
    .line 49
    aget-object v3, p1, v2

    .line 50
    .line 51
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    if-lez v6, :cond_2

    .line 56
    .line 57
    invoke-interface {p2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_3
    new-instance v3, Ljava/util/ArrayList;

    .line 64
    .line 65
    const/16 p1, 0xa

    .line 66
    .line 67
    invoke-static {p2, p1}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    invoke-direct {v3, p1}, Ljava/util/ArrayList;-><init>(I)V

    .line 72
    .line 73
    .line 74
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 79
    .line 80
    .line 81
    move-result p2

    .line 82
    if-eqz p2, :cond_4

    .line 83
    .line 84
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    check-cast p2, Ljava/lang/String;

    .line 89
    .line 90
    invoke-direct {p0, p2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->sanitizeQuery(Ljava/lang/String;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    invoke-interface {v3, p2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_4
    new-array p1, v1, [Ljava/lang/String;

    .line 99
    .line 100
    invoke-interface {v3, p1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-static {p1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    const-string p2, "toString(...)"

    .line 109
    .line 110
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    new-array p1, v1, [Ljava/lang/Integer;

    .line 114
    .line 115
    invoke-interface {v4, p1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-static {p1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 127
    .line 128
    .line 129
    move-result p1

    .line 130
    if-eqz p1, :cond_5

    .line 131
    .line 132
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    if-eqz p1, :cond_5

    .line 137
    .line 138
    new-instance v1, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;

    .line 139
    .line 140
    const/4 v6, 0x0

    .line 141
    move-object v2, p0

    .line 142
    move v3, p3

    .line 143
    move v4, p4

    .line 144
    move-object v5, p5

    .line 145
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$1;-><init>(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;ZZLjava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 146
    .line 147
    .line 148
    new-instance p0, LQj/m0;

    .line 149
    .line 150
    invoke-direct {p0, v1}, LQj/m0;-><init>(Loi/p;)V

    .line 151
    .line 152
    .line 153
    return-object p0

    .line 154
    :cond_5
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 155
    .line 156
    .line 157
    move-result p1

    .line 158
    if-eqz p1, :cond_7

    .line 159
    .line 160
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 161
    .line 162
    .line 163
    move-result p1

    .line 164
    if-nez p1, :cond_6

    .line 165
    .line 166
    goto :goto_3

    .line 167
    :cond_6
    new-instance p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$3;

    .line 168
    .line 169
    const/4 p1, 0x0

    .line 170
    invoke-direct {p0, p1}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$3;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 171
    .line 172
    .line 173
    new-instance p1, LQj/m0;

    .line 174
    .line 175
    invoke-direct {p1, p0}, LQj/m0;-><init>(Loi/p;)V

    .line 176
    .line 177
    .line 178
    return-object p1

    .line 179
    :cond_7
    :goto_3
    new-instance v1, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;

    .line 180
    .line 181
    const/4 v8, 0x0

    .line 182
    move-object v2, p0

    .line 183
    move v6, p3

    .line 184
    move v7, p4

    .line 185
    move-object v5, p5

    .line 186
    invoke-direct/range {v1 .. v8}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiGroups$2;-><init>(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZZLkotlin/coroutines/Continuation;)V

    .line 187
    .line 188
    .line 189
    new-instance p0, LQj/m0;

    .line 190
    .line 191
    invoke-direct {p0, v1}, LQj/m0;-><init>(Loi/p;)V

    .line 192
    .line 193
    .line 194
    return-object p0
.end method

.method public getEmojiSubGroups([Ljava/lang/String;[Ljava/lang/Integer;[Ljava/lang/Integer;ZLjava/lang/String;)LQj/g;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/Integer;",
            "[",
            "Ljava/lang/Integer;",
            "Z",
            "Ljava/lang/String;",
            ")",
            "LQj/g<",
            "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "names"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "groupIds"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "subGroupIds"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "combination"

    .line 17
    .line 18
    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    new-instance v4, Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 24
    .line 25
    .line 26
    array-length v0, p2

    .line 27
    const/4 v1, 0x0

    .line 28
    move v2, v1

    .line 29
    :goto_0
    if-ge v2, v0, :cond_1

    .line 30
    .line 31
    aget-object v3, p2, v2

    .line 32
    .line 33
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    if-eqz v5, :cond_0

    .line 38
    .line 39
    invoke-interface {v4, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    new-instance v5, Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 48
    .line 49
    .line 50
    array-length p2, p3

    .line 51
    move v0, v1

    .line 52
    :goto_1
    if-ge v0, p2, :cond_3

    .line 53
    .line 54
    aget-object v2, p3, v0

    .line 55
    .line 56
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_2

    .line 61
    .line 62
    invoke-interface {v5, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_3
    new-instance p2, Ljava/util/ArrayList;

    .line 69
    .line 70
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 71
    .line 72
    .line 73
    array-length p3, p1

    .line 74
    move v0, v1

    .line 75
    :goto_2
    if-ge v0, p3, :cond_5

    .line 76
    .line 77
    aget-object v2, p1, v0

    .line 78
    .line 79
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    if-lez v3, :cond_4

    .line 84
    .line 85
    invoke-interface {p2, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    :cond_4
    add-int/lit8 v0, v0, 0x1

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_5
    new-instance v3, Ljava/util/ArrayList;

    .line 92
    .line 93
    const/16 p1, 0xa

    .line 94
    .line 95
    invoke-static {p2, p1}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    invoke-direct {v3, p1}, Ljava/util/ArrayList;-><init>(I)V

    .line 100
    .line 101
    .line 102
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 107
    .line 108
    .line 109
    move-result p2

    .line 110
    if-eqz p2, :cond_6

    .line 111
    .line 112
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    check-cast p2, Ljava/lang/String;

    .line 117
    .line 118
    invoke-direct {p0, p2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->sanitizeQuery(Ljava/lang/String;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p2

    .line 122
    invoke-interface {v3, p2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    goto :goto_3

    .line 126
    :cond_6
    new-array p1, v1, [Ljava/lang/String;

    .line 127
    .line 128
    invoke-interface {v3, p1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-static {p1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    const-string p2, "toString(...)"

    .line 137
    .line 138
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    new-array p1, v1, [Ljava/lang/Integer;

    .line 142
    .line 143
    invoke-interface {v4, p1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    invoke-static {p1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    new-array p1, v1, [Ljava/lang/Integer;

    .line 155
    .line 156
    invoke-interface {v5, p1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    invoke-static {p1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 168
    .line 169
    .line 170
    move-result p1

    .line 171
    if-eqz p1, :cond_7

    .line 172
    .line 173
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 174
    .line 175
    .line 176
    move-result p1

    .line 177
    if-eqz p1, :cond_7

    .line 178
    .line 179
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 180
    .line 181
    .line 182
    move-result p1

    .line 183
    if-eqz p1, :cond_7

    .line 184
    .line 185
    new-instance p1, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;

    .line 186
    .line 187
    const/4 p2, 0x0

    .line 188
    invoke-direct {p1, p0, p4, p2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$1;-><init>(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;ZLkotlin/coroutines/Continuation;)V

    .line 189
    .line 190
    .line 191
    new-instance p0, LQj/m0;

    .line 192
    .line 193
    invoke-direct {p0, p1}, LQj/m0;-><init>(Loi/p;)V

    .line 194
    .line 195
    .line 196
    return-object p0

    .line 197
    :cond_7
    new-instance v1, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;

    .line 198
    .line 199
    const/4 v8, 0x0

    .line 200
    move-object v2, p0

    .line 201
    move v7, p4

    .line 202
    move-object v6, p5

    .line 203
    invoke-direct/range {v1 .. v8}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojiSubGroups$2;-><init>(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)V

    .line 204
    .line 205
    .line 206
    new-instance p0, LQj/m0;

    .line 207
    .line 208
    invoke-direct {p0, v1}, LQj/m0;-><init>(Loi/p;)V

    .line 209
    .line 210
    .line 211
    return-object p0
.end method

.method public getEmojis([Ljava/lang/String;[Ljava/lang/Integer;[Ljava/lang/Integer;Ljava/lang/String;)LQj/g;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/Integer;",
            "[",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ")",
            "LQj/g<",
            "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "names"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "groupIds"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "subGroupIds"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "combination"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    new-instance v4, Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 24
    .line 25
    .line 26
    array-length v0, p2

    .line 27
    const/4 v1, 0x0

    .line 28
    move v2, v1

    .line 29
    :goto_0
    if-ge v2, v0, :cond_1

    .line 30
    .line 31
    aget-object v3, p2, v2

    .line 32
    .line 33
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    if-eqz v5, :cond_0

    .line 38
    .line 39
    invoke-interface {v4, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    new-instance v5, Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 48
    .line 49
    .line 50
    array-length p2, p3

    .line 51
    move v0, v1

    .line 52
    :goto_1
    if-ge v0, p2, :cond_3

    .line 53
    .line 54
    aget-object v2, p3, v0

    .line 55
    .line 56
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_2

    .line 61
    .line 62
    invoke-interface {v5, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_3
    new-instance p2, Ljava/util/ArrayList;

    .line 69
    .line 70
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 71
    .line 72
    .line 73
    array-length p3, p1

    .line 74
    :goto_2
    if-ge v1, p3, :cond_5

    .line 75
    .line 76
    aget-object v0, p1, v1

    .line 77
    .line 78
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    if-lez v2, :cond_4

    .line 83
    .line 84
    invoke-interface {p2, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    :cond_4
    add-int/lit8 v1, v1, 0x1

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_5
    new-instance v3, Ljava/util/ArrayList;

    .line 91
    .line 92
    const/16 p1, 0xa

    .line 93
    .line 94
    invoke-static {p2, p1}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    invoke-direct {v3, p1}, Ljava/util/ArrayList;-><init>(I)V

    .line 99
    .line 100
    .line 101
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 106
    .line 107
    .line 108
    move-result p2

    .line 109
    if-eqz p2, :cond_6

    .line 110
    .line 111
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    check-cast p2, Ljava/lang/String;

    .line 116
    .line 117
    invoke-direct {p0, p2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->sanitizeQuery(Ljava/lang/String;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    invoke-interface {v3, p2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    goto :goto_3

    .line 125
    :cond_6
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 126
    .line 127
    .line 128
    move-result p1

    .line 129
    if-eqz p1, :cond_7

    .line 130
    .line 131
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 132
    .line 133
    .line 134
    move-result p1

    .line 135
    if-eqz p1, :cond_7

    .line 136
    .line 137
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 138
    .line 139
    .line 140
    move-result p1

    .line 141
    if-eqz p1, :cond_7

    .line 142
    .line 143
    new-instance p1, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;

    .line 144
    .line 145
    const/4 p2, 0x0

    .line 146
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$1;-><init>(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 147
    .line 148
    .line 149
    new-instance p0, LQj/m0;

    .line 150
    .line 151
    invoke-direct {p0, p1}, LQj/m0;-><init>(Loi/p;)V

    .line 152
    .line 153
    .line 154
    return-object p0

    .line 155
    :cond_7
    new-instance v1, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;

    .line 156
    .line 157
    const/4 v7, 0x0

    .line 158
    move-object v2, p0

    .line 159
    move-object v6, p4

    .line 160
    invoke-direct/range {v1 .. v7}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getEmojis$2;-><init>(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 161
    .line 162
    .line 163
    new-instance p0, LQj/m0;

    .line 164
    .line 165
    invoke-direct {p0, v1}, LQj/m0;-><init>(Loi/p;)V

    .line 166
    .line 167
    .line 168
    return-object p0
.end method

.method public getRecentlyUsed()LQj/g;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$getRecentlyUsed$1;-><init>(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    new-instance p0, LQj/m0;

    .line 8
    .line 9
    invoke-direct {p0, v0}, LQj/m0;-><init>(Loi/p;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public importEmojis(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$importEmojis$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$importEmojis$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$importEmojis$1;->label:I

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
    iput v1, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$importEmojis$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$importEmojis$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$importEmojis$1;-><init>(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$importEmojis$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$importEmojis$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v5, :cond_2

    .line 37
    .line 38
    if-ne v2, v3, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$importEmojis$1;->L$0:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 43
    .line 44
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    .line 47
    goto :goto_4

    .line 48
    :catchall_0
    move-exception p1

    .line 49
    goto :goto_5

    .line 50
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 53
    .line 54
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p0

    .line 58
    :cond_2
    iget-boolean p1, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$importEmojis$1;->Z$0:Z

    .line 59
    .line 60
    iget-object p0, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$importEmojis$1;->L$0:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 63
    .line 64
    :try_start_1
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 65
    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    iget-object p2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->isFetchingRemoteEmoji:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 72
    .line 73
    invoke-virtual {p2, v5}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 74
    .line 75
    .line 76
    move-result p2

    .line 77
    if-eqz p2, :cond_4

    .line 78
    .line 79
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 80
    .line 81
    return-object p0

    .line 82
    :cond_4
    iput v4, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->retryFetchEmojiCount:I

    .line 83
    .line 84
    :try_start_2
    sget-object p2, Lja/c;->a:Lja/c;

    .line 85
    .line 86
    iput-object p0, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$importEmojis$1;->L$0:Ljava/lang/Object;

    .line 87
    .line 88
    iput-boolean p1, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$importEmojis$1;->Z$0:Z

    .line 89
    .line 90
    iput v5, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$importEmojis$1;->label:I

    .line 91
    .line 92
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 93
    .line 94
    .line 95
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 100
    .line 101
    sget-object v6, Lja/c;->R:LO2/e$a;

    .line 102
    .line 103
    invoke-virtual {p2, v6, v2, v0}, Lja/E0;->g(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object p2

    .line 107
    if-ne p2, v1, :cond_5

    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_5
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 111
    .line 112
    :goto_1
    if-ne p2, v1, :cond_6

    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_6
    :goto_2
    iput-object p0, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$importEmojis$1;->L$0:Ljava/lang/Object;

    .line 116
    .line 117
    iput v3, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$importEmojis$1;->label:I

    .line 118
    .line 119
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->fetchEmoji(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 123
    if-ne p1, v1, :cond_7

    .line 124
    .line 125
    :goto_3
    return-object v1

    .line 126
    :cond_7
    :goto_4
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->isFetchingRemoteEmoji:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 127
    .line 128
    invoke-virtual {p0, v5, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 129
    .line 130
    .line 131
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 132
    .line 133
    return-object p0

    .line 134
    :goto_5
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->isFetchingRemoteEmoji:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 135
    .line 136
    invoke-virtual {p0, v5, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 137
    .line 138
    .line 139
    throw p1
.end method

.method public insertRecentlyUsed(Ljava/lang/String;)V
    .locals 4

    .line 1
    const-string v0, "codePoint"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 15
    .line 16
    sget-object v1, LXj/b;->b:LXj/b;

    .line 17
    .line 18
    new-instance v2, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-direct {v2, p0, p1, v3}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$insertRecentlyUsed$1;-><init>(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 22
    .line 23
    .line 24
    const/4 p0, 0x2

    .line 25
    invoke-static {v0, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public isEmojiAvailableLocally(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$isEmojiAvailableLocally$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$isEmojiAvailableLocally$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$isEmojiAvailableLocally$1;->label:I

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
    iput v1, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$isEmojiAvailableLocally$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$isEmojiAvailableLocally$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$isEmojiAvailableLocally$1;-><init>(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$isEmojiAvailableLocally$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$isEmojiAvailableLocally$1;->label:I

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
    iget-object p0, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$isEmojiAvailableLocally$1;->L$0:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 39
    .line 40
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    sget-object p1, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    .line 56
    .line 57
    iget-object v2, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->context:Landroid/content/Context;

    .line 58
    .line 59
    invoke-virtual {p1, v2}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;->get(Landroid/content/Context;)Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p1}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->emojiDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    iput-object p0, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$isEmojiAvailableLocally$1;->L$0:Ljava/lang/Object;

    .line 68
    .line 69
    iput v3, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$isEmojiAvailableLocally$1;->label:I

    .line 70
    .line 71
    invoke-interface {p1, v0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;->size(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    if-ne p1, v1, :cond_3

    .line 76
    .line 77
    return-object v1

    .line 78
    :cond_3
    :goto_1
    check-cast p1, Ljava/lang/Number;

    .line 79
    .line 80
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 81
    .line 82
    .line 83
    move-result-wide v0

    .line 84
    const-wide/16 v4, 0x0

    .line 85
    .line 86
    cmp-long p1, v0, v4

    .line 87
    .line 88
    if-lez p1, :cond_4

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_4
    const/4 v3, 0x0

    .line 92
    :goto_2
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 93
    .line 94
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    return-object p0
.end method

.method public isLastEmojiFetchComplete(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$isLastEmojiFetchComplete$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$isLastEmojiFetchComplete$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$isLastEmojiFetchComplete$1;->label:I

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
    iput v1, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$isLastEmojiFetchComplete$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$isLastEmojiFetchComplete$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$isLastEmojiFetchComplete$1;-><init>(Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$isLastEmojiFetchComplete$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$isLastEmojiFetchComplete$1;->label:I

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
    iget-object p0, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$isLastEmojiFetchComplete$1;->L$0:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 40
    .line 41
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    :try_start_1
    sget-object p1, Lja/c;->a:Lja/c;

    .line 57
    .line 58
    iput-object p0, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$isLastEmojiFetchComplete$1;->L$0:Ljava/lang/Object;

    .line 59
    .line 60
    iput v4, v0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl$isLastEmojiFetchComplete$1;->label:I

    .line 61
    .line 62
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    sget-object v2, Lja/c;->R:LO2/e$a;

    .line 70
    .line 71
    invoke-virtual {p1, v2, v0}, Lja/E0;->f(LO2/e$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    if-ne p1, v1, :cond_3

    .line 76
    .line 77
    return-object v1

    .line 78
    :cond_3
    :goto_1
    check-cast p1, Ljava/lang/Boolean;

    .line 79
    .line 80
    if-eqz p1, :cond_4

    .line 81
    .line 82
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 83
    .line 84
    .line 85
    move-result v3
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 86
    goto :goto_2

    .line 87
    :catch_0
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 88
    .line 89
    :cond_4
    :goto_2
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    return-object p0

    .line 94
    :catch_1
    move-exception p0

    .line 95
    throw p0
.end method
