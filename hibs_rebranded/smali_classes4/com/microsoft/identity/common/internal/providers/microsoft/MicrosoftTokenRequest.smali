.class public Lcom/microsoft/identity/common/internal/providers/microsoft/MicrosoftTokenRequest;
.super Lcom/microsoft/identity/common/internal/providers/oauth2/TokenRequest;
.source "SourceFile"


# static fields
.field public static final CLAIMS:Ljava/lang/String; = "claims"

.field public static final CLIENT_APP_NAME:Ljava/lang/String; = "x-app-name"

.field public static final CLIENT_APP_VERSION:Ljava/lang/String; = "x-app-ver"

.field public static final CLIENT_INFO:Ljava/lang/String; = "client_info"

.field public static final CODE_VERIFIER:Ljava/lang/String; = "code_verifier"

.field public static final CORRELATION_ID:Ljava/lang/String; = "client-request-id"

.field public static final ID_TOKEN_VERSION:Ljava/lang/String; = "itver"

.field public static final INSTANCE_AWARE:Ljava/lang/String; = "instance_aware"

.field public static final MAM_VERSION:Ljava/lang/String; = "mamver"


# instance fields
.field private transient mBrokerVersion:Ljava/lang/String;

.field private mClaims:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "claims"
    .end annotation
.end field

.field private mClientAppName:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "x-app-name"
    .end annotation
.end field

.field private mClientAppVersion:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "x-app-ver"
    .end annotation
.end field

.field private mClientInfoEnabled:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "client_info"
    .end annotation
.end field

.field private mCodeVerifier:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "code_verifier"
    .end annotation
.end field

.field private mCorrelationId:Ljava/util/UUID;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "client-request-id"
    .end annotation
.end field

.field private mIdTokenVersion:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "itver"
    .end annotation
.end field

.field private mInstanceAware:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "instance_aware"
    .end annotation
.end field

.field private mMamVersion:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "mamver"
    .end annotation
.end field

.field private mTokenScope:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/microsoft/identity/common/internal/providers/oauth2/TokenRequest;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "1"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/microsoft/identity/common/internal/providers/microsoft/MicrosoftTokenRequest;->mClientInfoEnabled:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getBrokerVersion()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/providers/microsoft/MicrosoftTokenRequest;->mBrokerVersion:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getClaims()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/providers/microsoft/MicrosoftTokenRequest;->mClaims:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getClientAppName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/providers/microsoft/MicrosoftTokenRequest;->mClientAppName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getClientAppVersion()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/providers/microsoft/MicrosoftTokenRequest;->mClientAppVersion:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getClientInfoEnabled()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/providers/microsoft/MicrosoftTokenRequest;->mClientInfoEnabled:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCodeVerifier()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/providers/microsoft/MicrosoftTokenRequest;->mCodeVerifier:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCorrelationId()Ljava/util/UUID;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/providers/microsoft/MicrosoftTokenRequest;->mCorrelationId:Ljava/util/UUID;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIdTokenVersion()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/providers/microsoft/MicrosoftTokenRequest;->mIdTokenVersion:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getInstanceAware()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/providers/microsoft/MicrosoftTokenRequest;->mInstanceAware:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMamVersion()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/providers/microsoft/MicrosoftTokenRequest;->mMamVersion:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTokenScope()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/providers/microsoft/MicrosoftTokenRequest;->mTokenScope:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setBrokerVersion(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/providers/microsoft/MicrosoftTokenRequest;->mBrokerVersion:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setClaims(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/providers/microsoft/MicrosoftTokenRequest;->mClaims:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setClientAppName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/providers/microsoft/MicrosoftTokenRequest;->mClientAppName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setClientAppVersion(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/providers/microsoft/MicrosoftTokenRequest;->mClientAppVersion:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCodeVerifier(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/providers/microsoft/MicrosoftTokenRequest;->mCodeVerifier:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCorrelationId(Ljava/util/UUID;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/providers/microsoft/MicrosoftTokenRequest;->mCorrelationId:Ljava/util/UUID;

    .line 2
    .line 3
    return-void
.end method

.method public setIdTokenVersion(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/providers/microsoft/MicrosoftTokenRequest;->mIdTokenVersion:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setInstanceAware(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/providers/microsoft/MicrosoftTokenRequest;->mInstanceAware:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setMamversion(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/providers/microsoft/MicrosoftTokenRequest;->mMamVersion:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTokenScope(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/providers/microsoft/MicrosoftTokenRequest;->mTokenScope:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
