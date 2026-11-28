.class Lcom/auraudio/music/tools/OptionMenuUtils$30$1$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/OptionMenuUtils$30$1;->onSuccess(Ljava/lang/String;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/tools/OptionMenuUtils$30$1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/OptionMenuUtils$30$1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$30$1$1;->this$1:Lcom/auraudio/music/tools/OptionMenuUtils$30$1;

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
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/OptionMenuUtils$30$1$1;->this$1:Lcom/auraudio/music/tools/OptionMenuUtils$30$1;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/tools/OptionMenuUtils$30$1;->this$0:Lcom/auraudio/music/tools/OptionMenuUtils$30;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/auraudio/music/tools/OptionMenuUtils$30;->val$context:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const v2, 0x7f1303f1

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
