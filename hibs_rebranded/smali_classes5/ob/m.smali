.class public Lob/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Llb/a;


# instance fields
.field public a:J

.field public b:J

.field public c:I

.field public d:I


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
.method public a()J
    .locals 4

    .line 1
    iget-wide v0, p0, Lob/m;->b:J

    .line 2
    .line 3
    iget v2, p0, Lob/m;->c:I

    .line 4
    .line 5
    int-to-long v2, v2

    .line 6
    mul-long v0, v0, v2

    .line 7
    .line 8
    iget v2, p0, Lob/m;->d:I

    .line 9
    .line 10
    int-to-long v2, v2

    .line 11
    mul-long v0, v0, v2

    .line 12
    .line 13
    return-wide v0
.end method

.method public b()J
    .locals 4

    .line 1
    iget-wide v0, p0, Lob/m;->a:J

    .line 2
    .line 3
    iget v2, p0, Lob/m;->c:I

    .line 4
    .line 5
    int-to-long v2, v2

    .line 6
    mul-long v0, v0, v2

    .line 7
    .line 8
    iget v2, p0, Lob/m;->d:I

    .line 9
    .line 10
    int-to-long v2, v2

    .line 11
    mul-long v0, v0, v2

    .line 12
    .line 13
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
    add-int/lit8 p3, p2, 0x4

    .line 2
    .line 3
    invoke-static {p1, p3}, LFb/a;->b([BI)I

    .line 4
    .line 5
    .line 6
    move-result p3

    .line 7
    iput p3, p0, Lob/m;->c:I

    .line 8
    .line 9
    add-int/lit8 p3, p2, 0x8

    .line 10
    .line 11
    invoke-static {p1, p3}, LFb/a;->b([BI)I

    .line 12
    .line 13
    .line 14
    move-result p3

    .line 15
    int-to-long v0, p3

    .line 16
    iput-wide v0, p0, Lob/m;->a:J

    .line 17
    .line 18
    add-int/lit8 p3, p2, 0xc

    .line 19
    .line 20
    invoke-static {p1, p3}, LFb/a;->b([BI)I

    .line 21
    .line 22
    .line 23
    move-result p3

    .line 24
    int-to-long v0, p3

    .line 25
    iput-wide v0, p0, Lob/m;->b:J

    .line 26
    .line 27
    add-int/lit8 p3, p2, 0x10

    .line 28
    .line 29
    invoke-static {p1, p3}, LFb/a;->a([BI)I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    iput p1, p0, Lob/m;->d:I

    .line 34
    .line 35
    add-int/lit8 p1, p2, 0x14

    .line 36
    .line 37
    sub-int/2addr p1, p2

    .line 38
    return p1
.end method

.method public j()B
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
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
    const-string v2, "SmbInfoAllocation[alloc="

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    iget-wide v2, p0, Lob/m;->a:J

    .line 14
    .line 15
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v2, ",free="

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    iget-wide v2, p0, Lob/m;->b:J

    .line 24
    .line 25
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v2, ",sectPerAlloc="

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    iget v2, p0, Lob/m;->c:I

    .line 34
    .line 35
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v2, ",bytesPerSect="

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    iget v2, p0, Lob/m;->d:I

    .line 44
    .line 45
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string v2, "]"

    .line 49
    .line 50
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    return-object v0
.end method
