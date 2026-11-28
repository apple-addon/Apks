.class Lcom/hiby/music/sdk/MediaPlayer$BluetoothLHDCRender;
.super Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/MediaPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "BluetoothLHDCRender"
.end annotation


# static fields
.field public static final MY_ID:Ljava/lang/String; = "bluetoothlhdcrender"


# instance fields
.field final synthetic this$0:Lcom/hiby/music/sdk/MediaPlayer;


# direct methods
.method public constructor <init>(Lcom/hiby/music/sdk/MediaPlayer;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$BluetoothLHDCRender;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    const/16 v0, 0xe7

    .line 4
    .line 5
    invoke-direct {p0, p1, v0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;-><init>(Lcom/hiby/music/sdk/MediaPlayer;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public id()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "bluetoothlhdcrender"

    .line 2
    .line 3
    return-object v0
.end method
