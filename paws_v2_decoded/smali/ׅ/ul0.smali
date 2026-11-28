.class public final Lׅ/ul0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/qv;
.implements Lׅ/t51;
.implements Lׅ/gm1;
.implements Lׅ/z71;
.implements Lcom/maxmpz/audioplayer/scanner/DirScannerAPI$Callbacks;
.implements Lׅ/bh0;
.implements Lׅ/f32;
.implements Lׅ/y00;
.implements Lׅ/kj1;
.implements Lׅ/y1;


# instance fields
.field public final A:Ljava/lang/Object;

.field public final synthetic B:I


# direct methods
.method public constructor <init>(I)V
    .locals 3

    iput p1, p0, Lׅ/ul0;->B:I

    sparse-switch p1, :sswitch_data_0

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    new-instance p1, Lkotlin/collections/ArrayDeque;

    invoke-direct {p1}, Lkotlin/collections/ArrayDeque;-><init>()V

    iput-object p1, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    return-void

    .line 10
    :sswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    new-instance p1, Lׅ/cy0;

    const/4 v0, 0x4

    const/4 v1, 0x0

    .line 12
    invoke-direct {p1, v0, v1}, Lׅ/cy0;-><init>(II)V

    .line 13
    iput-object p1, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    return-void

    .line 14
    :sswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 15
    new-instance p1, Landroid/os/Bundle;

    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    iput-object p1, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    return-void

    .line 16
    :sswitch_2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    new-instance p1, Ljava/util/LinkedHashMap;

    const/4 v0, 0x1

    const/4 v1, 0x0

    const/high16 v2, 0x3f400000    # 0.75f

    invoke-direct {p1, v1, v2, v0}, Ljava/util/LinkedHashMap;-><init>(IFZ)V

    iput-object p1, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        0x2 -> :sswitch_2
        0x8 -> :sswitch_1
        0x15 -> :sswitch_0
    .end sparse-switch
.end method

.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/ul0;->B:I

    iput-object p2, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/support/v4/media/session/MediaSessionCompat$Token;)V
    .locals 2

    const/4 v0, 0x7

    iput v0, p0, Lׅ/ul0;->B:I

    .line 24
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p2, :cond_1

    .line 25
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    invoke-static {v0}, Lj$/util/DesugarCollections;->synchronizedSet(Ljava/util/Set;)Ljava/util/Set;

    .line 26
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1d

    if-lt v0, v1, :cond_0

    .line 27
    new-instance v0, Lׅ/mq0;

    .line 28
    invoke-direct {v0, p1, p2}, Landroid/support/v4/media/session/B;-><init>(Landroid/content/Context;Landroid/support/v4/media/session/MediaSessionCompat$Token;)V

    .line 29
    iput-object v0, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    goto :goto_0

    .line 30
    :cond_0
    new-instance v0, Landroid/support/v4/media/session/B;

    invoke-direct {v0, p1, p2}, Landroid/support/v4/media/session/B;-><init>(Landroid/content/Context;Landroid/support/v4/media/session/MediaSessionCompat$Token;)V

    iput-object v0, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    :goto_0
    return-void

    .line 31
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "sessionToken must not be null"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(Landroid/support/v4/media/MediaMetadataCompat;)V
    .locals 1

    const/16 v0, 0x8

    iput v0, p0, Lׅ/ul0;->B:I

    .line 32
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 33
    new-instance v0, Landroid/os/Bundle;

    iget-object p1, p1, Landroid/support/v4/media/MediaMetadataCompat;->B:Landroid/os/Bundle;

    invoke-direct {v0, p1}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    iput-object v0, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 34
    invoke-static {v0}, Lׅ/ls0;->g(Landroid/os/Bundle;)V

    return-void
.end method

