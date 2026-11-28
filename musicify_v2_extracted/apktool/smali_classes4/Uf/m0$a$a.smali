.class public final LUf/m0$a$a;
.super LUf/E;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LUf/m0$a;->A()LUf/E;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LUf/E<",
        "Ljava/util/Map$Entry<",
        "TK;TV;>;>;"
    }
.end annotation


# instance fields
.field public final synthetic c:LUf/m0$a;


# direct methods
.method public constructor <init>(LUf/m0$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LUf/m0$a$a;->c:LUf/m0$a;

    .line 2
    .line 3
    invoke-direct {p0}, LUf/E;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final get(I)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object p0, p0, LUf/m0$a$a;->c:LUf/m0$a;

    .line 2
    .line 3
    iget v0, p0, LUf/m0$a;->g:I

    .line 4
    .line 5
    invoke-static {p1, v0}, LF3/m;->s(II)V

    .line 6
    .line 7
    .line 8
    mul-int/lit8 p1, p1, 0x2

    .line 9
    .line 10
    iget v0, p0, LUf/m0$a;->f:I

    .line 11
    .line 12
    add-int v1, p1, v0

    .line 13
    .line 14
    iget-object p0, p0, LUf/m0$a;->e:[Ljava/lang/Object;

    .line 15
    .line 16
    aget-object v1, p0, v1

    .line 17
    .line 18
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    xor-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    add-int/2addr p1, v0

    .line 24
    aget-object p0, p0, p1

    .line 25
    .line 26
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    new-instance p1, Ljava/util/AbstractMap$SimpleImmutableEntry;

    .line 30
    .line 31
    invoke-direct {p1, v1, p0}, Ljava/util/AbstractMap$SimpleImmutableEntry;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method public final q()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final size()I
    .locals 0

    .line 1
    iget-object p0, p0, LUf/m0$a$a;->c:LUf/m0$a;

    .line 2
    .line 3
    iget p0, p0, LUf/m0$a;->g:I

    .line 4
    .line 5
    return p0
.end method
