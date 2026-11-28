.class public LXb/D0;
.super LXb/Z;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LXb/D0$b;,
        LXb/D0$a;
    }
.end annotation


# static fields
.field public static final Xa:I = 0x101

.field public static final Ya:I = 0x102


# instance fields
.field public Va:I

.field public Wa:LXb/k;


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, LXb/Z;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LXb/D0;->Va:I

    .line 5
    .line 6
    const/4 p1, 0x5

    .line 7
    iput-byte p1, p0, LXb/Z;->h4:B

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public D([BII)I
    .locals 1

    .line 1
    iget p3, p0, LXb/D0;->Va:I

    .line 2
    .line 3
    const/16 v0, 0x101

    .line 4
    .line 5
    if-eq p3, v0, :cond_1

    .line 6
    .line 7
    const/16 v0, 0x102

    .line 8
    .line 9
    if-eq p3, v0, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    return p1

    .line 13
    :cond_0
    invoke-virtual {p0, p1, p2}, LXb/D0;->K([BI)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1

    .line 18
    :cond_1
    invoke-virtual {p0, p1, p2}, LXb/D0;->J([BI)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    return p1
.end method

.method public E([BII)I
    .locals 0

    .line 1
    const/4 p1, 0x2

    .line 2
    return p1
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

.method public J([BI)I
    .locals 3

    .line 1
    new-instance v0, LXb/D0$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LXb/D0$a;-><init>(LXb/D0;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1, p2}, LXb/y;->p([BI)J

    .line 7
    .line 8
    .line 9
    move-result-wide v1

    .line 10
    iput-wide v1, v0, LXb/D0$a;->a:J

    .line 11
    .line 12
    add-int/lit8 v1, p2, 0x8

    .line 13
    .line 14
    invoke-static {p1, v1}, LXb/y;->p([BI)J

    .line 15
    .line 16
    .line 17
    move-result-wide v1

    .line 18
    iput-wide v1, v0, LXb/D0$a;->b:J

    .line 19
    .line 20
    add-int/lit8 v1, p2, 0x10

    .line 21
    .line 22
    invoke-static {p1, v1}, LXb/y;->p([BI)J

    .line 23
    .line 24
    .line 25
    move-result-wide v1

    .line 26
    iput-wide v1, v0, LXb/D0$a;->c:J

    .line 27
    .line 28
    add-int/lit8 v1, p2, 0x18

    .line 29
    .line 30
    invoke-static {p1, v1}, LXb/y;->p([BI)J

    .line 31
    .line 32
    .line 33
    move-result-wide v1

    .line 34
    iput-wide v1, v0, LXb/D0$a;->d:J

    .line 35
    .line 36
    add-int/lit8 v1, p2, 0x20

    .line 37
    .line 38
    invoke-static {p1, v1}, LXb/y;->g([BI)I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    iput p1, v0, LXb/D0$a;->e:I

    .line 43
    .line 44
    add-int/lit8 p1, p2, 0x22

    .line 45
    .line 46
    iput-object v0, p0, LXb/D0;->Wa:LXb/k;

    .line 47
    .line 48
    sub-int/2addr p1, p2

    .line 49
    return p1
.end method

.method public K([BI)I
    .locals 5

    .line 1
    new-instance v0, LXb/D0$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LXb/D0$b;-><init>(LXb/D0;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1, p2}, LXb/y;->j([BI)J

    .line 7
    .line 8
    .line 9
    move-result-wide v1

    .line 10
    iput-wide v1, v0, LXb/D0$b;->a:J

    .line 11
    .line 12
    add-int/lit8 v1, p2, 0x8

    .line 13
    .line 14
    invoke-static {p1, v1}, LXb/y;->j([BI)J

    .line 15
    .line 16
    .line 17
    move-result-wide v1

    .line 18
    iput-wide v1, v0, LXb/D0$b;->b:J

    .line 19
    .line 20
    add-int/lit8 v1, p2, 0x10

    .line 21
    .line 22
    invoke-static {p1, v1}, LXb/y;->h([BI)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    iput v1, v0, LXb/D0$b;->c:I

    .line 27
    .line 28
    add-int/lit8 v1, p2, 0x14

    .line 29
    .line 30
    add-int/lit8 v2, p2, 0x15

    .line 31
    .line 32
    aget-byte v1, p1, v1

    .line 33
    .line 34
    and-int/lit16 v1, v1, 0xff

    .line 35
    .line 36
    const/4 v3, 0x0

    .line 37
    const/4 v4, 0x1

    .line 38
    if-lez v1, :cond_0

    .line 39
    .line 40
    const/4 v1, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 v1, 0x0

    .line 43
    :goto_0
    iput-boolean v1, v0, LXb/D0$b;->d:Z

    .line 44
    .line 45
    add-int/lit8 v1, p2, 0x16

    .line 46
    .line 47
    aget-byte p1, p1, v2

    .line 48
    .line 49
    and-int/lit16 p1, p1, 0xff

    .line 50
    .line 51
    if-lez p1, :cond_1

    .line 52
    .line 53
    const/4 v3, 0x1

    .line 54
    :cond_1
    iput-boolean v3, v0, LXb/D0$b;->e:Z

    .line 55
    .line 56
    iput-object v0, p0, LXb/D0;->Wa:LXb/k;

    .line 57
    .line 58
    sub-int/2addr v1, p2

    .line 59
    return v1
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
    const-string v2, "Trans2QueryPathInformationResponse["

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-super {p0}, LXb/Z;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v2, "]"

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-object v0
.end method
