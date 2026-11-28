.class public final Lb9/c$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le9/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb9/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation


# instance fields
.field public final a:Lc9/b$e;

.field public b:Lokio/Sink;

.field public c:Z

.field public d:Lokio/Sink;

.field public final synthetic e:Lb9/c;


# direct methods
.method public constructor <init>(Lb9/c;Lc9/b$e;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lb9/c$c;->e:Lb9/c;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lb9/c$c;->a:Lc9/b$e;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-virtual {p2, v0}, Lc9/b$e;->g(I)Lokio/Sink;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lb9/c$c;->b:Lokio/Sink;

    .line 14
    .line 15
    new-instance v1, Lb9/c$c$a;

    .line 16
    .line 17
    invoke-direct {v1, p0, v0, p1, p2}, Lb9/c$c$a;-><init>(Lb9/c$c;Lokio/Sink;Lb9/c;Lc9/b$e;)V

    .line 18
    .line 19
    .line 20
    iput-object v1, p0, Lb9/c$c;->d:Lokio/Sink;

    .line 21
    .line 22
    return-void
.end method

.method public static synthetic a(Lb9/c$c;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lb9/c$c;->c:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic b(Lb9/c$c;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lb9/c$c;->c:Z

    .line 2
    .line 3
    return p1
.end method


# virtual methods
.method public abort()V
    .locals 2

    .line 1
    iget-object v0, p0, Lb9/c$c;->e:Lb9/c;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Lb9/c$c;->c:Z

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    monitor-exit v0

    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception v1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x1

    .line 13
    iput-boolean v1, p0, Lb9/c$c;->c:Z

    .line 14
    .line 15
    iget-object v1, p0, Lb9/c$c;->e:Lb9/c;

    .line 16
    .line 17
    invoke-static {v1}, Lb9/c;->j(Lb9/c;)I

    .line 18
    .line 19
    .line 20
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    iget-object v0, p0, Lb9/c$c;->b:Lokio/Sink;

    .line 22
    .line 23
    invoke-static {v0}, Lc9/j;->c(Ljava/io/Closeable;)V

    .line 24
    .line 25
    .line 26
    :try_start_1
    iget-object v0, p0, Lb9/c$c;->a:Lc9/b$e;

    .line 27
    .line 28
    invoke-virtual {v0}, Lc9/b$e;->a()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 29
    .line 30
    .line 31
    :catch_0
    return-void

    .line 32
    :goto_0
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 33
    throw v1
.end method

.method public body()Lokio/Sink;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/c$c;->d:Lokio/Sink;

    .line 2
    .line 3
    return-object v0
.end method
