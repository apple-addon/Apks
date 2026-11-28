.class public Lcom/auraudio/music/service/HiByMusicService$h$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR4/e$f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/service/HiByMusicService$h;->onPlayFromMediaId(Ljava/lang/String;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/service/HiByMusicService$h;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/service/HiByMusicService$h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$h$a;->a:Lcom/auraudio/music/service/HiByMusicService$h;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Z)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$h$a;->a:Lcom/auraudio/music/service/HiByMusicService$h;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/service/HiByMusicService$h;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 4
    .line 5
    invoke-static {p1}, Lcom/auraudio/music/service/HiByMusicService;->c(Lcom/auraudio/music/service/HiByMusicService;)Landroid/os/Handler;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/4 v0, 0x1

    .line 10
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 11
    .line 12
    .line 13
    return-void
.end method
