.class public interface abstract Lt5/K;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lt5/K$a;
    }
.end annotation


# virtual methods
.method public abstract changeToNone()V
.end method

.method public abstract importDataFromLocal(Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;)V
.end method

.method public abstract importDataToLocal(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Ljava/lang/Object;
.end method

.method public abstract init()V
.end method

.method public abstract onDestroy()V
.end method

.method public abstract onImportExportClick()V
.end method

.method public abstract onPause()V
.end method

.method public abstract onQrcodeDecoded(Ljava/lang/String;)V
.end method

.method public abstract onResume()V
.end method

.method public abstract onSaveMixerValueClick()V
.end method

.method public abstract onTuningStyleClick()V
.end method

.method public abstract registerUsbHid()V
.end method

.method public abstract setPEQEnable(ZFZ)V
.end method

.method public abstract setPeqValue(Lq6/a;D)[F
.end method

.method public abstract setPeqValues(Ljava/util/List;D)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lq6/a;",
            ">;D)V"
        }
    .end annotation
.end method

.method public abstract showAddDialog()V
.end method

.method public abstract showEditDialog(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
.end method

.method public abstract showImport()V
.end method

.method public abstract updateUsbHidMessage()V
.end method
