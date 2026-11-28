.class public interface abstract Lt5/a0;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract deleteConfigFromServer(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "Lorg/json/JSONObject;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract download(Ljava/lang/String;)Ljava/lang/String;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method public abstract getActions(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/soundeffect/SoundEffectConfig;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getEqFs(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)[F
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method public abstract getMsebValues(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/soundeffect/SoundEffectConfig;",
            ")",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "[D>;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method public abstract getPeqValues(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/soundeffect/SoundEffectConfig;",
            ")",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "[D>;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method
