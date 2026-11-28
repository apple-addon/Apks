.class public LX9/j$e;
.super LX9/j$k;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LX9/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "e"
.end annotation


# static fields
.field public static final g:LX9/j$e;


# instance fields
.field public final f:[B


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LX9/j$e;

    .line 2
    .line 3
    invoke-static {}, LX9/j;->a()LX9/o;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-direct {v0, v1, v2, v2}, LX9/j$e;-><init>(LX9/o;II)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LX9/j$e;->g:LX9/j$e;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(LX9/o;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, LX9/j$k;-><init>(LX9/o;II)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x4

    .line 5
    new-array p1, p1, [B

    .line 6
    .line 7
    iput-object p1, p0, LX9/j$e;->f:[B

    .line 8
    .line 9
    return-void
.end method

.method public static j()LX9/j$e;
    .locals 1

    .line 1
    sget-object v0, LX9/j$e;->g:LX9/j$e;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public a(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;
    .locals 5

    .line 1
    const-string v0, "{ "

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LX9/j$e;->m()LX9/j$d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0}, LX9/j$k;->b()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-virtual {p0}, LX9/j$e;->n()LX9/j$k;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    const/4 v3, 0x0

    .line 19
    :goto_0
    if-ge v3, v1, :cond_1

    .line 20
    .line 21
    const/16 v4, 0x22

    .line 22
    .line 23
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v3}, LX9/j$d;->a(I)LX9/j$c;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-virtual {v4}, LX9/j$c;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v4, "\" : "

    .line 38
    .line 39
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2, v3}, LX9/j$k;->d(I)LX9/j$g;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-virtual {v4}, LX9/j$g;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    add-int/lit8 v4, v1, -0x1

    .line 54
    .line 55
    if-eq v3, v4, :cond_0

    .line 56
    .line 57
    const-string v4, ", "

    .line 58
    .line 59
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    const-string v0, " }"

    .line 66
    .line 67
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    return-object p1
.end method

.method public final f(Ljava/lang/CharSequence;)I
    .locals 7

    .line 1
    iget v0, p0, LX9/j$h;->d:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 4
    .line 5
    iget v1, p0, LX9/j$f;->b:I

    .line 6
    .line 7
    iget v2, p0, LX9/j$f;->c:I

    .line 8
    .line 9
    mul-int/lit8 v3, v2, 0x3

    .line 10
    .line 11
    sub-int/2addr v1, v3

    .line 12
    iget-object v3, p0, LX9/j$f;->a:LX9/o;

    .line 13
    .line 14
    invoke-static {v3, v1, v2}, LX9/j;->c(LX9/o;II)I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    iget-object v3, p0, LX9/j$f;->a:LX9/o;

    .line 19
    .line 20
    iget v4, p0, LX9/j$f;->c:I

    .line 21
    .line 22
    add-int/2addr v1, v4

    .line 23
    invoke-static {v3, v1, v4}, LX9/j;->b(LX9/o;II)I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    const/4 v3, 0x0

    .line 28
    :goto_0
    if-gt v3, v0, :cond_2

    .line 29
    .line 30
    add-int v4, v3, v0

    .line 31
    .line 32
    ushr-int/lit8 v4, v4, 0x1

    .line 33
    .line 34
    iget-object v5, p0, LX9/j$f;->a:LX9/o;

    .line 35
    .line 36
    mul-int v6, v4, v1

    .line 37
    .line 38
    add-int/2addr v6, v2

    .line 39
    invoke-static {v5, v6, v1}, LX9/j;->c(LX9/o;II)I

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    invoke-virtual {p0, v5, p1}, LX9/j$e;->i(ILjava/lang/CharSequence;)I

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    if-gez v5, :cond_0

    .line 48
    .line 49
    add-int/lit8 v4, v4, 0x1

    .line 50
    .line 51
    move v3, v4

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    if-lez v5, :cond_1

    .line 54
    .line 55
    add-int/lit8 v4, v4, -0x1

    .line 56
    .line 57
    move v0, v4

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    return v4

    .line 60
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 61
    .line 62
    neg-int p1, v3

    .line 63
    return p1
.end method

.method public final g([B)I
    .locals 7

    .line 1
    iget v0, p0, LX9/j$h;->d:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 4
    .line 5
    iget v1, p0, LX9/j$f;->b:I

    .line 6
    .line 7
    iget v2, p0, LX9/j$f;->c:I

    .line 8
    .line 9
    mul-int/lit8 v3, v2, 0x3

    .line 10
    .line 11
    sub-int/2addr v1, v3

    .line 12
    iget-object v3, p0, LX9/j$f;->a:LX9/o;

    .line 13
    .line 14
    invoke-static {v3, v1, v2}, LX9/j;->c(LX9/o;II)I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    iget-object v3, p0, LX9/j$f;->a:LX9/o;

    .line 19
    .line 20
    iget v4, p0, LX9/j$f;->c:I

    .line 21
    .line 22
    add-int/2addr v1, v4

    .line 23
    invoke-static {v3, v1, v4}, LX9/j;->b(LX9/o;II)I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    const/4 v3, 0x0

    .line 28
    :goto_0
    if-gt v3, v0, :cond_2

    .line 29
    .line 30
    add-int v4, v3, v0

    .line 31
    .line 32
    ushr-int/lit8 v4, v4, 0x1

    .line 33
    .line 34
    iget-object v5, p0, LX9/j$f;->a:LX9/o;

    .line 35
    .line 36
    mul-int v6, v4, v1

    .line 37
    .line 38
    add-int/2addr v6, v2

    .line 39
    invoke-static {v5, v6, v1}, LX9/j;->c(LX9/o;II)I

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    iget-object v6, p0, LX9/j$f;->a:LX9/o;

    .line 44
    .line 45
    invoke-virtual {p0, v6, v5, p1}, LX9/j$e;->h(LX9/o;I[B)I

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    if-gez v5, :cond_0

    .line 50
    .line 51
    add-int/lit8 v4, v4, 0x1

    .line 52
    .line 53
    move v3, v4

    .line 54
    goto :goto_0

    .line 55
    :cond_0
    if-lez v5, :cond_1

    .line 56
    .line 57
    add-int/lit8 v4, v4, -0x1

    .line 58
    .line 59
    move v0, v4

    .line 60
    goto :goto_0

    .line 61
    :cond_1
    return v4

    .line 62
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 63
    .line 64
    neg-int p1, v3

    .line 65
    return p1
.end method

.method public final h(LX9/o;I[B)I
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :cond_0
    invoke-interface {p1, p2}, LX9/o;->get(I)B

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    aget-byte v2, p3, v0

    .line 7
    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    sub-int/2addr v1, v2

    .line 11
    return v1

    .line 12
    :cond_1
    add-int/lit8 p2, p2, 0x1

    .line 13
    .line 14
    add-int/lit8 v0, v0, 0x1

    .line 15
    .line 16
    array-length v3, p3

    .line 17
    if-ne v0, v3, :cond_4

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    if-nez v1, :cond_3

    .line 21
    .line 22
    invoke-interface {p1, p2}, LX9/o;->get(I)B

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_2

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    const/4 p1, 0x1

    .line 30
    return p1

    .line 31
    :cond_3
    :goto_0
    return v1

    .line 32
    :cond_4
    if-eq v1, v2, :cond_0

    .line 33
    .line 34
    sub-int/2addr v1, v2

    .line 35
    return v1
.end method

.method public final i(ILjava/lang/CharSequence;)I
    .locals 7

    .line 1
    iget-object v0, p0, LX9/j$f;->a:LX9/o;

    .line 2
    .line 3
    invoke-interface {v0}, LX9/o;->a()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    :goto_0
    if-ge v3, v1, :cond_4

    .line 14
    .line 15
    invoke-interface {p2, v3}, Ljava/lang/CharSequence;->charAt(I)C

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    const/16 v5, 0x80

    .line 20
    .line 21
    if-lt v4, v5, :cond_0

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    iget-object v5, p0, LX9/j$f;->a:LX9/o;

    .line 25
    .line 26
    invoke-interface {v5, p1}, LX9/o;->get(I)B

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    if-nez v5, :cond_1

    .line 31
    .line 32
    neg-int p1, v4

    .line 33
    return p1

    .line 34
    :cond_1
    if-gez v5, :cond_2

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_2
    int-to-char v6, v5

    .line 38
    if-eq v6, v4, :cond_3

    .line 39
    .line 40
    sub-int/2addr v5, v4

    .line 41
    return v5

    .line 42
    :cond_3
    add-int/lit8 p1, p1, 0x1

    .line 43
    .line 44
    add-int/lit8 v3, v3, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_4
    :goto_1
    if-ge p1, v0, :cond_a

    .line 48
    .line 49
    iget-object v1, p0, LX9/j$e;->f:[B

    .line 50
    .line 51
    invoke-static {p2, v3, v1}, LX9/v;->c(Ljava/lang/CharSequence;I[B)I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-nez v1, :cond_5

    .line 56
    .line 57
    iget-object p2, p0, LX9/j$f;->a:LX9/o;

    .line 58
    .line 59
    invoke-interface {p2, p1}, LX9/o;->get(I)B

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    return p1

    .line 64
    :cond_5
    const/4 v4, 0x0

    .line 65
    :goto_2
    if-ge v4, v1, :cond_8

    .line 66
    .line 67
    iget-object v5, p0, LX9/j$f;->a:LX9/o;

    .line 68
    .line 69
    add-int/lit8 v6, p1, 0x1

    .line 70
    .line 71
    invoke-interface {v5, p1}, LX9/o;->get(I)B

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    iget-object v5, p0, LX9/j$e;->f:[B

    .line 76
    .line 77
    aget-byte v5, v5, v4

    .line 78
    .line 79
    if-nez p1, :cond_6

    .line 80
    .line 81
    neg-int p1, v5

    .line 82
    return p1

    .line 83
    :cond_6
    if-eq p1, v5, :cond_7

    .line 84
    .line 85
    sub-int/2addr p1, v5

    .line 86
    return p1

    .line 87
    :cond_7
    add-int/lit8 v4, v4, 0x1

    .line 88
    .line 89
    move p1, v6

    .line 90
    goto :goto_2

    .line 91
    :cond_8
    const/4 v4, 0x4

    .line 92
    if-ne v1, v4, :cond_9

    .line 93
    .line 94
    const/4 v1, 0x2

    .line 95
    goto :goto_3

    .line 96
    :cond_9
    const/4 v1, 0x1

    .line 97
    :goto_3
    add-int/2addr v3, v1

    .line 98
    goto :goto_1

    .line 99
    :cond_a
    return v2
.end method

.method public k(Ljava/lang/String;)LX9/j$g;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, LX9/j$e;->f(Ljava/lang/CharSequence;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-ltz p1, :cond_0

    .line 6
    .line 7
    iget v0, p0, LX9/j$h;->d:I

    .line 8
    .line 9
    if-ge p1, v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, p1}, LX9/j$k;->d(I)LX9/j$g;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    invoke-static {}, LX9/j$g;->a()LX9/j$g;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public l([B)LX9/j$g;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, LX9/j$e;->g([B)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-ltz p1, :cond_0

    .line 6
    .line 7
    iget v0, p0, LX9/j$h;->d:I

    .line 8
    .line 9
    if-ge p1, v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, p1}, LX9/j$k;->d(I)LX9/j$g;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    invoke-static {}, LX9/j$g;->a()LX9/j$g;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public m()LX9/j$d;
    .locals 7

    .line 1
    iget v0, p0, LX9/j$f;->b:I

    .line 2
    .line 3
    iget v1, p0, LX9/j$f;->c:I

    .line 4
    .line 5
    mul-int/lit8 v1, v1, 0x3

    .line 6
    .line 7
    sub-int/2addr v0, v1

    .line 8
    new-instance v1, LX9/j$d;

    .line 9
    .line 10
    new-instance v2, LX9/j$i;

    .line 11
    .line 12
    iget-object v3, p0, LX9/j$f;->a:LX9/o;

    .line 13
    .line 14
    iget v4, p0, LX9/j$f;->c:I

    .line 15
    .line 16
    invoke-static {v3, v0, v4}, LX9/j;->c(LX9/o;II)I

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    iget-object v5, p0, LX9/j$f;->a:LX9/o;

    .line 21
    .line 22
    iget v6, p0, LX9/j$f;->c:I

    .line 23
    .line 24
    add-int/2addr v0, v6

    .line 25
    invoke-static {v5, v0, v6}, LX9/j;->b(LX9/o;II)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    const/4 v5, 0x4

    .line 30
    invoke-direct {v2, v3, v4, v0, v5}, LX9/j$i;-><init>(LX9/o;III)V

    .line 31
    .line 32
    .line 33
    invoke-direct {v1, v2}, LX9/j$d;-><init>(LX9/j$i;)V

    .line 34
    .line 35
    .line 36
    return-object v1
.end method

.method public n()LX9/j$k;
    .locals 4

    .line 1
    new-instance v0, LX9/j$k;

    .line 2
    .line 3
    iget-object v1, p0, LX9/j$f;->a:LX9/o;

    .line 4
    .line 5
    iget v2, p0, LX9/j$f;->b:I

    .line 6
    .line 7
    iget v3, p0, LX9/j$f;->c:I

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3}, LX9/j$k;-><init>(LX9/o;II)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method
