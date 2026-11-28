.class Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;
.super Landroid/os/FileObserver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyFolderObserver"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver$OnEventRunnable;
    }
.end annotation


# instance fields
.field mClients:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;",
            ">;"
        }
    .end annotation
.end field

.field mPath:Ljava/lang/String;

.field private onEventRunnable:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver$OnEventRunnable;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 2
    .line 3
    const/16 p1, 0x7c4

    .line 4
    .line 5
    invoke-direct {p0, p2, p1}, Landroid/os/FileObserver;-><init>(Ljava/lang/String;I)V

    .line 6
    .line 7
    .line 8
    new-instance p1, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;->mClients:Ljava/util/List;

    .line 14
    .line 15
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver$OnEventRunnable;

    .line 16
    .line 17
    invoke-direct {p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver$OnEventRunnable;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;->onEventRunnable:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver$OnEventRunnable;

    .line 21
    .line 22
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;->mPath:Ljava/lang/String;

    .line 23
    .line 24
    return-void
.end method

.method public static synthetic access$700(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;->onEventImpl(ILjava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private onEventImpl(ILjava/lang/String;)V
    .locals 3

    .line 1
    and-int/lit16 v0, p1, 0x100

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/16 v2, 0x100

    .line 5
    .line 6
    if-eq v0, v2, :cond_6

    .line 7
    .line 8
    and-int/lit16 v0, p1, 0x80

    .line 9
    .line 10
    const/16 v2, 0x80

    .line 11
    .line 12
    if-ne v0, v2, :cond_0

    .line 13
    .line 14
    goto :goto_2

    .line 15
    :cond_0
    and-int/lit16 v0, p1, 0x200

    .line 16
    .line 17
    const/16 v2, 0x200

    .line 18
    .line 19
    if-eq v0, v2, :cond_4

    .line 20
    .line 21
    and-int/lit8 v0, p1, 0x40

    .line 22
    .line 23
    const/16 v2, 0x40

    .line 24
    .line 25
    if-ne v0, v2, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    and-int/lit16 p2, p1, 0x400

    .line 29
    .line 30
    const/16 v0, 0x400

    .line 31
    .line 32
    if-ne p2, v0, :cond_2

    .line 33
    .line 34
    goto :goto_4

    .line 35
    :cond_2
    and-int/lit8 p2, p1, 0x4

    .line 36
    .line 37
    const/4 v0, 0x4

    .line 38
    if-ne p2, v0, :cond_3

    .line 39
    .line 40
    goto :goto_4

    .line 41
    :cond_3
    new-instance p2, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    const-string v0, "tag-n wtf? unknown event "

    .line 47
    .line 48
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_4
    :goto_0
    invoke-static {p2}, Lorg/apache/commons/io/FilenameUtils;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 67
    .line 68
    .line 69
    move-result p2

    .line 70
    if-nez p2, :cond_8

    .line 71
    .line 72
    sget-object p2, Lcom/auraudio/music/smartplayer/utils/RecorderL;->supportTypeArray_File:[Ljava/lang/String;

    .line 73
    .line 74
    array-length v0, p2

    .line 75
    :goto_1
    if-ge v1, v0, :cond_a

    .line 76
    .line 77
    aget-object v2, p2, v1

    .line 78
    .line 79
    invoke-virtual {p1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-eqz v2, :cond_5

    .line 84
    .line 85
    goto :goto_4

    .line 86
    :cond_5
    add-int/lit8 v1, v1, 0x1

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_6
    :goto_2
    new-instance p1, Ljava/io/File;

    .line 90
    .line 91
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;->mPath:Ljava/lang/String;

    .line 92
    .line 93
    invoke-direct {p1, v0, p2}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1}, Ljava/io/File;->isDirectory()Z

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    if-eqz p1, :cond_7

    .line 101
    .line 102
    goto :goto_4

    .line 103
    :cond_7
    invoke-static {p2}, Lorg/apache/commons/io/FilenameUtils;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 108
    .line 109
    .line 110
    move-result p2

    .line 111
    if-nez p2, :cond_a

    .line 112
    .line 113
    sget-object p2, Lcom/auraudio/music/smartplayer/utils/RecorderL;->supportTypeArray_File:[Ljava/lang/String;

    .line 114
    .line 115
    array-length v0, p2

    .line 116
    :goto_3
    if-ge v1, v0, :cond_a

    .line 117
    .line 118
    aget-object v2, p2, v1

    .line 119
    .line 120
    invoke-virtual {p1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    if-eqz v2, :cond_9

    .line 125
    .line 126
    :cond_8
    :goto_4
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 127
    .line 128
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->access$600(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;)Landroid/os/Handler;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;->mPath:Ljava/lang/String;

    .line 133
    .line 134
    const/4 v0, 0x1

    .line 135
    invoke-virtual {p1, v0, p2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 140
    .line 141
    .line 142
    goto :goto_5

    .line 143
    :cond_9
    add-int/lit8 v1, v1, 0x1

    .line 144
    .line 145
    goto :goto_3

    .line 146
    :cond_a
    :goto_5
    return-void
.end method


# virtual methods
.method public addClient(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;->mClients:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;->mClients:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public onEvent(ILjava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;->onEventRunnable:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver$OnEventRunnable;

    .line 2
    .line 3
    iput p1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver$OnEventRunnable;->event:I

    .line 4
    .line 5
    iput-object p2, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver$OnEventRunnable;->path:Ljava/lang/String;

    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->access$600(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;)Landroid/os/Handler;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;->onEventRunnable:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver$OnEventRunnable;

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 19
    .line 20
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->access$600(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;)Landroid/os/Handler;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;->onEventRunnable:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver$OnEventRunnable;

    .line 25
    .line 26
    const-wide/16 v0, 0x2710

    .line 27
    .line 28
    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public removeClient(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;->mClients:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method
