.class public Lcom/auraudio/music/ui/fragment/Z$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/Z;->V1(Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V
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
.field public final synthetic a:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field public final synthetic c:Lcom/auraudio/music/ui/fragment/Z;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/Z;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Z$d;->c:Lcom/auraudio/music/ui/fragment/Z;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/Z$d;->a:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/ui/fragment/Z$d;->b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Integer;)Ljava/lang/Boolean;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z$d;->a:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z$d;->b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->contains(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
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

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/Z$d;->a(Ljava/lang/Integer;)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
