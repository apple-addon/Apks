.class public abstract Lad/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Cloneable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Lad/a<",
        "TT;>;>",
        "Ljava/lang/Object;",
        "Ljava/lang/Cloneable;"
    }
.end annotation


# instance fields
.field public H:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public L:Z

.field public M:Landroid/content/res/Resources$Theme;

.field public Q:Z

.field public T:Z

.field public U:Z

.field public V:Z

.field public a:I

.field public b:LKc/l;

.field public c:Lcom/bumptech/glide/g;

.field public d:Landroid/graphics/drawable/Drawable;

.field public e:I

.field public f:Z

.field public g:I

.field public h:I

.field public j:LIc/f;

.field public k:Z

.field public l:Z

.field public x:LIc/i;

.field public y:Led/b;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LKc/l;->c:LKc/l$e;

    .line 5
    .line 6
    iput-object v0, p0, Lad/a;->b:LKc/l;

    .line 7
    .line 8
    sget-object v0, Lcom/bumptech/glide/g;->NORMAL:Lcom/bumptech/glide/g;

    .line 9
    .line 10
    iput-object v0, p0, Lad/a;->c:Lcom/bumptech/glide/g;

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, Lad/a;->f:Z

    .line 14
    .line 15
    const/4 v1, -0x1

    .line 16
    iput v1, p0, Lad/a;->g:I

    .line 17
    .line 18
    iput v1, p0, Lad/a;->h:I

    .line 19
    .line 20
    sget-object v1, Ldd/c;->b:Ldd/c;

    .line 21
    .line 22
    iput-object v1, p0, Lad/a;->j:LIc/f;

    .line 23
    .line 24
    iput-boolean v0, p0, Lad/a;->l:Z

    .line 25
    .line 26
    new-instance v1, LIc/i;

    .line 27
    .line 28
    invoke-direct {v1}, LIc/i;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object v1, p0, Lad/a;->x:LIc/i;

    .line 32
    .line 33
    new-instance v1, Led/b;

    .line 34
    .line 35
    invoke-direct {v1}, LF/a;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object v1, p0, Lad/a;->y:Led/b;

    .line 39
    .line 40
    const-class v1, Ljava/lang/Object;

    .line 41
    .line 42
    iput-object v1, p0, Lad/a;->H:Ljava/lang/Class;

    .line 43
    .line 44
    iput-boolean v0, p0, Lad/a;->U:Z

    .line 45
    .line 46
    return-void
.end method

.method public static m(II)Z
    .locals 0

    .line 1
    and-int/2addr p0, p1

    .line 2
    if-eqz p0, :cond_0

    .line 3
    .line 4
    const/4 p0, 0x1

    .line 5
    return p0

    .line 6
    :cond_0
    const/4 p0, 0x0

    .line 7
    return p0
.end method


# virtual methods
.method public A(Z)Lad/a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)TT;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lad/a;->Q:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lad/a;->e()Lad/a;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, v1}, Lad/a;->A(Z)Lad/a;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :cond_0
    xor-int/2addr p1, v1

    .line 16
    iput-boolean p1, p0, Lad/a;->f:Z

    .line 17
    .line 18
    iget p1, p0, Lad/a;->a:I

    .line 19
    .line 20
    or-int/lit16 p1, p1, 0x100

    .line 21
    .line 22
    iput p1, p0, Lad/a;->a:I

    .line 23
    .line 24
    invoke-virtual {p0}, Lad/a;->x()V

    .line 25
    .line 26
    .line 27
    return-object p0
.end method

.method public B(Landroid/content/res/Resources$Theme;)Lad/a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/res/Resources$Theme;",
            ")TT;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lad/a;->Q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lad/a;->e()Lad/a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0, p1}, Lad/a;->B(Landroid/content/res/Resources$Theme;)Lad/a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    iput-object p1, p0, Lad/a;->M:Landroid/content/res/Resources$Theme;

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    iget v0, p0, Lad/a;->a:I

    .line 19
    .line 20
    const v1, 0x8000

    .line 21
    .line 22
    .line 23
    or-int/2addr v0, v1

    .line 24
    iput v0, p0, Lad/a;->a:I

    .line 25
    .line 26
    sget-object v0, LTc/e;->b:LIc/h;

    .line 27
    .line 28
    invoke-virtual {p0, v0, p1}, Lad/a;->y(LIc/h;Ljava/lang/Object;)Lad/a;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :cond_1
    iget p1, p0, Lad/a;->a:I

    .line 34
    .line 35
    const v0, -0x8001

    .line 36
    .line 37
    .line 38
    and-int/2addr p1, v0

    .line 39
    iput p1, p0, Lad/a;->a:I

    .line 40
    .line 41
    sget-object p1, LTc/e;->b:LIc/h;

    .line 42
    .line 43
    invoke-virtual {p0, p1}, Lad/a;->w(LIc/h;)Lad/a;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0
.end method

