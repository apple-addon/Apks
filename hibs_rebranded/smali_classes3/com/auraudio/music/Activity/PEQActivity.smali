.class public Lcom/auraudio/music/Activity/PEQActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Lt5/K$a;


# static fields
.field public static final I:D

.field public static final K:D

.field public static final L:D

.field public static final M:D

.field public static final O:I = 0x2

.field public static final Q:Ljava/lang/String; = "PEQ_ISOPEN"

.field public static final T:I = 0x8ad

.field public static final X:Ljava/lang/String; = "peqData"

.field public static final Y:Ljava/lang/String; = "INTENT_FOR_USB_HID"

.field public static Z:J = 0x0L

.field public static final b1:Ljava/lang/String; = "__temp__"

.field public static k0:Z


# instance fields
.field public C:Z

.field public D:Z

.field public E:Z

.field public H:Z

.field public a:Lcom/auraudio/music/peq/view/LineView;

.field public b:Landroid/widget/SeekBar;

.field public c:Landroid/widget/SeekBar;

.field public d:Landroid/widget/SeekBar;

.field public e:Landroid/widget/SeekBar;

.field public f:Landroid/widget/TextView;

.field public g:Landroid/widget/TextView;

.field public h:Landroid/widget/TextView;

.field public i:Landroid/widget/TextView;

.field public j:Landroid/widget/Spinner;

.field public k:Lcom/kyleduo/switchbutton/SwitchButton;

.field public l:Lcom/kyleduo/switchbutton/SwitchButton;

.field public m:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lq6/a;",
            ">;"
        }
    .end annotation
.end field

.field public n:Lt5/K;

.field public o:Lq6/a;

.field public p:Lcom/auraudio/music/peq/view/IndTextView;

.field public final q:Landroid/graphics/PorterDuffColorFilter;

.field public r:LP6/k1;

.field public s:Z

