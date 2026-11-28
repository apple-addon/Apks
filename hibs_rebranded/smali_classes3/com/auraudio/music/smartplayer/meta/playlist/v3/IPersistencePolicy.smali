.class public interface abstract Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract clear(Ljava/lang/String;)V
.end method

.method public abstract create(Ljava/lang/String;)Z
.end method

.method public abstract delete(Ljava/lang/String;)V
.end method

.method public abstract exist(Ljava/lang/String;)Z
.end method

.method public abstract getDataAccessProvider()Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;
.end method

.method public abstract name()Ljava/lang/String;
.end method

.method public abstract registerContentChangedCallback(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;)V
.end method

.method public abstract registerContentChangedCallback(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;I)V
.end method

.method public abstract rename(Ljava/lang/String;Ljava/lang/String;)Z
.end method

.method public abstract restore(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;
.end method

.method public abstract type()I
.end method

.method public abstract unregisterContentChangedCallback(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;)V
.end method