.method public C(I)Lad/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TT;"
        }
    .end annotation

    .line 1
    sget-object v0, LPc/b;->b:LIc/h;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, v0, p1}, Lad/a;->y(LIc/h;Ljava/lang/Object;)Lad/a;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public D(LIc/m;)Lad/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LIc/m<",
            "Landroid/graphics/Bitmap;",
            ">;)TT;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, Lad/a;->E(LIc/m;Z)Lad/a;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public final E(LIc/m;Z)Lad/a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LIc/m<",
            "Landroid/graphics/Bitmap;",
            ">;Z)TT;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lad/a;->Q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lad/a;->e()Lad/a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0, p1, p2}, Lad/a;->E(LIc/m;Z)Lad/a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    new-instance v0, LRc/p;

    .line 15
    .line 16
    invoke-direct {v0, p1, p2}, LRc/p;-><init>(LIc/m;Z)V

    .line 17
    .line 18
    .line 19
    const-class v1, Landroid/graphics/Bitmap;

    .line 20
    .line 21
    invoke-virtual {p0, v1, p1, p2}, Lad/a;->G(Ljava/lang/Class;LIc/m;Z)Lad/a;

    .line 22
    .line 23
    .line 24
    const-class v1, Landroid/graphics/drawable/Drawable;

    .line 25
    .line 26
    invoke-virtual {p0, v1, v0, p2}, Lad/a;->G(Ljava/lang/Class;LIc/m;Z)Lad/a;

    .line 27
    .line 28
    .line 29
    const-class v1, Landroid/graphics/drawable/BitmapDrawable;

    .line 30
    .line 31
    invoke-virtual {p0, v1, v0, p2}, Lad/a;->G(Ljava/lang/Class;LIc/m;Z)Lad/a;

    .line 32
    .line 33
    .line 34
    new-instance v0, LVc/e;

    .line 35
    .line 36
    invoke-direct {v0, p1}, LVc/e;-><init>(LIc/m;)V

    .line 37
    .line 38
    .line 39
    const-class p1, LVc/c;

    .line 40
    .line 41
    invoke-virtual {p0, p1, v0, p2}, Lad/a;->G(Ljava/lang/Class;LIc/m;Z)Lad/a;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lad/a;->x()V

    .line 45
    .line 46
    .line 47
    return-object p0
.end method

.method public final F(LRc/m;LRc/f;)Lad/a;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lad/a;->Q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lad/a;->e()Lad/a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0, p1, p2}, Lad/a;->F(LRc/m;LRc/f;)Lad/a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-virtual {p0, p1}, Lad/a;->h(LRc/m;)Lad/a;

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p2}, Lad/a;->D(LIc/m;)Lad/a;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public final G(Ljava/lang/Class;LIc/m;Z)Lad/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Y:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TY;>;",
            "LIc/m<",
            "TY;>;Z)TT;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lad/a;->Q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lad/a;->e()Lad/a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0, p1, p2, p3}, Lad/a;->G(Ljava/lang/Class;LIc/m;Z)Lad/a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-static {p2}, LP0/o;->g(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lad/a;->y:Led/b;

    .line 18
    .line 19
    invoke-virtual {v0, p1, p2}, Led/b;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    iget p1, p0, Lad/a;->a:I

    .line 23
    .line 24
    const/4 p2, 0x1

    .line 25
    iput-boolean p2, p0, Lad/a;->l:Z

    .line 26
    .line 27
    const v0, 0x10800

    .line 28
    .line 29
    .line 30
    or-int/2addr v0, p1

    .line 31
    iput v0, p0, Lad/a;->a:I

    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    iput-boolean v0, p0, Lad/a;->U:Z

    .line 35
    .line 36
    if-eqz p3, :cond_1

    .line 37
    .line 38
    const p3, 0x30800

    .line 39
    .line 40
    .line 41
    or-int/2addr p1, p3

    .line 42
    iput p1, p0, Lad/a;->a:I

    .line 43
    .line 44
    iput-boolean p2, p0, Lad/a;->k:Z

    .line 45
    .line 46
    :cond_1
    invoke-virtual {p0}, Lad/a;->x()V

    .line 47
    .line 48
    .line 49
    return-object p0
.end method

.method public H()Lad/a;
    .locals 2

    .line 1
    iget-boolean v0, p0, Lad/a;->Q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lad/a;->e()Lad/a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Lad/a;->H()Lad/a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 v0, 0x1

    .line 15
    iput-boolean v0, p0, Lad/a;->V:Z

    .line 16
    .line 17
    iget v0, p0, Lad/a;->a:I

    .line 18
    .line 19
    const/high16 v1, 0x100000

    .line 20
    .line 21
    or-int/2addr v0, v1

    .line 22
    iput v0, p0, Lad/a;->a:I

    .line 23
    .line 24
    invoke-virtual {p0}, Lad/a;->x()V

    .line 25
    .line 26
    .line 27
    return-object p0
.end method

