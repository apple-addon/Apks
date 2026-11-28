.class public Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/adapters3/v$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->SetFoucsMoveanditemMove(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$b;->a:Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public FragmentHasChange()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$b;->a:Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->x3(Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;)Lcom/auraudio/music/ui/adapters3/v;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters3/v;->a()Landroidx/fragment/app/Fragment;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    instance-of v1, v0, LM6/Q1;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    const-string v0, "AllSongPlaylistFragment"

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    instance-of v1, v0, LM6/L1;

    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    const-string v0, "ArtistPlaylistFragment"

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    instance-of v1, v0, Lcom/auraudio/music/ui/fragment/P1;

    .line 26
    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    const-string v0, "StylePlaylistFragment"

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    instance-of v0, v0, LM6/G1;

    .line 33
    .line 34
    if-eqz v0, :cond_3

    .line 35
    .line 36
    const-string v0, "AlbumPlaylistFragment"

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_3
    const/4 v0, 0x0

    .line 40
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$b;->a:Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;

    .line 41
    .line 42
    invoke-static {v1}, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->w3(Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;)Lcom/auraudio/music/onlinesource/tidal/b;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$b;->a:Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;

    .line 47
    .line 48
    invoke-static {v2}, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->v3(Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;)Ljava/util/HashMap;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v1, v2, v0}, Lcom/auraudio/music/onlinesource/tidal/b;->o(Ljava/util/HashMap;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method
