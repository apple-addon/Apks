.class public Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/view/SeekView$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->y4()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$g;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lcom/auraudio/music/ui/view/SeekView;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$g;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$g;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const v1, 0x7f13026d

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public b(Lcom/auraudio/music/ui/view/SeekView;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/view/SeekView;->setProgress(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public c(Lcom/auraudio/music/ui/view/SeekView;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/ui/view/SeekView;->getProgress()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/view/SeekView;->setProgress(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public d(Lcom/auraudio/music/ui/view/SeekView;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public e(Lcom/auraudio/music/ui/view/SeekView;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/ui/view/SeekView;->getProgress()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, 0x1

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/view/SeekView;->setProgress(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
