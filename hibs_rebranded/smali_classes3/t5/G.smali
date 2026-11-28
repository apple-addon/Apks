.class public interface abstract Lt5/G;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lt5/G$a;
    }
.end annotation


# virtual methods
.method public abstract OnActivityDestory()V
.end method

.method public abstract OnImportExportClick()V
.end method

.method public abstract OnRangeChangeClick()V
.end method

.method public abstract OnSaveMixerValueClick()V
.end method

.method public abstract OnTuningChangeClick()V
.end method

.method public abstract checkDataList(I)V
.end method

.method public abstract checkStorageIsEmpty()Z
.end method

.method public abstract enlableMseb(Z)V
.end method

.method public abstract getmDatalist()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end method

.method public abstract importData(Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;)V
.end method

.method public abstract importDataToLocal(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
.end method

.method public abstract initdatalist()V
.end method

.method public abstract onQrcodeDecoded(Ljava/lang/String;)V
.end method

.method public abstract resetProgress()V
.end method

.method public abstract saveAllProgressDataToLocal()V
.end method

.method public abstract saveCurrentPeqData(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Z
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/RuntimeException;
        }
    .end annotation
.end method

.method public abstract saveTempData()V
.end method

.method public abstract setAllDataToNative()V
.end method

.method public abstract setAllMsebData()V
.end method

.method public abstract setData(II)V
.end method

.method public abstract showEditDialog(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
.end method

.method public abstract showSavedataOrImportDataDilog()V
.end method
