.class public Lcom/auraudio/music/emby/activity/ServerListActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LK6/b$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/emby/activity/ServerListActivity;->B3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/emby/activity/ServerListActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/emby/activity/ServerListActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/emby/activity/ServerListActivity$b;->a:Lcom/auraudio/music/emby/activity/ServerListActivity;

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
    iget-object p2, p0, Lcom/auraudio/music/emby/activity/ServerListActivity$b;->a:Lcom/auraudio/music/emby/activity/ServerListActivity;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/auraudio/music/emby/activity/ServerListActivity;->y3(Lcom/auraudio/music/emby/activity/ServerListActivity;)Ll5/t0;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-interface {p2, p1, p3}, Ll5/t0;->onItemLongClick(Landroid/view/View;I)V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    return p1
.end method

.method public b(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$E;I)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/emby/activity/ServerListActivity$b;->a:Lcom/auraudio/music/emby/activity/ServerListActivity;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/auraudio/music/emby/activity/ServerListActivity;->y3(Lcom/auraudio/music/emby/activity/ServerListActivity;)Ll5/t0;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-interface {p2, p1, p3}, Ll5/t0;->onItemClick(Landroid/view/View;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
