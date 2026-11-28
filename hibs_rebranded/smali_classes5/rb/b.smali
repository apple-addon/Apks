.class public Lrb/b;
.super Lsb/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lrb/b$a;
    }
.end annotation


# static fields
.field public static final ib:Lorg/slf4j/Logger;


# instance fields
.field public fb:I

.field public gb:I

.field public hb:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lrb/b;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lrb/b;->ib:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ldb/i;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lsb/b;-><init>(Ldb/i;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public e1([BII)I
    .locals 7

    .line 1
    invoke-virtual {p0}, Lsb/b;->Z0()I

    .line 2
    .line 3
    .line 4
    move-result p3

    .line 5
    new-array p3, p3, [Lrb/b$a;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    const/4 v1, 0x0

    .line 9
    move v4, p2

    .line 10
    move-object v3, v0

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    invoke-virtual {p0}, Lsb/b;->Z0()I

    .line 13
    .line 14
    .line 15
    move-result v5

    .line 16
    if-ge v2, v5, :cond_1

    .line 17
    .line 18
    new-instance v3, Lrb/b$a;

    .line 19
    .line 20
    invoke-direct {v3, p0}, Lrb/b$a;-><init>(Lrb/b;)V

    .line 21
    .line 22
    .line 23
    aput-object v3, p3, v2

    .line 24
    .line 25
    const/16 v5, 0x10

    .line 26
    .line 27
    invoke-virtual {p0, p1, v4, v5, v1}, Lpb/c;->I0([BIIZ)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    iput-object v5, v3, Lrb/b$a;->a:Ljava/lang/String;

    .line 32
    .line 33
    add-int/lit8 v5, v4, 0x10

    .line 34
    .line 35
    add-int/lit8 v6, v4, 0x11

    .line 36
    .line 37
    aget-byte v5, p1, v5

    .line 38
    .line 39
    and-int/lit16 v5, v5, 0xff

    .line 40
    .line 41
    iput v5, v3, Lrb/b$a;->b:I

    .line 42
    .line 43
    add-int/lit8 v5, v4, 0x12

    .line 44
    .line 45
    aget-byte v6, p1, v6

    .line 46
    .line 47
    and-int/lit16 v6, v6, 0xff

    .line 48
    .line 49
    iput v6, v3, Lrb/b$a;->c:I

    .line 50
    .line 51
    invoke-static {p1, v5}, LFb/a;->b([BI)I

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    iput v5, v3, Lrb/b$a;->d:I

    .line 56
    .line 57
    add-int/lit8 v5, v4, 0x16

    .line 58
    .line 59
    invoke-static {p1, v5}, LFb/a;->b([BI)I

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    add-int/lit8 v4, v4, 0x1a

    .line 64
    .line 65
    const v6, 0xffff

    .line 66
    .line 67
    .line 68
    and-int/2addr v5, v6

    .line 69
    iget v6, p0, Lrb/b;->fb:I

    .line 70
    .line 71
    sub-int/2addr v5, v6

    .line 72
    add-int/2addr v5, p2

    .line 73
    const/16 v6, 0x30

    .line 74
    .line 75
    invoke-virtual {p0, p1, v5, v6, v1}, Lpb/c;->I0([BIIZ)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    iput-object v5, v3, Lrb/b$a;->e:Ljava/lang/String;

    .line 80
    .line 81
    sget-object v5, Lrb/b;->ib:Lorg/slf4j/Logger;

    .line 82
    .line 83
    invoke-interface {v5}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 84
    .line 85
    .line 86
    move-result v6

    .line 87
    if-eqz v6, :cond_0

    .line 88
    .line 89
    invoke-virtual {v3}, Lrb/b$a;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v6

    .line 93
    invoke-interface {v5, v6}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_1
    invoke-virtual {p0, p3}, Lsb/b;->l1([LLb/k;)V

    .line 100
    .line 101
    .line 102
    if-nez v3, :cond_2

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_2
    iget-object v0, v3, Lrb/b$a;->a:Ljava/lang/String;

    .line 106
    .line 107
    :goto_1
    iput-object v0, p0, Lrb/b;->hb:Ljava/lang/String;

    .line 108
    .line 109
    sub-int/2addr v4, p2

    .line 110
    return v4
.end method

.method public f1([BII)I
    .locals 0

    .line 1
    invoke-static {p1, p2}, LFb/a;->a([BI)I

    .line 2
    .line 3
    .line 4
    move-result p3

    .line 5
    invoke-virtual {p0, p3}, Lsb/b;->m1(I)V

    .line 6
    .line 7
    .line 8
    add-int/lit8 p3, p2, 0x2

    .line 9
    .line 10
    invoke-static {p1, p3}, LFb/a;->a([BI)I

    .line 11
    .line 12
    .line 13
    move-result p3

    .line 14
    iput p3, p0, Lrb/b;->fb:I

    .line 15
    .line 16
    add-int/lit8 p3, p2, 0x4

    .line 17
    .line 18
    invoke-static {p1, p3}, LFb/a;->a([BI)I

    .line 19
    .line 20
    .line 21
    move-result p3

    .line 22
    invoke-virtual {p0, p3}, Lsb/b;->k1(I)V

    .line 23
    .line 24
    .line 25
    add-int/lit8 p3, p2, 0x6

    .line 26
    .line 27
    invoke-static {p1, p3}, LFb/a;->a([BI)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    iput p1, p0, Lrb/b;->gb:I

    .line 32
    .line 33
    add-int/lit8 p1, p2, 0x8

    .line 34
    .line 35
    sub-int/2addr p1, p2

    .line 36
    return p1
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
    iget-object v0, p0, Lrb/b;->hb:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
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
    const-string v2, "NetServerEnum2Response["

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-super {p0}, Lsb/b;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v2, ",status="

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Lsb/b;->b1()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v2, ",converter="

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    iget v2, p0, Lrb/b;->fb:I

    .line 38
    .line 39
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v2, ",entriesReturned="

    .line 43
    .line 44
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Lsb/b;->Z0()I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v2, ",totalAvailableEntries="

    .line 55
    .line 56
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    iget v2, p0, Lrb/b;->gb:I

    .line 60
    .line 61
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string v2, ",lastName="

    .line 65
    .line 66
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    iget-object v2, p0, Lrb/b;->hb:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string v2, "]"

    .line 75
    .line 76
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    return-object v0
.end method
