.class Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->loadCover(ILcom/auraudio/music/smartplayer/model/ItemModel;Landroid/widget/ImageView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Landroid/widget/RelativeLayout;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/o<",
        "Ljava/lang/String;",
        "Ljava/util/List<",
        "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

.field final synthetic val$albumInfo:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$7;->this$0:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$7;->val$albumInfo:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$7;->apply(Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public apply(Ljava/lang/String;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    const/4 p1, 0x0

    const/4 v0, 0x1

    .line 2
    const-class v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    :try_start_0
    new-instance v2, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;

    invoke-direct {v2}, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;-><init>()V

    .line 3
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$7;->val$albumInfo:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->name()Ljava/lang/String;

    move-result-object v3

    iput-object v3, v2, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;->name:Ljava/lang/String;

    .line 4
    invoke-static {}, La5/b;->c()La5/b;

    move-result-object v3

    invoke-virtual {v3, v2}, La5/b;->f(Lcom/auraudio/music/database/entity/local/AlbumConfigModel;)Lcom/auraudio/music/database/entity/local/AlbumConfigModel;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    const-string v3, ""

    if-eqz v2, :cond_0

    :try_start_1
    iget-object v2, v2, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;->coverAudioPath:Ljava/lang/String;

    goto :goto_0

    :catchall_0
    move-exception v2

    goto :goto_1

    :cond_0
    move-object v2, v3

    .line 6
    :goto_0
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_2

    .line 7
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$7;->val$albumInfo:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->getAlbum()Lcom/auraudio/music/smartplayer/meta/Album;

    move-result-object v2

    if-eqz v2, :cond_1

    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$7;->val$albumInfo:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->getAlbum()Lcom/auraudio/music/smartplayer/meta/Album;

    move-result-object v2

    iget-object v3, v2, Lcom/auraudio/music/smartplayer/meta/Album;->coverAudioPath:Ljava/lang/String;

    :cond_1
    move-object v2, v3

    .line 8
    :cond_2
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_3

    .line 9
    new-instance v3, Lcom/activeandroid/query/Select;

    invoke-direct {v3}, Lcom/activeandroid/query/Select;-><init>()V

    invoke-virtual {v3, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    move-result-object v3

    const-string v4, "Path=?"

    new-array v5, v0, [Ljava/lang/Object;

    aput-object v2, v5, p1

    .line 10
    invoke-virtual {v3, v4, v5}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    move-result-object v2

    .line 11
    invoke-virtual {v2, v0}, Lcom/activeandroid/query/From;->limit(I)Lcom/activeandroid/query/From;

    move-result-object v2

    .line 12
    invoke-virtual {v2}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-object p1

    .line 13
    :goto_1
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 14
    :cond_3
    new-instance v2, Lcom/activeandroid/query/Select;

    invoke-direct {v2}, Lcom/activeandroid/query/Select;-><init>()V

    invoke-virtual {v2, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    move-result-object v1

    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$7;->val$albumInfo:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 15
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->name()Ljava/lang/String;

    move-result-object v2

    new-array v0, v0, [Ljava/lang/Object;

    aput-object v2, v0, p1

    const-string p1, "Album=?"

    invoke-virtual {v1, p1, v0}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    move-result-object p1

    const-string v0, "disk_no,track_no,Ascii_Name ASC"

    .line 16
    invoke-virtual {p1, v0}, Lcom/activeandroid/query/From;->orderBy(Ljava/lang/String;)Lcom/activeandroid/query/From;

    move-result-object p1

    .line 17
    invoke-virtual {p1}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    move-result-object p1

    return-object p1
.end method
