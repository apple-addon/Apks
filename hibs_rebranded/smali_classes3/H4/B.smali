.class public LH4/B;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static f:LH4/B;


# instance fields
.field public a:I

.field public b:I

.field public c:I

.field public d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            ">;"
        }
    .end annotation
.end field

.field public e:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, LH4/B;->a:I

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    iput v0, p0, LH4/B;->b:I

    .line 9
    .line 10
    const/4 v0, 0x2

    .line 11
    iput v0, p0, LH4/B;->c:I

    .line 12
    .line 13
    new-instance v0, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, LH4/B;->d:Ljava/util/List;

    .line 19
    .line 20
    iget v0, p0, LH4/B;->b:I

    .line 21
    .line 22
    iput v0, p0, LH4/B;->a:I

    .line 23
    .line 24
    return-void
.end method

.method public static synthetic a(LH4/B;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, LH4/B;->d:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static e()LH4/B;
    .locals 1

    .line 1
    sget-object v0, LH4/B;->f:LH4/B;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LH4/B;

    .line 6
    .line 7
    invoke-direct {v0}, LH4/B;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, LH4/B;->f:LH4/B;

    .line 11
    .line 12
    :cond_0
    sget-object v0, LH4/B;->f:LH4/B;

    .line 13
    .line 14
    return-object v0
.end method


# virtual methods
.method public b()Z
    .locals 2

    .line 1
    iget v0, p0, LH4/B;->a:I

    .line 2
    .line 3
    iget v1, p0, LH4/B;->c:I

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public c(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LH4/B$a;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1}, LH4/B$a;-><init>(LH4/B;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getAllStylePlaylist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public d()I
    .locals 1

    .line 1
    iget v0, p0, LH4/B;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public f()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 1

    .line 1
    iget-object v0, p0, LH4/B;->e:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g(I)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 1

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, LH4/B;->d:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-le v0, p1, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LH4/B;->d:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 18
    .line 19
    return-object p1

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    return-object p1
.end method

.method public h()V
    .locals 1

    .line 1
    iget v0, p0, LH4/B;->b:I

    .line 2
    .line 3
    iput v0, p0, LH4/B;->a:I

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, LH4/B;->e:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 7
    .line 8
    return-void
.end method

.method public i(I)V
    .locals 1

    .line 1
    iget v0, p0, LH4/B;->c:I

    .line 2
    .line 3
    iput v0, p0, LH4/B;->a:I

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LH4/B;->g(I)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, LH4/B;->e:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 10
    .line 11
    return-void
.end method
