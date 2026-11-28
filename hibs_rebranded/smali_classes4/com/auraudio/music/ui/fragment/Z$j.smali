.class public Lcom/auraudio/music/ui/fragment/Z$j;
.super Landroidx/recyclerview/widget/RecyclerView$t;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/Z;->X1()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/Z;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/Z;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Z$j;->a:Lcom/auraudio/music/ui/fragment/Z;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$t;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onScrollStateChanged(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z$j;->a:Lcom/auraudio/music/ui/fragment/Z;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/Z;->N1(Lcom/auraudio/music/ui/fragment/Z;)Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p1, v0, p2}, Lcom/auraudio/music/ui/widgets/PlayPositioningView;->onScrollStateChanged(Landroid/widget/AbsListView;I)V

    .line 9
    .line 10
    .line 11
    if-eqz p2, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    if-ne p2, p1, :cond_1

    .line 15
    .line 16
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z$j;->a:Lcom/auraudio/music/ui/fragment/Z;

    .line 17
    .line 18
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/Z;->O1(Lcom/auraudio/music/ui/fragment/Z;)V

    .line 19
    .line 20
    .line 21
    :cond_1
    return-void
.end method
