.class public Ll9/x;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:J

.field public b:J


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(JJ)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, Ll9/x;->a:J

    .line 4
    iput-wide p3, p0, Ll9/x;->b:J

    return-void
.end method

.method public static a([J)[Ll9/x;
    .locals 9

    .line 1
    new-instance v0, Ljava/util/Vector;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/Vector;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    array-length v2, p0

    .line 8
    if-lt v1, v2, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/util/Vector;->size()I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    new-array p0, p0, [Ll9/x;

    .line 15
    .line 16
    invoke-virtual {v0, p0}, Ljava/util/Vector;->copyInto([Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    new-instance v2, Ll9/x;

    .line 21
    .line 22
    invoke-direct {v2}, Ll9/x;-><init>()V

    .line 23
    .line 24
    .line 25
    aget-wide v3, p0, v1

    .line 26
    .line 27
    iput-wide v3, v2, Ll9/x;->a:J

    .line 28
    .line 29
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 30
    .line 31
    array-length v3, p0

    .line 32
    if-lt v1, v3, :cond_2

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_2
    aget-wide v3, p0, v1

    .line 36
    .line 37
    add-int/lit8 v5, v1, -0x1

    .line 38
    .line 39
    aget-wide v5, p0, v5

    .line 40
    .line 41
    const-wide/16 v7, 0x1

    .line 42
    .line 43
    add-long/2addr v5, v7

    .line 44
    cmp-long v7, v3, v5

    .line 45
    .line 46
    if-eqz v7, :cond_1

    .line 47
    .line 48
    :goto_1
    add-int/lit8 v3, v1, -0x1

    .line 49
    .line 50
    aget-wide v3, p0, v3

    .line 51
    .line 52
    iput-wide v3, v2, Ll9/x;->b:J

    .line 53
    .line 54
    invoke-virtual {v0, v2}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0
.end method

.method public static c([Ll9/x;)J
    .locals 5

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    return-wide v0

    .line 6
    :cond_0
    const/4 v2, 0x0

    .line 7
    :goto_0
    array-length v3, p0

    .line 8
    if-lt v2, v3, :cond_1

    .line 9
    .line 10
    return-wide v0

    .line 11
    :cond_1
    aget-object v3, p0, v2

    .line 12
    .line 13
    invoke-virtual {v3}, Ll9/x;->b()J

    .line 14
    .line 15
    .line 16
    move-result-wide v3

    .line 17
    add-long/2addr v0, v3

    .line 18
    add-int/lit8 v2, v2, 0x1

    .line 19
    .line 20
    goto :goto_0
.end method

.method public static d([Ll9/x;)Ljava/lang/String;
    .locals 8

    .line 1
    if-eqz p0, :cond_3

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    goto :goto_2

    .line 7
    :cond_0
    new-instance v0, Ljava/lang/StringBuffer;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 10
    .line 11
    .line 12
    array-length v1, p0

    .line 13
    const/4 v2, 0x0

    .line 14
    :goto_0
    aget-object v3, p0, v2

    .line 15
    .line 16
    iget-wide v4, v3, Ll9/x;->a:J

    .line 17
    .line 18
    iget-wide v6, v3, Ll9/x;->b:J

    .line 19
    .line 20
    cmp-long v3, v6, v4

    .line 21
    .line 22
    if-lez v3, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0, v4, v5}, Ljava/lang/StringBuffer;->append(J)Ljava/lang/StringBuffer;

    .line 25
    .line 26
    .line 27
    const/16 v3, 0x3a

    .line 28
    .line 29
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v6, v7}, Ljava/lang/StringBuffer;->append(J)Ljava/lang/StringBuffer;

    .line 33
    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    invoke-virtual {v0, v4, v5}, Ljava/lang/StringBuffer;->append(J)Ljava/lang/StringBuffer;

    .line 37
    .line 38
    .line 39
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 40
    .line 41
    if-lt v2, v1, :cond_2

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0

    .line 48
    :cond_2
    const/16 v3, 0x2c

    .line 49
    .line 50
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_3
    :goto_2
    const/4 p0, 0x0

    .line 55
    return-object p0
.end method


# virtual methods
.method public b()J
    .locals 4

    .line 1
    iget-wide v0, p0, Ll9/x;->b:J

    .line 2
    .line 3
    iget-wide v2, p0, Ll9/x;->a:J

    .line 4
    .line 5
    sub-long/2addr v0, v2

    .line 6
    const-wide/16 v2, 0x1

    .line 7
    .line 8
    add-long/2addr v0, v2

    .line 9
    return-wide v0
.end method
