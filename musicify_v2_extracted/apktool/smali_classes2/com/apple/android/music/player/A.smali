.class public final Lcom/apple/android/music/player/A;
.super Lcom/apple/android/music/player/i1;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player/A$a;,
        Lcom/apple/android/music/player/A$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/player/i1<",
        "Lcom/apple/android/music/player/A$a;",
        ">;"
    }
.end annotation


# static fields
.field public static final i0:Landroid/view/animation/PathInterpolator;

.field public static final j0:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Character$UnicodeBlock;",
            ">;"
        }
    .end annotation
.end field

.field public static final k0:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Character$UnicodeBlock;",
            ">;"
        }
    .end annotation
.end field

.field public static final l0:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Character$UnicodeBlock;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public A:Z

.field public B:Z

.field public final C:F

.field public final D:F

.field public E:I

.field public F:I

.field public G:J

.field public final H:I

.field public final I:I

.field public final J:F

.field public K:Ljava/lang/CharSequence;

.field public L:Landroid/animation/AnimatorSet;

.field public M:Landroid/animation/ValueAnimator;

.field public N:Landroid/animation/ValueAnimator;

.field public final O:[I

.field public final P:[I

.field public final Q:[I

.field public final R:[I

.field public S:I

.field public T:I

.field public U:I

.field public V:I

.field public W:I

.field public final X:[I

.field public final Y:[I

.field public final Z:[I

.field public final a0:[I

.field public final b0:F

.field public c0:Z

.field public d0:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$a;",
            ">;"
        }
    .end annotation
.end field

.field public e0:I

.field public final f0:Lq8/G9;

.field public final g0:Lq8/E9;

.field public final h0:Lq8/y9;

.field public final j:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/player/viewmodel/a<",
            "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;",
            ">;>;"
        }
    .end annotation
.end field

.field public final k:Landroidx/lifecycle/C;

.field public final l:Lcom/apple/android/music/player/e1;

.field public final m:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$t;

.field public final n:Landroid/view/LayoutInflater;

.field public o:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

.field public p:Lcom/apple/android/music/ttml/j;

.field public final q:Ljava/util/LinkedHashSet;

.field public final r:Ljava/util/TreeSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/TreeSet<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final s:Ljava/util/TreeSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/TreeSet<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final t:Ljava/util/LinkedHashSet;

.field public u:Ljava/lang/Integer;

.field public v:Z

.field public final w:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Ljava/util/SortedSet<",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation
.end field

.field public final x:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Ljava/util/SortedSet<",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation
.end field

.field public y:Lcom/apple/android/music/player/fragment/K;

.field public final z:Lcom/apple/android/music/collection/mediaapi/fragment/u;


# direct methods
.method static constructor <clinit>()V
    .locals 17

    .line 1
    new-instance v0, Landroid/view/animation/PathInterpolator;

    .line 2
    .line 3
    const/high16 v1, 0x3f800000    # 1.0f

    .line 4
    .line 5
    const/high16 v2, 0x3e800000    # 0.25f

    .line 6
    .line 7
    const v3, 0x3dcccccd    # 0.1f

    .line 8
    .line 9
    .line 10
    invoke-direct {v0, v2, v3, v2, v1}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/android/music/player/A;->i0:Landroid/view/animation/PathInterpolator;

    .line 14
    .line 15
    sget-object v4, Ljava/lang/Character$UnicodeBlock;->CJK_UNIFIED_IDEOGRAPHS:Ljava/lang/Character$UnicodeBlock;

    .line 16
    .line 17
    sget-object v5, Ljava/lang/Character$UnicodeBlock;->HIRAGANA:Ljava/lang/Character$UnicodeBlock;

    .line 18
    .line 19
    sget-object v6, Ljava/lang/Character$UnicodeBlock;->KATAKANA:Ljava/lang/Character$UnicodeBlock;

    .line 20
    .line 21
    filled-new-array {v4, v5, v6}, [Ljava/lang/Character$UnicodeBlock;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sput-object v0, Lcom/apple/android/music/player/A;->j0:Ljava/util/Set;

    .line 30
    .line 31
    sget-object v7, Ljava/lang/Character$UnicodeBlock;->THAI:Ljava/lang/Character$UnicodeBlock;

    .line 32
    .line 33
    sget-object v8, Ljava/lang/Character$UnicodeBlock;->ARABIC:Ljava/lang/Character$UnicodeBlock;

    .line 34
    .line 35
    sget-object v9, Ljava/lang/Character$UnicodeBlock;->ARABIC_SUPPLEMENT:Ljava/lang/Character$UnicodeBlock;

    .line 36
    .line 37
    sget-object v10, Ljava/lang/Character$UnicodeBlock;->ARABIC_EXTENDED_A:Ljava/lang/Character$UnicodeBlock;

    .line 38
    .line 39
    sget-object v11, Ljava/lang/Character$UnicodeBlock;->ARABIC_PRESENTATION_FORMS_A:Ljava/lang/Character$UnicodeBlock;

    .line 40
    .line 41
    sget-object v12, Ljava/lang/Character$UnicodeBlock;->ARABIC_PRESENTATION_FORMS_B:Ljava/lang/Character$UnicodeBlock;

    .line 42
    .line 43
    sget-object v13, Ljava/lang/Character$UnicodeBlock;->DEVANAGARI:Ljava/lang/Character$UnicodeBlock;

    .line 44
    .line 45
    sget-object v14, Ljava/lang/Character$UnicodeBlock;->HANGUL_SYLLABLES:Ljava/lang/Character$UnicodeBlock;

    .line 46
    .line 47
    sget-object v15, Ljava/lang/Character$UnicodeBlock;->HANGUL_JAMO:Ljava/lang/Character$UnicodeBlock;

    .line 48
    .line 49
    sget-object v16, Ljava/lang/Character$UnicodeBlock;->HANGUL_COMPATIBILITY_JAMO:Ljava/lang/Character$UnicodeBlock;

    .line 50
    .line 51
    filled-new-array/range {v4 .. v16}, [Ljava/lang/Character$UnicodeBlock;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-static {v0}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    sput-object v0, Lcom/apple/android/music/player/A;->k0:Ljava/util/Set;

    .line 60
    .line 61
    filled-new-array/range {v8 .. v13}, [Ljava/lang/Character$UnicodeBlock;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-static {v0}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    sput-object v0, Lcom/apple/android/music/player/A;->l0:Ljava/util/Set;

    .line 70
    .line 71
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/lifecycle/H;Landroidx/lifecycle/C;Lcom/apple/android/music/player/e1;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$t;)V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const-string v1, "context"

    .line 3
    .line 4
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v1, "wordHighlightNotifier"

    .line 8
    .line 9
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v1, "viewLifecycleOwner"

    .line 13
    .line 14
    invoke-static {p3, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v1, "controller"

    .line 18
    .line 19
    invoke-static {p4, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-direct {p0}, Lcom/apple/android/music/player/i1;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object p2, p0, Lcom/apple/android/music/player/A;->j:Landroidx/lifecycle/H;

    .line 26
    .line 27
    iput-object p3, p0, Lcom/apple/android/music/player/A;->k:Landroidx/lifecycle/C;

    .line 28
    .line 29
    iput-object p4, p0, Lcom/apple/android/music/player/A;->l:Lcom/apple/android/music/player/e1;

    .line 30
    .line 31
    iput-object p5, p0, Lcom/apple/android/music/player/A;->m:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$t;

    .line 32
    .line 33
    new-instance p2, Ljava/util/LinkedHashSet;

    .line 34
    .line 35
    invoke-direct {p2}, Ljava/util/LinkedHashSet;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object p2, p0, Lcom/apple/android/music/player/A;->q:Ljava/util/LinkedHashSet;

    .line 39
    .line 40
    new-instance p2, Ljava/util/TreeSet;

    .line 41
    .line 42
    invoke-direct {p2}, Ljava/util/TreeSet;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object p2, p0, Lcom/apple/android/music/player/A;->r:Ljava/util/TreeSet;

    .line 46
    .line 47
    new-instance p2, Ljava/util/TreeSet;

    .line 48
    .line 49
    invoke-direct {p2}, Ljava/util/TreeSet;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object p2, p0, Lcom/apple/android/music/player/A;->s:Ljava/util/TreeSet;

    .line 53
    .line 54
    new-instance p2, Ljava/util/LinkedHashSet;

    .line 55
    .line 56
    invoke-direct {p2}, Ljava/util/LinkedHashSet;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object p2, p0, Lcom/apple/android/music/player/A;->t:Ljava/util/LinkedHashSet;

    .line 60
    .line 61
    new-instance p2, Landroid/util/SparseArray;

    .line 62
    .line 63
    invoke-direct {p2}, Landroid/util/SparseArray;-><init>()V

    .line 64
    .line 65
    .line 66
    iput-object p2, p0, Lcom/apple/android/music/player/A;->w:Landroid/util/SparseArray;

    .line 67
    .line 68
    new-instance p2, Landroid/util/SparseArray;

    .line 69
    .line 70
    invoke-direct {p2}, Landroid/util/SparseArray;-><init>()V

    .line 71
    .line 72
    .line 73
    iput-object p2, p0, Lcom/apple/android/music/player/A;->x:Landroid/util/SparseArray;

    .line 74
    .line 75
    const/4 p2, -0x1

    .line 76
    iput p2, p0, Lcom/apple/android/music/player/A;->E:I

    .line 77
    .line 78
    iput p2, p0, Lcom/apple/android/music/player/A;->F:I

    .line 79
    .line 80
    iput p2, p0, Lcom/apple/android/music/player/A;->S:I

    .line 81
    .line 82
    iput p2, p0, Lcom/apple/android/music/player/A;->T:I

    .line 83
    .line 84
    iput p2, p0, Lcom/apple/android/music/player/A;->U:I

    .line 85
    .line 86
    iput p2, p0, Lcom/apple/android/music/player/A;->V:I

    .line 87
    .line 88
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    iput-object p2, p0, Lcom/apple/android/music/player/A;->n:Landroid/view/LayoutInflater;

    .line 93
    .line 94
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 95
    .line 96
    const p4, 0x7f0d041d

    .line 97
    .line 98
    .line 99
    const/4 p5, 0x0

    .line 100
    const/4 v1, 0x0

    .line 101
    invoke-static {p2, p4, p5, v1, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 102
    .line 103
    .line 104
    move-result-object p3

    .line 105
    check-cast p3, Lq8/G9;

    .line 106
    .line 107
    iput-object p3, p0, Lcom/apple/android/music/player/A;->f0:Lq8/G9;

    .line 108
    .line 109
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 110
    .line 111
    const p4, 0x7f0d041e

    .line 112
    .line 113
    .line 114
    invoke-static {p2, p4, p5, v1, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 115
    .line 116
    .line 117
    move-result-object p3

    .line 118
    check-cast p3, Lq8/E9;

    .line 119
    .line 120
    iput-object p3, p0, Lcom/apple/android/music/player/A;->g0:Lq8/E9;

    .line 121
    .line 122
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 123
    .line 124
    const p4, 0x7f0d041a

    .line 125
    .line 126
    .line 127
    invoke-static {p2, p4, p5, v1, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 128
    .line 129
    .line 130
    move-result-object p2

    .line 131
    check-cast p2, Lq8/y9;

    .line 132
    .line 133
    iput-object p2, p0, Lcom/apple/android/music/player/A;->h0:Lq8/y9;

    .line 134
    .line 135
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$f;->u(Z)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 139
    .line 140
    .line 141
    move-result-object p2

    .line 142
    sget-object p3, Lm2/g;->a:Ljava/lang/ThreadLocal;

    .line 143
    .line 144
    const p3, 0x7f07021d

    .line 145
    .line 146
    .line 147
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getFloat(I)F

    .line 148
    .line 149
    .line 150
    move-result p2

    .line 151
    iput p2, p0, Lcom/apple/android/music/player/A;->C:F

    .line 152
    .line 153
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 154
    .line 155
    .line 156
    move-result-object p2

    .line 157
    const p3, 0x7f07021e

    .line 158
    .line 159
    .line 160
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getFloat(I)F

    .line 161
    .line 162
    .line 163
    move-result p2

    .line 164
    iput p2, p0, Lcom/apple/android/music/player/A;->D:F

    .line 165
    .line 166
    const p2, 0x7f0603d0

    .line 167
    .line 168
    .line 169
    invoke-virtual {p1, p2}, Landroid/content/Context;->getColor(I)I

    .line 170
    .line 171
    .line 172
    move-result p3

    .line 173
    iput p3, p0, Lcom/apple/android/music/player/A;->H:I

    .line 174
    .line 175
    const p3, 0x7f0603d3

    .line 176
    .line 177
    .line 178
    invoke-virtual {p1, p3}, Landroid/content/Context;->getColor(I)I

    .line 179
    .line 180
    .line 181
    move-result p4

    .line 182
    iput p4, p0, Lcom/apple/android/music/player/A;->I:I

    .line 183
    .line 184
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 185
    .line 186
    .line 187
    move-result-object p4

    .line 188
    const p5, 0x7f070214

    .line 189
    .line 190
    .line 191
    invoke-virtual {p4, p5}, Landroid/content/res/Resources;->getDimension(I)F

    .line 192
    .line 193
    .line 194
    move-result p4

    .line 195
    iput p4, p0, Lcom/apple/android/music/player/A;->J:F

    .line 196
    .line 197
    invoke-virtual {p1, p2}, Landroid/content/Context;->getColor(I)I

    .line 198
    .line 199
    .line 200
    move-result p2

    .line 201
    invoke-virtual {p1, p3}, Landroid/content/Context;->getColor(I)I

    .line 202
    .line 203
    .line 204
    move-result p4

    .line 205
    const/4 p5, 0x4

    .line 206
    new-array v2, p5, [I

    .line 207
    .line 208
    move v3, v1

    .line 209
    :goto_0
    if-ge v3, p5, :cond_0

    .line 210
    .line 211
    aput p2, v2, v3

    .line 212
    .line 213
    add-int/2addr v3, v0

    .line 214
    goto :goto_0

    .line 215
    :cond_0
    iput-object v2, p0, Lcom/apple/android/music/player/A;->O:[I

    .line 216
    .line 217
    new-array v2, p5, [I

    .line 218
    .line 219
    move v3, v1

    .line 220
    :goto_1
    if-ge v3, p5, :cond_1

    .line 221
    .line 222
    aput p4, v2, v3

    .line 223
    .line 224
    add-int/2addr v3, v0

    .line 225
    goto :goto_1

    .line 226
    :cond_1
    iput-object v2, p0, Lcom/apple/android/music/player/A;->P:[I

    .line 227
    .line 228
    filled-new-array {p2, p2, p4, p4}, [I

    .line 229
    .line 230
    .line 231
    move-result-object v2

    .line 232
    iput-object v2, p0, Lcom/apple/android/music/player/A;->Q:[I

    .line 233
    .line 234
    filled-new-array {p4, p4, p2, p2}, [I

    .line 235
    .line 236
    .line 237
    move-result-object p2

    .line 238
    iput-object p2, p0, Lcom/apple/android/music/player/A;->R:[I

    .line 239
    .line 240
    const p2, 0x7f0603cf

    .line 241
    .line 242
    .line 243
    invoke-virtual {p1, p2}, Landroid/content/Context;->getColor(I)I

    .line 244
    .line 245
    .line 246
    move-result p2

    .line 247
    invoke-virtual {p1, p3}, Landroid/content/Context;->getColor(I)I

    .line 248
    .line 249
    .line 250
    move-result p3

    .line 251
    new-array p4, p5, [I

    .line 252
    .line 253
    move v2, v1

    .line 254
    :goto_2
    if-ge v2, p5, :cond_2

    .line 255
    .line 256
    aput p2, p4, v2

    .line 257
    .line 258
    add-int/2addr v2, v0

    .line 259
    goto :goto_2

    .line 260
    :cond_2
    iput-object p4, p0, Lcom/apple/android/music/player/A;->X:[I

    .line 261
    .line 262
    new-array p4, p5, [I

    .line 263
    .line 264
    :goto_3
    if-ge v1, p5, :cond_3

    .line 265
    .line 266
    aput p3, p4, v1

    .line 267
    .line 268
    add-int/2addr v1, v0

    .line 269
    goto :goto_3

    .line 270
    :cond_3
    iput-object p4, p0, Lcom/apple/android/music/player/A;->Y:[I

    .line 271
    .line 272
    filled-new-array {p2, p2, p3, p3}, [I

    .line 273
    .line 274
    .line 275
    move-result-object p4

    .line 276
    iput-object p4, p0, Lcom/apple/android/music/player/A;->Z:[I

    .line 277
    .line 278
    filled-new-array {p3, p3, p2, p2}, [I

    .line 279
    .line 280
    .line 281
    move-result-object p2

    .line 282
    iput-object p2, p0, Lcom/apple/android/music/player/A;->a0:[I

    .line 283
    .line 284
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 285
    .line 286
    .line 287
    move-result-object p1

    .line 288
    const p2, 0x7f070213

    .line 289
    .line 290
    .line 291
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 292
    .line 293
    .line 294
    move-result p1

    .line 295
    iput p1, p0, Lcom/apple/android/music/player/A;->b0:F

    .line 296
    .line 297
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/u;

    .line 298
    .line 299
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/u;-><init>(Ljava/lang/Object;I)V

    .line 300
    .line 301
    .line 302
    iput-object p1, p0, Lcom/apple/android/music/player/A;->z:Lcom/apple/android/music/collection/mediaapi/fragment/u;

    .line 303
    .line 304
    return-void
.end method

.method public static final T(Lcom/apple/android/music/player/A;ILq8/o9;)V
    .locals 9

    .line 1
    iget v0, p0, Lcom/apple/android/music/player/A;->T:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    if-gtz v0, :cond_3

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/player/A;->d0:Landroid/util/SparseArray;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$a;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget-object v0, v0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$a;->b:Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object v0, v1

    .line 24
    :goto_0
    sget-object v4, Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;->Person:Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;

    .line 25
    .line 26
    if-ne v0, v4, :cond_1

    .line 27
    .line 28
    move v0, v3

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move v0, v2

    .line 31
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/player/A;->g0()Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_2

    .line 36
    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    iget v0, p0, Lcom/apple/android/music/player/A;->e0:I

    .line 40
    .line 41
    if-gt v0, v3, :cond_3

    .line 42
    .line 43
    :cond_2
    iget-object v0, p2, Lq8/o9;->Y:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 44
    .line 45
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    iput v0, p0, Lcom/apple/android/music/player/A;->T:I

    .line 50
    .line 51
    :cond_3
    iget v0, p0, Lcom/apple/android/music/player/A;->U:I

    .line 52
    .line 53
    if-gtz v0, :cond_b

    .line 54
    .line 55
    iget-object v0, p2, Lq8/o9;->Y:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 56
    .line 57
    invoke-virtual {v0}, Lcom/google/android/flexbox/FlexboxLayout;->getFlexDirection()I

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    if-nez v4, :cond_4

    .line 62
    .line 63
    invoke-virtual {v0}, Lcom/google/android/flexbox/FlexboxLayout;->getJustifyContent()I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-nez v0, :cond_4

    .line 68
    .line 69
    move v0, v3

    .line 70
    goto :goto_2

    .line 71
    :cond_4
    move v0, v2

    .line 72
    :goto_2
    iget-object v4, p2, Lq8/o9;->Y:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 73
    .line 74
    invoke-virtual {v4}, Lcom/google/android/flexbox/FlexboxLayout;->getFlexDirection()I

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    if-ne v5, v3, :cond_5

    .line 79
    .line 80
    invoke-virtual {v4}, Lcom/google/android/flexbox/FlexboxLayout;->getJustifyContent()I

    .line 81
    .line 82
    .line 83
    move-result v5

    .line 84
    if-ne v5, v3, :cond_5

    .line 85
    .line 86
    move v5, v3

    .line 87
    goto :goto_3

    .line 88
    :cond_5
    move v5, v2

    .line 89
    :goto_3
    iget-object v6, p0, Lcom/apple/android/music/player/A;->d0:Landroid/util/SparseArray;

    .line 90
    .line 91
    if-eqz v6, :cond_6

    .line 92
    .line 93
    invoke-virtual {v6, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v6

    .line 97
    check-cast v6, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$a;

    .line 98
    .line 99
    if-eqz v6, :cond_6

    .line 100
    .line 101
    iget-object v6, v6, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$a;->b:Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;

    .line 102
    .line 103
    goto :goto_4

    .line 104
    :cond_6
    move-object v6, v1

    .line 105
    :goto_4
    sget-object v7, Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;->Person:Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;

    .line 106
    .line 107
    if-eq v6, v7, :cond_7

    .line 108
    .line 109
    move v8, v3

    .line 110
    goto :goto_5

    .line 111
    :cond_7
    move v8, v2

    .line 112
    :goto_5
    if-ne v6, v7, :cond_8

    .line 113
    .line 114
    iget v6, p0, Lcom/apple/android/music/player/A;->e0:I

    .line 115
    .line 116
    if-le v6, v3, :cond_8

    .line 117
    .line 118
    move v6, v3

    .line 119
    goto :goto_6

    .line 120
    :cond_8
    move v6, v2

    .line 121
    :goto_6
    if-nez v0, :cond_9

    .line 122
    .line 123
    if-eqz v5, :cond_b

    .line 124
    .line 125
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/player/A;->g0()Z

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    if-eqz v0, :cond_b

    .line 130
    .line 131
    if-nez v8, :cond_a

    .line 132
    .line 133
    if-eqz v6, :cond_b

    .line 134
    .line 135
    :cond_a
    invoke-virtual {v4}, Landroid/view/View;->getWidth()I

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    iput v0, p0, Lcom/apple/android/music/player/A;->U:I

    .line 140
    .line 141
    :cond_b
    iget v0, p0, Lcom/apple/android/music/player/A;->V:I

    .line 142
    .line 143
    if-gtz v0, :cond_13

    .line 144
    .line 145
    iget-object v0, p2, Lq8/o9;->Y:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 146
    .line 147
    invoke-virtual {v0}, Lcom/google/android/flexbox/FlexboxLayout;->getFlexDirection()I

    .line 148
    .line 149
    .line 150
    move-result v4

    .line 151
    if-nez v4, :cond_c

    .line 152
    .line 153
    invoke-virtual {v0}, Lcom/google/android/flexbox/FlexboxLayout;->getJustifyContent()I

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    if-ne v0, v3, :cond_c

    .line 158
    .line 159
    move v0, v3

    .line 160
    goto :goto_7

    .line 161
    :cond_c
    move v0, v2

    .line 162
    :goto_7
    iget-object p2, p2, Lq8/o9;->Y:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 163
    .line 164
    invoke-virtual {p2}, Lcom/google/android/flexbox/FlexboxLayout;->getFlexDirection()I

    .line 165
    .line 166
    .line 167
    move-result v4

    .line 168
    if-ne v4, v3, :cond_d

    .line 169
    .line 170
    invoke-virtual {p2}, Lcom/google/android/flexbox/FlexboxLayout;->getJustifyContent()I

    .line 171
    .line 172
    .line 173
    move-result v4

    .line 174
    if-nez v4, :cond_d

    .line 175
    .line 176
    move v4, v3

    .line 177
    goto :goto_8

    .line 178
    :cond_d
    move v4, v2

    .line 179
    :goto_8
    iget-object v5, p0, Lcom/apple/android/music/player/A;->d0:Landroid/util/SparseArray;

    .line 180
    .line 181
    if-eqz v5, :cond_e

    .line 182
    .line 183
    invoke-virtual {v5, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    check-cast p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$a;

    .line 188
    .line 189
    if-eqz p1, :cond_e

    .line 190
    .line 191
    iget-object v1, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$a;->b:Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;

    .line 192
    .line 193
    :cond_e
    sget-object p1, Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;->Person:Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;

    .line 194
    .line 195
    if-eq v1, p1, :cond_f

    .line 196
    .line 197
    move v5, v3

    .line 198
    goto :goto_9

    .line 199
    :cond_f
    move v5, v2

    .line 200
    :goto_9
    if-ne v1, p1, :cond_10

    .line 201
    .line 202
    iget p1, p0, Lcom/apple/android/music/player/A;->e0:I

    .line 203
    .line 204
    if-le p1, v3, :cond_10

    .line 205
    .line 206
    move v2, v3

    .line 207
    :cond_10
    if-nez v0, :cond_11

    .line 208
    .line 209
    if-eqz v4, :cond_13

    .line 210
    .line 211
    :cond_11
    invoke-virtual {p0}, Lcom/apple/android/music/player/A;->g0()Z

    .line 212
    .line 213
    .line 214
    move-result p1

    .line 215
    if-eqz p1, :cond_13

    .line 216
    .line 217
    if-nez v5, :cond_12

    .line 218
    .line 219
    if-eqz v2, :cond_13

    .line 220
    .line 221
    :cond_12
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 222
    .line 223
    .line 224
    move-result p1

    .line 225
    iput p1, p0, Lcom/apple/android/music/player/A;->V:I

    .line 226
    .line 227
    :cond_13
    return-void
.end method

.method public static final U(Lcom/apple/android/music/player/A;Lcom/google/android/flexbox/FlexboxLayout;Z)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    int-to-float p0, p0

    .line 9
    invoke-virtual {p1, p0}, Landroid/view/View;->setPivotY(F)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/google/android/flexbox/FlexboxLayout;->getJustifyContent()I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    const/4 v0, 0x0

    .line 17
    if-nez p0, :cond_1

    .line 18
    .line 19
    if-eqz p2, :cond_0

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    int-to-float v0, p0

    .line 26
    :cond_0
    invoke-virtual {p1, v0}, Landroid/view/View;->setPivotX(F)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    const/4 v1, 0x1

    .line 31
    if-ne p0, v1, :cond_3

    .line 32
    .line 33
    if-eqz p2, :cond_2

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    int-to-float v0, p0

    .line 41
    :goto_0
    invoke-virtual {p1, v0}, Landroid/view/View;->setPivotX(F)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_3
    if-nez p2, :cond_4

    .line 46
    .line 47
    invoke-virtual {p1, v0}, Landroid/view/View;->setPivotX(F)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_4
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    int-to-float p0, p0

    .line 56
    invoke-virtual {p1, p0}, Landroid/view/View;->setPivotX(F)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public static d0(FLcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Landroidx/databinding/ViewDataBinding;Z)F
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/utils/M0;->e:Ljava/util/Set;

    .line 2
    .line 3
    iget-object v0, p3, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->c:Ljava/lang/String;

    .line 4
    .line 5
    sget-object v1, Lcom/apple/android/music/player/A;->j0:Ljava/util/Set;

    .line 6
    .line 7
    invoke-static {v0, v1}, Lcom/apple/android/music/utils/M0$a;->a(Ljava/lang/CharSequence;Ljava/util/Set;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    if-nez p5, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x0

    .line 16
    return p0

    .line 17
    :cond_0
    iget-object p5, p3, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->n:Ljava/util/LinkedHashMap;

    .line 18
    .line 19
    invoke-virtual {p5, p4}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p5

    .line 23
    check-cast p5, Lcom/apple/android/music/utils/t0;

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    const/4 v1, 0x0

    .line 27
    if-eqz p5, :cond_3

    .line 28
    .line 29
    iget-object p5, p5, Lcom/apple/android/music/utils/t0;->a:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast p5, Ljava/lang/Number;

    .line 32
    .line 33
    invoke-virtual {p5}, Ljava/lang/Number;->intValue()I

    .line 34
    .line 35
    .line 36
    move-result p5

    .line 37
    invoke-virtual {p1, p5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iget p2, p2, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->d:I

    .line 42
    .line 43
    if-ne p5, p2, :cond_3

    .line 44
    .line 45
    instance-of p2, p1, Landroid/view/ViewGroup;

    .line 46
    .line 47
    if-eqz p2, :cond_1

    .line 48
    .line 49
    check-cast p1, Landroid/view/ViewGroup;

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    const/4 p1, 0x0

    .line 53
    :goto_0
    if-eqz p1, :cond_2

    .line 54
    .line 55
    invoke-static {p4}, Lcom/apple/android/music/player/A;->w0(Landroidx/databinding/ViewDataBinding;)Lcom/apple/android/music/common/views/CustomTextView;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    invoke-static {p1, p2}, Lcom/apple/android/music/player/A;->r0(Landroid/view/ViewGroup;Lcom/apple/android/music/common/views/CustomTextView;)Z

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    if-nez p1, :cond_2

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_2
    move p1, v0

    .line 67
    goto :goto_2

    .line 68
    :cond_3
    :goto_1
    move p1, v1

    .line 69
    :goto_2
    iget-object p2, p4, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 70
    .line 71
    invoke-virtual {p2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    instance-of p2, p2, Lcom/google/android/flexbox/FlexboxLayout;

    .line 76
    .line 77
    iget p4, p3, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->g:I

    .line 78
    .line 79
    const/4 p5, 0x2

    .line 80
    if-gt p4, p5, :cond_4

    .line 81
    .line 82
    move p4, v0

    .line 83
    goto :goto_3

    .line 84
    :cond_4
    move p4, v1

    .line 85
    :goto_3
    iget-object v2, p3, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->l:Ljava/lang/Integer;

    .line 86
    .line 87
    if-eqz v2, :cond_5

    .line 88
    .line 89
    iget-boolean v2, p3, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->m:Z

    .line 90
    .line 91
    if-nez v2, :cond_5

    .line 92
    .line 93
    move v2, v0

    .line 94
    goto :goto_4

    .line 95
    :cond_5
    move v2, v1

    .line 96
    :goto_4
    iget-object p3, p3, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->c:Ljava/lang/String;

    .line 97
    .line 98
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 99
    .line 100
    .line 101
    move-result p3

    .line 102
    if-gt p3, p5, :cond_6

    .line 103
    .line 104
    goto :goto_5

    .line 105
    :cond_6
    move v0, v1

    .line 106
    :goto_5
    const/high16 p3, 0x3f800000    # 1.0f

    .line 107
    .line 108
    if-eqz p2, :cond_7

    .line 109
    .line 110
    if-eqz v2, :cond_7

    .line 111
    .line 112
    if-eqz p1, :cond_7

    .line 113
    .line 114
    mul-float/2addr p0, p3

    .line 115
    return p0

    .line 116
    :cond_7
    const/high16 p2, 0x3e800000    # 0.25f

    .line 117
    .line 118
    if-eqz v2, :cond_9

    .line 119
    .line 120
    if-eqz v0, :cond_8

    .line 121
    .line 122
    mul-float/2addr p0, p2

    .line 123
    return p0

    .line 124
    :cond_8
    const p1, 0x3df5c28f    # 0.12f

    .line 125
    .line 126
    .line 127
    :goto_6
    mul-float/2addr p0, p1

    .line 128
    return p0

    .line 129
    :cond_9
    if-eqz p1, :cond_a

    .line 130
    .line 131
    mul-float/2addr p0, p3

    .line 132
    return p0

    .line 133
    :cond_a
    if-eqz p4, :cond_b

    .line 134
    .line 135
    const/high16 p1, 0x3f000000    # 0.5f

    .line 136
    .line 137
    goto :goto_6

    .line 138
    :cond_b
    mul-float/2addr p0, p2

    .line 139
    return p0
.end method

.method public static varargs f0(FF[Landroid/view/View;)LN7/b;
    .locals 2

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    array-length v0, p2

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    new-instance v0, LQ2/c;

    .line 8
    .line 9
    invoke-direct {v0, p0}, LQ2/c;-><init>(F)V

    .line 10
    .line 11
    .line 12
    new-instance p0, LQ2/e;

    .line 13
    .line 14
    invoke-direct {p0, p1}, LQ2/e;-><init>(F)V

    .line 15
    .line 16
    .line 17
    const p1, 0x3f6e147b    # 0.93f

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, p1}, LQ2/e;->a(F)V

    .line 21
    .line 22
    .line 23
    const/high16 p1, 0x41c80000    # 25.0f

    .line 24
    .line 25
    invoke-virtual {p0, p1}, LQ2/e;->b(F)V

    .line 26
    .line 27
    .line 28
    new-instance p1, LQ2/d;

    .line 29
    .line 30
    invoke-direct {p1, v0}, LQ2/d;-><init>(LQ2/c;)V

    .line 31
    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    iput v1, p1, LQ2/b;->a:F

    .line 35
    .line 36
    iput-object p0, p1, LQ2/d;->s:LQ2/e;

    .line 37
    .line 38
    new-instance p0, Lcom/apple/android/music/player/q;

    .line 39
    .line 40
    invoke-direct {p0, p2, v0}, Lcom/apple/android/music/player/q;-><init>([Landroid/view/View;LQ2/c;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, p0}, LQ2/b;->b(LQ2/b$j;)V

    .line 44
    .line 45
    .line 46
    new-instance p0, LN7/b;

    .line 47
    .line 48
    const-string p2, "KARAOKE_WORD_LIFT_TAG"

    .line 49
    .line 50
    invoke-direct {p0, p1, p2}, LN7/b;-><init>(LQ2/d;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    return-object p0

    .line 54
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 55
    return-object p0
.end method

.method public static h0(Landroid/util/ArrayMap;Landroid/util/SparseArray;IZ)I
    .locals 1

    .line 1
    if-eqz p0, :cond_3

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/util/ArrayMap;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/lit8 v0, v0, -0x1

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Ljava/util/SortedSet;

    .line 14
    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    if-eqz p3, :cond_2

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-interface {p1}, Ljava/util/Set;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    if-nez p2, :cond_1

    .line 25
    .line 26
    invoke-interface {p1}, Ljava/util/SortedSet;->last()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Ljava/lang/Integer;

    .line 31
    .line 32
    invoke-virtual {p0, p1}, Landroid/util/ArrayMap;->indexOfKey(Ljava/lang/Object;)I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-ltz p1, :cond_3

    .line 37
    .line 38
    invoke-virtual {p0, p1}, Landroid/util/ArrayMap;->valueAt(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    check-cast p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 43
    .line 44
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->c:Ljava/lang/String;

    .line 45
    .line 46
    return p1

    .line 47
    :cond_1
    if-eqz p3, :cond_2

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    return v0

    .line 51
    :cond_3
    :goto_0
    const/4 p0, -0x1

    .line 52
    return p0
.end method

.method public static i0(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Z)Ljava/util/List;
    .locals 1

    .line 1
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 2
    .line 3
    if-eqz p0, :cond_3

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->i:Landroidx/databinding/ViewDataBinding;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->j:Landroidx/databinding/ViewDataBinding;

    .line 11
    .line 12
    :goto_0
    if-eqz p1, :cond_1

    .line 13
    .line 14
    invoke-static {p1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->k:Ljava/util/ArrayList;

    .line 20
    .line 21
    if-nez p0, :cond_2

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_2
    return-object p0

    .line 25
    :cond_3
    :goto_1
    return-object v0
.end method

.method public static l0(Z)[F
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    new-array p0, v0, [F

    .line 5
    .line 6
    fill-array-data p0, :array_0

    .line 7
    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    new-array p0, v0, [F

    .line 11
    .line 12
    fill-array-data p0, :array_1

    .line 13
    .line 14
    .line 15
    return-object p0

    .line 16
    nop

    .line 17
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
    .end array-data

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    :array_1
    .array-data 4
        0x0
        0x0
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public static m0(FFZ)[F
    .locals 8

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x1

    .line 4
    const/4 v3, 0x0

    .line 5
    const/4 v4, 0x4

    .line 6
    const/high16 v5, 0x3f800000    # 1.0f

    .line 7
    .line 8
    const/4 v6, 0x0

    .line 9
    if-nez p2, :cond_4

    .line 10
    .line 11
    sub-float p1, p0, p1

    .line 12
    .line 13
    cmpg-float p2, p1, v6

    .line 14
    .line 15
    if-gez p2, :cond_0

    .line 16
    .line 17
    move p1, v6

    .line 18
    :cond_0
    cmpl-float p2, p1, v5

    .line 19
    .line 20
    if-lez p2, :cond_1

    .line 21
    .line 22
    move p1, v5

    .line 23
    :cond_1
    cmpg-float p2, p0, v6

    .line 24
    .line 25
    if-gez p2, :cond_2

    .line 26
    .line 27
    move p0, v6

    .line 28
    :cond_2
    cmpl-float p2, p0, v5

    .line 29
    .line 30
    if-lez p2, :cond_3

    .line 31
    .line 32
    move p0, v5

    .line 33
    :cond_3
    new-array p2, v4, [F

    .line 34
    .line 35
    aput v6, p2, v3

    .line 36
    .line 37
    aput p1, p2, v2

    .line 38
    .line 39
    aput p0, p2, v1

    .line 40
    .line 41
    aput v5, p2, v0

    .line 42
    .line 43
    return-object p2

    .line 44
    :cond_4
    cmpg-float p2, p0, v6

    .line 45
    .line 46
    if-gez p2, :cond_5

    .line 47
    .line 48
    move p2, v6

    .line 49
    goto :goto_0

    .line 50
    :cond_5
    move p2, p0

    .line 51
    :goto_0
    cmpl-float v7, p2, v5

    .line 52
    .line 53
    if-lez v7, :cond_6

    .line 54
    .line 55
    move p2, v5

    .line 56
    :cond_6
    add-float/2addr p0, p1

    .line 57
    cmpg-float p1, p0, v6

    .line 58
    .line 59
    if-gez p1, :cond_7

    .line 60
    .line 61
    move p0, v6

    .line 62
    :cond_7
    cmpl-float p1, p0, v5

    .line 63
    .line 64
    if-lez p1, :cond_8

    .line 65
    .line 66
    move p0, v5

    .line 67
    :cond_8
    new-array p1, v4, [F

    .line 68
    .line 69
    aput v6, p1, v3

    .line 70
    .line 71
    aput p2, p1, v2

    .line 72
    .line 73
    aput p0, p1, v1

    .line 74
    .line 75
    aput v5, p1, v0

    .line 76
    .line 77
    return-object p1
.end method

.method public static n0(Z)[F
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    new-array p0, v0, [F

    .line 5
    .line 6
    fill-array-data p0, :array_0

    .line 7
    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    new-array p0, v0, [F

    .line 11
    .line 12
    fill-array-data p0, :array_1

    .line 13
    .line 14
    .line 15
    return-object p0

    .line 16
    nop

    .line 17
    :array_0
    .array-data 4
        0x0
        0x0
        0x0
        0x3f800000    # 1.0f
    .end array-data

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    :array_1
    .array-data 4
        0x0
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public static q0()Z
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "transition_animation_scale"

    .line 12
    .line 13
    const/high16 v2, 0x3f800000    # 1.0f

    .line 14
    .line 15
    invoke-static {v0, v1, v2}, Landroid/provider/Settings$Global;->getFloat(Landroid/content/ContentResolver;Ljava/lang/String;F)F

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const-string v3, "window_animation_scale"

    .line 28
    .line 29
    invoke-static {v1, v3, v2}, Landroid/provider/Settings$Global;->getFloat(Landroid/content/ContentResolver;Ljava/lang/String;F)F

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    const/4 v2, 0x0

    .line 34
    cmpg-float v0, v0, v2

    .line 35
    .line 36
    if-nez v0, :cond_0

    .line 37
    .line 38
    cmpg-float v0, v1, v2

    .line 39
    .line 40
    if-nez v0, :cond_0

    .line 41
    .line 42
    const/4 v0, 0x1

    .line 43
    return v0

    .line 44
    :cond_0
    const/4 v0, 0x0

    .line 45
    return v0
.end method

.method public static r0(Landroid/view/ViewGroup;Lcom/apple/android/music/common/views/CustomTextView;)Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_8

    .line 3
    .line 4
    instance-of v1, p0, Landroid/widget/LinearLayout;

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    move-object v1, p0

    .line 10
    check-cast v1, Landroid/widget/LinearLayout;

    .line 11
    .line 12
    invoke-virtual {v1}, Landroid/widget/LinearLayout;->getOrientation()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_2

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    sub-int/2addr v1, v2

    .line 23
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    instance-of v1, p0, Landroid/view/ViewGroup;

    .line 28
    .line 29
    if-nez v1, :cond_0

    .line 30
    .line 31
    if-ne p0, p1, :cond_8

    .line 32
    .line 33
    goto :goto_3

    .line 34
    :cond_0
    check-cast p0, Landroid/view/ViewGroup;

    .line 35
    .line 36
    invoke-static {p0, p1}, Lcom/apple/android/music/player/A;->r0(Landroid/view/ViewGroup;Lcom/apple/android/music/common/views/CustomTextView;)Z

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    return p0

    .line 41
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    :cond_2
    move v1, v0

    .line 45
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-ge v1, v3, :cond_3

    .line 50
    .line 51
    move v3, v2

    .line 52
    goto :goto_1

    .line 53
    :cond_3
    move v3, v0

    .line 54
    :goto_1
    if-eqz v3, :cond_8

    .line 55
    .line 56
    add-int/lit8 v3, v1, 0x1

    .line 57
    .line 58
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    if-eqz v1, :cond_7

    .line 63
    .line 64
    instance-of v4, v1, Landroid/view/ViewGroup;

    .line 65
    .line 66
    if-eqz v4, :cond_4

    .line 67
    .line 68
    check-cast v1, Landroid/view/ViewGroup;

    .line 69
    .line 70
    invoke-static {v1, p1}, Lcom/apple/android/music/player/A;->r0(Landroid/view/ViewGroup;Lcom/apple/android/music/common/views/CustomTextView;)Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    goto :goto_2

    .line 75
    :cond_4
    if-ne v1, p1, :cond_5

    .line 76
    .line 77
    move v1, v2

    .line 78
    goto :goto_2

    .line 79
    :cond_5
    move v1, v0

    .line 80
    :goto_2
    if-eqz v1, :cond_6

    .line 81
    .line 82
    :goto_3
    return v2

    .line 83
    :cond_6
    move v1, v3

    .line 84
    goto :goto_0

    .line 85
    :cond_7
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 86
    .line 87
    invoke-direct {p0}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    .line 88
    .line 89
    .line 90
    throw p0

    .line 91
    :cond_8
    return v0
.end method

.method public static w0(Landroidx/databinding/ViewDataBinding;)Lcom/apple/android/music/common/views/CustomTextView;
    .locals 1

    .line 1
    instance-of v0, p0, Lq8/G9;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lq8/G9;

    .line 6
    .line 7
    iget-object p0, p0, Lq8/G9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 8
    .line 9
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    instance-of v0, p0, Lq8/E9;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    check-cast p0, Lq8/E9;

    .line 18
    .line 19
    iget-object p0, p0, Lq8/E9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 20
    .line 21
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-object p0

    .line 25
    :cond_1
    instance-of v0, p0, Lq8/K9;

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    check-cast p0, Lq8/K9;

    .line 30
    .line 31
    iget-object p0, p0, Lq8/K9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 32
    .line 33
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    return-object p0

    .line 37
    :cond_2
    const-string v0, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordPronunciationBgBinding"

    .line 38
    .line 39
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    check-cast p0, Lq8/I9;

    .line 43
    .line 44
    iget-object p0, p0, Lq8/I9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 45
    .line 46
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    return-object p0
.end method


# virtual methods
.method public final B()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/player/A;->c0:Z

    .line 2
    .line 3
    return p0
.end method

.method public final D()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/player/A;->B:Z

    .line 2
    .line 3
    return p0
.end method

.method public final F(IZ)I
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/player/A;->F:I

    .line 2
    .line 3
    const/4 v0, -0x1

    .line 4
    if-ne p0, v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    if-ge p1, p0, :cond_1

    .line 8
    .line 9
    :goto_0
    return p1

    .line 10
    :cond_1
    if-eqz p2, :cond_2

    .line 11
    .line 12
    add-int/lit8 p1, p1, -0x1

    .line 13
    .line 14
    return p1

    .line 15
    :cond_2
    add-int/lit8 p1, p1, 0x1

    .line 16
    .line 17
    return p1
.end method

.method public final G(Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    instance-of v1, p1, Lcom/apple/android/music/player/A$a;

    .line 3
    .line 4
    if-eqz v1, :cond_6

    .line 5
    .line 6
    move-object v1, p1

    .line 7
    check-cast v1, Lcom/apple/android/music/player/A$a;

    .line 8
    .line 9
    iget-object v2, v1, Lcom/apple/android/music/player/i1$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 10
    .line 11
    instance-of v3, v2, Lq8/m9;

    .line 12
    .line 13
    if-eqz v3, :cond_3

    .line 14
    .line 15
    iget-object v3, p0, Lcom/apple/android/music/player/A;->p:Lcom/apple/android/music/ttml/j;

    .line 16
    .line 17
    if-eqz v3, :cond_3

    .line 18
    .line 19
    check-cast v2, Lq8/m9;

    .line 20
    .line 21
    iget-object p1, v2, Lq8/m9;->X:Landroid/widget/ImageView;

    .line 22
    .line 23
    iget-object v1, v2, Lq8/m9;->Y:Landroid/widget/ImageView;

    .line 24
    .line 25
    iget-object v2, v2, Lq8/m9;->Z:Landroid/widget/ImageView;

    .line 26
    .line 27
    filled-new-array {p1, v1, v2}, [Landroid/widget/ImageView;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {p1}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iget-object v1, p0, Lcom/apple/android/music/player/A;->p:Lcom/apple/android/music/ttml/j;

    .line 36
    .line 37
    const/4 v2, 0x0

    .line 38
    const/4 v3, 0x0

    .line 39
    if-eqz v1, :cond_0

    .line 40
    .line 41
    invoke-virtual {v1, v3}, Lcom/apple/android/music/ttml/j;->a(I)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    if-eqz v1, :cond_0

    .line 46
    .line 47
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    move-object v1, v2

    .line 53
    :goto_0
    if-eqz v1, :cond_1

    .line 54
    .line 55
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlLineText()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    :cond_1
    invoke-static {v2}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_2

    .line 64
    .line 65
    invoke-static {p1}, Ljava/util/Collections;->reverse(Ljava/util/List;)V

    .line 66
    .line 67
    .line 68
    :cond_2
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    :goto_1
    if-ge v3, v1, :cond_6

    .line 73
    .line 74
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    const-string v4, "get(...)"

    .line 79
    .line 80
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    check-cast v2, Landroid/widget/ImageView;

    .line 84
    .line 85
    iget v4, p0, Lcom/apple/android/music/player/A;->I:I

    .line 86
    .line 87
    invoke-static {v4}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    invoke-virtual {v2, v4}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 92
    .line 93
    .line 94
    const/4 v4, 0x0

    .line 95
    invoke-virtual {v2, v4}, Landroid/view/View;->setAlpha(F)V

    .line 96
    .line 97
    .line 98
    sget-object v4, Landroid/view/View;->ALPHA:Landroid/util/Property;

    .line 99
    .line 100
    const/4 v5, 0x2

    .line 101
    new-array v5, v5, [F

    .line 102
    .line 103
    fill-array-data v5, :array_0

    .line 104
    .line 105
    .line 106
    invoke-static {v2, v4, v5}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    new-instance v4, Landroid/view/animation/AccelerateInterpolator;

    .line 111
    .line 112
    invoke-direct {v4}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v2, v4}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 116
    .line 117
    .line 118
    const-wide/16 v4, 0x2ee

    .line 119
    .line 120
    invoke-virtual {v2, v4, v5}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 121
    .line 122
    .line 123
    mul-int/lit8 v4, v3, 0x32

    .line 124
    .line 125
    int-to-long v4, v4

    .line 126
    invoke-virtual {v2, v4, v5}, Landroid/animation/Animator;->setStartDelay(J)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v2}, Landroid/animation/ObjectAnimator;->start()V

    .line 130
    .line 131
    .line 132
    add-int/2addr v3, v0

    .line 133
    goto :goto_1

    .line 134
    :cond_3
    instance-of v3, v2, Lq8/o9;

    .line 135
    .line 136
    if-eqz v3, :cond_6

    .line 137
    .line 138
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$D;->d()I

    .line 139
    .line 140
    .line 141
    move-result p1

    .line 142
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/player/A;->F(IZ)I

    .line 143
    .line 144
    .line 145
    move-result p1

    .line 146
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/A;->p0(I)Z

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    if-nez v0, :cond_4

    .line 151
    .line 152
    invoke-virtual {p0, v1, p1}, Lcom/apple/android/music/player/A;->Z(Lcom/apple/android/music/player/A$a;I)V

    .line 153
    .line 154
    .line 155
    return-void

    .line 156
    :cond_4
    iget-object v0, v1, Lcom/apple/android/music/player/A$a;->B:Landroid/animation/Animator;

    .line 157
    .line 158
    if-eqz v0, :cond_5

    .line 159
    .line 160
    return-void

    .line 161
    :cond_5
    check-cast v2, Lq8/o9;

    .line 162
    .line 163
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 164
    .line 165
    invoke-virtual {v2, v0}, Lq8/o9;->p0(Ljava/lang/Boolean;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {p0, v1, p1}, Lcom/apple/android/music/player/A;->u0(Lcom/apple/android/music/player/A$a;I)V

    .line 169
    .line 170
    .line 171
    :cond_6
    return-void

    .line 172
    nop

    .line 173
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final H(Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 5

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Lcom/apple/android/music/player/A$a;

    .line 7
    .line 8
    if-eqz v0, :cond_3

    .line 9
    .line 10
    move-object v0, p1

    .line 11
    check-cast v0, Lcom/apple/android/music/player/A$a;

    .line 12
    .line 13
    iget-object v1, v0, Lcom/apple/android/music/player/i1$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 14
    .line 15
    instance-of v2, v1, Lq8/o9;

    .line 16
    .line 17
    const/4 v3, 0x1

    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$D;->d()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    invoke-virtual {p0, p1, v3}, Lcom/apple/android/music/player/A;->F(IZ)I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/player/A;->Z(Lcom/apple/android/music/player/A$a;I)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    instance-of p1, v1, Lq8/m9;

    .line 33
    .line 34
    if-eqz p1, :cond_3

    .line 35
    .line 36
    iget-object p1, p0, Lcom/apple/android/music/player/A;->p:Lcom/apple/android/music/ttml/j;

    .line 37
    .line 38
    if-eqz p1, :cond_3

    .line 39
    .line 40
    const/4 v2, 0x0

    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    const/4 v4, 0x0

    .line 44
    invoke-virtual {p1, v4}, Lcom/apple/android/music/ttml/j;->a(I)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    if-eqz p1, :cond_1

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    move-object p1, v2

    .line 56
    :goto_0
    if-eqz p1, :cond_2

    .line 57
    .line 58
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlLineText()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    :cond_2
    invoke-static {v2}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    const/4 v3, 0x5

    .line 71
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    filled-new-array {v2, v3}, [Ljava/lang/Integer;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    invoke-virtual {p0, v3}, Lcom/apple/android/music/player/A;->k0(I)I

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    invoke-static {v2, v3}, Lbi/n;->N([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 96
    .line 97
    .line 98
    check-cast v1, Lq8/m9;

    .line 99
    .line 100
    invoke-virtual {p0, v1, p1, v2}, Lcom/apple/android/music/player/A;->Y(Lq8/m9;ZZ)V

    .line 101
    .line 102
    .line 103
    :cond_3
    return-void
.end method

.method public final I(Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 2

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Lcom/apple/android/music/player/A$a;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    move-object v0, p1

    .line 11
    check-cast v0, Lcom/apple/android/music/player/A$a;

    .line 12
    .line 13
    iget-object v1, v0, Lcom/apple/android/music/player/i1$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 14
    .line 15
    instance-of v1, v1, Lq8/o9;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$D;->d()I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    const/4 v1, 0x1

    .line 24
    invoke-virtual {p0, p1, v1}, Lcom/apple/android/music/player/A;->F(IZ)I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/player/A;->Z(Lcom/apple/android/music/player/A$a;I)V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method

.method public final J()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/A;->L:Landroid/animation/AnimatorSet;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->pause()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/player/A;->N:Landroid/animation/ValueAnimator;

    .line 9
    .line 10
    if-eqz p0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/animation/ValueAnimator;->pause()V

    .line 13
    .line 14
    .line 15
    :cond_1
    return-void
.end method

.method public final K()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/A;->L:Landroid/animation/AnimatorSet;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->pause()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/player/A;->N:Landroid/animation/ValueAnimator;

    .line 9
    .line 10
    if-eqz p0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/animation/ValueAnimator;->pause()V

    .line 13
    .line 14
    .line 15
    :cond_1
    return-void
.end method

.method public final L()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/A;->L:Landroid/animation/AnimatorSet;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->resume()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/player/A;->N:Landroid/animation/ValueAnimator;

    .line 9
    .line 10
    if-eqz p0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/animation/ValueAnimator;->resume()V

    .line 13
    .line 14
    .line 15
    :cond_1
    return-void
.end method

.method public final M(Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 1

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Lcom/apple/android/music/player/A$a;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast p1, Lcom/apple/android/music/player/A$a;

    .line 11
    .line 12
    iget-object p1, p1, Lcom/apple/android/music/player/i1$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 13
    .line 14
    instance-of p1, p1, Lq8/m9;

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/player/A;->w()V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/player/A;->y:Lcom/apple/android/music/player/fragment/K;

    .line 22
    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/K;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 26
    .line 27
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->q0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$w;

    .line 28
    .line 29
    const/4 v0, 0x1

    .line 30
    iput-boolean v0, p1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$w;->h0:Z

    .line 31
    .line 32
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/apple/android/music/player/i1;->B()Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-nez p1, :cond_0

    .line 39
    .line 40
    const/16 p1, -0x1f4

    .line 41
    .line 42
    invoke-static {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->d2(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;I)V

    .line 43
    .line 44
    .line 45
    :cond_0
    return-void
.end method

.method public final N(Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 12

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    instance-of v3, p1, Lcom/apple/android/music/player/A$a;

    .line 5
    .line 6
    if-eqz v3, :cond_15

    .line 7
    .line 8
    check-cast p1, Lcom/apple/android/music/player/A$a;

    .line 9
    .line 10
    iget-object v3, p1, Lcom/apple/android/music/player/i1$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 11
    .line 12
    instance-of v4, v3, Lq8/m9;

    .line 13
    .line 14
    if-eqz v4, :cond_15

    .line 15
    .line 16
    iget-object v4, p0, Lcom/apple/android/music/player/A;->p:Lcom/apple/android/music/ttml/j;

    .line 17
    .line 18
    if-eqz v4, :cond_15

    .line 19
    .line 20
    iget-object v4, p0, Lcom/apple/android/music/player/A;->y:Lcom/apple/android/music/player/fragment/K;

    .line 21
    .line 22
    if-eqz v4, :cond_0

    .line 23
    .line 24
    iget-object v4, v4, Lcom/apple/android/music/player/fragment/K;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 25
    .line 26
    iget-object v5, v4, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 27
    .line 28
    iget-object v5, v5, Lq8/X4;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 29
    .line 30
    invoke-virtual {v5}, Landroidx/recyclerview/widget/RecyclerView;->y0()V

    .line 31
    .line 32
    .line 33
    iget-object v4, v4, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->q0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$w;

    .line 34
    .line 35
    iput-boolean v2, v4, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$w;->h0:Z

    .line 36
    .line 37
    :cond_0
    iget-object v4, p0, Lcom/apple/android/music/player/A;->p:Lcom/apple/android/music/ttml/j;

    .line 38
    .line 39
    const/4 v5, 0x0

    .line 40
    if-eqz v4, :cond_1

    .line 41
    .line 42
    invoke-virtual {v4, v2}, Lcom/apple/android/music/ttml/j;->a(I)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    if-eqz v4, :cond_1

    .line 47
    .line 48
    invoke-virtual {v4}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    move-object v4, v5

    .line 54
    :goto_0
    if-eqz v4, :cond_2

    .line 55
    .line 56
    invoke-virtual {v4}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlLineText()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    goto :goto_1

    .line 61
    :cond_2
    move-object v4, v5

    .line 62
    :goto_1
    invoke-static {v4}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    move-object v6, v3

    .line 67
    check-cast v6, Lq8/m9;

    .line 68
    .line 69
    iget-object v6, v6, Lq8/m9;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 70
    .line 71
    const-string v7, "lyricsInstrumentalRoot"

    .line 72
    .line 73
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v6}, Landroid/view/View;->getHeight()I

    .line 77
    .line 78
    .line 79
    move-result v7

    .line 80
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 81
    .line 82
    .line 83
    move-result-object v8

    .line 84
    instance-of v9, v8, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 85
    .line 86
    if-eqz v9, :cond_3

    .line 87
    .line 88
    check-cast v8, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_3
    move-object v8, v5

    .line 92
    :goto_2
    if-eqz v8, :cond_4

    .line 93
    .line 94
    iget v8, v8, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 95
    .line 96
    goto :goto_3

    .line 97
    :cond_4
    move v8, v2

    .line 98
    :goto_3
    sub-int/2addr v7, v8

    .line 99
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 100
    .line 101
    .line 102
    move-result-object v8

    .line 103
    instance-of v9, v8, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 104
    .line 105
    if-eqz v9, :cond_5

    .line 106
    .line 107
    check-cast v8, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 108
    .line 109
    goto :goto_4

    .line 110
    :cond_5
    move-object v8, v5

    .line 111
    :goto_4
    if-eqz v8, :cond_6

    .line 112
    .line 113
    iget v8, v8, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 114
    .line 115
    goto :goto_5

    .line 116
    :cond_6
    move v8, v2

    .line 117
    :goto_5
    sub-int/2addr v7, v8

    .line 118
    invoke-virtual {v6}, Landroid/view/View;->getPaddingTop()I

    .line 119
    .line 120
    .line 121
    move-result v8

    .line 122
    sub-int/2addr v7, v8

    .line 123
    invoke-virtual {v6}, Landroid/view/View;->getPaddingBottom()I

    .line 124
    .line 125
    .line 126
    move-result v8

    .line 127
    sub-int/2addr v7, v8

    .line 128
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 129
    .line 130
    .line 131
    move-result-object v8

    .line 132
    const/4 v9, 0x5

    .line 133
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 134
    .line 135
    .line 136
    move-result-object v9

    .line 137
    filled-new-array {v8, v9}, [Ljava/lang/Integer;

    .line 138
    .line 139
    .line 140
    move-result-object v8

    .line 141
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$D;->d()I

    .line 142
    .line 143
    .line 144
    move-result p1

    .line 145
    add-int/2addr p1, v1

    .line 146
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/A;->k0(I)I

    .line 147
    .line 148
    .line 149
    move-result p1

    .line 150
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    invoke-static {v8, p1}, Lbi/n;->N([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result p1

    .line 158
    if-nez v4, :cond_c

    .line 159
    .line 160
    if-eqz p1, :cond_9

    .line 161
    .line 162
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    instance-of v4, p1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 167
    .line 168
    if-eqz v4, :cond_7

    .line 169
    .line 170
    check-cast p1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 171
    .line 172
    goto :goto_6

    .line 173
    :cond_7
    move-object p1, v5

    .line 174
    :goto_6
    if-eqz p1, :cond_8

    .line 175
    .line 176
    iget p1, p1, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 177
    .line 178
    goto :goto_7

    .line 179
    :cond_8
    move p1, v2

    .line 180
    :goto_7
    invoke-virtual {v6}, Landroid/view/View;->getPaddingLeft()I

    .line 181
    .line 182
    .line 183
    move-result v4

    .line 184
    :goto_8
    add-int/2addr v4, p1

    .line 185
    goto :goto_10

    .line 186
    :cond_9
    invoke-virtual {v6}, Landroid/view/View;->getWidth()I

    .line 187
    .line 188
    .line 189
    move-result p1

    .line 190
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 191
    .line 192
    .line 193
    move-result-object v4

    .line 194
    instance-of v8, v4, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 195
    .line 196
    if-eqz v8, :cond_a

    .line 197
    .line 198
    check-cast v4, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 199
    .line 200
    goto :goto_9

    .line 201
    :cond_a
    move-object v4, v5

    .line 202
    :goto_9
    if-eqz v4, :cond_b

    .line 203
    .line 204
    iget v4, v4, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 205
    .line 206
    goto :goto_a

    .line 207
    :cond_b
    move v4, v2

    .line 208
    :goto_a
    sub-int/2addr p1, v4

    .line 209
    invoke-virtual {v6}, Landroid/view/View;->getPaddingRight()I

    .line 210
    .line 211
    .line 212
    move-result v4

    .line 213
    :goto_b
    sub-int v4, p1, v4

    .line 214
    .line 215
    goto :goto_10

    .line 216
    :cond_c
    if-eqz p1, :cond_f

    .line 217
    .line 218
    invoke-virtual {v6}, Landroid/view/View;->getWidth()I

    .line 219
    .line 220
    .line 221
    move-result p1

    .line 222
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 223
    .line 224
    .line 225
    move-result-object v4

    .line 226
    instance-of v8, v4, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 227
    .line 228
    if-eqz v8, :cond_d

    .line 229
    .line 230
    check-cast v4, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 231
    .line 232
    goto :goto_c

    .line 233
    :cond_d
    move-object v4, v5

    .line 234
    :goto_c
    if-eqz v4, :cond_e

    .line 235
    .line 236
    iget v4, v4, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 237
    .line 238
    goto :goto_d

    .line 239
    :cond_e
    move v4, v2

    .line 240
    :goto_d
    sub-int/2addr p1, v4

    .line 241
    invoke-virtual {v6}, Landroid/view/View;->getPaddingRight()I

    .line 242
    .line 243
    .line 244
    move-result v4

    .line 245
    goto :goto_b

    .line 246
    :cond_f
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    instance-of v4, p1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 251
    .line 252
    if-eqz v4, :cond_10

    .line 253
    .line 254
    check-cast p1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 255
    .line 256
    goto :goto_e

    .line 257
    :cond_10
    move-object p1, v5

    .line 258
    :goto_e
    if-eqz p1, :cond_11

    .line 259
    .line 260
    iget p1, p1, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 261
    .line 262
    goto :goto_f

    .line 263
    :cond_11
    move p1, v2

    .line 264
    :goto_f
    invoke-virtual {v6}, Landroid/view/View;->getPaddingLeft()I

    .line 265
    .line 266
    .line 267
    move-result v4

    .line 268
    goto :goto_8

    .line 269
    :goto_10
    int-to-float p1, v4

    .line 270
    invoke-virtual {v6, p1}, Landroid/view/View;->setPivotX(F)V

    .line 271
    .line 272
    .line 273
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 274
    .line 275
    .line 276
    move-result-object p1

    .line 277
    instance-of v4, p1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 278
    .line 279
    if-eqz v4, :cond_12

    .line 280
    .line 281
    move-object v5, p1

    .line 282
    check-cast v5, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 283
    .line 284
    :cond_12
    if-eqz v5, :cond_13

    .line 285
    .line 286
    iget p1, v5, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 287
    .line 288
    goto :goto_11

    .line 289
    :cond_13
    move p1, v2

    .line 290
    :goto_11
    invoke-virtual {v6}, Landroid/view/View;->getPaddingTop()I

    .line 291
    .line 292
    .line 293
    move-result v4

    .line 294
    add-int/2addr v4, p1

    .line 295
    int-to-float p1, v4

    .line 296
    int-to-float v4, v7

    .line 297
    const/high16 v5, 0x40000000    # 2.0f

    .line 298
    .line 299
    div-float/2addr v4, v5

    .line 300
    add-float/2addr v4, p1

    .line 301
    invoke-virtual {v6, v4}, Landroid/view/View;->setPivotY(F)V

    .line 302
    .line 303
    .line 304
    sget-object p1, Landroid/view/View;->SCALE_X:Landroid/util/Property;

    .line 305
    .line 306
    invoke-virtual {v6}, Landroid/view/View;->getScaleX()F

    .line 307
    .line 308
    .line 309
    move-result v4

    .line 310
    const v5, 0x3f99999a    # 1.2f

    .line 311
    .line 312
    .line 313
    new-array v7, v0, [F

    .line 314
    .line 315
    aput v4, v7, v2

    .line 316
    .line 317
    aput v5, v7, v1

    .line 318
    .line 319
    invoke-static {p1, v7}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    .line 320
    .line 321
    .line 322
    move-result-object v4

    .line 323
    sget-object v7, Landroid/view/View;->SCALE_Y:Landroid/util/Property;

    .line 324
    .line 325
    invoke-virtual {v6}, Landroid/view/View;->getScaleY()F

    .line 326
    .line 327
    .line 328
    move-result v8

    .line 329
    new-array v0, v0, [F

    .line 330
    .line 331
    aput v8, v0, v2

    .line 332
    .line 333
    aput v5, v0, v1

    .line 334
    .line 335
    invoke-static {v7, v0}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    .line 336
    .line 337
    .line 338
    move-result-object v0

    .line 339
    filled-new-array {v4, v0}, [Landroid/animation/PropertyValuesHolder;

    .line 340
    .line 341
    .line 342
    move-result-object v0

    .line 343
    invoke-static {v6, v0}, Landroid/animation/ObjectAnimator;->ofPropertyValuesHolder(Ljava/lang/Object;[Landroid/animation/PropertyValuesHolder;)Landroid/animation/ObjectAnimator;

    .line 344
    .line 345
    .line 346
    move-result-object v0

    .line 347
    new-instance v4, Landroid/view/animation/PathInterpolator;

    .line 348
    .line 349
    const/high16 v5, 0x3e800000    # 0.25f

    .line 350
    .line 351
    const v8, 0x3dcccccd    # 0.1f

    .line 352
    .line 353
    .line 354
    const/high16 v9, 0x3f800000    # 1.0f

    .line 355
    .line 356
    invoke-direct {v4, v5, v8, v5, v9}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 357
    .line 358
    .line 359
    invoke-virtual {v0, v4}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 360
    .line 361
    .line 362
    const-wide/16 v10, 0x2ee

    .line 363
    .line 364
    invoke-virtual {v0, v10, v11}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 365
    .line 366
    .line 367
    const/high16 v4, 0x3f000000    # 0.5f

    .line 368
    .line 369
    new-array v8, v1, [F

    .line 370
    .line 371
    aput v4, v8, v2

    .line 372
    .line 373
    invoke-static {p1, v8}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    .line 374
    .line 375
    .line 376
    move-result-object p1

    .line 377
    new-array v8, v1, [F

    .line 378
    .line 379
    aput v4, v8, v2

    .line 380
    .line 381
    invoke-static {v7, v8}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    .line 382
    .line 383
    .line 384
    move-result-object v4

    .line 385
    filled-new-array {p1, v4}, [Landroid/animation/PropertyValuesHolder;

    .line 386
    .line 387
    .line 388
    move-result-object p1

    .line 389
    invoke-static {v6, p1}, Landroid/animation/ObjectAnimator;->ofPropertyValuesHolder(Ljava/lang/Object;[Landroid/animation/PropertyValuesHolder;)Landroid/animation/ObjectAnimator;

    .line 390
    .line 391
    .line 392
    move-result-object p1

    .line 393
    new-instance v4, Landroid/view/animation/PathInterpolator;

    .line 394
    .line 395
    const/4 v7, 0x0

    .line 396
    const v8, 0x3e4ccccd    # 0.2f

    .line 397
    .line 398
    .line 399
    invoke-direct {v4, v5, v7, v9, v8}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 400
    .line 401
    .line 402
    invoke-virtual {p1, v4}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 403
    .line 404
    .line 405
    const-wide/16 v10, 0xfa

    .line 406
    .line 407
    invoke-virtual {p1, v10, v11}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 408
    .line 409
    .line 410
    sget-object v4, Landroid/view/View;->ALPHA:Landroid/util/Property;

    .line 411
    .line 412
    new-array v1, v1, [F

    .line 413
    .line 414
    aput v7, v1, v2

    .line 415
    .line 416
    invoke-static {v6, v4, v1}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 417
    .line 418
    .line 419
    move-result-object v1

    .line 420
    new-instance v2, Landroid/view/animation/PathInterpolator;

    .line 421
    .line 422
    invoke-direct {v2, v5, v7, v9, v8}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 423
    .line 424
    .line 425
    invoke-virtual {v1, v2}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 426
    .line 427
    .line 428
    invoke-virtual {v1, v10, v11}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 429
    .line 430
    .line 431
    new-instance v2, Landroid/animation/AnimatorSet;

    .line 432
    .line 433
    invoke-direct {v2}, Landroid/animation/AnimatorSet;-><init>()V

    .line 434
    .line 435
    .line 436
    invoke-virtual {v2, p1}, Landroid/animation/AnimatorSet;->play(Landroid/animation/Animator;)Landroid/animation/AnimatorSet$Builder;

    .line 437
    .line 438
    .line 439
    move-result-object p1

    .line 440
    invoke-virtual {p1, v1}, Landroid/animation/AnimatorSet$Builder;->with(Landroid/animation/Animator;)Landroid/animation/AnimatorSet$Builder;

    .line 441
    .line 442
    .line 443
    move-result-object p1

    .line 444
    invoke-virtual {p1, v0}, Landroid/animation/AnimatorSet$Builder;->after(Landroid/animation/Animator;)Landroid/animation/AnimatorSet$Builder;

    .line 445
    .line 446
    .line 447
    move-result-object p1

    .line 448
    iget-object v0, p0, Lcom/apple/android/music/player/A;->M:Landroid/animation/ValueAnimator;

    .line 449
    .line 450
    if-eqz v0, :cond_14

    .line 451
    .line 452
    invoke-virtual {p1, v0}, Landroid/animation/AnimatorSet$Builder;->after(Landroid/animation/Animator;)Landroid/animation/AnimatorSet$Builder;

    .line 453
    .line 454
    .line 455
    :cond_14
    new-instance p1, Lcom/apple/android/music/player/A$s;

    .line 456
    .line 457
    invoke-direct {p1, v6, v3, p0}, Lcom/apple/android/music/player/A$s;-><init>(Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/databinding/ViewDataBinding;Lcom/apple/android/music/player/A;)V

    .line 458
    .line 459
    .line 460
    invoke-virtual {v2, p1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 461
    .line 462
    .line 463
    invoke-virtual {v2}, Landroid/animation/AnimatorSet;->start()V

    .line 464
    .line 465
    .line 466
    :cond_15
    return-void
.end method

.method public final O()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/player/A;->v:Z

    .line 3
    .line 4
    return-void
.end method

.method public final varargs P(Ljava/util/List;I[Landroid/util/Pair;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    const-string v4, "inLineIds"

    .line 10
    .line 11
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    instance-of v4, v1, Ljava/util/TreeSet;

    .line 15
    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    check-cast v1, Ljava/util/TreeSet;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance v4, Ljava/util/TreeSet;

    .line 22
    .line 23
    invoke-direct {v4, v1}, Ljava/util/TreeSet;-><init>(Ljava/util/Collection;)V

    .line 24
    .line 25
    .line 26
    move-object v1, v4

    .line 27
    :goto_0
    iget-object v4, v0, Lcom/apple/android/music/player/A;->r:Ljava/util/TreeSet;

    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/util/TreeSet;->size()I

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    const/4 v6, 0x1

    .line 34
    const-string v7, "next(...)"

    .line 35
    .line 36
    const-string v8, "iterator(...)"

    .line 37
    .line 38
    const/4 v9, 0x0

    .line 39
    if-lt v5, v6, :cond_4

    .line 40
    .line 41
    invoke-virtual {v4}, Ljava/util/TreeSet;->isEmpty()Z

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    if-nez v5, :cond_4

    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/util/TreeSet;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    invoke-static {v5, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 55
    .line 56
    .line 57
    move-result v10

    .line 58
    if-eqz v10, :cond_3

    .line 59
    .line 60
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v10

    .line 64
    invoke-static {v10, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    check-cast v10, Ljava/lang/Number;

    .line 68
    .line 69
    invoke-virtual {v10}, Ljava/lang/Number;->intValue()I

    .line 70
    .line 71
    .line 72
    move-result v10

    .line 73
    iget-object v11, v0, Lcom/apple/android/music/player/A;->u:Ljava/lang/Integer;

    .line 74
    .line 75
    if-nez v11, :cond_1

    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_1
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 79
    .line 80
    .line 81
    move-result v11

    .line 82
    if-eq v10, v11, :cond_2

    .line 83
    .line 84
    :goto_2
    if-lez v10, :cond_2

    .line 85
    .line 86
    iget-boolean v11, v0, Lcom/apple/android/music/player/A;->v:Z

    .line 87
    .line 88
    if-nez v11, :cond_2

    .line 89
    .line 90
    invoke-virtual {v4}, Ljava/util/TreeSet;->first()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v11

    .line 94
    check-cast v11, Ljava/lang/Number;

    .line 95
    .line 96
    invoke-virtual {v11}, Ljava/lang/Number;->intValue()I

    .line 97
    .line 98
    .line 99
    move-result v11

    .line 100
    if-ge v10, v11, :cond_2

    .line 101
    .line 102
    invoke-interface {v5}, Ljava/util/Iterator;->remove()V

    .line 103
    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_2
    iget-boolean v5, v0, Lcom/apple/android/music/player/A;->v:Z

    .line 107
    .line 108
    if-eqz v5, :cond_3

    .line 109
    .line 110
    iput-boolean v9, v0, Lcom/apple/android/music/player/A;->v:Z

    .line 111
    .line 112
    :cond_3
    invoke-virtual {v1}, Ljava/util/TreeSet;->isEmpty()Z

    .line 113
    .line 114
    .line 115
    move-result v5

    .line 116
    if-eqz v5, :cond_4

    .line 117
    .line 118
    goto/16 :goto_12

    .line 119
    .line 120
    :cond_4
    iget-object v5, v0, Lcom/apple/android/music/player/A;->q:Ljava/util/LinkedHashSet;

    .line 121
    .line 122
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 123
    .line 124
    .line 125
    move-result v10

    .line 126
    iget-object v11, v0, Lcom/apple/android/music/player/A;->w:Landroid/util/SparseArray;

    .line 127
    .line 128
    if-nez v10, :cond_d

    .line 129
    .line 130
    invoke-virtual {v1}, Ljava/util/TreeSet;->size()I

    .line 131
    .line 132
    .line 133
    move-result v10

    .line 134
    const/4 v13, 0x2

    .line 135
    if-lt v10, v13, :cond_d

    .line 136
    .line 137
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 138
    .line 139
    .line 140
    move-result-object v10

    .line 141
    :cond_5
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 142
    .line 143
    .line 144
    move-result v13

    .line 145
    if-eqz v13, :cond_6

    .line 146
    .line 147
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v13

    .line 151
    move-object v14, v13

    .line 152
    check-cast v14, Ljava/lang/Number;

    .line 153
    .line 154
    invoke-virtual {v14}, Ljava/lang/Number;->intValue()I

    .line 155
    .line 156
    .line 157
    move-result v14

    .line 158
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 159
    .line 160
    .line 161
    move-result-object v14

    .line 162
    invoke-interface {v5, v14}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result v14

    .line 166
    if-eqz v14, :cond_5

    .line 167
    .line 168
    goto :goto_3

    .line 169
    :cond_6
    const/4 v13, 0x0

    .line 170
    :goto_3
    if-eqz v13, :cond_d

    .line 171
    .line 172
    invoke-virtual {v1}, Ljava/util/TreeSet;->last()Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v10

    .line 176
    check-cast v10, Ljava/lang/Integer;

    .line 177
    .line 178
    invoke-virtual {v1, v10}, Ljava/util/TreeSet;->lower(Ljava/lang/Object;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v13

    .line 182
    check-cast v13, Ljava/lang/Integer;

    .line 183
    .line 184
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 185
    .line 186
    .line 187
    move-result v14

    .line 188
    invoke-static {v13}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 192
    .line 193
    .line 194
    move-result v15

    .line 195
    sub-int/2addr v14, v15

    .line 196
    if-ne v14, v6, :cond_7

    .line 197
    .line 198
    move v14, v6

    .line 199
    goto :goto_4

    .line 200
    :cond_7
    move v14, v9

    .line 201
    :goto_4
    invoke-virtual {v0}, Lcom/apple/android/music/player/A;->g0()Z

    .line 202
    .line 203
    .line 204
    move-result v15

    .line 205
    if-eqz v15, :cond_8

    .line 206
    .line 207
    iget v15, v0, Lcom/apple/android/music/player/A;->e0:I

    .line 208
    .line 209
    :cond_8
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 210
    .line 211
    .line 212
    move-result v15

    .line 213
    invoke-virtual {v11, v15}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v15

    .line 217
    check-cast v15, Ljava/util/Collection;

    .line 218
    .line 219
    if-eqz v15, :cond_a

    .line 220
    .line 221
    invoke-interface {v15}, Ljava/util/Collection;->isEmpty()Z

    .line 222
    .line 223
    .line 224
    move-result v15

    .line 225
    if-eqz v15, :cond_9

    .line 226
    .line 227
    goto :goto_5

    .line 228
    :cond_9
    move v15, v9

    .line 229
    goto :goto_6

    .line 230
    :cond_a
    :goto_5
    move v15, v6

    .line 231
    :goto_6
    invoke-virtual {v1}, Ljava/util/TreeSet;->clear()V

    .line 232
    .line 233
    .line 234
    if-eqz v14, :cond_c

    .line 235
    .line 236
    if-nez v15, :cond_b

    .line 237
    .line 238
    invoke-interface {v5, v13}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-result v14

    .line 242
    if-eqz v14, :cond_b

    .line 243
    .line 244
    invoke-interface {v5, v10}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 245
    .line 246
    .line 247
    move-result v5

    .line 248
    if-nez v5, :cond_c

    .line 249
    .line 250
    :cond_b
    invoke-virtual {v1, v13}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    :cond_c
    invoke-virtual {v1, v10}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    :cond_d
    invoke-virtual {v1}, Ljava/util/TreeSet;->isEmpty()Z

    .line 257
    .line 258
    .line 259
    move-result v5

    .line 260
    if-nez v5, :cond_e

    .line 261
    .line 262
    invoke-static {v4, v1}, Lcom/apple/android/music/player/i1;->E(Ljava/util/TreeSet;Ljava/util/Collection;)Z

    .line 263
    .line 264
    .line 265
    move-result v5

    .line 266
    if-eqz v5, :cond_e

    .line 267
    .line 268
    goto/16 :goto_12

    .line 269
    .line 270
    :cond_e
    array-length v5, v3

    .line 271
    if-nez v5, :cond_f

    .line 272
    .line 273
    const/4 v5, 0x0

    .line 274
    goto :goto_8

    .line 275
    :cond_f
    new-instance v5, Ljava/util/LinkedHashMap;

    .line 276
    .line 277
    invoke-direct {v5}, Ljava/util/LinkedHashMap;-><init>()V

    .line 278
    .line 279
    .line 280
    array-length v10, v3

    .line 281
    move v13, v9

    .line 282
    :goto_7
    if-ge v13, v10, :cond_11

    .line 283
    .line 284
    aget-object v14, v3, v13

    .line 285
    .line 286
    if-eqz v14, :cond_10

    .line 287
    .line 288
    iget-object v15, v14, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 289
    .line 290
    iget-object v14, v14, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 291
    .line 292
    invoke-interface {v5, v15, v14}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    :cond_10
    add-int/lit8 v13, v13, 0x1

    .line 296
    .line 297
    goto :goto_7

    .line 298
    :cond_11
    :goto_8
    invoke-virtual {v1}, Ljava/util/TreeSet;->isEmpty()Z

    .line 299
    .line 300
    .line 301
    move-result v3

    .line 302
    const/4 v10, -0x1

    .line 303
    if-eqz v3, :cond_17

    .line 304
    .line 305
    const/16 v3, 0x1b58

    .line 306
    .line 307
    if-lt v2, v3, :cond_17

    .line 308
    .line 309
    add-int/lit16 v2, v2, -0x320

    .line 310
    .line 311
    iput v2, v0, Lcom/apple/android/music/player/A;->E:I

    .line 312
    .line 313
    iget v2, v0, Lcom/apple/android/music/player/A;->F:I

    .line 314
    .line 315
    iput v10, v0, Lcom/apple/android/music/player/A;->F:I

    .line 316
    .line 317
    if-eqz v5, :cond_13

    .line 318
    .line 319
    sget-object v3, Lcom/apple/android/music/player/i1$a;->PLAYBACK_POSITION:Lcom/apple/android/music/player/i1$a;

    .line 320
    .line 321
    invoke-interface {v5, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 322
    .line 323
    .line 324
    move-result v13

    .line 325
    if-eqz v13, :cond_13

    .line 326
    .line 327
    invoke-interface {v5, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v13

    .line 331
    instance-of v13, v13, Ljava/lang/Long;

    .line 332
    .line 333
    if-eqz v13, :cond_13

    .line 334
    .line 335
    iget-object v13, v0, Lcom/apple/android/music/player/A;->p:Lcom/apple/android/music/ttml/j;

    .line 336
    .line 337
    if-eqz v13, :cond_13

    .line 338
    .line 339
    invoke-interface {v5, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object v3

    .line 343
    const-string v14, "null cannot be cast to non-null type kotlin.Long"

    .line 344
    .line 345
    invoke-static {v3, v14}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 346
    .line 347
    .line 348
    check-cast v3, Ljava/lang/Long;

    .line 349
    .line 350
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 351
    .line 352
    .line 353
    move-result-wide v14

    .line 354
    invoke-virtual {v13}, Lcom/apple/android/music/ttml/j;->b()I

    .line 355
    .line 356
    .line 357
    move-result v3

    .line 358
    :goto_9
    if-ge v9, v3, :cond_13

    .line 359
    .line 360
    invoke-virtual {v13, v9}, Lcom/apple/android/music/ttml/j;->a(I)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 361
    .line 362
    .line 363
    move-result-object v16

    .line 364
    invoke-virtual/range {v16 .. v16}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 365
    .line 366
    .line 367
    move-result-object v16

    .line 368
    invoke-virtual/range {v16 .. v16}, Lcom/apple/android/music/ttml/javanative/model/LyricsTiming;->getBegin()I

    .line 369
    .line 370
    .line 371
    move-result v6

    .line 372
    move-object/from16 p2, v13

    .line 373
    .line 374
    int-to-long v12, v6

    .line 375
    cmp-long v6, v14, v12

    .line 376
    .line 377
    if-gez v6, :cond_12

    .line 378
    .line 379
    iput v9, v0, Lcom/apple/android/music/player/A;->F:I

    .line 380
    .line 381
    invoke-virtual/range {v16 .. v16}, Lcom/apple/android/music/ttml/javanative/model/LyricsTiming;->getBegin()I

    .line 382
    .line 383
    .line 384
    goto :goto_a

    .line 385
    :cond_12
    add-int/lit8 v9, v9, 0x1

    .line 386
    .line 387
    move-object/from16 v13, p2

    .line 388
    .line 389
    const/4 v6, 0x1

    .line 390
    goto :goto_9

    .line 391
    :cond_13
    :goto_a
    iget v3, v0, Lcom/apple/android/music/player/A;->F:I

    .line 392
    .line 393
    if-eq v3, v10, :cond_16

    .line 394
    .line 395
    if-eq v3, v2, :cond_15

    .line 396
    .line 397
    if-eq v2, v10, :cond_14

    .line 398
    .line 399
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView$f;->j(I)V

    .line 400
    .line 401
    .line 402
    :cond_14
    const/4 v2, 0x0

    .line 403
    iput-object v2, v0, Lcom/apple/android/music/player/A;->N:Landroid/animation/ValueAnimator;

    .line 404
    .line 405
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 406
    .line 407
    .line 408
    move-result-wide v2

    .line 409
    iput-wide v2, v0, Lcom/apple/android/music/player/A;->G:J

    .line 410
    .line 411
    iget v2, v0, Lcom/apple/android/music/player/A;->F:I

    .line 412
    .line 413
    iget-object v3, v0, Landroidx/recyclerview/widget/RecyclerView$f;->a:Landroidx/recyclerview/widget/RecyclerView$g;

    .line 414
    .line 415
    const/4 v6, 0x1

    .line 416
    invoke-virtual {v3, v2, v6}, Landroidx/recyclerview/widget/RecyclerView$g;->e(II)V

    .line 417
    .line 418
    .line 419
    iget-object v2, v0, Lcom/apple/android/music/player/A;->y:Lcom/apple/android/music/player/fragment/K;

    .line 420
    .line 421
    if-eqz v2, :cond_19

    .line 422
    .line 423
    iget v3, v0, Lcom/apple/android/music/player/A;->F:I

    .line 424
    .line 425
    invoke-virtual {v2, v3, v3}, Lcom/apple/android/music/player/fragment/K;->b(II)V

    .line 426
    .line 427
    .line 428
    goto :goto_b

    .line 429
    :cond_15
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 430
    .line 431
    .line 432
    move-result-wide v1

    .line 433
    iget-wide v3, v0, Lcom/apple/android/music/player/A;->G:J

    .line 434
    .line 435
    sub-long/2addr v1, v3

    .line 436
    const-wide/16 v3, 0xfa0

    .line 437
    .line 438
    cmp-long v1, v1, v3

    .line 439
    .line 440
    if-ltz v1, :cond_28

    .line 441
    .line 442
    const/4 v3, 0x0

    .line 443
    iput-object v3, v0, Lcom/apple/android/music/player/A;->N:Landroid/animation/ValueAnimator;

    .line 444
    .line 445
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 446
    .line 447
    .line 448
    move-result-wide v1

    .line 449
    iput-wide v1, v0, Lcom/apple/android/music/player/A;->G:J

    .line 450
    .line 451
    iget v1, v0, Lcom/apple/android/music/player/A;->F:I

    .line 452
    .line 453
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView$f;->h(I)V

    .line 454
    .line 455
    .line 456
    return-void

    .line 457
    :cond_16
    const/4 v3, 0x0

    .line 458
    if-eq v2, v10, :cond_19

    .line 459
    .line 460
    iput-object v3, v0, Lcom/apple/android/music/player/A;->N:Landroid/animation/ValueAnimator;

    .line 461
    .line 462
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView$f;->h(I)V

    .line 463
    .line 464
    .line 465
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView$f;->j(I)V

    .line 466
    .line 467
    .line 468
    goto :goto_b

    .line 469
    :cond_17
    iget v2, v0, Lcom/apple/android/music/player/A;->F:I

    .line 470
    .line 471
    if-eq v2, v10, :cond_19

    .line 472
    .line 473
    if-eqz v5, :cond_18

    .line 474
    .line 475
    sget-object v2, Lcom/apple/android/music/player/i1$a;->PAUSE_REQUESTED:Lcom/apple/android/music/player/i1$a;

    .line 476
    .line 477
    invoke-interface {v5, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 478
    .line 479
    .line 480
    move-result v2

    .line 481
    if-eqz v2, :cond_18

    .line 482
    .line 483
    goto :goto_b

    .line 484
    :cond_18
    const/4 v2, 0x0

    .line 485
    iput-object v2, v0, Lcom/apple/android/music/player/A;->N:Landroid/animation/ValueAnimator;

    .line 486
    .line 487
    iget v2, v0, Lcom/apple/android/music/player/A;->F:I

    .line 488
    .line 489
    iput v10, v0, Lcom/apple/android/music/player/A;->F:I

    .line 490
    .line 491
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView$f;->h(I)V

    .line 492
    .line 493
    .line 494
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView$f;->j(I)V

    .line 495
    .line 496
    .line 497
    :cond_19
    :goto_b
    if-eqz v5, :cond_1a

    .line 498
    .line 499
    sget-object v2, Lcom/apple/android/music/player/i1$a;->PAUSE_REQUESTED:Lcom/apple/android/music/player/i1$a;

    .line 500
    .line 501
    invoke-interface {v5, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 502
    .line 503
    .line 504
    move-result v2

    .line 505
    if-eqz v2, :cond_1a

    .line 506
    .line 507
    goto/16 :goto_12

    .line 508
    .line 509
    :cond_1a
    iget-object v2, v0, Lcom/apple/android/music/player/A;->s:Ljava/util/TreeSet;

    .line 510
    .line 511
    invoke-virtual {v2}, Ljava/util/TreeSet;->clear()V

    .line 512
    .line 513
    .line 514
    invoke-virtual {v2, v4}, Ljava/util/TreeSet;->addAll(Ljava/util/Collection;)Z

    .line 515
    .line 516
    .line 517
    invoke-virtual {v4}, Ljava/util/TreeSet;->clear()V

    .line 518
    .line 519
    .line 520
    invoke-virtual {v4, v1}, Ljava/util/TreeSet;->addAll(Ljava/util/Collection;)Z

    .line 521
    .line 522
    .line 523
    iget-object v3, v0, Lcom/apple/android/music/player/A;->u:Ljava/lang/Integer;

    .line 524
    .line 525
    if-eqz v3, :cond_1b

    .line 526
    .line 527
    invoke-static {v1, v3}, Lbi/v;->T(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 528
    .line 529
    .line 530
    move-result v1

    .line 531
    if-nez v1, :cond_1b

    .line 532
    .line 533
    const/4 v3, 0x0

    .line 534
    iput-object v3, v0, Lcom/apple/android/music/player/A;->u:Ljava/lang/Integer;

    .line 535
    .line 536
    iget-object v1, v0, Lcom/apple/android/music/player/A;->t:Ljava/util/LinkedHashSet;

    .line 537
    .line 538
    invoke-interface {v1}, Ljava/util/Set;->clear()V

    .line 539
    .line 540
    .line 541
    goto :goto_c

    .line 542
    :cond_1b
    const/4 v3, 0x0

    .line 543
    :goto_c
    iget-object v1, v0, Lcom/apple/android/music/player/A;->x:Landroid/util/SparseArray;

    .line 544
    .line 545
    if-eqz v5, :cond_1c

    .line 546
    .line 547
    sget-object v6, Lcom/apple/android/music/player/i1$a;->PAUSE_REQUESTED:Lcom/apple/android/music/player/i1$a;

    .line 548
    .line 549
    invoke-interface {v5, v6}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 550
    .line 551
    .line 552
    move-result v6

    .line 553
    if-nez v6, :cond_1d

    .line 554
    .line 555
    :cond_1c
    invoke-virtual {v11}, Landroid/util/SparseArray;->clear()V

    .line 556
    .line 557
    .line 558
    invoke-virtual {v1}, Landroid/util/SparseArray;->clear()V

    .line 559
    .line 560
    .line 561
    :cond_1d
    if-eqz v5, :cond_21

    .line 562
    .line 563
    sget-object v6, Lcom/apple/android/music/player/i1$a;->WORD_HIGHLIGHT_IDS:Lcom/apple/android/music/player/i1$a;

    .line 564
    .line 565
    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 566
    .line 567
    .line 568
    move-result-object v6

    .line 569
    instance-of v9, v6, Landroid/util/SparseArray;

    .line 570
    .line 571
    if-eqz v9, :cond_1e

    .line 572
    .line 573
    check-cast v6, Landroid/util/SparseArray;

    .line 574
    .line 575
    goto :goto_d

    .line 576
    :cond_1e
    move-object v6, v3

    .line 577
    :goto_d
    if-eqz v6, :cond_1f

    .line 578
    .line 579
    invoke-static {v11, v6}, LE1/M;->r(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    .line 580
    .line 581
    .line 582
    :cond_1f
    sget-object v6, Lcom/apple/android/music/player/i1$a;->BG_WORD_HIGHLIGHT_IDS:Lcom/apple/android/music/player/i1$a;

    .line 583
    .line 584
    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 585
    .line 586
    .line 587
    move-result-object v5

    .line 588
    instance-of v6, v5, Landroid/util/SparseArray;

    .line 589
    .line 590
    if-eqz v6, :cond_20

    .line 591
    .line 592
    move-object v12, v5

    .line 593
    check-cast v12, Landroid/util/SparseArray;

    .line 594
    .line 595
    goto :goto_e

    .line 596
    :cond_20
    move-object v12, v3

    .line 597
    :goto_e
    if-eqz v12, :cond_21

    .line 598
    .line 599
    invoke-static {v1, v12}, LE1/M;->r(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    .line 600
    .line 601
    .line 602
    :cond_21
    iget-object v1, v0, Lcom/apple/android/music/player/A;->y:Lcom/apple/android/music/player/fragment/K;

    .line 603
    .line 604
    if-eqz v1, :cond_28

    .line 605
    .line 606
    invoke-virtual {v4}, Ljava/util/TreeSet;->isEmpty()Z

    .line 607
    .line 608
    .line 609
    move-result v1

    .line 610
    if-nez v1, :cond_26

    .line 611
    .line 612
    new-instance v1, Ljava/util/TreeSet;

    .line 613
    .line 614
    invoke-direct {v1, v2}, Ljava/util/TreeSet;-><init>(Ljava/util/SortedSet;)V

    .line 615
    .line 616
    .line 617
    invoke-virtual {v1, v4}, Ljava/util/TreeSet;->addAll(Ljava/util/Collection;)Z

    .line 618
    .line 619
    .line 620
    invoke-static {v2, v4}, Lbi/v;->f0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/Set;

    .line 621
    .line 622
    .line 623
    move-result-object v3

    .line 624
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 625
    .line 626
    .line 627
    move-result v5

    .line 628
    const-string v6, "last(...)"

    .line 629
    .line 630
    if-nez v5, :cond_23

    .line 631
    .line 632
    invoke-virtual {v4}, Ljava/util/TreeSet;->last()Ljava/lang/Object;

    .line 633
    .line 634
    .line 635
    move-result-object v5

    .line 636
    check-cast v5, Ljava/lang/Number;

    .line 637
    .line 638
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 639
    .line 640
    .line 641
    move-result v5

    .line 642
    invoke-virtual {v2}, Ljava/util/TreeSet;->last()Ljava/lang/Object;

    .line 643
    .line 644
    .line 645
    move-result-object v7

    .line 646
    check-cast v7, Ljava/lang/Number;

    .line 647
    .line 648
    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    .line 649
    .line 650
    .line 651
    move-result v7

    .line 652
    if-le v5, v7, :cond_23

    .line 653
    .line 654
    invoke-static {v4}, Lcom/apple/android/music/player/i1;->A(Ljava/util/TreeSet;)Z

    .line 655
    .line 656
    .line 657
    move-result v5

    .line 658
    if-nez v5, :cond_23

    .line 659
    .line 660
    iget-object v2, v0, Lcom/apple/android/music/player/A;->y:Lcom/apple/android/music/player/fragment/K;

    .line 661
    .line 662
    if-eqz v2, :cond_22

    .line 663
    .line 664
    invoke-virtual {v4}, Ljava/util/TreeSet;->last()Ljava/lang/Object;

    .line 665
    .line 666
    .line 667
    move-result-object v5

    .line 668
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 669
    .line 670
    .line 671
    check-cast v5, Ljava/lang/Number;

    .line 672
    .line 673
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 674
    .line 675
    .line 676
    move-result v5

    .line 677
    invoke-virtual {v4}, Ljava/util/TreeSet;->last()Ljava/lang/Object;

    .line 678
    .line 679
    .line 680
    move-result-object v4

    .line 681
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 682
    .line 683
    .line 684
    check-cast v4, Ljava/lang/Number;

    .line 685
    .line 686
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 687
    .line 688
    .line 689
    move-result v4

    .line 690
    invoke-virtual {v2, v5, v4}, Lcom/apple/android/music/player/fragment/K;->b(II)V

    .line 691
    .line 692
    .line 693
    :cond_22
    invoke-virtual {v1, v3}, Ljava/util/AbstractCollection;->removeAll(Ljava/util/Collection;)Z

    .line 694
    .line 695
    .line 696
    goto :goto_f

    .line 697
    :cond_23
    invoke-static {v2, v4}, Lcom/apple/android/music/player/i1;->E(Ljava/util/TreeSet;Ljava/util/Collection;)Z

    .line 698
    .line 699
    .line 700
    move-result v2

    .line 701
    if-nez v2, :cond_25

    .line 702
    .line 703
    iget-object v2, v0, Lcom/apple/android/music/player/A;->y:Lcom/apple/android/music/player/fragment/K;

    .line 704
    .line 705
    if-eqz v2, :cond_24

    .line 706
    .line 707
    invoke-virtual {v4}, Ljava/util/TreeSet;->first()Ljava/lang/Object;

    .line 708
    .line 709
    .line 710
    move-result-object v5

    .line 711
    const-string v7, "first(...)"

    .line 712
    .line 713
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 714
    .line 715
    .line 716
    check-cast v5, Ljava/lang/Number;

    .line 717
    .line 718
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 719
    .line 720
    .line 721
    move-result v5

    .line 722
    invoke-virtual {v4}, Ljava/util/TreeSet;->last()Ljava/lang/Object;

    .line 723
    .line 724
    .line 725
    move-result-object v4

    .line 726
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 727
    .line 728
    .line 729
    check-cast v4, Ljava/lang/Number;

    .line 730
    .line 731
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 732
    .line 733
    .line 734
    move-result v4

    .line 735
    invoke-virtual {v2, v5, v4}, Lcom/apple/android/music/player/fragment/K;->b(II)V

    .line 736
    .line 737
    .line 738
    :cond_24
    invoke-virtual {v1, v3}, Ljava/util/AbstractCollection;->removeAll(Ljava/util/Collection;)Z

    .line 739
    .line 740
    .line 741
    goto :goto_f

    .line 742
    :cond_25
    invoke-virtual {v1, v4}, Ljava/util/AbstractCollection;->removeAll(Ljava/util/Collection;)Z

    .line 743
    .line 744
    .line 745
    :goto_f
    invoke-virtual {v1}, Ljava/util/TreeSet;->iterator()Ljava/util/Iterator;

    .line 746
    .line 747
    .line 748
    move-result-object v1

    .line 749
    invoke-static {v1, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 750
    .line 751
    .line 752
    :goto_10
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 753
    .line 754
    .line 755
    move-result v2

    .line 756
    if-eqz v2, :cond_28

    .line 757
    .line 758
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 759
    .line 760
    .line 761
    move-result-object v2

    .line 762
    check-cast v2, Ljava/lang/Integer;

    .line 763
    .line 764
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 765
    .line 766
    .line 767
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 768
    .line 769
    .line 770
    move-result v2

    .line 771
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView$f;->h(I)V

    .line 772
    .line 773
    .line 774
    goto :goto_10

    .line 775
    :cond_26
    invoke-virtual {v2}, Ljava/util/TreeSet;->isEmpty()Z

    .line 776
    .line 777
    .line 778
    move-result v1

    .line 779
    if-nez v1, :cond_27

    .line 780
    .line 781
    invoke-virtual {v2}, Ljava/util/TreeSet;->iterator()Ljava/util/Iterator;

    .line 782
    .line 783
    .line 784
    move-result-object v1

    .line 785
    invoke-static {v1, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 786
    .line 787
    .line 788
    :goto_11
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 789
    .line 790
    .line 791
    move-result v2

    .line 792
    if-eqz v2, :cond_27

    .line 793
    .line 794
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 795
    .line 796
    .line 797
    move-result-object v2

    .line 798
    invoke-static {v2, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 799
    .line 800
    .line 801
    check-cast v2, Ljava/lang/Number;

    .line 802
    .line 803
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 804
    .line 805
    .line 806
    move-result v2

    .line 807
    const/4 v3, 0x0

    .line 808
    invoke-virtual {v0, v2, v3}, Lcom/apple/android/music/player/A;->F(IZ)I

    .line 809
    .line 810
    .line 811
    move-result v2

    .line 812
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView$f;->h(I)V

    .line 813
    .line 814
    .line 815
    goto :goto_11

    .line 816
    :cond_27
    iget-object v0, v0, Lcom/apple/android/music/player/A;->y:Lcom/apple/android/music/player/fragment/K;

    .line 817
    .line 818
    if-eqz v0, :cond_28

    .line 819
    .line 820
    invoke-virtual {v0, v10, v10}, Lcom/apple/android/music/player/fragment/K;->b(II)V

    .line 821
    .line 822
    .line 823
    :cond_28
    :goto_12
    return-void
.end method

.method public final Q(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/player/A;->A:Z

    .line 2
    .line 3
    return-void
.end method

.method public final R(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/player/A;->B:Z

    .line 2
    .line 3
    iput-boolean p1, p0, Lcom/apple/android/music/player/A;->B:Z

    .line 4
    .line 5
    if-eq v0, p1, :cond_0

    .line 6
    .line 7
    iget-boolean p1, p0, Lcom/apple/android/music/player/A;->c0:Z

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final S(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, -0x1

    .line 6
    iput v2, v0, Lcom/apple/android/music/player/A;->F:I

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    iput-object v3, v0, Lcom/apple/android/music/player/A;->N:Landroid/animation/ValueAnimator;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/player/A;->w()V

    .line 12
    .line 13
    .line 14
    iget-object v4, v0, Lcom/apple/android/music/player/A;->x:Landroid/util/SparseArray;

    .line 15
    .line 16
    iget-object v5, v0, Lcom/apple/android/music/player/A;->w:Landroid/util/SparseArray;

    .line 17
    .line 18
    iget-object v6, v0, Lcom/apple/android/music/player/A;->s:Ljava/util/TreeSet;

    .line 19
    .line 20
    iget-object v7, v0, Lcom/apple/android/music/player/A;->r:Ljava/util/TreeSet;

    .line 21
    .line 22
    iget-object v8, v0, Lcom/apple/android/music/player/A;->q:Ljava/util/LinkedHashSet;

    .line 23
    .line 24
    const/4 v9, 0x0

    .line 25
    if-eqz v1, :cond_8

    .line 26
    .line 27
    iput-object v1, v0, Lcom/apple/android/music/player/A;->o:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 28
    .line 29
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v2}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAvailableTiming()LDk/a;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    sget-object v10, LDk/a;->Word:LDk/a;

    .line 38
    .line 39
    const/4 v11, 0x1

    .line 40
    if-ne v2, v10, :cond_0

    .line 41
    .line 42
    move v2, v11

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    move v2, v9

    .line 45
    :goto_0
    iput-boolean v2, v0, Lcom/apple/android/music/player/A;->c0:Z

    .line 46
    .line 47
    iput v9, v0, Lcom/apple/android/music/player/A;->W:I

    .line 48
    .line 49
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {v2}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getSections()Lcom/apple/android/music/ttml/javanative/model/LyricsSectionVector;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    new-instance v10, Lcom/apple/android/music/ttml/j;

    .line 58
    .line 59
    invoke-direct {v10, v2}, Lcom/apple/android/music/ttml/j;-><init>(Lcom/apple/android/music/ttml/javanative/model/LyricsSectionVector;)V

    .line 60
    .line 61
    .line 62
    iput-object v10, v0, Lcom/apple/android/music/player/A;->p:Lcom/apple/android/music/ttml/j;

    .line 63
    .line 64
    invoke-static {v1}, Lcom/apple/android/music/player/L0;->k(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)Ljava/lang/CharSequence;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    iput-object v2, v0, Lcom/apple/android/music/player/A;->K:Ljava/lang/CharSequence;

    .line 69
    .line 70
    iput-object v3, v0, Lcom/apple/android/music/player/A;->d0:Landroid/util/SparseArray;

    .line 71
    .line 72
    iget-boolean v2, v0, Lcom/apple/android/music/player/A;->c0:Z

    .line 73
    .line 74
    if-eqz v2, :cond_7

    .line 75
    .line 76
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAgents()Lcom/apple/android/music/ttml/javanative/model/LyricsAgentVector;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    iput v9, v0, Lcom/apple/android/music/player/A;->e0:I

    .line 85
    .line 86
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/LyricsAgentVector;->size()J

    .line 87
    .line 88
    .line 89
    move-result-wide v2

    .line 90
    const-wide/16 v12, 0x0

    .line 91
    .line 92
    move v10, v9

    .line 93
    :goto_1
    cmp-long v14, v12, v2

    .line 94
    .line 95
    if-gez v14, :cond_3

    .line 96
    .line 97
    invoke-virtual {v1, v12, v13}, Lcom/apple/android/music/ttml/javanative/model/LyricsAgentVector;->get(J)Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentPtr;

    .line 98
    .line 99
    .line 100
    move-result-object v14

    .line 101
    invoke-virtual {v14}, Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentPtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative;

    .line 102
    .line 103
    .line 104
    move-result-object v15

    .line 105
    invoke-virtual {v15}, Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative;->getType()Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;

    .line 106
    .line 107
    .line 108
    move-result-object v15

    .line 109
    sget-object v9, Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;->Person:Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;

    .line 110
    .line 111
    if-ne v15, v9, :cond_1

    .line 112
    .line 113
    iget v9, v0, Lcom/apple/android/music/player/A;->e0:I

    .line 114
    .line 115
    add-int/2addr v9, v11

    .line 116
    iput v9, v0, Lcom/apple/android/music/player/A;->e0:I

    .line 117
    .line 118
    goto :goto_2

    .line 119
    :cond_1
    invoke-virtual {v14}, Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentPtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative;

    .line 120
    .line 121
    .line 122
    move-result-object v9

    .line 123
    invoke-virtual {v9}, Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative;->getType()Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;

    .line 124
    .line 125
    .line 126
    move-result-object v9

    .line 127
    sget-object v14, Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;->Other:Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;

    .line 128
    .line 129
    if-ne v9, v14, :cond_2

    .line 130
    .line 131
    add-int/lit8 v10, v10, 0x1

    .line 132
    .line 133
    :cond_2
    :goto_2
    const-wide/16 v14, 0x1

    .line 134
    .line 135
    add-long/2addr v12, v14

    .line 136
    const/4 v9, 0x0

    .line 137
    goto :goto_1

    .line 138
    :cond_3
    iget v1, v0, Lcom/apple/android/music/player/A;->e0:I

    .line 139
    .line 140
    add-int/2addr v1, v10

    .line 141
    if-le v1, v11, :cond_7

    .line 142
    .line 143
    iget-object v1, v0, Lcom/apple/android/music/player/A;->p:Lcom/apple/android/music/ttml/j;

    .line 144
    .line 145
    if-eqz v1, :cond_7

    .line 146
    .line 147
    new-instance v2, Landroid/util/SparseArray;

    .line 148
    .line 149
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/j;->b()I

    .line 150
    .line 151
    .line 152
    move-result v3

    .line 153
    invoke-direct {v2, v3}, Landroid/util/SparseArray;-><init>(I)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/j;->b()I

    .line 157
    .line 158
    .line 159
    move-result v3

    .line 160
    const/4 v9, 0x0

    .line 161
    const/16 v16, 0x0

    .line 162
    .line 163
    :goto_3
    if-ge v9, v3, :cond_6

    .line 164
    .line 165
    invoke-virtual {v1, v9}, Lcom/apple/android/music/ttml/j;->a(I)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 166
    .line 167
    .line 168
    move-result-object v10

    .line 169
    invoke-virtual {v10}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 170
    .line 171
    .line 172
    move-result-object v10

    .line 173
    invoke-virtual {v10}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getLineId()I

    .line 174
    .line 175
    .line 176
    move-result v12

    .line 177
    invoke-virtual {v2, v12}, Landroid/util/SparseArray;->indexOfKey(I)I

    .line 178
    .line 179
    .line 180
    move-result v12

    .line 181
    const-string v13, "getAgent(...)"

    .line 182
    .line 183
    if-ltz v12, :cond_4

    .line 184
    .line 185
    invoke-virtual {v10}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getLineId()I

    .line 186
    .line 187
    .line 188
    move-result v12

    .line 189
    invoke-virtual {v2, v12}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v12

    .line 193
    check-cast v12, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$a;

    .line 194
    .line 195
    new-instance v14, Lkotlin/Pair;

    .line 196
    .line 197
    iget v15, v12, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$a;->c:I

    .line 198
    .line 199
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 200
    .line 201
    .line 202
    move-result-object v15

    .line 203
    iget-object v12, v12, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$a;->b:Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;

    .line 204
    .line 205
    invoke-direct {v14, v15, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    goto :goto_4

    .line 209
    :cond_4
    invoke-virtual {v10}, Lcom/apple/android/music/ttml/javanative/model/LyricsTiming;->getAgent()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v12

    .line 213
    invoke-static {v12, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v10}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getLineId()I

    .line 217
    .line 218
    .line 219
    move-result v14

    .line 220
    invoke-virtual {v0, v2, v12, v14}, Lcom/apple/android/music/player/A;->s0(Landroid/util/SparseArray;Ljava/lang/String;I)Lkotlin/Pair;

    .line 221
    .line 222
    .line 223
    move-result-object v14

    .line 224
    :goto_4
    invoke-virtual {v14}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v12

    .line 228
    check-cast v12, Ljava/lang/Number;

    .line 229
    .line 230
    invoke-virtual {v12}, Ljava/lang/Number;->intValue()I

    .line 231
    .line 232
    .line 233
    move-result v12

    .line 234
    invoke-virtual {v14}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v14

    .line 238
    check-cast v14, Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;

    .line 239
    .line 240
    const/4 v15, 0x6

    .line 241
    if-eq v12, v15, :cond_5

    .line 242
    .line 243
    goto :goto_5

    .line 244
    :cond_5
    move/from16 v16, v11

    .line 245
    .line 246
    :goto_5
    invoke-virtual {v10}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getLineId()I

    .line 247
    .line 248
    .line 249
    move-result v15

    .line 250
    new-instance v11, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$a;

    .line 251
    .line 252
    invoke-virtual {v10}, Lcom/apple/android/music/ttml/javanative/model/LyricsTiming;->getAgent()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v10

    .line 256
    invoke-static {v10, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    invoke-direct {v11, v10, v14, v12}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$a;-><init>(Ljava/lang/String;Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;I)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {v2, v15, v11}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 263
    .line 264
    .line 265
    add-int/lit8 v9, v9, 0x1

    .line 266
    .line 267
    const/4 v11, 0x1

    .line 268
    goto :goto_3

    .line 269
    :cond_6
    if-eqz v16, :cond_7

    .line 270
    .line 271
    iput-object v2, v0, Lcom/apple/android/music/player/A;->d0:Landroid/util/SparseArray;

    .line 272
    .line 273
    :cond_7
    invoke-interface {v8}, Ljava/util/Set;->clear()V

    .line 274
    .line 275
    .line 276
    invoke-virtual {v7}, Ljava/util/TreeSet;->clear()V

    .line 277
    .line 278
    .line 279
    invoke-virtual {v6}, Ljava/util/TreeSet;->clear()V

    .line 280
    .line 281
    .line 282
    invoke-virtual {v5}, Landroid/util/SparseArray;->clear()V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v4}, Landroid/util/SparseArray;->clear()V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 289
    .line 290
    .line 291
    return-void

    .line 292
    :cond_8
    iput-object v3, v0, Lcom/apple/android/music/player/A;->N:Landroid/animation/ValueAnimator;

    .line 293
    .line 294
    invoke-virtual {v0}, Lcom/apple/android/music/player/A;->w()V

    .line 295
    .line 296
    .line 297
    iput-object v3, v0, Lcom/apple/android/music/player/A;->o:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 298
    .line 299
    iput-object v3, v0, Lcom/apple/android/music/player/A;->p:Lcom/apple/android/music/ttml/j;

    .line 300
    .line 301
    invoke-interface {v8}, Ljava/util/Set;->clear()V

    .line 302
    .line 303
    .line 304
    invoke-virtual {v7}, Ljava/util/TreeSet;->clear()V

    .line 305
    .line 306
    .line 307
    invoke-virtual {v6}, Ljava/util/TreeSet;->clear()V

    .line 308
    .line 309
    .line 310
    invoke-virtual {v5}, Landroid/util/SparseArray;->clear()V

    .line 311
    .line 312
    .line 313
    invoke-virtual {v4}, Landroid/util/SparseArray;->clear()V

    .line 314
    .line 315
    .line 316
    iput v2, v0, Lcom/apple/android/music/player/A;->F:I

    .line 317
    .line 318
    const/4 v1, 0x0

    .line 319
    iput-boolean v1, v0, Lcom/apple/android/music/player/A;->c0:Z

    .line 320
    .line 321
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 322
    .line 323
    .line 324
    return-void
.end method

.method public final V(Ljava/lang/String;Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;IZI)V
    .locals 2

    .line 1
    sget-object v0, Landroidx/databinding/g;->b:Lq8/W2;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/A;->n:Landroid/view/LayoutInflater;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-static {p0, p3, p2, v1, v0}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    instance-of p2, p0, Lq8/C9;

    .line 11
    .line 12
    if-eqz p2, :cond_0

    .line 13
    .line 14
    check-cast p0, Lq8/C9;

    .line 15
    .line 16
    iget-object p0, p0, Lq8/C9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    instance-of p2, p0, Lq8/a9;

    .line 20
    .line 21
    if-eqz p2, :cond_5

    .line 22
    .line 23
    check-cast p0, Lq8/a9;

    .line 24
    .line 25
    iget-object p0, p0, Lq8/a9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 26
    .line 27
    :goto_0
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-static {p1}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    const/4 p3, 0x3

    .line 35
    if-eq p5, v1, :cond_3

    .line 36
    .line 37
    const/4 v0, 0x6

    .line 38
    const/4 v1, 0x2

    .line 39
    if-eq p5, v0, :cond_2

    .line 40
    .line 41
    if-ne p4, p2, :cond_1

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_1
    :goto_1
    move v1, p3

    .line 45
    goto :goto_2

    .line 46
    :cond_2
    if-ne p4, p2, :cond_4

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_3
    if-ne p4, p2, :cond_1

    .line 50
    .line 51
    :cond_4
    :goto_2
    invoke-virtual {p0, v1}, Landroid/view/View;->setTextAlignment(I)V

    .line 52
    .line 53
    .line 54
    new-instance p2, Lv2/b$a;

    .line 55
    .line 56
    invoke-virtual {p0}, Landroid/widget/TextView;->getTextMetricsParams()Landroid/text/PrecomputedText$Params;

    .line 57
    .line 58
    .line 59
    move-result-object p3

    .line 60
    invoke-direct {p2, p3}, Lv2/b$a;-><init>(Landroid/text/PrecomputedText$Params;)V

    .line 61
    .line 62
    .line 63
    invoke-static {p1, p2}, Lv2/b;->a(Ljava/lang/CharSequence;Lv2/b$a;)Lv2/b$b;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p0, p1}, Lq/A;->setTextFuture(Ljava/util/concurrent/Future;)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 72
    .line 73
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    const-string p2, "unrecognized layout binding: "

    .line 82
    .line 83
    invoke-virtual {p2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    throw p1
.end method

.method public final W(Lcom/apple/android/music/player/A$a;IIIZ)V
    .locals 36

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v10, p1

    .line 4
    .line 5
    move/from16 v11, p2

    .line 6
    .line 7
    move/from16 v8, p5

    .line 8
    .line 9
    const/4 v3, -0x1

    .line 10
    const/4 v4, 0x1

    .line 11
    if-nez v8, :cond_0

    .line 12
    .line 13
    iget-object v5, v10, Lcom/apple/android/music/player/A$a;->G:Landroid/util/ArrayMap;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v5, v10, Lcom/apple/android/music/player/A$a;->H:Landroid/util/ArrayMap;

    .line 17
    .line 18
    :goto_0
    if-nez v8, :cond_1

    .line 19
    .line 20
    iget-object v6, v0, Lcom/apple/android/music/player/A;->w:Landroid/util/SparseArray;

    .line 21
    .line 22
    :goto_1
    move-object v12, v6

    .line 23
    goto :goto_2

    .line 24
    :cond_1
    iget-object v6, v0, Lcom/apple/android/music/player/A;->x:Landroid/util/SparseArray;

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :goto_2
    if-eqz v5, :cond_36

    .line 28
    .line 29
    invoke-static/range {p3 .. p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object v6

    .line 33
    invoke-virtual {v5, v6}, Landroid/util/ArrayMap;->containsKey(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    if-eqz v6, :cond_36

    .line 38
    .line 39
    invoke-virtual {v5}, Landroid/util/ArrayMap;->entrySet()Ljava/util/Set;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    const-string v7, "<get-entries>(...)"

    .line 44
    .line 45
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    move-object v13, v6

    .line 49
    check-cast v13, Ljava/lang/Iterable;

    .line 50
    .line 51
    const/16 v16, 0x0

    .line 52
    .line 53
    const/16 v17, 0x0

    .line 54
    .line 55
    const/4 v14, 0x0

    .line 56
    const/4 v15, 0x0

    .line 57
    const/16 v18, 0x3f

    .line 58
    .line 59
    invoke-static/range {v13 .. v18}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    invoke-static/range {p3 .. p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    invoke-virtual {v5, v6}, Landroid/util/ArrayMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    check-cast v6, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 71
    .line 72
    if-eqz v6, :cond_2

    .line 73
    .line 74
    iget-object v7, v6, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->c:Ljava/lang/String;

    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_2
    const/4 v7, 0x0

    .line 78
    :goto_3
    invoke-virtual {v12, v11}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v9

    .line 82
    move-object v14, v9

    .line 83
    check-cast v14, Ljava/util/SortedSet;

    .line 84
    .line 85
    if-eqz v6, :cond_36

    .line 86
    .line 87
    iget-object v9, v6, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->o:Landroid/animation/Animator;

    .line 88
    .line 89
    if-eqz v9, :cond_3

    .line 90
    .line 91
    return-void

    .line 92
    :cond_3
    invoke-static/range {p3 .. p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 93
    .line 94
    .line 95
    move-result-object v9

    .line 96
    invoke-virtual {v5, v9}, Landroid/util/ArrayMap;->indexOfKey(Ljava/lang/Object;)I

    .line 97
    .line 98
    .line 99
    move-result v9

    .line 100
    sub-int/2addr v9, v4

    .line 101
    :goto_4
    const-string v15, "KARAOKE_WORD_LIFT_TAG"

    .line 102
    .line 103
    if-ge v3, v9, :cond_b

    .line 104
    .line 105
    invoke-virtual {v5, v9}, Landroid/util/ArrayMap;->valueAt(I)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v16

    .line 109
    const/16 v17, 0x2

    .line 110
    .line 111
    move-object/from16 v2, v16

    .line 112
    .line 113
    check-cast v2, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 114
    .line 115
    iget-object v2, v2, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->o:Landroid/animation/Animator;

    .line 116
    .line 117
    if-eqz v2, :cond_a

    .line 118
    .line 119
    move/from16 v16, v4

    .line 120
    .line 121
    instance-of v4, v2, Landroid/animation/AnimatorSet;

    .line 122
    .line 123
    if-eqz v4, :cond_4

    .line 124
    .line 125
    check-cast v2, Landroid/animation/AnimatorSet;

    .line 126
    .line 127
    goto :goto_5

    .line 128
    :cond_4
    const/4 v2, 0x0

    .line 129
    :goto_5
    if-eqz v2, :cond_9

    .line 130
    .line 131
    const-string v4, "KARAOKE_SPLIT_ON_CHARS_LANGUAGES_RUSH_GRADIENT_TAG"

    .line 132
    .line 133
    filled-new-array {v15, v4}, [Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    invoke-virtual {v2}, Landroid/animation/AnimatorSet;->getChildAnimations()Ljava/util/ArrayList;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    const-string v15, "getChildAnimations(...)"

    .line 142
    .line 143
    invoke-static {v2, v15}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    :cond_5
    :goto_6
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 151
    .line 152
    .line 153
    move-result v15

    .line 154
    if-eqz v15, :cond_8

    .line 155
    .line 156
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v15

    .line 160
    check-cast v15, Landroid/animation/Animator;

    .line 161
    .line 162
    instance-of v1, v15, LN7/c;

    .line 163
    .line 164
    if-eqz v1, :cond_6

    .line 165
    .line 166
    move-object v1, v15

    .line 167
    check-cast v1, LN7/c;

    .line 168
    .line 169
    goto :goto_7

    .line 170
    :cond_6
    const/4 v1, 0x0

    .line 171
    :goto_7
    if-eqz v1, :cond_7

    .line 172
    .line 173
    invoke-interface {v1}, LN7/c;->getTag()Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    goto :goto_8

    .line 178
    :cond_7
    const/4 v1, 0x0

    .line 179
    :goto_8
    invoke-static {v4, v1}, Lbi/n;->N([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v1

    .line 183
    if-nez v1, :cond_5

    .line 184
    .line 185
    invoke-virtual {v15}, Landroid/animation/Animator;->isStarted()Z

    .line 186
    .line 187
    .line 188
    move-result v1

    .line 189
    if-eqz v1, :cond_5

    .line 190
    .line 191
    invoke-virtual {v15}, Landroid/animation/Animator;->end()V

    .line 192
    .line 193
    .line 194
    goto :goto_6

    .line 195
    :cond_8
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 196
    .line 197
    :cond_9
    add-int/2addr v9, v3

    .line 198
    move/from16 v4, v16

    .line 199
    .line 200
    goto :goto_4

    .line 201
    :cond_a
    :goto_9
    move/from16 v16, v4

    .line 202
    .line 203
    goto :goto_a

    .line 204
    :cond_b
    const/16 v17, 0x2

    .line 205
    .line 206
    goto :goto_9

    .line 207
    :goto_a
    if-nez v8, :cond_c

    .line 208
    .line 209
    iget-object v1, v10, Lcom/apple/android/music/player/i1$b;->v:Ljava/lang/String;

    .line 210
    .line 211
    goto :goto_b

    .line 212
    :cond_c
    iget-object v1, v10, Lcom/apple/android/music/player/A$a;->z:Ljava/lang/String;

    .line 213
    .line 214
    :goto_b
    invoke-static {v1}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    .line 215
    .line 216
    .line 217
    move-result v24

    .line 218
    invoke-static {v6, v8}, Lcom/apple/android/music/player/A;->i0(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Z)Ljava/util/List;

    .line 219
    .line 220
    .line 221
    move-result-object v4

    .line 222
    iget v1, v6, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->f:I

    .line 223
    .line 224
    sget-object v2, Lcom/apple/android/music/utils/M0;->e:Ljava/util/Set;

    .line 225
    .line 226
    sget-object v2, Lcom/apple/android/music/player/A;->k0:Ljava/util/Set;

    .line 227
    .line 228
    invoke-static {v7, v2}, Lcom/apple/android/music/utils/M0$a;->a(Ljava/lang/CharSequence;Ljava/util/Set;)Z

    .line 229
    .line 230
    .line 231
    move-result v2

    .line 232
    sget-object v9, Lcom/apple/android/music/player/A;->l0:Ljava/util/Set;

    .line 233
    .line 234
    invoke-static {v7, v9}, Lcom/apple/android/music/utils/M0$a;->a(Ljava/lang/CharSequence;Ljava/util/Set;)Z

    .line 235
    .line 236
    .line 237
    move-result v9

    .line 238
    if-nez v8, :cond_d

    .line 239
    .line 240
    const/16 v3, 0x3e8

    .line 241
    .line 242
    if-lt v1, v3, :cond_d

    .line 243
    .line 244
    iget v3, v6, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->g:I

    .line 245
    .line 246
    const/4 v13, 0x7

    .line 247
    if-gt v3, v13, :cond_d

    .line 248
    .line 249
    move/from16 v3, v16

    .line 250
    .line 251
    goto :goto_c

    .line 252
    :cond_d
    const/4 v3, 0x0

    .line 253
    :goto_c
    const/16 v26, 0x0

    .line 254
    .line 255
    if-eqz v3, :cond_e

    .line 256
    .line 257
    if-nez v2, :cond_e

    .line 258
    .line 259
    if-eqz v9, :cond_f

    .line 260
    .line 261
    :cond_e
    move/from16 v28, v2

    .line 262
    .line 263
    move/from16 v29, v3

    .line 264
    .line 265
    move-object/from16 v31, v7

    .line 266
    .line 267
    move/from16 v30, v9

    .line 268
    .line 269
    move-object/from16 v25, v12

    .line 270
    .line 271
    move-object/from16 v22, v14

    .line 272
    .line 273
    goto/16 :goto_1f

    .line 274
    .line 275
    :cond_f
    const/high16 v27, 0x3f800000    # 1.0f

    .line 276
    .line 277
    iget-object v13, v6, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->l:Ljava/lang/Integer;

    .line 278
    .line 279
    if-nez v13, :cond_10

    .line 280
    .line 281
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 282
    .line 283
    .line 284
    move-result v5

    .line 285
    new-array v5, v5, [F

    .line 286
    .line 287
    const/4 v13, 0x0

    .line 288
    iput-object v13, v10, Lcom/apple/android/music/player/A$a;->N:Ljava/lang/Integer;

    .line 289
    .line 290
    move/from16 v28, v2

    .line 291
    .line 292
    move/from16 v29, v3

    .line 293
    .line 294
    move-object/from16 v23, v4

    .line 295
    .line 296
    move-object/from16 v21, v5

    .line 297
    .line 298
    move/from16 v30, v9

    .line 299
    .line 300
    :goto_d
    move/from16 v2, v16

    .line 301
    .line 302
    goto/16 :goto_14

    .line 303
    .line 304
    :cond_10
    move/from16 v28, v2

    .line 305
    .line 306
    iget-object v2, v10, Lcom/apple/android/music/player/A$a;->N:Ljava/lang/Integer;

    .line 307
    .line 308
    if-eqz v2, :cond_11

    .line 309
    .line 310
    invoke-virtual {v2, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 311
    .line 312
    .line 313
    move-result v2

    .line 314
    if-eqz v2, :cond_11

    .line 315
    .line 316
    move/from16 v29, v3

    .line 317
    .line 318
    move/from16 v30, v9

    .line 319
    .line 320
    const/4 v2, 0x0

    .line 321
    const/16 v21, 0x0

    .line 322
    .line 323
    const/16 v23, 0x0

    .line 324
    .line 325
    goto/16 :goto_14

    .line 326
    .line 327
    :cond_11
    iget-object v2, v6, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->l:Ljava/lang/Integer;

    .line 328
    .line 329
    if-nez v2, :cond_12

    .line 330
    .line 331
    move/from16 v29, v3

    .line 332
    .line 333
    move-object v13, v4

    .line 334
    move/from16 v30, v9

    .line 335
    .line 336
    goto/16 :goto_13

    .line 337
    .line 338
    :cond_12
    iget v2, v6, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->b:I

    .line 339
    .line 340
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 341
    .line 342
    .line 343
    move-result-object v2

    .line 344
    invoke-virtual {v5, v2}, Landroid/util/ArrayMap;->indexOfKey(Ljava/lang/Object;)I

    .line 345
    .line 346
    .line 347
    move-result v2

    .line 348
    new-instance v13, Ljava/util/ArrayList;

    .line 349
    .line 350
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 351
    .line 352
    .line 353
    add-int/lit8 v20, v2, -0x1

    .line 354
    .line 355
    move/from16 v21, v2

    .line 356
    .line 357
    move/from16 v29, v3

    .line 358
    .line 359
    move/from16 v2, v20

    .line 360
    .line 361
    const/4 v3, -0x1

    .line 362
    :goto_e
    if-ge v3, v2, :cond_16

    .line 363
    .line 364
    invoke-virtual {v5, v2}, Landroid/util/ArrayMap;->valueAt(I)Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v3

    .line 368
    check-cast v3, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 369
    .line 370
    move/from16 v20, v2

    .line 371
    .line 372
    iget-object v2, v6, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->l:Ljava/lang/Integer;

    .line 373
    .line 374
    move/from16 v30, v9

    .line 375
    .line 376
    iget-object v9, v3, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->l:Ljava/lang/Integer;

    .line 377
    .line 378
    invoke-static {v2, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 379
    .line 380
    .line 381
    move-result v2

    .line 382
    if-nez v2, :cond_13

    .line 383
    .line 384
    goto :goto_11

    .line 385
    :cond_13
    invoke-static {v3, v8}, Lcom/apple/android/music/player/A;->i0(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Z)Ljava/util/List;

    .line 386
    .line 387
    .line 388
    move-result-object v2

    .line 389
    move-object v3, v2

    .line 390
    check-cast v3, Ljava/util/Collection;

    .line 391
    .line 392
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 393
    .line 394
    .line 395
    move-result v3

    .line 396
    const/16 v19, -0x1

    .line 397
    .line 398
    add-int/lit8 v3, v3, -0x1

    .line 399
    .line 400
    if-ltz v3, :cond_15

    .line 401
    .line 402
    :goto_f
    add-int/lit8 v9, v3, -0x1

    .line 403
    .line 404
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 405
    .line 406
    .line 407
    move-result-object v3

    .line 408
    move-object/from16 v22, v2

    .line 409
    .line 410
    const/4 v2, 0x0

    .line 411
    invoke-virtual {v13, v2, v3}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 412
    .line 413
    .line 414
    if-gez v9, :cond_14

    .line 415
    .line 416
    goto :goto_10

    .line 417
    :cond_14
    move v3, v9

    .line 418
    move-object/from16 v2, v22

    .line 419
    .line 420
    goto :goto_f

    .line 421
    :cond_15
    :goto_10
    add-int/lit8 v2, v20, -0x1

    .line 422
    .line 423
    move/from16 v3, v19

    .line 424
    .line 425
    move/from16 v9, v30

    .line 426
    .line 427
    goto :goto_e

    .line 428
    :cond_16
    move/from16 v30, v9

    .line 429
    .line 430
    :goto_11
    move-object v2, v4

    .line 431
    check-cast v2, Ljava/util/Collection;

    .line 432
    .line 433
    invoke-virtual {v13, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 434
    .line 435
    .line 436
    add-int/lit8 v2, v21, 0x1

    .line 437
    .line 438
    invoke-virtual {v5}, Landroid/util/ArrayMap;->size()I

    .line 439
    .line 440
    .line 441
    move-result v3

    .line 442
    :goto_12
    if-ge v2, v3, :cond_18

    .line 443
    .line 444
    invoke-virtual {v5, v2}, Landroid/util/ArrayMap;->valueAt(I)Ljava/lang/Object;

    .line 445
    .line 446
    .line 447
    move-result-object v9

    .line 448
    check-cast v9, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 449
    .line 450
    move/from16 v19, v2

    .line 451
    .line 452
    iget-object v2, v6, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->l:Ljava/lang/Integer;

    .line 453
    .line 454
    move/from16 v20, v3

    .line 455
    .line 456
    iget-object v3, v9, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->l:Ljava/lang/Integer;

    .line 457
    .line 458
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 459
    .line 460
    .line 461
    move-result v2

    .line 462
    if-nez v2, :cond_17

    .line 463
    .line 464
    goto :goto_13

    .line 465
    :cond_17
    invoke-static {v9, v8}, Lcom/apple/android/music/player/A;->i0(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Z)Ljava/util/List;

    .line 466
    .line 467
    .line 468
    move-result-object v2

    .line 469
    check-cast v2, Ljava/util/Collection;

    .line 470
    .line 471
    invoke-virtual {v13, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 472
    .line 473
    .line 474
    add-int/lit8 v2, v19, 0x1

    .line 475
    .line 476
    move/from16 v3, v20

    .line 477
    .line 478
    goto :goto_12

    .line 479
    :cond_18
    :goto_13
    invoke-interface {v13}, Ljava/util/List;->size()I

    .line 480
    .line 481
    .line 482
    move-result v2

    .line 483
    new-array v5, v2, [F

    .line 484
    .line 485
    iget-object v2, v6, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->l:Ljava/lang/Integer;

    .line 486
    .line 487
    iput-object v2, v10, Lcom/apple/android/music/player/A$a;->N:Ljava/lang/Integer;

    .line 488
    .line 489
    move-object/from16 v21, v5

    .line 490
    .line 491
    move-object/from16 v23, v13

    .line 492
    .line 493
    goto/16 :goto_d

    .line 494
    .line 495
    :goto_14
    if-eqz v2, :cond_27

    .line 496
    .line 497
    if-eqz v23, :cond_27

    .line 498
    .line 499
    if-eqz v21, :cond_27

    .line 500
    .line 501
    invoke-interface/range {v23 .. v23}, Ljava/util/List;->size()I

    .line 502
    .line 503
    .line 504
    move-result v2

    .line 505
    move/from16 v3, v16

    .line 506
    .line 507
    if-le v2, v3, :cond_1c

    .line 508
    .line 509
    new-instance v13, Landroid/animation/TimeAnimator;

    .line 510
    .line 511
    invoke-direct {v13}, Landroid/animation/TimeAnimator;-><init>()V

    .line 512
    .line 513
    .line 514
    invoke-interface/range {v23 .. v23}, Ljava/util/List;->size()I

    .line 515
    .line 516
    .line 517
    move-result v2

    .line 518
    rem-int/lit8 v2, v2, 0x2

    .line 519
    .line 520
    if-nez v2, :cond_19

    .line 521
    .line 522
    invoke-interface/range {v23 .. v23}, Ljava/util/List;->size()I

    .line 523
    .line 524
    .line 525
    move-result v2

    .line 526
    div-int/lit8 v2, v2, 0x2

    .line 527
    .line 528
    int-to-float v2, v2

    .line 529
    const/high16 v3, 0x3f000000    # 0.5f

    .line 530
    .line 531
    sub-float/2addr v2, v3

    .line 532
    goto :goto_15

    .line 533
    :cond_19
    invoke-interface/range {v23 .. v23}, Ljava/util/List;->size()I

    .line 534
    .line 535
    .line 536
    move-result v2

    .line 537
    div-int/lit8 v2, v2, 0x2

    .line 538
    .line 539
    int-to-float v2, v2

    .line 540
    :goto_15
    float-to-double v8, v2

    .line 541
    move-wide/from16 v19, v8

    .line 542
    .line 543
    invoke-static/range {v19 .. v20}, Ljava/lang/Math;->ceil(D)D

    .line 544
    .line 545
    .line 546
    move-result-wide v8

    .line 547
    double-to-float v3, v8

    .line 548
    cmpg-float v3, v3, v2

    .line 549
    .line 550
    if-nez v3, :cond_1a

    .line 551
    .line 552
    float-to-int v3, v2

    .line 553
    const/16 v16, 0x1

    .line 554
    .line 555
    add-int/lit8 v3, v3, 0x1

    .line 556
    .line 557
    :goto_16
    move/from16 v25, v3

    .line 558
    .line 559
    goto :goto_17

    .line 560
    :cond_1a
    const/16 v16, 0x1

    .line 561
    .line 562
    invoke-static/range {v19 .. v20}, Ljava/lang/Math;->ceil(D)D

    .line 563
    .line 564
    .line 565
    move-result-wide v8

    .line 566
    double-to-float v3, v8

    .line 567
    float-to-int v3, v3

    .line 568
    goto :goto_16

    .line 569
    :goto_17
    invoke-static/range {v19 .. v20}, Ljava/lang/Math;->floor(D)D

    .line 570
    .line 571
    .line 572
    move-result-wide v8

    .line 573
    double-to-float v3, v8

    .line 574
    cmpg-float v3, v3, v2

    .line 575
    .line 576
    if-nez v3, :cond_1b

    .line 577
    .line 578
    float-to-int v3, v2

    .line 579
    add-int/lit8 v3, v3, -0x1

    .line 580
    .line 581
    :goto_18
    move/from16 v20, v3

    .line 582
    .line 583
    goto :goto_19

    .line 584
    :cond_1b
    invoke-static/range {v19 .. v20}, Ljava/lang/Math;->floor(D)D

    .line 585
    .line 586
    .line 587
    move-result-wide v8

    .line 588
    double-to-float v3, v8

    .line 589
    float-to-int v3, v3

    .line 590
    goto :goto_18

    .line 591
    :goto_19
    invoke-interface/range {v23 .. v23}, Ljava/util/List;->size()I

    .line 592
    .line 593
    .line 594
    new-instance v19, Lcom/apple/android/music/player/g;

    .line 595
    .line 596
    move/from16 v22, v2

    .line 597
    .line 598
    invoke-direct/range {v19 .. v25}, Lcom/apple/android/music/player/g;-><init>(I[FFLjava/util/List;ZI)V

    .line 599
    .line 600
    .line 601
    move-object/from16 v3, v19

    .line 602
    .line 603
    move-object/from16 v5, v21

    .line 604
    .line 605
    move-object/from16 v2, v23

    .line 606
    .line 607
    invoke-virtual {v13, v3}, Landroid/animation/TimeAnimator;->setTimeListener(Landroid/animation/TimeAnimator$TimeListener;)V

    .line 608
    .line 609
    .line 610
    goto :goto_1a

    .line 611
    :cond_1c
    move-object/from16 v5, v21

    .line 612
    .line 613
    move-object/from16 v2, v23

    .line 614
    .line 615
    const/4 v13, 0x0

    .line 616
    :goto_1a
    int-to-float v3, v1

    .line 617
    const/high16 v8, 0x447a0000    # 1000.0f

    .line 618
    .line 619
    div-float v8, v3, v8

    .line 620
    .line 621
    cmpg-float v9, v8, v27

    .line 622
    .line 623
    if-gez v9, :cond_1d

    .line 624
    .line 625
    move/from16 v8, v27

    .line 626
    .line 627
    :cond_1d
    const/high16 v9, 0x40000000    # 2.0f

    .line 628
    .line 629
    cmpl-float v19, v8, v9

    .line 630
    .line 631
    if-lez v19, :cond_1e

    .line 632
    .line 633
    move v8, v9

    .line 634
    move/from16 v19, v8

    .line 635
    .line 636
    goto :goto_1b

    .line 637
    :cond_1e
    move/from16 v19, v9

    .line 638
    .line 639
    :goto_1b
    const/16 v9, 0xbb8

    .line 640
    .line 641
    if-le v1, v9, :cond_1f

    .line 642
    .line 643
    move v1, v9

    .line 644
    :cond_1f
    const v9, 0x3ecccccd    # 0.4f

    .line 645
    .line 646
    .line 647
    mul-float/2addr v9, v3

    .line 648
    move/from16 v20, v3

    .line 649
    .line 650
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 651
    .line 652
    .line 653
    move-result v3

    .line 654
    int-to-float v3, v3

    .line 655
    div-float/2addr v9, v3

    .line 656
    const/high16 v3, 0x43c80000    # 400.0f

    .line 657
    .line 658
    cmpl-float v21, v9, v3

    .line 659
    .line 660
    if-lez v21, :cond_20

    .line 661
    .line 662
    move v9, v3

    .line 663
    :cond_20
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 664
    .line 665
    .line 666
    move-result v3

    .line 667
    int-to-float v3, v3

    .line 668
    div-float v3, v3, v19

    .line 669
    .line 670
    div-float v3, v20, v3

    .line 671
    .line 672
    move/from16 v20, v3

    .line 673
    .line 674
    new-instance v3, Ljava/util/ArrayList;

    .line 675
    .line 676
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 677
    .line 678
    .line 679
    move-object/from16 v23, v2

    .line 680
    .line 681
    check-cast v23, Ljava/util/Collection;

    .line 682
    .line 683
    move/from16 v21, v9

    .line 684
    .line 685
    invoke-interface/range {v23 .. v23}, Ljava/util/Collection;->size()I

    .line 686
    .line 687
    .line 688
    move-result v9

    .line 689
    move-object/from16 v22, v14

    .line 690
    .line 691
    move/from16 v11, v26

    .line 692
    .line 693
    const/4 v14, 0x0

    .line 694
    :goto_1c
    if-ge v14, v9, :cond_25

    .line 695
    .line 696
    move/from16 v23, v9

    .line 697
    .line 698
    invoke-interface {v2, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 699
    .line 700
    .line 701
    move-result-object v9

    .line 702
    move-object/from16 v25, v12

    .line 703
    .line 704
    instance-of v12, v9, Lq8/G9;

    .line 705
    .line 706
    if-eqz v12, :cond_21

    .line 707
    .line 708
    check-cast v9, Lq8/G9;

    .line 709
    .line 710
    goto :goto_1d

    .line 711
    :cond_21
    const/4 v9, 0x0

    .line 712
    :goto_1d
    if-eqz v9, :cond_22

    .line 713
    .line 714
    iget-object v9, v9, Lq8/G9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 715
    .line 716
    if-nez v9, :cond_23

    .line 717
    .line 718
    :cond_22
    invoke-interface {v2, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 719
    .line 720
    .line 721
    move-result-object v9

    .line 722
    const-string v12, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordKaraokeBgBinding"

    .line 723
    .line 724
    invoke-static {v9, v12}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 725
    .line 726
    .line 727
    check-cast v9, Lq8/E9;

    .line 728
    .line 729
    iget-object v9, v9, Lq8/E9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 730
    .line 731
    const-string v12, "songLyricsBgWord"

    .line 732
    .line 733
    invoke-static {v9, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 734
    .line 735
    .line 736
    :cond_23
    cmpg-float v12, v27, v8

    .line 737
    .line 738
    if-gtz v12, :cond_24

    .line 739
    .line 740
    cmpg-float v12, v8, v19

    .line 741
    .line 742
    if-gtz v12, :cond_24

    .line 743
    .line 744
    sub-float v12, v8, v27

    .line 745
    .line 746
    div-float v12, v12, v27

    .line 747
    .line 748
    move-object/from16 v26, v2

    .line 749
    .line 750
    const v2, 0x3f91eb85    # 1.14f

    .line 751
    .line 752
    .line 753
    move-object/from16 v31, v7

    .line 754
    .line 755
    move/from16 v7, v27

    .line 756
    .line 757
    invoke-static {v7, v2, v12}, Lla/f0;->D(FFF)F

    .line 758
    .line 759
    .line 760
    move-result v2

    .line 761
    invoke-virtual {v9}, Landroid/view/View;->getHeight()I

    .line 762
    .line 763
    .line 764
    move-result v12

    .line 765
    invoke-virtual {v9}, Lq/A;->getLastBaselineToBottomHeight()I

    .line 766
    .line 767
    .line 768
    move-result v27

    .line 769
    sub-int v12, v12, v27

    .line 770
    .line 771
    int-to-float v12, v12

    .line 772
    invoke-virtual {v9, v12}, Landroid/view/View;->setPivotY(F)V

    .line 773
    .line 774
    .line 775
    invoke-virtual {v9}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 776
    .line 777
    .line 778
    move-result-object v12

    .line 779
    const v7, 0x7f070212

    .line 780
    .line 781
    .line 782
    invoke-virtual {v12, v7}, Landroid/content/res/Resources;->getDimension(I)F

    .line 783
    .line 784
    .line 785
    move-result v7

    .line 786
    invoke-virtual {v9}, Lq/A;->getText()Ljava/lang/CharSequence;

    .line 787
    .line 788
    .line 789
    move-result-object v12

    .line 790
    invoke-static {v12}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 791
    .line 792
    .line 793
    new-instance v12, Lcom/apple/android/music/player/h;

    .line 794
    .line 795
    invoke-direct {v12, v9, v7, v5}, Lcom/apple/android/music/player/h;-><init>(Lcom/apple/android/music/common/views/CustomTextView;F[F)V

    .line 796
    .line 797
    .line 798
    move-object/from16 v32, v5

    .line 799
    .line 800
    move/from16 v7, v17

    .line 801
    .line 802
    new-array v5, v7, [F

    .line 803
    .line 804
    fill-array-data v5, :array_0

    .line 805
    .line 806
    .line 807
    invoke-static {v5}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 808
    .line 809
    .line 810
    move-result-object v5

    .line 811
    move/from16 v33, v8

    .line 812
    .line 813
    float-to-double v7, v11

    .line 814
    invoke-static {v7, v8}, Lqi/a;->c(D)J

    .line 815
    .line 816
    .line 817
    move-result-wide v7

    .line 818
    invoke-virtual {v5, v7, v8}, Landroid/animation/ValueAnimator;->setStartDelay(J)V

    .line 819
    .line 820
    .line 821
    int-to-long v7, v1

    .line 822
    invoke-virtual {v5, v7, v8}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 823
    .line 824
    .line 825
    move/from16 v34, v1

    .line 826
    .line 827
    sget-object v1, Lcom/apple/android/music/player/A;->i0:Landroid/view/animation/PathInterpolator;

    .line 828
    .line 829
    invoke-virtual {v5, v1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 830
    .line 831
    .line 832
    move/from16 v35, v11

    .line 833
    .line 834
    new-instance v11, Lcom/apple/android/music/player/i;

    .line 835
    .line 836
    invoke-direct {v11, v12, v2, v14}, Lcom/apple/android/music/player/i;-><init>(Lcom/apple/android/music/player/h;FI)V

    .line 837
    .line 838
    .line 839
    invoke-virtual {v5, v11}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 840
    .line 841
    .line 842
    new-instance v2, Lcom/apple/android/music/player/A$h;

    .line 843
    .line 844
    invoke-direct {v2, v9, v0, v6}, Lcom/apple/android/music/player/A$h;-><init>(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/player/A;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;)V

    .line 845
    .line 846
    .line 847
    invoke-virtual {v5, v2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 848
    .line 849
    .line 850
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 851
    .line 852
    .line 853
    const/4 v2, 0x2

    .line 854
    new-array v11, v2, [F

    .line 855
    .line 856
    fill-array-data v11, :array_1

    .line 857
    .line 858
    .line 859
    invoke-static {v11}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 860
    .line 861
    .line 862
    move-result-object v2

    .line 863
    add-float v11, v35, v20

    .line 864
    .line 865
    float-to-double v10, v11

    .line 866
    invoke-static {v10, v11}, Lqi/a;->c(D)J

    .line 867
    .line 868
    .line 869
    move-result-wide v10

    .line 870
    invoke-virtual {v2, v10, v11}, Landroid/animation/ValueAnimator;->setStartDelay(J)V

    .line 871
    .line 872
    .line 873
    invoke-virtual {v2, v7, v8}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 874
    .line 875
    .line 876
    invoke-virtual {v2, v1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 877
    .line 878
    .line 879
    new-instance v1, Lcom/apple/android/music/player/A$f;

    .line 880
    .line 881
    invoke-direct {v1, v9, v12, v14}, Lcom/apple/android/music/player/A$f;-><init>(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/player/h;I)V

    .line 882
    .line 883
    .line 884
    invoke-virtual {v2, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 885
    .line 886
    .line 887
    new-instance v1, Lcom/apple/android/music/player/A$g;

    .line 888
    .line 889
    invoke-direct {v1, v5, v9}, Lcom/apple/android/music/player/A$g;-><init>(Landroid/animation/ValueAnimator;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 890
    .line 891
    .line 892
    invoke-virtual {v2, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 893
    .line 894
    .line 895
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 896
    .line 897
    .line 898
    add-float v11, v35, v21

    .line 899
    .line 900
    const/16 v16, 0x1

    .line 901
    .line 902
    add-int/lit8 v14, v14, 0x1

    .line 903
    .line 904
    move-object/from16 v10, p1

    .line 905
    .line 906
    move/from16 v9, v23

    .line 907
    .line 908
    move-object/from16 v12, v25

    .line 909
    .line 910
    move-object/from16 v2, v26

    .line 911
    .line 912
    move-object/from16 v7, v31

    .line 913
    .line 914
    move-object/from16 v5, v32

    .line 915
    .line 916
    move/from16 v8, v33

    .line 917
    .line 918
    move/from16 v1, v34

    .line 919
    .line 920
    const/16 v17, 0x2

    .line 921
    .line 922
    const/high16 v27, 0x3f800000    # 1.0f

    .line 923
    .line 924
    goto/16 :goto_1c

    .line 925
    .line 926
    :cond_24
    move/from16 v33, v8

    .line 927
    .line 928
    new-instance v0, Ljava/lang/StringBuilder;

    .line 929
    .line 930
    const-string v1, "number: "

    .line 931
    .line 932
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 933
    .line 934
    .line 935
    move/from16 v8, v33

    .line 936
    .line 937
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 938
    .line 939
    .line 940
    const-string v1, " is not within range [1.0, 2.0]"

    .line 941
    .line 942
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 943
    .line 944
    .line 945
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 946
    .line 947
    .line 948
    move-result-object v0

    .line 949
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 950
    .line 951
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 952
    .line 953
    .line 954
    move-result-object v0

    .line 955
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 956
    .line 957
    .line 958
    throw v1

    .line 959
    :cond_25
    move-object/from16 v31, v7

    .line 960
    .line 961
    move-object/from16 v25, v12

    .line 962
    .line 963
    new-instance v1, Landroid/animation/AnimatorSet;

    .line 964
    .line 965
    invoke-direct {v1}, Landroid/animation/AnimatorSet;-><init>()V

    .line 966
    .line 967
    .line 968
    invoke-virtual {v1, v3}, Landroid/animation/AnimatorSet;->playTogether(Ljava/util/Collection;)V

    .line 969
    .line 970
    .line 971
    new-instance v2, Lcom/apple/android/music/player/A$c;

    .line 972
    .line 973
    invoke-direct {v2, v6, v13}, Lcom/apple/android/music/player/A$c;-><init>(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Landroid/animation/TimeAnimator;)V

    .line 974
    .line 975
    .line 976
    invoke-virtual {v1, v2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 977
    .line 978
    .line 979
    invoke-virtual {v1}, Landroid/animation/AnimatorSet;->start()V

    .line 980
    .line 981
    .line 982
    if-eqz v13, :cond_26

    .line 983
    .line 984
    invoke-virtual {v13}, Landroid/animation/TimeAnimator;->start()V

    .line 985
    .line 986
    .line 987
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 988
    .line 989
    :cond_26
    :goto_1e
    move-object/from16 v10, p1

    .line 990
    .line 991
    const/4 v13, 0x0

    .line 992
    goto :goto_20

    .line 993
    :cond_27
    move-object/from16 v31, v7

    .line 994
    .line 995
    move-object/from16 v25, v12

    .line 996
    .line 997
    move-object/from16 v22, v14

    .line 998
    .line 999
    goto :goto_1e

    .line 1000
    :goto_1f
    if-nez p5, :cond_26

    .line 1001
    .line 1002
    move-object/from16 v10, p1

    .line 1003
    .line 1004
    const/4 v13, 0x0

    .line 1005
    iput-object v13, v10, Lcom/apple/android/music/player/A$a;->N:Ljava/lang/Integer;

    .line 1006
    .line 1007
    :goto_20
    new-instance v11, Ljava/util/ArrayList;

    .line 1008
    .line 1009
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 1010
    .line 1011
    .line 1012
    if-nez v30, :cond_28

    .line 1013
    .line 1014
    new-instance v1, Lcom/apple/android/music/player/j;

    .line 1015
    .line 1016
    const/4 v2, 0x0

    .line 1017
    invoke-direct {v1, v4, v0, v11, v2}, Lcom/apple/android/music/player/j;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 1018
    .line 1019
    .line 1020
    if-nez v29, :cond_29

    .line 1021
    .line 1022
    if-nez v28, :cond_29

    .line 1023
    .line 1024
    invoke-virtual {v1}, Lcom/apple/android/music/player/j;->invoke()Ljava/lang/Object;

    .line 1025
    .line 1026
    .line 1027
    :cond_28
    :goto_21
    move/from16 v9, p4

    .line 1028
    .line 1029
    goto :goto_25

    .line 1030
    :cond_29
    if-eqz v28, :cond_28

    .line 1031
    .line 1032
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 1033
    .line 1034
    .line 1035
    move-result v3

    .line 1036
    const/4 v5, 0x1

    .line 1037
    if-ne v3, v5, :cond_2a

    .line 1038
    .line 1039
    invoke-virtual {v1}, Lcom/apple/android/music/player/j;->invoke()Ljava/lang/Object;

    .line 1040
    .line 1041
    .line 1042
    goto :goto_21

    .line 1043
    :cond_2a
    move/from16 v9, p4

    .line 1044
    .line 1045
    int-to-float v1, v9

    .line 1046
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 1047
    .line 1048
    .line 1049
    move-result v3

    .line 1050
    int-to-float v3, v3

    .line 1051
    div-float/2addr v1, v3

    .line 1052
    float-to-double v7, v1

    .line 1053
    invoke-static {v7, v8}, Lqi/a;->c(D)J

    .line 1054
    .line 1055
    .line 1056
    move-result-wide v7

    .line 1057
    move-object v1, v4

    .line 1058
    check-cast v1, Ljava/util/Collection;

    .line 1059
    .line 1060
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 1061
    .line 1062
    .line 1063
    move-result v1

    .line 1064
    :goto_22
    if-ge v2, v1, :cond_2d

    .line 1065
    .line 1066
    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1067
    .line 1068
    .line 1069
    move-result-object v3

    .line 1070
    check-cast v3, Landroidx/databinding/ViewDataBinding;

    .line 1071
    .line 1072
    iget-object v5, v3, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 1073
    .line 1074
    invoke-virtual {v5}, Landroid/view/View;->getTranslationY()F

    .line 1075
    .line 1076
    .line 1077
    move-result v5

    .line 1078
    iget v12, v0, Lcom/apple/android/music/player/A;->J:F

    .line 1079
    .line 1080
    cmpg-float v5, v5, v12

    .line 1081
    .line 1082
    if-nez v5, :cond_2c

    .line 1083
    .line 1084
    :cond_2b
    :goto_23
    const/16 v16, 0x1

    .line 1085
    .line 1086
    goto :goto_24

    .line 1087
    :cond_2c
    iget-object v3, v3, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 1088
    .line 1089
    invoke-virtual {v3}, Landroid/view/View;->getTranslationY()F

    .line 1090
    .line 1091
    .line 1092
    move-result v5

    .line 1093
    filled-new-array {v3}, [Landroid/view/View;

    .line 1094
    .line 1095
    .line 1096
    move-result-object v3

    .line 1097
    invoke-static {v5, v12, v3}, Lcom/apple/android/music/player/A;->f0(FF[Landroid/view/View;)LN7/b;

    .line 1098
    .line 1099
    .line 1100
    move-result-object v3

    .line 1101
    if-eqz v3, :cond_2b

    .line 1102
    .line 1103
    new-instance v5, LN7/d;

    .line 1104
    .line 1105
    invoke-direct {v5, v15}, LN7/d;-><init>(Ljava/lang/String;)V

    .line 1106
    .line 1107
    .line 1108
    const/4 v12, 0x2

    .line 1109
    new-array v14, v12, [F

    .line 1110
    .line 1111
    fill-array-data v14, :array_2

    .line 1112
    .line 1113
    .line 1114
    invoke-virtual {v5, v14}, Landroid/animation/ValueAnimator;->setFloatValues([F)V

    .line 1115
    .line 1116
    .line 1117
    int-to-long v12, v2

    .line 1118
    mul-long/2addr v12, v7

    .line 1119
    invoke-virtual {v5, v12, v13}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 1120
    .line 1121
    .line 1122
    new-instance v12, Lcom/apple/android/music/player/A$d;

    .line 1123
    .line 1124
    invoke-direct {v12, v3, v6}, Lcom/apple/android/music/player/A$d;-><init>(LN7/b;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;)V

    .line 1125
    .line 1126
    .line 1127
    invoke-virtual {v5, v12}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 1128
    .line 1129
    .line 1130
    invoke-virtual {v11, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1131
    .line 1132
    .line 1133
    goto :goto_23

    .line 1134
    :goto_24
    add-int/lit8 v2, v2, 0x1

    .line 1135
    .line 1136
    const/4 v13, 0x0

    .line 1137
    goto :goto_22

    .line 1138
    :cond_2d
    :goto_25
    invoke-static {v4}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 1139
    .line 1140
    .line 1141
    move-result-object v1

    .line 1142
    check-cast v1, Landroidx/databinding/ViewDataBinding;

    .line 1143
    .line 1144
    iget-object v2, v6, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->n:Ljava/util/LinkedHashMap;

    .line 1145
    .line 1146
    invoke-virtual {v2, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1147
    .line 1148
    .line 1149
    move-result-object v1

    .line 1150
    check-cast v1, Lcom/apple/android/music/utils/t0;

    .line 1151
    .line 1152
    if-eqz v1, :cond_34

    .line 1153
    .line 1154
    iget-object v2, v1, Lcom/apple/android/music/utils/t0;->a:Ljava/lang/Object;

    .line 1155
    .line 1156
    check-cast v2, Ljava/lang/Number;

    .line 1157
    .line 1158
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 1159
    .line 1160
    .line 1161
    iget-object v1, v1, Lcom/apple/android/music/utils/t0;->b:Ljava/io/Serializable;

    .line 1162
    .line 1163
    check-cast v1, Ljava/lang/Integer;

    .line 1164
    .line 1165
    sget-object v2, Lcom/apple/android/music/utils/M0;->e:Ljava/util/Set;

    .line 1166
    .line 1167
    sget-object v2, Lcom/apple/android/music/player/A;->j0:Ljava/util/Set;

    .line 1168
    .line 1169
    move-object/from16 v13, v31

    .line 1170
    .line 1171
    invoke-static {v13, v2}, Lcom/apple/android/music/utils/M0$a;->a(Ljava/lang/CharSequence;Ljava/util/Set;)Z

    .line 1172
    .line 1173
    .line 1174
    move-result v2

    .line 1175
    iget-object v3, v10, Lcom/apple/android/music/player/i1$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 1176
    .line 1177
    const-string v5, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsLineKaraokeBinding"

    .line 1178
    .line 1179
    if-nez p5, :cond_2e

    .line 1180
    .line 1181
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1182
    .line 1183
    .line 1184
    check-cast v3, Lq8/o9;

    .line 1185
    .line 1186
    iget-object v3, v3, Lq8/o9;->Y:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 1187
    .line 1188
    :goto_26
    move-object v5, v3

    .line 1189
    goto :goto_27

    .line 1190
    :cond_2e
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1191
    .line 1192
    .line 1193
    check-cast v3, Lq8/o9;

    .line 1194
    .line 1195
    iget-object v3, v3, Lq8/o9;->X:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 1196
    .line 1197
    goto :goto_26

    .line 1198
    :goto_27
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 1199
    .line 1200
    .line 1201
    sget-object v3, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;->TOP:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;

    .line 1202
    .line 1203
    invoke-virtual {v5, v1, v3}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->z(Ljava/lang/Integer;Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;)[Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 1204
    .line 1205
    .line 1206
    move-result-object v3

    .line 1207
    move-object v7, v6

    .line 1208
    move v6, v2

    .line 1209
    move-object v2, v3

    .line 1210
    move-object v3, v7

    .line 1211
    move/from16 v8, p5

    .line 1212
    .line 1213
    move/from16 v7, v24

    .line 1214
    .line 1215
    invoke-virtual/range {v0 .. v9}, Lcom/apple/android/music/player/A;->e0(Ljava/lang/Integer;[Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Ljava/util/List;Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;ZZZI)Ljava/util/ArrayList;

    .line 1216
    .line 1217
    .line 1218
    move-result-object v2

    .line 1219
    move-object v12, v3

    .line 1220
    invoke-virtual {v11, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 1221
    .line 1222
    .line 1223
    if-nez v8, :cond_2f

    .line 1224
    .line 1225
    iget-object v2, v10, Lcom/apple/android/music/player/i1$b;->x:Ljava/lang/String;

    .line 1226
    .line 1227
    goto :goto_28

    .line 1228
    :cond_2f
    iget-object v2, v10, Lcom/apple/android/music/player/A$a;->A:Ljava/lang/String;

    .line 1229
    .line 1230
    :goto_28
    if-nez v8, :cond_30

    .line 1231
    .line 1232
    iget-object v3, v10, Lcom/apple/android/music/player/A$a;->I:Landroid/util/ArrayMap;

    .line 1233
    .line 1234
    goto :goto_29

    .line 1235
    :cond_30
    iget-object v3, v10, Lcom/apple/android/music/player/A$a;->J:Landroid/util/ArrayMap;

    .line 1236
    .line 1237
    :goto_29
    if-eqz v3, :cond_31

    .line 1238
    .line 1239
    iget v4, v12, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->d:I

    .line 1240
    .line 1241
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1242
    .line 1243
    .line 1244
    move-result-object v4

    .line 1245
    invoke-virtual {v3, v4}, Landroid/util/ArrayMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1246
    .line 1247
    .line 1248
    move-result-object v3

    .line 1249
    move-object v13, v3

    .line 1250
    check-cast v13, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 1251
    .line 1252
    move-object v3, v13

    .line 1253
    goto :goto_2a

    .line 1254
    :cond_31
    const/4 v3, 0x0

    .line 1255
    :goto_2a
    iget-boolean v4, v0, Lcom/apple/android/music/player/i1;->e:Z

    .line 1256
    .line 1257
    if-eqz v4, :cond_33

    .line 1258
    .line 1259
    if-eqz v2, :cond_33

    .line 1260
    .line 1261
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 1262
    .line 1263
    .line 1264
    move-result v4

    .line 1265
    if-eqz v4, :cond_32

    .line 1266
    .line 1267
    goto :goto_2b

    .line 1268
    :cond_32
    if-eqz v3, :cond_33

    .line 1269
    .line 1270
    sget-object v4, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;->BOTTOM:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;

    .line 1271
    .line 1272
    invoke-virtual {v5, v1, v4}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->z(Ljava/lang/Integer;Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;)[Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 1273
    .line 1274
    .line 1275
    move-result-object v4

    .line 1276
    move-object v6, v2

    .line 1277
    move-object v2, v4

    .line 1278
    invoke-static {v3, v8}, Lcom/apple/android/music/player/A;->i0(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Z)Ljava/util/List;

    .line 1279
    .line 1280
    .line 1281
    move-result-object v4

    .line 1282
    move-object v7, v6

    .line 1283
    const/4 v6, 0x0

    .line 1284
    invoke-static {v7}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    .line 1285
    .line 1286
    .line 1287
    move-result v7

    .line 1288
    move/from16 v9, p4

    .line 1289
    .line 1290
    invoke-virtual/range {v0 .. v9}, Lcom/apple/android/music/player/A;->e0(Ljava/lang/Integer;[Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Ljava/util/List;Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;ZZZI)Ljava/util/ArrayList;

    .line 1291
    .line 1292
    .line 1293
    move-result-object v0

    .line 1294
    invoke-virtual {v11, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 1295
    .line 1296
    .line 1297
    :cond_33
    :goto_2b
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1298
    .line 1299
    goto :goto_2c

    .line 1300
    :cond_34
    move-object v12, v6

    .line 1301
    :goto_2c
    new-instance v0, Landroid/animation/AnimatorSet;

    .line 1302
    .line 1303
    invoke-direct {v0}, Landroid/animation/AnimatorSet;-><init>()V

    .line 1304
    .line 1305
    .line 1306
    invoke-virtual {v0, v11}, Landroid/animation/AnimatorSet;->playTogether(Ljava/util/Collection;)V

    .line 1307
    .line 1308
    .line 1309
    new-instance v1, Lcom/apple/android/music/player/A$e;

    .line 1310
    .line 1311
    invoke-direct {v1, v12}, Lcom/apple/android/music/player/A$e;-><init>(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;)V

    .line 1312
    .line 1313
    .line 1314
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 1315
    .line 1316
    .line 1317
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->start()V

    .line 1318
    .line 1319
    .line 1320
    if-nez v22, :cond_35

    .line 1321
    .line 1322
    new-instance v14, Ljava/util/TreeSet;

    .line 1323
    .line 1324
    invoke-direct {v14}, Ljava/util/TreeSet;-><init>()V

    .line 1325
    .line 1326
    .line 1327
    move/from16 v11, p2

    .line 1328
    .line 1329
    move-object/from16 v6, v25

    .line 1330
    .line 1331
    invoke-virtual {v6, v11, v14}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 1332
    .line 1333
    .line 1334
    goto :goto_2d

    .line 1335
    :cond_35
    move-object/from16 v14, v22

    .line 1336
    .line 1337
    :goto_2d
    invoke-static/range {p3 .. p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1338
    .line 1339
    .line 1340
    move-result-object v0

    .line 1341
    invoke-interface {v14, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 1342
    .line 1343
    .line 1344
    :cond_36
    return-void

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    :array_1
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    :array_2
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final X(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Ljava/util/List;Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;[I[IZLcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;)V
    .locals 23
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;",
            "Ljava/util/List<",
            "+",
            "Landroidx/databinding/ViewDataBinding;",
            ">;",
            "Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;",
            "[I[IZ",
            "Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;",
            ")V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v4, p1

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v7, p4

    .line 8
    .line 9
    move/from16 v8, p6

    .line 10
    .line 11
    const/4 v9, 0x1

    .line 12
    invoke-static/range {p2 .. p2}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    move-object v5, v1

    .line 17
    check-cast v5, Landroidx/databinding/ViewDataBinding;

    .line 18
    .line 19
    if-eqz v4, :cond_17

    .line 20
    .line 21
    iget-object v1, v4, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->n:Ljava/util/LinkedHashMap;

    .line 22
    .line 23
    if-eqz v1, :cond_17

    .line 24
    .line 25
    invoke-virtual {v1, v5}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Lcom/apple/android/music/utils/t0;

    .line 30
    .line 31
    if-eqz v1, :cond_17

    .line 32
    .line 33
    iget-object v3, v1, Lcom/apple/android/music/utils/t0;->a:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v3, Ljava/lang/Number;

    .line 36
    .line 37
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 38
    .line 39
    .line 40
    move-result v10

    .line 41
    iget-object v1, v1, Lcom/apple/android/music/utils/t0;->b:Ljava/io/Serializable;

    .line 42
    .line 43
    check-cast v1, Ljava/lang/Integer;

    .line 44
    .line 45
    iget-object v3, v0, Lcom/apple/android/music/player/A;->P:[I

    .line 46
    .line 47
    invoke-static {v7, v3}, Ljava/util/Arrays;->equals([I[I)Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-nez v3, :cond_1

    .line 52
    .line 53
    iget-object v3, v0, Lcom/apple/android/music/player/A;->Y:[I

    .line 54
    .line 55
    invoke-static {v7, v3}, Ljava/util/Arrays;->equals([I[I)Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_0

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_0
    const/4 v12, 0x0

    .line 63
    :goto_0
    move-object/from16 v3, p7

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_1
    :goto_1
    move v12, v9

    .line 67
    goto :goto_0

    .line 68
    :goto_2
    invoke-virtual {v2, v1, v3}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->z(Ljava/lang/Integer;Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;)[Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 69
    .line 70
    .line 71
    move-result-object v13

    .line 72
    array-length v14, v13

    .line 73
    const/4 v1, 0x0

    .line 74
    const/4 v15, 0x0

    .line 75
    :goto_3
    if-ge v15, v14, :cond_17

    .line 76
    .line 77
    aget-object v3, v13, v15

    .line 78
    .line 79
    add-int/lit8 v16, v1, 0x1

    .line 80
    .line 81
    array-length v6, v13

    .line 82
    sub-int/2addr v6, v9

    .line 83
    const/high16 v17, 0x40000000    # 2.0f

    .line 84
    .line 85
    const/high16 v18, -0x40800000    # -1.0f

    .line 86
    .line 87
    const/16 v19, 0x0

    .line 88
    .line 89
    const/high16 v20, 0x3f800000    # 1.0f

    .line 90
    .line 91
    move/from16 v21, v9

    .line 92
    .line 93
    const/4 v9, 0x0

    .line 94
    if-ne v1, v6, :cond_13

    .line 95
    .line 96
    invoke-virtual {v2, v10}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    iget v6, v3, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->d:I

    .line 101
    .line 102
    if-ne v10, v6, :cond_8

    .line 103
    .line 104
    instance-of v6, v1, Landroid/view/ViewGroup;

    .line 105
    .line 106
    if-eqz v6, :cond_2

    .line 107
    .line 108
    check-cast v1, Landroid/view/ViewGroup;

    .line 109
    .line 110
    goto :goto_4

    .line 111
    :cond_2
    move-object v1, v9

    .line 112
    :goto_4
    if-eqz v1, :cond_4

    .line 113
    .line 114
    if-eqz v5, :cond_3

    .line 115
    .line 116
    invoke-static {v5}, Lcom/apple/android/music/player/A;->w0(Landroidx/databinding/ViewDataBinding;)Lcom/apple/android/music/common/views/CustomTextView;

    .line 117
    .line 118
    .line 119
    move-result-object v6

    .line 120
    goto :goto_5

    .line 121
    :cond_3
    move-object v6, v9

    .line 122
    :goto_5
    invoke-static {v1, v6}, Lcom/apple/android/music/player/A;->r0(Landroid/view/ViewGroup;Lcom/apple/android/music/common/views/CustomTextView;)Z

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    if-nez v1, :cond_4

    .line 127
    .line 128
    goto :goto_7

    .line 129
    :cond_4
    if-eqz v8, :cond_6

    .line 130
    .line 131
    if-eqz v12, :cond_5

    .line 132
    .line 133
    move/from16 v17, v20

    .line 134
    .line 135
    goto :goto_6

    .line 136
    :cond_5
    move/from16 v17, v18

    .line 137
    .line 138
    goto :goto_6

    .line 139
    :cond_6
    if-eqz v12, :cond_7

    .line 140
    .line 141
    move/from16 v17, v19

    .line 142
    .line 143
    :cond_7
    :goto_6
    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    invoke-virtual {v3, v7, v9, v1}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->b([I[FLjava/lang/Float;)V

    .line 148
    .line 149
    .line 150
    move-object/from16 v2, p5

    .line 151
    .line 152
    goto/16 :goto_f

    .line 153
    .line 154
    :cond_8
    :goto_7
    instance-of v1, v5, Lq8/G9;

    .line 155
    .line 156
    if-eqz v1, :cond_9

    .line 157
    .line 158
    move-object v1, v5

    .line 159
    check-cast v1, Lq8/G9;

    .line 160
    .line 161
    iget-object v1, v1, Lq8/G9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 162
    .line 163
    goto :goto_8

    .line 164
    :cond_9
    instance-of v1, v5, Lq8/E9;

    .line 165
    .line 166
    if-eqz v1, :cond_a

    .line 167
    .line 168
    move-object v1, v5

    .line 169
    check-cast v1, Lq8/E9;

    .line 170
    .line 171
    iget-object v1, v1, Lq8/E9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 172
    .line 173
    goto :goto_8

    .line 174
    :cond_a
    instance-of v1, v5, Lq8/K9;

    .line 175
    .line 176
    if-eqz v1, :cond_b

    .line 177
    .line 178
    move-object v1, v5

    .line 179
    check-cast v1, Lq8/K9;

    .line 180
    .line 181
    iget-object v1, v1, Lq8/K9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 182
    .line 183
    goto :goto_8

    .line 184
    :cond_b
    const-string v1, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordPronunciationBgBinding"

    .line 185
    .line 186
    invoke-static {v5, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    move-object v1, v5

    .line 190
    check-cast v1, Lq8/I9;

    .line 191
    .line 192
    iget-object v1, v1, Lq8/I9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 193
    .line 194
    :goto_8
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 195
    .line 196
    .line 197
    invoke-static {v1, v2}, Lcom/apple/android/music/utils/i1;->z(Lcom/apple/android/music/common/views/CustomTextView;Lcom/google/android/flexbox/FlexboxLayout;)Lkotlin/Pair;

    .line 198
    .line 199
    .line 200
    move-result-object v6

    .line 201
    invoke-virtual {v6}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v17

    .line 205
    check-cast v17, Ljava/lang/Number;

    .line 206
    .line 207
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Number;->intValue()I

    .line 208
    .line 209
    .line 210
    move-result v11

    .line 211
    invoke-virtual {v6}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v6

    .line 215
    check-cast v6, Ljava/lang/Number;

    .line 216
    .line 217
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 218
    .line 219
    .line 220
    int-to-float v6, v11

    .line 221
    invoke-virtual {v2}, Landroid/view/View;->getScaleX()F

    .line 222
    .line 223
    .line 224
    move-result v11

    .line 225
    div-float/2addr v6, v11

    .line 226
    if-nez v8, :cond_c

    .line 227
    .line 228
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 229
    .line 230
    .line 231
    move-result v11

    .line 232
    int-to-float v11, v11

    .line 233
    add-float/2addr v6, v11

    .line 234
    :cond_c
    move v11, v6

    .line 235
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 236
    .line 237
    .line 238
    move-result v6

    .line 239
    invoke-virtual {v2}, Landroid/view/View;->getMeasuredWidth()I

    .line 240
    .line 241
    .line 242
    move-result v9

    .line 243
    invoke-static {v6, v9}, Ljava/lang/Math;->max(II)I

    .line 244
    .line 245
    .line 246
    move-result v6

    .line 247
    int-to-float v9, v6

    .line 248
    iget v6, v0, Lcom/apple/android/music/player/A;->b0:F

    .line 249
    .line 250
    div-float/2addr v6, v9

    .line 251
    move-object/from16 v17, p2

    .line 252
    .line 253
    check-cast v17, Ljava/lang/Iterable;

    .line 254
    .line 255
    invoke-interface/range {v17 .. v17}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 256
    .line 257
    .line 258
    move-result-object v17

    .line 259
    const/4 v0, 0x0

    .line 260
    :goto_9
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    .line 261
    .line 262
    .line 263
    move-result v18

    .line 264
    if-eqz v18, :cond_d

    .line 265
    .line 266
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v18

    .line 270
    move-object/from16 v22, v1

    .line 271
    .line 272
    move-object/from16 v1, v18

    .line 273
    .line 274
    check-cast v1, Landroidx/databinding/ViewDataBinding;

    .line 275
    .line 276
    iget-object v1, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 277
    .line 278
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 279
    .line 280
    .line 281
    move-result v1

    .line 282
    add-int/2addr v0, v1

    .line 283
    move-object/from16 v1, v22

    .line 284
    .line 285
    goto :goto_9

    .line 286
    :cond_d
    move-object/from16 v22, v1

    .line 287
    .line 288
    sget-object v1, Lcom/apple/android/music/utils/i1;->b:Lcom/apple/android/music/utils/i1;

    .line 289
    .line 290
    invoke-virtual/range {v22 .. v22}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 291
    .line 292
    .line 293
    move-result-object v1

    .line 294
    :goto_a
    instance-of v2, v1, Landroid/view/View;

    .line 295
    .line 296
    if-eqz v2, :cond_f

    .line 297
    .line 298
    check-cast v1, Landroid/view/View;

    .line 299
    .line 300
    sget-object v2, Landroidx/databinding/g;->a:Landroidx/databinding/DataBinderMapperImpl;

    .line 301
    .line 302
    invoke-static {v1}, Landroidx/databinding/ViewDataBinding;->o(Landroid/view/View;)Landroidx/databinding/ViewDataBinding;

    .line 303
    .line 304
    .line 305
    move-result-object v2

    .line 306
    move-object/from16 v17, v1

    .line 307
    .line 308
    instance-of v1, v2, Lq8/y9;

    .line 309
    .line 310
    if-eqz v1, :cond_e

    .line 311
    .line 312
    goto :goto_b

    .line 313
    :cond_e
    invoke-virtual/range {v17 .. v17}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 314
    .line 315
    .line 316
    move-result-object v1

    .line 317
    goto :goto_a

    .line 318
    :cond_f
    const/4 v2, 0x0

    .line 319
    :goto_b
    check-cast v2, Lq8/y9;

    .line 320
    .line 321
    if-eqz v2, :cond_10

    .line 322
    .line 323
    iget-object v1, v2, Lq8/y9;->X:Landroid/widget/LinearLayout;

    .line 324
    .line 325
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 326
    .line 327
    .line 328
    move-result v1

    .line 329
    if-ge v0, v1, :cond_10

    .line 330
    .line 331
    move-object/from16 v2, p3

    .line 332
    .line 333
    move v1, v6

    .line 334
    move/from16 v6, v21

    .line 335
    .line 336
    goto :goto_c

    .line 337
    :cond_10
    move-object/from16 v2, p3

    .line 338
    .line 339
    move v1, v6

    .line 340
    const/4 v6, 0x0

    .line 341
    :goto_c
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/player/A;->d0(FLcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Landroidx/databinding/ViewDataBinding;Z)F

    .line 342
    .line 343
    .line 344
    move-result v0

    .line 345
    div-float/2addr v11, v9

    .line 346
    add-float/2addr v11, v0

    .line 347
    cmpg-float v0, v11, v19

    .line 348
    .line 349
    if-nez v0, :cond_11

    .line 350
    .line 351
    invoke-static {v8}, Lcom/apple/android/music/player/A;->n0(Z)[F

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    goto :goto_d

    .line 356
    :cond_11
    cmpg-float v0, v11, v20

    .line 357
    .line 358
    if-nez v0, :cond_12

    .line 359
    .line 360
    invoke-static {v8}, Lcom/apple/android/music/player/A;->l0(Z)[F

    .line 361
    .line 362
    .line 363
    move-result-object v0

    .line 364
    goto :goto_d

    .line 365
    :cond_12
    invoke-static {v11, v1, v8}, Lcom/apple/android/music/player/A;->m0(FFZ)[F

    .line 366
    .line 367
    .line 368
    move-result-object v0

    .line 369
    :goto_d
    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 370
    .line 371
    .line 372
    move-result-object v1

    .line 373
    move-object/from16 v2, p5

    .line 374
    .line 375
    invoke-virtual {v3, v2, v0, v1}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->b([I[FLjava/lang/Float;)V

    .line 376
    .line 377
    .line 378
    goto :goto_f

    .line 379
    :cond_13
    move-object/from16 v2, p5

    .line 380
    .line 381
    if-eqz v8, :cond_15

    .line 382
    .line 383
    if-eqz v12, :cond_14

    .line 384
    .line 385
    move/from16 v17, v20

    .line 386
    .line 387
    goto :goto_e

    .line 388
    :cond_14
    move/from16 v17, v18

    .line 389
    .line 390
    goto :goto_e

    .line 391
    :cond_15
    if-eqz v12, :cond_16

    .line 392
    .line 393
    move/from16 v17, v19

    .line 394
    .line 395
    :cond_16
    :goto_e
    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 396
    .line 397
    .line 398
    move-result-object v0

    .line 399
    const/4 v1, 0x0

    .line 400
    invoke-virtual {v3, v7, v1, v0}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->b([I[FLjava/lang/Float;)V

    .line 401
    .line 402
    .line 403
    :goto_f
    add-int/lit8 v15, v15, 0x1

    .line 404
    .line 405
    move-object/from16 v0, p0

    .line 406
    .line 407
    move-object/from16 v4, p1

    .line 408
    .line 409
    move-object/from16 v2, p3

    .line 410
    .line 411
    move/from16 v1, v16

    .line 412
    .line 413
    move/from16 v9, v21

    .line 414
    .line 415
    goto/16 :goto_3

    .line 416
    .line 417
    :cond_17
    return-void
.end method

.method public final Y(Lq8/m9;ZZ)V
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p3

    .line 8
    .line 9
    const/4 v5, 0x1

    .line 10
    const/4 v6, 0x2

    .line 11
    iget-object v7, v0, Lcom/apple/android/music/player/A;->N:Landroid/animation/ValueAnimator;

    .line 12
    .line 13
    if-eqz v7, :cond_0

    .line 14
    .line 15
    invoke-virtual {v7}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 16
    .line 17
    .line 18
    move-result v9

    .line 19
    invoke-virtual {v7}, Landroid/animation/ValueAnimator;->getDuration()J

    .line 20
    .line 21
    .line 22
    move-result-wide v10

    .line 23
    long-to-float v7, v10

    .line 24
    mul-float/2addr v9, v7

    .line 25
    invoke-static {v9}, Lqi/a;->b(F)I

    .line 26
    .line 27
    .line 28
    move-result v7

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v7, 0x0

    .line 31
    :goto_0
    iget v9, v0, Lcom/apple/android/music/player/A;->E:I

    .line 32
    .line 33
    sub-int/2addr v9, v7

    .line 34
    if-gez v9, :cond_1

    .line 35
    .line 36
    goto/16 :goto_18

    .line 37
    .line 38
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/player/A;->w()V

    .line 39
    .line 40
    .line 41
    iget-object v10, v1, Lq8/m9;->X:Landroid/widget/ImageView;

    .line 42
    .line 43
    iget-object v11, v1, Lq8/m9;->Y:Landroid/widget/ImageView;

    .line 44
    .line 45
    iget-object v12, v1, Lq8/m9;->Z:Landroid/widget/ImageView;

    .line 46
    .line 47
    filled-new-array {v10, v11, v12}, [Landroid/widget/ImageView;

    .line 48
    .line 49
    .line 50
    move-result-object v10

    .line 51
    invoke-static {v10}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 52
    .line 53
    .line 54
    move-result-object v10

    .line 55
    invoke-virtual {v10}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 56
    .line 57
    .line 58
    move-result-object v11

    .line 59
    :goto_1
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 60
    .line 61
    .line 62
    move-result v12

    .line 63
    iget v13, v0, Lcom/apple/android/music/player/A;->I:I

    .line 64
    .line 65
    if-eqz v12, :cond_2

    .line 66
    .line 67
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v12

    .line 71
    const-string v14, "next(...)"

    .line 72
    .line 73
    invoke-static {v12, v14}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    check-cast v12, Landroid/widget/ImageView;

    .line 77
    .line 78
    invoke-static {v13}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 79
    .line 80
    .line 81
    move-result-object v13

    .line 82
    invoke-virtual {v12, v13}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_2
    if-eqz v2, :cond_3

    .line 87
    .line 88
    invoke-static {v10}, Ljava/util/Collections;->reverse(Ljava/util/List;)V

    .line 89
    .line 90
    .line 91
    :cond_3
    new-instance v11, Ljava/util/ArrayList;

    .line 92
    .line 93
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 94
    .line 95
    .line 96
    iget v12, v0, Lcom/apple/android/music/player/A;->E:I

    .line 97
    .line 98
    add-int/lit16 v12, v12, 0x2ee

    .line 99
    .line 100
    int-to-float v12, v12

    .line 101
    const/high16 v14, 0x40400000    # 3.0f

    .line 102
    .line 103
    div-float/2addr v12, v14

    .line 104
    invoke-static {v12}, Lqi/a;->b(F)I

    .line 105
    .line 106
    .line 107
    move-result v12

    .line 108
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 109
    .line 110
    .line 111
    move-result v14

    .line 112
    move/from16 v16, v12

    .line 113
    .line 114
    const/4 v15, 0x0

    .line 115
    const/16 v17, 0x0

    .line 116
    .line 117
    :goto_2
    if-ge v15, v14, :cond_9

    .line 118
    .line 119
    if-eqz v15, :cond_5

    .line 120
    .line 121
    if-eq v15, v5, :cond_4

    .line 122
    .line 123
    mul-int/lit8 v16, v12, 0x2

    .line 124
    .line 125
    move/from16 v18, v5

    .line 126
    .line 127
    iget v5, v0, Lcom/apple/android/music/player/A;->E:I

    .line 128
    .line 129
    sub-int v5, v5, v16

    .line 130
    .line 131
    move v4, v5

    .line 132
    move/from16 v5, v16

    .line 133
    .line 134
    goto :goto_3

    .line 135
    :cond_4
    move/from16 v18, v5

    .line 136
    .line 137
    move v5, v12

    .line 138
    move/from16 v4, v16

    .line 139
    .line 140
    goto :goto_3

    .line 141
    :cond_5
    move/from16 v18, v5

    .line 142
    .line 143
    move/from16 v4, v16

    .line 144
    .line 145
    move/from16 v5, v17

    .line 146
    .line 147
    :goto_3
    add-int v19, v5, v4

    .line 148
    .line 149
    invoke-virtual {v10, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v8

    .line 153
    const-string v6, "get(...)"

    .line 154
    .line 155
    invoke-static {v8, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    check-cast v8, Landroid/widget/ImageView;

    .line 159
    .line 160
    sub-int v19, v19, v7

    .line 161
    .line 162
    iget v6, v0, Lcom/apple/android/music/player/A;->H:I

    .line 163
    .line 164
    if-lez v19, :cond_7

    .line 165
    .line 166
    if-ge v5, v7, :cond_6

    .line 167
    .line 168
    sub-int v5, v7, v5

    .line 169
    .line 170
    int-to-float v5, v5

    .line 171
    move/from16 v22, v5

    .line 172
    .line 173
    int-to-float v5, v4

    .line 174
    div-float v5, v22, v5

    .line 175
    .line 176
    move/from16 v22, v7

    .line 177
    .line 178
    move/from16 v7, v19

    .line 179
    .line 180
    move/from16 v19, v5

    .line 181
    .line 182
    move/from16 v5, v17

    .line 183
    .line 184
    :goto_4
    move-object/from16 v23, v10

    .line 185
    .line 186
    goto :goto_5

    .line 187
    :cond_6
    sub-int/2addr v5, v7

    .line 188
    move/from16 v22, v7

    .line 189
    .line 190
    const/16 v19, 0x0

    .line 191
    .line 192
    move v7, v4

    .line 193
    goto :goto_4

    .line 194
    :goto_5
    int-to-float v10, v4

    .line 195
    move/from16 v24, v4

    .line 196
    .line 197
    int-to-float v4, v12

    .line 198
    div-float/2addr v10, v4

    .line 199
    move/from16 v25, v10

    .line 200
    .line 201
    const/4 v4, 0x2

    .line 202
    new-array v10, v4, [F

    .line 203
    .line 204
    aput v19, v10, v17

    .line 205
    .line 206
    aput v25, v10, v18

    .line 207
    .line 208
    invoke-static {v10}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 209
    .line 210
    .line 211
    move-result-object v4

    .line 212
    move/from16 v19, v9

    .line 213
    .line 214
    int-to-long v9, v5

    .line 215
    invoke-virtual {v4, v9, v10}, Landroid/animation/ValueAnimator;->setStartDelay(J)V

    .line 216
    .line 217
    .line 218
    int-to-long v9, v7

    .line 219
    invoke-virtual {v4, v9, v10}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 220
    .line 221
    .line 222
    new-instance v5, Landroid/view/animation/PathInterpolator;

    .line 223
    .line 224
    const/high16 v7, 0x3e800000    # 0.25f

    .line 225
    .line 226
    const v9, 0x3f147ae1    # 0.58f

    .line 227
    .line 228
    .line 229
    move/from16 v20, v12

    .line 230
    .line 231
    const/4 v10, 0x0

    .line 232
    const/high16 v12, 0x3f800000    # 1.0f

    .line 233
    .line 234
    invoke-direct {v5, v10, v7, v12, v9}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v4, v5}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 238
    .line 239
    .line 240
    new-instance v5, Lcom/apple/android/music/player/A$n;

    .line 241
    .line 242
    invoke-direct {v5, v13, v6, v8}, Lcom/apple/android/music/player/A$n;-><init>(IILandroid/widget/ImageView;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v4, v5}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {v11, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    invoke-virtual/range {v23 .. v23}, Ljava/util/ArrayList;->size()I

    .line 252
    .line 253
    .line 254
    move-result v4

    .line 255
    add-int/lit8 v4, v4, -0x1

    .line 256
    .line 257
    if-ne v15, v4, :cond_8

    .line 258
    .line 259
    const/4 v4, 0x2

    .line 260
    new-array v5, v4, [F

    .line 261
    .line 262
    aput v25, v5, v17

    .line 263
    .line 264
    aput v12, v5, v18

    .line 265
    .line 266
    invoke-static {v5}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 267
    .line 268
    .line 269
    move-result-object v4

    .line 270
    const-wide/16 v9, 0x2ee

    .line 271
    .line 272
    invoke-virtual {v4, v9, v10}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 273
    .line 274
    .line 275
    new-instance v5, Landroid/view/animation/LinearInterpolator;

    .line 276
    .line 277
    invoke-direct {v5}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v4, v5}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 281
    .line 282
    .line 283
    new-instance v5, Lcom/apple/android/music/player/A$j;

    .line 284
    .line 285
    invoke-direct {v5, v13, v6, v8}, Lcom/apple/android/music/player/A$j;-><init>(IILandroid/widget/ImageView;)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v4, v5}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 289
    .line 290
    .line 291
    new-instance v5, Lcom/apple/android/music/player/A$k;

    .line 292
    .line 293
    invoke-direct {v5, v0}, Lcom/apple/android/music/player/A$k;-><init>(Lcom/apple/android/music/player/A;)V

    .line 294
    .line 295
    .line 296
    invoke-virtual {v4, v5}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 297
    .line 298
    .line 299
    iput-object v4, v0, Lcom/apple/android/music/player/A;->M:Landroid/animation/ValueAnimator;

    .line 300
    .line 301
    goto :goto_6

    .line 302
    :cond_7
    move/from16 v24, v4

    .line 303
    .line 304
    move/from16 v22, v7

    .line 305
    .line 306
    move/from16 v19, v9

    .line 307
    .line 308
    move-object/from16 v23, v10

    .line 309
    .line 310
    move/from16 v20, v12

    .line 311
    .line 312
    invoke-static {v6}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 313
    .line 314
    .line 315
    move-result-object v4

    .line 316
    invoke-virtual {v8, v4}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 317
    .line 318
    .line 319
    :cond_8
    :goto_6
    add-int/lit8 v15, v15, 0x1

    .line 320
    .line 321
    move/from16 v5, v18

    .line 322
    .line 323
    move/from16 v9, v19

    .line 324
    .line 325
    move/from16 v12, v20

    .line 326
    .line 327
    move/from16 v7, v22

    .line 328
    .line 329
    move-object/from16 v10, v23

    .line 330
    .line 331
    move/from16 v16, v24

    .line 332
    .line 333
    const/4 v6, 0x2

    .line 334
    goto/16 :goto_2

    .line 335
    .line 336
    :cond_9
    move/from16 v18, v5

    .line 337
    .line 338
    move/from16 v19, v9

    .line 339
    .line 340
    iget-object v4, v0, Lcom/apple/android/music/player/A;->N:Landroid/animation/ValueAnimator;

    .line 341
    .line 342
    if-nez v4, :cond_a

    .line 343
    .line 344
    const/4 v4, 0x2

    .line 345
    new-array v5, v4, [F

    .line 346
    .line 347
    fill-array-data v5, :array_0

    .line 348
    .line 349
    .line 350
    invoke-static {v5}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 351
    .line 352
    .line 353
    move-result-object v4

    .line 354
    iget v5, v0, Lcom/apple/android/music/player/A;->E:I

    .line 355
    .line 356
    int-to-long v5, v5

    .line 357
    invoke-virtual {v4, v5, v6}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 358
    .line 359
    .line 360
    new-instance v5, Landroid/view/animation/LinearInterpolator;

    .line 361
    .line 362
    invoke-direct {v5}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 363
    .line 364
    .line 365
    invoke-virtual {v4, v5}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 366
    .line 367
    .line 368
    invoke-virtual {v4}, Landroid/animation/ValueAnimator;->start()V

    .line 369
    .line 370
    .line 371
    iput-object v4, v0, Lcom/apple/android/music/player/A;->N:Landroid/animation/ValueAnimator;

    .line 372
    .line 373
    :cond_a
    iget-object v1, v1, Lq8/m9;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 374
    .line 375
    const-string v4, "lyricsInstrumentalRoot"

    .line 376
    .line 377
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 378
    .line 379
    .line 380
    invoke-virtual {v1}, Landroid/view/View;->isLaidOut()Z

    .line 381
    .line 382
    .line 383
    move-result v4

    .line 384
    if-eqz v4, :cond_1c

    .line 385
    .line 386
    invoke-virtual {v1}, Landroid/view/View;->isLayoutRequested()Z

    .line 387
    .line 388
    .line 389
    move-result v4

    .line 390
    if-nez v4, :cond_1c

    .line 391
    .line 392
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 393
    .line 394
    .line 395
    move-result v4

    .line 396
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 397
    .line 398
    .line 399
    move-result-object v5

    .line 400
    instance-of v6, v5, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 401
    .line 402
    const/4 v7, 0x0

    .line 403
    if-eqz v6, :cond_b

    .line 404
    .line 405
    check-cast v5, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 406
    .line 407
    goto :goto_7

    .line 408
    :cond_b
    move-object v5, v7

    .line 409
    :goto_7
    if-eqz v5, :cond_c

    .line 410
    .line 411
    iget v5, v5, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 412
    .line 413
    goto :goto_8

    .line 414
    :cond_c
    move/from16 v5, v17

    .line 415
    .line 416
    :goto_8
    sub-int/2addr v4, v5

    .line 417
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 418
    .line 419
    .line 420
    move-result-object v5

    .line 421
    instance-of v6, v5, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 422
    .line 423
    if-eqz v6, :cond_d

    .line 424
    .line 425
    check-cast v5, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 426
    .line 427
    goto :goto_9

    .line 428
    :cond_d
    move-object v5, v7

    .line 429
    :goto_9
    if-eqz v5, :cond_e

    .line 430
    .line 431
    iget v5, v5, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 432
    .line 433
    goto :goto_a

    .line 434
    :cond_e
    move/from16 v5, v17

    .line 435
    .line 436
    :goto_a
    sub-int/2addr v4, v5

    .line 437
    invoke-virtual {v1}, Landroid/view/View;->getPaddingTop()I

    .line 438
    .line 439
    .line 440
    move-result v5

    .line 441
    sub-int/2addr v4, v5

    .line 442
    invoke-virtual {v1}, Landroid/view/View;->getPaddingBottom()I

    .line 443
    .line 444
    .line 445
    move-result v5

    .line 446
    sub-int/2addr v4, v5

    .line 447
    if-nez v2, :cond_14

    .line 448
    .line 449
    if-eqz v3, :cond_11

    .line 450
    .line 451
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 452
    .line 453
    .line 454
    move-result-object v2

    .line 455
    instance-of v3, v2, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 456
    .line 457
    if-eqz v3, :cond_f

    .line 458
    .line 459
    check-cast v2, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 460
    .line 461
    goto :goto_b

    .line 462
    :cond_f
    move-object v2, v7

    .line 463
    :goto_b
    if-eqz v2, :cond_10

    .line 464
    .line 465
    iget v2, v2, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 466
    .line 467
    goto :goto_c

    .line 468
    :cond_10
    move/from16 v2, v17

    .line 469
    .line 470
    :goto_c
    invoke-virtual {v1}, Landroid/view/View;->getPaddingLeft()I

    .line 471
    .line 472
    .line 473
    move-result v3

    .line 474
    :goto_d
    add-int/2addr v3, v2

    .line 475
    goto :goto_15

    .line 476
    :cond_11
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 477
    .line 478
    .line 479
    move-result v2

    .line 480
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 481
    .line 482
    .line 483
    move-result-object v3

    .line 484
    instance-of v5, v3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 485
    .line 486
    if-eqz v5, :cond_12

    .line 487
    .line 488
    check-cast v3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 489
    .line 490
    goto :goto_e

    .line 491
    :cond_12
    move-object v3, v7

    .line 492
    :goto_e
    if-eqz v3, :cond_13

    .line 493
    .line 494
    iget v3, v3, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 495
    .line 496
    goto :goto_f

    .line 497
    :cond_13
    move/from16 v3, v17

    .line 498
    .line 499
    :goto_f
    sub-int/2addr v2, v3

    .line 500
    invoke-virtual {v1}, Landroid/view/View;->getPaddingRight()I

    .line 501
    .line 502
    .line 503
    move-result v3

    .line 504
    :goto_10
    sub-int v3, v2, v3

    .line 505
    .line 506
    goto :goto_15

    .line 507
    :cond_14
    if-eqz v3, :cond_17

    .line 508
    .line 509
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 510
    .line 511
    .line 512
    move-result v2

    .line 513
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 514
    .line 515
    .line 516
    move-result-object v3

    .line 517
    instance-of v5, v3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 518
    .line 519
    if-eqz v5, :cond_15

    .line 520
    .line 521
    check-cast v3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 522
    .line 523
    goto :goto_11

    .line 524
    :cond_15
    move-object v3, v7

    .line 525
    :goto_11
    if-eqz v3, :cond_16

    .line 526
    .line 527
    iget v3, v3, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 528
    .line 529
    goto :goto_12

    .line 530
    :cond_16
    move/from16 v3, v17

    .line 531
    .line 532
    :goto_12
    sub-int/2addr v2, v3

    .line 533
    invoke-virtual {v1}, Landroid/view/View;->getPaddingRight()I

    .line 534
    .line 535
    .line 536
    move-result v3

    .line 537
    goto :goto_10

    .line 538
    :cond_17
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 539
    .line 540
    .line 541
    move-result-object v2

    .line 542
    instance-of v3, v2, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 543
    .line 544
    if-eqz v3, :cond_18

    .line 545
    .line 546
    check-cast v2, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 547
    .line 548
    goto :goto_13

    .line 549
    :cond_18
    move-object v2, v7

    .line 550
    :goto_13
    if-eqz v2, :cond_19

    .line 551
    .line 552
    iget v2, v2, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 553
    .line 554
    goto :goto_14

    .line 555
    :cond_19
    move/from16 v2, v17

    .line 556
    .line 557
    :goto_14
    invoke-virtual {v1}, Landroid/view/View;->getPaddingLeft()I

    .line 558
    .line 559
    .line 560
    move-result v3

    .line 561
    goto :goto_d

    .line 562
    :goto_15
    int-to-float v2, v3

    .line 563
    invoke-virtual {v1, v2}, Landroid/view/View;->setPivotX(F)V

    .line 564
    .line 565
    .line 566
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 567
    .line 568
    .line 569
    move-result-object v2

    .line 570
    instance-of v3, v2, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 571
    .line 572
    if-eqz v3, :cond_1a

    .line 573
    .line 574
    move-object v7, v2

    .line 575
    check-cast v7, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 576
    .line 577
    :cond_1a
    if-eqz v7, :cond_1b

    .line 578
    .line 579
    iget v2, v7, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 580
    .line 581
    goto :goto_16

    .line 582
    :cond_1b
    move/from16 v2, v17

    .line 583
    .line 584
    :goto_16
    invoke-virtual {v1}, Landroid/view/View;->getPaddingTop()I

    .line 585
    .line 586
    .line 587
    move-result v3

    .line 588
    add-int/2addr v3, v2

    .line 589
    int-to-float v2, v3

    .line 590
    int-to-float v3, v4

    .line 591
    const/high16 v4, 0x40000000    # 2.0f

    .line 592
    .line 593
    div-float/2addr v3, v4

    .line 594
    add-float/2addr v3, v2

    .line 595
    invoke-virtual {v1, v3}, Landroid/view/View;->setPivotY(F)V

    .line 596
    .line 597
    .line 598
    goto :goto_17

    .line 599
    :cond_1c
    new-instance v4, Lcom/apple/android/music/player/A$i;

    .line 600
    .line 601
    invoke-direct {v4, v2, v3}, Lcom/apple/android/music/player/A$i;-><init>(ZZ)V

    .line 602
    .line 603
    .line 604
    invoke-virtual {v1, v4}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 605
    .line 606
    .line 607
    :goto_17
    sget-object v2, Landroid/view/View;->SCALE_X:Landroid/util/Property;

    .line 608
    .line 609
    invoke-virtual {v1}, Landroid/view/View;->getScaleX()F

    .line 610
    .line 611
    .line 612
    move-result v3

    .line 613
    const v4, 0x3f99999a    # 1.2f

    .line 614
    .line 615
    .line 616
    const/4 v5, 0x3

    .line 617
    new-array v6, v5, [F

    .line 618
    .line 619
    aput v3, v6, v17

    .line 620
    .line 621
    aput v4, v6, v18

    .line 622
    .line 623
    const/high16 v16, 0x3f800000    # 1.0f

    .line 624
    .line 625
    const/16 v21, 0x2

    .line 626
    .line 627
    aput v16, v6, v21

    .line 628
    .line 629
    invoke-static {v2, v6}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    .line 630
    .line 631
    .line 632
    move-result-object v2

    .line 633
    sget-object v3, Landroid/view/View;->SCALE_Y:Landroid/util/Property;

    .line 634
    .line 635
    invoke-virtual {v1}, Landroid/view/View;->getScaleY()F

    .line 636
    .line 637
    .line 638
    move-result v6

    .line 639
    new-array v5, v5, [F

    .line 640
    .line 641
    aput v6, v5, v17

    .line 642
    .line 643
    aput v4, v5, v18

    .line 644
    .line 645
    aput v16, v5, v21

    .line 646
    .line 647
    invoke-static {v3, v5}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    .line 648
    .line 649
    .line 650
    move-result-object v3

    .line 651
    filled-new-array {v2, v3}, [Landroid/animation/PropertyValuesHolder;

    .line 652
    .line 653
    .line 654
    move-result-object v2

    .line 655
    invoke-static {v1, v2}, Landroid/animation/ObjectAnimator;->ofPropertyValuesHolder(Ljava/lang/Object;[Landroid/animation/PropertyValuesHolder;)Landroid/animation/ObjectAnimator;

    .line 656
    .line 657
    .line 658
    move-result-object v1

    .line 659
    new-instance v2, LX9/a;

    .line 660
    .line 661
    invoke-direct {v2}, LX9/a;-><init>()V

    .line 662
    .line 663
    .line 664
    invoke-virtual {v1, v2}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 665
    .line 666
    .line 667
    const-wide/16 v2, 0xfa0

    .line 668
    .line 669
    invoke-virtual {v1, v2, v3}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 670
    .line 671
    .line 672
    const-wide/16 v2, 0x0

    .line 673
    .line 674
    invoke-virtual {v1, v2, v3}, Landroid/animation/Animator;->setStartDelay(J)V

    .line 675
    .line 676
    .line 677
    move/from16 v2, v18

    .line 678
    .line 679
    invoke-virtual {v1, v2}, Landroid/animation/ValueAnimator;->setRepeatMode(I)V

    .line 680
    .line 681
    .line 682
    new-instance v2, Lcom/apple/android/music/player/A$m;

    .line 683
    .line 684
    invoke-direct {v2}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 685
    .line 686
    .line 687
    invoke-virtual {v1, v2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 688
    .line 689
    .line 690
    invoke-virtual {v1}, Landroid/animation/Animator;->getDuration()J

    .line 691
    .line 692
    .line 693
    move-result-wide v2

    .line 694
    invoke-virtual {v1}, Landroid/animation/Animator;->getStartDelay()J

    .line 695
    .line 696
    .line 697
    move-result-wide v4

    .line 698
    add-long/2addr v4, v2

    .line 699
    long-to-int v2, v4

    .line 700
    div-int v9, v19, v2

    .line 701
    .line 702
    if-lez v9, :cond_1d

    .line 703
    .line 704
    move/from16 v2, v19

    .line 705
    .line 706
    int-to-float v2, v2

    .line 707
    int-to-float v3, v9

    .line 708
    div-float/2addr v2, v3

    .line 709
    float-to-long v2, v2

    .line 710
    invoke-virtual {v1, v2, v3}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 711
    .line 712
    .line 713
    add-int/lit8 v9, v9, -0x1

    .line 714
    .line 715
    invoke-virtual {v1, v9}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 716
    .line 717
    .line 718
    invoke-virtual {v11, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 719
    .line 720
    .line 721
    :cond_1d
    new-instance v1, Landroid/animation/AnimatorSet;

    .line 722
    .line 723
    invoke-direct {v1}, Landroid/animation/AnimatorSet;-><init>()V

    .line 724
    .line 725
    .line 726
    invoke-virtual {v1, v11}, Landroid/animation/AnimatorSet;->playTogether(Ljava/util/Collection;)V

    .line 727
    .line 728
    .line 729
    new-instance v2, Lcom/apple/android/music/player/A$l;

    .line 730
    .line 731
    invoke-direct {v2, v0}, Lcom/apple/android/music/player/A$l;-><init>(Lcom/apple/android/music/player/A;)V

    .line 732
    .line 733
    .line 734
    invoke-virtual {v1, v2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 735
    .line 736
    .line 737
    invoke-virtual {v1}, Landroid/animation/AnimatorSet;->start()V

    .line 738
    .line 739
    .line 740
    iput-object v1, v0, Lcom/apple/android/music/player/A;->L:Landroid/animation/AnimatorSet;

    .line 741
    .line 742
    iget-object v0, v0, Lcom/apple/android/music/player/A;->l:Lcom/apple/android/music/player/e1;

    .line 743
    .line 744
    iget-object v0, v0, Lcom/apple/android/music/player/e1;->V:Lcom/apple/android/music/player/Y0;

    .line 745
    .line 746
    iget v0, v0, Lcom/apple/android/music/player/Y0;->d:I

    .line 747
    .line 748
    const/4 v4, 0x2

    .line 749
    if-ne v0, v4, :cond_1e

    .line 750
    .line 751
    invoke-virtual {v1}, Landroid/animation/AnimatorSet;->pause()V

    .line 752
    .line 753
    .line 754
    :cond_1e
    :goto_18
    return-void

    .line 755
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final Z(Lcom/apple/android/music/player/A$a;I)V
    .locals 2

    .line 1
    iget-object v0, p1, Lcom/apple/android/music/player/i1$b;->y:Ljava/util/LinkedHashSet;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/player/i1;->h:Ljava/lang/String;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-boolean v0, p0, Lcom/apple/android/music/player/A;->A:Z

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/player/A;->q0()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/A;->j0(Lcom/apple/android/music/player/A$a;I)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final a0(ILcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;)I
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/A;->d0:Landroid/util/SparseArray;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$a;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, v0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$a;->b:Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    sget-object v1, Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;->Person:Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    const/4 v3, 0x1

    .line 21
    if-eq v0, v1, :cond_1

    .line 22
    .line 23
    move v4, v3

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move v4, v2

    .line 26
    :goto_1
    if-ne v0, v1, :cond_2

    .line 27
    .line 28
    iget v0, p0, Lcom/apple/android/music/player/A;->e0:I

    .line 29
    .line 30
    if-le v0, v3, :cond_2

    .line 31
    .line 32
    move v0, v3

    .line 33
    goto :goto_2

    .line 34
    :cond_2
    move v0, v2

    .line 35
    :goto_2
    invoke-virtual {p2}, Lcom/google/android/flexbox/FlexboxLayout;->getFlexDirection()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_3

    .line 40
    .line 41
    invoke-virtual {p2}, Lcom/google/android/flexbox/FlexboxLayout;->getJustifyContent()I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-nez v1, :cond_3

    .line 46
    .line 47
    move v1, v3

    .line 48
    goto :goto_3

    .line 49
    :cond_3
    move v1, v2

    .line 50
    :goto_3
    invoke-virtual {p2}, Lcom/google/android/flexbox/FlexboxLayout;->getFlexDirection()I

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    if-ne v5, v3, :cond_4

    .line 55
    .line 56
    invoke-virtual {p2}, Lcom/google/android/flexbox/FlexboxLayout;->getJustifyContent()I

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    if-ne v5, v3, :cond_4

    .line 61
    .line 62
    move v2, v3

    .line 63
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/player/A;->g0()Z

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    if-eqz v3, :cond_8

    .line 68
    .line 69
    if-nez v4, :cond_5

    .line 70
    .line 71
    if-eqz v0, :cond_8

    .line 72
    .line 73
    :cond_5
    if-nez v1, :cond_7

    .line 74
    .line 75
    if-eqz v2, :cond_6

    .line 76
    .line 77
    goto :goto_4

    .line 78
    :cond_6
    iget v3, p0, Lcom/apple/android/music/player/A;->V:I

    .line 79
    .line 80
    goto :goto_5

    .line 81
    :cond_7
    :goto_4
    iget v3, p0, Lcom/apple/android/music/player/A;->U:I

    .line 82
    .line 83
    goto :goto_5

    .line 84
    :cond_8
    iget v3, p0, Lcom/apple/android/music/player/A;->T:I

    .line 85
    .line 86
    :goto_5
    if-gtz v3, :cond_d

    .line 87
    .line 88
    invoke-virtual {p2}, Landroid/view/View;->getPaddingStart()I

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    invoke-virtual {p2}, Landroid/view/View;->getPaddingEnd()I

    .line 93
    .line 94
    .line 95
    move-result v5

    .line 96
    add-int/2addr v5, v3

    .line 97
    int-to-float v3, v5

    .line 98
    invoke-virtual {p0}, Lcom/apple/android/music/player/A;->g0()Z

    .line 99
    .line 100
    .line 101
    move-result v5

    .line 102
    if-eqz v5, :cond_a

    .line 103
    .line 104
    if-nez v4, :cond_9

    .line 105
    .line 106
    if-eqz v0, :cond_a

    .line 107
    .line 108
    :cond_9
    invoke-virtual {p2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    sget-object v4, Lm2/g;->a:Ljava/lang/ThreadLocal;

    .line 113
    .line 114
    const v4, 0x7f070211

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getFloat(I)F

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    goto :goto_6

    .line 122
    :cond_a
    const/high16 v0, 0x3f800000    # 1.0f

    .line 123
    .line 124
    :goto_6
    mul-float/2addr v3, v0

    .line 125
    invoke-virtual {p2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    const-string v0, "getResources(...)"

    .line 130
    .line 131
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p0, p2, p1}, Lcom/apple/android/music/player/A;->o0(Landroid/content/res/Resources;I)F

    .line 135
    .line 136
    .line 137
    move-result p0

    .line 138
    add-float/2addr p0, v3

    .line 139
    if-nez v1, :cond_c

    .line 140
    .line 141
    if-eqz v2, :cond_b

    .line 142
    .line 143
    goto :goto_7

    .line 144
    :cond_b
    float-to-int p0, p0

    .line 145
    return p0

    .line 146
    :cond_c
    :goto_7
    invoke-static {p0}, Lqi/a;->b(F)I

    .line 147
    .line 148
    .line 149
    move-result p0

    .line 150
    return p0

    .line 151
    :cond_d
    return v3
.end method

.method public final b0(Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;Ljava/lang/String;Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;I)Landroid/util/ArrayMap;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p4

    .line 6
    .line 7
    const v3, 0x7f0d041f

    .line 8
    .line 9
    .line 10
    const/4 v5, 0x1

    .line 11
    if-eq v2, v3, :cond_0

    .line 12
    .line 13
    move v12, v5

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v12, 0x0

    .line 16
    :goto_0
    new-instance v3, Landroid/util/ArrayMap;

    .line 17
    .line 18
    invoke-direct {v3}, Landroid/util/ArrayMap;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/flexbox/FlexboxLayout;->getFlexDirection()I

    .line 22
    .line 23
    .line 24
    move-result v6

    .line 25
    if-ne v6, v5, :cond_1

    .line 26
    .line 27
    move v6, v5

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    const/4 v6, 0x0

    .line 30
    :goto_1
    invoke-static/range {p2 .. p2}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result v7

    .line 34
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/flexbox/FlexboxLayout;->getFlexDirection()I

    .line 35
    .line 36
    .line 37
    move-result v8

    .line 38
    if-nez v8, :cond_2

    .line 39
    .line 40
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/flexbox/FlexboxLayout;->getJustifyContent()I

    .line 41
    .line 42
    .line 43
    move-result v8

    .line 44
    if-nez v8, :cond_2

    .line 45
    .line 46
    move v8, v5

    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/4 v8, 0x0

    .line 49
    :goto_2
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/flexbox/FlexboxLayout;->getFlexDirection()I

    .line 50
    .line 51
    .line 52
    move-result v9

    .line 53
    if-ne v9, v5, :cond_3

    .line 54
    .line 55
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/flexbox/FlexboxLayout;->getJustifyContent()I

    .line 56
    .line 57
    .line 58
    move-result v9

    .line 59
    if-ne v9, v5, :cond_3

    .line 60
    .line 61
    move v9, v5

    .line 62
    goto :goto_3

    .line 63
    :cond_3
    const/4 v9, 0x0

    .line 64
    :goto_3
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/flexbox/FlexboxLayout;->getFlexDirection()I

    .line 65
    .line 66
    .line 67
    move-result v10

    .line 68
    if-nez v10, :cond_4

    .line 69
    .line 70
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/flexbox/FlexboxLayout;->getJustifyContent()I

    .line 71
    .line 72
    .line 73
    move-result v10

    .line 74
    if-ne v10, v5, :cond_4

    .line 75
    .line 76
    move v10, v5

    .line 77
    goto :goto_4

    .line 78
    :cond_4
    const/4 v10, 0x0

    .line 79
    :goto_4
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/flexbox/FlexboxLayout;->getFlexDirection()I

    .line 80
    .line 81
    .line 82
    move-result v11

    .line 83
    if-ne v11, v5, :cond_5

    .line 84
    .line 85
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/flexbox/FlexboxLayout;->getJustifyContent()I

    .line 86
    .line 87
    .line 88
    move-result v11

    .line 89
    if-nez v11, :cond_5

    .line 90
    .line 91
    move v11, v5

    .line 92
    goto :goto_5

    .line 93
    :cond_5
    const/4 v11, 0x0

    .line 94
    :goto_5
    if-eqz v8, :cond_6

    .line 95
    .line 96
    if-eqz v7, :cond_9

    .line 97
    .line 98
    :cond_6
    if-eqz v11, :cond_7

    .line 99
    .line 100
    if-nez v7, :cond_9

    .line 101
    .line 102
    :cond_7
    if-eqz v10, :cond_8

    .line 103
    .line 104
    if-nez v7, :cond_9

    .line 105
    .line 106
    :cond_8
    if-eqz v9, :cond_a

    .line 107
    .line 108
    if-nez v7, :cond_a

    .line 109
    .line 110
    :cond_9
    move/from16 v16, v5

    .line 111
    .line 112
    goto :goto_6

    .line 113
    :cond_a
    const/16 v16, 0x0

    .line 114
    .line 115
    :goto_6
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;->size()J

    .line 116
    .line 117
    .line 118
    move-result-wide v8

    .line 119
    long-to-int v8, v8

    .line 120
    const/4 v9, 0x0

    .line 121
    :goto_7
    if-ge v9, v8, :cond_22

    .line 122
    .line 123
    int-to-long v10, v9

    .line 124
    invoke-virtual {v1, v10, v11}, Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;->get(J)Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordPtr;

    .line 125
    .line 126
    .line 127
    move-result-object v10

    .line 128
    const-string v11, "get(...)"

    .line 129
    .line 130
    invoke-static {v10, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v10}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordPtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;

    .line 134
    .line 135
    .line 136
    move-result-object v10

    .line 137
    new-instance v13, Ljava/lang/StringBuilder;

    .line 138
    .line 139
    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 140
    .line 141
    .line 142
    if-nez v9, :cond_b

    .line 143
    .line 144
    move v14, v5

    .line 145
    goto :goto_8

    .line 146
    :cond_b
    const/4 v14, 0x0

    .line 147
    :goto_8
    add-int/lit8 v15, v8, -0x1

    .line 148
    .line 149
    if-ne v9, v15, :cond_c

    .line 150
    .line 151
    move/from16 v17, v5

    .line 152
    .line 153
    goto :goto_9

    .line 154
    :cond_c
    const/16 v17, 0x0

    .line 155
    .line 156
    :goto_9
    invoke-virtual {v10}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->isWhitespace()Z

    .line 157
    .line 158
    .line 159
    move-result v18

    .line 160
    const-string v5, "getHtmlLineText(...)"

    .line 161
    .line 162
    const/16 v19, 0x0

    .line 163
    .line 164
    if-eqz v18, :cond_16

    .line 165
    .line 166
    invoke-virtual {v10}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->getHtmlLineText()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v10

    .line 170
    invoke-virtual {v13, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    add-int/lit8 v10, v9, 0x1

    .line 174
    .line 175
    move v14, v10

    .line 176
    move v10, v9

    .line 177
    move v9, v14

    .line 178
    move-object/from16 v14, v19

    .line 179
    .line 180
    const/16 v18, 0x0

    .line 181
    .line 182
    :goto_a
    if-ge v9, v8, :cond_15

    .line 183
    .line 184
    move-object/from16 p2, v5

    .line 185
    .line 186
    int-to-long v4, v9

    .line 187
    invoke-virtual {v1, v4, v5}, Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;->get(J)Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordPtr;

    .line 188
    .line 189
    .line 190
    move-result-object v4

    .line 191
    invoke-static {v4, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v4}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordPtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;

    .line 195
    .line 196
    .line 197
    move-result-object v4

    .line 198
    invoke-virtual {v4}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->isWhitespace()Z

    .line 199
    .line 200
    .line 201
    move-result v5

    .line 202
    if-eqz v5, :cond_f

    .line 203
    .line 204
    invoke-virtual {v4}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->getHtmlLineText()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v5

    .line 208
    move-object/from16 p3, v4

    .line 209
    .line 210
    move-object/from16 v4, p2

    .line 211
    .line 212
    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    invoke-static {v5}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 216
    .line 217
    .line 218
    move-result-object v5

    .line 219
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v5

    .line 223
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 224
    .line 225
    .line 226
    move-result v5

    .line 227
    if-nez v5, :cond_10

    .line 228
    .line 229
    if-eqz v16, :cond_d

    .line 230
    .line 231
    if-ge v9, v15, :cond_e

    .line 232
    .line 233
    invoke-virtual/range {p3 .. p3}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->getHtmlLineText()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v4

    .line 237
    invoke-virtual {v13, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 238
    .line 239
    .line 240
    goto :goto_b

    .line 241
    :cond_d
    move v9, v10

    .line 242
    :cond_e
    :goto_b
    move v4, v9

    .line 243
    :goto_c
    move-object v5, v14

    .line 244
    move v14, v6

    .line 245
    goto/16 :goto_15

    .line 246
    .line 247
    :cond_f
    move-object/from16 p3, v4

    .line 248
    .line 249
    move-object/from16 v4, p2

    .line 250
    .line 251
    :cond_10
    invoke-virtual/range {p3 .. p3}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->isWhitespace()Z

    .line 252
    .line 253
    .line 254
    move-result v5

    .line 255
    if-nez v5, :cond_11

    .line 256
    .line 257
    if-eqz v18, :cond_11

    .line 258
    .line 259
    goto :goto_10

    .line 260
    :cond_11
    invoke-virtual/range {p3 .. p3}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->getHtmlLineText()Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v5

    .line 264
    invoke-virtual {v13, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 265
    .line 266
    .line 267
    invoke-virtual/range {p3 .. p3}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->isWhitespace()Z

    .line 268
    .line 269
    .line 270
    move-result v5

    .line 271
    if-nez v5, :cond_14

    .line 272
    .line 273
    if-nez v17, :cond_13

    .line 274
    .line 275
    if-ne v9, v15, :cond_12

    .line 276
    .line 277
    const/4 v5, 0x1

    .line 278
    goto :goto_d

    .line 279
    :cond_12
    const/4 v5, 0x0

    .line 280
    :goto_d
    move-object/from16 v14, p3

    .line 281
    .line 282
    move/from16 v17, v5

    .line 283
    .line 284
    :goto_e
    const/16 v18, 0x1

    .line 285
    .line 286
    goto :goto_f

    .line 287
    :cond_13
    move-object/from16 v14, p3

    .line 288
    .line 289
    goto :goto_e

    .line 290
    :cond_14
    :goto_f
    add-int/lit8 v5, v9, 0x1

    .line 291
    .line 292
    move v10, v9

    .line 293
    move v9, v5

    .line 294
    move-object v5, v4

    .line 295
    goto :goto_a

    .line 296
    :cond_15
    :goto_10
    move v4, v10

    .line 297
    goto :goto_c

    .line 298
    :cond_16
    move-object v4, v5

    .line 299
    invoke-virtual {v10}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->isWhitespace()Z

    .line 300
    .line 301
    .line 302
    move-result v5

    .line 303
    if-nez v5, :cond_1d

    .line 304
    .line 305
    if-eqz v14, :cond_17

    .line 306
    .line 307
    if-nez v16, :cond_17

    .line 308
    .line 309
    if-eq v6, v7, :cond_17

    .line 310
    .line 311
    const-string v5, " "

    .line 312
    .line 313
    invoke-virtual {v13, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 314
    .line 315
    .line 316
    :cond_17
    invoke-virtual {v10}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->getHtmlLineText()Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v5

    .line 320
    invoke-virtual {v13, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 321
    .line 322
    .line 323
    add-int/lit8 v5, v9, 0x1

    .line 324
    .line 325
    move/from16 v21, v9

    .line 326
    .line 327
    move v9, v5

    .line 328
    move/from16 v5, v21

    .line 329
    .line 330
    :goto_11
    move/from16 p2, v5

    .line 331
    .line 332
    move v14, v6

    .line 333
    if-ge v9, v8, :cond_1c

    .line 334
    .line 335
    int-to-long v5, v9

    .line 336
    invoke-virtual {v1, v5, v6}, Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;->get(J)Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordPtr;

    .line 337
    .line 338
    .line 339
    move-result-object v5

    .line 340
    invoke-static {v5, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 341
    .line 342
    .line 343
    invoke-virtual {v5}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordPtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;

    .line 344
    .line 345
    .line 346
    move-result-object v5

    .line 347
    invoke-virtual {v5}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->isWhitespace()Z

    .line 348
    .line 349
    .line 350
    move-result v6

    .line 351
    if-eqz v6, :cond_1a

    .line 352
    .line 353
    invoke-virtual {v5}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->getHtmlLineText()Ljava/lang/String;

    .line 354
    .line 355
    .line 356
    move-result-object v6

    .line 357
    invoke-static {v6, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 358
    .line 359
    .line 360
    invoke-static {v6}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 361
    .line 362
    .line 363
    move-result-object v6

    .line 364
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v6

    .line 368
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 369
    .line 370
    .line 371
    move-result v6

    .line 372
    if-nez v6, :cond_1a

    .line 373
    .line 374
    if-eqz v16, :cond_18

    .line 375
    .line 376
    if-ge v9, v15, :cond_19

    .line 377
    .line 378
    invoke-virtual {v5}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->getHtmlLineText()Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object v4

    .line 382
    invoke-virtual {v13, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 383
    .line 384
    .line 385
    goto :goto_12

    .line 386
    :cond_18
    move/from16 v9, p2

    .line 387
    .line 388
    :cond_19
    :goto_12
    move v4, v9

    .line 389
    :goto_13
    move-object v5, v10

    .line 390
    goto :goto_15

    .line 391
    :cond_1a
    invoke-virtual {v5}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->isWhitespace()Z

    .line 392
    .line 393
    .line 394
    move-result v6

    .line 395
    if-nez v6, :cond_1b

    .line 396
    .line 397
    goto :goto_14

    .line 398
    :cond_1b
    invoke-virtual {v5}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->getHtmlLineText()Ljava/lang/String;

    .line 399
    .line 400
    .line 401
    move-result-object v5

    .line 402
    invoke-virtual {v13, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 403
    .line 404
    .line 405
    add-int/lit8 v5, v9, 0x1

    .line 406
    .line 407
    move v6, v9

    .line 408
    move v9, v5

    .line 409
    move v5, v6

    .line 410
    move v6, v14

    .line 411
    goto :goto_11

    .line 412
    :cond_1c
    :goto_14
    move/from16 v4, p2

    .line 413
    .line 414
    goto :goto_13

    .line 415
    :cond_1d
    move v14, v6

    .line 416
    move v4, v9

    .line 417
    move-object/from16 v5, v19

    .line 418
    .line 419
    :goto_15
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    move-result-object v6

    .line 423
    const-string v9, "toString(...)"

    .line 424
    .line 425
    invoke-static {v6, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 426
    .line 427
    .line 428
    invoke-static {v6}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 429
    .line 430
    .line 431
    move-result-object v9

    .line 432
    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 433
    .line 434
    .line 435
    move-result-object v9

    .line 436
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 437
    .line 438
    .line 439
    move-result v9

    .line 440
    if-nez v9, :cond_1e

    .line 441
    .line 442
    add-int/lit8 v9, v4, 0x1

    .line 443
    .line 444
    move v6, v14

    .line 445
    const/4 v5, 0x1

    .line 446
    goto/16 :goto_7

    .line 447
    .line 448
    :cond_1e
    if-eqz v5, :cond_21

    .line 449
    .line 450
    iget-object v9, v0, Lcom/apple/android/music/player/A;->h0:Lq8/y9;

    .line 451
    .line 452
    iget-object v9, v9, Lq8/y9;->X:Landroid/widget/LinearLayout;

    .line 453
    .line 454
    sget-object v10, Landroidx/databinding/g;->b:Lq8/W2;

    .line 455
    .line 456
    iget-object v11, v0, Lcom/apple/android/music/player/A;->n:Landroid/view/LayoutInflater;

    .line 457
    .line 458
    const/4 v13, 0x0

    .line 459
    invoke-static {v11, v2, v9, v13, v10}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 460
    .line 461
    .line 462
    move-result-object v9

    .line 463
    invoke-static {v9}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 464
    .line 465
    .line 466
    invoke-static {v9}, Lcom/apple/android/music/player/A;->w0(Landroidx/databinding/ViewDataBinding;)Lcom/apple/android/music/common/views/CustomTextView;

    .line 467
    .line 468
    .line 469
    move-result-object v10

    .line 470
    new-instance v11, Lv2/b$a;

    .line 471
    .line 472
    invoke-virtual {v10}, Landroid/widget/TextView;->getTextMetricsParams()Landroid/text/PrecomputedText$Params;

    .line 473
    .line 474
    .line 475
    move-result-object v15

    .line 476
    invoke-direct {v11, v15}, Lv2/b$a;-><init>(Landroid/text/PrecomputedText$Params;)V

    .line 477
    .line 478
    .line 479
    invoke-static {v6, v11}, Lv2/b;->a(Ljava/lang/CharSequence;Lv2/b$a;)Lv2/b$b;

    .line 480
    .line 481
    .line 482
    move-result-object v11

    .line 483
    invoke-virtual {v10, v11}, Lq/A;->setTextFuture(Ljava/util/concurrent/Future;)V

    .line 484
    .line 485
    .line 486
    move-object v10, v6

    .line 487
    new-instance v6, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 488
    .line 489
    invoke-virtual {v5}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->getLyricsLine()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 490
    .line 491
    .line 492
    move-result-object v11

    .line 493
    invoke-virtual {v11}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 494
    .line 495
    .line 496
    move-result-object v11

    .line 497
    invoke-virtual {v11}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getLineId()I

    .line 498
    .line 499
    .line 500
    move-result v11

    .line 501
    move v15, v8

    .line 502
    invoke-virtual {v5}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->getWordId()I

    .line 503
    .line 504
    .line 505
    move-result v8

    .line 506
    invoke-static {v10}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 507
    .line 508
    .line 509
    move-result-object v10

    .line 510
    invoke-virtual {v10}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 511
    .line 512
    .line 513
    move-result-object v10

    .line 514
    move-object/from16 v17, v10

    .line 515
    .line 516
    invoke-virtual {v5}, Lcom/apple/android/music/ttml/javanative/model/LyricsTiming;->getBegin()I

    .line 517
    .line 518
    .line 519
    move-result v10

    .line 520
    move/from16 v18, v7

    .line 521
    .line 522
    move v7, v11

    .line 523
    invoke-virtual {v5}, Lcom/apple/android/music/ttml/javanative/model/LyricsTiming;->getDuration()I

    .line 524
    .line 525
    .line 526
    move-result v11

    .line 527
    instance-of v13, v9, Lq8/K9;

    .line 528
    .line 529
    if-eqz v13, :cond_1f

    .line 530
    .line 531
    move-object v13, v9

    .line 532
    check-cast v13, Lq8/K9;

    .line 533
    .line 534
    goto :goto_16

    .line 535
    :cond_1f
    move-object/from16 v13, v19

    .line 536
    .line 537
    :goto_16
    instance-of v0, v9, Lq8/I9;

    .line 538
    .line 539
    if-eqz v0, :cond_20

    .line 540
    .line 541
    move-object/from16 v19, v9

    .line 542
    .line 543
    check-cast v19, Lq8/I9;

    .line 544
    .line 545
    :cond_20
    move v0, v15

    .line 546
    const/16 v15, 0x60

    .line 547
    .line 548
    move-object/from16 v9, v17

    .line 549
    .line 550
    const/16 v20, 0x0

    .line 551
    .line 552
    move/from16 v17, v0

    .line 553
    .line 554
    move v0, v14

    .line 555
    move-object/from16 v14, v19

    .line 556
    .line 557
    invoke-direct/range {v6 .. v15}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;-><init>(IILjava/lang/String;IIZLq8/K9;Lq8/I9;I)V

    .line 558
    .line 559
    .line 560
    invoke-virtual {v5}, Lcom/apple/android/music/ttml/javanative/model/LyricsTiming;->getBegin()I

    .line 561
    .line 562
    .line 563
    move-result v5

    .line 564
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 565
    .line 566
    .line 567
    move-result-object v5

    .line 568
    invoke-virtual {v3, v5, v6}, Landroid/util/ArrayMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 569
    .line 570
    .line 571
    goto :goto_17

    .line 572
    :cond_21
    move/from16 v18, v7

    .line 573
    .line 574
    move/from16 v17, v8

    .line 575
    .line 576
    move v0, v14

    .line 577
    const/16 v20, 0x0

    .line 578
    .line 579
    invoke-static {}, LC3/k;->e()V

    .line 580
    .line 581
    .line 582
    :goto_17
    add-int/lit8 v9, v4, 0x1

    .line 583
    .line 584
    move v6, v0

    .line 585
    move/from16 v8, v17

    .line 586
    .line 587
    move/from16 v7, v18

    .line 588
    .line 589
    const/4 v5, 0x1

    .line 590
    move-object/from16 v0, p0

    .line 591
    .line 592
    goto/16 :goto_7

    .line 593
    .line 594
    :cond_22
    invoke-virtual {v3}, Landroid/util/ArrayMap;->entrySet()Ljava/util/Set;

    .line 595
    .line 596
    .line 597
    move-result-object v0

    .line 598
    const-string v1, "<get-entries>(...)"

    .line 599
    .line 600
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 601
    .line 602
    .line 603
    move-object v4, v0

    .line 604
    check-cast v4, Ljava/lang/Iterable;

    .line 605
    .line 606
    const/4 v7, 0x0

    .line 607
    const/4 v8, 0x0

    .line 608
    const/4 v5, 0x0

    .line 609
    const/4 v6, 0x0

    .line 610
    const/16 v9, 0x3f

    .line 611
    .line 612
    invoke-static/range {v4 .. v9}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 613
    .line 614
    .line 615
    return-object v3
.end method

.method public final c0(Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;Landroid/util/ArrayMap;Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;IIZZ)Landroid/util/ArrayMap;
    .locals 47
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;",
            "Landroid/util/ArrayMap<",
            "Ljava/lang/Integer;",
            "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;",
            ">;",
            "Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;",
            "IIZZ)",
            "Landroid/util/ArrayMap<",
            "Ljava/lang/Integer;",
            "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;",
            ">;"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v7, p1

    move-object/from16 v8, p2

    move/from16 v4, p4

    const/4 v13, 0x0

    .line 1
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    const v1, 0x7f0d041d

    const/4 v15, 0x1

    if-eq v4, v1, :cond_0

    move/from16 v24, v15

    goto :goto_0

    :cond_0
    move/from16 v24, v13

    .line 2
    :goto_0
    invoke-virtual/range {p3 .. p3}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 3
    invoke-virtual/range {p3 .. p3}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->v()V

    .line 4
    new-instance v1, Landroid/util/ArrayMap;

    invoke-direct {v1}, Landroid/util/ArrayMap;-><init>()V

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/player/A;->g0()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 6
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/flexbox/FlexboxLayout;->getJustifyContent()I

    move-result v2

    if-ne v2, v15, :cond_1

    move/from16 v27, v13

    goto :goto_1

    :cond_1
    move/from16 v27, v15

    .line 7
    :goto_1
    new-instance v2, Ljava/util/LinkedList;

    invoke-direct {v2}, Ljava/util/LinkedList;-><init>()V

    .line 8
    new-instance v3, Ljava/util/LinkedHashMap;

    invoke-direct {v3}, Ljava/util/LinkedHashMap;-><init>()V

    .line 9
    invoke-virtual {v7}, Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;->size()J

    move-result-wide v5

    long-to-int v5, v5

    move v6, v13

    :goto_2
    if-ge v6, v5, :cond_68

    move-object/from16 v28, v14

    int-to-long v13, v6

    .line 10
    invoke-virtual {v7, v13, v14}, Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;->get(J)Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordPtr;

    move-result-object v13

    const-string v14, "get(...)"

    invoke-static {v13, v14}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {v13}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordPtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;

    move-result-object v13

    .line 12
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    move/from16 v30, v15

    add-int/lit8 v15, v5, -0x1

    if-ne v6, v15, :cond_2

    move/from16 v16, v30

    goto :goto_3

    :cond_2
    const/16 v16, 0x0

    .line 13
    :goto_3
    invoke-virtual {v13}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->isWhitespace()Z

    move-result v17

    const-string v12, "getHtmlLineText(...)"

    move-object/from16 v18, v13

    if-eqz v17, :cond_b

    .line 14
    invoke-virtual/range {v18 .. v18}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->getHtmlLineText()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v13, v6, 0x1

    move/from16 v18, v13

    move v13, v6

    move/from16 v6, v18

    move/from16 v18, v16

    const/16 v16, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    :goto_4
    if-ge v6, v5, :cond_a

    int-to-long v9, v6

    .line 15
    invoke-virtual {v7, v9, v10}, Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;->get(J)Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordPtr;

    move-result-object v9

    invoke-static {v9, v14}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    invoke-virtual {v9}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordPtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;

    move-result-object v9

    .line 17
    invoke-virtual {v9}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->isWhitespace()Z

    move-result v10

    if-eqz v10, :cond_5

    invoke-virtual {v9}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->getHtmlLineText()Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v10}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v10

    if-nez v10, :cond_5

    if-eqz v27, :cond_4

    if-ge v6, v15, :cond_3

    .line 18
    invoke-virtual {v9}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->getHtmlLineText()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_5

    :cond_3
    sget-object v9, Lkotlin/Unit;->a:Lkotlin/Unit;

    goto :goto_5

    :cond_4
    move v6, v13

    :goto_5
    move v13, v6

    move/from16 v19, v30

    goto/16 :goto_d

    .line 19
    :cond_5
    invoke-virtual {v9}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->isWhitespace()Z

    move-result v10

    if-nez v10, :cond_6

    if-eqz v19, :cond_6

    goto :goto_9

    .line 20
    :cond_6
    invoke-virtual {v9}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->getHtmlLineText()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    invoke-virtual {v9}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->isWhitespace()Z

    move-result v10

    if-nez v10, :cond_9

    if-nez v18, :cond_8

    if-ne v6, v15, :cond_7

    move/from16 v10, v30

    goto :goto_6

    :cond_7
    const/4 v10, 0x0

    :goto_6
    move-object/from16 v16, v9

    move/from16 v18, v10

    :goto_7
    move/from16 v19, v30

    goto :goto_8

    :cond_8
    move-object/from16 v16, v9

    goto :goto_7

    :cond_9
    move/from16 v20, v30

    :goto_8
    add-int/lit8 v9, v6, 0x1

    move v13, v6

    move v6, v9

    goto :goto_4

    :cond_a
    :goto_9
    move/from16 v19, v20

    goto/16 :goto_d

    .line 22
    :cond_b
    invoke-virtual/range {v18 .. v18}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->isWhitespace()Z

    move-result v9

    if-nez v9, :cond_11

    .line 23
    invoke-virtual/range {v18 .. v18}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->getHtmlLineText()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v9, v6, 0x1

    move v10, v9

    move v9, v6

    move v6, v10

    const/4 v10, 0x0

    :goto_a
    move v13, v9

    move/from16 v19, v10

    if-ge v6, v5, :cond_10

    int-to-long v9, v6

    .line 24
    invoke-virtual {v7, v9, v10}, Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;->get(J)Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordPtr;

    move-result-object v9

    invoke-static {v9, v14}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    invoke-virtual {v9}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordPtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;

    move-result-object v9

    .line 26
    invoke-virtual {v9}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->isWhitespace()Z

    move-result v10

    if-eqz v10, :cond_e

    invoke-virtual {v9}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->getHtmlLineText()Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v10}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v10

    if-nez v10, :cond_e

    if-eqz v27, :cond_d

    if-ge v6, v15, :cond_c

    .line 27
    invoke-virtual {v9}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->getHtmlLineText()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_b

    :cond_c
    sget-object v9, Lkotlin/Unit;->a:Lkotlin/Unit;

    goto :goto_b

    :cond_d
    move v6, v13

    :goto_b
    move-object/from16 v13, v18

    move/from16 v18, v16

    move-object/from16 v16, v13

    goto/16 :goto_5

    .line 28
    :cond_e
    invoke-virtual {v9}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->isWhitespace()Z

    move-result v10

    if-nez v10, :cond_f

    goto :goto_c

    .line 29
    :cond_f
    invoke-virtual {v9}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->getHtmlLineText()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v9, v6, 0x1

    move v10, v9

    move v9, v6

    move v6, v10

    move/from16 v10, v30

    goto :goto_a

    :cond_10
    :goto_c
    move-object/from16 v46, v18

    move/from16 v18, v16

    move-object/from16 v16, v46

    goto :goto_d

    :cond_11
    move v13, v6

    move/from16 v18, v16

    const/16 v16, 0x0

    const/16 v19, 0x0

    .line 30
    :goto_d
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    const-string v9, "toString(...)"

    invoke-static {v6, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    invoke-static {v6}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v10

    if-nez v10, :cond_12

    add-int/lit8 v6, v13, 0x1

    move-object/from16 v14, v28

    move/from16 v15, v30

    const/4 v13, 0x0

    goto/16 :goto_2

    :cond_12
    if-eqz v16, :cond_67

    if-eqz v8, :cond_13

    .line 32
    invoke-virtual/range {v16 .. v16}, Lcom/apple/android/music/ttml/javanative/model/LyricsTiming;->getBegin()I

    move-result v10

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v8, v10}, Landroid/util/ArrayMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    goto :goto_e

    :cond_13
    const/4 v10, 0x0

    :goto_e
    if-eqz v10, :cond_14

    .line 33
    iget-object v11, v10, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->c:Ljava/lang/String;

    invoke-static {v11}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    move-result v11

    if-nez v11, :cond_14

    move/from16 v11, v30

    goto :goto_f

    :cond_14
    const/4 v11, 0x0

    :goto_f
    if-nez v24, :cond_16

    if-eqz v10, :cond_15

    .line 34
    iget-object v12, v10, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->i:Landroidx/databinding/ViewDataBinding;

    :goto_10
    move/from16 v14, p6

    move/from16 v15, p7

    goto :goto_11

    :cond_15
    move/from16 v14, p6

    move/from16 v15, p7

    const/4 v12, 0x0

    goto :goto_11

    :cond_16
    if-eqz v10, :cond_15

    .line 35
    iget-object v12, v10, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->j:Landroidx/databinding/ViewDataBinding;

    goto :goto_10

    :goto_11
    if-ne v14, v15, :cond_17

    if-eqz v11, :cond_18

    :cond_17
    move-object/from16 v20, v1

    move/from16 v21, v5

    goto :goto_13

    :cond_18
    move-object/from16 v20, v1

    if-eqz v12, :cond_19

    .line 36
    iget-object v1, v12, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    move/from16 v21, v5

    if-eqz v1, :cond_1a

    const/4 v5, 0x4

    invoke-virtual {v1, v5}, Landroid/view/View;->setVisibility(I)V

    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    goto :goto_12

    :cond_19
    move/from16 v21, v5

    :cond_1a
    :goto_12
    if-eqz v12, :cond_1c

    .line 37
    iget-object v1, v12, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    if-eqz v1, :cond_1c

    .line 38
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v5

    if-eqz v5, :cond_1b

    const/4 v7, 0x0

    .line 39
    iput v7, v5, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 40
    invoke-virtual {v1, v5}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 41
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    goto :goto_13

    .line 42
    :cond_1b
    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"

    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1c
    :goto_13
    move/from16 v1, v18

    .line 43
    invoke-virtual/range {v16 .. v16}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->getWordId()I

    move-result v18

    .line 44
    new-instance v7, Ljava/util/LinkedHashMap;

    invoke-direct {v7}, Ljava/util/LinkedHashMap;-><init>()V

    .line 45
    new-instance v5, Ljava/util/LinkedHashMap;

    invoke-direct {v5}, Ljava/util/LinkedHashMap;-><init>()V

    move/from16 v22, v1

    .line 46
    iget-object v1, v0, Lcom/apple/android/music/player/A;->h0:Lq8/y9;

    move/from16 v23, v11

    iget-object v11, v0, Lcom/apple/android/music/player/A;->n:Landroid/view/LayoutInflater;

    if-nez v19, :cond_21

    if-nez v22, :cond_21

    move-object/from16 v19, v5

    .line 47
    sget-object v5, Lcom/apple/android/music/utils/M0;->e:Ljava/util/Set;

    .line 48
    invoke-static {v6, v5}, Lcom/apple/android/music/utils/M0$a;->a(Ljava/lang/CharSequence;Ljava/util/Set;)Z

    move-result v5

    if-eqz v5, :cond_1d

    goto :goto_16

    :cond_1d
    if-eqz v23, :cond_1e

    .line 49
    iget-object v1, v1, Lq8/y9;->X:Landroid/widget/LinearLayout;

    goto :goto_14

    :cond_1e
    const/4 v1, 0x0

    .line 50
    :goto_14
    sget-object v5, Landroidx/databinding/g;->b:Lq8/W2;

    const/4 v9, 0x0

    invoke-static {v11, v4, v1, v9, v5}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    move-result-object v1

    .line 51
    invoke-virtual {v1}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 52
    new-instance v5, Lai/u;

    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-direct {v5, v9, v6, v1}, Lai/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v2, v5}, Ljava/util/LinkedList;->offer(Ljava/lang/Object;)Z

    if-eqz v23, :cond_20

    if-eqz v10, :cond_20

    .line 53
    iget v5, v10, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->d:I

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    if-nez v24, :cond_1f

    .line 54
    iget-object v9, v10, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->i:Landroidx/databinding/ViewDataBinding;

    goto :goto_15

    .line 55
    :cond_1f
    iget-object v9, v10, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->j:Landroidx/databinding/ViewDataBinding;

    :goto_15
    invoke-interface {v3, v5, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_20
    move/from16 v15, p5

    move-object v14, v1

    move-object/from16 v36, v2

    move-object/from16 v44, v3

    move-object v1, v6

    move-object v9, v7

    move-object/from16 v38, v10

    move/from16 v35, v13

    move-object/from16 v0, v19

    move-object/from16 v42, v20

    move/from16 v37, v21

    move/from16 v32, v23

    move-object/from16 v10, v28

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v17, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v31, 0x7

    move-object/from16 v13, p3

    goto/16 :goto_4e

    :cond_21
    move-object/from16 v19, v5

    .line 56
    :goto_16
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    move-object/from16 v22, v2

    const-string v2, "getResources(...)"

    move-object/from16 v26, v3

    iget-object v3, v0, Lcom/apple/android/music/player/A;->g0:Lq8/E9;

    move-object/from16 v31, v3

    iget-object v3, v0, Lcom/apple/android/music/player/A;->f0:Lq8/G9;

    move-object/from16 v32, v3

    sget-object v3, Lcom/apple/android/music/player/A;->j0:Ljava/util/Set;

    sget-object v4, Lcom/apple/android/music/player/A;->l0:Ljava/util/Set;

    move/from16 v34, v5

    sget-object v5, Lcom/apple/android/music/player/A;->k0:Ljava/util/Set;

    move/from16 v35, v13

    if-eqz v34, :cond_2e

    .line 57
    invoke-virtual/range {v16 .. v16}, Lcom/apple/android/music/ttml/javanative/model/LyricsTiming;->getDuration()I

    move-result v9

    .line 58
    invoke-static {v6}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    .line 59
    sget-object v34, Lcom/apple/android/music/utils/M0;->e:Ljava/util/Set;

    invoke-static {v6, v5}, Lcom/apple/android/music/utils/M0$a;->a(Ljava/lang/CharSequence;Ljava/util/Set;)Z

    move-result v5

    .line 60
    invoke-static {v6, v4}, Lcom/apple/android/music/utils/M0$a;->a(Ljava/lang/CharSequence;Ljava/util/Set;)Z

    move-result v4

    .line 61
    invoke-static {v6, v3}, Lcom/apple/android/music/utils/M0$a;->a(Ljava/lang/CharSequence;Ljava/util/Set;)Z

    move-result v3

    move/from16 v13, v30

    if-ne v1, v13, :cond_22

    const/4 v13, 0x1

    :goto_17
    move/from16 v33, v3

    const/16 v3, 0x3e8

    goto :goto_18

    :cond_22
    const/4 v13, 0x0

    goto :goto_17

    :goto_18
    if-lt v9, v3, :cond_24

    const/4 v3, 0x7

    if-gt v1, v3, :cond_24

    if-eqz v24, :cond_23

    goto :goto_19

    :cond_23
    const/4 v3, 0x0

    goto :goto_1a

    :cond_24
    :goto_19
    const/4 v3, 0x1

    :goto_1a
    if-eqz v23, :cond_25

    move/from16 v36, v1

    .line 62
    sget-object v1, Landroidx/databinding/g;->b:Lq8/W2;

    move/from16 v34, v3

    move/from16 v38, v4

    move/from16 v37, v13

    const/4 v3, 0x1

    const v4, 0x7f0d041a

    move-object/from16 v13, p3

    invoke-static {v11, v4, v13, v3, v1}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    move-result-object v1

    .line 63
    check-cast v1, Lq8/y9;

    iget-object v1, v1, Lq8/y9;->X:Landroid/widget/LinearLayout;

    .line 64
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    goto :goto_1b

    :cond_25
    move/from16 v36, v1

    move/from16 v34, v3

    move/from16 v38, v4

    move/from16 v37, v13

    move-object/from16 v13, p3

    move-object v1, v13

    :goto_1b
    if-eqz v33, :cond_26

    if-eqz v37, :cond_28

    :cond_26
    if-nez v34, :cond_27

    if-nez v5, :cond_27

    if-eqz v38, :cond_28

    :cond_27
    move-object v3, v1

    move-object v1, v6

    move-object/from16 v2, v19

    move/from16 v37, v21

    move/from16 v21, v36

    move/from16 v6, p4

    move-object/from16 v36, v22

    goto/16 :goto_21

    :cond_28
    if-nez v24, :cond_29

    move-object/from16 v3, v32

    goto :goto_1c

    :cond_29
    move-object/from16 v3, v31

    .line 65
    :goto_1c
    invoke-static {v3}, Lcom/apple/android/music/player/A;->w0(Landroidx/databinding/ViewDataBinding;)Lcom/apple/android/music/common/views/CustomTextView;

    move-result-object v3

    .line 66
    invoke-virtual {v3}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    move-result-object v4

    invoke-virtual {v4, v6}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    move-result v4

    .line 67
    invoke-virtual {v3}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    move/from16 v2, p5

    invoke-virtual {v0, v3, v2}, Lcom/apple/android/music/player/A;->o0(Landroid/content/res/Resources;I)F

    move-result v3

    cmpg-float v3, v4, v3

    if-lez v3, :cond_2b

    if-eqz v23, :cond_2a

    goto :goto_1d

    :cond_2a
    move/from16 v25, v5

    goto :goto_1e

    :cond_2b
    :goto_1d
    if-nez v37, :cond_2a

    .line 68
    sget-object v3, Landroidx/databinding/g;->b:Lq8/W2;

    move/from16 v25, v5

    const/4 v4, 0x1

    const v5, 0x7f0d0412

    invoke-static {v11, v5, v1, v4, v3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    move-result-object v3

    .line 69
    check-cast v3, Lq8/i9;

    .line 70
    iget-object v4, v3, Lq8/i9;->X:Landroid/widget/LinearLayout;

    invoke-static {v6}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    move-result v5

    invoke-virtual {v4, v5}, Landroid/view/View;->setLayoutDirection(I)V

    .line 71
    iget-object v3, v3, Lq8/i9;->X:Landroid/widget/LinearLayout;

    goto :goto_1f

    :goto_1e
    move-object v3, v1

    :goto_1f
    if-nez v34, :cond_2c

    if-nez v25, :cond_2c

    if-nez v38, :cond_2c

    const/4 v4, 0x1

    goto :goto_20

    :cond_2c
    const/4 v4, 0x0

    .line 72
    :goto_20
    new-instance v5, LK/b0;

    const/4 v11, 0x7

    invoke-direct {v5, v0, v11}, LK/b0;-><init>(Ljava/lang/Object;I)V

    move-object v11, v1

    move-object v1, v6

    new-instance v6, Lcom/apple/android/music/player/l;

    const/4 v0, 0x0

    invoke-direct {v6, v2, v0, v13, v7}, Lcom/apple/android/music/player/l;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v0, p0

    move v2, v4

    move/from16 v37, v21

    move/from16 v21, v36

    move/from16 v4, p4

    move-object/from16 v36, v22

    invoke-virtual/range {v0 .. v6}, Lcom/apple/android/music/player/A;->v0(Ljava/lang/String;ZLandroid/view/ViewGroup;ILoi/l;Loi/p;)Ljava/util/ArrayList;

    move-result-object v2

    move v6, v4

    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    move-object v5, v2

    move-object v3, v11

    move-object/from16 v2, v19

    move-object/from16 v14, v28

    const/4 v4, 0x0

    const/16 v30, 0x1

    goto :goto_22

    .line 73
    :goto_21
    sget-object v4, Landroidx/databinding/g;->b:Lq8/W2;

    const/4 v5, 0x1

    invoke-static {v11, v6, v3, v5, v4}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    move-result-object v4

    .line 74
    invoke-virtual {v4}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 75
    invoke-virtual {v13}, Lcom/google/android/flexbox/FlexboxLayout;->getFlexItemCount()I

    move-result v11

    sub-int/2addr v11, v5

    move/from16 v30, v5

    .line 76
    new-instance v5, Lcom/apple/android/music/utils/t0;

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    move-object/from16 v14, v28

    invoke-direct {v5, v14, v11}, Lcom/apple/android/music/utils/t0;-><init>(Ljava/io/Serializable;Ljava/lang/Object;)V

    invoke-interface {v7, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v5, 0x0

    :goto_22
    if-eqz v23, :cond_2d

    if-eqz v12, :cond_2d

    .line 77
    iget-object v11, v12, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    invoke-virtual {v3, v11}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 78
    invoke-virtual {v13}, Lcom/google/android/flexbox/FlexboxLayout;->getFlexItemCount()I

    move-result v3

    add-int/lit8 v3, v3, -0x1

    .line 79
    new-instance v11, Lcom/apple/android/music/utils/t0;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-direct {v11, v14, v3}, Lcom/apple/android/music/utils/t0;-><init>(Ljava/io/Serializable;Ljava/lang/Object;)V

    invoke-interface {v2, v12, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2d
    move/from16 v15, p5

    move-object v0, v2

    move-object v2, v5

    move/from16 v22, v9

    move-object/from16 v38, v10

    move-object v10, v14

    move-object/from16 v42, v20

    move/from16 v32, v23

    move-object/from16 v44, v26

    const/4 v5, 0x0

    const/16 v17, 0x0

    const/16 v31, 0x7

    move-object v14, v4

    move-object v9, v7

    move/from16 v23, v21

    const/4 v4, 0x0

    goto/16 :goto_4e

    :cond_2e
    move-object/from16 v13, p3

    move/from16 v15, p5

    move-object/from16 v39, v19

    move/from16 v37, v21

    move-object/from16 v36, v22

    move-object/from16 v38, v26

    move-object/from16 v40, v28

    move-object/from16 v28, v7

    move-object/from16 v19, v12

    move-object/from16 v7, v20

    move-object v12, v6

    move/from16 v6, p4

    .line 80
    new-instance v14, Ljava/lang/StringBuilder;

    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 81
    invoke-interface/range {v36 .. v36}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v20

    const/16 v21, 0x0

    :goto_23
    invoke-interface/range {v20 .. v20}, Ljava/util/Iterator;->hasNext()Z

    move-result v22

    if-eqz v22, :cond_30

    invoke-interface/range {v20 .. v20}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v22

    move-object/from16 v8, v22

    check-cast v8, Lai/u;

    .line 82
    iget-object v13, v8, Lai/u;->a:Ljava/lang/Object;

    .line 83
    check-cast v13, Ljava/lang/Number;

    invoke-virtual {v13}, Ljava/lang/Number;->intValue()I

    move-result v13

    iget-object v8, v8, Lai/u;->b:Ljava/lang/Object;

    check-cast v8, Ljava/lang/String;

    .line 84
    invoke-virtual {v14, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v7, v8}, Landroid/util/ArrayMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    if-eqz v8, :cond_2f

    iget v8, v8, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->e:I

    goto :goto_24

    :cond_2f
    const/4 v8, 0x0

    :goto_24
    add-int v21, v21, v8

    move-object/from16 v8, p2

    move-object/from16 v13, p3

    goto :goto_23

    .line 86
    :cond_30
    invoke-virtual {v14, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    invoke-virtual/range {v16 .. v16}, Lcom/apple/android/music/ttml/javanative/model/LyricsTiming;->getDuration()I

    move-result v8

    add-int v8, v8, v21

    .line 88
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    invoke-static {v13, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v13}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v9

    if-eqz v23, :cond_34

    if-eqz v10, :cond_34

    .line 89
    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 90
    invoke-virtual/range {v38 .. v38}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v20

    invoke-interface/range {v20 .. v20}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v20

    :goto_25
    invoke-interface/range {v20 .. v20}, Ljava/util/Iterator;->hasNext()Z

    move-result v21

    if-eqz v21, :cond_33

    invoke-interface/range {v20 .. v20}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v21

    check-cast v21, Landroidx/databinding/ViewDataBinding;

    if-eqz v21, :cond_32

    .line 91
    invoke-static/range {v21 .. v21}, Lcom/apple/android/music/player/A;->w0(Landroidx/databinding/ViewDataBinding;)Lcom/apple/android/music/common/views/CustomTextView;

    move-result-object v21

    invoke-virtual/range {v21 .. v21}, Lq/A;->getText()Ljava/lang/CharSequence;

    move-result-object v21

    if-nez v21, :cond_31

    goto :goto_27

    :cond_31
    :goto_26
    move-object/from16 v22, v12

    move-object/from16 v12, v21

    goto :goto_28

    :cond_32
    :goto_27
    const-string v21, ""

    goto :goto_26

    :goto_28
    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    move-object/from16 v12, v22

    goto :goto_25

    :cond_33
    move-object/from16 v22, v12

    .line 92
    iget-object v12, v10, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->c:Ljava/lang/String;

    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_29

    :cond_34
    move-object/from16 v22, v12

    const/4 v13, 0x0

    .line 93
    :goto_29
    sget-object v12, Lcom/apple/android/music/utils/M0;->e:Ljava/util/Set;

    invoke-static {v14, v5}, Lcom/apple/android/music/utils/M0$a;->a(Ljava/lang/CharSequence;Ljava/util/Set;)Z

    move-result v12

    .line 94
    invoke-static {v14, v4}, Lcom/apple/android/music/utils/M0$a;->a(Ljava/lang/CharSequence;Ljava/util/Set;)Z

    move-result v20

    .line 95
    invoke-static/range {v22 .. v22}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v4

    const/4 v5, 0x1

    if-ne v4, v5, :cond_35

    const/16 v21, 0x1

    goto :goto_2a

    :cond_35
    const/16 v21, 0x0

    .line 96
    :goto_2a
    invoke-static {v14, v3}, Lcom/apple/android/music/utils/M0$a;->a(Ljava/lang/CharSequence;Ljava/util/Set;)Z

    move-result v26

    const/16 v3, 0x3e8

    if-lt v8, v3, :cond_37

    const/4 v3, 0x7

    if-gt v9, v3, :cond_38

    if-eqz v24, :cond_36

    goto :goto_2b

    :cond_36
    const/16 v29, 0x0

    goto :goto_2c

    :cond_37
    const/4 v3, 0x7

    :cond_38
    :goto_2b
    const/16 v29, 0x1

    :goto_2c
    if-nez v29, :cond_39

    if-nez v12, :cond_39

    if-nez v20, :cond_39

    const/16 v33, 0x1

    goto :goto_2d

    :cond_39
    const/16 v33, 0x0

    :goto_2d
    if-eqz v26, :cond_3a

    if-eqz v21, :cond_3b

    :cond_3a
    if-nez v29, :cond_3d

    if-nez v12, :cond_3d

    if-eqz v20, :cond_3b

    goto :goto_2e

    :cond_3b
    if-nez v24, :cond_3c

    move-object/from16 v1, v32

    goto :goto_30

    :cond_3c
    move-object/from16 v1, v31

    goto :goto_30

    :cond_3d
    :goto_2e
    if-eqz v23, :cond_3e

    .line 97
    iget-object v1, v1, Lq8/y9;->X:Landroid/widget/LinearLayout;

    goto :goto_2f

    :cond_3e
    const/4 v1, 0x0

    .line 98
    :goto_2f
    sget-object v4, Landroidx/databinding/g;->b:Lq8/W2;

    const/4 v5, 0x0

    invoke-static {v11, v6, v1, v5, v4}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    move-result-object v1

    .line 99
    invoke-virtual {v1}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 100
    :goto_30
    const-string v4, "element"

    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, Lcom/apple/android/music/player/A;->w0(Landroidx/databinding/ViewDataBinding;)Lcom/apple/android/music/common/views/CustomTextView;

    move-result-object v4

    .line 101
    invoke-virtual {v4}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    move-result-object v5

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v5, v3}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    move-result v3

    if-eqz v13, :cond_45

    if-nez v24, :cond_42

    if-eqz v10, :cond_3f

    .line 102
    iget-object v5, v10, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->i:Landroidx/databinding/ViewDataBinding;

    :goto_31
    move-object/from16 v32, v1

    goto :goto_32

    :cond_3f
    const/4 v5, 0x0

    goto :goto_31

    .line 103
    :goto_32
    instance-of v1, v5, Lq8/K9;

    if-eqz v1, :cond_40

    check-cast v5, Lq8/K9;

    goto :goto_33

    :cond_40
    const/4 v5, 0x0

    :goto_33
    if-eqz v5, :cond_41

    iget-object v1, v5, Lq8/K9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    goto :goto_36

    :cond_41
    const/4 v1, 0x0

    goto :goto_36

    :cond_42
    move-object/from16 v32, v1

    if-eqz v10, :cond_43

    .line 104
    iget-object v1, v10, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->j:Landroidx/databinding/ViewDataBinding;

    goto :goto_34

    :cond_43
    const/4 v1, 0x0

    :goto_34
    instance-of v5, v1, Lq8/I9;

    if-eqz v5, :cond_44

    check-cast v1, Lq8/I9;

    goto :goto_35

    :cond_44
    const/4 v1, 0x0

    :goto_35
    if-eqz v1, :cond_41

    iget-object v1, v1, Lq8/I9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    :goto_36
    if-eqz v1, :cond_46

    .line 105
    invoke-virtual {v1}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    move-result-object v1

    if-eqz v1, :cond_46

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v5}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    move-result v1

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    :goto_37
    move v5, v3

    goto :goto_38

    :cond_45
    move-object/from16 v32, v1

    :cond_46
    const/4 v1, 0x0

    goto :goto_37

    .line 106
    :goto_38
    new-instance v3, Lkotlin/jvm/internal/F;

    invoke-direct {v3}, Lkotlin/jvm/internal/F;-><init>()V

    .line 107
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    invoke-static {v4, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v4, v15}, Lcom/apple/android/music/player/A;->o0(Landroid/content/res/Resources;I)F

    move-result v2

    cmpg-float v4, v5, v2

    if-gtz v4, :cond_47

    if-eqz v1, :cond_48

    .line 108
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    move-result v1

    cmpg-float v1, v1, v2

    if-gtz v1, :cond_47

    goto :goto_39

    :cond_47
    move-object/from16 v13, p3

    goto :goto_3a

    .line 109
    :cond_48
    :goto_39
    sget-object v1, Landroidx/databinding/g;->b:Lq8/W2;

    move-object/from16 v13, p3

    const v2, 0x7f0d0412

    const/4 v5, 0x1

    invoke-static {v11, v2, v13, v5, v1}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    move-result-object v1

    .line 110
    check-cast v1, Lq8/i9;

    .line 111
    iget-object v2, v1, Lq8/i9;->X:Landroid/widget/LinearLayout;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    move-result v4

    invoke-virtual {v2, v4}, Landroid/view/View;->setLayoutDirection(I)V

    .line 112
    iget-object v1, v1, Lq8/i9;->X:Landroid/widget/LinearLayout;

    iput-object v1, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    goto :goto_3b

    .line 113
    :goto_3a
    iput-object v13, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 114
    :goto_3b
    new-instance v5, Lkotlin/jvm/internal/F;

    invoke-direct {v5}, Lkotlin/jvm/internal/F;-><init>()V

    iget-object v1, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    iput-object v1, v5, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 115
    new-instance v0, Lcom/apple/android/music/player/m;

    const/16 v31, 0x7

    move-object/from16 v2, p0

    move-object v4, v14

    move/from16 v1, v23

    move-object/from16 v14, v32

    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/player/m;-><init>(ZLcom/apple/android/music/player/A;Lkotlin/jvm/internal/F;Ljava/lang/StringBuilder;Lkotlin/jvm/internal/F;)V

    move-object/from16 v32, v2

    move-object v2, v0

    move-object/from16 v0, v32

    move/from16 v32, v1

    move-object v1, v5

    .line 116
    iget v4, v0, Lcom/apple/android/music/player/A;->W:I

    const/16 v30, 0x1

    add-int/lit8 v5, v4, 0x1

    iput v5, v0, Lcom/apple/android/music/player/A;->W:I

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const/4 v5, 0x0

    .line 117
    :goto_3c
    invoke-interface/range {v36 .. v36}, Ljava/util/Collection;->isEmpty()Z

    move-result v23

    if-nez v23, :cond_5a

    .line 118
    invoke-virtual/range {v36 .. v36}, Ljava/util/LinkedList;->poll()Ljava/lang/Object;

    move-result-object v23

    move-object/from16 v25, v3

    move-object/from16 v3, v23

    check-cast v3, Lai/u;

    move-object/from16 v23, v5

    .line 119
    iget-object v5, v3, Lai/u;->a:Ljava/lang/Object;

    .line 120
    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    move-result v5

    move/from16 v41, v5

    iget-object v5, v3, Lai/u;->b:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    iget-object v3, v3, Lai/u;->c:Ljava/lang/Object;

    check-cast v3, Landroidx/databinding/ViewDataBinding;

    move-object/from16 v42, v5

    .line 121
    invoke-static/range {v41 .. v41}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v7, v5}, Landroid/util/ArrayMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    if-eqz v5, :cond_49

    .line 122
    iput v8, v5, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->f:I

    .line 123
    sget-object v41, Lkotlin/Unit;->a:Lkotlin/Unit;

    :cond_49
    if-eqz v5, :cond_4a

    .line 124
    iput v9, v5, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->g:I

    .line 125
    sget-object v41, Lkotlin/Unit;->a:Lkotlin/Unit;

    :cond_4a
    if-eqz v5, :cond_4b

    .line 126
    iput-object v4, v5, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->l:Ljava/lang/Integer;

    .line 127
    sget-object v41, Lkotlin/Unit;->a:Lkotlin/Unit;

    :cond_4b
    if-eqz v5, :cond_4c

    .line 128
    sget-object v41, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 129
    :cond_4c
    invoke-static/range {v42 .. v42}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v41

    invoke-virtual/range {v41 .. v41}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v41

    move-object/from16 v43, v4

    invoke-virtual/range {v41 .. v41}, Ljava/lang/String;->length()I

    move-result v4

    const/4 v6, 0x1

    if-ne v4, v6, :cond_4d

    const/4 v4, 0x1

    goto :goto_3d

    :cond_4d
    const/4 v4, 0x0

    :goto_3d
    if-eqz p2, :cond_4f

    if-eqz v5, :cond_4e

    .line 130
    iget v6, v5, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->d:I

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    :goto_3e
    move/from16 v41, v8

    move-object/from16 v8, p2

    goto :goto_3f

    :cond_4e
    const/4 v6, 0x0

    goto :goto_3e

    :goto_3f
    invoke-virtual {v8, v6}, Landroid/util/ArrayMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    goto :goto_40

    :cond_4f
    move/from16 v41, v8

    move-object/from16 v8, p2

    const/4 v6, 0x0

    :goto_40
    move/from16 v44, v4

    if-eqz v5, :cond_50

    .line 131
    iget v4, v5, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->d:I

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    :goto_41
    move-object/from16 v8, v38

    goto :goto_42

    :cond_50
    const/4 v4, 0x0

    goto :goto_41

    :goto_42
    invoke-virtual {v8, v4}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroidx/databinding/ViewDataBinding;

    if-eqz v26, :cond_51

    if-eqz v44, :cond_53

    :cond_51
    if-nez v29, :cond_52

    if-nez v12, :cond_52

    if-eqz v20, :cond_53

    :cond_52
    move/from16 v38, v12

    move-object v12, v2

    move/from16 v2, v33

    move/from16 v33, v38

    move-object/from16 v42, v7

    move-object/from16 v44, v8

    move-object/from16 v38, v10

    move-object/from16 v45, v14

    move-object/from16 v8, v25

    move-object v14, v4

    move-object v10, v5

    move-object v7, v6

    move/from16 v25, v9

    move-object v9, v1

    const/4 v1, 0x0

    goto :goto_43

    .line 132
    :cond_53
    invoke-virtual {v2, v4}, Lcom/apple/android/music/player/m;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    iget-object v3, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    check-cast v3, Landroid/view/ViewGroup;

    move-object/from16 v38, v1

    new-instance v1, LSb/p5;

    move-object/from16 v44, v8

    const/4 v8, 0x4

    invoke-direct {v1, v0, v8}, LSb/p5;-><init>(Ljava/lang/Object;I)V

    move-object/from16 v23, v6

    new-instance v6, Lcom/apple/android/music/player/n;

    invoke-direct {v6, v13, v5, v15}, Lcom/apple/android/music/player/n;-><init>(Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;I)V

    move v8, v12

    move-object v12, v2

    move/from16 v2, v33

    move/from16 v33, v8

    move-object/from16 v45, v14

    move-object/from16 v8, v25

    move-object v14, v4

    move/from16 v25, v9

    move-object/from16 v9, v38

    move/from16 v4, p4

    move-object/from16 v38, v10

    move-object v10, v5

    move-object v5, v1

    move-object/from16 v1, v42

    move-object/from16 v42, v7

    move-object/from16 v7, v23

    invoke-virtual/range {v0 .. v6}, Lcom/apple/android/music/player/A;->v0(Ljava/lang/String;ZLandroid/view/ViewGroup;ILoi/l;Loi/p;)Ljava/util/ArrayList;

    move-result-object v5

    .line 134
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    const/4 v1, 0x0

    if-eqz v10, :cond_54

    .line 135
    iput-object v1, v10, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->i:Landroidx/databinding/ViewDataBinding;

    .line 136
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    :cond_54
    if-eqz v10, :cond_55

    .line 137
    iput-object v5, v10, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->k:Ljava/util/ArrayList;

    .line 138
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    :cond_55
    move-object/from16 v10, v40

    goto :goto_46

    :goto_43
    if-eqz v32, :cond_56

    .line 139
    iget-object v4, v8, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    check-cast v4, Landroid/view/ViewGroup;

    .line 140
    sget-object v5, Landroidx/databinding/g;->b:Lq8/W2;

    const v1, 0x7f0d041a

    const/4 v6, 0x0

    invoke-static {v11, v1, v4, v6, v5}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    move-result-object v4

    .line 141
    check-cast v4, Lq8/y9;

    iget-object v1, v4, Lq8/y9;->X:Landroid/widget/LinearLayout;

    .line 142
    iget-object v4, v3, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 143
    invoke-virtual {v1, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    if-eqz v14, :cond_57

    .line 144
    iget-object v4, v14, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    invoke-virtual {v1, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    goto :goto_44

    .line 145
    :cond_56
    iget-object v1, v3, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 146
    :cond_57
    :goto_44
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 147
    iget-object v4, v8, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    check-cast v4, Landroid/view/ViewGroup;

    invoke-virtual {v4, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 148
    invoke-virtual {v13}, Lcom/google/android/flexbox/FlexboxLayout;->getFlexItemCount()I

    move-result v1

    const/16 v30, 0x1

    add-int/lit8 v1, v1, -0x1

    if-eqz v10, :cond_58

    .line 149
    iget-object v4, v10, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->n:Ljava/util/LinkedHashMap;

    if-eqz v4, :cond_58

    .line 150
    new-instance v5, Lcom/apple/android/music/utils/t0;

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    move-object/from16 v10, v40

    invoke-direct {v5, v10, v1}, Lcom/apple/android/music/utils/t0;-><init>(Ljava/io/Serializable;Ljava/lang/Object;)V

    invoke-interface {v4, v3, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/utils/t0;

    goto :goto_45

    :cond_58
    move-object/from16 v10, v40

    :goto_45
    move-object/from16 v5, v23

    :goto_46
    if-eqz v32, :cond_59

    if-eqz v14, :cond_59

    .line 151
    invoke-virtual {v13}, Lcom/google/android/flexbox/FlexboxLayout;->getFlexItemCount()I

    move-result v1

    const/16 v30, 0x1

    add-int/lit8 v1, v1, -0x1

    if-eqz v7, :cond_59

    .line 152
    iget-object v3, v7, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->n:Ljava/util/LinkedHashMap;

    if-eqz v3, :cond_59

    .line 153
    new-instance v4, Lcom/apple/android/music/utils/t0;

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-direct {v4, v10, v1}, Lcom/apple/android/music/utils/t0;-><init>(Ljava/io/Serializable;Ljava/lang/Object;)V

    invoke-interface {v3, v14, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/utils/t0;

    :cond_59
    move/from16 v1, v33

    move/from16 v33, v2

    move-object v2, v12

    move v12, v1

    move/from16 v6, p4

    move-object v3, v8

    move-object v1, v9

    move-object/from16 v40, v10

    move/from16 v9, v25

    move-object/from16 v10, v38

    move/from16 v8, v41

    move-object/from16 v7, v42

    move-object/from16 v4, v43

    move-object/from16 v38, v44

    move-object/from16 v14, v45

    goto/16 :goto_3c

    :cond_5a
    move/from16 v23, v12

    move-object v12, v2

    move/from16 v2, v33

    move/from16 v33, v23

    move-object/from16 v43, v4

    move-object/from16 v23, v5

    move-object/from16 v42, v7

    move/from16 v41, v8

    move/from16 v25, v9

    move-object/from16 v45, v14

    move-object/from16 v44, v38

    move-object v9, v1

    move-object v8, v3

    move-object/from16 v38, v10

    move-object/from16 v10, v40

    if-eqz v26, :cond_5c

    if-eqz v21, :cond_5b

    goto :goto_47

    :cond_5b
    move-object/from16 v7, v19

    goto :goto_48

    :cond_5c
    :goto_47
    if-nez v29, :cond_5d

    if-nez v33, :cond_5d

    if-eqz v20, :cond_5b

    move-object/from16 v7, v19

    move-object/from16 v1, v22

    move-object/from16 v9, v28

    move-object/from16 v14, v45

    const/16 v17, 0x0

    goto :goto_49

    .line 154
    :goto_48
    invoke-virtual {v12, v7}, Lcom/apple/android/music/player/m;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 155
    iget-object v1, v9, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    move-object v3, v1

    check-cast v3, Landroid/view/ViewGroup;

    new-instance v5, LS/Q;

    const/4 v1, 0x3

    invoke-direct {v5, v0, v1}, LS/Q;-><init>(Ljava/lang/Object;I)V

    new-instance v6, LBa/b;

    move-object/from16 v9, v28

    const/4 v4, 0x1

    invoke-direct {v6, v15, v4, v13, v9}, LBa/b;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    move/from16 v4, p4

    move-object/from16 v1, v22

    const/16 v17, 0x0

    invoke-virtual/range {v0 .. v6}, Lcom/apple/android/music/player/A;->v0(Ljava/lang/String;ZLandroid/view/ViewGroup;ILoi/l;Loi/p;)Ljava/util/ArrayList;

    move-result-object v2

    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    move-object/from16 v14, v17

    const/4 v5, 0x0

    const/16 v30, 0x1

    goto :goto_4c

    :cond_5d
    move-object/from16 v7, v19

    move-object/from16 v1, v22

    move-object/from16 v9, v28

    const/16 v17, 0x0

    move-object/from16 v14, v45

    .line 156
    :goto_49
    iget-object v0, v14, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    if-eqz v32, :cond_5f

    .line 157
    iget-object v2, v8, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    check-cast v2, Landroid/view/ViewGroup;

    .line 158
    sget-object v3, Landroidx/databinding/g;->b:Lq8/W2;

    const v4, 0x7f0d041a

    const/4 v5, 0x0

    invoke-static {v11, v4, v2, v5, v3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    move-result-object v2

    .line 159
    check-cast v2, Lq8/y9;

    iget-object v2, v2, Lq8/y9;->X:Landroid/widget/LinearLayout;

    .line 160
    invoke-virtual {v2, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    if-eqz v7, :cond_5e

    .line 161
    iget-object v0, v7, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    goto :goto_4a

    :cond_5e
    move-object/from16 v0, v17

    :goto_4a
    invoke-virtual {v2, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    move-object v0, v2

    goto :goto_4b

    :cond_5f
    const/4 v5, 0x0

    .line 162
    :goto_4b
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 163
    iget-object v2, v8, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    check-cast v2, Landroid/view/ViewGroup;

    invoke-virtual {v2, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 164
    invoke-virtual {v13}, Lcom/google/android/flexbox/FlexboxLayout;->getFlexItemCount()I

    move-result v0

    const/16 v30, 0x1

    add-int/lit8 v0, v0, -0x1

    .line 165
    new-instance v2, Lcom/apple/android/music/utils/t0;

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-direct {v2, v10, v0}, Lcom/apple/android/music/utils/t0;-><init>(Ljava/io/Serializable;Ljava/lang/Object;)V

    invoke-interface {v9, v14, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v2, v23

    :goto_4c
    if-eqz v32, :cond_60

    if-eqz v7, :cond_60

    .line 166
    invoke-virtual {v13}, Lcom/google/android/flexbox/FlexboxLayout;->getFlexItemCount()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    .line 167
    new-instance v3, Lcom/apple/android/music/utils/t0;

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-direct {v3, v10, v0}, Lcom/apple/android/music/utils/t0;-><init>(Ljava/io/Serializable;Ljava/lang/Object;)V

    move-object/from16 v0, v39

    invoke-interface {v0, v7, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_4d

    :cond_60
    move-object/from16 v0, v39

    :goto_4d
    move/from16 v23, v25

    move/from16 v22, v41

    move-object/from16 v4, v43

    :goto_4e
    if-eqz v14, :cond_61

    .line 168
    invoke-static {v14}, Lcom/apple/android/music/player/A;->w0(Landroidx/databinding/ViewDataBinding;)Lcom/apple/android/music/common/views/CustomTextView;

    move-result-object v3

    .line 169
    new-instance v6, Lv2/b$a;

    .line 170
    invoke-virtual {v3}, Landroid/widget/TextView;->getTextMetricsParams()Landroid/text/PrecomputedText$Params;

    move-result-object v7

    .line 171
    invoke-direct {v6, v7}, Lv2/b$a;-><init>(Landroid/text/PrecomputedText$Params;)V

    .line 172
    invoke-static {v1, v6}, Lv2/b;->a(Ljava/lang/CharSequence;Lv2/b$a;)Lv2/b$b;

    move-result-object v6

    invoke-virtual {v3, v6}, Lq/A;->setTextFuture(Ljava/util/concurrent/Future;)V

    :cond_61
    move-object/from16 v3, v16

    .line 173
    new-instance v16, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 174
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->getLyricsLine()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    move-result-object v6

    invoke-virtual {v6}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    move-result-object v6

    invoke-virtual {v6}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getLineId()I

    move-result v6

    .line 175
    invoke-static {v1}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v19

    .line 176
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/LyricsTiming;->getBegin()I

    move-result v20

    .line 177
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/LyricsTiming;->getDuration()I

    move-result v21

    .line 178
    instance-of v1, v14, Lq8/G9;

    if-eqz v1, :cond_62

    move-object v1, v14

    check-cast v1, Lq8/G9;

    move-object/from16 v25, v1

    goto :goto_4f

    :cond_62
    move-object/from16 v25, v17

    .line 179
    :goto_4f
    instance-of v1, v14, Lq8/E9;

    if-eqz v1, :cond_63

    move-object v1, v14

    check-cast v1, Lq8/E9;

    move-object/from16 v26, v1

    :goto_50
    move/from16 v17, v6

    goto :goto_51

    :cond_63
    move-object/from16 v26, v17

    goto :goto_50

    .line 180
    :goto_51
    invoke-direct/range {v16 .. v26}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;-><init>(IILjava/lang/String;IIIIZLandroidx/databinding/ViewDataBinding;Landroidx/databinding/ViewDataBinding;)V

    move-object/from16 v1, v16

    if-eqz v2, :cond_64

    .line 181
    iput-object v2, v1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->k:Ljava/util/ArrayList;

    :cond_64
    if-eqz v4, :cond_65

    .line 182
    iput-object v4, v1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->l:Ljava/lang/Integer;

    const/4 v4, 0x1

    .line 183
    iput-boolean v4, v1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->m:Z

    .line 184
    :cond_65
    iget-object v2, v1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->n:Ljava/util/LinkedHashMap;

    .line 185
    invoke-interface {v2, v9}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    move-object/from16 v7, v42

    .line 186
    invoke-virtual {v7, v2, v1}, Landroid/util/ArrayMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz v32, :cond_66

    if-eqz v38, :cond_66

    move-object/from16 v1, v38

    .line 187
    iget-object v1, v1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->n:Ljava/util/LinkedHashMap;

    .line 188
    invoke-interface {v1, v0}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    :cond_66
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    :goto_52
    const/16 v30, 0x1

    goto :goto_53

    :cond_67
    move/from16 v15, p5

    move-object v7, v1

    move-object/from16 v36, v2

    move-object/from16 v44, v3

    move/from16 v37, v5

    move/from16 v35, v13

    move-object/from16 v10, v28

    const/4 v5, 0x0

    const/16 v31, 0x7

    move-object/from16 v13, p3

    .line 189
    invoke-static {}, LC3/k;->e()V

    goto :goto_52

    :goto_53
    add-int/lit8 v6, v35, 0x1

    move-object/from16 v0, p0

    move-object/from16 v8, p2

    move/from16 v4, p4

    move v13, v5

    move-object v1, v7

    move-object v14, v10

    move/from16 v15, v30

    move-object/from16 v2, v36

    move/from16 v5, v37

    move-object/from16 v3, v44

    move-object/from16 v7, p1

    goto/16 :goto_2

    :cond_68
    move-object v7, v1

    .line 190
    invoke-virtual {v7}, Landroid/util/ArrayMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    const-string v1, "<get-entries>(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0x3f

    move-object/from16 p0, v0

    move-object/from16 p3, v1

    move-object/from16 p4, v2

    move-object/from16 p1, v3

    move-object/from16 p2, v4

    move/from16 p5, v5

    invoke-static/range {p0 .. p5}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    return-object v7
.end method

.method public final d()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/A;->p:Lcom/apple/android/music/ttml/j;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/j;->b()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v2, 0x1

    .line 11
    add-int/2addr v0, v2

    .line 12
    iget p0, p0, Lcom/apple/android/music/player/A;->F:I

    .line 13
    .line 14
    const/4 v3, -0x1

    .line 15
    if-ne p0, v3, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v1, v2

    .line 19
    :goto_0
    add-int/2addr v0, v1

    .line 20
    return v0

    .line 21
    :cond_1
    return v1
.end method

.method public final e(I)J
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/A;->p:Lcom/apple/android/music/ttml/j;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/A;->f(I)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x1

    .line 10
    if-eq v1, v2, :cond_1

    .line 11
    .line 12
    const/4 v3, 0x3

    .line 13
    if-eq v1, v3, :cond_0

    .line 14
    .line 15
    const-wide/32 p0, 0x7f0a06a1

    .line 16
    .line 17
    .line 18
    return-wide p0

    .line 19
    :cond_0
    invoke-virtual {p0, p1, v2}, Lcom/apple/android/music/player/A;->F(IZ)I

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    invoke-virtual {v0, p0}, Lcom/apple/android/music/ttml/j;->a(I)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getLineId()I

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    int-to-long p0, p0

    .line 36
    return-wide p0

    .line 37
    :cond_1
    const-wide/32 p0, 0x7f0a06a7

    .line 38
    .line 39
    .line 40
    return-wide p0

    .line 41
    :cond_2
    int-to-long p0, p1

    .line 42
    return-wide p0
.end method

.method public final e0(Ljava/lang/Integer;[Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Ljava/util/List;Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;ZZZI)Ljava/util/ArrayList;
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v8, p2

    .line 4
    .line 5
    move-object/from16 v3, p5

    .line 6
    .line 7
    const/4 v9, 0x2

    .line 8
    new-instance v11, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    array-length v12, v8

    .line 14
    const/4 v14, 0x0

    .line 15
    :goto_0
    if-ge v14, v12, :cond_1e

    .line 16
    .line 17
    aget-object v4, v8, v14

    .line 18
    .line 19
    iget v0, v4, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->c:I

    .line 20
    .line 21
    if-nez p1, :cond_1

    .line 22
    .line 23
    :cond_0
    move-object/from16 v6, p3

    .line 24
    .line 25
    move-object v15, v3

    .line 26
    move/from16 v19, v9

    .line 27
    .line 28
    const/16 v16, 0x0

    .line 29
    .line 30
    goto/16 :goto_11

    .line 31
    .line 32
    :cond_1
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Integer;->intValue()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-ne v0, v2, :cond_0

    .line 37
    .line 38
    invoke-static/range {p4 .. p4}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Landroidx/databinding/ViewDataBinding;

    .line 43
    .line 44
    invoke-static/range {p4 .. p4}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    move-object v6, v2

    .line 49
    check-cast v6, Landroidx/databinding/ViewDataBinding;

    .line 50
    .line 51
    const-string v2, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordPronunciationBgBinding"

    .line 52
    .line 53
    if-nez p7, :cond_5

    .line 54
    .line 55
    instance-of v5, v0, Lq8/G9;

    .line 56
    .line 57
    if-eqz v5, :cond_2

    .line 58
    .line 59
    check-cast v0, Lq8/G9;

    .line 60
    .line 61
    iget-object v0, v0, Lq8/G9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_2
    instance-of v5, v0, Lq8/E9;

    .line 65
    .line 66
    if-eqz v5, :cond_3

    .line 67
    .line 68
    check-cast v0, Lq8/E9;

    .line 69
    .line 70
    iget-object v0, v0, Lq8/E9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_3
    instance-of v5, v0, Lq8/K9;

    .line 74
    .line 75
    if-eqz v5, :cond_4

    .line 76
    .line 77
    check-cast v0, Lq8/K9;

    .line 78
    .line 79
    iget-object v0, v0, Lq8/K9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_4
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    check-cast v0, Lq8/I9;

    .line 86
    .line 87
    iget-object v0, v0, Lq8/I9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_5
    instance-of v0, v6, Lq8/G9;

    .line 91
    .line 92
    if-eqz v0, :cond_6

    .line 93
    .line 94
    move-object v0, v6

    .line 95
    check-cast v0, Lq8/G9;

    .line 96
    .line 97
    iget-object v0, v0, Lq8/G9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_6
    instance-of v0, v6, Lq8/E9;

    .line 101
    .line 102
    if-eqz v0, :cond_7

    .line 103
    .line 104
    move-object v0, v6

    .line 105
    check-cast v0, Lq8/E9;

    .line 106
    .line 107
    iget-object v0, v0, Lq8/E9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_7
    instance-of v0, v6, Lq8/K9;

    .line 111
    .line 112
    if-eqz v0, :cond_8

    .line 113
    .line 114
    move-object v0, v6

    .line 115
    check-cast v0, Lq8/K9;

    .line 116
    .line 117
    iget-object v0, v0, Lq8/K9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_8
    invoke-static {v6, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    move-object v0, v6

    .line 124
    check-cast v0, Lq8/I9;

    .line 125
    .line 126
    iget-object v0, v0, Lq8/I9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 127
    .line 128
    :goto_1
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    move-object/from16 v2, p4

    .line 132
    .line 133
    check-cast v2, Ljava/lang/Iterable;

    .line 134
    .line 135
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    const/4 v5, 0x0

    .line 140
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 141
    .line 142
    .line 143
    move-result v7

    .line 144
    if-eqz v7, :cond_9

    .line 145
    .line 146
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v7

    .line 150
    check-cast v7, Landroidx/databinding/ViewDataBinding;

    .line 151
    .line 152
    iget-object v7, v7, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 153
    .line 154
    invoke-virtual {v7}, Landroid/view/View;->getWidth()I

    .line 155
    .line 156
    .line 157
    move-result v7

    .line 158
    add-int/2addr v5, v7

    .line 159
    goto :goto_2

    .line 160
    :cond_9
    invoke-static {v0, v3}, Lcom/apple/android/music/utils/i1;->z(Lcom/apple/android/music/common/views/CustomTextView;Lcom/google/android/flexbox/FlexboxLayout;)Lkotlin/Pair;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    invoke-virtual {v2}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v7

    .line 168
    check-cast v7, Ljava/lang/Number;

    .line 169
    .line 170
    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    .line 171
    .line 172
    .line 173
    move-result v7

    .line 174
    invoke-virtual {v2}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    check-cast v2, Ljava/lang/Number;

    .line 179
    .line 180
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 181
    .line 182
    .line 183
    int-to-float v2, v7

    .line 184
    invoke-virtual {v3}, Landroid/view/View;->getScaleX()F

    .line 185
    .line 186
    .line 187
    move-result v7

    .line 188
    div-float/2addr v2, v7

    .line 189
    if-nez p7, :cond_a

    .line 190
    .line 191
    goto :goto_3

    .line 192
    :cond_a
    int-to-float v7, v5

    .line 193
    add-float/2addr v2, v7

    .line 194
    :goto_3
    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    .line 195
    .line 196
    .line 197
    move-result v7

    .line 198
    const/16 v16, 0x0

    .line 199
    .line 200
    invoke-virtual {v3}, Landroid/view/View;->getMeasuredWidth()I

    .line 201
    .line 202
    .line 203
    move-result v13

    .line 204
    invoke-static {v7, v13}, Ljava/lang/Math;->max(II)I

    .line 205
    .line 206
    .line 207
    move-result v7

    .line 208
    int-to-float v7, v7

    .line 209
    div-float/2addr v2, v7

    .line 210
    invoke-virtual {v3}, Landroid/view/View;->getScaleX()F

    .line 211
    .line 212
    .line 213
    new-instance v13, Lkotlin/jvm/internal/C;

    .line 214
    .line 215
    invoke-direct {v13}, Lkotlin/jvm/internal/C;-><init>()V

    .line 216
    .line 217
    .line 218
    int-to-float v15, v5

    .line 219
    div-float/2addr v15, v7

    .line 220
    iput v15, v13, Lkotlin/jvm/internal/C;->a:F

    .line 221
    .line 222
    if-nez p7, :cond_b

    .line 223
    .line 224
    iget v15, v4, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->i:F

    .line 225
    .line 226
    invoke-static {v15, v2}, Ljava/lang/Math;->max(FF)F

    .line 227
    .line 228
    .line 229
    move-result v15

    .line 230
    goto :goto_4

    .line 231
    :cond_b
    iget v15, v4, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->i:F

    .line 232
    .line 233
    invoke-static {v15, v2}, Ljava/lang/Math;->min(FF)F

    .line 234
    .line 235
    .line 236
    move-result v15

    .line 237
    :goto_4
    if-nez p7, :cond_c

    .line 238
    .line 239
    sub-float v2, v15, v2

    .line 240
    .line 241
    goto :goto_5

    .line 242
    :cond_c
    sub-float/2addr v2, v15

    .line 243
    :goto_5
    iget v10, v13, Lkotlin/jvm/internal/C;->a:F

    .line 244
    .line 245
    sub-float/2addr v10, v2

    .line 246
    iput v10, v13, Lkotlin/jvm/internal/C;->a:F

    .line 247
    .line 248
    iget v2, v1, Lcom/apple/android/music/player/A;->b0:F

    .line 249
    .line 250
    div-float/2addr v2, v7

    .line 251
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    :goto_6
    instance-of v7, v0, Landroid/view/View;

    .line 256
    .line 257
    if-eqz v7, :cond_e

    .line 258
    .line 259
    check-cast v0, Landroid/view/View;

    .line 260
    .line 261
    sget-object v7, Landroidx/databinding/g;->a:Landroidx/databinding/DataBinderMapperImpl;

    .line 262
    .line 263
    invoke-static {v0}, Landroidx/databinding/ViewDataBinding;->o(Landroid/view/View;)Landroidx/databinding/ViewDataBinding;

    .line 264
    .line 265
    .line 266
    move-result-object v7

    .line 267
    instance-of v10, v7, Lq8/y9;

    .line 268
    .line 269
    if-eqz v10, :cond_d

    .line 270
    .line 271
    goto :goto_7

    .line 272
    :cond_d
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    goto :goto_6

    .line 277
    :cond_e
    const/4 v7, 0x0

    .line 278
    :goto_7
    check-cast v7, Lq8/y9;

    .line 279
    .line 280
    if-eqz v7, :cond_f

    .line 281
    .line 282
    iget-object v0, v7, Lq8/y9;->X:Landroid/widget/LinearLayout;

    .line 283
    .line 284
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 285
    .line 286
    .line 287
    move-result v0

    .line 288
    if-ge v5, v0, :cond_f

    .line 289
    .line 290
    const/4 v7, 0x1

    .line 291
    goto :goto_8

    .line 292
    :cond_f
    move/from16 v7, v16

    .line 293
    .line 294
    :goto_8
    iget v0, v13, Lkotlin/jvm/internal/C;->a:F

    .line 295
    .line 296
    move-object/from16 v5, p3

    .line 297
    .line 298
    invoke-static/range {v2 .. v7}, Lcom/apple/android/music/player/A;->d0(FLcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Landroidx/databinding/ViewDataBinding;Z)F

    .line 299
    .line 300
    .line 301
    move-result v7

    .line 302
    add-float/2addr v0, v7

    .line 303
    iput v0, v13, Lkotlin/jvm/internal/C;->a:F

    .line 304
    .line 305
    const/4 v3, 0x0

    .line 306
    cmpg-float v0, v0, v3

    .line 307
    .line 308
    if-gtz v0, :cond_11

    .line 309
    .line 310
    move-object/from16 v6, p3

    .line 311
    .line 312
    move-object/from16 v15, p5

    .line 313
    .line 314
    move/from16 v19, v9

    .line 315
    .line 316
    :cond_10
    :goto_9
    const/16 v17, 0x1

    .line 317
    .line 318
    goto/16 :goto_14

    .line 319
    .line 320
    :cond_11
    if-nez p8, :cond_13

    .line 321
    .line 322
    if-eqz p7, :cond_12

    .line 323
    .line 324
    iget-object v0, v1, Lcom/apple/android/music/player/A;->R:[I

    .line 325
    .line 326
    :goto_a
    move-object v7, v0

    .line 327
    goto :goto_b

    .line 328
    :cond_12
    iget-object v0, v1, Lcom/apple/android/music/player/A;->Q:[I

    .line 329
    .line 330
    goto :goto_a

    .line 331
    :cond_13
    if-eqz p7, :cond_14

    .line 332
    .line 333
    iget-object v0, v1, Lcom/apple/android/music/player/A;->a0:[I

    .line 334
    .line 335
    goto :goto_a

    .line 336
    :cond_14
    iget-object v0, v1, Lcom/apple/android/music/player/A;->Z:[I

    .line 337
    .line 338
    goto :goto_a

    .line 339
    :goto_b
    const/high16 v18, 0x3f800000    # 1.0f

    .line 340
    .line 341
    new-array v0, v9, [F

    .line 342
    .line 343
    fill-array-data v0, :array_0

    .line 344
    .line 345
    .line 346
    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 347
    .line 348
    .line 349
    move-result-object v0

    .line 350
    move/from16 v3, p9

    .line 351
    .line 352
    int-to-long v9, v3

    .line 353
    invoke-virtual {v0, v9, v10}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 354
    .line 355
    .line 356
    new-instance v5, Landroid/view/animation/LinearInterpolator;

    .line 357
    .line 358
    invoke-direct {v5}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 359
    .line 360
    .line 361
    invoke-virtual {v0, v5}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 362
    .line 363
    .line 364
    move-object v5, v0

    .line 365
    new-instance v0, Lcom/apple/android/music/player/u;

    .line 366
    .line 367
    move-object v3, v5

    .line 368
    move v5, v2

    .line 369
    move v2, v15

    .line 370
    move-object v15, v3

    .line 371
    move-object v3, v13

    .line 372
    move-object v13, v6

    .line 373
    move-object v6, v4

    .line 374
    move-object v4, v1

    .line 375
    move/from16 v1, p7

    .line 376
    .line 377
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/player/u;-><init>(ZFLkotlin/jvm/internal/C;Lcom/apple/android/music/player/A;FLcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;[I)V

    .line 378
    .line 379
    .line 380
    move-object v4, v6

    .line 381
    invoke-virtual {v15, v0}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 382
    .line 383
    .line 384
    invoke-virtual {v11, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 385
    .line 386
    .line 387
    move-object/from16 v6, p3

    .line 388
    .line 389
    iget-object v0, v6, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->n:Ljava/util/LinkedHashMap;

    .line 390
    .line 391
    invoke-virtual {v0, v13}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 392
    .line 393
    .line 394
    move-result-object v0

    .line 395
    check-cast v0, Lcom/apple/android/music/utils/t0;

    .line 396
    .line 397
    if-eqz v0, :cond_17

    .line 398
    .line 399
    iget-object v0, v0, Lcom/apple/android/music/utils/t0;->a:Ljava/lang/Object;

    .line 400
    .line 401
    check-cast v0, Ljava/lang/Number;

    .line 402
    .line 403
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 404
    .line 405
    .line 406
    move-result v0

    .line 407
    move-object/from16 v15, p5

    .line 408
    .line 409
    invoke-virtual {v15, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 410
    .line 411
    .line 412
    move-result-object v1

    .line 413
    move/from16 v20, v2

    .line 414
    .line 415
    iget v2, v4, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->d:I

    .line 416
    .line 417
    if-ne v0, v2, :cond_18

    .line 418
    .line 419
    instance-of v0, v1, Landroid/view/ViewGroup;

    .line 420
    .line 421
    if-eqz v0, :cond_15

    .line 422
    .line 423
    move-object v0, v1

    .line 424
    check-cast v0, Landroid/view/ViewGroup;

    .line 425
    .line 426
    goto :goto_c

    .line 427
    :cond_15
    const/4 v0, 0x0

    .line 428
    :goto_c
    if-eqz v0, :cond_16

    .line 429
    .line 430
    invoke-static {v13}, Lcom/apple/android/music/player/A;->w0(Landroidx/databinding/ViewDataBinding;)Lcom/apple/android/music/common/views/CustomTextView;

    .line 431
    .line 432
    .line 433
    move-result-object v1

    .line 434
    invoke-static {v0, v1}, Lcom/apple/android/music/player/A;->r0(Landroid/view/ViewGroup;Lcom/apple/android/music/common/views/CustomTextView;)Z

    .line 435
    .line 436
    .line 437
    move-result v0

    .line 438
    if-nez v0, :cond_16

    .line 439
    .line 440
    goto :goto_d

    .line 441
    :cond_16
    const/4 v0, 0x1

    .line 442
    goto :goto_e

    .line 443
    :cond_17
    move-object/from16 v15, p5

    .line 444
    .line 445
    move/from16 v20, v2

    .line 446
    .line 447
    :cond_18
    :goto_d
    move/from16 v0, v16

    .line 448
    .line 449
    :goto_e
    if-eqz p6, :cond_1b

    .line 450
    .line 451
    if-eqz v0, :cond_1b

    .line 452
    .line 453
    if-nez p7, :cond_19

    .line 454
    .line 455
    iget v0, v3, Lkotlin/jvm/internal/C;->a:F

    .line 456
    .line 457
    add-float v0, v20, v0

    .line 458
    .line 459
    goto :goto_f

    .line 460
    :cond_19
    iget v0, v3, Lkotlin/jvm/internal/C;->a:F

    .line 461
    .line 462
    sub-float v0, v20, v0

    .line 463
    .line 464
    :goto_f
    if-nez p7, :cond_1a

    .line 465
    .line 466
    const/4 v1, 0x1

    .line 467
    int-to-float v2, v1

    .line 468
    mul-float v1, v5, v18

    .line 469
    .line 470
    add-float/2addr v1, v2

    .line 471
    goto :goto_10

    .line 472
    :cond_1a
    mul-float v2, v5, v18

    .line 473
    .line 474
    neg-float v1, v2

    .line 475
    :goto_10
    new-instance v13, LN7/d;

    .line 476
    .line 477
    const-string v2, "KARAOKE_SPLIT_ON_CHARS_LANGUAGES_RUSH_GRADIENT_TAG"

    .line 478
    .line 479
    invoke-direct {v13, v2}, LN7/d;-><init>(Ljava/lang/String;)V

    .line 480
    .line 481
    .line 482
    const/4 v2, 0x2

    .line 483
    new-array v3, v2, [F

    .line 484
    .line 485
    aput v0, v3, v16

    .line 486
    .line 487
    const/16 v17, 0x1

    .line 488
    .line 489
    aput v1, v3, v17

    .line 490
    .line 491
    invoke-virtual {v13, v3}, Landroid/animation/ValueAnimator;->setFloatValues([F)V

    .line 492
    .line 493
    .line 494
    invoke-virtual {v13, v9, v10}, Landroid/animation/Animator;->setStartDelay(J)V

    .line 495
    .line 496
    .line 497
    const-wide/16 v0, 0x1f4

    .line 498
    .line 499
    invoke-virtual {v13, v0, v1}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 500
    .line 501
    .line 502
    new-instance v0, Landroid/view/animation/LinearInterpolator;

    .line 503
    .line 504
    invoke-direct {v0}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 505
    .line 506
    .line 507
    invoke-virtual {v13, v0}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 508
    .line 509
    .line 510
    new-instance v0, Lcom/apple/android/music/player/v;

    .line 511
    .line 512
    move-object/from16 v1, p0

    .line 513
    .line 514
    move/from16 v3, p7

    .line 515
    .line 516
    move/from16 v19, v2

    .line 517
    .line 518
    move v2, v5

    .line 519
    move-object v5, v7

    .line 520
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/player/v;-><init>(Lcom/apple/android/music/player/A;FZLcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;[I)V

    .line 521
    .line 522
    .line 523
    invoke-virtual {v13, v0}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 524
    .line 525
    .line 526
    invoke-virtual {v11, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 527
    .line 528
    .line 529
    goto/16 :goto_9

    .line 530
    .line 531
    :cond_1b
    const/16 v19, 0x2

    .line 532
    .line 533
    move-object/from16 v1, p0

    .line 534
    .line 535
    goto/16 :goto_9

    .line 536
    .line 537
    :goto_11
    if-nez p6, :cond_10

    .line 538
    .line 539
    if-nez p8, :cond_1c

    .line 540
    .line 541
    iget-object v0, v1, Lcom/apple/android/music/player/A;->O:[I

    .line 542
    .line 543
    goto :goto_12

    .line 544
    :cond_1c
    iget-object v0, v1, Lcom/apple/android/music/player/A;->X:[I

    .line 545
    .line 546
    :goto_12
    if-eqz p7, :cond_1d

    .line 547
    .line 548
    const/high16 v2, -0x40800000    # -1.0f

    .line 549
    .line 550
    goto :goto_13

    .line 551
    :cond_1d
    const/high16 v2, 0x40000000    # 2.0f

    .line 552
    .line 553
    :goto_13
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 554
    .line 555
    .line 556
    move-result-object v2

    .line 557
    const/4 v3, 0x0

    .line 558
    invoke-virtual {v4, v0, v3, v2}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->b([I[FLjava/lang/Float;)V

    .line 559
    .line 560
    .line 561
    goto/16 :goto_9

    .line 562
    .line 563
    :goto_14
    add-int/lit8 v14, v14, 0x1

    .line 564
    .line 565
    move-object v3, v15

    .line 566
    move/from16 v9, v19

    .line 567
    .line 568
    goto/16 :goto_0

    .line 569
    .line 570
    :cond_1e
    return-object v11

    .line 571
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final f(I)I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/A;->p:Lcom/apple/android/music/ttml/j;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eqz v0, :cond_5

    .line 5
    .line 6
    iget p0, p0, Lcom/apple/android/music/player/A;->F:I

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    const/4 v3, 0x3

    .line 10
    if-ne p0, v1, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/j;->b()I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-ge p1, p0, :cond_0

    .line 17
    .line 18
    return v3

    .line 19
    :cond_0
    return v2

    .line 20
    :cond_1
    if-ge p1, p0, :cond_2

    .line 21
    .line 22
    return v3

    .line 23
    :cond_2
    if-ne p1, p0, :cond_3

    .line 24
    .line 25
    const/4 p0, 0x2

    .line 26
    return p0

    .line 27
    :cond_3
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/j;->b()I

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-gt p1, p0, :cond_4

    .line 32
    .line 33
    return v3

    .line 34
    :cond_4
    return v2

    .line 35
    :cond_5
    return v1
.end method

.method public final g0()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/A;->d0:Landroid/util/SparseArray;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public final j0(Lcom/apple/android/music/player/A$a;I)V
    .locals 43

    move-object/from16 v1, p0

    move-object/from16 v10, p1

    move/from16 v12, p2

    .line 1
    iget-object v0, v10, Lcom/apple/android/music/player/i1$b;->u:Landroidx/databinding/ViewDataBinding;

    const-string v15, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsLineKaraokeBinding"

    invoke-static {v0, v15}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v6, v0

    check-cast v6, Lq8/o9;

    .line 2
    iget-object v0, v1, Lcom/apple/android/music/player/A;->r:Ljava/util/TreeSet;

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/util/TreeSet;->contains(Ljava/lang/Object;)Z

    move-result v2

    iget-object v3, v1, Lcom/apple/android/music/player/A;->s:Ljava/util/TreeSet;

    if-eqz v2, :cond_0

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/util/TreeSet;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    .line 3
    :goto_0
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v0, v7}, Ljava/util/TreeSet;->contains(Ljava/lang/Object;)Z

    move-result v7

    iget v8, v1, Lcom/apple/android/music/player/A;->C:F

    iget-object v9, v6, Lq8/o9;->Y:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    if-eqz v7, :cond_2

    .line 4
    iget-boolean v7, v10, Lcom/apple/android/music/player/A$a;->D:Z

    if-nez v7, :cond_2

    .line 5
    invoke-virtual {v9}, Landroid/view/View;->getScaleX()F

    move-result v7

    cmpg-float v7, v7, v8

    if-nez v7, :cond_1

    goto :goto_1

    :cond_1
    const/4 v7, 0x1

    goto :goto_2

    :cond_2
    :goto_1
    const/4 v7, 0x0

    .line 6
    :goto_2
    iget-object v11, v1, Lcom/apple/android/music/player/A;->k:Landroidx/lifecycle/C;

    iget v14, v1, Lcom/apple/android/music/player/A;->J:F

    iget-object v4, v1, Lcom/apple/android/music/player/A;->j:Landroidx/lifecycle/H;

    const-string v13, "toLowerCase(...)"

    iget v5, v1, Lcom/apple/android/music/player/A;->D:F

    move-object/from16 v20, v15

    const-string v15, "copyOf(...)"

    move/from16 v21, v14

    if-nez v2, :cond_4

    if-eqz v7, :cond_3

    goto :goto_3

    :cond_3
    move-object/from16 v37, v0

    move-object/from16 v38, v3

    move-object v14, v4

    move/from16 v26, v5

    move/from16 v19, v8

    move-object v6, v9

    move-object/from16 v36, v13

    move-object/from16 v25, v15

    const/16 v24, 0x1

    move-object v13, v11

    move v15, v12

    move/from16 v12, v21

    goto/16 :goto_1e

    .line 7
    :cond_4
    :goto_3
    iget-object v2, v10, Lcom/apple/android/music/player/A$a;->G:Landroid/util/ArrayMap;

    .line 8
    iget-object v7, v1, Lcom/apple/android/music/player/A;->w:Landroid/util/SparseArray;

    const/4 v14, 0x1

    invoke-static {v2, v7, v12, v14}, Lcom/apple/android/music/player/A;->h0(Landroid/util/ArrayMap;Landroid/util/SparseArray;IZ)I

    move-result v2

    .line 9
    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 10
    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    move-object/from16 v23, v0

    .line 11
    iget-object v0, v10, Lcom/apple/android/music/player/i1$b;->v:Ljava/lang/String;

    invoke-static {v0}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    move-result v0

    move-object/from16 v24, v3

    .line 12
    iget-boolean v3, v1, Lcom/apple/android/music/player/i1;->e:Z

    if-eqz v3, :cond_8

    .line 13
    iget-object v3, v10, Lcom/apple/android/music/player/i1$b;->x:Ljava/lang/String;

    if-eqz v3, :cond_8

    invoke-static {v3}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_5

    goto :goto_6

    .line 14
    :cond_5
    iget-object v3, v10, Lcom/apple/android/music/player/i1$b;->v:Ljava/lang/String;

    move-object/from16 v25, v4

    if-eqz v3, :cond_6

    sget-object v4, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v3, v4}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_4

    :cond_6
    const/4 v3, 0x0

    :goto_4
    iget-object v4, v10, Lcom/apple/android/music/player/i1$b;->x:Ljava/lang/String;

    move/from16 v26, v5

    if-eqz v4, :cond_7

    sget-object v5, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v4, v5}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_5

    :cond_7
    const/4 v4, 0x0

    :goto_5
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_9

    const/16 v27, 0x1

    goto :goto_7

    :cond_8
    :goto_6
    move-object/from16 v25, v4

    move/from16 v26, v5

    :cond_9
    const/16 v27, 0x0

    .line 15
    :goto_7
    iget-object v3, v10, Lcom/apple/android/music/player/i1$b;->x:Ljava/lang/String;

    invoke-static {v3}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    move-result v3

    const/4 v4, -0x1

    if-ne v2, v4, :cond_c

    .line 16
    sget-object v2, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;->TOP:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;

    invoke-virtual {v9, v2}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->x(Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;)Ljava/util/List;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    .line 17
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_8
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_a

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 18
    invoke-virtual {v4, v0}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->a(Z)V

    goto :goto_8

    :cond_a
    if-eqz v27, :cond_b

    .line 19
    sget-object v0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;->BOTTOM:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;

    invoke-virtual {v9, v0}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->x(Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    .line 20
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_9
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_b

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 21
    invoke-virtual {v2, v3}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->a(Z)V

    goto :goto_9

    .line 22
    :cond_b
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    move-object/from16 v39, v7

    move/from16 v19, v8

    move-object/from16 v28, v11

    move-object/from16 v36, v13

    move/from16 v12, v21

    move-object/from16 v37, v23

    move-object/from16 v38, v24

    move-object/from16 v29, v25

    const/16 v24, 0x1

    move-object/from16 v23, v9

    move-object/from16 v25, v15

    goto/16 :goto_1b

    :cond_c
    if-ltz v2, :cond_1a

    const/4 v4, 0x0

    .line 23
    :goto_a
    iget-object v5, v10, Lcom/apple/android/music/player/A$a;->G:Landroid/util/ArrayMap;

    if-eqz v5, :cond_d

    .line 24
    invoke-virtual {v5, v4}, Landroid/util/ArrayMap;->valueAt(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    :goto_b
    move/from16 v17, v0

    const/4 v0, 0x0

    goto :goto_c

    :cond_d
    const/4 v5, 0x0

    goto :goto_b

    .line 25
    :goto_c
    invoke-static {v5, v0}, Lcom/apple/android/music/player/A;->i0(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Z)Ljava/util/List;

    move-result-object v28

    if-ne v4, v2, :cond_14

    .line 26
    invoke-static/range {v28 .. v28}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v29

    move-object/from16 v0, v29

    check-cast v0, Landroidx/databinding/ViewDataBinding;

    if-eqz v5, :cond_14

    move/from16 v29, v2

    .line 27
    iget-object v2, v5, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->n:Ljava/util/LinkedHashMap;

    if-eqz v2, :cond_13

    .line 28
    invoke-virtual {v2, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/apple/android/music/utils/t0;

    if-eqz v0, :cond_13

    iget-object v2, v0, Lcom/apple/android/music/utils/t0;->a:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 29
    iget-object v0, v0, Lcom/apple/android/music/utils/t0;->b:Ljava/io/Serializable;

    .line 30
    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_12

    .line 31
    iget-object v0, v1, Lcom/apple/android/music/player/A;->Q:[I

    iget-object v2, v1, Lcom/apple/android/music/player/A;->R:[I

    if-eqz v17, :cond_e

    move-object/from16 v31, v0

    move-object v0, v2

    move-object/from16 v32, v0

    goto :goto_d

    :cond_e
    move-object/from16 v31, v0

    move-object/from16 v32, v2

    .line 32
    :goto_d
    array-length v2, v0

    invoke-static {v0, v2}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v2

    invoke-static {v2, v15}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz v27, :cond_10

    if-eqz v3, :cond_f

    move-object/from16 v0, v32

    :goto_e
    move/from16 v31, v3

    goto :goto_f

    :cond_f
    move-object/from16 v0, v31

    goto :goto_e

    .line 33
    :goto_f
    array-length v3, v0

    invoke-static {v0, v3}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v0

    invoke-static {v0, v15}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_10

    :cond_10
    move/from16 v31, v3

    const/4 v0, 0x0

    .line 34
    :goto_10
    new-instance v3, LFj/n;

    move/from16 v32, v4

    const/4 v4, 0x6

    invoke-direct {v3, v1, v4}, LFj/n;-><init>(Ljava/lang/Object;I)V

    .line 35
    invoke-virtual {v3, v2}, LFj/n;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/List;

    if-eqz v0, :cond_11

    .line 36
    invoke-virtual {v3, v0}, LFj/n;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    :goto_11
    move-object/from16 v33, v0

    const/4 v0, 0x2

    goto :goto_12

    :cond_11
    const/4 v3, 0x0

    goto :goto_11

    .line 37
    :goto_12
    new-array v1, v0, [F

    fill-array-data v1, :array_0

    invoke-static {v1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v0

    move-object/from16 v34, v2

    move-object/from16 v35, v3

    const/16 v1, 0xfa

    int-to-long v2, v1

    .line 38
    invoke-virtual {v0, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 39
    sget-object v1, Lcom/apple/android/music/utils/G;->j:Landroid/view/animation/PathInterpolator;

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    move-object v1, v0

    .line 40
    new-instance v0, Lcom/apple/android/music/player/A$q;

    move-object v3, v4

    move-object v4, v5

    move-object/from16 v39, v7

    move/from16 v19, v8

    move-object/from16 v36, v13

    move/from16 v7, v17

    move-object/from16 v37, v23

    move-object/from16 v38, v24

    move-object/from16 v5, v28

    move/from16 v30, v29

    move-object/from16 v8, v33

    move-object/from16 v2, v34

    const/16 v24, 0x1

    move-object v13, v1

    move-object/from16 v23, v9

    move-object/from16 v28, v11

    move-object/from16 v29, v25

    move/from16 v11, v31

    move-object/from16 v9, v35

    move-object/from16 v1, p0

    move-object/from16 v25, v15

    move/from16 v15, v32

    invoke-direct/range {v0 .. v11}, Lcom/apple/android/music/player/A$q;-><init>(Lcom/apple/android/music/player/A;[ILjava/util/List;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Ljava/util/List;Lq8/o9;Z[ILjava/util/List;Lcom/apple/android/music/player/A$a;Z)V

    invoke-virtual {v13, v0}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 41
    invoke-virtual {v14, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_13

    :cond_12
    move/from16 v31, v3

    move-object/from16 v39, v7

    move/from16 v19, v8

    move-object/from16 v36, v13

    move/from16 v7, v17

    move-object/from16 v37, v23

    move-object/from16 v38, v24

    move-object/from16 v5, v28

    move/from16 v30, v29

    const/16 v24, 0x1

    move-object/from16 v23, v9

    move-object/from16 v28, v11

    move-object/from16 v29, v25

    move-object/from16 v25, v15

    move v15, v4

    .line 42
    :goto_13
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    goto :goto_15

    :cond_13
    move/from16 v31, v3

    move-object/from16 v39, v7

    move/from16 v19, v8

    move-object/from16 v36, v13

    move/from16 v7, v17

    move-object/from16 v37, v23

    move-object/from16 v38, v24

    move-object/from16 v5, v28

    move/from16 v30, v29

    const/16 v24, 0x1

    move-object/from16 v23, v9

    move-object/from16 v28, v11

    move-object/from16 v29, v25

    goto :goto_14

    :cond_14
    move/from16 v30, v2

    move/from16 v31, v3

    move-object/from16 v39, v7

    move/from16 v19, v8

    move-object/from16 v36, v13

    move/from16 v7, v17

    move-object/from16 v37, v23

    move-object/from16 v38, v24

    move-object/from16 v29, v25

    move-object/from16 v5, v28

    const/16 v24, 0x1

    move-object/from16 v23, v9

    move-object/from16 v28, v11

    :goto_14
    move-object/from16 v25, v15

    move v15, v4

    .line 43
    :goto_15
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_15
    :goto_16
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_18

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/databinding/ViewDataBinding;

    .line 44
    instance-of v3, v2, Lq8/G9;

    if-eqz v3, :cond_16

    check-cast v2, Lq8/G9;

    goto :goto_17

    :cond_16
    const/4 v2, 0x0

    :goto_17
    if-eqz v2, :cond_17

    iget-object v2, v2, Lq8/G9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    goto :goto_18

    :cond_17
    const/4 v2, 0x0

    :goto_18
    if-eqz v2, :cond_15

    .line 45
    invoke-virtual {v12, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_16

    :cond_18
    move/from16 v2, v30

    if-eq v15, v2, :cond_19

    add-int/lit8 v4, v15, 0x1

    move v0, v7

    move/from16 v8, v19

    move-object/from16 v9, v23

    move-object/from16 v15, v25

    move-object/from16 v11, v28

    move-object/from16 v25, v29

    move/from16 v3, v31

    move-object/from16 v13, v36

    move-object/from16 v23, v37

    move-object/from16 v24, v38

    move-object/from16 v7, v39

    goto/16 :goto_a

    :cond_19
    :goto_19
    const/4 v0, 0x0

    goto :goto_1a

    :cond_1a
    move-object/from16 v39, v7

    move/from16 v19, v8

    move-object/from16 v28, v11

    move-object/from16 v36, v13

    move-object/from16 v37, v23

    move-object/from16 v38, v24

    move-object/from16 v29, v25

    const/16 v24, 0x1

    move-object/from16 v23, v9

    move-object/from16 v25, v15

    goto :goto_19

    .line 46
    :goto_1a
    new-array v2, v0, [Landroid/view/View;

    invoke-virtual {v12, v2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    .line 47
    check-cast v0, [Landroid/view/View;

    array-length v2, v0

    invoke-static {v0, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Landroid/view/View;

    move/from16 v12, v21

    const/4 v2, 0x0

    invoke-static {v2, v12, v0}, Lcom/apple/android/music/player/A;->f0(FF[Landroid/view/View;)LN7/b;

    move-result-object v0

    if-eqz v0, :cond_1b

    .line 48
    invoke-virtual {v14, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 49
    :cond_1b
    :goto_1b
    iget-object v0, v10, Lcom/apple/android/music/player/i1$b;->y:Ljava/util/LinkedHashSet;

    sget-object v2, Lcom/apple/android/music/player/i1;->i:Ljava/lang/String;

    invoke-interface {v0, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1d

    .line 50
    invoke-virtual/range {v23 .. v23}, Landroid/view/View;->getScaleX()F

    move-result v0

    cmpg-float v0, v0, v19

    if-nez v0, :cond_1d

    :cond_1c
    move-object/from16 v6, v23

    goto :goto_1d

    .line 51
    :cond_1d
    iget-boolean v0, v10, Lcom/apple/android/music/player/A$a;->D:Z

    if-nez v0, :cond_1c

    .line 52
    sget-object v0, Landroid/view/View;->SCALE_X:Landroid/util/Property;

    const/4 v2, 0x2

    new-array v3, v2, [F

    const/16 v17, 0x0

    aput v26, v3, v17

    aput v19, v3, v24

    invoke-static {v0, v3}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    move-result-object v0

    .line 53
    sget-object v3, Landroid/view/View;->SCALE_Y:Landroid/util/Property;

    new-array v4, v2, [F

    aput v26, v4, v17

    aput v19, v4, v24

    invoke-static {v3, v4}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    move-result-object v2

    filled-new-array {v0, v2}, [Landroid/animation/PropertyValuesHolder;

    move-result-object v0

    move-object/from16 v6, v23

    .line 54
    invoke-static {v6, v0}, Landroid/animation/ObjectAnimator;->ofPropertyValuesHolder(Ljava/lang/Object;[Landroid/animation/PropertyValuesHolder;)Landroid/animation/ObjectAnimator;

    move-result-object v0

    const/16 v2, 0x96

    int-to-long v2, v2

    .line 55
    invoke-virtual {v0, v2, v3}, Landroid/animation/Animator;->setStartDelay(J)V

    const/16 v2, 0x1f4

    int-to-long v3, v2

    .line 56
    invoke-virtual {v0, v3, v4}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 57
    sget-object v2, Lcom/apple/android/music/utils/G;->i:Landroid/view/animation/PathInterpolator;

    invoke-virtual {v0, v2}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 58
    new-instance v2, Landroid/animation/AnimatorSet;

    invoke-direct {v2}, Landroid/animation/AnimatorSet;-><init>()V

    .line 59
    invoke-virtual {v14}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_1e

    .line 60
    invoke-virtual {v14, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 61
    invoke-virtual {v2, v14}, Landroid/animation/AnimatorSet;->playTogether(Ljava/util/Collection;)V

    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    goto :goto_1c

    .line 62
    :cond_1e
    invoke-virtual {v2, v0}, Landroid/animation/AnimatorSet;->play(Landroid/animation/Animator;)Landroid/animation/AnimatorSet$Builder;

    .line 63
    :goto_1c
    new-instance v0, Lcom/apple/android/music/player/A$r;

    invoke-direct {v0, v10}, Lcom/apple/android/music/player/A$r;-><init>(Lcom/apple/android/music/player/A$a;)V

    invoke-virtual {v2, v0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 64
    iget-object v0, v10, Lcom/apple/android/music/player/A$a;->B:Landroid/animation/Animator;

    if-eqz v0, :cond_1f

    .line 65
    invoke-virtual {v0}, Landroid/animation/Animator;->end()V

    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 66
    :cond_1f
    invoke-virtual {v2}, Landroid/animation/AnimatorSet;->start()V

    .line 67
    :goto_1d
    iget-object v0, v10, Lcom/apple/android/music/player/A$a;->K:Lcom/apple/android/music/player/viewmodel/ConsumableEventObserver;

    move-object/from16 v13, v28

    move-object/from16 v14, v29

    if-eqz v0, :cond_20

    .line 68
    invoke-virtual {v14, v13, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 69
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    :cond_20
    move/from16 v15, p2

    move-object/from16 v0, v39

    .line 70
    invoke-virtual {v0, v15}, Landroid/util/SparseArray;->indexOfKey(I)I

    move-result v2

    if-ltz v2, :cond_21

    goto :goto_1e

    .line 71
    :cond_21
    new-instance v2, Ljava/util/TreeSet;

    invoke-direct {v2}, Ljava/util/TreeSet;-><init>()V

    invoke-virtual {v0, v15, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 72
    :goto_1e
    invoke-virtual {v6}, Landroid/view/View;->getScaleX()F

    move-result v0

    cmpg-float v0, v0, v19

    if-nez v0, :cond_22

    goto :goto_1f

    .line 73
    :cond_22
    iget-boolean v0, v10, Lcom/apple/android/music/player/A$a;->D:Z

    if-eqz v0, :cond_23

    :goto_1f
    move/from16 v4, v24

    goto :goto_20

    :cond_23
    const/4 v4, 0x0

    .line 74
    :goto_20
    invoke-virtual {v1, v15}, Lcom/apple/android/music/player/A;->p0(I)Z

    move-result v0

    if-eqz v0, :cond_35

    if-eqz v4, :cond_35

    .line 75
    iget-object v0, v10, Lcom/apple/android/music/player/A$a;->K:Lcom/apple/android/music/player/viewmodel/ConsumableEventObserver;

    if-eqz v0, :cond_24

    .line 76
    invoke-virtual {v14, v0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 77
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    :cond_24
    const/4 v8, 0x0

    .line 78
    iput-object v8, v10, Lcom/apple/android/music/player/A$a;->N:Ljava/lang/Integer;

    .line 79
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 80
    iget-object v0, v10, Lcom/apple/android/music/player/A$a;->G:Landroid/util/ArrayMap;

    if-eqz v0, :cond_25

    .line 81
    invoke-virtual {v0}, Landroid/util/ArrayMap;->size()I

    move-result v4

    goto :goto_21

    :cond_25
    const/4 v4, 0x0

    :goto_21
    add-int/lit8 v4, v4, -0x1

    if-ltz v4, :cond_2e

    const/4 v0, 0x0

    .line 82
    :goto_22
    iget-object v2, v10, Lcom/apple/android/music/player/A$a;->G:Landroid/util/ArrayMap;

    if-eqz v2, :cond_26

    .line 83
    invoke-virtual {v2, v0}, Landroid/util/ArrayMap;->valueAt(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    goto :goto_23

    :cond_26
    move-object v2, v8

    :goto_23
    if-eqz v2, :cond_27

    .line 84
    iget-object v3, v2, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->o:Landroid/animation/Animator;

    if-eqz v3, :cond_27

    .line 85
    invoke-virtual {v3}, Landroid/animation/Animator;->end()V

    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    :cond_27
    const/4 v3, 0x0

    .line 86
    invoke-static {v2, v3}, Lcom/apple/android/music/player/A;->i0(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Z)Ljava/util/List;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    .line 87
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_24
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2d

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/databinding/ViewDataBinding;

    .line 88
    instance-of v5, v3, Lq8/G9;

    if-eqz v5, :cond_28

    check-cast v3, Lq8/G9;

    goto :goto_25

    :cond_28
    move-object v3, v8

    :goto_25
    if-eqz v3, :cond_29

    iget-object v3, v3, Lq8/G9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    goto :goto_26

    :cond_29
    move-object v3, v8

    :goto_26
    if-eqz v3, :cond_2a

    .line 89
    invoke-virtual {v3}, Landroid/view/View;->getTranslationY()F

    move-result v5

    const/4 v11, 0x0

    cmpg-float v5, v5, v11

    if-nez v5, :cond_2b

    :cond_2a
    move/from16 v8, v24

    goto :goto_27

    .line 90
    :cond_2b
    invoke-virtual {v3}, Landroid/view/View;->getTranslationY()F

    move-result v5

    move/from16 v8, v24

    new-array v7, v8, [Landroid/view/View;

    const/16 v17, 0x0

    aput-object v3, v7, v17

    invoke-static {v5, v11, v7}, Lcom/apple/android/music/player/A;->f0(FF[Landroid/view/View;)LN7/b;

    move-result-object v3

    if-eqz v3, :cond_2c

    .line 91
    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2c
    :goto_27
    move/from16 v24, v8

    const/4 v8, 0x0

    goto :goto_24

    :cond_2d
    move/from16 v8, v24

    if-eq v0, v4, :cond_2e

    add-int/2addr v0, v8

    move/from16 v24, v8

    const/4 v8, 0x0

    goto :goto_22

    .line 92
    :cond_2e
    invoke-virtual {v6}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->getAllMasks()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    .line 93
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_28
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_32

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v5, v0

    check-cast v5, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 94
    iget-object v0, v5, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->g:[I

    .line 95
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 96
    array-length v3, v0

    const/4 v4, 0x0

    :goto_29
    if-ge v4, v3, :cond_30

    .line 97
    aget v8, v0, v4

    iget-object v11, v1, Lcom/apple/android/music/player/A;->P:[I

    const/16 v17, 0x0

    aget v11, v11, v17

    if-eq v8, v11, :cond_2f

    .line 98
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2f
    const/16 v24, 0x1

    add-int/lit8 v4, v4, 0x1

    goto :goto_29

    .line 99
    :cond_30
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_31

    .line 100
    array-length v3, v0

    invoke-static {v0, v3}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v4

    move-object/from16 v8, v25

    invoke-static {v4, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v3, 0x2

    .line 101
    new-array v11, v3, [F

    fill-array-data v11, :array_1

    invoke-static {v11}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v11

    move-object/from16 v23, v0

    const/16 v3, 0xfa

    int-to-long v0, v3

    .line 102
    invoke-virtual {v11, v0, v1}, Landroid/animation/ValueAnimator;->setStartDelay(J)V

    move-object v3, v2

    const/16 v0, 0x15e

    int-to-long v1, v0

    .line 103
    invoke-virtual {v11, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 104
    sget-object v0, Lcom/apple/android/music/utils/G;->j:Landroid/view/animation/PathInterpolator;

    invoke-virtual {v11, v0}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 105
    new-instance v0, Lcom/apple/android/music/player/A$o;

    move-object v2, v3

    move-object/from16 v1, v23

    move-object/from16 v3, p0

    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/player/A$o;-><init>([ILjava/util/ArrayList;Lcom/apple/android/music/player/A;[ILcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;)V

    move-object v1, v3

    invoke-virtual {v11, v0}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 106
    invoke-virtual {v9, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2a

    :cond_31
    move-object/from16 v8, v25

    :goto_2a
    move-object/from16 v25, v8

    goto :goto_28

    :cond_32
    move-object/from16 v8, v25

    .line 107
    sget-object v0, Landroid/view/View;->SCALE_X:Landroid/util/Property;

    const/4 v2, 0x2

    new-array v3, v2, [F

    const/16 v17, 0x0

    aput v19, v3, v17

    const/16 v24, 0x1

    aput v26, v3, v24

    invoke-static {v0, v3}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    move-result-object v0

    .line 108
    sget-object v3, Landroid/view/View;->SCALE_Y:Landroid/util/Property;

    new-array v4, v2, [F

    aput v19, v4, v17

    aput v26, v4, v24

    invoke-static {v3, v4}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    move-result-object v2

    filled-new-array {v0, v2}, [Landroid/animation/PropertyValuesHolder;

    move-result-object v0

    .line 109
    invoke-static {v6, v0}, Landroid/animation/ObjectAnimator;->ofPropertyValuesHolder(Ljava/lang/Object;[Landroid/animation/PropertyValuesHolder;)Landroid/animation/ObjectAnimator;

    move-result-object v0

    const/16 v2, 0x32

    int-to-long v2, v2

    .line 110
    invoke-virtual {v0, v2, v3}, Landroid/animation/Animator;->setStartDelay(J)V

    const/16 v2, 0x15e

    int-to-long v3, v2

    .line 111
    invoke-virtual {v0, v3, v4}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 112
    sget-object v3, Lcom/apple/android/music/utils/G;->i:Landroid/view/animation/PathInterpolator;

    invoke-virtual {v0, v3}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 113
    new-instance v3, Landroid/animation/AnimatorSet;

    invoke-direct {v3}, Landroid/animation/AnimatorSet;-><init>()V

    .line 114
    invoke-virtual {v9}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_33

    .line 115
    invoke-virtual {v9, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 116
    invoke-virtual {v3, v9}, Landroid/animation/AnimatorSet;->playTogether(Ljava/util/Collection;)V

    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    goto :goto_2b

    .line 117
    :cond_33
    invoke-virtual {v3, v0}, Landroid/animation/AnimatorSet;->play(Landroid/animation/Animator;)Landroid/animation/AnimatorSet$Builder;

    .line 118
    :goto_2b
    new-instance v0, Lcom/apple/android/music/player/A$p;

    invoke-direct {v0, v10}, Lcom/apple/android/music/player/A$p;-><init>(Lcom/apple/android/music/player/A$a;)V

    invoke-virtual {v3, v0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 119
    iget-object v0, v10, Lcom/apple/android/music/player/A$a;->B:Landroid/animation/Animator;

    if-eqz v0, :cond_34

    .line 120
    invoke-virtual {v0}, Landroid/animation/Animator;->end()V

    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 121
    :cond_34
    invoke-virtual {v3}, Landroid/animation/AnimatorSet;->start()V

    goto :goto_2c

    :cond_35
    move-object/from16 v8, v25

    const/16 v2, 0x15e

    .line 122
    :goto_2c
    iget-object v0, v10, Lcom/apple/android/music/player/A$a;->z:Ljava/lang/String;

    if-eqz v0, :cond_6d

    .line 123
    invoke-static {v0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_36

    goto/16 :goto_5e

    .line 124
    :cond_36
    iget-object v0, v10, Lcom/apple/android/music/player/i1$b;->u:Landroidx/databinding/ViewDataBinding;

    move-object/from16 v3, v20

    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v6, v0

    check-cast v6, Lq8/o9;

    .line 125
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    move-object/from16 v3, v37

    invoke-virtual {v3, v0}, Ljava/util/TreeSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_37

    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    move-object/from16 v4, v38

    invoke-virtual {v4, v0}, Ljava/util/TreeSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_37

    const/4 v4, 0x1

    goto :goto_2d

    :cond_37
    const/4 v4, 0x0

    .line 126
    :goto_2d
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/util/TreeSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    iget-object v3, v6, Lq8/o9;->Y:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    if-eqz v0, :cond_39

    .line 127
    iget-boolean v0, v10, Lcom/apple/android/music/player/A$a;->E:Z

    if-nez v0, :cond_39

    .line 128
    invoke-virtual {v3}, Landroid/view/View;->getScaleX()F

    move-result v0

    cmpg-float v0, v0, v19

    if-nez v0, :cond_38

    goto :goto_2e

    :cond_38
    const/4 v0, 0x1

    goto :goto_2f

    :cond_39
    :goto_2e
    const/4 v0, 0x0

    :goto_2f
    const-wide/16 v20, 0x2ee

    .line 129
    iget-object v5, v6, Lq8/o9;->X:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    if-nez v4, :cond_3b

    if-eqz v0, :cond_3a

    goto :goto_30

    :cond_3a
    move-object/from16 v25, v3

    move-object v7, v5

    move-object/from16 v40, v8

    const/16 v22, 0x0

    goto/16 :goto_4e

    .line 130
    :cond_3b
    :goto_30
    iget-object v0, v10, Lcom/apple/android/music/player/A$a;->H:Landroid/util/ArrayMap;

    .line 131
    iget-object v4, v1, Lcom/apple/android/music/player/A;->x:Landroid/util/SparseArray;

    const/4 v7, 0x1

    invoke-static {v0, v4, v15, v7}, Lcom/apple/android/music/player/A;->h0(Landroid/util/ArrayMap;Landroid/util/SparseArray;IZ)I

    move-result v0

    .line 132
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 133
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 134
    iget-object v11, v10, Lcom/apple/android/music/player/A$a;->z:Ljava/lang/String;

    .line 135
    invoke-static {v11}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    move-result v11

    .line 136
    iget-boolean v2, v1, Lcom/apple/android/music/player/i1;->e:Z

    if-eqz v2, :cond_3f

    .line 137
    iget-object v2, v10, Lcom/apple/android/music/player/A$a;->A:Ljava/lang/String;

    if-eqz v2, :cond_3f

    .line 138
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_3c

    goto :goto_34

    .line 139
    :cond_3c
    iget-object v2, v10, Lcom/apple/android/music/player/A$a;->z:Ljava/lang/String;

    move-object/from16 v25, v3

    if-eqz v2, :cond_3d

    .line 140
    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v2, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v2

    move-object/from16 v3, v36

    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_31
    move-object/from16 v26, v4

    goto :goto_32

    :cond_3d
    move-object/from16 v3, v36

    const/4 v2, 0x0

    goto :goto_31

    .line 141
    :goto_32
    iget-object v4, v10, Lcom/apple/android/music/player/A$a;->A:Ljava/lang/String;

    move-object/from16 v27, v6

    if-eqz v4, :cond_3e

    .line 142
    sget-object v6, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v4, v6}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_33

    :cond_3e
    const/4 v4, 0x0

    :goto_33
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_40

    const/16 v28, 0x1

    goto :goto_35

    :cond_3f
    :goto_34
    move-object/from16 v25, v3

    move-object/from16 v26, v4

    move-object/from16 v27, v6

    :cond_40
    const/16 v28, 0x0

    .line 143
    :goto_35
    iget-object v2, v10, Lcom/apple/android/music/player/A$a;->A:Ljava/lang/String;

    .line 144
    invoke-static {v2}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    move-result v2

    const/4 v4, -0x1

    if-ne v0, v4, :cond_43

    .line 145
    sget-object v0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;->TOP:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;

    invoke-virtual {v5, v0}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->x(Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    .line 146
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_36
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_41

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 147
    invoke-virtual {v3, v11}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->a(Z)V

    goto :goto_36

    :cond_41
    if-eqz v28, :cond_42

    .line 148
    sget-object v0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;->BOTTOM:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;

    invoke-virtual {v5, v0}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->x(Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    .line 149
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_37
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_42

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 150
    invoke-virtual {v3, v2}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->a(Z)V

    goto :goto_37

    .line 151
    :cond_42
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    move-object/from16 v18, v5

    move-object/from16 v40, v8

    move-object/from16 v16, v13

    move-object/from16 v29, v14

    move-object/from16 v41, v26

    move-object/from16 v6, v27

    const/16 v22, 0x0

    move-object v14, v7

    goto/16 :goto_49

    :cond_43
    if-ltz v0, :cond_51

    const/4 v3, 0x0

    .line 152
    :goto_38
    iget-object v4, v10, Lcom/apple/android/music/player/A$a;->H:Landroid/util/ArrayMap;

    if-eqz v4, :cond_44

    .line 153
    invoke-virtual {v4, v3}, Landroid/util/ArrayMap;->valueAt(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    :goto_39
    move-object/from16 v18, v5

    const/4 v6, 0x1

    goto :goto_3a

    :cond_44
    const/4 v4, 0x0

    goto :goto_39

    .line 154
    :goto_3a
    invoke-static {v4, v6}, Lcom/apple/android/music/player/A;->i0(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Z)Ljava/util/List;

    move-result-object v5

    if-ne v3, v0, :cond_4b

    .line 155
    invoke-static {v5}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroidx/databinding/ViewDataBinding;

    if-eqz v4, :cond_4b

    move/from16 v29, v0

    .line 156
    iget-object v0, v4, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->n:Ljava/util/LinkedHashMap;

    if-eqz v0, :cond_4a

    .line 157
    invoke-virtual {v0, v6}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/apple/android/music/utils/t0;

    if-eqz v0, :cond_4a

    iget-object v6, v0, Lcom/apple/android/music/utils/t0;->a:Ljava/lang/Object;

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 158
    iget-object v0, v0, Lcom/apple/android/music/utils/t0;->b:Ljava/io/Serializable;

    .line 159
    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_49

    .line 160
    iget-object v0, v1, Lcom/apple/android/music/player/A;->Z:[I

    iget-object v6, v1, Lcom/apple/android/music/player/A;->a0:[I

    if-eqz v11, :cond_45

    move-object/from16 v30, v0

    move-object v0, v6

    :goto_3b
    move/from16 v31, v2

    goto :goto_3c

    :cond_45
    move-object/from16 v30, v0

    goto :goto_3b

    .line 161
    :goto_3c
    array-length v2, v0

    invoke-static {v0, v2}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v2

    invoke-static {v2, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz v28, :cond_47

    if-eqz v31, :cond_46

    move-object v0, v6

    goto :goto_3d

    :cond_46
    move-object/from16 v0, v30

    .line 162
    :goto_3d
    array-length v6, v0

    invoke-static {v0, v6}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v0

    invoke-static {v0, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_3e

    :cond_47
    const/4 v0, 0x0

    .line 163
    :goto_3e
    new-instance v6, LSb/K1;

    const/4 v15, 0x6

    invoke-direct {v6, v1, v15}, LSb/K1;-><init>(Ljava/lang/Object;I)V

    .line 164
    invoke-virtual {v6, v2}, LSb/K1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Ljava/util/List;

    if-eqz v0, :cond_48

    .line 165
    invoke-virtual {v6, v0}, LSb/K1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/List;

    :goto_3f
    move-object/from16 v32, v0

    const/4 v15, 0x2

    goto :goto_40

    :cond_48
    const/4 v6, 0x0

    goto :goto_3f

    .line 166
    :goto_40
    new-array v0, v15, [F

    fill-array-data v0, :array_2

    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v15

    move-object/from16 v33, v2

    const/16 v0, 0xfa

    int-to-long v1, v0

    .line 167
    invoke-virtual {v15, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 168
    sget-object v0, Lcom/apple/android/music/utils/G;->j:Landroid/view/animation/PathInterpolator;

    invoke-virtual {v15, v0}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 169
    new-instance v0, Lcom/apple/android/music/player/C;

    const/16 v22, 0x0

    move-object/from16 v1, p0

    move/from16 v42, v3

    move-object/from16 v40, v8

    move/from16 v23, v12

    move-object/from16 v3, v16

    move-object/from16 v41, v26

    move-object/from16 v8, v32

    move-object/from16 v2, v33

    move-object v12, v9

    move-object/from16 v16, v13

    move/from16 v13, v29

    move-object v9, v6

    move-object/from16 v29, v14

    move-object/from16 v6, v27

    move-object v14, v7

    move v7, v11

    move/from16 v11, v31

    invoke-direct/range {v0 .. v11}, Lcom/apple/android/music/player/C;-><init>(Lcom/apple/android/music/player/A;[ILjava/util/List;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Ljava/util/List;Lq8/o9;Z[ILjava/util/List;Lcom/apple/android/music/player/A$a;Z)V

    invoke-virtual {v15, v0}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 170
    invoke-virtual {v14, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_41

    :cond_49
    move/from16 v31, v2

    move/from16 v42, v3

    move-object/from16 v40, v8

    move/from16 v23, v12

    move-object/from16 v16, v13

    move-object/from16 v41, v26

    move-object/from16 v6, v27

    move/from16 v13, v29

    const/16 v22, 0x0

    move-object v12, v9

    move-object/from16 v29, v14

    move-object v14, v7

    move v7, v11

    .line 171
    :goto_41
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    goto :goto_43

    :cond_4a
    move/from16 v31, v2

    move/from16 v42, v3

    move-object/from16 v40, v8

    move/from16 v23, v12

    move-object/from16 v16, v13

    move-object/from16 v41, v26

    move-object/from16 v6, v27

    move/from16 v13, v29

    const/16 v22, 0x0

    move-object v12, v9

    move-object/from16 v29, v14

    move-object v14, v7

    goto :goto_42

    :cond_4b
    move/from16 v31, v2

    move/from16 v42, v3

    move-object/from16 v40, v8

    move/from16 v23, v12

    move-object/from16 v16, v13

    move-object/from16 v29, v14

    move-object/from16 v41, v26

    move-object/from16 v6, v27

    const/16 v22, 0x0

    move v13, v0

    move-object v14, v7

    move-object v12, v9

    :goto_42
    move v7, v11

    .line 172
    :goto_43
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_4c
    :goto_44
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4f

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/databinding/ViewDataBinding;

    .line 173
    instance-of v3, v2, Lq8/E9;

    if-eqz v3, :cond_4d

    move-object v8, v2

    check-cast v8, Lq8/E9;

    goto :goto_45

    :cond_4d
    move-object/from16 v8, v22

    :goto_45
    if-eqz v8, :cond_4e

    iget-object v8, v8, Lq8/E9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    goto :goto_46

    :cond_4e
    move-object/from16 v8, v22

    :goto_46
    if-eqz v8, :cond_4c

    .line 174
    invoke-virtual {v12, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_44

    :cond_4f
    move/from16 v2, v42

    if-eq v2, v13, :cond_50

    const/16 v24, 0x1

    add-int/lit8 v3, v2, 0x1

    move/from16 v15, p2

    move-object/from16 v27, v6

    move v11, v7

    move-object v9, v12

    move v0, v13

    move-object v7, v14

    move-object/from16 v13, v16

    move-object/from16 v5, v18

    move/from16 v12, v23

    move-object/from16 v14, v29

    move/from16 v2, v31

    move-object/from16 v8, v40

    move-object/from16 v26, v41

    goto/16 :goto_38

    :cond_50
    :goto_47
    const/4 v0, 0x0

    goto :goto_48

    :cond_51
    move-object/from16 v18, v5

    move-object/from16 v40, v8

    move/from16 v23, v12

    move-object/from16 v16, v13

    move-object/from16 v29, v14

    move-object/from16 v41, v26

    move-object/from16 v6, v27

    const/16 v22, 0x0

    move-object v14, v7

    move-object v12, v9

    goto :goto_47

    .line 175
    :goto_48
    new-array v2, v0, [Landroid/view/View;

    invoke-virtual {v12, v2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    .line 176
    check-cast v0, [Landroid/view/View;

    array-length v2, v0

    invoke-static {v0, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Landroid/view/View;

    move/from16 v12, v23

    const/4 v2, 0x0

    invoke-static {v2, v12, v0}, Lcom/apple/android/music/player/A;->f0(FF[Landroid/view/View;)LN7/b;

    move-result-object v0

    if-eqz v0, :cond_52

    .line 177
    invoke-virtual {v14, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 178
    :cond_52
    :goto_49
    invoke-virtual/range {v18 .. v18}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    iget v0, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    if-nez v0, :cond_54

    const/4 v2, 0x2

    .line 179
    new-array v0, v2, [F

    fill-array-data v0, :array_3

    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v0

    .line 180
    iget-object v2, v1, Lcom/apple/android/music/player/A;->y:Lcom/apple/android/music/player/fragment/K;

    if-eqz v2, :cond_53

    .line 181
    iget-object v2, v2, Lcom/apple/android/music/player/fragment/K;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    iget-object v2, v2, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->r0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$u;

    .line 182
    iget-wide v2, v2, Landroidx/recyclerview/widget/RecyclerView$k;->e:J

    goto :goto_4a

    :cond_53
    move-wide/from16 v2, v20

    .line 183
    :goto_4a
    invoke-virtual {v0, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 184
    sget-object v2, Lcom/apple/android/music/utils/G;->i:Landroid/view/animation/PathInterpolator;

    invoke-virtual {v0, v2}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 185
    new-instance v3, Lcom/apple/android/music/player/r;

    invoke-direct {v3, v10, v6}, Lcom/apple/android/music/player/r;-><init>(Lcom/apple/android/music/player/A$a;Lq8/o9;)V

    invoke-virtual {v0, v3}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 186
    new-instance v3, Lcom/apple/android/music/player/E;

    invoke-direct {v3, v6}, Lcom/apple/android/music/player/E;-><init>(Lq8/o9;)V

    .line 187
    invoke-virtual {v0, v3}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 188
    invoke-virtual {v14, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v7, v18

    const/4 v11, 0x0

    .line 189
    invoke-virtual {v7, v11}, Landroid/view/View;->setAlpha(F)V

    .line 190
    sget-object v3, Landroid/view/View;->SCALE_X:Landroid/util/Property;

    const/4 v15, 0x2

    new-array v4, v15, [F

    fill-array-data v4, :array_4

    invoke-static {v3, v4}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    move-result-object v3

    .line 191
    sget-object v4, Landroid/view/View;->SCALE_Y:Landroid/util/Property;

    new-array v5, v15, [F

    fill-array-data v5, :array_5

    invoke-static {v4, v5}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    move-result-object v4

    .line 192
    sget-object v5, Landroid/view/View;->ALPHA:Landroid/util/Property;

    new-array v8, v15, [F

    fill-array-data v8, :array_6

    invoke-static {v5, v8}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    move-result-object v5

    filled-new-array {v3, v4, v5}, [Landroid/animation/PropertyValuesHolder;

    move-result-object v3

    .line 193
    invoke-static {v7, v3}, Landroid/animation/ObjectAnimator;->ofPropertyValuesHolder(Ljava/lang/Object;[Landroid/animation/PropertyValuesHolder;)Landroid/animation/ObjectAnimator;

    move-result-object v3

    .line 194
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->getDuration()J

    move-result-wide v4

    long-to-float v0, v4

    const v4, 0x3f59999a    # 0.85f

    mul-float/2addr v0, v4

    float-to-double v4, v0

    .line 195
    invoke-static {v4, v5}, Lqi/a;->c(D)J

    move-result-wide v4

    .line 196
    invoke-virtual {v3, v4, v5}, Landroid/animation/Animator;->setStartDelay(J)V

    const/16 v0, 0x1f4

    int-to-long v4, v0

    .line 197
    invoke-virtual {v3, v4, v5}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 198
    invoke-virtual {v3, v2}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 199
    invoke-virtual {v14, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4b

    :cond_54
    move-object/from16 v7, v18

    .line 200
    :goto_4b
    invoke-virtual {v14}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_56

    .line 201
    iget-boolean v0, v10, Lcom/apple/android/music/player/A$a;->E:Z

    if-nez v0, :cond_56

    .line 202
    new-instance v0, Landroid/animation/AnimatorSet;

    invoke-direct {v0}, Landroid/animation/AnimatorSet;-><init>()V

    .line 203
    invoke-virtual {v0, v14}, Landroid/animation/AnimatorSet;->playTogether(Ljava/util/Collection;)V

    .line 204
    new-instance v2, Lcom/apple/android/music/player/F;

    invoke-direct {v2, v10}, Lcom/apple/android/music/player/F;-><init>(Lcom/apple/android/music/player/A$a;)V

    invoke-virtual {v0, v2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 205
    iget-object v2, v10, Lcom/apple/android/music/player/A$a;->C:Landroid/animation/Animator;

    if-eqz v2, :cond_55

    .line 206
    invoke-virtual {v2}, Landroid/animation/Animator;->end()V

    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 207
    :cond_55
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->start()V

    .line 208
    :cond_56
    iget-object v0, v10, Lcom/apple/android/music/player/A$a;->L:Lcom/apple/android/music/player/viewmodel/ConsumableEventObserver;

    if-eqz v0, :cond_57

    move-object/from16 v13, v16

    move-object/from16 v14, v29

    .line 209
    invoke-virtual {v14, v13, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 210
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    :goto_4c
    move/from16 v15, p2

    move-object/from16 v0, v41

    goto :goto_4d

    :cond_57
    move-object/from16 v14, v29

    goto :goto_4c

    .line 211
    :goto_4d
    invoke-virtual {v0, v15}, Landroid/util/SparseArray;->indexOfKey(I)I

    move-result v2

    if-ltz v2, :cond_58

    goto :goto_4e

    .line 212
    :cond_58
    new-instance v2, Ljava/util/TreeSet;

    invoke-direct {v2}, Ljava/util/TreeSet;-><init>()V

    invoke-virtual {v0, v15, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 213
    :goto_4e
    invoke-virtual/range {v25 .. v25}, Landroid/view/View;->getScaleX()F

    move-result v0

    cmpg-float v0, v0, v19

    if-nez v0, :cond_59

    goto :goto_4f

    .line 214
    :cond_59
    iget-boolean v0, v10, Lcom/apple/android/music/player/A$a;->E:Z

    if-eqz v0, :cond_5a

    :goto_4f
    const/4 v4, 0x1

    goto :goto_50

    :cond_5a
    const/4 v4, 0x0

    .line 215
    :goto_50
    invoke-virtual {v1, v15}, Lcom/apple/android/music/player/A;->p0(I)Z

    move-result v0

    if-eqz v0, :cond_6d

    if-eqz v4, :cond_6d

    .line 216
    iget-object v0, v10, Lcom/apple/android/music/player/A$a;->L:Lcom/apple/android/music/player/viewmodel/ConsumableEventObserver;

    if-eqz v0, :cond_5b

    .line 217
    invoke-virtual {v14, v0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 218
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 219
    :cond_5b
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 220
    iget-object v0, v10, Lcom/apple/android/music/player/A$a;->H:Landroid/util/ArrayMap;

    if-eqz v0, :cond_5c

    .line 221
    invoke-virtual {v0}, Landroid/util/ArrayMap;->size()I

    move-result v4

    :goto_51
    const/16 v24, 0x1

    goto :goto_52

    :cond_5c
    const/4 v4, 0x0

    goto :goto_51

    :goto_52
    add-int/lit8 v4, v4, -0x1

    if-ltz v4, :cond_65

    const/4 v0, 0x0

    .line 222
    :goto_53
    iget-object v2, v10, Lcom/apple/android/music/player/A$a;->H:Landroid/util/ArrayMap;

    if-eqz v2, :cond_5d

    .line 223
    invoke-virtual {v2, v0}, Landroid/util/ArrayMap;->valueAt(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    goto :goto_54

    :cond_5d
    move-object/from16 v2, v22

    :goto_54
    if-eqz v2, :cond_5e

    .line 224
    iget-object v3, v2, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->o:Landroid/animation/Animator;

    if-eqz v3, :cond_5e

    .line 225
    invoke-virtual {v3}, Landroid/animation/Animator;->end()V

    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    :cond_5e
    const/4 v14, 0x1

    .line 226
    invoke-static {v2, v14}, Lcom/apple/android/music/player/A;->i0(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Z)Ljava/util/List;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    .line 227
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_5f
    :goto_55
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_64

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/databinding/ViewDataBinding;

    .line 228
    instance-of v5, v3, Lq8/E9;

    if-eqz v5, :cond_60

    check-cast v3, Lq8/E9;

    goto :goto_56

    :cond_60
    move-object/from16 v3, v22

    :goto_56
    if-eqz v3, :cond_61

    iget-object v3, v3, Lq8/E9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    goto :goto_57

    :cond_61
    move-object/from16 v3, v22

    :goto_57
    if-eqz v3, :cond_63

    .line 229
    invoke-virtual {v3}, Landroid/view/View;->getTranslationY()F

    move-result v5

    const/4 v11, 0x0

    cmpg-float v5, v5, v11

    if-nez v5, :cond_62

    :goto_58
    const/4 v14, 0x1

    goto :goto_55

    .line 230
    :cond_62
    invoke-virtual {v3}, Landroid/view/View;->getTranslationY()F

    move-result v5

    const/4 v14, 0x1

    new-array v9, v14, [Landroid/view/View;

    const/16 v17, 0x0

    aput-object v3, v9, v17

    invoke-static {v5, v11, v9}, Lcom/apple/android/music/player/A;->f0(FF[Landroid/view/View;)LN7/b;

    move-result-object v3

    if-eqz v3, :cond_5f

    .line 231
    invoke-virtual {v8, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_55

    :cond_63
    const/4 v11, 0x0

    goto :goto_58

    :cond_64
    const/4 v11, 0x0

    const/4 v14, 0x1

    if-eq v0, v4, :cond_65

    add-int/2addr v0, v14

    goto :goto_53

    .line 232
    :cond_65
    invoke-virtual {v7}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->getAllMasks()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    .line 233
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :goto_59
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_69

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v5, v0

    check-cast v5, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 234
    iget-object v0, v5, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->g:[I

    .line 235
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 236
    array-length v3, v0

    const/4 v4, 0x0

    :goto_5a
    if-ge v4, v3, :cond_67

    .line 237
    aget v11, v0, v4

    iget-object v12, v1, Lcom/apple/android/music/player/A;->Y:[I

    const/16 v17, 0x0

    aget v12, v12, v17

    if-eq v11, v12, :cond_66

    .line 238
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-virtual {v2, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_66
    const/16 v24, 0x1

    add-int/lit8 v4, v4, 0x1

    goto :goto_5a

    :cond_67
    const/16 v17, 0x0

    const/16 v24, 0x1

    .line 239
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_68

    .line 240
    array-length v3, v0

    invoke-static {v0, v3}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v4

    move-object/from16 v11, v40

    invoke-static {v4, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v15, 0x2

    .line 241
    new-array v3, v15, [F

    fill-array-data v3, :array_7

    invoke-static {v3}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v12

    const/16 v13, 0xfa

    int-to-long v14, v13

    .line 242
    invoke-virtual {v12, v14, v15}, Landroid/animation/ValueAnimator;->setStartDelay(J)V

    move-object v3, v0

    const/16 v14, 0x15e

    int-to-long v0, v14

    .line 243
    invoke-virtual {v12, v0, v1}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 244
    sget-object v0, Lcom/apple/android/music/utils/G;->j:Landroid/view/animation/PathInterpolator;

    invoke-virtual {v12, v0}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 245
    new-instance v0, Lcom/apple/android/music/player/D;

    move-object v1, v3

    move-object/from16 v3, p0

    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/player/D;-><init>([ILjava/util/ArrayList;Lcom/apple/android/music/player/A;[ILcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;)V

    move-object v1, v3

    invoke-virtual {v12, v0}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 246
    invoke-virtual {v8, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5b

    :cond_68
    move-object/from16 v11, v40

    const/16 v13, 0xfa

    const/16 v14, 0x15e

    :goto_5b
    move-object/from16 v40, v11

    goto :goto_59

    .line 247
    :cond_69
    iget-object v0, v1, Lcom/apple/android/music/player/A;->l:Lcom/apple/android/music/player/e1;

    iget-object v0, v0, Lcom/apple/android/music/player/e1;->V:Lcom/apple/android/music/player/Y0;

    .line 248
    iget v0, v0, Lcom/apple/android/music/player/Y0;->d:I

    const/4 v15, 0x2

    if-ne v0, v15, :cond_6a

    goto :goto_5d

    .line 249
    :cond_6a
    new-array v0, v15, [F

    fill-array-data v0, :array_8

    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v0

    .line 250
    iget-object v1, v1, Lcom/apple/android/music/player/A;->y:Lcom/apple/android/music/player/fragment/K;

    if-eqz v1, :cond_6b

    .line 251
    iget-object v1, v1, Lcom/apple/android/music/player/fragment/K;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    iget-object v1, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->r0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$u;

    .line 252
    iget-wide v1, v1, Landroidx/recyclerview/widget/RecyclerView$k;->e:J

    goto :goto_5c

    :cond_6b
    move-wide/from16 v1, v20

    .line 253
    :goto_5c
    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 254
    sget-object v1, Lcom/apple/android/music/utils/G;->i:Landroid/view/animation/PathInterpolator;

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    const-wide/16 v2, 0xfa

    long-to-float v4, v2

    const v5, 0x3e4ccccd    # 0.2f

    mul-float/2addr v4, v5

    float-to-double v4, v4

    .line 255
    invoke-static {v4, v5}, Lqi/a;->c(D)J

    move-result-wide v4

    .line 256
    invoke-virtual {v0, v4, v5}, Landroid/animation/ValueAnimator;->setStartDelay(J)V

    .line 257
    new-instance v4, Lcom/apple/android/music/player/t;

    invoke-direct {v4, v10, v6}, Lcom/apple/android/music/player/t;-><init>(Lcom/apple/android/music/player/A$a;Lq8/o9;)V

    invoke-virtual {v0, v4}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 258
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 259
    sget-object v0, Landroid/view/View;->SCALE_X:Landroid/util/Property;

    const/4 v15, 0x2

    new-array v4, v15, [F

    fill-array-data v4, :array_9

    invoke-static {v0, v4}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    move-result-object v0

    .line 260
    sget-object v4, Landroid/view/View;->SCALE_Y:Landroid/util/Property;

    new-array v5, v15, [F

    fill-array-data v5, :array_a

    invoke-static {v4, v5}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    move-result-object v4

    filled-new-array {v0, v4}, [Landroid/animation/PropertyValuesHolder;

    move-result-object v0

    .line 261
    invoke-static {v7, v0}, Landroid/animation/ObjectAnimator;->ofPropertyValuesHolder(Ljava/lang/Object;[Landroid/animation/PropertyValuesHolder;)Landroid/animation/ObjectAnimator;

    move-result-object v0

    const-wide/16 v4, 0x1f4

    .line 262
    invoke-virtual {v0, v4, v5}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 263
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 264
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 265
    sget-object v0, Landroid/view/View;->ALPHA:Landroid/util/Property;

    new-array v1, v15, [F

    fill-array-data v1, :array_b

    invoke-static {v7, v0, v1}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    move-result-object v0

    .line 266
    invoke-virtual {v0, v2, v3}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 267
    sget-object v1, Lcom/apple/android/music/utils/G;->j:Landroid/view/animation/PathInterpolator;

    invoke-virtual {v0, v1}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 268
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 269
    :goto_5d
    invoke-virtual {v8}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_6d

    .line 270
    new-instance v0, Landroid/animation/AnimatorSet;

    invoke-direct {v0}, Landroid/animation/AnimatorSet;-><init>()V

    .line 271
    invoke-virtual {v0, v8}, Landroid/animation/AnimatorSet;->playTogether(Ljava/util/Collection;)V

    .line 272
    new-instance v1, Lcom/apple/android/music/player/G;

    invoke-direct {v1, v10}, Lcom/apple/android/music/player/G;-><init>(Lcom/apple/android/music/player/A$a;)V

    invoke-virtual {v0, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 273
    iget-object v1, v10, Lcom/apple/android/music/player/A$a;->C:Landroid/animation/Animator;

    if-eqz v1, :cond_6c

    .line 274
    invoke-virtual {v1}, Landroid/animation/Animator;->end()V

    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 275
    :cond_6c
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->start()V

    :cond_6d
    :goto_5e
    return-void

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    :array_1
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    :array_2
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    :array_3
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    :array_4
    .array-data 4
        0x3f666666    # 0.9f
        0x3f800000    # 1.0f
    .end array-data

    :array_5
    .array-data 4
        0x3f666666    # 0.9f
        0x3f800000    # 1.0f
    .end array-data

    :array_6
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    :array_7
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    :array_8
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    :array_9
    .array-data 4
        0x3f800000    # 1.0f
        0x3f666666    # 0.9f
    .end array-data

    :array_a
    .array-data 4
        0x3f800000    # 1.0f
        0x3f666666    # 0.9f
    .end array-data

    :array_b
    .array-data 4
        0x3f800000    # 1.0f
        0x0
    .end array-data
.end method

.method public final k0(I)I
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/A;->d0:Landroid/util/SparseArray;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eqz p0, :cond_2

    .line 5
    .line 6
    if-gez p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    :cond_0
    invoke-virtual {p0}, Landroid/util/SparseArray;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    sub-int/2addr v1, v0

    .line 14
    if-le p1, v1, :cond_1

    .line 15
    .line 16
    move p1, v1

    .line 17
    :cond_1
    invoke-virtual {p0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$a;

    .line 22
    .line 23
    if-eqz p0, :cond_2

    .line 24
    .line 25
    iget p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$a;->c:I

    .line 26
    .line 27
    return p0

    .line 28
    :cond_2
    return v0
.end method

.method public final l(Landroidx/recyclerview/widget/RecyclerView$D;I)V
    .locals 46

    move-object/from16 v0, p0

    move/from16 v1, p2

    const/4 v8, 0x0

    const/4 v9, 0x1

    .line 1
    move-object/from16 v10, p1

    check-cast v10, Lcom/apple/android/music/player/A$a;

    .line 2
    invoke-virtual {v0, v1}, Lcom/apple/android/music/player/A;->f(I)I

    move-result v2

    const/4 v11, 0x0

    .line 3
    iget-object v12, v10, Lcom/apple/android/music/player/i1$b;->u:Landroidx/databinding/ViewDataBinding;

    if-eq v2, v9, :cond_95

    const/4 v3, 0x3

    const/4 v4, 0x5

    if-eq v2, v3, :cond_a

    .line 4
    iput-object v11, v10, Lcom/apple/android/music/player/i1$b;->v:Ljava/lang/String;

    .line 5
    iput-object v11, v10, Lcom/apple/android/music/player/A$a;->z:Ljava/lang/String;

    .line 6
    iput-object v11, v10, Lcom/apple/android/music/player/i1$b;->w:Ljava/lang/String;

    .line 7
    iput-object v11, v10, Lcom/apple/android/music/player/i1$b;->x:Ljava/lang/String;

    .line 8
    iput-object v11, v10, Lcom/apple/android/music/player/A$a;->A:Ljava/lang/String;

    .line 9
    iget-object v2, v0, Lcom/apple/android/music/player/A;->p:Lcom/apple/android/music/ttml/j;

    if-eqz v2, :cond_0

    invoke-virtual {v2, v8}, Lcom/apple/android/music/ttml/j;->a(I)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    move-result-object v2

    goto :goto_0

    :cond_0
    move-object v2, v11

    :goto_0
    if-eqz v2, :cond_1

    .line 10
    invoke-virtual {v2}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlLineText()Ljava/lang/String;

    move-result-object v11

    .line 11
    :cond_1
    invoke-static {v11}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    move-result v2

    .line 12
    const-string v3, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsLineInstrumentalBinding"

    invoke-static {v12, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v12, Lq8/m9;

    .line 13
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    filled-new-array {v3, v4}, [Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v0, v1}, Lcom/apple/android/music/player/A;->k0(I)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v3, v1}, Lbi/n;->N([Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    .line 14
    const-string v3, "dot1"

    iget-object v4, v12, Lq8/m9;->X:Landroid/widget/ImageView;

    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v3

    const-string v5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams"

    if-eqz v3, :cond_9

    check-cast v3, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    if-nez v2, :cond_4

    if-eqz v1, :cond_3

    :cond_2
    const/4 v6, 0x0

    goto :goto_2

    :cond_3
    :goto_1
    const/high16 v6, 0x3f800000    # 1.0f

    goto :goto_2

    :cond_4
    if-eqz v1, :cond_2

    goto :goto_1

    .line 16
    :goto_2
    iput v6, v3, Landroidx/constraintlayout/widget/ConstraintLayout$b;->E:F

    .line 17
    invoke-virtual {v4, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 18
    const-string v3, "dot3"

    iget-object v4, v12, Lq8/m9;->Z:Landroid/widget/ImageView;

    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v3

    if-eqz v3, :cond_8

    check-cast v3, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    if-nez v2, :cond_7

    if-eqz v1, :cond_6

    :cond_5
    const/4 v13, 0x0

    goto :goto_4

    :cond_6
    :goto_3
    const/high16 v13, 0x3f800000    # 1.0f

    goto :goto_4

    :cond_7
    if-eqz v1, :cond_5

    goto :goto_3

    .line 20
    :goto_4
    iput v13, v3, Landroidx/constraintlayout/widget/ConstraintLayout$b;->E:F

    .line 21
    invoke-virtual {v4, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 22
    invoke-virtual {v0, v12, v2, v1}, Lcom/apple/android/music/player/A;->Y(Lq8/m9;ZZ)V

    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-void

    .line 23
    :cond_8
    new-instance v0, Ljava/lang/NullPointerException;

    invoke-direct {v0, v5}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 24
    :cond_9
    new-instance v0, Ljava/lang/NullPointerException;

    invoke-direct {v0, v5}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 25
    :cond_a
    invoke-virtual {v0, v1, v9}, Lcom/apple/android/music/player/A;->F(IZ)I

    move-result v1

    .line 26
    iget-object v2, v0, Lcom/apple/android/music/player/A;->p:Lcom/apple/android/music/ttml/j;

    if-eqz v2, :cond_b

    invoke-virtual {v2, v1}, Lcom/apple/android/music/ttml/j;->a(I)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    move-result-object v1

    if-eqz v1, :cond_b

    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    move-result-object v1

    move-object v15, v1

    goto :goto_5

    :cond_b
    move-object v15, v11

    .line 27
    :goto_5
    const-string v1, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsLineKaraokeBinding"

    invoke-static {v12, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v1, v12

    check-cast v1, Lq8/o9;

    if-nez v15, :cond_c

    .line 28
    iget-object v0, v0, Lcom/apple/android/music/player/A;->p:Lcom/apple/android/music/ttml/j;

    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    invoke-static {v15}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    return-void

    .line 29
    :cond_c
    invoke-virtual {v15}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlTranslationLineText()Ljava/lang/String;

    move-result-object v2

    .line 30
    invoke-virtual {v15}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlTranslatedBackgroundVocalsLineText()Ljava/lang/String;

    move-result-object v3

    .line 31
    invoke-virtual {v0}, Lcom/apple/android/music/player/i1;->C()Z

    move-result v5

    if-eqz v5, :cond_d

    .line 32
    invoke-virtual {v15}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlLineText()Ljava/lang/String;

    move-result-object v5

    .line 33
    invoke-virtual {v15}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlBackgroundVocalsLineText()Ljava/lang/String;

    move-result-object v6

    .line 34
    invoke-virtual {v15}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlPronunciationLineText()Ljava/lang/String;

    move-result-object v7

    .line 35
    invoke-virtual {v15}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlPronunciationBackgroundVocalsLineText()Ljava/lang/String;

    move-result-object v16

    :goto_6
    move-object/from16 v14, v16

    const/high16 p1, 0x3f800000    # 1.0f

    goto :goto_7

    .line 36
    :cond_d
    invoke-virtual {v15}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlPronunciationLineText()Ljava/lang/String;

    move-result-object v5

    .line 37
    invoke-virtual {v15}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlPronunciationBackgroundVocalsLineText()Ljava/lang/String;

    move-result-object v6

    .line 38
    invoke-virtual {v15}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlLineText()Ljava/lang/String;

    move-result-object v7

    .line 39
    invoke-virtual {v15}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlBackgroundVocalsLineText()Ljava/lang/String;

    move-result-object v16

    goto :goto_6

    .line 40
    :goto_7
    iget-object v4, v10, Lcom/apple/android/music/player/i1$b;->v:Ljava/lang/String;

    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_f

    .line 41
    iget-object v4, v10, Lcom/apple/android/music/player/i1$b;->w:Ljava/lang/String;

    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_f

    .line 42
    iget-object v4, v10, Lcom/apple/android/music/player/i1$b;->x:Ljava/lang/String;

    invoke-static {v7, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_e

    goto :goto_8

    :cond_e
    move/from16 v17, v8

    goto :goto_9

    :cond_f
    :goto_8
    move/from16 v17, v9

    .line 43
    :goto_9
    iput-object v5, v10, Lcom/apple/android/music/player/i1$b;->v:Ljava/lang/String;

    .line 44
    iput-object v6, v10, Lcom/apple/android/music/player/A$a;->z:Ljava/lang/String;

    .line 45
    iput-object v2, v10, Lcom/apple/android/music/player/i1$b;->w:Ljava/lang/String;

    .line 46
    iput-object v7, v10, Lcom/apple/android/music/player/i1$b;->x:Ljava/lang/String;

    .line 47
    iput-object v14, v10, Lcom/apple/android/music/player/A$a;->A:Ljava/lang/String;

    .line 48
    invoke-virtual {v15}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getLineId()I

    move-result v4

    .line 49
    invoke-static {v5}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    move-result v13

    .line 50
    invoke-static {v6}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    move-result v11

    .line 51
    invoke-static {v6}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    move-result v19

    xor-int/lit8 v8, v19, 0x1

    move/from16 v20, v9

    .line 52
    iget-boolean v9, v0, Lcom/apple/android/music/player/i1;->d:Z

    move/from16 p2, v9

    .line 53
    const-string v9, "toLowerCase(...)"

    if-eqz p2, :cond_10

    .line 54
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    move-result v21

    if-nez v21, :cond_10

    move-object/from16 v21, v12

    .line 55
    sget-object v12, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    move-object/from16 p2, v15

    invoke-virtual {v5, v12}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v15

    invoke-static {v15, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2, v12}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v12

    invoke-static {v12, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    invoke-virtual {v15, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_11

    move/from16 v12, v20

    goto :goto_a

    :cond_10
    move-object/from16 v21, v12

    move-object/from16 p2, v15

    :cond_11
    const/4 v12, 0x0

    .line 57
    :goto_a
    iget-boolean v15, v0, Lcom/apple/android/music/player/i1;->d:Z

    if-eqz v15, :cond_12

    .line 58
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    invoke-static {v3}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    move-result v15

    if-nez v15, :cond_12

    .line 59
    sget-object v15, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    move-object/from16 v22, v2

    invoke-virtual {v6, v15}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v3, v15}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v15

    invoke-static {v15, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    invoke-virtual {v2, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_13

    move/from16 v15, v20

    goto :goto_b

    :cond_12
    move-object/from16 v22, v2

    :cond_13
    const/4 v15, 0x0

    .line 61
    :goto_b
    iget-boolean v2, v0, Lcom/apple/android/music/player/i1;->e:Z

    if-eqz v2, :cond_14

    .line 62
    invoke-static {v7}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_14

    .line 63
    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v5, v2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v7, v2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    invoke-virtual {v5, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_14

    move/from16 v23, v20

    goto :goto_c

    :cond_14
    const/16 v23, 0x0

    .line 65
    :goto_c
    iget-boolean v2, v0, Lcom/apple/android/music/player/i1;->e:Z

    if-eqz v2, :cond_15

    .line 66
    invoke-static {v14}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_15

    .line 67
    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v6, v2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v14, v2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    invoke-virtual {v5, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_15

    move/from16 v9, v20

    goto :goto_d

    :cond_15
    const/4 v9, 0x0

    .line 69
    :goto_d
    invoke-static {v7}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    move-result v2

    .line 70
    invoke-static {v14}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    move-result v24

    if-nez v19, :cond_16

    .line 71
    iget-object v5, v0, Lcom/apple/android/music/player/A;->q:Ljava/util/LinkedHashSet;

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-interface {v5, v6}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 72
    :cond_16
    const-string v5, "bgLineFlexbox"

    iget v6, v0, Lcom/apple/android/music/player/A;->C:F

    move-object/from16 v25, v3

    iget-object v3, v1, Lq8/o9;->Y:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    move/from16 v26, v2

    const-string v2, "karaokeLineFlexbox"

    move/from16 v27, v9

    iget-object v9, v1, Lq8/o9;->X:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    if-eqz v17, :cond_19

    .line 73
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    invoke-virtual {v3}, Landroid/view/View;->isLaidOut()Z

    move-result v28

    if-eqz v28, :cond_17

    invoke-virtual {v3}, Landroid/view/View;->isLayoutRequested()Z

    move-result v28

    if-nez v28, :cond_17

    .line 75
    invoke-static {v0, v3, v13}, Lcom/apple/android/music/player/A;->U(Lcom/apple/android/music/player/A;Lcom/google/android/flexbox/FlexboxLayout;Z)V

    .line 76
    invoke-static {v0, v4, v1}, Lcom/apple/android/music/player/A;->T(Lcom/apple/android/music/player/A;ILq8/o9;)V

    move/from16 v28, v6

    goto :goto_e

    :cond_17
    move/from16 v28, v6

    .line 77
    new-instance v6, Lcom/apple/android/music/player/I;

    invoke-direct {v6, v0, v1, v13, v4}, Lcom/apple/android/music/player/I;-><init>(Lcom/apple/android/music/player/A;Lq8/o9;ZI)V

    .line 78
    invoke-virtual {v3, v6}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 79
    :goto_e
    invoke-static {v9, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 80
    invoke-virtual {v9}, Landroid/view/View;->isLaidOut()Z

    move-result v6

    if-eqz v6, :cond_18

    invoke-virtual {v9}, Landroid/view/View;->isLayoutRequested()Z

    move-result v6

    if-nez v6, :cond_18

    .line 81
    invoke-static {v0, v9, v11}, Lcom/apple/android/music/player/A;->U(Lcom/apple/android/music/player/A;Lcom/google/android/flexbox/FlexboxLayout;Z)V

    goto :goto_f

    .line 82
    :cond_18
    new-instance v6, Lcom/apple/android/music/player/J;

    invoke-direct {v6, v0, v1, v11, v8}, Lcom/apple/android/music/player/J;-><init>(Lcom/apple/android/music/player/A;Lq8/o9;ZZ)V

    .line 83
    invoke-virtual {v9, v6}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    :goto_f
    move-object/from16 v29, v5

    goto/16 :goto_1a

    :cond_19
    move/from16 v28, v6

    .line 84
    invoke-virtual {v3}, Landroid/view/View;->getScaleX()F

    move-result v6

    cmpg-float v6, v6, v28

    if-nez v6, :cond_1a

    goto :goto_10

    .line 85
    :cond_1a
    iget-boolean v6, v10, Lcom/apple/android/music/player/A$a;->D:Z

    if-eqz v6, :cond_1b

    :goto_10
    move/from16 v6, v20

    goto :goto_11

    :cond_1b
    const/4 v6, 0x0

    .line 86
    :goto_11
    invoke-virtual {v0, v4}, Lcom/apple/android/music/player/A;->p0(I)Z

    move-result v8

    if-eqz v8, :cond_20

    if-eqz v6, :cond_20

    .line 87
    iget-object v6, v10, Lcom/apple/android/music/player/A$a;->G:Landroid/util/ArrayMap;

    if-eqz v6, :cond_1c

    .line 88
    invoke-virtual {v6}, Landroid/util/ArrayMap;->size()I

    move-result v6

    goto :goto_12

    :cond_1c
    const/4 v6, 0x0

    :goto_12
    add-int/lit8 v6, v6, -0x1

    if-ltz v6, :cond_20

    move-object/from16 v29, v5

    const/4 v8, 0x0

    .line 89
    :goto_13
    iget-object v5, v10, Lcom/apple/android/music/player/A$a;->G:Landroid/util/ArrayMap;

    if-eqz v5, :cond_1d

    .line 90
    invoke-virtual {v5, v8}, Landroid/util/ArrayMap;->valueAt(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    goto :goto_14

    :cond_1d
    const/4 v5, 0x0

    :goto_14
    if-eqz v5, :cond_1e

    .line 91
    invoke-virtual {v5}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->a()V

    :cond_1e
    if-eqz v5, :cond_1f

    .line 92
    iget-object v5, v5, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->o:Landroid/animation/Animator;

    if-eqz v5, :cond_1f

    .line 93
    invoke-virtual {v5}, Landroid/animation/Animator;->cancel()V

    :cond_1f
    if-eq v8, v6, :cond_21

    add-int/lit8 v8, v8, 0x1

    goto :goto_13

    :cond_20
    move-object/from16 v29, v5

    .line 94
    :cond_21
    iget-object v5, v10, Lcom/apple/android/music/player/A$a;->z:Ljava/lang/String;

    if-eqz v5, :cond_29

    .line 95
    invoke-static {v5}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_22

    goto :goto_1a

    .line 96
    :cond_22
    invoke-virtual {v3}, Landroid/view/View;->getScaleX()F

    move-result v5

    cmpg-float v5, v5, v28

    if-nez v5, :cond_23

    goto :goto_15

    .line 97
    :cond_23
    iget-boolean v5, v10, Lcom/apple/android/music/player/A$a;->E:Z

    if-eqz v5, :cond_24

    :goto_15
    move/from16 v5, v20

    goto :goto_16

    :cond_24
    const/4 v5, 0x0

    .line 98
    :goto_16
    invoke-virtual {v0, v4}, Lcom/apple/android/music/player/A;->p0(I)Z

    move-result v6

    if-eqz v6, :cond_29

    if-eqz v5, :cond_29

    .line 99
    iget-object v5, v10, Lcom/apple/android/music/player/A$a;->H:Landroid/util/ArrayMap;

    if-eqz v5, :cond_25

    .line 100
    invoke-virtual {v5}, Landroid/util/ArrayMap;->size()I

    move-result v5

    goto :goto_17

    :cond_25
    const/4 v5, 0x0

    :goto_17
    add-int/lit8 v5, v5, -0x1

    if-ltz v5, :cond_29

    const/4 v6, 0x0

    .line 101
    :goto_18
    iget-object v8, v10, Lcom/apple/android/music/player/A$a;->H:Landroid/util/ArrayMap;

    if-eqz v8, :cond_26

    .line 102
    invoke-virtual {v8, v6}, Landroid/util/ArrayMap;->valueAt(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    goto :goto_19

    :cond_26
    const/4 v8, 0x0

    :goto_19
    if-eqz v8, :cond_27

    .line 103
    invoke-virtual {v8}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->a()V

    :cond_27
    if-eqz v8, :cond_28

    .line 104
    iget-object v8, v8, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->o:Landroid/animation/Animator;

    if-eqz v8, :cond_28

    .line 105
    invoke-virtual {v8}, Landroid/animation/Animator;->cancel()V

    :cond_28
    if-eq v6, v5, :cond_29

    add-int/lit8 v6, v6, 0x1

    goto :goto_18

    .line 106
    :cond_29
    :goto_1a
    invoke-static {}, Lcom/apple/android/music/player/A;->q0()Z

    move-result v5

    iget-object v8, v0, Lcom/apple/android/music/player/A;->r:Ljava/util/TreeSet;

    iget-object v6, v0, Lcom/apple/android/music/player/A;->s:Ljava/util/TreeSet;

    if-nez v5, :cond_2d

    .line 107
    iget-object v5, v10, Lcom/apple/android/music/player/A$a;->B:Landroid/animation/Animator;

    if-eqz v5, :cond_2a

    .line 108
    iget-boolean v5, v10, Lcom/apple/android/music/player/A$a;->D:Z

    move/from16 v30, v15

    .line 109
    new-instance v15, Lcom/apple/android/music/player/x;

    invoke-direct {v15, v1, v5, v4}, Lcom/apple/android/music/player/x;-><init>(Lq8/o9;ZI)V

    .line 110
    iput-object v15, v10, Lcom/apple/android/music/player/A$a;->F:Lcom/apple/android/music/player/x;

    goto :goto_1d

    :cond_2a
    move/from16 v30, v15

    .line 111
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v6, v5}, Ljava/util/TreeSet;->contains(Ljava/lang/Object;)Z

    move-result v5

    .line 112
    invoke-virtual {v3}, Landroid/view/View;->getScaleX()F

    move-result v15

    cmpg-float v15, v15, v28

    if-nez v15, :cond_2b

    move/from16 v15, v20

    goto :goto_1b

    :cond_2b
    const/4 v15, 0x0

    :goto_1b
    if-eqz v5, :cond_2c

    if-eqz v15, :cond_2c

    move/from16 v5, v20

    goto :goto_1c

    :cond_2c
    const/4 v5, 0x0

    .line 113
    :goto_1c
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    invoke-virtual {v1, v5}, Lq8/o9;->p0(Ljava/lang/Boolean;)V

    goto :goto_1d

    :cond_2d
    move/from16 v30, v15

    .line 114
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v8, v5}, Ljava/util/TreeSet;->contains(Ljava/lang/Object;)Z

    move-result v5

    .line 115
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    invoke-virtual {v1, v5}, Lq8/o9;->p0(Ljava/lang/Boolean;)V

    :goto_1d
    if-eqz v17, :cond_3a

    .line 116
    invoke-virtual {v3, v13}, Lcom/google/android/flexbox/FlexboxLayout;->setFlexDirection(I)V

    .line 117
    invoke-virtual {v9, v11}, Lcom/google/android/flexbox/FlexboxLayout;->setFlexDirection(I)V

    new-instance v5, Lcom/apple/android/music/player/k;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 118
    iget-object v15, v0, Lcom/apple/android/music/player/A;->d0:Landroid/util/SparseArray;

    if-eqz v15, :cond_38

    move/from16 v31, v4

    .line 119
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getLineId()I

    move-result v4

    invoke-virtual {v15, v4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$a;

    .line 120
    iget v15, v4, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$a;->c:I

    move-object/from16 v32, v6

    move/from16 v6, v20

    if-eq v15, v6, :cond_31

    const/4 v6, 0x6

    if-eq v15, v6, :cond_2f

    if-ne v13, v11, :cond_2e

    :goto_1e
    const/4 v6, 0x0

    goto :goto_1f

    :cond_2e
    const/4 v6, 0x1

    :goto_1f
    move-object/from16 v33, v8

    const/4 v15, 0x0

    goto :goto_21

    :cond_2f
    if-ne v13, v11, :cond_30

    const/4 v6, 0x1

    goto :goto_20

    :cond_30
    const/4 v6, 0x0

    :goto_20
    move-object/from16 v33, v8

    const/4 v15, 0x1

    goto :goto_21

    :cond_31
    if-ne v13, v11, :cond_2e

    goto :goto_1e

    .line 121
    :goto_21
    sget-object v8, Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;->Person:Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;

    move-object/from16 v34, v14

    iget-object v14, v4, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$a;->b:Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;

    if-eq v14, v8, :cond_32

    const/16 v16, 0x1

    goto :goto_22

    :cond_32
    const/16 v16, 0x0

    :goto_22
    if-ne v14, v8, :cond_33

    .line 122
    iget v8, v0, Lcom/apple/android/music/player/A;->e0:I

    const/4 v14, 0x1

    if-le v8, v14, :cond_33

    const/4 v8, 0x1

    goto :goto_23

    :cond_33
    const/4 v8, 0x0

    .line 123
    :goto_23
    invoke-virtual {v3, v15}, Lcom/google/android/flexbox/FlexboxLayout;->setJustifyContent(I)V

    .line 124
    iget-object v14, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    if-nez v16, :cond_34

    if-eqz v8, :cond_35

    :cond_34
    move-object/from16 v36, v1

    goto :goto_24

    :cond_35
    move-object/from16 v36, v1

    move/from16 v37, v8

    move/from16 v1, p1

    goto :goto_25

    .line 125
    :goto_24
    invoke-virtual {v14}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    sget-object v37, Lm2/g;->a:Ljava/lang/ThreadLocal;

    move/from16 v37, v8

    const v8, 0x7f070211

    .line 126
    invoke-virtual {v1, v8}, Landroid/content/res/Resources;->getFloat(I)F

    move-result v1

    .line 127
    :goto_25
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    .line 128
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    .line 129
    invoke-static {v13}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v15

    .line 130
    invoke-virtual {v5, v3, v1, v8, v15}, Lcom/apple/android/music/player/k;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 131
    invoke-virtual {v9, v6}, Lcom/google/android/flexbox/FlexboxLayout;->setJustifyContent(I)V

    if-nez v16, :cond_37

    if-eqz v37, :cond_36

    goto :goto_26

    :cond_36
    move/from16 v1, p1

    goto :goto_27

    .line 132
    :cond_37
    :goto_26
    invoke-virtual {v14}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    sget-object v8, Lm2/g;->a:Ljava/lang/ThreadLocal;

    const v8, 0x7f070211

    .line 133
    invoke-virtual {v1, v8}, Landroid/content/res/Resources;->getFloat(I)F

    move-result v1

    .line 134
    :goto_27
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    .line 135
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    .line 136
    invoke-static {v11}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v8

    .line 137
    invoke-virtual {v5, v9, v1, v6, v8}, Lcom/apple/android/music/player/k;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 138
    iget v4, v4, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$a;->c:I

    goto :goto_29

    :cond_38
    move-object/from16 v36, v1

    move/from16 v31, v4

    move-object/from16 v32, v6

    move-object/from16 v33, v8

    move-object/from16 v34, v14

    const/4 v1, 0x0

    .line 139
    invoke-virtual {v3, v1}, Lcom/google/android/flexbox/FlexboxLayout;->setJustifyContent(I)V

    .line 140
    invoke-static/range {p1 .. p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v13}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v5, v3, v4, v6, v1}, Lcom/apple/android/music/player/k;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-ne v13, v11, :cond_39

    const/4 v1, 0x0

    goto :goto_28

    :cond_39
    const/4 v1, 0x1

    .line 141
    :goto_28
    invoke-virtual {v9, v1}, Lcom/google/android/flexbox/FlexboxLayout;->setJustifyContent(I)V

    .line 142
    invoke-static/range {p1 .. p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v11}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v6

    invoke-virtual {v5, v9, v4, v1, v6}, Lcom/apple/android/music/player/k;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v4, 0x5

    :goto_29
    move/from16 v16, v4

    goto :goto_2a

    :cond_3a
    move-object/from16 v36, v1

    move/from16 v31, v4

    move-object/from16 v32, v6

    move-object/from16 v33, v8

    move-object/from16 v34, v14

    const/16 v16, 0x5

    .line 143
    :goto_2a
    iget-object v1, v10, Lcom/apple/android/music/player/A$a;->K:Lcom/apple/android/music/player/viewmodel/ConsumableEventObserver;

    .line 144
    iget-object v4, v0, Lcom/apple/android/music/player/A;->j:Landroidx/lifecycle/H;

    if-eqz v1, :cond_3b

    .line 145
    invoke-virtual {v4, v1}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 146
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 147
    :cond_3b
    iget-object v1, v10, Lcom/apple/android/music/player/A$a;->L:Lcom/apple/android/music/player/viewmodel/ConsumableEventObserver;

    if-eqz v1, :cond_3c

    .line 148
    invoke-virtual {v4, v1}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 149
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    :cond_3c
    if-eqz v17, :cond_57

    if-eqz v23, :cond_3e

    .line 150
    invoke-virtual {v0}, Lcom/apple/android/music/player/i1;->C()Z

    move-result v1

    if-eqz v1, :cond_3d

    .line 151
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getPronunciationWords()Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;

    move-result-object v1

    goto :goto_2b

    .line 152
    :cond_3d
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getWords()Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;

    move-result-object v1

    .line 153
    :goto_2b
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 154
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const v4, 0x7f0d041f

    .line 155
    invoke-virtual {v0, v1, v7, v3, v4}, Lcom/apple/android/music/player/A;->b0(Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;Ljava/lang/String;Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;I)Landroid/util/ArrayMap;

    move-result-object v1

    goto :goto_2c

    :cond_3e
    const/4 v1, 0x0

    .line 156
    :goto_2c
    iput-object v1, v10, Lcom/apple/android/music/player/A$a;->I:Landroid/util/ArrayMap;

    .line 157
    invoke-virtual {v0}, Lcom/apple/android/music/player/i1;->C()Z

    move-result v1

    if-eqz v1, :cond_3f

    .line 158
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getWords()Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;

    move-result-object v1

    goto :goto_2d

    .line 159
    :cond_3f
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getPronunciationWords()Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;

    move-result-object v1

    .line 160
    :goto_2d
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 161
    iget-object v4, v10, Lcom/apple/android/music/player/A$a;->I:Landroid/util/ArrayMap;

    .line 162
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v2, v4

    const v4, 0x7f0d041d

    move v6, v13

    move/from16 v7, v26

    move-object/from16 v13, v29

    move/from16 v5, v31

    move-object/from16 v14, v32

    move-object/from16 v8, v36

    .line 163
    invoke-virtual/range {v0 .. v7}, Lcom/apple/android/music/player/A;->c0(Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;Landroid/util/ArrayMap;Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;IIZZ)Landroid/util/ArrayMap;

    move-result-object v1

    move-object v2, v3

    move v4, v6

    move v6, v5

    .line 164
    iput-object v1, v10, Lcom/apple/android/music/player/A$a;->G:Landroid/util/ArrayMap;

    if-eqz v12, :cond_40

    .line 165
    invoke-static/range {v22 .. v22}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    const v3, 0x7f0d041c

    move-object/from16 v0, p0

    move/from16 v5, v16

    move-object/from16 v1, v22

    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/player/A;->V(Ljava/lang/String;Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;IZI)V

    goto :goto_2e

    :cond_40
    move-object/from16 v0, p0

    move/from16 v5, v16

    .line 166
    :goto_2e
    invoke-virtual {v0, v6, v2}, Lcom/apple/android/music/player/A;->a0(ILcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;)I

    move-result v1

    const/high16 v15, 0x40000000    # 2.0f

    .line 167
    invoke-static {v1, v15}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v1

    const/4 v3, 0x0

    .line 168
    invoke-static {v3, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v15

    .line 169
    invoke-virtual {v2, v1, v15}, Landroid/view/View;->measure(II)V

    if-eqz v23, :cond_41

    const v1, 0x7f0a0a19

    .line 170
    invoke-virtual {v2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    if-eqz v1, :cond_41

    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    goto :goto_2f

    :cond_41
    const/4 v1, 0x0

    .line 171
    :goto_2f
    new-instance v3, Lcom/apple/android/music/player/y;

    const/4 v0, 0x0

    invoke-direct {v3, v0, v8, v12}, Lcom/apple/android/music/player/y;-><init>(ILjava/lang/Object;Z)V

    .line 172
    invoke-virtual {v2}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->v()V

    .line 173
    invoke-virtual {v2, v1, v3}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->w(Ljava/lang/Integer;Loi/l;)V

    .line 174
    iget-object v0, v10, Lcom/apple/android/music/player/A$a;->G:Landroid/util/ArrayMap;

    if-eqz v0, :cond_44

    .line 175
    invoke-virtual {v0}, Landroid/util/ArrayMap;->values()Ljava/util/Collection;

    move-result-object v0

    if-eqz v0, :cond_44

    check-cast v0, Ljava/lang/Iterable;

    .line 176
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_42
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_43

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 177
    iget-object v1, v1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->n:Ljava/util/LinkedHashMap;

    .line 178
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    .line 179
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_30
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_42

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/apple/android/music/utils/t0;

    move-object/from16 v22, v0

    .line 180
    iget-object v0, v3, Lcom/apple/android/music/utils/t0;->a:Ljava/lang/Object;

    .line 181
    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    move-object/from16 v26, v1

    .line 182
    sget-object v1, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;->TOP:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;

    invoke-virtual {v2, v0, v1}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->B(ILcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;)Ljava/lang/Integer;

    move-result-object v0

    .line 183
    iput-object v0, v3, Lcom/apple/android/music/utils/t0;->b:Ljava/io/Serializable;

    move-object/from16 v0, v22

    move-object/from16 v1, v26

    goto :goto_30

    .line 184
    :cond_43
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    :cond_44
    if-eqz v23, :cond_47

    .line 185
    iget-object v0, v10, Lcom/apple/android/music/player/A$a;->I:Landroid/util/ArrayMap;

    if-eqz v0, :cond_47

    .line 186
    invoke-virtual {v0}, Landroid/util/ArrayMap;->values()Ljava/util/Collection;

    move-result-object v0

    if-eqz v0, :cond_47

    check-cast v0, Ljava/lang/Iterable;

    .line 187
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_45
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_46

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 188
    iget-object v1, v1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->n:Ljava/util/LinkedHashMap;

    .line 189
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    .line 190
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_31
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_45

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/apple/android/music/utils/t0;

    move-object/from16 v22, v0

    .line 191
    iget-object v0, v3, Lcom/apple/android/music/utils/t0;->a:Ljava/lang/Object;

    .line 192
    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    move-object/from16 v26, v1

    .line 193
    sget-object v1, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;->BOTTOM:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;

    invoke-virtual {v2, v0, v1}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->B(ILcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;)Ljava/lang/Integer;

    move-result-object v0

    .line 194
    iput-object v0, v3, Lcom/apple/android/music/utils/t0;->b:Ljava/io/Serializable;

    move-object/from16 v0, v22

    move-object/from16 v1, v26

    goto :goto_31

    .line 195
    :cond_46
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    :cond_47
    if-eqz v23, :cond_48

    if-eq v4, v7, :cond_48

    move-object/from16 v0, p0

    move-object v1, v2

    move v2, v4

    move v3, v7

    move v4, v12

    .line 196
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/player/A;->t0(Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;ZZZI)V

    move/from16 v22, v2

    move/from16 v26, v3

    move/from16 v29, v5

    goto :goto_32

    :cond_48
    move-object/from16 v0, p0

    move/from16 v22, v4

    move/from16 v29, v5

    move/from16 v26, v7

    :goto_32
    if-eqz v19, :cond_49

    const/16 v1, 0x8

    .line 197
    invoke-virtual {v9, v1}, Landroid/view/View;->setVisibility(I)V

    .line 198
    invoke-virtual {v9}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 199
    invoke-virtual {v9}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->v()V

    const/4 v1, 0x0

    .line 200
    iput-object v1, v10, Lcom/apple/android/music/player/A$a;->H:Landroid/util/ArrayMap;

    move v9, v6

    move v8, v11

    move/from16 v11, v24

    goto/16 :goto_3a

    :cond_49
    if-eqz v27, :cond_4b

    .line 201
    invoke-virtual {v0}, Lcom/apple/android/music/player/i1;->C()Z

    move-result v1

    if-eqz v1, :cond_4a

    move-object/from16 v1, p2

    const/4 v3, 0x0

    .line 202
    invoke-virtual {v1, v3}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getPronunciationBackgroundWords(Z)Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;

    move-result-object v2

    goto :goto_33

    :cond_4a
    move-object/from16 v1, p2

    const/4 v3, 0x0

    .line 203
    invoke-virtual {v1, v3}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getBackgroundWords(Z)Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;

    move-result-object v2

    .line 204
    :goto_33
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 205
    invoke-static {v9, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const v4, 0x7f0d0420

    move-object/from16 v5, v34

    .line 206
    invoke-virtual {v0, v2, v5, v9, v4}, Lcom/apple/android/music/player/A;->b0(Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;Ljava/lang/String;Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;I)Landroid/util/ArrayMap;

    move-result-object v2

    goto :goto_34

    :cond_4b
    move-object/from16 v1, p2

    const/4 v3, 0x0

    const/4 v2, 0x0

    .line 207
    :goto_34
    iput-object v2, v10, Lcom/apple/android/music/player/A$a;->J:Landroid/util/ArrayMap;

    .line 208
    invoke-virtual {v9, v3}, Landroid/view/View;->setVisibility(I)V

    .line 209
    invoke-virtual {v0}, Lcom/apple/android/music/player/i1;->C()Z

    move-result v2

    if-eqz v2, :cond_4c

    .line 210
    invoke-virtual {v1, v3}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getBackgroundWords(Z)Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;

    move-result-object v1

    goto :goto_35

    .line 211
    :cond_4c
    invoke-virtual {v1, v3}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getPronunciationBackgroundWords(Z)Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;

    move-result-object v1

    .line 212
    :goto_35
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 213
    iget-object v2, v10, Lcom/apple/android/music/player/A$a;->J:Landroid/util/ArrayMap;

    const v4, 0x7f0d041e

    move v5, v6

    move-object v3, v9

    move v6, v11

    move/from16 v7, v24

    .line 214
    invoke-virtual/range {v0 .. v7}, Lcom/apple/android/music/player/A;->c0(Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;Landroid/util/ArrayMap;Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;IIZZ)Landroid/util/ArrayMap;

    move-result-object v1

    move-object v2, v3

    move v9, v5

    .line 215
    iput-object v1, v10, Lcom/apple/android/music/player/A$a;->H:Landroid/util/ArrayMap;

    if-eqz v30, :cond_4d

    .line 216
    invoke-static/range {v25 .. v25}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    const v3, 0x7f0d040e

    move-object/from16 v0, p0

    move/from16 v4, v22

    move-object/from16 v1, v25

    move/from16 v5, v29

    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/player/A;->V(Ljava/lang/String;Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;IZI)V

    goto :goto_36

    :cond_4d
    move-object/from16 v0, p0

    move/from16 v5, v29

    .line 217
    :goto_36
    invoke-virtual {v0, v9, v2}, Lcom/apple/android/music/player/A;->a0(ILcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;)I

    move-result v1

    const/high16 v3, 0x40000000    # 2.0f

    .line 218
    invoke-static {v1, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v1

    .line 219
    invoke-virtual {v2, v1, v15}, Landroid/view/View;->measure(II)V

    if-eqz v27, :cond_4e

    const v1, 0x7f0a0a16

    .line 220
    invoke-virtual {v2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    if-eqz v1, :cond_4e

    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    goto :goto_37

    :cond_4e
    const/4 v1, 0x0

    .line 221
    :goto_37
    new-instance v3, Lcom/apple/android/music/player/z;

    move/from16 v4, v30

    invoke-direct {v3, v4, v8}, Lcom/apple/android/music/player/z;-><init>(ZLq8/o9;)V

    .line 222
    invoke-virtual {v2}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->v()V

    .line 223
    invoke-virtual {v2, v1, v3}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->w(Ljava/lang/Integer;Loi/l;)V

    .line 224
    invoke-virtual {v2}, Landroid/view/View;->getMeasuredHeight()I

    move-result v1

    .line 225
    iput v1, v10, Lcom/apple/android/music/player/A$a;->M:I

    .line 226
    iget-object v3, v0, Lcom/apple/android/music/player/A;->y:Lcom/apple/android/music/player/fragment/K;

    if-eqz v3, :cond_4f

    .line 227
    iget-object v3, v3, Lcom/apple/android/music/player/fragment/K;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    iget-object v3, v3, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->L0:Landroid/util/SparseIntArray;

    invoke-virtual {v3, v9, v1}, Landroid/util/SparseIntArray;->put(II)V

    .line 228
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 229
    :cond_4f
    iget-object v1, v10, Lcom/apple/android/music/player/A$a;->H:Landroid/util/ArrayMap;

    if-eqz v1, :cond_52

    .line 230
    invoke-virtual {v1}, Landroid/util/ArrayMap;->values()Ljava/util/Collection;

    move-result-object v1

    if-eqz v1, :cond_52

    check-cast v1, Ljava/lang/Iterable;

    .line 231
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_50
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_51

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 232
    iget-object v3, v3, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->n:Ljava/util/LinkedHashMap;

    .line 233
    invoke-virtual {v3}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    .line 234
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_38
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_50

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/apple/android/music/utils/t0;

    .line 235
    iget-object v11, v8, Lcom/apple/android/music/utils/t0;->a:Ljava/lang/Object;

    .line 236
    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->intValue()I

    move-result v11

    .line 237
    sget-object v15, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;->TOP:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;

    invoke-virtual {v2, v11, v15}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->B(ILcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;)Ljava/lang/Integer;

    move-result-object v11

    .line 238
    iput-object v11, v8, Lcom/apple/android/music/utils/t0;->b:Ljava/io/Serializable;

    goto :goto_38

    .line 239
    :cond_51
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    :cond_52
    if-eqz v27, :cond_55

    .line 240
    iget-object v1, v10, Lcom/apple/android/music/player/A$a;->J:Landroid/util/ArrayMap;

    if-eqz v1, :cond_55

    .line 241
    invoke-virtual {v1}, Landroid/util/ArrayMap;->values()Ljava/util/Collection;

    move-result-object v1

    if-eqz v1, :cond_55

    check-cast v1, Ljava/lang/Iterable;

    .line 242
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_53
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_54

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 243
    iget-object v3, v3, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->n:Ljava/util/LinkedHashMap;

    .line 244
    invoke-virtual {v3}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    .line 245
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_39
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_53

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/apple/android/music/utils/t0;

    .line 246
    iget-object v11, v8, Lcom/apple/android/music/utils/t0;->a:Ljava/lang/Object;

    .line 247
    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->intValue()I

    move-result v11

    .line 248
    sget-object v15, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;->BOTTOM:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;

    invoke-virtual {v2, v11, v15}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->B(ILcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;)Ljava/lang/Integer;

    move-result-object v11

    .line 249
    iput-object v11, v8, Lcom/apple/android/music/utils/t0;->b:Ljava/io/Serializable;

    goto :goto_39

    .line 250
    :cond_54
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    :cond_55
    if-eqz v27, :cond_56

    if-eq v6, v7, :cond_56

    move-object v1, v2

    move v2, v6

    move v3, v7

    .line 251
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/player/A;->t0(Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;ZZZI)V

    move v8, v2

    move v11, v3

    move/from16 v30, v4

    goto :goto_3a

    :cond_56
    move/from16 v30, v4

    move v8, v6

    move v11, v7

    goto :goto_3a

    :cond_57
    move v8, v11

    move/from16 v22, v13

    move/from16 v11, v24

    move-object/from16 v13, v29

    move/from16 v9, v31

    move-object/from16 v14, v32

    .line 252
    :goto_3a
    iget-object v1, v10, Lcom/apple/android/music/player/A$a;->G:Landroid/util/ArrayMap;

    .line 253
    filled-new-array {v1}, [Landroid/util/ArrayMap;

    move-result-object v1

    invoke-static {v1}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v15

    .line 254
    iget-object v1, v0, Lcom/apple/android/music/player/A;->w:Landroid/util/SparseArray;

    filled-new-array {v1}, [Landroid/util/SparseArray;

    move-result-object v1

    invoke-static {v1}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v1

    .line 255
    iget-object v2, v0, Lcom/apple/android/music/player/A;->x:Landroid/util/SparseArray;

    if-nez v19, :cond_58

    .line 256
    iget-object v3, v10, Lcom/apple/android/music/player/A$a;->H:Landroid/util/ArrayMap;

    .line 257
    invoke-virtual {v15, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 258
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_58
    move-object/from16 v3, v21

    .line 259
    instance-of v4, v3, Lq8/o9;

    if-eqz v4, :cond_59

    move-object v4, v3

    check-cast v4, Lq8/o9;

    goto :goto_3b

    :cond_59
    const/4 v4, 0x0

    .line 260
    :goto_3b
    iget-object v5, v0, Lcom/apple/android/music/player/A;->X:[I

    iget-object v6, v0, Lcom/apple/android/music/player/A;->O:[I

    iget-object v7, v0, Lcom/apple/android/music/player/A;->Y:[I

    move/from16 p2, v8

    iget-object v8, v0, Lcom/apple/android/music/player/A;->P:[I

    if-eqz v4, :cond_87

    invoke-static {}, Lcom/apple/android/music/player/A;->q0()Z

    move-result v16

    if-nez v16, :cond_87

    move-object/from16 v16, v2

    .line 261
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v14, v2}, Ljava/util/TreeSet;->contains(Ljava/lang/Object;)Z

    move-result v2

    .line 262
    iget-object v14, v4, Lq8/o9;->Y:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    invoke-virtual {v14}, Landroid/view/View;->getScaleX()F

    move-result v21

    cmpg-float v21, v21, v28

    if-nez v21, :cond_5a

    move/from16 p1, v2

    goto :goto_3c

    :cond_5a
    move/from16 p1, v2

    .line 263
    iget-boolean v2, v10, Lcom/apple/android/music/player/A$a;->D:Z

    if-eqz v2, :cond_5b

    :goto_3c
    const/4 v2, 0x1

    goto :goto_3d

    :cond_5b
    const/4 v2, 0x0

    :goto_3d
    if-eqz p1, :cond_5c

    if-eqz v2, :cond_5c

    const/16 v21, 0x1

    goto :goto_3e

    :cond_5c
    const/16 v21, 0x0

    .line 264
    :goto_3e
    iget-object v2, v0, Lcom/apple/android/music/player/A;->a0:[I

    move/from16 v24, v11

    iget-object v11, v0, Lcom/apple/android/music/player/A;->Z:[I

    move-object/from16 v25, v11

    iget-object v11, v0, Lcom/apple/android/music/player/A;->R:[I

    move-object/from16 v28, v11

    iget-object v11, v0, Lcom/apple/android/music/player/A;->Q:[I

    iget-object v4, v4, Lq8/o9;->X:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    if-nez v17, :cond_67

    move-object/from16 v17, v2

    .line 265
    iget-object v2, v0, Lcom/apple/android/music/player/A;->t:Ljava/util/LinkedHashSet;

    move-object/from16 v29, v3

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {v2, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_5e

    .line 266
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {v2, v3}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    if-eqz v21, :cond_5e

    .line 267
    iget-object v2, v0, Lcom/apple/android/music/player/A;->u:Ljava/lang/Integer;

    if-nez v2, :cond_5d

    goto/16 :goto_68

    :cond_5d
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-eq v9, v2, :cond_5e

    goto/16 :goto_68

    :cond_5e
    if-eqz v21, :cond_68

    .line 268
    invoke-virtual {v15}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_3f
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_93

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/util/ArrayMap;

    .line 269
    iget-object v3, v10, Lcom/apple/android/music/player/A$a;->H:Landroid/util/ArrayMap;

    if-ne v2, v3, :cond_62

    if-eqz p2, :cond_5f

    move-object/from16 v2, v17

    goto :goto_40

    :cond_5f
    move-object/from16 v2, v25

    :goto_40
    if-eqz v27, :cond_61

    if-eqz v24, :cond_60

    move-object/from16 v3, v17

    goto :goto_41

    :cond_60
    move-object/from16 v3, v25

    .line 270
    :goto_41
    invoke-static/range {v24 .. v24}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    move/from16 v13, p2

    move-object v7, v4

    move-object v6, v5

    move-object v5, v3

    move/from16 v3, v30

    goto :goto_45

    :cond_61
    move/from16 v13, p2

    move-object v7, v4

    move/from16 v3, v30

    :goto_42
    const/4 v5, 0x0

    const/4 v6, 0x0

    goto :goto_45

    :cond_62
    if-eqz v22, :cond_63

    move-object/from16 v2, v28

    goto :goto_43

    :cond_63
    move-object v2, v11

    :goto_43
    if-eqz v23, :cond_65

    if-eqz v26, :cond_64

    move-object/from16 v3, v28

    goto :goto_44

    :cond_64
    move-object v3, v11

    .line 271
    :goto_44
    invoke-static/range {v26 .. v26}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    move-object v6, v5

    move-object v7, v14

    move/from16 v13, v22

    move-object v5, v3

    move v3, v12

    goto :goto_45

    :cond_65
    move v3, v12

    move-object v7, v14

    move/from16 v13, v22

    goto :goto_42

    .line 272
    :goto_45
    invoke-virtual {v7}, Landroid/view/View;->getWidth()I

    move-result v8

    invoke-virtual {v7}, Landroid/view/View;->getMeasuredWidth()I

    move-result v15

    invoke-static {v8, v15}, Ljava/lang/Math;->max(II)I

    move-result v8

    int-to-float v8, v8

    .line 273
    iget v15, v0, Lcom/apple/android/music/player/A;->b0:F

    div-float/2addr v15, v8

    .line 274
    invoke-virtual {v7}, Lcom/google/android/flexbox/FlexboxLayout;->getFlexLines()Ljava/util/List;

    move-result-object v8

    move-object/from16 p1, v1

    const-string v1, "getFlexLines(...)"

    invoke-static {v8, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v8}, Lbi/o;->s(Ljava/util/List;)I

    move-result v1

    .line 275
    new-instance v8, Lcom/apple/android/music/player/p;

    invoke-direct {v8, v15, v3, v1, v0}, Lcom/apple/android/music/player/p;-><init>(FZILcom/apple/android/music/player/A;)V

    .line 276
    sget-object v1, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;->TOP:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;

    invoke-virtual {v7, v1}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->x(Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;)Ljava/util/List;

    move-result-object v1

    invoke-static {v13}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    invoke-virtual {v8, v1, v2, v3}, Lcom/apple/android/music/player/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz v5, :cond_66

    if-eqz v6, :cond_66

    .line 277
    sget-object v1, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;->BOTTOM:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;

    invoke-virtual {v7, v1}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->x(Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v8, v1, v5, v6}, Lcom/apple/android/music/player/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_66
    move-object/from16 v1, p1

    goto/16 :goto_3f

    :cond_67
    move-object/from16 v17, v2

    move-object/from16 v29, v3

    .line 278
    :cond_68
    invoke-virtual {v15}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v3, 0x0

    :goto_46
    if-ge v3, v2, :cond_81

    .line 279
    invoke-virtual {v15, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v31

    move-object/from16 v32, v11

    move-object/from16 v11, v31

    check-cast v11, Landroid/util/ArrayMap;

    if-eqz v11, :cond_80

    .line 280
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v31

    move-object/from16 v34, v1

    move-object/from16 v1, v31

    check-cast v1, Landroid/util/SparseArray;

    move/from16 p1, v2

    .line 281
    iget-object v2, v10, Lcom/apple/android/music/player/A$a;->H:Landroid/util/ArrayMap;

    if-ne v11, v2, :cond_69

    const/4 v2, 0x1

    goto :goto_47

    :cond_69
    const/4 v2, 0x0

    :goto_47
    if-nez v2, :cond_6e

    if-eqz v21, :cond_6a

    move-object/from16 v31, v6

    goto :goto_48

    :cond_6a
    move-object/from16 v31, v8

    :goto_48
    if-eqz v22, :cond_6b

    move-object/from16 v33, v28

    goto :goto_49

    :cond_6b
    move-object/from16 v33, v32

    :goto_49
    if-eqz v23, :cond_6d

    if-eqz v26, :cond_6c

    move-object/from16 v35, v28

    goto :goto_4a

    :cond_6c
    move-object/from16 v35, v32

    .line 282
    :goto_4a
    invoke-static/range {v26 .. v26}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v36

    move-object/from16 v37, v36

    move-object/from16 v36, v5

    move-object/from16 v5, v33

    move-object/from16 v33, v35

    move/from16 v35, v12

    move-object/from16 v12, v37

    move/from16 v38, v3

    move-object/from16 v37, v4

    move-object/from16 v39, v14

    move-object/from16 v4, v31

    const/4 v3, 0x0

    :goto_4b
    move/from16 v31, v22

    goto/16 :goto_50

    :cond_6d
    move/from16 v38, v3

    move-object/from16 v37, v4

    move-object/from16 v36, v5

    move/from16 v35, v12

    move-object/from16 v39, v14

    move-object/from16 v4, v31

    move-object/from16 v5, v33

    const/4 v3, 0x0

    const/4 v12, 0x0

    const/16 v33, 0x0

    goto :goto_4b

    :cond_6e
    if-eqz v21, :cond_6f

    move-object/from16 v31, v5

    goto :goto_4c

    :cond_6f
    move-object/from16 v31, v7

    :goto_4c
    if-eqz p2, :cond_70

    move-object/from16 v33, v17

    goto :goto_4d

    :cond_70
    move-object/from16 v33, v25

    :goto_4d
    if-eqz v27, :cond_72

    if-eqz v24, :cond_71

    move-object/from16 v35, v17

    goto :goto_4e

    :cond_71
    move-object/from16 v35, v25

    .line 283
    :goto_4e
    invoke-static/range {v24 .. v24}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v36

    move-object/from16 v37, v36

    move-object/from16 v36, v5

    move-object/from16 v5, v33

    move-object/from16 v33, v35

    move/from16 v35, v12

    move-object/from16 v12, v37

    move/from16 v38, v3

    move-object/from16 v37, v4

    move-object/from16 v39, v37

    move-object/from16 v4, v31

    const/4 v3, 0x0

    :goto_4f
    move/from16 v31, p2

    goto :goto_50

    :cond_72
    move/from16 v38, v3

    move-object/from16 v37, v4

    move-object/from16 v39, v37

    move-object/from16 v36, v5

    move/from16 v35, v12

    move-object/from16 v4, v31

    move-object/from16 v5, v33

    const/4 v3, 0x0

    const/4 v12, 0x0

    const/16 v33, 0x0

    goto :goto_4f

    .line 284
    :goto_50
    invoke-static {v11, v1, v9, v3}, Lcom/apple/android/music/player/A;->h0(Landroid/util/ArrayMap;Landroid/util/SparseArray;IZ)I

    move-result v1

    if-ltz v1, :cond_7a

    const/4 v3, 0x0

    .line 285
    :goto_51
    invoke-virtual {v11, v3}, Landroid/util/ArrayMap;->valueAt(I)Ljava/lang/Object;

    move-result-object v40

    move-object/from16 v41, v4

    move-object/from16 v4, v40

    check-cast v4, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 286
    invoke-static {v4, v2}, Lcom/apple/android/music/player/A;->i0(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Z)Ljava/util/List;

    move-result-object v40

    .line 287
    invoke-interface/range {v40 .. v40}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v42

    :goto_52
    invoke-interface/range {v42 .. v42}, Ljava/util/Iterator;->hasNext()Z

    move-result v43

    if-eqz v43, :cond_75

    invoke-interface/range {v42 .. v42}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v43

    move/from16 v44, v2

    move-object/from16 v2, v43

    check-cast v2, Landroidx/databinding/ViewDataBinding;

    move-object/from16 v43, v4

    .line 288
    instance-of v4, v2, Lq8/G9;

    if-eqz v4, :cond_73

    .line 289
    check-cast v2, Lq8/G9;

    iget-object v2, v2, Lq8/G9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    goto :goto_53

    .line 290
    :cond_73
    const-string v4, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordKaraokeBgBinding"

    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Lq8/E9;

    iget-object v2, v2, Lq8/E9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    :goto_53
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    if-eqz v21, :cond_74

    .line 291
    iget v4, v0, Lcom/apple/android/music/player/A;->J:F

    invoke-virtual {v2, v4}, Landroid/view/View;->setTranslationY(F)V

    :goto_54
    move-object/from16 v4, v43

    move/from16 v2, v44

    goto :goto_52

    :cond_74
    const/4 v4, 0x0

    .line 292
    invoke-virtual {v2, v4}, Landroid/view/View;->setTranslationY(F)V

    goto :goto_54

    :cond_75
    move/from16 v44, v2

    move-object/from16 v43, v4

    const/4 v4, 0x0

    if-ne v3, v1, :cond_79

    move-object v2, v7

    .line 293
    sget-object v7, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;->TOP:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;

    move-object/from16 v18, v16

    move-object/from16 v16, v6

    move/from16 v6, v31

    move-object/from16 v31, v17

    move-object/from16 v17, v15

    move-object/from16 v15, v18

    move/from16 v18, v4

    move-object/from16 v45, v37

    move-object/from16 v4, v41

    move/from16 v37, p1

    move-object/from16 v41, v13

    move-object/from16 p1, v29

    move-object/from16 v29, v2

    move v13, v3

    move-object/from16 v3, v39

    move-object/from16 v2, v40

    move-object/from16 v39, v8

    move-object/from16 v40, v14

    move/from16 v8, v44

    move v14, v1

    move-object/from16 v1, v43

    .line 294
    invoke-virtual/range {v0 .. v7}, Lcom/apple/android/music/player/A;->X(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Ljava/util/List;Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;[I[IZLcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;)V

    move-object/from16 v42, v5

    move/from16 v43, v6

    if-eqz v33, :cond_78

    if-eqz v12, :cond_78

    if-nez v8, :cond_76

    .line 295
    iget-object v0, v10, Lcom/apple/android/music/player/A$a;->I:Landroid/util/ArrayMap;

    goto :goto_55

    .line 296
    :cond_76
    iget-object v0, v10, Lcom/apple/android/music/player/A$a;->J:Landroid/util/ArrayMap;

    :goto_55
    if-eqz v0, :cond_77

    .line 297
    iget v1, v1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->d:I

    .line 298
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/util/ArrayMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    move-object v1, v0

    goto :goto_56

    :cond_77
    const/4 v1, 0x0

    .line 299
    :goto_56
    invoke-static {v1, v8}, Lcom/apple/android/music/player/A;->i0(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Z)Ljava/util/List;

    move-result-object v2

    .line 300
    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    .line 301
    sget-object v7, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;->BOTTOM:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;

    move-object/from16 v0, p0

    move-object/from16 v5, v33

    .line 302
    invoke-virtual/range {v0 .. v7}, Lcom/apple/android/music/player/A;->X(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Ljava/util/List;Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;[I[IZLcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;)V

    goto :goto_57

    :cond_78
    move-object/from16 v0, p0

    move-object/from16 v5, v33

    goto :goto_57

    :cond_79
    move/from16 v18, v4

    move-object/from16 v42, v5

    move-object/from16 v40, v14

    move/from16 v43, v31

    move-object/from16 v5, v33

    move-object/from16 v45, v37

    move-object/from16 v4, v41

    move/from16 v37, p1

    move v14, v1

    move-object/from16 v41, v13

    move-object/from16 v31, v17

    move-object/from16 p1, v29

    move v13, v3

    move-object/from16 v29, v7

    move-object/from16 v17, v15

    move-object/from16 v15, v16

    move-object/from16 v3, v39

    move-object/from16 v16, v6

    move-object/from16 v39, v8

    move/from16 v8, v44

    :goto_57
    const/16 v20, 0x1

    if-eq v13, v14, :cond_7b

    add-int/lit8 v1, v13, 0x1

    move-object/from16 v33, v5

    move v2, v8

    move-object/from16 v6, v16

    move-object/from16 v7, v29

    move-object/from16 v8, v39

    move-object/from16 v13, v41

    move-object/from16 v5, v42

    move-object/from16 v29, p1

    move-object/from16 v39, v3

    move-object/from16 v16, v15

    move-object/from16 v15, v17

    move-object/from16 v17, v31

    move/from16 p1, v37

    move/from16 v31, v43

    move-object/from16 v37, v45

    move v3, v1

    move v1, v14

    move-object/from16 v14, v40

    goto/16 :goto_51

    :cond_7a
    move-object/from16 v41, v13

    move-object/from16 v40, v14

    move/from16 v43, v31

    move-object/from16 v45, v37

    move-object/from16 v3, v39

    const/16 v18, 0x0

    move/from16 v37, p1

    move v14, v1

    move-object/from16 v39, v8

    move-object/from16 v31, v17

    move-object/from16 p1, v29

    move v8, v2

    move-object/from16 v29, v7

    move-object/from16 v17, v15

    move-object/from16 v15, v16

    move-object/from16 v16, v6

    const/16 v20, 0x1

    .line 303
    :cond_7b
    invoke-virtual {v11}, Landroid/util/ArrayMap;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    add-int/lit8 v2, v14, 0x1

    if-ltz v2, :cond_7f

    if-gt v2, v1, :cond_7f

    .line 304
    invoke-virtual {v11, v2}, Landroid/util/ArrayMap;->valueAt(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 305
    invoke-static {v1, v8}, Lcom/apple/android/music/player/A;->i0(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Z)Ljava/util/List;

    move-result-object v2

    .line 306
    invoke-static {v2}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/databinding/ViewDataBinding;

    .line 307
    iget-object v1, v1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->n:Ljava/util/LinkedHashMap;

    .line 308
    invoke-virtual {v1, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/utils/t0;

    if-eqz v1, :cond_7c

    .line 309
    iget-object v1, v1, Lcom/apple/android/music/utils/t0;->b:Ljava/io/Serializable;

    .line 310
    check-cast v1, Ljava/lang/Integer;

    goto :goto_58

    :cond_7c
    const/4 v1, 0x0

    :goto_58
    if-eqz v1, :cond_7f

    const/4 v2, -0x1

    if-le v14, v2, :cond_7d

    .line 311
    invoke-virtual {v11, v14}, Landroid/util/ArrayMap;->valueAt(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 312
    invoke-static {v2, v8}, Lcom/apple/android/music/player/A;->i0(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Z)Ljava/util/List;

    move-result-object v4

    .line 313
    invoke-static {v4}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroidx/databinding/ViewDataBinding;

    .line 314
    iget-object v2, v2, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->n:Ljava/util/LinkedHashMap;

    .line 315
    invoke-virtual {v2, v4}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/apple/android/music/utils/t0;

    if-eqz v2, :cond_7d

    .line 316
    iget-object v2, v2, Lcom/apple/android/music/utils/t0;->b:Ljava/io/Serializable;

    .line 317
    check-cast v2, Ljava/lang/Integer;

    goto :goto_59

    :cond_7d
    const/4 v2, 0x0

    :goto_59
    if-nez v8, :cond_7e

    move-object/from16 v7, v39

    goto :goto_5a

    :cond_7e
    move-object/from16 v7, v29

    .line 318
    :goto_5a
    new-instance v4, LQ9/o;

    invoke-direct {v4, v2, v7}, LQ9/o;-><init>(Ljava/lang/Integer;[I)V

    .line 319
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v2

    sget-object v5, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;->TOP:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;

    invoke-virtual {v3, v2, v5}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->y(ILcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;)[Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    move-result-object v2

    invoke-static/range {v43 .. v43}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    invoke-virtual {v4, v2, v5}, LQ9/o;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz v12, :cond_7f

    .line 320
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    sget-object v2, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;->BOTTOM:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;

    invoke-virtual {v3, v1, v2}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->y(ILcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;)[Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    move-result-object v1

    invoke-virtual {v4, v1, v12}, LQ9/o;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_7f
    :goto_5b
    const/16 v20, 0x1

    goto :goto_5c

    :cond_80
    move-object/from16 v34, v1

    move/from16 v37, v2

    move/from16 v38, v3

    move-object/from16 v45, v4

    move-object/from16 v36, v5

    move-object/from16 v39, v8

    move/from16 v35, v12

    move-object/from16 v41, v13

    move-object/from16 v40, v14

    move-object/from16 v31, v17

    move-object/from16 p1, v29

    const/16 v18, 0x0

    move-object/from16 v29, v7

    move-object/from16 v17, v15

    move-object/from16 v15, v16

    move-object/from16 v16, v6

    goto :goto_5b

    :goto_5c
    add-int/lit8 v3, v38, 0x1

    move-object/from16 v6, v16

    move-object/from16 v7, v29

    move-object/from16 v11, v32

    move-object/from16 v1, v34

    move/from16 v12, v35

    move-object/from16 v5, v36

    move/from16 v2, v37

    move-object/from16 v8, v39

    move-object/from16 v14, v40

    move-object/from16 v13, v41

    move-object/from16 v4, v45

    move-object/from16 v29, p1

    move-object/from16 v16, v15

    move-object/from16 v15, v17

    move-object/from16 v17, v31

    goto/16 :goto_46

    :cond_81
    move-object/from16 v45, v4

    move-object/from16 v39, v8

    move/from16 v35, v12

    move-object/from16 v41, v13

    move-object/from16 v40, v14

    move-object/from16 v15, v16

    move-object/from16 p1, v29

    move-object/from16 v29, v7

    if-nez v19, :cond_85

    .line 321
    invoke-virtual {v15, v9}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_82

    const/4 v1, 0x1

    goto :goto_5d

    :cond_82
    const/4 v1, 0x0

    :goto_5d
    if-nez v21, :cond_85

    if-eqz v1, :cond_83

    goto :goto_5e

    .line 322
    :cond_83
    move-object/from16 v12, p1

    check-cast v12, Lq8/o9;

    iget-object v1, v12, Lq8/o9;->X:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    move-object/from16 v13, v41

    invoke-static {v1, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 323
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v2

    if-eqz v2, :cond_84

    const/4 v3, 0x0

    .line 324
    iput v3, v2, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 325
    invoke-virtual {v1, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    goto :goto_5f

    .line 326
    :cond_84
    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"

    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_85
    :goto_5e
    move-object/from16 v13, v41

    .line 327
    :goto_5f
    new-instance v1, Lcom/apple/android/music/library3/V;

    const/4 v14, 0x1

    invoke-direct {v1, v14}, Lcom/apple/android/music/library3/V;-><init>(I)V

    if-eqz v35, :cond_86

    .line 328
    invoke-static/range {v22 .. v22}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    move-object/from16 v5, v39

    move-object/from16 v3, v40

    invoke-virtual {v1, v5, v3, v2}, Lcom/apple/android/music/library3/V;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_86
    if-eqz v30, :cond_93

    move-object/from16 v2, v45

    .line 329
    invoke-static {v2, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static/range {p2 .. p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    move-object/from16 v6, v29

    invoke-virtual {v1, v6, v2, v3}, Lcom/apple/android/music/library3/V;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_68

    :cond_87
    move-object/from16 v36, v5

    move-object/from16 v16, v6

    move-object v6, v7

    move-object v5, v8

    move/from16 v35, v12

    move-object/from16 v17, v15

    const/4 v3, 0x0

    const/16 v18, 0x0

    if-eqz v4, :cond_92

    .line 330
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    move-object/from16 v2, v33

    invoke-virtual {v2, v1}, Ljava/util/TreeSet;->contains(Ljava/lang/Object;)Z

    move-result v1

    .line 331
    invoke-virtual/range {v17 .. v17}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_88
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_93

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroid/util/ArrayMap;

    .line 332
    iget-object v8, v10, Lcom/apple/android/music/player/A$a;->H:Landroid/util/ArrayMap;

    if-ne v7, v8, :cond_89

    const/4 v7, 0x1

    goto :goto_60

    :cond_89
    move v7, v3

    :goto_60
    if-eqz v7, :cond_8a

    move/from16 v12, v30

    goto :goto_61

    :cond_8a
    move/from16 v12, v35

    :goto_61
    if-nez v7, :cond_8c

    if-eqz v1, :cond_8b

    move-object/from16 v7, v16

    goto :goto_62

    :cond_8b
    move-object v7, v5

    .line 333
    :goto_62
    iget-object v8, v4, Lq8/o9;->Y:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    move-object v11, v8

    move/from16 v13, v22

    move-object v8, v5

    goto :goto_64

    :cond_8c
    if-eqz v1, :cond_8d

    move-object/from16 v7, v36

    goto :goto_63

    :cond_8d
    move-object v7, v6

    .line 334
    :goto_63
    iget-object v8, v4, Lq8/o9;->X:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    move/from16 v13, p2

    move-object v11, v8

    move-object v8, v6

    .line 335
    :goto_64
    invoke-virtual {v11}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->getAllMasks()Ljava/util/List;

    move-result-object v14

    .line 336
    check-cast v14, Ljava/lang/Iterable;

    .line 337
    invoke-interface {v14}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v14

    move v15, v3

    :goto_65
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    move-result v17

    if-eqz v17, :cond_88

    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v17

    const/16 v20, 0x1

    add-int/lit8 v19, v15, 0x1

    if-ltz v15, :cond_91

    move-object/from16 v15, v17

    check-cast v15, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    if-eqz v12, :cond_8e

    .line 338
    iget v3, v15, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->d:I

    .line 339
    invoke-virtual {v11}, Lcom/google/android/flexbox/FlexboxLayout;->getFlexItemCount()I

    move-result v17

    move/from16 v21, v1

    add-int/lit8 v1, v17, -0x1

    if-ne v3, v1, :cond_8f

    move-object v1, v8

    goto :goto_66

    :cond_8e
    move/from16 v21, v1

    :cond_8f
    move-object v1, v7

    :goto_66
    if-eqz v13, :cond_90

    move/from16 v3, p1

    goto :goto_67

    :cond_90
    move/from16 v3, v18

    .line 340
    :goto_67
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    move-object/from16 v17, v2

    const/4 v2, 0x0

    .line 341
    invoke-virtual {v15, v1, v2, v3}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->b([I[FLjava/lang/Float;)V

    move-object/from16 v2, v17

    move/from16 v15, v19

    move/from16 v1, v21

    const/4 v3, 0x0

    goto :goto_65

    :cond_91
    const/4 v2, 0x0

    .line 342
    invoke-static {}, Lbi/o;->z()V

    throw v2

    .line 343
    :cond_92
    invoke-static {}, LC3/k;->e()V

    .line 344
    :cond_93
    :goto_68
    iget-boolean v1, v0, Lcom/apple/android/music/player/A;->A:Z

    if-nez v1, :cond_94

    .line 345
    invoke-static {}, Lcom/apple/android/music/player/A;->q0()Z

    move-result v1

    if-nez v1, :cond_94

    .line 346
    invoke-virtual {v0, v10, v9}, Lcom/apple/android/music/player/A;->j0(Lcom/apple/android/music/player/A$a;I)V

    :cond_94
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-void

    :cond_95
    move-object/from16 p1, v12

    .line 347
    const-string v1, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsLineWritersCreditsBinding"

    move-object/from16 v3, p1

    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v12, v3

    check-cast v12, Lq8/u9;

    .line 348
    iget-object v1, v0, Lcom/apple/android/music/player/A;->K:Ljava/lang/CharSequence;

    invoke-virtual {v12, v1}, Lq8/u9;->o0(Ljava/lang/CharSequence;)V

    .line 349
    iget-object v1, v0, Lcom/apple/android/music/player/A;->o:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    if-eqz v1, :cond_97

    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    move-result-object v1

    if-eqz v1, :cond_97

    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->isTranslationAutomaticallyCreated()Z

    move-result v1

    const/4 v14, 0x1

    if-ne v1, v14, :cond_96

    move v6, v14

    goto :goto_6a

    :cond_96
    :goto_69
    const/4 v6, 0x0

    goto :goto_6a

    :cond_97
    const/4 v14, 0x1

    goto :goto_69

    .line 350
    :goto_6a
    iget-object v1, v0, Lcom/apple/android/music/player/A;->o:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    if-eqz v1, :cond_98

    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    move-result-object v1

    if-eqz v1, :cond_98

    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->isPronunciationAutomaticallyCreated()Z

    move-result v1

    if-ne v1, v14, :cond_98

    move v8, v14

    goto :goto_6b

    :cond_98
    const/4 v8, 0x0

    :goto_6b
    if-nez v6, :cond_99

    if-eqz v8, :cond_9c

    .line 351
    :cond_99
    iget-object v1, v12, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    if-eqz v6, :cond_9a

    if-eqz v8, :cond_9a

    const v3, 0x7f14064a

    goto :goto_6c

    :cond_9a
    if-eqz v6, :cond_9b

    const v3, 0x7f140649

    goto :goto_6c

    :cond_9b
    const v3, 0x7f140648

    :goto_6c
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v12, v2}, Lq8/u9;->p0(Ljava/lang/CharSequence;)V

    .line 352
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    const v2, 0x7f08063a

    .line 353
    invoke-virtual {v1, v2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    .line 354
    invoke-virtual {v12, v1}, Lq8/u9;->q0(Landroid/graphics/drawable/Drawable;)V

    .line 355
    :cond_9c
    iget-object v0, v0, Lcom/apple/android/music/player/A;->K:Ljava/lang/CharSequence;

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, v10, Lcom/apple/android/music/player/i1$b;->v:Ljava/lang/String;

    const/4 v1, 0x0

    .line 356
    iput-object v1, v10, Lcom/apple/android/music/player/A$a;->z:Ljava/lang/String;

    .line 357
    iput-object v1, v10, Lcom/apple/android/music/player/i1$b;->w:Ljava/lang/String;

    .line 358
    iput-object v1, v10, Lcom/apple/android/music/player/i1$b;->x:Ljava/lang/String;

    .line 359
    iput-object v1, v10, Lcom/apple/android/music/player/A$a;->A:Ljava/lang/String;

    .line 360
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-void
.end method

.method public final m(Landroidx/recyclerview/widget/RecyclerView$D;ILjava/util/List;)V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v6, p2

    .line 4
    .line 5
    move-object/from16 v7, p3

    .line 6
    .line 7
    move-object/from16 v8, p1

    .line 8
    .line 9
    check-cast v8, Lcom/apple/android/music/player/A$a;

    .line 10
    .line 11
    const-string v1, "payloads"

    .line 12
    .line 13
    invoke-static {v7, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    iget-object v9, v8, Lcom/apple/android/music/player/i1$b;->y:Ljava/util/LinkedHashSet;

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    invoke-interface {v9}, Ljava/util/Set;->clear()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v8, v6}, Lcom/apple/android/music/player/A;->l(Landroidx/recyclerview/widget/RecyclerView$D;I)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    sget-object v10, Lcom/apple/android/music/player/i1;->h:Ljava/lang/String;

    .line 32
    .line 33
    invoke-interface {v7, v10}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_13

    .line 38
    .line 39
    invoke-interface {v9, v10}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v6}, Lcom/apple/android/music/player/A;->f(I)I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    const/4 v2, 0x3

    .line 47
    if-ne v1, v2, :cond_13

    .line 48
    .line 49
    const-string v1, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsLineKaraokeBinding"

    .line 50
    .line 51
    iget-object v2, v8, Lcom/apple/android/music/player/i1$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 52
    .line 53
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    check-cast v2, Lq8/o9;

    .line 57
    .line 58
    const/4 v1, 0x1

    .line 59
    invoke-virtual {v0, v6, v1}, Lcom/apple/android/music/player/A;->F(IZ)I

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    iget-object v4, v0, Lcom/apple/android/music/player/A;->p:Lcom/apple/android/music/ttml/j;

    .line 64
    .line 65
    if-eqz v4, :cond_1

    .line 66
    .line 67
    invoke-virtual {v4, v3}, Lcom/apple/android/music/ttml/j;->a(I)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    if-eqz v3, :cond_1

    .line 72
    .line 73
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    move-object v13, v3

    .line 78
    goto :goto_0

    .line 79
    :cond_1
    const/4 v13, 0x0

    .line 80
    :goto_0
    if-nez v13, :cond_2

    .line 81
    .line 82
    iget-object v0, v0, Lcom/apple/android/music/player/A;->p:Lcom/apple/android/music/ttml/j;

    .line 83
    .line 84
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    invoke-static {v13}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :cond_2
    iget-boolean v3, v0, Lcom/apple/android/music/player/i1;->d:Z

    .line 92
    .line 93
    const-string v14, "bgLineFlexbox"

    .line 94
    .line 95
    const-string v4, "karaokeLineFlexbox"

    .line 96
    .line 97
    iget-object v5, v2, Lq8/o9;->Y:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 98
    .line 99
    iget-object v2, v2, Lq8/o9;->X:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 100
    .line 101
    if-eqz v3, :cond_11

    .line 102
    .line 103
    invoke-virtual {v13}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlLineText()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    invoke-virtual {v13}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlBackgroundVocalsLineText()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    invoke-virtual {v13}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlTranslationLineText()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v11

    .line 115
    invoke-virtual {v13}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlTranslatedBackgroundVocalsLineText()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v12

    .line 119
    invoke-virtual {v13}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlPronunciationLineText()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v15

    .line 123
    move-object/from16 v16, v2

    .line 124
    .line 125
    invoke-virtual {v13}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlPronunciationBackgroundVocalsLineText()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    move-object/from16 v17, v13

    .line 130
    .line 131
    iget-boolean v13, v0, Lcom/apple/android/music/player/i1;->e:Z

    .line 132
    .line 133
    move/from16 v18, v13

    .line 134
    .line 135
    const-string v13, "toLowerCase(...)"

    .line 136
    .line 137
    if-eqz v18, :cond_3

    .line 138
    .line 139
    invoke-static {v15}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    invoke-static {v15}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 143
    .line 144
    .line 145
    move-result v18

    .line 146
    if-nez v18, :cond_3

    .line 147
    .line 148
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    sget-object v6, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 152
    .line 153
    move-object/from16 v18, v10

    .line 154
    .line 155
    invoke-virtual {v3, v6}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v10

    .line 159
    invoke-static {v10, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v15, v6}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v6

    .line 166
    invoke-static {v6, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v10, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v6

    .line 173
    if-nez v6, :cond_4

    .line 174
    .line 175
    const/4 v6, 0x1

    .line 176
    goto :goto_1

    .line 177
    :cond_3
    move-object/from16 v18, v10

    .line 178
    .line 179
    :cond_4
    const/4 v6, 0x0

    .line 180
    :goto_1
    iget-boolean v10, v0, Lcom/apple/android/music/player/i1;->e:Z

    .line 181
    .line 182
    if-eqz v10, :cond_5

    .line 183
    .line 184
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 188
    .line 189
    .line 190
    move-result v10

    .line 191
    if-nez v10, :cond_5

    .line 192
    .line 193
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    sget-object v10, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 197
    .line 198
    move/from16 v19, v6

    .line 199
    .line 200
    invoke-virtual {v1, v10}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v6

    .line 204
    invoke-static {v6, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v2, v10}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v10

    .line 211
    invoke-static {v10, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v6, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 215
    .line 216
    .line 217
    move-result v6

    .line 218
    if-nez v6, :cond_6

    .line 219
    .line 220
    const/4 v6, 0x1

    .line 221
    goto :goto_2

    .line 222
    :cond_5
    move/from16 v19, v6

    .line 223
    .line 224
    :cond_6
    const/4 v6, 0x0

    .line 225
    :goto_2
    invoke-static {v15}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    .line 226
    .line 227
    .line 228
    move-result v10

    .line 229
    invoke-static {v2}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    .line 230
    .line 231
    .line 232
    move-result v2

    .line 233
    invoke-static {v11}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    invoke-static {v11}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 237
    .line 238
    .line 239
    move-result v15

    .line 240
    if-nez v15, :cond_7

    .line 241
    .line 242
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    sget-object v15, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 246
    .line 247
    move/from16 v20, v6

    .line 248
    .line 249
    invoke-virtual {v3, v15}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v6

    .line 253
    invoke-static {v6, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v11, v15}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v15

    .line 260
    invoke-static {v15, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {v6, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    move-result v6

    .line 267
    if-nez v6, :cond_8

    .line 268
    .line 269
    const/4 v6, 0x1

    .line 270
    goto :goto_3

    .line 271
    :cond_7
    move/from16 v20, v6

    .line 272
    .line 273
    :cond_8
    const/4 v6, 0x0

    .line 274
    :goto_3
    invoke-static {v12}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 275
    .line 276
    .line 277
    invoke-static {v12}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 278
    .line 279
    .line 280
    move-result v15

    .line 281
    if-nez v15, :cond_9

    .line 282
    .line 283
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 284
    .line 285
    .line 286
    sget-object v15, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 287
    .line 288
    move-object/from16 v21, v3

    .line 289
    .line 290
    invoke-virtual {v1, v15}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v3

    .line 294
    invoke-static {v3, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    invoke-virtual {v12, v15}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v15

    .line 301
    invoke-static {v15, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 302
    .line 303
    .line 304
    invoke-virtual {v3, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 305
    .line 306
    .line 307
    move-result v3

    .line 308
    if-nez v3, :cond_a

    .line 309
    .line 310
    const/4 v13, 0x1

    .line 311
    goto :goto_4

    .line 312
    :cond_9
    move-object/from16 v21, v3

    .line 313
    .line 314
    :cond_a
    const/4 v13, 0x0

    .line 315
    :goto_4
    invoke-static/range {v21 .. v21}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    .line 316
    .line 317
    .line 318
    move-result v3

    .line 319
    invoke-static {v1}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    .line 320
    .line 321
    .line 322
    move-result v15

    .line 323
    iget-object v1, v0, Lcom/apple/android/music/player/A;->d0:Landroid/util/SparseArray;

    .line 324
    .line 325
    if-eqz v1, :cond_b

    .line 326
    .line 327
    invoke-virtual/range {v17 .. v17}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getLineId()I

    .line 328
    .line 329
    .line 330
    move-result v0

    .line 331
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    move-result-object v0

    .line 335
    check-cast v0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$a;

    .line 336
    .line 337
    if-eqz v0, :cond_b

    .line 338
    .line 339
    iget v0, v0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$a;->c:I

    .line 340
    .line 341
    goto :goto_5

    .line 342
    :cond_b
    const/4 v0, 0x5

    .line 343
    :goto_5
    if-eqz v6, :cond_c

    .line 344
    .line 345
    if-eqz v19, :cond_c

    .line 346
    .line 347
    if-ne v3, v10, :cond_d

    .line 348
    .line 349
    :cond_c
    if-eqz v13, :cond_e

    .line 350
    .line 351
    if-eqz v20, :cond_e

    .line 352
    .line 353
    if-eq v15, v2, :cond_e

    .line 354
    .line 355
    :cond_d
    const/4 v10, 0x1

    .line 356
    goto :goto_6

    .line 357
    :cond_e
    const/4 v10, 0x0

    .line 358
    :goto_6
    new-instance v1, Lcom/apple/android/music/player/f;

    .line 359
    .line 360
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 361
    .line 362
    .line 363
    if-eqz v6, :cond_f

    .line 364
    .line 365
    if-nez v10, :cond_f

    .line 366
    .line 367
    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 368
    .line 369
    .line 370
    move v4, v3

    .line 371
    const v3, 0x7f0d041c

    .line 372
    .line 373
    .line 374
    move-object v2, v11

    .line 375
    move-object v11, v1

    .line 376
    move-object v1, v2

    .line 377
    move-object v2, v5

    .line 378
    move-object/from16 v6, v16

    .line 379
    .line 380
    move v5, v0

    .line 381
    move-object/from16 v0, p0

    .line 382
    .line 383
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/player/A;->V(Ljava/lang/String;Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;IZI)V

    .line 384
    .line 385
    .line 386
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 387
    .line 388
    .line 389
    move-result v1

    .line 390
    const/high16 v3, 0x40000000    # 2.0f

    .line 391
    .line 392
    invoke-static {v1, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 393
    .line 394
    .line 395
    move-result v1

    .line 396
    move/from16 p1, v4

    .line 397
    .line 398
    const/4 v3, 0x0

    .line 399
    invoke-static {v3, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 400
    .line 401
    .line 402
    move-result v4

    .line 403
    invoke-virtual {v2, v1, v4}, Landroid/view/View;->measure(II)V

    .line 404
    .line 405
    .line 406
    const/4 v1, 0x0

    .line 407
    invoke-virtual {v2, v1, v1}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->w(Ljava/lang/Integer;Loi/l;)V

    .line 408
    .line 409
    .line 410
    invoke-static/range {p1 .. p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 411
    .line 412
    .line 413
    move-result-object v1

    .line 414
    iget-object v3, v0, Lcom/apple/android/music/player/A;->P:[I

    .line 415
    .line 416
    invoke-virtual {v11, v3, v2, v1}, Lcom/apple/android/music/player/f;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 417
    .line 418
    .line 419
    goto :goto_7

    .line 420
    :cond_f
    move v5, v0

    .line 421
    move-object v11, v1

    .line 422
    move/from16 p1, v3

    .line 423
    .line 424
    move-object/from16 v6, v16

    .line 425
    .line 426
    move-object/from16 v0, p0

    .line 427
    .line 428
    :goto_7
    if-eqz v13, :cond_10

    .line 429
    .line 430
    if-nez v10, :cond_10

    .line 431
    .line 432
    invoke-static {v6, v14}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 433
    .line 434
    .line 435
    const v3, 0x7f0d040e

    .line 436
    .line 437
    .line 438
    move/from16 v4, p1

    .line 439
    .line 440
    move-object v2, v6

    .line 441
    move-object v1, v12

    .line 442
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/player/A;->V(Ljava/lang/String;Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;IZI)V

    .line 443
    .line 444
    .line 445
    invoke-virtual {v6}, Landroid/view/View;->getWidth()I

    .line 446
    .line 447
    .line 448
    move-result v1

    .line 449
    const/high16 v3, 0x40000000    # 2.0f

    .line 450
    .line 451
    invoke-static {v1, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 452
    .line 453
    .line 454
    move-result v1

    .line 455
    const/4 v3, 0x0

    .line 456
    invoke-static {v3, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 457
    .line 458
    .line 459
    move-result v2

    .line 460
    invoke-virtual {v6, v1, v2}, Landroid/view/View;->measure(II)V

    .line 461
    .line 462
    .line 463
    const/4 v1, 0x0

    .line 464
    invoke-virtual {v6, v1, v1}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->w(Ljava/lang/Integer;Loi/l;)V

    .line 465
    .line 466
    .line 467
    invoke-static {v15}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 468
    .line 469
    .line 470
    move-result-object v1

    .line 471
    iget-object v2, v0, Lcom/apple/android/music/player/A;->Y:[I

    .line 472
    .line 473
    invoke-virtual {v11, v2, v6, v1}, Lcom/apple/android/music/player/f;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 474
    .line 475
    .line 476
    invoke-virtual {v6}, Landroid/view/View;->getMeasuredHeight()I

    .line 477
    .line 478
    .line 479
    move-result v1

    .line 480
    iput v1, v8, Lcom/apple/android/music/player/A$a;->M:I

    .line 481
    .line 482
    iget-object v1, v0, Lcom/apple/android/music/player/A;->y:Lcom/apple/android/music/player/fragment/K;

    .line 483
    .line 484
    if-eqz v1, :cond_10

    .line 485
    .line 486
    invoke-virtual/range {v17 .. v17}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getLineId()I

    .line 487
    .line 488
    .line 489
    move-result v2

    .line 490
    iget v3, v8, Lcom/apple/android/music/player/A$a;->M:I

    .line 491
    .line 492
    iget-object v1, v1, Lcom/apple/android/music/player/fragment/K;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 493
    .line 494
    iget-object v1, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->L0:Landroid/util/SparseIntArray;

    .line 495
    .line 496
    invoke-virtual {v1, v2, v3}, Landroid/util/SparseIntArray;->put(II)V

    .line 497
    .line 498
    .line 499
    :cond_10
    move v12, v10

    .line 500
    goto :goto_a

    .line 501
    :cond_11
    move-object v6, v2

    .line 502
    move-object v2, v5

    .line 503
    move-object/from16 v18, v10

    .line 504
    .line 505
    move-object/from16 v17, v13

    .line 506
    .line 507
    new-instance v1, LX/b;

    .line 508
    .line 509
    const/4 v3, 0x1

    .line 510
    invoke-direct {v1, v3}, LX/b;-><init>(I)V

    .line 511
    .line 512
    .line 513
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 514
    .line 515
    .line 516
    const v3, 0x7f0a0743

    .line 517
    .line 518
    .line 519
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 520
    .line 521
    .line 522
    move-result-object v3

    .line 523
    invoke-virtual {v1, v2, v3}, LX/b;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 524
    .line 525
    .line 526
    invoke-static {v6, v14}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 527
    .line 528
    .line 529
    const v2, 0x7f0a072e

    .line 530
    .line 531
    .line 532
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 533
    .line 534
    .line 535
    move-result-object v2

    .line 536
    invoke-virtual {v1, v6, v2}, LX/b;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 537
    .line 538
    .line 539
    move-result-object v1

    .line 540
    check-cast v1, Ljava/lang/Boolean;

    .line 541
    .line 542
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 543
    .line 544
    .line 545
    move-result v1

    .line 546
    if-eqz v1, :cond_12

    .line 547
    .line 548
    invoke-virtual {v6}, Landroid/view/View;->getWidth()I

    .line 549
    .line 550
    .line 551
    move-result v1

    .line 552
    const/high16 v3, 0x40000000    # 2.0f

    .line 553
    .line 554
    invoke-static {v1, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 555
    .line 556
    .line 557
    move-result v1

    .line 558
    const/4 v3, 0x0

    .line 559
    invoke-static {v3, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 560
    .line 561
    .line 562
    move-result v2

    .line 563
    invoke-virtual {v6, v1, v2}, Landroid/view/View;->measure(II)V

    .line 564
    .line 565
    .line 566
    invoke-virtual {v6}, Landroid/view/View;->getMeasuredHeight()I

    .line 567
    .line 568
    .line 569
    move-result v1

    .line 570
    iput v1, v8, Lcom/apple/android/music/player/A$a;->M:I

    .line 571
    .line 572
    iget-object v1, v0, Lcom/apple/android/music/player/A;->y:Lcom/apple/android/music/player/fragment/K;

    .line 573
    .line 574
    if-eqz v1, :cond_14

    .line 575
    .line 576
    invoke-virtual/range {v17 .. v17}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getLineId()I

    .line 577
    .line 578
    .line 579
    move-result v2

    .line 580
    iget v4, v8, Lcom/apple/android/music/player/A$a;->M:I

    .line 581
    .line 582
    iget-object v1, v1, Lcom/apple/android/music/player/fragment/K;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 583
    .line 584
    iget-object v1, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->L0:Landroid/util/SparseIntArray;

    .line 585
    .line 586
    invoke-virtual {v1, v2, v4}, Landroid/util/SparseIntArray;->put(II)V

    .line 587
    .line 588
    .line 589
    goto :goto_9

    .line 590
    :cond_12
    :goto_8
    const/4 v3, 0x0

    .line 591
    goto :goto_9

    .line 592
    :cond_13
    move-object/from16 v18, v10

    .line 593
    .line 594
    goto :goto_8

    .line 595
    :cond_14
    :goto_9
    move v12, v3

    .line 596
    :goto_a
    sget-object v1, Lcom/apple/android/music/player/i1;->i:Ljava/lang/String;

    .line 597
    .line 598
    invoke-interface {v7, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 599
    .line 600
    .line 601
    move-result v2

    .line 602
    if-eqz v2, :cond_15

    .line 603
    .line 604
    invoke-interface {v9, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 605
    .line 606
    .line 607
    :goto_b
    const/4 v1, 0x0

    .line 608
    goto :goto_c

    .line 609
    :cond_15
    if-eqz v12, :cond_16

    .line 610
    .line 611
    move-object/from16 v2, v18

    .line 612
    .line 613
    invoke-interface {v9, v2}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 614
    .line 615
    .line 616
    invoke-interface {v9, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 617
    .line 618
    .line 619
    goto :goto_b

    .line 620
    :cond_16
    sget-object v1, Lcom/apple/android/music/player/O;->LYRICS:Lcom/apple/android/music/player/O;

    .line 621
    .line 622
    invoke-interface {v7, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 623
    .line 624
    .line 625
    move-result v2

    .line 626
    if-eqz v2, :cond_17

    .line 627
    .line 628
    invoke-interface {v9, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 629
    .line 630
    .line 631
    goto :goto_b

    .line 632
    :cond_17
    sget-object v1, Lcom/apple/android/music/player/O;->TRANSLITERATION:Lcom/apple/android/music/player/O;

    .line 633
    .line 634
    invoke-interface {v7, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 635
    .line 636
    .line 637
    move-result v2

    .line 638
    if-eqz v2, :cond_18

    .line 639
    .line 640
    invoke-interface {v9, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 641
    .line 642
    .line 643
    goto :goto_b

    .line 644
    :goto_c
    iput-object v1, v8, Lcom/apple/android/music/player/i1$b;->x:Ljava/lang/String;

    .line 645
    .line 646
    iput-object v1, v8, Lcom/apple/android/music/player/A$a;->A:Ljava/lang/String;

    .line 647
    .line 648
    move/from16 v6, p2

    .line 649
    .line 650
    invoke-virtual {v0, v8, v6}, Lcom/apple/android/music/player/A;->l(Landroidx/recyclerview/widget/RecyclerView$D;I)V

    .line 651
    .line 652
    .line 653
    :cond_18
    return-void
.end method

.method public final n(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$D;
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lcom/apple/android/music/player/A;->n:Landroid/view/LayoutInflater;

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    if-eq p2, v0, :cond_a

    .line 6
    .line 7
    const/4 v0, 0x3

    .line 8
    if-eq p2, v0, :cond_0

    .line 9
    .line 10
    sget-object p0, Landroidx/databinding/g;->b:Lq8/W2;

    .line 11
    .line 12
    const p2, 0x7f0d0414

    .line 13
    .line 14
    .line 15
    invoke-static {v1, p2, p1, v2, p0}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Lq8/m9;

    .line 20
    .line 21
    new-instance p1, Lcom/apple/android/music/player/A$a;

    .line 22
    .line 23
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p1, p0}, Lcom/apple/android/music/player/i1$b;-><init>(Landroidx/databinding/ViewDataBinding;)V

    .line 27
    .line 28
    .line 29
    return-object p1

    .line 30
    :cond_0
    sget-object p2, Landroidx/databinding/g;->b:Lq8/W2;

    .line 31
    .line 32
    const v0, 0x7f0d0415

    .line 33
    .line 34
    .line 35
    invoke-static {v1, v0, p1, v2, p2}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Lq8/o9;

    .line 40
    .line 41
    iget p2, p0, Lcom/apple/android/music/player/A;->C:F

    .line 42
    .line 43
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    invoke-virtual {p1, p2}, Lq8/o9;->o0(Ljava/lang/Float;)V

    .line 48
    .line 49
    .line 50
    iget p2, p0, Lcom/apple/android/music/player/A;->D:F

    .line 51
    .line 52
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    invoke-virtual {p1, p2}, Lq8/o9;->q0(Ljava/lang/Float;)V

    .line 57
    .line 58
    .line 59
    new-instance p2, Lcom/apple/android/music/player/A$a;

    .line 60
    .line 61
    invoke-direct {p2, p1}, Lcom/apple/android/music/player/i1$b;-><init>(Landroidx/databinding/ViewDataBinding;)V

    .line 62
    .line 63
    .line 64
    const v0, 0x7f0a0735

    .line 65
    .line 66
    .line 67
    iget-object v1, p1, Lq8/o9;->Z:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 68
    .line 69
    invoke-virtual {v1, v0, p2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    iget-object v0, p0, Lcom/apple/android/music/player/A;->z:Lcom/apple/android/music/collection/mediaapi/fragment/u;

    .line 73
    .line 74
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 75
    .line 76
    .line 77
    iget v0, p0, Lcom/apple/android/music/player/A;->S:I

    .line 78
    .line 79
    const/4 v3, 0x0

    .line 80
    if-gtz v0, :cond_7

    .line 81
    .line 82
    iget-object v0, p0, Lcom/apple/android/music/player/A;->y:Lcom/apple/android/music/player/fragment/K;

    .line 83
    .line 84
    if-eqz v0, :cond_1

    .line 85
    .line 86
    iget-object v0, v0, Lcom/apple/android/music/player/fragment/K;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 87
    .line 88
    iget-object v0, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 89
    .line 90
    iget-object v0, v0, Lq8/X4;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 91
    .line 92
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    goto :goto_0

    .line 101
    :cond_1
    move-object v0, v3

    .line 102
    :goto_0
    if-eqz v0, :cond_6

    .line 103
    .line 104
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    if-lez v4, :cond_6

    .line 109
    .line 110
    iget-object p1, p1, Lq8/o9;->Y:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 111
    .line 112
    move v4, v2

    .line 113
    :goto_1
    if-eqz p1, :cond_5

    .line 114
    .line 115
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    instance-of v6, v5, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 120
    .line 121
    if-eqz v6, :cond_2

    .line 122
    .line 123
    check-cast v5, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 124
    .line 125
    invoke-virtual {v5}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginStart()I

    .line 126
    .line 127
    .line 128
    move-result v5

    .line 129
    goto :goto_2

    .line 130
    :cond_2
    move v5, v2

    .line 131
    :goto_2
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 132
    .line 133
    .line 134
    move-result-object v6

    .line 135
    instance-of v7, v6, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 136
    .line 137
    if-eqz v7, :cond_3

    .line 138
    .line 139
    check-cast v6, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 140
    .line 141
    invoke-virtual {v6}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginEnd()I

    .line 142
    .line 143
    .line 144
    move-result v6

    .line 145
    goto :goto_3

    .line 146
    :cond_3
    move v6, v2

    .line 147
    :goto_3
    add-int/2addr v5, v6

    .line 148
    invoke-virtual {p1}, Landroid/view/View;->getPaddingStart()I

    .line 149
    .line 150
    .line 151
    move-result v6

    .line 152
    add-int/2addr v6, v5

    .line 153
    invoke-virtual {p1}, Landroid/view/View;->getPaddingEnd()I

    .line 154
    .line 155
    .line 156
    move-result v5

    .line 157
    add-int/2addr v5, v6

    .line 158
    add-int/2addr v4, v5

    .line 159
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    instance-of v5, p1, Landroid/view/View;

    .line 164
    .line 165
    if-eqz v5, :cond_4

    .line 166
    .line 167
    check-cast p1, Landroid/view/View;

    .line 168
    .line 169
    goto :goto_1

    .line 170
    :cond_4
    move-object p1, v3

    .line 171
    goto :goto_1

    .line 172
    :cond_5
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 173
    .line 174
    .line 175
    move-result p1

    .line 176
    sub-int/2addr p1, v4

    .line 177
    iput p1, p0, Lcom/apple/android/music/player/A;->S:I

    .line 178
    .line 179
    goto :goto_4

    .line 180
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 181
    .line 182
    new-instance p1, Ljava/lang/StringBuilder;

    .line 183
    .line 184
    const-string p2, "Unable to get the width ("

    .line 185
    .line 186
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    const-string p2, ") of the parent recyclerView. Something is very wrong."

    .line 193
    .line 194
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    throw p0

    .line 205
    :cond_7
    :goto_4
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    if-eqz p1, :cond_8

    .line 210
    .line 211
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/BagConfig;->getLyricsShareSignaturePrefix()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v3

    .line 215
    :cond_8
    if-eqz v3, :cond_9

    .line 216
    .line 217
    iget-object p1, p0, Lcom/apple/android/music/player/A;->m:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$t;

    .line 218
    .line 219
    invoke-virtual {v1, p1}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 220
    .line 221
    .line 222
    :cond_9
    new-instance p1, Lcom/apple/android/music/player/viewmodel/ConsumableEventObserver;

    .line 223
    .line 224
    new-instance v0, Lcom/apple/android/music/player/s;

    .line 225
    .line 226
    const/4 v1, 0x0

    .line 227
    invoke-direct {v0, p0, v1, p2}, Lcom/apple/android/music/player/s;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 228
    .line 229
    .line 230
    new-instance v1, Lcom/apple/android/music/common/fragment/h;

    .line 231
    .line 232
    const/4 v2, 0x1

    .line 233
    invoke-direct {v1, p0, v2, p2}, Lcom/apple/android/music/common/fragment/h;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    invoke-direct {p1, v0, v1}, Lcom/apple/android/music/player/viewmodel/ConsumableEventObserver;-><init>(Loi/l;Loi/l;)V

    .line 237
    .line 238
    .line 239
    iput-object p1, p2, Lcom/apple/android/music/player/A$a;->K:Lcom/apple/android/music/player/viewmodel/ConsumableEventObserver;

    .line 240
    .line 241
    new-instance p1, Lcom/apple/android/music/player/viewmodel/ConsumableEventObserver;

    .line 242
    .line 243
    new-instance v0, LO/X0;

    .line 244
    .line 245
    const/4 v1, 0x3

    .line 246
    invoke-direct {v0, p0, v1, p2}, LO/X0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 247
    .line 248
    .line 249
    new-instance v1, LU5/J;

    .line 250
    .line 251
    const/4 v2, 0x3

    .line 252
    invoke-direct {v1, p0, v2, p2}, LU5/J;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 253
    .line 254
    .line 255
    invoke-direct {p1, v0, v1}, Lcom/apple/android/music/player/viewmodel/ConsumableEventObserver;-><init>(Loi/l;Loi/l;)V

    .line 256
    .line 257
    .line 258
    iput-object p1, p2, Lcom/apple/android/music/player/A$a;->L:Lcom/apple/android/music/player/viewmodel/ConsumableEventObserver;

    .line 259
    .line 260
    return-object p2

    .line 261
    :cond_a
    sget-object p0, Landroidx/databinding/g;->b:Lq8/W2;

    .line 262
    .line 263
    const p2, 0x7f0d0418

    .line 264
    .line 265
    .line 266
    invoke-static {v1, p2, p1, v2, p0}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 267
    .line 268
    .line 269
    move-result-object p0

    .line 270
    check-cast p0, Lq8/u9;

    .line 271
    .line 272
    new-instance p1, Lcom/apple/android/music/player/A$a;

    .line 273
    .line 274
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 275
    .line 276
    .line 277
    invoke-direct {p1, p0}, Lcom/apple/android/music/player/i1$b;-><init>(Landroidx/databinding/ViewDataBinding;)V

    .line 278
    .line 279
    .line 280
    return-object p1
.end method

.method public final o(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1

    .line 1
    const-string v0, "recyclerView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/player/A;->w()V

    .line 7
    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    iput-object p1, p0, Lcom/apple/android/music/player/A;->N:Landroid/animation/ValueAnimator;

    .line 11
    .line 12
    return-void
.end method

.method public final o0(Landroid/content/res/Resources;I)F
    .locals 4

    .line 1
    iget v0, p0, Lcom/apple/android/music/player/A;->S:I

    .line 2
    .line 3
    if-lez v0, :cond_5

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/player/A;->d0:Landroid/util/SparseArray;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, p2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    check-cast p2, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$a;

    .line 14
    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    iget-object p2, p2, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$a;->b:Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p2, 0x0

    .line 21
    :goto_0
    sget-object v0, Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;->Person:Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    const/4 v2, 0x1

    .line 25
    if-eq p2, v0, :cond_1

    .line 26
    .line 27
    move v3, v2

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v3, v1

    .line 30
    :goto_1
    if-ne p2, v0, :cond_2

    .line 31
    .line 32
    iget p2, p0, Lcom/apple/android/music/player/A;->e0:I

    .line 33
    .line 34
    if-le p2, v2, :cond_2

    .line 35
    .line 36
    move v1, v2

    .line 37
    :cond_2
    iget p2, p0, Lcom/apple/android/music/player/A;->S:I

    .line 38
    .line 39
    int-to-float p2, p2

    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/player/A;->g0()Z

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    if-eqz p0, :cond_4

    .line 45
    .line 46
    if-nez v3, :cond_3

    .line 47
    .line 48
    if-eqz v1, :cond_4

    .line 49
    .line 50
    :cond_3
    sget-object p0, Lm2/g;->a:Ljava/lang/ThreadLocal;

    .line 51
    .line 52
    const p0, 0x7f070211

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getFloat(I)F

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    goto :goto_2

    .line 60
    :cond_4
    const/high16 p0, 0x3f800000    # 1.0f

    .line 61
    .line 62
    :goto_2
    mul-float/2addr p2, p0

    .line 63
    return p2

    .line 64
    :cond_5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 65
    .line 66
    const-string p1, "mKaraokeLineEffectiveWidth not yet initialized!"

    .line 67
    .line 68
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw p0
.end method

.method public final p0(I)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/A;->s:Ljava/util/TreeSet;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Ljava/util/TreeSet;->contains(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/player/A;->r:Ljava/util/TreeSet;

    .line 14
    .line 15
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p0, p1}, Ljava/util/TreeSet;->contains(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-nez p0, :cond_0

    .line 24
    .line 25
    const/4 p0, 0x1

    .line 26
    return p0

    .line 27
    :cond_0
    const/4 p0, 0x0

    .line 28
    return p0
.end method

.method public final s(Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 4

    .line 1
    check-cast p1, Lcom/apple/android/music/player/A$a;

    .line 2
    .line 3
    const-string v0, "holder"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p1, Lcom/apple/android/music/player/i1$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 9
    .line 10
    instance-of v1, v0, Lq8/m9;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/player/A;->w()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    instance-of v1, v0, Lq8/o9;

    .line 19
    .line 20
    if-eqz v1, :cond_9

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    iput-object v1, p1, Lcom/apple/android/music/player/i1$b;->v:Ljava/lang/String;

    .line 24
    .line 25
    iput-object v1, p1, Lcom/apple/android/music/player/A$a;->z:Ljava/lang/String;

    .line 26
    .line 27
    iput-object v1, p1, Lcom/apple/android/music/player/i1$b;->w:Ljava/lang/String;

    .line 28
    .line 29
    iput-object v1, p1, Lcom/apple/android/music/player/i1$b;->x:Ljava/lang/String;

    .line 30
    .line 31
    iput-object v1, p1, Lcom/apple/android/music/player/A$a;->A:Ljava/lang/String;

    .line 32
    .line 33
    iget-object v2, p1, Lcom/apple/android/music/player/A$a;->B:Landroid/animation/Animator;

    .line 34
    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 38
    .line 39
    .line 40
    iget-object v2, p1, Lcom/apple/android/music/player/A$a;->B:Landroid/animation/Animator;

    .line 41
    .line 42
    if-eqz v2, :cond_1

    .line 43
    .line 44
    invoke-virtual {v2}, Landroid/animation/Animator;->cancel()V

    .line 45
    .line 46
    .line 47
    :cond_1
    iget-object v2, p1, Lcom/apple/android/music/player/A$a;->C:Landroid/animation/Animator;

    .line 48
    .line 49
    if-eqz v2, :cond_2

    .line 50
    .line 51
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 52
    .line 53
    .line 54
    iget-object v2, p1, Lcom/apple/android/music/player/A$a;->C:Landroid/animation/Animator;

    .line 55
    .line 56
    if-eqz v2, :cond_2

    .line 57
    .line 58
    invoke-virtual {v2}, Landroid/animation/Animator;->cancel()V

    .line 59
    .line 60
    .line 61
    :cond_2
    const/4 v2, 0x0

    .line 62
    iput-boolean v2, p1, Lcom/apple/android/music/player/A$a;->D:Z

    .line 63
    .line 64
    iput-boolean v2, p1, Lcom/apple/android/music/player/A$a;->E:Z

    .line 65
    .line 66
    iput-object v1, p1, Lcom/apple/android/music/player/A$a;->F:Lcom/apple/android/music/player/x;

    .line 67
    .line 68
    iget-object v3, p1, Lcom/apple/android/music/player/A$a;->K:Lcom/apple/android/music/player/viewmodel/ConsumableEventObserver;

    .line 69
    .line 70
    iget-object p0, p0, Lcom/apple/android/music/player/A;->j:Landroidx/lifecycle/H;

    .line 71
    .line 72
    if-eqz v3, :cond_3

    .line 73
    .line 74
    invoke-virtual {p0, v3}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 75
    .line 76
    .line 77
    :cond_3
    iget-object v3, p1, Lcom/apple/android/music/player/A$a;->L:Lcom/apple/android/music/player/viewmodel/ConsumableEventObserver;

    .line 78
    .line 79
    if-eqz v3, :cond_4

    .line 80
    .line 81
    invoke-virtual {p0, v3}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 82
    .line 83
    .line 84
    :cond_4
    iget-object p0, p1, Lcom/apple/android/music/player/A$a;->G:Landroid/util/ArrayMap;

    .line 85
    .line 86
    if-eqz p0, :cond_5

    .line 87
    .line 88
    invoke-virtual {p0}, Landroid/util/ArrayMap;->clear()V

    .line 89
    .line 90
    .line 91
    :cond_5
    iput-object v1, p1, Lcom/apple/android/music/player/A$a;->G:Landroid/util/ArrayMap;

    .line 92
    .line 93
    iget-object p0, p1, Lcom/apple/android/music/player/A$a;->H:Landroid/util/ArrayMap;

    .line 94
    .line 95
    if-eqz p0, :cond_6

    .line 96
    .line 97
    invoke-virtual {p0}, Landroid/util/ArrayMap;->clear()V

    .line 98
    .line 99
    .line 100
    :cond_6
    iput-object v1, p1, Lcom/apple/android/music/player/A$a;->H:Landroid/util/ArrayMap;

    .line 101
    .line 102
    iget-object p0, p1, Lcom/apple/android/music/player/A$a;->I:Landroid/util/ArrayMap;

    .line 103
    .line 104
    if-eqz p0, :cond_7

    .line 105
    .line 106
    invoke-virtual {p0}, Landroid/util/ArrayMap;->clear()V

    .line 107
    .line 108
    .line 109
    :cond_7
    iput-object v1, p1, Lcom/apple/android/music/player/A$a;->I:Landroid/util/ArrayMap;

    .line 110
    .line 111
    iget-object p0, p1, Lcom/apple/android/music/player/A$a;->J:Landroid/util/ArrayMap;

    .line 112
    .line 113
    if-eqz p0, :cond_8

    .line 114
    .line 115
    invoke-virtual {p0}, Landroid/util/ArrayMap;->clear()V

    .line 116
    .line 117
    .line 118
    :cond_8
    iput-object v1, p1, Lcom/apple/android/music/player/A$a;->J:Landroid/util/ArrayMap;

    .line 119
    .line 120
    iput v2, p1, Lcom/apple/android/music/player/A$a;->M:I

    .line 121
    .line 122
    iput-object v1, p1, Lcom/apple/android/music/player/A$a;->N:Ljava/lang/Integer;

    .line 123
    .line 124
    move-object p0, v0

    .line 125
    check-cast p0, Lq8/o9;

    .line 126
    .line 127
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 128
    .line 129
    invoke-virtual {p0, p1}, Lq8/o9;->p0(Ljava/lang/Boolean;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 133
    .line 134
    .line 135
    move-result p0

    .line 136
    if-eqz p0, :cond_9

    .line 137
    .line 138
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 139
    .line 140
    .line 141
    :cond_9
    return-void
.end method

.method public final s0(Landroid/util/SparseArray;Ljava/lang/String;I)Lkotlin/Pair;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$a;",
            ">;",
            "Ljava/lang/String;",
            "I)",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    const/4 v3, 0x0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance p0, Lkotlin/Pair;

    .line 14
    .line 15
    invoke-direct {p0, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player/A;->o:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {v0, p2}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAgent(Ljava/lang/String;)Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentPtr;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentPtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative;->getType()Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    move-object v0, v3

    .line 47
    :goto_0
    const/4 v4, 0x6

    .line 48
    const/4 v5, 0x5

    .line 49
    if-lez p3, :cond_a

    .line 50
    .line 51
    sget-object v6, Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;->Group:Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;

    .line 52
    .line 53
    if-ne v0, v6, :cond_2

    .line 54
    .line 55
    new-instance p0, Lkotlin/Pair;

    .line 56
    .line 57
    invoke-direct {p0, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    return-object p0

    .line 61
    :cond_2
    add-int/lit8 v2, p3, -0x1

    .line 62
    .line 63
    invoke-virtual {p1, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    check-cast v6, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$a;

    .line 68
    .line 69
    if-eqz v6, :cond_9

    .line 70
    .line 71
    iget v7, v6, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$a;->c:I

    .line 72
    .line 73
    if-eq v7, v1, :cond_9

    .line 74
    .line 75
    iget-object p1, v6, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$a;->a:Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {p2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    if-eqz p1, :cond_3

    .line 82
    .line 83
    new-instance p0, Lkotlin/Pair;

    .line 84
    .line 85
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-direct {p0, p1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    return-object p0

    .line 93
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/player/A;->p:Lcom/apple/android/music/ttml/j;

    .line 94
    .line 95
    if-eqz p1, :cond_4

    .line 96
    .line 97
    invoke-virtual {p1, p3}, Lcom/apple/android/music/ttml/j;->a(I)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    if-eqz p1, :cond_4

    .line 102
    .line 103
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    if-eqz p1, :cond_4

    .line 108
    .line 109
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlLineText()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    goto :goto_1

    .line 114
    :cond_4
    move-object p1, v3

    .line 115
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/player/A;->p:Lcom/apple/android/music/ttml/j;

    .line 116
    .line 117
    if-eqz p0, :cond_5

    .line 118
    .line 119
    invoke-virtual {p0, v2}, Lcom/apple/android/music/ttml/j;->a(I)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    if-eqz p0, :cond_5

    .line 124
    .line 125
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    if-eqz p0, :cond_5

    .line 130
    .line 131
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlLineText()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v3

    .line 135
    :cond_5
    invoke-static {p1}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    .line 136
    .line 137
    .line 138
    move-result p0

    .line 139
    invoke-static {v3}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    .line 140
    .line 141
    .line 142
    move-result p1

    .line 143
    if-ne v7, v5, :cond_7

    .line 144
    .line 145
    if-ne p1, p0, :cond_6

    .line 146
    .line 147
    goto :goto_3

    .line 148
    :cond_6
    :goto_2
    move v4, v5

    .line 149
    goto :goto_3

    .line 150
    :cond_7
    if-ne p1, p0, :cond_8

    .line 151
    .line 152
    goto :goto_2

    .line 153
    :cond_8
    :goto_3
    new-instance p0, Lkotlin/Pair;

    .line 154
    .line 155
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    invoke-direct {p0, p1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    return-object p0

    .line 163
    :cond_9
    invoke-virtual {p0, p1, p2, v2}, Lcom/apple/android/music/player/A;->s0(Landroid/util/SparseArray;Ljava/lang/String;I)Lkotlin/Pair;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    return-object p0

    .line 168
    :cond_a
    if-nez v0, :cond_b

    .line 169
    .line 170
    const/4 p0, -0x1

    .line 171
    goto :goto_4

    .line 172
    :cond_b
    sget-object p0, Lcom/apple/android/music/player/A$b;->a:[I

    .line 173
    .line 174
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 175
    .line 176
    .line 177
    move-result p1

    .line 178
    aget p0, p0, p1

    .line 179
    .line 180
    :goto_4
    if-eq p0, v1, :cond_d

    .line 181
    .line 182
    const/4 p1, 0x2

    .line 183
    if-eq p0, p1, :cond_c

    .line 184
    .line 185
    goto :goto_5

    .line 186
    :cond_c
    move v1, v4

    .line 187
    goto :goto_5

    .line 188
    :cond_d
    move v1, v5

    .line 189
    :goto_5
    new-instance p0, Lkotlin/Pair;

    .line 190
    .line 191
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    invoke-direct {p0, p1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    return-object p0
.end method

.method public final t0(Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;ZZZI)V
    .locals 20

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-virtual {v0}, Lcom/google/android/flexbox/FlexboxLayout;->getFlexLines()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v3}, Lbi/o;->s(Ljava/util/List;)I

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    check-cast v3, Ljava/lang/Iterable;

    .line 18
    .line 19
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    const/4 v5, 0x0

    .line 24
    move v6, v5

    .line 25
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v7

    .line 29
    if-eqz v7, :cond_17

    .line 30
    .line 31
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v7

    .line 35
    add-int/lit8 v8, v6, 0x1

    .line 36
    .line 37
    if-ltz v6, :cond_16

    .line 38
    .line 39
    check-cast v7, LUd/c;

    .line 40
    .line 41
    if-eqz p4, :cond_0

    .line 42
    .line 43
    if-ne v6, v4, :cond_0

    .line 44
    .line 45
    invoke-virtual {v0, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    invoke-virtual {v0, v5}, Landroid/view/ViewGroup;->removeViewAt(I)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 53
    .line 54
    .line 55
    move-object/from16 v10, p0

    .line 56
    .line 57
    move/from16 v11, p3

    .line 58
    .line 59
    move/from16 v9, p5

    .line 60
    .line 61
    move/from16 v18, v2

    .line 62
    .line 63
    goto/16 :goto_d

    .line 64
    .line 65
    :cond_0
    sget-object v6, Landroidx/databinding/g;->b:Lq8/W2;

    .line 66
    .line 67
    move-object/from16 v10, p0

    .line 68
    .line 69
    iget-object v11, v10, Lcom/apple/android/music/player/A;->n:Landroid/view/LayoutInflater;

    .line 70
    .line 71
    const v12, 0x7f0d0419

    .line 72
    .line 73
    .line 74
    invoke-static {v11, v12, v0, v2, v6}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 75
    .line 76
    .line 77
    move-result-object v6

    .line 78
    check-cast v6, Lq8/w9;

    .line 79
    .line 80
    invoke-virtual {v6, v1}, Lq8/w9;->o0(Z)V

    .line 81
    .line 82
    .line 83
    move/from16 v11, p3

    .line 84
    .line 85
    invoke-virtual {v6, v11}, Lq8/w9;->p0(Z)V

    .line 86
    .line 87
    .line 88
    iget-object v12, v6, Lq8/w9;->Z:Landroid/widget/LinearLayout;

    .line 89
    .line 90
    iget-object v6, v6, Lq8/w9;->Y:Landroid/widget/LinearLayout;

    .line 91
    .line 92
    const/4 v13, 0x6

    .line 93
    const-string v14, "mixedRtlLtrPronunciation"

    .line 94
    .line 95
    const-string v15, "mixedRtlLtrLyrics"

    .line 96
    .line 97
    const/16 v16, 0x5

    .line 98
    .line 99
    const/16 v17, 0x3

    .line 100
    .line 101
    move/from16 v18, v2

    .line 102
    .line 103
    const-string v2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams"

    .line 104
    .line 105
    move/from16 v9, p5

    .line 106
    .line 107
    const/16 v19, 0x0

    .line 108
    .line 109
    if-ne v9, v13, :cond_5

    .line 110
    .line 111
    invoke-static {v6, v15}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 115
    .line 116
    .line 117
    move-result-object v13

    .line 118
    if-eqz v13, :cond_4

    .line 119
    .line 120
    check-cast v13, Landroid/widget/LinearLayout$LayoutParams;

    .line 121
    .line 122
    if-eqz v1, :cond_1

    .line 123
    .line 124
    move/from16 v15, v17

    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_1
    move/from16 v15, v16

    .line 128
    .line 129
    :goto_1
    iput v15, v13, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 130
    .line 131
    invoke-virtual {v6, v13}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 132
    .line 133
    .line 134
    invoke-static {v12, v14}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v12}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 138
    .line 139
    .line 140
    move-result-object v13

    .line 141
    if-eqz v13, :cond_3

    .line 142
    .line 143
    check-cast v13, Landroid/widget/LinearLayout$LayoutParams;

    .line 144
    .line 145
    if-eqz v1, :cond_2

    .line 146
    .line 147
    move/from16 v2, v17

    .line 148
    .line 149
    goto :goto_2

    .line 150
    :cond_2
    move/from16 v2, v16

    .line 151
    .line 152
    :goto_2
    iput v2, v13, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 153
    .line 154
    invoke-virtual {v12, v13}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 155
    .line 156
    .line 157
    goto :goto_5

    .line 158
    :cond_3
    new-instance v0, Ljava/lang/NullPointerException;

    .line 159
    .line 160
    invoke-direct {v0, v2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    throw v0

    .line 164
    :cond_4
    new-instance v0, Ljava/lang/NullPointerException;

    .line 165
    .line 166
    invoke-direct {v0, v2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    throw v0

    .line 170
    :cond_5
    invoke-static {v6, v15}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 174
    .line 175
    .line 176
    move-result-object v13

    .line 177
    if-eqz v13, :cond_15

    .line 178
    .line 179
    check-cast v13, Landroid/widget/LinearLayout$LayoutParams;

    .line 180
    .line 181
    if-eqz v1, :cond_6

    .line 182
    .line 183
    move/from16 v15, v16

    .line 184
    .line 185
    goto :goto_3

    .line 186
    :cond_6
    move/from16 v15, v17

    .line 187
    .line 188
    :goto_3
    iput v15, v13, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 189
    .line 190
    invoke-virtual {v6, v13}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 191
    .line 192
    .line 193
    invoke-static {v12, v14}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v12}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 197
    .line 198
    .line 199
    move-result-object v13

    .line 200
    if-eqz v13, :cond_14

    .line 201
    .line 202
    check-cast v13, Landroid/widget/LinearLayout$LayoutParams;

    .line 203
    .line 204
    if-eqz v1, :cond_7

    .line 205
    .line 206
    move/from16 v2, v16

    .line 207
    .line 208
    goto :goto_4

    .line 209
    :cond_7
    move/from16 v2, v17

    .line 210
    .line 211
    :goto_4
    iput v2, v13, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 212
    .line 213
    invoke-virtual {v12, v13}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 214
    .line 215
    .line 216
    :goto_5
    new-instance v2, Ljava/util/ArrayList;

    .line 217
    .line 218
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 219
    .line 220
    .line 221
    iget v13, v7, LUd/c;->h:I

    .line 222
    .line 223
    move v14, v5

    .line 224
    :goto_6
    if-ge v14, v13, :cond_8

    .line 225
    .line 226
    invoke-virtual {v0, v14}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 227
    .line 228
    .line 229
    move-result-object v15

    .line 230
    const-string v5, "getChildAt(...)"

    .line 231
    .line 232
    invoke-static {v15, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {v2, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    add-int/lit8 v14, v14, 0x1

    .line 239
    .line 240
    const/4 v5, 0x0

    .line 241
    goto :goto_6

    .line 242
    :cond_8
    iget v5, v7, LUd/c;->h:I

    .line 243
    .line 244
    const/4 v7, 0x0

    .line 245
    invoke-virtual {v0, v7, v5}, Landroid/view/ViewGroup;->removeViews(II)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 249
    .line 250
    .line 251
    move-result-object v2

    .line 252
    :cond_9
    :goto_7
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 253
    .line 254
    .line 255
    move-result v5

    .line 256
    if-eqz v5, :cond_13

    .line 257
    .line 258
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    move-result-object v5

    .line 262
    const-string v7, "next(...)"

    .line 263
    .line 264
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 265
    .line 266
    .line 267
    check-cast v5, Landroid/view/View;

    .line 268
    .line 269
    invoke-static {v5}, Landroidx/databinding/ViewDataBinding;->o(Landroid/view/View;)Landroidx/databinding/ViewDataBinding;

    .line 270
    .line 271
    .line 272
    move-result-object v7

    .line 273
    instance-of v13, v7, Lq8/y9;

    .line 274
    .line 275
    if-eqz v13, :cond_a

    .line 276
    .line 277
    check-cast v7, Lq8/y9;

    .line 278
    .line 279
    goto :goto_8

    .line 280
    :cond_a
    move-object/from16 v7, v19

    .line 281
    .line 282
    :goto_8
    if-eqz v7, :cond_12

    .line 283
    .line 284
    const-string v5, "lyricsPronunciationVerticalContainer"

    .line 285
    .line 286
    iget-object v7, v7, Lq8/y9;->X:Landroid/widget/LinearLayout;

    .line 287
    .line 288
    invoke-static {v7, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 289
    .line 290
    .line 291
    new-instance v5, Lx2/H;

    .line 292
    .line 293
    invoke-direct {v5, v7}, Lx2/H;-><init>(Landroid/widget/LinearLayout;)V

    .line 294
    .line 295
    .line 296
    invoke-static {v5}, LFj/t;->E(LFj/i;)Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v5

    .line 300
    check-cast v5, Landroid/view/View;

    .line 301
    .line 302
    invoke-virtual {v7}, Landroid/view/ViewGroup;->getChildCount()I

    .line 303
    .line 304
    .line 305
    move-result v13

    .line 306
    if-lez v13, :cond_b

    .line 307
    .line 308
    move/from16 v13, v18

    .line 309
    .line 310
    goto :goto_9

    .line 311
    :cond_b
    const/4 v13, 0x0

    .line 312
    :goto_9
    if-nez v13, :cond_c

    .line 313
    .line 314
    move-object/from16 v15, v19

    .line 315
    .line 316
    goto :goto_c

    .line 317
    :cond_c
    const/4 v13, 0x0

    .line 318
    add-int/lit8 v14, v13, 0x1

    .line 319
    .line 320
    invoke-virtual {v7, v13}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 321
    .line 322
    .line 323
    move-result-object v15

    .line 324
    if-eqz v15, :cond_11

    .line 325
    .line 326
    :goto_a
    invoke-virtual {v7}, Landroid/view/ViewGroup;->getChildCount()I

    .line 327
    .line 328
    .line 329
    move-result v13

    .line 330
    if-ge v14, v13, :cond_d

    .line 331
    .line 332
    move/from16 v13, v18

    .line 333
    .line 334
    goto :goto_b

    .line 335
    :cond_d
    const/4 v13, 0x0

    .line 336
    :goto_b
    if-eqz v13, :cond_f

    .line 337
    .line 338
    add-int/lit8 v13, v14, 0x1

    .line 339
    .line 340
    invoke-virtual {v7, v14}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 341
    .line 342
    .line 343
    move-result-object v15

    .line 344
    if-eqz v15, :cond_e

    .line 345
    .line 346
    move v14, v13

    .line 347
    goto :goto_a

    .line 348
    :cond_e
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 349
    .line 350
    invoke-direct {v0}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    .line 351
    .line 352
    .line 353
    throw v0

    .line 354
    :cond_f
    :goto_c
    invoke-virtual {v7}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 355
    .line 356
    .line 357
    if-eqz v5, :cond_10

    .line 358
    .line 359
    invoke-virtual {v6, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 360
    .line 361
    .line 362
    :cond_10
    if-eqz v15, :cond_9

    .line 363
    .line 364
    if-eq v15, v5, :cond_9

    .line 365
    .line 366
    invoke-virtual {v12, v15}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 367
    .line 368
    .line 369
    goto :goto_7

    .line 370
    :cond_11
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 371
    .line 372
    invoke-direct {v0}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    .line 373
    .line 374
    .line 375
    throw v0

    .line 376
    :cond_12
    invoke-virtual {v6, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 377
    .line 378
    .line 379
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 380
    .line 381
    goto/16 :goto_7

    .line 382
    .line 383
    :cond_13
    :goto_d
    move v6, v8

    .line 384
    move/from16 v2, v18

    .line 385
    .line 386
    const/4 v5, 0x0

    .line 387
    goto/16 :goto_0

    .line 388
    .line 389
    :cond_14
    new-instance v0, Ljava/lang/NullPointerException;

    .line 390
    .line 391
    invoke-direct {v0, v2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 392
    .line 393
    .line 394
    throw v0

    .line 395
    :cond_15
    new-instance v0, Ljava/lang/NullPointerException;

    .line 396
    .line 397
    invoke-direct {v0, v2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 398
    .line 399
    .line 400
    throw v0

    .line 401
    :cond_16
    const/16 v19, 0x0

    .line 402
    .line 403
    invoke-static {}, Lbi/o;->z()V

    .line 404
    .line 405
    .line 406
    throw v19

    .line 407
    :cond_17
    return-void
.end method

.method public final u0(Lcom/apple/android/music/player/A$a;I)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    iput-object v3, v1, Lcom/apple/android/music/player/A$a;->N:Ljava/lang/Integer;

    .line 9
    .line 10
    iget-object v4, v1, Lcom/apple/android/music/player/A$a;->G:Landroid/util/ArrayMap;

    .line 11
    .line 12
    iget-object v5, v1, Lcom/apple/android/music/player/A$a;->H:Landroid/util/ArrayMap;

    .line 13
    .line 14
    filled-new-array {v4, v5}, [Landroid/util/ArrayMap;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    const/4 v5, 0x0

    .line 19
    move v6, v5

    .line 20
    :goto_0
    const/4 v7, 0x2

    .line 21
    if-ge v6, v7, :cond_11

    .line 22
    .line 23
    aget-object v7, v4, v6

    .line 24
    .line 25
    if-eqz v7, :cond_10

    .line 26
    .line 27
    invoke-virtual {v7}, Landroid/util/ArrayMap;->isEmpty()Z

    .line 28
    .line 29
    .line 30
    move-result v8

    .line 31
    if-eqz v8, :cond_0

    .line 32
    .line 33
    goto/16 :goto_f

    .line 34
    .line 35
    :cond_0
    iget-object v8, v1, Lcom/apple/android/music/player/A$a;->H:Landroid/util/ArrayMap;

    .line 36
    .line 37
    const/4 v9, 0x1

    .line 38
    if-ne v7, v8, :cond_1

    .line 39
    .line 40
    move v8, v9

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    move v8, v5

    .line 43
    :goto_1
    const-string v10, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsLineKaraokeBinding"

    .line 44
    .line 45
    iget-object v11, v1, Lcom/apple/android/music/player/i1$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 46
    .line 47
    if-nez v8, :cond_2

    .line 48
    .line 49
    invoke-static {v11, v10}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    check-cast v11, Lq8/o9;

    .line 53
    .line 54
    iget-object v10, v11, Lq8/o9;->Y:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_2
    invoke-static {v11, v10}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    check-cast v11, Lq8/o9;

    .line 61
    .line 62
    iget-object v10, v11, Lq8/o9;->X:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 63
    .line 64
    :goto_2
    invoke-static {v10}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    if-nez v8, :cond_3

    .line 68
    .line 69
    iget-object v11, v0, Lcom/apple/android/music/player/A;->P:[I

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_3
    iget-object v11, v0, Lcom/apple/android/music/player/A;->Y:[I

    .line 73
    .line 74
    :goto_3
    if-nez v8, :cond_4

    .line 75
    .line 76
    iget-object v12, v1, Lcom/apple/android/music/player/i1$b;->v:Ljava/lang/String;

    .line 77
    .line 78
    goto :goto_4

    .line 79
    :cond_4
    iget-object v12, v1, Lcom/apple/android/music/player/A$a;->z:Ljava/lang/String;

    .line 80
    .line 81
    :goto_4
    invoke-static {v12}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    .line 82
    .line 83
    .line 84
    move-result v13

    .line 85
    if-nez v8, :cond_5

    .line 86
    .line 87
    iget-object v14, v0, Lcom/apple/android/music/player/A;->w:Landroid/util/SparseArray;

    .line 88
    .line 89
    invoke-virtual {v14, v2}, Landroid/util/SparseArray;->remove(I)V

    .line 90
    .line 91
    .line 92
    goto :goto_5

    .line 93
    :cond_5
    iget-object v14, v0, Lcom/apple/android/music/player/A;->x:Landroid/util/SparseArray;

    .line 94
    .line 95
    invoke-virtual {v14, v2}, Landroid/util/SparseArray;->remove(I)V

    .line 96
    .line 97
    .line 98
    :goto_5
    invoke-virtual {v7}, Landroid/util/ArrayMap;->values()Ljava/util/Collection;

    .line 99
    .line 100
    .line 101
    move-result-object v7

    .line 102
    invoke-interface {v7}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 103
    .line 104
    .line 105
    move-result-object v7

    .line 106
    :goto_6
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 107
    .line 108
    .line 109
    move-result v14

    .line 110
    if-eqz v14, :cond_b

    .line 111
    .line 112
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v14

    .line 116
    check-cast v14, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 117
    .line 118
    iput-boolean v9, v14, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->q:Z

    .line 119
    .line 120
    iget-object v15, v14, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->p:LF/b;

    .line 121
    .line 122
    invoke-virtual {v15}, LF/b;->isEmpty()Z

    .line 123
    .line 124
    .line 125
    move-result v16

    .line 126
    if-nez v16, :cond_7

    .line 127
    .line 128
    iget v3, v15, LF/b;->c:I

    .line 129
    .line 130
    add-int/lit8 v3, v3, -0x1

    .line 131
    .line 132
    if-ltz v3, :cond_7

    .line 133
    .line 134
    :goto_7
    add-int/lit8 v17, v3, -0x1

    .line 135
    .line 136
    invoke-virtual {v15, v3}, LF/b;->d(I)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    check-cast v3, Landroid/animation/Animator;

    .line 141
    .line 142
    invoke-virtual {v3}, Landroid/animation/Animator;->end()V

    .line 143
    .line 144
    .line 145
    if-gez v17, :cond_6

    .line 146
    .line 147
    goto :goto_8

    .line 148
    :cond_6
    move/from16 v3, v17

    .line 149
    .line 150
    goto :goto_7

    .line 151
    :cond_7
    :goto_8
    iput-boolean v5, v14, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->q:Z

    .line 152
    .line 153
    iget-object v3, v14, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->o:Landroid/animation/Animator;

    .line 154
    .line 155
    if-eqz v3, :cond_8

    .line 156
    .line 157
    invoke-virtual {v3}, Landroid/animation/Animator;->cancel()V

    .line 158
    .line 159
    .line 160
    :cond_8
    invoke-static {v14, v8}, Lcom/apple/android/music/player/A;->i0(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Z)Ljava/util/List;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 165
    .line 166
    .line 167
    move-result-object v3

    .line 168
    :goto_9
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 169
    .line 170
    .line 171
    move-result v14

    .line 172
    if-eqz v14, :cond_a

    .line 173
    .line 174
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v14

    .line 178
    check-cast v14, Landroidx/databinding/ViewDataBinding;

    .line 179
    .line 180
    instance-of v15, v14, Lq8/G9;

    .line 181
    .line 182
    const/4 v5, 0x0

    .line 183
    if-eqz v15, :cond_9

    .line 184
    .line 185
    check-cast v14, Lq8/G9;

    .line 186
    .line 187
    iget-object v14, v14, Lq8/G9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 188
    .line 189
    invoke-virtual {v14, v5}, Landroid/view/View;->setTranslationX(F)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v14, v5}, Landroid/view/View;->setTranslationY(F)V

    .line 193
    .line 194
    .line 195
    :goto_a
    const/4 v5, 0x0

    .line 196
    goto :goto_9

    .line 197
    :cond_9
    const-string v15, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordKaraokeBgBinding"

    .line 198
    .line 199
    invoke-static {v14, v15}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    check-cast v14, Lq8/E9;

    .line 203
    .line 204
    iget-object v14, v14, Lq8/E9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 205
    .line 206
    invoke-virtual {v14, v5}, Landroid/view/View;->setTranslationX(F)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v14, v5}, Landroid/view/View;->setTranslationY(F)V

    .line 210
    .line 211
    .line 212
    goto :goto_a

    .line 213
    :cond_a
    const/4 v3, 0x0

    .line 214
    goto :goto_6

    .line 215
    :cond_b
    new-instance v3, Lcom/apple/android/music/player/o;

    .line 216
    .line 217
    const/4 v5, 0x0

    .line 218
    invoke-direct {v3, v11, v5}, Lcom/apple/android/music/player/o;-><init>(Ljava/lang/Object;I)V

    .line 219
    .line 220
    .line 221
    sget-object v5, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;->TOP:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;

    .line 222
    .line 223
    invoke-virtual {v10, v5}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->x(Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;)Ljava/util/List;

    .line 224
    .line 225
    .line 226
    move-result-object v5

    .line 227
    invoke-static {v13}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 228
    .line 229
    .line 230
    move-result-object v7

    .line 231
    invoke-virtual {v3, v5, v7}, Lcom/apple/android/music/player/o;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    if-nez v8, :cond_c

    .line 235
    .line 236
    iget-object v5, v1, Lcom/apple/android/music/player/i1$b;->x:Ljava/lang/String;

    .line 237
    .line 238
    goto :goto_b

    .line 239
    :cond_c
    iget-object v5, v1, Lcom/apple/android/music/player/A$a;->A:Ljava/lang/String;

    .line 240
    .line 241
    :goto_b
    iget-boolean v7, v0, Lcom/apple/android/music/player/i1;->e:Z

    .line 242
    .line 243
    if-eqz v7, :cond_f

    .line 244
    .line 245
    if-eqz v5, :cond_f

    .line 246
    .line 247
    invoke-static {v5}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 248
    .line 249
    .line 250
    move-result v7

    .line 251
    if-eqz v7, :cond_d

    .line 252
    .line 253
    goto :goto_d

    .line 254
    :cond_d
    const-string v7, "toLowerCase(...)"

    .line 255
    .line 256
    if-eqz v12, :cond_e

    .line 257
    .line 258
    sget-object v8, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 259
    .line 260
    invoke-virtual {v12, v8}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v8

    .line 264
    invoke-static {v8, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 265
    .line 266
    .line 267
    goto :goto_c

    .line 268
    :cond_e
    const/4 v8, 0x0

    .line 269
    :goto_c
    sget-object v11, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 270
    .line 271
    invoke-virtual {v5, v11}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v11

    .line 275
    invoke-static {v11, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 276
    .line 277
    .line 278
    invoke-static {v8, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    move-result v7

    .line 282
    if-nez v7, :cond_f

    .line 283
    .line 284
    goto :goto_e

    .line 285
    :cond_f
    :goto_d
    const/4 v9, 0x0

    .line 286
    :goto_e
    invoke-static {v5}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    .line 287
    .line 288
    .line 289
    move-result v5

    .line 290
    if-eqz v9, :cond_10

    .line 291
    .line 292
    sget-object v7, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;->BOTTOM:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;

    .line 293
    .line 294
    invoke-virtual {v10, v7}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->x(Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;)Ljava/util/List;

    .line 295
    .line 296
    .line 297
    move-result-object v7

    .line 298
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 299
    .line 300
    .line 301
    move-result-object v5

    .line 302
    invoke-virtual {v3, v7, v5}, Lcom/apple/android/music/player/o;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    :cond_10
    :goto_f
    add-int/lit8 v6, v6, 0x1

    .line 306
    .line 307
    const/4 v3, 0x0

    .line 308
    const/4 v5, 0x0

    .line 309
    goto/16 :goto_0

    .line 310
    .line 311
    :cond_11
    return-void
.end method

.method public final v0(Ljava/lang/String;ZLandroid/view/ViewGroup;ILoi/l;Loi/p;)Ljava/util/ArrayList;
    .locals 20

    .line 1
    move-object/from16 v0, p3

    .line 2
    .line 3
    move/from16 v1, p4

    .line 4
    .line 5
    move-object/from16 v2, p5

    .line 6
    .line 7
    move-object/from16 v3, p6

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    new-instance v5, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    new-instance v6, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    .line 21
    .line 22
    .line 23
    move-result v7

    .line 24
    const/4 v9, 0x0

    .line 25
    const/4 v10, 0x0

    .line 26
    :goto_0
    const-string v11, "toString(...)"

    .line 27
    .line 28
    move-object/from16 v12, p0

    .line 29
    .line 30
    iget-object v13, v12, Lcom/apple/android/music/player/A;->n:Landroid/view/LayoutInflater;

    .line 31
    .line 32
    if-ge v9, v7, :cond_4

    .line 33
    .line 34
    move-object/from16 v14, p1

    .line 35
    .line 36
    invoke-virtual {v14, v9}, Ljava/lang/String;->charAt(I)C

    .line 37
    .line 38
    .line 39
    move-result v15

    .line 40
    invoke-static {v15}, LGj/a;->q(C)Z

    .line 41
    .line 42
    .line 43
    move-result v16

    .line 44
    if-nez v16, :cond_0

    .line 45
    .line 46
    invoke-static {v15}, Ljava/lang/Character;->isLetterOrDigit(C)Z

    .line 47
    .line 48
    .line 49
    move-result v16

    .line 50
    if-nez v16, :cond_1

    .line 51
    .line 52
    :cond_0
    move/from16 v17, v4

    .line 53
    .line 54
    move/from16 v19, v7

    .line 55
    .line 56
    const/4 v4, 0x0

    .line 57
    goto :goto_1

    .line 58
    :cond_1
    if-eqz v10, :cond_3

    .line 59
    .line 60
    sget-object v8, Landroidx/databinding/g;->b:Lq8/W2;

    .line 61
    .line 62
    invoke-static {v13, v1, v0, v4, v8}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 63
    .line 64
    .line 65
    move-result-object v8

    .line 66
    invoke-virtual {v8}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 67
    .line 68
    .line 69
    if-eqz p2, :cond_2

    .line 70
    .line 71
    invoke-interface {v2, v8}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v13

    .line 75
    check-cast v13, Lcom/apple/android/music/common/views/CustomTextView;

    .line 76
    .line 77
    invoke-virtual {v13, v4}, Lcom/apple/android/music/common/views/CustomTextView;->setSmoothScalingPaintFlags(Z)V

    .line 78
    .line 79
    .line 80
    :cond_2
    invoke-interface {v2, v8}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v13

    .line 84
    check-cast v13, Lcom/apple/android/music/common/views/CustomTextView;

    .line 85
    .line 86
    move/from16 v17, v4

    .line 87
    .line 88
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    invoke-interface {v2, v8}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v18

    .line 96
    check-cast v18, Landroid/widget/TextView;

    .line 97
    .line 98
    move/from16 v19, v7

    .line 99
    .line 100
    invoke-static/range {v18 .. v18}, LB2/f;->a(Landroid/widget/TextView;)Lv2/b$a;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    invoke-static {v4, v7}, Lv2/b;->a(Ljava/lang/CharSequence;Lv2/b$a;)Lv2/b$b;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    invoke-virtual {v13, v4}, Lq/A;->setTextFuture(Ljava/util/concurrent/Future;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    invoke-static {v4, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    invoke-interface {v3, v8, v4}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    const/4 v4, 0x0

    .line 125
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v6, v15}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_3
    move/from16 v17, v4

    .line 133
    .line 134
    move/from16 v19, v7

    .line 135
    .line 136
    const/4 v4, 0x0

    .line 137
    invoke-virtual {v6, v15}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    sget-object v7, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 141
    .line 142
    move/from16 v10, v17

    .line 143
    .line 144
    goto :goto_2

    .line 145
    :goto_1
    invoke-virtual {v6, v15}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    :goto_2
    add-int/lit8 v9, v9, 0x1

    .line 149
    .line 150
    move/from16 v4, v17

    .line 151
    .line 152
    move/from16 v7, v19

    .line 153
    .line 154
    goto/16 :goto_0

    .line 155
    .line 156
    :cond_4
    move/from16 v17, v4

    .line 157
    .line 158
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->length()I

    .line 159
    .line 160
    .line 161
    move-result v4

    .line 162
    if-lez v4, :cond_6

    .line 163
    .line 164
    sget-object v4, Landroidx/databinding/g;->b:Lq8/W2;

    .line 165
    .line 166
    move/from16 v7, v17

    .line 167
    .line 168
    invoke-static {v13, v1, v0, v7, v4}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 173
    .line 174
    .line 175
    if-eqz p2, :cond_5

    .line 176
    .line 177
    invoke-interface {v2, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    check-cast v1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 182
    .line 183
    invoke-virtual {v1, v7}, Lcom/apple/android/music/common/views/CustomTextView;->setSmoothScalingPaintFlags(Z)V

    .line 184
    .line 185
    .line 186
    :cond_5
    invoke-interface {v2, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    check-cast v1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 191
    .line 192
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v4

    .line 196
    invoke-interface {v2, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    check-cast v2, Landroid/widget/TextView;

    .line 201
    .line 202
    invoke-static {v2}, LB2/f;->a(Landroid/widget/TextView;)Lv2/b$a;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    invoke-static {v4, v2}, Lv2/b;->a(Ljava/lang/CharSequence;Lv2/b$a;)Lv2/b$b;

    .line 207
    .line 208
    .line 209
    move-result-object v2

    .line 210
    invoke-virtual {v1, v2}, Lq/A;->setTextFuture(Ljava/util/concurrent/Future;)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v1

    .line 220
    invoke-static {v1, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    invoke-interface {v3, v0, v1}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    :cond_6
    return-object v5
.end method

.method public final w()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/A;->L:Landroid/animation/AnimatorSet;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->cancel()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/player/A;->L:Landroid/animation/AnimatorSet;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/apple/android/music/player/A;->M:Landroid/animation/ValueAnimator;

    .line 12
    .line 13
    return-void
.end method

.method public final x()Ljava/util/TreeSet;
    .locals 1

    .line 1
    new-instance v0, Ljava/util/TreeSet;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/A;->r:Ljava/util/TreeSet;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Ljava/util/TreeSet;-><init>(Ljava/util/SortedSet;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final y()Lcom/apple/android/music/ttml/j;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/A;->p:Lcom/apple/android/music/ttml/j;

    .line 2
    .line 3
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final z()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/A;->o:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 2
    .line 3
    return-object p0
.end method