.method public a(Lad/a;)Lad/a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lad/a<",
            "*>;)TT;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lad/a;->Q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lad/a;->e()Lad/a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0, p1}, Lad/a;->a(Lad/a;)Lad/a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    iget v0, p1, Lad/a;->a:I

    .line 15
    .line 16
    iget v0, p1, Lad/a;->a:I

    .line 17
    .line 18
    const/high16 v1, 0x100000

    .line 19
    .line 20
    invoke-static {v0, v1}, Lad/a;->m(II)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-boolean v0, p1, Lad/a;->V:Z

    .line 27
    .line 28
    iput-boolean v0, p0, Lad/a;->V:Z

    .line 29
    .line 30
    :cond_1
    iget v0, p1, Lad/a;->a:I

    .line 31
    .line 32
    const/4 v1, 0x4

    .line 33
    invoke-static {v0, v1}, Lad/a;->m(II)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    iget-object v0, p1, Lad/a;->b:LKc/l;

    .line 40
    .line 41
    iput-object v0, p0, Lad/a;->b:LKc/l;

    .line 42
    .line 43
    :cond_2
    iget v0, p1, Lad/a;->a:I

    .line 44
    .line 45
    const/16 v1, 0x8

    .line 46
    .line 47
    invoke-static {v0, v1}, Lad/a;->m(II)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_3

    .line 52
    .line 53
    iget-object v0, p1, Lad/a;->c:Lcom/bumptech/glide/g;

    .line 54
    .line 55
    iput-object v0, p0, Lad/a;->c:Lcom/bumptech/glide/g;

    .line 56
    .line 57
    :cond_3
    iget v0, p1, Lad/a;->a:I

    .line 58
    .line 59
    const/16 v1, 0x10

    .line 60
    .line 61
    invoke-static {v0, v1}, Lad/a;->m(II)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    const/4 v1, 0x0

    .line 66
    if-eqz v0, :cond_4

    .line 67
    .line 68
    iget-object v0, p1, Lad/a;->d:Landroid/graphics/drawable/Drawable;

    .line 69
    .line 70
    iput-object v0, p0, Lad/a;->d:Landroid/graphics/drawable/Drawable;

    .line 71
    .line 72
    iput v1, p0, Lad/a;->e:I

    .line 73
    .line 74
    iget v0, p0, Lad/a;->a:I

    .line 75
    .line 76
    and-int/lit8 v0, v0, -0x21

    .line 77
    .line 78
    iput v0, p0, Lad/a;->a:I

    .line 79
    .line 80
    :cond_4
    iget v0, p1, Lad/a;->a:I

    .line 81
    .line 82
    const/16 v2, 0x20

    .line 83
    .line 84
    invoke-static {v0, v2}, Lad/a;->m(II)Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-eqz v0, :cond_5

    .line 89
    .line 90
    iget v0, p1, Lad/a;->e:I

    .line 91
    .line 92
    iput v0, p0, Lad/a;->e:I

    .line 93
    .line 94
    const/4 v0, 0x0

    .line 95
    iput-object v0, p0, Lad/a;->d:Landroid/graphics/drawable/Drawable;

    .line 96
    .line 97
    iget v0, p0, Lad/a;->a:I

    .line 98
    .line 99
    and-int/lit8 v0, v0, -0x11

    .line 100
    .line 101
    iput v0, p0, Lad/a;->a:I

    .line 102
    .line 103
    :cond_5
    iget v0, p1, Lad/a;->a:I

    .line 104
    .line 105
    const/16 v2, 0x40

    .line 106
    .line 107
    invoke-static {v0, v2}, Lad/a;->m(II)Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-eqz v0, :cond_6

    .line 112
    .line 113
    iget v0, p0, Lad/a;->a:I

    .line 114
    .line 115
    and-int/lit16 v0, v0, -0x81

    .line 116
    .line 117
    iput v0, p0, Lad/a;->a:I

    .line 118
    .line 119
    :cond_6
    iget v0, p1, Lad/a;->a:I

    .line 120
    .line 121
    const/16 v2, 0x80

    .line 122
    .line 123
    invoke-static {v0, v2}, Lad/a;->m(II)Z

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    if-eqz v0, :cond_7

    .line 128
    .line 129
    iget v0, p0, Lad/a;->a:I

    .line 130
    .line 131
    and-int/lit8 v0, v0, -0x41

    .line 132
    .line 133
    iput v0, p0, Lad/a;->a:I

    .line 134
    .line 135
    :cond_7
    iget v0, p1, Lad/a;->a:I

    .line 136
    .line 137
    const/16 v2, 0x100

    .line 138
    .line 139
    invoke-static {v0, v2}, Lad/a;->m(II)Z

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    if-eqz v0, :cond_8

    .line 144
    .line 145
    iget-boolean v0, p1, Lad/a;->f:Z

    .line 146
    .line 147
    iput-boolean v0, p0, Lad/a;->f:Z

    .line 148
    .line 149
    :cond_8
    iget v0, p1, Lad/a;->a:I

    .line 150
    .line 151
    const/16 v2, 0x200

    .line 152
    .line 153
    invoke-static {v0, v2}, Lad/a;->m(II)Z

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    if-eqz v0, :cond_9

    .line 158
    .line 159
    iget v0, p1, Lad/a;->h:I

    .line 160
    .line 161
    iput v0, p0, Lad/a;->h:I

    .line 162
    .line 163
    iget v0, p1, Lad/a;->g:I

    .line 164
    .line 165
    iput v0, p0, Lad/a;->g:I

    .line 166
    .line 167
    :cond_9
    iget v0, p1, Lad/a;->a:I

    .line 168
    .line 169
    const/16 v2, 0x400

    .line 170
    .line 171
    invoke-static {v0, v2}, Lad/a;->m(II)Z

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    if-eqz v0, :cond_a

    .line 176
    .line 177
    iget-object v0, p1, Lad/a;->j:LIc/f;

    .line 178
    .line 179
    iput-object v0, p0, Lad/a;->j:LIc/f;

    .line 180
    .line 181
    :cond_a
    iget v0, p1, Lad/a;->a:I

    .line 182
    .line 183
    const/16 v2, 0x1000

    .line 184
    .line 185
    invoke-static {v0, v2}, Lad/a;->m(II)Z

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    if-eqz v0, :cond_b

    .line 190
    .line 191
    iget-object v0, p1, Lad/a;->H:Ljava/lang/Class;

    .line 192
    .line 193
    iput-object v0, p0, Lad/a;->H:Ljava/lang/Class;

    .line 194
    .line 195
    :cond_b
    iget v0, p1, Lad/a;->a:I

    .line 196
    .line 197
    const/16 v2, 0x2000

    .line 198
    .line 199
    invoke-static {v0, v2}, Lad/a;->m(II)Z

    .line 200
    .line 201
    .line 202
    move-result v0

    .line 203
    if-eqz v0, :cond_c

    .line 204
    .line 205
    iget v0, p0, Lad/a;->a:I

    .line 206
    .line 207
    and-int/lit16 v0, v0, -0x4001

    .line 208
    .line 209
    iput v0, p0, Lad/a;->a:I

    .line 210
    .line 211
    :cond_c
    iget v0, p1, Lad/a;->a:I

    .line 212
    .line 213
    const/16 v2, 0x4000

    .line 214
    .line 215
    invoke-static {v0, v2}, Lad/a;->m(II)Z

    .line 216
    .line 217
    .line 218
    move-result v0

    .line 219
    if-eqz v0, :cond_d

    .line 220
    .line 221
    iget v0, p0, Lad/a;->a:I

    .line 222
    .line 223
    and-int/lit16 v0, v0, -0x2001

    .line 224
    .line 225
    iput v0, p0, Lad/a;->a:I

    .line 226
    .line 227
    :cond_d
    iget v0, p1, Lad/a;->a:I

    .line 228
    .line 229
    const v2, 0x8000

    .line 230
    .line 231
    .line 232
    invoke-static {v0, v2}, Lad/a;->m(II)Z

    .line 233
    .line 234
    .line 235
    move-result v0

    .line 236
    if-eqz v0, :cond_e

    .line 237
    .line 238
    iget-object v0, p1, Lad/a;->M:Landroid/content/res/Resources$Theme;

    .line 239
    .line 240
    iput-object v0, p0, Lad/a;->M:Landroid/content/res/Resources$Theme;

    .line 241
    .line 242
    :cond_e
    iget v0, p1, Lad/a;->a:I

    .line 243
    .line 244
    const/high16 v2, 0x10000

    .line 245
    .line 246
    invoke-static {v0, v2}, Lad/a;->m(II)Z

    .line 247
    .line 248
    .line 249
    move-result v0

    .line 250
    if-eqz v0, :cond_f

    .line 251
    .line 252
    iget-boolean v0, p1, Lad/a;->l:Z

    .line 253
    .line 254
    iput-boolean v0, p0, Lad/a;->l:Z

    .line 255
    .line 256
    :cond_f
    iget v0, p1, Lad/a;->a:I

    .line 257
    .line 258
    const/high16 v2, 0x20000

    .line 259
    .line 260
    invoke-static {v0, v2}, Lad/a;->m(II)Z

    .line 261
    .line 262
    .line 263
    move-result v0

    .line 264
    if-eqz v0, :cond_10

    .line 265
    .line 266
    iget-boolean v0, p1, Lad/a;->k:Z

    .line 267
    .line 268
    iput-boolean v0, p0, Lad/a;->k:Z

    .line 269
    .line 270
    :cond_10
    iget v0, p1, Lad/a;->a:I

    .line 271
    .line 272
    const/16 v2, 0x800

    .line 273
    .line 274
    invoke-static {v0, v2}, Lad/a;->m(II)Z

    .line 275
    .line 276
    .line 277
    move-result v0

    .line 278
    if-eqz v0, :cond_11

    .line 279
    .line 280
    iget-object v0, p0, Lad/a;->y:Led/b;

    .line 281
    .line 282
    iget-object v2, p1, Lad/a;->y:Led/b;

    .line 283
    .line 284
    invoke-virtual {v0, v2}, LF/a;->putAll(Ljava/util/Map;)V

    .line 285
    .line 286
    .line 287
    iget-boolean v0, p1, Lad/a;->U:Z

    .line 288
    .line 289
    iput-boolean v0, p0, Lad/a;->U:Z

    .line 290
    .line 291
    :cond_11
    iget v0, p1, Lad/a;->a:I

    .line 292
    .line 293
    const/high16 v2, 0x80000

    .line 294
    .line 295
    invoke-static {v0, v2}, Lad/a;->m(II)Z

    .line 296
    .line 297
    .line 298
    move-result v0

    .line 299
    if-eqz v0, :cond_12

    .line 300
    .line 301
    iget-boolean v0, p1, Lad/a;->T:Z

    .line 302
    .line 303
    iput-boolean v0, p0, Lad/a;->T:Z

    .line 304
    .line 305
    :cond_12
    iget-boolean v0, p0, Lad/a;->l:Z

    .line 306
    .line 307
    if-nez v0, :cond_13

    .line 308
    .line 309
    iget-object v0, p0, Lad/a;->y:Led/b;

    .line 310
    .line 311
    invoke-virtual {v0}, Led/b;->clear()V

    .line 312
    .line 313
    .line 314
    iget v0, p0, Lad/a;->a:I

    .line 315
    .line 316
    iput-boolean v1, p0, Lad/a;->k:Z

    .line 317
    .line 318
    const v1, -0x20801

    .line 319
    .line 320
    .line 321
    and-int/2addr v0, v1

    .line 322
    iput v0, p0, Lad/a;->a:I

    .line 323
    .line 324
    const/4 v0, 0x1

    .line 325
    iput-boolean v0, p0, Lad/a;->U:Z

    .line 326
    .line 327
    :cond_13
    iget v0, p0, Lad/a;->a:I

    .line 328
    .line 329
    iget v1, p1, Lad/a;->a:I

    .line 330
    .line 331
    or-int/2addr v0, v1

    .line 332
    iput v0, p0, Lad/a;->a:I

    .line 333
    .line 334
    iget-object v0, p0, Lad/a;->x:LIc/i;

    .line 335
    .line 336
    iget-object p1, p1, Lad/a;->x:LIc/i;

    .line 337
    .line 338
    iget-object v0, v0, LIc/i;->b:Led/b;

    .line 339
    .line 340
    iget-object p1, p1, LIc/i;->b:Led/b;

    .line 341
    .line 342
    invoke-virtual {v0, p1}, Led/b;->i(LF/a;)V

    .line 343
    .line 344
    .line 345
    invoke-virtual {p0}, Lad/a;->x()V

    .line 346
    .line 347
    .line 348
    return-object p0
