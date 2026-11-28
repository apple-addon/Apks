.class public Lob/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldb/p;


# instance fields
.field public final a:[B

.field public final b:J

.field public final c:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_16LE:Ljava/nio/charset/Charset;

    invoke-virtual {p1, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object p1

    iput-object p1, p0, Lob/l;->a:[B

    const/4 p1, 0x0

    .line 3
    iput-boolean p1, p0, Lob/l;->c:Z

    const-wide/16 v0, 0x0

    .line 4
    iput-wide v0, p0, Lob/l;->b:J

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;J)V
    .locals 1

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_16LE:Ljava/nio/charset/Charset;

    invoke-virtual {p1, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object p1

    iput-object p1, p0, Lob/l;->a:[B

    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Lob/l;->c:Z

    .line 8
    iput-wide p2, p0, Lob/l;->b:J

    return-void
.end method


# virtual methods
.method public k([BI)I
    .locals 4

    .line 1
    iget-wide v0, p0, Lob/l;->b:J

    .line 2
    .line 3
    invoke-static {v0, v1, p1, p2}, LFb/a;->h(J[BI)V

    .line 4
    .line 5
    .line 6
    add-int/lit8 v0, p2, 0x8

    .line 7
    .line 8
    iget-object v1, p0, Lob/l;->a:[B

    .line 9
    .line 10
    array-length v1, v1

    .line 11
    int-to-long v1, v1

    .line 12
    invoke-static {v1, v2, p1, v0}, LFb/a;->g(J[BI)V

    .line 13
    .line 14
    .line 15
    add-int/lit8 v0, p2, 0xc

    .line 16
    .line 17
    iget-boolean v1, p0, Lob/l;->c:Z

    .line 18
    .line 19
    int-to-byte v1, v1

    .line 20
    aput-byte v1, p1, v0

    .line 21
    .line 22
    add-int/lit8 v0, p2, 0xe

    .line 23
    .line 24
    iget-object v1, p0, Lob/l;->a:[B

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    array-length v3, v1

    .line 28
    invoke-static {v1, v2, p1, v0, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lob/l;->a:[B

    .line 32
    .line 33
    array-length p1, p1

    .line 34
    add-int/2addr v0, p1

    .line 35
    sub-int/2addr v0, p2

    .line 36
    return v0
.end method

.method public size()I
    .locals 1

    .line 1
    iget-object v0, p0, Lob/l;->a:[B

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    add-int/lit8 v0, v0, 0xe

    .line 5
    .line 6
    return v0
.end method
