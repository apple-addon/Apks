.class public Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Lt5/G$a;
.implements Landroid/view/View$OnTouchListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$n;,
        Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$k;,
        Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;,
        Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$l;
    }
.end annotation


# static fields
.field public static final T:I = 0x8

.field public static final X:I = 0x3

.field public static final Y:Ljava/lang/String; = "msebData"

.field public static Z:J = 0x0L

.field public static final b1:Ljava/lang/String; = "MixerName_new"

.field public static final k0:I = 0x8ad


# instance fields
.field public C:[Ljava/lang/String;

.field public D:I

.field public E:Lcom/auraudio/music/tools/MsebViewUtils$MsebViewUtilsLisenter;

.field public H:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;

.field public I:Landroid/widget/TextView;

.field public K:Landroid/widget/TextView;

.field public L:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$n;

.field public M:Landroid/widget/TextView;

.field public final O:Landroid/view/View$OnClickListener;

.field public Q:Z

.field public a:Lcom/auraudio/music/ui/view/SeekView;

.field public b:Lcom/auraudio/music/ui/view/SeekView;

.field public c:Lcom/auraudio/music/ui/view/SeekView;

.field public d:Lcom/auraudio/music/ui/view/SeekView;

.field public e:Lcom/auraudio/music/ui/view/SeekView;

.field public f:Lcom/auraudio/music/ui/view/SeekView;

.field public g:Lcom/auraudio/music/ui/view/SeekView;

.field public h:Lcom/auraudio/music/ui/view/SeekView;

.field public i:Lcom/auraudio/music/ui/view/SeekView;

.field public j:Lcom/auraudio/music/ui/view/SeekView;

.field public k:Lcom/kyleduo/switchbutton/SwitchButton;

.field public l:Landroid/widget/TextView;

.field public m:Landroid/widget/TextView;

.field public n:Landroid/widget/TextView;

.field public o:Landroid/widget/TextView;

.field public p:Landroid/widget/TextView;

.field public q:Landroid/widget/TextView;

.field public r:Landroid/widget/TextView;

.field public s:Landroid/widget/TextView;

.field public t:Landroid/widget/TextView;

.field public u:Landroid/widget/TextView;

.field public v:Landroid/widget/ScrollView;

.field public w:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/ui/view/SeekView;",
            ">;"
        }
    .end annotation
.end field

.field public x:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/widget/TextView;",
            ">;"
        }
    .end annotation
.end field

.field public y:Lt5/G;

.field public z:Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->w:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->x:Ljava/util/List;

    .line 17
    .line 18
    new-instance v0, LB4/i2;

    .line 19
    .line 20
    invoke-direct {v0, p0}, LB4/i2;-><init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->O:Landroid/view/View$OnClickListener;

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->Q:Z

    .line 27
    .line 28
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->p4()V

    return-void
.end method

.method public static synthetic B3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->k4(Landroid/view/View;)V

    return-void
.end method

