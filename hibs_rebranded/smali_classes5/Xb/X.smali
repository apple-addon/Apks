.class public LXb/X;
.super LXb/c;
.source "SourceFile"


# instance fields
.field public C2:Ljava/lang/String;

.field public I2:Z

.field public V2:[B

.field public x2:Ljava/lang/String;

.field public y2:Ljava/lang/String;


# direct methods
.method public constructor <init>(LXb/y;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LXb/c;-><init>(LXb/y;)V

    .line 2
    .line 3
    .line 4
    const-string p1, ""

    .line 5
    .line 6
    iput-object p1, p0, LXb/X;->x2:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p1, p0, LXb/X;->y2:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p1, p0, LXb/X;->C2:Ljava/lang/String;

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    iput-object p1, p0, LXb/X;->V2:[B

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public d([BI)I
    .locals 8

    .line 1
    iget-boolean v0, p0, LXb/y;->r:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LXb/X;->V2:[B

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    array-length v2, v0

    .line 9
    invoke-static {p1, p2, v0, v1, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, LXb/X;->V2:[B

    .line 13
    .line 14
    array-length v0, v0

    .line 15
    add-int/2addr v0, p2

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v0, p2

    .line 18
    :goto_0
    invoke-virtual {p0, p1, v0}, LXb/y;->l([BI)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iput-object v1, p0, LXb/X;->x2:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {p0, v1, v0}, LXb/y;->s(Ljava/lang/String;I)I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    add-int/2addr v0, v1

    .line 29
    iget v1, p0, LXb/y;->o:I

    .line 30
    .line 31
    add-int v5, p2, v1

    .line 32
    .line 33
    const/16 v6, 0xff

    .line 34
    .line 35
    iget-boolean v7, p0, LXb/y;->p:Z

    .line 36
    .line 37
    move-object v2, p0

    .line 38
    move-object v3, p1

    .line 39
    move v4, v0

    .line 40
    invoke-virtual/range {v2 .. v7}, LXb/y;->m([BIIIZ)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    iput-object v1, p0, LXb/X;->y2:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {p0, v1, v0}, LXb/y;->s(Ljava/lang/String;I)I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    add-int/2addr v0, v1

    .line 51
    iget-boolean v1, p0, LXb/y;->r:Z

    .line 52
    .line 53
    if-nez v1, :cond_1

    .line 54
    .line 55
    iget v1, p0, LXb/y;->o:I

    .line 56
    .line 57
    add-int v5, p2, v1

    .line 58
    .line 59
    const/16 v6, 0xff

    .line 60
    .line 61
    iget-boolean v7, p0, LXb/y;->p:Z

    .line 62
    .line 63
    move-object v2, p0

    .line 64
    move-object v3, p1

    .line 65
    move v4, v0

    .line 66
    invoke-virtual/range {v2 .. v7}, LXb/y;->m([BIIIZ)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    iput-object p1, p0, LXb/X;->C2:Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {p0, p1, v0}, LXb/y;->s(Ljava/lang/String;I)I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    add-int/2addr v0, p1

    .line 77
    :cond_1
    sub-int/2addr v0, p2

    .line 78
    return v0
.end method

.method public k([BI)I
    .locals 2

    .line 1
    aget-byte v0, p1, p2

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v1, 0x0

    .line 9
    :goto_0
    iput-boolean v1, p0, LXb/X;->I2:Z

    .line 10
    .line 11
    add-int/lit8 v0, p2, 0x2

    .line 12
    .line 13
    iget-boolean v1, p0, LXb/y;->r:Z

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-static {p1, v0}, LXb/y;->g([BI)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    add-int/lit8 v0, p2, 0x4

    .line 22
    .line 23
    new-array p1, p1, [B

    .line 24
    .line 25
    iput-object p1, p0, LXb/X;->V2:[B

    .line 26
    .line 27
    :cond_1
    sub-int/2addr v0, p2

    .line 28
    return v0
.end method

.method public t([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/String;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "SmbComSessionSetupAndXResponse["

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-super {p0}, LXb/c;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v2, ",isLoggedInAsGuest="

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-boolean v2, p0, LXb/X;->I2:Z

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v2, ",nativeOs="

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget-object v2, p0, LXb/X;->x2:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v2, ",nativeLanMan="

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    iget-object v2, p0, LXb/X;->y2:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string v2, ",primaryDomain="

    .line 51
    .line 52
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    iget-object v2, p0, LXb/X;->C2:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v2, "]"

    .line 61
    .line 62
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    return-object v0
.end method

.method public y([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method
