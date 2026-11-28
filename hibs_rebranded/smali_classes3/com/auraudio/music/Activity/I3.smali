.class public final synthetic Lcom/auraudio/music/Activity/I3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/StreamPodcastInfoActivity;

.field public final synthetic b:Landroidx/recyclerview/widget/RecyclerView;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/StreamPodcastInfoActivity;Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/I3;->a:Lcom/auraudio/music/Activity/StreamPodcastInfoActivity;

    iput-object p2, p0, Lcom/auraudio/music/Activity/I3;->b:Landroidx/recyclerview/widget/RecyclerView;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/I3;->a:Lcom/auraudio/music/Activity/StreamPodcastInfoActivity;

    iget-object v1, p0, Lcom/auraudio/music/Activity/I3;->b:Landroidx/recyclerview/widget/RecyclerView;

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/Activity/StreamPodcastInfoActivity;->w3(Lcom/auraudio/music/Activity/StreamPodcastInfoActivity;Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)V

    return-void
.end method
