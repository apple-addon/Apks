.class public Lcom/auraudio/music/ui/fragment/E0;
.super Lcom/auraudio/music/ui/fragment/L0;
.source "SourceFile"

# interfaces
.implements Lt5/h$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/fragment/E0$k;,
        Lcom/auraudio/music/ui/fragment/E0$n;,
        Lcom/auraudio/music/ui/fragment/E0$l;,
        Lcom/auraudio/music/ui/fragment/E0$m;
    }
.end annotation


# static fields
.field public static final C1:Ljava/lang/String; = "AllSongPlaylistFragment"

.field public static final x1:I = 0x1

.field public static final y1:I


# instance fields
.field public C:Lt5/h;

.field public D:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

.field public E:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

.field public H:Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;

.field public I:Lcom/auraudio/music/ui/adapters3/b;

.field public K:Landroid/view/View;

.field public L:Lcom/auraudio/music/ui/fragment/E0$m;

.field public M:Landroid/view/View;

.field public O:I

.field public Q:Landroid/graphics/drawable/BitmapDrawable;

.field public T:Z

.field public X:Landroid/view/View;

.field public Y:I

.field public Z:Landroid/widget/TextView;

.field public a:Landroid/view/View;

.field public b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

.field public b1:Lcom/auraudio/music/tools/LimitListViewLoadImageTool;

.field public c:Landroid/widget/ProgressBar;

.field public d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

.field public e:Landroid/view/View;

.field public f:Landroid/app/Activity;

.field public final g:I

.field public g1:LS7/c;

.field public h:Lcom/auraudio/music/sortlistview/SideBar;

.field public h1:Landroid/os/Handler;

.field public i:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public j:I

.field public k:I

.field public k0:Landroidx/recyclerview/widget/LinearLayoutManager;

.field public k1:Lcom/auraudio/music/tools/SafeBool;

.field public l:Landroid/widget/TextView;

.field public m:Landroid/widget/TextView;

.field public n:Landroid/widget/TextView;

.field public o:Landroid/widget/ImageView;

.field public p:Landroid/widget/ImageView;

.field public p1:Ljava/lang/Runnable;

.field public q:Landroid/widget/TextView;

.field public q1:LP6/g1;

.field public final r:Ljava/lang/String;

.field public final s:Ljava/lang/String;

.field public final t:Ljava/lang/String;

.field public final u:Ljava/lang/String;

.field public final v:Ljava/lang/String;

.field public w:Landroid/view/View;

.field public x:I

.field public y:Lcom/auraudio/music/ui/fragment/E0$n;

.field public z:Lcom/auraudio/music/ui/fragment/E0$l;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/L0;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x3ec

    .line 5
    .line 6
    iput v0, p0, Lcom/auraudio/music/ui/fragment/E0;->g:I

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput v0, p0, Lcom/auraudio/music/ui/fragment/E0;->j:I

    .line 10
    .line 11
    iput v0, p0, Lcom/auraudio/music/ui/fragment/E0;->k:I

    .line 12
    .line 13
    const-string v1, "com.auraudio.music.remove.sdcard.data"

    .line 14
    .line 15
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->r:Ljava/lang/String;

    .line 16
    .line 17
    const-string v1, "remove_sdcard_file"

    .line 18
    .line 19
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->s:Ljava/lang/String;

    .line 20
    .line 21
    const-string v1, "com.auraudio.music.delete.db"

    .line 22
    .line 23
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->t:Ljava/lang/String;

    .line 24
    .line 25
    const-string v1, "com.auraudio.music.update.sdcard.data"

    .line 26
    .line 27
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->u:Ljava/lang/String;

    .line 28
    .line 29
    const-string v1, "updata_sdcard_file"

    .line 30
    .line 31
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->v:Ljava/lang/String;

    .line 32
    .line 33
    iput v0, p0, Lcom/auraudio/music/ui/fragment/E0;->x:I

    .line 34
    .line 35
    const/4 v1, -0x1

    .line 36
    iput v1, p0, Lcom/auraudio/music/ui/fragment/E0;->O:I

    .line 37
    .line 38
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/E0;->T:Z

    .line 39
    .line 40
    new-instance v1, Lcom/auraudio/music/ui/fragment/E0$k;

    .line 41
    .line 42
    const/4 v2, 0x0

    .line 43
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/ui/fragment/E0$k;-><init>(Lcom/auraudio/music/ui/fragment/E0;Lcom/auraudio/music/ui/fragment/E0$b;)V

    .line 44
    .line 45
    .line 46
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->h1:Landroid/os/Handler;

    .line 47
    .line 48
    new-instance v1, Lcom/auraudio/music/tools/SafeBool;

    .line 49
    .line 50
    invoke-direct {v1, v0}, Lcom/auraudio/music/tools/SafeBool;-><init>(Z)V

    .line 51
    .line 52
    .line 53
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->k1:Lcom/auraudio/music/tools/SafeBool;

    .line 54
    .line 55
    return-void
.end method

.method public static synthetic A1(Lcom/auraudio/music/ui/fragment/E0;II)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/fragment/E0;->I2(II)Z

    move-result p0

    return p0
.end method

