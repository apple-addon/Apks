.class public Lcom/microsoft/identity/common/internal/providers/keys/ClientCertificateMetadata;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private mAlias:Ljava/lang/String;

.field private mPassword:[C


# direct methods
.method public constructor <init>(Ljava/lang/String;[C)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/providers/keys/ClientCertificateMetadata;->mAlias:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/microsoft/identity/common/internal/providers/keys/ClientCertificateMetadata;->mPassword:[C

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getAlias()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/providers/keys/ClientCertificateMetadata;->mAlias:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPassword()[C
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/providers/keys/ClientCertificateMetadata;->mPassword:[C

    .line 2
    .line 3
    return-object v0
.end method
