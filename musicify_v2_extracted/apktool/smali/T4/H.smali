.class public final LT4/H;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ld5/b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ld5/b;"
    }
.end annotation


# instance fields
.field public final a:LT4/g0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LT4/g0<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:Ld5/b;

.field public c:I

.field public d:I

.field public e:I

.field public f:I

.field public g:I


# direct methods
.method public constructor <init>(LT4/g0;LT4/g0;Ld5/b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT4/g0<",
            "TT;>;",
            "LT4/g0<",
            "TT;>;",
            "Ld5/b;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "oldList"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "newList"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, LT4/H;->a:LT4/g0;

    .line 15
    .line 16
    iput-object p3, p0, LT4/H;->b:Ld5/b;

    .line 17
    .line 18
    invoke-interface {p1}, LT4/g0;->f()I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    iput p2, p0, LT4/H;->c:I

    .line 23
    .line 24
    invoke-interface {p1}, LT4/g0;->n()I

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    iput p2, p0, LT4/H;->d:I

    .line 29
    .line 30
    invoke-interface {p1}, LT4/g0;->d()I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    iput p1, p0, LT4/H;->e:I

    .line 35
    .line 36
    const/4 p1, 0x1

    .line 37
    iput p1, p0, LT4/H;->f:I

    .line 38
    .line 39
    iput p1, p0, LT4/H;->g:I

    .line 40
    .line 41
    return-void
.end method


# virtual methods
.method public final a(II)V
    .locals 4

    .line 1
    iget v0, p0, LT4/H;->e:I

    .line 2
    .line 3
    iget-object v1, p0, LT4/H;->b:Ld5/b;

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    const/4 v3, 0x2

    .line 7
    if-ge p1, v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget v0, p0, LT4/H;->g:I

    .line 11
    .line 12
    if-ne v0, v3, :cond_4

    .line 13
    .line 14
    :goto_0
    if-lez p1, :cond_1

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    iget v0, p0, LT4/H;->f:I

    .line 18
    .line 19
    if-ne v0, v3, :cond_2

    .line 20
    .line 21
    :goto_1
    iget v0, p0, LT4/H;->c:I

    .line 22
    .line 23
    add-int/2addr p1, v0

    .line 24
    invoke-interface {v1, p1, p2}, Ld5/b;->a(II)V

    .line 25
    .line 26
    .line 27
    goto :goto_2

    .line 28
    :cond_2
    iget p1, p0, LT4/H;->c:I

    .line 29
    .line 30
    invoke-static {p2, p1}, Ljava/lang/Math;->min(II)I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-lez p1, :cond_3

    .line 35
    .line 36
    iput v2, p0, LT4/H;->f:I

    .line 37
    .line 38
    rsub-int/lit8 v0, p1, 0x0

    .line 39
    .line 40
    iget v2, p0, LT4/H;->c:I

    .line 41
    .line 42
    add-int/2addr v0, v2

    .line 43
    sget-object v2, LT4/r;->PLACEHOLDER_TO_ITEM:LT4/r;

    .line 44
    .line 45
    invoke-interface {v1, v0, p1, v2}, Ld5/b;->d(IILjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iget v0, p0, LT4/H;->c:I

    .line 49
    .line 50
    sub-int/2addr v0, p1

    .line 51
    iput v0, p0, LT4/H;->c:I

    .line 52
    .line 53
    :cond_3
    sub-int p1, p2, p1

    .line 54
    .line 55
    if-lez p1, :cond_6

    .line 56
    .line 57
    iget v0, p0, LT4/H;->c:I

    .line 58
    .line 59
    invoke-interface {v1, v0, p1}, Ld5/b;->a(II)V

    .line 60
    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_4
    iget v0, p0, LT4/H;->d:I

    .line 64
    .line 65
    invoke-static {p2, v0}, Ljava/lang/Math;->min(II)I

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-lez v0, :cond_5

    .line 70
    .line 71
    iput v2, p0, LT4/H;->g:I

    .line 72
    .line 73
    iget v2, p0, LT4/H;->c:I

    .line 74
    .line 75
    add-int/2addr v2, p1

    .line 76
    sget-object v3, LT4/r;->PLACEHOLDER_TO_ITEM:LT4/r;

    .line 77
    .line 78
    invoke-interface {v1, v2, v0, v3}, Ld5/b;->d(IILjava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    iget v2, p0, LT4/H;->d:I

    .line 82
    .line 83
    sub-int/2addr v2, v0

    .line 84
    iput v2, p0, LT4/H;->d:I

    .line 85
    .line 86
    :cond_5
    sub-int v2, p2, v0

    .line 87
    .line 88
    if-lez v2, :cond_6

    .line 89
    .line 90
    add-int/2addr p1, v0

    .line 91
    iget v0, p0, LT4/H;->c:I

    .line 92
    .line 93
    add-int/2addr p1, v0

    .line 94
    invoke-interface {v1, p1, v2}, Ld5/b;->a(II)V

    .line 95
    .line 96
    .line 97
    :cond_6
    :goto_2
    iget p1, p0, LT4/H;->e:I

    .line 98
    .line 99
    add-int/2addr p1, p2

    .line 100
    iput p1, p0, LT4/H;->e:I

    .line 101
    .line 102
    return-void
.end method

.method public final b(II)V
    .locals 7

    .line 1
    add-int v0, p1, p2

    .line 2
    .line 3
    iget v1, p0, LT4/H;->e:I

    .line 4
    .line 5
    iget-object v2, p0, LT4/H;->b:Ld5/b;

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    iget-object v4, p0, LT4/H;->a:LT4/g0;

    .line 9
    .line 10
    const/4 v5, 0x3

    .line 11
    const/4 v6, 0x0

    .line 12
    if-ge v0, v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget v0, p0, LT4/H;->g:I

    .line 16
    .line 17
    if-ne v0, v5, :cond_5

    .line 18
    .line 19
    :goto_0
    if-lez p1, :cond_1

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_1
    iget v0, p0, LT4/H;->f:I

    .line 23
    .line 24
    if-ne v0, v5, :cond_2

    .line 25
    .line 26
    :goto_1
    iget v0, p0, LT4/H;->c:I

    .line 27
    .line 28
    add-int/2addr p1, v0

    .line 29
    invoke-interface {v2, p1, p2}, Ld5/b;->b(II)V

    .line 30
    .line 31
    .line 32
    goto :goto_4

    .line 33
    :cond_2
    invoke-interface {v4}, LT4/g0;->f()I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    iget v0, p0, LT4/H;->c:I

    .line 38
    .line 39
    sub-int/2addr p1, v0

    .line 40
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-gez p1, :cond_3

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_3
    move v6, p1

    .line 48
    :goto_2
    sub-int p1, p2, v6

    .line 49
    .line 50
    if-lez p1, :cond_4

    .line 51
    .line 52
    iget v0, p0, LT4/H;->c:I

    .line 53
    .line 54
    invoke-interface {v2, v0, p1}, Ld5/b;->b(II)V

    .line 55
    .line 56
    .line 57
    :cond_4
    if-lez v6, :cond_8

    .line 58
    .line 59
    iput v3, p0, LT4/H;->f:I

    .line 60
    .line 61
    iget p1, p0, LT4/H;->c:I

    .line 62
    .line 63
    sget-object v0, LT4/r;->ITEM_TO_PLACEHOLDER:LT4/r;

    .line 64
    .line 65
    invoke-interface {v2, p1, v6, v0}, Ld5/b;->d(IILjava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    iget p1, p0, LT4/H;->c:I

    .line 69
    .line 70
    add-int/2addr p1, v6

    .line 71
    iput p1, p0, LT4/H;->c:I

    .line 72
    .line 73
    goto :goto_4

    .line 74
    :cond_5
    invoke-interface {v4}, LT4/g0;->n()I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    iget v1, p0, LT4/H;->d:I

    .line 79
    .line 80
    sub-int/2addr v0, v1

    .line 81
    invoke-static {v0, p2}, Ljava/lang/Math;->min(II)I

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-gez v0, :cond_6

    .line 86
    .line 87
    goto :goto_3

    .line 88
    :cond_6
    move v6, v0

    .line 89
    :goto_3
    sub-int v0, p2, v6

    .line 90
    .line 91
    if-lez v6, :cond_7

    .line 92
    .line 93
    iput v3, p0, LT4/H;->g:I

    .line 94
    .line 95
    iget v1, p0, LT4/H;->c:I

    .line 96
    .line 97
    add-int/2addr v1, p1

    .line 98
    sget-object v3, LT4/r;->ITEM_TO_PLACEHOLDER:LT4/r;

    .line 99
    .line 100
    invoke-interface {v2, v1, v6, v3}, Ld5/b;->d(IILjava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    iget v1, p0, LT4/H;->d:I

    .line 104
    .line 105
    add-int/2addr v1, v6

    .line 106
    iput v1, p0, LT4/H;->d:I

    .line 107
    .line 108
    :cond_7
    if-lez v0, :cond_8

    .line 109
    .line 110
    add-int/2addr p1, v6

    .line 111
    iget v1, p0, LT4/H;->c:I

    .line 112
    .line 113
    add-int/2addr p1, v1

    .line 114
    invoke-interface {v2, p1, v0}, Ld5/b;->b(II)V

    .line 115
    .line 116
    .line 117
    :cond_8
    :goto_4
    iget p1, p0, LT4/H;->e:I

    .line 118
    .line 119
    sub-int/2addr p1, p2

    .line 120
    iput p1, p0, LT4/H;->e:I

    .line 121
    .line 122
    return-void
.end method

.method public final d(IILjava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, LT4/H;->c:I

    .line 2
    .line 3
    add-int/2addr p1, v0

    .line 4
    iget-object p0, p0, LT4/H;->b:Ld5/b;

    .line 5
    .line 6
    invoke-interface {p0, p1, p2, p3}, Ld5/b;->d(IILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final e(II)V
    .locals 1

    .line 1
    iget v0, p0, LT4/H;->c:I

    .line 2
    .line 3
    add-int/2addr p1, v0

    .line 4
    add-int/2addr p2, v0

    .line 5
    iget-object p0, p0, LT4/H;->b:Ld5/b;

    .line 6
    .line 7
    invoke-interface {p0, p1, p2}, Ld5/b;->e(II)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
