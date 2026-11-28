.class Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService$1;
.super Lorg/teleal/cling/support/connectionmanager/callback/PrepareForConnection;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService;->createConnectionWithPeer(Lorg/teleal/cling/model/ServiceReference;Lorg/teleal/cling/controlpoint/ControlPoint;Lorg/teleal/cling/model/meta/Service;Lorg/teleal/cling/support/model/ProtocolInfo;Lorg/teleal/cling/support/model/ConnectionInfo$Direction;)I
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService;

.field final synthetic val$direction:Lorg/teleal/cling/support/model/ConnectionInfo$Direction;

.field final synthetic val$failed:[Z

.field final synthetic val$localConnectionID:I

.field final synthetic val$peerService:Lorg/teleal/cling/model/meta/Service;

.field final synthetic val$protInfo:Lorg/teleal/cling/support/model/ProtocolInfo;


# direct methods
.method public constructor <init>(Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService;Lorg/teleal/cling/model/meta/Service;Lorg/teleal/cling/controlpoint/ControlPoint;Lorg/teleal/cling/support/model/ProtocolInfo;Lorg/teleal/cling/model/ServiceReference;ILorg/teleal/cling/support/model/ConnectionInfo$Direction;ILorg/teleal/cling/support/model/ProtocolInfo;Lorg/teleal/cling/model/meta/Service;Lorg/teleal/cling/support/model/ConnectionInfo$Direction;[Z)V
    .locals 8

    move-object v7, p0

    move-object v0, p1

    .line 1
    iput-object v0, v7, Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService$1;->this$0:Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService;

    move/from16 v0, p8

    iput v0, v7, Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService$1;->val$localConnectionID:I

    move-object/from16 v0, p9

    iput-object v0, v7, Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService$1;->val$protInfo:Lorg/teleal/cling/support/model/ProtocolInfo;

    move-object/from16 v0, p10

    iput-object v0, v7, Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService$1;->val$peerService:Lorg/teleal/cling/model/meta/Service;

    move-object/from16 v0, p11

    iput-object v0, v7, Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService$1;->val$direction:Lorg/teleal/cling/support/model/ConnectionInfo$Direction;

    move-object/from16 v0, p12

    iput-object v0, v7, Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService$1;->val$failed:[Z

    move-object v0, p0

    move-object v1, p2

    move-object v2, p3

    move-object v3, p4

    move-object v4, p5

    move v5, p6

    move-object v6, p7

    invoke-direct/range {v0 .. v6}, Lorg/teleal/cling/support/connectionmanager/callback/PrepareForConnection;-><init>(Lorg/teleal/cling/model/meta/Service;Lorg/teleal/cling/controlpoint/ControlPoint;Lorg/teleal/cling/support/model/ProtocolInfo;Lorg/teleal/cling/model/ServiceReference;ILorg/teleal/cling/support/model/ConnectionInfo$Direction;)V

    return-void
.end method


# virtual methods
.method public failure(Lorg/teleal/cling/model/action/ActionInvocation;Lorg/teleal/cling/model/message/UpnpResponse;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService$1;->this$0:Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService;->peerFailure(Lorg/teleal/cling/model/action/ActionInvocation;Lorg/teleal/cling/model/message/UpnpResponse;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService$1;->val$failed:[Z

    .line 7
    .line 8
    const/4 p2, 0x0

    .line 9
    const/4 p3, 0x1

    .line 10
    aput-boolean p3, p1, p2

    .line 11
    .line 12
    return-void
.end method

.method public received(Lorg/teleal/cling/model/action/ActionInvocation;III)V
    .locals 9

    .line 1
    new-instance p1, Lorg/teleal/cling/support/model/ConnectionInfo;

    .line 2
    .line 3
    iget v1, p0, Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService$1;->val$localConnectionID:I

    .line 4
    .line 5
    iget-object v4, p0, Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService$1;->val$protInfo:Lorg/teleal/cling/support/model/ProtocolInfo;

    .line 6
    .line 7
    iget-object v0, p0, Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService$1;->val$peerService:Lorg/teleal/cling/model/meta/Service;

    .line 8
    .line 9
    invoke-virtual {v0}, Lorg/teleal/cling/model/meta/Service;->getReference()Lorg/teleal/cling/model/ServiceReference;

    .line 10
    .line 11
    .line 12
    move-result-object v5

    .line 13
    iget-object v0, p0, Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService$1;->val$direction:Lorg/teleal/cling/support/model/ConnectionInfo$Direction;

    .line 14
    .line 15
    invoke-virtual {v0}, Lorg/teleal/cling/support/model/ConnectionInfo$Direction;->getOpposite()Lorg/teleal/cling/support/model/ConnectionInfo$Direction;

    .line 16
    .line 17
    .line 18
    move-result-object v7

    .line 19
    sget-object v8, Lorg/teleal/cling/support/model/ConnectionInfo$Status;->OK:Lorg/teleal/cling/support/model/ConnectionInfo$Status;

    .line 20
    .line 21
    move-object v0, p1

    .line 22
    move v2, p3

    .line 23
    move v3, p4

    .line 24
    move v6, p2

    .line 25
    invoke-direct/range {v0 .. v8}, Lorg/teleal/cling/support/model/ConnectionInfo;-><init>(IIILorg/teleal/cling/support/model/ProtocolInfo;Lorg/teleal/cling/model/ServiceReference;ILorg/teleal/cling/support/model/ConnectionInfo$Direction;Lorg/teleal/cling/support/model/ConnectionInfo$Status;)V

    .line 26
    .line 27
    .line 28
    iget-object p2, p0, Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService$1;->this$0:Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService;

    .line 29
    .line 30
    invoke-virtual {p2, p1}, Lorg/teleal/cling/support/connectionmanager/AbstractPeeringConnectionManagerService;->storeConnection(Lorg/teleal/cling/support/model/ConnectionInfo;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method
