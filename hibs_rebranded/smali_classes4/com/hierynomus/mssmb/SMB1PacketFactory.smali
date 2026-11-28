.class public Lcom/hierynomus/mssmb/SMB1PacketFactory;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hierynomus/protocol/transport/PacketFactory;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/hierynomus/protocol/transport/PacketFactory<",
        "Lcom/hierynomus/mssmb/SMB1PacketData;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public canHandle([B)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    aget-byte v1, p1, v0

    .line 3
    .line 4
    const/4 v2, -0x1

    .line 5
    if-ne v1, v2, :cond_0

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    aget-byte v2, p1, v1

    .line 9
    .line 10
    const/16 v3, 0x53

    .line 11
    .line 12
    if-ne v2, v3, :cond_0

    .line 13
    .line 14
    const/4 v2, 0x2

    .line 15
    aget-byte v2, p1, v2

    .line 16
    .line 17
    const/16 v3, 0x4d

    .line 18
    .line 19
    if-ne v2, v3, :cond_0

    .line 20
    .line 21
    const/4 v2, 0x3

    .line 22
    aget-byte p1, p1, v2

    .line 23
    .line 24
    const/16 v2, 0x42

    .line 25
    .line 26
    if-ne p1, v2, :cond_0

    .line 27
    .line 28
    const/4 v0, 0x1

    .line 29
    :cond_0
    return v0
.end method

.method public read([B)Lcom/hierynomus/mssmb/SMB1PacketData;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/commons/buffer/Buffer$BufferException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    new-instance p1, Lcom/hierynomus/mssmb/SMB1NotSupportedException;

    invoke-direct {p1}, Lcom/hierynomus/mssmb/SMB1NotSupportedException;-><init>()V

    throw p1
.end method

.method public bridge synthetic read([B)Lcom/hierynomus/protocol/PacketData;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/commons/buffer/Buffer$BufferException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/hierynomus/mssmb/SMB1PacketFactory;->read([B)Lcom/hierynomus/mssmb/SMB1PacketData;

    move-result-object p1

    return-object p1
.end method
