.class public final Lׅ/e51;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static A:I

.field public static final B:Lׅ/oy;

.field public static А:I

.field public static final В:Lׅ/e51;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lׅ/e51;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/e51;->В:Lׅ/e51;

    .line 7
    .line 8
    new-instance v0, Lׅ/oy;

    .line 9
    .line 10
    const/16 v1, 0x40

    .line 11
    .line 12
    const-class v2, Lׅ/zx1;

    .line 13
    .line 14
    const/4 v3, 0x1

    .line 15
    invoke-direct {v0, v3, v1, v2}, Lׅ/oy;-><init>(ZILjava/lang/Class;)V

    .line 16
    .line 17
    .line 18
    sput-object v0, Lׅ/e51;->B:Lׅ/oy;

    .line 19
    .line 20
    return-void
.end method

.method public static final B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    sget-object v0, Lׅ/e51;->В:Lׅ/e51;

    .line 2
    .line 3
    new-instance v1, Lׅ/zx1;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1, p2, p3}, Lׅ/zx1;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string p0, "PlayerCommandsHistory"

    .line 9
    .line 10
    new-instance v2, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string p1, " "

    .line 19
    .line 20
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string p1, " "

    .line 27
    .line 28
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-static {p0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 39
    .line 40
    .line 41
    monitor-enter v0

    .line 42
    :try_start_0
    sget-object p0, Lׅ/e51;->B:Lׅ/oy;

    .line 43
    .line 44
    iget p1, p0, Lׅ/oy;->A:I

    .line 45
    .line 46
    const/16 p2, 0x40

    .line 47
    .line 48
    if-ne p1, p2, :cond_2

    .line 49
    .line 50
    sget p1, Lׅ/e51;->А:I

    .line 51
    .line 52
    add-int/lit8 p3, p1, 0x1

    .line 53
    .line 54
    sput p3, Lׅ/e51;->А:I

    .line 55
    .line 56
    if-lt p3, p2, :cond_0

    .line 57
    .line 58
    add-int/lit8 p1, p1, -0x3f

    .line 59
    .line 60
    sput p1, Lׅ/e51;->А:I

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :catchall_0
    move-exception p0

    .line 64
    goto :goto_2

    .line 65
    :cond_0
    :goto_0
    sget p1, Lׅ/e51;->А:I

    .line 66
    .line 67
    add-int/lit8 p3, p1, 0x3f

    .line 68
    .line 69
    if-lt p3, p2, :cond_1

    .line 70
    .line 71
    add-int/lit8 p3, p1, -0x1

    .line 72
    .line 73
    :cond_1
    iget-object p0, p0, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 74
    .line 75
    check-cast p0, [Lׅ/zx1;

    .line 76
    .line 77
    aput-object v1, p0, p3

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_2
    invoke-virtual {p0, v1}, Lׅ/oy;->B(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    :goto_1
    sget p0, Lׅ/e51;->A:I

    .line 84
    .line 85
    add-int/lit8 p0, p0, 0x1

    .line 86
    .line 87
    sput p0, Lׅ/e51;->A:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 88
    .line 89
    monitor-exit v0

    .line 90
    return-void

    .line 91
    :goto_2
    monitor-exit v0

    .line 92
    throw p0
.end method


# virtual methods
.method public final В()[Lׅ/zx1;
    .locals 6

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lׅ/e51;->B:Lׅ/oy;

    .line 3
    .line 4
    iget v1, v0, Lׅ/oy;->A:I

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    const/16 v3, 0x40

    .line 8
    .line 9
    if-ne v1, v3, :cond_1

    .line 10
    .line 11
    new-array v1, v1, [Lׅ/zx1;

    .line 12
    .line 13
    iget-object v4, v0, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 14
    .line 15
    sget v5, Lׅ/e51;->А:I

    .line 16
    .line 17
    invoke-static {v2, v5, v3, v4, v1}, Lkotlin/collections/ArraysKt;->X(III[Ljava/lang/Object;[Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    sget v3, Lׅ/e51;->А:I

    .line 21
    .line 22
    if-eqz v3, :cond_0

    .line 23
    .line 24
    iget-object v0, v0, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 25
    .line 26
    rsub-int/lit8 v4, v3, 0x40

    .line 27
    .line 28
    invoke-static {v4, v2, v3, v0, v1}, Lkotlin/collections/ArraysKt;->X(III[Ljava/lang/Object;[Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception v0

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    :goto_0
    monitor-exit p0

    .line 35
    return-object v1

    .line 36
    :cond_1
    :try_start_1
    iget-object v1, v0, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v1}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    iget v3, v0, Lׅ/oy;->A:I

    .line 47
    .line 48
    invoke-static {v1, v3}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    check-cast v1, [Ljava/lang/Object;

    .line 53
    .line 54
    iget-object v3, v0, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 55
    .line 56
    iget v0, v0, Lׅ/oy;->A:I

    .line 57
    .line 58
    invoke-static {v3, v2, v1, v2, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 59
    .line 60
    .line 61
    check-cast v1, [Lׅ/zx1;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 62
    .line 63
    monitor-exit p0

    .line 64
    return-object v1

    .line 65
    :goto_1
    monitor-exit p0

    .line 66
    throw v0
.end method
