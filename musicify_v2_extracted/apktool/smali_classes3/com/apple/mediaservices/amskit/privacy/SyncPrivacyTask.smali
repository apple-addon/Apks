.class public final Lcom/apple/mediaservices/amskit/privacy/SyncPrivacyTask;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J,\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0087@\u00a2\u0006\u0002\u0010\u000cJ4\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0087@\u00a2\u0006\u0002\u0010\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/privacy/SyncPrivacyTask;",
        "",
        "<init>",
        "()V",
        "sync",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "account",
        "bagService",
        "Lcom/apple/mediaservices/amskit/bag/BagService;",
        "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/bag/BagService;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "bag",
        "Lcom/apple/mediaservices/amskit/bag/Bag;",
        "bundleInfo",
        "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
        "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "AMSKit_fullRelease"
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
.field public static final INSTANCE:Lcom/apple/mediaservices/amskit/privacy/SyncPrivacyTask;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/privacy/SyncPrivacyTask;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/privacy/SyncPrivacyTask;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amskit/privacy/SyncPrivacyTask;->INSTANCE:Lcom/apple/mediaservices/amskit/privacy/SyncPrivacyTask;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Lcom/apple/mediaservices/amskit/accounts/MediaAccount;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/privacy/SyncPrivacyTask;->sync$lambda$0(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Lcom/apple/mediaservices/amskit/accounts/MediaAccount;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/privacy/SyncPrivacyTask;->sync$lambda$1(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final sync$lambda$0(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Lcom/apple/mediaservices/amskit/accounts/MediaAccount;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 2
    .line 3
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method private static final sync$lambda$1(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Lcom/apple/mediaservices/amskit/accounts/MediaAccount;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 2
    .line 3
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final sync(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            "Lcom/apple/mediaservices/amskit/bag/Bag;",
            "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p5, Lcom/apple/mediaservices/amskit/privacy/SyncPrivacyTask$sync$3;

    if-eqz v0, :cond_0

    move-object v0, p5

    check-cast v0, Lcom/apple/mediaservices/amskit/privacy/SyncPrivacyTask$sync$3;

    iget v1, v0, Lcom/apple/mediaservices/amskit/privacy/SyncPrivacyTask$sync$3;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/apple/mediaservices/amskit/privacy/SyncPrivacyTask$sync$3;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/privacy/SyncPrivacyTask$sync$3;

    invoke-direct {v0, p0, p5}, Lcom/apple/mediaservices/amskit/privacy/SyncPrivacyTask$sync$3;-><init>(Lcom/apple/mediaservices/amskit/privacy/SyncPrivacyTask;Lkotlin/coroutines/Continuation;)V

    :goto_0
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/privacy/SyncPrivacyTask$sync$3;->result:Ljava/lang/Object;

    .line 1
    sget-object p5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    iget v1, v0, Lcom/apple/mediaservices/amskit/privacy/SyncPrivacyTask$sync$3;->label:I

    const/4 v2, 0x1

    if-eqz v1, :cond_2

    if-ne v1, v2, :cond_1

    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 3
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->getSessionOrThrow()Lcom/apple/mediaservices/amskit/bindings/Session;

    move-result-object p0

    .line 4
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    move-result-object p1

    .line 5
    const-string p2, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagImpl"

    invoke-static {p3, p2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p3, Lcom/apple/mediaservices/amskit/bag/BagImpl;

    invoke-virtual {p3}, Lcom/apple/mediaservices/amskit/bag/BagImpl;->getBag()Lcom/apple/mediaservices/amskit/bindings/IBag;

    move-result-object p2

    .line 6
    sget-object p3, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;->Companion:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$Companion;

    invoke-virtual {p3, p4}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$Companion;->invoke(Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;

    move-result-object p3

    .line 7
    invoke-static {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/privacy/SyncPrivacyTaskBindings;->sync(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorTask;

    move-result-object p0

    .line 8
    iput v2, v0, Lcom/apple/mediaservices/amskit/privacy/SyncPrivacyTask$sync$3;->label:I

    const/4 p1, 0x0

    invoke-virtual {p0, p1, v0}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    if-ne p0, p5, :cond_3

    return-object p5

    .line 9
    :cond_3
    :goto_1
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    new-instance p1, Lcom/apple/android/music/data/emoji/db/dao/d;

    const/4 p2, 0x1

    invoke-direct {p1, p2}, Lcom/apple/android/music/data/emoji/db/dao/d;-><init>(I)V

    .line 10
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    move-result-object p0

    return-object p0
.end method

.method public final sync(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/bag/BagService;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            "Lcom/apple/mediaservices/amskit/bag/BagService;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p4, Lcom/apple/mediaservices/amskit/privacy/SyncPrivacyTask$sync$1;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, Lcom/apple/mediaservices/amskit/privacy/SyncPrivacyTask$sync$1;

    iget v1, v0, Lcom/apple/mediaservices/amskit/privacy/SyncPrivacyTask$sync$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/apple/mediaservices/amskit/privacy/SyncPrivacyTask$sync$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/privacy/SyncPrivacyTask$sync$1;

    invoke-direct {v0, p0, p4}, Lcom/apple/mediaservices/amskit/privacy/SyncPrivacyTask$sync$1;-><init>(Lcom/apple/mediaservices/amskit/privacy/SyncPrivacyTask;Lkotlin/coroutines/Continuation;)V

    :goto_0
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/privacy/SyncPrivacyTask$sync$1;->result:Ljava/lang/Object;

    .line 11
    sget-object p4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 12
    iget v1, v0, Lcom/apple/mediaservices/amskit/privacy/SyncPrivacyTask$sync$1;->label:I

    const/4 v2, 0x1

    if-eqz v1, :cond_2

    if-ne v1, v2, :cond_1

    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 13
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->getSessionOrThrow()Lcom/apple/mediaservices/amskit/bindings/Session;

    move-result-object p0

    .line 14
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    move-result-object p1

    .line 15
    const-string p2, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagServiceImpl"

    invoke-static {p3, p2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p3, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;

    invoke-virtual {p3}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;->getBag()Lcom/apple/mediaservices/amskit/bindings/BagService;

    move-result-object p2

    .line 16
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/privacy/SyncPrivacyTaskBindings;->sync(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/BagService;)Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorTask;

    move-result-object p0

    .line 17
    iput v2, v0, Lcom/apple/mediaservices/amskit/privacy/SyncPrivacyTask$sync$1;->label:I

    const/4 p1, 0x0

    invoke-virtual {p0, p1, v0}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    if-ne p0, p4, :cond_3

    return-object p4

    .line 18
    :cond_3
    :goto_1
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    new-instance p1, LK/D;

    const/4 p2, 0x5

    invoke-direct {p1, p2}, LK/D;-><init>(I)V

    .line 19
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    move-result-object p0

    return-object p0
.end method
