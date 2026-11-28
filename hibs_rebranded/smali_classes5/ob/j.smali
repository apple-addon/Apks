.class public Lob/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lob/a;


# instance fields
.field public a:J

.field public b:J

.field public c:I

.field public d:Z

.field public e:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public e()B
    .locals 1

    .line 1
    const/4 v0, 0x5

    .line 2
    return v0
.end method

.method public f()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public g([BII)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Llb/h;
        }
    .end annotation

    .line 1
    invoke-static {p1, p2}, LFb/a;->c([BI)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iput-wide v0, p0, Lob/j;->a:J

    .line 6
    .line 7
    add-int/lit8 p3, p2, 0x8

    .line 8
    .line 9
    invoke-static {p1, p3}, LFb/a;->c([BI)J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    iput-wide v0, p0, Lob/j;->b:J

    .line 14
    .line 15
    add-int/lit8 p3, p2, 0x10

    .line 16
    .line 17
    invoke-static {p1, p3}, LFb/a;->b([BI)I

    .line 18
    .line 19
    .line 20
    move-result p3

    .line 21
    iput p3, p0, Lob/j;->c:I

    .line 22
    .line 23
    add-int/lit8 p3, p2, 0x14

    .line 24
    .line 25
    add-int/lit8 v0, p2, 0x15

    .line 26
    .line 27
    aget-byte p3, p1, p3

    .line 28
    .line 29
    and-int/lit16 p3, p3, 0xff

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    const/4 v2, 0x1

    .line 33
    if-lez p3, :cond_0

    .line 34
    .line 35
    const/4 p3, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 p3, 0x0

    .line 38
    :goto_0
    iput-boolean p3, p0, Lob/j;->d:Z

    .line 39
    .line 40
    add-int/lit8 p3, p2, 0x16

    .line 41
    .line 42
    aget-byte p1, p1, v0

    .line 43
    .line 44
    and-int/lit16 p1, p1, 0xff

    .line 45
    .line 46
    if-lez p1, :cond_1

    .line 47
    .line 48
    const/4 v1, 0x1

    .line 49
    :cond_1
    iput-boolean v1, p0, Lob/j;->e:Z

    .line 50
    .line 51
    sub-int/2addr p3, p2

    .line 52
    return p3
.end method

.method public getAttributes()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public getSize()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lob/j;->b:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public i()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public k([BI)I
    .locals 3

    .line 1
    iget-wide v0, p0, Lob/j;->a:J

    .line 2
    .line 3
    invoke-static {v0, v1, p1, p2}, LFb/a;->h(J[BI)V

    .line 4
    .line 5
    .line 6
    add-int/lit8 v0, p2, 0x8

    .line 7
    .line 8
    iget-wide v1, p0, Lob/j;->b:J

    .line 9
    .line 10
    invoke-static {v1, v2, p1, v0}, LFb/a;->h(J[BI)V

    .line 11
    .line 12
    .line 13
    add-int/lit8 v0, p2, 0x10

    .line 14
    .line 15
    iget v1, p0, Lob/j;->c:I

    .line 16
    .line 17
    int-to-long v1, v1

    .line 18
    invoke-static {v1, v2, p1, v0}, LFb/a;->g(J[BI)V

    .line 19
    .line 20
    .line 21
    add-int/lit8 v0, p2, 0x14

    .line 22
    .line 23
    add-int/lit8 v1, p2, 0x15

    .line 24
    .line 25
    iget-boolean v2, p0, Lob/j;->d:Z

    .line 26
    .line 27
    int-to-byte v2, v2

    .line 28
    aput-byte v2, p1, v0

    .line 29
    .line 30
    add-int/lit8 v0, p2, 0x16

    .line 31
    .line 32
    iget-boolean v2, p0, Lob/j;->e:Z

    .line 33
    .line 34
    int-to-byte v2, v2

    .line 35
    aput-byte v2, p1, v1

    .line 36
    .line 37
    sub-int/2addr v0, p2

    .line 38
    return v0
.end method

.method public size()I
    .locals 1

    .line 1
    const/16 v0, 0x16

    .line 2
    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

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
    const-string v2, "SmbQueryInfoStandard[allocationSize="

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    iget-wide v2, p0, Lob/j;->a:J

    .line 14
    .line 15
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v2, ",endOfFile="

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    iget-wide v2, p0, Lob/j;->b:J

    .line 24
    .line 25
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v2, ",numberOfLinks="

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    iget v2, p0, Lob/j;->c:I

    .line 34
    .line 35
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v2, ",deletePending="

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    iget-boolean v2, p0, Lob/j;->d:Z

    .line 44
    .line 45
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string v2, ",directory="

    .line 49
    .line 50
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    iget-boolean v2, p0, Lob/j;->e:Z

    .line 54
    .line 55
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string v2, "]"

    .line 59
    .line 60
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    return-object v0
.end method

.method public v()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method
