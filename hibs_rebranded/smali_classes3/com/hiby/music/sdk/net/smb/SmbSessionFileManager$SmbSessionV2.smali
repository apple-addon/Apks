.class public Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SmbSessionV2"
.end annotation


# instance fields
.field private isClosed:Z

.field private session:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;->session:Ljava/lang/Object;

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic access$200(Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;->isClosed:Z

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public getSession()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;->session:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public isClosed()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;->isClosed:Z

    .line 2
    .line 3
    return v0
.end method

.method public setClosed(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;->isClosed:Z

    .line 2
    .line 3
    return-void
.end method

.method public setSession(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionV2;->session:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method
