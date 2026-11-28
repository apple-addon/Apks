.class public Lcom/auraudio/xqrcode/ui/a;
.super Landroidx/fragment/app/Fragment;
.source "SourceFile"

# interfaces
.implements Lk7/k;
.implements Landroid/view/SurfaceHolder$Callback;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/xqrcode/ui/a$c;
    }
.end annotation


# static fields
.field public static final r:F = 0.1f

.field public static final s:J = 0xc8L


# instance fields
.field public a:Lj7/a;

.field public b:Lcom/auraudio/xqrcode/view/ViewfinderView;

.field public c:Z

.field public d:Ljava/util/Vector;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Vector<",
            "Lcom/google/zxing/BarcodeFormat;",
            ">;"
        }
    .end annotation
.end field

.field public e:Ljava/lang/String;

.field public f:Lj7/f;

.field public g:Landroid/media/MediaPlayer;

.field public h:Z

.field public i:Z

.field public j:Landroid/view/SurfaceHolder;

.field public k:Lcom/auraudio/xqrcode/ui/a$c;
    .annotation build Lf/Q;
    .end annotation
.end field

.field public l:Ll7/b$a;

.field public m:Landroid/hardware/Camera;

.field public n:Z

.field public o:J

.field public p:Landroid/widget/ImageView;

