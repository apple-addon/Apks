.class public LH4/y;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static f:LH4/y;


# instance fields
.field public a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            ">;"
        }
    .end annotation
.end field

.field public b:I

.field public c:I

.field public d:I

.field public e:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, LH4/y;->b:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, LH4/y;->c:I

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    iput v0, p0, LH4/y;->d:I

    .line 12
    .line 13
    const/4 v0, 0x2

    .line 14
    iput v0, p0, LH4/y;->e:I

    .line 15
    .line 16
    return-void
.end method

.method public static synthetic a(LH4/y;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, LH4/y;->a:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static f()LH4/y;
    .locals 1

    .line 1
    sget-object v0, LH4/y;->f:LH4/y;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LH4/y;

    .line 6
    .line 7
    invoke-direct {v0}, LH4/y;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, LH4/y;->f:LH4/y;

    .line 11
    .line 12
    :cond_0
    sget-object v0, LH4/y;->f:LH4/y;

    .line 13
    .line 14
    return-object v0
.end method


# virtual methods
.method public b()Z
    .locals 2

    .line 1
    iget v0, p0, LH4/y;->c:I

    .line 2
    .line 3
    iget v1, p0, LH4/y;->e:I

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
    new-instance v1, LH4/y$a;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1}, LH4/y$a;-><init>(LH4/y;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getAllPlaylistPersist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public d()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 2

    .line 1
    iget v0, p0, LH4/y;->c:I

    .line 2
    .line 3
    iget v1, p0, LH4/y;->e:I

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    return-object v0

    .line 9
    :cond_0
    iget-object v0, p0, LH4/y;->a:Ljava/util/List;

    .line 10
    .line 11
    iget v1, p0, LH4/y;->b:I

    .line 12
    .line 13
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 18
    .line 19
    return-object v0
.end method

.method public e()I
    .locals 1

    .line 1
    iget v0, p0, LH4/y;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public g()V
    .locals 1

    .line 1
    iget v0, p0, LH4/y;->d:I

    .line 2
    .line 3
    iput v0, p0, LH4/y;->c:I

    .line 4
    .line 5
    const/4 v0, -0x1

    .line 6
    iput v0, p0, LH4/y;->b:I

    .line 7
    .line 8
    return-void
.end method

.method public h(I)V
    .locals 1

    .line 1
    iget v0, p0, LH4/y;->e:I

    .line 2
    .line 3
    iput v0, p0, LH4/y;->c:I

    .line 4
    .line 5
    iput p1, p0, LH4/y;->b:I

    .line 6
    .line 7
    return-void
.end method
