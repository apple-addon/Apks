.class public Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->initView()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

.field public final synthetic b:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$b;->b:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$b;->a:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onGlobalLayout()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$b;->b:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->L3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)I

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$b;->b:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->J3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x5

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$b;->a:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$b;->b:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-static {v0, v1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->K3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;I)I

    .line 28
    .line 29
    .line 30
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$b;->b:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 31
    .line 32
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$b;->b:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 39
    .line 40
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-interface {v1}, Lt5/G;->getmDatalist()Ljava/util/List;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->J(Ljava/util/List;)V

    .line 49
    .line 50
    .line 51
    :cond_1
    return-void
.end method
