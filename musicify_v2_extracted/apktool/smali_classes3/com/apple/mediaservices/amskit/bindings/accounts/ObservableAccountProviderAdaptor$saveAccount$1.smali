.class final Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$saveAccount$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;->saveAccount(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;B)Lcom/apple/mediaservices/amskit/bindings/UnitTask;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$saveAccount$1$EntriesMappings;,
        Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$saveAccount$1$WhenMappings;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$saveAccount$1"
    f = "ObservableAccountProviderAdaptor.kt"
    l = {
        0xaa
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "",
        "<anonymous>",
        "(LNj/G;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $iMediaAccount:Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

.field final synthetic $option:B

.field final synthetic $task:Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;

.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;BLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;",
            "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;",
            "Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;",
            "B",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$saveAccount$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$saveAccount$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$saveAccount$1;->$iMediaAccount:Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$saveAccount$1;->$task:Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;

    .line 6
    .line 7
    iput-byte p4, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$saveAccount$1;->$option:B

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$saveAccount$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$saveAccount$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$saveAccount$1;->$iMediaAccount:Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$saveAccount$1;->$task:Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;

    .line 8
    .line 9
    iget-byte v4, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$saveAccount$1;->$option:B

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$saveAccount$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;BLkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$saveAccount$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$saveAccount$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$saveAccount$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$saveAccount$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$saveAccount$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$saveAccount$1$EntriesMappings;->entries$0:Lhi/a;

    .line 26
    .line 27
    iget-byte v1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$saveAccount$1;->$option:B

    .line 28
    .line 29
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    :cond_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_8

    .line 38
    .line 39
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    check-cast v3, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AccountSaveOption;

    .line 44
    .line 45
    iget-byte v4, v3, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AccountSaveOption;->value:B

    .line 46
    .line 47
    if-ne v4, v1, :cond_2

    .line 48
    .line 49
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$saveAccount$1$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 50
    .line 51
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    aget p1, p1, v1

    .line 56
    .line 57
    if-eq p1, v2, :cond_4

    .line 58
    .line 59
    const/4 v1, 0x2

    .line 60
    if-ne p1, v1, :cond_3

    .line 61
    .line 62
    sget-object p1, Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;->Create:Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_3
    new-instance p0, Lai/n;

    .line 66
    .line 67
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 68
    .line 69
    .line 70
    throw p0

    .line 71
    :cond_4
    sget-object p1, Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;->Update:Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;

    .line 72
    .line 73
    :goto_0
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$saveAccount$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;

    .line 74
    .line 75
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;->access$getAccountProvider$p(Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;)Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    new-instance v3, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 80
    .line 81
    iget-object v4, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$saveAccount$1;->$iMediaAccount:Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 82
    .line 83
    invoke-direct {v3, v4}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)V

    .line 84
    .line 85
    .line 86
    iput v2, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$saveAccount$1;->label:I

    .line 87
    .line 88
    invoke-interface {v1, v3, p1, p0}, Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;->saveAccount(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    if-ne p1, v0, :cond_5

    .line 93
    .line 94
    return-object v0

    .line 95
    :cond_5
    :goto_1
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 96
    .line 97
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$saveAccount$1;->$task:Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;

    .line 98
    .line 99
    instance-of v1, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 100
    .line 101
    if-eqz v1, :cond_6

    .line 102
    .line 103
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 104
    .line 105
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$saveAccount$1;->$task:Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;

    .line 109
    .line 110
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;

    .line 111
    .line 112
    invoke-direct {p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;-><init>()V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;->complete(Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;)V

    .line 116
    .line 117
    .line 118
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 119
    .line 120
    return-object p0

    .line 121
    :cond_6
    instance-of p0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 122
    .line 123
    if-eqz p0, :cond_7

    .line 124
    .line 125
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 126
    .line 127
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;

    .line 132
    .line 133
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 134
    .line 135
    invoke-virtual {v1, p0}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;->complete(Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;)V

    .line 143
    .line 144
    .line 145
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 146
    .line 147
    return-object p0

    .line 148
    :cond_7
    new-instance p0, Lai/n;

    .line 149
    .line 150
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 151
    .line 152
    .line 153
    throw p0

    .line 154
    :cond_8
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 155
    .line 156
    const-string p1, "Collection contains no element matching the predicate."

    .line 157
    .line 158
    invoke-direct {p0, p1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    throw p0
.end method
