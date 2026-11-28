.class Lcom/auraudio/music/smartplayer/ErrorPlay$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/ErrorPlay;->showErrorPlayDialog(IZZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;

.field final synthetic val$errCode:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/ErrorPlay;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$1;->this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$1;->val$errCode:I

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$1;->this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$1;->this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 10
    .line 11
    new-instance v1, Lcom/auraudio/music/smartplayer/ErrorPlay$ToastDialog;

    .line 12
    .line 13
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$1;->this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$1;->this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 28
    .line 29
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/ErrorPlay;->access$000(Lcom/auraudio/music/smartplayer/ErrorPlay;)Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$1;->this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 40
    .line 41
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/ErrorPlay;->access$000(Lcom/auraudio/music/smartplayer/ErrorPlay;)Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$1;->this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 50
    .line 51
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/ErrorPlay;->access$100(Lcom/auraudio/music/smartplayer/ErrorPlay;)Landroid/content/Context;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-nez v0, :cond_2

    .line 60
    .line 61
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$1;->this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 62
    .line 63
    new-instance v1, Lcom/auraudio/music/smartplayer/ErrorPlay$ToastDialog;

    .line 64
    .line 65
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$1;->this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 66
    .line 67
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/ErrorPlay;->access$100(Lcom/auraudio/music/smartplayer/ErrorPlay;)Landroid/content/Context;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    sget v4, Lcom/auraudio/music/smartplayer/R$style;->ToastDialogTheme:I

    .line 72
    .line 73
    invoke-direct {v1, v2, v3, v4}, Lcom/auraudio/music/smartplayer/ErrorPlay$ToastDialog;-><init>(Lcom/auraudio/music/smartplayer/ErrorPlay;Landroid/content/Context;I)V

    .line 74
    .line 75
    .line 76
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/ErrorPlay;->access$002(Lcom/auraudio/music/smartplayer/ErrorPlay;Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;)Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;

    .line 77
    .line 78
    .line 79
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$1;->this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 80
    .line 81
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/ErrorPlay;->access$000(Lcom/auraudio/music/smartplayer/ErrorPlay;)Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    iget v1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$1;->val$errCode:I

    .line 86
    .line 87
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$1;->this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 88
    .line 89
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/ErrorPlay;->access$200(Lcom/auraudio/music/smartplayer/ErrorPlay;)Z

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->showErrorMessage(IZ)V

    .line 94
    .line 95
    .line 96
    return-void
.end method
