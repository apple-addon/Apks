.class public Lcom/microsoft/identity/common/internal/authscheme/PopAuthenticationSchemeInternal;
.super Lcom/microsoft/identity/common/internal/authscheme/TokenAuthenticationScheme;
.source "SourceFile"

# interfaces
.implements Lcom/microsoft/identity/common/internal/authscheme/IPoPAuthenticationSchemeParams;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/microsoft/identity/common/internal/authscheme/PopAuthenticationSchemeInternal$SerializedNames;
    }
.end annotation


# static fields
.field public static final SCHEME_POP:Ljava/lang/String; = "PoP"

.field private static final serialVersionUID:J = 0xaf0ef4a5366b9e6L


# instance fields
.field private transient mClockSkewManager:Lcom/microsoft/identity/common/internal/util/IClockSkewManager;

.field private mHttpMethod:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "http_method"
    .end annotation
.end field

.field private mNonce:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "nonce"
    .end annotation
.end field

.field private mUrl:Ljava/net/URL;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "url"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const-string v0, "PoP"

    invoke-direct {p0, v0}, Lcom/microsoft/identity/common/internal/authscheme/TokenAuthenticationScheme;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lcom/microsoft/identity/common/internal/util/IClockSkewManager;Ljava/lang/String;Ljava/net/URL;Ljava/lang/String;)V
    .locals 1
    .param p1    # Lcom/microsoft/identity/common/internal/util/IClockSkewManager;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p3    # Ljava/net/URL;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 2
    const-string v0, "PoP"

    invoke-direct {p0, v0}, Lcom/microsoft/identity/common/internal/authscheme/TokenAuthenticationScheme;-><init>(Ljava/lang/String;)V

    .line 3
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/authscheme/PopAuthenticationSchemeInternal;->mClockSkewManager:Lcom/microsoft/identity/common/internal/util/IClockSkewManager;

    .line 4
    iput-object p2, p0, Lcom/microsoft/identity/common/internal/authscheme/PopAuthenticationSchemeInternal;->mHttpMethod:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Lcom/microsoft/identity/common/internal/authscheme/PopAuthenticationSchemeInternal;->mUrl:Ljava/net/URL;

    .line 6
    iput-object p4, p0, Lcom/microsoft/identity/common/internal/authscheme/PopAuthenticationSchemeInternal;->mNonce:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public getAccessTokenForScheme(Ljava/lang/String;)Ljava/lang/String;
    .locals 9
    .param p1    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/microsoft/identity/common/exception/ClientException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/authscheme/PopAuthenticationSchemeInternal;->mClockSkewManager:Lcom/microsoft/identity/common/internal/util/IClockSkewManager;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/microsoft/identity/common/internal/util/IClockSkewManager;->getAdjustedReferenceTime()Ljava/util/Date;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/util/Date;->getTime()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    invoke-static {}, Lcom/microsoft/identity/common/internal/platform/Device;->getDevicePoPManagerInstance()Lcom/microsoft/identity/common/internal/platform/IDevicePopManager;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {p0}, Lcom/microsoft/identity/common/internal/authscheme/PopAuthenticationSchemeInternal;->getHttpMethod()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    const-wide/16 v4, 0x3e8

    .line 20
    .line 21
    div-long v4, v0, v4

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/microsoft/identity/common/internal/authscheme/PopAuthenticationSchemeInternal;->getUrl()Ljava/net/URL;

    .line 24
    .line 25
    .line 26
    move-result-object v6

    .line 27
    invoke-virtual {p0}, Lcom/microsoft/identity/common/internal/authscheme/PopAuthenticationSchemeInternal;->getNonce()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v8

    .line 31
    move-object v7, p1

    .line 32
    invoke-interface/range {v2 .. v8}, Lcom/microsoft/identity/common/internal/platform/IDevicePopManager;->mintSignedAccessToken(Ljava/lang/String;JLjava/net/URL;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method

.method public getHttpMethod()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/authscheme/PopAuthenticationSchemeInternal;->mHttpMethod:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getNonce()Ljava/lang/String;
    .locals 1
    .annotation build Lf/Q;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/authscheme/PopAuthenticationSchemeInternal;->mNonce:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUrl()Ljava/net/URL;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/authscheme/PopAuthenticationSchemeInternal;->mUrl:Ljava/net/URL;

    .line 2
    .line 3
    return-object v0
.end method

.method public setClockSkewManager(Lcom/microsoft/identity/common/internal/util/IClockSkewManager;)V
    .locals 0
    .param p1    # Lcom/microsoft/identity/common/internal/util/IClockSkewManager;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/authscheme/PopAuthenticationSchemeInternal;->mClockSkewManager:Lcom/microsoft/identity/common/internal/util/IClockSkewManager;

    .line 2
    .line 3
    return-void
.end method
