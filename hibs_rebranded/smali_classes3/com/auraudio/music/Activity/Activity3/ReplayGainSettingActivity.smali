.class public Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity$b;,
        Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity$c;,
        Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity$d;
    }
.end annotation


# instance fields
.field public a:Landroid/widget/ListView;

.field public b:Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity$b;

.field public c:Landroid/widget/SeekBar;

.field public d:Landroid/view/View;

.field public e:Landroid/view/View;

.field public f:Landroid/widget/TextView;

.field public g:Landroid/widget/ImageView;

.field public h:Landroid/os/Handler;

.field public i:[Ljava/lang/String;

.field public j:D

.field public k:I

.field public l:I

.field public m:I

.field public n:I

.field public o:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->k:I

    .line 6
    .line 7
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->l:I

    .line 8
    .line 9
    const/4 v0, -0x1

    .line 10
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->m:I

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->n:I

    .line 14
    .line 15
    const/4 v0, 0x2

    .line 16
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->o:I

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;)I
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->K3()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic B3(Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;)[I
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->I3()[I

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic C3(Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;Landroid/content/Context;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->U3(Landroid/content/Context;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic D3(Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->T3(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E3(Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->S3(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic F3(Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;I)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->R3(I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private I3()[I
    .locals 1

    .line 1
    const/4 v0, 0x0

    return-object v0
.end method

.method private J3()Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->L3()[Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    array-length v2, v0

    .line 11
    const/4 v3, 0x0

    .line 12
    :goto_0
    if-ge v3, v2, :cond_0

    .line 13
    .line 14
    aget-object v4, v0, v3

    .line 15
    .line 16
    invoke-static {p0, v4}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->N3(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    add-int/lit8 v3, v3, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-object v1
.end method

.method private K3()I
    .locals 4

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/ReplayGainUtil;->getSettings(Landroid/content/Context;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->L3()[Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    array-length v3, v3

    .line 12
    if-ge v1, v3, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->L3()[Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    aget-object v3, v3, v1

    .line 19
    .line 20
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_0

    .line 25
    .line 26
    move v2, v1

    .line 27
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return v2
.end method

.method public static M3(Landroid/content/Context;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/ReplayGainUtil;->getSettings(Landroid/content/Context;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, v0}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->N3(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static N3(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, -0x1

    .line 9
    sparse-switch v0, :sswitch_data_0

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :sswitch_0
    const-string v0, "SA_IMETA_ALBUM_GAIN"

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v1, 0x2

    .line 23
    goto :goto_0

    .line 24
    :sswitch_1
    const-string v0, "Disabled"

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-nez p1, :cond_1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v1, 0x1

    .line 34
    goto :goto_0

    .line 35
    :sswitch_2
    const-string v0, "SA_IMETA_TRACK_GAIN"

    .line 36
    .line 37
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-nez p1, :cond_2

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    const/4 v1, 0x0

    .line 45
    :goto_0
    packed-switch v1, :pswitch_data_0

    .line 46
    .line 47
    .line 48
    const-string p0, ""

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :pswitch_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    const p1, 0x7f130593

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    goto :goto_1

    .line 63
    :pswitch_1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    const p1, 0x7f13049a

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    goto :goto_1

    .line 75
    :pswitch_2
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    const p1, 0x7f130594

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    :goto_1
    return-object p0

    .line 87
    :sswitch_data_0
    .sparse-switch
        -0x638e750b -> :sswitch_2
        0x14009e9c -> :sswitch_1
        0x24de9451 -> :sswitch_0
    .end sparse-switch

    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private static synthetic Q3(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private U3(Landroid/content/Context;I)V
    .locals 3

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f140154

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x5d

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
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 16
    .line 17
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->J3()Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-interface {v2, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Ljava/lang/CharSequence;

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 28
    .line 29
    .line 30
    new-instance v1, Landroid/widget/TextView;

    .line 31
    .line 32
    invoke-direct {v1, p1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 33
    .line 34
    .line 35
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->I3()[I

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    aget p2, v2, p2

    .line 40
    .line 41
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    invoke-virtual {v1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 46
    .line 47
    .line 48
    const/high16 p2, 0x41200000    # 10.0f

    .line 49
    .line 50
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    invoke-virtual {v1, p1, p1, p1, p1}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 55
    .line 56
    .line 57
    const/4 p1, 0x0

    .line 58
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 59
    .line 60
    .line 61
    const/high16 p1, 0x41700000    # 15.0f

    .line 62
    .line 63
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 64
    .line 65
    .line 66
    const/4 p1, -0x1

    .line 67
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, v1}, LP6/A;->p(Landroid/view/View;)V

    .line 71
    .line 72
    .line 73
    iget-object p1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 74
    .line 75
    new-instance p2, LB4/g3;

    .line 76
    .line 77
    invoke-direct {p2, v0}, LB4/g3;-><init>(LP6/A;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0}, LP6/A;->show()V

    .line 84
    .line 85
    .line 86
    return-void
.end method

.method private synthetic lambda$onCreate$0(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u3(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->Q3(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private updateUI()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->b:Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity$b;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->a4()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->Y3()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->Z3()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->P3(I)V

    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->lambda$onCreate$0(Z)V

    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;)[Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->L3()[Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->V3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->updateUI()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final G3(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->h:Landroid/os/Handler;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/os/Handler;

    .line 6
    .line 7
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->h:Landroid/os/Handler;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->h:Landroid/os/Handler;

    .line 13
    .line 14
    new-instance v1, LB4/f3;

    .line 15
    .line 16
    invoke-direct {v1, p0, p1}, LB4/f3;-><init>(Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;I)V

    .line 17
    .line 18
    .line 19
    const-wide/16 v2, 0x14

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final H3(I)I
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ReplayGainUtil;->getReplayGainFixValueProgressSum()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/2addr p1, v0

    .line 6
    return p1
.end method

.method public final L3()[Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->i:[Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "SA_IMETA_ALBUM_GAIN"

    .line 6
    .line 7
    const-string v1, "Disabled"

    .line 8
    .line 9
    const-string v2, "SA_IMETA_TRACK_GAIN"

    .line 10
    .line 11
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->i:[Ljava/lang/String;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->i:[Ljava/lang/String;

    .line 18
    .line 19
    return-object v0
.end method

.method public final O3()V
    .locals 3

    .line 1
    const v0, 0x7f0a01f2

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->e:Landroid/view/View;

    .line 9
    .line 10
    const v0, 0x7f0a0788

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Landroid/widget/SeekBar;

    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->c:Landroid/widget/SeekBar;

    .line 20
    .line 21
    const v0, 0x7f0a01d1

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->d:Landroid/view/View;

    .line 29
    .line 30
    const v0, 0x7f0a0924

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Landroid/widget/TextView;

    .line 38
    .line 39
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->f:Landroid/widget/TextView;

    .line 40
    .line 41
    const v0, 0x7f0a0407

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Landroid/widget/ImageView;

    .line 49
    .line 50
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->g:Landroid/widget/ImageView;

    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->c:Landroid/widget/SeekBar;

    .line 53
    .line 54
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ReplayGainUtil;->getReplayGainFixValueProgressSum()I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->c:Landroid/widget/SeekBar;

    .line 62
    .line 63
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity$d;

    .line 64
    .line 65
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity$d;-><init>(Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v1}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 69
    .line 70
    .line 71
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->c:Landroid/widget/SeekBar;

    .line 76
    .line 77
    const/4 v2, 0x1

    .line 78
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->l0(Landroid/widget/SeekBar;Z)V

    .line 79
    .line 80
    .line 81
    return-void
.end method

.method public final synthetic P3(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->W3(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final R3(I)I
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ReplayGainUtil;->getReplayGainFixValueProgressSum()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sub-int/2addr p1, v0

    .line 6
    return p1
.end method

.method public final S3(I)V
    .locals 5

    .line 1
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    .line 2
    .line 3
    const/4 v1, -0x2

    .line 4
    invoke-direct {v0, v1, v1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->c:Landroid/widget/SeekBar;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/widget/ProgressBar;->getMax()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    div-int/lit8 v1, v1, 0x2

    .line 14
    .line 15
    if-ge p1, v1, :cond_0

    .line 16
    .line 17
    iget-wide v1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->j:D

    .line 18
    .line 19
    int-to-double v3, p1

    .line 20
    mul-double v1, v1, v3

    .line 21
    .line 22
    double-to-int p1, v1

    .line 23
    iput p1, v0, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 24
    .line 25
    iget p1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->m:I

    .line 26
    .line 27
    iget v1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->n:I

    .line 28
    .line 29
    if-eq p1, v1, :cond_1

    .line 30
    .line 31
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->g:Landroid/widget/ImageView;

    .line 36
    .line 37
    const v2, 0x7f080496

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 41
    .line 42
    .line 43
    iget p1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->n:I

    .line 44
    .line 45
    iput p1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->m:I

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    iget-wide v1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->j:D

    .line 49
    .line 50
    int-to-double v3, p1

    .line 51
    mul-double v1, v1, v3

    .line 52
    .line 53
    double-to-int p1, v1

    .line 54
    iget v1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->l:I

    .line 55
    .line 56
    sub-int/2addr p1, v1

    .line 57
    iput p1, v0, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 58
    .line 59
    iget p1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->m:I

    .line 60
    .line 61
    iget v1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->o:I

    .line 62
    .line 63
    if-eq p1, v1, :cond_1

    .line 64
    .line 65
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->g:Landroid/widget/ImageView;

    .line 70
    .line 71
    const v2, 0x7f080497

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 75
    .line 76
    .line 77
    iget p1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->o:I

    .line 78
    .line 79
    iput p1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->m:I

    .line 80
    .line 81
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->d:Landroid/view/View;

    .line 82
    .line 83
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 84
    .line 85
    .line 86
    return-void
.end method

.method public final T3(I)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->R3(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string p1, ""

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->f:Landroid/widget/TextView;

    .line 23
    .line 24
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->f:Landroid/widget/TextView;

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Landroid/view/View;->announceForAccessibility(Ljava/lang/CharSequence;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final V3()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-string v0, "null"

    .line 15
    .line 16
    :goto_0
    invoke-static {p0, v0}, Lcom/auraudio/music/smartplayer/utils/ReplayGainUtil;->startSettings(Landroid/content/Context;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final W3(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->X3()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->k:I

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->G3(I)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->S3(I)V

    .line 13
    .line 14
    .line 15
    :goto_0
    return-void
.end method

.method public final X3()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->k:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->c:Landroid/widget/SeekBar;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->k:I

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->d:Landroid/view/View;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->l:I

    .line 21
    .line 22
    iget v0, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->k:I

    .line 23
    .line 24
    const/high16 v1, 0x41f00000    # 30.0f

    .line 25
    .line 26
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    sub-int/2addr v0, v1

    .line 31
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ReplayGainUtil;->getReplayGainFixValueProgressSum()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    div-int/2addr v0, v1

    .line 36
    int-to-double v0, v0

    .line 37
    iput-wide v0, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->j:D

    .line 38
    .line 39
    return-void
.end method

.method public final Y3()V
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/ReplayGainUtil;->getDefaultGainValue(Landroid/content/Context;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->H3(I)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->W3(I)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->c:Landroid/widget/SeekBar;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final Z3()V
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/ReplayGainUtil;->getDefaultGainValue(Landroid/content/Context;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v0, ""

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->f:Landroid/widget/TextView;

    .line 23
    .line 24
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->f:Landroid/widget/TextView;

    .line 28
    .line 29
    invoke-virtual {v1, v0}, Landroid/view/View;->announceForAccessibility(Ljava/lang/CharSequence;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final a4()V
    .locals 4

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/ReplayGainUtil;->getSettings(Landroid/content/Context;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, -0x1

    .line 14
    sparse-switch v1, :sswitch_data_0

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :sswitch_0
    const-string v1, "SA_IMETA_ALBUM_GAIN"

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v3, 0x2

    .line 28
    goto :goto_0

    .line 29
    :sswitch_1
    const-string v1, "Disabled"

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v3, 0x1

    .line 39
    goto :goto_0

    .line 40
    :sswitch_2
    const-string v1, "SA_IMETA_TRACK_GAIN"

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_2

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    const/4 v3, 0x0

    .line 50
    :goto_0
    packed-switch v3, :pswitch_data_0

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :pswitch_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->e:Landroid/view/View;

    .line 55
    .line 56
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :pswitch_1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->e:Landroid/view/View;

    .line 61
    .line 62
    const/16 v1, 0x8

    .line 63
    .line 64
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :pswitch_2
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->e:Landroid/view/View;

    .line 69
    .line 70
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 71
    .line 72
    .line 73
    :goto_1
    return-void

    .line 74
    nop

    .line 75
    :sswitch_data_0
    .sparse-switch
        -0x638e750b -> :sswitch_2
        0x14009e9c -> :sswitch_1
        0x24de9451 -> :sswitch_0
    .end sparse-switch

    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d0052

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    const p1, 0x7f0a07d2

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 18
    .line 19
    new-instance v0, LB4/h3;

    .line 20
    .line 21
    invoke-direct {v0, p0}, LB4/h3;-><init>(Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 25
    .line 26
    .line 27
    const p1, 0x7f0a094a

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Landroid/widget/TextView;

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const v1, 0x7f130592

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 48
    .line 49
    .line 50
    const v0, 0x7f0a03e9

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    check-cast v0, Landroid/widget/ImageButton;

    .line 58
    .line 59
    const/4 v1, 0x1

    .line 60
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 61
    .line 62
    .line 63
    const v1, 0x7f1300fa

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 71
    .line 72
    .line 73
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity$a;

    .line 74
    .line 75
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity$a;-><init>(Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 79
    .line 80
    .line 81
    const v1, 0x7f0a04b2

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    check-cast v1, Landroid/widget/ListView;

    .line 89
    .line 90
    iput-object v1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->a:Landroid/widget/ListView;

    .line 91
    .line 92
    const/4 v2, 0x0

    .line 93
    invoke-virtual {v1, v2}, Landroid/widget/ListView;->setDivider(Landroid/graphics/drawable/Drawable;)V

    .line 94
    .line 95
    .line 96
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity$b;

    .line 97
    .line 98
    invoke-direct {v1, p0, p0}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity$b;-><init>(Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;Landroid/content/Context;)V

    .line 99
    .line 100
    .line 101
    iput-object v1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->b:Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity$b;

    .line 102
    .line 103
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->J3()Ljava/util/List;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    invoke-virtual {v1, v2}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity$b;->b(Ljava/util/List;)V

    .line 108
    .line 109
    .line 110
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->a:Landroid/widget/ListView;

    .line 111
    .line 112
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->b:Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity$b;

    .line 113
    .line 114
    invoke-virtual {v1, v2}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 115
    .line 116
    .line 117
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->a:Landroid/widget/ListView;

    .line 118
    .line 119
    new-instance v2, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity$c;

    .line 120
    .line 121
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity$c;-><init>(Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v1, v2}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->O3()V

    .line 128
    .line 129
    .line 130
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 131
    .line 132
    .line 133
    move-result v1

    .line 134
    if-eqz v1, :cond_0

    .line 135
    .line 136
    const/4 v1, 0x0

    .line 137
    invoke-virtual {p1, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 141
    .line 142
    .line 143
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->c:Landroid/widget/SeekBar;

    .line 144
    .line 145
    invoke-virtual {p0, p1, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 146
    .line 147
    .line 148
    :cond_0
    const p1, 0x7f0a01ec

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 156
    .line 157
    .line 158
    return-void
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onResume()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->updateUI()V

    .line 5
    .line 6
    .line 7
    return-void
.end method
