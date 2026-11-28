.class public Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/subsonicapi/ISubsonicApi;


# instance fields
.field private api:Lcom/auraudio/subsonicapi/ISubsonicApi;

.field private currentApiVersion:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

.field private isRealProtocolVersion:Z


# direct methods
.method public constructor <init>(Lcom/auraudio/subsonicapi/ISubsonicApi;Lcom/auraudio/subsonicapi/SubsonicAPIVersions;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->currentApiVersion:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->isRealProtocolVersion:Z

    .line 9
    .line 10
    return-void
.end method

.method private checkParamVersion(Ljava/lang/Object;Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->isRealProtocolVersion:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    invoke-direct {p0, p2}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 9
    .line 10
    .line 11
    :cond_1
    return-void
.end method

.method private checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->isRealProtocolVersion:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->currentApiVersion:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-lt v0, p1, :cond_1

    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    new-instance p1, Lcom/auraudio/subsonicapi/ApiNotSupportedException;

    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->currentApiVersion:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 22
    .line 23
    invoke-direct {p1, v0}, Lcom/auraudio/subsonicapi/ApiNotSupportedException;-><init>(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 24
    .line 25
    .line 26
    throw p1
.end method


# virtual methods
.method public addChatMessage(Ljava/lang/String;)Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/SubsonicResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_2_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lcom/auraudio/subsonicapi/ISubsonicApi;->addChatMessage(Ljava/lang/String;)Lretrofit2/Call;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public createBookmark(Ljava/lang/String;JLjava/lang/String;)Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "J",
            "Ljava/lang/String;",
            ")",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/SubsonicResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_9_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 7
    .line 8
    invoke-interface {v0, p1, p2, p3, p4}, Lcom/auraudio/subsonicapi/ISubsonicApi;->createBookmark(Ljava/lang/String;JLjava/lang/String;)Lretrofit2/Call;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public createPlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/SubsonicResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_2_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 7
    .line 8
    invoke-interface {v0, p1, p2, p3}, Lcom/auraudio/subsonicapi/ISubsonicApi;->createPlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lretrofit2/Call;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public createShare(Ljava/util/List;Ljava/lang/String;J)Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/SubsonicResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_6_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 7
    .line 8
    invoke-interface {v0, p1, p2, p3, p4}, Lcom/auraudio/subsonicapi/ISubsonicApi;->createShare(Ljava/util/List;Ljava/lang/String;J)Lretrofit2/Call;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public deleteBookmark(Ljava/lang/String;)Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/SubsonicResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_9_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lcom/auraudio/subsonicapi/ISubsonicApi;->deleteBookmark(Ljava/lang/String;)Lretrofit2/Call;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public deletePlaylist(Ljava/lang/String;)Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/SubsonicResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_2_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lcom/auraudio/subsonicapi/ISubsonicApi;->deletePlaylist(Ljava/lang/String;)Lretrofit2/Call;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public deleteShare(Ljava/lang/String;)Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/SubsonicResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_6_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lcom/auraudio/subsonicapi/ISubsonicApi;->deleteShare(Ljava/lang/String;)Lretrofit2/Call;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public download(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;ZZI)Lretrofit2/Call;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "I",
            "Ljava/lang/String;",
            "I",
            "Ljava/lang/String;",
            "ZZI)",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/SubsonicResponse;",
            ">;"
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    iget-object v1, v0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 3
    .line 4
    move-object v2, p1

    .line 5
    move v3, p2

    .line 6
    move-object v4, p3

    .line 7
    move v5, p4

    .line 8
    move-object v6, p5

    .line 9
    move/from16 v7, p6

    .line 10
    .line 11
    move/from16 v8, p7

    .line 12
    .line 13
    move/from16 v9, p8

    .line 14
    .line 15
    invoke-interface/range {v1 .. v9}, Lcom/auraudio/subsonicapi/ISubsonicApi;->download(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;ZZI)Lretrofit2/Call;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    return-object v1
.end method

.method public getAlbum(Ljava/lang/String;)Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/GetAlbumResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_8_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getAlbum(Ljava/lang/String;)Lretrofit2/Call;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public getAlbumList(Lcom/auraudio/subsonicapi/entity/AlbumListType;IIIILjava/lang/String;Ljava/lang/String;)Lretrofit2/Call;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/subsonicapi/entity/AlbumListType;",
            "IIII",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/GetAlbumListResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    sget-object v1, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_2_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 3
    .line 4
    invoke-direct {p0, v1}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 5
    .line 6
    .line 7
    sget-object v1, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_11_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 8
    .line 9
    move-object/from16 v9, p7

    .line 10
    .line 11
    invoke-direct {p0, v9, v1}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkParamVersion(Ljava/lang/Object;Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 12
    .line 13
    .line 14
    iget-object v2, v0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 15
    .line 16
    move-object v3, p1

    .line 17
    move v4, p2

    .line 18
    move v5, p3

    .line 19
    move v6, p4

    .line 20
    move v7, p5

    .line 21
    move-object/from16 v8, p6

    .line 22
    .line 23
    invoke-interface/range {v2 .. v9}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getAlbumList(Lcom/auraudio/subsonicapi/entity/AlbumListType;IIIILjava/lang/String;Ljava/lang/String;)Lretrofit2/Call;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    return-object v1
.end method

.method public getAlbumList2(Lcom/auraudio/subsonicapi/entity/AlbumListType;IIIILjava/lang/String;Ljava/lang/String;)Lretrofit2/Call;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/subsonicapi/entity/AlbumListType;",
            "IIII",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/GetAlbumList2Response;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    sget-object v1, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_8_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 3
    .line 4
    invoke-direct {p0, v1}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 5
    .line 6
    .line 7
    sget-object v1, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_12_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 8
    .line 9
    move-object/from16 v9, p7

    .line 10
    .line 11
    invoke-direct {p0, v9, v1}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkParamVersion(Ljava/lang/Object;Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 12
    .line 13
    .line 14
    iget-object v2, v0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 15
    .line 16
    move-object v3, p1

    .line 17
    move v4, p2

    .line 18
    move v5, p3

    .line 19
    move v6, p4

    .line 20
    move v7, p5

    .line 21
    move-object/from16 v8, p6

    .line 22
    .line 23
    invoke-interface/range {v2 .. v9}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getAlbumList2(Lcom/auraudio/subsonicapi/entity/AlbumListType;IIIILjava/lang/String;Ljava/lang/String;)Lretrofit2/Call;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    return-object v1
.end method

.method public getArtist(Ljava/lang/String;)Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/GetArtistResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_8_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getArtist(Ljava/lang/String;)Lretrofit2/Call;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public getArtists(Ljava/lang/String;)Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/GetArtistsResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_8_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getArtists(Ljava/lang/String;)Lretrofit2/Call;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public getAvatar(Ljava/lang/String;)Lretrofit2/Call;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/SubsonicResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    sget-object p1, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_8_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    return-object p1
.end method

.method public getBookmarks()Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/SubsonicResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_9_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getBookmarks()Lretrofit2/Call;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public getChatMessages(J)Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/SubsonicResponse;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getChatMessages(J)Lretrofit2/Call;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getCoverArt(Ljava/lang/String;I)Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "I)",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/SubsonicResponse;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getCoverArt(Ljava/lang/String;I)Lretrofit2/Call;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getGenres()Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/GenresResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_9_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getGenres()Lretrofit2/Call;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public getIndexes(Ljava/lang/String;J)Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "J)",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/GetIndexesResponse;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2, p3}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getIndexes(Ljava/lang/String;J)Lretrofit2/Call;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getLicense()Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/LicenseResponse;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getLicense()Lretrofit2/Call;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getLyrics(Ljava/lang/String;Ljava/lang/String;)Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/GetLyricsResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_2_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 7
    .line 8
    invoke-interface {v0, p1, p2}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getLyrics(Ljava/lang/String;Ljava/lang/String;)Lretrofit2/Call;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public getMusicDirectory(Ljava/lang/String;)Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/GetMusicDirectoryResponse;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getMusicDirectory(Ljava/lang/String;)Lretrofit2/Call;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getMusicFolders()Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/MusicFoldersResponse;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getMusicFolders()Lretrofit2/Call;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getPlaylist(Ljava/lang/String;)Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/GetPlaylistResponse;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getPlaylist(Ljava/lang/String;)Lretrofit2/Call;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getPlaylists(Ljava/lang/String;)Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/SubsonicResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_8_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    invoke-direct {p0, p1, v0}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkParamVersion(Ljava/lang/Object;Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getPlaylists(Ljava/lang/String;)Lretrofit2/Call;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public getPodcasts(ZLjava/lang/String;)Lretrofit2/Call;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ljava/lang/String;",
            ")",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/GetPodcastsResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_6_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_9_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 11
    .line 12
    invoke-direct {p0, v0, v1}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkParamVersion(Ljava/lang/Object;Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {p0, p2, v1}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkParamVersion(Ljava/lang/Object;Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 19
    .line 20
    invoke-interface {v0, p1, p2}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getPodcasts(ZLjava/lang/String;)Lretrofit2/Call;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method public getRandomSongs(ILjava/lang/String;IILjava/lang/String;)Lretrofit2/Call;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/String;",
            "II",
            "Ljava/lang/String;",
            ")",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/GetRandomSongsResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_2_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 7
    .line 8
    move v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move v4, p3

    .line 11
    move v5, p4

    .line 12
    move-object v6, p5

    .line 13
    invoke-interface/range {v1 .. v6}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getRandomSongs(ILjava/lang/String;IILjava/lang/String;)Lretrofit2/Call;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public getShares()Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/SubsonicResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_6_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getShares()Lretrofit2/Call;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public getSongs(ILjava/lang/String;)Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/String;",
            ")",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/GetSongsResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_16_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 7
    .line 8
    invoke-interface {v0, p1, p2}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getSongs(ILjava/lang/String;)Lretrofit2/Call;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public getSongsByGenre(Ljava/lang/String;IILjava/lang/String;)Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "II",
            "Ljava/lang/String;",
            ")",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/GetSongsByGenreResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_9_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_12_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 7
    .line 8
    invoke-direct {p0, p4, v0}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkParamVersion(Ljava/lang/Object;Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 12
    .line 13
    invoke-interface {v0, p1, p2, p3, p4}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getSongsByGenre(Ljava/lang/String;IILjava/lang/String;)Lretrofit2/Call;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public getStarred(Ljava/lang/String;)Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/SubsonicResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_8_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_12_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 7
    .line 8
    invoke-direct {p0, p1, v0}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkParamVersion(Ljava/lang/Object;Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getStarred(Ljava/lang/String;)Lretrofit2/Call;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public getStarred2(Ljava/lang/String;)Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/SubsonicResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_8_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_12_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 7
    .line 8
    invoke-direct {p0, p1, v0}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkParamVersion(Ljava/lang/Object;Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getStarred2(Ljava/lang/String;)Lretrofit2/Call;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public getUser(Ljava/lang/String;)Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/GetUserResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_3_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getUser(Ljava/lang/String;)Lretrofit2/Call;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public getVideos()Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/SubsonicResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_8_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getVideos()Lretrofit2/Call;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public jukeboxControl(Lcom/auraudio/subsonicapi/entity/JukeboxAction;IILjava/util/List;F)Lretrofit2/Call;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/subsonicapi/entity/JukeboxAction;",
            "II",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;F)",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/SubsonicResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_2_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_7_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 11
    .line 12
    invoke-direct {p0, v0, v1}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkParamVersion(Ljava/lang/Object;Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 13
    .line 14
    .line 15
    iget-object v2, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 16
    .line 17
    move-object v3, p1

    .line 18
    move v4, p2

    .line 19
    move v5, p3

    .line 20
    move-object v6, p4

    .line 21
    move v7, p5

    .line 22
    invoke-interface/range {v2 .. v7}, Lcom/auraudio/subsonicapi/ISubsonicApi;->jukeboxControl(Lcom/auraudio/subsonicapi/entity/JukeboxAction;IILjava/util/List;F)Lretrofit2/Call;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public ping()Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/SubsonicResponse;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/subsonicapi/ISubsonicApi;->ping()Lretrofit2/Call;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public scrobble(Ljava/lang/String;JZ)Lretrofit2/Call;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "JZ)",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/SubsonicResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_5_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_8_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 11
    .line 12
    invoke-direct {p0, v0, v1}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkParamVersion(Ljava/lang/Object;Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 16
    .line 17
    invoke-interface {v0, p1, p2, p3, p4}, Lcom/auraudio/subsonicapi/ISubsonicApi;->scrobble(Ljava/lang/String;JZ)Lretrofit2/Call;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public search(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIJ)Lretrofit2/Call;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "IIJ)",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/SearchResponse;",
            ">;"
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    iget-object v1, v0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 3
    .line 4
    move-object v2, p1

    .line 5
    move-object v3, p2

    .line 6
    move-object v4, p3

    .line 7
    move-object v5, p4

    .line 8
    move v6, p5

    .line 9
    move/from16 v7, p6

    .line 10
    .line 11
    move-wide/from16 v8, p7

    .line 12
    .line 13
    invoke-interface/range {v1 .. v9}, Lcom/auraudio/subsonicapi/ISubsonicApi;->search(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIJ)Lretrofit2/Call;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    return-object v1
.end method

.method public search2(Ljava/lang/String;IIIIILjava/lang/String;)Lretrofit2/Call;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "IIIII",
            "Ljava/lang/String;",
            ")",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/SearchTwoResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    sget-object v1, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_4_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 3
    .line 4
    invoke-direct {p0, v1}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 5
    .line 6
    .line 7
    sget-object v1, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_12_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 8
    .line 9
    move-object/from16 v9, p7

    .line 10
    .line 11
    invoke-direct {p0, v9, v1}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkParamVersion(Ljava/lang/Object;Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 12
    .line 13
    .line 14
    iget-object v2, v0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 15
    .line 16
    move-object v3, p1

    .line 17
    move v4, p2

    .line 18
    move v5, p3

    .line 19
    move v6, p4

    .line 20
    move v7, p5

    .line 21
    move/from16 v8, p6

    .line 22
    .line 23
    invoke-interface/range {v2 .. v9}, Lcom/auraudio/subsonicapi/ISubsonicApi;->search2(Ljava/lang/String;IIIIILjava/lang/String;)Lretrofit2/Call;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    return-object v1
.end method

.method public search3(Ljava/lang/String;IIIIILjava/lang/String;)Lretrofit2/Call;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "IIIII",
            "Ljava/lang/String;",
            ")",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/SearchThreeResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    sget-object v1, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_8_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 3
    .line 4
    invoke-direct {p0, v1}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 5
    .line 6
    .line 7
    sget-object v1, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_12_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 8
    .line 9
    move-object/from16 v9, p7

    .line 10
    .line 11
    invoke-direct {p0, v9, v1}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkParamVersion(Ljava/lang/Object;Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 12
    .line 13
    .line 14
    iget-object v2, v0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 15
    .line 16
    move-object v3, p1

    .line 17
    move v4, p2

    .line 18
    move v5, p3

    .line 19
    move v6, p4

    .line 20
    move v7, p5

    .line 21
    move/from16 v8, p6

    .line 22
    .line 23
    invoke-interface/range {v2 .. v9}, Lcom/auraudio/subsonicapi/ISubsonicApi;->search3(Ljava/lang/String;IIIIILjava/lang/String;)Lretrofit2/Call;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    return-object v1
.end method

.method public setCurrentApiVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->currentApiVersion:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    return-void
.end method

.method public setRating(Ljava/lang/String;I)Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "I)",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/SubsonicResponse;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lcom/auraudio/subsonicapi/ISubsonicApi;->setRating(Ljava/lang/String;I)Lretrofit2/Call;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public setRealProtocolVersion(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->isRealProtocolVersion:Z

    .line 2
    .line 3
    return-void
.end method

.method public star(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/SubsonicResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_8_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 7
    .line 8
    invoke-interface {v0, p1, p2, p3}, Lcom/auraudio/subsonicapi/ISubsonicApi;->star(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lretrofit2/Call;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public stream(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;ZZI)Lretrofit2/Call;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "I",
            "Ljava/lang/String;",
            "I",
            "Ljava/lang/String;",
            "ZZI)",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/StreamResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    sget-object v2, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_2_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 7
    .line 8
    invoke-direct {p0, v1, v2}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkParamVersion(Ljava/lang/Object;Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 9
    .line 10
    .line 11
    sget-object v1, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_6_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 12
    .line 13
    move-object v5, p3

    .line 14
    invoke-direct {p0, p3, v1}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkParamVersion(Ljava/lang/Object;Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 15
    .line 16
    .line 17
    move-object/from16 v7, p5

    .line 18
    .line 19
    invoke-direct {p0, v7, v1}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkParamVersion(Ljava/lang/Object;Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 20
    .line 21
    .line 22
    invoke-static/range {p6 .. p6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    sget-object v2, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_8_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 27
    .line 28
    invoke-direct {p0, v1, v2}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkParamVersion(Ljava/lang/Object;Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 29
    .line 30
    .line 31
    invoke-static/range {p7 .. p7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    sget-object v2, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_14_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 36
    .line 37
    invoke-direct {p0, v1, v2}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkParamVersion(Ljava/lang/Object;Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 38
    .line 39
    .line 40
    iget-object v2, v0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 41
    .line 42
    move-object v3, p1

    .line 43
    move v4, p2

    .line 44
    move v6, p4

    .line 45
    move/from16 v8, p6

    .line 46
    .line 47
    move/from16 v9, p7

    .line 48
    .line 49
    move/from16 v10, p8

    .line 50
    .line 51
    invoke-interface/range {v2 .. v10}, Lcom/auraudio/subsonicapi/ISubsonicApi;->stream(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;ZZI)Lretrofit2/Call;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    return-object v1
.end method

.method public unstar(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/SubsonicResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_8_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 7
    .line 8
    invoke-interface {v0, p1, p2, p3}, Lcom/auraudio/subsonicapi/ISubsonicApi;->unstar(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lretrofit2/Call;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public updatePlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)Lretrofit2/Call;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;)",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/SubsonicResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_8_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 7
    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move v5, p4

    .line 12
    move-object v6, p5

    .line 13
    move-object v7, p6

    .line 14
    invoke-interface/range {v1 .. v7}, Lcom/auraudio/subsonicapi/ISubsonicApi;->updatePlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)Lretrofit2/Call;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public updateShare(Ljava/lang/String;Ljava/lang/String;J)Lretrofit2/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "J)",
            "Lretrofit2/Call<",
            "Lcom/auraudio/subsonicapi/response/SubsonicResponse;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/auraudio/subsonicapi/ApiNotSupportedException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_6_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->checkVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->api:Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 7
    .line 8
    invoke-interface {v0, p1, p2, p3, p4}, Lcom/auraudio/subsonicapi/ISubsonicApi;->updateShare(Ljava/lang/String;Ljava/lang/String;J)Lretrofit2/Call;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method
