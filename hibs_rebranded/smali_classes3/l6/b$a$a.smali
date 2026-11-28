.class public Ll6/b$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ll6/b$a;->toDoAdd(ILjava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ll6/b$a;


# direct methods
.method public constructor <init>(Ll6/b$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ll6/b$a$a;->a:Ll6/b$a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onError()V
    .locals 2

    .line 1
    iget-object v0, p0, Ll6/b$a$a;->a:Ll6/b$a;

    .line 2
    .line 3
    iget-object v0, v0, Ll6/b$a;->a:Landroid/content/Context;

    .line 4
    .line 5
    const v1, 0x7f1302af

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onSuccess(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 4

    .line 1
    iget-object v0, p0, Ll6/b$a$a;->a:Ll6/b$a;

    .line 2
    .line 3
    iget-object v0, v0, Ll6/b$a;->b:Ljava/util/List;

    .line 4
    .line 5
    new-instance v1, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;

    .line 6
    .line 7
    new-instance v2, Ljava/lang/ref/WeakReference;

    .line 8
    .line 9
    iget-object v3, p0, Ll6/b$a$a;->a:Ll6/b$a;

    .line 10
    .line 11
    iget-object v3, v3, Ll6/b$a;->a:Landroid/content/Context;

    .line 12
    .line 13
    check-cast v3, Landroid/app/Activity;

    .line 14
    .line 15
    invoke-direct {v2, v3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-direct {v1, v2}, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;-><init>(Ljava/lang/ref/WeakReference;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p1, v0, v1}, Ll6/b;->b(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