.method public static synthetic B1(Lcom/auraudio/music/ui/fragment/E0;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/fragment/E0;->G2(Landroid/view/View;I)V

    return-void
.end method

.method public static synthetic C1(Lcom/auraudio/music/ui/fragment/E0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/E0;->w2()V

    return-void
.end method

.method public static synthetic C2(Landroid/graphics/Bitmap;LX7/a;LT7/f;)V
    .locals 2

    .line 1
    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v1, "tag-n debug 3-28 fragment bitmap == null"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v1, 0x0

    .line 18
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p2, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-interface {p1, p0}, LX7/a;->e(Landroid/graphics/Bitmap;)Z

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public static synthetic E1(Lcom/auraudio/music/ui/fragment/E0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/E0;->N2()V

    return-void
.end method

.method public static synthetic F1(Landroid/graphics/Bitmap;LX7/a;LT7/f;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/ui/fragment/E0;->C2(Landroid/graphics/Bitmap;LX7/a;LT7/f;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic G1(Lcom/auraudio/music/ui/fragment/E0;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/E0;->E2(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic H1(Lcom/auraudio/music/ui/fragment/E0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/E0;->H2()V

    return-void
.end method

.method public static synthetic M1(Lcom/auraudio/music/ui/fragment/E0;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/fragment/E0;->F2(Landroid/view/View;I)V

    return-void
.end method

.method public static synthetic N1(Lcom/auraudio/music/ui/fragment/E0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/E0;->B2()V

    return-void
.end method

.method public static synthetic O1(Lcom/auraudio/music/ui/fragment/E0;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/E0;->A2(I)V

    return-void
.end method

.method public static synthetic P1(Lcom/auraudio/music/ui/fragment/E0;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/E0;->L2(I)V

    return-void
.end method

.method public static synthetic Q1(Lcom/auraudio/music/ui/fragment/E0;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/E0;->K2(I)V

    return-void
.end method

.method private R2()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->k1:Lcom/auraudio/music/tools/SafeBool;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SafeBool;->get()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->C:Lt5/h;

    .line 11
    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    invoke-interface {v0}, Lt5/h;->isHibyLinkLoadSongs()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->i:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-gtz v0, :cond_2

    .line 29
    .line 30
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const v1, 0x7f13035a

    .line 35
    .line 36
    .line 37
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->k1:Lcom/auraudio/music/tools/SafeBool;

    .line 42
    .line 43
    const/4 v1, 0x1

    .line 44
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/SafeBool;->set(Z)V

    .line 45
    .line 46
    .line 47
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getInstance()Lcom/auraudio/music/dingfang/libdownload/core/Core;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getExecutorSupplier()Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-interface {v0}, Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;->forBackgroundTasks()Ljava/util/concurrent/Executor;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    new-instance v1, Lcom/auraudio/music/ui/fragment/f0;

    .line 60
    .line 61
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/f0;-><init>(Lcom/auraudio/music/ui/fragment/E0;)V

    .line 62
    .line 63
    .line 64
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public static synthetic S1(Lcom/auraudio/music/ui/fragment/E0;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/E0;->J2(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic T1(Lcom/auraudio/music/ui/fragment/E0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/E0;->O2()V

    return-void
.end method

.method public static synthetic U1(Lcom/auraudio/music/ui/fragment/E0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/E0;->M2()V

    return-void
.end method

.method public static synthetic V1(Lcom/auraudio/music/ui/fragment/E0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/E0;->T2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic W1(Lcom/auraudio/music/ui/fragment/E0;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/ui/fragment/E0;->T:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic X1(Lcom/auraudio/music/ui/fragment/E0;III)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/ui/fragment/E0;->Q2(III)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic Z1(Lcom/auraudio/music/ui/fragment/E0;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/E0;->i:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic a2(Lcom/auraudio/music/ui/fragment/E0;Ljava/lang/Runnable;)Ljava/lang/Runnable;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/E0;->p1:Ljava/lang/Runnable;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic b2(Lcom/auraudio/music/ui/fragment/E0;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/E0;->S2(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c2(Lcom/auraudio/music/ui/fragment/E0;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/E0;->U2(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e2(Lcom/auraudio/music/ui/fragment/E0;)Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/E0;->e:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic f2(Lcom/auraudio/music/ui/fragment/E0;)Lt5/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/E0;->C:Lt5/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic g2(Lcom/auraudio/music/ui/fragment/E0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/E0;->n2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic h2(Lcom/auraudio/music/ui/fragment/E0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/E0;->m2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic i2(Lcom/auraudio/music/ui/fragment/E0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/E0;->R2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic j2(Lcom/auraudio/music/ui/fragment/E0;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/E0;->h1:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic k2(Lcom/auraudio/music/ui/fragment/E0;)Lcom/auraudio/music/tools/SafeBool;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/E0;->k1:Lcom/auraudio/music/tools/SafeBool;

    .line 2
    .line 3
    return-object p0
.end method

.method private r2()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->o:Landroid/widget/ImageView;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/ui/fragment/E0$d;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/E0$d;-><init>(Lcom/auraudio/music/ui/fragment/E0;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->Z:Landroid/widget/TextView;

    .line 12
    .line 13
    new-instance v1, Lcom/auraudio/music/ui/fragment/E0$e;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/E0$e;-><init>(Lcom/auraudio/music/ui/fragment/E0;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->p:Landroid/widget/ImageView;

    .line 22
    .line 23
    new-instance v1, Lcom/auraudio/music/ui/fragment/E0$f;

    .line 24
    .line 25
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/E0$f;-><init>(Lcom/auraudio/music/ui/fragment/E0;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->E:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 32
    .line 33
    new-instance v1, Lcom/auraudio/music/ui/fragment/E0$g;

    .line 34
    .line 35
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/E0$g;-><init>(Lcom/auraudio/music/ui/fragment/E0;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method private v2()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/widget/CommonLinearLayoutManager;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->f:Landroid/app/Activity;

    .line 8
    .line 9
    invoke-direct {v0, v1}, Lcom/auraudio/music/widget/CommonLinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->k0:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 27
    .line 28
    new-instance v1, Lcom/auraudio/music/ui/fragment/l0;

    .line 29
    .line 30
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/l0;-><init>(Lcom/auraudio/music/ui/fragment/E0;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->setOnOptionClickListener(Landroid/view/View$OnClickListener;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/E0;->p2()V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 40
    .line 41
    new-instance v1, Lcom/auraudio/music/ui/fragment/m0;

    .line 42
    .line 43
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/m0;-><init>(Lcom/auraudio/music/ui/fragment/E0;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->setOnItemClickListener(Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter$OnRecyclerItemClickListener;)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 50
    .line 51
    new-instance v1, Lcom/auraudio/music/ui/fragment/n0;

    .line 52
    .line 53
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/n0;-><init>(Lcom/auraudio/music/ui/fragment/E0;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->setOnItemLongClickListener(Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter$OnRecyclerViewItemLongClickListener;)V

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->b1:Lcom/auraudio/music/tools/LimitListViewLoadImageTool;

    .line 60
    .line 61
    if-nez v0, :cond_0

    .line 62
    .line 63
    new-instance v0, Lcom/auraudio/music/tools/LimitListViewLoadImageTool;

    .line 64
    .line 65
    invoke-direct {v0}, Lcom/auraudio/music/tools/LimitListViewLoadImageTool;-><init>()V

    .line 66
    .line 67
    .line 68
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->b1:Lcom/auraudio/music/tools/LimitListViewLoadImageTool;

    .line 69
    .line 70
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-eqz v0, :cond_1

    .line 79
    .line 80
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->b1:Lcom/auraudio/music/tools/LimitListViewLoadImageTool;

    .line 81
    .line 82
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->H:Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;

    .line 83
    .line 84
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/tools/LimitListViewLoadImageTool;->limit(Landroid/widget/AbsListView;Landroid/content/Context;)V

    .line 89
    .line 90
    .line 91
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->b1:Lcom/auraudio/music/tools/LimitListViewLoadImageTool;

    .line 92
    .line 93
    new-instance v1, Lcom/auraudio/music/ui/fragment/E0$i;

    .line 94
    .line 95
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/E0$i;-><init>(Lcom/auraudio/music/ui/fragment/E0;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/LimitListViewLoadImageTool;->addOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V

    .line 99
    .line 100
    .line 101
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 102
    .line 103
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->E:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 104
    .line 105
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/PlayPositioningView;->getRecyclerScrollListener()Landroidx/recyclerview/widget/RecyclerView$t;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    .line 110
    .line 111
    .line 112
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 113
    .line 114
    new-instance v1, Lcom/auraudio/music/ui/fragment/E0$j;

    .line 115
    .line 116
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/E0$j;-><init>(Lcom/auraudio/music/ui/fragment/E0;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->addOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    .line 120
    .line 121
    .line 122
    :cond_2
    return-void
.end method

.method private x(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->q:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const v2, 0x7f1306e6

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const/4 v2, 0x1

    .line 19
    new-array v2, v2, [Ljava/lang/Object;

    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    aput-object p1, v2, v3

    .line 23
    .line 24
    invoke-static {v1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public static synthetic y1(Lcom/auraudio/music/ui/fragment/E0;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/E0;->z2(I)V

    return-void
.end method

.method public static synthetic z1(Lcom/auraudio/music/ui/fragment/E0;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/E0;->P2(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    return-void
.end method


# virtual methods
.method public A()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->C:Lt5/h;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/p;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/E0;->T2()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final synthetic A2(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setSelection(I)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->k0:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 17
    .line 18
    invoke-virtual {v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->findLastVisibleItemPosition()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/E0;->k0:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 23
    .line 24
    invoke-virtual {v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->findFirstVisibleItemPosition()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    sub-int/2addr v1, v2

    .line 29
    add-int/2addr p1, v1

    .line 30
    add-int/lit8 p1, p1, -0x1

    .line 31
    .line 32
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->smoothScrollToPosition(I)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->H:Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;

    .line 37
    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_1

    .line 45
    .line 46
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->H:Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;

    .line 47
    .line 48
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;->setSelection(I)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->H:Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;

    .line 52
    .line 53
    invoke-virtual {v0}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/E0;->H:Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;

    .line 58
    .line 59
    invoke-virtual {v2}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    sub-int/2addr v1, v2

    .line 64
    add-int/2addr p1, v1

    .line 65
    invoke-virtual {v0, p1}, Landroid/widget/AbsListView;->smoothScrollToPosition(I)V

    .line 66
    .line 67
    .line 68
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 69
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/E0;->W2(Z)V

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public final synthetic B2()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/E0;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->C:Lt5/h;

    .line 12
    .line 13
    invoke-interface {v0}, Lt5/p;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->i:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/BatchModeTool;->resetBatchSelected(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public D()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->e:Landroid/view/View;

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
    return-void
.end method

.method public final synthetic D2([ZLandroid/view/View;)V
    .locals 3

    .line 1
    const/4 p2, 0x0

    .line 2
    aget-boolean v0, p1, p2

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getItemCount()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x1

    .line 15
    sub-int/2addr v1, v2

    .line 16
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    .line 17
    .line 18
    .line 19
    aput-boolean v2, p1, p2

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 23
    .line 24
    invoke-virtual {v0, p2}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    .line 25
    .line 26
    .line 27
    aput-boolean p2, p1, p2

    .line 28
    .line 29
    :goto_0
    return-void
.end method

.method public final synthetic E2(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->C:Lt5/h;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Ljava/lang/Integer;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-interface {v0, p1, v1}, Lt5/p;->onClickOptionButton(Landroid/view/View;I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public F0(ILcom/auraudio/music/smartplayer/meta/playlist/Playlist;Z)I
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 p1, -0x1

    return p1
.end method

.method public final synthetic F2(Landroid/view/View;I)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->C:Lt5/h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    int-to-long v4, p2

    .line 7
    move-object v2, p1

    .line 8
    move v3, p2

    .line 9
    invoke-interface/range {v0 .. v5}, Lt5/p;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final synthetic G2(Landroid/view/View;I)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    check-cast p2, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->C:Lt5/h;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    int-to-long v4, v3

    .line 17
    move-object v2, p1

    .line 18
    invoke-interface/range {v0 .. v5}, Lt5/p;->onItemLongClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public H0()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final synthetic H2()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/E0;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->C:Lt5/h;

    .line 12
    .line 13
    invoke-interface {v0}, Lt5/p;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->i:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/BatchModeTool;->resetBatchSelected(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public final synthetic I2(II)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->C:Lt5/h;

    .line 2
    .line 3
    check-cast v0, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->setStartPage(I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->C:Lt5/h;

    .line 9
    .line 10
    check-cast v0, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 11
    .line 12
    invoke-virtual {v0, p2}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->setPageSize(I)V

    .line 13
    .line 14
    .line 15
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/E0;->C:Lt5/h;

    .line 16
    .line 17
    check-cast p2, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->i:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->clearAudioItems()V

    .line 24
    .line 25
    .line 26
    :cond_0
    invoke-virtual {p2}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->getStartPage()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    invoke-virtual {p2}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->getPageSize()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    invoke-virtual {p2, v0, v1}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->loadAudios(II)V

    .line 35
    .line 36
    .line 37
    new-instance p2, Lcom/auraudio/music/ui/fragment/p0;

    .line 38
    .line 39
    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/fragment/p0;-><init>(Lcom/auraudio/music/ui/fragment/E0;)V

    .line 40
    .line 41
    .line 42
    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/E0;->p1:Ljava/lang/Runnable;

    .line 43
    .line 44
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->clearPlaylistTaskCache()V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/E0;->U2(I)V

    .line 52
    .line 53
    .line 54
    const/4 p1, 0x1

    .line 55
    return p1
.end method

.method public final synthetic J2(Landroid/view/View;)V
    .locals 8

    .line 1
    const/4 p1, 0x1

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->C:Lt5/h;

    .line 3
    .line 4
    instance-of v1, v0, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    check-cast v0, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->getStartPage()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->getPageSize()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    move v6, v0

    .line 19
    move v5, v1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/16 v0, 0x3c

    .line 22
    .line 23
    const/4 v5, 0x1

    .line 24
    const/16 v6, 0x3c

    .line 25
    .line 26
    :goto_0
    const v0, 0x7f130367

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getCountOfAudioItems()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    const/4 v3, 0x2

    .line 50
    new-array v3, v3, [Ljava/lang/Object;

    .line 51
    .line 52
    const/4 v4, 0x0

    .line 53
    aput-object v1, v3, v4

    .line 54
    .line 55
    aput-object v2, v3, p1

    .line 56
    .line 57
    invoke-static {v0, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getCountOfAudioItems()I

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    new-instance v7, Lcom/auraudio/music/ui/fragment/r0;

    .line 74
    .line 75
    invoke-direct {v7, p0}, Lcom/auraudio/music/ui/fragment/r0;-><init>(Lcom/auraudio/music/ui/fragment/E0;)V

    .line 76
    .line 77
    .line 78
    move-object v1, p0

    .line 79
    invoke-virtual/range {v1 .. v7}, Lcom/auraudio/music/ui/fragment/E0;->Z2(Landroid/app/Activity;Ljava/lang/String;IIILP6/g1$c;)V

    .line 80
    .line 81
    .line 82
    return-void
.end method

.method public final synthetic K2(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/E0;->S2(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic L2(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/E0;->S2(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic M2()V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0x3e8

    .line 3
    .line 4
    const-string v2, ""

    .line 5
    .line 6
    invoke-virtual {p0, v2, v0, v1}, Lcom/auraudio/music/ui/fragment/L0;->delayShowLoadingDialog(Ljava/lang/String;ZI)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final synthetic N2()V
    .locals 8

    .line 1
    new-instance v0, Lcom/auraudio/music/ui/fragment/t0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/t0;-><init>(Lcom/auraudio/music/ui/fragment/E0;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    const/4 v1, -0x1

    .line 11
    :try_start_0
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/E0;->k0:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 12
    .line 13
    invoke-virtual {v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->findFirstVisibleItemPosition()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/E0;->k0:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 18
    .line 19
    invoke-virtual {v3}, Landroidx/recyclerview/widget/LinearLayoutManager;->findLastVisibleItemPosition()I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    if-eqz v4, :cond_3

    .line 32
    .line 33
    iget-object v5, p0, Lcom/auraudio/music/ui/fragment/E0;->i:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 34
    .line 35
    if-eqz v5, :cond_3

    .line 36
    .line 37
    if-eq v2, v1, :cond_3

    .line 38
    .line 39
    if-eq v3, v1, :cond_3

    .line 40
    .line 41
    move v5, v2

    .line 42
    :goto_0
    if-gt v5, v3, :cond_3

    .line 43
    .line 44
    iget-object v6, p0, Lcom/auraudio/music/ui/fragment/E0;->i:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 45
    .line 46
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 47
    .line 48
    .line 49
    move-result v6

    .line 50
    if-ge v5, v6, :cond_3

    .line 51
    .line 52
    iget-object v6, p0, Lcom/auraudio/music/ui/fragment/E0;->i:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 53
    .line 54
    invoke-virtual {v6, v5}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    instance-of v7, v6, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 59
    .line 60
    if-eqz v7, :cond_2

    .line 61
    .line 62
    check-cast v6, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 63
    .line 64
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v7

    .line 72
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v6

    .line 76
    if-eqz v6, :cond_2

    .line 77
    .line 78
    sub-int/2addr v3, v2

    .line 79
    div-int/lit8 v3, v3, 0x2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 80
    .line 81
    add-int/2addr v2, v3

    .line 82
    if-le v5, v2, :cond_0

    .line 83
    .line 84
    sub-int v2, v5, v3

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_0
    move v2, v5

    .line 88
    :goto_1
    if-gez v2, :cond_1

    .line 89
    .line 90
    const/4 v2, 0x0

    .line 91
    :cond_1
    :try_start_1
    new-instance v3, Ljava/lang/StringBuilder;

    .line 92
    .line 93
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 94
    .line 95
    .line 96
    const-string v4, "############ moveToPlaySelection found in visible range: "

    .line 97
    .line 98
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 109
    .line 110
    .line 111
    goto :goto_3

    .line 112
    :catch_0
    move-exception v3

    .line 113
    goto :goto_2

    .line 114
    :catch_1
    move-exception v3

    .line 115
    const/4 v2, -0x1

    .line 116
    goto :goto_2

    .line 117
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_3
    const/4 v2, -0x1

    .line 121
    goto :goto_3

    .line 122
    :goto_2
    invoke-virtual {v3}, Ljava/lang/Throwable;->printStackTrace()V

    .line 123
    .line 124
    .line 125
    :goto_3
    if-eq v2, v1, :cond_4

    .line 126
    .line 127
    new-instance v1, Lcom/auraudio/music/ui/fragment/u0;

    .line 128
    .line 129
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/ui/fragment/u0;-><init>(Lcom/auraudio/music/ui/fragment/E0;I)V

    .line 130
    .line 131
    .line 132
    invoke-static {v1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 133
    .line 134
    .line 135
    new-instance v1, Lcom/auraudio/music/ui/fragment/v0;

    .line 136
    .line 137
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/v0;-><init>(Lcom/auraudio/music/ui/fragment/E0;)V

    .line 138
    .line 139
    .line 140
    invoke-static {v1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 141
    .line 142
    .line 143
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->k1:Lcom/auraudio/music/tools/SafeBool;

    .line 144
    .line 145
    invoke-virtual {v1, v0}, Lcom/auraudio/music/tools/SafeBool;->set(Z)V

    .line 146
    .line 147
    .line 148
    return-void

    .line 149
    :cond_4
    const-string v1, "############ moveToPlaySelection ########### search... "

    .line 150
    .line 151
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    invoke-static {}, Lcom/auraudio/music/smartplayer/Config;->isSlidingWindowEnabled()Z

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    if-nez v1, :cond_5

    .line 159
    .line 160
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->C:Lt5/h;

    .line 161
    .line 162
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/E0;->k0:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 163
    .line 164
    invoke-virtual {v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->findFirstVisibleItemPosition()I

    .line 165
    .line 166
    .line 167
    move-result v2

    .line 168
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/E0;->k0:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 169
    .line 170
    invoke-virtual {v3}, Landroidx/recyclerview/widget/LinearLayoutManager;->findLastVisibleItemPosition()I

    .line 171
    .line 172
    .line 173
    move-result v3

    .line 174
    sget-object v4, Lcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;->RecyclerView:Lcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;

    .line 175
    .line 176
    invoke-interface {v1, v2, v3, v4}, Lt5/h;->moveToPlaySelection(IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I

    .line 177
    .line 178
    .line 179
    move-result v1

    .line 180
    new-instance v2, Lcom/auraudio/music/ui/fragment/v0;

    .line 181
    .line 182
    invoke-direct {v2, p0}, Lcom/auraudio/music/ui/fragment/v0;-><init>(Lcom/auraudio/music/ui/fragment/E0;)V

    .line 183
    .line 184
    .line 185
    invoke-static {v2}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 186
    .line 187
    .line 188
    if-ltz v1, :cond_5

    .line 189
    .line 190
    new-instance v2, Lcom/auraudio/music/ui/fragment/w0;

    .line 191
    .line 192
    invoke-direct {v2, p0, v1}, Lcom/auraudio/music/ui/fragment/w0;-><init>(Lcom/auraudio/music/ui/fragment/E0;I)V

    .line 193
    .line 194
    .line 195
    invoke-static {v2}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 196
    .line 197
    .line 198
    new-instance v2, Ljava/lang/StringBuilder;

    .line 199
    .line 200
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 201
    .line 202
    .line 203
    const-string v3, "############ moveToPlaySelection ########### selection = "

    .line 204
    .line 205
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->k1:Lcom/auraudio/music/tools/SafeBool;

    .line 219
    .line 220
    invoke-virtual {v1, v0}, Lcom/auraudio/music/tools/SafeBool;->set(Z)V

    .line 221
    .line 222
    .line 223
    return-void

    .line 224
    :cond_5
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    .line 225
    .line 226
    .line 227
    move-result-object v1

    .line 228
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getCountOfAudioItems()I

    .line 229
    .line 230
    .line 231
    move-result v1

    .line 232
    const/16 v2, 0xbb8

    .line 233
    .line 234
    div-int/2addr v1, v2

    .line 235
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    .line 236
    .line 237
    .line 238
    move-result-object v3

    .line 239
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getCountOfAudioItems()I

    .line 240
    .line 241
    .line 242
    move-result v3

    .line 243
    rem-int/2addr v3, v2

    .line 244
    const/4 v4, 0x1

    .line 245
    if-eqz v3, :cond_6

    .line 246
    .line 247
    const/4 v0, 0x1

    .line 248
    :cond_6
    add-int/2addr v1, v0

    .line 249
    new-instance v0, Lcom/auraudio/music/ui/fragment/g0;

    .line 250
    .line 251
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/g0;-><init>(Lcom/auraudio/music/ui/fragment/E0;)V

    .line 252
    .line 253
    .line 254
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 255
    .line 256
    .line 257
    invoke-virtual {p0, v4, v1, v2}, Lcom/auraudio/music/ui/fragment/E0;->Q2(III)V

    .line 258
    .line 259
    .line 260
    return-void
.end method

.method public final synthetic O2()V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0x3e8

    .line 3
    .line 4
    const-string v2, ""

    .line 5
    .line 6
    invoke-virtual {p0, v2, v0, v1}, Lcom/auraudio/music/ui/fragment/L0;->delayShowLoadingDialog(Ljava/lang/String;ZI)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final synthetic P2(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/E0;->i:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->realSize()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-direct {p0, v0}, Lcom/auraudio/music/ui/fragment/E0;->x(I)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->setMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->f:Landroid/app/Activity;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->I:Lcom/auraudio/music/ui/adapters3/b;

    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters3/b;->setmMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public final Q2(III)V
    .locals 8

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    if-le p1, p2, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p1, p3}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getAudios(II)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v7, Lcom/auraudio/music/ui/fragment/E0$a;

    .line 15
    .line 16
    move-object v1, v7

    .line 17
    move-object v2, p0

    .line 18
    move-object v3, v0

    .line 19
    move v4, p1

    .line 20
    move v5, p2

    .line 21
    move v6, p3

    .line 22
    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/ui/fragment/E0$a;-><init>(Lcom/auraudio/music/ui/fragment/E0;Lcom/auraudio/music/smartplayer/medialist/MediaList;III)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v7}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    :goto_0
    return-void
.end method

.method public final S2(I)V
    .locals 5

    .line 1
    if-gez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getItemCount()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x1

    .line 11
    if-lt p1, v0, :cond_1

    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getItemCount()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    sub-int/2addr p1, v1

    .line 20
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v2, "find_play_music_mode"

    .line 25
    .line 26
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/E0;->f:Landroid/app/Activity;

    .line 27
    .line 28
    const/4 v4, 0x2

    .line 29
    invoke-virtual {v0, v2, v3, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-ne v1, v0, :cond_2

    .line 34
    .line 35
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/E0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 36
    .line 37
    invoke-virtual {v2, p1}, Landroidx/recyclerview/widget/RecyclerView;->smoothScrollToPosition(I)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    if-ne v4, v0, :cond_3

    .line 42
    .line 43
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/E0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 44
    .line 45
    invoke-virtual {v2, p1}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_3
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/E0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 50
    .line 51
    invoke-virtual {v2, p1}, Landroidx/recyclerview/widget/RecyclerView;->smoothScrollToPosition(I)V

    .line 52
    .line 53
    .line 54
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-static {v2}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    if-eqz v2, :cond_6

    .line 63
    .line 64
    if-ne v1, v0, :cond_4

    .line 65
    .line 66
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->H:Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;

    .line 67
    .line 68
    invoke-virtual {v0, p1, p1}, Landroid/widget/AbsListView;->smoothScrollToPosition(II)V

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_4
    if-ne v4, v0, :cond_5

    .line 73
    .line 74
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->H:Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;

    .line 75
    .line 76
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;->setSelection(I)V

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->H:Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;

    .line 81
    .line 82
    invoke-virtual {v0, p1, p1}, Landroid/widget/AbsListView;->smoothScrollToPosition(II)V

    .line 83
    .line 84
    .line 85
    :cond_6
    :goto_1
    return-void
.end method

.method public final T2()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->I:Lcom/auraudio/music/ui/adapters3/b;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final U2(I)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->a:Landroid/view/View;

    .line 3
    .line 4
    if-nez v1, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    const v2, 0x7f0a08ff

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Landroid/widget/TextView;

    .line 15
    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    invoke-static {}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->isPagingDisabled()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-nez v2, :cond_3

    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-nez v2, :cond_3

    .line 34
    .line 35
    invoke-static {}, Lcom/auraudio/music/smartplayer/Config;->isSlidingWindowEnabled()Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_2

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 43
    .line 44
    .line 45
    const v2, 0x7f130366

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v2}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getCountOfAudioItems()I

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    const/4 v4, 0x2

    .line 69
    new-array v4, v4, [Ljava/lang/Object;

    .line 70
    .line 71
    aput-object v3, v4, v0

    .line 72
    .line 73
    const/4 v0, 0x1

    .line 74
    aput-object p1, v4, v0

    .line 75
    .line 76
    invoke-static {v2, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :cond_3
    :goto_0
    const/16 p1, 0x8

    .line 85
    .line 86
    invoke-virtual {v1, p1}, Landroid/view/View;->setVisibility(I)V

    .line 87
    .line 88
    .line 89
    return-void
.end method

.method public V2()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->removePlayStateListener()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->I:Lcom/auraudio/music/ui/adapters3/b;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;->removePlayStateListener()V

    .line 13
    .line 14
    .line 15
    :cond_1
    return-void
.end method

.method public W2(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/fragment/E0;->T:Z

    .line 2
    .line 3
    return-void
.end method

.method public X(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyItemChanged(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public X2()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/E0;->w2()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/Config;->isSlidingWindowEnabled()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->setSlidingWindowMode(Z)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public Y2(Landroid/widget/AbsListView;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->i:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    iput v0, p0, Lcom/auraudio/music/ui/fragment/E0;->j:I

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget v1, p0, Lcom/auraudio/music/ui/fragment/E0;->j:I

    .line 17
    .line 18
    sub-int/2addr v0, v1

    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v2}, Landroid/view/View;->getTop()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    iput v2, p0, Lcom/auraudio/music/ui/fragment/E0;->k:I

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    iput v1, p0, Lcom/auraudio/music/ui/fragment/E0;->k:I

    .line 38
    .line 39
    :goto_0
    add-int/lit8 v2, v0, 0x1

    .line 40
    .line 41
    if-ge v1, v2, :cond_3

    .line 42
    .line 43
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    const v3, 0x7f0a04b4

    .line 48
    .line 49
    .line 50
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    check-cast v2, Landroid/widget/ImageView;

    .line 55
    .line 56
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/E0;->i:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 57
    .line 58
    iget v4, p0, Lcom/auraudio/music/ui/fragment/E0;->j:I

    .line 59
    .line 60
    add-int/2addr v4, v1

    .line 61
    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 66
    .line 67
    if-nez v3, :cond_2

    .line 68
    .line 69
    new-instance v2, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 72
    .line 73
    .line 74
    const-string v3, "audioInfo is null ,position is # "

    .line 75
    .line 76
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    const-string v3, " # for show cover"

    .line 83
    .line 84
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    const-string v3, "AllSongPlaylistFragment"

    .line 92
    .line 93
    invoke-static {v3, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 94
    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_2
    sget-object v4, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 98
    .line 99
    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    check-cast v3, Ljava/lang/String;

    .line 104
    .line 105
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    new-instance v5, Ljava/lang/StringBuilder;

    .line 110
    .line 111
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 112
    .line 113
    .line 114
    const-string v6, "audio-meta-file://"

    .line 115
    .line 116
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/E0;->q2()LS7/c;

    .line 127
    .line 128
    .line 129
    move-result-object v5

    .line 130
    invoke-virtual {v4, v3, v2, v5}, LS7/e;->s(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;)V

    .line 131
    .line 132
    .line 133
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 134
    .line 135
    goto :goto_0

    .line 136
    :cond_3
    return-void
.end method

.method public final Z2(Landroid/app/Activity;Ljava/lang/String;IIILP6/g1$c;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->q1:LP6/g1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LP6/g1;->j()LP6/A;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, LP6/A;->dismiss()V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->q1:LP6/g1;

    .line 14
    .line 15
    :cond_0
    new-instance v0, LP6/g1;

    .line 16
    .line 17
    invoke-direct {v0, p1, p2}, LP6/g1;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->q1:LP6/g1;

    .line 21
    .line 22
    invoke-virtual {v0, p4, p5, p3, p6}, LP6/g1;->q(IIILP6/g1$c;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public a3(Landroid/graphics/Bitmap;Z)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0;->K:Landroid/view/View;

    .line 2
    .line 3
    if-eqz p1, :cond_3

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    const/16 v0, 0x8

    .line 7
    .line 8
    if-eqz p2, :cond_1

    .line 9
    .line 10
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/E0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 11
    .line 12
    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 13
    .line 14
    .line 15
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/E0;->H:Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;

    .line 16
    .line 17
    if-eqz p2, :cond_0

    .line 18
    .line 19
    invoke-virtual {p2, p1}, Landroid/view/View;->setVisibility(I)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0;->I:Lcom/auraudio/music/ui/adapters3/b;

    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 25
    .line 26
    .line 27
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0;->M:Landroid/view/View;

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 30
    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_3

    .line 41
    .line 42
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/E0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 51
    .line 52
    invoke-virtual {p2, p1}, Landroid/view/View;->setVisibility(I)V

    .line 53
    .line 54
    .line 55
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/E0;->H:Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;

    .line 56
    .line 57
    if-eqz p2, :cond_2

    .line 58
    .line 59
    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 60
    .line 61
    .line 62
    :cond_2
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/E0;->M:Landroid/view/View;

    .line 63
    .line 64
    invoke-virtual {p2, p1}, Landroid/view/View;->setVisibility(I)V

    .line 65
    .line 66
    .line 67
    :cond_3
    :goto_0
    return-void
.end method

.method public b(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->Z:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public e1(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setSelection(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->C:Lt5/h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/p;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return-object v0
.end method

.method public i(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->X:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public j()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/fragment/E0;->Y:I

    .line 2
    .line 3
    return v0
.end method

.method public l2(Landroid/content/Context;I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/E0;->T2()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public lazyFetchData()V
    .locals 1

    .line 1
    invoke-super {p0}, LM6/y;->lazyFetchData()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->C:Lt5/h;

    .line 5
    .line 6
    invoke-interface {v0}, Lt5/p;->updateDatas()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final m2()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->C:Lt5/h;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/E0;->W2(Z)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->C:Lt5/h;

    .line 12
    .line 13
    check-cast v1, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 14
    .line 15
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/E0;->i:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 16
    .line 17
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->realSize()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    sub-int/2addr v2, v0

    .line 22
    invoke-virtual {v1}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->getCurrentMaxPage()I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    add-int/2addr v3, v0

    .line 27
    invoke-virtual {v1}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->getPageSize()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    invoke-virtual {v1, v3, v0}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->loadAudios(II)V

    .line 32
    .line 33
    .line 34
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->clearPlaylistTaskCache()V

    .line 39
    .line 40
    .line 41
    new-instance v0, Lcom/auraudio/music/ui/fragment/j0;

    .line 42
    .line 43
    invoke-direct {v0, p0, v2}, Lcom/auraudio/music/ui/fragment/j0;-><init>(Lcom/auraudio/music/ui/fragment/E0;I)V

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->p1:Ljava/lang/Runnable;

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    invoke-interface {v0}, Lt5/p;->updateDatas()V

    .line 50
    .line 51
    .line 52
    :goto_0
    return-void
.end method

.method public final n2()V
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->C:Lt5/h;

    .line 3
    .line 4
    instance-of v2, v1, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 5
    .line 6
    if-eqz v2, :cond_2

    .line 7
    .line 8
    check-cast v1, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->getCurrentMinPage()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-gt v2, v0, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/E0;->W2(Z)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->getCurrentMinPage()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    sub-int/2addr v2, v0

    .line 25
    invoke-virtual {v1}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->getPageSize()I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    invoke-virtual {v1, v2, v3}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->loadAudios(II)V

    .line 30
    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->clearPlaylistTaskCache()V

    .line 37
    .line 38
    .line 39
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/E0;->a:Landroid/view/View;

    .line 40
    .line 41
    const v4, 0x7f0a08ff

    .line 42
    .line 43
    .line 44
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    check-cast v3, Landroid/widget/TextView;

    .line 49
    .line 50
    if-eqz v3, :cond_1

    .line 51
    .line 52
    const v4, 0x7f130366

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0, v4}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getCountOfAudioItems()I

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    const/4 v6, 0x2

    .line 76
    new-array v6, v6, [Ljava/lang/Object;

    .line 77
    .line 78
    const/4 v7, 0x0

    .line 79
    aput-object v5, v6, v7

    .line 80
    .line 81
    aput-object v2, v6, v0

    .line 82
    .line 83
    invoke-static {v4, v6}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 88
    .line 89
    .line 90
    :cond_1
    invoke-virtual {v1}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->getPageSize()I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    new-instance v1, Lcom/auraudio/music/ui/fragment/o0;

    .line 95
    .line 96
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/ui/fragment/o0;-><init>(Lcom/auraudio/music/ui/fragment/E0;I)V

    .line 97
    .line 98
    .line 99
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->p1:Ljava/lang/Runnable;

    .line 100
    .line 101
    :cond_2
    return-void
.end method

.method public o0()Lcom/auraudio/music/sortlistview/SideBar;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->h:Lcom/auraudio/music/sortlistview/SideBar;

    .line 2
    .line 3
    return-object v0
.end method

.method public final o2()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->C:Lt5/h;

    .line 2
    .line 3
    check-cast v0, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->i:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->clearAudioItems()V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->getCurrentMinPage()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->getPageSize()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->loadAudios(II)V

    .line 21
    .line 22
    .line 23
    new-instance v0, Lcom/auraudio/music/ui/fragment/h0;

    .line 24
    .line 25
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/h0;-><init>(Lcom/auraudio/music/ui/fragment/E0;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->p1:Ljava/lang/Runnable;

    .line 29
    .line 30
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->clearPlaylistTaskCache()V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public onAttach(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/ui/fragment/L0;->onAttach(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/E0;->f:Landroid/app/Activity;

    .line 5
    .line 6
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/fragment/E0;->O:I

    .line 2
    .line 3
    iget v1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    iput v1, p0, Lcom/auraudio/music/ui/fragment/E0;->O:I

    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->getInstance()Lcom/auraudio/music/tools/AudioOptionTool;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/tools/AudioOptionTool;->dismisSongInfoDialog()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/E0;->V2()V

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment/E0;->f:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {p3}, Lcom/auraudio/music/tools/Util;->checkIsUserLandScreenSmallLayout(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result p3

    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p3, :cond_0

    .line 9
    .line 10
    const p3, 0x7f0d0141

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/E0;->a:Landroid/view/View;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const p3, 0x7f0d013c

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/E0;->a:Landroid/view/View;

    .line 28
    .line 29
    :goto_0
    new-instance p1, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 30
    .line 31
    invoke-direct {p1}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/E0;->C:Lt5/h;

    .line 35
    .line 36
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0;->a:Landroid/view/View;

    .line 37
    .line 38
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/E0;->y2(Landroid/view/View;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0;->C:Lt5/h;

    .line 42
    .line 43
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    invoke-interface {p1, p0, p2}, Lt5/h;->getView(Lt5/h$a;Landroid/app/Activity;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/E0;->x2()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/E0;->u2()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/E0;->s2()V

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0;->a:Landroid/view/View;

    .line 60
    .line 61
    return-object p1
.end method

.method public onDestroy()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->C:Lt5/h;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/p;->onDestroy()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->y:Lcom/auraudio/music/ui/fragment/E0$n;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->f:Landroid/app/Activity;

    .line 12
    .line 13
    invoke-static {v0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/E0;->y:Lcom/auraudio/music/ui/fragment/E0$n;

    .line 18
    .line 19
    invoke-virtual {v0, v2}, LK0/a;->f(Landroid/content/BroadcastReceiver;)V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->y:Lcom/auraudio/music/ui/fragment/E0$n;

    .line 23
    .line 24
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->z:Lcom/auraudio/music/ui/fragment/E0$l;

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->f:Landroid/app/Activity;

    .line 29
    .line 30
    invoke-static {v0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/E0;->z:Lcom/auraudio/music/ui/fragment/E0$l;

    .line 35
    .line 36
    invoke-virtual {v0, v2}, LK0/a;->f(Landroid/content/BroadcastReceiver;)V

    .line 37
    .line 38
    .line 39
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->z:Lcom/auraudio/music/ui/fragment/E0$l;

    .line 40
    .line 41
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->D:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 42
    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->f:Landroid/app/Activity;

    .line 46
    .line 47
    invoke-static {v0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/E0;->D:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 52
    .line 53
    invoke-virtual {v0, v2}, LK0/a;->f(Landroid/content/BroadcastReceiver;)V

    .line 54
    .line 55
    .line 56
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->D:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 57
    .line 58
    :cond_2
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public onDestroyView()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->C:Lt5/h;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/h;->removeScanFileListener()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, LM6/y;->onDestroyView()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->C:Lt5/h;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lt5/p;->onHiddenChanged(Z)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onPause()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/E0;->V2()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Lcom/auraudio/music/ui/fragment/L0;->onPause()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onResume()V
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "onResume: "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "allsongFragment"

    .line 19
    .line 20
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 24
    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->addPlayStateListener()V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->f:Landroid/app/Activity;

    .line 31
    .line 32
    new-instance v1, Lcom/auraudio/music/ui/fragment/E0$b;

    .line 33
    .line 34
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/E0$b;-><init>(Lcom/auraudio/music/ui/fragment/E0;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 41
    .line 42
    new-instance v1, Lcom/auraudio/music/ui/fragment/E0$c;

    .line 43
    .line 44
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/E0$c;-><init>(Lcom/auraudio/music/ui/fragment/E0;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 48
    .line 49
    .line 50
    const/4 v0, 0x0

    .line 51
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/E0;->onHiddenChanged(Z)V

    .line 52
    .line 53
    .line 54
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 55
    .line 56
    invoke-virtual {v1}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getSections()[Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    if-eqz v1, :cond_1

    .line 61
    .line 62
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 63
    .line 64
    const/4 v2, 0x1

    .line 65
    invoke-virtual {v1, v2}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setFastScrollEnabled(Z)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 70
    .line 71
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setFastScrollEnabled(Z)V

    .line 72
    .line 73
    .line 74
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->I:Lcom/auraudio/music/ui/adapters3/b;

    .line 75
    .line 76
    if-eqz v1, :cond_2

    .line 77
    .line 78
    invoke-virtual {v1}, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;->addPlayStateListener()V

    .line 79
    .line 80
    .line 81
    :cond_2
    invoke-static {}, Lcom/auraudio/music/helpers/SortAllAudioHelper;->isSortedChanged()Z

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    if-eqz v1, :cond_3

    .line 86
    .line 87
    invoke-static {v0}, Lcom/auraudio/music/helpers/SortAllAudioHelper;->setSortedChanged(Z)V

    .line 88
    .line 89
    .line 90
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->C:Lt5/h;

    .line 91
    .line 92
    check-cast v0, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 93
    .line 94
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->clearMediaList()V

    .line 95
    .line 96
    .line 97
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->clearPlaylistTaskCache()V

    .line 102
    .line 103
    .line 104
    new-instance v0, Lcom/auraudio/music/ui/fragment/s0;

    .line 105
    .line 106
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/s0;-><init>(Lcom/auraudio/music/ui/fragment/E0;)V

    .line 107
    .line 108
    .line 109
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->p1:Ljava/lang/Runnable;

    .line 110
    .line 111
    :cond_3
    invoke-super {p0}, Lcom/auraudio/music/ui/fragment/L0;->onResume()V

    .line 112
    .line 113
    .line 114
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->Z:Landroid/widget/TextView;

    .line 115
    .line 116
    invoke-static {}, LR4/i;->j()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 121
    .line 122
    .line 123
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->C:Lt5/h;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/h;->onStart()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStart()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final p2()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->L:Lcom/auraudio/music/ui/fragment/E0$m;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/ui/fragment/E0$m;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/ui/fragment/E0$m;-><init>(Lcom/auraudio/music/ui/fragment/E0;Lcom/auraudio/music/ui/fragment/E0$b;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->L:Lcom/auraudio/music/ui/fragment/E0$m;

    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public q2()LS7/c;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->g1:LS7/c;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LS7/c$b;

    .line 6
    .line 7
    invoke-direct {v0}, LS7/c$b;-><init>()V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-virtual {v0, v1}, LS7/c$b;->y(Z)LS7/c$b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v1, LT7/d;->e:LT7/d;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, LS7/c$b;->J(LT7/d;)LS7/c$b;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, LS7/c$b;->v(Landroid/graphics/Bitmap$Config;)LS7/c$b;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    new-instance v1, Lcom/auraudio/music/ui/fragment/k0;

    .line 28
    .line 29
    invoke-direct {v1}, Lcom/auraudio/music/ui/fragment/k0;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, LS7/c$b;->G(LW7/a;)LS7/c$b;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, LS7/c$b;->w()LS7/c;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->g1:LS7/c;

    .line 41
    .line 42
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->g1:LS7/c;

    .line 43
    .line 44
    return-object v0
.end method

.method public r(Landroid/widget/CheckBox;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    xor-int/lit8 v0, v0, 0x1

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x4

    .line 11
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public s()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->C:Lt5/h;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/p;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->i:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/E0;->w:Landroid/view/View;

    .line 10
    .line 11
    new-instance v3, Lcom/auraudio/music/ui/fragment/E0$h;

    .line 12
    .line 13
    invoke-direct {v3, p0}, Lcom/auraudio/music/ui/fragment/E0$h;-><init>(Lcom/auraudio/music/ui/fragment/E0;)V

    .line 14
    .line 15
    .line 16
    sget-object v4, Lcom/auraudio/music/smartplayer/event/ComeFrom;->LocalAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 17
    .line 18
    invoke-virtual {v0, v1, v2, v3, v4}, Lcom/auraudio/music/tools/BatchModeTool;->openBatchMode(Lcom/auraudio/music/smartplayer/medialist/MediaList;Landroid/view/View;Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 22
    .line 23
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/E0;->T2()V

    .line 27
    .line 28
    .line 29
    const/16 v0, 0x8

    .line 30
    .line 31
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/E0;->i(I)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public s2()V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->D:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 7
    .line 8
    new-instance v0, Landroid/content/IntentFilter;

    .line 9
    .line 10
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v1, "com.auraudio.music.delete.db"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->f:Landroid/app/Activity;

    .line 19
    .line 20
    invoke-static {v1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/E0;->D:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 25
    .line 26
    invoke-virtual {v1, v2, v0}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->D:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->p(Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final t2(Landroid/view/View;)V
    .locals 1

    .line 1
    const v0, 0x7f0a009f

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;

    .line 9
    .line 10
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/E0;->H:Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;->setFastScrollEnabled(Z)V

    .line 14
    .line 15
    .line 16
    new-instance p1, Lcom/auraudio/music/ui/adapters3/b;

    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->f:Landroid/app/Activity;

    .line 19
    .line 20
    invoke-direct {p1, v0}, Lcom/auraudio/music/ui/adapters3/b;-><init>(Landroid/content/Context;)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/E0;->I:Lcom/auraudio/music/ui/adapters3/b;

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->H:Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;

    .line 26
    .line 27
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0;->I:Lcom/auraudio/music/ui/adapters3/b;

    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->i:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/adapters3/b;->setmMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/E0;->p2()V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0;->H:Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;

    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->L:Lcom/auraudio/music/ui/fragment/E0$m;

    .line 43
    .line 44
    invoke-virtual {p1, v0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0;->H:Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;

    .line 48
    .line 49
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->L:Lcom/auraudio/music/ui/fragment/E0$m;

    .line 50
    .line 51
    invoke-virtual {p1, v0}, Landroid/widget/AdapterView;->setOnItemLongClickListener(Landroid/widget/AdapterView$OnItemLongClickListener;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public u(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/E0;->H0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Lcom/auraudio/music/ui/fragment/q0;

    .line 9
    .line 10
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/ui/fragment/q0;-><init>(Lcom/auraudio/music/ui/fragment/E0;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/E0;->W2(Z)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0;->p1:Ljava/lang/Runnable;

    .line 21
    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 25
    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/E0;->p1:Ljava/lang/Runnable;

    .line 29
    .line 30
    :cond_1
    return-void
.end method

.method public u2()V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/ui/fragment/E0$l;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/E0$l;-><init>(Lcom/auraudio/music/ui/fragment/E0;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->z:Lcom/auraudio/music/ui/fragment/E0$l;

    .line 7
    .line 8
    new-instance v0, Landroid/content/IntentFilter;

    .line 9
    .line 10
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v1, "com.auraudio.music.update.sdcard.data"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->f:Landroid/app/Activity;

    .line 19
    .line 20
    invoke-static {v1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/E0;->z:Lcom/auraudio/music/ui/fragment/E0$l;

    .line 25
    .line 26
    invoke-virtual {v1, v2, v0}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 27
    .line 28
    .line 29
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 30
    .line 31
    const-string v1, "tag -n Registered  insertionSdCardBroadcastReceiver  Success"

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public updateUI()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/E0;->T2()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public v()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->o:Landroid/widget/ImageView;

    .line 6
    .line 7
    const v2, 0x7f0804ca

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->e0(Landroid/view/View;I)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public w()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->setMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->I:Lcom/auraudio/music/ui/adapters3/b;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters3/b;->setmMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final w2()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->a:Landroid/view/View;

    .line 2
    .line 3
    const v1, 0x7f0a08ff

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroid/widget/TextView;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->C:Lt5/h;

    .line 15
    .line 16
    instance-of v2, v1, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    check-cast v1, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 21
    .line 22
    invoke-virtual {v1}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->getStartPage()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v1, 0x1

    .line 28
    :goto_0
    invoke-virtual {p0, v1}, Lcom/auraudio/music/ui/fragment/E0;->U2(I)V

    .line 29
    .line 30
    .line 31
    new-instance v1, Lcom/auraudio/music/ui/fragment/i0;

    .line 32
    .line 33
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/i0;-><init>(Lcom/auraudio/music/ui/fragment/E0;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    return-void
.end method

.method public x2()V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/ui/fragment/E0$n;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/E0$n;-><init>(Lcom/auraudio/music/ui/fragment/E0;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->y:Lcom/auraudio/music/ui/fragment/E0$n;

    .line 7
    .line 8
    new-instance v0, Landroid/content/IntentFilter;

    .line 9
    .line 10
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v1, "com.auraudio.music.remove.sdcard.data"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->f:Landroid/app/Activity;

    .line 19
    .line 20
    invoke-static {v1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/E0;->y:Lcom/auraudio/music/ui/fragment/E0$n;

    .line 25
    .line 26
    invoke-virtual {v1, v2, v0}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 27
    .line 28
    .line 29
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 30
    .line 31
    const-string v1, "tag -n Registered  removeSdCardFileBroadcastReceiver  Success"

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public y2(Landroid/view/View;)V
    .locals 6

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    const v0, 0x7f0a0564

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 14
    .line 15
    const v0, 0x7f0a001b

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Landroid/widget/ProgressBar;

    .line 23
    .line 24
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->c:Landroid/widget/ProgressBar;

    .line 25
    .line 26
    const v0, 0x7f0a07bb

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Lcom/auraudio/music/sortlistview/SideBar;

    .line 34
    .line 35
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->h:Lcom/auraudio/music/sortlistview/SideBar;

    .line 36
    .line 37
    const v0, 0x7f0a0254

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Landroid/widget/TextView;

    .line 45
    .line 46
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->h:Lcom/auraudio/music/sortlistview/SideBar;

    .line 47
    .line 48
    invoke-virtual {v1, v0}, Lcom/auraudio/music/sortlistview/SideBar;->setTextView(Landroid/widget/TextView;)V

    .line 49
    .line 50
    .line 51
    new-instance v0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 52
    .line 53
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/E0;->f:Landroid/app/Activity;

    .line 54
    .line 55
    const/4 v2, 0x0

    .line 56
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 57
    .line 58
    .line 59
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 60
    .line 61
    const/4 v1, 0x1

    .line 62
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView$g;->setHasStableIds(Z)V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 66
    .line 67
    invoke-static {}, Lcom/auraudio/music/smartplayer/Config;->isSlidingWindowEnabled()Z

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->setSlidingWindowMode(Z)V

    .line 72
    .line 73
    .line 74
    const v0, 0x7f0a048d

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    iput-object v2, p0, Lcom/auraudio/music/ui/fragment/E0;->M:Landroid/view/View;

    .line 82
    .line 83
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    const/4 v3, 0x0

    .line 88
    if-nez v2, :cond_1

    .line 89
    .line 90
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/E0;->M:Landroid/view/View;

    .line 91
    .line 92
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 93
    .line 94
    .line 95
    :cond_1
    const v2, 0x7f0a01f8

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    iput-object v2, p0, Lcom/auraudio/music/ui/fragment/E0;->w:Landroid/view/View;

    .line 103
    .line 104
    const v2, 0x7f0a0a20

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    check-cast v2, Landroid/widget/ImageView;

    .line 112
    .line 113
    iput-object v2, p0, Lcom/auraudio/music/ui/fragment/E0;->o:Landroid/widget/ImageView;

    .line 114
    .line 115
    const v2, 0x7f0a0a1e

    .line 116
    .line 117
    .line 118
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    check-cast v2, Landroid/widget/ImageView;

    .line 123
    .line 124
    iput-object v2, p0, Lcom/auraudio/music/ui/fragment/E0;->p:Landroid/widget/ImageView;

    .line 125
    .line 126
    const v2, 0x7f0a0a21

    .line 127
    .line 128
    .line 129
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    check-cast v2, Landroid/widget/TextView;

    .line 134
    .line 135
    iput-object v2, p0, Lcom/auraudio/music/ui/fragment/E0;->q:Landroid/widget/TextView;

    .line 136
    .line 137
    const v2, 0x7f0a045a

    .line 138
    .line 139
    .line 140
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    check-cast v2, Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 145
    .line 146
    iput-object v2, p0, Lcom/auraudio/music/ui/fragment/E0;->E:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 147
    .line 148
    const v2, 0x7f0a00a0

    .line 149
    .line 150
    .line 151
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    iput-object v2, p0, Lcom/auraudio/music/ui/fragment/E0;->K:Landroid/view/View;

    .line 156
    .line 157
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/E0;->o:Landroid/widget/ImageView;

    .line 162
    .line 163
    const v5, 0x7f0804ca

    .line 164
    .line 165
    .line 166
    invoke-virtual {v2, v4, v5}, Lcom/auraudio/music/skinloader/a;->e0(Landroid/view/View;I)V

    .line 167
    .line 168
    .line 169
    const v2, 0x7f0a0a23

    .line 170
    .line 171
    .line 172
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 173
    .line 174
    .line 175
    move-result-object v2

    .line 176
    check-cast v2, Landroid/widget/TextView;

    .line 177
    .line 178
    iput-object v2, p0, Lcom/auraudio/music/ui/fragment/E0;->Z:Landroid/widget/TextView;

    .line 179
    .line 180
    invoke-static {}, LR4/i;->j()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v4

    .line 184
    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    invoke-static {v2}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 192
    .line 193
    .line 194
    move-result v2

    .line 195
    if-eqz v2, :cond_2

    .line 196
    .line 197
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/E0;->t2(Landroid/view/View;)V

    .line 198
    .line 199
    .line 200
    :cond_2
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/E0;->v2()V

    .line 201
    .line 202
    .line 203
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/E0;->r2()V

    .line 204
    .line 205
    .line 206
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/E0;->X:Landroid/view/View;

    .line 211
    .line 212
    if-eqz p1, :cond_3

    .line 213
    .line 214
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 215
    .line 216
    .line 217
    move-result p1

    .line 218
    iput p1, p0, Lcom/auraudio/music/ui/fragment/E0;->Y:I

    .line 219
    .line 220
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/E0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 221
    .line 222
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 223
    .line 224
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getSections()[Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    if-eqz v0, :cond_4

    .line 229
    .line 230
    goto :goto_0

    .line 231
    :cond_4
    const/4 v1, 0x0

    .line 232
    :goto_0
    invoke-virtual {p1, v1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setFastScrollEnabled(Z)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/E0;->w2()V

    .line 236
    .line 237
    .line 238
    return-void
.end method

.method public final synthetic z2(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setSelection(I)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 15
    .line 16
    add-int/lit8 p1, p1, 0x1

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->smoothScrollToPosition(I)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->H:Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->H:Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;

    .line 33
    .line 34
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;->setSelection(I)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E0;->H:Lcom/auraudio/music/ui/widgets/indexable/IndexableGridView;

    .line 38
    .line 39
    add-int/lit8 p1, p1, 0x1

    .line 40
    .line 41
    invoke-virtual {v0, p1}, Landroid/widget/AbsListView;->smoothScrollToPosition(I)V

    .line 42
    .line 43
    .line 44
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 45
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/E0;->W2(Z)V

    .line 46
    .line 47
    .line 48
    return-void
.end method
