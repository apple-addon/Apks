.class public Lob/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lob/a;


# instance fields
.field public a:J

.field public b:J

.field public c:J

.field public d:J

.field public e:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(JJJJI)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, Lob/b;->a:J

    .line 4
    iput-wide p3, p0, Lob/b;->b:J

    .line 5
    iput-wide p5, p0, Lob/b;->c:J

    .line 6
    iput-wide p7, p0, Lob/b;->d:J

    .line 7
    iput p9, p0, Lob/b;->e:I

    return-void
.end method


# virtual methods
.method public e()B
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    return v0
.end method

.method public f()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lob/b;->a:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public g([BII)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Llb/h;
        }
    .end annotation

    .line 1
    invoke-static {p1, p2}, LFb/a;->d([BI)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iput-wide v0, p0, Lob/b;->a:J

    .line 6
    .line 7
    add-int/lit8 p3, p2, 0x8

    .line 8
    .line 9
    invoke-static {p1, p3}, LFb/a;->d([BI)J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    iput-wide v0, p0, Lob/b;->b:J

    .line 14
    .line 15
    add-int/lit8 p3, p2, 0x10

    .line 16
    .line 17
    invoke-static {p1, p3}, LFb/a;->d([BI)J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    iput-wide v0, p0, Lob/b;->c:J

    .line 22
    .line 23
    add-int/lit8 p3, p2, 0x18

    .line 24
    .line 25
    invoke-static {p1, p3}, LFb/a;->d([BI)J

    .line 26
    .line 27
    .line 28
    move-result-wide v0

    .line 29
    iput-wide v0, p0, Lob/b;->d:J

    .line 30
    .line 31
    add-int/lit8 p3, p2, 0x20

    .line 32
    .line 33
    invoke-static {p1, p3}, LFb/a;->b([BI)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    iput p1, p0, Lob/b;->e:I

    .line 38
    .line 39
    add-int/lit8 p1, p2, 0x24

    .line 40
    .line 41
    sub-int/2addr p1, p2

    .line 42
    return p1
.end method

.method public getAttributes()I
    .locals 1

    .line 1
    iget v0, p0, Lob/b;->e:I

    .line 2
    .line 3
    return v0
.end method

.method public getSize()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public i()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lob/b;->c:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public k([BI)I
    .locals 3

    .line 1
    iget-wide v0, p0, Lob/b;->a:J

    .line 2
    .line 3
    invoke-static {v0, v1, p1, p2}, LFb/a;->i(J[BI)V

    .line 4
    .line 5
    .line 6
    add-int/lit8 v0, p2, 0x8

    .line 7
    .line 8
    iget-wide v1, p0, Lob/b;->b:J

    .line 9
    .line 10
    invoke-static {v1, v2, p1, v0}, LFb/a;->i(J[BI)V

    .line 11
    .line 12
    .line 13
    add-int/lit8 v0, p2, 0x10

    .line 14
    .line 15
    iget-wide v1, p0, Lob/b;->c:J

    .line 16
    .line 17
    invoke-static {v1, v2, p1, v0}, LFb/a;->i(J[BI)V

    .line 18
    .line 19
    .line 20
    add-int/lit8 v0, p2, 0x18

    .line 21
    .line 22
    iget-wide v1, p0, Lob/b;->d:J

    .line 23
    .line 24
    invoke-static {v1, v2, p1, v0}, LFb/a;->i(J[BI)V

    .line 25
    .line 26
    .line 27
    add-int/lit8 v0, p2, 0x20

    .line 28
    .line 29
    iget v1, p0, Lob/b;->e:I

    .line 30
    .line 31
    int-to-long v1, v1

    .line 32
    invoke-static {v1, v2, p1, v0}, LFb/a;->g(J[BI)V

    .line 33
    .line 34
    .line 35
    add-int/lit8 p1, p2, 0x28

    .line 36
    .line 37
    sub-int/2addr p1, p2

    .line 38
    return p1
.end method

.method public size()I
    .locals 1

    .line 1
    const/16 v0, 0x28

    .line 2
    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 5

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
    const-string v2, "SmbQueryFileBasicInfo[createTime="

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    new-instance v2, Ljava/util/Date;

    .line 14
    .line 15
    iget-wide v3, p0, Lob/b;->a:J

    .line 16
    .line 17
    invoke-direct {v2, v3, v4}, Ljava/util/Date;-><init>(J)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v2, ",lastAccessTime="

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    new-instance v2, Ljava/util/Date;

    .line 29
    .line 30
    iget-wide v3, p0, Lob/b;->b:J

    .line 31
    .line 32
    invoke-direct {v2, v3, v4}, Ljava/util/Date;-><init>(J)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v2, ",lastWriteTime="

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    new-instance v2, Ljava/util/Date;

    .line 44
    .line 45
    iget-wide v3, p0, Lob/b;->c:J

    .line 46
    .line 47
    invoke-direct {v2, v3, v4}, Ljava/util/Date;-><init>(J)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v2, ",changeTime="

    .line 54
    .line 55
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    new-instance v2, Ljava/util/Date;

    .line 59
    .line 60
    iget-wide v3, p0, Lob/b;->d:J

    .line 61
    .line 62
    invoke-direct {v2, v3, v4}, Ljava/util/Date;-><init>(J)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    const-string v2, ",attributes=0x"

    .line 69
    .line 70
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    iget v2, p0, Lob/b;->e:I

    .line 74
    .line 75
    const/4 v3, 0x4

    .line 76
    invoke-static {v2, v3}, LNb/e;->c(II)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v2, "]"

    .line 84
    .line 85
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    return-object v0
.end method

.method public v()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lob/b;->b:J

    .line 2
    .line 3
    return-wide v0
.end method
