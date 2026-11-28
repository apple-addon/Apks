.class Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/E;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsStringSync(Ljava/lang/String;Lja/J;Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/E<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

.field final synthetic val$key:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$7;->this$0:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$7;->val$key:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public subscribe(Lja/D;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/D<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$7;->this$0:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->access$100(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$7;->val$key:Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;->access$500(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;Ljava/lang/String;)Ljava/io/File;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    new-instance v0, Ljava/lang/Exception;

    .line 20
    .line 21
    const-string v1, "File is not exist"

    .line 22
    .line 23
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p1, v0}, Lja/k;->onError(Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    const/4 v1, 0x0

    .line 31
    const/4 v2, 0x0

    .line 32
    :try_start_0
    new-instance v3, Ljava/io/BufferedReader;

    .line 33
    .line 34
    new-instance v4, Ljava/io/FileReader;

    .line 35
    .line 36
    invoke-direct {v4, v0}, Ljava/io/FileReader;-><init>(Ljava/io/File;)V

    .line 37
    .line 38
    .line 39
    invoke-direct {v3, v4}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 40
    .line 41
    .line 42
    :try_start_1
    const-string v0, ""

    .line 43
    .line 44
    :goto_0
    invoke-virtual {v3}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    if-eqz v2, :cond_1

    .line 49
    .line 50
    new-instance v4, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    goto :goto_0

    .line 66
    :catchall_0
    move-exception v0

    .line 67
    move-object v2, v3

    .line 68
    goto :goto_7

    .line 69
    :catch_0
    move-exception v0

    .line 70
    move-object v2, v3

    .line 71
    goto :goto_4

    .line 72
    :cond_1
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$Utils;->access$600(Ljava/lang/String;)Z

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    if-nez v2, :cond_2

    .line 77
    .line 78
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$Utils;->access$700(Ljava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-interface {p1, v0}, Lja/k;->onNext(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_2
    const/4 v1, 0x1

    .line 87
    new-instance v0, Ljava/lang/Exception;

    .line 88
    .line 89
    const-string v2, "File is remove"

    .line 90
    .line 91
    invoke-direct {v0, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-interface {p1, v0}, Lja/k;->onError(Ljava/lang/Throwable;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 95
    .line 96
    .line 97
    :goto_1
    :try_start_2
    invoke-virtual {v3}, Ljava/io/BufferedReader;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 98
    .line 99
    .line 100
    goto :goto_2

    .line 101
    :catch_1
    move-exception v0

    .line 102
    invoke-interface {p1, v0}, Lja/k;->onError(Ljava/lang/Throwable;)V

    .line 103
    .line 104
    .line 105
    :goto_2
    if-eqz v1, :cond_4

    .line 106
    .line 107
    :goto_3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$7;->this$0:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 108
    .line 109
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$7;->val$key:Ljava/lang/String;

    .line 110
    .line 111
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->remove(Ljava/lang/String;)Z

    .line 112
    .line 113
    .line 114
    goto :goto_6

    .line 115
    :catchall_1
    move-exception v0

    .line 116
    goto :goto_7

    .line 117
    :catch_2
    move-exception v0

    .line 118
    :goto_4
    :try_start_3
    invoke-interface {p1, v0}, Lja/k;->onError(Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 119
    .line 120
    .line 121
    if-eqz v2, :cond_3

    .line 122
    .line 123
    :try_start_4
    invoke-virtual {v2}, Ljava/io/BufferedReader;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3

    .line 124
    .line 125
    .line 126
    goto :goto_5

    .line 127
    :catch_3
    move-exception v0

    .line 128
    invoke-interface {p1, v0}, Lja/k;->onError(Ljava/lang/Throwable;)V

    .line 129
    .line 130
    .line 131
    :cond_3
    :goto_5
    if-eqz v1, :cond_4

    .line 132
    .line 133
    goto :goto_3

    .line 134
    :cond_4
    :goto_6
    return-void

    .line 135
    :goto_7
    if-eqz v2, :cond_5

    .line 136
    .line 137
    :try_start_5
    invoke-virtual {v2}, Ljava/io/BufferedReader;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_4

    .line 138
    .line 139
    .line 140
    goto :goto_8

    .line 141
    :catch_4
    move-exception v2

    .line 142
    invoke-interface {p1, v2}, Lja/k;->onError(Ljava/lang/Throwable;)V

    .line 143
    .line 144
    .line 145
    :cond_5
    :goto_8
    if-eqz v1, :cond_6

    .line 146
    .line 147
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$7;->this$0:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 148
    .line 149
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$7;->val$key:Ljava/lang/String;

    .line 150
    .line 151
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->remove(Ljava/lang/String;)Z

    .line 152
    .line 153
    .line 154
    :cond_6
    throw v0
.end method