.end method

.method public b()Lad/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lad/a;->L:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-boolean v0, p0, Lad/a;->Q:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 11
    .line 12
    const-string v0, "You cannot auto lock an already locked options object, try clone() first"

    .line 13
    .line 14
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p0

    .line 18
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 19
    iput-boolean v0, p0, Lad/a;->Q:Z

    .line 20
    .line 21
    invoke-virtual {p0}, Lad/a;->n()Lad/a;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public c()Lad/a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    sget-object v0, LRc/m;->c:LRc/m$d;

    .line 2
    .line 3
    new-instance v1, LRc/i;

    .line 4
    .line 5
    invoke-direct {v1}, LRc/f;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0, v1}, Lad/a;->F(LRc/m;LRc/f;)Lad/a;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lad/a;->e()Lad/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public e()Lad/a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lad/a;

    .line 6
    .line 7
    new-instance v1, LIc/i;

    .line 8
    .line 9
    invoke-direct {v1}, LIc/i;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v1, v0, Lad/a;->x:LIc/i;

    .line 13
    .line 14
    iget-object v2, p0, Lad/a;->x:LIc/i;

    .line 15
    .line 16
    iget-object v1, v1, LIc/i;->b:Led/b;

    .line 17
    .line 18
    iget-object v2, v2, LIc/i;->b:Led/b;

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Led/b;->i(LF/a;)V

    .line 21
    .line 22
    .line 23
    new-instance v1, Led/b;

    .line 24
    .line 25
    invoke-direct {v1}, LF/a;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v1, v0, Lad/a;->y:Led/b;

    .line 29
    .line 30
    iget-object p0, p0, Lad/a;->y:Led/b;

    .line 31
    .line 32
    invoke-virtual {v1, p0}, LF/a;->putAll(Ljava/util/Map;)V

    .line 33
    .line 34
    .line 35
    const/4 p0, 0x0

    .line 36
    iput-boolean p0, v0, Lad/a;->L:Z

    .line 37
    .line 38
    iput-boolean p0, v0, Lad/a;->Q:Z
    :try_end_0
    .catch Ljava/lang/CloneNotSupportedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    return-object v0

    .line 41
    :catch_0
    move-exception p0

    .line 42
    new-instance v0, Ljava/lang/RuntimeException;

    .line 43
    .line 44
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    throw v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lad/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lad/a;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lad/a;->l(Lad/a;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0
.end method

.method public f(Ljava/lang/Class;)Lad/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)TT;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lad/a;->Q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lad/a;->e()Lad/a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0, p1}, Lad/a;->f(Ljava/lang/Class;)Lad/a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    iput-object p1, p0, Lad/a;->H:Ljava/lang/Class;

    .line 15
    .line 16
    iget p1, p0, Lad/a;->a:I

    .line 17
    .line 18
    or-int/lit16 p1, p1, 0x1000

    .line 19
    .line 20
    iput p1, p0, Lad/a;->a:I

    .line 21
    .line 22
    invoke-virtual {p0}, Lad/a;->x()V

    .line 23
    .line 24
    .line 25
    return-object p0
