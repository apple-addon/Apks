.class final Lx0/W;
.super Lo1/Y;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lo1/Y<",
        "Lx0/X<",
        "TT;>;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0002\u0018\u0000*\u0004\u0008\u0000\u0010\u00012\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u00030\u0002\u00a8\u0006\u0004"
    }
    d2 = {
        "Lx0/W;",
        "T",
        "Lo1/Y;",
        "Lx0/X;",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final a:Lx0/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lx0/v<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "LO1/l;",
            "LO1/a;",
            "Lkotlin/Pair<",
            "Lx0/V<",
            "TT;>;TT;>;>;"
        }
    .end annotation
.end field

.field public final c:LO/D0;


# direct methods
.method public constructor <init>(Lx0/v;Loi/p;LO/D0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lx0/v<",
            "TT;>;",
            "Loi/p<",
            "-",
            "LO1/l;",
            "-",
            "LO1/a;",
            "+",
            "Lkotlin/Pair<",
            "+",
            "Lx0/V<",
            "TT;>;+TT;>;>;",
            "LO/D0;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lo1/Y;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx0/W;->a:Lx0/v;

    .line 5
    .line 6
    iput-object p2, p0, Lx0/W;->b:Loi/p;

    .line 7
    .line 8
    iput-object p3, p0, Lx0/W;->c:LO/D0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()LO0/i$c;
    .locals 2

    .line 1
    new-instance v0, Lx0/X;

    .line 2
    .line 3
    invoke-direct {v0}, LO0/i$c;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lx0/W;->a:Lx0/v;

    .line 7
    .line 8
    iput-object v1, v0, Lx0/X;->L:Lx0/v;

    .line 9
    .line 10
    iget-object v1, p0, Lx0/W;->b:Loi/p;

    .line 11
    .line 12
    iput-object v1, v0, Lx0/X;->M:Loi/p;

    .line 13
    .line 14
    iget-object p0, p0, Lx0/W;->c:LO/D0;

    .line 15
    .line 16
    iput-object p0, v0, Lx0/X;->Q:LO/D0;

    .line 17
    .line 18
    return-object v0
.end method

.method public final c(LO0/i$c;)V
    .locals 1

    .line 1
    check-cast p1, Lx0/X;

    .line 2
    .line 3
    iget-object v0, p0, Lx0/W;->a:Lx0/v;

    .line 4
    .line 5
    iput-object v0, p1, Lx0/X;->L:Lx0/v;

    .line 6
    .line 7
    iget-object v0, p0, Lx0/W;->b:Loi/p;

    .line 8
    .line 9
    iput-object v0, p1, Lx0/X;->M:Loi/p;

    .line 10
    .line 11
    iget-object p0, p0, Lx0/W;->c:LO/D0;

    .line 12
    .line 13
    iput-object p0, p1, Lx0/X;->Q:LO/D0;

    .line 14
    .line 15
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lx0/W;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lx0/W;

    .line 12
    .line 13
    iget-object v1, p1, Lx0/W;->a:Lx0/v;

    .line 14
    .line 15
    iget-object v3, p0, Lx0/W;->a:Lx0/v;

    .line 16
    .line 17
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v1, p0, Lx0/W;->b:Loi/p;

    .line 25
    .line 26
    iget-object v3, p1, Lx0/W;->b:Loi/p;

    .line 27
    .line 28
    if-eq v1, v3, :cond_3

    .line 29
    .line 30
    return v2

    .line 31
    :cond_3
    iget-object p0, p0, Lx0/W;->c:LO/D0;

    .line 32
    .line 33
    iget-object p1, p1, Lx0/W;->c:LO/D0;

    .line 34
    .line 35
    if-eq p0, p1, :cond_4

    .line 36
    .line 37
    return v2

    .line 38
    :cond_4
    return v0
.end method

.method public final hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, Lx0/W;->a:Lx0/v;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object v1, p0, Lx0/W;->b:Loi/p;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/2addr v1, v0

    .line 16
    mul-int/lit8 v1, v1, 0x1f

    .line 17
    .line 18
    iget-object p0, p0, Lx0/W;->c:LO/D0;

    .line 19
    .line 20
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    add-int/2addr p0, v1

    .line 25
    return p0
.end method
