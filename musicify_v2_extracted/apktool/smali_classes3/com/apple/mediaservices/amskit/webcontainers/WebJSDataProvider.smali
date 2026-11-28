.class public final Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0012\n\u0002\u0008\u0011\u0018\u00002\u00020\u0001B)\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0008\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\t\u0010\nJ\r\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u000c\u0010\rJ&\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0087@\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u001e\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0087@\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u0012H\u0087@\u00a2\u0006\u0004\u0008\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u001e\u001a\u0004\u0008\u001f\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010!\u001a\u0004\u0008\"\u0010#R\u0017\u0010\u0008\u001a\u00020\u00018\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010$\u001a\u0004\u0008%\u0010&\u00a8\u0006\'"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;",
        "",
        "Lcom/apple/mediaservices/amskit/bindings/WebJSDataProvider;",
        "internal",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "amsKit",
        "LNj/G;",
        "scope",
        "owner",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/WebJSDataProvider;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Ljava/lang/Object;)V",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebActionRegistry;",
        "getActionRegistry",
        "()Lcom/apple/mediaservices/amskit/webcontainers/WebActionRegistry;",
        "",
        "message",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "options",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "",
        "postEvent",
        "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "postMessage",
        "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "syncProperties",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/apple/mediaservices/amskit/bindings/WebJSDataProvider;",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/WebJSDataProvider;",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "getAmsKit$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/AMSKit;",
        "LNj/G;",
        "getScope",
        "()LNj/G;",
        "Ljava/lang/Object;",
        "getOwner",
        "()Ljava/lang/Object;",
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


# instance fields
.field private final amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

.field private final internal:Lcom/apple/mediaservices/amskit/bindings/WebJSDataProvider;

.field private final owner:Ljava/lang/Object;

