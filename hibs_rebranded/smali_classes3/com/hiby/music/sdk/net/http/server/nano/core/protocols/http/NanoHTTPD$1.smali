.class Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/net/http/server/nano/core/util/IHandler;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;-><init>(Ljava/lang/String;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/hiby/music/sdk/net/http/server/nano/core/util/IHandler<",
        "Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/IHTTPSession;",
        "Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;


# direct methods
.method public constructor <init>(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$1;->this$0:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handle(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/IHTTPSession;)Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$1;->this$0:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;

    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->serve(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/IHTTPSession;)Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic handle(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/IHTTPSession;

    invoke-virtual {p0, p1}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD$1;->handle(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/IHTTPSession;)Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/response/Response;

    move-result-object p1

    return-object p1
.end method
