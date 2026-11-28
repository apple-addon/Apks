.class public final synthetic Lcom/hiby/music/sdk/net/smb/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hierynomus/smbj/ProgressListener;


# instance fields
.field public final synthetic a:Lcom/hiby/music/sdk/net/smb/SmbSessionFile$OnReadProgressListener;

.field public final synthetic b:Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;

.field public final synthetic c:Lcom/hierynomus/msfscc/fileinformation/FileStandardInformation;

.field public final synthetic d:Lcom/hierynomus/smbj/session/Session;

.field public final synthetic e:Lcom/hiby/music/sdk/net/smb/SmbSessionFile;

.field public final synthetic f:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/hiby/music/sdk/net/smb/SmbSessionFile$OnReadProgressListener;Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;Lcom/hierynomus/msfscc/fileinformation/FileStandardInformation;Lcom/hierynomus/smbj/session/Session;Lcom/hiby/music/sdk/net/smb/SmbSessionFile;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/hiby/music/sdk/net/smb/a;->a:Lcom/hiby/music/sdk/net/smb/SmbSessionFile$OnReadProgressListener;

    iput-object p2, p0, Lcom/hiby/music/sdk/net/smb/a;->b:Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;

    iput-object p3, p0, Lcom/hiby/music/sdk/net/smb/a;->c:Lcom/hierynomus/msfscc/fileinformation/FileStandardInformation;

    iput-object p4, p0, Lcom/hiby/music/sdk/net/smb/a;->d:Lcom/hierynomus/smbj/session/Session;

    iput-object p5, p0, Lcom/hiby/music/sdk/net/smb/a;->e:Lcom/hiby/music/sdk/net/smb/SmbSessionFile;

    iput-object p6, p0, Lcom/hiby/music/sdk/net/smb/a;->f:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final onProgressChanged(JJ)V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/a;->a:Lcom/hiby/music/sdk/net/smb/SmbSessionFile$OnReadProgressListener;

    iget-object v1, p0, Lcom/hiby/music/sdk/net/smb/a;->b:Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;

    iget-object v2, p0, Lcom/hiby/music/sdk/net/smb/a;->c:Lcom/hierynomus/msfscc/fileinformation/FileStandardInformation;

    iget-object v3, p0, Lcom/hiby/music/sdk/net/smb/a;->d:Lcom/hierynomus/smbj/session/Session;

    iget-object v4, p0, Lcom/hiby/music/sdk/net/smb/a;->e:Lcom/hiby/music/sdk/net/smb/SmbSessionFile;

    iget-object v5, p0, Lcom/hiby/music/sdk/net/smb/a;->f:Ljava/lang/String;

    move-wide v6, p1

    move-wide v8, p3

    invoke-static/range {v0 .. v9}, Lcom/hiby/music/sdk/net/smb/SmbSessionFile;->a(Lcom/hiby/music/sdk/net/smb/SmbSessionFile$OnReadProgressListener;Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;Lcom/hierynomus/msfscc/fileinformation/FileStandardInformation;Lcom/hierynomus/smbj/session/Session;Lcom/hiby/music/sdk/net/smb/SmbSessionFile;Ljava/lang/String;JJ)V

    return-void
.end method
