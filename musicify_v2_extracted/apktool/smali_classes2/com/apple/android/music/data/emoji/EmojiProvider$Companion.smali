.class public final Lcom/apple/android/music/data/emoji/EmojiProvider$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/data/emoji/EmojiProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000[\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001(\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ)\u0010\r\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u000fH\u0007\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u001c\u0010\u0015\u001a\n \u0014*\u0004\u0018\u00010\u00130\u00138\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00108\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00108\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00108\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00108\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00108\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u00138\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u0016R\u0014\u0010\u001e\u001a\u00020\u00138\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u0016R\u0016\u0010\u001f\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010\u0018R\u0016\u0010 \u001a\u00020\u00048\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008 \u0010!R\u001c\u0010#\u001a\u0008\u0012\u0004\u0012\u00020\u00100\"8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008#\u0010$R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008&\u0010\'R\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008)\u0010*R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008,\u0010-\u00a8\u0006."
    }
    d2 = {
        "Lcom/apple/android/music/data/emoji/EmojiProvider$Companion;",
        "",
        "<init>",
        "()V",
        "Landroidx/lifecycle/C;",
        "lifecycleOwner",
        "Lcom/apple/android/music/data/emoji/repository/EmojiRepository;",
        "emojiRepository",
        "",
        "initialize",
        "(Landroidx/lifecycle/C;Lcom/apple/android/music/data/emoji/repository/EmojiRepository;)V",
        "Landroid/content/Context;",
        "context",
        "init",
        "(Landroid/content/Context;Landroidx/lifecycle/C;Lcom/apple/android/music/data/emoji/repository/EmojiRepository;)V",
        "Landroidx/lifecycle/H;",
        "",
        "getProviderStatus",
        "()Landroidx/lifecycle/H;",
        "",
        "kotlin.jvm.PlatformType",
        "TAG",
        "Ljava/lang/String;",
        "PROVIDER_NOT_READY",
        "I",
        "PROVIDER_IN_PROGRESS",
        "PROVIDER_READY",
        "PROVIDER_ON_FAILURE_RETRY",
        "PROVIDER_FAILED",
        "QUERY_AND",
        "QUERY_OR",
        "retryInitializationCount",
        "providerLifecycleOwner",
        "Landroidx/lifecycle/C;",
        "Landroidx/lifecycle/MutableLiveData;",
        "providerStatus",
        "Landroidx/lifecycle/MutableLiveData;",
        "LNj/G;",
        "scope",
        "LNj/G;",
        "com/apple/android/music/data/emoji/EmojiProvider$Companion$emojiLifeCycleObserver$1",
        "emojiLifeCycleObserver",
        "Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$emojiLifeCycleObserver$1;",
        "LNj/D;",
        "handler",
        "LNj/D;",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion;-><init>()V

    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/data/emoji/repository/EmojiRepository;Ljava/lang/Integer;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion;->init$lambda$0(Lcom/apple/android/music/data/emoji/repository/EmojiRepository;Ljava/lang/Integer;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic init$default(Lcom/apple/android/music/data/emoji/EmojiProvider$Companion;Landroid/content/Context;Landroidx/lifecycle/C;Lcom/apple/android/music/data/emoji/repository/EmojiRepository;ILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    new-instance p3, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 6
    .line 7
    const/4 p4, 0x2

    .line 8
    const/4 p5, 0x0

    .line 9
    invoke-direct {p3, p1, p5, p4, p5}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;-><init>(Landroid/content/Context;Lcom/apple/android/music/data/emoji/remote/EmojiCollector;ILkotlin/jvm/internal/g;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion;->init(Landroid/content/Context;Landroidx/lifecycle/C;Lcom/apple/android/music/data/emoji/repository/EmojiRepository;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private static final init$lambda$0(Lcom/apple/android/music/data/emoji/repository/EmojiRepository;Ljava/lang/Integer;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/apple/android/music/data/emoji/EmojiProvider;->access$getRetryInitializationCount$cp()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x3

    .line 6
    if-lt v0, v1, :cond_1

    .line 7
    .line 8
    const/4 v0, 0x4

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eq v2, v0, :cond_1

    .line 17
    .line 18
    :goto_0
    invoke-static {}, Lcom/apple/android/music/data/emoji/EmojiProvider;->access$getTAG$cp()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lcom/apple/android/music/data/emoji/EmojiProvider;->access$getProviderStatus$cp()Landroidx/lifecycle/MutableLiveData;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    if-nez p1, :cond_2

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_2
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_5

    .line 41
    .line 42
    :goto_1
    if-nez p1, :cond_3

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_3
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-ne p1, v1, :cond_4

    .line 50
    .line 51
    goto :goto_3

    .line 52
    :cond_4
    :goto_2
    return-void

    .line 53
    :cond_5
    :goto_3
    invoke-static {}, Lcom/apple/android/music/data/emoji/EmojiProvider;->access$getRetryInitializationCount$cp()I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    add-int/lit8 p1, p1, 0x1

    .line 58
    .line 59
    invoke-static {p1}, Lcom/apple/android/music/data/emoji/EmojiProvider;->access$setRetryInitializationCount$cp(I)V

    .line 60
    .line 61
    .line 62
    sget-object p1, Lcom/apple/android/music/data/emoji/EmojiProvider;->Companion:Lcom/apple/android/music/data/emoji/EmojiProvider$Companion;

    .line 63
    .line 64
    invoke-static {}, Lcom/apple/android/music/data/emoji/EmojiProvider;->access$getProviderLifecycleOwner$cp()Landroidx/lifecycle/C;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    if-eqz v0, :cond_6

    .line 69
    .line 70
    invoke-direct {p1, v0, p0}, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion;->initialize(Landroidx/lifecycle/C;Lcom/apple/android/music/data/emoji/repository/EmojiRepository;)V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :cond_6
    const-string p0, "providerLifecycleOwner"

    .line 75
    .line 76
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    const/4 p0, 0x0

    .line 80
    throw p0
.end method

.method private final initialize(Landroidx/lifecycle/C;Lcom/apple/android/music/data/emoji/repository/EmojiRepository;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/data/emoji/EmojiProvider;->access$getProviderStatus$cp()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p1}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-static {}, Lcom/apple/android/music/data/emoji/EmojiProvider;->access$getEmojiLifeCycleObserver$cp()Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$emojiLifeCycleObserver$1;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p0, v0}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    .line 22
    .line 23
    .line 24
    invoke-static {p1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-static {p0}, Lcom/apple/android/music/data/emoji/EmojiProvider;->access$setScope$cp(LNj/G;)V

    .line 29
    .line 30
    .line 31
    invoke-static {}, Lcom/apple/android/music/data/emoji/EmojiProvider;->access$getScope$cp()LNj/G;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    if-eqz p0, :cond_0

    .line 36
    .line 37
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 38
    .line 39
    sget-object p1, LXj/b;->b:LXj/b;

    .line 40
    .line 41
    invoke-static {}, Lcom/apple/android/music/data/emoji/EmojiProvider;->access$getHandler$cp()LNj/D;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p1, v0}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    new-instance v0, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$initialize$1;

    .line 50
    .line 51
    const/4 v1, 0x0

    .line 52
    invoke-direct {v0, p2, v1}, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$initialize$1;-><init>(Lcom/apple/android/music/data/emoji/repository/EmojiRepository;Lkotlin/coroutines/Continuation;)V

    .line 53
    .line 54
    .line 55
    const/4 p2, 0x2

    .line 56
    invoke-static {p0, p1, v1, v0, p2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 57
    .line 58
    .line 59
    :cond_0
    return-void
.end method


# virtual methods
.method public final getProviderStatus()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/music/data/emoji/EmojiProvider;->access$getProviderStatus$cp()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final init(Landroid/content/Context;Landroidx/lifecycle/C;)V
    .locals 7

    .line 1
    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lifecycleOwner"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x4

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion;->init$default(Lcom/apple/android/music/data/emoji/EmojiProvider$Companion;Landroid/content/Context;Landroidx/lifecycle/C;Lcom/apple/android/music/data/emoji/repository/EmojiRepository;ILjava/lang/Object;)V

    return-void
.end method

.method public final init(Landroid/content/Context;Landroidx/lifecycle/C;Lcom/apple/android/music/data/emoji/repository/EmojiRepository;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "lifecycleOwner"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "emojiRepository"

    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-static {p2}, Lcom/apple/android/music/data/emoji/EmojiProvider;->access$setProviderLifecycleOwner$cp(Landroidx/lifecycle/C;)V

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion;->getProviderStatus()Landroidx/lifecycle/H;

    move-result-object p0

    invoke-static {}, Lcom/apple/android/music/data/emoji/EmojiProvider;->access$getProviderLifecycleOwner$cp()Landroidx/lifecycle/C;

    move-result-object p1

    if-eqz p1, :cond_0

    new-instance p2, Lcom/apple/android/music/commerce/activities/l;

    const/4 v0, 0x1

    invoke-direct {p2, p3, v0}, Lcom/apple/android/music/commerce/activities/l;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p0, p1, p2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    return-void

    :cond_0
    const-string p0, "providerLifecycleOwner"

    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    const/4 p0, 0x0

    throw p0
.end method
