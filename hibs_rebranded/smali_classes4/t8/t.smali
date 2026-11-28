.class public Lt8/t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le8/d;


# instance fields
.field public a:I

.field public b:Lf8/c;

.field public c:Lf8/c;

.field public d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lt8/k;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Ld8/d;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Le8/a;->d:Le8/a;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ld8/d;->a(Le8/a;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lt8/t;->b:Lf8/c;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Ld8/d;->u(Le8/d;)Le8/d;

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lt8/t;->c:Lf8/c;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Ld8/d;->u(Le8/d;)Le8/d;

    .line 18
    .line 19
    .line 20
    :cond_1
    new-instance p1, Ljava/util/ArrayList;

    .line 21
    .line 22
    iget v0, p0, Lt8/t;->a:I

    .line 23
    .line 24
    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, Lt8/t;->d:Ljava/util/List;

    .line 28
    .line 29
    const/4 p1, 0x0

    .line 30
    :goto_0
    iget v0, p0, Lt8/t;->a:I

    .line 31
    .line 32
    if-ge p1, v0, :cond_2

    .line 33
    .line 34
    new-instance v0, Lt8/k;

    .line 35
    .line 36
    invoke-direct {v0}, Lt8/k;-><init>()V

    .line 37
    .line 38
    .line 39
    iget-object v1, p0, Lt8/t;->b:Lf8/c;

    .line 40
    .line 41
    invoke-virtual {v1}, Lf8/a;->h()[Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    check-cast v1, [Ljava/lang/Integer;

    .line 46
    .line 47
    aget-object v1, v1, p1

    .line 48
    .line 49
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    invoke-virtual {v0, v1}, Lt8/k;->j(I)V

    .line 54
    .line 55
    .line 56
    iget-object v1, p0, Lt8/t;->c:Lf8/c;

    .line 57
    .line 58
    invoke-virtual {v1}, Lf8/a;->h()[Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, [Ljava/lang/Integer;

    .line 63
    .line 64
    aget-object v1, v1, p1

    .line 65
    .line 66
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    invoke-virtual {v0, v1}, Lt8/k;->i(I)V

    .line 71
    .line 72
    .line 73
    iget-object v1, p0, Lt8/t;->d:Ljava/util/List;

    .line 74
    .line 75
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    add-int/lit8 p1, p1, 0x1

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_2
    return-void
.end method

.method public c(Ld8/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public e(Ld8/d;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ld8/d;->k()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lt8/t;->a:I

    .line 6
    .line 7
    invoke-virtual {p1}, Ld8/d;->t()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    new-instance v0, Lf8/c;

    .line 15
    .line 16
    iget v2, p0, Lt8/t;->a:I

    .line 17
    .line 18
    new-array v2, v2, [Ljava/lang/Integer;

    .line 19
    .line 20
    invoke-direct {v0, v2}, Lf8/c;-><init>([Ljava/lang/Integer;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lt8/t;->b:Lf8/c;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iput-object v1, p0, Lt8/t;->b:Lf8/c;

    .line 27
    .line 28
    :goto_0
    invoke-virtual {p1}, Ld8/d;->t()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    new-instance p1, Lf8/c;

    .line 35
    .line 36
    iget v0, p0, Lt8/t;->a:I

    .line 37
    .line 38
    new-array v0, v0, [Ljava/lang/Integer;

    .line 39
    .line 40
    invoke-direct {p1, v0}, Lf8/c;-><init>([Ljava/lang/Integer;)V

    .line 41
    .line 42
    .line 43
    iput-object p1, p0, Lt8/t;->c:Lf8/c;

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    iput-object v1, p0, Lt8/t;->c:Lf8/c;

    .line 47
    .line 48
    :goto_1
    return-void
.end method

.method public g()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lt8/k;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lt8/t;->d:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method
