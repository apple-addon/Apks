.class public final synthetic Lcom/auraudio/music/smartplayer/meta/playlist/v3/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:I

.field public final synthetic e:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;

.field public final synthetic f:Z

.field public final synthetic g:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;Ljava/lang/String;ILcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;ZLcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/b;->a:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/b;->b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/b;->c:Ljava/lang/String;

    iput p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/b;->d:I

    iput-object p5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/b;->e:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;

    iput-boolean p6, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/b;->f:Z

    iput-object p7, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/b;->g:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

    iput p8, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/b;->h:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/b;->a:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/b;->b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/b;->c:Ljava/lang/String;

    iget v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/b;->d:I

    iget-object v4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/b;->e:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;

    iget-boolean v5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/b;->f:Z

    iget-object v6, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/b;->g:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

    iget v7, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/b;->h:I

    invoke-static/range {v0 .. v7}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->a(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;Ljava/lang/String;ILcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;ZLcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;I)V

    return-void
.end method
