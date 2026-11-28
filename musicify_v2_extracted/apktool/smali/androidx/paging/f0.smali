.class public final Landroidx/paging/f0;
.super Landroidx/paging/e0$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/paging/e0$a<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroidx/paging/e0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/e0<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:LNj/l;

.field public final synthetic c:Landroidx/paging/e0$b;


# direct methods
.method public constructor <init>(Landroidx/paging/e0;LNj/l;Landroidx/paging/e0$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/paging/f0;->a:Landroidx/paging/e0;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/paging/f0;->b:LNj/l;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/paging/f0;->c:Landroidx/paging/e0$b;

    .line 6
    .line 7
    invoke-direct {p0}, Landroidx/paging/e0$a;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(ILjava/util/List;)V
    .locals 7

    .line 1
    iget-object v0, p0, Landroidx/paging/f0;->a:Landroidx/paging/e0;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/paging/h;->d()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance v1, Landroidx/paging/h$a;

    .line 10
    .line 11
    sget-object v2, Lbi/x;->a:Lbi/x;

    .line 12
    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v6, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v4, 0x0

    .line 17
    invoke-direct/range {v1 .. v6}, Landroidx/paging/h$a;-><init>(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;II)V

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, Landroidx/paging/f0;->b:LNj/l;

    .line 21
    .line 22
    invoke-virtual {p0, v1}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    new-instance v1, Landroidx/paging/h$a;

    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    if-ne v0, p1, :cond_1

    .line 34
    .line 35
    move-object v4, v3

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    move-object v4, v0

    .line 42
    :goto_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    sub-int v6, p1, v0

    .line 47
    .line 48
    const/4 v5, 0x0

    .line 49
    move-object v2, p2

    .line 50
    invoke-direct/range {v1 .. v6}, Landroidx/paging/h$a;-><init>(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;II)V

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, Landroidx/paging/f0;->c:Landroidx/paging/e0$b;

    .line 54
    .line 55
    invoke-virtual {p0, p1, v1}, Landroidx/paging/f0;->c(Landroidx/paging/e0$b;Landroidx/paging/h$a;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final b(ILjava/util/List;)V
    .locals 8

    .line 1
    const-string v0, "data"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/paging/f0;->a:Landroidx/paging/e0;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroidx/paging/h;->d()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    new-instance v1, Landroidx/paging/h$a;

    .line 15
    .line 16
    sget-object v2, Lbi/x;->a:Lbi/x;

    .line 17
    .line 18
    const/4 v5, 0x0

    .line 19
    const/4 v6, 0x0

    .line 20
    const/4 v3, 0x0

    .line 21
    const/4 v4, 0x0

    .line 22
    invoke-direct/range {v1 .. v6}, Landroidx/paging/h$a;-><init>(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;II)V

    .line 23
    .line 24
    .line 25
    iget-object p0, p0, Landroidx/paging/f0;->b:LNj/l;

    .line 26
    .line 27
    invoke-virtual {p0, v1}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    new-instance v2, Landroidx/paging/h$a;

    .line 32
    .line 33
    if-nez p1, :cond_1

    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    :goto_0
    move-object v4, v0

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    goto :goto_0

    .line 43
    :goto_1
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    add-int/2addr v0, p1

    .line 48
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    const/high16 v7, -0x80000000

    .line 53
    .line 54
    move v6, p1

    .line 55
    move-object v3, p2

    .line 56
    invoke-direct/range {v2 .. v7}, Landroidx/paging/h$a;-><init>(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;II)V

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, Landroidx/paging/f0;->c:Landroidx/paging/e0$b;

    .line 60
    .line 61
    invoke-virtual {p0, p1, v2}, Landroidx/paging/f0;->c(Landroidx/paging/e0$b;Landroidx/paging/h$a;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public final c(Landroidx/paging/e0$b;Landroidx/paging/h$a;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/e0$b;",
            "Landroidx/paging/h$a<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-boolean v0, p1, Landroidx/paging/e0$b;->d:Z

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    iget v0, p2, Landroidx/paging/h$a;->d:I

    .line 6
    .line 7
    const/high16 v1, -0x80000000

    .line 8
    .line 9
    if-eq v0, v1, :cond_3

    .line 10
    .line 11
    iget v2, p2, Landroidx/paging/h$a;->e:I

    .line 12
    .line 13
    if-eq v2, v1, :cond_3

    .line 14
    .line 15
    iget p1, p1, Landroidx/paging/e0$b;->c:I

    .line 16
    .line 17
    if-lez v2, :cond_1

    .line 18
    .line 19
    iget-object v1, p2, Landroidx/paging/h$a;->a:Ljava/util/List;

    .line 20
    .line 21
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    rem-int/2addr v3, p1

    .line 26
    if-nez v3, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    add-int/2addr p0, v0

    .line 34
    add-int/2addr p0, v2

    .line 35
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 36
    .line 37
    new-instance v2, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    const-string v3, "PositionalDataSource requires initial load size to be a multiple of page size to support internal tiling. loadSize "

    .line 40
    .line 41
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v1, ", position "

    .line 52
    .line 53
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    const-string v0, ", totalCount "

    .line 60
    .line 61
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string p0, ", pageSize "

    .line 68
    .line 69
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-direct {p2, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    throw p2

    .line 83
    :cond_1
    :goto_0
    rem-int v1, v0, p1

    .line 84
    .line 85
    if-nez v1, :cond_2

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 89
    .line 90
    const-string p2, "Initial load must be pageSize aligned.Position = "

    .line 91
    .line 92
    const-string v1, ", pageSize = "

    .line 93
    .line 94
    invoke-static {v0, p1, p2, v1}, LJ3/r;->d(IILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    throw p0

    .line 102
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 103
    .line 104
    const-string p1, "Placeholders requested, but totalCount not provided. Please call the three-parameter onResult method, or disable placeholders in the PagedList.Config"

    .line 105
    .line 106
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    throw p0

    .line 110
    :cond_4
    :goto_1
    iget-object p0, p0, Landroidx/paging/f0;->b:LNj/l;

    .line 111
    .line 112
    invoke-virtual {p0, p2}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    return-void
.end method