.end method

.method public g(LKc/l;)Lad/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LKc/l;",
            ")TT;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lad/a;->Q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lad/a;->e()Lad/a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0, p1}, Lad/a;->g(LKc/l;)Lad/a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const-string v0, "Argument must not be null"

    .line 15
    .line 16
    invoke-static {p1, v0}, LP0/o;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lad/a;->b:LKc/l;

    .line 20
    .line 21
    iget p1, p0, Lad/a;->a:I

    .line 22
    .line 23
    or-int/lit8 p1, p1, 0x4

    .line 24
    .line 25
    iput p1, p0, Lad/a;->a:I

    .line 26
    .line 27
    invoke-virtual {p0}, Lad/a;->x()V

    .line 28
    .line 29
    .line 30
    return-object p0
.end method

.method public h(LRc/m;)Lad/a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LRc/m;",
            ")TT;"
        }
    .end annotation

    .line 1
    sget-object v0, LRc/m;->f:LIc/h;

    .line 2
    .line 3
    const-string v1, "Argument must not be null"

    .line 4
    .line 5
    invoke-static {p1, v1}, LP0/o;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0, p1}, Lad/a;->y(LIc/h;Ljava/lang/Object;)Lad/a;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    sget-object v0, Led/l;->a:[C

    .line 2
    .line 3
    const/high16 v0, 0x3f800000    # 1.0f

    .line 4
    .line 5
    invoke-static {v0}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/16 v1, 0x11

    .line 10
    .line 11
    invoke-static {v0, v1}, Led/l;->g(II)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iget v1, p0, Lad/a;->e:I

    .line 16
    .line 17
    invoke-static {v1, v0}, Led/l;->g(II)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iget-object v1, p0, Lad/a;->d:Landroid/graphics/drawable/Drawable;

    .line 22
    .line 23
    invoke-static {v0, v1}, Led/l;->h(ILjava/lang/Object;)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-static {v1, v0}, Led/l;->g(II)I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    const/4 v2, 0x0

    .line 33
    invoke-static {v0, v2}, Led/l;->h(ILjava/lang/Object;)I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    invoke-static {v1, v0}, Led/l;->g(II)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    invoke-static {v0, v2}, Led/l;->h(ILjava/lang/Object;)I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    iget-boolean v2, p0, Lad/a;->f:Z

    .line 46
    .line 47
    invoke-static {v2, v0}, Led/l;->g(II)I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    iget v2, p0, Lad/a;->g:I

    .line 52
    .line 53
    invoke-static {v2, v0}, Led/l;->g(II)I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    iget v2, p0, Lad/a;->h:I

    .line 58
    .line 59
    invoke-static {v2, v0}, Led/l;->g(II)I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    iget-boolean v2, p0, Lad/a;->k:Z

    .line 64
    .line 65
    invoke-static {v2, v0}, Led/l;->g(II)I

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    iget-boolean v2, p0, Lad/a;->l:Z

    .line 70
    .line 71
    invoke-static {v2, v0}, Led/l;->g(II)I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    invoke-static {v1, v0}, Led/l;->g(II)I

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    iget-boolean v1, p0, Lad/a;->T:Z

    .line 80
    .line 81
    invoke-static {v1, v0}, Led/l;->g(II)I

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    iget-object v1, p0, Lad/a;->b:LKc/l;

    .line 86
    .line 87
    invoke-static {v0, v1}, Led/l;->h(ILjava/lang/Object;)I

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    iget-object v1, p0, Lad/a;->c:Lcom/bumptech/glide/g;

    .line 92
    .line 93
    invoke-static {v0, v1}, Led/l;->h(ILjava/lang/Object;)I

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    iget-object v1, p0, Lad/a;->x:LIc/i;

    .line 98
    .line 99
    invoke-static {v0, v1}, Led/l;->h(ILjava/lang/Object;)I

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    iget-object v1, p0, Lad/a;->y:Led/b;

    .line 104
    .line 105
    invoke-static {v0, v1}, Led/l;->h(ILjava/lang/Object;)I

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    iget-object v1, p0, Lad/a;->H:Ljava/lang/Class;

    .line 110
    .line 111
    invoke-static {v0, v1}, Led/l;->h(ILjava/lang/Object;)I

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    iget-object v1, p0, Lad/a;->j:LIc/f;

    .line 116
    .line 117
    invoke-static {v0, v1}, Led/l;->h(ILjava/lang/Object;)I

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    iget-object p0, p0, Lad/a;->M:Landroid/content/res/Resources$Theme;

    .line 122
    .line 123
    invoke-static {v0, p0}, Led/l;->h(ILjava/lang/Object;)I

    .line 124
    .line 125
    .line 126
    move-result p0

    .line 127
    return p0
.end method

.method public i(I)Lad/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TT;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lad/a;->Q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lad/a;->e()Lad/a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0, p1}, Lad/a;->i(I)Lad/a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    iput p1, p0, Lad/a;->e:I

    .line 15
    .line 16
    iget p1, p0, Lad/a;->a:I

    .line 17
    .line 18
    or-int/lit8 p1, p1, 0x20

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    iput-object v0, p0, Lad/a;->d:Landroid/graphics/drawable/Drawable;

    .line 22
    .line 23
    and-int/lit8 p1, p1, -0x11

    .line 24
    .line 25
    iput p1, p0, Lad/a;->a:I

    .line 26
    .line 27
    invoke-virtual {p0}, Lad/a;->x()V

    .line 28
    .line 29
    .line 30
    return-object p0
