.class public final Lcom/fasterxml/jackson/core/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final transient a:[I

.field public final transient b:[C

.field public final transient c:[B

.field public final d:Ljava/lang/String;

.field public final transient e:Z

.field public final transient f:C

.field public final transient g:I


# direct methods
.method public constructor <init>(Lcom/fasterxml/jackson/core/a;Ljava/lang/String;I)V
    .locals 5

    .line 24
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x80

    .line 25
    new-array v0, v0, [I

    iput-object v0, p0, Lcom/fasterxml/jackson/core/a;->a:[I

    const/16 v1, 0x40

    .line 26
    new-array v2, v1, [C

    iput-object v2, p0, Lcom/fasterxml/jackson/core/a;->b:[C

    .line 27
    new-array v1, v1, [B

    iput-object v1, p0, Lcom/fasterxml/jackson/core/a;->c:[B

    .line 28
    iput-object p2, p0, Lcom/fasterxml/jackson/core/a;->d:Ljava/lang/String;

    .line 29
    iget-object p2, p1, Lcom/fasterxml/jackson/core/a;->c:[B

    .line 30
    array-length v3, p2

    const/4 v4, 0x0

    invoke-static {p2, v4, v1, v4, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 31
    iget-object p2, p1, Lcom/fasterxml/jackson/core/a;->b:[C

    .line 32
    array-length v1, p2

    invoke-static {p2, v4, v2, v4, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 33
    iget-object p1, p1, Lcom/fasterxml/jackson/core/a;->a:[I

    .line 34
    array-length p2, p1

    invoke-static {p1, v4, v0, v4, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    const/4 p1, 0x1

    .line 35
    iput-boolean p1, p0, Lcom/fasterxml/jackson/core/a;->e:Z

    const/16 p1, 0x3d

    .line 36
    iput-char p1, p0, Lcom/fasterxml/jackson/core/a;->f:C

    .line 37
    iput p3, p0, Lcom/fasterxml/jackson/core/a;->g:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;ZCI)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x80

    .line 2
    new-array v0, v0, [I

    iput-object v0, p0, Lcom/fasterxml/jackson/core/a;->a:[I

    const/16 v1, 0x40

    .line 3
    new-array v2, v1, [C

    iput-object v2, p0, Lcom/fasterxml/jackson/core/a;->b:[C

    .line 4
    new-array v3, v1, [B

    iput-object v3, p0, Lcom/fasterxml/jackson/core/a;->c:[B

    .line 5
    iput-object p1, p0, Lcom/fasterxml/jackson/core/a;->d:Ljava/lang/String;

    .line 6
    iput-boolean p3, p0, Lcom/fasterxml/jackson/core/a;->e:Z

    .line 7
    iput-char p4, p0, Lcom/fasterxml/jackson/core/a;->f:C

    .line 8
    iput p5, p0, Lcom/fasterxml/jackson/core/a;->g:I

    .line 9
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result p1

    if-ne p1, v1, :cond_2

    const/4 p5, 0x0

    .line 10
    invoke-virtual {p2, p5, p1, v2, p5}, Ljava/lang/String;->getChars(II[CI)V

    const/4 p2, -0x1

    .line 11
    invoke-static {v0, p2}, Ljava/util/Arrays;->fill([II)V

    :goto_0
    if-ge p5, p1, :cond_0

    .line 12
    iget-object p2, p0, Lcom/fasterxml/jackson/core/a;->b:[C

    aget-char p2, p2, p5

    .line 13
    iget-object v0, p0, Lcom/fasterxml/jackson/core/a;->c:[B

    int-to-byte v1, p2

    aput-byte v1, v0, p5

    .line 14
    iget-object v0, p0, Lcom/fasterxml/jackson/core/a;->a:[I

    aput p5, v0, p2

    add-int/lit8 p5, p5, 0x1

    goto :goto_0

    :cond_0
    if-eqz p3, :cond_1

    .line 15
    iget-object p0, p0, Lcom/fasterxml/jackson/core/a;->a:[I

    const/4 p1, -0x2

    aput p1, p0, p4

    :cond_1
    return-void

    .line 16
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p2, "Base64Alphabet length must be exactly 64 (was "

    const-string p3, ")"

    .line 17
    invoke-static {p1, p2, p3}, LJ3/q;->d(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public final a([BII)I
    .locals 3

    .line 1
    add-int/lit8 v0, p3, 0x1

    .line 2
    .line 3
    shr-int/lit8 v1, p2, 0x12

    .line 4
    .line 5
    and-int/lit8 v1, v1, 0x3f

    .line 6
    .line 7
    iget-object p0, p0, Lcom/fasterxml/jackson/core/a;->c:[B

    .line 8
    .line 9
    aget-byte v1, p0, v1

    .line 10
    .line 11
    aput-byte v1, p1, p3

    .line 12
    .line 13
    add-int/lit8 v1, p3, 0x2

    .line 14
    .line 15
    shr-int/lit8 v2, p2, 0xc

    .line 16
    .line 17
    and-int/lit8 v2, v2, 0x3f

    .line 18
    .line 19
    aget-byte v2, p0, v2

    .line 20
    .line 21
    aput-byte v2, p1, v0

    .line 22
    .line 23
    add-int/lit8 v0, p3, 0x3

    .line 24
    .line 25
    shr-int/lit8 v2, p2, 0x6

    .line 26
    .line 27
    and-int/lit8 v2, v2, 0x3f

    .line 28
    .line 29
    aget-byte v2, p0, v2

    .line 30
    .line 31
    aput-byte v2, p1, v1

    .line 32
    .line 33
    add-int/lit8 p3, p3, 0x4

    .line 34
    .line 35
    and-int/lit8 p2, p2, 0x3f

    .line 36
    .line 37
    aget-byte p0, p0, p2

    .line 38
    .line 39
    aput-byte p0, p1, v0

    .line 40
    .line 41
    return p3
.end method

.method public final b([CII)I
    .locals 3

    .line 1
    add-int/lit8 v0, p3, 0x1

    .line 2
    .line 3
    shr-int/lit8 v1, p2, 0x12

    .line 4
    .line 5
    and-int/lit8 v1, v1, 0x3f

    .line 6
    .line 7
    iget-object p0, p0, Lcom/fasterxml/jackson/core/a;->b:[C

    .line 8
    .line 9
    aget-char v1, p0, v1

    .line 10
    .line 11
    aput-char v1, p1, p3

    .line 12
    .line 13
    add-int/lit8 v1, p3, 0x2

    .line 14
    .line 15
    shr-int/lit8 v2, p2, 0xc

    .line 16
    .line 17
    and-int/lit8 v2, v2, 0x3f

    .line 18
    .line 19
    aget-char v2, p0, v2

    .line 20
    .line 21
    aput-char v2, p1, v0

    .line 22
    .line 23
    add-int/lit8 v0, p3, 0x3

    .line 24
    .line 25
    shr-int/lit8 v2, p2, 0x6

    .line 26
    .line 27
    and-int/lit8 v2, v2, 0x3f

    .line 28
    .line 29
    aget-char v2, p0, v2

    .line 30
    .line 31
    aput-char v2, p1, v1

    .line 32
    .line 33
    add-int/lit8 p3, p3, 0x4

    .line 34
    .line 35
    and-int/lit8 p2, p2, 0x3f

    .line 36
    .line 37
    aget-char p0, p0, p2

    .line 38
    .line 39
    aput-char p0, p1, v0

    .line 40
    .line 41
    return p3
.end method

.method public final c(III[B)I
    .locals 4

    .line 1
    add-int/lit8 v0, p3, 0x1

    .line 2
    .line 3
    shr-int/lit8 v1, p1, 0x12

    .line 4
    .line 5
    and-int/lit8 v1, v1, 0x3f

    .line 6
    .line 7
    iget-object v2, p0, Lcom/fasterxml/jackson/core/a;->c:[B

    .line 8
    .line 9
    aget-byte v1, v2, v1

    .line 10
    .line 11
    aput-byte v1, p4, p3

    .line 12
    .line 13
    add-int/lit8 v1, p3, 0x2

    .line 14
    .line 15
    shr-int/lit8 v3, p1, 0xc

    .line 16
    .line 17
    and-int/lit8 v3, v3, 0x3f

    .line 18
    .line 19
    aget-byte v3, v2, v3

    .line 20
    .line 21
    aput-byte v3, p4, v0

    .line 22
    .line 23
    const/4 v0, 0x2

    .line 24
    iget-boolean v3, p0, Lcom/fasterxml/jackson/core/a;->e:Z

    .line 25
    .line 26
    if-eqz v3, :cond_1

    .line 27
    .line 28
    iget-char p0, p0, Lcom/fasterxml/jackson/core/a;->f:C

    .line 29
    .line 30
    int-to-byte p0, p0

    .line 31
    add-int/lit8 v3, p3, 0x3

    .line 32
    .line 33
    if-ne p2, v0, :cond_0

    .line 34
    .line 35
    shr-int/lit8 p1, p1, 0x6

    .line 36
    .line 37
    and-int/lit8 p1, p1, 0x3f

    .line 38
    .line 39
    aget-byte p1, v2, p1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    move p1, p0

    .line 43
    :goto_0
    aput-byte p1, p4, v1

    .line 44
    .line 45
    add-int/lit8 p3, p3, 0x4

    .line 46
    .line 47
    aput-byte p0, p4, v3

    .line 48
    .line 49
    return p3

    .line 50
    :cond_1
    if-ne p2, v0, :cond_2

    .line 51
    .line 52
    add-int/lit8 p3, p3, 0x3

    .line 53
    .line 54
    shr-int/lit8 p0, p1, 0x6

    .line 55
    .line 56
    and-int/lit8 p0, p0, 0x3f

    .line 57
    .line 58
    aget-byte p0, v2, p0

    .line 59
    .line 60
    aput-byte p0, p4, v1

    .line 61
    .line 62
    return p3

    .line 63
    :cond_2
    return v1
.end method

.method public final d(III[C)I
    .locals 4

    .line 1
    add-int/lit8 v0, p3, 0x1

    .line 2
    .line 3
    shr-int/lit8 v1, p1, 0x12

    .line 4
    .line 5
    and-int/lit8 v1, v1, 0x3f

    .line 6
    .line 7
    iget-object v2, p0, Lcom/fasterxml/jackson/core/a;->b:[C

    .line 8
    .line 9
    aget-char v1, v2, v1

    .line 10
    .line 11
    aput-char v1, p4, p3

    .line 12
    .line 13
    add-int/lit8 v1, p3, 0x2

    .line 14
    .line 15
    shr-int/lit8 v3, p1, 0xc

    .line 16
    .line 17
    and-int/lit8 v3, v3, 0x3f

    .line 18
    .line 19
    aget-char v3, v2, v3

    .line 20
    .line 21
    aput-char v3, p4, v0

    .line 22
    .line 23
    const/4 v0, 0x2

    .line 24
    iget-boolean v3, p0, Lcom/fasterxml/jackson/core/a;->e:Z

    .line 25
    .line 26
    if-eqz v3, :cond_1

    .line 27
    .line 28
    add-int/lit8 v3, p3, 0x3

    .line 29
    .line 30
    iget-char p0, p0, Lcom/fasterxml/jackson/core/a;->f:C

    .line 31
    .line 32
    if-ne p2, v0, :cond_0

    .line 33
    .line 34
    shr-int/lit8 p1, p1, 0x6

    .line 35
    .line 36
    and-int/lit8 p1, p1, 0x3f

    .line 37
    .line 38
    aget-char p1, v2, p1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    move p1, p0

    .line 42
    :goto_0
    aput-char p1, p4, v1

    .line 43
    .line 44
    add-int/lit8 p3, p3, 0x4

    .line 45
    .line 46
    aput-char p0, p4, v3

    .line 47
    .line 48
    return p3

    .line 49
    :cond_1
    if-ne p2, v0, :cond_2

    .line 50
    .line 51
    add-int/lit8 p3, p3, 0x3

    .line 52
    .line 53
    shr-int/lit8 p0, p1, 0x6

    .line 54
    .line 55
    and-int/lit8 p0, p0, 0x3f

    .line 56
    .line 57
    aget-char p0, v2, p0

    .line 58
    .line 59
    aput-char p0, p4, v1

    .line 60
    .line 61
    return p3

    .line 62
    :cond_2
    return v1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    if-ne p1, p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    const/4 p0, 0x0

    .line 6
    return p0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/fasterxml/jackson/core/a;->d:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public readResolve()Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/b;->a:Lcom/fasterxml/jackson/core/a;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/fasterxml/jackson/core/a;->d:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/fasterxml/jackson/core/a;->d:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    sget-object v0, Lcom/fasterxml/jackson/core/b;->b:Lcom/fasterxml/jackson/core/a;

    .line 15
    .line 16
    iget-object v1, v0, Lcom/fasterxml/jackson/core/a;->d:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    return-object v0

    .line 25
    :cond_1
    sget-object v0, Lcom/fasterxml/jackson/core/b;->c:Lcom/fasterxml/jackson/core/a;

    .line 26
    .line 27
    iget-object v1, v0, Lcom/fasterxml/jackson/core/a;->d:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    return-object v0

    .line 36
    :cond_2
    sget-object v0, Lcom/fasterxml/jackson/core/b;->d:Lcom/fasterxml/jackson/core/a;

    .line 37
    .line 38
    iget-object v1, v0, Lcom/fasterxml/jackson/core/a;->d:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_3

    .line 45
    .line 46
    return-object v0

    .line 47
    :cond_3
    if-nez p0, :cond_4

    .line 48
    .line 49
    const-string p0, "<null>"

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_4
    const-string v0, "\'"

    .line 53
    .line 54
    invoke-static {v0, p0, v0}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    :goto_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 59
    .line 60
    const-string v1, "No Base64Variant with name "

    .line 61
    .line 62
    invoke-static {v1, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/fasterxml/jackson/core/a;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
