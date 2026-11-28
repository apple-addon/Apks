.class public Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyResponse;
.super Lcom/hierynomus/mssmb2/SMB2Packet;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyResponse$FileNotifyInfo;
    }
.end annotation


# instance fields
.field fileNotifyInfoList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyResponse$FileNotifyInfo;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/hierynomus/mssmb2/SMB2Packet;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyResponse;->fileNotifyInfoList:Ljava/util/List;

    .line 10
    .line 11
    return-void
.end method

.method private readFileNotifyInfo(Lcom/hierynomus/smb/SMBBuffer;I)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hierynomus/smb/SMBBuffer;",
            "I)",
            "Ljava/util/List<",
            "Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyResponse$FileNotifyInfo;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/commons/buffer/Buffer$BufferException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/hierynomus/smb/SMBPacket;->header:Lcom/hierynomus/smb/SMBHeader;

    .line 7
    .line 8
    check-cast v1, Lcom/hierynomus/mssmb2/SMB2Header;

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/hierynomus/mssmb2/SMB2Header;->getHeaderStartPosition()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    add-int/2addr v1, p2

    .line 15
    invoke-virtual {p1, v1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->rpos(I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->rpos()I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    :cond_0
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readUInt32()J

    .line 23
    .line 24
    .line 25
    move-result-wide v1

    .line 26
    long-to-int v2, v1

    .line 27
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readUInt32()J

    .line 28
    .line 29
    .line 30
    move-result-wide v3

    .line 31
    const-class v1, Lcom/hierynomus/msfscc/FileNotifyAction;

    .line 32
    .line 33
    const/4 v5, 0x0

    .line 34
    invoke-static {v3, v4, v1, v5}, Lcom/hierynomus/protocol/commons/EnumWithValue$EnumUtils;->valueOf(JLjava/lang/Class;Lcom/hierynomus/protocol/commons/EnumWithValue;)Lcom/hierynomus/protocol/commons/EnumWithValue;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Lcom/hierynomus/msfscc/FileNotifyAction;

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readUInt32()J

    .line 41
    .line 42
    .line 43
    move-result-wide v3

    .line 44
    sget-object v5, Lcom/hierynomus/protocol/commons/Charsets;->UTF_16LE:Ljava/nio/charset/Charset;

    .line 45
    .line 46
    long-to-int v4, v3

    .line 47
    div-int/lit8 v4, v4, 0x2

    .line 48
    .line 49
    invoke-virtual {p1, v5, v4}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readString(Ljava/nio/charset/Charset;I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    new-instance v4, Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyResponse$FileNotifyInfo;

    .line 54
    .line 55
    invoke-direct {v4, p0, v1, v3}, Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyResponse$FileNotifyInfo;-><init>(Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyResponse;Lcom/hierynomus/msfscc/FileNotifyAction;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    if-eqz v2, :cond_1

    .line 62
    .line 63
    add-int/2addr p2, v2

    .line 64
    invoke-virtual {p1, p2}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->rpos(I)V

    .line 65
    .line 66
    .line 67
    :cond_1
    if-nez v2, :cond_0

    .line 68
    .line 69
    return-object v0
.end method


# virtual methods
.method public getFileNotifyInfoList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyResponse$FileNotifyInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyResponse;->fileNotifyInfoList:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public readMessage(Lcom/hierynomus/smb/SMBBuffer;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/commons/buffer/Buffer$BufferException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->skip(I)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 3
    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readUInt16()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->readUInt32AsInt()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-lez v0, :cond_0

    .line 14
    .line 15
    if-lez v1, :cond_0

    .line 16
    .line 17
    invoke-direct {p0, p1, v0}, Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyResponse;->readFileNotifyInfo(Lcom/hierynomus/smb/SMBBuffer;I)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    iput-object v2, p0, Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyResponse;->fileNotifyInfoList:Ljava/util/List;

    .line 22
    .line 23
    :cond_0
    iget-object v2, p0, Lcom/hierynomus/smb/SMBPacket;->header:Lcom/hierynomus/smb/SMBHeader;

    .line 24
    .line 25
    check-cast v2, Lcom/hierynomus/mssmb2/SMB2Header;

    .line 26
    .line 27
    invoke-virtual {v2}, Lcom/hierynomus/mssmb2/SMB2Header;->getHeaderStartPosition()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    add-int/2addr v2, v0

    .line 32
    add-int/2addr v2, v1

    .line 33
    invoke-virtual {p1, v2}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->rpos(I)V

    .line 34
    .line 35
    .line 36
    return-void
.end method
