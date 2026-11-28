.class public Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/E;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;->Q3(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/E<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$e;->b:Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$e;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public subscribe(Lja/D;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/D<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$e;->a:Ljava/lang/String;

    .line 6
    .line 7
    new-instance v2, Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$e$a;

    .line 8
    .line 9
    invoke-direct {v2, p0, p1}, Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$e$a;-><init>(Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$e;Lja/D;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->requestSDCardPermissionForSAF(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestSAFCallback;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
