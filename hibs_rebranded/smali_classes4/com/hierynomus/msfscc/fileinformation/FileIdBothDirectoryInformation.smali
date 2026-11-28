.class public Lcom/hierynomus/msfscc/fileinformation/FileIdBothDirectoryInformation;
.super Lcom/hierynomus/msfscc/fileinformation/FileDirectoryQueryableInformation;
.source "SourceFile"


# instance fields
.field private final allocationSize:J

.field private final changeTime:Lcom/hierynomus/msdtyp/FileTime;

.field private final creationTime:Lcom/hierynomus/msdtyp/FileTime;

.field private final eaSize:J

.field private final endOfFile:J

.field private final fileAttributes:J

.field private final fileId:[B

.field private final lastAccessTime:Lcom/hierynomus/msdtyp/FileTime;

.field private final lastWriteTime:Lcom/hierynomus/msdtyp/FileTime;

.field private final shortName:Ljava/lang/String;


# direct methods
.method public constructor <init>(JJLjava/lang/String;Lcom/hierynomus/msdtyp/FileTime;Lcom/hierynomus/msdtyp/FileTime;Lcom/hierynomus/msdtyp/FileTime;Lcom/hierynomus/msdtyp/FileTime;JJJJLjava/lang/String;[B)V
    .locals 3

    move-object v0, p0

    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/hierynomus/msfscc/fileinformation/FileDirectoryQueryableInformation;-><init>(JJLjava/lang/String;)V

    move-object v1, p6

    .line 2
    iput-object v1, v0, Lcom/hierynomus/msfscc/fileinformation/FileIdBothDirectoryInformation;->creationTime:Lcom/hierynomus/msdtyp/FileTime;

    move-object v1, p7

    .line 3
    iput-object v1, v0, Lcom/hierynomus/msfscc/fileinformation/FileIdBothDirectoryInformation;->lastAccessTime:Lcom/hierynomus/msdtyp/FileTime;

    move-object v1, p8

    .line 4
    iput-object v1, v0, Lcom/hierynomus/msfscc/fileinformation/FileIdBothDirectoryInformation;->lastWriteTime:Lcom/hierynomus/msdtyp/FileTime;

    move-object v1, p9

    .line 5
    iput-object v1, v0, Lcom/hierynomus/msfscc/fileinformation/FileIdBothDirectoryInformation;->changeTime:Lcom/hierynomus/msdtyp/FileTime;

    move-wide v1, p10

    .line 6
    iput-wide v1, v0, Lcom/hierynomus/msfscc/fileinformation/FileIdBothDirectoryInformation;->endOfFile:J

    move-wide v1, p12

    .line 7
    iput-wide v1, v0, Lcom/hierynomus/msfscc/fileinformation/FileIdBothDirectoryInformation;->allocationSize:J

    move-wide/from16 v1, p14

    .line 8
    iput-wide v1, v0, Lcom/hierynomus/msfscc/fileinformation/FileIdBothDirectoryInformation;->fileAttributes:J

    move-wide/from16 v1, p16

    .line 9
    iput-wide v1, v0, Lcom/hierynomus/msfscc/fileinformation/FileIdBothDirectoryInformation;->eaSize:J

    move-object/from16 v1, p18

    .line 10
    iput-object v1, v0, Lcom/hierynomus/msfscc/fileinformation/FileIdBothDirectoryInformation;->shortName:Ljava/lang/String;

    move-object/from16 v1, p19

    .line 11
    iput-object v1, v0, Lcom/hierynomus/msfscc/fileinformation/FileIdBothDirectoryInformation;->fileId:[B

    return-void
.end method


# virtual methods
.method public getAllocationSize()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hierynomus/msfscc/fileinformation/FileIdBothDirectoryInformation;->allocationSize:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getChangeTime()Lcom/hierynomus/msdtyp/FileTime;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/msfscc/fileinformation/FileIdBothDirectoryInformation;->changeTime:Lcom/hierynomus/msdtyp/FileTime;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCreationTime()Lcom/hierynomus/msdtyp/FileTime;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/msfscc/fileinformation/FileIdBothDirectoryInformation;->creationTime:Lcom/hierynomus/msdtyp/FileTime;

    .line 2
    .line 3
    return-object v0
.end method

.method public getEaSize()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hierynomus/msfscc/fileinformation/FileIdBothDirectoryInformation;->eaSize:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getEndOfFile()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hierynomus/msfscc/fileinformation/FileIdBothDirectoryInformation;->endOfFile:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getFileAttributes()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hierynomus/msfscc/fileinformation/FileIdBothDirectoryInformation;->fileAttributes:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getFileId()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/msfscc/fileinformation/FileIdBothDirectoryInformation;->fileId:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public getLastAccessTime()Lcom/hierynomus/msdtyp/FileTime;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/msfscc/fileinformation/FileIdBothDirectoryInformation;->lastAccessTime:Lcom/hierynomus/msdtyp/FileTime;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLastWriteTime()Lcom/hierynomus/msdtyp/FileTime;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/msfscc/fileinformation/FileIdBothDirectoryInformation;->lastWriteTime:Lcom/hierynomus/msdtyp/FileTime;

    .line 2
    .line 3
    return-object v0
.end method

.method public getShortName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/msfscc/fileinformation/FileIdBothDirectoryInformation;->shortName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
