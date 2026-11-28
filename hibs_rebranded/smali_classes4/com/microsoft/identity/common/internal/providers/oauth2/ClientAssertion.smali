.class public abstract Lcom/microsoft/identity/common/internal/providers/oauth2/ClientAssertion;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final DEFAULT_CLIENT_ASSERTION_TYPE:Ljava/lang/String; = "urn:ietf:params:oauth:client-assertion-type:jwt-bearer"


# instance fields
.field private mClientAssertion:Ljava/lang/String;

.field private mClientAssertionType:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "urn:ietf:params:oauth:client-assertion-type:jwt-bearer"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/microsoft/identity/common/internal/providers/oauth2/ClientAssertion;->mClientAssertionType:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getClientAssertion()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/providers/oauth2/ClientAssertion;->mClientAssertion:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getClientAssertionType()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/providers/oauth2/ClientAssertion;->mClientAssertionType:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setClientAssertion(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/providers/oauth2/ClientAssertion;->mClientAssertion:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setClientAssertionType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/providers/oauth2/ClientAssertion;->mClientAssertionType:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
