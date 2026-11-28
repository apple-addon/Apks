.class public LH4/B$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LH4/B;->c(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;

.field public final synthetic b:LH4/B;


# direct methods
.method public constructor <init>(LH4/B;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LH4/B$a;->b:LH4/B;

    .line 2
    .line 3
    iput-object p2, p0, LH4/B$a;->a:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public callback(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V
    .locals 2

    .line 1
    iget-object v0, p0, LH4/B$a;->b:LH4/B;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->loadAllFromCache()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, LH4/B;->a(LH4/B;Ljava/util/List;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LH4/B$a;->a:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;

    .line 11
    .line 12
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
