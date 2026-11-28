.class public Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity$d;
.super Landroidx/recyclerview/widget/RecyclerView$t;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity;->I3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

.field public final synthetic b:Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity;Lcom/auraudio/music/ui/widgets/PlayPositioningView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity$d;->b:Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity$d;->a:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 4
    .line 5
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$t;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onScrollStateChanged(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/jellyfin/activity/GenreInfoActivity$d;->a:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, v0, p2}, Lcom/auraudio/music/ui/widgets/PlayPositioningView;->onScrollStateChanged(Landroid/widget/AbsListView;I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method
