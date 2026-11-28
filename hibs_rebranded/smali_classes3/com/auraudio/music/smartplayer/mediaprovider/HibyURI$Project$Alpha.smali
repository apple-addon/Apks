.class public Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Alpha"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$Source;,
        Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$ContentParser;
    }
.end annotation


# static fields
.field public static final ArgIndex:Ljava/lang/String; = "index"

.field public static final ArgSeparator:Ljava/lang/String; = ","

.field public static final ArgStartLocation:Ljava/lang/String; = "startlocation"

.field public static final PROJECT_NAME:Ljava/lang/String; = "alpha"


# instance fields
.field private args:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private index:I

.field private invalid:Z

.field private source:Ljava/lang/String;

.field private startLocation:I

.field private uri:Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;)V
    .locals 5

    .line 1
    const-string v0, "invalid str before decode : "

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, -0x1

    .line 7
    iput v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->index:I

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    iput v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->startLocation:I

    .line 11
    .line 12
    new-instance v1, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->args:Ljava/util/List;

    .line 18
    .line 19
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->uri:Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;

    .line 20
    .line 21
    if-eqz p1, :cond_7

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->getProject()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    const/4 v2, 0x1

    .line 32
    if-nez v1, :cond_6

    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->getProject()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const-string v3, "alpha"

    .line 39
    .line 40
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-nez v1, :cond_0

    .line 45
    .line 46
    goto/16 :goto_1

    .line 47
    .line 48
    :cond_0
    const/4 v1, 0x0

    .line 49
    :try_start_0
    new-instance v3, Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->getEncryptedContent()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Base64;->decode(Ljava/lang/String;)[B

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    const-string v4, "UTF-8"

    .line 60
    .line 61
    invoke-direct {v3, p1, v4}, Ljava/lang/String;-><init>([BLjava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 62
    .line 63
    .line 64
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-eqz p1, :cond_1

    .line 69
    .line 70
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->logger:Lorg/apache/log4j/Logger;

    .line 71
    .line 72
    new-instance v1, Ljava/lang/StringBuilder;

    .line 73
    .line 74
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    iput-boolean v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->invalid:Z

    .line 91
    .line 92
    return-void

    .line 93
    :cond_1
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$ContentParser;

    .line 94
    .line 95
    invoke-direct {p1, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$ContentParser;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$1;

    .line 99
    .line 100
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$1;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$ContentParser;->parse(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$ContentParser$ParserCallback;)V

    .line 104
    .line 105
    .line 106
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->source:Ljava/lang/String;

    .line 107
    .line 108
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    if-nez p1, :cond_2

    .line 113
    .line 114
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->args:Ljava/util/List;

    .line 115
    .line 116
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    if-nez p1, :cond_3

    .line 121
    .line 122
    :cond_2
    iput-boolean v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->invalid:Z

    .line 123
    .line 124
    :cond_3
    return-void

    .line 125
    :catchall_0
    move-exception p1

    .line 126
    goto :goto_0

    .line 127
    :catch_0
    move-exception p1

    .line 128
    :try_start_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 129
    .line 130
    .line 131
    iput-boolean v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->invalid:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 132
    .line 133
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 134
    .line 135
    .line 136
    move-result p1

    .line 137
    if-eqz p1, :cond_4

    .line 138
    .line 139
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->logger:Lorg/apache/log4j/Logger;

    .line 140
    .line 141
    new-instance v3, Ljava/lang/StringBuilder;

    .line 142
    .line 143
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    iput-boolean v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->invalid:Z

    .line 160
    .line 161
    :cond_4
    return-void

    .line 162
    :goto_0
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 163
    .line 164
    .line 165
    move-result v3

    .line 166
    if-eqz v3, :cond_5

    .line 167
    .line 168
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->logger:Lorg/apache/log4j/Logger;

    .line 169
    .line 170
    new-instance v3, Ljava/lang/StringBuilder;

    .line 171
    .line 172
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    iput-boolean v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->invalid:Z

    .line 189
    .line 190
    return-void

    .line 191
    :cond_5
    throw p1

    .line 192
    :cond_6
    :goto_1
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->logger:Lorg/apache/log4j/Logger;

    .line 193
    .line 194
    const-string v0, "project not match"

    .line 195
    .line 196
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    iput-boolean v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->invalid:Z

    .line 200
    .line 201
    return-void

    .line 202
    :cond_7
    new-instance p1, Ljava/security/InvalidParameterException;

    .line 203
    .line 204
    const-string v0, "Alpha constor uri param is null."

    .line 205
    .line 206
    invoke-direct {p1, v0}, Ljava/security/InvalidParameterException;-><init>(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    throw p1
.end method

.method public static synthetic access$302(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->source:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$400(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->index:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$402(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->index:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$500(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->args:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$600(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->startLocation:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$602(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->startLocation:I

    .line 2
    .line 3
    return p1
.end method

.method public static varargs buildEncryptedContent([Ljava/lang/String;)Ljava/lang/String;
    .locals 9

    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x0

    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->logger:Lorg/apache/log4j/Logger;

    .line 6
    .line 7
    const-string v0, "buildEncryptedContent args length is 0."

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lorg/apache/log4j/Category;->warn(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-object v1

    .line 13
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    const/4 v3, 0x0

    .line 20
    const/4 v4, 0x0

    .line 21
    :goto_0
    array-length v5, p0

    .line 22
    if-ge v3, v5, :cond_8

    .line 23
    .line 24
    aget-object v5, p0, v3

    .line 25
    .line 26
    const/4 v6, 0x1

    .line 27
    if-nez v4, :cond_6

    .line 28
    .line 29
    invoke-virtual {v5, v2}, Ljava/lang/String;->charAt(I)C

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    const/16 v7, 0x2f

    .line 34
    .line 35
    const-string v8, ","

    .line 36
    .line 37
    if-ne v4, v7, :cond_1

    .line 38
    .line 39
    const-string v4, "local"

    .line 40
    .line 41
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    const-string v4, "http"

    .line 49
    .line 50
    invoke-virtual {v5, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 51
    .line 52
    .line 53
    move-result v7

    .line 54
    if-eqz v7, :cond_2

    .line 55
    .line 56
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_2
    const-string v4, "smb"

    .line 64
    .line 65
    invoke-virtual {v5, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 66
    .line 67
    .line 68
    move-result v7

    .line 69
    if-eqz v7, :cond_3

    .line 70
    .line 71
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_3
    const-string v4, "df"

    .line 79
    .line 80
    invoke-virtual {v5, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 81
    .line 82
    .line 83
    move-result v7

    .line 84
    if-eqz v7, :cond_4

    .line 85
    .line 86
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_4
    const-string v4, "hibylink"

    .line 94
    .line 95
    invoke-virtual {v5, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 96
    .line 97
    .line 98
    move-result v7

    .line 99
    if-eqz v7, :cond_5

    .line 100
    .line 101
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    :goto_1
    const/4 v4, 0x1

    .line 108
    goto :goto_2

    .line 109
    :cond_5
    sget-object p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->logger:Lorg/apache/log4j/Logger;

    .line 110
    .line 111
    new-instance v0, Ljava/lang/StringBuilder;

    .line 112
    .line 113
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 114
    .line 115
    .line 116
    const-string v2, "unknown source : "

    .line 117
    .line 118
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-virtual {p0, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    return-object v1

    .line 132
    :cond_6
    :goto_2
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    array-length v5, p0

    .line 136
    sub-int/2addr v5, v6

    .line 137
    if-ge v3, v5, :cond_7

    .line 138
    .line 139
    const/16 v5, 0x2c

    .line 140
    .line 141
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    :cond_7
    add-int/lit8 v3, v3, 0x1

    .line 145
    .line 146
    goto :goto_0

    .line 147
    :cond_8
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    invoke-virtual {p0}, Ljava/lang/String;->getBytes()[B

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/Base64;->encode([B)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    return-object p0
.end method

.method public static match(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->getProject()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->getProject()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const-string v0, "alpha"

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-nez p0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p0, 0x1

    .line 25
    return p0

    .line 26
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 27
    return p0
.end method


# virtual methods
.method public getArg(I)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->args:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/String;

    .line 8
    .line 9
    return-object p1
.end method

.method public getArgCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->args:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getIndex()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->index:I

    .line 2
    .line 3
    return v0
.end method

.method public getSource()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->source:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getStartLocation()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->startLocation:I

    .line 2
    .line 3
    return v0
.end method

.method public getUri()Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->uri:Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;

    .line 2
    .line 3
    return-object v0
.end method

.method public isInvalid()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->invalid:Z

    .line 2
    .line 3
    return v0
.end method
