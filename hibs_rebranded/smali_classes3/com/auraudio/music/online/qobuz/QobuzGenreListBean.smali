.class public Lcom/auraudio/music/online/qobuz/QobuzGenreListBean;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/online/qobuz/QobuzGenreListBean$GenresBean;,
        Lcom/auraudio/music/online/qobuz/QobuzGenreListBean$ItemBean;
    }
.end annotation


# instance fields
.field private genres:Lcom/auraudio/music/online/qobuz/QobuzGenreListBean$GenresBean;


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
.method public getGenres()Lcom/auraudio/music/online/qobuz/QobuzGenreListBean$GenresBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzGenreListBean;->genres:Lcom/auraudio/music/online/qobuz/QobuzGenreListBean$GenresBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public setGenres(Lcom/auraudio/music/online/qobuz/QobuzGenreListBean$GenresBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/qobuz/QobuzGenreListBean;->genres:Lcom/auraudio/music/online/qobuz/QobuzGenreListBean$GenresBean;

    .line 2
    .line 3
    return-void
.end method
