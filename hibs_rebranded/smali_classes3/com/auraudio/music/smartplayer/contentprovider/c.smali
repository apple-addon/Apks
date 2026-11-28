.class public final synthetic Lcom/auraudio/music/smartplayer/contentprovider/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/c;->a:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/c;->a:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;

    check-cast p1, Ljava/lang/Integer;

    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->a(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;Ljava/lang/Integer;)V

    return-void
.end method
