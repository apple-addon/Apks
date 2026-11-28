.class public Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$e;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->a()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$e;->a:Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$e;->a:Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->d(Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;)Lretrofit2/Retrofit;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-class v1, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$MusicCoverAndLrcService;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$MusicCoverAndLrcService;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$e;->a:Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;

    .line 16
    .line 17
    invoke-static {v1, v0}, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->e(Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$MusicCoverAndLrcService;)Lretrofit2/Call;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v1, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$e$a;

    .line 22
    .line 23
    invoke-direct {v1, p0}, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$e$a;-><init>(Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$e;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {v0, v1}, Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V

    .line 27
    .line 28
    .line 29
    invoke-super {p0}, Ljava/lang/Thread;->run()V

    .line 30
    .line 31
    .line 32
    return-void
.end method
