.class public abstract Lׅ/pj1;
.super Lׅ/ge;
.source "_"

# interfaces
.implements Lׅ/uh1;
.implements Lׅ/dh1;
.implements Lׅ/hh1;
.implements Lׅ/aj1;


# static fields
.field public static final A:Lׅ/qq;

.field public static Х:[Ljava/lang/String;

.field public static final х:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/qq;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/pj1;->A:Lׅ/qq;

    .line 7
    .line 8
    const-string v0, "_id"

    .line 9
    .line 10
    filled-new-array {v0}, [Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lׅ/pj1;->х:[Ljava/lang/String;

    .line 15
    .line 16
    return-void
.end method

.method public static final P0(Landroid/content/Context;[Ljava/lang/String;Z)I
    .locals 6

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    if-lez v0, :cond_4

    .line 5
    .line 6
    invoke-static {p1}, Lׅ/uh;->R([Ljava/lang/String;)[Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    new-instance p2, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-static {p0}, Lׅ/qq;->y(Landroid/content/Context;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    array-length v0, p1

    .line 20
    const/4 v3, 0x0

    .line 21
    :goto_0
    if-ge v3, v0, :cond_2

    .line 22
    .line 23
    aget-object v4, p1, v3

    .line 24
    .line 25
    if-eqz p0, :cond_0

    .line 26
    .line 27
    const-string v5, "/storage/"

    .line 28
    .line 29
    invoke-static {v4, v5}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    if-eqz v5, :cond_0

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_0
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->length()I

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    if-eqz v5, :cond_1

    .line 41
    .line 42
    sget-char v5, Ljava/io/File;->pathSeparatorChar:C

    .line 43
    .line 44
    invoke-virtual {p2, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    :cond_1
    invoke-virtual {p2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-lez p1, :cond_5

    .line 62
    .line 63
    sget-object p1, Lׅ/m30;->Н:Lׅ/wi0;

    .line 64
    .line 65
    iget-object v0, p1, Lׅ/fy1;->А:Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    if-eqz p0, :cond_3

    .line 72
    .line 73
    const/4 p0, 0x2

    .line 74
    return p0

    .line 75
    :cond_3
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-virtual {p1, p0}, Lׅ/fy1;->у(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    sget-object p0, Lׅ/m30;->K:Lׅ/m30;

    .line 83
    .line 84
    invoke-virtual {p0, v2}, Lׅ/y40;->С(Z)V

    .line 85
    .line 86
    .line 87
    return v1

    .line 88
    :cond_4
    if-eqz p2, :cond_5

    .line 89
    .line 90
    const-string p0, ""

    .line 91
    .line 92
    sget-object p1, Lׅ/m30;->Н:Lׅ/wi0;

    .line 93
    .line 94
    invoke-virtual {p1, p0}, Lׅ/fy1;->у(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    sget-object p0, Lׅ/m30;->K:Lׅ/m30;

    .line 98
    .line 99
    invoke-virtual {p0, v2}, Lׅ/y40;->С(Z)V

    .line 100
    .line 101
    .line 102
    return v1

    .line 103
    :cond_5
    return v2
.end method


# virtual methods
.method public final F0()I
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public final N0(Landroid/net/Uri;Lׅ/ft0;Ljava/util/ArrayList;Lׅ/ng1;)[Ljava/lang/String;
    .locals 0

    .line 1
    const-string p1, "storages"

    .line 2
    .line 3
    iput-object p1, p2, Lׅ/ft0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    sget-object p1, Lׅ/pj1;->х:[Ljava/lang/String;

    .line 6
    .line 7
    return-object p1
.end method

.method public final Y(Lcom/auris/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I
    .locals 0

    .line 1
    const-string p1, "storages"

    .line 2
    .line 3
    invoke-virtual {p2, p1, p4, p5}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final i(Lcom/auris/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Landroid/content/ContentValues;)J
    .locals 0

    .line 1
    const-string p1, "storages"

    .line 2
    .line 3
    const/4 p3, 0x0

    .line 4
    invoke-virtual {p2, p1, p3, p4}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 5
    .line 6
    .line 7
    move-result-wide p1

    .line 8
    return-wide p1
.end method

.method public final j(Lcom/auris/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I
    .locals 3

    .line 1
    :try_start_0
    const-class p1, Lcom/auris/audioplayer/Sync;

    .line 2
    .line 3
    monitor-enter p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    :try_start_1
    const-string p2, "native_acquire"

    .line 5
    .line 6
    const/4 p3, 0x1

    .line 7
    new-array p5, p3, [Ljava/lang/Class;

    .line 8
    .line 9
    const-class p6, Ljava/lang/String;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    aput-object p6, p5, v0

    .line 13
    .line 14
    invoke-virtual {p1, p2, p5}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    new-array p5, p3, [Ljava/lang/Object;

    .line 19
    .line 20
    const-string p6, "r"

    .line 21
    .line 22
    aput-object p6, p5, v0

    .line 23
    .line 24
    const/4 p6, 0x0

    .line 25
    invoke-virtual {p2, p6, p5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    const-string p2, "native_release"

    .line 29
    .line 30
    const/4 p5, 0x2

    .line 31
    new-array v1, p5, [Ljava/lang/Class;

    .line 32
    .line 33
    const-class v2, Ljava/lang/Object;

    .line 34
    .line 35
    aput-object v2, v1, v0

    .line 36
    .line 37
    sget-object v2, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 38
    .line 39
    aput-object v2, v1, p3

    .line 40
    .line 41
    invoke-virtual {p1, p2, v1}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    new-array p5, p5, [Ljava/lang/Object;

    .line 50
    .line 51
    aput-object p4, p5, v0

    .line 52
    .line 53
    aput-object v1, p5, p3

    .line 54
    .line 55
    invoke-virtual {p2, p6, p5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 56
    .line 57
    .line 58
    :try_start_2
    monitor-exit p1

    .line 59
    return v0

    .line 60
    :catch_0
    move-exception p1

    .line 61
    goto :goto_0

    .line 62
    :catchall_0
    move-exception p2

    .line 63
    monitor-exit p1

    .line 64
    throw p2
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 65
    :goto_0
    new-instance p2, Ljava/lang/RuntimeException;

    .line 66
    .line 67
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 68
    .line 69
    .line 70
    throw p2
.end method

.method public final j0()Lׅ/ci1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ge;->В:Lׅ/mg1;

    .line 2
    .line 3
    return-object v0
.end method
