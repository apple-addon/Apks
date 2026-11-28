.class public final Lcom/apple/mediaservices/amskit/webcontainers/WebActionRegistry;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0011\u0018\u00002\u00020\u0001B)\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0008\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001d\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000c\u001a\u00020\u000bH\u0007\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J9\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00112\"\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00150\r0\u0013j\u0002`\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u001d\u001a\u0004\u0008\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010 \u001a\u0004\u0008!\u0010\"R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010#\u001a\u0004\u0008$\u0010%R\u001a\u0010\u0008\u001a\u00020\u00018\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010&\u001a\u0004\u0008\'\u0010(\u00a8\u0006)"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/WebActionRegistry;",
        "",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "amsKit",
        "LNj/G;",
        "scope",
        "Lcom/apple/mediaservices/amskit/bindings/WebActionRegistry;",
        "internal",
        "owner",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Lcom/apple/mediaservices/amskit/bindings/WebActionRegistry;Ljava/lang/Object;)V",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "arg",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/webcontainers/RunnableIWebAction;",
        "makeAction",
        "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "",
        "actionClass",
        "Lkotlin/Function2;",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebActionFactory;",
        "factory",
        "",
        "registerActionClass",
        "(Ljava/lang/String;Loi/p;)V",
        "unregisterActionClass",
        "(Ljava/lang/String;)V",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "getAmsKit$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/AMSKit;",
        "LNj/G;",
        "getScope",
        "()LNj/G;",
        "Lcom/apple/mediaservices/amskit/bindings/WebActionRegistry;",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/WebActionRegistry;",
        "Ljava/lang/Object;",
        "getOwner$AMSKit_fullRelease",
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

.field private final internal:Lcom/apple/mediaservices/amskit/bindings/WebActionRegistry;

.field private final owner:Ljava/lang/Object;

.field private final scope:LNj/G;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Lcom/apple/mediaservices/amskit/bindings/WebActionRegistry;Ljava/lang/Object;)V
    .locals 1

    .line 1
    const-string v0, "amsKit"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "scope"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "internal"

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
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebActionRegistry;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 25
    .line 26
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebActionRegistry;->scope:LNj/G;

    .line 27
    .line 28
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebActionRegistry;->internal:Lcom/apple/mediaservices/amskit/bindings/WebActionRegistry;

    .line 29
    .line 30
    iput-object p4, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebActionRegistry;->owner:Ljava/lang/Object;

    .line 31
    .line 32
    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;)Lcom/apple/mediaservices/amskit/webcontainers/RunnableIWebAction;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/webcontainers/WebActionRegistry;->makeAction$lambda$0(Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;)Lcom/apple/mediaservices/amskit/webcontainers/RunnableIWebAction;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final makeAction$lambda$0(Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;)Lcom/apple/mediaservices/amskit/webcontainers/RunnableIWebAction;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/RunnableIWebAction;

    .line 2
    .line 3
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/webcontainers/RunnableIWebAction;-><init>(Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getAmsKit$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/AMSKit;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebActionRegistry;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/WebActionRegistry;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebActionRegistry;->internal:Lcom/apple/mediaservices/amskit/bindings/WebActionRegistry;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getOwner$AMSKit_fullRelease()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebActionRegistry;->owner:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getScope()LNj/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebActionRegistry;->scope:LNj/G;

    .line 2
    .line 3
    return-object p0
.end method

.method public final makeAction(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            ")",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/webcontainers/RunnableIWebAction;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "arg"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebActionRegistry;->internal:Lcom/apple/mediaservices/amskit/bindings/WebActionRegistry;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/WebActionRegistry;->makeAction(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/bindings/ExpectedIWebAction;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;->toExpected()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    new-instance p1, LSa/E;

    .line 21
    .line 22
    const/4 v0, 0x5

    .line 23
    invoke-direct {p1, v0}, LSa/E;-><init>(I)V

    .line 24
    .line 25
    .line 26
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method

.method public final registerActionClass(Ljava/lang/String;Loi/p;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Loi/p<",
            "-",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            "-",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;",
            "+",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "actionClass"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "factory"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/webcontainers/WebActionFactory;->Companion:Lcom/apple/mediaservices/amskit/bindings/webcontainers/WebActionFactory$Companion;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebActionRegistry;->scope:LNj/G;

    .line 14
    .line 15
    iget-object v2, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebActionRegistry;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 16
    .line 17
    invoke-virtual {v0, p2, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/webcontainers/WebActionFactory$Companion;->make(Loi/p;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;)Lcom/apple/mediaservices/amskit/bindings/webcontainers/WebActionFactory;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebActionRegistry;->internal:Lcom/apple/mediaservices/amskit/bindings/WebActionRegistry;

    .line 22
    .line 23
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/WebActionRegistry;->registerActionClass(Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/webcontainers/WebActionFactory;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final unregisterActionClass(Ljava/lang/String;)V
    .locals 3

    .line 1
    const-string v0, "actionClass"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/StringView;->Companion:Lcom/apple/mediaservices/amskit/bindings/StringView$Companion;

    .line 7
    .line 8
    new-instance v0, Lorg/bytedeco/javacpp/BytePointer;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Lorg/bytedeco/javacpp/BytePointer;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    :try_start_0
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/StringView;

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-direct {v1, v0, p1, v2}, Lcom/apple/mediaservices/amskit/bindings/StringView;-><init>(Lorg/bytedeco/javacpp/BytePointer;ILkotlin/jvm/internal/g;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 21
    .line 22
    .line 23
    :try_start_1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebActionRegistry;->internal:Lcom/apple/mediaservices/amskit/bindings/WebActionRegistry;

    .line 24
    .line 25
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/WebActionRegistry;->unregisterActionClass(Lcom/apple/mediaservices/amskit/bindings/StringView;)V

    .line 26
    .line 27
    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    .line 30
    :try_start_2
    invoke-interface {v1}, Ljava/lang/AutoCloseable;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 31
    .line 32
    .line 33
    invoke-interface {v0}, Ljava/lang/AutoCloseable;->close()V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :catchall_0
    move-exception p0

    .line 38
    :try_start_3
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 39
    :catchall_1
    move-exception p1

    .line 40
    :try_start_4
    invoke-static {v1, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 41
    .line 42
    .line 43
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 44
    :catchall_2
    move-exception p0

    .line 45
    :try_start_5
    throw p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 46
    :catchall_3
    move-exception p1

    .line 47
    invoke-static {v0, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 48
    .line 49
    .line 50
    throw p1
.end method
