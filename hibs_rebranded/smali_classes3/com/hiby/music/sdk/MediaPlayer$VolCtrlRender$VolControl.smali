.class Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;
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

.field final synthetic this$1:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;

.field type:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;


# direct methods
.method public constructor <init>(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->this$1:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->type:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getType()Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->type:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 2
    .line 3
    return-object v0
.end method
