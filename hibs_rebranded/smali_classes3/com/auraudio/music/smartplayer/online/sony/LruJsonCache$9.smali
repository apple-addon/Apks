.class Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/E;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->put(Ljava/lang/String;[B)V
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

.field final synthetic val$value:[B


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;Ljava/lang/String;[B)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$9;->this$0:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$9;->val$key:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$9;->val$value:[B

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
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/D<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$9;->this$0:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->access$100(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$9;->val$key:Ljava/lang/String;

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
    new-instance v1, Ljava/io/FileOutputStream;

    .line 15
    .line 16
    invoke-direct {v1, p1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 17
    .line 18
    .line 19
    :try_start_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$9;->val$value:[B

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Ljava/io/FileOutputStream;->write([B)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    .line 23
    .line 24
    :try_start_2
    invoke-virtual {v1}, Ljava/io/OutputStream;->flush()V

    .line 25
    .line 26
    .line 27
    :goto_0
    invoke-virtual {v1}, Ljava/io/FileOutputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 28
    .line 29
    .line 30
    :catch_0
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$9;->this$0:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 31
    .line 32
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->access$100(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;->access$300(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;Ljava/io/File;)V

    .line 37
    .line 38
    .line 39
    goto :goto_2

    .line 40
    :catchall_0
    move-exception v0

    .line 41
    goto :goto_3

    .line 42
    :catch_1
    move-exception v0

    .line 43
    goto :goto_1

    .line 44
    :catchall_1
    move-exception v1

    .line 45
    move-object v2, v1

    .line 46
    move-object v1, v0

    .line 47
    move-object v0, v2

    .line 48
    goto :goto_3

    .line 49
    :catch_2
    move-exception v1

    .line 50
    move-object v2, v1

    .line 51
    move-object v1, v0

    .line 52
    move-object v0, v2

    .line 53
    :goto_1
    :try_start_3
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 54
    .line 55
    .line 56
    if-eqz v1, :cond_0

    .line 57
    .line 58
    :try_start_4
    invoke-virtual {v1}, Ljava/io/OutputStream;->flush()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :goto_2
    return-void

    .line 63
    :goto_3
    if-eqz v1, :cond_1

    .line 64
    .line 65
    :try_start_5
    invoke-virtual {v1}, Ljava/io/OutputStream;->flush()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v1}, Ljava/io/FileOutputStream;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_3

    .line 69
    .line 70
    .line 71
    :catch_3
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$9;->this$0:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 72
    .line 73
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->access$100(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-static {v1, p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;->access$300(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ACacheManager;Ljava/io/File;)V

    .line 78
    .line 79
    .line 80
    throw v0
.end method
