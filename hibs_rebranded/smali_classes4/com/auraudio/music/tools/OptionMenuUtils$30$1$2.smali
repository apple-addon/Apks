.class Lcom/auraudio/music/tools/OptionMenuUtils$30$1$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/OptionMenuUtils$30$1;->onError(Lcom/hiby/music/smartlink/source/ActionMsg;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/tools/OptionMenuUtils$30$1;

.field final synthetic val$msg:Lcom/hiby/music/smartlink/source/ActionMsg;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/OptionMenuUtils$30$1;Lcom/hiby/music/smartlink/source/ActionMsg;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$30$1$2;->this$1:Lcom/auraudio/music/tools/OptionMenuUtils$30$1;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/OptionMenuUtils$30$1$2;->val$msg:Lcom/hiby/music/smartlink/source/ActionMsg;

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
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/OptionMenuUtils$30$1$2;->val$msg:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 2
    .line 3
    sget-object v1, Lcom/hiby/music/smartlink/source/ActionMsg;->PlaylistExist:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/tools/OptionMenuUtils$30$1$2;->this$1:Lcom/auraudio/music/tools/OptionMenuUtils$30$1;

    .line 12
    .line 13
    iget-object v0, v0, Lcom/auraudio/music/tools/OptionMenuUtils$30$1;->this$0:Lcom/auraudio/music/tools/OptionMenuUtils$30;

    .line 14
    .line 15
    iget-object v0, v0, Lcom/auraudio/music/tools/OptionMenuUtils$30;->val$context:Landroid/content/Context;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const v2, 0x7f130634

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/OptionMenuUtils$30$1$2;->this$1:Lcom/auraudio/music/tools/OptionMenuUtils$30$1;

    .line 33
    .line 34
    iget-object v0, v0, Lcom/auraudio/music/tools/OptionMenuUtils$30$1;->this$0:Lcom/auraudio/music/tools/OptionMenuUtils$30;

    .line 35
    .line 36
    iget-object v0, v0, Lcom/auraudio/music/tools/OptionMenuUtils$30;->val$context:Landroid/content/Context;

    .line 37
    .line 38
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    const v2, 0x7f13058d

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    :goto_0
    return-void
.end method
