.class public interface abstract Lcom/auraudio/music/online/hifi/HiFiApiService;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final A:Ljava/lang/String; = "ALBUMS"

.field public static final B:Ljava/lang/String; = "ARTISTS"

.field public static final C:Ljava/lang/String; = "PLAYLISTS"

.field public static final a:I = 0x0

.field public static final b:I = 0x191

.field public static final c:I = 0x1771

.field public static final d:I = 0xbb9

.field public static final e:I = -0x14d

.field public static final f:Ljava/lang/String; = "https://auraudioservertest.hiby.com/app/online"

.field public static final g:Ljava/lang/String; = "https://auraudioserver.auraudio.com/app/online"

.field public static final h:Ljava/lang/String;

.field public static final i:Z = false

.field public static final j:Ljava/lang/String; = "https://auraudioserver.auraudio.com/app/online"

.field public static final k:Ljava/lang/String; = "status"

.field public static final l:Ljava/lang/String; = "resourceType"

.field public static final m:Ljava/lang/String; = "channelId"

.field public static final n:Ljava/lang/String; = "id"

.field public static final o:Ljava/lang/String; = "name"

.field public static final p:Ljava/lang/String; = "icon"

.field public static final q:Ljava/lang/String; = "url"

.field public static final r:Ljava/lang/String; = "albums"

.field public static final s:Ljava/lang/String; = "tracks"

.field public static final t:Ljava/lang/String; = "playlists"

.field public static final u:Ljava/lang/String; = "artists"

.field public static final v:Ljava/lang/String; = "resultCode"

.field public static final w:Ljava/lang/String; = "NAME"

.field public static final x:Ljava/lang/String; = "INDEX"

.field public static final y:Ljava/lang/String; = "ASC"

.field public static final z:Ljava/lang/String; = "TRACKS"


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Android"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    sget-object v1, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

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
    sput-object v0, Lcom/auraudio/music/online/hifi/HiFiApiService;->h:Ljava/lang/String;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public abstract requestAlbumDetail(Lokhttp3/RequestBody;)Lja/B;
    .param p1    # Lokhttp3/RequestBody;
        .annotation runtime Lretrofit2/http/Body;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/RequestBody;",
            ")",
            "Lja/B<",
            "Lcom/google/gson/JsonObject;",
            ">;"
        }
    .end annotation

    .annotation runtime Lretrofit2/http/POST;
        value = "https://auraudioserver.auraudio.com/app/online/hifi/getAlbumDetail"
    .end annotation
.end method

.method public abstract requestAlbumList(Lokhttp3/RequestBody;)Lja/B;
    .param p1    # Lokhttp3/RequestBody;
        .annotation runtime Lretrofit2/http/Body;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/RequestBody;",
            ")",
            "Lja/B<",
            "Lcom/google/gson/JsonObject;",
            ">;"
        }
    .end annotation

    .annotation runtime Lretrofit2/http/POST;
        value = "https://auraudioserver.auraudio.com/app/online/hifi/getAlbumList"
    .end annotation
.end method

.method public abstract requestAlbumListByArtist(Lokhttp3/RequestBody;)Lja/B;
    .param p1    # Lokhttp3/RequestBody;
        .annotation runtime Lretrofit2/http/Body;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/RequestBody;",
            ")",
            "Lja/B<",
            "Lcom/google/gson/JsonObject;",
            ">;"
        }
    .end annotation

    .annotation runtime Lretrofit2/http/POST;
        value = "https://auraudioserver.auraudio.com/app/online/hifi/getAlbumListByArtist"
    .end annotation
.end method

.method public abstract requestArtistDetail(Lokhttp3/RequestBody;)Lja/B;
    .param p1    # Lokhttp3/RequestBody;
        .annotation runtime Lretrofit2/http/Body;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/RequestBody;",
            ")",
            "Lja/B<",
            "Lcom/google/gson/JsonObject;",
            ">;"
        }
    .end annotation

    .annotation runtime Lretrofit2/http/POST;
        value = "https://auraudioserver.auraudio.com/app/online/hifi/getArtistDetail"
    .end annotation
