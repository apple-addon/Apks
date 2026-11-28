.class public Lcom/auraudio/music/Activity/DspManagerActivity$g$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/DspManagerActivity$g;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/DspManagerActivity$g;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/DspManagerActivity$g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$g$a;->a:Lcom/auraudio/music/Activity/DspManagerActivity$g;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onDismiss(Landroid/content/DialogInterface;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/DSPCtrl;->getInstance()Lcom/auraudio/music/tools/DSPCtrl;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/tools/DSPCtrl;->getAllViewlintener()Ljava/util/Map;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p1}, Ljava/util/Map;->clear()V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$g$a;->a:Lcom/auraudio/music/Activity/DspManagerActivity$g;

    .line 13
    .line 14
    iget-object p1, p1, Lcom/auraudio/music/Activity/DspManagerActivity$g;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 15
    .line 16
    invoke-static {p1}, Lcom/auraudio/music/Activity/DspManagerActivity;->C3(Lcom/auraudio/music/Activity/DspManagerActivity;)Lcom/auraudio/music/ui/adapters/DspsAdapter;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$g$a;->a:Lcom/auraudio/music/Activity/DspManagerActivity$g;

    .line 24
    .line 25
    iget-object p1, p1, Lcom/auraudio/music/Activity/DspManagerActivity$g;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 26
    .line 27
    invoke-static {p1}, Lcom/auraudio/music/Activity/DspManagerActivity;->y3(Lcom/auraudio/music/Activity/DspManagerActivity;)Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const/4 v0, 0x1

    .line 32
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setEnableDeleteItem(Z)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$g$a;->a:Lcom/auraudio/music/Activity/DspManagerActivity$g;

    .line 36
    .line 37
    iget-object p1, p1, Lcom/auraudio/music/Activity/DspManagerActivity$g;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 38
    .line 39
    const/4 v0, 0x0

    .line 40
    invoke-static {p1, v0}, Lcom/auraudio/music/Activity/DspManagerActivity;->J3(Lcom/auraudio/music/Activity/DspManagerActivity;Z)Z

    .line 41
    .line 42
    .line 43
    return-void
.end method
