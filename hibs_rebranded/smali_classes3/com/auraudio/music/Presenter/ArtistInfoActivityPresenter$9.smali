.class Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lretrofit2/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;->loadIntro(Ljava/lang/String;Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnIntro;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lretrofit2/Callback<",
        "Lcom/auraudio/music/datasource/thirdparty/lastfm/LastFmArtist;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;

.field final synthetic val$onIntro:Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnIntro;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnIntro;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$9;->this$0:Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$9;->val$onIntro:Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnIntro;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onFailure(Lretrofit2/Call;Ljava/lang/Throwable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lretrofit2/Call<",
            "Lcom/auraudio/music/datasource/thirdparty/lastfm/LastFmArtist;",
            ">;",
            "Ljava/lang/Throwable;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Ljava/lang/Throwable;->printStackTrace()V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$9;->val$onIntro:Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnIntro;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-interface {p1, p2}, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnIntro;->onFailed(Ljava/lang/Throwable;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onResponse(Lretrofit2/Call;Lretrofit2/Response;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lretrofit2/Call<",
            "Lcom/auraudio/music/datasource/thirdparty/lastfm/LastFmArtist;",
            ">;",
            "Lretrofit2/Response<",
            "Lcom/auraudio/music/datasource/thirdparty/lastfm/LastFmArtist;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lretrofit2/Response;->isSuccessful()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_1

    .line 6
    .line 7
    new-instance p1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v0, "Request failed with code: "

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {p2}, Lretrofit2/Response;->code()I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$9;->val$onIntro:Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnIntro;

    .line 32
    .line 33
    if-eqz p1, :cond_0

    .line 34
    .line 35
    new-instance p2, Ljava/lang/Throwable;

    .line 36
    .line 37
    const-string v0, "response is fail"

    .line 38
    .line 39
    invoke-direct {p2, v0}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-interface {p1, p2}, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnIntro;->onFailed(Ljava/lang/Throwable;)V

    .line 43
    .line 44
    .line 45
    :cond_0
    return-void

    .line 46
    :cond_1
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    check-cast p1, Lcom/auraudio/music/datasource/thirdparty/lastfm/LastFmArtist;

    .line 51
    .line 52
    if-eqz p1, :cond_2

    .line 53
    .line 54
    :try_start_0
    iget-object p2, p0, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$9;->val$onIntro:Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnIntro;

    .line 55
    .line 56
    if-eqz p2, :cond_2

    .line 57
    .line 58
    iget-object p1, p1, Lcom/auraudio/music/datasource/thirdparty/lastfm/LastFmArtist;->artist:Lcom/auraudio/music/datasource/thirdparty/lastfm/Artist;

    .line 59
    .line 60
    iget-object p1, p1, Lcom/auraudio/music/datasource/thirdparty/lastfm/Artist;->bio:Lcom/auraudio/music/datasource/thirdparty/lastfm/Bio;

    .line 61
    .line 62
    iget-object p1, p1, Lcom/auraudio/music/datasource/thirdparty/lastfm/Bio;->content:Ljava/lang/String;

    .line 63
    .line 64
    invoke-interface {p2, p1}, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnIntro;->onSuccess(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :catchall_0
    move-exception p1

    .line 69
    goto :goto_0

    .line 70
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$9;->val$onIntro:Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnIntro;

    .line 71
    .line 72
    if-eqz p1, :cond_3

    .line 73
    .line 74
    new-instance p2, Ljava/lang/Throwable;

    .line 75
    .line 76
    const-string v0, "lastFmArtist is null"

    .line 77
    .line 78
    invoke-direct {p2, v0}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-interface {p1, p2}, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnIntro;->onFailed(Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 86
    .line 87
    .line 88
    iget-object p1, p0, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$9;->val$onIntro:Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnIntro;

    .line 89
    .line 90
    if-eqz p1, :cond_3

    .line 91
    .line 92
    new-instance p2, Ljava/lang/Throwable;

    .line 93
    .line 94
    const-string v0, "artist is null"

    .line 95
    .line 96
    invoke-direct {p2, v0}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-interface {p1, p2}, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnIntro;->onFailed(Ljava/lang/Throwable;)V

    .line 100
    .line 101
    .line 102
    :cond_3
    :goto_1
    return-void
.end method
