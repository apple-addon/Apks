.class public Lcom/auraudio/music/ui/view/PointerTable;
.super Landroid/view/View;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/view/PointerTable$b;,
        Lcom/auraudio/music/ui/view/PointerTable$c;,
        Lcom/auraudio/music/ui/view/PointerTable$d;
    }
.end annotation


# static fields
.field public static final L:Ljava/lang/String; = "PointerTable"


# instance fields
.field public C:I

.field public D:I

.field public E:I

.field public H:I

.field public I:J

.field public K:Landroid/view/View$OnClickListener;

.field public a:Landroid/graphics/Paint;

.field public b:Landroid/graphics/Paint;

.field public c:Landroid/graphics/Paint;

.field public d:I

.field public e:Z

.field public f:Lcom/hiby/music/sdk/vieweffect/vu/VUData;

.field public g:[I

.field public h:I

.field public i:I

.field public j:I

.field public k:F

.field public l:F

.field public m:F

.field public n:Z

.field public o:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/ui/view/PointerTable$d;",
            ">;"
        }
    .end annotation
.end field

.field public p:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/ui/view/PointerTable$d;",
            ">;"
        }
    .end annotation
.end field

.field public q:F

.field public r:Landroid/graphics/Bitmap;

.field public s:Landroid/graphics/Bitmap;

.field public t:Landroid/graphics/Bitmap;

.field public u:F

.field public v:F

.field public w:F

.field public x:F