.method private B4()V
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
    new-instance v2, LB4/Y1;

    .line 47
    .line 48
    invoke-direct {v2, p0}, LB4/Y1;-><init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1, v0, p0, v2}, Lcom/auraudio/music/qr/QrManager;->showImportSourceDialog(Ljava/util/List;Landroid/content/Context;Lcom/auraudio/music/qr/QrManager$OnSelectedCallback;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public static synthetic C3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->l4(Landroid/view/View;)V

    return-void
.end method

.method public static C4(Landroid/content/Context;Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;)V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-class v1, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "msebData"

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

.method public static synthetic D3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;LP6/L1;ILcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->j4(LP6/L1;ILcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;Landroid/widget/TextView;Ljava/lang/String;Lcom/auraudio/music/ui/view/SeekView;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->q4(Landroid/widget/TextView;Ljava/lang/String;Lcom/auraudio/music/ui/view/SeekView;I)V

    return-void
.end method

.method public static synthetic F3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->h4(Z)V

    return-void
.end method

.method public static synthetic G3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->m4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic H3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->f4(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    return-void
.end method

.method public static synthetic I3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->s4(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic J3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->D:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic K3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->D:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic L3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->D:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    iput v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->D:I

    .line 6
    .line 7
    return v0
.end method

.method public static synthetic M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->y:Lt5/G;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic N3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->u4(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic O3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lcom/kyleduo/switchbutton/SwitchButton;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->k:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic P3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;ILjava/lang/Integer;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->z4(ILjava/lang/Integer;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic Q3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;ILjava/lang/Integer;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->w4(ILjava/lang/Integer;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic R3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;ILjava/lang/Integer;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->x4(ILjava/lang/Integer;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private T3()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->Q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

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
    const v1, 0x7f1303fe

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    const-string v4, "mseb_data_is_checked"

    .line 22
    .line 23
    invoke-virtual {v0, v4, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->F(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    new-instance v2, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 38
    .line 39
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const/4 v3, 0x0

    .line 44
    const-string v4, "_none_"

    .line 45
    .line 46
    invoke-direct {v2, v4, v1, v3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v2}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsMSEB(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public static X3(Landroid/app/Activity;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "MixerName_new"

    .line 6
    .line 7
    invoke-static {v1, v0}, Lcom/auraudio/music/tools/Util;->getEqImportName(Ljava/lang/String;Landroid/content/Context;)LH4/k;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, LH4/k;->a()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const v3, 0x7f1303fe

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    const-string v3, "mseb_data_is_checked"

    .line 31
    .line 32
    invoke-virtual {v1, v3, v2, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    new-instance v1, Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 39
    .line 40
    .line 41
    if-nez v0, :cond_0

    .line 42
    .line 43
    new-instance v0, Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 46
    .line 47
    .line 48
    :cond_0
    const/4 v2, 0x0

    .line 49
    const/4 v3, 0x0

    .line 50
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    if-ge v3, v4, :cond_2

    .line 55
    .line 56
    new-instance v4, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$l;

    .line 57
    .line 58
    invoke-direct {v4}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$l;-><init>()V

    .line 59
    .line 60
    .line 61
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    check-cast v5, Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {v4, v5}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$l;->d(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    if-eqz v5, :cond_1

    .line 75
    .line 76
    const/4 v5, 0x1

    .line 77
    invoke-virtual {v4, v5}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$l;->c(Z)V

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_1
    invoke-virtual {v4, v2}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$l;->c(Z)V

    .line 82
    .line 83
    .line 84
    :goto_1
    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    add-int/lit8 v3, v3, 0x1

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_2
    return-object v1
.end method

.method private Y3()V
    .locals 5

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    sget-wide v2, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->Z:J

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
    sput-wide v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->Z:J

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
    const-string v1, "msebData"

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->y:Lt5/G;

    .line 37
    .line 38
    check-cast v0, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;

    .line 39
    .line 40
    invoke-interface {v1, v0}, Lt5/G;->importData(Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;)V

    .line 41
    .line 42
    .line 43
    :cond_2
    return-void
.end method

.method private initData()V
    .locals 4

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 2
    .line 3
    invoke-direct {v0, p0, p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;-><init>(Landroid/app/Activity;Lt5/G$a;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->y:Lt5/G;

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "mseb_range_model"

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {v0, v1, p0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->L(I)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->y:Lt5/G;

    .line 23
    .line 24
    invoke-interface {v0}, Lt5/G;->initdatalist()V

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const-string v1, "Mseb_is_open"

    .line 32
    .line 33
    invoke-virtual {v0, v1, p0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->k:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 38
    .line 39
    invoke-virtual {v1, v0}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 40
    .line 41
    .line 42
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedMSEBSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    const v1, 0x7f1303fe

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    if-eqz v0, :cond_0

    .line 58
    .line 59
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    :cond_0
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->F(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->Y3()V

    .line 67
    .line 68
    .line 69
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    new-instance v1, LB4/a2;

    .line 78
    .line 79
    invoke-direct {v1, p0}, LB4/a2;-><init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)V

    .line 80
    .line 81
    .line 82
    const-wide/16 v2, 0x1f4

    .line 83
    .line 84
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 85
    .line 86
    .line 87
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->i4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->o4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->e4()V

    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->g4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->n4(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    return-void
.end method

.method private y4()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->w:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    new-array v0, v0, [Lcom/auraudio/music/ui/view/SeekView;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->w:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v1, v0}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, [Lcom/auraudio/music/ui/view/SeekView;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->x:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    new-array v1, v1, [Landroid/widget/TextView;

    .line 24
    .line 25
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->x:Ljava/util/List;

    .line 26
    .line 27
    invoke-interface {v2, v1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, [Landroid/widget/TextView;

    .line 32
    .line 33
    array-length v2, v0

    .line 34
    const/4 v3, 0x0

    .line 35
    :goto_0
    if-ge v3, v2, :cond_0

    .line 36
    .line 37
    aget-object v4, v0, v3

    .line 38
    .line 39
    iget-object v5, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->v:Landroid/widget/ScrollView;

    .line 40
    .line 41
    invoke-virtual {v4, v5}, Lcom/auraudio/music/ui/view/SeekView;->setParentScrollView(Landroid/widget/ScrollView;)V

    .line 42
    .line 43
    .line 44
    aget-object v4, v1, v3

    .line 45
    .line 46
    iget-object v5, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->C:[Ljava/lang/String;

    .line 47
    .line 48
    aget-object v5, v5, v3

    .line 49
    .line 50
    aget-object v6, v0, v3

    .line 51
    .line 52
    new-instance v7, LB4/c2;

    .line 53
    .line 54
    invoke-direct {v7, p0, v4, v5}, LB4/c2;-><init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;Landroid/widget/TextView;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v6, v7}, Lcom/auraudio/music/ui/view/SeekView;->setOnProgressChangedListener(Lcom/auraudio/music/ui/view/SeekView$b;)V

    .line 58
    .line 59
    .line 60
    aget-object v4, v0, v3

    .line 61
    .line 62
    new-instance v5, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$g;

    .line 63
    .line 64
    invoke-direct {v5, p0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$g;-><init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v4, v5}, Lcom/auraudio/music/ui/view/SeekView;->setOnActionListener(Lcom/auraudio/music/ui/view/SeekView$a;)V

    .line 68
    .line 69
    .line 70
    add-int/lit8 v3, v3, 0x1

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_0
    return-void
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->r4(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public A4(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->y:Lt5/G;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/G;->checkStorageIsEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    iget-object v3, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->w:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    if-ge v2, v3, :cond_1

    .line 16
    .line 17
    iget-object v3, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->w:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    check-cast v3, Lcom/auraudio/music/ui/view/SeekView;

    .line 24
    .line 25
    invoke-virtual {v3, p1}, Lcom/auraudio/music/ui/view/SeekView;->setMax(I)V

    .line 26
    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    iget-object v3, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->w:Ljava/util/List;

    .line 31
    .line 32
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    check-cast v3, Lcom/auraudio/music/ui/view/SeekView;

    .line 37
    .line 38
    invoke-virtual {v3, v1}, Lcom/auraudio/music/ui/view/SeekView;->setProgress(I)V

    .line 39
    .line 40
    .line 41
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    return-void
.end method

.method public C()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->y:Lt5/G;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/G;->saveAllProgressDataToLocal()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->y:Lt5/G;

    .line 7
    .line 8
    invoke-interface {v0}, Lt5/G;->setAllMsebData()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public E()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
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
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->w:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Lcom/auraudio/music/ui/view/SeekView;

    .line 23
    .line 24
    invoke-virtual {v2}, Lcom/auraudio/music/ui/view/SeekView;->getProgress()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    return-object v0
.end method

.method public F(Ljava/lang/String;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, LB4/j2;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, LB4/j2;-><init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public J(Ljava/util/List;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Ljava/lang/Integer;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->w:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Lcom/auraudio/music/ui/view/SeekView;

    .line 27
    .line 28
    invoke-virtual {v2, v1}, Lcom/auraudio/music/ui/view/SeekView;->setProgress(I)V

    .line 29
    .line 30
    .line 31
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->w:Ljava/util/List;

    .line 32
    .line 33
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    check-cast v2, Lcom/auraudio/music/ui/view/SeekView;

    .line 38
    .line 39
    invoke-virtual {v2}, Lcom/auraudio/music/ui/view/SeekView;->a()V

    .line 40
    .line 41
    .line 42
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->x:Ljava/util/List;

    .line 43
    .line 44
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    check-cast v2, Landroid/widget/TextView;

    .line 49
    .line 50
    new-instance v3, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    .line 54
    .line 55
    iget-object v4, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->C:[Ljava/lang/String;

    .line 56
    .line 57
    aget-object v4, v4, v0

    .line 58
    .line 59
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string v4, ":"

    .line 63
    .line 64
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 75
    .line 76
    .line 77
    add-int/lit8 v0, v0, 0x1

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_0
    return-void
.end method

.method public L(I)V
    .locals 4

    .line 1
    const/4 v0, 0x3

    .line 2
    const-string v1, "mseb_range_model"

    .line 3
    .line 4
    const/16 v2, 0x64

    .line 5
    .line 6
    if-eqz p1, :cond_2

    .line 7
    .line 8
    const/4 v3, 0x1

    .line 9
    if-eq p1, v3, :cond_1

    .line 10
    .line 11
    const/4 v3, 0x2

    .line 12
    if-eq p1, v3, :cond_0

    .line 13
    .line 14
    if-eq p1, v0, :cond_2

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1, v1, v3, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->I:Landroid/widget/TextView;

    .line 25
    .line 26
    const v0, 0x7f1303c8

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(I)V

    .line 30
    .line 31
    .line 32
    const/16 v2, 0x28

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p1, v1, v3, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->I:Landroid/widget/TextView;

    .line 43
    .line 44
    const v0, 0x7f1303c9

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(I)V

    .line 48
    .line 49
    .line 50
    const/16 v2, 0x14

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p1, v1, v0, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 58
    .line 59
    .line 60
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->I:Landroid/widget/TextView;

    .line 61
    .line 62
    const v0, 0x7f1303c7

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(I)V

    .line 66
    .line 67
    .line 68
    :goto_0
    invoke-virtual {p0, v2}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->A4(I)V

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->y:Lt5/G;

    .line 72
    .line 73
    invoke-interface {p1, v2}, Lt5/G;->checkDataList(I)V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public S3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->a:Lcom/auraudio/music/ui/view/SeekView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->b:Lcom/auraudio/music/ui/view/SeekView;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->c:Lcom/auraudio/music/ui/view/SeekView;

    .line 22
    .line 23
    const/4 v1, 0x2

    .line 24
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->d:Lcom/auraudio/music/ui/view/SeekView;

    .line 32
    .line 33
    const/4 v1, 0x3

    .line 34
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->e:Lcom/auraudio/music/ui/view/SeekView;

    .line 42
    .line 43
    const/4 v1, 0x4

    .line 44
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->f:Lcom/auraudio/music/ui/view/SeekView;

    .line 52
    .line 53
    const/4 v1, 0x5

    .line 54
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->g:Lcom/auraudio/music/ui/view/SeekView;

    .line 62
    .line 63
    const/4 v1, 0x6

    .line 64
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->h:Lcom/auraudio/music/ui/view/SeekView;

    .line 72
    .line 73
    const/4 v1, 0x7

    .line 74
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->i:Lcom/auraudio/music/ui/view/SeekView;

    .line 82
    .line 83
    const/16 v1, 0x8

    .line 84
    .line 85
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->j:Lcom/auraudio/music/ui/view/SeekView;

    .line 93
    .line 94
    const/16 v1, 0x9

    .line 95
    .line 96
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->w:Ljava/util/List;

    .line 104
    .line 105
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 106
    .line 107
    .line 108
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->w:Ljava/util/List;

    .line 109
    .line 110
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->a:Lcom/auraudio/music/ui/view/SeekView;

    .line 111
    .line 112
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->w:Ljava/util/List;

    .line 116
    .line 117
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->b:Lcom/auraudio/music/ui/view/SeekView;

    .line 118
    .line 119
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->w:Ljava/util/List;

    .line 123
    .line 124
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->c:Lcom/auraudio/music/ui/view/SeekView;

    .line 125
    .line 126
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->w:Ljava/util/List;

    .line 130
    .line 131
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->d:Lcom/auraudio/music/ui/view/SeekView;

    .line 132
    .line 133
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->w:Ljava/util/List;

    .line 137
    .line 138
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->e:Lcom/auraudio/music/ui/view/SeekView;

    .line 139
    .line 140
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->w:Ljava/util/List;

    .line 144
    .line 145
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->f:Lcom/auraudio/music/ui/view/SeekView;

    .line 146
    .line 147
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->w:Ljava/util/List;

    .line 151
    .line 152
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->g:Lcom/auraudio/music/ui/view/SeekView;

    .line 153
    .line 154
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->w:Ljava/util/List;

    .line 158
    .line 159
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->h:Lcom/auraudio/music/ui/view/SeekView;

    .line 160
    .line 161
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->w:Ljava/util/List;

    .line 165
    .line 166
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->i:Lcom/auraudio/music/ui/view/SeekView;

    .line 167
    .line 168
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->w:Ljava/util/List;

    .line 172
    .line 173
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->j:Lcom/auraudio/music/ui/view/SeekView;

    .line 174
    .line 175
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->x:Ljava/util/List;

    .line 179
    .line 180
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 181
    .line 182
    .line 183
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->x:Ljava/util/List;

    .line 184
    .line 185
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->l:Landroid/widget/TextView;

    .line 186
    .line 187
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->x:Ljava/util/List;

    .line 191
    .line 192
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->m:Landroid/widget/TextView;

    .line 193
    .line 194
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->x:Ljava/util/List;

    .line 198
    .line 199
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->n:Landroid/widget/TextView;

    .line 200
    .line 201
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->x:Ljava/util/List;

    .line 205
    .line 206
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->o:Landroid/widget/TextView;

    .line 207
    .line 208
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->x:Ljava/util/List;

    .line 212
    .line 213
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->p:Landroid/widget/TextView;

    .line 214
    .line 215
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->x:Ljava/util/List;

    .line 219
    .line 220
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->q:Landroid/widget/TextView;

    .line 221
    .line 222
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->x:Ljava/util/List;

    .line 226
    .line 227
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->r:Landroid/widget/TextView;

    .line 228
    .line 229
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->x:Ljava/util/List;

    .line 233
    .line 234
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->s:Landroid/widget/TextView;

    .line 235
    .line 236
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->x:Ljava/util/List;

    .line 240
    .line 241
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->t:Landroid/widget/TextView;

    .line 242
    .line 243
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 244
    .line 245
    .line 246
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->x:Ljava/util/List;

    .line 247
    .line 248
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->u:Landroid/widget/TextView;

    .line 249
    .line 250
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    return-void
.end method

.method public U3()V
    .locals 0

    .line 1
    return-void
.end method

.method public V3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->w:Ljava/util/List;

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
    check-cast v1, Lcom/auraudio/music/ui/view/SeekView;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/auraudio/music/ui/view/SeekView;->i()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public final W3(I)Landroid/content/res/ColorStateList;
    .locals 6

    .line 1
    const v0, 0x101009e

    .line 2
    .line 3
    .line 4
    filled-new-array {v0}, [I

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const v1, -0x101009e

    .line 9
    .line 10
    .line 11
    filled-new-array {v1}, [I

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const v2, -0x10100a0

    .line 16
    .line 17
    .line 18
    filled-new-array {v2}, [I

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const v3, 0x10100a7

    .line 23
    .line 24
    .line 25
    filled-new-array {v3}, [I

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    const/4 v4, 0x4

    .line 30
    new-array v4, v4, [[I

    .line 31
    .line 32
    const/4 v5, 0x0

    .line 33
    aput-object v0, v4, v5

    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    aput-object v1, v4, v0

    .line 37
    .line 38
    const/4 v0, 0x2

    .line 39
    aput-object v2, v4, v0

    .line 40
    .line 41
    const/4 v0, 0x3

    .line 42
    aput-object v3, v4, v0

    .line 43
    .line 44
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-static {v0, p1}, LJ/d;->getColor(Landroid/content/Context;I)I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    filled-new-array {p1, p1, p1, p1}, [I

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    new-instance v0, Landroid/content/res/ColorStateList;

    .line 57
    .line 58
    invoke-direct {v0, v4, p1}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 59
    .line 60
    .line 61
    return-object v0
.end method

.method public final Z3()V
    .locals 2

    .line 1
    const v0, 0x7f0a0333

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    .line 9
    .line 10
    const v1, 0x7f0603c8

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->W3(I)Landroid/content/res/ColorStateList;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Lcom/google/android/material/floatingactionbutton/FloatingActionButton;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V

    .line 18
    .line 19
    .line 20
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$e;

    .line 21
    .line 22
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$e;-><init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final a4()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->z:Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$f;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$f;-><init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->z:Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;

    .line 11
    .line 12
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->z:Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->setPlayMusicChangeLisener(Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final b4()V
    .locals 6

    .line 1
    const v0, 0x7f0a0562

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 9
    .line 10
    const v1, 0x7f0a0563

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroid/widget/RelativeLayout;

    .line 18
    .line 19
    const v2, 0x7f0a0410

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Landroid/widget/TextView;

    .line 27
    .line 28
    const v3, 0x7f0a0759

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    check-cast v3, Landroid/widget/TextView;

    .line 36
    .line 37
    const v4, 0x7f0a06d6

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v4}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    check-cast v4, Landroid/widget/TextView;

    .line 45
    .line 46
    iput-object v4, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->I:Landroid/widget/TextView;

    .line 47
    .line 48
    const v4, 0x7f0a06ab

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, v4}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    check-cast v4, Landroid/widget/TextView;

    .line 56
    .line 57
    iput-object v4, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->K:Landroid/widget/TextView;

    .line 58
    .line 59
    iget-object v4, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->L:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$n;

    .line 60
    .line 61
    if-nez v4, :cond_0

    .line 62
    .line 63
    new-instance v4, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$n;

    .line 64
    .line 65
    const/4 v5, 0x0

    .line 66
    invoke-direct {v4, p0, v5}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$n;-><init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$b;)V

    .line 67
    .line 68
    .line 69
    iput-object v4, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->L:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$n;

    .line 70
    .line 71
    :cond_0
    iget-object v4, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->L:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$n;

    .line 72
    .line 73
    invoke-virtual {v0, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 74
    .line 75
    .line 76
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->L:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$n;

    .line 77
    .line 78
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 79
    .line 80
    .line 81
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->L:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$n;

    .line 82
    .line 83
    invoke-virtual {v2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 84
    .line 85
    .line 86
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->L:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$n;

    .line 87
    .line 88
    invoke-virtual {v3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 89
    .line 90
    .line 91
    return-void
.end method

.method public final c4()V
    .locals 12

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f130710

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const v1, 0x7f1306f5

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const v1, 0x7f1306f6

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const v1, 0x7f13070e

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    const v1, 0x7f130712

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    const v1, 0x7f130700

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v7

    .line 67
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    const v1, 0x7f130704

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v8

    .line 78
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    const v1, 0x7f1306ff

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v9

    .line 89
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    const v1, 0x7f130706

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v10

    .line 100
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    const v1, 0x7f1306f4

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v11

    .line 111
    filled-new-array/range {v2 .. v11}, [Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->C:[Ljava/lang/String;

    .line 116
    .line 117
    return-void
.end method

.method public final d4()V
    .locals 5

    .line 1
    const/16 v0, 0x1e

    .line 2
    .line 3
    new-array v1, v0, [I

    .line 4
    .line 5
    fill-array-data v1, :array_0

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v0, :cond_1

    .line 10
    .line 11
    aget v3, v1, v2

    .line 12
    .line 13
    invoke-virtual {p0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    instance-of v4, v3, Landroid/widget/TextView;

    .line 18
    .line 19
    if-eqz v4, :cond_0

    .line 20
    .line 21
    check-cast v3, Landroid/widget/TextView;

    .line 22
    .line 23
    invoke-virtual {p0, v3}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->v4(Landroid/widget/TextView;)V

    .line 24
    .line 25
    .line 26
    iget-object v4, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->O:Landroid/view/View$OnClickListener;

    .line 27
    .line 28
    invoke-virtual {v3, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    return-void

    .line 35
    :array_0
    .array-data 4
        0x7f0a0967
        0x7f0a0983
        0x7f0a0968
        0x7f0a0918
        0x7f0a0911
        0x7f0a0919
        0x7f0a018b
        0x7f0a0912
        0x7f0a018c
        0x7f0a097d
        0x7f0a097c
        0x7f0a08fa
        0x7f0a095e
        0x7f0a098a
        0x7f0a095f
        0x7f0a0950
        0x7f0a0932
        0x7f0a0951
        0x7f0a096f
        0x7f0a0945
        0x7f0a0970
        0x7f0a0934
        0x7f0a0933
        0x7f0a0935
        0x7f0a096d
        0x7f0a0948
        0x7f0a096e
        0x7f0a0903
        0x7f0a0905
        0x7f0a0904
    .end array-data
.end method

.method public final synthetic e4()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->Q:Z

    .line 3
    .line 4
    return-void
.end method

.method public f0(Landroid/graphics/Bitmap;)V
    .locals 2

    .line 1
    const v0, 0x7f0a072d

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-static {}, LO6/s;->h()LO6/s;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1, v0, p1}, LO6/s;->u(Landroid/view/View;Landroid/graphics/Bitmap;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final synthetic f4(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 7

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->y:Lt5/G;

    .line 2
    .line 3
    check-cast v0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->getMsebDataBytes(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)[B

    .line 6
    .line 7
    .line 8
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    :goto_0
    move-object v3, v0

    .line 10
    goto :goto_1

    .line 11
    :catch_0
    move-exception v0

    .line 12
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    goto :goto_0

    .line 17
    :goto_1
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    const-string v6, "MSEB"

    .line 22
    .line 23
    const-string v2, "hiby://plg_mseb/v1/"

    .line 24
    .line 25
    const v4, 0x7f08008a

    .line 26
    .line 27
    .line 28
    move-object v1, p0

    .line 29
    invoke-static/range {v1 .. v6}, Lcom/auraudio/music/Activity/Activity3/QrcodeActivity;->B3(Landroid/content/Context;Ljava/lang/String;[BILjava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final synthetic g4(Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedMSEBSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-eqz p1, :cond_1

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
    goto :goto_0

    .line 24
    :cond_0
    new-instance v0, Ljava/lang/Thread;

    .line 25
    .line 26
    new-instance v1, LB4/l2;

    .line 27
    .line 28
    invoke-direct {v1, p0, p1}, LB4/l2;-><init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 29
    .line 30
    .line 31
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_1
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    const v0, 0x7f13053b

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->y:Lt5/G;

    .line 53
    .line 54
    check-cast p1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 55
    .line 56
    new-instance v0, LB4/k2;

    .line 57
    .line 58
    invoke-direct {v0, p0}, LB4/k2;-><init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)V

    .line 59
    .line 60
    .line 61
    const-string v1, "mseb"

    .line 62
    .line 63
    const/4 v2, 0x0

    .line 64
    invoke-virtual {p1, v1, v2, v2, v0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->showPluginEditFormDialog(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;Lcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public final synthetic h4(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic i4(Landroid/view/View;)V
    .locals 3

    .line 1
    new-instance p1, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$c;

    .line 2
    .line 3
    invoke-direct {p1, p0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$c;-><init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedMSEBSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/16 v1, 0x8ad

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    invoke-static {p0, v2, p1, v0, v1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->h4(Landroid/app/Activity;ILcom/auraudio/music/Activity/SoundEffectPrefabsActivity$d;Lcom/auraudio/music/soundeffect/SoundEffectConfig;I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public initView()V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const v1, 0x7f0a0791

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    check-cast v1, Lcom/auraudio/music/ui/view/SeekView;

    .line 11
    .line 12
    iput-object v1, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->a:Lcom/auraudio/music/ui/view/SeekView;

    .line 13
    .line 14
    const v1, 0x7f0a078a

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/auraudio/music/ui/view/SeekView;

    .line 22
    .line 23
    iput-object v1, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->b:Lcom/auraudio/music/ui/view/SeekView;

    .line 24
    .line 25
    const v1, 0x7f0a078b

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Lcom/auraudio/music/ui/view/SeekView;

    .line 33
    .line 34
    iput-object v1, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->c:Lcom/auraudio/music/ui/view/SeekView;

    .line 35
    .line 36
    const v1, 0x7f0a0790

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Lcom/auraudio/music/ui/view/SeekView;

    .line 44
    .line 45
    iput-object v1, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->d:Lcom/auraudio/music/ui/view/SeekView;

    .line 46
    .line 47
    const v1, 0x7f0a0794

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    check-cast v1, Lcom/auraudio/music/ui/view/SeekView;

    .line 55
    .line 56
    iput-object v1, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->e:Lcom/auraudio/music/ui/view/SeekView;

    .line 57
    .line 58
    const v1, 0x7f0a078c

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    check-cast v1, Lcom/auraudio/music/ui/view/SeekView;

    .line 66
    .line 67
    iput-object v1, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->f:Lcom/auraudio/music/ui/view/SeekView;

    .line 68
    .line 69
    const v1, 0x7f0a078f

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    check-cast v1, Lcom/auraudio/music/ui/view/SeekView;

    .line 77
    .line 78
    iput-object v1, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->g:Lcom/auraudio/music/ui/view/SeekView;

    .line 79
    .line 80
    const v1, 0x7f0a078d

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    check-cast v1, Lcom/auraudio/music/ui/view/SeekView;

    .line 88
    .line 89
    iput-object v1, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->h:Lcom/auraudio/music/ui/view/SeekView;

    .line 90
    .line 91
    const v1, 0x7f0a0793

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    check-cast v1, Lcom/auraudio/music/ui/view/SeekView;

    .line 99
    .line 100
    iput-object v1, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->i:Lcom/auraudio/music/ui/view/SeekView;

    .line 101
    .line 102
    const v1, 0x7f0a0792

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    check-cast v1, Lcom/auraudio/music/ui/view/SeekView;

    .line 110
    .line 111
    iput-object v1, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->j:Lcom/auraudio/music/ui/view/SeekView;

    .line 112
    .line 113
    const v1, 0x7f0a0983

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    check-cast v1, Landroid/widget/TextView;

    .line 121
    .line 122
    iput-object v1, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->l:Landroid/widget/TextView;

    .line 123
    .line 124
    const v1, 0x7f0a0911

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    check-cast v1, Landroid/widget/TextView;

    .line 132
    .line 133
    iput-object v1, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->m:Landroid/widget/TextView;

    .line 134
    .line 135
    const v1, 0x7f0a0912

    .line 136
    .line 137
    .line 138
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    check-cast v1, Landroid/widget/TextView;

    .line 143
    .line 144
    iput-object v1, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->n:Landroid/widget/TextView;

    .line 145
    .line 146
    const v1, 0x7f0a097c

    .line 147
    .line 148
    .line 149
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    check-cast v1, Landroid/widget/TextView;

    .line 154
    .line 155
    iput-object v1, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->o:Landroid/widget/TextView;

    .line 156
    .line 157
    const v1, 0x7f0a098a

    .line 158
    .line 159
    .line 160
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    check-cast v1, Landroid/widget/TextView;

    .line 165
    .line 166
    iput-object v1, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->p:Landroid/widget/TextView;

    .line 167
    .line 168
    const v1, 0x7f0a0932

    .line 169
    .line 170
    .line 171
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    check-cast v1, Landroid/widget/TextView;

    .line 176
    .line 177
    iput-object v1, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->q:Landroid/widget/TextView;

    .line 178
    .line 179
    const v1, 0x7f0a0945

    .line 180
    .line 181
    .line 182
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    check-cast v1, Landroid/widget/TextView;

    .line 187
    .line 188
    iput-object v1, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->r:Landroid/widget/TextView;

    .line 189
    .line 190
    const v1, 0x7f0a0933

    .line 191
    .line 192
    .line 193
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    check-cast v1, Landroid/widget/TextView;

    .line 198
    .line 199
    iput-object v1, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->s:Landroid/widget/TextView;

    .line 200
    .line 201
    const v1, 0x7f0a0948

    .line 202
    .line 203
    .line 204
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    check-cast v1, Landroid/widget/TextView;

    .line 209
    .line 210
    iput-object v1, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->t:Landroid/widget/TextView;

    .line 211
    .line 212
    const v1, 0x7f0a0905

    .line 213
    .line 214
    .line 215
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 216
    .line 217
    .line 218
    move-result-object v1

    .line 219
    check-cast v1, Landroid/widget/TextView;

    .line 220
    .line 221
    iput-object v1, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->u:Landroid/widget/TextView;

    .line 222
    .line 223
    invoke-virtual/range {p0 .. p0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->d4()V

    .line 224
    .line 225
    .line 226
    iget-object v1, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->a:Lcom/auraudio/music/ui/view/SeekView;

    .line 227
    .line 228
    invoke-virtual {v1}, Lcom/auraudio/music/ui/view/SeekView;->i()V

    .line 229
    .line 230
    .line 231
    const v1, 0x7f0a02d4

    .line 232
    .line 233
    .line 234
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    check-cast v1, Lcom/kyleduo/switchbutton/SwitchButton;

    .line 239
    .line 240
    iput-object v1, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->k:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 241
    .line 242
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$k;

    .line 243
    .line 244
    invoke-direct {v1, v0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$k;-><init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)V

    .line 245
    .line 246
    .line 247
    iget-object v2, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->k:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 248
    .line 249
    invoke-virtual {v2, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 250
    .line 251
    .line 252
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 253
    .line 254
    .line 255
    move-result-object v1

    .line 256
    iget-object v2, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->k:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 257
    .line 258
    const v3, 0x7f0804dc

    .line 259
    .line 260
    .line 261
    invoke-virtual {v1, v2, v3}, Lcom/auraudio/music/skinloader/a;->o0(Lcom/kyleduo/switchbutton/SwitchButton;I)V

    .line 262
    .line 263
    .line 264
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    iget-object v2, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->k:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 269
    .line 270
    const/4 v3, 0x1

    .line 271
    invoke-virtual {v1, v2, v3}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 272
    .line 273
    .line 274
    const v1, 0x7f0a03e9

    .line 275
    .line 276
    .line 277
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 278
    .line 279
    .line 280
    move-result-object v1

    .line 281
    check-cast v1, Landroid/widget/ImageButton;

    .line 282
    .line 283
    invoke-virtual {v1, v3}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 284
    .line 285
    .line 286
    const v2, 0x7f1300fa

    .line 287
    .line 288
    .line 289
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v2

    .line 293
    invoke-virtual {v1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 294
    .line 295
    .line 296
    const v2, 0x7f0a03d8

    .line 297
    .line 298
    .line 299
    invoke-virtual {v0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 300
    .line 301
    .line 302
    move-result-object v3

    .line 303
    check-cast v3, Landroid/widget/ImageButton;

    .line 304
    .line 305
    invoke-virtual/range {p0 .. p0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->c4()V

    .line 306
    .line 307
    .line 308
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {v3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 312
    .line 313
    .line 314
    const v1, 0x7f0a076d

    .line 315
    .line 316
    .line 317
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 318
    .line 319
    .line 320
    move-result-object v1

    .line 321
    check-cast v1, Landroid/widget/ScrollView;

    .line 322
    .line 323
    iput-object v1, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->v:Landroid/widget/ScrollView;

    .line 324
    .line 325
    const/4 v3, 0x0

    .line 326
    invoke-virtual {v1, v3, v3}, Landroid/widget/ScrollView;->smoothScrollTo(II)V

    .line 327
    .line 328
    .line 329
    invoke-virtual/range {p0 .. p0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->Z3()V

    .line 330
    .line 331
    .line 332
    const v1, 0x7f0a07d2

    .line 333
    .line 334
    .line 335
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 336
    .line 337
    .line 338
    move-result-object v1

    .line 339
    check-cast v1, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 340
    .line 341
    new-instance v4, LB4/X1;

    .line 342
    .line 343
    invoke-direct {v4, v0}, LB4/X1;-><init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)V

    .line 344
    .line 345
    .line 346
    invoke-virtual {v1, v4}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 347
    .line 348
    .line 349
    iget-object v4, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->v:Landroid/widget/ScrollView;

    .line 350
    .line 351
    invoke-virtual {v1, v4}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setPassView(Landroid/view/View;)V

    .line 352
    .line 353
    .line 354
    invoke-virtual/range {p0 .. p0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->S3()V

    .line 355
    .line 356
    .line 357
    invoke-direct/range {p0 .. p0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->y4()V

    .line 358
    .line 359
    .line 360
    invoke-virtual {v1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 361
    .line 362
    .line 363
    move-result-object v4

    .line 364
    new-instance v5, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$b;

    .line 365
    .line 366
    invoke-direct {v5, v0, v1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$b;-><init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;)V

    .line 367
    .line 368
    .line 369
    invoke-virtual {v4, v5}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 370
    .line 371
    .line 372
    const v1, 0x7f0a0328

    .line 373
    .line 374
    .line 375
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 376
    .line 377
    .line 378
    move-result-object v1

    .line 379
    check-cast v1, Landroid/widget/RelativeLayout;

    .line 380
    .line 381
    const v4, 0x7f0a0329

    .line 382
    .line 383
    .line 384
    invoke-virtual {v0, v4}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 385
    .line 386
    .line 387
    move-result-object v4

    .line 388
    check-cast v4, Landroid/widget/RelativeLayout;

    .line 389
    .line 390
    const v5, 0x7f0a032a

    .line 391
    .line 392
    .line 393
    invoke-virtual {v0, v5}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 394
    .line 395
    .line 396
    move-result-object v5

    .line 397
    check-cast v5, Landroid/widget/RelativeLayout;

    .line 398
    .line 399
    const v6, 0x7f0a032b

    .line 400
    .line 401
    .line 402
    invoke-virtual {v0, v6}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 403
    .line 404
    .line 405
    move-result-object v6

    .line 406
    check-cast v6, Landroid/widget/RelativeLayout;

    .line 407
    .line 408
    const v7, 0x7f0a032c

    .line 409
    .line 410
    .line 411
    invoke-virtual {v0, v7}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 412
    .line 413
    .line 414
    move-result-object v7

    .line 415
    check-cast v7, Landroid/widget/RelativeLayout;

    .line 416
    .line 417
    const v8, 0x7f0a032d

    .line 418
    .line 419
    .line 420
    invoke-virtual {v0, v8}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 421
    .line 422
    .line 423
    move-result-object v8

    .line 424
    check-cast v8, Landroid/widget/RelativeLayout;

    .line 425
    .line 426
    const v9, 0x7f0a032e

    .line 427
    .line 428
    .line 429
    invoke-virtual {v0, v9}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 430
    .line 431
    .line 432
    move-result-object v9

    .line 433
    check-cast v9, Landroid/widget/RelativeLayout;

    .line 434
    .line 435
    const v10, 0x7f0a032f

    .line 436
    .line 437
    .line 438
    invoke-virtual {v0, v10}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 439
    .line 440
    .line 441
    move-result-object v10

    .line 442
    check-cast v10, Landroid/widget/RelativeLayout;

    .line 443
    .line 444
    const v11, 0x7f0a0330

    .line 445
    .line 446
    .line 447
    invoke-virtual {v0, v11}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 448
    .line 449
    .line 450
    move-result-object v11

    .line 451
    check-cast v11, Landroid/widget/RelativeLayout;

    .line 452
    .line 453
    const v12, 0x7f0a0331

    .line 454
    .line 455
    .line 456
    invoke-virtual {v0, v12}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 457
    .line 458
    .line 459
    move-result-object v12

    .line 460
    check-cast v12, Landroid/widget/RelativeLayout;

    .line 461
    .line 462
    const/16 v13, 0xa

    .line 463
    .line 464
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 465
    .line 466
    .line 467
    move-result-object v13

    .line 468
    invoke-virtual {v1, v13}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 469
    .line 470
    .line 471
    const/16 v13, 0xb

    .line 472
    .line 473
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 474
    .line 475
    .line 476
    move-result-object v13

    .line 477
    invoke-virtual {v4, v13}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 478
    .line 479
    .line 480
    const/16 v13, 0xc

    .line 481
    .line 482
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 483
    .line 484
    .line 485
    move-result-object v13

    .line 486
    invoke-virtual {v5, v13}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 487
    .line 488
    .line 489
    const/16 v13, 0xd

    .line 490
    .line 491
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 492
    .line 493
    .line 494
    move-result-object v13

    .line 495
    invoke-virtual {v6, v13}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 496
    .line 497
    .line 498
    const/16 v13, 0xe

    .line 499
    .line 500
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 501
    .line 502
    .line 503
    move-result-object v13

    .line 504
    invoke-virtual {v7, v13}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 505
    .line 506
    .line 507
    const/16 v13, 0xf

    .line 508
    .line 509
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 510
    .line 511
    .line 512
    move-result-object v13

    .line 513
    invoke-virtual {v8, v13}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 514
    .line 515
    .line 516
    const/16 v13, 0x10

    .line 517
    .line 518
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 519
    .line 520
    .line 521
    move-result-object v13

    .line 522
    invoke-virtual {v9, v13}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 523
    .line 524
    .line 525
    const/16 v13, 0x11

    .line 526
    .line 527
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 528
    .line 529
    .line 530
    move-result-object v13

    .line 531
    invoke-virtual {v10, v13}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 532
    .line 533
    .line 534
    const/16 v13, 0x12

    .line 535
    .line 536
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 537
    .line 538
    .line 539
    move-result-object v13

    .line 540
    invoke-virtual {v11, v13}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 541
    .line 542
    .line 543
    const/16 v13, 0x13

    .line 544
    .line 545
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 546
    .line 547
    .line 548
    move-result-object v13

    .line 549
    invoke-virtual {v12, v13}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 550
    .line 551
    .line 552
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 553
    .line 554
    .line 555
    invoke-virtual {v4, v0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 556
    .line 557
    .line 558
    invoke-virtual {v5, v0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 559
    .line 560
    .line 561
    invoke-virtual {v6, v0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 562
    .line 563
    .line 564
    invoke-virtual {v7, v0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 565
    .line 566
    .line 567
    invoke-virtual {v8, v0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 568
    .line 569
    .line 570
    invoke-virtual {v9, v0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 571
    .line 572
    .line 573
    invoke-virtual {v10, v0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 574
    .line 575
    .line 576
    invoke-virtual {v11, v0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 577
    .line 578
    .line 579
    invoke-virtual {v12, v0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 580
    .line 581
    .line 582
    iget-object v1, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->H:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;

    .line 583
    .line 584
    if-nez v1, :cond_0

    .line 585
    .line 586
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;

    .line 587
    .line 588
    const/4 v4, 0x0

    .line 589
    invoke-direct {v1, v0, v4}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;-><init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$b;)V

    .line 590
    .line 591
    .line 592
    iput-object v1, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->H:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;

    .line 593
    .line 594
    :cond_0
    const v1, 0x7f0a058e

    .line 595
    .line 596
    .line 597
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 598
    .line 599
    .line 600
    move-result-object v1

    .line 601
    check-cast v1, Landroid/widget/ImageView;

    .line 602
    .line 603
    const v4, 0x7f0a0586

    .line 604
    .line 605
    .line 606
    invoke-virtual {v0, v4}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 607
    .line 608
    .line 609
    move-result-object v4

    .line 610
    check-cast v4, Landroid/widget/ImageView;

    .line 611
    .line 612
    const v5, 0x7f0a0587

    .line 613
    .line 614
    .line 615
    invoke-virtual {v0, v5}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 616
    .line 617
    .line 618
    move-result-object v5

    .line 619
    check-cast v5, Landroid/widget/ImageView;

    .line 620
    .line 621
    const v6, 0x7f0a058d

    .line 622
    .line 623
    .line 624
    invoke-virtual {v0, v6}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 625
    .line 626
    .line 627
    move-result-object v6

    .line 628
    check-cast v6, Landroid/widget/ImageView;

    .line 629
    .line 630
    const v7, 0x7f0a058f

    .line 631
    .line 632
    .line 633
    invoke-virtual {v0, v7}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 634
    .line 635
    .line 636
    move-result-object v7

    .line 637
    check-cast v7, Landroid/widget/ImageView;

    .line 638
    .line 639
    const v8, 0x7f0a0588

    .line 640
    .line 641
    .line 642
    invoke-virtual {v0, v8}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 643
    .line 644
    .line 645
    move-result-object v8

    .line 646
    check-cast v8, Landroid/widget/ImageView;

    .line 647
    .line 648
    const v9, 0x7f0a058a

    .line 649
    .line 650
    .line 651
    invoke-virtual {v0, v9}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 652
    .line 653
    .line 654
    move-result-object v9

    .line 655
    check-cast v9, Landroid/widget/ImageView;

    .line 656
    .line 657
    const v10, 0x7f0a0589

    .line 658
    .line 659
    .line 660
    invoke-virtual {v0, v10}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 661
    .line 662
    .line 663
    move-result-object v10

    .line 664
    check-cast v10, Landroid/widget/ImageView;

    .line 665
    .line 666
    const v11, 0x7f0a058b

    .line 667
    .line 668
    .line 669
    invoke-virtual {v0, v11}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 670
    .line 671
    .line 672
    move-result-object v11

    .line 673
    check-cast v11, Landroid/widget/ImageView;

    .line 674
    .line 675
    const v12, 0x7f0a058c

    .line 676
    .line 677
    .line 678
    invoke-virtual {v0, v12}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 679
    .line 680
    .line 681
    move-result-object v12

    .line 682
    check-cast v12, Landroid/widget/ImageView;

    .line 683
    .line 684
    iget-object v13, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->H:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;

    .line 685
    .line 686
    invoke-virtual {v1, v13}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 687
    .line 688
    .line 689
    iget-object v13, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->H:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;

    .line 690
    .line 691
    invoke-virtual {v4, v13}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 692
    .line 693
    .line 694
    iget-object v13, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->H:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;

    .line 695
    .line 696
    invoke-virtual {v5, v13}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 697
    .line 698
    .line 699
    iget-object v13, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->H:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;

    .line 700
    .line 701
    invoke-virtual {v6, v13}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 702
    .line 703
    .line 704
    iget-object v13, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->H:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;

    .line 705
    .line 706
    invoke-virtual {v7, v13}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 707
    .line 708
    .line 709
    iget-object v13, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->H:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;

    .line 710
    .line 711
    invoke-virtual {v8, v13}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 712
    .line 713
    .line 714
    iget-object v13, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->H:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;

    .line 715
    .line 716
    invoke-virtual {v9, v13}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 717
    .line 718
    .line 719
    iget-object v13, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->H:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;

    .line 720
    .line 721
    invoke-virtual {v10, v13}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 722
    .line 723
    .line 724
    iget-object v13, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->H:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;

    .line 725
    .line 726
    invoke-virtual {v11, v13}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 727
    .line 728
    .line 729
    iget-object v13, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->H:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;

    .line 730
    .line 731
    invoke-virtual {v12, v13}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 732
    .line 733
    .line 734
    const v13, 0x7f0a0598

    .line 735
    .line 736
    .line 737
    invoke-virtual {v0, v13}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 738
    .line 739
    .line 740
    move-result-object v13

    .line 741
    check-cast v13, Landroid/widget/ImageView;

    .line 742
    .line 743
    const v14, 0x7f0a0590

    .line 744
    .line 745
    .line 746
    invoke-virtual {v0, v14}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 747
    .line 748
    .line 749
    move-result-object v14

    .line 750
    check-cast v14, Landroid/widget/ImageView;

    .line 751
    .line 752
    const v15, 0x7f0a0591

    .line 753
    .line 754
    .line 755
    invoke-virtual {v0, v15}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 756
    .line 757
    .line 758
    move-result-object v15

    .line 759
    check-cast v15, Landroid/widget/ImageView;

    .line 760
    .line 761
    const v2, 0x7f0a0597

    .line 762
    .line 763
    .line 764
    invoke-virtual {v0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 765
    .line 766
    .line 767
    move-result-object v2

    .line 768
    check-cast v2, Landroid/widget/ImageView;

    .line 769
    .line 770
    const v3, 0x7f0a0599

    .line 771
    .line 772
    .line 773
    invoke-virtual {v0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 774
    .line 775
    .line 776
    move-result-object v3

    .line 777
    check-cast v3, Landroid/widget/ImageView;

    .line 778
    .line 779
    move-object/from16 v16, v12

    .line 780
    .line 781
    const v12, 0x7f0a0592

    .line 782
    .line 783
    .line 784
    invoke-virtual {v0, v12}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 785
    .line 786
    .line 787
    move-result-object v12

    .line 788
    check-cast v12, Landroid/widget/ImageView;

    .line 789
    .line 790
    move-object/from16 v17, v11

    .line 791
    .line 792
    const v11, 0x7f0a0594

    .line 793
    .line 794
    .line 795
    invoke-virtual {v0, v11}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 796
    .line 797
    .line 798
    move-result-object v11

    .line 799
    check-cast v11, Landroid/widget/ImageView;

    .line 800
    .line 801
    move-object/from16 v18, v10

    .line 802
    .line 803
    const v10, 0x7f0a0593

    .line 804
    .line 805
    .line 806
    invoke-virtual {v0, v10}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 807
    .line 808
    .line 809
    move-result-object v10

    .line 810
    check-cast v10, Landroid/widget/ImageView;

    .line 811
    .line 812
    move-object/from16 v19, v9

    .line 813
    .line 814
    const v9, 0x7f0a0595

    .line 815
    .line 816
    .line 817
    invoke-virtual {v0, v9}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 818
    .line 819
    .line 820
    move-result-object v9

    .line 821
    check-cast v9, Landroid/widget/ImageView;

    .line 822
    .line 823
    move-object/from16 v20, v8

    .line 824
    .line 825
    const v8, 0x7f0a0596

    .line 826
    .line 827
    .line 828
    invoke-virtual {v0, v8}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 829
    .line 830
    .line 831
    move-result-object v8

    .line 832
    check-cast v8, Landroid/widget/ImageView;

    .line 833
    .line 834
    move-object/from16 v21, v7

    .line 835
    .line 836
    iget-object v7, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->H:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;

    .line 837
    .line 838
    invoke-virtual {v13, v7}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 839
    .line 840
    .line 841
    iget-object v7, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->H:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;

    .line 842
    .line 843
    invoke-virtual {v14, v7}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 844
    .line 845
    .line 846
    iget-object v7, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->H:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;

    .line 847
    .line 848
    invoke-virtual {v15, v7}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 849
    .line 850
    .line 851
    iget-object v7, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->H:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;

    .line 852
    .line 853
    invoke-virtual {v2, v7}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 854
    .line 855
    .line 856
    iget-object v7, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->H:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;

    .line 857
    .line 858
    invoke-virtual {v3, v7}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 859
    .line 860
    .line 861
    iget-object v7, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->H:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;

    .line 862
    .line 863
    invoke-virtual {v12, v7}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 864
    .line 865
    .line 866
    iget-object v7, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->H:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;

    .line 867
    .line 868
    invoke-virtual {v11, v7}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 869
    .line 870
    .line 871
    iget-object v7, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->H:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;

    .line 872
    .line 873
    invoke-virtual {v10, v7}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 874
    .line 875
    .line 876
    iget-object v7, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->H:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;

    .line 877
    .line 878
    invoke-virtual {v9, v7}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 879
    .line 880
    .line 881
    iget-object v7, v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->H:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;

    .line 882
    .line 883
    invoke-virtual {v8, v7}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 884
    .line 885
    .line 886
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 887
    .line 888
    .line 889
    move-result-object v7

    .line 890
    invoke-virtual {v7}, Lcom/auraudio/music/skinloader/a;->G()Z

    .line 891
    .line 892
    .line 893
    move-result v7

    .line 894
    if-eqz v7, :cond_1

    .line 895
    .line 896
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 897
    .line 898
    .line 899
    move-result-object v7

    .line 900
    const/4 v0, 0x0

    .line 901
    invoke-virtual {v7, v1, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 902
    .line 903
    .line 904
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 905
    .line 906
    .line 907
    move-result-object v1

    .line 908
    invoke-virtual {v1, v4, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 909
    .line 910
    .line 911
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 912
    .line 913
    .line 914
    move-result-object v1

    .line 915
    invoke-virtual {v1, v5, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 916
    .line 917
    .line 918
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 919
    .line 920
    .line 921
    move-result-object v1

    .line 922
    invoke-virtual {v1, v6, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 923
    .line 924
    .line 925
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 926
    .line 927
    .line 928
    move-result-object v1

    .line 929
    move-object/from16 v7, v21

    .line 930
    .line 931
    invoke-virtual {v1, v7, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 932
    .line 933
    .line 934
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 935
    .line 936
    .line 937
    move-result-object v1

    .line 938
    move-object/from16 v4, v20

    .line 939
    .line 940
    invoke-virtual {v1, v4, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 941
    .line 942
    .line 943
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 944
    .line 945
    .line 946
    move-result-object v1

    .line 947
    move-object/from16 v4, v19

    .line 948
    .line 949
    invoke-virtual {v1, v4, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 950
    .line 951
    .line 952
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 953
    .line 954
    .line 955
    move-result-object v1

    .line 956
    move-object/from16 v4, v18

    .line 957
    .line 958
    invoke-virtual {v1, v4, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 959
    .line 960
    .line 961
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 962
    .line 963
    .line 964
    move-result-object v1

    .line 965
    move-object/from16 v4, v17

    .line 966
    .line 967
    invoke-virtual {v1, v4, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 968
    .line 969
    .line 970
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 971
    .line 972
    .line 973
    move-result-object v1

    .line 974
    move-object/from16 v4, v16

    .line 975
    .line 976
    invoke-virtual {v1, v4, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 977
    .line 978
    .line 979
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 980
    .line 981
    .line 982
    move-result-object v1

    .line 983
    invoke-virtual {v1, v13, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 984
    .line 985
    .line 986
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 987
    .line 988
    .line 989
    move-result-object v1

    .line 990
    invoke-virtual {v1, v14, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 991
    .line 992
    .line 993
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 994
    .line 995
    .line 996
    move-result-object v1

    .line 997
    invoke-virtual {v1, v15, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 998
    .line 999
    .line 1000
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 1001
    .line 1002
    .line 1003
    move-result-object v1

    .line 1004
    invoke-virtual {v1, v2, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 1005
    .line 1006
    .line 1007
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 1008
    .line 1009
    .line 1010
    move-result-object v1

    .line 1011
    invoke-virtual {v1, v3, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 1012
    .line 1013
    .line 1014
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 1015
    .line 1016
    .line 1017
    move-result-object v1

    .line 1018
    invoke-virtual {v1, v12, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 1019
    .line 1020
    .line 1021
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 1022
    .line 1023
    .line 1024
    move-result-object v1

    .line 1025
    invoke-virtual {v1, v11, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 1026
    .line 1027
    .line 1028
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 1029
    .line 1030
    .line 1031
    move-result-object v1

    .line 1032
    invoke-virtual {v1, v10, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 1033
    .line 1034
    .line 1035
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 1036
    .line 1037
    .line 1038
    move-result-object v1

    .line 1039
    invoke-virtual {v1, v9, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 1040
    .line 1041
    .line 1042
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 1043
    .line 1044
    .line 1045
    move-result-object v1

    .line 1046
    invoke-virtual {v1, v8, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 1047
    .line 1048
    .line 1049
    :cond_1
    const v0, 0x7f0a04d6

    .line 1050
    .line 1051
    .line 1052
    move-object/from16 v1, p0

    .line 1053
    .line 1054
    invoke-virtual {v1, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 1055
    .line 1056
    .line 1057
    move-result-object v0

    .line 1058
    new-instance v2, LB4/d2;

    .line 1059
    .line 1060
    invoke-direct {v2, v1}, LB4/d2;-><init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)V

    .line 1061
    .line 1062
    .line 1063
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1064
    .line 1065
    .line 1066
    const v0, 0x7f0a08f2

    .line 1067
    .line 1068
    .line 1069
    invoke-virtual {v1, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 1070
    .line 1071
    .line 1072
    move-result-object v0

    .line 1073
    new-instance v2, LB4/e2;

    .line 1074
    .line 1075
    invoke-direct {v2, v1}, LB4/e2;-><init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)V

    .line 1076
    .line 1077
    .line 1078
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1079
    .line 1080
    .line 1081
    const v0, 0x7f0a08fd

    .line 1082
    .line 1083
    .line 1084
    invoke-virtual {v1, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 1085
    .line 1086
    .line 1087
    move-result-object v0

    .line 1088
    new-instance v2, LB4/f2;

    .line 1089
    .line 1090
    invoke-direct {v2, v1}, LB4/f2;-><init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)V

    .line 1091
    .line 1092
    .line 1093
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1094
    .line 1095
    .line 1096
    const v0, 0x7f0a03d8

    .line 1097
    .line 1098
    .line 1099
    invoke-virtual {v1, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 1100
    .line 1101
    .line 1102
    move-result-object v0

    .line 1103
    new-instance v2, LB4/g2;

    .line 1104
    .line 1105
    invoke-direct {v2, v1}, LB4/g2;-><init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)V

    .line 1106
    .line 1107
    .line 1108
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1109
    .line 1110
    .line 1111
    const v0, 0x7f0a08f6

    .line 1112
    .line 1113
    .line 1114
    invoke-virtual {v1, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 1115
    .line 1116
    .line 1117
    move-result-object v0

    .line 1118
    new-instance v2, LB4/h2;

    .line 1119
    .line 1120
    invoke-direct {v2, v1}, LB4/h2;-><init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)V

    .line 1121
    .line 1122
    .line 1123
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1124
    .line 1125
    .line 1126
    return-void
.end method

.method public final synthetic j4(LP6/L1;ILcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    if-ne v0, p2, :cond_0

    .line 3
    .line 4
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->y:Lt5/G;

    .line 5
    .line 6
    check-cast p2, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 7
    .line 8
    invoke-virtual {p2}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->showSaveDataFormDialog()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, LP6/L1;->g()V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->y:Lt5/G;

    .line 16
    .line 17
    invoke-interface {p2, p3}, Lt5/G;->showEditDialog(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, LP6/L1;->g()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final synthetic k4(Landroid/view/View;)V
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
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedMSEBSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const-string v3, "KEY_MSEB"

    .line 24
    .line 25
    invoke-virtual {v2, v3}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getDataItemsFromLocal(Ljava/lang/String;)Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_0

    .line 38
    .line 39
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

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
    invoke-virtual {v4, v1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->equals(Ljava/lang/Object;)Z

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
    new-instance v0, LB4/Z1;

    .line 74
    .line 75
    invoke-direct {v0, p0, p1}, LB4/Z1;-><init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;LP6/L1;)V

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

.method public final synthetic l4(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->B4()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic m4(Landroid/view/View;)V
    .locals 0

    .line 1
    new-instance p1, LP6/l0;

    .line 2
    .line 3
    invoke-direct {p1, p0}, LP6/l0;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, p0}, LP6/l0;->W(Landroid/content/Context;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final synthetic n4(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V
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
    new-array p1, v2, [B

    .line 16
    .line 17
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->y:Lt5/G;

    .line 18
    .line 19
    check-cast v1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->getMsebDataBytes(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)[B

    .line 22
    .line 23
    .line 24
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    :goto_0
    move-object v4, p1

    .line 26
    goto :goto_1

    .line 27
    :catch_0
    move-exception v1

    .line 28
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :goto_1
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v6

    .line 36
    const-string v7, "MSEB"

    .line 37
    .line 38
    const-string v3, "hiby://plg_mseb/v1/"

    .line 39
    .line 40
    const v5, 0x7f08008a

    .line 41
    .line 42
    .line 43
    move-object v2, p0

    .line 44
    invoke-static/range {v2 .. v7}, Lcom/auraudio/music/Activity/Activity3/QrcodeActivity;->B3(Landroid/content/Context;Ljava/lang/String;[BILjava/lang/String;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public final synthetic o4(Landroid/view/View;)V
    .locals 2

    .line 1
    instance-of v0, p1, Landroid/widget/TextView;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    check-cast p1, Landroid/widget/TextView;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M:Landroid/widget/TextView;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    if-eq v0, p1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->v4(Landroid/widget/TextView;)V

    .line 15
    .line 16
    .line 17
    :cond_1
    const/4 v0, 0x1

    .line 18
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setHorizontallyScrolling(Z)V

    .line 22
    .line 23
    .line 24
    const/4 v1, -0x1

    .line 25
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setMarqueeRepeatLimit(I)V

    .line 26
    .line 27
    .line 28
    sget-object v1, Landroid/text/TextUtils$TruncateAt;->MARQUEE:Landroid/text/TextUtils$TruncateAt;

    .line 29
    .line 30
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setSelected(Z)V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M:Landroid/widget/TextView;

    .line 37
    .line 38
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x3

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne p1, v0, :cond_1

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
    if-ne p1, v1, :cond_0

    .line 18
    .line 19
    const-string p1, "result_data"

    .line 20
    .line 21
    invoke-virtual {p3, p1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->y:Lt5/G;

    .line 26
    .line 27
    if-eqz p2, :cond_0

    .line 28
    .line 29
    invoke-interface {p2, p1}, Lt5/G;->onQrcodeDecoded(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void

    .line 33
    :cond_1
    const/16 v0, 0x8

    .line 34
    .line 35
    if-ne p1, v0, :cond_3

    .line 36
    .line 37
    if-nez p3, :cond_2

    .line 38
    .line 39
    return-void

    .line 40
    :cond_2
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-static {p0, p1}, Ll7/a;->b(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    new-instance p3, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$i;

    .line 53
    .line 54
    invoke-direct {p3, p0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$i;-><init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p2, p1, p3}, Lcom/auraudio/music/qr/QrManager;->decodeQrcode(Ljava/lang/String;Lcom/auraudio/music/qr/QrManager$OnDecodeCallback;)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_3
    const/16 v0, 0x8ad

    .line 62
    .line 63
    if-ne p1, v0, :cond_5

    .line 64
    .line 65
    if-nez p3, :cond_4

    .line 66
    .line 67
    return-void

    .line 68
    :cond_4
    const-string p1, "selectedSoundEffectConfig"

    .line 69
    .line 70
    invoke-virtual {p3, p1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    check-cast p1, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 75
    .line 76
    iput-boolean v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->Q:Z

    .line 77
    .line 78
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->y:Lt5/G;

    .line 79
    .line 80
    invoke-interface {p2, p1}, Lt5/G;->importDataToLocal(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 81
    .line 82
    .line 83
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    new-instance p2, LB4/b2;

    .line 92
    .line 93
    invoke-direct {p2, p0}, LB4/b2;-><init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)V

    .line 94
    .line 95
    .line 96
    const-wide/16 v0, 0x3e8

    .line 97
    .line 98
    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :cond_5
    :try_start_0
    invoke-static {p1, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->onActivityResult(IILandroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :catch_0
    move-exception p1

    .line 107
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 108
    .line 109
    .line 110
    :goto_0
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0a03d8

    .line 6
    .line 7
    .line 8
    if-eq p1, v0, :cond_1

    .line 9
    .line 10
    const v0, 0x7f0a03e9

    .line 11
    .line 12
    .line 13
    if-eq p1, v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->y:Lt5/G;

    .line 17
    .line 18
    invoke-interface {p1}, Lt5/G;->saveAllProgressDataToLocal()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    new-instance p1, LP6/l0;

    .line 26
    .line 27
    invoke-direct {p1, p0}, LP6/l0;-><init>(Landroid/content/Context;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, p0}, LP6/l0;->W(Landroid/content/Context;)V

    .line 31
    .line 32
    .line 33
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
    const p1, 0x7f0d0060

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->initView()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->b4()V

    .line 23
    .line 24
    .line 25
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->initData()V

    .line 26
    .line 27
    .line 28
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->notifyRoonNotSupport(Landroid/app/Activity;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsOpenMmqFunction()Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_1

    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->a4()V

    .line 48
    .line 49
    .line 50
    :cond_1
    const p1, 0x7f0a09e9

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->y:Lt5/G;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/G;->OnActivityDestory()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->z:Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->removeMusicChangeLisenner(Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;)V

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/tools/MsebViewUtils;->getInstance()Lcom/auraudio/music/tools/MsebViewUtils;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/tools/MsebViewUtils;->removeMsebViewUtilsLisenter()V

    .line 20
    .line 21
    .line 22
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->y:Lt5/G;

    .line 5
    .line 6
    invoke-interface {v0}, Lt5/G;->saveAllProgressDataToLocal()V

    .line 7
    .line 8
    .line 9
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/auraudio/music/Activity/BaseActivity;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->y:Lt5/G;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lt5/G;->saveTempData()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onResume()V
    .locals 4

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const-string v1, "Mseb_is_open"

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-virtual {v0, v1, p0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->k:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {v1, v0}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 20
    .line 21
    .line 22
    :cond_0
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$j;

    .line 27
    .line 28
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$j;-><init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Lcom/auraudio/music/qr/QrManager;->setOnDecodeCallback(Lcom/auraudio/music/qr/QrManager$OnDecodeCallback;)V

    .line 32
    .line 33
    .line 34
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedMSEBSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    new-instance v2, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$a;

    .line 53
    .line 54
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$a;-><init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)V

    .line 55
    .line 56
    .line 57
    const-string v3, "KEY_MSEB"

    .line 58
    .line 59
    invoke-virtual {v1, v3, v0, v2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getPluginDataValue(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/reflect/TypeToken;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;

    .line 64
    .line 65
    if-eqz v0, :cond_1

    .line 66
    .line 67
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->y:Lt5/G;

    .line 68
    .line 69
    check-cast v1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 70
    .line 71
    iget-object v2, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 72
    .line 73
    iget-object v0, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->datalist:Ljava/util/List;

    .line 74
    .line 75
    invoke-virtual {v1, v2, v0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->importMseb(Ljava/lang/String;Ljava/util/List;)V

    .line 76
    .line 77
    .line 78
    :cond_1
    return-void
.end method

.method public onStop()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStop()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->E:Lcom/auraudio/music/tools/MsebViewUtils$MsebViewUtilsLisenter;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$h;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$h;-><init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->E:Lcom/auraudio/music/tools/MsebViewUtils$MsebViewUtilsLisenter;

    .line 11
    .line 12
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/MsebViewUtils;->getInstance()Lcom/auraudio/music/tools/MsebViewUtils;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->E:Lcom/auraudio/music/tools/MsebViewUtils$MsebViewUtilsLisenter;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/MsebViewUtils;->setOnMsebViewUtilsLisenter(Lcom/auraudio/music/tools/MsebViewUtils$MsebViewUtilsLisenter;)Lcom/auraudio/music/tools/MsebViewUtils;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->k:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 23
    .line 24
    invoke-virtual {v1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->y:Lt5/G;

    .line 29
    .line 30
    invoke-interface {v2}, Lt5/G;->getmDatalist()Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v0, p1, p2, v1, v2}, Lcom/auraudio/music/tools/MsebViewUtils;->onTouchEventPase(Landroid/view/View;Landroid/view/MotionEvent;ZLjava/util/List;)Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    return p1
.end method

.method public final synthetic p4()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->Q:Z

    .line 3
    .line 4
    return-void
.end method

.method public final synthetic q4(Landroid/widget/TextView;Ljava/lang/String;Lcom/auraudio/music/ui/view/SeekView;I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->y:Lt5/G;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->isFromReset()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {p0, p3, p4, p1, p2}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->t4(Lcom/auraudio/music/ui/view/SeekView;ILandroid/widget/TextView;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final synthetic r4(Ljava/lang/String;)V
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
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->y:Lt5/G;

    .line 15
    .line 16
    instance-of v0, p1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    check-cast p1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->showImportExportDialog()V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void

    .line 26
    :cond_1
    const v0, 0x7f130327

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    const-string p1, "android.permission.CAMERA"

    .line 40
    .line 41
    filled-new-array {p1}, [Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    const/4 p1, 0x0

    .line 46
    aget-object p1, v2, p1

    .line 47
    .line 48
    invoke-static {p0, p1}, LJ/d;->checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_2

    .line 53
    .line 54
    new-instance v0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;

    .line 55
    .line 56
    invoke-direct {v0, p0}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;-><init>(Landroid/app/Activity;)V

    .line 57
    .line 58
    .line 59
    const p1, 0x7f1304f8

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    const p1, 0x7f130509

    .line 67
    .line 68
    .line 69
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    new-instance v5, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$d;

    .line 74
    .line 75
    invoke-direct {v5, p0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$d;-><init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)V

    .line 76
    .line 77
    .line 78
    move-object v1, p0

    .line 79
    invoke-virtual/range {v0 .. v5}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->checkPermissionsAndAcquire(Landroid/app/Activity;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :cond_2
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    const/4 v0, 0x3

    .line 88
    invoke-virtual {p1, p0, v0}, Lcom/auraudio/music/qr/QrManager;->startScan(Landroid/app/Activity;I)V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :cond_3
    const v0, 0x7f130325

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    if-eqz p1, :cond_4

    .line 104
    .line 105
    new-instance p1, Landroid/content/Intent;

    .line 106
    .line 107
    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 108
    .line 109
    .line 110
    const-string v0, "android.intent.action.PICK"

    .line 111
    .line 112
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 113
    .line 114
    .line 115
    const-string v0, "image/*"

    .line 116
    .line 117
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 118
    .line 119
    .line 120
    const/16 v0, 0x8

    .line 121
    .line 122
    :try_start_0
    invoke-virtual {p0, p1, v0}, Landroidx/activity/ComponentActivity;->startActivityForResult(Landroid/content/Intent;I)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 123
    .line 124
    .line 125
    goto :goto_0

    .line 126
    :catchall_0
    move-exception p1

    .line 127
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 128
    .line 129
    .line 130
    goto :goto_0

    .line 131
    :catch_0
    move-exception p1

    .line 132
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    const v1, 0x7f130485

    .line 137
    .line 138
    .line 139
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 143
    .line 144
    .line 145
    :cond_4
    :goto_0
    return-void
.end method

.method public final synthetic s4(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->K:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    const v0, 0x7f0a08fe

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroid/widget/TextView;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final t4(Lcom/auraudio/music/ui/view/SeekView;ILandroid/widget/TextView;Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    const-string v1, ":"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 22
    .line 23
    .line 24
    iget-object p3, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->y:Lt5/G;

    .line 25
    .line 26
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Ljava/lang/Integer;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-interface {p3, v0, p2}, Lt5/G;->setData(II)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Lcom/auraudio/music/ui/view/SeekView;->h()Z

    .line 40
    .line 41
    .line 42
    move-result p3

    .line 43
    if-eqz p3, :cond_0

    .line 44
    .line 45
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->T3()V

    .line 46
    .line 47
    .line 48
    :cond_0
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/Util;->isTalkbackEnabled(Landroid/content/Context;)Z

    .line 49
    .line 50
    .line 51
    move-result p3

    .line 52
    if-eqz p3, :cond_1

    .line 53
    .line 54
    new-instance p3, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    invoke-virtual {p1, p2}, Landroid/view/View;->announceForAccessibility(Ljava/lang/CharSequence;)V

    .line 70
    .line 71
    .line 72
    :cond_1
    iget-boolean p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->Q:Z

    .line 73
    .line 74
    if-nez p1, :cond_2

    .line 75
    .line 76
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->k:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 77
    .line 78
    const/4 p2, 0x1

    .line 79
    invoke-virtual {p1, p2}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 80
    .line 81
    .line 82
    :cond_2
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-virtual {p1}, Lcom/auraudio/music/tools/MmqStateTools;->currentMusicIsMMq()Z

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    if-eqz p1, :cond_3

    .line 91
    .line 92
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    const p2, 0x7f1303e3

    .line 97
    .line 98
    .line 99
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    :cond_3
    return-void
.end method

.method public final u4(Z)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "Mseb_is_open"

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
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->y:Lt5/G;

    .line 17
    .line 18
    invoke-interface {p1}, Lt5/G;->saveAllProgressDataToLocal()V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->k:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 22
    .line 23
    invoke-virtual {p1, v2}, Lcom/kyleduo/switchbutton/SwitchButton;->setCheckedNoEvent(Z)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->U3()V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->y:Lt5/G;

    .line 31
    .line 32
    invoke-interface {p1}, Lt5/G;->setAllDataToNative()V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->k:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 36
    .line 37
    const/4 v0, 0x1

    .line 38
    invoke-virtual {p1, v0}, Lcom/kyleduo/switchbutton/SwitchButton;->setCheckedNoEvent(Z)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->V3()V

    .line 42
    .line 43
    .line 44
    :cond_1
    :goto_0
    return-void
.end method

.method public final v4(Landroid/widget/TextView;)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 3
    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setHorizontallyScrolling(Z)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    .line 10
    .line 11
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setSelected(Z)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final w4(ILjava/lang/Integer;)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->w:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/auraudio/music/ui/view/SeekView;

    .line 8
    .line 9
    const/4 p2, 0x0

    .line 10
    invoke-virtual {p1, p2}, Lcom/auraudio/music/ui/view/SeekView;->setProgress(I)V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->T3()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final x4(ILjava/lang/Integer;)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->w:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/auraudio/music/ui/view/SeekView;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/ui/view/SeekView;->getProgress()I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    add-int/lit8 p2, p2, -0x1

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Lcom/auraudio/music/ui/view/SeekView;->setProgress(I)V

    .line 16
    .line 17
    .line 18
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->T3()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final z4(ILjava/lang/Integer;)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->w:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/auraudio/music/ui/view/SeekView;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/ui/view/SeekView;->getProgress()I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    add-int/lit8 p2, p2, 0x1

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Lcom/auraudio/music/ui/view/SeekView;->setProgress(I)V

    .line 16
    .line 17
    .line 18
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->T3()V

    .line 19
    .line 20
    .line 21
    return-void
.end method
