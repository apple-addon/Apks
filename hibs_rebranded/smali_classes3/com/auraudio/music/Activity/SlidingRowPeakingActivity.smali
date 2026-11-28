.class public Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements LP6/Q0$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$i;,
        Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;,
        Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$l;,
        Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$j;
    }
.end annotation


# static fields
.field public static final ib:I = 0xfa

.field public static final jb:I = 0x64

.field public static final kb:I = 0x1f4


# instance fields
.field public final C:I

.field public C1:I

.field public C2:Landroid/widget/TextView;

.field public final D:I

.field public final E:I

.field public final H:I

.field public final I:[I

.field public I1:Landroid/widget/CheckBox;

.field public I2:F

.field public I4:Ljava/util/concurrent/ExecutorService;

.field public final K:[F

.field public final L:I

.field public final M:I

.field public final O:I

.field public final Q:I

.field public R4:Z

.field public R8:I

.field public Sa:I

.field public final T:I

.field public final T1:I

.field public Ta:I

.field public Ua:Z

.field public final V1:I

.field public V2:I

.field public V3:I

.field public Va:Z

.field public Wa:Z

.field public final X:I

.field public final Xa:I

.field public final Y:I

.field public final Ya:I

.field public final Z:I

.field public final Za:I

.field public a:Lcom/auraudio/music/ui/view/SeekBarGroup;

.field public final ab:I

.field public b:Lcom/auraudio/music/ui/view/SeekBarGroup;

.field public final b1:I

.field public final b2:I

.field public b4:Z

.field public ba:I

.field public bb:I

.field public c:Lcom/auraudio/music/ui/view/SeekBarGroup;

.field public final cb:I

.field public d:Lcom/auraudio/music/ui/view/SeekBarGroup;

.field public final db:I

.field public e:Lcom/auraudio/music/ui/view/SeekBarGroup;

.field public eb:Ljava/lang/Runnable;

.field public f:Lcom/auraudio/music/ui/view/SeekBarGroup;

.field public fb:Ljava/lang/Runnable;

.field public g:Lcom/auraudio/music/ui/view/SeekBarGroup;

.field public final g1:I

.field public final g2:I

.field public gb:Landroid/os/Handler;

.field public h:Lcom/auraudio/music/ui/view/SeekBarGroup;

.field public final h1:I

.field public final h2:I

.field public h3:I

.field public h4:Landroid/widget/ScrollView;

.field public h5:J

.field public h6:I

.field public hb:Landroid/os/Handler;

.field public i:Lcom/auraudio/music/ui/view/SeekBarGroup;

.field public j:Lcom/auraudio/music/ui/view/SeekBarGroup;

.field public k:Landroid/widget/ImageButton;

.field public final k0:I

.field public final k1:I

.field public l:Landroid/widget/ImageButton;

.field public m:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public n:Landroid/widget/TextView;

.field public o:Landroid/widget/TextView;

.field public p:Landroid/widget/TextView;

.field public final p1:I

.field public final p2:I

.field public q:Landroid/widget/TextView;

.field public final q1:I

.field public final q2:I

.field public q3:Z

.field public r:Landroid/widget/TextView;

.field public s:Landroid/widget/TextView;

.field public t:Landroid/widget/TextView;

.field public u:Landroid/widget/TextView;

.field public v:Landroid/widget/TextView;

.field public w:Landroid/widget/TextView;

.field public x:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/ui/view/SeekBarGroup;",
            ">;"
        }
    .end annotation
.end field

.field public final x1:I

.field public final x2:I

.field public y:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LH4/x;",
            ">;"
        }
    .end annotation
.end field

.field public y1:I

.field public y2:Landroid/widget/TextView;

