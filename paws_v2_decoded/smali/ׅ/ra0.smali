.class public final Lׅ/ra0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/xt;
.implements Lׅ/ee1;
.implements Lׅ/u82;


# static fields
.field public static A:Landroid/content/res/Resources;

.field public static final B:Lׅ/ra0;

.field public static final H:Lׅ/ra0;

.field public static final K:Lׅ/ra0;

.field public static final P:Lׅ/ra0;

.field public static X:Landroid/content/res/Resources$Theme;

.field public static final x:Lׅ/ra0;

.field public static final y:Lׅ/ra0;

.field public static final Р:Lׅ/ra0;

.field public static final р:Lׅ/ra0;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/ra0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/ra0;->B:Lׅ/ra0;

    .line 7
    .line 8
    new-instance v0, Lׅ/ra0;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lׅ/ra0;->x:Lׅ/ra0;

    .line 14
    .line 15
    new-instance v0, Lׅ/ra0;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lׅ/ra0;->y:Lׅ/ra0;

    .line 21
    .line 22
    new-instance v0, Lׅ/ra0;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lׅ/ra0;->K:Lׅ/ra0;

    .line 28
    .line 29
    new-instance v0, Lׅ/ra0;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    sput-object v0, Lׅ/ra0;->H:Lׅ/ra0;

    .line 35
    .line 36
    new-instance v0, Lׅ/ra0;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 39
    .line 40
    .line 41
    sput-object v0, Lׅ/ra0;->Р:Lׅ/ra0;

    .line 42
    .line 43
    new-instance v0, Lׅ/ra0;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 46
    .line 47
    .line 48
    sput-object v0, Lׅ/ra0;->P:Lׅ/ra0;

    .line 49
    .line 50
    new-instance v0, Lׅ/ra0;

    .line 51
    .line 52
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 53
    .line 54
    .line 55
    sput-object v0, Lׅ/ra0;->р:Lׅ/ra0;

    .line 56
    .line 57
    return-void
.end method

