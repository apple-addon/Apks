.class public final synthetic Lcom/auraudio/music/Activity/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Landroid/graphics/Bitmap;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/p;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;

    iput-object p2, p0, Lcom/auraudio/music/Activity/p;->b:Ljava/lang/String;

    iput-object p3, p0, Lcom/auraudio/music/Activity/p;->c:Ljava/lang/String;

    iput-object p4, p0, Lcom/auraudio/music/Activity/p;->d:Landroid/graphics/Bitmap;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/p;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;

    iget-object v1, p0, Lcom/auraudio/music/Activity/p;->b:Ljava/lang/String;

    iget-object v2, p0, Lcom/auraudio/music/Activity/p;->c:Ljava/lang/String;

    iget-object v3, p0, Lcom/auraudio/music/Activity/p;->d:Landroid/graphics/Bitmap;

    invoke-static {v0, v1, v2, v3}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;->b(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;)V

    return-void
.end method
