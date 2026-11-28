.class public Lcom/auraudio/music/service/HiByMusicService$p;
.super Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/service/HiByMusicService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "p"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/service/HiByMusicService;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/service/HiByMusicService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/service/HiByMusicService$p;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public updatePlaylist()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService$p;->a:Lcom/auraudio/music/service/HiByMusicService;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/service/HiByMusicService;->j(Lcom/auraudio/music/service/HiByMusicService;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