.end method

.method public j(Landroid/graphics/drawable/Drawable;)Lad/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/drawable/Drawable;",
            ")TT;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lad/a;->Q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lad/a;->e()Lad/a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0, p1}, Lad/a;->j(Landroid/graphics/drawable/Drawable;)Lad/a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    iput-object p1, p0, Lad/a;->d:Landroid/graphics/drawable/Drawable;

    .line 15
    .line 16
    iget p1, p0, Lad/a;->a:I

    .line 17
    .line 18
    or-int/lit8 p1, p1, 0x10

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    iput v0, p0, Lad/a;->e:I

    .line 22
    .line 23
    and-int/lit8 p1, p1, -0x21

    .line 24
    .line 25
    iput p1, p0, Lad/a;->a:I

    .line 26
    .line 27
    invoke-virtual {p0}, Lad/a;->x()V

    .line 28
    .line 29
    .line 30
    return-object p0
.end method

.method public k(LIc/b;)Lad/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LIc/b;",
            ")TT;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, LP0/o;->g(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    sget-object v0, LRc/n;->f:LIc/h;

    .line 5
    .line 6
    invoke-virtual {p0, v0, p1}, Lad/a;->y(LIc/h;Ljava/lang/Object;)Lad/a;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    sget-object v0, LVc/h;->a:LIc/h;

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1}, Lad/a;->y(LIc/h;Ljava/lang/Object;)Lad/a;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public final l(Lad/a;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lad/a<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const/high16 v0, 0x3f800000    # 1.0f

    .line 5
    .line 6
    invoke-static {v0, v0}, Ljava/lang/Float;->compare(FF)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget v0, p0, Lad/a;->e:I

    .line 13
    .line 14
    iget v1, p1, Lad/a;->e:I

    .line 15
    .line 16
    if-ne v0, v1, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, Lad/a;->d:Landroid/graphics/drawable/Drawable;

    .line 19
    .line 20
    iget-object v1, p1, Lad/a;->d:Landroid/graphics/drawable/Drawable;

    .line 21
    .line 22
    invoke-static {v0, v1}, Led/l;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    iget-boolean v0, p0, Lad/a;->f:Z

    .line 29
    .line 30
    iget-boolean v1, p1, Lad/a;->f:Z

    .line 31
    .line 32
    if-ne v0, v1, :cond_0

    .line 33
    .line 34
    iget v0, p0, Lad/a;->g:I

    .line 35
    .line 36
    iget v1, p1, Lad/a;->g:I

    .line 37
    .line 38
    if-ne v0, v1, :cond_0

    .line 39
    .line 40
    iget v0, p0, Lad/a;->h:I

    .line 41
    .line 42
    iget v1, p1, Lad/a;->h:I

    .line 43
    .line 44
    if-ne v0, v1, :cond_0

    .line 45
    .line 46
    iget-boolean v0, p0, Lad/a;->k:Z

    .line 47
    .line 48
    iget-boolean v1, p1, Lad/a;->k:Z

    .line 49
    .line 50
    if-ne v0, v1, :cond_0

    .line 51
    .line 52
    iget-boolean v0, p0, Lad/a;->l:Z

    .line 53
    .line 54
    iget-boolean v1, p1, Lad/a;->l:Z

    .line 55
    .line 56
    if-ne v0, v1, :cond_0

    .line 57
    .line 58
    iget-boolean v0, p0, Lad/a;->T:Z

    .line 59
    .line 60
    iget-boolean v1, p1, Lad/a;->T:Z

    .line 61
    .line 62
    if-ne v0, v1, :cond_0

    .line 63
    .line 64
    iget-object v0, p0, Lad/a;->b:LKc/l;

    .line 65
    .line 66
    iget-object v1, p1, Lad/a;->b:LKc/l;

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_0

    .line 73
    .line 74
    iget-object v0, p0, Lad/a;->c:Lcom/bumptech/glide/g;

    .line 75
    .line 76
    iget-object v1, p1, Lad/a;->c:Lcom/bumptech/glide/g;

    .line 77
    .line 78
    if-ne v0, v1, :cond_0

    .line 79
    .line 80
    iget-object v0, p0, Lad/a;->x:LIc/i;

    .line 81
    .line 82
    iget-object v1, p1, Lad/a;->x:LIc/i;

    .line 83
    .line 84
    invoke-virtual {v0, v1}, LIc/i;->equals(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-eqz v0, :cond_0

    .line 89
    .line 90
    iget-object v0, p0, Lad/a;->y:Led/b;

    .line 91
    .line 92
    iget-object v1, p1, Lad/a;->y:Led/b;

    .line 93
    .line 94
    invoke-virtual {v0, v1}, LF/b0;->equals(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-eqz v0, :cond_0

    .line 99
    .line 100
    iget-object v0, p0, Lad/a;->H:Ljava/lang/Class;

    .line 101
    .line 102
    iget-object v1, p1, Lad/a;->H:Ljava/lang/Class;

    .line 103
    .line 104
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    if-eqz v0, :cond_0

    .line 109
    .line 110
    iget-object v0, p0, Lad/a;->j:LIc/f;

    .line 111
    .line 112
    iget-object v1, p1, Lad/a;->j:LIc/f;

    .line 113
    .line 114
    invoke-static {v0, v1}, Led/l;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    if-eqz v0, :cond_0

    .line 119
    .line 120
    iget-object p0, p0, Lad/a;->M:Landroid/content/res/Resources$Theme;

    .line 121
    .line 122
    iget-object p1, p1, Lad/a;->M:Landroid/content/res/Resources$Theme;

    .line 123
    .line 124
    invoke-static {p0, p1}, Led/l;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result p0

    .line 128
    if-eqz p0, :cond_0

    .line 129
    .line 130
    const/4 p0, 0x1

    .line 131
    return p0

    .line 132
    :cond_0
    const/4 p0, 0x0

    .line 133
    return p0
.end method

.method public n()Lad/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lad/a;->L:Z

    .line 3
    .line 4
    return-object p0
.end method

.method public o()Lad/a;
    .locals 2

    .line 1
    iget-boolean v0, p0, Lad/a;->Q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lad/a;->e()Lad/a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Lad/a;->o()Lad/a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 v0, 0x1

    .line 15
    iput-boolean v0, p0, Lad/a;->T:Z

    .line 16
    .line 17
    iget v0, p0, Lad/a;->a:I

    .line 18
    .line 19
    const/high16 v1, 0x80000

    .line 20
    .line 21
    or-int/2addr v0, v1

    .line 22
    iput v0, p0, Lad/a;->a:I

    .line 23
    .line 24
    invoke-virtual {p0}, Lad/a;->x()V

    .line 25
    .line 26
    .line 27
    return-object p0
.end method

.method public p()Lad/a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    sget-object v0, LRc/m;->c:LRc/m$d;

    .line 2
    .line 3
    new-instance v1, LRc/i;

    .line 4
    .line 5
    invoke-direct {v1}, LRc/f;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0, v1}, Lad/a;->s(LRc/m;LRc/f;)Lad/a;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public q()Lad/a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    sget-object v0, LRc/m;->b:LRc/m$c;

    .line 2
    .line 3
    new-instance v1, LRc/j;

    .line 4
    .line 5
    invoke-direct {v1}, LRc/f;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0, v1}, Lad/a;->s(LRc/m;LRc/f;)Lad/a;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, Lad/a;->U:Z

    .line 14
    .line 15
    return-object p0
.end method

.method public r()Lad/a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    sget-object v0, LRc/m;->a:LRc/m$e;

    .line 2
    .line 3
    new-instance v1, LRc/r;

    .line 4
    .line 5
    invoke-direct {v1}, LRc/f;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0, v1}, Lad/a;->s(LRc/m;LRc/f;)Lad/a;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, Lad/a;->U:Z

    .line 14
    .line 15
    return-object p0
