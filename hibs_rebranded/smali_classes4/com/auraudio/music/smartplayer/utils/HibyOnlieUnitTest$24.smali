.class Lcom/auraudio/music/smartplayer/utils/HibyOnlieUnitTest$24;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/online/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/utils/HibyOnlieUnitTest;->testPlaylist()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public onResult(ILjava/lang/Object;)V
    .locals 1

    .line 1
    if-nez p1, :cond_1

    .line 2
    .line 3
    :try_start_0
    sget-object p1, Lcom/auraudio/music/smartplayer/utils/HibyOnlieUnitTest;->mMapper:Lcom/google/gson/Gson;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const-class v0, Lcom/auraudio/music/online/df/PlaylistInfo;

    .line 10
    .line 11
    invoke-virtual {p1, p2, v0}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lcom/auraudio/music/online/df/PlaylistInfo;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catch_0
    move-exception p1

    .line 19
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    :goto_0
    if-eqz p1, :cond_0

    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/HibyOnlieUnitTest;->access$000()Lorg/apache/log4j/Logger;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    const-string p2, "!!!!!!!!!!!!!!!!!!!! testPlaylist Success !!!!!!!!!!!!!!!"

    .line 30
    .line 31
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/HibyOnlieUnitTest;->access$000()Lorg/apache/log4j/Logger;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const-string p2, "!!!!!!!!!!!!!!!!!!!! testPlaylist Failed !!!!!!!!!!!!!!!"

    .line 40
    .line 41
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    :cond_1
    :goto_1
    return-void
.end method
