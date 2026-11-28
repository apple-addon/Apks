.class public Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$k$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$k;->onCheckedChanged(Landroid/widget/CompoundButton;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$k;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$k;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$k$a;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$k;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$k$a;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$k;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$k;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const v2, 0x7f1303e3

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$k$a;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$k;

    .line 20
    .line 21
    iget-object v0, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$k;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 22
    .line 23
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->O3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lcom/kyleduo/switchbutton/SwitchButton;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-virtual {v0, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
