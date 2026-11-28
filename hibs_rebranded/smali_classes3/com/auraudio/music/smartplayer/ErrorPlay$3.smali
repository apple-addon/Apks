.class Lcom/auraudio/music/smartplayer/ErrorPlay$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/ErrorPlay;->showMessageDialog(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;

.field final synthetic val$message:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/ErrorPlay;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$3;->this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$3;->val$message:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$3;->this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/ErrorPlay;->access$000(Lcom/auraudio/music/smartplayer/ErrorPlay;)Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$3;->this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 10
    .line 11
    new-instance v1, Lcom/auraudio/music/smartplayer/ErrorPlay$ToastDialog;

    .line 12
    .line 13
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$3;->this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 14
    .line 15
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/ErrorPlay;->access$100(Lcom/auraudio/music/smartplayer/ErrorPlay;)Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    sget v4, Lcom/auraudio/music/smartplayer/R$style;->ToastDialogTheme:I

    .line 20
    .line 21
    invoke-direct {v1, v2, v3, v4}, Lcom/auraudio/music/smartplayer/ErrorPlay$ToastDialog;-><init>(Lcom/auraudio/music/smartplayer/ErrorPlay;Landroid/content/Context;I)V

    .line 22
    .line 23
    .line 24
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/ErrorPlay;->access$002(Lcom/auraudio/music/smartplayer/ErrorPlay;Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;)Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;

    .line 25
    .line 26
    .line 27
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$3;->this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 28
    .line 29
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/ErrorPlay;->access$000(Lcom/auraudio/music/smartplayer/ErrorPlay;)Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$3;->val$message:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->showMessage(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method
