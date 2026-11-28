.class public LLb/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldb/c;


# instance fields
.field public final a:[Ljava/lang/Object;

.field public final b:I

.field public c:I


# direct methods
.method public constructor <init>(II)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 3
    iput v0, p0, LLb/a;->c:I

    .line 4
    new-array p1, p1, [Ljava/lang/Object;

    iput-object p1, p0, LLb/a;->a:[Ljava/lang/Object;

    .line 5
    iput p2, p0, LLb/a;->b:I

    return-void
.end method

.method public constructor <init>(Ldb/i;)V
    .locals 1

    .line 1
    invoke-interface {p1}, Ldb/i;->X()I

    move-result v0

    invoke-interface {p1}, Ldb/i;->q()I

    move-result p1

    invoke-direct {p0, v0, p1}, LLb/a;-><init>(II)V

    return-void
.end method


# virtual methods
.method public a([B)V
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    const/4 v0, 0x0

    .line 5
    invoke-static {p1, v0}, Ljava/util/Arrays;->fill([BB)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, LLb/a;->a:[Ljava/lang/Object;

    .line 9
    .line 10
    monitor-enter v1

    .line 11
    :try_start_0
    iget v2, p0, LLb/a;->c:I

    .line 12
    .line 13
    iget-object v3, p0, LLb/a;->a:[Ljava/lang/Object;

    .line 14
    .line 15
    array-length v3, v3

    .line 16
    if-ge v2, v3, :cond_2

    .line 17
    .line 18
    :goto_0
    iget-object v2, p0, LLb/a;->a:[Ljava/lang/Object;

    .line 19
    .line 20
    array-length v3, v2

    .line 21
    if-ge v0, v3, :cond_2

    .line 22
    .line 23
    aget-object v3, v2, v0

    .line 24
    .line 25
    if-nez v3, :cond_1

    .line 26
    .line 27
    aput-object p1, v2, v0

    .line 28
    .line 29
    iget p1, p0, LLb/a;->c:I

    .line 30
    .line 31
    add-int/lit8 p1, p1, 0x1

    .line 32
    .line 33
    iput p1, p0, LLb/a;->c:I

    .line 34
    .line 35
    monitor-exit v1

    .line 36
    return-void

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    monitor-exit v1

    .line 43
    return-void

    .line 44
    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    throw p1
.end method

.method public getBuffer()[B
    .locals 5

    .line 1
    iget-object v0, p0, LLb/a;->a:[Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, LLb/a;->c:I

    .line 5
    .line 6
    if-lez v1, :cond_1

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    iget-object v2, p0, LLb/a;->a:[Ljava/lang/Object;

    .line 10
    .line 11
    array-length v3, v2

    .line 12
    if-ge v1, v3, :cond_1

    .line 13
    .line 14
    aget-object v3, v2, v1

    .line 15
    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    check-cast v3, [B

    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    aput-object v4, v2, v1

    .line 22
    .line 23
    iget v1, p0, LLb/a;->c:I

    .line 24
    .line 25
    add-int/lit8 v1, v1, -0x1

    .line 26
    .line 27
    iput v1, p0, LLb/a;->c:I

    .line 28
    .line 29
    monitor-exit v0

    .line 30
    return-object v3

    .line 31
    :catchall_0
    move-exception v1

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iget v1, p0, LLb/a;->b:I

    .line 37
    .line 38
    new-array v1, v1, [B

    .line 39
    .line 40
    monitor-exit v0

    .line 41
    return-object v1

    .line 42
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    throw v1
.end method
