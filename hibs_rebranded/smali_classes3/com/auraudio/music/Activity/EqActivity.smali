.class public Lcom/auraudio/music/Activity/EqActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/widgets/MyEgualizerBar3$c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/EqActivity$r;,
        Lcom/auraudio/music/Activity/EqActivity$o;,
        Lcom/auraudio/music/Activity/EqActivity$p;,
        Lcom/auraudio/music/Activity/EqActivity$q;
    }
.end annotation


# static fields
.field public static C2:[F = null

.field public static I2:[F = null

.field public static final I4:I = 0x5

.field public static final R4:I = 0x20

.field public static R8:J = 0x0L

.field public static V2:[F = null

.field public static V3:[F = null

.field public static b4:[F = null

.field public static h3:[F = null

.field public static h4:[F = null

.field public static final h5:I = 0x14d

.field public static final h6:Ljava/lang/String; = "eqData"

.field public static q3:[F = null

.field public static final y2:Ljava/lang/String; = "equalizer"


# instance fields
.field public C:Landroid/view/View;

.field public C1:Landroid/widget/ImageView;

.field public D:Landroid/view/View;

.field public E:Landroid/view/View;

.field public H:Landroid/view/View;

.field public I:Landroid/view/View;

.field public I1:Landroid/widget/TextView;

.field public K:Landroid/view/View;

.field public L:Landroid/view/View;

.field public M:Lcom/kyleduo/switchbutton/SwitchButton;

.field public O:Landroid/widget/ImageView;

.field public Q:Landroid/widget/ImageView;

.field public T:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;",
            ">;"
        }
    .end annotation
.end field

.field public T1:Landroid/widget/ImageButton;

.field public V1:Landroid/widget/RelativeLayout;

.field public X:[Ljava/lang/String;

.field public Y:[F

.field public Z:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "[F>;"
        }
    .end annotation
.end field

.field public a:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

.field public b:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

.field public b1:Lcom/auraudio/music/Activity/EqActivity$q;

.field public b2:Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;

.field public c:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

.field public d:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

.field public e:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

.field public f:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

.field public g:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

.field public g1:Lcom/auraudio/music/ui/widgets/MyHofizontalScrollView;

.field public g2:I

.field public h:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

.field public h1:Lcom/auraudio/music/ui/widgets/BezierCurveChart;

.field public h2:I

.field public i:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

.field public j:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

.field public k:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

.field public k0:[F

.field public k1:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;",
            ">;"
        }
    .end annotation
.end field

.field public l:Landroid/view/View;

.field public m:Landroid/view/View;

.field public n:Landroid/view/View;

.field public o:Landroid/view/View;

.field public p:Landroid/view/View;

.field public p1:[Ljava/lang/String;

.field public p2:Z

.field public q:Landroid/view/View;

.field public q1:[Ljava/lang/String;

.field public q2:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

.field public r:Landroid/view/View;

.field public s:Landroid/view/View;

.field public t:Landroid/view/View;

.field public u:Landroid/view/View;

.field public v:Landroid/view/View;

.field public w:Landroid/view/View;

.field public x:Landroid/view/View;

.field public x1:Landroid/view/View;

.field public x2:Landroid/app/Dialog;

.field public y:Landroid/view/View;

.field public y1:Landroid/view/View;

.field public z:Landroid/view/View;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/16 v0, 0xb

    .line 2
    .line 3
    new-array v1, v0, [F

    .line 4
    .line 5
    fill-array-data v1, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v1, Lcom/auraudio/music/Activity/EqActivity;->C2:[F

    .line 9
    .line 10
    new-array v1, v0, [F

    .line 11
    .line 12
    fill-array-data v1, :array_1

    .line 13
    .line 14
    .line 15
    sput-object v1, Lcom/auraudio/music/Activity/EqActivity;->I2:[F

    .line 16
    .line 17
    new-array v1, v0, [F

    .line 18
    .line 19
    fill-array-data v1, :array_2

    .line 20
    .line 21
    .line 22
    sput-object v1, Lcom/auraudio/music/Activity/EqActivity;->V2:[F

    .line 23
    .line 24
    new-array v1, v0, [F

    .line 25
    .line 26
    fill-array-data v1, :array_3

    .line 27
    .line 28
    .line 29
    sput-object v1, Lcom/auraudio/music/Activity/EqActivity;->h3:[F

    .line 30
    .line 31
    new-array v1, v0, [F

    .line 32
    .line 33
    fill-array-data v1, :array_4

    .line 34
    .line 35
    .line 36
    sput-object v1, Lcom/auraudio/music/Activity/EqActivity;->q3:[F

    .line 37
    .line 38
    new-array v1, v0, [F

    .line 39
    .line 40
    fill-array-data v1, :array_5

    .line 41
    .line 42
    .line 43
    sput-object v1, Lcom/auraudio/music/Activity/EqActivity;->V3:[F

    .line 44
    .line 45
    new-array v1, v0, [F

    .line 46
    .line 47
    fill-array-data v1, :array_6

    .line 48
    .line 49
    .line 50
    sput-object v1, Lcom/auraudio/music/Activity/EqActivity;->b4:[F

    .line 51
    .line 52
    new-array v0, v0, [F

    .line 53
    .line 54
    fill-array-data v0, :array_7

    .line 55
    .line 56
    .line 57
    sput-object v0, Lcom/auraudio/music/Activity/EqActivity;->h4:[F

    .line 58
    .line 59
    return-void

    .line 60
    nop

    .line 61
    :array_0
    .array-data 4
        -0x3f400000    # -6.0f
        -0x40000000    # -2.0f
        0x0
        0x40000000    # 2.0f
        0x3f800000    # 1.0f
        0x0
        0x0
        0x0
        0x0
        -0x40000000    # -2.0f
        -0x3f800000    # -4.0f
    .end array-data

    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    :array_1
    .array-data 4
        -0x3f400000    # -6.0f
        0x0
        0x41000000    # 8.0f
        0x41000000    # 8.0f
        0x40800000    # 4.0f
        0x0
        0x0
        0x0
        0x0
        0x40000000    # 2.0f
        0x40000000    # 2.0f
    .end array-data

    :array_2
    .array-data 4
        -0x3f400000    # -6.0f
        -0x40000000    # -2.0f
        0x40400000    # 3.0f
        0x40800000    # 4.0f
        0x3f800000    # 1.0f
        -0x40000000    # -2.0f
        -0x40000000    # -2.0f
        0x0
        0x0
        0x40800000    # 4.0f
        0x40800000    # 4.0f
    .end array-data

    :array_3
    .array-data 4
        -0x3f400000    # -6.0f
        0x0
        0x0
        0x0
        0x40800000    # 4.0f
        0x40800000    # 4.0f
        0x40800000    # 4.0f
        0x0
        0x40000000    # 2.0f
        0x40400000    # 3.0f
        0x40800000    # 4.0f
    .end array-data

    :array_4
    .array-data 4
        -0x3f400000    # -6.0f
        -0x3f400000    # -6.0f
        0x0
        0x0
        0x0
        0x0
        0x0
        0x40000000    # 2.0f
        0x0
        0x40000000    # 2.0f
        0x0
    .end array-data

    :array_5
    .array-data 4
        -0x3f400000    # -6.0f
        0x40400000    # 3.0f
        0x3f800000    # 1.0f
        0x0
        -0x40000000    # -2.0f
        -0x3f800000    # -4.0f
        -0x3f800000    # -4.0f
        -0x40000000    # -2.0f
        0x0
        0x3f800000    # 1.0f
        0x40000000    # 2.0f
    .end array-data

    :array_6
    .array-data 4
        -0x3f400000    # -6.0f
        -0x40000000    # -2.0f
        0x0
        0x40000000    # 2.0f
        0x40800000    # 4.0f
        -0x40000000    # -2.0f
        -0x40000000    # -2.0f
        0x0
        0x0
        0x40800000    # 4.0f
        0x40800000    # 4.0f
    .end array-data

    :array_7
    .array-data 4
        -0x3f400000    # -6.0f
        -0x3f800000    # -4.0f
        0x0
        0x40000000    # 2.0f
        0x3f800000    # 1.0f
        0x0
        0x0
        0x0
        0x0
        -0x3f800000    # -4.0f
        -0x3f400000    # -6.0f
    .end array-data
.end method

.method public constructor <init>()V
    .locals 11

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0xb

    .line 5
    .line 6
    new-array v0, v0, [F

    .line 7
    .line 8
    fill-array-data v0, :array_0

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->Y:[F

    .line 12
    .line 13
    const-string v9, "4K"

    .line 14
    .line 15
    const-string v10, "8K"

    .line 16
    .line 17
    const-string v1, "Amp"

    .line 18
    .line 19
    const-string v2, "31"

    .line 20
    .line 21
    const-string v3, "62"

    .line 22
    .line 23
    const-string v4, "125"

    .line 24
    .line 25
    const-string v5, "250"

    .line 26
    .line 27
    const-string v6, "500"

    .line 28
    .line 29
    const-string v7, "1K"

    .line 30
    .line 31
    const-string v8, "2K"

    .line 32
    .line 33
    filled-new-array/range {v1 .. v10}, [Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iput-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->p1:[Ljava/lang/String;

    .line 38
    .line 39
    const-string v9, "8K"

    .line 40
    .line 41
    const-string v10, "16K"

    .line 42
    .line 43
    const-string v1, "31"

    .line 44
    .line 45
    const-string v2, "62"

    .line 46
    .line 47
    const-string v3, "125"

    .line 48
    .line 49
    const-string v4, "250"

    .line 50
    .line 51
    const-string v5, "500"

    .line 52
    .line 53
    const-string v6, "1K"

    .line 54
    .line 55
    const-string v7, "2K"

    .line 56
    .line 57
    const-string v8, "4K"

    .line 58
    .line 59
    filled-new-array/range {v1 .. v10}, [Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    iput-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->q1:[Ljava/lang/String;

    .line 64
    .line 65
    const/4 v0, 0x0

    .line 66
    iput v0, p0, Lcom/auraudio/music/Activity/EqActivity;->g2:I

    .line 67
    .line 68
    iput v0, p0, Lcom/auraudio/music/Activity/EqActivity;->h2:I

    .line 69
    .line 70
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/EqActivity;->p2:Z

    .line 71
    .line 72
    return-void

    :array_0
    .array-data 4
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
    .end array-data
.end method

.method public static synthetic A3(Lcom/auraudio/music/Activity/EqActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->X4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic A4(Lcom/auraudio/music/Activity/EqActivity;)Lcom/kyleduo/switchbutton/SwitchButton;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/EqActivity;->M:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic B3(Lcom/auraudio/music/Activity/EqActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->u5(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic C3(Lcom/auraudio/music/Activity/EqActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->i5(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic D3(Lcom/auraudio/music/Activity/EqActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->W4(Landroid/view/View;)V

    return-void
.end method

.method private synthetic D5()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->k0:[F

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->f6([F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic E3(Lcom/auraudio/music/Activity/EqActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->x5(Landroid/view/View;)V

    return-void
.end method

.method private E4()V
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 6
    .line 7
    const v2, 0x7f1303fe

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    const/4 v4, 0x0

    .line 15
    const-string v5, "_none_"

    .line 16
    .line 17
    invoke-direct {v1, v5, v3, v4}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->q6(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public static synthetic F3(Lcom/auraudio/music/Activity/EqActivity;LP6/L1;ILcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/EqActivity;->V4(LP6/L1;ILcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic G3(Lcom/auraudio/music/Activity/EqActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->g5(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic H3(Lcom/auraudio/music/Activity/EqActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->c5(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic I3(Lcom/auraudio/music/Activity/EqActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->U4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic J3(Lcom/auraudio/music/Activity/EqActivity;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->b5(Z)V

    return-void
.end method

.method public static synthetic J5(Landroid/widget/CompoundButton;Z)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "soundConfigSaveToServer"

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

.method public static synthetic K3(Lcom/auraudio/music/Activity/EqActivity;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->E5(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic K5(Landroid/widget/CheckBox;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    xor-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic L3(Lcom/auraudio/music/Activity/EqActivity;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->H5(Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;)V

    return-void
.end method

.method public static synthetic M3(Lcom/auraudio/music/Activity/EqActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->s5(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic N3(Lcom/auraudio/music/Activity/EqActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->T4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic O3(Lcom/auraudio/music/Activity/EqActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/EqActivity;->N5()V

    return-void
.end method

.method private O4()V
    .locals 5

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    sget-wide v2, Lcom/auraudio/music/Activity/EqActivity;->R8:J

    .line 6
    .line 7
    sub-long/2addr v0, v2

    .line 8
    const-wide/16 v2, 0xfa0

    .line 9
    .line 10
    cmp-long v4, v0, v2

    .line 11
    .line 12
    if-gtz v4, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    sput-wide v0, Lcom/auraudio/music/Activity/EqActivity;->R8:J

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    const-string v1, "eqData"

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 35
    .line 36
    if-nez v0, :cond_2

    .line 37
    .line 38
    return-void

    .line 39
    :cond_2
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->S5(Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public static synthetic O5(Lcom/auraudio/music/Activity/EqActivity$p;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/auraudio/music/Activity/EqActivity$p;->onReset()V

    .line 4
    .line 5
    .line 6
    :cond_0
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic P3(Lcom/auraudio/music/Activity/EqActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->l5(Landroid/view/View;)V

    return-void
.end method

.method private P4(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 5

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isSystem()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_9

    .line 6
    .line 7
    const v0, 0x7f130277

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/4 v1, -0x1

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    const/4 v0, 0x6

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v0, -0x1

    .line 28
    :goto_0
    const v2, 0x7f130271

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_1

    .line 44
    .line 45
    const/4 v0, 0x1

    .line 46
    :cond_1
    const v2, 0x7f130272

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-eqz v2, :cond_2

    .line 62
    .line 63
    const/4 v0, 0x2

    .line 64
    :cond_2
    const v2, 0x7f130275

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    if-eqz v2, :cond_3

    .line 80
    .line 81
    const/4 v0, 0x4

    .line 82
    :cond_3
    const v2, 0x7f130279

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    if-eqz v2, :cond_4

    .line 98
    .line 99
    const/4 v0, 0x7

    .line 100
    :cond_4
    const v2, 0x7f130274

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    if-eqz v2, :cond_5

    .line 116
    .line 117
    const/4 v0, 0x3

    .line 118
    :cond_5
    const v2, 0x7f130276

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v2

    .line 133
    if-eqz v2, :cond_6

    .line 134
    .line 135
    const/4 v0, 0x5

    .line 136
    :cond_6
    const v2, 0x7f13027b

    .line 137
    .line 138
    .line 139
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result p1

    .line 151
    if-eqz p1, :cond_7

    .line 152
    .line 153
    const/16 v0, 0x8

    .line 154
    .line 155
    :cond_7
    if-ne v0, v1, :cond_8

    .line 156
    .line 157
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    const-string v0, "unknown"

    .line 162
    .line 163
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    return-void

    .line 167
    :cond_8
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->d6(I)V

    .line 168
    .line 169
    .line 170
    invoke-direct {p0}, Lcom/auraudio/music/Activity/EqActivity;->updateDatas()V

    .line 171
    .line 172
    .line 173
    return-void

    .line 174
    :cond_9
    const/4 v0, 0x0

    .line 175
    :try_start_0
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    .line 176
    .line 177
    .line 178
    move-result v1

    .line 179
    if-eqz v1, :cond_a

    .line 180
    .line 181
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getConfigData()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v2

    .line 189
    const-class v3, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 190
    .line 191
    invoke-virtual {v1, v2, v3}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    check-cast v1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 196
    .line 197
    goto :goto_1

    .line 198
    :catchall_0
    move-exception v1

    .line 199
    goto :goto_2

    .line 200
    :cond_a
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    const-string v2, "KEY_EQ"

    .line 205
    .line 206
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v3

    .line 210
    new-instance v4, Lcom/auraudio/music/Activity/EqActivity$a;

    .line 211
    .line 212
    invoke-direct {v4, p0}, Lcom/auraudio/music/Activity/EqActivity$a;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v1, v2, v3, v4}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getPluginDataValue(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/reflect/TypeToken;)Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v1

    .line 219
    check-cast v1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 220
    .line 221
    :goto_1
    iget-object v0, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;->value:[F

    .line 222
    .line 223
    if-nez v0, :cond_b

    .line 224
    .line 225
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    invoke-virtual {v1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->newNoneEqData()Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    iget-object v0, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;->value:[F
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 234
    .line 235
    goto :goto_3

    .line 236
    :goto_2
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 237
    .line 238
    .line 239
    :cond_b
    :goto_3
    if-eqz v0, :cond_c

    .line 240
    .line 241
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->e6([F)V

    .line 242
    .line 243
    .line 244
    invoke-direct {p0}, Lcom/auraudio/music/Activity/EqActivity;->updateDatas()V

    .line 245
    .line 246
    .line 247
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->q6(Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object p1

    .line 262
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    goto :goto_4

    .line 266
    :cond_c
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 267
    .line 268
    .line 269
    move-result-object p1

    .line 270
    const-string v0, "data invalid"

    .line 271
    .line 272
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 273
    .line 274
    .line 275
    :goto_4
    return-void
.end method

.method public static synthetic P5(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic Q3(Lcom/auraudio/music/Activity/EqActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->m5(Landroid/view/View;)V

    return-void
.end method

.method private Q4()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->T1:Landroid/widget/ImageButton;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->r4(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->M:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->r4(Landroid/view/View;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->y1:Landroid/view/View;

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->r4(Landroid/view/View;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->x1:Landroid/view/View;

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->r4(Landroid/view/View;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->a:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->r4(Landroid/view/View;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->b:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 27
    .line 28
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->r4(Landroid/view/View;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->c:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 32
    .line 33
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->r4(Landroid/view/View;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->d:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 37
    .line 38
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->r4(Landroid/view/View;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->e:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 42
    .line 43
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->r4(Landroid/view/View;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->f:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 47
    .line 48
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->r4(Landroid/view/View;)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->g:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 52
    .line 53
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->r4(Landroid/view/View;)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->h:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 57
    .line 58
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->r4(Landroid/view/View;)V

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->i:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 62
    .line 63
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->r4(Landroid/view/View;)V

    .line 64
    .line 65
    .line 66
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->j:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 67
    .line 68
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->r4(Landroid/view/View;)V

    .line 69
    .line 70
    .line 71
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->k:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 72
    .line 73
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->r4(Landroid/view/View;)V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public static synthetic R3(Lcom/auraudio/music/Activity/EqActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->e5(Landroid/view/View;)V

    return-void
.end method

.method private R4()V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/Activity/EqActivity$i;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/EqActivity$i;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->b2:Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;

    .line 7
    .line 8
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->b2:Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->setPlayMusicChangeLisener(Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public static synthetic S3(Lcom/auraudio/music/Activity/EqActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->y5(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic T3(Lcom/auraudio/music/Activity/EqActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->q5(Landroid/view/View;)V

    return-void
.end method

.method private T5(Ljava/lang/String;)V
    .locals 1

    .line 1
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/qr/QrManager;->decodeQrcodeByDecoder(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->S5(Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catch_0
    move-exception p1

    .line 16
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const v0, 0x7f13026c

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    return-void
.end method

.method public static synthetic U3(Lcom/auraudio/music/Activity/EqActivity;Ljava/io/File;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/EqActivity;->I5(Ljava/io/File;Ljava/lang/String;)V

    return-void
.end method

.method private synthetic U4(Landroid/view/View;)V
    .locals 3

    .line 1
    new-instance p1, Lcom/auraudio/music/Activity/EqActivity$k;

    .line 2
    .line 3
    invoke-direct {p1, p0}, Lcom/auraudio/music/Activity/EqActivity$k;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedEQSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/16 v1, 0x14d

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-static {p0, v2, p1, v0, v1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->h4(Landroid/app/Activity;ILcom/auraudio/music/Activity/SoundEffectPrefabsActivity$d;Lcom/auraudio/music/soundeffect/SoundEffectConfig;I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public static synthetic V3(Lcom/auraudio/music/Activity/EqActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/EqActivity;->a5()V

    return-void
.end method

.method public static synthetic W3(Lcom/auraudio/music/Activity/EqActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->o5(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic X3(Lcom/auraudio/music/Activity/EqActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->Z4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic Y3(Landroid/widget/CheckBox;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->K5(Landroid/widget/CheckBox;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic Z3(Lcom/auraudio/music/Activity/EqActivity;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/EqActivity;->G5(Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    return-void
.end method

.method public static synthetic a4(Lcom/auraudio/music/Activity/EqActivity;Landroid/view/View;IIII)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p5}, Lcom/auraudio/music/Activity/EqActivity;->z5(Landroid/view/View;IIII)V

    return-void
.end method

.method public static synthetic b4(Lcom/auraudio/music/Activity/EqActivity;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->Q5(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic c4(Lcom/auraudio/music/Activity/EqActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->r5(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic d4(Lcom/auraudio/music/Activity/EqActivity;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/EqActivity;->C5(Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;)V

    return-void
.end method

.method public static synthetic e4(Lcom/auraudio/music/Activity/EqActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->M5(Landroid/view/View;)V

    return-void
.end method

.method private f0(Landroid/graphics/Bitmap;)V
    .locals 2

    .line 1
    invoke-static {}, LO6/s;->h()LO6/s;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f0a072d

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1, p1}, LO6/s;->u(Landroid/view/View;Landroid/graphics/Bitmap;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static synthetic f4(Lcom/auraudio/music/Activity/EqActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->j5(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic g4(Lcom/auraudio/music/Activity/EqActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->f5(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic h4(Lcom/auraudio/music/Activity/EqActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->v5(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic i4(Lcom/auraudio/music/Activity/EqActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->d5(Landroid/view/View;)V

    return-void
.end method

.method private i6()V
    .locals 3

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const v1, 0x7f130326

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    const v1, 0x7f130327

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    :cond_0
    const v1, 0x7f130325

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    new-instance v2, Lcom/auraudio/music/Activity/v1;

    .line 47
    .line 48
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/v1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1, v0, p0, v2}, Lcom/auraudio/music/qr/QrManager;->showImportSourceDialog(Ljava/util/List;Landroid/content/Context;Lcom/auraudio/music/qr/QrManager$OnSelectedCallback;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method private initView()V
    .locals 5

    .line 1
    const v0, 0x7f0a0415

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/ImageView;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->O:Landroid/widget/ImageView;

    .line 11
    .line 12
    const v0, 0x7f0a0416

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/ImageView;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->Q:Landroid/widget/ImageView;

    .line 22
    .line 23
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->O:Landroid/widget/ImageView;

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 31
    .line 32
    .line 33
    new-instance v0, Landroid/widget/ArrayAdapter;

    .line 34
    .line 35
    const v1, 0x7f0d0234

    .line 36
    .line 37
    .line 38
    iget-object v3, p0, Lcom/auraudio/music/Activity/EqActivity;->X:[Ljava/lang/String;

    .line 39
    .line 40
    invoke-direct {v0, p0, v1, v3}, Landroid/widget/ArrayAdapter;-><init>(Landroid/content/Context;I[Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    const v1, 0x7f0d0233

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v1}, Landroid/widget/ArrayAdapter;->setDropDownViewResource(I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/EqActivity;->S4()V

    .line 50
    .line 51
    .line 52
    const v0, 0x7f0a07d2

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 60
    .line 61
    new-instance v1, Lcom/auraudio/music/Activity/O1;

    .line 62
    .line 63
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/O1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 67
    .line 68
    .line 69
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->g1:Lcom/auraudio/music/ui/widgets/MyHofizontalScrollView;

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setPassView(Landroid/view/View;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/EqActivity;->C4()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/EqActivity;->B4()V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/EqActivity;->N4()I

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    invoke-static {v0, p0}, Lcom/auraudio/music/tools/Util;->getprogress(ILandroid/content/Context;)[F

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    iput-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->k0:[F

    .line 89
    .line 90
    const v0, 0x7f0a02e9

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    iput-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->x1:Landroid/view/View;

    .line 98
    .line 99
    const v0, 0x7f0a02f0

    .line 100
    .line 101
    .line 102
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    iput-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->y1:Landroid/view/View;

    .line 107
    .line 108
    const v0, 0x7f0a02f1

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    check-cast v0, Landroid/widget/ImageView;

    .line 116
    .line 117
    iput-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->C1:Landroid/widget/ImageView;

    .line 118
    .line 119
    const v0, 0x7f0a02f2

    .line 120
    .line 121
    .line 122
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    check-cast v0, Landroid/widget/TextView;

    .line 127
    .line 128
    iput-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->I1:Landroid/widget/TextView;

    .line 129
    .line 130
    const v0, 0x7f0a03e9

    .line 131
    .line 132
    .line 133
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    check-cast v0, Landroid/widget/ImageButton;

    .line 138
    .line 139
    iput-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->T1:Landroid/widget/ImageButton;

    .line 140
    .line 141
    const/4 v1, 0x1

    .line 142
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 143
    .line 144
    .line 145
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->T1:Landroid/widget/ImageButton;

    .line 146
    .line 147
    const v3, 0x7f1300fa

    .line 148
    .line 149
    .line 150
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v3

    .line 154
    invoke-virtual {v0, v3}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 155
    .line 156
    .line 157
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->T1:Landroid/widget/ImageButton;

    .line 158
    .line 159
    new-instance v3, Lcom/auraudio/music/Activity/Y1;

    .line 160
    .line 161
    invoke-direct {v3, p0}, Lcom/auraudio/music/Activity/Y1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 165
    .line 166
    .line 167
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->x1:Landroid/view/View;

    .line 168
    .line 169
    new-instance v3, Lcom/auraudio/music/Activity/EqActivity$r;

    .line 170
    .line 171
    invoke-direct {v3, p0}, Lcom/auraudio/music/Activity/EqActivity$r;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 175
    .line 176
    .line 177
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->y1:Landroid/view/View;

    .line 178
    .line 179
    new-instance v3, Lcom/auraudio/music/Activity/Z1;

    .line 180
    .line 181
    invoke-direct {v3, p0}, Lcom/auraudio/music/Activity/Z1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 185
    .line 186
    .line 187
    const v0, 0x7f0a02d4

    .line 188
    .line 189
    .line 190
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    check-cast v0, Lcom/kyleduo/switchbutton/SwitchButton;

    .line 195
    .line 196
    iput-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->M:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 197
    .line 198
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    iget-object v3, p0, Lcom/auraudio/music/Activity/EqActivity;->M:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 203
    .line 204
    const v4, 0x7f0804dc

    .line 205
    .line 206
    .line 207
    invoke-virtual {v0, v3, v4}, Lcom/auraudio/music/skinloader/a;->o0(Lcom/kyleduo/switchbutton/SwitchButton;I)V

    .line 208
    .line 209
    .line 210
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    iget-object v3, p0, Lcom/auraudio/music/Activity/EqActivity;->M:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 215
    .line 216
    invoke-virtual {v0, v3, v1}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 217
    .line 218
    .line 219
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    invoke-virtual {v0}, Lcom/auraudio/music/tools/MmqStateTools;->currentMusicIsMMq()Z

    .line 224
    .line 225
    .line 226
    move-result v0

    .line 227
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 228
    .line 229
    .line 230
    move-result-object v3

    .line 231
    const-string v4, "equalizer"

    .line 232
    .line 233
    invoke-virtual {v3, v4, p0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 234
    .line 235
    .line 236
    move-result v3

    .line 237
    if-eqz v3, :cond_0

    .line 238
    .line 239
    if-nez v0, :cond_0

    .line 240
    .line 241
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->M:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 242
    .line 243
    invoke-virtual {v0, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/EqActivity;->I4()V

    .line 247
    .line 248
    .line 249
    goto :goto_0

    .line 250
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/EqActivity;->G4()V

    .line 251
    .line 252
    .line 253
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->M:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 254
    .line 255
    invoke-virtual {v0, v2}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 256
    .line 257
    .line 258
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->T:Ljava/util/List;

    .line 259
    .line 260
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 265
    .line 266
    .line 267
    move-result v1

    .line 268
    if-eqz v1, :cond_1

    .line 269
    .line 270
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v1

    .line 274
    check-cast v1, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 275
    .line 276
    invoke-virtual {v1, p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->setOnChangetListener(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3$c;)V

    .line 277
    .line 278
    .line 279
    goto :goto_1

    .line 280
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->M:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 281
    .line 282
    new-instance v1, Lcom/auraudio/music/Activity/EqActivity$o;

    .line 283
    .line 284
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/EqActivity$o;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v0, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 288
    .line 289
    .line 290
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->g1:Lcom/auraudio/music/ui/widgets/MyHofizontalScrollView;

    .line 291
    .line 292
    invoke-virtual {v0, v2}, Landroid/view/View;->setHorizontalScrollBarEnabled(Z)V

    .line 293
    .line 294
    .line 295
    const v0, 0x7f0a04d6

    .line 296
    .line 297
    .line 298
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    new-instance v1, Lcom/auraudio/music/Activity/a2;

    .line 303
    .line 304
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/a2;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 305
    .line 306
    .line 307
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 308
    .line 309
    .line 310
    const v0, 0x7f0a08f2

    .line 311
    .line 312
    .line 313
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    new-instance v1, Lcom/auraudio/music/Activity/b2;

    .line 318
    .line 319
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/b2;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 320
    .line 321
    .line 322
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 323
    .line 324
    .line 325
    const v0, 0x7f0a08fd

    .line 326
    .line 327
    .line 328
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 329
    .line 330
    .line 331
    move-result-object v0

    .line 332
    new-instance v1, Lcom/auraudio/music/Activity/c2;

    .line 333
    .line 334
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/c2;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 335
    .line 336
    .line 337
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 338
    .line 339
    .line 340
    const v0, 0x7f0a03d8

    .line 341
    .line 342
    .line 343
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 344
    .line 345
    .line 346
    move-result-object v0

    .line 347
    new-instance v1, Lcom/auraudio/music/Activity/EqActivity$r;

    .line 348
    .line 349
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/EqActivity$r;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 350
    .line 351
    .line 352
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 353
    .line 354
    .line 355
    const v0, 0x7f0a08f6

    .line 356
    .line 357
    .line 358
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 359
    .line 360
    .line 361
    move-result-object v0

    .line 362
    new-instance v1, Lcom/auraudio/music/Activity/d2;

    .line 363
    .line 364
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/d2;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 365
    .line 366
    .line 367
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 368
    .line 369
    .line 370
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 371
    .line 372
    .line 373
    move-result-object v0

    .line 374
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedEQSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 375
    .line 376
    .line 377
    move-result-object v0

    .line 378
    const v1, 0x7f1303fe

    .line 379
    .line 380
    .line 381
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object v1

    .line 385
    if-eqz v0, :cond_2

    .line 386
    .line 387
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object v1

    .line 391
    :cond_2
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Activity/EqActivity;->q6(Ljava/lang/String;)V

    .line 392
    .line 393
    .line 394
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->T:Ljava/util/List;

    .line 395
    .line 396
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 397
    .line 398
    .line 399
    move-result-object v0

    .line 400
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 401
    .line 402
    .line 403
    move-result v1

    .line 404
    if-eqz v1, :cond_3

    .line 405
    .line 406
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 407
    .line 408
    .line 409
    move-result-object v1

    .line 410
    check-cast v1, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 411
    .line 412
    new-instance v2, Lcom/auraudio/music/Activity/i1;

    .line 413
    .line 414
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/i1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 415
    .line 416
    .line 417
    invoke-virtual {v1, v2}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->setOnTouchToChangedListener(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3$b;)V

    .line 418
    .line 419
    .line 420
    goto :goto_2

    .line 421
    :cond_3
    return-void
.end method

.method public static synthetic j4(Lcom/auraudio/music/Activity/EqActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->t5(Landroid/view/View;)V

    return-void
.end method

.method private j6()V
    .locals 2

    .line 1
    new-instance v0, LP6/y0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LP6/y0;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/auraudio/music/Activity/j1;

    .line 7
    .line 8
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/j1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, v1}, LP6/y0;->t(LP6/y0$b;)V

    .line 12
    .line 13
    .line 14
    const-string v1, "eq"

    .line 15
    .line 16
    invoke-virtual {v0, p0, v1}, LP6/y0;->A(Landroid/content/Context;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public static synthetic k4(Lcom/auraudio/music/Activity/EqActivity;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/CheckBox;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;ZLcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p10}, Lcom/auraudio/music/Activity/EqActivity;->L5(Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/CheckBox;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;ZLcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic l4(Lcom/auraudio/music/Activity/EqActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->p5(Landroid/view/View;)V

    return-void
.end method

.method private synthetic lambda$onCreate$1(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/EqActivity;->i6()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic m4(Lcom/auraudio/music/Activity/EqActivity;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->Y4(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    return-void
.end method

.method public static m6(Landroid/content/Context;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;)V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-class v1, Lcom/auraudio/music/Activity/EqActivity;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "eqData"

    .line 9
    .line 10
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public static synthetic n4(Lcom/auraudio/music/Activity/EqActivity;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->F5(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic o4(Lcom/auraudio/music/Activity/EqActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->n5(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic p4(Lcom/auraudio/music/Activity/EqActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->h5(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic q4(Lcom/auraudio/music/Activity/EqActivity;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/EqActivity;->B5(Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    return-void
.end method

.method public static synthetic s4(Lcom/auraudio/music/Activity/EqActivity;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->T5(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic t4(Lcom/auraudio/music/Activity/EqActivity;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->V5(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/EqActivity$p;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/Activity/EqActivity;->O5(Lcom/auraudio/music/Activity/EqActivity$p;LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u4(Lcom/auraudio/music/Activity/EqActivity;)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/EqActivity;->N4()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private updateDatas()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Activity/EqActivity$m;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/EqActivity$m;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/EqActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->k5(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic v4(Lcom/auraudio/music/Activity/EqActivity;)[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/EqActivity;->X:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/EqActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/EqActivity;->D5()V

    return-void
.end method

.method public static synthetic w4(Lcom/auraudio/music/Activity/EqActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/EqActivity;->I1:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic x3(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->P5(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic x4(Lcom/auraudio/music/Activity/EqActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/EqActivity;->r6()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/EqActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->w5(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic y4(Lcom/auraudio/music/Activity/EqActivity;)[F
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/EqActivity;->k0:[F

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic z3(Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->J5(Landroid/widget/CompoundButton;Z)V

    return-void
.end method

.method public static synthetic z4(Lcom/auraudio/music/Activity/EqActivity;[F)[F
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->k0:[F

    .line 2
    .line 3
    return-object p1
.end method


# virtual methods
.method public final synthetic A5(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/EqActivity;->h6()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public B4()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->Z:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, v0}, Ljava/util/ArrayList;->removeAll(Ljava/util/Collection;)Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->Z:Ljava/util/ArrayList;

    .line 7
    .line 8
    sget-object v1, Lcom/auraudio/music/Activity/EqActivity;->C2:[F

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->Z:Ljava/util/ArrayList;

    .line 14
    .line 15
    sget-object v1, Lcom/auraudio/music/Activity/EqActivity;->I2:[F

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->Z:Ljava/util/ArrayList;

    .line 21
    .line 22
    sget-object v1, Lcom/auraudio/music/Activity/EqActivity;->V2:[F

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->Z:Ljava/util/ArrayList;

    .line 28
    .line 29
    sget-object v1, Lcom/auraudio/music/Activity/EqActivity;->h3:[F

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->Z:Ljava/util/ArrayList;

    .line 35
    .line 36
    sget-object v1, Lcom/auraudio/music/Activity/EqActivity;->q3:[F

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->Z:Ljava/util/ArrayList;

    .line 42
    .line 43
    sget-object v1, Lcom/auraudio/music/Activity/EqActivity;->V3:[F

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->Z:Ljava/util/ArrayList;

    .line 49
    .line 50
    sget-object v1, Lcom/auraudio/music/Activity/EqActivity;->b4:[F

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->Z:Ljava/util/ArrayList;

    .line 56
    .line 57
    sget-object v1, Lcom/auraudio/music/Activity/EqActivity;->h4:[F

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public final synthetic B5(Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V
    .locals 0

    .line 1
    iget-object p2, p2, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->name:Ljava/lang/String;

    .line 2
    .line 3
    :try_start_0
    iget-object p1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;->value:[F

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->e6([F)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/Activity/EqActivity;->updateDatas()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p2}, Lcom/auraudio/music/Activity/EqActivity;->q6(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const-string p2, "invalid"

    .line 31
    .line 32
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    return-void
.end method

.method public final C4()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->T:Ljava/util/List;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->a:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->T:Ljava/util/List;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->b:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 11
    .line 12
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->T:Ljava/util/List;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->c:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 18
    .line 19
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->T:Ljava/util/List;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->d:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 25
    .line 26
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->T:Ljava/util/List;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->e:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 32
    .line 33
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->T:Ljava/util/List;

    .line 37
    .line 38
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->f:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 39
    .line 40
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->T:Ljava/util/List;

    .line 44
    .line 45
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->g:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 46
    .line 47
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->T:Ljava/util/List;

    .line 51
    .line 52
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->h:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 53
    .line 54
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->T:Ljava/util/List;

    .line 58
    .line 59
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->i:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 60
    .line 61
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->T:Ljava/util/List;

    .line 65
    .line 66
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->j:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 67
    .line 68
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->T:Ljava/util/List;

    .line 72
    .line 73
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->k:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 74
    .line 75
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public final synthetic C5(Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/Activity/w1;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/Activity/w1;-><init>(Lcom/auraudio/music/Activity/EqActivity;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;)V

    .line 4
    .line 5
    .line 6
    const-string p2, "eq"

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {p0, p2, v1, p1, v0}, Lcom/auraudio/music/Activity/EqActivity;->k6(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;Lcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final D4(Z)V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/EqActivity;->p2:Z

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput-boolean p1, p0, Lcom/auraudio/music/Activity/EqActivity;->p2:Z

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    const v1, 0x7f08022b

    .line 10
    .line 11
    .line 12
    const v2, 0x7f080229

    .line 13
    .line 14
    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iget-object v3, p0, Lcom/auraudio/music/Activity/EqActivity;->O:Landroid/widget/ImageView;

    .line 22
    .line 23
    invoke-virtual {p1, v3, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iget-object v2, p0, Lcom/auraudio/music/Activity/EqActivity;->Q:Landroid/widget/ImageView;

    .line 31
    .line 32
    invoke-virtual {p1, v2, v1}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 33
    .line 34
    .line 35
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->Q:Landroid/widget/ImageView;

    .line 40
    .line 41
    invoke-virtual {p1, v1, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iget-object v3, p0, Lcom/auraudio/music/Activity/EqActivity;->O:Landroid/widget/ImageView;

    .line 50
    .line 51
    invoke-virtual {p1, v3, v1}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 52
    .line 53
    .line 54
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->Q:Landroid/widget/ImageView;

    .line 59
    .line 60
    invoke-virtual {p1, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 61
    .line 62
    .line 63
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->O:Landroid/widget/ImageView;

    .line 68
    .line 69
    invoke-virtual {p1, v1, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 70
    .line 71
    .line 72
    :goto_0
    return-void
.end method

.method public final synthetic E5(Ljava/lang/String;)V
    .locals 6

    .line 1
    const v0, 0x7f1302a5

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    const v0, 0x7f1302a6

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    :try_start_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/EqActivity;->F4()[B

    .line 29
    .line 30
    .line 31
    move-result-object v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const v1, 0x7f100004

    .line 41
    .line 42
    .line 43
    invoke-static {p1, v1}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    const-string v1, "hiby://plg_eq/v1/"

    .line 48
    .line 49
    const/16 v3, 0x12c

    .line 50
    .line 51
    const/16 v4, 0x12c

    .line 52
    .line 53
    invoke-virtual/range {v0 .. v5}, Lcom/auraudio/music/qr/QrManager;->createQrcodeByEncoder(Ljava/lang/String;[BIILandroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->f0(Landroid/graphics/Bitmap;)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :catch_0
    move-exception p1

    .line 62
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 63
    .line 64
    .line 65
    :cond_1
    return-void
.end method

.method public final F4()[B
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/EqActivity;->N4()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0, p0}, Lcom/auraudio/music/tools/Util;->getprogress(ILandroid/content/Context;)[F

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 12
    .line 13
    .line 14
    array-length v2, v0

    .line 15
    invoke-virtual {v1, v2}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 16
    .line 17
    .line 18
    array-length v2, v0

    .line 19
    const/4 v3, 0x0

    .line 20
    :goto_0
    if-ge v3, v2, :cond_0

    .line 21
    .line 22
    aget v4, v0, v3

    .line 23
    .line 24
    const/4 v5, 0x4

    .line 25
    invoke-static {v5}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    invoke-virtual {v5, v4}, Ljava/nio/ByteBuffer;->putFloat(F)Ljava/nio/ByteBuffer;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-virtual {v4}, Ljava/nio/ByteBuffer;->array()[B

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-virtual {v1, v4}, Ljava/io/OutputStream;->write([B)V

    .line 38
    .line 39
    .line 40
    add-int/lit8 v3, v3, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->close()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    return-object v0
.end method

.method public final synthetic F5(Ljava/lang/String;)V
    .locals 6

    .line 1
    const v0, 0x7f130326

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-direct {p0}, Lcom/auraudio/music/Activity/EqActivity;->j6()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    const v0, 0x7f130327

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    const-string p1, "android.permission.CAMERA"

    .line 32
    .line 33
    filled-new-array {p1}, [Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    const/4 p1, 0x0

    .line 38
    aget-object p1, v2, p1

    .line 39
    .line 40
    invoke-static {p0, p1}, LJ/d;->checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-eqz p1, :cond_1

    .line 45
    .line 46
    new-instance v0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;

    .line 47
    .line 48
    invoke-direct {v0, p0}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;-><init>(Landroid/app/Activity;)V

    .line 49
    .line 50
    .line 51
    const p1, 0x7f1304f8

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    const p1, 0x7f130509

    .line 59
    .line 60
    .line 61
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    new-instance v5, Lcom/auraudio/music/Activity/EqActivity$h;

    .line 66
    .line 67
    invoke-direct {v5, p0}, Lcom/auraudio/music/Activity/EqActivity$h;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 68
    .line 69
    .line 70
    move-object v1, p0

    .line 71
    invoke-virtual/range {v0 .. v5}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->checkPermissionsAndAcquire(Landroid/app/Activity;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_1
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    const/16 v0, 0x20

    .line 80
    .line 81
    invoke-virtual {p1, p0, v0}, Lcom/auraudio/music/qr/QrManager;->startScan(Landroid/app/Activity;I)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_2
    const v0, 0x7f130325

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    if-eqz p1, :cond_3

    .line 97
    .line 98
    new-instance p1, Landroid/content/Intent;

    .line 99
    .line 100
    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 101
    .line 102
    .line 103
    const-string v0, "android.intent.action.PICK"

    .line 104
    .line 105
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 106
    .line 107
    .line 108
    const-string v0, "image/*"

    .line 109
    .line 110
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 111
    .line 112
    .line 113
    const/4 v0, 0x5

    .line 114
    :try_start_0
    invoke-virtual {p0, p1, v0}, Landroidx/activity/ComponentActivity;->startActivityForResult(Landroid/content/Intent;I)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 115
    .line 116
    .line 117
    goto :goto_0

    .line 118
    :catchall_0
    move-exception p1

    .line 119
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 120
    .line 121
    .line 122
    goto :goto_0

    .line 123
    :catch_0
    move-exception p1

    .line 124
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    const v1, 0x7f130485

    .line 129
    .line 130
    .line 131
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 135
    .line 136
    .line 137
    :cond_3
    :goto_0
    return-void
.end method

.method public G4()V
    .locals 0

    .line 1
    return-void
.end method

.method public final synthetic G5(Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V
    .locals 0

    .line 1
    iget-object p2, p2, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->name:Ljava/lang/String;

    .line 2
    .line 3
    :try_start_0
    iget-object p1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;->value:[F

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->e6([F)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/Activity/EqActivity;->updateDatas()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p2}, Lcom/auraudio/music/Activity/EqActivity;->q6(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const-string p2, "invalid"

    .line 31
    .line 32
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    return-void
.end method

.method public final H4(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V
    .locals 7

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
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const p2, 0x7f130534

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_1

    .line 35
    .line 36
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const p2, 0x7f13029a

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_1
    invoke-static {}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->getInstance()Lcom/auraudio/music/soundeffect/ServerConfigManager;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {p2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {p3}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getDevice()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    const-string v4, ""

    .line 64
    .line 65
    invoke-virtual {p3}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getDescription()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    move-object v1, p1

    .line 70
    move-object v6, p2

    .line 71
    invoke-virtual/range {v0 .. v6}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->getConfigs(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Ljava/util/List;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    invoke-static {}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->getInstance()Lcom/auraudio/music/soundeffect/ServerConfigManager;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    new-instance v1, Lcom/auraudio/music/Activity/EqActivity$d;

    .line 80
    .line 81
    invoke-direct {v1, p0, p3}, Lcom/auraudio/music/Activity/EqActivity$d;-><init>(Lcom/auraudio/music/Activity/EqActivity;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, p1, p2, v1}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->savePluginConfigToServer(Ljava/lang/String;Ljava/lang/Object;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 85
    .line 86
    .line 87
    return-void
.end method

.method public final synthetic H5(Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;)V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/Activity/D1;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Activity/D1;-><init>(Lcom/auraudio/music/Activity/EqActivity;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;)V

    .line 4
    .line 5
    .line 6
    const-string v1, "eq"

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-virtual {p0, v1, v2, p1, v0}, Lcom/auraudio/music/Activity/EqActivity;->k6(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;Lcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public I4()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->T:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    invoke-virtual {v1, v2}, Landroid/view/View;->setEnabled(Z)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-void
.end method

.method public final synthetic I5(Ljava/io/File;Ljava/lang/String;)V
    .locals 4

    .line 1
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-class v0, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 6
    .line 7
    invoke-virtual {p1, p2, v0}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catch_0
    move-exception p1

    .line 15
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    :goto_0
    if-nez p1, :cond_0

    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const-string p2, "the invalid eq file"

    .line 26
    .line 27
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    iget-object v0, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 36
    .line 37
    const-string v1, "KEY_EQ"

    .line 38
    .line 39
    invoke-virtual {p2, v1, v0}, Lcom/auraudio/music/soundeffect/PluginDataManager;->isExists(Ljava/lang/String;Ljava/lang/String;)Z

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    if-eqz p2, :cond_1

    .line 44
    .line 45
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    const v0, 0x7f13052e

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-static {p2, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    new-instance p2, Lcom/auraudio/music/Activity/y1;

    .line 60
    .line 61
    invoke-direct {p2, p0, p1}, Lcom/auraudio/music/Activity/y1;-><init>(Lcom/auraudio/music/Activity/EqActivity;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;)V

    .line 62
    .line 63
    .line 64
    invoke-static {p2}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_1
    new-instance p2, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    .line 69
    .line 70
    invoke-direct {p2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;-><init>()V

    .line 71
    .line 72
    .line 73
    iget-object v0, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 74
    .line 75
    invoke-virtual {p2, v0}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setName(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    new-instance v0, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;

    .line 79
    .line 80
    invoke-virtual {p2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getId()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    invoke-virtual {p2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getName()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    invoke-direct {v0, v2, v3, p1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p2, v0}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setPluginData(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;)V

    .line 92
    .line 93
    .line 94
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-virtual {v0, v1, p2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->addDataItem(Ljava/lang/String;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    .line 99
    .line 100
    .line 101
    new-instance v0, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 102
    .line 103
    invoke-virtual {p2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getId()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    iget-object v2, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 108
    .line 109
    const/4 v3, 0x0

    .line 110
    invoke-direct {v0, v1, v2, v3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 111
    .line 112
    .line 113
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    if-eqz v1, :cond_2

    .line 122
    .line 123
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-static {v1}, LO5/g;->h(Landroid/content/Context;)Z

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    if-eqz v1, :cond_2

    .line 132
    .line 133
    const-string v1, "eq"

    .line 134
    .line 135
    invoke-virtual {p0, v1, v0, p2}, Lcom/auraudio/music/Activity/EqActivity;->H4(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    .line 136
    .line 137
    .line 138
    :cond_2
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 139
    .line 140
    .line 141
    move-result-object p2

    .line 142
    invoke-virtual {p2, v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 143
    .line 144
    .line 145
    iget-object p2, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 146
    .line 147
    :try_start_1
    iget-object p1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;->value:[F

    .line 148
    .line 149
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->e6([F)V

    .line 150
    .line 151
    .line 152
    invoke-direct {p0}, Lcom/auraudio/music/Activity/EqActivity;->updateDatas()V

    .line 153
    .line 154
    .line 155
    invoke-virtual {p0, p2}, Lcom/auraudio/music/Activity/EqActivity;->q6(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 163
    .line 164
    .line 165
    goto :goto_1

    .line 166
    :catchall_0
    move-exception p1

    .line 167
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 168
    .line 169
    .line 170
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    const-string p2, "invalid"

    .line 175
    .line 176
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    :goto_1
    return-void
.end method

.method public final J4(Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;)[B
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "hiby://plg_eq/v1/"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/qr/QrManager;->getEncoder(Ljava/lang/String;)Lcom/auraudio/music/qr/QrManager$AbsEncoder;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0, p1}, Lcom/auraudio/music/qr/QrManager$AbsEncoder;->toBytes(Ljava/lang/Object;)[B

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public K4()Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/soundeffect/SoundEffectConfig;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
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
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-static {v1}, LO5/g;->h(Landroid/content/Context;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    return-object v0

    .line 28
    :cond_1
    new-instance v1, Ljava/util/concurrent/CountDownLatch;

    .line 29
    .line 30
    const/4 v2, 0x1

    .line 31
    invoke-direct {v1, v2}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 32
    .line 33
    .line 34
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    const-string v5, "eq"

    .line 63
    .line 64
    invoke-virtual {v2, v3, v5, v4}, Lcom/auraudio/music/smartplayer/user/UserManager;->getPluginConfigs(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    new-instance v3, Lcom/auraudio/music/Activity/EqActivity$b;

    .line 69
    .line 70
    invoke-direct {v3, p0, v0, v1}, Lcom/auraudio/music/Activity/EqActivity$b;-><init>(Lcom/auraudio/music/Activity/EqActivity;Ljava/util/List;Ljava/util/concurrent/CountDownLatch;)V

    .line 71
    .line 72
    .line 73
    invoke-interface {v2, v3}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 74
    .line 75
    .line 76
    :try_start_0
    sget-object v2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 77
    .line 78
    const-wide/16 v3, 0x3

    .line 79
    .line 80
    invoke-virtual {v1, v3, v4, v2}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :catch_0
    move-exception v1

    .line 85
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 86
    .line 87
    .line 88
    :goto_0
    return-object v0
.end method

.method public final L4(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    :try_start_0
    new-instance v0, Lcom/google/gson/Gson;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getConfigData()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    const-class v3, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerEqDataConfig;

    .line 18
    .line 19
    invoke-virtual {v0, v2, v3}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerEqDataConfig;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catch_0
    move-exception v0

    .line 27
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    move-object v0, v1

    .line 31
    :goto_0
    if-nez v0, :cond_0

    .line 32
    .line 33
    return-object v1

    .line 34
    :cond_0
    new-instance v1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 35
    .line 36
    invoke-direct {v1}, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;-><init>()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    iput-object v2, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerConfigData()Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getDevice()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    iput-object v2, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerConfigData()Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getDescription()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iput-object p1, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    .line 64
    .line 65
    :try_start_1
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerEqDataConfig;->getValue()[F

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    iput-object p1, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;->value:[F
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 70
    .line 71
    goto/16 :goto_1

    .line 72
    .line 73
    :catch_1
    const/16 p1, 0xb

    .line 74
    .line 75
    new-array p1, p1, [F

    .line 76
    .line 77
    fill-array-data p1, :array_0

    .line 78
    .line 79
    .line 80
    iput-object p1, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;->value:[F

    .line 81
    .line 82
    goto/16 :goto_1

    .line 83
    .line 84
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isSystem()Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-eqz v0, :cond_2

    .line 89
    .line 90
    new-instance v0, Ljava/util/HashMap;

    .line 91
    .line 92
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 93
    .line 94
    .line 95
    const v1, 0x7f130271

    .line 96
    .line 97
    .line 98
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    sget-object v2, Lcom/auraudio/music/Activity/EqActivity;->C2:[F

    .line 103
    .line 104
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    const v1, 0x7f130272

    .line 108
    .line 109
    .line 110
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    sget-object v2, Lcom/auraudio/music/Activity/EqActivity;->I2:[F

    .line 115
    .line 116
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    const v1, 0x7f130274

    .line 120
    .line 121
    .line 122
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    sget-object v2, Lcom/auraudio/music/Activity/EqActivity;->V2:[F

    .line 127
    .line 128
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    const v1, 0x7f130275

    .line 132
    .line 133
    .line 134
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    sget-object v2, Lcom/auraudio/music/Activity/EqActivity;->h3:[F

    .line 139
    .line 140
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    const v1, 0x7f130276

    .line 144
    .line 145
    .line 146
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    sget-object v2, Lcom/auraudio/music/Activity/EqActivity;->q3:[F

    .line 151
    .line 152
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    const v1, 0x7f130277

    .line 156
    .line 157
    .line 158
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    sget-object v2, Lcom/auraudio/music/Activity/EqActivity;->V3:[F

    .line 163
    .line 164
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    const v1, 0x7f130279

    .line 168
    .line 169
    .line 170
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    sget-object v2, Lcom/auraudio/music/Activity/EqActivity;->b4:[F

    .line 175
    .line 176
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    const v1, 0x7f13027b

    .line 180
    .line 181
    .line 182
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    sget-object v2, Lcom/auraudio/music/Activity/EqActivity;->h4:[F

    .line 187
    .line 188
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    check-cast v0, [F

    .line 200
    .line 201
    new-instance v1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 202
    .line 203
    invoke-direct {v1}, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;-><init>()V

    .line 204
    .line 205
    .line 206
    iput-object v0, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;->value:[F

    .line 207
    .line 208
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object p1

    .line 212
    iput-object p1, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 213
    .line 214
    const-string p1, ""

    .line 215
    .line 216
    iput-object p1, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 217
    .line 218
    iput-object p1, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    .line 219
    .line 220
    goto :goto_1

    .line 221
    :cond_2
    :try_start_2
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    const-string v2, "KEY_EQ"

    .line 226
    .line 227
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object p1

    .line 231
    new-instance v3, Lcom/auraudio/music/Activity/EqActivity$e;

    .line 232
    .line 233
    invoke-direct {v3, p0}, Lcom/auraudio/music/Activity/EqActivity$e;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v0, v2, p1, v3}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getPluginDataValue(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/reflect/TypeToken;)Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object p1

    .line 240
    check-cast p1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 241
    .line 242
    move-object v1, p1

    .line 243
    :goto_1
    return-object v1

    .line 244
    :catch_2
    move-exception p1

    .line 245
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 246
    .line 247
    .line 248
    return-object v1

    .line 249
    :array_0
    .array-data 4
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
    .end array-data
.end method

.method public final synthetic L5(Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/CheckBox;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;ZLcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 2
    .line 3
    .line 4
    move-result-object p10

    .line 5
    invoke-static {p10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result p10

    .line 9
    if-eqz p10, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const p2, 0x7f13044e

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 27
    .line 28
    .line 29
    move-result-object p10

    .line 30
    invoke-interface {p10}, Ljava/lang/CharSequence;->length()I

    .line 31
    .line 32
    .line 33
    move-result p10

    .line 34
    const/16 v0, 0x1e

    .line 35
    .line 36
    if-le p10, v0, :cond_1

    .line 37
    .line 38
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    const p2, 0x7f13044d

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_1
    invoke-virtual {p3}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 54
    .line 55
    .line 56
    move-result-object p10

    .line 57
    invoke-interface {p10}, Ljava/lang/CharSequence;->length()I

    .line 58
    .line 59
    .line 60
    move-result p10

    .line 61
    const/16 v0, 0x32

    .line 62
    .line 63
    if-le p10, v0, :cond_2

    .line 64
    .line 65
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    new-instance p2, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 72
    .line 73
    .line 74
    const p3, 0x7f1301f6

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p3

    .line 81
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    return-void

    .line 95
    :cond_2
    invoke-virtual {p4}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 96
    .line 97
    .line 98
    move-result p10

    .line 99
    const v0, 0x7f13029a

    .line 100
    .line 101
    .line 102
    const v1, 0x7f130534

    .line 103
    .line 104
    .line 105
    if-eqz p10, :cond_4

    .line 106
    .line 107
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 108
    .line 109
    .line 110
    move-result-object p10

    .line 111
    invoke-virtual {p10}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 112
    .line 113
    .line 114
    move-result-object p10

    .line 115
    if-nez p10, :cond_3

    .line 116
    .line 117
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    return-void

    .line 129
    :cond_3
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 130
    .line 131
    .line 132
    move-result-object p10

    .line 133
    invoke-static {p10}, LO5/g;->h(Landroid/content/Context;)Z

    .line 134
    .line 135
    .line 136
    move-result p10

    .line 137
    if-nez p10, :cond_4

    .line 138
    .line 139
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p2

    .line 147
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    return-void

    .line 151
    :cond_4
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    invoke-virtual {p2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 160
    .line 161
    .line 162
    move-result-object p2

    .line 163
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object p2

    .line 167
    invoke-virtual {p3}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 168
    .line 169
    .line 170
    move-result-object p3

    .line 171
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object p3

    .line 175
    if-eqz p5, :cond_5

    .line 176
    .line 177
    goto :goto_0

    .line 178
    :cond_5
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/EqActivity;->R5(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 179
    .line 180
    .line 181
    move-result-object p5

    .line 182
    :goto_0
    const-string p10, "KEY_EQ"

    .line 183
    .line 184
    if-eqz p6, :cond_8

    .line 185
    .line 186
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 187
    .line 188
    .line 189
    move-result-object p6

    .line 190
    invoke-virtual {p6, p10, p1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->isExists(Ljava/lang/String;Ljava/lang/String;)Z

    .line 191
    .line 192
    .line 193
    move-result p6

    .line 194
    if-eqz p6, :cond_6

    .line 195
    .line 196
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    const p2, 0x7f13052e

    .line 201
    .line 202
    .line 203
    invoke-virtual {p0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object p2

    .line 207
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    return-void

    .line 211
    :cond_6
    new-instance p6, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    .line 212
    .line 213
    invoke-direct {p6}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;-><init>()V

    .line 214
    .line 215
    .line 216
    invoke-virtual {p6, p1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setName(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {p6, p2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setDevice(Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {p6, p3}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setDescription(Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    new-instance p2, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;

    .line 226
    .line 227
    iget-object p3, p6, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->id:Ljava/lang/String;

    .line 228
    .line 229
    iget-object p8, p6, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->name:Ljava/lang/String;

    .line 230
    .line 231
    invoke-direct {p2, p3, p8, p5}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {p6, p2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setPluginData(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;)V

    .line 235
    .line 236
    .line 237
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 238
    .line 239
    .line 240
    move-result-object p2

    .line 241
    invoke-virtual {p2, p10, p6}, Lcom/auraudio/music/soundeffect/PluginDataManager;->addDataItem(Ljava/lang/String;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    .line 242
    .line 243
    .line 244
    new-instance p8, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 245
    .line 246
    invoke-virtual {p6}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getId()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object p2

    .line 250
    const/4 p3, 0x0

    .line 251
    invoke-direct {p8, p2, p1, p3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 252
    .line 253
    .line 254
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 255
    .line 256
    .line 257
    move-result-object p2

    .line 258
    invoke-virtual {p2, p8}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 259
    .line 260
    .line 261
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->q6(Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    if-eqz p7, :cond_7

    .line 265
    .line 266
    invoke-interface {p7, p6}, Lcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;->onSuccess(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    .line 267
    .line 268
    .line 269
    :cond_7
    invoke-virtual {p4}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 270
    .line 271
    .line 272
    move-result p1

    .line 273
    if-nez p1, :cond_a

    .line 274
    .line 275
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 276
    .line 277
    .line 278
    move-result-object p1

    .line 279
    const p2, 0x7f1301d1

    .line 280
    .line 281
    .line 282
    invoke-virtual {p0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object p2

    .line 286
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    goto :goto_1

    .line 290
    :cond_8
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 291
    .line 292
    .line 293
    move-result-object p6

    .line 294
    invoke-virtual {p8}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object p7

    .line 298
    invoke-virtual {p6, p10, p7}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getDataItem(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    .line 299
    .line 300
    .line 301
    move-result-object p6

    .line 302
    invoke-virtual {p6, p1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setName(Ljava/lang/String;)V

    .line 303
    .line 304
    .line 305
    invoke-virtual {p6, p2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setDevice(Ljava/lang/String;)V

    .line 306
    .line 307
    .line 308
    invoke-virtual {p6, p3}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setDescription(Ljava/lang/String;)V

    .line 309
    .line 310
    .line 311
    new-instance p2, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;

    .line 312
    .line 313
    iget-object p3, p6, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->id:Ljava/lang/String;

    .line 314
    .line 315
    invoke-virtual {p6}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getName()Ljava/lang/String;

    .line 316
    .line 317
    .line 318
    move-result-object p7

    .line 319
    invoke-direct {p2, p3, p7, p5}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 320
    .line 321
    .line 322
    invoke-virtual {p6, p2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setPluginData(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;)V

    .line 323
    .line 324
    .line 325
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 326
    .line 327
    .line 328
    move-result-object p2

    .line 329
    invoke-virtual {p2, p10, p6}, Lcom/auraudio/music/soundeffect/PluginDataManager;->updateDataItem(Ljava/lang/String;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)Z

    .line 330
    .line 331
    .line 332
    move-result p2

    .line 333
    if-nez p2, :cond_9

    .line 334
    .line 335
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 336
    .line 337
    .line 338
    move-result-object p1

    .line 339
    const-string p2, "update filed"

    .line 340
    .line 341
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 342
    .line 343
    .line 344
    return-void

    .line 345
    :catch_0
    move-exception p1

    .line 346
    goto :goto_2

    .line 347
    :cond_9
    invoke-virtual {p8, p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setName(Ljava/lang/String;)V

    .line 348
    .line 349
    .line 350
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 351
    .line 352
    .line 353
    move-result-object p2

    .line 354
    invoke-virtual {p2, p8}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 355
    .line 356
    .line 357
    invoke-virtual {p6}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getServerDataId()Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object p2

    .line 361
    invoke-virtual {p8, p2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setServerDataId(Ljava/lang/String;)V

    .line 362
    .line 363
    .line 364
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->q6(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 365
    .line 366
    .line 367
    :cond_a
    :goto_1
    invoke-virtual {p4}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 368
    .line 369
    .line 370
    move-result p1

    .line 371
    if-eqz p1, :cond_d

    .line 372
    .line 373
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 374
    .line 375
    .line 376
    move-result-object p1

    .line 377
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 378
    .line 379
    .line 380
    move-result-object p1

    .line 381
    if-nez p1, :cond_b

    .line 382
    .line 383
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 384
    .line 385
    .line 386
    move-result-object p1

    .line 387
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object p2

    .line 391
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 392
    .line 393
    .line 394
    return-void

    .line 395
    :cond_b
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 396
    .line 397
    .line 398
    move-result-object p1

    .line 399
    invoke-static {p1}, LO5/g;->h(Landroid/content/Context;)Z

    .line 400
    .line 401
    .line 402
    move-result p1

    .line 403
    if-nez p1, :cond_c

    .line 404
    .line 405
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 406
    .line 407
    .line 408
    move-result-object p1

    .line 409
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 410
    .line 411
    .line 412
    move-result-object p2

    .line 413
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 414
    .line 415
    .line 416
    return-void

    .line 417
    :cond_c
    invoke-virtual {p0, p9, p8, p6}, Lcom/auraudio/music/Activity/EqActivity;->H4(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    .line 418
    .line 419
    .line 420
    :cond_d
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->x2:Landroid/app/Dialog;

    .line 421
    .line 422
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 423
    .line 424
    .line 425
    return-void

    .line 426
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 427
    .line 428
    .line 429
    move-result-object p1

    .line 430
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 431
    .line 432
    .line 433
    return-void
.end method

.method public final M4()V
    .locals 3

    .line 1
    const/16 v0, 0x9

    .line 2
    .line 3
    new-array v0, v0, [Ljava/lang/String;

    .line 4
    .line 5
    iput-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->X:[Ljava/lang/String;

    .line 6
    .line 7
    const v1, 0x7f130273

    .line 8
    .line 9
    .line 10
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const/4 v2, 0x0

    .line 15
    aput-object v1, v0, v2

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->X:[Ljava/lang/String;

    .line 18
    .line 19
    const v1, 0x7f130271

    .line 20
    .line 21
    .line 22
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const/4 v2, 0x1

    .line 27
    aput-object v1, v0, v2

    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->X:[Ljava/lang/String;

    .line 30
    .line 31
    const v1, 0x7f130272

    .line 32
    .line 33
    .line 34
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const/4 v2, 0x2

    .line 39
    aput-object v1, v0, v2

    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->X:[Ljava/lang/String;

    .line 42
    .line 43
    const v1, 0x7f130274

    .line 44
    .line 45
    .line 46
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    const/4 v2, 0x3

    .line 51
    aput-object v1, v0, v2

    .line 52
    .line 53
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->X:[Ljava/lang/String;

    .line 54
    .line 55
    const v1, 0x7f130275

    .line 56
    .line 57
    .line 58
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    const/4 v2, 0x4

    .line 63
    aput-object v1, v0, v2

    .line 64
    .line 65
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->X:[Ljava/lang/String;

    .line 66
    .line 67
    const v1, 0x7f130276

    .line 68
    .line 69
    .line 70
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    const/4 v2, 0x5

    .line 75
    aput-object v1, v0, v2

    .line 76
    .line 77
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->X:[Ljava/lang/String;

    .line 78
    .line 79
    const v1, 0x7f130277

    .line 80
    .line 81
    .line 82
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    const/4 v2, 0x6

    .line 87
    aput-object v1, v0, v2

    .line 88
    .line 89
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->X:[Ljava/lang/String;

    .line 90
    .line 91
    const v1, 0x7f130279

    .line 92
    .line 93
    .line 94
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    const/4 v2, 0x7

    .line 99
    aput-object v1, v0, v2

    .line 100
    .line 101
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->X:[Ljava/lang/String;

    .line 102
    .line 103
    const v1, 0x7f13027b

    .line 104
    .line 105
    .line 106
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    const/16 v2, 0x8

    .line 111
    .line 112
    aput-object v1, v0, v2

    .line 113
    .line 114
    return-void
.end method

.method public final synthetic M5(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->x2:Landroid/app/Dialog;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final N4()I
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "preset"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, v1, p0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public final synthetic N5()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->x2:Landroid/app/Dialog;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic Q5(Ljava/lang/String;)V
    .locals 1

    .line 1
    const v0, 0x7f0a08fe

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/TextView;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final R5(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p2, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p3, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->k0:[F

    .line 13
    .line 14
    iput-object p1, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;->value:[F

    .line 15
    .line 16
    return-object v0
.end method

.method public final S4()V
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/16 v16, 0x5

    .line 4
    .line 5
    const/16 v17, 0x4

    .line 6
    .line 7
    const/16 v18, 0x3

    .line 8
    .line 9
    const/16 v19, 0x2

    .line 10
    .line 11
    const/16 v20, 0x1

    .line 12
    .line 13
    const v1, 0x7f0a0008

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 21
    .line 22
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->a:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 23
    .line 24
    const v1, 0x7f0a02fd

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 32
    .line 33
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->b:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 34
    .line 35
    const v1, 0x7f0a0300

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 43
    .line 44
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->c:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 45
    .line 46
    const v1, 0x7f0a02f8

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    check-cast v1, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 54
    .line 55
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->d:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 56
    .line 57
    const v1, 0x7f0a02fb

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    check-cast v1, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 65
    .line 66
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->e:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 67
    .line 68
    const v1, 0x7f0a02ff

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    check-cast v1, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 76
    .line 77
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->f:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 78
    .line 79
    const v1, 0x7f0a02fa

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    check-cast v1, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 87
    .line 88
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->g:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 89
    .line 90
    const v1, 0x7f0a02fc

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    check-cast v1, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 98
    .line 99
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->h:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 100
    .line 101
    const v1, 0x7f0a02fe

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    check-cast v1, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 109
    .line 110
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->i:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 111
    .line 112
    const v1, 0x7f0a0301

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    check-cast v1, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 120
    .line 121
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->j:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 122
    .line 123
    const v1, 0x7f0a02f9

    .line 124
    .line 125
    .line 126
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    check-cast v1, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 131
    .line 132
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->k:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 133
    .line 134
    const v1, 0x7f0a0124

    .line 135
    .line 136
    .line 137
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->l:Landroid/view/View;

    .line 142
    .line 143
    const v1, 0x7f0a0125

    .line 144
    .line 145
    .line 146
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->m:Landroid/view/View;

    .line 151
    .line 152
    const v1, 0x7f0a010e

    .line 153
    .line 154
    .line 155
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->n:Landroid/view/View;

    .line 160
    .line 161
    const v1, 0x7f0a010f

    .line 162
    .line 163
    .line 164
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->o:Landroid/view/View;

    .line 169
    .line 170
    const v1, 0x7f0a0114

    .line 171
    .line 172
    .line 173
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->p:Landroid/view/View;

    .line 178
    .line 179
    const v1, 0x7f0a0115

    .line 180
    .line 181
    .line 182
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->q:Landroid/view/View;

    .line 187
    .line 188
    const v1, 0x7f0a0104

    .line 189
    .line 190
    .line 191
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->r:Landroid/view/View;

    .line 196
    .line 197
    const v1, 0x7f0a0105

    .line 198
    .line 199
    .line 200
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->s:Landroid/view/View;

    .line 205
    .line 206
    const v1, 0x7f0a010a

    .line 207
    .line 208
    .line 209
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->t:Landroid/view/View;

    .line 214
    .line 215
    const v1, 0x7f0a010b

    .line 216
    .line 217
    .line 218
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->u:Landroid/view/View;

    .line 223
    .line 224
    const v1, 0x7f0a0112

    .line 225
    .line 226
    .line 227
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->v:Landroid/view/View;

    .line 232
    .line 233
    const v1, 0x7f0a0113

    .line 234
    .line 235
    .line 236
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 237
    .line 238
    .line 239
    move-result-object v1

    .line 240
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->w:Landroid/view/View;

    .line 241
    .line 242
    const v1, 0x7f0a0108

    .line 243
    .line 244
    .line 245
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 246
    .line 247
    .line 248
    move-result-object v1

    .line 249
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->x:Landroid/view/View;

    .line 250
    .line 251
    const v1, 0x7f0a0109

    .line 252
    .line 253
    .line 254
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->y:Landroid/view/View;

    .line 259
    .line 260
    const v1, 0x7f0a010c

    .line 261
    .line 262
    .line 263
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 264
    .line 265
    .line 266
    move-result-object v1

    .line 267
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->z:Landroid/view/View;

    .line 268
    .line 269
    const v1, 0x7f0a010d

    .line 270
    .line 271
    .line 272
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 273
    .line 274
    .line 275
    move-result-object v1

    .line 276
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->C:Landroid/view/View;

    .line 277
    .line 278
    const v1, 0x7f0a0110

    .line 279
    .line 280
    .line 281
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 282
    .line 283
    .line 284
    move-result-object v1

    .line 285
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->D:Landroid/view/View;

    .line 286
    .line 287
    const v1, 0x7f0a0111

    .line 288
    .line 289
    .line 290
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 291
    .line 292
    .line 293
    move-result-object v1

    .line 294
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->E:Landroid/view/View;

    .line 295
    .line 296
    const v1, 0x7f0a0116

    .line 297
    .line 298
    .line 299
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 300
    .line 301
    .line 302
    move-result-object v1

    .line 303
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->H:Landroid/view/View;

    .line 304
    .line 305
    const v1, 0x7f0a0117

    .line 306
    .line 307
    .line 308
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 309
    .line 310
    .line 311
    move-result-object v1

    .line 312
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->I:Landroid/view/View;

    .line 313
    .line 314
    const v1, 0x7f0a0106

    .line 315
    .line 316
    .line 317
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 318
    .line 319
    .line 320
    move-result-object v1

    .line 321
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->K:Landroid/view/View;

    .line 322
    .line 323
    const v1, 0x7f0a0107

    .line 324
    .line 325
    .line 326
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 327
    .line 328
    .line 329
    move-result-object v1

    .line 330
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->L:Landroid/view/View;

    .line 331
    .line 332
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 333
    .line 334
    .line 335
    move-result-object v1

    .line 336
    invoke-virtual {v1}, Lcom/auraudio/music/skinloader/a;->G()Z

    .line 337
    .line 338
    .line 339
    move-result v1

    .line 340
    if-eqz v1, :cond_1

    .line 341
    .line 342
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->l:Landroid/view/View;

    .line 343
    .line 344
    iget-object v4, v0, Lcom/auraudio/music/Activity/EqActivity;->m:Landroid/view/View;

    .line 345
    .line 346
    iget-object v5, v0, Lcom/auraudio/music/Activity/EqActivity;->n:Landroid/view/View;

    .line 347
    .line 348
    iget-object v6, v0, Lcom/auraudio/music/Activity/EqActivity;->o:Landroid/view/View;

    .line 349
    .line 350
    iget-object v7, v0, Lcom/auraudio/music/Activity/EqActivity;->p:Landroid/view/View;

    .line 351
    .line 352
    iget-object v8, v0, Lcom/auraudio/music/Activity/EqActivity;->q:Landroid/view/View;

    .line 353
    .line 354
    iget-object v9, v0, Lcom/auraudio/music/Activity/EqActivity;->r:Landroid/view/View;

    .line 355
    .line 356
    iget-object v10, v0, Lcom/auraudio/music/Activity/EqActivity;->s:Landroid/view/View;

    .line 357
    .line 358
    iget-object v11, v0, Lcom/auraudio/music/Activity/EqActivity;->t:Landroid/view/View;

    .line 359
    .line 360
    iget-object v12, v0, Lcom/auraudio/music/Activity/EqActivity;->u:Landroid/view/View;

    .line 361
    .line 362
    iget-object v13, v0, Lcom/auraudio/music/Activity/EqActivity;->v:Landroid/view/View;

    .line 363
    .line 364
    iget-object v14, v0, Lcom/auraudio/music/Activity/EqActivity;->w:Landroid/view/View;

    .line 365
    .line 366
    iget-object v15, v0, Lcom/auraudio/music/Activity/EqActivity;->x:Landroid/view/View;

    .line 367
    .line 368
    iget-object v3, v0, Lcom/auraudio/music/Activity/EqActivity;->y:Landroid/view/View;

    .line 369
    .line 370
    iget-object v2, v0, Lcom/auraudio/music/Activity/EqActivity;->z:Landroid/view/View;

    .line 371
    .line 372
    move-object/from16 v21, v2

    .line 373
    .line 374
    iget-object v2, v0, Lcom/auraudio/music/Activity/EqActivity;->C:Landroid/view/View;

    .line 375
    .line 376
    move-object/from16 v22, v2

    .line 377
    .line 378
    iget-object v2, v0, Lcom/auraudio/music/Activity/EqActivity;->D:Landroid/view/View;

    .line 379
    .line 380
    move-object/from16 v23, v2

    .line 381
    .line 382
    iget-object v2, v0, Lcom/auraudio/music/Activity/EqActivity;->E:Landroid/view/View;

    .line 383
    .line 384
    move-object/from16 v24, v2

    .line 385
    .line 386
    iget-object v2, v0, Lcom/auraudio/music/Activity/EqActivity;->H:Landroid/view/View;

    .line 387
    .line 388
    move-object/from16 v25, v2

    .line 389
    .line 390
    iget-object v2, v0, Lcom/auraudio/music/Activity/EqActivity;->I:Landroid/view/View;

    .line 391
    .line 392
    move-object/from16 v26, v2

    .line 393
    .line 394
    iget-object v2, v0, Lcom/auraudio/music/Activity/EqActivity;->K:Landroid/view/View;

    .line 395
    .line 396
    move-object/from16 v27, v2

    .line 397
    .line 398
    iget-object v2, v0, Lcom/auraudio/music/Activity/EqActivity;->L:Landroid/view/View;

    .line 399
    .line 400
    move-object/from16 v28, v2

    .line 401
    .line 402
    const/16 v0, 0x16

    .line 403
    .line 404
    new-array v2, v0, [Landroid/view/View;

    .line 405
    .line 406
    const/4 v0, 0x0

    .line 407
    aput-object v1, v2, v0

    .line 408
    .line 409
    aput-object v4, v2, v20

    .line 410
    .line 411
    aput-object v5, v2, v19

    .line 412
    .line 413
    aput-object v6, v2, v18

    .line 414
    .line 415
    aput-object v7, v2, v17

    .line 416
    .line 417
    aput-object v8, v2, v16

    .line 418
    .line 419
    const/4 v0, 0x6

    .line 420
    aput-object v9, v2, v0

    .line 421
    .line 422
    const/4 v0, 0x7

    .line 423
    aput-object v10, v2, v0

    .line 424
    .line 425
    const/16 v0, 0x8

    .line 426
    .line 427
    aput-object v11, v2, v0

    .line 428
    .line 429
    const/16 v0, 0x9

    .line 430
    .line 431
    aput-object v12, v2, v0

    .line 432
    .line 433
    const/16 v0, 0xa

    .line 434
    .line 435
    aput-object v13, v2, v0

    .line 436
    .line 437
    const/16 v0, 0xb

    .line 438
    .line 439
    aput-object v14, v2, v0

    .line 440
    .line 441
    const/16 v0, 0xc

    .line 442
    .line 443
    aput-object v15, v2, v0

    .line 444
    .line 445
    const/16 v0, 0xd

    .line 446
    .line 447
    aput-object v3, v2, v0

    .line 448
    .line 449
    const/16 v0, 0xe

    .line 450
    .line 451
    aput-object v21, v2, v0

    .line 452
    .line 453
    const/16 v0, 0xf

    .line 454
    .line 455
    aput-object v22, v2, v0

    .line 456
    .line 457
    const/16 v0, 0x10

    .line 458
    .line 459
    aput-object v23, v2, v0

    .line 460
    .line 461
    const/16 v0, 0x11

    .line 462
    .line 463
    aput-object v24, v2, v0

    .line 464
    .line 465
    const/16 v0, 0x12

    .line 466
    .line 467
    aput-object v25, v2, v0

    .line 468
    .line 469
    const/16 v0, 0x13

    .line 470
    .line 471
    aput-object v26, v2, v0

    .line 472
    .line 473
    const/16 v0, 0x14

    .line 474
    .line 475
    aput-object v27, v2, v0

    .line 476
    .line 477
    const/16 v0, 0x15

    .line 478
    .line 479
    aput-object v28, v2, v0

    .line 480
    .line 481
    const/4 v0, 0x0

    .line 482
    :goto_0
    const/16 v1, 0x16

    .line 483
    .line 484
    if-ge v0, v1, :cond_0

    .line 485
    .line 486
    aget-object v1, v2, v0

    .line 487
    .line 488
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 489
    .line 490
    .line 491
    move-result-object v3

    .line 492
    const/4 v4, 0x0

    .line 493
    invoke-virtual {v3, v1, v4}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 494
    .line 495
    .line 496
    add-int/lit8 v0, v0, 0x1

    .line 497
    .line 498
    goto :goto_0

    .line 499
    :cond_0
    move-object/from16 v0, p0

    .line 500
    .line 501
    goto/16 :goto_2

    .line 502
    .line 503
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 504
    .line 505
    .line 506
    move-result v0

    .line 507
    if-eqz v0, :cond_0

    .line 508
    .line 509
    move-object/from16 v0, p0

    .line 510
    .line 511
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->l:Landroid/view/View;

    .line 512
    .line 513
    iget-object v2, v0, Lcom/auraudio/music/Activity/EqActivity;->m:Landroid/view/View;

    .line 514
    .line 515
    iget-object v3, v0, Lcom/auraudio/music/Activity/EqActivity;->n:Landroid/view/View;

    .line 516
    .line 517
    iget-object v4, v0, Lcom/auraudio/music/Activity/EqActivity;->o:Landroid/view/View;

    .line 518
    .line 519
    iget-object v5, v0, Lcom/auraudio/music/Activity/EqActivity;->p:Landroid/view/View;

    .line 520
    .line 521
    iget-object v6, v0, Lcom/auraudio/music/Activity/EqActivity;->q:Landroid/view/View;

    .line 522
    .line 523
    iget-object v7, v0, Lcom/auraudio/music/Activity/EqActivity;->r:Landroid/view/View;

    .line 524
    .line 525
    iget-object v8, v0, Lcom/auraudio/music/Activity/EqActivity;->s:Landroid/view/View;

    .line 526
    .line 527
    iget-object v9, v0, Lcom/auraudio/music/Activity/EqActivity;->t:Landroid/view/View;

    .line 528
    .line 529
    iget-object v10, v0, Lcom/auraudio/music/Activity/EqActivity;->u:Landroid/view/View;

    .line 530
    .line 531
    iget-object v11, v0, Lcom/auraudio/music/Activity/EqActivity;->v:Landroid/view/View;

    .line 532
    .line 533
    iget-object v12, v0, Lcom/auraudio/music/Activity/EqActivity;->w:Landroid/view/View;

    .line 534
    .line 535
    iget-object v13, v0, Lcom/auraudio/music/Activity/EqActivity;->x:Landroid/view/View;

    .line 536
    .line 537
    iget-object v14, v0, Lcom/auraudio/music/Activity/EqActivity;->y:Landroid/view/View;

    .line 538
    .line 539
    iget-object v15, v0, Lcom/auraudio/music/Activity/EqActivity;->z:Landroid/view/View;

    .line 540
    .line 541
    move-object/from16 v21, v15

    .line 542
    .line 543
    iget-object v15, v0, Lcom/auraudio/music/Activity/EqActivity;->C:Landroid/view/View;

    .line 544
    .line 545
    move-object/from16 v22, v15

    .line 546
    .line 547
    iget-object v15, v0, Lcom/auraudio/music/Activity/EqActivity;->D:Landroid/view/View;

    .line 548
    .line 549
    move-object/from16 v23, v15

    .line 550
    .line 551
    iget-object v15, v0, Lcom/auraudio/music/Activity/EqActivity;->E:Landroid/view/View;

    .line 552
    .line 553
    move-object/from16 v24, v15

    .line 554
    .line 555
    iget-object v15, v0, Lcom/auraudio/music/Activity/EqActivity;->H:Landroid/view/View;

    .line 556
    .line 557
    move-object/from16 v25, v15

    .line 558
    .line 559
    iget-object v15, v0, Lcom/auraudio/music/Activity/EqActivity;->I:Landroid/view/View;

    .line 560
    .line 561
    move-object/from16 v26, v15

    .line 562
    .line 563
    iget-object v15, v0, Lcom/auraudio/music/Activity/EqActivity;->K:Landroid/view/View;

    .line 564
    .line 565
    move-object/from16 v27, v15

    .line 566
    .line 567
    iget-object v15, v0, Lcom/auraudio/music/Activity/EqActivity;->L:Landroid/view/View;

    .line 568
    .line 569
    move-object/from16 v28, v15

    .line 570
    .line 571
    const/16 v0, 0x16

    .line 572
    .line 573
    new-array v15, v0, [Landroid/view/View;

    .line 574
    .line 575
    const/4 v0, 0x0

    .line 576
    aput-object v1, v15, v0

    .line 577
    .line 578
    aput-object v2, v15, v20

    .line 579
    .line 580
    aput-object v3, v15, v19

    .line 581
    .line 582
    aput-object v4, v15, v18

    .line 583
    .line 584
    aput-object v5, v15, v17

    .line 585
    .line 586
    aput-object v6, v15, v16

    .line 587
    .line 588
    const/4 v1, 0x6

    .line 589
    aput-object v7, v15, v1

    .line 590
    .line 591
    const/4 v1, 0x7

    .line 592
    aput-object v8, v15, v1

    .line 593
    .line 594
    const/16 v1, 0x8

    .line 595
    .line 596
    aput-object v9, v15, v1

    .line 597
    .line 598
    const/16 v1, 0x9

    .line 599
    .line 600
    aput-object v10, v15, v1

    .line 601
    .line 602
    const/16 v1, 0xa

    .line 603
    .line 604
    aput-object v11, v15, v1

    .line 605
    .line 606
    const/16 v1, 0xb

    .line 607
    .line 608
    aput-object v12, v15, v1

    .line 609
    .line 610
    const/16 v1, 0xc

    .line 611
    .line 612
    aput-object v13, v15, v1

    .line 613
    .line 614
    const/16 v1, 0xd

    .line 615
    .line 616
    aput-object v14, v15, v1

    .line 617
    .line 618
    const/16 v1, 0xe

    .line 619
    .line 620
    aput-object v21, v15, v1

    .line 621
    .line 622
    const/16 v1, 0xf

    .line 623
    .line 624
    aput-object v22, v15, v1

    .line 625
    .line 626
    const/16 v1, 0x10

    .line 627
    .line 628
    aput-object v23, v15, v1

    .line 629
    .line 630
    const/16 v1, 0x11

    .line 631
    .line 632
    aput-object v24, v15, v1

    .line 633
    .line 634
    const/16 v1, 0x12

    .line 635
    .line 636
    aput-object v25, v15, v1

    .line 637
    .line 638
    const/16 v1, 0x13

    .line 639
    .line 640
    aput-object v26, v15, v1

    .line 641
    .line 642
    const/16 v1, 0x14

    .line 643
    .line 644
    aput-object v27, v15, v1

    .line 645
    .line 646
    const/16 v1, 0x15

    .line 647
    .line 648
    aput-object v28, v15, v1

    .line 649
    .line 650
    const/16 v0, 0x16

    .line 651
    .line 652
    const/4 v3, 0x0

    .line 653
    :goto_1
    if-ge v3, v0, :cond_0

    .line 654
    .line 655
    aget-object v1, v15, v3

    .line 656
    .line 657
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 658
    .line 659
    .line 660
    move-result-object v2

    .line 661
    check-cast v1, Landroid/widget/ImageView;

    .line 662
    .line 663
    const v4, 0x7f0603eb

    .line 664
    .line 665
    .line 666
    invoke-virtual {v2, v1, v4}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 667
    .line 668
    .line 669
    add-int/lit8 v3, v3, 0x1

    .line 670
    .line 671
    goto :goto_1

    .line 672
    :goto_2
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->l:Landroid/view/View;

    .line 673
    .line 674
    new-instance v2, Ljava/lang/StringBuilder;

    .line 675
    .line 676
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 677
    .line 678
    .line 679
    const-string v3, "Amp,"

    .line 680
    .line 681
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 682
    .line 683
    .line 684
    const v4, 0x7f13010e

    .line 685
    .line 686
    .line 687
    invoke-virtual {v0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 688
    .line 689
    .line 690
    move-result-object v5

    .line 691
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 692
    .line 693
    .line 694
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 695
    .line 696
    .line 697
    move-result-object v2

    .line 698
    invoke-virtual {v1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 699
    .line 700
    .line 701
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->l:Landroid/view/View;

    .line 702
    .line 703
    new-instance v2, Lcom/auraudio/music/Activity/z1;

    .line 704
    .line 705
    invoke-direct {v2, v0}, Lcom/auraudio/music/Activity/z1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 706
    .line 707
    .line 708
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 709
    .line 710
    .line 711
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->m:Landroid/view/View;

    .line 712
    .line 713
    new-instance v2, Ljava/lang/StringBuilder;

    .line 714
    .line 715
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 716
    .line 717
    .line 718
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 719
    .line 720
    .line 721
    const v3, 0x7f13012c

    .line 722
    .line 723
    .line 724
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 725
    .line 726
    .line 727
    move-result-object v5

    .line 728
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 729
    .line 730
    .line 731
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 732
    .line 733
    .line 734
    move-result-object v2

    .line 735
    invoke-virtual {v1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 736
    .line 737
    .line 738
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->m:Landroid/view/View;

    .line 739
    .line 740
    new-instance v2, Lcom/auraudio/music/Activity/L1;

    .line 741
    .line 742
    invoke-direct {v2, v0}, Lcom/auraudio/music/Activity/L1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 743
    .line 744
    .line 745
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 746
    .line 747
    .line 748
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->n:Landroid/view/View;

    .line 749
    .line 750
    new-instance v2, Ljava/lang/StringBuilder;

    .line 751
    .line 752
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 753
    .line 754
    .line 755
    const-string v5, "31,"

    .line 756
    .line 757
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 758
    .line 759
    .line 760
    invoke-virtual {v0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 761
    .line 762
    .line 763
    move-result-object v6

    .line 764
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 765
    .line 766
    .line 767
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 768
    .line 769
    .line 770
    move-result-object v2

    .line 771
    invoke-virtual {v1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 772
    .line 773
    .line 774
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->n:Landroid/view/View;

    .line 775
    .line 776
    new-instance v2, Lcom/auraudio/music/Activity/Q1;

    .line 777
    .line 778
    invoke-direct {v2, v0}, Lcom/auraudio/music/Activity/Q1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 779
    .line 780
    .line 781
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 782
    .line 783
    .line 784
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->o:Landroid/view/View;

    .line 785
    .line 786
    new-instance v2, Ljava/lang/StringBuilder;

    .line 787
    .line 788
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 789
    .line 790
    .line 791
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 792
    .line 793
    .line 794
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 795
    .line 796
    .line 797
    move-result-object v5

    .line 798
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 799
    .line 800
    .line 801
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 802
    .line 803
    .line 804
    move-result-object v2

    .line 805
    invoke-virtual {v1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 806
    .line 807
    .line 808
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->o:Landroid/view/View;

    .line 809
    .line 810
    new-instance v2, Lcom/auraudio/music/Activity/R1;

    .line 811
    .line 812
    invoke-direct {v2, v0}, Lcom/auraudio/music/Activity/R1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 813
    .line 814
    .line 815
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 816
    .line 817
    .line 818
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->p:Landroid/view/View;

    .line 819
    .line 820
    new-instance v2, Ljava/lang/StringBuilder;

    .line 821
    .line 822
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 823
    .line 824
    .line 825
    const-string v5, "62,"

    .line 826
    .line 827
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 828
    .line 829
    .line 830
    invoke-virtual {v0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 831
    .line 832
    .line 833
    move-result-object v6

    .line 834
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 835
    .line 836
    .line 837
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 838
    .line 839
    .line 840
    move-result-object v2

    .line 841
    invoke-virtual {v1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 842
    .line 843
    .line 844
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->p:Landroid/view/View;

    .line 845
    .line 846
    new-instance v2, Lcom/auraudio/music/Activity/S1;

    .line 847
    .line 848
    invoke-direct {v2, v0}, Lcom/auraudio/music/Activity/S1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 849
    .line 850
    .line 851
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 852
    .line 853
    .line 854
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->q:Landroid/view/View;

    .line 855
    .line 856
    new-instance v2, Ljava/lang/StringBuilder;

    .line 857
    .line 858
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 859
    .line 860
    .line 861
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 862
    .line 863
    .line 864
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 865
    .line 866
    .line 867
    move-result-object v5

    .line 868
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 869
    .line 870
    .line 871
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 872
    .line 873
    .line 874
    move-result-object v2

    .line 875
    invoke-virtual {v1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 876
    .line 877
    .line 878
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->q:Landroid/view/View;

    .line 879
    .line 880
    new-instance v2, Lcom/auraudio/music/Activity/T1;

    .line 881
    .line 882
    invoke-direct {v2, v0}, Lcom/auraudio/music/Activity/T1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 883
    .line 884
    .line 885
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 886
    .line 887
    .line 888
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->r:Landroid/view/View;

    .line 889
    .line 890
    new-instance v2, Ljava/lang/StringBuilder;

    .line 891
    .line 892
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 893
    .line 894
    .line 895
    const-string v5, "125,"

    .line 896
    .line 897
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 898
    .line 899
    .line 900
    invoke-virtual {v0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 901
    .line 902
    .line 903
    move-result-object v6

    .line 904
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 905
    .line 906
    .line 907
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 908
    .line 909
    .line 910
    move-result-object v2

    .line 911
    invoke-virtual {v1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 912
    .line 913
    .line 914
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->r:Landroid/view/View;

    .line 915
    .line 916
    new-instance v2, Lcom/auraudio/music/Activity/U1;

    .line 917
    .line 918
    invoke-direct {v2, v0}, Lcom/auraudio/music/Activity/U1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 919
    .line 920
    .line 921
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 922
    .line 923
    .line 924
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->s:Landroid/view/View;

    .line 925
    .line 926
    new-instance v2, Ljava/lang/StringBuilder;

    .line 927
    .line 928
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 929
    .line 930
    .line 931
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 932
    .line 933
    .line 934
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 935
    .line 936
    .line 937
    move-result-object v5

    .line 938
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 939
    .line 940
    .line 941
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 942
    .line 943
    .line 944
    move-result-object v2

    .line 945
    invoke-virtual {v1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 946
    .line 947
    .line 948
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->s:Landroid/view/View;

    .line 949
    .line 950
    new-instance v2, Lcom/auraudio/music/Activity/V1;

    .line 951
    .line 952
    invoke-direct {v2, v0}, Lcom/auraudio/music/Activity/V1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 953
    .line 954
    .line 955
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 956
    .line 957
    .line 958
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->t:Landroid/view/View;

    .line 959
    .line 960
    new-instance v2, Ljava/lang/StringBuilder;

    .line 961
    .line 962
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 963
    .line 964
    .line 965
    const-string v5, "250,"

    .line 966
    .line 967
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 968
    .line 969
    .line 970
    invoke-virtual {v0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 971
    .line 972
    .line 973
    move-result-object v6

    .line 974
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 975
    .line 976
    .line 977
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 978
    .line 979
    .line 980
    move-result-object v2

    .line 981
    invoke-virtual {v1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 982
    .line 983
    .line 984
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->t:Landroid/view/View;

    .line 985
    .line 986
    new-instance v2, Lcom/auraudio/music/Activity/W1;

    .line 987
    .line 988
    invoke-direct {v2, v0}, Lcom/auraudio/music/Activity/W1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 989
    .line 990
    .line 991
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 992
    .line 993
    .line 994
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->u:Landroid/view/View;

    .line 995
    .line 996
    new-instance v2, Ljava/lang/StringBuilder;

    .line 997
    .line 998
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 999
    .line 1000
    .line 1001
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1002
    .line 1003
    .line 1004
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1005
    .line 1006
    .line 1007
    move-result-object v5

    .line 1008
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1009
    .line 1010
    .line 1011
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1012
    .line 1013
    .line 1014
    move-result-object v2

    .line 1015
    invoke-virtual {v1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 1016
    .line 1017
    .line 1018
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->u:Landroid/view/View;

    .line 1019
    .line 1020
    new-instance v2, Lcom/auraudio/music/Activity/X1;

    .line 1021
    .line 1022
    invoke-direct {v2, v0}, Lcom/auraudio/music/Activity/X1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 1023
    .line 1024
    .line 1025
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1026
    .line 1027
    .line 1028
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->v:Landroid/view/View;

    .line 1029
    .line 1030
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1031
    .line 1032
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 1033
    .line 1034
    .line 1035
    const-string v5, "500,"

    .line 1036
    .line 1037
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1038
    .line 1039
    .line 1040
    invoke-virtual {v0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1041
    .line 1042
    .line 1043
    move-result-object v6

    .line 1044
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1045
    .line 1046
    .line 1047
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1048
    .line 1049
    .line 1050
    move-result-object v2

    .line 1051
    invoke-virtual {v1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 1052
    .line 1053
    .line 1054
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->v:Landroid/view/View;

    .line 1055
    .line 1056
    new-instance v2, Lcom/auraudio/music/Activity/A1;

    .line 1057
    .line 1058
    invoke-direct {v2, v0}, Lcom/auraudio/music/Activity/A1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 1059
    .line 1060
    .line 1061
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1062
    .line 1063
    .line 1064
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->w:Landroid/view/View;

    .line 1065
    .line 1066
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1067
    .line 1068
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 1069
    .line 1070
    .line 1071
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1072
    .line 1073
    .line 1074
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1075
    .line 1076
    .line 1077
    move-result-object v5

    .line 1078
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1079
    .line 1080
    .line 1081
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1082
    .line 1083
    .line 1084
    move-result-object v2

    .line 1085
    invoke-virtual {v1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 1086
    .line 1087
    .line 1088
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->w:Landroid/view/View;

    .line 1089
    .line 1090
    new-instance v2, Lcom/auraudio/music/Activity/B1;

    .line 1091
    .line 1092
    invoke-direct {v2, v0}, Lcom/auraudio/music/Activity/B1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 1093
    .line 1094
    .line 1095
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1096
    .line 1097
    .line 1098
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->x:Landroid/view/View;

    .line 1099
    .line 1100
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1101
    .line 1102
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 1103
    .line 1104
    .line 1105
    const-string v5, "1k,"

    .line 1106
    .line 1107
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1108
    .line 1109
    .line 1110
    invoke-virtual {v0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1111
    .line 1112
    .line 1113
    move-result-object v6

    .line 1114
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1115
    .line 1116
    .line 1117
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1118
    .line 1119
    .line 1120
    move-result-object v2

    .line 1121
    invoke-virtual {v1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 1122
    .line 1123
    .line 1124
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->x:Landroid/view/View;

    .line 1125
    .line 1126
    new-instance v2, Lcom/auraudio/music/Activity/C1;

    .line 1127
    .line 1128
    invoke-direct {v2, v0}, Lcom/auraudio/music/Activity/C1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 1129
    .line 1130
    .line 1131
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1132
    .line 1133
    .line 1134
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->y:Landroid/view/View;

    .line 1135
    .line 1136
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1137
    .line 1138
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 1139
    .line 1140
    .line 1141
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1142
    .line 1143
    .line 1144
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1145
    .line 1146
    .line 1147
    move-result-object v5

    .line 1148
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1149
    .line 1150
    .line 1151
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1152
    .line 1153
    .line 1154
    move-result-object v2

    .line 1155
    invoke-virtual {v1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 1156
    .line 1157
    .line 1158
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->y:Landroid/view/View;

    .line 1159
    .line 1160
    new-instance v2, Lcom/auraudio/music/Activity/E1;

    .line 1161
    .line 1162
    invoke-direct {v2, v0}, Lcom/auraudio/music/Activity/E1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 1163
    .line 1164
    .line 1165
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1166
    .line 1167
    .line 1168
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->z:Landroid/view/View;

    .line 1169
    .line 1170
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1171
    .line 1172
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 1173
    .line 1174
    .line 1175
    const-string v5, "2k,"

    .line 1176
    .line 1177
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1178
    .line 1179
    .line 1180
    invoke-virtual {v0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1181
    .line 1182
    .line 1183
    move-result-object v6

    .line 1184
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1185
    .line 1186
    .line 1187
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1188
    .line 1189
    .line 1190
    move-result-object v2

    .line 1191
    invoke-virtual {v1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 1192
    .line 1193
    .line 1194
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->z:Landroid/view/View;

    .line 1195
    .line 1196
    new-instance v2, Lcom/auraudio/music/Activity/F1;

    .line 1197
    .line 1198
    invoke-direct {v2, v0}, Lcom/auraudio/music/Activity/F1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 1199
    .line 1200
    .line 1201
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1202
    .line 1203
    .line 1204
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->C:Landroid/view/View;

    .line 1205
    .line 1206
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1207
    .line 1208
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 1209
    .line 1210
    .line 1211
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1212
    .line 1213
    .line 1214
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1215
    .line 1216
    .line 1217
    move-result-object v5

    .line 1218
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1219
    .line 1220
    .line 1221
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1222
    .line 1223
    .line 1224
    move-result-object v2

    .line 1225
    invoke-virtual {v1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 1226
    .line 1227
    .line 1228
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->C:Landroid/view/View;

    .line 1229
    .line 1230
    new-instance v2, Lcom/auraudio/music/Activity/G1;

    .line 1231
    .line 1232
    invoke-direct {v2, v0}, Lcom/auraudio/music/Activity/G1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 1233
    .line 1234
    .line 1235
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1236
    .line 1237
    .line 1238
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->D:Landroid/view/View;

    .line 1239
    .line 1240
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1241
    .line 1242
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 1243
    .line 1244
    .line 1245
    const-string v5, "4k,"

    .line 1246
    .line 1247
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1248
    .line 1249
    .line 1250
    invoke-virtual {v0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1251
    .line 1252
    .line 1253
    move-result-object v6

    .line 1254
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1255
    .line 1256
    .line 1257
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1258
    .line 1259
    .line 1260
    move-result-object v2

    .line 1261
    invoke-virtual {v1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 1262
    .line 1263
    .line 1264
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->D:Landroid/view/View;

    .line 1265
    .line 1266
    new-instance v2, Lcom/auraudio/music/Activity/H1;

    .line 1267
    .line 1268
    invoke-direct {v2, v0}, Lcom/auraudio/music/Activity/H1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 1269
    .line 1270
    .line 1271
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1272
    .line 1273
    .line 1274
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->E:Landroid/view/View;

    .line 1275
    .line 1276
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1277
    .line 1278
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 1279
    .line 1280
    .line 1281
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1282
    .line 1283
    .line 1284
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1285
    .line 1286
    .line 1287
    move-result-object v5

    .line 1288
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1289
    .line 1290
    .line 1291
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1292
    .line 1293
    .line 1294
    move-result-object v2

    .line 1295
    invoke-virtual {v1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 1296
    .line 1297
    .line 1298
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->E:Landroid/view/View;

    .line 1299
    .line 1300
    new-instance v2, Lcom/auraudio/music/Activity/I1;

    .line 1301
    .line 1302
    invoke-direct {v2, v0}, Lcom/auraudio/music/Activity/I1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 1303
    .line 1304
    .line 1305
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1306
    .line 1307
    .line 1308
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->H:Landroid/view/View;

    .line 1309
    .line 1310
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1311
    .line 1312
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 1313
    .line 1314
    .line 1315
    const-string v5, "8k,"

    .line 1316
    .line 1317
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1318
    .line 1319
    .line 1320
    invoke-virtual {v0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1321
    .line 1322
    .line 1323
    move-result-object v6

    .line 1324
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1325
    .line 1326
    .line 1327
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1328
    .line 1329
    .line 1330
    move-result-object v2

    .line 1331
    invoke-virtual {v1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 1332
    .line 1333
    .line 1334
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->H:Landroid/view/View;

    .line 1335
    .line 1336
    new-instance v2, Lcom/auraudio/music/Activity/J1;

    .line 1337
    .line 1338
    invoke-direct {v2, v0}, Lcom/auraudio/music/Activity/J1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 1339
    .line 1340
    .line 1341
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1342
    .line 1343
    .line 1344
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->I:Landroid/view/View;

    .line 1345
    .line 1346
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1347
    .line 1348
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 1349
    .line 1350
    .line 1351
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1352
    .line 1353
    .line 1354
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1355
    .line 1356
    .line 1357
    move-result-object v5

    .line 1358
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1359
    .line 1360
    .line 1361
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1362
    .line 1363
    .line 1364
    move-result-object v2

    .line 1365
    invoke-virtual {v1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 1366
    .line 1367
    .line 1368
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->I:Landroid/view/View;

    .line 1369
    .line 1370
    new-instance v2, Lcom/auraudio/music/Activity/K1;

    .line 1371
    .line 1372
    invoke-direct {v2, v0}, Lcom/auraudio/music/Activity/K1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 1373
    .line 1374
    .line 1375
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1376
    .line 1377
    .line 1378
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->K:Landroid/view/View;

    .line 1379
    .line 1380
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1381
    .line 1382
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 1383
    .line 1384
    .line 1385
    const-string v5, "16k,"

    .line 1386
    .line 1387
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1388
    .line 1389
    .line 1390
    invoke-virtual {v0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1391
    .line 1392
    .line 1393
    move-result-object v4

    .line 1394
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1395
    .line 1396
    .line 1397
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1398
    .line 1399
    .line 1400
    move-result-object v2

    .line 1401
    invoke-virtual {v1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 1402
    .line 1403
    .line 1404
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->K:Landroid/view/View;

    .line 1405
    .line 1406
    new-instance v2, Lcom/auraudio/music/Activity/M1;

    .line 1407
    .line 1408
    invoke-direct {v2, v0}, Lcom/auraudio/music/Activity/M1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 1409
    .line 1410
    .line 1411
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1412
    .line 1413
    .line 1414
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->L:Landroid/view/View;

    .line 1415
    .line 1416
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1417
    .line 1418
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 1419
    .line 1420
    .line 1421
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1422
    .line 1423
    .line 1424
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1425
    .line 1426
    .line 1427
    move-result-object v3

    .line 1428
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1429
    .line 1430
    .line 1431
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1432
    .line 1433
    .line 1434
    move-result-object v2

    .line 1435
    invoke-virtual {v1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 1436
    .line 1437
    .line 1438
    iget-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->L:Landroid/view/View;

    .line 1439
    .line 1440
    new-instance v2, Lcom/auraudio/music/Activity/N1;

    .line 1441
    .line 1442
    invoke-direct {v2, v0}, Lcom/auraudio/music/Activity/N1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 1443
    .line 1444
    .line 1445
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1446
    .line 1447
    .line 1448
    const v1, 0x7f0a00df

    .line 1449
    .line 1450
    .line 1451
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 1452
    .line 1453
    .line 1454
    move-result-object v1

    .line 1455
    check-cast v1, Lcom/auraudio/music/ui/widgets/BezierCurveChart;

    .line 1456
    .line 1457
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->h1:Lcom/auraudio/music/ui/widgets/BezierCurveChart;

    .line 1458
    .line 1459
    const v1, 0x7f0a0771

    .line 1460
    .line 1461
    .line 1462
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 1463
    .line 1464
    .line 1465
    move-result-object v1

    .line 1466
    check-cast v1, Lcom/auraudio/music/ui/widgets/MyHofizontalScrollView;

    .line 1467
    .line 1468
    iput-object v1, v0, Lcom/auraudio/music/Activity/EqActivity;->g1:Lcom/auraudio/music/ui/widgets/MyHofizontalScrollView;

    .line 1469
    .line 1470
    new-instance v2, Lcom/auraudio/music/Activity/P1;

    .line 1471
    .line 1472
    invoke-direct {v2, v0}, Lcom/auraudio/music/Activity/P1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 1473
    .line 1474
    .line 1475
    invoke-virtual {v1, v2}, Lcom/auraudio/music/ui/widgets/MyHofizontalScrollView;->setOnScrollViewListener(Lcom/auraudio/music/ui/widgets/MyHofizontalScrollView$a;)V

    .line 1476
    .line 1477
    .line 1478
    return-void
.end method

.method public final S5(Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;)V
    .locals 6

    .line 1
    const-string v0, "KEY_EQ"

    .line 2
    .line 3
    const v1, 0x7f13026c

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    iget-object v3, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {v2, v0, v3}, Lcom/auraudio/music/soundeffect/PluginDataManager;->isExists(Ljava/lang/String;Ljava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const v2, 0x7f13052e

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-static {v0, v2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    new-instance v0, Lcom/auraudio/music/Activity/s1;

    .line 33
    .line 34
    invoke-direct {v0, p0, p1, p1}, Lcom/auraudio/music/Activity/s1;-><init>(Lcom/auraudio/music/Activity/EqActivity;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;)V

    .line 35
    .line 36
    .line 37
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :catch_0
    move-exception p1

    .line 42
    goto :goto_0

    .line 43
    :catch_1
    move-exception p1

    .line 44
    goto/16 :goto_1

    .line 45
    .line 46
    :cond_0
    iget-object v2, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {p0, v2}, Lcom/auraudio/music/Activity/EqActivity;->q6(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    iget-object v2, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;->value:[F

    .line 52
    .line 53
    invoke-virtual {p0, v2}, Lcom/auraudio/music/Activity/EqActivity;->e6([F)V

    .line 54
    .line 55
    .line 56
    invoke-direct {p0}, Lcom/auraudio/music/Activity/EqActivity;->updateDatas()V

    .line 57
    .line 58
    .line 59
    new-instance v2, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    .line 60
    .line 61
    invoke-direct {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;-><init>()V

    .line 62
    .line 63
    .line 64
    iget-object v3, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 65
    .line 66
    invoke-virtual {v2, v3}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setName(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    new-instance v3, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;

    .line 70
    .line 71
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getId()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getName()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    invoke-direct {v3, v4, v5, p1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v2, v3}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setPluginData(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;)V

    .line 83
    .line 84
    .line 85
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    invoke-virtual {v3, v0, v2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->addDataItem(Ljava/lang/String;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    .line 90
    .line 91
    .line 92
    new-instance v0, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 93
    .line 94
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getId()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getName()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    const/4 v5, 0x0

    .line 103
    invoke-direct {v0, v3, v4, v5}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 104
    .line 105
    .line 106
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    if-eqz v3, :cond_1

    .line 115
    .line 116
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    invoke-static {v3}, LO5/g;->h(Landroid/content/Context;)Z

    .line 121
    .line 122
    .line 123
    move-result v3

    .line 124
    if-eqz v3, :cond_1

    .line 125
    .line 126
    const-string v3, "eq"

    .line 127
    .line 128
    invoke-virtual {p0, v3, v0, v2}, Lcom/auraudio/music/Activity/EqActivity;->H4(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    .line 129
    .line 130
    .line 131
    :cond_1
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    new-instance v3, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 136
    .line 137
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getId()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    iget-object v4, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 142
    .line 143
    invoke-direct {v3, v2, v4, v5}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v0, v3}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 147
    .line 148
    .line 149
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    iget-object p1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 154
    .line 155
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_0
    .catch Lcom/auraudio/music/qr/QrManager$BusinessException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 156
    .line 157
    .line 158
    goto :goto_2

    .line 159
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 160
    .line 161
    .line 162
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    goto :goto_2

    .line 174
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 175
    .line 176
    .line 177
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    :goto_2
    return-void
.end method

.method public T1(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;IZ)V
    .locals 7

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const p2, 0x7f0a0008

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    const/high16 v1, 0x40000000    # 2.0f

    .line 10
    .line 11
    if-eq p1, p2, :cond_0

    .line 12
    .line 13
    packed-switch p1, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    goto/16 :goto_0

    .line 17
    .line 18
    :pswitch_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->k0:[F

    .line 19
    .line 20
    iget-object p2, p0, Lcom/auraudio/music/Activity/EqActivity;->j:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 21
    .line 22
    invoke-virtual {p2}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->getprogress()I

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    add-int/lit8 p2, p2, -0x18

    .line 27
    .line 28
    int-to-float p2, p2

    .line 29
    div-float/2addr p2, v1

    .line 30
    const/16 v2, 0x9

    .line 31
    .line 32
    aput p2, p1, v2

    .line 33
    .line 34
    goto/16 :goto_0

    .line 35
    .line 36
    :pswitch_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->k0:[F

    .line 37
    .line 38
    iget-object p2, p0, Lcom/auraudio/music/Activity/EqActivity;->c:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 39
    .line 40
    invoke-virtual {p2}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->getprogress()I

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    add-int/lit8 p2, p2, -0x18

    .line 45
    .line 46
    int-to-float p2, p2

    .line 47
    div-float/2addr p2, v1

    .line 48
    const/4 v2, 0x2

    .line 49
    aput p2, p1, v2

    .line 50
    .line 51
    goto/16 :goto_0

    .line 52
    .line 53
    :pswitch_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->k0:[F

    .line 54
    .line 55
    iget-object p2, p0, Lcom/auraudio/music/Activity/EqActivity;->f:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 56
    .line 57
    invoke-virtual {p2}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->getprogress()I

    .line 58
    .line 59
    .line 60
    move-result p2

    .line 61
    add-int/lit8 p2, p2, -0x18

    .line 62
    .line 63
    int-to-float p2, p2

    .line 64
    div-float/2addr p2, v1

    .line 65
    const/4 v2, 0x5

    .line 66
    aput p2, p1, v2

    .line 67
    .line 68
    goto/16 :goto_0

    .line 69
    .line 70
    :pswitch_3
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->k0:[F

    .line 71
    .line 72
    iget-object p2, p0, Lcom/auraudio/music/Activity/EqActivity;->i:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 73
    .line 74
    invoke-virtual {p2}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->getprogress()I

    .line 75
    .line 76
    .line 77
    move-result p2

    .line 78
    add-int/lit8 p2, p2, -0x18

    .line 79
    .line 80
    int-to-float p2, p2

    .line 81
    div-float/2addr p2, v1

    .line 82
    const/16 v2, 0x8

    .line 83
    .line 84
    aput p2, p1, v2

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :pswitch_4
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->k0:[F

    .line 88
    .line 89
    iget-object p2, p0, Lcom/auraudio/music/Activity/EqActivity;->b:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 90
    .line 91
    invoke-virtual {p2}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->getprogress()I

    .line 92
    .line 93
    .line 94
    move-result p2

    .line 95
    add-int/lit8 p2, p2, -0x18

    .line 96
    .line 97
    int-to-float p2, p2

    .line 98
    div-float/2addr p2, v1

    .line 99
    aput p2, p1, v0

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :pswitch_5
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->k0:[F

    .line 103
    .line 104
    iget-object p2, p0, Lcom/auraudio/music/Activity/EqActivity;->h:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 105
    .line 106
    invoke-virtual {p2}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->getprogress()I

    .line 107
    .line 108
    .line 109
    move-result p2

    .line 110
    add-int/lit8 p2, p2, -0x18

    .line 111
    .line 112
    int-to-float p2, p2

    .line 113
    div-float/2addr p2, v1

    .line 114
    const/4 v2, 0x7

    .line 115
    aput p2, p1, v2

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :pswitch_6
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->k0:[F

    .line 119
    .line 120
    iget-object p2, p0, Lcom/auraudio/music/Activity/EqActivity;->e:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 121
    .line 122
    invoke-virtual {p2}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->getprogress()I

    .line 123
    .line 124
    .line 125
    move-result p2

    .line 126
    add-int/lit8 p2, p2, -0x18

    .line 127
    .line 128
    int-to-float p2, p2

    .line 129
    div-float/2addr p2, v1

    .line 130
    const/4 v2, 0x4

    .line 131
    aput p2, p1, v2

    .line 132
    .line 133
    goto :goto_0

    .line 134
    :pswitch_7
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->k0:[F

    .line 135
    .line 136
    iget-object p2, p0, Lcom/auraudio/music/Activity/EqActivity;->g:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 137
    .line 138
    invoke-virtual {p2}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->getprogress()I

    .line 139
    .line 140
    .line 141
    move-result p2

    .line 142
    add-int/lit8 p2, p2, -0x18

    .line 143
    .line 144
    int-to-float p2, p2

    .line 145
    div-float/2addr p2, v1

    .line 146
    const/4 v2, 0x6

    .line 147
    aput p2, p1, v2

    .line 148
    .line 149
    goto :goto_0

    .line 150
    :pswitch_8
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->k0:[F

    .line 151
    .line 152
    iget-object p2, p0, Lcom/auraudio/music/Activity/EqActivity;->k:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 153
    .line 154
    invoke-virtual {p2}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->getprogress()I

    .line 155
    .line 156
    .line 157
    move-result p2

    .line 158
    add-int/lit8 p2, p2, -0x18

    .line 159
    .line 160
    int-to-float p2, p2

    .line 161
    div-float/2addr p2, v1

    .line 162
    const/16 v2, 0xa

    .line 163
    .line 164
    aput p2, p1, v2

    .line 165
    .line 166
    goto :goto_0

    .line 167
    :pswitch_9
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->k0:[F

    .line 168
    .line 169
    iget-object p2, p0, Lcom/auraudio/music/Activity/EqActivity;->d:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 170
    .line 171
    invoke-virtual {p2}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->getprogress()I

    .line 172
    .line 173
    .line 174
    move-result p2

    .line 175
    add-int/lit8 p2, p2, -0x18

    .line 176
    .line 177
    int-to-float p2, p2

    .line 178
    div-float/2addr p2, v1

    .line 179
    const/4 v2, 0x3

    .line 180
    aput p2, p1, v2

    .line 181
    .line 182
    goto :goto_0

    .line 183
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->k0:[F

    .line 184
    .line 185
    iget-object p2, p0, Lcom/auraudio/music/Activity/EqActivity;->a:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 186
    .line 187
    invoke-virtual {p2}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->getprogress()I

    .line 188
    .line 189
    .line 190
    move-result p2

    .line 191
    add-int/lit8 p2, p2, -0x18

    .line 192
    .line 193
    int-to-float p2, p2

    .line 194
    div-float/2addr p2, v1

    .line 195
    const/4 v2, 0x0

    .line 196
    aput p2, p1, v2

    .line 197
    .line 198
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    const-string p2, "crruntent"

    .line 203
    .line 204
    iget-object v2, p0, Lcom/auraudio/music/Activity/EqActivity;->k0:[F

    .line 205
    .line 206
    invoke-virtual {p1, p2, v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setEqualizerGain(Ljava/lang/String;[F)V

    .line 207
    .line 208
    .line 209
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->k1:Ljava/util/ArrayList;

    .line 210
    .line 211
    invoke-virtual {p1, p1}, Ljava/util/ArrayList;->removeAll(Ljava/util/Collection;)Z

    .line 212
    .line 213
    .line 214
    const/4 p1, 0x1

    .line 215
    :goto_1
    const/16 p2, 0xb

    .line 216
    .line 217
    if-ge p1, p2, :cond_2

    .line 218
    .line 219
    iget-object p2, p0, Lcom/auraudio/music/Activity/EqActivity;->k1:Ljava/util/ArrayList;

    .line 220
    .line 221
    new-instance v2, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;

    .line 222
    .line 223
    add-int/lit8 v3, p1, -0x1

    .line 224
    .line 225
    int-to-float v4, v3

    .line 226
    iget-object v5, p0, Lcom/auraudio/music/Activity/EqActivity;->k0:[F

    .line 227
    .line 228
    aget v5, v5, p1

    .line 229
    .line 230
    mul-float v5, v5, v1

    .line 231
    .line 232
    const/high16 v6, 0x41c00000    # 24.0f

    .line 233
    .line 234
    add-float/2addr v5, v6

    .line 235
    const v6, 0x3dcccccd    # 0.1f

    .line 236
    .line 237
    .line 238
    sub-float/2addr v5, v6

    .line 239
    invoke-direct {v2, v4, v5}, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;-><init>(FF)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    iget-object p2, p0, Lcom/auraudio/music/Activity/EqActivity;->k0:[F

    .line 246
    .line 247
    aget p2, p2, p1

    .line 248
    .line 249
    const/4 v2, 0x0

    .line 250
    const-string v4, ""

    .line 251
    .line 252
    cmpl-float p2, p2, v2

    .line 253
    .line 254
    if-ltz p2, :cond_1

    .line 255
    .line 256
    iget-object p2, p0, Lcom/auraudio/music/Activity/EqActivity;->p1:[Ljava/lang/String;

    .line 257
    .line 258
    new-instance v2, Ljava/lang/StringBuilder;

    .line 259
    .line 260
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 261
    .line 262
    .line 263
    const-string v5, "+"

    .line 264
    .line 265
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 266
    .line 267
    .line 268
    iget-object v5, p0, Lcom/auraudio/music/Activity/EqActivity;->k0:[F

    .line 269
    .line 270
    aget v5, v5, p1

    .line 271
    .line 272
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 273
    .line 274
    .line 275
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 276
    .line 277
    .line 278
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v2

    .line 282
    aput-object v2, p2, v3

    .line 283
    .line 284
    goto :goto_2

    .line 285
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/Activity/EqActivity;->p1:[Ljava/lang/String;

    .line 286
    .line 287
    new-instance v2, Ljava/lang/StringBuilder;

    .line 288
    .line 289
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 290
    .line 291
    .line 292
    iget-object v5, p0, Lcom/auraudio/music/Activity/EqActivity;->k0:[F

    .line 293
    .line 294
    aget v5, v5, p1

    .line 295
    .line 296
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 297
    .line 298
    .line 299
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 300
    .line 301
    .line 302
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v2

    .line 306
    aput-object v2, p2, v3

    .line 307
    .line 308
    :goto_2
    add-int/lit8 p1, p1, 0x1

    .line 309
    .line 310
    goto :goto_1

    .line 311
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->X:[Ljava/lang/String;

    .line 312
    .line 313
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/EqActivity;->N4()I

    .line 314
    .line 315
    .line 316
    move-result p2

    .line 317
    aget-object p1, p1, p2

    .line 318
    .line 319
    iget-object p2, p0, Lcom/auraudio/music/Activity/EqActivity;->h1:Lcom/auraudio/music/ui/widgets/BezierCurveChart;

    .line 320
    .line 321
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->k1:Ljava/util/ArrayList;

    .line 322
    .line 323
    iget-object v2, p0, Lcom/auraudio/music/Activity/EqActivity;->p1:[Ljava/lang/String;

    .line 324
    .line 325
    iget-object v3, p0, Lcom/auraudio/music/Activity/EqActivity;->q1:[Ljava/lang/String;

    .line 326
    .line 327
    invoke-virtual {p2, v1, v2, v3, p1}, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->k(Ljava/util/List;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    if-eqz p3, :cond_3

    .line 331
    .line 332
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->M:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 333
    .line 334
    invoke-virtual {p1, v0}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 335
    .line 336
    .line 337
    :cond_3
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 338
    .line 339
    .line 340
    move-result-object p1

    .line 341
    invoke-virtual {p1}, Lcom/auraudio/music/tools/MmqStateTools;->currentMusicIsMMq()Z

    .line 342
    .line 343
    .line 344
    move-result p1

    .line 345
    if-eqz p1, :cond_4

    .line 346
    .line 347
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 348
    .line 349
    .line 350
    move-result-object p1

    .line 351
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 352
    .line 353
    .line 354
    move-result-object p2

    .line 355
    const p3, 0x7f1303e3

    .line 356
    .line 357
    .line 358
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object p2

    .line 362
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 363
    .line 364
    .line 365
    :cond_4
    return-void

    .line 366
    nop

    .line 367
    :pswitch_data_0
    .packed-switch 0x7f0a02f8
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final synthetic T4(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/EqActivity;->a6()V

    .line 2
    .line 3
    .line 4
    new-instance p1, LP6/m0;

    .line 5
    .line 6
    invoke-direct {p1, p0}, LP6/m0;-><init>(Landroid/content/Context;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, LP6/m0;->b()LP6/A;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, LP6/A;->show()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final U5(I)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/Activity/EqActivity;->g2:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->g1:Lcom/auraudio/music/ui/widgets/MyHofizontalScrollView;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Lcom/auraudio/music/Activity/EqActivity;->g2:I

    .line 12
    .line 13
    :cond_0
    iget v0, p0, Lcom/auraudio/music/Activity/EqActivity;->h2:I

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->g1:Lcom/auraudio/music/ui/widgets/MyHofizontalScrollView;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    sub-int/2addr v2, v1

    .line 25
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Landroid/view/View;->getRight()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iput v0, p0, Lcom/auraudio/music/Activity/EqActivity;->h2:I

    .line 34
    .line 35
    :cond_1
    iget v0, p0, Lcom/auraudio/music/Activity/EqActivity;->h2:I

    .line 36
    .line 37
    iget v2, p0, Lcom/auraudio/music/Activity/EqActivity;->g2:I

    .line 38
    .line 39
    add-int/2addr p1, v2

    .line 40
    sub-int/2addr v0, p1

    .line 41
    if-nez v0, :cond_2

    .line 42
    .line 43
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Activity/EqActivity;->D4(Z)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    const/4 p1, 0x0

    .line 48
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->D4(Z)V

    .line 49
    .line 50
    .line 51
    :goto_0
    return-void
.end method

.method public final synthetic V4(LP6/L1;ILcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    if-ne v0, p2, :cond_0

    .line 3
    .line 4
    const/4 p2, 0x0

    .line 5
    invoke-virtual {p0, p2}, Lcom/auraudio/music/Activity/EqActivity;->g6(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, LP6/L1;->g()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p0, p3}, Lcom/auraudio/music/Activity/EqActivity;->g6(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, LP6/L1;->g()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final V5(Z)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "equalizer"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, v1, p0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->M:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 17
    .line 18
    invoke-virtual {p1, v2}, Lcom/kyleduo/switchbutton/SwitchButton;->setCheckedNoEvent(Z)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->M:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    invoke-virtual {p1, v0}, Lcom/kyleduo/switchbutton/SwitchButton;->setCheckedNoEvent(Z)V

    .line 26
    .line 27
    .line 28
    :cond_1
    :goto_0
    return-void
.end method

.method public final synthetic W4(Landroid/view/View;)V
    .locals 7

    .line 1
    new-instance p1, LP6/L1;

    .line 2
    .line 3
    invoke-direct {p1, p0}, LP6/L1;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v2, "KEY_EQ"

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getDataItemsFromLocal(Ljava/lang/String;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedEQSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_0

    .line 38
    .line 39
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    check-cast v3, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    .line 44
    .line 45
    new-instance v4, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 46
    .line 47
    invoke-virtual {v3}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getId()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    invoke-virtual {v3}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getName()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    const/4 v6, 0x0

    .line 56
    invoke-direct {v4, v5, v3, v6}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v4, v2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    invoke-virtual {v4, v3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setChecked(Z)V

    .line 64
    .line 65
    .line 66
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_0
    invoke-virtual {p1, v0}, LP6/L1;->n(Ljava/util/List;)V

    .line 71
    .line 72
    .line 73
    new-instance v0, Lcom/auraudio/music/Activity/x1;

    .line 74
    .line 75
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Activity/x1;-><init>(Lcom/auraudio/music/Activity/EqActivity;LP6/L1;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1, v0}, LP6/L1;->setOnSaveListener(LP6/L1$b;)V

    .line 79
    .line 80
    .line 81
    const v0, 0x7f1306dd

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-virtual {p1, v0}, LP6/L1;->o(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    return-void
.end method

.method public final W5()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final synthetic X4(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/EqActivity;->i6()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public X5()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "custom"

    .line 6
    .line 7
    iget-object v2, p0, Lcom/auraudio/music/Activity/EqActivity;->Y:[F

    .line 8
    .line 9
    invoke-virtual {v0, v1, v2, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setflaotSharedPreference(Ljava/lang/String;[FLandroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/EqActivity;->Y5()V

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v1, "reset"

    .line 20
    .line 21
    iget-object v2, p0, Lcom/auraudio/music/Activity/EqActivity;->Y:[F

    .line 22
    .line 23
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setEqualizerGain(Ljava/lang/String;[F)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final synthetic Y4(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V
    .locals 8

    .line 1
    new-instance v0, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct {v0, v1, p1, v2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->L4(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const-string v0, "eq data is null"

    .line 26
    .line 27
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    :try_start_0
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    iput-object v1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->J4(Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;)[B

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    const-string v3, "hiby://plg_eq/v1/"

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    const-string v7, "EQ"

    .line 48
    .line 49
    const v5, 0x7f08008a

    .line 50
    .line 51
    .line 52
    move-object v2, p0

    .line 53
    invoke-static/range {v2 .. v7}, Lcom/auraudio/music/Activity/Activity3/QrcodeActivity;->B3(Landroid/content/Context;Ljava/lang/String;[BILjava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :catch_0
    move-exception p1

    .line 58
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 59
    .line 60
    .line 61
    :goto_0
    return-void
.end method

.method public Y5()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->a:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->getMax()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    div-int/lit8 v0, v0, 0x2

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->c6(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final synthetic Z4(Landroid/view/View;)V
    .locals 8

    .line 1
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedEQSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-eqz p1, :cond_2

    .line 10
    .line 11
    const-string v0, "_none_"

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->L4(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    const-string v0, "eq data is null"

    .line 35
    .line 36
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    :try_start_0
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    iput-object v1, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->J4(Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;)[B

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    const-string v3, "hiby://plg_eq/v1/"

    .line 51
    .line 52
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    const-string v7, "EQ"

    .line 57
    .line 58
    const v5, 0x7f08008a

    .line 59
    .line 60
    .line 61
    move-object v2, p0

    .line 62
    invoke-static/range {v2 .. v7}, Lcom/auraudio/music/Activity/Activity3/QrcodeActivity;->B3(Landroid/content/Context;Ljava/lang/String;[BILjava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :catch_0
    move-exception p1

    .line 67
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 68
    .line 69
    .line 70
    :goto_0
    return-void

    .line 71
    :cond_2
    :goto_1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    const v0, 0x7f13053b

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    new-instance p1, Lcom/auraudio/music/Activity/u1;

    .line 86
    .line 87
    invoke-direct {p1, p0}, Lcom/auraudio/music/Activity/u1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 88
    .line 89
    .line 90
    const-string v0, "eq"

    .line 91
    .line 92
    const/4 v1, 0x0

    .line 93
    invoke-virtual {p0, v0, v1, v1, p1}, Lcom/auraudio/music/Activity/EqActivity;->k6(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;Lcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;)V

    .line 94
    .line 95
    .line 96
    return-void
.end method

.method public Z5()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/EqActivity;->N4()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 6
    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v3, "tag-n debug 3-21 retain position :"

    .line 13
    .line 14
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string v1, "reset"

    .line 28
    .line 29
    packed-switch v0, :pswitch_data_0

    .line 30
    .line 31
    .line 32
    goto/16 :goto_0

    .line 33
    .line 34
    :pswitch_0
    sget-object v2, Lcom/auraudio/music/Activity/EqActivity;->h4:[F

    .line 35
    .line 36
    invoke-static {v0, v2, p0}, Lcom/auraudio/music/tools/Util;->saveprogress(I[FLandroid/content/Context;)V

    .line 37
    .line 38
    .line 39
    sget-object v0, Lcom/auraudio/music/Activity/EqActivity;->h4:[F

    .line 40
    .line 41
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->f6([F)V

    .line 42
    .line 43
    .line 44
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    sget-object v2, Lcom/auraudio/music/Activity/EqActivity;->h4:[F

    .line 49
    .line 50
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setEqualizerGain(Ljava/lang/String;[F)V

    .line 51
    .line 52
    .line 53
    const v0, 0x7f13027b

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->q6(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->q2:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 64
    .line 65
    if-eqz v0, :cond_0

    .line 66
    .line 67
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->q2:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 74
    .line 75
    .line 76
    goto/16 :goto_0

    .line 77
    .line 78
    :pswitch_1
    sget-object v2, Lcom/auraudio/music/Activity/EqActivity;->b4:[F

    .line 79
    .line 80
    invoke-static {v0, v2, p0}, Lcom/auraudio/music/tools/Util;->saveprogress(I[FLandroid/content/Context;)V

    .line 81
    .line 82
    .line 83
    sget-object v0, Lcom/auraudio/music/Activity/EqActivity;->b4:[F

    .line 84
    .line 85
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->f6([F)V

    .line 86
    .line 87
    .line 88
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    sget-object v2, Lcom/auraudio/music/Activity/EqActivity;->b4:[F

    .line 93
    .line 94
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setEqualizerGain(Ljava/lang/String;[F)V

    .line 95
    .line 96
    .line 97
    const v0, 0x7f130279

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->q6(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->q2:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 108
    .line 109
    if-eqz v0, :cond_0

    .line 110
    .line 111
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->q2:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 116
    .line 117
    invoke-virtual {v0, v1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 118
    .line 119
    .line 120
    goto/16 :goto_0

    .line 121
    .line 122
    :pswitch_2
    sget-object v2, Lcom/auraudio/music/Activity/EqActivity;->V3:[F

    .line 123
    .line 124
    invoke-static {v0, v2, p0}, Lcom/auraudio/music/tools/Util;->saveprogress(I[FLandroid/content/Context;)V

    .line 125
    .line 126
    .line 127
    sget-object v0, Lcom/auraudio/music/Activity/EqActivity;->V3:[F

    .line 128
    .line 129
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->f6([F)V

    .line 130
    .line 131
    .line 132
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    sget-object v2, Lcom/auraudio/music/Activity/EqActivity;->V3:[F

    .line 137
    .line 138
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setEqualizerGain(Ljava/lang/String;[F)V

    .line 139
    .line 140
    .line 141
    const v0, 0x7f130277

    .line 142
    .line 143
    .line 144
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->q6(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->q2:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 152
    .line 153
    if-eqz v0, :cond_0

    .line 154
    .line 155
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->q2:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 160
    .line 161
    invoke-virtual {v0, v1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 162
    .line 163
    .line 164
    goto/16 :goto_0

    .line 165
    .line 166
    :pswitch_3
    sget-object v2, Lcom/auraudio/music/Activity/EqActivity;->q3:[F

    .line 167
    .line 168
    invoke-static {v0, v2, p0}, Lcom/auraudio/music/tools/Util;->saveprogress(I[FLandroid/content/Context;)V

    .line 169
    .line 170
    .line 171
    sget-object v0, Lcom/auraudio/music/Activity/EqActivity;->q3:[F

    .line 172
    .line 173
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->f6([F)V

    .line 174
    .line 175
    .line 176
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    sget-object v2, Lcom/auraudio/music/Activity/EqActivity;->q3:[F

    .line 181
    .line 182
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setEqualizerGain(Ljava/lang/String;[F)V

    .line 183
    .line 184
    .line 185
    const v0, 0x7f130276

    .line 186
    .line 187
    .line 188
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->q6(Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->q2:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 196
    .line 197
    if-eqz v0, :cond_0

    .line 198
    .line 199
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->q2:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 204
    .line 205
    invoke-virtual {v0, v1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 206
    .line 207
    .line 208
    goto/16 :goto_0

    .line 209
    .line 210
    :pswitch_4
    sget-object v2, Lcom/auraudio/music/Activity/EqActivity;->h3:[F

    .line 211
    .line 212
    invoke-static {v0, v2, p0}, Lcom/auraudio/music/tools/Util;->saveprogress(I[FLandroid/content/Context;)V

    .line 213
    .line 214
    .line 215
    sget-object v0, Lcom/auraudio/music/Activity/EqActivity;->h3:[F

    .line 216
    .line 217
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->f6([F)V

    .line 218
    .line 219
    .line 220
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    sget-object v2, Lcom/auraudio/music/Activity/EqActivity;->h3:[F

    .line 225
    .line 226
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setEqualizerGain(Ljava/lang/String;[F)V

    .line 227
    .line 228
    .line 229
    const v0, 0x7f130275

    .line 230
    .line 231
    .line 232
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->q6(Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->q2:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 240
    .line 241
    if-eqz v0, :cond_0

    .line 242
    .line 243
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->q2:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 248
    .line 249
    invoke-virtual {v0, v1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 250
    .line 251
    .line 252
    goto/16 :goto_0

    .line 253
    .line 254
    :pswitch_5
    sget-object v2, Lcom/auraudio/music/Activity/EqActivity;->V2:[F

    .line 255
    .line 256
    invoke-static {v0, v2, p0}, Lcom/auraudio/music/tools/Util;->saveprogress(I[FLandroid/content/Context;)V

    .line 257
    .line 258
    .line 259
    sget-object v0, Lcom/auraudio/music/Activity/EqActivity;->V2:[F

    .line 260
    .line 261
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->f6([F)V

    .line 262
    .line 263
    .line 264
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    sget-object v2, Lcom/auraudio/music/Activity/EqActivity;->V2:[F

    .line 269
    .line 270
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setEqualizerGain(Ljava/lang/String;[F)V

    .line 271
    .line 272
    .line 273
    const v0, 0x7f130274

    .line 274
    .line 275
    .line 276
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->q6(Ljava/lang/String;)V

    .line 281
    .line 282
    .line 283
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->q2:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 284
    .line 285
    if-eqz v0, :cond_0

    .line 286
    .line 287
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 288
    .line 289
    .line 290
    move-result-object v0

    .line 291
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->q2:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 292
    .line 293
    invoke-virtual {v0, v1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 294
    .line 295
    .line 296
    goto :goto_0

    .line 297
    :pswitch_6
    sget-object v2, Lcom/auraudio/music/Activity/EqActivity;->I2:[F

    .line 298
    .line 299
    invoke-static {v0, v2, p0}, Lcom/auraudio/music/tools/Util;->saveprogress(I[FLandroid/content/Context;)V

    .line 300
    .line 301
    .line 302
    sget-object v0, Lcom/auraudio/music/Activity/EqActivity;->I2:[F

    .line 303
    .line 304
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->f6([F)V

    .line 305
    .line 306
    .line 307
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 308
    .line 309
    .line 310
    move-result-object v0

    .line 311
    sget-object v2, Lcom/auraudio/music/Activity/EqActivity;->I2:[F

    .line 312
    .line 313
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setEqualizerGain(Ljava/lang/String;[F)V

    .line 314
    .line 315
    .line 316
    const v0, 0x7f130272

    .line 317
    .line 318
    .line 319
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v0

    .line 323
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->q6(Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->q2:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 327
    .line 328
    if-eqz v0, :cond_0

    .line 329
    .line 330
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->q2:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 335
    .line 336
    invoke-virtual {v0, v1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 337
    .line 338
    .line 339
    goto :goto_0

    .line 340
    :pswitch_7
    sget-object v2, Lcom/auraudio/music/Activity/EqActivity;->C2:[F

    .line 341
    .line 342
    invoke-static {v0, v2, p0}, Lcom/auraudio/music/tools/Util;->saveprogress(I[FLandroid/content/Context;)V

    .line 343
    .line 344
    .line 345
    sget-object v0, Lcom/auraudio/music/Activity/EqActivity;->C2:[F

    .line 346
    .line 347
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->f6([F)V

    .line 348
    .line 349
    .line 350
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 351
    .line 352
    .line 353
    move-result-object v0

    .line 354
    sget-object v2, Lcom/auraudio/music/Activity/EqActivity;->C2:[F

    .line 355
    .line 356
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setEqualizerGain(Ljava/lang/String;[F)V

    .line 357
    .line 358
    .line 359
    const v0, 0x7f130271

    .line 360
    .line 361
    .line 362
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v0

    .line 366
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->q6(Ljava/lang/String;)V

    .line 367
    .line 368
    .line 369
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->q2:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 370
    .line 371
    if-eqz v0, :cond_0

    .line 372
    .line 373
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 374
    .line 375
    .line 376
    move-result-object v0

    .line 377
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->q2:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 378
    .line 379
    invoke-virtual {v0, v1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 380
    .line 381
    .line 382
    goto :goto_0

    .line 383
    :pswitch_8
    iget-object v2, p0, Lcom/auraudio/music/Activity/EqActivity;->Y:[F

    .line 384
    .line 385
    invoke-static {v0, v2, p0}, Lcom/auraudio/music/tools/Util;->saveprogress(I[FLandroid/content/Context;)V

    .line 386
    .line 387
    .line 388
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->Y:[F

    .line 389
    .line 390
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->f6([F)V

    .line 391
    .line 392
    .line 393
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    iget-object v2, p0, Lcom/auraudio/music/Activity/EqActivity;->Y:[F

    .line 398
    .line 399
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setEqualizerGain(Ljava/lang/String;[F)V

    .line 400
    .line 401
    .line 402
    invoke-direct {p0}, Lcom/auraudio/music/Activity/EqActivity;->E4()V

    .line 403
    .line 404
    .line 405
    :cond_0
    :goto_0
    return-void

    .line 406
    nop

    .line 407
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final synthetic a5()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/EqActivity;->E4()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final a6()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/EqActivity;->N4()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->k0:[F

    .line 6
    .line 7
    invoke-static {v0, v1, p0}, Lcom/auraudio/music/tools/Util;->saveprogress(I[FLandroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final synthetic b5(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final b6()V
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedEQSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isSystem()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v1, "_none_"

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    new-instance v2, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;

    .line 36
    .line 37
    const v3, 0x7f1303fe

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    const-string v4, ""

    .line 45
    .line 46
    invoke-virtual {p0, v4, v4, v4}, Lcom/auraudio/music/Activity/EqActivity;->R5(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    invoke-direct {v2, v1, v3, v4}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    const-string v1, "KEY_EQ"

    .line 54
    .line 55
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->savePluginData(Ljava/lang/String;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;)V

    .line 56
    .line 57
    .line 58
    :cond_2
    return-void
.end method

.method public final synthetic c5(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public c6(I)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->k1:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, v0}, Ljava/util/ArrayList;->removeAll(Ljava/util/Collection;)Z

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->T:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-ge v0, v1, :cond_1

    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->T:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 22
    .line 23
    invoke-virtual {v1, p1}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->setprogress(I)V

    .line 24
    .line 25
    .line 26
    if-lez v0, :cond_0

    .line 27
    .line 28
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->k1:Ljava/util/ArrayList;

    .line 29
    .line 30
    new-instance v2, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;

    .line 31
    .line 32
    add-int/lit8 v3, v0, -0x1

    .line 33
    .line 34
    int-to-float v4, v3

    .line 35
    mul-int/lit8 v5, p1, 0x2

    .line 36
    .line 37
    add-int/lit8 v5, v5, 0x18

    .line 38
    .line 39
    int-to-float v5, v5

    .line 40
    const v6, 0x3dcccccd    # 0.1f

    .line 41
    .line 42
    .line 43
    sub-float/2addr v5, v6

    .line 44
    invoke-direct {v2, v4, v5}, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;-><init>(FF)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->p1:[Ljava/lang/String;

    .line 51
    .line 52
    const-string v2, "+0.0"

    .line 53
    .line 54
    aput-object v2, v1, v3

    .line 55
    .line 56
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->X:[Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/EqActivity;->N4()I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    aget-object p1, p1, v0

    .line 66
    .line 67
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->h1:Lcom/auraudio/music/ui/widgets/BezierCurveChart;

    .line 68
    .line 69
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->k1:Ljava/util/ArrayList;

    .line 70
    .line 71
    iget-object v2, p0, Lcom/auraudio/music/Activity/EqActivity;->p1:[Ljava/lang/String;

    .line 72
    .line 73
    iget-object v3, p0, Lcom/auraudio/music/Activity/EqActivity;->q1:[Ljava/lang/String;

    .line 74
    .line 75
    invoke-virtual {v0, v1, v2, v3, p1}, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->k(Ljava/util/List;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public final synthetic d5(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->a:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->n6(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final d6(I)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/Util;->getprogress(ILandroid/content/Context;)[F

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-string v2, "preset"

    .line 14
    .line 15
    invoke-virtual {v1, v2, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setEqualizerGain(Ljava/lang/String;[F)V

    .line 16
    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v2, p1, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 27
    .line 28
    .line 29
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    new-instance v0, LH4/D;

    .line 34
    .line 35
    sget-object v1, LH4/D;->j:Ljava/lang/String;

    .line 36
    .line 37
    const/16 v2, 0x1c

    .line 38
    .line 39
    invoke-direct {v0, v1, v2}, LH4/D;-><init>(Ljava/lang/String;I)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final synthetic e5(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->a:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->o6(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final e6([F)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-string p1, "###progresses is null"

    .line 4
    .line 5
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    array-length v0, p1

    .line 10
    const/16 v1, 0xb

    .line 11
    .line 12
    if-eq v0, v1, :cond_1

    .line 13
    .line 14
    const-string p1, "invalid data! length != 11"

    .line 15
    .line 16
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v1, "preset"

    .line 25
    .line 26
    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setEqualizerGain(Ljava/lang/String;[F)V

    .line 27
    .line 28
    .line 29
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const/4 v2, 0x0

    .line 34
    invoke-virtual {v0, v1, v2, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 35
    .line 36
    .line 37
    invoke-static {v2, p1, p0}, Lcom/auraudio/music/tools/Util;->saveprogress(I[FLandroid/content/Context;)V

    .line 38
    .line 39
    .line 40
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    new-instance v0, LH4/D;

    .line 45
    .line 46
    sget-object v1, LH4/D;->j:Ljava/lang/String;

    .line 47
    .line 48
    const/16 v2, 0x1c

    .line 49
    .line 50
    invoke-direct {v0, v1, v2}, LH4/D;-><init>(Ljava/lang/String;I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final synthetic f5(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->b:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->n6(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public f6([F)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->k1:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, v0}, Ljava/util/ArrayList;->removeAll(Ljava/util/Collection;)Z

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    const/16 v2, 0xb

    .line 9
    .line 10
    if-ge v1, v2, :cond_2

    .line 11
    .line 12
    aget v2, p1, v1

    .line 13
    .line 14
    const/high16 v3, 0x41400000    # 12.0f

    .line 15
    .line 16
    add-float/2addr v2, v3

    .line 17
    const/high16 v3, 0x40000000    # 2.0f

    .line 18
    .line 19
    mul-float v2, v2, v3

    .line 20
    .line 21
    float-to-int v2, v2

    .line 22
    iget-object v4, p0, Lcom/auraudio/music/Activity/EqActivity;->T:Ljava/util/List;

    .line 23
    .line 24
    invoke-interface {v4, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    check-cast v4, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 29
    .line 30
    iput-boolean v0, v4, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->n:Z

    .line 31
    .line 32
    invoke-virtual {v4, v2}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->setprogress(I)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v4}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    new-instance v6, Lcom/auraudio/music/Activity/EqActivity$l;

    .line 40
    .line 41
    invoke-direct {v6, p0, v4, v2}, Lcom/auraudio/music/Activity/EqActivity$l;-><init>(Lcom/auraudio/music/Activity/EqActivity;Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v5, v6}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 45
    .line 46
    .line 47
    iget-object v2, p0, Lcom/auraudio/music/Activity/EqActivity;->k0:[F

    .line 48
    .line 49
    aget v4, p1, v1

    .line 50
    .line 51
    aput v4, v2, v1

    .line 52
    .line 53
    if-lez v1, :cond_1

    .line 54
    .line 55
    iget-object v2, p0, Lcom/auraudio/music/Activity/EqActivity;->k1:Ljava/util/ArrayList;

    .line 56
    .line 57
    new-instance v4, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;

    .line 58
    .line 59
    add-int/lit8 v5, v1, -0x1

    .line 60
    .line 61
    int-to-float v6, v5

    .line 62
    aget v7, p1, v1

    .line 63
    .line 64
    mul-float v7, v7, v3

    .line 65
    .line 66
    const/high16 v3, 0x41c00000    # 24.0f

    .line 67
    .line 68
    add-float/2addr v7, v3

    .line 69
    const v3, 0x3dcccccd    # 0.1f

    .line 70
    .line 71
    .line 72
    sub-float/2addr v7, v3

    .line 73
    invoke-direct {v4, v6, v7}, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;-><init>(FF)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    iget-object v2, p0, Lcom/auraudio/music/Activity/EqActivity;->k0:[F

    .line 80
    .line 81
    aget v2, v2, v1

    .line 82
    .line 83
    const/4 v3, 0x0

    .line 84
    const-string v4, ""

    .line 85
    .line 86
    cmpl-float v2, v2, v3

    .line 87
    .line 88
    if-ltz v2, :cond_0

    .line 89
    .line 90
    iget-object v2, p0, Lcom/auraudio/music/Activity/EqActivity;->p1:[Ljava/lang/String;

    .line 91
    .line 92
    new-instance v3, Ljava/lang/StringBuilder;

    .line 93
    .line 94
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 95
    .line 96
    .line 97
    const-string v6, "+"

    .line 98
    .line 99
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    iget-object v6, p0, Lcom/auraudio/music/Activity/EqActivity;->k0:[F

    .line 103
    .line 104
    aget v6, v6, v1

    .line 105
    .line 106
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    aput-object v3, v2, v5

    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/Activity/EqActivity;->p1:[Ljava/lang/String;

    .line 120
    .line 121
    new-instance v3, Ljava/lang/StringBuilder;

    .line 122
    .line 123
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 124
    .line 125
    .line 126
    iget-object v6, p0, Lcom/auraudio/music/Activity/EqActivity;->k0:[F

    .line 127
    .line 128
    aget v6, v6, v1

    .line 129
    .line 130
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    aput-object v3, v2, v5

    .line 141
    .line 142
    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 143
    .line 144
    goto/16 :goto_0

    .line 145
    .line 146
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->X:[Ljava/lang/String;

    .line 147
    .line 148
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/EqActivity;->N4()I

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    aget-object p1, p1, v0

    .line 153
    .line 154
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->h1:Lcom/auraudio/music/ui/widgets/BezierCurveChart;

    .line 155
    .line 156
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->k1:Ljava/util/ArrayList;

    .line 157
    .line 158
    iget-object v2, p0, Lcom/auraudio/music/Activity/EqActivity;->p1:[Ljava/lang/String;

    .line 159
    .line 160
    iget-object v3, p0, Lcom/auraudio/music/Activity/EqActivity;->q1:[Ljava/lang/String;

    .line 161
    .line 162
    invoke-virtual {v0, v1, v2, v3, p1}, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->k(Ljava/util/List;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    return-void
.end method

.method public final synthetic g5(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->b:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->o6(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public g6(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 2

    .line 1
    const-string v0, "eq"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, p1, v1, v1}, Lcom/auraudio/music/Activity/EqActivity;->k6(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;Lcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final synthetic h5(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->c:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->n6(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final h6()V
    .locals 3

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const v1, 0x7f1302a5

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    const v1, 0x7f1302a6

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    new-instance v2, Lcom/auraudio/music/Activity/m1;

    .line 31
    .line 32
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/m1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, v0, p0, v2}, Lcom/auraudio/music/qr/QrManager;->showExportDesDialog(Ljava/util/List;Landroid/content/Context;Lcom/auraudio/music/qr/QrManager$OnSelectedCallback;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final synthetic i5(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->c:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->o6(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic j5(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->d:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->n6(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic k5(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->d:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->o6(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final k6(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;Lcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;)V
    .locals 15

    .line 1
    move-object v11, p0

    .line 2
    move-object/from16 v6, p3

    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    if-nez v2, :cond_7

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/app/Activity;->isDestroyed()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    goto/16 :goto_2

    .line 19
    .line 20
    :cond_0
    iget-object v2, v11, Lcom/auraudio/music/Activity/EqActivity;->x2:Landroid/app/Dialog;

    .line 21
    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    invoke-virtual {v2}, Landroid/app/Dialog;->isShowing()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    iget-object v2, v11, Lcom/auraudio/music/Activity/EqActivity;->x2:Landroid/app/Dialog;

    .line 31
    .line 32
    invoke-virtual {v2}, Landroid/app/Dialog;->dismiss()V

    .line 33
    .line 34
    .line 35
    :cond_1
    new-instance v2, Landroid/app/Dialog;

    .line 36
    .line 37
    const v3, 0x7f14013e

    .line 38
    .line 39
    .line 40
    invoke-direct {v2, p0, v3}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    .line 41
    .line 42
    .line 43
    iput-object v2, v11, Lcom/auraudio/music/Activity/EqActivity;->x2:Landroid/app/Dialog;

    .line 44
    .line 45
    invoke-virtual {v2, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 46
    .line 47
    .line 48
    iget-object v2, v11, Lcom/auraudio/music/Activity/EqActivity;->x2:Landroid/app/Dialog;

    .line 49
    .line 50
    const v3, 0x7f0d025b

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2, v3}, Landroid/app/Dialog;->setContentView(I)V

    .line 54
    .line 55
    .line 56
    iget-object v2, v11, Lcom/auraudio/music/Activity/EqActivity;->x2:Landroid/app/Dialog;

    .line 57
    .line 58
    const v3, 0x7f0a030f

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2, v3}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    check-cast v2, Landroid/widget/EditText;

    .line 66
    .line 67
    if-nez p2, :cond_2

    .line 68
    .line 69
    const/4 v7, 0x1

    .line 70
    goto :goto_0

    .line 71
    :cond_2
    const/4 v7, 0x0

    .line 72
    :goto_0
    if-nez v7, :cond_3

    .line 73
    .line 74
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 79
    .line 80
    .line 81
    iget-object v3, v11, Lcom/auraudio/music/Activity/EqActivity;->x2:Landroid/app/Dialog;

    .line 82
    .line 83
    const v4, 0x7f0a0939

    .line 84
    .line 85
    .line 86
    invoke-virtual {v3, v4}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    check-cast v3, Landroid/widget/TextView;

    .line 91
    .line 92
    const v4, 0x7f13024b

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 100
    .line 101
    .line 102
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    const-string v4, "KEY_EQ"

    .line 107
    .line 108
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v5

    .line 112
    invoke-virtual {v3, v4, v5}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getDataItem(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    goto :goto_1

    .line 117
    :cond_3
    const/4 v3, 0x0

    .line 118
    :goto_1
    iget-object v4, v11, Lcom/auraudio/music/Activity/EqActivity;->x2:Landroid/app/Dialog;

    .line 119
    .line 120
    const v5, 0x7f0a030d

    .line 121
    .line 122
    .line 123
    invoke-virtual {v4, v5}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    check-cast v4, Landroid/widget/EditText;

    .line 128
    .line 129
    iget-object v5, v11, Lcom/auraudio/music/Activity/EqActivity;->x2:Landroid/app/Dialog;

    .line 130
    .line 131
    const v8, 0x7f0a030a

    .line 132
    .line 133
    .line 134
    invoke-virtual {v5, v8}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 135
    .line 136
    .line 137
    move-result-object v5

    .line 138
    check-cast v5, Landroid/widget/EditText;

    .line 139
    .line 140
    iget-object v8, v11, Lcom/auraudio/music/Activity/EqActivity;->x2:Landroid/app/Dialog;

    .line 141
    .line 142
    const v9, 0x7f0a0929

    .line 143
    .line 144
    .line 145
    invoke-virtual {v8, v9}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 146
    .line 147
    .line 148
    move-result-object v8

    .line 149
    check-cast v8, Landroid/widget/TextView;

    .line 150
    .line 151
    new-instance v9, Ljava/lang/StringBuilder;

    .line 152
    .line 153
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v5}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 157
    .line 158
    .line 159
    move-result-object v10

    .line 160
    invoke-interface {v10}, Ljava/lang/CharSequence;->length()I

    .line 161
    .line 162
    .line 163
    move-result v10

    .line 164
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    const-string v10, "/"

    .line 168
    .line 169
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    const/16 v10, 0x32

    .line 173
    .line 174
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v9

    .line 181
    new-array v10, v0, [Ljava/lang/Object;

    .line 182
    .line 183
    aput-object v9, v10, v1

    .line 184
    .line 185
    const v1, 0x7f13052a

    .line 186
    .line 187
    .line 188
    invoke-virtual {p0, v1, v10}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    invoke-virtual {v8, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 193
    .line 194
    .line 195
    new-instance v1, Lcom/auraudio/music/Activity/EqActivity$c;

    .line 196
    .line 197
    invoke-direct {v1, p0, v8, v5}, Lcom/auraudio/music/Activity/EqActivity$c;-><init>(Lcom/auraudio/music/Activity/EqActivity;Landroid/widget/TextView;Landroid/widget/EditText;)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v5, v1}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 201
    .line 202
    .line 203
    if-eqz v3, :cond_4

    .line 204
    .line 205
    invoke-virtual {v3}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getDevice()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v1

    .line 209
    invoke-virtual {v4, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v3}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getDescription()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    invoke-virtual {v5, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 217
    .line 218
    .line 219
    :cond_4
    if-eqz v6, :cond_5

    .line 220
    .line 221
    iget-object v1, v6, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 222
    .line 223
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 224
    .line 225
    .line 226
    iget-object v1, v6, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 227
    .line 228
    invoke-virtual {v4, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 229
    .line 230
    .line 231
    iget-object v1, v6, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    .line 232
    .line 233
    invoke-virtual {v5, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 234
    .line 235
    .line 236
    :cond_5
    iget-object v1, v11, Lcom/auraudio/music/Activity/EqActivity;->x2:Landroid/app/Dialog;

    .line 237
    .line 238
    const v3, 0x7f0a0143

    .line 239
    .line 240
    .line 241
    invoke-virtual {v1, v3}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 242
    .line 243
    .line 244
    move-result-object v1

    .line 245
    move-object v8, v1

    .line 246
    check-cast v8, Landroid/widget/CheckBox;

    .line 247
    .line 248
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 249
    .line 250
    .line 251
    move-result-object v1

    .line 252
    const-string v3, "soundConfigSaveToServer"

    .line 253
    .line 254
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 255
    .line 256
    .line 257
    move-result-object v9

    .line 258
    invoke-virtual {v1, v3, v9, v0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 259
    .line 260
    .line 261
    move-result v1

    .line 262
    invoke-virtual {v8, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 263
    .line 264
    .line 265
    new-instance v1, Lcom/auraudio/music/Activity/o1;

    .line 266
    .line 267
    invoke-direct {v1}, Lcom/auraudio/music/Activity/o1;-><init>()V

    .line 268
    .line 269
    .line 270
    invoke-virtual {v8, v1}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 271
    .line 272
    .line 273
    iget-object v1, v11, Lcom/auraudio/music/Activity/EqActivity;->x2:Landroid/app/Dialog;

    .line 274
    .line 275
    const v3, 0x7f0a01cd

    .line 276
    .line 277
    .line 278
    invoke-virtual {v1, v3}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 279
    .line 280
    .line 281
    move-result-object v1

    .line 282
    new-instance v3, Lcom/auraudio/music/Activity/p1;

    .line 283
    .line 284
    invoke-direct {v3, v8}, Lcom/auraudio/music/Activity/p1;-><init>(Landroid/widget/CheckBox;)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v1, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 288
    .line 289
    .line 290
    iget-object v1, v11, Lcom/auraudio/music/Activity/EqActivity;->x2:Landroid/app/Dialog;

    .line 291
    .line 292
    const v3, 0x7f0a0118

    .line 293
    .line 294
    .line 295
    invoke-virtual {v1, v3}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 296
    .line 297
    .line 298
    move-result-object v1

    .line 299
    move-object v12, v1

    .line 300
    check-cast v12, Landroid/widget/Button;

    .line 301
    .line 302
    iget-object v1, v11, Lcom/auraudio/music/Activity/EqActivity;->x2:Landroid/app/Dialog;

    .line 303
    .line 304
    const v3, 0x7f0a0128

    .line 305
    .line 306
    .line 307
    invoke-virtual {v1, v3}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 308
    .line 309
    .line 310
    move-result-object v1

    .line 311
    move-object v13, v1

    .line 312
    check-cast v13, Landroid/widget/Button;

    .line 313
    .line 314
    iget-object v1, v11, Lcom/auraudio/music/Activity/EqActivity;->x2:Landroid/app/Dialog;

    .line 315
    .line 316
    invoke-virtual {v1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 317
    .line 318
    .line 319
    move-result-object v1

    .line 320
    const/16 v3, 0x20

    .line 321
    .line 322
    invoke-virtual {v1, v3}, Landroid/view/Window;->setSoftInputMode(I)V

    .line 323
    .line 324
    .line 325
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 326
    .line 327
    .line 328
    move-result-object v1

    .line 329
    invoke-virtual {v1, v12, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 330
    .line 331
    .line 332
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 333
    .line 334
    .line 335
    move-result-object v1

    .line 336
    invoke-virtual {v1, v13, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 337
    .line 338
    .line 339
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 340
    .line 341
    .line 342
    move-result-object v0

    .line 343
    const v1, 0x7f0804c4

    .line 344
    .line 345
    .line 346
    invoke-virtual {v0, v8, v1}, Lcom/auraudio/music/skinloader/a;->X(Landroid/widget/CheckBox;I)V

    .line 347
    .line 348
    .line 349
    new-instance v14, Lcom/auraudio/music/Activity/q1;

    .line 350
    .line 351
    move-object v0, v14

    .line 352
    move-object v1, p0

    .line 353
    move-object v3, v4

    .line 354
    move-object v4, v5

    .line 355
    move-object v5, v8

    .line 356
    move-object/from16 v6, p3

    .line 357
    .line 358
    move-object/from16 v8, p4

    .line 359
    .line 360
    move-object/from16 v9, p2

    .line 361
    .line 362
    move-object/from16 v10, p1

    .line 363
    .line 364
    invoke-direct/range {v0 .. v10}, Lcom/auraudio/music/Activity/q1;-><init>(Lcom/auraudio/music/Activity/EqActivity;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/CheckBox;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;ZLcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;)V

    .line 365
    .line 366
    .line 367
    invoke-virtual {v13, v14}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 368
    .line 369
    .line 370
    new-instance v0, Lcom/auraudio/music/Activity/r1;

    .line 371
    .line 372
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/r1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 373
    .line 374
    .line 375
    invoke-virtual {v12, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 376
    .line 377
    .line 378
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductR6()Z

    .line 379
    .line 380
    .line 381
    move-result v0

    .line 382
    if-eqz v0, :cond_6

    .line 383
    .line 384
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 385
    .line 386
    .line 387
    move-result-object v0

    .line 388
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 389
    .line 390
    .line 391
    move-result-object v0

    .line 392
    new-instance v1, Lcom/auraudio/music/Activity/t1;

    .line 393
    .line 394
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/t1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 395
    .line 396
    .line 397
    const-wide/16 v2, 0x12c

    .line 398
    .line 399
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 400
    .line 401
    .line 402
    goto :goto_2

    .line 403
    :cond_6
    iget-object v0, v11, Lcom/auraudio/music/Activity/EqActivity;->x2:Landroid/app/Dialog;

    .line 404
    .line 405
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 406
    .line 407
    .line 408
    :cond_7
    :goto_2
    return-void
.end method

.method public final synthetic l5(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->e:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->n6(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public l6(Landroid/content/Context;Lcom/auraudio/music/Activity/EqActivity$p;)V
    .locals 3

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f140154

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x60

    .line 7
    .line 8
    invoke-direct {v0, p1, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0d00ca

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 19
    .line 20
    .line 21
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 22
    .line 23
    const v2, 0x7f1305a1

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const v2, 0x7f0a092c

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, Landroid/widget/TextView;

    .line 45
    .line 46
    const v2, 0x7f1305a4

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, v2}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 54
    .line 55
    .line 56
    iget-object p1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 57
    .line 58
    new-instance v1, Lcom/auraudio/music/Activity/k1;

    .line 59
    .line 60
    invoke-direct {v1, p2, v0}, Lcom/auraudio/music/Activity/k1;-><init>(Lcom/auraudio/music/Activity/EqActivity$p;LP6/A;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 64
    .line 65
    .line 66
    iget-object p1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 67
    .line 68
    new-instance p2, Lcom/auraudio/music/Activity/l1;

    .line 69
    .line 70
    invoke-direct {p2, v0}, Lcom/auraudio/music/Activity/l1;-><init>(LP6/A;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, LP6/A;->show()V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public final synthetic m5(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->e:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->o6(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic n5(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->f:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->n6(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final n6(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->n()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/Activity/EqActivity;->E4()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final synthetic o5(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->f:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->o6(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final o6(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;->o()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/Activity/EqActivity;->E4()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    const/16 p2, 0x20

    .line 5
    .line 6
    if-ne p1, p2, :cond_1

    .line 7
    .line 8
    if-eqz p3, :cond_0

    .line 9
    .line 10
    const-string p1, "result_type"

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    invoke-virtual {p3, p1, p2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    const/4 p2, 0x1

    .line 18
    if-ne p1, p2, :cond_0

    .line 19
    .line 20
    const-string p1, "result_data"

    .line 21
    .line 22
    invoke-virtual {p3, p1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->T5(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void

    .line 30
    :cond_1
    const/4 p2, 0x5

    .line 31
    if-ne p1, p2, :cond_3

    .line 32
    .line 33
    if-nez p3, :cond_2

    .line 34
    .line 35
    return-void

    .line 36
    :cond_2
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-static {p0, p1}, Ll7/a;->b(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    new-instance p3, Lcom/auraudio/music/Activity/EqActivity$n;

    .line 49
    .line 50
    invoke-direct {p3, p0}, Lcom/auraudio/music/Activity/EqActivity$n;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p2, p1, p3}, Lcom/auraudio/music/qr/QrManager;->decodeQrcode(Ljava/lang/String;Lcom/auraudio/music/qr/QrManager$OnDecodeCallback;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_3
    const/16 p2, 0x14d

    .line 58
    .line 59
    if-ne p1, p2, :cond_5

    .line 60
    .line 61
    if-nez p3, :cond_4

    .line 62
    .line 63
    return-void

    .line 64
    :cond_4
    const-string p1, "selectedSoundEffectConfig"

    .line 65
    .line 66
    invoke-virtual {p3, p1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    check-cast p1, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 71
    .line 72
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    invoke-virtual {p0, p2}, Lcom/auraudio/music/Activity/EqActivity;->q6(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->P4(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 80
    .line 81
    .line 82
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    invoke-virtual {p2, p1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 87
    .line 88
    .line 89
    iput-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->q2:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 90
    .line 91
    :cond_5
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
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsUserLandScreenSmallLayout(Landroid/content/Context;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    const p1, 0x7f0d0036

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const p1, 0x7f0d0035

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 30
    .line 31
    .line 32
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/EqActivity;->W5()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/EqActivity;->M4()V

    .line 36
    .line 37
    .line 38
    const p1, 0x7f0a04e9

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    if-eqz p1, :cond_1

    .line 46
    .line 47
    const/16 v0, 0x8

    .line 48
    .line 49
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 50
    .line 51
    .line 52
    :cond_1
    new-instance p1, Ljava/util/ArrayList;

    .line 53
    .line 54
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 55
    .line 56
    .line 57
    iput-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->T:Ljava/util/List;

    .line 58
    .line 59
    new-instance p1, Ljava/util/ArrayList;

    .line 60
    .line 61
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 62
    .line 63
    .line 64
    iput-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->Z:Ljava/util/ArrayList;

    .line 65
    .line 66
    new-instance p1, Ljava/util/ArrayList;

    .line 67
    .line 68
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 69
    .line 70
    .line 71
    iput-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->k1:Ljava/util/ArrayList;

    .line 72
    .line 73
    invoke-direct {p0}, Lcom/auraudio/music/Activity/EqActivity;->initView()V

    .line 74
    .line 75
    .line 76
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    if-eqz p1, :cond_2

    .line 81
    .line 82
    invoke-direct {p0}, Lcom/auraudio/music/Activity/EqActivity;->Q4()V

    .line 83
    .line 84
    .line 85
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsOpenMmqFunction()Z

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-eqz p1, :cond_3

    .line 90
    .line 91
    invoke-direct {p0}, Lcom/auraudio/music/Activity/EqActivity;->R4()V

    .line 92
    .line 93
    .line 94
    :cond_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    if-eqz p1, :cond_4

    .line 103
    .line 104
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->notifyRoonNotSupport(Landroid/app/Activity;)V

    .line 105
    .line 106
    .line 107
    :cond_4
    invoke-direct {p0}, Lcom/auraudio/music/Activity/EqActivity;->O4()V

    .line 108
    .line 109
    .line 110
    const p1, 0x7f0a09e9

    .line 111
    .line 112
    .line 113
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 118
    .line 119
    .line 120
    return-void
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->b2:Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->removeMusicChangeLisenner(Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/EqActivity;->p6()V

    .line 11
    .line 12
    .line 13
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onEvent(LH4/D;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->ASYNC:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    iget-object p1, p1, LH4/D;->a:Ljava/lang/String;

    .line 2
    .line 3
    sget-object v0, LH4/D;->j:Ljava/lang/String;

    .line 4
    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 8
    .line 9
    const-string v0, "tag-n debug 3-21 onEvent() update eq"

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0}, Lcom/auraudio/music/Activity/EqActivity;->updateDatas()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public onPause()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onPause()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->k0:[F

    .line 6
    .line 7
    invoke-static {v0, v1, p0}, Lcom/auraudio/music/tools/Util;->saveprogress(I[FLandroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/EqActivity;->b6()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onResume()V
    .locals 4

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Lcom/auraudio/music/Activity/h1;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/h1;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 15
    .line 16
    .line 17
    const-wide/16 v2, 0x64

    .line 18
    .line 19
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 20
    .line 21
    .line 22
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const-string v1, "equalizer"

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    invoke-virtual {v0, v1, p0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->M:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 34
    .line 35
    invoke-virtual {v1, v0}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 36
    .line 37
    .line 38
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0}, Lcom/auraudio/music/tools/MmqStateTools;->currentMusicIsMMq()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_0

    .line 47
    .line 48
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    const v2, 0x7f1303e3

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    :cond_0
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    new-instance v1, Lcom/auraudio/music/Activity/EqActivity$f;

    .line 71
    .line 72
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/EqActivity$f;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0, v1}, Lcom/auraudio/music/qr/QrManager;->setOnDecodeCallback(Lcom/auraudio/music/qr/QrManager$OnDecodeCallback;)V

    .line 76
    .line 77
    .line 78
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedEQSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    if-eqz v0, :cond_1

    .line 87
    .line 88
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Activity/EqActivity;->q6(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    new-instance v2, Lcom/auraudio/music/Activity/EqActivity$g;

    .line 104
    .line 105
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/EqActivity$g;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 106
    .line 107
    .line 108
    const-string v3, "KEY_EQ"

    .line 109
    .line 110
    invoke-virtual {v1, v3, v0, v2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getPluginDataValue(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/reflect/TypeToken;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    check-cast v0, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 115
    .line 116
    if-eqz v0, :cond_1

    .line 117
    .line 118
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/EqActivity;->N4()I

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    if-nez v1, :cond_1

    .line 123
    .line 124
    iget-object v0, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;->value:[F

    .line 125
    .line 126
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->e6([F)V

    .line 127
    .line 128
    .line 129
    invoke-direct {p0}, Lcom/auraudio/music/Activity/EqActivity;->updateDatas()V

    .line 130
    .line 131
    .line 132
    :cond_1
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedEQSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    iput-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->q2:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 141
    .line 142
    return-void
.end method

.method public onStop()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStop()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Activity/EqActivity;->k0:[F

    .line 6
    .line 7
    invoke-static {v0, v1, p0}, Lcom/auraudio/music/tools/Util;->saveprogress(I[FLandroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/EqActivity;->b6()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onWindowFocusChanged(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onWindowFocusChanged(Z)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/auraudio/music/Activity/EqActivity;->updateDatas()V

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->k0:[F

    .line 12
    .line 13
    invoke-static {p1, v0, p0}, Lcom/auraudio/music/tools/Util;->saveprogress(I[FLandroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    :goto_0
    return-void
.end method

.method public final synthetic p5(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->g:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->n6(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final p6()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final synthetic q5(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->g:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->o6(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final q6(Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Activity/n1;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Activity/n1;-><init>(Lcom/auraudio/music/Activity/EqActivity;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final r4(Landroid/view/View;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Activity/EqActivity$j;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/EqActivity$j;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final synthetic r5(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->h:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->n6(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final r6()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/EqActivity;->N4()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0, p0}, Lcom/auraudio/music/tools/Util;->getprogress(ILandroid/content/Context;)[F

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->k0:[F

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "preset"

    .line 16
    .line 17
    iget-object v2, p0, Lcom/auraudio/music/Activity/EqActivity;->k0:[F

    .line 18
    .line 19
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setEqualizerGain(Ljava/lang/String;[F)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/Activity/EqActivity;->k0:[F

    .line 23
    .line 24
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/EqActivity;->f6([F)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final synthetic s5(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->h:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->o6(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic t5(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->i:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->n6(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic u5(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->i:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->o6(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic v5(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->j:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->n6(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic w5(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->j:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->o6(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic x5(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->k:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->n6(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic y5(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity;->k:Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/EqActivity;->o6(Lcom/auraudio/music/ui/widgets/MyEgualizerBar3;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic z5(Landroid/view/View;IIII)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lcom/auraudio/music/Activity/EqActivity;->U5(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
