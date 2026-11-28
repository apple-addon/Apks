.class public Lcom/auraudio/music/Activity/SamplingFrequencyActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/SamplingFrequencyActivity$d;,
        Lcom/auraudio/music/Activity/SamplingFrequencyActivity$e;,
        Lcom/auraudio/music/Activity/SamplingFrequencyActivity$f;
    }
.end annotation


# static fields
.field public static final g:Ljava/lang/String; = "isforcerateenable_befor_mmq_disable"

.field public static final h:Ljava/lang/String; = "closeForceRate"


# instance fields
.field public a:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public b:Landroid/widget/ListView;

.field public c:Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;

.field public d:Lcom/kyleduo/switchbutton/SwitchButton;

.field public e:Lcom/auraudio/music/Activity/SamplingFrequencyActivity$d;

.field public f:Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$d;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$d;-><init>(Lcom/auraudio/music/Activity/SamplingFrequencyActivity;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->e:Lcom/auraudio/music/Activity/SamplingFrequencyActivity$d;

    .line 10
    .line 11
    return-void
.end method

.method private B3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->f:Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$c;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$c;-><init>(Lcom/auraudio/music/Activity/SamplingFrequencyActivity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->f:Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;

    .line 11
    .line 12
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->f:Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->setPlayMusicChangeLisener(Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private D3(Z)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->isForceRateEnable()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->z3()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->C3(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    :goto_0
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

.method public static synthetic u3(Lcom/auraudio/music/Activity/SamplingFrequencyActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->lambda$onCreate$0(Z)V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/SamplingFrequencyActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->D3(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/SamplingFrequencyActivity;)Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->c:Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/SamplingFrequencyActivity;)Landroid/widget/ListView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->b:Landroid/widget/ListView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/SamplingFrequencyActivity;Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->A3(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final A3(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->c:Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    return-void

    .line 9
    :cond_1
    :try_start_0
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->getForceRate()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_2

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->getSupportRateList()[I

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    array-length v1, v0

    .line 22
    if-lez v1, :cond_2

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    aget v2, v0, v1

    .line 26
    .line 27
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    iget-object v3, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->c:Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;

    .line 32
    .line 33
    invoke-virtual {v3, v2}, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;->setSelect(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    aget v0, v0, v1

    .line 37
    .line 38
    invoke-virtual {p1, v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->forceSampleRate(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :catch_0
    move-exception p1

    .line 43
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 44
    .line 45
    .line 46
    :cond_2
    :goto_0
    return-void
.end method

.method public C3(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->getForceRate()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->d:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-virtual {v1, v2}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->b:Landroid/widget/ListView;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->getSupportRateList()[I

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iget-object v1, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->c:Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;

    .line 22
    .line 23
    invoke-virtual {v1, p1}, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;->setUseSampling([I)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->c:Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;

    .line 27
    .line 28
    new-instance v1, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v0, ""

    .line 37
    .line 38
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;->setSelect(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->c:Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;

    .line 49
    .line 50
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 6

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d0055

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
    new-instance v0, Lcom/auraudio/music/Activity/d3;

    .line 20
    .line 21
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/d3;-><init>(Lcom/auraudio/music/Activity/SamplingFrequencyActivity;)V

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
    const v1, 0x7f1305b7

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
    const p1, 0x7f0a03e9

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    check-cast p1, Landroid/widget/ImageButton;

    .line 58
    .line 59
    const/4 v0, 0x1

    .line 60
    invoke-virtual {p1, v0}, Landroid/view/View;->setImportantForAccessibility(I)V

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
    invoke-virtual {p1, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 71
    .line 72
    .line 73
    new-instance v1, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$a;

    .line 74
    .line 75
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$a;-><init>(Lcom/auraudio/music/Activity/SamplingFrequencyActivity;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 79
    .line 80
    .line 81
    const v1, 0x7f0a02d5

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    check-cast v1, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 89
    .line 90
    iput-object v1, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->a:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 91
    .line 92
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    iput-object v1, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->d:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 97
    .line 98
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    invoke-virtual {v1}, Lcom/hiby/music/sdk/MediaPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    const/4 v2, 0x0

    .line 107
    if-eqz v1, :cond_0

    .line 108
    .line 109
    invoke-virtual {v1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->isForceRateEnable()Z

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    goto :goto_0

    .line 114
    :cond_0
    const/4 v3, 0x0

    .line 115
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    invoke-virtual {v4}, Lcom/auraudio/music/tools/MmqStateTools;->currentMusicIsMMq()Z

    .line 120
    .line 121
    .line 122
    move-result v4

    .line 123
    iget-object v5, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->d:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 124
    .line 125
    if-eqz v3, :cond_1

    .line 126
    .line 127
    if-nez v4, :cond_1

    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_1
    const/4 v0, 0x0

    .line 131
    :goto_1
    invoke-virtual {v5, v0}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 132
    .line 133
    .line 134
    iget-object v0, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->d:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 135
    .line 136
    new-instance v4, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$e;

    .line 137
    .line 138
    invoke-direct {v4, p0}, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$e;-><init>(Lcom/auraudio/music/Activity/SamplingFrequencyActivity;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v0, v4}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 142
    .line 143
    .line 144
    const v0, 0x7f0a0757

    .line 145
    .line 146
    .line 147
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    check-cast v0, Landroid/widget/ListView;

    .line 152
    .line 153
    iput-object v0, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->b:Landroid/widget/ListView;

    .line 154
    .line 155
    if-eqz v3, :cond_2

    .line 156
    .line 157
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 158
    .line 159
    .line 160
    goto :goto_2

    .line 161
    :cond_2
    const/4 v3, 0x4

    .line 162
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 163
    .line 164
    .line 165
    :goto_2
    new-array v0, v2, [I

    .line 166
    .line 167
    if-eqz v1, :cond_3

    .line 168
    .line 169
    invoke-virtual {v1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->getSupportRateList()[I

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    :cond_3
    new-instance v3, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;

    .line 174
    .line 175
    invoke-direct {v3, p0}, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;-><init>(Landroid/content/Context;)V

    .line 176
    .line 177
    .line 178
    iput-object v3, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->c:Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;

    .line 179
    .line 180
    invoke-virtual {v3, v0}, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;->setUseSampling([I)V

    .line 181
    .line 182
    .line 183
    iget-object v0, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->c:Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;

    .line 184
    .line 185
    new-instance v3, Ljava/lang/StringBuilder;

    .line 186
    .line 187
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->getForceRate()I

    .line 191
    .line 192
    .line 193
    move-result v1

    .line 194
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    const-string v1, ""

    .line 198
    .line 199
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;->setSelect(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    iget-object v0, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->b:Landroid/widget/ListView;

    .line 210
    .line 211
    iget-object v1, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->c:Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;

    .line 212
    .line 213
    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 214
    .line 215
    .line 216
    iget-object v0, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->b:Landroid/widget/ListView;

    .line 217
    .line 218
    new-instance v1, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$f;

    .line 219
    .line 220
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$f;-><init>(Lcom/auraudio/music/Activity/SamplingFrequencyActivity;)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 224
    .line 225
    .line 226
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    iget-object v1, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->e:Lcom/auraudio/music/Activity/SamplingFrequencyActivity$d;

    .line 231
    .line 232
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->addMediaEventListener(Lcom/hiby/music/sdk/MediaPlayer$MediaEventListener;)V

    .line 233
    .line 234
    .line 235
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 236
    .line 237
    .line 238
    move-result v0

    .line 239
    if-eqz v0, :cond_4

    .line 240
    .line 241
    invoke-virtual {p0, p1, v2}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 242
    .line 243
    .line 244
    new-instance v0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$b;

    .line 245
    .line 246
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$b;-><init>(Lcom/auraudio/music/Activity/SamplingFrequencyActivity;)V

    .line 247
    .line 248
    .line 249
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    .line 250
    .line 251
    .line 252
    :cond_4
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsOpenMmqFunction()Z

    .line 253
    .line 254
    .line 255
    move-result p1

    .line 256
    if-eqz p1, :cond_5

    .line 257
    .line 258
    invoke-direct {p0}, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->B3()V

    .line 259
    .line 260
    .line 261
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 262
    .line 263
    .line 264
    move-result-object p1

    .line 265
    invoke-virtual {p1}, Lcom/auraudio/music/tools/MmqStateTools;->getCurrentPlayIsMmq()Z

    .line 266
    .line 267
    .line 268
    move-result p1

    .line 269
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->D3(Z)V

    .line 270
    .line 271
    .line 272
    :cond_5
    const p1, 0x7f0a01ec

    .line 273
    .line 274
    .line 275
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 276
    .line 277
    .line 278
    move-result-object p1

    .line 279
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 280
    .line 281
    .line 282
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
    iget-object v1, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->e:Lcom/auraudio/music/Activity/SamplingFrequencyActivity$d;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->removeMediaEventListener(Lcom/hiby/music/sdk/MediaPlayer$MediaEventListener;)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->f:Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->removeMusicChangeLisenner(Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;)V

    .line 17
    .line 18
    .line 19
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public z3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->d:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->b:Landroid/widget/ListView;

    .line 8
    .line 9
    const/4 v1, 0x4

    .line 10
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