.field public t:[Lcom/auraudio/music/peq/view/IndTextView;

.field public u:J

.field public v:J

.field public final w:Ljava/lang/Runnable;

.field public final x:Ljava/lang/Runnable;

.field public y:Z

.field public z:Z


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const-wide v0, 0x41086a0000000000L    # 200000.0

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, Ljava/lang/Math;->log10(D)D

    .line 7
    .line 8
    .line 9
    move-result-wide v2

    .line 10
    sput-wide v2, Lcom/auraudio/music/Activity/PEQActivity;->I:D

    .line 11
    .line 12
    const-wide v2, 0x41a7d78400000000L    # 2.0E8

    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    invoke-static {v2, v3}, Ljava/lang/Math;->log10(D)D

    .line 18
    .line 19
    .line 20
    move-result-wide v2

    .line 21
    sput-wide v2, Lcom/auraudio/music/Activity/PEQActivity;->K:D

    .line 22
    .line 23
    const-wide v2, 0x409f400000000000L    # 2000.0

    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    invoke-static {v2, v3}, Ljava/lang/Math;->log10(D)D

    .line 29
    .line 30
    .line 31
    move-result-wide v2

    .line 32
    sput-wide v2, Lcom/auraudio/music/Activity/PEQActivity;->L:D

    .line 33
    .line 34
    invoke-static {v0, v1}, Ljava/lang/Math;->log10(D)D

    .line 35
    .line 36
    .line 37
    move-result-wide v0

    .line 38
    sput-wide v0, Lcom/auraudio/music/Activity/PEQActivity;->M:D

    .line 39
    .line 40
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/graphics/PorterDuffColorFilter;

    .line 5
    .line 6
    const/16 v1, 0x64

    .line 7
    .line 8
    invoke-static {v1, v1, v1, v1}, Landroid/graphics/Color;->argb(IIII)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    sget-object v2, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    .line 13
    .line 14
    invoke-direct {v0, v1, v2}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->q:Landroid/graphics/PorterDuffColorFilter;

    .line 18
    .line 19
    const-wide/16 v0, 0x3e8

    .line 20
    .line 21
    iput-wide v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->v:J

    .line 22
    .line 23
    new-instance v0, Lcom/auraudio/music/Activity/N2;

    .line 24
    .line 25
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/N2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->w:Ljava/lang/Runnable;

    .line 29
    .line 30
    new-instance v0, Lcom/auraudio/music/Activity/O2;

    .line 31
    .line 32
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/O2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->x:Ljava/lang/Runnable;

    .line 36
    .line 37
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/Activity/PEQActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->K5()V

    return-void
.end method

.method public static synthetic A4(Lcom/auraudio/music/Activity/PEQActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/PEQActivity;->f:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic B3(Lcom/auraudio/music/Activity/PEQActivity;Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$d;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/PEQActivity;->o5(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$d;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic C3(Lcom/auraudio/music/Activity/PEQActivity;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/PEQActivity;->s5(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    return-void
.end method

.method public static synthetic D3(Lcom/auraudio/music/Activity/PEQActivity;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/PEQActivity;->j5(Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

.method public static synthetic E3(Lcom/auraudio/music/Activity/PEQActivity;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/PEQActivity;->t5(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    return-void
.end method

.method public static synthetic F3(Lcom/auraudio/music/Activity/PEQActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/PEQActivity;->C5(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic G3(Lcom/auraudio/music/Activity/PEQActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/PEQActivity;->g5(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic H3(Lcom/auraudio/music/Activity/PEQActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->G5()V

    return-void
.end method

.method public static synthetic I3(Lcom/auraudio/music/Activity/PEQActivity;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/PEQActivity;->h5(Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

.method public static synthetic J3(Lcom/auraudio/music/Activity/PEQActivity;Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/PEQActivity;->A5(Landroid/widget/CompoundButton;Z)V

    return-void
.end method

.method public static synthetic K3(Lcom/auraudio/music/Activity/PEQActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/PEQActivity;->k5(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic L3(Lcom/auraudio/music/Activity/PEQActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/PEQActivity;->n5(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic M3(Lcom/auraudio/music/Activity/PEQActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/PEQActivity;->l5(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic N3(Lcom/auraudio/music/Activity/PEQActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/PEQActivity;->y5(Landroid/view/View;)V

    return-void
.end method

.method private N5()V
    .locals 14

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->e5()Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->b:Landroid/widget/SeekBar;

    .line 10
    .line 11
    invoke-static {v1}, Lcom/auraudio/music/Activity/q2;->a(Landroid/widget/SeekBar;)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v1, 0x0

    .line 17
    :goto_0
    iget-object v3, p0, Lcom/auraudio/music/Activity/PEQActivity;->b:Landroid/widget/SeekBar;

    .line 18
    .line 19
    sget-wide v4, Lcom/auraudio/music/Activity/PEQActivity;->I:D

    .line 20
    .line 21
    sget-wide v6, Lcom/auraudio/music/Activity/PEQActivity;->K:D

    .line 22
    .line 23
    int-to-double v8, v1

    .line 24
    invoke-virtual {v3}, Landroid/widget/ProgressBar;->getMax()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    int-to-double v10, v1

    .line 29
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->o:Lq6/a;

    .line 30
    .line 31
    iget v1, v1, Lq6/a;->e:I

    .line 32
    .line 33
    int-to-double v12, v1

    .line 34
    invoke-static/range {v4 .. v13}, Lq6/e;->k(DDDDD)I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->L4()I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    sub-int/2addr v1, v4

    .line 43
    invoke-virtual {v3, v1}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->e5()Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_1

    .line 51
    .line 52
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->c:Landroid/widget/SeekBar;

    .line 53
    .line 54
    invoke-static {v1}, Lcom/auraudio/music/Activity/q2;->a(Landroid/widget/SeekBar;)I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    goto :goto_1

    .line 59
    :cond_1
    const/4 v1, 0x0

    .line 60
    :goto_1
    iget-object v3, p0, Lcom/auraudio/music/Activity/PEQActivity;->c:Landroid/widget/SeekBar;

    .line 61
    .line 62
    sget-wide v4, Lcom/auraudio/music/Activity/PEQActivity;->L:D

    .line 63
    .line 64
    sget-wide v6, Lcom/auraudio/music/Activity/PEQActivity;->M:D

    .line 65
    .line 66
    int-to-double v8, v1

    .line 67
    invoke-virtual {v3}, Landroid/widget/ProgressBar;->getMax()I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    int-to-double v10, v1

    .line 72
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->o:Lq6/a;

    .line 73
    .line 74
    iget v1, v1, Lq6/a;->f:I

    .line 75
    .line 76
    int-to-double v12, v1

    .line 77
    invoke-static/range {v4 .. v13}, Lq6/e;->k(DDDDD)I

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->U4()I

    .line 82
    .line 83
    .line 84
    move-result v4

    .line 85
    sub-int/2addr v1, v4

    .line 86
    invoke-virtual {v3, v1}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 87
    .line 88
    .line 89
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->d:Landroid/widget/SeekBar;

    .line 90
    .line 91
    iget-object v3, p0, Lcom/auraudio/music/Activity/PEQActivity;->o:Lq6/a;

    .line 92
    .line 93
    iget v3, v3, Lq6/a;->g:I

    .line 94
    .line 95
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->O4()I

    .line 96
    .line 97
    .line 98
    move-result v4

    .line 99
    sub-int/2addr v3, v4

    .line 100
    invoke-virtual {v1, v3}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 101
    .line 102
    .line 103
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->f:Landroid/widget/TextView;

    .line 104
    .line 105
    const v3, 0x7f1304e9

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    iget-object v4, p0, Lcom/auraudio/music/Activity/PEQActivity;->o:Lq6/a;

    .line 113
    .line 114
    iget v4, v4, Lq6/a;->e:I

    .line 115
    .line 116
    int-to-float v4, v4

    .line 117
    const/high16 v5, 0x42c80000    # 100.0f

    .line 118
    .line 119
    div-float/2addr v4, v5

    .line 120
    div-float/2addr v4, v5

    .line 121
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    new-array v5, v0, [Ljava/lang/Object;

    .line 126
    .line 127
    aput-object v4, v5, v2

    .line 128
    .line 129
    invoke-static {v3, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 134
    .line 135
    .line 136
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->g:Landroid/widget/TextView;

    .line 137
    .line 138
    const v3, 0x7f1304f4

    .line 139
    .line 140
    .line 141
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    iget-object v4, p0, Lcom/auraudio/music/Activity/PEQActivity;->o:Lq6/a;

    .line 146
    .line 147
    invoke-virtual {v4}, Lq6/a;->c()D

    .line 148
    .line 149
    .line 150
    move-result-wide v4

    .line 151
    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 152
    .line 153
    .line 154
    move-result-object v4

    .line 155
    new-array v5, v0, [Ljava/lang/Object;

    .line 156
    .line 157
    aput-object v4, v5, v2

    .line 158
    .line 159
    invoke-static {v3, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v3

    .line 163
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 164
    .line 165
    .line 166
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->h:Landroid/widget/TextView;

    .line 167
    .line 168
    const v3, 0x7f1304ea

    .line 169
    .line 170
    .line 171
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v3

    .line 175
    iget-object v4, p0, Lcom/auraudio/music/Activity/PEQActivity;->o:Lq6/a;

    .line 176
    .line 177
    invoke-virtual {v4}, Lq6/a;->b()D

    .line 178
    .line 179
    .line 180
    move-result-wide v4

    .line 181
    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 182
    .line 183
    .line 184
    move-result-object v4

    .line 185
    new-array v5, v0, [Ljava/lang/Object;

    .line 186
    .line 187
    aput-object v4, v5, v2

    .line 188
    .line 189
    invoke-static {v3, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v3

    .line 193
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 194
    .line 195
    .line 196
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->i:Landroid/widget/TextView;

    .line 197
    .line 198
    const v3, 0x7f1304f3

    .line 199
    .line 200
    .line 201
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v3

    .line 205
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->U1()D

    .line 206
    .line 207
    .line 208
    move-result-wide v4

    .line 209
    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 210
    .line 211
    .line 212
    move-result-object v4

    .line 213
    new-array v0, v0, [Ljava/lang/Object;

    .line 214
    .line 215
    aput-object v4, v0, v2

    .line 216
    .line 217
    invoke-static {v3, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 222
    .line 223
    .line 224
    return-void
.end method

.method public static synthetic O3(Lcom/auraudio/music/Activity/PEQActivity;Lq6/a;Lcom/auraudio/music/peq/view/IndTextView;Landroid/view/View;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/auraudio/music/Activity/PEQActivity;->F5(Lq6/a;Lcom/auraudio/music/peq/view/IndTextView;Landroid/view/View;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic P3(Lcom/auraudio/music/Activity/PEQActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->H5()V

    return-void
.end method

.method public static synthetic Q3(Lcom/auraudio/music/Activity/PEQActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/PEQActivity;->f5(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic R3(Lcom/auraudio/music/Activity/PEQActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->w5()V

    return-void
.end method

.method public static synthetic S3(Lcom/auraudio/music/Activity/PEQActivity;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/PEQActivity;->D5(Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

.method public static S5(Landroid/content/Context;I)V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-class v1, Lcom/auraudio/music/Activity/PEQActivity;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "freq"

    .line 9
    .line 10
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public static synthetic T3(Lcom/auraudio/music/Activity/PEQActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/PEQActivity;->v5(Landroid/view/View;)V

    return-void
.end method

.method public static T5(Landroid/content/Context;Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;Z)V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-class v1, Lcom/auraudio/music/Activity/PEQActivity;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "peqData"

    .line 9
    .line 10
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    const-string p1, "INTENT_FOR_USB_HID"

    .line 14
    .line 15
    invoke-virtual {v0, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public static synthetic U3(Lcom/auraudio/music/Activity/PEQActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->c5()V

    return-void
.end method

.method public static synthetic V3(Lcom/auraudio/music/Activity/PEQActivity;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/PEQActivity;->J5(Z)V

    return-void
.end method

.method public static synthetic W3(Lcom/auraudio/music/Activity/PEQActivity;Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/PEQActivity;->z5(Landroid/widget/CompoundButton;Z)V

    return-void
.end method

.method public static synthetic X3(Lcom/auraudio/music/Activity/PEQActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/PEQActivity;->m5(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic Y3(Lcom/auraudio/music/Activity/PEQActivity;LP6/L1;ILcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/PEQActivity;->p5(LP6/L1;ILcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private Y4()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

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
    const-string v1, "INTENT_FOR_USB_HID"

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    sput-boolean v1, Lcom/auraudio/music/Activity/PEQActivity;->k0:Z

    .line 16
    .line 17
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 18
    .line 19
    .line 20
    move-result-wide v1

    .line 21
    sget-wide v3, Lcom/auraudio/music/Activity/PEQActivity;->Z:J

    .line 22
    .line 23
    sub-long/2addr v1, v3

    .line 24
    const-wide/16 v3, 0xfa0

    .line 25
    .line 26
    cmp-long v5, v1, v3

    .line 27
    .line 28
    if-gtz v5, :cond_1

    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 32
    .line 33
    .line 34
    move-result-wide v1

    .line 35
    sput-wide v1, Lcom/auraudio/music/Activity/PEQActivity;->Z:J

    .line 36
    .line 37
    const-string v1, "peqData"

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    check-cast v0, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 46
    .line 47
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 48
    .line 49
    invoke-interface {v1, v0}, Lt5/K;->importDataFromLocal(Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;)V

    .line 50
    .line 51
    .line 52
    :cond_2
    return-void
.end method

.method public static synthetic Z3(Lcom/auraudio/music/Activity/PEQActivity;Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$d;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/PEQActivity;->q5(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$d;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic a4(Lcom/auraudio/music/Activity/PEQActivity;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/PEQActivity;->B5(Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

.method public static synthetic b4(Lcom/auraudio/music/Activity/PEQActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/Activity/PEQActivity;->C:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic c4(Lcom/auraudio/music/Activity/PEQActivity;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->e5()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic d4(Lcom/auraudio/music/Activity/PEQActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/Activity/PEQActivity;->D:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic e4(Lcom/auraudio/music/Activity/PEQActivity;)Landroid/widget/SeekBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/PEQActivity;->c:Landroid/widget/SeekBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic f4()D
    .locals 2

    .line 1
    sget-wide v0, Lcom/auraudio/music/Activity/PEQActivity;->L:D

    .line 2
    .line 3
    return-wide v0
.end method

.method private synthetic f5(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g4()D
    .locals 2

    .line 1
    sget-wide v0, Lcom/auraudio/music/Activity/PEQActivity;->M:D

    .line 2
    .line 3
    return-wide v0
.end method

.method private synthetic g5(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 2
    .line 3
    invoke-interface {p1}, Lt5/K;->onTuningStyleClick()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic h4(Lcom/auraudio/music/Activity/PEQActivity;)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->V4()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic i4(Lcom/auraudio/music/Activity/PEQActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/PEQActivity;->g:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic j4(Lcom/auraudio/music/Activity/PEQActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/Activity/PEQActivity;->E:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic k4(Lcom/auraudio/music/Activity/PEQActivity;)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->P4()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic l4(Lcom/auraudio/music/Activity/PEQActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/PEQActivity;->h:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic m4(Lcom/auraudio/music/Activity/PEQActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/Activity/PEQActivity;->H:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic n4(Lcom/auraudio/music/Activity/PEQActivity;)Landroid/widget/SeekBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/PEQActivity;->b:Landroid/widget/SeekBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic o4(Lcom/auraudio/music/Activity/PEQActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->Q5()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic p4(Lcom/auraudio/music/Activity/PEQActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/PEQActivity;->i:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic q4(Lcom/auraudio/music/Activity/PEQActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/Activity/PEQActivity;->z:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic r4(Lcom/auraudio/music/Activity/PEQActivity;)Lr6/l;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->J4()Lr6/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private synthetic r5(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 2
    .line 3
    invoke-interface {p1}, Lt5/K;->onImportExportClick()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic s4(Lcom/auraudio/music/Activity/PEQActivity;)Lt5/K;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic t4(Lcom/auraudio/music/Activity/PEQActivity;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/PEQActivity;->O5(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/PEQActivity;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/PEQActivity;->I5(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic u4()D
    .locals 2

    .line 1
    sget-wide v0, Lcom/auraudio/music/Activity/PEQActivity;->I:D

    .line 2
    .line 3
    return-wide v0
.end method

.method private v2()V
    .locals 14

    .line 1
    const/4 v0, 0x7

    .line 2
    new-instance v1, Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 3
    .line 4
    invoke-direct {v1, p0, p0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;-><init>(Landroid/app/Activity;Lt5/K$a;)V

    .line 5
    .line 6
    .line 7
    iput-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 8
    .line 9
    const v1, 0x7f0a03e9

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    new-instance v2, Lcom/auraudio/music/Activity/T2;

    .line 17
    .line 18
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/T2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 22
    .line 23
    .line 24
    const v1, 0x7f0a0563

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    new-instance v2, Lcom/auraudio/music/Activity/v2;

    .line 32
    .line 33
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/v2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 37
    .line 38
    .line 39
    const v1, 0x7f0a0410

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    new-instance v2, Lcom/auraudio/music/Activity/w2;

    .line 47
    .line 48
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/w2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 52
    .line 53
    .line 54
    const v1, 0x7f0a0759

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    new-instance v2, Lcom/auraudio/music/Activity/x2;

    .line 62
    .line 63
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/x2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 67
    .line 68
    .line 69
    const v1, 0x7f0a0671

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    check-cast v1, Lcom/kyleduo/switchbutton/SwitchButton;

    .line 77
    .line 78
    iput-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->l:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 79
    .line 80
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    iget-object v2, p0, Lcom/auraudio/music/Activity/PEQActivity;->l:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 85
    .line 86
    const v3, 0x7f0804dc

    .line 87
    .line 88
    .line 89
    invoke-virtual {v1, v2, v3}, Lcom/auraudio/music/skinloader/a;->o0(Lcom/kyleduo/switchbutton/SwitchButton;I)V

    .line 90
    .line 91
    .line 92
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    iget-object v2, p0, Lcom/auraudio/music/Activity/PEQActivity;->l:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 97
    .line 98
    const/4 v4, 0x1

    .line 99
    invoke-virtual {v1, v2, v4}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 100
    .line 101
    .line 102
    const v1, 0x7f0a075e

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    check-cast v1, Lcom/kyleduo/switchbutton/SwitchButton;

    .line 110
    .line 111
    iput-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->k:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 112
    .line 113
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    iget-object v2, p0, Lcom/auraudio/music/Activity/PEQActivity;->k:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 118
    .line 119
    invoke-virtual {v1, v2, v3}, Lcom/auraudio/music/skinloader/a;->o0(Lcom/kyleduo/switchbutton/SwitchButton;I)V

    .line 120
    .line 121
    .line 122
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    iget-object v2, p0, Lcom/auraudio/music/Activity/PEQActivity;->k:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 127
    .line 128
    invoke-virtual {v1, v2, v4}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 129
    .line 130
    .line 131
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->k:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 132
    .line 133
    new-instance v2, Lcom/auraudio/music/Activity/y2;

    .line 134
    .line 135
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/y2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v1, v2}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 139
    .line 140
    .line 141
    const v1, 0x7f0a04ec

    .line 142
    .line 143
    .line 144
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    check-cast v1, Landroid/widget/LinearLayout;

    .line 149
    .line 150
    new-instance v2, Lcom/auraudio/music/peq/view/LineView;

    .line 151
    .line 152
    invoke-direct {v2, p0}, Lcom/auraudio/music/peq/view/LineView;-><init>(Landroid/content/Context;)V

    .line 153
    .line 154
    .line 155
    iput-object v2, p0, Lcom/auraudio/music/Activity/PEQActivity;->a:Lcom/auraudio/music/peq/view/LineView;

    .line 156
    .line 157
    const/4 v3, 0x0

    .line 158
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 159
    .line 160
    .line 161
    iget-object v2, p0, Lcom/auraudio/music/Activity/PEQActivity;->a:Lcom/auraudio/music/peq/view/LineView;

    .line 162
    .line 163
    const-string v5, ""

    .line 164
    .line 165
    invoke-virtual {v2, v5, v5}, Lcom/auraudio/music/peq/view/LineView;->d(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/achart/GraphicalView;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    new-instance v5, Landroid/widget/FrameLayout$LayoutParams;

    .line 170
    .line 171
    const/4 v6, -0x1

    .line 172
    invoke-direct {v5, v6, v6}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v1, v2, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 176
    .line 177
    .line 178
    const v1, 0x7f0a07c7

    .line 179
    .line 180
    .line 181
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    check-cast v1, Landroid/widget/SeekBar;

    .line 186
    .line 187
    iput-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->b:Landroid/widget/SeekBar;

    .line 188
    .line 189
    const v1, 0x7f0a07ca

    .line 190
    .line 191
    .line 192
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    check-cast v1, Landroid/widget/SeekBar;

    .line 197
    .line 198
    iput-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->c:Landroid/widget/SeekBar;

    .line 199
    .line 200
    const v1, 0x7f0a07c8

    .line 201
    .line 202
    .line 203
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    check-cast v1, Landroid/widget/SeekBar;

    .line 208
    .line 209
    iput-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->d:Landroid/widget/SeekBar;

    .line 210
    .line 211
    const v1, 0x7f0a07c9

    .line 212
    .line 213
    .line 214
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    check-cast v1, Landroid/widget/SeekBar;

    .line 219
    .line 220
    iput-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->e:Landroid/widget/SeekBar;

    .line 221
    .line 222
    iget-object v2, p0, Lcom/auraudio/music/Activity/PEQActivity;->b:Landroid/widget/SeekBar;

    .line 223
    .line 224
    iget-object v5, p0, Lcom/auraudio/music/Activity/PEQActivity;->c:Landroid/widget/SeekBar;

    .line 225
    .line 226
    iget-object v6, p0, Lcom/auraudio/music/Activity/PEQActivity;->d:Landroid/widget/SeekBar;

    .line 227
    .line 228
    const/4 v7, 0x4

    .line 229
    new-array v8, v7, [Landroid/widget/SeekBar;

    .line 230
    .line 231
    aput-object v2, v8, v3

    .line 232
    .line 233
    aput-object v5, v8, v4

    .line 234
    .line 235
    const/4 v2, 0x2

    .line 236
    aput-object v6, v8, v2

    .line 237
    .line 238
    const/4 v5, 0x3

    .line 239
    aput-object v1, v8, v5

    .line 240
    .line 241
    const/4 v1, 0x0

    .line 242
    :goto_0
    if-ge v1, v7, :cond_2

    .line 243
    .line 244
    aget-object v6, v8, v1

    .line 245
    .line 246
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->X4()I

    .line 247
    .line 248
    .line 249
    move-result v9

    .line 250
    invoke-virtual {p0, v9}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 251
    .line 252
    .line 253
    move-result-object v9

    .line 254
    iget-object v10, p0, Lcom/auraudio/music/Activity/PEQActivity;->e:Landroid/widget/SeekBar;

    .line 255
    .line 256
    if-ne v10, v6, :cond_0

    .line 257
    .line 258
    new-instance v9, Landroid/graphics/drawable/BitmapDrawable;

    .line 259
    .line 260
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 261
    .line 262
    .line 263
    move-result-object v10

    .line 264
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 265
    .line 266
    .line 267
    move-result-object v11

    .line 268
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->X4()I

    .line 269
    .line 270
    .line 271
    move-result v12

    .line 272
    invoke-static {v11, v12}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 273
    .line 274
    .line 275
    move-result-object v11

    .line 276
    invoke-direct {v9, v10, v11}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 277
    .line 278
    .line 279
    :cond_0
    invoke-virtual {v6, v9}, Landroid/widget/AbsSeekBar;->setThumb(Landroid/graphics/drawable/Drawable;)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->d5()Z

    .line 283
    .line 284
    .line 285
    move-result v9

    .line 286
    if-eqz v9, :cond_1

    .line 287
    .line 288
    const v9, 0x7f08049a

    .line 289
    .line 290
    .line 291
    invoke-virtual {p0, v9}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 292
    .line 293
    .line 294
    move-result-object v9

    .line 295
    invoke-virtual {v6, v9}, Landroid/widget/ProgressBar;->setProgressDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 296
    .line 297
    .line 298
    :cond_1
    add-int/2addr v1, v4

    .line 299
    goto :goto_0

    .line 300
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->d5()Z

    .line 301
    .line 302
    .line 303
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->l:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 304
    .line 305
    new-instance v6, Lcom/auraudio/music/Activity/z2;

    .line 306
    .line 307
    invoke-direct {v6, p0}, Lcom/auraudio/music/Activity/z2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {v1, v6}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 311
    .line 312
    .line 313
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->b5()V

    .line 314
    .line 315
    .line 316
    const v1, 0x7f0a093a

    .line 317
    .line 318
    .line 319
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 320
    .line 321
    .line 322
    move-result-object v1

    .line 323
    check-cast v1, Landroid/widget/TextView;

    .line 324
    .line 325
    iput-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->f:Landroid/widget/TextView;

    .line 326
    .line 327
    const v1, 0x7f0a095c

    .line 328
    .line 329
    .line 330
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 331
    .line 332
    .line 333
    move-result-object v1

    .line 334
    check-cast v1, Landroid/widget/TextView;

    .line 335
    .line 336
    iput-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->g:Landroid/widget/TextView;

    .line 337
    .line 338
    const v1, 0x7f0a093b

    .line 339
    .line 340
    .line 341
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 342
    .line 343
    .line 344
    move-result-object v1

    .line 345
    check-cast v1, Landroid/widget/TextView;

    .line 346
    .line 347
    iput-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->h:Landroid/widget/TextView;

    .line 348
    .line 349
    const v1, 0x7f0a0959

    .line 350
    .line 351
    .line 352
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 353
    .line 354
    .line 355
    move-result-object v1

    .line 356
    check-cast v1, Landroid/widget/TextView;

    .line 357
    .line 358
    iput-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->i:Landroid/widget/TextView;

    .line 359
    .line 360
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->f:Landroid/widget/TextView;

    .line 361
    .line 362
    new-instance v6, Lcom/auraudio/music/Activity/A2;

    .line 363
    .line 364
    invoke-direct {v6, p0}, Lcom/auraudio/music/Activity/A2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 365
    .line 366
    .line 367
    invoke-virtual {v1, v6}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 368
    .line 369
    .line 370
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->g:Landroid/widget/TextView;

    .line 371
    .line 372
    new-instance v6, Lcom/auraudio/music/Activity/B2;

    .line 373
    .line 374
    invoke-direct {v6, p0}, Lcom/auraudio/music/Activity/B2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 375
    .line 376
    .line 377
    invoke-virtual {v1, v6}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 378
    .line 379
    .line 380
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->h:Landroid/widget/TextView;

    .line 381
    .line 382
    new-instance v6, Lcom/auraudio/music/Activity/C2;

    .line 383
    .line 384
    invoke-direct {v6, p0}, Lcom/auraudio/music/Activity/C2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 385
    .line 386
    .line 387
    invoke-virtual {v1, v6}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 388
    .line 389
    .line 390
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->i:Landroid/widget/TextView;

    .line 391
    .line 392
    new-instance v6, Lcom/auraudio/music/Activity/D2;

    .line 393
    .line 394
    invoke-direct {v6, p0}, Lcom/auraudio/music/Activity/D2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 395
    .line 396
    .line 397
    invoke-virtual {v1, v6}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 398
    .line 399
    .line 400
    const v1, 0x7f0a030b

    .line 401
    .line 402
    .line 403
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 404
    .line 405
    .line 406
    move-result-object v1

    .line 407
    check-cast v1, Landroid/widget/EditText;

    .line 408
    .line 409
    const v6, 0x7f0a0314

    .line 410
    .line 411
    .line 412
    invoke-virtual {p0, v6}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 413
    .line 414
    .line 415
    move-result-object v6

    .line 416
    check-cast v6, Landroid/widget/EditText;

    .line 417
    .line 418
    const v8, 0x7f0a030c

    .line 419
    .line 420
    .line 421
    invoke-virtual {p0, v8}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 422
    .line 423
    .line 424
    move-result-object v8

    .line 425
    check-cast v8, Landroid/widget/EditText;

    .line 426
    .line 427
    const v9, 0x7f0a0313

    .line 428
    .line 429
    .line 430
    invoke-virtual {p0, v9}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 431
    .line 432
    .line 433
    move-result-object v9

    .line 434
    check-cast v9, Landroid/widget/EditText;

    .line 435
    .line 436
    new-array v10, v7, [Landroid/view/View;

    .line 437
    .line 438
    aput-object v1, v10, v3

    .line 439
    .line 440
    aput-object v6, v10, v4

    .line 441
    .line 442
    aput-object v8, v10, v2

    .line 443
    .line 444
    aput-object v9, v10, v5

    .line 445
    .line 446
    const/4 v1, 0x0

    .line 447
    :goto_1
    if-ge v1, v7, :cond_3

    .line 448
    .line 449
    aget-object v6, v10, v1

    .line 450
    .line 451
    const/16 v8, 0x8

    .line 452
    .line 453
    invoke-virtual {v6, v8}, Landroid/view/View;->setVisibility(I)V

    .line 454
    .line 455
    .line 456
    add-int/2addr v1, v4

    .line 457
    goto :goto_1

    .line 458
    :cond_3
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->b:Landroid/widget/SeekBar;

    .line 459
    .line 460
    new-instance v6, Lcom/auraudio/music/Activity/PEQActivity$a;

    .line 461
    .line 462
    invoke-direct {v6, p0}, Lcom/auraudio/music/Activity/PEQActivity$a;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 463
    .line 464
    .line 465
    invoke-virtual {v1, v6}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 466
    .line 467
    .line 468
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->c:Landroid/widget/SeekBar;

    .line 469
    .line 470
    new-instance v6, Lcom/auraudio/music/Activity/PEQActivity$b;

    .line 471
    .line 472
    invoke-direct {v6, p0}, Lcom/auraudio/music/Activity/PEQActivity$b;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 473
    .line 474
    .line 475
    invoke-virtual {v1, v6}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 476
    .line 477
    .line 478
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->d:Landroid/widget/SeekBar;

    .line 479
    .line 480
    new-instance v6, Lcom/auraudio/music/Activity/PEQActivity$c;

    .line 481
    .line 482
    invoke-direct {v6, p0}, Lcom/auraudio/music/Activity/PEQActivity$c;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 483
    .line 484
    .line 485
    invoke-virtual {v1, v6}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 486
    .line 487
    .line 488
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->e:Landroid/widget/SeekBar;

    .line 489
    .line 490
    new-instance v6, Lcom/auraudio/music/Activity/PEQActivity$d;

    .line 491
    .line 492
    invoke-direct {v6, p0}, Lcom/auraudio/music/Activity/PEQActivity$d;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 493
    .line 494
    .line 495
    invoke-virtual {v1, v6}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 496
    .line 497
    .line 498
    const v1, 0x7f0a0819

    .line 499
    .line 500
    .line 501
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 502
    .line 503
    .line 504
    move-result-object v1

    .line 505
    check-cast v1, Landroid/widget/Spinner;

    .line 506
    .line 507
    iput-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->j:Landroid/widget/Spinner;

    .line 508
    .line 509
    new-instance v1, Ljava/util/ArrayList;

    .line 510
    .line 511
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 512
    .line 513
    .line 514
    sget-object v6, Lr6/l;->b:Lr6/l;

    .line 515
    .line 516
    invoke-interface {v1, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 517
    .line 518
    .line 519
    sget-object v6, Lr6/l;->c:Lr6/l;

    .line 520
    .line 521
    invoke-interface {v1, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 522
    .line 523
    .line 524
    sget-object v6, Lr6/l;->d:Lr6/l;

    .line 525
    .line 526
    invoke-interface {v1, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 527
    .line 528
    .line 529
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->d5()Z

    .line 530
    .line 531
    .line 532
    move-result v6

    .line 533
    const v8, 0x7f0d02c8

    .line 534
    .line 535
    .line 536
    const v9, 0x7f0d02c7

    .line 537
    .line 538
    .line 539
    if-eqz v6, :cond_4

    .line 540
    .line 541
    const v6, 0x7f0d02c8

    .line 542
    .line 543
    .line 544
    goto :goto_2

    .line 545
    :cond_4
    const v6, 0x7f0d02c7

    .line 546
    .line 547
    .line 548
    :goto_2
    new-instance v10, Landroid/widget/ArrayAdapter;

    .line 549
    .line 550
    invoke-direct {v10, p0, v6, v1}, Landroid/widget/ArrayAdapter;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 551
    .line 552
    .line 553
    invoke-virtual {v10, v9}, Landroid/widget/ArrayAdapter;->setDropDownViewResource(I)V

    .line 554
    .line 555
    .line 556
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->d5()Z

    .line 557
    .line 558
    .line 559
    move-result v1

    .line 560
    if-eqz v1, :cond_5

    .line 561
    .line 562
    invoke-virtual {v10, v8}, Landroid/widget/ArrayAdapter;->setDropDownViewResource(I)V

    .line 563
    .line 564
    .line 565
    :cond_5
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->d5()Z

    .line 566
    .line 567
    .line 568
    move-result v1

    .line 569
    if-eqz v1, :cond_6

    .line 570
    .line 571
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->j:Landroid/widget/Spinner;

    .line 572
    .line 573
    const v6, 0x7f0603af

    .line 574
    .line 575
    .line 576
    invoke-virtual {v1, v6}, Landroid/widget/Spinner;->setPopupBackgroundResource(I)V

    .line 577
    .line 578
    .line 579
    :cond_6
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->j:Landroid/widget/Spinner;

    .line 580
    .line 581
    invoke-virtual {v1, v10}, Landroid/widget/Spinner;->setAdapter(Landroid/widget/SpinnerAdapter;)V

    .line 582
    .line 583
    .line 584
    const v1, 0x7f0a0936

    .line 585
    .line 586
    .line 587
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 588
    .line 589
    .line 590
    move-result-object v1

    .line 591
    new-instance v6, Lcom/auraudio/music/Activity/U2;

    .line 592
    .line 593
    invoke-direct {v6, p0}, Lcom/auraudio/music/Activity/U2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 594
    .line 595
    .line 596
    invoke-virtual {v1, v6}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 597
    .line 598
    .line 599
    const v1, 0x7f0a0937

    .line 600
    .line 601
    .line 602
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 603
    .line 604
    .line 605
    move-result-object v1

    .line 606
    new-instance v6, Lcom/auraudio/music/Activity/V2;

    .line 607
    .line 608
    invoke-direct {v6, p0}, Lcom/auraudio/music/Activity/V2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 609
    .line 610
    .line 611
    invoke-virtual {v1, v6}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 612
    .line 613
    .line 614
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->j:Landroid/widget/Spinner;

    .line 615
    .line 616
    new-instance v6, Lcom/auraudio/music/Activity/PEQActivity$e;

    .line 617
    .line 618
    invoke-direct {v6, p0}, Lcom/auraudio/music/Activity/PEQActivity$e;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 619
    .line 620
    .line 621
    invoke-virtual {v1, v6}, Landroid/widget/AdapterView;->setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)V

    .line 622
    .line 623
    .line 624
    const v1, 0x7f0a092f

    .line 625
    .line 626
    .line 627
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 628
    .line 629
    .line 630
    move-result-object v1

    .line 631
    new-instance v6, Lcom/auraudio/music/Activity/W2;

    .line 632
    .line 633
    invoke-direct {v6, p0}, Lcom/auraudio/music/Activity/W2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 634
    .line 635
    .line 636
    invoke-virtual {v1, v6}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 637
    .line 638
    .line 639
    const v1, 0x7f0a04e4

    .line 640
    .line 641
    .line 642
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 643
    .line 644
    .line 645
    move-result-object v1

    .line 646
    check-cast v1, Lcom/auraudio/music/peq/view/GroupLinearLayout;

    .line 647
    .line 648
    const v6, 0x7f0a04ef

    .line 649
    .line 650
    .line 651
    invoke-virtual {p0, v6}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 652
    .line 653
    .line 654
    move-result-object v6

    .line 655
    check-cast v6, Lcom/auraudio/music/peq/view/GroupLinearLayout;

    .line 656
    .line 657
    const v8, 0x7f0a04e5

    .line 658
    .line 659
    .line 660
    invoke-virtual {p0, v8}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 661
    .line 662
    .line 663
    move-result-object v8

    .line 664
    check-cast v8, Lcom/auraudio/music/peq/view/GroupLinearLayout;

    .line 665
    .line 666
    const v9, 0x7f0a04ee

    .line 667
    .line 668
    .line 669
    invoke-virtual {p0, v9}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 670
    .line 671
    .line 672
    move-result-object v9

    .line 673
    check-cast v9, Lcom/auraudio/music/peq/view/GroupLinearLayout;

    .line 674
    .line 675
    const v10, 0x7f0a04e3

    .line 676
    .line 677
    .line 678
    invoke-virtual {p0, v10}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 679
    .line 680
    .line 681
    move-result-object v10

    .line 682
    check-cast v10, Lcom/auraudio/music/peq/view/GroupLinearLayout;

    .line 683
    .line 684
    const v11, 0x7f0a04ea

    .line 685
    .line 686
    .line 687
    invoke-virtual {p0, v11}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 688
    .line 689
    .line 690
    move-result-object v11

    .line 691
    check-cast v11, Lcom/auraudio/music/peq/view/GroupLinearLayout;

    .line 692
    .line 693
    const v12, 0x7f0a04da

    .line 694
    .line 695
    .line 696
    invoke-virtual {p0, v12}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 697
    .line 698
    .line 699
    move-result-object v12

    .line 700
    check-cast v12, Lcom/auraudio/music/peq/view/GroupLinearLayout;

    .line 701
    .line 702
    new-array v13, v0, [Lcom/auraudio/music/peq/view/GroupLinearLayout;

    .line 703
    .line 704
    aput-object v1, v13, v3

    .line 705
    .line 706
    aput-object v6, v13, v4

    .line 707
    .line 708
    aput-object v8, v13, v2

    .line 709
    .line 710
    aput-object v9, v13, v5

    .line 711
    .line 712
    aput-object v10, v13, v7

    .line 713
    .line 714
    const/4 v1, 0x5

    .line 715
    aput-object v11, v13, v1

    .line 716
    .line 717
    const/4 v1, 0x6

    .line 718
    aput-object v12, v13, v1

    .line 719
    .line 720
    const/4 v1, 0x0

    .line 721
    :goto_3
    if-ge v1, v0, :cond_7

    .line 722
    .line 723
    aget-object v2, v13, v1

    .line 724
    .line 725
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->H4()I

    .line 726
    .line 727
    .line 728
    move-result v5

    .line 729
    invoke-virtual {v2, v5}, Lcom/auraudio/music/peq/view/GroupLinearLayout;->setLineColor(I)V

    .line 730
    .line 731
    .line 732
    add-int/2addr v1, v4

    .line 733
    goto :goto_3

    .line 734
    :cond_7
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->a5()V

    .line 735
    .line 736
    .line 737
    invoke-virtual {v12}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 738
    .line 739
    .line 740
    move-result-object v0

    .line 741
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->I4()I

    .line 742
    .line 743
    .line 744
    move-result v1

    .line 745
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->d5()Z

    .line 746
    .line 747
    .line 748
    move-result v2

    .line 749
    if-eqz v2, :cond_8

    .line 750
    .line 751
    const/4 v1, 0x0

    .line 752
    :cond_8
    instance-of v0, v0, Landroid/graphics/drawable/ColorDrawable;

    .line 753
    .line 754
    if-eqz v0, :cond_9

    .line 755
    .line 756
    new-instance v0, Landroid/graphics/drawable/ColorDrawable;

    .line 757
    .line 758
    invoke-direct {v0}, Landroid/graphics/drawable/ColorDrawable;-><init>()V

    .line 759
    .line 760
    .line 761
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/ColorDrawable;->setColor(I)V

    .line 762
    .line 763
    .line 764
    invoke-virtual {v12, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 765
    .line 766
    .line 767
    :cond_9
    invoke-virtual {v12, v1}, Lcom/auraudio/music/peq/view/GroupLinearLayout;->setBgColor(I)V

    .line 768
    .line 769
    .line 770
    new-instance v0, Lcom/auraudio/music/Activity/PEQActivity$f;

    .line 771
    .line 772
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/PEQActivity$f;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 773
    .line 774
    .line 775
    const v1, 0x7f0a04d6

    .line 776
    .line 777
    .line 778
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 779
    .line 780
    .line 781
    move-result-object v1

    .line 782
    if-eqz v1, :cond_a

    .line 783
    .line 784
    new-instance v2, Lcom/auraudio/music/Activity/X2;

    .line 785
    .line 786
    invoke-direct {v2, p0, v0}, Lcom/auraudio/music/Activity/X2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$d;)V

    .line 787
    .line 788
    .line 789
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 790
    .line 791
    .line 792
    :cond_a
    const v1, 0x7f0a08f2

    .line 793
    .line 794
    .line 795
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 796
    .line 797
    .line 798
    move-result-object v1

    .line 799
    if-eqz v1, :cond_b

    .line 800
    .line 801
    new-instance v2, Lcom/auraudio/music/Activity/Y2;

    .line 802
    .line 803
    invoke-direct {v2, p0, v0}, Lcom/auraudio/music/Activity/Y2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$d;)V

    .line 804
    .line 805
    .line 806
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 807
    .line 808
    .line 809
    :cond_b
    const v0, 0x7f0a08f6

    .line 810
    .line 811
    .line 812
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 813
    .line 814
    .line 815
    move-result-object v0

    .line 816
    if-eqz v0, :cond_c

    .line 817
    .line 818
    new-instance v1, Lcom/auraudio/music/Activity/s2;

    .line 819
    .line 820
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/s2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 821
    .line 822
    .line 823
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 824
    .line 825
    .line 826
    :cond_c
    const v0, 0x7f0a08fd

    .line 827
    .line 828
    .line 829
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 830
    .line 831
    .line 832
    move-result-object v0

    .line 833
    if-eqz v0, :cond_d

    .line 834
    .line 835
    new-instance v1, Lcom/auraudio/music/Activity/t2;

    .line 836
    .line 837
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/t2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 838
    .line 839
    .line 840
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 841
    .line 842
    .line 843
    :cond_d
    const v0, 0x7f0a03d8

    .line 844
    .line 845
    .line 846
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 847
    .line 848
    .line 849
    move-result-object v0

    .line 850
    if-eqz v0, :cond_e

    .line 851
    .line 852
    new-instance v1, Lcom/auraudio/music/Activity/u2;

    .line 853
    .line 854
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/u2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 855
    .line 856
    .line 857
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 858
    .line 859
    .line 860
    :cond_e
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 861
    .line 862
    .line 863
    move-result-object v0

    .line 864
    invoke-virtual {v0}, Lcom/auraudio/music/tools/MmqStateTools;->currentMusicIsMMq()Z

    .line 865
    .line 866
    .line 867
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 868
    .line 869
    .line 870
    move-result-object v0

    .line 871
    const-string v1, "PEQ_ISOPEN"

    .line 872
    .line 873
    invoke-virtual {v0, v1, p0, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 874
    .line 875
    .line 876
    move-result v0

    .line 877
    sget-boolean v1, Lcom/auraudio/music/Activity/PEQActivity;->k0:Z

    .line 878
    .line 879
    if-nez v1, :cond_f

    .line 880
    .line 881
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/PEQActivity;->O5(Z)V

    .line 882
    .line 883
    .line 884
    :cond_f
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->E4()V

    .line 885
    .line 886
    .line 887
    sget-boolean v0, Lcom/auraudio/music/Activity/PEQActivity;->k0:Z

    .line 888
    .line 889
    if-nez v0, :cond_10

    .line 890
    .line 891
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 892
    .line 893
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->l:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 894
    .line 895
    invoke-virtual {v1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 896
    .line 897
    .line 898
    move-result v1

    .line 899
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->U1()D

    .line 900
    .line 901
    .line 902
    move-result-wide v2

    .line 903
    double-to-float v2, v2

    .line 904
    iget-object v3, p0, Lcom/auraudio/music/Activity/PEQActivity;->l:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 905
    .line 906
    invoke-virtual {v3}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 907
    .line 908
    .line 909
    move-result v3

    .line 910
    invoke-interface {v0, v1, v2, v3}, Lt5/K;->setPEQEnable(ZFZ)V

    .line 911
    .line 912
    .line 913
    :cond_10
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 914
    .line 915
    invoke-interface {v0}, Lt5/K;->init()V

    .line 916
    .line 917
    .line 918
    invoke-direct {p0}, Lcom/auraudio/music/Activity/PEQActivity;->Y4()V

    .line 919
    .line 920
    .line 921
    sget-boolean v0, Lcom/auraudio/music/Activity/PEQActivity;->k0:Z

    .line 922
    .line 923
    if-eqz v0, :cond_11

    .line 924
    .line 925
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 926
    .line 927
    invoke-interface {v0}, Lt5/K;->registerUsbHid()V

    .line 928
    .line 929
    .line 930
    :cond_11
    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/PEQActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/PEQActivity;->r5(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic v4()D
    .locals 2

    .line 1
    sget-wide v0, Lcom/auraudio/music/Activity/PEQActivity;->K:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/PEQActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/PEQActivity;->x5(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic w4(Lcom/auraudio/music/Activity/PEQActivity;)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->M4()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/PEQActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/PEQActivity;->E5(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic x4(Lcom/auraudio/music/Activity/PEQActivity;)Lq6/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/PEQActivity;->o:Lq6/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/PEQActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/PEQActivity;->i5(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic y4(Lcom/auraudio/music/Activity/PEQActivity;D)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/PEQActivity;->C4(D)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/PEQActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/PEQActivity;->u5(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic z4(Lcom/auraudio/music/Activity/PEQActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->P5()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final synthetic A5(Landroid/widget/CompoundButton;Z)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/tools/MmqStateTools;->currentMusicIsMMq()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const p2, 0x7f1303e3

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    sget-boolean p1, Lcom/auraudio/music/Activity/PEQActivity;->k0:Z

    .line 27
    .line 28
    if-nez p1, :cond_1

    .line 29
    .line 30
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    const-string v0, "PEQ_ISOPEN"

    .line 35
    .line 36
    invoke-virtual {p1, v0, p2, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    iget-boolean p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->s:Z

    .line 40
    .line 41
    if-nez p1, :cond_2

    .line 42
    .line 43
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->U1()D

    .line 46
    .line 47
    .line 48
    move-result-wide v0

    .line 49
    double-to-float v0, v0

    .line 50
    invoke-interface {p1, p2, v0, p2}, Lt5/K;->setPEQEnable(ZFZ)V

    .line 51
    .line 52
    .line 53
    :cond_2
    if-eqz p2, :cond_3

    .line 54
    .line 55
    iget-boolean p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->s:Z

    .line 56
    .line 57
    if-nez p1, :cond_3

    .line 58
    .line 59
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 60
    .line 61
    iget-object p2, p0, Lcom/auraudio/music/Activity/PEQActivity;->m:Ljava/util/List;

    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->U1()D

    .line 64
    .line 65
    .line 66
    move-result-wide v0

    .line 67
    invoke-interface {p1, p2, v0, v1}, Lt5/K;->setPeqValues(Ljava/util/List;D)V

    .line 68
    .line 69
    .line 70
    :cond_3
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->E4()V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public final B4(I)Lr6/l;
    .locals 3

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    :try_start_0
    new-array v0, v0, [Lr6/l;

    .line 4
    .line 5
    sget-object v1, Lr6/l;->b:Lr6/l;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    aput-object v1, v0, v2

    .line 9
    .line 10
    sget-object v1, Lr6/l;->c:Lr6/l;

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    aput-object v1, v0, v2

    .line 14
    .line 15
    sget-object v1, Lr6/l;->d:Lr6/l;

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    aput-object v1, v0, v2

    .line 19
    .line 20
    sget-object v1, Lr6/l;->f:Lr6/l;

    .line 21
    .line 22
    const/4 v2, 0x3

    .line 23
    aput-object v1, v0, v2

    .line 24
    .line 25
    sget-object v1, Lr6/l;->e:Lr6/l;

    .line 26
    .line 27
    const/4 v2, 0x4

    .line 28
    aput-object v1, v0, v2

    .line 29
    .line 30
    sget-object v1, Lr6/l;->g:Lr6/l;

    .line 31
    .line 32
    const/4 v2, 0x5

    .line 33
    aput-object v1, v0, v2

    .line 34
    .line 35
    sget-object v1, Lr6/l;->h:Lr6/l;

    .line 36
    .line 37
    const/4 v2, 0x6

    .line 38
    aput-object v1, v0, v2

    .line 39
    .line 40
    sget-object v1, Lr6/l;->i:Lr6/l;

    .line 41
    .line 42
    const/4 v2, 0x7

    .line 43
    aput-object v1, v0, v2

    .line 44
    .line 45
    aget-object p1, v0, p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    .line 47
    return-object p1

    .line 48
    :catch_0
    move-exception p1

    .line 49
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 50
    .line 51
    .line 52
    sget-object p1, Lr6/l;->j:Lr6/l;

    .line 53
    .line 54
    return-object p1
.end method

.method public final synthetic B5(Ljava/lang/String;)Z
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    :try_start_0
    invoke-static/range {p1 .. p1}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/high16 v3, 0x41a00000    # 20.0f

    .line 9
    .line 10
    cmpg-float v3, v0, v3

    .line 11
    .line 12
    if-ltz v3, :cond_3

    .line 13
    .line 14
    const v3, 0x469c4000    # 20000.0f

    .line 15
    .line 16
    .line 17
    cmpl-float v3, v0, v3

    .line 18
    .line 19
    if-lez v3, :cond_0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    invoke-virtual/range {p0 .. p0}, Lcom/auraudio/music/Activity/PEQActivity;->e5()Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-eqz v3, :cond_1

    .line 27
    .line 28
    iget-object v3, v1, Lcom/auraudio/music/Activity/PEQActivity;->b:Landroid/widget/SeekBar;

    .line 29
    .line 30
    invoke-static {v3}, Lcom/auraudio/music/Activity/q2;->a(Landroid/widget/SeekBar;)I

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    goto :goto_0

    .line 35
    :catch_0
    move-exception v0

    .line 36
    goto :goto_2

    .line 37
    :cond_1
    const/4 v3, 0x0

    .line 38
    :goto_0
    iget-object v4, v1, Lcom/auraudio/music/Activity/PEQActivity;->b:Landroid/widget/SeekBar;

    .line 39
    .line 40
    invoke-virtual {v4}, Landroid/widget/ProgressBar;->getMax()I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    const/high16 v5, 0x42c80000    # 100.0f

    .line 45
    .line 46
    mul-float v6, v0, v5

    .line 47
    .line 48
    mul-float v6, v6, v5

    .line 49
    .line 50
    float-to-int v5, v6

    .line 51
    iget-object v6, v1, Lcom/auraudio/music/Activity/PEQActivity;->b:Landroid/widget/SeekBar;

    .line 52
    .line 53
    sget-wide v7, Lcom/auraudio/music/Activity/PEQActivity;->I:D

    .line 54
    .line 55
    sget-wide v9, Lcom/auraudio/music/Activity/PEQActivity;->K:D

    .line 56
    .line 57
    int-to-double v11, v3

    .line 58
    int-to-double v13, v4

    .line 59
    int-to-double v3, v5

    .line 60
    move-wide v15, v3

    .line 61
    invoke-static/range {v7 .. v16}, Lq6/e;->k(DDDDD)I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    invoke-virtual/range {p0 .. p0}, Lcom/auraudio/music/Activity/PEQActivity;->L4()I

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    sub-int/2addr v3, v4

    .line 70
    invoke-virtual {v6, v3}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 71
    .line 72
    .line 73
    iget-object v3, v1, Lcom/auraudio/music/Activity/PEQActivity;->f:Landroid/widget/TextView;

    .line 74
    .line 75
    const v4, 0x7f1304e9

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    const/4 v6, 0x1

    .line 83
    new-array v7, v6, [Ljava/lang/Object;

    .line 84
    .line 85
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    aput-object v0, v7, v2

    .line 90
    .line 91
    invoke-static {v4, v7}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 96
    .line 97
    .line 98
    iget-object v0, v1, Lcom/auraudio/music/Activity/PEQActivity;->o:Lq6/a;

    .line 99
    .line 100
    iput v5, v0, Lq6/a;->e:I

    .line 101
    .line 102
    iget-object v0, v1, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 103
    .line 104
    if-eqz v0, :cond_2

    .line 105
    .line 106
    invoke-interface {v0}, Lt5/K;->changeToNone()V

    .line 107
    .line 108
    .line 109
    :cond_2
    return v6

    .line 110
    :cond_3
    :goto_1
    const-string v0, "20~20000"

    .line 111
    .line 112
    invoke-static {v1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 113
    .line 114
    .line 115
    return v2

    .line 116
    :goto_2
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 117
    .line 118
    .line 119
    return v2
.end method

.method public final C4(D)V
    .locals 1

    .line 1
    const v0, 0xac44

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0, p1, p2}, Lcom/auraudio/music/Activity/PEQActivity;->U5(ID)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final synthetic C5(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->o:Lq6/a;

    .line 2
    .line 3
    iget p1, p1, Lq6/a;->e:I

    .line 4
    .line 5
    int-to-float p1, p1

    .line 6
    const/high16 v0, 0x42c80000    # 100.0f

    .line 7
    .line 8
    div-float/2addr p1, v0

    .line 9
    div-float/2addr p1, v0

    .line 10
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v0, 0x1

    .line 15
    new-array v0, v0, [Ljava/lang/Object;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    aput-object p1, v0, v1

    .line 19
    .line 20
    const-string p1, "%.1f"

    .line 21
    .line 22
    invoke-static {p1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    new-instance v0, Lcom/auraudio/music/Activity/R2;

    .line 27
    .line 28
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/R2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 29
    .line 30
    .line 31
    const-string v1, "Frequency:20~20000"

    .line 32
    .line 33
    invoke-virtual {p0, v1, p1, v0}, Lcom/auraudio/music/Activity/PEQActivity;->R5(Ljava/lang/String;Ljava/lang/String;LP6/k1$a;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final D4(Landroid/widget/SeekBar;Z)V
    .locals 2

    .line 1
    invoke-virtual {p1, p2}, Landroid/view/View;->setEnabled(Z)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/widget/AbsSeekBar;->getThumb()Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-nez p2, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->q:Landroid/graphics/PorterDuffColorFilter;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v1, 0x0

    .line 14
    :goto_0
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setColorFilter(Landroid/graphics/ColorFilter;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/widget/ProgressBar;->getProgressDrawable()Landroid/graphics/drawable/Drawable;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    instance-of v0, p1, Landroid/graphics/drawable/LayerDrawable;

    .line 22
    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    check-cast p1, Landroid/graphics/drawable/LayerDrawable;

    .line 26
    .line 27
    const/4 v0, 0x2

    .line 28
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    if-nez p2, :cond_1

    .line 33
    .line 34
    const p2, -0x11555556

    .line 35
    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->x()I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getColor(I)I

    .line 55
    .line 56
    .line 57
    move-result p2

    .line 58
    :goto_1
    sget-object v0, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    .line 59
    .line 60
    invoke-virtual {p1, p2, v0}, Landroid/graphics/drawable/Drawable;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    .line 61
    .line 62
    .line 63
    :cond_2
    return-void
.end method

.method public final synthetic D5(Ljava/lang/String;)Z
    .locals 13

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-static {p1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 3
    .line 4
    .line 5
    move-result-wide v1

    .line 6
    const-wide v3, 0x3fc999999999999aL    # 0.2

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    cmpg-double p1, v1, v3

    .line 12
    .line 13
    if-ltz p1, :cond_3

    .line 14
    .line 15
    const-wide/high16 v3, 0x4034000000000000L    # 20.0

    .line 16
    .line 17
    cmpl-double p1, v1, v3

    .line 18
    .line 19
    if-lez p1, :cond_0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    const-wide/high16 v3, 0x4059000000000000L    # 100.0

    .line 23
    .line 24
    mul-double v1, v1, v3

    .line 25
    .line 26
    mul-double v1, v1, v3

    .line 27
    .line 28
    double-to-int p1, v1

    .line 29
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->e5()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->c:Landroid/widget/SeekBar;

    .line 36
    .line 37
    invoke-static {v1}, Lcom/auraudio/music/Activity/q2;->a(Landroid/widget/SeekBar;)I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    goto :goto_0

    .line 42
    :catch_0
    move-exception p1

    .line 43
    goto :goto_2

    .line 44
    :cond_1
    const/4 v1, 0x0

    .line 45
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/Activity/PEQActivity;->o:Lq6/a;

    .line 46
    .line 47
    iput p1, v2, Lq6/a;->f:I

    .line 48
    .line 49
    iget-object v2, p0, Lcom/auraudio/music/Activity/PEQActivity;->c:Landroid/widget/SeekBar;

    .line 50
    .line 51
    sget-wide v3, Lcom/auraudio/music/Activity/PEQActivity;->L:D

    .line 52
    .line 53
    sget-wide v5, Lcom/auraudio/music/Activity/PEQActivity;->M:D

    .line 54
    .line 55
    int-to-double v7, v1

    .line 56
    invoke-virtual {v2}, Landroid/widget/ProgressBar;->getMax()I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    int-to-double v9, v1

    .line 61
    int-to-double v11, p1

    .line 62
    invoke-static/range {v3 .. v12}, Lq6/e;->k(DDDDD)I

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->U4()I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    sub-int/2addr p1, v1

    .line 71
    invoke-virtual {v2, p1}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 72
    .line 73
    .line 74
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->g:Landroid/widget/TextView;

    .line 75
    .line 76
    const v1, 0x7f1304f4

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    const/4 v2, 0x1

    .line 84
    new-array v3, v2, [Ljava/lang/Object;

    .line 85
    .line 86
    iget-object v4, p0, Lcom/auraudio/music/Activity/PEQActivity;->o:Lq6/a;

    .line 87
    .line 88
    invoke-virtual {v4}, Lq6/a;->c()D

    .line 89
    .line 90
    .line 91
    move-result-wide v4

    .line 92
    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    aput-object v4, v3, v0

    .line 97
    .line 98
    invoke-static {v1, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 103
    .line 104
    .line 105
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 106
    .line 107
    if-eqz p1, :cond_2

    .line 108
    .line 109
    invoke-interface {p1}, Lt5/K;->changeToNone()V

    .line 110
    .line 111
    .line 112
    :cond_2
    return v2

    .line 113
    :cond_3
    :goto_1
    const-string p1, "0.20~20.00"

    .line 114
    .line 115
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 116
    .line 117
    .line 118
    return v0

    .line 119
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 120
    .line 121
    .line 122
    return v0
.end method

.method public final E4()V
    .locals 0

    .line 1
    return-void
.end method

.method public final synthetic E5(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->o:Lq6/a;

    .line 2
    .line 3
    invoke-virtual {p1}, Lq6/a;->c()D

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const/4 v0, 0x1

    .line 12
    new-array v0, v0, [Ljava/lang/Object;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    aput-object p1, v0, v1

    .line 16
    .line 17
    const-string p1, "%.2f"

    .line 18
    .line 19
    invoke-static {p1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    new-instance v0, Lcom/auraudio/music/Activity/H2;

    .line 24
    .line 25
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/H2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 26
    .line 27
    .line 28
    const-string v1, "Q:0.20~20.00"

    .line 29
    .line 30
    invoke-virtual {p0, v1, p1, v0}, Lcom/auraudio/music/Activity/PEQActivity;->R5(Ljava/lang/String;Ljava/lang/String;LP6/k1$a;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final F4(I)I
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p1, v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Ljava/lang/Exception;

    .line 10
    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v2, "filterType outOfRange :"

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-direct {v0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 32
    .line 33
    .line 34
    const/4 p1, 0x0

    .line 35
    :cond_0
    return p1
.end method

.method public final synthetic F5(Lq6/a;Lcom/auraudio/music/peq/view/IndTextView;Landroid/view/View;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/PEQActivity;->L5(Lq6/a;Lcom/auraudio/music/peq/view/IndTextView;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final G4()[F
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "peq_response"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/SmartAv;->getObjectAttr(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, [F

    .line 12
    .line 13
    return-object v0
.end method

.method public final synthetic G5()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->o:Lq6/a;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->U1()D

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    invoke-interface {v0, v1, v2, v3}, Lt5/K;->setPeqValue(Lq6/a;D)[F

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 15
    .line 16
    invoke-interface {v0}, Lt5/K;->changeToNone()V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->l:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 22
    .line 23
    invoke-virtual {v1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->U1()D

    .line 28
    .line 29
    .line 30
    move-result-wide v2

    .line 31
    double-to-float v2, v2

    .line 32
    iget-object v3, p0, Lcom/auraudio/music/Activity/PEQActivity;->l:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 33
    .line 34
    invoke-virtual {v3}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    invoke-interface {v0, v1, v2, v3}, Lt5/K;->setPEQEnable(ZFZ)V

    .line 39
    .line 40
    .line 41
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Lcom/auraudio/music/tools/MmqStateTools;->currentMusicIsMMq()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_1

    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    const v1, 0x7f1303e3

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    :cond_1
    const/4 v0, 0x1

    .line 66
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/PEQActivity;->O5(Z)V

    .line 67
    .line 68
    .line 69
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->k:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 70
    .line 71
    invoke-virtual {v1, v0}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public final H4()I
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const v1, 0x7f060417

    .line 10
    .line 11
    .line 12
    const/4 v2, 0x3

    .line 13
    if-ne v2, v0, :cond_0

    .line 14
    .line 15
    return v1

    .line 16
    :cond_0
    invoke-static {p0}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const-string v2, "green"

    .line 21
    .line 22
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    return v1

    .line 29
    :cond_1
    const-string v1, "custom"

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->u()I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    return v0

    .line 46
    :cond_2
    const v0, 0x7f06002f

    .line 47
    .line 48
    .line 49
    return v0
.end method

.method public final synthetic H5()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/PEQActivity;->O5(Z)V

    .line 7
    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/tools/MmqStateTools;->currentMusicIsMMq()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const v1, 0x7f1303e3

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 34
    .line 35
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->m:Ljava/util/List;

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->U1()D

    .line 38
    .line 39
    .line 40
    move-result-wide v2

    .line 41
    invoke-interface {v0, v1, v2, v3}, Lt5/K;->setPeqValues(Ljava/util/List;D)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 45
    .line 46
    invoke-interface {v0}, Lt5/K;->changeToNone()V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 50
    .line 51
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->l:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 52
    .line 53
    invoke-virtual {v1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->U1()D

    .line 58
    .line 59
    .line 60
    move-result-wide v2

    .line 61
    double-to-float v2, v2

    .line 62
    iget-object v3, p0, Lcom/auraudio/music/Activity/PEQActivity;->l:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 63
    .line 64
    invoke-virtual {v3}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    invoke-interface {v0, v1, v2, v3}, Lt5/K;->setPEQEnable(ZFZ)V

    .line 69
    .line 70
    .line 71
    :cond_1
    return-void
.end method

.method public I()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final I4()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->d5()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const v0, -0xff4742

    .line 8
    .line 9
    .line 10
    return v0

    .line 11
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x3

    .line 20
    if-ne v0, v1, :cond_1

    .line 21
    .line 22
    const v0, 0x55666666

    .line 23
    .line 24
    .line 25
    return v0

    .line 26
    :cond_1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    const/4 v1, 0x2

    .line 35
    if-ne v0, v1, :cond_2

    .line 36
    .line 37
    const v0, -0x11eeb0a4

    .line 38
    .line 39
    .line 40
    return v0

    .line 41
    :cond_2
    const v0, 0x7f0a076d

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;

    .line 49
    .line 50
    invoke-virtual {v0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    instance-of v1, v0, Landroid/graphics/drawable/ColorDrawable;

    .line 55
    .line 56
    if-eqz v1, :cond_3

    .line 57
    .line 58
    check-cast v0, Landroid/graphics/drawable/ColorDrawable;

    .line 59
    .line 60
    invoke-virtual {v0}, Landroid/graphics/drawable/ColorDrawable;->getColor()I

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    const v1, 0x7f0603c6

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    return v0

    .line 75
    :cond_3
    const v0, -0x1199999a

    .line 76
    .line 77
    .line 78
    return v0
.end method

.method public final synthetic I5(Ljava/lang/String;)V
    .locals 1

    .line 1
    const v0, 0x7f0a06ab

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
    const v0, 0x7f0a08fe

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Landroid/widget/TextView;

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final J4()Lr6/l;
    .locals 1

    .line 1
    const v0, 0x7f0a0819

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/Spinner;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/widget/AdapterView;->getSelectedItem()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Lr6/l;

    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_0
    sget-object v0, Lr6/l;->c:Lr6/l;

    .line 20
    .line 21
    return-object v0
.end method

.method public final synthetic J5(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->l:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final K4()I
    .locals 1

    .line 1
    const v0, 0x30d40

    return v0
.end method

.method public final synthetic K5()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->s:Z

    .line 3
    .line 4
    return-void
.end method

.method public final L4()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->e5()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->K4()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    :goto_0
    return v0
.end method

.method public final L5(Lq6/a;Lcom/auraudio/music/peq/view/IndTextView;Landroid/view/View;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->o:Lq6/a;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_2

    .line 5
    .line 6
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 7
    .line 8
    .line 9
    move-result-wide v2

    .line 10
    iget-wide v4, p0, Lcom/auraudio/music/Activity/PEQActivity;->u:J

    .line 11
    .line 12
    sub-long/2addr v2, v4

    .line 13
    const-wide/16 v4, 0x1f4

    .line 14
    .line 15
    cmp-long p1, v2, v4

    .line 16
    .line 17
    if-gez p1, :cond_1

    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->o:Lq6/a;

    .line 20
    .line 21
    iget-boolean p3, p1, Lq6/a;->b:Z

    .line 22
    .line 23
    xor-int/2addr p3, v1

    .line 24
    iput-boolean p3, p1, Lq6/a;->b:Z

    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->k:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 27
    .line 28
    invoke-virtual {p1, p3}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->E4()V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->o:Lq6/a;

    .line 35
    .line 36
    iget-boolean p1, p1, Lq6/a;->b:Z

    .line 37
    .line 38
    invoke-virtual {p2, p1}, Lcom/auraudio/music/peq/view/IndTextView;->setIndEnable(Z)V

    .line 39
    .line 40
    .line 41
    const-wide/16 p1, 0x0

    .line 42
    .line 43
    iput-wide p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->u:J

    .line 44
    .line 45
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 46
    .line 47
    if-eqz p1, :cond_0

    .line 48
    .line 49
    iget-object p2, p0, Lcom/auraudio/music/Activity/PEQActivity;->m:Ljava/util/List;

    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->U1()D

    .line 52
    .line 53
    .line 54
    move-result-wide v0

    .line 55
    invoke-interface {p1, p2, v0, v1}, Lt5/K;->setPeqValues(Ljava/util/List;D)V

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 59
    .line 60
    iget-object p2, p0, Lcom/auraudio/music/Activity/PEQActivity;->l:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 61
    .line 62
    invoke-virtual {p2}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 63
    .line 64
    .line 65
    move-result p2

    .line 66
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->U1()D

    .line 67
    .line 68
    .line 69
    move-result-wide v0

    .line 70
    double-to-float p3, v0

    .line 71
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->l:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 72
    .line 73
    invoke-virtual {v0}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    invoke-interface {p1, p2, p3, v0}, Lt5/K;->setPEQEnable(ZFZ)V

    .line 78
    .line 79
    .line 80
    :cond_0
    return-void

    .line 81
    :cond_1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 82
    .line 83
    .line 84
    move-result-wide p1

    .line 85
    iput-wide p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->u:J

    .line 86
    .line 87
    return-void

    .line 88
    :cond_2
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 89
    .line 90
    .line 91
    move-result-wide v2

    .line 92
    iput-wide v2, p0, Lcom/auraudio/music/Activity/PEQActivity;->u:J

    .line 93
    .line 94
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->o:Lq6/a;

    .line 95
    .line 96
    if-eqz v0, :cond_3

    .line 97
    .line 98
    const/4 v2, 0x0

    .line 99
    iput-boolean v2, v0, Lq6/a;->d:Z

    .line 100
    .line 101
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->p:Lcom/auraudio/music/peq/view/IndTextView;

    .line 102
    .line 103
    if-eqz v0, :cond_4

    .line 104
    .line 105
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    iget-object v2, p0, Lcom/auraudio/music/Activity/PEQActivity;->p:Lcom/auraudio/music/peq/view/IndTextView;

    .line 110
    .line 111
    const v3, 0x7f0603e3

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, v2, v3}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 115
    .line 116
    .line 117
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->p:Lcom/auraudio/music/peq/view/IndTextView;

    .line 118
    .line 119
    sget-object v2, Lcom/auraudio/music/peq/view/IndTextView$a;->d:Lcom/auraudio/music/peq/view/IndTextView$a;

    .line 120
    .line 121
    invoke-virtual {v0, v2}, Lcom/auraudio/music/peq/view/IndTextView;->setTabStyle(Lcom/auraudio/music/peq/view/IndTextView$a;)V

    .line 122
    .line 123
    .line 124
    :cond_4
    iput-boolean v1, p1, Lq6/a;->d:Z

    .line 125
    .line 126
    iput-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->o:Lq6/a;

    .line 127
    .line 128
    iput-object p2, p0, Lcom/auraudio/music/Activity/PEQActivity;->p:Lcom/auraudio/music/peq/view/IndTextView;

    .line 129
    .line 130
    iget-boolean p1, p1, Lq6/a;->b:Z

    .line 131
    .line 132
    invoke-virtual {p2, p1}, Lcom/auraudio/music/peq/view/IndTextView;->setIndEnable(Z)V

    .line 133
    .line 134
    .line 135
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    const v0, 0x7f0603e2

    .line 140
    .line 141
    .line 142
    invoke-virtual {p1, p2, v0}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 143
    .line 144
    .line 145
    const p1, 0x7f0a076d

    .line 146
    .line 147
    .line 148
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    check-cast p1, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;

    .line 153
    .line 154
    invoke-virtual {p1, p3}, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->setCenter(Landroid/view/View;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->Z4()V

    .line 158
    .line 159
    .line 160
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->k:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 161
    .line 162
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->o:Lq6/a;

    .line 163
    .line 164
    iget-boolean v1, v1, Lq6/a;->b:Z

    .line 165
    .line 166
    invoke-virtual {v0, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->E4()V

    .line 170
    .line 171
    .line 172
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->t:[Lcom/auraudio/music/peq/view/IndTextView;

    .line 173
    .line 174
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->o:Lq6/a;

    .line 175
    .line 176
    iget v1, v1, Lq6/a;->a:I

    .line 177
    .line 178
    aget-object v0, v0, v1

    .line 179
    .line 180
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->k:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 181
    .line 182
    invoke-virtual {v1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 183
    .line 184
    .line 185
    move-result v1

    .line 186
    invoke-virtual {v0, v1}, Lcom/auraudio/music/peq/view/IndTextView;->setIndEnable(Z)V

    .line 187
    .line 188
    .line 189
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->j:Landroid/widget/Spinner;

    .line 190
    .line 191
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->o:Lq6/a;

    .line 192
    .line 193
    iget v1, v1, Lq6/a;->h:I

    .line 194
    .line 195
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Activity/PEQActivity;->F4(I)I

    .line 196
    .line 197
    .line 198
    move-result v1

    .line 199
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setSelection(I)V

    .line 200
    .line 201
    .line 202
    invoke-direct {p0}, Lcom/auraudio/music/Activity/PEQActivity;->N5()V

    .line 203
    .line 204
    .line 205
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    new-instance v1, Lcom/auraudio/music/Activity/P2;

    .line 214
    .line 215
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/P2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 216
    .line 217
    .line 218
    iget-wide v2, p0, Lcom/auraudio/music/Activity/PEQActivity;->v:J

    .line 219
    .line 220
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 221
    .line 222
    .line 223
    const-wide/16 v0, 0xc8

    .line 224
    .line 225
    iput-wide v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->v:J

    .line 226
    .line 227
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->U1()D

    .line 228
    .line 229
    .line 230
    move-result-wide v0

    .line 231
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/PEQActivity;->C4(D)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {p1, p3}, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->setSelectedItemView(Landroid/view/View;)V

    .line 235
    .line 236
    .line 237
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->o:Lq6/a;

    .line 238
    .line 239
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/PEQActivity;->W4(Lq6/a;)Lcom/auraudio/music/peq/view/IndTextView$a;

    .line 240
    .line 241
    .line 242
    move-result-object p1

    .line 243
    invoke-virtual {p2, p1}, Lcom/auraudio/music/peq/view/IndTextView;->setTabStyle(Lcom/auraudio/music/peq/view/IndTextView$a;)V

    .line 244
    .line 245
    .line 246
    return-void
.end method

.method public final M4()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->b:Landroid/widget/SeekBar;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/ProgressBar;->getProgress()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->L4()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    add-int/2addr v0, v1

    .line 12
    return v0
.end method

.method public M5(D)I
    .locals 2

    .line 1
    const-wide/high16 v0, 0x4059000000000000L    # 100.0

    mul-double p1, p1, v0

    mul-double p1, p1, v0

    double-to-int p1, p1

    return p1
.end method

.method public final N4()I
    .locals 1

    .line 1
    const v0, -0x15f90

    return v0
.end method

.method public final O4()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->e5()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->N4()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    :goto_0
    return v0
.end method

.method public final O5(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->l:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final P4()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->d:Landroid/widget/SeekBar;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/ProgressBar;->getProgress()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->O4()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    add-int/2addr v0, v1

    .line 12
    return v0
.end method

.method public final P5()V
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
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->w:Ljava/lang/Runnable;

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
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->w:Ljava/lang/Runnable;

    .line 23
    .line 24
    const-wide/16 v2, 0x32

    .line 25
    .line 26
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public Q0(Ljava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/Activity/BaseActivity;->showLoaddingDialog(Ljava/lang/String;Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final Q4()I
    .locals 1

    .line 1
    const v0, -0x15f90

    return v0
.end method

.method public final Q5()V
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
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->x:Ljava/lang/Runnable;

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
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->x:Ljava/lang/Runnable;

    .line 23
    .line 24
    const-wide/16 v2, 0x32

    .line 25
    .line 26
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final R4()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->e5()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->Q4()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    :goto_0
    return v0
.end method

.method public final R5(Ljava/lang/String;Ljava/lang/String;LP6/k1$a;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->r:LP6/k1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LP6/k1;->d()LP6/A;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->r:LP6/k1;

    .line 14
    .line 15
    :cond_0
    new-instance v0, LP6/k1;

    .line 16
    .line 17
    invoke-direct {v0, p0, p1}, LP6/k1;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->r:LP6/k1;

    .line 21
    .line 22
    invoke-virtual {v0, p2, p3}, LP6/k1;->k(Ljava/lang/String;LP6/k1$a;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public S0(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    const v0, 0x7f0a094b

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroid/widget/TextView;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    return-void
.end method

.method public final S4()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->e:Landroid/widget/SeekBar;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/ProgressBar;->getProgress()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->R4()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    add-int/2addr v0, v1

    .line 12
    return v0
.end method

.method public final T4()I
    .locals 1

    .line 1
    const/16 v0, 0x7d0

    return v0
.end method

.method public U1()D
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->S4()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-float v0, v0

    .line 6
    const/high16 v1, 0x42c80000    # 100.0f

    .line 7
    .line 8
    div-float/2addr v0, v1

    .line 9
    div-float/2addr v0, v1

    .line 10
    float-to-double v0, v0

    .line 11
    return-wide v0
.end method

.method public final U4()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->e5()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->T4()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    :goto_0
    return v0
.end method

.method public final U5(ID)V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-wide v1, 0x40d3880000000000L    # 20000.0

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    invoke-static {v1, v2}, Ljava/lang/Math;->log10(D)D

    .line 9
    .line 10
    .line 11
    move-result-wide v1

    .line 12
    const-wide/high16 v3, 0x4034000000000000L    # 20.0

    .line 13
    .line 14
    invoke-static {v3, v4}, Ljava/lang/Math;->log10(D)D

    .line 15
    .line 16
    .line 17
    move-result-wide v5

    .line 18
    sub-double/2addr v1, v5

    .line 19
    const-wide/high16 v5, 0x4079000000000000L    # 400.0

    .line 20
    .line 21
    div-double/2addr v1, v5

    .line 22
    const-wide/high16 v5, 0x4024000000000000L    # 10.0

    .line 23
    .line 24
    invoke-static {v5, v6, v1, v2}, Ljava/lang/Math;->pow(DD)D

    .line 25
    .line 26
    .line 27
    move-result-wide v1

    .line 28
    const/16 v5, 0x190

    .line 29
    .line 30
    new-array v6, v5, [D

    .line 31
    .line 32
    new-array v7, v5, [D

    .line 33
    .line 34
    const/4 v8, 0x0

    .line 35
    const/4 v9, 0x0

    .line 36
    :goto_0
    if-ge v9, v5, :cond_0

    .line 37
    .line 38
    int-to-double v10, v9

    .line 39
    invoke-static {v1, v2, v10, v11}, Ljava/lang/Math;->pow(DD)D

    .line 40
    .line 41
    .line 42
    move-result-wide v10

    .line 43
    mul-double v10, v10, v3

    .line 44
    .line 45
    aput-wide v10, v6, v9

    .line 46
    .line 47
    invoke-static {v10, v11}, Ljava/lang/Math;->log10(D)D

    .line 48
    .line 49
    .line 50
    move-result-wide v10

    .line 51
    aput-wide v10, v7, v9

    .line 52
    .line 53
    add-int/lit8 v9, v9, 0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    new-instance v12, Ljava/util/ArrayList;

    .line 57
    .line 58
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 59
    .line 60
    .line 61
    new-instance v13, Ljava/util/ArrayList;

    .line 62
    .line 63
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 64
    .line 65
    .line 66
    new-array v1, v5, [D

    .line 67
    .line 68
    new-array v2, v5, [D

    .line 69
    .line 70
    iget-object v3, v0, Lcom/auraudio/music/Activity/PEQActivity;->m:Ljava/util/List;

    .line 71
    .line 72
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    const/4 v4, 0x0

    .line 77
    :goto_1
    if-ge v4, v3, :cond_6

    .line 78
    .line 79
    iget-object v5, v0, Lcom/auraudio/music/Activity/PEQActivity;->m:Ljava/util/List;

    .line 80
    .line 81
    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    check-cast v5, Lq6/a;

    .line 86
    .line 87
    iget-boolean v9, v5, Lq6/a;->b:Z

    .line 88
    .line 89
    if-nez v9, :cond_2

    .line 90
    .line 91
    :cond_1
    :goto_2
    move/from16 v9, p1

    .line 92
    .line 93
    goto/16 :goto_4

    .line 94
    .line 95
    :cond_2
    iget v9, v5, Lq6/a;->h:I

    .line 96
    .line 97
    invoke-virtual {v0, v9}, Lcom/auraudio/music/Activity/PEQActivity;->B4(I)Lr6/l;

    .line 98
    .line 99
    .line 100
    move-result-object v9

    .line 101
    sget-object v10, Lr6/l;->j:Lr6/l;

    .line 102
    .line 103
    if-ne v9, v10, :cond_3

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_3
    invoke-static {}, Lr6/i;->b()Lr6/i;

    .line 107
    .line 108
    .line 109
    move-result-object v10

    .line 110
    invoke-virtual {v10, v9}, Lr6/i;->a(Lr6/l;)Lr6/m;

    .line 111
    .line 112
    .line 113
    move-result-object v14

    .line 114
    invoke-virtual {v5}, Lq6/a;->a()D

    .line 115
    .line 116
    .line 117
    move-result-wide v15

    .line 118
    invoke-virtual {v5}, Lq6/a;->c()D

    .line 119
    .line 120
    .line 121
    move-result-wide v17

    .line 122
    invoke-virtual {v5}, Lq6/a;->b()D

    .line 123
    .line 124
    .line 125
    move-result-wide v19

    .line 126
    move/from16 v21, p1

    .line 127
    .line 128
    invoke-interface/range {v14 .. v21}, Lr6/m;->a(DDDI)Lq6/b;

    .line 129
    .line 130
    .line 131
    move-result-object v5

    .line 132
    invoke-virtual {v5}, Lq6/b;->d()D

    .line 133
    .line 134
    .line 135
    move-result-wide v9

    .line 136
    invoke-static {v9, v10}, Ljava/lang/Double;->isNaN(D)Z

    .line 137
    .line 138
    .line 139
    move-result v9

    .line 140
    if-nez v9, :cond_1

    .line 141
    .line 142
    invoke-virtual {v5}, Lq6/b;->e()D

    .line 143
    .line 144
    .line 145
    move-result-wide v9

    .line 146
    invoke-static {v9, v10}, Ljava/lang/Double;->isNaN(D)Z

    .line 147
    .line 148
    .line 149
    move-result v9

    .line 150
    if-nez v9, :cond_1

    .line 151
    .line 152
    invoke-virtual {v5}, Lq6/b;->f()D

    .line 153
    .line 154
    .line 155
    move-result-wide v9

    .line 156
    invoke-static {v9, v10}, Ljava/lang/Double;->isNaN(D)Z

    .line 157
    .line 158
    .line 159
    move-result v9

    .line 160
    if-nez v9, :cond_1

    .line 161
    .line 162
    invoke-virtual {v5}, Lq6/b;->a()D

    .line 163
    .line 164
    .line 165
    move-result-wide v9

    .line 166
    invoke-static {v9, v10}, Ljava/lang/Double;->isNaN(D)Z

    .line 167
    .line 168
    .line 169
    move-result v9

    .line 170
    if-nez v9, :cond_1

    .line 171
    .line 172
    invoke-virtual {v5}, Lq6/b;->b()D

    .line 173
    .line 174
    .line 175
    move-result-wide v9

    .line 176
    invoke-static {v9, v10}, Ljava/lang/Double;->isNaN(D)Z

    .line 177
    .line 178
    .line 179
    move-result v9

    .line 180
    if-nez v9, :cond_1

    .line 181
    .line 182
    invoke-virtual {v5}, Lq6/b;->c()D

    .line 183
    .line 184
    .line 185
    move-result-wide v9

    .line 186
    invoke-static {v9, v10}, Ljava/lang/Double;->isNaN(D)Z

    .line 187
    .line 188
    .line 189
    move-result v9

    .line 190
    if-nez v9, :cond_1

    .line 191
    .line 192
    move/from16 v9, p1

    .line 193
    .line 194
    invoke-static {v5, v9, v6}, Lq6/e;->h(Lq6/b;I[D)[D

    .line 195
    .line 196
    .line 197
    move-result-object v5

    .line 198
    iget-object v10, v0, Lcom/auraudio/music/Activity/PEQActivity;->o:Lq6/a;

    .line 199
    .line 200
    iget v10, v10, Lq6/a;->a:I

    .line 201
    .line 202
    if-ne v4, v10, :cond_4

    .line 203
    .line 204
    move-object v1, v5

    .line 205
    :cond_4
    array-length v10, v5

    .line 206
    const/4 v11, 0x0

    .line 207
    :goto_3
    if-ge v11, v10, :cond_5

    .line 208
    .line 209
    aget-wide v14, v2, v11

    .line 210
    .line 211
    aget-wide v16, v5, v11

    .line 212
    .line 213
    add-double v14, v14, v16

    .line 214
    .line 215
    aput-wide v14, v2, v11

    .line 216
    .line 217
    add-int/lit8 v11, v11, 0x1

    .line 218
    .line 219
    goto :goto_3

    .line 220
    :cond_5
    :goto_4
    add-int/lit8 v4, v4, 0x1

    .line 221
    .line 222
    goto/16 :goto_1

    .line 223
    .line 224
    :cond_6
    invoke-interface {v12, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    invoke-interface {v13, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    invoke-interface {v12, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v2

    .line 234
    check-cast v2, [D

    .line 235
    .line 236
    invoke-interface {v12, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    invoke-interface {v13, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    iget-object v10, v0, Lcom/auraudio/music/Activity/PEQActivity;->a:Lcom/auraudio/music/peq/view/LineView;

    .line 243
    .line 244
    invoke-interface {v13}, Ljava/util/List;->size()I

    .line 245
    .line 246
    .line 247
    move-result v1

    .line 248
    new-array v11, v1, [Ljava/lang/String;

    .line 249
    .line 250
    const/4 v14, 0x1

    .line 251
    move-wide/from16 v15, p2

    .line 252
    .line 253
    invoke-virtual/range {v10 .. v16}, Lcom/auraudio/music/peq/view/LineView;->m([Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZD)V

    .line 254
    .line 255
    .line 256
    return-void
.end method

.method public final V4()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->c:Landroid/widget/SeekBar;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/ProgressBar;->getProgress()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->U4()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    add-int/2addr v0, v1

    .line 12
    return v0
.end method

.method public final W4(Lq6/a;)Lcom/auraudio/music/peq/view/IndTextView$a;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/peq/view/IndTextView$a;->b:Lcom/auraudio/music/peq/view/IndTextView$a;

    .line 2
    .line 3
    iget p1, p1, Lq6/a;->a:I

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/auraudio/music/peq/view/IndTextView$a;->a:Lcom/auraudio/music/peq/view/IndTextView$a;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->m:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    add-int/lit8 v1, v1, -0x1

    .line 17
    .line 18
    if-ne p1, v1, :cond_1

    .line 19
    .line 20
    sget-object v0, Lcom/auraudio/music/peq/view/IndTextView$a;->c:Lcom/auraudio/music/peq/view/IndTextView$a;

    .line 21
    .line 22
    :cond_1
    :goto_0
    return-object v0
.end method

.method public final X4()I
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->d5()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f08021d

    .line 6
    .line 7
    .line 8
    const v2, 0x7f080220

    .line 9
    .line 10
    .line 11
    const/4 v3, 0x5

    .line 12
    const v4, 0x7f08021e

    .line 13
    .line 14
    .line 15
    const/4 v5, 0x2

    .line 16
    if-eqz v0, :cond_3

    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-ne v0, v5, :cond_0

    .line 27
    .line 28
    return v4

    .line 29
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    const/4 v4, 0x4

    .line 38
    if-ne v0, v4, :cond_1

    .line 39
    .line 40
    const v0, 0x7f080223

    .line 41
    .line 42
    .line 43
    return v0

    .line 44
    :cond_1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-ne v0, v3, :cond_2

    .line 53
    .line 54
    return v2

    .line 55
    :cond_2
    return v1

    .line 56
    :cond_3
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-ne v0, v5, :cond_4

    .line 65
    .line 66
    return v4

    .line 67
    :cond_4
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-ne v0, v3, :cond_5

    .line 76
    .line 77
    return v2

    .line 78
    :cond_5
    return v1
.end method

.method public Z(Z)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->s:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->l:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Lcom/auraudio/music/Activity/J2;

    .line 9
    .line 10
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Activity/J2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;Z)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    new-instance v0, Lcom/auraudio/music/Activity/K2;

    .line 25
    .line 26
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/K2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 27
    .line 28
    .line 29
    const-wide/16 v1, 0x12c

    .line 30
    .line 31
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final Z4()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->H:Z

    .line 3
    .line 4
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->E:Z

    .line 5
    .line 6
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->D:Z

    .line 7
    .line 8
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->C:Z

    .line 9
    .line 10
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->z:Z

    .line 11
    .line 12
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->y:Z

    .line 13
    .line 14
    return-void
.end method

.method public final a5()V
    .locals 9

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->m:Ljava/util/List;

    .line 7
    .line 8
    const/16 v0, 0xa

    .line 9
    .line 10
    new-array v1, v0, [I

    .line 11
    .line 12
    fill-array-data v1, :array_0

    .line 13
    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    :goto_0
    if-ge v3, v0, :cond_0

    .line 18
    .line 19
    new-instance v4, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v5, "Band"

    .line 25
    .line 26
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    new-instance v5, Lq6/a;

    .line 37
    .line 38
    invoke-direct {v5, v3, v4}, Lq6/a;-><init>(ILjava/lang/String;)V

    .line 39
    .line 40
    .line 41
    aget v4, v1, v3

    .line 42
    .line 43
    mul-int/lit16 v4, v4, 0x2710

    .line 44
    .line 45
    iput v4, v5, Lq6/a;->e:I

    .line 46
    .line 47
    iget-object v4, p0, Lcom/auraudio/music/Activity/PEQActivity;->m:Ljava/util/List;

    .line 48
    .line 49
    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    add-int/lit8 v3, v3, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    const v0, 0x7f0a03bd

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Landroid/widget/LinearLayout;

    .line 63
    .line 64
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->m:Ljava/util/List;

    .line 65
    .line 66
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    new-array v1, v1, [Lcom/auraudio/music/peq/view/IndTextView;

    .line 71
    .line 72
    iput-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->t:[Lcom/auraudio/music/peq/view/IndTextView;

    .line 73
    .line 74
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->m:Ljava/util/List;

    .line 75
    .line 76
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    const/4 v3, 0x0

    .line 81
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 82
    .line 83
    .line 84
    move-result v4

    .line 85
    if-eqz v4, :cond_2

    .line 86
    .line 87
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    check-cast v4, Lq6/a;

    .line 92
    .line 93
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->d5()Z

    .line 94
    .line 95
    .line 96
    move-result v5

    .line 97
    if-eqz v5, :cond_1

    .line 98
    .line 99
    const v5, 0x7f0d0256

    .line 100
    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_1
    const v5, 0x7f0d0255

    .line 104
    .line 105
    .line 106
    :goto_2
    invoke-static {p0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    const/4 v7, 0x0

    .line 111
    invoke-virtual {v6, v5, v7}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    const v6, 0x7f0a0981

    .line 116
    .line 117
    .line 118
    invoke-virtual {v5, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 119
    .line 120
    .line 121
    move-result-object v6

    .line 122
    check-cast v6, Lcom/auraudio/music/peq/view/IndTextView;

    .line 123
    .line 124
    iget-object v7, v4, Lq6/a;->c:Ljava/lang/String;

    .line 125
    .line 126
    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 127
    .line 128
    .line 129
    iget-boolean v7, v4, Lq6/a;->b:Z

    .line 130
    .line 131
    invoke-virtual {v6, v7}, Lcom/auraudio/music/peq/view/IndTextView;->setIndEnable(Z)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->I4()I

    .line 135
    .line 136
    .line 137
    move-result v7

    .line 138
    invoke-virtual {v6, v7}, Lcom/auraudio/music/peq/view/IndTextView;->setSelectColor(I)V

    .line 139
    .line 140
    .line 141
    iget-object v7, p0, Lcom/auraudio/music/Activity/PEQActivity;->t:[Lcom/auraudio/music/peq/view/IndTextView;

    .line 142
    .line 143
    add-int/lit8 v8, v3, 0x1

    .line 144
    .line 145
    aput-object v6, v7, v3

    .line 146
    .line 147
    invoke-virtual {v0, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 148
    .line 149
    .line 150
    new-instance v3, Lcom/auraudio/music/Activity/L2;

    .line 151
    .line 152
    invoke-direct {v3, p0, v4, v6, v5}, Lcom/auraudio/music/Activity/L2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;Lq6/a;Lcom/auraudio/music/peq/view/IndTextView;Landroid/view/View;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v5, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 156
    .line 157
    .line 158
    move v3, v8

    .line 159
    goto :goto_1

    .line 160
    :cond_2
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    invoke-virtual {v1}, Landroid/view/View;->performClick()Z

    .line 165
    .line 166
    .line 167
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->d5()Z

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    if-eqz v1, :cond_3

    .line 172
    .line 173
    const v1, 0x3338c5ba

    .line 174
    .line 175
    .line 176
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 177
    .line 178
    .line 179
    :cond_3
    return-void

    .line 180
    nop

    .line 181
    :array_0
    .array-data 4
        0x1f
        0x3e
        0x7d
        0xfa
        0x1f4
        0x3e8
        0x7d0
        0xfa0
        0x1f40
        0x3e80
    .end array-data
.end method

.method public final b5()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->e5()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x4e20

    .line 6
    .line 7
    const v2, 0x15f90

    .line 8
    .line 9
    .line 10
    const v3, 0x30d40

    .line 11
    .line 12
    .line 13
    const v4, 0xbebc200

    .line 14
    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->b:Landroid/widget/SeekBar;

    .line 19
    .line 20
    invoke-virtual {v0, v4}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->b:Landroid/widget/SeekBar;

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->K4()I

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    invoke-static {v0, v4}, Lcom/auraudio/music/Activity/r2;->a(Landroid/widget/SeekBar;I)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->c:Landroid/widget/SeekBar;

    .line 33
    .line 34
    invoke-virtual {v0, v3}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->c:Landroid/widget/SeekBar;

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->T4()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    invoke-static {v0, v3}, Lcom/auraudio/music/Activity/r2;->a(Landroid/widget/SeekBar;I)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->d:Landroid/widget/SeekBar;

    .line 47
    .line 48
    invoke-virtual {v0, v2}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->d:Landroid/widget/SeekBar;

    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->N4()I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    invoke-static {v0, v2}, Lcom/auraudio/music/Activity/r2;->a(Landroid/widget/SeekBar;I)V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->e:Landroid/widget/SeekBar;

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->e:Landroid/widget/SeekBar;

    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->Q4()I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    invoke-static {v0, v1}, Lcom/auraudio/music/Activity/r2;->a(Landroid/widget/SeekBar;I)V

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->b:Landroid/widget/SeekBar;

    .line 76
    .line 77
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->L4()I

    .line 78
    .line 79
    .line 80
    move-result v5

    .line 81
    sub-int/2addr v4, v5

    .line 82
    invoke-virtual {v0, v4}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 83
    .line 84
    .line 85
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->c:Landroid/widget/SeekBar;

    .line 86
    .line 87
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->U4()I

    .line 88
    .line 89
    .line 90
    move-result v4

    .line 91
    sub-int/2addr v3, v4

    .line 92
    invoke-virtual {v0, v3}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 93
    .line 94
    .line 95
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->d:Landroid/widget/SeekBar;

    .line 96
    .line 97
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->O4()I

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    sub-int/2addr v2, v3

    .line 102
    invoke-virtual {v0, v2}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 103
    .line 104
    .line 105
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->e:Landroid/widget/SeekBar;

    .line 106
    .line 107
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->R4()I

    .line 108
    .line 109
    .line 110
    move-result v2

    .line 111
    sub-int/2addr v1, v2

    .line 112
    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 113
    .line 114
    .line 115
    :goto_0
    return-void
.end method

.method public final c5()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->H:Z

    .line 3
    .line 4
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->E:Z

    .line 5
    .line 6
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->D:Z

    .line 7
    .line 8
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->C:Z

    .line 9
    .line 10
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->z:Z

    .line 11
    .line 12
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->y:Z

    .line 13
    .line 14
    return-void
.end method

.method public final d5()Z
    .locals 2

    .line 1
    const-string v0, "miku"

    .line 2
    .line 3
    invoke-static {p0}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public final e5()Z
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1b

    .line 4
    .line 5
    if-le v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public f0(Landroid/graphics/Bitmap;)V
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

.method public g1(Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;)V
    .locals 8

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    iget-object v0, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_1

    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->p:Lcom/auraudio/music/peq/view/IndTextView;

    .line 10
    .line 11
    const v1, 0x7f0603e3

    .line 12
    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v2, p0, Lcom/auraudio/music/Activity/PEQActivity;->p:Lcom/auraudio/music/peq/view/IndTextView;

    .line 21
    .line 22
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->p:Lcom/auraudio/music/peq/view/IndTextView;

    .line 26
    .line 27
    sget-object v2, Lcom/auraudio/music/peq/view/IndTextView$a;->d:Lcom/auraudio/music/peq/view/IndTextView$a;

    .line 28
    .line 29
    invoke-virtual {v0, v2}, Lcom/auraudio/music/peq/view/IndTextView;->setTabStyle(Lcom/auraudio/music/peq/view/IndTextView$a;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    iget-object v0, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    .line 33
    .line 34
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    iget-object v2, p0, Lcom/auraudio/music/Activity/PEQActivity;->m:Ljava/util/List;

    .line 39
    .line 40
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    const/4 v2, 0x0

    .line 49
    const/4 v3, 0x0

    .line 50
    :goto_0
    if-ge v3, v0, :cond_2

    .line 51
    .line 52
    iget-object v4, p0, Lcom/auraudio/music/Activity/PEQActivity;->m:Ljava/util/List;

    .line 53
    .line 54
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    check-cast v4, Lq6/a;

    .line 59
    .line 60
    iget-object v5, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    .line 61
    .line 62
    invoke-interface {v5, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    check-cast v5, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    .line 67
    .line 68
    iget-wide v6, v5, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->freq:D

    .line 69
    .line 70
    invoke-virtual {v4, v6, v7}, Lq6/a;->e(D)V

    .line 71
    .line 72
    .line 73
    iget-wide v6, v5, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->q:D

    .line 74
    .line 75
    invoke-virtual {v4, v6, v7}, Lq6/a;->h(D)V

    .line 76
    .line 77
    .line 78
    iget-wide v6, v5, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->gain:D

    .line 79
    .line 80
    invoke-virtual {v4, v6, v7}, Lq6/a;->f(D)V

    .line 81
    .line 82
    .line 83
    iget v6, v5, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->on:I

    .line 84
    .line 85
    invoke-virtual {v4, v6}, Lq6/a;->g(I)V

    .line 86
    .line 87
    .line 88
    iget v5, v5, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->filter:I

    .line 89
    .line 90
    invoke-virtual {v4, v5}, Lq6/a;->d(I)V

    .line 91
    .line 92
    .line 93
    iget-object v5, p0, Lcom/auraudio/music/Activity/PEQActivity;->t:[Lcom/auraudio/music/peq/view/IndTextView;

    .line 94
    .line 95
    aget-object v5, v5, v3

    .line 96
    .line 97
    iget-boolean v4, v4, Lq6/a;->b:Z

    .line 98
    .line 99
    invoke-virtual {v5, v4}, Lcom/auraudio/music/peq/view/IndTextView;->setIndEnable(Z)V

    .line 100
    .line 101
    .line 102
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    iget-object v5, p0, Lcom/auraudio/music/Activity/PEQActivity;->t:[Lcom/auraudio/music/peq/view/IndTextView;

    .line 107
    .line 108
    aget-object v5, v5, v3

    .line 109
    .line 110
    invoke-virtual {v4, v5, v1}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 111
    .line 112
    .line 113
    add-int/lit8 v3, v3, 0x1

    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->m:Ljava/util/List;

    .line 117
    .line 118
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    check-cast v0, Lq6/a;

    .line 123
    .line 124
    iput-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->o:Lq6/a;

    .line 125
    .line 126
    const/4 v1, 0x1

    .line 127
    iput-boolean v1, v0, Lq6/a;->d:Z

    .line 128
    .line 129
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->t:[Lcom/auraudio/music/peq/view/IndTextView;

    .line 130
    .line 131
    aget-object v1, v1, v2

    .line 132
    .line 133
    iput-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->p:Lcom/auraudio/music/peq/view/IndTextView;

    .line 134
    .line 135
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/PEQActivity;->W4(Lq6/a;)Lcom/auraudio/music/peq/view/IndTextView$a;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-virtual {v1, v0}, Lcom/auraudio/music/peq/view/IndTextView;->setTabStyle(Lcom/auraudio/music/peq/view/IndTextView$a;)V

    .line 140
    .line 141
    .line 142
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->p:Lcom/auraudio/music/peq/view/IndTextView;

    .line 147
    .line 148
    const v3, 0x7f0603e2

    .line 149
    .line 150
    .line 151
    invoke-virtual {v0, v1, v3}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->Z4()V

    .line 155
    .line 156
    .line 157
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->j:Landroid/widget/Spinner;

    .line 158
    .line 159
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->o:Lq6/a;

    .line 160
    .line 161
    iget v1, v1, Lq6/a;->h:I

    .line 162
    .line 163
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Activity/PEQActivity;->F4(I)I

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setSelection(I)V

    .line 168
    .line 169
    .line 170
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->k:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 171
    .line 172
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->o:Lq6/a;

    .line 173
    .line 174
    iget-boolean v1, v1, Lq6/a;->b:Z

    .line 175
    .line 176
    invoke-virtual {v0, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->E4()V

    .line 180
    .line 181
    .line 182
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->t:[Lcom/auraudio/music/peq/view/IndTextView;

    .line 187
    .line 188
    aget-object v1, v1, v2

    .line 189
    .line 190
    invoke-virtual {v0, v1, v3}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 191
    .line 192
    .line 193
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->e:Landroid/widget/SeekBar;

    .line 194
    .line 195
    iget-wide v1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->pre_amp:D

    .line 196
    .line 197
    invoke-virtual {p0, v1, v2}, Lcom/auraudio/music/Activity/PEQActivity;->M5(D)I

    .line 198
    .line 199
    .line 200
    move-result p1

    .line 201
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->R4()I

    .line 202
    .line 203
    .line 204
    move-result v1

    .line 205
    sub-int/2addr p1, v1

    .line 206
    invoke-virtual {v0, p1}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 207
    .line 208
    .line 209
    invoke-direct {p0}, Lcom/auraudio/music/Activity/PEQActivity;->N5()V

    .line 210
    .line 211
    .line 212
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    invoke-virtual {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    new-instance v0, Lcom/auraudio/music/Activity/P2;

    .line 221
    .line 222
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/P2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 223
    .line 224
    .line 225
    const-wide/16 v1, 0x3e8

    .line 226
    .line 227
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 228
    .line 229
    .line 230
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->U1()D

    .line 231
    .line 232
    .line 233
    move-result-wide v0

    .line 234
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/PEQActivity;->C4(D)V

    .line 235
    .line 236
    .line 237
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 238
    .line 239
    if-eqz p1, :cond_3

    .line 240
    .line 241
    sget-boolean v0, Lcom/auraudio/music/Activity/PEQActivity;->k0:Z

    .line 242
    .line 243
    if-nez v0, :cond_3

    .line 244
    .line 245
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->m:Ljava/util/List;

    .line 246
    .line 247
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->U1()D

    .line 248
    .line 249
    .line 250
    move-result-wide v1

    .line 251
    invoke-interface {p1, v0, v1, v2}, Lt5/K;->setPeqValues(Ljava/util/List;D)V

    .line 252
    .line 253
    .line 254
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 255
    .line 256
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->l:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 257
    .line 258
    invoke-virtual {v0}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 259
    .line 260
    .line 261
    move-result v0

    .line 262
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->U1()D

    .line 263
    .line 264
    .line 265
    move-result-wide v1

    .line 266
    double-to-float v1, v1

    .line 267
    iget-object v2, p0, Lcom/auraudio/music/Activity/PEQActivity;->l:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 268
    .line 269
    invoke-virtual {v2}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 270
    .line 271
    .line 272
    move-result v2

    .line 273
    invoke-interface {p1, v0, v1, v2}, Lt5/K;->setPEQEnable(ZFZ)V

    .line 274
    .line 275
    .line 276
    :cond_3
    :goto_1
    return-void
.end method

.method public h1()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/Activity/PEQActivity;->k0:Z

    .line 2
    .line 3
    return v0
.end method

.method public final synthetic h5(Ljava/lang/String;)Z
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-static {p1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 3
    .line 4
    .line 5
    move-result-wide v1

    .line 6
    const-wide/high16 v3, -0x3fde000000000000L    # -9.0

    .line 7
    .line 8
    cmpg-double p1, v1, v3

    .line 9
    .line 10
    if-ltz p1, :cond_2

    .line 11
    .line 12
    const-wide/high16 v3, 0x4022000000000000L    # 9.0

    .line 13
    .line 14
    cmpl-double p1, v1, v3

    .line 15
    .line 16
    if-lez p1, :cond_0

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->o:Lq6/a;

    .line 20
    .line 21
    const-wide/high16 v3, 0x4059000000000000L    # 100.0

    .line 22
    .line 23
    mul-double v5, v1, v3

    .line 24
    .line 25
    mul-double v5, v5, v3

    .line 26
    .line 27
    invoke-static {v5, v6}, Ljava/lang/Math;->round(D)J

    .line 28
    .line 29
    .line 30
    move-result-wide v3

    .line 31
    long-to-int v4, v3

    .line 32
    iput v4, p1, Lq6/a;->g:I

    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->d:Landroid/widget/SeekBar;

    .line 35
    .line 36
    iget-object v3, p0, Lcom/auraudio/music/Activity/PEQActivity;->o:Lq6/a;

    .line 37
    .line 38
    iget v3, v3, Lq6/a;->g:I

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->O4()I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    sub-int/2addr v3, v4

    .line 45
    invoke-virtual {p1, v3}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->h:Landroid/widget/TextView;

    .line 49
    .line 50
    const v3, 0x7f1304ea

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    const/4 v4, 0x1

    .line 58
    new-array v5, v4, [Ljava/lang/Object;

    .line 59
    .line 60
    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    aput-object v1, v5, v0

    .line 65
    .line 66
    invoke-static {v3, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 71
    .line 72
    .line 73
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 74
    .line 75
    if-eqz p1, :cond_1

    .line 76
    .line 77
    invoke-interface {p1}, Lt5/K;->changeToNone()V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :catch_0
    move-exception p1

    .line 82
    goto :goto_2

    .line 83
    :cond_1
    :goto_0
    return v4

    .line 84
    :cond_2
    :goto_1
    const-string p1, "-9.00~9.00"

    .line 85
    .line 86
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 87
    .line 88
    .line 89
    return v0

    .line 90
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 91
    .line 92
    .line 93
    return v0
.end method

.method public final synthetic i5(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->o:Lq6/a;

    .line 2
    .line 3
    invoke-virtual {p1}, Lq6/a;->b()D

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const/4 v0, 0x1

    .line 12
    new-array v0, v0, [Ljava/lang/Object;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    aput-object p1, v0, v1

    .line 16
    .line 17
    const-string p1, "%.2f"

    .line 18
    .line 19
    invoke-static {p1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    new-instance v0, Lcom/auraudio/music/Activity/Q2;

    .line 24
    .line 25
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/Q2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 26
    .line 27
    .line 28
    const-string v1, "Gain:-9.00~9.00"

    .line 29
    .line 30
    invoke-virtual {p0, v1, p1, v0}, Lcom/auraudio/music/Activity/PEQActivity;->R5(Ljava/lang/String;Ljava/lang/String;LP6/k1$a;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final synthetic j5(Ljava/lang/String;)Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-static {p1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 3
    .line 4
    .line 5
    move-result-wide v1

    .line 6
    const-wide/high16 v3, -0x3fde000000000000L    # -9.0

    .line 7
    .line 8
    cmpg-double p1, v1, v3

    .line 9
    .line 10
    if-ltz p1, :cond_2

    .line 11
    .line 12
    const-wide/high16 v3, 0x4000000000000000L    # 2.0

    .line 13
    .line 14
    cmpl-double p1, v1, v3

    .line 15
    .line 16
    if-lez p1, :cond_0

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->e:Landroid/widget/SeekBar;

    .line 20
    .line 21
    const-wide/high16 v3, 0x4059000000000000L    # 100.0

    .line 22
    .line 23
    mul-double v1, v1, v3

    .line 24
    .line 25
    mul-double v1, v1, v3

    .line 26
    .line 27
    invoke-static {v1, v2}, Ljava/lang/Math;->round(D)J

    .line 28
    .line 29
    .line 30
    move-result-wide v1

    .line 31
    long-to-int v2, v1

    .line 32
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->R4()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    sub-int/2addr v2, v1

    .line 37
    invoke-virtual {p1, v2}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 41
    .line 42
    if-eqz p1, :cond_1

    .line 43
    .line 44
    invoke-interface {p1}, Lt5/K;->changeToNone()V

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 48
    .line 49
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->l:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 50
    .line 51
    invoke-virtual {v1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->U1()D

    .line 56
    .line 57
    .line 58
    move-result-wide v2

    .line 59
    double-to-float v2, v2

    .line 60
    iget-object v3, p0, Lcom/auraudio/music/Activity/PEQActivity;->l:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 61
    .line 62
    invoke-virtual {v3}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    invoke-interface {p1, v1, v2, v3}, Lt5/K;->setPEQEnable(ZFZ)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :catch_0
    move-exception p1

    .line 71
    goto :goto_2

    .line 72
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 73
    return p1

    .line 74
    :cond_2
    :goto_1
    const-string p1, "-9.00~2.00"

    .line 75
    .line 76
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 77
    .line 78
    .line 79
    return v0

    .line 80
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 81
    .line 82
    .line 83
    return v0
.end method

.method public final synthetic k5(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->U1()D

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/4 v0, 0x1

    .line 10
    new-array v0, v0, [Ljava/lang/Object;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    aput-object p1, v0, v1

    .line 14
    .line 15
    const-string p1, "%.2f"

    .line 16
    .line 17
    invoke-static {p1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    new-instance v0, Lcom/auraudio/music/Activity/I2;

    .line 22
    .line 23
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/I2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 24
    .line 25
    .line 26
    const-string v1, "Pre Amp:-9.00~2.00"

    .line 27
    .line 28
    invoke-virtual {p0, v1, p1, v0}, Lcom/auraudio/music/Activity/PEQActivity;->R5(Ljava/lang/String;Ljava/lang/String;LP6/k1$a;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final synthetic l5(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->j:Landroid/widget/Spinner;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/widget/Spinner;->performClick()Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public m0()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lq6/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->m:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public final synthetic m5(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->j:Landroid/widget/Spinner;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/widget/Spinner;->performClick()Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic n5(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->k:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    xor-int/lit8 v0, v0, 0x1

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public o0(Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Activity/G2;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Activity/G2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final synthetic o5(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$d;Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p2}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedPEQSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const/16 v0, 0x8ad

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    invoke-static {p0, v1, p1, p2, v0}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->h4(Landroid/app/Activity;ILcom/auraudio/music/Activity/SoundEffectPrefabsActivity$d;Lcom/auraudio/music/soundeffect/SoundEffectConfig;I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    const/4 p2, 0x2

    .line 5
    if-ne p1, p2, :cond_1

    .line 6
    .line 7
    if-eqz p3, :cond_0

    .line 8
    .line 9
    const-string p1, "result_type"

    .line 10
    .line 11
    invoke-virtual {p3, p1, p2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    const/4 p2, 0x1

    .line 16
    if-ne p1, p2, :cond_0

    .line 17
    .line 18
    const-string p1, "result_data"

    .line 19
    .line 20
    invoke-virtual {p3, p1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iget-object p2, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 25
    .line 26
    if-eqz p2, :cond_0

    .line 27
    .line 28
    invoke-interface {p2, p1}, Lt5/K;->onQrcodeDecoded(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void

    .line 32
    :cond_1
    const/16 p2, 0x9

    .line 33
    .line 34
    if-ne p1, p2, :cond_3

    .line 35
    .line 36
    if-nez p3, :cond_2

    .line 37
    .line 38
    return-void

    .line 39
    :cond_2
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-static {p0, p1}, Ll7/a;->b(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    new-instance p3, Lcom/auraudio/music/Activity/PEQActivity$i;

    .line 52
    .line 53
    invoke-direct {p3, p0}, Lcom/auraudio/music/Activity/PEQActivity$i;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p2, p1, p3}, Lcom/auraudio/music/qr/QrManager;->decodeQrcode(Ljava/lang/String;Lcom/auraudio/music/qr/QrManager$OnDecodeCallback;)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_3
    const/16 p2, 0x8ad

    .line 61
    .line 62
    if-ne p1, p2, :cond_5

    .line 63
    .line 64
    if-nez p3, :cond_4

    .line 65
    .line 66
    return-void

    .line 67
    :cond_4
    const-string p1, "selectedSoundEffectConfig"

    .line 68
    .line 69
    invoke-virtual {p3, p1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    check-cast p1, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 74
    .line 75
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    invoke-virtual {p0, p2}, Lcom/auraudio/music/Activity/PEQActivity;->o0(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    iget-object p2, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 83
    .line 84
    invoke-interface {p2, p1}, Lt5/K;->importDataToLocal(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    invoke-virtual {p2, p1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsPEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 92
    .line 93
    .line 94
    :cond_5
    return-void
.end method

.method public onBackPressed()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/activity/ComponentActivity;->onBackPressed()V

    .line 2
    .line 3
    .line 4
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
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->d5()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    const p1, 0x7f0d004d

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const p1, 0x7f0d004c

    .line 24
    .line 25
    .line 26
    :goto_0
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 27
    .line 28
    .line 29
    invoke-direct {p0}, Lcom/auraudio/music/Activity/PEQActivity;->v2()V

    .line 30
    .line 31
    .line 32
    const p1, 0x7f0a09e9

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/K;->onDestroy()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onPause()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/K;->onPause()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onPause()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onResume()V
    .locals 5

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    sget-boolean v0, Lcom/auraudio/music/Activity/PEQActivity;->k0:Z

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "PEQ_ISOPEN"

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {v0, v1, p0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/PEQActivity;->O5(Z)V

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
    new-instance v1, Lcom/auraudio/music/Activity/PEQActivity$g;

    .line 27
    .line 28
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/PEQActivity$g;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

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
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedPEQSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    new-instance v1, Lcom/auraudio/music/tools/PEQDataApplyTool;

    .line 45
    .line 46
    invoke-direct {v1}, Lcom/auraudio/music/tools/PEQDataApplyTool;-><init>()V

    .line 47
    .line 48
    .line 49
    sget-boolean v2, Lcom/auraudio/music/Activity/PEQActivity;->k0:Z

    .line 50
    .line 51
    if-nez v2, :cond_1

    .line 52
    .line 53
    invoke-virtual {v1, v0, p0}, Lcom/auraudio/music/tools/PEQDataApplyTool;->doApplyValueForEQWithLocal(Lcom/auraudio/music/soundeffect/SoundEffectConfig;Landroid/content/Context;)V

    .line 54
    .line 55
    .line 56
    :cond_1
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    new-instance v3, Lcom/auraudio/music/Activity/PEQActivity$h;

    .line 65
    .line 66
    invoke-direct {v3, p0}, Lcom/auraudio/music/Activity/PEQActivity$h;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 67
    .line 68
    .line 69
    const-string v4, "KEY_PEQ"

    .line 70
    .line 71
    invoke-virtual {v1, v4, v2, v3}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getPluginDataValue(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/reflect/TypeToken;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    check-cast v1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 76
    .line 77
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/PEQActivity;->o0(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    if-eqz v1, :cond_2

    .line 85
    .line 86
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Activity/PEQActivity;->g1(Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;)V

    .line 87
    .line 88
    .line 89
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 90
    .line 91
    if-eqz v0, :cond_3

    .line 92
    .line 93
    invoke-interface {v0}, Lt5/K;->onResume()V

    .line 94
    .line 95
    .line 96
    :cond_3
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

.method public onWindowFocusChanged(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onWindowFocusChanged(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic p5(LP6/L1;ILcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v1, -0x1

    .line 7
    if-ne v1, p2, :cond_1

    .line 8
    .line 9
    invoke-interface {v0}, Lt5/K;->showAddDialog()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, LP6/L1;->g()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_1
    invoke-interface {v0, p3}, Lt5/K;->showEditDialog(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, LP6/L1;->g()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final synthetic q5(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$d;Landroid/view/View;)V
    .locals 7

    .line 1
    new-instance p1, LP6/L1;

    .line 2
    .line 3
    invoke-direct {p1, p0}, LP6/L1;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-virtual {p2}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedPEQSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    new-instance v0, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const-string v2, "KEY_PEQ"

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getDataItemsFromLocal(Ljava/lang/String;)Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v1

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
    move-result v2

    .line 37
    if-eqz v2, :cond_1

    .line 38
    .line 39
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    .line 44
    .line 45
    iget-object v3, v2, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->name:Ljava/lang/String;

    .line 46
    .line 47
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-eqz v3, :cond_0

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    new-instance v3, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 55
    .line 56
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getId()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getName()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    const/4 v6, 0x0

    .line 65
    invoke-direct {v3, v4, v5, v6}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getServerDataId()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {v3, v2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setServerDataId(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_1
    new-instance v1, Ljava/util/HashMap;

    .line 80
    .line 81
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 82
    .line 83
    .line 84
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    if-eqz v3, :cond_3

    .line 93
    .line 94
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    check-cast v3, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 99
    .line 100
    invoke-virtual {v3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerDataId()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    if-eqz v4, :cond_2

    .line 105
    .line 106
    invoke-virtual {v3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerDataId()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    :cond_2
    invoke-virtual {v3, p2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->equals(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v4

    .line 117
    invoke-virtual {v3, v4}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setChecked(Z)V

    .line 118
    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    if-eqz v2, :cond_4

    .line 130
    .line 131
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    check-cast v2, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 136
    .line 137
    invoke-virtual {v2, p2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->equals(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v3

    .line 141
    invoke-virtual {v2, v3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setChecked(Z)V

    .line 142
    .line 143
    .line 144
    goto :goto_2

    .line 145
    :cond_4
    invoke-virtual {p1, v0}, LP6/L1;->n(Ljava/util/List;)V

    .line 146
    .line 147
    .line 148
    new-instance p2, Lcom/auraudio/music/Activity/M2;

    .line 149
    .line 150
    invoke-direct {p2, p0, p1}, Lcom/auraudio/music/Activity/M2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;LP6/L1;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {p1, p2}, LP6/L1;->setOnSaveListener(LP6/L1$b;)V

    .line 154
    .line 155
    .line 156
    const p2, 0x7f1306dd

    .line 157
    .line 158
    .line 159
    invoke-virtual {p0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object p2

    .line 163
    invoke-virtual {p1, p2}, LP6/L1;->o(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    return-void
.end method

.method public final synthetic s5(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V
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
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const-string v2, "hiby://plg_peq/v1/"

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Lcom/auraudio/music/qr/QrManager;->getEncoder(Ljava/lang/String;)Lcom/auraudio/music/qr/QrManager$AbsEncoder;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    iget-object v2, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 28
    .line 29
    check-cast v2, Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 30
    .line 31
    invoke-virtual {v2, v0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->getPeqData(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v1, v2}, Lcom/auraudio/music/qr/QrManager$AbsEncoder;->toBytes(Ljava/lang/Object;)[B

    .line 36
    .line 37
    .line 38
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    :goto_0
    move-object v4, p1

    .line 40
    goto :goto_1

    .line 41
    :catch_0
    move-exception v1

    .line 42
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :goto_1
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    const-string v7, "PEQ"

    .line 51
    .line 52
    const-string v3, "hiby://plg_peq/v1/"

    .line 53
    .line 54
    const v5, 0x7f08008a

    .line 55
    .line 56
    .line 57
    move-object v2, p0

    .line 58
    invoke-static/range {v2 .. v7}, Lcom/auraudio/music/Activity/Activity3/QrcodeActivity;->B3(Landroid/content/Context;Ljava/lang/String;[BILjava/lang/String;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public final synthetic t5(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [B

    .line 3
    .line 4
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    const-string v2, "hiby://plg_peq/v1/"

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Lcom/auraudio/music/qr/QrManager;->getEncoder(Ljava/lang/String;)Lcom/auraudio/music/qr/QrManager$AbsEncoder;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-object v2, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 15
    .line 16
    check-cast v2, Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 17
    .line 18
    invoke-virtual {v2, p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->getPeqData(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v1, v2}, Lcom/auraudio/music/qr/QrManager$AbsEncoder;->toBytes(Ljava/lang/Object;)[B

    .line 23
    .line 24
    .line 25
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    :goto_0
    move-object v4, v0

    .line 27
    goto :goto_1

    .line 28
    :catch_0
    move-exception v1

    .line 29
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :goto_1
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    const-string v7, "PEQ"

    .line 38
    .line 39
    const-string v3, "hiby://plg_peq/v1/"

    .line 40
    .line 41
    const v5, 0x7f08008a

    .line 42
    .line 43
    .line 44
    move-object v2, p0

    .line 45
    invoke-static/range {v2 .. v7}, Lcom/auraudio/music/Activity/Activity3/QrcodeActivity;->B3(Landroid/content/Context;Ljava/lang/String;[BILjava/lang/String;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final synthetic u5(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 2
    .line 3
    instance-of p1, p1, Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 4
    .line 5
    if-eqz p1, :cond_2

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedPEQSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    const-string v0, "_none_"

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    new-instance v0, Ljava/lang/Thread;

    .line 31
    .line 32
    new-instance v1, Lcom/auraudio/music/Activity/F2;

    .line 33
    .line 34
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Activity/F2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 35
    .line 36
    .line 37
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    const v0, 0x7f13053b

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 59
    .line 60
    check-cast p1, Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 61
    .line 62
    new-instance v0, Lcom/auraudio/music/Activity/E2;

    .line 63
    .line 64
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/E2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 65
    .line 66
    .line 67
    const-string v1, "peq"

    .line 68
    .line 69
    const/4 v2, 0x0

    .line 70
    invoke-virtual {p1, v1, v2, v2, v0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->showPluginEditFormDialog(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;Lcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;)V

    .line 71
    .line 72
    .line 73
    :cond_2
    :goto_1
    return-void
.end method

.method public final synthetic v5(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-interface {p1}, Lt5/K;->showImport()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final synthetic w5()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/K;->changeToNone()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/PluginDataManager;->newNonePeqData()Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/PEQActivity;->g1(Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    sget-boolean v1, Lcom/auraudio/music/Activity/PEQActivity;->k0:Z

    .line 22
    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->m:Ljava/util/List;

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->U1()D

    .line 28
    .line 29
    .line 30
    move-result-wide v2

    .line 31
    invoke-interface {v0, v1, v2, v3}, Lt5/K;->setPeqValues(Ljava/util/List;D)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 35
    .line 36
    iget-object v1, p0, Lcom/auraudio/music/Activity/PEQActivity;->l:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 37
    .line 38
    invoke-virtual {v1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->U1()D

    .line 43
    .line 44
    .line 45
    move-result-wide v2

    .line 46
    double-to-float v2, v2

    .line 47
    iget-object v3, p0, Lcom/auraudio/music/Activity/PEQActivity;->l:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 48
    .line 49
    invoke-virtual {v3}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    invoke-interface {v0, v1, v2, v3}, Lt5/K;->setPEQEnable(ZFZ)V

    .line 54
    .line 55
    .line 56
    :cond_0
    return-void
.end method

.method public final synthetic x5(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 2
    .line 3
    instance-of v0, p1, Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p1, Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 8
    .line 9
    new-instance v0, Lcom/auraudio/music/Activity/S2;

    .line 10
    .line 11
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/S2;-><init>(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, p0, v0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->showResetMixerSettings(Landroid/content/Context;Lcom/auraudio/music/Presenter/PeqActivityPresenter$OnResetConfirmCallback;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final synthetic y5(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 2
    .line 3
    invoke-interface {p1}, Lt5/K;->onSaveMixerValueClick()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic z5(Landroid/widget/CompoundButton;Z)V
    .locals 3

    .line 1
    iget-boolean p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->y:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->o:Lq6/a;

    .line 7
    .line 8
    iput-boolean p2, p1, Lq6/a;->b:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->U1()D

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/PEQActivity;->C4(D)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 18
    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->o:Lq6/a;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->U1()D

    .line 24
    .line 25
    .line 26
    move-result-wide v1

    .line 27
    invoke-interface {p1, v0, v1, v2}, Lt5/K;->setPeqValue(Lq6/a;D)[F

    .line 28
    .line 29
    .line 30
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->n:Lt5/K;

    .line 31
    .line 32
    if-eqz p1, :cond_2

    .line 33
    .line 34
    invoke-interface {p1}, Lt5/K;->changeToNone()V

    .line 35
    .line 36
    .line 37
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PEQActivity;->E4()V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity;->t:[Lcom/auraudio/music/peq/view/IndTextView;

    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/Activity/PEQActivity;->o:Lq6/a;

    .line 43
    .line 44
    iget v0, v0, Lq6/a;->a:I

    .line 45
    .line 46
    aget-object p1, p1, v0

    .line 47
    .line 48
    invoke-virtual {p1, p2}, Lcom/auraudio/music/peq/view/IndTextView;->setIndEnable(Z)V

    .line 49
    .line 50
    .line 51
    const/4 p1, 0x1

    .line 52
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/PEQActivity;->O5(Z)V

    .line 53
    .line 54
    .line 55
    return-void
.end method
