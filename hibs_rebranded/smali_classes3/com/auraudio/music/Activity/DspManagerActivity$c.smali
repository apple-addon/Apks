.class public Lcom/auraudio/music/Activity/DspManagerActivity$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/DspManagerActivity;->P3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/DspManagerActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/DspManagerActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$c;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public remove(I)V
    .locals 4

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Lcom/hiby/music/sdk/util/DspUtil;->activatedDsp:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    add-int/lit8 v0, v0, -0x1

    .line 12
    .line 13
    if-lt v0, p1, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v0, v0, Lcom/hiby/music/sdk/util/DspUtil;->activatedDsp:Ljava/util/List;

    .line 20
    .line 21
    invoke-interface {v0, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const-string v1, "enable"

    .line 29
    .line 30
    const/4 v2, 0x0

    .line 31
    invoke-virtual {v0, p1, v1, v2}, Lcom/hiby/music/sdk/util/DspUtil;->SetDspInfoInt(ILjava/lang/String;I)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity$c;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 35
    .line 36
    invoke-static {v0}, Lcom/auraudio/music/Activity/DspManagerActivity;->D3(Lcom/auraudio/music/Activity/DspManagerActivity;)Landroid/os/Handler;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    if-nez v0, :cond_1

    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity$c;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 43
    .line 44
    new-instance v1, Lcom/auraudio/music/Activity/DspManagerActivity$f;

    .line 45
    .line 46
    new-instance v2, Ljava/lang/ref/WeakReference;

    .line 47
    .line 48
    iget-object v3, p0, Lcom/auraudio/music/Activity/DspManagerActivity$c;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 49
    .line 50
    invoke-direct {v2, v3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-direct {v1, v2}, Lcom/auraudio/music/Activity/DspManagerActivity$f;-><init>(Ljava/lang/ref/WeakReference;)V

    .line 54
    .line 55
    .line 56
    invoke-static {v0, v1}, Lcom/auraudio/music/Activity/DspManagerActivity;->E3(Lcom/auraudio/music/Activity/DspManagerActivity;Landroid/os/Handler;)Landroid/os/Handler;

    .line 57
    .line 58
    .line 59
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity$c;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 60
    .line 61
    invoke-static {v0}, Lcom/auraudio/music/Activity/DspManagerActivity;->D3(Lcom/auraudio/music/Activity/DspManagerActivity;)Landroid/os/Handler;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const-wide/16 v1, 0x1f4

    .line 66
    .line 67
    invoke-virtual {v0, p1, v1, v2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 68
    .line 69
    .line 70
    return-void
.end method
