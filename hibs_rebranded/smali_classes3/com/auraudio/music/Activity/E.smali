.class public final synthetic Lcom/auraudio/music/Activity/E;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/Activity/ArtistInfoActivity$j;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/ArtistInfoActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/ArtistInfoActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/E;->a:Lcom/auraudio/music/Activity/ArtistInfoActivity;

    return-void
.end method


# virtual methods
.method public final a(Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/E;->a:Lcom/auraudio/music/Activity/ArtistInfoActivity;

    invoke-static {v0, p1}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->v3(Lcom/auraudio/music/Activity/ArtistInfoActivity;Landroid/graphics/Bitmap;)V

    return-void
.end method
