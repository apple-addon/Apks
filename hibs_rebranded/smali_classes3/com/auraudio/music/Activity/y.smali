.class public final synthetic Lcom/auraudio/music/Activity/y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/Activity/ArtistInfoActivity$j;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/ArtistInfoActivity;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/ArtistInfoActivity;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/y;->a:Lcom/auraudio/music/Activity/ArtistInfoActivity;

    iput-object p2, p0, Lcom/auraudio/music/Activity/y;->b:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a(Landroid/graphics/Bitmap;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/y;->a:Lcom/auraudio/music/Activity/ArtistInfoActivity;

    iget-object v1, p0, Lcom/auraudio/music/Activity/y;->b:Ljava/lang/String;

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->E3(Lcom/auraudio/music/Activity/ArtistInfoActivity;Ljava/lang/String;Landroid/graphics/Bitmap;)V

    return-void
.end method
