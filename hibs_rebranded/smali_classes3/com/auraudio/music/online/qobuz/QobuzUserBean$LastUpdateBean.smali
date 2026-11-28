.class public Lcom/auraudio/music/online/qobuz/QobuzUserBean$LastUpdateBean;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/online/qobuz/QobuzUserBean;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "LastUpdateBean"
.end annotation


# instance fields
.field private favorite:J

.field private playlist:J

.field private purchase:J


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getFavorite()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$LastUpdateBean;->favorite:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getPlaylist()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$LastUpdateBean;->playlist:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getPurchase()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$LastUpdateBean;->purchase:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public setFavorite(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$LastUpdateBean;->favorite:J

    .line 2
    .line 3
    return-void
.end method

.method public setPlaylist(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$LastUpdateBean;->playlist:J

    .line 2
    .line 3
    return-void
.end method

.method public setPurchase(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$LastUpdateBean;->purchase:J

    .line 2
    .line 3
    return-void
.end method
