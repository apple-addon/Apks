.class Lcom/auraudio/music/tools/SettingItemTool$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/SettingItemTool;->showMobileDataTips(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/user/Callback;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/SettingItemTool;

.field final synthetic val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

.field final synthetic val$isUser:Z


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/SettingItemTool;Lcom/auraudio/music/smartplayer/user/Callback;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/SettingItemTool$1;->this$0:Lcom/auraudio/music/tools/SettingItemTool;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/SettingItemTool$1;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/auraudio/music/tools/SettingItemTool$1;->val$isUser:Z

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setOneMobileData()V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/tools/SettingItemTool$1;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    .line 9
    .line 10
    iget-boolean v0, p0, Lcom/auraudio/music/tools/SettingItemTool$1;->val$isUser:Z

    .line 11
    .line 12
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/user/Callback;->onSuccess(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/tools/SettingItemTool$1;->this$0:Lcom/auraudio/music/tools/SettingItemTool;

    .line 20
    .line 21
    invoke-static {p1}, Lcom/auraudio/music/tools/SettingItemTool;->access$000(Lcom/auraudio/music/tools/SettingItemTool;)LP6/A;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 26
    .line 27
    .line 28
    return-void
.end method
