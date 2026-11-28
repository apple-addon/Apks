.class public Lcom/auraudio/music/media/api/controller/FileController;
.super Lcom/auraudio/music/media/api/controller/BaseController;
.source "SourceFile"


# annotations
.annotation runtime Lcom/auraudio/music/media/api/annation/Controller;
    value = "/file"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/media/api/controller/BaseController;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a([Ljava/lang/String;Lr7/I;Lr7/G;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/media/api/controller/FileController;->lambda$uploadFile$1([Ljava/lang/String;Lr7/I;Lr7/G;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/media/api/controller/FileController;Lcom/auraudio/music/media/api/util/FileUploadHolder;Ljava/lang/String;LA7/e;Lr7/I;Lr7/G;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/auraudio/music/media/api/controller/FileController;->lambda$uploadFile$0(Lcom/auraudio/music/media/api/util/FileUploadHolder;Ljava/lang/String;LA7/e;Lr7/I;Lr7/G;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/media/api/controller/FileController;LA7/e;Lcom/auraudio/music/media/api/util/FileUploadHolder;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/media/api/controller/FileController;->lambda$uploadFile$4(LA7/e;Lcom/auraudio/music/media/api/util/FileUploadHolder;Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d([Ljava/lang/String;Lr7/I;Lr7/G;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/media/api/controller/FileController;->lambda$uploadFile$2([Ljava/lang/String;Lr7/I;Lr7/G;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(Lcom/auraudio/music/media/api/controller/FileController;[Ljava/lang/String;[Ljava/lang/String;Lw7/i;Lcom/auraudio/music/media/api/util/FileUploadHolder;LA7/e;Lw7/j;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lcom/auraudio/music/media/api/controller/FileController;->lambda$uploadFile$3([Ljava/lang/String;[Ljava/lang/String;Lw7/i;Lcom/auraudio/music/media/api/util/FileUploadHolder;LA7/e;Lw7/j;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$uploadFile$0(Lcom/auraudio/music/media/api/util/FileUploadHolder;Ljava/lang/String;LA7/e;Lr7/I;Lr7/G;)V
    .locals 0

    .line 1
    iget-object p4, p1, Lcom/auraudio/music/media/api/util/FileUploadHolder;->fileName:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {p4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result p4

    .line 7
    if-eqz p4, :cond_0

    .line 8
    .line 9
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result p4

    .line 13
    if-nez p4, :cond_0

    .line 14
    .line 15
    :try_start_0
    invoke-static {p1, p2}, Lcom/auraudio/music/media/api/util/Utils;->generateReceivedFileAndFileStream(Lcom/auraudio/music/media/api/util/FileUploadHolder;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catch_0
    const-string p2, "\u64cd\u4f5c\u5931\u8d25,\u8be5\u76ee\u5f55\u53ef\u80fd\u65e0\u8bfb\u5199\u6743\u9650"

    .line 20
    .line 21
    const/4 p4, 0x0

    .line 22
    invoke-virtual {p0, p3, p2, p4}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONFailed(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    :goto_0
    iget-object p2, p1, Lcom/auraudio/music/media/api/util/FileUploadHolder;->fileOutPutStream:Ljava/io/BufferedOutputStream;

    .line 26
    .line 27
    if-eqz p2, :cond_1

    .line 28
    .line 29
    :try_start_1
    invoke-virtual {p5}, Lr7/G;->p()[B

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    iget-object p1, p1, Lcom/auraudio/music/media/api/util/FileUploadHolder;->fileOutPutStream:Ljava/io/BufferedOutputStream;

    .line 34
    .line 35
    invoke-virtual {p1, p2}, Ljava/io/OutputStream;->write([B)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :catch_1
    move-exception p1

    .line 40
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 41
    .line 42
    .line 43
    :goto_1
    invoke-virtual {p5}, Lr7/G;->O()V

    .line 44
    .line 45
    .line 46
    :cond_1
    return-void
.end method

.method private static synthetic lambda$uploadFile$1([Ljava/lang/String;Lr7/I;Lr7/G;)V
    .locals 2

    .line 1
    const-string p1, "UTF-8"

    .line 2
    .line 3
    invoke-static {p1}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p2, p1}, Lr7/G;->L(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const/4 p2, 0x0

    .line 12
    aput-object p1, p0, p2

    .line 13
    .line 14
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 15
    .line 16
    new-instance v0, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v1, "###path:"

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    aget-object p0, p0, p2

    .line 27
    .line 28
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {p1, p0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method private static synthetic lambda$uploadFile$2([Ljava/lang/String;Lr7/I;Lr7/G;)V
    .locals 2

    .line 1
    const-string p1, "UTF-8"

    .line 2
    .line 3
    invoke-static {p1}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p2, p1}, Lr7/G;->L(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const/4 p2, 0x0

    .line 12
    aput-object p1, p0, p2

    .line 13
    .line 14
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 15
    .line 16
    new-instance v0, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v1, "###\u8868\u5355\u53c2\u6570:fileName:"

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    aget-object p0, p0, p2

    .line 27
    .line 28
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {p1, p0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method private synthetic lambda$uploadFile$3([Ljava/lang/String;[Ljava/lang/String;Lw7/i;Lcom/auraudio/music/media/api/util/FileUploadHolder;LA7/e;Lw7/j;)V
    .locals 4

    .line 1
    invoke-virtual {p6}, Lw7/j;->e()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 8
    .line 9
    const-string v1, "###\u662f\u6587\u4ef6"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p6}, Lw7/j;->d()Lv7/B;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    new-instance v1, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    aget-object v3, p1, v2

    .line 28
    .line 29
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v3, "/"

    .line 33
    .line 34
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    aget-object v2, p2, v2

    .line 38
    .line 39
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    new-instance v2, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string v3, "###fileName:"

    .line 52
    .line 53
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-virtual {v0, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    new-instance v0, Lcom/auraudio/music/media/api/controller/a;

    .line 67
    .line 68
    invoke-direct {v0, p0, p4, v1, p5}, Lcom/auraudio/music/media/api/controller/a;-><init>(Lcom/auraudio/music/media/api/controller/FileController;Lcom/auraudio/music/media/api/util/FileUploadHolder;Ljava/lang/String;LA7/e;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p3, v0}, Lr7/J;->m(Ls7/d;)V

    .line 72
    .line 73
    .line 74
    :cond_0
    invoke-virtual {p6}, Lw7/j;->e()Z

    .line 75
    .line 76
    .line 77
    move-result p4

    .line 78
    if-nez p4, :cond_2

    .line 79
    .line 80
    sget-object p4, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 81
    .line 82
    new-instance p5, Ljava/lang/StringBuilder;

    .line 83
    .line 84
    invoke-direct {p5}, Ljava/lang/StringBuilder;-><init>()V

    .line 85
    .line 86
    .line 87
    const-string v0, "name:"

    .line 88
    .line 89
    invoke-virtual {p5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {p6}, Lw7/j;->c()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {p5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {p5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p5

    .line 103
    invoke-virtual {p4, p5}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p6}, Lw7/j;->c()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p4

    .line 110
    const-string p5, "path"

    .line 111
    .line 112
    invoke-virtual {p5, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result p5

    .line 116
    if-eqz p5, :cond_1

    .line 117
    .line 118
    new-instance p2, Lcom/auraudio/music/media/api/controller/b;

    .line 119
    .line 120
    invoke-direct {p2, p1}, Lcom/auraudio/music/media/api/controller/b;-><init>([Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p3, p2}, Lr7/J;->m(Ls7/d;)V

    .line 124
    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_1
    const-string p1, "fileName"

    .line 128
    .line 129
    invoke-virtual {p1, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result p1

    .line 133
    if-eqz p1, :cond_2

    .line 134
    .line 135
    new-instance p1, Lcom/auraudio/music/media/api/controller/c;

    .line 136
    .line 137
    invoke-direct {p1, p2}, Lcom/auraudio/music/media/api/controller/c;-><init>([Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p3, p1}, Lr7/J;->m(Ls7/d;)V

    .line 141
    .line 142
    .line 143
    :cond_2
    :goto_0
    return-void
.end method

.method private synthetic lambda$uploadFile$4(LA7/e;Lcom/auraudio/music/media/api/util/FileUploadHolder;Ljava/lang/Exception;)V
    .locals 1

    .line 1
    const-string p3, "success"

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, p1, p3, v0}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p2, Lcom/auraudio/music/media/api/util/FileUploadHolder;->fileOutPutStream:Ljava/io/BufferedOutputStream;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    :try_start_0
    invoke-virtual {p1}, Ljava/io/OutputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catch_0
    move-exception p1

    .line 16
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 17
    .line 18
    .line 19
    :cond_0
    :goto_0
    return-void
.end method


# virtual methods
.method public deleteFileOrDir(LA7/c;LA7/e;)V
    .locals 2
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/delete"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x3
    .end annotation

    .line 1
    invoke-interface {p1}, LA7/c;->d()Lv7/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "path"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lv7/G;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-interface {p1}, LA7/c;->d()Lv7/G;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1, v1}, Lv7/G;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const-string p1, ""

    .line 23
    .line 24
    :goto_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    xor-int/lit8 v0, v0, 0x1

    .line 29
    .line 30
    const-string v1, "path is empty"

    .line 31
    .line 32
    invoke-virtual {p0, v0, p2, v1}, Lcom/auraudio/music/media/api/controller/BaseController;->assertIsTrue(ZLA7/e;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    new-instance v0, Ljava/io/File;

    .line 36
    .line 37
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    new-instance p1, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 43
    .line 44
    .line 45
    const-string v1, "path "

    .line 46
    .line 47
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-static {p1}, Lcom/hiby/music/sdk/util/LogPlus;->i(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    const/4 v1, 0x0

    .line 69
    if-eqz p1, :cond_1

    .line 70
    .line 71
    invoke-static {v0}, Lcom/auraudio/music/media/api/util/Utils;->deleteFile(Ljava/io/File;)Z

    .line 72
    .line 73
    .line 74
    const-string p1, "ok"

    .line 75
    .line 76
    invoke-virtual {p0, p2, p1, v1}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    const-string v0, " path not exists"

    .line 93
    .line 94
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-virtual {p0, p2, p1, v1}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONFailed(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    return-void
.end method

.method public list(LA7/e;Ljava/lang/String;)V
    .locals 1
    .param p2    # Ljava/lang/String;
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "/"
            name = "path"
        .end annotation
    .end param
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/list"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x4005
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/service/FileService;->getInstance()Lcom/auraudio/music/media/api/service/FileService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2}, Lcom/auraudio/music/media/api/service/FileService;->listFiles(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const-string v0, "ok"

    .line 10
    .line 11
    invoke-virtual {p0, p1, v0, p2}, Lcom/auraudio/music/media/api/controller/BaseController;->writeJSONSuccess(LA7/e;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public serve(LA7/e;Ljava/lang/String;)V
    .locals 3
    .param p2    # Ljava/lang/String;
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = ""
            name = "path"
        .end annotation
    .end param
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/get"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x4
    .end annotation

    .line 1
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    xor-int/lit8 v0, v0, 0x1

    .line 6
    .line 7
    const-string v1, "path is empty"

    .line 8
    .line 9
    invoke-virtual {p0, v0, p1, v1}, Lcom/auraudio/music/media/api/controller/BaseController;->assertIsTrue(ZLA7/e;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    new-instance v0, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v1, "path "

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->i(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    new-instance v0, Ljava/io/File;

    .line 33
    .line 34
    invoke-direct {v0, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    new-instance v2, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string p2, " not found"

    .line 50
    .line 51
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    invoke-virtual {p0, v1, p1, p2}, Lcom/auraudio/music/media/api/controller/BaseController;->assertIsTrue(ZLA7/e;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-interface {p1}, LA7/e;->getHeaders()Lv7/B;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    const-string v1, "Content-Type"

    .line 66
    .line 67
    const-string v2, "application/octet-stream"

    .line 68
    .line 69
    invoke-virtual {p2, v1, v2}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 70
    .line 71
    .line 72
    invoke-interface {p1}, LA7/e;->getHeaders()Lv7/B;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    new-instance v1, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 79
    .line 80
    .line 81
    const-string v2, "attachment; filename="

    .line 82
    .line 83
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    const-string v2, "Content-Disposition"

    .line 98
    .line 99
    invoke-virtual {p2, v2, v1}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 100
    .line 101
    .line 102
    invoke-interface {p1, v0}, LA7/e;->sendFile(Ljava/io/File;)V

    .line 103
    .line 104
    .line 105
    return-void
.end method

.method public showUploadForm(LA7/e;Ljava/lang/String;)V
    .locals 3
    .param p2    # Ljava/lang/String;
        .annotation runtime Lcom/auraudio/music/media/api/annation/RequestParam;
            defaultValue = "/sdcard"
            name = "path"
        .end annotation
    .end param
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->GET:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/upload"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x1
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "api_upload.html"

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {v1}, Lcom/auraudio/music/media/api/util/FileUtils;->readFileContent(Ljava/io/InputStream;)[B

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-static {}, Ljava/nio/charset/Charset;->defaultCharset()Ljava/nio/charset/Charset;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-direct {v0, v1, v2}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 26
    .line 27
    .line 28
    const-string v1, "{{path}}"

    .line 29
    .line 30
    invoke-virtual {v0, v1, p2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-interface {p1, p2}, LA7/e;->send(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public uploadFile(LA7/c;LA7/e;)V
    .locals 10
    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMapping;
        method = {
            .enum Lcom/auraudio/music/media/api/annation/RequestMethod;->POST:Lcom/auraudio/music/media/api/annation/RequestMethod;
        }
        value = "/upload"
    .end annotation

    .annotation runtime Lcom/auraudio/music/media/api/annation/RequestMappingBT;
        command = 0x2
    .end annotation

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    const-string v1, "##\u4e0a\u4f20\u6587\u4ef6"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1}, LA7/c;->getBody()Lw7/a;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lw7/i;

    .line 13
    .line 14
    new-instance v8, Lcom/auraudio/music/media/api/util/FileUploadHolder;

    .line 15
    .line 16
    invoke-direct {v8}, Lcom/auraudio/music/media/api/util/FileUploadHolder;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v1, ""

    .line 20
    .line 21
    filled-new-array {v1}, [Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    filled-new-array {v1}, [Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    new-instance v9, Lcom/auraudio/music/media/api/controller/d;

    .line 30
    .line 31
    move-object v1, v9

    .line 32
    move-object v2, p0

    .line 33
    move-object v5, v0

    .line 34
    move-object v6, v8

    .line 35
    move-object v7, p2

    .line 36
    invoke-direct/range {v1 .. v7}, Lcom/auraudio/music/media/api/controller/d;-><init>(Lcom/auraudio/music/media/api/controller/FileController;[Ljava/lang/String;[Ljava/lang/String;Lw7/i;Lcom/auraudio/music/media/api/util/FileUploadHolder;LA7/e;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v9}, Lw7/i;->c0(Lw7/i$g;)V

    .line 40
    .line 41
    .line 42
    new-instance v0, Lcom/auraudio/music/media/api/controller/e;

    .line 43
    .line 44
    invoke-direct {v0, p0, p2, v8}, Lcom/auraudio/music/media/api/controller/e;-><init>(Lcom/auraudio/music/media/api/controller/FileController;LA7/e;Lcom/auraudio/music/media/api/util/FileUploadHolder;)V

    .line 45
    .line 46
    .line 47
    invoke-interface {p1, v0}, Lr7/I;->L(Ls7/a;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method
