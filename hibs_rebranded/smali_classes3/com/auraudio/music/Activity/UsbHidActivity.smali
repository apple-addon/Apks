.class public Lcom/auraudio/music/Activity/UsbHidActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Lcom/hiby/music/sdk/UsbHiDDevicesConnectedLisenter;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/UsbHidActivity$l;,
        Lcom/auraudio/music/Activity/UsbHidActivity$m;
    }
.end annotation


# static fields
.field public static final C:J = 0x0L

.field public static final D:J = 0x11L

.field public static final E:J = 0x0L

.field public static final H:J = 0x11L

.field public static final I:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public static final k:I = 0x1

.field public static final l:I = 0x2

.field public static final m:I = 0x4

.field public static final n:I = 0x8

.field public static final o:I = 0x10

.field public static final p:I = 0x20

.field public static final q:I = 0x40

.field public static final r:I = 0x80

.field public static final s:I = 0x100

.field public static final t:I = 0x200

.field public static final u:J = 0x0L

.field public static final v:J = 0x1L

.field public static final w:J = 0x1fL

.field public static final x:J = 0x11L

.field public static final y:J = 0x1L

.field public static final z:J = 0x1L


# instance fields
.field public a:Ljava/lang/String;

.field public b:LZ6/n;

.field public c:J

.field public d:Z

.field public final e:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final f:Ljava/lang/Runnable;

.field public g:Landroid/app/Dialog;

.field public final h:Ljava/lang/Runnable;

.field public final i:Lcom/auraudio/music/Activity/UsbHidActivity$m;

.field public j:Lcom/auraudio/music/Activity/UsbHidActivity$l;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auraudio/music/Activity/UsbHidActivity;->I:Ljava/util/Map;

    .line 7
    .line 8
    const-string v0, "xeno"

    .line 9
    .line 10
    const-wide/16 v1, 0x1

    .line 11
    .line 12
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/Activity/UsbHidActivity;->o4(Ljava/lang/String;J)V

    .line 13
    .line 14
    .line 15
    const-string v0, "fd5"

    .line 16
    .line 17
    const-wide/16 v3, 0x1f

    .line 18
    .line 19
    invoke-static {v0, v3, v4}, Lcom/auraudio/music/Activity/UsbHidActivity;->o4(Ljava/lang/String;J)V

    .line 20
    .line 21
    .line 22
    const-string v0, "fc5"

    .line 23
    .line 24
    const-wide/16 v3, 0x11

    .line 25
    .line 26
    invoke-static {v0, v3, v4}, Lcom/auraudio/music/Activity/UsbHidActivity;->o4(Ljava/lang/String;J)V

    .line 27
    .line 28
    .line 29
    const-string v0, "sonata bhd"

    .line 30
    .line 31
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/Activity/UsbHidActivity;->o4(Ljava/lang/String;J)V

    .line 32
    .line 33
    .line 34
    const-string v0, "tempotec"

    .line 35
    .line 36
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/Activity/UsbHidActivity;->o4(Ljava/lang/String;J)V

    .line 37
    .line 38
    .line 39
    const-string v0, "fc4"

    .line 40
    .line 41
    invoke-static {v0, v3, v4}, Lcom/auraudio/music/Activity/UsbHidActivity;->o4(Ljava/lang/String;J)V

    .line 42
    .line 43
    .line 44
    const-string v0, "fc6"

    .line 45
    .line 46
    const-wide/16 v1, 0x0

    .line 47
    .line 48
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/Activity/UsbHidActivity;->o4(Ljava/lang/String;J)V

    .line 49
    .line 50
    .line 51
    const-string v0, "fc6ii"

    .line 52
    .line 53
    invoke-static {v0, v3, v4}, Lcom/auraudio/music/Activity/UsbHidActivity;->o4(Ljava/lang/String;J)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "UsbHidActivity-> "

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->a:Ljava/lang/String;

    .line 7
    .line 8
    const-wide/16 v0, 0x0

    .line 9
    .line 10
    iput-wide v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->c:J

    .line 11
    .line 12
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 19
    .line 20
    new-instance v0, Lcom/auraudio/music/Activity/UsbHidActivity$c;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/UsbHidActivity$c;-><init>(Lcom/auraudio/music/Activity/UsbHidActivity;)V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->f:Ljava/lang/Runnable;

    .line 26
    .line 27
    new-instance v0, Lcom/auraudio/music/Activity/e4;

    .line 28
    .line 29
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/e4;-><init>(Lcom/auraudio/music/Activity/UsbHidActivity;)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->h:Ljava/lang/Runnable;

    .line 33
    .line 34
    invoke-static {}, Lcom/auraudio/music/Activity/UsbHidActivity$m;->a()Lcom/auraudio/music/Activity/UsbHidActivity$m;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->i:Lcom/auraudio/music/Activity/UsbHidActivity$m;

    .line 39
    .line 40
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/Activity/UsbHidActivity;Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/UsbHidActivity;->h4(Landroid/widget/CompoundButton;Z)V

    return-void
