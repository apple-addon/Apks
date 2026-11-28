.class public abstract LVb/f;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final A:I = 0x7

.field public static final B:I = 0x1

.field public static final C:I = 0x2

.field public static final D:I = 0x4

.field public static final E:I = 0x5

.field public static final F:I = 0x6

.field public static final G:I = 0x7

.field public static final H:I = 0x200001

.field public static final I:I = 0x210001

.field public static final J:I = 0x20

.field public static final K:I = 0x21

.field public static final L:I = 0x1

.field public static final M:I = 0x1

.field public static final N:I = 0x2

.field public static final O:I = 0xa

.field public static final P:I = 0xc

.field public static final Q:I = 0x2

.field public static final R:I = 0x4

.field public static final S:I = 0x6

.field public static final T:I = 0x8

.field public static final U:I = 0xa

.field public static final z:I


# instance fields
.field public a:I

.field public b:[LVb/g;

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

.field public q:LVb/b;

.field public r:LVb/b;

.field public s:I

.field public t:I

.field public u:I

.field public v:I

.field public w:I

.field public x:I

.field public y:Ljava/net/InetAddress;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, LVb/f;->n:Z

    .line 6
    .line 7
    iput-boolean v0, p0, LVb/f;->p:Z

    .line 8
    .line 9
    iput v0, p0, LVb/f;->f:I

    .line 10
    .line 11
    iput v0, p0, LVb/f;->t:I

    .line 12
    .line 13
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
    invoke-static {p0, p1}, LVb/f;->c([BI)I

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
    invoke-static {p1, p2}, LVb/f;->c([BI)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, LVb/f;->c:I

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
    iput-boolean v1, p0, LVb/f;->k:Z

    .line 21
    .line 22
    and-int/lit8 v1, v0, 0x78

    .line 23
    .line 24
    shr-int/lit8 v1, v1, 0x3

    .line 25
    .line 26
    iput v1, p0, LVb/f;->d:I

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
    iput-boolean v1, p0, LVb/f;->l:Z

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
    iput-boolean v1, p0, LVb/f;->m:Z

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
    iput-boolean v0, p0, LVb/f;->n:Z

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
    iput-boolean v1, p0, LVb/f;->o:Z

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
    iput-boolean v2, p0, LVb/f;->p:Z

    .line 74
    .line 75
    and-int/lit8 v0, v0, 0xf

    .line 76
    .line 77
    iput v0, p0, LVb/f;->e:I

    .line 78
    .line 79
    add-int/lit8 v0, p2, 0x4

    .line 80
    .line 81
    invoke-static {p1, v0}, LVb/f;->c([BI)I

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    iput v0, p0, LVb/f;->f:I

    .line 86
    .line 87
    add-int/lit8 v0, p2, 0x6

    .line 88
    .line 89
    invoke-static {p1, v0}, LVb/f;->c([BI)I

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    iput v0, p0, LVb/f;->g:I

    .line 94
    .line 95
    add-int/lit8 v0, p2, 0x8

    .line 96
    .line 97
    invoke-static {p1, v0}, LVb/f;->c([BI)I

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    iput v0, p0, LVb/f;->h:I

    .line 102
    .line 103
    add-int/lit8 p2, p2, 0xa

    .line 104
    .line 105
    invoke-static {p1, p2}, LVb/f;->c([BI)I

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    iput p1, p0, LVb/f;->i:I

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
    iget-object v0, p0, LVb/f;->q:LVb/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LVb/b;->b([BI)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/2addr v0, p2

    .line 8
    invoke-static {p1, v0}, LVb/f;->c([BI)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    iput v1, p0, LVb/f;->s:I

    .line 13
    .line 14
    add-int/lit8 v1, v0, 0x2

    .line 15
    .line 16
    invoke-static {p1, v1}, LVb/f;->c([BI)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    iput p1, p0, LVb/f;->t:I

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
    iget-object v0, p0, LVb/f;->q:LVb/b;

    .line 9
    .line 10
    iput-object v0, p0, LVb/f;->r:LVb/b;

    .line 11
    .line 12
    add-int/lit8 v0, p2, 0x2

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, LVb/f;->r:LVb/b;

    .line 16
    .line 17
    invoke-virtual {v0, p1, p2}, LVb/b;->b([BI)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    add-int/2addr v0, p2

    .line 22
    :goto_0
    invoke-static {p1, v0}, LVb/f;->c([BI)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    iput v1, p0, LVb/f;->u:I

    .line 27
    .line 28
    add-int/lit8 v1, v0, 0x2

    .line 29
    .line 30
    invoke-static {p1, v1}, LVb/f;->c([BI)I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    iput v1, p0, LVb/f;->v:I

    .line 35
    .line 36
    add-int/lit8 v1, v0, 0x4

    .line 37
    .line 38
    invoke-static {p1, v1}, LVb/f;->d([BI)I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    iput v1, p0, LVb/f;->w:I

    .line 43
    .line 44
    add-int/lit8 v1, v0, 0x8

    .line 45
    .line 46
    invoke-static {p1, v1}, LVb/f;->c([BI)I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    iput v1, p0, LVb/f;->x:I

    .line 51
    .line 52
    add-int/lit8 v0, v0, 0xa

    .line 53
    .line 54
    div-int/lit8 v2, v1, 0x6

    .line 55
    .line 56
    new-array v2, v2, [LVb/g;

    .line 57
    .line 58
    iput-object v2, p0, LVb/f;->b:[LVb/g;

    .line 59
    .line 60
    add-int/2addr v1, v0

    .line 61
    const/4 v2, 0x0

    .line 62
    :goto_1
    iput v2, p0, LVb/f;->a:I

    .line 63
    .line 64
    if-ge v0, v1, :cond_1

    .line 65
    .line 66
    invoke-virtual {p0, p1, v0}, LVb/f;->g([BI)I

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    add-int/2addr v0, v2

    .line 71
    iget v2, p0, LVb/f;->a:I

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
    invoke-virtual {p0, p1, p2}, LVb/f;->b([BI)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/2addr v0, p2

    .line 6
    invoke-virtual {p0, p1, v0}, LVb/f;->a([BI)I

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
    iget v0, p0, LVb/f;->c:I

    .line 2
    .line 3
    invoke-static {v0, p1, p2}, LVb/f;->l(I[BI)V

    .line 4
    .line 5
    .line 6
    add-int/lit8 v0, p2, 0x2

    .line 7
    .line 8
    iget-boolean v1, p0, LVb/f;->k:Z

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
    iget v4, p0, LVb/f;->d:I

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
    iget-boolean v4, p0, LVb/f;->l:Z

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
    iget-boolean v4, p0, LVb/f;->m:Z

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
    iget-boolean v4, p0, LVb/f;->n:Z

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
    iget-boolean v1, p0, LVb/f;->o:Z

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
    iget-boolean v1, p0, LVb/f;->p:Z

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
    iget v1, p0, LVb/f;->e:I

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
    iget v0, p0, LVb/f;->f:I

    .line 72
    .line 73
    add-int/lit8 v1, p2, 0x4

    .line 74
    .line 75
    invoke-static {v0, p1, v1}, LVb/f;->l(I[BI)V

    .line 76
    .line 77
    .line 78
    iget v0, p0, LVb/f;->g:I

    .line 79
    .line 80
    add-int/lit8 v1, p2, 0x6

    .line 81
    .line 82
    invoke-static {v0, p1, v1}, LVb/f;->l(I[BI)V

    .line 83
    .line 84
    .line 85
    iget v0, p0, LVb/f;->h:I

    .line 86
    .line 87
    add-int/lit8 v1, p2, 0x8

    .line 88
    .line 89
    invoke-static {v0, p1, v1}, LVb/f;->l(I[BI)V

    .line 90
    .line 91
    .line 92
    iget v0, p0, LVb/f;->i:I

    .line 93
    .line 94
    add-int/lit8 p2, p2, 0xa

    .line 95
    .line 96
    invoke-static {v0, p1, p2}, LVb/f;->l(I[BI)V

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
    iget-object v0, p0, LVb/f;->q:LVb/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LVb/b;->d([BI)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/2addr v0, p2

    .line 8
    iget v1, p0, LVb/f;->s:I

    .line 9
    .line 10
    invoke-static {v1, p1, v0}, LVb/f;->l(I[BI)V

    .line 11
    .line 12
    .line 13
    add-int/lit8 v1, v0, 0x2

    .line 14
    .line 15
    iget v2, p0, LVb/f;->t:I

    .line 16
    .line 17
    invoke-static {v2, p1, v1}, LVb/f;->l(I[BI)V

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
    iget-object v0, p0, LVb/f;->r:LVb/b;

    .line 2
    .line 3
    iget-object v1, p0, LVb/f;->q:LVb/b;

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
    invoke-virtual {v0, p1, p2}, LVb/b;->d([BI)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    add-int v1, p2, v0

    .line 25
    .line 26
    :goto_0
    iget v0, p0, LVb/f;->u:I

    .line 27
    .line 28
    invoke-static {v0, p1, v1}, LVb/f;->l(I[BI)V

    .line 29
    .line 30
    .line 31
    add-int/lit8 v0, v1, 0x2

    .line 32
    .line 33
    iget v2, p0, LVb/f;->v:I

    .line 34
    .line 35
    invoke-static {v2, p1, v0}, LVb/f;->l(I[BI)V

    .line 36
    .line 37
    .line 38
    add-int/lit8 v0, v1, 0x4

    .line 39
    .line 40
    iget v2, p0, LVb/f;->w:I

    .line 41
    .line 42
    invoke-static {v2, p1, v0}, LVb/f;->m(I[BI)V

    .line 43
    .line 44
    .line 45
    add-int/lit8 v0, v1, 0x8

    .line 46
    .line 47
    add-int/lit8 v1, v1, 0xa

    .line 48
    .line 49
    invoke-virtual {p0, p1, v1}, LVb/f;->o([BI)I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    iput v1, p0, LVb/f;->x:I

    .line 54
    .line 55
    invoke-static {v1, p1, v0}, LVb/f;->l(I[BI)V

    .line 56
    .line 57
    .line 58
    iget p1, p0, LVb/f;->x:I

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
    invoke-virtual {p0, p1, p2}, LVb/f;->k([BI)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/2addr v0, p2

    .line 6
    invoke-virtual {p0, p1, v0}, LVb/f;->j([BI)I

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
    .locals 11

    .line 1
    iget v0, p0, LVb/f;->d:I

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
    iget v2, p0, LVb/f;->e:I

    .line 19
    .line 20
    const/4 v3, 0x2

    .line 21
    const/4 v4, 0x4

    .line 22
    const/4 v5, 0x1

    .line 23
    if-eq v2, v5, :cond_2

    .line 24
    .line 25
    if-eq v2, v3, :cond_2

    .line 26
    .line 27
    if-eq v2, v4, :cond_2

    .line 28
    .line 29
    const/4 v6, 0x5

    .line 30
    if-eq v2, v6, :cond_2

    .line 31
    .line 32
    const/4 v6, 0x6

    .line 33
    if-eq v2, v6, :cond_2

    .line 34
    .line 35
    if-eq v2, v1, :cond_2

    .line 36
    .line 37
    iget v1, p0, LVb/f;->e:I

    .line 38
    .line 39
    invoke-static {v1, v5}, LYb/e;->d(II)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    :cond_2
    iget v1, p0, LVb/f;->s:I

    .line 43
    .line 44
    const-string v2, "NB"

    .line 45
    .line 46
    const-string v6, "NBSTAT"

    .line 47
    .line 48
    const/16 v7, 0x21

    .line 49
    .line 50
    const/16 v8, 0x20

    .line 51
    .line 52
    const-string v9, "0x"

    .line 53
    .line 54
    if-eq v1, v8, :cond_4

    .line 55
    .line 56
    if-eq v1, v7, :cond_3

    .line 57
    .line 58
    new-instance v1, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    iget v10, p0, LVb/f;->s:I

    .line 67
    .line 68
    invoke-static {v10, v4}, LYb/e;->d(II)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v10

    .line 72
    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    goto :goto_1

    .line 80
    :cond_3
    move-object v1, v6

    .line 81
    goto :goto_1

    .line 82
    :cond_4
    move-object v1, v2

    .line 83
    :goto_1
    iget v10, p0, LVb/f;->u:I

    .line 84
    .line 85
    if-eq v10, v5, :cond_8

    .line 86
    .line 87
    if-eq v10, v3, :cond_7

    .line 88
    .line 89
    const/16 v3, 0xa

    .line 90
    .line 91
    if-eq v10, v3, :cond_6

    .line 92
    .line 93
    if-eq v10, v8, :cond_9

    .line 94
    .line 95
    if-eq v10, v7, :cond_5

    .line 96
    .line 97
    new-instance v2, Ljava/lang/StringBuilder;

    .line 98
    .line 99
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    iget v3, p0, LVb/f;->u:I

    .line 106
    .line 107
    invoke-static {v3, v4}, LYb/e;->d(II)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    goto :goto_2

    .line 119
    :cond_5
    move-object v2, v6

    .line 120
    goto :goto_2

    .line 121
    :cond_6
    const-string v2, "NULL"

    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_7
    const-string v2, "NS"

    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_8
    const-string v2, "A"

    .line 128
    .line 129
    :cond_9
    :goto_2
    new-instance v3, Ljava/lang/String;

    .line 130
    .line 131
    new-instance v6, Ljava/lang/StringBuilder;

    .line 132
    .line 133
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 134
    .line 135
    .line 136
    const-string v7, "nameTrnId="

    .line 137
    .line 138
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    iget v7, p0, LVb/f;->c:I

    .line 142
    .line 143
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    const-string v7, ",isResponse="

    .line 147
    .line 148
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    iget-boolean v7, p0, LVb/f;->k:Z

    .line 152
    .line 153
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    const-string v7, ",opCode="

    .line 157
    .line 158
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    const-string v0, ",isAuthAnswer="

    .line 165
    .line 166
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    iget-boolean v0, p0, LVb/f;->l:Z

    .line 170
    .line 171
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    const-string v0, ",isTruncated="

    .line 175
    .line 176
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    iget-boolean v0, p0, LVb/f;->m:Z

    .line 180
    .line 181
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    const-string v0, ",isRecurAvailable="

    .line 185
    .line 186
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    iget-boolean v0, p0, LVb/f;->o:Z

    .line 190
    .line 191
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    const-string v0, ",isRecurDesired="

    .line 195
    .line 196
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    iget-boolean v0, p0, LVb/f;->n:Z

    .line 200
    .line 201
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    const-string v0, ",isBroadcast="

    .line 205
    .line 206
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 207
    .line 208
    .line 209
    iget-boolean v0, p0, LVb/f;->p:Z

    .line 210
    .line 211
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 212
    .line 213
    .line 214
    const-string v0, ",resultCode="

    .line 215
    .line 216
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 217
    .line 218
    .line 219
    iget v0, p0, LVb/f;->e:I

    .line 220
    .line 221
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    const-string v0, ",questionCount="

    .line 225
    .line 226
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    iget v0, p0, LVb/f;->f:I

    .line 230
    .line 231
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    const-string v0, ",answerCount="

    .line 235
    .line 236
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 237
    .line 238
    .line 239
    iget v0, p0, LVb/f;->g:I

    .line 240
    .line 241
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 242
    .line 243
    .line 244
    const-string v0, ",authorityCount="

    .line 245
    .line 246
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 247
    .line 248
    .line 249
    iget v0, p0, LVb/f;->h:I

    .line 250
    .line 251
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 252
    .line 253
    .line 254
    const-string v0, ",additionalCount="

    .line 255
    .line 256
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 257
    .line 258
    .line 259
    iget v0, p0, LVb/f;->i:I

    .line 260
    .line 261
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 262
    .line 263
    .line 264
    const-string v0, ",questionName="

    .line 265
    .line 266
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 267
    .line 268
    .line 269
    iget-object v0, p0, LVb/f;->q:LVb/b;

    .line 270
    .line 271
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 272
    .line 273
    .line 274
    const-string v0, ",questionType="

    .line 275
    .line 276
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 277
    .line 278
    .line 279
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 280
    .line 281
    .line 282
    const-string v0, ",questionClass="

    .line 283
    .line 284
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 285
    .line 286
    .line 287
    iget v0, p0, LVb/f;->t:I

    .line 288
    .line 289
    const-string v1, "IN"

    .line 290
    .line 291
    if-ne v0, v5, :cond_a

    .line 292
    .line 293
    move-object v0, v1

    .line 294
    goto :goto_3

    .line 295
    :cond_a
    new-instance v0, Ljava/lang/StringBuilder;

    .line 296
    .line 297
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 298
    .line 299
    .line 300
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 301
    .line 302
    .line 303
    iget v7, p0, LVb/f;->t:I

    .line 304
    .line 305
    invoke-static {v7, v4}, LYb/e;->d(II)Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v7

    .line 309
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 310
    .line 311
    .line 312
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v0

    .line 316
    :goto_3
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 317
    .line 318
    .line 319
    const-string v0, ",recordName="

    .line 320
    .line 321
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 322
    .line 323
    .line 324
    iget-object v0, p0, LVb/f;->r:LVb/b;

    .line 325
    .line 326
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 327
    .line 328
    .line 329
    const-string v0, ",recordType="

    .line 330
    .line 331
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 332
    .line 333
    .line 334
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 335
    .line 336
    .line 337
    const-string v0, ",recordClass="

    .line 338
    .line 339
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 340
    .line 341
    .line 342
    iget v0, p0, LVb/f;->v:I

    .line 343
    .line 344
    if-ne v0, v5, :cond_b

    .line 345
    .line 346
    goto :goto_4

    .line 347
    :cond_b
    new-instance v0, Ljava/lang/StringBuilder;

    .line 348
    .line 349
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 350
    .line 351
    .line 352
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 353
    .line 354
    .line 355
    iget v1, p0, LVb/f;->v:I

    .line 356
    .line 357
    invoke-static {v1, v4}, LYb/e;->d(II)Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v1

    .line 361
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 362
    .line 363
    .line 364
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v1

    .line 368
    :goto_4
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 369
    .line 370
    .line 371
    const-string v0, ",ttl="

    .line 372
    .line 373
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 374
    .line 375
    .line 376
    iget v0, p0, LVb/f;->w:I

    .line 377
    .line 378
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 379
    .line 380
    .line 381
    const-string v0, ",rDataLength="

    .line 382
    .line 383
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 384
    .line 385
    .line 386
    iget v0, p0, LVb/f;->x:I

    .line 387
    .line 388
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 389
    .line 390
    .line 391
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 392
    .line 393
    .line 394
    move-result-object v0

    .line 395
    invoke-direct {v3, v0}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 396
    .line 397
    .line 398
    return-object v3
.end method
