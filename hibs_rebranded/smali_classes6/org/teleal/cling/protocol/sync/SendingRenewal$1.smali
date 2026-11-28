.class Lorg/teleal/cling/protocol/sync/SendingRenewal$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/teleal/cling/protocol/sync/SendingRenewal;->executeSync()Lorg/teleal/cling/model/message/gena/IncomingSubscribeResponseMessage;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lorg/teleal/cling/protocol/sync/SendingRenewal;


# direct methods
.method public constructor <init>(Lorg/teleal/cling/protocol/sync/SendingRenewal;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/teleal/cling/protocol/sync/SendingRenewal$1;->this$0:Lorg/teleal/cling/protocol/sync/SendingRenewal;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/protocol/sync/SendingRenewal$1;->this$0:Lorg/teleal/cling/protocol/sync/SendingRenewal;

    .line 2
    .line 3
    iget-object v0, v0, Lorg/teleal/cling/protocol/sync/SendingRenewal;->subscription:Lorg/teleal/cling/model/gena/RemoteGENASubscription;

    .line 4
    .line 5
    sget-object v1, Lorg/teleal/cling/model/gena/CancelReason;->RENEWAL_FAILED:Lorg/teleal/cling/model/gena/CancelReason;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, v1, v2}, Lorg/teleal/cling/model/gena/RemoteGENASubscription;->end(Lorg/teleal/cling/model/gena/CancelReason;Lorg/teleal/cling/model/message/UpnpResponse;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
