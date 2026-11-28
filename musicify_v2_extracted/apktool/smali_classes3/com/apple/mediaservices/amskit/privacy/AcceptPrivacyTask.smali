.class public final Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$MergeResult;,
        Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier;,
        Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;,
        Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$SyncOptions;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c6\u0002\u0018\u00002\u00020\u0001:\u0004\u001a\u001b\u001c\u001dB\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J<\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0087@\u00a2\u0006\u0002\u0010\u0011J\u001e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u0010J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\u0018\u001a\u00020\u0019\u00a8\u0006\u001e"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask;",
        "",
        "<init>",
        "()V",
        "accept",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "identifier",
        "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier;",
        "account",
        "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "syncOption",
        "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$SyncOptions;",
        "privacyProvider",
        "Lcom/apple/mediaservices/amskit/privacy/PrivacyProvider;",
        "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$SyncOptions;Lcom/apple/mediaservices/amskit/privacy/PrivacyProvider;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "getNeedsAcceptance",
        "",
        "getStatus",
        "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;",
        "merge",
        "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$MergeResult;",
        "acknowledgementData",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "PrivacyIdentifier",
        "SyncOptions",
        "Status",
        "MergeResult",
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
.field public static final INSTANCE:Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask;->INSTANCE:Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask;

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


# virtual methods
.method public final accept(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$SyncOptions;Lcom/apple/mediaservices/amskit/privacy/PrivacyProvider;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier;",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$SyncOptions;",
            "Lcom/apple/mediaservices/amskit/privacy/PrivacyProvider;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->getSessionOrThrow()Lcom/apple/mediaservices/amskit/bindings/Session;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of p1, p4, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$SyncOptions$NoSync;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$NoSync;

    .line 10
    .line 11
    check-cast p4, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$SyncOptions$NoSync;

    .line 12
    .line 13
    invoke-virtual {p4}, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$SyncOptions$NoSync;->getClientIdentifier$AMSKit_fullRelease()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p4

    .line 17
    invoke-direct {p1, p4}, Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$NoSync;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    new-instance p4, Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption;

    .line 21
    .line 22
    invoke-direct {p4, p1}, Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption;-><init>(Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$NoSync;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    instance-of p1, p4, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$SyncOptions$Sync;

    .line 27
    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$Sync;

    .line 31
    .line 32
    check-cast p4, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$SyncOptions$Sync;

    .line 33
    .line 34
    invoke-virtual {p4}, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$SyncOptions$Sync;->getBagService$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 35
    .line 36
    .line 37
    move-result-object p4

    .line 38
    const-string v0, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagServiceImpl"

    .line 39
    .line 40
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    check-cast p4, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;

    .line 44
    .line 45
    invoke-virtual {p4}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;->getBag()Lcom/apple/mediaservices/amskit/bindings/BagService;

    .line 46
    .line 47
    .line 48
    move-result-object p4

    .line 49
    invoke-direct {p1, p4}, Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$Sync;-><init>(Lcom/apple/mediaservices/amskit/bindings/BagService;)V

    .line 50
    .line 51
    .line 52
    new-instance p4, Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption;

    .line 53
    .line 54
    invoke-direct {p4, p1}, Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption;-><init>(Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$Sync;)V

    .line 55
    .line 56
    .line 57
    :goto_0
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier;->getIdentifier$AMSKit_fullRelease()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p3}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    invoke-virtual {p5}, Lcom/apple/mediaservices/amskit/privacy/PrivacyProvider;->toBinding$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/privacy/AndroidPrivacyProviderBindings;

    .line 66
    .line 67
    .line 68
    move-result-object p3

    .line 69
    invoke-static {p0, p1, p2, p4, p3}, Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings;->accept(Lcom/apple/mediaservices/amskit/bindings/Session;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption;Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyProviderBindings;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    const/4 p1, 0x0

    .line 74
    invoke-virtual {p0, p1, p6}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    return-object p0

    .line 79
    :cond_1
    new-instance p0, Lai/n;

    .line 80
    .line 81
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 82
    .line 83
    .line 84
    throw p0
.end method

.method public final getNeedsAcceptance(Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/privacy/PrivacyProvider;)Z
    .locals 0

    .line 1
    const-string p0, "identifier"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "account"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "privacyProvider"

    .line 12
    .line 13
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier;->getIdentifier$AMSKit_fullRelease()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p3}, Lcom/apple/mediaservices/amskit/privacy/PrivacyProvider;->toBinding$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/privacy/AndroidPrivacyProviderBindings;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings;->getNeedsAcceptance(Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyProviderBindings;)Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    return p0
.end method

.method public final getStatus(Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/privacy/PrivacyProvider;)Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;
    .locals 0

    .line 1
    const-string p0, "identifier"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "account"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "privacyProvider"

    .line 12
    .line 13
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier;->getIdentifier$AMSKit_fullRelease()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p3}, Lcom/apple/mediaservices/amskit/privacy/PrivacyProvider;->toBinding$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/privacy/AndroidPrivacyProviderBindings;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings;->getStatus(Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyProviderBindings;)I

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Status;->none:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Status;

    .line 33
    .line 34
    iget p1, p1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Status;->value:I

    .line 35
    .line 36
    if-ne p0, p1, :cond_0

    .line 37
    .line 38
    sget-object p0, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;->None:Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;

    .line 39
    .line 40
    return-object p0

    .line 41
    :cond_0
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Status;->acceptedCurrent:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Status;

    .line 42
    .line 43
    iget p1, p1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Status;->value:I

    .line 44
    .line 45
    if-ne p0, p1, :cond_1

    .line 46
    .line 47
    sget-object p0, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;->AcceptedCurrent:Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;

    .line 48
    .line 49
    return-object p0

    .line 50
    :cond_1
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Status;->acceptedPrevious:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Status;

    .line 51
    .line 52
    iget p1, p1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Status;->value:I

    .line 53
    .line 54
    if-ne p0, p1, :cond_2

    .line 55
    .line 56
    sget-object p0, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;->AcceptedPrevious:Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;

    .line 57
    .line 58
    return-object p0

    .line 59
    :cond_2
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Status;->rejected:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Status;

    .line 60
    .line 61
    iget p1, p1, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Status;->value:I

    .line 62
    .line 63
    if-ne p0, p1, :cond_3

    .line 64
    .line 65
    sget-object p0, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;->Rejected:Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;

    .line 66
    .line 67
    return-object p0

    .line 68
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 69
    .line 70
    new-instance p2, Ljava/lang/StringBuilder;

    .line 71
    .line 72
    const-string p3, "unknown status returned from AcceptPrivacyTask: "

    .line 73
    .line 74
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    throw p1
.end method

.method public final merge(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$MergeResult;
    .locals 0

    .line 1
    const-string p0, "account"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "acknowledgementData"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings;->merge(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)I

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    new-instance p1, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$MergeResult;

    .line 24
    .line 25
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$MergeResult;-><init>(I)V

    .line 26
    .line 27
    .line 28
    return-object p1
.end method
