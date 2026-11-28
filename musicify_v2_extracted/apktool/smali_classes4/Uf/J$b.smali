.class public final LUf/J$b;
.super LUf/C$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LUf/J;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "LUf/C$b<",
        "TE;>;"
    }
.end annotation


# instance fields
.field public a:LUf/i0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/i0<",
            "TE;>;"
        }
    .end annotation
.end field

.field public b:Z


# virtual methods
.method public final a(Ljava/lang/Object;)LUf/C$b;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0, p1}, LUf/J$b;->c(ILjava/lang/Object;)V

    .line 3
    .line 4
    .line 5
    return-object p0
.end method

.method public final c(ILjava/lang/Object;)V
    .locals 6

    .line 1
    iget-object v0, p0, LUf/J$b;->a:LUf/i0;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-boolean v0, p0, LUf/J$b;->b:Z

    .line 10
    .line 11
    if-eqz v0, :cond_4

    .line 12
    .line 13
    new-instance v0, LUf/i0;

    .line 14
    .line 15
    iget-object v1, p0, LUf/J$b;->a:LUf/i0;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    iget v2, v1, LUf/i0;->c:I

    .line 21
    .line 22
    invoke-virtual {v0, v2}, LUf/i0;->e(I)V

    .line 23
    .line 24
    .line 25
    iget v2, v1, LUf/i0;->c:I

    .line 26
    .line 27
    const/4 v3, -0x1

    .line 28
    if-nez v2, :cond_2

    .line 29
    .line 30
    :cond_1
    move v2, v3

    .line 31
    goto :goto_0

    .line 32
    :cond_2
    const/4 v2, 0x0

    .line 33
    :goto_0
    if-eq v2, v3, :cond_3

    .line 34
    .line 35
    iget v4, v1, LUf/i0;->c:I

    .line 36
    .line 37
    invoke-static {v2, v4}, LF3/m;->s(II)V

    .line 38
    .line 39
    .line 40
    iget-object v4, v1, LUf/i0;->a:[Ljava/lang/Object;

    .line 41
    .line 42
    aget-object v4, v4, v2

    .line 43
    .line 44
    invoke-virtual {v1, v2}, LUf/i0;->c(I)I

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    invoke-virtual {v0, v5, v4}, LUf/i0;->f(ILjava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    add-int/lit8 v2, v2, 0x1

    .line 52
    .line 53
    iget v4, v1, LUf/i0;->c:I

    .line 54
    .line 55
    if-ge v2, v4, :cond_1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_3
    iput-object v0, p0, LUf/J$b;->a:LUf/i0;

    .line 59
    .line 60
    :cond_4
    const/4 v0, 0x0

    .line 61
    iput-boolean v0, p0, LUf/J$b;->b:Z

    .line 62
    .line 63
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    iget-object p0, p0, LUf/J$b;->a:LUf/i0;

    .line 67
    .line 68
    invoke-virtual {p0, p2}, LUf/i0;->b(Ljava/lang/Object;)I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    add-int/2addr v0, p1

    .line 73
    invoke-virtual {p0, v0, p2}, LUf/i0;->f(ILjava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    return-void
.end method
