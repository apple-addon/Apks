.class public Lcom/auraudio/music/service/HiByMusicService$i;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/service/HiByMusicService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "i"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/service/HiByMusicService;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/service/HiByMusicService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$i;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1

    .line 1
    const-string p1, "media_connection_status"

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object p2, p0, Lcom/auraudio/music/service/HiByMusicService$i;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 8
    .line 9
    const-string v0, "media_connected"

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    invoke-static {p2, p1}, Lcom/auraudio/music/service/HiByMusicService;->m(Lcom/auraudio/music/service/HiByMusicService;Z)Z

    .line 16
    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/service/HiByMusicService;->D()Lorg/apache/log4j/Logger;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    new-instance p2, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v0, "onReceive: "

    .line 28
    .line 29
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService$i;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 33
    .line 34
    invoke-static {v0}, Lcom/auraudio/music/service/HiByMusicService;->l(Lcom/auraudio/music/service/HiByMusicService;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$i;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 49
    .line 50
    invoke-static {p1}, Lcom/auraudio/music/service/HiByMusicService;->l(Lcom/auraudio/music/service/HiByMusicService;)Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-eqz p1, :cond_0

    .line 55
    .line 56
    iget-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$i;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 57
    .line 58
    invoke-static {p1}, Lcom/auraudio/music/service/HiByMusicService;->c(Lcom/auraudio/music/service/HiByMusicService;)Landroid/os/Handler;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    const/4 p2, 0x1

    .line 63
    invoke-virtual {p1, p2}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 64
    .line 65
    .line 66
    :cond_0
    return-void
.end method
