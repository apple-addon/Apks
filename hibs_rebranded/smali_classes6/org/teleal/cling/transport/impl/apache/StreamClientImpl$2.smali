.class Lorg/teleal/cling/transport/impl/apache/StreamClientImpl$2;
.super Lorg/apache/http/client/methods/HttpGet;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->createHttpRequest(Lorg/teleal/cling/model/message/UpnpMessage;Lorg/teleal/cling/model/message/UpnpRequest;)Lorg/apache/http/client/methods/HttpUriRequest;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;


# direct methods
.method public constructor <init>(Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;Ljava/net/URI;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl$2;->this$0:Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lorg/apache/http/client/methods/HttpGet;-><init>(Ljava/net/URI;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getMethod()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lorg/teleal/cling/model/message/UpnpRequest$Method;->UNSUBSCRIBE:Lorg/teleal/cling/model/message/UpnpRequest$Method;

    .line 2
    .line 3
    invoke-virtual {v0}, Lorg/teleal/cling/model/message/UpnpRequest$Method;->getHttpName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