.field private final scope:LNj/G;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/WebJSDataProvider;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Ljava/lang/Object;)V
    .locals 1

    .line 1
    const-string v0, "internal"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "amsKit"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "scope"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "owner"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;->internal:Lcom/apple/mediaservices/amskit/bindings/WebJSDataProvider;

    .line 25
    .line 26
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 27
    .line 28
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;->scope:LNj/G;

    .line 29
    .line 30
    iput-object p4, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;->owner:Ljava/lang/Object;

    .line 31
    .line 32
    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amskit/bindings/DataBuffer;)[B
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;->postMessage$lambda$1(Lcom/apple/mediaservices/amskit/bindings/DataBuffer;)[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final postMessage$lambda$1(Lcom/apple/mediaservices/amskit/bindings/DataBuffer;)[B
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;->getData()[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final getActionRegistry()Lcom/apple/mediaservices/amskit/webcontainers/WebActionRegistry;
    .locals 5

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/WebActionRegistry;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;->scope:LNj/G;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;->internal:Lcom/apple/mediaservices/amskit/bindings/WebJSDataProvider;

    .line 8
    .line 9
    invoke-virtual {v3}, Lcom/apple/mediaservices/amskit/bindings/WebJSDataProvider;->getActionRegistry()Lcom/apple/mediaservices/amskit/bindings/WebActionRegistry;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    const-string v4, "getActionRegistry(...)"

    .line 14
    .line 15
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-direct {v0, v1, v2, v3, p0}, Lcom/apple/mediaservices/amskit/webcontainers/WebActionRegistry;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Lcom/apple/mediaservices/amskit/bindings/WebActionRegistry;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public final getAmsKit$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/AMSKit;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/WebJSDataProvider;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;->internal:Lcom/apple/mediaservices/amskit/bindings/WebJSDataProvider;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getOwner()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;->owner:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getScope()LNj/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;->scope:LNj/G;

    .line 2
    .line 3
    return-object p0
.end method

.method public final postEvent(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider$postEvent$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider$postEvent$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider$postEvent$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider$postEvent$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider$postEvent$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider$postEvent$1;-><init>(Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider$postEvent$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider$postEvent$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x0

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    if-ne v2, v3, :cond_1

    .line 36
    .line 37
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider$postEvent$1;->L$1:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p0, Ljava/lang/AutoCloseable;

    .line 40
    .line 41
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider$postEvent$1;->L$0:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p1, Ljava/lang/AutoCloseable;

    .line 44
    .line 45
    :try_start_0
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :catchall_0
    move-exception p2

    .line 50
    goto :goto_2

    .line 51
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 52
    .line 53
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 54
    .line 55
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p0

    .line 59
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    sget-object p3, Lcom/apple/mediaservices/amskit/bindings/StringView;->Companion:Lcom/apple/mediaservices/amskit/bindings/StringView$Companion;

    .line 63
    .line 64
    new-instance p3, Lorg/bytedeco/javacpp/BytePointer;

    .line 65
    .line 66
    invoke-direct {p3, p1}, Lorg/bytedeco/javacpp/BytePointer;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    :try_start_1
    new-instance v2, Lcom/apple/mediaservices/amskit/bindings/StringView;

    .line 70
    .line 71
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    invoke-direct {v2, p3, p1, v4}, Lcom/apple/mediaservices/amskit/bindings/StringView;-><init>(Lorg/bytedeco/javacpp/BytePointer;ILkotlin/jvm/internal/g;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    .line 76
    .line 77
    .line 78
    :try_start_2
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;->internal:Lcom/apple/mediaservices/amskit/bindings/WebJSDataProvider;

    .line 79
    .line 80
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    invoke-virtual {p1, v2, p2}, Lcom/apple/mediaservices/amskit/bindings/WebJSDataProvider;->postEvent(Lcom/apple/mediaservices/amskit/bindings/StringView;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;->internal:Lcom/apple/mediaservices/amskit/bindings/WebJSDataProvider;

    .line 89
    .line 90
    iput-object p3, v0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider$postEvent$1;->L$0:Ljava/lang/Object;

    .line 91
    .line 92
    iput-object v2, v0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider$postEvent$1;->L$1:Ljava/lang/Object;

    .line 93
    .line 94
    iput v3, v0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider$postEvent$1;->label:I

    .line 95
    .line 96
    invoke-virtual {p1, p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 100
    if-ne p0, v1, :cond_3

    .line 101
    .line 102
    return-object v1

    .line 103
    :cond_3
    move-object p1, p3

    .line 104
    move-object p3, p0

    .line 105
    move-object p0, v2

    .line 106
    :goto_1
    :try_start_3
    check-cast p3, Lcom/apple/mediaservices/amskit/bindings/Expected;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 107
    .line 108
    :try_start_4
    invoke-static {p0, v4}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 109
    .line 110
    .line 111
    invoke-static {p1, v4}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 112
    .line 113
    .line 114
    return-object p3

    .line 115
    :catchall_1
    move-exception p0

    .line 116
    goto :goto_4

    .line 117
    :goto_2
    move-object v2, p0

    .line 118
    move-object p3, p1

    .line 119
    goto :goto_3

    .line 120
    :catchall_2
    move-exception p0

    .line 121
    move-object p2, p0

    .line 122
    :goto_3
    :try_start_5
    throw p2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 123
    :catchall_3
    move-exception p0

    .line 124
    :try_start_6
    invoke-static {v2, p2}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 125
    .line 126
    .line 127
    throw p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 128
    :catchall_4
    move-exception p0

    .line 129
    move-object p1, p3

    .line 130
    :goto_4
    :try_start_7
    throw p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 131
    :catchall_5
    move-exception p2

    .line 132
    invoke-static {p1, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 133
    .line 134
    .line 135
    throw p2
.end method

.method public final postMessage(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "[B>;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider$postMessage$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider$postMessage$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider$postMessage$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider$postMessage$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider$postMessage$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider$postMessage$1;-><init>(Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider$postMessage$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider$postMessage$1;->label:I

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
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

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
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object p2, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;->internal:Lcom/apple/mediaservices/amskit/bindings/WebJSDataProvider;

    .line 52
    .line 53
    new-instance v2, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;

    .line 54
    .line 55
    invoke-direct {v2, p1}, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p2, v2}, Lcom/apple/mediaservices/amskit/bindings/WebJSDataProvider;->postMessage(Lcom/apple/mediaservices/amskit/bindings/DataBuffer;)Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;->internal:Lcom/apple/mediaservices/amskit/bindings/WebJSDataProvider;

    .line 63
    .line 64
    iput v3, v0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider$postMessage$1;->label:I

    .line 65
    .line 66
    invoke-virtual {p1, p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    if-ne p2, v1, :cond_3

    .line 71
    .line 72
    return-object v1

    .line 73
    :cond_3
    :goto_1
    check-cast p2, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 74
    .line 75
    new-instance p0, LI/J0;

    .line 76
    .line 77
    const/4 p1, 0x6

    .line 78
    invoke-direct {p0, p1}, LI/J0;-><init>(I)V

    .line 79
    .line 80
    .line 81
    invoke-static {p2, p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    return-object p0
.end method

.method public final syncProperties(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;->internal:Lcom/apple/mediaservices/amskit/bindings/WebJSDataProvider;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/WebJSDataProvider;->syncProperties()Lcom/apple/mediaservices/amskit/bindings/UnitTask;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;->internal:Lcom/apple/mediaservices/amskit/bindings/WebJSDataProvider;

    .line 8
    .line 9
    invoke-virtual {v0, p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
