.class Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist$2;
.super Landroid/os/AsyncTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist;->getCueSheet(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist$CueInterface;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/os/AsyncTask<",
        "Ljava/lang/Void;",
        "Ljava/lang/Void;",
        "Lvd/c;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic val$mCueInterface:Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist$CueInterface;

.field final synthetic val$path:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist$CueInterface;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist$2;->val$path:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist$2;->val$mCueInterface:Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist$CueInterface;

    .line 4
    .line 5
    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 15
    check-cast p1, [Ljava/lang/Void;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist$2;->doInBackground([Ljava/lang/Void;)Lvd/c;

    move-result-object p1

    return-object p1
.end method

.method public varargs doInBackground([Ljava/lang/Void;)Lvd/c;
    .locals 5

    .line 1
    const/4 p1, 0x0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist$2;->val$path:Ljava/lang/String;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist;->getEncoding(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 3
    new-instance v1, Ljava/net/URL;

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist$2;->val$path:Ljava/lang/String;

    invoke-direct {v1, v2}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 4
    invoke-virtual {v1}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v1

    check-cast v1, Ljava/net/HttpURLConnection;

    const/16 v2, 0x1388

    .line 5
    invoke-virtual {v1, v2}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 6
    const-string v2, "GET"

    invoke-virtual {v1, v2}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 7
    const-string v2, "Accept-Encoding"

    const-string v3, "zh-CN"

    invoke-virtual {v1, v2, v3}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    const-string v2, "Charset"

    const-string v3, "utf-8"

    invoke-virtual {v1, v2, v3}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v2

    const/16 v3, 0xc8

    if-eq v2, v3, :cond_0

    .line 10
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "not 200:"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 11
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist$2;->val$mCueInterface:Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist$CueInterface;

    invoke-interface {v2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist$CueInterface;->onfinish(Lvd/c;)V

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_1

    .line 12
    :cond_0
    :goto_0
    invoke-virtual {v1}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v1

    .line 13
    new-instance v2, Ljava/io/LineNumberReader;

    new-instance v3, Ljava/io/InputStreamReader;

    invoke-direct {v3, v1, v0}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    invoke-direct {v2, v3}, Ljava/io/LineNumberReader;-><init>(Ljava/io/Reader;)V

    invoke-static {v2}, Lvd/b;->o(Ljava/io/LineNumberReader;)Lvd/c;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    .line 14
    :goto_1
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    return-object p1
.end method

.method public bridge synthetic onPostExecute(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lvd/c;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist$2;->onPostExecute(Lvd/c;)V

    return-void
.end method

.method public onPostExecute(Lvd/c;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist$2;->val$mCueInterface:Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist$CueInterface;

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/HttpPlaylist$CueInterface;->onfinish(Lvd/c;)V

    return-void
.end method
