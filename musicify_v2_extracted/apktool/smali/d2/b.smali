.class public final Ld2/b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ld2/b$a;,
        Ld2/b$b;
    }
.end annotation


# instance fields
.field public final a:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lc2/e;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Ld2/b$a;

.field public final c:Lc2/f;


# direct methods
.method public constructor <init>(Lc2/f;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Ld2/b;->a:Ljava/util/ArrayList;

    .line 10
    .line 11
    new-instance v0, Ld2/b$a;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Ld2/b;->b:Ld2/b$a;

    .line 17
    .line 18
    iput-object p1, p0, Ld2/b;->c:Lc2/f;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final a(ILc2/e;Ld2/b$b;)Z
    .locals 5

    .line 1
    iget-object v0, p2, Lc2/e;->V:[Lc2/e$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v2, v0, v1

    .line 5
    .line 6
    iget-object p0, p0, Ld2/b;->b:Ld2/b$a;

    .line 7
    .line 8
    iput-object v2, p0, Ld2/b$a;->a:Lc2/e$b;

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    aget-object v0, v0, v2

    .line 12
    .line 13
    iput-object v0, p0, Ld2/b$a;->b:Lc2/e$b;

    .line 14
    .line 15
    invoke-virtual {p2}, Lc2/e;->v()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iput v0, p0, Ld2/b$a;->c:I

    .line 20
    .line 21
    invoke-virtual {p2}, Lc2/e;->p()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    iput v0, p0, Ld2/b$a;->d:I

    .line 26
    .line 27
    iput-boolean v1, p0, Ld2/b$a;->i:Z

    .line 28
    .line 29
    iput p1, p0, Ld2/b$a;->j:I

    .line 30
    .line 31
    iget-object p1, p0, Ld2/b$a;->a:Lc2/e$b;

    .line 32
    .line 33
    sget-object v0, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 34
    .line 35
    if-ne p1, v0, :cond_0

    .line 36
    .line 37
    move p1, v2

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    move p1, v1

    .line 40
    :goto_0
    iget-object v3, p0, Ld2/b$a;->b:Lc2/e$b;

    .line 41
    .line 42
    if-ne v3, v0, :cond_1

    .line 43
    .line 44
    move v0, v2

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    move v0, v1

    .line 47
    :goto_1
    const/4 v3, 0x0

    .line 48
    if-eqz p1, :cond_2

    .line 49
    .line 50
    iget p1, p2, Lc2/e;->Z:F

    .line 51
    .line 52
    cmpl-float p1, p1, v3

    .line 53
    .line 54
    if-lez p1, :cond_2

    .line 55
    .line 56
    move p1, v2

    .line 57
    goto :goto_2

    .line 58
    :cond_2
    move p1, v1

    .line 59
    :goto_2
    if-eqz v0, :cond_3

    .line 60
    .line 61
    iget v0, p2, Lc2/e;->Z:F

    .line 62
    .line 63
    cmpl-float v0, v0, v3

    .line 64
    .line 65
    if-lez v0, :cond_3

    .line 66
    .line 67
    move v0, v2

    .line 68
    goto :goto_3

    .line 69
    :cond_3
    move v0, v1

    .line 70
    :goto_3
    const/4 v3, 0x4

    .line 71
    iget-object v4, p2, Lc2/e;->u:[I

    .line 72
    .line 73
    if-eqz p1, :cond_4

    .line 74
    .line 75
    aget p1, v4, v1

    .line 76
    .line 77
    if-ne p1, v3, :cond_4

    .line 78
    .line 79
    sget-object p1, Lc2/e$b;->FIXED:Lc2/e$b;

    .line 80
    .line 81
    iput-object p1, p0, Ld2/b$a;->a:Lc2/e$b;

    .line 82
    .line 83
    :cond_4
    if-eqz v0, :cond_5

    .line 84
    .line 85
    aget p1, v4, v2

    .line 86
    .line 87
    if-ne p1, v3, :cond_5

    .line 88
    .line 89
    sget-object p1, Lc2/e$b;->FIXED:Lc2/e$b;

    .line 90
    .line 91
    iput-object p1, p0, Ld2/b$a;->b:Lc2/e$b;

    .line 92
    .line 93
    :cond_5
    invoke-interface {p3, p2, p0}, Ld2/b$b;->b(Lc2/e;Ld2/b$a;)V

    .line 94
    .line 95
    .line 96
    iget p1, p0, Ld2/b$a;->e:I

    .line 97
    .line 98
    invoke-virtual {p2, p1}, Lc2/e;->W(I)V

    .line 99
    .line 100
    .line 101
    iget p1, p0, Ld2/b$a;->f:I

    .line 102
    .line 103
    invoke-virtual {p2, p1}, Lc2/e;->R(I)V

    .line 104
    .line 105
    .line 106
    iget-boolean p1, p0, Ld2/b$a;->h:Z

    .line 107
    .line 108
    iput-boolean p1, p2, Lc2/e;->F:Z

    .line 109
    .line 110
    iget p1, p0, Ld2/b$a;->g:I

    .line 111
    .line 112
    invoke-virtual {p2, p1}, Lc2/e;->N(I)V

    .line 113
    .line 114
    .line 115
    iput v1, p0, Ld2/b$a;->j:I

    .line 116
    .line 117
    iget-boolean p0, p0, Ld2/b$a;->i:Z

    .line 118
    .line 119
    return p0
.end method

.method public final b(Lc2/f;III)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p1, Lc2/e;->e0:I

    .line 5
    .line 6
    iget v1, p1, Lc2/e;->f0:I

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    iput v2, p1, Lc2/e;->e0:I

    .line 10
    .line 11
    iput v2, p1, Lc2/e;->f0:I

    .line 12
    .line 13
    invoke-virtual {p1, p3}, Lc2/e;->W(I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, p4}, Lc2/e;->R(I)V

    .line 17
    .line 18
    .line 19
    if-gez v0, :cond_0

    .line 20
    .line 21
    iput v2, p1, Lc2/e;->e0:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iput v0, p1, Lc2/e;->e0:I

    .line 25
    .line 26
    :goto_0
    if-gez v1, :cond_1

    .line 27
    .line 28
    iput v2, p1, Lc2/e;->f0:I

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    iput v1, p1, Lc2/e;->f0:I

    .line 32
    .line 33
    :goto_1
    iget-object p0, p0, Ld2/b;->c:Lc2/f;

    .line 34
    .line 35
    iput p2, p0, Lc2/f;->y0:I

    .line 36
    .line 37
    invoke-virtual {p0}, Lc2/f;->Z()V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final c(Lc2/f;)V
    .locals 8

    .line 1
    iget-object p0, p0, Ld2/b;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, Lc2/n;->v0:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    move v2, v1

    .line 14
    :goto_0
    const/4 v3, 0x1

    .line 15
    if-ge v2, v0, :cond_2

    .line 16
    .line 17
    iget-object v4, p1, Lc2/n;->v0:Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    check-cast v4, Lc2/e;

    .line 24
    .line 25
    iget-object v5, v4, Lc2/e;->V:[Lc2/e$b;

    .line 26
    .line 27
    aget-object v6, v5, v1

    .line 28
    .line 29
    sget-object v7, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 30
    .line 31
    if-eq v6, v7, :cond_0

    .line 32
    .line 33
    aget-object v3, v5, v3

    .line 34
    .line 35
    if-ne v3, v7, :cond_1

    .line 36
    .line 37
    :cond_0
    invoke-virtual {p0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    iget-object p0, p1, Lc2/f;->x0:Ld2/e;

    .line 44
    .line 45
    iput-boolean v3, p0, Ld2/e;->b:Z

    .line 46
    .line 47
    return-void
.end method
