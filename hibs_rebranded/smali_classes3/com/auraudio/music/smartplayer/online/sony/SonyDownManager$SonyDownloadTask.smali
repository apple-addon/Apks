.class public Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SonyDownloadTask"
.end annotation


# instance fields
.field private downCompelte:Z

.field private downFileResult:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;

.field private finalDownFiles:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;

.field private isDownloading:Z

.field private isEncrypt:Z

.field private isStop:Z

.field private final mSonyAudioInfoBean:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

.field private name:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->downCompelte:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->isDownloading:Z

    .line 8
    .line 9
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->isStop:Z

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->isEncrypt:Z

    .line 13
    .line 14
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->mSonyAudioInfoBean:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getName()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->name:Ljava/lang/String;

    .line 21
    .line 22
    const-string v0, "\""

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->name:Ljava/lang/String;

    .line 31
    .line 32
    const-string v1, ""

    .line 33
    .line 34
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->name:Ljava/lang/String;

    .line 39
    .line 40
    :cond_0
    return-void
.end method

.method public static synthetic access$1002(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->isStop:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$1102(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->isDownloading:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$500(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$502(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$600(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->mSonyAudioInfoBean:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->finalDownFiles:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$702(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->finalDownFiles:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$800(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->downFileResult:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$902(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->downCompelte:Z

    .line 2
    .line 3
    return p1
.end method


# virtual methods
.method public cancelDownload()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->finalDownFiles:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->setStop()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->finalDownFiles:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->deleteDown()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public getSonyAudioInfoBean()Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->mSonyAudioInfoBean:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public isDownComplete()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->downCompelte:Z

    .line 2
    .line 3
    return v0
.end method

.method public isDownloading()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->isDownloading:Z

    .line 2
    .line 3
    return v0
.end method

.method public isStop()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->isStop:Z

    .line 2
    .line 3
    return v0
.end method

.method public setDownloadListener(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->downFileResult:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;

    .line 2
    .line 3
    return-void
.end method

.method public startDownload()V
    .locals 8

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getSonyUserVipData()Lcom/auraudio/music/online/sony/SonyUserVipData;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getSonyUserVipData()Lcom/auraudio/music/online/sony/SonyUserVipData;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/online/sony/SonyUserVipData;->getPhoneTailNo()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    :cond_0
    move-object v5, v1

    .line 33
    move-object v6, v2

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const-string v1, ""

    .line 36
    .line 37
    move-object v5, v1

    .line 38
    move-object v6, v5

    .line 39
    :goto_0
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->isEncrypt:Z

    .line 40
    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    new-instance v0, Ljava/lang/StringBuilder;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->mSonyAudioInfoBean:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 53
    .line 54
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getPassValue(Ljava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getIvValue()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    goto :goto_1

    .line 81
    :cond_2
    const/4 v0, 0x0

    .line 82
    :goto_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->mSonyAudioInfoBean:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 87
    .line 88
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    new-instance v7, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;

    .line 93
    .line 94
    invoke-direct {v7, p0, v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    const-string v4, "T"

    .line 98
    .line 99
    invoke-virtual/range {v2 .. v7}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getDownloadUrl(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V

    .line 100
    .line 101
    .line 102
    return-void
.end method
