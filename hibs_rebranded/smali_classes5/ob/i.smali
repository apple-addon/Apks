.class public Lob/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lob/g;


# instance fields
.field public a:Z

.field public b:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Z)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lob/i;->b:Ljava/lang/String;

    .line 4
    iput-boolean p2, p0, Lob/i;->a:Z

    return-void
.end method


# virtual methods
.method public e()B
    .locals 1

    .line 1
    const/16 v0, 0xa

    .line 2
    .line 3
    return v0
.end method

.method public g([BII)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Llb/h;
        }
    .end annotation

    .line 1
    aget-byte p3, p1, p2

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p3, :cond_0

    .line 5
    .line 6
    const/4 p3, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p3, 0x0

    .line 9
    :goto_0
    iput-boolean p3, p0, Lob/i;->a:Z

    .line 10
    .line 11
    add-int/lit8 p3, p2, 0x10

    .line 12
    .line 13
    invoke-static {p1, p3}, LFb/a;->b([BI)I

    .line 14
    .line 15
    .line 16
    move-result p3

    .line 17
    add-int/lit8 v1, p2, 0x14

    .line 18
    .line 19
    new-array v2, p3, [B

    .line 20
    .line 21
    invoke-static {p1, v1, v2, v0, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 22
    .line 23
    .line 24
    add-int/2addr v1, p3

    .line 25
    new-instance p1, Ljava/lang/String;

    .line 26
    .line 27
    sget-object p3, Ljava/nio/charset/StandardCharsets;->UTF_16LE:Ljava/nio/charset/Charset;

    .line 28
    .line 29
    invoke-direct {p1, v2, p3}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, Lob/i;->b:Ljava/lang/String;

    .line 33
    .line 34
    sub-int/2addr v1, p2

    .line 35
    return v1
.end method

.method public k([BI)I
    .locals 4

    .line 1
    iget-boolean v0, p0, Lob/i;->a:Z

    .line 2
    .line 3
    int-to-byte v0, v0

    .line 4
    aput-byte v0, p1, p2

    .line 5
    .line 6
    add-int/lit8 v0, p2, 0x10

    .line 7
    .line 8
    iget-object v1, p0, Lob/i;->b:Ljava/lang/String;

    .line 9
    .line 10
    sget-object v2, Ljava/nio/charset/StandardCharsets;->UTF_16LE:Ljava/nio/charset/Charset;

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    array-length v2, v1

    .line 17
    int-to-long v2, v2

    .line 18
    invoke-static {v2, v3, p1, v0}, LFb/a;->g(J[BI)V

    .line 19
    .line 20
    .line 21
    add-int/lit8 v0, p2, 0x14

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    array-length v3, v1

    .line 25
    invoke-static {v1, v2, p1, v0, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 26
    .line 27
    .line 28
    array-length p1, v1

    .line 29
    add-int/2addr v0, p1

    .line 30
    sub-int/2addr v0, p2

    .line 31
    return v0
.end method

.method public size()I
    .locals 1

    .line 1
    iget-object v0, p0, Lob/i;->b:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x2

    .line 8
    .line 9
    add-int/lit8 v0, v0, 0x14

    .line 10
    .line 11
    return v0
.end method
