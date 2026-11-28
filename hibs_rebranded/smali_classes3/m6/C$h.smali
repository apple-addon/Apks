.class public Lm6/C$h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm6/C;->o(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc6/a<",
        "Lc6/b;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public final synthetic b:I

.field public final synthetic c:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/medialist/MediaList;ILandroid/content/Context;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lm6/C$h;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    iput p2, p0, Lm6/C$h;->b:I

    .line 4
    .line 5
    iput-object p3, p0, Lm6/C$h;->c:Landroid/content/Context;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a(Lc6/b;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-class v0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistListBean;

    .line 6
    .line 7
    invoke-static {p1, v0}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistListBean;

    .line 12
    .line 13
    invoke-static {}, Lm6/C;->u()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lm6/C$h;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 17
    .line 18
    iget v1, p0, Lm6/C$h;->b:I

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 25
    .line 26
    new-instance v1, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;

    .line 27
    .line 28
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->itemId:Ljava/lang/String;

    .line 29
    .line 30
    const-string v2, "TRACK"

    .line 31
    .line 32
    invoke-direct {v1, v0, v2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lm6/C$h;->c:Landroid/content/Context;

    .line 36
    .line 37
    invoke-static {v0, v1, p1}, Lm6/C;->h(Landroid/content/Context;Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistListBean;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-static {}, Lm6/C;->u()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lm6/C$h;->a(Lc6/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
