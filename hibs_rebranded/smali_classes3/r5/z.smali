.class public Lr5/z;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lr5/z$j;,
        Lr5/z$i;,
        Lr5/z$h;
    }
.end annotation


# static fields
.field public static final A:I = 0x3

.field public static final B:I = 0x4

.field public static final C:I = 0x6

.field public static D:Lr5/z; = null

.field public static final E:Ljava/lang/String; = "android.settings.WIFI_SETTINGS"

.field public static final F:Ljava/lang/String; = "com.android.settings.Settings$TetherSettingsActivity"

.field public static final G:Ljava/lang/String; = "WifiTransferSend"

.field public static final z:I = 0x2


# instance fields
.field public a:Lr5/z$h;

.field public b:Landroid/app/Activity;

.field public c:LP6/A;

.field public d:LP6/A;

.field public e:LP6/A;

.field public f:LP6/A;

.field public g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public h:Landroid/widget/ListView;

.field public i:Landroid/widget/TextView;

.field public j:Landroid/widget/TextView;

.field public k:Landroid/widget/TextView;

.field public l:Landroid/widget/ProgressBar;

.field public m:Lr5/f;

.field public n:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public o:Ljava/lang/String;

.field public p:Landroid/os/PowerManager$WakeLock;

.field public q:I

.field public r:Ljava/lang/String;

.field public s:Ljava/lang/String;

.field public t:Landroid/os/Handler;

.field public u:Z

.field public v:Ljava/lang/Thread;

.field public w:Landroid/app/Dialog;

.field public x:Loa/c;

.field public y:Ljava/net/DatagramSocket;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lr5/z;->q:I

    .line 6
    .line 7
    new-instance v1, Landroid/os/Handler;

    .line 8
    .line 9
    new-instance v2, Lr5/z$a;

    .line 10
    .line 11
    invoke-direct {v2, p0}, Lr5/z$a;-><init>(Lr5/z;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Handler$Callback;)V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, Lr5/z;->t:Landroid/os/Handler;

    .line 18
    .line 19
    iput-boolean v0, p0, Lr5/z;->u:Z

    .line 20
    .line 21
    new-instance v0, Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lr5/z;->g:Ljava/util/List;

    .line 27
    .line 28
    new-instance v0, Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, Lr5/z;->n:Ljava/util/List;

    .line 34
    .line 35
    return-void
.end method

