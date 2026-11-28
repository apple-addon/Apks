.class public final Landroidx/compose/ui/platform/b;
.super Lx2/a;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnAttachStateChangeListener;
.implements Landroid/view/accessibility/AccessibilityManager$AccessibilityStateChangeListener;
.implements Landroid/view/accessibility/AccessibilityManager$TouchExplorationStateChangeListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/platform/b$a;,
        Landroidx/compose/ui/platform/b$b;,
        Landroidx/compose/ui/platform/b$c;,
        Landroidx/compose/ui/platform/b$d;
    }
.end annotation


# static fields
.field public static final q0:LF/A;


# instance fields
.field public H:Ly2/j;

.field public L:Ly2/j;

.field public M:Z

.field public final Q:LF/B;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/B<",
            "Lw1/n;",
            ">;"
        }
    .end annotation
.end field

.field public final T:LF/B;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/B<",
            "Lw1/n;",
            ">;"
        }
    .end annotation
.end field

.field public final U:LF/c0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/c0<",
            "LF/c0<",
            "Ljava/lang/CharSequence;",
            ">;>;"
        }
    .end annotation
.end field

.field public final V:LF/c0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/c0<",
            "LF/G<",
            "Ljava/lang/CharSequence;",
            ">;>;"
        }
    .end annotation
.end field

.field public W:I

.field public X:Ljava/lang/Integer;

.field public final Y:LF/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/b<",
            "Lo1/E;",
            ">;"
        }
    .end annotation
.end field

.field public final Z:LPj/c;

.field public a0:Z

.field public b0:Landroidx/compose/ui/platform/b$d;

.field public c0:LF/B;

.field public final d:Landroidx/compose/ui/platform/a;

.field public final d0:LF/C;

.field public e:I

.field public final e0:LF/z;

.field public final f:Landroidx/compose/ui/platform/b$g;

.field public final f0:LF/z;

.field public final g:Landroid/view/accessibility/AccessibilityManager;

.field public final g0:Ljava/lang/String;

.field public h:J

.field public final h0:Ljava/lang/String;

.field public final i0:LH1/p;

.field public j:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+",
            "Landroid/accessibilityservice/AccessibilityServiceInfo;",
            ">;"
        }
    .end annotation
.end field

.field public final j0:LF/B;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/B<",
            "Lp1/X0;",
            ">;"
        }
    .end annotation
.end field

.field public final k:Landroid/os/Handler;

.field public k0:Lp1/X0;

.field public final l:Landroidx/compose/ui/platform/b$c;

.field public l0:Z

.field public final m0:LF/z;

.field public final n0:LU1/r;

.field public final o0:Ljava/util/ArrayList;

.field public final p0:Landroidx/compose/ui/platform/b$h;

.field public x:I

