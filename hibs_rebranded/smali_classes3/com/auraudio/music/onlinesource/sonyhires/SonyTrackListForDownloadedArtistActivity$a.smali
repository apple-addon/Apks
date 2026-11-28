.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity;->stopAllLoadPosition()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity;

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
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity;

    .line 3
    .line 4
    invoke-static {v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity;)Ljava/util/List;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-ge v0, v1, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity;

    .line 15
    .line 16
    invoke-static {v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Ljava/lang/Integer;

    .line 25
    .line 26
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    const/4 v3, 0x3

    .line 31
    invoke-static {v1, v3, v2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity;->z3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity;II)V

    .line 32
    .line 33
    .line 34
    add-int/lit8 v0, v0, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity;

    .line 38
    .line 39
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity;)Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 44
    .line 45
    .line 46
    return-void
.end method
