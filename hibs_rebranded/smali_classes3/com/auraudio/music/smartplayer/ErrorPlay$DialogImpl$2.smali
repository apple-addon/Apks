.class Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->init()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl$2;->this$1:Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onDismiss(Landroid/content/DialogInterface;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl$2;->this$1:Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->access$302(Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl$2;->this$1:Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;

    .line 8
    .line 9
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 10
    .line 11
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->access$602(Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl$2;->this$1:Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->access$402(Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;Z)Z

    .line 18
    .line 19
    .line 20
    return-void
.end method
