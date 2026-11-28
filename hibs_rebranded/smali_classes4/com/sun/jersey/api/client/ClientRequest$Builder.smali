.class public final Lcom/sun/jersey/api/client/ClientRequest$Builder;
.super Lcom/sun/jersey/api/client/PartialRequestBuilder;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/api/client/ClientRequest;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/sun/jersey/api/client/PartialRequestBuilder<",
        "Lcom/sun/jersey/api/client/ClientRequest$Builder;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/api/client/PartialRequestBuilder;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public build(Ljava/net/URI;Ljava/lang/String;)Lcom/sun/jersey/api/client/ClientRequest;
    .locals 3

    .line 1
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/sun/jersey/api/client/PartialRequestBuilder;->entity:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/sun/jersey/api/client/PartialRequestBuilder;->metadata:Ljavax/ws/rs/core/MultivaluedMap;

    .line 6
    .line 7
    invoke-direct {v0, p1, p2, v1, v2}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;Ljava/lang/Object;Ljavax/ws/rs/core/MultivaluedMap;)V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iput-object p1, p0, Lcom/sun/jersey/api/client/PartialRequestBuilder;->entity:Ljava/lang/Object;

    .line 12
    .line 13
    iput-object p1, p0, Lcom/sun/jersey/api/client/PartialRequestBuilder;->metadata:Ljavax/ws/rs/core/MultivaluedMap;

    .line 14
    .line 15
    return-object v0
.end method
