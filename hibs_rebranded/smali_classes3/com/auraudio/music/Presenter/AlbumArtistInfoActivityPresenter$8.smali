.class Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lokhttp3/Call$Factory;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->loadIntro(Ljava/lang/String;Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnIntro;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;

.field final synthetic val$client:Lokhttp3/OkHttpClient;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;Lokhttp3/OkHttpClient;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$8;->val$client:Lokhttp3/OkHttpClient;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public newCall(Lokhttp3/Request;)Lokhttp3/Call;
    .locals 1
    .param p1    # Lokhttp3/Request;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$8;->val$client:Lokhttp3/OkHttpClient;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lokhttp3/OkHttpClient;->newCall(Lokhttp3/Request;)Lokhttp3/Call;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