.end method

.method public abstract requestArtistGroup(Lokhttp3/RequestBody;)Lja/B;
    .param p1    # Lokhttp3/RequestBody;
        .annotation runtime Lretrofit2/http/Body;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/RequestBody;",
            ")",
            "Lja/B<",
            "Lcom/google/gson/JsonObject;",
            ">;"
        }
    .end annotation

    .annotation runtime Lretrofit2/http/POST;
        value = "https://auraudioserver.auraudio.com/app/online/hifi/getArtistGroupList"
    .end annotation
.end method

.method public abstract requestArtistGroupDetail(Lokhttp3/RequestBody;)Lja/B;
    .param p1    # Lokhttp3/RequestBody;
        .annotation runtime Lretrofit2/http/Body;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/RequestBody;",
            ")",
            "Lja/B<",
            "Lcom/google/gson/JsonObject;",
            ">;"
        }
    .end annotation

    .annotation runtime Lretrofit2/http/POST;
        value = "https://auraudioserver.auraudio.com/app/online/hifi/getArtistGroupDetail"
    .end annotation
.end method

.method public abstract requestFavDetail(Lokhttp3/RequestBody;)Lja/B;
    .param p1    # Lokhttp3/RequestBody;
        .annotation runtime Lretrofit2/http/Body;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/RequestBody;",
            ")",
            "Lja/B<",
            "Lcom/google/gson/JsonObject;",
            ">;"
        }
    .end annotation

    .annotation runtime Lretrofit2/http/POST;
        value = "https://auraudioserver.auraudio.com/app/online/content/interested"
    .end annotation
.end method

.method public abstract requestIndex(Lokhttp3/RequestBody;)Lja/B;
    .param p1    # Lokhttp3/RequestBody;
        .annotation runtime Lretrofit2/http/Body;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/RequestBody;",
            ")",
            "Lja/B<",
            "Lcom/google/gson/JsonObject;",
            ">;"
        }
    .end annotation

    .annotation runtime Lretrofit2/http/POST;
        value = "https://auraudioserver.auraudio.com/app/online/hifi/getIndex"
    .end annotation
.end method

.method public abstract requestMusicDetail(Lokhttp3/RequestBody;)Lja/B;
    .param p1    # Lokhttp3/RequestBody;
        .annotation runtime Lretrofit2/http/Body;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/RequestBody;",
            ")",
            "Lja/B<",
            "Lcom/google/gson/JsonObject;",
            ">;"
        }
    .end annotation

    .annotation runtime Lretrofit2/http/POST;
        value = "https://auraudioserver.auraudio.com/app/online/hifi/getMusicDetail"
    .end annotation
.end method

.method public abstract requestPlaylistDetail(Lokhttp3/RequestBody;)Lja/B;
    .param p1    # Lokhttp3/RequestBody;
        .annotation runtime Lretrofit2/http/Body;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/RequestBody;",
            ")",
            "Lja/B<",
            "Lcom/google/gson/JsonObject;",
            ">;"
        }
    .end annotation

    .annotation runtime Lretrofit2/http/POST;
        value = "https://auraudioserver.auraudio.com/app/online/hifi/getPackDetail"
    .end annotation
.end method

.method public abstract requestPlaylistList(Lokhttp3/RequestBody;)Lja/B;
    .param p1    # Lokhttp3/RequestBody;
        .annotation runtime Lretrofit2/http/Body;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/RequestBody;",
            ")",
            "Lja/B<",
            "Lcom/google/gson/JsonObject;",
            ">;"
        }
    .end annotation

    .annotation runtime Lretrofit2/http/POST;
        value = "https://auraudioserver.auraudio.com/app/online/hifi/getPackList"
    .end annotation
.end method
