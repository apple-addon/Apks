.class Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$11;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$OnDialogActionCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->saveEqDataToLocalFile(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

.field final synthetic val$eqData:Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

.field final synthetic val$filePath:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$11;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$11;->val$eqData:Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$11;->val$filePath:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$11;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$11;->lambda$onConfirm$0(Ljava/lang/String;)V

    return-void
.end method

.method private synthetic lambda$onConfirm$0(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$11;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v1, 0x7f13066a

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$11;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    .line 17
    .line 18
    iget-object v1, v1, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 19
    .line 20
    invoke-static {v1, v0, p1}, LP6/d1;->L(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public onCancel()V
    .locals 0

    return-void
.end method

.method public onConfirm()V
    .locals 5

    .line 1
    new-instance v0, Lcom/google/gson/Gson;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$11;->val$eqData:Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Ljava/lang/String;->getBytes()[B

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$11;->val$filePath:Ljava/lang/String;

    .line 17
    .line 18
    invoke-static {v0, v1}, Lcom/hiby/music/smartlink/util/FileUtil;->writeBytesToFile([BLjava/lang/String;)V

    .line 19
    .line 20
    .line 21
    new-instance v0, Ljava/io/File;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$11;->val$filePath:Ljava/lang/String;

    .line 24
    .line 25
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/io/File;->length()J

    .line 35
    .line 36
    .line 37
    move-result-wide v0

    .line 38
    const-wide/16 v2, 0x0

    .line 39
    .line 40
    cmp-long v4, v0, v2

    .line 41
    .line 42
    if-lez v4, :cond_0

    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$11;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    .line 45
    .line 46
    iget-object v0, v0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 47
    .line 48
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$11;->val$filePath:Ljava/lang/String;

    .line 49
    .line 50
    new-instance v2, Lcom/auraudio/music/Presenter/Y3;

    .line 51
    .line 52
    invoke-direct {v2, p0, v1}, Lcom/auraudio/music/Presenter/Y3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$11;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$11;->this$0:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    .line 64
    .line 65
    iget-object v1, v1, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 66
    .line 67
    invoke-virtual {v1}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    const v2, 0x7f130668

    .line 72
    .line 73
    .line 74
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    return-void
.end method
