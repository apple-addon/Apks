.class public abstract Lcom/hierynomus/smb/SMBPacketData;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hierynomus/protocol/PacketData;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<H::",
        "Lcom/hierynomus/smb/SMBHeader;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/hierynomus/protocol/PacketData<",
        "Lcom/hierynomus/smb/SMBBuffer;",
        ">;"
    }
.end annotation


# instance fields
.field protected dataBuffer:Lcom/hierynomus/smb/SMBBuffer;

.field private header:Lcom/hierynomus/smb/SMBHeader;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TH;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/hierynomus/smb/SMBHeader;[B)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TH;[B)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/commons/buffer/Buffer$BufferException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/hierynomus/smb/SMBPacketData;->header:Lcom/hierynomus/smb/SMBHeader;

    .line 5
    .line 6
    new-instance p1, Lcom/hierynomus/smb/SMBBuffer;

    .line 7
    .line 8
    invoke-direct {p1, p2}, Lcom/hierynomus/smb/SMBBuffer;-><init>([B)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/hierynomus/smb/SMBPacketData;->dataBuffer:Lcom/hierynomus/smb/SMBBuffer;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/hierynomus/smb/SMBPacketData;->readHeader()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public bridge synthetic getDataBuffer()Lcom/hierynomus/protocol/commons/buffer/Buffer;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/hierynomus/smb/SMBPacketData;->getDataBuffer()Lcom/hierynomus/smb/SMBBuffer;

    move-result-object v0

    return-object v0
.end method

.method public getDataBuffer()Lcom/hierynomus/smb/SMBBuffer;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/hierynomus/smb/SMBPacketData;->dataBuffer:Lcom/hierynomus/smb/SMBBuffer;

    return-object v0
.end method

.method public getHeader()Lcom/hierynomus/smb/SMBHeader;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TH;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smb/SMBPacketData;->header:Lcom/hierynomus/smb/SMBHeader;

    .line 2
    .line 3
    return-object v0
.end method

.method public readHeader()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/commons/buffer/Buffer$BufferException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smb/SMBPacketData;->header:Lcom/hierynomus/smb/SMBHeader;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hierynomus/smb/SMBPacketData;->dataBuffer:Lcom/hierynomus/smb/SMBBuffer;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lcom/hierynomus/smb/SMBHeader;->readFrom(Lcom/hierynomus/protocol/commons/buffer/Buffer;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
