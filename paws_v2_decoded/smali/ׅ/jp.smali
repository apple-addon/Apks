.class public final Lׅ/jp;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static B:I = -0x1

.field public static А:Ljava/util/Locale;

.field public static final В:Lׅ/jp;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/jp;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/jp;->В:Lׅ/jp;

    .line 7
    .line 8
    return-void
.end method

.method public static final A(Landroid/content/Context;)Z
    .locals 4

    .line 1
    sget-object v0, Lׅ/jp;->В:Lׅ/jp;

    .line 2
    .line 3
    invoke-static {p0}, Lׅ/jp;->А(Landroid/content/Context;)Ljava/util/Locale;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget v2, Lׅ/jp;->B:I

    .line 9
    .line 10
    const/4 v3, -0x1

    .line 11
    if-eq v2, v3, :cond_1

    .line 12
    .line 13
    sget-object v2, Lׅ/jp;->А:Ljava/util/Locale;

    .line 14
    .line 15
    invoke-static {v2, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    sget p0, Lׅ/jp;->B:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    if-ne p0, v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v1, 0x0

    .line 28
    :goto_0
    monitor-exit v0

    .line 29
    return v1

    .line 30
    :catchall_0
    move-exception p0

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    :try_start_1
    sput-object v1, Lׅ/jp;->А:Ljava/util/Locale;

    .line 33
    .line 34
    invoke-static {p0}, Lׅ/jp;->х(Landroid/content/Context;)Z

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    sput p0, Lׅ/jp;->B:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    .line 40
    monitor-exit v0

    .line 41
    return p0

    .line 42
    :goto_1
    monitor-exit v0

    .line 43
    throw p0
.end method

.method public static B(Landroid/content/Context;)Z
    .locals 1

    .line 1
    sget-boolean v0, Lׅ/fi1;->В:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p0}, Lׅ/jp;->y(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {p0}, Lׅ/jp;->В(Landroid/content/Context;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    sget-object p0, Lׅ/a20;->f1:Lׅ/mt1;

    .line 18
    .line 19
    iget-boolean p0, p0, Lׅ/hh;->А:Z

    .line 20
    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    const/4 p0, 0x1

    .line 24
    return p0

    .line 25
    :cond_0
    const/4 p0, 0x0

    .line 26
    return p0
.end method

.method public static x(Landroid/content/Context;)Ljava/util/TreeSet;
    .locals 3

    .line 1
    invoke-static {}, Lkotlin/text/StringsKt;->Н()Ljava/util/Comparator;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    new-array v1, v1, [Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {v0, v1}, Lkotlin/collections/SetsKt;->B(Ljava/util/Comparator;[Ljava/lang/Object;)Ljava/util/TreeSet;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "storage"

    .line 13
    .line 14
    invoke-virtual {p0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const-string v1, "null cannot be cast to non-null type android.os.storage.StorageManager"

    .line 19
    .line 20
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    check-cast p0, Landroid/os/storage/StorageManager;

    .line 24
    .line 25
    invoke-virtual {p0}, Landroid/os/storage/StorageManager;->getStorageVolumes()Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_2

    .line 38
    .line 39
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Landroid/os/storage/StorageVolume;

    .line 44
    .line 45
    invoke-virtual {v1}, Landroid/os/storage/StorageVolume;->isRemovable()Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_0

    .line 50
    .line 51
    invoke-virtual {v1}, Landroid/os/storage/StorageVolume;->getUuid()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    if-eqz v1, :cond_0

    .line 56
    .line 57
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-nez v2, :cond_1

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 65
    .line 66
    invoke-virtual {v1, v2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-static {v1}, Lׅ/vp0;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {v0, v1}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_2
    return-object v0
.end method

.method public static y(Landroid/content/Context;)Z
    .locals 2

    .line 1
    sget-boolean v0, Lׅ/fi1;->В:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    .line 7
    const/16 v1, 0x1d

    .line 8
    .line 9
    if-lt v0, v1, :cond_0

    .line 10
    .line 11
    sget-object v0, Lׅ/a20;->f1:Lׅ/mt1;

    .line 12
    .line 13
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-static {p0}, Lׅ/jp;->В(Landroid/content/Context;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-nez p0, :cond_1

    .line 22
    .line 23
    :cond_0
    const/4 p0, 0x1

    .line 24
    return p0

    .line 25
    :cond_1
    const/4 p0, 0x0

    .line 26
    return p0
.end method

.method public static А(Landroid/content/Context;)Ljava/util/Locale;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    .line 4
    const/16 v2, 0x18

    .line 5
    .line 6
    if-lt v1, v2, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    if-eqz p0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/content/res/Configuration;->getLocales()Landroid/os/LocaleList;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-virtual {p0, v1}, Landroid/os/LocaleList;->get(I)Ljava/util/Locale;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0

    .line 30
    :catchall_0
    move-exception p0

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    if-eqz p0, :cond_1

    .line 37
    .line 38
    invoke-virtual {p0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    if-eqz p0, :cond_1

    .line 43
    .line 44
    iget-object p0, p0, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    return-object p0

    .line 47
    :cond_1
    return-object v0

    .line 48
    :goto_0
    const-string v1, "CountryDetector"

    .line 49
    .line 50
    const-string v2, ""

    .line 51
    .line 52
    invoke-static {v1, v2, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 53
    .line 54
    .line 55
    return-object v0
.end method

.method public static В(Landroid/content/Context;)Z
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1d

    .line 4
    .line 5
    if-lt v0, v1, :cond_1

    .line 6
    .line 7
    const/16 v2, 0x20

    .line 8
    .line 9
    if-le v0, v2, :cond_0

    .line 10
    .line 11
    const-class v2, Lׅ/p8;

    .line 12
    .line 13
    invoke-static {p0, v2}, Lcom/maxmpz/utils/AUtils;->a(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Lׅ/p8;

    .line 18
    .line 19
    if-eqz p0, :cond_1

    .line 20
    .line 21
    check-cast p0, Lcom/maxmpz/audioplayer/Application;

    .line 22
    .line 23
    if-lt v0, v1, :cond_1

    .line 24
    .line 25
    const/16 v1, 0x1f

    .line 26
    .line 27
    if-le v0, v1, :cond_0

    .line 28
    .line 29
    invoke-static {p0}, Lׅ/ip0;->В(Landroid/content/Context;)Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    if-eqz p0, :cond_1

    .line 34
    .line 35
    :cond_0
    const/4 p0, 0x1

    .line 36
    return p0

    .line 37
    :cond_1
    const/4 p0, 0x0

    .line 38
    return p0
.end method

.method public static Х(Landroid/content/Context;)[Ljava/lang/String;
    .locals 15

    .line 1
    invoke-static {p0}, Lׅ/jp;->y(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0}, Lׅ/jp;->B(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    new-instance v2, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v3, "RestStorages"

    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    if-nez v0, :cond_9

    .line 18
    .line 19
    new-instance v5, Ljava/util/ArrayList;

    .line 20
    .line 21
    const/16 v6, 0x10

    .line 22
    .line 23
    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 24
    .line 25
    .line 26
    const/4 v6, 0x0

    .line 27
    :try_start_0
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 28
    .line 29
    .line 30
    move-result-object v7

    .line 31
    if-eqz v7, :cond_2

    .line 32
    .line 33
    invoke-virtual {v7}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 37
    if-eqz v8, :cond_1

    .line 38
    .line 39
    :try_start_1
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 40
    .line 41
    .line 42
    move-result v9

    .line 43
    if-nez v9, :cond_0

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :catchall_0
    move-exception v7

    .line 51
    move-object v9, v8

    .line 52
    move-object v8, v6

    .line 53
    goto :goto_3

    .line 54
    :cond_1
    :goto_0
    move-object v8, v6

    .line 55
    :goto_1
    :try_start_2
    invoke-virtual {v7}, Ljava/io/File;->getCanonicalFile()Ljava/io/File;

    .line 56
    .line 57
    .line 58
    move-result-object v7

    .line 59
    invoke-virtual {v7}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v7
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 63
    if-eqz v7, :cond_3

    .line 64
    .line 65
    :try_start_3
    invoke-virtual {v7, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v9
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 69
    if-eqz v9, :cond_3

    .line 70
    .line 71
    move-object v7, v6

    .line 72
    goto :goto_4

    .line 73
    :catchall_1
    move-exception v9

    .line 74
    move-object v14, v8

    .line 75
    move-object v8, v7

    .line 76
    move-object v7, v9

    .line 77
    move-object v9, v14

    .line 78
    goto :goto_3

    .line 79
    :catch_0
    move-exception v9

    .line 80
    goto :goto_2

    .line 81
    :catch_1
    move-exception v9

    .line 82
    move-object v7, v6

    .line 83
    :goto_2
    :try_start_4
    invoke-virtual {v9}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 84
    .line 85
    .line 86
    goto :goto_4

    .line 87
    :catchall_2
    move-exception v7

    .line 88
    move-object v8, v6

    .line 89
    move-object v9, v8

    .line 90
    goto :goto_3

    .line 91
    :cond_2
    move-object v7, v6

    .line 92
    move-object v8, v7

    .line 93
    goto :goto_4

    .line 94
    :goto_3
    const-string v10, ""

    .line 95
    .line 96
    invoke-static {v3, v10, v7}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 97
    .line 98
    .line 99
    move-object v7, v8

    .line 100
    move-object v8, v9

    .line 101
    :cond_3
    :goto_4
    const-string v9, " "

    .line 102
    .line 103
    invoke-static {v9}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 104
    .line 105
    .line 106
    move-result-object v9

    .line 107
    const-string v10, "^/$|^/(?:dev|data(?!/system/scsi)|data/data|data/user_de|my_product|my_heytap|my_company|my_preload|my_stock|my_region|my_carrier|my_engineering|my_manifest|system_ext|omr|sbfs|proc|su|cache|vendor|odm|dsp|OP|product|version|preinstall|preload|persist|system|sys|sns|mpt|mnv|cust|efs|pds|acct|osh|oem|hidden|custom|ADF|APD|patch_hw|firmware|lta-label|\\.|apex|prism|optics|bionic|var/run|bootstrap-apex|metadata|vendor_[^/]*|system_[^/]*|data/misc/profiles.*?|data_mirror.*?|mnt/(asec|obb|idd|vendor|installer|\\.lfs|androidwritable|user|pass_through))(?:/|$)|/Android/obb$"

    .line 108
    .line 109
    invoke-static {v10}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 110
    .line 111
    .line 112
    move-result-object v10

    .line 113
    const-string v11, "/proc/mounts"

    .line 114
    .line 115
    :try_start_5
    new-instance v12, Ljava/io/BufferedReader;

    .line 116
    .line 117
    new-instance v13, Ljava/io/FileReader;

    .line 118
    .line 119
    invoke-direct {v13, v11}, Ljava/io/FileReader;-><init>(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    invoke-direct {v12, v13}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 123
    .line 124
    .line 125
    :try_start_6
    new-instance v6, Lׅ/re0;

    .line 126
    .line 127
    const/4 v11, 0x1

    .line 128
    invoke-direct {v6, v9, v10, v5, v11}, Lׅ/re0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 129
    .line 130
    .line 131
    invoke-static {v12, v6}, Lkotlin/io/CloseableKt;->forEachLine(Ljava/io/BufferedReader;Lkotlin/jvm/functions/Function1;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 132
    .line 133
    .line 134
    :goto_5
    invoke-static {v12}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 135
    .line 136
    .line 137
    goto :goto_7

    .line 138
    :catchall_3
    move-exception v6

    .line 139
    goto :goto_6

    .line 140
    :catchall_4
    move-exception v9

    .line 141
    move-object v12, v6

    .line 142
    move-object v6, v9

    .line 143
    :goto_6
    :try_start_7
    const-string v9, "readProcMounts failed to read /proc/mounts, scanning /mnt/ only"

    .line 144
    .line 145
    invoke-static {v3, v9, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_6

    .line 146
    .line 147
    .line 148
    :try_start_8
    const-string v6, "DataHostUtils"

    .line 149
    .line 150
    invoke-virtual {p0, v6}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v6

    .line 154
    const-string v9, "null cannot be cast to non-null type com.maxmpz.audioplayer.data.DataHostUtils"

    .line 155
    .line 156
    invoke-static {v6, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    check-cast v6, Lׅ/br;

    .line 160
    .line 161
    const-string v6, "/mnt/"

    .line 162
    .line 163
    invoke-static {v5, v6}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_scan_mnt(Ljava/util/ArrayList;Ljava/lang/String;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 164
    .line 165
    .line 166
    goto :goto_5

    .line 167
    :catchall_5
    move-exception v6

    .line 168
    :try_start_9
    const-string v9, "readProcMounts failed to scan /mnt/"

    .line 169
    .line 170
    invoke-static {v3, v9, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    .line 171
    .line 172
    .line 173
    goto :goto_5

    .line 174
    :goto_7
    new-instance v6, Ljava/util/HashSet;

    .line 175
    .line 176
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 177
    .line 178
    .line 179
    move-result v9

    .line 180
    invoke-direct {v6, v9}, Ljava/util/HashSet;-><init>(I)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 184
    .line 185
    .line 186
    move-result v9

    .line 187
    const/4 v10, 0x0

    .line 188
    :cond_4
    :goto_8
    if-ge v10, v9, :cond_9

    .line 189
    .line 190
    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v11

    .line 194
    add-int/lit8 v10, v10, 0x1

    .line 195
    .line 196
    check-cast v11, Ljava/lang/String;

    .line 197
    .line 198
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 199
    .line 200
    .line 201
    move-result v12

    .line 202
    if-nez v12, :cond_5

    .line 203
    .line 204
    goto :goto_8

    .line 205
    :cond_5
    invoke-virtual {v11, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v12

    .line 209
    if-eqz v12, :cond_6

    .line 210
    .line 211
    invoke-virtual {v6, v11}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v12

    .line 215
    if-eqz v12, :cond_4

    .line 216
    .line 217
    invoke-static {v11}, Lׅ/vp0;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v11

    .line 221
    invoke-virtual {v2, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    goto :goto_8

    .line 225
    :cond_6
    new-instance v12, Ljava/io/File;

    .line 226
    .line 227
    invoke-direct {v12, v11}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v12}, Ljava/io/File;->exists()Z

    .line 231
    .line 232
    .line 233
    move-result v13

    .line 234
    if-eqz v13, :cond_4

    .line 235
    .line 236
    invoke-virtual {v12}, Ljava/io/File;->canRead()Z

    .line 237
    .line 238
    .line 239
    move-result v12

    .line 240
    if-eqz v12, :cond_4

    .line 241
    .line 242
    invoke-virtual {v11, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    move-result v12

    .line 246
    if-eqz v12, :cond_7

    .line 247
    .line 248
    goto :goto_8

    .line 249
    :cond_7
    const-string v12, "/storage/emulated/legacy"

    .line 250
    .line 251
    invoke-virtual {v11, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    move-result v12

    .line 255
    if-eqz v12, :cond_8

    .line 256
    .line 257
    goto :goto_8

    .line 258
    :cond_8
    invoke-virtual {v6, v11}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    move-result v12

    .line 262
    if-eqz v12, :cond_4

    .line 263
    .line 264
    invoke-static {v11}, Lׅ/vp0;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v11

    .line 268
    invoke-virtual {v2, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 269
    .line 270
    .line 271
    goto :goto_8

    .line 272
    :catchall_6
    move-exception p0

    .line 273
    invoke-static {v12}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 274
    .line 275
    .line 276
    throw p0

    .line 277
    :cond_9
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 278
    .line 279
    const/16 v6, 0x17

    .line 280
    .line 281
    if-lt v5, v6, :cond_10

    .line 282
    .line 283
    const/4 v5, 0x1

    .line 284
    if-nez v0, :cond_a

    .line 285
    .line 286
    if-nez v1, :cond_a

    .line 287
    .line 288
    const/4 v6, 0x1

    .line 289
    goto :goto_9

    .line 290
    :cond_a
    const/4 v6, 0x0

    .line 291
    :goto_9
    if-nez v0, :cond_c

    .line 292
    .line 293
    if-eqz v1, :cond_b

    .line 294
    .line 295
    goto :goto_a

    .line 296
    :cond_b
    const/4 v7, 0x0

    .line 297
    goto :goto_b

    .line 298
    :cond_c
    :goto_a
    const/4 v7, 0x1

    .line 299
    :goto_b
    invoke-static {p0, v6, v7, v5, v4}, Lׅ/fk1;->p(Landroid/content/Context;ZZZZ)Ljava/util/HashMap;

    .line 300
    .line 301
    .line 302
    move-result-object v5

    .line 303
    if-eqz v5, :cond_10

    .line 304
    .line 305
    invoke-virtual {v5}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 306
    .line 307
    .line 308
    move-result-object v5

    .line 309
    new-instance v6, Ljava/util/ArrayList;

    .line 310
    .line 311
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 312
    .line 313
    .line 314
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 315
    .line 316
    .line 317
    move-result-object v5

    .line 318
    :goto_c
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 319
    .line 320
    .line 321
    move-result v7

    .line 322
    if-eqz v7, :cond_d

    .line 323
    .line 324
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 325
    .line 326
    .line 327
    move-result-object v7

    .line 328
    check-cast v7, Lׅ/hk1;

    .line 329
    .line 330
    iget-object v7, v7, Lׅ/hk1;->A:Ljava/lang/String;

    .line 331
    .line 332
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    goto :goto_c

    .line 336
    :cond_d
    if-nez v0, :cond_e

    .line 337
    .line 338
    if-eqz v1, :cond_f

    .line 339
    .line 340
    :cond_e
    invoke-static {}, Lkotlin/text/StringsKt;->Н()Ljava/util/Comparator;

    .line 341
    .line 342
    .line 343
    move-result-object v0

    .line 344
    invoke-static {v6, v0}, Lkotlin/collections/CollectionsKt;->с(Ljava/util/ArrayList;Ljava/util/Comparator;)V

    .line 345
    .line 346
    .line 347
    :cond_f
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 348
    .line 349
    .line 350
    :cond_10
    new-instance v0, Ljava/util/HashMap;

    .line 351
    .line 352
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 353
    .line 354
    .line 355
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 356
    .line 357
    .line 358
    move-result-object p0

    .line 359
    invoke-virtual {p0}, Landroid/content/ContentResolver;->getPersistedUriPermissions()Ljava/util/List;

    .line 360
    .line 361
    .line 362
    move-result-object p0

    .line 363
    invoke-static {p0, v0}, Lׅ/fk1;->Х(Ljava/util/List;Ljava/util/HashMap;)V

    .line 364
    .line 365
    .line 366
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 367
    .line 368
    .line 369
    move-result-object p0

    .line 370
    new-instance v0, Ljava/util/ArrayList;

    .line 371
    .line 372
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 373
    .line 374
    .line 375
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 376
    .line 377
    .line 378
    move-result-object p0

    .line 379
    :goto_d
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 380
    .line 381
    .line 382
    move-result v1

    .line 383
    if-eqz v1, :cond_11

    .line 384
    .line 385
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 386
    .line 387
    .line 388
    move-result-object v1

    .line 389
    check-cast v1, Lׅ/hk1;

    .line 390
    .line 391
    iget-object v1, v1, Lׅ/hk1;->A:Ljava/lang/String;

    .line 392
    .line 393
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 394
    .line 395
    .line 396
    goto :goto_d

    .line 397
    :cond_11
    invoke-static {}, Lkotlin/text/StringsKt;->Н()Ljava/util/Comparator;

    .line 398
    .line 399
    .line 400
    move-result-object p0

    .line 401
    invoke-static {v0, p0}, Lkotlin/collections/CollectionsKt;->с(Ljava/util/ArrayList;Ljava/util/Comparator;)V

    .line 402
    .line 403
    .line 404
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 405
    .line 406
    .line 407
    new-array p0, v4, [Ljava/lang/String;

    .line 408
    .line 409
    invoke-virtual {v2, p0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 410
    .line 411
    .line 412
    move-result-object p0

    .line 413
    check-cast p0, [Ljava/lang/String;

    .line 414
    .line 415
    invoke-static {p0}, Lׅ/vp0;->E([Ljava/lang/String;)[Ljava/lang/String;

    .line 416
    .line 417
    .line 418
    move-result-object p0

    .line 419
    invoke-static {p0}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    move-result-object v0

    .line 423
    const-string v1, "Available mounts="

    .line 424
    .line 425
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 426
    .line 427
    .line 428
    move-result-object v0

    .line 429
    invoke-static {v3, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 430
    .line 431
    .line 432
    return-object p0
.end method

.method public static х(Landroid/content/Context;)Z
    .locals 7

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    sget-object v1, Lׅ/p20;->y2:Lׅ/mt1;

    .line 4
    .line 5
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    const-string v3, "CountryDetector"

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    const-string p0, "isInRussiaImpl override_region"

    .line 13
    .line 14
    invoke-static {v3, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 15
    .line 16
    .line 17
    return v2

    .line 18
    :cond_0
    const-string v1, "ru"

    .line 19
    .line 20
    filled-new-array {v1}, [Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->о([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const-string v4, "cn"

    .line 29
    .line 30
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    const/4 v4, 0x0

    .line 34
    :try_start_0
    invoke-static {p0}, Lׅ/jp;->А(Landroid/content/Context;)Ljava/util/Locale;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    if-eqz v5, :cond_1

    .line 39
    .line 40
    invoke-virtual {v5}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    goto :goto_0

    .line 45
    :catchall_0
    move-exception v5

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    move-object v5, v4

    .line 48
    :goto_0
    if-eqz v5, :cond_3

    .line 49
    .line 50
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    if-nez v6, :cond_2

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_2
    sget-object v6, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 58
    .line 59
    invoke-virtual {v5, v6}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    goto :goto_3

    .line 64
    :goto_1
    invoke-static {v3, v0, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 65
    .line 66
    .line 67
    :cond_3
    :goto_2
    move-object v5, v4

    .line 68
    :goto_3
    invoke-static {v1, v5}, Lkotlin/collections/CollectionsKt;->y(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v5

    .line 72
    if-eqz v5, :cond_4

    .line 73
    .line 74
    goto :goto_7

    .line 75
    :cond_4
    :try_start_1
    const-string v5, "phone"

    .line 76
    .line 77
    invoke-virtual {p0, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    const-string v5, "null cannot be cast to non-null type android.telephony.TelephonyManager"

    .line 82
    .line 83
    invoke-static {p0, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    check-cast p0, Landroid/telephony/TelephonyManager;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 87
    .line 88
    :try_start_2
    invoke-virtual {p0}, Landroid/telephony/TelephonyManager;->getSimCountryIso()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v5

    .line 92
    if-eqz v5, :cond_6

    .line 93
    .line 94
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 95
    .line 96
    .line 97
    move-result v6

    .line 98
    if-nez v6, :cond_5

    .line 99
    .line 100
    goto :goto_4

    .line 101
    :cond_5
    sget-object v6, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 102
    .line 103
    invoke-virtual {v5, v6}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 107
    goto :goto_5

    .line 108
    :catchall_1
    move-exception v5

    .line 109
    :try_start_3
    invoke-static {v3, v0, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 110
    .line 111
    .line 112
    :cond_6
    :goto_4
    move-object v5, v4

    .line 113
    :goto_5
    invoke-static {v1, v5}, Lkotlin/collections/CollectionsKt;->y(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 117
    if-eqz v5, :cond_7

    .line 118
    .line 119
    goto :goto_7

    .line 120
    :cond_7
    :try_start_4
    invoke-virtual {p0}, Landroid/telephony/TelephonyManager;->getNetworkCountryIso()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    if-eqz p0, :cond_9

    .line 125
    .line 126
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 127
    .line 128
    .line 129
    move-result v5

    .line 130
    if-nez v5, :cond_8

    .line 131
    .line 132
    goto :goto_6

    .line 133
    :cond_8
    sget-object v5, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 134
    .line 135
    invoke-virtual {p0, v5}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v4
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 139
    goto :goto_6

    .line 140
    :catchall_2
    move-exception p0

    .line 141
    :try_start_5
    invoke-static {v3, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 142
    .line 143
    .line 144
    :cond_9
    :goto_6
    invoke-static {v1, v4}, Lkotlin/collections/CollectionsKt;->y(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 148
    if-eqz p0, :cond_a

    .line 149
    .line 150
    :goto_7
    return v2

    .line 151
    :catchall_3
    move-exception p0

    .line 152
    invoke-static {v3, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 153
    .line 154
    .line 155
    :cond_a
    const/4 p0, 0x0

    .line 156
    return p0
.end method


# virtual methods
.method public X(Landroid/content/Context;)Lׅ/g7;
    .locals 17

    .line 1
    const-string v1, "RestStorages"

    .line 2
    .line 3
    sget-object v0, Lׅ/a20;->H:Lׅ/fi0;

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/zx1;->А:Ljava/lang/String;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    const/4 v4, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 13
    .line 14
    .line 15
    move-result v5

    .line 16
    if-eqz v5, :cond_8

    .line 17
    .line 18
    :cond_0
    invoke-static/range {p1 .. p1}, Lׅ/jp;->y(Landroid/content/Context;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    new-instance v0, Lׅ/g7;

    .line 25
    .line 26
    sget-object v1, Lׅ/kx1;->y:[Ljava/lang/String;

    .line 27
    .line 28
    const/16 v2, 0x17

    .line 29
    .line 30
    invoke-direct {v0, v1, v2, v4}, Lׅ/g7;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    return-object v0

    .line 34
    :cond_1
    monitor-enter p0

    .line 35
    :try_start_0
    invoke-static/range {p1 .. p1}, Lׅ/jp;->Х(Landroid/content/Context;)[Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    sput-object v5, Lׅ/ei1;->H:[Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 40
    .line 41
    monitor-exit p0

    .line 42
    const-string v6, ""

    .line 43
    .line 44
    new-instance v7, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    invoke-static {}, Lkotlin/text/StringsKt;->Н()Ljava/util/Comparator;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    new-array v8, v2, [Ljava/lang/String;

    .line 54
    .line 55
    invoke-static {v0, v8}, Lkotlin/collections/SetsKt;->B(Ljava/util/Comparator;[Ljava/lang/Object;)Ljava/util/TreeSet;

    .line 56
    .line 57
    .line 58
    move-result-object v8

    .line 59
    new-instance v0, Ljava/lang/StringBuilder;

    .line 60
    .line 61
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 62
    .line 63
    .line 64
    array-length v9, v5

    .line 65
    const/4 v10, 0x0

    .line 66
    :goto_0
    if-ge v10, v9, :cond_4

    .line 67
    .line 68
    aget-object v11, v5, v10

    .line 69
    .line 70
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 71
    .line 72
    .line 73
    move-result v12

    .line 74
    if-lez v12, :cond_3

    .line 75
    .line 76
    invoke-static {v11}, Lׅ/fk1;->c(Ljava/lang/String;)Z

    .line 77
    .line 78
    .line 79
    move-result v12

    .line 80
    if-nez v12, :cond_3

    .line 81
    .line 82
    sget-object v12, Lׅ/ei1;->y:[Ljava/lang/String;

    .line 83
    .line 84
    const/4 v13, 0x0

    .line 85
    :goto_1
    const/4 v14, 0x7

    .line 86
    if-ge v13, v14, :cond_3

    .line 87
    .line 88
    aget-object v14, v12, v13

    .line 89
    .line 90
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-static {v0}, Lׅ/vp0;->o(Ljava/lang/StringBuilder;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    sget-char v14, Ljava/io/File;->separatorChar:C

    .line 103
    .line 104
    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v14

    .line 111
    new-instance v15, Ljava/io/File;

    .line 112
    .line 113
    invoke-direct {v15, v14}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v15}, Ljava/io/File;->exists()Z

    .line 117
    .line 118
    .line 119
    move-result v16

    .line 120
    if-eqz v16, :cond_2

    .line 121
    .line 122
    invoke-virtual {v15}, Ljava/io/File;->canRead()Z

    .line 123
    .line 124
    .line 125
    move-result v15

    .line 126
    if-eqz v15, :cond_2

    .line 127
    .line 128
    invoke-virtual {v8, v14}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v15

    .line 132
    if-eqz v15, :cond_2

    .line 133
    .line 134
    invoke-virtual {v7, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    sget-object v14, Ljava/io/File;->pathSeparator:Ljava/lang/String;

    .line 138
    .line 139
    invoke-virtual {v7, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    :cond_2
    add-int/lit8 v13, v13, 0x1

    .line 143
    .line 144
    goto :goto_1

    .line 145
    :cond_3
    add-int/lit8 v10, v10, 0x1

    .line 146
    .line 147
    goto :goto_0

    .line 148
    :cond_4
    :try_start_1
    sget-object v0, Landroid/os/Environment;->DIRECTORY_MUSIC:Ljava/lang/String;

    .line 149
    .line 150
    move-object/from16 v9, p1

    .line 151
    .line 152
    invoke-virtual {v9, v0}, Landroid/content/Context;->getExternalFilesDirs(Ljava/lang/String;)[Ljava/io/File;

    .line 153
    .line 154
    .line 155
    move-result-object v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 156
    goto :goto_2

    .line 157
    :catchall_0
    move-exception v0

    .line 158
    invoke-static {v1, v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 159
    .line 160
    .line 161
    :goto_2
    if-eqz v4, :cond_6

    .line 162
    .line 163
    array-length v9, v4

    .line 164
    const/4 v10, 0x0

    .line 165
    :goto_3
    if-ge v10, v9, :cond_6

    .line 166
    .line 167
    aget-object v0, v4, v10

    .line 168
    .line 169
    if-eqz v0, :cond_5

    .line 170
    .line 171
    :try_start_2
    invoke-virtual {v0}, Ljava/io/File;->getCanonicalPath()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v11

    .line 175
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 176
    .line 177
    .line 178
    move-result v12

    .line 179
    if-eqz v12, :cond_5

    .line 180
    .line 181
    invoke-virtual {v8, v11}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v11

    .line 185
    if-eqz v11, :cond_5

    .line 186
    .line 187
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    invoke-static {v0}, Lׅ/vp0;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    sget-char v0, Ljava/io/File;->pathSeparatorChar:C

    .line 199
    .line 200
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 201
    .line 202
    .line 203
    goto :goto_4

    .line 204
    :catch_0
    move-exception v0

    .line 205
    invoke-static {v1, v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 206
    .line 207
    .line 208
    :cond_5
    :goto_4
    add-int/lit8 v10, v10, 0x1

    .line 209
    .line 210
    goto :goto_3

    .line 211
    :cond_6
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->length()I

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    if-lez v0, :cond_7

    .line 216
    .line 217
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->length()I

    .line 218
    .line 219
    .line 220
    move-result v0

    .line 221
    sub-int/2addr v0, v3

    .line 222
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->charAt(I)C

    .line 223
    .line 224
    .line 225
    move-result v0

    .line 226
    sget-char v4, Ljava/io/File;->pathSeparatorChar:C

    .line 227
    .line 228
    if-ne v0, v4, :cond_7

    .line 229
    .line 230
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->length()I

    .line 231
    .line 232
    .line 233
    move-result v0

    .line 234
    sub-int/2addr v0, v3

    .line 235
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 236
    .line 237
    .line 238
    :cond_7
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    move-object v4, v5

    .line 243
    :cond_8
    sget-object v5, Ljava/io/File;->pathSeparator:Ljava/lang/String;

    .line 244
    .line 245
    filled-new-array {v5}, [Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v5

    .line 249
    invoke-static {v0, v5}, Lkotlin/text/StringsKt;->h(Ljava/lang/String;[Ljava/lang/String;)Ljava/util/List;

    .line 250
    .line 251
    .line 252
    move-result-object v5

    .line 253
    new-array v6, v2, [Ljava/lang/String;

    .line 254
    .line 255
    invoke-interface {v5, v6}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object v5

    .line 259
    check-cast v5, [Ljava/lang/String;

    .line 260
    .line 261
    invoke-static {v5}, Lׅ/vp0;->E([Ljava/lang/String;)[Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v5

    .line 265
    invoke-static {v5}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v6

    .line 269
    if-eqz v4, :cond_9

    .line 270
    .line 271
    const/4 v2, 0x1

    .line 272
    :cond_9
    const-string v3, "Using foldersPref="

    .line 273
    .line 274
    const-string v7, " folders="

    .line 275
    .line 276
    const-string v8, " defaults="

    .line 277
    .line 278
    invoke-static {v3, v0, v7, v6, v8}, Lׅ/cz0;->P(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 279
    .line 280
    .line 281
    move-result-object v0

    .line 282
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 283
    .line 284
    .line 285
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v0

    .line 289
    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 290
    .line 291
    .line 292
    new-instance v0, Lׅ/g7;

    .line 293
    .line 294
    const/16 v1, 0x17

    .line 295
    .line 296
    invoke-direct {v0, v5, v1, v4}, Lׅ/g7;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 297
    .line 298
    .line 299
    return-object v0

    .line 300
    :catchall_1
    move-exception v0

    .line 301
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 302
    throw v0
.end method
