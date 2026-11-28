.class public Lcom/auraudio/music/ui/fragment/H;
.super Lcom/auraudio/music/ui/fragment/L0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/fragment/H$A;,
        Lcom/auraudio/music/ui/fragment/H$w;,
        Lcom/auraudio/music/ui/fragment/H$C;,
        Lcom/auraudio/music/ui/fragment/H$z;,
        Lcom/auraudio/music/ui/fragment/H$x;,
        Lcom/auraudio/music/ui/fragment/H$y;,
        Lcom/auraudio/music/ui/fragment/H$B;
    }
.end annotation


# static fields
.field public static final C1:Ljava/lang/String; = "PCM"

.field public static final I1:Ljava/lang/String; = "is_open_before_open_driver_mode"

.field public static final T1:Ljava/lang/String; = "DoP"

.field public static final V1:Ljava/lang/String; = "Native"

.field public static final b2:I = 0x3

.field public static final g2:Ljava/lang/String; = "usb_audio_access_is_open"

.field public static final h2:Ljava/lang/String; = "usb_pop_up_is_open"

.field public static final p2:Ljava/lang/String; = "clickToPlayer"


# instance fields
.field public C:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public D:Landroid/os/Handler;

.field public E:Lcom/auraudio/music/ui/fragment/H$z;

.field public H:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public I:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public K:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public L:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public M:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public O:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public Q:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public T:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public X:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public Y:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public Z:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public a:Landroid/view/View;

.field public b:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public b1:Loa/c;

.field public c:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public d:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public e:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public f:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public g:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public g1:Z

.field public h:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public h1:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public i:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public j:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public k:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public k0:Lp9/b;

.field public k1:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public l:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public m:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public n:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public o:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public p:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public p1:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public q:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public q1:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public r:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public s:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public t:Lcom/auraudio/music/ui/fragment/H$x;

.field public u:LP6/A;

.field public v:LP6/A;

.field public w:LP6/A;

.field public x:LP6/A;

.field public x1:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public y:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public y1:Z

.field public z:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/L0;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/H;->z:Z

    .line 6
    .line 7
    new-instance v0, Landroid/os/Handler;

    .line 8
    .line 9
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->D:Landroid/os/Handler;

    .line 13
    .line 14
    return-void
.end method

