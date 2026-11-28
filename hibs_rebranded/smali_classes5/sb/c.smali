.class public Lsb/c;
.super Lsb/a;
.source "SourceFile"


# static fields
.field public static final Db:Lorg/slf4j/Logger;


# instance fields
.field public Ab:[B

.field public Bb:I

.field public Cb:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lsb/c;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lsb/c;->Db:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ldb/i;Ljava/lang/String;[BII)V
    .locals 2

    .line 1
    const/16 v0, 0x25

    .line 2
    .line 3
    const/16 v1, 0x54

    .line 4
    .line 5
    invoke-direct {p0, p1, v0, v1}, Lsb/a;-><init>(Ldb/i;BB)V

    .line 6
    .line 7
    .line 8
    iput-object p2, p0, Lsb/a;->db:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p3, p0, Lsb/c;->Ab:[B

    .line 11
    .line 12
    iput p4, p0, Lsb/c;->Bb:I

    .line 13
    .line 14
    iput p5, p0, Lsb/c;->Cb:I

    .line 15
    .line 16
    const/4 p1, -0x1

    .line 17
    iput p1, p0, Lsb/a;->ab:I

    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    iput p1, p0, Lsb/a;->Xa:I

    .line 21
    .line 22
    const p2, 0xffff

    .line 23
    .line 24
    .line 25
    iput p2, p0, Lsb/a;->Ya:I

    .line 26
    .line 27
    iput-byte p1, p0, Lsb/a;->Za:B

    .line 28
    .line 29
    const/4 p1, 0x2

    .line 30
    iput p1, p0, Lsb/a;->bb:I

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public c1([BII)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public d1([BII)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public e1([BII)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public l1([BI)I
    .locals 3

    .line 1
    array-length v0, p1

    .line 2
    sub-int/2addr v0, p2

    .line 3
    iget v1, p0, Lsb/c;->Cb:I

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    sget-object p1, Lsb/c;->Db:Lorg/slf4j/Logger;

    .line 8
    .line 9
    const-string p2, "TransCallNamedPipe data too long for buffer"

    .line 10
    .line 11
    invoke-interface {p1, p2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    return p1

    .line 16
    :cond_0
    iget-object v0, p0, Lsb/c;->Ab:[B

    .line 17
    .line 18
    iget v2, p0, Lsb/c;->Bb:I

    .line 19
    .line 20
    invoke-static {v0, v2, p1, p2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 21
    .line 22
    .line 23
    iget p1, p0, Lsb/c;->Cb:I

    .line 24
    .line 25
    return p1
.end method

.method public m1([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public n1([BI)I
    .locals 3

    .line 1
    add-int/lit8 v0, p2, 0x1

    .line 2
    .line 3
    invoke-virtual {p0}, Lsb/a;->Z0()B

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    aput-byte v1, p1, p2

    .line 8
    .line 9
    add-int/lit8 v1, p2, 0x2

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    aput-byte v2, p1, v0

    .line 13
    .line 14
    add-int/lit8 p2, p2, 0x3

    .line 15
    .line 16
    aput-byte v2, p1, v1

    .line 17
    .line 18
    aput-byte v2, p1, p2

    .line 19
    .line 20
    const/4 p1, 0x4

    .line 21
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
    const-string v2, "TransCallNamedPipe["

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-super {p0}, Lsb/a;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v2, ",pipeName="

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-object v2, p0, Lsb/a;->db:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v2, "]"

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    return-object v0
.end method
