.class Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$installButtonClickLisebter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "installButtonClickLisebter"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$installButtonClickLisebter;->this$0:Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private DownApp(Landroid/widget/ProgressBar;Landroid/widget/TextView;I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$installButtonClickLisebter;->this$0:Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->access$100(Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p3

    .line 11
    check-cast p3, Lcom/auraudio/music/tools/AppOnlineInfo;

    .line 12
    .line 13
    invoke-virtual {p3}, Lcom/auraudio/music/tools/AppOnlineInfo;->getPackage_name()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p2}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-interface {v1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$installButtonClickLisebter;->this$0:Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;

    .line 26
    .line 27
    invoke-static {v2}, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->access$200(Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;)Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    const v3, 0x7f1300ec

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_2

    .line 47
    .line 48
    invoke-virtual {p3}, Lcom/auraudio/music/tools/AppOnlineInfo;->isUpgradge()Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_0

    .line 53
    .line 54
    const p1, 0x7f130165

    .line 55
    .line 56
    .line 57
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(I)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    const p1, 0x7f13020c

    .line 62
    .line 63
    .line 64
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(I)V

    .line 65
    .line 66
    .line 67
    :goto_0
    invoke-static {}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->getInstance()Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {p1, v0}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->isContainsReq(Ljava/lang/String;)Z

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    if-eqz p1, :cond_1

    .line 76
    .line 77
    invoke-static {}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->getInstance()Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-virtual {p1, v0}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->getDownLoadReq(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-static {}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->getInstance()Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    invoke-virtual {p2, v0}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->removeDownloadReq(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    if-eqz p1, :cond_5

    .line 93
    .line 94
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->setPause()V

    .line 95
    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_1
    const-string p1, "AppInstalledListAdapter"

    .line 99
    .line 100
    const-string p2, "DownApp: is Being Download"

    .line 101
    .line 102
    invoke-static {p1, p2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 103
    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_2
    invoke-virtual {p2, v3}, Landroid/widget/TextView;->setText(I)V

    .line 107
    .line 108
    .line 109
    new-instance v1, Ljava/io/File;

    .line 110
    .line 111
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$installButtonClickLisebter;->this$0:Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;

    .line 112
    .line 113
    invoke-virtual {v2, p3}, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->getAppSavePath(Lcom/auraudio/music/tools/AppOnlineInfo;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    invoke-direct {v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    if-eqz v2, :cond_4

    .line 125
    .line 126
    :try_start_0
    new-instance v2, Ljava/io/FileInputStream;

    .line 127
    .line 128
    invoke-direct {v2, v1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 129
    .line 130
    .line 131
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$installButtonClickLisebter;->this$0:Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;

    .line 132
    .line 133
    invoke-virtual {v3, v2}, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->getMd5String(Ljava/io/InputStream;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    if-eqz v2, :cond_3

    .line 138
    .line 139
    invoke-virtual {p3}, Lcom/auraudio/music/tools/AppOnlineInfo;->getMd5()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v2

    .line 147
    if-eqz v2, :cond_3

    .line 148
    .line 149
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$installButtonClickLisebter;->this$0:Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;

    .line 150
    .line 151
    invoke-static {p1, v1, v0}, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->access$300(Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;Ljava/io/File;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    goto :goto_2

    .line 155
    :catch_0
    move-exception p1

    .line 156
    goto :goto_1

    .line 157
    :cond_3
    invoke-virtual {v1}, Ljava/io/File;->delete()Z

    .line 158
    .line 159
    .line 160
    invoke-direct {p0, p2, p3, v0, p1}, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$installButtonClickLisebter;->startDownload(Landroid/widget/TextView;Lcom/auraudio/music/tools/AppOnlineInfo;Ljava/lang/String;Landroid/widget/ProgressBar;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 161
    .line 162
    .line 163
    goto :goto_2

    .line 164
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 165
    .line 166
    .line 167
    goto :goto_2

    .line 168
    :cond_4
    invoke-direct {p0, p2, p3, v0, p1}, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$installButtonClickLisebter;->startDownload(Landroid/widget/TextView;Lcom/auraudio/music/tools/AppOnlineInfo;Ljava/lang/String;Landroid/widget/ProgressBar;)V

    .line 169
    .line 170
    .line 171
    :cond_5
    :goto_2
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$installButtonClickLisebter;Landroid/widget/ProgressBar;Landroid/widget/TextView;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$installButtonClickLisebter;->DownApp(Landroid/widget/ProgressBar;Landroid/widget/TextView;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private startDownload(Landroid/widget/TextView;Lcom/auraudio/music/tools/AppOnlineInfo;Ljava/lang/String;Landroid/widget/ProgressBar;)V
    .locals 8

    .line 1
    invoke-static {}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->getInstance()Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p3}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->isContainsReq(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p4, v0}, Landroid/view/View;->setVisibility(I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p4, v0}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 16
    .line 17
    .line 18
    new-instance v7, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$DownloadResult;

    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$installButtonClickLisebter;->this$0:Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;

    .line 21
    .line 22
    invoke-direct {v7, v0, p4, p2, p1}, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$DownloadResult;-><init>(Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;Landroid/widget/ProgressBar;Lcom/auraudio/music/tools/AppOnlineInfo;Landroid/widget/TextView;)V

    .line 23
    .line 24
    .line 25
    new-instance p1, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;

    .line 26
    .line 27
    iget-object p4, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$installButtonClickLisebter;->this$0:Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;

    .line 28
    .line 29
    invoke-static {p4}, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->access$200(Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;)Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-virtual {p2}, Lcom/auraudio/music/tools/AppOnlineInfo;->getApkdownLoadUrl()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    iget-object p4, p0, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$installButtonClickLisebter;->this$0:Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;

    .line 38
    .line 39
    invoke-virtual {p4, p2}, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->getAppSavePath(Lcom/auraudio/music/tools/AppOnlineInfo;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    const/4 v2, 0x0

    .line 44
    const/4 v3, 0x0

    .line 45
    move-object v1, p1

    .line 46
    invoke-direct/range {v1 .. v7}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;-><init>(ZLjava/lang/String;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;)V

    .line 47
    .line 48
    .line 49
    invoke-static {}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->getInstance()Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-virtual {p2, p3, p1}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->addDownloadReq(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    invoke-static {}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->getInstance()Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1, p3}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->getDownLoadReq(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    if-eqz p1, :cond_1

    .line 66
    .line 67
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->setRestart()V

    .line 68
    .line 69
    .line 70
    :cond_1
    :goto_0
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Landroid/widget/TextView;

    .line 3
    .line 4
    const v1, 0x7f0a00a7

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Ljava/lang/Integer;

    .line 12
    .line 13
    const v2, 0x7f0a00a8

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Landroid/widget/ProgressBar;

    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-direct {p0, p1, v0, v1}, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter$installButtonClickLisebter;->DownApp(Landroid/widget/ProgressBar;Landroid/widget/TextView;I)V

    .line 27
    .line 28
    .line 29
    return-void
.end method
