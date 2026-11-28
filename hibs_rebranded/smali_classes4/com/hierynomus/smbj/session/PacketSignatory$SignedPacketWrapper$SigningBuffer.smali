.class Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper$SigningBuffer;
.super Lcom/hierynomus/smb/SMBBuffer;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "SigningBuffer"
.end annotation


# instance fields
.field private final mac:Lcom/hierynomus/security/Mac;

.field final synthetic this$1:Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper;

.field private wrappedBuffer:Lcom/hierynomus/smb/SMBBuffer;


# direct methods
.method public constructor <init>(Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper;Lcom/hierynomus/smb/SMBBuffer;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/security/SecurityException;
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper$SigningBuffer;->this$1:Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/hierynomus/smb/SMBBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper$SigningBuffer;->wrappedBuffer:Lcom/hierynomus/smb/SMBBuffer;

    .line 7
    .line 8
    iget-object p2, p1, Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper;->this$0:Lcom/hierynomus/smbj/session/PacketSignatory;

    .line 9
    .line 10
    invoke-static {p2}, Lcom/hierynomus/smbj/session/PacketSignatory;->access$100(Lcom/hierynomus/smbj/session/PacketSignatory;)[B

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    iget-object v0, p1, Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper;->this$0:Lcom/hierynomus/smbj/session/PacketSignatory;

    .line 15
    .line 16
    invoke-static {v0}, Lcom/hierynomus/smbj/session/PacketSignatory;->access$200(Lcom/hierynomus/smbj/session/PacketSignatory;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object p1, p1, Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper;->this$0:Lcom/hierynomus/smbj/session/PacketSignatory;

    .line 21
    .line 22
    invoke-static {p1}, Lcom/hierynomus/smbj/session/PacketSignatory;->access$300(Lcom/hierynomus/smbj/session/PacketSignatory;)Lcom/hierynomus/security/SecurityProvider;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {p2, v0, p1}, Lcom/hierynomus/smbj/session/PacketSignatory;->access$400([BLjava/lang/String;Lcom/hierynomus/security/SecurityProvider;)Lcom/hierynomus/security/Mac;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper$SigningBuffer;->mac:Lcom/hierynomus/security/Mac;

    .line 31
    .line 32
    return-void
.end method

.method public static synthetic access$000(Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper$SigningBuffer;)Lcom/hierynomus/security/Mac;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper$SigningBuffer;->mac:Lcom/hierynomus/security/Mac;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public putBuffer(Lcom/hierynomus/protocol/commons/buffer/Buffer;)Lcom/hierynomus/protocol/commons/buffer/Buffer;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hierynomus/protocol/commons/buffer/Buffer<",
            "+",
            "Lcom/hierynomus/protocol/commons/buffer/Buffer<",
            "*>;>;)",
            "Lcom/hierynomus/protocol/commons/buffer/Buffer<",
            "Lcom/hierynomus/smb/SMBBuffer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper$SigningBuffer;->mac:Lcom/hierynomus/security/Mac;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->array()[B

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->rpos()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->available()I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    invoke-interface {v0, v1, v2, v3}, Lcom/hierynomus/security/Mac;->update([BII)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper$SigningBuffer;->wrappedBuffer:Lcom/hierynomus/smb/SMBBuffer;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putBuffer(Lcom/hierynomus/protocol/commons/buffer/Buffer;)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public putByte(B)Lcom/hierynomus/protocol/commons/buffer/Buffer;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(B)",
            "Lcom/hierynomus/protocol/commons/buffer/Buffer<",
            "Lcom/hierynomus/smb/SMBBuffer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper$SigningBuffer;->mac:Lcom/hierynomus/security/Mac;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/hierynomus/security/Mac;->update(B)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper$SigningBuffer;->wrappedBuffer:Lcom/hierynomus/smb/SMBBuffer;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putByte(B)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public putRawBytes([BII)Lcom/hierynomus/protocol/commons/buffer/Buffer;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([BII)",
            "Lcom/hierynomus/protocol/commons/buffer/Buffer<",
            "Lcom/hierynomus/smb/SMBBuffer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper$SigningBuffer;->mac:Lcom/hierynomus/security/Mac;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2, p3}, Lcom/hierynomus/security/Mac;->update([BII)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/hierynomus/smbj/session/PacketSignatory$SignedPacketWrapper$SigningBuffer;->wrappedBuffer:Lcom/hierynomus/smb/SMBBuffer;

    .line 7
    .line 8
    invoke-virtual {v0, p1, p2, p3}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putRawBytes([BII)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 9
    .line 10
    .line 11
    return-object p0
.end method
