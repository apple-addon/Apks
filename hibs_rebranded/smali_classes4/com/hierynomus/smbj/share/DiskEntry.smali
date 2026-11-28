.class public abstract Lcom/hierynomus/smbj/share/DiskEntry;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field protected fileId:Lcom/hierynomus/mssmb2/SMB2FileId;

.field protected fileName:Ljava/lang/String;

.field protected final logger:Lorg/slf4j/Logger;

.field protected share:Lcom/hierynomus/smbj/share/DiskShare;


# direct methods
.method public constructor <init>(Lcom/hierynomus/mssmb2/SMB2FileId;Lcom/hierynomus/smbj/share/DiskShare;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lcom/hierynomus/smbj/share/DiskEntry;->logger:Lorg/slf4j/Logger;

    .line 13
    .line 14
    iput-object p2, p0, Lcom/hierynomus/smbj/share/DiskEntry;->share:Lcom/hierynomus/smbj/share/DiskShare;

    .line 15
    .line 16
    iput-object p1, p0, Lcom/hierynomus/smbj/share/DiskEntry;->fileId:Lcom/hierynomus/mssmb2/SMB2FileId;

    .line 17
    .line 18
    iput-object p3, p0, Lcom/hierynomus/smbj/share/DiskEntry;->fileName:Ljava/lang/String;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public close()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/share/DiskEntry;->share:Lcom/hierynomus/smbj/share/DiskShare;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hierynomus/smbj/share/DiskEntry;->fileId:Lcom/hierynomus/mssmb2/SMB2FileId;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/share/Share;->closeFileId(Lcom/hierynomus/mssmb2/SMB2FileId;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public closeNoWait()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/share/DiskEntry;->share:Lcom/hierynomus/smbj/share/DiskShare;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hierynomus/smbj/share/DiskEntry;->fileId:Lcom/hierynomus/mssmb2/SMB2FileId;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/share/Share;->closeFileIdNoWait(Lcom/hierynomus/mssmb2/SMB2FileId;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public closeSilently()V
    .locals 7

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lcom/hierynomus/smbj/share/DiskEntry;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    goto :goto_0

    .line 5
    :catch_0
    move-exception v0

    .line 6
    iget-object v1, p0, Lcom/hierynomus/smbj/share/DiskEntry;->logger:Lorg/slf4j/Logger;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/hierynomus/smbj/share/DiskEntry;->fileName:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v3, p0, Lcom/hierynomus/smbj/share/DiskEntry;->share:Lcom/hierynomus/smbj/share/DiskShare;

    .line 11
    .line 12
    iget-object v4, p0, Lcom/hierynomus/smbj/share/DiskEntry;->fileId:Lcom/hierynomus/mssmb2/SMB2FileId;

    .line 13
    .line 14
    const/4 v5, 0x4

    .line 15
    new-array v5, v5, [Ljava/lang/Object;

    .line 16
    .line 17
    const/4 v6, 0x0

    .line 18
    aput-object v2, v5, v6

    .line 19
    .line 20
    const/4 v2, 0x1

    .line 21
    aput-object v3, v5, v2

    .line 22
    .line 23
    const/4 v2, 0x2

    .line 24
    aput-object v4, v5, v2

    .line 25
    .line 26
    const/4 v2, 0x3

    .line 27
    aput-object v0, v5, v2

    .line 28
    .line 29
    const-string v0, "File close failed for {},{},{}"

    .line 30
    .line 31
    invoke-interface {v1, v0, v5}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    :goto_0
    return-void
.end method

.method public createHardlink(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/mssmb2/SMBApiException;
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/hierynomus/smbj/share/DiskEntry;->createHardlink(Ljava/lang/String;Z)V

    return-void
.end method

.method public createHardlink(Ljava/lang/String;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/mssmb2/SMBApiException;
        }
    .end annotation

    .line 2
    new-instance v0, Lcom/hierynomus/msfscc/fileinformation/FileLinkInformation;

    invoke-direct {v0, p2, p1}, Lcom/hierynomus/msfscc/fileinformation/FileLinkInformation;-><init>(ZLjava/lang/String;)V

    .line 3
    invoke-virtual {p0, v0}, Lcom/hierynomus/smbj/share/DiskEntry;->setFileInformation(Lcom/hierynomus/msfscc/fileinformation/FileSettableInformation;)V

    return-void
.end method

.method public deleteOnClose()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/share/DiskEntry;->share:Lcom/hierynomus/smbj/share/DiskShare;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hierynomus/smbj/share/DiskEntry;->fileId:Lcom/hierynomus/mssmb2/SMB2FileId;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/share/DiskShare;->deleteOnClose(Lcom/hierynomus/mssmb2/SMB2FileId;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public flush()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/share/DiskEntry;->share:Lcom/hierynomus/smbj/share/DiskShare;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hierynomus/smbj/share/DiskEntry;->fileId:Lcom/hierynomus/mssmb2/SMB2FileId;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/hierynomus/smbj/share/Share;->flush(Lcom/hierynomus/mssmb2/SMB2FileId;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public getDiskShare()Lcom/hierynomus/smbj/share/DiskShare;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/share/DiskEntry;->share:Lcom/hierynomus/smbj/share/DiskShare;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFileId()Lcom/hierynomus/mssmb2/SMB2FileId;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/share/DiskEntry;->fileId:Lcom/hierynomus/mssmb2/SMB2FileId;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFileInformation()Lcom/hierynomus/msfscc/fileinformation/FileAllInformation;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/mssmb2/SMBApiException;
        }
    .end annotation

    .line 1
    const-class v0, Lcom/hierynomus/msfscc/fileinformation/FileAllInformation;

    invoke-virtual {p0, v0}, Lcom/hierynomus/smbj/share/DiskEntry;->getFileInformation(Ljava/lang/Class;)Lcom/hierynomus/msfscc/fileinformation/FileQueryableInformation;

    move-result-object v0

    check-cast v0, Lcom/hierynomus/msfscc/fileinformation/FileAllInformation;

    return-object v0
.end method

.method public getFileInformation(Ljava/lang/Class;)Lcom/hierynomus/msfscc/fileinformation/FileQueryableInformation;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<F::",
            "Lcom/hierynomus/msfscc/fileinformation/FileQueryableInformation;",
            ">(",
            "Ljava/lang/Class<",
            "TF;>;)TF;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/mssmb2/SMBApiException;
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/hierynomus/smbj/share/DiskEntry;->share:Lcom/hierynomus/smbj/share/DiskShare;

    iget-object v1, p0, Lcom/hierynomus/smbj/share/DiskEntry;->fileId:Lcom/hierynomus/mssmb2/SMB2FileId;

    invoke-virtual {v0, v1, p1}, Lcom/hierynomus/smbj/share/DiskShare;->getFileInformation(Lcom/hierynomus/mssmb2/SMB2FileId;Ljava/lang/Class;)Lcom/hierynomus/msfscc/fileinformation/FileQueryableInformation;

    move-result-object p1

    return-object p1
.end method

.method public getFileName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/share/DiskEntry;->fileName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSecurityInformation(Ljava/util/Set;)Lcom/hierynomus/msdtyp/SecurityDescriptor;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Lcom/hierynomus/msdtyp/SecurityInformation;",
            ">;)",
            "Lcom/hierynomus/msdtyp/SecurityDescriptor;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/mssmb2/SMBApiException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/share/DiskEntry;->share:Lcom/hierynomus/smbj/share/DiskShare;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hierynomus/smbj/share/DiskEntry;->fileId:Lcom/hierynomus/mssmb2/SMB2FileId;

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, Lcom/hierynomus/smbj/share/DiskShare;->getSecurityInfo(Lcom/hierynomus/mssmb2/SMB2FileId;Ljava/util/Set;)Lcom/hierynomus/msdtyp/SecurityDescriptor;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public ioctl(IZ[BII[BII)I
    .locals 12

    move-object v0, p0

    .line 2
    iget-object v1, v0, Lcom/hierynomus/smbj/share/DiskEntry;->share:Lcom/hierynomus/smbj/share/DiskShare;

    iget-object v2, v0, Lcom/hierynomus/smbj/share/DiskEntry;->fileId:Lcom/hierynomus/mssmb2/SMB2FileId;

    move v3, p1

    int-to-long v3, v3

    move v5, p2

    move-object v6, p3

    move/from16 v7, p4

    move/from16 v8, p5

    move-object/from16 v9, p6

    move/from16 v10, p7

    move/from16 v11, p8

    invoke-virtual/range {v1 .. v11}, Lcom/hierynomus/smbj/share/Share;->ioctl(Lcom/hierynomus/mssmb2/SMB2FileId;JZ[BII[BII)I

    move-result v1

    return v1
.end method

.method public ioctl(IZ[BII)[B
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/share/DiskEntry;->share:Lcom/hierynomus/smbj/share/DiskShare;

    iget-object v1, p0, Lcom/hierynomus/smbj/share/DiskEntry;->fileId:Lcom/hierynomus/mssmb2/SMB2FileId;

    int-to-long v2, p1

    move v4, p2

    move-object v5, p3

    move v6, p4

    move v7, p5

    invoke-virtual/range {v0 .. v7}, Lcom/hierynomus/smbj/share/Share;->ioctl(Lcom/hierynomus/mssmb2/SMB2FileId;JZ[BII)[B

    move-result-object p1

    return-object p1
.end method

.method public rename(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/mssmb2/SMBApiException;
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/hierynomus/smbj/share/DiskEntry;->rename(Ljava/lang/String;Z)V

    return-void
.end method

.method public rename(Ljava/lang/String;Z)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/mssmb2/SMBApiException;
        }
    .end annotation

    const-wide/16 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0, v1}, Lcom/hierynomus/smbj/share/DiskEntry;->rename(Ljava/lang/String;ZJ)V

    return-void
.end method

.method public rename(Ljava/lang/String;ZJ)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/mssmb2/SMBApiException;
        }
    .end annotation

    .line 3
    new-instance v0, Lcom/hierynomus/msfscc/fileinformation/FileRenameInformation;

    invoke-direct {v0, p2, p3, p4, p1}, Lcom/hierynomus/msfscc/fileinformation/FileRenameInformation;-><init>(ZJLjava/lang/String;)V

    .line 4
    invoke-virtual {p0, v0}, Lcom/hierynomus/smbj/share/DiskEntry;->setFileInformation(Lcom/hierynomus/msfscc/fileinformation/FileSettableInformation;)V

    return-void
.end method

.method public setFileInformation(Lcom/hierynomus/msfscc/fileinformation/FileSettableInformation;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<F::",
            "Lcom/hierynomus/msfscc/fileinformation/FileSettableInformation;",
            ">(TF;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/share/DiskEntry;->share:Lcom/hierynomus/smbj/share/DiskShare;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hierynomus/smbj/share/DiskEntry;->fileId:Lcom/hierynomus/mssmb2/SMB2FileId;

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, Lcom/hierynomus/smbj/share/DiskShare;->setFileInformation(Lcom/hierynomus/mssmb2/SMB2FileId;Lcom/hierynomus/msfscc/fileinformation/FileSettableInformation;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setSecurityInformation(Lcom/hierynomus/msdtyp/SecurityDescriptor;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/mssmb2/SMBApiException;
        }
    .end annotation

    .line 1
    const-class v0, Lcom/hierynomus/msdtyp/SecurityInformation;

    invoke-static {v0}, Ljava/util/EnumSet;->noneOf(Ljava/lang/Class;)Ljava/util/EnumSet;

    move-result-object v0

    .line 2
    invoke-virtual {p1}, Lcom/hierynomus/msdtyp/SecurityDescriptor;->getOwnerSid()Lcom/hierynomus/msdtyp/SID;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 3
    sget-object v1, Lcom/hierynomus/msdtyp/SecurityInformation;->OWNER_SECURITY_INFORMATION:Lcom/hierynomus/msdtyp/SecurityInformation;

    invoke-virtual {v0, v1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 4
    :cond_0
    invoke-virtual {p1}, Lcom/hierynomus/msdtyp/SecurityDescriptor;->getGroupSid()Lcom/hierynomus/msdtyp/SID;

    move-result-object v1

    if-eqz v1, :cond_1

    .line 5
    sget-object v1, Lcom/hierynomus/msdtyp/SecurityInformation;->GROUP_SECURITY_INFORMATION:Lcom/hierynomus/msdtyp/SecurityInformation;

    invoke-virtual {v0, v1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 6
    :cond_1
    invoke-virtual {p1}, Lcom/hierynomus/msdtyp/SecurityDescriptor;->getControl()Ljava/util/Set;

    move-result-object v1

    sget-object v2, Lcom/hierynomus/msdtyp/SecurityDescriptor$Control;->DP:Lcom/hierynomus/msdtyp/SecurityDescriptor$Control;

    invoke-interface {v1, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 7
    sget-object v1, Lcom/hierynomus/msdtyp/SecurityInformation;->DACL_SECURITY_INFORMATION:Lcom/hierynomus/msdtyp/SecurityInformation;

    invoke-virtual {v0, v1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 8
    :cond_2
    invoke-virtual {p1}, Lcom/hierynomus/msdtyp/SecurityDescriptor;->getControl()Ljava/util/Set;

    move-result-object v1

    sget-object v2, Lcom/hierynomus/msdtyp/SecurityDescriptor$Control;->SP:Lcom/hierynomus/msdtyp/SecurityDescriptor$Control;

    invoke-interface {v1, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    .line 9
    sget-object v1, Lcom/hierynomus/msdtyp/SecurityInformation;->SACL_SECURITY_INFORMATION:Lcom/hierynomus/msdtyp/SecurityInformation;

    invoke-virtual {v0, v1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 10
    :cond_3
    iget-object v1, p0, Lcom/hierynomus/smbj/share/DiskEntry;->share:Lcom/hierynomus/smbj/share/DiskShare;

    iget-object v2, p0, Lcom/hierynomus/smbj/share/DiskEntry;->fileId:Lcom/hierynomus/mssmb2/SMB2FileId;

    invoke-virtual {v1, v2, v0, p1}, Lcom/hierynomus/smbj/share/DiskShare;->setSecurityInfo(Lcom/hierynomus/mssmb2/SMB2FileId;Ljava/util/Set;Lcom/hierynomus/msdtyp/SecurityDescriptor;)V

    return-void
.end method

.method public setSecurityInformation(Lcom/hierynomus/msdtyp/SecurityDescriptor;Ljava/util/Set;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hierynomus/msdtyp/SecurityDescriptor;",
            "Ljava/util/Set<",
            "Lcom/hierynomus/msdtyp/SecurityInformation;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/mssmb2/SMBApiException;
        }
    .end annotation

    .line 11
    iget-object v0, p0, Lcom/hierynomus/smbj/share/DiskEntry;->share:Lcom/hierynomus/smbj/share/DiskShare;

    iget-object v1, p0, Lcom/hierynomus/smbj/share/DiskEntry;->fileId:Lcom/hierynomus/mssmb2/SMB2FileId;

    invoke-virtual {v0, v1, p2, p1}, Lcom/hierynomus/smbj/share/DiskShare;->setSecurityInfo(Lcom/hierynomus/mssmb2/SMB2FileId;Ljava/util/Set;Lcom/hierynomus/msdtyp/SecurityDescriptor;)V

    return-void
.end method
