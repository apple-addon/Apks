.class public Lcom/auraudio/music/tools/FileFitVersionTool;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/tools/FileFitVersionTool$AndroidVersion;
    }
.end annotation


# static fields
.field public static final DOCUMENT_ROOT_TREE_STRING:Ljava/lang/String; = "DOCUMENT_ROOT_TREE_STRING"

.field public static final DOCUMENT_TREE_STRING:Ljava/lang/String; = "DOCUMENT_TREE_STRING"

.field public static final InnerStorageUri:Ljava/lang/String; = "/tree/primary"

.field public static final RequestCode:I = 0x21

.field public static final StartUri:Ljava/lang/String; = "content://com.android.externalstorage.documents/tree/"

.field public static final TAG:Ljava/lang/String; = "FileFitVersionTool"

.field private static instance:Lcom/auraudio/music/tools/FileFitVersionTool;


# instance fields
.field private index:I

.field public isDialogShowing:Z

.field private mContext:Landroid/content/Context;

.field private mHandler:Landroid/os/Handler;

.field private mRequestContentProviderCallback:Lcom/auraudio/music/Activity/MainMusicActivity$l;

.field private mainUri:Landroid/net/Uri;

.field public rootUri:Ljava/lang/String;

.field private roots:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field private version:Lcom/auraudio/music/tools/FileFitVersionTool$AndroidVersion;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/os/Handler;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->rootUri:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput v0, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->index:I

    .line 10
    .line 11
    iput-boolean v0, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->isDialogShowing:Z

    .line 12
    .line 13
    iput-object p1, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->mContext:Landroid/content/Context;

    .line 14
    .line 15
    iput-object p2, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->mHandler:Landroid/os/Handler;

    .line 16
    .line 17
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 18
    .line 19
    const/16 v1, 0x17

    .line 20
    .line 21
    if-lt p2, v1, :cond_0

    .line 22
    .line 23
    sget-object p2, Lcom/auraudio/music/tools/FileFitVersionTool$AndroidVersion;->Above_6_0:Lcom/auraudio/music/tools/FileFitVersionTool$AndroidVersion;

    .line 24
    .line 25
    iput-object p2, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->version:Lcom/auraudio/music/tools/FileFitVersionTool$AndroidVersion;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    sget-object p2, Lcom/auraudio/music/tools/FileFitVersionTool$AndroidVersion;->Above_5_0:Lcom/auraudio/music/tools/FileFitVersionTool$AndroidVersion;

    .line 29
    .line 30
    iput-object p2, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->version:Lcom/auraudio/music/tools/FileFitVersionTool$AndroidVersion;

    .line 31
    .line 32
    :goto_0
    invoke-static {p1}, Lcom/auraudio/music/tools/FileTools;->initSDcardList(Landroid/content/Context;)Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    iput-object p1, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->roots:Ljava/util/List;

    .line 37
    .line 38
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1}, Ljava/io/File;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    :goto_1
    iget-object p2, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->roots:Ljava/util/List;

    .line 47
    .line 48
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    if-ge v0, p2, :cond_2

    .line 53
    .line 54
    iget-object p2, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->roots:Ljava/util/List;

    .line 55
    .line 56
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    check-cast p2, Ljava/io/File;

    .line 61
    .line 62
    invoke-virtual {p2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    invoke-virtual {p2, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 67
    .line 68
    .line 69
    move-result p2

    .line 70
    if-eqz p2, :cond_1

    .line 71
    .line 72
    iput v0, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->index:I

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_2
    :goto_2
    invoke-direct {p0}, Lcom/auraudio/music/tools/FileFitVersionTool;->initRequestContentProviderCallback()V

    .line 79
    .line 80
    .line 81
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/tools/FileFitVersionTool;)Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->mainUri:Landroid/net/Uri;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$002(Lcom/auraudio/music/tools/FileFitVersionTool;Landroid/net/Uri;)Landroid/net/Uri;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->mainUri:Landroid/net/Uri;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$100(Lcom/auraudio/music/tools/FileFitVersionTool;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static getInstance()Lcom/auraudio/music/tools/FileFitVersionTool;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/FileFitVersionTool;->instance:Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 2
    .line 3
    return-object v0
.end method

.method private initRequestContentProviderCallback()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/tools/FileFitVersionTool$1;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/FileFitVersionTool$1;-><init>(Lcom/auraudio/music/tools/FileFitVersionTool;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->mRequestContentProviderCallback:Lcom/auraudio/music/Activity/MainMusicActivity$l;

    .line 7
    .line 8
    return-void
.end method

.method public static initTool(Landroid/content/Context;Landroid/os/Handler;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/FileFitVersionTool;->instance:Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 6
    .line 7
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/tools/FileFitVersionTool;-><init>(Landroid/content/Context;Landroid/os/Handler;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/tools/FileFitVersionTool;->instance:Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 11
    .line 12
    :cond_0
    return-void
.end method


# virtual methods
.method public checkErrorVersion()Z
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->version:Lcom/auraudio/music/tools/FileFitVersionTool$AndroidVersion;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/tools/FileFitVersionTool$AndroidVersion;->Above_5_0:Lcom/auraudio/music/tools/FileFitVersionTool$AndroidVersion;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eq v0, v1, :cond_1

    .line 7
    .line 8
    sget-object v1, Lcom/auraudio/music/tools/FileFitVersionTool$AndroidVersion;->Above_6_0:Lcom/auraudio/music/tools/FileFitVersionTool$AndroidVersion;

    .line 9
    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    return v2

    .line 14
    :cond_1
    :goto_0
    invoke-static {}, Lcom/auraudio/music/Activity/MainMusicActivity;->R3()Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const-string v3, "DOCUMENT_TREE_STRING"

    .line 23
    .line 24
    const-string v4, ""

    .line 25
    .line 26
    invoke-virtual {v1, v3, v0, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    const/4 v5, 0x1

    .line 35
    if-nez v3, :cond_2

    .line 36
    .line 37
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 38
    .line 39
    new-instance v3, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    const-string v6, "DOCUMENT_TREE_STRING : "

    .line 45
    .line 46
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    iput-object v1, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->mainUri:Landroid/net/Uri;

    .line 64
    .line 65
    iget-object v1, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->mContext:Landroid/content/Context;

    .line 66
    .line 67
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    iget-object v2, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->mainUri:Landroid/net/Uri;

    .line 72
    .line 73
    const/4 v3, 0x3

    .line 74
    invoke-virtual {v1, v2, v3}, Landroid/content/ContentResolver;->takePersistableUriPermission(Landroid/net/Uri;I)V

    .line 75
    .line 76
    .line 77
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    const-string v2, "DOCUMENT_ROOT_TREE_STRING"

    .line 82
    .line 83
    invoke-virtual {v1, v2, v0, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    iput-object v0, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->rootUri:Ljava/lang/String;

    .line 88
    .line 89
    return v5

    .line 90
    :cond_2
    invoke-virtual {p0, v5}, Lcom/auraudio/music/tools/FileFitVersionTool;->showChooseDialog(Z)V

    .line 91
    .line 92
    .line 93
    return v2
.end method

.method public checkIsChildPath(Ljava/lang/String;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->mainUri:Landroid/net/Uri;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "%3A"

    .line 8
    .line 9
    const-string v2, ":"

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "%2F"

    .line 16
    .line 17
    const-string v2, "/"

    .line 18
    .line 19
    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    return p1
.end method

.method public createDirectory(Landroid/net/Uri;Ljava/lang/String;)Z
    .locals 3
    .annotation build Lf/X;
        api = 0x15
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    iget-object v1, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->mContext:Landroid/content/Context;

    .line 5
    .line 6
    invoke-static {v1, p1}, Landroid/provider/DocumentsContract;->isDocumentUri(Landroid/content/Context;Landroid/net/Uri;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->mContext:Landroid/content/Context;

    .line 13
    .line 14
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const-string v2, "vnd.android.document/directory"

    .line 19
    .line 20
    invoke-static {v1, p1, v2, p2}, Landroid/provider/DocumentsContract;->createDocument(Landroid/content/ContentResolver;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 21
    .line 22
    .line 23
    move-result-object p1
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    const/4 p1, 0x1

    .line 27
    return p1

    .line 28
    :cond_0
    return v0

    .line 29
    :catch_0
    move-exception p1

    .line 30
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    return v0
.end method

.method public createFile(Landroid/net/Uri;Ljava/lang/String;)Ljava/io/OutputStream;
    .locals 6
    .annotation build Lf/X;
        api = 0x15
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_4

    .line 3
    .line 4
    iget-object v1, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->mContext:Landroid/content/Context;

    .line 5
    .line 6
    invoke-static {v1, p1}, Landroid/provider/DocumentsContract;->isDocumentUri(Landroid/content/Context;Landroid/net/Uri;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_4

    .line 11
    .line 12
    :try_start_0
    invoke-static {p2}, Lcom/auraudio/music/tools/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    const-string v2, "audio/*"

    .line 17
    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    const/4 v3, 0x0

    .line 22
    :goto_0
    :try_start_1
    sget-object v4, Lcom/auraudio/music/smartplayer/utils/RecorderL;->supportTypeArray_AudioFile:[Ljava/lang/String;

    .line 23
    .line 24
    array-length v5, v4

    .line 25
    if-ge v3, v5, :cond_2

    .line 26
    .line 27
    aget-object v4, v4, v3

    .line 28
    .line 29
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-eqz v4, :cond_1

    .line 34
    .line 35
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/RecorderL;->mimeTypeArray_AudioFile:[Ljava/lang/String;

    .line 36
    .line 37
    aget-object v2, v1, v3

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :catch_0
    move-exception p1

    .line 41
    goto :goto_2

    .line 42
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    :goto_1
    iget-object v1, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->mContext:Landroid/content/Context;

    .line 46
    .line 47
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-static {v1, p1, v2, p2}, Landroid/provider/DocumentsContract;->createDocument(Landroid/content/ContentResolver;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    if-eqz p1, :cond_3

    .line 56
    .line 57
    iget-object p2, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->mContext:Landroid/content/Context;

    .line 58
    .line 59
    invoke-virtual {p2}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-virtual {p2, p1}, Landroid/content/ContentResolver;->openOutputStream(Landroid/net/Uri;)Ljava/io/OutputStream;

    .line 64
    .line 65
    .line 66
    move-result-object p1
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_0

    .line 67
    return-object p1

    .line 68
    :cond_3
    return-object v0

    .line 69
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 70
    .line 71
    .line 72
    :cond_4
    return-object v0
.end method

.method public deleteFile(Landroid/net/Uri;)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    iget-object v1, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->mContext:Landroid/content/Context;

    .line 5
    .line 6
    invoke-static {v1, p1}, Landroid/provider/DocumentsContract;->isDocumentUri(Landroid/content/Context;Landroid/net/Uri;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->mContext:Landroid/content/Context;

    .line 13
    .line 14
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-static {v1, p1}, Landroid/provider/DocumentsContract;->deleteDocument(Landroid/content/ContentResolver;Landroid/net/Uri;)Z

    .line 19
    .line 20
    .line 21
    move-result p1
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    const/4 p1, 0x1

    .line 25
    return p1

    .line 26
    :cond_0
    return v0

    .line 27
    :catch_0
    move-exception p1

    .line 28
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    return v0
.end method

.method public getDocumentUri(Ljava/lang/String;)Landroid/net/Uri;
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->roots:Ljava/util/List;

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->index:I

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/io/File;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Ljava/io/File;

    .line 16
    .line 17
    invoke-direct {v1, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    const/4 v3, 0x0

    .line 25
    if-nez v2, :cond_0

    .line 26
    .line 27
    return-object v3

    .line 28
    :cond_0
    invoke-virtual {v1}, Ljava/io/File;->isDirectory()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    const-string v2, "/"

    .line 33
    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    invoke-virtual {p1, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-nez v1, :cond_1

    .line 41
    .line 42
    new-instance v1, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    :cond_1
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_2

    .line 62
    .line 63
    return-object v3

    .line 64
    :cond_2
    const/4 v0, 0x0

    .line 65
    const/4 v1, 0x0

    .line 66
    :goto_0
    iget-object v4, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->roots:Ljava/util/List;

    .line 67
    .line 68
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    if-ge v1, v4, :cond_7

    .line 73
    .line 74
    iget v4, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->index:I

    .line 75
    .line 76
    if-ne v1, v4, :cond_3

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_3
    new-instance v4, Ljava/lang/StringBuilder;

    .line 80
    .line 81
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 82
    .line 83
    .line 84
    iget-object v5, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->roots:Ljava/util/List;

    .line 85
    .line 86
    invoke-interface {v5, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    check-cast v5, Ljava/io/File;

    .line 91
    .line 92
    invoke-virtual {v5}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    invoke-virtual {p1, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 107
    .line 108
    .line 109
    move-result v5

    .line 110
    if-eqz v5, :cond_6

    .line 111
    .line 112
    invoke-virtual {p1, v4}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    const/4 v2, -0x1

    .line 117
    if-eq v1, v2, :cond_7

    .line 118
    .line 119
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 120
    .line 121
    .line 122
    move-result v2

    .line 123
    add-int/2addr v1, v2

    .line 124
    invoke-virtual {p1, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    iget-object v1, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->rootUri:Ljava/lang/String;

    .line 129
    .line 130
    const-string v2, ""

    .line 131
    .line 132
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    if-nez v1, :cond_5

    .line 137
    .line 138
    new-instance v1, Ljava/lang/StringBuilder;

    .line 139
    .line 140
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 141
    .line 142
    .line 143
    iget-object v2, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->rootUri:Ljava/lang/String;

    .line 144
    .line 145
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/FileFitVersionTool;->checkIsChildPath(Ljava/lang/String;)Z

    .line 156
    .line 157
    .line 158
    move-result v1

    .line 159
    if-eqz v1, :cond_4

    .line 160
    .line 161
    const/16 v0, 0x35

    .line 162
    .line 163
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    iget-object v0, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->mainUri:Landroid/net/Uri;

    .line 168
    .line 169
    invoke-static {v0, p1}, Landroid/provider/DocumentsContract;->buildDocumentUriUsingTree(Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    return-object p1

    .line 174
    :cond_4
    invoke-virtual {p0, v0}, Lcom/auraudio/music/tools/FileFitVersionTool;->showChooseDialog(Z)V

    .line 175
    .line 176
    .line 177
    :cond_5
    return-object v3

    .line 178
    :cond_6
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 179
    .line 180
    goto :goto_0

    .line 181
    :cond_7
    return-object v3
.end method

.method public getRequestContentProviderCallBack()Lcom/auraudio/music/Activity/MainMusicActivity$l;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->mRequestContentProviderCallback:Lcom/auraudio/music/Activity/MainMusicActivity$l;

    .line 2
    .line 3
    return-object v0
.end method

.method public getVersion()Lcom/auraudio/music/tools/FileFitVersionTool$AndroidVersion;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->version:Lcom/auraudio/music/tools/FileFitVersionTool$AndroidVersion;

    .line 2
    .line 3
    return-object v0
.end method

.method public renameTo(Landroid/net/Uri;Ljava/lang/String;)Z
    .locals 2
    .annotation build Lf/X;
        api = 0x15
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    iget-object v1, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->mContext:Landroid/content/Context;

    .line 5
    .line 6
    invoke-static {v1, p1}, Landroid/provider/DocumentsContract;->isDocumentUri(Landroid/content/Context;Landroid/net/Uri;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->mContext:Landroid/content/Context;

    .line 13
    .line 14
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-static {v1, p1, p2}, Landroid/provider/DocumentsContract;->renameDocument(Landroid/content/ContentResolver;Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;

    .line 19
    .line 20
    .line 21
    move-result-object p1
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    const/4 p1, 0x1

    .line 25
    return p1

    .line 26
    :cond_0
    return v0

    .line 27
    :catch_0
    move-exception p1

    .line 28
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    return v0
.end method

.method public setDocumentTree()Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/Activity/MainMusicActivity;->R3()Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/app/Activity;->isTaskRoot()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    new-instance v1, Landroid/content/Intent;

    .line 14
    .line 15
    const-string v2, "android.intent.action.OPEN_DOCUMENT_TREE"

    .line 16
    .line 17
    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const/16 v2, 0x21

    .line 21
    .line 22
    invoke-virtual {v0, v1, v2}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    return v0

    .line 27
    :cond_0
    const/4 v0, 0x0

    .line 28
    return v0
.end method

.method public showChooseDialog(Z)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->isDialogShowing:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/FileFitVersionTool;->mHandler:Landroid/os/Handler;

    .line 7
    .line 8
    new-instance v1, Lcom/auraudio/music/tools/FileFitVersionTool$2;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/tools/FileFitVersionTool$2;-><init>(Lcom/auraudio/music/tools/FileFitVersionTool;Z)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 14
    .line 15
    .line 16
    return-void
.end method