.field public final z:[F


# direct methods
.method public constructor <init>()V
    .locals 11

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->m:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x:Ljava/util/List;

    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 24
    .line 25
    const/4 v0, 0x7

    .line 26
    new-array v1, v0, [F

    .line 27
    .line 28
    fill-array-data v1, :array_0

    .line 29
    .line 30
    .line 31
    iput-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->z:[F

    .line 32
    .line 33
    const/4 v1, 0x2

    .line 34
    iput v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C:I

    .line 35
    .line 36
    const/4 v2, 0x1

    .line 37
    iput v2, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->D:I

    .line 38
    .line 39
    const/4 v3, 0x0

    .line 40
    iput v3, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->E:I

    .line 41
    .line 42
    iput v3, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->H:I

    .line 43
    .line 44
    const/16 v4, 0x64

    .line 45
    .line 46
    const/16 v5, 0xc8

    .line 47
    .line 48
    const/16 v6, 0xd

    .line 49
    .line 50
    new-array v6, v6, [I

    .line 51
    .line 52
    fill-array-data v6, :array_1

    .line 53
    .line 54
    .line 55
    iput-object v6, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I:[I

    .line 56
    .line 57
    const/4 v6, 0x5

    .line 58
    new-array v7, v6, [F

    .line 59
    .line 60
    fill-array-data v7, :array_2

    .line 61
    .line 62
    .line 63
    iput-object v7, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->K:[F

    .line 64
    .line 65
    iput v3, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->L:I

    .line 66
    .line 67
    iput v2, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->M:I

    .line 68
    .line 69
    iput v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->O:I

    .line 70
    .line 71
    const/4 v7, 0x3

    .line 72
    iput v7, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->Q:I

    .line 73
    .line 74
    const/4 v8, 0x4

    .line 75
    iput v8, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->T:I

    .line 76
    .line 77
    iput v6, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->X:I

    .line 78
    .line 79
    const/4 v9, 0x6

    .line 80
    iput v9, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->Y:I

    .line 81
    .line 82
    iput v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->Z:I

    .line 83
    .line 84
    const/16 v10, 0x8

    .line 85
    .line 86
    iput v10, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->k0:I

    .line 87
    .line 88
    const/16 v10, 0x9

    .line 89
    .line 90
    iput v10, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->b1:I

    .line 91
    .line 92
    iput v4, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->g1:I

    .line 93
    .line 94
    const/16 v4, 0x28

    .line 95
    .line 96
    iput v4, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->h1:I

    .line 97
    .line 98
    const/16 v10, 0x14

    .line 99
    .line 100
    iput v10, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->k1:I

    .line 101
    .line 102
    iput v5, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->p1:I

    .line 103
    .line 104
    const/16 v5, 0x50

    .line 105
    .line 106
    iput v5, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->q1:I

    .line 107
    .line 108
    iput v4, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x1:I

    .line 109
    .line 110
    iput v4, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y1:I

    .line 111
    .line 112
    iput v10, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 113
    .line 114
    iput v2, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->T1:I

    .line 115
    .line 116
    iput v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->V1:I

    .line 117
    .line 118
    iput v7, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->b2:I

    .line 119
    .line 120
    const/16 v4, 0x12c

    .line 121
    .line 122
    iput v4, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->g2:I

    .line 123
    .line 124
    iput v8, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->h2:I

    .line 125
    .line 126
    iput v6, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->p2:I

    .line 127
    .line 128
    iput v9, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->q2:I

    .line 129
    .line 130
    iput v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x2:I

    .line 131
    .line 132
    const/4 v0, 0x0

    .line 133
    iput v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I2:F

    .line 134
    .line 135
    const/4 v0, -0x1

    .line 136
    iput v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->V2:I

    .line 137
    .line 138
    iput v3, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->h3:I

    .line 139
    .line 140
    iput-boolean v2, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->q3:Z

    .line 141
    .line 142
    iput v3, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->V3:I

    .line 143
    .line 144
    iput-boolean v2, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->b4:Z

    .line 145
    .line 146
    const-wide/16 v4, 0x0

    .line 147
    .line 148
    iput-wide v4, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->h5:J

    .line 149
    .line 150
    iput v3, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->R8:I

    .line 151
    .line 152
    iput v3, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->ba:I

    .line 153
    .line 154
    iput v3, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->Sa:I

    .line 155
    .line 156
    iput v3, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->Ta:I

    .line 157
    .line 158
    iput-boolean v3, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->Ua:Z

    .line 159
    .line 160
    iput-boolean v3, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->Va:Z

    .line 161
    .line 162
    iput-boolean v3, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->Wa:Z

    .line 163
    .line 164
    iput v3, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->Xa:I

    .line 165
    .line 166
    iput v2, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->Ya:I

    .line 167
    .line 168
    iput v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->Za:I

    .line 169
    .line 170
    iput v7, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->ab:I

    .line 171
    .line 172
    iput v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->bb:I

    .line 173
    .line 174
    iput v2, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->cb:I

    .line 175
    .line 176
    iput v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->db:I

    .line 177
    .line 178
    new-instance v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$c;

    .line 179
    .line 180
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$c;-><init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;)V

    .line 181
    .line 182
    .line 183
    iput-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->eb:Ljava/lang/Runnable;

    .line 184
    .line 185
    new-instance v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$d;

    .line 186
    .line 187
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$d;-><init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;)V

    .line 188
    .line 189
    .line 190
    iput-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->fb:Ljava/lang/Runnable;

    .line 191
    .line 192
    new-instance v0, Landroid/os/Handler;

    .line 193
    .line 194
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 195
    .line 196
    .line 197
    iput-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->gb:Landroid/os/Handler;

    .line 198
    .line 199
    new-instance v0, Landroid/os/Handler;

    .line 200
    .line 201
    new-instance v1, Lcom/auraudio/music/Activity/g3;

    .line 202
    .line 203
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/g3;-><init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;)V

    .line 204
    .line 205
    .line 206
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Handler$Callback;)V

    .line 207
    .line 208
    .line 209
    iput-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->hb:Landroid/os/Handler;

    .line 210
    .line 211
    return-void

    .line 212
    nop

    .line 213
    :array_0
    .array-data 4
        0x3ee28f5c    # 0.4425f
        0x3f3a9931    # 0.7289f
        0x3f5b6ae8    # 0.8571f
        0x3f2aacda    # 0.6667f
        0x3ecee632    # 0.4041f
        0x3fb4fdf4    # 1.414f
        0x3f7db8bb    # 0.9911f
    .end array-data

    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    :array_1
    .array-data 4
        0x21
        0xe7
        0x651
        0x2c37
        0x46
        0x64
        0xc8
        0x28a
        0xbb8
        0x16a8
        0x23f0
        0x1d4c
        0x2710
    .end array-data

    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    :array_2
    .array-data 4
        -0x428a3d71    # -0.06f
        0x3e800000    # 0.25f
        0x3e4ccccd    # 0.2f
        0x3df5c28f    # 0.12f
        0x3dcccccd    # 0.1f
    .end array-data
.end method

.method public static synthetic A3(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;Landroid/widget/TextView;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C2:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic B3(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;LH4/w;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->e4(LH4/w;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C3(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->hb:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic D3(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y1:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic E3(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic F3(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;ILandroid/widget/TextView;Ljava/lang/String;Lcom/auraudio/music/ui/view/SeekbarView;IIII)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p8}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->q4(ILandroid/widget/TextView;Ljava/lang/String;Lcom/auraudio/music/ui/view/SeekbarView;IIII)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic G3(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->b4:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic H3(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->c4(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic I3(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->V2:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic J3(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->q3:Z

    .line 2
    .line 3
    return p1
.end method

.method private L3()Z
    .locals 1

    .line 1
    const-string v0, "getMixer"

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/auraudio/music/tools/Util;->getMixerData(Ljava/lang/String;Landroid/content/Context;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    return v0
.end method

.method public static l4([F)[F
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductAP200()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    array-length v0, p0

    .line 8
    new-array v0, v0, [F

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    array-length v2, p0

    .line 12
    if-ge v1, v2, :cond_1

    .line 13
    .line 14
    const/4 v2, 0x4

    .line 15
    if-ne v1, v2, :cond_0

    .line 16
    .line 17
    aget v2, p0, v1

    .line 18
    .line 19
    const/high16 v3, 0x40000000    # 2.0f

    .line 20
    .line 21
    mul-float v2, v2, v3

    .line 22
    .line 23
    const/high16 v3, 0x40a00000    # 5.0f

    .line 24
    .line 25
    div-float/2addr v2, v3

    .line 26
    aput v2, v0, v1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    aget v2, p0, v1

    .line 30
    .line 31
    aput v2, v0, v1

    .line 32
    .line 33
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    return-object v0

    .line 37
    :cond_2
    return-object p0
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;Landroid/os/Message;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->U3(Landroid/os/Message;)Z

    move-result p0

    return p0
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->lambda$initView$0(Z)V

    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;Landroid/widget/TextView;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y2:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;)Landroid/widget/CheckBox;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I1:Landroid/widget/CheckBox;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public K3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x:Ljava/util/List;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->a:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 9
    .line 10
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x:Ljava/util/List;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->b:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 16
    .line 17
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x:Ljava/util/List;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->c:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 23
    .line 24
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x:Ljava/util/List;

    .line 28
    .line 29
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->d:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 30
    .line 31
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x:Ljava/util/List;

    .line 35
    .line 36
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->e:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 37
    .line 38
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x:Ljava/util/List;

    .line 42
    .line 43
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->f:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 44
    .line 45
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x:Ljava/util/List;

    .line 49
    .line 50
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->g:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 51
    .line 52
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x:Ljava/util/List;

    .line 56
    .line 57
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->h:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 58
    .line 59
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x:Ljava/util/List;

    .line 63
    .line 64
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->i:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 65
    .line 66
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x:Ljava/util/List;

    .line 70
    .line 71
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->j:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 72
    .line 73
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x:Ljava/util/List;

    .line 77
    .line 78
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    const/16 v1, 0xa

    .line 83
    .line 84
    if-ne v0, v1, :cond_0

    .line 85
    .line 86
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->S3()V

    .line 87
    .line 88
    .line 89
    :cond_0
    return-void
.end method

.method public M3([F)V
    .locals 13

    .line 1
    if-eqz p1, :cond_7

    .line 2
    .line 3
    array-length v0, p1

    .line 4
    div-int/lit8 v0, v0, 0x2

    .line 5
    .line 6
    array-length v1, p1

    .line 7
    new-array v2, v0, [F

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x0

    .line 11
    :goto_0
    if-ge v4, v0, :cond_0

    .line 12
    .line 13
    int-to-double v5, v0

    .line 14
    const-wide v7, 0x3feb333333333333L    # 0.85

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    mul-double v7, v7, v5

    .line 20
    .line 21
    int-to-double v9, v4

    .line 22
    const-wide v11, 0x3fc3333333333333L    # 0.15

    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    mul-double v11, v11, v5

    .line 28
    .line 29
    sub-double/2addr v9, v11

    .line 30
    invoke-static {v9, v10}, Ljava/lang/Math;->abs(D)D

    .line 31
    .line 32
    .line 33
    move-result-wide v9

    .line 34
    sub-double/2addr v7, v9

    .line 35
    div-double/2addr v7, v5

    .line 36
    const-wide/high16 v5, 0x3ff8000000000000L    # 1.5

    .line 37
    .line 38
    mul-double v7, v7, v5

    .line 39
    .line 40
    const-wide/high16 v5, 0x3ff0000000000000L    # 1.0

    .line 41
    .line 42
    add-double/2addr v7, v5

    .line 43
    double-to-float v5, v7

    .line 44
    aput v5, v2, v4

    .line 45
    .line 46
    add-int/lit8 v4, v4, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    const/4 v4, 0x0

    .line 50
    move v5, v0

    .line 51
    const/4 v6, 0x0

    .line 52
    :goto_1
    if-ge v5, v1, :cond_2

    .line 53
    .line 54
    aget v7, p1, v5

    .line 55
    .line 56
    cmpl-float v8, v6, v7

    .line 57
    .line 58
    if-lez v8, :cond_1

    .line 59
    .line 60
    move v6, v7

    .line 61
    :cond_1
    add-int/lit8 v5, v5, 0x1

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_2
    move v5, v0

    .line 65
    const/4 v7, 0x0

    .line 66
    const/4 v8, 0x0

    .line 67
    :goto_2
    if-ge v5, v1, :cond_4

    .line 68
    .line 69
    aget v9, p1, v5

    .line 70
    .line 71
    cmpl-float v10, v9, v6

    .line 72
    .line 73
    if-lez v10, :cond_3

    .line 74
    .line 75
    sub-float/2addr v9, v6

    .line 76
    sub-int v10, v5, v0

    .line 77
    .line 78
    aget v10, v2, v10

    .line 79
    .line 80
    mul-float v9, v9, v10

    .line 81
    .line 82
    add-float/2addr v8, v9

    .line 83
    goto :goto_3

    .line 84
    :cond_3
    sub-float v9, v6, v9

    .line 85
    .line 86
    sub-int v10, v5, v0

    .line 87
    .line 88
    aget v10, v2, v10

    .line 89
    .line 90
    mul-float v9, v9, v10

    .line 91
    .line 92
    add-float/2addr v7, v9

    .line 93
    :goto_3
    add-int/lit8 v5, v5, 0x1

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_4
    float-to-double v9, v7

    .line 97
    add-float/2addr v7, v8

    .line 98
    float-to-double v7, v7

    .line 99
    const-wide v11, 0x3fe999999999999aL    # 0.8

    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    mul-double v7, v7, v11

    .line 105
    .line 106
    cmpg-double v5, v9, v7

    .line 107
    .line 108
    if-gez v5, :cond_6

    .line 109
    .line 110
    float-to-double v5, v6

    .line 111
    const-wide/high16 v7, 0x3fe0000000000000L    # 0.5

    .line 112
    .line 113
    add-double/2addr v5, v7

    .line 114
    double-to-float v6, v5

    .line 115
    move v5, v0

    .line 116
    const/4 v7, 0x0

    .line 117
    const/4 v8, 0x0

    .line 118
    :goto_4
    if-ge v5, v1, :cond_4

    .line 119
    .line 120
    aget v9, p1, v5

    .line 121
    .line 122
    cmpl-float v10, v9, v6

    .line 123
    .line 124
    if-lez v10, :cond_5

    .line 125
    .line 126
    sub-float/2addr v9, v6

    .line 127
    sub-int v10, v5, v0

    .line 128
    .line 129
    aget v10, v2, v10

    .line 130
    .line 131
    mul-float v9, v9, v10

    .line 132
    .line 133
    add-float/2addr v8, v9

    .line 134
    goto :goto_5

    .line 135
    :cond_5
    sub-float v9, v6, v9

    .line 136
    .line 137
    sub-int v10, v5, v0

    .line 138
    .line 139
    aget v10, v2, v10

    .line 140
    .line 141
    mul-float v9, v9, v10

    .line 142
    .line 143
    add-float/2addr v7, v9

    .line 144
    :goto_5
    add-int/lit8 v5, v5, 0x1

    .line 145
    .line 146
    goto :goto_4

    .line 147
    :cond_6
    neg-float p1, v6

    .line 148
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    new-instance v1, Ljava/lang/StringBuilder;

    .line 153
    .line 154
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    const-string v2, ""

    .line 161
    .line 162
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    const-string v2, "mixer_preamp"

    .line 170
    .line 171
    invoke-virtual {v0, v2, v1, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 172
    .line 173
    .line 174
    invoke-static {}, Lcom/auraudio/music/tools/PeakingMixerTools;->getInstance()Lcom/auraudio/music/tools/PeakingMixerTools;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/PeakingMixerTools;->setApplicationSeetingPreamp(F)V

    .line 179
    .line 180
    .line 181
    iput p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I2:F

    .line 182
    .line 183
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 184
    .line 185
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    check-cast v0, LH4/x;

    .line 190
    .line 191
    invoke-virtual {v0, p1}, LH4/x;->j(F)V

    .line 192
    .line 193
    .line 194
    :cond_7
    return-void
.end method

.method public N3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x:Ljava/util/List;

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
    check-cast v1, Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/auraudio/music/ui/view/SeekBarGroup;->getSeekbarView()Lcom/auraudio/music/ui/view/SeekbarView;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Lcom/auraudio/music/ui/view/SeekbarView;->g()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method public O3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x:Ljava/util/List;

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
    check-cast v1, Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/auraudio/music/ui/view/SeekBarGroup;->getSeekbarView()Lcom/auraudio/music/ui/view/SeekbarView;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Lcom/auraudio/music/ui/view/SeekbarView;->q()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method public P3()I
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "mixer_model"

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

.method public Q3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->k:Landroid/widget/ImageButton;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$e;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$e;-><init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->l:Landroid/widget/ImageButton;

    .line 12
    .line 13
    new-instance v1, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$f;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$f;-><init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public R3(I)V
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "mixer_model"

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
    const/4 v1, 0x1

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    const/16 v0, 0x28

    .line 16
    .line 17
    iput v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->V3:I

    .line 18
    .line 19
    const/16 v2, -0x14

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v3, 0x2

    .line 23
    if-ne v0, v3, :cond_1

    .line 24
    .line 25
    const/16 v0, 0x50

    .line 26
    .line 27
    iput v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->V3:I

    .line 28
    .line 29
    const/16 v2, -0x28

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 v3, 0x3

    .line 33
    if-ne v0, v3, :cond_2

    .line 34
    .line 35
    const/16 v0, 0xc8

    .line 36
    .line 37
    iput v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->V3:I

    .line 38
    .line 39
    const/16 v2, -0x64

    .line 40
    .line 41
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->m:Ljava/util/List;

    .line 42
    .line 43
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 44
    .line 45
    .line 46
    :goto_1
    iget v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->V3:I

    .line 47
    .line 48
    if-ge v2, v0, :cond_3

    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->m:Ljava/util/List;

    .line 51
    .line 52
    new-instance v3, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v4, ""

    .line 61
    .line 62
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    add-int/lit8 v2, v2, 0x1

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_3
    if-eq p1, v1, :cond_4

    .line 76
    .line 77
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->u4()V

    .line 78
    .line 79
    .line 80
    :cond_4
    return-void
.end method

.method public S3()V
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "mixer_model"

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
    const/4 v3, 0x3

    .line 13
    if-eqz v0, :cond_3

    .line 14
    .line 15
    const/16 v1, 0x28

    .line 16
    .line 17
    const/4 v4, 0x1

    .line 18
    if-eq v0, v4, :cond_2

    .line 19
    .line 20
    const/4 v4, 0x2

    .line 21
    if-eq v0, v4, :cond_1

    .line 22
    .line 23
    if-eq v0, v3, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/16 v0, 0x64

    .line 27
    .line 28
    iput v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 29
    .line 30
    const/16 v0, 0xc8

    .line 31
    .line 32
    iput v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y1:I

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    iput v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 36
    .line 37
    const/16 v0, 0x50

    .line 38
    .line 39
    iput v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y1:I

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    const/16 v0, 0x14

    .line 43
    .line 44
    iput v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 45
    .line 46
    iput v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y1:I

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0, v1, v3, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 54
    .line 55
    .line 56
    :goto_0
    iget v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->h3:I

    .line 57
    .line 58
    if-nez v0, :cond_4

    .line 59
    .line 60
    iget v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y1:I

    .line 61
    .line 62
    iput v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->h3:I

    .line 63
    .line 64
    :cond_4
    invoke-direct {p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->L3()Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    :goto_1
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x:Ljava/util/List;

    .line 69
    .line 70
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-ge v2, v1, :cond_6

    .line 75
    .line 76
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x:Ljava/util/List;

    .line 77
    .line 78
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    check-cast v1, Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 83
    .line 84
    invoke-virtual {v1}, Lcom/auraudio/music/ui/view/SeekBarGroup;->getSeekbarView()Lcom/auraudio/music/ui/view/SeekbarView;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    iget v3, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y1:I

    .line 89
    .line 90
    invoke-virtual {v1, v3}, Lcom/auraudio/music/ui/view/SeekbarView;->setSeekbarMax(I)V

    .line 91
    .line 92
    .line 93
    if-nez v0, :cond_5

    .line 94
    .line 95
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x:Ljava/util/List;

    .line 96
    .line 97
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    check-cast v1, Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 102
    .line 103
    invoke-virtual {v1}, Lcom/auraudio/music/ui/view/SeekBarGroup;->getSeekbarView()Lcom/auraudio/music/ui/view/SeekbarView;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    iget v3, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 108
    .line 109
    int-to-float v3, v3

    .line 110
    invoke-virtual {v1, v3}, Lcom/auraudio/music/ui/view/SeekbarView;->setProgress(F)V

    .line 111
    .line 112
    .line 113
    :cond_5
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x:Ljava/util/List;

    .line 114
    .line 115
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    check-cast v1, Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 120
    .line 121
    invoke-virtual {v1}, Lcom/auraudio/music/ui/view/SeekBarGroup;->getSeekbarView()Lcom/auraudio/music/ui/view/SeekbarView;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    iget-object v3, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->h4:Landroid/widget/ScrollView;

    .line 126
    .line 127
    invoke-virtual {v1, v3}, Lcom/auraudio/music/ui/view/SeekbarView;->setScrollView(Landroid/widget/ScrollView;)V

    .line 128
    .line 129
    .line 130
    add-int/lit8 v2, v2, 0x1

    .line 131
    .line 132
    goto :goto_1

    .line 133
    :cond_6
    return-void
.end method

.method public T3()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "sliding_eq"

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
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Lcom/auraudio/music/tools/MmqStateTools;->currentMusicIsMMq()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    iput-boolean v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->R4:Z

    .line 21
    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I1:Landroid/widget/CheckBox;

    .line 25
    .line 26
    invoke-virtual {v1, v0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 27
    .line 28
    .line 29
    :cond_0
    if-eqz v0, :cond_3

    .line 30
    .line 31
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->R4:Z

    .line 32
    .line 33
    if-nez v0, :cond_3

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->O3()V

    .line 36
    .line 37
    .line 38
    invoke-static {}, Lcom/auraudio/music/tools/PeakingMixerTools;->getInstance()Lcom/auraudio/music/tools/PeakingMixerTools;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const/4 v1, 0x1

    .line 43
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/PeakingMixerTools;->setApplicationSetting(I)V

    .line 44
    .line 45
    .line 46
    new-instance v0, Landroid/os/Message;

    .line 47
    .line 48
    invoke-direct {v0}, Landroid/os/Message;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->P3()I

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-ne v2, v1, :cond_1

    .line 56
    .line 57
    const/4 v1, 0x5

    .line 58
    iput v1, v0, Landroid/os/Message;->what:I

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    const/4 v1, 0x2

    .line 62
    if-ne v2, v1, :cond_2

    .line 63
    .line 64
    const/4 v1, 0x6

    .line 65
    iput v1, v0, Landroid/os/Message;->what:I

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    const/4 v1, 0x7

    .line 69
    iput v1, v0, Landroid/os/Message;->what:I

    .line 70
    .line 71
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->hb:Landroid/os/Handler;

    .line 72
    .line 73
    invoke-virtual {v1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 74
    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_3
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->Z3()V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->N3()V

    .line 81
    .line 82
    .line 83
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I1:Landroid/widget/CheckBox;

    .line 84
    .line 85
    new-instance v1, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$i;

    .line 86
    .line 87
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$i;-><init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v1}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 91
    .line 92
    .line 93
    return-void
.end method

.method public final synthetic U3(Landroid/os/Message;)Z
    .locals 6

    .line 1
    iget p1, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    const/4 v1, 0x0

    .line 5
    if-eq p1, v0, :cond_6

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    if-eq p1, v2, :cond_5

    .line 9
    .line 10
    const/4 v3, 0x3

    .line 11
    if-eq p1, v3, :cond_4

    .line 12
    .line 13
    const/4 v4, 0x5

    .line 14
    const-string v5, "mixer_model"

    .line 15
    .line 16
    if-eq p1, v4, :cond_3

    .line 17
    .line 18
    const/4 v0, 0x6

    .line 19
    if-eq p1, v0, :cond_2

    .line 20
    .line 21
    const/4 v0, 0x7

    .line 22
    if-eq p1, v0, :cond_1

    .line 23
    .line 24
    const/16 v0, 0x12c

    .line 25
    .line 26
    if-eq p1, v0, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->a4()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1, v5, v3, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->R3(I)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p1, v5, v2, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->R3(I)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p1, v5, v0, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->R3(I)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_4
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->p4()V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_5
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->K3()V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_6
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->s4()V

    .line 75
    .line 76
    .line 77
    :goto_0
    return v1
.end method

.method public V3()V
    .locals 0

    .line 1
    return-void
.end method

.method public W3()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->Va:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->V3()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->Va:Z

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->Va:Z

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->gb:Landroid/os/Handler;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->fb:Ljava/lang/Runnable;

    .line 18
    .line 19
    const-wide/16 v2, 0x1f4

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 22
    .line 23
    .line 24
    :goto_0
    return-void
.end method

.method public X3()V
    .locals 11

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x3

    .line 3
    const/4 v2, 0x1

    .line 4
    const/4 v3, 0x0

    .line 5
    const-string v4, "getMixer"

    .line 6
    .line 7
    invoke-static {v4, p0}, Lcom/auraudio/music/tools/Util;->getMixerData(Ljava/lang/String;Landroid/content/Context;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v4

    .line 11
    if-eqz v4, :cond_3

    .line 12
    .line 13
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 14
    .line 15
    .line 16
    move-result v5

    .line 17
    if-lez v5, :cond_3

    .line 18
    .line 19
    iget-object v5, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 20
    .line 21
    invoke-interface {v5}, Ljava/util/List;->clear()V

    .line 22
    .line 23
    .line 24
    iput-object v4, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 25
    .line 26
    const/4 v4, 0x0

    .line 27
    :goto_0
    iget-object v5, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 28
    .line 29
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    if-ge v4, v5, :cond_2

    .line 34
    .line 35
    int-to-float v5, v4

    .line 36
    iget-object v6, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 37
    .line 38
    invoke-interface {v6, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v6

    .line 42
    check-cast v6, LH4/x;

    .line 43
    .line 44
    invoke-virtual {v6}, LH4/x;->c()F

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    iget-object v7, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 49
    .line 50
    invoke-interface {v7, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v7

    .line 54
    check-cast v7, LH4/x;

    .line 55
    .line 56
    invoke-virtual {v7}, LH4/x;->f()F

    .line 57
    .line 58
    .line 59
    move-result v7

    .line 60
    iget-object v8, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 61
    .line 62
    invoke-interface {v8, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v8

    .line 66
    check-cast v8, LH4/x;

    .line 67
    .line 68
    invoke-virtual {v8}, LH4/x;->a()F

    .line 69
    .line 70
    .line 71
    move-result v8

    .line 72
    iget-object v9, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 73
    .line 74
    invoke-interface {v9, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v9

    .line 78
    check-cast v9, LH4/x;

    .line 79
    .line 80
    invoke-virtual {v9}, LH4/x;->b()I

    .line 81
    .line 82
    .line 83
    move-result v9

    .line 84
    int-to-float v9, v9

    .line 85
    const/4 v10, 0x6

    .line 86
    new-array v10, v10, [F

    .line 87
    .line 88
    aput v5, v10, v3

    .line 89
    .line 90
    const/high16 v5, 0x3f800000    # 1.0f

    .line 91
    .line 92
    aput v5, v10, v2

    .line 93
    .line 94
    const/4 v5, 0x2

    .line 95
    aput v6, v10, v5

    .line 96
    .line 97
    aput v7, v10, v1

    .line 98
    .line 99
    aput v8, v10, v0

    .line 100
    .line 101
    const/4 v5, 0x5

    .line 102
    aput v9, v10, v5

    .line 103
    .line 104
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    const-string v6, "peq_param"

    .line 109
    .line 110
    invoke-static {v10}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->l4([F)[F

    .line 111
    .line 112
    .line 113
    move-result-object v7

    .line 114
    invoke-virtual {v5, v6, v7}, Lcom/hiby/music/sdk/SmartAv;->native_setObjectAttr(Ljava/lang/String;Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    if-ge v4, v0, :cond_0

    .line 118
    .line 119
    iget-object v5, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x:Ljava/util/List;

    .line 120
    .line 121
    invoke-interface {v5, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v5

    .line 125
    check-cast v5, Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 126
    .line 127
    invoke-virtual {v5}, Lcom/auraudio/music/ui/view/SeekBarGroup;->getSeekbarView()Lcom/auraudio/music/ui/view/SeekbarView;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    iget-object v6, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 132
    .line 133
    invoke-interface {v6, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v6

    .line 137
    check-cast v6, LH4/x;

    .line 138
    .line 139
    invoke-virtual {v6}, LH4/x;->e()I

    .line 140
    .line 141
    .line 142
    move-result v6

    .line 143
    int-to-float v6, v6

    .line 144
    invoke-virtual {v5, v6}, Lcom/auraudio/music/ui/view/SeekbarView;->setProgress(F)V

    .line 145
    .line 146
    .line 147
    :cond_0
    if-lt v4, v0, :cond_1

    .line 148
    .line 149
    iget-object v5, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x:Ljava/util/List;

    .line 150
    .line 151
    add-int/lit8 v6, v4, -0x3

    .line 152
    .line 153
    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v5

    .line 157
    check-cast v5, Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 158
    .line 159
    invoke-virtual {v5}, Lcom/auraudio/music/ui/view/SeekBarGroup;->getSeekbarView()Lcom/auraudio/music/ui/view/SeekbarView;

    .line 160
    .line 161
    .line 162
    move-result-object v5

    .line 163
    iget-object v6, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 164
    .line 165
    invoke-interface {v6, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v6

    .line 169
    check-cast v6, LH4/x;

    .line 170
    .line 171
    invoke-virtual {v6}, LH4/x;->e()I

    .line 172
    .line 173
    .line 174
    move-result v6

    .line 175
    int-to-float v6, v6

    .line 176
    invoke-virtual {v5, v6}, Lcom/auraudio/music/ui/view/SeekbarView;->setProgress(F)V

    .line 177
    .line 178
    .line 179
    :cond_1
    add-int/2addr v4, v2

    .line 180
    goto/16 :goto_0

    .line 181
    .line 182
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    const-string v1, "mixer_preamp"

    .line 187
    .line 188
    const-string v2, ""

    .line 189
    .line 190
    invoke-virtual {v0, v1, p0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    if-eq v0, v2, :cond_3

    .line 195
    .line 196
    invoke-static {}, Lcom/auraudio/music/tools/PeakingMixerTools;->getInstance()Lcom/auraudio/music/tools/PeakingMixerTools;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    invoke-static {v0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 201
    .line 202
    .line 203
    move-result v0

    .line 204
    invoke-virtual {v1, v0}, Lcom/auraudio/music/tools/PeakingMixerTools;->setApplicationSeetingPreamp(F)V

    .line 205
    .line 206
    .line 207
    :cond_3
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->T3()V

    .line 208
    .line 209
    .line 210
    return-void
.end method

.method public Y3(Ljava/util/List;)Ljava/util/List;
    .locals 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LH4/x;",
            ">;)",
            "Ljava/util/List<",
            "LH4/x;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->clear()V

    .line 6
    .line 7
    .line 8
    new-instance v9, LH4/x;

    .line 9
    .line 10
    iget-object v2, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I:[I

    .line 11
    .line 12
    const/4 v10, 0x0

    .line 13
    aget v2, v2, v10

    .line 14
    .line 15
    int-to-float v4, v2

    .line 16
    iget-object v2, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->z:[F

    .line 17
    .line 18
    aget v5, v2, v10

    .line 19
    .line 20
    const/4 v7, 0x0

    .line 21
    iget v8, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 22
    .line 23
    const/4 v3, 0x2

    .line 24
    const/4 v6, 0x0

    .line 25
    move-object v2, v9

    .line 26
    invoke-direct/range {v2 .. v8}, LH4/x;-><init>(IFFFFI)V

    .line 27
    .line 28
    .line 29
    invoke-interface {v1, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    new-instance v2, LH4/x;

    .line 33
    .line 34
    iget-object v3, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I:[I

    .line 35
    .line 36
    const/4 v4, 0x1

    .line 37
    aget v3, v3, v4

    .line 38
    .line 39
    int-to-float v13, v3

    .line 40
    iget-object v3, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->z:[F

    .line 41
    .line 42
    aget v14, v3, v10

    .line 43
    .line 44
    const/16 v16, 0x0

    .line 45
    .line 46
    iget v3, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 47
    .line 48
    const/4 v12, 0x2

    .line 49
    const/4 v15, 0x0

    .line 50
    move-object v11, v2

    .line 51
    move/from16 v17, v3

    .line 52
    .line 53
    invoke-direct/range {v11 .. v17}, LH4/x;-><init>(IFFFFI)V

    .line 54
    .line 55
    .line 56
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    new-instance v2, LH4/x;

    .line 60
    .line 61
    iget-object v3, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I:[I

    .line 62
    .line 63
    const/4 v5, 0x2

    .line 64
    aget v3, v3, v5

    .line 65
    .line 66
    int-to-float v3, v3

    .line 67
    iget-object v6, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->z:[F

    .line 68
    .line 69
    aget v20, v6, v10

    .line 70
    .line 71
    const/16 v22, 0x0

    .line 72
    .line 73
    iget v6, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 74
    .line 75
    const/16 v18, 0x2

    .line 76
    .line 77
    const/16 v21, 0x0

    .line 78
    .line 79
    move-object/from16 v17, v2

    .line 80
    .line 81
    move/from16 v19, v3

    .line 82
    .line 83
    move/from16 v23, v6

    .line 84
    .line 85
    invoke-direct/range {v17 .. v23}, LH4/x;-><init>(IFFFFI)V

    .line 86
    .line 87
    .line 88
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    new-instance v2, LH4/x;

    .line 92
    .line 93
    iget-object v3, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I:[I

    .line 94
    .line 95
    const/4 v6, 0x3

    .line 96
    aget v3, v3, v6

    .line 97
    .line 98
    int-to-float v13, v3

    .line 99
    iget-object v3, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->z:[F

    .line 100
    .line 101
    aget v14, v3, v10

    .line 102
    .line 103
    iget v3, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 104
    .line 105
    move-object v11, v2

    .line 106
    move/from16 v17, v3

    .line 107
    .line 108
    invoke-direct/range {v11 .. v17}, LH4/x;-><init>(IFFFFI)V

    .line 109
    .line 110
    .line 111
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    new-instance v2, LH4/x;

    .line 115
    .line 116
    iget-object v3, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I:[I

    .line 117
    .line 118
    const/4 v7, 0x4

    .line 119
    aget v3, v3, v7

    .line 120
    .line 121
    int-to-float v3, v3

    .line 122
    iget-object v8, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->z:[F

    .line 123
    .line 124
    aget v20, v8, v4

    .line 125
    .line 126
    iget v8, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 127
    .line 128
    const/16 v18, 0x0

    .line 129
    .line 130
    move-object/from16 v17, v2

    .line 131
    .line 132
    move/from16 v19, v3

    .line 133
    .line 134
    move/from16 v23, v8

    .line 135
    .line 136
    invoke-direct/range {v17 .. v23}, LH4/x;-><init>(IFFFFI)V

    .line 137
    .line 138
    .line 139
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    new-instance v2, LH4/x;

    .line 143
    .line 144
    iget-object v3, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I:[I

    .line 145
    .line 146
    const/4 v8, 0x5

    .line 147
    aget v3, v3, v8

    .line 148
    .line 149
    int-to-float v11, v3

    .line 150
    iget-object v3, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->z:[F

    .line 151
    .line 152
    aget v12, v3, v5

    .line 153
    .line 154
    const/4 v14, 0x0

    .line 155
    iget v15, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 156
    .line 157
    const/4 v10, 0x1

    .line 158
    const/4 v13, 0x0

    .line 159
    move-object v9, v2

    .line 160
    invoke-direct/range {v9 .. v15}, LH4/x;-><init>(IFFFFI)V

    .line 161
    .line 162
    .line 163
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    new-instance v2, LH4/x;

    .line 167
    .line 168
    iget-object v3, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I:[I

    .line 169
    .line 170
    const/4 v5, 0x6

    .line 171
    aget v3, v3, v5

    .line 172
    .line 173
    int-to-float v3, v3

    .line 174
    iget-object v9, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->z:[F

    .line 175
    .line 176
    aget v19, v9, v6

    .line 177
    .line 178
    iget v6, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 179
    .line 180
    const/16 v17, 0x1

    .line 181
    .line 182
    const/16 v20, 0x0

    .line 183
    .line 184
    move-object/from16 v16, v2

    .line 185
    .line 186
    move/from16 v18, v3

    .line 187
    .line 188
    move/from16 v22, v6

    .line 189
    .line 190
    invoke-direct/range {v16 .. v22}, LH4/x;-><init>(IFFFFI)V

    .line 191
    .line 192
    .line 193
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    new-instance v2, LH4/x;

    .line 197
    .line 198
    iget-object v3, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I:[I

    .line 199
    .line 200
    const/4 v6, 0x7

    .line 201
    aget v3, v3, v6

    .line 202
    .line 203
    int-to-float v11, v3

    .line 204
    iget-object v3, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->z:[F

    .line 205
    .line 206
    aget v12, v3, v7

    .line 207
    .line 208
    iget v15, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 209
    .line 210
    move-object v9, v2

    .line 211
    invoke-direct/range {v9 .. v15}, LH4/x;-><init>(IFFFFI)V

    .line 212
    .line 213
    .line 214
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 215
    .line 216
    .line 217
    new-instance v2, LH4/x;

    .line 218
    .line 219
    iget-object v3, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I:[I

    .line 220
    .line 221
    const/16 v6, 0x8

    .line 222
    .line 223
    aget v3, v3, v6

    .line 224
    .line 225
    int-to-float v3, v3

    .line 226
    iget-object v6, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->z:[F

    .line 227
    .line 228
    aget v19, v6, v8

    .line 229
    .line 230
    iget v6, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 231
    .line 232
    move-object/from16 v16, v2

    .line 233
    .line 234
    move/from16 v18, v3

    .line 235
    .line 236
    move/from16 v22, v6

    .line 237
    .line 238
    invoke-direct/range {v16 .. v22}, LH4/x;-><init>(IFFFFI)V

    .line 239
    .line 240
    .line 241
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 242
    .line 243
    .line 244
    new-instance v2, LH4/x;

    .line 245
    .line 246
    iget-object v3, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I:[I

    .line 247
    .line 248
    const/16 v6, 0x9

    .line 249
    .line 250
    aget v3, v3, v6

    .line 251
    .line 252
    int-to-float v10, v3

    .line 253
    iget-object v3, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->z:[F

    .line 254
    .line 255
    aget v11, v3, v5

    .line 256
    .line 257
    iget v14, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 258
    .line 259
    const/4 v9, 0x1

    .line 260
    const/4 v12, 0x0

    .line 261
    move-object v8, v2

    .line 262
    invoke-direct/range {v8 .. v14}, LH4/x;-><init>(IFFFFI)V

    .line 263
    .line 264
    .line 265
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    new-instance v2, LH4/x;

    .line 269
    .line 270
    iget-object v3, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I:[I

    .line 271
    .line 272
    const/16 v6, 0xa

    .line 273
    .line 274
    aget v3, v3, v6

    .line 275
    .line 276
    int-to-float v3, v3

    .line 277
    iget-object v6, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->z:[F

    .line 278
    .line 279
    aget v18, v6, v5

    .line 280
    .line 281
    iget v5, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 282
    .line 283
    const/16 v16, 0x1

    .line 284
    .line 285
    const/16 v19, 0x0

    .line 286
    .line 287
    move-object v15, v2

    .line 288
    move/from16 v17, v3

    .line 289
    .line 290
    move/from16 v21, v5

    .line 291
    .line 292
    invoke-direct/range {v15 .. v21}, LH4/x;-><init>(IFFFFI)V

    .line 293
    .line 294
    .line 295
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 296
    .line 297
    .line 298
    new-instance v2, LH4/x;

    .line 299
    .line 300
    iget-object v3, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I:[I

    .line 301
    .line 302
    const/16 v5, 0xb

    .line 303
    .line 304
    aget v3, v3, v5

    .line 305
    .line 306
    int-to-float v10, v3

    .line 307
    iget-object v3, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->z:[F

    .line 308
    .line 309
    aget v11, v3, v7

    .line 310
    .line 311
    iget v14, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 312
    .line 313
    move-object v8, v2

    .line 314
    invoke-direct/range {v8 .. v14}, LH4/x;-><init>(IFFFFI)V

    .line 315
    .line 316
    .line 317
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 318
    .line 319
    .line 320
    new-instance v2, LH4/x;

    .line 321
    .line 322
    iget-object v3, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I:[I

    .line 323
    .line 324
    const/16 v5, 0xc

    .line 325
    .line 326
    aget v3, v3, v5

    .line 327
    .line 328
    int-to-float v3, v3

    .line 329
    iget-object v5, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->z:[F

    .line 330
    .line 331
    aget v18, v5, v4

    .line 332
    .line 333
    iget v4, v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 334
    .line 335
    const/16 v16, 0x2

    .line 336
    .line 337
    move-object v15, v2

    .line 338
    move/from16 v17, v3

    .line 339
    .line 340
    move/from16 v21, v4

    .line 341
    .line 342
    invoke-direct/range {v15 .. v21}, LH4/x;-><init>(IFFFFI)V

    .line 343
    .line 344
    .line 345
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 346
    .line 347
    .line 348
    return-object v1
.end method

.method public Z3()V
    .locals 4

    .line 1
    new-instance v0, Landroid/os/Message;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Message;-><init>()V

    .line 4
    .line 5
    .line 6
    const/16 v1, 0x12c

    .line 7
    .line 8
    iput v1, v0, Landroid/os/Message;->what:I

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->hb:Landroid/os/Handler;

    .line 11
    .line 12
    const-wide/16 v2, 0xa

    .line 13
    .line 14
    invoke-virtual {v1, v0, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public a4()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x:Ljava/util/List;

    .line 3
    .line 4
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/auraudio/music/ui/view/SeekBarGroup;->getSeekbarView()Lcom/auraudio/music/ui/view/SeekbarView;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iget v2, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lcom/auraudio/music/ui/view/SeekbarView;->setResetProgress(I)V

    .line 25
    .line 26
    .line 27
    add-int/lit8 v0, v0, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->Y3(Ljava/util/List;)Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const-string v1, "getMixer"

    .line 40
    .line 41
    invoke-static {v0, v1, p0}, Lcom/auraudio/music/tools/Util;->setMixerData(Ljava/util/List;Ljava/lang/String;Landroid/content/Context;)Z

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public b4(I)V
    .locals 2

    .line 1
    const/4 p1, 0x0

    .line 2
    const/4 v0, 0x0

    .line 3
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-ge v0, v1, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/auraudio/music/ui/view/SeekBarGroup;->getSeekbarView()Lcom/auraudio/music/ui/view/SeekbarView;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1, p1}, Lcom/auraudio/music/ui/view/SeekbarView;->setResetProgress(I)V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v0, v0, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    return-void
.end method

.method public final c4(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/ui/view/SeekBarGroup;->getSeekbarView()Lcom/auraudio/music/ui/view/SeekbarView;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/ui/view/SeekbarView;->t(IZ)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public d4(I)V
    .locals 2

    .line 1
    const/4 v0, 0x4

    .line 2
    packed-switch p1, :pswitch_data_0

    .line 3
    .line 4
    .line 5
    goto :goto_1

    .line 6
    :pswitch_0
    const/16 p1, 0xc

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->n4(I)[F

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->M3([F)V

    .line 13
    .line 14
    .line 15
    goto :goto_1

    .line 16
    :pswitch_1
    const/16 p1, 0xb

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->n4(I)[F

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->M3([F)V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :pswitch_2
    const/16 p1, 0xa

    .line 27
    .line 28
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->n4(I)[F

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->M3([F)V

    .line 33
    .line 34
    .line 35
    goto :goto_1

    .line 36
    :pswitch_3
    const/16 p1, 0x9

    .line 37
    .line 38
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->n4(I)[F

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->M3([F)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :pswitch_4
    const/16 p1, 0x8

    .line 47
    .line 48
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->n4(I)[F

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->M3([F)V

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :pswitch_5
    const/4 p1, 0x6

    .line 57
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->n4(I)[F

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->M3([F)V

    .line 62
    .line 63
    .line 64
    :pswitch_6
    const/4 p1, 0x7

    .line 65
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->n4(I)[F

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->M3([F)V

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :pswitch_7
    const/4 p1, 0x5

    .line 74
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->n4(I)[F

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->M3([F)V

    .line 79
    .line 80
    .line 81
    goto :goto_1

    .line 82
    :pswitch_8
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->n4(I)[F

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->M3([F)V

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :pswitch_9
    const/4 p1, 0x0

    .line 91
    :goto_0
    if-ge p1, v0, :cond_0

    .line 92
    .line 93
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->n4(I)[F

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->M3([F)V

    .line 98
    .line 99
    .line 100
    add-int/lit8 p1, p1, 0x1

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_0
    :goto_1
    return-void

    .line 104
    nop

    .line 105
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_5
        :pswitch_6
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final e4(LH4/w;)V
    .locals 5

    .line 1
    if-eqz p1, :cond_4

    .line 2
    .line 3
    invoke-virtual {p1}, LH4/w;->d()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p1}, LH4/w;->c()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-nez v1, :cond_2

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    :goto_0
    const/4 v3, 0x4

    .line 16
    if-ge v1, v3, :cond_1

    .line 17
    .line 18
    iget v3, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y1:I

    .line 19
    .line 20
    if-gt v0, v3, :cond_0

    .line 21
    .line 22
    invoke-virtual {p1}, LH4/w;->f()Lcom/auraudio/music/ui/view/SeekbarView;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {p0, v1, v0, v3, v2}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->o4(IILcom/auraudio/music/ui/view/SeekbarView;I)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    invoke-virtual {p0, v1, v0, v2}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->m4(III)V

    .line 31
    .line 32
    .line 33
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->b4:Z

    .line 37
    .line 38
    if-nez v0, :cond_3

    .line 39
    .line 40
    invoke-virtual {p1}, LH4/w;->g()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->d4(I)V

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    invoke-virtual {p1}, LH4/w;->b()I

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    invoke-virtual {p1}, LH4/w;->f()Lcom/auraudio/music/ui/view/SeekbarView;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-virtual {p1}, LH4/w;->a()I

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    invoke-virtual {p0, v1, v0, v3, v4}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->o4(IILcom/auraudio/music/ui/view/SeekbarView;I)I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    invoke-virtual {p1}, LH4/w;->b()I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    invoke-virtual {p1}, LH4/w;->a()I

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    invoke-virtual {p0, v1, v0, v3}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->m4(III)V

    .line 73
    .line 74
    .line 75
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->b4:Z

    .line 76
    .line 77
    if-nez v0, :cond_3

    .line 78
    .line 79
    invoke-virtual {p1}, LH4/w;->g()I

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->d4(I)V

    .line 84
    .line 85
    .line 86
    :cond_3
    :goto_1
    invoke-virtual {p1}, LH4/w;->f()Lcom/auraudio/music/ui/view/SeekbarView;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {v0}, Lcom/auraudio/music/ui/view/SeekbarView;->getFarLeft()Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-eqz v0, :cond_4

    .line 95
    .line 96
    invoke-virtual {p1}, LH4/w;->f()Lcom/auraudio/music/ui/view/SeekbarView;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {p1, v2}, Lcom/auraudio/music/ui/view/SeekbarView;->setFarLeft(Z)V

    .line 101
    .line 102
    .line 103
    :cond_4
    return-void
.end method

.method public f4(Landroid/widget/RadioButton;Landroid/widget/RadioButton;Landroid/widget/RadioButton;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->P3()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x2

    .line 13
    if-ne v0, p1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p2, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 p1, 0x3

    .line 20
    if-ne v0, p1, :cond_2

    .line 21
    .line 22
    invoke-virtual {p3, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 23
    .line 24
    .line 25
    :cond_2
    :goto_0
    return-void
.end method

.method public g4()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/PeakingMixerTools;->getInstance()Lcom/auraudio/music/tools/PeakingMixerTools;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/PeakingMixerTools;->setApplicationSetting(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public h4()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y2:Landroid/widget/TextView;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$g;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$g;-><init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C2:Landroid/widget/TextView;

    .line 12
    .line 13
    new-instance v1, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$h;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$h;-><init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public i4()V
    .locals 11

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x3

    .line 3
    invoke-static {}, Lcom/auraudio/music/tools/PeakingMixerTools;->getInstance()Lcom/auraudio/music/tools/PeakingMixerTools;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    const/4 v3, 0x1

    .line 8
    invoke-virtual {v2, v3}, Lcom/auraudio/music/tools/PeakingMixerTools;->setApplicationSetting(I)V

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    :goto_0
    iget-object v5, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result v5

    .line 19
    if-ge v4, v5, :cond_2

    .line 20
    .line 21
    int-to-float v5, v4

    .line 22
    iget-object v6, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 23
    .line 24
    invoke-interface {v6, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v6

    .line 28
    check-cast v6, LH4/x;

    .line 29
    .line 30
    invoke-virtual {v6}, LH4/x;->c()F

    .line 31
    .line 32
    .line 33
    move-result v6

    .line 34
    iget-object v7, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 35
    .line 36
    invoke-interface {v7, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v7

    .line 40
    check-cast v7, LH4/x;

    .line 41
    .line 42
    invoke-virtual {v7}, LH4/x;->f()F

    .line 43
    .line 44
    .line 45
    move-result v7

    .line 46
    iget-object v8, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 47
    .line 48
    invoke-interface {v8, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v8

    .line 52
    check-cast v8, LH4/x;

    .line 53
    .line 54
    invoke-virtual {v8}, LH4/x;->a()F

    .line 55
    .line 56
    .line 57
    move-result v8

    .line 58
    iget-object v9, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 59
    .line 60
    invoke-interface {v9, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v9

    .line 64
    check-cast v9, LH4/x;

    .line 65
    .line 66
    invoke-virtual {v9}, LH4/x;->b()I

    .line 67
    .line 68
    .line 69
    move-result v9

    .line 70
    int-to-float v9, v9

    .line 71
    const/4 v10, 0x6

    .line 72
    new-array v10, v10, [F

    .line 73
    .line 74
    aput v5, v10, v2

    .line 75
    .line 76
    const/high16 v5, 0x3f800000    # 1.0f

    .line 77
    .line 78
    aput v5, v10, v3

    .line 79
    .line 80
    const/4 v5, 0x2

    .line 81
    aput v6, v10, v5

    .line 82
    .line 83
    aput v7, v10, v1

    .line 84
    .line 85
    aput v8, v10, v0

    .line 86
    .line 87
    const/4 v5, 0x5

    .line 88
    aput v9, v10, v5

    .line 89
    .line 90
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    const-string v6, "peq_param"

    .line 95
    .line 96
    invoke-static {v10}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->l4([F)[F

    .line 97
    .line 98
    .line 99
    move-result-object v7

    .line 100
    invoke-virtual {v5, v6, v7}, Lcom/hiby/music/sdk/SmartAv;->native_setObjectAttr(Ljava/lang/String;Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    const-string v6, "peq_response"

    .line 108
    .line 109
    invoke-virtual {v5, v6}, Lcom/hiby/music/sdk/SmartAv;->getObjectAttr(Ljava/lang/String;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    check-cast v5, [F

    .line 114
    .line 115
    invoke-virtual {p0, v5}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->M3([F)V

    .line 116
    .line 117
    .line 118
    if-nez v4, :cond_0

    .line 119
    .line 120
    iget-object v5, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x:Ljava/util/List;

    .line 121
    .line 122
    invoke-interface {v5, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v5

    .line 126
    check-cast v5, Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 127
    .line 128
    invoke-virtual {v5}, Lcom/auraudio/music/ui/view/SeekBarGroup;->getSeekbarView()Lcom/auraudio/music/ui/view/SeekbarView;

    .line 129
    .line 130
    .line 131
    move-result-object v5

    .line 132
    iget-object v6, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 133
    .line 134
    invoke-interface {v6, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v6

    .line 138
    check-cast v6, LH4/x;

    .line 139
    .line 140
    invoke-virtual {v6}, LH4/x;->e()I

    .line 141
    .line 142
    .line 143
    move-result v6

    .line 144
    int-to-float v6, v6

    .line 145
    invoke-virtual {v5, v6}, Lcom/auraudio/music/ui/view/SeekbarView;->setProgress(F)V

    .line 146
    .line 147
    .line 148
    :cond_0
    if-lt v4, v0, :cond_1

    .line 149
    .line 150
    iget-object v5, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x:Ljava/util/List;

    .line 151
    .line 152
    add-int/lit8 v6, v4, -0x3

    .line 153
    .line 154
    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v5

    .line 158
    check-cast v5, Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 159
    .line 160
    invoke-virtual {v5}, Lcom/auraudio/music/ui/view/SeekBarGroup;->getSeekbarView()Lcom/auraudio/music/ui/view/SeekbarView;

    .line 161
    .line 162
    .line 163
    move-result-object v5

    .line 164
    iget-object v6, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 165
    .line 166
    invoke-interface {v6, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v6

    .line 170
    check-cast v6, LH4/x;

    .line 171
    .line 172
    invoke-virtual {v6}, LH4/x;->e()I

    .line 173
    .line 174
    .line 175
    move-result v6

    .line 176
    int-to-float v6, v6

    .line 177
    invoke-virtual {v5, v6}, Lcom/auraudio/music/ui/view/SeekbarView;->setProgress(F)V

    .line 178
    .line 179
    .line 180
    :cond_1
    add-int/2addr v4, v3

    .line 181
    goto/16 :goto_0

    .line 182
    .line 183
    :cond_2
    return-void
.end method

.method public importCallback(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    const-string v0, ""

    .line 4
    .line 5
    if-eq p1, v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const v1, 0x7f1305a1

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    new-instance p1, LP6/l0;

    .line 25
    .line 26
    invoke-direct {p1, p0}, LP6/l0;-><init>(Landroid/content/Context;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, p0}, LP6/l0;->W(Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-static {p1, p0}, Lcom/auraudio/music/tools/Util;->getMixerData(Ljava/lang/String;Landroid/content/Context;)Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-lez v0, :cond_1

    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 46
    .line 47
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 48
    .line 49
    .line 50
    iput-object p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 51
    .line 52
    invoke-static {}, Lcom/auraudio/music/tools/PeakingMixerTools;->getInstance()Lcom/auraudio/music/tools/PeakingMixerTools;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 57
    .line 58
    const/4 v1, 0x0

    .line 59
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, LH4/x;

    .line 64
    .line 65
    invoke-virtual {v0}, LH4/x;->d()F

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/PeakingMixerTools;->setApplicationSeetingPreamp(F)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->i4()V

    .line 73
    .line 74
    .line 75
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 76
    return-object p1
.end method

.method public importDataToLocal(Ljava/lang/String;Ljava/io/File;)V
    .locals 0

    return-void
.end method

.method public initData()V
    .locals 14

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 7
    .line 8
    new-instance v8, LH4/x;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I:[I

    .line 11
    .line 12
    const/4 v9, 0x0

    .line 13
    aget v1, v1, v9

    .line 14
    .line 15
    int-to-float v3, v1

    .line 16
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->z:[F

    .line 17
    .line 18
    aget v4, v1, v9

    .line 19
    .line 20
    const/4 v6, 0x0

    .line 21
    iget v7, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 22
    .line 23
    const/4 v2, 0x2

    .line 24
    const/4 v5, 0x0

    .line 25
    move-object v1, v8

    .line 26
    invoke-direct/range {v1 .. v7}, LH4/x;-><init>(IFFFFI)V

    .line 27
    .line 28
    .line 29
    invoke-interface {v0, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 33
    .line 34
    new-instance v8, LH4/x;

    .line 35
    .line 36
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I:[I

    .line 37
    .line 38
    const/4 v10, 0x1

    .line 39
    aget v1, v1, v10

    .line 40
    .line 41
    int-to-float v3, v1

    .line 42
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->z:[F

    .line 43
    .line 44
    aget v4, v1, v9

    .line 45
    .line 46
    iget v7, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 47
    .line 48
    move-object v1, v8

    .line 49
    invoke-direct/range {v1 .. v7}, LH4/x;-><init>(IFFFFI)V

    .line 50
    .line 51
    .line 52
    invoke-interface {v0, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 56
    .line 57
    new-instance v8, LH4/x;

    .line 58
    .line 59
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I:[I

    .line 60
    .line 61
    const/4 v11, 0x2

    .line 62
    aget v1, v1, v11

    .line 63
    .line 64
    int-to-float v3, v1

    .line 65
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->z:[F

    .line 66
    .line 67
    aget v4, v1, v9

    .line 68
    .line 69
    iget v7, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 70
    .line 71
    move-object v1, v8

    .line 72
    invoke-direct/range {v1 .. v7}, LH4/x;-><init>(IFFFFI)V

    .line 73
    .line 74
    .line 75
    invoke-interface {v0, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 79
    .line 80
    new-instance v8, LH4/x;

    .line 81
    .line 82
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I:[I

    .line 83
    .line 84
    const/4 v12, 0x3

    .line 85
    aget v1, v1, v12

    .line 86
    .line 87
    int-to-float v3, v1

    .line 88
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->z:[F

    .line 89
    .line 90
    aget v4, v1, v9

    .line 91
    .line 92
    iget v7, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 93
    .line 94
    move-object v1, v8

    .line 95
    invoke-direct/range {v1 .. v7}, LH4/x;-><init>(IFFFFI)V

    .line 96
    .line 97
    .line 98
    invoke-interface {v0, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 102
    .line 103
    new-instance v8, LH4/x;

    .line 104
    .line 105
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I:[I

    .line 106
    .line 107
    const/4 v9, 0x4

    .line 108
    aget v1, v1, v9

    .line 109
    .line 110
    int-to-float v3, v1

    .line 111
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->z:[F

    .line 112
    .line 113
    aget v4, v1, v10

    .line 114
    .line 115
    iget v7, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 116
    .line 117
    const/4 v2, 0x0

    .line 118
    move-object v1, v8

    .line 119
    invoke-direct/range {v1 .. v7}, LH4/x;-><init>(IFFFFI)V

    .line 120
    .line 121
    .line 122
    invoke-interface {v0, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 126
    .line 127
    new-instance v8, LH4/x;

    .line 128
    .line 129
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I:[I

    .line 130
    .line 131
    const/4 v13, 0x5

    .line 132
    aget v1, v1, v13

    .line 133
    .line 134
    int-to-float v3, v1

    .line 135
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->z:[F

    .line 136
    .line 137
    aget v4, v1, v11

    .line 138
    .line 139
    iget v7, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 140
    .line 141
    const/4 v2, 0x1

    .line 142
    move-object v1, v8

    .line 143
    invoke-direct/range {v1 .. v7}, LH4/x;-><init>(IFFFFI)V

    .line 144
    .line 145
    .line 146
    invoke-interface {v0, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 150
    .line 151
    new-instance v8, LH4/x;

    .line 152
    .line 153
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I:[I

    .line 154
    .line 155
    const/4 v11, 0x6

    .line 156
    aget v1, v1, v11

    .line 157
    .line 158
    int-to-float v3, v1

    .line 159
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->z:[F

    .line 160
    .line 161
    aget v4, v1, v12

    .line 162
    .line 163
    iget v7, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 164
    .line 165
    move-object v1, v8

    .line 166
    invoke-direct/range {v1 .. v7}, LH4/x;-><init>(IFFFFI)V

    .line 167
    .line 168
    .line 169
    invoke-interface {v0, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 173
    .line 174
    new-instance v8, LH4/x;

    .line 175
    .line 176
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I:[I

    .line 177
    .line 178
    const/4 v2, 0x7

    .line 179
    aget v1, v1, v2

    .line 180
    .line 181
    int-to-float v3, v1

    .line 182
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->z:[F

    .line 183
    .line 184
    aget v4, v1, v9

    .line 185
    .line 186
    iget v7, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 187
    .line 188
    const/4 v2, 0x1

    .line 189
    move-object v1, v8

    .line 190
    invoke-direct/range {v1 .. v7}, LH4/x;-><init>(IFFFFI)V

    .line 191
    .line 192
    .line 193
    invoke-interface {v0, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 197
    .line 198
    new-instance v8, LH4/x;

    .line 199
    .line 200
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I:[I

    .line 201
    .line 202
    const/16 v2, 0x8

    .line 203
    .line 204
    aget v1, v1, v2

    .line 205
    .line 206
    int-to-float v3, v1

    .line 207
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->z:[F

    .line 208
    .line 209
    aget v4, v1, v13

    .line 210
    .line 211
    iget v7, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 212
    .line 213
    const/4 v2, 0x1

    .line 214
    move-object v1, v8

    .line 215
    invoke-direct/range {v1 .. v7}, LH4/x;-><init>(IFFFFI)V

    .line 216
    .line 217
    .line 218
    invoke-interface {v0, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 222
    .line 223
    new-instance v8, LH4/x;

    .line 224
    .line 225
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I:[I

    .line 226
    .line 227
    const/16 v2, 0x9

    .line 228
    .line 229
    aget v1, v1, v2

    .line 230
    .line 231
    int-to-float v3, v1

    .line 232
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->z:[F

    .line 233
    .line 234
    aget v4, v1, v11

    .line 235
    .line 236
    iget v7, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 237
    .line 238
    const/4 v2, 0x1

    .line 239
    move-object v1, v8

    .line 240
    invoke-direct/range {v1 .. v7}, LH4/x;-><init>(IFFFFI)V

    .line 241
    .line 242
    .line 243
    invoke-interface {v0, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 244
    .line 245
    .line 246
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 247
    .line 248
    new-instance v8, LH4/x;

    .line 249
    .line 250
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I:[I

    .line 251
    .line 252
    const/16 v2, 0xa

    .line 253
    .line 254
    aget v1, v1, v2

    .line 255
    .line 256
    int-to-float v3, v1

    .line 257
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->z:[F

    .line 258
    .line 259
    aget v4, v1, v11

    .line 260
    .line 261
    iget v7, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 262
    .line 263
    const/4 v2, 0x1

    .line 264
    move-object v1, v8

    .line 265
    invoke-direct/range {v1 .. v7}, LH4/x;-><init>(IFFFFI)V

    .line 266
    .line 267
    .line 268
    invoke-interface {v0, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 269
    .line 270
    .line 271
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 272
    .line 273
    new-instance v8, LH4/x;

    .line 274
    .line 275
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I:[I

    .line 276
    .line 277
    const/16 v2, 0xb

    .line 278
    .line 279
    aget v1, v1, v2

    .line 280
    .line 281
    int-to-float v3, v1

    .line 282
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->z:[F

    .line 283
    .line 284
    aget v4, v1, v9

    .line 285
    .line 286
    iget v7, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 287
    .line 288
    const/4 v2, 0x1

    .line 289
    move-object v1, v8

    .line 290
    invoke-direct/range {v1 .. v7}, LH4/x;-><init>(IFFFFI)V

    .line 291
    .line 292
    .line 293
    invoke-interface {v0, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 294
    .line 295
    .line 296
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 297
    .line 298
    new-instance v8, LH4/x;

    .line 299
    .line 300
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I:[I

    .line 301
    .line 302
    const/16 v2, 0xc

    .line 303
    .line 304
    aget v1, v1, v2

    .line 305
    .line 306
    int-to-float v3, v1

    .line 307
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->z:[F

    .line 308
    .line 309
    aget v4, v1, v10

    .line 310
    .line 311
    iget v7, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 312
    .line 313
    const/4 v2, 0x2

    .line 314
    move-object v1, v8

    .line 315
    invoke-direct/range {v1 .. v7}, LH4/x;-><init>(IFFFFI)V

    .line 316
    .line 317
    .line 318
    invoke-interface {v0, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 319
    .line 320
    .line 321
    return-void
.end method

.method public initRadioView(Landroid/view/View;)V
    .locals 3

    .line 1
    const v0, 0x7f0a06d4

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/RadioButton;

    .line 9
    .line 10
    const v1, 0x7f0a06d3

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroid/widget/RadioButton;

    .line 18
    .line 19
    const v2, 0x7f0a06d5

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Landroid/widget/RadioButton;

    .line 27
    .line 28
    invoke-virtual {p0, v0, v1, v2}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->f4(Landroid/widget/RadioButton;Landroid/widget/RadioButton;Landroid/widget/RadioButton;)V

    .line 29
    .line 30
    .line 31
    const v0, 0x7f0a06d2

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    check-cast p1, Landroid/widget/RadioGroup;

    .line 39
    .line 40
    new-instance v0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$b;

    .line 41
    .line 42
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$b;-><init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->setOnCheckedChangeListener(Landroid/widget/RadioGroup$OnCheckedChangeListener;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public initView()V
    .locals 2

    .line 1
    const v0, 0x7f0a0791

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->a:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 11
    .line 12
    const v0, 0x7f0a078a

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->b:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 22
    .line 23
    const v0, 0x7f0a078b

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->c:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 33
    .line 34
    const v0, 0x7f0a0790

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 42
    .line 43
    iput-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->d:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 44
    .line 45
    const v0, 0x7f0a0794

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 53
    .line 54
    iput-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->e:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 55
    .line 56
    const v0, 0x7f0a078c

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 64
    .line 65
    iput-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->f:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 66
    .line 67
    const v0, 0x7f0a078f

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    check-cast v0, Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 75
    .line 76
    iput-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->g:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 77
    .line 78
    const v0, 0x7f0a078d

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    check-cast v0, Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 86
    .line 87
    iput-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->h:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 88
    .line 89
    const v0, 0x7f0a0793

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    check-cast v0, Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 97
    .line 98
    iput-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->i:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 99
    .line 100
    const v0, 0x7f0a0792

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    check-cast v0, Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 108
    .line 109
    iput-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->j:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 110
    .line 111
    const v0, 0x7f0a02d4

    .line 112
    .line 113
    .line 114
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    check-cast v0, Landroid/widget/CheckBox;

    .line 119
    .line 120
    iput-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I1:Landroid/widget/CheckBox;

    .line 121
    .line 122
    const v0, 0x7f0a0983

    .line 123
    .line 124
    .line 125
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    check-cast v0, Landroid/widget/TextView;

    .line 130
    .line 131
    iput-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->n:Landroid/widget/TextView;

    .line 132
    .line 133
    const v0, 0x7f0a0911

    .line 134
    .line 135
    .line 136
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    check-cast v0, Landroid/widget/TextView;

    .line 141
    .line 142
    iput-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->o:Landroid/widget/TextView;

    .line 143
    .line 144
    const v0, 0x7f0a0912

    .line 145
    .line 146
    .line 147
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    check-cast v0, Landroid/widget/TextView;

    .line 152
    .line 153
    iput-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->p:Landroid/widget/TextView;

    .line 154
    .line 155
    const v0, 0x7f0a097c

    .line 156
    .line 157
    .line 158
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    check-cast v0, Landroid/widget/TextView;

    .line 163
    .line 164
    iput-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->q:Landroid/widget/TextView;

    .line 165
    .line 166
    const v0, 0x7f0a098a

    .line 167
    .line 168
    .line 169
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    check-cast v0, Landroid/widget/TextView;

    .line 174
    .line 175
    iput-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->r:Landroid/widget/TextView;

    .line 176
    .line 177
    const v0, 0x7f0a0932

    .line 178
    .line 179
    .line 180
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    check-cast v0, Landroid/widget/TextView;

    .line 185
    .line 186
    iput-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->s:Landroid/widget/TextView;

    .line 187
    .line 188
    const v0, 0x7f0a0945

    .line 189
    .line 190
    .line 191
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    check-cast v0, Landroid/widget/TextView;

    .line 196
    .line 197
    iput-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->t:Landroid/widget/TextView;

    .line 198
    .line 199
    const v0, 0x7f0a0933

    .line 200
    .line 201
    .line 202
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    check-cast v0, Landroid/widget/TextView;

    .line 207
    .line 208
    iput-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->u:Landroid/widget/TextView;

    .line 209
    .line 210
    const v0, 0x7f0a0948

    .line 211
    .line 212
    .line 213
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    check-cast v0, Landroid/widget/TextView;

    .line 218
    .line 219
    iput-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->v:Landroid/widget/TextView;

    .line 220
    .line 221
    const v0, 0x7f0a0905

    .line 222
    .line 223
    .line 224
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    check-cast v0, Landroid/widget/TextView;

    .line 229
    .line 230
    iput-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->w:Landroid/widget/TextView;

    .line 231
    .line 232
    const v0, 0x7f0a03e9

    .line 233
    .line 234
    .line 235
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    check-cast v0, Landroid/widget/ImageButton;

    .line 240
    .line 241
    iput-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->k:Landroid/widget/ImageButton;

    .line 242
    .line 243
    const/4 v1, 0x1

    .line 244
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 245
    .line 246
    .line 247
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->k:Landroid/widget/ImageButton;

    .line 248
    .line 249
    const v1, 0x7f1300fa

    .line 250
    .line 251
    .line 252
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v1

    .line 256
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 257
    .line 258
    .line 259
    const v0, 0x7f0a03d8

    .line 260
    .line 261
    .line 262
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 263
    .line 264
    .line 265
    move-result-object v0

    .line 266
    check-cast v0, Landroid/widget/ImageButton;

    .line 267
    .line 268
    iput-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->l:Landroid/widget/ImageButton;

    .line 269
    .line 270
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    iput-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I4:Ljava/util/concurrent/ExecutorService;

    .line 275
    .line 276
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->j4()V

    .line 277
    .line 278
    .line 279
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->Q3()V

    .line 280
    .line 281
    .line 282
    const v0, 0x7f0a076d

    .line 283
    .line 284
    .line 285
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 286
    .line 287
    .line 288
    move-result-object v0

    .line 289
    check-cast v0, Landroid/widget/ScrollView;

    .line 290
    .line 291
    iput-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->h4:Landroid/widget/ScrollView;

    .line 292
    .line 293
    const/4 v1, 0x0

    .line 294
    invoke-virtual {v0, v1, v1}, Landroid/widget/ScrollView;->smoothScrollTo(II)V

    .line 295
    .line 296
    .line 297
    const v0, 0x7f0a0333

    .line 298
    .line 299
    .line 300
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    check-cast v0, Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    .line 305
    .line 306
    const v1, 0x7f08043e

    .line 307
    .line 308
    .line 309
    invoke-virtual {v0, v1}, Lcom/google/android/material/floatingactionbutton/FloatingActionButton;->setImageResource(I)V

    .line 310
    .line 311
    .line 312
    new-instance v1, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$a;

    .line 313
    .line 314
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$a;-><init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;)V

    .line 315
    .line 316
    .line 317
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 318
    .line 319
    .line 320
    const v0, 0x7f0a07d2

    .line 321
    .line 322
    .line 323
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 324
    .line 325
    .line 326
    move-result-object v0

    .line 327
    check-cast v0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 328
    .line 329
    new-instance v1, Lcom/auraudio/music/Activity/f3;

    .line 330
    .line 331
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/f3;-><init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;)V

    .line 332
    .line 333
    .line 334
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 335
    .line 336
    .line 337
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->h4:Landroid/widget/ScrollView;

    .line 338
    .line 339
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setPassView(Landroid/view/View;)V

    .line 340
    .line 341
    .line 342
    return-void
.end method

.method public j4()V
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->a:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/view/SeekBarGroup;->getSeekbarView()Lcom/auraudio/music/ui/view/SeekbarView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v10, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;

    .line 8
    .line 9
    iget-object v5, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->n:Landroid/widget/TextView;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const v2, 0x7f130710

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v6

    .line 22
    const/4 v8, 0x0

    .line 23
    const/4 v9, 0x0

    .line 24
    const/4 v3, 0x0

    .line 25
    const/4 v4, 0x0

    .line 26
    const/4 v7, 0x4

    .line 27
    move-object v1, v10

    .line 28
    move-object v2, p0

    .line 29
    invoke-direct/range {v1 .. v9}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;-><init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;IILandroid/widget/TextView;Ljava/lang/String;III)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v10}, Lcom/auraudio/music/ui/view/SeekbarView;->setOnChangetListener(Lcom/auraudio/music/ui/view/SeekbarView$a;)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->b:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/auraudio/music/ui/view/SeekBarGroup;->getSeekbarView()Lcom/auraudio/music/ui/view/SeekbarView;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    new-instance v10, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;

    .line 42
    .line 43
    iget-object v5, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->o:Landroid/widget/TextView;

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    const v2, 0x7f1306f5

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    const/4 v8, 0x1

    .line 57
    const/4 v9, 0x1

    .line 58
    const/4 v3, 0x1

    .line 59
    const/4 v4, 0x1

    .line 60
    move-object v1, v10

    .line 61
    move-object v2, p0

    .line 62
    invoke-direct/range {v1 .. v9}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;-><init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;IILandroid/widget/TextView;Ljava/lang/String;III)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, v10}, Lcom/auraudio/music/ui/view/SeekbarView;->setOnChangetListener(Lcom/auraudio/music/ui/view/SeekbarView$a;)V

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->c:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 69
    .line 70
    invoke-virtual {v0}, Lcom/auraudio/music/ui/view/SeekBarGroup;->getSeekbarView()Lcom/auraudio/music/ui/view/SeekbarView;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    new-instance v10, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;

    .line 75
    .line 76
    iget-object v5, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->p:Landroid/widget/TextView;

    .line 77
    .line 78
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    const v2, 0x7f1306f6

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v6

    .line 89
    const/4 v8, 0x2

    .line 90
    const/4 v3, 0x2

    .line 91
    const/4 v4, 0x2

    .line 92
    const/4 v7, 0x5

    .line 93
    move-object v1, v10

    .line 94
    move-object v2, p0

    .line 95
    invoke-direct/range {v1 .. v9}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;-><init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;IILandroid/widget/TextView;Ljava/lang/String;III)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0, v10}, Lcom/auraudio/music/ui/view/SeekbarView;->setOnChangetListener(Lcom/auraudio/music/ui/view/SeekbarView$a;)V

    .line 99
    .line 100
    .line 101
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->d:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 102
    .line 103
    invoke-virtual {v0}, Lcom/auraudio/music/ui/view/SeekBarGroup;->getSeekbarView()Lcom/auraudio/music/ui/view/SeekbarView;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    new-instance v10, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;

    .line 108
    .line 109
    iget-object v5, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->q:Landroid/widget/TextView;

    .line 110
    .line 111
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    const v2, 0x7f13070e

    .line 116
    .line 117
    .line 118
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v6

    .line 122
    const/4 v8, 0x3

    .line 123
    const/4 v3, 0x3

    .line 124
    const/4 v4, 0x3

    .line 125
    const/4 v7, 0x6

    .line 126
    move-object v1, v10

    .line 127
    move-object v2, p0

    .line 128
    invoke-direct/range {v1 .. v9}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;-><init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;IILandroid/widget/TextView;Ljava/lang/String;III)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v0, v10}, Lcom/auraudio/music/ui/view/SeekbarView;->setOnChangetListener(Lcom/auraudio/music/ui/view/SeekbarView$a;)V

    .line 132
    .line 133
    .line 134
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->e:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 135
    .line 136
    invoke-virtual {v0}, Lcom/auraudio/music/ui/view/SeekBarGroup;->getSeekbarView()Lcom/auraudio/music/ui/view/SeekbarView;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    new-instance v10, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;

    .line 141
    .line 142
    iget-object v5, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->r:Landroid/widget/TextView;

    .line 143
    .line 144
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    const v2, 0x7f130712

    .line 149
    .line 150
    .line 151
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v6

    .line 155
    const/4 v3, 0x4

    .line 156
    const/4 v4, 0x4

    .line 157
    const/4 v7, 0x7

    .line 158
    move-object v1, v10

    .line 159
    move-object v2, p0

    .line 160
    invoke-direct/range {v1 .. v9}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;-><init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;IILandroid/widget/TextView;Ljava/lang/String;III)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v0, v10}, Lcom/auraudio/music/ui/view/SeekbarView;->setOnChangetListener(Lcom/auraudio/music/ui/view/SeekbarView$a;)V

    .line 164
    .line 165
    .line 166
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->f:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 167
    .line 168
    invoke-virtual {v0}, Lcom/auraudio/music/ui/view/SeekBarGroup;->getSeekbarView()Lcom/auraudio/music/ui/view/SeekbarView;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    new-instance v10, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;

    .line 173
    .line 174
    iget-object v5, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->s:Landroid/widget/TextView;

    .line 175
    .line 176
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    const v2, 0x7f130700

    .line 181
    .line 182
    .line 183
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v6

    .line 187
    const/4 v8, 0x4

    .line 188
    const/4 v3, 0x5

    .line 189
    const/4 v4, 0x5

    .line 190
    const/16 v7, 0x8

    .line 191
    .line 192
    move-object v1, v10

    .line 193
    move-object v2, p0

    .line 194
    invoke-direct/range {v1 .. v9}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;-><init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;IILandroid/widget/TextView;Ljava/lang/String;III)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v0, v10}, Lcom/auraudio/music/ui/view/SeekbarView;->setOnChangetListener(Lcom/auraudio/music/ui/view/SeekbarView$a;)V

    .line 198
    .line 199
    .line 200
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->g:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 201
    .line 202
    invoke-virtual {v0}, Lcom/auraudio/music/ui/view/SeekBarGroup;->getSeekbarView()Lcom/auraudio/music/ui/view/SeekbarView;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    new-instance v10, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;

    .line 207
    .line 208
    iget-object v5, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->t:Landroid/widget/TextView;

    .line 209
    .line 210
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    const v2, 0x7f130704

    .line 215
    .line 216
    .line 217
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v6

    .line 221
    const/4 v3, 0x6

    .line 222
    const/4 v4, 0x6

    .line 223
    const/16 v7, 0x9

    .line 224
    .line 225
    move-object v1, v10

    .line 226
    move-object v2, p0

    .line 227
    invoke-direct/range {v1 .. v9}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;-><init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;IILandroid/widget/TextView;Ljava/lang/String;III)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v0, v10}, Lcom/auraudio/music/ui/view/SeekbarView;->setOnChangetListener(Lcom/auraudio/music/ui/view/SeekbarView$a;)V

    .line 231
    .line 232
    .line 233
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->h:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 234
    .line 235
    invoke-virtual {v0}, Lcom/auraudio/music/ui/view/SeekBarGroup;->getSeekbarView()Lcom/auraudio/music/ui/view/SeekbarView;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    new-instance v10, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;

    .line 240
    .line 241
    iget-object v5, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->u:Landroid/widget/TextView;

    .line 242
    .line 243
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    const v2, 0x7f1306ff

    .line 248
    .line 249
    .line 250
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v6

    .line 254
    const/4 v3, 0x7

    .line 255
    const/4 v4, 0x7

    .line 256
    const/16 v7, 0xa

    .line 257
    .line 258
    move-object v1, v10

    .line 259
    move-object v2, p0

    .line 260
    invoke-direct/range {v1 .. v9}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;-><init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;IILandroid/widget/TextView;Ljava/lang/String;III)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {v0, v10}, Lcom/auraudio/music/ui/view/SeekbarView;->setOnChangetListener(Lcom/auraudio/music/ui/view/SeekbarView$a;)V

    .line 264
    .line 265
    .line 266
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->i:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 267
    .line 268
    invoke-virtual {v0}, Lcom/auraudio/music/ui/view/SeekBarGroup;->getSeekbarView()Lcom/auraudio/music/ui/view/SeekbarView;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    new-instance v10, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;

    .line 273
    .line 274
    iget-object v5, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->v:Landroid/widget/TextView;

    .line 275
    .line 276
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 277
    .line 278
    .line 279
    move-result-object v1

    .line 280
    const v2, 0x7f130706

    .line 281
    .line 282
    .line 283
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v6

    .line 287
    const/16 v3, 0x8

    .line 288
    .line 289
    const/16 v4, 0x8

    .line 290
    .line 291
    const/16 v7, 0xb

    .line 292
    .line 293
    move-object v1, v10

    .line 294
    move-object v2, p0

    .line 295
    invoke-direct/range {v1 .. v9}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;-><init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;IILandroid/widget/TextView;Ljava/lang/String;III)V

    .line 296
    .line 297
    .line 298
    invoke-virtual {v0, v10}, Lcom/auraudio/music/ui/view/SeekbarView;->setOnChangetListener(Lcom/auraudio/music/ui/view/SeekbarView$a;)V

    .line 299
    .line 300
    .line 301
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->j:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 302
    .line 303
    invoke-virtual {v0}, Lcom/auraudio/music/ui/view/SeekBarGroup;->getSeekbarView()Lcom/auraudio/music/ui/view/SeekbarView;

    .line 304
    .line 305
    .line 306
    move-result-object v0

    .line 307
    new-instance v10, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;

    .line 308
    .line 309
    iget-object v5, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->w:Landroid/widget/TextView;

    .line 310
    .line 311
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 312
    .line 313
    .line 314
    move-result-object v1

    .line 315
    const v2, 0x7f1306f4

    .line 316
    .line 317
    .line 318
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object v6

    .line 322
    const/4 v8, 0x1

    .line 323
    const/16 v3, 0x9

    .line 324
    .line 325
    const/16 v4, 0x9

    .line 326
    .line 327
    const/16 v7, 0xc

    .line 328
    .line 329
    move-object v1, v10

    .line 330
    move-object v2, p0

    .line 331
    invoke-direct/range {v1 .. v9}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;-><init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;IILandroid/widget/TextView;Ljava/lang/String;III)V

    .line 332
    .line 333
    .line 334
    invoke-virtual {v0, v10}, Lcom/auraudio/music/ui/view/SeekbarView;->setOnChangetListener(Lcom/auraudio/music/ui/view/SeekbarView$a;)V

    .line 335
    .line 336
    .line 337
    return-void
.end method

.method public k4()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->b:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$l;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$l;-><init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->c:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 13
    .line 14
    new-instance v1, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$l;

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$l;-><init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->d:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 24
    .line 25
    new-instance v1, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$l;

    .line 26
    .line 27
    const/4 v2, 0x3

    .line 28
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$l;-><init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;I)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->e:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 35
    .line 36
    new-instance v1, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$l;

    .line 37
    .line 38
    const/4 v2, 0x4

    .line 39
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$l;-><init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;I)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->f:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 46
    .line 47
    new-instance v1, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$l;

    .line 48
    .line 49
    const/4 v2, 0x5

    .line 50
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$l;-><init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->g:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 57
    .line 58
    new-instance v1, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$l;

    .line 59
    .line 60
    const/4 v2, 0x6

    .line 61
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$l;-><init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;I)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 65
    .line 66
    .line 67
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->h:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 68
    .line 69
    new-instance v1, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$l;

    .line 70
    .line 71
    const/4 v2, 0x7

    .line 72
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$l;-><init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;I)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->i:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 79
    .line 80
    new-instance v1, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$l;

    .line 81
    .line 82
    const/16 v2, 0x8

    .line 83
    .line 84
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$l;-><init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;I)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 88
    .line 89
    .line 90
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->j:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 91
    .line 92
    new-instance v1, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$l;

    .line 93
    .line 94
    const/16 v2, 0x9

    .line 95
    .line 96
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$l;-><init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;I)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 100
    .line 101
    .line 102
    return-void
.end method

.method public final synthetic lambda$initView$0(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public m4(III)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->m:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->m:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iget v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->V3:I

    .line 16
    .line 17
    if-ne v0, v1, :cond_1

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->m:Ljava/util/List;

    .line 22
    .line 23
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    invoke-static {v0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->K:[F

    .line 34
    .line 35
    aget p3, v1, p3

    .line 36
    .line 37
    mul-float v0, v0, p3

    .line 38
    .line 39
    iget-object p3, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 40
    .line 41
    invoke-interface {p3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p3

    .line 45
    check-cast p3, LH4/x;

    .line 46
    .line 47
    invoke-virtual {p3, v0}, LH4/x;->g(F)V

    .line 48
    .line 49
    .line 50
    iget-object p3, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 51
    .line 52
    invoke-interface {p3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    check-cast p1, LH4/x;

    .line 57
    .line 58
    invoke-virtual {p1, p2}, LH4/x;->k(I)V

    .line 59
    .line 60
    .line 61
    :cond_1
    return-void
.end method

.method public n4(I)[F
    .locals 6

    .line 1
    int-to-float v0, p1

    .line 2
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 3
    .line 4
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    check-cast v1, LH4/x;

    .line 9
    .line 10
    invoke-virtual {v1}, LH4/x;->c()F

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    iget-object v2, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, LH4/x;

    .line 21
    .line 22
    invoke-virtual {v2}, LH4/x;->f()F

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    iget-object v3, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {v3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, LH4/x;

    .line 33
    .line 34
    invoke-virtual {v3}, LH4/x;->a()F

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    iget-object v4, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 39
    .line 40
    invoke-interface {v4, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    check-cast p1, LH4/x;

    .line 45
    .line 46
    invoke-virtual {p1}, LH4/x;->b()I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    int-to-float p1, p1

    .line 51
    const/4 v4, 0x6

    .line 52
    new-array v4, v4, [F

    .line 53
    .line 54
    const/4 v5, 0x0

    .line 55
    aput v0, v4, v5

    .line 56
    .line 57
    const/high16 v0, 0x3f800000    # 1.0f

    .line 58
    .line 59
    const/4 v5, 0x1

    .line 60
    aput v0, v4, v5

    .line 61
    .line 62
    const/4 v0, 0x2

    .line 63
    aput v1, v4, v0

    .line 64
    .line 65
    const/4 v0, 0x3

    .line 66
    aput v2, v4, v0

    .line 67
    .line 68
    const/4 v0, 0x4

    .line 69
    aput v3, v4, v0

    .line 70
    .line 71
    const/4 v0, 0x5

    .line 72
    aput p1, v4, v0

    .line 73
    .line 74
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    const-string v0, "peq_param"

    .line 79
    .line 80
    invoke-static {v4}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->l4([F)[F

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {p1, v0, v1}, Lcom/hiby/music/sdk/SmartAv;->native_setObjectAttr(Ljava/lang/String;Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    const-string v0, "peq_response"

    .line 92
    .line 93
    invoke-virtual {p1, v0}, Lcom/hiby/music/sdk/SmartAv;->getObjectAttr(Ljava/lang/String;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    check-cast p1, [F

    .line 98
    .line 99
    return-object p1
.end method

.method public newMixerLocalSetting(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public newSettings(ZLjava/lang/String;)Z
    .locals 7

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    if-eqz p2, :cond_3

    .line 4
    .line 5
    const-string p1, ""

    .line 6
    .line 7
    if-eq p2, p1, :cond_3

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-lez p1, :cond_2

    .line 16
    .line 17
    invoke-static {p2, p0}, Lcom/auraudio/music/tools/Util;->getMixerData(Ljava/lang/String;Landroid/content/Context;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-gtz p1, :cond_1

    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 28
    .line 29
    invoke-static {p1, p2, p0}, Lcom/auraudio/music/tools/Util;->setMixerData(Ljava/util/List;Ljava/lang/String;Landroid/content/Context;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-nez p1, :cond_0

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const p2, 0x7f130668

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    const p2, 0x7f13066a

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    new-instance p1, LP6/l0;

    .line 66
    .line 67
    invoke-direct {p1, p0}, LP6/l0;-><init>(Landroid/content/Context;)V

    .line 68
    .line 69
    .line 70
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 71
    .line 72
    invoke-virtual {p1, v0, p2}, LP6/l0;->T(Ljava/util/List;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    const v0, 0x7f1304e7

    .line 80
    .line 81
    .line 82
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    const/4 v5, 0x0

    .line 87
    const/4 v6, 0x0

    .line 88
    const/4 v1, 0x0

    .line 89
    const/4 v3, 0x0

    .line 90
    const/4 v4, 0x0

    .line 91
    move-object v0, p1

    .line 92
    invoke-virtual/range {v0 .. v6}, LP6/l0;->C(ILjava/lang/String;IILH4/k;LP6/l0$x;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1}, LP6/l0;->U()V

    .line 96
    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    const p2, 0x7f130669

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    :cond_3
    :goto_0
    const/4 p1, 0x0

    .line 114
    return p1
.end method

.method public o4(IILcom/auraudio/music/ui/view/SeekbarView;I)I
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x3()I

    .line 2
    .line 3
    .line 4
    move-result p4

    .line 5
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->q3:Z

    .line 6
    .line 7
    if-nez v0, :cond_5

    .line 8
    .line 9
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->Ua:Z

    .line 10
    .line 11
    if-eqz v0, :cond_5

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->m:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Ljava/lang/String;

    .line 20
    .line 21
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->m:Ljava/util/List;

    .line 26
    .line 27
    iget-object v2, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 28
    .line 29
    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, LH4/x;

    .line 34
    .line 35
    invoke-virtual {v2}, LH4/x;->e()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Ljava/lang/String;

    .line 44
    .line 45
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    const/4 v2, 0x0

    .line 50
    if-le v0, v1, :cond_2

    .line 51
    .line 52
    iget-object p2, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 53
    .line 54
    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    check-cast p1, LH4/x;

    .line 59
    .line 60
    invoke-virtual {p1}, LH4/x;->e()I

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    add-int/2addr p1, p4

    .line 65
    if-gtz p1, :cond_0

    .line 66
    .line 67
    const/4 p2, 0x0

    .line 68
    goto :goto_0

    .line 69
    :cond_0
    iget p2, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y1:I

    .line 70
    .line 71
    if-lt p1, p2, :cond_1

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    move p2, p1

    .line 75
    :goto_0
    int-to-float p1, p2

    .line 76
    invoke-virtual {p3, p1}, Lcom/auraudio/music/ui/view/SeekbarView;->setProgress(F)V

    .line 77
    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->m:Ljava/util/List;

    .line 81
    .line 82
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    check-cast v0, Ljava/lang/String;

    .line 87
    .line 88
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->m:Ljava/util/List;

    .line 93
    .line 94
    iget-object v3, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 95
    .line 96
    invoke-interface {v3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    check-cast v3, LH4/x;

    .line 101
    .line 102
    invoke-virtual {v3}, LH4/x;->e()I

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    check-cast v1, Ljava/lang/String;

    .line 111
    .line 112
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    if-ge v0, v1, :cond_5

    .line 117
    .line 118
    iget-object p2, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 119
    .line 120
    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    check-cast p1, LH4/x;

    .line 125
    .line 126
    invoke-virtual {p1}, LH4/x;->e()I

    .line 127
    .line 128
    .line 129
    move-result p1

    .line 130
    sub-int/2addr p1, p4

    .line 131
    if-gtz p1, :cond_3

    .line 132
    .line 133
    const/4 p2, 0x0

    .line 134
    goto :goto_1

    .line 135
    :cond_3
    iget p2, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y1:I

    .line 136
    .line 137
    if-lt p1, p2, :cond_4

    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_4
    move p2, p1

    .line 141
    :goto_1
    int-to-float p1, p2

    .line 142
    invoke-virtual {p3, p1}, Lcom/auraudio/music/ui/view/SeekbarView;->setProgress(F)V

    .line 143
    .line 144
    .line 145
    :cond_5
    :goto_2
    return p2
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d0060

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/auraudio/music/tools/PeakingMixerTools;->getInstance()Lcom/auraudio/music/tools/PeakingMixerTools;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1, p0}, Lcom/auraudio/music/tools/PeakingMixerTools;->setContext(Landroid/content/Context;)V

    .line 15
    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/tools/PeakingMixerTools;->getInstance()Lcom/auraudio/music/tools/PeakingMixerTools;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1}, Lcom/auraudio/music/tools/PeakingMixerTools;->initPeq()V

    .line 22
    .line 23
    .line 24
    const/4 p1, 0x1

    .line 25
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->R3(I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->initView()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->initData()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->K3()V

    .line 35
    .line 36
    .line 37
    invoke-static {}, LP6/Q0;->a()LP6/Q0;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1, p0}, LP6/Q0;->c(LP6/Q0$a;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->r4()V

    .line 45
    .line 46
    .line 47
    const p1, 0x7f0a09e9

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->hb:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public p4()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->X3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final q4(ILandroid/widget/TextView;Ljava/lang/String;Lcom/auraudio/music/ui/view/SeekbarView;IIII)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->V3:I

    .line 2
    .line 3
    if-le p5, v0, :cond_0

    .line 4
    .line 5
    move p5, v0

    .line 6
    :cond_0
    new-instance v0, LH4/w;

    .line 7
    .line 8
    invoke-direct {v0}, LH4/w;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, LH4/w;->p(I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p2}, LH4/w;->r(Landroid/widget/TextView;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p3}, LH4/w;->q(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p4}, LH4/w;->o(Lcom/auraudio/music/ui/view/SeekbarView;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p5}, LH4/w;->m(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, p6}, LH4/w;->k(I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p7}, LH4/w;->j(I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, p8}, LH4/w;->l(I)V

    .line 33
    .line 34
    .line 35
    new-instance p1, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$j;

    .line 36
    .line 37
    invoke-direct {p1, p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$j;-><init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;)V

    .line 38
    .line 39
    .line 40
    invoke-static {p1, v0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$j;->a(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$j;LH4/w;)V

    .line 41
    .line 42
    .line 43
    iget-object p2, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I4:Ljava/util/concurrent/ExecutorService;

    .line 44
    .line 45
    invoke-interface {p2, p1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public r4()V
    .locals 4

    .line 1
    new-instance v0, Landroid/os/Message;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Message;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x3

    .line 7
    iput v1, v0, Landroid/os/Message;->what:I

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->hb:Landroid/os/Handler;

    .line 10
    .line 11
    const-wide/16 v2, 0x32

    .line 12
    .line 13
    invoke-virtual {v1, v0, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public resetMixerSettings()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->initData()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->i4()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->a4()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 11
    .line 12
    const-string v1, "getMixer"

    .line 13
    .line 14
    invoke-static {v0, v1, p0}, Lcom/auraudio/music/tools/Util;->setMixerData(Ljava/util/List;Ljava/lang/String;Landroid/content/Context;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public s4()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "sliding_eq"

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
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-lez v0, :cond_0

    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 23
    .line 24
    const-string v1, "getMixer"

    .line 25
    .line 26
    invoke-static {v0, v1, p0}, Lcom/auraudio/music/tools/Util;->setMixerData(Ljava/util/List;Ljava/lang/String;Landroid/content/Context;)Z

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public storageCallback(Ljava/lang/String;)Ljava/lang/String;
    .locals 8

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    const-string v0, ""

    .line 4
    .line 5
    if-eq p1, v0, :cond_3

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-lez v0, :cond_2

    .line 14
    .line 15
    invoke-static {p1, p0}, Lcom/auraudio/music/tools/Util;->getMixerData(Ljava/lang/String;Landroid/content/Context;)Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-gtz v0, :cond_1

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 26
    .line 27
    invoke-static {v0, p1, p0}, Lcom/auraudio/music/tools/Util;->setMixerData(Ljava/util/List;Ljava/lang/String;Landroid/content/Context;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-nez p1, :cond_0

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    const v0, 0x7f130668

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    const v0, 0x7f13066a

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    new-instance v7, LP6/l0;

    .line 64
    .line 65
    invoke-direct {v7, p0}, LP6/l0;-><init>(Landroid/content/Context;)V

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 69
    .line 70
    invoke-virtual {v7, v0, p1}, LP6/l0;->T(Ljava/util/List;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    const v0, 0x7f1304e7

    .line 78
    .line 79
    .line 80
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    const/4 v5, 0x0

    .line 85
    const/4 v6, 0x0

    .line 86
    const/4 v1, 0x0

    .line 87
    const/4 v3, 0x0

    .line 88
    const/4 v4, 0x0

    .line 89
    move-object v0, v7

    .line 90
    invoke-virtual/range {v0 .. v6}, LP6/l0;->C(ILjava/lang/String;IILH4/k;LP6/l0$x;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v7}, LP6/l0;->U()V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    const v0, 0x7f130669

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    :cond_3
    :goto_0
    const/4 p1, 0x0

    .line 112
    return-object p1
.end method

.method public t4()V
    .locals 2

    .line 1
    new-instance v0, Landroid/os/Message;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Message;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    iput v1, v0, Landroid/os/Message;->what:I

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->hb:Landroid/os/Handler;

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public u4()V
    .locals 9

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "mixer_model"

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
    const/4 v3, 0x3

    .line 13
    const/4 v4, 0x1

    .line 14
    const/4 v5, 0x2

    .line 15
    if-eqz v0, :cond_3

    .line 16
    .line 17
    const/16 v1, 0x28

    .line 18
    .line 19
    if-eq v0, v4, :cond_2

    .line 20
    .line 21
    if-eq v0, v5, :cond_1

    .line 22
    .line 23
    if-eq v0, v3, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/16 v0, 0x64

    .line 27
    .line 28
    iput v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 29
    .line 30
    const/16 v0, 0xc8

    .line 31
    .line 32
    iput v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y1:I

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    iput v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 36
    .line 37
    const/16 v0, 0x50

    .line 38
    .line 39
    iput v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y1:I

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    const/16 v0, 0x14

    .line 43
    .line 44
    iput v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C1:I

    .line 45
    .line 46
    iput v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y1:I

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0, v1, v4, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 54
    .line 55
    .line 56
    :goto_0
    const/4 v0, 0x0

    .line 57
    :goto_1
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 58
    .line 59
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-ge v0, v1, :cond_a

    .line 64
    .line 65
    if-nez v0, :cond_6

    .line 66
    .line 67
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 68
    .line 69
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    check-cast v1, LH4/x;

    .line 74
    .line 75
    invoke-virtual {v1}, LH4/x;->e()I

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    iget v6, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->h3:I

    .line 80
    .line 81
    div-int/2addr v6, v5

    .line 82
    iget v7, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y1:I

    .line 83
    .line 84
    div-int/2addr v7, v5

    .line 85
    invoke-virtual {p0, v1, v6, v7}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->w3(III)I

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    if-gez v1, :cond_4

    .line 90
    .line 91
    const/4 v1, 0x0

    .line 92
    :cond_4
    iget v6, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y1:I

    .line 93
    .line 94
    if-le v1, v6, :cond_5

    .line 95
    .line 96
    move v1, v6

    .line 97
    :cond_5
    iget-object v6, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x:Ljava/util/List;

    .line 98
    .line 99
    invoke-interface {v6, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v6

    .line 103
    check-cast v6, Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 104
    .line 105
    invoke-virtual {v6}, Lcom/auraudio/music/ui/view/SeekBarGroup;->getSeekbarView()Lcom/auraudio/music/ui/view/SeekbarView;

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    iget v7, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y1:I

    .line 110
    .line 111
    invoke-virtual {v6, v7}, Lcom/auraudio/music/ui/view/SeekbarView;->setSeekbarMax(I)V

    .line 112
    .line 113
    .line 114
    iget-object v6, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x:Ljava/util/List;

    .line 115
    .line 116
    invoke-interface {v6, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v6

    .line 120
    check-cast v6, Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 121
    .line 122
    invoke-virtual {v6}, Lcom/auraudio/music/ui/view/SeekBarGroup;->getSeekbarView()Lcom/auraudio/music/ui/view/SeekbarView;

    .line 123
    .line 124
    .line 125
    move-result-object v6

    .line 126
    int-to-float v7, v1

    .line 127
    invoke-virtual {v6, v7}, Lcom/auraudio/music/ui/view/SeekbarView;->setProgress(F)V

    .line 128
    .line 129
    .line 130
    iget-object v6, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 131
    .line 132
    invoke-interface {v6, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v6

    .line 136
    check-cast v6, LH4/x;

    .line 137
    .line 138
    invoke-virtual {v6, v1}, LH4/x;->k(I)V

    .line 139
    .line 140
    .line 141
    iget-object v6, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 142
    .line 143
    invoke-interface {v6, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v6

    .line 147
    check-cast v6, LH4/x;

    .line 148
    .line 149
    invoke-virtual {v6, v1}, LH4/x;->k(I)V

    .line 150
    .line 151
    .line 152
    iget-object v6, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 153
    .line 154
    invoke-interface {v6, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v6

    .line 158
    check-cast v6, LH4/x;

    .line 159
    .line 160
    invoke-virtual {v6, v1}, LH4/x;->k(I)V

    .line 161
    .line 162
    .line 163
    iget-object v6, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 164
    .line 165
    invoke-interface {v6, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v6

    .line 169
    check-cast v6, LH4/x;

    .line 170
    .line 171
    invoke-virtual {v6, v1}, LH4/x;->k(I)V

    .line 172
    .line 173
    .line 174
    :cond_6
    const/4 v1, 0x4

    .line 175
    if-lt v0, v1, :cond_9

    .line 176
    .line 177
    iget-object v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 178
    .line 179
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    check-cast v1, LH4/x;

    .line 184
    .line 185
    invoke-virtual {v1}, LH4/x;->e()I

    .line 186
    .line 187
    .line 188
    move-result v1

    .line 189
    iget v6, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->h3:I

    .line 190
    .line 191
    div-int/2addr v6, v5

    .line 192
    iget v7, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y1:I

    .line 193
    .line 194
    div-int/2addr v7, v5

    .line 195
    invoke-virtual {p0, v1, v6, v7}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->w3(III)I

    .line 196
    .line 197
    .line 198
    move-result v1

    .line 199
    if-gez v1, :cond_7

    .line 200
    .line 201
    const/4 v1, 0x0

    .line 202
    :cond_7
    iget v6, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y1:I

    .line 203
    .line 204
    if-le v1, v6, :cond_8

    .line 205
    .line 206
    move v1, v6

    .line 207
    :cond_8
    iget-object v6, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x:Ljava/util/List;

    .line 208
    .line 209
    add-int/lit8 v7, v0, -0x3

    .line 210
    .line 211
    invoke-interface {v6, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v6

    .line 215
    check-cast v6, Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 216
    .line 217
    invoke-virtual {v6}, Lcom/auraudio/music/ui/view/SeekBarGroup;->getSeekbarView()Lcom/auraudio/music/ui/view/SeekbarView;

    .line 218
    .line 219
    .line 220
    move-result-object v6

    .line 221
    iget v8, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y1:I

    .line 222
    .line 223
    invoke-virtual {v6, v8}, Lcom/auraudio/music/ui/view/SeekbarView;->setSeekbarMax(I)V

    .line 224
    .line 225
    .line 226
    iget-object v6, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->x:Ljava/util/List;

    .line 227
    .line 228
    invoke-interface {v6, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v6

    .line 232
    check-cast v6, Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 233
    .line 234
    invoke-virtual {v6}, Lcom/auraudio/music/ui/view/SeekBarGroup;->getSeekbarView()Lcom/auraudio/music/ui/view/SeekbarView;

    .line 235
    .line 236
    .line 237
    move-result-object v6

    .line 238
    int-to-float v7, v1

    .line 239
    invoke-virtual {v6, v7}, Lcom/auraudio/music/ui/view/SeekbarView;->setProgress(F)V

    .line 240
    .line 241
    .line 242
    iget-object v6, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y:Ljava/util/List;

    .line 243
    .line 244
    invoke-interface {v6, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v6

    .line 248
    check-cast v6, LH4/x;

    .line 249
    .line 250
    invoke-virtual {v6, v1}, LH4/x;->k(I)V

    .line 251
    .line 252
    .line 253
    :cond_9
    add-int/lit8 v0, v0, 0x1

    .line 254
    .line 255
    goto/16 :goto_1

    .line 256
    .line 257
    :cond_a
    iget v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->y1:I

    .line 258
    .line 259
    iput v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->h3:I

    .line 260
    .line 261
    return-void
.end method

.method public w3(III)I
    .locals 0

    .line 1
    sub-int/2addr p1, p2

    add-int/2addr p1, p3

    return p1
.end method

.method public x3()I
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "mixer_model"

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
    const/4 v1, 0x1

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v1, 0x2

    .line 18
    if-ne v0, v1, :cond_1

    .line 19
    .line 20
    const/4 v2, 0x2

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 v1, 0x3

    .line 23
    if-ne v0, v1, :cond_2

    .line 24
    .line 25
    const/4 v2, 0x5

    .line 26
    :cond_2
    :goto_0
    return v2
.end method
