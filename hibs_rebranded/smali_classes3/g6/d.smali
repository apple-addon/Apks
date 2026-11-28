.class public Lg6/d;
.super Ln6/a;
.source "SourceFile"


# static fields
.field public static final k:Ljava/lang/String; = "QobuzFeaturedPlaylistsRequest"


# instance fields
.field public g:Ljava/lang/String;

.field public h:Ljava/lang/String;

.field public i:Landroid/view/View;

.field public j:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 7
    invoke-direct {p0, p1}, Ln6/a;-><init>(I)V

    .line 8
    const-string p1, "editor-picks"

    iput-object p1, p0, Lg6/d;->g:Ljava/lang/String;

    .line 9
    const-string p1, "Qobuz Playlists"

    iput-object p1, p0, Lg6/d;->h:Ljava/lang/String;

    const/4 p1, -0x1

    .line 10
    iput p1, p0, Lg6/d;->j:I

    return-void
.end method

.method public constructor <init>(ILjava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 11
    invoke-direct {p0, p1}, Ln6/a;-><init>(I)V

    const/4 p1, -0x1

    .line 12
    iput p1, p0, Lg6/d;->j:I

    .line 13
    iput-object p2, p0, Lg6/d;->g:Ljava/lang/String;

    .line 14
    iput-object p3, p0, Lg6/d;->h:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/view/View;Ljava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Ln6/a;-><init>(I)V

    .line 3
    const-string v0, "Qobuz Playlists"

    iput-object v0, p0, Lg6/d;->h:Ljava/lang/String;

    const/4 v0, -0x1

    .line 4
    iput v0, p0, Lg6/d;->j:I

    .line 5
    iput-object p1, p0, Lg6/d;->i:Landroid/view/View;

    .line 6
    iput-object p2, p0, Lg6/d;->g:Ljava/lang/String;

    return-void
.end method

.method public static synthetic j(Lg6/d;I)I
    .locals 0

    .line 1
    iput p1, p0, Lg6/d;->j:I

    .line 2
    .line 3
    return p1
.end method


# virtual methods
.method public b(Landroid/content/Context;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p1, p0, Lg6/d;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public c()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "QobuzFeaturedPlaylistsRequest_"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lg6/d;->g:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method

.method public d()Ljava/lang/reflect/Type;
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lg6/d;->i:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public h(IILn6/a$a;)V
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    const-string p1, ""

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const/4 p2, 0x1

    .line 34
    iput p2, p0, Lg6/d;->j:I

    .line 35
    .line 36
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->getInstance()Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    iget-object v1, p0, Lg6/d;->g:Ljava/lang/String;

    .line 41
    .line 42
    new-instance v2, Lg6/d$a;

    .line 43
    .line 44
    invoke-direct {v2, p0, p3}, Lg6/d$a;-><init>(Lg6/d;Ln6/a$a;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2, v1, v0, p1, v2}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->getFeaturedPlaylists(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public request(Ln6/a$a;)V
    .locals 2

    .line 1
    const/16 v0, 0x14

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1, p1}, Lg6/d;->h(IILn6/a$a;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method
