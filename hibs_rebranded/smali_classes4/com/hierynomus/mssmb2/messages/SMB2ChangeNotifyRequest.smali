.class public Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyRequest;
.super Lcom/hierynomus/mssmb2/SMB2Packet;
.source "SourceFile"


# static fields
.field private static final SMB2_WATCH_TREE:I = 0x1


# instance fields
.field private final completionFilter:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/hierynomus/mssmb2/SMB2CompletionFilter;",
            ">;"
        }
    .end annotation
.end field

.field private final fileId:Lcom/hierynomus/mssmb2/SMB2FileId;

.field private final outputBufferLength:J

.field private final recursive:Z


# direct methods
.method public constructor <init>(Lcom/hierynomus/mssmb2/SMB2Dialect;JJLcom/hierynomus/mssmb2/SMB2FileId;Ljava/util/Set;JZ)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hierynomus/mssmb2/SMB2Dialect;",
            "JJ",
            "Lcom/hierynomus/mssmb2/SMB2FileId;",
            "Ljava/util/Set<",
            "Lcom/hierynomus/mssmb2/SMB2CompletionFilter;",
            ">;JZ)V"
        }
    .end annotation

    .line 1
    move-object v8, p0

    .line 2
    const/16 v1, 0x20

    .line 3
    .line 4
    sget-object v3, Lcom/hierynomus/mssmb2/SMB2MessageCommandCode;->SMB2_CHANGE_NOTIFY:Lcom/hierynomus/mssmb2/SMB2MessageCommandCode;

    .line 5
    .line 6
    move-object v0, p0

    .line 7
    move-object v2, p1

    .line 8
    move-wide v4, p2

    .line 9
    move-wide v6, p4

    .line 10
    invoke-direct/range {v0 .. v7}, Lcom/hierynomus/mssmb2/SMB2Packet;-><init>(ILcom/hierynomus/mssmb2/SMB2Dialect;Lcom/hierynomus/mssmb2/SMB2MessageCommandCode;JJ)V

    .line 11
    .line 12
    .line 13
    move-object v0, p6

    .line 14
    iput-object v0, v8, Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyRequest;->fileId:Lcom/hierynomus/mssmb2/SMB2FileId;

    .line 15
    .line 16
    move-object/from16 v0, p7

    .line 17
    .line 18
    iput-object v0, v8, Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyRequest;->completionFilter:Ljava/util/Set;

    .line 19
    .line 20
    move-wide/from16 v0, p8

    .line 21
    .line 22
    iput-wide v0, v8, Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyRequest;->outputBufferLength:J

    .line 23
    .line 24
    move/from16 v0, p10

    .line 25
    .line 26
    iput-boolean v0, v8, Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyRequest;->recursive:Z

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public writeTo(Lcom/hierynomus/smb/SMBBuffer;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/hierynomus/mssmb2/SMB2Packet;->structureSize:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putUInt16(I)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyRequest;->recursive:Z

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putUInt16(I)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 9
    .line 10
    .line 11
    iget-wide v0, p0, Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyRequest;->outputBufferLength:J

    .line 12
    .line 13
    invoke-virtual {p1, v0, v1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putUInt32(J)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyRequest;->fileId:Lcom/hierynomus/mssmb2/SMB2FileId;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Lcom/hierynomus/mssmb2/SMB2FileId;->write(Lcom/hierynomus/smb/SMBBuffer;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyRequest;->completionFilter:Ljava/util/Set;

    .line 22
    .line 23
    invoke-static {v0}, Lcom/hierynomus/protocol/commons/EnumWithValue$EnumUtils;->toLong(Ljava/util/Collection;)J

    .line 24
    .line 25
    .line 26
    move-result-wide v0

    .line 27
    invoke-virtual {p1, v0, v1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putUInt32(J)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/hierynomus/smb/SMBBuffer;->putReserved4()Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 31
    .line 32
    .line 33
    return-void
.end method