.method public static synthetic A(Lr5/z;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lr5/z;->n:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static K()Lr5/z;
    .locals 1

    .line 1
    sget-object v0, Lr5/z;->D:Lr5/z;

    .line 2
    .line 3
    return-object v0
.end method

.method public static L(Landroid/app/Activity;)Lr5/z;
    .locals 2

    .line 1
    sget-object v0, Lr5/z;->D:Lr5/z;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lr5/z;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lr5/z;->D:Lr5/z;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lr5/z;

    .line 13
    .line 14
    invoke-direct {v1}, Lr5/z;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lr5/z;->D:Lr5/z;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception p0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw p0

    .line 26
    :cond_1
    :goto_2
    sget-object v0, Lr5/z;->D:Lr5/z;

    .line 27
    .line 28
    invoke-virtual {v0, p0}, Lr5/z;->Y(Landroid/app/Activity;)V

    .line 29
    .line 30
    .line 31
    sget-object p0, Lr5/z;->D:Lr5/z;

    .line 32
    .line 33
    return-object p0
.end method

.method public static synthetic a(Lr5/z;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lr5/z;->P(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lr5/z;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lr5/z;->R(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lr5/z;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lr5/z;->T(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Lr5/z;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lr5/z;->Q(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(Lr5/z;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lr5/z;->S(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Lr5/z;I)I
    .locals 0

    .line 1
    iput p1, p0, Lr5/z;->q:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic g(Lr5/z;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lr5/z;->t:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic h(Lr5/z;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lr5/z;->r:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic i(Lr5/z;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lr5/z;->E()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic j(Lr5/z;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lr5/z;->j:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic k(Lr5/z;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lr5/z;->F()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic l(Lr5/z;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lr5/z;->g:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic m(Lr5/z;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lr5/z;->o:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic n(Lr5/z;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lr5/z;->b:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic o(Lr5/z;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lr5/z;->j0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic p(Lr5/z;)Loa/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lr5/z;->x:Loa/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic q(Lr5/z;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lr5/z;->i0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic r(Lr5/z;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lr5/z;->G(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic s(Lr5/z;)Lr5/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lr5/z;->m:Lr5/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic t(Lr5/z;Lr5/f;)Lr5/f;
    .locals 0

    .line 1
    iput-object p1, p0, Lr5/z;->m:Lr5/f;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic u(Lr5/z;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lr5/z;->e0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic v(Lr5/z;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lr5/z;->s:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic w(Lr5/z;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lr5/z;->s:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic x(Lr5/z;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lr5/z;->X(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y(Lr5/z;)LP6/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lr5/z;->d:LP6/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic z(Lr5/z;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lr5/z;->n:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public B()V
    .locals 3

    .line 1
    iget-object v0, p0, Lr5/z;->p:Landroid/os/PowerManager$WakeLock;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lr5/z;->b:Landroid/app/Activity;

    .line 6
    .line 7
    const-string v1, "power"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroid/os/PowerManager;

    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const/4 v2, 0x6

    .line 24
    invoke-virtual {v0, v2, v1}, Landroid/os/PowerManager;->newWakeLock(ILjava/lang/String;)Landroid/os/PowerManager$WakeLock;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Lr5/z;->p:Landroid/os/PowerManager$WakeLock;

    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->acquire()V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method public final C(Ljava/lang/String;)V
    .locals 3

    .line 1
    const-string v0, "\\."

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v2, "."

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    array-length v2, v0

    .line 18
    add-int/lit8 v2, v2, -0x1

    .line 19
    .line 20
    aget-object v0, v0, v2

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v1, ".cue"

    .line 30
    .line 31
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    new-instance v0, Ljava/io/File;

    .line 36
    .line 37
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    iget-object v0, p0, Lr5/z;->n:Ljava/util/List;

    .line 47
    .line 48
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    :cond_0
    return-void
.end method

.method public final D(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    const-string v0, "\\."

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v2, "."

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    array-length v2, v0

    .line 18
    add-int/lit8 v2, v2, -0x1

    .line 19
    .line 20
    aget-object v0, v0, v2

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v1, ".cue"

    .line 30
    .line 31
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    new-instance v0, Ljava/io/File;

    .line 36
    .line 37
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    return-object p1

    .line 47
    :cond_0
    const/4 p1, 0x0

    .line 48
    return-object p1
.end method

.method public final E()V
    .locals 1

    .line 1
    iget-object v0, p0, Lr5/z;->c:LP6/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lr5/z;->c:LP6/A;

    .line 12
    .line 13
    invoke-virtual {v0}, LP6/A;->dismiss()V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-virtual {p0}, Lr5/z;->g0()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final F()V
    .locals 4

    .line 1
    iget-object v0, p0, Lr5/z;->b:Landroid/app/Activity;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance v0, LP6/A;

    .line 13
    .line 14
    iget-object v1, p0, Lr5/z;->b:Landroid/app/Activity;

    .line 15
    .line 16
    const v2, 0x7f140154

    .line 17
    .line 18
    .line 19
    const/16 v3, 0x60

    .line 20
    .line 21
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lr5/z;->f:LP6/A;

    .line 25
    .line 26
    const v1, 0x7f0d00ca

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lr5/z;->f:LP6/A;

    .line 33
    .line 34
    const/4 v1, 0x1

    .line 35
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lr5/z;->f:LP6/A;

    .line 39
    .line 40
    iget-object v0, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 41
    .line 42
    const v1, 0x7f1306da

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lr5/z;->f:LP6/A;

    .line 49
    .line 50
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    const v1, 0x7f0a092c

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    check-cast v0, Landroid/widget/TextView;

    .line 62
    .line 63
    const v1, 0x7f1307ca

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Lr5/z;->f:LP6/A;

    .line 70
    .line 71
    iget-object v0, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 72
    .line 73
    new-instance v1, Lr5/x;

    .line 74
    .line 75
    invoke-direct {v1, p0}, Lr5/x;-><init>(Lr5/z;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 79
    .line 80
    .line 81
    iget-object v0, p0, Lr5/z;->f:LP6/A;

    .line 82
    .line 83
    iget-object v0, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 84
    .line 85
    new-instance v1, Lr5/y;

    .line 86
    .line 87
    invoke-direct {v1, p0}, Lr5/y;-><init>(Lr5/z;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 91
    .line 92
    .line 93
    iget-object v0, p0, Lr5/z;->f:LP6/A;

    .line 94
    .line 95
    invoke-virtual {v0}, LP6/A;->show()V

    .line 96
    .line 97
    .line 98
    :cond_1
    :goto_0
    return-void
.end method

.method public final G(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lr5/z;->M()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lr5/z;->b:Landroid/app/Activity;

    .line 5
    .line 6
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lr5/z;->W()V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lr5/z;->t:Landroid/os/Handler;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final H(Ljava/util/List;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Ljava/util/LinkedHashSet;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Ljava/util/LinkedHashSet;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public I()Landroid/app/Activity;
    .locals 1

    .line 1
    iget-object v0, p0, Lr5/z;->b:Landroid/app/Activity;

    .line 2
    .line 3
    return-object v0
.end method

.method public J(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)Ljava/util/List;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "."

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    new-instance v3, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    instance-of v4, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 14
    .line 15
    if-eqz v4, :cond_3

    .line 16
    .line 17
    :goto_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-ge v1, v0, :cond_c

    .line 22
    .line 23
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Ljava/lang/Integer;

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 38
    .line 39
    if-nez v0, :cond_0

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_0
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 43
    .line 44
    sget-object v4, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 45
    .line 46
    invoke-virtual {v0, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    check-cast v4, Ljava/lang/String;

    .line 51
    .line 52
    invoke-direct {v2, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    if-eqz v4, :cond_1

    .line 60
    .line 61
    invoke-interface {v3, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    if-nez v4, :cond_1

    .line 66
    .line 67
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    :cond_1
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    sget-object v4, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 79
    .line 80
    if-ne v0, v4, :cond_2

    .line 81
    .line 82
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {p0, v0}, Lr5/z;->D(Ljava/lang/String;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    if-eqz v0, :cond_2

    .line 91
    .line 92
    invoke-interface {v3, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    if-nez v2, :cond_2

    .line 97
    .line 98
    invoke-interface {v3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    :cond_2
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_3
    instance-of v4, v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 105
    .line 106
    if-eqz v4, :cond_7

    .line 107
    .line 108
    const/4 v2, 0x0

    .line 109
    :goto_2
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 110
    .line 111
    .line 112
    move-result v4

    .line 113
    if-ge v2, v4, :cond_c

    .line 114
    .line 115
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    check-cast v4, Ljava/lang/Integer;

    .line 120
    .line 121
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 122
    .line 123
    .line 124
    move-result v4

    .line 125
    invoke-virtual {p1, v4}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    check-cast v4, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 130
    .line 131
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v5

    .line 135
    if-eqz v5, :cond_5

    .line 136
    .line 137
    invoke-virtual {v5}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v6

    .line 141
    const-string v7, ".cue"

    .line 142
    .line 143
    invoke-virtual {v6, v7}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 144
    .line 145
    .line 146
    move-result v6

    .line 147
    if-eqz v6, :cond_5

    .line 148
    .line 149
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    :try_start_0
    sget-object v6, Lcom/auraudio/music/smartplayer/utils/RecorderL;->supportTypeArray_AudioFile_Common:[Ljava/lang/String;

    .line 153
    .line 154
    array-length v7, v6

    .line 155
    const/4 v8, 0x0

    .line 156
    :goto_3
    if-ge v8, v7, :cond_5

    .line 157
    .line 158
    aget-object v9, v6, v8

    .line 159
    .line 160
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v10

    .line 164
    invoke-virtual {v10, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 165
    .line 166
    .line 167
    move-result v10

    .line 168
    const/4 v11, -0x1

    .line 169
    if-eq v10, v11, :cond_4

    .line 170
    .line 171
    new-instance v11, Ljava/lang/StringBuilder;

    .line 172
    .line 173
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v12

    .line 180
    invoke-virtual {v12, v1, v10}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v10

    .line 184
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v9

    .line 197
    new-instance v10, Ljava/io/File;

    .line 198
    .line 199
    invoke-direct {v10, v9}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v10}, Ljava/io/File;->exists()Z

    .line 203
    .line 204
    .line 205
    move-result v10
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 206
    if-eqz v10, :cond_4

    .line 207
    .line 208
    move-object v5, v9

    .line 209
    goto :goto_5

    .line 210
    :catchall_0
    move-exception v4

    .line 211
    goto :goto_4

    .line 212
    :cond_4
    add-int/lit8 v8, v8, 0x1

    .line 213
    .line 214
    goto :goto_3

    .line 215
    :goto_4
    invoke-static {v4}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 216
    .line 217
    .line 218
    :cond_5
    :goto_5
    if-eqz v5, :cond_6

    .line 219
    .line 220
    invoke-interface {v3, v5}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result v4

    .line 224
    if-nez v4, :cond_6

    .line 225
    .line 226
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    :cond_6
    add-int/lit8 v2, v2, 0x1

    .line 230
    .line 231
    goto :goto_2

    .line 232
    :cond_7
    instance-of v0, v2, Lcom/auraudio/music/smartplayer/mediaprovider/IAudioCollection;

    .line 233
    .line 234
    if-eqz v0, :cond_c

    .line 235
    .line 236
    const/4 v0, 0x0

    .line 237
    :goto_6
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 238
    .line 239
    .line 240
    move-result v2

    .line 241
    if-ge v0, v2, :cond_c

    .line 242
    .line 243
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v2

    .line 247
    check-cast v2, Ljava/lang/Integer;

    .line 248
    .line 249
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 250
    .line 251
    .line 252
    move-result v2

    .line 253
    invoke-virtual {p1, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 254
    .line 255
    .line 256
    move-result-object v2

    .line 257
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/IAudioCollection;

    .line 258
    .line 259
    invoke-interface {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/IAudioCollection;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 260
    .line 261
    .line 262
    move-result-object v2

    .line 263
    :try_start_1
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->waitForLoaded()V

    .line 264
    .line 265
    .line 266
    const/4 v4, 0x0

    .line 267
    :goto_7
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 268
    .line 269
    .line 270
    move-result v5

    .line 271
    if-ge v4, v5, :cond_b

    .line 272
    .line 273
    invoke-virtual {v2, v4}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 274
    .line 275
    .line 276
    move-result-object v5

    .line 277
    check-cast v5, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 278
    .line 279
    if-nez v5, :cond_8

    .line 280
    .line 281
    goto :goto_9

    .line 282
    :cond_8
    new-instance v6, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 283
    .line 284
    sget-object v7, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 285
    .line 286
    invoke-virtual {v5, v7}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    move-result-object v7

    .line 290
    check-cast v7, Ljava/lang/String;

    .line 291
    .line 292
    invoke-direct {v6, v7}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;-><init>(Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v7

    .line 299
    if-eqz v7, :cond_9

    .line 300
    .line 301
    invoke-interface {v3, v7}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 302
    .line 303
    .line 304
    move-result v7

    .line 305
    if-nez v7, :cond_9

    .line 306
    .line 307
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v7

    .line 311
    invoke-interface {v3, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 312
    .line 313
    .line 314
    goto :goto_8

    .line 315
    :catch_0
    move-exception v2

    .line 316
    goto :goto_a

    .line 317
    :cond_9
    :goto_8
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 318
    .line 319
    .line 320
    move-result-object v5

    .line 321
    sget-object v7, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 322
    .line 323
    if-ne v5, v7, :cond_a

    .line 324
    .line 325
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v5

    .line 329
    invoke-virtual {p0, v5}, Lr5/z;->D(Ljava/lang/String;)Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object v5

    .line 333
    if-eqz v5, :cond_a

    .line 334
    .line 335
    invoke-interface {v3, v5}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 336
    .line 337
    .line 338
    move-result v6

    .line 339
    if-nez v6, :cond_a

    .line 340
    .line 341
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0

    .line 342
    .line 343
    .line 344
    :cond_a
    :goto_9
    add-int/lit8 v4, v4, 0x1

    .line 345
    .line 346
    goto :goto_7

    .line 347
    :goto_a
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 348
    .line 349
    .line 350
    :cond_b
    add-int/lit8 v0, v0, 0x1

    .line 351
    .line 352
    goto :goto_6

    .line 353
    :cond_c
    return-object v3
.end method

.method public M()V
    .locals 1

    .line 1
    iget-object v0, p0, Lr5/z;->d:LP6/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lr5/z;->d:LP6/A;

    .line 12
    .line 13
    invoke-virtual {v0}, LP6/A;->dismiss()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public N()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lr5/z;->d:LP6/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lr5/z;->m:Lr5/f;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    return v0
.end method

.method public O()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lr5/z;->b:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {v0}, Lr5/e;->i(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lr5/z;->d0()V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    return v0

    .line 14
    :cond_0
    const/4 v0, 0x1

    .line 15
    return v0
.end method

.method public final synthetic P(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lr5/z;->f:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lr5/z;->d:LP6/A;

    .line 7
    .line 8
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lr5/z;->m:Lr5/f;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    invoke-virtual {p1, v0}, Lr5/f;->p(Z)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final synthetic Q(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lr5/z;->f:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic R(Landroid/view/View;)V
    .locals 3

    .line 1
    new-instance p1, Landroid/content/Intent;

    .line 2
    .line 3
    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v0, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 7
    .line 8
    const-string v1, "OPPO"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    const-string v0, "android.settings.OPPO_WIFI_AP_SETTINGS"

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v0, Landroid/content/ComponentName;

    .line 23
    .line 24
    const-string v1, "com.android.settings"

    .line 25
    .line 26
    const-string v2, "com.android.settings.Settings$TetherSettingsActivity"

    .line 27
    .line 28
    invoke-direct {v0, v1, v2}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 32
    .line 33
    .line 34
    :goto_0
    :try_start_0
    iget-object v0, p0, Lr5/z;->b:Landroid/app/Activity;

    .line 35
    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    invoke-virtual {v0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :catch_0
    nop

    .line 43
    goto :goto_2

    .line 44
    :cond_1
    :goto_1
    iget-object p1, p0, Lr5/z;->e:LP6/A;

    .line 45
    .line 46
    invoke-virtual {p1}, LP6/A;->dismiss()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    .line 48
    .line 49
    goto :goto_3

    .line 50
    :goto_2
    new-instance p1, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    .line 54
    .line 55
    sget-object v0, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v0, " open wifi ap setting failed..."

    .line 61
    .line 62
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    const-string v0, "WifiTransferSend"

    .line 70
    .line 71
    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 72
    .line 73
    .line 74
    iget-object p1, p0, Lr5/z;->b:Landroid/app/Activity;

    .line 75
    .line 76
    if-eqz p1, :cond_2

    .line 77
    .line 78
    const v0, 0x7f1301c0

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    :cond_2
    :goto_3
    return-void
.end method

.method public final synthetic S(Landroid/view/View;)V
    .locals 1

    .line 1
    new-instance p1, Landroid/content/Intent;

    .line 2
    .line 3
    const-string v0, "android.settings.WIFI_SETTINGS"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :try_start_0
    iget-object v0, p0, Lr5/z;->b:Landroid/app/Activity;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catch_0
    nop

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    iget-object p1, p0, Lr5/z;->e:LP6/A;

    .line 19
    .line 20
    invoke-virtual {p1}, LP6/A;->dismiss()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    goto :goto_2

    .line 24
    :goto_1
    iget-object p1, p0, Lr5/z;->b:Landroid/app/Activity;

    .line 25
    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    const v0, 0x7f1301c0

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    :goto_2
    return-void
.end method

.method public final synthetic T(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lr5/z;->e:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public U()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lr5/z;->b:Landroid/app/Activity;

    .line 3
    .line 4
    return-void
.end method

.method public V()V
    .locals 1

    .line 1
    iget-object v0, p0, Lr5/z;->p:Landroid/os/PowerManager$WakeLock;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->isHeld()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lr5/z;->p:Landroid/os/PowerManager$WakeLock;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->release()V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lr5/z;->p:Landroid/os/PowerManager$WakeLock;

    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final W()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lr5/z;->q:I

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lr5/z;->r:Ljava/lang/String;

    .line 6
    .line 7
    return-void
.end method

.method public final X(Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lr5/z;->b:Landroid/app/Activity;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v2, "http://"

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const v2, 0x7f1307c7

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const/4 v1, 0x1

    .line 40
    new-array v1, v1, [Ljava/lang/Object;

    .line 41
    .line 42
    const/4 v2, 0x0

    .line 43
    aput-object p1, v1, v2

    .line 44
    .line 45
    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    new-instance v0, Lr5/f;

    .line 50
    .line 51
    iget-object v1, p0, Lr5/z;->b:Landroid/app/Activity;

    .line 52
    .line 53
    iget-object v2, p0, Lr5/z;->n:Ljava/util/List;

    .line 54
    .line 55
    iget-object v3, p0, Lr5/z;->t:Landroid/os/Handler;

    .line 56
    .line 57
    invoke-direct {v0, v1, v2, v3, p1}, Lr5/f;-><init>(Landroid/content/Context;Ljava/util/List;Landroid/os/Handler;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    iput-object v0, p0, Lr5/z;->m:Lr5/f;

    .line 61
    .line 62
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public Y(Landroid/app/Activity;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lr5/z;->b:Landroid/app/Activity;

    .line 2
    .line 3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 4
    .line 5
    const/16 v1, 0x1d

    .line 6
    .line 7
    if-lt v0, v1, :cond_0

    .line 8
    .line 9
    iget-boolean v0, p0, Lr5/z;->u:Z

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p0, Lr5/z;->u:Z

    .line 15
    .line 16
    new-instance v0, Lr5/z$b;

    .line 17
    .line 18
    invoke-direct {v0, p0}, Lr5/z$b;-><init>(Lr5/z;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p1, v0}, Landroidx/lifecycle/O;->a(Landroid/app/Activity;Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public Z(Ljava/lang/String;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lr5/z;->b:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {v0}, Lr5/e;->i(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lr5/z;->d0()V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v0, p0, Lr5/z;->m:Lr5/f;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0}, Lr5/z;->e0()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lr5/z;->i0()V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    if-eqz p1, :cond_3

    .line 25
    .line 26
    iget-object v0, p0, Lr5/z;->n:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lr5/z;->n:Ljava/util/List;

    .line 32
    .line 33
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    if-eqz p2, :cond_2

    .line 37
    .line 38
    invoke-virtual {p0, p1}, Lr5/z;->C(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    :cond_2
    invoke-virtual {p0}, Lr5/z;->c0()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lr5/z;->f0()V

    .line 45
    .line 46
    .line 47
    :cond_3
    :goto_0
    return-void
.end method

.method public a0(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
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
    invoke-interface {v0, p2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 7
    .line 8
    .line 9
    iget-object p2, p0, Lr5/z;->m:Lr5/f;

    .line 10
    .line 11
    if-eqz p2, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lr5/z;->e0()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lr5/z;->i0()V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object p2, p0, Lr5/z;->n:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {p2}, Ljava/util/List;->clear()V

    .line 23
    .line 24
    .line 25
    const/4 p2, 0x0

    .line 26
    iput-object p2, p0, Lr5/z;->s:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {p0}, Lr5/z;->c0()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Lr5/z;->f0()V

    .line 32
    .line 33
    .line 34
    new-instance p2, Ljava/lang/Thread;

    .line 35
    .line 36
    new-instance v1, Lr5/z$c;

    .line 37
    .line 38
    invoke-direct {v1, p0, p1, v0}, Lr5/z$c;-><init>(Lr5/z;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V

    .line 39
    .line 40
    .line 41
    invoke-direct {p2, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 42
    .line 43
    .line 44
    iput-object p2, p0, Lr5/z;->v:Ljava/lang/Thread;

    .line 45
    .line 46
    invoke-virtual {p2}, Ljava/lang/Thread;->start()V

    .line 47
    .line 48
    .line 49
    :goto_0
    return-void
.end method

.method public b0(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lr5/z;->m:Lr5/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lr5/z;->e0()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lr5/z;->i0()V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    if-eqz p1, :cond_1

    .line 13
    .line 14
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-lez v0, :cond_1

    .line 19
    .line 20
    iget-object v0, p0, Lr5/z;->n:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, p1}, Lr5/z;->H(Ljava/util/List;)Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iput-object p1, p0, Lr5/z;->n:Ljava/util/List;

    .line 30
    .line 31
    invoke-virtual {p0}, Lr5/z;->c0()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Lr5/z;->f0()V

    .line 35
    .line 36
    .line 37
    :cond_1
    :goto_0
    return-void
.end method

.method public final c0()V
    .locals 4

    .line 1
    iget-object v0, p0, Lr5/z;->b:Landroid/app/Activity;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto/16 :goto_0

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lr5/z;->c:LP6/A;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_2

    .line 22
    .line 23
    :cond_1
    new-instance v0, LP6/A;

    .line 24
    .line 25
    iget-object v1, p0, Lr5/z;->b:Landroid/app/Activity;

    .line 26
    .line 27
    const v2, 0x7f14016a

    .line 28
    .line 29
    .line 30
    const/16 v3, 0x63

    .line 31
    .line 32
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, Lr5/z;->c:LP6/A;

    .line 36
    .line 37
    const/4 v1, 0x0

    .line 38
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lr5/z;->c:LP6/A;

    .line 42
    .line 43
    const v1, 0x7f0d0310

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lr5/z;->c:LP6/A;

    .line 50
    .line 51
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    const v1, 0x7f0a0258

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Landroid/widget/ListView;

    .line 63
    .line 64
    iput-object v1, p0, Lr5/z;->h:Landroid/widget/ListView;

    .line 65
    .line 66
    const v1, 0x7f0a025a

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    check-cast v1, Landroid/widget/TextView;

    .line 74
    .line 75
    const v2, 0x7f1305e1

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 79
    .line 80
    .line 81
    const v1, 0x7f0a0785

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    check-cast v1, Lcom/wang/avi/AVLoadingIndicatorView;

    .line 89
    .line 90
    iget-object v2, p0, Lr5/z;->b:Landroid/app/Activity;

    .line 91
    .line 92
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    invoke-virtual {v3}, Lcom/auraudio/music/skinloader/a;->x()I

    .line 101
    .line 102
    .line 103
    move-result v3

    .line 104
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    invoke-virtual {v1, v2}, Lcom/wang/avi/AVLoadingIndicatorView;->setIndicatorColor(I)V

    .line 109
    .line 110
    .line 111
    const v1, 0x7f0a0118

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    check-cast v0, Landroid/widget/TextView;

    .line 119
    .line 120
    iput-object v0, p0, Lr5/z;->j:Landroid/widget/TextView;

    .line 121
    .line 122
    new-instance v1, Lr5/z$j;

    .line 123
    .line 124
    invoke-direct {v1, p0}, Lr5/z$j;-><init>(Lr5/z;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 128
    .line 129
    .line 130
    iget-object v0, p0, Lr5/z;->h:Landroid/widget/ListView;

    .line 131
    .line 132
    new-instance v1, Lr5/z$i;

    .line 133
    .line 134
    invoke-direct {v1, p0}, Lr5/z$i;-><init>(Lr5/z;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 138
    .line 139
    .line 140
    iget-object v0, p0, Lr5/z;->c:LP6/A;

    .line 141
    .line 142
    new-instance v1, Lr5/z$d;

    .line 143
    .line 144
    invoke-direct {v1, p0}, Lr5/z$d;-><init>(Lr5/z;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)V

    .line 148
    .line 149
    .line 150
    :cond_2
    iget-object v0, p0, Lr5/z;->g:Ljava/util/List;

    .line 151
    .line 152
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 153
    .line 154
    .line 155
    new-instance v0, Lr5/z$h;

    .line 156
    .line 157
    invoke-direct {v0, p0}, Lr5/z$h;-><init>(Lr5/z;)V

    .line 158
    .line 159
    .line 160
    iput-object v0, p0, Lr5/z;->a:Lr5/z$h;

    .line 161
    .line 162
    iget-object v1, p0, Lr5/z;->h:Landroid/widget/ListView;

    .line 163
    .line 164
    invoke-virtual {v1, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 165
    .line 166
    .line 167
    iget-object v0, p0, Lr5/z;->c:LP6/A;

    .line 168
    .line 169
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 170
    .line 171
    .line 172
    move-result v0

    .line 173
    if-nez v0, :cond_3

    .line 174
    .line 175
    iget-object v0, p0, Lr5/z;->c:LP6/A;

    .line 176
    .line 177
    invoke-virtual {v0}, LP6/A;->show()V

    .line 178
    .line 179
    .line 180
    :cond_3
    :goto_0
    return-void
.end method

.method public final d0()V
    .locals 4

    .line 1
    iget-object v0, p0, Lr5/z;->b:Landroid/app/Activity;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance v0, LP6/A;

    .line 13
    .line 14
    iget-object v1, p0, Lr5/z;->b:Landroid/app/Activity;

    .line 15
    .line 16
    const v2, 0x7f140154

    .line 17
    .line 18
    .line 19
    const/16 v3, 0x5c

    .line 20
    .line 21
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lr5/z;->e:LP6/A;

    .line 25
    .line 26
    const v1, 0x7f0d00ca

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lr5/z;->e:LP6/A;

    .line 33
    .line 34
    const/4 v1, 0x0

    .line 35
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lr5/z;->e:LP6/A;

    .line 39
    .line 40
    iget-object v0, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 41
    .line 42
    const v1, 0x7f1306da

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lr5/z;->e:LP6/A;

    .line 49
    .line 50
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    const v1, 0x7f0a092c

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    check-cast v0, Landroid/widget/TextView;

    .line 62
    .line 63
    const v1, 0x7f13045c

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Lr5/z;->e:LP6/A;

    .line 70
    .line 71
    iget-object v0, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 72
    .line 73
    const v1, 0x7f1301a7

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 77
    .line 78
    .line 79
    iget-object v0, p0, Lr5/z;->e:LP6/A;

    .line 80
    .line 81
    iget-object v0, v0, LP6/A;->e:Landroid/widget/TextView;

    .line 82
    .line 83
    const v1, 0x7f130084

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 87
    .line 88
    .line 89
    iget-object v0, p0, Lr5/z;->e:LP6/A;

    .line 90
    .line 91
    iget-object v0, v0, LP6/A;->e:Landroid/widget/TextView;

    .line 92
    .line 93
    new-instance v1, Lr5/u;

    .line 94
    .line 95
    invoke-direct {v1, p0}, Lr5/u;-><init>(Lr5/z;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 99
    .line 100
    .line 101
    iget-object v0, p0, Lr5/z;->e:LP6/A;

    .line 102
    .line 103
    iget-object v0, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 104
    .line 105
    new-instance v1, Lr5/v;

    .line 106
    .line 107
    invoke-direct {v1, p0}, Lr5/v;-><init>(Lr5/z;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 111
    .line 112
    .line 113
    iget-object v0, p0, Lr5/z;->e:LP6/A;

    .line 114
    .line 115
    iget-object v0, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 116
    .line 117
    new-instance v1, Lr5/w;

    .line 118
    .line 119
    invoke-direct {v1, p0}, Lr5/w;-><init>(Lr5/z;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 123
    .line 124
    .line 125
    iget-object v0, p0, Lr5/z;->e:LP6/A;

    .line 126
    .line 127
    invoke-virtual {v0}, LP6/A;->show()V

    .line 128
    .line 129
    .line 130
    :cond_1
    :goto_0
    return-void
.end method

.method public final e0()V
    .locals 4

    .line 1
    iget-object v0, p0, Lr5/z;->b:Landroid/app/Activity;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto/16 :goto_0

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lr5/z;->d:LP6/A;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_2

    .line 22
    .line 23
    :cond_1
    new-instance v0, LP6/A;

    .line 24
    .line 25
    iget-object v1, p0, Lr5/z;->b:Landroid/app/Activity;

    .line 26
    .line 27
    const v2, 0x7f14016a

    .line 28
    .line 29
    .line 30
    const/16 v3, 0x60

    .line 31
    .line 32
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, Lr5/z;->d:LP6/A;

    .line 36
    .line 37
    new-instance v0, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    iget-object v1, p0, Lr5/z;->b:Landroid/app/Activity;

    .line 43
    .line 44
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    const v2, 0x7f1305f3

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string v1, " : "

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    iget-object v1, p0, Lr5/z;->o:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    iget-object v1, p0, Lr5/z;->d:LP6/A;

    .line 73
    .line 74
    iget-object v1, v1, LP6/A;->f:Landroid/widget/TextView;

    .line 75
    .line 76
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 77
    .line 78
    .line 79
    iget-object v0, p0, Lr5/z;->d:LP6/A;

    .line 80
    .line 81
    const/4 v1, 0x0

    .line 82
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 83
    .line 84
    .line 85
    iget-object v0, p0, Lr5/z;->d:LP6/A;

    .line 86
    .line 87
    const v1, 0x7f0d030f

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 91
    .line 92
    .line 93
    iget-object v0, p0, Lr5/z;->d:LP6/A;

    .line 94
    .line 95
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    const v1, 0x7f0a0336

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    check-cast v1, Landroid/widget/TextView;

    .line 107
    .line 108
    iput-object v1, p0, Lr5/z;->i:Landroid/widget/TextView;

    .line 109
    .line 110
    const v1, 0x7f0a08c0

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    check-cast v0, Landroid/widget/ProgressBar;

    .line 118
    .line 119
    iput-object v0, p0, Lr5/z;->l:Landroid/widget/ProgressBar;

    .line 120
    .line 121
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    iget-object v1, p0, Lr5/z;->l:Landroid/widget/ProgressBar;

    .line 126
    .line 127
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->k0(Landroid/widget/ProgressBar;)V

    .line 128
    .line 129
    .line 130
    iget-object v0, p0, Lr5/z;->l:Landroid/widget/ProgressBar;

    .line 131
    .line 132
    const/16 v1, 0x3e8

    .line 133
    .line 134
    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 135
    .line 136
    .line 137
    iget-object v0, p0, Lr5/z;->d:LP6/A;

    .line 138
    .line 139
    iget-object v0, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 140
    .line 141
    new-instance v1, Lr5/z$j;

    .line 142
    .line 143
    invoke-direct {v1, p0}, Lr5/z$j;-><init>(Lr5/z;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 147
    .line 148
    .line 149
    iget-object v0, p0, Lr5/z;->d:LP6/A;

    .line 150
    .line 151
    iget-object v0, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 152
    .line 153
    iget-object v1, p0, Lr5/z;->b:Landroid/app/Activity;

    .line 154
    .line 155
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    const v2, 0x7f1307c8

    .line 160
    .line 161
    .line 162
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 167
    .line 168
    .line 169
    iget-object v0, p0, Lr5/z;->d:LP6/A;

    .line 170
    .line 171
    iget-object v0, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 172
    .line 173
    new-instance v1, Lr5/z$j;

    .line 174
    .line 175
    invoke-direct {v1, p0}, Lr5/z$j;-><init>(Lr5/z;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 179
    .line 180
    .line 181
    :cond_2
    iget-object v0, p0, Lr5/z;->d:LP6/A;

    .line 182
    .line 183
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    if-nez v0, :cond_3

    .line 188
    .line 189
    iget-object v0, p0, Lr5/z;->d:LP6/A;

    .line 190
    .line 191
    invoke-virtual {v0}, LP6/A;->show()V

    .line 192
    .line 193
    .line 194
    :cond_3
    :goto_0
    return-void
.end method

.method public final f0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lr5/z;->x:Loa/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/16 v0, 0x400

    .line 7
    .line 8
    new-array v0, v0, [B

    .line 9
    .line 10
    iget-object v1, p0, Lr5/z;->g:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 13
    .line 14
    .line 15
    new-instance v1, Lr5/z$g;

    .line 16
    .line 17
    invoke-direct {v1, p0, v0}, Lr5/z$g;-><init>(Lr5/z;[B)V

    .line 18
    .line 19
    .line 20
    invoke-static {v1}, Lja/B;->create(Lja/E;)Lja/B;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {}, LNa/b;->d()Lja/J;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    new-instance v1, Lr5/z$e;

    .line 41
    .line 42
    invoke-direct {v1, p0}, Lr5/z$e;-><init>(Lr5/z;)V

    .line 43
    .line 44
    .line 45
    new-instance v2, Lr5/z$f;

    .line 46
    .line 47
    invoke-direct {v2, p0}, Lr5/z$f;-><init>(Lr5/z;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v1, v2}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iput-object v0, p0, Lr5/z;->x:Loa/c;

    .line 55
    .line 56
    return-void
.end method

.method public final g0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lr5/z;->x:Loa/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lr5/z;->x:Loa/c;

    .line 13
    .line 14
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, Lr5/z;->x:Loa/c;

    .line 18
    .line 19
    iget-object v0, p0, Lr5/z;->g:Ljava/util/List;

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object v0, p0, Lr5/z;->y:Ljava/net/DatagramSocket;

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/net/DatagramSocket;->isClosed()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    iget-object v0, p0, Lr5/z;->y:Ljava/net/DatagramSocket;

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/net/DatagramSocket;->close()V

    .line 37
    .line 38
    .line 39
    :cond_1
    iput-object v1, p0, Lr5/z;->y:Ljava/net/DatagramSocket;

    .line 40
    .line 41
    return-void
.end method

.method public h0()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lr5/z;->e0()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lr5/z;->i0()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final i0()V
    .locals 2

    .line 1
    iget v0, p0, Lr5/z;->q:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lr5/z;->l:Landroid/widget/ProgressBar;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lr5/z;->r:Ljava/lang/String;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v1, p0, Lr5/z;->i:Landroid/widget/TextView;

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 21
    .line 22
    .line 23
    :cond_1
    return-void
.end method

.method public final j0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lr5/z;->g:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lr5/z;->a:Lr5/z$h;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Lr5/z$h;->a(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lr5/z;->a:Lr5/z$h;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method
