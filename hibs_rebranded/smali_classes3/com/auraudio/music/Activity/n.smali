.class public final synthetic Lcom/auraudio/music/Activity/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/n;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/n;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;

    invoke-static {v0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;->d(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;)V

    return-void
.end method
