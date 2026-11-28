.class public interface abstract Lcom/auraudio/music/datasource/thirdparty/deezer/DeezerService;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/datasource/thirdparty/deezer/DeezerService$Factory;
    }
.end annotation


# static fields
.field public static final BASE_QUERY_ALBUM:Ljava/lang/String; = "search/album"

.field public static final BASE_QUERY_ARTIST:Ljava/lang/String; = "search/artist"

.field public static final BASE_URL:Ljava/lang/String; = "https://api.deezer.com/"


# virtual methods
.method public abstract getAlbum(Ljava/lang/String;)Lretrofit2/Call;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lretrofit2/http/Query;
            value = "q"
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lretrofit2/Call<",
            "Lcom/auraudio/music/datasource/thirdparty/deezer/entity/DeezerResponse;",
            ">;"
        }
    .end annotation

    .annotation runtime Lretrofit2/http/GET;
        value = "search/album&limit=1"
    .end annotation
.end method

.method public abstract getArtistImage(Ljava/lang/String;)Lretrofit2/Call;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lretrofit2/http/Query;
            value = "q"
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lretrofit2/Call<",
            "Lcom/auraudio/music/datasource/thirdparty/deezer/entity/DeezerResponse;",
            ">;"
        }
    .end annotation

    .annotation runtime Lretrofit2/http/GET;
        value = "search/artist&limit=1"
    .end annotation
.end method
