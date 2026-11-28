.class Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->initCurrentPlayItem(Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/o<",
        "Ljava/lang/Integer;",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

.field final synthetic val$albumInfo:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

.field final synthetic val$audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$4;->this$0:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$4;->val$albumInfo:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$4;->val$audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public apply(Ljava/lang/Integer;)Ljava/lang/Boolean;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$4;->val$albumInfo:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$4;->val$audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->contains(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$4;->apply(Ljava/lang/Integer;)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method
