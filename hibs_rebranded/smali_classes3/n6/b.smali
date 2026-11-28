.class public Ln6/b;
.super Ln6/a;
.source "SourceFile"


# static fields
.field public static final g:Ljava/lang/String; = "TidalFavPlaylistRequest"

.field public static final h:Ljava/lang/String; = "TidalFavPlaylistRequest"


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ln6/a;-><init>(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public b(Landroid/content/Context;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const v0, 0x7f130447

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public c()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "TidalFavPlaylistRequest"

    .line 2
    .line 3
    return-object v0
.end method

.method public d()Ljava/lang/reflect/Type;
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavPlaylistListBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public f()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public h(IILn6/a$a;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getInstance()Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance p2, Ln6/b$a;

    .line 6
    .line 7
    invoke-direct {p2, p0, p3}, Ln6/b$a;-><init>(Ln6/b;Ln6/a$a;)V

    .line 8
    .line 9
    .line 10
    const-string p3, "10"

    .line 11
    .line 12
    const-string v0, "0"

    .line 13
    .line 14
    invoke-virtual {p1, p3, v0, p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getAllFavPlaylist(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public request(Ln6/a$a;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->isHighMemory(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/16 v0, 0xa

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x5

    .line 15
    :goto_0
    const/4 v1, 0x0

    .line 16
    invoke-virtual {p0, v0, v1, p1}, Ln6/b;->h(IILn6/a$a;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
