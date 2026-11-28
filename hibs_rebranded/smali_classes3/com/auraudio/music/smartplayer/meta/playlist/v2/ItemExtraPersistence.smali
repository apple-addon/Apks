.class public interface abstract Lcom/auraudio/music/smartplayer/meta/playlist/v2/ItemExtraPersistence;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final EXTRA_PERSIS_TYPE_DATABASE:I = 0x1


# virtual methods
.method public abstract delete(Ljava/lang/String;)V
.end method

.method public abstract deleteAll(Ljava/lang/String;)V
.end method

.method public abstract init()Z
.end method

.method public abstract restore(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
.end method

.method public abstract save(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Ljava/lang/String;
.end method

.method public abstract supportType()[I
.end method

.method public abstract type()I
.end method
