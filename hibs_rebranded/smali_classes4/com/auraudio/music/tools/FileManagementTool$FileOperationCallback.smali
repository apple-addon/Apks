.class public interface abstract Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/FileManagementTool;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "FileOperationCallback"
.end annotation


# virtual methods
.method public abstract createFolderFinish()V
.end method

.method public abstract deletdThreadStart()V
.end method

.method public abstract deletedEveryFile(Ljava/util/List;Ljava/io/File;Ljava/lang/Boolean;Lcom/auraudio/music/smartplayer/meta/AudioItem;Z)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/io/File;",
            "Ljava/lang/Boolean;",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            "Z)V"
        }
    .end annotation
.end method

.method public abstract deletedFinish(Ljava/util/List;Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract pasterFileFinish(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Z)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "Z)V"
        }
    .end annotation
.end method

.method public abstract renameFileFinish()V
.end method

.method public abstract updateDatas()V
.end method
