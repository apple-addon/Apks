.class public final synthetic Lׅ/dv1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Landroid/content/Context;

.field public final synthetic B:Lׅ/ev1;

.field public final synthetic K:Ljava/lang/String;

.field public final synthetic X:Landroid/net/Uri;

.field public final synthetic x:Ljava/util/HashMap;

.field public final synthetic y:J


# direct methods
.method public synthetic constructor <init>(Lׅ/ev1;Landroid/content/Context;Landroid/net/Uri;Ljava/util/HashMap;JLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/dv1;->B:Lׅ/ev1;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/dv1;->A:Landroid/content/Context;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/dv1;->X:Landroid/net/Uri;

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/dv1;->x:Ljava/util/HashMap;

    .line 11
    .line 12
    iput-wide p5, p0, Lׅ/dv1;->y:J

    .line 13
    .line 14
    iput-object p7, p0, Lׅ/dv1;->K:Ljava/lang/String;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 14

    .line 1
    iget-object v1, p0, Lׅ/dv1;->B:Lׅ/ev1;

    .line 2
    .line 3
    iget-object v3, v1, Lׅ/ev1;->y:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 4
    .line 5
    iget-object v10, p0, Lׅ/dv1;->X:Landroid/net/Uri;

    .line 6
    .line 7
    iget-object v9, p0, Lׅ/dv1;->x:Ljava/util/HashMap;

    .line 8
    .line 9
    iget-wide v6, p0, Lׅ/dv1;->y:J

    .line 10
    .line 11
    iget-object v8, p0, Lׅ/dv1;->K:Ljava/lang/String;

    .line 12
    .line 13
    const-string v0, "!out for uri="

    .line 14
    .line 15
    iget-object v2, p0, Lׅ/dv1;->A:Landroid/content/Context;

    .line 16
    .line 17
    invoke-virtual {v2}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 18
    .line 19
    .line 20
    move-result-object v11

    .line 21
    :try_start_0
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    iget-object v5, v3, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->b:Landroid/content/pm/ApplicationInfo;

    .line 26
    .line 27
    invoke-virtual {v4, v5}, Landroid/content/pm/PackageManager;->getResourcesForApplication(Landroid/content/pm/ApplicationInfo;)Landroid/content/res/Resources;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    const-string v5, "wt"

    .line 32
    .line 33
    invoke-virtual {v11, v10, v5}, Landroid/content/ContentResolver;->openOutputStream(Landroid/net/Uri;Ljava/lang/String;)Ljava/io/OutputStream;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    if-eqz v5, :cond_0

    .line 38
    .line 39
    move-object v12, v2

    .line 40
    new-instance v2, Landroid/util/JsonWriter;

    .line 41
    .line 42
    new-instance v0, Ljava/io/OutputStreamWriter;

    .line 43
    .line 44
    sget-object v13, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 45
    .line 46
    invoke-direct {v0, v5, v13}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;Ljava/nio/charset/Charset;)V

    .line 47
    .line 48
    .line 49
    invoke-direct {v2, v0}, Landroid/util/JsonWriter;-><init>(Ljava/io/Writer;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    .line 51
    .line 52
    :try_start_1
    invoke-virtual {v12}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    invoke-static/range {v2 .. v9}, Lׅ/jv1;->С(Landroid/util/JsonWriter;Lcom/maxmpz/audioplayer/plugin/SkinInfo;Landroid/content/res/Resources;Landroid/content/res/Resources;JLjava/lang/String;Ljava/util/HashMap;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 57
    .line 58
    .line 59
    :try_start_2
    invoke-virtual {v2}, Landroid/util/JsonWriter;->close()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 60
    .line 61
    .line 62
    const/4 v0, 0x1

    .line 63
    goto :goto_2

    .line 64
    :catch_0
    move-exception v0

    .line 65
    goto :goto_0

    .line 66
    :catchall_0
    move-exception v0

    .line 67
    move-object v3, v0

    .line 68
    :try_start_3
    throw v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 69
    :catchall_1
    move-exception v0

    .line 70
    :try_start_4
    invoke-static {v2, v3}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 71
    .line 72
    .line 73
    throw v0

    .line 74
    :cond_0
    new-instance v2, Ljava/io/IOException;

    .line 75
    .line 76
    new-instance v3, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-direct {v2, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    throw v2
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 92
    :goto_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 93
    .line 94
    const-string v3, "uri="

    .line 95
    .line 96
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    const-string v4, "SkinSettingsExporterHelper"

    .line 107
    .line 108
    invoke-static {v4, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 109
    .line 110
    .line 111
    :try_start_5
    invoke-static {v11, v10}, Landroid/provider/DocumentsContract;->deleteDocument(Landroid/content/ContentResolver;Landroid/net/Uri;)Z
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1

    .line 112
    .line 113
    .line 114
    goto :goto_1

    .line 115
    :catch_1
    move-exception v0

    .line 116
    new-instance v2, Ljava/lang/StringBuilder;

    .line 117
    .line 118
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    invoke-static {v4, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 129
    .line 130
    .line 131
    :goto_1
    const/4 v0, 0x0

    .line 132
    :goto_2
    sget-object v2, Lׅ/m90;->INSTANCE:Lׅ/u90;

    .line 133
    .line 134
    new-instance v3, Lׅ/jr;

    .line 135
    .line 136
    const/4 v4, 0x2

    .line 137
    invoke-direct {v3, v1, v0, v4}, Lׅ/jr;-><init>(Lcom/maxmpz/widget/MsgBusSubscriber;ZI)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v2, v3}, Lׅ/u90;->В(Ljava/lang/Runnable;)V

    .line 141
    .line 142
    .line 143
    return-void
.end method
