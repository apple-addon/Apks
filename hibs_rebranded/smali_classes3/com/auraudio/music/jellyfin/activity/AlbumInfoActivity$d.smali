.class public Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LK6/b$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity;->H3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity$d;->a:Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$E;I)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    return p1
.end method

.method public b(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$E;I)V
    .locals 6

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity$d;->a:Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity;->C3(Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity;)Lz5/X0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const-wide/16 v4, 0x0

    .line 9
    .line 10
    move-object v2, p1

    .line 11
    move v3, p3

    .line 12
    invoke-interface/range {v0 .. v5}, Lt5/p;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
