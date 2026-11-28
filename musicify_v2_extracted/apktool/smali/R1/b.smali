.class public LR1/b;
.super Landroid/view/ViewGroup;
.source "MusicApp"

# interfaces
.implements Lx2/o;
.implements Lz0/j;
.implements Lo1/r0;
.implements Lx2/q;


# static fields
.field public static final f0:LR1/b$b;


# instance fields
.field public final H:[I

.field public L:J

.field public M:Lx2/V;

.field public Q:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "LU0/d;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final T:LR1/b$q;

.field public final U:LR1/b$p;

.field public V:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final W:[I

.field public final a:Lh1/b;

.field public a0:I

.field public final b:Landroid/view/View;

.field public b0:I

.field public final c:Lo1/q0;

.field public final c0:Lx2/p;

.field public d:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public d0:Z

.field public e:Z

.field public final e0:Lo1/E;

.field public f:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public g:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public h:LO0/i;

.field public j:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "LO0/i;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public k:LO1/c;

.field public l:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "LO1/c;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public x:Landroidx/lifecycle/C;

.field public y:Lk5/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, LR1/b$b;->a:LR1/b$b;

    .line 2
    .line 3
    sput-object v0, LR1/b;->f0:LR1/b$b;

    .line 4
    .line 5
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lz0/x;ILh1/b;Landroid/view/View;Lo1/q0;)V
    .locals 2

    .line 1
    const/4 p3, 0x1

    .line 2
    invoke-direct {p0, p1}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;)V

    .line 3
    .line 4
    .line 5
    iput-object p4, p0, LR1/b;->a:Lh1/b;

    .line 6
    .line 7
    iput-object p5, p0, LR1/b;->b:Landroid/view/View;

    .line 8
    .line 9
    iput-object p6, p0, LR1/b;->c:Lo1/q0;

    .line 10
    .line 11
    if-eqz p2, :cond_0

    .line 12
    .line 13
    sget-object p1, Lp1/C1;->a:Ljava/util/LinkedHashMap;

    .line 14
    .line 15
    const p1, 0x7f0a00ca

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    invoke-virtual {p0, p1}, Landroid/view/View;->setSaveFromParentEnabled(Z)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, p5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 26
    .line 27
    .line 28
    new-instance p1, LR1/b$a;

    .line 29
    .line 30
    move-object p2, p0

    .line 31
    check-cast p2, LR1/s;

    .line 32
    .line 33
    invoke-direct {p1, p2}, LR1/b$a;-><init>(LR1/s;)V

    .line 34
    .line 35
    .line 36
    invoke-static {p0, p1}, Lx2/E;->m(Landroid/view/View;Lx2/U$b;)V

    .line 37
    .line 38
    .line 39
    invoke-static {p0, p0}, Lx2/E$d;->m(Landroid/view/View;Lx2/q;)V

    .line 40
    .line 41
    .line 42
    sget-object p1, LR1/b$r;->a:LR1/b$r;

    .line 43
    .line 44
    iput-object p1, p0, LR1/b;->d:Loi/a;

    .line 45
    .line 46
    sget-object p1, LR1/b$o;->a:LR1/b$o;

    .line 47
    .line 48
    iput-object p1, p0, LR1/b;->f:Loi/a;

    .line 49
    .line 50
    sget-object p1, LR1/b$n;->a:LR1/b$n;

    .line 51
    .line 52
    iput-object p1, p0, LR1/b;->g:Loi/a;

    .line 53
    .line 54
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 55
    .line 56
    iput-object p1, p0, LR1/b;->h:LO0/i;

    .line 57
    .line 58
    invoke-static {}, Lg1/c;->b()LO1/d;

    .line 59
    .line 60
    .line 61
    move-result-object p5

    .line 62
    iput-object p5, p0, LR1/b;->k:LO1/c;

    .line 63
    .line 64
    const/4 p5, 0x2

    .line 65
    new-array p6, p5, [I

    .line 66
    .line 67
    iput-object p6, p0, LR1/b;->H:[I

    .line 68
    .line 69
    const-wide/16 v0, 0x0

    .line 70
    .line 71
    iput-wide v0, p0, LR1/b;->L:J

    .line 72
    .line 73
    new-instance p6, LR1/b$q;

    .line 74
    .line 75
    invoke-direct {p6, p2}, LR1/b$q;-><init>(LR1/s;)V

    .line 76
    .line 77
    .line 78
    iput-object p6, p0, LR1/b;->T:LR1/b$q;

    .line 79
    .line 80
    new-instance p6, LR1/b$p;

    .line 81
    .line 82
    invoke-direct {p6, p2}, LR1/b$p;-><init>(LR1/s;)V

    .line 83
    .line 84
    .line 85
    iput-object p6, p0, LR1/b;->U:LR1/b$p;

    .line 86
    .line 87
    new-array p5, p5, [I

    .line 88
    .line 89
    iput-object p5, p0, LR1/b;->W:[I

    .line 90
    .line 91
    const/high16 p5, -0x80000000

    .line 92
    .line 93
    iput p5, p0, LR1/b;->a0:I

    .line 94
    .line 95
    iput p5, p0, LR1/b;->b0:I

    .line 96
    .line 97
    new-instance p5, Lx2/p;

    .line 98
    .line 99
    invoke-direct {p5}, Ljava/lang/Object;-><init>()V

    .line 100
    .line 101
    .line 102
    iput-object p5, p0, LR1/b;->c0:Lx2/p;

    .line 103
    .line 104
    new-instance p5, Lo1/E;

    .line 105
    .line 106
    const/4 p6, 0x3

    .line 107
    invoke-direct {p5, p6}, Lo1/E;-><init>(I)V

    .line 108
    .line 109
    .line 110
    iput-object p2, p5, Lo1/E;->M:LR1/s;

    .line 111
    .line 112
    sget-object p6, LR1/d;->a:LR1/d$a;

    .line 113
    .line 114
    invoke-static {p1, p6, p4}, Lh1/f;->a(LO0/i;Lh1/a;Lh1/b;)LO0/i;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    sget-object p4, LR1/b$h;->a:LR1/b$h;

    .line 119
    .line 120
    invoke-static {p1, p3, p4}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    new-instance p4, Li1/F;

    .line 125
    .line 126
    invoke-direct {p4}, Li1/F;-><init>()V

    .line 127
    .line 128
    .line 129
    new-instance p6, LS1/r;

    .line 130
    .line 131
    invoke-direct {p6, p2, p3}, LS1/r;-><init>(Landroid/view/ViewGroup;I)V

    .line 132
    .line 133
    .line 134
    iput-object p6, p4, Li1/F;->a:LS1/r;

    .line 135
    .line 136
    new-instance p3, LKi/n;

    .line 137
    .line 138
    invoke-direct {p3}, LKi/n;-><init>()V

    .line 139
    .line 140
    .line 141
    iget-object p6, p4, Li1/F;->b:LKi/n;

    .line 142
    .line 143
    if-eqz p6, :cond_1

    .line 144
    .line 145
    const/4 v0, 0x0

    .line 146
    iput-object v0, p6, LKi/n;->b:Ljava/lang/Object;

    .line 147
    .line 148
    :cond_1
    iput-object p3, p4, Li1/F;->b:LKi/n;

    .line 149
    .line 150
    iput-object p4, p3, LKi/n;->b:Ljava/lang/Object;

    .line 151
    .line 152
    invoke-virtual {p0, p3}, LR1/b;->setOnRequestDisallowInterceptTouchEvent$ui(Loi/l;)V

    .line 153
    .line 154
    .line 155
    invoke-interface {p1, p4}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    new-instance p3, LR1/b$i;

    .line 160
    .line 161
    invoke-direct {p3, p2, p5, p2}, LR1/b$i;-><init>(LR1/s;Lo1/E;LR1/s;)V

    .line 162
    .line 163
    .line 164
    invoke-static {p1, p3}, LS0/l;->a(LO0/i;Loi/l;)LO0/i;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    new-instance p3, LR1/b$j;

    .line 169
    .line 170
    invoke-direct {p3, p2, p5}, LR1/b$j;-><init>(LR1/s;Lo1/E;)V

    .line 171
    .line 172
    .line 173
    invoke-static {p1, p3}, Lm1/n0;->a(LO0/i;Loi/l;)LO0/i;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    new-instance p3, LR1/f;

    .line 178
    .line 179
    new-instance p4, LR1/b$k;

    .line 180
    .line 181
    invoke-direct {p4, p2}, LR1/b$k;-><init>(LR1/s;)V

    .line 182
    .line 183
    .line 184
    invoke-direct {p3, p4}, LR1/f;-><init>(LR1/b$k;)V

    .line 185
    .line 186
    .line 187
    invoke-interface {p1, p3}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    iget-object p3, p0, LR1/b;->h:LO0/i;

    .line 192
    .line 193
    invoke-interface {p3, p1}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 194
    .line 195
    .line 196
    move-result-object p3

    .line 197
    invoke-virtual {p5, p3}, Lo1/E;->j(LO0/i;)V

    .line 198
    .line 199
    .line 200
    new-instance p3, LR1/b$c;

    .line 201
    .line 202
    invoke-direct {p3, p5, p1}, LR1/b$c;-><init>(Lo1/E;LO0/i;)V

    .line 203
    .line 204
    .line 205
    iput-object p3, p0, LR1/b;->j:Loi/l;

    .line 206
    .line 207
    iget-object p1, p0, LR1/b;->k:LO1/c;

    .line 208
    .line 209
    invoke-virtual {p5, p1}, Lo1/E;->k0(LO1/c;)V

    .line 210
    .line 211
    .line 212
    new-instance p1, LR1/b$d;

    .line 213
    .line 214
    invoke-direct {p1, p5}, LR1/b$d;-><init>(Lo1/E;)V

    .line 215
    .line 216
    .line 217
    iput-object p1, p0, LR1/b;->l:Loi/l;

    .line 218
    .line 219
    new-instance p1, LR1/b$e;

    .line 220
    .line 221
    invoke-direct {p1, p2, p5}, LR1/b$e;-><init>(LR1/s;Lo1/E;)V

    .line 222
    .line 223
    .line 224
    iput-object p1, p5, Lo1/E;->p0:LR1/b$e;

    .line 225
    .line 226
    new-instance p1, LR1/b$f;

    .line 227
    .line 228
    invoke-direct {p1, p2}, LR1/b$f;-><init>(LR1/s;)V

    .line 229
    .line 230
    .line 231
    iput-object p1, p5, Lo1/E;->q0:LR1/b$f;

    .line 232
    .line 233
    new-instance p1, LR1/b$g;

    .line 234
    .line 235
    invoke-direct {p1, p2, p5}, LR1/b$g;-><init>(LR1/s;Lo1/E;)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {p5, p1}, Lo1/E;->d(Lm1/a0;)V

    .line 239
    .line 240
    .line 241
    iput-object p5, p0, LR1/b;->e0:Lo1/E;

    .line 242
    .line 243
    return-void
.end method

.method public static final synthetic b(LR1/s;)Lo1/A0;
    .locals 0

    .line 1
    invoke-direct {p0}, LR1/b;->getSnapshotObserver()Lo1/A0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final c(LR1/s;III)I
    .locals 1

    .line 1
    const/high16 p0, 0x40000000    # 2.0f

    .line 2
    .line 3
    if-gez p3, :cond_3

    .line 4
    .line 5
    if-ne p1, p2, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, -0x2

    .line 9
    const v0, 0x7fffffff

    .line 10
    .line 11
    .line 12
    if-ne p3, p1, :cond_1

    .line 13
    .line 14
    if-eq p2, v0, :cond_1

    .line 15
    .line 16
    const/high16 p0, -0x80000000

    .line 17
    .line 18
    invoke-static {p2, p0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    return p0

    .line 23
    :cond_1
    const/4 p1, -0x1

    .line 24
    if-ne p3, p1, :cond_2

    .line 25
    .line 26
    if-eq p2, v0, :cond_2

    .line 27
    .line 28
    invoke-static {p2, p0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    return p0

    .line 33
    :cond_2
    const/4 p0, 0x0

    .line 34
    invoke-static {p0, p0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    return p0

    .line 39
    :cond_3
    :goto_0
    invoke-static {p3, p1, p2}, Lui/j;->h(III)I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    invoke-static {p1, p0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    return p0
.end method

.method public static d(Ln2/b;IIII)Ln2/b;
    .locals 2

    .line 1
    iget v0, p0, Ln2/b;->a:I

    .line 2
    .line 3
    sub-int/2addr v0, p1

    .line 4
    const/4 p1, 0x0

    .line 5
    if-gez v0, :cond_0

    .line 6
    .line 7
    move v0, p1

    .line 8
    :cond_0
    iget v1, p0, Ln2/b;->b:I

    .line 9
    .line 10
    sub-int/2addr v1, p2

    .line 11
    if-gez v1, :cond_1

    .line 12
    .line 13
    move v1, p1

    .line 14
    :cond_1
    iget p2, p0, Ln2/b;->c:I

    .line 15
    .line 16
    sub-int/2addr p2, p3

    .line 17
    if-gez p2, :cond_2

    .line 18
    .line 19
    move p2, p1

    .line 20
    :cond_2
    iget p0, p0, Ln2/b;->d:I

    .line 21
    .line 22
    sub-int/2addr p0, p4

    .line 23
    if-gez p0, :cond_3

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_3
    move p1, p0

    .line 27
    :goto_0
    invoke-static {v0, v1, p2, p1}, Ln2/b;->a(IIII)Ln2/b;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method

.method private final getSnapshotObserver()Lo1/A0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string v0, "Expected AndroidViewHolder to be attached when observing reads."

    .line 8
    .line 9
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, LR1/b;->c:Lo1/q0;

    .line 13
    .line 14
    invoke-interface {p0}, Lo1/q0;->getSnapshotObserver()Lo1/A0;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method


# virtual methods
.method public final Z0()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public final a()V
    .locals 0

    .line 1
    iget-object p0, p0, LR1/b;->g:Loi/a;

    .line 2
    .line 3
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final e()V
    .locals 1

    .line 1
    iget-object v0, p0, LR1/b;->f:Loi/a;

    .line 2
    .line 3
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/ViewGroup;->removeAllViewsInLayout()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final f(Landroid/view/View;Lx2/V;)Lx2/V;
    .locals 0

    .line 1
    new-instance p1, Lx2/V;

    .line 2
    .line 3
    invoke-direct {p1, p2}, Lx2/V;-><init>(Lx2/V;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LR1/b;->M:Lx2/V;

    .line 7
    .line 8
    invoke-virtual {p0, p2}, LR1/b;->h(Lx2/V;)Lx2/V;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final g()V
    .locals 2

    .line 1
    iget-object v0, p0, LR1/b;->b:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-eq v1, p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object p0, p0, LR1/b;->f:Loi/a;

    .line 14
    .line 15
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final gatherTransparentRegion(Landroid/graphics/Region;)Z
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    iget-object v1, p0, LR1/b;->W:[I

    .line 6
    .line 7
    invoke-virtual {p0, v1}, Landroid/view/View;->getLocationInWindow([I)V

    .line 8
    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    aget v4, v1, v2

    .line 12
    .line 13
    aget v5, v1, v0

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    add-int v6, v2, v4

    .line 20
    .line 21
    aget v1, v1, v0

    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    add-int v7, p0, v1

    .line 28
    .line 29
    sget-object v8, Landroid/graphics/Region$Op;->DIFFERENCE:Landroid/graphics/Region$Op;

    .line 30
    .line 31
    move-object v3, p1

    .line 32
    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Region;->op(IIIILandroid/graphics/Region$Op;)Z

    .line 33
    .line 34
    .line 35
    return v0
.end method

.method public getAccessibilityClassName()Ljava/lang/CharSequence;
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final getDensity()LO1/c;
    .locals 0

    .line 1
    iget-object p0, p0, LR1/b;->k:LO1/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getInteropView()Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, LR1/b;->b:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLayoutNode()Lo1/E;
    .locals 0

    .line 1
    iget-object p0, p0, LR1/b;->e0:Lo1/E;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLayoutParams()Landroid/view/ViewGroup$LayoutParams;
    .locals 1

    .line 1
    iget-object p0, p0, LR1/b;->b:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    new-instance p0, Landroid/view/ViewGroup$LayoutParams;

    .line 10
    .line 11
    const/4 v0, -0x1

    .line 12
    invoke-direct {p0, v0, v0}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-object p0
.end method

.method public final getLifecycleOwner()Landroidx/lifecycle/C;
    .locals 0

    .line 1
    iget-object p0, p0, LR1/b;->x:Landroidx/lifecycle/C;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getModifier()LO0/i;
    .locals 0

    .line 1
    iget-object p0, p0, LR1/b;->h:LO0/i;

    .line 2
    .line 3
    return-object p0
.end method

.method public getNestedScrollAxes()I
    .locals 1

    .line 1
    iget-object p0, p0, LR1/b;->c0:Lx2/p;

    .line 2
    .line 3
    iget v0, p0, Lx2/p;->a:I

    .line 4
    .line 5
    iget p0, p0, Lx2/p;->b:I

    .line 6
    .line 7
    or-int/2addr p0, v0

    .line 8
    return p0
.end method

.method public final getOnDensityChanged$ui()Loi/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/l<",
            "LO1/c;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LR1/b;->l:Loi/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getOnModifierChanged$ui()Loi/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/l<",
            "LO0/i;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LR1/b;->j:Loi/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getOnRequestDisallowInterceptTouchEvent$ui()Loi/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/l<",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LR1/b;->V:Loi/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRelease()Loi/a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LR1/b;->g:Loi/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getReset()Loi/a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LR1/b;->f:Loi/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSavedStateRegistryOwner()Lk5/e;
    .locals 0

    .line 1
    iget-object p0, p0, LR1/b;->y:Lk5/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getUpdate()Loi/a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LR1/b;->d:Loi/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getView()Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, LR1/b;->b:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public final h(Lx2/V;)Lx2/V;
    .locals 13

    .line 1
    iget-object v0, p1, Lx2/V;->a:Lx2/V$k;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    invoke-virtual {v0, v1}, Lx2/V$k;->g(I)Ln2/b;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    sget-object v2, Ln2/b;->e:Ln2/b;

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ln2/b;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    const/16 v1, -0x9

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lx2/V$k;->h(I)Ln2/b;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1, v2}, Ln2/b;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    invoke-virtual {v0}, Lx2/V$k;->f()Lx2/e;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-eqz v0, :cond_6

    .line 33
    .line 34
    :cond_0
    iget-object p0, p0, LR1/b;->e0:Lo1/E;

    .line 35
    .line 36
    iget-object p0, p0, Lo1/E;->i0:Lo1/b0;

    .line 37
    .line 38
    iget-object p0, p0, Lo1/b0;->c:Lo1/v;

    .line 39
    .line 40
    iget-object v0, p0, Lo1/v;->z0:Lo1/I0;

    .line 41
    .line 42
    iget-boolean v0, v0, LO0/i$c;->H:Z

    .line 43
    .line 44
    if-nez v0, :cond_1

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    const-wide/16 v0, 0x0

    .line 48
    .line 49
    invoke-virtual {p0, v0, v1}, Lo1/d0;->I(J)J

    .line 50
    .line 51
    .line 52
    move-result-wide v0

    .line 53
    invoke-static {v0, v1}, LE1/M;->s(J)J

    .line 54
    .line 55
    .line 56
    move-result-wide v0

    .line 57
    const/16 v2, 0x20

    .line 58
    .line 59
    shr-long v3, v0, v2

    .line 60
    .line 61
    long-to-int v3, v3

    .line 62
    const/4 v4, 0x0

    .line 63
    if-gez v3, :cond_2

    .line 64
    .line 65
    move v3, v4

    .line 66
    :cond_2
    const-wide v5, 0xffffffffL

    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    and-long/2addr v0, v5

    .line 72
    long-to-int v0, v0

    .line 73
    if-gez v0, :cond_3

    .line 74
    .line 75
    move v0, v4

    .line 76
    :cond_3
    invoke-static {p0}, LGj/a;->m(Lm1/A;)Lm1/A;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-interface {v1}, Lm1/A;->a()J

    .line 81
    .line 82
    .line 83
    move-result-wide v7

    .line 84
    shr-long v9, v7, v2

    .line 85
    .line 86
    long-to-int v1, v9

    .line 87
    and-long/2addr v7, v5

    .line 88
    long-to-int v7, v7

    .line 89
    iget-wide v8, p0, Lm1/y0;->c:J

    .line 90
    .line 91
    shr-long v10, v8, v2

    .line 92
    .line 93
    long-to-int v10, v10

    .line 94
    and-long/2addr v8, v5

    .line 95
    long-to-int v8, v8

    .line 96
    int-to-float v9, v10

    .line 97
    int-to-float v8, v8

    .line 98
    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 99
    .line 100
    .line 101
    move-result v9

    .line 102
    int-to-long v9, v9

    .line 103
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 104
    .line 105
    .line 106
    move-result v8

    .line 107
    int-to-long v11, v8

    .line 108
    shl-long v8, v9, v2

    .line 109
    .line 110
    and-long v10, v11, v5

    .line 111
    .line 112
    or-long/2addr v8, v10

    .line 113
    invoke-virtual {p0, v8, v9}, Lo1/d0;->I(J)J

    .line 114
    .line 115
    .line 116
    move-result-wide v8

    .line 117
    invoke-static {v8, v9}, LE1/M;->s(J)J

    .line 118
    .line 119
    .line 120
    move-result-wide v8

    .line 121
    shr-long v10, v8, v2

    .line 122
    .line 123
    long-to-int p0, v10

    .line 124
    sub-int/2addr v1, p0

    .line 125
    if-gez v1, :cond_4

    .line 126
    .line 127
    move v1, v4

    .line 128
    :cond_4
    and-long/2addr v5, v8

    .line 129
    long-to-int p0, v5

    .line 130
    sub-int/2addr v7, p0

    .line 131
    if-gez v7, :cond_5

    .line 132
    .line 133
    goto :goto_0

    .line 134
    :cond_5
    move v4, v7

    .line 135
    :goto_0
    if-nez v3, :cond_7

    .line 136
    .line 137
    if-nez v0, :cond_7

    .line 138
    .line 139
    if-nez v1, :cond_7

    .line 140
    .line 141
    if-nez v4, :cond_7

    .line 142
    .line 143
    :cond_6
    :goto_1
    return-object p1

    .line 144
    :cond_7
    iget-object p0, p1, Lx2/V;->a:Lx2/V$k;

    .line 145
    .line 146
    invoke-virtual {p0, v3, v0, v1, v4}, Lx2/V$k;->n(IIII)Lx2/V;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    return-object p0
.end method

.method public final i(Landroid/view/View;Landroid/view/View;II)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    iget-object p0, p0, LR1/b;->c0:Lx2/p;

    .line 3
    .line 4
    if-ne p4, p1, :cond_0

    .line 5
    .line 6
    iput p3, p0, Lx2/p;->b:I

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iput p3, p0, Lx2/p;->a:I

    .line 10
    .line 11
    return-void
.end method

.method public final invalidateChildInParent([ILandroid/graphics/Rect;)Landroid/view/ViewParent;
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->invalidateChildInParent([ILandroid/graphics/Rect;)Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, LR1/b;->d0:Z

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    new-instance p1, LR1/a;

    .line 9
    .line 10
    iget-object p2, p0, LR1/b;->U:LR1/b$p;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-direct {p1, p2, v0}, LR1/a;-><init>(Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, LR1/b;->b:Landroid/view/View;

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p0, p0, LR1/b;->e0:Lo1/E;

    .line 23
    .line 24
    invoke-virtual {p0}, Lo1/E;->N()V

    .line 25
    .line 26
    .line 27
    :goto_0
    const/4 p0, 0x0

    .line 28
    return-object p0
.end method

.method public final isNestedScrollingEnabled()Z
    .locals 0

    .line 1
    iget-object p0, p0, LR1/b;->b:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->isNestedScrollingEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final j(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object p0, p0, LR1/b;->c0:Lx2/p;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    const/4 v0, 0x0

    .line 5
    if-ne p2, p1, :cond_0

    .line 6
    .line 7
    iput v0, p0, Lx2/p;->b:I

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iput v0, p0, Lx2/p;->a:I

    .line 11
    .line 12
    return-void
.end method

.method public final k(Landroid/view/View;II[II)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LR1/b;->b:Landroid/view/View;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/view/View;->isNestedScrollingEnabled()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    move/from16 v1, p2

    .line 13
    .line 14
    int-to-float v1, v1

    .line 15
    const/4 v2, -0x1

    .line 16
    int-to-float v2, v2

    .line 17
    mul-float/2addr v1, v2

    .line 18
    move/from16 v3, p3

    .line 19
    .line 20
    int-to-float v3, v3

    .line 21
    mul-float/2addr v3, v2

    .line 22
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    int-to-long v1, v1

    .line 27
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    int-to-long v3, v3

    .line 32
    const/16 v5, 0x20

    .line 33
    .line 34
    shl-long/2addr v1, v5

    .line 35
    const-wide v6, 0xffffffffL

    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    and-long/2addr v3, v6

    .line 41
    or-long/2addr v1, v3

    .line 42
    const/4 v3, 0x1

    .line 43
    if-nez p5, :cond_1

    .line 44
    .line 45
    move v4, v3

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    const/4 v4, 0x2

    .line 48
    :goto_0
    iget-object v0, v0, LR1/b;->a:Lh1/b;

    .line 49
    .line 50
    iget-object v0, v0, Lh1/b;->a:Lh1/g;

    .line 51
    .line 52
    const/4 v8, 0x0

    .line 53
    const/4 v9, 0x0

    .line 54
    if-eqz v0, :cond_f

    .line 55
    .line 56
    iget-boolean v10, v0, LO0/i$c;->H:Z

    .line 57
    .line 58
    if-eqz v10, :cond_f

    .line 59
    .line 60
    iget-object v10, v0, LO0/i$c;->a:LO0/i$c;

    .line 61
    .line 62
    iget-boolean v10, v10, LO0/i$c;->H:Z

    .line 63
    .line 64
    if-nez v10, :cond_2

    .line 65
    .line 66
    const-string v10, "visitAncestors called on an unattached node"

    .line 67
    .line 68
    invoke-static {v10}, Ll1/a;->b(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    :cond_2
    iget-object v10, v0, LO0/i$c;->a:LO0/i$c;

    .line 72
    .line 73
    iget-object v10, v10, LO0/i$c;->e:LO0/i$c;

    .line 74
    .line 75
    invoke-static {v0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 76
    .line 77
    .line 78
    move-result-object v11

    .line 79
    :goto_1
    if-eqz v11, :cond_e

    .line 80
    .line 81
    iget-object v12, v11, Lo1/E;->i0:Lo1/b0;

    .line 82
    .line 83
    iget-object v12, v12, Lo1/b0;->f:LO0/i$c;

    .line 84
    .line 85
    iget v12, v12, LO0/i$c;->d:I

    .line 86
    .line 87
    const/high16 v13, 0x40000

    .line 88
    .line 89
    and-int/2addr v12, v13

    .line 90
    if-eqz v12, :cond_c

    .line 91
    .line 92
    :goto_2
    if-eqz v10, :cond_c

    .line 93
    .line 94
    iget v12, v10, LO0/i$c;->c:I

    .line 95
    .line 96
    and-int/2addr v12, v13

    .line 97
    if-eqz v12, :cond_b

    .line 98
    .line 99
    move-object v14, v9

    .line 100
    move-object v12, v10

    .line 101
    :goto_3
    if-eqz v12, :cond_b

    .line 102
    .line 103
    instance-of v15, v12, Lo1/L0;

    .line 104
    .line 105
    if-eqz v15, :cond_4

    .line 106
    .line 107
    check-cast v12, Lo1/L0;

    .line 108
    .line 109
    invoke-virtual {v0}, Lh1/g;->x()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v15

    .line 113
    move/from16 p1, v5

    .line 114
    .line 115
    invoke-interface {v12}, Lo1/L0;->x()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    invoke-static {v15, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v5

    .line 123
    if-eqz v5, :cond_3

    .line 124
    .line 125
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 126
    .line 127
    .line 128
    move-result-object v5

    .line 129
    const-class v15, Lh1/g;

    .line 130
    .line 131
    if-ne v15, v5, :cond_3

    .line 132
    .line 133
    move-object v9, v12

    .line 134
    :goto_4
    move-wide/from16 p2, v6

    .line 135
    .line 136
    goto/16 :goto_a

    .line 137
    .line 138
    :cond_3
    move-wide/from16 p2, v6

    .line 139
    .line 140
    goto :goto_8

    .line 141
    :cond_4
    move/from16 p1, v5

    .line 142
    .line 143
    iget v5, v12, LO0/i$c;->c:I

    .line 144
    .line 145
    and-int/2addr v5, v13

    .line 146
    if-eqz v5, :cond_3

    .line 147
    .line 148
    instance-of v5, v12, Lo1/m;

    .line 149
    .line 150
    if-eqz v5, :cond_3

    .line 151
    .line 152
    move-object v5, v12

    .line 153
    check-cast v5, Lo1/m;

    .line 154
    .line 155
    iget-object v5, v5, Lo1/m;->M:LO0/i$c;

    .line 156
    .line 157
    move v15, v8

    .line 158
    :goto_5
    if-eqz v5, :cond_9

    .line 159
    .line 160
    move-wide/from16 p2, v6

    .line 161
    .line 162
    iget v6, v5, LO0/i$c;->c:I

    .line 163
    .line 164
    and-int/2addr v6, v13

    .line 165
    if-eqz v6, :cond_8

    .line 166
    .line 167
    add-int/lit8 v15, v15, 0x1

    .line 168
    .line 169
    if-ne v15, v3, :cond_5

    .line 170
    .line 171
    move-object v12, v5

    .line 172
    goto :goto_6

    .line 173
    :cond_5
    if-nez v14, :cond_6

    .line 174
    .line 175
    new-instance v14, LB0/c;

    .line 176
    .line 177
    const/16 v6, 0x10

    .line 178
    .line 179
    new-array v6, v6, [LO0/i$c;

    .line 180
    .line 181
    invoke-direct {v14, v8, v6}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    :cond_6
    if-eqz v12, :cond_7

    .line 185
    .line 186
    invoke-virtual {v14, v12}, LB0/c;->e(Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    move-object v12, v9

    .line 190
    :cond_7
    invoke-virtual {v14, v5}, LB0/c;->e(Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    :cond_8
    :goto_6
    iget-object v5, v5, LO0/i$c;->f:LO0/i$c;

    .line 194
    .line 195
    move-wide/from16 v6, p2

    .line 196
    .line 197
    goto :goto_5

    .line 198
    :cond_9
    move-wide/from16 p2, v6

    .line 199
    .line 200
    if-ne v15, v3, :cond_a

    .line 201
    .line 202
    :goto_7
    move/from16 v5, p1

    .line 203
    .line 204
    move-wide/from16 v6, p2

    .line 205
    .line 206
    goto :goto_3

    .line 207
    :cond_a
    :goto_8
    invoke-static {v14}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 208
    .line 209
    .line 210
    move-result-object v12

    .line 211
    goto :goto_7

    .line 212
    :cond_b
    move/from16 p1, v5

    .line 213
    .line 214
    move-wide/from16 p2, v6

    .line 215
    .line 216
    iget-object v10, v10, LO0/i$c;->e:LO0/i$c;

    .line 217
    .line 218
    move/from16 v5, p1

    .line 219
    .line 220
    move-wide/from16 v6, p2

    .line 221
    .line 222
    goto/16 :goto_2

    .line 223
    .line 224
    :cond_c
    move/from16 p1, v5

    .line 225
    .line 226
    move-wide/from16 p2, v6

    .line 227
    .line 228
    invoke-virtual {v11}, Lo1/E;->H()Lo1/E;

    .line 229
    .line 230
    .line 231
    move-result-object v11

    .line 232
    if-eqz v11, :cond_d

    .line 233
    .line 234
    iget-object v5, v11, Lo1/E;->i0:Lo1/b0;

    .line 235
    .line 236
    if-eqz v5, :cond_d

    .line 237
    .line 238
    iget-object v5, v5, Lo1/b0;->e:Lo1/I0;

    .line 239
    .line 240
    move-object v10, v5

    .line 241
    goto :goto_9

    .line 242
    :cond_d
    move-object v10, v9

    .line 243
    :goto_9
    move/from16 v5, p1

    .line 244
    .line 245
    move-wide/from16 v6, p2

    .line 246
    .line 247
    goto/16 :goto_1

    .line 248
    .line 249
    :cond_e
    move/from16 p1, v5

    .line 250
    .line 251
    goto :goto_4

    .line 252
    :goto_a
    check-cast v9, Lh1/g;

    .line 253
    .line 254
    goto :goto_b

    .line 255
    :cond_f
    move/from16 p1, v5

    .line 256
    .line 257
    move-wide/from16 p2, v6

    .line 258
    .line 259
    :goto_b
    if-eqz v9, :cond_10

    .line 260
    .line 261
    invoke-virtual {v9, v4, v1, v2}, Lh1/g;->V(IJ)J

    .line 262
    .line 263
    .line 264
    move-result-wide v0

    .line 265
    goto :goto_c

    .line 266
    :cond_10
    const-wide/16 v0, 0x0

    .line 267
    .line 268
    :goto_c
    shr-long v4, v0, p1

    .line 269
    .line 270
    long-to-int v2, v4

    .line 271
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 272
    .line 273
    .line 274
    move-result v2

    .line 275
    invoke-static {v2}, Lcom/apple/android/music/library3/librarypin/q;->h(F)I

    .line 276
    .line 277
    .line 278
    move-result v2

    .line 279
    aput v2, p4, v8

    .line 280
    .line 281
    and-long v0, v0, p2

    .line 282
    .line 283
    long-to-int v0, v0

    .line 284
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 285
    .line 286
    .line 287
    move-result v0

    .line 288
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/q;->h(F)I

    .line 289
    .line 290
    .line 291
    move-result v0

    .line 292
    aput v0, p4, v3

    .line 293
    .line 294
    return-void
.end method

.method public final m(Landroid/view/View;IIIII[I)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LR1/b;->b:Landroid/view/View;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/view/View;->isNestedScrollingEnabled()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    move/from16 v1, p2

    .line 13
    .line 14
    int-to-float v1, v1

    .line 15
    const/4 v2, -0x1

    .line 16
    int-to-float v2, v2

    .line 17
    mul-float/2addr v1, v2

    .line 18
    move/from16 v3, p3

    .line 19
    .line 20
    int-to-float v3, v3

    .line 21
    mul-float/2addr v3, v2

    .line 22
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    int-to-long v4, v1

    .line 27
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    int-to-long v6, v1

    .line 32
    const/16 v1, 0x20

    .line 33
    .line 34
    shl-long v3, v4, v1

    .line 35
    .line 36
    const-wide v8, 0xffffffffL

    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    and-long v5, v6, v8

    .line 42
    .line 43
    or-long/2addr v3, v5

    .line 44
    move/from16 v5, p4

    .line 45
    .line 46
    int-to-float v5, v5

    .line 47
    mul-float/2addr v5, v2

    .line 48
    move/from16 v6, p5

    .line 49
    .line 50
    int-to-float v6, v6

    .line 51
    mul-float/2addr v6, v2

    .line 52
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    int-to-long v10, v2

    .line 57
    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    int-to-long v5, v2

    .line 62
    shl-long/2addr v10, v1

    .line 63
    and-long/2addr v5, v8

    .line 64
    or-long/2addr v5, v10

    .line 65
    const/4 v2, 0x1

    .line 66
    if-nez p6, :cond_1

    .line 67
    .line 68
    move v7, v2

    .line 69
    goto :goto_0

    .line 70
    :cond_1
    const/4 v7, 0x2

    .line 71
    :goto_0
    iget-object v0, v0, LR1/b;->a:Lh1/b;

    .line 72
    .line 73
    iget-object v0, v0, Lh1/b;->a:Lh1/g;

    .line 74
    .line 75
    const/4 v10, 0x0

    .line 76
    if-eqz v0, :cond_e

    .line 77
    .line 78
    iget-boolean v12, v0, LO0/i$c;->H:Z

    .line 79
    .line 80
    if-eqz v12, :cond_e

    .line 81
    .line 82
    iget-object v12, v0, LO0/i$c;->a:LO0/i$c;

    .line 83
    .line 84
    iget-boolean v12, v12, LO0/i$c;->H:Z

    .line 85
    .line 86
    if-nez v12, :cond_2

    .line 87
    .line 88
    const-string v12, "visitAncestors called on an unattached node"

    .line 89
    .line 90
    invoke-static {v12}, Ll1/a;->b(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    :cond_2
    iget-object v12, v0, LO0/i$c;->a:LO0/i$c;

    .line 94
    .line 95
    iget-object v12, v12, LO0/i$c;->e:LO0/i$c;

    .line 96
    .line 97
    invoke-static {v0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 98
    .line 99
    .line 100
    move-result-object v13

    .line 101
    :goto_1
    if-eqz v13, :cond_d

    .line 102
    .line 103
    iget-object v14, v13, Lo1/E;->i0:Lo1/b0;

    .line 104
    .line 105
    iget-object v14, v14, Lo1/b0;->f:LO0/i$c;

    .line 106
    .line 107
    iget v14, v14, LO0/i$c;->d:I

    .line 108
    .line 109
    const/high16 v15, 0x40000

    .line 110
    .line 111
    and-int/2addr v14, v15

    .line 112
    if-eqz v14, :cond_b

    .line 113
    .line 114
    :goto_2
    if-eqz v12, :cond_b

    .line 115
    .line 116
    iget v14, v12, LO0/i$c;->c:I

    .line 117
    .line 118
    and-int/2addr v14, v15

    .line 119
    if-eqz v14, :cond_a

    .line 120
    .line 121
    move-object v14, v12

    .line 122
    const/16 v16, 0x0

    .line 123
    .line 124
    :goto_3
    if-eqz v14, :cond_a

    .line 125
    .line 126
    move/from16 v17, v1

    .line 127
    .line 128
    instance-of v1, v14, Lo1/L0;

    .line 129
    .line 130
    if-eqz v1, :cond_3

    .line 131
    .line 132
    check-cast v14, Lo1/L0;

    .line 133
    .line 134
    invoke-virtual {v0}, Lh1/g;->x()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    move-wide/from16 v18, v8

    .line 139
    .line 140
    invoke-interface {v14}, Lo1/L0;->x()Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v8

    .line 144
    invoke-static {v1, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v1

    .line 148
    if-eqz v1, :cond_9

    .line 149
    .line 150
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    const-class v8, Lh1/g;

    .line 155
    .line 156
    if-ne v8, v1, :cond_9

    .line 157
    .line 158
    move-object v11, v14

    .line 159
    goto/16 :goto_9

    .line 160
    .line 161
    :cond_3
    move-wide/from16 v18, v8

    .line 162
    .line 163
    iget v1, v14, LO0/i$c;->c:I

    .line 164
    .line 165
    and-int/2addr v1, v15

    .line 166
    if-eqz v1, :cond_9

    .line 167
    .line 168
    instance-of v1, v14, Lo1/m;

    .line 169
    .line 170
    if-eqz v1, :cond_9

    .line 171
    .line 172
    move-object v1, v14

    .line 173
    check-cast v1, Lo1/m;

    .line 174
    .line 175
    iget-object v1, v1, Lo1/m;->M:LO0/i$c;

    .line 176
    .line 177
    move v8, v10

    .line 178
    :goto_4
    if-eqz v1, :cond_8

    .line 179
    .line 180
    iget v9, v1, LO0/i$c;->c:I

    .line 181
    .line 182
    and-int/2addr v9, v15

    .line 183
    if-eqz v9, :cond_7

    .line 184
    .line 185
    add-int/lit8 v8, v8, 0x1

    .line 186
    .line 187
    if-ne v8, v2, :cond_4

    .line 188
    .line 189
    move-object v14, v1

    .line 190
    goto :goto_6

    .line 191
    :cond_4
    if-nez v16, :cond_5

    .line 192
    .line 193
    new-instance v9, LB0/c;

    .line 194
    .line 195
    const/16 v11, 0x10

    .line 196
    .line 197
    new-array v11, v11, [LO0/i$c;

    .line 198
    .line 199
    invoke-direct {v9, v10, v11}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 200
    .line 201
    .line 202
    goto :goto_5

    .line 203
    :cond_5
    move-object/from16 v9, v16

    .line 204
    .line 205
    :goto_5
    if-eqz v14, :cond_6

    .line 206
    .line 207
    invoke-virtual {v9, v14}, LB0/c;->e(Ljava/lang/Object;)V

    .line 208
    .line 209
    .line 210
    const/4 v14, 0x0

    .line 211
    :cond_6
    invoke-virtual {v9, v1}, LB0/c;->e(Ljava/lang/Object;)V

    .line 212
    .line 213
    .line 214
    move-object/from16 v16, v9

    .line 215
    .line 216
    :cond_7
    :goto_6
    iget-object v1, v1, LO0/i$c;->f:LO0/i$c;

    .line 217
    .line 218
    goto :goto_4

    .line 219
    :cond_8
    if-ne v8, v2, :cond_9

    .line 220
    .line 221
    :goto_7
    move/from16 v1, v17

    .line 222
    .line 223
    move-wide/from16 v8, v18

    .line 224
    .line 225
    goto :goto_3

    .line 226
    :cond_9
    invoke-static/range {v16 .. v16}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 227
    .line 228
    .line 229
    move-result-object v14

    .line 230
    goto :goto_7

    .line 231
    :cond_a
    move/from16 v17, v1

    .line 232
    .line 233
    move-wide/from16 v18, v8

    .line 234
    .line 235
    iget-object v12, v12, LO0/i$c;->e:LO0/i$c;

    .line 236
    .line 237
    move/from16 v1, v17

    .line 238
    .line 239
    move-wide/from16 v8, v18

    .line 240
    .line 241
    goto :goto_2

    .line 242
    :cond_b
    move/from16 v17, v1

    .line 243
    .line 244
    move-wide/from16 v18, v8

    .line 245
    .line 246
    invoke-virtual {v13}, Lo1/E;->H()Lo1/E;

    .line 247
    .line 248
    .line 249
    move-result-object v13

    .line 250
    if-eqz v13, :cond_c

    .line 251
    .line 252
    iget-object v1, v13, Lo1/E;->i0:Lo1/b0;

    .line 253
    .line 254
    if-eqz v1, :cond_c

    .line 255
    .line 256
    iget-object v1, v1, Lo1/b0;->e:Lo1/I0;

    .line 257
    .line 258
    move-object v12, v1

    .line 259
    goto :goto_8

    .line 260
    :cond_c
    const/4 v12, 0x0

    .line 261
    :goto_8
    move/from16 v1, v17

    .line 262
    .line 263
    move-wide/from16 v8, v18

    .line 264
    .line 265
    goto/16 :goto_1

    .line 266
    .line 267
    :cond_d
    move/from16 v17, v1

    .line 268
    .line 269
    move-wide/from16 v18, v8

    .line 270
    .line 271
    const/4 v11, 0x0

    .line 272
    :goto_9
    check-cast v11, Lh1/g;

    .line 273
    .line 274
    goto :goto_a

    .line 275
    :cond_e
    move/from16 v17, v1

    .line 276
    .line 277
    move-wide/from16 v18, v8

    .line 278
    .line 279
    const/4 v11, 0x0

    .line 280
    :goto_a
    if-eqz v11, :cond_f

    .line 281
    .line 282
    move-wide/from16 p2, v3

    .line 283
    .line 284
    move-wide/from16 p4, v5

    .line 285
    .line 286
    move/from16 p1, v7

    .line 287
    .line 288
    move-object/from16 p0, v11

    .line 289
    .line 290
    invoke-virtual/range {p0 .. p5}, Lh1/g;->w0(IJJ)J

    .line 291
    .line 292
    .line 293
    move-result-wide v0

    .line 294
    goto :goto_b

    .line 295
    :cond_f
    const-wide/16 v0, 0x0

    .line 296
    .line 297
    :goto_b
    shr-long v3, v0, v17

    .line 298
    .line 299
    long-to-int v3, v3

    .line 300
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 301
    .line 302
    .line 303
    move-result v3

    .line 304
    invoke-static {v3}, Lcom/apple/android/music/library3/librarypin/q;->h(F)I

    .line 305
    .line 306
    .line 307
    move-result v3

    .line 308
    aput v3, p7, v10

    .line 309
    .line 310
    and-long v0, v0, v18

    .line 311
    .line 312
    long-to-int v0, v0

    .line 313
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 314
    .line 315
    .line 316
    move-result v0

    .line 317
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/q;->h(F)I

    .line 318
    .line 319
    .line 320
    move-result v0

    .line 321
    aput v0, p7, v2

    .line 322
    .line 323
    return-void
.end method

.method public final n(Landroid/view/View;IIIII)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LR1/b;->b:Landroid/view/View;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/view/View;->isNestedScrollingEnabled()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    move/from16 v1, p2

    .line 13
    .line 14
    int-to-float v1, v1

    .line 15
    const/4 v2, -0x1

    .line 16
    int-to-float v2, v2

    .line 17
    mul-float/2addr v1, v2

    .line 18
    move/from16 v3, p3

    .line 19
    .line 20
    int-to-float v3, v3

    .line 21
    mul-float/2addr v3, v2

    .line 22
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    int-to-long v4, v1

    .line 27
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    int-to-long v6, v1

    .line 32
    const/16 v1, 0x20

    .line 33
    .line 34
    shl-long v3, v4, v1

    .line 35
    .line 36
    const-wide v8, 0xffffffffL

    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    and-long v5, v6, v8

    .line 42
    .line 43
    or-long/2addr v3, v5

    .line 44
    move/from16 v5, p4

    .line 45
    .line 46
    int-to-float v5, v5

    .line 47
    mul-float/2addr v5, v2

    .line 48
    move/from16 v6, p5

    .line 49
    .line 50
    int-to-float v6, v6

    .line 51
    mul-float/2addr v6, v2

    .line 52
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    int-to-long v10, v2

    .line 57
    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    int-to-long v5, v2

    .line 62
    shl-long v1, v10, v1

    .line 63
    .line 64
    and-long/2addr v5, v8

    .line 65
    or-long/2addr v1, v5

    .line 66
    const/4 v5, 0x1

    .line 67
    if-nez p6, :cond_1

    .line 68
    .line 69
    move v6, v5

    .line 70
    goto :goto_0

    .line 71
    :cond_1
    const/4 v6, 0x2

    .line 72
    :goto_0
    iget-object v0, v0, LR1/b;->a:Lh1/b;

    .line 73
    .line 74
    iget-object v0, v0, Lh1/b;->a:Lh1/g;

    .line 75
    .line 76
    if-eqz v0, :cond_e

    .line 77
    .line 78
    iget-boolean v8, v0, LO0/i$c;->H:Z

    .line 79
    .line 80
    if-eqz v8, :cond_e

    .line 81
    .line 82
    iget-object v8, v0, LO0/i$c;->a:LO0/i$c;

    .line 83
    .line 84
    iget-boolean v8, v8, LO0/i$c;->H:Z

    .line 85
    .line 86
    if-nez v8, :cond_2

    .line 87
    .line 88
    const-string v8, "visitAncestors called on an unattached node"

    .line 89
    .line 90
    invoke-static {v8}, Ll1/a;->b(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    :cond_2
    iget-object v8, v0, LO0/i$c;->a:LO0/i$c;

    .line 94
    .line 95
    iget-object v8, v8, LO0/i$c;->e:LO0/i$c;

    .line 96
    .line 97
    invoke-static {v0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 98
    .line 99
    .line 100
    move-result-object v9

    .line 101
    :goto_1
    if-eqz v9, :cond_d

    .line 102
    .line 103
    iget-object v10, v9, Lo1/E;->i0:Lo1/b0;

    .line 104
    .line 105
    iget-object v10, v10, Lo1/b0;->f:LO0/i$c;

    .line 106
    .line 107
    iget v10, v10, LO0/i$c;->d:I

    .line 108
    .line 109
    const/high16 v11, 0x40000

    .line 110
    .line 111
    and-int/2addr v10, v11

    .line 112
    if-eqz v10, :cond_b

    .line 113
    .line 114
    :goto_2
    if-eqz v8, :cond_b

    .line 115
    .line 116
    iget v10, v8, LO0/i$c;->c:I

    .line 117
    .line 118
    and-int/2addr v10, v11

    .line 119
    if-eqz v10, :cond_a

    .line 120
    .line 121
    move-object v10, v8

    .line 122
    const/4 v12, 0x0

    .line 123
    :goto_3
    if-eqz v10, :cond_a

    .line 124
    .line 125
    instance-of v13, v10, Lo1/L0;

    .line 126
    .line 127
    if-eqz v13, :cond_3

    .line 128
    .line 129
    check-cast v10, Lo1/L0;

    .line 130
    .line 131
    invoke-virtual {v0}, Lh1/g;->x()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v13

    .line 135
    invoke-interface {v10}, Lo1/L0;->x()Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v14

    .line 139
    invoke-static {v13, v14}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v13

    .line 143
    if-eqz v13, :cond_9

    .line 144
    .line 145
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 146
    .line 147
    .line 148
    move-result-object v13

    .line 149
    const-class v14, Lh1/g;

    .line 150
    .line 151
    if-ne v14, v13, :cond_9

    .line 152
    .line 153
    move-object v7, v10

    .line 154
    goto :goto_6

    .line 155
    :cond_3
    iget v13, v10, LO0/i$c;->c:I

    .line 156
    .line 157
    and-int/2addr v13, v11

    .line 158
    if-eqz v13, :cond_9

    .line 159
    .line 160
    instance-of v13, v10, Lo1/m;

    .line 161
    .line 162
    if-eqz v13, :cond_9

    .line 163
    .line 164
    move-object v13, v10

    .line 165
    check-cast v13, Lo1/m;

    .line 166
    .line 167
    iget-object v13, v13, Lo1/m;->M:LO0/i$c;

    .line 168
    .line 169
    const/4 v14, 0x0

    .line 170
    move v15, v14

    .line 171
    :goto_4
    if-eqz v13, :cond_8

    .line 172
    .line 173
    iget v7, v13, LO0/i$c;->c:I

    .line 174
    .line 175
    and-int/2addr v7, v11

    .line 176
    if-eqz v7, :cond_7

    .line 177
    .line 178
    add-int/lit8 v15, v15, 0x1

    .line 179
    .line 180
    if-ne v15, v5, :cond_4

    .line 181
    .line 182
    move-object v10, v13

    .line 183
    goto :goto_5

    .line 184
    :cond_4
    if-nez v12, :cond_5

    .line 185
    .line 186
    new-instance v12, LB0/c;

    .line 187
    .line 188
    const/16 v7, 0x10

    .line 189
    .line 190
    new-array v7, v7, [LO0/i$c;

    .line 191
    .line 192
    invoke-direct {v12, v14, v7}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    :cond_5
    if-eqz v10, :cond_6

    .line 196
    .line 197
    invoke-virtual {v12, v10}, LB0/c;->e(Ljava/lang/Object;)V

    .line 198
    .line 199
    .line 200
    const/4 v10, 0x0

    .line 201
    :cond_6
    invoke-virtual {v12, v13}, LB0/c;->e(Ljava/lang/Object;)V

    .line 202
    .line 203
    .line 204
    :cond_7
    :goto_5
    iget-object v13, v13, LO0/i$c;->f:LO0/i$c;

    .line 205
    .line 206
    goto :goto_4

    .line 207
    :cond_8
    if-ne v15, v5, :cond_9

    .line 208
    .line 209
    goto :goto_3

    .line 210
    :cond_9
    invoke-static {v12}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 211
    .line 212
    .line 213
    move-result-object v10

    .line 214
    goto :goto_3

    .line 215
    :cond_a
    iget-object v8, v8, LO0/i$c;->e:LO0/i$c;

    .line 216
    .line 217
    goto :goto_2

    .line 218
    :cond_b
    invoke-virtual {v9}, Lo1/E;->H()Lo1/E;

    .line 219
    .line 220
    .line 221
    move-result-object v9

    .line 222
    if-eqz v9, :cond_c

    .line 223
    .line 224
    iget-object v7, v9, Lo1/E;->i0:Lo1/b0;

    .line 225
    .line 226
    if-eqz v7, :cond_c

    .line 227
    .line 228
    iget-object v7, v7, Lo1/b0;->e:Lo1/I0;

    .line 229
    .line 230
    move-object v8, v7

    .line 231
    goto/16 :goto_1

    .line 232
    .line 233
    :cond_c
    const/4 v8, 0x0

    .line 234
    goto/16 :goto_1

    .line 235
    .line 236
    :cond_d
    const/4 v7, 0x0

    .line 237
    :goto_6
    check-cast v7, Lh1/g;

    .line 238
    .line 239
    goto :goto_7

    .line 240
    :cond_e
    const/4 v7, 0x0

    .line 241
    :goto_7
    if-eqz v7, :cond_f

    .line 242
    .line 243
    move-wide/from16 p4, v1

    .line 244
    .line 245
    move-wide/from16 p2, v3

    .line 246
    .line 247
    move/from16 p1, v6

    .line 248
    .line 249
    move-object/from16 p0, v7

    .line 250
    .line 251
    invoke-virtual/range {p0 .. p5}, Lh1/g;->w0(IJJ)J

    .line 252
    .line 253
    .line 254
    :cond_f
    return-void
.end method

.method public final o(Landroid/view/View;Landroid/view/View;II)Z
    .locals 0

    .line 1
    and-int/lit8 p0, p3, 0x2

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    if-nez p0, :cond_1

    .line 5
    .line 6
    and-int/lit8 p0, p3, 0x1

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0

    .line 13
    :cond_1
    :goto_0
    return p1
.end method

.method public final onAttachedToWindow()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LR1/b;->T:LR1/b$q;

    .line 5
    .line 6
    invoke-virtual {p0}, LR1/b$q;->invoke()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onDescendantInvalidated(Landroid/view/View;Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->onDescendantInvalidated(Landroid/view/View;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, LR1/b;->d0:Z

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    new-instance p1, LR1/a;

    .line 9
    .line 10
    iget-object p2, p0, LR1/b;->U:LR1/b$p;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-direct {p1, p2, v0}, LR1/a;-><init>(Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, LR1/b;->b:Landroid/view/View;

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    iget-object p0, p0, LR1/b;->e0:Lo1/E;

    .line 23
    .line 24
    invoke-virtual {p0}, Lo1/E;->N()V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-super {v0}, Landroid/view/ViewGroup;->onDetachedFromWindow()V

    .line 4
    .line 5
    .line 6
    invoke-direct {v0}, LR1/b;->getSnapshotObserver()Lo1/A0;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    iget-object v1, v1, Lo1/A0;->a:LM0/t;

    .line 11
    .line 12
    iget-object v2, v1, LM0/t;->g:Ljava/lang/Object;

    .line 13
    .line 14
    monitor-enter v2

    .line 15
    :try_start_0
    iget-object v1, v1, LM0/t;->f:LB0/c;

    .line 16
    .line 17
    iget v3, v1, LB0/c;->c:I

    .line 18
    .line 19
    const/4 v5, 0x0

    .line 20
    const/4 v6, 0x0

    .line 21
    :goto_0
    if-ge v5, v3, :cond_8

    .line 22
    .line 23
    iget-object v7, v1, LB0/c;->a:[Ljava/lang/Object;

    .line 24
    .line 25
    aget-object v7, v7, v5

    .line 26
    .line 27
    check-cast v7, LM0/t$a;

    .line 28
    .line 29
    iget-object v8, v7, LM0/t$a;->f:LF/K;

    .line 30
    .line 31
    invoke-virtual {v8, v0}, LF/K;->k(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v8

    .line 35
    check-cast v8, LF/G;

    .line 36
    .line 37
    if-nez v8, :cond_1

    .line 38
    .line 39
    :cond_0
    move/from16 v16, v5

    .line 40
    .line 41
    goto :goto_4

    .line 42
    :cond_1
    iget-object v9, v8, LF/N;->b:[Ljava/lang/Object;

    .line 43
    .line 44
    iget-object v10, v8, LF/N;->c:[I

    .line 45
    .line 46
    iget-object v8, v8, LF/N;->a:[J

    .line 47
    .line 48
    array-length v11, v8

    .line 49
    add-int/lit8 v11, v11, -0x2

    .line 50
    .line 51
    if-ltz v11, :cond_0

    .line 52
    .line 53
    const/4 v12, 0x0

    .line 54
    :goto_1
    aget-wide v13, v8, v12

    .line 55
    .line 56
    move/from16 v16, v5

    .line 57
    .line 58
    not-long v4, v13

    .line 59
    const/16 v17, 0x7

    .line 60
    .line 61
    shl-long v4, v4, v17

    .line 62
    .line 63
    and-long/2addr v4, v13

    .line 64
    const-wide v17, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    and-long v4, v4, v17

    .line 70
    .line 71
    cmp-long v4, v4, v17

    .line 72
    .line 73
    if-eqz v4, :cond_4

    .line 74
    .line 75
    sub-int v4, v12, v11

    .line 76
    .line 77
    not-int v4, v4

    .line 78
    ushr-int/lit8 v4, v4, 0x1f

    .line 79
    .line 80
    const/16 v5, 0x8

    .line 81
    .line 82
    rsub-int/lit8 v4, v4, 0x8

    .line 83
    .line 84
    const/4 v15, 0x0

    .line 85
    :goto_2
    if-ge v15, v4, :cond_3

    .line 86
    .line 87
    const-wide/16 v18, 0xff

    .line 88
    .line 89
    and-long v18, v13, v18

    .line 90
    .line 91
    const-wide/16 v20, 0x80

    .line 92
    .line 93
    cmp-long v18, v18, v20

    .line 94
    .line 95
    if-gez v18, :cond_2

    .line 96
    .line 97
    shl-int/lit8 v18, v12, 0x3

    .line 98
    .line 99
    add-int v18, v18, v15

    .line 100
    .line 101
    move/from16 v19, v5

    .line 102
    .line 103
    aget-object v5, v9, v18

    .line 104
    .line 105
    aget v18, v10, v18

    .line 106
    .line 107
    invoke-virtual {v7, v0, v5}, LM0/t$a;->c(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_2
    move/from16 v19, v5

    .line 112
    .line 113
    :goto_3
    shr-long v13, v13, v19

    .line 114
    .line 115
    add-int/lit8 v15, v15, 0x1

    .line 116
    .line 117
    move/from16 v5, v19

    .line 118
    .line 119
    goto :goto_2

    .line 120
    :cond_3
    if-ne v4, v5, :cond_5

    .line 121
    .line 122
    :cond_4
    if-eq v12, v11, :cond_5

    .line 123
    .line 124
    add-int/lit8 v12, v12, 0x1

    .line 125
    .line 126
    move/from16 v5, v16

    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_5
    :goto_4
    iget-object v4, v7, LM0/t$a;->f:LF/K;

    .line 130
    .line 131
    invoke-virtual {v4}, LF/V;->f()Z

    .line 132
    .line 133
    .line 134
    move-result v4

    .line 135
    if-nez v4, :cond_6

    .line 136
    .line 137
    add-int/lit8 v6, v6, 0x1

    .line 138
    .line 139
    goto :goto_5

    .line 140
    :cond_6
    if-lez v6, :cond_7

    .line 141
    .line 142
    iget-object v4, v1, LB0/c;->a:[Ljava/lang/Object;

    .line 143
    .line 144
    sub-int v5, v16, v6

    .line 145
    .line 146
    aget-object v7, v4, v16

    .line 147
    .line 148
    aput-object v7, v4, v5

    .line 149
    .line 150
    goto :goto_5

    .line 151
    :catchall_0
    move-exception v0

    .line 152
    goto :goto_6

    .line 153
    :cond_7
    :goto_5
    add-int/lit8 v5, v16, 0x1

    .line 154
    .line 155
    goto/16 :goto_0

    .line 156
    .line 157
    :cond_8
    iget-object v0, v1, LB0/c;->a:[Ljava/lang/Object;

    .line 158
    .line 159
    sub-int v4, v3, v6

    .line 160
    .line 161
    const/4 v5, 0x0

    .line 162
    invoke-static {v0, v4, v3, v5}, Ljava/util/Arrays;->fill([Ljava/lang/Object;IILjava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    iput v4, v1, LB0/c;->c:I

    .line 166
    .line 167
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 168
    .line 169
    monitor-exit v2

    .line 170
    return-void

    .line 171
    :goto_6
    monitor-exit v2

    .line 172
    throw v0
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    .line 1
    sub-int/2addr p4, p2

    .line 2
    sub-int/2addr p5, p3

    .line 3
    iget-object p0, p0, LR1/b;->b:Landroid/view/View;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-virtual {p0, p1, p1, p4, p5}, Landroid/view/View;->layout(IIII)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onMeasure(II)V
    .locals 3

    .line 1
    iget-object v0, p0, LR1/b;->b:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-eq v1, p0, :cond_0

    .line 8
    .line 9
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    const/16 v2, 0x8

    .line 26
    .line 27
    if-ne v1, v2, :cond_1

    .line 28
    .line 29
    const/4 p1, 0x0

    .line 30
    invoke-virtual {p0, p1, p1}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_1
    invoke-virtual {v0, p1, p2}, Landroid/view/View;->measure(II)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    invoke-virtual {p0, v1, v0}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 46
    .line 47
    .line 48
    iput p1, p0, LR1/b;->a0:I

    .line 49
    .line 50
    iput p2, p0, LR1/b;->b0:I

    .line 51
    .line 52
    return-void
.end method

.method public final onNestedFling(Landroid/view/View;FFZ)Z
    .locals 7

    .line 1
    iget-object p1, p0, LR1/b;->b:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->isNestedScrollingEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x0

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    return v0

    .line 11
    :cond_0
    const/high16 p1, -0x40800000    # -1.0f

    .line 12
    .line 13
    mul-float/2addr p2, p1

    .line 14
    mul-float/2addr p3, p1

    .line 15
    invoke-static {p2, p3}, LJi/e;->b(FF)J

    .line 16
    .line 17
    .line 18
    move-result-wide v4

    .line 19
    iget-object p1, p0, LR1/b;->a:Lh1/b;

    .line 20
    .line 21
    invoke-virtual {p1}, Lh1/b;->c()LNj/G;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    new-instance v1, LR1/b$l;

    .line 26
    .line 27
    const/4 v6, 0x0

    .line 28
    move-object v3, p0

    .line 29
    move v2, p4

    .line 30
    invoke-direct/range {v1 .. v6}, LR1/b$l;-><init>(ZLR1/b;JLkotlin/coroutines/Continuation;)V

    .line 31
    .line 32
    .line 33
    const/4 p0, 0x3

    .line 34
    const/4 p2, 0x0

    .line 35
    invoke-static {p1, p2, p2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 36
    .line 37
    .line 38
    return v0
.end method

.method public final onNestedPreFling(Landroid/view/View;FF)Z
    .locals 3

    .line 1
    iget-object p1, p0, LR1/b;->b:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->isNestedScrollingEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x0

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    return v0

    .line 11
    :cond_0
    const/high16 p1, -0x40800000    # -1.0f

    .line 12
    .line 13
    mul-float/2addr p2, p1

    .line 14
    mul-float/2addr p3, p1

    .line 15
    invoke-static {p2, p3}, LJi/e;->b(FF)J

    .line 16
    .line 17
    .line 18
    move-result-wide p1

    .line 19
    iget-object p3, p0, LR1/b;->a:Lh1/b;

    .line 20
    .line 21
    invoke-virtual {p3}, Lh1/b;->c()LNj/G;

    .line 22
    .line 23
    .line 24
    move-result-object p3

    .line 25
    new-instance v1, LR1/b$m;

    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    invoke-direct {v1, p0, p1, p2, v2}, LR1/b$m;-><init>(LR1/b;JLkotlin/coroutines/Continuation;)V

    .line 29
    .line 30
    .line 31
    const/4 p0, 0x3

    .line 32
    invoke-static {p3, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 33
    .line 34
    .line 35
    return v0
.end method

.method public final onWindowVisibilityChanged(I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onWindowVisibilityChanged(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final requestChildRectangleOnScreen(Landroid/view/View;Landroid/graphics/Rect;Z)Z
    .locals 0

    .line 1
    iget-object p0, p0, LR1/b;->Q:Loi/l;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/q;->r(Landroid/graphics/Rect;)LU0/d;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    :cond_1
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method public final requestDisallowInterceptTouchEvent(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, LR1/b;->V:Loi/l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v0, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->requestDisallowInterceptTouchEvent(Z)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final setDensity(LO1/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, LR1/b;->k:LO1/c;

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, LR1/b;->k:LO1/c;

    .line 6
    .line 7
    iget-object p0, p0, LR1/b;->l:Loi/l;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final setLifecycleOwner(Landroidx/lifecycle/C;)V
    .locals 1

    .line 1
    iget-object v0, p0, LR1/b;->x:Landroidx/lifecycle/C;

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, LR1/b;->x:Landroidx/lifecycle/C;

    .line 6
    .line 7
    invoke-static {p0, p1}, LJc/a;->e(Landroid/view/View;Landroidx/lifecycle/C;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final setModifier(LO0/i;)V
    .locals 1

    .line 1
    iget-object v0, p0, LR1/b;->h:LO0/i;

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, LR1/b;->h:LO0/i;

    .line 6
    .line 7
    iget-object p0, p0, LR1/b;->j:Loi/l;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final setOnDensityChanged$ui(Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "LO1/c;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LR1/b;->l:Loi/l;

    .line 2
    .line 3
    return-void
.end method

.method public final setOnModifierChanged$ui(Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "LO0/i;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LR1/b;->j:Loi/l;

    .line 2
    .line 3
    return-void
.end method

.method public final setOnRequestDisallowInterceptTouchEvent$ui(Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LR1/b;->V:Loi/l;

    .line 2
    .line 3
    return-void
.end method

.method public final setRelease(Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LR1/b;->g:Loi/a;

    .line 2
    .line 3
    return-void
.end method

.method public final setReset(Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LR1/b;->f:Loi/a;

    .line 2
    .line 3
    return-void
.end method

.method public final setSavedStateRegistryOwner(Lk5/e;)V
    .locals 1

    .line 1
    iget-object v0, p0, LR1/b;->y:Lk5/e;

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, LR1/b;->y:Lk5/e;

    .line 6
    .line 7
    invoke-static {p0, p1}, LW/K;->h(Landroid/view/View;Lk5/e;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final setUpdate(Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LR1/b;->d:Loi/a;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, LR1/b;->e:Z

    .line 5
    .line 6
    iget-object p0, p0, LR1/b;->T:LR1/b$q;

    .line 7
    .line 8
    invoke-virtual {p0}, LR1/b$q;->invoke()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final shouldDelayChildPressedState()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method
