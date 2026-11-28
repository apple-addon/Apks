.class public abstract Lcom/sun/jersey/api/client/AbstractClientRequestAdapter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/api/client/ClientRequestAdapter;


# instance fields
.field private final cra:Lcom/sun/jersey/api/client/ClientRequestAdapter;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/api/client/ClientRequestAdapter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/sun/jersey/api/client/AbstractClientRequestAdapter;->cra:Lcom/sun/jersey/api/client/ClientRequestAdapter;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getAdapter()Lcom/sun/jersey/api/client/ClientRequestAdapter;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/AbstractClientRequestAdapter;->cra:Lcom/sun/jersey/api/client/ClientRequestAdapter;

    .line 2
    .line 3
    return-object v0
.end method
