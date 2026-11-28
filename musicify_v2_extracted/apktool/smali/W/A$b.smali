.class public final LW/A$b;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LW/A;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public L:LW/A;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LW/A<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, LW/A$b;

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
    check-cast p1, LW/A$b;

    .line 12
    .line 13
    iget-object p0, p0, LW/A$b;->L:LW/A;

    .line 14
    .line 15
    iget-object p1, p1, LW/A$b;->L:LW/A;

    .line 16
    .line 17
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-nez p0, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    return v0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, LW/A$b;->L:LW/A;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final i(Lo1/H;)V
    .locals 13

    .line 1
    iget-object p0, p0, LW/A$b;->L:LW/A;

    .line 2
    .line 3
    iget-object p0, p0, LW/A;->i:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    if-ge v1, v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    check-cast v2, LW/s;

    .line 17
    .line 18
    iget-object v3, v2, LW/s;->n:LY0/e;

    .line 19
    .line 20
    if-nez v3, :cond_0

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    iget-wide v4, v2, LW/s;->m:J

    .line 24
    .line 25
    const/16 v2, 0x20

    .line 26
    .line 27
    shr-long v6, v4, v2

    .line 28
    .line 29
    long-to-int v6, v6

    .line 30
    int-to-float v6, v6

    .line 31
    const-wide v7, 0xffffffffL

    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    and-long/2addr v4, v7

    .line 37
    long-to-int v4, v4

    .line 38
    int-to-float v4, v4

    .line 39
    iget-wide v9, v3, LY0/e;->t:J

    .line 40
    .line 41
    shr-long v11, v9, v2

    .line 42
    .line 43
    long-to-int v2, v11

    .line 44
    int-to-float v2, v2

    .line 45
    sub-float/2addr v6, v2

    .line 46
    and-long/2addr v7, v9

    .line 47
    long-to-int v2, v7

    .line 48
    int-to-float v2, v2

    .line 49
    sub-float/2addr v4, v2

    .line 50
    iget-object v2, p1, Lo1/H;->a:LX0/a;

    .line 51
    .line 52
    iget-object v5, v2, LX0/a;->b:LX0/a$b;

    .line 53
    .line 54
    iget-object v5, v5, LX0/a$b;->a:LX0/b;

    .line 55
    .line 56
    invoke-virtual {v5, v6, v4}, LX0/b;->a(FF)V

    .line 57
    .line 58
    .line 59
    :try_start_0
    invoke-static {p1, v3}, LY0/g;->a(LX0/e;LY0/e;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 60
    .line 61
    .line 62
    iget-object v2, v2, LX0/a;->b:LX0/a$b;

    .line 63
    .line 64
    iget-object v2, v2, LX0/a$b;->a:LX0/b;

    .line 65
    .line 66
    neg-float v3, v6

    .line 67
    neg-float v4, v4

    .line 68
    invoke-virtual {v2, v3, v4}, LX0/b;->a(FF)V

    .line 69
    .line 70
    .line 71
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :catchall_0
    move-exception p0

    .line 75
    iget-object p1, v2, LX0/a;->b:LX0/a$b;

    .line 76
    .line 77
    iget-object p1, p1, LX0/a$b;->a:LX0/b;

    .line 78
    .line 79
    neg-float v0, v6

    .line 80
    neg-float v1, v4

    .line 81
    invoke-virtual {p1, v0, v1}, LX0/b;->a(FF)V

    .line 82
    .line 83
    .line 84
    throw p0

    .line 85
    :cond_1
    invoke-virtual {p1}, Lo1/H;->Z1()V

    .line 86
    .line 87
    .line 88
    return-void
.end method

.method public final j2()V
    .locals 1

    .line 1
    iget-object v0, p0, LW/A$b;->L:LW/A;

    .line 2
    .line 3
    iput-object p0, v0, LW/A;->j:LW/A$b;

    .line 4
    .line 5
    return-void
.end method

.method public final k2()V
    .locals 1

    .line 1
    iget-object p0, p0, LW/A$b;->L:LW/A;

    .line 2
    .line 3
    invoke-virtual {p0}, LW/A;->e()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, LW/A;->b:LW/N;

    .line 8
    .line 9
    const/4 v0, -0x1

    .line 10
    iput v0, p0, LW/A;->c:I

    .line 11
    .line 12
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "DisplayingDisappearingItemsNode(animator="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LW/A$b;->L:LW/A;

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const/16 p0, 0x29

    .line 14
    .line 15
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
