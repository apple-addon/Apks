.class public Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper;
.super Lcom/hierynomus/mssmb2/SMB2Packet;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hierynomus/smbj/session/PacketSignatory;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "SignedPacketWrapper"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper$SigningBuffer;
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hierynomus/smbj/session/PacketSignatory;

.field private final wrappedPacket:Lcom/hierynomus/mssmb2/SMB2Packet;


# direct methods
.method public constructor <init>(Lcom/hierynomus/smbj/session/PacketSignatory;Lcom/hierynomus/mssmb2/SMB2Packet;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper;->this$0:Lcom/hierynomus/smbj/session/PacketSignatory;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/hierynomus/mssmb2/SMB2Packet;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper;->wrappedPacket:Lcom/hierynomus/mssmb2/SMB2Packet;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getHeader()Lcom/hierynomus/mssmb2/SMB2Header;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper;->wrappedPacket:Lcom/hierynomus/mssmb2/SMB2Packet;

    invoke-virtual {v0}, Lcom/hierynomus/smb/SMBPacket;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    move-result-object v0

    check-cast v0, Lcom/hierynomus/mssmb2/SMB2Header;

    return-object v0
.end method

.method public bridge synthetic getHeader()Lcom/hierynomus/smb/SMBHeader;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper;->getHeader()Lcom/hierynomus/mssmb2/SMB2Header;

    move-result-object v0

    return-object v0
.end method

.method public getMaxPayloadSize()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper;->wrappedPacket:Lcom/hierynomus/mssmb2/SMB2Packet;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hierynomus/mssmb2/SMB2Packet;->getMaxPayloadSize()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getPacket()Lcom/hierynomus/mssmb2/SMB2Packet;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper;->wrappedPacket:Lcom/hierynomus/mssmb2/SMB2Packet;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hierynomus/mssmb2/SMB2Packet;->getPacket()Lcom/hierynomus/mssmb2/SMB2Packet;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getSequenceNumber()J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper;->wrappedPacket:Lcom/hierynomus/mssmb2/SMB2Packet;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hierynomus/mssmb2/SMB2Packet;->getSequenceNumber()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getStructureSize()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper;->wrappedPacket:Lcom/hierynomus/mssmb2/SMB2Packet;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hierynomus/mssmb2/SMB2Packet;->getStructureSize()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper;->wrappedPacket:Lcom/hierynomus/mssmb2/SMB2Packet;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hierynomus/mssmb2/SMB2Packet;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public bridge synthetic write(Lcom/hierynomus/protocol/commons/buffer/Buffer;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/hierynomus/smb/SMBBuffer;

    invoke-virtual {p0, p1}, Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper;->write(Lcom/hierynomus/smb/SMBBuffer;)V

    return-void
.end method

.method public write(Lcom/hierynomus/smb/SMBBuffer;)V
    .locals 4

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper;->wrappedPacket:Lcom/hierynomus/mssmb2/SMB2Packet;

    invoke-virtual {v0}, Lcom/hierynomus/smb/SMBPacket;->getHeader()Lcom/hierynomus/smb/SMBHeader;

    move-result-object v0

    check-cast v0, Lcom/hierynomus/mssmb2/SMB2Header;

    sget-object v1, Lcom/hierynomus/mssmb2/SMB2MessageFlag;->SMB2_FLAGS_SIGNED:Lcom/hierynomus/mssmb2/SMB2MessageFlag;

    invoke-virtual {v0, v1}, Lcom/hierynomus/mssmb2/SMB2Header;->setFlag(Lcom/hierynomus/mssmb2/SMB2MessageFlag;)V

    .line 3
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->wpos()I

    move-result v0

    .line 4
    new-instance v1, Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper$SigningBuffer;

    invoke-direct {v1, p0, p1}, Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper$SigningBuffer;-><init>(Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper;Lcom/hierynomus/smb/SMBBuffer;)V

    .line 5
    iget-object v2, p0, Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper;->wrappedPacket:Lcom/hierynomus/mssmb2/SMB2Packet;

    invoke-virtual {v2, v1}, Lcom/hierynomus/mssmb2/SMB2Packet;->write(Lcom/hierynomus/smb/SMBBuffer;)V

    .line 6
    invoke-static {v1}, Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper$SigningBuffer;->access$000(Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper$SigningBuffer;)Lcom/hierynomus/security/Mac;

    move-result-object v1

    invoke-interface {v1}, Lcom/hierynomus/security/Mac;->doFinal()[B

    move-result-object v1

    .line 7
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->array()[B

    move-result-object p1

    add-int/lit8 v0, v0, 0x30

    const/16 v2, 0x10

    const/4 v3, 0x0

    invoke-static {v1, v3, p1, v0, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V
    :try_end_0
    .catch Lcom/hierynomus/security/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    .line 8
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method