.end method

.method public final s(LRc/m;LRc/f;)Lad/a;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lad/a;->Q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lad/a;->e()Lad/a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0, p1, p2}, Lad/a;->s(LRc/m;LRc/f;)Lad/a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-virtual {p0, p1}, Lad/a;->h(LRc/m;)Lad/a;

    .line 15
    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    invoke-virtual {p0, p2, p1}, Lad/a;->E(LIc/m;Z)Lad/a;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public t(II)Lad/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)TT;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lad/a;->Q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lad/a;->e()Lad/a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0, p1, p2}, Lad/a;->t(II)Lad/a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    iput p1, p0, Lad/a;->h:I

    .line 15
    .line 16
    iput p2, p0, Lad/a;->g:I

    .line 17
    .line 18
    iget p1, p0, Lad/a;->a:I

    .line 19
    .line 20
    or-int/lit16 p1, p1, 0x200

    .line 21
    .line 22
    iput p1, p0, Lad/a;->a:I

    .line 23
    .line 24
    invoke-virtual {p0}, Lad/a;->x()V

    .line 25
    .line 26
    .line 27
    return-object p0
.end method

.method public v(Lcom/bumptech/glide/g;)Lad/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/bumptech/glide/g;",
            ")TT;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lad/a;->Q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lad/a;->e()Lad/a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0, p1}, Lad/a;->v(Lcom/bumptech/glide/g;)Lad/a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const-string v0, "Argument must not be null"

    .line 15
    .line 16
    invoke-static {p1, v0}, LP0/o;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lad/a;->c:Lcom/bumptech/glide/g;

    .line 20
    .line 21
    iget p1, p0, Lad/a;->a:I

    .line 22
    .line 23
    or-int/lit8 p1, p1, 0x8

    .line 24
    .line 25
    iput p1, p0, Lad/a;->a:I

    .line 26
    .line 27
    invoke-virtual {p0}, Lad/a;->x()V

    .line 28
    .line 29
    .line 30
    return-object p0
