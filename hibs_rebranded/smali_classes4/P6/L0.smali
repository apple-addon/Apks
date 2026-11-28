.class public final synthetic LP6/L0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LP6/K0$b;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Lcom/hiby/music/sdk/net/smb/SmbDevice;

.field public final synthetic g:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(LP6/K0$b;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbDevice;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LP6/L0;->a:LP6/K0$b;

    .line 5
    .line 6
    iput-object p2, p0, LP6/L0;->b:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 7
    .line 8
    iput-object p3, p0, LP6/L0;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, LP6/L0;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, LP6/L0;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, LP6/L0;->f:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 15
    .line 16
    iput-object p7, p0, LP6/L0;->g:Ljava/lang/String;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, LP6/L0;->a:LP6/K0$b;

    .line 2
    .line 3
    iget-object v1, p0, LP6/L0;->b:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 4
    .line 5
    iget-object v2, p0, LP6/L0;->c:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, LP6/L0;->d:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, LP6/L0;->e:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v5, p0, LP6/L0;->f:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 12
    .line 13
    iget-object v6, p0, LP6/L0;->g:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static/range {v0 .. v6}, LP6/K0$b;->a(LP6/K0$b;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbDevice;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
