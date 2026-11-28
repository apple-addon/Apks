.class public Lcom/microsoft/identity/common/internal/providers/keys/KeyStoreConfiguration;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final mKeyStorePassword:[C

.field private final mKeyStoreProvider:Ljava/lang/String;

.field private final mKeyStoreType:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;[C)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/providers/keys/KeyStoreConfiguration;->mKeyStoreType:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/microsoft/identity/common/internal/providers/keys/KeyStoreConfiguration;->mKeyStoreProvider:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/microsoft/identity/common/internal/providers/keys/KeyStoreConfiguration;->mKeyStorePassword:[C

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public getKeyStorePassword()[C
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/providers/keys/KeyStoreConfiguration;->mKeyStorePassword:[C

    .line 2
    .line 3
    return-object v0
.end method

.method public getKeyStoreProvider()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/providers/keys/KeyStoreConfiguration;->mKeyStoreProvider:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getKeyStoreType()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/providers/keys/KeyStoreConfiguration;->mKeyStoreType:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
