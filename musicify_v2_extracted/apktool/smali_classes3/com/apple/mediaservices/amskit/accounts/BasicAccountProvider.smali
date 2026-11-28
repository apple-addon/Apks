.class public Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$Companion;,
        Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$UpdateType;,
        Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0016\u0018\u0000 -2\u00020\u0001:\u0002.-B\u001d\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0016\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\tH\u0082@\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0010\u0010\r\u001a\u00020\nH\u0082@\u00a2\u0006\u0004\u0008\r\u0010\u000cJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\nH\u0082@\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\nH\u0082@\u00a2\u0006\u0004\u0008\u0012\u0010\u0011J&\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J \u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00162\u0006\u0010\u001b\u001a\u00020\u001aH\u0097@\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u001e\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00020\u001e0\u00162\u0006\u0010\u0013\u001a\u00020\nH\u0097@\u00a2\u0006\u0004\u0008\u001f\u0010\u0011J \u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00162\u0006\u0010\u001b\u001a\u00020\u001aH\u0097@\u00a2\u0006\u0004\u0008 \u0010\u001dJ \u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00162\u0006\u0010\"\u001a\u00020!H\u0097@\u00a2\u0006\u0004\u0008#\u0010$J\u001c\u0010%\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\n0\t0\u0016H\u0097@\u00a2\u0006\u0004\u0008%\u0010\u000cJ\u001e\u0010&\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u00162\u0006\u0010\u0013\u001a\u00020\nH\u0097@\u00a2\u0006\u0004\u0008&\u0010\u0011J&\u0010\'\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u00162\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0097@\u00a2\u0006\u0004\u0008\'\u0010\u0019R\u001a\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010(R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008+\u0010,\u00a8\u0006/"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;",
        "Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;",
        "Lcom/apple/mediaservices/amskit/Subject;",
        "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;",
        "accountChangedSubject",
        "Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;",
        "storage",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/Subject;Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;)V",
        "",
        "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "getStoredAccounts",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "getOrInsertLocalAccount",
        "modifiedAccount",
        "",
        "updateLocalAccountStorefront",
        "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "updateOtherAccountsActiveState",
        "mediaAccount",
        "Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;",
        "option",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$UpdateType;",
        "updateAccountInternal",
        "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "clientIdentifier",
        "getActiveMediaAccount",
        "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;",
        "getCookieProvider",
        "getLocalMediaAccount",
        "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;",
        "identity",
        "getMediaAccount",
        "(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "getMediaAccounts",
        "removeAccount",
        "saveAccount",
        "Lcom/apple/mediaservices/amskit/Subject;",
        "Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;",
        "LZj/a;",
        "mutex",
        "LZj/a;",
        "Companion",
        "UpdateType",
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
.field public static final Companion:Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$Companion;


# instance fields
.field private final accountChangedSubject:Lcom/apple/mediaservices/amskit/Subject;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/mediaservices/amskit/Subject<",
            "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;",
            ">;"
        }
    .end annotation
.end field

.field private final mutex:LZj/a;

.field private final storage:Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->Companion:Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/Subject;Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/Subject<",
            "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;",
            ">;",
            "Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "accountChangedSubject"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "storage"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->accountChangedSubject:Lcom/apple/mediaservices/amskit/Subject;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->storage:Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;

    .line 17
    .line 18
    invoke-static {}, LZj/d;->a()LZj/c;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->mutex:LZj/a;

    .line 23
    .line 24
    return-void
.end method

