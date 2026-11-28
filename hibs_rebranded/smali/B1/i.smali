.class public final LB1/i;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LB1/i$b;,
        LB1/i$d;,
        LB1/i$c;,
        LB1/i$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAliyunpanDownloader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AliyunpanDownloader.kt\ncom/alicloud/databox/opensdk/io/AliyunpanDownloader\n+ 2 AliyunpanException.kt\ncom/alicloud/databox/opensdk/AliyunpanException$Companion\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,500:1\n19#2:501\n19#2:502\n19#2:503\n19#2:504\n19#2:505\n19#2:506\n19#2:507\n19#2:516\n819#3:508\n847#3,2:509\n1549#3:512\n1620#3,3:513\n1549#3:517\n1620#3,3:518\n1#4:511\n*S KotlinDebug\n*F\n+ 1 AliyunpanDownloader.kt\ncom/alicloud/databox/opensdk/io/AliyunpanDownloader\n*L\n71#1:501\n343#1:502\n355#1:503\n93#1:504\n98#1:505\n103#1:506\n170#1:507\n207#1:516\n187#1:508\n187#1:509,2\n202#1:512\n202#1:513,3\n211#1:517\n211#1:518,3\n*E\n"
.end annotation


# static fields
.field public static final g:LB1/i$a;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public static final h:Ljava/lang/String; = "AliyunpanDownloader"
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public static final i:Ljava/lang/String; = "file"
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public static final j:I = 0x2

.field public static final k:I = 0x3

.field public static final l:J = 0x200000L


# instance fields
.field public final a:Ly1/n;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final b:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final c:Landroid/os/Handler;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final d:Ljava/util/concurrent/ExecutorService;

