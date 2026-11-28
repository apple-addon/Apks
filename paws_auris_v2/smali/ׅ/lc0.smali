.class public final Lׅ/lc0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Ljava/lang/Object;

.field public final B:Ljava/lang/Object;

.field public А:J

.field public final В:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 0

    .line 29
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 30
    iput-object p1, p0, Lׅ/lc0;->В:Ljava/lang/Object;

    .line 31
    iput-object p2, p0, Lׅ/lc0;->B:Ljava/lang/Object;

    .line 32
    iput-object p3, p0, Lׅ/lc0;->A:Ljava/lang/Object;

    .line 33
    iput-wide p4, p0, Lׅ/lc0;->А:J

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/util/List;)V
    .locals 12

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, Lׅ/lc0;->В:Ljava/lang/Object;

    .line 6
    iput-object p2, p0, Lׅ/lc0;->A:Ljava/lang/Object;

    .line 7
    const-string v0, "multipart/form-data; boundary="

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lׅ/lc0;->B:Ljava/lang/Object;

    .line 8
    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    move-result p1

    const-wide/16 v0, -0x1

    const-wide/16 v2, 0x0

    if-eqz p1, :cond_0

    goto :goto_0

    .line 9
    :cond_0
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lׅ/nc0;

    .line 10
    iget-object p2, p2, Lׅ/nc0;->В:Lׅ/jc0;

    .line 11
    iget-object p2, p2, Lׅ/jc0;->A:[B

    .line 12
    array-length p2, p2

    int-to-long v4, p2

    cmp-long p2, v4, v2

    if-gez p2, :cond_1

    goto :goto_3

    .line 13
    :cond_2
    :goto_0
    iget-object p1, p0, Lׅ/lc0;->A:Ljava/lang/Object;

    check-cast p1, Ljava/util/List;

    .line 14
    sget-object p2, Lׅ/mc0;->B:[B

    .line 15
    array-length p2, p2

    int-to-long v4, p2

    iget-object p2, p0, Lׅ/lc0;->В:Ljava/lang/Object;

    check-cast p2, Ljava/lang/String;

    invoke-static {p2}, Lׅ/mc0;->B(Ljava/lang/String;)I

    move-result p2

    int-to-long v6, p2

    add-long/2addr v4, v6

    .line 16
    sget-object p2, Lׅ/mc0;->В:[B

    .line 17
    array-length p2, p2

    int-to-long v6, p2

    add-long/2addr v4, v6

    .line 18
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lׅ/nc0;

    .line 19
    sget-object v6, Lׅ/mc0;->B:[B

    .line 20
    array-length v6, v6

    int-to-long v6, v6

    add-long/2addr v4, v6

    iget-object v6, p0, Lׅ/lc0;->В:Ljava/lang/Object;

    check-cast v6, Ljava/lang/String;

    invoke-static {v6}, Lׅ/mc0;->B(Ljava/lang/String;)I

    move-result v6

    int-to-long v6, v6

    add-long/2addr v4, v6

    .line 21
    sget-object v6, Lׅ/mc0;->В:[B

    .line 22
    array-length v7, v6

    int-to-long v7, v7

    add-long/2addr v4, v7

    .line 23
    iget-object v7, p2, Lׅ/nc0;->В:Lׅ/jc0;

    iget-object v7, v7, Lׅ/jc0;->A:[B

    .line 24
    array-length v8, v7

    int-to-long v8, v8

    cmp-long v10, v8, v2

    if-gez v10, :cond_3

    move-wide v10, v0

    goto :goto_2

    .line 25
    :cond_3
    iget-object p2, p2, Lׅ/nc0;->B:Ljava/lang/String;

    invoke-static {p2}, Lׅ/mc0;->B(Ljava/lang/String;)I

    move-result p2

    array-length v8, v6

    add-int/2addr p2, v8

    int-to-long v8, p2

    .line 26
    array-length p2, v7

    int-to-long v10, p2

    add-long/2addr v10, v8

    .line 27
    array-length p2, v6

    int-to-long v6, p2

    add-long/2addr v10, v6

    :goto_2
    add-long/2addr v4, v10

    goto :goto_1

    :cond_4
    move-wide v0, v4

    .line 28
    :goto_3
    iput-wide v0, p0, Lׅ/lc0;->А:J

    return-void
.end method

.method public constructor <init>(Lׅ/О;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/lc0;->В:Ljava/lang/Object;

    .line 2
    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p1, p0, Lׅ/lc0;->B:Ljava/lang/Object;

    .line 3
    new-instance p1, Lׅ/pi1;

    const/16 v0, 0x17

    invoke-direct {p1, v0, p0}, Lׅ/pi1;-><init>(ILjava/lang/Object;)V

    iput-object p1, p0, Lׅ/lc0;->A:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public В(Ljava/io/OutputStream;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/lc0;->В:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/lang/String;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/lc0;->A:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Lׅ/nc0;

    .line 24
    .line 25
    sget-object v3, Lׅ/mc0;->B:[B

    .line 26
    .line 27
    invoke-virtual {p1, v3}, Ljava/io/OutputStream;->write([B)V

    .line 28
    .line 29
    .line 30
    invoke-static {p1, v0}, Lׅ/mc0;->А(Ljava/io/OutputStream;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    sget-object v3, Lׅ/mc0;->В:[B

    .line 34
    .line 35
    invoke-virtual {p1, v3}, Ljava/io/OutputStream;->write([B)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    iget-object v4, v2, Lׅ/nc0;->B:Ljava/lang/String;

    .line 42
    .line 43
    invoke-static {p1, v4}, Lׅ/mc0;->А(Ljava/io/OutputStream;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, v3}, Ljava/io/OutputStream;->write([B)V

    .line 47
    .line 48
    .line 49
    iget-object v2, v2, Lׅ/nc0;->В:Lׅ/jc0;

    .line 50
    .line 51
    iget-object v2, v2, Lׅ/jc0;->A:[B

    .line 52
    .line 53
    invoke-virtual {p1, v2}, Ljava/io/OutputStream;->write([B)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, v3}, Ljava/io/OutputStream;->write([B)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    sget-object v1, Lׅ/mc0;->B:[B

    .line 61
    .line 62
    invoke-virtual {p1, v1}, Ljava/io/OutputStream;->write([B)V

    .line 63
    .line 64
    .line 65
    invoke-static {p1, v0}, Lׅ/mc0;->А(Ljava/io/OutputStream;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, v1}, Ljava/io/OutputStream;->write([B)V

    .line 69
    .line 70
    .line 71
    return-void
.end method
