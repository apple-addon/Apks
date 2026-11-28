.class public LA7/s$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA7/v;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LA7/s;->k(Ljava/lang/String;Ljava/io/File;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/io/File;

.field public final synthetic b:Z

.field public final synthetic c:LA7/s;


# direct methods
.method public constructor <init>(LA7/s;Ljava/io/File;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, LA7/s$a;->c:LA7/s;

    .line 2
    .line 3
    iput-object p2, p0, LA7/s$a;->a:Ljava/io/File;

    .line 4
    .line 5
    iput-boolean p3, p0, LA7/s$a;->b:Z

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a(LA7/c;LA7/e;)V
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-interface {p1}, LA7/c;->i()Ljava/util/regex/Matcher;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    const-string v3, ""

    .line 8
    .line 9
    invoke-virtual {v2, v3}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    new-instance v3, Ljava/io/File;

    .line 14
    .line 15
    iget-object v4, p0, LA7/s$a;->a:Ljava/io/File;

    .line 16
    .line 17
    invoke-direct {v3, v4, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v3}, Ljava/io/File;->isDirectory()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_3

    .line 25
    .line 26
    iget-boolean v2, p0, LA7/s$a;->b:Z

    .line 27
    .line 28
    if-eqz v2, :cond_3

    .line 29
    .line 30
    new-instance v2, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 33
    .line 34
    .line 35
    new-instance v4, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v3}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    array-length v5, v3

    .line 45
    const/4 v6, 0x0

    .line 46
    :goto_0
    if-ge v6, v5, :cond_1

    .line 47
    .line 48
    aget-object v7, v3, v6

    .line 49
    .line 50
    invoke-virtual {v7}, Ljava/io/File;->isDirectory()Z

    .line 51
    .line 52
    .line 53
    move-result v8

    .line 54
    if-eqz v8, :cond_0

    .line 55
    .line 56
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_0
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    :goto_1
    add-int/2addr v6, v0

    .line 64
    goto :goto_0

    .line 65
    :cond_1
    new-instance v3, LA7/s$a$a;

    .line 66
    .line 67
    invoke-direct {v3, p0}, LA7/s$a$a;-><init>(LA7/s$a;)V

    .line 68
    .line 69
    .line 70
    invoke-static {v2, v3}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 71
    .line 72
    .line 73
    invoke-static {v4, v3}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v4, v1, v2}, Ljava/util/ArrayList;->addAll(ILjava/util/Collection;)Z

    .line 77
    .line 78
    .line 79
    new-instance v2, Ljava/lang/StringBuilder;

    .line 80
    .line 81
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 89
    .line 90
    .line 91
    move-result v4

    .line 92
    if-eqz v4, :cond_2

    .line 93
    .line 94
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    check-cast v4, Ljava/io/File;

    .line 99
    .line 100
    new-instance v5, Ljava/io/File;

    .line 101
    .line 102
    invoke-interface {p1}, LA7/c;->getPath()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v6

    .line 106
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v7

    .line 110
    invoke-direct {v5, v6, v7}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v5}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v5

    .line 117
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v4

    .line 121
    const/4 v6, 0x2

    .line 122
    new-array v6, v6, [Ljava/lang/Object;

    .line 123
    .line 124
    aput-object v5, v6, v1

    .line 125
    .line 126
    aput-object v4, v6, v0

    .line 127
    .line 128
    const-string v4, "<div><a href=\'%s\'>%s</a></div>"

    .line 129
    .line 130
    invoke-static {v4, v6}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    goto :goto_2

    .line 138
    :cond_2
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    invoke-interface {p2, p1}, LA7/e;->send(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    return-void

    .line 146
    :cond_3
    invoke-virtual {v3}, Ljava/io/File;->isFile()Z

    .line 147
    .line 148
    .line 149
    move-result p1

    .line 150
    const/16 v0, 0x194

    .line 151
    .line 152
    if-nez p1, :cond_4

    .line 153
    .line 154
    invoke-interface {p2, v0}, LA7/e;->code(I)LA7/e;

    .line 155
    .line 156
    .line 157
    invoke-interface {p2}, LA7/e;->end()V

    .line 158
    .line 159
    .line 160
    return-void

    .line 161
    :cond_4
    :try_start_0
    new-instance p1, Ljava/io/FileInputStream;

    .line 162
    .line 163
    invoke-direct {p1, v3}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 164
    .line 165
    .line 166
    const/16 v1, 0xc8

    .line 167
    .line 168
    invoke-interface {p2, v1}, LA7/e;->code(I)LA7/e;

    .line 169
    .line 170
    .line 171
    invoke-virtual {p1}, Ljava/io/FileInputStream;->available()I

    .line 172
    .line 173
    .line 174
    move-result v1

    .line 175
    int-to-long v1, v1

    .line 176
    new-instance v3, LA7/s$a$b;

    .line 177
    .line 178
    invoke-direct {v3, p0, p2}, LA7/s$a$b;-><init>(LA7/s$a;LA7/e;)V

    .line 179
    .line 180
    .line 181
    invoke-static {p1, v1, v2, p2, v3}, Lr7/b0;->g(Ljava/io/InputStream;JLr7/L;Ls7/a;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 182
    .line 183
    .line 184
    goto :goto_3

    .line 185
    :catch_0
    invoke-interface {p2, v0}, LA7/e;->code(I)LA7/e;

    .line 186
    .line 187
    .line 188
    invoke-interface {p2}, LA7/e;->end()V

    .line 189
    .line 190
    .line 191
    :goto_3
    return-void
.end method
