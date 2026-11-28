.class final Lh1/e;
.super Lo1/Y;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lo1/Y<",
        "Lh1/g;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "Lh1/e;",
        "Lo1/Y;",
        "Lh1/g;",
        "ui"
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
.field public final a:Lh1/a;

.field public final b:Lh1/b;


# direct methods
.method public constructor <init>(Lh1/a;Lh1/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lo1/Y;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lh1/e;->a:Lh1/a;

    .line 5
    .line 6
    iput-object p2, p0, Lh1/e;->b:Lh1/b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()LO0/i$c;
    .locals 2

    .line 1
    new-instance v0, Lh1/g;

    .line 2
    .line 3
    iget-object v1, p0, Lh1/e;->a:Lh1/a;

    .line 4
    .line 5
    iget-object p0, p0, Lh1/e;->b:Lh1/b;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0}, Lh1/g;-><init>(Lh1/a;Lh1/b;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public final c(LO0/i$c;)V
    .locals 3

    .line 1
    check-cast p1, Lh1/g;

    .line 2
    .line 3
    iget-object v0, p0, Lh1/e;->a:Lh1/a;

    .line 4
    .line 5
    iput-object v0, p1, Lh1/g;->L:Lh1/a;

    .line 6
    .line 7
    iget-object v0, p1, Lh1/g;->M:Lh1/b;

    .line 8
    .line 9
    iget-object v1, v0, Lh1/b;->a:Lh1/g;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-ne v1, p1, :cond_0

    .line 13
    .line 14
    iput-object v2, v0, Lh1/b;->a:Lh1/g;

    .line 15
    .line 16
    :cond_0
    iget-object p0, p0, Lh1/e;->b:Lh1/b;

    .line 17
    .line 18
    if-nez p0, :cond_1

    .line 19
    .line 20
    new-instance p0, Lh1/b;

    .line 21
    .line 22
    invoke-direct {p0}, Lh1/b;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object p0, p1, Lh1/g;->M:Lh1/b;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_2

    .line 33
    .line 34
    iput-object p0, p1, Lh1/g;->M:Lh1/b;

    .line 35
    .line 36
    :cond_2
    :goto_0
    iget-boolean p0, p1, LO0/i$c;->H:Z

    .line 37
    .line 38
    if-eqz p0, :cond_3

    .line 39
    .line 40
    iget-object p0, p1, Lh1/g;->M:Lh1/b;

    .line 41
    .line 42
    iput-object p1, p0, Lh1/b;->a:Lh1/g;

    .line 43
    .line 44
    iput-object v2, p0, Lh1/b;->b:Lh1/g;

    .line 45
    .line 46
    iput-object v2, p1, Lh1/g;->Q:Lh1/g;

    .line 47
    .line 48
    new-instance v0, LR1/r;

    .line 49
    .line 50
    const/4 v1, 0x1

    .line 51
    invoke-direct {v0, p1, v1}, LR1/r;-><init>(Ljava/lang/Object;I)V

    .line 52
    .line 53
    .line 54
    iput-object v0, p0, Lh1/b;->c:Lkotlin/jvm/internal/n;

    .line 55
    .line 56
    iget-object p0, p1, Lh1/g;->M:Lh1/b;

    .line 57
    .line 58
    invoke-virtual {p1}, LO0/i$c;->f2()LNj/G;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    iput-object p1, p0, Lh1/b;->d:LNj/G;

    .line 63
    .line 64
    :cond_3
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    instance-of v0, p1, Lh1/e;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, Lh1/e;

    .line 8
    .line 9
    iget-object v0, p1, Lh1/e;->a:Lh1/a;

    .line 10
    .line 11
    iget-object v2, p0, Lh1/e;->a:Lh1/a;

    .line 12
    .line 13
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    return v1

    .line 20
    :cond_1
    iget-object p1, p1, Lh1/e;->b:Lh1/b;

    .line 21
    .line 22
    iget-object p0, p0, Lh1/e;->b:Lh1/b;

    .line 23
    .line 24
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    if-nez p0, :cond_2

    .line 29
    .line 30
    return v1

    .line 31
    :cond_2
    const/4 p0, 0x1

    .line 32
    return p0
.end method

.method public final hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lh1/e;->a:Lh1/a;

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
    iget-object p0, p0, Lh1/e;->b:Lh1/b;

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    :goto_0
    add-int/2addr v0, p0

    .line 20
    return v0
.end method
