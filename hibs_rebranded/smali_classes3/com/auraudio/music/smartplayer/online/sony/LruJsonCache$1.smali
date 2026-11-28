.class Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/E;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->put(Ljava/lang/String;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/E<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

.field final synthetic val$key:Ljava/lang/String;

.field final synthetic val$value:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$1;->val$key:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$1;->val$value:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public subscribe(Lja/D;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/D<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->access$100(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$1;->val$key:Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;->access$200(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;Ljava/lang/String;)Ljava/io/File;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/4 v0, 0x0

    .line 14
    :try_start_0
    new-instance v1, Ljava/io/BufferedWriter;

    .line 15
    .line 16
    new-instance v2, Ljava/io/FileWriter;

    .line 17
    .line 18
    invoke-direct {v2, p1}, Ljava/io/FileWriter;-><init>(Ljava/io/File;)V

    .line 19
    .line 20
    .line 21
    const/16 v3, 0x400

    .line 22
    .line 23
    invoke-direct {v1, v2, v3}, Ljava/io/BufferedWriter;-><init>(Ljava/io/Writer;I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 24
    .line 25
    .line 26
    :try_start_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$1;->val$value:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v1, v0}, Ljava/io/Writer;->write(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    .line 30
    .line 31
    :try_start_2
    invoke-virtual {v1}, Ljava/io/BufferedWriter;->flush()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/io/BufferedWriter;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 35
    .line 36
    .line 37
    goto :goto_1

    .line 38
    :catch_0
    move-exception v0

    .line 39
    :goto_0
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 40
    .line 41
    .line 42
    :cond_0
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 43
    .line 44
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->access$100(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;->access$300(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;Ljava/io/File;)V

    .line 49
    .line 50
    .line 51
    goto :goto_3

    .line 52
    :catchall_0
    move-exception v0

    .line 53
    goto :goto_4

    .line 54
    :catch_1
    move-exception v0

    .line 55
    goto :goto_2

    .line 56
    :catchall_1
    move-exception v1

    .line 57
    move-object v4, v1

    .line 58
    move-object v1, v0

    .line 59
    move-object v0, v4

    .line 60
    goto :goto_4

    .line 61
    :catch_2
    move-exception v1

    .line 62
    move-object v4, v1

    .line 63
    move-object v1, v0

    .line 64
    move-object v0, v4

    .line 65
    :goto_2
    :try_start_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 66
    .line 67
    .line 68
    if-eqz v1, :cond_0

    .line 69
    .line 70
    :try_start_4
    invoke-virtual {v1}, Ljava/io/BufferedWriter;->flush()V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1}, Ljava/io/BufferedWriter;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3

    .line 74
    .line 75
    .line 76
    goto :goto_1

    .line 77
    :catch_3
    move-exception v0

    .line 78
    goto :goto_0

    .line 79
    :goto_3
    return-void

    .line 80
    :goto_4
    if-eqz v1, :cond_1

    .line 81
    .line 82
    :try_start_5
    invoke-virtual {v1}, Ljava/io/BufferedWriter;->flush()V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1}, Ljava/io/BufferedWriter;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_4

    .line 86
    .line 87
    .line 88
    goto :goto_5

    .line 89
    :catch_4
    move-exception v1

    .line 90
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 91
    .line 92
    .line 93
    :cond_1
    :goto_5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 94
    .line 95
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->access$100(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-static {v1, p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;->access$300(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;Ljava/io/File;)V

    .line 100
    .line 101
    .line 102
    throw v0
.end method
