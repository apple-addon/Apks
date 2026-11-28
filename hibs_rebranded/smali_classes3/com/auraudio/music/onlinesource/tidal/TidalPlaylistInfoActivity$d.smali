.class public Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo6/g$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->U3(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$d;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onOptionClick(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$d;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->w3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)Lp6/d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lp6/d;->o()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "playlists"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$d;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 20
    .line 21
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->w3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)Lp6/d;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lp6/d;->c()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$d;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 32
    .line 33
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->P3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$d;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 38
    .line 39
    invoke-static {v2}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->w3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)Lp6/d;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v2}, Lp6/d;->p()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    const/16 v3, 0x9

    .line 48
    .line 49
    invoke-static {v0, v3, v1, p1, v2}, Lm6/C;->a0(Landroid/content/Context;ILcom/auraudio/music/smartplayer/medialist/MediaList;ILjava/lang/String;)V

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$d;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 54
    .line 55
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->w3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)Lp6/d;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {v0}, Lp6/d;->o()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    const-string v1, "albums"

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-nez v0, :cond_2

    .line 70
    .line 71
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$d;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 72
    .line 73
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->w3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)Lp6/d;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {v0}, Lp6/d;->o()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    const-string v1, "ALBUMS"

    .line 82
    .line 83
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-eqz v0, :cond_1

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$d;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 91
    .line 92
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->P3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-static {v0, v1, p1}, Lm6/C;->c0(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 97
    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$d;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 101
    .line 102
    const/16 v1, 0xa

    .line 103
    .line 104
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->P3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-static {v0, v1, v2, p1}, Lm6/C;->Z(Landroid/content/Context;ILcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 109
    .line 110
    .line 111
    :goto_1
    return-void
.end method