.end method

.method public static synthetic B3(Lcom/auraudio/music/Activity/UsbHidActivity;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/UsbHidActivity;->c4(Z)V

    return-void
.end method

.method public static synthetic C3(Lcom/auraudio/music/Activity/UsbHidActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/UsbHidActivity;->b4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic D3(Lcom/auraudio/music/Activity/UsbHidActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/UsbHidActivity;->g4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic E3(Lcom/auraudio/music/Activity/UsbHidActivity;Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/UsbHidActivity;->i4(Landroid/content/DialogInterface;I)V

    return-void
.end method

.method public static synthetic F3(Lcom/auraudio/music/Activity/UsbHidActivity;Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/UsbHidActivity;->j4(Landroid/content/DialogInterface;I)V

    return-void
.end method

.method public static synthetic G3(Lcom/auraudio/music/Activity/UsbHidActivity;Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/UsbHidActivity;->a4(Landroid/widget/CompoundButton;Z)V

    return-void
.end method

.method public static synthetic H3(Lcom/auraudio/music/Activity/UsbHidActivity;)LZ6/n;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->b:LZ6/n;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic I3(Lcom/auraudio/music/Activity/UsbHidActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/UsbHidActivity;->m4()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic J3(Lcom/auraudio/music/Activity/UsbHidActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/UsbHidActivity;->Y3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic K3(Lcom/auraudio/music/Activity/UsbHidActivity;)Ljava/util/concurrent/atomic/AtomicBoolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic L3(Lcom/auraudio/music/Activity/UsbHidActivity;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic M3(Lcom/auraudio/music/Activity/UsbHidActivity;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/UsbHidActivity;->X3(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic N3(Lcom/auraudio/music/Activity/UsbHidActivity;)Lcom/auraudio/music/Activity/UsbHidActivity$m;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->i:Lcom/auraudio/music/Activity/UsbHidActivity$m;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic O3(Lcom/auraudio/music/Activity/UsbHidActivity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->d:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic P3(Lcom/auraudio/music/Activity/UsbHidActivity;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->c:J

    .line 2
    .line 3
    return-wide p1
.end method

.method public static synthetic Q3(Lcom/auraudio/music/Activity/UsbHidActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/UsbHidActivity;->n4()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic R3(Lcom/auraudio/music/Activity/UsbHidActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/UsbHidActivity;->p4()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic S3(Lcom/auraudio/music/Activity/UsbHidActivity;)Lcom/auraudio/music/Activity/UsbHidActivity$l;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->j:Lcom/auraudio/music/Activity/UsbHidActivity$l;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic T3(Lcom/auraudio/music/Activity/UsbHidActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/UsbHidActivity;->V3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic b4(Landroid/view/View;)V
    .locals 1

    .line 1
    const/4 p1, 0x1

    .line 2
    const/4 v0, 0x0

    .line 3
    invoke-static {p0, v0, p1}, Lcom/auraudio/music/Activity/PEQActivity;->T5(Landroid/content/Context;Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic d4(Lcom/auraudio/music/ui/widgets/UserInfoItem3;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->getInfo()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {p1, p0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static synthetic e4(Lcom/auraudio/music/ui/widgets/UserInfoItem3;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->getInfo()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {p1, p0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private synthetic f4(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->b:LZ6/n;

    .line 2
    .line 3
    invoke-virtual {p1}, LZ6/n;->Q0()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string v0, "Not initialized yet"

    .line 14
    .line 15
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->i:Lcom/auraudio/music/Activity/UsbHidActivity$m;

    .line 20
    .line 21
    iget p1, p1, Lcom/auraudio/music/Activity/UsbHidActivity$m;->c:I

    .line 22
    .line 23
    invoke-static {p0, p1}, Lcom/auraudio/music/Activity/Activity3/UsbhidPowerModeActivity;->L3(Landroid/content/Context;I)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method private synthetic g4(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->b:LZ6/n;

    .line 2
    .line 3
    invoke-virtual {p1}, LZ6/n;->Q0()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string v0, "Not initialized yet"

    .line 14
    .line 15
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->i:Lcom/auraudio/music/Activity/UsbHidActivity$m;

    .line 20
    .line 21
    iget p1, p1, Lcom/auraudio/music/Activity/UsbHidActivity$m;->f:I

    .line 22
    .line 23
    invoke-static {p0, p1}, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;->L3(Landroid/content/Context;I)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method private initUI()V
    .locals 8

    .line 1
    const v0, 0x7f0a07d2

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 9
    .line 10
    new-instance v1, Lcom/auraudio/music/Activity/h4;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/h4;-><init>(Lcom/auraudio/music/Activity/UsbHidActivity;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 16
    .line 17
    .line 18
    const v0, 0x7f0a03e9

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/ImageButton;

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 29
    .line 30
    .line 31
    const v1, 0x7f1300fa

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 42
    .line 43
    .line 44
    const v0, 0x7f0a094a

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Lcom/auraudio/music/ui/widgets/MarqueeTextView;

    .line 52
    .line 53
    const v1, 0x7f130760

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 57
    .line 58
    .line 59
    const v0, 0x7f0a0228

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    const v1, 0x7f0a09ad

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    const v2, 0x7f0a0227

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 87
    .line 88
    .line 89
    const v0, 0x7f0a0a04

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    check-cast v0, Landroid/widget/SeekBar;

    .line 97
    .line 98
    new-instance v1, Lcom/auraudio/music/Activity/UsbHidActivity$d;

    .line 99
    .line 100
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/UsbHidActivity$d;-><init>(Lcom/auraudio/music/Activity/UsbHidActivity;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0, v1}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 104
    .line 105
    .line 106
    const v0, 0x7f0a04d7

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    const/16 v1, 0x8

    .line 114
    .line 115
    if-eqz v0, :cond_0

    .line 116
    .line 117
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 118
    .line 119
    .line 120
    :cond_0
    const v0, 0x7f0a0995

    .line 121
    .line 122
    .line 123
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 128
    .line 129
    if-eqz v0, :cond_1

    .line 130
    .line 131
    new-instance v2, Lcom/auraudio/music/Activity/i4;

    .line 132
    .line 133
    invoke-direct {v2, v0}, Lcom/auraudio/music/Activity/i4;-><init>(Lcom/auraudio/music/ui/widgets/UserInfoItem3;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 137
    .line 138
    .line 139
    :cond_1
    const v0, 0x7f0a0996

    .line 140
    .line 141
    .line 142
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 147
    .line 148
    if-eqz v0, :cond_2

    .line 149
    .line 150
    new-instance v2, Lcom/auraudio/music/Activity/j4;

    .line 151
    .line 152
    invoke-direct {v2, v0}, Lcom/auraudio/music/Activity/j4;-><init>(Lcom/auraudio/music/ui/widgets/UserInfoItem3;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 156
    .line 157
    .line 158
    :cond_2
    const v0, 0x7f0a0997

    .line 159
    .line 160
    .line 161
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    move-object v4, v0

    .line 166
    check-cast v4, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 167
    .line 168
    if-eqz v4, :cond_3

    .line 169
    .line 170
    new-instance v0, Lcom/auraudio/music/Activity/k4;

    .line 171
    .line 172
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/k4;-><init>(Lcom/auraudio/music/Activity/UsbHidActivity;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v4, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 176
    .line 177
    .line 178
    :cond_3
    const v0, 0x7f0a0998

    .line 179
    .line 180
    .line 181
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    move-object v5, v0

    .line 186
    check-cast v5, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 187
    .line 188
    if-eqz v5, :cond_4

    .line 189
    .line 190
    new-instance v0, Lcom/auraudio/music/Activity/l4;

    .line 191
    .line 192
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/l4;-><init>(Lcom/auraudio/music/Activity/UsbHidActivity;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v5, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 196
    .line 197
    .line 198
    :cond_4
    const v0, 0x7f0a0078

    .line 199
    .line 200
    .line 201
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    move-object v6, v0

    .line 206
    check-cast v6, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 207
    .line 208
    if-eqz v6, :cond_5

    .line 209
    .line 210
    invoke-virtual {v6}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    new-instance v2, Lcom/auraudio/music/Activity/m4;

    .line 215
    .line 216
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/m4;-><init>(Lcom/auraudio/music/Activity/UsbHidActivity;)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v0, v2}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 220
    .line 221
    .line 222
    :cond_5
    const v0, 0x7f0a0079

    .line 223
    .line 224
    .line 225
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    move-object v7, v0

    .line 230
    check-cast v7, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 231
    .line 232
    if-eqz v7, :cond_6

    .line 233
    .line 234
    invoke-virtual {v7}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    const/4 v2, 0x0

    .line 239
    invoke-virtual {v0, v2}, Landroid/view/View;->setEnabled(Z)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {v7}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    new-instance v2, Lcom/auraudio/music/Activity/n4;

    .line 247
    .line 248
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/n4;-><init>(Lcom/auraudio/music/Activity/UsbHidActivity;)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v0, v2}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 252
    .line 253
    .line 254
    :cond_6
    const v0, 0x7f0a08a1

    .line 255
    .line 256
    .line 257
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 262
    .line 263
    if-eqz v0, :cond_7

    .line 264
    .line 265
    const-string v2, ""

    .line 266
    .line 267
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    new-instance v2, Lcom/auraudio/music/Activity/o4;

    .line 271
    .line 272
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/o4;-><init>(Lcom/auraudio/music/Activity/UsbHidActivity;)V

    .line 273
    .line 274
    .line 275
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 276
    .line 277
    .line 278
    :cond_7
    const v0, 0x7f0a04c8

    .line 279
    .line 280
    .line 281
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    const v2, 0x7f0a04c7

    .line 286
    .line 287
    .line 288
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 289
    .line 290
    .line 291
    move-result-object v2

    .line 292
    if-eqz v0, :cond_8

    .line 293
    .line 294
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 295
    .line 296
    .line 297
    :cond_8
    if-eqz v2, :cond_9

    .line 298
    .line 299
    invoke-virtual {v2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 300
    .line 301
    .line 302
    :cond_9
    new-instance v0, Lcom/auraudio/music/Activity/UsbHidActivity$g;

    .line 303
    .line 304
    move-object v2, v0

    .line 305
    move-object v3, p0

    .line 306
    invoke-direct/range {v2 .. v7}, Lcom/auraudio/music/Activity/UsbHidActivity$g;-><init>(Lcom/auraudio/music/Activity/UsbHidActivity;Lcom/auraudio/music/ui/widgets/UserInfoItem3;Lcom/auraudio/music/ui/widgets/UserInfoItem3;Lcom/auraudio/music/ui/widgets/AdavabcedItem3;Lcom/auraudio/music/ui/widgets/AdavabcedItem3;)V

    .line 307
    .line 308
    .line 309
    iput-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->j:Lcom/auraudio/music/Activity/UsbHidActivity$l;

    .line 310
    .line 311
    return-void
.end method

.method public static synthetic l4(Lcom/auraudio/music/ui/widgets/AdavabcedItem3;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static o4(Ljava/lang/String;J)V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/Activity/UsbHidActivity;->I:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/ui/widgets/AdavabcedItem3;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/Activity/UsbHidActivity;->l4(Lcom/auraudio/music/ui/widgets/AdavabcedItem3;)V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/ui/widgets/UserInfoItem3;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Activity/UsbHidActivity;->e4(Lcom/auraudio/music/ui/widgets/UserInfoItem3;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/UsbHidActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/UsbHidActivity;->k4()V

    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/UsbHidActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/UsbHidActivity;->Z3()V

    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/ui/widgets/UserInfoItem3;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Activity/UsbHidActivity;->d4(Lcom/auraudio/music/ui/widgets/UserInfoItem3;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/UsbHidActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/UsbHidActivity;->f4(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public final U3()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->h:Ljava/lang/Runnable;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->h:Ljava/lang/Runnable;

    .line 23
    .line 24
    const-wide/16 v2, 0x1388

    .line 25
    .line 26
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final V3()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->b:LZ6/n;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Activity/UsbHidActivity$j;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/UsbHidActivity$j;-><init>(Lcom/auraudio/music/Activity/UsbHidActivity;)V

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x3

    .line 9
    invoke-virtual {v0, v2, v1}, LZ6/n;->t0(ILZ6/d;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final W3()V
    .locals 4

    .line 1
    new-instance v0, Lcom/auraudio/music/Activity/UsbHidActivity$h;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/UsbHidActivity$h;-><init>(Lcom/auraudio/music/Activity/UsbHidActivity;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->b:LZ6/n;

    .line 7
    .line 8
    invoke-virtual {v1}, LZ6/n;->P0()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->b:LZ6/n;

    .line 15
    .line 16
    invoke-virtual {v1, v0}, LZ6/n;->H0(LZ6/d;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    new-instance v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-direct {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 24
    .line 25
    .line 26
    iget-object v2, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->b:LZ6/n;

    .line 27
    .line 28
    new-instance v3, Lcom/auraudio/music/Activity/UsbHidActivity$i;

    .line 29
    .line 30
    invoke-direct {v3, p0, v1, v0}, Lcom/auraudio/music/Activity/UsbHidActivity$i;-><init>(Lcom/auraudio/music/Activity/UsbHidActivity;Ljava/util/concurrent/atomic/AtomicBoolean;LZ6/d;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2, v3}, LZ6/n;->s0(LZ6/d;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final X3(Ljava/lang/String;)V
    .locals 5

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    sget-object v0, Lcom/auraudio/music/Activity/UsbHidActivity;->I:Ljava/util/Map;

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const/4 v1, 0x0

    .line 18
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_2

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    check-cast v2, Ljava/util/Map$Entry;

    .line 29
    .line 30
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    check-cast v3, Ljava/lang/CharSequence;

    .line 35
    .line 36
    invoke-virtual {p1, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-eqz v3, :cond_0

    .line 41
    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    check-cast v3, Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-le v3, v4, :cond_0

    .line 59
    .line 60
    :cond_1
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    check-cast v1, Ljava/lang/String;

    .line 65
    .line 66
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    check-cast v2, Ljava/lang/Long;

    .line 71
    .line 72
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 73
    .line 74
    .line 75
    move-result-wide v2

    .line 76
    iput-wide v2, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->c:J

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_2
    return-void
.end method

.method public final Y3()V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/Activity/UsbHidActivity$k;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/UsbHidActivity$k;-><init>(Lcom/auraudio/music/Activity/UsbHidActivity;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->b:LZ6/n;

    .line 7
    .line 8
    invoke-virtual {v1, v0}, LZ6/n;->B0(LZ6/d;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final Z3()V
    .locals 4

    .line 1
    const-string v0, "..."

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->showLoaddingDialog(Ljava/lang/String;Z)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/UsbHidActivity;->U3()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->b:LZ6/n;

    .line 11
    .line 12
    invoke-virtual {v0}, LZ6/n;->Q0()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/UsbHidActivity;->m4()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-object v1, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->f:Ljava/lang/Runnable;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 33
    .line 34
    .line 35
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iget-object v1, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->f:Ljava/lang/Runnable;

    .line 44
    .line 45
    const-wide/16 v2, 0x7d0

    .line 46
    .line 47
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public final synthetic a4(Landroid/widget/CompoundButton;Z)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->d:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p1, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->b:LZ6/n;

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/Activity/UsbHidActivity$f;

    .line 13
    .line 14
    invoke-direct {v1, p0, p2, p1}, Lcom/auraudio/music/Activity/UsbHidActivity$f;-><init>(Lcom/auraudio/music/Activity/UsbHidActivity;ILandroid/widget/CompoundButton;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p2, v1}, LZ6/n;->u1(ILZ6/q;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final synthetic c4(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic h4(Landroid/widget/CompoundButton;Z)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->b:LZ6/n;

    .line 2
    .line 3
    new-instance v0, Lcom/auraudio/music/Activity/UsbHidActivity$e;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/Activity/UsbHidActivity$e;-><init>(Lcom/auraudio/music/Activity/UsbHidActivity;I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, p2, v0}, LZ6/n;->t1(ILZ6/q;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic i4(Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final synthetic j4(Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/UsbHidActivity;->Z3()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final synthetic k4()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->g:Landroid/app/Dialog;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 9
    .line 10
    .line 11
    :cond_0
    new-instance v0, Landroid/app/AlertDialog$Builder;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    const-string v1, ""

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const v1, 0x7f13059e

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setMessage(I)Landroid/app/AlertDialog$Builder;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v1, Lcom/auraudio/music/Activity/f4;

    .line 30
    .line 31
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/f4;-><init>(Lcom/auraudio/music/Activity/UsbHidActivity;)V

    .line 32
    .line 33
    .line 34
    const v2, 0x7f1300ec

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v2, v1}, Landroid/app/AlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    new-instance v1, Lcom/auraudio/music/Activity/g4;

    .line 42
    .line 43
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/g4;-><init>(Lcom/auraudio/music/Activity/UsbHidActivity;)V

    .line 44
    .line 45
    .line 46
    const v2, 0x7f1305ab

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v2, v1}, Landroid/app/AlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iput-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->g:Landroid/app/Dialog;

    .line 58
    .line 59
    return-void
.end method

.method public final m4()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/UsbHidActivity;->r4()V

    .line 13
    .line 14
    .line 15
    const v0, 0x7f0a0079

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    new-instance v1, Lcom/auraudio/music/Activity/p4;

    .line 27
    .line 28
    invoke-direct {v1, v0}, Lcom/auraudio/music/Activity/p4;-><init>(Lcom/auraudio/music/ui/widgets/AdavabcedItem3;)V

    .line 29
    .line 30
    .line 31
    invoke-static {v1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/UsbHidActivity;->W3()V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final n4()V
    .locals 14

    .line 1
    const v0, 0x7f0a09ad

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const v1, 0x7f0a0997

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const v2, 0x7f0a0998

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const v3, 0x7f0a0078

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    const v4, 0x7f0a08a1

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v4}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    const v5, 0x7f0a0079

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, v5}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    const/16 v6, 0x8

    .line 44
    .line 45
    const/4 v7, 0x0

    .line 46
    const-wide/16 v8, 0x0

    .line 47
    .line 48
    if-eqz v0, :cond_1

    .line 49
    .line 50
    iget-wide v10, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->c:J

    .line 51
    .line 52
    const-wide/16 v12, 0x100

    .line 53
    .line 54
    and-long/2addr v10, v12

    .line 55
    cmp-long v12, v10, v8

    .line 56
    .line 57
    if-eqz v12, :cond_0

    .line 58
    .line 59
    const/4 v10, 0x0

    .line 60
    goto :goto_0

    .line 61
    :cond_0
    const/16 v10, 0x8

    .line 62
    .line 63
    :goto_0
    invoke-virtual {v0, v10}, Landroid/view/View;->setVisibility(I)V

    .line 64
    .line 65
    .line 66
    :cond_1
    if-eqz v1, :cond_3

    .line 67
    .line 68
    iget-wide v10, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->c:J

    .line 69
    .line 70
    const-wide/16 v12, 0x2

    .line 71
    .line 72
    and-long/2addr v10, v12

    .line 73
    cmp-long v0, v10, v8

    .line 74
    .line 75
    if-eqz v0, :cond_2

    .line 76
    .line 77
    const/4 v0, 0x0

    .line 78
    goto :goto_1

    .line 79
    :cond_2
    const/16 v0, 0x8

    .line 80
    .line 81
    :goto_1
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 82
    .line 83
    .line 84
    :cond_3
    if-eqz v3, :cond_5

    .line 85
    .line 86
    iget-wide v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->c:J

    .line 87
    .line 88
    const-wide/16 v10, 0x4

    .line 89
    .line 90
    and-long/2addr v0, v10

    .line 91
    cmp-long v10, v0, v8

    .line 92
    .line 93
    if-eqz v10, :cond_4

    .line 94
    .line 95
    const/4 v0, 0x0

    .line 96
    goto :goto_2

    .line 97
    :cond_4
    const/16 v0, 0x8

    .line 98
    .line 99
    :goto_2
    invoke-virtual {v3, v0}, Landroid/view/View;->setVisibility(I)V

    .line 100
    .line 101
    .line 102
    :cond_5
    if-eqz v4, :cond_7

    .line 103
    .line 104
    iget-wide v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->c:J

    .line 105
    .line 106
    const-wide/16 v10, 0x1

    .line 107
    .line 108
    and-long/2addr v0, v10

    .line 109
    cmp-long v3, v0, v8

    .line 110
    .line 111
    if-eqz v3, :cond_6

    .line 112
    .line 113
    const/4 v0, 0x0

    .line 114
    goto :goto_3

    .line 115
    :cond_6
    const/16 v0, 0x8

    .line 116
    .line 117
    :goto_3
    invoke-virtual {v4, v0}, Landroid/view/View;->setVisibility(I)V

    .line 118
    .line 119
    .line 120
    :cond_7
    if-eqz v2, :cond_9

    .line 121
    .line 122
    iget-wide v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->c:J

    .line 123
    .line 124
    const-wide/16 v3, 0x8

    .line 125
    .line 126
    and-long/2addr v0, v3

    .line 127
    cmp-long v3, v0, v8

    .line 128
    .line 129
    if-eqz v3, :cond_8

    .line 130
    .line 131
    const/4 v0, 0x0

    .line 132
    goto :goto_4

    .line 133
    :cond_8
    const/16 v0, 0x8

    .line 134
    .line 135
    :goto_4
    invoke-virtual {v2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 136
    .line 137
    .line 138
    :cond_9
    if-eqz v5, :cond_b

    .line 139
    .line 140
    iget-wide v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->c:J

    .line 141
    .line 142
    const-wide/16 v2, 0x10

    .line 143
    .line 144
    and-long/2addr v0, v2

    .line 145
    cmp-long v2, v0, v8

    .line 146
    .line 147
    if-eqz v2, :cond_a

    .line 148
    .line 149
    const/4 v6, 0x0

    .line 150
    :cond_a
    invoke-virtual {v5, v6}, Landroid/view/View;->setVisibility(I)V

    .line 151
    .line 152
    .line 153
    :cond_b
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0a03e9

    .line 6
    .line 7
    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const v0, 0x7f0a09ad

    .line 15
    .line 16
    .line 17
    if-ne p1, v0, :cond_1

    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->b:LZ6/n;

    .line 20
    .line 21
    invoke-virtual {p1}, LZ6/n;->f1()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const v0, 0x7f0a0228

    .line 26
    .line 27
    .line 28
    if-ne p1, v0, :cond_2

    .line 29
    .line 30
    const p1, 0x7f0a071a

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Landroid/widget/EditText;

    .line 38
    .line 39
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    const v0, 0x7f0a0197

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    check-cast v0, Landroid/widget/EditText;

    .line 55
    .line 56
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    const v1, 0x7f0a07a5

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    check-cast v1, Landroid/widget/EditText;

    .line 72
    .line 73
    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    iget-object v2, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->b:LZ6/n;

    .line 82
    .line 83
    new-instance v3, Lcom/auraudio/music/Activity/UsbHidActivity$a;

    .line 84
    .line 85
    invoke-direct {v3, p0}, Lcom/auraudio/music/Activity/UsbHidActivity$a;-><init>(Lcom/auraudio/music/Activity/UsbHidActivity;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v2, p1, v0, v1, v3}, LZ6/n;->M1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LZ6/q;)V

    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_2
    const v0, 0x7f0a0227

    .line 93
    .line 94
    .line 95
    if-ne p1, v0, :cond_3

    .line 96
    .line 97
    const p1, 0x7f0a06ea

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    check-cast p1, Landroid/widget/TextView;

    .line 105
    .line 106
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->b:LZ6/n;

    .line 107
    .line 108
    new-instance v1, Lcom/auraudio/music/Activity/UsbHidActivity$b;

    .line 109
    .line 110
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Activity/UsbHidActivity$b;-><init>(Lcom/auraudio/music/Activity/UsbHidActivity;Landroid/widget/TextView;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0, v1}, LZ6/n;->L1(LZ6/d;)V

    .line 114
    .line 115
    .line 116
    :cond_3
    :goto_0
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const v0, 0x7f0603c6

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->getColorMethods(I)I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    iput v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->navbarColor:I

    .line 9
    .line 10
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 11
    .line 12
    .line 13
    const p1, 0x7f0d02e9

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 17
    .line 18
    .line 19
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->b:LZ6/n;

    .line 24
    .line 25
    invoke-direct {p0}, Lcom/auraudio/music/Activity/UsbHidActivity;->initUI()V

    .line 26
    .line 27
    .line 28
    const p1, 0x7f0a09e9

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 36
    .line 37
    .line 38
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1, p0}, Lcom/hiby/music/sdk/MediaPlayer;->regeristerUsbHiDDevicesConnectedLisenter(Lcom/hiby/music/sdk/UsbHiDDevicesConnectedLisenter;)V

    .line 43
    .line 44
    .line 45
    invoke-static {}, Lcom/auraudio/music/Presenter/UsbHidHelper;->getInstance()Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    new-instance v0, Lcom/auraudio/music/Activity/d4;

    .line 50
    .line 51
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/d4;-><init>(Lcom/auraudio/music/Activity/UsbHidActivity;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->addOnUsbPreparedListener(Lcom/hiby/music/sdk/MediaPlayer$OnUsbPreparedListener;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/UsbHidActivity;->q4()V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/UsbHidActivity;->n4()V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, p0}, Lcom/hiby/music/sdk/MediaPlayer;->unregesisterUsbHiDDevicesConnectedLisenter(Lcom/hiby/music/sdk/UsbHiDDevicesConnectedLisenter;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/Presenter/UsbHidHelper;->getInstance()Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Lcom/auraudio/music/Activity/d4;

    .line 16
    .line 17
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/d4;-><init>(Lcom/auraudio/music/Activity/UsbHidActivity;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->removeOnUsbPreparedListener(Lcom/hiby/music/sdk/MediaPlayer$OnUsbPreparedListener;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public onResume()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/UsbHidActivity;->Z3()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onUsbHidDeviceAttached(Landroid/hardware/usb/UsbDevice;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/UsbHidActivity;->Z3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onUsbdDeviceDetached()V
    .locals 3

    .line 1
    const v0, 0x7f0a0995

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 9
    .line 10
    const v1, 0x7f0a0996

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const v2, 0x7f13075e

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    if-eqz v1, :cond_1

    .line 32
    .line 33
    const v0, 0x7f130737

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :cond_1
    const-wide/16 v0, 0x0

    .line 44
    .line 45
    iput-wide v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->c:J

    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/UsbHidActivity;->n4()V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public final p4()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->h:Ljava/lang/Runnable;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final q4()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lcom/auraudio/music/skinloader/a;->o()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-static {p0, v0, v1}, Lcom/auraudio/music/tools/SystemBarCompat;->setStatusBarColorCompat(Landroid/app/Activity;IZ)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final r4()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->j:Lcom/auraudio/music/Activity/UsbHidActivity$l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Activity/UsbHidActivity;->b:LZ6/n;

    .line 6
    .line 7
    invoke-virtual {v1}, LZ6/n;->C0()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v0, v1}, Lcom/auraudio/music/Activity/UsbHidActivity$l;->c(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method
