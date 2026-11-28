.class public final LUf/k0;
.super LUf/B;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "LUf/B<",
        "TK;TV;>;"
    }
.end annotation


# static fields
.field public static final j:LUf/k0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/k0<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final transient d:Ljava/lang/Object;

.field public final transient e:[Ljava/lang/Object;

.field public final transient f:I

.field public final transient g:I

.field public final transient h:LUf/k0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/k0<",
            "TV;TK;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LUf/k0;

    .line 2
    .line 3
    invoke-direct {v0}, LUf/k0;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LUf/k0;->j:LUf/k0;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, LUf/G;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LUf/k0;->d:Ljava/lang/Object;

    const/4 v0, 0x0

    .line 3
    new-array v1, v0, [Ljava/lang/Object;

    iput-object v1, p0, LUf/k0;->e:[Ljava/lang/Object;

    .line 4
    iput v0, p0, LUf/k0;->f:I

    .line 5
    iput v0, p0, LUf/k0;->g:I

    .line 6
    iput-object p0, p0, LUf/k0;->h:LUf/k0;

    return-void
.end method

.method public constructor <init>(I[Ljava/lang/Object;)V
    .locals 4

    .line 7
    invoke-direct {p0}, LUf/G;-><init>()V

    .line 8
    iput-object p2, p0, LUf/k0;->e:[Ljava/lang/Object;

    .line 9
    iput p1, p0, LUf/k0;->g:I

    const/4 v0, 0x0

    .line 10
    iput v0, p0, LUf/k0;->f:I

    const/4 v1, 0x2

    if-lt p1, v1, :cond_0

    .line 11
    invoke-static {p1}, LUf/L;->s(I)I

    move-result v2

    goto :goto_0

    :cond_0
    move v2, v0

    .line 12
    :goto_0
    invoke-static {p2, p1, v2, v0}, LUf/m0;->k([Ljava/lang/Object;III)Ljava/lang/Object;

    move-result-object v0

    .line 13
    instance-of v3, v0, [Ljava/lang/Object;

    if-nez v3, :cond_2

    .line 14
    iput-object v0, p0, LUf/k0;->d:Ljava/lang/Object;

    const/4 v0, 0x1

    .line 15
    invoke-static {p2, p1, v2, v0}, LUf/m0;->k([Ljava/lang/Object;III)Ljava/lang/Object;

    move-result-object v0

    .line 16
    instance-of v2, v0, [Ljava/lang/Object;

    if-nez v2, :cond_1

    .line 17
    new-instance v1, LUf/k0;

    invoke-direct {v1, v0, p2, p1, p0}, LUf/k0;-><init>(Ljava/lang/Object;[Ljava/lang/Object;ILUf/k0;)V

    iput-object v1, p0, LUf/k0;->h:LUf/k0;

    return-void

    .line 18
    :cond_1
    check-cast v0, [Ljava/lang/Object;

    .line 19
    aget-object p0, v0, v1

    check-cast p0, LUf/G$a$a;

    .line 20
    invoke-virtual {p0}, LUf/G$a$a;->a()Ljava/lang/IllegalArgumentException;

    move-result-object p0

    throw p0

    .line 21
    :cond_2
    check-cast v0, [Ljava/lang/Object;

    .line 22
    aget-object p0, v0, v1

    check-cast p0, LUf/G$a$a;

    .line 23
    invoke-virtual {p0}, LUf/G$a$a;->a()Ljava/lang/IllegalArgumentException;

    move-result-object p0

    throw p0
.end method

.method public constructor <init>(Ljava/lang/Object;[Ljava/lang/Object;ILUf/k0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "[",
            "Ljava/lang/Object;",
            "I",
            "LUf/k0<",
            "TV;TK;>;)V"
        }
    .end annotation

    .line 24
    invoke-direct {p0}, LUf/G;-><init>()V

    .line 25
    iput-object p1, p0, LUf/k0;->d:Ljava/lang/Object;

    .line 26
    iput-object p2, p0, LUf/k0;->e:[Ljava/lang/Object;

    const/4 p1, 0x1

    .line 27
    iput p1, p0, LUf/k0;->f:I

    .line 28
    iput p3, p0, LUf/k0;->g:I

    .line 29
    iput-object p4, p0, LUf/k0;->h:LUf/k0;

    return-void
.end method


# virtual methods
.method public final c()LUf/m0$a;
    .locals 4

    .line 1
    new-instance v0, LUf/m0$a;

    .line 2
    .line 3
    iget v1, p0, LUf/k0;->g:I

    .line 4
    .line 5
    iget-object v2, p0, LUf/k0;->e:[Ljava/lang/Object;

    .line 6
    .line 7
    iget v3, p0, LUf/k0;->f:I

    .line 8
    .line 9
    invoke-direct {v0, p0, v2, v3, v1}, LUf/m0$a;-><init>(LUf/G;[Ljava/lang/Object;II)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public final d()LUf/m0$b;
    .locals 4

    .line 1
    new-instance v0, LUf/m0$c;

    .line 2
    .line 3
    iget v1, p0, LUf/k0;->g:I

    .line 4
    .line 5
    iget-object v2, p0, LUf/k0;->e:[Ljava/lang/Object;

    .line 6
    .line 7
    iget v3, p0, LUf/k0;->f:I

    .line 8
    .line 9
    invoke-direct {v0, v2, v3, v1}, LUf/m0$c;-><init>([Ljava/lang/Object;II)V

    .line 10
    .line 11
    .line 12
    new-instance v1, LUf/m0$b;

    .line 13
    .line 14
    invoke-direct {v1, p0, v0}, LUf/m0$b;-><init>(LUf/G;LUf/m0$c;)V

    .line 15
    .line 16
    .line 17
    return-object v1
.end method

.method public final get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")TV;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LUf/k0;->d:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LUf/k0;->e:[Ljava/lang/Object;

    .line 4
    .line 5
    iget v2, p0, LUf/k0;->g:I

    .line 6
    .line 7
    iget p0, p0, LUf/k0;->f:I

    .line 8
    .line 9
    invoke-static {v0, v1, v2, p0, p1}, LUf/m0;->l(Ljava/lang/Object;[Ljava/lang/Object;IILjava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x0

    .line 16
    :cond_0
    return-object p0
.end method

.method public final j()LUf/k0;
    .locals 0

    .line 1
    iget-object p0, p0, LUf/k0;->h:LUf/k0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final size()I
    .locals 0

    .line 1
    iget p0, p0, LUf/k0;->g:I

    .line 2
    .line 3
    return p0
.end method
