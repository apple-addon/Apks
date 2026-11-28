.class public interface abstract Lcom/hierynomus/smbj/paths/PathResolver;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final LOCAL:Lcom/hierynomus/smbj/paths/PathResolver;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/hierynomus/smbj/paths/PathResolver$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/hierynomus/smbj/paths/PathResolver$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/hierynomus/smbj/paths/PathResolver;->LOCAL:Lcom/hierynomus/smbj/paths/PathResolver;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public abstract resolve(Lcom/hierynomus/smbj/session/Session;Lcom/hierynomus/mssmb2/SMB2Packet;Lcom/hierynomus/smbj/common/SmbPath;)Lcom/hierynomus/smbj/common/SmbPath;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/smbj/paths/PathResolveException;
        }
    .end annotation
.end method

.method public abstract resolve(Lcom/hierynomus/smbj/session/Session;Lcom/hierynomus/smbj/common/SmbPath;)Lcom/hierynomus/smbj/common/SmbPath;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/smbj/paths/PathResolveException;
        }
    .end annotation
.end method

.method public abstract statusHandler()Lcom/hierynomus/smbj/share/StatusHandler;
.end method