.field public y:I


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    new-array v1, v0, [I

    .line 4
    .line 5
    fill-array-data v1, :array_0

    .line 6
    .line 7
    .line 8
    sget-object v2, LF/j;->a:LF/A;

    .line 9
    .line 10
    new-instance v2, LF/A;

    .line 11
    .line 12
    invoke-direct {v2, v0}, LF/A;-><init>(I)V

    .line 13
    .line 14
    .line 15
    iget v3, v2, LF/i;->b:I

    .line 16
    .line 17
    if-ltz v3, :cond_1

    .line 18
    .line 19
    add-int/lit8 v4, v3, 0x20

    .line 20
    .line 21
    invoke-virtual {v2, v4}, LF/A;->f(I)V

    .line 22
    .line 23
    .line 24
    iget-object v5, v2, LF/i;->a:[I

    .line 25
    .line 26
    iget v6, v2, LF/i;->b:I

    .line 27
    .line 28
    if-eq v3, v6, :cond_0

    .line 29
    .line 30
    invoke-static {v4, v3, v6, v5, v5}, Lla/f0;->f(III[I[I)V

    .line 31
    .line 32
    .line 33
    :cond_0
    const/16 v4, 0xc

    .line 34
    .line 35
    const/4 v6, 0x0

    .line 36
    invoke-static {v3, v6, v4, v1, v5}, Lla/f0;->k(III[I[I)V

    .line 37
    .line 38
    .line 39
    iget v1, v2, LF/i;->b:I

    .line 40
    .line 41
    add-int/2addr v1, v0

    .line 42
    iput v1, v2, LF/i;->b:I

    .line 43
    .line 44
    sput-object v2, Landroidx/compose/ui/platform/b;->q0:LF/A;

    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    const-string v0, ""

    .line 48
    .line 49
    invoke-static {v0}, LE/a;->m(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    const/4 v0, 0x0

    .line 53
    throw v0

    .line 54
    nop

    .line 55
    :array_0
    .array-data 4
        0x7f0a002b
        0x7f0a002c
        0x7f0a0037
        0x7f0a0042
        0x7f0a0045
        0x7f0a0046
        0x7f0a0047
        0x7f0a0048
        0x7f0a0049
        0x7f0a004a
        0x7f0a002d
        0x7f0a002e
        0x7f0a002f
        0x7f0a0030
        0x7f0a0031
        0x7f0a0032
        0x7f0a0033
        0x7f0a0034
        0x7f0a0035
        0x7f0a0036
        0x7f0a0038
        0x7f0a0039
        0x7f0a003a
        0x7f0a003b
        0x7f0a003c
        0x7f0a003d
        0x7f0a003e
        0x7f0a003f
        0x7f0a0040
        0x7f0a0041
        0x7f0a0043
        0x7f0a0044
    .end array-data
.end method

.method public constructor <init>(Landroidx/compose/ui/platform/a;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Lx2/a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/compose/ui/platform/b;->d:Landroidx/compose/ui/platform/a;

    .line 5
    .line 6
    const/high16 v0, -0x80000000

    .line 7
    .line 8
    iput v0, p0, Landroidx/compose/ui/platform/b;->e:I

    .line 9
    .line 10
    new-instance v1, Landroidx/compose/ui/platform/b$g;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Landroidx/compose/ui/platform/b$g;-><init>(Landroidx/compose/ui/platform/b;)V

    .line 13
    .line 14
    .line 15
    iput-object v1, p0, Landroidx/compose/ui/platform/b;->f:Landroidx/compose/ui/platform/b$g;

    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const-string v2, "accessibility"

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const-string v2, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager"

    .line 28
    .line 29
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    check-cast v1, Landroid/view/accessibility/AccessibilityManager;

    .line 33
    .line 34
    iput-object v1, p0, Landroidx/compose/ui/platform/b;->g:Landroid/view/accessibility/AccessibilityManager;

    .line 35
    .line 36
    const-wide/16 v1, 0x64

    .line 37
    .line 38
    iput-wide v1, p0, Landroidx/compose/ui/platform/b;->h:J

    .line 39
    .line 40
    new-instance v1, Landroid/os/Handler;

    .line 41
    .line 42
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 47
    .line 48
    .line 49
    iput-object v1, p0, Landroidx/compose/ui/platform/b;->k:Landroid/os/Handler;

    .line 50
    .line 51
    new-instance v1, Landroidx/compose/ui/platform/b$c;

    .line 52
    .line 53
    invoke-direct {v1, p0}, Landroidx/compose/ui/platform/b$c;-><init>(Landroidx/compose/ui/platform/b;)V

    .line 54
    .line 55
    .line 56
    iput-object v1, p0, Landroidx/compose/ui/platform/b;->l:Landroidx/compose/ui/platform/b$c;

    .line 57
    .line 58
    iput v0, p0, Landroidx/compose/ui/platform/b;->x:I

    .line 59
    .line 60
    iput v0, p0, Landroidx/compose/ui/platform/b;->y:I

    .line 61
    .line 62
    new-instance v0, LF/B;

    .line 63
    .line 64
    invoke-direct {v0}, LF/B;-><init>()V

    .line 65
    .line 66
    .line 67
    iput-object v0, p0, Landroidx/compose/ui/platform/b;->Q:LF/B;

    .line 68
    .line 69
    new-instance v0, LF/B;

    .line 70
    .line 71
    invoke-direct {v0}, LF/B;-><init>()V

    .line 72
    .line 73
    .line 74
    iput-object v0, p0, Landroidx/compose/ui/platform/b;->T:LF/B;

    .line 75
    .line 76
    new-instance v0, LF/c0;

    .line 77
    .line 78
    const/4 v1, 0x0

    .line 79
    invoke-direct {v0, v1}, LF/c0;-><init>(I)V

    .line 80
    .line 81
    .line 82
    iput-object v0, p0, Landroidx/compose/ui/platform/b;->U:LF/c0;

    .line 83
    .line 84
    new-instance v0, LF/c0;

    .line 85
    .line 86
    invoke-direct {v0, v1}, LF/c0;-><init>(I)V

    .line 87
    .line 88
    .line 89
    iput-object v0, p0, Landroidx/compose/ui/platform/b;->V:LF/c0;

    .line 90
    .line 91
    const/4 v0, -0x1

    .line 92
    iput v0, p0, Landroidx/compose/ui/platform/b;->W:I

    .line 93
    .line 94
    new-instance v0, LF/b;

    .line 95
    .line 96
    const/4 v1, 0x0

    .line 97
    invoke-direct {v0, v1}, LF/b;-><init>(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    iput-object v0, p0, Landroidx/compose/ui/platform/b;->Y:LF/b;

    .line 101
    .line 102
    const/4 v0, 0x6

    .line 103
    const/4 v2, 0x1

    .line 104
    invoke-static {v2, v0, v1}, LPj/k;->a(IILPj/a;)LPj/c;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    iput-object v0, p0, Landroidx/compose/ui/platform/b;->Z:LPj/c;

    .line 109
    .line 110
    iput-boolean v2, p0, Landroidx/compose/ui/platform/b;->a0:Z

    .line 111
    .line 112
    sget-object v0, LF/l;->a:LF/B;

    .line 113
    .line 114
    const-string v3, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>"

    .line 115
    .line 116
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    iput-object v0, p0, Landroidx/compose/ui/platform/b;->c0:LF/B;

    .line 120
    .line 121
    new-instance v4, LF/C;

    .line 122
    .line 123
    invoke-direct {v4, v1}, LF/C;-><init>(Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    iput-object v4, p0, Landroidx/compose/ui/platform/b;->d0:LF/C;

    .line 127
    .line 128
    new-instance v1, LF/z;

    .line 129
    .line 130
    invoke-direct {v1}, LF/z;-><init>()V

    .line 131
    .line 132
    .line 133
    iput-object v1, p0, Landroidx/compose/ui/platform/b;->e0:LF/z;

    .line 134
    .line 135
    new-instance v1, LF/z;

    .line 136
    .line 137
    invoke-direct {v1}, LF/z;-><init>()V

    .line 138
    .line 139
    .line 140
    iput-object v1, p0, Landroidx/compose/ui/platform/b;->f0:LF/z;

    .line 141
    .line 142
    const-string v1, "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL"

    .line 143
    .line 144
    iput-object v1, p0, Landroidx/compose/ui/platform/b;->g0:Ljava/lang/String;

    .line 145
    .line 146
    const-string v1, "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL"

    .line 147
    .line 148
    iput-object v1, p0, Landroidx/compose/ui/platform/b;->h0:Ljava/lang/String;

    .line 149
    .line 150
    new-instance v1, LH1/p;

    .line 151
    .line 152
    invoke-direct {v1}, LH1/p;-><init>()V

    .line 153
    .line 154
    .line 155
    iput-object v1, p0, Landroidx/compose/ui/platform/b;->i0:LH1/p;

    .line 156
    .line 157
    new-instance v1, LF/B;

    .line 158
    .line 159
    invoke-direct {v1}, LF/B;-><init>()V

    .line 160
    .line 161
    .line 162
    iput-object v1, p0, Landroidx/compose/ui/platform/b;->j0:LF/B;

    .line 163
    .line 164
    new-instance v1, Lp1/X0;

    .line 165
    .line 166
    invoke-virtual {p1}, Landroidx/compose/ui/platform/a;->getSemanticsOwner()Lw1/B;

    .line 167
    .line 168
    .line 169
    move-result-object v4

    .line 170
    invoke-virtual {v4}, Lw1/B;->a()Lw1/y;

    .line 171
    .line 172
    .line 173
    move-result-object v4

    .line 174
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    invoke-direct {v1, v4, v0}, Lp1/X0;-><init>(Lw1/y;LF/k;)V

    .line 178
    .line 179
    .line 180
    iput-object v1, p0, Landroidx/compose/ui/platform/b;->k0:Lp1/X0;

    .line 181
    .line 182
    sget v0, LF/g;->a:I

    .line 183
    .line 184
    new-instance v0, LF/z;

    .line 185
    .line 186
    invoke-direct {v0}, LF/z;-><init>()V

    .line 187
    .line 188
    .line 189
    iput-object v0, p0, Landroidx/compose/ui/platform/b;->m0:LF/z;

    .line 190
    .line 191
    invoke-virtual {p1, p0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 192
    .line 193
    .line 194
    new-instance p1, LU1/r;

    .line 195
    .line 196
    invoke-direct {p1, p0, v2}, LU1/r;-><init>(Ljava/lang/Object;I)V

    .line 197
    .line 198
    .line 199
    iput-object p1, p0, Landroidx/compose/ui/platform/b;->n0:LU1/r;

    .line 200
    .line 201
    new-instance p1, Ljava/util/ArrayList;

    .line 202
    .line 203
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 204
    .line 205
    .line 206
    iput-object p1, p0, Landroidx/compose/ui/platform/b;->o0:Ljava/util/ArrayList;

    .line 207
    .line 208
    new-instance p1, Landroidx/compose/ui/platform/b$h;

    .line 209
    .line 210
    invoke-direct {p1, p0}, Landroidx/compose/ui/platform/b$h;-><init>(Landroidx/compose/ui/platform/b;)V

    .line 211
    .line 212
    .line 213
    iput-object p1, p0, Landroidx/compose/ui/platform/b;->p0:Landroidx/compose/ui/platform/b$h;

    .line 214
    .line 215
    return-void
.end method

.method public static synthetic E(Landroidx/compose/ui/platform/b;IILjava/lang/Integer;I)V
    .locals 1

    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p4, :cond_0

    .line 5
    .line 6
    move-object p3, v0

    .line 7
    :cond_0
    invoke-virtual {p0, p1, p2, p3, v0}, Landroidx/compose/ui/platform/b;->D(IILjava/lang/Integer;Ljava/util/List;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static L(LV0/U;FF)Landroid/graphics/Rect;
    .locals 4

    .line 1
    instance-of v0, p0, LV0/U$b;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    instance-of v0, p0, LV0/U$c;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0

    .line 12
    :cond_1
    :goto_0
    invoke-virtual {p0}, LV0/U;->a()LU0/d;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    new-instance v0, Landroid/graphics/Rect;

    .line 17
    .line 18
    iget v1, p0, LU0/d;->a:F

    .line 19
    .line 20
    add-float/2addr v1, p1

    .line 21
    float-to-int v1, v1

    .line 22
    iget v2, p0, LU0/d;->b:F

    .line 23
    .line 24
    add-float/2addr v2, p2

    .line 25
    float-to-int v2, v2

    .line 26
    iget v3, p0, LU0/d;->c:F

    .line 27
    .line 28
    add-float/2addr v3, p1

    .line 29
    float-to-int p1, v3

    .line 30
    iget p0, p0, LU0/d;->d:F

    .line 31
    .line 32
    add-float/2addr p0, p2

    .line 33
    float-to-int p0, p0

    .line 34
    invoke-direct {v0, v1, v2, p1, p0}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 35
    .line 36
    .line 37
    return-object v0
.end method

.method public static N(LV0/U;)[F
    .locals 11

    .line 1
    instance-of v0, p0, LV0/U$c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, LV0/U$c;

    .line 6
    .line 7
    iget-object v0, p0, LV0/U$c;->a:LU0/e;

    .line 8
    .line 9
    iget-wide v0, v0, LU0/e;->e:J

    .line 10
    .line 11
    const/16 v2, 0x20

    .line 12
    .line 13
    shr-long/2addr v0, v2

    .line 14
    long-to-int v0, v0

    .line 15
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iget-object p0, p0, LV0/U$c;->a:LU0/e;

    .line 20
    .line 21
    iget-wide v3, p0, LU0/e;->e:J

    .line 22
    .line 23
    const-wide v5, 0xffffffffL

    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    and-long/2addr v3, v5

    .line 29
    long-to-int v1, v3

    .line 30
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    iget-wide v3, p0, LU0/e;->f:J

    .line 35
    .line 36
    shr-long/2addr v3, v2

    .line 37
    long-to-int v3, v3

    .line 38
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    iget-wide v7, p0, LU0/e;->f:J

    .line 43
    .line 44
    and-long/2addr v7, v5

    .line 45
    long-to-int v4, v7

    .line 46
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    iget-wide v7, p0, LU0/e;->g:J

    .line 51
    .line 52
    shr-long/2addr v7, v2

    .line 53
    long-to-int v7, v7

    .line 54
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 55
    .line 56
    .line 57
    move-result v7

    .line 58
    iget-wide v8, p0, LU0/e;->g:J

    .line 59
    .line 60
    and-long/2addr v8, v5

    .line 61
    long-to-int v8, v8

    .line 62
    invoke-static {v8}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 63
    .line 64
    .line 65
    move-result v8

    .line 66
    iget-wide v9, p0, LU0/e;->h:J

    .line 67
    .line 68
    shr-long/2addr v9, v2

    .line 69
    long-to-int v2, v9

    .line 70
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    iget-wide v9, p0, LU0/e;->h:J

    .line 75
    .line 76
    and-long/2addr v5, v9

    .line 77
    long-to-int p0, v5

    .line 78
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 79
    .line 80
    .line 81
    move-result p0

    .line 82
    const/16 v5, 0x8

    .line 83
    .line 84
    new-array v5, v5, [F

    .line 85
    .line 86
    const/4 v6, 0x0

    .line 87
    aput v0, v5, v6

    .line 88
    .line 89
    const/4 v0, 0x1

    .line 90
    aput v1, v5, v0

    .line 91
    .line 92
    const/4 v0, 0x2

    .line 93
    aput v3, v5, v0

    .line 94
    .line 95
    const/4 v0, 0x3

    .line 96
    aput v4, v5, v0

    .line 97
    .line 98
    const/4 v0, 0x4

    .line 99
    aput v7, v5, v0

    .line 100
    .line 101
    const/4 v0, 0x5

    .line 102
    aput v8, v5, v0

    .line 103
    .line 104
    const/4 v0, 0x6

    .line 105
    aput v2, v5, v0

    .line 106
    .line 107
    const/4 v0, 0x7

    .line 108
    aput p0, v5, v0

    .line 109
    .line 110
    return-object v5

    .line 111
    :cond_0
    const/4 p0, 0x0

    .line 112
    return-object p0
.end method

.method public static O(LV0/U;FF)Landroid/graphics/Region;
    .locals 7

    .line 1
    instance-of v0, p0, LV0/U$a;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Landroid/graphics/Region;

    .line 6
    .line 7
    check-cast p0, LV0/U$a;

    .line 8
    .line 9
    iget-object v1, p0, LV0/U$a;->a:LV0/k;

    .line 10
    .line 11
    invoke-virtual {v1}, LV0/k;->a()LU0/d;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1, p1, p2}, LU0/d;->j(FF)LU0/d;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    new-instance v2, Landroid/graphics/Rect;

    .line 20
    .line 21
    iget v3, v1, LU0/d;->a:F

    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    add-float/2addr v3, v4

    .line 25
    float-to-int v3, v3

    .line 26
    iget v5, v1, LU0/d;->b:F

    .line 27
    .line 28
    add-float/2addr v5, v4

    .line 29
    float-to-int v5, v5

    .line 30
    iget v6, v1, LU0/d;->c:F

    .line 31
    .line 32
    add-float/2addr v6, v4

    .line 33
    float-to-int v6, v6

    .line 34
    iget v1, v1, LU0/d;->d:F

    .line 35
    .line 36
    add-float/2addr v1, v4

    .line 37
    float-to-int v1, v1

    .line 38
    invoke-direct {v2, v3, v5, v6, v1}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 39
    .line 40
    .line 41
    invoke-direct {v0, v2}, Landroid/graphics/Region;-><init>(Landroid/graphics/Rect;)V

    .line 42
    .line 43
    .line 44
    new-instance v1, Landroid/graphics/Region;

    .line 45
    .line 46
    invoke-direct {v1}, Landroid/graphics/Region;-><init>()V

    .line 47
    .line 48
    .line 49
    iget-object p0, p0, LV0/U$a;->a:LV0/k;

    .line 50
    .line 51
    if-eqz p0, :cond_0

    .line 52
    .line 53
    iget-object p0, p0, LV0/k;->a:Landroid/graphics/Path;

    .line 54
    .line 55
    invoke-virtual {p0, p1, p2}, Landroid/graphics/Path;->offset(FF)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, p0, v0}, Landroid/graphics/Region;->setPath(Landroid/graphics/Path;Landroid/graphics/Region;)Z

    .line 59
    .line 60
    .line 61
    return-object v1

    .line 62
    :cond_0
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 63
    .line 64
    const-string p1, "Unable to obtain android.graphics.Path"

    .line 65
    .line 66
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw p0

    .line 70
    :cond_1
    const/4 p0, 0x0

    .line 71
    return-object p0
.end method

.method public static P(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
    .locals 3

    .line 1
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const v1, 0x186a0

    .line 13
    .line 14
    .line 15
    if-gt v0, v1, :cond_1

    .line 16
    .line 17
    :goto_0
    return-object p0

    .line 18
    :cond_1
    const v0, 0x1869f

    .line 19
    .line 20
    .line 21
    invoke-interface {p0, v0}, Ljava/lang/CharSequence;->charAt(I)C

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    invoke-static {v2}, Ljava/lang/Character;->isHighSurrogate(C)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_2

    .line 30
    .line 31
    invoke-interface {p0, v1}, Ljava/lang/CharSequence;->charAt(I)C

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    invoke-static {v2}, Ljava/lang/Character;->isLowSurrogate(C)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_2

    .line 40
    .line 41
    move v1, v0

    .line 42
    :cond_2
    const/4 v0, 0x0

    .line 43
    invoke-interface {p0, v0, v1}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    const-string v0, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize"

    .line 48
    .line 49
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    return-object p0
.end method

.method public static t(Lw1/y;)Ljava/lang/String;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    goto :goto_0

    .line 5
    :cond_0
    sget-object v1, Lw1/D;->a:Lw1/K;

    .line 6
    .line 7
    iget-object p0, p0, Lw1/y;->d:Lw1/q;

    .line 8
    .line 9
    iget-object v2, p0, Lw1/q;->a:LF/K;

    .line 10
    .line 11
    invoke-virtual {v2, v1}, LF/V;->b(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    if-eqz v3, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0, v1}, Lw1/q;->g(Lw1/K;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Ljava/util/List;

    .line 22
    .line 23
    const/16 v1, 0x3e

    .line 24
    .line 25
    const-string v2, ","

    .line 26
    .line 27
    invoke-static {p0, v2, v0, v1}, LQ1/a;->b(Ljava/util/List;Ljava/lang/String;LI/U0;I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :cond_1
    sget-object v1, Lw1/D;->F:Lw1/K;

    .line 33
    .line 34
    invoke-virtual {v2, v1}, LF/V;->b(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_2

    .line 39
    .line 40
    invoke-static {p0, v1}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    check-cast p0, Lz1/c;

    .line 45
    .line 46
    if-eqz p0, :cond_3

    .line 47
    .line 48
    iget-object p0, p0, Lz1/c;->b:Ljava/lang/String;

    .line 49
    .line 50
    return-object p0

    .line 51
    :cond_2
    sget-object v1, Lw1/D;->B:Lw1/K;

    .line 52
    .line 53
    invoke-static {p0, v1}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    check-cast p0, Ljava/util/List;

    .line 58
    .line 59
    if-eqz p0, :cond_3

    .line 60
    .line 61
    invoke-static {p0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    check-cast p0, Lz1/c;

    .line 66
    .line 67
    if-eqz p0, :cond_3

    .line 68
    .line 69
    iget-object p0, p0, Lz1/c;->b:Ljava/lang/String;

    .line 70
    .line 71
    return-object p0

    .line 72
    :cond_3
    :goto_0
    return-object v0
.end method

.method public static final x(Lw1/n;F)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v1, p1, v0

    .line 3
    .line 4
    iget-object v2, p0, Lw1/n;->a:Loi/a;

    .line 5
    .line 6
    if-gez v1, :cond_0

    .line 7
    .line 8
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Ljava/lang/Number;

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    cmpl-float v1, v1, v0

    .line 19
    .line 20
    if-gtz v1, :cond_1

    .line 21
    .line 22
    :cond_0
    cmpl-float p1, p1, v0

    .line 23
    .line 24
    if-lez p1, :cond_2

    .line 25
    .line 26
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Ljava/lang/Number;

    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    iget-object p0, p0, Lw1/n;->b:Loi/a;

    .line 37
    .line 38
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    check-cast p0, Ljava/lang/Number;

    .line 43
    .line 44
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    cmpg-float p0, p1, p0

    .line 49
    .line 50
    if-gez p0, :cond_2

    .line 51
    .line 52
    :cond_1
    const/4 p0, 0x1

    .line 53
    return p0

    .line 54
    :cond_2
    const/4 p0, 0x0

    .line 55
    return p0
.end method

.method public static final y(Lw1/n;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lw1/n;->a:Loi/a;

    .line 2
    .line 3
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    cmpl-float v1, v1, v2

    .line 15
    .line 16
    if-lez v1, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x1

    .line 19
    return p0

    .line 20
    :cond_0
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Ljava/lang/Number;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 27
    .line 28
    .line 29
    iget-object p0, p0, Lw1/n;->b:Loi/a;

    .line 30
    .line 31
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    check-cast p0, Ljava/lang/Number;

    .line 36
    .line 37
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 38
    .line 39
    .line 40
    const/4 p0, 0x0

    .line 41
    return p0
.end method

.method public static final z(Lw1/n;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lw1/n;->a:Loi/a;

    .line 2
    .line 3
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget-object p0, p0, Lw1/n;->b:Loi/a;

    .line 14
    .line 15
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Ljava/lang/Number;

    .line 20
    .line 21
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    cmpg-float p0, v1, p0

    .line 26
    .line 27
    if-gez p0, :cond_0

    .line 28
    .line 29
    const/4 p0, 0x1

    .line 30
    return p0

    .line 31
    :cond_0
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    check-cast p0, Ljava/lang/Number;

    .line 36
    .line 37
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 38
    .line 39
    .line 40
    const/4 p0, 0x0

    .line 41
    return p0
.end method


# virtual methods
.method public final A(I)I
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/compose/ui/platform/b;->d:Landroidx/compose/ui/platform/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/platform/a;->getSemanticsOwner()Lw1/B;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lw1/B;->a()Lw1/y;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    iget p0, p0, Lw1/y;->g:I

    .line 12
    .line 13
    if-ne p1, p0, :cond_0

    .line 14
    .line 15
    const/4 p0, -0x1

    .line 16
    return p0

    .line 17
    :cond_0
    return p1
.end method

.method public final B(Lw1/y;Lp1/X0;)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    sget-object v3, LF/n;->a:[I

    .line 8
    .line 9
    new-instance v3, LF/C;

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    invoke-direct {v3, v4}, LF/C;-><init>(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    const/4 v4, 0x4

    .line 16
    invoke-static {v4, v1}, Lw1/y;->j(ILw1/y;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    move-object v6, v5

    .line 21
    check-cast v6, Ljava/util/Collection;

    .line 22
    .line 23
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 24
    .line 25
    .line 26
    move-result v6

    .line 27
    const/4 v7, 0x0

    .line 28
    move v8, v7

    .line 29
    :goto_0
    iget-object v9, v1, Lw1/y;->c:Lo1/E;

    .line 30
    .line 31
    if-ge v8, v6, :cond_2

    .line 32
    .line 33
    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v10

    .line 37
    check-cast v10, Lw1/y;

    .line 38
    .line 39
    invoke-virtual {v0}, Landroidx/compose/ui/platform/b;->s()LF/k;

    .line 40
    .line 41
    .line 42
    move-result-object v11

    .line 43
    iget v12, v10, Lw1/y;->g:I

    .line 44
    .line 45
    invoke-virtual {v11, v12}, LF/k;->a(I)Z

    .line 46
    .line 47
    .line 48
    move-result v11

    .line 49
    if-eqz v11, :cond_1

    .line 50
    .line 51
    iget-object v11, v2, Lp1/X0;->b:LF/C;

    .line 52
    .line 53
    iget v10, v10, Lw1/y;->g:I

    .line 54
    .line 55
    invoke-virtual {v11, v10}, LF/m;->a(I)Z

    .line 56
    .line 57
    .line 58
    move-result v11

    .line 59
    if-nez v11, :cond_0

    .line 60
    .line 61
    invoke-virtual {v0, v9}, Landroidx/compose/ui/platform/b;->w(Lo1/E;)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_0
    invoke-virtual {v3, v10}, LF/C;->b(I)Z

    .line 66
    .line 67
    .line 68
    :cond_1
    add-int/lit8 v8, v8, 0x1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_2
    iget-object v2, v2, Lp1/X0;->b:LF/C;

    .line 72
    .line 73
    iget-object v5, v2, LF/m;->b:[I

    .line 74
    .line 75
    iget-object v2, v2, LF/m;->a:[J

    .line 76
    .line 77
    array-length v6, v2

    .line 78
    add-int/lit8 v6, v6, -0x2

    .line 79
    .line 80
    if-ltz v6, :cond_6

    .line 81
    .line 82
    move v8, v7

    .line 83
    :goto_1
    aget-wide v10, v2, v8

    .line 84
    .line 85
    not-long v12, v10

    .line 86
    const/4 v14, 0x7

    .line 87
    shl-long/2addr v12, v14

    .line 88
    and-long/2addr v12, v10

    .line 89
    const-wide v14, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    and-long/2addr v12, v14

    .line 95
    cmp-long v12, v12, v14

    .line 96
    .line 97
    if-eqz v12, :cond_5

    .line 98
    .line 99
    sub-int v12, v8, v6

    .line 100
    .line 101
    not-int v12, v12

    .line 102
    ushr-int/lit8 v12, v12, 0x1f

    .line 103
    .line 104
    const/16 v13, 0x8

    .line 105
    .line 106
    rsub-int/lit8 v12, v12, 0x8

    .line 107
    .line 108
    move v14, v7

    .line 109
    :goto_2
    if-ge v14, v12, :cond_4

    .line 110
    .line 111
    const-wide/16 v15, 0xff

    .line 112
    .line 113
    and-long/2addr v15, v10

    .line 114
    const-wide/16 v17, 0x80

    .line 115
    .line 116
    cmp-long v15, v15, v17

    .line 117
    .line 118
    if-gez v15, :cond_3

    .line 119
    .line 120
    shl-int/lit8 v15, v8, 0x3

    .line 121
    .line 122
    add-int/2addr v15, v14

    .line 123
    aget v15, v5, v15

    .line 124
    .line 125
    invoke-virtual {v3, v15}, LF/m;->a(I)Z

    .line 126
    .line 127
    .line 128
    move-result v15

    .line 129
    if-nez v15, :cond_3

    .line 130
    .line 131
    invoke-virtual {v0, v9}, Landroidx/compose/ui/platform/b;->w(Lo1/E;)V

    .line 132
    .line 133
    .line 134
    return-void

    .line 135
    :cond_3
    shr-long/2addr v10, v13

    .line 136
    add-int/lit8 v14, v14, 0x1

    .line 137
    .line 138
    goto :goto_2

    .line 139
    :cond_4
    if-ne v12, v13, :cond_6

    .line 140
    .line 141
    :cond_5
    if-eq v8, v6, :cond_6

    .line 142
    .line 143
    add-int/lit8 v8, v8, 0x1

    .line 144
    .line 145
    goto :goto_1

    .line 146
    :cond_6
    invoke-static {v4, v1}, Lw1/y;->j(ILw1/y;)Ljava/util/List;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    move-object v2, v1

    .line 151
    check-cast v2, Ljava/util/Collection;

    .line 152
    .line 153
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 154
    .line 155
    .line 156
    move-result v2

    .line 157
    :goto_3
    if-ge v7, v2, :cond_8

    .line 158
    .line 159
    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v3

    .line 163
    check-cast v3, Lw1/y;

    .line 164
    .line 165
    iget v4, v3, Lw1/y;->g:I

    .line 166
    .line 167
    iget-object v5, v0, Landroidx/compose/ui/platform/b;->j0:LF/B;

    .line 168
    .line 169
    invoke-virtual {v5, v4}, LF/k;->b(I)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v4

    .line 173
    check-cast v4, Lp1/X0;

    .line 174
    .line 175
    if-eqz v4, :cond_7

    .line 176
    .line 177
    invoke-virtual {v0}, Landroidx/compose/ui/platform/b;->s()LF/k;

    .line 178
    .line 179
    .line 180
    move-result-object v5

    .line 181
    iget v6, v3, Lw1/y;->g:I

    .line 182
    .line 183
    invoke-virtual {v5, v6}, LF/k;->a(I)Z

    .line 184
    .line 185
    .line 186
    move-result v5

    .line 187
    if-eqz v5, :cond_7

    .line 188
    .line 189
    invoke-virtual {v0, v3, v4}, Landroidx/compose/ui/platform/b;->B(Lw1/y;Lp1/X0;)V

    .line 190
    .line 191
    .line 192
    :cond_7
    add-int/lit8 v7, v7, 0x1

    .line 193
    .line 194
    goto :goto_3

    .line 195
    :cond_8
    return-void
.end method

.method public final C(Landroid/view/accessibility/AccessibilityEvent;)Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/platform/b;->v()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityEvent;->getEventType()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/16 v2, 0x800

    .line 14
    .line 15
    if-eq v0, v2, :cond_1

    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityEvent;->getEventType()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const v2, 0x8000

    .line 22
    .line 23
    .line 24
    if-ne v0, v2, :cond_2

    .line 25
    .line 26
    :cond_1
    const/4 v0, 0x1

    .line 27
    iput-boolean v0, p0, Landroidx/compose/ui/platform/b;->M:Z

    .line 28
    .line 29
    :cond_2
    :try_start_0
    iget-object v0, p0, Landroidx/compose/ui/platform/b;->f:Landroidx/compose/ui/platform/b$g;

    .line 30
    .line 31
    invoke-virtual {v0, p1}, Landroidx/compose/ui/platform/b$g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Ljava/lang/Boolean;

    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 38
    .line 39
    .line 40
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    iput-boolean v1, p0, Landroidx/compose/ui/platform/b;->M:Z

    .line 42
    .line 43
    return p1

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    iput-boolean v1, p0, Landroidx/compose/ui/platform/b;->M:Z

    .line 46
    .line 47
    throw p1
.end method

.method public final D(IILjava/lang/Integer;Ljava/util/List;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const/high16 v0, -0x80000000

    .line 2
    .line 3
    if-eq p1, v0, :cond_3

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/platform/b;->v()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/platform/b;->o(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p3, :cond_1

    .line 17
    .line 18
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    invoke-virtual {p1, p2}, Landroid/view/accessibility/AccessibilityEvent;->setContentChangeTypes(I)V

    .line 23
    .line 24
    .line 25
    :cond_1
    if-eqz p4, :cond_2

    .line 26
    .line 27
    const-string p2, ","

    .line 28
    .line 29
    const/4 p3, 0x0

    .line 30
    const/16 v0, 0x3e

    .line 31
    .line 32
    invoke-static {p4, p2, p3, v0}, LQ1/a;->b(Ljava/util/List;Ljava/lang/String;LI/U0;I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    invoke-virtual {p1, p2}, Landroid/view/accessibility/AccessibilityRecord;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 37
    .line 38
    .line 39
    :cond_2
    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/b;->C(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    return p0

    .line 44
    :cond_3
    :goto_0
    const/4 p0, 0x0

    .line 45
    return p0
.end method

.method public final F(IILjava/lang/String;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/b;->A(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/16 v0, 0x20

    .line 6
    .line 7
    invoke-virtual {p0, p1, v0}, Landroidx/compose/ui/platform/b;->o(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1, p2}, Landroid/view/accessibility/AccessibilityEvent;->setContentChangeTypes(I)V

    .line 12
    .line 13
    .line 14
    if-eqz p3, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-interface {p2, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/b;->C(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final G(I)V
    .locals 6

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/b;->b0:Landroidx/compose/ui/platform/b$d;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v1, v0, Landroidx/compose/ui/platform/b$d;->a:Lw1/y;

    .line 6
    .line 7
    iget v2, v1, Lw1/y;->g:I

    .line 8
    .line 9
    if-eq p1, v2, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 13
    .line 14
    .line 15
    move-result-wide v2

    .line 16
    iget-wide v4, v0, Landroidx/compose/ui/platform/b$d;->f:J

    .line 17
    .line 18
    sub-long/2addr v2, v4

    .line 19
    const-wide/16 v4, 0x3e8

    .line 20
    .line 21
    cmp-long p1, v2, v4

    .line 22
    .line 23
    if-gtz p1, :cond_1

    .line 24
    .line 25
    iget p1, v1, Lw1/y;->g:I

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/b;->A(I)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    const/high16 v2, 0x20000

    .line 32
    .line 33
    invoke-virtual {p0, p1, v2}, Landroidx/compose/ui/platform/b;->o(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iget v2, v0, Landroidx/compose/ui/platform/b$d;->d:I

    .line 38
    .line 39
    invoke-virtual {p1, v2}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    .line 40
    .line 41
    .line 42
    iget v2, v0, Landroidx/compose/ui/platform/b$d;->e:I

    .line 43
    .line 44
    invoke-virtual {p1, v2}, Landroid/view/accessibility/AccessibilityRecord;->setToIndex(I)V

    .line 45
    .line 46
    .line 47
    iget v2, v0, Landroidx/compose/ui/platform/b$d;->b:I

    .line 48
    .line 49
    invoke-virtual {p1, v2}, Landroid/view/accessibility/AccessibilityEvent;->setAction(I)V

    .line 50
    .line 51
    .line 52
    iget v0, v0, Landroidx/compose/ui/platform/b$d;->c:I

    .line 53
    .line 54
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityEvent;->setMovementGranularity(I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-static {v1}, Landroidx/compose/ui/platform/b;->t(Lw1/y;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/b;->C(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 69
    .line 70
    .line 71
    :cond_1
    const/4 p1, 0x0

    .line 72
    iput-object p1, p0, Landroidx/compose/ui/platform/b;->b0:Landroidx/compose/ui/platform/b$d;

    .line 73
    .line 74
    return-void
.end method

.method public final H(LF/k;)V
    .locals 54
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LF/k<",
            "Lw1/A;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    new-instance v8, Ljava/util/ArrayList;

    .line 6
    .line 7
    iget-object v9, v0, Landroidx/compose/ui/platform/b;->o0:Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v9}, Ljava/util/ArrayList;->clear()V

    .line 13
    .line 14
    .line 15
    iget-object v10, v6, LF/k;->b:[I

    .line 16
    .line 17
    iget-object v11, v6, LF/k;->a:[J

    .line 18
    .line 19
    array-length v1, v11

    .line 20
    const/4 v12, 0x2

    .line 21
    add-int/lit8 v13, v1, -0x2

    .line 22
    .line 23
    if-ltz v13, :cond_47

    .line 24
    .line 25
    const/4 v15, 0x0

    .line 26
    :goto_0
    aget-wide v1, v11, v15

    .line 27
    .line 28
    not-long v3, v1

    .line 29
    const/16 v16, 0x7

    .line 30
    .line 31
    shl-long v3, v3, v16

    .line 32
    .line 33
    and-long/2addr v3, v1

    .line 34
    const-wide v17, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    and-long v3, v3, v17

    .line 40
    .line 41
    cmp-long v3, v3, v17

    .line 42
    .line 43
    if-eqz v3, :cond_46

    .line 44
    .line 45
    sub-int v3, v15, v13

    .line 46
    .line 47
    not-int v3, v3

    .line 48
    ushr-int/lit8 v3, v3, 0x1f

    .line 49
    .line 50
    const/16 v4, 0x8

    .line 51
    .line 52
    rsub-int/lit8 v3, v3, 0x8

    .line 53
    .line 54
    move-wide/from16 v19, v1

    .line 55
    .line 56
    const/4 v1, 0x0

    .line 57
    :goto_1
    if-ge v1, v3, :cond_45

    .line 58
    .line 59
    const-wide/16 v21, 0xff

    .line 60
    .line 61
    and-long v23, v19, v21

    .line 62
    .line 63
    const-wide/16 v25, 0x80

    .line 64
    .line 65
    cmp-long v2, v23, v25

    .line 66
    .line 67
    if-gez v2, :cond_44

    .line 68
    .line 69
    shl-int/lit8 v2, v15, 0x3

    .line 70
    .line 71
    add-int/2addr v2, v1

    .line 72
    aget v2, v10, v2

    .line 73
    .line 74
    iget-object v5, v0, Landroidx/compose/ui/platform/b;->j0:LF/B;

    .line 75
    .line 76
    invoke-virtual {v5, v2}, LF/k;->b(I)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    check-cast v5, Lp1/X0;

    .line 81
    .line 82
    if-nez v5, :cond_0

    .line 83
    .line 84
    goto/16 :goto_2f

    .line 85
    .line 86
    :cond_0
    invoke-virtual {v6, v2}, LF/k;->b(I)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v23

    .line 90
    move/from16 v24, v12

    .line 91
    .line 92
    move-object/from16 v12, v23

    .line 93
    .line 94
    check-cast v12, Lw1/A;

    .line 95
    .line 96
    const/16 v23, 0x0

    .line 97
    .line 98
    if-eqz v12, :cond_1

    .line 99
    .line 100
    iget-object v12, v12, Lw1/A;->a:Lw1/y;

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_1
    const/4 v12, 0x0

    .line 104
    :goto_2
    if-eqz v12, :cond_43

    .line 105
    .line 106
    iget-object v14, v12, Lw1/y;->d:Lw1/q;

    .line 107
    .line 108
    iget-object v7, v14, Lw1/q;->a:LF/K;

    .line 109
    .line 110
    move/from16 v29, v4

    .line 111
    .line 112
    iget-object v4, v7, LF/V;->b:[Ljava/lang/Object;

    .line 113
    .line 114
    iget-object v6, v7, LF/V;->c:[Ljava/lang/Object;

    .line 115
    .line 116
    move-object/from16 v30, v6

    .line 117
    .line 118
    iget-object v6, v7, LF/V;->a:[J

    .line 119
    .line 120
    move/from16 v31, v1

    .line 121
    .line 122
    array-length v1, v6

    .line 123
    add-int/lit8 v1, v1, -0x2

    .line 124
    .line 125
    iget-object v5, v5, Lp1/X0;->a:Lw1/q;

    .line 126
    .line 127
    move-object/from16 v32, v6

    .line 128
    .line 129
    if-ltz v1, :cond_3d

    .line 130
    .line 131
    move/from16 v35, v3

    .line 132
    .line 133
    move-object/from16 v36, v4

    .line 134
    .line 135
    move/from16 v6, v23

    .line 136
    .line 137
    move/from16 v34, v6

    .line 138
    .line 139
    :goto_3
    aget-wide v3, v32, v6

    .line 140
    .line 141
    move-object/from16 v37, v10

    .line 142
    .line 143
    move-object/from16 v38, v11

    .line 144
    .line 145
    not-long v10, v3

    .line 146
    shl-long v10, v10, v16

    .line 147
    .line 148
    and-long/2addr v10, v3

    .line 149
    and-long v10, v10, v17

    .line 150
    .line 151
    cmp-long v10, v10, v17

    .line 152
    .line 153
    if-eqz v10, :cond_3c

    .line 154
    .line 155
    sub-int v10, v6, v1

    .line 156
    .line 157
    not-int v10, v10

    .line 158
    ushr-int/lit8 v10, v10, 0x1f

    .line 159
    .line 160
    rsub-int/lit8 v10, v10, 0x8

    .line 161
    .line 162
    move-wide/from16 v39, v3

    .line 163
    .line 164
    move/from16 v11, v23

    .line 165
    .line 166
    :goto_4
    if-ge v11, v10, :cond_3b

    .line 167
    .line 168
    and-long v3, v39, v21

    .line 169
    .line 170
    cmp-long v3, v3, v25

    .line 171
    .line 172
    if-gez v3, :cond_3a

    .line 173
    .line 174
    shl-int/lit8 v3, v6, 0x3

    .line 175
    .line 176
    add-int/2addr v3, v11

    .line 177
    aget-object v4, v36, v3

    .line 178
    .line 179
    aget-object v3, v30, v3

    .line 180
    .line 181
    check-cast v4, Lw1/K;

    .line 182
    .line 183
    move/from16 v41, v1

    .line 184
    .line 185
    sget-object v1, Lw1/D;->u:Lw1/K;

    .line 186
    .line 187
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v42

    .line 191
    if-nez v42, :cond_3

    .line 192
    .line 193
    move/from16 v42, v11

    .line 194
    .line 195
    sget-object v11, Lw1/D;->v:Lw1/K;

    .line 196
    .line 197
    invoke-static {v4, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result v11

    .line 201
    if-eqz v11, :cond_2

    .line 202
    .line 203
    goto :goto_5

    .line 204
    :cond_2
    move/from16 v43, v23

    .line 205
    .line 206
    goto :goto_7

    .line 207
    :cond_3
    move/from16 v42, v11

    .line 208
    .line 209
    :goto_5
    invoke-static {v2, v8}, Lp1/Y0;->a(ILjava/util/ArrayList;)Lp1/W0;

    .line 210
    .line 211
    .line 212
    move-result-object v11

    .line 213
    if-eqz v11, :cond_4

    .line 214
    .line 215
    move/from16 v43, v23

    .line 216
    .line 217
    goto :goto_6

    .line 218
    :cond_4
    new-instance v11, Lp1/W0;

    .line 219
    .line 220
    invoke-direct {v11, v2, v9}, Lp1/W0;-><init>(ILjava/util/ArrayList;)V

    .line 221
    .line 222
    .line 223
    const/16 v43, 0x1

    .line 224
    .line 225
    :goto_6
    invoke-virtual {v9, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    :goto_7
    if-nez v43, :cond_5

    .line 229
    .line 230
    invoke-static {v5, v4}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v11

    .line 234
    invoke-static {v3, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 235
    .line 236
    .line 237
    move-result v11

    .line 238
    if-eqz v11, :cond_5

    .line 239
    .line 240
    move-object/from16 v50, v7

    .line 241
    .line 242
    move-object/from16 v44, v8

    .line 243
    .line 244
    move/from16 v46, v13

    .line 245
    .line 246
    move/from16 v47, v15

    .line 247
    .line 248
    move/from16 v4, v29

    .line 249
    .line 250
    goto/16 :goto_9

    .line 251
    .line 252
    :cond_5
    sget-object v11, Lw1/D;->d:Lw1/K;

    .line 253
    .line 254
    invoke-static {v4, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    move-result v43

    .line 258
    move-object/from16 v44, v8

    .line 259
    .line 260
    iget-object v8, v5, Lw1/q;->a:LF/K;

    .line 261
    .line 262
    if-eqz v43, :cond_7

    .line 263
    .line 264
    const-string v1, "null cannot be cast to non-null type kotlin.String"

    .line 265
    .line 266
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    check-cast v3, Ljava/lang/String;

    .line 270
    .line 271
    invoke-virtual {v8, v11}, LF/V;->b(Ljava/lang/Object;)Z

    .line 272
    .line 273
    .line 274
    move-result v1

    .line 275
    if-eqz v1, :cond_6

    .line 276
    .line 277
    move/from16 v1, v29

    .line 278
    .line 279
    invoke-virtual {v0, v2, v1, v3}, Landroidx/compose/ui/platform/b;->F(IILjava/lang/String;)V

    .line 280
    .line 281
    .line 282
    :cond_6
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 283
    .line 284
    move-object/from16 v50, v7

    .line 285
    .line 286
    move/from16 v46, v13

    .line 287
    .line 288
    move/from16 v47, v15

    .line 289
    .line 290
    move/from16 v8, v35

    .line 291
    .line 292
    move/from16 v11, v41

    .line 293
    .line 294
    const/16 v4, 0x8

    .line 295
    .line 296
    :goto_8
    const/16 v27, 0x0

    .line 297
    .line 298
    goto/16 :goto_2b

    .line 299
    .line 300
    :cond_7
    sget-object v11, Lw1/D;->b:Lw1/K;

    .line 301
    .line 302
    invoke-static {v4, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    move-result v11

    .line 306
    const/16 v43, 0x40

    .line 307
    .line 308
    if-nez v11, :cond_8

    .line 309
    .line 310
    sget-object v11, Lw1/D;->J:Lw1/K;

    .line 311
    .line 312
    invoke-static {v4, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 313
    .line 314
    .line 315
    move-result v11

    .line 316
    if-eqz v11, :cond_9

    .line 317
    .line 318
    :cond_8
    move-object/from16 v50, v7

    .line 319
    .line 320
    move/from16 v46, v13

    .line 321
    .line 322
    move/from16 v47, v15

    .line 323
    .line 324
    move/from16 v8, v35

    .line 325
    .line 326
    move/from16 v11, v41

    .line 327
    .line 328
    const/16 v27, 0x0

    .line 329
    .line 330
    move v15, v2

    .line 331
    move-object v2, v5

    .line 332
    goto/16 :goto_2a

    .line 333
    .line 334
    :cond_9
    sget-object v11, Lw1/D;->c:Lw1/K;

    .line 335
    .line 336
    invoke-static {v4, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 337
    .line 338
    .line 339
    move-result v11

    .line 340
    if-eqz v11, :cond_a

    .line 341
    .line 342
    invoke-virtual {v0, v2}, Landroidx/compose/ui/platform/b;->A(I)I

    .line 343
    .line 344
    .line 345
    move-result v1

    .line 346
    invoke-static/range {v43 .. v43}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 347
    .line 348
    .line 349
    move-result-object v3

    .line 350
    const/16 v4, 0x8

    .line 351
    .line 352
    const/16 v8, 0x800

    .line 353
    .line 354
    invoke-static {v0, v1, v8, v3, v4}, Landroidx/compose/ui/platform/b;->E(Landroidx/compose/ui/platform/b;IILjava/lang/Integer;I)V

    .line 355
    .line 356
    .line 357
    invoke-virtual {v0, v2}, Landroidx/compose/ui/platform/b;->A(I)I

    .line 358
    .line 359
    .line 360
    move-result v1

    .line 361
    invoke-static/range {v23 .. v23}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 362
    .line 363
    .line 364
    move-result-object v3

    .line 365
    invoke-static {v0, v1, v8, v3, v4}, Landroidx/compose/ui/platform/b;->E(Landroidx/compose/ui/platform/b;IILjava/lang/Integer;I)V

    .line 366
    .line 367
    .line 368
    move-object/from16 v50, v7

    .line 369
    .line 370
    move/from16 v46, v13

    .line 371
    .line 372
    move/from16 v47, v15

    .line 373
    .line 374
    :goto_9
    move/from16 v8, v35

    .line 375
    .line 376
    move/from16 v11, v41

    .line 377
    .line 378
    goto :goto_8

    .line 379
    :cond_a
    sget-object v11, Lw1/D;->I:Lw1/K;

    .line 380
    .line 381
    invoke-static {v4, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 382
    .line 383
    .line 384
    move-result v45

    .line 385
    move/from16 v46, v13

    .line 386
    .line 387
    iget-object v13, v12, Lw1/y;->c:Lo1/E;

    .line 388
    .line 389
    move/from16 v47, v15

    .line 390
    .line 391
    const/4 v15, 0x4

    .line 392
    if-eqz v45, :cond_13

    .line 393
    .line 394
    sget-object v1, Lw1/D;->y:Lw1/K;

    .line 395
    .line 396
    invoke-static {v14, v1}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 397
    .line 398
    .line 399
    move-result-object v1

    .line 400
    check-cast v1, Lw1/l;

    .line 401
    .line 402
    if-nez v1, :cond_c

    .line 403
    .line 404
    :cond_b
    move/from16 v1, v23

    .line 405
    .line 406
    goto :goto_a

    .line 407
    :cond_c
    iget v1, v1, Lw1/l;->a:I

    .line 408
    .line 409
    if-ne v1, v15, :cond_b

    .line 410
    .line 411
    const/4 v1, 0x1

    .line 412
    :goto_a
    if-eqz v1, :cond_12

    .line 413
    .line 414
    invoke-static {v14, v11}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 415
    .line 416
    .line 417
    move-result-object v1

    .line 418
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 419
    .line 420
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 421
    .line 422
    .line 423
    move-result v1

    .line 424
    if-eqz v1, :cond_11

    .line 425
    .line 426
    invoke-virtual {v0, v2}, Landroidx/compose/ui/platform/b;->A(I)I

    .line 427
    .line 428
    .line 429
    move-result v1

    .line 430
    invoke-virtual {v0, v1, v15}, Landroidx/compose/ui/platform/b;->o(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 431
    .line 432
    .line 433
    move-result-object v1

    .line 434
    new-instance v3, Lw1/y;

    .line 435
    .line 436
    iget-object v4, v12, Lw1/y;->a:LO0/i$c;

    .line 437
    .line 438
    const/4 v8, 0x1

    .line 439
    invoke-direct {v3, v4, v8, v13, v14}, Lw1/y;-><init>(LO0/i$c;ZLo1/E;Lw1/q;)V

    .line 440
    .line 441
    .line 442
    invoke-virtual {v3}, Lw1/y;->k()Lw1/q;

    .line 443
    .line 444
    .line 445
    move-result-object v4

    .line 446
    sget-object v8, Lw1/D;->a:Lw1/K;

    .line 447
    .line 448
    invoke-static {v4, v8}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 449
    .line 450
    .line 451
    move-result-object v4

    .line 452
    check-cast v4, Ljava/util/List;

    .line 453
    .line 454
    const-string v8, ","

    .line 455
    .line 456
    const/16 v11, 0x3e

    .line 457
    .line 458
    const/4 v13, 0x0

    .line 459
    if-eqz v4, :cond_d

    .line 460
    .line 461
    invoke-static {v4, v8, v13, v11}, LQ1/a;->b(Ljava/util/List;Ljava/lang/String;LI/U0;I)Ljava/lang/String;

    .line 462
    .line 463
    .line 464
    move-result-object v4

    .line 465
    goto :goto_b

    .line 466
    :cond_d
    move-object v4, v13

    .line 467
    :goto_b
    invoke-virtual {v3}, Lw1/y;->k()Lw1/q;

    .line 468
    .line 469
    .line 470
    move-result-object v3

    .line 471
    sget-object v15, Lw1/D;->B:Lw1/K;

    .line 472
    .line 473
    invoke-static {v3, v15}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 474
    .line 475
    .line 476
    move-result-object v3

    .line 477
    check-cast v3, Ljava/util/List;

    .line 478
    .line 479
    if-eqz v3, :cond_e

    .line 480
    .line 481
    invoke-static {v3, v8, v13, v11}, LQ1/a;->b(Ljava/util/List;Ljava/lang/String;LI/U0;I)Ljava/lang/String;

    .line 482
    .line 483
    .line 484
    move-result-object v3

    .line 485
    goto :goto_c

    .line 486
    :cond_e
    move-object v3, v13

    .line 487
    :goto_c
    if-eqz v4, :cond_f

    .line 488
    .line 489
    invoke-virtual {v1, v4}, Landroid/view/accessibility/AccessibilityRecord;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 490
    .line 491
    .line 492
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 493
    .line 494
    :cond_f
    if-eqz v3, :cond_10

    .line 495
    .line 496
    invoke-virtual {v1}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 497
    .line 498
    .line 499
    move-result-object v4

    .line 500
    invoke-interface {v4, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 501
    .line 502
    .line 503
    :cond_10
    invoke-virtual {v0, v1}, Landroidx/compose/ui/platform/b;->C(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 504
    .line 505
    .line 506
    const/16 v4, 0x800

    .line 507
    .line 508
    const/16 v11, 0x8

    .line 509
    .line 510
    goto :goto_d

    .line 511
    :cond_11
    const/4 v13, 0x0

    .line 512
    invoke-virtual {v0, v2}, Landroidx/compose/ui/platform/b;->A(I)I

    .line 513
    .line 514
    .line 515
    move-result v1

    .line 516
    invoke-static/range {v23 .. v23}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 517
    .line 518
    .line 519
    move-result-object v3

    .line 520
    const/16 v4, 0x800

    .line 521
    .line 522
    const/16 v11, 0x8

    .line 523
    .line 524
    invoke-static {v0, v1, v4, v3, v11}, Landroidx/compose/ui/platform/b;->E(Landroidx/compose/ui/platform/b;IILjava/lang/Integer;I)V

    .line 525
    .line 526
    .line 527
    goto :goto_d

    .line 528
    :cond_12
    const/16 v4, 0x800

    .line 529
    .line 530
    const/16 v11, 0x8

    .line 531
    .line 532
    const/4 v13, 0x0

    .line 533
    invoke-virtual {v0, v2}, Landroidx/compose/ui/platform/b;->A(I)I

    .line 534
    .line 535
    .line 536
    move-result v1

    .line 537
    invoke-static/range {v43 .. v43}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 538
    .line 539
    .line 540
    move-result-object v3

    .line 541
    invoke-static {v0, v1, v4, v3, v11}, Landroidx/compose/ui/platform/b;->E(Landroidx/compose/ui/platform/b;IILjava/lang/Integer;I)V

    .line 542
    .line 543
    .line 544
    invoke-virtual {v0, v2}, Landroidx/compose/ui/platform/b;->A(I)I

    .line 545
    .line 546
    .line 547
    move-result v1

    .line 548
    invoke-static/range {v23 .. v23}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 549
    .line 550
    .line 551
    move-result-object v3

    .line 552
    invoke-static {v0, v1, v4, v3, v11}, Landroidx/compose/ui/platform/b;->E(Landroidx/compose/ui/platform/b;IILjava/lang/Integer;I)V

    .line 553
    .line 554
    .line 555
    :goto_d
    move v15, v2

    .line 556
    move-object v2, v5

    .line 557
    move-object/from16 v50, v7

    .line 558
    .line 559
    move v4, v11

    .line 560
    move-object/from16 v27, v13

    .line 561
    .line 562
    move/from16 v8, v35

    .line 563
    .line 564
    move/from16 v11, v41

    .line 565
    .line 566
    goto/16 :goto_2c

    .line 567
    .line 568
    :cond_13
    move/from16 v33, v15

    .line 569
    .line 570
    const/16 v11, 0x800

    .line 571
    .line 572
    const/16 v27, 0x0

    .line 573
    .line 574
    sget-object v15, Lw1/D;->a:Lw1/K;

    .line 575
    .line 576
    invoke-static {v4, v15}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 577
    .line 578
    .line 579
    move-result v15

    .line 580
    if-eqz v15, :cond_14

    .line 581
    .line 582
    invoke-virtual {v0, v2}, Landroidx/compose/ui/platform/b;->A(I)I

    .line 583
    .line 584
    .line 585
    move-result v1

    .line 586
    invoke-static/range {v33 .. v33}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 587
    .line 588
    .line 589
    move-result-object v4

    .line 590
    const-string v8, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>"

    .line 591
    .line 592
    invoke-static {v3, v8}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 593
    .line 594
    .line 595
    check-cast v3, Ljava/util/List;

    .line 596
    .line 597
    invoke-virtual {v0, v1, v11, v4, v3}, Landroidx/compose/ui/platform/b;->D(IILjava/lang/Integer;Ljava/util/List;)Z

    .line 598
    .line 599
    .line 600
    move v15, v2

    .line 601
    move-object v2, v5

    .line 602
    move-object/from16 v50, v7

    .line 603
    .line 604
    move/from16 v8, v35

    .line 605
    .line 606
    move/from16 v11, v41

    .line 607
    .line 608
    :goto_e
    const/16 v4, 0x8

    .line 609
    .line 610
    goto/16 :goto_2c

    .line 611
    .line 612
    :cond_14
    sget-object v11, Lw1/D;->F:Lw1/K;

    .line 613
    .line 614
    invoke-static {v4, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 615
    .line 616
    .line 617
    move-result v15

    .line 618
    const-wide v48, 0xffffffffL

    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    const/16 v43, 0x20

    .line 624
    .line 625
    const-string v45, ""

    .line 626
    .line 627
    if-eqz v15, :cond_23

    .line 628
    .line 629
    sget-object v1, Lw1/p;->k:Lw1/K;

    .line 630
    .line 631
    invoke-virtual {v7, v1}, LF/V;->b(Ljava/lang/Object;)Z

    .line 632
    .line 633
    .line 634
    move-result v1

    .line 635
    if-eqz v1, :cond_22

    .line 636
    .line 637
    invoke-static {v5, v11}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 638
    .line 639
    .line 640
    move-result-object v1

    .line 641
    check-cast v1, Lz1/c;

    .line 642
    .line 643
    if-eqz v1, :cond_15

    .line 644
    .line 645
    goto :goto_f

    .line 646
    :cond_15
    move-object/from16 v1, v45

    .line 647
    .line 648
    :goto_f
    invoke-static {v14, v11}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 649
    .line 650
    .line 651
    move-result-object v3

    .line 652
    check-cast v3, Lz1/c;

    .line 653
    .line 654
    if-eqz v3, :cond_16

    .line 655
    .line 656
    :goto_10
    move-object v4, v5

    .line 657
    goto :goto_11

    .line 658
    :cond_16
    move-object/from16 v3, v45

    .line 659
    .line 660
    goto :goto_10

    .line 661
    :goto_11
    invoke-static {v3}, Landroidx/compose/ui/platform/b;->P(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 662
    .line 663
    .line 664
    move-result-object v5

    .line 665
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 666
    .line 667
    .line 668
    move-result v11

    .line 669
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 670
    .line 671
    .line 672
    move-result v13

    .line 673
    if-le v11, v13, :cond_17

    .line 674
    .line 675
    move v15, v13

    .line 676
    goto :goto_12

    .line 677
    :cond_17
    move v15, v11

    .line 678
    :goto_12
    move-object/from16 v45, v4

    .line 679
    .line 680
    move/from16 v4, v23

    .line 681
    .line 682
    :goto_13
    move/from16 v50, v11

    .line 683
    .line 684
    if-ge v4, v15, :cond_19

    .line 685
    .line 686
    invoke-interface {v1, v4}, Ljava/lang/CharSequence;->charAt(I)C

    .line 687
    .line 688
    .line 689
    move-result v11

    .line 690
    move/from16 v51, v13

    .line 691
    .line 692
    invoke-interface {v3, v4}, Ljava/lang/CharSequence;->charAt(I)C

    .line 693
    .line 694
    .line 695
    move-result v13

    .line 696
    if-eq v11, v13, :cond_18

    .line 697
    .line 698
    :goto_14
    const/16 v28, 0x1

    .line 699
    .line 700
    goto :goto_15

    .line 701
    :cond_18
    const/16 v28, 0x1

    .line 702
    .line 703
    add-int/lit8 v4, v4, 0x1

    .line 704
    .line 705
    move/from16 v11, v50

    .line 706
    .line 707
    move/from16 v13, v51

    .line 708
    .line 709
    goto :goto_13

    .line 710
    :cond_19
    move/from16 v51, v13

    .line 711
    .line 712
    goto :goto_14

    .line 713
    :goto_15
    move/from16 v11, v23

    .line 714
    .line 715
    :goto_16
    sub-int v13, v15, v4

    .line 716
    .line 717
    if-ge v11, v13, :cond_1b

    .line 718
    .line 719
    add-int/lit8 v13, v50, -0x1

    .line 720
    .line 721
    sub-int/2addr v13, v11

    .line 722
    invoke-interface {v1, v13}, Ljava/lang/CharSequence;->charAt(I)C

    .line 723
    .line 724
    .line 725
    move-result v13

    .line 726
    add-int/lit8 v52, v51, -0x1

    .line 727
    .line 728
    move/from16 v53, v11

    .line 729
    .line 730
    sub-int v11, v52, v53

    .line 731
    .line 732
    invoke-interface {v3, v11}, Ljava/lang/CharSequence;->charAt(I)C

    .line 733
    .line 734
    .line 735
    move-result v11

    .line 736
    if-eq v13, v11, :cond_1a

    .line 737
    .line 738
    goto :goto_17

    .line 739
    :cond_1a
    add-int/lit8 v11, v53, 0x1

    .line 740
    .line 741
    const/16 v28, 0x1

    .line 742
    .line 743
    goto :goto_16

    .line 744
    :cond_1b
    move/from16 v53, v11

    .line 745
    .line 746
    :goto_17
    sub-int v11, v50, v53

    .line 747
    .line 748
    sub-int/2addr v11, v4

    .line 749
    sub-int v13, v51, v53

    .line 750
    .line 751
    sub-int/2addr v13, v4

    .line 752
    sget-object v3, Lw1/D;->K:Lw1/K;

    .line 753
    .line 754
    invoke-virtual {v8, v3}, LF/V;->b(Ljava/lang/Object;)Z

    .line 755
    .line 756
    .line 757
    move-result v15

    .line 758
    invoke-virtual {v7, v3}, LF/V;->b(Ljava/lang/Object;)Z

    .line 759
    .line 760
    .line 761
    move-result v3

    .line 762
    move/from16 v50, v3

    .line 763
    .line 764
    sget-object v3, Lw1/D;->F:Lw1/K;

    .line 765
    .line 766
    invoke-virtual {v8, v3}, LF/V;->b(Ljava/lang/Object;)Z

    .line 767
    .line 768
    .line 769
    move-result v3

    .line 770
    if-eqz v3, :cond_1c

    .line 771
    .line 772
    if-nez v15, :cond_1c

    .line 773
    .line 774
    if-eqz v50, :cond_1c

    .line 775
    .line 776
    const/4 v8, 0x1

    .line 777
    goto :goto_18

    .line 778
    :cond_1c
    move/from16 v8, v23

    .line 779
    .line 780
    :goto_18
    if-eqz v3, :cond_1d

    .line 781
    .line 782
    if-eqz v15, :cond_1d

    .line 783
    .line 784
    if-nez v50, :cond_1d

    .line 785
    .line 786
    const/4 v15, 0x1

    .line 787
    goto :goto_19

    .line 788
    :cond_1d
    move/from16 v15, v23

    .line 789
    .line 790
    :goto_19
    if-nez v8, :cond_1e

    .line 791
    .line 792
    if-eqz v15, :cond_1f

    .line 793
    .line 794
    :cond_1e
    move-object/from16 v50, v7

    .line 795
    .line 796
    goto :goto_1a

    .line 797
    :cond_1f
    invoke-virtual {v0, v2}, Landroidx/compose/ui/platform/b;->A(I)I

    .line 798
    .line 799
    .line 800
    move-result v3

    .line 801
    move-object/from16 v50, v7

    .line 802
    .line 803
    const/16 v7, 0x10

    .line 804
    .line 805
    invoke-virtual {v0, v3, v7}, Landroidx/compose/ui/platform/b;->o(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 806
    .line 807
    .line 808
    move-result-object v3

    .line 809
    invoke-virtual {v3, v4}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    .line 810
    .line 811
    .line 812
    invoke-virtual {v3, v11}, Landroid/view/accessibility/AccessibilityRecord;->setRemovedCount(I)V

    .line 813
    .line 814
    .line 815
    invoke-virtual {v3, v13}, Landroid/view/accessibility/AccessibilityRecord;->setAddedCount(I)V

    .line 816
    .line 817
    .line 818
    invoke-virtual {v3, v1}, Landroid/view/accessibility/AccessibilityRecord;->setBeforeText(Ljava/lang/CharSequence;)V

    .line 819
    .line 820
    .line 821
    invoke-virtual {v3}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 822
    .line 823
    .line 824
    move-result-object v1

    .line 825
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 826
    .line 827
    .line 828
    move v11, v2

    .line 829
    const/16 v7, 0x8

    .line 830
    .line 831
    goto :goto_1b

    .line 832
    :goto_1a
    invoke-virtual {v0, v2}, Landroidx/compose/ui/platform/b;->A(I)I

    .line 833
    .line 834
    .line 835
    move-result v1

    .line 836
    move v3, v2

    .line 837
    invoke-static/range {v23 .. v23}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 838
    .line 839
    .line 840
    move-result-object v2

    .line 841
    move v4, v3

    .line 842
    invoke-static/range {v23 .. v23}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 843
    .line 844
    .line 845
    move-result-object v3

    .line 846
    invoke-static/range {v51 .. v51}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 847
    .line 848
    .line 849
    move-result-object v7

    .line 850
    move v11, v4

    .line 851
    move-object v4, v7

    .line 852
    const/16 v7, 0x8

    .line 853
    .line 854
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/ui/platform/b;->p(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/CharSequence;)Landroid/view/accessibility/AccessibilityEvent;

    .line 855
    .line 856
    .line 857
    move-result-object v3

    .line 858
    :goto_1b
    const-string v1, "android.widget.EditText"

    .line 859
    .line 860
    invoke-virtual {v3, v1}, Landroid/view/accessibility/AccessibilityRecord;->setClassName(Ljava/lang/CharSequence;)V

    .line 861
    .line 862
    .line 863
    invoke-virtual {v0, v3}, Landroidx/compose/ui/platform/b;->C(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 864
    .line 865
    .line 866
    if-nez v8, :cond_20

    .line 867
    .line 868
    if-eqz v15, :cond_21

    .line 869
    .line 870
    :cond_20
    sget-object v1, Lw1/D;->G:Lw1/K;

    .line 871
    .line 872
    invoke-virtual {v14, v1}, Lw1/q;->g(Lw1/K;)Ljava/lang/Object;

    .line 873
    .line 874
    .line 875
    move-result-object v1

    .line 876
    check-cast v1, Lz1/W;

    .line 877
    .line 878
    iget-wide v1, v1, Lz1/W;->a:J

    .line 879
    .line 880
    shr-long v4, v1, v43

    .line 881
    .line 882
    long-to-int v4, v4

    .line 883
    invoke-virtual {v3, v4}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    .line 884
    .line 885
    .line 886
    and-long v1, v1, v48

    .line 887
    .line 888
    long-to-int v1, v1

    .line 889
    invoke-virtual {v3, v1}, Landroid/view/accessibility/AccessibilityRecord;->setToIndex(I)V

    .line 890
    .line 891
    .line 892
    invoke-virtual {v0, v3}, Landroidx/compose/ui/platform/b;->C(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 893
    .line 894
    .line 895
    :cond_21
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 896
    .line 897
    :goto_1c
    move v4, v7

    .line 898
    move v15, v11

    .line 899
    move/from16 v8, v35

    .line 900
    .line 901
    move/from16 v11, v41

    .line 902
    .line 903
    move-object/from16 v2, v45

    .line 904
    .line 905
    goto/16 :goto_2c

    .line 906
    .line 907
    :cond_22
    move v11, v2

    .line 908
    move-object/from16 v45, v5

    .line 909
    .line 910
    move-object/from16 v50, v7

    .line 911
    .line 912
    const/16 v7, 0x8

    .line 913
    .line 914
    invoke-virtual {v0, v11}, Landroidx/compose/ui/platform/b;->A(I)I

    .line 915
    .line 916
    .line 917
    move-result v1

    .line 918
    invoke-static/range {v24 .. v24}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 919
    .line 920
    .line 921
    move-result-object v2

    .line 922
    const/16 v4, 0x800

    .line 923
    .line 924
    invoke-static {v0, v1, v4, v2, v7}, Landroidx/compose/ui/platform/b;->E(Landroidx/compose/ui/platform/b;IILjava/lang/Integer;I)V

    .line 925
    .line 926
    .line 927
    goto :goto_1c

    .line 928
    :cond_23
    move v15, v2

    .line 929
    move-object v2, v5

    .line 930
    move-object/from16 v50, v7

    .line 931
    .line 932
    move/from16 v8, v35

    .line 933
    .line 934
    const/16 v7, 0x8

    .line 935
    .line 936
    sget-object v5, Lw1/D;->G:Lw1/K;

    .line 937
    .line 938
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 939
    .line 940
    .line 941
    move-result v29

    .line 942
    iget v7, v12, Lw1/y;->g:I

    .line 943
    .line 944
    if-eqz v29, :cond_26

    .line 945
    .line 946
    invoke-static {v14, v11}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 947
    .line 948
    .line 949
    move-result-object v1

    .line 950
    check-cast v1, Lz1/c;

    .line 951
    .line 952
    if-eqz v1, :cond_25

    .line 953
    .line 954
    iget-object v1, v1, Lz1/c;->b:Ljava/lang/String;

    .line 955
    .line 956
    if-nez v1, :cond_24

    .line 957
    .line 958
    goto :goto_1d

    .line 959
    :cond_24
    move-object/from16 v45, v1

    .line 960
    .line 961
    :cond_25
    :goto_1d
    invoke-virtual {v14, v5}, Lw1/q;->g(Lw1/K;)Ljava/lang/Object;

    .line 962
    .line 963
    .line 964
    move-result-object v1

    .line 965
    check-cast v1, Lz1/W;

    .line 966
    .line 967
    invoke-virtual {v0, v15}, Landroidx/compose/ui/platform/b;->A(I)I

    .line 968
    .line 969
    .line 970
    move-result v3

    .line 971
    iget-wide v4, v1, Lz1/W;->a:J

    .line 972
    .line 973
    shr-long v0, v4, v43

    .line 974
    .line 975
    long-to-int v0, v0

    .line 976
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 977
    .line 978
    .line 979
    move-result-object v0

    .line 980
    and-long v4, v4, v48

    .line 981
    .line 982
    long-to-int v1, v4

    .line 983
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 984
    .line 985
    .line 986
    move-result-object v1

    .line 987
    invoke-virtual/range {v45 .. v45}, Ljava/lang/String;->length()I

    .line 988
    .line 989
    .line 990
    move-result v4

    .line 991
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 992
    .line 993
    .line 994
    move-result-object v4

    .line 995
    invoke-static/range {v45 .. v45}, Landroidx/compose/ui/platform/b;->P(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 996
    .line 997
    .line 998
    move-result-object v5

    .line 999
    move v11, v3

    .line 1000
    move-object v3, v1

    .line 1001
    move v1, v11

    .line 1002
    move-object/from16 v45, v2

    .line 1003
    .line 1004
    move/from16 v11, v41

    .line 1005
    .line 1006
    move-object v2, v0

    .line 1007
    move-object/from16 v0, p0

    .line 1008
    .line 1009
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/ui/platform/b;->p(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/CharSequence;)Landroid/view/accessibility/AccessibilityEvent;

    .line 1010
    .line 1011
    .line 1012
    move-result-object v1

    .line 1013
    invoke-virtual {v0, v1}, Landroidx/compose/ui/platform/b;->C(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 1014
    .line 1015
    .line 1016
    invoke-virtual {v0, v7}, Landroidx/compose/ui/platform/b;->G(I)V

    .line 1017
    .line 1018
    .line 1019
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1020
    .line 1021
    move-object/from16 v2, v45

    .line 1022
    .line 1023
    goto/16 :goto_e

    .line 1024
    .line 1025
    :cond_26
    move/from16 v11, v41

    .line 1026
    .line 1027
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1028
    .line 1029
    .line 1030
    move-result v5

    .line 1031
    if-nez v5, :cond_38

    .line 1032
    .line 1033
    sget-object v5, Lw1/D;->v:Lw1/K;

    .line 1034
    .line 1035
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1036
    .line 1037
    .line 1038
    move-result v5

    .line 1039
    if-eqz v5, :cond_27

    .line 1040
    .line 1041
    goto/16 :goto_28

    .line 1042
    .line 1043
    :cond_27
    sget-object v1, Lw1/D;->k:Lw1/K;

    .line 1044
    .line 1045
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1046
    .line 1047
    .line 1048
    move-result v1

    .line 1049
    if-eqz v1, :cond_29

    .line 1050
    .line 1051
    const-string v1, "null cannot be cast to non-null type kotlin.Boolean"

    .line 1052
    .line 1053
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1054
    .line 1055
    .line 1056
    check-cast v3, Ljava/lang/Boolean;

    .line 1057
    .line 1058
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1059
    .line 1060
    .line 1061
    move-result v1

    .line 1062
    if-eqz v1, :cond_28

    .line 1063
    .line 1064
    invoke-virtual {v0, v7}, Landroidx/compose/ui/platform/b;->A(I)I

    .line 1065
    .line 1066
    .line 1067
    move-result v1

    .line 1068
    const/16 v4, 0x8

    .line 1069
    .line 1070
    invoke-virtual {v0, v1, v4}, Landroidx/compose/ui/platform/b;->o(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 1071
    .line 1072
    .line 1073
    move-result-object v1

    .line 1074
    invoke-virtual {v0, v1}, Landroidx/compose/ui/platform/b;->C(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 1075
    .line 1076
    .line 1077
    goto :goto_1e

    .line 1078
    :cond_28
    const/16 v4, 0x8

    .line 1079
    .line 1080
    :goto_1e
    invoke-virtual {v0, v7}, Landroidx/compose/ui/platform/b;->A(I)I

    .line 1081
    .line 1082
    .line 1083
    move-result v1

    .line 1084
    invoke-static/range {v23 .. v23}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1085
    .line 1086
    .line 1087
    move-result-object v3

    .line 1088
    const/16 v5, 0x800

    .line 1089
    .line 1090
    invoke-static {v0, v1, v5, v3, v4}, Landroidx/compose/ui/platform/b;->E(Landroidx/compose/ui/platform/b;IILjava/lang/Integer;I)V

    .line 1091
    .line 1092
    .line 1093
    goto/16 :goto_2c

    .line 1094
    .line 1095
    :cond_29
    sget-object v1, Lw1/p;->x:Lw1/K;

    .line 1096
    .line 1097
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1098
    .line 1099
    .line 1100
    move-result v5

    .line 1101
    if-eqz v5, :cond_30

    .line 1102
    .line 1103
    invoke-virtual {v14, v1}, Lw1/q;->g(Lw1/K;)Ljava/lang/Object;

    .line 1104
    .line 1105
    .line 1106
    move-result-object v3

    .line 1107
    check-cast v3, Ljava/util/List;

    .line 1108
    .line 1109
    invoke-static {v2, v1}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1110
    .line 1111
    .line 1112
    move-result-object v1

    .line 1113
    check-cast v1, Ljava/util/List;

    .line 1114
    .line 1115
    if-eqz v1, :cond_2d

    .line 1116
    .line 1117
    new-instance v4, Ljava/util/LinkedHashSet;

    .line 1118
    .line 1119
    invoke-direct {v4}, Ljava/util/LinkedHashSet;-><init>()V

    .line 1120
    .line 1121
    .line 1122
    move-object v5, v3

    .line 1123
    check-cast v5, Ljava/util/Collection;

    .line 1124
    .line 1125
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 1126
    .line 1127
    .line 1128
    move-result v5

    .line 1129
    move/from16 v7, v23

    .line 1130
    .line 1131
    :goto_1f
    if-ge v7, v5, :cond_2a

    .line 1132
    .line 1133
    invoke-interface {v3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1134
    .line 1135
    .line 1136
    move-result-object v13

    .line 1137
    check-cast v13, Lw1/g;

    .line 1138
    .line 1139
    iget-object v13, v13, Lw1/g;->a:Ljava/lang/String;

    .line 1140
    .line 1141
    invoke-interface {v4, v13}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 1142
    .line 1143
    .line 1144
    const/16 v28, 0x1

    .line 1145
    .line 1146
    add-int/lit8 v7, v7, 0x1

    .line 1147
    .line 1148
    goto :goto_1f

    .line 1149
    :cond_2a
    new-instance v3, Ljava/util/LinkedHashSet;

    .line 1150
    .line 1151
    invoke-direct {v3}, Ljava/util/LinkedHashSet;-><init>()V

    .line 1152
    .line 1153
    .line 1154
    move-object v5, v1

    .line 1155
    check-cast v5, Ljava/util/Collection;

    .line 1156
    .line 1157
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 1158
    .line 1159
    .line 1160
    move-result v5

    .line 1161
    move/from16 v7, v23

    .line 1162
    .line 1163
    :goto_20
    if-ge v7, v5, :cond_2b

    .line 1164
    .line 1165
    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1166
    .line 1167
    .line 1168
    move-result-object v13

    .line 1169
    check-cast v13, Lw1/g;

    .line 1170
    .line 1171
    iget-object v13, v13, Lw1/g;->a:Ljava/lang/String;

    .line 1172
    .line 1173
    invoke-interface {v3, v13}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 1174
    .line 1175
    .line 1176
    const/16 v28, 0x1

    .line 1177
    .line 1178
    add-int/lit8 v7, v7, 0x1

    .line 1179
    .line 1180
    goto :goto_20

    .line 1181
    :cond_2b
    invoke-interface {v4, v3}, Ljava/util/Set;->containsAll(Ljava/util/Collection;)Z

    .line 1182
    .line 1183
    .line 1184
    move-result v1

    .line 1185
    if-eqz v1, :cond_2e

    .line 1186
    .line 1187
    invoke-interface {v3, v4}, Ljava/util/Set;->containsAll(Ljava/util/Collection;)Z

    .line 1188
    .line 1189
    .line 1190
    move-result v1

    .line 1191
    if-nez v1, :cond_2c

    .line 1192
    .line 1193
    goto :goto_21

    .line 1194
    :cond_2c
    move/from16 v1, v23

    .line 1195
    .line 1196
    goto :goto_22

    .line 1197
    :cond_2d
    check-cast v3, Ljava/util/Collection;

    .line 1198
    .line 1199
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 1200
    .line 1201
    .line 1202
    move-result v1

    .line 1203
    if-nez v1, :cond_2f

    .line 1204
    .line 1205
    :cond_2e
    :goto_21
    const/4 v1, 0x1

    .line 1206
    goto :goto_22

    .line 1207
    :cond_2f
    move/from16 v1, v34

    .line 1208
    .line 1209
    :goto_22
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1210
    .line 1211
    :goto_23
    move/from16 v34, v1

    .line 1212
    .line 1213
    goto/16 :goto_e

    .line 1214
    .line 1215
    :cond_30
    instance-of v1, v3, Lw1/a;

    .line 1216
    .line 1217
    if-eqz v1, :cond_36

    .line 1218
    .line 1219
    check-cast v3, Lw1/a;

    .line 1220
    .line 1221
    invoke-static {v2, v4}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1222
    .line 1223
    .line 1224
    move-result-object v1

    .line 1225
    if-ne v3, v1, :cond_31

    .line 1226
    .line 1227
    goto :goto_25

    .line 1228
    :cond_31
    instance-of v4, v1, Lw1/a;

    .line 1229
    .line 1230
    if-nez v4, :cond_32

    .line 1231
    .line 1232
    goto :goto_24

    .line 1233
    :cond_32
    iget-object v4, v3, Lw1/a;->a:Ljava/lang/String;

    .line 1234
    .line 1235
    check-cast v1, Lw1/a;

    .line 1236
    .line 1237
    iget-object v5, v1, Lw1/a;->a:Ljava/lang/String;

    .line 1238
    .line 1239
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1240
    .line 1241
    .line 1242
    move-result v4

    .line 1243
    if-nez v4, :cond_33

    .line 1244
    .line 1245
    goto :goto_24

    .line 1246
    :cond_33
    iget-object v1, v1, Lw1/a;->b:Lai/f;

    .line 1247
    .line 1248
    iget-object v3, v3, Lw1/a;->b:Lai/f;

    .line 1249
    .line 1250
    if-nez v3, :cond_34

    .line 1251
    .line 1252
    if-eqz v1, :cond_34

    .line 1253
    .line 1254
    goto :goto_24

    .line 1255
    :cond_34
    if-eqz v3, :cond_35

    .line 1256
    .line 1257
    if-nez v1, :cond_35

    .line 1258
    .line 1259
    :goto_24
    move/from16 v1, v23

    .line 1260
    .line 1261
    goto :goto_26

    .line 1262
    :cond_35
    :goto_25
    const/4 v1, 0x1

    .line 1263
    :goto_26
    if-nez v1, :cond_37

    .line 1264
    .line 1265
    :cond_36
    const/4 v1, 0x1

    .line 1266
    goto :goto_27

    .line 1267
    :cond_37
    move/from16 v1, v23

    .line 1268
    .line 1269
    :goto_27
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1270
    .line 1271
    goto :goto_23

    .line 1272
    :cond_38
    :goto_28
    invoke-virtual {v0, v13}, Landroidx/compose/ui/platform/b;->w(Lo1/E;)V

    .line 1273
    .line 1274
    .line 1275
    invoke-static {v15, v9}, Lp1/Y0;->a(ILjava/util/ArrayList;)Lp1/W0;

    .line 1276
    .line 1277
    .line 1278
    move-result-object v3

    .line 1279
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 1280
    .line 1281
    .line 1282
    invoke-static {v14, v1}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1283
    .line 1284
    .line 1285
    move-result-object v1

    .line 1286
    check-cast v1, Lw1/n;

    .line 1287
    .line 1288
    iput-object v1, v3, Lp1/W0;->e:Lw1/n;

    .line 1289
    .line 1290
    sget-object v1, Lw1/D;->v:Lw1/K;

    .line 1291
    .line 1292
    invoke-static {v14, v1}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1293
    .line 1294
    .line 1295
    move-result-object v1

    .line 1296
    check-cast v1, Lw1/n;

    .line 1297
    .line 1298
    iput-object v1, v3, Lp1/W0;->f:Lw1/n;

    .line 1299
    .line 1300
    iget-object v1, v3, Lp1/W0;->b:Ljava/util/ArrayList;

    .line 1301
    .line 1302
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 1303
    .line 1304
    .line 1305
    move-result v1

    .line 1306
    if-nez v1, :cond_39

    .line 1307
    .line 1308
    goto :goto_29

    .line 1309
    :cond_39
    iget-object v1, v0, Landroidx/compose/ui/platform/b;->d:Landroidx/compose/ui/platform/a;

    .line 1310
    .line 1311
    invoke-virtual {v1}, Landroidx/compose/ui/platform/a;->getSnapshotObserver()Lo1/A0;

    .line 1312
    .line 1313
    .line 1314
    move-result-object v1

    .line 1315
    new-instance v4, Lp1/u;

    .line 1316
    .line 1317
    invoke-direct {v4, v3, v0}, Lp1/u;-><init>(Lp1/W0;Landroidx/compose/ui/platform/b;)V

    .line 1318
    .line 1319
    .line 1320
    iget-object v1, v1, Lo1/A0;->a:LM0/t;

    .line 1321
    .line 1322
    iget-object v5, v0, Landroidx/compose/ui/platform/b;->p0:Landroidx/compose/ui/platform/b$h;

    .line 1323
    .line 1324
    invoke-virtual {v1, v3, v5, v4}, LM0/t;->c(Ljava/lang/Object;Loi/l;Loi/a;)V

    .line 1325
    .line 1326
    .line 1327
    :goto_29
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1328
    .line 1329
    goto/16 :goto_e

    .line 1330
    .line 1331
    :goto_2a
    invoke-virtual {v0, v15}, Landroidx/compose/ui/platform/b;->A(I)I

    .line 1332
    .line 1333
    .line 1334
    move-result v1

    .line 1335
    invoke-static/range {v43 .. v43}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1336
    .line 1337
    .line 1338
    move-result-object v3

    .line 1339
    const/16 v4, 0x8

    .line 1340
    .line 1341
    const/16 v5, 0x800

    .line 1342
    .line 1343
    invoke-static {v0, v1, v5, v3, v4}, Landroidx/compose/ui/platform/b;->E(Landroidx/compose/ui/platform/b;IILjava/lang/Integer;I)V

    .line 1344
    .line 1345
    .line 1346
    invoke-virtual {v0, v15}, Landroidx/compose/ui/platform/b;->A(I)I

    .line 1347
    .line 1348
    .line 1349
    move-result v1

    .line 1350
    invoke-static/range {v23 .. v23}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1351
    .line 1352
    .line 1353
    move-result-object v3

    .line 1354
    invoke-static {v0, v1, v5, v3, v4}, Landroidx/compose/ui/platform/b;->E(Landroidx/compose/ui/platform/b;IILjava/lang/Integer;I)V

    .line 1355
    .line 1356
    .line 1357
    goto :goto_2c

    .line 1358
    :cond_3a
    move-object/from16 v50, v7

    .line 1359
    .line 1360
    move-object/from16 v44, v8

    .line 1361
    .line 1362
    move/from16 v42, v11

    .line 1363
    .line 1364
    move/from16 v46, v13

    .line 1365
    .line 1366
    move/from16 v47, v15

    .line 1367
    .line 1368
    move/from16 v4, v29

    .line 1369
    .line 1370
    move/from16 v8, v35

    .line 1371
    .line 1372
    const/16 v27, 0x0

    .line 1373
    .line 1374
    move v11, v1

    .line 1375
    :goto_2b
    move v15, v2

    .line 1376
    move-object v2, v5

    .line 1377
    :goto_2c
    shr-long v39, v39, v4

    .line 1378
    .line 1379
    const/16 v28, 0x1

    .line 1380
    .line 1381
    add-int/lit8 v1, v42, 0x1

    .line 1382
    .line 1383
    move v5, v11

    .line 1384
    move v11, v1

    .line 1385
    move v1, v5

    .line 1386
    move-object v5, v2

    .line 1387
    move/from16 v29, v4

    .line 1388
    .line 1389
    move/from16 v35, v8

    .line 1390
    .line 1391
    move v2, v15

    .line 1392
    move-object/from16 v8, v44

    .line 1393
    .line 1394
    move/from16 v13, v46

    .line 1395
    .line 1396
    move/from16 v15, v47

    .line 1397
    .line 1398
    move-object/from16 v7, v50

    .line 1399
    .line 1400
    goto/16 :goto_4

    .line 1401
    .line 1402
    :cond_3b
    move v11, v1

    .line 1403
    move-object/from16 v50, v7

    .line 1404
    .line 1405
    move-object/from16 v44, v8

    .line 1406
    .line 1407
    move/from16 v46, v13

    .line 1408
    .line 1409
    move/from16 v47, v15

    .line 1410
    .line 1411
    move/from16 v4, v29

    .line 1412
    .line 1413
    move/from16 v8, v35

    .line 1414
    .line 1415
    const/16 v27, 0x0

    .line 1416
    .line 1417
    const/16 v28, 0x1

    .line 1418
    .line 1419
    move v15, v2

    .line 1420
    move-object v2, v5

    .line 1421
    if-ne v10, v4, :cond_3e

    .line 1422
    .line 1423
    goto :goto_2d

    .line 1424
    :cond_3c
    move v11, v1

    .line 1425
    move-object/from16 v50, v7

    .line 1426
    .line 1427
    move-object/from16 v44, v8

    .line 1428
    .line 1429
    move/from16 v46, v13

    .line 1430
    .line 1431
    move/from16 v47, v15

    .line 1432
    .line 1433
    move/from16 v8, v35

    .line 1434
    .line 1435
    const/16 v27, 0x0

    .line 1436
    .line 1437
    const/16 v28, 0x1

    .line 1438
    .line 1439
    move v15, v2

    .line 1440
    move-object v2, v5

    .line 1441
    :goto_2d
    if-eq v6, v11, :cond_3e

    .line 1442
    .line 1443
    add-int/lit8 v6, v6, 0x1

    .line 1444
    .line 1445
    move-object v5, v2

    .line 1446
    move/from16 v35, v8

    .line 1447
    .line 1448
    move v1, v11

    .line 1449
    move v2, v15

    .line 1450
    move-object/from16 v10, v37

    .line 1451
    .line 1452
    move-object/from16 v11, v38

    .line 1453
    .line 1454
    move-object/from16 v8, v44

    .line 1455
    .line 1456
    move/from16 v13, v46

    .line 1457
    .line 1458
    move/from16 v15, v47

    .line 1459
    .line 1460
    move-object/from16 v7, v50

    .line 1461
    .line 1462
    const/16 v29, 0x8

    .line 1463
    .line 1464
    goto/16 :goto_3

    .line 1465
    .line 1466
    :cond_3d
    move-object/from16 v44, v8

    .line 1467
    .line 1468
    move-object/from16 v37, v10

    .line 1469
    .line 1470
    move-object/from16 v38, v11

    .line 1471
    .line 1472
    move/from16 v46, v13

    .line 1473
    .line 1474
    move/from16 v47, v15

    .line 1475
    .line 1476
    move v15, v2

    .line 1477
    move v8, v3

    .line 1478
    move-object v2, v5

    .line 1479
    move/from16 v34, v23

    .line 1480
    .line 1481
    :cond_3e
    if-nez v34, :cond_41

    .line 1482
    .line 1483
    invoke-virtual {v2}, Lw1/q;->iterator()Ljava/util/Iterator;

    .line 1484
    .line 1485
    .line 1486
    move-result-object v1

    .line 1487
    :cond_3f
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1488
    .line 1489
    .line 1490
    move-result v2

    .line 1491
    if-eqz v2, :cond_40

    .line 1492
    .line 1493
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1494
    .line 1495
    .line 1496
    move-result-object v2

    .line 1497
    check-cast v2, Ljava/util/Map$Entry;

    .line 1498
    .line 1499
    invoke-virtual {v12}, Lw1/y;->k()Lw1/q;

    .line 1500
    .line 1501
    .line 1502
    move-result-object v3

    .line 1503
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 1504
    .line 1505
    .line 1506
    move-result-object v2

    .line 1507
    check-cast v2, Lw1/K;

    .line 1508
    .line 1509
    iget-object v3, v3, Lw1/q;->a:LF/K;

    .line 1510
    .line 1511
    invoke-virtual {v3, v2}, LF/V;->b(Ljava/lang/Object;)Z

    .line 1512
    .line 1513
    .line 1514
    move-result v2

    .line 1515
    if-nez v2, :cond_3f

    .line 1516
    .line 1517
    const/4 v1, 0x1

    .line 1518
    goto :goto_2e

    .line 1519
    :cond_40
    move/from16 v1, v23

    .line 1520
    .line 1521
    :goto_2e
    move/from16 v34, v1

    .line 1522
    .line 1523
    :cond_41
    if-eqz v34, :cond_42

    .line 1524
    .line 1525
    invoke-virtual {v0, v15}, Landroidx/compose/ui/platform/b;->A(I)I

    .line 1526
    .line 1527
    .line 1528
    move-result v1

    .line 1529
    invoke-static/range {v23 .. v23}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1530
    .line 1531
    .line 1532
    move-result-object v2

    .line 1533
    const/16 v4, 0x8

    .line 1534
    .line 1535
    const/16 v5, 0x800

    .line 1536
    .line 1537
    invoke-static {v0, v1, v5, v2, v4}, Landroidx/compose/ui/platform/b;->E(Landroidx/compose/ui/platform/b;IILjava/lang/Integer;I)V

    .line 1538
    .line 1539
    .line 1540
    goto :goto_30

    .line 1541
    :cond_42
    const/16 v4, 0x8

    .line 1542
    .line 1543
    goto :goto_30

    .line 1544
    :cond_43
    const-string v0, "no value for specified key"

    .line 1545
    .line 1546
    invoke-static {v0}, LJ3/f;->a(Ljava/lang/String;)Lai/h;

    .line 1547
    .line 1548
    .line 1549
    move-result-object v0

    .line 1550
    throw v0

    .line 1551
    :cond_44
    :goto_2f
    move/from16 v31, v1

    .line 1552
    .line 1553
    move-object/from16 v44, v8

    .line 1554
    .line 1555
    move-object/from16 v37, v10

    .line 1556
    .line 1557
    move-object/from16 v38, v11

    .line 1558
    .line 1559
    move/from16 v24, v12

    .line 1560
    .line 1561
    move/from16 v46, v13

    .line 1562
    .line 1563
    move/from16 v47, v15

    .line 1564
    .line 1565
    const/16 v23, 0x0

    .line 1566
    .line 1567
    move v8, v3

    .line 1568
    :goto_30
    shr-long v19, v19, v4

    .line 1569
    .line 1570
    const/16 v28, 0x1

    .line 1571
    .line 1572
    add-int/lit8 v1, v31, 0x1

    .line 1573
    .line 1574
    move-object/from16 v6, p1

    .line 1575
    .line 1576
    move v3, v8

    .line 1577
    move/from16 v12, v24

    .line 1578
    .line 1579
    move-object/from16 v10, v37

    .line 1580
    .line 1581
    move-object/from16 v11, v38

    .line 1582
    .line 1583
    move-object/from16 v8, v44

    .line 1584
    .line 1585
    move/from16 v13, v46

    .line 1586
    .line 1587
    move/from16 v15, v47

    .line 1588
    .line 1589
    goto/16 :goto_1

    .line 1590
    .line 1591
    :cond_45
    move-object/from16 v44, v8

    .line 1592
    .line 1593
    move-object/from16 v37, v10

    .line 1594
    .line 1595
    move-object/from16 v38, v11

    .line 1596
    .line 1597
    move/from16 v24, v12

    .line 1598
    .line 1599
    move/from16 v46, v13

    .line 1600
    .line 1601
    move/from16 v47, v15

    .line 1602
    .line 1603
    const/16 v23, 0x0

    .line 1604
    .line 1605
    const/16 v28, 0x1

    .line 1606
    .line 1607
    move v8, v3

    .line 1608
    if-ne v8, v4, :cond_47

    .line 1609
    .line 1610
    move/from16 v1, v46

    .line 1611
    .line 1612
    move/from16 v14, v47

    .line 1613
    .line 1614
    goto :goto_31

    .line 1615
    :cond_46
    move-object/from16 v44, v8

    .line 1616
    .line 1617
    move-object/from16 v37, v10

    .line 1618
    .line 1619
    move-object/from16 v38, v11

    .line 1620
    .line 1621
    move/from16 v24, v12

    .line 1622
    .line 1623
    const/16 v23, 0x0

    .line 1624
    .line 1625
    const/16 v28, 0x1

    .line 1626
    .line 1627
    move v1, v13

    .line 1628
    move v14, v15

    .line 1629
    :goto_31
    if-eq v14, v1, :cond_47

    .line 1630
    .line 1631
    add-int/lit8 v15, v14, 0x1

    .line 1632
    .line 1633
    move-object/from16 v6, p1

    .line 1634
    .line 1635
    move v13, v1

    .line 1636
    move/from16 v12, v24

    .line 1637
    .line 1638
    move-object/from16 v10, v37

    .line 1639
    .line 1640
    move-object/from16 v11, v38

    .line 1641
    .line 1642
    move-object/from16 v8, v44

    .line 1643
    .line 1644
    goto/16 :goto_0

    .line 1645
    .line 1646
    :cond_47
    return-void
.end method

.method public final I(Lo1/E;LF/C;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lo1/E;->b()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/platform/b;->d:Landroidx/compose/ui/platform/a;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/platform/a;->getAndroidViewsHandler$ui()Lp1/X;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lp1/X;->getLayoutNodeToHolder()Ljava/util/HashMap;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    iget-object v0, p1, Lo1/E;->i0:Lo1/b0;

    .line 26
    .line 27
    const/16 v1, 0x8

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Lo1/b0;->d(I)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    sget-object v0, Landroidx/compose/ui/platform/b$j;->a:Landroidx/compose/ui/platform/b$j;

    .line 37
    .line 38
    invoke-static {p1, v0}, Lp1/v;->c(Lo1/E;Loi/l;)Lo1/E;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    :goto_0
    if-eqz p1, :cond_6

    .line 43
    .line 44
    invoke-virtual {p1}, Lo1/E;->u()Lw1/q;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-nez v0, :cond_3

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_3
    iget-boolean v0, v0, Lw1/q;->c:Z

    .line 52
    .line 53
    if-nez v0, :cond_4

    .line 54
    .line 55
    sget-object v0, Landroidx/compose/ui/platform/b$i;->a:Landroidx/compose/ui/platform/b$i;

    .line 56
    .line 57
    invoke-static {p1, v0}, Lp1/v;->c(Lo1/E;Loi/l;)Lo1/E;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    if-eqz v0, :cond_4

    .line 62
    .line 63
    move-object p1, v0

    .line 64
    :cond_4
    iget p1, p1, Lo1/E;->b:I

    .line 65
    .line 66
    invoke-virtual {p2, p1}, LF/C;->b(I)Z

    .line 67
    .line 68
    .line 69
    move-result p2

    .line 70
    if-nez p2, :cond_5

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_5
    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/b;->A(I)I

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    const/4 p2, 0x1

    .line 78
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    const/16 v0, 0x800

    .line 83
    .line 84
    invoke-static {p0, p1, v0, p2, v1}, Landroidx/compose/ui/platform/b;->E(Landroidx/compose/ui/platform/b;IILjava/lang/Integer;I)V

    .line 85
    .line 86
    .line 87
    :cond_6
    :goto_1
    return-void
.end method

.method public final J(Lo1/E;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lo1/E;->b()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/platform/b;->d:Landroidx/compose/ui/platform/a;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/platform/a;->getAndroidViewsHandler$ui()Lp1/X;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lp1/X;->getLayoutNodeToHolder()Ljava/util/HashMap;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget p1, p1, Lo1/E;->b:I

    .line 26
    .line 27
    iget-object v0, p0, Landroidx/compose/ui/platform/b;->Q:LF/B;

    .line 28
    .line 29
    invoke-virtual {v0, p1}, LF/k;->b(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Lw1/n;

    .line 34
    .line 35
    iget-object v1, p0, Landroidx/compose/ui/platform/b;->T:LF/B;

    .line 36
    .line 37
    invoke-virtual {v1, p1}, LF/k;->b(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Lw1/n;

    .line 42
    .line 43
    if-nez v0, :cond_2

    .line 44
    .line 45
    if-nez v1, :cond_2

    .line 46
    .line 47
    :goto_0
    return-void

    .line 48
    :cond_2
    const/16 v2, 0x1000

    .line 49
    .line 50
    invoke-virtual {p0, p1, v2}, Landroidx/compose/ui/platform/b;->o(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    if-eqz v0, :cond_3

    .line 55
    .line 56
    iget-object v2, v0, Lw1/n;->a:Loi/a;

    .line 57
    .line 58
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    check-cast v2, Ljava/lang/Number;

    .line 63
    .line 64
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    float-to-int v2, v2

    .line 69
    invoke-virtual {p1, v2}, Landroid/view/accessibility/AccessibilityRecord;->setScrollX(I)V

    .line 70
    .line 71
    .line 72
    iget-object v0, v0, Lw1/n;->b:Loi/a;

    .line 73
    .line 74
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    check-cast v0, Ljava/lang/Number;

    .line 79
    .line 80
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    float-to-int v0, v0

    .line 85
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setMaxScrollX(I)V

    .line 86
    .line 87
    .line 88
    :cond_3
    if-eqz v1, :cond_4

    .line 89
    .line 90
    iget-object v0, v1, Lw1/n;->a:Loi/a;

    .line 91
    .line 92
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    check-cast v0, Ljava/lang/Number;

    .line 97
    .line 98
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    float-to-int v0, v0

    .line 103
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setScrollY(I)V

    .line 104
    .line 105
    .line 106
    iget-object v0, v1, Lw1/n;->b:Loi/a;

    .line 107
    .line 108
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    check-cast v0, Ljava/lang/Number;

    .line 113
    .line 114
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    float-to-int v0, v0

    .line 119
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setMaxScrollY(I)V

    .line 120
    .line 121
    .line 122
    :cond_4
    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/b;->C(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 123
    .line 124
    .line 125
    return-void
.end method

.method public final K(Lw1/y;IIZ)Z
    .locals 9

    .line 1
    iget-object v0, p1, Lw1/y;->d:Lw1/q;

    .line 2
    .line 3
    sget-object v1, Lw1/p;->j:Lw1/K;

    .line 4
    .line 5
    iget-object v0, v0, Lw1/q;->a:LF/K;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, LF/V;->b(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-static {p1}, Lp1/v;->a(Lw1/y;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget-object p0, p1, Lw1/y;->d:Lw1/q;

    .line 21
    .line 22
    invoke-virtual {p0, v1}, Lw1/q;->g(Lw1/K;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    check-cast p0, Lw1/a;

    .line 27
    .line 28
    iget-object p0, p0, Lw1/a;->b:Lai/f;

    .line 29
    .line 30
    check-cast p0, Loi/q;

    .line 31
    .line 32
    if-eqz p0, :cond_2

    .line 33
    .line 34
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-static {p4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 43
    .line 44
    .line 45
    move-result-object p3

    .line 46
    invoke-interface {p0, p1, p2, p3}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    check-cast p0, Ljava/lang/Boolean;

    .line 51
    .line 52
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    return p0

    .line 57
    :cond_0
    if-ne p2, p3, :cond_1

    .line 58
    .line 59
    iget p4, p0, Landroidx/compose/ui/platform/b;->W:I

    .line 60
    .line 61
    if-ne p3, p4, :cond_1

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    invoke-static {p1}, Landroidx/compose/ui/platform/b;->t(Lw1/y;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v8

    .line 68
    if-nez v8, :cond_3

    .line 69
    .line 70
    :cond_2
    :goto_0
    return v2

    .line 71
    :cond_3
    if-ltz p2, :cond_4

    .line 72
    .line 73
    if-ne p2, p3, :cond_4

    .line 74
    .line 75
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 76
    .line 77
    .line 78
    move-result p4

    .line 79
    if-gt p3, p4, :cond_4

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_4
    const/4 p2, -0x1

    .line 83
    :goto_1
    iput p2, p0, Landroidx/compose/ui/platform/b;->W:I

    .line 84
    .line 85
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 86
    .line 87
    .line 88
    move-result p2

    .line 89
    const/4 p3, 0x1

    .line 90
    if-lez p2, :cond_5

    .line 91
    .line 92
    move v2, p3

    .line 93
    :cond_5
    iget p1, p1, Lw1/y;->g:I

    .line 94
    .line 95
    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/b;->A(I)I

    .line 96
    .line 97
    .line 98
    move-result v4

    .line 99
    const/4 p2, 0x0

    .line 100
    if-eqz v2, :cond_6

    .line 101
    .line 102
    iget p4, p0, Landroidx/compose/ui/platform/b;->W:I

    .line 103
    .line 104
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 105
    .line 106
    .line 107
    move-result-object p4

    .line 108
    move-object v5, p4

    .line 109
    goto :goto_2

    .line 110
    :cond_6
    move-object v5, p2

    .line 111
    :goto_2
    if-eqz v2, :cond_7

    .line 112
    .line 113
    iget p4, p0, Landroidx/compose/ui/platform/b;->W:I

    .line 114
    .line 115
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 116
    .line 117
    .line 118
    move-result-object p4

    .line 119
    move-object v6, p4

    .line 120
    goto :goto_3

    .line 121
    :cond_7
    move-object v6, p2

    .line 122
    :goto_3
    if-eqz v2, :cond_8

    .line 123
    .line 124
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 125
    .line 126
    .line 127
    move-result p2

    .line 128
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 129
    .line 130
    .line 131
    move-result-object p2

    .line 132
    :cond_8
    move-object v3, p0

    .line 133
    move-object v7, p2

    .line 134
    invoke-virtual/range {v3 .. v8}, Landroidx/compose/ui/platform/b;->p(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/CharSequence;)Landroid/view/accessibility/AccessibilityEvent;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    invoke-virtual {v3, p0}, Landroidx/compose/ui/platform/b;->C(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 139
    .line 140
    .line 141
    invoke-virtual {v3, p1}, Landroidx/compose/ui/platform/b;->G(I)V

    .line 142
    .line 143
    .line 144
    return p3
.end method

.method public final M(FFFF)Landroid/graphics/Rect;
    .locals 7

    .line 1
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    int-to-long v0, p1

    .line 6
    invoke-static {p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    int-to-long p1, p1

    .line 11
    const/16 v2, 0x20

    .line 12
    .line 13
    shl-long/2addr v0, v2

    .line 14
    const-wide v3, 0xffffffffL

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    and-long/2addr p1, v3

    .line 20
    or-long/2addr p1, v0

    .line 21
    iget-object p0, p0, Landroidx/compose/ui/platform/b;->d:Landroidx/compose/ui/platform/a;

    .line 22
    .line 23
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/platform/a;->w(J)J

    .line 24
    .line 25
    .line 26
    move-result-wide p1

    .line 27
    invoke-static {p3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 28
    .line 29
    .line 30
    move-result p3

    .line 31
    int-to-long v0, p3

    .line 32
    invoke-static {p4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 33
    .line 34
    .line 35
    move-result p3

    .line 36
    int-to-long p3, p3

    .line 37
    shl-long/2addr v0, v2

    .line 38
    and-long/2addr p3, v3

    .line 39
    or-long/2addr p3, v0

    .line 40
    invoke-virtual {p0, p3, p4}, Landroidx/compose/ui/platform/a;->w(J)J

    .line 41
    .line 42
    .line 43
    move-result-wide p3

    .line 44
    new-instance p0, Landroid/graphics/Rect;

    .line 45
    .line 46
    shr-long v0, p1, v2

    .line 47
    .line 48
    long-to-int v0, v0

    .line 49
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    shr-long v5, p3, v2

    .line 54
    .line 55
    long-to-int v2, v5

    .line 56
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    invoke-static {v1, v5}, Ljava/lang/Math;->min(FF)F

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    float-to-double v5, v1

    .line 65
    invoke-static {v5, v6}, Ljava/lang/Math;->floor(D)D

    .line 66
    .line 67
    .line 68
    move-result-wide v5

    .line 69
    double-to-float v1, v5

    .line 70
    float-to-int v1, v1

    .line 71
    and-long/2addr p1, v3

    .line 72
    long-to-int p1, p1

    .line 73
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 74
    .line 75
    .line 76
    move-result p2

    .line 77
    and-long/2addr p3, v3

    .line 78
    long-to-int p3, p3

    .line 79
    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 80
    .line 81
    .line 82
    move-result p4

    .line 83
    invoke-static {p2, p4}, Ljava/lang/Math;->min(FF)F

    .line 84
    .line 85
    .line 86
    move-result p2

    .line 87
    float-to-double v3, p2

    .line 88
    invoke-static {v3, v4}, Ljava/lang/Math;->floor(D)D

    .line 89
    .line 90
    .line 91
    move-result-wide v3

    .line 92
    double-to-float p2, v3

    .line 93
    float-to-int p2, p2

    .line 94
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 95
    .line 96
    .line 97
    move-result p4

    .line 98
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    invoke-static {p4, v0}, Ljava/lang/Math;->max(FF)F

    .line 103
    .line 104
    .line 105
    move-result p4

    .line 106
    float-to-double v2, p4

    .line 107
    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    .line 108
    .line 109
    .line 110
    move-result-wide v2

    .line 111
    double-to-float p4, v2

    .line 112
    float-to-int p4, p4

    .line 113
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 114
    .line 115
    .line 116
    move-result p1

    .line 117
    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 118
    .line 119
    .line 120
    move-result p3

    .line 121
    invoke-static {p1, p3}, Ljava/lang/Math;->max(FF)F

    .line 122
    .line 123
    .line 124
    move-result p1

    .line 125
    float-to-double v2, p1

    .line 126
    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    .line 127
    .line 128
    .line 129
    move-result-wide v2

    .line 130
    double-to-float p1, v2

    .line 131
    float-to-int p1, p1

    .line 132
    invoke-direct {p0, v1, p2, p4, p1}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 133
    .line 134
    .line 135
    return-object p0
.end method

.method public final Q()V
    .locals 31

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, LF/C;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, v2}, LF/C;-><init>(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v3, v0, Landroidx/compose/ui/platform/b;->d0:LF/C;

    .line 10
    .line 11
    iget-object v4, v3, LF/m;->b:[I

    .line 12
    .line 13
    iget-object v5, v3, LF/m;->a:[J

    .line 14
    .line 15
    array-length v6, v5

    .line 16
    add-int/lit8 v6, v6, -0x2

    .line 17
    .line 18
    iget-object v7, v0, Landroidx/compose/ui/platform/b;->j0:LF/B;

    .line 19
    .line 20
    const/4 v13, 0x7

    .line 21
    const-wide v14, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    const/16 v2, 0x8

    .line 27
    .line 28
    if-ltz v6, :cond_7

    .line 29
    .line 30
    const/4 v8, 0x0

    .line 31
    const-wide/16 v17, 0x80

    .line 32
    .line 33
    :goto_0
    aget-wide v9, v5, v8

    .line 34
    .line 35
    const-wide/16 v19, 0xff

    .line 36
    .line 37
    not-long v11, v9

    .line 38
    shl-long/2addr v11, v13

    .line 39
    and-long/2addr v11, v9

    .line 40
    and-long/2addr v11, v14

    .line 41
    cmp-long v11, v11, v14

    .line 42
    .line 43
    if-eqz v11, :cond_6

    .line 44
    .line 45
    sub-int v11, v8, v6

    .line 46
    .line 47
    not-int v11, v11

    .line 48
    ushr-int/lit8 v11, v11, 0x1f

    .line 49
    .line 50
    rsub-int/lit8 v11, v11, 0x8

    .line 51
    .line 52
    const/4 v12, 0x0

    .line 53
    :goto_1
    if-ge v12, v11, :cond_5

    .line 54
    .line 55
    and-long v21, v9, v19

    .line 56
    .line 57
    cmp-long v21, v21, v17

    .line 58
    .line 59
    if-gez v21, :cond_3

    .line 60
    .line 61
    shl-int/lit8 v21, v8, 0x3

    .line 62
    .line 63
    add-int v21, v21, v12

    .line 64
    .line 65
    move/from16 v22, v13

    .line 66
    .line 67
    aget v13, v4, v21

    .line 68
    .line 69
    move-wide/from16 v23, v14

    .line 70
    .line 71
    invoke-virtual {v0}, Landroidx/compose/ui/platform/b;->s()LF/k;

    .line 72
    .line 73
    .line 74
    move-result-object v14

    .line 75
    invoke-virtual {v14, v13}, LF/k;->b(I)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v14

    .line 79
    check-cast v14, Lw1/A;

    .line 80
    .line 81
    if-eqz v14, :cond_0

    .line 82
    .line 83
    iget-object v14, v14, Lw1/A;->a:Lw1/y;

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_0
    const/4 v14, 0x0

    .line 87
    :goto_2
    if-eqz v14, :cond_1

    .line 88
    .line 89
    sget-object v15, Lw1/D;->d:Lw1/K;

    .line 90
    .line 91
    iget-object v14, v14, Lw1/y;->d:Lw1/q;

    .line 92
    .line 93
    iget-object v14, v14, Lw1/q;->a:LF/K;

    .line 94
    .line 95
    invoke-virtual {v14, v15}, LF/V;->b(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v14

    .line 99
    if-nez v14, :cond_4

    .line 100
    .line 101
    :cond_1
    invoke-virtual {v1, v13}, LF/C;->b(I)Z

    .line 102
    .line 103
    .line 104
    invoke-virtual {v7, v13}, LF/k;->b(I)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v14

    .line 108
    check-cast v14, Lp1/X0;

    .line 109
    .line 110
    if-eqz v14, :cond_2

    .line 111
    .line 112
    iget-object v14, v14, Lp1/X0;->a:Lw1/q;

    .line 113
    .line 114
    sget-object v15, Lw1/D;->d:Lw1/K;

    .line 115
    .line 116
    invoke-static {v14, v15}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v14

    .line 120
    check-cast v14, Ljava/lang/String;

    .line 121
    .line 122
    goto :goto_3

    .line 123
    :cond_2
    const/4 v14, 0x0

    .line 124
    :goto_3
    const/16 v15, 0x20

    .line 125
    .line 126
    invoke-virtual {v0, v13, v15, v14}, Landroidx/compose/ui/platform/b;->F(IILjava/lang/String;)V

    .line 127
    .line 128
    .line 129
    goto :goto_4

    .line 130
    :cond_3
    move/from16 v22, v13

    .line 131
    .line 132
    move-wide/from16 v23, v14

    .line 133
    .line 134
    :cond_4
    :goto_4
    shr-long/2addr v9, v2

    .line 135
    add-int/lit8 v12, v12, 0x1

    .line 136
    .line 137
    move/from16 v13, v22

    .line 138
    .line 139
    move-wide/from16 v14, v23

    .line 140
    .line 141
    goto :goto_1

    .line 142
    :cond_5
    move/from16 v22, v13

    .line 143
    .line 144
    move-wide/from16 v23, v14

    .line 145
    .line 146
    if-ne v11, v2, :cond_8

    .line 147
    .line 148
    goto :goto_5

    .line 149
    :cond_6
    move/from16 v22, v13

    .line 150
    .line 151
    move-wide/from16 v23, v14

    .line 152
    .line 153
    :goto_5
    if-eq v8, v6, :cond_8

    .line 154
    .line 155
    add-int/lit8 v8, v8, 0x1

    .line 156
    .line 157
    move/from16 v13, v22

    .line 158
    .line 159
    move-wide/from16 v14, v23

    .line 160
    .line 161
    goto/16 :goto_0

    .line 162
    .line 163
    :cond_7
    move/from16 v22, v13

    .line 164
    .line 165
    move-wide/from16 v23, v14

    .line 166
    .line 167
    const-wide/16 v17, 0x80

    .line 168
    .line 169
    const-wide/16 v19, 0xff

    .line 170
    .line 171
    :cond_8
    iget-object v4, v1, LF/m;->b:[I

    .line 172
    .line 173
    iget-object v1, v1, LF/m;->a:[J

    .line 174
    .line 175
    array-length v5, v1

    .line 176
    add-int/lit8 v5, v5, -0x2

    .line 177
    .line 178
    if-ltz v5, :cond_10

    .line 179
    .line 180
    const/4 v6, 0x0

    .line 181
    :goto_6
    aget-wide v8, v1, v6

    .line 182
    .line 183
    not-long v10, v8

    .line 184
    shl-long v10, v10, v22

    .line 185
    .line 186
    and-long/2addr v10, v8

    .line 187
    and-long v10, v10, v23

    .line 188
    .line 189
    cmp-long v10, v10, v23

    .line 190
    .line 191
    if-eqz v10, :cond_f

    .line 192
    .line 193
    sub-int v10, v6, v5

    .line 194
    .line 195
    not-int v10, v10

    .line 196
    ushr-int/lit8 v10, v10, 0x1f

    .line 197
    .line 198
    rsub-int/lit8 v10, v10, 0x8

    .line 199
    .line 200
    const/4 v11, 0x0

    .line 201
    :goto_7
    if-ge v11, v10, :cond_e

    .line 202
    .line 203
    and-long v12, v8, v19

    .line 204
    .line 205
    cmp-long v12, v12, v17

    .line 206
    .line 207
    if-gez v12, :cond_c

    .line 208
    .line 209
    shl-int/lit8 v12, v6, 0x3

    .line 210
    .line 211
    add-int/2addr v12, v11

    .line 212
    aget v12, v4, v12

    .line 213
    .line 214
    invoke-static {v12}, Ljava/lang/Integer;->hashCode(I)I

    .line 215
    .line 216
    .line 217
    move-result v13

    .line 218
    const v14, -0x3361d2af    # -8.293031E7f

    .line 219
    .line 220
    .line 221
    mul-int/2addr v13, v14

    .line 222
    shl-int/lit8 v14, v13, 0x10

    .line 223
    .line 224
    xor-int/2addr v13, v14

    .line 225
    and-int/lit8 v14, v13, 0x7f

    .line 226
    .line 227
    iget v15, v3, LF/m;->c:I

    .line 228
    .line 229
    ushr-int/lit8 v13, v13, 0x7

    .line 230
    .line 231
    and-int/2addr v13, v15

    .line 232
    move/from16 v21, v2

    .line 233
    .line 234
    const/16 v16, 0x0

    .line 235
    .line 236
    :goto_8
    iget-object v2, v3, LF/m;->a:[J

    .line 237
    .line 238
    shr-int/lit8 v25, v13, 0x3

    .line 239
    .line 240
    and-int/lit8 v26, v13, 0x7

    .line 241
    .line 242
    move-object/from16 v27, v1

    .line 243
    .line 244
    shl-int/lit8 v1, v26, 0x3

    .line 245
    .line 246
    aget-wide v28, v2, v25

    .line 247
    .line 248
    ushr-long v28, v28, v1

    .line 249
    .line 250
    add-int/lit8 v25, v25, 0x1

    .line 251
    .line 252
    aget-wide v25, v2, v25

    .line 253
    .line 254
    rsub-int/lit8 v2, v1, 0x40

    .line 255
    .line 256
    shl-long v25, v25, v2

    .line 257
    .line 258
    int-to-long v1, v1

    .line 259
    neg-long v1, v1

    .line 260
    const/16 v30, 0x3f

    .line 261
    .line 262
    shr-long v1, v1, v30

    .line 263
    .line 264
    and-long v1, v25, v1

    .line 265
    .line 266
    or-long v1, v28, v1

    .line 267
    .line 268
    move-wide/from16 v25, v8

    .line 269
    .line 270
    int-to-long v8, v14

    .line 271
    const-wide v28, 0x101010101010101L

    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    mul-long v8, v8, v28

    .line 277
    .line 278
    xor-long/2addr v8, v1

    .line 279
    sub-long v28, v8, v28

    .line 280
    .line 281
    not-long v8, v8

    .line 282
    and-long v8, v28, v8

    .line 283
    .line 284
    and-long v8, v8, v23

    .line 285
    .line 286
    :goto_9
    const-wide/16 v28, 0x0

    .line 287
    .line 288
    cmp-long v30, v8, v28

    .line 289
    .line 290
    if-eqz v30, :cond_a

    .line 291
    .line 292
    invoke-static {v8, v9}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    .line 293
    .line 294
    .line 295
    move-result v28

    .line 296
    shr-int/lit8 v28, v28, 0x3

    .line 297
    .line 298
    add-int v28, v13, v28

    .line 299
    .line 300
    and-int v28, v28, v15

    .line 301
    .line 302
    move-object/from16 v30, v4

    .line 303
    .line 304
    iget-object v4, v3, LF/m;->b:[I

    .line 305
    .line 306
    aget v4, v4, v28

    .line 307
    .line 308
    if-ne v4, v12, :cond_9

    .line 309
    .line 310
    :goto_a
    move/from16 v1, v28

    .line 311
    .line 312
    goto :goto_b

    .line 313
    :cond_9
    const-wide/16 v28, 0x1

    .line 314
    .line 315
    sub-long v28, v8, v28

    .line 316
    .line 317
    and-long v8, v8, v28

    .line 318
    .line 319
    move-object/from16 v4, v30

    .line 320
    .line 321
    goto :goto_9

    .line 322
    :cond_a
    move-object/from16 v30, v4

    .line 323
    .line 324
    not-long v8, v1

    .line 325
    const/4 v4, 0x6

    .line 326
    shl-long/2addr v8, v4

    .line 327
    and-long/2addr v1, v8

    .line 328
    and-long v1, v1, v23

    .line 329
    .line 330
    cmp-long v1, v1, v28

    .line 331
    .line 332
    if-eqz v1, :cond_b

    .line 333
    .line 334
    const/16 v28, -0x1

    .line 335
    .line 336
    goto :goto_a

    .line 337
    :goto_b
    if-ltz v1, :cond_d

    .line 338
    .line 339
    invoke-virtual {v3, v1}, LF/C;->f(I)V

    .line 340
    .line 341
    .line 342
    goto :goto_c

    .line 343
    :cond_b
    add-int/lit8 v16, v16, 0x8

    .line 344
    .line 345
    add-int v13, v13, v16

    .line 346
    .line 347
    and-int/2addr v13, v15

    .line 348
    move-wide/from16 v8, v25

    .line 349
    .line 350
    move-object/from16 v1, v27

    .line 351
    .line 352
    move-object/from16 v4, v30

    .line 353
    .line 354
    goto :goto_8

    .line 355
    :cond_c
    move-object/from16 v27, v1

    .line 356
    .line 357
    move/from16 v21, v2

    .line 358
    .line 359
    move-object/from16 v30, v4

    .line 360
    .line 361
    move-wide/from16 v25, v8

    .line 362
    .line 363
    :cond_d
    :goto_c
    shr-long v8, v25, v21

    .line 364
    .line 365
    add-int/lit8 v11, v11, 0x1

    .line 366
    .line 367
    move/from16 v2, v21

    .line 368
    .line 369
    move-object/from16 v1, v27

    .line 370
    .line 371
    move-object/from16 v4, v30

    .line 372
    .line 373
    goto/16 :goto_7

    .line 374
    .line 375
    :cond_e
    move-object/from16 v27, v1

    .line 376
    .line 377
    move v1, v2

    .line 378
    move-object/from16 v30, v4

    .line 379
    .line 380
    if-ne v10, v1, :cond_10

    .line 381
    .line 382
    goto :goto_d

    .line 383
    :cond_f
    move-object/from16 v27, v1

    .line 384
    .line 385
    move-object/from16 v30, v4

    .line 386
    .line 387
    :goto_d
    if-eq v6, v5, :cond_10

    .line 388
    .line 389
    add-int/lit8 v6, v6, 0x1

    .line 390
    .line 391
    move-object/from16 v1, v27

    .line 392
    .line 393
    move-object/from16 v4, v30

    .line 394
    .line 395
    const/16 v2, 0x8

    .line 396
    .line 397
    goto/16 :goto_6

    .line 398
    .line 399
    :cond_10
    invoke-virtual {v7}, LF/B;->c()V

    .line 400
    .line 401
    .line 402
    invoke-virtual {v0}, Landroidx/compose/ui/platform/b;->s()LF/k;

    .line 403
    .line 404
    .line 405
    move-result-object v1

    .line 406
    iget-object v2, v1, LF/k;->b:[I

    .line 407
    .line 408
    iget-object v4, v1, LF/k;->c:[Ljava/lang/Object;

    .line 409
    .line 410
    iget-object v1, v1, LF/k;->a:[J

    .line 411
    .line 412
    array-length v5, v1

    .line 413
    add-int/lit8 v5, v5, -0x2

    .line 414
    .line 415
    if-ltz v5, :cond_15

    .line 416
    .line 417
    const/4 v6, 0x0

    .line 418
    :goto_e
    aget-wide v8, v1, v6

    .line 419
    .line 420
    not-long v10, v8

    .line 421
    shl-long v10, v10, v22

    .line 422
    .line 423
    and-long/2addr v10, v8

    .line 424
    and-long v10, v10, v23

    .line 425
    .line 426
    cmp-long v10, v10, v23

    .line 427
    .line 428
    if-eqz v10, :cond_14

    .line 429
    .line 430
    sub-int v10, v6, v5

    .line 431
    .line 432
    not-int v10, v10

    .line 433
    ushr-int/lit8 v10, v10, 0x1f

    .line 434
    .line 435
    const/16 v21, 0x8

    .line 436
    .line 437
    rsub-int/lit8 v10, v10, 0x8

    .line 438
    .line 439
    const/4 v11, 0x0

    .line 440
    :goto_f
    if-ge v11, v10, :cond_13

    .line 441
    .line 442
    and-long v12, v8, v19

    .line 443
    .line 444
    cmp-long v12, v12, v17

    .line 445
    .line 446
    if-gez v12, :cond_12

    .line 447
    .line 448
    shl-int/lit8 v12, v6, 0x3

    .line 449
    .line 450
    add-int/2addr v12, v11

    .line 451
    aget v13, v2, v12

    .line 452
    .line 453
    aget-object v12, v4, v12

    .line 454
    .line 455
    check-cast v12, Lw1/A;

    .line 456
    .line 457
    iget-object v14, v12, Lw1/A;->a:Lw1/y;

    .line 458
    .line 459
    iget-object v14, v14, Lw1/y;->d:Lw1/q;

    .line 460
    .line 461
    sget-object v15, Lw1/D;->d:Lw1/K;

    .line 462
    .line 463
    iget-object v14, v14, Lw1/q;->a:LF/K;

    .line 464
    .line 465
    invoke-virtual {v14, v15}, LF/V;->b(Ljava/lang/Object;)Z

    .line 466
    .line 467
    .line 468
    move-result v14

    .line 469
    iget-object v12, v12, Lw1/A;->a:Lw1/y;

    .line 470
    .line 471
    if-eqz v14, :cond_11

    .line 472
    .line 473
    invoke-virtual {v3, v13}, LF/C;->b(I)Z

    .line 474
    .line 475
    .line 476
    move-result v14

    .line 477
    if-eqz v14, :cond_11

    .line 478
    .line 479
    iget-object v14, v12, Lw1/y;->d:Lw1/q;

    .line 480
    .line 481
    invoke-virtual {v14, v15}, Lw1/q;->g(Lw1/K;)Ljava/lang/Object;

    .line 482
    .line 483
    .line 484
    move-result-object v14

    .line 485
    check-cast v14, Ljava/lang/String;

    .line 486
    .line 487
    const/16 v15, 0x10

    .line 488
    .line 489
    invoke-virtual {v0, v13, v15, v14}, Landroidx/compose/ui/platform/b;->F(IILjava/lang/String;)V

    .line 490
    .line 491
    .line 492
    :cond_11
    new-instance v14, Lp1/X0;

    .line 493
    .line 494
    invoke-virtual {v0}, Landroidx/compose/ui/platform/b;->s()LF/k;

    .line 495
    .line 496
    .line 497
    move-result-object v15

    .line 498
    invoke-direct {v14, v12, v15}, Lp1/X0;-><init>(Lw1/y;LF/k;)V

    .line 499
    .line 500
    .line 501
    invoke-virtual {v7, v13, v14}, LF/B;->i(ILjava/lang/Object;)V

    .line 502
    .line 503
    .line 504
    :cond_12
    const/16 v12, 0x8

    .line 505
    .line 506
    shr-long/2addr v8, v12

    .line 507
    add-int/lit8 v11, v11, 0x1

    .line 508
    .line 509
    goto :goto_f

    .line 510
    :cond_13
    const/16 v12, 0x8

    .line 511
    .line 512
    if-ne v10, v12, :cond_15

    .line 513
    .line 514
    goto :goto_10

    .line 515
    :cond_14
    const/16 v12, 0x8

    .line 516
    .line 517
    :goto_10
    if-eq v6, v5, :cond_15

    .line 518
    .line 519
    add-int/lit8 v6, v6, 0x1

    .line 520
    .line 521
    goto :goto_e

    .line 522
    :cond_15
    new-instance v1, Lp1/X0;

    .line 523
    .line 524
    iget-object v2, v0, Landroidx/compose/ui/platform/b;->d:Landroidx/compose/ui/platform/a;

    .line 525
    .line 526
    invoke-virtual {v2}, Landroidx/compose/ui/platform/a;->getSemanticsOwner()Lw1/B;

    .line 527
    .line 528
    .line 529
    move-result-object v2

    .line 530
    invoke-virtual {v2}, Lw1/B;->a()Lw1/y;

    .line 531
    .line 532
    .line 533
    move-result-object v2

    .line 534
    invoke-virtual {v0}, Landroidx/compose/ui/platform/b;->s()LF/k;

    .line 535
    .line 536
    .line 537
    move-result-object v3

    .line 538
    invoke-direct {v1, v2, v3}, Lp1/X0;-><init>(Lw1/y;LF/k;)V

    .line 539
    .line 540
    .line 541
    iput-object v1, v0, Landroidx/compose/ui/platform/b;->k0:Lp1/X0;

    .line 542
    .line 543
    return-void
.end method

.method public final b(Landroid/view/View;)Ly2/k;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/compose/ui/platform/b;->l:Landroidx/compose/ui/platform/b$c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final j(ILy2/j;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p4

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/platform/b;->s()LF/k;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    invoke-virtual {v4, v1}, LF/k;->b(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    check-cast v4, Lw1/A;

    .line 18
    .line 19
    if-eqz v4, :cond_15

    .line 20
    .line 21
    iget-object v4, v4, Lw1/A;->a:Lw1/y;

    .line 22
    .line 23
    if-nez v4, :cond_0

    .line 24
    .line 25
    goto/16 :goto_6

    .line 26
    .line 27
    :cond_0
    invoke-static {v4}, Landroidx/compose/ui/platform/b;->t(Lw1/y;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    iget-object v6, v0, Landroidx/compose/ui/platform/b;->g0:Ljava/lang/String;

    .line 32
    .line 33
    invoke-static {v2, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    move-object/from16 v7, p2

    .line 38
    .line 39
    iget-object v7, v7, Ly2/j;->a:Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 40
    .line 41
    const/4 v8, -0x1

    .line 42
    if-eqz v6, :cond_1

    .line 43
    .line 44
    iget-object v0, v0, Landroidx/compose/ui/platform/b;->e0:LF/z;

    .line 45
    .line 46
    invoke-virtual {v0, v1}, LF/f;->b(I)I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eq v0, v8, :cond_15

    .line 51
    .line 52
    invoke-virtual {v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v1, v2, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_1
    iget-object v6, v0, Landroidx/compose/ui/platform/b;->h0:Ljava/lang/String;

    .line 61
    .line 62
    invoke-static {v2, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    if-eqz v6, :cond_2

    .line 67
    .line 68
    iget-object v0, v0, Landroidx/compose/ui/platform/b;->f0:LF/z;

    .line 69
    .line 70
    invoke-virtual {v0, v1}, LF/f;->b(I)I

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-eq v0, v8, :cond_15

    .line 75
    .line 76
    invoke-virtual {v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-virtual {v1, v2, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :cond_2
    sget-object v1, Lw1/p;->a:Lw1/K;

    .line 85
    .line 86
    iget-object v6, v4, Lw1/y;->d:Lw1/q;

    .line 87
    .line 88
    iget-object v9, v6, Lw1/q;->a:LF/K;

    .line 89
    .line 90
    invoke-virtual {v9, v1}, LF/V;->b(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    const/4 v10, 0x0

    .line 95
    iget-object v11, v0, Landroidx/compose/ui/platform/b;->d:Landroidx/compose/ui/platform/a;

    .line 96
    .line 97
    if-eqz v1, :cond_c

    .line 98
    .line 99
    if-eqz v3, :cond_c

    .line 100
    .line 101
    const-string v1, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY"

    .line 102
    .line 103
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    if-eqz v1, :cond_c

    .line 108
    .line 109
    const-string v0, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX"

    .line 110
    .line 111
    invoke-virtual {v3, v0, v8}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    const-string v1, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH"

    .line 116
    .line 117
    invoke-virtual {v3, v1, v8}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    if-lez v1, :cond_15

    .line 122
    .line 123
    if-ltz v0, :cond_15

    .line 124
    .line 125
    if-eqz v5, :cond_3

    .line 126
    .line 127
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 128
    .line 129
    .line 130
    move-result v3

    .line 131
    goto :goto_0

    .line 132
    :cond_3
    const v3, 0x7fffffff

    .line 133
    .line 134
    .line 135
    :goto_0
    if-lt v0, v3, :cond_4

    .line 136
    .line 137
    goto/16 :goto_6

    .line 138
    .line 139
    :cond_4
    invoke-static {v6}, Lp1/Y0;->b(Lw1/q;)Lz1/Q;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    if-nez v3, :cond_5

    .line 144
    .line 145
    goto/16 :goto_6

    .line 146
    .line 147
    :cond_5
    new-instance v5, Ljava/util/ArrayList;

    .line 148
    .line 149
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 150
    .line 151
    .line 152
    const/4 v6, 0x0

    .line 153
    :goto_1
    if-ge v6, v1, :cond_b

    .line 154
    .line 155
    add-int v8, v0, v6

    .line 156
    .line 157
    iget-object v9, v3, Lz1/Q;->a:Lz1/P;

    .line 158
    .line 159
    iget-object v9, v9, Lz1/P;->a:Lz1/c;

    .line 160
    .line 161
    iget-object v9, v9, Lz1/c;->b:Ljava/lang/String;

    .line 162
    .line 163
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 164
    .line 165
    .line 166
    move-result v9

    .line 167
    if-lt v8, v9, :cond_6

    .line 168
    .line 169
    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move/from16 v18, v0

    .line 173
    .line 174
    move/from16 p4, v1

    .line 175
    .line 176
    goto/16 :goto_5

    .line 177
    .line 178
    :cond_6
    invoke-virtual {v3, v8}, Lz1/Q;->b(I)LU0/d;

    .line 179
    .line 180
    .line 181
    move-result-object v8

    .line 182
    invoke-virtual {v4}, Lw1/y;->d()Lo1/d0;

    .line 183
    .line 184
    .line 185
    move-result-object v9

    .line 186
    const-wide/16 v13, 0x0

    .line 187
    .line 188
    if-eqz v9, :cond_8

    .line 189
    .line 190
    invoke-virtual {v9}, Lo1/d0;->n1()LO0/i$c;

    .line 191
    .line 192
    .line 193
    move-result-object v15

    .line 194
    iget-boolean v15, v15, LO0/i$c;->H:Z

    .line 195
    .line 196
    if-eqz v15, :cond_7

    .line 197
    .line 198
    goto :goto_2

    .line 199
    :cond_7
    move-object v9, v10

    .line 200
    :goto_2
    if-eqz v9, :cond_8

    .line 201
    .line 202
    invoke-virtual {v9, v13, v14}, Lo1/d0;->I(J)J

    .line 203
    .line 204
    .line 205
    move-result-wide v13

    .line 206
    :cond_8
    invoke-virtual {v8, v13, v14}, LU0/d;->k(J)LU0/d;

    .line 207
    .line 208
    .line 209
    move-result-object v8

    .line 210
    invoke-virtual {v4}, Lw1/y;->g()LU0/d;

    .line 211
    .line 212
    .line 213
    move-result-object v9

    .line 214
    invoke-virtual {v8, v9}, LU0/d;->i(LU0/d;)Z

    .line 215
    .line 216
    .line 217
    move-result v13

    .line 218
    if-eqz v13, :cond_9

    .line 219
    .line 220
    invoke-virtual {v8, v9}, LU0/d;->g(LU0/d;)LU0/d;

    .line 221
    .line 222
    .line 223
    move-result-object v8

    .line 224
    goto :goto_3

    .line 225
    :cond_9
    move-object v8, v10

    .line 226
    :goto_3
    if-eqz v8, :cond_a

    .line 227
    .line 228
    iget v9, v8, LU0/d;->a:F

    .line 229
    .line 230
    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 231
    .line 232
    .line 233
    move-result v9

    .line 234
    int-to-long v13, v9

    .line 235
    iget v9, v8, LU0/d;->b:F

    .line 236
    .line 237
    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 238
    .line 239
    .line 240
    move-result v9

    .line 241
    move-wide/from16 v16, v13

    .line 242
    .line 243
    int-to-long v12, v9

    .line 244
    const/16 v9, 0x20

    .line 245
    .line 246
    shl-long v14, v16, v9

    .line 247
    .line 248
    const-wide v16, 0xffffffffL

    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    and-long v12, v12, v16

    .line 254
    .line 255
    or-long/2addr v12, v14

    .line 256
    invoke-virtual {v11, v12, v13}, Landroidx/compose/ui/platform/a;->w(J)J

    .line 257
    .line 258
    .line 259
    move-result-wide v12

    .line 260
    iget v14, v8, LU0/d;->c:F

    .line 261
    .line 262
    invoke-static {v14}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 263
    .line 264
    .line 265
    move-result v14

    .line 266
    int-to-long v14, v14

    .line 267
    iget v8, v8, LU0/d;->d:F

    .line 268
    .line 269
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 270
    .line 271
    .line 272
    move-result v8

    .line 273
    move/from16 p0, v9

    .line 274
    .line 275
    int-to-long v9, v8

    .line 276
    shl-long v14, v14, p0

    .line 277
    .line 278
    and-long v8, v9, v16

    .line 279
    .line 280
    or-long/2addr v8, v14

    .line 281
    invoke-virtual {v11, v8, v9}, Landroidx/compose/ui/platform/a;->w(J)J

    .line 282
    .line 283
    .line 284
    move-result-wide v8

    .line 285
    new-instance v10, Landroid/graphics/RectF;

    .line 286
    .line 287
    shr-long v14, v12, p0

    .line 288
    .line 289
    long-to-int v14, v14

    .line 290
    invoke-static {v14}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 291
    .line 292
    .line 293
    move-result v15

    .line 294
    move/from16 v18, v0

    .line 295
    .line 296
    move/from16 p4, v1

    .line 297
    .line 298
    shr-long v0, v8, p0

    .line 299
    .line 300
    long-to-int v0, v0

    .line 301
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 302
    .line 303
    .line 304
    move-result v1

    .line 305
    invoke-static {v15, v1}, Ljava/lang/Math;->min(FF)F

    .line 306
    .line 307
    .line 308
    move-result v1

    .line 309
    and-long v12, v12, v16

    .line 310
    .line 311
    long-to-int v12, v12

    .line 312
    invoke-static {v12}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 313
    .line 314
    .line 315
    move-result v13

    .line 316
    and-long v8, v8, v16

    .line 317
    .line 318
    long-to-int v8, v8

    .line 319
    invoke-static {v8}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 320
    .line 321
    .line 322
    move-result v9

    .line 323
    invoke-static {v13, v9}, Ljava/lang/Math;->min(FF)F

    .line 324
    .line 325
    .line 326
    move-result v9

    .line 327
    invoke-static {v14}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 328
    .line 329
    .line 330
    move-result v13

    .line 331
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 332
    .line 333
    .line 334
    move-result v0

    .line 335
    invoke-static {v13, v0}, Ljava/lang/Math;->max(FF)F

    .line 336
    .line 337
    .line 338
    move-result v0

    .line 339
    invoke-static {v12}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 340
    .line 341
    .line 342
    move-result v12

    .line 343
    invoke-static {v8}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 344
    .line 345
    .line 346
    move-result v8

    .line 347
    invoke-static {v12, v8}, Ljava/lang/Math;->max(FF)F

    .line 348
    .line 349
    .line 350
    move-result v8

    .line 351
    invoke-direct {v10, v1, v9, v0, v8}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 352
    .line 353
    .line 354
    goto :goto_4

    .line 355
    :cond_a
    move/from16 v18, v0

    .line 356
    .line 357
    move/from16 p4, v1

    .line 358
    .line 359
    const/4 v10, 0x0

    .line 360
    :goto_4
    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 361
    .line 362
    .line 363
    :goto_5
    add-int/lit8 v6, v6, 0x1

    .line 364
    .line 365
    move/from16 v1, p4

    .line 366
    .line 367
    move/from16 v0, v18

    .line 368
    .line 369
    const/4 v10, 0x0

    .line 370
    goto/16 :goto_1

    .line 371
    .line 372
    :cond_b
    invoke-virtual {v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    .line 373
    .line 374
    .line 375
    move-result-object v0

    .line 376
    const/4 v1, 0x0

    .line 377
    new-array v1, v1, [Landroid/graphics/RectF;

    .line 378
    .line 379
    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 380
    .line 381
    .line 382
    move-result-object v1

    .line 383
    check-cast v1, [Landroid/os/Parcelable;

    .line 384
    .line 385
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    .line 386
    .line 387
    .line 388
    return-void

    .line 389
    :cond_c
    sget-object v1, Lw1/D;->z:Lw1/K;

    .line 390
    .line 391
    invoke-virtual {v9, v1}, LF/V;->b(Ljava/lang/Object;)Z

    .line 392
    .line 393
    .line 394
    move-result v5

    .line 395
    if-eqz v5, :cond_d

    .line 396
    .line 397
    if-eqz v3, :cond_d

    .line 398
    .line 399
    const-string v3, "androidx.compose.ui.semantics.testTag"

    .line 400
    .line 401
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 402
    .line 403
    .line 404
    move-result v3

    .line 405
    if-eqz v3, :cond_d

    .line 406
    .line 407
    invoke-static {v6, v1}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 408
    .line 409
    .line 410
    move-result-object v0

    .line 411
    check-cast v0, Ljava/lang/String;

    .line 412
    .line 413
    if-eqz v0, :cond_15

    .line 414
    .line 415
    invoke-virtual {v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    .line 416
    .line 417
    .line 418
    move-result-object v1

    .line 419
    invoke-virtual {v1, v2, v0}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 420
    .line 421
    .line 422
    return-void

    .line 423
    :cond_d
    const-string v1, "androidx.compose.ui.semantics.id"

    .line 424
    .line 425
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 426
    .line 427
    .line 428
    move-result v1

    .line 429
    if-eqz v1, :cond_e

    .line 430
    .line 431
    invoke-virtual {v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    .line 432
    .line 433
    .line 434
    move-result-object v0

    .line 435
    iget v1, v4, Lw1/y;->g:I

    .line 436
    .line 437
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 438
    .line 439
    .line 440
    return-void

    .line 441
    :cond_e
    const-string v1, "androidx.compose.ui.semantics.shapeType"

    .line 442
    .line 443
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 444
    .line 445
    .line 446
    move-result v3

    .line 447
    const/4 v5, 0x2

    .line 448
    const-string v8, "androidx.compose.ui.semantics.shapeRegion"

    .line 449
    .line 450
    const-string v9, "androidx.compose.ui.semantics.shapeCorners"

    .line 451
    .line 452
    const-string v10, "androidx.compose.ui.semantics.shapeRect"

    .line 453
    .line 454
    iget-object v12, v4, Lw1/y;->c:Lo1/E;

    .line 455
    .line 456
    if-eqz v3, :cond_12

    .line 457
    .line 458
    sget-object v2, Lw1/D;->P:Lw1/K;

    .line 459
    .line 460
    invoke-static {v6, v2}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 461
    .line 462
    .line 463
    move-result-object v2

    .line 464
    check-cast v2, LV0/f0;

    .line 465
    .line 466
    if-eqz v2, :cond_15

    .line 467
    .line 468
    new-instance v3, Landroid/graphics/Rect;

    .line 469
    .line 470
    invoke-direct {v3}, Landroid/graphics/Rect;-><init>()V

    .line 471
    .line 472
    .line 473
    invoke-virtual {v7, v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->getBoundsInScreen(Landroid/graphics/Rect;)V

    .line 474
    .line 475
    .line 476
    invoke-virtual {v0, v4, v3, v2}, Landroidx/compose/ui/platform/b;->u(Lw1/y;Landroid/graphics/Rect;LV0/f0;)LU0/d;

    .line 477
    .line 478
    .line 479
    move-result-object v0

    .line 480
    invoke-virtual {v0}, LU0/d;->e()J

    .line 481
    .line 482
    .line 483
    move-result-wide v3

    .line 484
    iget-object v6, v12, Lo1/E;->c0:LO1/n;

    .line 485
    .line 486
    invoke-virtual {v11}, Landroidx/compose/ui/platform/a;->getDensity()LO1/c;

    .line 487
    .line 488
    .line 489
    move-result-object v11

    .line 490
    invoke-interface {v2, v3, v4, v6, v11}, LV0/f0;->a(JLO1/n;LO1/c;)LV0/U;

    .line 491
    .line 492
    .line 493
    move-result-object v2

    .line 494
    instance-of v3, v2, LV0/U$b;

    .line 495
    .line 496
    iget v4, v0, LU0/d;->b:F

    .line 497
    .line 498
    iget v0, v0, LU0/d;->a:F

    .line 499
    .line 500
    if-eqz v3, :cond_f

    .line 501
    .line 502
    invoke-virtual {v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    .line 503
    .line 504
    .line 505
    move-result-object v3

    .line 506
    const/4 v5, 0x0

    .line 507
    invoke-virtual {v3, v1, v5}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 508
    .line 509
    .line 510
    invoke-virtual {v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    .line 511
    .line 512
    .line 513
    move-result-object v1

    .line 514
    invoke-static {v2, v0, v4}, Landroidx/compose/ui/platform/b;->L(LV0/U;FF)Landroid/graphics/Rect;

    .line 515
    .line 516
    .line 517
    move-result-object v0

    .line 518
    invoke-virtual {v1, v10, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 519
    .line 520
    .line 521
    return-void

    .line 522
    :cond_f
    instance-of v3, v2, LV0/U$c;

    .line 523
    .line 524
    if-eqz v3, :cond_10

    .line 525
    .line 526
    invoke-virtual {v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    .line 527
    .line 528
    .line 529
    move-result-object v3

    .line 530
    const/4 v5, 0x1

    .line 531
    invoke-virtual {v3, v1, v5}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 532
    .line 533
    .line 534
    invoke-virtual {v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    .line 535
    .line 536
    .line 537
    move-result-object v1

    .line 538
    invoke-static {v2, v0, v4}, Landroidx/compose/ui/platform/b;->L(LV0/U;FF)Landroid/graphics/Rect;

    .line 539
    .line 540
    .line 541
    move-result-object v0

    .line 542
    invoke-virtual {v1, v10, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 543
    .line 544
    .line 545
    invoke-virtual {v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    .line 546
    .line 547
    .line 548
    move-result-object v0

    .line 549
    invoke-static {v2}, Landroidx/compose/ui/platform/b;->N(LV0/U;)[F

    .line 550
    .line 551
    .line 552
    move-result-object v1

    .line 553
    invoke-virtual {v0, v9, v1}, Landroid/os/Bundle;->putFloatArray(Ljava/lang/String;[F)V

    .line 554
    .line 555
    .line 556
    return-void

    .line 557
    :cond_10
    instance-of v3, v2, LV0/U$a;

    .line 558
    .line 559
    if-eqz v3, :cond_11

    .line 560
    .line 561
    invoke-virtual {v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    .line 562
    .line 563
    .line 564
    move-result-object v3

    .line 565
    invoke-virtual {v3, v1, v5}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 566
    .line 567
    .line 568
    invoke-virtual {v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    .line 569
    .line 570
    .line 571
    move-result-object v1

    .line 572
    invoke-static {v2, v0, v4}, Landroidx/compose/ui/platform/b;->O(LV0/U;FF)Landroid/graphics/Region;

    .line 573
    .line 574
    .line 575
    move-result-object v0

    .line 576
    invoke-virtual {v1, v8, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 577
    .line 578
    .line 579
    return-void

    .line 580
    :cond_11
    new-instance v0, Lai/n;

    .line 581
    .line 582
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 583
    .line 584
    .line 585
    throw v0

    .line 586
    :cond_12
    invoke-static {v2, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 587
    .line 588
    .line 589
    move-result v1

    .line 590
    if-eqz v1, :cond_13

    .line 591
    .line 592
    sget-object v1, Lw1/D;->P:Lw1/K;

    .line 593
    .line 594
    invoke-static {v6, v1}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 595
    .line 596
    .line 597
    move-result-object v1

    .line 598
    check-cast v1, LV0/f0;

    .line 599
    .line 600
    if-eqz v1, :cond_15

    .line 601
    .line 602
    new-instance v2, Landroid/graphics/Rect;

    .line 603
    .line 604
    invoke-direct {v2}, Landroid/graphics/Rect;-><init>()V

    .line 605
    .line 606
    .line 607
    invoke-virtual {v7, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->getBoundsInScreen(Landroid/graphics/Rect;)V

    .line 608
    .line 609
    .line 610
    invoke-virtual {v0, v4, v2, v1}, Landroidx/compose/ui/platform/b;->u(Lw1/y;Landroid/graphics/Rect;LV0/f0;)LU0/d;

    .line 611
    .line 612
    .line 613
    move-result-object v0

    .line 614
    invoke-virtual {v0}, LU0/d;->e()J

    .line 615
    .line 616
    .line 617
    move-result-wide v2

    .line 618
    iget-object v4, v12, Lo1/E;->c0:LO1/n;

    .line 619
    .line 620
    invoke-virtual {v11}, Landroidx/compose/ui/platform/a;->getDensity()LO1/c;

    .line 621
    .line 622
    .line 623
    move-result-object v5

    .line 624
    invoke-interface {v1, v2, v3, v4, v5}, LV0/f0;->a(JLO1/n;LO1/c;)LV0/U;

    .line 625
    .line 626
    .line 627
    move-result-object v1

    .line 628
    iget v2, v0, LU0/d;->a:F

    .line 629
    .line 630
    iget v0, v0, LU0/d;->b:F

    .line 631
    .line 632
    invoke-static {v1, v2, v0}, Landroidx/compose/ui/platform/b;->L(LV0/U;FF)Landroid/graphics/Rect;

    .line 633
    .line 634
    .line 635
    move-result-object v0

    .line 636
    if-eqz v0, :cond_15

    .line 637
    .line 638
    invoke-virtual {v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    .line 639
    .line 640
    .line 641
    move-result-object v1

    .line 642
    invoke-virtual {v1, v10, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 643
    .line 644
    .line 645
    return-void

    .line 646
    :cond_13
    invoke-static {v2, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 647
    .line 648
    .line 649
    move-result v1

    .line 650
    if-eqz v1, :cond_14

    .line 651
    .line 652
    sget-object v1, Lw1/D;->P:Lw1/K;

    .line 653
    .line 654
    invoke-static {v6, v1}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 655
    .line 656
    .line 657
    move-result-object v1

    .line 658
    check-cast v1, LV0/f0;

    .line 659
    .line 660
    if-eqz v1, :cond_15

    .line 661
    .line 662
    new-instance v2, Landroid/graphics/Rect;

    .line 663
    .line 664
    invoke-direct {v2}, Landroid/graphics/Rect;-><init>()V

    .line 665
    .line 666
    .line 667
    invoke-virtual {v7, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->getBoundsInScreen(Landroid/graphics/Rect;)V

    .line 668
    .line 669
    .line 670
    invoke-virtual {v0, v4, v2, v1}, Landroidx/compose/ui/platform/b;->u(Lw1/y;Landroid/graphics/Rect;LV0/f0;)LU0/d;

    .line 671
    .line 672
    .line 673
    move-result-object v0

    .line 674
    invoke-virtual {v0}, LU0/d;->e()J

    .line 675
    .line 676
    .line 677
    move-result-wide v2

    .line 678
    iget-object v0, v12, Lo1/E;->c0:LO1/n;

    .line 679
    .line 680
    invoke-virtual {v11}, Landroidx/compose/ui/platform/a;->getDensity()LO1/c;

    .line 681
    .line 682
    .line 683
    move-result-object v4

    .line 684
    invoke-interface {v1, v2, v3, v0, v4}, LV0/f0;->a(JLO1/n;LO1/c;)LV0/U;

    .line 685
    .line 686
    .line 687
    move-result-object v0

    .line 688
    invoke-static {v0}, Landroidx/compose/ui/platform/b;->N(LV0/U;)[F

    .line 689
    .line 690
    .line 691
    move-result-object v0

    .line 692
    if-eqz v0, :cond_15

    .line 693
    .line 694
    invoke-virtual {v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    .line 695
    .line 696
    .line 697
    move-result-object v1

    .line 698
    invoke-virtual {v1, v9, v0}, Landroid/os/Bundle;->putFloatArray(Ljava/lang/String;[F)V

    .line 699
    .line 700
    .line 701
    return-void

    .line 702
    :cond_14
    invoke-static {v2, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 703
    .line 704
    .line 705
    move-result v1

    .line 706
    if-eqz v1, :cond_15

    .line 707
    .line 708
    sget-object v1, Lw1/D;->P:Lw1/K;

    .line 709
    .line 710
    invoke-static {v6, v1}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 711
    .line 712
    .line 713
    move-result-object v1

    .line 714
    check-cast v1, LV0/f0;

    .line 715
    .line 716
    if-eqz v1, :cond_15

    .line 717
    .line 718
    new-instance v2, Landroid/graphics/Rect;

    .line 719
    .line 720
    invoke-direct {v2}, Landroid/graphics/Rect;-><init>()V

    .line 721
    .line 722
    .line 723
    invoke-virtual {v7, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->getBoundsInScreen(Landroid/graphics/Rect;)V

    .line 724
    .line 725
    .line 726
    invoke-virtual {v0, v4, v2, v1}, Landroidx/compose/ui/platform/b;->u(Lw1/y;Landroid/graphics/Rect;LV0/f0;)LU0/d;

    .line 727
    .line 728
    .line 729
    move-result-object v0

    .line 730
    invoke-virtual {v0}, LU0/d;->e()J

    .line 731
    .line 732
    .line 733
    move-result-wide v2

    .line 734
    iget-object v4, v12, Lo1/E;->c0:LO1/n;

    .line 735
    .line 736
    invoke-virtual {v11}, Landroidx/compose/ui/platform/a;->getDensity()LO1/c;

    .line 737
    .line 738
    .line 739
    move-result-object v5

    .line 740
    invoke-interface {v1, v2, v3, v4, v5}, LV0/f0;->a(JLO1/n;LO1/c;)LV0/U;

    .line 741
    .line 742
    .line 743
    move-result-object v1

    .line 744
    iget v2, v0, LU0/d;->a:F

    .line 745
    .line 746
    iget v0, v0, LU0/d;->b:F

    .line 747
    .line 748
    invoke-static {v1, v2, v0}, Landroidx/compose/ui/platform/b;->O(LV0/U;FF)Landroid/graphics/Region;

    .line 749
    .line 750
    .line 751
    move-result-object v0

    .line 752
    if-eqz v0, :cond_15

    .line 753
    .line 754
    invoke-virtual {v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    .line 755
    .line 756
    .line 757
    move-result-object v1

    .line 758
    invoke-virtual {v1, v8, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 759
    .line 760
    .line 761
    :cond_15
    :goto_6
    return-void
.end method

.method public final k(Lw1/A;)Landroid/graphics/Rect;
    .locals 3

    .line 1
    iget-object p1, p1, Lw1/A;->b:LO1/k;

    .line 2
    .line 3
    iget v0, p1, LO1/k;->a:I

    .line 4
    .line 5
    int-to-float v0, v0

    .line 6
    iget v1, p1, LO1/k;->b:I

    .line 7
    .line 8
    int-to-float v1, v1

    .line 9
    iget v2, p1, LO1/k;->c:I

    .line 10
    .line 11
    int-to-float v2, v2

    .line 12
    iget p1, p1, LO1/k;->d:I

    .line 13
    .line 14
    int-to-float p1, p1

    .line 15
    invoke-virtual {p0, v0, v1, v2, p1}, Landroidx/compose/ui/platform/b;->M(FFFF)Landroid/graphics/Rect;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public final l(Lgi/c;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    instance-of v2, v1, Lp1/t;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lp1/t;

    .line 11
    .line 12
    iget v3, v2, Lp1/t;->e:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Lp1/t;->e:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Lp1/t;

    .line 25
    .line 26
    invoke-direct {v2, v0, v1}, Lp1/t;-><init>(Landroidx/compose/ui/platform/b;Lgi/c;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v1, v2, Lp1/t;->c:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v4, v2, Lp1/t;->e:I

    .line 34
    .line 35
    const/4 v5, 0x1

    .line 36
    const/4 v6, 0x2

    .line 37
    iget-object v7, v0, Landroidx/compose/ui/platform/b;->Y:LF/b;

    .line 38
    .line 39
    if-eqz v4, :cond_3

    .line 40
    .line 41
    if-eq v4, v5, :cond_2

    .line 42
    .line 43
    if-ne v4, v6, :cond_1

    .line 44
    .line 45
    iget-object v4, v2, Lp1/t;->b:LPj/j;

    .line 46
    .line 47
    iget-object v8, v2, Lp1/t;->a:LF/C;

    .line 48
    .line 49
    :try_start_0
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    .line 51
    .line 52
    move v1, v6

    .line 53
    move-object v9, v7

    .line 54
    goto/16 :goto_7

    .line 55
    .line 56
    :catchall_0
    move-exception v0

    .line 57
    move-object v9, v7

    .line 58
    goto/16 :goto_8

    .line 59
    .line 60
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 61
    .line 62
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 63
    .line 64
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw v0

    .line 68
    :cond_2
    iget-object v4, v2, Lp1/t;->b:LPj/j;

    .line 69
    .line 70
    iget-object v8, v2, Lp1/t;->a:LF/C;

    .line 71
    .line 72
    :try_start_1
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 73
    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_3
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    :try_start_2
    new-instance v1, LF/C;

    .line 80
    .line 81
    const/4 v4, 0x0

    .line 82
    invoke-direct {v1, v4}, LF/C;-><init>(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    iget-object v4, v0, Landroidx/compose/ui/platform/b;->Z:LPj/c;

    .line 86
    .line 87
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    new-instance v8, LPj/c$a;

    .line 91
    .line 92
    invoke-direct {v8, v4}, LPj/c$a;-><init>(LPj/c;)V

    .line 93
    .line 94
    .line 95
    :goto_1
    iput-object v1, v2, Lp1/t;->a:LF/C;

    .line 96
    .line 97
    iput-object v8, v2, Lp1/t;->b:LPj/j;

    .line 98
    .line 99
    iput v5, v2, Lp1/t;->e:I

    .line 100
    .line 101
    invoke-interface {v8, v2}, LPj/j;->a(Lgi/c;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    if-ne v4, v3, :cond_4

    .line 106
    .line 107
    goto/16 :goto_6

    .line 108
    .line 109
    :cond_4
    move-object v15, v8

    .line 110
    move-object v8, v1

    .line 111
    move-object v1, v4

    .line 112
    move-object v4, v15

    .line 113
    :goto_2
    check-cast v1, Ljava/lang/Boolean;

    .line 114
    .line 115
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    if-eqz v1, :cond_a

    .line 120
    .line 121
    invoke-interface {v4}, LPj/j;->next()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0}, Landroidx/compose/ui/platform/b;->v()Z

    .line 125
    .line 126
    .line 127
    move-result v1

    .line 128
    if-eqz v1, :cond_7

    .line 129
    .line 130
    iget v1, v7, LF/b;->c:I

    .line 131
    .line 132
    const/4 v9, 0x0

    .line 133
    :goto_3
    if-ge v9, v1, :cond_5

    .line 134
    .line 135
    iget-object v10, v7, LF/b;->b:[Ljava/lang/Object;

    .line 136
    .line 137
    aget-object v10, v10, v9

    .line 138
    .line 139
    check-cast v10, Lo1/E;

    .line 140
    .line 141
    invoke-virtual {v0, v10, v8}, Landroidx/compose/ui/platform/b;->I(Lo1/E;LF/C;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v0, v10}, Landroidx/compose/ui/platform/b;->J(Lo1/E;)V

    .line 145
    .line 146
    .line 147
    add-int/lit8 v9, v9, 0x1

    .line 148
    .line 149
    goto :goto_3

    .line 150
    :cond_5
    const/4 v1, 0x0

    .line 151
    iput v1, v8, LF/m;->d:I

    .line 152
    .line 153
    iget-object v1, v8, LF/m;->a:[J

    .line 154
    .line 155
    sget-object v9, LF/W;->a:[J

    .line 156
    .line 157
    if-eq v1, v9, :cond_6

    .line 158
    .line 159
    const-wide v9, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    invoke-static {v1, v9, v10}, Lla/f0;->x([JJ)V

    .line 165
    .line 166
    .line 167
    iget-object v1, v8, LF/m;->a:[J

    .line 168
    .line 169
    iget v9, v8, LF/m;->c:I

    .line 170
    .line 171
    shr-int/lit8 v10, v9, 0x3

    .line 172
    .line 173
    and-int/lit8 v9, v9, 0x7

    .line 174
    .line 175
    shl-int/lit8 v9, v9, 0x3

    .line 176
    .line 177
    aget-wide v11, v1, v10
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 178
    .line 179
    const-wide/16 v13, 0xff

    .line 180
    .line 181
    shl-long/2addr v13, v9

    .line 182
    move-object v9, v7

    .line 183
    not-long v6, v13

    .line 184
    and-long/2addr v6, v11

    .line 185
    or-long/2addr v6, v13

    .line 186
    :try_start_3
    aput-wide v6, v1, v10

    .line 187
    .line 188
    goto :goto_4

    .line 189
    :cond_6
    move-object v9, v7

    .line 190
    :goto_4
    iget v1, v8, LF/m;->c:I

    .line 191
    .line 192
    invoke-static {v1}, LF/W;->a(I)I

    .line 193
    .line 194
    .line 195
    move-result v1

    .line 196
    iget v6, v8, LF/m;->d:I

    .line 197
    .line 198
    sub-int/2addr v1, v6

    .line 199
    iput v1, v8, LF/C;->e:I

    .line 200
    .line 201
    iget-boolean v1, v0, Landroidx/compose/ui/platform/b;->l0:Z

    .line 202
    .line 203
    if-nez v1, :cond_8

    .line 204
    .line 205
    iput-boolean v5, v0, Landroidx/compose/ui/platform/b;->l0:Z

    .line 206
    .line 207
    iget-object v1, v0, Landroidx/compose/ui/platform/b;->k:Landroid/os/Handler;

    .line 208
    .line 209
    iget-object v6, v0, Landroidx/compose/ui/platform/b;->n0:LU1/r;

    .line 210
    .line 211
    invoke-virtual {v1, v6}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 212
    .line 213
    .line 214
    goto :goto_5

    .line 215
    :catchall_1
    move-exception v0

    .line 216
    goto :goto_8

    .line 217
    :cond_7
    move-object v9, v7

    .line 218
    :cond_8
    :goto_5
    invoke-virtual {v9}, LF/b;->clear()V

    .line 219
    .line 220
    .line 221
    iget-object v1, v0, Landroidx/compose/ui/platform/b;->Q:LF/B;

    .line 222
    .line 223
    invoke-virtual {v1}, LF/B;->c()V

    .line 224
    .line 225
    .line 226
    iget-object v1, v0, Landroidx/compose/ui/platform/b;->T:LF/B;

    .line 227
    .line 228
    invoke-virtual {v1}, LF/B;->c()V

    .line 229
    .line 230
    .line 231
    iget-wide v6, v0, Landroidx/compose/ui/platform/b;->h:J

    .line 232
    .line 233
    iput-object v8, v2, Lp1/t;->a:LF/C;

    .line 234
    .line 235
    iput-object v4, v2, Lp1/t;->b:LPj/j;

    .line 236
    .line 237
    const/4 v1, 0x2

    .line 238
    iput v1, v2, Lp1/t;->e:I

    .line 239
    .line 240
    invoke-static {v6, v7, v2}, LNj/S;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object v6
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 244
    if-ne v6, v3, :cond_9

    .line 245
    .line 246
    :goto_6
    return-object v3

    .line 247
    :cond_9
    :goto_7
    move v6, v1

    .line 248
    move-object v1, v8

    .line 249
    move-object v7, v9

    .line 250
    move-object v8, v4

    .line 251
    goto/16 :goto_1

    .line 252
    .line 253
    :cond_a
    move-object v9, v7

    .line 254
    invoke-virtual {v9}, LF/b;->clear()V

    .line 255
    .line 256
    .line 257
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 258
    .line 259
    return-object v0

    .line 260
    :goto_8
    invoke-virtual {v9}, LF/b;->clear()V

    .line 261
    .line 262
    .line 263
    throw v0
.end method

.method public final m(IJZ)Z
    .locals 21

    .line 1
    move-wide/from16 v0, p2

    .line 2
    .line 3
    move/from16 v2, p4

    .line 4
    .line 5
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v3

    .line 9
    invoke-virtual {v3}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-nez v3, :cond_1

    .line 22
    .line 23
    :cond_0
    const/16 v16, 0x0

    .line 24
    .line 25
    goto/16 :goto_a

    .line 26
    .line 27
    :cond_1
    invoke-virtual/range {p0 .. p0}, Landroidx/compose/ui/platform/b;->s()LF/k;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    const-wide v5, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    invoke-static {v0, v1, v5, v6}, LU0/c;->b(JJ)Z

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    if-nez v5, :cond_0

    .line 41
    .line 42
    const-wide v5, 0x7fffffff7fffffffL

    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    and-long/2addr v5, v0

    .line 48
    const-wide v7, 0x7fffff007fffffL

    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    add-long/2addr v5, v7

    .line 54
    const-wide v7, -0x7fffffff80000000L    # -1.0609978955E-314

    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    and-long/2addr v5, v7

    .line 60
    const-wide/16 v7, 0x0

    .line 61
    .line 62
    cmp-long v5, v5, v7

    .line 63
    .line 64
    if-nez v5, :cond_0

    .line 65
    .line 66
    const/4 v5, 0x1

    .line 67
    if-ne v2, v5, :cond_2

    .line 68
    .line 69
    sget-object v2, Lw1/D;->v:Lw1/K;

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_2
    if-nez v2, :cond_10

    .line 73
    .line 74
    sget-object v2, Lw1/D;->u:Lw1/K;

    .line 75
    .line 76
    :goto_0
    iget-object v6, v3, LF/k;->c:[Ljava/lang/Object;

    .line 77
    .line 78
    iget-object v3, v3, LF/k;->a:[J

    .line 79
    .line 80
    array-length v7, v3

    .line 81
    add-int/lit8 v7, v7, -0x2

    .line 82
    .line 83
    if-ltz v7, :cond_0

    .line 84
    .line 85
    const/4 v8, 0x0

    .line 86
    const/4 v9, 0x0

    .line 87
    :goto_1
    aget-wide v10, v3, v8

    .line 88
    .line 89
    not-long v12, v10

    .line 90
    const/4 v14, 0x7

    .line 91
    shl-long/2addr v12, v14

    .line 92
    and-long/2addr v12, v10

    .line 93
    const-wide v14, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    and-long/2addr v12, v14

    .line 99
    cmp-long v12, v12, v14

    .line 100
    .line 101
    if-eqz v12, :cond_e

    .line 102
    .line 103
    sub-int v12, v8, v7

    .line 104
    .line 105
    not-int v12, v12

    .line 106
    ushr-int/lit8 v12, v12, 0x1f

    .line 107
    .line 108
    const/16 v13, 0x8

    .line 109
    .line 110
    rsub-int/lit8 v12, v12, 0x8

    .line 111
    .line 112
    const/4 v14, 0x0

    .line 113
    :goto_2
    if-ge v14, v12, :cond_c

    .line 114
    .line 115
    const-wide/16 v15, 0xff

    .line 116
    .line 117
    and-long/2addr v15, v10

    .line 118
    const-wide/16 v17, 0x80

    .line 119
    .line 120
    cmp-long v15, v15, v17

    .line 121
    .line 122
    if-gez v15, :cond_a

    .line 123
    .line 124
    shl-int/lit8 v15, v8, 0x3

    .line 125
    .line 126
    add-int/2addr v15, v14

    .line 127
    aget-object v15, v6, v15

    .line 128
    .line 129
    check-cast v15, Lw1/A;

    .line 130
    .line 131
    const/16 v16, 0x0

    .line 132
    .line 133
    iget-object v4, v15, Lw1/A;->b:LO1/k;

    .line 134
    .line 135
    iget v5, v4, LO1/k;->a:I

    .line 136
    .line 137
    int-to-float v5, v5

    .line 138
    move/from16 p4, v13

    .line 139
    .line 140
    iget v13, v4, LO1/k;->b:I

    .line 141
    .line 142
    int-to-float v13, v13

    .line 143
    iget v0, v4, LO1/k;->c:I

    .line 144
    .line 145
    int-to-float v0, v0

    .line 146
    iget v1, v4, LO1/k;->d:I

    .line 147
    .line 148
    int-to-float v1, v1

    .line 149
    const/16 v4, 0x20

    .line 150
    .line 151
    move/from16 v17, v0

    .line 152
    .line 153
    move/from16 v18, v1

    .line 154
    .line 155
    shr-long v0, p2, v4

    .line 156
    .line 157
    long-to-int v0, v0

    .line 158
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    const-wide v19, 0xffffffffL

    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    move v4, v0

    .line 168
    and-long v0, p2, v19

    .line 169
    .line 170
    long-to-int v0, v0

    .line 171
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    cmpl-float v1, v4, v5

    .line 176
    .line 177
    if-ltz v1, :cond_3

    .line 178
    .line 179
    const/4 v1, 0x1

    .line 180
    goto :goto_3

    .line 181
    :cond_3
    move/from16 v1, v16

    .line 182
    .line 183
    :goto_3
    cmpg-float v4, v4, v17

    .line 184
    .line 185
    if-gez v4, :cond_4

    .line 186
    .line 187
    const/4 v4, 0x1

    .line 188
    goto :goto_4

    .line 189
    :cond_4
    move/from16 v4, v16

    .line 190
    .line 191
    :goto_4
    and-int/2addr v1, v4

    .line 192
    cmpl-float v4, v0, v13

    .line 193
    .line 194
    if-ltz v4, :cond_5

    .line 195
    .line 196
    const/4 v4, 0x1

    .line 197
    goto :goto_5

    .line 198
    :cond_5
    move/from16 v4, v16

    .line 199
    .line 200
    :goto_5
    and-int/2addr v1, v4

    .line 201
    cmpg-float v0, v0, v18

    .line 202
    .line 203
    if-gez v0, :cond_6

    .line 204
    .line 205
    const/4 v0, 0x1

    .line 206
    goto :goto_6

    .line 207
    :cond_6
    move/from16 v0, v16

    .line 208
    .line 209
    :goto_6
    and-int/2addr v0, v1

    .line 210
    if-nez v0, :cond_7

    .line 211
    .line 212
    goto :goto_8

    .line 213
    :cond_7
    iget-object v0, v15, Lw1/A;->a:Lw1/y;

    .line 214
    .line 215
    iget-object v0, v0, Lw1/y;->d:Lw1/q;

    .line 216
    .line 217
    invoke-static {v0, v2}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    check-cast v0, Lw1/n;

    .line 222
    .line 223
    if-nez v0, :cond_8

    .line 224
    .line 225
    goto :goto_8

    .line 226
    :cond_8
    iget-object v1, v0, Lw1/n;->a:Loi/a;

    .line 227
    .line 228
    if-gez p1, :cond_9

    .line 229
    .line 230
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    check-cast v0, Ljava/lang/Number;

    .line 235
    .line 236
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 237
    .line 238
    .line 239
    move-result v0

    .line 240
    const/4 v1, 0x0

    .line 241
    cmpl-float v0, v0, v1

    .line 242
    .line 243
    if-lez v0, :cond_b

    .line 244
    .line 245
    :goto_7
    const/4 v9, 0x1

    .line 246
    goto :goto_8

    .line 247
    :cond_9
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v1

    .line 251
    check-cast v1, Ljava/lang/Number;

    .line 252
    .line 253
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 254
    .line 255
    .line 256
    move-result v1

    .line 257
    iget-object v0, v0, Lw1/n;->b:Loi/a;

    .line 258
    .line 259
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    check-cast v0, Ljava/lang/Number;

    .line 264
    .line 265
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 266
    .line 267
    .line 268
    move-result v0

    .line 269
    cmpg-float v0, v1, v0

    .line 270
    .line 271
    if-gez v0, :cond_b

    .line 272
    .line 273
    goto :goto_7

    .line 274
    :cond_a
    move/from16 p4, v13

    .line 275
    .line 276
    const/16 v16, 0x0

    .line 277
    .line 278
    :cond_b
    :goto_8
    shr-long v10, v10, p4

    .line 279
    .line 280
    add-int/lit8 v14, v14, 0x1

    .line 281
    .line 282
    move-wide/from16 v0, p2

    .line 283
    .line 284
    move/from16 v13, p4

    .line 285
    .line 286
    const/4 v5, 0x1

    .line 287
    goto/16 :goto_2

    .line 288
    .line 289
    :cond_c
    move v0, v13

    .line 290
    const/16 v16, 0x0

    .line 291
    .line 292
    if-ne v12, v0, :cond_d

    .line 293
    .line 294
    goto :goto_9

    .line 295
    :cond_d
    return v9

    .line 296
    :cond_e
    const/16 v16, 0x0

    .line 297
    .line 298
    :goto_9
    if-eq v8, v7, :cond_f

    .line 299
    .line 300
    add-int/lit8 v8, v8, 0x1

    .line 301
    .line 302
    move-wide/from16 v0, p2

    .line 303
    .line 304
    const/4 v5, 0x1

    .line 305
    goto/16 :goto_1

    .line 306
    .line 307
    :cond_f
    return v9

    .line 308
    :cond_10
    new-instance v0, Lai/n;

    .line 309
    .line 310
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 311
    .line 312
    .line 313
    throw v0

    .line 314
    :goto_a
    return v16
.end method

.method public final n()V
    .locals 2

    .line 1
    const-string v0, "sendAccessibilitySemanticsStructureChangeEvents"

    .line 2
    .line 3
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-virtual {p0}, Landroidx/compose/ui/platform/b;->v()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Landroidx/compose/ui/platform/b;->d:Landroidx/compose/ui/platform/a;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/compose/ui/platform/a;->getSemanticsOwner()Lw1/B;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lw1/B;->a()Lw1/y;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Landroidx/compose/ui/platform/b;->k0:Lp1/X0;

    .line 23
    .line 24
    invoke-virtual {p0, v0, v1}, Landroidx/compose/ui/platform/b;->B(Lw1/y;Lp1/X0;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 28
    .line 29
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 30
    .line 31
    .line 32
    const-string v0, "sendSemanticsPropertyChangeEvents"

    .line 33
    .line 34
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :try_start_1
    invoke-virtual {p0}, Landroidx/compose/ui/platform/b;->s()LF/k;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {p0, v0}, Landroidx/compose/ui/platform/b;->H(LF/k;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 42
    .line 43
    .line 44
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 45
    .line 46
    .line 47
    const-string v0, "updateSemanticsNodesCopyAndPanes"

    .line 48
    .line 49
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    :try_start_2
    invoke-virtual {p0}, Landroidx/compose/ui/platform/b;->Q()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 53
    .line 54
    .line 55
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :catchall_0
    move-exception p0

    .line 60
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 61
    .line 62
    .line 63
    throw p0

    .line 64
    :catchall_1
    move-exception p0

    .line 65
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 66
    .line 67
    .line 68
    throw p0

    .line 69
    :catchall_2
    move-exception p0

    .line 70
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 71
    .line 72
    .line 73
    throw p0
.end method

.method public final o(II)Landroid/view/accessibility/AccessibilityEvent;
    .locals 2

    .line 1
    invoke-static {p2}, Landroid/view/accessibility/AccessibilityEvent;->obtain(I)Landroid/view/accessibility/AccessibilityEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-virtual {p2, v0}, Landroid/view/accessibility/AccessibilityRecord;->setEnabled(Z)V

    .line 7
    .line 8
    .line 9
    const-string v0, "android.view.View"

    .line 10
    .line 11
    invoke-virtual {p2, v0}, Landroid/view/accessibility/AccessibilityRecord;->setClassName(Ljava/lang/CharSequence;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Landroidx/compose/ui/platform/b;->d:Landroidx/compose/ui/platform/a;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {p2, v1}, Landroid/view/accessibility/AccessibilityEvent;->setPackageName(Ljava/lang/CharSequence;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p2, v0, p1}, Landroid/view/accessibility/AccessibilityRecord;->setSource(Landroid/view/View;I)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Landroidx/compose/ui/platform/b;->v()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    invoke-virtual {p0}, Landroidx/compose/ui/platform/b;->s()LF/k;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {p0, p1}, LF/k;->b(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    check-cast p0, Lw1/A;

    .line 45
    .line 46
    if-eqz p0, :cond_0

    .line 47
    .line 48
    iget-object p0, p0, Lw1/A;->a:Lw1/y;

    .line 49
    .line 50
    iget-object p1, p0, Lw1/y;->d:Lw1/q;

    .line 51
    .line 52
    sget-object v0, Lw1/D;->K:Lw1/K;

    .line 53
    .line 54
    iget-object p1, p1, Lw1/q;->a:LF/K;

    .line 55
    .line 56
    invoke-virtual {p1, v0}, LF/V;->b(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    invoke-virtual {p2, p1}, Landroid/view/accessibility/AccessibilityRecord;->setPassword(Z)V

    .line 61
    .line 62
    .line 63
    iget-object p0, p0, Lw1/y;->d:Lw1/q;

    .line 64
    .line 65
    sget-object p1, Lw1/D;->n:Lw1/K;

    .line 66
    .line 67
    invoke-static {p0, p1}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 72
    .line 73
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result p0

    .line 77
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 78
    .line 79
    const/16 v0, 0x22

    .line 80
    .line 81
    if-lt p1, v0, :cond_0

    .line 82
    .line 83
    invoke-static {p2, p0}, Ly2/b;->a(Landroid/view/accessibility/AccessibilityEvent;Z)V

    .line 84
    .line 85
    .line 86
    :cond_0
    return-object p2
.end method

.method public final onAccessibilityStateChanged(Z)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Landroidx/compose/ui/platform/b;->j:Ljava/util/List;

    .line 3
    .line 4
    return-void
.end method

.method public final onTouchExplorationStateChanged(Z)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Landroidx/compose/ui/platform/b;->j:Ljava/util/List;

    .line 3
    .line 4
    return-void
.end method

.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Landroidx/compose/ui/platform/b;->g:Landroid/view/accessibility/AccessibilityManager;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Landroidx/compose/ui/platform/b;->j:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    invoke-virtual {p1, p0}, Landroid/view/accessibility/AccessibilityManager;->addAccessibilityStateChangeListener(Landroid/view/accessibility/AccessibilityManager$AccessibilityStateChangeListener;)Z

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, p0}, Landroid/view/accessibility/AccessibilityManager;->addTouchExplorationStateChangeListener(Landroid/view/accessibility/AccessibilityManager$TouchExplorationStateChangeListener;)Z

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Landroidx/compose/ui/platform/b;->k:Landroid/os/Handler;

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/compose/ui/platform/b;->n0:LU1/r;

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Landroidx/compose/ui/platform/b;->g:Landroid/view/accessibility/AccessibilityManager;

    .line 9
    .line 10
    invoke-virtual {p1, p0}, Landroid/view/accessibility/AccessibilityManager;->removeAccessibilityStateChangeListener(Landroid/view/accessibility/AccessibilityManager$AccessibilityStateChangeListener;)Z

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, p0}, Landroid/view/accessibility/AccessibilityManager;->removeTouchExplorationStateChangeListener(Landroid/view/accessibility/AccessibilityManager$TouchExplorationStateChangeListener;)Z

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final p(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/CharSequence;)Landroid/view/accessibility/AccessibilityEvent;
    .locals 1

    .line 1
    const/16 v0, 0x2000

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Landroidx/compose/ui/platform/b;->o(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-virtual {p0, p1}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    if-eqz p3, :cond_1

    .line 17
    .line 18
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    invoke-virtual {p0, p1}, Landroid/view/accessibility/AccessibilityRecord;->setToIndex(I)V

    .line 23
    .line 24
    .line 25
    :cond_1
    if-eqz p4, :cond_2

    .line 26
    .line 27
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    invoke-virtual {p0, p1}, Landroid/view/accessibility/AccessibilityRecord;->setItemCount(I)V

    .line 32
    .line 33
    .line 34
    :cond_2
    if-eqz p5, :cond_3

    .line 35
    .line 36
    invoke-virtual {p0}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-interface {p1, p5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    :cond_3
    return-object p0
.end method

.method public final q(Lw1/y;)I
    .locals 2

    .line 1
    iget-object v0, p1, Lw1/y;->d:Lw1/q;

    .line 2
    .line 3
    sget-object v1, Lw1/D;->a:Lw1/K;

    .line 4
    .line 5
    sget-object v1, Lw1/D;->a:Lw1/K;

    .line 6
    .line 7
    iget-object v0, v0, Lw1/q;->a:LF/K;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, LF/V;->b(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    sget-object v0, Lw1/D;->G:Lw1/K;

    .line 16
    .line 17
    iget-object p1, p1, Lw1/y;->d:Lw1/q;

    .line 18
    .line 19
    iget-object v1, p1, Lw1/q;->a:LF/K;

    .line 20
    .line 21
    invoke-virtual {v1, v0}, LF/V;->b(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Lw1/q;->g(Lw1/K;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Lz1/W;

    .line 32
    .line 33
    const-wide v0, 0xffffffffL

    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    iget-wide p0, p0, Lz1/W;->a:J

    .line 39
    .line 40
    and-long/2addr p0, v0

    .line 41
    long-to-int p0, p0

    .line 42
    return p0

    .line 43
    :cond_0
    iget p0, p0, Landroidx/compose/ui/platform/b;->W:I

    .line 44
    .line 45
    return p0
.end method

.method public final r(Lw1/y;)I
    .locals 2

    .line 1
    iget-object v0, p1, Lw1/y;->d:Lw1/q;

    .line 2
    .line 3
    sget-object v1, Lw1/D;->a:Lw1/K;

    .line 4
    .line 5
    sget-object v1, Lw1/D;->a:Lw1/K;

    .line 6
    .line 7
    iget-object v0, v0, Lw1/q;->a:LF/K;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, LF/V;->b(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    sget-object v0, Lw1/D;->G:Lw1/K;

    .line 16
    .line 17
    iget-object p1, p1, Lw1/y;->d:Lw1/q;

    .line 18
    .line 19
    iget-object v1, p1, Lw1/q;->a:LF/K;

    .line 20
    .line 21
    invoke-virtual {v1, v0}, LF/V;->b(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Lw1/q;->g(Lw1/K;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Lz1/W;

    .line 32
    .line 33
    const/16 p1, 0x20

    .line 34
    .line 35
    iget-wide v0, p0, Lz1/W;->a:J

    .line 36
    .line 37
    shr-long p0, v0, p1

    .line 38
    .line 39
    long-to-int p0, p0

    .line 40
    return p0

    .line 41
    :cond_0
    iget p0, p0, Landroidx/compose/ui/platform/b;->W:I

    .line 42
    .line 43
    return p0
.end method

.method public final s()LF/k;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LF/k<",
            "Lw1/A;",
            ">;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/platform/b;->a0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Landroidx/compose/ui/platform/b;->a0:Z

    .line 7
    .line 8
    iget-object v0, p0, Landroidx/compose/ui/platform/b;->d:Landroidx/compose/ui/platform/a;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/platform/a;->getSemanticsOwner()Lw1/B;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    sget-object v2, Landroidx/compose/ui/platform/b$e;->a:Landroidx/compose/ui/platform/b$e;

    .line 15
    .line 16
    invoke-static {v1, v2}, Lw1/C;->a(Lw1/B;Loi/l;)LF/B;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    iput-object v1, p0, Landroidx/compose/ui/platform/b;->c0:LF/B;

    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/compose/ui/platform/b;->v()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    iget-object v1, p0, Landroidx/compose/ui/platform/b;->c0:LF/B;

    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget-object v2, p0, Landroidx/compose/ui/platform/b;->e0:LF/z;

    .line 39
    .line 40
    invoke-virtual {v2}, LF/z;->c()V

    .line 41
    .line 42
    .line 43
    iget-object v3, p0, Landroidx/compose/ui/platform/b;->f0:LF/z;

    .line 44
    .line 45
    invoke-virtual {v3}, LF/z;->c()V

    .line 46
    .line 47
    .line 48
    const/4 v4, -0x1

    .line 49
    invoke-virtual {v1, v4}, LF/k;->b(I)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    check-cast v4, Lw1/A;

    .line 54
    .line 55
    if-eqz v4, :cond_0

    .line 56
    .line 57
    iget-object v4, v4, Lw1/A;->a:Lw1/y;

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    const/4 v4, 0x0

    .line 61
    :goto_0
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    new-instance v5, LY5/t;

    .line 65
    .line 66
    const/4 v6, 0x1

    .line 67
    invoke-direct {v5, v1, v6}, LY5/t;-><init>(Ljava/lang/Object;I)V

    .line 68
    .line 69
    .line 70
    new-instance v1, Lp1/x;

    .line 71
    .line 72
    invoke-direct {v1, v0}, Lp1/x;-><init>(Landroid/content/res/Resources;)V

    .line 73
    .line 74
    .line 75
    invoke-static {v4}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-static {v4, v5, v1, v0}, Lw1/P;->b(Lw1/y;LY5/t;Lp1/x;Ljava/util/List;)Ljava/util/ArrayList;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-static {v0}, Lbi/o;->s(Ljava/util/List;)I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    const/4 v4, 0x1

    .line 88
    if-gt v4, v1, :cond_1

    .line 89
    .line 90
    :goto_1
    add-int/lit8 v5, v4, -0x1

    .line 91
    .line 92
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    check-cast v5, Lw1/y;

    .line 97
    .line 98
    iget v5, v5, Lw1/y;->g:I

    .line 99
    .line 100
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    check-cast v6, Lw1/y;

    .line 105
    .line 106
    iget v6, v6, Lw1/y;->g:I

    .line 107
    .line 108
    invoke-virtual {v2, v5, v6}, LF/z;->f(II)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v3, v6, v5}, LF/z;->f(II)V

    .line 112
    .line 113
    .line 114
    if-eq v4, v1, :cond_1

    .line 115
    .line 116
    add-int/lit8 v4, v4, 0x1

    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_1
    iget-object p0, p0, Landroidx/compose/ui/platform/b;->c0:LF/B;

    .line 120
    .line 121
    return-object p0
.end method

.method public final u(Lw1/y;Landroid/graphics/Rect;LV0/f0;)LU0/d;
    .locals 9

    .line 1
    new-instance v0, Landroidx/compose/ui/platform/b$f;

    .line 2
    .line 3
    invoke-direct {v0, p3}, Landroidx/compose/ui/platform/b$f;-><init>(LV0/f0;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, Lw1/y;->c:Lo1/E;

    .line 7
    .line 8
    iget-object p3, p1, Lo1/E;->i0:Lo1/b0;

    .line 9
    .line 10
    iget-object p3, p3, Lo1/b0;->f:LO0/i$c;

    .line 11
    .line 12
    iget v1, p3, LO0/i$c;->d:I

    .line 13
    .line 14
    and-int/lit8 v1, v1, 0x8

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v4, 0x0

    .line 19
    if-eqz v1, :cond_8

    .line 20
    .line 21
    :goto_0
    if-eqz p3, :cond_8

    .line 22
    .line 23
    iget v1, p3, LO0/i$c;->c:I

    .line 24
    .line 25
    and-int/lit8 v1, v1, 0x8

    .line 26
    .line 27
    if-eqz v1, :cond_7

    .line 28
    .line 29
    move-object v1, p3

    .line 30
    move-object v5, v4

    .line 31
    :goto_1
    if-eqz v1, :cond_7

    .line 32
    .line 33
    instance-of v6, v1, Lo1/G0;

    .line 34
    .line 35
    if-eqz v6, :cond_0

    .line 36
    .line 37
    move-object v6, v1

    .line 38
    check-cast v6, Lo1/G0;

    .line 39
    .line 40
    invoke-interface {v6, v0}, Lo1/G0;->I0(Lw1/L;)V

    .line 41
    .line 42
    .line 43
    iget-boolean v6, v0, Landroidx/compose/ui/platform/b$f;->a:Z

    .line 44
    .line 45
    if-eqz v6, :cond_6

    .line 46
    .line 47
    move-object v4, v1

    .line 48
    goto :goto_4

    .line 49
    :cond_0
    iget v6, v1, LO0/i$c;->c:I

    .line 50
    .line 51
    and-int/lit8 v6, v6, 0x8

    .line 52
    .line 53
    if-eqz v6, :cond_6

    .line 54
    .line 55
    instance-of v6, v1, Lo1/m;

    .line 56
    .line 57
    if-eqz v6, :cond_6

    .line 58
    .line 59
    move-object v6, v1

    .line 60
    check-cast v6, Lo1/m;

    .line 61
    .line 62
    iget-object v6, v6, Lo1/m;->M:LO0/i$c;

    .line 63
    .line 64
    move v7, v3

    .line 65
    :goto_2
    if-eqz v6, :cond_5

    .line 66
    .line 67
    iget v8, v6, LO0/i$c;->c:I

    .line 68
    .line 69
    and-int/lit8 v8, v8, 0x8

    .line 70
    .line 71
    if-eqz v8, :cond_4

    .line 72
    .line 73
    add-int/lit8 v7, v7, 0x1

    .line 74
    .line 75
    if-ne v7, v2, :cond_1

    .line 76
    .line 77
    move-object v1, v6

    .line 78
    goto :goto_3

    .line 79
    :cond_1
    if-nez v5, :cond_2

    .line 80
    .line 81
    new-instance v5, LB0/c;

    .line 82
    .line 83
    const/16 v8, 0x10

    .line 84
    .line 85
    new-array v8, v8, [LO0/i$c;

    .line 86
    .line 87
    invoke-direct {v5, v3, v8}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    :cond_2
    if-eqz v1, :cond_3

    .line 91
    .line 92
    invoke-virtual {v5, v1}, LB0/c;->e(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    move-object v1, v4

    .line 96
    :cond_3
    invoke-virtual {v5, v6}, LB0/c;->e(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :cond_4
    :goto_3
    iget-object v6, v6, LO0/i$c;->f:LO0/i$c;

    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_5
    if-ne v7, v2, :cond_6

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_6
    invoke-static {v5}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    goto :goto_1

    .line 110
    :cond_7
    iget v1, p3, LO0/i$c;->d:I

    .line 111
    .line 112
    and-int/lit8 v1, v1, 0x8

    .line 113
    .line 114
    if-eqz v1, :cond_8

    .line 115
    .line 116
    iget-object p3, p3, LO0/i$c;->f:LO0/i$c;

    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_8
    :goto_4
    check-cast v4, Lo1/G0;

    .line 120
    .line 121
    if-eqz v4, :cond_9

    .line 122
    .line 123
    invoke-interface {v4}, Lo1/j;->g()LO0/i$c;

    .line 124
    .line 125
    .line 126
    move-result-object p3

    .line 127
    if-eqz p3, :cond_9

    .line 128
    .line 129
    iget-boolean p3, p3, LO0/i$c;->H:Z

    .line 130
    .line 131
    if-ne p3, v2, :cond_9

    .line 132
    .line 133
    invoke-static {v4}, Lo1/k;->f(Lo1/j;)Lo1/d0;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    invoke-static {p1}, LGj/a;->m(Lm1/A;)Lm1/A;

    .line 138
    .line 139
    .line 140
    move-result-object p3

    .line 141
    invoke-interface {p3, p1, v2}, Lm1/A;->N(Lm1/A;Z)LU0/d;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    iget p3, p1, LU0/d;->c:F

    .line 146
    .line 147
    iget v0, p1, LU0/d;->d:F

    .line 148
    .line 149
    iget v1, p1, LU0/d;->a:F

    .line 150
    .line 151
    iget p1, p1, LU0/d;->b:F

    .line 152
    .line 153
    invoke-virtual {p0, v1, p1, p3, v0}, Landroidx/compose/ui/platform/b;->M(FFFF)Landroid/graphics/Rect;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    iget p1, p0, Landroid/graphics/Rect;->left:I

    .line 158
    .line 159
    iget p3, p2, Landroid/graphics/Rect;->left:I

    .line 160
    .line 161
    sub-int/2addr p1, p3

    .line 162
    int-to-float p1, p1

    .line 163
    iget p3, p0, Landroid/graphics/Rect;->top:I

    .line 164
    .line 165
    iget p2, p2, Landroid/graphics/Rect;->top:I

    .line 166
    .line 167
    sub-int/2addr p3, p2

    .line 168
    int-to-float p2, p3

    .line 169
    new-instance p3, LU0/d;

    .line 170
    .line 171
    invoke-virtual {p0}, Landroid/graphics/Rect;->width()I

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    int-to-float v0, v0

    .line 176
    add-float/2addr v0, p1

    .line 177
    invoke-virtual {p0}, Landroid/graphics/Rect;->height()I

    .line 178
    .line 179
    .line 180
    move-result p0

    .line 181
    int-to-float p0, p0

    .line 182
    add-float/2addr p0, p2

    .line 183
    invoke-direct {p3, p1, p2, v0, p0}, LU0/d;-><init>(FFFF)V

    .line 184
    .line 185
    .line 186
    return-object p3

    .line 187
    :cond_9
    iget-object p0, p1, Lo1/E;->i0:Lo1/b0;

    .line 188
    .line 189
    iget-object p0, p0, Lo1/b0;->d:Lo1/d0;

    .line 190
    .line 191
    invoke-static {p0, v3}, LGj/a;->g(Lm1/A;Z)LU0/d;

    .line 192
    .line 193
    .line 194
    move-result-object p0

    .line 195
    return-object p0
.end method

.method public final v()Z
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/b;->g:Landroid/view/accessibility/AccessibilityManager;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    iget-object v1, p0, Landroidx/compose/ui/platform/b;->j:Ljava/util/List;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    const/4 v1, -0x1

    .line 14
    invoke-virtual {v0, v1}, Landroid/view/accessibility/AccessibilityManager;->getEnabledAccessibilityServiceList(I)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iput-object v1, p0, Landroidx/compose/ui/platform/b;->j:Ljava/util/List;

    .line 19
    .line 20
    :cond_0
    check-cast v1, Ljava/util/Collection;

    .line 21
    .line 22
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-nez p0, :cond_1

    .line 27
    .line 28
    const/4 p0, 0x1

    .line 29
    return p0

    .line 30
    :cond_1
    const/4 p0, 0x0

    .line 31
    return p0
.end method

.method public final w(Lo1/E;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/b;->Y:LF/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LF/b;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Landroidx/compose/ui/platform/b;->Z:LPj/c;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-interface {p0, p1}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method