.method public static final synthetic access$getOrInsertLocalAccount(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->getOrInsertLocalAccount(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getStoredAccounts(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->getStoredAccounts(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$updateAccountInternal(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->updateAccountInternal(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$updateLocalAccountStorefront(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->updateLocalAccountStorefront(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$updateOtherAccountsActiveState(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->updateOtherAccountsActiveState(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static getActiveMediaAccount$suspendImpl(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getActiveMediaAccount$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getActiveMediaAccount$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getActiveMediaAccount$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getActiveMediaAccount$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getActiveMediaAccount$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getActiveMediaAccount$1;-><init>(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getActiveMediaAccount$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getActiveMediaAccount$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    const/4 v5, 0x0

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v4, :cond_2

    .line 37
    .line 38
    if-ne v2, v3, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getActiveMediaAccount$1;->L$1:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, LZj/a;

    .line 43
    .line 44
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getActiveMediaAccount$1;->L$0:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p1, Ljava/lang/String;

    .line 47
    .line 48
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    .line 50
    .line 51
    goto :goto_3

    .line 52
    :catchall_0
    move-exception p1

    .line 53
    goto/16 :goto_5

    .line 54
    .line 55
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 56
    .line 57
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 58
    .line 59
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw p0

    .line 63
    :cond_2
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getActiveMediaAccount$1;->L$2:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast p0, LZj/a;

    .line 66
    .line 67
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getActiveMediaAccount$1;->L$1:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast p1, Ljava/lang/String;

    .line 70
    .line 71
    iget-object v2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getActiveMediaAccount$1;->L$0:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;

    .line 74
    .line 75
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    move-object p2, p0

    .line 79
    move-object p0, v2

    .line 80
    goto :goto_1

    .line 81
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    iget-object p2, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->mutex:LZj/a;

    .line 85
    .line 86
    iput-object p0, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getActiveMediaAccount$1;->L$0:Ljava/lang/Object;

    .line 87
    .line 88
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getActiveMediaAccount$1;->L$1:Ljava/lang/Object;

    .line 89
    .line 90
    iput-object p2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getActiveMediaAccount$1;->L$2:Ljava/lang/Object;

    .line 91
    .line 92
    iput v4, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getActiveMediaAccount$1;->label:I

    .line 93
    .line 94
    invoke-interface {p2, v0}, LZj/a;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    if-ne v2, v1, :cond_4

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_4
    :goto_1
    :try_start_1
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getActiveMediaAccount$1;->L$0:Ljava/lang/Object;

    .line 102
    .line 103
    iput-object p2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getActiveMediaAccount$1;->L$1:Ljava/lang/Object;

    .line 104
    .line 105
    iput-object v5, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getActiveMediaAccount$1;->L$2:Ljava/lang/Object;

    .line 106
    .line 107
    iput v3, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getActiveMediaAccount$1;->label:I

    .line 108
    .line 109
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->getStoredAccounts(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 113
    if-ne p0, v1, :cond_5

    .line 114
    .line 115
    :goto_2
    return-object v1

    .line 116
    :cond_5
    move-object v6, p2

    .line 117
    move-object p2, p0

    .line 118
    move-object p0, v6

    .line 119
    :goto_3
    :try_start_2
    check-cast p2, Ljava/lang/Iterable;

    .line 120
    .line 121
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    :cond_6
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    if-eqz v0, :cond_7

    .line 130
    .line 131
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    move-object v1, v0

    .line 136
    check-cast v1, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 137
    .line 138
    invoke-virtual {v1, p1}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIsActive(Ljava/lang/String;)Z

    .line 139
    .line 140
    .line 141
    move-result v2

    .line 142
    if-eqz v2, :cond_6

    .line 143
    .line 144
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIsLocal()Z

    .line 145
    .line 146
    .line 147
    move-result v1

    .line 148
    if-nez v1, :cond_6

    .line 149
    .line 150
    goto :goto_4

    .line 151
    :cond_7
    move-object v0, v5

    .line 152
    :goto_4
    check-cast v0, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 153
    .line 154
    if-nez v0, :cond_8

    .line 155
    .line 156
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 157
    .line 158
    invoke-virtual {p1, v5}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 159
    .line 160
    .line 161
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 162
    invoke-interface {p0, v5}, LZj/a;->b(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    return-object p1

    .line 166
    :cond_8
    :try_start_3
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 167
    .line 168
    invoke-virtual {p1, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 169
    .line 170
    .line 171
    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 172
    invoke-interface {p0, v5}, LZj/a;->b(Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    return-object p1

    .line 176
    :goto_5
    move-object p2, p0

    .line 177
    goto :goto_6

    .line 178
    :catchall_1
    move-exception p0

    .line 179
    move-object p1, p0

    .line 180
    :goto_6
    invoke-interface {p2, v5}, LZj/a;->b(Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    throw p1
.end method

.method public static getCookieProvider$suspendImpl(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getCookieProvider$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getCookieProvider$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getCookieProvider$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getCookieProvider$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getCookieProvider$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getCookieProvider$1;-><init>(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getCookieProvider$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getCookieProvider$1;->label:I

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
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getCookieProvider$1;->L$2:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p0, LZj/a;

    .line 39
    .line 40
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getCookieProvider$1;->L$1:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p1, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 43
    .line 44
    iget-object v0, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getCookieProvider$1;->L$0:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;

    .line 47
    .line 48
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    move-object p2, p0

    .line 52
    move-object p0, v0

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 55
    .line 56
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 57
    .line 58
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw p0

    .line 62
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    iget-object p2, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->mutex:LZj/a;

    .line 66
    .line 67
    iput-object p0, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getCookieProvider$1;->L$0:Ljava/lang/Object;

    .line 68
    .line 69
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getCookieProvider$1;->L$1:Ljava/lang/Object;

    .line 70
    .line 71
    iput-object p2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getCookieProvider$1;->L$2:Ljava/lang/Object;

    .line 72
    .line 73
    iput v3, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getCookieProvider$1;->label:I

    .line 74
    .line 75
    invoke-interface {p2, v0}, LZj/a;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    if-ne v0, v1, :cond_3

    .line 80
    .line 81
    return-object v1

    .line 82
    :cond_3
    :goto_1
    const/4 v1, 0x0

    .line 83
    :try_start_0
    new-instance v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;

    .line 84
    .line 85
    iget-object v3, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->mutex:LZj/a;

    .line 86
    .line 87
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentity()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->getDsid-s-VKNKU()J

    .line 92
    .line 93
    .line 94
    move-result-wide v4

    .line 95
    iget-object v6, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->storage:Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;

    .line 96
    .line 97
    const/4 v7, 0x0

    .line 98
    invoke-direct/range {v2 .. v7}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;-><init>(LZj/a;JLcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;Lkotlin/jvm/internal/g;)V

    .line 99
    .line 100
    .line 101
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 102
    .line 103
    invoke-virtual {p0, v2}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 104
    .line 105
    .line 106
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 107
    invoke-interface {p2, v1}, LZj/a;->b(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    return-object p0

    .line 111
    :catchall_0
    move-exception v0

    .line 112
    move-object p0, v0

    .line 113
    invoke-interface {p2, v1}, LZj/a;->b(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    throw p0
.end method

.method public static getLocalMediaAccount$suspendImpl(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of p1, p2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getLocalMediaAccount$1;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    move-object p1, p2

    .line 6
    check-cast p1, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getLocalMediaAccount$1;

    .line 7
    .line 8
    iget v0, p1, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getLocalMediaAccount$1;->label:I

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
    iput v0, p1, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getLocalMediaAccount$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p1, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getLocalMediaAccount$1;

    .line 21
    .line 22
    invoke-direct {p1, p0, p2}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getLocalMediaAccount$1;-><init>(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, p1, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getLocalMediaAccount$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, p1, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getLocalMediaAccount$1;->label:I

    .line 30
    .line 31
    const/4 v2, 0x2

    .line 32
    const/4 v3, 0x1

    .line 33
    const/4 v4, 0x0

    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    if-eq v1, v3, :cond_2

    .line 37
    .line 38
    if-ne v1, v2, :cond_1

    .line 39
    .line 40
    iget-object p0, p1, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getLocalMediaAccount$1;->L$0:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, LZj/a;

    .line 43
    .line 44
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    .line 47
    goto :goto_3

    .line 48
    :catchall_0
    move-exception p1

    .line 49
    goto :goto_4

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
    iget-object p0, p1, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getLocalMediaAccount$1;->L$1:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast p0, LZj/a;

    .line 61
    .line 62
    iget-object v1, p1, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getLocalMediaAccount$1;->L$0:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v1, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;

    .line 65
    .line 66
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    move-object p2, p0

    .line 70
    move-object p0, v1

    .line 71
    goto :goto_1

    .line 72
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    iget-object p2, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->mutex:LZj/a;

    .line 76
    .line 77
    iput-object p0, p1, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getLocalMediaAccount$1;->L$0:Ljava/lang/Object;

    .line 78
    .line 79
    iput-object p2, p1, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getLocalMediaAccount$1;->L$1:Ljava/lang/Object;

    .line 80
    .line 81
    iput v3, p1, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getLocalMediaAccount$1;->label:I

    .line 82
    .line 83
    invoke-interface {p2, p1}, LZj/a;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    if-ne v1, v0, :cond_4

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_4
    :goto_1
    :try_start_1
    iput-object p2, p1, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getLocalMediaAccount$1;->L$0:Ljava/lang/Object;

    .line 91
    .line 92
    iput-object v4, p1, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getLocalMediaAccount$1;->L$1:Ljava/lang/Object;

    .line 93
    .line 94
    iput v2, p1, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getLocalMediaAccount$1;->label:I

    .line 95
    .line 96
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->getOrInsertLocalAccount(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 100
    if-ne p0, v0, :cond_5

    .line 101
    .line 102
    :goto_2
    return-object v0

    .line 103
    :cond_5
    move-object v5, p2

    .line 104
    move-object p2, p0

    .line 105
    move-object p0, v5

    .line 106
    :goto_3
    :try_start_2
    check-cast p2, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 107
    .line 108
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 109
    .line 110
    invoke-virtual {p1, p2}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 111
    .line 112
    .line 113
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 114
    invoke-interface {p0, v4}, LZj/a;->b(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    return-object p1

    .line 118
    :goto_4
    move-object p2, p0

    .line 119
    goto :goto_5

    .line 120
    :catchall_1
    move-exception p0

    .line 121
    move-object p1, p0

    .line 122
    :goto_5
    invoke-interface {p2, v4}, LZj/a;->b(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    throw p1
.end method

.method public static getMediaAccount$suspendImpl(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;",
            "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccount$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccount$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccount$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccount$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccount$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccount$1;-><init>(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccount$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccount$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    const/4 v5, 0x0

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v4, :cond_2

    .line 37
    .line 38
    if-ne v2, v3, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccount$1;->L$1:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, LZj/a;

    .line 43
    .line 44
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccount$1;->L$0:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p1, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 47
    .line 48
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    .line 50
    .line 51
    goto :goto_3

    .line 52
    :catchall_0
    move-exception p1

    .line 53
    goto/16 :goto_6

    .line 54
    .line 55
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 56
    .line 57
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 58
    .line 59
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw p0

    .line 63
    :cond_2
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccount$1;->L$2:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast p0, LZj/a;

    .line 66
    .line 67
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccount$1;->L$1:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast p1, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 70
    .line 71
    iget-object v2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccount$1;->L$0:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;

    .line 74
    .line 75
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    move-object p2, p0

    .line 79
    move-object p0, v2

    .line 80
    goto :goto_1

    .line 81
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    iget-object p2, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->mutex:LZj/a;

    .line 85
    .line 86
    iput-object p0, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccount$1;->L$0:Ljava/lang/Object;

    .line 87
    .line 88
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccount$1;->L$1:Ljava/lang/Object;

    .line 89
    .line 90
    iput-object p2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccount$1;->L$2:Ljava/lang/Object;

    .line 91
    .line 92
    iput v4, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccount$1;->label:I

    .line 93
    .line 94
    invoke-interface {p2, v0}, LZj/a;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    if-ne v2, v1, :cond_4

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_4
    :goto_1
    :try_start_1
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccount$1;->L$0:Ljava/lang/Object;

    .line 102
    .line 103
    iput-object p2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccount$1;->L$1:Ljava/lang/Object;

    .line 104
    .line 105
    iput-object v5, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccount$1;->L$2:Ljava/lang/Object;

    .line 106
    .line 107
    iput v3, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccount$1;->label:I

    .line 108
    .line 109
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->getStoredAccounts(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 113
    if-ne p0, v1, :cond_5

    .line 114
    .line 115
    :goto_2
    return-object v1

    .line 116
    :cond_5
    move-object v6, p2

    .line 117
    move-object p2, p0

    .line 118
    move-object p0, v6

    .line 119
    :goto_3
    :try_start_2
    check-cast p2, Ljava/util/List;

    .line 120
    .line 121
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    :cond_6
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    if-eqz v0, :cond_7

    .line 130
    .line 131
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    move-object v1, v0

    .line 136
    check-cast v1, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 137
    .line 138
    invoke-virtual {v1, p1}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->equals(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    if-eqz v1, :cond_6

    .line 143
    .line 144
    goto :goto_4

    .line 145
    :cond_7
    move-object v0, v5

    .line 146
    :goto_4
    check-cast v0, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 147
    .line 148
    if-eqz v0, :cond_8

    .line 149
    .line 150
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 151
    .line 152
    invoke-virtual {p1, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    goto :goto_5

    .line 157
    :cond_8
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 158
    .line 159
    invoke-virtual {p1, v5}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 160
    .line 161
    .line 162
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 163
    :goto_5
    invoke-interface {p0, v5}, LZj/a;->b(Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    return-object p1

    .line 167
    :goto_6
    move-object p2, p0

    .line 168
    goto :goto_7

    .line 169
    :catchall_1
    move-exception p0

    .line 170
    move-object p1, p0

    .line 171
    :goto_7
    invoke-interface {p2, v5}, LZj/a;->b(Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    throw p1
.end method

.method public static getMediaAccounts$suspendImpl(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            ">;>;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccounts$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccounts$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccounts$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccounts$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccounts$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccounts$1;-><init>(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccounts$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccounts$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    const/4 v5, 0x0

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v4, :cond_2

    .line 37
    .line 38
    if-ne v2, v3, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccounts$1;->L$0:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, LZj/a;

    .line 43
    .line 44
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    .line 47
    goto :goto_3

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
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccounts$1;->L$1:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast p0, LZj/a;

    .line 61
    .line 62
    iget-object v2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccounts$1;->L$0:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;

    .line 65
    .line 66
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    move-object p1, p0

    .line 70
    move-object p0, v2

    .line 71
    goto :goto_1

    .line 72
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->mutex:LZj/a;

    .line 76
    .line 77
    iput-object p0, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccounts$1;->L$0:Ljava/lang/Object;

    .line 78
    .line 79
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccounts$1;->L$1:Ljava/lang/Object;

    .line 80
    .line 81
    iput v4, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccounts$1;->label:I

    .line 82
    .line 83
    invoke-interface {p1, v0}, LZj/a;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    if-ne v2, v1, :cond_4

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_4
    :goto_1
    :try_start_1
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccounts$1;->L$0:Ljava/lang/Object;

    .line 91
    .line 92
    iput-object v5, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccounts$1;->L$1:Ljava/lang/Object;

    .line 93
    .line 94
    iput v3, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getMediaAccounts$1;->label:I

    .line 95
    .line 96
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->getStoredAccounts(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 100
    if-ne p0, v1, :cond_5

    .line 101
    .line 102
    :goto_2
    return-object v1

    .line 103
    :cond_5
    move-object v6, p1

    .line 104
    move-object p1, p0

    .line 105
    move-object p0, v6

    .line 106
    :goto_3
    :try_start_2
    check-cast p1, Ljava/lang/Iterable;

    .line 107
    .line 108
    new-instance v0, Ljava/util/ArrayList;

    .line 109
    .line 110
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 111
    .line 112
    .line 113
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    :cond_6
    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    if-eqz v1, :cond_7

    .line 122
    .line 123
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    move-object v2, v1

    .line 128
    check-cast v2, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 129
    .line 130
    invoke-virtual {v2}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIsLocal()Z

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    if-nez v2, :cond_6

    .line 135
    .line 136
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    goto :goto_4

    .line 140
    :cond_7
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 141
    .line 142
    invoke-virtual {p1, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 143
    .line 144
    .line 145
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 146
    invoke-interface {p0, v5}, LZj/a;->b(Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    return-object p1

    .line 150
    :goto_5
    move-object v6, p1

    .line 151
    move-object p1, p0

    .line 152
    move-object p0, v6

    .line 153
    goto :goto_6

    .line 154
    :catchall_1
    move-exception p0

    .line 155
    :goto_6
    invoke-interface {p1, v5}, LZj/a;->b(Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    throw p0
.end method

.method private final getOrInsertLocalAccount(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getOrInsertLocalAccount$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getOrInsertLocalAccount$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getOrInsertLocalAccount$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getOrInsertLocalAccount$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getOrInsertLocalAccount$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getOrInsertLocalAccount$1;-><init>(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getOrInsertLocalAccount$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getOrInsertLocalAccount$1;->label:I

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
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getOrInsertLocalAccount$1;->L$1:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p0, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 42
    .line 43
    iget-object v0, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getOrInsertLocalAccount$1;->L$0:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v0, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 46
    .line 47
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    goto/16 :goto_5

    .line 51
    .line 52
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p0

    .line 60
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iput v4, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getOrInsertLocalAccount$1;->label:I

    .line 68
    .line 69
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->getStoredAccounts(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    if-ne p1, v1, :cond_4

    .line 74
    .line 75
    goto :goto_4

    .line 76
    :cond_4
    :goto_1
    check-cast p1, Ljava/lang/Iterable;

    .line 77
    .line 78
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    :cond_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    const/4 v5, 0x0

    .line 87
    if-eqz v2, :cond_6

    .line 88
    .line 89
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    move-object v6, v2

    .line 94
    check-cast v6, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 95
    .line 96
    invoke-virtual {v6}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIsLocal()Z

    .line 97
    .line 98
    .line 99
    move-result v6

    .line 100
    if-eqz v6, :cond_5

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_6
    move-object v2, v5

    .line 104
    :goto_2
    check-cast v2, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 105
    .line 106
    if-nez v2, :cond_9

    .line 107
    .line 108
    new-instance p1, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 109
    .line 110
    sget-object v2, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->Companion:Lcom/apple/mediaservices/amskit/accounts/AccountIdentity$Companion;

    .line 111
    .line 112
    invoke-virtual {v2}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity$Companion;->local()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    invoke-direct {p1, v2, v5, v3, v5}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;-><init>(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 117
    .line 118
    .line 119
    invoke-static {}, Lcom/apple/mediaservices/amskit/AndroidBundleInfo;->getKnownClientIds()Ljava/util/List;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 128
    .line 129
    .line 130
    move-result v5

    .line 131
    if-eqz v5, :cond_7

    .line 132
    .line 133
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    check-cast v5, Ljava/lang/String;

    .line 138
    .line 139
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p1, v4, v5}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->setIsLocal(ZLjava/lang/String;)V

    .line 143
    .line 144
    .line 145
    goto :goto_3

    .line 146
    :cond_7
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->storage:Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;

    .line 147
    .line 148
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getOrInsertLocalAccount$1;->L$0:Ljava/lang/Object;

    .line 149
    .line 150
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getOrInsertLocalAccount$1;->L$1:Ljava/lang/Object;

    .line 151
    .line 152
    iput v3, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getOrInsertLocalAccount$1;->label:I

    .line 153
    .line 154
    invoke-interface {p0, p1, v0}, Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;->saveNewAccount(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    if-ne p0, v1, :cond_8

    .line 159
    .line 160
    :goto_4
    return-object v1

    .line 161
    :cond_8
    move-object p0, p1

    .line 162
    move-object v0, p0

    .line 163
    :goto_5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->clearChanges()V

    .line 164
    .line 165
    .line 166
    return-object v0

    .line 167
    :cond_9
    return-object v2
.end method

.method private final getStoredAccounts(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getStoredAccounts$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getStoredAccounts$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getStoredAccounts$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getStoredAccounts$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getStoredAccounts$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getStoredAccounts$1;-><init>(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getStoredAccounts$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getStoredAccounts$1;->label:I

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
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->storage:Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;

    .line 52
    .line 53
    iput v3, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$getStoredAccounts$1;->label:I

    .line 54
    .line 55
    invoke-interface {p0, v0}, Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;->getAccounts(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    check-cast p1, Ljava/lang/Iterable;

    .line 63
    .line 64
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_4

    .line 73
    .line 74
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    check-cast v0, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 79
    .line 80
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->clearChanges()V

    .line 81
    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_4
    return-object p1
.end method

.method public static removeAccount$suspendImpl(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    instance-of v2, v1, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;

    .line 11
    .line 12
    iget v3, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;->label:I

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
    iput v3, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;->label:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;

    .line 25
    .line 26
    invoke-direct {v2, v0, v1}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;-><init>(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v1, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;->result:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v4, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;->label:I

    .line 34
    .line 35
    const/4 v5, 0x4

    .line 36
    const/4 v6, 0x3

    .line 37
    const/4 v7, 0x2

    .line 38
    const/4 v8, 0x1

    .line 39
    const/4 v9, 0x0

    .line 40
    if-eqz v4, :cond_5

    .line 41
    .line 42
    if-eq v4, v8, :cond_4

    .line 43
    .line 44
    if-eq v4, v7, :cond_3

    .line 45
    .line 46
    if-eq v4, v6, :cond_2

    .line 47
    .line 48
    if-ne v4, v5, :cond_1

    .line 49
    .line 50
    iget-object v0, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;->L$2:Ljava/lang/Object;

    .line 51
    .line 52
    move-object v3, v0

    .line 53
    check-cast v3, LZj/a;

    .line 54
    .line 55
    iget-object v0, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;->L$1:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v0, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 58
    .line 59
    iget-object v2, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;->L$0:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;

    .line 62
    .line 63
    :try_start_0
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 64
    .line 65
    .line 66
    goto/16 :goto_6

    .line 67
    .line 68
    :catchall_0
    move-exception v0

    .line 69
    goto/16 :goto_7

    .line 70
    .line 71
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 72
    .line 73
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 74
    .line 75
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw v0

    .line 79
    :cond_2
    iget-object v0, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;->L$2:Ljava/lang/Object;

    .line 80
    .line 81
    move-object v4, v0

    .line 82
    check-cast v4, LZj/a;

    .line 83
    .line 84
    iget-object v0, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;->L$1:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast v0, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 87
    .line 88
    iget-object v6, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;->L$0:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v6, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;

    .line 91
    .line 92
    :try_start_1
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 93
    .line 94
    .line 95
    goto/16 :goto_4

    .line 96
    .line 97
    :catchall_1
    move-exception v0

    .line 98
    move-object v3, v4

    .line 99
    goto/16 :goto_7

    .line 100
    .line 101
    :cond_3
    iget-object v0, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;->L$2:Ljava/lang/Object;

    .line 102
    .line 103
    move-object v4, v0

    .line 104
    check-cast v4, LZj/a;

    .line 105
    .line 106
    iget-object v0, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;->L$1:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast v0, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 109
    .line 110
    iget-object v7, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;->L$0:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast v7, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;

    .line 113
    .line 114
    :try_start_2
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 115
    .line 116
    .line 117
    goto :goto_2

    .line 118
    :cond_4
    iget-object v0, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;->L$2:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast v0, LZj/a;

    .line 121
    .line 122
    iget-object v4, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;->L$1:Ljava/lang/Object;

    .line 123
    .line 124
    check-cast v4, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 125
    .line 126
    iget-object v8, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;->L$0:Ljava/lang/Object;

    .line 127
    .line 128
    check-cast v8, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;

    .line 129
    .line 130
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    move-object v1, v0

    .line 134
    move-object v0, v8

    .line 135
    goto :goto_1

    .line 136
    :cond_5
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    iget-object v1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->mutex:LZj/a;

    .line 140
    .line 141
    iput-object v0, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;->L$0:Ljava/lang/Object;

    .line 142
    .line 143
    move-object/from16 v4, p1

    .line 144
    .line 145
    iput-object v4, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;->L$1:Ljava/lang/Object;

    .line 146
    .line 147
    iput-object v1, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;->L$2:Ljava/lang/Object;

    .line 148
    .line 149
    iput v8, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;->label:I

    .line 150
    .line 151
    invoke-interface {v1, v2}, LZj/a;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v8

    .line 155
    if-ne v8, v3, :cond_6

    .line 156
    .line 157
    goto/16 :goto_5

    .line 158
    .line 159
    :cond_6
    :goto_1
    :try_start_3
    iput-object v0, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;->L$0:Ljava/lang/Object;

    .line 160
    .line 161
    iput-object v4, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;->L$1:Ljava/lang/Object;

    .line 162
    .line 163
    iput-object v1, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;->L$2:Ljava/lang/Object;

    .line 164
    .line 165
    iput v7, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;->label:I

    .line 166
    .line 167
    invoke-direct {v0, v2}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->getStoredAccounts(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v7
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 171
    if-ne v7, v3, :cond_7

    .line 172
    .line 173
    goto/16 :goto_5

    .line 174
    .line 175
    :cond_7
    move-object/from16 v19, v7

    .line 176
    .line 177
    move-object v7, v0

    .line 178
    move-object v0, v4

    .line 179
    move-object v4, v1

    .line 180
    move-object/from16 v1, v19

    .line 181
    .line 182
    :goto_2
    :try_start_4
    check-cast v1, Ljava/util/List;

    .line 183
    .line 184
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    :cond_8
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 189
    .line 190
    .line 191
    move-result v8

    .line 192
    if-eqz v8, :cond_9

    .line 193
    .line 194
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v8

    .line 198
    move-object v10, v8

    .line 199
    check-cast v10, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 200
    .line 201
    invoke-static {v10, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result v10

    .line 205
    if-eqz v10, :cond_8

    .line 206
    .line 207
    goto :goto_3

    .line 208
    :cond_9
    move-object v8, v9

    .line 209
    :goto_3
    check-cast v8, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 210
    .line 211
    if-nez v8, :cond_a

    .line 212
    .line 213
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 214
    .line 215
    new-instance v10, Lcom/apple/mediaservices/amskit/AMSException;

    .line 216
    .line 217
    sget-object v11, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->notFound:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 218
    .line 219
    sget-object v12, Lcom/apple/mediaservices/amskit/AMSException$Category;->Generic:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 220
    .line 221
    new-instance v2, Ljava/lang/StringBuilder;

    .line 222
    .line 223
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 224
    .line 225
    .line 226
    const-string v3, "Attempting to delete a non-existent account. account = "

    .line 227
    .line 228
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v13

    .line 238
    const-string v14, ""

    .line 239
    .line 240
    const/4 v15, 0x0

    .line 241
    const/16 v16, 0x0

    .line 242
    .line 243
    const/16 v17, 0x30

    .line 244
    .line 245
    const/16 v18, 0x0

    .line 246
    .line 247
    invoke-direct/range {v10 .. v18}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v1, v10}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 251
    .line 252
    .line 253
    move-result-object v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 254
    invoke-interface {v4, v9}, LZj/a;->b(Ljava/lang/Object;)V

    .line 255
    .line 256
    .line 257
    return-object v0

    .line 258
    :cond_a
    :try_start_5
    iget-object v1, v7, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->storage:Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;

    .line 259
    .line 260
    invoke-virtual {v8}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentifier()Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v8

    .line 264
    iput-object v7, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;->L$0:Ljava/lang/Object;

    .line 265
    .line 266
    iput-object v0, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;->L$1:Ljava/lang/Object;

    .line 267
    .line 268
    iput-object v4, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;->L$2:Ljava/lang/Object;

    .line 269
    .line 270
    iput v6, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;->label:I

    .line 271
    .line 272
    invoke-interface {v1, v8, v2}, Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;->removeAccount(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v1

    .line 276
    if-ne v1, v3, :cond_b

    .line 277
    .line 278
    goto :goto_5

    .line 279
    :cond_b
    move-object v6, v7

    .line 280
    :goto_4
    iget-object v1, v6, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->storage:Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;

    .line 281
    .line 282
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentity()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 283
    .line 284
    .line 285
    move-result-object v7

    .line 286
    invoke-virtual {v7}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->getDsid-s-VKNKU()J

    .line 287
    .line 288
    .line 289
    move-result-wide v7

    .line 290
    iput-object v6, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;->L$0:Ljava/lang/Object;

    .line 291
    .line 292
    iput-object v0, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;->L$1:Ljava/lang/Object;

    .line 293
    .line 294
    iput-object v4, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;->L$2:Ljava/lang/Object;

    .line 295
    .line 296
    iput v5, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$removeAccount$1;->label:I

    .line 297
    .line 298
    invoke-interface {v1, v7, v8, v2}, Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;->removeAllCookieForAccount-4PLdz1A(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 302
    if-ne v1, v3, :cond_c

    .line 303
    .line 304
    :goto_5
    return-object v3

    .line 305
    :cond_c
    move-object v3, v4

    .line 306
    move-object v2, v6

    .line 307
    :goto_6
    :try_start_6
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 308
    .line 309
    invoke-interface {v3, v9}, LZj/a;->b(Ljava/lang/Object;)V

    .line 310
    .line 311
    .line 312
    iget-object v2, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->accountChangedSubject:Lcom/apple/mediaservices/amskit/Subject;

    .line 313
    .line 314
    new-instance v3, Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;

    .line 315
    .line 316
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentifier()Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v4

    .line 320
    new-instance v5, Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata;

    .line 321
    .line 322
    sget-object v6, Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata$Type;->Removed:Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata$Type;

    .line 323
    .line 324
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentity()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    invoke-direct {v5, v6, v0}, Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata;-><init>(Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata$Type;Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;)V

    .line 329
    .line 330
    .line 331
    invoke-direct {v3, v4, v5}, Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata;)V

    .line 332
    .line 333
    .line 334
    invoke-interface {v2, v3}, Lcom/apple/mediaservices/amskit/Subject;->notify(Ljava/lang/Object;)V

    .line 335
    .line 336
    .line 337
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 338
    .line 339
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 340
    .line 341
    .line 342
    move-result-object v0

    .line 343
    return-object v0

    .line 344
    :catchall_2
    move-exception v0

    .line 345
    move-object v3, v1

    .line 346
    :goto_7
    invoke-interface {v3, v9}, LZj/a;->b(Ljava/lang/Object;)V

    .line 347
    .line 348
    .line 349
    throw v0
.end method

.method public static saveAccount$suspendImpl(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            "Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$saveAccount$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$saveAccount$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$saveAccount$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$saveAccount$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$saveAccount$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$saveAccount$1;-><init>(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$saveAccount$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$saveAccount$1;->label:I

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
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$saveAccount$1;->L$1:Ljava/lang/Object;

    .line 37
    .line 38
    move-object p1, p0

    .line 39
    check-cast p1, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 40
    .line 41
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$saveAccount$1;->L$0:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;

    .line 44
    .line 45
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIsLocal()Z

    .line 61
    .line 62
    .line 63
    move-result p3

    .line 64
    if-eqz p3, :cond_3

    .line 65
    .line 66
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getActiveClients()Ljava/util/List;

    .line 67
    .line 68
    .line 69
    move-result-object p3

    .line 70
    invoke-interface {p3}, Ljava/util/Collection;->isEmpty()Z

    .line 71
    .line 72
    .line 73
    move-result p3

    .line 74
    if-nez p3, :cond_3

    .line 75
    .line 76
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 77
    .line 78
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 79
    .line 80
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->invalidAccountState:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 81
    .line 82
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$Category;->Accounts:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 83
    .line 84
    const/16 v7, 0x38

    .line 85
    .line 86
    const/4 v8, 0x0

    .line 87
    const-string v3, "Account save failed, the account is a local account but it is an active state"

    .line 88
    .line 89
    const/4 v4, 0x0

    .line 90
    const/4 v5, 0x0

    .line 91
    const/4 v6, 0x0

    .line 92
    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    return-object p0

    .line 100
    :cond_3
    iput-object p0, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$saveAccount$1;->L$0:Ljava/lang/Object;

    .line 101
    .line 102
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$saveAccount$1;->L$1:Ljava/lang/Object;

    .line 103
    .line 104
    iput v3, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$saveAccount$1;->label:I

    .line 105
    .line 106
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->updateAccountInternal(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object p3

    .line 110
    if-ne p3, v1, :cond_4

    .line 111
    .line 112
    return-object v1

    .line 113
    :cond_4
    :goto_1
    check-cast p3, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 114
    .line 115
    instance-of p2, p3, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 116
    .line 117
    if-eqz p2, :cond_8

    .line 118
    .line 119
    check-cast p3, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 120
    .line 121
    invoke-virtual {p3}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    check-cast p2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$UpdateType;

    .line 126
    .line 127
    sget-object p3, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 128
    .line 129
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 130
    .line 131
    .line 132
    move-result p2

    .line 133
    aget p2, p3, p2

    .line 134
    .line 135
    if-eq p2, v3, :cond_7

    .line 136
    .line 137
    const/4 p3, 0x2

    .line 138
    if-eq p2, p3, :cond_6

    .line 139
    .line 140
    const/4 p0, 0x3

    .line 141
    if-ne p2, p0, :cond_5

    .line 142
    .line 143
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 144
    .line 145
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 146
    .line 147
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    return-object p0

    .line 152
    :cond_5
    new-instance p0, Lai/n;

    .line 153
    .line 154
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 155
    .line 156
    .line 157
    throw p0

    .line 158
    :cond_6
    sget-object p2, Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata$Type;->Modified:Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata$Type;

    .line 159
    .line 160
    goto :goto_2

    .line 161
    :cond_7
    sget-object p2, Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata$Type;->Added:Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata$Type;

    .line 162
    .line 163
    :goto_2
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->accountChangedSubject:Lcom/apple/mediaservices/amskit/Subject;

    .line 164
    .line 165
    new-instance p3, Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;

    .line 166
    .line 167
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentifier()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    new-instance v1, Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata;

    .line 172
    .line 173
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentity()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    invoke-direct {v1, p2, p1}, Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata;-><init>(Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata$Type;Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;)V

    .line 178
    .line 179
    .line 180
    invoke-direct {p3, v0, v1}, Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata;)V

    .line 181
    .line 182
    .line 183
    invoke-interface {p0, p3}, Lcom/apple/mediaservices/amskit/Subject;->notify(Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 187
    .line 188
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 189
    .line 190
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 191
    .line 192
    .line 193
    move-result-object p0

    .line 194
    return-object p0

    .line 195
    :cond_8
    instance-of p0, p3, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 196
    .line 197
    if-eqz p0, :cond_9

    .line 198
    .line 199
    check-cast p3, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 200
    .line 201
    invoke-virtual {p3}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 202
    .line 203
    .line 204
    move-result-object p0

    .line 205
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 206
    .line 207
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 208
    .line 209
    .line 210
    move-result-object p0

    .line 211
    return-object p0

    .line 212
    :cond_9
    new-instance p0, Lai/n;

    .line 213
    .line 214
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 215
    .line 216
    .line 217
    throw p0
.end method

.method private final updateAccountInternal(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            "Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$UpdateType;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    instance-of v2, v1, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;

    .line 11
    .line 12
    iget v3, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->label:I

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
    iput v3, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->label:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;

    .line 25
    .line 26
    invoke-direct {v2, v0, v1}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;-><init>(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v1, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->result:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v4, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->label:I

    .line 34
    .line 35
    const/4 v5, 0x2

    .line 36
    const/4 v6, 0x1

    .line 37
    const/4 v7, 0x0

    .line 38
    packed-switch v4, :pswitch_data_0

    .line 39
    .line 40
    .line 41
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 42
    .line 43
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 44
    .line 45
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw v0

    .line 49
    :pswitch_0
    iget-object v0, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$1:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$UpdateType;

    .line 52
    .line 53
    iget-object v2, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$0:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v2, LZj/a;

    .line 56
    .line 57
    :try_start_0
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 58
    .line 59
    .line 60
    goto/16 :goto_c

    .line 61
    .line 62
    :catchall_0
    move-exception v0

    .line 63
    goto/16 :goto_e

    .line 64
    .line 65
    :pswitch_1
    iget-object v4, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$2:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v4, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$UpdateType;

    .line 68
    .line 69
    iget-object v5, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$1:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v5, LZj/a;

    .line 72
    .line 73
    iget-object v6, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$0:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v6, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 76
    .line 77
    :try_start_1
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 78
    .line 79
    .line 80
    move-object v1, v4

    .line 81
    move-object v4, v5

    .line 82
    goto/16 :goto_a

    .line 83
    .line 84
    :catchall_1
    move-exception v0

    .line 85
    goto/16 :goto_d

    .line 86
    .line 87
    :pswitch_2
    iget-object v4, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$1:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast v4, LZj/a;

    .line 90
    .line 91
    iget-object v5, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$0:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v5, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 94
    .line 95
    :try_start_2
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 96
    .line 97
    .line 98
    goto/16 :goto_8

    .line 99
    .line 100
    :catchall_2
    move-exception v0

    .line 101
    move-object v2, v4

    .line 102
    goto/16 :goto_e

    .line 103
    .line 104
    :pswitch_3
    iget-object v4, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$1:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast v4, LZj/a;

    .line 107
    .line 108
    iget-object v5, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$0:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast v5, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 111
    .line 112
    :try_start_3
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 113
    .line 114
    .line 115
    goto/16 :goto_4

    .line 116
    .line 117
    :pswitch_4
    iget-object v4, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$2:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast v4, LZj/a;

    .line 120
    .line 121
    iget-object v8, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$1:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast v8, Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;

    .line 124
    .line 125
    iget-object v9, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$0:Ljava/lang/Object;

    .line 126
    .line 127
    check-cast v9, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 128
    .line 129
    :try_start_4
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 130
    .line 131
    .line 132
    goto :goto_2

    .line 133
    :pswitch_5
    iget-object v4, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$2:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast v4, LZj/a;

    .line 136
    .line 137
    iget-object v8, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$1:Ljava/lang/Object;

    .line 138
    .line 139
    check-cast v8, Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;

    .line 140
    .line 141
    iget-object v9, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$0:Ljava/lang/Object;

    .line 142
    .line 143
    check-cast v9, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 144
    .line 145
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    move-object v1, v4

    .line 149
    move-object v4, v9

    .line 150
    goto :goto_1

    .line 151
    :pswitch_6
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    iget-object v1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->mutex:LZj/a;

    .line 155
    .line 156
    move-object/from16 v4, p1

    .line 157
    .line 158
    iput-object v4, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$0:Ljava/lang/Object;

    .line 159
    .line 160
    move-object/from16 v8, p2

    .line 161
    .line 162
    iput-object v8, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$1:Ljava/lang/Object;

    .line 163
    .line 164
    iput-object v1, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$2:Ljava/lang/Object;

    .line 165
    .line 166
    iput v6, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->label:I

    .line 167
    .line 168
    invoke-interface {v1, v2}, LZj/a;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v9

    .line 172
    if-ne v9, v3, :cond_1

    .line 173
    .line 174
    goto/16 :goto_b

    .line 175
    .line 176
    :cond_1
    :goto_1
    :try_start_5
    iput-object v4, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$0:Ljava/lang/Object;

    .line 177
    .line 178
    iput-object v8, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$1:Ljava/lang/Object;

    .line 179
    .line 180
    iput-object v1, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$2:Ljava/lang/Object;

    .line 181
    .line 182
    iput v5, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->label:I

    .line 183
    .line 184
    invoke-direct {v0, v2}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->getStoredAccounts(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v9
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 188
    if-ne v9, v3, :cond_2

    .line 189
    .line 190
    goto/16 :goto_b

    .line 191
    .line 192
    :cond_2
    move-object/from16 v20, v4

    .line 193
    .line 194
    move-object v4, v1

    .line 195
    move-object v1, v9

    .line 196
    move-object/from16 v9, v20

    .line 197
    .line 198
    :goto_2
    :try_start_6
    check-cast v1, Ljava/util/List;

    .line 199
    .line 200
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    :cond_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 205
    .line 206
    .line 207
    move-result v10

    .line 208
    if-eqz v10, :cond_4

    .line 209
    .line 210
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v10

    .line 214
    move-object v11, v10

    .line 215
    check-cast v11, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 216
    .line 217
    invoke-static {v11, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    move-result v11

    .line 221
    if-eqz v11, :cond_3

    .line 222
    .line 223
    goto :goto_3

    .line 224
    :cond_4
    move-object v10, v7

    .line 225
    :goto_3
    check-cast v10, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 226
    .line 227
    invoke-virtual {v9}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->takeModifiedProperties()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    if-nez v10, :cond_8

    .line 232
    .line 233
    sget-object v1, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$WhenMappings;->$EnumSwitchMapping$1:[I

    .line 234
    .line 235
    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    .line 236
    .line 237
    .line 238
    move-result v8

    .line 239
    aget v1, v1, v8

    .line 240
    .line 241
    if-eq v1, v6, :cond_7

    .line 242
    .line 243
    if-ne v1, v5, :cond_6

    .line 244
    .line 245
    iget-object v1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->storage:Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;

    .line 246
    .line 247
    iput-object v9, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$0:Ljava/lang/Object;

    .line 248
    .line 249
    iput-object v4, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$1:Ljava/lang/Object;

    .line 250
    .line 251
    iput-object v7, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$2:Ljava/lang/Object;

    .line 252
    .line 253
    const/4 v5, 0x3

    .line 254
    iput v5, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->label:I

    .line 255
    .line 256
    invoke-interface {v1, v9, v2}, Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;->saveNewAccount(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    if-ne v1, v3, :cond_5

    .line 261
    .line 262
    goto/16 :goto_b

    .line 263
    .line 264
    :cond_5
    move-object v5, v9

    .line 265
    :goto_4
    sget-object v1, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$UpdateType;->NewAccountSaved:Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$UpdateType;

    .line 266
    .line 267
    :goto_5
    move-object v6, v5

    .line 268
    goto/16 :goto_9

    .line 269
    .line 270
    :cond_6
    new-instance v0, Lai/n;

    .line 271
    .line 272
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 273
    .line 274
    .line 275
    throw v0

    .line 276
    :cond_7
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 277
    .line 278
    new-instance v8, Lcom/apple/mediaservices/amskit/AMSException;

    .line 279
    .line 280
    sget-object v9, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->mismatchAccount:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 281
    .line 282
    sget-object v10, Lcom/apple/mediaservices/amskit/AMSException$Category;->Accounts:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 283
    .line 284
    const-string v11, "Failed to update account because the account doesn\'t exist"

    .line 285
    .line 286
    const/4 v13, 0x0

    .line 287
    const/4 v14, 0x0

    .line 288
    const/16 v15, 0x38

    .line 289
    .line 290
    const/16 v16, 0x0

    .line 291
    .line 292
    const/4 v12, 0x0

    .line 293
    invoke-direct/range {v8 .. v16}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 294
    .line 295
    .line 296
    invoke-virtual {v0, v8}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 297
    .line 298
    .line 299
    move-result-object v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 300
    invoke-interface {v4, v7}, LZj/a;->b(Ljava/lang/Object;)V

    .line 301
    .line 302
    .line 303
    return-object v0

    .line 304
    :cond_8
    :try_start_7
    invoke-virtual {v9}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentifier()Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v5

    .line 308
    invoke-virtual {v10}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentifier()Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object v6

    .line 312
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 313
    .line 314
    .line 315
    move-result v5

    .line 316
    if-nez v5, :cond_9

    .line 317
    .line 318
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 319
    .line 320
    new-instance v11, Lcom/apple/mediaservices/amskit/AMSException;

    .line 321
    .line 322
    sget-object v12, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->mismatchAccountIdentifier:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 323
    .line 324
    sget-object v13, Lcom/apple/mediaservices/amskit/AMSException$Category;->Accounts:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 325
    .line 326
    new-instance v1, Ljava/lang/StringBuilder;

    .line 327
    .line 328
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 329
    .line 330
    .line 331
    const-string v2, "Account save failed, the account identifier appears to have changed. expected "

    .line 332
    .line 333
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 334
    .line 335
    .line 336
    invoke-virtual {v10}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentifier()Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v2

    .line 340
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 341
    .line 342
    .line 343
    const-string v2, " for identity "

    .line 344
    .line 345
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 346
    .line 347
    .line 348
    invoke-virtual {v10}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentity()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 349
    .line 350
    .line 351
    move-result-object v2

    .line 352
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 353
    .line 354
    .line 355
    const-string v2, " but found "

    .line 356
    .line 357
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 358
    .line 359
    .line 360
    invoke-virtual {v9}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentifier()Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    move-result-object v2

    .line 364
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 365
    .line 366
    .line 367
    const-string v2, " with identity "

    .line 368
    .line 369
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 370
    .line 371
    .line 372
    invoke-virtual {v9}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentity()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 373
    .line 374
    .line 375
    move-result-object v2

    .line 376
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 377
    .line 378
    .line 379
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object v14

    .line 383
    const/16 v16, 0x0

    .line 384
    .line 385
    const/16 v17, 0x0

    .line 386
    .line 387
    const/16 v18, 0x38

    .line 388
    .line 389
    const/16 v19, 0x0

    .line 390
    .line 391
    const/4 v15, 0x0

    .line 392
    invoke-direct/range {v11 .. v19}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 393
    .line 394
    .line 395
    invoke-virtual {v0, v11}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 396
    .line 397
    .line 398
    move-result-object v0

    .line 399
    goto :goto_6

    .line 400
    :cond_9
    invoke-virtual {v9}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentity()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 401
    .line 402
    .line 403
    move-result-object v5

    .line 404
    invoke-virtual {v5}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->getDsid-s-VKNKU()J

    .line 405
    .line 406
    .line 407
    move-result-wide v5

    .line 408
    invoke-virtual {v10}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentity()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 409
    .line 410
    .line 411
    move-result-object v8

    .line 412
    invoke-virtual {v8}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->getDsid-s-VKNKU()J

    .line 413
    .line 414
    .line 415
    move-result-wide v11

    .line 416
    cmp-long v5, v5, v11

    .line 417
    .line 418
    if-eqz v5, :cond_a

    .line 419
    .line 420
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 421
    .line 422
    new-instance v11, Lcom/apple/mediaservices/amskit/AMSException;

    .line 423
    .line 424
    sget-object v12, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->mismatchAccountDSID:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 425
    .line 426
    sget-object v13, Lcom/apple/mediaservices/amskit/AMSException$Category;->Accounts:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 427
    .line 428
    new-instance v1, Ljava/lang/StringBuilder;

    .line 429
    .line 430
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 431
    .line 432
    .line 433
    const-string v2, "Account save failed, the account DSID appears to have changed. expected "

    .line 434
    .line 435
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 436
    .line 437
    .line 438
    invoke-virtual {v10}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentity()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 439
    .line 440
    .line 441
    move-result-object v2

    .line 442
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 443
    .line 444
    .line 445
    const-string v2, " but found identity "

    .line 446
    .line 447
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 448
    .line 449
    .line 450
    invoke-virtual {v10}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentity()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 451
    .line 452
    .line 453
    move-result-object v2

    .line 454
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 455
    .line 456
    .line 457
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 458
    .line 459
    .line 460
    move-result-object v14

    .line 461
    const/16 v16, 0x0

    .line 462
    .line 463
    const/16 v17, 0x0

    .line 464
    .line 465
    const/16 v18, 0x38

    .line 466
    .line 467
    const/16 v19, 0x0

    .line 468
    .line 469
    const/4 v15, 0x0

    .line 470
    invoke-direct/range {v11 .. v19}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 471
    .line 472
    .line 473
    invoke-virtual {v0, v11}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 474
    .line 475
    .line 476
    move-result-object v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 477
    :goto_6
    invoke-interface {v4, v7}, LZj/a;->b(Ljava/lang/Object;)V

    .line 478
    .line 479
    .line 480
    return-object v0

    .line 481
    :cond_a
    :try_start_8
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->isEmpty()Z

    .line 482
    .line 483
    .line 484
    move-result v5

    .line 485
    if-eqz v5, :cond_c

    .line 486
    .line 487
    invoke-virtual {v9}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentity()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 488
    .line 489
    .line 490
    move-result-object v5

    .line 491
    invoke-virtual {v5}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->getUsername()Ljava/lang/String;

    .line 492
    .line 493
    .line 494
    move-result-object v5

    .line 495
    invoke-virtual {v10}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentity()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 496
    .line 497
    .line 498
    move-result-object v6

    .line 499
    invoke-virtual {v6}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->getUsername()Ljava/lang/String;

    .line 500
    .line 501
    .line 502
    move-result-object v6

    .line 503
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 504
    .line 505
    .line 506
    move-result v5

    .line 507
    if-eqz v5, :cond_c

    .line 508
    .line 509
    invoke-virtual {v9}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentity()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 510
    .line 511
    .line 512
    move-result-object v5

    .line 513
    invoke-virtual {v5}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->getAltDSID()Ljava/lang/String;

    .line 514
    .line 515
    .line 516
    move-result-object v5

    .line 517
    invoke-virtual {v10}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentity()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 518
    .line 519
    .line 520
    move-result-object v6

    .line 521
    invoke-virtual {v6}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->getAltDSID()Ljava/lang/String;

    .line 522
    .line 523
    .line 524
    move-result-object v6

    .line 525
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 526
    .line 527
    .line 528
    move-result v5

    .line 529
    if-nez v5, :cond_b

    .line 530
    .line 531
    goto :goto_7

    .line 532
    :cond_b
    sget-object v1, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$UpdateType;->NoChanges:Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$UpdateType;

    .line 533
    .line 534
    move-object v6, v9

    .line 535
    goto :goto_9

    .line 536
    :cond_c
    :goto_7
    iget-object v5, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->storage:Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;

    .line 537
    .line 538
    invoke-virtual {v9}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentifier()Ljava/lang/String;

    .line 539
    .line 540
    .line 541
    move-result-object v6

    .line 542
    invoke-virtual {v9}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentity()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 543
    .line 544
    .line 545
    move-result-object v8

    .line 546
    iput-object v9, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$0:Ljava/lang/Object;

    .line 547
    .line 548
    iput-object v4, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$1:Ljava/lang/Object;

    .line 549
    .line 550
    iput-object v7, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$2:Ljava/lang/Object;

    .line 551
    .line 552
    const/4 v10, 0x4

    .line 553
    iput v10, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->label:I

    .line 554
    .line 555
    invoke-interface {v5, v6, v8, v1, v2}, Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;->updateAccount(Ljava/lang/String;Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 556
    .line 557
    .line 558
    move-result-object v1

    .line 559
    if-ne v1, v3, :cond_d

    .line 560
    .line 561
    goto :goto_b

    .line 562
    :cond_d
    move-object v5, v9

    .line 563
    :goto_8
    sget-object v1, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$UpdateType;->ExistingAccountUpdated:Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$UpdateType;

    .line 564
    .line 565
    goto/16 :goto_5

    .line 566
    .line 567
    :goto_9
    iput-object v6, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$0:Ljava/lang/Object;

    .line 568
    .line 569
    iput-object v4, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$1:Ljava/lang/Object;

    .line 570
    .line 571
    iput-object v1, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$2:Ljava/lang/Object;

    .line 572
    .line 573
    const/4 v5, 0x5

    .line 574
    iput v5, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->label:I

    .line 575
    .line 576
    invoke-direct {v0, v6, v2}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->updateLocalAccountStorefront(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 577
    .line 578
    .line 579
    move-result-object v5
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 580
    if-ne v5, v3, :cond_e

    .line 581
    .line 582
    goto :goto_b

    .line 583
    :cond_e
    :goto_a
    :try_start_9
    iput-object v4, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$0:Ljava/lang/Object;

    .line 584
    .line 585
    iput-object v1, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$1:Ljava/lang/Object;

    .line 586
    .line 587
    iput-object v7, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->L$2:Ljava/lang/Object;

    .line 588
    .line 589
    const/4 v5, 0x6

    .line 590
    iput v5, v2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->label:I

    .line 591
    .line 592
    invoke-direct {v0, v6, v2}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->updateOtherAccountsActiveState(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 593
    .line 594
    .line 595
    move-result-object v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 596
    if-ne v0, v3, :cond_f

    .line 597
    .line 598
    :goto_b
    return-object v3

    .line 599
    :cond_f
    move-object v0, v1

    .line 600
    move-object v2, v4

    .line 601
    :goto_c
    :try_start_a
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 602
    .line 603
    invoke-virtual {v1, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 604
    .line 605
    .line 606
    move-result-object v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 607
    invoke-interface {v2, v7}, LZj/a;->b(Ljava/lang/Object;)V

    .line 608
    .line 609
    .line 610
    return-object v0

    .line 611
    :catchall_3
    move-exception v0

    .line 612
    move-object v5, v4

    .line 613
    goto :goto_d

    .line 614
    :catchall_4
    move-exception v0

    .line 615
    move-object v5, v1

    .line 616
    :goto_d
    move-object v2, v5

    .line 617
    :goto_e
    invoke-interface {v2, v7}, LZj/a;->b(Ljava/lang/Object;)V

    .line 618
    .line 619
    .line 620
    throw v0

    .line 621
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private final updateLocalAccountStorefront(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateLocalAccountStorefront$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateLocalAccountStorefront$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateLocalAccountStorefront$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateLocalAccountStorefront$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateLocalAccountStorefront$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateLocalAccountStorefront$1;-><init>(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateLocalAccountStorefront$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateLocalAccountStorefront$1;->label:I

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
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_4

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
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateLocalAccountStorefront$1;->L$0:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast p1, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 54
    .line 55
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateLocalAccountStorefront$1;->L$0:Ljava/lang/Object;

    .line 63
    .line 64
    iput v4, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateLocalAccountStorefront$1;->label:I

    .line 65
    .line 66
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->getOrInsertLocalAccount(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    if-ne p2, v1, :cond_4

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_4
    :goto_1
    check-cast p2, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 74
    .line 75
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getActiveClients()Ljava/util/List;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    if-eqz v4, :cond_5

    .line 84
    .line 85
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 86
    .line 87
    return-object p0

    .line 88
    :cond_5
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    :cond_6
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    if-eqz v4, :cond_7

    .line 97
    .line 98
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    check-cast v4, Ljava/lang/String;

    .line 103
    .line 104
    invoke-virtual {p1, v4}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getStorefront(Ljava/lang/String;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    if-eqz v5, :cond_6

    .line 109
    .line 110
    invoke-virtual {p2, v5, v4}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->setStorefront(Ljava/lang/String;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_7
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->takeModifiedProperties()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->isEmpty()Z

    .line 119
    .line 120
    .line 121
    move-result v2

    .line 122
    if-nez v2, :cond_9

    .line 123
    .line 124
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->storage:Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;

    .line 125
    .line 126
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentifier()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentity()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 131
    .line 132
    .line 133
    move-result-object p2

    .line 134
    const/4 v4, 0x0

    .line 135
    iput-object v4, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateLocalAccountStorefront$1;->L$0:Ljava/lang/Object;

    .line 136
    .line 137
    iput v3, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateLocalAccountStorefront$1;->label:I

    .line 138
    .line 139
    invoke-interface {p0, v2, p2, p1, v0}, Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;->updateAccount(Ljava/lang/String;Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    if-ne p0, v1, :cond_8

    .line 144
    .line 145
    :goto_3
    return-object v1

    .line 146
    :cond_8
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 147
    .line 148
    return-object p0

    .line 149
    :cond_9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 150
    .line 151
    return-object p0
.end method

.method private final updateOtherAccountsActiveState(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateOtherAccountsActiveState$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateOtherAccountsActiveState$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateOtherAccountsActiveState$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateOtherAccountsActiveState$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateOtherAccountsActiveState$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateOtherAccountsActiveState$1;-><init>(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateOtherAccountsActiveState$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateOtherAccountsActiveState$1;->label:I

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
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateOtherAccountsActiveState$1;->L$3:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p1, Ljava/util/Iterator;

    .line 42
    .line 43
    iget-object v2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateOtherAccountsActiveState$1;->L$2:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v2, Ljava/lang/String;

    .line 46
    .line 47
    iget-object v5, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateOtherAccountsActiveState$1;->L$1:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v5, Ljava/util/Iterator;

    .line 50
    .line 51
    iget-object v6, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateOtherAccountsActiveState$1;->L$0:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v6, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 54
    .line 55
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    :goto_1
    move-object p2, v5

    .line 59
    goto :goto_4

    .line 60
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 61
    .line 62
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 63
    .line 64
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw p0

    .line 68
    :cond_2
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateOtherAccountsActiveState$1;->L$2:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast p1, Ljava/lang/String;

    .line 71
    .line 72
    iget-object v2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateOtherAccountsActiveState$1;->L$1:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v2, Ljava/util/Iterator;

    .line 75
    .line 76
    iget-object v5, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateOtherAccountsActiveState$1;->L$0:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v5, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 79
    .line 80
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    move-object v10, v2

    .line 84
    move-object v2, p1

    .line 85
    move-object p1, v5

    .line 86
    move-object v5, v10

    .line 87
    goto :goto_3

    .line 88
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getActiveClients()Ljava/util/List;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    :goto_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    if-eqz v2, :cond_9

    .line 104
    .line 105
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    check-cast v2, Ljava/lang/String;

    .line 110
    .line 111
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateOtherAccountsActiveState$1;->L$0:Ljava/lang/Object;

    .line 112
    .line 113
    iput-object p2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateOtherAccountsActiveState$1;->L$1:Ljava/lang/Object;

    .line 114
    .line 115
    iput-object v2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateOtherAccountsActiveState$1;->L$2:Ljava/lang/Object;

    .line 116
    .line 117
    const/4 v5, 0x0

    .line 118
    iput-object v5, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateOtherAccountsActiveState$1;->L$3:Ljava/lang/Object;

    .line 119
    .line 120
    iput v4, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateOtherAccountsActiveState$1;->label:I

    .line 121
    .line 122
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->getStoredAccounts(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v5

    .line 126
    if-ne v5, v1, :cond_4

    .line 127
    .line 128
    goto :goto_5

    .line 129
    :cond_4
    move-object v10, v5

    .line 130
    move-object v5, p2

    .line 131
    move-object p2, v10

    .line 132
    :goto_3
    check-cast p2, Ljava/util/List;

    .line 133
    .line 134
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 135
    .line 136
    .line 137
    move-result-object p2

    .line 138
    move-object v6, p1

    .line 139
    move-object p1, p2

    .line 140
    goto :goto_1

    .line 141
    :cond_5
    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 142
    .line 143
    .line 144
    move-result v5

    .line 145
    if-eqz v5, :cond_8

    .line 146
    .line 147
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v5

    .line 151
    check-cast v5, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 152
    .line 153
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v7

    .line 157
    if-eqz v7, :cond_6

    .line 158
    .line 159
    goto :goto_4

    .line 160
    :cond_6
    invoke-virtual {v5, v2}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIsActive(Ljava/lang/String;)Z

    .line 161
    .line 162
    .line 163
    move-result v7

    .line 164
    if-nez v7, :cond_7

    .line 165
    .line 166
    goto :goto_4

    .line 167
    :cond_7
    const/4 v7, 0x0

    .line 168
    invoke-virtual {v5, v7, v2}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->setIsActive(ZLjava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 169
    .line 170
    .line 171
    move-result-object v7

    .line 172
    invoke-interface {v7}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v5}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->takeModifiedProperties()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 176
    .line 177
    .line 178
    move-result-object v7

    .line 179
    iget-object v8, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->storage:Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;

    .line 180
    .line 181
    invoke-virtual {v5}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentifier()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v9

    .line 185
    invoke-virtual {v5}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentity()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 186
    .line 187
    .line 188
    move-result-object v5

    .line 189
    iput-object v6, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateOtherAccountsActiveState$1;->L$0:Ljava/lang/Object;

    .line 190
    .line 191
    iput-object p2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateOtherAccountsActiveState$1;->L$1:Ljava/lang/Object;

    .line 192
    .line 193
    iput-object v2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateOtherAccountsActiveState$1;->L$2:Ljava/lang/Object;

    .line 194
    .line 195
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateOtherAccountsActiveState$1;->L$3:Ljava/lang/Object;

    .line 196
    .line 197
    iput v3, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateOtherAccountsActiveState$1;->label:I

    .line 198
    .line 199
    invoke-interface {v8, v9, v5, v7, v0}, Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;->updateAccount(Ljava/lang/String;Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v5

    .line 203
    if-ne v5, v1, :cond_5

    .line 204
    .line 205
    :goto_5
    return-object v1

    .line 206
    :cond_8
    move-object p1, v6

    .line 207
    goto :goto_2

    .line 208
    :cond_9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 209
    .line 210
    return-object p0
.end method


# virtual methods
.method public getActiveMediaAccount(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->getActiveMediaAccount$suspendImpl(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getCookieProvider(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->getCookieProvider$suspendImpl(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getLocalMediaAccount(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->getLocalMediaAccount$suspendImpl(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getMediaAccount(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->getMediaAccount$suspendImpl(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getMediaAccounts(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            ">;>;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->getMediaAccounts$suspendImpl(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public removeAccount(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->removeAccount$suspendImpl(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public saveAccount(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            "Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->saveAccount$suspendImpl(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
