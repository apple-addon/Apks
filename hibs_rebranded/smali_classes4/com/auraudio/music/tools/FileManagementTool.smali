.class public Lcom/auraudio/music/tools/FileManagementTool;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;,
        Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;,
        Lcom/auraudio/music/tools/FileManagementTool$MoveRunnable;,
        Lcom/auraudio/music/tools/FileManagementTool$DeletedRunnable;
    }
.end annotation


# static fields
.field private static final CANNOT_PASTE_IFSELF:I = 0xb

.field private static final CANNOT_READ:I = 0x8

.field private static final CANNOT_WRITE:I = 0x9

.field private static final CREATE_PROGRESSDIALOG:I = 0x3

.field private static final ERROR:I = 0xd

.field private static final ERROR_CREATE:I = 0x10

.field private static final ERROR_DELETE:I = 0xe

.field private static final ERROR_PASTER:I = 0xf

.field private static final ERROR_RENAME:I = 0x11

.field private static final HAVESAME_DIR:I = 0x6

.field private static final HAVESAME_FILE:I = 0x5

.field private static final NOT_SUPPORT:I = 0xc

.field private static final SET_MAXPROGRESS:I = 0x7

.field private static final SET_PROGRESSDIALOG_COPYINGPATH:I = 0x4

.field private static final SET_PROGRESSDIALOG_PROGRESS:I = 0xa

.field private static final SHOW_FINISHTOAST:I = 0x2

.field private static final UPDATE_ADAPATEDATAS:I = 0x1

.field private static callback:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/auraudio/music/Activity/MainMusicActivity$l;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private TAG:Ljava/lang/String;

.field private buttonContainerView:Landroid/view/View;

.field private deletedList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private fitVersionTool:Lcom/auraudio/music/tools/FileFitVersionTool;

.field handler:Landroid/os/Handler;

.field private isStopThread:Z

.field private loading_textview:Landroid/widget/TextView;

.field private loadingfilename_textview:Landroid/widget/TextView;

.field private mActivity:Landroid/app/Activity;

.field private mContext:Landroid/content/Context;

.field private mCopyAlertDialog:LP6/A;

.field private mCreateAlertDialog:Landroid/app/AlertDialog;

.field private mCurrentProgress:I

.field private mCurrentWorkingPath:Ljava/lang/String;

.field private mDeletedThread:Ljava/lang/Thread;

.field private mFileManagementTool:Lcom/auraudio/music/tools/FileManagementTool;

.field private mFileOperationCallback:Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;

.field private mFolderTool:Lcom/auraudio/music/tools/FolderTool;

.field private mList_SuccessFilePath:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private mPasterThread:Ljava/lang/Thread;

.field private mProgress:I

.field private mProgressBar:Landroid/widget/ProgressBar;

.field private mRequestContentProviderCallback:Lcom/auraudio/music/Activity/MainMusicActivity$l;

.field private skip_btn:Landroid/widget/TextView;

