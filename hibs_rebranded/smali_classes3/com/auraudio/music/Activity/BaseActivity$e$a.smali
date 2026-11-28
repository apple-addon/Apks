.class public Lcom/auraudio/music/Activity/BaseActivity$e$a;
.super Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/BaseActivity$e;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/io/File;

.field public final synthetic b:Lcom/auraudio/music/Activity/BaseActivity$e;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/BaseActivity$e;Ljava/io/File;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity$e$a;->b:Lcom/auraudio/music/Activity/BaseActivity$e;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/BaseActivity$e$a;->a:Ljava/io/File;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onCompleted()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onCompleted()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity$e$a;->b:Lcom/auraudio/music/Activity/BaseActivity$e;

    .line 5
    .line 6
    iget-object v1, v0, Lcom/auraudio/music/Activity/BaseActivity$e;->c:Lcom/auraudio/music/Activity/BaseActivity;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/auraudio/music/Activity/BaseActivity$e;->b:Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/auraudio/music/Activity/BaseActivity$e$a;->a:Ljava/io/File;

    .line 11
    .line 12
    invoke-static {v1, v0, v2}, Lcom/auraudio/music/Activity/BaseActivity;->access$600(Lcom/auraudio/music/Activity/BaseActivity;Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;Ljava/io/File;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity$e$a;->b:Lcom/auraudio/music/Activity/BaseActivity$e;

    .line 19
    .line 20
    iget-object v0, v0, Lcom/auraudio/music/Activity/BaseActivity$e;->c:Lcom/auraudio/music/Activity/BaseActivity;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/auraudio/music/Activity/BaseActivity$e$a;->a:Ljava/io/File;

    .line 23
    .line 24
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/Util;->installApk(Landroid/content/Context;Ljava/io/File;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity$e$a;->b:Lcom/auraudio/music/Activity/BaseActivity$e;

    .line 29
    .line 30
    iget-object v0, v0, Lcom/auraudio/music/Activity/BaseActivity$e;->c:Lcom/auraudio/music/Activity/BaseActivity;

    .line 31
    .line 32
    invoke-static {v0}, Lcom/auraudio/music/Activity/BaseActivity;->access$700(Lcom/auraudio/music/Activity/BaseActivity;)Landroid/content/Context;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iget-object v1, p0, Lcom/auraudio/music/Activity/BaseActivity$e$a;->b:Lcom/auraudio/music/Activity/BaseActivity$e;

    .line 37
    .line 38
    iget-object v1, v1, Lcom/auraudio/music/Activity/BaseActivity$e;->c:Lcom/auraudio/music/Activity/BaseActivity;

    .line 39
    .line 40
    const v2, 0x7f130741

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity$e$a;->b:Lcom/auraudio/music/Activity/BaseActivity$e;

    .line 51
    .line 52
    iget-object v0, v0, Lcom/auraudio/music/Activity/BaseActivity$e;->c:Lcom/auraudio/music/Activity/BaseActivity;

    .line 53
    .line 54
    iget-object v0, v0, Lcom/auraudio/music/Activity/BaseActivity;->finalDownFile:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;

    .line 55
    .line 56
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->setStop()V

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity$e$a;->b:Lcom/auraudio/music/Activity/BaseActivity$e;

    .line 60
    .line 61
    iget-object v0, v0, Lcom/auraudio/music/Activity/BaseActivity$e;->c:Lcom/auraudio/music/Activity/BaseActivity;

    .line 62
    .line 63
    const/4 v1, 0x0

    .line 64
    iput-object v1, v0, Lcom/auraudio/music/Activity/BaseActivity;->finalDownFile:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;

    .line 65
    .line 66
    return-void
.end method

.method public onErroe(Ljava/lang/String;I)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onErroe(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    invoke-static {}, LJ4/p;->s()LJ4/p;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity$e$a;->b:Lcom/auraudio/music/Activity/BaseActivity$e;

    .line 9
    .line 10
    iget-object v0, v0, Lcom/auraudio/music/Activity/BaseActivity$e;->c:Lcom/auraudio/music/Activity/BaseActivity;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, LJ4/p;->X(Landroid/content/Context;)V

    .line 13
    .line 14
    .line 15
    const/4 p1, -0x5

    .line 16
    if-ne p2, p1, :cond_0

    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity$e$a;->b:Lcom/auraudio/music/Activity/BaseActivity$e;

    .line 19
    .line 20
    iget-object p1, p1, Lcom/auraudio/music/Activity/BaseActivity$e;->c:Lcom/auraudio/music/Activity/BaseActivity;

    .line 21
    .line 22
    iget-object p1, p1, Lcom/auraudio/music/Activity/BaseActivity;->finalDownFile:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;

    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->setPause()V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity$e$a;->b:Lcom/auraudio/music/Activity/BaseActivity$e;

    .line 29
    .line 30
    iget-object p1, p1, Lcom/auraudio/music/Activity/BaseActivity$e;->c:Lcom/auraudio/music/Activity/BaseActivity;

    .line 31
    .line 32
    iget-object p1, p1, Lcom/auraudio/music/Activity/BaseActivity;->finalDownFile:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;

    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->setStop()V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity$e$a;->b:Lcom/auraudio/music/Activity/BaseActivity$e;

    .line 38
    .line 39
    iget-object p1, p1, Lcom/auraudio/music/Activity/BaseActivity$e;->c:Lcom/auraudio/music/Activity/BaseActivity;

    .line 40
    .line 41
    const/4 p2, 0x0

    .line 42
    iput-object p2, p1, Lcom/auraudio/music/Activity/BaseActivity;->finalDownFile:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;

    .line 43
    .line 44
    :goto_0
    return-void
.end method

.method public onLoading(JJ)V
    .locals 4

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onLoading(JJ)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity$e$a;->b:Lcom/auraudio/music/Activity/BaseActivity$e;

    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/Activity/BaseActivity$e;->a(Lcom/auraudio/music/Activity/BaseActivity$e;)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    int-to-long v0, v0

    .line 11
    const-wide/16 v2, 0x64

    .line 12
    .line 13
    mul-long p1, p1, v2

    .line 14
    .line 15
    div-long/2addr p1, p3

    .line 16
    cmp-long p3, v0, p1

    .line 17
    .line 18
    if-eqz p3, :cond_0

    .line 19
    .line 20
    iget-object p3, p0, Lcom/auraudio/music/Activity/BaseActivity$e$a;->b:Lcom/auraudio/music/Activity/BaseActivity$e;

    .line 21
    .line 22
    long-to-int p2, p1

    .line 23
    invoke-static {p3, p2}, Lcom/auraudio/music/Activity/BaseActivity$e;->b(Lcom/auraudio/music/Activity/BaseActivity$e;I)I

    .line 24
    .line 25
    .line 26
    invoke-static {}, LJ4/p;->s()LJ4/p;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iget-object p2, p0, Lcom/auraudio/music/Activity/BaseActivity$e$a;->b:Lcom/auraudio/music/Activity/BaseActivity$e;

    .line 31
    .line 32
    iget-object p3, p2, Lcom/auraudio/music/Activity/BaseActivity$e;->c:Lcom/auraudio/music/Activity/BaseActivity;

    .line 33
    .line 34
    invoke-static {p2}, Lcom/auraudio/music/Activity/BaseActivity$e;->a(Lcom/auraudio/music/Activity/BaseActivity$e;)I

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    invoke-virtual {p1, p3, p2}, LJ4/p;->W(Landroid/content/Context;I)V

    .line 39
    .line 40
    .line 41
    :cond_0
    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, LJ4/p;->s()LJ4/p;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v1, p0, Lcom/auraudio/music/Activity/BaseActivity$e$a;->b:Lcom/auraudio/music/Activity/BaseActivity$e;

    .line 9
    .line 10
    iget-object v1, v1, Lcom/auraudio/music/Activity/BaseActivity$e;->c:Lcom/auraudio/music/Activity/BaseActivity;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, LJ4/p;->S(Landroid/content/Context;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onSuccess(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onSuccess(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;)V

    .line 2
    .line 3
    .line 4
    invoke-static {}, LJ4/p;->s()LJ4/p;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity$e$a;->b:Lcom/auraudio/music/Activity/BaseActivity$e;

    .line 9
    .line 10
    iget-object v0, v0, Lcom/auraudio/music/Activity/BaseActivity$e;->c:Lcom/auraudio/music/Activity/BaseActivity;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, LJ4/p;->j(Landroid/content/Context;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
