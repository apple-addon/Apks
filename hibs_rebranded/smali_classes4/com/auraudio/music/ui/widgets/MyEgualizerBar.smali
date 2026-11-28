.class public Lcom/auraudio/music/ui/widgets/MyEgualizerBar;
.super Landroid/view/View;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/widgets/MyEgualizerBar$a;
    }
.end annotation


# instance fields
.field public C:I

.field public D:Z

.field public E:Z

.field public a:I

.field public b:F

.field public c:F

.field public d:F

.field public e:F

.field public f:Z

.field public g:I

.field public h:F

.field public i:F

.field public j:Lcom/auraudio/music/ui/widgets/MyEgualizerBar$a;

.field public k:Landroid/content/Context;

.field public l:F

.field public m:F

.field public n:Z

.field public o:I

.field public p:I

.field public q:Landroid/graphics/Paint;

.field public r:Landroid/graphics/Paint;

.field public s:Landroid/graphics/Paint;

.field public t:Landroid/graphics/Paint;

.field public u:Landroid/graphics/Bitmap;

.field public v:Landroid/graphics/Bitmap;

.field public w:Landroid/graphics/Bitmap;

.field public x:Landroid/graphics/Rect;

.field public y:Landroid/graphics/Paint;

.field public z:Landroid/graphics/Matrix;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 43
    invoke-direct {p0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    const/4 v0, 0x6

    .line 44
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->a:I

    const/4 v0, 0x0

    .line 45
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->d:F

    .line 46
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->e:F

    const/4 v0, 0x0

    .line 47
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->f:Z

    const v1, 0x7f0801c9

    .line 48
    iput v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->g:I

    const/high16 v1, 0x42400000    # 48.0f

    .line 49
    iput v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->h:F

    .line 50
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->n:Z

    .line 51
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->o:I

    const/16 v1, 0x1e

    .line 52
    iput v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->p:I

    .line 53
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->q:Landroid/graphics/Paint;

    .line 54
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->r:Landroid/graphics/Paint;

    .line 55
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->s:Landroid/graphics/Paint;

    .line 56
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->t:Landroid/graphics/Paint;

    .line 57
    new-instance v1, Landroid/graphics/Rect;

    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->x:Landroid/graphics/Rect;

    .line 58
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->y:Landroid/graphics/Paint;

    .line 59
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->C:I

    const/4 v0, 0x1

    .line 60
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->D:Z

    .line 61
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->E:Z

    .line 62
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->k:Landroid/content/Context;

    .line 63
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->b()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 22
    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p2, 0x6

    .line 23
    iput p2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->a:I

    const/4 p2, 0x0

    .line 24
    iput p2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->d:F

    .line 25
    iput p2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->e:F

    const/4 p2, 0x0

    .line 26
    iput-boolean p2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->f:Z

    const v0, 0x7f0801c9

    .line 27
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->g:I

    const/high16 v0, 0x42400000    # 48.0f

    .line 28
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->h:F

    .line 29
    iput-boolean p2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->n:Z

    .line 30
    iput p2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->o:I

    const/16 v0, 0x1e

    .line 31
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->p:I

    .line 32
    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->q:Landroid/graphics/Paint;

    .line 33
    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->r:Landroid/graphics/Paint;

    .line 34
    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->s:Landroid/graphics/Paint;

    .line 35
    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->t:Landroid/graphics/Paint;

    .line 36
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->x:Landroid/graphics/Rect;

    .line 37
    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->y:Landroid/graphics/Paint;

    .line 38
    iput p2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->C:I

    const/4 p2, 0x1

    .line 39
    iput-boolean p2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->D:Z

    .line 40
    iput-boolean p2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->E:Z

    .line 41
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->k:Landroid/content/Context;

    .line 42
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->b()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p2, 0x6

    .line 2
    iput p2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->a:I

    const/4 p2, 0x0

    .line 3
    iput p2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->d:F

    .line 4
    iput p2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->e:F

    const/4 p2, 0x0

    .line 5
    iput-boolean p2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->f:Z

    const p3, 0x7f0801c9

    .line 6
    iput p3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->g:I

    const/high16 p3, 0x42400000    # 48.0f

    .line 7
    iput p3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->h:F

    .line 8
    iput-boolean p2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->n:Z

    .line 9
    iput p2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->o:I

    const/16 p3, 0x1e

    .line 10
    iput p3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->p:I

    .line 11
    new-instance p3, Landroid/graphics/Paint;

    invoke-direct {p3}, Landroid/graphics/Paint;-><init>()V

    iput-object p3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->q:Landroid/graphics/Paint;

    .line 12
    new-instance p3, Landroid/graphics/Paint;

    invoke-direct {p3}, Landroid/graphics/Paint;-><init>()V

    iput-object p3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->r:Landroid/graphics/Paint;

    .line 13
    new-instance p3, Landroid/graphics/Paint;

    invoke-direct {p3}, Landroid/graphics/Paint;-><init>()V

    iput-object p3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->s:Landroid/graphics/Paint;

    .line 14
    new-instance p3, Landroid/graphics/Paint;

    invoke-direct {p3}, Landroid/graphics/Paint;-><init>()V

    iput-object p3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->t:Landroid/graphics/Paint;

    .line 15
    new-instance p3, Landroid/graphics/Rect;

    invoke-direct {p3}, Landroid/graphics/Rect;-><init>()V

    iput-object p3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->x:Landroid/graphics/Rect;

    .line 16
    new-instance p3, Landroid/graphics/Paint;

    invoke-direct {p3}, Landroid/graphics/Paint;-><init>()V

    iput-object p3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->y:Landroid/graphics/Paint;

    .line 17
    iput p2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->C:I

    const/4 p2, 0x1

    .line 18
    iput-boolean p2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->D:Z

    .line 19
    iput-boolean p2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->E:Z

    .line 20
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->k:Landroid/content/Context;

    .line 21
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->b()V

    return-void
.end method


# virtual methods
.method public final a(I)Landroid/graphics/Bitmap;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const v1, 0x7f0801c7

    .line 3
    .line 4
    .line 5
    if-eq p1, v1, :cond_4

    .line 6
    .line 7
    const v1, 0x7f0801c9

    .line 8
    .line 9
    .line 10
    if-eq p1, v1, :cond_2

    .line 11
    .line 12
    const v0, 0x7f080549

    .line 13
    .line 14
    .line 15
    if-eq p1, v0, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    return-object p1

    .line 19
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->w:Landroid/graphics/Bitmap;

    .line 20
    .line 21
    if-nez p1, :cond_1

    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->c(IZ)Landroid/graphics/Bitmap;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->w:Landroid/graphics/Bitmap;

    .line 29
    .line 30
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->w:Landroid/graphics/Bitmap;

    .line 31
    .line 32
    return-object p1

    .line 33
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->u:Landroid/graphics/Bitmap;

    .line 34
    .line 35
    if-nez p1, :cond_3

    .line 36
    .line 37
    invoke-virtual {p0, v1, v0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->c(IZ)Landroid/graphics/Bitmap;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->u:Landroid/graphics/Bitmap;

    .line 42
    .line 43
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->u:Landroid/graphics/Bitmap;

    .line 44
    .line 45
    return-object p1

    .line 46
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->v:Landroid/graphics/Bitmap;

    .line 47
    .line 48
    if-nez p1, :cond_5

    .line 49
    .line 50
    invoke-virtual {p0, v1, v0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->c(IZ)Landroid/graphics/Bitmap;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->v:Landroid/graphics/Bitmap;

    .line 55
    .line 56
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->v:Landroid/graphics/Bitmap;

    .line 57
    .line 58
    return-object p1
.end method

.method public final b()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->h()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->f()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->g()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final c(IZ)Landroid/graphics/Bitmap;
    .locals 6

    .line 1
    new-instance v0, Landroid/graphics/BitmapFactory$Options;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    iput-boolean v1, v0, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-static {v2, p1, v0}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;ILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 14
    .line 15
    .line 16
    iget v2, v0, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 17
    .line 18
    iget v0, v0, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 19
    .line 20
    if-eqz p2, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    div-int/lit8 p2, p2, 0x5

    .line 32
    .line 33
    mul-int/lit8 p2, p2, 0x3

    .line 34
    .line 35
    :goto_0
    int-to-float v3, v2

    .line 36
    int-to-float v4, p2

    .line 37
    div-float/2addr v3, v4

    .line 38
    const/high16 v4, 0x3f800000    # 1.0f

    .line 39
    .line 40
    cmpg-float v5, v3, v4

    .line 41
    .line 42
    if-gtz v5, :cond_1

    .line 43
    .line 44
    const/high16 v3, 0x3f800000    # 1.0f

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    move v2, p2

    .line 48
    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-static {p2, p1}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    int-to-float p2, v0

    .line 57
    div-float/2addr p2, v3

    .line 58
    float-to-int p2, p2

    .line 59
    invoke-static {p1, v2, p2, v1}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    return-object p1
.end method

.method public d(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->D:Z

    .line 2
    .line 3
    return-void
.end method

.method public e(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->E:Z

    .line 2
    .line 3
    return-void
.end method

.method public final f()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->r:Landroid/graphics/Paint;

    .line 2
    .line 3
    const v1, -0x262627

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->r:Landroid/graphics/Paint;

    .line 10
    .line 11
    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->r:Landroid/graphics/Paint;

    .line 17
    .line 18
    const/high16 v1, 0x40400000    # 3.0f

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final g()V
    .locals 0

    .line 1
    return-void
.end method

.method public getMax()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->h:F

    .line 2
    .line 3
    float-to-int v0, v0

    .line 4
    return v0
.end method

.method public getprogress()I
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->e:F

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->i:F

    .line 4
    .line 5
    const/high16 v2, 0x40000000    # 2.0f

    .line 6
    .line 7
    div-float v2, v1, v2

    .line 8
    .line 9
    add-float/2addr v0, v2

    .line 10
    iget v2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->h:F

    .line 11
    .line 12
    div-float/2addr v1, v2

    .line 13
    div-float/2addr v0, v1

    .line 14
    float-to-int v0, v0

    .line 15
    int-to-float v0, v0

    .line 16
    sub-float/2addr v2, v0

    .line 17
    float-to-int v0, v2

    .line 18
    return v0
.end method

.method public final h()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->q:Landroid/graphics/Paint;

    .line 2
    .line 3
    const v1, -0x262627

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->q:Landroid/graphics/Paint;

    .line 10
    .line 11
    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->q:Landroid/graphics/Paint;

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->q:Landroid/graphics/Paint;

    .line 23
    .line 24
    const/high16 v1, 0x40a00000    # 5.0f

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 13

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->h()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->f()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    div-int/lit8 v0, v0, 0xa

    .line 15
    .line 16
    mul-int/lit8 v0, v0, 0x3

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    div-int/lit8 v2, v2, 0x5

    .line 27
    .line 28
    mul-int/lit8 v2, v2, 0x3

    .line 29
    .line 30
    sub-int/2addr v1, v2

    .line 31
    int-to-float v1, v1

    .line 32
    iput v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->i:F

    .line 33
    .line 34
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    div-int/lit8 v1, v1, 0x2

    .line 39
    .line 40
    int-to-float v3, v1

    .line 41
    int-to-float v4, v0

    .line 42
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    div-int/lit8 v1, v1, 0x2

    .line 47
    .line 48
    int-to-float v5, v1

    .line 49
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    sub-int/2addr v1, v0

    .line 54
    int-to-float v6, v1

    .line 55
    iget-object v7, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->q:Landroid/graphics/Paint;

    .line 56
    .line 57
    move-object v2, p1

    .line 58
    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    div-int/lit8 v0, v0, 0x5

    .line 66
    .line 67
    int-to-float v2, v0

    .line 68
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    div-int/lit8 v0, v0, 0x2

    .line 73
    .line 74
    int-to-float v3, v0

    .line 75
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    div-int/lit8 v1, v1, 0x5

    .line 84
    .line 85
    sub-int/2addr v0, v1

    .line 86
    int-to-float v4, v0

    .line 87
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    div-int/lit8 v0, v0, 0x2

    .line 92
    .line 93
    int-to-float v5, v0

    .line 94
    iget-object v6, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->r:Landroid/graphics/Paint;

    .line 95
    .line 96
    move-object v1, p1

    .line 97
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 98
    .line 99
    .line 100
    iget v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->i:F

    .line 101
    .line 102
    const/high16 v1, 0x40000000    # 2.0f

    .line 103
    .line 104
    div-float v2, v0, v1

    .line 105
    .line 106
    iget v3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->a:I

    .line 107
    .line 108
    int-to-float v3, v3

    .line 109
    div-float/2addr v2, v3

    .line 110
    float-to-int v2, v2

    .line 111
    const/high16 v3, 0x41400000    # 12.0f

    .line 112
    .line 113
    sub-float/2addr v0, v3

    .line 114
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->i:F

    .line 115
    .line 116
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->D:Z

    .line 117
    .line 118
    const/4 v3, 0x1

    .line 119
    if-eqz v0, :cond_0

    .line 120
    .line 121
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    div-int/lit8 v0, v0, 0x4

    .line 126
    .line 127
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 128
    .line 129
    .line 130
    move-result v4

    .line 131
    sub-int/2addr v4, v0

    .line 132
    div-int/lit8 v4, v4, 0x2

    .line 133
    .line 134
    int-to-float v0, v4

    .line 135
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 136
    .line 137
    .line 138
    move-result v4

    .line 139
    int-to-float v4, v4

    .line 140
    sub-float/2addr v4, v0

    .line 141
    const/4 v11, 0x1

    .line 142
    :goto_0
    iget v5, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->a:I

    .line 143
    .line 144
    add-int/2addr v5, v3

    .line 145
    if-ge v11, v5, :cond_0

    .line 146
    .line 147
    mul-int v5, v2, v11

    .line 148
    .line 149
    add-int/lit8 v12, v5, -0x1

    .line 150
    .line 151
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 152
    .line 153
    .line 154
    move-result v5

    .line 155
    div-int/lit8 v5, v5, 0x2

    .line 156
    .line 157
    add-int/2addr v5, v12

    .line 158
    int-to-float v7, v5

    .line 159
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 160
    .line 161
    .line 162
    move-result v5

    .line 163
    div-int/lit8 v5, v5, 0x2

    .line 164
    .line 165
    add-int/2addr v5, v12

    .line 166
    int-to-float v9, v5

    .line 167
    iget-object v10, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->r:Landroid/graphics/Paint;

    .line 168
    .line 169
    move-object v5, p1

    .line 170
    move v6, v0

    .line 171
    move v8, v4

    .line 172
    invoke-virtual/range {v5 .. v10}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 176
    .line 177
    .line 178
    move-result v5

    .line 179
    div-int/lit8 v5, v5, 0x2

    .line 180
    .line 181
    sub-int/2addr v5, v12

    .line 182
    int-to-float v7, v5

    .line 183
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 184
    .line 185
    .line 186
    move-result v5

    .line 187
    div-int/lit8 v5, v5, 0x2

    .line 188
    .line 189
    sub-int/2addr v5, v12

    .line 190
    int-to-float v9, v5

    .line 191
    iget-object v10, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->r:Landroid/graphics/Paint;

    .line 192
    .line 193
    move-object v5, p1

    .line 194
    invoke-virtual/range {v5 .. v10}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 195
    .line 196
    .line 197
    add-int/lit8 v11, v11, 0x1

    .line 198
    .line 199
    goto :goto_0

    .line 200
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->q:Landroid/graphics/Paint;

    .line 201
    .line 202
    const v2, -0xe85635

    .line 203
    .line 204
    .line 205
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 209
    .line 210
    .line 211
    move-result v0

    .line 212
    div-int/lit8 v0, v0, 0x2

    .line 213
    .line 214
    int-to-float v5, v0

    .line 215
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 216
    .line 217
    .line 218
    move-result v0

    .line 219
    div-int/lit8 v0, v0, 0x2

    .line 220
    .line 221
    int-to-float v6, v0

    .line 222
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 223
    .line 224
    .line 225
    move-result v0

    .line 226
    div-int/lit8 v0, v0, 0x2

    .line 227
    .line 228
    int-to-float v0, v0

    .line 229
    iget v2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->d:F

    .line 230
    .line 231
    add-float v7, v0, v2

    .line 232
    .line 233
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 234
    .line 235
    .line 236
    move-result v0

    .line 237
    div-int/lit8 v0, v0, 0x2

    .line 238
    .line 239
    int-to-float v0, v0

    .line 240
    iget v2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->e:F

    .line 241
    .line 242
    add-float v8, v0, v2

    .line 243
    .line 244
    iget-object v9, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->q:Landroid/graphics/Paint;

    .line 245
    .line 246
    move-object v4, p1

    .line 247
    invoke-virtual/range {v4 .. v9}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 248
    .line 249
    .line 250
    iget v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->g:I

    .line 251
    .line 252
    if-nez v0, :cond_1

    .line 253
    .line 254
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->g()V

    .line 255
    .line 256
    .line 257
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->t:Landroid/graphics/Paint;

    .line 258
    .line 259
    const v2, -0x777778

    .line 260
    .line 261
    .line 262
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 263
    .line 264
    .line 265
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 266
    .line 267
    .line 268
    move-result v0

    .line 269
    div-int/lit8 v0, v0, 0x2

    .line 270
    .line 271
    int-to-float v0, v0

    .line 272
    iget v2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->d:F

    .line 273
    .line 274
    add-float/2addr v0, v2

    .line 275
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 276
    .line 277
    .line 278
    move-result v2

    .line 279
    div-int/lit8 v2, v2, 0x2

    .line 280
    .line 281
    int-to-float v2, v2

    .line 282
    iget v4, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->e:F

    .line 283
    .line 284
    add-float/2addr v2, v4

    .line 285
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 286
    .line 287
    .line 288
    move-result v4

    .line 289
    div-int/lit8 v4, v4, 0xa

    .line 290
    .line 291
    mul-int/lit8 v4, v4, 0x3

    .line 292
    .line 293
    int-to-float v4, v4

    .line 294
    iget-object v5, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->t:Landroid/graphics/Paint;

    .line 295
    .line 296
    invoke-virtual {p1, v0, v2, v4, v5}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 297
    .line 298
    .line 299
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->t:Landroid/graphics/Paint;

    .line 300
    .line 301
    const/4 v2, -0x1

    .line 302
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 303
    .line 304
    .line 305
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 306
    .line 307
    .line 308
    move-result v0

    .line 309
    div-int/lit8 v0, v0, 0x2

    .line 310
    .line 311
    int-to-float v0, v0

    .line 312
    iget v2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->d:F

    .line 313
    .line 314
    add-float/2addr v0, v2

    .line 315
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 316
    .line 317
    .line 318
    move-result v2

    .line 319
    div-int/lit8 v2, v2, 0x2

    .line 320
    .line 321
    int-to-float v2, v2

    .line 322
    iget v4, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->e:F

    .line 323
    .line 324
    add-float/2addr v2, v4

    .line 325
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 326
    .line 327
    .line 328
    move-result v4

    .line 329
    div-int/lit8 v4, v4, 0xa

    .line 330
    .line 331
    mul-int/lit8 v4, v4, 0x3

    .line 332
    .line 333
    sub-int/2addr v4, v3

    .line 334
    int-to-float v3, v4

    .line 335
    iget-object v4, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->t:Landroid/graphics/Paint;

    .line 336
    .line 337
    invoke-virtual {p1, v0, v2, v3, v4}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 338
    .line 339
    .line 340
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->t:Landroid/graphics/Paint;

    .line 341
    .line 342
    const v2, -0xffff01

    .line 343
    .line 344
    .line 345
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 346
    .line 347
    .line 348
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 349
    .line 350
    .line 351
    move-result v0

    .line 352
    div-int/lit8 v0, v0, 0x2

    .line 353
    .line 354
    int-to-float v0, v0

    .line 355
    iget v2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->d:F

    .line 356
    .line 357
    add-float/2addr v0, v2

    .line 358
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 359
    .line 360
    .line 361
    move-result v2

    .line 362
    div-int/lit8 v2, v2, 0x2

    .line 363
    .line 364
    int-to-float v2, v2

    .line 365
    iget v3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->e:F

    .line 366
    .line 367
    add-float/2addr v2, v3

    .line 368
    const/high16 v3, 0x40a00000    # 5.0f

    .line 369
    .line 370
    iget-object v4, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->t:Landroid/graphics/Paint;

    .line 371
    .line 372
    invoke-virtual {p1, v0, v2, v3, v4}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 373
    .line 374
    .line 375
    goto :goto_2

    .line 376
    :cond_1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->C:I

    .line 377
    .line 378
    if-nez v0, :cond_3

    .line 379
    .line 380
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 381
    .line 382
    .line 383
    move-result v0

    .line 384
    if-nez v0, :cond_2

    .line 385
    .line 386
    const v0, 0x7f0801c7

    .line 387
    .line 388
    .line 389
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->a(I)Landroid/graphics/Bitmap;

    .line 390
    .line 391
    .line 392
    move-result-object v0

    .line 393
    goto :goto_1

    .line 394
    :cond_2
    const v0, 0x7f0801c9

    .line 395
    .line 396
    .line 397
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->a(I)Landroid/graphics/Bitmap;

    .line 398
    .line 399
    .line 400
    move-result-object v0

    .line 401
    goto :goto_1

    .line 402
    :cond_3
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->a(I)Landroid/graphics/Bitmap;

    .line 403
    .line 404
    .line 405
    move-result-object v0

    .line 406
    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 407
    .line 408
    .line 409
    move-result v2

    .line 410
    div-int/lit8 v2, v2, 0x2

    .line 411
    .line 412
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 413
    .line 414
    .line 415
    move-result v3

    .line 416
    div-int/lit8 v3, v3, 0x2

    .line 417
    .line 418
    sub-int/2addr v2, v3

    .line 419
    int-to-float v2, v2

    .line 420
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 421
    .line 422
    .line 423
    move-result v3

    .line 424
    iput v3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->o:I

    .line 425
    .line 426
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 427
    .line 428
    .line 429
    move-result v3

    .line 430
    div-int/lit8 v3, v3, 0x2

    .line 431
    .line 432
    int-to-float v3, v3

    .line 433
    iget v4, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->e:F

    .line 434
    .line 435
    add-float/2addr v3, v4

    .line 436
    iget v4, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->o:I

    .line 437
    .line 438
    div-int/lit8 v4, v4, 0x2

    .line 439
    .line 440
    int-to-float v4, v4

    .line 441
    sub-float/2addr v3, v4

    .line 442
    iget-object v4, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->s:Landroid/graphics/Paint;

    .line 443
    .line 444
    invoke-virtual {p1, v0, v2, v3, v4}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 445
    .line 446
    .line 447
    :goto_2
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->n:Z

    .line 448
    .line 449
    if-eqz v0, :cond_8

    .line 450
    .line 451
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->E:Z

    .line 452
    .line 453
    if-eqz v0, :cond_8

    .line 454
    .line 455
    const v0, 0x7f080549

    .line 456
    .line 457
    .line 458
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->a(I)Landroid/graphics/Bitmap;

    .line 459
    .line 460
    .line 461
    move-result-object v2

    .line 462
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 463
    .line 464
    .line 465
    move-result v0

    .line 466
    div-int/lit8 v0, v0, 0x2

    .line 467
    .line 468
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 469
    .line 470
    .line 471
    move-result v3

    .line 472
    div-int/lit8 v3, v3, 0x2

    .line 473
    .line 474
    sub-int/2addr v0, v3

    .line 475
    int-to-float v0, v0

    .line 476
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 477
    .line 478
    .line 479
    move-result v9

    .line 480
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 481
    .line 482
    .line 483
    move-result v3

    .line 484
    div-int/lit8 v3, v3, 0x2

    .line 485
    .line 486
    int-to-float v3, v3

    .line 487
    iget v4, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->e:F

    .line 488
    .line 489
    add-float/2addr v3, v4

    .line 490
    int-to-float v10, v9

    .line 491
    sub-float/2addr v3, v10

    .line 492
    iget v4, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->o:I

    .line 493
    .line 494
    div-int/lit8 v4, v4, 0x2

    .line 495
    .line 496
    int-to-float v4, v4

    .line 497
    sub-float/2addr v3, v4

    .line 498
    iget v4, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->p:I

    .line 499
    .line 500
    int-to-float v4, v4

    .line 501
    sub-float/2addr v3, v4

    .line 502
    const/4 v11, 0x0

    .line 503
    cmpg-float v3, v3, v11

    .line 504
    .line 505
    if-gtz v3, :cond_5

    .line 506
    .line 507
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->z:Landroid/graphics/Matrix;

    .line 508
    .line 509
    if-nez v3, :cond_4

    .line 510
    .line 511
    new-instance v3, Landroid/graphics/Matrix;

    .line 512
    .line 513
    invoke-direct {v3}, Landroid/graphics/Matrix;-><init>()V

    .line 514
    .line 515
    .line 516
    iput-object v3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->z:Landroid/graphics/Matrix;

    .line 517
    .line 518
    const/high16 v4, 0x3f800000    # 1.0f

    .line 519
    .line 520
    const/high16 v5, -0x40800000    # -1.0f

    .line 521
    .line 522
    invoke-virtual {v3, v4, v5}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 523
    .line 524
    .line 525
    :cond_4
    iget-object v7, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->z:Landroid/graphics/Matrix;

    .line 526
    .line 527
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 528
    .line 529
    .line 530
    move-result v5

    .line 531
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 532
    .line 533
    .line 534
    move-result v6

    .line 535
    const/4 v8, 0x1

    .line 536
    const/4 v3, 0x0

    .line 537
    const/4 v4, 0x0

    .line 538
    invoke-static/range {v2 .. v8}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;

    .line 539
    .line 540
    .line 541
    move-result-object v2

    .line 542
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 543
    .line 544
    .line 545
    move-result v3

    .line 546
    div-int/lit8 v3, v3, 0x2

    .line 547
    .line 548
    int-to-float v3, v3

    .line 549
    iget v4, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->e:F

    .line 550
    .line 551
    add-float/2addr v3, v4

    .line 552
    iget v4, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->o:I

    .line 553
    .line 554
    div-int/lit8 v4, v4, 0x2

    .line 555
    .line 556
    int-to-float v4, v4

    .line 557
    add-float/2addr v3, v4

    .line 558
    iget v4, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->p:I

    .line 559
    .line 560
    int-to-float v4, v4

    .line 561
    add-float/2addr v3, v4

    .line 562
    iget-object v4, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->s:Landroid/graphics/Paint;

    .line 563
    .line 564
    invoke-virtual {p1, v2, v0, v3, v4}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 565
    .line 566
    .line 567
    goto :goto_3

    .line 568
    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 569
    .line 570
    .line 571
    move-result v3

    .line 572
    div-int/lit8 v3, v3, 0x2

    .line 573
    .line 574
    int-to-float v3, v3

    .line 575
    iget v4, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->e:F

    .line 576
    .line 577
    add-float/2addr v3, v4

    .line 578
    sub-float/2addr v3, v10

    .line 579
    iget v4, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->o:I

    .line 580
    .line 581
    div-int/lit8 v4, v4, 0x2

    .line 582
    .line 583
    int-to-float v4, v4

    .line 584
    sub-float/2addr v3, v4

    .line 585
    iget v4, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->p:I

    .line 586
    .line 587
    int-to-float v4, v4

    .line 588
    sub-float/2addr v3, v4

    .line 589
    iget-object v4, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->s:Landroid/graphics/Paint;

    .line 590
    .line 591
    invoke-virtual {p1, v2, v0, v3, v4}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 592
    .line 593
    .line 594
    :goto_3
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->y:Landroid/graphics/Paint;

    .line 595
    .line 596
    const/high16 v2, -0x1000000

    .line 597
    .line 598
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 599
    .line 600
    .line 601
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->k:Landroid/content/Context;

    .line 602
    .line 603
    const/high16 v3, 0x41500000    # 13.0f

    .line 604
    .line 605
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 606
    .line 607
    .line 608
    move-result v2

    .line 609
    int-to-float v2, v2

    .line 610
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 611
    .line 612
    .line 613
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->getprogress()I

    .line 614
    .line 615
    .line 616
    move-result v2

    .line 617
    add-int/lit8 v2, v2, -0x18

    .line 618
    .line 619
    int-to-float v2, v2

    .line 620
    div-float/2addr v2, v1

    .line 621
    cmpl-float v1, v2, v11

    .line 622
    .line 623
    if-lez v1, :cond_6

    .line 624
    .line 625
    new-instance v1, Ljava/lang/StringBuilder;

    .line 626
    .line 627
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 628
    .line 629
    .line 630
    const-string v3, "+"

    .line 631
    .line 632
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 633
    .line 634
    .line 635
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 636
    .line 637
    .line 638
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 639
    .line 640
    .line 641
    move-result-object v1

    .line 642
    goto :goto_4

    .line 643
    :cond_6
    new-instance v1, Ljava/lang/StringBuilder;

    .line 644
    .line 645
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 646
    .line 647
    .line 648
    const-string v3, ""

    .line 649
    .line 650
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 651
    .line 652
    .line 653
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 654
    .line 655
    .line 656
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 657
    .line 658
    .line 659
    move-result-object v1

    .line 660
    :goto_4
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->x:Landroid/graphics/Rect;

    .line 661
    .line 662
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 663
    .line 664
    .line 665
    move-result v3

    .line 666
    const/4 v4, 0x0

    .line 667
    invoke-virtual {v0, v1, v4, v3, v2}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    .line 668
    .line 669
    .line 670
    invoke-virtual {v2}, Landroid/graphics/Rect;->width()I

    .line 671
    .line 672
    .line 673
    move-result v3

    .line 674
    invoke-virtual {v2}, Landroid/graphics/Rect;->height()I

    .line 675
    .line 676
    .line 677
    move-result v2

    .line 678
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 679
    .line 680
    .line 681
    move-result v4

    .line 682
    div-int/lit8 v4, v4, 0x2

    .line 683
    .line 684
    int-to-float v4, v4

    .line 685
    iget v5, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->e:F

    .line 686
    .line 687
    add-float/2addr v4, v5

    .line 688
    sub-float/2addr v4, v10

    .line 689
    iget v5, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->o:I

    .line 690
    .line 691
    div-int/lit8 v5, v5, 0x2

    .line 692
    .line 693
    int-to-float v5, v5

    .line 694
    sub-float/2addr v4, v5

    .line 695
    iget v5, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->p:I

    .line 696
    .line 697
    int-to-float v5, v5

    .line 698
    sub-float/2addr v4, v5

    .line 699
    cmpg-float v4, v4, v11

    .line 700
    .line 701
    if-gtz v4, :cond_7

    .line 702
    .line 703
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 704
    .line 705
    .line 706
    move-result v4

    .line 707
    div-int/lit8 v4, v4, 0x2

    .line 708
    .line 709
    div-int/lit8 v3, v3, 0x2

    .line 710
    .line 711
    sub-int/2addr v4, v3

    .line 712
    int-to-float v3, v4

    .line 713
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 714
    .line 715
    .line 716
    move-result v4

    .line 717
    div-int/lit8 v4, v4, 0x2

    .line 718
    .line 719
    int-to-float v4, v4

    .line 720
    iget v5, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->e:F

    .line 721
    .line 722
    add-float/2addr v4, v5

    .line 723
    iget v5, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->o:I

    .line 724
    .line 725
    div-int/lit8 v5, v5, 0x2

    .line 726
    .line 727
    int-to-float v5, v5

    .line 728
    add-float/2addr v4, v5

    .line 729
    iget v5, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->p:I

    .line 730
    .line 731
    int-to-float v5, v5

    .line 732
    add-float/2addr v4, v5

    .line 733
    div-int/lit8 v9, v9, 0x2

    .line 734
    .line 735
    int-to-float v5, v9

    .line 736
    add-float/2addr v4, v5

    .line 737
    int-to-float v2, v2

    .line 738
    add-float/2addr v4, v2

    .line 739
    invoke-virtual {p1, v1, v3, v4, v0}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 740
    .line 741
    .line 742
    goto :goto_5

    .line 743
    :cond_7
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 744
    .line 745
    .line 746
    move-result v2

    .line 747
    div-int/lit8 v2, v2, 0x2

    .line 748
    .line 749
    div-int/lit8 v3, v3, 0x2

    .line 750
    .line 751
    sub-int/2addr v2, v3

    .line 752
    int-to-float v2, v2

    .line 753
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 754
    .line 755
    .line 756
    move-result v3

    .line 757
    div-int/lit8 v3, v3, 0x2

    .line 758
    .line 759
    int-to-float v3, v3

    .line 760
    iget v4, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->e:F

    .line 761
    .line 762
    add-float/2addr v3, v4

    .line 763
    div-int/lit8 v9, v9, 0x2

    .line 764
    .line 765
    int-to-float v4, v9

    .line 766
    sub-float/2addr v3, v4

    .line 767
    iget v4, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->o:I

    .line 768
    .line 769
    div-int/lit8 v4, v4, 0x2

    .line 770
    .line 771
    int-to-float v4, v4

    .line 772
    sub-float/2addr v3, v4

    .line 773
    iget v4, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->p:I

    .line 774
    .line 775
    int-to-float v4, v4

    .line 776
    sub-float/2addr v3, v4

    .line 777
    invoke-virtual {p1, v1, v2, v3, v0}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 778
    .line 779
    .line 780
    :cond_8
    :goto_5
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
    const/high16 v1, 0x40000000    # 2.0f

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x1

    .line 9
    const/4 v4, 0x0

    .line 10
    if-eqz v0, :cond_9

    .line 11
    .line 12
    if-eq v0, v3, :cond_6

    .line 13
    .line 14
    if-eq v0, v2, :cond_0

    .line 15
    .line 16
    goto/16 :goto_1

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 22
    .line 23
    .line 24
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->f:Z

    .line 25
    .line 26
    if-eqz v0, :cond_4

    .line 27
    .line 28
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->n:Z

    .line 29
    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    iput-boolean v3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->n:Z

    .line 33
    .line 34
    :cond_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    iget v2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->c:F

    .line 39
    .line 40
    sub-float/2addr v0, v2

    .line 41
    float-to-int v0, v0

    .line 42
    iget v2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->e:F

    .line 43
    .line 44
    int-to-float v0, v0

    .line 45
    add-float/2addr v2, v0

    .line 46
    iput v2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->e:F

    .line 47
    .line 48
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    iget v2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->i:F

    .line 53
    .line 54
    div-float v4, v2, v1

    .line 55
    .line 56
    cmpl-float v0, v0, v4

    .line 57
    .line 58
    if-lez v0, :cond_3

    .line 59
    .line 60
    iget v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->e:F

    .line 61
    .line 62
    const/4 v4, 0x0

    .line 63
    cmpl-float v0, v0, v4

    .line 64
    .line 65
    if-lez v0, :cond_2

    .line 66
    .line 67
    div-float/2addr v2, v1

    .line 68
    iput v2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->e:F

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_2
    div-float/2addr v2, v1

    .line 72
    neg-float v0, v2

    .line 73
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->e:F

    .line 74
    .line 75
    :cond_3
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    iput p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->c:F

    .line 83
    .line 84
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->j:Lcom/auraudio/music/ui/widgets/MyEgualizerBar$a;

    .line 85
    .line 86
    if-eqz p1, :cond_b

    .line 87
    .line 88
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->getprogress()I

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    invoke-interface {p1, p0, v0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar$a;->a(Lcom/auraudio/music/ui/widgets/MyEgualizerBar;I)V

    .line 93
    .line 94
    .line 95
    goto/16 :goto_1

    .line 96
    .line 97
    :cond_4
    iget-boolean p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->n:Z

    .line 98
    .line 99
    if-eqz p1, :cond_5

    .line 100
    .line 101
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 102
    .line 103
    .line 104
    :cond_5
    return v4

    .line 105
    :cond_6
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->f:Z

    .line 106
    .line 107
    if-eqz v0, :cond_7

    .line 108
    .line 109
    iput-boolean v4, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->n:Z

    .line 110
    .line 111
    iput-boolean v4, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->f:Z

    .line 112
    .line 113
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->getprogress()I

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->setprogress(I)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    iput p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->c:F

    .line 125
    .line 126
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->j:Lcom/auraudio/music/ui/widgets/MyEgualizerBar$a;

    .line 127
    .line 128
    if-eqz p1, :cond_b

    .line 129
    .line 130
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->getprogress()I

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    invoke-interface {p1, p0, v0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar$a;->a(Lcom/auraudio/music/ui/widgets/MyEgualizerBar;I)V

    .line 135
    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_7
    iget-boolean p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->n:Z

    .line 139
    .line 140
    if-eqz p1, :cond_8

    .line 141
    .line 142
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 143
    .line 144
    .line 145
    :cond_8
    return v4

    .line 146
    :cond_9
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->b:F

    .line 151
    .line 152
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 153
    .line 154
    .line 155
    move-result p1

    .line 156
    iput p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->c:F

    .line 157
    .line 158
    iget p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->b:F

    .line 159
    .line 160
    iget v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->d:F

    .line 161
    .line 162
    sub-float/2addr p1, v0

    .line 163
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 164
    .line 165
    .line 166
    move-result v0

    .line 167
    div-int/2addr v0, v2

    .line 168
    int-to-float v0, v0

    .line 169
    sub-float/2addr p1, v0

    .line 170
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 171
    .line 172
    .line 173
    move-result p1

    .line 174
    iget v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->c:F

    .line 175
    .line 176
    iget v5, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->e:F

    .line 177
    .line 178
    sub-float/2addr v0, v5

    .line 179
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 180
    .line 181
    .line 182
    move-result v5

    .line 183
    div-int/2addr v5, v2

    .line 184
    int-to-float v5, v5

    .line 185
    sub-float/2addr v0, v5

    .line 186
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 187
    .line 188
    .line 189
    move-result v0

    .line 190
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 191
    .line 192
    .line 193
    move-result v5

    .line 194
    div-int/2addr v5, v2

    .line 195
    int-to-float v2, v5

    .line 196
    cmpg-float p1, p1, v2

    .line 197
    .line 198
    if-gez p1, :cond_c

    .line 199
    .line 200
    mul-float v2, v2, v1

    .line 201
    .line 202
    cmpg-float p1, v0, v2

    .line 203
    .line 204
    if-gez p1, :cond_c

    .line 205
    .line 206
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 207
    .line 208
    .line 209
    move-result p1

    .line 210
    if-nez p1, :cond_a

    .line 211
    .line 212
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->k:Landroid/content/Context;

    .line 213
    .line 214
    const v0, 0x7f13026d

    .line 215
    .line 216
    .line 217
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 218
    .line 219
    .line 220
    return v4

    .line 221
    :cond_a
    iput-boolean v3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->f:Z

    .line 222
    .line 223
    iput-boolean v3, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->n:Z

    .line 224
    .line 225
    :cond_b
    :goto_1
    return v3

    .line 226
    :cond_c
    iput-boolean v4, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->n:Z

    .line 227
    .line 228
    iput-boolean v4, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->f:Z

    .line 229
    .line 230
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 231
    .line 232
    .line 233
    return v4
.end method

.method public setBitmapResour(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->C:I

    .line 2
    .line 3
    return-void
.end method

.method public setCount(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->a:I

    .line 2
    .line 3
    return-void
.end method

.method public setMax(I)V
    .locals 0

    .line 1
    int-to-float p1, p1

    .line 2
    iput p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->h:F

    .line 3
    .line 4
    return-void
.end method

.method public setOnChangetListener(Lcom/auraudio/music/ui/widgets/MyEgualizerBar$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->j:Lcom/auraudio/music/ui/widgets/MyEgualizerBar$a;

    .line 2
    .line 3
    return-void
.end method

.method public setProgressColor(I)V
    .locals 0

    return-void
.end method

.method public setprogress(I)V
    .locals 5

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->h:F

    .line 2
    .line 3
    int-to-float p1, p1

    .line 4
    sub-float/2addr v0, p1

    .line 5
    float-to-int p1, v0

    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    div-int/lit8 v1, v1, 0x5

    .line 15
    .line 16
    mul-int/lit8 v1, v1, 0x3

    .line 17
    .line 18
    sub-int/2addr v0, v1

    .line 19
    int-to-float v0, v0

    .line 20
    const/high16 v1, 0x41400000    # 12.0f

    .line 21
    .line 22
    sub-float/2addr v0, v1

    .line 23
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->i:F

    .line 24
    .line 25
    iget v1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->h:F

    .line 26
    .line 27
    int-to-float v2, p1

    .line 28
    const/high16 v3, 0x40000000    # 2.0f

    .line 29
    .line 30
    cmpg-float v4, v1, v2

    .line 31
    .line 32
    if-gez v4, :cond_0

    .line 33
    .line 34
    div-float/2addr v0, v3

    .line 35
    iput v0, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->e:F

    .line 36
    .line 37
    return-void

    .line 38
    :cond_0
    if-gez p1, :cond_1

    .line 39
    .line 40
    div-float/2addr v0, v3

    .line 41
    neg-float p1, v0

    .line 42
    iput p1, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->e:F

    .line 43
    .line 44
    return-void

    .line 45
    :cond_1
    mul-float v2, v2, v0

    .line 46
    .line 47
    div-float/2addr v2, v1

    .line 48
    div-float/2addr v0, v3

    .line 49
    sub-float/2addr v2, v0

    .line 50
    iput v2, p0, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->e:F

    .line 51
    .line 52
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 53
    .line 54
    .line 55
    return-void
.end method
