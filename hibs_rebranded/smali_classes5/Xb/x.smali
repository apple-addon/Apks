.class public LXb/x;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:I

.field public b:[LXb/a;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>([BII)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-virtual {p0, p1, p2, p3}, LXb/x;->a([BII)I

    return-void
.end method


# virtual methods
.method public a([BII)I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    add-int/lit8 p3, p2, 0x2

    .line 2
    .line 3
    invoke-static {p1, p3}, LXb/y;->g([BI)I

    .line 4
    .line 5
    .line 6
    move-result p3

    .line 7
    iput p3, p0, LXb/x;->a:I

    .line 8
    .line 9
    add-int/lit8 p3, p2, 0x4

    .line 10
    .line 11
    invoke-static {p1, p3}, LXb/y;->h([BI)I

    .line 12
    .line 13
    .line 14
    add-int/lit8 p3, p2, 0x8

    .line 15
    .line 16
    invoke-static {p1, p3}, LXb/y;->h([BI)I

    .line 17
    .line 18
    .line 19
    add-int/lit8 p3, p2, 0xc

    .line 20
    .line 21
    invoke-static {p1, p3}, LXb/y;->h([BI)I

    .line 22
    .line 23
    .line 24
    add-int/lit8 p3, p2, 0x10

    .line 25
    .line 26
    invoke-static {p1, p3}, LXb/y;->h([BI)I

    .line 27
    .line 28
    .line 29
    move-result p3

    .line 30
    add-int v0, p2, p3

    .line 31
    .line 32
    add-int/lit8 v1, v0, 0x2

    .line 33
    .line 34
    invoke-static {p1, v1}, LXb/y;->g([BI)I

    .line 35
    .line 36
    .line 37
    add-int/lit8 v1, v0, 0x4

    .line 38
    .line 39
    invoke-static {p1, v1}, LXb/y;->h([BI)I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    add-int/lit8 v0, v0, 0x8

    .line 44
    .line 45
    const/16 v2, 0x1000

    .line 46
    .line 47
    if-gt v1, v2, :cond_2

    .line 48
    .line 49
    if-eqz p3, :cond_0

    .line 50
    .line 51
    new-array p3, v1, [LXb/a;

    .line 52
    .line 53
    iput-object p3, p0, LXb/x;->b:[LXb/a;

    .line 54
    .line 55
    const/4 p3, 0x0

    .line 56
    :goto_0
    if-ge p3, v1, :cond_1

    .line 57
    .line 58
    iget-object v2, p0, LXb/x;->b:[LXb/a;

    .line 59
    .line 60
    new-instance v3, LXb/a;

    .line 61
    .line 62
    invoke-direct {v3}, LXb/a;-><init>()V

    .line 63
    .line 64
    .line 65
    aput-object v3, v2, p3

    .line 66
    .line 67
    iget-object v2, p0, LXb/x;->b:[LXb/a;

    .line 68
    .line 69
    aget-object v2, v2, p3

    .line 70
    .line 71
    invoke-virtual {v2, p1, v0}, LXb/a;->b([BI)I

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    add-int/2addr v0, v2

    .line 76
    add-int/lit8 p3, p3, 0x1

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_0
    const/4 p1, 0x0

    .line 80
    iput-object p1, p0, LXb/x;->b:[LXb/a;

    .line 81
    .line 82
    :cond_1
    sub-int/2addr v0, p2

    .line 83
    return v0

    .line 84
    :cond_2
    new-instance p1, Ljava/io/IOException;

    .line 85
    .line 86
    const-string p2, "Invalid SecurityDescriptor"

    .line 87
    .line 88
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    throw p1
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, LXb/x;->b:[LXb/a;

    .line 2
    .line 3
    const-string v1, "SecurityDescriptor:\n"

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    :goto_0
    iget-object v2, p0, LXb/x;->b:[LXb/a;

    .line 9
    .line 10
    array-length v2, v2

    .line 11
    if-ge v0, v2, :cond_1

    .line 12
    .line 13
    new-instance v2, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, LXb/x;->b:[LXb/a;

    .line 22
    .line 23
    aget-object v1, v1, v0

    .line 24
    .line 25
    invoke-virtual {v1}, LXb/a;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v1, "\n"

    .line 33
    .line 34
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    add-int/lit8 v0, v0, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string v1, "NULL"

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    :cond_1
    return-object v1
.end method
