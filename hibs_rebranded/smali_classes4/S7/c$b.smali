.class public LS7/c$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS7/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public a:I

.field public b:I

.field public c:I

.field public d:Landroid/graphics/drawable/Drawable;

.field public e:Landroid/graphics/drawable/Drawable;

.field public f:Landroid/graphics/drawable/Drawable;

.field public g:Z

.field public h:Z

.field public i:Z

.field public j:LT7/d;

.field public k:Landroid/graphics/BitmapFactory$Options;

.field public l:I

.field public m:Z

.field public n:Ljava/lang/Object;

.field public o:LZ7/a;

.field public p:LZ7/a;

.field public q:LW7/a;

.field public r:Landroid/os/Handler;

.field public s:Z

.field public t:Z

.field public u:I


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, LS7/c$b;->a:I

    .line 6
    .line 7
    iput v0, p0, LS7/c$b;->b:I

    .line 8
    .line 9
    iput v0, p0, LS7/c$b;->c:I

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    iput-object v1, p0, LS7/c$b;->d:Landroid/graphics/drawable/Drawable;

    .line 13
    .line 14
    iput-object v1, p0, LS7/c$b;->e:Landroid/graphics/drawable/Drawable;

    .line 15
    .line 16
    iput-object v1, p0, LS7/c$b;->f:Landroid/graphics/drawable/Drawable;

    .line 17
    .line 18
    iput-boolean v0, p0, LS7/c$b;->g:Z

    .line 19
    .line 20
    iput-boolean v0, p0, LS7/c$b;->h:Z

    .line 21
    .line 22
    iput-boolean v0, p0, LS7/c$b;->i:Z

    .line 23
    .line 24
    sget-object v2, LT7/d;->c:LT7/d;

    .line 25
    .line 26
    iput-object v2, p0, LS7/c$b;->j:LT7/d;

    .line 27
    .line 28
    new-instance v2, Landroid/graphics/BitmapFactory$Options;

    .line 29
    .line 30
    invoke-direct {v2}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object v2, p0, LS7/c$b;->k:Landroid/graphics/BitmapFactory$Options;

    .line 34
    .line 35
    iput v0, p0, LS7/c$b;->l:I

    .line 36
    .line 37
    iput-boolean v0, p0, LS7/c$b;->m:Z

    .line 38
    .line 39
    iput-object v1, p0, LS7/c$b;->n:Ljava/lang/Object;

    .line 40
    .line 41
    iput-object v1, p0, LS7/c$b;->o:LZ7/a;

    .line 42
    .line 43
    iput-object v1, p0, LS7/c$b;->p:LZ7/a;

    .line 44
    .line 45
    invoke-static {}, LS7/a;->a()LW7/a;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    iput-object v2, p0, LS7/c$b;->q:LW7/a;

    .line 50
    .line 51
    iput-object v1, p0, LS7/c$b;->r:Landroid/os/Handler;

    .line 52
    .line 53
    iput-boolean v0, p0, LS7/c$b;->s:Z

    .line 54
    .line 55
    iput-boolean v0, p0, LS7/c$b;->t:Z

    .line 56
    .line 57
    iput v0, p0, LS7/c$b;->u:I

    .line 58
    .line 59
    iget-object v0, p0, LS7/c$b;->k:Landroid/graphics/BitmapFactory$Options;

    .line 60
    .line 61
    const/4 v1, 0x1

    .line 62
    iput-boolean v1, v0, Landroid/graphics/BitmapFactory$Options;->inPurgeable:Z

    .line 63
    .line 64
    iput-boolean v1, v0, Landroid/graphics/BitmapFactory$Options;->inInputShareable:Z

    .line 65
    .line 66
    return-void
.end method