.field public final q:Landroid/media/MediaPlayer$OnCompletionListener;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/xqrcode/ui/a$a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/auraudio/xqrcode/ui/a$a;-><init>(Lcom/auraudio/xqrcode/ui/a;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/xqrcode/ui/a;->q:Landroid/media/MediaPlayer$OnCompletionListener;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic A1(Lcom/auraudio/xqrcode/ui/a;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/xqrcode/ui/a;->F1(Z)V

    return-void
.end method

.method private synthetic H1(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/xqrcode/ui/a;->p:Landroid/widget/ImageView;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    sget p1, Lcom/auraudio/xqrcode/R$drawable;->ic_flashlight_open:I

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget p1, Lcom/auraudio/xqrcode/R$drawable;->ic_flashlight_close:I

    .line 9
    .line 10
    :goto_0
    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private synthetic M1(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-static {}, Li7/d;->c()Li7/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Li7/d;->t()V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Li7/d;->c()Li7/d;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Li7/d;->g()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    const-string v0, "torch"

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    new-instance v1, Lk7/e;

    .line 33
    .line 34
    invoke-direct {v1, p0, p1}, Lk7/e;-><init>(Lcom/auraudio/xqrcode/ui/a;Z)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void
.end method

.method private synthetic N1(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/xqrcode/ui/a;->a2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic O1(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/xqrcode/ui/a;->a2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static S1(I)Lcom/auraudio/xqrcode/ui/a;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const-wide/16 v1, 0x0

    .line 3
    .line 4
    invoke-static {p0, v0, v1, v2}, Lcom/auraudio/xqrcode/ui/a;->T1(IZJ)Lcom/auraudio/xqrcode/ui/a;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method

.method public static T1(IZJ)Lcom/auraudio/xqrcode/ui/a;
    .locals 3

    .line 1
    const/4 v0, -0x1

    .line 2
    if-ne p0, v0, :cond_0

    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, Lcom/auraudio/xqrcode/ui/a;

    .line 7
    .line 8
    invoke-direct {v0}, Lcom/auraudio/xqrcode/ui/a;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v1, Landroid/os/Bundle;

    .line 12
    .line 13
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v2, "key_layout_id"

    .line 17
    .line 18
    invoke-virtual {v1, v2, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 19
    .line 20
    .line 21
    const-string p0, "key_is_repeated"

    .line 22
    .line 23
    invoke-virtual {v1, p0, p1}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 24
    .line 25
    .line 26
    const-string p0, "key_scan_interval"

    .line 27
    .line 28
    invoke-virtual {v1, p0, p2, p3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Landroidx/fragment/app/Fragment;->setArguments(Landroid/os/Bundle;)V

    .line 32
    .line 33
    .line 34
    return-object v0
.end method

.method public static U1(Landroid/app/Activity;)V
    .locals 2

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/16 v1, 0x80

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/view/Window;->addFlags(I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const/4 v0, -0x3

    .line 17
    invoke-virtual {p0, v0}, Landroid/view/Window;->setFormat(I)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public static W1(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;)TT;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public static synthetic s1(Lcom/auraudio/xqrcode/ui/a;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/xqrcode/ui/a;->O1(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic t1(Lcom/auraudio/xqrcode/ui/a;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/xqrcode/ui/a;->M1(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic u1(Lcom/auraudio/xqrcode/ui/a;Landroid/view/SurfaceHolder;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/xqrcode/ui/a;->Q1(Landroid/view/SurfaceHolder;)V

    return-void
.end method

.method public static synthetic w1(Lcom/auraudio/xqrcode/ui/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/xqrcode/ui/a;->P1()V

    return-void
.end method

.method public static synthetic x1(Lcom/auraudio/xqrcode/ui/a;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/xqrcode/ui/a;->H1(Z)V

    return-void
.end method

.method public static synthetic y1(Lcom/auraudio/xqrcode/ui/a;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/xqrcode/ui/a;->N1(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic z1(Lcom/auraudio/xqrcode/ui/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/xqrcode/ui/a;->G1()V

    return-void
.end method


# virtual methods
.method public B1()Ll7/b$a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/xqrcode/ui/a;->l:Ll7/b$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final C1()V
    .locals 7

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/xqrcode/ui/a;->h:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/xqrcode/ui/a;->g:Landroid/media/MediaPlayer;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Lcom/auraudio/xqrcode/ui/a;->W1(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Landroidx/fragment/app/FragmentActivity;

    .line 18
    .line 19
    const/4 v1, 0x3

    .line 20
    invoke-virtual {v0, v1}, Landroid/app/Activity;->setVolumeControlStream(I)V

    .line 21
    .line 22
    .line 23
    new-instance v0, Landroid/media/MediaPlayer;

    .line 24
    .line 25
    invoke-direct {v0}, Landroid/media/MediaPlayer;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lcom/auraudio/xqrcode/ui/a;->g:Landroid/media/MediaPlayer;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/media/MediaPlayer;->setAudioStreamType(I)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/xqrcode/ui/a;->g:Landroid/media/MediaPlayer;

    .line 34
    .line 35
    iget-object v1, p0, Lcom/auraudio/xqrcode/ui/a;->q:Landroid/media/MediaPlayer$OnCompletionListener;

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Landroid/media/MediaPlayer;->setOnCompletionListener(Landroid/media/MediaPlayer$OnCompletionListener;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    sget v1, Lcom/auraudio/xqrcode/R$raw;->beep:I

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->openRawResourceFd(I)Landroid/content/res/AssetFileDescriptor;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/xqrcode/ui/a;->g:Landroid/media/MediaPlayer;

    .line 51
    .line 52
    invoke-virtual {v0}, Landroid/content/res/AssetFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {v0}, Landroid/content/res/AssetFileDescriptor;->getStartOffset()J

    .line 57
    .line 58
    .line 59
    move-result-wide v3

    .line 60
    invoke-virtual {v0}, Landroid/content/res/AssetFileDescriptor;->getLength()J

    .line 61
    .line 62
    .line 63
    move-result-wide v5

    .line 64
    invoke-virtual/range {v1 .. v6}, Landroid/media/MediaPlayer;->setDataSource(Ljava/io/FileDescriptor;JJ)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0}, Landroid/content/res/AssetFileDescriptor;->close()V

    .line 68
    .line 69
    .line 70
    iget-object v0, p0, Lcom/auraudio/xqrcode/ui/a;->g:Landroid/media/MediaPlayer;

    .line 71
    .line 72
    const v1, 0x3dcccccd    # 0.1f

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0, v1, v1}, Landroid/media/MediaPlayer;->setVolume(FF)V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, Lcom/auraudio/xqrcode/ui/a;->g:Landroid/media/MediaPlayer;

    .line 79
    .line 80
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->prepare()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :catch_0
    const/4 v0, 0x0

    .line 85
    iput-object v0, p0, Lcom/auraudio/xqrcode/ui/a;->g:Landroid/media/MediaPlayer;

    .line 86
    .line 87
    :cond_0
    :goto_0
    return-void
.end method

.method public final E1(Landroid/view/SurfaceHolder;)V
    .locals 4

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    :try_start_0
    invoke-static {}, Li7/d;->c()Li7/d;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v2, p1}, Li7/d;->n(Landroid/view/SurfaceHolder;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Li7/d;->c()Li7/d;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1}, Li7/d;->e()Landroid/hardware/Camera;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lcom/auraudio/xqrcode/ui/a;->m:Landroid/hardware/Camera;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/xqrcode/ui/a;->k:Lcom/auraudio/xqrcode/ui/a$c;

    .line 23
    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-interface {p1, v2}, Lcom/auraudio/xqrcode/ui/a$c;->a(Ljava/lang/Exception;)V

    .line 28
    .line 29
    .line 30
    :try_start_1
    invoke-static {}, Li7/d;->c()Li7/d;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, Li7/d;->g()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const-string v2, "torch"

    .line 39
    .line 40
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    if-eqz v2, :cond_0

    .line 49
    .line 50
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    new-instance v3, Lk7/c;

    .line 55
    .line 56
    invoke-direct {v3, p0, p1}, Lk7/c;-><init>(Lcom/auraudio/xqrcode/ui/a;Z)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v2, v3}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :catch_0
    move-exception p1

    .line 64
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 65
    .line 66
    .line 67
    :cond_0
    :goto_0
    iget-object p1, p0, Lcom/auraudio/xqrcode/ui/a;->a:Lj7/a;

    .line 68
    .line 69
    if-nez p1, :cond_1

    .line 70
    .line 71
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    if-eqz p1, :cond_1

    .line 76
    .line 77
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    new-instance v2, Lk7/d;

    .line 82
    .line 83
    invoke-direct {v2, p0}, Lk7/d;-><init>(Lcom/auraudio/xqrcode/ui/a;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 87
    .line 88
    .line 89
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 90
    .line 91
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 92
    .line 93
    .line 94
    const-string v2, "CaptureFragment initCamera took:"

    .line 95
    .line 96
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 100
    .line 101
    .line 102
    move-result-wide v2

    .line 103
    sub-long/2addr v2, v0

    .line 104
    invoke-virtual {p1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    const-string v0, "###"

    .line 112
    .line 113
    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :catch_1
    move-exception p1

    .line 118
    iget-object v0, p0, Lcom/auraudio/xqrcode/ui/a;->k:Lcom/auraudio/xqrcode/ui/a$c;

    .line 119
    .line 120
    if-eqz v0, :cond_2

    .line 121
    .line 122
    invoke-interface {v0, p1}, Lcom/auraudio/xqrcode/ui/a$c;->a(Ljava/lang/Exception;)V

    .line 123
    .line 124
    .line 125
    :cond_2
    return-void
.end method

.method public final synthetic F1(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/xqrcode/ui/a;->p:Landroid/widget/ImageView;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    sget p1, Lcom/auraudio/xqrcode/R$drawable;->ic_flashlight_open:I

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    sget p1, Lcom/auraudio/xqrcode/R$drawable;->ic_flashlight_close:I

    .line 11
    .line 12
    :goto_0
    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 13
    .line 14
    .line 15
    :cond_1
    return-void
.end method

.method public final synthetic G1()V
    .locals 4

    .line 1
    new-instance v0, Lj7/a;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/xqrcode/ui/a;->d:Ljava/util/Vector;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/auraudio/xqrcode/ui/a;->e:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/auraudio/xqrcode/ui/a;->b:Lcom/auraudio/xqrcode/view/ViewfinderView;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2, v3}, Lj7/a;-><init>(Lk7/k;Ljava/util/Vector;Ljava/lang/String;Lcom/auraudio/xqrcode/view/ViewfinderView;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/xqrcode/ui/a;->a:Lj7/a;

    .line 13
    .line 14
    return-void
.end method

.method public L0(Lcom/google/zxing/Result;Landroid/graphics/Bitmap;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/xqrcode/ui/a;->f:Lj7/f;

    .line 2
    .line 3
    invoke-virtual {v0}, Lj7/f;->b()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/auraudio/xqrcode/ui/a;->V1()V

    .line 7
    .line 8
    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/google/zxing/Result;->getText()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v0, p0, Lcom/auraudio/xqrcode/ui/a;->l:Ll7/b$a;

    .line 23
    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/google/zxing/Result;->getText()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-interface {v0, p2, p1}, Ll7/b$a;->onAnalyzeSuccess(Landroid/graphics/Bitmap;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/auraudio/xqrcode/ui/a;->l:Ll7/b$a;

    .line 35
    .line 36
    if-eqz p1, :cond_2

    .line 37
    .line 38
    invoke-interface {p1}, Ll7/b$a;->onAnalyzeFailed()V

    .line 39
    .line 40
    .line 41
    :cond_2
    :goto_1
    iget-boolean p1, p0, Lcom/auraudio/xqrcode/ui/a;->n:Z

    .line 42
    .line 43
    if-eqz p1, :cond_3

    .line 44
    .line 45
    iget-object p1, p0, Lcom/auraudio/xqrcode/ui/a;->a:Lj7/a;

    .line 46
    .line 47
    if-eqz p1, :cond_3

    .line 48
    .line 49
    sget p2, Lcom/auraudio/xqrcode/R$id;->restart_preview:I

    .line 50
    .line 51
    iget-wide v0, p0, Lcom/auraudio/xqrcode/ui/a;->o:J

    .line 52
    .line 53
    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 54
    .line 55
    .line 56
    :cond_3
    return-void
.end method

.method public final synthetic P1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/xqrcode/ui/a;->j:Landroid/view/SurfaceHolder;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/auraudio/xqrcode/ui/a;->E1(Landroid/view/SurfaceHolder;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic Q1(Landroid/view/SurfaceHolder;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/xqrcode/ui/a;->E1(Landroid/view/SurfaceHolder;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public V()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/xqrcode/ui/a;->b:Lcom/auraudio/xqrcode/view/ViewfinderView;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/xqrcode/view/ViewfinderView;->d()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final V1()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/xqrcode/ui/a;->h:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/xqrcode/ui/a;->g:Landroid/media/MediaPlayer;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->start()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-boolean v0, p0, Lcom/auraudio/xqrcode/ui/a;->i:Z

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, Lcom/auraudio/xqrcode/ui/a;->W1(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Landroidx/fragment/app/FragmentActivity;

    .line 25
    .line 26
    const-string v1, "vibrator"

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Landroid/os/Vibrator;

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    const-wide/16 v1, 0xc8

    .line 37
    .line 38
    invoke-virtual {v0, v1, v2}, Landroid/os/Vibrator;->vibrate(J)V

    .line 39
    .line 40
    .line 41
    :cond_1
    return-void
.end method

.method public X1(Ll7/b$a;)V
    .locals 0
    .annotation build Lf/b0;
        value = "android.permission-group.CAMERA"
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/xqrcode/ui/a;->l:Ll7/b$a;

    .line 2
    .line 3
    return-void
.end method

.method public Z1(Lcom/auraudio/xqrcode/ui/a$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/xqrcode/ui/a;->k:Lcom/auraudio/xqrcode/ui/a$c;

    .line 2
    .line 3
    return-void
.end method

.method public final a2()V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "android.intent.action.PICK"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 9
    .line 10
    .line 11
    const-string v1, "image/*"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 14
    .line 15
    .line 16
    const/16 v1, 0x21

    .line 17
    .line 18
    invoke-virtual {p0, v0, v1}, Landroidx/fragment/app/Fragment;->startActivityForResult(Landroid/content/Intent;I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public n0()Landroid/os/Handler;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/xqrcode/ui/a;->a:Lj7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/Fragment;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x21

    .line 5
    .line 6
    if-ne p1, v0, :cond_2

    .line 7
    .line 8
    const/4 p1, -0x1

    .line 9
    if-ne p2, p1, :cond_2

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 22
    .line 23
    .line 24
    :cond_0
    if-nez p3, :cond_1

    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    invoke-static {p1, p2}, Ll7/a;->b(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    new-instance p2, Lcom/auraudio/xqrcode/ui/a$b;

    .line 40
    .line 41
    invoke-direct {p2, p0, p1}, Lcom/auraudio/xqrcode/ui/a$b;-><init>(Lcom/auraudio/xqrcode/ui/a;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-static {p1, p2}, Lcom/auraudio/xqrcode/a;->d(Ljava/lang/String;Ll7/b$a;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1
    .param p1    # Landroid/os/Bundle;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-static {p1}, Lcom/auraudio/xqrcode/ui/a;->U1(Landroid/app/Activity;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-static {p1}, Lcom/auraudio/xqrcode/ui/a;->W1(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Landroidx/fragment/app/FragmentActivity;

    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {p1}, Li7/d;->k(Landroid/content/Context;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    const/4 p1, 0x0

    .line 35
    iput-boolean p1, p0, Lcom/auraudio/xqrcode/ui/a;->c:Z

    .line 36
    .line 37
    new-instance p1, Lj7/f;

    .line 38
    .line 39
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-direct {p1, v0}, Lj7/f;-><init>(Landroid/app/Activity;)V

    .line 44
    .line 45
    .line 46
    iput-object p1, p0, Lcom/auraudio/xqrcode/ui/a;->f:Lj7/f;

    .line 47
    .line 48
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 3
    .param p2    # Landroid/view/ViewGroup;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation build Lf/Q;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    const/4 p3, 0x0

    .line 6
    if-eqz p2, :cond_1

    .line 7
    .line 8
    const-string v0, "key_layout_id"

    .line 9
    .line 10
    invoke-virtual {p2, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, -0x1

    .line 15
    if-eq v0, v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1, v0, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-object v0, p3

    .line 23
    :goto_0
    const-string v1, "key_is_repeated"

    .line 24
    .line 25
    invoke-virtual {p2, v1}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    iput-boolean v1, p0, Lcom/auraudio/xqrcode/ui/a;->n:Z

    .line 30
    .line 31
    const-string v1, "key_scan_interval"

    .line 32
    .line 33
    invoke-virtual {p2, v1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 34
    .line 35
    .line 36
    move-result-wide v1

    .line 37
    iput-wide v1, p0, Lcom/auraudio/xqrcode/ui/a;->o:J

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move-object v0, p3

    .line 41
    :goto_1
    if-nez v0, :cond_2

    .line 42
    .line 43
    sget p2, Lcom/auraudio/xqrcode/R$layout;->xqrcode_fragment_capture:I

    .line 44
    .line 45
    invoke-virtual {p1, p2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    :cond_2
    sget p1, Lcom/auraudio/xqrcode/R$id;->viewfinder_view:I

    .line 50
    .line 51
    invoke-virtual {v0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    check-cast p1, Lcom/auraudio/xqrcode/view/ViewfinderView;

    .line 56
    .line 57
    iput-object p1, p0, Lcom/auraudio/xqrcode/ui/a;->b:Lcom/auraudio/xqrcode/view/ViewfinderView;

    .line 58
    .line 59
    sget p1, Lcom/auraudio/xqrcode/R$id;->preview_view:I

    .line 60
    .line 61
    invoke-virtual {v0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    check-cast p1, Landroid/view/SurfaceView;

    .line 66
    .line 67
    invoke-virtual {p1}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    iput-object p1, p0, Lcom/auraudio/xqrcode/ui/a;->j:Landroid/view/SurfaceHolder;

    .line 72
    .line 73
    sget p1, Lcom/auraudio/xqrcode/R$id;->iv_flashlight:I

    .line 74
    .line 75
    invoke-virtual {v0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    check-cast p1, Landroid/widget/ImageView;

    .line 80
    .line 81
    iput-object p1, p0, Lcom/auraudio/xqrcode/ui/a;->p:Landroid/widget/ImageView;

    .line 82
    .line 83
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    if-eqz p1, :cond_4

    .line 88
    .line 89
    iget-object p1, p0, Lcom/auraudio/xqrcode/ui/a;->p:Landroid/widget/ImageView;

    .line 90
    .line 91
    if-eqz p1, :cond_4

    .line 92
    .line 93
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    invoke-static {p2}, Li7/e;->f(Landroid/content/Context;)Z

    .line 98
    .line 99
    .line 100
    move-result p2

    .line 101
    if-eqz p2, :cond_3

    .line 102
    .line 103
    const/4 p2, 0x0

    .line 104
    goto :goto_2

    .line 105
    :cond_3
    const/16 p2, 0x8

    .line 106
    .line 107
    :goto_2
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 108
    .line 109
    .line 110
    iget-object p1, p0, Lcom/auraudio/xqrcode/ui/a;->p:Landroid/widget/ImageView;

    .line 111
    .line 112
    new-instance p2, Lk7/h;

    .line 113
    .line 114
    invoke-direct {p2, p0}, Lk7/h;-><init>(Lcom/auraudio/xqrcode/ui/a;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 118
    .line 119
    .line 120
    :cond_4
    sget p1, Lcom/auraudio/xqrcode/R$id;->iv_album:I

    .line 121
    .line 122
    invoke-virtual {v0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    new-instance p2, Lk7/i;

    .line 127
    .line 128
    invoke-direct {p2, p0}, Lk7/i;-><init>(Lcom/auraudio/xqrcode/ui/a;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 132
    .line 133
    .line 134
    sget p1, Lcom/auraudio/xqrcode/R$id;->iv_back:I

    .line 135
    .line 136
    invoke-virtual {v0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    new-instance p2, Lk7/j;

    .line 141
    .line 142
    invoke-direct {p2, p0}, Lk7/j;-><init>(Lcom/auraudio/xqrcode/ui/a;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 146
    .line 147
    .line 148
    return-object v0
.end method

.method public onDestroyView()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/xqrcode/ui/a;->f:Lj7/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lj7/f;->c()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/xqrcode/ui/a;->g:Landroid/media/MediaPlayer;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->stop()V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/xqrcode/ui/a;->g:Landroid/media/MediaPlayer;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->reset()V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/xqrcode/ui/a;->g:Landroid/media/MediaPlayer;

    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->release()V

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    iput-object v0, p0, Lcom/auraudio/xqrcode/ui/a;->g:Landroid/media/MediaPlayer;

    .line 27
    .line 28
    :cond_1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/xqrcode/ui/a;->a:Lj7/a;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lj7/a;->a()V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lcom/auraudio/xqrcode/ui/a;->a:Lj7/a;

    .line 13
    .line 14
    :cond_0
    invoke-static {}, Li7/d;->c()Li7/d;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Li7/d;->b()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public onResume()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-static {}, Li7/d;->c()Li7/d;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0}, Lcom/auraudio/xqrcode/ui/a;->W1(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroidx/fragment/app/FragmentActivity;

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0}, Li7/d;->k(Landroid/content/Context;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    iget-boolean v0, p0, Lcom/auraudio/xqrcode/ui/a;->c:Z

    .line 35
    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    new-instance v0, Ljava/lang/Thread;

    .line 39
    .line 40
    new-instance v1, Lk7/f;

    .line 41
    .line 42
    invoke-direct {v1, p0}, Lk7/f;-><init>(Lcom/auraudio/xqrcode/ui/a;)V

    .line 43
    .line 44
    .line 45
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    iget-object v0, p0, Lcom/auraudio/xqrcode/ui/a;->j:Landroid/view/SurfaceHolder;

    .line 53
    .line 54
    invoke-interface {v0, p0}, Landroid/view/SurfaceHolder;->addCallback(Landroid/view/SurfaceHolder$Callback;)V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, Lcom/auraudio/xqrcode/ui/a;->j:Landroid/view/SurfaceHolder;

    .line 58
    .line 59
    const/4 v1, 0x3

    .line 60
    invoke-interface {v0, v1}, Landroid/view/SurfaceHolder;->setType(I)V

    .line 61
    .line 62
    .line 63
    :goto_0
    const/4 v0, 0x0

    .line 64
    iput-object v0, p0, Lcom/auraudio/xqrcode/ui/a;->d:Ljava/util/Vector;

    .line 65
    .line 66
    iput-object v0, p0, Lcom/auraudio/xqrcode/ui/a;->e:Ljava/lang/String;

    .line 67
    .line 68
    const/4 v0, 0x1

    .line 69
    iput-boolean v0, p0, Lcom/auraudio/xqrcode/ui/a;->h:Z

    .line 70
    .line 71
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-static {v1}, Lcom/auraudio/xqrcode/ui/a;->W1(Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    check-cast v1, Landroidx/fragment/app/FragmentActivity;

    .line 80
    .line 81
    const-string v2, "audio"

    .line 82
    .line 83
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    check-cast v1, Landroid/media/AudioManager;

    .line 88
    .line 89
    if-eqz v1, :cond_3

    .line 90
    .line 91
    invoke-virtual {v1}, Landroid/media/AudioManager;->getRingerMode()I

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    const/4 v2, 0x2

    .line 96
    if-eq v1, v2, :cond_3

    .line 97
    .line 98
    const/4 v1, 0x0

    .line 99
    iput-boolean v1, p0, Lcom/auraudio/xqrcode/ui/a;->h:Z

    .line 100
    .line 101
    :cond_3
    invoke-virtual {p0}, Lcom/auraudio/xqrcode/ui/a;->C1()V

    .line 102
    .line 103
    .line 104
    iput-boolean v0, p0, Lcom/auraudio/xqrcode/ui/a;->i:Z

    .line 105
    .line 106
    return-void
.end method

.method public surfaceChanged(Landroid/view/SurfaceHolder;III)V
    .locals 0

    return-void
.end method

.method public surfaceCreated(Landroid/view/SurfaceHolder;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/xqrcode/ui/a;->c:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lcom/auraudio/xqrcode/ui/a;->c:Z

    .line 7
    .line 8
    new-instance v0, Ljava/lang/Thread;

    .line 9
    .line 10
    new-instance v1, Lk7/g;

    .line 11
    .line 12
    invoke-direct {v1, p0, p1}, Lk7/g;-><init>(Lcom/auraudio/xqrcode/ui/a;Landroid/view/SurfaceHolder;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public surfaceDestroyed(Landroid/view/SurfaceHolder;)V
    .locals 2

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lcom/auraudio/xqrcode/ui/a;->c:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/xqrcode/ui/a;->m:Landroid/hardware/Camera;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-static {}, Li7/d;->c()Li7/d;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Li7/d;->l()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-static {}, Li7/d;->c()Li7/d;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Li7/d;->m()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    const/4 v1, 0x0

    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/xqrcode/ui/a;->m:Landroid/hardware/Camera;

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Landroid/hardware/Camera;->setPreviewCallback(Landroid/hardware/Camera$PreviewCallback;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    iget-object v0, p0, Lcom/auraudio/xqrcode/ui/a;->m:Landroid/hardware/Camera;

    .line 35
    .line 36
    invoke-virtual {v0}, Landroid/hardware/Camera;->stopPreview()V

    .line 37
    .line 38
    .line 39
    invoke-static {}, Li7/d;->c()Li7/d;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0}, Li7/d;->j()Li7/g;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0, v1, p1}, Li7/g;->a(Landroid/os/Handler;I)V

    .line 48
    .line 49
    .line 50
    invoke-static {}, Li7/d;->c()Li7/d;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0}, Li7/d;->d()Li7/a;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v0, v1, p1}, Li7/a;->a(Landroid/os/Handler;I)V

    .line 59
    .line 60
    .line 61
    invoke-static {}, Li7/d;->c()Li7/d;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v0, p1}, Li7/d;->q(Z)V

    .line 66
    .line 67
    .line 68
    :cond_1
    return-void
.end method

.method public bridge synthetic t()Landroid/app/Activity;
    .locals 1
    .annotation build Lf/Q;
    .end annotation

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
