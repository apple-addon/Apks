.class public final synthetic Lcom/auraudio/music/ui/fragment/T;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/Z;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

.field public final synthetic c:Landroidx/recyclerview/widget/RecyclerView$g;

.field public final synthetic d:I

.field public final synthetic e:Landroid/widget/ImageView;

.field public final synthetic f:Landroid/widget/RelativeLayout;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/ui/fragment/Z;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Landroidx/recyclerview/widget/RecyclerView$g;ILandroid/widget/ImageView;Landroid/widget/RelativeLayout;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/T;->a:Lcom/auraudio/music/ui/fragment/Z;

    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/T;->b:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    iput-object p3, p0, Lcom/auraudio/music/ui/fragment/T;->c:Landroidx/recyclerview/widget/RecyclerView$g;

    iput p4, p0, Lcom/auraudio/music/ui/fragment/T;->d:I

    iput-object p5, p0, Lcom/auraudio/music/ui/fragment/T;->e:Landroid/widget/ImageView;

    iput-object p6, p0, Lcom/auraudio/music/ui/fragment/T;->f:Landroid/widget/RelativeLayout;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/T;->a:Lcom/auraudio/music/ui/fragment/Z;

    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/T;->b:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/T;->c:Landroidx/recyclerview/widget/RecyclerView$g;

    iget v3, p0, Lcom/auraudio/music/ui/fragment/T;->d:I

    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/T;->e:Landroid/widget/ImageView;

    iget-object v5, p0, Lcom/auraudio/music/ui/fragment/T;->f:Landroid/widget/RelativeLayout;

    invoke-static/range {v0 .. v5}, Lcom/auraudio/music/ui/fragment/Z;->A1(Lcom/auraudio/music/ui/fragment/Z;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Landroidx/recyclerview/widget/RecyclerView$g;ILandroid/widget/ImageView;Landroid/widget/RelativeLayout;)V

    return-void
.end method
