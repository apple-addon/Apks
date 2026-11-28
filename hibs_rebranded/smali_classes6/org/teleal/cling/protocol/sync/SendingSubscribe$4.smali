.class Lorg/teleal/cling/protocol/sync/SendingSubscribe$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/teleal/cling/protocol/sync/SendingSubscribe;->executeSync()Lorg/teleal/cling/model/message/gena/IncomingSubscribeResponseMessage;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lorg/teleal/cling/protocol/sync/SendingSubscribe;

.field final synthetic val$responseMessage:Lorg/teleal/cling/model/message/gena/IncomingSubscribeResponseMessage;


# direct methods
.method public constructor <init>(Lorg/teleal/cling/protocol/sync/SendingSubscribe;Lorg/teleal/cling/model/message/gena/IncomingSubscribeResponseMessage;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/teleal/cling/protocol/sync/SendingSubscribe$4;->this$0:Lorg/teleal/cling/protocol/sync/SendingSubscribe;

    .line 2
    .line 3
    iput-object p2, p0, Lorg/teleal/cling/protocol/sync/SendingSubscribe$4;->val$responseMessage:Lorg/teleal/cling/model/message/gena/IncomingSubscribeResponseMessage;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/protocol/sync/SendingSubscribe$4;->this$0:Lorg/teleal/cling/protocol/sync/SendingSubscribe;

    .line 2
    .line 3
    iget-object v0, v0, Lorg/teleal/cling/protocol/sync/SendingSubscribe;->subscription:Lorg/teleal/cling/model/gena/RemoteGENASubscription;

    .line 4
    .line 5
    iget-object v1, p0, Lorg/teleal/cling/protocol/sync/SendingSubscribe$4;->val$responseMessage:Lorg/teleal/cling/model/message/gena/IncomingSubscribeResponseMessage;

    .line 6
    .line 7
    invoke-virtual {v1}, Lorg/teleal/cling/model/message/UpnpMessage;->getOperation()Lorg/teleal/cling/model/message/UpnpOperation;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Lorg/teleal/cling/model/message/UpnpResponse;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lorg/teleal/cling/model/gena/RemoteGENASubscription;->fail(Lorg/teleal/cling/model/message/UpnpResponse;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
