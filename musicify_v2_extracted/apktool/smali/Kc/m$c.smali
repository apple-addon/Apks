.class public final LKc/m$c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LKc/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# instance fields
.field public final a:LD5/j;

.field public volatile b:LMc/a;


# direct methods
.method public constructor <init>(LD5/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LKc/m$c;->a:LD5/j;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()LMc/a;
    .locals 4

    .line 1
    iget-object v0, p0, LKc/m$c;->b:LMc/a;

    .line 2
    .line 3
    if-nez v0, :cond_6

    .line 4
    .line 5
    monitor-enter p0

    .line 6
    :try_start_0
    iget-object v0, p0, LKc/m$c;->b:LMc/a;

    .line 7
    .line 8
    if-nez v0, :cond_4

    .line 9
    .line 10
    iget-object v0, p0, LKc/m$c;->a:LD5/j;

    .line 11
    .line 12
    iget-object v0, v0, LD5/j;->a:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, LEi/C;

    .line 15
    .line 16
    iget-object v0, v0, LEi/C;->b:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, Landroid/content/Context;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const/4 v1, 0x0

    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    move-object v3, v1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const-string v2, "image_manager_disk_cache"

    .line 30
    .line 31
    new-instance v3, Ljava/io/File;

    .line 32
    .line 33
    invoke-direct {v3, v0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    if-nez v3, :cond_1

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    invoke-virtual {v3}, Ljava/io/File;->isDirectory()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_2

    .line 44
    .line 45
    invoke-virtual {v3}, Ljava/io/File;->mkdirs()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_3

    .line 50
    .line 51
    :cond_2
    new-instance v1, LMc/c;

    .line 52
    .line 53
    invoke-direct {v1, v3}, LMc/c;-><init>(Ljava/io/File;)V

    .line 54
    .line 55
    .line 56
    :cond_3
    :goto_1
    iput-object v1, p0, LKc/m$c;->b:LMc/a;

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :catchall_0
    move-exception v0

    .line 60
    goto :goto_3

    .line 61
    :cond_4
    :goto_2
    iget-object v0, p0, LKc/m$c;->b:LMc/a;

    .line 62
    .line 63
    if-nez v0, :cond_5

    .line 64
    .line 65
    new-instance v0, Lcom/apple/android/music/library3/N0;

    .line 66
    .line 67
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 68
    .line 69
    .line 70
    iput-object v0, p0, LKc/m$c;->b:LMc/a;

    .line 71
    .line 72
    :cond_5
    monitor-exit p0

    .line 73
    goto :goto_4

    .line 74
    :goto_3
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 75
    throw v0

    .line 76
    :cond_6
    :goto_4
    iget-object p0, p0, LKc/m$c;->b:LMc/a;

    .line 77
    .line 78
    return-object p0
.end method
