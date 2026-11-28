.class public final synthetic Lcom/auraudio/music/Activity/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

.field public final synthetic b:LP6/A;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;LP6/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/Activity/d;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/Activity/d;->b:LP6/A;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/d;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    iget-object v1, p0, Lcom/auraudio/music/Activity/d;->b:LP6/A;

    move-object v2, p1

    move-object v3, p2

    move v4, p3

    move-wide v5, p4

    invoke-static/range {v0 .. v6}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->C3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    return-void
.end method
