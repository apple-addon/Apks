.class public final synthetic Lcom/auraudio/music/Activity/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

.field public final synthetic b:Landroid/graphics/Bitmap;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;Landroid/graphics/Bitmap;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/j;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    iput-object p2, p0, Lcom/auraudio/music/Activity/j;->b:Landroid/graphics/Bitmap;

    iput-object p3, p0, Lcom/auraudio/music/Activity/j;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/j;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    iget-object v1, p0, Lcom/auraudio/music/Activity/j;->b:Landroid/graphics/Bitmap;

    iget-object v2, p0, Lcom/auraudio/music/Activity/j;->c:Ljava/lang/String;

    invoke-static {v0, v1, v2}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->z3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;Landroid/graphics/Bitmap;Ljava/lang/String;)V

    return-void
.end method
