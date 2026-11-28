.class public final synthetic Lcom/auraudio/music/ui/adapters/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

.field public final synthetic b:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;

.field public final synthetic c:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

.field public final synthetic d:Z


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/d;->a:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/d;->b:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;

    iput-object p3, p0, Lcom/auraudio/music/ui/adapters/d;->c:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    iput-boolean p4, p0, Lcom/auraudio/music/ui/adapters/d;->d:Z

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/d;->a:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/d;->b:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;

    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/d;->c:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    iget-boolean v3, p0, Lcom/auraudio/music/ui/adapters/d;->d:Z

    check-cast p1, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$ProxyItemModel;

    invoke-static {v0, v1, v2, v3, p1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->e(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;ZLcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$ProxyItemModel;)V

    return-void
.end method
