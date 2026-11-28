.class public LKj/f;
.super LE0/e;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        "T:",
        "Ljava/lang/Object;",
        ">",
        "LE0/e;"
    }
.end annotation


# instance fields
.field public final e:LKj/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LKj/e<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field public f:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TK;"
        }
    .end annotation
.end field

.field public g:Z

.field public h:I


# direct methods
.method public constructor <init>(LKj/e;[LE0/u;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LKj/e<",
            "TK;TV;>;[",
            "LE0/u;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "builder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, LKj/e;->c:LKj/s;

    .line 7
    .line 8
    invoke-direct {p0, v0, p2}, LE0/e;-><init>(LKj/s;[LE0/u;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LKj/f;->e:LKj/e;

    .line 12
    .line 13
    iget p1, p1, LKj/e;->e:I

    .line 14
    .line 15
    iput p1, p0, LKj/f;->h:I

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final f(ILKj/s;Ljava/lang/Object;I)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "LKj/s<",
            "**>;TK;I)V"
        }
    .end annotation

    .line 1
    mul-int/lit8 v0, p4, 0x5

    .line 2
    .line 3
    iget-object v1, p0, LE0/e;->d:[Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, [LE0/u;

    .line 6
    .line 7
    const/16 v2, 0x1e

    .line 8
    .line 9
    if-le v0, v2, :cond_1

    .line 10
    .line 11
    aget-object p1, v1, p4

    .line 12
    .line 13
    iget-object p2, p2, LKj/s;->d:[Ljava/lang/Object;

    .line 14
    .line 15
    array-length v0, p2

    .line 16
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    iput-object p2, p1, LE0/u;->b:[Ljava/lang/Object;

    .line 20
    .line 21
    iput v0, p1, LE0/u;->c:I

    .line 22
    .line 23
    const/4 p2, 0x0

    .line 24
    iput p2, p1, LE0/u;->d:I

    .line 25
    .line 26
    :goto_0
    aget-object p1, v1, p4

    .line 27
    .line 28
    iget-object p2, p1, LE0/u;->b:[Ljava/lang/Object;

    .line 29
    .line 30
    iget p1, p1, LE0/u;->d:I

    .line 31
    .line 32
    aget-object p1, p2, p1

    .line 33
    .line 34
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-nez p1, :cond_0

    .line 39
    .line 40
    aget-object p1, v1, p4

    .line 41
    .line 42
    iget p2, p1, LE0/u;->d:I

    .line 43
    .line 44
    add-int/lit8 p2, p2, 0x2

    .line 45
    .line 46
    iput p2, p1, LE0/u;->d:I

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    iput p4, p0, LE0/e;->b:I

    .line 50
    .line 51
    return-void

    .line 52
    :cond_1
    invoke-static {p1, v0}, Lcom/apple/android/music/library3/Q0;->A(II)I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    const/4 v2, 0x1

    .line 57
    shl-int v0, v2, v0

    .line 58
    .line 59
    invoke-virtual {p2, v0}, LKj/s;->i(I)Z

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    const-string v4, "buffer"

    .line 64
    .line 65
    if-eqz v3, :cond_2

    .line 66
    .line 67
    invoke-virtual {p2, v0}, LKj/s;->f(I)I

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    aget-object p3, v1, p4

    .line 72
    .line 73
    iget-object v0, p2, LKj/s;->d:[Ljava/lang/Object;

    .line 74
    .line 75
    iget p2, p2, LKj/s;->a:I

    .line 76
    .line 77
    invoke-static {p2}, Ljava/lang/Integer;->bitCount(I)I

    .line 78
    .line 79
    .line 80
    move-result p2

    .line 81
    mul-int/lit8 p2, p2, 0x2

    .line 82
    .line 83
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    iput-object v0, p3, LE0/u;->b:[Ljava/lang/Object;

    .line 90
    .line 91
    iput p2, p3, LE0/u;->c:I

    .line 92
    .line 93
    iput p1, p3, LE0/u;->d:I

    .line 94
    .line 95
    iput p4, p0, LE0/e;->b:I

    .line 96
    .line 97
    return-void

    .line 98
    :cond_2
    invoke-virtual {p2, v0}, LKj/s;->u(I)I

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    invoke-virtual {p2, v0}, LKj/s;->t(I)LKj/s;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    aget-object v1, v1, p4

    .line 107
    .line 108
    iget-object v5, p2, LKj/s;->d:[Ljava/lang/Object;

    .line 109
    .line 110
    iget p2, p2, LKj/s;->a:I

    .line 111
    .line 112
    invoke-static {p2}, Ljava/lang/Integer;->bitCount(I)I

    .line 113
    .line 114
    .line 115
    move-result p2

    .line 116
    mul-int/lit8 p2, p2, 0x2

    .line 117
    .line 118
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 119
    .line 120
    .line 121
    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    iput-object v5, v1, LE0/u;->b:[Ljava/lang/Object;

    .line 125
    .line 126
    iput p2, v1, LE0/u;->c:I

    .line 127
    .line 128
    iput v0, v1, LE0/u;->d:I

    .line 129
    .line 130
    add-int/2addr p4, v2

    .line 131
    invoke-virtual {p0, p1, v3, p3, p4}, LKj/f;->f(ILKj/s;Ljava/lang/Object;I)V

    .line 132
    .line 133
    .line 134
    return-void
.end method

.method public final next()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LKj/f;->e:LKj/e;

    .line 2
    .line 3
    iget v0, v0, LKj/e;->e:I

    .line 4
    .line 5
    iget v1, p0, LKj/f;->h:I

    .line 6
    .line 7
    if-ne v0, v1, :cond_1

    .line 8
    .line 9
    iget-boolean v0, p0, LE0/e;->c:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, LE0/e;->d:[Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, [LE0/u;

    .line 16
    .line 17
    iget v1, p0, LE0/e;->b:I

    .line 18
    .line 19
    aget-object v0, v0, v1

    .line 20
    .line 21
    iget-object v1, v0, LE0/u;->b:[Ljava/lang/Object;

    .line 22
    .line 23
    iget v0, v0, LE0/u;->d:I

    .line 24
    .line 25
    aget-object v0, v1, v0

    .line 26
    .line 27
    iput-object v0, p0, LKj/f;->f:Ljava/lang/Object;

    .line 28
    .line 29
    const/4 v0, 0x1

    .line 30
    iput-boolean v0, p0, LKj/f;->g:Z

    .line 31
    .line 32
    invoke-super {p0}, LE0/e;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0

    .line 37
    :cond_0
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 38
    .line 39
    invoke-direct {p0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 40
    .line 41
    .line 42
    throw p0

    .line 43
    :cond_1
    new-instance p0, Ljava/util/ConcurrentModificationException;

    .line 44
    .line 45
    invoke-direct {p0}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 46
    .line 47
    .line 48
    throw p0
.end method

.method public final remove()V
    .locals 5

    .line 1
    iget-boolean v0, p0, LKj/f;->g:Z

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget-boolean v0, p0, LE0/e;->c:Z

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iget-object v2, p0, LKj/f;->e:LKj/e;

    .line 9
    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object v0, p0, LE0/e;->d:[Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, [LE0/u;

    .line 17
    .line 18
    iget v3, p0, LE0/e;->b:I

    .line 19
    .line 20
    aget-object v0, v0, v3

    .line 21
    .line 22
    iget-object v3, v0, LE0/u;->b:[Ljava/lang/Object;

    .line 23
    .line 24
    iget v0, v0, LE0/u;->d:I

    .line 25
    .line 26
    aget-object v0, v3, v0

    .line 27
    .line 28
    iget-object v3, p0, LKj/f;->f:Ljava/lang/Object;

    .line 29
    .line 30
    invoke-static {v2}, Lkotlin/jvm/internal/J;->b(Ljava/lang/Object;)Ljava/util/Map;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-interface {v4, v3}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    move v3, v1

    .line 45
    :goto_0
    iget-object v4, v2, LKj/e;->c:LKj/s;

    .line 46
    .line 47
    invoke-virtual {p0, v3, v4, v0, v1}, LKj/f;->f(ILKj/s;Ljava/lang/Object;I)V

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 52
    .line 53
    invoke-direct {p0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object v0, p0, LKj/f;->f:Ljava/lang/Object;

    .line 58
    .line 59
    invoke-static {v2}, Lkotlin/jvm/internal/J;->b(Ljava/lang/Object;)Ljava/util/Map;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    invoke-interface {v3, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    :goto_1
    const/4 v0, 0x0

    .line 67
    iput-object v0, p0, LKj/f;->f:Ljava/lang/Object;

    .line 68
    .line 69
    iput-boolean v1, p0, LKj/f;->g:Z

    .line 70
    .line 71
    iget v0, v2, LKj/e;->e:I

    .line 72
    .line 73
    iput v0, p0, LKj/f;->h:I

    .line 74
    .line 75
    return-void

    .line 76
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 77
    .line 78
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 79
    .line 80
    .line 81
    throw p0
.end method