.field public y:[F

.field public z:[F


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    const/16 p1, 0x8

    .line 5
    .line 6
    iput p1, p0, Lcom/auraudio/music/ui/view/PointerTable;->d:I

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    iput-boolean p1, p0, Lcom/auraudio/music/ui/view/PointerTable;->e:Z

    .line 10
    .line 11
    const/4 p2, 0x2

    .line 12
    new-array v0, p2, [I

    .line 13
    .line 14
    iput-object v0, p0, Lcom/auraudio/music/ui/view/PointerTable;->g:[I

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput v0, p0, Lcom/auraudio/music/ui/view/PointerTable;->h:I

    .line 18
    .line 19
    iput v0, p0, Lcom/auraudio/music/ui/view/PointerTable;->i:I

    .line 20
    .line 21
    const/16 v1, 0xdc

    .line 22
    .line 23
    iput v1, p0, Lcom/auraudio/music/ui/view/PointerTable;->j:I

    .line 24
    .line 25
    const/high16 v1, 0x44160000    # 600.0f

    .line 26
    .line 27
    iput v1, p0, Lcom/auraudio/music/ui/view/PointerTable;->k:F

    .line 28
    .line 29
    const/high16 v1, 0x44790000    # 996.0f

    .line 30
    .line 31
    iput v1, p0, Lcom/auraudio/music/ui/view/PointerTable;->l:F

    .line 32
    .line 33
    const/high16 v1, 0x44b40000    # 1440.0f

    .line 34
    .line 35
    iput v1, p0, Lcom/auraudio/music/ui/view/PointerTable;->m:F

    .line 36
    .line 37
    iput-boolean v0, p0, Lcom/auraudio/music/ui/view/PointerTable;->n:Z

    .line 38
    .line 39
    new-instance v1, Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object v1, p0, Lcom/auraudio/music/ui/view/PointerTable;->o:Ljava/util/List;

    .line 45
    .line 46
    new-instance v1, Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 49
    .line 50
    .line 51
    iput-object v1, p0, Lcom/auraudio/music/ui/view/PointerTable;->p:Ljava/util/List;

    .line 52
    .line 53
    const/4 v1, 0x0

    .line 54
    iput v1, p0, Lcom/auraudio/music/ui/view/PointerTable;->q:F

    .line 55
    .line 56
    const/high16 v1, 0x3f800000    # 1.0f

    .line 57
    .line 58
    iput v1, p0, Lcom/auraudio/music/ui/view/PointerTable;->u:F

    .line 59
    .line 60
    iput v1, p0, Lcom/auraudio/music/ui/view/PointerTable;->v:F

    .line 61
    .line 62
    iput v1, p0, Lcom/auraudio/music/ui/view/PointerTable;->w:F

    .line 63
    .line 64
    const/high16 v1, 0x42e40000    # 114.0f

    .line 65
    .line 66
    iput v1, p0, Lcom/auraudio/music/ui/view/PointerTable;->x:F

    .line 67
    .line 68
    new-array v1, p2, [F

    .line 69
    .line 70
    iput-object v1, p0, Lcom/auraudio/music/ui/view/PointerTable;->y:[F

    .line 71
    .line 72
    new-array p2, p2, [F

    .line 73
    .line 74
    iput-object p2, p0, Lcom/auraudio/music/ui/view/PointerTable;->z:[F

    .line 75
    .line 76
    iput v0, p0, Lcom/auraudio/music/ui/view/PointerTable;->C:I

    .line 77
    .line 78
    iput v0, p0, Lcom/auraudio/music/ui/view/PointerTable;->D:I

    .line 79
    .line 80
    new-instance p2, Landroid/graphics/Paint;

    .line 81
    .line 82
    invoke-direct {p2}, Landroid/graphics/Paint;-><init>()V

    .line 83
    .line 84
    .line 85
    iput-object p2, p0, Lcom/auraudio/music/ui/view/PointerTable;->b:Landroid/graphics/Paint;

    .line 86
    .line 87
    const v0, -0x149f00

    .line 88
    .line 89
    .line 90
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 91
    .line 92
    .line 93
    iget-object p2, p0, Lcom/auraudio/music/ui/view/PointerTable;->b:Landroid/graphics/Paint;

    .line 94
    .line 95
    const/high16 v0, 0x40000000    # 2.0f

    .line 96
    .line 97
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 98
    .line 99
    .line 100
    iget-object p2, p0, Lcom/auraudio/music/ui/view/PointerTable;->b:Landroid/graphics/Paint;

    .line 101
    .line 102
    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 103
    .line 104
    .line 105
    new-instance p2, Landroid/graphics/Paint;

    .line 106
    .line 107
    invoke-direct {p2}, Landroid/graphics/Paint;-><init>()V

    .line 108
    .line 109
    .line 110
    iput-object p2, p0, Lcom/auraudio/music/ui/view/PointerTable;->c:Landroid/graphics/Paint;

    .line 111
    .line 112
    const/4 v0, -0x1

    .line 113
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 114
    .line 115
    .line 116
    iget-object p2, p0, Lcom/auraudio/music/ui/view/PointerTable;->c:Landroid/graphics/Paint;

    .line 117
    .line 118
    sget-object v0, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 119
    .line 120
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 121
    .line 122
    .line 123
    iget-object p2, p0, Lcom/auraudio/music/ui/view/PointerTable;->c:Landroid/graphics/Paint;

    .line 124
    .line 125
    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 126
    .line 127
    .line 128
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    new-instance p2, Lcom/auraudio/music/ui/view/PointerTable$b;

    .line 133
    .line 134
    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/view/PointerTable$b;-><init>(Lcom/auraudio/music/ui/view/PointerTable;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->addOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    const p2, 0x7f080550

    .line 145
    .line 146
    .line 147
    invoke-virtual {p1, p2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/view/PointerTable;->d(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    iput-object p1, p0, Lcom/auraudio/music/ui/view/PointerTable;->r:Landroid/graphics/Bitmap;

    .line 156
    .line 157
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    const p2, 0x7f08054e

    .line 162
    .line 163
    .line 164
    invoke-virtual {p1, p2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/view/PointerTable;->d(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    iput-object p1, p0, Lcom/auraudio/music/ui/view/PointerTable;->s:Landroid/graphics/Bitmap;

    .line 173
    .line 174
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    const p2, 0x7f08054f

    .line 179
    .line 180
    .line 181
    invoke-virtual {p1, p2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/view/PointerTable;->d(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    iput-object p1, p0, Lcom/auraudio/music/ui/view/PointerTable;->t:Landroid/graphics/Bitmap;

    .line 190
    .line 191
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/ui/view/PointerTable;Landroid/graphics/Path;Landroid/graphics/Paint;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/view/PointerTable;->f(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/ui/view/PointerTable;Landroid/graphics/Path;Landroid/graphics/Paint;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/view/PointerTable;->e(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/ui/view/PointerTable;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/view/PointerTable;->e:Z

    .line 2
    .line 3
    return p1
.end method


# virtual methods
.method public final d(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;
    .locals 5

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    instance-of v0, p1, Landroid/graphics/drawable/BitmapDrawable;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    check-cast p1, Landroid/graphics/drawable/BitmapDrawable;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_1
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 25
    .line 26
    invoke-static {v0, v1, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    new-instance v1, Landroid/graphics/Canvas;

    .line 31
    .line 32
    invoke-direct {v1, v0}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, Landroid/graphics/Canvas;->getWidth()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    invoke-virtual {v1}, Landroid/graphics/Canvas;->getHeight()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    const/4 v4, 0x0

    .line 44
    invoke-virtual {p1, v4, v4, v2, v3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, v1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 48
    .line 49
    .line 50
    return-object v0
.end method

.method public final synthetic e(Landroid/graphics/Path;Landroid/graphics/Paint;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/PointerTable;->o:Ljava/util/List;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/ui/view/PointerTable$d;

    .line 4
    .line 5
    new-instance v2, Landroid/graphics/Paint;

    .line 6
    .line 7
    invoke-direct {v2, p2}, Landroid/graphics/Paint;-><init>(Landroid/graphics/Paint;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {v1, p1, v2}, Lcom/auraudio/music/ui/view/PointerTable$d;-><init>(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic f(Landroid/graphics/Path;Landroid/graphics/Paint;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/PointerTable;->p:Ljava/util/List;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/ui/view/PointerTable$d;

    .line 4
    .line 5
    new-instance v2, Landroid/graphics/Paint;

    .line 6
    .line 7
    invoke-direct {v2, p2}, Landroid/graphics/Paint;-><init>(Landroid/graphics/Paint;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {v1, p1, v2}, Lcom/auraudio/music/ui/view/PointerTable$d;-><init>(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final g(IIILcom/auraudio/music/ui/view/PointerTable$c;)V
    .locals 2

    .line 1
    :try_start_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p3}, Ll3/d;->u(Landroid/content/Context;I)Ll3/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0
    :try_end_0
    .catch Ll3/g; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    goto :goto_0

    .line 10
    :catch_0
    move-exception v0

    .line 11
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    :goto_0
    if-nez v0, :cond_0

    .line 16
    .line 17
    const-string p1, "PointerTable"

    .line 18
    .line 19
    const-string p2, "load svg failed."

    .line 20
    .line 21
    invoke-static {p1, p2}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    new-instance v1, Lcom/auraudio/music/ui/view/PointerTable$a;

    .line 26
    .line 27
    invoke-direct {v1, p0, p1, p2, p4}, Lcom/auraudio/music/ui/view/PointerTable$a;-><init>(Lcom/auraudio/music/ui/view/PointerTable;IILcom/auraudio/music/ui/view/PointerTable$c;)V

    .line 28
    .line 29
    .line 30
    const p1, 0x7f12000b

    .line 31
    .line 32
    .line 33
    if-eq p3, p1, :cond_1

    .line 34
    .line 35
    const p1, 0x7f12000c

    .line 36
    .line 37
    .line 38
    if-ne p3, p1, :cond_2

    .line 39
    .line 40
    :cond_1
    iget p1, p0, Lcom/auraudio/music/ui/view/PointerTable;->l:F

    .line 41
    .line 42
    invoke-virtual {v0}, Ll3/d;->g()F

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    div-float/2addr p1, p2

    .line 47
    iget p2, p0, Lcom/auraudio/music/ui/view/PointerTable;->u:F

    .line 48
    .line 49
    mul-float p1, p1, p2

    .line 50
    .line 51
    iput p1, p0, Lcom/auraudio/music/ui/view/PointerTable;->w:F

    .line 52
    .line 53
    invoke-virtual {v0}, Ll3/d;->l()F

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    iput p1, p0, Lcom/auraudio/music/ui/view/PointerTable;->q:F

    .line 58
    .line 59
    :cond_2
    invoke-virtual {v0, v1}, Ll3/d;->C(Landroid/graphics/Canvas;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-super/range {p0 .. p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getWidth()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getHeight()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    iget-boolean v4, v0, Lcom/auraudio/music/ui/view/PointerTable;->n:Z

    .line 17
    .line 18
    const/4 v5, 0x0

    .line 19
    const/4 v6, 0x1

    .line 20
    const/4 v7, 0x0

    .line 21
    if-nez v4, :cond_0

    .line 22
    .line 23
    iget-object v4, v0, Lcom/auraudio/music/ui/view/PointerTable;->y:[F

    .line 24
    .line 25
    aput v5, v4, v7

    .line 26
    .line 27
    div-int/lit8 v8, v3, 0x2

    .line 28
    .line 29
    int-to-float v8, v8

    .line 30
    aput v8, v4, v6

    .line 31
    .line 32
    iget-object v4, v0, Lcom/auraudio/music/ui/view/PointerTable;->z:[F

    .line 33
    .line 34
    int-to-float v9, v2

    .line 35
    aput v9, v4, v7

    .line 36
    .line 37
    aput v8, v4, v6

    .line 38
    .line 39
    new-instance v4, LO6/l;

    .line 40
    .line 41
    invoke-direct {v4, v0}, LO6/l;-><init>(Lcom/auraudio/music/ui/view/PointerTable;)V

    .line 42
    .line 43
    .line 44
    const v8, 0x7f12000b

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v2, v3, v8, v4}, Lcom/auraudio/music/ui/view/PointerTable;->g(IIILcom/auraudio/music/ui/view/PointerTable$c;)V

    .line 48
    .line 49
    .line 50
    new-instance v4, LO6/m;

    .line 51
    .line 52
    invoke-direct {v4, v0}, LO6/m;-><init>(Lcom/auraudio/music/ui/view/PointerTable;)V

    .line 53
    .line 54
    .line 55
    const v8, 0x7f12000c

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v2, v3, v8, v4}, Lcom/auraudio/music/ui/view/PointerTable;->g(IIILcom/auraudio/music/ui/view/PointerTable$c;)V

    .line 59
    .line 60
    .line 61
    iput-boolean v6, v0, Lcom/auraudio/music/ui/view/PointerTable;->n:Z

    .line 62
    .line 63
    :cond_0
    iget-object v2, v0, Lcom/auraudio/music/ui/view/PointerTable;->a:Landroid/graphics/Paint;

    .line 64
    .line 65
    if-nez v2, :cond_1

    .line 66
    .line 67
    new-instance v2, Landroid/graphics/Paint;

    .line 68
    .line 69
    invoke-direct {v2}, Landroid/graphics/Paint;-><init>()V

    .line 70
    .line 71
    .line 72
    iput-object v2, v0, Lcom/auraudio/music/ui/view/PointerTable;->a:Landroid/graphics/Paint;

    .line 73
    .line 74
    invoke-virtual {v2, v7}, Landroid/graphics/Paint;->setDither(Z)V

    .line 75
    .line 76
    .line 77
    iget-object v2, v0, Lcom/auraudio/music/ui/view/PointerTable;->a:Landroid/graphics/Paint;

    .line 78
    .line 79
    invoke-virtual {v2, v6}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 80
    .line 81
    .line 82
    :cond_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 83
    .line 84
    .line 85
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->position()I

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    iget-object v3, v0, Lcom/auraudio/music/ui/view/PointerTable;->f:Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    .line 94
    .line 95
    if-nez v3, :cond_2

    .line 96
    .line 97
    invoke-static {}, Lcom/hiby/music/sdk/vieweffect/vu/VUTools;->nativeGetNextData()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    check-cast v3, Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    .line 102
    .line 103
    iput-object v3, v0, Lcom/auraudio/music/ui/view/PointerTable;->f:Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    .line 104
    .line 105
    :cond_2
    iget-boolean v3, v0, Lcom/auraudio/music/ui/view/PointerTable;->e:Z

    .line 106
    .line 107
    const/4 v4, 0x0

    .line 108
    if-eqz v3, :cond_e

    .line 109
    .line 110
    invoke-static {}, Lcom/hiby/music/sdk/vieweffect/vu/VUTools;->checkValidState()Z

    .line 111
    .line 112
    .line 113
    move-result v3

    .line 114
    if-eqz v3, :cond_e

    .line 115
    .line 116
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlaying()Z

    .line 121
    .line 122
    .line 123
    move-result v3

    .line 124
    if-nez v3, :cond_3

    .line 125
    .line 126
    goto/16 :goto_1

    .line 127
    .line 128
    :cond_3
    iget-object v3, v0, Lcom/auraudio/music/ui/view/PointerTable;->f:Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    .line 129
    .line 130
    if-eqz v3, :cond_5

    .line 131
    .line 132
    iget v8, v0, Lcom/auraudio/music/ui/view/PointerTable;->C:I

    .line 133
    .line 134
    if-ne v8, v2, :cond_5

    .line 135
    .line 136
    iget-wide v8, v3, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->pts:J

    .line 137
    .line 138
    iget-wide v10, v3, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->delta:J

    .line 139
    .line 140
    sub-long/2addr v8, v10

    .line 141
    int-to-long v10, v2

    .line 142
    sub-long/2addr v8, v10

    .line 143
    const-wide/16 v10, 0x12c

    .line 144
    .line 145
    cmp-long v12, v8, v10

    .line 146
    .line 147
    if-gez v12, :cond_5

    .line 148
    .line 149
    invoke-static {}, Lcom/hiby/music/sdk/vieweffect/vu/VUTools;->nativeGetNextData()Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    check-cast v2, Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    .line 154
    .line 155
    if-eqz v2, :cond_4

    .line 156
    .line 157
    iget-object v3, v0, Lcom/auraudio/music/ui/view/PointerTable;->f:Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    .line 158
    .line 159
    invoke-virtual {v3}, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->recycle()V

    .line 160
    .line 161
    .line 162
    iput-object v2, v0, Lcom/auraudio/music/ui/view/PointerTable;->f:Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    .line 163
    .line 164
    iget-object v3, v0, Lcom/auraudio/music/ui/view/PointerTable;->g:[I

    .line 165
    .line 166
    iget v8, v2, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->ldata:I

    .line 167
    .line 168
    aput v8, v3, v7

    .line 169
    .line 170
    iget v2, v2, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->rdata:I

    .line 171
    .line 172
    aput v2, v3, v6

    .line 173
    .line 174
    goto/16 :goto_2

    .line 175
    .line 176
    :cond_4
    iget-object v2, v0, Lcom/auraudio/music/ui/view/PointerTable;->g:[I

    .line 177
    .line 178
    iget-object v3, v0, Lcom/auraudio/music/ui/view/PointerTable;->f:Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    .line 179
    .line 180
    iget v8, v3, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->ldata:I

    .line 181
    .line 182
    aput v8, v2, v7

    .line 183
    .line 184
    iget v3, v3, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->rdata:I

    .line 185
    .line 186
    aput v3, v2, v6

    .line 187
    .line 188
    goto/16 :goto_2

    .line 189
    .line 190
    :cond_5
    iput v2, v0, Lcom/auraudio/music/ui/view/PointerTable;->C:I

    .line 191
    .line 192
    const-string v8, "PointerTable"

    .line 193
    .line 194
    const/16 v9, 0xbb8

    .line 195
    .line 196
    if-nez v3, :cond_7

    .line 197
    .line 198
    iget v3, v0, Lcom/auraudio/music/ui/view/PointerTable;->D:I

    .line 199
    .line 200
    sub-int v3, v2, v3

    .line 201
    .line 202
    if-le v3, v9, :cond_6

    .line 203
    .line 204
    iput v2, v0, Lcom/auraudio/music/ui/view/PointerTable;->D:I

    .line 205
    .line 206
    add-int/lit16 v2, v2, 0xc8

    .line 207
    .line 208
    invoke-static {v2}, Lcom/hiby/music/sdk/vieweffect/vu/VUTools;->nativeModifypts(I)V

    .line 209
    .line 210
    .line 211
    new-instance v3, Ljava/lang/StringBuilder;

    .line 212
    .line 213
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 214
    .line 215
    .line 216
    const-string v9, "failed!!! peaksData is null seek = "

    .line 217
    .line 218
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v2

    .line 228
    invoke-static {v8, v2}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    :cond_6
    invoke-static {}, Lcom/hiby/music/sdk/vieweffect/vu/VUTools;->nativeGetNextData()Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    check-cast v2, Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    .line 236
    .line 237
    iput-object v2, v0, Lcom/auraudio/music/ui/view/PointerTable;->f:Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    .line 238
    .line 239
    if-nez v2, :cond_f

    .line 240
    .line 241
    iget-object v2, v0, Lcom/auraudio/music/ui/view/PointerTable;->g:[I

    .line 242
    .line 243
    aput v7, v2, v7

    .line 244
    .line 245
    aput v7, v2, v6

    .line 246
    .line 247
    goto/16 :goto_2

    .line 248
    .line 249
    :cond_7
    :goto_0
    iget-object v3, v0, Lcom/auraudio/music/ui/view/PointerTable;->f:Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    .line 250
    .line 251
    iget-wide v10, v3, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->pts:J

    .line 252
    .line 253
    iget-wide v12, v3, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->delta:J

    .line 254
    .line 255
    sub-long v12, v10, v12

    .line 256
    .line 257
    int-to-long v14, v2

    .line 258
    cmp-long v16, v14, v10

    .line 259
    .line 260
    if-gtz v16, :cond_8

    .line 261
    .line 262
    cmp-long v17, v14, v12

    .line 263
    .line 264
    if-ltz v17, :cond_8

    .line 265
    .line 266
    iget-object v2, v0, Lcom/auraudio/music/ui/view/PointerTable;->g:[I

    .line 267
    .line 268
    iget v8, v3, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->ldata:I

    .line 269
    .line 270
    aput v8, v2, v7

    .line 271
    .line 272
    iget v3, v3, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->rdata:I

    .line 273
    .line 274
    aput v3, v2, v6

    .line 275
    .line 276
    const/4 v2, 0x1

    .line 277
    goto/16 :goto_3

    .line 278
    .line 279
    :cond_8
    if-lez v16, :cond_c

    .line 280
    .line 281
    :cond_9
    invoke-static {}, Lcom/hiby/music/sdk/vieweffect/vu/VUTools;->nativeGetNextData()Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v3

    .line 285
    check-cast v3, Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    .line 286
    .line 287
    iput-object v3, v0, Lcom/auraudio/music/ui/view/PointerTable;->f:Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    .line 288
    .line 289
    if-nez v3, :cond_b

    .line 290
    .line 291
    iget v3, v0, Lcom/auraudio/music/ui/view/PointerTable;->D:I

    .line 292
    .line 293
    sub-int v3, v2, v3

    .line 294
    .line 295
    if-le v3, v9, :cond_a

    .line 296
    .line 297
    iput v2, v0, Lcom/auraudio/music/ui/view/PointerTable;->D:I

    .line 298
    .line 299
    add-int/lit16 v2, v2, 0xc8

    .line 300
    .line 301
    invoke-static {v2}, Lcom/hiby/music/sdk/vieweffect/vu/VUTools;->nativeModifypts(I)V

    .line 302
    .line 303
    .line 304
    new-instance v3, Ljava/lang/StringBuilder;

    .line 305
    .line 306
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 307
    .line 308
    .line 309
    const-string v9, " continue  failed!!! peaksData is null seek = "

    .line 310
    .line 311
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 312
    .line 313
    .line 314
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 315
    .line 316
    .line 317
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v2

    .line 321
    invoke-static {v8, v2}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    :cond_a
    invoke-static {}, Lcom/hiby/music/sdk/vieweffect/vu/VUTools;->nativeGetNextData()Ljava/lang/Object;

    .line 325
    .line 326
    .line 327
    move-result-object v2

    .line 328
    check-cast v2, Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    .line 329
    .line 330
    iput-object v2, v0, Lcom/auraudio/music/ui/view/PointerTable;->f:Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    .line 331
    .line 332
    if-nez v2, :cond_f

    .line 333
    .line 334
    iget-object v2, v0, Lcom/auraudio/music/ui/view/PointerTable;->g:[I

    .line 335
    .line 336
    aput v7, v2, v7

    .line 337
    .line 338
    aput v7, v2, v6

    .line 339
    .line 340
    goto :goto_2

    .line 341
    :cond_b
    iget-wide v10, v3, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->pts:J

    .line 342
    .line 343
    cmp-long v3, v10, v14

    .line 344
    .line 345
    if-ltz v3, :cond_9

    .line 346
    .line 347
    goto :goto_0

    .line 348
    :cond_c
    sub-long v14, v10, v14

    .line 349
    .line 350
    const-wide/16 v16, 0x2bc

    .line 351
    .line 352
    cmp-long v3, v14, v16

    .line 353
    .line 354
    if-lez v3, :cond_f

    .line 355
    .line 356
    iget v3, v0, Lcom/auraudio/music/ui/view/PointerTable;->D:I

    .line 357
    .line 358
    sub-int v3, v2, v3

    .line 359
    .line 360
    if-le v3, v9, :cond_d

    .line 361
    .line 362
    iput v2, v0, Lcom/auraudio/music/ui/view/PointerTable;->D:I

    .line 363
    .line 364
    add-int/lit16 v3, v2, 0xc8

    .line 365
    .line 366
    invoke-static {v3}, Lcom/hiby/music/sdk/vieweffect/vu/VUTools;->nativeModifypts(I)V

    .line 367
    .line 368
    .line 369
    new-instance v3, Ljava/lang/StringBuilder;

    .line 370
    .line 371
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 372
    .line 373
    .line 374
    const-string v9, "too slow !  pts "

    .line 375
    .line 376
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 377
    .line 378
    .line 379
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 380
    .line 381
    .line 382
    const-string v2, ", begin "

    .line 383
    .line 384
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 385
    .line 386
    .line 387
    invoke-virtual {v3, v12, v13}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 388
    .line 389
    .line 390
    const-string v2, ", end "

    .line 391
    .line 392
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 393
    .line 394
    .line 395
    invoke-virtual {v3, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 396
    .line 397
    .line 398
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 399
    .line 400
    .line 401
    move-result-object v2

    .line 402
    invoke-static {v8, v2}, Lcom/hiby/music/sdk/util/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 403
    .line 404
    .line 405
    :cond_d
    iget-object v2, v0, Lcom/auraudio/music/ui/view/PointerTable;->f:Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    .line 406
    .line 407
    invoke-virtual {v2}, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->recycle()V

    .line 408
    .line 409
    .line 410
    iput-object v4, v0, Lcom/auraudio/music/ui/view/PointerTable;->f:Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    .line 411
    .line 412
    invoke-static {}, Lcom/hiby/music/sdk/vieweffect/vu/VUTools;->nativeGetNextData()Ljava/lang/Object;

    .line 413
    .line 414
    .line 415
    move-result-object v2

    .line 416
    check-cast v2, Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    .line 417
    .line 418
    iput-object v2, v0, Lcom/auraudio/music/ui/view/PointerTable;->f:Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    .line 419
    .line 420
    if-nez v2, :cond_f

    .line 421
    .line 422
    iget-object v2, v0, Lcom/auraudio/music/ui/view/PointerTable;->g:[I

    .line 423
    .line 424
    aput v7, v2, v7

    .line 425
    .line 426
    aput v7, v2, v6

    .line 427
    .line 428
    goto :goto_2

    .line 429
    :cond_e
    :goto_1
    iget-object v2, v0, Lcom/auraudio/music/ui/view/PointerTable;->g:[I

    .line 430
    .line 431
    aput v7, v2, v7

    .line 432
    .line 433
    aput v7, v2, v6

    .line 434
    .line 435
    iget-object v2, v0, Lcom/auraudio/music/ui/view/PointerTable;->f:Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    .line 436
    .line 437
    if-eqz v2, :cond_f

    .line 438
    .line 439
    invoke-virtual {v2}, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->recycle()V

    .line 440
    .line 441
    .line 442
    iput-object v4, v0, Lcom/auraudio/music/ui/view/PointerTable;->f:Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    .line 443
    .line 444
    :cond_f
    :goto_2
    const/4 v2, 0x0

    .line 445
    :goto_3
    iget-object v3, v0, Lcom/auraudio/music/ui/view/PointerTable;->g:[I

    .line 446
    .line 447
    aget v8, v3, v7

    .line 448
    .line 449
    iget v9, v0, Lcom/auraudio/music/ui/view/PointerTable;->h:I

    .line 450
    .line 451
    iget v10, v0, Lcom/auraudio/music/ui/view/PointerTable;->d:I

    .line 452
    .line 453
    mul-int v9, v9, v10

    .line 454
    .line 455
    add-int/2addr v8, v9

    .line 456
    add-int/lit8 v9, v10, 0x1

    .line 457
    .line 458
    div-int/2addr v8, v9

    .line 459
    iput v8, v0, Lcom/auraudio/music/ui/view/PointerTable;->h:I

    .line 460
    .line 461
    aget v3, v3, v6

    .line 462
    .line 463
    iget v8, v0, Lcom/auraudio/music/ui/view/PointerTable;->i:I

    .line 464
    .line 465
    mul-int v8, v8, v10

    .line 466
    .line 467
    add-int/2addr v3, v8

    .line 468
    add-int/2addr v10, v6

    .line 469
    div-int/2addr v3, v10

    .line 470
    iput v3, v0, Lcom/auraudio/music/ui/view/PointerTable;->i:I

    .line 471
    .line 472
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->save()I

    .line 473
    .line 474
    .line 475
    iget v3, v0, Lcom/auraudio/music/ui/view/PointerTable;->w:F

    .line 476
    .line 477
    invoke-virtual {v1, v3, v3}, Landroid/graphics/Canvas;->scale(FF)V

    .line 478
    .line 479
    .line 480
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->save()I

    .line 481
    .line 482
    .line 483
    iget-object v3, v0, Lcom/auraudio/music/ui/view/PointerTable;->r:Landroid/graphics/Bitmap;

    .line 484
    .line 485
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getWidth()I

    .line 486
    .line 487
    .line 488
    move-result v3

    .line 489
    int-to-float v3, v3

    .line 490
    iget v8, v0, Lcom/auraudio/music/ui/view/PointerTable;->v:F

    .line 491
    .line 492
    mul-float v3, v3, v8

    .line 493
    .line 494
    iget v8, v0, Lcom/auraudio/music/ui/view/PointerTable;->w:F

    .line 495
    .line 496
    div-float/2addr v3, v8

    .line 497
    const/high16 v8, 0x40000000    # 2.0f

    .line 498
    .line 499
    div-float/2addr v3, v8

    .line 500
    const/high16 v9, 0x3f400000    # 0.75f

    .line 501
    .line 502
    mul-float v3, v3, v9

    .line 503
    .line 504
    invoke-virtual {v1, v3, v5}, Landroid/graphics/Canvas;->translate(FF)V

    .line 505
    .line 506
    .line 507
    iget-object v9, v0, Lcom/auraudio/music/ui/view/PointerTable;->o:Ljava/util/List;

    .line 508
    .line 509
    invoke-interface {v9}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 510
    .line 511
    .line 512
    move-result-object v9

    .line 513
    :goto_4
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 514
    .line 515
    .line 516
    move-result v10

    .line 517
    if-eqz v10, :cond_10

    .line 518
    .line 519
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 520
    .line 521
    .line 522
    move-result-object v10

    .line 523
    check-cast v10, Lcom/auraudio/music/ui/view/PointerTable$d;

    .line 524
    .line 525
    iget-object v11, v10, Lcom/auraudio/music/ui/view/PointerTable$d;->a:Landroid/graphics/Path;

    .line 526
    .line 527
    iget-object v10, v10, Lcom/auraudio/music/ui/view/PointerTable$d;->b:Landroid/graphics/Paint;

    .line 528
    .line 529
    invoke-virtual {v1, v11, v10}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 530
    .line 531
    .line 532
    goto :goto_4

    .line 533
    :cond_10
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->restore()V

    .line 534
    .line 535
    .line 536
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->save()I

    .line 537
    .line 538
    .line 539
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getWidth()I

    .line 540
    .line 541
    .line 542
    move-result v9

    .line 543
    int-to-float v9, v9

    .line 544
    iget v10, v0, Lcom/auraudio/music/ui/view/PointerTable;->w:F

    .line 545
    .line 546
    div-float/2addr v9, v10

    .line 547
    iget v10, v0, Lcom/auraudio/music/ui/view/PointerTable;->q:F

    .line 548
    .line 549
    sub-float/2addr v9, v10

    .line 550
    sub-float/2addr v9, v3

    .line 551
    invoke-virtual {v1, v9, v5}, Landroid/graphics/Canvas;->translate(FF)V

    .line 552
    .line 553
    .line 554
    iget-object v3, v0, Lcom/auraudio/music/ui/view/PointerTable;->p:Ljava/util/List;

    .line 555
    .line 556
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 557
    .line 558
    .line 559
    move-result-object v3

    .line 560
    :goto_5
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 561
    .line 562
    .line 563
    move-result v9

    .line 564
    if-eqz v9, :cond_11

    .line 565
    .line 566
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 567
    .line 568
    .line 569
    move-result-object v9

    .line 570
    check-cast v9, Lcom/auraudio/music/ui/view/PointerTable$d;

    .line 571
    .line 572
    iget-object v10, v9, Lcom/auraudio/music/ui/view/PointerTable$d;->a:Landroid/graphics/Path;

    .line 573
    .line 574
    iget-object v9, v9, Lcom/auraudio/music/ui/view/PointerTable$d;->b:Landroid/graphics/Paint;

    .line 575
    .line 576
    invoke-virtual {v1, v10, v9}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 577
    .line 578
    .line 579
    goto :goto_5

    .line 580
    :cond_11
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->restore()V

    .line 581
    .line 582
    .line 583
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->restore()V

    .line 584
    .line 585
    .line 586
    iget-object v3, v0, Lcom/auraudio/music/ui/view/PointerTable;->r:Landroid/graphics/Bitmap;

    .line 587
    .line 588
    if-eqz v3, :cond_12

    .line 589
    .line 590
    new-instance v3, Landroid/graphics/Matrix;

    .line 591
    .line 592
    invoke-direct {v3}, Landroid/graphics/Matrix;-><init>()V

    .line 593
    .line 594
    .line 595
    iget v9, v0, Lcom/auraudio/music/ui/view/PointerTable;->v:F

    .line 596
    .line 597
    invoke-virtual {v3, v9, v9}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 598
    .line 599
    .line 600
    iget v9, v0, Lcom/auraudio/music/ui/view/PointerTable;->h:I

    .line 601
    .line 602
    int-to-float v9, v9

    .line 603
    const/high16 v10, 0x43700000    # 240.0f

    .line 604
    .line 605
    div-float/2addr v9, v10

    .line 606
    iget v11, v0, Lcom/auraudio/music/ui/view/PointerTable;->x:F

    .line 607
    .line 608
    mul-float v9, v9, v11

    .line 609
    .line 610
    div-float/2addr v11, v8

    .line 611
    sub-float/2addr v9, v11

    .line 612
    const/high16 v11, -0x40800000    # -1.0f

    .line 613
    .line 614
    mul-float v9, v9, v11

    .line 615
    .line 616
    invoke-virtual {v3, v9}, Landroid/graphics/Matrix;->postRotate(F)Z

    .line 617
    .line 618
    .line 619
    iget-object v9, v0, Lcom/auraudio/music/ui/view/PointerTable;->y:[F

    .line 620
    .line 621
    aget v12, v9, v7

    .line 622
    .line 623
    aget v9, v9, v6

    .line 624
    .line 625
    invoke-virtual {v3, v12, v9}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 626
    .line 627
    .line 628
    iget-object v9, v0, Lcom/auraudio/music/ui/view/PointerTable;->r:Landroid/graphics/Bitmap;

    .line 629
    .line 630
    iget-object v12, v0, Lcom/auraudio/music/ui/view/PointerTable;->a:Landroid/graphics/Paint;

    .line 631
    .line 632
    invoke-virtual {v1, v9, v3, v12}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Matrix;Landroid/graphics/Paint;)V

    .line 633
    .line 634
    .line 635
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->save()I

    .line 636
    .line 637
    .line 638
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getWidth()I

    .line 639
    .line 640
    .line 641
    move-result v3

    .line 642
    int-to-float v3, v3

    .line 643
    div-float/2addr v3, v8

    .line 644
    const/high16 v9, 0x3f800000    # 1.0f

    .line 645
    .line 646
    invoke-virtual {v1, v11, v9, v3, v5}, Landroid/graphics/Canvas;->scale(FFFF)V

    .line 647
    .line 648
    .line 649
    new-instance v3, Landroid/graphics/Matrix;

    .line 650
    .line 651
    invoke-direct {v3}, Landroid/graphics/Matrix;-><init>()V

    .line 652
    .line 653
    .line 654
    iget v5, v0, Lcom/auraudio/music/ui/view/PointerTable;->v:F

    .line 655
    .line 656
    invoke-virtual {v3, v5, v5}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 657
    .line 658
    .line 659
    iget v5, v0, Lcom/auraudio/music/ui/view/PointerTable;->i:I

    .line 660
    .line 661
    int-to-float v5, v5

    .line 662
    div-float/2addr v5, v10

    .line 663
    iget v9, v0, Lcom/auraudio/music/ui/view/PointerTable;->x:F

    .line 664
    .line 665
    mul-float v5, v5, v9

    .line 666
    .line 667
    div-float/2addr v9, v8

    .line 668
    sub-float/2addr v5, v9

    .line 669
    mul-float v5, v5, v11

    .line 670
    .line 671
    invoke-virtual {v3, v5}, Landroid/graphics/Matrix;->postRotate(F)Z

    .line 672
    .line 673
    .line 674
    iget-object v5, v0, Lcom/auraudio/music/ui/view/PointerTable;->y:[F

    .line 675
    .line 676
    aget v9, v5, v7

    .line 677
    .line 678
    aget v5, v5, v6

    .line 679
    .line 680
    invoke-virtual {v3, v9, v5}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 681
    .line 682
    .line 683
    iget-object v5, v0, Lcom/auraudio/music/ui/view/PointerTable;->r:Landroid/graphics/Bitmap;

    .line 684
    .line 685
    iget-object v9, v0, Lcom/auraudio/music/ui/view/PointerTable;->a:Landroid/graphics/Paint;

    .line 686
    .line 687
    invoke-virtual {v1, v5, v3, v9}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Matrix;Landroid/graphics/Paint;)V

    .line 688
    .line 689
    .line 690
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->restore()V

    .line 691
    .line 692
    .line 693
    new-instance v3, Landroid/graphics/Matrix;

    .line 694
    .line 695
    invoke-direct {v3}, Landroid/graphics/Matrix;-><init>()V

    .line 696
    .line 697
    .line 698
    iget v5, v0, Lcom/auraudio/music/ui/view/PointerTable;->v:F

    .line 699
    .line 700
    invoke-virtual {v3, v5, v5}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 701
    .line 702
    .line 703
    iget-object v5, v0, Lcom/auraudio/music/ui/view/PointerTable;->y:[F

    .line 704
    .line 705
    aget v9, v5, v7

    .line 706
    .line 707
    aget v5, v5, v6

    .line 708
    .line 709
    iget-object v10, v0, Lcom/auraudio/music/ui/view/PointerTable;->s:Landroid/graphics/Bitmap;

    .line 710
    .line 711
    invoke-virtual {v10}, Landroid/graphics/Bitmap;->getHeight()I

    .line 712
    .line 713
    .line 714
    move-result v10

    .line 715
    int-to-float v10, v10

    .line 716
    iget v11, v0, Lcom/auraudio/music/ui/view/PointerTable;->v:F

    .line 717
    .line 718
    mul-float v10, v10, v11

    .line 719
    .line 720
    div-float/2addr v10, v8

    .line 721
    sub-float/2addr v5, v10

    .line 722
    invoke-virtual {v3, v9, v5}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 723
    .line 724
    .line 725
    iget-object v5, v0, Lcom/auraudio/music/ui/view/PointerTable;->s:Landroid/graphics/Bitmap;

    .line 726
    .line 727
    iget-object v9, v0, Lcom/auraudio/music/ui/view/PointerTable;->a:Landroid/graphics/Paint;

    .line 728
    .line 729
    invoke-virtual {v1, v5, v3, v9}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Matrix;Landroid/graphics/Paint;)V

    .line 730
    .line 731
    .line 732
    new-instance v3, Landroid/graphics/Matrix;

    .line 733
    .line 734
    invoke-direct {v3}, Landroid/graphics/Matrix;-><init>()V

    .line 735
    .line 736
    .line 737
    iget v5, v0, Lcom/auraudio/music/ui/view/PointerTable;->v:F

    .line 738
    .line 739
    invoke-virtual {v3, v5, v5}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 740
    .line 741
    .line 742
    iget-object v5, v0, Lcom/auraudio/music/ui/view/PointerTable;->z:[F

    .line 743
    .line 744
    aget v5, v5, v7

    .line 745
    .line 746
    iget-object v9, v0, Lcom/auraudio/music/ui/view/PointerTable;->t:Landroid/graphics/Bitmap;

    .line 747
    .line 748
    invoke-virtual {v9}, Landroid/graphics/Bitmap;->getWidth()I

    .line 749
    .line 750
    .line 751
    move-result v9

    .line 752
    int-to-float v9, v9

    .line 753
    iget v10, v0, Lcom/auraudio/music/ui/view/PointerTable;->v:F

    .line 754
    .line 755
    mul-float v9, v9, v10

    .line 756
    .line 757
    sub-float/2addr v5, v9

    .line 758
    iget-object v9, v0, Lcom/auraudio/music/ui/view/PointerTable;->z:[F

    .line 759
    .line 760
    aget v9, v9, v6

    .line 761
    .line 762
    iget-object v10, v0, Lcom/auraudio/music/ui/view/PointerTable;->t:Landroid/graphics/Bitmap;

    .line 763
    .line 764
    invoke-virtual {v10}, Landroid/graphics/Bitmap;->getHeight()I

    .line 765
    .line 766
    .line 767
    move-result v10

    .line 768
    int-to-float v10, v10

    .line 769
    iget v11, v0, Lcom/auraudio/music/ui/view/PointerTable;->v:F

    .line 770
    .line 771
    mul-float v10, v10, v11

    .line 772
    .line 773
    div-float/2addr v10, v8

    .line 774
    sub-float/2addr v9, v10

    .line 775
    invoke-virtual {v3, v5, v9}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 776
    .line 777
    .line 778
    iget-object v5, v0, Lcom/auraudio/music/ui/view/PointerTable;->t:Landroid/graphics/Bitmap;

    .line 779
    .line 780
    iget-object v8, v0, Lcom/auraudio/music/ui/view/PointerTable;->a:Landroid/graphics/Paint;

    .line 781
    .line 782
    invoke-virtual {v1, v5, v3, v8}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Matrix;Landroid/graphics/Paint;)V

    .line 783
    .line 784
    .line 785
    :cond_12
    if-eqz v2, :cond_13

    .line 786
    .line 787
    iget-object v1, v0, Lcom/auraudio/music/ui/view/PointerTable;->f:Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    .line 788
    .line 789
    if-eqz v1, :cond_13

    .line 790
    .line 791
    invoke-virtual {v1}, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->recycle()V

    .line 792
    .line 793
    .line 794
    iput-object v4, v0, Lcom/auraudio/music/ui/view/PointerTable;->f:Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    .line 795
    .line 796
    :cond_13
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 797
    .line 798
    .line 799
    move-result-object v1

    .line 800
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 801
    .line 802
    .line 803
    move-result-object v1

    .line 804
    if-eqz v1, :cond_14

    .line 805
    .line 806
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->sampleSize()I

    .line 807
    .line 808
    .line 809
    move-result v1

    .line 810
    if-eq v1, v6, :cond_14

    .line 811
    .line 812
    goto :goto_6

    .line 813
    :cond_14
    const/4 v6, 0x0

    .line 814
    :goto_6
    iput-boolean v6, v0, Lcom/auraudio/music/ui/view/PointerTable;->e:Z

    .line 815
    .line 816
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->invalidate()V

    .line 817
    .line 818
    .line 819
    return-void
.end method

.method public onLayout(ZIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Landroid/view/View;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 8
    .line 9
    .line 10
    const/high16 p1, 0x3f800000    # 1.0f

    .line 11
    .line 12
    iput p1, p0, Lcom/auraudio/music/ui/view/PointerTable;->u:F

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    int-to-float p1, p1

    .line 19
    iget p2, p0, Lcom/auraudio/music/ui/view/PointerTable;->l:F

    .line 20
    .line 21
    div-float/2addr p1, p2

    .line 22
    iput p1, p0, Lcom/auraudio/music/ui/view/PointerTable;->u:F

    .line 23
    .line 24
    iget p1, p0, Lcom/auraudio/music/ui/view/PointerTable;->k:F

    .line 25
    .line 26
    iget-object p2, p0, Lcom/auraudio/music/ui/view/PointerTable;->r:Landroid/graphics/Bitmap;

    .line 27
    .line 28
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    int-to-float p2, p2

    .line 33
    div-float/2addr p1, p2

    .line 34
    iget p2, p0, Lcom/auraudio/music/ui/view/PointerTable;->u:F

    .line 35
    .line 36
    mul-float p1, p1, p2

    .line 37
    .line 38
    const p2, 0x3f733333    # 0.95f

    .line 39
    .line 40
    .line 41
    mul-float p1, p1, p2

    .line 42
    .line 43
    iput p1, p0, Lcom/auraudio/music/ui/view/PointerTable;->v:F

    .line 44
    .line 45
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 6

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/view/PointerTable;->K:Landroid/view/View$OnClickListener;

    .line 12
    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iget v2, p0, Lcom/auraudio/music/ui/view/PointerTable;->E:I

    .line 20
    .line 21
    int-to-float v2, v2

    .line 22
    sub-float/2addr v0, v2

    .line 23
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/high16 v2, 0x41200000    # 10.0f

    .line 28
    .line 29
    cmpg-float v0, v0, v2

    .line 30
    .line 31
    if-gez v0, :cond_2

    .line 32
    .line 33
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    iget v0, p0, Lcom/auraudio/music/ui/view/PointerTable;->H:I

    .line 38
    .line 39
    int-to-float v0, v0

    .line 40
    sub-float/2addr p1, v0

    .line 41
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    cmpg-float p1, p1, v2

    .line 46
    .line 47
    if-gez p1, :cond_2

    .line 48
    .line 49
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 50
    .line 51
    .line 52
    move-result-wide v2

    .line 53
    iget-wide v4, p0, Lcom/auraudio/music/ui/view/PointerTable;->I:J

    .line 54
    .line 55
    sub-long/2addr v2, v4

    .line 56
    const-wide/16 v4, 0x12c

    .line 57
    .line 58
    cmp-long p1, v2, v4

    .line 59
    .line 60
    if-gez p1, :cond_2

    .line 61
    .line 62
    iget-object p1, p0, Lcom/auraudio/music/ui/view/PointerTable;->K:Landroid/view/View$OnClickListener;

    .line 63
    .line 64
    invoke-interface {p1, p0}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    float-to-int v0, v0

    .line 73
    iput v0, p0, Lcom/auraudio/music/ui/view/PointerTable;->E:I

    .line 74
    .line 75
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    float-to-int p1, p1

    .line 80
    iput p1, p0, Lcom/auraudio/music/ui/view/PointerTable;->H:I

    .line 81
    .line 82
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 83
    .line 84
    .line 85
    move-result-wide v2

    .line 86
    iput-wide v2, p0, Lcom/auraudio/music/ui/view/PointerTable;->I:J

    .line 87
    .line 88
    :cond_2
    :goto_0
    return v1
.end method

.method public setOnClickListener(Landroid/view/View$OnClickListener;)V
    .locals 1
    .param p1    # Landroid/view/View$OnClickListener;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isClickable()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-virtual {p0, v0}, Landroid/view/View;->setClickable(Z)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iput-object p1, p0, Lcom/auraudio/music/ui/view/PointerTable;->K:Landroid/view/View$OnClickListener;

    .line 12
    .line 13
    return-void
.end method
