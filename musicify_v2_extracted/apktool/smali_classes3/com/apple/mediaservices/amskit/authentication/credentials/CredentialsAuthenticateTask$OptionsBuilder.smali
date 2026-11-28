.class public final Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OptionsBuilder"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0018\u00002\u00020\u0001B\u0011\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B!\u0008\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0004\u0010\u000cJ\r\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\'\u0010\u0018\u001a\u00020\u00122\u0018\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00160\u0015\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\nH\u0007\u00a2\u0006\u0004\u0008\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u001d\u001a\u0004\u0008\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008!\u0010\"R$\u0010(\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020#8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008$\u0010%\"\u0004\u0008&\u0010\'R$\u0010.\u001a\u00020)2\u0006\u0010\u0011\u001a\u00020)8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008*\u0010+\"\u0004\u0008,\u0010-R$\u00102\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008/\u00100\"\u0004\u00081\u0010\u001cR$\u00105\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020#8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u00083\u0010%\"\u0004\u00084\u0010\'R$\u0010;\u001a\u0002062\u0006\u0010\u0011\u001a\u0002068G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u00087\u00108\"\u0004\u00089\u0010:R$\u0010A\u001a\u00020<2\u0006\u0010\u0011\u001a\u00020<8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008=\u0010>\"\u0004\u0008?\u0010@R(\u0010D\u001a\u0004\u0018\u00010\n2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008B\u00100\"\u0004\u0008C\u0010\u001cR(\u0010G\u001a\u0004\u0018\u00010\n2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008E\u00100\"\u0004\u0008F\u0010\u001c\u00a8\u0006H"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;",
        "",
        "Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;",
        "internal",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;)V",
        "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;",
        "idMSBagService",
        "Lcom/apple/mediaservices/amskit/bag/BagService;",
        "bagService",
        "",
        "debugReason",
        "(Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/bag/BagService;Ljava/lang/String;)V",
        "Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;",
        "build",
        "()Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;",
        "key",
        "value",
        "",
        "withAdditionalHTTPHeader",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "LFj/i;",
        "Lkotlin/Pair;",
        "headers",
        "withAdditionalHTTPHeaders",
        "(LFj/i;)V",
        "a",
        "withAOverride",
        "(Ljava/lang/String;)V",
        "Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;",
        "LNj/G;",
        "handlerCoroutineScope",
        "LNj/G;",
        "",
        "getCanMakeAccountActive",
        "()Z",
        "setCanMakeAccountActive",
        "(Z)V",
        "canMakeAccountActive",
        "Lcom/apple/mediaservices/amskit/authentication/AccountCredential;",
        "getCredential",
        "()Lcom/apple/mediaservices/amskit/authentication/AccountCredential;",
        "setCredential",
        "(Lcom/apple/mediaservices/amskit/authentication/AccountCredential;)V",
        "credential",
        "getUserName",
        "()Ljava/lang/String;",
        "setUserName",
        "userName",
        "getIgnoreAccountConversion",
        "setIgnoreAccountConversion",
        "ignoreAccountConversion",
        "Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;",
        "getHandler",
        "()Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;",
        "setHandler",
        "(Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;)V",
        "handler",
        "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;",
        "getType",
        "()Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;",
        "setType",
        "(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;)V",
        "type",
        "getUserAgent",
        "setUserAgent",
        "userAgent",
        "getUserAgentSuffix",
        "setUserAgentSuffix",
        "userAgentSuffix",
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
.field private final handlerCoroutineScope:LNj/G;

.field private final internal:Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;)V
    .locals 2

    const-string v0, "internal"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;

    .line 2
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 3
    sget-object p1, LXj/b;->b:LXj/b;

    .line 4
    new-instance v0, LNj/F;

    const-string v1, "CredentialsAuthenticateTask"

    invoke-direct {v0, v1}, LNj/F;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Lei/a;->plus(Lei/e;)Lei/e;

    move-result-object p1

    invoke-static {p1}, LNj/H;->a(Lei/e;)LUj/d;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;->handlerCoroutineScope:LNj/G;

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/bag/BagService;Ljava/lang/String;)V
    .locals 1

    const-string v0, "idMSBagService"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bagService"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "debugReason"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;

    .line 6
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/idms/IdMSBagService;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;

    move-result-object p1

    .line 7
    check-cast p2, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;

    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;->getBag()Lcom/apple/mediaservices/amskit/bindings/BagService;

    move-result-object p2

    .line 8
    invoke-direct {v0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;-><init>(Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;Lcom/apple/mediaservices/amskit/bindings/BagService;Ljava/lang/String;)V

    .line 9
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;-><init>(Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;)V

    return-void
.end method


# virtual methods
.method public final build()Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;->build()Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptions;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "build(...)"

    .line 10
    .line 11
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;->handlerCoroutineScope:LNj/G;

    .line 15
    .line 16
    invoke-direct {v0, v1, p0}, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;-><init>(Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptions;LNj/G;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public final getCanMakeAccountActive()Z
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getCredential()Lcom/apple/mediaservices/amskit/authentication/AccountCredential;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getHandler()Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getIgnoreAccountConversion()Z
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getType()Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getUserAgent()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getUserAgentSuffix()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getUserName()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final setCanMakeAccountActive(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;->withCanMakeAccountActive(Z)Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setCredential(Lcom/apple/mediaservices/amskit/authentication/AccountCredential;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/authentication/AccountCredential;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/AccountCredential;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;->withCredential(Lcom/apple/mediaservices/amskit/bindings/AccountCredential;)Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final setHandler(Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;)V
    .locals 2

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;->handlerCoroutineScope:LNj/G;

    .line 9
    .line 10
    invoke-direct {v0, v1, p1}, Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor;-><init>(LNj/G;Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;)V

    .line 11
    .line 12
    .line 13
    :try_start_0
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;->withHandler(Lcom/apple/mediaservices/amskit/authentication/IInterruptHandlerAdaptor;)Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    .line 17
    .line 18
    invoke-interface {v0}, Ljava/lang/AutoCloseable;->close()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :catchall_0
    move-exception p0

    .line 23
    :try_start_1
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 24
    :catchall_1
    move-exception p1

    .line 25
    invoke-static {v0, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    throw p1
.end method

.method public final setIgnoreAccountConversion(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;->withIgnoreAccountConversion(Z)Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setType(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;->getValue$AMSKit_fullRelease()B

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;->withType(B)Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final setUserAgent(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;->withUserAgent(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setUserAgentSuffix(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;->withUserAgentSuffix(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setUserName(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;->withUserName(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final withAOverride(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "a"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;->withAOverride(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final withAdditionalHTTPHeader(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "value"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;

    .line 12
    .line 13
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;->withAdditionalHTTPHeader(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final withAdditionalHTTPHeaders(LFj/i;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LFj/i<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "headers"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;

    .line 7
    .line 8
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;->Companion:Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion;->fromSequence$AMSKit_fullRelease(LFj/i;)Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;->withAdditionalHTTPHeaders(Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;)Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;

    .line 15
    .line 16
    .line 17
    return-void
.end method
