.class Lorg/teleal/cling/transport/impl/apache/StreamServerImpl$1;
.super Lorg/apache/http/impl/DefaultHttpServerConnection;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;


# direct methods
.method public constructor <init>(Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl$1;->this$0:Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;

    .line 2
    .line 3
    invoke-direct {p0}, Lorg/apache/http/impl/DefaultHttpServerConnection;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public createHttpRequestFactory()Lorg/apache/http/HttpRequestFactory;
    .locals 1

    .line 1
    new-instance v0, Lorg/teleal/cling/transport/impl/apache/UpnpHttpRequestFactory;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/teleal/cling/transport/impl/apache/UpnpHttpRequestFactory;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
