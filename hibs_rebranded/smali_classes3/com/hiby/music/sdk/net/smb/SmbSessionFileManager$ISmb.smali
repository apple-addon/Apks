.class public interface abstract Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$ISmb;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "ISmb"
.end annotation


# virtual methods
.method public abstract close()V
.end method

.method public abstract open(Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbServerConfigAndResource;I)Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method public abstract release()V
.end method
