.class public Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/AudioOptionTool;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "AddAudioToPlaylistCallBack"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;
    }
.end annotation


# instance fields
.field private from:Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;

.field private mContext:Landroid/content/Context;

.field private mContextWeakReference:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/app/Activity;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;->mContextWeakReference:Ljava/lang/ref/WeakReference;

    .line 6
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;->mContext:Landroid/content/Context;

    return-void
.end method

.method public constructor <init>(Ljava/lang/ref/WeakReference;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/app/Activity;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;->mContextWeakReference:Ljava/lang/ref/WeakReference;

    .line 3
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/Context;

    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;->mContext:Landroid/content/Context;

    return-void
.end method

.method public constructor <init>(Ljava/lang/ref/WeakReference;Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/app/Activity;",
            ">;",
            "Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;",
            ")V"
        }
    .end annotation

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;->mContextWeakReference:Ljava/lang/ref/WeakReference;

    .line 9
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/Context;

    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;->mContext:Landroid/content/Context;

    .line 10
    iput-object p2, p0, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;->from:Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;

    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;->lambda$onProgress$0(II)V

    return-void
.end method

.method public static synthetic access$400(Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;)Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;->from:Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;

    .line 2
    .line 3
    return-object p0
.end method

.method private synthetic lambda$onProgress$0(II)V
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;->mContext:Landroid/content/Context;

    .line 7
    .line 8
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const v2, 0x7f130057

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v1, " "

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string p1, "/"

    .line 31
    .line 32
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iget-object p2, p0, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;->mContext:Landroid/content/Context;

    .line 43
    .line 44
    const/4 v0, 0x1

    .line 45
    invoke-static {p2, p1, v0}, Lcom/auraudio/music/tools/AudioOptionTool;->showLoaddingDialog(Landroid/content/Context;Ljava/lang/String;Z)V

    .line 46
    .line 47
    .line 48
    return-void
.end method


# virtual methods
.method public callback(I)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "StringFormatInvalid",
            "StringFormatMatches"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;->mContextWeakReference:Ljava/lang/ref/WeakReference;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Landroid/app/Activity;

    .line 10
    .line 11
    new-instance v1, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$1;

    .line 12
    .line 13
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$1;-><init>(Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/Util;->isUiThread()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->dismissLoaddingDialog()V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;->mContext:Landroid/content/Context;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;->from:Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;

    .line 32
    .line 33
    invoke-static {v0, p1, v1}, Lcom/auraudio/music/tools/AudioOptionTool;->checkResult(Landroid/content/Context;ILcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    :goto_0
    return-void
.end method

.method public onProgress(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Lcom/auraudio/music/tools/j0;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1, p2}, Lcom/auraudio/music/tools/j0;-><init>(Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;II)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;->mContextWeakReference:Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Landroid/app/Activity;

    .line 20
    .line 21
    if-eqz p1, :cond_3

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-static {}, Lcom/hiby/music/sdk/Util;->isUiThread()Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_2

    .line 32
    .line 33
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$300()Landroid/os/Handler;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 42
    .line 43
    .line 44
    :cond_3
    :goto_0
    return-void
.end method
