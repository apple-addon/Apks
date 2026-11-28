.class public abstract LGb/f;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final A:I = 0x0

.field public static final B:I = 0x7

.field public static final C:I = 0x1

.field public static final D:I = 0x2

.field public static final E:I = 0x4

.field public static final F:I = 0x5

.field public static final G:I = 0x6

.field public static final H:I = 0x7

.field public static final I:I = 0x200001

.field public static final J:I = 0x210001

.field public static final K:I = 0x20

.field public static final L:I = 0x21

.field public static final M:I = 0x1

.field public static final N:I = 0x1

.field public static final O:I = 0x2

.field public static final P:I = 0xa

.field public static final Q:I = 0xc

.field public static final R:I = 0x2

.field public static final S:I = 0x4

.field public static final T:I = 0x6

.field public static final U:I = 0x8

.field public static final V:I = 0xa


# instance fields
.field public a:I

.field public b:[LGb/g;

.field public c:I

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:I

.field public i:I

.field public j:Z

.field public k:Z

.field public l:Z

.field public m:Z

.field public n:Z

.field public o:Z

.field public p:Z

.field public q:LGb/b;

.field public r:LGb/b;

.field public s:I

.field public t:I

.field public u:I

.field public v:I

.field public w:I

.field public x:I

.field public y:Ljava/net/InetAddress;

.field public z:Ldb/i;


# direct methods
.method public constructor <init>(Ldb/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LGb/f;->z:Ldb/i;

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, LGb/f;->n:Z

    .line 8
    .line 9
    iput-boolean p1, p0, LGb/f;->p:Z

    .line 10
    .line 11
    iput p1, p0, LGb/f;->f:I

    .line 12
    .line 13
    iput p1, p0, LGb/f;->t:I

    .line 14
    .line 15
    return-void
.end method

.method public static c([BI)I
    .locals 1

    .line 1
    aget-byte v0, p0, p1

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0xff

    .line 4
    .line 5
    shl-int/lit8 v0, v0, 0x8

    .line 6
    .line 7
    add-int/lit8 p1, p1, 0x1

    .line 8
    .line 9
    aget-byte p0, p0, p1

    .line 10
    .line 11
    and-int/lit16 p0, p0, 0xff

    .line 12
    .line 13
    add-int/2addr v0, p0

    .line 14
    return v0
.end method

.method public static d([BI)I
    .locals 2

    .line 1
    aget-byte v0, p0, p1

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0xff

    .line 4
    .line 5
    shl-int/lit8 v0, v0, 0x18

    .line 6
    .line 7
    add-int/lit8 v1, p1, 0x1

    .line 8
    .line 9
    aget-byte v1, p0, v1

    .line 10
    .line 11
    and-int/lit16 v1, v1, 0xff

    .line 12
    .line 13
    shl-int/lit8 v1, v1, 0x10

    .line 14
    .line 15
    add-int/2addr v0, v1

    .line 16
    add-int/lit8 v1, p1, 0x2

    .line 17
    .line 18
    aget-byte v1, p0, v1

    .line 19
    .line 20
    and-int/lit16 v1, v1, 0xff

    .line 21
    .line 22
    shl-int/lit8 v1, v1, 0x8

    .line 23
    .line 24
    add-int/2addr v0, v1

    .line 25
    add-int/lit8 p1, p1, 0x3

    .line 26
    .line 27
    aget-byte p0, p0, p1

    .line 28
    .line 29
    and-int/lit16 p0, p0, 0xff

    .line 30
    .line 31
    add-int/2addr v0, p0

    .line 32
    return v0
.end method

.method public static e([BI)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, LGb/f;->c([BI)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static l(I[BI)V
    .locals 2

    .line 1
    add-int/lit8 v0, p2, 0x1

    .line 2
    .line 3
    shr-int/lit8 v1, p0, 0x8

    .line 4
    .line 5
    and-int/lit16 v1, v1, 0xff

    .line 6
    .line 7
    int-to-byte v1, v1

    .line 8
    aput-byte v1, p1, p2

    .line 9
    .line 10
    and-int/lit16 p0, p0, 0xff

    .line 11
    .line 12
    int-to-byte p0, p0

    .line 13
    aput-byte p0, p1, v0

    .line 14
    .line 15
    return-void
.end method

.method public static m(I[BI)V
    .locals 3

    .line 1
    add-int/lit8 v0, p2, 0x1

    .line 2
    .line 3
    shr-int/lit8 v1, p0, 0x18

    .line 4
    .line 5
    and-int/lit16 v1, v1, 0xff

    .line 6
    .line 7
    int-to-byte v1, v1

    .line 8
    aput-byte v1, p1, p2

    .line 9
    .line 10
    add-int/lit8 v1, p2, 0x2

    .line 11
    .line 12
    shr-int/lit8 v2, p0, 0x10

    .line 13
    .line 14
    and-int/lit16 v2, v2, 0xff

    .line 15
    .line 16
    int-to-byte v2, v2

    .line 17
    aput-byte v2, p1, v0

    .line 18
    .line 19
    add-int/lit8 p2, p2, 0x3

    .line 20
    .line 21
    shr-int/lit8 v0, p0, 0x8

    .line 22
    .line 23
    and-int/lit16 v0, v0, 0xff

    .line 24
    .line 25
    int-to-byte v0, v0

    .line 26
    aput-byte v0, p1, v1

    .line 27
    .line 28
    and-int/lit16 p0, p0, 0xff

    .line 29
    .line 30
    int-to-byte p0, p0

    .line 31
    aput-byte p0, p1, p2

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public abstract a([BI)I
.end method

.method public b([BI)I
    .locals 4

    .line 1
    invoke-static {p1, p2}, LGb/f;->c([BI)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, LGb/f;->c:I

    .line 6
    .line 7
    add-int/lit8 v0, p2, 0x2

    .line 8
    .line 9
    aget-byte v0, p1, v0

    .line 10
    .line 11
    and-int/lit16 v1, v0, 0x80

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v1, 0x1

    .line 20
    :goto_0
    iput-boolean v1, p0, LGb/f;->k:Z

    .line 21
    .line 22
    and-int/lit8 v1, v0, 0x78

    .line 23
    .line 24
    shr-int/lit8 v1, v1, 0x3

    .line 25
    .line 26
    iput v1, p0, LGb/f;->d:I

    .line 27
    .line 28
    and-int/lit8 v1, v0, 0x4

    .line 29
    .line 30
    if-nez v1, :cond_1

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    const/4 v1, 0x1

    .line 35
    :goto_1
    iput-boolean v1, p0, LGb/f;->l:Z

    .line 36
    .line 37
    and-int/lit8 v1, v0, 0x2

    .line 38
    .line 39
    if-nez v1, :cond_2

    .line 40
    .line 41
    const/4 v1, 0x0

    .line 42
    goto :goto_2

    .line 43
    :cond_2
    const/4 v1, 0x1

    .line 44
    :goto_2
    iput-boolean v1, p0, LGb/f;->m:Z

    .line 45
    .line 46
    and-int/2addr v0, v3

    .line 47
    if-nez v0, :cond_3

    .line 48
    .line 49
    const/4 v0, 0x0

    .line 50
    goto :goto_3

    .line 51
    :cond_3
    const/4 v0, 0x1

    .line 52
    :goto_3
    iput-boolean v0, p0, LGb/f;->n:Z

    .line 53
    .line 54
    add-int/lit8 v0, p2, 0x3

    .line 55
    .line 56
    aget-byte v0, p1, v0

    .line 57
    .line 58
    and-int/lit16 v1, v0, 0x80

    .line 59
    .line 60
    if-nez v1, :cond_4

    .line 61
    .line 62
    const/4 v1, 0x0

    .line 63
    goto :goto_4

    .line 64
    :cond_4
    const/4 v1, 0x1

    .line 65
    :goto_4
    iput-boolean v1, p0, LGb/f;->o:Z

    .line 66
    .line 67
    and-int/lit8 v1, v0, 0x10

    .line 68
    .line 69
    if-nez v1, :cond_5

    .line 70
    .line 71
    goto :goto_5

    .line 72
    :cond_5
    const/4 v2, 0x1

    .line 73
    :goto_5
    iput-boolean v2, p0, LGb/f;->p:Z

    .line 74
    .line 75
    and-int/lit8 v0, v0, 0xf

    .line 76
    .line 77
    iput v0, p0, LGb/f;->e:I

    .line 78
    .line 79
    add-int/lit8 v0, p2, 0x4

    .line 80
    .line 81
    invoke-static {p1, v0}, LGb/f;->c([BI)I

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    iput v0, p0, LGb/f;->f:I

    .line 86
    .line 87
    add-int/lit8 v0, p2, 0x6

    .line 88
    .line 89
    invoke-static {p1, v0}, LGb/f;->c([BI)I

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    iput v0, p0, LGb/f;->g:I

    .line 94
    .line 95
    add-int/lit8 v0, p2, 0x8

    .line 96
    .line 97
    invoke-static {p1, v0}, LGb/f;->c([BI)I

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    iput v0, p0, LGb/f;->h:I

    .line 102
    .line 103
    add-int/lit8 p2, p2, 0xa

    .line 104
    .line 105
    invoke-static {p1, p2}, LGb/f;->c([BI)I

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    iput p1, p0, LGb/f;->i:I

    .line 110
    .line 111
    const/16 p1, 0xc

    .line 112
    .line 113
    return p1
.end method

.method public f([BI)I
    .locals 2

    .line 1
    iget-object v0, p0, LGb/f;->q:LGb/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LGb/b;->d([BI)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/2addr v0, p2

    .line 8
    invoke-static {p1, v0}, LGb/f;->c([BI)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    iput v1, p0, LGb/f;->s:I

    .line 13
    .line 14
    add-int/lit8 v1, v0, 0x2

    .line 15
    .line 16
    invoke-static {p1, v1}, LGb/f;->c([BI)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    iput p1, p0, LGb/f;->t:I

    .line 21
    .line 22
    add-int/lit8 v0, v0, 0x4

    .line 23
    .line 24
    sub-int/2addr v0, p2

    .line 25
    return v0
.end method

.method public abstract g([BI)I
.end method

.method public h([BI)I
    .locals 3

    .line 1
    aget-byte v0, p1, p2

    .line 2
    .line 3
    const/16 v1, 0xc0

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, LGb/f;->q:LGb/b;

    .line 9
    .line 10
    iput-object v0, p0, LGb/f;->r:LGb/b;

    .line 11
    .line 12
    add-int/lit8 v0, p2, 0x2

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, LGb/f;->r:LGb/b;

    .line 16
    .line 17
    invoke-virtual {v0, p1, p2}, LGb/b;->d([BI)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    add-int/2addr v0, p2

    .line 22
    :goto_0
    invoke-static {p1, v0}, LGb/f;->c([BI)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    iput v1, p0, LGb/f;->u:I

    .line 27
    .line 28
    add-int/lit8 v1, v0, 0x2

    .line 29
    .line 30
    invoke-static {p1, v1}, LGb/f;->c([BI)I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    iput v1, p0, LGb/f;->v:I

    .line 35
    .line 36
    add-int/lit8 v1, v0, 0x4

    .line 37
    .line 38
    invoke-static {p1, v1}, LGb/f;->d([BI)I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    iput v1, p0, LGb/f;->w:I

    .line 43
    .line 44
    add-int/lit8 v1, v0, 0x8

    .line 45
    .line 46
    invoke-static {p1, v1}, LGb/f;->c([BI)I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    iput v1, p0, LGb/f;->x:I

    .line 51
    .line 52
    add-int/lit8 v0, v0, 0xa

    .line 53
    .line 54
    div-int/lit8 v2, v1, 0x6

    .line 55
    .line 56
    new-array v2, v2, [LGb/g;

    .line 57
    .line 58
    iput-object v2, p0, LGb/f;->b:[LGb/g;

    .line 59
    .line 60
    add-int/2addr v1, v0

    .line 61
    const/4 v2, 0x0

    .line 62
    :goto_1
    iput v2, p0, LGb/f;->a:I

    .line 63
    .line 64
    if-ge v0, v1, :cond_1

    .line 65
    .line 66
    invoke-virtual {p0, p1, v0}, LGb/f;->g([BI)I

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    add-int/2addr v0, v2

    .line 71
    iget v2, p0, LGb/f;->a:I

    .line 72
    .line 73
    add-int/lit8 v2, v2, 0x1

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_1
    sub-int/2addr v0, p2

    .line 77
    return v0
.end method

.method public i([BI)I
    .locals 1

    .line 1
    invoke-virtual {p0, p1, p2}, LGb/f;->b([BI)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/2addr v0, p2

    .line 6
    invoke-virtual {p0, p1, v0}, LGb/f;->a([BI)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    add-int/2addr v0, p1

    .line 11
    sub-int/2addr v0, p2

    .line 12
    return v0
.end method

.method public abstract j([BI)I
.end method

.method public k([BI)I
    .locals 5

    .line 1
    iget v0, p0, LGb/f;->c:I

    .line 2
    .line 3
    invoke-static {v0, p1, p2}, LGb/f;->l(I[BI)V

    .line 4
    .line 5
    .line 6
    add-int/lit8 v0, p2, 0x2

    .line 7
    .line 8
    iget-boolean v1, p0, LGb/f;->k:Z

    .line 9
    .line 10
    const/16 v2, 0x80

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    const/16 v1, 0x80

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v1, 0x0

    .line 19
    :goto_0
    iget v4, p0, LGb/f;->d:I

    .line 20
    .line 21
    shl-int/lit8 v4, v4, 0x3

    .line 22
    .line 23
    and-int/lit8 v4, v4, 0x78

    .line 24
    .line 25
    add-int/2addr v1, v4

    .line 26
    iget-boolean v4, p0, LGb/f;->l:Z

    .line 27
    .line 28
    if-eqz v4, :cond_1

    .line 29
    .line 30
    const/4 v4, 0x4

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    const/4 v4, 0x0

    .line 33
    :goto_1
    add-int/2addr v1, v4

    .line 34
    iget-boolean v4, p0, LGb/f;->m:Z

    .line 35
    .line 36
    if-eqz v4, :cond_2

    .line 37
    .line 38
    const/4 v4, 0x2

    .line 39
    goto :goto_2

    .line 40
    :cond_2
    const/4 v4, 0x0

    .line 41
    :goto_2
    add-int/2addr v1, v4

    .line 42
    iget-boolean v4, p0, LGb/f;->n:Z

    .line 43
    .line 44
    add-int/2addr v1, v4

    .line 45
    int-to-byte v1, v1

    .line 46
    aput-byte v1, p1, v0

    .line 47
    .line 48
    add-int/lit8 v0, p2, 0x3

    .line 49
    .line 50
    iget-boolean v1, p0, LGb/f;->o:Z

    .line 51
    .line 52
    if-eqz v1, :cond_3

    .line 53
    .line 54
    goto :goto_3

    .line 55
    :cond_3
    const/4 v2, 0x0

    .line 56
    :goto_3
    iget-boolean v1, p0, LGb/f;->p:Z

    .line 57
    .line 58
    if-eqz v1, :cond_4

    .line 59
    .line 60
    const/16 v3, 0x10

    .line 61
    .line 62
    :cond_4
    add-int/2addr v2, v3

    .line 63
    iget v1, p0, LGb/f;->e:I

    .line 64
    .line 65
    and-int/lit8 v1, v1, 0xf

    .line 66
    .line 67
    add-int/2addr v2, v1

    .line 68
    int-to-byte v1, v2

    .line 69
    aput-byte v1, p1, v0

    .line 70
    .line 71
    iget v0, p0, LGb/f;->f:I

    .line 72
    .line 73
    add-int/lit8 v1, p2, 0x4

    .line 74
    .line 75
    invoke-static {v0, p1, v1}, LGb/f;->l(I[BI)V

    .line 76
    .line 77
    .line 78
    iget v0, p0, LGb/f;->g:I

    .line 79
    .line 80
    add-int/lit8 v1, p2, 0x6

    .line 81
    .line 82
    invoke-static {v0, p1, v1}, LGb/f;->l(I[BI)V

    .line 83
    .line 84
    .line 85
    iget v0, p0, LGb/f;->h:I

    .line 86
    .line 87
    add-int/lit8 v1, p2, 0x8

    .line 88
    .line 89
    invoke-static {v0, p1, v1}, LGb/f;->l(I[BI)V

    .line 90
    .line 91
    .line 92
    iget v0, p0, LGb/f;->i:I

    .line 93
    .line 94
    add-int/lit8 p2, p2, 0xa

    .line 95
    .line 96
    invoke-static {v0, p1, p2}, LGb/f;->l(I[BI)V

    .line 97
    .line 98
    .line 99
    const/16 p1, 0xc

    .line 100
    .line 101
    return p1
.end method

.method public n([BI)I
    .locals 3

    .line 1
    iget-object v0, p0, LGb/f;->q:LGb/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LGb/b;->f([BI)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/2addr v0, p2

    .line 8
    iget v1, p0, LGb/f;->s:I

    .line 9
    .line 10
    invoke-static {v1, p1, v0}, LGb/f;->l(I[BI)V

    .line 11
    .line 12
    .line 13
    add-int/lit8 v1, v0, 0x2

    .line 14
    .line 15
    iget v2, p0, LGb/f;->t:I

    .line 16
    .line 17
    invoke-static {v2, p1, v1}, LGb/f;->l(I[BI)V

    .line 18
    .line 19
    .line 20
    add-int/lit8 v0, v0, 0x4

    .line 21
    .line 22
    sub-int/2addr v0, p2

    .line 23
    return v0
.end method

.method public abstract o([BI)I
.end method

.method public p([BI)I
    .locals 3

    .line 1
    iget-object v0, p0, LGb/f;->r:LGb/b;

    .line 2
    .line 3
    iget-object v1, p0, LGb/f;->q:LGb/b;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    add-int/lit8 v0, p2, 0x1

    .line 8
    .line 9
    const/16 v1, -0x40

    .line 10
    .line 11
    aput-byte v1, p1, p2

    .line 12
    .line 13
    add-int/lit8 v1, p2, 0x2

    .line 14
    .line 15
    const/16 v2, 0xc

    .line 16
    .line 17
    aput-byte v2, p1, v0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {v0, p1, p2}, LGb/b;->f([BI)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    add-int v1, p2, v0

    .line 25
    .line 26
    :goto_0
    iget v0, p0, LGb/f;->u:I

    .line 27
    .line 28
    invoke-static {v0, p1, v1}, LGb/f;->l(I[BI)V

    .line 29
    .line 30
    .line 31
    add-int/lit8 v0, v1, 0x2

    .line 32
    .line 33
    iget v2, p0, LGb/f;->v:I

    .line 34
    .line 35
    invoke-static {v2, p1, v0}, LGb/f;->l(I[BI)V

    .line 36
    .line 37
    .line 38
    add-int/lit8 v0, v1, 0x4

    .line 39
    .line 40
    iget v2, p0, LGb/f;->w:I

    .line 41
    .line 42
    invoke-static {v2, p1, v0}, LGb/f;->m(I[BI)V

    .line 43
    .line 44
    .line 45
    add-int/lit8 v0, v1, 0x8

    .line 46
    .line 47
    add-int/lit8 v1, v1, 0xa

    .line 48
    .line 49
    invoke-virtual {p0, p1, v1}, LGb/f;->o([BI)I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    iput v1, p0, LGb/f;->x:I

    .line 54
    .line 55
    invoke-static {v1, p1, v0}, LGb/f;->l(I[BI)V

    .line 56
    .line 57
    .line 58
    iget p1, p0, LGb/f;->x:I

    .line 59
    .line 60
    add-int/lit8 p1, p1, 0x2

    .line 61
    .line 62
    add-int/2addr v0, p1

    .line 63
    sub-int/2addr v0, p2

    .line 64
    return v0
.end method

.method public q([BI)I
    .locals 1

    .line 1
    invoke-virtual {p0, p1, p2}, LGb/f;->k([BI)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/2addr v0, p2

    .line 6
    invoke-virtual {p0, p1, v0}, LGb/f;->j([BI)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    add-int/2addr v0, p1

    .line 11
    sub-int/2addr v0, p2

    .line 12
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 12

    .line 1
    iget v0, p0, LGb/f;->d:I

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    invoke-static {v0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const-string v0, "WACK"

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    const-string v0, "QUERY"

    .line 17
    .line 18
    :goto_0
    iget v2, p0, LGb/f;->e:I

    .line 19
    .line 20
    const/4 v3, 0x2

    .line 21
    const-string v4, "0x"

    .line 22
    .line 23
    const/4 v5, 0x4

    .line 24
    const/4 v6, 0x1

    .line 25
    if-eq v2, v6, :cond_7

    .line 26
    .line 27
    if-eq v2, v3, :cond_6

    .line 28
    .line 29
    if-eq v2, v5, :cond_5

    .line 30
    .line 31
    const/4 v7, 0x5

    .line 32
    if-eq v2, v7, :cond_4

    .line 33
    .line 34
    const/4 v7, 0x6

    .line 35
    if-eq v2, v7, :cond_3

    .line 36
    .line 37
    if-eq v2, v1, :cond_2

    .line 38
    .line 39
    new-instance v1, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    iget v2, p0, LGb/f;->e:I

    .line 48
    .line 49
    invoke-static {v2, v6}, LNb/e;->c(II)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    goto :goto_1

    .line 61
    :cond_2
    const-string v1, "CFT_ERR"

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_3
    const-string v1, "ACT_ERR"

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_4
    const-string v1, "RFS_ERR"

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_5
    const-string v1, "IMP_ERR"

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_6
    const-string v1, "SRV_ERR"

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_7
    const-string v1, "FMT_ERR"

    .line 77
    .line 78
    :goto_1
    iget v2, p0, LGb/f;->s:I

    .line 79
    .line 80
    const-string v7, "NB"

    .line 81
    .line 82
    const-string v8, "NBSTAT"

    .line 83
    .line 84
    const/16 v9, 0x21

    .line 85
    .line 86
    const/16 v10, 0x20

    .line 87
    .line 88
    if-eq v2, v10, :cond_9

    .line 89
    .line 90
    if-eq v2, v9, :cond_8

    .line 91
    .line 92
    new-instance v2, Ljava/lang/StringBuilder;

    .line 93
    .line 94
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    iget v11, p0, LGb/f;->s:I

    .line 101
    .line 102
    invoke-static {v11, v5}, LNb/e;->c(II)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v11

    .line 106
    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    goto :goto_2

    .line 114
    :cond_8
    move-object v2, v8

    .line 115
    goto :goto_2

    .line 116
    :cond_9
    move-object v2, v7

    .line 117
    :goto_2
    iget v11, p0, LGb/f;->u:I

    .line 118
    .line 119
    if-eq v11, v6, :cond_d

    .line 120
    .line 121
    if-eq v11, v3, :cond_c

    .line 122
    .line 123
    const/16 v3, 0xa

    .line 124
    .line 125
    if-eq v11, v3, :cond_b

    .line 126
    .line 127
    if-eq v11, v10, :cond_e

    .line 128
    .line 129
    if-eq v11, v9, :cond_a

    .line 130
    .line 131
    new-instance v3, Ljava/lang/StringBuilder;

    .line 132
    .line 133
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    iget v7, p0, LGb/f;->u:I

    .line 140
    .line 141
    invoke-static {v7, v5}, LNb/e;->c(II)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v7

    .line 145
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v7

    .line 152
    goto :goto_3

    .line 153
    :cond_a
    move-object v7, v8

    .line 154
    goto :goto_3

    .line 155
    :cond_b
    const-string v7, "NULL"

    .line 156
    .line 157
    goto :goto_3

    .line 158
    :cond_c
    const-string v7, "NS"

    .line 159
    .line 160
    goto :goto_3

    .line 161
    :cond_d
    const-string v7, "A"

    .line 162
    .line 163
    :cond_e
    :goto_3
    new-instance v3, Ljava/lang/String;

    .line 164
    .line 165
    new-instance v8, Ljava/lang/StringBuilder;

    .line 166
    .line 167
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 168
    .line 169
    .line 170
    const-string v9, "nameTrnId="

    .line 171
    .line 172
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    iget v9, p0, LGb/f;->c:I

    .line 176
    .line 177
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    const-string v9, ",isResponse="

    .line 181
    .line 182
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    iget-boolean v9, p0, LGb/f;->k:Z

    .line 186
    .line 187
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    const-string v9, ",opCode="

    .line 191
    .line 192
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    const-string v0, ",isAuthAnswer="

    .line 199
    .line 200
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    iget-boolean v0, p0, LGb/f;->l:Z

    .line 204
    .line 205
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    const-string v0, ",isTruncated="

    .line 209
    .line 210
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 211
    .line 212
    .line 213
    iget-boolean v0, p0, LGb/f;->m:Z

    .line 214
    .line 215
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    const-string v0, ",isRecurAvailable="

    .line 219
    .line 220
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 221
    .line 222
    .line 223
    iget-boolean v0, p0, LGb/f;->o:Z

    .line 224
    .line 225
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 226
    .line 227
    .line 228
    const-string v0, ",isRecurDesired="

    .line 229
    .line 230
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    iget-boolean v0, p0, LGb/f;->n:Z

    .line 234
    .line 235
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    const-string v0, ",isBroadcast="

    .line 239
    .line 240
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 241
    .line 242
    .line 243
    iget-boolean v0, p0, LGb/f;->p:Z

    .line 244
    .line 245
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 246
    .line 247
    .line 248
    const-string v0, ",resultCode="

    .line 249
    .line 250
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 251
    .line 252
    .line 253
    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 254
    .line 255
    .line 256
    const-string v0, ",questionCount="

    .line 257
    .line 258
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 259
    .line 260
    .line 261
    iget v0, p0, LGb/f;->f:I

    .line 262
    .line 263
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 264
    .line 265
    .line 266
    const-string v0, ",answerCount="

    .line 267
    .line 268
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 269
    .line 270
    .line 271
    iget v0, p0, LGb/f;->g:I

    .line 272
    .line 273
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 274
    .line 275
    .line 276
    const-string v0, ",authorityCount="

    .line 277
    .line 278
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 279
    .line 280
    .line 281
    iget v0, p0, LGb/f;->h:I

    .line 282
    .line 283
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 284
    .line 285
    .line 286
    const-string v0, ",additionalCount="

    .line 287
    .line 288
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 289
    .line 290
    .line 291
    iget v0, p0, LGb/f;->i:I

    .line 292
    .line 293
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 294
    .line 295
    .line 296
    const-string v0, ",questionName="

    .line 297
    .line 298
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 299
    .line 300
    .line 301
    iget-object v0, p0, LGb/f;->q:LGb/b;

    .line 302
    .line 303
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 304
    .line 305
    .line 306
    const-string v0, ",questionType="

    .line 307
    .line 308
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 309
    .line 310
    .line 311
    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 312
    .line 313
    .line 314
    const-string v0, ",questionClass="

    .line 315
    .line 316
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 317
    .line 318
    .line 319
    iget v0, p0, LGb/f;->t:I

    .line 320
    .line 321
    const-string v1, "IN"

    .line 322
    .line 323
    if-ne v0, v6, :cond_f

    .line 324
    .line 325
    move-object v0, v1

    .line 326
    goto :goto_4

    .line 327
    :cond_f
    new-instance v0, Ljava/lang/StringBuilder;

    .line 328
    .line 329
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 330
    .line 331
    .line 332
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 333
    .line 334
    .line 335
    iget v2, p0, LGb/f;->t:I

    .line 336
    .line 337
    invoke-static {v2, v5}, LNb/e;->c(II)Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object v2

    .line 341
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 342
    .line 343
    .line 344
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v0

    .line 348
    :goto_4
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 349
    .line 350
    .line 351
    const-string v0, ",recordName="

    .line 352
    .line 353
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 354
    .line 355
    .line 356
    iget-object v0, p0, LGb/f;->r:LGb/b;

    .line 357
    .line 358
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 359
    .line 360
    .line 361
    const-string v0, ",recordType="

    .line 362
    .line 363
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 364
    .line 365
    .line 366
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 367
    .line 368
    .line 369
    const-string v0, ",recordClass="

    .line 370
    .line 371
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 372
    .line 373
    .line 374
    iget v0, p0, LGb/f;->v:I

    .line 375
    .line 376
    if-ne v0, v6, :cond_10

    .line 377
    .line 378
    goto :goto_5

    .line 379
    :cond_10
    new-instance v0, Ljava/lang/StringBuilder;

    .line 380
    .line 381
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 382
    .line 383
    .line 384
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 385
    .line 386
    .line 387
    iget v1, p0, LGb/f;->v:I

    .line 388
    .line 389
    invoke-static {v1, v5}, LNb/e;->c(II)Ljava/lang/String;

    .line 390
    .line 391
    .line 392
    move-result-object v1

    .line 393
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 394
    .line 395
    .line 396
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 397
    .line 398
    .line 399
    move-result-object v1

    .line 400
    :goto_5
    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 401
    .line 402
    .line 403
    const-string v0, ",ttl="

    .line 404
    .line 405
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 406
    .line 407
    .line 408
    iget v0, p0, LGb/f;->w:I

    .line 409
    .line 410
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 411
    .line 412
    .line 413
    const-string v0, ",rDataLength="

    .line 414
    .line 415
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 416
    .line 417
    .line 418
    iget v0, p0, LGb/f;->x:I

    .line 419
    .line 420
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 421
    .line 422
    .line 423
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 424
    .line 425
    .line 426
    move-result-object v0

    .line 427
    invoke-direct {v3, v0}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 428
    .line 429
    .line 430
    return-object v3
.end method
