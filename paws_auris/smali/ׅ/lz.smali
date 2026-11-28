.class public final Lׅ/lz;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Ljava/lang/Object;

.field public final B:Ljava/lang/Object;

.field public final А:Ljava/lang/Object;

.field public final В:Z


# direct methods
.method public constructor <init>(Lcom/auris/audioplayer/scanner/ScanDispatcherService;Z[Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lׅ/lz;->B:Ljava/lang/Object;

    .line 3
    iput-boolean p2, p0, Lׅ/lz;->В:Z

    .line 4
    iput-object p3, p0, Lׅ/lz;->А:Ljava/lang/Object;

    .line 5
    new-instance p1, Ljava/util/concurrent/ConcurrentSkipListMap;

    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentSkipListMap;-><init>()V

    iput-object p1, p0, Lׅ/lz;->A:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lׅ/mz;Z)V
    .locals 7

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    iput-object p1, p0, Lׅ/lz;->B:Ljava/lang/Object;

    const/4 v0, 0x0

    const/4 v1, 0x0

    if-eqz p2, :cond_2

    .line 8
    new-instance p2, Lׅ/v9;

    .line 9
    iget-object p1, p1, Lׅ/mz;->X:Lׅ/v9;

    .line 10
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 11
    iget-object v2, p2, Lׅ/v9;->B:[Ljava/lang/String;

    if-eqz v2, :cond_0

    const/4 v2, 0x0

    .line 12
    :goto_0
    iget v3, p2, Lׅ/v9;->В:I

    mul-int/lit8 v3, v3, 0x5

    if-ge v2, v3, :cond_0

    .line 13
    iget-object v3, p2, Lׅ/v9;->B:[Ljava/lang/String;

    aput-object v0, v3, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 14
    :cond_0
    iput v1, p2, Lׅ/v9;->В:I

    .line 15
    invoke-virtual {p1}, Lׅ/v9;->getLength()I

    move-result v2

    iput v2, p2, Lׅ/v9;->В:I

    if-lez v2, :cond_1

    mul-int/lit8 v2, v2, 0x5

    .line 16
    new-array v2, v2, [Ljava/lang/String;

    iput-object v2, p2, Lׅ/v9;->B:[Ljava/lang/String;

    const/4 v2, 0x0

    .line 17
    :goto_1
    iget v3, p2, Lׅ/v9;->В:I

    if-ge v2, v3, :cond_1

    .line 18
    iget-object v3, p2, Lׅ/v9;->B:[Ljava/lang/String;

    mul-int/lit8 v4, v2, 0x5

    invoke-virtual {p1, v2}, Lׅ/v9;->getURI(I)Ljava/lang/String;

    move-result-object v5

    aput-object v5, v3, v4

    .line 19
    iget-object v3, p2, Lׅ/v9;->B:[Ljava/lang/String;

    add-int/lit8 v5, v4, 0x1

    invoke-virtual {p1, v2}, Lׅ/v9;->getLocalName(I)Ljava/lang/String;

    move-result-object v6

    aput-object v6, v3, v5

    .line 20
    iget-object v3, p2, Lׅ/v9;->B:[Ljava/lang/String;

    add-int/lit8 v5, v4, 0x2

    invoke-virtual {p1, v2}, Lׅ/v9;->getQName(I)Ljava/lang/String;

    move-result-object v6

    aput-object v6, v3, v5

    .line 21
    iget-object v3, p2, Lׅ/v9;->B:[Ljava/lang/String;

    add-int/lit8 v5, v4, 0x3

    invoke-virtual {p1, v2}, Lׅ/v9;->getType(I)Ljava/lang/String;

    move-result-object v6

    aput-object v6, v3, v5

    .line 22
    iget-object v3, p2, Lׅ/v9;->B:[Ljava/lang/String;

    add-int/lit8 v4, v4, 0x4

    invoke-virtual {p1, v2}, Lׅ/v9;->getValue(I)Ljava/lang/String;

    move-result-object v5

    aput-object v5, v3, v4

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    .line 23
    :cond_1
    iput-object p2, p0, Lׅ/lz;->А:Ljava/lang/Object;

    goto :goto_2

    .line 24
    :cond_2
    new-instance p1, Lׅ/v9;

    invoke-direct {p1}, Lׅ/v9;-><init>()V

    iput-object p1, p0, Lׅ/lz;->А:Ljava/lang/Object;

    .line 25
    :goto_2
    iput-object v0, p0, Lׅ/lz;->A:Ljava/lang/Object;

    .line 26
    iput-boolean v1, p0, Lׅ/lz;->В:Z

    return-void
.end method


# virtual methods
.method public B(Ljava/lang/String;Lׅ/sl1;J)Z
    .locals 8

    .line 1
    iget-boolean v0, p0, Lׅ/lz;->В:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_1

    .line 5
    .line 6
    iget-object v0, p0, Lׅ/lz;->А:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, [Ljava/lang/String;

    .line 9
    .line 10
    array-length v2, v0

    .line 11
    const/4 v3, 0x0

    .line 12
    :goto_0
    if-ge v3, v2, :cond_1

    .line 13
    .line 14
    aget-object v4, v0, v3

    .line 15
    .line 16
    invoke-static {p1, v4}, Lkotlin/text/StringsKt;->j(Ljava/lang/String;Ljava/lang/String;)Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-eqz v4, :cond_0

    .line 21
    .line 22
    iget-object v0, p0, Lׅ/lz;->B:Ljava/lang/Object;

    .line 23
    .line 24
    move-object v2, v0

    .line 25
    check-cast v2, Lcom/auris/audioplayer/scanner/ScanDispatcherService;

    .line 26
    .line 27
    iget-object v0, p0, Lׅ/lz;->A:Ljava/lang/Object;

    .line 28
    .line 29
    move-object v4, v0

    .line 30
    check-cast v4, Ljava/util/concurrent/ConcurrentSkipListMap;

    .line 31
    .line 32
    move-object v3, p1

    .line 33
    move-object v5, p2

    .line 34
    move-wide v6, p3

    .line 35
    invoke-static/range {v2 .. v7}, Lׅ/u31;->e(Landroid/content/Context;Ljava/lang/String;Ljava/util/concurrent/ConcurrentSkipListMap;Lׅ/sl1;J)Lׅ/f1;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    sget-object p2, Lׅ/f1;->B:Lׅ/f1;

    .line 40
    .line 41
    if-eq p1, p2, :cond_1

    .line 42
    .line 43
    const/4 p1, 0x1

    .line 44
    return p1

    .line 45
    :cond_0
    move-object v5, p2

    .line 46
    move-wide v6, p3

    .line 47
    add-int/lit8 v3, v3, 0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    return v1
.end method

.method public В(Lׅ/lz;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/lz;->B:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/mz;

    .line 4
    .line 5
    iget-object p1, p1, Lׅ/lz;->B:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p1, Lׅ/mz;

    .line 8
    .line 9
    iget v0, v0, Lׅ/mz;->A:I

    .line 10
    .line 11
    iget p1, p1, Lׅ/mz;->х:I

    .line 12
    .line 13
    and-int/2addr p1, v0

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    return p1

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    return p1
.end method
