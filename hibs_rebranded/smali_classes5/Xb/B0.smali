.class public LXb/B0;
.super LXb/Z;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LXb/B0$a;
    }
.end annotation


# static fields
.field public static final Xa:I = 0x1

.field public static final Ya:I = 0x103

.field public static final Za:I = 0x3ef


# instance fields
.field public Va:I

.field public Wa:LXb/b;


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, LXb/Z;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LXb/B0;->Va:I

    .line 5
    .line 6
    const/16 p1, 0x32

    .line 7
    .line 8
    iput-byte p1, p0, LXb/y;->c:B

    .line 9
    .line 10
    const/4 p1, 0x3

    .line 11
    iput-byte p1, p0, LXb/Z;->h4:B

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public D([BII)I
    .locals 1

    .line 1
    iget p3, p0, LXb/B0;->Va:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p3, v0, :cond_2

    .line 5
    .line 6
    const/16 v0, 0x103

    .line 7
    .line 8
    if-eq p3, v0, :cond_1

    .line 9
    .line 10
    const/16 v0, 0x3ef

    .line 11
    .line 12
    if-eq p3, v0, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    return p1

    .line 16
    :cond_0
    invoke-virtual {p0, p1, p2}, LXb/B0;->J([BI)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    return p1

    .line 21
    :cond_1
    invoke-virtual {p0, p1, p2}, LXb/B0;->L([BI)I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    return p1

    .line 26
    :cond_2
    invoke-virtual {p0, p1, p2}, LXb/B0;->K([BI)I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    return p1
.end method

.method public E([BII)I
    .locals 0

    .line 1
    const/4 p1, 0x0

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
    new-instance v0, LXb/B0$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LXb/B0$a;-><init>(LXb/B0;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1, p2}, LXb/y;->j([BI)J

    .line 7
    .line 8
    .line 9
    move-result-wide v1

    .line 10
    iput-wide v1, v0, LXb/B0$a;->a:J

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
    iput-wide v1, v0, LXb/B0$a;->b:J

    .line 19
    .line 20
    add-int/lit8 v1, p2, 0x18

    .line 21
    .line 22
    invoke-static {p1, v1}, LXb/y;->h([BI)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    iput v1, v0, LXb/B0$a;->c:I

    .line 27
    .line 28
    add-int/lit8 v1, p2, 0x1c

    .line 29
    .line 30
    invoke-static {p1, v1}, LXb/y;->h([BI)I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    iput p1, v0, LXb/B0$a;->d:I

    .line 35
    .line 36
    add-int/lit8 p1, p2, 0x20

    .line 37
    .line 38
    iput-object v0, p0, LXb/B0;->Wa:LXb/b;

    .line 39
    .line 40
    sub-int/2addr p1, p2

    .line 41
    return p1
.end method

.method public K([BI)I
    .locals 3

    .line 1
    new-instance v0, LXb/B0$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LXb/B0$a;-><init>(LXb/B0;)V

    .line 4
    .line 5
    .line 6
    add-int/lit8 v1, p2, 0x4

    .line 7
    .line 8
    invoke-static {p1, v1}, LXb/y;->h([BI)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    iput v1, v0, LXb/B0$a;->c:I

    .line 13
    .line 14
    add-int/lit8 v1, p2, 0x8

    .line 15
    .line 16
    invoke-static {p1, v1}, LXb/y;->h([BI)I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    int-to-long v1, v1

    .line 21
    iput-wide v1, v0, LXb/B0$a;->a:J

    .line 22
    .line 23
    add-int/lit8 v1, p2, 0xc

    .line 24
    .line 25
    invoke-static {p1, v1}, LXb/y;->h([BI)I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    int-to-long v1, v1

    .line 30
    iput-wide v1, v0, LXb/B0$a;->b:J

    .line 31
    .line 32
    add-int/lit8 v1, p2, 0x10

    .line 33
    .line 34
    invoke-static {p1, v1}, LXb/y;->g([BI)I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    iput p1, v0, LXb/B0$a;->d:I

    .line 39
    .line 40
    add-int/lit8 p1, p2, 0x14

    .line 41
    .line 42
    iput-object v0, p0, LXb/B0;->Wa:LXb/b;

    .line 43
    .line 44
    sub-int/2addr p1, p2

    .line 45
    return p1
.end method

.method public L([BI)I
    .locals 3

    .line 1
    new-instance v0, LXb/B0$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LXb/B0$a;-><init>(LXb/B0;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1, p2}, LXb/y;->j([BI)J

    .line 7
    .line 8
    .line 9
    move-result-wide v1

    .line 10
    iput-wide v1, v0, LXb/B0$a;->a:J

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
    iput-wide v1, v0, LXb/B0$a;->b:J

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
    iput v1, v0, LXb/B0$a;->c:I

    .line 27
    .line 28
    add-int/lit8 v1, p2, 0x14

    .line 29
    .line 30
    invoke-static {p1, v1}, LXb/y;->h([BI)I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    iput p1, v0, LXb/B0$a;->d:I

    .line 35
    .line 36
    add-int/lit8 p1, p2, 0x18

    .line 37
    .line 38
    iput-object v0, p0, LXb/B0;->Wa:LXb/b;

    .line 39
    .line 40
    sub-int/2addr p1, p2

    .line 41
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
    const-string v2, "Trans2QueryFSInformationResponse["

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
