.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$j$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$j;->onError(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$j;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$j$f;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$j;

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
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$j$f;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$j;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$j;->b:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;->C3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;)Li6/g;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$j$f;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$j;

    .line 12
    .line 13
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$j;->b:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 14
    .line 15
    const/4 v1, 0x3

    .line 16
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;->J3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;)I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;->E3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;II)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method
