.class public Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/adapters3/v$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->SetFoucsMoveanditemMove(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity$b;->a:Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity$b;->a:Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->x3(Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;)Lcom/auraudio/music/ui/adapters3/v;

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
    instance-of v1, v0, Lm6/n;

    .line 12
    .line 13
    if-eqz v1, :cond_3

    .line 14
    .line 15
    check-cast v0, Lm6/n;

    .line 16
    .line 17
    invoke-virtual {v0}, Lm6/n;->getType()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "tracks"

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    const-string v0, "AllSongPlaylistFragment"

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const-string v1, "artists"

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    const-string v0, "ArtistPlaylistFragment"

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    const-string v1, "playlists"

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_2

    .line 50
    .line 51
    const-string v0, "StylePlaylistFragment"

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    const-string v1, "albums"

    .line 55
    .line 56
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_3

    .line 61
    .line 62
    const-string v0, "AlbumPlaylistFragment"

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_3
    const/4 v0, 0x0

    .line 66
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity$b;->a:Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;

    .line 67
    .line 68
    invoke-static {v1}, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->w3(Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;)Lcom/auraudio/music/onlinesource/tidal/c;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity$b;->a:Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;

    .line 73
    .line 74
    invoke-static {v2}, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->v3(Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;)Ljava/util/HashMap;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-virtual {v1, v2, v0}, Lcom/auraudio/music/onlinesource/tidal/c;->n(Ljava/util/HashMap;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    return-void
.end method
