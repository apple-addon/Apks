.class public final Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OptionsBuilder"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u0000 Q2\u00020\u0001:\u0001QB\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B!\u0008\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0008\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u0004\u0010\u000cJ\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020%2\u0006\u0010J\u001a\u00020KJ\u0016\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020L2\u0006\u0010J\u001a\u00020KJ\u0016\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020M2\u0006\u0010J\u001a\u00020NJ\u0018\u0010O\u001a\u00020H2\u0006\u0010P\u001a\u00020%2\u0008\u0010\u000f\u001a\u0004\u0018\u00010%R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R(\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u00108G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0012\u0010\u0013\"\u0004\u0008\u0014\u0010\u0015R$\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00168G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0018\u0010\u0019\"\u0004\u0008\u001a\u0010\u001bR$\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00168G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001d\u0010\u0019\"\u0004\u0008\u001e\u0010\u001bR$\u0010 \u001a\u00020\u001f2\u0006\u0010\u000f\u001a\u00020\u001f8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008!\u0010\"\"\u0004\u0008#\u0010$R(\u0010&\u001a\u0004\u0018\u00010%2\u0008\u0010\u000f\u001a\u0004\u0018\u00010%8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\'\u0010(\"\u0004\u0008)\u0010*R$\u0010+\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00168G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008,\u0010\u0019\"\u0004\u0008-\u0010\u001bR$\u0010/\u001a\u00020.2\u0006\u0010\u000f\u001a\u00020.8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u00080\u00101\"\u0004\u00082\u00103R(\u00105\u001a\u0004\u0018\u0001042\u0008\u0010\u000f\u001a\u0004\u0018\u0001048G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u00086\u00107\"\u0004\u00088\u00109R$\u0010;\u001a\u00020:2\u0006\u0010\u000f\u001a\u00020:8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008<\u0010=\"\u0004\u0008>\u0010?R$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00078G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008@\u0010A\"\u0004\u0008B\u0010CR(\u0010D\u001a\u0004\u0018\u00010%2\u0008\u0010\u000f\u001a\u0004\u0018\u00010%8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008E\u0010(\"\u0004\u0008F\u0010*\u00a8\u0006R"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;",
        "",
        "nativeOptionsBuilder",
        "Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;)V",
        "url",
        "Ljava/net/URL;",
        "bag",
        "Lcom/apple/mediaservices/amskit/bag/Bag;",
        "bundleInfo",
        "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
        "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V",
        "build",
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;",
        "value",
        "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "account",
        "getAccount",
        "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "setAccount",
        "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)V",
        "",
        "alwaysAddCacheBuster",
        "getAlwaysAddCacheBuster",
        "()Z",
        "setAlwaysAddCacheBuster",
        "(Z)V",
        "alwaysSendDeviceGUID",
        "getAlwaysSendDeviceGUID",
        "setAlwaysSendDeviceGUID",
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$AnisetteType;",
        "anisetteType",
        "getAnisetteType",
        "()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$AnisetteType;",
        "setAnisetteType",
        "(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$AnisetteType;)V",
        "",
        "cachePolicyHeader",
        "getCachePolicyHeader",
        "()Ljava/lang/String;",
        "setCachePolicyHeader",
        "(Ljava/lang/String;)V",
        "ignoreFairPlay",
        "getIgnoreFairPlay",
        "setIgnoreFairPlay",
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$MescalType;",
        "mescalType",
        "getMescalType",
        "()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$MescalType;",
        "setMescalType",
        "(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$MescalType;)V",
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;",
        "fpdi",
        "getFpdi",
        "()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;",
        "setFpdi",
        "(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;)V",
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;",
        "method",
        "getMethod",
        "()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;",
        "setMethod",
        "(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;)V",
        "getUrl",
        "()Ljava/net/URL;",
        "setUrl",
        "(Ljava/net/URL;)V",
        "userAgentSuffix",
        "getUserAgentSuffix",
        "setUserAgentSuffix",
        "withBody",
        "",
        "body",
        "encoding",
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$StringEncoding;",
        "",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$MapEncoding;",
        "withHeader",
        "key",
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
.field public static final Companion:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder$Companion;


# instance fields
.field private final nativeOptionsBuilder:Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->Companion:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->nativeOptionsBuilder:Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;-><init>(Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;)V

    return-void
.end method

