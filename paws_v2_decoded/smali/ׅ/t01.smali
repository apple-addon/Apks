.class public final Lׅ/t01;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static volatile K:I

.field public static final К:Lׅ/qa0;

.field public static volatile Н:Z


# instance fields
.field public A:Lׅ/pz0;

.field public final B:Lׅ/ul0;

.field public final X:Ljava/lang/Object;

.field public volatile x:Z

.field public volatile y:I

.field public final А:Lׅ/g7;

.field public final В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

.field public Х:Z

.field public у:Lcom/maxmpz/audioplayer/processing/Pipeline2;

.field public х:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/qa0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/t01;->К:Lׅ/qa0;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/t01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 5
    .line 6
    new-instance v0, Lׅ/ul0;

    .line 7
    .line 8
    const/16 v1, 0x10

    .line 9
    .line 10
    invoke-direct {v0, v1, p1}, Lׅ/ul0;-><init>(ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lׅ/t01;->B:Lׅ/ul0;

    .line 14
    .line 15
    new-instance v0, Lׅ/g7;

    .line 16
    .line 17
    invoke-direct {v0, p1}, Lׅ/g7;-><init>(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lׅ/t01;->А:Lׅ/g7;

    .line 21
    .line 22
    new-instance p1, Ljava/lang/Object;

    .line 23
    .line 24
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, Lׅ/t01;->X:Ljava/lang/Object;

    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final B(Lcom/maxmpz/audioplayer/processing/Pipeline2;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/t01;->X:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lׅ/t01;->y:I

    .line 5
    .line 6
    add-int/lit8 v1, v1, 0x1

    .line 7
    .line 8
    iput v1, p0, Lׅ/t01;->y:I

    .line 9
    .line 10
    iget-object v1, p0, Lׅ/t01;->у:Lcom/maxmpz/audioplayer/processing/Pipeline2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    monitor-exit v0

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    if-eq v1, p1, :cond_0

    .line 16
    .line 17
    new-instance p1, Ljava/lang/Thread;

    .line 18
    .line 19
    new-instance v0, Lׅ/f50;

    .line 20
    .line 21
    const/16 v2, 0x16

    .line 22
    .line 23
    invoke-direct {v0, v2, v1}, Lׅ/f50;-><init>(ILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    const-string v1, "pipeline-exit-kick"

    .line 27
    .line 28
    invoke-direct {p1, v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void

    .line 35
    :catchall_0
    move-exception p1

    .line 36
    monitor-exit v0

    .line 37
    throw p1
.end method

.method public final А(ILjava/lang/String;)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p1, v0, :cond_1

    .line 3
    .line 4
    const/4 v0, 0x3

    .line 5
    if-eq p1, v0, :cond_0

    .line 6
    .line 7
    const p1, 0x7f080a67

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const p1, 0x7f0800f1

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    const p1, 0x7f080a68

    .line 16
    .line 17
    .line 18
    :goto_0
    if-nez p2, :cond_3

    .line 19
    .line 20
    iget-object p2, p0, Lׅ/t01;->A:Lׅ/pz0;

    .line 21
    .line 22
    if-eqz p2, :cond_2

    .line 23
    .line 24
    iget-object p2, p2, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 25
    .line 26
    if-eqz p2, :cond_2

    .line 27
    .line 28
    iget-object p2, p2, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->name:Ljava/lang/String;

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_2
    const/4 p2, 0x0

    .line 32
    :goto_1
    if-nez p2, :cond_3

    .line 33
    .line 34
    const-string p2, "?"

    .line 35
    .line 36
    :cond_3
    iget-object v0, p0, Lׅ/t01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 37
    .line 38
    iget-object v1, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 39
    .line 40
    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 45
    .line 46
    const v2, 0x7f080271

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-static {p2, v1}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    const/16 v1, 0x1388

    .line 58
    .line 59
    const/4 v2, 0x0

    .line 60
    invoke-static {v0, v2, p2, p1, v1}, Lׅ/iz1;->A(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;I)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public final В()Lׅ/pz0;
    .locals 4

    .line 1
    iget v0, p0, Lׅ/t01;->х:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget-object v2, p0, Lׅ/t01;->B:Lׅ/ul0;

    .line 5
    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    const/4 v3, 0x1

    .line 9
    if-eq v0, v3, :cond_1

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lׅ/t01;->A:Lׅ/pz0;

    .line 15
    .line 16
    invoke-virtual {v2, v3, v0}, Lׅ/ul0;->р(ZLׅ/pz0;)Lׅ/pz0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance v0, Ljava/lang/AssertionError;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 24
    .line 25
    .line 26
    throw v0

    .line 27
    :cond_1
    invoke-virtual {v2, v3, v1}, Lׅ/ul0;->р(ZLׅ/pz0;)Lׅ/pz0;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    goto :goto_0

    .line 32
    :cond_2
    const/4 v0, 0x0

    .line 33
    invoke-virtual {v2, v0, v1}, Lׅ/ul0;->р(ZLׅ/pz0;)Lׅ/pz0;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    :goto_0
    iput-object v0, p0, Lׅ/t01;->A:Lׅ/pz0;

    .line 38
    .line 39
    return-object v0
.end method
