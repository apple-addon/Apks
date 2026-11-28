.class Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "VolControl"
.end annotation


# instance fields
.field level:I

.field level_cur:I

.field level_res:I

.field max:I

.field min:I

.field final synthetic this$1:Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender;


# direct methods
.method public constructor <init>(Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;->this$1:Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
