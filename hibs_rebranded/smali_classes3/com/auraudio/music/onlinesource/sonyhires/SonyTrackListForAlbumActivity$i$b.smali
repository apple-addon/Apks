.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$i$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$i;->onAudioStarted(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$i;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$i$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$i;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$i$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$i;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$i;->b:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->A3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)Li6/h;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$i$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$i;

    .line 12
    .line 13
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$i;->b:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->E3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$i$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$i;

    .line 19
    .line 20
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$i;->b:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 21
    .line 22
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->F3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method
