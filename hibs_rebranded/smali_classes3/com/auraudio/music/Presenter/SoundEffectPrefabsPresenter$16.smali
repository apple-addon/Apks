.class Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$16;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$OnDialogActionCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->saveMsebDataToLocalFile(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

.field final synthetic val$filePath:Ljava/lang/String;

.field final synthetic val$finalDatalist:Ljava/util/List;

.field final synthetic val$finalDescription:Ljava/lang/String;

.field final synthetic val$finalDevice:Ljava/lang/String;

.field final synthetic val$finalRange:I

.field final synthetic val$s:Lcom/auraudio/music/soundeffect/SoundEffectConfig;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$16;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$16;->val$filePath:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$16;->val$s:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$16;->val$finalDevice:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$16;->val$finalDescription:Ljava/lang/String;

    .line 10
    .line 11
    iput p6, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$16;->val$finalRange:I

    .line 12
    .line 13
    iput-object p7, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$16;->val$finalDatalist:Ljava/util/List;

    .line 14
    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$16;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$16;->lambda$onConfirm$0(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private synthetic lambda$onConfirm$0(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$16;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 4
    .line 5
    invoke-static {v0, p1, p2}, LP6/l0;->d(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onCancel()V
    .locals 0

    return-void
.end method

.method public onConfirm()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$16;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$16;->val$filePath:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$16;->val$s:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$16;->val$finalDevice:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$16;->val$finalDescription:Ljava/lang/String;

    .line 10
    .line 11
    iget v5, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$16;->val$finalRange:I

    .line 12
    .line 13
    iget-object v6, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$16;->val$finalDatalist:Ljava/util/List;

    .line 14
    .line 15
    invoke-static/range {v0 .. v6}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->access$200(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$16;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    .line 26
    .line 27
    iget-object v1, v1, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 28
    .line 29
    invoke-virtual {v1}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    const v2, 0x7f130668

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$16;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    .line 45
    .line 46
    iget-object v0, v0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 47
    .line 48
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const v1, 0x7f13066a

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$16;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    .line 60
    .line 61
    iget-object v1, v1, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 62
    .line 63
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$16;->val$filePath:Ljava/lang/String;

    .line 64
    .line 65
    new-instance v3, Lcom/auraudio/music/Presenter/Z3;

    .line 66
    .line 67
    invoke-direct {v3, p0, v0, v2}, Lcom/auraudio/music/Presenter/Z3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$16;Ljava/lang/String;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1, v3}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method
