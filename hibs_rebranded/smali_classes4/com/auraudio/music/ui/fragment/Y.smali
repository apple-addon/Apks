.class public final synthetic Lcom/auraudio/music/ui/fragment/Y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/Z;

.field public final synthetic b:Landroidx/recyclerview/widget/RecyclerView$g;

.field public final synthetic c:I

.field public final synthetic d:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

.field public final synthetic e:Landroid/widget/ImageView;

.field public final synthetic f:Landroid/widget/RelativeLayout;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/ui/fragment/Z;Landroidx/recyclerview/widget/RecyclerView$g;ILcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Landroid/widget/ImageView;Landroid/widget/RelativeLayout;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Y;->a:Lcom/auraudio/music/ui/fragment/Z;

    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/Y;->b:Landroidx/recyclerview/widget/RecyclerView$g;

    iput p3, p0, Lcom/auraudio/music/ui/fragment/Y;->c:I

    iput-object p4, p0, Lcom/auraudio/music/ui/fragment/Y;->d:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    iput-object p5, p0, Lcom/auraudio/music/ui/fragment/Y;->e:Landroid/widget/ImageView;

    iput-object p6, p0, Lcom/auraudio/music/ui/fragment/Y;->f:Landroid/widget/RelativeLayout;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Y;->a:Lcom/auraudio/music/ui/fragment/Z;

    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/Y;->b:Landroidx/recyclerview/widget/RecyclerView$g;

    iget v2, p0, Lcom/auraudio/music/ui/fragment/Y;->c:I

    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/Y;->d:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/Y;->e:Landroid/widget/ImageView;

    iget-object v5, p0, Lcom/auraudio/music/ui/fragment/Y;->f:Landroid/widget/RelativeLayout;

    invoke-static/range {v0 .. v5}, Lcom/auraudio/music/ui/fragment/Z;->z1(Lcom/auraudio/music/ui/fragment/Z;Landroidx/recyclerview/widget/RecyclerView$g;ILcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Landroid/widget/ImageView;Landroid/widget/RelativeLayout;)V

    return-void
.end method
