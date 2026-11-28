.class public abstract Lׅ/ty1;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static volatile A:I

.field public static volatile B:Lcom/maxmpz/app/base/BaseApplication;

.field public static А:Lcom/maxmpz/app/base/BaseApplication;

.field public static final В:Ljava/lang/Class;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Lׅ/uy1;->y()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lׅ/ty1;->В:Ljava/lang/Class;

    .line 10
    .line 11
    return-void
.end method

.method public static A()V
    .locals 6

    .line 1
    sget v0, Lׅ/ty1;->A:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_2

    .line 5
    .line 6
    const/4 v2, 0x2

    .line 7
    if-eq v0, v2, :cond_2

    .line 8
    .line 9
    const/4 v3, 0x3

    .line 10
    if-eq v0, v3, :cond_2

    .line 11
    .line 12
    sget-object v0, Lׅ/ty1;->B:Lcom/maxmpz/app/base/BaseApplication;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    sput v1, Lׅ/ty1;->A:I

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    :try_start_0
    sget-object v4, Lׅ/mi0;->В:Ljava/nio/ByteBuffer;

    .line 20
    .line 21
    sget-object v5, Lׅ/ty1;->В:Ljava/lang/Class;

    .line 22
    .line 23
    invoke-static {v0, v5, v4}, Lׅ/fxC6;->P(Landroid/content/Context;Ljava/lang/Object;Ljava/lang/Object;)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    sput v3, Lׅ/ty1;->A:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    sput-object v1, Lׅ/ty1;->B:Lcom/maxmpz/app/base/BaseApplication;

    .line 32
    .line 33
    return-void

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    :try_start_1
    sput v2, Lׅ/ty1;->A:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    .line 38
    sput-object v1, Lׅ/ty1;->B:Lcom/maxmpz/app/base/BaseApplication;

    .line 39
    .line 40
    return-void

    .line 41
    :goto_0
    :try_start_2
    sput v3, Lׅ/ty1;->A:I

    .line 42
    .line 43
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 44
    :catchall_1
    move-exception v0

    .line 45
    sput-object v1, Lׅ/ty1;->B:Lcom/maxmpz/app/base/BaseApplication;

    .line 46
    .line 47
    throw v0

    .line 48
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string v1, "VM context is unavailable"

    .line 51
    .line 52
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw v0

    .line 56
    :cond_2
    return-void
.end method

.method public static final B(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {}, Lׅ/ty1;->A()V

    .line 2
    .line 3
    .line 4
    sget v0, Lׅ/ty1;->A:I

    .line 5
    .line 6
    const/4 v1, 0x3

    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-static {p0}, Lׅ/fxC6;->e(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static final А()V
    .locals 2

    .line 1
    sget-object v0, Lׅ/ty1;->В:Ljava/lang/Class;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-static {}, Lׅ/ty1;->A()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    .line 7
    monitor-exit v0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception v1

    .line 10
    monitor-exit v0

    .line 11
    throw v1
.end method

.method public static final В(ILjava/lang/Object;)I
    .locals 1

    .line 1
    invoke-static {p1, p0}, Lׅ/fxC6;->Fe(Ljava/lang/Object;I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    sget p1, Lׅ/ty1;->A:I

    .line 8
    .line 9
    const/4 v0, 0x3

    .line 10
    if-ne p1, v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x1

    .line 14
    invoke-static {p1}, Lׅ/fxC6;->E(I)V

    .line 15
    .line 16
    .line 17
    :cond_1
    :goto_0
    return p0
.end method
