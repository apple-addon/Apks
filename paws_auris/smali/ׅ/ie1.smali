.class public final Lׅ/ie1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field public final A:Ljava/lang/String;

.field public B:Lׅ/ux1;

.field public H:I

.field public final K:Ljava/util/HashMap;

.field public O:I

.field public P:Z

.field public final X:Ljava/io/InputStream;

.field public p:I

.field public final x:J

.field public final y:Lׅ/he1;

.field public О:Z

.field public Р:Z

.field public final р:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Lׅ/ux1;Ljava/lang/String;Ljava/io/InputStream;J)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/he1;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lׅ/he1;-><init>(Lׅ/ie1;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/ie1;->y:Lׅ/he1;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lׅ/ie1;->K:Ljava/util/HashMap;

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    iput v0, p0, Lׅ/ie1;->p:I

    .line 20
    .line 21
    const/16 v1, 0x4000

    .line 22
    .line 23
    iput v1, p0, Lׅ/ie1;->O:I

    .line 24
    .line 25
    iput-object p1, p0, Lׅ/ie1;->B:Lׅ/ux1;

    .line 26
    .line 27
    iput-object p2, p0, Lׅ/ie1;->A:Ljava/lang/String;

    .line 28
    .line 29
    const-wide/16 p1, 0x0

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    if-nez p3, :cond_0

    .line 33
    .line 34
    new-instance p3, Ljava/io/ByteArrayInputStream;

    .line 35
    .line 36
    new-array p4, v1, [B

    .line 37
    .line 38
    invoke-direct {p3, p4}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 39
    .line 40
    .line 41
    iput-object p3, p0, Lׅ/ie1;->X:Ljava/io/InputStream;

    .line 42
    .line 43
    iput-wide p1, p0, Lׅ/ie1;->x:J

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    iput-object p3, p0, Lׅ/ie1;->X:Ljava/io/InputStream;

    .line 47
    .line 48
    iput-wide p4, p0, Lׅ/ie1;->x:J

    .line 49
    .line 50
    :goto_0
    iget-wide p3, p0, Lׅ/ie1;->x:J

    .line 51
    .line 52
    cmp-long p5, p3, p1

    .line 53
    .line 54
    if-gez p5, :cond_1

    .line 55
    .line 56
    const/4 v1, 0x1

    .line 57
    :cond_1
    iput-boolean v1, p0, Lׅ/ie1;->Р:Z

    .line 58
    .line 59
    iput-boolean v0, p0, Lׅ/ie1;->P:Z

    .line 60
    .line 61
    new-instance p1, Ljava/util/ArrayList;

    .line 62
    .line 63
    const/16 p2, 0xa

    .line 64
    .line 65
    invoke-direct {p1, p2}, Ljava/util/ArrayList;-><init>(I)V

    .line 66
    .line 67
    .line 68
    iput-object p1, p0, Lׅ/ie1;->р:Ljava/util/ArrayList;

    .line 69
    .line 70
    return-void
.end method

.method public static A(Ljava/io/PrintWriter;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ljava/io/PrintWriter;->append(Ljava/lang/CharSequence;)Ljava/io/PrintWriter;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string p1, ": "

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Ljava/io/PrintWriter;->append(Ljava/lang/CharSequence;)Ljava/io/PrintWriter;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0, p2}, Ljava/io/PrintWriter;->append(Ljava/lang/CharSequence;)Ljava/io/PrintWriter;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const-string p1, "\r\n"

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Ljava/io/PrintWriter;->append(Ljava/lang/CharSequence;)Ljava/io/PrintWriter;

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public static А(Lׅ/ux1;Ljava/lang/String;Ljava/lang/String;)Lׅ/ie1;
    .locals 10

    .line 1
    const-string v0, "; charset=UTF-8"

    .line 2
    .line 3
    new-instance v1, Lׅ/qp;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Lׅ/qp;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    new-instance v6, Ljava/io/ByteArrayInputStream;

    .line 12
    .line 13
    new-array p2, v2, [B

    .line 14
    .line 15
    invoke-direct {v6, p2}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 16
    .line 17
    .line 18
    new-instance v3, Lׅ/ie1;

    .line 19
    .line 20
    const-wide/16 v7, 0x0

    .line 21
    .line 22
    move-object v4, p0

    .line 23
    move-object v5, p1

    .line 24
    invoke-direct/range {v3 .. v8}, Lׅ/ie1;-><init>(Lׅ/ux1;Ljava/lang/String;Ljava/io/InputStream;J)V

    .line 25
    .line 26
    .line 27
    return-object v3

    .line 28
    :cond_0
    move-object v4, p0

    .line 29
    move-object v5, p1

    .line 30
    const-string p0, "US-ASCII"

    .line 31
    .line 32
    iget-object p1, v1, Lׅ/qp;->А:Ljava/lang/String;

    .line 33
    .line 34
    if-nez p1, :cond_1

    .line 35
    .line 36
    move-object v3, p0

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    move-object v3, p1

    .line 39
    :goto_0
    :try_start_0
    invoke-static {v3}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-virtual {v3}, Ljava/nio/charset/Charset;->newEncoder()Ljava/nio/charset/CharsetEncoder;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-virtual {v3, p2}, Ljava/nio/charset/CharsetEncoder;->canEncode(Ljava/lang/CharSequence;)Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-nez v3, :cond_2

    .line 52
    .line 53
    if-nez p1, :cond_2

    .line 54
    .line 55
    new-instance p1, Lׅ/qp;

    .line 56
    .line 57
    invoke-virtual {v5, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-direct {p1, v0}, Lׅ/qp;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    move-object v1, p1

    .line 65
    :cond_2
    iget-object p1, v1, Lׅ/qp;->А:Ljava/lang/String;

    .line 66
    .line 67
    if-nez p1, :cond_3

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_3
    move-object p0, p1

    .line 71
    :goto_1
    invoke-virtual {p2, p0}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 72
    .line 73
    .line 74
    move-result-object p0
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 75
    goto :goto_2

    .line 76
    :catch_0
    move-exception v0

    .line 77
    move-object p0, v0

    .line 78
    sget-object p1, Lׅ/lk;->O:Ljava/util/logging/Logger;

    .line 79
    .line 80
    sget-object p2, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 81
    .line 82
    const-string v0, "encoding problem, responding nothing"

    .line 83
    .line 84
    invoke-virtual {p1, p2, v0, p0}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 85
    .line 86
    .line 87
    new-array p0, v2, [B

    .line 88
    .line 89
    :goto_2
    new-instance v7, Ljava/io/ByteArrayInputStream;

    .line 90
    .line 91
    invoke-direct {v7, p0}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 92
    .line 93
    .line 94
    array-length p0, p0

    .line 95
    int-to-long v8, p0

    .line 96
    move-object v5, v4

    .line 97
    new-instance v4, Lׅ/ie1;

    .line 98
    .line 99
    iget-object v6, v1, Lׅ/qp;->В:Ljava/lang/String;

    .line 100
    .line 101
    invoke-direct/range {v4 .. v9}, Lׅ/ie1;-><init>(Lׅ/ux1;Ljava/lang/String;Ljava/io/InputStream;J)V

    .line 102
    .line 103
    .line 104
    return-object v4
.end method


# virtual methods
.method public final B()Z
    .locals 2

    .line 1
    const-string v0, "connection"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lׅ/ie1;->В(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "close"

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final X(Ljava/io/OutputStream;J)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lׅ/ie1;->К()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    :try_start_0
    new-instance p2, Ljava/util/zip/GZIPOutputStream;

    .line 8
    .line 9
    invoke-direct {p2, p1}, Ljava/util/zip/GZIPOutputStream;-><init>(Ljava/io/OutputStream;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :catch_0
    nop

    .line 14
    iget-object p1, p0, Lׅ/ie1;->X:Ljava/io/InputStream;

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V

    .line 19
    .line 20
    .line 21
    :cond_0
    const/4 p2, 0x0

    .line 22
    :goto_0
    if-eqz p2, :cond_1

    .line 23
    .line 24
    const-wide/16 v0, -0x1

    .line 25
    .line 26
    invoke-virtual {p0, p2, v0, v1}, Lׅ/ie1;->Х(Ljava/io/OutputStream;J)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2}, Ljava/util/zip/GZIPOutputStream;->finish()V

    .line 30
    .line 31
    .line 32
    :cond_1
    return-void

    .line 33
    :cond_2
    invoke-virtual {p0, p1, p2, p3}, Lׅ/ie1;->Х(Ljava/io/OutputStream;J)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ie1;->X:Ljava/io/InputStream;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final x(Ljava/io/PrintWriter;J)J
    .locals 2

    .line 1
    const-string v0, "content-length"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lׅ/ie1;->В(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    :try_start_0
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 10
    .line 11
    .line 12
    move-result-wide p1
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    return-wide p1

    .line 14
    :catch_0
    sget-object p1, Lׅ/lk;->O:Ljava/util/logging/Logger;

    .line 15
    .line 16
    const-string v1, "content-length was no number "

    .line 17
    .line 18
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p1, v0}, Ljava/util/logging/Logger;->severe(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-wide p2

    .line 26
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    const-string v1, "Content-Length: "

    .line 29
    .line 30
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v1, "\r\n"

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p1, v0}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    return-wide p2
.end method

.method public final y(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lׅ/ie1;->P:Z

    .line 2
    .line 3
    return-void
.end method

.method public final В(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ie1;->K:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Ljava/lang/String;

    .line 12
    .line 13
    return-object p1
.end method

.method public final К()Z
    .locals 4

    .line 1
    iget v0, p0, Lׅ/ie1;->p:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lׅ/ie1;->A:Ljava/lang/String;

    .line 7
    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const-string v3, "text/"

    .line 15
    .line 16
    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-nez v2, :cond_1

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const-string v2, "/json"

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v2, 0x2

    .line 36
    if-ne v0, v2, :cond_2

    .line 37
    .line 38
    :cond_1
    :goto_0
    return v1

    .line 39
    :cond_2
    const/4 v0, 0x0

    .line 40
    return v0
.end method

.method public final Х(Ljava/io/OutputStream;J)V
    .locals 7

    .line 1
    iget v0, p0, Lׅ/ie1;->O:I

    .line 2
    .line 3
    new-array v1, v0, [B

    .line 4
    .line 5
    const-wide/16 v2, -0x1

    .line 6
    .line 7
    const/4 v4, 0x0

    .line 8
    cmp-long v5, p2, v2

    .line 9
    .line 10
    if-nez v5, :cond_0

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v2, 0x0

    .line 15
    :cond_1
    :goto_0
    const-wide/16 v5, 0x0

    .line 16
    .line 17
    cmp-long v3, p2, v5

    .line 18
    .line 19
    if-gtz v3, :cond_2

    .line 20
    .line 21
    if-eqz v2, :cond_4

    .line 22
    .line 23
    :cond_2
    int-to-long v5, v0

    .line 24
    if-eqz v2, :cond_3

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_3
    invoke-static {p2, p3, v5, v6}, Ljava/lang/Math;->min(JJ)J

    .line 28
    .line 29
    .line 30
    move-result-wide v5

    .line 31
    :goto_1
    long-to-int v3, v5

    .line 32
    iget-object v5, p0, Lׅ/ie1;->X:Ljava/io/InputStream;

    .line 33
    .line 34
    invoke-virtual {v5, v1, v4, v3}, Ljava/io/InputStream;->read([BII)I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-gtz v3, :cond_5

    .line 39
    .line 40
    :cond_4
    return-void

    .line 41
    :cond_5
    :try_start_0
    invoke-virtual {p1, v1, v4, v3}, Ljava/io/OutputStream;->write([BII)V

    .line 42
    .line 43
    .line 44
    iget-boolean v6, p0, Lׅ/ie1;->О:Z

    .line 45
    .line 46
    if-eqz v6, :cond_6

    .line 47
    .line 48
    invoke-virtual {p1}, Ljava/io/OutputStream;->flush()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 49
    .line 50
    .line 51
    goto :goto_2

    .line 52
    :catch_0
    invoke-virtual {v5}, Ljava/io/InputStream;->close()V

    .line 53
    .line 54
    .line 55
    :cond_6
    :goto_2
    if-nez v2, :cond_1

    .line 56
    .line 57
    int-to-long v5, v3

    .line 58
    sub-long/2addr p2, v5

    .line 59
    goto :goto_0
.end method

.method public final у(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/ie1;->H:I

    .line 2
    .line 3
    return-void
.end method

.method public final х(Ljava/io/OutputStream;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/ie1;->A:Ljava/lang/String;

    .line 2
    .line 3
    new-instance v1, Ljava/text/SimpleDateFormat;

    .line 4
    .line 5
    const-string v2, "E, d MMM yyyy HH:mm:ss \'GMT\'"

    .line 6
    .line 7
    sget-object v3, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 8
    .line 9
    invoke-direct {v1, v2, v3}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 10
    .line 11
    .line 12
    const-string v2, "GMT"

    .line 13
    .line 14
    invoke-static {v2}, Lj$/util/DesugarTimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v1, v2}, Ljava/text/DateFormat;->setTimeZone(Ljava/util/TimeZone;)V

    .line 19
    .line 20
    .line 21
    :try_start_0
    iget-object v2, p0, Lׅ/ie1;->B:Lׅ/ux1;

    .line 22
    .line 23
    if-eqz v2, :cond_e

    .line 24
    .line 25
    new-instance v2, Ljava/io/PrintWriter;

    .line 26
    .line 27
    new-instance v3, Ljava/io/BufferedWriter;

    .line 28
    .line 29
    new-instance v4, Ljava/io/OutputStreamWriter;

    .line 30
    .line 31
    new-instance v5, Lׅ/qp;

    .line 32
    .line 33
    invoke-direct {v5, v0}, Lׅ/qp;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object v5, v5, Lׅ/qp;->А:Ljava/lang/String;

    .line 37
    .line 38
    if-nez v5, :cond_0

    .line 39
    .line 40
    const-string v5, "US-ASCII"

    .line 41
    .line 42
    :cond_0
    invoke-direct {v4, p1, v5}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-direct {v3, v4}, Ljava/io/BufferedWriter;-><init>(Ljava/io/Writer;)V

    .line 46
    .line 47
    .line 48
    const/4 v4, 0x0

    .line 49
    invoke-direct {v2, v3, v4}, Ljava/io/PrintWriter;-><init>(Ljava/io/Writer;Z)V

    .line 50
    .line 51
    .line 52
    const-string v3, "HTTP/1.1 "

    .line 53
    .line 54
    invoke-virtual {v2, v3}, Ljava/io/PrintWriter;->append(Ljava/lang/CharSequence;)Ljava/io/PrintWriter;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    iget-object v5, p0, Lׅ/ie1;->B:Lׅ/ux1;

    .line 59
    .line 60
    new-instance v6, Ljava/lang/StringBuilder;

    .line 61
    .line 62
    const-string v7, ""

    .line 63
    .line 64
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    iget v7, v5, Lׅ/ux1;->B:I

    .line 68
    .line 69
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    const-string v7, " "

    .line 73
    .line 74
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    iget-object v5, v5, Lׅ/ux1;->A:Ljava/lang/String;

    .line 78
    .line 79
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    invoke-virtual {v3, v5}, Ljava/io/PrintWriter;->append(Ljava/lang/CharSequence;)Ljava/io/PrintWriter;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    const-string v5, " \r\n"

    .line 91
    .line 92
    invoke-virtual {v3, v5}, Ljava/io/PrintWriter;->append(Ljava/lang/CharSequence;)Ljava/io/PrintWriter;

    .line 93
    .line 94
    .line 95
    if-eqz v0, :cond_1

    .line 96
    .line 97
    const-string v3, "Content-Type"

    .line 98
    .line 99
    invoke-static {v2, v3, v0}, Lׅ/ie1;->A(Ljava/io/PrintWriter;Ljava/lang/String;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :catch_0
    move-exception p1

    .line 104
    goto/16 :goto_7

    .line 105
    .line 106
    :cond_1
    :goto_0
    const-string v0, "date"

    .line 107
    .line 108
    invoke-virtual {p0, v0}, Lׅ/ie1;->В(Ljava/lang/String;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    if-nez v0, :cond_2

    .line 113
    .line 114
    const-string v0, "Date"

    .line 115
    .line 116
    new-instance v3, Ljava/util/Date;

    .line 117
    .line 118
    invoke-direct {v3}, Ljava/util/Date;-><init>()V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v1, v3}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-static {v2, v0, v1}, Lׅ/ie1;->A(Ljava/io/PrintWriter;Ljava/lang/String;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    :cond_2
    iget-object v0, p0, Lׅ/ie1;->y:Lׅ/he1;

    .line 129
    .line 130
    invoke-virtual {v0}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    if-eqz v1, :cond_3

    .line 143
    .line 144
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    check-cast v1, Ljava/util/Map$Entry;

    .line 149
    .line 150
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v3

    .line 154
    check-cast v3, Ljava/lang/String;

    .line 155
    .line 156
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    check-cast v1, Ljava/lang/String;

    .line 161
    .line 162
    invoke-static {v2, v3, v1}, Lׅ/ie1;->A(Ljava/io/PrintWriter;Ljava/lang/String;Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    goto :goto_1

    .line 166
    :cond_3
    iget-object v0, p0, Lׅ/ie1;->р:Ljava/util/ArrayList;

    .line 167
    .line 168
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 169
    .line 170
    .line 171
    move-result v1

    .line 172
    :goto_2
    if-ge v4, v1, :cond_4

    .line 173
    .line 174
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    add-int/lit8 v4, v4, 0x1

    .line 179
    .line 180
    check-cast v3, Ljava/lang/String;

    .line 181
    .line 182
    const-string v5, "Set-Cookie"

    .line 183
    .line 184
    invoke-static {v2, v5, v3}, Lׅ/ie1;->A(Ljava/io/PrintWriter;Ljava/lang/String;Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    goto :goto_2

    .line 188
    :cond_4
    const-string v0, "connection"

    .line 189
    .line 190
    invoke-virtual {p0, v0}, Lׅ/ie1;->В(Ljava/lang/String;)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    if-nez v0, :cond_6

    .line 195
    .line 196
    const-string v0, "Connection"

    .line 197
    .line 198
    iget-boolean v1, p0, Lׅ/ie1;->P:Z

    .line 199
    .line 200
    if-eqz v1, :cond_5

    .line 201
    .line 202
    const-string v1, "keep-alive"

    .line 203
    .line 204
    goto :goto_3

    .line 205
    :cond_5
    const-string v1, "close"

    .line 206
    .line 207
    :goto_3
    invoke-static {v2, v0, v1}, Lׅ/ie1;->A(Ljava/io/PrintWriter;Ljava/lang/String;Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    :cond_6
    const-string v0, "content-length"

    .line 211
    .line 212
    invoke-virtual {p0, v0}, Lׅ/ie1;->В(Ljava/lang/String;)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    if-eqz v0, :cond_7

    .line 217
    .line 218
    const/4 v0, 0x3

    .line 219
    iput v0, p0, Lׅ/ie1;->p:I

    .line 220
    .line 221
    :cond_7
    invoke-virtual {p0}, Lׅ/ie1;->К()Z

    .line 222
    .line 223
    .line 224
    move-result v0

    .line 225
    if-eqz v0, :cond_8

    .line 226
    .line 227
    const-string v0, "Content-Encoding"

    .line 228
    .line 229
    const-string v1, "gzip"

    .line 230
    .line 231
    invoke-static {v2, v0, v1}, Lׅ/ie1;->A(Ljava/io/PrintWriter;Ljava/lang/String;Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    const/4 v0, 0x1

    .line 235
    iput-boolean v0, p0, Lׅ/ie1;->Р:Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 236
    .line 237
    :cond_8
    iget-object v0, p0, Lׅ/ie1;->X:Ljava/io/InputStream;

    .line 238
    .line 239
    if-eqz v0, :cond_9

    .line 240
    .line 241
    :try_start_1
    iget-wide v3, p0, Lׅ/ie1;->x:J

    .line 242
    .line 243
    goto :goto_4

    .line 244
    :cond_9
    const-wide/16 v3, 0x0

    .line 245
    .line 246
    :goto_4
    iget v1, p0, Lׅ/ie1;->H:I

    .line 247
    .line 248
    const/4 v5, 0x5

    .line 249
    if-eq v1, v5, :cond_a

    .line 250
    .line 251
    iget-boolean v1, p0, Lׅ/ie1;->Р:Z

    .line 252
    .line 253
    if-eqz v1, :cond_a

    .line 254
    .line 255
    const-string v1, "Transfer-Encoding"

    .line 256
    .line 257
    const-string v6, "chunked"

    .line 258
    .line 259
    invoke-static {v2, v1, v6}, Lׅ/ie1;->A(Ljava/io/PrintWriter;Ljava/lang/String;Ljava/lang/String;)V

    .line 260
    .line 261
    .line 262
    goto :goto_5

    .line 263
    :cond_a
    invoke-virtual {p0}, Lׅ/ie1;->К()Z

    .line 264
    .line 265
    .line 266
    move-result v1

    .line 267
    if-nez v1, :cond_b

    .line 268
    .line 269
    invoke-virtual {p0, v2, v3, v4}, Lׅ/ie1;->x(Ljava/io/PrintWriter;J)J

    .line 270
    .line 271
    .line 272
    move-result-wide v3

    .line 273
    :cond_b
    :goto_5
    const-string v1, "\r\n"

    .line 274
    .line 275
    invoke-virtual {v2, v1}, Ljava/io/PrintWriter;->append(Ljava/lang/CharSequence;)Ljava/io/PrintWriter;

    .line 276
    .line 277
    .line 278
    invoke-virtual {v2}, Ljava/io/PrintWriter;->flush()V

    .line 279
    .line 280
    .line 281
    iget v1, p0, Lׅ/ie1;->H:I

    .line 282
    .line 283
    if-eq v1, v5, :cond_c

    .line 284
    .line 285
    iget-boolean v1, p0, Lׅ/ie1;->Р:Z

    .line 286
    .line 287
    if-eqz v1, :cond_c

    .line 288
    .line 289
    new-instance v1, Lׅ/nl;

    .line 290
    .line 291
    invoke-direct {v1, p1}, Ljava/io/FilterOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 292
    .line 293
    .line 294
    const-wide/16 v2, -0x1

    .line 295
    .line 296
    invoke-virtual {p0, v1, v2, v3}, Lׅ/ie1;->X(Ljava/io/OutputStream;J)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 297
    .line 298
    .line 299
    :try_start_2
    invoke-virtual {v1}, Lׅ/nl;->В()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 300
    .line 301
    .line 302
    goto :goto_6

    .line 303
    :catch_1
    if-eqz v0, :cond_d

    .line 304
    .line 305
    :try_start_3
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 306
    .line 307
    .line 308
    goto :goto_6

    .line 309
    :cond_c
    invoke-virtual {p0, p1, v3, v4}, Lׅ/ie1;->X(Ljava/io/OutputStream;J)V

    .line 310
    .line 311
    .line 312
    :cond_d
    :goto_6
    invoke-virtual {p1}, Ljava/io/OutputStream;->flush()V

    .line 313
    .line 314
    .line 315
    invoke-static {v0}, Lׅ/lk;->A(Ljava/lang/Object;)V

    .line 316
    .line 317
    .line 318
    goto :goto_8

    .line 319
    :cond_e
    new-instance p1, Ljava/lang/Error;

    .line 320
    .line 321
    const-string v0, "sendResponse(): Status can\'t be null."

    .line 322
    .line 323
    invoke-direct {p1, v0}, Ljava/lang/Error;-><init>(Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    throw p1
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0

    .line 327
    :goto_7
    sget-object v0, Lׅ/lk;->O:Ljava/util/logging/Logger;

    .line 328
    .line 329
    sget-object v1, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 330
    .line 331
    const-string v2, "Could not send response to the client"

    .line 332
    .line 333
    invoke-virtual {v0, v1, v2, p1}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 334
    .line 335
    .line 336
    :goto_8
    return-void
.end method
