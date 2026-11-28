.class public Lc2/m;
.super Lc2/j;
.source "MusicApp"


# instance fields
.field public A0:I

.field public B0:I

.field public C0:I

.field public D0:Z

.field public E0:I

.field public F0:I

.field public final G0:Ld2/b$a;

.field public H0:Ld2/b$b;

.field public x0:I

.field public y0:I

.field public z0:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lc2/j;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lc2/m;->x0:I

    .line 6
    .line 7
    iput v0, p0, Lc2/m;->y0:I

    .line 8
    .line 9
    iput v0, p0, Lc2/m;->z0:I

    .line 10
    .line 11
    iput v0, p0, Lc2/m;->A0:I

    .line 12
    .line 13
    iput v0, p0, Lc2/m;->B0:I

    .line 14
    .line 15
    iput v0, p0, Lc2/m;->C0:I

    .line 16
    .line 17
    iput-boolean v0, p0, Lc2/m;->D0:Z

    .line 18
    .line 19
    iput v0, p0, Lc2/m;->E0:I

    .line 20
    .line 21
    iput v0, p0, Lc2/m;->F0:I

    .line 22
    .line 23
    new-instance v0, Ld2/b$a;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lc2/m;->G0:Ld2/b$a;

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    iput-object v0, p0, Lc2/m;->H0:Ld2/b$b;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public a0(IIII)V
    .locals 0

    .line 1
    return-void
.end method

.method public final b0(Lc2/e;Lc2/e$b;ILc2/e$b;I)V
    .locals 2

    .line 1
    :goto_0
    iget-object v0, p0, Lc2/m;->H0:Ld2/b$b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lc2/e;->W:Lc2/e;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v1, Lc2/f;

    .line 10
    .line 11
    iget-object v0, v1, Lc2/f;->z0:Ld2/b$b;

    .line 12
    .line 13
    iput-object v0, p0, Lc2/m;->H0:Ld2/b$b;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p0, p0, Lc2/m;->G0:Ld2/b$a;

    .line 17
    .line 18
    iput-object p2, p0, Ld2/b$a;->a:Lc2/e$b;

    .line 19
    .line 20
    iput-object p4, p0, Ld2/b$a;->b:Lc2/e$b;

    .line 21
    .line 22
    iput p3, p0, Ld2/b$a;->c:I

    .line 23
    .line 24
    iput p5, p0, Ld2/b$a;->d:I

    .line 25
    .line 26
    invoke-interface {v0, p1, p0}, Ld2/b$b;->b(Lc2/e;Ld2/b$a;)V

    .line 27
    .line 28
    .line 29
    iget p2, p0, Ld2/b$a;->e:I

    .line 30
    .line 31
    invoke-virtual {p1, p2}, Lc2/e;->W(I)V

    .line 32
    .line 33
    .line 34
    iget p2, p0, Ld2/b$a;->f:I

    .line 35
    .line 36
    invoke-virtual {p1, p2}, Lc2/e;->R(I)V

    .line 37
    .line 38
    .line 39
    iget-boolean p2, p0, Ld2/b$a;->h:Z

    .line 40
    .line 41
    iput-boolean p2, p1, Lc2/e;->F:Z

    .line 42
    .line 43
    iget p0, p0, Ld2/b$a;->g:I

    .line 44
    .line 45
    invoke-virtual {p1, p0}, Lc2/e;->N(I)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final c()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget v1, p0, Lc2/j;->w0:I

    .line 3
    .line 4
    if-ge v0, v1, :cond_1

    .line 5
    .line 6
    iget-object v1, p0, Lc2/j;->v0:[Lc2/e;

    .line 7
    .line 8
    aget-object v1, v1, v0

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    iput-boolean v2, v1, Lc2/e;->H:Z

    .line 14
    .line 15
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    return-void
.end method