.method public constructor <init>(Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V
    .locals 3

    const-string v0, "url"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bag"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bundleInfo"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    .line 5
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/AMSURL;->Companion:Lcom/apple/mediaservices/amskit/bindings/AMSURL$Companion;

    invoke-virtual {p1}, Ljava/net/URL;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v2, "toString(...)"

    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Lcom/apple/mediaservices/amskit/bindings/AMSURL$Companion;->parse(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSURL;

    move-result-object p1

    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;->toExpected()Lcom/apple/mediaservices/amskit/bindings/Expected;

    move-result-object p1

    invoke-interface {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/AMSURL;

    .line 6
    check-cast p2, Lcom/apple/mediaservices/amskit/bag/BagImpl;

    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/bag/BagImpl;->getBag()Lcom/apple/mediaservices/amskit/bindings/IBag;

    move-result-object p2

    .line 7
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;->Companion:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$Companion;

    invoke-virtual {v1, p3}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$Companion;->invoke(Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;

    move-result-object p3

    .line 8
    invoke-direct {v0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;-><init>(Lcom/apple/mediaservices/amskit/bindings/AMSURL;Lcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)V

    .line 9
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;-><init>(Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;)V

    return-void
.end method


# virtual methods
.method public final build()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->nativeOptionsBuilder:Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;->build()Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Options;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "build(...)"

    .line 10
    .line 11
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;-><init>(Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Options;)V

    .line 15
    .line 16
    .line 17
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

.method public final getAlwaysAddCacheBuster()Z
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

.method public final getAlwaysSendDeviceGUID()Z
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

.method public final getAnisetteType()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$AnisetteType;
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

.method public final getCachePolicyHeader()Ljava/lang/String;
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

.method public final getFpdi()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;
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

.method public final getIgnoreFairPlay()Z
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

.method public final getMescalType()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$MescalType;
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

.method public final getMethod()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;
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

.method public final getUrl()Ljava/net/URL;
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

.method public final setAccount(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->nativeOptionsBuilder:Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;->withAccount(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->nativeOptionsBuilder:Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    .line 14
    .line 15
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings;->setAccountToNull(Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final setAlwaysAddCacheBuster(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->nativeOptionsBuilder:Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;->withAlwaysAddCacheBuster(Z)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setAlwaysSendDeviceGUID(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->nativeOptionsBuilder:Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;->withAlwaysSendDeviceGUID(Z)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setAnisetteType(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$AnisetteType;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->nativeOptionsBuilder:Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$AnisetteType;->getValue$AMSKit_fullRelease()B

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;->withAnisetteType(I)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final setCachePolicyHeader(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->nativeOptionsBuilder:Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;->withCachePolicyHeader(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setFpdi(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->nativeOptionsBuilder:Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    .line 4
    .line 5
    new-instance p1, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$Optional;

    .line 6
    .line 7
    invoke-direct {p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$Optional;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;->withFairPlayProviderIdentity(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$Optional;)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;->getBuyParams()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 15
    .line 16
    .line 17
    new-instance p1, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 18
    .line 19
    invoke-direct {p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;-><init>()V

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->nativeOptionsBuilder:Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;->withFairPlayProviderIdentity(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final setIgnoreFairPlay(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->nativeOptionsBuilder:Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;->withIgnoreFairPlay(Z)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setMescalType(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$MescalType;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->nativeOptionsBuilder:Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$MescalType;->getValue$AMSKit_fullRelease()B

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;->withMescalType(I)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final setMethod(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->nativeOptionsBuilder:Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;->getValue$AMSKit_fullRelease()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;->withMethod(I)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final setUrl(Ljava/net/URL;)V
    .locals 2

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/AMSURL;->Companion:Lcom/apple/mediaservices/amskit/bindings/AMSURL$Companion;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const-string v1, "toString(...)"

    .line 13
    .line 14
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/AMSURL$Companion;->parse(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSURL;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;->toExpected()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-interface {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/AMSURL;

    .line 30
    .line 31
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->nativeOptionsBuilder:Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    .line 32
    .line 33
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;->withURL(Lcom/apple/mediaservices/amskit/bindings/AMSURL;)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final setUserAgentSuffix(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->nativeOptionsBuilder:Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;->withUserAgentSuffix(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final withBody(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$MapEncoding;)V
    .locals 1

    const-string v0, "body"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "encoding"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->nativeOptionsBuilder:Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;-><init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V

    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;

    move-result-object p1

    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;

    move-result-object p2

    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;->getValue()B

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;->withBody(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;B)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    return-void
.end method

.method public final withBody(Ljava/lang/String;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$StringEncoding;)V
    .locals 2

    const-string v0, "body"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "encoding"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->nativeOptionsBuilder:Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    sget-object v1, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;->Companion:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl$Companion;

    invoke-virtual {v1, p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl$Companion;->fromString(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;

    move-result-object p1

    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;

    move-result-object v1

    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;->getValue()B

    move-result v1

    invoke-virtual {v0, p1, v1}, Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;->withBody(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;B)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    .line 2
    instance-of p1, p2, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;

    if-eqz p1, :cond_0

    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->nativeOptionsBuilder:Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    check-cast p2, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;

    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;->getContentType()Ljava/lang/String;

    move-result-object p1

    const-string p2, "Content-Type"

    invoke-virtual {p0, p2, p1}, Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;->withHeader(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    :cond_0
    return-void
.end method

.method public final withBody([BLcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$StringEncoding;)V
    .locals 3

    const-string v0, "body"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "encoding"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->nativeOptionsBuilder:Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    .line 5
    sget-object v1, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;->Companion:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl$Companion;

    array-length v2, p1

    invoke-virtual {v1, p1, v2}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl$Companion;->fromDataBuffer([BI)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;

    move-result-object p1

    .line 6
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;

    move-result-object v1

    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;->getValue()B

    move-result v1

    .line 7
    invoke-virtual {v0, p1, v1}, Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;->withBody(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;B)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    .line 8
    instance-of p1, p2, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;

    if-eqz p1, :cond_0

    .line 9
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->nativeOptionsBuilder:Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    check-cast p2, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;

    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;->getContentType()Ljava/lang/String;

    move-result-object p1

    const-string p2, "Content-Type"

    invoke-virtual {p0, p2, p1}, Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;->withHeader(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    :cond_0
    return-void
.end method

.method public final withHeader(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->nativeOptionsBuilder:Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    .line 7
    .line 8
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;->withHeader(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;

    .line 9
    .line 10
    .line 11
    return-void
.end method
