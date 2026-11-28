.class public final synthetic Lcom/auraudio/music/dingfang/Q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$PlayerEventListener;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$PlayerEventListener;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/dingfang/Q;->a:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$PlayerEventListener;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/Q;->a:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$PlayerEventListener;

    invoke-static {v0}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$PlayerEventListener;->b(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$PlayerEventListener;)V

    return-void
.end method
