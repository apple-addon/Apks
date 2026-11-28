.class public Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/adapters3/r$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/view/View;I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->x3(Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;)Landroid/widget/ImageButton;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->y3(Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;)Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->findFirstVisibleItemPosition()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;

    .line 22
    .line 23
    invoke-static {v1}, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->z3(Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;)Lt5/S;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-interface {v1, p1, p2, v0}, Lt5/S;->onItemClick(Landroid/view/View;II)V

    .line 28
    .line 29
    .line 30
    return-void
.end method
