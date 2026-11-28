.class public final LD8/f;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LD8/f;

.field public static final b:LD8/c;

.field public static final c:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/String;",
            "LD8/b;",
            ">;"
        }
    .end annotation
.end field

.field public static final d:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/String;",
            "LNj/r0;",
            ">;"
        }
    .end annotation
.end field

.field public static final e:Lcom/apple/android/medialibrary/library/MediaLibrary;

.field public static final f:J


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, LD8/f;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LD8/f;->a:LD8/f;

    .line 7
    .line 8
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 9
    .line 10
    new-instance v1, LD8/f$b;

    .line 11
    .line 12
    invoke-direct {v1, v0}, Lei/a;-><init>(Lei/e$b;)V

    .line 13
    .line 14
    .line 15
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 16
    .line 17
    sget-object v0, LXj/b;->b:LXj/b;

    .line 18
    .line 19
    const/4 v2, 0x5

    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-virtual {v0, v2, v3}, LXj/b;->v0(ILjava/lang/String;)LNj/C;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-static {v2, v0}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-interface {v0, v1}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    new-instance v1, LD8/c;

    .line 42
    .line 43
    invoke-direct {v1, v0}, LD8/c;-><init>(LUj/d;)V

    .line 44
    .line 45
    .line 46
    sput-object v1, LD8/f;->b:LD8/c;

    .line 47
    .line 48
    new-instance v2, Ljava/util/concurrent/ConcurrentHashMap;

    .line 49
    .line 50
    invoke-direct {v2}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 51
    .line 52
    .line 53
    sput-object v2, LD8/f;->c:Ljava/util/concurrent/ConcurrentHashMap;

    .line 54
    .line 55
    new-instance v2, Ljava/util/concurrent/ConcurrentHashMap;

    .line 56
    .line 57
    invoke-direct {v2}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 58
    .line 59
    .line 60
    sput-object v2, LD8/f;->d:Ljava/util/concurrent/ConcurrentHashMap;

    .line 61
    .line 62
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    sput-object v2, LD8/f;->e:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 67
    .line 68
    sget v2, LHj/a;->d:I

    .line 69
    .line 70
    const-wide/16 v4, 0x1e

    .line 71
    .line 72
    sget-object v2, LHj/c;->DAYS:LHj/c;

    .line 73
    .line 74
    invoke-static {v4, v5, v2}, LGj/a;->v(JLHj/c;)J

    .line 75
    .line 76
    .line 77
    move-result-wide v4

    .line 78
    invoke-static {v4, v5}, LHj/a;->n(J)J

    .line 79
    .line 80
    .line 81
    move-result-wide v4

    .line 82
    sput-wide v4, LD8/f;->f:J

    .line 83
    .line 84
    iget-object v1, v1, LD8/c;->b:LQj/o0;

    .line 85
    .line 86
    invoke-static {v1}, Lcom/apple/android/music/library3/Q0;->e(LQj/o0;)LQj/k0;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    new-instance v2, LD8/f$a;

    .line 91
    .line 92
    const/4 v4, 0x2

    .line 93
    invoke-direct {v2, v4, v3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 94
    .line 95
    .line 96
    new-instance v3, LQj/b0;

    .line 97
    .line 98
    invoke-direct {v3, v1, v2}, LQj/b0;-><init>(LQj/g;Loi/p;)V

    .line 99
    .line 100
    .line 101
    invoke-static {v3, v0}, Lcom/apple/android/music/library3/Q0;->B(LQj/g;LNj/G;)LNj/J0;

    .line 102
    .line 103
    .line 104
    return-void
.end method

.method public static final a(LD8/f;LD8/c$a;Lgi/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p2, LD8/g;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p2

    .line 9
    check-cast v0, LD8/g;

    .line 10
    .line 11
    iget v1, v0, LD8/g;->d:I

    .line 12
    .line 13
    const/high16 v2, -0x80000000

    .line 14
    .line 15
    and-int v3, v1, v2

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iput v1, v0, LD8/g;->d:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, LD8/g;

    .line 24
    .line 25
    invoke-direct {v0, p0, p2}, LD8/g;-><init>(LD8/f;Lgi/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p2, v0, LD8/g;->b:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v2, v0, LD8/g;->d:I

    .line 33
    .line 34
    sget-object v3, LD8/f;->c:Ljava/util/concurrent/ConcurrentHashMap;

    .line 35
    .line 36
    const/4 v4, 0x1

    .line 37
    if-eqz v2, :cond_2

    .line 38
    .line 39
    if-ne v2, v4, :cond_1

    .line 40
    .line 41
    iget-object p0, v0, LD8/g;->a:Ljava/lang/String;

    .line 42
    .line 43
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    .line 51
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p0

    .line 55
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    iget-object p2, p1, LD8/c$a;->a:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v3, p2}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    check-cast v2, LD8/b;

    .line 65
    .line 66
    if-eqz v2, :cond_3

    .line 67
    .line 68
    iget-object v2, v2, LD8/b;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_3
    const/4 v2, 0x0

    .line 72
    :goto_1
    sget-object v5, LD8/c$b;->FAILED:LD8/c$b;

    .line 73
    .line 74
    iget-object v6, p1, LD8/c$a;->b:LD8/c$b;

    .line 75
    .line 76
    iget-object p1, p1, LD8/c$a;->c:Ljava/lang/String;

    .line 77
    .line 78
    if-ne v6, v5, :cond_4

    .line 79
    .line 80
    invoke-static {p1}, LD8/f;->d(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    goto :goto_3

    .line 84
    :cond_4
    iput-object p2, v0, LD8/g;->a:Ljava/lang/String;

    .line 85
    .line 86
    iput v4, v0, LD8/g;->d:I

    .line 87
    .line 88
    invoke-virtual {p0, v2, p1, v0}, LD8/f;->e(Lcom/apple/android/music/model/BaseContentItem;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    if-ne p0, v1, :cond_5

    .line 93
    .line 94
    return-object v1

    .line 95
    :cond_5
    move-object p0, p2

    .line 96
    :goto_2
    move-object p2, p0

    .line 97
    :goto_3
    invoke-virtual {v3, p2}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    sget-object p0, LD8/f;->d:Ljava/util/concurrent/ConcurrentHashMap;

    .line 101
    .line 102
    invoke-virtual {p0, p2}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 106
    .line 107
    return-object p0
.end method

.method public static b(LD8/b;)V
    .locals 7

    .line 1
    iget-object v0, p0, LD8/b;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    sget-object v0, LD8/f;->c:Ljava/util/concurrent/ConcurrentHashMap;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    sget-object v3, LD8/f;->d:Ljava/util/concurrent/ConcurrentHashMap;

    .line 17
    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    invoke-virtual {v3, v1}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    invoke-virtual {v3, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, LNj/r0;

    .line 31
    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    invoke-interface {v2}, LNj/r0;->e0()Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    const/4 v4, 0x1

    .line 39
    if-ne v2, v4, :cond_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    return-void

    .line 43
    :cond_1
    :goto_0
    invoke-virtual {v0, v1, p0}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    sget-object v0, LD8/f;->b:LD8/c;

    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    sget-object v2, LD8/f;->a:LD8/f;

    .line 52
    .line 53
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    invoke-static {}, LD8/f;->c()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    sget-object v4, LNj/Y;->a:LXj/c;

    .line 61
    .line 62
    sget-object v4, LXj/b;->b:LXj/b;

    .line 63
    .line 64
    new-instance v5, LD8/d;

    .line 65
    .line 66
    const/4 v6, 0x0

    .line 67
    invoke-direct {v5, p0, v0, v2, v6}, LD8/d;-><init>(LD8/b;LD8/c;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 68
    .line 69
    .line 70
    iget-object p0, v0, LD8/c;->a:LUj/d;

    .line 71
    .line 72
    const/4 v0, 0x2

    .line 73
    invoke-static {p0, v4, v6, v5, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-virtual {v3, v1, p0}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method public static c()Ljava/lang/String;
    .locals 6

    .line 1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->dsid()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "SHA-256"

    .line 18
    .line 19
    invoke-static {v1}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    sget-object v2, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 24
    .line 25
    invoke-virtual {v0, v2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v2, "getBytes(...)"

    .line 30
    .line 31
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1, v0}, Ljava/security/MessageDigest;->digest([B)[B

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const-string v1, "digest(...)"

    .line 39
    .line 40
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    array-length v1, v0

    .line 44
    const-string v2, ""

    .line 45
    .line 46
    const/4 v3, 0x0

    .line 47
    :goto_0
    if-ge v3, v1, :cond_0

    .line 48
    .line 49
    aget-byte v4, v0, v3

    .line 50
    .line 51
    invoke-static {v4}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    filled-new-array {v4}, [Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    const/4 v5, 0x1

    .line 60
    invoke-static {v4, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    const-string v5, "%02x"

    .line 65
    .line 66
    invoke-static {v5, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    invoke-static {v2, v4}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    add-int/lit8 v3, v3, 0x1

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_0
    return-object v2
.end method

.method public static d(Ljava/lang/String;)V
    .locals 1

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, Ljava/io/File;

    .line 11
    .line 12
    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_1

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 22
    .line 23
    .line 24
    :cond_1
    :goto_0
    return-void
.end method


# virtual methods
.method public final e(Lcom/apple/android/music/model/BaseContentItem;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    instance-of v2, v1, LD8/h;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, LD8/h;

    .line 11
    .line 12
    iget v3, v2, LD8/h;->e:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, LD8/h;->e:I

    .line 22
    .line 23
    :goto_0
    move-object v13, v2

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    new-instance v2, LD8/h;

    .line 26
    .line 27
    invoke-direct {v2, v0, v1}, LD8/h;-><init>(LD8/f;Lgi/c;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :goto_1
    iget-object v1, v13, LD8/h;->c:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v14, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 34
    .line 35
    iget v2, v13, LD8/h;->e:I

    .line 36
    .line 37
    const/4 v15, 0x1

    .line 38
    if-eqz v2, :cond_2

    .line 39
    .line 40
    if-ne v2, v15, :cond_1

    .line 41
    .line 42
    iget-object v0, v13, LD8/h;->b:Ljava/lang/String;

    .line 43
    .line 44
    iget-object v2, v13, LD8/h;->a:LD8/f;

    .line 45
    .line 46
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    move-object/from16 v16, v1

    .line 50
    .line 51
    move-object v1, v0

    .line 52
    move-object v0, v2

    .line 53
    move-object/from16 v2, v16

    .line 54
    .line 55
    goto/16 :goto_8

    .line 56
    .line 57
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 58
    .line 59
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 60
    .line 61
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw v0

    .line 65
    :cond_2
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    if-eqz v1, :cond_d

    .line 73
    .line 74
    move-object v5, v1

    .line 75
    check-cast v5, Lcom/apple/android/medialibrary/library/a;

    .line 76
    .line 77
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_d

    .line 82
    .line 83
    if-eqz p2, :cond_d

    .line 84
    .line 85
    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->length()I

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    if-nez v1, :cond_3

    .line 90
    .line 91
    goto/16 :goto_9

    .line 92
    .line 93
    :cond_3
    new-instance v1, LM6/a;

    .line 94
    .line 95
    invoke-static/range {p1 .. p1}, LM6/d;->a(Lcom/apple/android/music/model/CollectionItemView;)LM6/d;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    const-string v3, "create(...)"

    .line 100
    .line 101
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    sget-object v9, LM6/b;->LYRICS:LM6/b;

    .line 105
    .line 106
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    const/4 v4, 0x0

    .line 111
    if-eqz v3, :cond_4

    .line 112
    .line 113
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/model/BagConfig;->getOfflineLyricsTTL()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    goto :goto_2

    .line 118
    :cond_4
    move-object v3, v4

    .line 119
    :goto_2
    sget-wide v6, LD8/f;->f:J

    .line 120
    .line 121
    if-eqz v3, :cond_a

    .line 122
    .line 123
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 124
    .line 125
    .line 126
    move-result v8

    .line 127
    if-nez v8, :cond_5

    .line 128
    .line 129
    goto :goto_6

    .line 130
    :cond_5
    sget-object v8, LD8/a;->a:LD8/a;

    .line 131
    .line 132
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 133
    .line 134
    .line 135
    const-string v8, "PT"

    .line 136
    .line 137
    const/4 v10, 0x0

    .line 138
    invoke-static {v3, v8, v10}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 139
    .line 140
    .line 141
    move-result v8

    .line 142
    if-eqz v8, :cond_6

    .line 143
    .line 144
    invoke-static {v3}, LD8/a;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    goto :goto_5

    .line 149
    :cond_6
    const-string v8, "P"

    .line 150
    .line 151
    invoke-static {v3, v8, v10}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 152
    .line 153
    .line 154
    move-result v11

    .line 155
    if-eqz v11, :cond_9

    .line 156
    .line 157
    const/16 v4, 0x54

    .line 158
    .line 159
    const/4 v11, 0x6

    .line 160
    invoke-static {v3, v4, v10, v11}, LGj/A;->N(Ljava/lang/CharSequence;CII)I

    .line 161
    .line 162
    .line 163
    move-result v4

    .line 164
    const/4 v11, -0x1

    .line 165
    if-eq v4, v11, :cond_8

    .line 166
    .line 167
    invoke-virtual {v3, v10, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v10

    .line 171
    const-string v11, "substring(...)"

    .line 172
    .line 173
    invoke-static {v10, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 177
    .line 178
    .line 179
    move-result v12

    .line 180
    invoke-virtual {v3, v4, v12}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v3

    .line 184
    invoke-static {v3, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v8, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v3

    .line 191
    invoke-static {v10}, LD8/a;->b(Ljava/lang/String;)J

    .line 192
    .line 193
    .line 194
    move-result-wide v10

    .line 195
    invoke-static {v3}, LD8/a;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 196
    .line 197
    .line 198
    move-result-object v3

    .line 199
    if-eqz v3, :cond_7

    .line 200
    .line 201
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 202
    .line 203
    .line 204
    move-result-wide v3

    .line 205
    goto :goto_3

    .line 206
    :cond_7
    const-wide/16 v3, 0x0

    .line 207
    .line 208
    :goto_3
    add-long/2addr v10, v3

    .line 209
    goto :goto_4

    .line 210
    :cond_8
    invoke-static {v3}, LD8/a;->b(Ljava/lang/String;)J

    .line 211
    .line 212
    .line 213
    move-result-wide v10

    .line 214
    :goto_4
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 215
    .line 216
    .line 217
    move-result-object v4

    .line 218
    :cond_9
    :goto_5
    if-eqz v4, :cond_a

    .line 219
    .line 220
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 221
    .line 222
    .line 223
    move-result-wide v6

    .line 224
    :cond_a
    :goto_6
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 225
    .line 226
    .line 227
    move-result-wide v3

    .line 228
    add-long v10, v3, v6

    .line 229
    .line 230
    const-wide/16 v6, 0x0

    .line 231
    .line 232
    const/4 v8, 0x0

    .line 233
    move-object v3, v5

    .line 234
    const-wide/16 v4, 0x0

    .line 235
    .line 236
    const/16 v12, 0x1c

    .line 237
    .line 238
    move-object/from16 p1, v3

    .line 239
    .line 240
    move-object/from16 v3, p2

    .line 241
    .line 242
    invoke-direct/range {v1 .. v12}, LM6/a;-><init>(LM6/d;Ljava/lang/String;JJLcom/apple/android/music/model/AudioCapability;LM6/b;JI)V

    .line 243
    .line 244
    .line 245
    move-object/from16 v16, v3

    .line 246
    .line 247
    move-object v3, v1

    .line 248
    move-object/from16 v1, v16

    .line 249
    .line 250
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 251
    .line 252
    .line 253
    move-result v2

    .line 254
    if-eqz v2, :cond_b

    .line 255
    .line 256
    move-object/from16 v5, p1

    .line 257
    .line 258
    iget-object v2, v5, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 259
    .line 260
    sget-object v4, Lcom/apple/android/medialibrary/library/MediaLibrary$d;->SourceLibraryPage:Lcom/apple/android/medialibrary/library/MediaLibrary$d;

    .line 261
    .line 262
    iget-object v6, v5, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 263
    .line 264
    iget-object v7, v5, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 265
    .line 266
    invoke-static/range {v2 .. v7}, LI6/j;->v(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LM6/a;Lcom/apple/android/medialibrary/library/MediaLibrary$d;Lcom/apple/android/medialibrary/library/a;LE6/a;LE5/b;)LMh/g;

    .line 267
    .line 268
    .line 269
    move-result-object v2

    .line 270
    goto :goto_7

    .line 271
    :cond_b
    move-object/from16 v5, p1

    .line 272
    .line 273
    new-instance v2, LA6/b;

    .line 274
    .line 275
    new-instance v3, Ljava/lang/StringBuilder;

    .line 276
    .line 277
    const-string v4, "setItemLyricsDownloaded() error, state = "

    .line 278
    .line 279
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    iget-object v4, v5, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 283
    .line 284
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 285
    .line 286
    .line 287
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v3

    .line 291
    invoke-direct {v2, v3}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 292
    .line 293
    .line 294
    invoke-static {v2}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 295
    .line 296
    .line 297
    move-result-object v2

    .line 298
    :goto_7
    iput-object v0, v13, LD8/h;->a:LD8/f;

    .line 299
    .line 300
    iput-object v1, v13, LD8/h;->b:Ljava/lang/String;

    .line 301
    .line 302
    iput v15, v13, LD8/h;->e:I

    .line 303
    .line 304
    invoke-static {v2, v13}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-result-object v2

    .line 308
    if-ne v2, v14, :cond_c

    .line 309
    .line 310
    return-object v14

    .line 311
    :cond_c
    :goto_8
    const-string v3, "toSuspendable(...)"

    .line 312
    .line 313
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 314
    .line 315
    .line 316
    check-cast v2, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 317
    .line 318
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 319
    .line 320
    .line 321
    move-result-object v2

    .line 322
    sget-object v3, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 323
    .line 324
    if-eq v2, v3, :cond_e

    .line 325
    .line 326
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 327
    .line 328
    .line 329
    invoke-static {v1}, LD8/f;->d(Ljava/lang/String;)V

    .line 330
    .line 331
    .line 332
    goto :goto_a

    .line 333
    :cond_d
    :goto_9
    move-object/from16 v1, p2

    .line 334
    .line 335
    invoke-static {v1}, LD8/f;->d(Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    :cond_e
    :goto_a
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 339
    .line 340
    return-object v0
.end method
