.class public LF6/e;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:Lcom/auraudio/music/smartplayer/meta/AudioItem;

.field public d:Ljava/io/File;

.field public e:Lcom/auraudio/music/smartplayer/meta/Album;

.field public f:Ljava/lang/String;

.field public g:Z

.field public h:Lcom/auraudio/music/tools/GetSmbFile;

.field public i:J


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
    iput-boolean v0, p0, LF6/e;->g:Z

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public a()J
    .locals 2

    .line 1
    iget-wide v0, p0, LF6/e;->i:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public b()Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 1

    .line 1
    iget-object v0, p0, LF6/e;->c:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()Ljava/io/File;
    .locals 1

    .line 1
    iget-object v0, p0, LF6/e;->d:Ljava/io/File;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LF6/e;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LF6/e;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public f()Lcom/auraudio/music/tools/GetSmbFile;
    .locals 1

    .line 1
    iget-object v0, p0, LF6/e;->h:Lcom/auraudio/music/tools/GetSmbFile;

    .line 2
    .line 3
    return-object v0
.end method

.method public g(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, LF6/e;->i:J

    .line 2
    .line 3
    return-void
.end method

.method public h(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF6/e;->c:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 2
    .line 3
    return-void
.end method

.method public i(Ljava/io/File;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF6/e;->d:Ljava/io/File;

    .line 2
    .line 3
    return-void
.end method

.method public j(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF6/e;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public k(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF6/e;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public l(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF6/e;->f:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public m(Lcom/auraudio/music/tools/GetSmbFile;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF6/e;->h:Lcom/auraudio/music/tools/GetSmbFile;

    .line 2
    .line 3
    return-void
.end method
