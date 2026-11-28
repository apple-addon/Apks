.class public final Lׅ/sl1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/AutoCloseable;


# static fields
.field public static H:I

.field public static K:Lׅ/oy;

.field public static x:Z

.field public static final y:Ljava/lang/Object;


# instance fields
.field public A:Lׅ/oy;

.field public final B:Ljava/util/HashMap;

.field public X:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/sl1;->y:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    const/4 v1, 0x4

    .line 7
    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lׅ/sl1;->B:Ljava/util/HashMap;

    .line 11
    .line 12
    return-void
.end method

.method public static В(Landroid/content/Context;Landroid/net/Uri;)I
    .locals 5

    .line 1
    const-string v0, "deleteContent FAIL uri="

    .line 2
    .line 3
    const-string v1, "SAFUtilsContext"

    .line 4
    .line 5
    const/4 v2, -0x1

    .line 6
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {p0, p1}, Landroid/provider/DocumentsContract;->deleteDocument(Landroid/content/ContentResolver;Landroid/net/Uri;)Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 17
    .line 18
    .line 19
    move-result-wide v3

    .line 20
    sput-wide v3, Lׅ/rl1;->x:J
    :try_end_0
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception p0

    .line 24
    goto :goto_1

    .line 25
    :catch_0
    move-exception p0

    .line 26
    goto :goto_2

    .line 27
    :cond_0
    :goto_0
    if-eqz p0, :cond_1

    .line 28
    .line 29
    const/4 p0, 0x1

    .line 30
    return p0

    .line 31
    :cond_1
    return v2

    .line 32
    :goto_1
    new-instance v3, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-static {v1, p1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 45
    .line 46
    .line 47
    return v2

    .line 48
    :goto_2
    new-instance v2, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-static {v1, p1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 61
    .line 62
    .line 63
    const/4 p0, 0x0

    .line 64
    return p0
.end method


# virtual methods
.method public final A(Landroid/content/Context;)Lׅ/oy;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/sl1;->A:Lׅ/oy;

    .line 2
    .line 3
    sget v1, Lׅ/rl1;->Х:I

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget v2, p0, Lׅ/sl1;->X:I

    .line 8
    .line 9
    if-eq v2, v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-object v0

    .line 13
    :cond_1
    :goto_0
    sget-object v0, Lׅ/sl1;->y:Ljava/lang/Object;

    .line 14
    .line 15
    monitor-enter v0

    .line 16
    :try_start_0
    sget-object v2, Lׅ/sl1;->K:Lׅ/oy;

    .line 17
    .line 18
    if-eqz v2, :cond_2

    .line 19
    .line 20
    sget v3, Lׅ/sl1;->H:I

    .line 21
    .line 22
    if-eq v3, v1, :cond_3

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    goto :goto_2

    .line 27
    :cond_2
    :goto_1
    invoke-static {p1}, Lׅ/rl1;->у(Landroid/content/Context;)Lׅ/oy;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    sput-object v2, Lׅ/sl1;->K:Lׅ/oy;

    .line 32
    .line 33
    sput v1, Lׅ/sl1;->H:I

    .line 34
    .line 35
    :cond_3
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    iput-object v2, p0, Lׅ/sl1;->A:Lׅ/oy;

    .line 37
    .line 38
    iput v1, p0, Lׅ/sl1;->X:I

    .line 39
    .line 40
    return-object v2

    .line 41
    :goto_2
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    throw p1
.end method

.method public final B(Landroid/content/Context;Ljava/lang/String;)I
    .locals 6

    .line 1
    invoke-static {p2}, Lׅ/rl1;->f(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const-string v2, "SAFUtilsContext"

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0, p1, p2}, Lׅ/sl1;->К(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-static {p1, v0}, Lׅ/sl1;->В(Landroid/content/Context;Landroid/net/Uri;)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    return p1

    .line 21
    :cond_0
    const-string p1, "deleteFileAsNeeded FAIL path="

    .line 22
    .line 23
    invoke-static {p1, p2, v2}, Lׅ/su0;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    return v1

    .line 27
    :cond_1
    invoke-static {p2}, Lׅ/rl1;->c(Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-static {p1, p2}, Lׅ/sl1;->В(Landroid/content/Context;Landroid/net/Uri;)I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    return p1

    .line 42
    :cond_2
    new-instance v0, Ljava/io/File;

    .line 43
    .line 44
    invoke-direct {v0, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-nez v3, :cond_3

    .line 52
    .line 53
    return v1

    .line 54
    :cond_3
    invoke-virtual {v0}, Ljava/io/File;->canWrite()Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    const-string v3, "deleteViaDocUri FAIL getDocUriForPath fsOrSafPath="

    .line 59
    .line 60
    const/4 v4, -0x1

    .line 61
    if-nez v1, :cond_5

    .line 62
    .line 63
    invoke-virtual {p0, p1, p2}, Lׅ/sl1;->у(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    if-nez v0, :cond_4

    .line 68
    .line 69
    invoke-virtual {v3, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-static {v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 74
    .line 75
    .line 76
    return v4

    .line 77
    :cond_4
    invoke-static {p1, v0}, Lׅ/sl1;->В(Landroid/content/Context;Landroid/net/Uri;)I

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    return p1

    .line 82
    :cond_5
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    if-nez v1, :cond_8

    .line 87
    .line 88
    new-instance v1, Ljava/lang/StringBuilder;

    .line 89
    .line 90
    const-string v5, "deleteFileAsNeeded failed to delete directly file="

    .line 91
    .line 92
    invoke-direct {v1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 103
    .line 104
    .line 105
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 106
    .line 107
    const/16 v1, 0x16

    .line 108
    .line 109
    if-gt v0, v1, :cond_7

    .line 110
    .line 111
    invoke-virtual {p0, p1, p2}, Lׅ/sl1;->у(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    if-nez v0, :cond_6

    .line 116
    .line 117
    invoke-virtual {v3, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-static {v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 122
    .line 123
    .line 124
    return v4

    .line 125
    :cond_6
    invoke-static {p1, v0}, Lׅ/sl1;->В(Landroid/content/Context;Landroid/net/Uri;)I

    .line 126
    .line 127
    .line 128
    move-result p1

    .line 129
    return p1

    .line 130
    :cond_7
    return v4

    .line 131
    :cond_8
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 132
    .line 133
    .line 134
    move-result-wide p1

    .line 135
    sput-wide p1, Lׅ/rl1;->x:J

    .line 136
    .line 137
    const/4 p1, 0x1

    .line 138
    return p1
.end method

.method public final H(Landroid/content/Context;Landroid/net/Uri;Z)Ljava/lang/String;
    .locals 5

    .line 1
    invoke-static {p2}, Lׅ/rl1;->a(Landroid/net/Uri;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    if-eqz p3, :cond_1

    .line 10
    .line 11
    invoke-static {p2}, Lׅ/rl1;->O(Landroid/net/Uri;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_1
    const/4 p3, 0x1

    .line 17
    :try_start_0
    invoke-static {p3, p2}, Lׅ/rl1;->H(ZLandroid/net/Uri;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-nez v0, :cond_2

    .line 22
    .line 23
    return-object v1

    .line 24
    :cond_2
    const/16 v2, 0x3a

    .line 25
    .line 26
    invoke-virtual {v0, v2}, Ljava/lang/String;->indexOf(I)I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    const/4 v3, -0x1

    .line 31
    if-eq v2, v3, :cond_8

    .line 32
    .line 33
    if-nez v2, :cond_3

    .line 34
    .line 35
    goto/16 :goto_2

    .line 36
    .line 37
    :cond_3
    const/4 v3, 0x0

    .line 38
    invoke-virtual {v0, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    add-int/2addr v2, p3

    .line 43
    invoke-virtual {v0, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p3

    .line 47
    const-string v0, "primary"

    .line 48
    .line 49
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_5

    .line 54
    .line 55
    new-instance p1, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 58
    .line 59
    .line 60
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    if-eqz v0, :cond_4

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_4
    const-string v0, ""

    .line 72
    .line 73
    :goto_0
    invoke-static {v0}, Lׅ/uh;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    return-object p1

    .line 88
    :catchall_0
    move-exception p1

    .line 89
    goto :goto_3

    .line 90
    :cond_5
    invoke-virtual {p0, p1}, Lׅ/sl1;->A(Landroid/content/Context;)Lׅ/oy;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    :goto_1
    iget v0, p1, Lׅ/oy;->A:I

    .line 95
    .line 96
    if-ge v3, v0, :cond_7

    .line 97
    .line 98
    iget-object v0, p1, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v0, [Lׅ/g4;

    .line 101
    .line 102
    aget-object v0, v0, v3

    .line 103
    .line 104
    iget-object v2, v0, Lׅ/g4;->B:Ljava/lang/String;

    .line 105
    .line 106
    iget-object v0, v0, Lׅ/g4;->А:Ljava/lang/String;

    .line 107
    .line 108
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    if-eqz v2, :cond_6

    .line 113
    .line 114
    invoke-static {v0}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 115
    .line 116
    .line 117
    move-result p1

    .line 118
    if-nez p1, :cond_7

    .line 119
    .line 120
    new-instance p1, Ljava/lang/StringBuilder;

    .line 121
    .line 122
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    return-object p1

    .line 136
    :cond_6
    add-int/lit8 v3, v3, 0x1

    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_7
    new-instance p1, Ljava/lang/StringBuilder;

    .line 140
    .line 141
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    const-string v0, "/"

    .line 148
    .line 149
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 159
    return-object p1

    .line 160
    :cond_8
    :goto_2
    return-object v1

    .line 161
    :goto_3
    new-instance p3, Ljava/lang/StringBuilder;

    .line 162
    .line 163
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    const-string p1, " uri="

    .line 174
    .line 175
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    const-string p2, "SAFUtilsContext"

    .line 186
    .line 187
    invoke-static {p2, p1, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 188
    .line 189
    .line 190
    return-object v1
.end method

.method public final K(Landroid/content/Context;Ljava/lang/String;)J
    .locals 8

    .line 1
    invoke-virtual {p0, p1, p2}, Lׅ/sl1;->К(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    const-wide/16 p1, -0x3e8

    .line 8
    .line 9
    return-wide p1

    .line 10
    :cond_0
    const-wide/16 v6, -0x1

    .line 11
    .line 12
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sget-object v2, Lׅ/rl1;->В:[Ljava/lang/String;

    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    const/4 v5, 0x0

    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-virtual/range {v0 .. v5}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-eqz p1, :cond_2

    .line 26
    .line 27
    invoke-interface {p1}, Landroid/database/Cursor;->moveToNext()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 35
    .line 36
    .line 37
    move-result-wide v6

    .line 38
    goto :goto_0

    .line 39
    :catchall_0
    move-exception v0

    .line 40
    move-object p1, v0

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    :goto_0
    invoke-interface {p1}, Landroid/database/Cursor;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    .line 44
    .line 45
    :cond_2
    return-wide v6

    .line 46
    :goto_1
    const-string v0, "safPath="

    .line 47
    .line 48
    const-string v1, " "

    .line 49
    .line 50
    invoke-static {v0, p2, v1}, Lׅ/fw1;->O(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    const/4 p2, 0x0

    .line 66
    const-string v0, "SAFUtilsContext"

    .line 67
    .line 68
    invoke-static {v0, p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 69
    .line 70
    .line 71
    return-wide v6
.end method

.method public final P(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/os/ParcelFileDescriptor;
    .locals 9

    .line 1
    const-string v0, " docUri="

    .line 2
    .line 3
    const-string v1, " safPath="

    .line 4
    .line 5
    const-string v2, ": "

    .line 6
    .line 7
    const-string v3, "openFDSAF ex="

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2}, Lׅ/sl1;->К(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    const/4 v5, 0x0

    .line 14
    const-string v6, "SAFUtilsContext"

    .line 15
    .line 16
    if-nez v4, :cond_0

    .line 17
    .line 18
    new-instance p1, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    const-string p3, "openFDSAF FAIL !docUri safPath="

    .line 21
    .line 22
    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-static {v6, p1, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 33
    .line 34
    .line 35
    return-object v5

    .line 36
    :cond_0
    const/4 v7, 0x0

    .line 37
    const/4 v8, 0x1

    .line 38
    :try_start_0
    invoke-virtual {p0, p1, v4, v7}, Lׅ/sl1;->Н(Landroid/content/Context;Landroid/net/Uri;Z)Landroid/content/ContentProviderClient;

    .line 39
    .line 40
    .line 41
    move-result-object v7
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    if-eqz v7, :cond_1

    .line 43
    .line 44
    :try_start_1
    invoke-virtual {v7, v4, p3, p4}, Landroid/content/ContentProviderClient;->openFile(Landroid/net/Uri;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/os/ParcelFileDescriptor;

    .line 45
    .line 46
    .line 47
    move-result-object p1
    :try_end_1
    .catch Landroid/os/DeadObjectException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 48
    return-object p1

    .line 49
    :catchall_0
    move-exception p1

    .line 50
    goto :goto_0

    .line 51
    :catch_0
    move-exception p1

    .line 52
    goto :goto_1

    .line 53
    :catch_1
    :try_start_2
    invoke-virtual {p0, p1, v4, v8}, Lׅ/sl1;->Н(Landroid/content/Context;Landroid/net/Uri;Z)Landroid/content/ContentProviderClient;

    .line 54
    .line 55
    .line 56
    move-result-object v7

    .line 57
    if-eqz v7, :cond_1

    .line 58
    .line 59
    invoke-virtual {v7, v4, p3, p4}, Landroid/content/ContentProviderClient;->openFile(Landroid/net/Uri;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/os/ParcelFileDescriptor;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    return-object p1

    .line 64
    :cond_1
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p1, v4, p3, p4}, Landroid/content/ContentResolver;->openFileDescriptor(Landroid/net/Uri;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/os/ParcelFileDescriptor;

    .line 69
    .line 70
    .line 71
    move-result-object p1
    :try_end_2
    .catch Ljava/lang/SecurityException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 72
    return-object p1

    .line 73
    :goto_0
    new-instance p3, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    invoke-direct {p3, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    move-result-object p4

    .line 82
    invoke-virtual {p4}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p4

    .line 86
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {p3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-static {v6, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 116
    .line 117
    .line 118
    goto :goto_2

    .line 119
    :goto_1
    sput-boolean v8, Lׅ/sl1;->x:Z

    .line 120
    .line 121
    sget p3, Lׅ/rl1;->Х:I

    .line 122
    .line 123
    add-int/2addr p3, v8

    .line 124
    sput p3, Lׅ/rl1;->Х:I

    .line 125
    .line 126
    new-instance p3, Ljava/lang/StringBuilder;

    .line 127
    .line 128
    invoke-direct {p3, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 132
    .line 133
    .line 134
    move-result-object p4

    .line 135
    invoke-virtual {p4}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object p4

    .line 139
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {p3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    invoke-static {v6, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 169
    .line 170
    .line 171
    :goto_2
    return-object v5
.end method

.method public final X(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lׅ/sl1;->Х(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance p1, Lׅ/ql1;

    .line 9
    .line 10
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public final close()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/sl1;->B:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-lez v1, :cond_3

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_2

    .line 22
    .line 23
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Landroid/content/ContentProviderClient;

    .line 28
    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    :try_start_0
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 32
    .line 33
    const/16 v4, 0x18

    .line 34
    .line 35
    if-lt v3, v4, :cond_1

    .line 36
    .line 37
    invoke-static {v2}, Lׅ/su0;->С(Landroid/content/ContentProviderClient;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception v2

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    invoke-virtual {v2}, Landroid/content/ContentProviderClient;->release()Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :goto_1
    const-string v3, "SAFUtilsContext"

    .line 48
    .line 49
    const-string v4, ""

    .line 50
    .line 51
    invoke-static {v3, v4, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 56
    .line 57
    .line 58
    :cond_3
    const/4 v0, 0x0

    .line 59
    iput-object v0, p0, Lׅ/sl1;->A:Lׅ/oy;

    .line 60
    .line 61
    const/4 v0, 0x0

    .line 62
    iput v0, p0, Lׅ/sl1;->X:I

    .line 63
    .line 64
    return-void
.end method

.method public final p(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    :try_start_0
    invoke-static {p2}, Lׅ/rl1;->c(Ljava/lang/String;)Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    goto :goto_0

    .line 13
    :catch_0
    move-exception p1

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    invoke-virtual {p0, p1, p2}, Lׅ/sl1;->у(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    :goto_0
    if-eqz v1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-static {p1, v1, p3}, Landroid/provider/DocumentsContract;->renameDocument(Landroid/content/ContentResolver;Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;

    .line 26
    .line 27
    .line 28
    move-result-object p1
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    return v0

    .line 32
    :cond_1
    const/4 p1, 0x0

    .line 33
    return p1

    .line 34
    :goto_1
    const-string v1, "rename OK ignore SAF bug fsOrSafPathOrUri="

    .line 35
    .line 36
    const-string v2, " newName="

    .line 37
    .line 38
    invoke-static {v1, p2, v2, p3}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    const-string p3, "SAFUtilsContext"

    .line 43
    .line 44
    invoke-static {p3, p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 45
    .line 46
    .line 47
    return v0
.end method

.method public final x(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lׅ/xx1;
    .locals 24

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    move-object/from16 v0, p3

    .line 6
    .line 7
    const-class v3, Ljava/lang/String;

    .line 8
    .line 9
    const-string v4, "findVolumeByUuid"

    .line 10
    .line 11
    const-string v5, "SAFUtilsContext"

    .line 12
    .line 13
    const-string v6, ""

    .line 14
    .line 15
    const/4 v8, 0x0

    .line 16
    :try_start_0
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 17
    .line 18
    .line 19
    move-result-object v9

    .line 20
    invoke-static {v2}, Lׅ/rl1;->e(Ljava/lang/String;)Z

    .line 21
    .line 22
    .line 23
    move-result v10
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_21

    .line 24
    const/16 v11, 0x2f

    .line 25
    .line 26
    const/4 v12, 0x1

    .line 27
    if-eqz v10, :cond_e

    .line 28
    .line 29
    :try_start_1
    invoke-static {v2}, Lׅ/rl1;->К(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v10

    .line 33
    invoke-static {v10}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_d

    .line 38
    .line 39
    move-object v13, v10

    .line 40
    invoke-virtual/range {p0 .. p2}, Lׅ/sl1;->у(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 41
    .line 42
    .line 43
    move-result-object v10
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_16

    .line 44
    if-eqz v10, :cond_1

    .line 45
    .line 46
    const/16 v14, 0x2f

    .line 47
    .line 48
    :try_start_2
    sget-object v11, Lׅ/rl1;->A:[Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_7

    .line 49
    .line 50
    move-object/from16 v16, v13

    .line 51
    .line 52
    const/4 v13, 0x0

    .line 53
    const/16 v17, 0x2f

    .line 54
    .line 55
    const/4 v14, 0x0

    .line 56
    const/16 v18, 0x1

    .line 57
    .line 58
    const/4 v12, 0x0

    .line 59
    move-object/from16 v15, v16

    .line 60
    .line 61
    const/4 v7, 0x1

    .line 62
    :try_start_3
    invoke-virtual/range {v9 .. v14}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 63
    .line 64
    .line 65
    move-result-object v11
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_6

    .line 66
    if-eqz v11, :cond_0

    .line 67
    .line 68
    :try_start_4
    invoke-interface {v11}, Landroid/database/Cursor;->moveToNext()Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_0

    .line 73
    .line 74
    invoke-interface {v11, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v12
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 78
    :try_start_5
    invoke-interface {v11, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 79
    .line 80
    .line 81
    move-result v13
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 82
    const/4 v0, 0x2

    .line 83
    :try_start_6
    invoke-interface {v11, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 84
    .line 85
    .line 86
    move-result v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 87
    move-object v14, v12

    .line 88
    move v12, v0

    .line 89
    goto :goto_3

    .line 90
    :catchall_0
    move-exception v0

    .line 91
    move-object v14, v12

    .line 92
    :goto_0
    move-object v12, v0

    .line 93
    goto :goto_1

    .line 94
    :catchall_1
    move-exception v0

    .line 95
    move-object v14, v12

    .line 96
    const/4 v13, 0x0

    .line 97
    goto :goto_0

    .line 98
    :catchall_2
    move-exception v0

    .line 99
    move-object v12, v0

    .line 100
    const/4 v13, 0x0

    .line 101
    const/4 v14, 0x0

    .line 102
    :goto_1
    :try_start_7
    invoke-interface {v11}, Landroid/database/Cursor;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 103
    .line 104
    .line 105
    goto :goto_2

    .line 106
    :catchall_3
    move-exception v0

    .line 107
    :try_start_8
    invoke-virtual {v12, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 108
    .line 109
    .line 110
    :goto_2
    throw v12
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 111
    :catchall_4
    move-exception v0

    .line 112
    const/4 v12, 0x0

    .line 113
    goto :goto_5

    .line 114
    :cond_0
    const/4 v12, 0x0

    .line 115
    const/4 v13, 0x0

    .line 116
    const/4 v14, 0x0

    .line 117
    :goto_3
    if-eqz v11, :cond_2

    .line 118
    .line 119
    :try_start_9
    invoke-interface {v11}, Landroid/database/Cursor;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 120
    .line 121
    .line 122
    goto :goto_7

    .line 123
    :catchall_5
    move-exception v0

    .line 124
    goto :goto_5

    .line 125
    :catchall_6
    move-exception v0

    .line 126
    :goto_4
    const/4 v12, 0x0

    .line 127
    const/4 v13, 0x0

    .line 128
    const/4 v14, 0x0

    .line 129
    goto :goto_5

    .line 130
    :catchall_7
    move-exception v0

    .line 131
    move-object v15, v13

    .line 132
    const/4 v7, 0x1

    .line 133
    goto :goto_4

    .line 134
    :goto_5
    :try_start_a
    invoke-static {v5, v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_8

    .line 135
    .line 136
    .line 137
    goto :goto_7

    .line 138
    :catchall_8
    move-exception v0

    .line 139
    move v8, v13

    .line 140
    :goto_6
    const/4 v7, 0x0

    .line 141
    goto/16 :goto_28

    .line 142
    .line 143
    :cond_1
    move-object v15, v13

    .line 144
    const/4 v7, 0x1

    .line 145
    const/4 v12, 0x0

    .line 146
    const/4 v13, 0x0

    .line 147
    const/4 v14, 0x0

    .line 148
    :cond_2
    :goto_7
    :try_start_b
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_15

    .line 149
    .line 150
    const/16 v11, 0x1d

    .line 151
    .line 152
    if-lt v0, v11, :cond_4

    .line 153
    .line 154
    :try_start_c
    invoke-virtual/range {p0 .. p2}, Lׅ/sl1;->х(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    if-eqz v0, :cond_4

    .line 159
    .line 160
    invoke-virtual {v0, v10}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v11
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_f

    .line 164
    if-nez v11, :cond_4

    .line 165
    .line 166
    :try_start_d
    invoke-static {v9, v0, v10}, Landroid/provider/DocumentsContract;->isChildDocument(Landroid/content/ContentResolver;Landroid/net/Uri;Landroid/net/Uri;)Z

    .line 167
    .line 168
    .line 169
    move-result v10

    .line 170
    if-eqz v10, :cond_4

    .line 171
    .line 172
    sget-object v11, Lׅ/rl1;->А:[Ljava/lang/String;
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_d

    .line 173
    .line 174
    move v10, v13

    .line 175
    const/4 v13, 0x0

    .line 176
    move-object/from16 v18, v14

    .line 177
    .line 178
    const/4 v14, 0x0

    .line 179
    move/from16 v20, v12

    .line 180
    .line 181
    const/4 v12, 0x0

    .line 182
    move/from16 v22, v10

    .line 183
    .line 184
    move/from16 v7, v20

    .line 185
    .line 186
    move-object v10, v0

    .line 187
    :try_start_e
    invoke-virtual/range {v9 .. v14}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 188
    .line 189
    .line 190
    move-result-object v10
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_b

    .line 191
    if-eqz v10, :cond_3

    .line 192
    .line 193
    :try_start_f
    invoke-interface {v10}, Landroid/database/Cursor;->moveToNext()Z

    .line 194
    .line 195
    .line 196
    move-result v0

    .line 197
    if-eqz v0, :cond_3

    .line 198
    .line 199
    invoke-interface {v10, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_9

    .line 203
    move-object v11, v0

    .line 204
    goto :goto_a

    .line 205
    :catchall_9
    move-exception v0

    .line 206
    move-object v11, v0

    .line 207
    :try_start_10
    invoke-interface {v10}, Landroid/database/Cursor;->close()V
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_a

    .line 208
    .line 209
    .line 210
    goto :goto_8

    .line 211
    :catchall_a
    move-exception v0

    .line 212
    :try_start_11
    invoke-virtual {v11, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 213
    .line 214
    .line 215
    :goto_8
    throw v11
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_b

    .line 216
    :catchall_b
    move-exception v0

    .line 217
    :goto_9
    const/4 v11, 0x0

    .line 218
    goto :goto_b

    .line 219
    :cond_3
    const/4 v11, 0x0

    .line 220
    :goto_a
    if-eqz v10, :cond_5

    .line 221
    .line 222
    :try_start_12
    invoke-interface {v10}, Landroid/database/Cursor;->close()V
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_c

    .line 223
    .line 224
    .line 225
    goto :goto_e

    .line 226
    :catchall_c
    move-exception v0

    .line 227
    goto :goto_b

    .line 228
    :catchall_d
    move-exception v0

    .line 229
    move v7, v12

    .line 230
    move/from16 v22, v13

    .line 231
    .line 232
    move-object/from16 v18, v14

    .line 233
    .line 234
    goto :goto_9

    .line 235
    :cond_4
    move v7, v12

    .line 236
    move/from16 v22, v13

    .line 237
    .line 238
    move-object/from16 v18, v14

    .line 239
    .line 240
    goto :goto_d

    .line 241
    :goto_b
    :try_start_13
    invoke-static {v5, v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_e

    .line 242
    .line 243
    .line 244
    goto :goto_e

    .line 245
    :catchall_e
    move-exception v0

    .line 246
    move v12, v7

    .line 247
    :goto_c
    move/from16 v8, v22

    .line 248
    .line 249
    goto :goto_6

    .line 250
    :catchall_f
    move-exception v0

    .line 251
    move v7, v12

    .line 252
    move/from16 v22, v13

    .line 253
    .line 254
    goto :goto_c

    .line 255
    :goto_d
    const/4 v11, 0x0

    .line 256
    :cond_5
    :goto_e
    :try_start_14
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    invoke-virtual {v0, v15, v8}, Landroid/content/pm/PackageManager;->resolveContentProvider(Ljava/lang/String;I)Landroid/content/pm/ProviderInfo;

    .line 261
    .line 262
    .line 263
    move-result-object v0
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_14

    .line 264
    if-eqz v0, :cond_8

    .line 265
    .line 266
    :try_start_15
    iget v10, v0, Landroid/content/pm/ProviderInfo;->labelRes:I

    .line 267
    .line 268
    if-eqz v10, :cond_6

    .line 269
    .line 270
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 271
    .line 272
    .line 273
    move-result-object v10

    .line 274
    iget-object v12, v0, Landroid/content/pm/ProviderInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 275
    .line 276
    invoke-virtual {v10, v12}, Landroid/content/pm/PackageManager;->getResourcesForApplication(Landroid/content/pm/ApplicationInfo;)Landroid/content/res/Resources;

    .line 277
    .line 278
    .line 279
    move-result-object v10

    .line 280
    iget v12, v0, Landroid/content/pm/ProviderInfo;->labelRes:I

    .line 281
    .line 282
    invoke-virtual {v10, v12}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v10

    .line 286
    invoke-static {v10}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 287
    .line 288
    .line 289
    move-result v12
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_e

    .line 290
    if-nez v12, :cond_6

    .line 291
    .line 292
    goto :goto_f

    .line 293
    :cond_6
    const/4 v10, 0x0

    .line 294
    :goto_f
    :try_start_16
    invoke-static {v10}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 295
    .line 296
    .line 297
    move-result v12

    .line 298
    if-eqz v12, :cond_7

    .line 299
    .line 300
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 301
    .line 302
    .line 303
    move-result-object v12

    .line 304
    iget-object v13, v0, Landroid/content/pm/ProviderInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 305
    .line 306
    invoke-virtual {v12, v13}, Landroid/content/pm/PackageManager;->getApplicationLabel(Landroid/content/pm/ApplicationInfo;)Ljava/lang/CharSequence;

    .line 307
    .line 308
    .line 309
    move-result-object v12

    .line 310
    invoke-interface {v12}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v12

    .line 314
    invoke-static {v12}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 315
    .line 316
    .line 317
    move-result v13

    .line 318
    if-eqz v13, :cond_9

    .line 319
    .line 320
    iget-object v0, v0, Landroid/content/pm/ProviderInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 321
    .line 322
    iget-object v0, v0, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_10

    .line 323
    .line 324
    move-object v12, v0

    .line 325
    goto :goto_11

    .line 326
    :catchall_10
    move-exception v0

    .line 327
    move v12, v7

    .line 328
    move-object v7, v10

    .line 329
    :goto_10
    move/from16 v8, v22

    .line 330
    .line 331
    goto/16 :goto_28

    .line 332
    .line 333
    :cond_7
    move-object v12, v10

    .line 334
    goto :goto_11

    .line 335
    :cond_8
    const/4 v12, 0x0

    .line 336
    :cond_9
    :goto_11
    :try_start_17
    invoke-static {v11}, Lcom/auris/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 337
    .line 338
    .line 339
    move-result v0
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_13

    .line 340
    if-eqz v0, :cond_b

    .line 341
    .line 342
    :try_start_18
    invoke-static {v12}, Lcom/auris/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 343
    .line 344
    .line 345
    move-result v0

    .line 346
    if-eqz v0, :cond_a

    .line 347
    .line 348
    new-instance v0, Ljava/lang/StringBuilder;

    .line 349
    .line 350
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 351
    .line 352
    .line 353
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 354
    .line 355
    .line 356
    const-string v10, " / "

    .line 357
    .line 358
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 359
    .line 360
    .line 361
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 362
    .line 363
    .line 364
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v0
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_11

    .line 368
    move-object v12, v0

    .line 369
    goto :goto_12

    .line 370
    :catchall_11
    move-exception v0

    .line 371
    move-object v8, v12

    .line 372
    move v12, v7

    .line 373
    move-object v7, v8

    .line 374
    goto :goto_10

    .line 375
    :cond_a
    move-object v12, v11

    .line 376
    :cond_b
    :goto_12
    :try_start_19
    invoke-static/range {v18 .. v18}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 377
    .line 378
    .line 379
    move-result v0

    .line 380
    if-nez v0, :cond_c

    .line 381
    .line 382
    new-instance v0, Lׅ/xx1;
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_13

    .line 383
    .line 384
    move-object/from16 v14, v18

    .line 385
    .line 386
    move/from16 v10, v22

    .line 387
    .line 388
    :try_start_1a
    invoke-direct {v0, v10, v14, v7, v12}, Lׅ/xx1;-><init>(ILjava/lang/String;ILjava/lang/String;)V
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_12

    .line 389
    .line 390
    .line 391
    return-object v0

    .line 392
    :catchall_12
    move-exception v0

    .line 393
    :goto_13
    move-object v8, v12

    .line 394
    move v12, v7

    .line 395
    move-object v7, v8

    .line 396
    move v8, v10

    .line 397
    goto/16 :goto_28

    .line 398
    .line 399
    :catchall_13
    move-exception v0

    .line 400
    move/from16 v10, v22

    .line 401
    .line 402
    goto :goto_13

    .line 403
    :cond_c
    move/from16 v10, v22

    .line 404
    .line 405
    move v13, v10

    .line 406
    move-object v0, v12

    .line 407
    move v12, v7

    .line 408
    goto :goto_16

    .line 409
    :catchall_14
    move-exception v0

    .line 410
    move/from16 v10, v22

    .line 411
    .line 412
    move v12, v7

    .line 413
    :goto_14
    move v8, v10

    .line 414
    goto/16 :goto_6

    .line 415
    .line 416
    :catchall_15
    move-exception v0

    .line 417
    move v7, v12

    .line 418
    move v10, v13

    .line 419
    goto :goto_14

    .line 420
    :catchall_16
    move-exception v0

    .line 421
    const/4 v7, 0x0

    .line 422
    :goto_15
    const/4 v12, 0x0

    .line 423
    goto/16 :goto_28

    .line 424
    .line 425
    :cond_d
    const/4 v0, 0x0

    .line 426
    const/4 v12, 0x0

    .line 427
    const/4 v13, 0x0

    .line 428
    :goto_16
    move-object v7, v0

    .line 429
    const/4 v0, 0x0

    .line 430
    const/4 v15, -0x1

    .line 431
    goto/16 :goto_17

    .line 432
    .line 433
    :cond_e
    :try_start_1b
    invoke-static {v2}, Lׅ/rl1;->f(Ljava/lang/String;)Z

    .line 434
    .line 435
    .line 436
    move-result v7
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_21

    .line 437
    if-eqz v7, :cond_f

    .line 438
    .line 439
    :try_start_1c
    invoke-static {v2}, Lׅ/uh;->D(Ljava/lang/String;)Ljava/lang/String;

    .line 440
    .line 441
    .line 442
    move-result-object v0

    .line 443
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 444
    .line 445
    .line 446
    move-result v15
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_16

    .line 447
    const/4 v7, 0x0

    .line 448
    const/4 v12, 0x0

    .line 449
    const/4 v13, 0x0

    .line 450
    goto/16 :goto_17

    .line 451
    .line 452
    :cond_f
    :try_start_1d
    const-string v7, "/storage/"

    .line 453
    .line 454
    invoke-virtual {v2, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 455
    .line 456
    .line 457
    move-result v7
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_21

    .line 458
    if-eqz v7, :cond_29

    .line 459
    .line 460
    :try_start_1e
    const-string v7, "emulated/"

    .line 461
    .line 462
    const/16 v10, 0x9

    .line 463
    .line 464
    invoke-virtual {v2, v10, v7, v8, v10}, Ljava/lang/String;->regionMatches(ILjava/lang/String;II)Z

    .line 465
    .line 466
    .line 467
    move-result v7
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_1f

    .line 468
    const/16 v11, 0x12

    .line 469
    .line 470
    if-eqz v7, :cond_13

    .line 471
    .line 472
    :try_start_1f
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 473
    .line 474
    .line 475
    move-result v1

    .line 476
    if-le v1, v11, :cond_12

    .line 477
    .line 478
    invoke-virtual {v2, v11}, Ljava/lang/String;->charAt(I)C

    .line 479
    .line 480
    .line 481
    move-result v1

    .line 482
    invoke-static {v1}, Ljava/lang/Character;->isDigit(C)Z

    .line 483
    .line 484
    .line 485
    move-result v1

    .line 486
    if-eqz v1, :cond_12

    .line 487
    .line 488
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 489
    .line 490
    .line 491
    move-result v1

    .line 492
    const/16 v3, 0x13

    .line 493
    .line 494
    if-eq v3, v1, :cond_10

    .line 495
    .line 496
    invoke-virtual {v2, v3}, Ljava/lang/String;->charAt(I)C

    .line 497
    .line 498
    .line 499
    move-result v1

    .line 500
    const/16 v14, 0x2f

    .line 501
    .line 502
    if-ne v1, v14, :cond_12

    .line 503
    .line 504
    :cond_10
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 505
    .line 506
    .line 507
    move-result v1

    .line 508
    const/16 v3, 0x14

    .line 509
    .line 510
    if-le v1, v3, :cond_11

    .line 511
    .line 512
    new-instance v1, Lׅ/xx1;

    .line 513
    .line 514
    invoke-static {v2}, Lׅ/uh;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 515
    .line 516
    .line 517
    move-result-object v3

    .line 518
    invoke-direct {v1, v8, v3, v8, v0}, Lׅ/xx1;-><init>(ILjava/lang/String;ILjava/lang/String;)V

    .line 519
    .line 520
    .line 521
    return-object v1

    .line 522
    :cond_11
    new-instance v1, Lׅ/xx1;

    .line 523
    .line 524
    const/4 v3, 0x0

    .line 525
    invoke-direct {v1, v8, v0, v8, v3}, Lׅ/xx1;-><init>(ILjava/lang/String;ILjava/lang/String;)V

    .line 526
    .line 527
    .line 528
    return-object v1

    .line 529
    :cond_12
    new-instance v0, Lׅ/xx1;

    .line 530
    .line 531
    invoke-static {v2}, Lׅ/uh;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 532
    .line 533
    .line 534
    move-result-object v1

    .line 535
    const/4 v3, 0x0

    .line 536
    invoke-direct {v0, v8, v1, v8, v3}, Lׅ/xx1;-><init>(ILjava/lang/String;ILjava/lang/String;)V
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_16

    .line 537
    .line 538
    .line 539
    return-object v0

    .line 540
    :cond_13
    const/16 v14, 0x2f

    .line 541
    .line 542
    :try_start_20
    invoke-virtual {v2, v14, v10}, Ljava/lang/String;->indexOf(II)I

    .line 543
    .line 544
    .line 545
    move-result v0
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_1f

    .line 546
    const/4 v7, -0x1

    .line 547
    if-ne v0, v7, :cond_14

    .line 548
    .line 549
    :try_start_21
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 550
    .line 551
    .line 552
    move-result v0
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_16

    .line 553
    :cond_14
    add-int/lit8 v7, v0, -0x9

    .line 554
    .line 555
    if-ne v7, v10, :cond_27

    .line 556
    .line 557
    const/16 v7, 0xd

    .line 558
    .line 559
    :try_start_22
    invoke-virtual {v2, v7}, Ljava/lang/String;->charAt(I)C

    .line 560
    .line 561
    .line 562
    move-result v7

    .line 563
    const/16 v12, 0x2d

    .line 564
    .line 565
    if-ne v7, v12, :cond_27

    .line 566
    .line 567
    invoke-virtual {v2, v10, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 568
    .line 569
    .line 570
    move-result-object v0
    :try_end_22
    .catchall {:try_start_22 .. :try_end_22} :catchall_1d

    .line 571
    const/4 v7, 0x0

    .line 572
    const/4 v12, 0x0

    .line 573
    const/4 v13, 0x0

    .line 574
    const/16 v15, 0x12

    .line 575
    .line 576
    :goto_17
    :try_start_23
    invoke-static {v0}, Lcom/auris/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 577
    .line 578
    .line 579
    move-result v10

    .line 580
    if-eqz v10, :cond_26

    .line 581
    .line 582
    const-string v10, "primary"

    .line 583
    .line 584
    invoke-virtual {v10, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 585
    .line 586
    .line 587
    move-result v10
    :try_end_23
    .catchall {:try_start_23 .. :try_end_23} :catchall_1a

    .line 588
    if-eqz v10, :cond_18

    .line 589
    .line 590
    :try_start_24
    sget-boolean v0, Lׅ/s41;->X:Z

    .line 591
    .line 592
    if-nez v0, :cond_16

    .line 593
    .line 594
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 595
    .line 596
    const/16 v1, 0x21

    .line 597
    .line 598
    if-lt v0, v1, :cond_15

    .line 599
    .line 600
    goto :goto_18

    .line 601
    :cond_15
    const-string v0, "bluetooth_name"

    .line 602
    .line 603
    invoke-static {v9, v0}, Landroid/provider/Settings$Secure;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    .line 604
    .line 605
    .line 606
    move-result-object v0

    .line 607
    goto :goto_1a

    .line 608
    :catchall_17
    move-exception v0

    .line 609
    goto :goto_19

    .line 610
    :cond_16
    :goto_18
    sget-object v0, Landroid/os/Build;->MODEL:Ljava/lang/String;
    :try_end_24
    .catchall {:try_start_24 .. :try_end_24} :catchall_17

    .line 611
    .line 612
    goto :goto_1a

    .line 613
    :goto_19
    :try_start_25
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 614
    .line 615
    .line 616
    move-result-object v0

    .line 617
    invoke-static {v5, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 618
    .line 619
    .line 620
    const/4 v0, 0x0

    .line 621
    :goto_1a
    invoke-static {v0}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 622
    .line 623
    .line 624
    move-result v1

    .line 625
    if-eqz v1, :cond_17

    .line 626
    .line 627
    sget-object v0, Landroid/os/Build;->MODEL:Ljava/lang/String;
    :try_end_25
    .catchall {:try_start_25 .. :try_end_25} :catchall_18

    .line 628
    .line 629
    :cond_17
    move-object v1, v7

    .line 630
    move-object v7, v0

    .line 631
    goto/16 :goto_22

    .line 632
    .line 633
    :catchall_18
    move-exception v0

    .line 634
    :goto_1b
    move v8, v13

    .line 635
    goto/16 :goto_28

    .line 636
    .line 637
    :cond_18
    :try_start_26
    const-string v9, "storage"

    .line 638
    .line 639
    invoke-virtual {v1, v9}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 640
    .line 641
    .line 642
    move-result-object v9

    .line 643
    check-cast v9, Landroid/os/storage/StorageManager;

    .line 644
    .line 645
    sget v10, Landroid/os/Build$VERSION;->SDK_INT:I
    :try_end_26
    .catchall {:try_start_26 .. :try_end_26} :catchall_1a

    .line 646
    .line 647
    const/16 v11, 0x17

    .line 648
    .line 649
    const-string v14, "getDescription"

    .line 650
    .line 651
    const/16 v18, 0x0

    .line 652
    .line 653
    const-class v8, Landroid/os/storage/StorageManager;

    .line 654
    .line 655
    if-lt v10, v11, :cond_1b

    .line 656
    .line 657
    const/4 v10, 0x1

    .line 658
    :try_start_27
    new-array v1, v10, [Ljava/lang/Class;

    .line 659
    .line 660
    aput-object v3, v1, v18
    :try_end_27
    .catchall {:try_start_27 .. :try_end_27} :catchall_1b

    .line 661
    .line 662
    :try_start_28
    invoke-virtual {v8, v4, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 663
    .line 664
    .line 665
    move-result-object v1
    :try_end_28
    .catchall {:try_start_28 .. :try_end_28} :catchall_1a

    .line 666
    :try_start_29
    new-array v11, v10, [Ljava/lang/Object;

    .line 667
    .line 668
    aput-object v0, v11, v18
    :try_end_29
    .catchall {:try_start_29 .. :try_end_29} :catchall_1b

    .line 669
    .line 670
    :try_start_2a
    invoke-virtual {v1, v9, v11}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 671
    .line 672
    .line 673
    move-result-object v1
    :try_end_2a
    .catchall {:try_start_2a .. :try_end_2a} :catchall_1a

    .line 674
    const-string v10, "android.os.storage.VolumeInfo"

    .line 675
    .line 676
    if-eqz v1, :cond_19

    .line 677
    .line 678
    :try_start_2b
    invoke-static {v10}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 679
    .line 680
    .line 681
    move-result-object v11

    .line 682
    move-object/from16 p1, v1

    .line 683
    .line 684
    const-string v1, "getBestVolumeDescription"
    :try_end_2b
    .catchall {:try_start_2b .. :try_end_2b} :catchall_1a

    .line 685
    .line 686
    move-object/from16 v19, v3

    .line 687
    .line 688
    move-object/from16 p3, v7

    .line 689
    .line 690
    const/4 v3, 0x1

    .line 691
    :try_start_2c
    new-array v7, v3, [Ljava/lang/Class;

    .line 692
    .line 693
    aput-object v11, v7, v18

    .line 694
    .line 695
    invoke-virtual {v8, v1, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 696
    .line 697
    .line 698
    move-result-object v1

    .line 699
    new-array v7, v3, [Ljava/lang/Object;

    .line 700
    .line 701
    aput-object p1, v7, v18

    .line 702
    .line 703
    invoke-virtual {v1, v9, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 704
    .line 705
    .line 706
    move-result-object v1

    .line 707
    check-cast v1, Ljava/lang/String;

    .line 708
    .line 709
    invoke-static {v1}, Lcom/auris/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 710
    .line 711
    .line 712
    :goto_1c
    const/4 v3, 0x1

    .line 713
    goto :goto_1e

    .line 714
    :catchall_19
    move-exception v0

    .line 715
    :goto_1d
    move-object/from16 v7, p3

    .line 716
    .line 717
    goto :goto_1b

    .line 718
    :catchall_1a
    move-exception v0

    .line 719
    move-object/from16 p3, v7

    .line 720
    .line 721
    goto :goto_1b

    .line 722
    :cond_19
    move-object/from16 v19, v3

    .line 723
    .line 724
    move-object/from16 p3, v7

    .line 725
    .line 726
    const/4 v1, 0x0

    .line 727
    goto :goto_1c

    .line 728
    :goto_1e
    new-array v7, v3, [Ljava/lang/Class;

    .line 729
    .line 730
    aput-object v19, v7, v18

    .line 731
    .line 732
    invoke-virtual {v8, v4, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 733
    .line 734
    .line 735
    move-result-object v4

    .line 736
    new-array v7, v3, [Ljava/lang/Object;

    .line 737
    .line 738
    aput-object v0, v7, v18

    .line 739
    .line 740
    invoke-virtual {v4, v9, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 741
    .line 742
    .line 743
    move-result-object v0

    .line 744
    if-eqz v0, :cond_1a

    .line 745
    .line 746
    invoke-static {v10}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 747
    .line 748
    .line 749
    move-result-object v3

    .line 750
    const-string v4, "getDisk"

    .line 751
    .line 752
    const/4 v7, 0x0

    .line 753
    invoke-virtual {v3, v4, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 754
    .line 755
    .line 756
    move-result-object v3

    .line 757
    invoke-virtual {v3, v0, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 758
    .line 759
    .line 760
    move-result-object v0

    .line 761
    if-eqz v0, :cond_1a

    .line 762
    .line 763
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 764
    .line 765
    .line 766
    move-result-object v3

    .line 767
    invoke-virtual {v3, v14, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 768
    .line 769
    .line 770
    move-result-object v3

    .line 771
    invoke-virtual {v3, v0, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 772
    .line 773
    .line 774
    move-result-object v0

    .line 775
    check-cast v0, Ljava/lang/String;

    .line 776
    .line 777
    invoke-static {v0}, Lcom/auris/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 778
    .line 779
    .line 780
    move-result v3

    .line 781
    if-eqz v3, :cond_1a

    .line 782
    .line 783
    invoke-static {v0, v1}, Lcom/auris/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 784
    .line 785
    .line 786
    move-result v3

    .line 787
    if-nez v3, :cond_1a

    .line 788
    .line 789
    move-object v7, v0

    .line 790
    goto :goto_1f

    .line 791
    :cond_1a
    move-object/from16 v7, p3

    .line 792
    .line 793
    :goto_1f
    move-object/from16 v23, v7

    .line 794
    .line 795
    move-object v7, v1

    .line 796
    move-object/from16 v1, v23

    .line 797
    .line 798
    goto/16 :goto_22

    .line 799
    .line 800
    :catchall_1b
    move-exception v0

    .line 801
    move-object/from16 p3, v7

    .line 802
    .line 803
    goto :goto_1d

    .line 804
    :cond_1b
    move-object/from16 p3, v7

    .line 805
    .line 806
    const-string v3, "getVolumeList"

    .line 807
    .line 808
    const/4 v7, 0x0

    .line 809
    invoke-virtual {v8, v3, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 810
    .line 811
    .line 812
    move-result-object v3

    .line 813
    invoke-virtual {v3, v9, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 814
    .line 815
    .line 816
    move-result-object v3

    .line 817
    check-cast v3, [Ljava/lang/Object;

    .line 818
    .line 819
    const-string v4, "android.os.storage.StorageVolume"

    .line 820
    .line 821
    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 822
    .line 823
    .line 824
    move-result-object v4

    .line 825
    const/4 v7, 0x1

    .line 826
    new-array v8, v7, [Ljava/lang/Class;

    .line 827
    .line 828
    const-class v7, Landroid/content/Context;

    .line 829
    .line 830
    aput-object v7, v8, v18

    .line 831
    .line 832
    invoke-virtual {v4, v14, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 833
    .line 834
    .line 835
    move-result-object v7

    .line 836
    const-string v8, "getUuid"

    .line 837
    .line 838
    const/4 v9, 0x0

    .line 839
    invoke-virtual {v4, v8, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 840
    .line 841
    .line 842
    move-result-object v8

    .line 843
    const-string v10, "getUserLabel"

    .line 844
    .line 845
    invoke-virtual {v4, v10, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 846
    .line 847
    .line 848
    move-result-object v4

    .line 849
    if-eqz v3, :cond_21

    .line 850
    .line 851
    array-length v10, v3

    .line 852
    const/4 v11, 0x0

    .line 853
    :goto_20
    if-ge v11, v10, :cond_21

    .line 854
    .line 855
    aget-object v14, v3, v11

    .line 856
    .line 857
    if-eqz v14, :cond_20

    .line 858
    .line 859
    invoke-virtual {v8, v14, v9}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 860
    .line 861
    .line 862
    move-result-object v16

    .line 863
    move-object/from16 v9, v16

    .line 864
    .line 865
    check-cast v9, Ljava/lang/String;

    .line 866
    .line 867
    invoke-static {v9, v0}, Lcom/auris/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 868
    .line 869
    .line 870
    move-result v9

    .line 871
    if-eqz v9, :cond_1f

    .line 872
    .line 873
    const/4 v9, 0x0

    .line 874
    invoke-virtual {v4, v14, v9}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 875
    .line 876
    .line 877
    move-result-object v0

    .line 878
    check-cast v0, Ljava/lang/String;

    .line 879
    .line 880
    const/4 v3, 0x1

    .line 881
    new-array v4, v3, [Ljava/lang/Object;

    .line 882
    .line 883
    aput-object v1, v4, v18

    .line 884
    .line 885
    invoke-virtual {v7, v14, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 886
    .line 887
    .line 888
    move-result-object v1

    .line 889
    check-cast v1, Ljava/lang/String;

    .line 890
    .line 891
    invoke-static {v0}, Lcom/auris/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 892
    .line 893
    .line 894
    move-result v3

    .line 895
    if-eqz v3, :cond_1c

    .line 896
    .line 897
    move-object v7, v0

    .line 898
    goto :goto_21

    .line 899
    :cond_1c
    invoke-static {v1}, Lcom/auris/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 900
    .line 901
    .line 902
    move-result v0

    .line 903
    if-eqz v0, :cond_1d

    .line 904
    .line 905
    move-object v7, v1

    .line 906
    goto :goto_21

    .line 907
    :cond_1d
    move-object v7, v9

    .line 908
    :goto_21
    invoke-static {v1}, Lcom/auris/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 909
    .line 910
    .line 911
    move-result v0

    .line 912
    if-eqz v0, :cond_1e

    .line 913
    .line 914
    invoke-static {v1, v7}, Lcom/auris/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 915
    .line 916
    .line 917
    move-result v0
    :try_end_2c
    .catchall {:try_start_2c .. :try_end_2c} :catchall_19

    .line 918
    if-nez v0, :cond_1e

    .line 919
    .line 920
    goto :goto_22

    .line 921
    :cond_1e
    move-object/from16 v1, p3

    .line 922
    .line 923
    goto :goto_22

    .line 924
    :cond_1f
    const/4 v9, 0x0

    .line 925
    :cond_20
    add-int/lit8 v11, v11, 0x1

    .line 926
    .line 927
    goto :goto_20

    .line 928
    :cond_21
    move-object/from16 v1, p3

    .line 929
    .line 930
    move-object v7, v9

    .line 931
    :goto_22
    if-eqz v7, :cond_25

    .line 932
    .line 933
    if-lez v15, :cond_24

    .line 934
    .line 935
    :try_start_2d
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 936
    .line 937
    .line 938
    move-result v0

    .line 939
    if-le v0, v15, :cond_22

    .line 940
    .line 941
    invoke-virtual {v2, v15}, Ljava/lang/String;->charAt(I)C

    .line 942
    .line 943
    .line 944
    move-result v0

    .line 945
    const/16 v14, 0x2f

    .line 946
    .line 947
    if-ne v0, v14, :cond_23

    .line 948
    .line 949
    goto :goto_23

    .line 950
    :catchall_1c
    move-exception v0

    .line 951
    move-object v7, v1

    .line 952
    goto/16 :goto_1b

    .line 953
    .line 954
    :cond_22
    :goto_23
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 955
    .line 956
    .line 957
    move-result v0

    .line 958
    const/16 v21, 0x1

    .line 959
    .line 960
    add-int/lit8 v15, v15, 0x1

    .line 961
    .line 962
    if-le v0, v15, :cond_24

    .line 963
    .line 964
    :cond_23
    invoke-static {v2}, Lׅ/uh;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 965
    .line 966
    .line 967
    move-result-object v0

    .line 968
    invoke-static {v0}, Lׅ/uh;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 969
    .line 970
    .line 971
    move-result-object v0

    .line 972
    new-instance v3, Lׅ/xx1;

    .line 973
    .line 974
    invoke-direct {v3, v13, v0, v12, v7}, Lׅ/xx1;-><init>(ILjava/lang/String;ILjava/lang/String;)V

    .line 975
    .line 976
    .line 977
    return-object v3

    .line 978
    :cond_24
    new-instance v0, Lׅ/xx1;

    .line 979
    .line 980
    invoke-static {v7}, Lׅ/uh;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 981
    .line 982
    .line 983
    move-result-object v3

    .line 984
    invoke-direct {v0, v13, v3, v12, v1}, Lׅ/xx1;-><init>(ILjava/lang/String;ILjava/lang/String;)V
    :try_end_2d
    .catchall {:try_start_2d .. :try_end_2d} :catchall_1c

    .line 985
    .line 986
    .line 987
    return-object v0

    .line 988
    :cond_25
    move-object v7, v1

    .line 989
    goto :goto_29

    .line 990
    :cond_26
    move-object/from16 p3, v7

    .line 991
    .line 992
    goto :goto_29

    .line 993
    :catchall_1d
    move-exception v0

    .line 994
    const/4 v9, 0x0

    .line 995
    const/16 v18, 0x0

    .line 996
    .line 997
    :goto_24
    move-object v7, v9

    .line 998
    const/4 v8, 0x0

    .line 999
    goto/16 :goto_15

    .line 1000
    .line 1001
    :cond_27
    const/4 v9, 0x0

    .line 1002
    const/16 v18, 0x0

    .line 1003
    .line 1004
    :try_start_2e
    new-instance v0, Lׅ/xx1;

    .line 1005
    .line 1006
    invoke-static {v2}, Lׅ/uh;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 1007
    .line 1008
    .line 1009
    move-result-object v1

    .line 1010
    invoke-static {v1}, Lׅ/uh;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 1011
    .line 1012
    .line 1013
    move-result-object v1

    .line 1014
    invoke-static {v2}, Lׅ/uh;->z(Ljava/lang/String;)Ljava/lang/String;

    .line 1015
    .line 1016
    .line 1017
    move-result-object v3

    .line 1018
    if-eqz v3, :cond_28

    .line 1019
    .line 1020
    goto :goto_25

    .line 1021
    :cond_28
    move-object v3, v6

    .line 1022
    :goto_25
    invoke-static {v3}, Lׅ/uh;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 1023
    .line 1024
    .line 1025
    move-result-object v3

    .line 1026
    const/4 v4, 0x0

    .line 1027
    invoke-direct {v0, v4, v1, v4, v3}, Lׅ/xx1;-><init>(ILjava/lang/String;ILjava/lang/String;)V
    :try_end_2e
    .catchall {:try_start_2e .. :try_end_2e} :catchall_1e

    .line 1028
    .line 1029
    .line 1030
    return-object v0

    .line 1031
    :catchall_1e
    move-exception v0

    .line 1032
    goto :goto_24

    .line 1033
    :catchall_1f
    move-exception v0

    .line 1034
    :goto_26
    const/4 v9, 0x0

    .line 1035
    goto :goto_24

    .line 1036
    :cond_29
    const/4 v9, 0x0

    .line 1037
    :try_start_2f
    new-instance v0, Lׅ/xx1;

    .line 1038
    .line 1039
    invoke-static {v2}, Lׅ/uh;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 1040
    .line 1041
    .line 1042
    move-result-object v1

    .line 1043
    invoke-static {v1}, Lׅ/uh;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 1044
    .line 1045
    .line 1046
    move-result-object v1

    .line 1047
    invoke-static {v2}, Lׅ/uh;->z(Ljava/lang/String;)Ljava/lang/String;

    .line 1048
    .line 1049
    .line 1050
    move-result-object v3

    .line 1051
    if-eqz v3, :cond_2a

    .line 1052
    .line 1053
    goto :goto_27

    .line 1054
    :cond_2a
    move-object v3, v6

    .line 1055
    :goto_27
    invoke-static {v3}, Lׅ/uh;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 1056
    .line 1057
    .line 1058
    move-result-object v3
    :try_end_2f
    .catchall {:try_start_2f .. :try_end_2f} :catchall_20

    .line 1059
    const/4 v4, 0x0

    .line 1060
    :try_start_30
    invoke-direct {v0, v4, v1, v4, v3}, Lׅ/xx1;-><init>(ILjava/lang/String;ILjava/lang/String;)V
    :try_end_30
    .catchall {:try_start_30 .. :try_end_30} :catchall_1e

    .line 1061
    .line 1062
    .line 1063
    return-object v0

    .line 1064
    :catchall_20
    move-exception v0

    .line 1065
    const/4 v4, 0x0

    .line 1066
    goto :goto_24

    .line 1067
    :catchall_21
    move-exception v0

    .line 1068
    const/4 v4, 0x0

    .line 1069
    goto :goto_26

    .line 1070
    :goto_28
    invoke-static {v5, v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1071
    .line 1072
    .line 1073
    move v13, v8

    .line 1074
    :goto_29
    new-instance v0, Lׅ/xx1;

    .line 1075
    .line 1076
    invoke-static {v2}, Lׅ/uh;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 1077
    .line 1078
    .line 1079
    move-result-object v1

    .line 1080
    invoke-direct {v0, v13, v1, v12, v7}, Lׅ/xx1;-><init>(ILjava/lang/String;ILjava/lang/String;)V

    .line 1081
    .line 1082
    .line 1083
    return-object v0
.end method

.method public final y(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;
    .locals 6

    .line 1
    invoke-virtual {p0, p1, p2}, Lׅ/sl1;->К(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    const/4 p2, 0x0

    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_0
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v2, Lׅ/rl1;->А:[Ljava/lang/String;

    .line 14
    .line 15
    const/4 v4, 0x0

    .line 16
    const/4 v5, 0x0

    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-virtual/range {v0 .. v5}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    if-eqz p1, :cond_2

    .line 23
    .line 24
    invoke-interface {p1}, Landroid/database/Cursor;->moveToNext()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    goto :goto_0

    .line 36
    :catchall_0
    move-exception v0

    .line 37
    move-object p1, v0

    .line 38
    goto :goto_2

    .line 39
    :cond_1
    :goto_0
    invoke-interface {p1}, Landroid/database/Cursor;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    .line 41
    .line 42
    :cond_2
    :goto_1
    return-object p2

    .line 43
    :goto_2
    const-string v0, "SAFUtilsContext"

    .line 44
    .line 45
    const-string v1, ""

    .line 46
    .line 47
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 48
    .line 49
    .line 50
    return-object p2
.end method

.method public final А(Landroid/content/Context;Ljava/lang/String;)Lׅ/g4;
    .locals 3

    .line 1
    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 2
    .line 3
    invoke-virtual {p2, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p0, p1}, Lׅ/sl1;->A(Landroid/content/Context;)Lׅ/oy;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p2}, Lׅ/rl1;->g(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    :goto_0
    iget v0, p1, Lׅ/oy;->A:I

    .line 19
    .line 20
    if-ge v1, v0, :cond_4

    .line 21
    .line 22
    iget-object v0, p1, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, [Lׅ/g4;

    .line 25
    .line 26
    aget-object v0, v0, v1

    .line 27
    .line 28
    iget-object v2, v0, Lׅ/g4;->X:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {p2, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_0

    .line 35
    .line 36
    return-object v0

    .line 37
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    invoke-static {p2}, Lׅ/rl1;->e(Ljava/lang/String;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    :goto_1
    iget v0, p1, Lׅ/oy;->A:I

    .line 48
    .line 49
    if-ge v1, v0, :cond_4

    .line 50
    .line 51
    iget-object v0, p1, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v0, [Lׅ/g4;

    .line 54
    .line 55
    aget-object v0, v0, v1

    .line 56
    .line 57
    iget-object v2, v0, Lׅ/g4;->х:Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-lez v2, :cond_3

    .line 64
    .line 65
    iget-object v2, v0, Lׅ/g4;->х:Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {p2, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    if-eqz v2, :cond_3

    .line 72
    .line 73
    return-object v0

    .line 74
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_4
    :goto_2
    const/4 p1, 0x0

    .line 78
    return-object p1
.end method

.method public final К(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;
    .locals 3

    .line 1
    invoke-static {p2}, Lׅ/rl1;->e(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-static {v1, p2}, Lׅ/n12;->y(ILjava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const/4 v0, 0x2

    .line 13
    invoke-static {v0, p2}, Lׅ/n12;->y(ILjava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {p1}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_3

    .line 22
    .line 23
    const-string v1, "tree/"

    .line 24
    .line 25
    const-string v2, "/document/"

    .line 26
    .line 27
    invoke-static {v1, p1, v2}, Lׅ/fw1;->O(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {v0}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-nez v2, :cond_0

    .line 36
    .line 37
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    :goto_0
    new-instance p1, Landroid/net/Uri$Builder;

    .line 45
    .line 46
    invoke-direct {p1}, Landroid/net/Uri$Builder;-><init>()V

    .line 47
    .line 48
    .line 49
    const-string v0, "content"

    .line 50
    .line 51
    invoke-virtual {p1, v0}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-static {p2}, Lׅ/rl1;->К(Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    invoke-virtual {p1, p2}, Landroid/net/Uri$Builder;->authority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    invoke-virtual {p1, p2}, Landroid/net/Uri$Builder;->encodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    return-object p1

    .line 76
    :cond_1
    invoke-virtual {p0, p1, p2}, Lׅ/sl1;->А(Landroid/content/Context;Ljava/lang/String;)Lׅ/g4;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    if-eqz p1, :cond_2

    .line 81
    .line 82
    invoke-static {p2}, Lׅ/rl1;->k(Ljava/lang/String;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    iget-object p1, p1, Lׅ/g4;->В:Landroid/net/Uri;

    .line 87
    .line 88
    invoke-static {p1, p2}, Landroid/provider/DocumentsContract;->buildDocumentUriUsingTree(Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    return-object p1

    .line 93
    :cond_2
    sput-boolean v1, Lׅ/sl1;->x:Z

    .line 94
    .line 95
    sget p1, Lׅ/rl1;->Х:I

    .line 96
    .line 97
    add-int/2addr p1, v1

    .line 98
    sput p1, Lׅ/rl1;->Х:I

    .line 99
    .line 100
    const-string p1, "getDocUriForSAFPath FAIL !info safPath="

    .line 101
    .line 102
    invoke-virtual {p1, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    const-string p2, "SAFUtilsContext"

    .line 107
    .line 108
    invoke-static {p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 109
    .line 110
    .line 111
    :cond_3
    const/4 p1, 0x0

    .line 112
    return-object p1
.end method

.method public final Н(Landroid/content/Context;Landroid/net/Uri;Z)Landroid/content/ContentProviderClient;
    .locals 3

    .line 1
    invoke-virtual {p2}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    const/4 v0, 0x0

    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    return-object v0

    .line 9
    :cond_0
    iget-object v1, p0, Lׅ/sl1;->B:Ljava/util/HashMap;

    .line 10
    .line 11
    invoke-virtual {v1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    check-cast v2, Landroid/content/ContentProviderClient;

    .line 16
    .line 17
    if-eqz p3, :cond_3

    .line 18
    .line 19
    if-eqz v2, :cond_3

    .line 20
    .line 21
    instance-of p3, v2, Ljava/lang/AutoCloseable;

    .line 22
    .line 23
    if-eqz p3, :cond_1

    .line 24
    .line 25
    check-cast v2, Ljava/lang/AutoCloseable;

    .line 26
    .line 27
    invoke-interface {v2}, Ljava/lang/AutoCloseable;->close()V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    instance-of p3, v2, Ljava/util/concurrent/ExecutorService;

    .line 32
    .line 33
    if-eqz p3, :cond_2

    .line 34
    .line 35
    check-cast v2, Ljava/util/concurrent/ExecutorService;

    .line 36
    .line 37
    invoke-static {v2}, Lׅ/w60;->В(Ljava/util/concurrent/ExecutorService;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    invoke-virtual {v2}, Landroid/content/ContentProviderClient;->release()Z

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_3
    move-object v0, v2

    .line 46
    :goto_0
    if-nez v0, :cond_5

    .line 47
    .line 48
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p1, p2}, Landroid/content/ContentResolver;->acquireUnstableContentProviderClient(Ljava/lang/String;)Landroid/content/ContentProviderClient;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    if-eqz v0, :cond_4

    .line 57
    .line 58
    invoke-virtual {v1, p2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    .line 60
    .line 61
    return-object v0

    .line 62
    :catchall_0
    move-exception p1

    .line 63
    goto :goto_1

    .line 64
    :cond_4
    return-object v0

    .line 65
    :goto_1
    const-string p3, "auth="

    .line 66
    .line 67
    const-string v1, " "

    .line 68
    .line 69
    invoke-static {p3, p2, v1}, Lׅ/fw1;->O(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    const-string p2, "SAFUtilsContext"

    .line 85
    .line 86
    invoke-static {p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 87
    .line 88
    .line 89
    :cond_5
    return-object v0
.end method

.method public final Р(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/os/ParcelFileDescriptor;
    .locals 2

    .line 1
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_1

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p2, v0}, Ljava/lang/String;->charAt(I)C

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/16 v1, 0x2f

    .line 13
    .line 14
    if-eq v0, v1, :cond_1

    .line 15
    .line 16
    invoke-static {p2}, Lׅ/rl1;->c(Ljava/lang/String;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-static {p1, p2, p3, p4}, Lׅ/rl1;->i(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/os/ParcelFileDescriptor;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1

    .line 31
    :cond_0
    invoke-static {p2}, Lׅ/rl1;->f(Ljava/lang/String;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    invoke-virtual {p0, p1, p2, p3, p4}, Lׅ/sl1;->P(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/os/ParcelFileDescriptor;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    return-object p1

    .line 42
    :cond_1
    const/4 p1, 0x0

    .line 43
    return-object p1
.end method

.method public final Х(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;
    .locals 2

    .line 1
    invoke-static {p2}, Lׅ/rl1;->e(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-static {p1, p2}, Lׅ/n12;->y(ILjava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-static {p1}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    const-string v0, "tree/"

    .line 19
    .line 20
    invoke-static {v0, p1}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    new-instance v0, Landroid/net/Uri$Builder;

    .line 25
    .line 26
    invoke-direct {v0}, Landroid/net/Uri$Builder;-><init>()V

    .line 27
    .line 28
    .line 29
    const-string v1, "content"

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {p2}, Lׅ/rl1;->К(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-virtual {v0, p2}, Landroid/net/Uri$Builder;->authority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    invoke-virtual {p2, p1}, Landroid/net/Uri$Builder;->encodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    return-object p1

    .line 52
    :cond_0
    invoke-virtual {p0, p1, p2}, Lׅ/sl1;->А(Landroid/content/Context;Ljava/lang/String;)Lׅ/g4;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    if-eqz p1, :cond_1

    .line 57
    .line 58
    iget-object p1, p1, Lׅ/g4;->В:Landroid/net/Uri;

    .line 59
    .line 60
    return-object p1

    .line 61
    :cond_1
    const/4 p1, 0x0

    .line 62
    return-object p1
.end method

.method public final р(Landroid/content/Context;Ljava/lang/String;)Ljava/io/InputStream;
    .locals 2

    .line 1
    invoke-static {p2}, Lׅ/rl1;->f(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    const-string v0, "r"

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p0, p1, p2, v0, v1}, Lׅ/sl1;->P(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/os/ParcelFileDescriptor;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    new-instance p2, Landroid/os/ParcelFileDescriptor$AutoCloseInputStream;

    .line 17
    .line 18
    invoke-direct {p2, p1}, Landroid/os/ParcelFileDescriptor$AutoCloseInputStream;-><init>(Landroid/os/ParcelFileDescriptor;)V

    .line 19
    .line 20
    .line 21
    return-object p2

    .line 22
    :cond_0
    new-instance p1, Ljava/io/FileNotFoundException;

    .line 23
    .line 24
    invoke-direct {p1, p2}, Ljava/io/FileNotFoundException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p1

    .line 28
    :cond_1
    invoke-static {p2}, Lׅ/rl1;->c(Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1, p2}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    return-object p1

    .line 47
    :cond_2
    new-instance p1, Ljava/io/FileInputStream;

    .line 48
    .line 49
    invoke-direct {p1, p2}, Ljava/io/FileInputStream;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    return-object p1
.end method

.method public final у(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;
    .locals 5

    .line 1
    invoke-static {p2}, Lׅ/rl1;->f(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2}, Lׅ/sl1;->К(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    invoke-virtual {p0, p1, p2}, Lׅ/sl1;->А(Landroid/content/Context;Ljava/lang/String;)Lׅ/g4;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    const/4 v0, 0x0

    .line 17
    if-eqz p1, :cond_2

    .line 18
    .line 19
    iget-object v1, p1, Lׅ/g4;->А:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    invoke-virtual {p2, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-static {v2}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_1

    .line 34
    .line 35
    const-string p1, " path="

    .line 36
    .line 37
    const-string v3, " info.rootPath="

    .line 38
    .line 39
    const-string v4, "bad docPath="

    .line 40
    .line 41
    invoke-static {v4, v2, p1, p2, v3}, Lׅ/su0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    const-string p2, "SAFUtilsContext"

    .line 53
    .line 54
    invoke-static {p2, p1}, Lׅ/su0;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    return-object v0

    .line 58
    :cond_1
    iget-object p2, p1, Lׅ/g4;->В:Landroid/net/Uri;

    .line 59
    .line 60
    new-instance v0, Ljava/lang/StringBuilder;

    .line 61
    .line 62
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 63
    .line 64
    .line 65
    iget-object p1, p1, Lׅ/g4;->B:Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    const-string p1, ":"

    .line 71
    .line 72
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-static {p2, p1}, Landroid/provider/DocumentsContract;->buildDocumentUriUsingTree(Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-static {p1}, Landroid/provider/DocumentsContract;->getDocumentId(Landroid/net/Uri;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    return-object p1

    .line 90
    :cond_2
    return-object v0
.end method

.method public final х(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;
    .locals 2

    .line 1
    invoke-static {p2}, Lׅ/rl1;->e(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-static {p1, p2}, Lׅ/n12;->y(ILjava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-static {p1}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    const-string v0, "tree/"

    .line 19
    .line 20
    const-string v1, "/document/"

    .line 21
    .line 22
    invoke-static {v0, p1, v1, p1}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    new-instance v0, Landroid/net/Uri$Builder;

    .line 27
    .line 28
    invoke-direct {v0}, Landroid/net/Uri$Builder;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v1, "content"

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-static {p2}, Lׅ/rl1;->К(Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    invoke-virtual {v0, p2}, Landroid/net/Uri$Builder;->authority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    invoke-virtual {p2, p1}, Landroid/net/Uri$Builder;->encodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    return-object p1

    .line 54
    :cond_0
    invoke-virtual {p0, p1, p2}, Lׅ/sl1;->А(Landroid/content/Context;Ljava/lang/String;)Lׅ/g4;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    if-eqz p1, :cond_1

    .line 59
    .line 60
    iget-object p1, p1, Lׅ/g4;->В:Landroid/net/Uri;

    .line 61
    .line 62
    invoke-static {p1}, Landroid/provider/DocumentsContract;->getTreeDocumentId(Landroid/net/Uri;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    invoke-static {p1, p2}, Landroid/provider/DocumentsContract;->buildDocumentUriUsingTree(Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    return-object p1

    .line 71
    :cond_1
    const/4 p1, 0x0

    .line 72
    return-object p1
.end method