.method public static synthetic A1(Lcom/auraudio/music/ui/fragment/H;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/H;->r3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic A2(Lcom/auraudio/music/ui/fragment/H;)Lcom/auraudio/music/ui/widgets/AdavabcedItem3;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/H;->Q:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic B1(Lcom/auraudio/music/ui/fragment/H;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/H;->C3(Landroid/view/View;)V

    return-void
.end method

.method private B2()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->b1:Loa/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->b1:Loa/c;

    .line 12
    .line 13
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public static synthetic B3(Landroid/app/Activity;Landroid/app/Dialog;)V
    .locals 1

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/app/Activity;->isDestroyed()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    :try_start_0
    invoke-virtual {p1}, Landroid/app/Dialog;->show()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception p0

    .line 21
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    :goto_0
    return-void
.end method

.method public static synthetic C1(Lcom/auraudio/music/ui/fragment/H;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/H;->q3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic D3(Landroid/app/Activity;)V
    .locals 2

    .line 1
    instance-of v0, p0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 6
    .line 7
    const-string v0, ""

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->showLoaddingDialog(Ljava/lang/String;Z)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public static synthetic E1(Lcom/auraudio/music/ui/fragment/H;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/H;->m3(Landroid/view/View;)V

    return-void
.end method

.method public static E2(I)Ljava/lang/String;
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    const-string v1, "PCM"

    .line 3
    .line 4
    if-eq p0, v0, :cond_2

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p0, v0, :cond_1

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    if-eq p0, v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-string v1, "Native"

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    const-string v1, "DoP"

    .line 18
    .line 19
    :cond_2
    :goto_0
    return-object v1
.end method

.method public static synthetic E3(Landroid/app/Activity;Ljava/io/File;)V
    .locals 1

    .line 1
    instance-of v0, p0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {p0, p1}, Lcom/auraudio/music/ui/fragment/H;->J3(Landroid/app/Activity;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public static synthetic F1(Lcom/auraudio/music/ui/fragment/H;Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/fragment/H;->h3(Landroid/widget/CompoundButton;Z)V

    return-void
.end method

.method public static synthetic F3(Landroid/app/Activity;Ljava/io/File;)V
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getInstance()Lcom/auraudio/music/dingfang/libdownload/core/Core;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getExecutorSupplier()Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;->forMainThreadTasks()Ljava/util/concurrent/Executor;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Lcom/auraudio/music/ui/fragment/r;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/r;-><init>(Landroid/app/Activity;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Ljava/io/File;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {}, Lcom/auraudio/music/tools/FileTools;->getInstance()Lcom/auraudio/music/tools/FileTools;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    new-instance v3, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v0, "/hibysdk.log"

    .line 46
    .line 47
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-virtual {v1, v2, v3}, Lcom/auraudio/music/tools/FileTools;->copyFile(Ljava/lang/String;Ljava/lang/String;)Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-nez v1, :cond_0

    .line 59
    .line 60
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    const-string v2, ""

    .line 65
    .line 66
    invoke-virtual {v1, v2}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-static {}, Lcom/auraudio/music/tools/FileTools;->getInstance()Lcom/auraudio/music/tools/FileTools;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    new-instance v4, Ljava/lang/StringBuilder;

    .line 83
    .line 84
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-virtual {v2, v3, v0}, Lcom/auraudio/music/tools/FileTools;->copyFile(Ljava/lang/String;Ljava/lang/String;)Z

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    :cond_0
    if-eqz v1, :cond_1

    .line 102
    .line 103
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getInstance()Lcom/auraudio/music/dingfang/libdownload/core/Core;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getExecutorSupplier()Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-interface {v0}, Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;->forMainThreadTasks()Ljava/util/concurrent/Executor;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    new-instance v1, Lcom/auraudio/music/ui/fragment/s;

    .line 116
    .line 117
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/ui/fragment/s;-><init>(Landroid/app/Activity;Ljava/io/File;)V

    .line 118
    .line 119
    .line 120
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 121
    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    const v0, 0x7f1304c5

    .line 133
    .line 134
    .line 135
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    invoke-static {p1, p0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    :goto_0
    return-void
.end method

.method public static synthetic G1(Lcom/auraudio/music/ui/fragment/H;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/H;->t3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic H1(Lcom/auraudio/music/ui/fragment/H;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/H;->x3(Landroid/view/View;)V

    return-void
.end method

.method public static J3(Landroid/app/Activity;Ljava/lang/String;)V
    .locals 8

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/app/Activity;->isDestroyed()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto/16 :goto_0

    .line 16
    .line 17
    :cond_0
    new-instance v0, Landroid/app/Dialog;

    .line 18
    .line 19
    const v1, 0x7f14013e

    .line 20
    .line 21
    .line 22
    invoke-direct {v0, p0, v1}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    .line 23
    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 27
    .line 28
    .line 29
    const v1, 0x7f0d012c

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setContentView(I)V

    .line 33
    .line 34
    .line 35
    const v1, 0x7f0a0303

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Landroid/widget/EditText;

    .line 43
    .line 44
    const v2, 0x7f0a02d2

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v2}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    check-cast v2, Landroid/widget/EditText;

    .line 52
    .line 53
    const v3, 0x7f0a0118

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, v3}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    check-cast v3, Landroid/widget/Button;

    .line 61
    .line 62
    const v4, 0x7f0a0128

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, v4}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    check-cast v4, Landroid/widget/Button;

    .line 70
    .line 71
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    const/16 v6, 0x20

    .line 76
    .line 77
    invoke-virtual {v5, v6}, Landroid/view/Window;->setSoftInputMode(I)V

    .line 78
    .line 79
    .line 80
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    const/4 v6, 0x1

    .line 85
    invoke-virtual {v5, v3, v6}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 86
    .line 87
    .line 88
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 89
    .line 90
    .line 91
    move-result-object v5

    .line 92
    invoke-virtual {v5, v4, v6}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 93
    .line 94
    .line 95
    const v5, 0x7f0a06b7

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0, v5}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    check-cast v5, Landroid/widget/LinearLayout;

    .line 103
    .line 104
    const v6, 0x7f0a06b6

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0, v6}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 108
    .line 109
    .line 110
    move-result-object v6

    .line 111
    check-cast v6, Landroid/widget/ProgressBar;

    .line 112
    .line 113
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 114
    .line 115
    .line 116
    move-result-object v7

    .line 117
    invoke-virtual {v7, v6}, Lcom/auraudio/music/skinloader/a;->j0(Landroid/widget/ProgressBar;)V

    .line 118
    .line 119
    .line 120
    invoke-static {}, LF4/b;->f()LF4/b;

    .line 121
    .line 122
    .line 123
    move-result-object v6

    .line 124
    new-instance v7, Lcom/auraudio/music/ui/fragment/H$e;

    .line 125
    .line 126
    invoke-direct {v7, v2, v5, p0, v0}, Lcom/auraudio/music/ui/fragment/H$e;-><init>(Landroid/widget/EditText;Landroid/widget/LinearLayout;Landroid/app/Activity;Landroid/app/Dialog;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v6, v7}, LF4/b;->h(LF4/e;)V

    .line 130
    .line 131
    .line 132
    new-instance v5, Lcom/auraudio/music/ui/fragment/H$f;

    .line 133
    .line 134
    invoke-direct {v5, v1, v2, p0, p1}, Lcom/auraudio/music/ui/fragment/H$f;-><init>(Landroid/widget/EditText;Landroid/widget/EditText;Landroid/app/Activity;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v4, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 138
    .line 139
    .line 140
    new-instance p1, Lcom/auraudio/music/ui/fragment/H$g;

    .line 141
    .line 142
    invoke-direct {p1, v0}, Lcom/auraudio/music/ui/fragment/H$g;-><init>(Landroid/app/Dialog;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v3, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 146
    .line 147
    .line 148
    new-instance p1, Lcom/auraudio/music/ui/fragment/z;

    .line 149
    .line 150
    invoke-direct {p1, p0, v0}, Lcom/auraudio/music/ui/fragment/z;-><init>(Landroid/app/Activity;Landroid/app/Dialog;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {p0, p1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 154
    .line 155
    .line 156
    :cond_1
    :goto_0
    return-void
.end method

.method public static synthetic M1(Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/ui/fragment/H;->j3(Landroid/widget/CompoundButton;Z)V

    return-void
.end method

.method public static M3(Landroid/app/Activity;)V
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "hibysdk"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getDir(Ljava/lang/String;I)Ljava/io/File;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const v3, 0x7f1302bd

    .line 13
    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    new-instance v0, Ljava/io/File;

    .line 18
    .line 19
    new-instance v4, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    invoke-virtual {v5, v1, v2}, Landroid/content/Context;->getDir(Ljava/lang/String;I)Ljava/io/File;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v1, "/hibysdk.log"

    .line 36
    .line 37
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_0

    .line 52
    .line 53
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getInstance()Lcom/auraudio/music/dingfang/libdownload/core/Core;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getExecutorSupplier()Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-interface {v1}, Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;->forBackgroundTasks()Ljava/util/concurrent/Executor;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    new-instance v2, Lcom/auraudio/music/ui/fragment/n;

    .line 66
    .line 67
    invoke-direct {v2, p0, v0}, Lcom/auraudio/music/ui/fragment/n;-><init>(Landroid/app/Activity;Ljava/io/File;)V

    .line 68
    .line 69
    .line 70
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    invoke-static {v0, p0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    invoke-static {v0, p0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    :goto_0
    return-void
.end method

.method public static synthetic N1(Landroid/app/Activity;Ljava/io/File;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/ui/fragment/H;->F3(Landroid/app/Activity;Ljava/io/File;)V

    return-void
.end method

.method public static synthetic O1(Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/ui/fragment/H;->i3(Landroid/widget/CompoundButton;Z)V

    return-void
.end method

.method public static synthetic P1(Landroid/app/Activity;Ljava/io/File;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/ui/fragment/H;->E3(Landroid/app/Activity;Ljava/io/File;)V

    return-void
.end method

.method public static synthetic Q1(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/ui/fragment/H;->D3(Landroid/app/Activity;)V

    return-void
.end method

.method private Q2()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->Z:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->I:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->f:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 15
    .line 16
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->H:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 20
    .line 21
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->d:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 25
    .line 26
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->g:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 30
    .line 31
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->h:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 35
    .line 36
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->e:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 40
    .line 41
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->o:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 45
    .line 46
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->s:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 50
    .line 51
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->r:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 55
    .line 56
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->K:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 60
    .line 61
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->p:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 65
    .line 66
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->q:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 70
    .line 71
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 72
    .line 73
    .line 74
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->C:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 75
    .line 76
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 77
    .line 78
    .line 79
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->O:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 80
    .line 81
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 82
    .line 83
    .line 84
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->m:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 85
    .line 86
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 87
    .line 88
    .line 89
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->y:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 90
    .line 91
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 92
    .line 93
    .line 94
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->k:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 95
    .line 96
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 97
    .line 98
    .line 99
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->Q:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 100
    .line 101
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 102
    .line 103
    .line 104
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->T:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 105
    .line 106
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 107
    .line 108
    .line 109
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->m:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 110
    .line 111
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/H;->o2(Lcom/auraudio/music/ui/widgets/AdavabcedItem3;)V

    .line 112
    .line 113
    .line 114
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->O:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 115
    .line 116
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/H;->o2(Lcom/auraudio/music/ui/widgets/AdavabcedItem3;)V

    .line 117
    .line 118
    .line 119
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->d:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 120
    .line 121
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/H;->o2(Lcom/auraudio/music/ui/widgets/AdavabcedItem3;)V

    .line 122
    .line 123
    .line 124
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->y:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 125
    .line 126
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/H;->o2(Lcom/auraudio/music/ui/widgets/AdavabcedItem3;)V

    .line 127
    .line 128
    .line 129
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->k:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 130
    .line 131
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/H;->o2(Lcom/auraudio/music/ui/widgets/AdavabcedItem3;)V

    .line 132
    .line 133
    .line 134
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->Q:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 135
    .line 136
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/H;->o2(Lcom/auraudio/music/ui/widgets/AdavabcedItem3;)V

    .line 137
    .line 138
    .line 139
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->T:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 140
    .line 141
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/H;->o2(Lcom/auraudio/music/ui/widgets/AdavabcedItem3;)V

    .line 142
    .line 143
    .line 144
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->p1:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 145
    .line 146
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 147
    .line 148
    .line 149
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->q1:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 150
    .line 151
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 152
    .line 153
    .line 154
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->p1:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 155
    .line 156
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/H;->o2(Lcom/auraudio/music/ui/widgets/AdavabcedItem3;)V

    .line 157
    .line 158
    .line 159
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->q1:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 160
    .line 161
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/H;->o2(Lcom/auraudio/music/ui/widgets/AdavabcedItem3;)V

    .line 162
    .line 163
    .line 164
    return-void
.end method

.method public static synthetic S1(Lcom/auraudio/music/ui/fragment/H;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/H;->n3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic T1(Lcom/auraudio/music/ui/fragment/H;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/H;->v3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic U1(Lcom/auraudio/music/ui/fragment/H;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/H;->A3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic V1(Landroid/app/Activity;Landroid/app/Dialog;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/ui/fragment/H;->B3(Landroid/app/Activity;Landroid/app/Dialog;)V

    return-void
.end method

.method public static synthetic W1(Lcom/auraudio/music/ui/fragment/H;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/H;->p3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic X1(Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/ui/fragment/H;->e3(Landroid/widget/CompoundButton;Z)V

    return-void
.end method

.method public static synthetic Z1(Lcom/auraudio/music/ui/fragment/H;Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/fragment/H;->z3(Landroid/widget/CompoundButton;Z)V

    return-void
.end method

.method public static synthetic a2(Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/ui/fragment/H;->d3(Landroid/widget/CompoundButton;Z)V

    return-void
.end method

.method public static synthetic b2(Lcom/auraudio/music/ui/fragment/H;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/fragment/H;->o3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic c2(Lcom/auraudio/music/ui/fragment/H;Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/fragment/H;->s3(Landroid/widget/CompoundButton;Z)V

    return-void
.end method

.method public static synthetic c3(Landroid/widget/CompoundButton;Z)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "bottomPlayBarNewUI"

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0, v0, p1, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    new-instance p1, LH4/C;

    .line 19
    .line 20
    invoke-direct {p1}, LH4/C;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public static synthetic d3(Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-static {}, LN6/K;->m()LN6/K;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, LN6/K;->u(Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic e2(Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/ui/fragment/H;->c3(Landroid/widget/CompoundButton;Z)V

    return-void
.end method

.method public static synthetic e3(Landroid/widget/CompoundButton;Z)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "clickToPlayer"

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0, v0, p1, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static synthetic f2(Lcom/auraudio/music/ui/fragment/H;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H;->g3()V

    return-void
.end method

.method public static synthetic g2(Lcom/auraudio/music/ui/fragment/H;Landroid/view/View$OnClickListener;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/fragment/H;->Y2(Landroid/view/View$OnClickListener;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic h2(Lcom/auraudio/music/ui/fragment/H;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/H;->b3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic i2(Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/ui/fragment/H;->l3(Landroid/widget/CompoundButton;Z)V

    return-void
.end method

.method public static synthetic i3(Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-static {}, LN6/I;->F()LN6/I;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, LN6/I;->e0(Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic j2()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/ui/fragment/H;->k3()V

    return-void
.end method

.method public static synthetic j3(Landroid/widget/CompoundButton;Z)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "sp_external_lyric"

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0, v0, p1, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-static {p0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    new-instance p1, Landroid/content/Intent;

    .line 23
    .line 24
    const-string v0, "action_external_lyric"

    .line 25
    .line 26
    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, p1}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public static synthetic k2(Lcom/auraudio/music/ui/fragment/H;Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/fragment/H;->y3(Landroid/widget/CompoundButton;Z)V

    return-void
.end method

.method public static synthetic k3()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/MediaServer;->getInstance()Lcom/auraudio/music/media/api/MediaServer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "."

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/media/api/MediaServer;->start(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic l2(Lcom/auraudio/music/ui/fragment/H;Landroid/view/View$OnClickListener;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/fragment/H;->Z2(Landroid/view/View$OnClickListener;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic l3(Landroid/widget/CompoundButton;Z)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance p0, Ljava/lang/Thread;

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/ui/fragment/v;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/ui/fragment/v;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Thread;->start()V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-static {}, Lcom/auraudio/music/media/api/MediaServer;->getInstance()Lcom/auraudio/music/media/api/MediaServer;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p0}, Lcom/auraudio/music/media/api/MediaServer;->stop()V

    .line 22
    .line 23
    .line 24
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    const-string v0, "dmcEnable"

    .line 29
    .line 30
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {p0, v0, p1, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public static synthetic m2(Lcom/auraudio/music/ui/fragment/H;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H;->f3()V

    return-void
.end method

.method private synthetic o3(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-class v1, Lcom/auraudio/music/Activity/Activity3/MusicChannelSettingActivity;

    .line 10
    .line 11
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/tools/SettingItemTool;->lunchIntentActivity(Landroid/content/Context;Ljava/lang/Class;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static synthetic p2(Lcom/auraudio/music/ui/fragment/H;)Lcom/auraudio/music/ui/widgets/AdavabcedItem3;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/H;->m:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic q2(Lcom/auraudio/music/ui/fragment/H;)LP6/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/H;->u:LP6/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic r2(Lcom/auraudio/music/ui/fragment/H;)Lcom/auraudio/music/ui/widgets/AdavabcedItem3;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/H;->T:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic s2(Lcom/auraudio/music/ui/fragment/H;)LP6/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/H;->v:LP6/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic t2(Lcom/auraudio/music/ui/fragment/H;Landroid/content/Context;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/H;->X2(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic u2(Lcom/auraudio/music/ui/fragment/H;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/H;->G3(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic v2(Lcom/auraudio/music/ui/fragment/H;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H;->K3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w2(Lcom/auraudio/music/ui/fragment/H;)Lcom/auraudio/music/ui/widgets/UserInfoItem3;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/H;->r:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic x2(Lcom/auraudio/music/ui/fragment/H;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/H;->D:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic y1(Lcom/auraudio/music/ui/fragment/H;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/H;->w3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic y2(Lcom/auraudio/music/ui/fragment/H;)Lcom/auraudio/music/ui/widgets/AdavabcedItem3;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/H;->d:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic z1(Lcom/auraudio/music/ui/fragment/H;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/H;->u3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic z2(Lcom/auraudio/music/ui/fragment/H;Ljava/lang/String;Landroid/widget/CompoundButton;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/fragment/H;->C2(Ljava/lang/String;Landroid/widget/CompoundButton;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final synthetic A3(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/SettingItemTool;->startLanguageSettings(Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final C2(Ljava/lang/String;Landroid/widget/CompoundButton;)V
    .locals 3

    .line 1
    const-string v0, "isUsbConnected"

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-virtual {p1, v0, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 26
    .line 27
    const/16 v0, 0x22

    .line 28
    .line 29
    if-lt p1, v0, :cond_1

    .line 30
    .line 31
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-static {p1}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->isHasBlueToothPermission(Landroid/content/Context;)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->initHeadsetReceiver()V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    const v0, 0x7f1304fe

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    const v1, 0x7f130507

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    new-instance v2, Lcom/auraudio/music/ui/fragment/H$h;

    .line 64
    .line 65
    invoke-direct {v2, p0, p2}, Lcom/auraudio/music/ui/fragment/H$h;-><init>(Lcom/auraudio/music/ui/fragment/H;Landroid/widget/CompoundButton;)V

    .line 66
    .line 67
    .line 68
    invoke-static {p1, v0, v1, v2}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->acquireAndroidSBlueToothPermissions(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public final synthetic C3(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->m:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p1, v0}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->u:LP6/A;

    .line 12
    .line 13
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final D2(ILandroid/view/View$OnClickListener;Landroid/view/View$OnClickListener;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, LP6/A;

    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const v2, 0x7f140154

    .line 15
    .line 16
    .line 17
    const/16 v3, 0x60

    .line 18
    .line 19
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->v:LP6/A;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->v:LP6/A;

    .line 29
    .line 30
    iget-object v0, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 31
    .line 32
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    const v3, 0x7f1306da

    .line 37
    .line 38
    .line 39
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 44
    .line 45
    .line 46
    new-instance v0, Landroid/widget/TextView;

    .line 47
    .line 48
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-direct {v0, v2}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    const/high16 v2, 0x41200000    # 10.0f

    .line 63
    .line 64
    invoke-static {p1, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    invoke-virtual {v0, p1, p1, p1, p1}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 72
    .line 73
    .line 74
    const/high16 p1, 0x41700000    # 15.0f

    .line 75
    .line 76
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 77
    .line 78
    .line 79
    const p1, -0x777778

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 83
    .line 84
    .line 85
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->v:LP6/A;

    .line 86
    .line 87
    invoke-virtual {p1, v0}, LP6/A;->p(Landroid/view/View;)V

    .line 88
    .line 89
    .line 90
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->v:LP6/A;

    .line 91
    .line 92
    iget-object p1, p1, LP6/A;->c:Landroid/widget/TextView;

    .line 93
    .line 94
    new-instance v0, Lcom/auraudio/music/ui/fragment/g;

    .line 95
    .line 96
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/ui/fragment/g;-><init>(Lcom/auraudio/music/ui/fragment/H;Landroid/view/View$OnClickListener;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 100
    .line 101
    .line 102
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->v:LP6/A;

    .line 103
    .line 104
    iget-object p1, p1, LP6/A;->d:Landroid/widget/TextView;

    .line 105
    .line 106
    new-instance p2, Lcom/auraudio/music/ui/fragment/h;

    .line 107
    .line 108
    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/ui/fragment/h;-><init>(Lcom/auraudio/music/ui/fragment/H;Landroid/view/View$OnClickListener;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 112
    .line 113
    .line 114
    :try_start_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->v:LP6/A;

    .line 115
    .line 116
    invoke-virtual {p1}, LP6/A;->show()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 117
    .line 118
    .line 119
    goto :goto_0

    .line 120
    :catchall_0
    move-exception p1

    .line 121
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 122
    .line 123
    .line 124
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->v:LP6/A;

    .line 125
    .line 126
    new-instance p2, Lcom/auraudio/music/ui/fragment/H$m;

    .line 127
    .line 128
    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/ui/fragment/H$m;-><init>(Lcom/auraudio/music/ui/fragment/H;Landroid/view/View$OnClickListener;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p1, p2}, Landroid/app/Dialog;->setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)V

    .line 132
    .line 133
    .line 134
    return-void
.end method

.method public final F2()Ljava/lang/String;
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getOnlineMusicSource(Landroid/content/Context;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const v2, 0x7f1306ce

    .line 14
    .line 15
    .line 16
    const v3, 0x7f130559

    .line 17
    .line 18
    .line 19
    const v4, 0x7f130315

    .line 20
    .line 21
    .line 22
    if-eqz v1, :cond_2

    .line 23
    .line 24
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/Util;->HIFI_SOURCE:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    invoke-virtual {p0, v4}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    return-object v0

    .line 37
    :cond_0
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/Util;->QOBUZ_SOURCE:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    invoke-virtual {p0, v3}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    return-object v0

    .line 50
    :cond_1
    invoke-virtual {p0, v2}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    return-object v0

    .line 55
    :cond_2
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/Util;->SONY_SOURCE:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_3

    .line 62
    .line 63
    const v0, 0x7f130637

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    return-object v0

    .line 71
    :cond_3
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/Util;->TIDAL_SOURCE:Ljava/lang/String;

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-eqz v1, :cond_4

    .line 78
    .line 79
    invoke-virtual {p0, v2}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    return-object v0

    .line 84
    :cond_4
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/Util;->QOBUZ_SOURCE:Ljava/lang/String;

    .line 85
    .line 86
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-eqz v0, :cond_5

    .line 91
    .line 92
    invoke-virtual {p0, v3}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    return-object v0

    .line 97
    :cond_5
    invoke-virtual {p0, v4}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    return-object v0
.end method

.method public final G2()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/hiby/music/sdk/uat/SmartUAT;->getUatQualityValue(Landroid/content/Context;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const v0, 0x7f13071a

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const v0, 0x7f130719

    .line 16
    .line 17
    .line 18
    :goto_0
    return v0
.end method

.method public final G3(Landroid/content/Context;)V
    .locals 3

    .line 1
    :try_start_0
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 9
    .line 10
    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v2, "package:"

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {v0, p1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 37
    .line 38
    .line 39
    const/4 p1, 0x3

    .line 40
    invoke-virtual {p0, v0, p1}, Landroidx/fragment/app/Fragment;->startActivityForResult(Landroid/content/Intent;I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catch_0
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H;->K3()V

    .line 45
    .line 46
    .line 47
    :goto_0
    return-void
.end method

.method public H2(I)Ljava/lang/String;
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :cond_0
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const v2, 0x7f130791

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const v3, 0x7f130792

    .line 23
    .line 24
    .line 25
    const v4, 0x7f130794

    .line 26
    .line 27
    .line 28
    if-eqz p1, :cond_3

    .line 29
    .line 30
    const/4 v2, 0x1

    .line 31
    if-eq p1, v2, :cond_2

    .line 32
    .line 33
    const/4 v2, 0x2

    .line 34
    if-eq p1, v2, :cond_1

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    goto :goto_1

    .line 46
    :cond_2
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    goto :goto_1

    .line 55
    :cond_3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-virtual {v1}, Lcom/hiby/music/sdk/MediaPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {v1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->hasHwVolCtrl()Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-eqz v1, :cond_4

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_4
    const v3, 0x7f130794

    .line 87
    .line 88
    .line 89
    :goto_0
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    new-instance v1, Ljava/lang/StringBuilder;

    .line 94
    .line 95
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    const-string p1, "("

    .line 102
    .line 103
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    const-string p1, ")"

    .line 110
    .line 111
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    :goto_1
    return-object v1
.end method

.method public H3(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->O:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->setEnabled(Z)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->p1:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->setEnabled(Z)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->q1:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->setEnabled(Z)V

    .line 18
    .line 19
    .line 20
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->c:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->setEnabled(Z)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->f:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 26
    .line 27
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setEnabled(Z)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->g:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 31
    .line 32
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setEnabled(Z)V

    .line 33
    .line 34
    .line 35
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const-string v1, "DRIVE_MODE"

    .line 40
    .line 41
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    const/4 v3, 0x0

    .line 46
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->d:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 51
    .line 52
    if-eqz p1, :cond_2

    .line 53
    .line 54
    if-nez v0, :cond_2

    .line 55
    .line 56
    const/4 v3, 0x1

    .line 57
    :cond_2
    invoke-virtual {v1, v3}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->setEnabled(Z)V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->y:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 61
    .line 62
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->setEnabled(Z)V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->k:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 66
    .line 67
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->setEnabled(Z)V

    .line 68
    .line 69
    .line 70
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->l:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 71
    .line 72
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->setEnabled(Z)V

    .line 73
    .line 74
    .line 75
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->m:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 76
    .line 77
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->setEnabled(Z)V

    .line 78
    .line 79
    .line 80
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->n:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 81
    .line 82
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->setEnabled(Z)V

    .line 83
    .line 84
    .line 85
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->Q:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 86
    .line 87
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->setEnabled(Z)V

    .line 88
    .line 89
    .line 90
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->T:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 91
    .line 92
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->setEnabled(Z)V

    .line 93
    .line 94
    .line 95
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->e:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 96
    .line 97
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setEnabled(Z)V

    .line 98
    .line 99
    .line 100
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->h:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 101
    .line 102
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setEnabled(Z)V

    .line 103
    .line 104
    .line 105
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->r:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 106
    .line 107
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setEnabled(Z)V

    .line 108
    .line 109
    .line 110
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->K:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 111
    .line 112
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setEnabled(Z)V

    .line 113
    .line 114
    .line 115
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->p:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 116
    .line 117
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setEnabled(Z)V

    .line 118
    .line 119
    .line 120
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->Z:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 121
    .line 122
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setEnabled(Z)V

    .line 123
    .line 124
    .line 125
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->M:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 126
    .line 127
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setEnabled(Z)V

    .line 128
    .line 129
    .line 130
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->h1:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 131
    .line 132
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setEnabled(Z)V

    .line 133
    .line 134
    .line 135
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->q:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 136
    .line 137
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setEnabled(Z)V

    .line 138
    .line 139
    .line 140
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->o:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 141
    .line 142
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setEnabled(Z)V

    .line 143
    .line 144
    .line 145
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->C:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 146
    .line 147
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setEnabled(Z)V

    .line 148
    .line 149
    .line 150
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->i:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 151
    .line 152
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setEnabled(Z)V

    .line 153
    .line 154
    .line 155
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->X:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 156
    .line 157
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setEnabled(Z)V

    .line 158
    .line 159
    .line 160
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->L:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 161
    .line 162
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setEnabled(Z)V

    .line 163
    .line 164
    .line 165
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->s:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 166
    .line 167
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setEnabled(Z)V

    .line 168
    .line 169
    .line 170
    return-void
.end method

.method public final I2()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    .line 2
    .line 3
    const v1, 0x7f0a020d

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/16 v1, 0x8

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final I3()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    const-string v3, "ALBUM_COVER_SET"

    .line 14
    .line 15
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_3

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    if-eq v0, v1, :cond_2

    .line 23
    .line 24
    const/4 v1, 0x2

    .line 25
    if-eq v0, v1, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->Z:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 29
    .line 30
    const v1, 0x7f1302db

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->Z:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 42
    .line 43
    const v1, 0x7f1302c6

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->Z:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 55
    .line 56
    const v1, 0x7f1307cd

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    :goto_0
    return-void
.end method

.method public final J2()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    .line 2
    .line 3
    const v1, 0x7f0a00dc

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/16 v2, 0x8

    .line 20
    .line 21
    if-nez v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 28
    .line 29
    const/16 v3, 0x17

    .line 30
    .line 31
    if-lt v1, v3, :cond_2

    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    :cond_2
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 35
    .line 36
    .line 37
    new-instance v1, Lcom/auraudio/music/ui/fragment/j;

    .line 38
    .line 39
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/j;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final K2()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    .line 2
    .line 3
    const v1, 0x7f0a00f0

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    const/4 v2, 0x0

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/16 v1, 0x8

    .line 24
    .line 25
    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 26
    .line 27
    .line 28
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    const-string v3, "bottomPlayBarNewUI"

    .line 33
    .line 34
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-virtual {v1, v3, v4, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {v2, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    new-instance v2, Lcom/auraudio/music/ui/fragment/x;

    .line 54
    .line 55
    invoke-direct {v2}, Lcom/auraudio/music/ui/fragment/x;-><init>()V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, v2}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    const v2, 0x7f080546

    .line 66
    .line 67
    .line 68
    const v3, 0x7f1300d7

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->e(Landroid/content/Context;II)V

    .line 72
    .line 73
    .line 74
    :cond_1
    return-void
.end method

.method public final K3()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/usb/SmartUsb;->get()Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/usb/SmartUsb;->screenOn()V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->enableUACRender(Z)Z

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->checkIsSmartLinking()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->disconnect()Z

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public final L2()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    .line 2
    .line 3
    const v1, 0x7f0a013c

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->k1:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    const/4 v1, 0x0

    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 19
    .line 20
    .line 21
    invoke-static {}, LN6/K;->m()LN6/K;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, LN6/K;->q()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->k1:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 30
    .line 31
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1, v0}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->k1:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    new-instance v1, Lcom/auraudio/music/ui/fragment/l;

    .line 45
    .line 46
    invoke-direct {v1}, Lcom/auraudio/music/ui/fragment/l;-><init>()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public L3()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, LP6/A;

    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const v2, 0x7f140154

    .line 15
    .line 16
    .line 17
    const/16 v3, 0x60

    .line 18
    .line 19
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->u:LP6/A;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->u:LP6/A;

    .line 29
    .line 30
    iget-object v0, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 31
    .line 32
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    const v3, 0x7f1306da

    .line 37
    .line 38
    .line 39
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 44
    .line 45
    .line 46
    new-instance v0, Landroid/widget/TextView;

    .line 47
    .line 48
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-direct {v0, v2}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 53
    .line 54
    .line 55
    const v2, 0x7f1306b8

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(I)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    const/high16 v3, 0x41200000    # 10.0f

    .line 66
    .line 67
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    invoke-virtual {v0, v2, v2, v2, v2}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 75
    .line 76
    .line 77
    const/high16 v1, 0x41700000    # 15.0f

    .line 78
    .line 79
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 80
    .line 81
    .line 82
    const v1, -0x777778

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 86
    .line 87
    .line 88
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 89
    .line 90
    new-instance v2, Ljava/lang/StringBuilder;

    .line 91
    .line 92
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 93
    .line 94
    .line 95
    const-string v3, "tag -n 12-27 isReplaceView ---> "

    .line 96
    .line 97
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    iget-boolean v3, p0, Lcom/auraudio/music/ui/fragment/H;->z:Z

    .line 101
    .line 102
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    const-string v2, "window"

    .line 117
    .line 118
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    check-cast v1, Landroid/view/WindowManager;

    .line 123
    .line 124
    invoke-interface {v1}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    invoke-virtual {v2}, Landroid/view/Display;->getWidth()I

    .line 129
    .line 130
    .line 131
    invoke-interface {v1}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    invoke-virtual {v1}, Landroid/view/Display;->getHeight()I

    .line 136
    .line 137
    .line 138
    move-result v1

    .line 139
    new-instance v2, Landroid/widget/ScrollView;

    .line 140
    .line 141
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    invoke-direct {v2, v3}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 146
    .line 147
    .line 148
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    .line 149
    .line 150
    div-int/lit8 v1, v1, 0x2

    .line 151
    .line 152
    const/4 v4, -0x1

    .line 153
    invoke-direct {v3, v4, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v2, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v2, v0}, Landroid/widget/ScrollView;->addView(Landroid/view/View;)V

    .line 160
    .line 161
    .line 162
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->u:LP6/A;

    .line 163
    .line 164
    invoke-virtual {v0, v2}, LP6/A;->p(Landroid/view/View;)V

    .line 165
    .line 166
    .line 167
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->u:LP6/A;

    .line 168
    .line 169
    invoke-virtual {v0}, LP6/A;->show()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 170
    .line 171
    .line 172
    goto :goto_0

    .line 173
    :catchall_0
    move-exception v0

    .line 174
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 175
    .line 176
    .line 177
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->u:LP6/A;

    .line 178
    .line 179
    iget-object v0, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 180
    .line 181
    new-instance v1, Lcom/auraudio/music/ui/fragment/H$b;

    .line 182
    .line 183
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/H$b;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 187
    .line 188
    .line 189
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->u:LP6/A;

    .line 190
    .line 191
    iget-object v0, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 192
    .line 193
    new-instance v1, Lcom/auraudio/music/ui/fragment/u;

    .line 194
    .line 195
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/u;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 199
    .line 200
    .line 201
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->u:LP6/A;

    .line 202
    .line 203
    new-instance v1, Lcom/auraudio/music/ui/fragment/H$c;

    .line 204
    .line 205
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/H$c;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)V

    .line 209
    .line 210
    .line 211
    return-void
.end method

.method public final M2()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    .line 2
    .line 3
    const v1, 0x7f0a018f

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const/4 v3, 0x0

    .line 23
    const-string v4, "clickToPlayer"

    .line 24
    .line 25
    invoke-virtual {v1, v4, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v2, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    new-instance v1, Lcom/auraudio/music/ui/fragment/i;

    .line 41
    .line 42
    invoke-direct {v1}, Lcom/auraudio/music/ui/fragment/i;-><init>()V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 46
    .line 47
    .line 48
    :cond_0
    return-void
.end method

.method public final N2()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    .line 2
    .line 3
    const v1, 0x7f0a0196

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->Y:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->Y:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->Y:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    const-string v3, "close_recommend"

    .line 37
    .line 38
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 39
    .line 40
    invoke-virtual {v2, v3, v4, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    invoke-virtual {v0, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->Y:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    new-instance v1, Lcom/auraudio/music/ui/fragment/H$v;

    .line 54
    .line 55
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/H$v;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 59
    .line 60
    .line 61
    :cond_0
    return-void
.end method

.method public final N3()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->H:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v1, v2}, Lcom/auraudio/music/tools/SettingItemTool;->getAutoMatchString(Landroid/content/Context;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final O2()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    .line 2
    .line 3
    const v1, 0x7f0a0247

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->p1:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    .line 15
    .line 16
    const v1, 0x7f0a0248

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 24
    .line 25
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->q1:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 26
    .line 27
    invoke-static {}, LN6/I;->F()LN6/I;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, LN6/I;->M()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->p1:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 36
    .line 37
    const/16 v2, 0x8

    .line 38
    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_0

    .line 46
    .line 47
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->p1:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 48
    .line 49
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 50
    .line 51
    .line 52
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->p1:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 53
    .line 54
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v1, v0}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 59
    .line 60
    .line 61
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->p1:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 62
    .line 63
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    new-instance v3, Lcom/auraudio/music/ui/fragment/k;

    .line 68
    .line 69
    invoke-direct {v3, p0}, Lcom/auraudio/music/ui/fragment/k;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v1, v3}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 73
    .line 74
    .line 75
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->q1:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 76
    .line 77
    if-eqz v1, :cond_3

    .line 78
    .line 79
    if-eqz v0, :cond_2

    .line 80
    .line 81
    const/4 v2, 0x0

    .line 82
    :cond_2
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 83
    .line 84
    .line 85
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->q1:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 86
    .line 87
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-static {}, LN6/I;->F()LN6/I;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {v1}, LN6/I;->N()Z

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    invoke-virtual {v0, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 100
    .line 101
    .line 102
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->q1:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 103
    .line 104
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    new-instance v1, Lcom/auraudio/music/ui/fragment/m;

    .line 109
    .line 110
    invoke-direct {v1}, Lcom/auraudio/music/ui/fragment/m;-><init>()V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 114
    .line 115
    .line 116
    :cond_3
    return-void
.end method

.method public final O3()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->dsdMode()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/H;->E2(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->e:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final P2()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    .line 2
    .line 3
    const v1, 0x7f0a0323

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->x1:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    const/4 v1, 0x0

    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v2, "sp_external_lyric"

    .line 26
    .line 27
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {v0, v2, v3, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->x1:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 36
    .line 37
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v1, v0}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->x1:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 45
    .line 46
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    new-instance v1, Lcom/auraudio/music/ui/fragment/t;

    .line 51
    .line 52
    invoke-direct {v1}, Lcom/auraudio/music/ui/fragment/t;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public P3(Ljava/lang/String;Z)V
    .locals 3

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const v0, 0x7f1304fe

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const v1, 0x7f130508

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    new-instance v2, Lcom/auraudio/music/ui/fragment/H$i;

    .line 22
    .line 23
    invoke-direct {v2, p0, p1}, Lcom/auraudio/music/ui/fragment/H$i;-><init>(Lcom/auraudio/music/ui/fragment/H;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-static {p2, v0, v1, v2}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->acquireAndroidSBlueToothPermissions(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 p2, 0x0

    .line 31
    invoke-static {p2}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->setOpenLHDC(Z)V

    .line 32
    .line 33
    .line 34
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v0, p1, p2, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 43
    .line 44
    .line 45
    :goto_0
    return-void
.end method

.method public final Q3()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->L:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 8
    .line 9
    invoke-virtual {v1, v2}, Lcom/auraudio/music/tools/SettingItemTool;->getSonyPlayDataString(Landroid/content/Context;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final R2()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->t:Lcom/auraudio/music/ui/fragment/H$x;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/ui/fragment/H$x;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/H$x;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->t:Lcom/auraudio/music/ui/fragment/H$x;

    .line 11
    .line 12
    :cond_0
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->t:Lcom/auraudio/music/ui/fragment/H$x;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->addOnStateEventListener(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public R3(Z)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance p1, Lcom/auraudio/music/ui/fragment/H$j;

    .line 4
    .line 5
    invoke-direct {p1, p0}, Lcom/auraudio/music/ui/fragment/H$j;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lcom/auraudio/music/ui/fragment/H$l;

    .line 9
    .line 10
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/H$l;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    .line 11
    .line 12
    .line 13
    const v1, 0x7f13071d

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v1, p1, v0}, Lcom/auraudio/music/ui/fragment/H;->D2(ILandroid/view/View$OnClickListener;Landroid/view/View$OnClickListener;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 22
    .line 23
    invoke-static {p1, v0}, Lcom/hiby/music/sdk/uat/SmartUAT;->setUatSwitch(ZLandroid/content/Context;)V

    .line 24
    .line 25
    .line 26
    :goto_0
    return-void
.end method

.method public final S2()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    .line 2
    .line 3
    const v1, 0x7f0a0267

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 11
    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    const/4 v2, 0x0

    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductPRO()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v1, 0x0

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    :goto_0
    const/16 v1, 0x8

    .line 31
    .line 32
    :goto_1
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 33
    .line 34
    .line 35
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const-string v3, "dmcEnable"

    .line 40
    .line 41
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    invoke-virtual {v1, v3, v4, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {v2, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    new-instance v2, Lcom/auraudio/music/ui/fragment/q;

    .line 61
    .line 62
    invoke-direct {v2}, Lcom/auraudio/music/ui/fragment/q;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1, v2}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    const v2, 0x7f080546

    .line 73
    .line 74
    .line 75
    const v3, 0x7f1303bb

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->e(Landroid/content/Context;II)V

    .line 79
    .line 80
    .line 81
    :cond_2
    return-void
.end method

.method public final T2()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    .line 2
    .line 3
    const v1, 0x7f0a05b9

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/ui/fragment/H$u;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/H$u;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final U2()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    .line 2
    .line 3
    const v1, 0x7f0a06b0

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_2

    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 v1, 0x0

    .line 29
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 30
    .line 31
    .line 32
    new-instance v1, Lcom/auraudio/music/ui/fragment/y;

    .line 33
    .line 34
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/y;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_2
    :goto_0
    const/16 v1, 0x8

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final V2()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    .line 2
    .line 3
    const v1, 0x7f0a0863

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_3

    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    const/4 v1, 0x0

    .line 29
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 33
    .line 34
    invoke-static {}, Lcom/auraudio/music/tools/TeenModeManager;->getInstance()Lcom/auraudio/music/tools/TeenModeManager;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v2}, Lcom/auraudio/music/tools/TeenModeManager;->isTeenModeEnabled()Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_2

    .line 43
    .line 44
    const v2, 0x7f13011a

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    const v2, 0x7f130104

    .line 49
    .line 50
    .line 51
    :goto_0
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    new-instance v1, Lcom/auraudio/music/ui/fragment/a;

    .line 59
    .line 60
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/a;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_3
    :goto_1
    const/16 v1, 0x8

    .line 68
    .line 69
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public final W2()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->h1:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->h1:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 8
    .line 9
    new-instance v1, Lcom/auraudio/music/ui/fragment/H$a;

    .line 10
    .line 11
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/H$a;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final X2(Landroid/content/Context;)Z
    .locals 3

    .line 1
    const-string v0, "power"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/os/PowerManager;

    .line 8
    .line 9
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 10
    .line 11
    const/16 v2, 0x17

    .line 12
    .line 13
    if-lt v1, v2, :cond_0

    .line 14
    .line 15
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {v0, p1}, LR4/a;->a(Landroid/os/PowerManager;Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    return p1

    .line 24
    :catch_0
    move-exception p1

    .line 25
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    const/4 p1, 0x1

    .line 29
    return p1
.end method

.method public final synthetic Y2(Landroid/view/View$OnClickListener;Landroid/view/View;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1, p2}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->v:LP6/A;

    .line 7
    .line 8
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic Z2(Landroid/view/View$OnClickListener;Landroid/view/View;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1, p2}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->v:LP6/A;

    .line 7
    .line 8
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic a3(Lcom/auraudio/music/ui/widgets/AdavabcedItem3;Landroid/widget/CompoundButton;Z)V
    .locals 3

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const v0, 0x7f1304fe

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const v1, 0x7f130508

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    new-instance v2, Lcom/auraudio/music/ui/fragment/H$n;

    .line 22
    .line 23
    invoke-direct {v2, p0, p1}, Lcom/auraudio/music/ui/fragment/H$n;-><init>(Lcom/auraudio/music/ui/fragment/H;Lcom/auraudio/music/ui/widgets/AdavabcedItem3;)V

    .line 24
    .line 25
    .line 26
    invoke-static {p2, v0, v1, v2}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->acquireAndroidSBlueToothPermissions(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-static {}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager;->getInstance()Lcom/auraudio/music/media/api/protocol/core/BtServerManager;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager;->stop()V

    .line 35
    .line 36
    .line 37
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    const-string p2, "controllerBtEnable"

    .line 42
    .line 43
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {p1, p2, p3, v0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public final synthetic b3(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, LR4/d;->c(Landroid/content/Context;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 14
    .line 15
    invoke-static {p1}, LR4/d;->g(Landroid/app/Activity;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const v0, 0x7f13011a

    .line 24
    .line 25
    .line 26
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 27
    .line 28
    .line 29
    :goto_0
    return-void
.end method

.method public final synthetic f3()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/H;->y1:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 5
    .line 6
    const/16 v1, 0x14c

    .line 7
    .line 8
    invoke-static {v0, v1}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->requestSettingCanDrawOverlays(Landroid/app/Activity;I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic g3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->p1:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic h3(Landroid/widget/CompoundButton;Z)V
    .locals 6

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->hasFloatPermission(Landroid/content/Context;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 14
    .line 15
    const p1, 0x7f1301f8

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const p1, 0x7f1306e4

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, p1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 30
    .line 31
    const p2, 0x7f1300ec

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    new-instance v4, Lcom/auraudio/music/ui/fragment/o;

    .line 39
    .line 40
    invoke-direct {v4, p0}, Lcom/auraudio/music/ui/fragment/o;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    .line 41
    .line 42
    .line 43
    new-instance v5, Lcom/auraudio/music/ui/fragment/p;

    .line 44
    .line 45
    invoke-direct {v5, p0}, Lcom/auraudio/music/ui/fragment/p;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    .line 46
    .line 47
    .line 48
    invoke-static/range {v0 .. v5}, Lcom/auraudio/music/tools/OptionMenuUtils;->showConfirmDialog(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;Ljava/lang/Runnable;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_0
    invoke-static {}, LN6/I;->F()LN6/I;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p1, p2}, LN6/I;->h0(Z)V

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->q1:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 60
    .line 61
    if-eqz p1, :cond_2

    .line 62
    .line 63
    if-eqz p2, :cond_1

    .line 64
    .line 65
    const/4 p2, 0x0

    .line 66
    goto :goto_0

    .line 67
    :cond_1
    const/16 p2, 0x8

    .line 68
    .line 69
    :goto_0
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 70
    .line 71
    .line 72
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->q1:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 73
    .line 74
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-static {}, LN6/I;->F()LN6/I;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    invoke-virtual {p2}, LN6/I;->N()Z

    .line 83
    .line 84
    .line 85
    move-result p2

    .line 86
    invoke-virtual {p1, p2}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 87
    .line 88
    .line 89
    :cond_2
    return-void
.end method

.method public final synthetic m3(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    const v0, 0x7f130551

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-class v1, Lcom/auraudio/music/ui/fragment/d1;

    .line 11
    .line 12
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/Activity/Activity3/BaseFragmentActivity;->w3(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Class;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public n2(Z)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/Presenter/UsbHidHelper;->getInstance()Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->close()V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p1, v0}, Lcom/hiby/music/sdk/MediaPlayer;->enableUACRender(Z)Z

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H;->L3()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final synthetic n3(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;->F3(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final o2(Lcom/auraudio/music/ui/widgets/AdavabcedItem3;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/ui/fragment/H$d;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/ui/fragment/H$d;-><init>(Lcom/auraudio/music/ui/fragment/H;Lcom/auraudio/music/ui/widgets/AdavabcedItem3;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/Fragment;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    const/4 p2, 0x3

    .line 5
    if-ne p1, p2, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H;->K3()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 6
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "StringFormatInvalid"
        }
    .end annotation

    const p2, 0x7f0d0079

    const/4 p3, 0x0

    .line 1
    invoke-virtual {p1, p2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const p2, 0x7f0a09a2

    .line 2
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->j:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 3
    new-instance p1, Lcom/auraudio/music/ui/fragment/H$A;

    invoke-direct {p1, p0}, Lcom/auraudio/music/ui/fragment/H$A;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    .line 4
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const p3, 0x7f0a0158

    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->M:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H;->F2()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p2, p3}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 6
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->M:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    new-instance p3, Lcom/auraudio/music/ui/fragment/w;

    invoke-direct {p3, p0}, Lcom/auraudio/music/ui/fragment/w;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasChangeMusic()Z

    move-result p2

    const/4 p3, 0x0

    if-eqz p2, :cond_0

    .line 8
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->M:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    invoke-virtual {p2, p3}, Landroid/view/View;->setVisibility(I)V

    .line 9
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const v0, 0x7f0a0517

    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->O:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 10
    invoke-virtual {p2}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    move-result-object p2

    .line 11
    const-string v0, "ShowLyricSetting"

    invoke-virtual {p2, v0}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 12
    invoke-virtual {p2, p1}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 13
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object v1

    .line 14
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object v2

    const/4 v3, 0x1

    invoke-virtual {v1, v0, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    move-result v0

    .line 15
    invoke-virtual {p2, v0}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 16
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const v0, 0x7f0a0646

    .line 17
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->c:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 18
    invoke-virtual {p2}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    move-result-object p2

    .line 19
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object v0

    .line 20
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object v1

    const-string v2, "isUsbConnected"

    invoke-virtual {v0, v2, v1, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    move-result v0

    .line 21
    invoke-virtual {p2, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 22
    invoke-virtual {p2, p1}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 23
    invoke-virtual {p2, v0}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 24
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    move-result p2

    const/16 v0, 0x8

    if-eqz p2, :cond_1

    .line 25
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->c:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 26
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const v1, 0x7f0a08c3

    .line 27
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->f:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 28
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v1

    invoke-static {v1}, Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity;->H3(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 29
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->f:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    new-instance v1, Lcom/auraudio/music/ui/fragment/D;

    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/D;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    invoke-virtual {p2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 30
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const v1, 0x7f0a0717

    .line 31
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->g:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 32
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v1

    invoke-static {v1}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->M3(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 33
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->g:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    new-instance v1, Lcom/auraudio/music/ui/fragment/E;

    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/E;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    invoke-virtual {p2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 34
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const v1, 0x7f0a07df

    .line 35
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->d:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 36
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object p2

    .line 37
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object v1

    .line 38
    const-string v2, "s_isPlayLastSong"

    invoke-virtual {p2, v2, v1, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    move-result p2

    .line 39
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->d:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    move-result-object v1

    invoke-virtual {v1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 40
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->d:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    move-result-object v1

    invoke-virtual {v1, p1}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 41
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->d:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    move-result-object v1

    invoke-virtual {v1, p2}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 42
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->d:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v1

    const v2, 0x7f130629

    const v4, 0x7f080546

    invoke-virtual {p2, v1, v4, v2}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->e(Landroid/content/Context;II)V

    .line 43
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const v1, 0x7f0a0268

    .line 44
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->e:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 45
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object p2

    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->dsdMode()I

    move-result p2

    .line 46
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment/H;->E2(I)Ljava/lang/String;

    move-result-object p2

    .line 47
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->e:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    invoke-virtual {v1, p2}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 48
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->e:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    new-instance v1, Lcom/auraudio/music/ui/fragment/H$w;

    invoke-direct {v1, p0, p2}, Lcom/auraudio/music/ui/fragment/H$w;-><init>(Lcom/auraudio/music/ui/fragment/H;Lcom/auraudio/music/ui/widgets/UserInfoItem3;)V

    invoke-virtual {p2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 49
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->e:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v1

    const v2, 0x7f130236

    invoke-virtual {p2, v1, v4, v2}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->f(Landroid/content/Context;II)V

    .line 50
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const v1, 0x7f0a00cd

    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->H:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 51
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H;->N3()V

    .line 52
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->H:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    new-instance v1, Lcom/auraudio/music/ui/fragment/H$k;

    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/H$k;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    invoke-virtual {p2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 53
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const v1, 0x7f0a062e

    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->L:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 54
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDisableMobileData()Z

    move-result p2

    if-eqz p2, :cond_2

    .line 55
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->L:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    goto :goto_0

    .line 56
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H;->Q3()V

    .line 57
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->L:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    new-instance v1, Lcom/auraudio/music/ui/fragment/H$o;

    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/H$o;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    invoke-virtual {p2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 58
    :goto_0
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const v1, 0x7f0a084c

    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->o:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 59
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object p2

    invoke-static {p2}, Lcom/auraudio/music/tools/Util;->getSystemLockScreen(Landroid/content/Context;)I

    move-result p2

    if-eqz p2, :cond_5

    if-eq p2, v3, :cond_4

    const/4 v1, 0x2

    if-eq p2, v1, :cond_3

    goto :goto_1

    .line 60
    :cond_3
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->o:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    const v1, 0x7f13049a

    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    goto :goto_1

    .line 61
    :cond_4
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->o:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    const v1, 0x7f130764

    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    goto :goto_1

    .line 62
    :cond_5
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->o:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    const v1, 0x7f130763

    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 63
    :goto_1
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->o:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    new-instance v1, Lcom/auraudio/music/ui/fragment/F;

    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/F;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    invoke-virtual {p2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 64
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsEnableMatchLyricAndCoverOnline()Z

    move-result p2

    if-nez p2, :cond_6

    .line 65
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->H:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 66
    :cond_6
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const v1, 0x7f0a0507

    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 67
    invoke-virtual {p2}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    move-result-object v1

    .line 68
    const-string v2, "ShowHiByScreenSwitch"

    invoke-virtual {v1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 69
    invoke-virtual {v1, p1}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 70
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object v2

    invoke-static {v2}, Lcom/auraudio/music/tools/Util;->getSystemLockScreen(Landroid/content/Context;)I

    move-result v2

    if-nez v2, :cond_7

    const/4 v2, 0x1

    goto :goto_2

    :cond_7
    const/4 v2, 0x0

    .line 71
    :goto_2
    invoke-virtual {v1, v2}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 72
    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 73
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    move-result p2

    if-eqz p2, :cond_8

    .line 74
    invoke-virtual {v1, p3}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 75
    :cond_8
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const v1, 0x7f0a05dd

    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->s:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 76
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    move-result-object v1

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/auraudio/music/tools/SettingItemTool;->getNotificationString(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 77
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->s:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    new-instance v1, Lcom/auraudio/music/ui/fragment/G;

    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/G;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    invoke-virtual {p2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 78
    invoke-static {}, Lcom/auraudio/music/tools/Util;->isAndroid13()Z

    move-result p2

    if-eqz p2, :cond_9

    .line 79
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->s:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 80
    :cond_9
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const v1, 0x7f0a0a07

    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->r:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 81
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    move-result-object p2

    invoke-virtual {p2}, Lcom/hiby/music/sdk/MediaPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    move-result-object p2

    if-eqz p2, :cond_b

    .line 82
    invoke-virtual {p2}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    move-result v1

    const/16 v2, 0xe3

    if-eq v1, v2, :cond_a

    invoke-virtual {p2}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    move-result v1

    const/16 v2, 0xe6

    if-eq v1, v2, :cond_a

    .line 83
    invoke-virtual {p2}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    move-result v1

    const/16 v2, 0xe7

    if-ne v1, v2, :cond_b

    .line 84
    :cond_a
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->r:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    move-result-object v2

    invoke-virtual {v2, p2}, Lcom/hiby/music/sdk/MediaPlayer;->getForceUseVolCtl(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)I

    move-result p2

    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/fragment/H;->H2(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v1, p2}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 85
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->r:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    new-instance v1, Lcom/auraudio/music/ui/fragment/H$C;

    invoke-direct {v1, p0, p2}, Lcom/auraudio/music/ui/fragment/H$C;-><init>(Lcom/auraudio/music/ui/fragment/H;Lcom/auraudio/music/ui/widgets/UserInfoItem3;)V

    invoke-virtual {p2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 86
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->r:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    invoke-virtual {p2, v3}, Landroid/view/View;->setClickable(Z)V

    goto :goto_3

    .line 87
    :cond_b
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->r:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    const v1, 0x7f13074e

    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 88
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->r:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    invoke-virtual {p2, p3}, Landroid/view/View;->setClickable(Z)V

    .line 89
    :goto_3
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->r:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v1

    const v2, 0x7f130793

    const v5, 0x7f080547

    invoke-virtual {p2, v1, v5, v2}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->f(Landroid/content/Context;II)V

    .line 90
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const v1, 0x7f0a0337

    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->k:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 91
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object p2

    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->file_skip:Ljava/lang/String;

    .line 92
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v2

    invoke-virtual {p2, v1, v2, p3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    move-result p2

    .line 93
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->k:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    move-result-object v1

    const-string v2, "FILE_SKIP"

    invoke-virtual {v1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 94
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->k:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    move-result-object v1

    invoke-virtual {v1, p1}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 95
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->k:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    move-result-object v1

    invoke-virtual {v1, p2}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 96
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->k:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v1

    const v2, 0x7f1302c4

    invoke-virtual {p2, v1, v4, v2}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->e(Landroid/content/Context;II)V

    .line 97
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const v1, 0x7f0a0096

    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->l:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 98
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object p2

    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->album_skip:Ljava/lang/String;

    .line 99
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object v2

    invoke-virtual {p2, v1, v2, p3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    move-result p2

    .line 100
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->l:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    move-result-object v1

    const-string v2, "ALBUM_SKIP"

    invoke-virtual {v1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 101
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->l:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    move-result-object v1

    invoke-virtual {v1, p1}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 102
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->l:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    move-result-object v1

    invoke-virtual {v1, p2}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 103
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->l:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v1

    const v2, 0x7f13006e

    invoke-virtual {p2, v1, v4, v2}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->e(Landroid/content/Context;II)V

    .line 104
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const v1, 0x7f0a0734

    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 105
    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 106
    new-instance v1, Lcom/auraudio/music/ui/fragment/b;

    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/b;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    invoke-virtual {p2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 107
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const v1, 0x7f0a0756

    .line 108
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->h:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 109
    new-instance v1, Lcom/auraudio/music/ui/fragment/c;

    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/c;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    invoke-virtual {p2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 110
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->h:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v1

    const v2, 0x7f1305b8

    invoke-virtual {p2, v1, v5, v2}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->f(Landroid/content/Context;II)V

    .line 111
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const v1, 0x7f0a09a3

    .line 112
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->m:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 113
    invoke-virtual {p2}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    move-result-object p2

    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    move-result-object v1

    invoke-virtual {v1}, Lcom/hiby/music/sdk/MediaPlayer;->isUACRenderEnable()Z

    move-result v1

    invoke-virtual {p2, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 114
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->m:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v1

    const v2, 0x7f1302a1

    invoke-virtual {p2, v1, v5, v2}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->e(Landroid/content/Context;II)V

    .line 115
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->m:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    invoke-virtual {p2}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    move-result-object p2

    new-instance v1, Lcom/auraudio/music/ui/fragment/d;

    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/d;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    invoke-virtual {p2, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 116
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const v1, 0x7f0a09aa

    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->n:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 117
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object p2

    invoke-static {p2}, Lcom/hiby/music/sdk/Util;->isUsbLaunchEnable(Landroid/content/Context;)Z

    move-result p2

    .line 118
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v1

    invoke-static {v1, p2}, Lcom/auraudio/music/tools/Util;->setUsbLaunchEnabled(Landroid/content/Context;Z)V

    .line 119
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->n:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    move-result-object v1

    invoke-virtual {v1, p2}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 120
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->n:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    invoke-virtual {p2}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    move-result-object p2

    new-instance v1, Lcom/auraudio/music/ui/fragment/e;

    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/e;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    invoke-virtual {p2, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 121
    invoke-static {}, Lcom/hiby/music/sdk/Util;->checkAppProduct()Z

    move-result p2

    if-eqz p2, :cond_c

    .line 122
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->n:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    invoke-virtual {p2, p3}, Landroid/view/View;->setVisibility(I)V

    .line 123
    :cond_c
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const v1, 0x7f0a09a5

    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->i:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 124
    new-instance v1, Lcom/auraudio/music/ui/fragment/H$p;

    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/H$p;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    invoke-virtual {p2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 125
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const v1, 0x7f0a0994

    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->T:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 126
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasUAT()Z

    move-result p2

    if-eqz p2, :cond_d

    .line 127
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object p2

    .line 128
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object v1

    const-string v2, "UAT_SWITCH"

    invoke-virtual {p2, v2, v1, p3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    move-result p2

    .line 129
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->T:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    move-result-object v1

    invoke-virtual {v1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 130
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->T:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    move-result-object v1

    invoke-virtual {v1, p2}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 131
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->T:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    invoke-virtual {p2}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    move-result-object p2

    invoke-virtual {p2, p1}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    goto :goto_4

    .line 132
    :cond_d
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->T:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 133
    :goto_4
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const v1, 0x7f0a0993

    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->X:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 134
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasUAT()Z

    move-result p2

    if-eqz p2, :cond_e

    .line 135
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->X:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H;->G2()I

    move-result v1

    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 136
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->X:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    new-instance v1, Lcom/auraudio/music/ui/fragment/H$q;

    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/H$q;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    invoke-virtual {p2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    goto :goto_5

    .line 137
    :cond_e
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->X:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 138
    :goto_5
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const v1, 0x7f0a0494

    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->Q:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 139
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasLHDC()Z

    move-result p2

    if-eqz p2, :cond_f

    .line 140
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object p2

    .line 141
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object v1

    const-string v2, "LHDC_SEETTING"

    invoke-virtual {p2, v2, v1, p3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    move-result p2

    .line 142
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->Q:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    move-result-object v1

    invoke-virtual {v1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 143
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->Q:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    move-result-object v1

    invoke-virtual {v1, p1}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 144
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->Q:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    move-result-object v1

    invoke-virtual {v1, p2}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    goto :goto_6

    .line 145
    :cond_f
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->Q:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 146
    :goto_6
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const v1, 0x7f0a028e

    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->y:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 147
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object p2

    .line 148
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object v1

    const-string v2, "DRIVE_MODE"

    invoke-virtual {p2, v2, v1, p3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    move-result p2

    .line 149
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->y:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    move-result-object v1

    invoke-virtual {v1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 150
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->y:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    move-result-object v1

    invoke-virtual {v1, p1}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 151
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->y:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    move-result-object p1

    invoke-virtual {p1, p2}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 152
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHibyProduct()Z

    move-result p1

    if-eqz p1, :cond_10

    .line 153
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->y:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 154
    :cond_10
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    move-result p1

    if-nez p1, :cond_11

    .line 155
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->d:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    xor-int/2addr p2, v3

    invoke-virtual {p1, p2}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->setEnabled(Z)V

    .line 156
    :cond_11
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const p2, 0x7f0a0477

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->K:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 157
    new-instance p2, Lcom/auraudio/music/ui/fragment/f;

    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/fragment/f;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 158
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const p2, 0x7f0a0371

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->p:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 159
    new-instance p2, Lcom/auraudio/music/ui/fragment/A;

    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/fragment/A;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 160
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object p1

    sget-object p2, Lcom/auraudio/music/smartplayer/utils/NameString;->FONT_SIZE_SETTINGS:Ljava/lang/String;

    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object v1

    invoke-virtual {p1, p2, v1, p3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    move-result p1

    if-eqz p1, :cond_13

    if-eq p1, v3, :cond_12

    goto :goto_7

    .line 161
    :cond_12
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->p:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    const p2, 0x7f1302d3

    invoke-virtual {p0, p2}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    goto :goto_7

    .line 162
    :cond_13
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->p:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    const p2, 0x7f1302cd

    invoke-virtual {p0, p2}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 163
    :goto_7
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const p2, 0x7f0a0817

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->q:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 164
    new-instance p2, Lcom/auraudio/music/ui/fragment/B;

    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/fragment/B;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 165
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object p1

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getSortPolicySettingSave(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p1

    .line 166
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->q:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v1

    invoke-static {v1, p1}, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->E3(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 167
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsLoadSortPolicySettings()Z

    move-result p1

    if-nez p1, :cond_14

    .line 168
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->q:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 169
    :cond_14
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const p2, 0x7f0a0719

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->C:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 170
    new-instance p2, Lcom/auraudio/music/ui/fragment/H$r;

    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/fragment/H$r;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 171
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const p2, 0x7f0a0085

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->Z:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 172
    new-instance p2, Lcom/auraudio/music/ui/fragment/H$s;

    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/fragment/H$s;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 173
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->Z:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object p2

    const v1, 0x7f130069

    invoke-virtual {p1, p2, v5, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->f(Landroid/content/Context;II)V

    .line 174
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsShowAlbumCoverShowStyleSetButton()Z

    move-result p1

    if-eqz p1, :cond_15

    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_16

    .line 175
    :cond_15
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->Z:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 176
    :cond_16
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->E:Lcom/auraudio/music/ui/fragment/H$z;

    if-nez p1, :cond_17

    .line 177
    new-instance p1, Lcom/auraudio/music/ui/fragment/H$z;

    invoke-direct {p1, p0}, Lcom/auraudio/music/ui/fragment/H$z;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->E:Lcom/auraudio/music/ui/fragment/H$z;

    .line 178
    :cond_17
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    move-result-object p1

    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H;->E:Lcom/auraudio/music/ui/fragment/H$z;

    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->registerStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 179
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    move-result-object p1

    invoke-virtual {p1}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    move-result p1

    if-eqz p1, :cond_18

    .line 180
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->K:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 181
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->p:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 182
    :cond_18
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H;->N2()V

    .line 183
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H;->L2()V

    .line 184
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H;->O2()V

    .line 185
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H;->P2()V

    .line 186
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H;->V2()V

    .line 187
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H;->U2()V

    .line 188
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H;->J2()V

    .line 189
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H;->T2()V

    .line 190
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H;->M2()V

    .line 191
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H;->S2()V

    .line 192
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H;->I2()V

    .line 193
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H;->K2()V

    .line 194
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const p2, 0x7f0a07d3

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 195
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object p2

    invoke-static {p2}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->loadHibyLinkOpenState(Landroid/content/Context;)Z

    move-result p2

    if-nez p2, :cond_1a

    .line 196
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object p2

    const-string v1, "HL_SERVER_START"

    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object v2

    invoke-virtual {p2, v1, v2, p3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    move-result p2

    if-nez p2, :cond_1a

    .line 197
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    move-result-object p2

    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    move-result p2

    if-eqz p2, :cond_19

    goto :goto_8

    .line 198
    :cond_19
    invoke-virtual {p1, p3}, Landroid/view/View;->setVisibility(I)V

    .line 199
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    move-result-object p2

    .line 200
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object v0

    const-string v1, "is_sliding_window_enabled"

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v2

    invoke-virtual {v0, v1, v2, p3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    move-result v0

    invoke-virtual {p2, v0}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 201
    new-instance v0, Lcom/auraudio/music/ui/fragment/C;

    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/C;-><init>(Lcom/auraudio/music/ui/fragment/H;)V

    invoke-virtual {p2, v0}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 202
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object p2

    const v0, 0x7f13061a

    invoke-virtual {p1, p2, v4, v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->e(Landroid/content/Context;II)V

    goto :goto_9

    .line 203
    :cond_1a
    :goto_8
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 204
    :goto_9
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    move-result p1

    if-eqz p1, :cond_1b

    .line 205
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/H;->Q2()V

    .line 206
    :cond_1b
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const p2, 0x7f0a0864

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->h1:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 207
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasTestingHouseFunction()Z

    move-result p1

    if-eqz p1, :cond_1c

    .line 208
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H;->W2()V

    .line 209
    :cond_1c
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H;->R2()V

    .line 210
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object p1

    if-eqz p1, :cond_1d

    .line 211
    const-string p2, "usb_audio"

    invoke-virtual {p1, p2, p3}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result p1

    if-eqz p1, :cond_1d

    .line 212
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    const p2, 0x7f0a076f

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/ScrollView;

    .line 213
    new-instance p2, Lcom/auraudio/music/ui/fragment/H$t;

    invoke-direct {p2, p0, p1}, Lcom/auraudio/music/ui/fragment/H$t;-><init>(Lcom/auraudio/music/ui/fragment/H;Landroid/widget/ScrollView;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 214
    :cond_1d
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H;->a:Landroid/view/View;

    return-object p1
.end method

.method public onDestroyView()V
    .locals 2

    .line 1
    invoke-super {p0}, LM6/y;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->E:Lcom/auraudio/music/ui/fragment/H$z;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->E:Lcom/auraudio/music/ui/fragment/H$z;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->unregisterStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->t:Lcom/auraudio/music/ui/fragment/H$x;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->t:Lcom/auraudio/music/ui/fragment/H$x;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->removeOnStateEventListener(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    return-void
.end method

.method public onPause()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/ui/fragment/L0;->onPause()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onResume()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H;->N3()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H;->Q3()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H;->I3()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H;->O3()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->f:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 14
    .line 15
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {v1}, Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity;->H3(Landroid/content/Context;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->g:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 27
    .line 28
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-static {v1}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->M3(Landroid/content/Context;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->getSystemLockScreen(Landroid/content/Context;)I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    const/4 v1, 0x1

    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    if-eq v0, v1, :cond_1

    .line 51
    .line 52
    const/4 v2, 0x2

    .line 53
    if-eq v0, v2, :cond_0

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->o:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 57
    .line 58
    const v2, 0x7f13049a

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, v2}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->o:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 70
    .line 71
    const v2, 0x7f130764

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, v2}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->o:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 83
    .line 84
    const v2, 0x7f130763

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0, v2}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    sget-object v2, Lcom/auraudio/music/smartplayer/utils/NameString;->FONT_SIZE_SETTINGS:Ljava/lang/String;

    .line 99
    .line 100
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    const/4 v4, 0x0

    .line 105
    invoke-virtual {v0, v2, v3, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    if-eqz v0, :cond_4

    .line 110
    .line 111
    if-eq v0, v1, :cond_3

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->p:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 115
    .line 116
    const v2, 0x7f1302d3

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0, v2}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->p:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 128
    .line 129
    const v2, 0x7f1302cd

    .line 130
    .line 131
    .line 132
    invoke-virtual {p0, v2}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->s:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 140
    .line 141
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    invoke-virtual {v2, v3}, Lcom/auraudio/music/tools/SettingItemTool;->getNotificationString(Landroid/content/Context;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getSortPolicySettingSave(Landroid/content/Context;)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/H;->q:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 165
    .line 166
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 167
    .line 168
    .line 169
    move-result-object v3

    .line 170
    invoke-static {v3, v0}, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->E3(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    invoke-virtual {v2, v0}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 178
    .line 179
    .line 180
    move-result v0

    .line 181
    if-nez v0, :cond_5

    .line 182
    .line 183
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 188
    .line 189
    .line 190
    move-result v0

    .line 191
    xor-int/2addr v0, v1

    .line 192
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/H;->H3(Z)V

    .line 193
    .line 194
    .line 195
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->X:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 196
    .line 197
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H;->G2()I

    .line 198
    .line 199
    .line 200
    move-result v1

    .line 201
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->M:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 209
    .line 210
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H;->F2()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    invoke-static {}, LN6/I;->F()LN6/I;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    invoke-virtual {v0}, LN6/I;->M()Z

    .line 222
    .line 223
    .line 224
    move-result v0

    .line 225
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->p1:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 226
    .line 227
    if-eqz v1, :cond_7

    .line 228
    .line 229
    iget-boolean v2, p0, Lcom/auraudio/music/ui/fragment/H;->y1:Z

    .line 230
    .line 231
    if-eqz v2, :cond_6

    .line 232
    .line 233
    iput-boolean v4, p0, Lcom/auraudio/music/ui/fragment/H;->y1:Z

    .line 234
    .line 235
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 236
    .line 237
    .line 238
    move-result-object v1

    .line 239
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 240
    .line 241
    .line 242
    move-result-object v2

    .line 243
    invoke-static {v2}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->hasFloatPermission(Landroid/content/Context;)Z

    .line 244
    .line 245
    .line 246
    move-result v2

    .line 247
    invoke-virtual {v1, v2}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 248
    .line 249
    .line 250
    :cond_6
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->p1:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 251
    .line 252
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 253
    .line 254
    .line 255
    move-result-object v1

    .line 256
    invoke-virtual {v1, v0}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 257
    .line 258
    .line 259
    :cond_7
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H;->q1:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 260
    .line 261
    if-eqz v1, :cond_9

    .line 262
    .line 263
    if-eqz v0, :cond_8

    .line 264
    .line 265
    goto :goto_2

    .line 266
    :cond_8
    const/16 v4, 0x8

    .line 267
    .line 268
    :goto_2
    invoke-virtual {v1, v4}, Landroid/view/View;->setVisibility(I)V

    .line 269
    .line 270
    .line 271
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H;->q1:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 272
    .line 273
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 274
    .line 275
    .line 276
    move-result-object v0

    .line 277
    invoke-static {}, LN6/I;->F()LN6/I;

    .line 278
    .line 279
    .line 280
    move-result-object v1

    .line 281
    invoke-virtual {v1}, LN6/I;->N()Z

    .line 282
    .line 283
    .line 284
    move-result v1

    .line 285
    invoke-virtual {v0, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 286
    .line 287
    .line 288
    :cond_9
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H;->V2()V

    .line 289
    .line 290
    .line 291
    invoke-super {p0}, Lcom/auraudio/music/ui/fragment/L0;->onResume()V

    .line 292
    .line 293
    .line 294
    return-void
.end method

.method public final synthetic p3(Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Landroid/content/Intent;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-class v2, Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity;

    .line 12
    .line 13
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final synthetic q3(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/SettingItemTool;->startFontSettings(Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final synthetic r3(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/SettingItemTool;->startSortPolicySettings(Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final synthetic s3(Landroid/widget/CompoundButton;Z)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->loadHibyLinkOpenState(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    const/4 v0, 0x0

    .line 10
    if-nez p1, :cond_1

    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    const-string v1, "HL_SERVER_START"

    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {p1, v1, v2, v0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_1

    .line 27
    .line 28
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 p1, 0x0

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 42
    :goto_1
    if-eqz p2, :cond_2

    .line 43
    .line 44
    if-eqz p1, :cond_2

    .line 45
    .line 46
    return-void

    .line 47
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    const-string v1, "is_sliding_window_enabled"

    .line 52
    .line 53
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {p1, v1, p2, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 58
    .line 59
    .line 60
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    new-instance p2, LH4/D;

    .line 65
    .line 66
    sget-object v1, LH4/D;->D:Ljava/lang/String;

    .line 67
    .line 68
    invoke-direct {p2, v1, v0}, LH4/D;-><init>(Ljava/lang/String;I)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, p2}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public final synthetic t3(Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Landroid/content/Intent;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-class v2, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;

    .line 12
    .line 13
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final synthetic u3(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity;->D3(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final synthetic v3(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/NotificationSettingsActivity;->B3(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final synthetic w3(Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    new-instance v0, Landroid/content/Intent;

    .line 13
    .line 14
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const-class v2, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 19
    .line 20
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final synthetic x3(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/SettingItemTool;->startSamplingFrequencySettings(Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final synthetic y3(Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/fragment/H;->n2(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic z3(Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/Util;->setUsbLaunchEnabled(Landroid/content/Context;Z)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-static {p1, p2}, Lcom/hiby/music/sdk/Util;->saveUsbLaunchEnableValue(Landroid/content/Context;Z)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
