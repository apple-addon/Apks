.class public Lcom/auraudio/music/ui/fragment/H$j$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/H$j;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/H$j;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/H$j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/H$j$a;->a:Lcom/auraudio/music/ui/fragment/H$j;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFailed()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H$j$a;->a:Lcom/auraudio/music/ui/fragment/H$j;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/H$j;->a:Lcom/auraudio/music/ui/fragment/H;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/H;->r2(Lcom/auraudio/music/ui/fragment/H;)Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onSuccess()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H$j$a;->a:Lcom/auraudio/music/ui/fragment/H$j;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/H$j;->a:Lcom/auraudio/music/ui/fragment/H;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-static {v1, v0}, Lcom/hiby/music/sdk/uat/SmartUAT;->setUatSwitch(ZLandroid/content/Context;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
