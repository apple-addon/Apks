.class final Lh0/l;
.super Lo1/Y;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lo1/Y<",
        "Lh0/o;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "Lh0/l;",
        "Lo1/Y;",
        "Lh0/o;",
        "foundation"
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
.field public final a:Lh0/q;

.field public final b:Lp0/i0;

.field public final c:Lp0/j0;

.field public final d:Lbb/a;


# direct methods
.method public constructor <init>(Lh0/q;Lp0/i0;Lp0/j0;Lbb/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lo1/Y;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lh0/l;->a:Lh0/q;

    .line 5
    .line 6
    iput-object p2, p0, Lh0/l;->b:Lp0/i0;

    .line 7
    .line 8
    iput-object p3, p0, Lh0/l;->c:Lp0/j0;

    .line 9
    .line 10
    iput-object p4, p0, Lh0/l;->d:Lbb/a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a()LO0/i$c;
    .locals 4

    .line 1
    new-instance v0, Lh0/o;

    .line 2
    .line 3
    iget-object v1, p0, Lh0/l;->c:Lp0/j0;

    .line 4
    .line 5
    iget-object v2, p0, Lh0/l;->d:Lbb/a;

    .line 6
    .line 7
    iget-object v3, p0, Lh0/l;->a:Lh0/q;

    .line 8
    .line 9
    iget-object p0, p0, Lh0/l;->b:Lp0/i0;

    .line 10
    .line 11
    invoke-direct {v0, v3, p0, v1, v2}, Lh0/o;-><init>(Lh0/q;Loi/l;Loi/l;Loi/l;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public final c(LO0/i$c;)V
    .locals 2

    .line 1
    check-cast p1, Lh0/o;

    .line 2
    .line 3
    iget-object v0, p1, Lh0/o;->Q:Lh0/q;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    iput-object v1, v0, Lh0/q;->a:Lh0/o;

    .line 7
    .line 8
    iget-object v0, p0, Lh0/l;->a:Lh0/q;

    .line 9
    .line 10
    iput-object v0, p1, Lh0/o;->Q:Lh0/q;

    .line 11
    .line 12
    iput-object p1, v0, Lh0/q;->a:Lh0/o;

    .line 13
    .line 14
    iget-boolean v1, p1, LO0/i$c;->H:Z

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    sget-object v1, Lh0/p;->Attached:Lh0/p;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    sget-object v1, Lh0/p;->Detached:Lh0/p;

    .line 22
    .line 23
    :goto_0
    iput-object v1, v0, Lh0/q;->b:Lh0/p;

    .line 24
    .line 25
    iget-object v0, p0, Lh0/l;->b:Lp0/i0;

    .line 26
    .line 27
    iput-object v0, p1, Lh0/o;->T:Lgi/i;

    .line 28
    .line 29
    iget-object v0, p0, Lh0/l;->c:Lp0/j0;

    .line 30
    .line 31
    iput-object v0, p1, Lh0/o;->U:Lgi/i;

    .line 32
    .line 33
    iget-object p0, p0, Lh0/l;->d:Lbb/a;

    .line 34
    .line 35
    iput-object p0, p1, Lh0/o;->V:Loi/l;

    .line 36
    .line 37
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    instance-of v0, p1, Lh0/l;

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_1
    check-cast p1, Lh0/l;

    .line 10
    .line 11
    iget-object v0, p1, Lh0/l;->a:Lh0/q;

    .line 12
    .line 13
    iget-object v1, p0, Lh0/l;->a:Lh0/q;

    .line 14
    .line 15
    if-eq v1, v0, :cond_2

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_2
    iget-object v0, p0, Lh0/l;->b:Lp0/i0;

    .line 19
    .line 20
    iget-object v1, p1, Lh0/l;->b:Lp0/i0;

    .line 21
    .line 22
    if-eq v0, v1, :cond_3

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_3
    iget-object v0, p0, Lh0/l;->c:Lp0/j0;

    .line 26
    .line 27
    iget-object v1, p1, Lh0/l;->c:Lp0/j0;

    .line 28
    .line 29
    if-eq v0, v1, :cond_4

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_4
    iget-object p0, p0, Lh0/l;->d:Lbb/a;

    .line 33
    .line 34
    iget-object p1, p1, Lh0/l;->d:Lbb/a;

    .line 35
    .line 36
    if-eq p0, p1, :cond_5

    .line 37
    .line 38
    :goto_0
    const/4 p0, 0x0

    .line 39
    return p0

    .line 40
    :cond_5
    :goto_1
    const/4 p0, 0x1

    .line 41
    return p0
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lh0/l;->a:Lh0/q;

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
    const/4 v1, 0x0

    .line 10
    iget-object v2, p0, Lh0/l;->b:Lp0/i0;

    .line 11
    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v2, v1

    .line 20
    :goto_0
    add-int/2addr v0, v2

    .line 21
    mul-int/lit8 v0, v0, 0x1f

    .line 22
    .line 23
    iget-object v2, p0, Lh0/l;->c:Lp0/j0;

    .line 24
    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    :cond_1
    add-int/2addr v0, v1

    .line 32
    mul-int/lit8 v0, v0, 0x1f

    .line 33
    .line 34
    iget-object p0, p0, Lh0/l;->d:Lbb/a;

    .line 35
    .line 36
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    add-int/2addr p0, v0

    .line 41
    return p0
.end method
