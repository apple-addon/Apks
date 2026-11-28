.class public abstract Lׅ/ei1;
.super Lׅ/ge;
.source "_"

# interfaces
.implements Lׅ/jg1;
.implements Lׅ/sf1;
.implements Lׅ/wf1;
.implements Lׅ/ph1;


# static fields
.field public static H:[Ljava/lang/String;

.field public static final K:[Ljava/lang/String;

.field public static final x:Lׅ/jp;

.field public static final y:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, Lׅ/jp;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/ei1;->x:Lׅ/jp;

    .line 7
    .line 8
    const-string v6, "Downloads"

    .line 9
    .line 10
    const-string v7, "Download"

    .line 11
    .line 12
    const-string v1, "Music"

    .line 13
    .line 14
    const-string v2, "MusicFolders"

    .line 15
    .line 16
    const-string v3, "MP3"

    .line 17
    .line 18
    const-string v4, "music"

    .line 19
    .line 20
    const-string v5, "mp3"

    .line 21
    .line 22
    filled-new-array/range {v1 .. v7}, [Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sput-object v0, Lׅ/ei1;->y:[Ljava/lang/String;

    .line 27
    .line 28
    const-string v0, "_id"

    .line 29
    .line 30
    filled-new-array {v0}, [Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    sput-object v0, Lׅ/ei1;->K:[Ljava/lang/String;

    .line 35
    .line 36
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
    invoke-static {p1}, Lׅ/vp0;->E([Ljava/lang/String;)[Ljava/lang/String;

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
    invoke-static {p0}, Lׅ/jp;->y(Landroid/content/Context;)Z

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
    sget-object p1, Lׅ/a20;->H:Lׅ/fi0;

    .line 64
    .line 65
    iget-object v0, p1, Lׅ/zx1;->А:Ljava/lang/String;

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
    invoke-virtual {p1, p0}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    sget-object p0, Lׅ/a20;->Н:Lׅ/a20;

    .line 83
    .line 84
    invoke-virtual {p0, v2}, Lׅ/m30;->c(Z)V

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
    sget-object p1, Lׅ/a20;->H:Lׅ/fi0;

    .line 93
    .line 94
    invoke-virtual {p1, p0}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    sget-object p0, Lׅ/a20;->Н:Lׅ/a20;

    .line 98
    .line 99
    invoke-virtual {p0, v2}, Lׅ/m30;->c(Z)V

    .line 100
    .line 101
    .line 102
    return v1

    .line 103
    :cond_5
    return v2
.end method


# virtual methods
.method public final E0()I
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

.method public final N0(Landroid/net/Uri;Lׅ/ls0;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;
    .locals 0

    .line 1
    const-string p1, "storages"

    .line 2
    .line 3
    iput-object p1, p2, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    sget-object p1, Lׅ/ei1;->K:[Ljava/lang/String;

    .line 6
    .line 7
    return-object p1
.end method

.method public final Y(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I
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

.method public final i(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Landroid/content/ContentValues;)J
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

.method public final i0()Lׅ/rg1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final j(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I
    .locals 3

    .line 1
    :try_start_0
    invoke-static {}, Lׅ/uy1;->y()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    monitor-enter p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    :try_start_1
    const-string p2, "e"

    .line 11
    .line 12
    const/4 p3, 0x1

    .line 13
    new-array p5, p3, [Ljava/lang/Class;

    .line 14
    .line 15
    const-class p6, Ljava/lang/String;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    aput-object p6, p5, v0

    .line 19
    .line 20
    invoke-virtual {p1, p2, p5}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    new-array p5, p3, [Ljava/lang/Object;

    .line 25
    .line 26
    const-string p6, "r"

    .line 27
    .line 28
    aput-object p6, p5, v0

    .line 29
    .line 30
    const/4 p6, 0x0

    .line 31
    invoke-virtual {p2, p6, p5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    const-string p2, "Fe"

    .line 35
    .line 36
    const/4 p5, 0x2

    .line 37
    new-array v1, p5, [Ljava/lang/Class;

    .line 38
    .line 39
    const-class v2, Ljava/lang/Object;

    .line 40
    .line 41
    aput-object v2, v1, v0

    .line 42
    .line 43
    sget-object v2, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 44
    .line 45
    aput-object v2, v1, p3

    .line 46
    .line 47
    invoke-virtual {p1, p2, v1}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    new-array p5, p5, [Ljava/lang/Object;

    .line 56
    .line 57
    aput-object p4, p5, v0

    .line 58
    .line 59
    aput-object v1, p5, p3

    .line 60
    .line 61
    invoke-virtual {p2, p6, p5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 62
    .line 63
    .line 64
    :try_start_2
    monitor-exit p1

    .line 65
    return v0

    .line 66
    :catch_0
    move-exception p1

    .line 67
    goto :goto_0

    .line 68
    :catchall_0
    move-exception p2

    .line 69
    monitor-exit p1

    .line 70
    throw p2
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 71
    :goto_0
    new-instance p2, Ljava/lang/RuntimeException;

    .line 72
    .line 73
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 74
    .line 75
    .line 76
    throw p2
.end method
