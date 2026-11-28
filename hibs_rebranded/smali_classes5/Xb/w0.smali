.class public LXb/w0;
.super LXb/Z;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LXb/w0$a;
    }
.end annotation


# static fields
.field public static final cb:I = 0x1

.field public static final db:I = 0x2

.field public static final eb:I = 0x3

.field public static final fb:I = 0x101

.field public static final gb:I = 0x102

.field public static final hb:I = 0x103

.field public static final ib:I = 0x104


# instance fields
.field public Va:I

.field public Wa:Z

.field public Xa:I

.field public Ya:I

.field public Za:I

.field public ab:Ljava/lang/String;

.field public bb:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LXb/Z;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x32

    .line 5
    .line 6
    iput-byte v0, p0, LXb/y;->c:B

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    iput-byte v0, p0, LXb/Z;->h4:B

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public D([BII)I
    .locals 4

    .line 1
    iget p3, p0, LXb/w0;->Ya:I

    .line 2
    .line 3
    add-int/2addr p3, p2

    .line 4
    iput p3, p0, LXb/w0;->Za:I

    .line 5
    .line 6
    iget p3, p0, LXb/Z;->R8:I

    .line 7
    .line 8
    new-array p3, p3, [LXb/w0$a;

    .line 9
    .line 10
    iput-object p3, p0, LXb/Z;->ba:[LXb/i;

    .line 11
    .line 12
    const/4 p3, 0x0

    .line 13
    :goto_0
    iget v0, p0, LXb/Z;->R8:I

    .line 14
    .line 15
    if-ge p3, v0, :cond_2

    .line 16
    .line 17
    iget-object v0, p0, LXb/Z;->ba:[LXb/i;

    .line 18
    .line 19
    new-instance v1, LXb/w0$a;

    .line 20
    .line 21
    invoke-direct {v1, p0}, LXb/w0$a;-><init>(LXb/w0;)V

    .line 22
    .line 23
    .line 24
    aput-object v1, v0, p3

    .line 25
    .line 26
    invoke-static {p1, p2}, LXb/y;->h([BI)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    iput v0, v1, LXb/w0$a;->a:I

    .line 31
    .line 32
    add-int/lit8 v0, p2, 0x4

    .line 33
    .line 34
    invoke-static {p1, v0}, LXb/y;->h([BI)I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    iput v0, v1, LXb/w0$a;->b:I

    .line 39
    .line 40
    add-int/lit8 v0, p2, 0x8

    .line 41
    .line 42
    invoke-static {p1, v0}, LXb/y;->p([BI)J

    .line 43
    .line 44
    .line 45
    move-result-wide v2

    .line 46
    iput-wide v2, v1, LXb/w0$a;->c:J

    .line 47
    .line 48
    add-int/lit8 v0, p2, 0x18

    .line 49
    .line 50
    invoke-static {p1, v0}, LXb/y;->p([BI)J

    .line 51
    .line 52
    .line 53
    move-result-wide v2

    .line 54
    iput-wide v2, v1, LXb/w0$a;->e:J

    .line 55
    .line 56
    add-int/lit8 v0, p2, 0x28

    .line 57
    .line 58
    invoke-static {p1, v0}, LXb/y;->j([BI)J

    .line 59
    .line 60
    .line 61
    move-result-wide v2

    .line 62
    iput-wide v2, v1, LXb/w0$a;->g:J

    .line 63
    .line 64
    add-int/lit8 v0, p2, 0x38

    .line 65
    .line 66
    invoke-static {p1, v0}, LXb/y;->h([BI)I

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    iput v0, v1, LXb/w0$a;->i:I

    .line 71
    .line 72
    add-int/lit8 v0, p2, 0x3c

    .line 73
    .line 74
    invoke-static {p1, v0}, LXb/y;->h([BI)I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    iput v0, v1, LXb/w0$a;->j:I

    .line 79
    .line 80
    add-int/lit8 v2, p2, 0x5e

    .line 81
    .line 82
    invoke-virtual {p0, p1, v2, v0}, LXb/w0;->J([BII)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    iput-object v0, v1, LXb/w0$a;->n:Ljava/lang/String;

    .line 87
    .line 88
    iget v2, p0, LXb/w0;->Za:I

    .line 89
    .line 90
    if-lt v2, p2, :cond_1

    .line 91
    .line 92
    iget v3, v1, LXb/w0$a;->a:I

    .line 93
    .line 94
    if-eqz v3, :cond_0

    .line 95
    .line 96
    add-int/2addr v3, p2

    .line 97
    if-ge v2, v3, :cond_1

    .line 98
    .line 99
    :cond_0
    iput-object v0, p0, LXb/w0;->ab:Ljava/lang/String;

    .line 100
    .line 101
    iget v0, v1, LXb/w0$a;->b:I

    .line 102
    .line 103
    iput v0, p0, LXb/w0;->bb:I

    .line 104
    .line 105
    :cond_1
    iget v0, v1, LXb/w0$a;->a:I

    .line 106
    .line 107
    add-int/2addr p2, v0

    .line 108
    add-int/lit8 p3, p3, 0x1

    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_2
    iget p1, p0, LXb/Z;->b4:I

    .line 112
    .line 113
    return p1
.end method

.method public E([BII)I
    .locals 2

    .line 1
    iget-byte p3, p0, LXb/Z;->h4:B

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-ne p3, v0, :cond_0

    .line 5
    .line 6
    invoke-static {p1, p2}, LXb/y;->g([BI)I

    .line 7
    .line 8
    .line 9
    move-result p3

    .line 10
    iput p3, p0, LXb/w0;->Va:I

    .line 11
    .line 12
    add-int/lit8 p3, p2, 0x2

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move p3, p2

    .line 16
    :goto_0
    invoke-static {p1, p3}, LXb/y;->g([BI)I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    iput v1, p0, LXb/Z;->R8:I

    .line 21
    .line 22
    add-int/lit8 v1, p3, 0x2

    .line 23
    .line 24
    aget-byte v1, p1, v1

    .line 25
    .line 26
    and-int/2addr v1, v0

    .line 27
    if-ne v1, v0, :cond_1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    const/4 v0, 0x0

    .line 31
    :goto_1
    iput-boolean v0, p0, LXb/w0;->Wa:Z

    .line 32
    .line 33
    add-int/lit8 v0, p3, 0x4

    .line 34
    .line 35
    invoke-static {p1, v0}, LXb/y;->g([BI)I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    iput v0, p0, LXb/w0;->Xa:I

    .line 40
    .line 41
    add-int/lit8 v0, p3, 0x6

    .line 42
    .line 43
    invoke-static {p1, v0}, LXb/y;->g([BI)I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    iput p1, p0, LXb/w0;->Ya:I

    .line 48
    .line 49
    add-int/lit8 p3, p3, 0x8

    .line 50
    .line 51
    sub-int/2addr p3, p2

    .line 52
    return p3
.end method

.method public F([BII)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public G([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public H([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public I([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public J([BII)Ljava/lang/String;
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    :try_start_0
    iget-boolean v1, p0, LXb/y;->p:Z

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    new-instance v1, Ljava/lang/String;

    .line 7
    .line 8
    const-string v2, "UTF-16LE"

    .line 9
    .line 10
    invoke-direct {v1, p1, p2, p3, v2}, Ljava/lang/String;-><init>([BIILjava/lang/String;)V

    .line 11
    .line 12
    .line 13
    goto :goto_1

    .line 14
    :catch_0
    move-exception p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    if-lez p3, :cond_1

    .line 17
    .line 18
    add-int v1, p2, p3

    .line 19
    .line 20
    sub-int/2addr v1, v0

    .line 21
    aget-byte v1, p1, v1

    .line 22
    .line 23
    if-nez v1, :cond_1

    .line 24
    .line 25
    add-int/lit8 p3, p3, -0x1

    .line 26
    .line 27
    :cond_1
    new-instance v1, Ljava/lang/String;

    .line 28
    .line 29
    sget-object v2, LXb/h0;->c6:Ljava/lang/String;

    .line 30
    .line 31
    invoke-direct {v1, p1, p2, p3, v2}, Ljava/lang/String;-><init>([BIILjava/lang/String;)V
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    .line 33
    .line 34
    goto :goto_1

    .line 35
    :goto_0
    sget p2, LYb/f;->b:I

    .line 36
    .line 37
    if-le p2, v0, :cond_2

    .line 38
    .line 39
    sget-object p2, LXb/y;->z:LYb/f;

    .line 40
    .line 41
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 42
    .line 43
    .line 44
    :cond_2
    const/4 v1, 0x0

    .line 45
    :goto_1
    return-object v1
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    iget-byte v0, p0, LXb/Z;->h4:B

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    const-string v0, "Trans2FindFirst2Response["

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const-string v0, "Trans2FindNext2Response["

    .line 10
    .line 11
    :goto_0
    new-instance v1, Ljava/lang/String;

    .line 12
    .line 13
    new-instance v2, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-super {p0}, LXb/Z;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v0, ",sid="

    .line 29
    .line 30
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    iget v0, p0, LXb/w0;->Va:I

    .line 34
    .line 35
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v0, ",searchCount="

    .line 39
    .line 40
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    iget v0, p0, LXb/Z;->R8:I

    .line 44
    .line 45
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string v0, ",isEndOfSearch="

    .line 49
    .line 50
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    iget-boolean v0, p0, LXb/w0;->Wa:Z

    .line 54
    .line 55
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string v0, ",eaErrorOffset="

    .line 59
    .line 60
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    iget v0, p0, LXb/w0;->Xa:I

    .line 64
    .line 65
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    const-string v0, ",lastNameOffset="

    .line 69
    .line 70
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    iget v0, p0, LXb/w0;->Ya:I

    .line 74
    .line 75
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    const-string v0, ",lastName="

    .line 79
    .line 80
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    iget-object v0, p0, LXb/w0;->ab:Ljava/lang/String;

    .line 84
    .line 85
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    const-string v0, "]"

    .line 89
    .line 90
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-direct {v1, v0}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    return-object v1
.end method
