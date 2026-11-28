.class public final synthetic Lcom/auraudio/music/ui/adapters/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

.field public final synthetic b:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$ProxyItemModel;

.field public final synthetic c:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;

.field public final synthetic d:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

.field public final synthetic e:Z


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$ProxyItemModel;Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/b;->a:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/b;->b:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$ProxyItemModel;

    iput-object p3, p0, Lcom/auraudio/music/ui/adapters/b;->c:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;

    iput-object p4, p0, Lcom/auraudio/music/ui/adapters/b;->d:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    iput-boolean p5, p0, Lcom/auraudio/music/ui/adapters/b;->e:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/b;->a:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/b;->b:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$ProxyItemModel;

    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/b;->c:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;

    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/b;->d:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    iget-boolean v4, p0, Lcom/auraudio/music/ui/adapters/b;->e:Z

    invoke-static {v0, v1, v2, v3, v4}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->f(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$ProxyItemModel;Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Z)V

    return-void
.end method
