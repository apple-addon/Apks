.class Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;
.super Ljava/util/concurrent/RecursiveTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ScanTask"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/concurrent/RecursiveTask<",
        "Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;",
        ">;"
    }
.end annotation


# instance fields
.field currentDirLevel:I

.field isFilterFile:Z

.field isSearchChild:Z

.field path:Ljava/lang/String;

.field progress:F

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;Ljava/lang/String;ZFZI)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/concurrent/RecursiveTask;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->path:Ljava/lang/String;

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->isSearchChild:Z

    .line 9
    .line 10
    iput p4, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->progress:F

    .line 11
    .line 12
    iput-boolean p5, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->isFilterFile:Z

    .line 13
    .line 14
    iput p6, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->currentDirLevel:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public compute()Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;
    .locals 24

    move-object/from16 v0, p0

    .line 2
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$200(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$300(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    move-result-object v1

    if-nez v1, :cond_0

    .line 3
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->getInstances()Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;

    move-result-object v2

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->getFilterRootFolder()Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    move-result-object v2

    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$302(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 4
    :cond_0
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$400(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;

    move-result-object v1

    const/4 v2, 0x0

    if-nez v1, :cond_1

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->logger:Lorg/apache/log4j/Logger;

    const-string v3, "No Scan Policy, we will not do the scan."

    invoke-virtual {v1, v3}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    return-object v2

    .line 6
    :cond_1
    iget v1, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->currentDirLevel:I

    const/16 v3, 0x14

    if-le v1, v3, :cond_2

    .line 7
    sget-object v1, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->logger:Lorg/apache/log4j/Logger;

    const-string v3, "path touch MAX_DIR_LEVEL"

    invoke-virtual {v1, v3}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 8
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$400(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;

    move-result-object v1

    iget v3, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->progress:F

    invoke-interface {v1, v3}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;->onProgress(F)V

    return-object v2

    .line 9
    :cond_2
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->path:Ljava/lang/String;

    const-string v3, "/sys"

    invoke-virtual {v1, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_3

    iget-object v1, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->path:Ljava/lang/String;

    const-string v3, "/proc"

    invoke-virtual {v1, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_4

    :cond_3
    move-object v1, v2

    goto/16 :goto_1b

    .line 10
    :cond_4
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$000(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Z

    move-result v1

    if-eqz v1, :cond_5

    return-object v2

    .line 11
    :cond_5
    new-instance v1, Ljava/io/File;

    iget-object v3, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->path:Ljava/lang/String;

    invoke-direct {v1, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 12
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result v3

    if-eqz v3, :cond_6

    invoke-virtual {v1}, Ljava/io/File;->canRead()Z

    move-result v3

    if-eqz v3, :cond_6

    invoke-virtual {v1}, Ljava/io/File;->isDirectory()Z

    move-result v3

    if-nez v3, :cond_7

    :cond_6
    move-object v1, v2

    goto/16 :goto_1a

    .line 13
    :cond_7
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {v3}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$500(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;

    move-result-object v3

    if-eqz v3, :cond_8

    iget-object v3, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {v3}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$500(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;

    move-result-object v3

    invoke-interface {v3, v1}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;->onScanning(Ljava/io/File;)V

    .line 14
    :cond_8
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 15
    invoke-virtual {v1}, Ljava/io/File;->listFiles()[Ljava/io/File;

    move-result-object v1

    if-eqz v1, :cond_9

    .line 16
    array-length v3, v1

    if-nez v3, :cond_a

    :cond_9
    move-object v1, v2

    goto/16 :goto_19

    .line 17
    :cond_a
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 18
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 19
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 20
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 21
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 22
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 23
    new-instance v8, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    invoke-direct {v8}, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;-><init>()V

    .line 24
    iget-object v9, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->path:Ljava/lang/String;

    iput-object v9, v8, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 25
    iget-object v9, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {v9}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$200(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Z

    move-result v9

    const/4 v10, 0x0

    if-eqz v9, :cond_c

    iget-object v9, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {v9}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$300(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    move-result-object v9

    if-eqz v9, :cond_c

    .line 26
    iget-object v9, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {v9}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$300(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    move-result-object v11

    iget-object v12, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->path:Ljava/lang/String;

    invoke-static {v9, v11, v12}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$600(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    move-result-object v9

    if-eqz v9, :cond_b

    .line 27
    iget v9, v9, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    iput v9, v8, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    goto :goto_0

    .line 28
    :cond_b
    iput v10, v8, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    goto :goto_0

    .line 29
    :cond_c
    iput v10, v8, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    .line 30
    :goto_0
    iput v10, v8, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCountIncludingChildren:I

    .line 31
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 32
    array-length v11, v1

    const/4 v12, 0x0

    const/4 v13, 0x0

    :goto_1
    if-ge v12, v11, :cond_31

    aget-object v15, v1, v12

    .line 33
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$500(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;

    move-result-object v2

    if-eqz v2, :cond_d

    iget-object v2, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$500(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;

    move-result-object v2

    invoke-interface {v2, v15}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$OnFileScanningListener;->onScanning(Ljava/io/File;)V

    .line 34
    :cond_d
    invoke-static {}, Lcom/hiby/music/sdk/util/ExceptionWriteHelper;->getInstance()Lcom/hiby/music/sdk/util/ExceptionWriteHelper;

    move-result-object v2

    invoke-virtual {v15}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v2, v10}, Lcom/hiby/music/sdk/util/ExceptionWriteHelper;->setScaningPath(Ljava/lang/String;)V

    .line 35
    iget-boolean v2, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->isSearchChild:Z

    if-eqz v2, :cond_1b

    invoke-virtual {v15}, Ljava/io/File;->isDirectory()Z

    move-result v2

    if-eqz v2, :cond_1b

    invoke-virtual {v15}, Ljava/io/File;->isHidden()Z

    move-result v2

    if-nez v2, :cond_1b

    invoke-virtual {v15}, Ljava/io/File;->canRead()Z

    move-result v2

    if-eqz v2, :cond_1b

    .line 36
    iget-boolean v2, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->isFilterFile:Z

    if-eqz v2, :cond_19

    .line 37
    invoke-virtual {v15}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v2

    .line 38
    sget-object v10, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->filterStartwords:[Ljava/lang/String;

    array-length v14, v10

    move-object/from16 v17, v1

    const/4 v1, 0x0

    :goto_2
    move/from16 v18, v11

    if-ge v1, v14, :cond_f

    aget-object v11, v10, v1

    .line 39
    invoke-virtual {v2, v11}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v11

    if-eqz v11, :cond_e

    const/4 v1, 0x1

    goto :goto_3

    :cond_e
    add-int/lit8 v1, v1, 0x1

    move/from16 v11, v18

    goto :goto_2

    :cond_f
    const/4 v1, 0x0

    .line 40
    :goto_3
    iget-object v10, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {v10}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$700(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Landroid/content/Context;

    move-result-object v10

    invoke-static {v10}, Lcom/auraudio/music/tools/HiddenFoldersStorage;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/tools/HiddenFoldersStorage;

    move-result-object v10

    invoke-virtual {v10}, Lcom/auraudio/music/tools/HiddenFoldersStorage;->getAllPaths()Ljava/util/List;

    move-result-object v10

    if-eqz v10, :cond_12

    .line 41
    invoke-interface {v10}, Ljava/util/List;->isEmpty()Z

    move-result v11

    if-nez v11, :cond_12

    .line 42
    invoke-interface {v10}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :goto_4
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_12

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/String;

    .line 43
    sget-object v13, Ljava/io/File;->separator:Ljava/lang/String;

    invoke-virtual {v11, v13}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v13

    const/4 v14, 0x1

    xor-int/2addr v13, v14

    if-eqz v13, :cond_11

    .line 44
    invoke-virtual {v2, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_10

    :goto_5
    const/4 v13, 0x1

    goto :goto_6

    :cond_10
    const/4 v13, 0x0

    goto :goto_4

    .line 45
    :cond_11
    invoke-virtual {v15}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v13, v11}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v11

    if-eqz v11, :cond_10

    goto :goto_5

    :cond_12
    :goto_6
    if-eqz v13, :cond_13

    goto/16 :goto_e

    :cond_13
    if-eqz v1, :cond_14

    goto/16 :goto_e

    .line 46
    :cond_14
    const-string v1, "record"

    invoke-virtual {v2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_15

    goto/16 :goto_e

    .line 47
    :cond_15
    const-string v1, "meizumap"

    invoke-virtual {v2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_16

    goto/16 :goto_e

    .line 48
    :cond_16
    invoke-virtual {v15}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v1

    if-eqz v1, :cond_1a

    .line 49
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v2

    sget-object v10, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->supportStartwords:[Ljava/lang/String;

    const/4 v11, 0x0

    aget-object v14, v10, v11

    invoke-virtual {v2, v14}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_17

    .line 50
    invoke-virtual {v15}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v2

    const/4 v11, 0x1

    aget-object v14, v10, v11

    invoke-virtual {v2, v14}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_17

    goto/16 :goto_e

    .line 51
    :cond_17
    invoke-virtual {v1}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v2

    if-eqz v2, :cond_1a

    .line 52
    invoke-virtual {v1}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v2

    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v2

    const/4 v11, 0x0

    aget-object v14, v10, v11

    invoke-virtual {v2, v14}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_1a

    .line 53
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x1

    aget-object v2, v10, v2

    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1a

    .line 54
    sget-object v1, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->specialDircetory:[Ljava/lang/String;

    array-length v2, v1

    const/4 v10, 0x0

    :goto_7
    if-ge v10, v2, :cond_30

    aget-object v14, v1, v10

    .line 55
    invoke-virtual {v15}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v11, v14}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v11

    if-eqz v11, :cond_18

    goto :goto_8

    :cond_18
    add-int/lit8 v10, v10, 0x1

    const/4 v11, 0x0

    goto :goto_7

    :cond_19
    move-object/from16 v17, v1

    move/from16 v18, v11

    .line 56
    :cond_1a
    :goto_8
    invoke-interface {v3, v15}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_e

    :cond_1b
    move-object/from16 v17, v1

    move/from16 v18, v11

    .line 57
    invoke-virtual {v15}, Ljava/io/File;->isFile()Z

    move-result v1

    if-eqz v1, :cond_30

    .line 58
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$700(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, Lcom/auraudio/music/tools/HiddenFoldersStorage;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/tools/HiddenFoldersStorage;

    move-result-object v1

    invoke-virtual {v1}, Lcom/auraudio/music/tools/HiddenFoldersStorage;->getAllPaths()Ljava/util/List;

    move-result-object v1

    if-eqz v1, :cond_1e

    .line 59
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_1e

    .line 60
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_9
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1e

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 61
    sget-object v10, Ljava/io/File;->separator:Ljava/lang/String;

    invoke-virtual {v2, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v10

    const/4 v11, 0x1

    xor-int/2addr v10, v11

    if-eqz v10, :cond_1d

    .line 62
    invoke-virtual {v15}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v2, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1c

    :goto_a
    const/4 v13, 0x1

    goto :goto_b

    :cond_1c
    const/4 v13, 0x0

    goto :goto_9

    .line 63
    :cond_1d
    invoke-virtual {v15}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v10, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_1c

    goto :goto_a

    :cond_1e
    :goto_b
    if-eqz v13, :cond_20

    :cond_1f
    :goto_c
    move/from16 v16, v13

    goto/16 :goto_d

    .line 64
    :cond_20
    iget-boolean v1, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->isFilterFile:Z

    if-eqz v1, :cond_22

    .line 65
    invoke-virtual {v15}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1

    const-string v2, ".nomedia"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_22

    .line 66
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->path:Ljava/lang/String;

    const-string v2, "/Android/data"

    invoke-virtual {v1, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_21

    goto :goto_c

    :cond_21
    const/4 v1, 0x0

    return-object v1

    .line 67
    :cond_22
    invoke-virtual {v15}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lorg/apache/commons/io/FilenameUtils;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-wide/16 v10, 0x400

    if-eqz v1, :cond_24

    .line 68
    const-string v2, "iso"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_24

    .line 69
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$800(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Z

    move-result v1

    if-eqz v1, :cond_23

    invoke-virtual {v15}, Ljava/io/File;->length()J

    move-result-wide v1

    div-long/2addr v1, v10

    iget-object v10, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    iget v10, v10, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->fileLimit:I

    int-to-long v10, v10

    cmp-long v14, v1, v10

    if-gez v14, :cond_23

    goto :goto_c

    .line 70
    :cond_23
    invoke-interface {v5, v15}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_c

    :cond_24
    if-eqz v1, :cond_26

    .line 71
    const-string v2, "m3u"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_25

    const-string v2, "m3u8"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_26

    .line 72
    :cond_25
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/M3UHandler;->getInstance()Lcom/auraudio/music/smartplayer/utils/M3UHandler;

    move-result-object v1

    invoke-virtual {v1, v15}, Lcom/auraudio/music/smartplayer/utils/M3UHandler;->addM3UList(Ljava/io/File;)V

    goto :goto_c

    .line 73
    :cond_26
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {v2, v1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$900(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_27

    .line 74
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 75
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    move-result-object v14

    invoke-virtual {v15}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v14, v10}, Lcom/hiby/music/sdk/SmartAv;->native_getEmbeddedCue(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    .line 76
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v11

    if-nez v11, :cond_28

    .line 77
    iget-object v11, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {v11}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$200(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Z

    move-result v11

    if-eqz v11, :cond_28

    invoke-static {}, Lcom/hiby/music/sdk/DatabaseImpl;->getInstance()Lcom/hiby/music/sdk/DatabaseImpl;

    move-result-object v11

    invoke-virtual {v15}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v11, v14}, Lcom/hiby/music/sdk/DatabaseImpl;->isExistsMetaedFilePath(Ljava/lang/String;)Z

    move-result v11

    if-eqz v11, :cond_28

    goto/16 :goto_c

    :cond_27
    const/4 v10, 0x0

    :cond_28
    if-eqz v1, :cond_29

    .line 78
    const-string v11, "cue"

    invoke-virtual {v1, v11}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_2a

    :cond_29
    if-eqz v2, :cond_2c

    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_2c

    .line 79
    :cond_2a
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {v1, v15}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$1000(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;Ljava/io/File;)Z

    move-result v1

    if-eqz v1, :cond_2b

    goto/16 :goto_c

    .line 80
    :cond_2b
    invoke-interface {v6, v15}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_c

    :cond_2c
    if-eqz v2, :cond_1f

    .line 81
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$800(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Z

    move-result v1

    if-eqz v1, :cond_2d

    invoke-virtual {v15}, Ljava/io/File;->length()J

    move-result-wide v1

    const-wide/16 v19, 0x400

    div-long v1, v1, v19

    iget-object v11, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    iget v11, v11, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->fileLimit:I

    move/from16 v16, v13

    int-to-long v13, v11

    cmp-long v11, v1, v13

    if-gez v11, :cond_2e

    goto :goto_d

    :cond_2d
    move/from16 v16, v13

    .line 82
    :cond_2e
    invoke-interface {v4, v15}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 83
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_2f

    .line 84
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-virtual {v15}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$1100(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;Ljava/lang/String;)V

    :cond_2f
    :goto_d
    move/from16 v13, v16

    :cond_30
    :goto_e
    add-int/lit8 v12, v12, 0x1

    move-object/from16 v1, v17

    move/from16 v11, v18

    const/4 v2, 0x0

    const/4 v10, 0x0

    goto/16 :goto_1

    .line 85
    :cond_31
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 86
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v2

    if-lez v2, :cond_32

    .line 87
    iget v2, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->progress:F

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v10

    int-to-float v10, v10

    div-float/2addr v2, v10

    goto :goto_f

    :cond_32
    const/4 v2, 0x0

    .line 88
    :goto_f
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_10
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_34

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/io/File;

    .line 89
    iget-object v11, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {v11}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$000(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Z

    move-result v11

    if-eqz v11, :cond_33

    const/4 v11, 0x0

    return-object v11

    .line 90
    :cond_33
    new-instance v11, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;

    iget-object v12, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-virtual {v10}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v19

    iget-boolean v10, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->isSearchChild:Z

    iget-boolean v13, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->isFilterFile:Z

    iget v14, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->currentDirLevel:I

    const/4 v15, 0x1

    add-int/lit8 v23, v14, 0x1

    move-object/from16 v17, v11

    move-object/from16 v18, v12

    move/from16 v20, v10

    move/from16 v21, v2

    move/from16 v22, v13

    invoke-direct/range {v17 .. v23}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;-><init>(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;Ljava/lang/String;ZFZI)V

    .line 91
    invoke-virtual {v11}, Ljava/util/concurrent/ForkJoinTask;->fork()Ljava/util/concurrent/ForkJoinTask;

    .line 92
    invoke-interface {v1, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_10

    .line 93
    :cond_34
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v2

    if-lez v2, :cond_36

    .line 94
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_11
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_36

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/io/File;

    .line 95
    iget-object v5, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {v5}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$000(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Z

    move-result v5

    if-eqz v5, :cond_35

    const/4 v5, 0x0

    return-object v5

    .line 96
    :cond_35
    iget v5, v8, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    iget-object v10, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {v10, v3}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$1200(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;Ljava/io/File;)I

    move-result v3

    add-int/2addr v5, v3

    iput v5, v8, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    goto :goto_11

    .line 97
    :cond_36
    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v2

    if-lez v2, :cond_38

    .line 98
    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_12
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_38

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/io/File;

    .line 99
    iget-object v5, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {v5}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$000(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Z

    move-result v5

    if-eqz v5, :cond_37

    const/4 v5, 0x0

    return-object v5

    .line 100
    :cond_37
    iget v5, v8, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    iget-object v6, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {v6, v3, v7}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$1300(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;Ljava/io/File;Ljava/util/List;)I

    move-result v3

    add-int/2addr v5, v3

    iput v5, v8, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    goto :goto_12

    .line 101
    :cond_38
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    .line 102
    :cond_39
    :goto_13
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3b

    .line 103
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/io/File;

    .line 104
    invoke-virtual {v3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v3

    .line 105
    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_3a
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_39

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/io/File;

    .line 106
    invoke-virtual {v6}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v6

    .line 107
    invoke-virtual {v3, v6}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_3a

    .line 108
    invoke-interface {v2}, Ljava/util/Iterator;->remove()V

    goto :goto_13

    .line 109
    :cond_3b
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v2

    if-lez v2, :cond_40

    .line 110
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v2

    const/16 v3, 0x32

    if-gt v2, v3, :cond_3e

    .line 111
    iget v2, v8, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v3

    add-int/2addr v2, v3

    iput v2, v8, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    .line 112
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_14
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_40

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/io/File;

    .line 113
    iget-object v4, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {v4}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$000(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Z

    move-result v4

    if-eqz v4, :cond_3c

    const/4 v4, 0x0

    return-object v4

    .line 114
    :cond_3c
    iget-object v4, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    move-result-object v5

    invoke-static {v4, v3, v5}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$100(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;Ljava/io/File;Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;)Z

    move-result v3

    if-nez v3, :cond_3d

    .line 115
    iget v3, v8, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    const/4 v4, 0x1

    sub-int/2addr v3, v4

    iput v3, v8, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    goto :goto_14

    :cond_3d
    const/4 v4, 0x1

    goto :goto_14

    .line 116
    :cond_3e
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    const/4 v10, 0x0

    .line 117
    :goto_15
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v3

    if-ge v10, v3, :cond_3f

    add-int/lit8 v3, v10, 0x32

    .line 118
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v5

    invoke-static {v3, v5}, Ljava/lang/Math;->min(II)I

    move-result v5

    .line 119
    invoke-interface {v4, v10, v5}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object v5

    .line 120
    new-instance v6, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$FileBatchTask;

    iget-object v7, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-direct {v6, v7, v5}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$FileBatchTask;-><init>(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;Ljava/util/List;)V

    .line 121
    invoke-virtual {v6}, Ljava/util/concurrent/ForkJoinTask;->fork()Ljava/util/concurrent/ForkJoinTask;

    .line 122
    invoke-interface {v2, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move v10, v3

    goto :goto_15

    .line 123
    :cond_3f
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_16
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_40

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$FileBatchTask;

    .line 124
    iget v4, v8, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    invoke-virtual {v3}, Ljava/util/concurrent/ForkJoinTask;->join()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    add-int/2addr v4, v3

    iput v4, v8, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    goto :goto_16

    .line 125
    :cond_40
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_41
    :goto_17
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_42

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;

    .line 126
    invoke-virtual {v2}, Ljava/util/concurrent/ForkJoinTask;->join()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    if-eqz v2, :cond_41

    .line 127
    iget v3, v8, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCountIncludingChildren:I

    iget v4, v2, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCountIncludingChildren:I

    add-int/2addr v3, v4

    iput v3, v8, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCountIncludingChildren:I

    .line 128
    invoke-interface {v9, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_17

    .line 129
    :cond_42
    iget v1, v8, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCountIncludingChildren:I

    iget v2, v8, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    add-int/2addr v1, v2

    iput v1, v8, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCountIncludingChildren:I

    .line 130
    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v1

    if-lez v1, :cond_43

    .line 131
    iput-object v9, v8, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->folder:Ljava/util/List;

    const/4 v1, 0x0

    goto :goto_18

    :cond_43
    const/4 v1, 0x0

    .line 132
    iput-object v1, v8, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->folder:Ljava/util/List;

    .line 133
    :goto_18
    iget v2, v8, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCountIncludingChildren:I

    if-nez v2, :cond_44

    .line 134
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$400(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;

    move-result-object v2

    iget v3, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->progress:F

    invoke-interface {v2, v3}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;->onProgress(F)V

    return-object v1

    .line 135
    :cond_44
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$400(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;

    move-result-object v1

    iget v2, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->progress:F

    invoke-interface {v1, v2}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;->onProgress(F)V

    return-object v8

    .line 136
    :goto_19
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$400(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;

    move-result-object v2

    iget v3, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->progress:F

    invoke-interface {v2, v3}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;->onProgress(F)V

    return-object v1

    .line 137
    :goto_1a
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$400(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;

    move-result-object v2

    iget v3, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->progress:F

    invoke-interface {v2, v3}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;->onProgress(F)V

    return-object v1

    .line 138
    :goto_1b
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$400(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;

    move-result-object v2

    iget v3, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->progress:F

    invoke-interface {v2, v3}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$IExecutorPolicy;->onProgress(F)V

    return-object v1
.end method

.method public bridge synthetic compute()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$ScanTask;->compute()Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    move-result-object v0

    return-object v0
.end method
