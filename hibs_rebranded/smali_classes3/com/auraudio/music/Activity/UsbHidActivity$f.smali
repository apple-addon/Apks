.class public Lcom/auraudio/music/Activity/UsbHidActivity$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/UsbHidActivity;->initUI()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroid/widget/CompoundButton;

.field public final synthetic c:Lcom/auraudio/music/Activity/UsbHidActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/UsbHidActivity;ILandroid/widget/CompoundButton;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$f;->c:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/Activity/UsbHidActivity$f;->a:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/Activity/UsbHidActivity$f;->b:Landroid/widget/CompoundButton;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Activity/UsbHidActivity$f;Landroid/widget/CompoundButton;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/UsbHidActivity$f;->c(Landroid/widget/CompoundButton;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Activity/UsbHidActivity$f;ILandroid/widget/CompoundButton;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/UsbHidActivity$f;->d(ILandroid/widget/CompoundButton;)V

    return-void
.end method


# virtual methods
.method public final synthetic c(Landroid/widget/CompoundButton;Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity$f;->c:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lcom/auraudio/music/Activity/UsbHidActivity;->O3(Lcom/auraudio/music/Activity/UsbHidActivity;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity$f;->c:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/auraudio/music/Activity/UsbHidActivity;->N3(Lcom/auraudio/music/Activity/UsbHidActivity;)Lcom/auraudio/music/Activity/UsbHidActivity$m;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget v0, v0, Lcom/auraudio/music/Activity/UsbHidActivity$m;->e:I

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    invoke-virtual {p1, v0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity$f;->c:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 25
    .line 26
    invoke-static {v0, v2}, Lcom/auraudio/music/Activity/UsbHidActivity;->O3(Lcom/auraudio/music/Activity/UsbHidActivity;Z)Z

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 30
    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    new-instance v0, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    invoke-static {}, Lcom/auraudio/music/tools/ResourcesUtil;->getInstance()Lcom/auraudio/music/tools/ResourcesUtil;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v1, v2}, Lcom/auraudio/music/tools/ResourcesUtil;->getResources(Landroid/content/Context;)Landroid/content/res/Resources;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    const v2, 0x7f13035f

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, ":"

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public final synthetic d(ILandroid/widget/CompoundButton;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity$f;->c:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/UsbHidActivity;->N3(Lcom/auraudio/music/Activity/UsbHidActivity;)Lcom/auraudio/music/Activity/UsbHidActivity$m;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput p1, v0, Lcom/auraudio/music/Activity/UsbHidActivity$m;->e:I

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-virtual {p2, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const p2, 0x7f13028f

    .line 18
    .line 19
    .line 20
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public onFaild(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity$f;->b:Landroid/widget/CompoundButton;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Activity/q4;

    .line 4
    .line 5
    invoke-direct {v1, p0, v0, p1}, Lcom/auraudio/music/Activity/q4;-><init>(Lcom/auraudio/music/Activity/UsbHidActivity$f;Landroid/widget/CompoundButton;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {v1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onSuccess()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity$f;->a:I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$f;->b:Landroid/widget/CompoundButton;

    .line 4
    .line 5
    new-instance v2, Lcom/auraudio/music/Activity/r4;

    .line 6
    .line 7
    invoke-direct {v2, p0, v0, v1}, Lcom/auraudio/music/Activity/r4;-><init>(Lcom/auraudio/music/Activity/UsbHidActivity$f;ILandroid/widget/CompoundButton;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v2}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
