.class Lcom/auraudio/music/Presenter/PeqActivityPresenter$8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/PeqActivityPresenter;->importDataToLocal(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/I<",
        "Lokhttp3/ResponseBody;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

.field final synthetic val$soundEffectConfig:Lcom/auraudio/music/soundeffect/SoundEffectConfig;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$8;->val$soundEffectConfig:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 0

    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 5
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lna/f;
        .end annotation
    .end param

    .line 1
    :try_start_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$8;->val$soundEffectConfig:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getSystemData()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-class v1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 12
    .line 13
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$8;->val$soundEffectConfig:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const-string v2, "KEY_PEQ"

    .line 30
    .line 31
    new-instance v3, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;

    .line 32
    .line 33
    iget-object v4, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 34
    .line 35
    invoke-direct {v3, v0, v4, p1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v2, v3}, Lcom/auraudio/music/soundeffect/PluginDataManager;->savePluginData(Ljava/lang/String;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 42
    .line 43
    iget-object v0, v0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 44
    .line 45
    invoke-interface {v0, p1}, Lt5/K$a;->g1(Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 49
    .line 50
    iget-object p1, p1, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$8;->val$soundEffectConfig:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 53
    .line 54
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-interface {p1, v0}, Lt5/K$a;->o0(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    new-instance v0, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 66
    .line 67
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$8;->val$soundEffectConfig:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 68
    .line 69
    invoke-virtual {v1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    iget-object v2, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$8;->val$soundEffectConfig:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 74
    .line 75
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    const/4 v3, 0x1

    .line 80
    invoke-direct {v0, v1, v2, v3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1, v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsPEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :catch_0
    move-exception p1

    .line 88
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 89
    .line 90
    .line 91
    :goto_0
    return-void
.end method

.method public bridge synthetic onNext(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lna/f;
        .end annotation
    .end param

    .line 1
    check-cast p1, Lokhttp3/ResponseBody;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter$8;->onNext(Lokhttp3/ResponseBody;)V

    return-void
.end method

.method public onNext(Lokhttp3/ResponseBody;)V
    .locals 5
    .param p1    # Lokhttp3/ResponseBody;
        .annotation build Lna/f;
        .end annotation
    .end param

    .line 2
    :try_start_0
    invoke-virtual {p1}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    move-result-object p1

    .line 3
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    move-result-object v0

    const-class v1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$8;->val$soundEffectConfig:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    move-result-object v0

    .line 5
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    move-result-object v1

    const-string v2, "KEY_PEQ"

    new-instance v3, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;

    iget-object v4, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    invoke-direct {v3, v0, v4, p1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1, v2, v3}, Lcom/auraudio/music/soundeffect/PluginDataManager;->savePluginData(Ljava/lang/String;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;)V

    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    iget-object v0, v0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    invoke-interface {v0, p1}, Lt5/K$a;->g1(Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;)V

    .line 7
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    iget-object p1, p1, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$8;->val$soundEffectConfig:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0}, Lt5/K$a;->o0(Ljava/lang/String;)V

    .line 8
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    move-result-object p1

    new-instance v0, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$8;->val$soundEffectConfig:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    invoke-virtual {v1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$8;->val$soundEffectConfig:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x1

    invoke-direct {v0, v1, v2, v3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    invoke-virtual {p1, v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsPEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 9
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 0
    .param p1    # Loa/c;
        .annotation build Lna/f;
        .end annotation
    .end param

    .line 1
    return-void
.end method
