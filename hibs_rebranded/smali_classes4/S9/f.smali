.class public LS9/f;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final A:I = 0x100000

.field public static final z:Ljava/lang/String; = "objectbox"


# instance fields
.field public final a:[B

.field public b:Ljava/io/File;

.field public c:Ljava/io/File;

.field public d:Ljava/lang/String;

.field public e:Ljava/lang/String;

.field public f:J

.field public g:J

.field public h:Ljava/lang/Object;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public i:Ljava/lang/Object;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public j:LY9/b;

.field public k:I

.field public l:Z

.field public m:I

.field public n:I

.field public o:Z

.field public p:I

.field public q:Z

.field public r:Z

.field public s:Z

.field public t:S

.field public u:J

.field public v:S

.field public w:LS9/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LS9/n<",
            "*>;"
        }
    .end annotation
.end field

.field public final x:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LS9/h<",
            "*>;>;"
        }
    .end annotation
.end field

.field public y:LS9/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LS9/i<",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/32 v0, 0x100000

    .line 2
    iput-wide v0, p0, LS9/f;->f:J

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LS9/f;->x:Ljava/util/List;

    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, LS9/f;->a:[B

    return-void
.end method

.method public constructor <init>([B)V
    .locals 2
    .annotation build LV9/c;
    .end annotation

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/32 v0, 0x100000

    .line 6
    iput-wide v0, p0, LS9/f;->f:J

    .line 7
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LS9/f;->x:Ljava/util/List;

    if-eqz p1, :cond_0

    .line 8
    array-length v0, p1

    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object p1

    iput-object p1, p0, LS9/f;->a:[B

    return-void

    .line 9
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Model may not be null"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static synthetic B(Ljava/io/File;)Ljava/io/InputStream;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/io/FileInputStream;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static synthetic a(Ljava/io/File;)Ljava/io/InputStream;
    .locals 0

    .line 1
    invoke-static {p0}, LS9/f;->B(Ljava/io/File;)Ljava/io/InputStream;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static h(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 0
    .param p0    # Ljava/lang/Object;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 5
    .line 6
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    throw p0
.end method

.method public static k()LS9/f;
    .locals 2
    .annotation build LV9/c;
    .end annotation

    .line 1
    new-instance v0, LS9/f;

    .line 2
    .line 3
    invoke-direct {v0}, LS9/f;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    iput-boolean v1, v0, LS9/f;->q:Z

    .line 8
    .line 9
    return-object v0
.end method

.method public static l(Ljava/lang/String;)Ljava/lang/String;
    .locals 0
    .param p0    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    const-string p0, "objectbox"

    .line 5
    .line 6
    :goto_0
    return-object p0
.end method

.method public static t(Ljava/lang/Object;)Ljava/io/File;
    .locals 2

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-static {p0}, LS9/f;->v(Ljava/lang/Object;)Ljava/io/File;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v1, "objectbox"

    .line 8
    .line 9
    invoke-direct {v0, p0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public static u(Ljava/lang/Object;Ljava/lang/String;)Ljava/io/File;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .line 1
    invoke-static {p0}, LS9/f;->t(Ljava/lang/Object;)Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Ljava/io/File;

    .line 6
    .line 7
    invoke-static {p1}, LS9/f;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {v0, p0, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public static v(Ljava/lang/Object;)Ljava/io/File;
    .locals 4
    .annotation runtime Ljavax/annotation/Nonnull;
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "getFilesDir"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    new-array v3, v2, [Ljava/lang/Class;

    .line 9
    .line 10
    invoke-virtual {v0, v1, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-array v1, v2, [Ljava/lang/Object;

    .line 15
    .line 16
    invoke-virtual {v0, p0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Ljava/io/File;

    .line 21
    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    sget-object v1, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 25
    .line 26
    const-string v3, "getFilesDir() returned null - retrying once..."

    .line 27
    .line 28
    invoke-virtual {v1, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    new-array v1, v2, [Ljava/lang/Object;

    .line 32
    .line 33
    invoke-virtual {v0, p0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    move-object v1, p0

    .line 38
    check-cast v1, Ljava/io/File;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catch_0
    move-exception p0

    .line 42
    goto :goto_1

    .line 43
    :cond_0
    :goto_0
    if-eqz v1, :cond_2

    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    if-eqz p0, :cond_1

    .line 50
    .line 51
    return-object v1

    .line 52
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string v0, "Android files dir does not exist"

    .line 55
    .line 56
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p0

    .line 60
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 61
    .line 62
    const-string v0, "Android files dir is null"

    .line 63
    .line 64
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw p0

    .line 68
    :goto_1
    new-instance v0, Ljava/lang/RuntimeException;

    .line 69
    .line 70
    const-string v1, "Could not init with given Android context (must be sub class of android.content.Context)"

    .line 71
    .line 72
    invoke-direct {v0, v1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 73
    .line 74
    .line 75
    throw v0
.end method

.method public static x(Ljava/io/File;Ljava/lang/String;)Ljava/io/File;
    .locals 1
    .param p0    # Ljava/io/File;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .line 1
    invoke-static {p1}, LS9/f;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/io/File;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_0
    new-instance p0, Ljava/io/File;

    .line 14
    .line 15
    invoke-direct {p0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-object p0
.end method


# virtual methods
.method public A(Ljava/io/File;)LS9/f;
    .locals 1
    .annotation build LV9/b;
    .end annotation

    .line 1
    new-instance v0, LS9/e;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LS9/e;-><init>(Ljava/io/File;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, LS9/f;->z(LS9/i;)LS9/f;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public C(J)LS9/f;
    .locals 3

    .line 1
    iget-wide v0, p0, LS9/f;->f:J

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-gez v2, :cond_0

    .line 6
    .line 7
    iput-wide p1, p0, LS9/f;->g:J

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 11
    .line 12
    const-string p2, "maxDataSizeInKByte must be smaller than maxSizeInKByte."

    .line 13
    .line 14
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p1
.end method

.method public D(I)LS9/f;
    .locals 0

    .line 1
    iput p1, p0, LS9/f;->n:I

    .line 2
    .line 3
    return-object p0
.end method

.method public E(J)LS9/f;
    .locals 3

    .line 1
    iget-wide v0, p0, LS9/f;->g:J

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-lez v2, :cond_0

    .line 6
    .line 7
    iput-wide p1, p0, LS9/f;->f:J

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 11
    .line 12
    const-string p2, "maxSizeInKByte must be larger than maxDataSizeInKByte."

    .line 13
    .line 14
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p1
.end method

.method public F(LY9/b;)LS9/f;
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "Not yet implemented"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public G(Ljava/lang/String;)LS9/f;
    .locals 2

    .line 1
    iget-object v0, p0, LS9/f;->b:Ljava/io/File;

    .line 2
    .line 3
    const-string v1, "Already has directory, cannot assign name"

    .line 4
    .line 5
    invoke-static {v0, v1}, LS9/f;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LS9/f;->e:Ljava/lang/String;

    .line 9
    .line 10
    const-string v1, "Already set to in-memory database, cannot assign name"

    .line 11
    .line 12
    invoke-static {v0, v1}, LS9/f;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v0, "/"

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    const-string v0, "\\"

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    iput-object p1, p0, LS9/f;->d:Ljava/lang/String;

    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 35
    .line 36
    const-string v0, "Name may not contain (back) slashes. Use baseDirectory() or directory() to configure alternative directories"

    .line 37
    .line 38
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw p1
.end method

.method public H()LS9/f;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LS9/f;->o:Z

    .line 3
    .line 4
    return-object p0
.end method

.method public I(I)LS9/f;
    .locals 1
    .annotation build LV9/b;
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    if-lt p1, v0, :cond_0

    .line 3
    .line 4
    iput p1, p0, LS9/f;->p:I

    .line 5
    .line 6
    return-object p0

    .line 7
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 8
    .line 9
    const-string v0, "Query attempts must >= 1"

    .line 10
    .line 11
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    throw p1
.end method

.method public J()LS9/f;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LS9/f;->r:Z

    .line 3
    .line 4
    return-object p0
.end method

.method public K()LS9/f;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LS9/f;->s:Z

    .line 3
    .line 4
    return-object p0
.end method

.method public L(S)LS9/f;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-lt p1, v0, :cond_0

    .line 3
    .line 4
    const/4 v0, 0x5

    .line 5
    if-gt p1, v0, :cond_0

    .line 6
    .line 7
    iput-short p1, p0, LS9/f;->t:S

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 11
    .line 12
    const-string v0, "Must be one of ValidateOnOpenModePages"

    .line 13
    .line 14
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p1
.end method

.method public M()LS9/f;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-short v0, p0, LS9/f;->v:S

    .line 3
    .line 4
    return-object p0
.end method

.method public N(S)LS9/f;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-lt p1, v0, :cond_0

    .line 3
    .line 4
    if-gt p1, v0, :cond_0

    .line 5
    .line 6
    iput-short p1, p0, LS9/f;->v:S

    .line 7
    .line 8
    return-object p0

    .line 9
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 10
    .line 11
    const-string v0, "Must be one of ValidateOnOpenModeKv"

    .line 12
    .line 13
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    throw p1
.end method

.method public O(J)LS9/f;
    .locals 3

    .line 1
    iget-short v0, p0, LS9/f;->t:S

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-eq v0, v1, :cond_1

    .line 5
    .line 6
    const/4 v1, 0x3

    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 11
    .line 12
    const-string p2, "Must call validateOnOpen(mode) with mode Regular or WithLeaves first"

    .line 13
    .line 14
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p1

    .line 18
    :cond_1
    :goto_0
    const-wide/16 v0, 0x1

    .line 19
    .line 20
    cmp-long v2, p1, v0

    .line 21
    .line 22
    if-ltz v2, :cond_2

    .line 23
    .line 24
    iput-wide p1, p0, LS9/f;->u:J

    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 28
    .line 29
    const-string p2, "limit must be positive"

    .line 30
    .line 31
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p1
.end method

.method public b(Ljava/lang/Object;)LS9/f;
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LS9/f;->w(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, LS9/f;->h:Ljava/lang/Object;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    .line 11
    .line 12
    const-string v0, "Context may not be null"

    .line 13
    .line 14
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p1
.end method

.method public c(Ljava/lang/Object;)LS9/f;
    .locals 1

    .line 1
    iget-object v0, p0, LS9/f;->h:Ljava/lang/Object;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iput-object p1, p0, LS9/f;->i:Ljava/lang/Object;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    .line 11
    .line 12
    const-string v0, "ReLinkerInstance may not be null"

    .line 13
    .line 14
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p1

    .line 18
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 19
    .line 20
    const-string v0, "Set a Context using androidContext(context) first"

    .line 21
    .line 22
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public d(Ljava/io/File;)LS9/f;
    .locals 2

    .line 1
    iget-object v0, p0, LS9/f;->b:Ljava/io/File;

    .line 2
    .line 3
    const-string v1, "Already has directory, cannot assign base directory"

    .line 4
    .line 5
    invoke-static {v0, v1}, LS9/f;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LS9/f;->e:Ljava/lang/String;

    .line 9
    .line 10
    const-string v1, "Already set to in-memory database, cannot assign base directory"

    .line 11
    .line 12
    invoke-static {v0, v1}, LS9/f;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, LS9/f;->c:Ljava/io/File;

    .line 16
    .line 17
    return-object p0
.end method

.method public e()Lio/objectbox/BoxStore;
    .locals 4

    .line 1
    iget-object v0, p0, LS9/f;->e:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/io/File;

    .line 6
    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v2, "memory:"

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    iget-object v2, p0, LS9/f;->e:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, LS9/f;->b:Ljava/io/File;

    .line 30
    .line 31
    :cond_0
    iget-object v0, p0, LS9/f;->b:Ljava/io/File;

    .line 32
    .line 33
    if-nez v0, :cond_4

    .line 34
    .line 35
    iget-object v0, p0, LS9/f;->c:Ljava/io/File;

    .line 36
    .line 37
    if-nez v0, :cond_4

    .line 38
    .line 39
    iget-object v0, p0, LS9/f;->h:Ljava/lang/Object;

    .line 40
    .line 41
    if-eqz v0, :cond_4

    .line 42
    .line 43
    invoke-static {v0}, LS9/f;->t(Ljava/lang/Object;)Ljava/io/File;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-nez v1, :cond_2

    .line 52
    .line 53
    invoke-virtual {v0}, Ljava/io/File;->mkdir()Z

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    new-instance v1, Ljava/lang/RuntimeException;

    .line 64
    .line 65
    new-instance v2, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 68
    .line 69
    .line 70
    const-string v3, "Could not init Android base dir at "

    .line 71
    .line 72
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    throw v1

    .line 90
    :cond_2
    :goto_0
    invoke-virtual {v0}, Ljava/io/File;->isDirectory()Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-eqz v1, :cond_3

    .line 95
    .line 96
    iput-object v0, p0, LS9/f;->c:Ljava/io/File;

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_3
    new-instance v1, Ljava/lang/RuntimeException;

    .line 100
    .line 101
    new-instance v2, Ljava/lang/StringBuilder;

    .line 102
    .line 103
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 104
    .line 105
    .line 106
    const-string v3, "Android base dir is not a dir: "

    .line 107
    .line 108
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    throw v1

    .line 126
    :cond_4
    :goto_1
    iget-object v0, p0, LS9/f;->b:Ljava/io/File;

    .line 127
    .line 128
    if-nez v0, :cond_5

    .line 129
    .line 130
    iget-object v0, p0, LS9/f;->c:Ljava/io/File;

    .line 131
    .line 132
    iget-object v1, p0, LS9/f;->d:Ljava/lang/String;

    .line 133
    .line 134
    invoke-static {v0, v1}, LS9/f;->x(Ljava/io/File;Ljava/lang/String;)Ljava/io/File;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    iput-object v0, p0, LS9/f;->b:Ljava/io/File;

    .line 139
    .line 140
    :cond_5
    iget-object v0, p0, LS9/f;->e:Ljava/lang/String;

    .line 141
    .line 142
    if-nez v0, :cond_6

    .line 143
    .line 144
    invoke-virtual {p0}, LS9/f;->i()V

    .line 145
    .line 146
    .line 147
    :cond_6
    new-instance v0, Lio/objectbox/BoxStore;

    .line 148
    .line 149
    invoke-direct {v0, p0}, Lio/objectbox/BoxStore;-><init>(LS9/f;)V

    .line 150
    .line 151
    .line 152
    return-object v0
.end method

.method public f()Lio/objectbox/BoxStore;
    .locals 1

    .line 1
    invoke-virtual {p0}, LS9/f;->e()Lio/objectbox/BoxStore;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lio/objectbox/BoxStore;->u3(Lio/objectbox/BoxStore;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public g(Ljava/lang/String;)[B
    .locals 6

    .line 1
    new-instance v0, LX9/i;

    .line 2
    .line 3
    invoke-direct {v0}, LX9/i;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-virtual {v0, v1}, LX9/i;->N(Z)LX9/i;

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p1}, LX9/i;->y(Ljava/lang/CharSequence;)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    invoke-static {v0}, LW9/b;->u0(LX9/i;)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0, p1}, LW9/b;->B(LX9/i;I)V

    .line 18
    .line 19
    .line 20
    iget-wide v2, p0, LS9/f;->f:J

    .line 21
    .line 22
    invoke-static {v0, v2, v3}, LW9/b;->E(LX9/i;J)V

    .line 23
    .line 24
    .line 25
    iget p1, p0, LS9/f;->m:I

    .line 26
    .line 27
    int-to-long v2, p1

    .line 28
    invoke-static {v0, v2, v3}, LW9/b;->C(LX9/i;J)V

    .line 29
    .line 30
    .line 31
    iget p1, p0, LS9/f;->n:I

    .line 32
    .line 33
    int-to-long v2, p1

    .line 34
    invoke-static {v0, v2, v3}, LW9/b;->F(LX9/i;J)V

    .line 35
    .line 36
    .line 37
    iget-short p1, p0, LS9/f;->t:S

    .line 38
    .line 39
    const-wide/16 v2, 0x0

    .line 40
    .line 41
    if-eqz p1, :cond_0

    .line 42
    .line 43
    invoke-static {v0, p1}, LW9/b;->P(LX9/i;I)V

    .line 44
    .line 45
    .line 46
    iget-wide v4, p0, LS9/f;->u:J

    .line 47
    .line 48
    cmp-long p1, v4, v2

    .line 49
    .line 50
    if-eqz p1, :cond_0

    .line 51
    .line 52
    invoke-static {v0, v4, v5}, LW9/b;->O(LX9/i;J)V

    .line 53
    .line 54
    .line 55
    :cond_0
    iget-short p1, p0, LS9/f;->v:S

    .line 56
    .line 57
    if-eqz p1, :cond_1

    .line 58
    .line 59
    invoke-static {v0, p1}, LW9/b;->N(LX9/i;I)V

    .line 60
    .line 61
    .line 62
    :cond_1
    iget-boolean p1, p0, LS9/f;->q:Z

    .line 63
    .line 64
    if-eqz p1, :cond_2

    .line 65
    .line 66
    invoke-static {v0, v1}, LW9/b;->K(LX9/i;Z)V

    .line 67
    .line 68
    .line 69
    :cond_2
    iget-boolean p1, p0, LS9/f;->s:Z

    .line 70
    .line 71
    if-eqz p1, :cond_3

    .line 72
    .line 73
    invoke-static {v0, v1}, LW9/b;->L(LX9/i;Z)V

    .line 74
    .line 75
    .line 76
    :cond_3
    iget-boolean p1, p0, LS9/f;->r:Z

    .line 77
    .line 78
    if-eqz p1, :cond_4

    .line 79
    .line 80
    invoke-static {v0, v1}, LW9/b;->J(LX9/i;Z)V

    .line 81
    .line 82
    .line 83
    :cond_4
    iget-boolean p1, p0, LS9/f;->o:Z

    .line 84
    .line 85
    if-eqz p1, :cond_5

    .line 86
    .line 87
    invoke-static {v0, v1}, LW9/b;->H(LX9/i;Z)V

    .line 88
    .line 89
    .line 90
    :cond_5
    iget p1, p0, LS9/f;->k:I

    .line 91
    .line 92
    if-eqz p1, :cond_6

    .line 93
    .line 94
    int-to-long v4, p1

    .line 95
    invoke-static {v0, v4, v5}, LW9/b;->A(LX9/i;J)V

    .line 96
    .line 97
    .line 98
    :cond_6
    iget-wide v4, p0, LS9/f;->g:J

    .line 99
    .line 100
    cmp-long p1, v4, v2

    .line 101
    .line 102
    if-lez p1, :cond_7

    .line 103
    .line 104
    invoke-static {v0, v4, v5}, LW9/b;->D(LX9/i;J)V

    .line 105
    .line 106
    .line 107
    :cond_7
    invoke-static {v0}, LW9/b;->b0(LX9/i;)I

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    invoke-virtual {v0, p1}, LX9/i;->G(I)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0}, LX9/i;->d0()[B

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    return-object p1
.end method

.method public final i()V
    .locals 6

    .line 1
    iget-object v0, p0, LS9/f;->y:LS9/i;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, LS9/f;->b:Ljava/io/File;

    .line 6
    .line 7
    invoke-static {v0}, Lio/objectbox/BoxStore;->I0(Ljava/io/File;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Ljava/io/File;

    .line 12
    .line 13
    const-string v2, "data.mdb"

    .line 14
    .line 15
    invoke-direct {v1, v0, v2}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    :try_start_0
    iget-object v2, p0, LS9/f;->y:LS9/i;

    .line 26
    .line 27
    invoke-interface {v2}, LS9/i;->a()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    check-cast v2, Ljava/io/InputStream;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_3
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 32
    .line 33
    if-eqz v2, :cond_0

    .line 34
    .line 35
    :try_start_1
    new-instance v3, Ljava/io/BufferedInputStream;

    .line 36
    .line 37
    invoke-direct {v3, v2}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 38
    .line 39
    .line 40
    :try_start_2
    new-instance v2, Ljava/io/BufferedOutputStream;

    .line 41
    .line 42
    new-instance v4, Ljava/io/FileOutputStream;

    .line 43
    .line 44
    invoke-direct {v4, v1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 45
    .line 46
    .line 47
    invoke-direct {v2, v4}, Ljava/io/BufferedOutputStream;-><init>(Ljava/io/OutputStream;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 48
    .line 49
    .line 50
    :try_start_3
    invoke-static {v3, v2}, Lorg/greenrobot/essentials/io/IoUtils;->copyAllBytes(Ljava/io/InputStream;Ljava/io/OutputStream;)I
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 51
    .line 52
    .line 53
    invoke-static {v2}, Lorg/greenrobot/essentials/io/IoUtils;->safeClose(Ljava/io/Closeable;)V

    .line 54
    .line 55
    .line 56
    invoke-static {v3}, Lorg/greenrobot/essentials/io/IoUtils;->safeClose(Ljava/io/Closeable;)V

    .line 57
    .line 58
    .line 59
    goto :goto_4

    .line 60
    :catchall_0
    move-exception v0

    .line 61
    move-object v1, v2

    .line 62
    move-object v2, v3

    .line 63
    goto :goto_3

    .line 64
    :catch_0
    move-exception v0

    .line 65
    move-object v1, v2

    .line 66
    move-object v2, v3

    .line 67
    goto :goto_2

    .line 68
    :catchall_1
    move-exception v1

    .line 69
    move-object v2, v3

    .line 70
    :goto_0
    move-object v5, v1

    .line 71
    move-object v1, v0

    .line 72
    move-object v0, v5

    .line 73
    goto :goto_3

    .line 74
    :catch_1
    move-exception v1

    .line 75
    move-object v2, v3

    .line 76
    :goto_1
    move-object v5, v1

    .line 77
    move-object v1, v0

    .line 78
    move-object v0, v5

    .line 79
    goto :goto_2

    .line 80
    :catchall_2
    move-exception v1

    .line 81
    goto :goto_0

    .line 82
    :catch_2
    move-exception v1

    .line 83
    goto :goto_1

    .line 84
    :cond_0
    :try_start_4
    new-instance v1, Lio/objectbox/exception/DbException;

    .line 85
    .line 86
    const-string v3, "Factory did not provide a resource"

    .line 87
    .line 88
    invoke-direct {v1, v3}, Lio/objectbox/exception/DbException;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    throw v1
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 92
    :catchall_3
    move-exception v1

    .line 93
    move-object v2, v0

    .line 94
    move-object v0, v1

    .line 95
    move-object v1, v2

    .line 96
    goto :goto_3

    .line 97
    :catch_3
    move-exception v1

    .line 98
    move-object v2, v0

    .line 99
    move-object v0, v1

    .line 100
    move-object v1, v2

    .line 101
    :goto_2
    :try_start_5
    new-instance v3, Lio/objectbox/exception/DbException;

    .line 102
    .line 103
    const-string v4, "Could not provision initial data file"

    .line 104
    .line 105
    invoke-direct {v3, v4, v0}, Lio/objectbox/exception/DbException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 106
    .line 107
    .line 108
    throw v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 109
    :catchall_4
    move-exception v0

    .line 110
    :goto_3
    invoke-static {v1}, Lorg/greenrobot/essentials/io/IoUtils;->safeClose(Ljava/io/Closeable;)V

    .line 111
    .line 112
    .line 113
    invoke-static {v2}, Lorg/greenrobot/essentials/io/IoUtils;->safeClose(Ljava/io/Closeable;)V

    .line 114
    .line 115
    .line 116
    throw v0

    .line 117
    :cond_1
    :goto_4
    return-void
.end method

.method public j(Ljava/lang/String;)LS9/f;
    .locals 5
    .annotation build LV9/c;
    .end annotation

    .line 1
    iget-object v0, p0, LS9/f;->a:[B

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    iget-object v1, p0, LS9/f;->y:LS9/i;

    .line 6
    .line 7
    if-nez v1, :cond_3

    .line 8
    .line 9
    new-instance v1, LS9/f;

    .line 10
    .line 11
    invoke-direct {v1, v0}, LS9/f;-><init>([B)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LS9/f;->b:Ljava/io/File;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    new-instance v0, Ljava/io/File;

    .line 20
    .line 21
    new-instance v3, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    iget-object v4, p0, LS9/f;->b:Ljava/io/File;

    .line 27
    .line 28
    invoke-virtual {v4}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-direct {v0, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    move-object v0, v2

    .line 47
    :goto_0
    iput-object v0, v1, LS9/f;->b:Ljava/io/File;

    .line 48
    .line 49
    iget-object v0, p0, LS9/f;->c:Ljava/io/File;

    .line 50
    .line 51
    if-eqz v0, :cond_1

    .line 52
    .line 53
    new-instance v0, Ljava/io/File;

    .line 54
    .line 55
    iget-object v3, p0, LS9/f;->c:Ljava/io/File;

    .line 56
    .line 57
    invoke-virtual {v3}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    invoke-direct {v0, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_1
    move-object v0, v2

    .line 66
    :goto_1
    iput-object v0, v1, LS9/f;->c:Ljava/io/File;

    .line 67
    .line 68
    iget-object v0, p0, LS9/f;->d:Ljava/lang/String;

    .line 69
    .line 70
    if-eqz v0, :cond_2

    .line 71
    .line 72
    new-instance v0, Ljava/lang/StringBuilder;

    .line 73
    .line 74
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 75
    .line 76
    .line 77
    iget-object v2, p0, LS9/f;->d:Ljava/lang/String;

    .line 78
    .line 79
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    :cond_2
    iput-object v2, v1, LS9/f;->d:Ljava/lang/String;

    .line 90
    .line 91
    iget-object p1, p0, LS9/f;->e:Ljava/lang/String;

    .line 92
    .line 93
    iput-object p1, v1, LS9/f;->e:Ljava/lang/String;

    .line 94
    .line 95
    iget-wide v2, p0, LS9/f;->f:J

    .line 96
    .line 97
    iput-wide v2, v1, LS9/f;->f:J

    .line 98
    .line 99
    iget-wide v2, p0, LS9/f;->g:J

    .line 100
    .line 101
    iput-wide v2, v1, LS9/f;->g:J

    .line 102
    .line 103
    iget-object p1, p0, LS9/f;->h:Ljava/lang/Object;

    .line 104
    .line 105
    iput-object p1, v1, LS9/f;->h:Ljava/lang/Object;

    .line 106
    .line 107
    iget-object p1, p0, LS9/f;->i:Ljava/lang/Object;

    .line 108
    .line 109
    iput-object p1, v1, LS9/f;->i:Ljava/lang/Object;

    .line 110
    .line 111
    iget p1, p0, LS9/f;->k:I

    .line 112
    .line 113
    iput p1, v1, LS9/f;->k:I

    .line 114
    .line 115
    iget-boolean p1, p0, LS9/f;->l:Z

    .line 116
    .line 117
    iput-boolean p1, v1, LS9/f;->l:Z

    .line 118
    .line 119
    iget p1, p0, LS9/f;->m:I

    .line 120
    .line 121
    iput p1, v1, LS9/f;->m:I

    .line 122
    .line 123
    iget p1, p0, LS9/f;->n:I

    .line 124
    .line 125
    iput p1, v1, LS9/f;->n:I

    .line 126
    .line 127
    iget-boolean p1, p0, LS9/f;->o:Z

    .line 128
    .line 129
    iput-boolean p1, v1, LS9/f;->o:Z

    .line 130
    .line 131
    iget p1, p0, LS9/f;->p:I

    .line 132
    .line 133
    iput p1, v1, LS9/f;->p:I

    .line 134
    .line 135
    iget-boolean p1, p0, LS9/f;->q:Z

    .line 136
    .line 137
    iput-boolean p1, v1, LS9/f;->q:Z

    .line 138
    .line 139
    iget-boolean p1, p0, LS9/f;->r:Z

    .line 140
    .line 141
    iput-boolean p1, v1, LS9/f;->r:Z

    .line 142
    .line 143
    iget-boolean p1, p0, LS9/f;->s:Z

    .line 144
    .line 145
    iput-boolean p1, v1, LS9/f;->s:Z

    .line 146
    .line 147
    iget-short p1, p0, LS9/f;->t:S

    .line 148
    .line 149
    iput-short p1, v1, LS9/f;->t:S

    .line 150
    .line 151
    iget-wide v2, p0, LS9/f;->u:J

    .line 152
    .line 153
    iput-wide v2, v1, LS9/f;->u:J

    .line 154
    .line 155
    iget-short p1, p0, LS9/f;->v:S

    .line 156
    .line 157
    iput-short p1, v1, LS9/f;->v:S

    .line 158
    .line 159
    iget-object p1, p0, LS9/f;->y:LS9/i;

    .line 160
    .line 161
    iput-object p1, v1, LS9/f;->y:LS9/i;

    .line 162
    .line 163
    iget-object p1, v1, LS9/f;->x:Ljava/util/List;

    .line 164
    .line 165
    iget-object v0, p0, LS9/f;->x:Ljava/util/List;

    .line 166
    .line 167
    invoke-interface {p1, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 168
    .line 169
    .line 170
    return-object v1

    .line 171
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 172
    .line 173
    const-string v0, "Initial DB files factories are not supported for sync-enabled DBs"

    .line 174
    .line 175
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    throw p1

    .line 179
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 180
    .line 181
    const-string v0, "BoxStoreBuilder must have a model"

    .line 182
    .line 183
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    throw p1
.end method

.method public m(I)LS9/f;
    .locals 0

    .line 1
    iput p1, p0, LS9/f;->k:I

    .line 2
    .line 3
    return-object p0
.end method

.method public n()LS9/f;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LS9/f;->l:Z

    .line 3
    .line 4
    return-object p0
.end method

.method public o()LS9/f;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget v0, p0, LS9/f;->k:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x3

    .line 4
    .line 5
    iput v0, p0, LS9/f;->k:I

    .line 6
    .line 7
    return-object p0
.end method

.method public p(Ljava/io/File;)LS9/f;
    .locals 2

    .line 1
    iget-object v0, p0, LS9/f;->d:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "Already has name, cannot assign directory"

    .line 4
    .line 5
    invoke-static {v0, v1}, LS9/f;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LS9/f;->e:Ljava/lang/String;

    .line 9
    .line 10
    const-string v1, "Already set to in-memory database, cannot assign directory"

    .line 11
    .line 12
    invoke-static {v0, v1}, LS9/f;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, LS9/f;->c:Ljava/io/File;

    .line 16
    .line 17
    const-string v1, "Already has base directory, cannot assign directory"

    .line 18
    .line 19
    invoke-static {v0, v1}, LS9/f;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, LS9/f;->b:Ljava/io/File;

    .line 23
    .line 24
    return-object p0
.end method

.method public q(LS9/h;)V
    .locals 1
    .annotation build LV9/c;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/h<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LS9/f;->x:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public r(LS9/n;)LS9/f;
    .locals 0
    .annotation build LV9/b;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/n<",
            "*>;)",
            "LS9/f;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LS9/f;->w:LS9/n;

    .line 2
    .line 3
    return-object p0
.end method

.method public s(I)LS9/f;
    .locals 0

    .line 1
    iput p1, p0, LS9/f;->m:I

    .line 2
    .line 3
    return-object p0
.end method

.method public final w(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "getApplicationContext"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    new-array v3, v2, [Ljava/lang/Class;

    .line 9
    .line 10
    invoke-virtual {v0, v1, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-array v1, v2, [Ljava/lang/Object;

    .line 15
    .line 16
    invoke-virtual {v0, p1, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    return-object p1

    .line 21
    :catch_0
    move-exception p1

    .line 22
    new-instance v0, Ljava/lang/RuntimeException;

    .line 23
    .line 24
    const-string v1, "context must be a valid Android Context"

    .line 25
    .line 26
    invoke-direct {v0, v1, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    throw v0
.end method

.method public y(Ljava/lang/String;)LS9/f;
    .locals 2

    .line 1
    iget-object v0, p0, LS9/f;->d:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "Already has name, cannot switch to in-memory database"

    .line 4
    .line 5
    invoke-static {v0, v1}, LS9/f;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LS9/f;->b:Ljava/io/File;

    .line 9
    .line 10
    const-string v1, "Already has directory, cannot switch to in-memory database"

    .line 11
    .line 12
    invoke-static {v0, v1}, LS9/f;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, LS9/f;->c:Ljava/io/File;

    .line 16
    .line 17
    const-string v1, "Already has base directory, cannot switch to in-memory database"

    .line 18
    .line 19
    invoke-static {v0, v1}, LS9/f;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, LS9/f;->e:Ljava/lang/String;

    .line 23
    .line 24
    return-object p0
.end method

.method public z(LS9/i;)LS9/f;
    .locals 0
    .annotation build LV9/b;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/i<",
            "Ljava/io/InputStream;",
            ">;)",
            "LS9/f;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LS9/f;->y:LS9/i;

    .line 2
    .line 3
    return-object p0
.end method
