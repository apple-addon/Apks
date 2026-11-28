.class public final synthetic Lcom/auraudio/music/smartplayer/contentprovider/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/b;->a:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/b;->a:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    check-cast p1, Ljava/util/List;

    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->b(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;)Ljava/lang/Integer;

    move-result-object p1

    return-object p1
.end method
