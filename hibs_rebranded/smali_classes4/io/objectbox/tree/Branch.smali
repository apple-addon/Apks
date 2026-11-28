.class public Lio/objectbox/tree/Branch;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build LV9/b;
.end annotation


# instance fields
.field public final a:Lio/objectbox/tree/Tree;

.field public final b:J


# direct methods
.method public constructor <init>(Lio/objectbox/tree/Tree;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/objectbox/tree/Branch;->a:Lio/objectbox/tree/Tree;

    .line 5
    .line 6
    iput-wide p2, p0, Lio/objectbox/tree/Branch;->b:J

    .line 7
    .line 8
    return-void
.end method

.method private native nativeGetBranchId(JJ[Ljava/lang/String;)J
.end method

.method private native nativeGetLeaf(JJ[Ljava/lang/String;)Lio/objectbox/tree/LeafNode;
.end method


# virtual methods
.method public a(Ljava/lang/String;)Lio/objectbox/tree/Branch;
    .locals 1
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lio/objectbox/tree/Branch;->d(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lio/objectbox/tree/Branch;->a:Lio/objectbox/tree/Tree;

    .line 5
    .line 6
    invoke-virtual {v0}, Lio/objectbox/tree/Tree;->C()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, p1}, Lio/objectbox/tree/Branch;->b([Ljava/lang/String;)Lio/objectbox/tree/Branch;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public b([Ljava/lang/String;)Lio/objectbox/tree/Branch;
    .locals 7
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lio/objectbox/tree/Branch;->e([Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lio/objectbox/tree/Branch;->a:Lio/objectbox/tree/Tree;

    .line 5
    .line 6
    invoke-virtual {v0}, Lio/objectbox/tree/Tree;->p()J

    .line 7
    .line 8
    .line 9
    move-result-wide v2

    .line 10
    iget-wide v4, p0, Lio/objectbox/tree/Branch;->b:J

    .line 11
    .line 12
    move-object v1, p0

    .line 13
    move-object v6, p1

    .line 14
    invoke-direct/range {v1 .. v6}, Lio/objectbox/tree/Branch;->nativeGetBranchId(JJ[Ljava/lang/String;)J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    const-wide/16 v2, 0x0

    .line 19
    .line 20
    cmp-long p1, v0, v2

    .line 21
    .line 22
    if-nez p1, :cond_0

    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    return-object p1

    .line 26
    :cond_0
    new-instance p1, Lio/objectbox/tree/Branch;

    .line 27
    .line 28
    iget-object v2, p0, Lio/objectbox/tree/Branch;->a:Lio/objectbox/tree/Tree;

    .line 29
    .line 30
    invoke-direct {p1, v2, v0, v1}, Lio/objectbox/tree/Branch;-><init>(Lio/objectbox/tree/Tree;J)V

    .line 31
    .line 32
    .line 33
    return-object p1
.end method

.method public c(Ljava/lang/String;)Lio/objectbox/tree/Branch;
    .locals 0
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    .line 1
    filled-new-array {p1}, [Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lio/objectbox/tree/Branch;->b([Ljava/lang/String;)Lio/objectbox/tree/Branch;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final d(Ljava/lang/String;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 11
    .line 12
    const-string v0, "name/path must not be null or empty"

    .line 13
    .line 14
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p1
.end method

.method public final e([Ljava/lang/String;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    array-length p1, p1

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 8
    .line 9
    const-string v0, "path must not be null or empty"

    .line 10
    .line 11
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    throw p1
.end method

.method public f()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lio/objectbox/tree/Branch;->b:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public g()Lio/objectbox/tree/Tree;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/objectbox/tree/Branch;->a:Lio/objectbox/tree/Tree;

    .line 2
    .line 3
    return-object v0
.end method

.method public h(Ljava/lang/String;)Lia/b;
    .locals 1
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lio/objectbox/tree/Branch;->d(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lio/objectbox/tree/Branch;->a:Lio/objectbox/tree/Tree;

    .line 5
    .line 6
    invoke-virtual {v0}, Lio/objectbox/tree/Tree;->C()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, p1}, Lio/objectbox/tree/Branch;->i([Ljava/lang/String;)Lia/b;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public i([Ljava/lang/String;)Lia/b;
    .locals 7
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lio/objectbox/tree/Branch;->e([Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lio/objectbox/tree/Branch;->a:Lio/objectbox/tree/Tree;

    .line 5
    .line 6
    invoke-virtual {v0}, Lio/objectbox/tree/Tree;->p()J

    .line 7
    .line 8
    .line 9
    move-result-wide v2

    .line 10
    iget-wide v4, p0, Lio/objectbox/tree/Branch;->b:J

    .line 11
    .line 12
    move-object v1, p0

    .line 13
    move-object v6, p1

    .line 14
    invoke-direct/range {v1 .. v6}, Lio/objectbox/tree/Branch;->nativeGetLeaf(JJ[Ljava/lang/String;)Lio/objectbox/tree/LeafNode;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    return-object p1

    .line 22
    :cond_0
    new-instance v0, Lia/b;

    .line 23
    .line 24
    invoke-direct {v0, p1}, Lia/b;-><init>(Lio/objectbox/tree/LeafNode;)V

    .line 25
    .line 26
    .line 27
    return-object v0
.end method

.method public j(Ljava/lang/String;)Lia/b;
    .locals 0
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lio/objectbox/tree/Branch;->d(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    filled-new-array {p1}, [Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p0, p1}, Lio/objectbox/tree/Branch;->i([Ljava/lang/String;)Lia/b;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method
