.class Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService$2;
.super Lorg/teleal/cling/support/connectionmanager/callback/ConnectionComplete;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService;->closeConnectionWithPeer(Lorg/teleal/cling/controlpoint/ControlPoint;Lorg/teleal/cling/model/meta/Service;Lorg/teleal/cling/support/model/ConnectionInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService;

.field final synthetic val$connectionInfo:Lorg/teleal/cling/support/model/ConnectionInfo;


# direct methods
.method public constructor <init>(Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService;Lorg/teleal/cling/model/meta/Service;Lorg/teleal/cling/controlpoint/ControlPoint;ILorg/teleal/cling/support/model/ConnectionInfo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService$2;->this$0:Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService;

    .line 2
    .line 3
    iput-object p5, p0, Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService$2;->val$connectionInfo:Lorg/teleal/cling/support/model/ConnectionInfo;

    .line 4
    .line 5
    invoke-direct {p0, p2, p3, p4}, Lorg/teleal/cling/support/connectionmanager/callback/ConnectionComplete;-><init>(Lorg/teleal/cling/model/meta/Service;Lorg/teleal/cling/controlpoint/ControlPoint;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public failure(Lorg/teleal/cling/model/action/ActionInvocation;Lorg/teleal/cling/model/message/UpnpResponse;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService$2;->this$0:Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService;->peerFailure(Lorg/teleal/cling/model/action/ActionInvocation;Lorg/teleal/cling/model/message/UpnpResponse;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public success(Lorg/teleal/cling/model/action/ActionInvocation;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService$2;->this$0:Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService;

    .line 2
    .line 3
    iget-object v0, p0, Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService$2;->val$connectionInfo:Lorg/teleal/cling/support/model/ConnectionInfo;

    .line 4
    .line 5
    invoke-virtual {v0}, Lorg/teleal/cling/support/model/ConnectionInfo;->getConnectionID()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p1, v0}, Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService;->removeConnection(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
