.class public Lcom/auraudio/music/Activity/BaseActivity$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/BaseActivity;->showUpdateVersionDialog(Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;

.field public final synthetic c:Lcom/auraudio/music/Activity/BaseActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/BaseActivity;Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity$e;->c:Lcom/auraudio/music/Activity/BaseActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/BaseActivity$e;->b:Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput p1, p0, Lcom/auraudio/music/Activity/BaseActivity$e;->a:I

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Activity/BaseActivity$e;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/Activity/BaseActivity$e;->a:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic b(Lcom/auraudio/music/Activity/BaseActivity$e;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/Activity/BaseActivity$e;->a:I

    .line 2
    .line 3
    return p1
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 9

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity$e;->c:Lcom/auraudio/music/Activity/BaseActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/BaseActivity;->access$500(Lcom/auraudio/music/Activity/BaseActivity;)LP6/A;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 8
    .line 9
    .line 10
    new-instance p1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity$e;->c:Lcom/auraudio/music/Activity/BaseActivity;

    .line 16
    .line 17
    const-string v1, "update"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v0, "/HiByMusic"

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity$e;->b:Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->getVersionNumber()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v0, ".apk"

    .line 45
    .line 46
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v6

    .line 53
    new-instance p1, Ljava/io/File;

    .line 54
    .line 55
    invoke-direct {p1, v6}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity$e;->c:Lcom/auraudio/music/Activity/BaseActivity;

    .line 59
    .line 60
    iget-object v1, p0, Lcom/auraudio/music/Activity/BaseActivity$e;->b:Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;

    .line 61
    .line 62
    invoke-static {v0, v1, p1}, Lcom/auraudio/music/Activity/BaseActivity;->access$600(Lcom/auraudio/music/Activity/BaseActivity;Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;Ljava/io/File;)Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-eqz v0, :cond_0

    .line 67
    .line 68
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity$e;->c:Lcom/auraudio/music/Activity/BaseActivity;

    .line 69
    .line 70
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/Util;->installApk(Landroid/content/Context;Ljava/io/File;)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity$e;->c:Lcom/auraudio/music/Activity/BaseActivity;

    .line 75
    .line 76
    iget-object v1, v0, Lcom/auraudio/music/Activity/BaseActivity;->finalDownFile:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;

    .line 77
    .line 78
    if-nez v1, :cond_1

    .line 79
    .line 80
    new-instance v8, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;

    .line 81
    .line 82
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    iget-object v1, p0, Lcom/auraudio/music/Activity/BaseActivity$e;->b:Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;

    .line 87
    .line 88
    invoke-virtual {v1}, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->getDownUrl()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v5

    .line 92
    new-instance v7, Lcom/auraudio/music/Activity/BaseActivity$e$a;

    .line 93
    .line 94
    invoke-direct {v7, p0, p1}, Lcom/auraudio/music/Activity/BaseActivity$e$a;-><init>(Lcom/auraudio/music/Activity/BaseActivity$e;Ljava/io/File;)V

    .line 95
    .line 96
    .line 97
    const/4 v2, 0x1

    .line 98
    const/4 v3, 0x0

    .line 99
    move-object v1, v8

    .line 100
    invoke-direct/range {v1 .. v7}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;-><init>(ZLjava/lang/String;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;)V

    .line 101
    .line 102
    .line 103
    iput-object v8, v0, Lcom/auraudio/music/Activity/BaseActivity;->finalDownFile:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_1
    sget-object p1, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownState;->PAUSE:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownState;

    .line 107
    .line 108
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->getDownInfo()Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getState()Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownState;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    if-eqz p1, :cond_2

    .line 121
    .line 122
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity$e;->c:Lcom/auraudio/music/Activity/BaseActivity;

    .line 123
    .line 124
    iget-object p1, p1, Lcom/auraudio/music/Activity/BaseActivity;->finalDownFile:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;

    .line 125
    .line 126
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->setRestart()V

    .line 127
    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity$e;->c:Lcom/auraudio/music/Activity/BaseActivity;

    .line 131
    .line 132
    invoke-static {p1}, Lcom/auraudio/music/Activity/BaseActivity;->access$700(Lcom/auraudio/music/Activity/BaseActivity;)Landroid/content/Context;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    const v0, 0x7f13000c

    .line 137
    .line 138
    .line 139
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 140
    .line 141
    .line 142
    :goto_0
    return-void
.end method