.end method

.method public final w(LIc/h;)Lad/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LIc/h<",
            "*>;)TT;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lad/a;->Q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lad/a;->e()Lad/a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0, p1}, Lad/a;->w(LIc/h;)Lad/a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    iget-object v0, p0, Lad/a;->x:LIc/i;

    .line 15
    .line 16
    iget-object v0, v0, LIc/i;->b:Led/b;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, LF/b0;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lad/a;->x()V

    .line 22
    .line 23
    .line 24
    return-object p0
.end method

.method public final x()V
    .locals 1

    .line 1
    iget-boolean p0, p0, Lad/a;->L:Z

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    const-string v0, "You cannot modify locked T, consider clone()"

    .line 9
    .line 10
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p0
.end method

.method public y(LIc/h;Ljava/lang/Object;)Lad/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Y:",
            "Ljava/lang/Object;",
            ">(",
            "LIc/h<",
            "TY;>;TY;)TT;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lad/a;->Q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lad/a;->e()Lad/a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0, p1, p2}, Lad/a;->y(LIc/h;Ljava/lang/Object;)Lad/a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-static {p1}, LP0/o;->g(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-static {p2}, LP0/o;->g(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lad/a;->x:LIc/i;

    .line 21
    .line 22
    iget-object v0, v0, LIc/i;->b:Led/b;

    .line 23
    .line 24
    invoke-virtual {v0, p1, p2}, Led/b;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lad/a;->x()V

    .line 28
    .line 29
    .line 30
    return-object p0
.end method

.method public z(LIc/f;)Lad/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LIc/f;",
            ")TT;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lad/a;->Q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lad/a;->e()Lad/a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0, p1}, Lad/a;->z(LIc/f;)Lad/a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    iput-object p1, p0, Lad/a;->j:LIc/f;

    .line 15
    .line 16
    iget p1, p0, Lad/a;->a:I

    .line 17
    .line 18
    or-int/lit16 p1, p1, 0x400

    .line 19
    .line 20
    iput p1, p0, Lad/a;->a:I

    .line 21
    .line 22
    invoke-virtual {p0}, Lad/a;->x()V

    .line 23
    .line 24
    .line 25
    return-object p0
.end method