.method public constructor <init>(Landroidx/core/widget/NestedScrollView;)V
    .locals 2

    const/16 v0, 0x17

    iput v0, p0, Lׅ/ul0;->B:I

    .line 18
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 19
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x23

    if-lt v0, v1, :cond_0

    .line 20
    new-instance v0, Lׅ/xm1;

    invoke-direct {v0, p1}, Lׅ/xm1;-><init>(Landroidx/core/widget/NestedScrollView;)V

    iput-object v0, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    goto :goto_0

    .line 21
    :cond_0
    new-instance p1, Lׅ/kx;

    .line 22
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 23
    iput-object p1, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    :goto_0
    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/cast/MediaInfo;)V
    .locals 13

    const/16 v0, 0x9

    iput v0, p0, Lׅ/ul0;->B:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v1, Lcom/google/android/gms/cast/MediaQueueItem;

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x1

    const-wide/high16 v5, 0x7ff8000000000000L    # Double.NaN

    const-wide/high16 v7, 0x7ff0000000000000L    # Double.POSITIVE_INFINITY

    const-wide/16 v9, 0x0

    move-object v2, p1

    .line 3
    invoke-direct/range {v1 .. v12}, Lcom/google/android/gms/cast/MediaQueueItem;-><init>(Lcom/google/android/gms/cast/MediaInfo;IZDDD[JLjava/lang/String;)V

    if-eqz v2, :cond_0

    .line 4
    iput-object v1, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    return-void

    .line 5
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "media cannot be null."

    .line 6
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(Lorg/json/JSONObject;)V
    .locals 1

    const/16 v0, 0x9

    iput v0, p0, Lׅ/ul0;->B:I

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/google/android/gms/cast/MediaQueueItem;

    invoke-direct {v0, p1}, Lcom/google/android/gms/cast/MediaQueueItem;-><init>(Lorg/json/JSONObject;)V

    iput-object v0, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    return-void
.end method

.method public static Н(Ljava/lang/String;[Ljava/lang/String;)V
    .locals 7

    .line 1
    const/16 v0, 0x2f

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, -0x1

    .line 9
    if-eq v0, v2, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    sub-int/2addr v3, v1

    .line 16
    if-ge v0, v3, :cond_0

    .line 17
    .line 18
    add-int/2addr v0, v1

    .line 19
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    :cond_0
    const-string v0, " - "

    .line 24
    .line 25
    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    const/16 v3, 0x2e

    .line 30
    .line 31
    invoke-virtual {p0, v3}, Ljava/lang/String;->lastIndexOf(I)I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-ne v3, v2, :cond_1

    .line 36
    .line 37
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    :cond_1
    const-string v4, "_"

    .line 42
    .line 43
    if-gtz v0, :cond_3

    .line 44
    .line 45
    const-string v0, " "

    .line 46
    .line 47
    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-gtz v0, :cond_2

    .line 52
    .line 53
    const-string v0, "-"

    .line 54
    .line 55
    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-gtz v0, :cond_2

    .line 60
    .line 61
    invoke-virtual {p0, v4}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-nez v0, :cond_2

    .line 66
    .line 67
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 68
    .line 69
    .line 70
    move-result v5

    .line 71
    const/4 v6, 0x2

    .line 72
    if-le v5, v6, :cond_2

    .line 73
    .line 74
    add-int/lit8 v0, v0, 0x1

    .line 75
    .line 76
    invoke-virtual {p0, v4, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;I)I

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    :cond_2
    const/4 v5, 0x1

    .line 81
    goto :goto_0

    .line 82
    :cond_3
    const/4 v5, 0x3

    .line 83
    :goto_0
    const/4 v6, 0x0

    .line 84
    if-eq v0, v2, :cond_4

    .line 85
    .line 86
    invoke-virtual {p0, v6, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    add-int/2addr v0, v5

    .line 91
    invoke-virtual {p0, v0, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    goto :goto_1

    .line 96
    :cond_4
    invoke-virtual {p0, v6, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    const-string v2, ""

    .line 101
    .line 102
    :goto_1
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    if-le v0, v1, :cond_5

    .line 107
    .line 108
    invoke-virtual {v2, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-eqz v0, :cond_5

    .line 113
    .line 114
    invoke-virtual {v2, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    :cond_5
    aput-object p0, p1, v6

    .line 119
    .line 120
    aput-object v2, p1, v1

    .line 121
    .line 122
    return-void
.end method

.method public static Р(Landroid/content/Context;)Ljava/io/File;
    .locals 2

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-static {p0}, Lׅ/ww0;->р(Landroid/content/Context;)Ljava/io/File;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v1, "milk_presets/"

    .line 8
    .line 9
    invoke-direct {v0, p0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    .line 13
    .line 14
    .line 15
    return-object v0
.end method


# virtual methods
.method public A()Lׅ/vj1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/ha1;

    .line 4
    .line 5
    return-object v0
.end method

.method public B(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, [I

    .line 4
    .line 5
    aget p1, v0, p1

    .line 6
    .line 7
    return p1
.end method

.method public C(Ljava/lang/String;ZLjava/util/ArrayList;)V
    .locals 10

    .line 1
    const-string v0, "ms"

    .line 2
    .line 3
    const-string v1, "scan in="

    .line 4
    .line 5
    new-instance v2, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v3, "Milk presets scan requested: "

    .line 8
    .line 9
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const-string v2, "MilkPresetScanner"

    .line 20
    .line 21
    invoke-static {v2, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 22
    .line 23
    .line 24
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 25
    .line 26
    .line 27
    move-result-wide v3

    .line 28
    iget-object p1, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast p1, Lcom/maxmpz/milk/scanner/MilkScanService;

    .line 31
    .line 32
    invoke-static {p1}, Lׅ/ul0;->Р(Landroid/content/Context;)Ljava/io/File;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    invoke-virtual {v5}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    new-instance v6, Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 43
    .line 44
    .line 45
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 46
    .line 47
    .line 48
    move-result-object v7

    .line 49
    const/16 v8, 0x80

    .line 50
    .line 51
    invoke-virtual {v7, v8}, Landroid/content/pm/PackageManager;->getInstalledApplications(I)Ljava/util/List;

    .line 52
    .line 53
    .line 54
    move-result-object v8

    .line 55
    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 56
    .line 57
    .line 58
    move-result-object v8

    .line 59
    :cond_0
    :goto_0
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 60
    .line 61
    .line 62
    move-result v9

    .line 63
    if-eqz v9, :cond_1

    .line 64
    .line 65
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v9

    .line 69
    check-cast v9, Landroid/content/pm/ApplicationInfo;

    .line 70
    .line 71
    invoke-static {v7, v9}, Lׅ/tt0;->C(Landroid/content/pm/PackageManager;Landroid/content/pm/ApplicationInfo;)Lׅ/yt0;

    .line 72
    .line 73
    .line 74
    move-result-object v9

    .line 75
    if-eqz v9, :cond_0

    .line 76
    .line 77
    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :catchall_0
    move-exception v7

    .line 82
    const-string v8, "MilkPresetDiscovery"

    .line 83
    .line 84
    const-string v9, "Failed to scan presets from apks"

    .line 85
    .line 86
    invoke-static {v8, v9, v7}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 87
    .line 88
    .line 89
    :cond_1
    new-instance v7, Ljava/util/HashSet;

    .line 90
    .line 91
    invoke-direct {v7}, Ljava/util/HashSet;-><init>()V

    .line 92
    .line 93
    .line 94
    if-eqz p3, :cond_2

    .line 95
    .line 96
    invoke-virtual {v7, p3}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    .line 97
    .line 98
    .line 99
    :cond_2
    :try_start_1
    invoke-virtual {p0}, Lׅ/ul0;->H()Landroid/database/sqlite/SQLiteDatabase;

    .line 100
    .line 101
    .line 102
    move-result-object p3

    .line 103
    if-eqz p3, :cond_3

    .line 104
    .line 105
    invoke-virtual {p3}, Landroid/database/sqlite/SQLiteDatabase;->isOpen()Z

    .line 106
    .line 107
    .line 108
    move-result v8

    .line 109
    if-eqz v8, :cond_3

    .line 110
    .line 111
    new-instance v8, Lׅ/zt0;

    .line 112
    .line 113
    invoke-direct {v8, p1, p3}, Lׅ/zt0;-><init>(Lcom/maxmpz/milk/scanner/MilkScanService;Landroid/database/sqlite/SQLiteDatabase;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 114
    .line 115
    .line 116
    :try_start_2
    invoke-virtual {v8, v5, v6, v7, p2}, Lׅ/zt0;->B(Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/HashSet;Z)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 117
    .line 118
    .line 119
    :try_start_3
    invoke-virtual {v8}, Lׅ/zt0;->A()V

    .line 120
    .line 121
    .line 122
    sget-object p1, Lׅ/cu0;->x:Lׅ/cu0;

    .line 123
    .line 124
    const-wide/16 p1, 0x0

    .line 125
    .line 126
    invoke-static {p3, p1, p2}, Lׅ/bh1;->A(Landroid/database/sqlite/SQLiteDatabase;J)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 127
    .line 128
    .line 129
    new-instance p1, Ljava/lang/StringBuilder;

    .line 130
    .line 131
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 135
    .line 136
    .line 137
    move-result-wide p2

    .line 138
    sub-long/2addr p2, v3

    .line 139
    invoke-virtual {p1, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    invoke-static {v2, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 150
    .line 151
    .line 152
    return-void

    .line 153
    :catchall_1
    move-exception p1

    .line 154
    goto :goto_4

    .line 155
    :catch_0
    move-exception p1

    .line 156
    goto :goto_2

    .line 157
    :catchall_2
    move-exception p1

    .line 158
    :try_start_4
    invoke-virtual {v8}, Lׅ/zt0;->A()V

    .line 159
    .line 160
    .line 161
    throw p1

    .line 162
    :cond_3
    const-string p1, "db is closed, skipping scan"

    .line 163
    .line 164
    invoke-static {v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 165
    .line 166
    .line 167
    new-instance p1, Ljava/lang/StringBuilder;

    .line 168
    .line 169
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    :goto_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 173
    .line 174
    .line 175
    move-result-wide p2

    .line 176
    sub-long/2addr p2, v3

    .line 177
    invoke-virtual {p1, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    invoke-static {v2, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 188
    .line 189
    .line 190
    goto :goto_3

    .line 191
    :goto_2
    :try_start_5
    const-string p2, "failed to scan"

    .line 192
    .line 193
    invoke-static {v2, p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 194
    .line 195
    .line 196
    new-instance p1, Ljava/lang/StringBuilder;

    .line 197
    .line 198
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    goto :goto_1

    .line 202
    :goto_3
    return-void

    .line 203
    :goto_4
    new-instance p2, Ljava/lang/StringBuilder;

    .line 204
    .line 205
    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 209
    .line 210
    .line 211
    move-result-wide v5

    .line 212
    sub-long/2addr v5, v3

    .line 213
    invoke-virtual {p2, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 217
    .line 218
    .line 219
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object p2

    .line 223
    invoke-static {v2, p2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 224
    .line 225
    .line 226
    throw p1
.end method

.method public G(IZZ)V
    .locals 2

    .line 1
    iget p1, p0, Lׅ/ul0;->B:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Lcom/maxmpz/widget/base/SceneFastLayout;

    .line 9
    .line 10
    if-nez p2, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    check-cast p2, Landroid/view/ViewGroup;

    .line 17
    .line 18
    invoke-virtual {p2, p1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void

    .line 22
    :pswitch_0
    iget-object p1, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p1, Lׅ/o51;

    .line 25
    .line 26
    iget p3, p1, Lׅ/o51;->B:I

    .line 27
    .line 28
    const/4 v0, 0x1

    .line 29
    if-eq p3, v0, :cond_1

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    iget-object p3, p1, Lׅ/o51;->H:Landroid/view/View;

    .line 33
    .line 34
    const/4 v0, 0x2

    .line 35
    iput v0, p1, Lׅ/o51;->B:I

    .line 36
    .line 37
    instance-of v1, p3, Lׅ/i51;

    .line 38
    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    move-object v1, p3

    .line 42
    check-cast v1, Lׅ/i51;

    .line 43
    .line 44
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    :cond_2
    iget-object v1, p1, Lׅ/o51;->p:Lׅ/xd;

    .line 48
    .line 49
    if-eqz v1, :cond_3

    .line 50
    .line 51
    if-nez p2, :cond_3

    .line 52
    .line 53
    if-eqz p3, :cond_3

    .line 54
    .line 55
    iget-object p1, p1, Lׅ/o51;->р:Ljava/lang/Object;

    .line 56
    .line 57
    iget p2, v1, Lׅ/xd;->B:I

    .line 58
    .line 59
    packed-switch p2, :pswitch_data_1

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :pswitch_1
    iget-object p2, v1, Lׅ/xd;->A:Landroid/view/ViewGroup;

    .line 64
    .line 65
    check-cast p2, Lcom/maxmpz/widget/base/В;

    .line 66
    .line 67
    const/4 v1, 0x0

    .line 68
    iput-boolean v1, p2, Lcom/maxmpz/widget/base/В;->b0:Z

    .line 69
    .line 70
    check-cast p1, Lׅ/yd;

    .line 71
    .line 72
    invoke-virtual {p2}, Lcom/maxmpz/widget/base/В;->E1()V

    .line 73
    .line 74
    .line 75
    :cond_3
    :goto_0
    if-eqz p3, :cond_5

    .line 76
    .line 77
    instance-of p1, p3, Landroid/view/ViewGroup;

    .line 78
    .line 79
    if-eqz p1, :cond_4

    .line 80
    .line 81
    move-object p1, p3

    .line 82
    check-cast p1, Landroid/view/ViewGroup;

    .line 83
    .line 84
    const/high16 p2, 0x40000

    .line 85
    .line 86
    invoke-virtual {p1, p2}, Landroid/view/ViewGroup;->setDescendantFocusability(I)V

    .line 87
    .line 88
    .line 89
    :cond_4
    invoke-virtual {p3, v0}, Landroid/view/View;->focusSearch(I)Landroid/view/View;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    if-eqz p1, :cond_5

    .line 94
    .line 95
    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    .line 96
    .line 97
    .line 98
    :cond_5
    :goto_1
    return-void

    .line 99
    :pswitch_data_0
    .packed-switch 0x12
        :pswitch_0
    .end packed-switch

    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_1
    .end packed-switch
.end method

.method public H()Landroid/database/sqlite/SQLiteDatabase;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/maxmpz/milk/scanner/MilkScanService;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {}, Lׅ/es2;->A()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Landroid/content/ContentResolver;->acquireContentProviderClient(Ljava/lang/String;)Landroid/content/ContentProviderClient;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const/4 v1, 0x0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/content/ContentProviderClient;->getLocalContentProvider()Landroid/content/ContentProvider;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    if-eqz v2, :cond_0

    .line 29
    .line 30
    check-cast v2, Lׅ/ut0;

    .line 31
    .line 32
    invoke-interface {v2}, Lׅ/ut0;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    :cond_0
    invoke-virtual {v0}, Landroid/content/ContentProviderClient;->release()Z

    .line 37
    .line 38
    .line 39
    :cond_1
    return-object v1
.end method

.method public K(Lׅ/dv0;)V
    .locals 6

    .line 1
    iget-object v0, p1, Lׅ/dv0;->x:Lׅ/bv0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/bv0;->K:[I

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    iget-object v1, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v1, Lcom/maxmpz/audioplayer/list/ListWidget;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    iput-boolean v2, v1, Lׅ/vl0;->Q:Z

    .line 15
    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    array-length v3, v0

    .line 19
    const/4 v4, 0x1

    .line 20
    if-le v3, v4, :cond_2

    .line 21
    .line 22
    array-length v3, v0

    .line 23
    :goto_1
    if-ge v2, v3, :cond_2

    .line 24
    .line 25
    aget v5, v0, v2

    .line 26
    .line 27
    if-eq v2, v5, :cond_1

    .line 28
    .line 29
    iget-object v2, v1, Lcom/maxmpz/audioplayer/list/ListWidget;->z0:Lׅ/n21;

    .line 30
    .line 31
    iget-object v3, v2, Lׅ/n21;->о:Lׅ/sd;

    .line 32
    .line 33
    instance-of v5, v3, Lׅ/x11;

    .line 34
    .line 35
    if-eqz v5, :cond_2

    .line 36
    .line 37
    iget-object v2, v2, Lׅ/n21;->O:Lׅ/sd;

    .line 38
    .line 39
    if-nez v2, :cond_2

    .line 40
    .line 41
    check-cast v3, Lׅ/x11;

    .line 42
    .line 43
    invoke-interface {v3, v0}, Lׅ/x11;->х([I)Z

    .line 44
    .line 45
    .line 46
    iput-boolean v4, v1, Lׅ/vl0;->R:Z

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    invoke-virtual {p1}, Lׅ/dv0;->у()V

    .line 53
    .line 54
    .line 55
    :goto_2
    const/16 p1, 0x29

    .line 56
    .line 57
    invoke-virtual {v1, p1}, Lcom/maxmpz/widget/list/PowerList;->f0(I)V

    .line 58
    .line 59
    .line 60
    iget-object p1, v1, Lcom/maxmpz/widget/list/PowerList;->Р:Lׅ/cr;

    .line 61
    .line 62
    invoke-virtual {p1}, Lׅ/cr;->A()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1}, Lcom/maxmpz/widget/list/PowerList;->f()V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public O(Ljava/lang/String;Landroid/graphics/Bitmap;)V
    .locals 2

    .line 1
    sget-object v0, Landroid/support/v4/media/MediaMetadataCompat;->X:Lׅ/h9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/wu1;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/Integer;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x2

    .line 20
    if-ne v0, v1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 24
    .line 25
    const-string v0, "The "

    .line 26
    .line 27
    const-string v1, " key cannot be used to put a Bitmap"

    .line 28
    .line 29
    invoke-static {v0, p1, v1}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p2

    .line 37
    :cond_1
    :goto_0
    iget-object v0, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v0, Landroid/os/Bundle;

    .line 40
    .line 41
    invoke-virtual {v0, p1, p2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public synthetic P(Lcom/maxmpz/widget/list/PowerList;Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public X()Lcom/google/android/gms/cast/MediaQueueItem;
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/google/android/gms/cast/MediaQueueItem;

    .line 4
    .line 5
    iget-object v1, v0, Lcom/google/android/gms/cast/MediaQueueItem;->B:Lcom/google/android/gms/cast/MediaInfo;

    .line 6
    .line 7
    if-eqz v1, :cond_4

    .line 8
    .line 9
    iget-wide v1, v0, Lcom/google/android/gms/cast/MediaQueueItem;->x:D

    .line 10
    .line 11
    invoke-static {v1, v2}, Ljava/lang/Double;->isNaN(D)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const-wide/16 v2, 0x0

    .line 16
    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    iget-wide v4, v0, Lcom/google/android/gms/cast/MediaQueueItem;->x:D

    .line 20
    .line 21
    cmpg-double v1, v4, v2

    .line 22
    .line 23
    if-ltz v1, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 27
    .line 28
    const-string v1, "startTime cannot be negative or NaN."

    .line 29
    .line 30
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw v0

    .line 34
    :cond_1
    :goto_0
    iget-wide v4, v0, Lcom/google/android/gms/cast/MediaQueueItem;->y:D

    .line 35
    .line 36
    invoke-static {v4, v5}, Ljava/lang/Double;->isNaN(D)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-nez v1, :cond_3

    .line 41
    .line 42
    iget-wide v4, v0, Lcom/google/android/gms/cast/MediaQueueItem;->K:D

    .line 43
    .line 44
    invoke-static {v4, v5}, Ljava/lang/Double;->isNaN(D)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-nez v1, :cond_2

    .line 49
    .line 50
    iget-wide v4, v0, Lcom/google/android/gms/cast/MediaQueueItem;->K:D

    .line 51
    .line 52
    cmpg-double v1, v4, v2

    .line 53
    .line 54
    if-ltz v1, :cond_2

    .line 55
    .line 56
    return-object v0

    .line 57
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 58
    .line 59
    const-string v1, "preloadTime cannot be negative or Nan."

    .line 60
    .line 61
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw v0

    .line 65
    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 66
    .line 67
    const-string v1, "playbackDuration cannot be NaN."

    .line 68
    .line 69
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    throw v0

    .line 73
    :cond_4
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 74
    .line 75
    const-string v1, "media cannot be null."

    .line 76
    .line 77
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    throw v0
.end method

.method public a(Lׅ/ie1;Ljava/lang/Object;)Lׅ/ii1;
    .locals 6

    .line 1
    check-cast p2, Lׅ/ii1;

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lׅ/n21;

    .line 6
    .line 7
    iget-object v0, v0, Lׅ/n21;->x:Lׅ/bf1;

    .line 8
    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    return-object p1

    .line 13
    :cond_0
    iget-object p2, p2, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 14
    .line 15
    instance-of v1, p1, Lׅ/mh1;

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    new-instance p1, Lׅ/ii1;

    .line 20
    .line 21
    iget-object p2, v0, Lׅ/bf1;->A:Landroid/net/Uri;

    .line 22
    .line 23
    invoke-direct {p1, v0, p2}, Lׅ/ii1;-><init>(Lׅ/rg1;Landroid/net/Uri;)V

    .line 24
    .line 25
    .line 26
    return-object p1

    .line 27
    :cond_1
    instance-of v1, p1, Lׅ/te1;

    .line 28
    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    sget-object v1, Lׅ/a20;->h:Lׅ/di0;

    .line 32
    .line 33
    iget-wide v1, v1, Lׅ/gn0;->B:J

    .line 34
    .line 35
    invoke-virtual {v0}, Lׅ/bf1;->getFoldersHier()Lׅ/se1;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const-wide/16 v3, 0x0

    .line 40
    .line 41
    cmp-long v5, v1, v3

    .line 42
    .line 43
    if-eqz v5, :cond_2

    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    const/4 v3, 0x1

    .line 49
    invoke-static {v3, p2}, Lׅ/yy1;->К(ILandroid/net/Uri;)J

    .line 50
    .line 51
    .line 52
    move-result-wide v3

    .line 53
    cmp-long v5, v3, v1

    .line 54
    .line 55
    if-nez v5, :cond_2

    .line 56
    .line 57
    new-instance p1, Lׅ/ii1;

    .line 58
    .line 59
    invoke-virtual {v0}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-direct {p1, v0, p2}, Lׅ/ii1;-><init>(Lׅ/rg1;Landroid/net/Uri;)V

    .line 64
    .line 65
    .line 66
    return-object p1

    .line 67
    :cond_2
    invoke-static {p2}, Lׅ/yy1;->K(Landroid/net/Uri;)Landroid/net/Uri;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    new-instance v0, Lׅ/ii1;

    .line 72
    .line 73
    invoke-direct {v0, p1, p2}, Lׅ/ii1;-><init>(Lׅ/rg1;Landroid/net/Uri;)V

    .line 74
    .line 75
    .line 76
    return-object v0
.end method

.method public c(ILandroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-static {}, Landroid/os/Message;->obtain()Landroid/os/Message;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput p1, v0, Landroid/os/Message;->what:I

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    iput p1, v0, Landroid/os/Message;->arg1:I

    .line 9
    .line 10
    invoke-virtual {v0, p2}, Landroid/os/Message;->setData(Landroid/os/Bundle;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p1, Landroid/os/Messenger;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/os/Messenger;->send(Landroid/os/Message;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public endDirectory(Ljava/lang/String;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public fileFound(Ljava/lang/String;IIIJJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lׅ/ul0;->О(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    return p1
.end method

.method public g0(Lcom/maxmpz/widget/list/PowerList;Z)V
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/wn1;

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/wn1;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 6
    .line 7
    const/16 v2, 0x20

    .line 8
    .line 9
    invoke-virtual {p1, v2}, Lcom/maxmpz/widget/list/PowerList;->f0(I)V

    .line 10
    .line 11
    .line 12
    if-nez p2, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object p2, v0, Lׅ/wn1;->у:[Lׅ/s51;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    const/4 v3, 0x0

    .line 19
    if-eqz p2, :cond_3

    .line 20
    .line 21
    iget-object v4, v1, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 22
    .line 23
    invoke-virtual {v4}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    instance-of v5, v4, Lׅ/si0;

    .line 28
    .line 29
    if-eqz v5, :cond_2

    .line 30
    .line 31
    check-cast v4, Lׅ/si0;

    .line 32
    .line 33
    array-length v5, p2

    .line 34
    const/4 v6, 0x0

    .line 35
    :goto_0
    if-ge v6, v5, :cond_2

    .line 36
    .line 37
    aget-object v7, p2, v6

    .line 38
    .line 39
    if-eqz v7, :cond_1

    .line 40
    .line 41
    move-object v8, v4

    .line 42
    check-cast v8, Lׅ/k0;

    .line 43
    .line 44
    iget-object v8, v8, Lׅ/k0;->a:Lׅ/bx;

    .line 45
    .line 46
    const/4 v9, 0x1

    .line 47
    invoke-virtual {v8, v7, v9}, Lׅ/bx;->X(Ljava/lang/Object;Z)Z

    .line 48
    .line 49
    .line 50
    invoke-virtual {v7}, Lׅ/s51;->Х()V

    .line 51
    .line 52
    .line 53
    :cond_1
    add-int/lit8 v6, v6, 0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    iput-object v2, v0, Lׅ/wn1;->у:[Lׅ/s51;

    .line 57
    .line 58
    :cond_3
    iget p2, v0, Lׅ/wn1;->Х:I

    .line 59
    .line 60
    const/4 v4, 0x2

    .line 61
    const/4 v5, 0x3

    .line 62
    if-ne p2, v4, :cond_4

    .line 63
    .line 64
    iput v5, v0, Lׅ/wn1;->Х:I

    .line 65
    .line 66
    invoke-virtual {v0}, Lׅ/wn1;->А()V

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_4
    iput v5, v0, Lׅ/wn1;->Х:I

    .line 71
    .line 72
    :goto_1
    iget-object p1, p1, Lcom/maxmpz/widget/list/PowerList;->Р:Lׅ/cr;

    .line 73
    .line 74
    invoke-virtual {p1}, Lׅ/cr;->A()V

    .line 75
    .line 76
    .line 77
    iput-object v2, v0, Lׅ/wn1;->X:[I

    .line 78
    .line 79
    iput v3, v0, Lׅ/wn1;->B:I

    .line 80
    .line 81
    const/4 p1, -0x1

    .line 82
    iput p1, v0, Lׅ/wn1;->y:I

    .line 83
    .line 84
    iput v3, v0, Lׅ/wn1;->A:I

    .line 85
    .line 86
    iget-boolean p1, v0, Lׅ/wn1;->х:Z

    .line 87
    .line 88
    invoke-virtual {v1, p1}, Lcom/maxmpz/widget/list/PowerList;->q(Z)V

    .line 89
    .line 90
    .line 91
    return-void
.end method

.method public o(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    sget-object v0, Landroid/support/v4/media/MediaMetadataCompat;->X:Lׅ/h9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/wu1;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/Integer;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x1

    .line 20
    if-ne v0, v1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 24
    .line 25
    const-string v0, "The "

    .line 26
    .line 27
    const-string v1, " key cannot be used to put a String"

    .line 28
    .line 29
    invoke-static {v0, p1, v1}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p2

    .line 37
    :cond_1
    :goto_0
    iget-object v0, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v0, Landroid/os/Bundle;

    .line 40
    .line 41
    invoke-virtual {v0, p1, p2}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public p(Ljava/lang/String;Ljava/util/List;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "data_media_item_id"

    .line 7
    .line 8
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "data_options"

    .line 12
    .line 13
    invoke-virtual {v0, p1, p3}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 14
    .line 15
    .line 16
    const-string p1, "data_notify_children_changed_options"

    .line 17
    .line 18
    const/4 p3, 0x0

    .line 19
    invoke-virtual {v0, p1, p3}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 20
    .line 21
    .line 22
    if-eqz p2, :cond_1

    .line 23
    .line 24
    instance-of p1, p2, Ljava/util/ArrayList;

    .line 25
    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    check-cast p2, Ljava/util/ArrayList;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    new-instance p1, Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-direct {p1, p2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 34
    .line 35
    .line 36
    move-object p2, p1

    .line 37
    :goto_0
    const-string p1, "data_media_item_list"

    .line 38
    .line 39
    invoke-virtual {v0, p1, p2}, Landroid/os/Bundle;->putParcelableArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 40
    .line 41
    .line 42
    :cond_1
    const/4 p1, 0x3

    .line 43
    invoke-virtual {p0, p1, v0}, Lׅ/ul0;->c(ILandroid/os/Bundle;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public startDirectory(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lׅ/ul0;->О(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    iget v0, p0, Lׅ/ul0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0

    .line 11
    :pswitch_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    const-string v1, "ProviderMetadata{ componentName="

    .line 14
    .line 15
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v1, Landroid/content/ComponentName;

    .line 21
    .line 22
    invoke-virtual {v1}, Landroid/content/ComponentName;->flattenToShortString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v1, " }"

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    return-object v0

    .line 39
    :pswitch_data_0
    .packed-switch 0xa
        :pswitch_0
    .end packed-switch
.end method

.method public synthetic x(Lcom/maxmpz/widget/list/PowerList;Lׅ/aj0;Lׅ/aj0;ZZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public y()V
    .locals 2

    .line 1
    const-string v0, "DIAGNOSTIC_PROFILE_IS_COMPRESSED"

    .line 2
    .line 3
    const-string v1, "ProfileInstaller"

    .line 4
    .line 5
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public А()Lׅ/da1;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    move-object v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v2, Lׅ/ha1;

    .line 6
    .line 7
    iget-object v2, v2, Lׅ/ha1;->K:Lׅ/ca1;

    .line 8
    .line 9
    iget-boolean v2, v2, Lׅ/ca1;->c:Z

    .line 10
    .line 11
    if-nez v2, :cond_6

    .line 12
    .line 13
    :try_start_0
    iget-object v2, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v2, Lׅ/ha1;

    .line 16
    .line 17
    invoke-virtual {v2}, Lׅ/ha1;->B()Lׅ/uj1;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-interface {v2}, Lׅ/uj1;->A()Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-nez v3, :cond_3

    .line 26
    .line 27
    invoke-interface {v2}, Lׅ/uj1;->Х()Lׅ/tj1;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    iget-object v4, v3, Lׅ/tj1;->B:Lׅ/uj1;

    .line 32
    .line 33
    if-nez v4, :cond_0

    .line 34
    .line 35
    iget-object v4, v3, Lׅ/tj1;->А:Ljava/lang/Throwable;

    .line 36
    .line 37
    if-nez v4, :cond_0

    .line 38
    .line 39
    const/4 v4, 0x1

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    const/4 v4, 0x0

    .line 42
    :goto_1
    if-eqz v4, :cond_1

    .line 43
    .line 44
    invoke-interface {v2}, Lׅ/uj1;->B()Lׅ/tj1;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    goto :goto_2

    .line 49
    :catch_0
    move-exception v2

    .line 50
    goto :goto_3

    .line 51
    :cond_1
    :goto_2
    iget-object v4, v3, Lׅ/tj1;->B:Lׅ/uj1;

    .line 52
    .line 53
    iget-object v3, v3, Lׅ/tj1;->А:Ljava/lang/Throwable;

    .line 54
    .line 55
    if-nez v3, :cond_2

    .line 56
    .line 57
    if-eqz v4, :cond_3

    .line 58
    .line 59
    iget-object v2, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v2, Lׅ/ha1;

    .line 62
    .line 63
    iget-object v2, v2, Lׅ/ha1;->р:Lkotlin/collections/ArrayDeque;

    .line 64
    .line 65
    invoke-virtual {v2, v4}, Lkotlin/collections/ArrayDeque;->addFirst(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    throw v3

    .line 70
    :cond_3
    invoke-interface {v2}, Lׅ/uj1;->А()Lׅ/da1;

    .line 71
    .line 72
    .line 73
    move-result-object v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 74
    return-object v0

    .line 75
    :goto_3
    if-nez v1, :cond_4

    .line 76
    .line 77
    move-object v1, v2

    .line 78
    goto :goto_4

    .line 79
    :cond_4
    invoke-static {v1, v2}, Lkotlin/LazyKt;->В(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 80
    .line 81
    .line 82
    :goto_4
    iget-object v2, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v2, Lׅ/ha1;

    .line 85
    .line 86
    invoke-virtual {v2, v0}, Lׅ/ha1;->В(Lׅ/da1;)Z

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    if-eqz v2, :cond_5

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_5
    throw v1

    .line 94
    :cond_6
    new-instance v0, Ljava/io/IOException;

    .line 95
    .line 96
    const-string v1, "Canceled"

    .line 97
    .line 98
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    throw v0
.end method

.method public В(Landroid/view/View;)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/google/android/material/behavior/SwipeDismissBehavior;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/google/android/material/behavior/SwipeDismissBehavior;->p(Landroid/view/View;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_5

    .line 11
    .line 12
    sget-object v1, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/view/View;->getLayoutDirection()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    const/4 v3, 0x1

    .line 19
    if-ne v1, v3, :cond_0

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    :cond_0
    iget v1, v0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->A:I

    .line 23
    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    if-nez v2, :cond_2

    .line 27
    .line 28
    :cond_1
    if-ne v1, v3, :cond_3

    .line 29
    .line 30
    if-nez v2, :cond_3

    .line 31
    .line 32
    :cond_2
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    neg-int v1, v1

    .line 37
    goto :goto_0

    .line 38
    :cond_3
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    :goto_0
    invoke-static {p1, v1}, Lׅ/j72;->K(Landroid/view/View;I)V

    .line 43
    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    invoke-virtual {p1, v1}, Landroid/view/View;->setAlpha(F)V

    .line 47
    .line 48
    .line 49
    iget-object v0, v0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->B:Lׅ/gf;

    .line 50
    .line 51
    if-eqz v0, :cond_4

    .line 52
    .line 53
    invoke-virtual {v0, p1}, Lׅ/gf;->В(Landroid/view/View;)V

    .line 54
    .line 55
    .line 56
    :cond_4
    return v3

    .line 57
    :cond_5
    return v2
.end method

.method public К(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Z)V
    .locals 3

    .line 1
    new-instance v0, Lׅ/zt0;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Lcom/maxmpz/milk/scanner/MilkScanService;

    .line 6
    .line 7
    invoke-direct {v0, v1, p1}, Lׅ/zt0;-><init>(Lcom/maxmpz/milk/scanner/MilkScanService;Landroid/database/sqlite/SQLiteDatabase;)V

    .line 8
    .line 9
    .line 10
    if-eqz p3, :cond_1

    .line 11
    .line 12
    :try_start_0
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    const-string p1, "MilkPresetScanner"

    .line 19
    .line 20
    const-string p3, "eraseContainer bad container="

    .line 21
    .line 22
    invoke-virtual {p3, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const-wide/16 v1, 0x0

    .line 31
    .line 32
    invoke-virtual {v0, p2, v1, v2}, Lׅ/zt0;->В(Ljava/lang/String;J)I

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    invoke-virtual {v0, p2}, Lׅ/zt0;->X(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    .line 38
    .line 39
    :goto_0
    invoke-virtual {v0}, Lׅ/zt0;->A()V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :catchall_0
    move-exception p1

    .line 44
    invoke-virtual {v0}, Lׅ/zt0;->A()V

    .line 45
    .line 46
    .line 47
    throw p1
.end method

.method public О(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string v0, "scanStorageDir processPath IGNORE bad path="

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string v0, "RestStorages"

    .line 14
    .line 15
    invoke-static {v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-static {p1}, Lׅ/vp0;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    const-string v0, "/emulated/"

    .line 30
    .line 31
    invoke-static {p1, v0}, Lkotlin/text/StringsKt;->К(Ljava/lang/String;Ljava/lang/String;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_2

    .line 36
    .line 37
    const-string v0, "/container/"

    .line 38
    .line 39
    invoke-static {p1, v0}, Lkotlin/text/StringsKt;->К(Ljava/lang/String;Ljava/lang/String;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_2

    .line 44
    .line 45
    const-string v0, "/sdcard0/"

    .line 46
    .line 47
    invoke-static {p1, v0}, Lkotlin/text/StringsKt;->К(Ljava/lang/String;Ljava/lang/String;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-nez v0, :cond_2

    .line 52
    .line 53
    const-string v0, "/self/"

    .line 54
    .line 55
    invoke-static {p1, v0}, Lkotlin/text/StringsKt;->К(Ljava/lang/String;Ljava/lang/String;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    iget-object v0, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v0, Ljava/util/TreeSet;

    .line 65
    .line 66
    invoke-virtual {v0, p1}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    :cond_2
    :goto_0
    return-void
.end method

.method public С(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 7

    .line 1
    const-string v0, "ms"

    .line 2
    .line 3
    const-string v1, "scan in="

    .line 4
    .line 5
    new-instance v2, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v3, "Milk presets scan requested: "

    .line 8
    .line 9
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string p1, " container="

    .line 16
    .line 17
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const-string v2, "MilkPresetScanner"

    .line 28
    .line 29
    invoke-static {v2, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 30
    .line 31
    .line 32
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 33
    .line 34
    .line 35
    move-result-wide v3

    .line 36
    :try_start_0
    invoke-virtual {p0}, Lׅ/ul0;->H()Landroid/database/sqlite/SQLiteDatabase;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    if-eqz p1, :cond_0

    .line 41
    .line 42
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->isOpen()Z

    .line 43
    .line 44
    .line 45
    move-result v5

    .line 46
    if-eqz v5, :cond_0

    .line 47
    .line 48
    invoke-virtual {p0, p1, p2, p3}, Lׅ/ul0;->К(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Z)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :catchall_0
    move-exception p1

    .line 53
    goto :goto_3

    .line 54
    :catch_0
    move-exception p1

    .line 55
    goto :goto_2

    .line 56
    :cond_0
    const-string p1, "db is closed, skipping scan"

    .line 57
    .line 58
    invoke-static {v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    .line 60
    .line 61
    :goto_0
    new-instance p1, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    :goto_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 67
    .line 68
    .line 69
    move-result-wide p2

    .line 70
    sub-long/2addr p2, v3

    .line 71
    invoke-virtual {p1, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-static {v2, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :goto_2
    :try_start_1
    const-string p2, "failed to scan"

    .line 86
    .line 87
    invoke-static {v2, p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 88
    .line 89
    .line 90
    new-instance p1, Ljava/lang/StringBuilder;

    .line 91
    .line 92
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :goto_3
    new-instance p2, Ljava/lang/StringBuilder;

    .line 97
    .line 98
    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 102
    .line 103
    .line 104
    move-result-wide v5

    .line 105
    sub-long/2addr v5, v3

    .line 106
    invoke-virtual {p2, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    invoke-static {v2, p2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 117
    .line 118
    .line 119
    throw p1
.end method

.method public Х(ILׅ/s51;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/aw0;

    .line 4
    .line 5
    iget-object v1, p2, Lׅ/s51;->A:Landroid/view/View;

    .line 6
    .line 7
    instance-of v2, v1, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 8
    .line 9
    if-eqz v2, :cond_1

    .line 10
    .line 11
    move-object v2, v1

    .line 12
    check-cast v2, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 13
    .line 14
    iget-object v2, v2, Lcom/maxmpz/widget/player/list/AAItemView;->z:Lׅ/yg0;

    .line 15
    .line 16
    invoke-interface {v2}, Lׅ/yg0;->B()J

    .line 17
    .line 18
    .line 19
    move-result-wide v2

    .line 20
    const-wide/16 v4, 0x0

    .line 21
    .line 22
    cmp-long v6, v2, v4

    .line 23
    .line 24
    if-eqz v6, :cond_1

    .line 25
    .line 26
    iget-object v4, v0, Lׅ/aw0;->с:Lׅ/en0;

    .line 27
    .line 28
    if-eqz v4, :cond_1

    .line 29
    .line 30
    invoke-virtual {v4, v2, v3}, Lׅ/en0;->B(J)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    check-cast v2, Lׅ/vg0;

    .line 35
    .line 36
    if-eqz v2, :cond_1

    .line 37
    .line 38
    iget-object v3, v2, Lׅ/vg0;->B:Ljava/lang/String;

    .line 39
    .line 40
    if-nez v3, :cond_0

    .line 41
    .line 42
    iget-object v2, v2, Lׅ/vg0;->А:Ljava/lang/String;

    .line 43
    .line 44
    if-eqz v2, :cond_1

    .line 45
    .line 46
    :cond_0
    iget v2, p2, Lׅ/s51;->А:I

    .line 47
    .line 48
    invoke-virtual {v0, p2, v1, v2, p1}, Lׅ/aw0;->О(Lׅ/s51;Landroid/view/View;II)V

    .line 49
    .line 50
    .line 51
    invoke-static {v1}, Lcom/maxmpz/utils/AUtils;->о(Landroid/view/View;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    return-void
.end method

.method public о(Ljava/lang/String;J)V
    .locals 2

    .line 1
    sget-object v0, Landroid/support/v4/media/MediaMetadataCompat;->X:Lׅ/h9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/wu1;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/Integer;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 23
    .line 24
    const-string p3, "The "

    .line 25
    .line 26
    const-string v0, " key cannot be used to put a long"

    .line 27
    .line 28
    invoke-static {p3, p1, v0}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p2

    .line 36
    :cond_1
    :goto_0
    iget-object v0, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v0, Landroid/os/Bundle;

    .line 39
    .line 40
    invoke-virtual {v0, p1, p2, p3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public р(ZLׅ/pz0;)Lׅ/pz0;
    .locals 26

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    iget-object v2, v1, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 8
    .line 9
    iget-object v2, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->C:Lׅ/z01;

    .line 10
    .line 11
    iget-object v2, v2, Lׅ/z01;->о:Ljava/util/concurrent/atomic/AtomicReference;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Lׅ/xj1;

    .line 18
    .line 19
    iget v5, v2, Lׅ/xj1;->В:I

    .line 20
    .line 21
    iget-object v10, v2, Lׅ/xj1;->А:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v11, v2, Lׅ/xj1;->A:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v2, v1, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 28
    .line 29
    iget-object v2, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 30
    .line 31
    iget-object v2, v2, Lׅ/s01;->А:Lׅ/yx;

    .line 32
    .line 33
    iget-object v2, v2, Lׅ/yx;->А:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v2, Lׅ/wz0;

    .line 36
    .line 37
    iget v2, v2, Lׅ/wz0;->А:I

    .line 38
    .line 39
    const/4 v9, 0x2

    .line 40
    const/4 v12, 0x0

    .line 41
    if-nez p1, :cond_0

    .line 42
    .line 43
    if-ne v5, v9, :cond_0

    .line 44
    .line 45
    sget-object v3, Lcom/maxmpz/audioplayer/player/bt/BTReceiver;->В:Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;

    .line 46
    .line 47
    sget-object v3, Lcom/maxmpz/audioplayer/player/bt/BTReceiver;->B:Lׅ/mz0;

    .line 48
    .line 49
    if-eqz v3, :cond_0

    .line 50
    .line 51
    iget v4, v3, Lׅ/mz0;->Х:I

    .line 52
    .line 53
    iget v3, v3, Lׅ/mz0;->x:I

    .line 54
    .line 55
    move v8, v3

    .line 56
    move v7, v4

    .line 57
    goto :goto_0

    .line 58
    :cond_0
    const/4 v7, 0x0

    .line 59
    const/4 v8, 0x0

    .line 60
    :goto_0
    const-string v13, "PSOutputOptsManager"

    .line 61
    .line 62
    const-string v3, "com.maxmpz.audioplayer/output.osl"

    .line 63
    .line 64
    if-eqz p1, :cond_2

    .line 65
    .line 66
    if-nez v0, :cond_1

    .line 67
    .line 68
    move-object v4, v3

    .line 69
    goto :goto_1

    .line 70
    :cond_1
    iget-object v4, v0, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 71
    .line 72
    iget-object v4, v4, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 73
    .line 74
    iget-object v0, v0, Lׅ/pz0;->А:Ljava/lang/String;

    .line 75
    .line 76
    goto :goto_4

    .line 77
    :cond_2
    invoke-static {v10, v5, v12}, Lׅ/z10;->g(Ljava/lang/String;IZ)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    if-eqz v4, :cond_4

    .line 82
    .line 83
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-nez v0, :cond_3

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_3
    :goto_1
    const/4 v0, 0x0

    .line 91
    goto :goto_4

    .line 92
    :cond_4
    :goto_2
    invoke-static {v5}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    new-instance v4, Ljava/lang/StringBuilder;

    .line 97
    .line 98
    const-string v6, "no pref, using unassigned output deviceName="

    .line 99
    .line 100
    invoke-direct {v4, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    const-string v0, " routedEndDeviceName="

    .line 107
    .line 108
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    invoke-static {v13, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 119
    .line 120
    .line 121
    const/4 v0, 0x5

    .line 122
    if-ne v5, v0, :cond_5

    .line 123
    .line 124
    const-string v0, "com.maxmpz.audioplayer/output.cc"

    .line 125
    .line 126
    :goto_3
    move-object v4, v0

    .line 127
    goto :goto_1

    .line 128
    :cond_5
    invoke-static {v5}, Lׅ/qz0;->x(I)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    goto :goto_3

    .line 133
    :goto_4
    iget-object v6, v1, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 134
    .line 135
    move-object v15, v6

    .line 136
    check-cast v15, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 137
    .line 138
    invoke-static {v5}, Lׅ/cz0;->y(I)Z

    .line 139
    .line 140
    .line 141
    move-result v6

    .line 142
    if-eqz v6, :cond_19

    .line 143
    .line 144
    iget-object v6, v15, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->y:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 145
    .line 146
    invoke-virtual {v6, v4}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->х(Ljava/lang/String;)Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 147
    .line 148
    .line 149
    move-result-object v14

    .line 150
    if-nez v14, :cond_6

    .line 151
    .line 152
    const-string v9, "no selected output plugin found, using default"

    .line 153
    .line 154
    invoke-static {v13, v9}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 155
    .line 156
    .line 157
    goto :goto_5

    .line 158
    :cond_6
    iget v9, v14, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->flags:I

    .line 159
    .line 160
    const v17, -0x7ffffffd

    .line 161
    .line 162
    .line 163
    and-int v9, v9, v17

    .line 164
    .line 165
    if-nez v9, :cond_7

    .line 166
    .line 167
    const-string v9, "bad internal selected output plugin found, using default"

    .line 168
    .line 169
    invoke-static {v13, v9}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 170
    .line 171
    .line 172
    const/4 v14, 0x0

    .line 173
    :cond_7
    :goto_5
    if-nez v14, :cond_8

    .line 174
    .line 175
    invoke-virtual {v6, v3}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->х(Ljava/lang/String;)Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 176
    .line 177
    .line 178
    move-result-object v14

    .line 179
    if-eqz v14, :cond_9

    .line 180
    .line 181
    iget v3, v14, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->flags:I

    .line 182
    .line 183
    and-int/lit8 v3, v3, 0x3

    .line 184
    .line 185
    if-eqz v3, :cond_9

    .line 186
    .line 187
    iget-object v4, v14, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 188
    .line 189
    :cond_8
    move-object v9, v4

    .line 190
    move-object v4, v14

    .line 191
    goto :goto_6

    .line 192
    :cond_9
    new-instance v0, Ljava/lang/RuntimeException;

    .line 193
    .line 194
    new-instance v2, Ljava/lang/StringBuilder;

    .line 195
    .line 196
    const-string v3, "no/bad default output plugin="

    .line 197
    .line 198
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v2, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v2

    .line 208
    invoke-direct {v0, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    throw v0

    .line 212
    :goto_6
    invoke-static {v5}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v14

    .line 216
    const/16 v3, 0x3c

    .line 217
    .line 218
    invoke-static {v12, v12, v12, v3}, Lׅ/ww0;->A(IIII)Ljava/nio/ByteBuffer;

    .line 219
    .line 220
    .line 221
    move-result-object v3

    .line 222
    const/16 v17, 0x4

    .line 223
    .line 224
    const-wide/16 v18, 0x0

    .line 225
    .line 226
    const/4 v6, -0x1

    .line 227
    if-nez p1, :cond_e

    .line 228
    .line 229
    move v6, v5

    .line 230
    const/16 v20, -0x1

    .line 231
    .line 232
    move-object v5, v4

    .line 233
    invoke-static {v9, v14, v10}, Lׅ/z10;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lׅ/x10;

    .line 234
    .line 235
    .line 236
    move-result-object v4

    .line 237
    iget-object v0, v4, Lׅ/x10;->с:Lׅ/ci0;

    .line 238
    .line 239
    iget v0, v0, Lׅ/zf0;->А:I

    .line 240
    .line 241
    const/16 p2, 0x1

    .line 242
    .line 243
    iget-object v12, v4, Lׅ/x10;->a:Lׅ/ci0;

    .line 244
    .line 245
    iget v12, v12, Lׅ/zf0;->А:I

    .line 246
    .line 247
    move/from16 v21, v0

    .line 248
    .line 249
    iget-object v0, v4, Lׅ/x10;->b:Lׅ/ci0;

    .line 250
    .line 251
    iget v0, v0, Lׅ/zf0;->А:I

    .line 252
    .line 253
    move/from16 v22, v0

    .line 254
    .line 255
    const/4 v0, -0x1

    .line 256
    invoke-static/range {v3 .. v8}, Lׅ/qz0;->х(Ljava/nio/ByteBuffer;Lׅ/x10;Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;III)J

    .line 257
    .line 258
    .line 259
    move-result-wide v7

    .line 260
    iget-object v0, v4, Lׅ/x10;->Н:Ljava/lang/String;

    .line 261
    .line 262
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 263
    .line 264
    .line 265
    move-result v1

    .line 266
    move-object/from16 v23, v4

    .line 267
    .line 268
    const/4 v4, 0x6

    .line 269
    if-ge v1, v4, :cond_b

    .line 270
    .line 271
    move-wide/from16 v24, v7

    .line 272
    .line 273
    :cond_a
    :goto_7
    const/4 v0, 0x0

    .line 274
    goto :goto_8

    .line 275
    :cond_b
    const/16 v1, 0x1f

    .line 276
    .line 277
    move-wide/from16 v24, v7

    .line 278
    .line 279
    const/4 v7, 0x0

    .line 280
    invoke-static {v0, v1, v7, v4}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 281
    .line 282
    .line 283
    move-result v1

    .line 284
    if-lez v1, :cond_a

    .line 285
    .line 286
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 287
    .line 288
    .line 289
    move-result v4

    .line 290
    add-int/lit8 v4, v4, -0x4

    .line 291
    .line 292
    if-lt v1, v4, :cond_c

    .line 293
    .line 294
    goto :goto_7

    .line 295
    :cond_c
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 296
    .line 297
    .line 298
    move-result v4

    .line 299
    add-int/lit8 v4, v4, -0x1

    .line 300
    .line 301
    invoke-virtual {v0, v4}, Ljava/lang/String;->charAt(I)C

    .line 302
    .line 303
    .line 304
    move-result v4

    .line 305
    const/16 v7, 0x5f

    .line 306
    .line 307
    if-eq v4, v7, :cond_d

    .line 308
    .line 309
    goto :goto_7

    .line 310
    :cond_d
    const/4 v7, 0x0

    .line 311
    invoke-virtual {v0, v7, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    :goto_8
    move-object/from16 v4, v23

    .line 316
    .line 317
    move-object v1, v0

    .line 318
    const/4 v0, 0x2

    .line 319
    const/4 v7, 0x0

    .line 320
    goto :goto_a

    .line 321
    :cond_e
    move v6, v5

    .line 322
    const/16 p2, 0x1

    .line 323
    .line 324
    move-object v5, v4

    .line 325
    iget v1, v5, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    .line 326
    .line 327
    invoke-virtual {v3, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 328
    .line 329
    .line 330
    invoke-virtual {v3, v6}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 331
    .line 332
    .line 333
    invoke-virtual {v3}, Ljava/nio/Buffer;->position()I

    .line 334
    .line 335
    .line 336
    move-result v1

    .line 337
    div-int/lit8 v1, v1, 0x4

    .line 338
    .line 339
    invoke-virtual {v3}, Ljava/nio/Buffer;->limit()I

    .line 340
    .line 341
    .line 342
    move-result v4

    .line 343
    div-int/lit8 v4, v4, 0x4

    .line 344
    .line 345
    :goto_9
    if-ge v1, v4, :cond_f

    .line 346
    .line 347
    const/4 v7, 0x0

    .line 348
    invoke-virtual {v3, v7}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 349
    .line 350
    .line 351
    add-int/lit8 v1, v1, 0x1

    .line 352
    .line 353
    goto :goto_9

    .line 354
    :cond_f
    move-wide/from16 v24, v18

    .line 355
    .line 356
    const/4 v4, 0x0

    .line 357
    const/4 v12, -0x1

    .line 358
    const/16 v21, 0x0

    .line 359
    .line 360
    const/16 v22, -0x1

    .line 361
    .line 362
    const/4 v7, 0x0

    .line 363
    move-object v1, v0

    .line 364
    const/4 v0, 0x2

    .line 365
    :goto_a
    if-ne v6, v0, :cond_15

    .line 366
    .line 367
    iget-object v0, v15, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 368
    .line 369
    iget-object v0, v0, Lׅ/s01;->А:Lׅ/yx;

    .line 370
    .line 371
    if-nez v11, :cond_11

    .line 372
    .line 373
    if-nez v10, :cond_10

    .line 374
    .line 375
    const-string v8, ""

    .line 376
    .line 377
    goto :goto_b

    .line 378
    :cond_10
    move-object v8, v10

    .line 379
    goto :goto_b

    .line 380
    :cond_11
    move-object v8, v11

    .line 381
    :goto_b
    iget-object v0, v0, Lׅ/yx;->A:Ljava/lang/Object;

    .line 382
    .line 383
    check-cast v0, Lׅ/j11;

    .line 384
    .line 385
    if-eqz v4, :cond_13

    .line 386
    .line 387
    iget-object v15, v4, Lׅ/x10;->F:Lׅ/zh0;

    .line 388
    .line 389
    iget-boolean v15, v15, Lׅ/hh;->А:Z

    .line 390
    .line 391
    const/4 v7, 0x1

    .line 392
    if-ne v15, v7, :cond_12

    .line 393
    .line 394
    const/4 v15, 0x1

    .line 395
    goto :goto_d

    .line 396
    :cond_12
    :goto_c
    const/4 v15, 0x0

    .line 397
    goto :goto_d

    .line 398
    :cond_13
    const/4 v7, 0x1

    .line 399
    goto :goto_c

    .line 400
    :goto_d
    invoke-virtual {v0, v8, v2, v15}, Lׅ/j11;->A(Ljava/lang/String;IZ)I

    .line 401
    .line 402
    .line 403
    move-result v0

    .line 404
    if-eqz v4, :cond_14

    .line 405
    .line 406
    iget-object v2, v4, Lׅ/x10;->F:Lׅ/zh0;

    .line 407
    .line 408
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    .line 409
    .line 410
    if-ne v2, v7, :cond_14

    .line 411
    .line 412
    invoke-static {}, Lׅ/mr;->m()Z

    .line 413
    .line 414
    .line 415
    move-result v2

    .line 416
    if-eqz v2, :cond_14

    .line 417
    .line 418
    :goto_e
    const/4 v2, -0x1

    .line 419
    goto :goto_f

    .line 420
    :cond_14
    const/16 v17, 0x0

    .line 421
    .line 422
    goto :goto_e

    .line 423
    :goto_f
    if-ne v0, v2, :cond_16

    .line 424
    .line 425
    move/from16 v0, v22

    .line 426
    .line 427
    goto :goto_10

    .line 428
    :cond_15
    const/4 v2, -0x1

    .line 429
    const/4 v0, -0x1

    .line 430
    const/16 v17, 0x0

    .line 431
    .line 432
    :cond_16
    :goto_10
    :try_start_0
    sget-object v2, Lׅ/p20;->Р:Lׅ/mt1;

    .line 433
    .line 434
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    .line 435
    .line 436
    if-eqz v2, :cond_18

    .line 437
    .line 438
    sget-object v2, Lׅ/p20;->H:Lׅ/mt1;

    .line 439
    .line 440
    iget-boolean v2, v2, Lׅ/hh;->А:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 441
    .line 442
    if-eqz v2, :cond_18

    .line 443
    .line 444
    const-wide/16 v7, 0x90

    .line 445
    .line 446
    and-long v7, v24, v7

    .line 447
    .line 448
    cmp-long v2, v7, v18

    .line 449
    .line 450
    if-eqz v2, :cond_18

    .line 451
    .line 452
    const/4 v7, 0x1

    .line 453
    if-eq v0, v7, :cond_17

    .line 454
    .line 455
    const/4 v2, -0x3

    .line 456
    if-ne v0, v2, :cond_18

    .line 457
    .line 458
    :cond_17
    const-wide/16 v7, -0x91

    .line 459
    .line 460
    and-long v7, v24, v7

    .line 461
    .line 462
    or-int/lit8 v17, v17, 0x1

    .line 463
    .line 464
    const/16 v0, 0x38

    .line 465
    .line 466
    :try_start_1
    invoke-virtual {v3, v0, v7, v8}, Ljava/nio/ByteBuffer;->putLong(IJ)Ljava/nio/ByteBuffer;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 467
    .line 468
    .line 469
    goto :goto_13

    .line 470
    :catchall_0
    move-exception v0

    .line 471
    move-wide/from16 v24, v7

    .line 472
    .line 473
    goto :goto_12

    .line 474
    :catchall_1
    move-exception v0

    .line 475
    goto :goto_12

    .line 476
    :cond_18
    :goto_11
    move-wide/from16 v7, v24

    .line 477
    .line 478
    goto :goto_13

    .line 479
    :goto_12
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 480
    .line 481
    .line 482
    move-result-object v0

    .line 483
    new-instance v2, Ljava/lang/StringBuilder;

    .line 484
    .line 485
    const-string v4, "getOutputOptsForPipeline FAIL "

    .line 486
    .line 487
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 488
    .line 489
    .line 490
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 491
    .line 492
    .line 493
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 494
    .line 495
    .line 496
    move-result-object v0

    .line 497
    const/4 v2, 0x0

    .line 498
    invoke-static {v13, v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 499
    .line 500
    .line 501
    goto :goto_11

    .line 502
    :goto_13
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 503
    .line 504
    .line 505
    move-result-object v0

    .line 506
    invoke-static {v7, v8, v0}, Lkotlin/text/HexExtensionsKt;->toHexString(JLkotlin/text/HexFormat;)Ljava/lang/String;

    .line 507
    .line 508
    .line 509
    move-result-object v0

    .line 510
    new-instance v2, Ljava/lang/StringBuilder;

    .line 511
    .line 512
    const-string v4, "selected output="

    .line 513
    .line 514
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 515
    .line 516
    .line 517
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 518
    .line 519
    .line 520
    const-string v4, " for deviceId="

    .line 521
    .line 522
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 523
    .line 524
    .line 525
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 526
    .line 527
    .line 528
    const-string v4, " deviceName="

    .line 529
    .line 530
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 531
    .line 532
    .line 533
    invoke-virtual {v2, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 534
    .line 535
    .line 536
    const-string v4, " flags=0x"

    .line 537
    .line 538
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 539
    .line 540
    .line 541
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 542
    .line 543
    .line 544
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 545
    .line 546
    .line 547
    move-result-object v0

    .line 548
    invoke-static {v13, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 549
    .line 550
    .line 551
    move-object v2, v3

    .line 552
    new-instance v3, Lׅ/pz0;

    .line 553
    .line 554
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->array()[B

    .line 555
    .line 556
    .line 557
    move-result-object v0

    .line 558
    move-object v4, v5

    .line 559
    move v5, v6

    .line 560
    move-wide v15, v7

    .line 561
    move-object v9, v14

    .line 562
    move/from16 v13, v21

    .line 563
    .line 564
    move/from16 v8, p1

    .line 565
    .line 566
    move-object v7, v0

    .line 567
    move-object v6, v1

    .line 568
    move v14, v12

    .line 569
    move/from16 v12, v17

    .line 570
    .line 571
    invoke-direct/range {v3 .. v16}, Lׅ/pz0;-><init>(Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;ILjava/lang/String;[BZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIJ)V

    .line 572
    .line 573
    .line 574
    return-object v3

    .line 575
    :cond_19
    move v6, v5

    .line 576
    new-instance v0, Ljava/lang/RuntimeException;

    .line 577
    .line 578
    const-string v1, "bad deviceId="

    .line 579
    .line 580
    invoke-static {v6, v1}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 581
    .line 582
    .line 583
    move-result-object v1

    .line 584
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 585
    .line 586
    .line 587
    throw v0
.end method

.method public с(Ljava/lang/Object;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/service/media/MediaBrowserService$Result;

    .line 4
    .line 5
    instance-of v1, p1, Ljava/util/List;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    check-cast p1, Ljava/util/List;

    .line 11
    .line 12
    new-instance v1, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 19
    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_0

    .line 30
    .line 31
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    check-cast v3, Landroid/os/Parcel;

    .line 36
    .line 37
    invoke-virtual {v3, v2}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 38
    .line 39
    .line 40
    sget-object v4, Landroid/media/browse/MediaBrowser$MediaItem;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 41
    .line 42
    invoke-interface {v4, v3}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    check-cast v4, Landroid/media/browse/MediaBrowser$MediaItem;

    .line 47
    .line 48
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    invoke-virtual {v3}, Landroid/os/Parcel;->recycle()V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    invoke-virtual {v0, v1}, Landroid/service/media/MediaBrowserService$Result;->sendResult(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_1
    instance-of v1, p1, Landroid/os/Parcel;

    .line 60
    .line 61
    if-eqz v1, :cond_2

    .line 62
    .line 63
    check-cast p1, Landroid/os/Parcel;

    .line 64
    .line 65
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 66
    .line 67
    .line 68
    sget-object v1, Landroid/media/browse/MediaBrowser$MediaItem;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 69
    .line 70
    invoke-interface {v1, p1}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {v0, v1}, Landroid/service/media/MediaBrowserService$Result;->sendResult(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1}, Landroid/os/Parcel;->recycle()V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :cond_2
    const/4 p1, 0x0

    .line 82
    invoke-virtual {v0, p1}, Landroid/service/media/MediaBrowserService$Result;->sendResult(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method public у(ILjava/lang/Object;)V
    .locals 3

    .line 1
    packed-switch p1, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    :pswitch_0
    const-string v0, ""

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :pswitch_1
    const-string v0, "RESULT_DELETE_SKIP_FILE_SUCCESS"

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :pswitch_2
    const-string v0, "RESULT_INSTALL_SKIP_FILE_SUCCESS"

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :pswitch_3
    const-string v0, "RESULT_PARSE_EXCEPTION"

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :pswitch_4
    const-string v0, "RESULT_IO_EXCEPTION"

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :pswitch_5
    const-string v0, "RESULT_BASELINE_PROFILE_NOT_FOUND"

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :pswitch_6
    const-string v0, "RESULT_DESIRED_FORMAT_UNSUPPORTED"

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :pswitch_7
    const-string v0, "RESULT_NOT_WRITABLE"

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :pswitch_8
    const-string v0, "RESULT_UNSUPPORTED_ART_VERSION"

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :pswitch_9
    const-string v0, "RESULT_ALREADY_INSTALLED"

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :pswitch_a
    const-string v0, "RESULT_INSTALL_SUCCESS"

    .line 35
    .line 36
    :goto_0
    const/4 v1, 0x6

    .line 37
    const-string v2, "ProfileInstaller"

    .line 38
    .line 39
    if-eq p1, v1, :cond_0

    .line 40
    .line 41
    const/4 v1, 0x7

    .line 42
    if-eq p1, v1, :cond_0

    .line 43
    .line 44
    const/16 v1, 0x8

    .line 45
    .line 46
    if-eq p1, v1, :cond_0

    .line 47
    .line 48
    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_0
    check-cast p2, Ljava/lang/Throwable;

    .line 53
    .line 54
    invoke-static {v2, v0, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 55
    .line 56
    .line 57
    :goto_1
    iget-object p2, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast p2, Landroidx/profileinstaller/ProfileInstallReceiver;

    .line 60
    .line 61
    invoke-virtual {p2, p1}, Landroid/content/BroadcastReceiver;->setResultCode(I)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_0
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public х(IF)V
    .locals 2

    .line 1
    iget-object p1, p0, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lׅ/lo1;

    .line 4
    .line 5
    iget-object p1, p1, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 6
    .line 7
    const p2, 0x7f0d0034

    .line 8
    .line 9
    .line 10
    invoke-static {p1, p2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 p2, 0x0

    .line 15
    const-string v0, "com.maxmpz.audioplayer/decoder.mod"

    .line 16
    .line 17
    const v1, 0x7f0d050c

    .line 18
    .line 19
    .line 20
    invoke-interface {p1, v1, p2, p2, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
