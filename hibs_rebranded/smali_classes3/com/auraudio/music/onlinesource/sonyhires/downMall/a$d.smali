.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public a:Ljava/lang/String;

.field public b:I

.field public c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;

.field public d:Z

.field public e:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

.field public final synthetic f:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->f:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->d:Z

    .line 8
    .line 9
    iput p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->b:I

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;)Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public b()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->e:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public d()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;

    .line 2
    .line 3
    return-object v0
.end method

.method public f()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->d:Z

    .line 2
    .line 3
    return v0
.end method

.method public g(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->d:Z

    .line 2
    .line 3
    return-void
.end method

.method public h(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->e:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 2
    .line 3
    return-void
.end method

.method public i(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->b:I

    .line 2
    .line 3
    return-void
.end method

.method public j(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public k(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;

    .line 2
    .line 3
    return-void
.end method