.field private stop_btn:Landroid/widget/TextView;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "FileTool"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->TAG:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/tools/FileFitVersionTool;->getInstance()Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->fitVersionTool:Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 13
    .line 14
    new-instance v0, Lcom/auraudio/music/tools/FileManagementTool$2;

    .line 15
    .line 16
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/FileManagementTool$2;-><init>(Lcom/auraudio/music/tools/FileManagementTool;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->handler:Landroid/os/Handler;

    .line 20
    .line 21
    iput-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 22
    .line 23
    new-instance p1, Lcom/auraudio/music/tools/FolderTool;

    .line 24
    .line 25
    invoke-direct {p1}, Lcom/auraudio/music/tools/FolderTool;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mFolderTool:Lcom/auraudio/music/tools/FolderTool;

    .line 29
    .line 30
    iput-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool;->mFileOperationCallback:Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;

    .line 31
    .line 32
    invoke-direct {p0}, Lcom/auraudio/music/tools/FileManagementTool;->initRequestContentProviderCallback()V

    .line 33
    .line 34
    .line 35
    new-instance p1, Ljava/lang/ref/WeakReference;

    .line 36
    .line 37
    iget-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool;->mRequestContentProviderCallback:Lcom/auraudio/music/Activity/MainMusicActivity$l;

    .line 38
    .line 39
    invoke-direct {p1, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    sput-object p1, Lcom/auraudio/music/tools/FileManagementTool;->callback:Ljava/lang/ref/WeakReference;

    .line 43
    .line 44
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/tools/FileManagementTool;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mProgress:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$002(Lcom/auraudio/music/tools/FileManagementTool;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mProgress:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$100(Lcom/auraudio/music/tools/FileManagementTool;Ljava/util/List;)I
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/FileManagementTool;->getProgress(Ljava/util/List;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/tools/FileManagementTool;)LP6/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mCopyAlertDialog:LP6/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/tools/FileManagementTool;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mProgressBar:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/tools/FileManagementTool;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/FileManagementTool;->showWorkingDialog(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1300(Lcom/auraudio/music/tools/FileManagementTool;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/FileManagementTool;->loadingfilename_textview:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1400(Lcom/auraudio/music/tools/FileManagementTool;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1500(Lcom/auraudio/music/tools/FileManagementTool;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/FileManagementTool;->onError(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1600(Lcom/auraudio/music/tools/FileManagementTool;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/FileManagementTool;->getStringWithNoBlank(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$1700(Lcom/auraudio/music/tools/FileManagementTool;Landroid/content/DialogInterface;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/FileManagementTool;->setDialogClickButtonNotClose(Landroid/content/DialogInterface;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1800(Lcom/auraudio/music/tools/FileManagementTool;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/tools/FileManagementTool;->newCreateFolder(Ljava/lang/String;Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$1900(Lcom/auraudio/music/tools/FileManagementTool;Landroid/content/DialogInterface;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/FileManagementTool;->setDialogClickButtonCanClose(Landroid/content/DialogInterface;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/tools/FileManagementTool;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mCurrentProgress:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$2000(Lcom/auraudio/music/tools/FileManagementTool;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/tools/FileManagementTool;->renameFile(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$202(Lcom/auraudio/music/tools/FileManagementTool;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mCurrentProgress:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$2100(Lcom/auraudio/music/tools/FileManagementTool;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/FileManagementTool;->onSkip()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$212(Lcom/auraudio/music/tools/FileManagementTool;I)I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mCurrentProgress:I

    .line 2
    .line 3
    add-int/2addr v0, p1

    .line 4
    iput v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mCurrentProgress:I

    .line 5
    .line 6
    return v0
.end method

.method public static synthetic access$2200(Lcom/auraudio/music/tools/FileManagementTool;)Lcom/auraudio/music/tools/FileFitVersionTool;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/FileManagementTool;->fitVersionTool:Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$2300(Lcom/auraudio/music/tools/FileManagementTool;)Ljava/lang/Thread;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mPasterThread:Ljava/lang/Thread;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$2400(Lcom/auraudio/music/tools/FileManagementTool;)Ljava/lang/Thread;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mDeletedThread:Ljava/lang/Thread;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$2402(Lcom/auraudio/music/tools/FileManagementTool;Ljava/lang/Thread;)Ljava/lang/Thread;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mDeletedThread:Ljava/lang/Thread;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$300(Lcom/auraudio/music/tools/FileManagementTool;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mCurrentWorkingPath:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$302(Lcom/auraudio/music/tools/FileManagementTool;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mCurrentWorkingPath:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$400(Lcom/auraudio/music/tools/FileManagementTool;ILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$500(Lcom/auraudio/music/tools/FileManagementTool;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/FileManagementTool;->threadWait()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/auraudio/music/tools/FileManagementTool;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mList_SuccessFilePath:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/tools/FileManagementTool;)Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mFileOperationCallback:Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$800(Lcom/auraudio/music/tools/FileManagementTool;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/tools/FileManagementTool;->isStopThread:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$802(Lcom/auraudio/music/tools/FileManagementTool;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->isStopThread:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$900(Lcom/auraudio/music/tools/FileManagementTool;Ljava/io/File;Z)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/tools/FileManagementTool;->deletedFile(Ljava/io/File;Z)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private copyFileForStream(Ljava/io/File;Ljava/io/File;Z)Z
    .locals 4

    .line 1
    iget-boolean p3, p0, Lcom/auraudio/music/tools/FileManagementTool;->isStopThread:Z

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p3, :cond_0

    .line 5
    .line 6
    return v0

    .line 7
    :cond_0
    const/4 p3, 0x0

    .line 8
    :try_start_0
    new-instance v1, Ljava/io/FileInputStream;

    .line 9
    .line 10
    invoke-direct {v1, p1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    .line 12
    .line 13
    :try_start_1
    new-instance p1, Ljava/io/FileOutputStream;

    .line 14
    .line 15
    invoke-direct {p1, p2}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 16
    .line 17
    .line 18
    const/16 p3, 0x400

    .line 19
    .line 20
    :try_start_2
    new-array p3, p3, [B

    .line 21
    .line 22
    :goto_0
    invoke-virtual {v1, p3}, Ljava/io/InputStream;->read([B)I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-lez v2, :cond_1

    .line 27
    .line 28
    invoke-virtual {p1, p3, v0, v2}, Ljava/io/OutputStream;->write([BII)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catch_0
    move-exception p1

    .line 33
    goto :goto_1

    .line 34
    :catch_1
    move-exception p3

    .line 35
    goto :goto_2

    .line 36
    :cond_1
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/io/OutputStream;->close()V
    :try_end_2
    .catch Ljava/io/FileNotFoundException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 40
    .line 41
    .line 42
    const/4 p1, 0x1

    .line 43
    return p1

    .line 44
    :catch_2
    move-exception p1

    .line 45
    move-object v3, p3

    .line 46
    move-object p3, p1

    .line 47
    move-object p1, v3

    .line 48
    goto :goto_2

    .line 49
    :catch_3
    move-exception p1

    .line 50
    move-object v1, p3

    .line 51
    move-object p3, p1

    .line 52
    move-object p1, v1

    .line 53
    goto :goto_2

    .line 54
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    return v0

    .line 58
    :goto_2
    invoke-static {p3}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 59
    .line 60
    .line 61
    if-eqz v1, :cond_2

    .line 62
    .line 63
    if-nez p1, :cond_2

    .line 64
    .line 65
    invoke-direct {p0, v1, p2}, Lcom/auraudio/music/tools/FileManagementTool;->newCreateFile(Ljava/io/InputStream;Ljava/io/File;)Z

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    return p1

    .line 70
    :cond_2
    return v0
.end method

.method private deletedFile(Ljava/io/File;Z)Z
    .locals 10

    .line 9
    iget-boolean v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->isStopThread:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    return v1

    .line 10
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/FileManagementTool;->getAudioItem(Ljava/io/File;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    move-result-object v6

    .line 11
    invoke-virtual {p1}, Ljava/io/File;->isDirectory()Z

    move-result v0

    const/16 v2, 0xe

    const/16 v3, 0xd

    const/4 v4, 0x4

    const/4 v5, 0x0

    if-eqz v0, :cond_5

    .line 12
    invoke-virtual {p1}, Ljava/io/File;->listFiles()[Ljava/io/File;

    move-result-object v0

    .line 13
    array-length v7, v0

    if-lez v7, :cond_3

    .line 14
    array-length v7, v0

    const/4 v8, 0x0

    :goto_0
    if-ge v8, v7, :cond_1

    aget-object v9, v0, v8

    .line 15
    invoke-direct {p0, v9, p2}, Lcom/auraudio/music/tools/FileManagementTool;->deletedFile(Ljava/io/File;Z)Z

    add-int/lit8 v8, v8, 0x1

    goto :goto_0

    :cond_1
    if-eqz p2, :cond_2

    .line 16
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mCurrentWorkingPath:Ljava/lang/String;

    .line 17
    invoke-direct {p0, v4, v5}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 18
    :cond_2
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    move-result v0

    if-nez v0, :cond_8

    .line 19
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/FileManagementTool;->newDeleteFile(Ljava/io/File;)Z

    move-result v0

    if-nez v0, :cond_8

    .line 20
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-direct {p0, v3, v0}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 21
    invoke-direct {p0}, Lcom/auraudio/music/tools/FileManagementTool;->threadWait()V

    goto :goto_1

    :cond_3
    if-eqz p2, :cond_4

    .line 22
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mCurrentWorkingPath:Ljava/lang/String;

    .line 23
    invoke-direct {p0, v4, v5}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 24
    :cond_4
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    move-result v0

    if-nez v0, :cond_8

    .line 25
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/FileManagementTool;->newDeleteFile(Ljava/io/File;)Z

    move-result v0

    if-nez v0, :cond_8

    .line 26
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-direct {p0, v3, v0}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 27
    invoke-direct {p0}, Lcom/auraudio/music/tools/FileManagementTool;->threadWait()V

    goto :goto_1

    :cond_5
    if-eqz p2, :cond_6

    .line 28
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mCurrentWorkingPath:Ljava/lang/String;

    .line 29
    invoke-direct {p0, v4, v5}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 30
    :cond_6
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    move-result v1

    if-nez v1, :cond_7

    .line 31
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/FileManagementTool;->newDeleteFile(Ljava/io/File;)Z

    move-result v0

    if-nez v0, :cond_7

    .line 32
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-direct {p0, v3, v0}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 33
    invoke-direct {p0}, Lcom/auraudio/music/tools/FileManagementTool;->threadWait()V

    goto :goto_1

    .line 34
    :cond_7
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mList_SuccessFilePath:Ljava/util/List;

    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_8
    :goto_1
    if-eqz p2, :cond_9

    const/16 v0, 0xa

    .line 35
    invoke-direct {p0, v0, v5}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 36
    :cond_9
    iget-object v2, p0, Lcom/auraudio/music/tools/FileManagementTool;->mFileOperationCallback:Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;

    iget-object v3, p0, Lcom/auraudio/music/tools/FileManagementTool;->deletedList:Ljava/util/List;

    .line 37
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    move-object v4, p1

    move v7, p2

    .line 38
    invoke-interface/range {v2 .. v7}, Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;->deletedEveryFile(Ljava/util/List;Ljava/io/File;Ljava/lang/Boolean;Lcom/auraudio/music/smartplayer/meta/AudioItem;Z)V

    const/4 p1, 0x1

    return p1
.end method

.method private getErrorString(II)Ljava/lang/String;
    .locals 1

    .line 1
    const/4 p2, 0x5

    .line 2
    const-string v0, ""

    .line 3
    .line 4
    if-eq p1, p2, :cond_5

    .line 5
    .line 6
    const/4 p2, 0x6

    .line 7
    if-eq p1, p2, :cond_4

    .line 8
    .line 9
    const/16 p2, 0xb

    .line 10
    .line 11
    if-eq p1, p2, :cond_3

    .line 12
    .line 13
    const/16 p2, 0x11

    .line 14
    .line 15
    if-eq p1, p2, :cond_2

    .line 16
    .line 17
    const/16 p2, 0xe

    .line 18
    .line 19
    if-eq p1, p2, :cond_1

    .line 20
    .line 21
    const/16 p2, 0xf

    .line 22
    .line 23
    if-eq p1, p2, :cond_0

    .line 24
    .line 25
    move-object p1, v0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const p2, 0x7f1304c5

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 42
    .line 43
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    const p2, 0x7f1301e8

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    goto :goto_0

    .line 55
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 56
    .line 57
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    const p2, 0x7f13058d

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    goto :goto_0

    .line 69
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 70
    .line 71
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    const p2, 0x7f1300f1

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    goto :goto_0

    .line 83
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 84
    .line 85
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    const p2, 0x7f1302d2

    .line 90
    .line 91
    .line 92
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    goto :goto_0

    .line 97
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 98
    .line 99
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    const p2, 0x7f1302bb

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    :goto_0
    new-instance p2, Ljava/lang/StringBuilder;

    .line 111
    .line 112
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    return-object p1
.end method

.method private getProgress(Ljava/util/List;)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)I"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return p1

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mFolderTool:Lcom/auraudio/music/tools/FolderTool;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/FolderTool;->getFileAmount(Ljava/util/List;)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    const/16 v0, 0x3e8

    .line 16
    .line 17
    div-int/2addr v0, p1

    .line 18
    return v0
.end method

.method public static getRequestContentProviderCallBack()Lcom/auraudio/music/Activity/MainMusicActivity$l;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/FileManagementTool;->callback:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/auraudio/music/Activity/MainMusicActivity$l;

    .line 8
    .line 9
    return-object v0
.end method

.method private getStringWithNoBlank(Ljava/lang/String;)Ljava/lang/String;
    .locals 6

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    if-eqz p1, :cond_5

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    goto :goto_2

    .line 12
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x0

    .line 18
    :goto_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    const/16 v5, 0x20

    .line 23
    .line 24
    if-ge v2, v4, :cond_2

    .line 25
    .line 26
    if-ne v3, v1, :cond_1

    .line 27
    .line 28
    return-object v0

    .line 29
    :cond_1
    invoke-virtual {p1, v2}, Ljava/lang/String;->charAt(I)C

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-ne v4, v5, :cond_2

    .line 34
    .line 35
    add-int/lit8 v3, v3, 0x1

    .line 36
    .line 37
    add-int/lit8 v2, v2, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    add-int/lit8 v2, v2, -0x1

    .line 45
    .line 46
    :goto_1
    if-lez v2, :cond_4

    .line 47
    .line 48
    if-ne v3, v1, :cond_3

    .line 49
    .line 50
    return-object v0

    .line 51
    :cond_3
    invoke-virtual {p1, v2}, Ljava/lang/String;->charAt(I)C

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    if-ne v4, v5, :cond_4

    .line 56
    .line 57
    add-int/lit8 v1, v1, -0x1

    .line 58
    .line 59
    add-int/lit8 v2, v2, -0x1

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_4
    invoke-virtual {p1, v3, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    return-object p1

    .line 67
    :cond_5
    :goto_2
    return-object v0
.end method

.method private initRequestContentProviderCallback()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/tools/FileManagementTool$1;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/FileManagementTool$1;-><init>(Lcom/auraudio/music/tools/FileManagementTool;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mRequestContentProviderCallback:Lcom/auraudio/music/Activity/MainMusicActivity$l;

    .line 7
    .line 8
    return-void
.end method

.method private moveFile(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 10

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->isStopThread:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    new-instance v0, Ljava/io/File;

    .line 8
    .line 9
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/io/File;->canRead()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-nez v2, :cond_1

    .line 23
    .line 24
    return v1

    .line 25
    :cond_1
    invoke-virtual {v0}, Ljava/io/File;->isFile()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    const/4 v3, 0x1

    .line 30
    const/4 v4, 0x0

    .line 31
    const/16 v5, 0xa

    .line 32
    .line 33
    if-eqz v2, :cond_4

    .line 34
    .line 35
    new-instance v2, Ljava/io/File;

    .line 36
    .line 37
    invoke-direct {v2, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 45
    .line 46
    new-instance v6, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string v7, "FileManagementTool     getAbsoultePath  "

    .line 52
    .line 53
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v6, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v6

    .line 63
    invoke-virtual {v2, v6}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    new-instance v2, Ljava/io/File;

    .line 67
    .line 68
    new-instance v6, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v6, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    sget-object v7, Ljava/io/File;->separator:Ljava/lang/String;

    .line 77
    .line 78
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v7

    .line 85
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v6

    .line 92
    invoke-direct {v2, v6}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 96
    .line 97
    .line 98
    move-result v6

    .line 99
    const/16 v7, 0xd

    .line 100
    .line 101
    if-eqz v6, :cond_2

    .line 102
    .line 103
    const/4 p1, 0x5

    .line 104
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-direct {p0, v7, p1}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    invoke-direct {p0}, Lcom/auraudio/music/tools/FileManagementTool;->threadWait()V

    .line 112
    .line 113
    .line 114
    invoke-direct {p0, v5, v4}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    return v1

    .line 118
    :cond_2
    new-instance v6, Ljava/io/File;

    .line 119
    .line 120
    invoke-direct {v6, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v6}, Ljava/io/File;->exists()Z

    .line 124
    .line 125
    .line 126
    move-result v8

    .line 127
    const/16 v9, 0xf

    .line 128
    .line 129
    if-nez v8, :cond_3

    .line 130
    .line 131
    invoke-virtual {v6}, Ljava/io/File;->mkdirs()Z

    .line 132
    .line 133
    .line 134
    move-result v6

    .line 135
    if-nez v6, :cond_3

    .line 136
    .line 137
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v6

    .line 141
    invoke-direct {p0, p2, v6}, Lcom/auraudio/music/tools/FileManagementTool;->newCreateFolder(Ljava/lang/String;Ljava/lang/String;)Z

    .line 142
    .line 143
    .line 144
    move-result v6

    .line 145
    if-nez v6, :cond_3

    .line 146
    .line 147
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    invoke-direct {p0, v7, p1}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    invoke-direct {p0}, Lcom/auraudio/music/tools/FileManagementTool;->threadWait()V

    .line 155
    .line 156
    .line 157
    invoke-direct {p0, v5, v4}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    return v1

    .line 161
    :cond_3
    invoke-virtual {v0, v2}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    .line 162
    .line 163
    .line 164
    move-result v0

    .line 165
    if-nez v0, :cond_4

    .line 166
    .line 167
    invoke-virtual {p0, p1, p2, v3}, Lcom/auraudio/music/tools/FileManagementTool;->copyFile(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/Boolean;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 172
    .line 173
    .line 174
    move-result p1

    .line 175
    if-nez p1, :cond_4

    .line 176
    .line 177
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    invoke-direct {p0, v7, p1}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    invoke-direct {p0}, Lcom/auraudio/music/tools/FileManagementTool;->threadWait()V

    .line 185
    .line 186
    .line 187
    invoke-direct {p0, v5, v4}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    return v1

    .line 191
    :cond_4
    invoke-direct {p0, v5, v4}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    return v3
.end method

.method private newCreateFile(Ljava/io/InputStream;Ljava/io/File;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->fitVersionTool:Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/tools/FileFitVersionTool;->checkErrorVersion()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->fitVersionTool:Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 11
    .line 12
    invoke-virtual {p2}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v0, v2}, Lcom/auraudio/music/tools/FileFitVersionTool;->getDocumentUri(Ljava/lang/String;)Landroid/net/Uri;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget-object v2, p0, Lcom/auraudio/music/tools/FileManagementTool;->fitVersionTool:Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 25
    .line 26
    invoke-virtual {p2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    invoke-virtual {v2, v0, p2}, Lcom/auraudio/music/tools/FileFitVersionTool;->createFile(Landroid/net/Uri;Ljava/lang/String;)Ljava/io/OutputStream;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    if-nez p2, :cond_0

    .line 35
    .line 36
    return v1

    .line 37
    :cond_0
    const/16 v0, 0x400

    .line 38
    .line 39
    :try_start_0
    new-array v0, v0, [B

    .line 40
    .line 41
    :goto_0
    invoke-virtual {p1, v0}, Ljava/io/InputStream;->read([B)I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-lez v2, :cond_1

    .line 46
    .line 47
    invoke-virtual {p2, v0, v1, v2}, Ljava/io/OutputStream;->write([BII)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :catch_0
    move-exception p1

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p2}, Ljava/io/OutputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 57
    .line 58
    .line 59
    const/4 p1, 0x1

    .line 60
    return p1

    .line 61
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    :cond_2
    return v1
.end method

.method private newCreateFolder(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->fitVersionTool:Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/tools/FileFitVersionTool;->checkErrorVersion()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->fitVersionTool:Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/FileFitVersionTool;->getDocumentUri(Ljava/lang/String;)Landroid/net/Uri;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->fitVersionTool:Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 16
    .line 17
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/tools/FileFitVersionTool;->createDirectory(Landroid/net/Uri;Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    return p1
.end method

.method private newDeleteFile(Ljava/io/File;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->fitVersionTool:Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/tools/FileFitVersionTool;->checkErrorVersion()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->fitVersionTool:Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/FileFitVersionTool;->getDocumentUri(Ljava/lang/String;)Landroid/net/Uri;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->fitVersionTool:Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/FileFitVersionTool;->deleteFile(Landroid/net/Uri;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    return p1

    .line 26
    :cond_0
    const/4 p1, 0x0

    .line 27
    return p1
.end method

.method private newRenameFile(Ljava/io/File;Ljava/io/File;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->fitVersionTool:Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/tools/FileFitVersionTool;->checkErrorVersion()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->fitVersionTool:Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/FileFitVersionTool;->getDocumentUri(Ljava/lang/String;)Landroid/net/Uri;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->fitVersionTool:Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 20
    .line 21
    invoke-virtual {p2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/tools/FileFitVersionTool;->renameTo(Landroid/net/Uri;Ljava/lang/String;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    return p1

    .line 30
    :cond_0
    const/4 p1, 0x0

    .line 31
    return p1
.end method

.method private onError(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->buttonContainerView:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->loading_textview:Landroid/widget/TextView;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 12
    .line 13
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const v2, 0x7f0603ad

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->loading_textview:Landroid/widget/TextView;

    .line 28
    .line 29
    const/4 v1, -0x1

    .line 30
    invoke-direct {p0, p1, v1}, Lcom/auraudio/music/tools/FileManagementTool;->getErrorString(II)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method private onSkip()V
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ResourceAsColor"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->buttonContainerView:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/16 v1, 0x8

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->loading_textview:Landroid/widget/TextView;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 13
    .line 14
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const v2, 0x7f06002f

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->loading_textview:Landroid/widget/TextView;

    .line 29
    .line 30
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 31
    .line 32
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    const v2, 0x7f130529

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mDeletedThread:Ljava/lang/Thread;

    .line 47
    .line 48
    if-eqz v0, :cond_1

    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/Thread;->isAlive()Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_1

    .line 55
    .line 56
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mDeletedThread:Ljava/lang/Thread;

    .line 57
    .line 58
    monitor-enter v0

    .line 59
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mDeletedThread:Ljava/lang/Thread;

    .line 60
    .line 61
    invoke-virtual {v1}, Ljava/lang/Object;->notify()V

    .line 62
    .line 63
    .line 64
    monitor-exit v0

    .line 65
    goto :goto_0

    .line 66
    :catchall_0
    move-exception v1

    .line 67
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 68
    throw v1

    .line 69
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mPasterThread:Ljava/lang/Thread;

    .line 70
    .line 71
    if-eqz v0, :cond_2

    .line 72
    .line 73
    invoke-virtual {v0}, Ljava/lang/Thread;->isAlive()Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-eqz v0, :cond_2

    .line 78
    .line 79
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mPasterThread:Ljava/lang/Thread;

    .line 80
    .line 81
    monitor-enter v0

    .line 82
    :try_start_1
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mPasterThread:Ljava/lang/Thread;

    .line 83
    .line 84
    invoke-virtual {v1}, Ljava/lang/Object;->notify()V

    .line 85
    .line 86
    .line 87
    monitor-exit v0

    .line 88
    goto :goto_1

    .line 89
    :catchall_1
    move-exception v1

    .line 90
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 91
    throw v1

    .line 92
    :cond_2
    :goto_1
    return-void
.end method

.method private renameFile(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/io/File;

    .line 7
    .line 8
    invoke-direct {p1, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    if-nez p2, :cond_0

    .line 16
    .line 17
    invoke-direct {p0, v0, p1}, Lcom/auraudio/music/tools/FileManagementTool;->newRenameFile(Ljava/io/File;Ljava/io/File;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_0

    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 24
    .line 25
    const p2, 0x7f13058d

    .line 26
    .line 27
    .line 28
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method

.method private sendMsg(ILjava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->handler:Landroid/os/Handler;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    iput-object p2, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 10
    .line 11
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/tools/FileManagementTool;->handler:Landroid/os/Handler;

    .line 12
    .line 13
    invoke-virtual {p2, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private setDialogClickButtonCanClose(Landroid/content/DialogInterface;)V
    .locals 2

    .line 1
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "mShowing"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 17
    .line 18
    .line 19
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 20
    .line 21
    invoke-virtual {v0, p1, v1}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    .line 27
    :catch_0
    return-void
.end method

.method private setDialogClickButtonNotClose(Landroid/content/DialogInterface;)V
    .locals 2

    .line 1
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "mShowing"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 17
    .line 18
    .line 19
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 20
    .line 21
    invoke-virtual {v0, p1, v1}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    .line 27
    :catch_0
    return-void
.end method

.method private showWorkingDialog(Ljava/lang/String;)V
    .locals 3

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    const v2, 0x7f140154

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1, v2}, LP6/A;-><init>(Landroid/content/Context;I)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mCopyAlertDialog:LP6/A;

    .line 12
    .line 13
    const v1, 0x7f0d00fb

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mCopyAlertDialog:LP6/A;

    .line 20
    .line 21
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mCopyAlertDialog:LP6/A;

    .line 26
    .line 27
    iget-object v1, v1, LP6/A;->l:Landroid/view/View;

    .line 28
    .line 29
    iput-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool;->buttonContainerView:Landroid/view/View;

    .line 30
    .line 31
    const/16 v2, 0x8

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 34
    .line 35
    .line 36
    const v1, 0x7f0a04fe

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Landroid/widget/TextView;

    .line 44
    .line 45
    iput-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool;->loading_textview:Landroid/widget/TextView;

    .line 46
    .line 47
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mCopyAlertDialog:LP6/A;

    .line 48
    .line 49
    iget-object v1, v1, LP6/A;->f:Landroid/widget/TextView;

    .line 50
    .line 51
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 52
    .line 53
    .line 54
    const p1, 0x7f0a04ff

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    check-cast p1, Landroid/widget/TextView;

    .line 62
    .line 63
    iput-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->loadingfilename_textview:Landroid/widget/TextView;

    .line 64
    .line 65
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mCopyAlertDialog:LP6/A;

    .line 66
    .line 67
    iget-object p1, p1, LP6/A;->c:Landroid/widget/TextView;

    .line 68
    .line 69
    iput-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->stop_btn:Landroid/widget/TextView;

    .line 70
    .line 71
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 72
    .line 73
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    const v2, 0x7f130663

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 85
    .line 86
    .line 87
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mCopyAlertDialog:LP6/A;

    .line 88
    .line 89
    iget-object p1, p1, LP6/A;->d:Landroid/widget/TextView;

    .line 90
    .line 91
    iput-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->skip_btn:Landroid/widget/TextView;

    .line 92
    .line 93
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 94
    .line 95
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    const v2, 0x7f130617

    .line 100
    .line 101
    .line 102
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 107
    .line 108
    .line 109
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->skip_btn:Landroid/widget/TextView;

    .line 110
    .line 111
    new-instance v1, Lcom/auraudio/music/tools/FileManagementTool$10;

    .line 112
    .line 113
    invoke-direct {v1, p0}, Lcom/auraudio/music/tools/FileManagementTool$10;-><init>(Lcom/auraudio/music/tools/FileManagementTool;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 117
    .line 118
    .line 119
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->stop_btn:Landroid/widget/TextView;

    .line 120
    .line 121
    new-instance v1, Lcom/auraudio/music/tools/FileManagementTool$11;

    .line 122
    .line 123
    invoke-direct {v1, p0}, Lcom/auraudio/music/tools/FileManagementTool$11;-><init>(Lcom/auraudio/music/tools/FileManagementTool;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 127
    .line 128
    .line 129
    const p1, 0x7f0a06ba

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    check-cast p1, Landroid/widget/ProgressBar;

    .line 137
    .line 138
    iput-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mProgressBar:Landroid/widget/ProgressBar;

    .line 139
    .line 140
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->loading_textview:Landroid/widget/TextView;

    .line 141
    .line 142
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 143
    .line 144
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    const v1, 0x7f130529

    .line 149
    .line 150
    .line 151
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 156
    .line 157
    .line 158
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mCopyAlertDialog:LP6/A;

    .line 159
    .line 160
    const/4 v0, 0x0

    .line 161
    invoke-virtual {p1, v0}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 162
    .line 163
    .line 164
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mCopyAlertDialog:LP6/A;

    .line 165
    .line 166
    new-instance v0, Lcom/auraudio/music/tools/FileManagementTool$12;

    .line 167
    .line 168
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/FileManagementTool$12;-><init>(Lcom/auraudio/music/tools/FileManagementTool;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {p1, v0}, Landroid/app/Dialog;->setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)V

    .line 172
    .line 173
    .line 174
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mCopyAlertDialog:LP6/A;

    .line 175
    .line 176
    invoke-virtual {p1}, LP6/A;->show()V

    .line 177
    .line 178
    .line 179
    return-void
.end method

.method private threadWait()V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mDeletedThread:Ljava/lang/Thread;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Thread;->isAlive()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mDeletedThread:Ljava/lang/Thread;

    .line 12
    .line 13
    monitor-enter v0
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    :try_start_1
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mDeletedThread:Ljava/lang/Thread;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/Object;->wait()V

    .line 17
    .line 18
    .line 19
    monitor-exit v0

    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v1

    .line 22
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    :try_start_2
    throw v1

    .line 24
    :catch_0
    move-exception v0

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mPasterThread:Ljava/lang/Thread;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/Thread;->isAlive()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mPasterThread:Ljava/lang/Thread;

    .line 37
    .line 38
    monitor-enter v0
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_0

    .line 39
    :try_start_3
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mPasterThread:Ljava/lang/Thread;

    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/lang/Object;->wait()V

    .line 42
    .line 43
    .line 44
    monitor-exit v0

    .line 45
    goto :goto_2

    .line 46
    :catchall_1
    move-exception v1

    .line 47
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 48
    :try_start_4
    throw v1
    :try_end_4
    .catch Ljava/lang/InterruptedException; {:try_start_4 .. :try_end_4} :catch_0

    .line 49
    :goto_1
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    :goto_2
    return-void
.end method

.method private useContentProvider()V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-string v1, "android.intent.action.OPEN_DOCUMENT_TREE"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/Activity/MainMusicActivity;->R3()Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iput-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mActivity:Landroid/app/Activity;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    const/16 v2, 0x21

    .line 17
    .line 18
    invoke-virtual {v1, v0, v2}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method


# virtual methods
.method public cannotMoveChangeCopy(Ljava/util/List;Ljava/lang/String;Z)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "Z)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->isStopThread:Z

    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mList_SuccessFilePath:Ljava/util/List;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->isStopThread:Z

    .line 13
    .line 14
    new-instance v0, Ljava/lang/Thread;

    .line 15
    .line 16
    new-instance v1, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;

    .line 17
    .line 18
    invoke-direct {v1, p0, p1, p2, p3}, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;-><init>(Lcom/auraudio/music/tools/FileManagementTool;Ljava/util/List;Ljava/lang/String;Z)V

    .line 19
    .line 20
    .line 21
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mPasterThread:Ljava/lang/Thread;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public checkFreeSpaceEnough(Ljava/util/List;Ljava/lang/String;)Z
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            ")Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/FileManagementTool;->getAllFileSize(Ljava/util/List;)Ljava/lang/Long;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    new-instance p1, Ljava/io/File;

    .line 10
    .line 11
    invoke-direct {p1, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/io/File;->getFreeSpace()J

    .line 15
    .line 16
    .line 17
    move-result-wide p1

    .line 18
    cmp-long v2, v0, p1

    .line 19
    .line 20
    if-lez v2, :cond_0

    .line 21
    .line 22
    iget-object v2, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 23
    .line 24
    new-instance v3, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    iget-object v4, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 30
    .line 31
    const v5, 0x7f1301b2

    .line 32
    .line 33
    .line 34
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    iget-object v4, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 42
    .line 43
    invoke-static {v4, v0, v1}, Landroid/text/format/Formatter;->formatFileSize(Landroid/content/Context;J)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 51
    .line 52
    const v1, 0x7f1301fb

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 63
    .line 64
    invoke-static {v0, p1, p2}, Landroid/text/format/Formatter;->formatFileSize(Landroid/content/Context;J)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-static {v2, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    const/4 p1, 0x0

    .line 79
    return p1

    .line 80
    :cond_0
    const/4 p1, 0x1

    .line 81
    return p1
.end method

.method public checkIsInSamplePartition(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 3

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/io/File;->getFreeSpace()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    long-to-float p1, v0

    .line 11
    new-instance v0, Ljava/io/File;

    .line 12
    .line 13
    invoke-direct {v0, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/io/File;->getFreeSpace()J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    long-to-float p2, v0

    .line 21
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 22
    .line 23
    new-instance v1, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v2, "FileManagement   freespace1  "

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    new-instance v1, Ljava/lang/StringBuilder;

    .line 44
    .line 45
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 46
    .line 47
    .line 48
    const-string v2, "FileManagement   freespace2  "

    .line 49
    .line 50
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    cmpl-float p1, p1, p2

    .line 64
    .line 65
    if-nez p1, :cond_0

    .line 66
    .line 67
    const/4 p1, 0x1

    .line 68
    goto :goto_0

    .line 69
    :cond_0
    const/4 p1, 0x0

    .line 70
    :goto_0
    return p1
.end method

.method public copyFile(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/Boolean;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p3

    .line 8
    .line 9
    iget-boolean v4, v0, Lcom/auraudio/music/tools/FileManagementTool;->isStopThread:Z

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 14
    .line 15
    return-object v1

    .line 16
    :cond_0
    iput-object v1, v0, Lcom/auraudio/music/tools/FileManagementTool;->mCurrentWorkingPath:Ljava/lang/String;

    .line 17
    .line 18
    const/4 v4, 0x4

    .line 19
    const/4 v5, 0x0

    .line 20
    invoke-direct {v0, v4, v5}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    new-instance v4, Ljava/io/File;

    .line 24
    .line 25
    invoke-direct {v4, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v4}, Ljava/io/File;->exists()Z

    .line 29
    .line 30
    .line 31
    move-result v6

    .line 32
    const/16 v7, 0xf

    .line 33
    .line 34
    const/16 v8, 0xa

    .line 35
    .line 36
    const/16 v9, 0xd

    .line 37
    .line 38
    if-nez v6, :cond_1

    .line 39
    .line 40
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-direct {v0, v9, v1}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    invoke-direct/range {p0 .. p0}, Lcom/auraudio/music/tools/FileManagementTool;->threadWait()V

    .line 48
    .line 49
    .line 50
    invoke-direct {v0, v8, v5}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 54
    .line 55
    return-object v1

    .line 56
    :cond_1
    new-instance v6, Ljava/io/File;

    .line 57
    .line 58
    new-instance v10, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string v11, "/"

    .line 67
    .line 68
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v12

    .line 75
    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v10

    .line 82
    invoke-direct {v6, v10}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v6}, Ljava/io/File;->exists()Z

    .line 86
    .line 87
    .line 88
    move-result v10

    .line 89
    if-eqz v10, :cond_3

    .line 90
    .line 91
    invoke-virtual {v6}, Ljava/io/File;->isDirectory()Z

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    const-string v3, "   fromfilePath   "

    .line 96
    .line 97
    const-string v4, "FileManagementTool  toFile.getpath"

    .line 98
    .line 99
    if-eqz v2, :cond_2

    .line 100
    .line 101
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 102
    .line 103
    new-instance v7, Ljava/lang/StringBuilder;

    .line 104
    .line 105
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v6}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-virtual {v2, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    const/4 v1, 0x6

    .line 132
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-direct {v0, v9, v1}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    goto :goto_0

    .line 140
    :cond_2
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 141
    .line 142
    new-instance v7, Ljava/lang/StringBuilder;

    .line 143
    .line 144
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v6}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v4

    .line 154
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    invoke-virtual {v2, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    const/4 v1, 0x5

    .line 171
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    invoke-direct {v0, v9, v1}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    :goto_0
    invoke-direct/range {p0 .. p0}, Lcom/auraudio/music/tools/FileManagementTool;->threadWait()V

    .line 179
    .line 180
    .line 181
    invoke-direct {v0, v8, v5}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 185
    .line 186
    return-object v1

    .line 187
    :cond_3
    invoke-virtual {v4}, Ljava/io/File;->isDirectory()Z

    .line 188
    .line 189
    .line 190
    move-result v10

    .line 191
    if-eqz v10, :cond_8

    .line 192
    .line 193
    invoke-virtual {v4}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 194
    .line 195
    .line 196
    move-result-object v10

    .line 197
    array-length v10, v10

    .line 198
    const/4 v13, 0x1

    .line 199
    if-lez v10, :cond_5

    .line 200
    .line 201
    invoke-virtual {v6}, Ljava/io/File;->mkdir()Z

    .line 202
    .line 203
    .line 204
    move-result v6

    .line 205
    if-nez v6, :cond_4

    .line 206
    .line 207
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v6

    .line 211
    invoke-direct {v0, v2, v6}, Lcom/auraudio/music/tools/FileManagementTool;->newCreateFolder(Ljava/lang/String;Ljava/lang/String;)Z

    .line 212
    .line 213
    .line 214
    move-result v6

    .line 215
    if-nez v6, :cond_4

    .line 216
    .line 217
    const/4 v13, 0x0

    .line 218
    :cond_4
    if-eqz v13, :cond_7

    .line 219
    .line 220
    iget-object v6, v0, Lcom/auraudio/music/tools/FileManagementTool;->mList_SuccessFilePath:Ljava/util/List;

    .line 221
    .line 222
    invoke-interface {v6, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    invoke-virtual {v4}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    array-length v6, v1

    .line 230
    const/4 v10, 0x0

    .line 231
    :goto_1
    if-ge v10, v6, :cond_7

    .line 232
    .line 233
    aget-object v14, v1, v10

    .line 234
    .line 235
    invoke-virtual {v14}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v14

    .line 239
    new-instance v15, Ljava/lang/StringBuilder;

    .line 240
    .line 241
    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v15, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 245
    .line 246
    .line 247
    invoke-virtual {v15, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 248
    .line 249
    .line 250
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v12

    .line 254
    invoke-virtual {v15, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 255
    .line 256
    .line 257
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v12

    .line 261
    invoke-virtual {v0, v14, v12, v3}, Lcom/auraudio/music/tools/FileManagementTool;->copyFile(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/Boolean;

    .line 262
    .line 263
    .line 264
    add-int/lit8 v10, v10, 0x1

    .line 265
    .line 266
    goto :goto_1

    .line 267
    :cond_5
    invoke-virtual {v6}, Ljava/io/File;->mkdir()Z

    .line 268
    .line 269
    .line 270
    move-result v6

    .line 271
    if-nez v6, :cond_6

    .line 272
    .line 273
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v6

    .line 277
    invoke-direct {v0, v2, v6}, Lcom/auraudio/music/tools/FileManagementTool;->newCreateFolder(Ljava/lang/String;Ljava/lang/String;)Z

    .line 278
    .line 279
    .line 280
    move-result v2

    .line 281
    if-nez v2, :cond_6

    .line 282
    .line 283
    const/4 v13, 0x0

    .line 284
    :cond_6
    if-eqz v13, :cond_7

    .line 285
    .line 286
    iget-object v2, v0, Lcom/auraudio/music/tools/FileManagementTool;->mList_SuccessFilePath:Ljava/util/List;

    .line 287
    .line 288
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 289
    .line 290
    .line 291
    :cond_7
    if-nez v13, :cond_a

    .line 292
    .line 293
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 294
    .line 295
    .line 296
    move-result-object v1

    .line 297
    invoke-direct {v0, v9, v1}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 298
    .line 299
    .line 300
    invoke-direct/range {p0 .. p0}, Lcom/auraudio/music/tools/FileManagementTool;->threadWait()V

    .line 301
    .line 302
    .line 303
    invoke-direct {v0, v8, v5}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 304
    .line 305
    .line 306
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 307
    .line 308
    return-object v1

    .line 309
    :cond_8
    invoke-direct {v0, v4, v6, v3}, Lcom/auraudio/music/tools/FileManagementTool;->copyFileForStream(Ljava/io/File;Ljava/io/File;Z)Z

    .line 310
    .line 311
    .line 312
    move-result v2

    .line 313
    if-nez v2, :cond_9

    .line 314
    .line 315
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 316
    .line 317
    .line 318
    move-result-object v1

    .line 319
    invoke-direct {v0, v9, v1}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 320
    .line 321
    .line 322
    invoke-direct/range {p0 .. p0}, Lcom/auraudio/music/tools/FileManagementTool;->threadWait()V

    .line 323
    .line 324
    .line 325
    invoke-direct {v0, v8, v5}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 326
    .line 327
    .line 328
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 329
    .line 330
    return-object v1

    .line 331
    :cond_9
    iget-object v2, v0, Lcom/auraudio/music/tools/FileManagementTool;->mList_SuccessFilePath:Ljava/util/List;

    .line 332
    .line 333
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 334
    .line 335
    .line 336
    :cond_a
    if-eqz v3, :cond_b

    .line 337
    .line 338
    const/4 v1, 0x0

    .line 339
    invoke-direct {v0, v4, v1}, Lcom/auraudio/music/tools/FileManagementTool;->deletedFile(Ljava/io/File;Z)Z

    .line 340
    .line 341
    .line 342
    :cond_b
    invoke-direct {v0, v8, v5}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 343
    .line 344
    .line 345
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 346
    .line 347
    return-object v1
.end method

.method public createDialog(Ljava/lang/String;)V
    .locals 4

    .line 1
    new-instance v0, Landroid/widget/EditText;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/widget/EditText;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Landroid/text/InputFilter$LengthFilter;

    .line 9
    .line 10
    const/16 v2, 0x7d

    .line 11
    .line 12
    invoke-direct {v1, v2}, Landroid/text/InputFilter$LengthFilter;-><init>(I)V

    .line 13
    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    new-array v2, v2, [Landroid/text/InputFilter;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    aput-object v1, v2, v3

    .line 20
    .line 21
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setFilters([Landroid/text/InputFilter;)V

    .line 22
    .line 23
    .line 24
    new-instance v1, Lcom/auraudio/music/tools/FileManagementTool$3;

    .line 25
    .line 26
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/tools/FileManagementTool$3;-><init>(Lcom/auraudio/music/tools/FileManagementTool;Landroid/widget/EditText;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 33
    .line 34
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const v2, 0x7f13032d

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    .line 46
    .line 47
    .line 48
    new-instance v1, Landroid/app/AlertDialog$Builder;

    .line 49
    .line 50
    iget-object v2, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 51
    .line 52
    invoke-direct {v1, v2}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 53
    .line 54
    .line 55
    iget-object v2, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 56
    .line 57
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    const v3, 0x7f13045f

    .line 62
    .line 63
    .line 64
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {v1, v2}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 69
    .line 70
    .line 71
    const v2, 0x108009b

    .line 72
    .line 73
    .line 74
    invoke-virtual {v1, v2}, Landroid/app/AlertDialog$Builder;->setIcon(I)Landroid/app/AlertDialog$Builder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1, v0}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    .line 78
    .line 79
    .line 80
    iget-object v2, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 81
    .line 82
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    const v3, 0x7f13025e

    .line 87
    .line 88
    .line 89
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    new-instance v3, Lcom/auraudio/music/tools/FileManagementTool$4;

    .line 94
    .line 95
    invoke-direct {v3, p0, v0, p1}, Lcom/auraudio/music/tools/FileManagementTool$4;-><init>(Lcom/auraudio/music/tools/FileManagementTool;Landroid/widget/EditText;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v1, v2, v3}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 99
    .line 100
    .line 101
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 102
    .line 103
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    const v0, 0x7f1300ec

    .line 108
    .line 109
    .line 110
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    new-instance v0, Lcom/auraudio/music/tools/FileManagementTool$5;

    .line 115
    .line 116
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/FileManagementTool$5;-><init>(Lcom/auraudio/music/tools/FileManagementTool;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v1, p1, v0}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v1}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    iput-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mCreateAlertDialog:Landroid/app/AlertDialog;

    .line 127
    .line 128
    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    .line 129
    .line 130
    .line 131
    return-void
.end method

.method public deleteDialog(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Landroid/app/AlertDialog$Builder;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 9
    .line 10
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const v2, 0x7f130260

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 22
    .line 23
    .line 24
    const v1, 0x108001d

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setIcon(I)Landroid/app/AlertDialog$Builder;

    .line 28
    .line 29
    .line 30
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 31
    .line 32
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    const v2, 0x7f13025e

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    new-instance v2, Lcom/auraudio/music/tools/FileManagementTool$13;

    .line 44
    .line 45
    invoke-direct {v2, p0, p1}, Lcom/auraudio/music/tools/FileManagementTool$13;-><init>(Lcom/auraudio/music/tools/FileManagementTool;Ljava/util/List;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 52
    .line 53
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    const v1, 0x7f1300ec

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    const/4 v1, 0x0

    .line 65
    invoke-virtual {v0, p1, v1}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public deletedFile(Ljava/util/List;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mList_SuccessFilePath:Ljava/util/List;

    .line 2
    iput-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->deletedList:Ljava/util/List;

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 4
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f1301f0

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x3

    .line 5
    invoke-direct {p0, v1, v0}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->isStopThread:Z

    .line 7
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lcom/auraudio/music/tools/FileManagementTool$DeletedRunnable;

    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/tools/FileManagementTool$DeletedRunnable;-><init>(Lcom/auraudio/music/tools/FileManagementTool;Ljava/util/List;)V

    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    iput-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mDeletedThread:Ljava/lang/Thread;

    .line 8
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    const/4 p1, 0x1

    return p1
.end method

.method public getAllFileSize(Ljava/util/List;)Ljava/lang/Long;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/Long;"
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-lez v2, :cond_0

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Ljava/lang/String;

    .line 26
    .line 27
    new-instance v3, Ljava/io/File;

    .line 28
    .line 29
    invoke-direct {v3, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v3}, Lcom/auraudio/music/tools/FileManagementTool;->getFilseSize(Ljava/io/File;)J

    .line 33
    .line 34
    .line 35
    move-result-wide v2

    .line 36
    add-long/2addr v0, v2

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    return-object p1
.end method

.method public getAudioItem(Ljava/io/File;)Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, ".iso"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getIsoMediaInfoList(Ljava/lang/String;)Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-lez v0, :cond_0

    .line 40
    .line 41
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getIsoMediaInfoList(Ljava/lang/String;)Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    const/4 v0, 0x0

    .line 54
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    check-cast p1, Lcom/hiby/music/sdk/MediaInfo;

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    const/4 p1, 0x0

    .line 62
    goto :goto_0

    .line 63
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getMetaInfoSync(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    :goto_0
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->from(Lcom/hiby/music/sdk/MediaInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    return-object p1
.end method

.method public getFilseSize(Ljava/io/File;)J
    .locals 6

    .line 1
    invoke-virtual {p1}, Ljava/io/File;->isDirectory()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    array-length v0, p1

    .line 12
    const-wide/16 v1, 0x0

    .line 13
    .line 14
    if-lez v0, :cond_0

    .line 15
    .line 16
    array-length v0, p1

    .line 17
    const/4 v3, 0x0

    .line 18
    :goto_0
    if-ge v3, v0, :cond_0

    .line 19
    .line 20
    aget-object v4, p1, v3

    .line 21
    .line 22
    invoke-virtual {p0, v4}, Lcom/auraudio/music/tools/FileManagementTool;->getFilseSize(Ljava/io/File;)J

    .line 23
    .line 24
    .line 25
    move-result-wide v4

    .line 26
    add-long/2addr v1, v4

    .line 27
    add-int/lit8 v3, v3, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return-wide v1

    .line 31
    :cond_1
    invoke-virtual {p1}, Ljava/io/File;->length()J

    .line 32
    .line 33
    .line 34
    move-result-wide v0

    .line 35
    return-wide v0
.end method

.method public moveFiles(Ljava/util/List;Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mList_SuccessFilePath:Ljava/util/List;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const v1, 0x7f1302bf

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const/4 v1, 0x3

    .line 22
    invoke-direct {p0, v1, v0}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    iput-boolean v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->isStopThread:Z

    .line 27
    .line 28
    new-instance v0, Ljava/lang/Thread;

    .line 29
    .line 30
    new-instance v1, Lcom/auraudio/music/tools/FileManagementTool$MoveRunnable;

    .line 31
    .line 32
    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/tools/FileManagementTool$MoveRunnable;-><init>(Lcom/auraudio/music/tools/FileManagementTool;Ljava/util/List;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mPasterThread:Ljava/lang/Thread;

    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public moveFiles2(Ljava/util/List;Ljava/lang/String;)Z
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            ")Z"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->isStopThread:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    if-nez p1, :cond_1

    .line 8
    .line 9
    return v1

    .line 10
    :cond_1
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {p2, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v2, 0x4

    .line 21
    const/16 v3, 0xd

    .line 22
    .line 23
    const/16 v4, 0xa

    .line 24
    .line 25
    const/4 v5, 0x0

    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Ljava/lang/String;

    .line 33
    .line 34
    iput-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mCurrentWorkingPath:Ljava/lang/String;

    .line 35
    .line 36
    invoke-direct {p0, v2, v5}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    const/16 p1, 0xb

    .line 40
    .line 41
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-direct {p0, v3, p1}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    invoke-direct {p0}, Lcom/auraudio/music/tools/FileManagementTool;->threadWait()V

    .line 49
    .line 50
    .line 51
    invoke-direct {p0, v4, v5}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    return v1

    .line 55
    :cond_2
    const/4 v0, 0x0

    .line 56
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 57
    .line 58
    .line 59
    move-result v6

    .line 60
    if-ge v0, v6, :cond_d

    .line 61
    .line 62
    new-instance v6, Ljava/io/File;

    .line 63
    .line 64
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v7

    .line 68
    check-cast v7, Ljava/lang/String;

    .line 69
    .line 70
    invoke-direct {v6, v7}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v6}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v7

    .line 77
    iput-object v7, p0, Lcom/auraudio/music/tools/FileManagementTool;->mCurrentWorkingPath:Ljava/lang/String;

    .line 78
    .line 79
    invoke-direct {p0, v2, v5}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v6}, Ljava/io/File;->exists()Z

    .line 83
    .line 84
    .line 85
    move-result v7

    .line 86
    const/16 v8, 0xf

    .line 87
    .line 88
    if-eqz v7, :cond_c

    .line 89
    .line 90
    invoke-virtual {v6}, Ljava/io/File;->isFile()Z

    .line 91
    .line 92
    .line 93
    move-result v7

    .line 94
    if-eqz v7, :cond_4

    .line 95
    .line 96
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v7

    .line 100
    check-cast v7, Ljava/lang/String;

    .line 101
    .line 102
    invoke-direct {p0, v7, p2}, Lcom/auraudio/music/tools/FileManagementTool;->moveFile(Ljava/lang/String;Ljava/lang/String;)Z

    .line 103
    .line 104
    .line 105
    move-result v7

    .line 106
    if-nez v7, :cond_3

    .line 107
    .line 108
    goto/16 :goto_2

    .line 109
    .line 110
    :cond_3
    iget-object v7, p0, Lcom/auraudio/music/tools/FileManagementTool;->mList_SuccessFilePath:Ljava/util/List;

    .line 111
    .line 112
    invoke-virtual {v6}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v6

    .line 116
    invoke-interface {v7, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    goto/16 :goto_2

    .line 120
    .line 121
    :cond_4
    invoke-virtual {v6}, Ljava/io/File;->isDirectory()Z

    .line 122
    .line 123
    .line 124
    move-result v7

    .line 125
    if-eqz v7, :cond_b

    .line 126
    .line 127
    invoke-virtual {v6}, Ljava/io/File;->canRead()Z

    .line 128
    .line 129
    .line 130
    move-result v7

    .line 131
    if-eqz v7, :cond_b

    .line 132
    .line 133
    new-instance v7, Ljava/io/File;

    .line 134
    .line 135
    new-instance v9, Ljava/lang/StringBuilder;

    .line 136
    .line 137
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v9, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    sget-object v10, Ljava/io/File;->separator:Ljava/lang/String;

    .line 144
    .line 145
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {v6}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v10

    .line 152
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v9

    .line 159
    invoke-direct {v7, v9}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v7}, Ljava/io/File;->exists()Z

    .line 163
    .line 164
    .line 165
    move-result v9

    .line 166
    if-eqz v9, :cond_5

    .line 167
    .line 168
    const/4 p1, 0x6

    .line 169
    invoke-direct {p0, p1, v5}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 170
    .line 171
    .line 172
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    invoke-direct {p0, v3, p1}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    invoke-direct {p0}, Lcom/auraudio/music/tools/FileManagementTool;->threadWait()V

    .line 180
    .line 181
    .line 182
    invoke-direct {p0, v4, v5}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    return v1

    .line 186
    :cond_5
    invoke-virtual {v7}, Ljava/io/File;->mkdir()Z

    .line 187
    .line 188
    .line 189
    move-result v9

    .line 190
    if-nez v9, :cond_6

    .line 191
    .line 192
    invoke-virtual {v6}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v9

    .line 196
    invoke-direct {p0, p2, v9}, Lcom/auraudio/music/tools/FileManagementTool;->newCreateFolder(Ljava/lang/String;Ljava/lang/String;)Z

    .line 197
    .line 198
    .line 199
    move-result v9

    .line 200
    if-nez v9, :cond_7

    .line 201
    .line 202
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    invoke-direct {p0, v3, p1}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 207
    .line 208
    .line 209
    invoke-direct {p0}, Lcom/auraudio/music/tools/FileManagementTool;->threadWait()V

    .line 210
    .line 211
    .line 212
    invoke-direct {p0, v4, v5}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    return v1

    .line 216
    :cond_6
    iget-object v8, p0, Lcom/auraudio/music/tools/FileManagementTool;->mList_SuccessFilePath:Ljava/util/List;

    .line 217
    .line 218
    invoke-virtual {v6}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v9

    .line 222
    invoke-interface {v8, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    :cond_7
    invoke-virtual {v6}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 226
    .line 227
    .line 228
    move-result-object v8

    .line 229
    array-length v9, v8

    .line 230
    if-lez v9, :cond_9

    .line 231
    .line 232
    new-instance v9, Ljava/util/ArrayList;

    .line 233
    .line 234
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 235
    .line 236
    .line 237
    const/4 v10, 0x0

    .line 238
    :goto_1
    array-length v11, v8

    .line 239
    if-ge v10, v11, :cond_8

    .line 240
    .line 241
    aget-object v11, v8, v10

    .line 242
    .line 243
    invoke-virtual {v11}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v11

    .line 247
    invoke-interface {v9, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 248
    .line 249
    .line 250
    add-int/lit8 v10, v10, 0x1

    .line 251
    .line 252
    goto :goto_1

    .line 253
    :cond_8
    invoke-virtual {v7}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v8

    .line 257
    invoke-virtual {p0, v9, v8}, Lcom/auraudio/music/tools/FileManagementTool;->moveFiles2(Ljava/util/List;Ljava/lang/String;)Z

    .line 258
    .line 259
    .line 260
    :cond_9
    invoke-virtual {v7}, Ljava/io/File;->exists()Z

    .line 261
    .line 262
    .line 263
    move-result v7

    .line 264
    if-eqz v7, :cond_a

    .line 265
    .line 266
    invoke-virtual {v6}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 267
    .line 268
    .line 269
    move-result-object v7

    .line 270
    array-length v7, v7

    .line 271
    if-nez v7, :cond_a

    .line 272
    .line 273
    invoke-virtual {v6}, Ljava/io/File;->delete()Z

    .line 274
    .line 275
    .line 276
    move-result v7

    .line 277
    if-nez v7, :cond_a

    .line 278
    .line 279
    invoke-direct {p0, v6}, Lcom/auraudio/music/tools/FileManagementTool;->newDeleteFile(Ljava/io/File;)Z

    .line 280
    .line 281
    .line 282
    :cond_a
    :goto_2
    add-int/lit8 v0, v0, 0x1

    .line 283
    .line 284
    goto/16 :goto_0

    .line 285
    .line 286
    :cond_b
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 287
    .line 288
    .line 289
    move-result-object p1

    .line 290
    invoke-direct {p0, v3, p1}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 291
    .line 292
    .line 293
    invoke-direct {p0}, Lcom/auraudio/music/tools/FileManagementTool;->threadWait()V

    .line 294
    .line 295
    .line 296
    invoke-direct {p0, v4, v5}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 297
    .line 298
    .line 299
    return v1

    .line 300
    :cond_c
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 301
    .line 302
    .line 303
    move-result-object p1

    .line 304
    invoke-direct {p0, v3, p1}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 305
    .line 306
    .line 307
    invoke-direct {p0}, Lcom/auraudio/music/tools/FileManagementTool;->threadWait()V

    .line 308
    .line 309
    .line 310
    invoke-direct {p0, v4, v5}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 311
    .line 312
    .line 313
    return v1

    .line 314
    :cond_d
    invoke-direct {p0, v4, v5}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 315
    .line 316
    .line 317
    const/4 p1, 0x1

    .line 318
    return p1
.end method

.method public pasterFiles(Ljava/util/List;Ljava/lang/String;Z)Ljava/lang/Boolean;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "Z)",
            "Ljava/lang/Boolean;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mList_SuccessFilePath:Ljava/util/List;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const v1, 0x7f1302bf

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const/4 v1, 0x3

    .line 22
    invoke-direct {p0, v1, v0}, Lcom/auraudio/music/tools/FileManagementTool;->sendMsg(ILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    iput-boolean v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->isStopThread:Z

    .line 27
    .line 28
    new-instance v0, Ljava/lang/Thread;

    .line 29
    .line 30
    new-instance v1, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;

    .line 31
    .line 32
    invoke-direct {v1, p0, p1, p2, p3}, Lcom/auraudio/music/tools/FileManagementTool$PasterRunnable;-><init>(Lcom/auraudio/music/tools/FileManagementTool;Ljava/util/List;Ljava/lang/String;Z)V

    .line 33
    .line 34
    .line 35
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lcom/auraudio/music/tools/FileManagementTool;->mPasterThread:Ljava/lang/Thread;

    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 41
    .line 42
    .line 43
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 44
    .line 45
    return-object p1
.end method

.method public renameDialog(Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    .line 1
    new-instance v0, Landroid/widget/EditText;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/widget/EditText;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Landroid/text/InputFilter$LengthFilter;

    .line 9
    .line 10
    const/16 v2, 0x7d

    .line 11
    .line 12
    invoke-direct {v1, v2}, Landroid/text/InputFilter$LengthFilter;-><init>(I)V

    .line 13
    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    new-array v2, v2, [Landroid/text/InputFilter;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    aput-object v1, v2, v3

    .line 20
    .line 21
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setFilters([Landroid/text/InputFilter;)V

    .line 22
    .line 23
    .line 24
    new-instance v1, Lcom/auraudio/music/tools/FileManagementTool$6;

    .line 25
    .line 26
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/tools/FileManagementTool$6;-><init>(Lcom/auraudio/music/tools/FileManagementTool;Landroid/widget/EditText;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 30
    .line 31
    .line 32
    if-eqz p2, :cond_0

    .line 33
    .line 34
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    new-instance p2, Landroid/app/AlertDialog$Builder;

    .line 38
    .line 39
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 40
    .line 41
    invoke-direct {p2, v1}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 42
    .line 43
    .line 44
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 45
    .line 46
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    const v2, 0x7f13058c

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {p2, v1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 58
    .line 59
    .line 60
    const v1, 0x108009b

    .line 61
    .line 62
    .line 63
    invoke-virtual {p2, v1}, Landroid/app/AlertDialog$Builder;->setIcon(I)Landroid/app/AlertDialog$Builder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {p2, v0}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    .line 67
    .line 68
    .line 69
    new-instance v1, Lcom/auraudio/music/tools/FileManagementTool$7;

    .line 70
    .line 71
    invoke-direct {v1, p0}, Lcom/auraudio/music/tools/FileManagementTool$7;-><init>(Lcom/auraudio/music/tools/FileManagementTool;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p2, v1}, Landroid/app/AlertDialog$Builder;->setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)Landroid/app/AlertDialog$Builder;

    .line 75
    .line 76
    .line 77
    iget-object v1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 78
    .line 79
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    const v2, 0x7f13025e

    .line 84
    .line 85
    .line 86
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    new-instance v2, Lcom/auraudio/music/tools/FileManagementTool$8;

    .line 91
    .line 92
    invoke-direct {v2, p0, v0, p1}, Lcom/auraudio/music/tools/FileManagementTool$8;-><init>(Lcom/auraudio/music/tools/FileManagementTool;Landroid/widget/EditText;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p2, v1, v2}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 96
    .line 97
    .line 98
    iget-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mContext:Landroid/content/Context;

    .line 99
    .line 100
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    const v0, 0x7f1300ec

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    new-instance v0, Lcom/auraudio/music/tools/FileManagementTool$9;

    .line 112
    .line 113
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/FileManagementTool$9;-><init>(Lcom/auraudio/music/tools/FileManagementTool;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p2, p1, v0}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {p2}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    iput-object p1, p0, Lcom/auraudio/music/tools/FileManagementTool;->mCreateAlertDialog:Landroid/app/AlertDialog;

    .line 124
    .line 125
    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    .line 126
    .line 127
    .line 128
    return-void
.end method

.method public useUri(Landroid/net/Uri;)V
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NewApi"
        }
    .end annotation

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "path    "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    new-instance v1, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    const-string v2, "getAuthority     "

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-static {p1}, Landroid/provider/DocumentsContract;->getTreeDocumentId(Landroid/net/Uri;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    new-instance v2, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v3, "id   "

    .line 61
    .line 62
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {v0, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    new-instance v2, Ljava/lang/StringBuilder;

    .line 76
    .line 77
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 78
    .line 79
    .line 80
    const-string v3, "buildTreeDocumentUri    "

    .line 81
    .line 82
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-static {p1, v1}, Landroid/provider/DocumentsContract;->buildTreeDocumentUri(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    return-void
.end method
