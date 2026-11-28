.class public interface abstract Lcom/auraudio/music/smartplayer/meta/playlist/ITaskExecutor;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/playlist/ITaskExecutor$ITaskListener;
    }
.end annotation


# virtual methods
.method public abstract cancel(Ljava/lang/String;)Z
.end method

.method public abstract getCurrentProccessingCmd()Lcom/auraudio/music/smartplayer/meta/playlist/Command;
.end method

.method public abstract hasCommand(Ljava/lang/String;)Z
.end method

.method public abstract quit()V
.end method

.method public abstract sumbit(Lcom/auraudio/music/smartplayer/meta/playlist/Command;)V
.end method
