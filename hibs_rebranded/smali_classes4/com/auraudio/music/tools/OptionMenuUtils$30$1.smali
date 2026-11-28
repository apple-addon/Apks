.class Lcom/auraudio/music/tools/OptionMenuUtils$30$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$ReNamePlaylistCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/OptionMenuUtils$30;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/OptionMenuUtils$30;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/OptionMenuUtils$30;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$30$1;->this$0:Lcom/auraudio/music/tools/OptionMenuUtils$30;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onError(Lcom/hiby/music/smartlink/source/ActionMsg;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/OptionMenuUtils$30$1;->this$0:Lcom/auraudio/music/tools/OptionMenuUtils$30;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/tools/OptionMenuUtils$30;->val$context:Landroid/content/Context;

    .line 4
    .line 5
    check-cast v0, Landroid/app/Activity;

    .line 6
    .line 7
    new-instance v1, Lcom/auraudio/music/tools/OptionMenuUtils$30$1$2;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/tools/OptionMenuUtils$30$1$2;-><init>(Lcom/auraudio/music/tools/OptionMenuUtils$30$1;Lcom/hiby/music/smartlink/source/ActionMsg;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onSuccess(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$30$1;->this$0:Lcom/auraudio/music/tools/OptionMenuUtils$30;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/tools/OptionMenuUtils$30;->val$context:Landroid/content/Context;

    .line 4
    .line 5
    check-cast p1, Landroid/app/Activity;

    .line 6
    .line 7
    new-instance p2, Lcom/auraudio/music/tools/OptionMenuUtils$30$1$1;

    .line 8
    .line 9
    invoke-direct {p2, p0}, Lcom/auraudio/music/tools/OptionMenuUtils$30$1$1;-><init>(Lcom/auraudio/music/tools/OptionMenuUtils$30$1;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, p2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    new-instance p2, LH4/D;

    .line 20
    .line 21
    sget-object v0, LH4/D;->o:Ljava/lang/String;

    .line 22
    .line 23
    const/4 v1, 0x3

    .line 24
    invoke-direct {p2, v0, v1}, LH4/D;-><init>(Ljava/lang/String;I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, p2}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-eqz p1, :cond_0

    .line 39
    .line 40
    const-string p1, "1#0@[02]"

    .line 41
    .line 42
    invoke-static {p1}, Lcom/hiby/music/smartlink/server/JNIManager;->native_notify_media_reset_data(Ljava/lang/String;)I

    .line 43
    .line 44
    .line 45
    :cond_0
    return-void
.end method
