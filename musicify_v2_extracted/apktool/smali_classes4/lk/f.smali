.class public final Llk/f;
.super Lmk/a;
.source "MusicApp"


# instance fields
.field public final synthetic e:Llk/d;


# direct methods
.method public constructor <init>(Llk/d;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llk/f;->e:Llk/d;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p2, p1}, Lmk/a;-><init>(Ljava/lang/String;Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a()J
    .locals 4

    .line 1
    iget-object p0, p0, Llk/f;->e:Llk/d;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-boolean v0, p0, Llk/d;->x:Z

    .line 5
    .line 6
    const-wide/16 v1, -0x1

    .line 7
    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    iget-boolean v0, p0, Llk/d;->y:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    goto :goto_2

    .line 15
    :cond_0
    const/4 v0, 0x1

    .line 16
    :try_start_1
    invoke-virtual {p0}, Llk/d;->p()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v0

    .line 21
    goto :goto_3

    .line 22
    :catch_0
    :try_start_2
    iput-boolean v0, p0, Llk/d;->H:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 23
    .line 24
    :goto_0
    :try_start_3
    invoke-virtual {p0}, Llk/d;->j()Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0}, Llk/d;->n()V

    .line 31
    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    iput v3, p0, Llk/d;->j:I
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :catch_1
    :try_start_4
    iput-boolean v0, p0, Llk/d;->L:Z

    .line 38
    .line 39
    new-instance v0, Lwk/e;

    .line 40
    .line 41
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-static {v0}, Lwk/v;->a(Lwk/G;)Lwk/B;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iput-object v0, p0, Llk/d;->g:Lwk/B;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 49
    .line 50
    :cond_1
    :goto_1
    monitor-exit p0

    .line 51
    return-wide v1

    .line 52
    :cond_2
    :goto_2
    monitor-exit p0

    .line 53
    return-wide v1

    .line 54
    :goto_3
    monitor-exit p0

    .line 55
    throw v0
.end method