.field public final e:LB1/i$f;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final f:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "LB1/i$c;",
            "Ljava/util/concurrent/Future<",
            "*>;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LB1/i$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LB1/i$a;-><init>(Lzc/w;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LB1/i;->g:LB1/i$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ly1/n;Ljava/lang/String;)V
    .locals 1
    .param p1    # Ly1/n;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    const-string v0, "client"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "downloadFolderPath"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LB1/i;->a:Ly1/n;

    .line 15
    .line 16
    iput-object p2, p0, LB1/i;->b:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p1}, Ly1/n;->A()Landroid/os/Handler;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, LB1/i;->c:Landroid/os/Handler;

    .line 23
    .line 24
    new-instance p1, LB1/i$e;

    .line 25
    .line 26
    invoke-direct {p1}, LB1/i$e;-><init>()V

    .line 27
    .line 28
    .line 29
    const/4 p2, 0x2

    .line 30
    invoke-static {p2, p1}, Ljava/util/concurrent/Executors;->newFixedThreadPool(ILjava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, LB1/i;->d:Ljava/util/concurrent/ExecutorService;

    .line 35
    .line 36
    new-instance p1, LB1/i$f;

    .line 37
    .line 38
    invoke-direct {p1}, LB1/i$f;-><init>()V

    .line 39
    .line 40
    .line 41
    iput-object p1, p0, LB1/i;->e:LB1/i$f;

    .line 42
    .line 43
    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 44
    .line 45
    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 46
    .line 47
    .line 48
    iput-object p1, p0, LB1/i;->f:Ljava/util/concurrent/ConcurrentHashMap;

    .line 49
    .line 50
    sget-object p1, Ly1/x;->a:Ly1/x;

    .line 51
    .line 52
    const-string p2, "AliyunpanDownloader"

    .line 53
    .line 54
    const-string v0, "AliyunpanDownloader init"

    .line 55
    .line 56
    invoke-virtual {p1, p2, v0}, Ly1/x;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public static final B(LB1/i$c;Ljava/lang/Exception;LB1/i;)V
    .locals 3

    .line 1
    const-string v0, "$downloadTask"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$e"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "this$0"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, LB1/i$c;->p()Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Ly1/w;

    .line 35
    .line 36
    new-instance v2, LB1/j$a$c;

    .line 37
    .line 38
    invoke-direct {v2, p1}, LB1/j$a$c;-><init>(Ljava/lang/Exception;)V

    .line 39
    .line 40
    .line 41
    invoke-interface {v1, v2}, Ly1/w;->accept(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    iget-object p1, p2, LB1/i;->f:Ljava/util/concurrent/ConcurrentHashMap;

    .line 46
    .line 47
    invoke-virtual {p1, p0}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public static final D(LB1/i;LB1/i$c;Ljava/util/List;Ljava/util/Set;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$downloadTask"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "$chunkList"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "$doneChunkSet"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, LB1/i;->f:Ljava/util/concurrent/ConcurrentHashMap;

    .line 22
    .line 23
    invoke-virtual {p0, p1, p2, p3}, LB1/i;->t(LB1/i$c;Ljava/util/List;Ljava/util/Set;)Ljava/util/concurrent/Future;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-interface {v0, p1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    sget-object p0, Ly1/x;->a:Ly1/x;

    .line 31
    .line 32
    const-string p1, "AliyunpanDownloader"

    .line 33
    .line 34
    const-string p2, "downloadLoop next"

    .line 35
    .line 36
    invoke-virtual {p0, p1, p2}, Ly1/x;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public static final F(LB1/i$c;JJ)V
    .locals 2

    .line 1
    const-string v0, "$downloadTask"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LB1/i$c;->p()Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Ly1/w;

    .line 25
    .line 26
    new-instance v1, LB1/j$a$d;

    .line 27
    .line 28
    invoke-direct {v1, p1, p2, p3, p4}, LB1/j$a$d;-><init>(JJ)V

    .line 29
    .line 30
    .line 31
    invoke-interface {v0, v1}, Ly1/w;->accept(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    return-void
.end method

.method public static final H(LB1/i$c;)V
    .locals 2

    .line 1
    const-string v0, "$downloadTask"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LB1/i$c;->p()Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Ly1/w;

    .line 25
    .line 26
    sget-object v1, LB1/j$a$e;->a:LB1/j$a$e;

    .line 27
    .line 28
    invoke-interface {v0, v1}, Ly1/w;->accept(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    return-void
.end method

.method public static synthetic a(LB1/i$c;Ljava/lang/Exception;LB1/i;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LB1/i;->B(LB1/i$c;Ljava/lang/Exception;LB1/i;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(LB1/i$c;)V
    .locals 0

    .line 1
    invoke-static {p0}, LB1/i;->H(LB1/i$c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(LB1/i$c;JJ)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, LB1/i;->F(LB1/i$c;JJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(LB1/i$c;LB1/i;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LB1/i;->x(LB1/i$c;LB1/i;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(LB1/i;LB1/i$c;Ljava/util/List;Ljava/util/Set;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, LB1/i;->D(LB1/i;LB1/i$c;Ljava/util/List;Ljava/util/Set;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(LB1/i$c;Ljava/lang/String;LB1/i;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LB1/i;->z(LB1/i$c;Ljava/lang/String;LB1/i;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g(Ly1/w;Ly1/w;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;LB1/i;Ly1/z;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, LB1/i;->n(Ly1/w;Ly1/w;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;LB1/i;Ly1/z;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic h(LB1/i$c;LB1/i;Ljava/util/List;Ljava/util/Set;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, LB1/i;->u(LB1/i$c;LB1/i;Ljava/util/List;Ljava/util/Set;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic i(LB1/i;LB1/i$c;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LB1/i;->o(LB1/i$c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic j(LB1/i;LB1/i$c;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LB1/i;->s(LB1/i$c;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic k(LB1/i;)Ly1/n;
    .locals 0

    .line 1
    iget-object p0, p0, LB1/i;->a:Ly1/n;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic m(LB1/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ly1/w;Ly1/w;ILjava/lang/Object;)V
    .locals 6

    .line 1
    and-int/lit8 p6, p6, 0x4

    .line 2
    .line 3
    if-eqz p6, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    move-object v3, p3

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move-object v4, p4

    .line 11
    move-object v5, p5

    .line 12
    invoke-virtual/range {v0 .. v5}, LB1/i;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ly1/w;Ly1/w;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static final n(Ly1/w;Ly1/w;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;LB1/i;Ly1/z;)V
    .locals 14

    .line 1
    move-object v0, p0

    .line 2
    move-object v1, p1

    .line 3
    const-string v2, "$onFailure"

    .line 4
    .line 5
    invoke-static {p0, v2}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v2, "$onSuccess"

    .line 9
    .line 10
    invoke-static {p1, v2}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v2, "$driveId"

    .line 14
    .line 15
    move-object/from16 v4, p2

    .line 16
    .line 17
    invoke-static {v4, v2}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string v2, "$fileId"

    .line 21
    .line 22
    move-object/from16 v5, p3

    .line 23
    .line 24
    invoke-static {v5, v2}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string v2, "this$0"

    .line 28
    .line 29
    move-object/from16 v7, p5

    .line 30
    .line 31
    invoke-static {v7, v2}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual/range {p6 .. p6}, Ly1/z;->b()Ly1/z$a;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v2}, Ly1/z$a;->a()Lorg/json/JSONObject;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    const-string v3, "size"

    .line 43
    .line 44
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;)J

    .line 45
    .line 46
    .line 47
    move-result-wide v10

    .line 48
    const-string v3, "name"

    .line 49
    .line 50
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v9

    .line 54
    const-string v3, "type"

    .line 55
    .line 56
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    const-string v6, "content_hash"

    .line 61
    .line 62
    invoke-virtual {v2, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v8

    .line 66
    const-string v2, "file"

    .line 67
    .line 68
    invoke-static {v2, v3}, Lzc/L;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    const-string v3, "DownloadError"

    .line 73
    .line 74
    if-nez v2, :cond_0

    .line 75
    .line 76
    sget-object v1, Ly1/r;->c:Ly1/r$a;

    .line 77
    .line 78
    new-instance v1, Ly1/r;

    .line 79
    .line 80
    const-string v2, "no support download type"

    .line 81
    .line 82
    invoke-direct {v1, v3, v2}, Ly1/r;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-interface {p0, v1}, Ly1/w;->accept(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :cond_0
    const-wide/16 v12, 0x0

    .line 90
    .line 91
    cmp-long v2, v10, v12

    .line 92
    .line 93
    if-gtz v2, :cond_1

    .line 94
    .line 95
    sget-object v1, Ly1/r;->c:Ly1/r$a;

    .line 96
    .line 97
    new-instance v1, Ly1/r;

    .line 98
    .line 99
    const-string v2, "file size is 0"

    .line 100
    .line 101
    invoke-direct {v1, v3, v2}, Ly1/r;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-interface {p0, v1}, Ly1/w;->accept(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    :cond_1
    const-string v2, "fileName"

    .line 109
    .line 110
    invoke-static {v9, v2}, Lzc/L;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    invoke-interface {v9}, Ljava/lang/CharSequence;->length()I

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    if-nez v2, :cond_2

    .line 118
    .line 119
    sget-object v1, Ly1/r;->c:Ly1/r$a;

    .line 120
    .line 121
    new-instance v1, Ly1/r;

    .line 122
    .line 123
    const-string v2, "file name is empty"

    .line 124
    .line 125
    invoke-direct {v1, v3, v2}, Ly1/r;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-interface {p0, v1}, Ly1/w;->accept(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    return-void

    .line 132
    :cond_2
    sget-object v0, Ly1/x;->a:Ly1/x;

    .line 133
    .line 134
    const-string v2, "AliyunpanDownloader"

    .line 135
    .line 136
    const-string v3, "buildDownload build task"

    .line 137
    .line 138
    invoke-virtual {v0, v2, v3}, Ly1/x;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    new-instance v0, LB1/i$c;

    .line 142
    .line 143
    const-string v2, "fileContentHash"

    .line 144
    .line 145
    invoke-static {v8, v2}, Lzc/L;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    move-object v3, v0

    .line 149
    move-object/from16 v4, p2

    .line 150
    .line 151
    move-object/from16 v5, p3

    .line 152
    .line 153
    move-object/from16 v6, p4

    .line 154
    .line 155
    move-object/from16 v7, p5

    .line 156
    .line 157
    invoke-direct/range {v3 .. v11}, LB1/i$c;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;LB1/i;Ljava/lang/String;Ljava/lang/String;J)V

    .line 158
    .line 159
    .line 160
    invoke-interface {p1, v0}, Ly1/w;->accept(Ljava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    return-void
.end method

.method public static final u(LB1/i$c;LB1/i;Ljava/util/List;Ljava/util/Set;)V
    .locals 19

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    move-object/from16 v8, p1

    .line 4
    .line 5
    move-object/from16 v0, p3

    .line 6
    .line 7
    const-string v1, "$downloadTask"

    .line 8
    .line 9
    invoke-static {v7, v1}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v1, "this$0"

    .line 13
    .line 14
    invoke-static {v8, v1}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual/range {p0 .. p0}, LB1/i$c;->q()Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-virtual {v8, v7}, LB1/i;->w(LB1/i$c;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    :try_start_0
    invoke-virtual {v8, v7}, LB1/i;->p(LB1/i$c;)Ljava/io/File;

    .line 32
    .line 33
    .line 34
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_3

    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const-string v1, "preDownloadFile.path"

    .line 42
    .line 43
    invoke-static {v0, v1}, Lzc/L;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v8, v7, v0}, LB1/i;->y(LB1/i$c;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_1
    invoke-virtual/range {p0 .. p0}, LB1/i$c;->j()Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    const-string v9, "DownloadError"

    .line 55
    .line 56
    if-eqz v1, :cond_2

    .line 57
    .line 58
    sget-object v1, Ly1/x;->a:Ly1/x;

    .line 59
    .line 60
    const-string v2, "AliyunpanDownloader"

    .line 61
    .line 62
    const-string v3, "download url valid"

    .line 63
    .line 64
    invoke-virtual {v1, v2, v3}, Ly1/x;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual/range {p0 .. p0}, LB1/i$c;->k()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    :goto_0
    move-object v10, v1

    .line 72
    goto :goto_1

    .line 73
    :cond_2
    :try_start_1
    invoke-virtual {v8, v7}, LB1/i;->v(LB1/i$c;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    .line 77
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-nez v2, :cond_3

    .line 82
    .line 83
    sget-object v0, Ly1/r;->c:Ly1/r$a;

    .line 84
    .line 85
    new-instance v0, Ly1/r;

    .line 86
    .line 87
    const-string v1, "download fetch url is empty"

    .line 88
    .line 89
    invoke-direct {v0, v9, v1}, Ly1/r;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v8, v7, v0}, LB1/i;->A(LB1/i$c;Ljava/lang/Exception;)V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :cond_3
    invoke-virtual {v7, v1}, LB1/i$c;->r(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    goto :goto_0

    .line 100
    :goto_1
    invoke-virtual {v8, v7}, LB1/i;->q(LB1/i$c;)Ljava/io/File;

    .line 101
    .line 102
    .line 103
    move-result-object v11

    .line 104
    if-nez p2, :cond_4

    .line 105
    .line 106
    sget-object v1, LB1/i;->g:LB1/i$a;

    .line 107
    .line 108
    invoke-virtual/range {p0 .. p0}, LB1/i$c;->o()J

    .line 109
    .line 110
    .line 111
    move-result-wide v2

    .line 112
    invoke-virtual {v1, v2, v3}, LB1/i$a;->a(J)Ljava/util/List;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    move-object v12, v1

    .line 117
    goto :goto_2

    .line 118
    :cond_4
    move-object/from16 v12, p2

    .line 119
    .line 120
    :goto_2
    if-eqz v0, :cond_8

    .line 121
    .line 122
    invoke-interface/range {p3 .. p3}, Ljava/util/Collection;->isEmpty()Z

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    if-eqz v1, :cond_5

    .line 127
    .line 128
    goto :goto_4

    .line 129
    :cond_5
    new-instance v1, Ljava/util/ArrayList;

    .line 130
    .line 131
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 132
    .line 133
    .line 134
    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    :cond_6
    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 139
    .line 140
    .line 141
    move-result v3

    .line 142
    if-eqz v3, :cond_7

    .line 143
    .line 144
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    move-object v4, v3

    .line 149
    check-cast v4, LB1/i$d;

    .line 150
    .line 151
    invoke-interface {v0, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result v4

    .line 155
    if-nez v4, :cond_6

    .line 156
    .line 157
    invoke-interface {v1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    goto :goto_3

    .line 161
    :cond_7
    move-object v13, v1

    .line 162
    goto :goto_5

    .line 163
    :cond_8
    :goto_4
    move-object v13, v12

    .line 164
    :goto_5
    new-instance v14, Ljava/util/LinkedHashSet;

    .line 165
    .line 166
    invoke-direct {v14}, Ljava/util/LinkedHashSet;-><init>()V

    .line 167
    .line 168
    .line 169
    if-eqz v0, :cond_9

    .line 170
    .line 171
    invoke-interface {v14, v0}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 172
    .line 173
    .line 174
    :cond_9
    invoke-interface {v14}, Ljava/util/Set;->isEmpty()Z

    .line 175
    .line 176
    .line 177
    move-result v0

    .line 178
    const-wide/16 v1, 0x0

    .line 179
    .line 180
    if-eqz v0, :cond_b

    .line 181
    .line 182
    :cond_a
    move-wide v15, v1

    .line 183
    goto :goto_7

    .line 184
    :cond_b
    invoke-interface {v14}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    :goto_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 189
    .line 190
    .line 191
    move-result v3

    .line 192
    if-eqz v3, :cond_a

    .line 193
    .line 194
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v3

    .line 198
    check-cast v3, LB1/i$d;

    .line 199
    .line 200
    invoke-virtual {v3}, LB1/i$d;->g()J

    .line 201
    .line 202
    .line 203
    move-result-wide v3

    .line 204
    add-long/2addr v1, v3

    .line 205
    goto :goto_6

    .line 206
    :goto_7
    invoke-virtual/range {p0 .. p0}, LB1/i$c;->o()J

    .line 207
    .line 208
    .line 209
    move-result-wide v5

    .line 210
    move-object/from16 v1, p1

    .line 211
    .line 212
    move-object/from16 v2, p0

    .line 213
    .line 214
    move-wide v3, v15

    .line 215
    invoke-virtual/range {v1 .. v6}, LB1/i;->E(LB1/i$c;JJ)V

    .line 216
    .line 217
    .line 218
    new-instance v0, Ljava/util/ArrayList;

    .line 219
    .line 220
    const/16 v6, 0xa

    .line 221
    .line 222
    invoke-static {v13, v6}, Lcc/u;->Y(Ljava/lang/Iterable;I)I

    .line 223
    .line 224
    .line 225
    move-result v1

    .line 226
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 227
    .line 228
    .line 229
    invoke-interface {v13}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 230
    .line 231
    .line 232
    move-result-object v13

    .line 233
    :goto_8
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 234
    .line 235
    .line 236
    move-result v1

    .line 237
    if-eqz v1, :cond_c

    .line 238
    .line 239
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object v1

    .line 243
    move-object v4, v1

    .line 244
    check-cast v4, LB1/i$d;

    .line 245
    .line 246
    new-instance v5, LB1/i$b;

    .line 247
    .line 248
    invoke-virtual/range {p0 .. p0}, LB1/i$c;->q()Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 249
    .line 250
    .line 251
    move-result-object v17

    .line 252
    move-object v1, v5

    .line 253
    move-object/from16 v2, p1

    .line 254
    .line 255
    move-object v3, v10

    .line 256
    move-object/from16 v18, v10

    .line 257
    .line 258
    move-object v10, v5

    .line 259
    move-object v5, v11

    .line 260
    move-object/from16 p2, v13

    .line 261
    .line 262
    const/16 v13, 0xa

    .line 263
    .line 264
    move-object/from16 v6, v17

    .line 265
    .line 266
    invoke-direct/range {v1 .. v6}, LB1/i$b;-><init>(LB1/i;Ljava/lang/String;LB1/i$d;Ljava/io/File;Ljava/util/concurrent/atomic/AtomicBoolean;)V

    .line 267
    .line 268
    .line 269
    invoke-interface {v0, v10}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 270
    .line 271
    .line 272
    move-object/from16 v13, p2

    .line 273
    .line 274
    move-object/from16 v10, v18

    .line 275
    .line 276
    const/16 v6, 0xa

    .line 277
    .line 278
    goto :goto_8

    .line 279
    :cond_c
    const/16 v13, 0xa

    .line 280
    .line 281
    iget-object v1, v8, LB1/i;->e:LB1/i$f;

    .line 282
    .line 283
    invoke-virtual {v1}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 284
    .line 285
    .line 286
    move-result-object v1

    .line 287
    check-cast v1, Ljava/util/concurrent/ExecutorService;

    .line 288
    .line 289
    if-nez v1, :cond_d

    .line 290
    .line 291
    sget-object v0, Ly1/r;->c:Ly1/r$a;

    .line 292
    .line 293
    new-instance v0, Ly1/r;

    .line 294
    .line 295
    const-string v1, "executorService is null"

    .line 296
    .line 297
    invoke-direct {v0, v9, v1}, Ly1/r;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 298
    .line 299
    .line 300
    invoke-virtual {v8, v7, v0}, LB1/i;->A(LB1/i$c;Ljava/lang/Exception;)V

    .line 301
    .line 302
    .line 303
    return-void

    .line 304
    :cond_d
    new-instance v2, Ljava/util/ArrayList;

    .line 305
    .line 306
    invoke-static {v0, v13}, Lcc/u;->Y(Ljava/lang/Iterable;I)I

    .line 307
    .line 308
    .line 309
    move-result v3

    .line 310
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 311
    .line 312
    .line 313
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    :goto_9
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 318
    .line 319
    .line 320
    move-result v3

    .line 321
    if-eqz v3, :cond_e

    .line 322
    .line 323
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 324
    .line 325
    .line 326
    move-result-object v3

    .line 327
    check-cast v3, LB1/i$b;

    .line 328
    .line 329
    invoke-interface {v1, v3}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    .line 330
    .line 331
    .line 332
    move-result-object v3

    .line 333
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 334
    .line 335
    .line 336
    goto :goto_9

    .line 337
    :cond_e
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 338
    .line 339
    .line 340
    move-result-object v9

    .line 341
    :cond_f
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 342
    .line 343
    .line 344
    move-result v0

    .line 345
    if-eqz v0, :cond_10

    .line 346
    .line 347
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 348
    .line 349
    .line 350
    move-result-object v0

    .line 351
    check-cast v0, Ljava/util/concurrent/Future;

    .line 352
    .line 353
    :try_start_2
    invoke-interface {v0}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    move-result-object v0

    .line 357
    check-cast v0, LB1/i$d;

    .line 358
    .line 359
    invoke-virtual {v0}, LB1/i$d;->g()J

    .line 360
    .line 361
    .line 362
    move-result-wide v1

    .line 363
    add-long/2addr v15, v1

    .line 364
    const-string v1, "doneChunk"

    .line 365
    .line 366
    invoke-static {v0, v1}, Lzc/L;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 367
    .line 368
    .line 369
    invoke-interface {v14, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 370
    .line 371
    .line 372
    invoke-virtual/range {p0 .. p0}, LB1/i$c;->o()J

    .line 373
    .line 374
    .line 375
    move-result-wide v5

    .line 376
    move-object/from16 v1, p1

    .line 377
    .line 378
    move-object/from16 v2, p0

    .line 379
    .line 380
    move-wide v3, v15

    .line 381
    invoke-virtual/range {v1 .. v6}, LB1/i;->E(LB1/i$c;JJ)V

    .line 382
    .line 383
    .line 384
    invoke-virtual/range {p0 .. p0}, LB1/i$c;->q()Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 385
    .line 386
    .line 387
    move-result-object v0

    .line 388
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 389
    .line 390
    .line 391
    move-result v0

    .line 392
    if-eqz v0, :cond_f

    .line 393
    .line 394
    invoke-virtual {v8, v7}, LB1/i;->w(LB1/i$c;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 395
    .line 396
    .line 397
    return-void

    .line 398
    :catch_0
    move-exception v0

    .line 399
    instance-of v0, v0, Ljava/lang/InterruptedException;

    .line 400
    .line 401
    if-eqz v0, :cond_f

    .line 402
    .line 403
    invoke-virtual {v8, v7}, LB1/i;->w(LB1/i$c;)V

    .line 404
    .line 405
    .line 406
    return-void

    .line 407
    :cond_10
    invoke-interface {v12}, Ljava/util/List;->size()I

    .line 408
    .line 409
    .line 410
    move-result v0

    .line 411
    invoke-interface {v14}, Ljava/util/Set;->size()I

    .line 412
    .line 413
    .line 414
    move-result v1

    .line 415
    if-ne v0, v1, :cond_11

    .line 416
    .line 417
    :try_start_3
    invoke-virtual {v8, v7, v11}, LB1/i;->r(LB1/i$c;Ljava/io/File;)Ljava/io/File;

    .line 418
    .line 419
    .line 420
    move-result-object v0
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    .line 421
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    const-string v1, "doneDownloadFile.path"

    .line 426
    .line 427
    invoke-static {v0, v1}, Lzc/L;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 428
    .line 429
    .line 430
    invoke-virtual {v8, v7, v0}, LB1/i;->y(LB1/i$c;Ljava/lang/String;)V

    .line 431
    .line 432
    .line 433
    goto :goto_a

    .line 434
    :catch_1
    move-exception v0

    .line 435
    move-object v1, v0

    .line 436
    invoke-virtual {v8, v7, v1}, LB1/i;->A(LB1/i$c;Ljava/lang/Exception;)V

    .line 437
    .line 438
    .line 439
    return-void

    .line 440
    :cond_11
    invoke-virtual {v8, v7, v12, v14}, LB1/i;->C(LB1/i$c;Ljava/util/List;Ljava/util/Set;)V

    .line 441
    .line 442
    .line 443
    :goto_a
    return-void

    .line 444
    :catch_2
    move-exception v0

    .line 445
    move-object v1, v0

    .line 446
    invoke-virtual {v8, v7, v1}, LB1/i;->A(LB1/i$c;Ljava/lang/Exception;)V

    .line 447
    .line 448
    .line 449
    return-void

    .line 450
    :catch_3
    move-exception v0

    .line 451
    move-object v1, v0

    .line 452
    invoke-virtual {v8, v7, v1}, LB1/i;->A(LB1/i$c;Ljava/lang/Exception;)V

    .line 453
    .line 454
    .line 455
    return-void
.end method

.method public static final x(LB1/i$c;LB1/i;)V
    .locals 3

    .line 1
    const-string v0, "$downloadTask"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "this$0"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LB1/i$c;->p()Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Ly1/w;

    .line 30
    .line 31
    sget-object v2, LB1/j$a$a;->a:LB1/j$a$a;

    .line 32
    .line 33
    invoke-interface {v1, v2}, Ly1/w;->accept(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object p1, p1, LB1/i;->f:Ljava/util/concurrent/ConcurrentHashMap;

    .line 38
    .line 39
    invoke-virtual {p1, p0}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public static final z(LB1/i$c;Ljava/lang/String;LB1/i;)V
    .locals 3

    .line 1
    const-string v0, "$downloadTask"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$path"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "this$0"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, LB1/i$c;->p()Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Ly1/w;

    .line 35
    .line 36
    new-instance v2, LB1/j$a$b;

    .line 37
    .line 38
    invoke-direct {v2, p1}, LB1/j$a$b;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-interface {v1, v2}, Ly1/w;->accept(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    iget-object p1, p2, LB1/i;->f:Ljava/util/concurrent/ConcurrentHashMap;

    .line 46
    .line 47
    invoke-virtual {p1, p0}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    return-void
.end method


# virtual methods
.method public final A(LB1/i$c;Ljava/lang/Exception;)V
    .locals 2

    .line 1
    iget-object v0, p0, LB1/i;->c:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, LB1/d;

    .line 4
    .line 5
    invoke-direct {v1, p1, p2, p0}, LB1/d;-><init>(LB1/i$c;Ljava/lang/Exception;LB1/i;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final C(LB1/i$c;Ljava/util/List;Ljava/util/Set;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LB1/i$c;",
            "Ljava/util/List<",
            "LB1/i$d;",
            ">;",
            "Ljava/util/Set<",
            "LB1/i$d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LB1/i;->c:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, LB1/c;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1, p2, p3}, LB1/c;-><init>(LB1/i;LB1/i$c;Ljava/util/List;Ljava/util/Set;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final E(LB1/i$c;JJ)V
    .locals 8

    .line 1
    iget-object v0, p0, LB1/i;->c:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v7, LB1/e;

    .line 4
    .line 5
    move-object v1, v7

    .line 6
    move-object v2, p1

    .line 7
    move-wide v3, p2

    .line 8
    move-wide v5, p4

    .line 9
    invoke-direct/range {v1 .. v6}, LB1/e;-><init>(LB1/i$c;JJ)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v7}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final G(LB1/i$c;)V
    .locals 2

    .line 1
    iget-object v0, p0, LB1/i;->c:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, LB1/a;

    .line 4
    .line 5
    invoke-direct {v1, p1}, LB1/a;-><init>(LB1/i$c;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ly1/w;Ly1/w;)V
    .locals 16
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Ljava/lang/Integer;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p4    # Ly1/w;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p5    # Ly1/w;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ly1/w<",
            "LB1/j;",
            ">;",
            "Ly1/w<",
            "Ljava/lang/Exception;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    move-object/from16 v3, p1

    .line 4
    .line 5
    move-object/from16 v4, p2

    .line 6
    .line 7
    move-object/from16 v2, p4

    .line 8
    .line 9
    move-object/from16 v6, p5

    .line 10
    .line 11
    const-string v0, "driveId"

    .line 12
    .line 13
    invoke-static {v3, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "fileId"

    .line 17
    .line 18
    invoke-static {v4, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "onSuccess"

    .line 22
    .line 23
    invoke-static {v2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "onFailure"

    .line 27
    .line 28
    invoke-static {v6, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-interface/range {p1 .. p1}, Ljava/lang/CharSequence;->length()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    const-string v1, "AliyunpanDownloader"

    .line 36
    .line 37
    if-nez v0, :cond_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    invoke-interface/range {p2 .. p2}, Ljava/lang/CharSequence;->length()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_1

    .line 45
    .line 46
    :goto_0
    sget-object v0, Ly1/r;->c:Ly1/r$a;

    .line 47
    .line 48
    new-instance v0, Ly1/r;

    .line 49
    .line 50
    const-string v2, "DownloadError"

    .line 51
    .line 52
    const-string v3, "driveId or fileId is empty"

    .line 53
    .line 54
    invoke-direct {v0, v2, v3}, Ly1/r;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    sget-object v2, Ly1/x;->a:Ly1/x;

    .line 58
    .line 59
    const-string v3, "buildDownload failed"

    .line 60
    .line 61
    invoke-virtual {v2, v1, v3, v0}, Ly1/x;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 62
    .line 63
    .line 64
    invoke-interface {v6, v0}, Ly1/w;->accept(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_1
    iget-object v0, v7, LB1/i;->f:Ljava/util/concurrent/ConcurrentHashMap;

    .line 69
    .line 70
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->keys()Ljava/util/Enumeration;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    const-string v5, "downloadRunningTaskMap.keys()"

    .line 75
    .line 76
    invoke-static {v0, v5}, Lzc/L;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-static {v0}, Lcc/u;->c0(Ljava/util/Enumeration;)Ljava/util/Iterator;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 84
    .line 85
    .line 86
    move-result v5

    .line 87
    if-eqz v5, :cond_3

    .line 88
    .line 89
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    check-cast v5, LB1/i$c;

    .line 94
    .line 95
    invoke-virtual {v5}, LB1/i$c;->d()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v8

    .line 99
    invoke-static {v3, v8}, Lzc/L;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v8

    .line 103
    if-eqz v8, :cond_2

    .line 104
    .line 105
    invoke-virtual {v5}, LB1/i$c;->f()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v8

    .line 109
    invoke-static {v4, v8}, Lzc/L;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v8

    .line 113
    if-eqz v8, :cond_2

    .line 114
    .line 115
    sget-object v0, Ly1/x;->a:Ly1/x;

    .line 116
    .line 117
    const-string v3, "buildDownload get running task"

    .line 118
    .line 119
    invoke-virtual {v0, v1, v3}, Ly1/x;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    invoke-interface {v2, v5}, Ly1/w;->accept(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    return-void

    .line 126
    :cond_3
    iget-object v5, v7, LB1/i;->a:Ly1/n;

    .line 127
    .line 128
    new-instance v1, LD1/a$g;

    .line 129
    .line 130
    const/16 v14, 0x1c

    .line 131
    .line 132
    const/4 v15, 0x0

    .line 133
    const/4 v11, 0x0

    .line 134
    const/4 v12, 0x0

    .line 135
    const/4 v13, 0x0

    .line 136
    move-object v8, v1

    .line 137
    move-object/from16 v9, p1

    .line 138
    .line 139
    move-object/from16 v10, p2

    .line 140
    .line 141
    invoke-direct/range {v8 .. v15}, LD1/a$g;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;ILzc/w;)V

    .line 142
    .line 143
    .line 144
    new-instance v8, LB1/h;

    .line 145
    .line 146
    move-object v0, v8

    .line 147
    move-object v9, v1

    .line 148
    move-object/from16 v1, p5

    .line 149
    .line 150
    move-object/from16 v2, p4

    .line 151
    .line 152
    move-object/from16 v3, p1

    .line 153
    .line 154
    move-object/from16 v4, p2

    .line 155
    .line 156
    move-object v10, v5

    .line 157
    move-object/from16 v5, p3

    .line 158
    .line 159
    move-object v11, v6

    .line 160
    move-object/from16 v6, p0

    .line 161
    .line 162
    invoke-direct/range {v0 .. v6}, LB1/h;-><init>(Ly1/w;Ly1/w;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;LB1/i;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v10, v9, v8, v11}, Ly1/n;->N(Ly1/s;Ly1/w;Ly1/w;)V

    .line 166
    .line 167
    .line 168
    return-void
.end method

.method public final o(LB1/i$c;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, LB1/i$c;->q()Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final p(LB1/i$c;)Ljava/io/File;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ly1/r;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    iget-object v1, p0, LB1/i;->b:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p1}, LB1/i$c;->n()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-direct {v0, v1, p1}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/io/File;->isFile()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    return-object v0

    .line 25
    :cond_0
    sget-object p1, Ly1/r;->c:Ly1/r$a;

    .line 26
    .line 27
    new-instance p1, Ly1/r;

    .line 28
    .line 29
    const-string v0, "DownloadError"

    .line 30
    .line 31
    const-string v1, "exit same folder"

    .line 32
    .line 33
    invoke-direct {p1, v0, v1}, Ly1/r;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p1

    .line 37
    :cond_1
    const/4 p1, 0x0

    .line 38
    return-object p1
.end method

.method public final q(LB1/i$c;)Ljava/io/File;
    .locals 3

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    iget-object v1, p0, LB1/i;->b:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    .line 15
    .line 16
    .line 17
    :cond_0
    new-instance v1, Ljava/io/File;

    .line 18
    .line 19
    new-instance v2, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, LB1/i$c;->n()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string p1, ".download"

    .line 32
    .line 33
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-direct {v1, v0, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-nez p1, :cond_1

    .line 48
    .line 49
    invoke-virtual {v1}, Ljava/io/File;->createNewFile()Z

    .line 50
    .line 51
    .line 52
    :cond_1
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-eqz p1, :cond_2

    .line 57
    .line 58
    invoke-virtual {v1}, Ljava/io/File;->delete()Z

    .line 59
    .line 60
    .line 61
    :cond_2
    return-object v1
.end method

.method public final r(LB1/i$c;Ljava/io/File;)Ljava/io/File;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ly1/r;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    iget-object v1, p0, LB1/i;->b:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p1}, LB1/i$c;->n()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-direct {v0, v1, p1}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p2, v0}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_0
    sget-object p1, Ly1/r;->c:Ly1/r$a;

    .line 20
    .line 21
    new-instance p1, Ly1/r;

    .line 22
    .line 23
    const-string p2, "DownloadError"

    .line 24
    .line 25
    const-string v0, "doneDownloadFile failed"

    .line 26
    .line 27
    invoke-direct {p1, p2, v0}, Ly1/r;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw p1
.end method

.method public final s(LB1/i$c;)Z
    .locals 2

    .line 1
    iget-object v0, p0, LB1/i;->f:Ljava/util/concurrent/ConcurrentHashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_0
    invoke-virtual {p0, p1}, LB1/i;->G(LB1/i$c;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LB1/i;->f:Ljava/util/concurrent/ConcurrentHashMap;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {p0, p1, v1, v1}, LB1/i;->t(LB1/i$c;Ljava/util/List;Ljava/util/Set;)Ljava/util/concurrent/Future;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    sget-object p1, Ly1/x;->a:Ly1/x;

    .line 25
    .line 26
    const-string v0, "AliyunpanDownloader"

    .line 27
    .line 28
    const-string v1, "downloadLoop"

    .line 29
    .line 30
    invoke-virtual {p1, v0, v1}, Ly1/x;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    return p1
.end method

.method public final t(LB1/i$c;Ljava/util/List;Ljava/util/Set;)Ljava/util/concurrent/Future;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LB1/i$c;",
            "Ljava/util/List<",
            "LB1/i$d;",
            ">;",
            "Ljava/util/Set<",
            "LB1/i$d;",
            ">;)",
            "Ljava/util/concurrent/Future<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LB1/i;->d:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    new-instance v1, LB1/f;

    .line 4
    .line 5
    invoke-direct {v1, p1, p0, p2, p3}, LB1/f;-><init>(LB1/i$c;LB1/i;Ljava/util/List;Ljava/util/Set;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const-string p2, "downloadGroupExecutor.su\u2026)\n            }\n        }"

    .line 13
    .line 14
    invoke-static {p1, p2}, Lzc/L;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-object p1
.end method

.method public final v(LB1/i$c;)Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, LB1/i;->a:Ly1/n;

    .line 2
    .line 3
    new-instance v1, LD1/a$i;

    .line 4
    .line 5
    invoke-virtual {p1}, LB1/i$c;->d()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {p1}, LB1/i$c;->f()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {p1}, LB1/i$c;->l()Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-direct {v1, v2, v3, p1}, LD1/a$i;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ly1/n;->P(Ly1/s;)Ly1/z;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, Ly1/z;->b()Ly1/z$a;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, Ly1/z$a;->a()Lorg/json/JSONObject;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const-string v0, "url"

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const-string v0, "downloadJson.optString(\"url\")"

    .line 39
    .line 40
    invoke-static {p1, v0}, Lzc/L;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    return-object p1
.end method

.method public final w(LB1/i$c;)V
    .locals 2

    .line 1
    iget-object v0, p0, LB1/i;->c:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, LB1/b;

    .line 4
    .line 5
    invoke-direct {v1, p1, p0}, LB1/b;-><init>(LB1/i$c;LB1/i;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final y(LB1/i$c;Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, LB1/i;->c:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, LB1/g;

    .line 4
    .line 5
    invoke-direct {v1, p1, p2, p0}, LB1/g;-><init>(LB1/i$c;Ljava/lang/String;LB1/i;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method
