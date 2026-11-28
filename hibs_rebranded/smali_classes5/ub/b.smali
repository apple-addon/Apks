.class public Lub/b;
.super Lsb/b;
.source "SourceFile"


# static fields
.field public static final mb:I = 0x1

.field public static final nb:I = 0x2

.field public static final ob:I = 0x3

.field public static final pb:I = 0x101

.field public static final qb:I = 0x102

.field public static final rb:I = 0x103

.field public static final sb:I = 0x104


# instance fields
.field public fb:I

.field public gb:Z

.field public hb:I

.field public ib:I

.field public jb:I

.field public kb:Ljava/lang/String;

.field public lb:I


# direct methods
.method public constructor <init>(Ldb/i;)V
    .locals 2

    .line 1
    const/16 v0, 0x32

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {p0, p1, v0, v1}, Lsb/b;-><init>(Ldb/i;BB)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public e1([BII)I
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Llb/h;
        }
    .end annotation

    .line 1
    iget v0, p0, Lub/b;->ib:I

    .line 2
    .line 3
    add-int/2addr v0, p2

    .line 4
    iput v0, p0, Lub/b;->jb:I

    .line 5
    .line 6
    invoke-virtual {p0}, Lsb/b;->Z0()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    new-array v0, v0, [Lob/c;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    :goto_0
    invoke-virtual {p0}, Lsb/b;->Z0()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-ge v1, v2, :cond_2

    .line 18
    .line 19
    new-instance v2, Lob/c;

    .line 20
    .line 21
    invoke-virtual {p0}, Lpb/c;->p0()Ldb/i;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {p0}, Lpb/c;->C0()Z

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    invoke-direct {v2, v3, v4}, Lob/c;-><init>(Ldb/i;Z)V

    .line 30
    .line 31
    .line 32
    aput-object v2, v0, v1

    .line 33
    .line 34
    invoke-virtual {v2, p1, p2, p3}, Lob/c;->g([BII)I

    .line 35
    .line 36
    .line 37
    iget v3, p0, Lub/b;->jb:I

    .line 38
    .line 39
    if-lt v3, p2, :cond_1

    .line 40
    .line 41
    invoke-virtual {v2}, Lob/c;->h()I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_0

    .line 46
    .line 47
    iget v3, p0, Lub/b;->jb:I

    .line 48
    .line 49
    invoke-virtual {v2}, Lob/c;->h()I

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    add-int/2addr v4, p2

    .line 54
    if-ge v3, v4, :cond_1

    .line 55
    .line 56
    :cond_0
    invoke-virtual {v2}, Lob/c;->f()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    iput-object v3, p0, Lub/b;->kb:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {v2}, Lob/c;->x()I

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    iput v3, p0, Lub/b;->lb:I

    .line 67
    .line 68
    :cond_1
    invoke-virtual {v2}, Lob/c;->h()I

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    add-int/2addr p2, v2

    .line 73
    add-int/lit8 v1, v1, 0x1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_2
    invoke-virtual {p0, v0}, Lsb/b;->l1([LLb/k;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0}, Lsb/b;->Y0()I

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    return p1
.end method

.method public f1([BII)I
    .locals 2

    .line 1
    invoke-virtual {p0}, Lsb/b;->c1()B

    .line 2
    .line 3
    .line 4
    move-result p3

    .line 5
    const/4 v0, 0x1

    .line 6
    if-ne p3, v0, :cond_0

    .line 7
    .line 8
    invoke-static {p1, p2}, LFb/a;->a([BI)I

    .line 9
    .line 10
    .line 11
    move-result p3

    .line 12
    iput p3, p0, Lub/b;->fb:I

    .line 13
    .line 14
    add-int/lit8 p3, p2, 0x2

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move p3, p2

    .line 18
    :goto_0
    invoke-static {p1, p3}, LFb/a;->a([BI)I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-virtual {p0, v1}, Lsb/b;->k1(I)V

    .line 23
    .line 24
    .line 25
    add-int/lit8 v1, p3, 0x2

    .line 26
    .line 27
    aget-byte v1, p1, v1

    .line 28
    .line 29
    and-int/2addr v1, v0

    .line 30
    if-ne v1, v0, :cond_1

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    const/4 v0, 0x0

    .line 34
    :goto_1
    iput-boolean v0, p0, Lub/b;->gb:Z

    .line 35
    .line 36
    add-int/lit8 v0, p3, 0x4

    .line 37
    .line 38
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    iput v0, p0, Lub/b;->hb:I

    .line 43
    .line 44
    add-int/lit8 v0, p3, 0x6

    .line 45
    .line 46
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    iput p1, p0, Lub/b;->ib:I

    .line 51
    .line 52
    add-int/lit8 p3, p3, 0x8

    .line 53
    .line 54
    sub-int/2addr p3, p2

    .line 55
    return p3
.end method

.method public g1([BII)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public o1([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public p1([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public q1([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final r1()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lub/b;->kb:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final s1()I
    .locals 1

    .line 1
    iget v0, p0, Lub/b;->lb:I

    .line 2
    .line 3
    return v0
.end method

.method public final t1()I
    .locals 1

    .line 1
    iget v0, p0, Lub/b;->fb:I

    .line 2
    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lsb/b;->c1()B

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    const-string v0, "Trans2FindFirst2Response["

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const-string v0, "Trans2FindNext2Response["

    .line 12
    .line 13
    :goto_0
    new-instance v1, Ljava/lang/String;

    .line 14
    .line 15
    new-instance v2, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-super {p0}, Lsb/b;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v0, ",sid="

    .line 31
    .line 32
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget v0, p0, Lub/b;->fb:I

    .line 36
    .line 37
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v0, ",searchCount="

    .line 41
    .line 42
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Lsb/b;->Z0()I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string v0, ",isEndOfSearch="

    .line 53
    .line 54
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    iget-boolean v0, p0, Lub/b;->gb:Z

    .line 58
    .line 59
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string v0, ",eaErrorOffset="

    .line 63
    .line 64
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    iget v0, p0, Lub/b;->hb:I

    .line 68
    .line 69
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    const-string v0, ",lastNameOffset="

    .line 73
    .line 74
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    iget v0, p0, Lub/b;->ib:I

    .line 78
    .line 79
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    const-string v0, ",lastName="

    .line 83
    .line 84
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    iget-object v0, p0, Lub/b;->kb:Ljava/lang/String;

    .line 88
    .line 89
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    const-string v0, "]"

    .line 93
    .line 94
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-direct {v1, v0}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    return-object v1
.end method

.method public final u1()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lub/b;->gb:Z

    .line 2
    .line 3
    return v0
.end method
