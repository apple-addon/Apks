.class Lcom/auraudio/music/smartplayer/ErrorPlay$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/ErrorPlay;->cancelErrorDialog()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/ErrorPlay;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$2;->this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$2;->this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/ErrorPlay;->access$000(Lcom/auraudio/music/smartplayer/ErrorPlay;)Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$2;->this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/ErrorPlay;->access$000(Lcom/auraudio/music/smartplayer/ErrorPlay;)Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->access$300(Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$2;->this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 22
    .line 23
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/ErrorPlay;->access$000(Lcom/auraudio/music/smartplayer/ErrorPlay;)Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->access$402(Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;Z)Z

    .line 29
    .line 30
    .line 31
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$2;->this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 32
    .line 33
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/ErrorPlay;->access$000(Lcom/auraudio/music/smartplayer/ErrorPlay;)Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catch_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$2;->this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 42
    .line 43
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/ErrorPlay;->access$000(Lcom/auraudio/music/smartplayer/ErrorPlay;)Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const/4 v1, 0x1

    .line 48
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->access$302(Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;Z)Z

    .line 49
    .line 50
    .line 51
    :cond_0
    :goto_0
    return-void
.end method
