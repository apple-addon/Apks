.class final Lcom/sun/jersey/api/client/filter/LoggingFilter$Adapter;
.super Lcom/sun/jersey/api/client/AbstractClientRequestAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/api/client/filter/LoggingFilter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "Adapter"
.end annotation


# instance fields
.field private final b:Ljava/lang/StringBuilder;

.field final synthetic this$0:Lcom/sun/jersey/api/client/filter/LoggingFilter;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/api/client/filter/LoggingFilter;Lcom/sun/jersey/api/client/ClientRequestAdapter;Ljava/lang/StringBuilder;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/api/client/filter/LoggingFilter$Adapter;->this$0:Lcom/sun/jersey/api/client/filter/LoggingFilter;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/sun/jersey/api/client/AbstractClientRequestAdapter;-><init>(Lcom/sun/jersey/api/client/ClientRequestAdapter;)V

    .line 4
    .line 5
    .line 6
    iput-object p3, p0, Lcom/sun/jersey/api/client/filter/LoggingFilter$Adapter;->b:Ljava/lang/StringBuilder;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public adapt(Lcom/sun/jersey/api/client/ClientRequest;Ljava/io/OutputStream;)Ljava/io/OutputStream;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/sun/jersey/api/client/filter/LoggingFilter$LoggingOutputStream;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/sun/jersey/api/client/filter/LoggingFilter$Adapter;->this$0:Lcom/sun/jersey/api/client/filter/LoggingFilter;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AbstractClientRequestAdapter;->getAdapter()Lcom/sun/jersey/api/client/ClientRequestAdapter;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-interface {v2, p1, p2}, Lcom/sun/jersey/api/client/ClientRequestAdapter;->adapt(Lcom/sun/jersey/api/client/ClientRequest;Ljava/io/OutputStream;)Ljava/io/OutputStream;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object p2, p0, Lcom/sun/jersey/api/client/filter/LoggingFilter$Adapter;->b:Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v0, v1, p1, p2}, Lcom/sun/jersey/api/client/filter/LoggingFilter$LoggingOutputStream;-><init>(Lcom/sun/jersey/api/client/filter/LoggingFilter;Ljava/io/OutputStream;Ljava/lang/StringBuilder;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method
