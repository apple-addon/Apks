.class public Lrb/d;
.super Lsb/b;
.source "SourceFile"


# static fields
.field public static final hb:Lorg/slf4j/Logger;


# instance fields
.field public fb:I

.field public gb:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lrb/d;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lrb/d;->hb:Lorg/slf4j/Logger;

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
    .locals 6

    .line 1
    const/4 p3, 0x0

    .line 2
    invoke-virtual {p0, p3}, Lpb/c;->R0(Z)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0}, Lsb/b;->Z0()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    new-array v0, v0, [Lrb/e;

    .line 10
    .line 11
    move v2, p2

    .line 12
    const/4 v1, 0x0

    .line 13
    :goto_0
    invoke-virtual {p0}, Lsb/b;->Z0()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-ge v1, v3, :cond_1

    .line 18
    .line 19
    new-instance v3, Lrb/e;

    .line 20
    .line 21
    invoke-direct {v3}, Lrb/e;-><init>()V

    .line 22
    .line 23
    .line 24
    aput-object v3, v0, v1

    .line 25
    .line 26
    const/16 v4, 0xd

    .line 27
    .line 28
    invoke-virtual {p0, p1, v2, v4, p3}, Lpb/c;->I0([BIIZ)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    iput-object v4, v3, Lrb/e;->a:Ljava/lang/String;

    .line 33
    .line 34
    add-int/lit8 v4, v2, 0xe

    .line 35
    .line 36
    invoke-static {p1, v4}, LFb/a;->a([BI)I

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    iput v4, v3, Lrb/e;->b:I

    .line 41
    .line 42
    add-int/lit8 v4, v2, 0x10

    .line 43
    .line 44
    invoke-static {p1, v4}, LFb/a;->b([BI)I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    add-int/lit8 v2, v2, 0x14

    .line 49
    .line 50
    const v5, 0xffff

    .line 51
    .line 52
    .line 53
    and-int/2addr v4, v5

    .line 54
    iget v5, p0, Lrb/d;->fb:I

    .line 55
    .line 56
    sub-int/2addr v4, v5

    .line 57
    add-int/2addr v4, p2

    .line 58
    const/16 v5, 0x80

    .line 59
    .line 60
    invoke-virtual {p0, p1, v4, v5, p3}, Lpb/c;->I0([BIIZ)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    iput-object v4, v3, Lrb/e;->c:Ljava/lang/String;

    .line 65
    .line 66
    sget-object v4, Lrb/d;->hb:Lorg/slf4j/Logger;

    .line 67
    .line 68
    invoke-interface {v4}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 69
    .line 70
    .line 71
    move-result v5

    .line 72
    if-eqz v5, :cond_0

    .line 73
    .line 74
    invoke-virtual {v3}, Lrb/e;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-interface {v4, v3}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_1
    invoke-virtual {p0, v0}, Lsb/b;->l1([LLb/k;)V

    .line 85
    .line 86
    .line 87
    sub-int/2addr v2, p2

    .line 88
    return v2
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
    iput p3, p0, Lrb/d;->fb:I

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
    iput p1, p0, Lrb/d;->gb:I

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
    const-string v2, "NetShareEnumResponse["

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
    iget v2, p0, Lrb/d;->fb:I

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
    iget v2, p0, Lrb/d;->gb:I

    .line 60
    .line 61
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string v2, "]"

    .line 65
    .line 66
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    return-object v0
.end method
