.class public final Lׅ/sa0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/qm2;
.implements Lׅ/wv2;


# static fields
.field public static final A:Lׅ/sa0;

.field public static final H:Lׅ/sa0;

.field public static final K:Lׅ/sa0;

.field public static final X:Lׅ/sa0;

.field public static final x:Lׅ/sa0;

.field public static final y:Lׅ/sa0;

.field public static final Р:Lׅ/sa0;


# instance fields
.field public final synthetic B:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/sa0;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Lׅ/sa0;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lׅ/sa0;->A:Lׅ/sa0;

    .line 8
    .line 9
    new-instance v0, Lׅ/sa0;

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    invoke-direct {v0, v1}, Lׅ/sa0;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lׅ/sa0;->X:Lׅ/sa0;

    .line 16
    .line 17
    new-instance v0, Lׅ/sa0;

    .line 18
    .line 19
    const/4 v1, 0x4

    .line 20
    invoke-direct {v0, v1}, Lׅ/sa0;-><init>(I)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lׅ/sa0;->x:Lׅ/sa0;

    .line 24
    .line 25
    new-instance v0, Lׅ/sa0;

    .line 26
    .line 27
    const/4 v1, 0x5

    .line 28
    invoke-direct {v0, v1}, Lׅ/sa0;-><init>(I)V

    .line 29
    .line 30
    .line 31
    sput-object v0, Lׅ/sa0;->y:Lׅ/sa0;

    .line 32
    .line 33
    new-instance v0, Lׅ/sa0;

    .line 34
    .line 35
    const/4 v1, 0x6

    .line 36
    invoke-direct {v0, v1}, Lׅ/sa0;-><init>(I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lׅ/sa0;->K:Lׅ/sa0;

    .line 40
    .line 41
    new-instance v0, Lׅ/sa0;

    .line 42
    .line 43
    const/4 v1, 0x7

    .line 44
    invoke-direct {v0, v1}, Lׅ/sa0;-><init>(I)V

    .line 45
    .line 46
    .line 47
    sput-object v0, Lׅ/sa0;->H:Lׅ/sa0;

    .line 48
    .line 49
    new-instance v0, Lׅ/sa0;

    .line 50
    .line 51
    const/16 v1, 0x8

    .line 52
    .line 53
    invoke-direct {v0, v1}, Lׅ/sa0;-><init>(I)V

    .line 54
    .line 55
    .line 56
    sput-object v0, Lׅ/sa0;->Р:Lׅ/sa0;

    .line 57
    .line 58
    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/sa0;->B:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static final B(I)V
    .locals 2

    .line 1
    sget-object v0, Lׅ/ji0;->P:Lׅ/yf0;

    .line 2
    .line 3
    iget v1, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    if-nez v1, :cond_2

    .line 6
    .line 7
    if-nez p0, :cond_2

    .line 8
    .line 9
    sget-object p0, Lׅ/ji0;->О:Lׅ/yx1;

    .line 10
    .line 11
    iget-object p0, p0, Lׅ/zx1;->А:Ljava/lang/String;

    .line 12
    .line 13
    if-eqz p0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-nez p0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p0, 0x2

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 25
    :cond_2
    :goto_1
    if-eqz p0, :cond_3

    .line 26
    .line 27
    if-eq v1, p0, :cond_3

    .line 28
    .line 29
    invoke-virtual {v0, p0}, Lׅ/zf0;->у(I)V

    .line 30
    .line 31
    .line 32
    :cond_3
    return-void
.end method

.method public static x(Ljava/lang/String;Ljava/lang/String;)Lׅ/jc0;
    .locals 2

    .line 1
    sget-object v0, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 2
    .line 3
    const-string v1, "charset"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lׅ/jc0;

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-direct {v1, p0, p1}, Lׅ/jc0;-><init>(Ljava/lang/String;[B)V

    .line 15
    .line 16
    .line 17
    return-object v1
.end method

.method public static А(Ljava/util/List;)Ljava/util/ArrayList;
    .locals 4

    .line 1
    const-string v0, "protocols"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    move-object v2, v1

    .line 26
    check-cast v2, Lokhttp3/Protocol;

    .line 27
    .line 28
    sget-object v3, Lokhttp3/Protocol;->HTTP_1_0:Lokhttp3/Protocol;

    .line 29
    .line 30
    if-eq v2, v3, :cond_0

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    new-instance p0, Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;)I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    invoke-direct {p0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    const/4 v2, 0x0

    .line 50
    :goto_1
    if-ge v2, v1, :cond_2

    .line 51
    .line 52
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    add-int/lit8 v2, v2, 0x1

    .line 57
    .line 58
    check-cast v3, Lokhttp3/Protocol;

    .line 59
    .line 60
    invoke-virtual {v3}, Lokhttp3/Protocol;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_2
    return-object p0
.end method

.method public static final В(I)Ljava/lang/String;
    .locals 4

    .line 1
    sget-object v0, Lׅ/ue1;->P:[Ljava/lang/String;

    .line 2
    .line 3
    const/high16 v0, 0x40000000    # 2.0f

    .line 4
    .line 5
    and-int/2addr v0, p0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const-string v0, " DESC"

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const-string v0, ""

    .line 12
    .line 13
    :goto_0
    const v1, -0x40000001    # -1.9999999f

    .line 14
    .line 15
    .line 16
    and-int/2addr p0, v1

    .line 17
    const-string v1, "genre COLLATE NOCASE "

    .line 18
    .line 19
    if-eqz p0, :cond_3

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    const-string v3, ", genre COLLATE NOCASE "

    .line 23
    .line 24
    if-eq p0, v2, :cond_2

    .line 25
    .line 26
    const/4 v2, 0x2

    .line 27
    if-eq p0, v2, :cond_1

    .line 28
    .line 29
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :cond_1
    const-string p0, "genres.num_files"

    .line 35
    .line 36
    :goto_1
    invoke-static {p0, v0, v3, v0}, Lׅ/hw1;->Р(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0

    .line 41
    :cond_2
    const-string p0, "genres.created_at"

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_3
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method

.method public static х(Ljava/util/List;)[B
    .locals 5

    .line 1
    const-string v0, "protocols"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lokio/Buffer;

    .line 7
    .line 8
    invoke-direct {v0}, Lokio/Buffer;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Lׅ/sa0;->А(Ljava/util/List;)Ljava/util/ArrayList;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x0

    .line 20
    :goto_0
    if-ge v2, v1, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    add-int/lit8 v2, v2, 0x1

    .line 27
    .line 28
    check-cast v3, Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    invoke-virtual {v0, v4}, Lokio/Buffer;->writeByte(I)Lokio/Buffer;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v3}, Lokio/Buffer;->writeUtf8(Ljava/lang/String;)Lokio/Buffer;

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-virtual {v0}, Lokio/Buffer;->readByteArray()[B

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0
.end method


# virtual methods
.method public A(Ljava/lang/Class;)Lׅ/dw2;
    .locals 3

    .line 9
    const-class v0, Lׅ/jv2;

    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 10
    :try_start_0
    invoke-virtual {p1, v0}, Ljava/lang/Class;->asSubclass(Ljava/lang/Class;)Ljava/lang/Class;

    move-result-object v0

    .line 11
    invoke-static {v0}, Lׅ/jv2;->К(Ljava/lang/Class;)Lׅ/jv2;

    move-result-object v0

    const/4 v1, 0x3

    const/4 v2, 0x0

    .line 12
    invoke-virtual {v0, v1, v2}, Lׅ/jv2;->x(ILׅ/jv2;)Ljava/lang/Object;

    move-result-object v0

    .line 13
    check-cast v0, Lׅ/dw2;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception v0

    new-instance v1, Ljava/lang/RuntimeException;

    .line 14
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    const-string v2, "Unable to get message info for "

    invoke-virtual {v2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1

    .line 15
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 16
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    const-string v1, "Unsupported message type: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public A(Ljava/lang/Class;)Lׅ/zm2;
    .locals 3

    .line 1
    const-class v0, Lׅ/tl2;

    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 2
    :try_start_0
    invoke-virtual {p1, v0}, Ljava/lang/Class;->asSubclass(Ljava/lang/Class;)Ljava/lang/Class;

    move-result-object v0

    .line 3
    invoke-static {v0}, Lׅ/tl2;->x(Ljava/lang/Class;)Lׅ/tl2;

    move-result-object v0

    const/4 v1, 0x3

    .line 4
    invoke-virtual {v0, v1}, Lׅ/tl2;->A(I)Ljava/lang/Object;

    move-result-object v0

    .line 5
    check-cast v0, Lׅ/zm2;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception v0

    new-instance v1, Ljava/lang/RuntimeException;

    .line 6
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    const-string v2, "Unable to get message info for "

    invoke-virtual {v2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1

    .line 7
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 8
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    const-string v1, "Unsupported message type: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public X(Ljava/lang/Class;)Z
    .locals 1

    .line 1
    iget v0, p0, Lׅ/sa0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const-class v0, Lׅ/jv2;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1

    .line 13
    :pswitch_0
    const-class v0, Lׅ/tl2;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1

    .line 20
    nop

    .line 21
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method

.method public y(Ljava/lang/Object;)Lׅ/rh0;
    .locals 5

    .line 1
    check-cast p1, Lׅ/zl1;

    .line 2
    .line 3
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p1}, Ljava/lang/Thread;->isAlive()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    const-wide/32 v3, 0xea60

    .line 15
    .line 16
    .line 17
    :try_start_0
    invoke-virtual {p1, v3, v4}, Ljava/lang/Thread;->join(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catch_0
    nop

    .line 22
    const/4 v0, 0x1

    .line 23
    :cond_0
    :goto_0
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move v2, v0

    .line 31
    :goto_1
    new-instance v0, Lׅ/rh0;

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/lang/Thread;->isAlive()Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    invoke-direct {v0, p1, v2}, Lׅ/rh0;-><init>(ZZ)V

    .line 38
    .line 39
    .line 40
    return-object v0
.end method

.method public Х(ILjava/lang/Object;)Lׅ/ya2;
    .locals 4

    .line 1
    check-cast p2, Lׅ/zl1;

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/Thread;->isAlive()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance p1, Lׅ/ya2;

    .line 12
    .line 13
    invoke-direct {p1, v2, v2, v1}, Lׅ/ya2;-><init>(ZILjava/lang/Exception;)V

    .line 14
    .line 15
    .line 16
    return-object p1

    .line 17
    :cond_0
    iget-object v0, p2, Lׅ/zl1;->р:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    invoke-virtual {v0, v2, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    new-instance p1, Lׅ/ya2;

    .line 27
    .line 28
    invoke-direct {p1, v2, v2, v1}, Lׅ/ya2;-><init>(ZILjava/lang/Exception;)V

    .line 29
    .line 30
    .line 31
    return-object p1

    .line 32
    :cond_1
    iget v0, p2, Lׅ/zl1;->Р:I

    .line 33
    .line 34
    add-int/2addr v0, p1

    .line 35
    iput v2, p2, Lׅ/zl1;->Р:I

    .line 36
    .line 37
    new-instance p1, Lׅ/ya2;

    .line 38
    .line 39
    :try_start_0
    iget-object v2, p2, Lׅ/zl1;->y:Lcom/maxmpz/audioplayer/scanner/TagReader;

    .line 40
    .line 41
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/scanner/TagReader;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :catch_0
    move-exception v1

    .line 46
    :goto_0
    :try_start_1
    iget-object p2, p2, Lׅ/zl1;->K:Lׅ/y30;

    .line 47
    .line 48
    invoke-virtual {p2}, Lׅ/y30;->close()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :catch_1
    move-exception p2

    .line 53
    if-eqz v1, :cond_2

    .line 54
    .line 55
    invoke-static {v1, p2}, Lkotlin/LazyKt;->В(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_2
    move-object v1, p2

    .line 60
    :goto_1
    invoke-direct {p1, v3, v0, v1}, Lׅ/ya2;-><init>(ZILjava/lang/Exception;)V

    .line 61
    .line 62
    .line 63
    return-object p1
.end method
