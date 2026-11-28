.class public final synthetic Lcom/auraudio/music/tools/Q0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$IRandomModeNextPosGetter;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/tools/NextToPlayManager;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/tools/NextToPlayManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/tools/Q0;->a:Lcom/auraudio/music/tools/NextToPlayManager;

    return-void
.end method


# virtual methods
.method public final nextPos(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/Q0;->a:Lcom/auraudio/music/tools/NextToPlayManager;

    invoke-static {v0, p1, p2}, Lcom/auraudio/music/tools/NextToPlayManager;->b(Lcom/auraudio/music/tools/NextToPlayManager;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;I)I

    move-result p1

    return p1
.end method