.method public static synthetic a(LS7/c$b;)I
    .locals 0

    .line 1
    iget p0, p0, LS7/c$b;->a:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic b(LS7/c$b;)I
    .locals 0

    .line 1
    iget p0, p0, LS7/c$b;->b:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic c(LS7/c$b;)Landroid/graphics/BitmapFactory$Options;
    .locals 0

    .line 1
    iget-object p0, p0, LS7/c$b;->k:Landroid/graphics/BitmapFactory$Options;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic d(LS7/c$b;)I
    .locals 0

    .line 1
    iget p0, p0, LS7/c$b;->l:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic e(LS7/c$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LS7/c$b;->m:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic f(LS7/c$b;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LS7/c$b;->n:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic g(LS7/c$b;)LZ7/a;
    .locals 0

    .line 1
    iget-object p0, p0, LS7/c$b;->o:LZ7/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic h(LS7/c$b;)LZ7/a;
    .locals 0

    .line 1
    iget-object p0, p0, LS7/c$b;->p:LZ7/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic i(LS7/c$b;)LW7/a;
    .locals 0

    .line 1
    iget-object p0, p0, LS7/c$b;->q:LW7/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic j(LS7/c$b;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, LS7/c$b;->r:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic k(LS7/c$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LS7/c$b;->s:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic l(LS7/c$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LS7/c$b;->t:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic m(LS7/c$b;)I
    .locals 0

    .line 1
    iget p0, p0, LS7/c$b;->c:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic n(LS7/c$b;)I
    .locals 0

    .line 1
    iget p0, p0, LS7/c$b;->u:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic o(LS7/c$b;)Landroid/graphics/drawable/Drawable;
    .locals 0

    .line 1
    iget-object p0, p0, LS7/c$b;->d:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic p(LS7/c$b;)Landroid/graphics/drawable/Drawable;
    .locals 0

    .line 1
    iget-object p0, p0, LS7/c$b;->e:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic q(LS7/c$b;)Landroid/graphics/drawable/Drawable;
    .locals 0

    .line 1
    iget-object p0, p0, LS7/c$b;->f:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic r(LS7/c$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LS7/c$b;->g:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic s(LS7/c$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LS7/c$b;->h:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic t(LS7/c$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LS7/c$b;->i:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic u(LS7/c$b;)LT7/d;
    .locals 0

    .line 1
    iget-object p0, p0, LS7/c$b;->j:LT7/d;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public A(Z)LS7/c$b;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LS7/c$b;->B(Z)LS7/c$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public B(Z)LS7/c$b;
    .locals 0

    .line 1
    iput-boolean p1, p0, LS7/c$b;->i:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public C(LS7/c;)LS7/c$b;
    .locals 1

    .line 1
    invoke-static {p1}, LS7/c;->a(LS7/c;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, LS7/c$b;->a:I

    .line 6
    .line 7
    invoke-static {p1}, LS7/c;->b(LS7/c;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, LS7/c$b;->b:I

    .line 12
    .line 13
    invoke-static {p1}, LS7/c;->c(LS7/c;)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iput v0, p0, LS7/c$b;->c:I

    .line 18
    .line 19
    invoke-static {p1}, LS7/c;->d(LS7/c;)Landroid/graphics/drawable/Drawable;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, LS7/c$b;->d:Landroid/graphics/drawable/Drawable;

    .line 24
    .line 25
    invoke-static {p1}, LS7/c;->e(LS7/c;)Landroid/graphics/drawable/Drawable;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, LS7/c$b;->e:Landroid/graphics/drawable/Drawable;

    .line 30
    .line 31
    invoke-static {p1}, LS7/c;->f(LS7/c;)Landroid/graphics/drawable/Drawable;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iput-object v0, p0, LS7/c$b;->f:Landroid/graphics/drawable/Drawable;

    .line 36
    .line 37
    invoke-static {p1}, LS7/c;->g(LS7/c;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    iput-boolean v0, p0, LS7/c$b;->g:Z

    .line 42
    .line 43
    invoke-static {p1}, LS7/c;->h(LS7/c;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    iput-boolean v0, p0, LS7/c$b;->h:Z

    .line 48
    .line 49
    invoke-static {p1}, LS7/c;->i(LS7/c;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    iput-boolean v0, p0, LS7/c$b;->i:Z

    .line 54
    .line 55
    invoke-static {p1}, LS7/c;->j(LS7/c;)LT7/d;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iput-object v0, p0, LS7/c$b;->j:LT7/d;

    .line 60
    .line 61
    invoke-static {p1}, LS7/c;->k(LS7/c;)Landroid/graphics/BitmapFactory$Options;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    iput-object v0, p0, LS7/c$b;->k:Landroid/graphics/BitmapFactory$Options;

    .line 66
    .line 67
    invoke-static {p1}, LS7/c;->l(LS7/c;)I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    iput v0, p0, LS7/c$b;->l:I

    .line 72
    .line 73
    invoke-static {p1}, LS7/c;->m(LS7/c;)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    iput-boolean v0, p0, LS7/c$b;->m:Z

    .line 78
    .line 79
    invoke-static {p1}, LS7/c;->n(LS7/c;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    iput-object v0, p0, LS7/c$b;->n:Ljava/lang/Object;

    .line 84
    .line 85
    invoke-static {p1}, LS7/c;->o(LS7/c;)LZ7/a;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    iput-object v0, p0, LS7/c$b;->o:LZ7/a;

    .line 90
    .line 91
    invoke-static {p1}, LS7/c;->p(LS7/c;)LZ7/a;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    iput-object v0, p0, LS7/c$b;->p:LZ7/a;

    .line 96
    .line 97
    invoke-static {p1}, LS7/c;->q(LS7/c;)LW7/a;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    iput-object v0, p0, LS7/c$b;->q:LW7/a;

    .line 102
    .line 103
    invoke-static {p1}, LS7/c;->r(LS7/c;)Landroid/os/Handler;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    iput-object v0, p0, LS7/c$b;->r:Landroid/os/Handler;

    .line 108
    .line 109
    invoke-static {p1}, LS7/c;->s(LS7/c;)Z

    .line 110
    .line 111
    .line 112
    move-result p1

    .line 113
    iput-boolean p1, p0, LS7/c$b;->s:Z

    .line 114
    .line 115
    return-object p0
.end method

.method public D(Z)LS7/c$b;
    .locals 0

    .line 1
    iput-boolean p1, p0, LS7/c$b;->m:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public E(Landroid/graphics/BitmapFactory$Options;)LS7/c$b;
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, LS7/c$b;->k:Landroid/graphics/BitmapFactory$Options;

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 7
    .line 8
    const-string v0, "decodingOptions can\'t be null"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public F(I)LS7/c$b;
    .locals 0

    .line 1
    iput p1, p0, LS7/c$b;->l:I

    .line 2
    .line 3
    return-object p0
.end method

.method public G(LW7/a;)LS7/c$b;
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, LS7/c$b;->q:LW7/a;

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 7
    .line 8
    const-string v0, "displayer can\'t be null"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public H(Ljava/lang/Object;)LS7/c$b;
    .locals 0

    .line 1
    iput-object p1, p0, LS7/c$b;->n:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public I(Landroid/os/Handler;)LS7/c$b;
    .locals 0

    .line 1
    iput-object p1, p0, LS7/c$b;->r:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public J(LT7/d;)LS7/c$b;
    .locals 0

    .line 1
    iput-object p1, p0, LS7/c$b;->j:LT7/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public K(Z)LS7/c$b;
    .locals 0

    .line 1
    iput-boolean p1, p0, LS7/c$b;->t:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public L(I)LS7/c$b;
    .locals 0

    .line 1
    iput p1, p0, LS7/c$b;->u:I

    .line 2
    .line 3
    return-object p0
.end method

.method public M(LZ7/a;)LS7/c$b;
    .locals 0

    .line 1
    iput-object p1, p0, LS7/c$b;->p:LZ7/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public N(LZ7/a;)LS7/c$b;
    .locals 0

    .line 1
    iput-object p1, p0, LS7/c$b;->o:LZ7/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public O()LS7/c$b;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LS7/c$b;->g:Z

    .line 3
    .line 4
    return-object p0
.end method

.method public P(Z)LS7/c$b;
    .locals 0

    .line 1
    iput-boolean p1, p0, LS7/c$b;->g:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public Q(I)LS7/c$b;
    .locals 0

    .line 1
    iput p1, p0, LS7/c$b;->b:I

    .line 2
    .line 3
    return-object p0
.end method

.method public R(Landroid/graphics/drawable/Drawable;)LS7/c$b;
    .locals 0

    .line 1
    iput-object p1, p0, LS7/c$b;->e:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object p0
.end method

.method public S(I)LS7/c$b;
    .locals 0

    .line 1
    iput p1, p0, LS7/c$b;->c:I

    .line 2
    .line 3
    return-object p0
.end method

.method public T(Landroid/graphics/drawable/Drawable;)LS7/c$b;
    .locals 0

    .line 1
    iput-object p1, p0, LS7/c$b;->f:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object p0
.end method

.method public U(I)LS7/c$b;
    .locals 0

    .line 1
    iput p1, p0, LS7/c$b;->a:I

    .line 2
    .line 3
    return-object p0
.end method

.method public V(Landroid/graphics/drawable/Drawable;)LS7/c$b;
    .locals 0

    .line 1
    iput-object p1, p0, LS7/c$b;->d:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object p0
.end method

.method public W(I)LS7/c$b;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iput p1, p0, LS7/c$b;->a:I

    .line 2
    .line 3
    return-object p0
.end method

.method public X(Z)LS7/c$b;
    .locals 0

    .line 1
    iput-boolean p1, p0, LS7/c$b;->s:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public v(Landroid/graphics/Bitmap$Config;)LS7/c$b;
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, LS7/c$b;->k:Landroid/graphics/BitmapFactory$Options;

    .line 4
    .line 5
    iput-object p1, v0, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 9
    .line 10
    const-string v0, "bitmapConfig can\'t be null"

    .line 11
    .line 12
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public w()LS7/c;
    .locals 2

    .line 1
    new-instance v0, LS7/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LS7/c;-><init>(LS7/c$b;LS7/c$a;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public x()LS7/c$b;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LS7/c$b;->h:Z

    .line 3
    .line 4
    return-object p0
.end method

.method public y(Z)LS7/c$b;
    .locals 0

    .line 1
    iput-boolean p1, p0, LS7/c$b;->h:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public z()LS7/c$b;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, LS7/c$b;->B(Z)LS7/c$b;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method
