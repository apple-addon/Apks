.class public final Lcom/apple/android/music/utils/a$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/utils/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public static a()Lcom/apple/android/music/utils/a;
    .locals 2

    .line 1
    const-class v0, Lcom/apple/android/music/utils/a;

    .line 2
    .line 3
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    monitor-enter v0

    .line 10
    :try_start_0
    sget-object v1, Lcom/apple/android/music/utils/a;->c:Lcom/apple/android/music/utils/a;

    .line 11
    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    new-instance v1, Lcom/apple/android/music/utils/a;

    .line 15
    .line 16
    invoke-direct {v1}, Lcom/apple/android/music/utils/a;-><init>()V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lcom/apple/android/music/utils/a;->c:Lcom/apple/android/music/utils/a;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception v1

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    :goto_0
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    .line 26
    monitor-exit v0

    .line 27
    sget-object v0, Lcom/apple/android/music/utils/a;->c:Lcom/apple/android/music/utils/a;

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    return-object v0

    .line 32
    :cond_1
    const-string v0, "INSTANCE"

    .line 33
    .line 34
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    throw v0

    .line 39
    :goto_1
    monitor-exit v0

    .line 40
    throw v1
.end method
