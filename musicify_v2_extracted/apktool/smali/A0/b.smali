.class public final LA0/b;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lz0/q;

.field public b:LA0/a;

.field public c:Z

.field public final d:LAg/b;

.field public e:Z

.field public f:I

.field public g:I

.field public final h:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public i:I

.field public j:I

.field public k:I

.field public l:I


# direct methods
.method public constructor <init>(Lz0/q;LA0/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LA0/b;->a:Lz0/q;

    .line 5
    .line 6
    iput-object p2, p0, LA0/b;->b:LA0/a;

    .line 7
    .line 8
    new-instance p1, LAg/b;

    .line 9
    .line 10
    invoke-direct {p1}, LAg/b;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, LA0/b;->d:LAg/b;

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    iput-boolean p1, p0, LA0/b;->e:Z

    .line 17
    .line 18
    new-instance p1, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, LA0/b;->h:Ljava/util/ArrayList;

    .line 24
    .line 25
    const/4 p1, -0x1

    .line 26
    iput p1, p0, LA0/b;->i:I

    .line 27
    .line 28
    iput p1, p0, LA0/b;->j:I

    .line 29
    .line 30
    iput p1, p0, LA0/b;->k:I

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final a(Lz0/o0;Lz0/x;Lz0/p0;Lz0/p0;)V
    .locals 3

    .line 1
    iget-object p0, p0, LA0/b;->b:LA0/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object v0, LA0/d$e;->c:LA0/d$e;

    .line 7
    .line 8
    iget-object p0, p0, LA0/a;->b:LA0/h;

    .line 9
    .line 10
    invoke-virtual {p0, v0}, LA0/h;->l1(LA0/d;)V

    .line 11
    .line 12
    .line 13
    iget v0, p0, LA0/h;->g:I

    .line 14
    .line 15
    iget-object v1, p0, LA0/h;->b:[LA0/d;

    .line 16
    .line 17
    iget v2, p0, LA0/h;->c:I

    .line 18
    .line 19
    add-int/lit8 v2, v2, -0x1

    .line 20
    .line 21
    aget-object v1, v1, v2

    .line 22
    .line 23
    iget v1, v1, LA0/d;->b:I

    .line 24
    .line 25
    sub-int/2addr v0, v1

    .line 26
    iget-object p0, p0, LA0/h;->f:[Ljava/lang/Object;

    .line 27
    .line 28
    aput-object p1, p0, v0

    .line 29
    .line 30
    add-int/lit8 p1, v0, 0x1

    .line 31
    .line 32
    aput-object p2, p0, p1

    .line 33
    .line 34
    add-int/lit8 p1, v0, 0x3

    .line 35
    .line 36
    aput-object p4, p0, p1

    .line 37
    .line 38
    add-int/lit8 v0, v0, 0x2

    .line 39
    .line 40
    aput-object p3, p0, v0

    .line 41
    .line 42
    return-void
.end method

.method public final b()V
    .locals 2

    .line 1
    invoke-virtual {p0}, LA0/b;->d()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LA0/b;->h:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    add-int/lit8 p0, p0, -0x1

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    iget v0, p0, LA0/b;->g:I

    .line 23
    .line 24
    add-int/lit8 v0, v0, 0x1

    .line 25
    .line 26
    iput v0, p0, LA0/b;->g:I

    .line 27
    .line 28
    return-void
.end method

.method public final c()V
    .locals 6

    .line 1
    iget v0, p0, LA0/b;->g:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-lez v0, :cond_0

    .line 5
    .line 6
    iget-object v2, p0, LA0/b;->b:LA0/a;

    .line 7
    .line 8
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    sget-object v3, LA0/d$I;->c:LA0/d$I;

    .line 12
    .line 13
    iget-object v2, v2, LA0/a;->b:LA0/h;

    .line 14
    .line 15
    invoke-virtual {v2, v3}, LA0/h;->l1(LA0/d;)V

    .line 16
    .line 17
    .line 18
    iget-object v3, v2, LA0/h;->d:[I

    .line 19
    .line 20
    iget v4, v2, LA0/h;->e:I

    .line 21
    .line 22
    iget-object v5, v2, LA0/h;->b:[LA0/d;

    .line 23
    .line 24
    iget v2, v2, LA0/h;->c:I

    .line 25
    .line 26
    add-int/lit8 v2, v2, -0x1

    .line 27
    .line 28
    aget-object v2, v5, v2

    .line 29
    .line 30
    iget v2, v2, LA0/d;->a:I

    .line 31
    .line 32
    sub-int/2addr v4, v2

    .line 33
    aput v0, v3, v4

    .line 34
    .line 35
    iput v1, p0, LA0/b;->g:I

    .line 36
    .line 37
    :cond_0
    iget-object v0, p0, LA0/b;->h:Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-nez v2, :cond_3

    .line 44
    .line 45
    iget-object p0, p0, LA0/b;->b:LA0/a;

    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    new-array v3, v2, [Ljava/lang/Object;

    .line 52
    .line 53
    move v4, v1

    .line 54
    :goto_0
    if-ge v4, v2, :cond_1

    .line 55
    .line 56
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    aput-object v5, v3, v4

    .line 61
    .line 62
    add-int/lit8 v4, v4, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    if-nez v2, :cond_2

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_2
    sget-object v2, LA0/d$h;->c:LA0/d$h;

    .line 72
    .line 73
    iget-object p0, p0, LA0/a;->b:LA0/h;

    .line 74
    .line 75
    invoke-virtual {p0, v2}, LA0/h;->l1(LA0/d;)V

    .line 76
    .line 77
    .line 78
    invoke-static {p0, v1, v3}, LA0/h$b;->a(LA0/h;ILjava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    :goto_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 82
    .line 83
    .line 84
    :cond_3
    return-void
.end method

.method public final d()V
    .locals 8

    .line 1
    iget v0, p0, LA0/b;->l:I

    .line 2
    .line 3
    if-lez v0, :cond_1

    .line 4
    .line 5
    iget v1, p0, LA0/b;->i:I

    .line 6
    .line 7
    const/4 v2, -0x1

    .line 8
    if-ltz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, LA0/b;->c()V

    .line 11
    .line 12
    .line 13
    iget-object v3, p0, LA0/b;->b:LA0/a;

    .line 14
    .line 15
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    sget-object v4, LA0/d$y;->c:LA0/d$y;

    .line 19
    .line 20
    iget-object v3, v3, LA0/a;->b:LA0/h;

    .line 21
    .line 22
    invoke-virtual {v3, v4}, LA0/h;->l1(LA0/d;)V

    .line 23
    .line 24
    .line 25
    iget v4, v3, LA0/h;->e:I

    .line 26
    .line 27
    iget-object v5, v3, LA0/h;->b:[LA0/d;

    .line 28
    .line 29
    iget v6, v3, LA0/h;->c:I

    .line 30
    .line 31
    add-int/lit8 v6, v6, -0x1

    .line 32
    .line 33
    aget-object v5, v5, v6

    .line 34
    .line 35
    iget v5, v5, LA0/d;->a:I

    .line 36
    .line 37
    sub-int/2addr v4, v5

    .line 38
    iget-object v3, v3, LA0/h;->d:[I

    .line 39
    .line 40
    aput v1, v3, v4

    .line 41
    .line 42
    add-int/lit8 v4, v4, 0x1

    .line 43
    .line 44
    aput v0, v3, v4

    .line 45
    .line 46
    iput v2, p0, LA0/b;->i:I

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    iget v1, p0, LA0/b;->k:I

    .line 50
    .line 51
    iget v3, p0, LA0/b;->j:I

    .line 52
    .line 53
    invoke-virtual {p0}, LA0/b;->c()V

    .line 54
    .line 55
    .line 56
    iget-object v4, p0, LA0/b;->b:LA0/a;

    .line 57
    .line 58
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    .line 60
    .line 61
    sget-object v5, LA0/d$s;->c:LA0/d$s;

    .line 62
    .line 63
    iget-object v4, v4, LA0/a;->b:LA0/h;

    .line 64
    .line 65
    invoke-virtual {v4, v5}, LA0/h;->l1(LA0/d;)V

    .line 66
    .line 67
    .line 68
    iget v5, v4, LA0/h;->e:I

    .line 69
    .line 70
    iget-object v6, v4, LA0/h;->b:[LA0/d;

    .line 71
    .line 72
    iget v7, v4, LA0/h;->c:I

    .line 73
    .line 74
    add-int/lit8 v7, v7, -0x1

    .line 75
    .line 76
    aget-object v6, v6, v7

    .line 77
    .line 78
    iget v6, v6, LA0/d;->a:I

    .line 79
    .line 80
    sub-int/2addr v5, v6

    .line 81
    iget-object v4, v4, LA0/h;->d:[I

    .line 82
    .line 83
    add-int/lit8 v6, v5, 0x1

    .line 84
    .line 85
    aput v1, v4, v6

    .line 86
    .line 87
    aput v3, v4, v5

    .line 88
    .line 89
    add-int/lit8 v5, v5, 0x2

    .line 90
    .line 91
    aput v0, v4, v5

    .line 92
    .line 93
    iput v2, p0, LA0/b;->j:I

    .line 94
    .line 95
    iput v2, p0, LA0/b;->k:I

    .line 96
    .line 97
    :goto_0
    const/4 v0, 0x0

    .line 98
    iput v0, p0, LA0/b;->l:I

    .line 99
    .line 100
    :cond_1
    return-void
.end method

.method public final e(Z)V
    .locals 5

    .line 1
    iget-object v0, p0, LA0/b;->a:Lz0/q;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object p1, v0, Lz0/q;->G:Lz0/k1;

    .line 6
    .line 7
    iget p1, p1, Lz0/k1;->i:I

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p1, v0, Lz0/q;->G:Lz0/k1;

    .line 11
    .line 12
    iget p1, p1, Lz0/k1;->g:I

    .line 13
    .line 14
    :goto_0
    iget v0, p0, LA0/b;->f:I

    .line 15
    .line 16
    sub-int v0, p1, v0

    .line 17
    .line 18
    if-ltz v0, :cond_1

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    const-string v1, "Tried to seek backward"

    .line 22
    .line 23
    invoke-static {v1}, Lz0/v;->a(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :goto_1
    if-lez v0, :cond_2

    .line 27
    .line 28
    iget-object v1, p0, LA0/b;->b:LA0/a;

    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    sget-object v2, LA0/d$a;->c:LA0/d$a;

    .line 34
    .line 35
    iget-object v1, v1, LA0/a;->b:LA0/h;

    .line 36
    .line 37
    invoke-virtual {v1, v2}, LA0/h;->l1(LA0/d;)V

    .line 38
    .line 39
    .line 40
    iget-object v2, v1, LA0/h;->d:[I

    .line 41
    .line 42
    iget v3, v1, LA0/h;->e:I

    .line 43
    .line 44
    iget-object v4, v1, LA0/h;->b:[LA0/d;

    .line 45
    .line 46
    iget v1, v1, LA0/h;->c:I

    .line 47
    .line 48
    add-int/lit8 v1, v1, -0x1

    .line 49
    .line 50
    aget-object v1, v4, v1

    .line 51
    .line 52
    iget v1, v1, LA0/d;->a:I

    .line 53
    .line 54
    sub-int/2addr v3, v1

    .line 55
    aput v0, v2, v3

    .line 56
    .line 57
    iput p1, p0, LA0/b;->f:I

    .line 58
    .line 59
    :cond_2
    return-void
.end method

.method public final f()V
    .locals 7

    .line 1
    iget-object v0, p0, LA0/b;->a:Lz0/q;

    .line 2
    .line 3
    iget-object v0, v0, Lz0/q;->G:Lz0/k1;

    .line 4
    .line 5
    iget v1, v0, Lz0/k1;->c:I

    .line 6
    .line 7
    if-lez v1, :cond_1

    .line 8
    .line 9
    iget v1, v0, Lz0/k1;->i:I

    .line 10
    .line 11
    iget-object v2, p0, LA0/b;->d:LAg/b;

    .line 12
    .line 13
    const/4 v3, -0x2

    .line 14
    invoke-virtual {v2, v3}, LAg/b;->a(I)I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-eq v3, v1, :cond_1

    .line 19
    .line 20
    iget-boolean v3, p0, LA0/b;->c:Z

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    const/4 v5, 0x1

    .line 24
    if-nez v3, :cond_0

    .line 25
    .line 26
    iget-boolean v3, p0, LA0/b;->e:Z

    .line 27
    .line 28
    if-eqz v3, :cond_0

    .line 29
    .line 30
    invoke-virtual {p0, v4}, LA0/b;->e(Z)V

    .line 31
    .line 32
    .line 33
    iget-object v3, p0, LA0/b;->b:LA0/a;

    .line 34
    .line 35
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    sget-object v6, LA0/d$n;->c:LA0/d$n;

    .line 39
    .line 40
    iget-object v3, v3, LA0/a;->b:LA0/h;

    .line 41
    .line 42
    invoke-virtual {v3, v6}, LA0/h;->l1(LA0/d;)V

    .line 43
    .line 44
    .line 45
    iput-boolean v5, p0, LA0/b;->c:Z

    .line 46
    .line 47
    :cond_0
    if-lez v1, :cond_1

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Lz0/k1;->a(I)Lz0/a;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v2, v1}, LAg/b;->c(I)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, v4}, LA0/b;->e(Z)V

    .line 57
    .line 58
    .line 59
    iget-object v1, p0, LA0/b;->b:LA0/a;

    .line 60
    .line 61
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    sget-object v2, LA0/d$m;->c:LA0/d$m;

    .line 65
    .line 66
    iget-object v1, v1, LA0/a;->b:LA0/h;

    .line 67
    .line 68
    invoke-virtual {v1, v2}, LA0/h;->l1(LA0/d;)V

    .line 69
    .line 70
    .line 71
    invoke-static {v1, v4, v0}, LA0/h$b;->a(LA0/h;ILjava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    iput-boolean v5, p0, LA0/b;->c:Z

    .line 75
    .line 76
    :cond_1
    return-void
.end method

.method public final g(II)V
    .locals 2

    .line 1
    if-lez p2, :cond_3

    .line 2
    .line 3
    if-ltz p1, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    if-nez v0, :cond_1

    .line 9
    .line 10
    new-instance v0, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const-string v1, "Invalid remove index "

    .line 13
    .line 14
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0}, Lz0/v;->a(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    iget v0, p0, LA0/b;->i:I

    .line 28
    .line 29
    if-ne v0, p1, :cond_2

    .line 30
    .line 31
    iget p1, p0, LA0/b;->l:I

    .line 32
    .line 33
    add-int/2addr p1, p2

    .line 34
    iput p1, p0, LA0/b;->l:I

    .line 35
    .line 36
    return-void

    .line 37
    :cond_2
    invoke-virtual {p0}, LA0/b;->d()V

    .line 38
    .line 39
    .line 40
    iput p1, p0, LA0/b;->i:I

    .line 41
    .line 42
    iput p2, p0, LA0/b;->l:I

    .line 43
    .line 44
    :cond_3
    return-void
.end method