.method public static K(Ljava/io/Closeable;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    :try_start_0
    invoke-interface {p0}, Ljava/io/Closeable;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    :catch_0
    :cond_0
    return-void
.end method

.method public static P(Ljava/util/List;Ljava/util/Collection;)Ljava/util/List;
    .locals 6

    .line 1
    sget-object v0, Lׅ/lw;->B:Lׅ/lw;

    .line 2
    .line 3
    const-string v1, "sortedRecords"

    .line 4
    .line 5
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "withRecords"

    .line 9
    .line 10
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-static {p1, v0}, Lkotlin/collections/CollectionsKt;->a(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_0
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_1
    invoke-static {}, Lkotlin/collections/CollectionsKt;->у()Lkotlin/collections/builders/ListBuilder;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0, p0}, Lkotlin/collections/builders/ListBuilder;->addAll(Ljava/util/Collection;)Z

    .line 36
    .line 37
    .line 38
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_3

    .line 47
    .line 48
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Lׅ/qw;

    .line 53
    .line 54
    invoke-static {v0, p1}, Lkotlin/collections/CollectionsKt;->X(Lkotlin/collections/builders/ListBuilder;Lׅ/qw;)I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-ltz v1, :cond_2

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Lkotlin/collections/builders/ListBuilder;->get(I)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    check-cast v2, Lׅ/qw;

    .line 65
    .line 66
    iget p1, p1, Lׅ/qw;->А:I

    .line 67
    .line 68
    new-instance v3, Lׅ/qw;

    .line 69
    .line 70
    iget-object v4, v2, Lׅ/qw;->В:Ljava/lang/String;

    .line 71
    .line 72
    iget-object v5, v2, Lׅ/qw;->B:Ljava/lang/String;

    .line 73
    .line 74
    iget v2, v2, Lׅ/qw;->А:I

    .line 75
    .line 76
    add-int/2addr v2, p1

    .line 77
    invoke-direct {v3, v4, v5, v2}, Lׅ/qw;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, v1, v3}, Lkotlin/collections/builders/ListBuilder;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_2
    neg-int v1, v1

    .line 85
    add-int/lit8 v1, v1, -0x1

    .line 86
    .line 87
    invoke-virtual {v0, v1, p1}, Lkotlin/collections/builders/ListBuilder;->add(ILjava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_3
    invoke-virtual {v0}, Lkotlin/collections/AbstractMutableList;->getSize()I

    .line 92
    .line 93
    .line 94
    move-result p0

    .line 95
    const/16 p1, 0xf

    .line 96
    .line 97
    if-le p0, p1, :cond_6

    .line 98
    .line 99
    sget-object p0, Lkotlin/random/Random;->Default:Lkotlin/random/Random$Default;

    .line 100
    .line 101
    invoke-static {}, Lkotlin/random/PlatformRandomKt;->asJavaRandom()Ljava/util/Random;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    const/4 p1, 0x0

    .line 106
    :goto_1
    invoke-virtual {v0}, Lkotlin/collections/AbstractMutableList;->getSize()I

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    const/16 v2, 0xe

    .line 111
    .line 112
    if-le v1, v2, :cond_4

    .line 113
    .line 114
    invoke-virtual {v0}, Lkotlin/collections/AbstractMutableList;->getSize()I

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    invoke-virtual {p0, v1}, Ljava/util/Random;->nextInt(I)I

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    invoke-virtual {v0, v1}, Lkotlin/collections/AbstractMutableList;->removeAt(I)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    check-cast v1, Lׅ/qw;

    .line 127
    .line 128
    iget v1, v1, Lׅ/qw;->А:I

    .line 129
    .line 130
    add-int/2addr p1, v1

    .line 131
    goto :goto_1

    .line 132
    :cond_4
    new-instance p0, Lׅ/qw;

    .line 133
    .line 134
    const-string v1, "unknown"

    .line 135
    .line 136
    const-string v2, "max_size_exceeded"

    .line 137
    .line 138
    invoke-direct {p0, v1, v2, p1}, Lׅ/qw;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    .line 139
    .line 140
    .line 141
    invoke-static {v0, p0}, Lkotlin/collections/CollectionsKt;->X(Lkotlin/collections/builders/ListBuilder;Lׅ/qw;)I

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    if-ltz v1, :cond_5

    .line 146
    .line 147
    invoke-virtual {v0, v1}, Lkotlin/collections/builders/ListBuilder;->get(I)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    check-cast p0, Lׅ/qw;

    .line 152
    .line 153
    new-instance v2, Lׅ/qw;

    .line 154
    .line 155
    iget-object v3, p0, Lׅ/qw;->В:Ljava/lang/String;

    .line 156
    .line 157
    iget-object v4, p0, Lׅ/qw;->B:Ljava/lang/String;

    .line 158
    .line 159
    iget p0, p0, Lׅ/qw;->А:I

    .line 160
    .line 161
    add-int/2addr p0, p1

    .line 162
    invoke-direct {v2, v3, v4, p0}, Lׅ/qw;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v0, v1, v2}, Lkotlin/collections/builders/ListBuilder;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    goto :goto_2

    .line 169
    :cond_5
    neg-int p1, v1

    .line 170
    add-int/lit8 p1, p1, -0x1

    .line 171
    .line 172
    invoke-virtual {v0, p1, p0}, Lkotlin/collections/builders/ListBuilder;->add(ILjava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    :cond_6
    :goto_2
    invoke-virtual {v0}, Lkotlin/collections/builders/ListBuilder;->build()Lkotlin/collections/builders/ListBuilder;

    .line 176
    .line 177
    .line 178
    move-result-object p0

    .line 179
    return-object p0
.end method

.method public static final p(Ljava/lang/Object;Ljava/lang/Object;)Lׅ/om2;
    .locals 1

    .line 1
    check-cast p0, Lׅ/om2;

    .line 2
    .line 3
    check-cast p1, Lׅ/om2;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_2

    .line 10
    .line 11
    iget-boolean v0, p0, Lׅ/om2;->B:Z

    .line 12
    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    new-instance p0, Lׅ/om2;

    .line 22
    .line 23
    invoke-direct {p0}, Lׅ/om2;-><init>()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance v0, Lׅ/om2;

    .line 28
    .line 29
    invoke-direct {v0, p0}, Ljava/util/LinkedHashMap;-><init>(Ljava/util/Map;)V

    .line 30
    .line 31
    .line 32
    const/4 p0, 0x1

    .line 33
    iput-boolean p0, v0, Lׅ/om2;->B:Z

    .line 34
    .line 35
    move-object p0, v0

    .line 36
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lׅ/om2;->B()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_2

    .line 44
    .line 45
    invoke-virtual {p0, p1}, Lׅ/om2;->putAll(Ljava/util/Map;)V

    .line 46
    .line 47
    .line 48
    :cond_2
    return-object p0
.end method

.method public static Н(Lcom/maxmpz/app/base/BaseApplication;[Ljava/lang/String;Ljava/lang/String;Lׅ/ls0;)Lׅ/g7;
    .locals 12

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object p3, p0, Landroid/content/pm/ApplicationInfo;->splitSourceDirs:[Ljava/lang/String;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    const/4 v1, 0x1

    .line 9
    if-eqz p3, :cond_0

    .line 10
    .line 11
    array-length v2, p3

    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    array-length v2, p3

    .line 15
    add-int/2addr v2, v1

    .line 16
    new-array v2, v2, [Ljava/lang/String;

    .line 17
    .line 18
    iget-object p0, p0, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    .line 19
    .line 20
    aput-object p0, v2, v0

    .line 21
    .line 22
    array-length p0, p3

    .line 23
    invoke-static {p3, v0, v2, v1, p0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object p0, p0, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    .line 28
    .line 29
    filled-new-array {p0}, [Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    :goto_0
    array-length p0, v2

    .line 34
    const/4 p3, 0x0

    .line 35
    move-object v4, p3

    .line 36
    const/4 v3, 0x0

    .line 37
    :goto_1
    if-ge v3, p0, :cond_6

    .line 38
    .line 39
    aget-object v5, v2, v3

    .line 40
    .line 41
    const/4 v6, 0x0

    .line 42
    :goto_2
    add-int/lit8 v7, v6, 0x1

    .line 43
    .line 44
    const/4 v8, 0x5

    .line 45
    if-ge v6, v8, :cond_1

    .line 46
    .line 47
    :try_start_0
    new-instance v6, Ljava/util/zip/ZipFile;

    .line 48
    .line 49
    new-instance v9, Ljava/io/File;

    .line 50
    .line 51
    invoke-direct {v9, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-direct {v6, v9, v1}, Ljava/util/zip/ZipFile;-><init>(Ljava/io/File;I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 55
    .line 56
    .line 57
    move-object v4, v6

    .line 58
    goto :goto_3

    .line 59
    :catch_0
    nop

    .line 60
    move v6, v7

    .line 61
    goto :goto_2

    .line 62
    :cond_1
    :goto_3
    if-nez v4, :cond_2

    .line 63
    .line 64
    goto :goto_6

    .line 65
    :cond_2
    const/4 v5, 0x0

    .line 66
    :goto_4
    add-int/lit8 v6, v5, 0x1

    .line 67
    .line 68
    if-ge v5, v8, :cond_5

    .line 69
    .line 70
    array-length v5, p1

    .line 71
    const/4 v7, 0x0

    .line 72
    :goto_5
    if-ge v7, v5, :cond_4

    .line 73
    .line 74
    aget-object v9, p1, v7

    .line 75
    .line 76
    new-instance v10, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    const-string v11, "lib"

    .line 79
    .line 80
    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    sget-char v11, Ljava/io/File;->separatorChar:C

    .line 84
    .line 85
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v10, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v9

    .line 101
    invoke-virtual {v4, v9}, Ljava/util/zip/ZipFile;->getEntry(Ljava/lang/String;)Ljava/util/zip/ZipEntry;

    .line 102
    .line 103
    .line 104
    move-result-object v9

    .line 105
    if-eqz v9, :cond_3

    .line 106
    .line 107
    new-instance p0, Lׅ/g7;

    .line 108
    .line 109
    const/4 p1, 0x3

    .line 110
    invoke-direct {p0, p1}, Lׅ/g7;-><init>(I)V

    .line 111
    .line 112
    .line 113
    iput-object v4, p0, Lׅ/g7;->A:Ljava/lang/Object;

    .line 114
    .line 115
    iput-object v9, p0, Lׅ/g7;->X:Ljava/lang/Object;

    .line 116
    .line 117
    return-object p0

    .line 118
    :cond_3
    add-int/lit8 v7, v7, 0x1

    .line 119
    .line 120
    goto :goto_5

    .line 121
    :cond_4
    move v5, v6

    .line 122
    goto :goto_4

    .line 123
    :cond_5
    :goto_6
    add-int/lit8 v3, v3, 0x1

    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_6
    return-object p3
.end method

.method public static Р()I
    .locals 5

    .line 1
    sget-object v0, Lׅ/ra0;->X:Landroid/content/res/Resources$Theme;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "theme"

    .line 5
    .line 6
    if-eqz v0, :cond_6

    .line 7
    .line 8
    const v3, 0x7f010600

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v3}, Lcom/maxmpz/utils/AUtils;->w(Landroid/content/res/Resources$Theme;I)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    sget-object v3, Lׅ/ra0;->X:Landroid/content/res/Resources$Theme;

    .line 16
    .line 17
    if-eqz v3, :cond_5

    .line 18
    .line 19
    const v4, 0x7f010ada

    .line 20
    .line 21
    .line 22
    invoke-static {v3, v4}, Lcom/maxmpz/utils/AUtils;->w(Landroid/content/res/Resources$Theme;I)I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    add-int/2addr v3, v0

    .line 27
    sget-object v0, Lׅ/ra0;->X:Landroid/content/res/Resources$Theme;

    .line 28
    .line 29
    if-eqz v0, :cond_4

    .line 30
    .line 31
    const v4, 0x7f010797

    .line 32
    .line 33
    .line 34
    invoke-static {v0, v4}, Lcom/maxmpz/utils/AUtils;->w(Landroid/content/res/Resources$Theme;I)I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    mul-int/lit8 v0, v0, 0x2

    .line 39
    .line 40
    add-int/2addr v0, v3

    .line 41
    sget-object v3, Lׅ/ra0;->X:Landroid/content/res/Resources$Theme;

    .line 42
    .line 43
    if-eqz v3, :cond_3

    .line 44
    .line 45
    const v4, 0x7f01059d

    .line 46
    .line 47
    .line 48
    invoke-static {v3, v4}, Lcom/maxmpz/utils/AUtils;->w(Landroid/content/res/Resources$Theme;I)I

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    add-int/2addr v3, v0

    .line 53
    sget-object v0, Lׅ/ra0;->X:Landroid/content/res/Resources$Theme;

    .line 54
    .line 55
    if-eqz v0, :cond_2

    .line 56
    .line 57
    const v4, 0x7f01082d

    .line 58
    .line 59
    .line 60
    invoke-static {v0, v4}, Lcom/maxmpz/utils/AUtils;->w(Landroid/content/res/Resources$Theme;I)I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    add-int/2addr v0, v3

    .line 65
    sget-object v3, Lׅ/ra0;->X:Landroid/content/res/Resources$Theme;

    .line 66
    .line 67
    if-eqz v3, :cond_1

    .line 68
    .line 69
    const v4, 0x7f0105d0

    .line 70
    .line 71
    .line 72
    invoke-static {v3, v4}, Lcom/maxmpz/utils/AUtils;->w(Landroid/content/res/Resources$Theme;I)I

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    add-int/2addr v3, v0

    .line 77
    sget-object v0, Lׅ/ra0;->X:Landroid/content/res/Resources$Theme;

    .line 78
    .line 79
    if-eqz v0, :cond_0

    .line 80
    .line 81
    const v1, 0x7f01059e

    .line 82
    .line 83
    .line 84
    invoke-static {v0, v1}, Lcom/maxmpz/utils/AUtils;->w(Landroid/content/res/Resources$Theme;I)I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    add-int/2addr v0, v3

    .line 89
    return v0

    .line 90
    :cond_0
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    throw v1

    .line 94
    :cond_1
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    throw v1

    .line 98
    :cond_2
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    throw v1

    .line 102
    :cond_3
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    throw v1

    .line 106
    :cond_4
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    throw v1

    .line 110
    :cond_5
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    throw v1

    .line 114
    :cond_6
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    throw v1
.end method

.method public static р(Landroid/content/Context;ZILjava/lang/String;Ljava/lang/String;ZZ)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p3

    .line 4
    .line 5
    invoke-static/range {p2 .. p2}, Lׅ/cz0;->y(I)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v9, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    move/from16 v5, p2

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v5, 0x0

    .line 16
    :goto_0
    if-nez p1, :cond_1

    .line 17
    .line 18
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 19
    .line 20
    .line 21
    move-result-wide v3

    .line 22
    sput-wide v3, Lׅ/da0;->А:J

    .line 23
    .line 24
    :cond_1
    const-string v1, "pa"

    .line 25
    .line 26
    const-string v3, "peq"

    .line 27
    .line 28
    const v10, 0x7f0d0034

    .line 29
    .line 30
    .line 31
    const-string v4, "RESUME"

    .line 32
    .line 33
    const-string v6, "resume_on_headset"

    .line 34
    .line 35
    const-string v7, "resume_on_bt"

    .line 36
    .line 37
    const v8, 0x7f0d0033

    .line 38
    .line 39
    .line 40
    const/4 v11, 0x2

    .line 41
    const/4 v12, 0x1

    .line 42
    if-ne v1, v3, :cond_8

    .line 43
    .line 44
    if-ne v5, v11, :cond_2

    .line 45
    .line 46
    const/4 v1, 0x1

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    const/4 v1, 0x0

    .line 49
    :goto_1
    if-nez p1, :cond_7

    .line 50
    .line 51
    if-nez v1, :cond_3

    .line 52
    .line 53
    sget-object v3, Lׅ/p20;->r0:Lׅ/mt1;

    .line 54
    .line 55
    iget-boolean v3, v3, Lׅ/hh;->А:Z

    .line 56
    .line 57
    if-eqz v3, :cond_3

    .line 58
    .line 59
    const/4 v3, 0x1

    .line 60
    goto :goto_2

    .line 61
    :cond_3
    const/4 v3, 0x0

    .line 62
    :goto_2
    if-eqz v1, :cond_4

    .line 63
    .line 64
    sget-object v1, Lׅ/p20;->s0:Lׅ/mt1;

    .line 65
    .line 66
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 67
    .line 68
    if-eqz v1, :cond_4

    .line 69
    .line 70
    const/4 v1, 0x1

    .line 71
    goto :goto_3

    .line 72
    :cond_4
    const/4 v1, 0x0

    .line 73
    :goto_3
    if-nez v3, :cond_5

    .line 74
    .line 75
    if-eqz v1, :cond_18

    .line 76
    .line 77
    :cond_5
    new-instance v3, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 80
    .line 81
    .line 82
    if-eqz v1, :cond_6

    .line 83
    .line 84
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_6
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    :goto_4
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-static {v12, v2, v4, v1}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-static {v0, v10}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    const v1, 0x7f0d00cd

    .line 103
    .line 104
    .line 105
    const-string v2, "handlePeq"

    .line 106
    .line 107
    invoke-interface {v0, v1, v9, v9, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    return-void

    .line 111
    :cond_7
    invoke-static {v0, v8}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    const v2, 0x7f0d040c

    .line 116
    .line 117
    .line 118
    const/4 v3, 0x0

    .line 119
    invoke-interface {v0, v2, v1, v9, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    return-void

    .line 123
    :cond_8
    if-eqz p1, :cond_9

    .line 124
    .line 125
    new-instance v1, Lׅ/mu;

    .line 126
    .line 127
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 128
    .line 129
    .line 130
    move-result-wide v3

    .line 131
    move-object/from16 v8, p4

    .line 132
    .line 133
    move/from16 v6, p5

    .line 134
    .line 135
    move/from16 v7, p6

    .line 136
    .line 137
    invoke-direct/range {v1 .. v8}, Lׅ/mu;-><init>(Ljava/lang/String;JIZZLjava/lang/String;)V

    .line 138
    .line 139
    .line 140
    invoke-static {v0, v10}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    const v2, 0x7f0d052d

    .line 145
    .line 146
    .line 147
    invoke-interface {v0, v2, v9, v9, v1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    return-void

    .line 151
    :cond_9
    move-object/from16 v1, p4

    .line 152
    .line 153
    new-instance v3, Ljava/lang/StringBuilder;

    .line 154
    .line 155
    const-string v10, "connection sourceDevice="

    .line 156
    .line 157
    invoke-direct {v3, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    invoke-static {v5}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v10

    .line 164
    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    const/16 v10, 0x20

    .line 168
    .line 169
    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    if-eqz v1, :cond_b

    .line 173
    .line 174
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 175
    .line 176
    .line 177
    move-result v13

    .line 178
    if-nez v13, :cond_a

    .line 179
    .line 180
    goto :goto_5

    .line 181
    :cond_a
    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    :cond_b
    :goto_5
    sget-object v1, Lׅ/p20;->B2:Lׅ/mt1;

    .line 188
    .line 189
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 190
    .line 191
    const-string v10, "headset event"

    .line 192
    .line 193
    const/4 v13, 0x3

    .line 194
    if-eqz v1, :cond_c

    .line 195
    .line 196
    if-ne v5, v13, :cond_c

    .line 197
    .line 198
    const-string v0, " pause_on_usb_connection => IGNORE"

    .line 199
    .line 200
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    invoke-static {v12, v2, v10, v0}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    return-void

    .line 211
    :cond_c
    sget-boolean v1, Lׅ/b11;->х:Z

    .line 212
    .line 213
    const v14, 0x7f0d00a7

    .line 214
    .line 215
    .line 216
    if-eqz v1, :cond_e

    .line 217
    .line 218
    if-ne v5, v13, :cond_e

    .line 219
    .line 220
    invoke-static {v0, v8}, Lcom/maxmpz/widget/StateBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    invoke-interface {v1, v14}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 225
    .line 226
    .line 227
    move-result v15

    .line 228
    if-eq v15, v12, :cond_d

    .line 229
    .line 230
    if-ne v15, v11, :cond_e

    .line 231
    .line 232
    :cond_d
    const v15, 0x7f0d038a

    .line 233
    .line 234
    .line 235
    invoke-interface {v1, v15}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v1

    .line 239
    check-cast v1, Lׅ/m31;

    .line 240
    .line 241
    sget-object v15, Lׅ/f11;->В:Ljava/lang/reflect/Method;

    .line 242
    .line 243
    if-eqz v1, :cond_e

    .line 244
    .line 245
    iget-object v15, v1, Lׅ/m31;->Н:Lׅ/pz0;

    .line 246
    .line 247
    iget v15, v15, Lׅ/pz0;->B:I

    .line 248
    .line 249
    if-ne v15, v13, :cond_e

    .line 250
    .line 251
    iget-wide v13, v1, Lׅ/m31;->р:J

    .line 252
    .line 253
    const-wide/high16 v15, 0x2000000000000000L

    .line 254
    .line 255
    and-long/2addr v13, v15

    .line 256
    const-wide/16 v15, 0x0

    .line 257
    .line 258
    cmp-long v1, v13, v15

    .line 259
    .line 260
    if-nez v1, :cond_e

    .line 261
    .line 262
    const-string v0, " exclusive usb output => IGNORE"

    .line 263
    .line 264
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 265
    .line 266
    .line 267
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    invoke-static {v12, v2, v10, v0}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 272
    .line 273
    .line 274
    return-void

    .line 275
    :cond_e
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v1

    .line 279
    invoke-static {v12, v2, v10, v1}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    if-ne v5, v11, :cond_f

    .line 283
    .line 284
    const/4 v1, 0x1

    .line 285
    goto :goto_6

    .line 286
    :cond_f
    const/4 v1, 0x0

    .line 287
    :goto_6
    if-nez v1, :cond_10

    .line 288
    .line 289
    sget-object v3, Lׅ/p20;->r0:Lׅ/mt1;

    .line 290
    .line 291
    iget-boolean v3, v3, Lׅ/hh;->А:Z

    .line 292
    .line 293
    if-eqz v3, :cond_10

    .line 294
    .line 295
    const/4 v3, 0x1

    .line 296
    goto :goto_7

    .line 297
    :cond_10
    const/4 v3, 0x0

    .line 298
    :goto_7
    if-eqz v1, :cond_11

    .line 299
    .line 300
    sget-object v10, Lׅ/p20;->s0:Lׅ/mt1;

    .line 301
    .line 302
    iget-boolean v10, v10, Lׅ/hh;->А:Z

    .line 303
    .line 304
    if-eqz v10, :cond_11

    .line 305
    .line 306
    const/4 v10, 0x1

    .line 307
    goto :goto_8

    .line 308
    :cond_11
    const/4 v10, 0x0

    .line 309
    :goto_8
    if-nez v3, :cond_12

    .line 310
    .line 311
    if-eqz v10, :cond_18

    .line 312
    .line 313
    :cond_12
    invoke-static {v0, v8}, Lcom/maxmpz/widget/StateBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 314
    .line 315
    .line 316
    move-result-object v3

    .line 317
    const v8, 0x7f0d00a7

    .line 318
    .line 319
    .line 320
    invoke-interface {v3, v8}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 321
    .line 322
    .line 323
    move-result v3

    .line 324
    if-eq v3, v12, :cond_18

    .line 325
    .line 326
    const/16 v3, 0x1f4

    .line 327
    .line 328
    const/4 v8, 0x3

    .line 329
    if-ne v5, v8, :cond_13

    .line 330
    .line 331
    :goto_9
    const/16 v9, 0x1f4

    .line 332
    .line 333
    goto :goto_a

    .line 334
    :cond_13
    if-eqz v1, :cond_14

    .line 335
    .line 336
    goto :goto_9

    .line 337
    :cond_14
    sget-boolean v1, Lׅ/r9;->B:Z

    .line 338
    .line 339
    if-eqz v1, :cond_15

    .line 340
    .line 341
    const/16 v9, 0x7d0

    .line 342
    .line 343
    :cond_15
    :goto_a
    new-instance v1, Ljava/lang/StringBuilder;

    .line 344
    .line 345
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 346
    .line 347
    .line 348
    if-eqz v10, :cond_16

    .line 349
    .line 350
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 351
    .line 352
    .line 353
    goto :goto_b

    .line 354
    :cond_16
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 355
    .line 356
    .line 357
    :goto_b
    const-string v3, " delay="

    .line 358
    .line 359
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 360
    .line 361
    .line 362
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 363
    .line 364
    .line 365
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object v1

    .line 369
    invoke-static {v12, v2, v4, v1}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 370
    .line 371
    .line 372
    new-instance v1, Landroid/content/Intent;

    .line 373
    .line 374
    const-string v3, "com.maxmpz.audioplayer.API_COMMAND"

    .line 375
    .line 376
    invoke-direct {v1, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 377
    .line 378
    .line 379
    const-string v3, "cmd"

    .line 380
    .line 381
    const/4 v8, 0x3

    .line 382
    invoke-virtual {v1, v3, v8}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 383
    .line 384
    .line 385
    move-result-object v1

    .line 386
    const-string v3, "delay"

    .line 387
    .line 388
    invoke-virtual {v1, v3, v9}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 389
    .line 390
    .line 391
    move-result-object v1

    .line 392
    const-string v3, "ts"

    .line 393
    .line 394
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 395
    .line 396
    .line 397
    move-result-wide v4

    .line 398
    invoke-virtual {v1, v3, v4, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 399
    .line 400
    .line 401
    move-result-object v1

    .line 402
    const-string v3, "headset_state"

    .line 403
    .line 404
    invoke-virtual {v1, v3, v12}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 405
    .line 406
    .line 407
    move-result-object v1

    .line 408
    const-string v3, "src"

    .line 409
    .line 410
    invoke-virtual {v1, v3, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 411
    .line 412
    .line 413
    move-result-object v1

    .line 414
    :try_start_0
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 415
    .line 416
    const/16 v3, 0x1a

    .line 417
    .line 418
    if-lt v2, v3, :cond_17

    .line 419
    .line 420
    sget-object v2, Lcom/maxmpz/audioplayer/player/PowerampAPIReceiver;->X:Landroid/content/ComponentName;

    .line 421
    .line 422
    invoke-static {v0}, Lׅ/za0;->X(Landroid/content/Context;)Landroid/content/ComponentName;

    .line 423
    .line 424
    .line 425
    move-result-object v2

    .line 426
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 427
    .line 428
    .line 429
    invoke-virtual {v0, v1}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 430
    .line 431
    .line 432
    return-void

    .line 433
    :cond_17
    invoke-static {v0}, Lׅ/s21;->b(Landroid/content/Context;)Landroid/content/ComponentName;

    .line 434
    .line 435
    .line 436
    move-result-object v2

    .line 437
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 438
    .line 439
    .line 440
    invoke-virtual {v0, v1}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 441
    .line 442
    .line 443
    return-void

    .line 444
    :catchall_0
    move-exception v0

    .line 445
    const-string v1, "HeadsetPlugReceiver"

    .line 446
    .line 447
    const-string v2, ""

    .line 448
    .line 449
    invoke-static {v1, v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 450
    .line 451
    .line 452
    :cond_18
    return-void
.end method


# virtual methods
.method public synthetic A(JZI)V
    .locals 0

    .line 1
    return-void
.end method

.method public synthetic B()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public H(Landroid/content/res/TypedArray;I)I
    .locals 3

    .line 1
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getType(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    const/4 v2, 0x5

    .line 9
    if-eq v0, v2, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    invoke-virtual {p0, p1}, Lׅ/ra0;->А(I)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1

    .line 20
    :cond_0
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    return p1

    .line 25
    :cond_1
    return v1
.end method

.method public synthetic X()V
    .locals 0

    .line 1
    return-void
.end method

.method public synthetic x(II)V
    .locals 0

    .line 1
    return-void
.end method

.method public synthetic y(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public А(I)I
    .locals 5

    .line 1
    const v0, 0x7f0d04d0

    .line 2
    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const v2, 0x7f010797

    .line 6
    .line 7
    .line 8
    const v3, 0x7f010600

    .line 9
    .line 10
    .line 11
    const-string v4, "theme"

    .line 12
    .line 13
    if-ne p1, v0, :cond_2

    .line 14
    .line 15
    sget-object p1, Lׅ/ra0;->X:Landroid/content/res/Resources$Theme;

    .line 16
    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    invoke-static {p1, v3}, Lcom/maxmpz/utils/AUtils;->w(Landroid/content/res/Resources$Theme;I)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    sget-object v0, Lׅ/ra0;->X:Landroid/content/res/Resources$Theme;

    .line 24
    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    invoke-static {v0, v2}, Lcom/maxmpz/utils/AUtils;->w(Landroid/content/res/Resources$Theme;I)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    :goto_0
    add-int/2addr v0, p1

    .line 32
    return v0

    .line 33
    :cond_0
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw v1

    .line 37
    :cond_1
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw v1

    .line 41
    :cond_2
    const v0, 0x7f0d04cf

    .line 42
    .line 43
    .line 44
    if-ne p1, v0, :cond_8

    .line 45
    .line 46
    sget-object p1, Lׅ/q20;->l0:Lׅ/mt1;

    .line 47
    .line 48
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 49
    .line 50
    if-eqz p1, :cond_3

    .line 51
    .line 52
    invoke-static {}, Lׅ/ra0;->Р()I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    return p1

    .line 57
    :cond_3
    sget-object p1, Lׅ/ra0;->X:Landroid/content/res/Resources$Theme;

    .line 58
    .line 59
    if-eqz p1, :cond_7

    .line 60
    .line 61
    invoke-static {p1, v3}, Lcom/maxmpz/utils/AUtils;->w(Landroid/content/res/Resources$Theme;I)I

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    sget-object v0, Lׅ/ra0;->X:Landroid/content/res/Resources$Theme;

    .line 66
    .line 67
    if-eqz v0, :cond_6

    .line 68
    .line 69
    const v3, 0x7f010ada

    .line 70
    .line 71
    .line 72
    invoke-static {v0, v3}, Lcom/maxmpz/utils/AUtils;->w(Landroid/content/res/Resources$Theme;I)I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    add-int/2addr v0, p1

    .line 77
    sget-object p1, Lׅ/ra0;->X:Landroid/content/res/Resources$Theme;

    .line 78
    .line 79
    if-eqz p1, :cond_5

    .line 80
    .line 81
    invoke-static {p1, v2}, Lcom/maxmpz/utils/AUtils;->w(Landroid/content/res/Resources$Theme;I)I

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    mul-int/lit8 p1, p1, 0x2

    .line 86
    .line 87
    add-int/2addr p1, v0

    .line 88
    sget-object v0, Lׅ/ra0;->X:Landroid/content/res/Resources$Theme;

    .line 89
    .line 90
    if-eqz v0, :cond_4

    .line 91
    .line 92
    const v1, 0x7f01059d

    .line 93
    .line 94
    .line 95
    invoke-static {v0, v1}, Lcom/maxmpz/utils/AUtils;->w(Landroid/content/res/Resources$Theme;I)I

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    goto :goto_0

    .line 100
    :cond_4
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    throw v1

    .line 104
    :cond_5
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    throw v1

    .line 108
    :cond_6
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    throw v1

    .line 112
    :cond_7
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    throw v1

    .line 116
    :cond_8
    const v0, 0x7f0d067e

    .line 117
    .line 118
    .line 119
    if-ne p1, v0, :cond_9

    .line 120
    .line 121
    invoke-static {}, Lׅ/ra0;->Р()I

    .line 122
    .line 123
    .line 124
    move-result p1

    .line 125
    return p1

    .line 126
    :cond_9
    const v0, 0x7f0d0024

    .line 127
    .line 128
    .line 129
    if-ne p1, v0, :cond_c

    .line 130
    .line 131
    sget-object p1, Lׅ/ra0;->A:Landroid/content/res/Resources;

    .line 132
    .line 133
    const-string v0, "resources"

    .line 134
    .line 135
    if-eqz p1, :cond_b

    .line 136
    .line 137
    const v2, 0x7f0b00e2

    .line 138
    .line 139
    .line 140
    invoke-virtual {p1, v2}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    sget-object v2, Lׅ/ra0;->A:Landroid/content/res/Resources;

    .line 145
    .line 146
    if-eqz v2, :cond_a

    .line 147
    .line 148
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 153
    .line 154
    const/high16 v1, 0x41000000    # 8.0f

    .line 155
    .line 156
    mul-float v1, v1, v0

    .line 157
    .line 158
    invoke-static {v1}, Lkotlin/math/MathKt;->А(F)I

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    goto/16 :goto_0

    .line 163
    .line 164
    :cond_a
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    throw v1

    .line 168
    :cond_b
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    throw v1

    .line 172
    :cond_c
    const/4 p1, 0x0

    .line 173
    return p1
.end method

.method public В(Ljava/io/FileReader;Ljava/lang/String;)[Lׅ/iq;
    .locals 1

    .line 1
    :try_start_0
    new-instance v0, Landroid/util/JsonReader;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Landroid/util/JsonReader;-><init>(Ljava/io/Reader;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 4
    .line 5
    .line 6
    :try_start_1
    invoke-static {v0, p2}, Lׅ/s21;->Z(Landroid/util/JsonReader;Ljava/lang/String;)[Lׅ/iq;

    .line 7
    .line 8
    .line 9
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 10
    :try_start_2
    invoke-virtual {v0}, Landroid/util/JsonReader;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 11
    .line 12
    .line 13
    return-object p1

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    :try_start_3
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 16
    :catchall_1
    move-exception p2

    .line 17
    :try_start_4
    invoke-static {v0, p1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    throw p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 21
    :catchall_2
    const/4 p1, 0x0

    .line 22
    return-object p1
.end method

.method public synthetic К(Landroid/content/Intent;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public synthetic Х()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public synthetic у(I)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public synthetic х(IZ)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method
