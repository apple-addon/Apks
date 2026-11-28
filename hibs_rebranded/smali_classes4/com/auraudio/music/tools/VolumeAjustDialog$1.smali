.class Lcom/auraudio/music/tools/VolumeAjustDialog$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/VolumeAjustDialog;->showVolDialog(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/player/IPlayer;Landroid/os/Handler;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/VolumeAjustDialog;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/VolumeAjustDialog;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/VolumeAjustDialog$1;->this$0:Lcom/auraudio/music/tools/VolumeAjustDialog;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/tools/VolumeAjustDialog$1;->this$0:Lcom/auraudio/music/tools/VolumeAjustDialog;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/tools/VolumeAjustDialog;->dismissDialog()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    return p1
.end method
