.class public final Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/purchase/PurchaseTask;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OptionsBuilder"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u0000 @2\u00020\u0001:\u0001@B\u0019\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001f\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00082\u0008\u0010\n\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0007\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0017\u001a\u0004\u0008\u0018\u0010\u0019R(\u0010\u001f\u001a\u0004\u0018\u00010\u001a2\u0008\u0010\n\u001a\u0004\u0018\u00010\u001a8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001b\u0010\u001c\"\u0004\u0008\u001d\u0010\u001eRH\u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\u00080!0 2\u0018\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\u00080!0 8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\"\u0010#\"\u0004\u0008$\u0010%R$\u0010,\u001a\u00020\'2\u0006\u0010\n\u001a\u00020\'8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008(\u0010)\"\u0004\u0008*\u0010+R$\u0010/\u001a\u00020\'2\u0006\u0010\n\u001a\u00020\'8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008-\u0010)\"\u0004\u0008.\u0010+R$\u00105\u001a\u0002002\u0006\u0010\n\u001a\u0002008G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u00081\u00102\"\u0004\u00083\u00104R(\u00109\u001a\u0004\u0018\u00010\u00082\u0008\u0010\n\u001a\u0004\u0018\u00010\u00088G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u00086\u00107\"\u0004\u00088\u0010\u0010R$\u0010?\u001a\u00020:2\u0006\u0010\n\u001a\u00020:8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008;\u0010<\"\u0004\u0008=\u0010>\u00a8\u0006A"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;",
        "",
        "Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;",
        "internal",
        "LNj/G;",
        "handlerCoroutineScope",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;LNj/G;)V",
        "",
        "key",
        "value",
        "",
        "withBuyParam",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "buyParamsString",
        "withBuyParamsString",
        "(Ljava/lang/String;)V",
        "Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;",
        "build",
        "()Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;",
        "Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;",
        "LNj/G;",
        "getHandlerCoroutineScope$AMSKit_fullRelease",
        "()LNj/G;",
        "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "getAccount",
        "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "setAccount",
        "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)V",
        "account",
        "LFj/i;",
        "Lkotlin/Pair;",
        "getAdditionalHTTPHeaders",
        "()LFj/i;",
        "setAdditionalHTTPHeaders",
        "(LFj/i;)V",
        "additionalHTTPHeaders",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "getAdditionalMetricFields",
        "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "setAdditionalMetricFields",
        "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V",
        "additionalMetricFields",
        "getBuyParams",
        "setBuyParams",
        "buyParams",
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;",
        "getEncoding",
        "()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;",
        "setEncoding",
        "(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;)V",
        "encoding",
        "getStorefrontOverride",
        "()Ljava/lang/String;",
        "setStorefrontOverride",
        "storefrontOverride",
        "Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Type;",
        "getType",
        "()Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Type;",
        "setType",
        "(Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Type;)V",
        "type",
        "Companion",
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
.field public static final Companion:Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder$Companion;


# instance fields
.field private final handlerCoroutineScope:LNj/G;

.field private final internal:Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;->Companion:Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;LNj/G;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;

    .line 4
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;->handlerCoroutineScope:LNj/G;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;LNj/G;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;-><init>(Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;LNj/G;)V

    return-void
.end method


# virtual methods
.method public final build()Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;->build()Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;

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
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;->handlerCoroutineScope:LNj/G;

    .line 15
    .line 16
    invoke-direct {v0, v1, p0}, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;-><init>(Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;LNj/G;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public final getAccount()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;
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

.method public final getAdditionalHTTPHeaders()LFj/i;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LFj/i<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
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

.method public final getAdditionalMetricFields()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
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

.method public final getBuyParams()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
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

.method public final getEncoding()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;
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

.method public final getHandlerCoroutineScope$AMSKit_fullRelease()LNj/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;->handlerCoroutineScope:LNj/G;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStorefrontOverride()Ljava/lang/String;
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

.method public final getType()Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Type;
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

.method public final setAccount(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;->withAccount(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final setAdditionalHTTPHeaders(LFj/i;)V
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
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;->Companion:Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion;->fromSequence$AMSKit_fullRelease(LFj/i;)Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    :try_start_0
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;->withAdditionalHTTPHeaders(Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;)Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    invoke-static {p1, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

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
    move-exception v0

    .line 25
    invoke-static {p1, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    throw v0
.end method

.method public final setAdditionalMetricFields(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;->withAdditionalMetricFields(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final setBuyParams(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;->withBuyParams(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final setEncoding(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;->getValue()B

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;->withEncoding(B)Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final setStorefrontOverride(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;->withStorefrontOverride(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setType(Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Type;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Type;->getValue$AMSKit_fullRelease()B

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;->withType(B)Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final withBuyParam(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;

    .line 7
    .line 8
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;->withBuyParam(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final withBuyParamsString(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "buyParamsString"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;->internal:Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;

    .line 7
    .line 8
    sget-object v0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask;->INSTANCE:Lcom/apple/mediaservices/amskit/purchase/PurchaseTask;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask;->parseBuyParams(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-interface {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;->withBuyParams(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;

    .line 25
    .line 26
    .line 27
    return-void
.end method
