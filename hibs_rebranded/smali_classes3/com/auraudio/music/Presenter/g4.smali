.class public final synthetic Lcom/auraudio/music/Presenter/g4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter$1;

.field public final synthetic b:Lcom/auraudio/subsonicapi/response/GetAlbumResponse;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter$1;Lcom/auraudio/subsonicapi/response/GetAlbumResponse;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/g4;->a:Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter$1;

    iput-object p2, p0, Lcom/auraudio/music/Presenter/g4;->b:Lcom/auraudio/subsonicapi/response/GetAlbumResponse;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/g4;->a:Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter$1;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/g4;->b:Lcom/auraudio/subsonicapi/response/GetAlbumResponse;

    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter$1;->b(Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter$1;Lcom/auraudio/subsonicapi/response/GetAlbumResponse;)V

    return-void
.end method
