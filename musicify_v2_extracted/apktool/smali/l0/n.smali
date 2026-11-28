.class public final Ll0/n;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ll0/n$a;
    }
.end annotation


# instance fields
.field public a:LB0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB0/c<",
            "Ll0/n$a;",
            ">;"
        }
    .end annotation
.end field

.field public b:LB0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB0/c<",
            "Ll0/n$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ll0/n;)V
    .locals 8

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LB0/c;

    .line 5
    .line 6
    const/16 v1, 0x10

    .line 7
    .line 8
    new-array v2, v1, [Ll0/n$a;

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-direct {v0, v3, v2}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Ll0/n;->a:LB0/c;

    .line 15
    .line 16
    new-instance v0, LB0/c;

    .line 17
    .line 18
    new-array v1, v1, [Ll0/n$a;

    .line 19
    .line 20
    invoke-direct {v0, v3, v1}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Ll0/n;->b:LB0/c;

    .line 24
    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    iget-object p1, p1, Ll0/n;->a:LB0/c;

    .line 28
    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    iget-object v0, p1, LB0/c;->a:[Ljava/lang/Object;

    .line 32
    .line 33
    iget p1, p1, LB0/c;->c:I

    .line 34
    .line 35
    :goto_0
    if-ge v3, p1, :cond_0

    .line 36
    .line 37
    aget-object v1, v0, v3

    .line 38
    .line 39
    check-cast v1, Ll0/n$a;

    .line 40
    .line 41
    iget-object v2, p0, Ll0/n;->a:LB0/c;

    .line 42
    .line 43
    new-instance v4, Ll0/n$a;

    .line 44
    .line 45
    iget v5, v1, Ll0/n$a;->a:I

    .line 46
    .line 47
    iget v6, v1, Ll0/n$a;->b:I

    .line 48
    .line 49
    iget v7, v1, Ll0/n$a;->c:I

    .line 50
    .line 51
    iget v1, v1, Ll0/n$a;->d:I

    .line 52
    .line 53
    invoke-direct {v4, v5, v6, v7, v1}, Ll0/n$a;-><init>(IIII)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v2, v4}, LB0/c;->e(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    add-int/lit8 v3, v3, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_0
    return-void
.end method


# virtual methods
.method public final a(Ll0/n$a;III)V
    .locals 2

    .line 1
    iget-object p0, p0, Ll0/n;->b:LB0/c;

    .line 2
    .line 3
    iget v0, p0, LB0/c;->c:I

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    if-eqz v0, :cond_4

    .line 10
    .line 11
    add-int/lit8 v0, v0, -0x1

    .line 12
    .line 13
    iget-object v1, p0, LB0/c;->a:[Ljava/lang/Object;

    .line 14
    .line 15
    aget-object v0, v1, v0

    .line 16
    .line 17
    check-cast v0, Ll0/n$a;

    .line 18
    .line 19
    iget v1, v0, Ll0/n$a;->b:I

    .line 20
    .line 21
    iget v0, v0, Ll0/n$a;->d:I

    .line 22
    .line 23
    sub-int v0, v1, v0

    .line 24
    .line 25
    :goto_0
    if-nez p1, :cond_1

    .line 26
    .line 27
    sub-int p1, p2, v0

    .line 28
    .line 29
    sub-int v0, p3, p2

    .line 30
    .line 31
    add-int/2addr v0, p1

    .line 32
    new-instance v1, Ll0/n$a;

    .line 33
    .line 34
    add-int/2addr p3, p4

    .line 35
    invoke-direct {v1, p2, p3, p1, v0}, Ll0/n$a;-><init>(IIII)V

    .line 36
    .line 37
    .line 38
    move-object p1, v1

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    iget v0, p1, Ll0/n$a;->a:I

    .line 41
    .line 42
    if-le v0, p2, :cond_2

    .line 43
    .line 44
    iput p2, p1, Ll0/n$a;->a:I

    .line 45
    .line 46
    iput p2, p1, Ll0/n$a;->c:I

    .line 47
    .line 48
    :cond_2
    iget p2, p1, Ll0/n$a;->b:I

    .line 49
    .line 50
    if-le p3, p2, :cond_3

    .line 51
    .line 52
    iget v0, p1, Ll0/n$a;->d:I

    .line 53
    .line 54
    sub-int/2addr p2, v0

    .line 55
    iput p3, p1, Ll0/n$a;->b:I

    .line 56
    .line 57
    sub-int/2addr p3, p2

    .line 58
    iput p3, p1, Ll0/n$a;->d:I

    .line 59
    .line 60
    :cond_3
    iget p2, p1, Ll0/n$a;->b:I

    .line 61
    .line 62
    add-int/2addr p2, p4

    .line 63
    iput p2, p1, Ll0/n$a;->b:I

    .line 64
    .line 65
    :goto_1
    invoke-virtual {p0, p1}, LB0/c;->e(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_4
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 70
    .line 71
    const-string p1, "MutableVector is empty."

    .line 72
    .line 73
    invoke-direct {p0, p1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw p0
.end method

.method public final b()V
    .locals 0

    .line 1
    iget-object p0, p0, Ll0/n;->a:LB0/c;

    .line 2
    .line 3
    invoke-virtual {p0}, LB0/c;->o()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final c()J
    .locals 2

    .line 1
    iget-object p0, p0, Ll0/n;->a:LB0/c;

    .line 2
    .line 3
    iget-object p0, p0, LB0/c;->a:[Ljava/lang/Object;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    aget-object p0, p0, v0

    .line 7
    .line 8
    check-cast p0, Ll0/n$a;

    .line 9
    .line 10
    iget v0, p0, Ll0/n$a;->a:I

    .line 11
    .line 12
    iget p0, p0, Ll0/n$a;->b:I

    .line 13
    .line 14
    invoke-static {v0, p0}, LNj/u0;->d(II)J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    return-wide v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 8

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "ChangeList(changes=["

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Ll0/n;->a:LB0/c;

    .line 9
    .line 10
    iget-object v2, v1, LB0/c;->a:[Ljava/lang/Object;

    .line 11
    .line 12
    iget v1, v1, LB0/c;->c:I

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    :goto_0
    if-ge v3, v1, :cond_1

    .line 16
    .line 17
    aget-object v4, v2, v3

    .line 18
    .line 19
    check-cast v4, Ll0/n$a;

    .line 20
    .line 21
    new-instance v5, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    const-string v6, "("

    .line 24
    .line 25
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget v6, v4, Ll0/n$a;->c:I

    .line 29
    .line 30
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const/16 v6, 0x2c

    .line 34
    .line 35
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget v7, v4, Ll0/n$a;->d:I

    .line 39
    .line 40
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v7, ")->("

    .line 44
    .line 45
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget v7, v4, Ll0/n$a;->a:I

    .line 49
    .line 50
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    iget v4, v4, Ll0/n$a;->b:I

    .line 57
    .line 58
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    const/16 v4, 0x29

    .line 62
    .line 63
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    iget-object v4, p0, Ll0/n;->a:LB0/c;

    .line 74
    .line 75
    iget v4, v4, LB0/c;->c:I

    .line 76
    .line 77
    add-int/lit8 v4, v4, -0x1

    .line 78
    .line 79
    if-ge v3, v4, :cond_0

    .line 80
    .line 81
    const-string v4, ", "

    .line 82
    .line 83
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_1
    const-string p0, "])"

    .line 90
    .line 91
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    const-string v0, "toString(...)"

    .line 99
    .line 100
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    return-object p0
.end method
