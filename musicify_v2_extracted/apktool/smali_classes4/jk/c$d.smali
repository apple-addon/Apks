.class public final Ljk/c$d;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ljk/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "d"
.end annotation


# instance fields
.field public final a:Llk/d$a;

.field public final b:Lwk/G;

.field public final c:Ljk/c$d$a;

.field public d:Z

.field public final synthetic e:Ljk/c;


# direct methods
.method public constructor <init>(Ljk/c;Llk/d$a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llk/d$a;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljk/c$d;->e:Ljk/c;

    .line 5
    .line 6
    iput-object p2, p0, Ljk/c$d;->a:Llk/d$a;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-virtual {p2, v0}, Llk/d$a;->d(I)Lwk/G;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    iput-object p2, p0, Ljk/c$d;->b:Lwk/G;

    .line 14
    .line 15
    new-instance v0, Ljk/c$d$a;

    .line 16
    .line 17
    invoke-direct {v0, p1, p0, p2}, Ljk/c$d$a;-><init>(Ljk/c;Ljk/c$d;Lwk/G;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Ljk/c$d;->c:Ljk/c$d$a;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, Ljk/c$d;->e:Ljk/c;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Ljk/c$d;->d:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    monitor-exit v0

    .line 9
    return-void

    .line 10
    :cond_0
    const/4 v1, 0x1

    .line 11
    :try_start_1
    iput-boolean v1, p0, Ljk/c$d;->d:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 12
    .line 13
    monitor-exit v0

    .line 14
    iget-object v0, p0, Ljk/c$d;->b:Lwk/G;

    .line 15
    .line 16
    invoke-static {v0}, Lkk/b;->d(Ljava/io/Closeable;)V

    .line 17
    .line 18
    .line 19
    :try_start_2
    iget-object p0, p0, Ljk/c$d;->a:Llk/d$a;

    .line 20
    .line 21
    invoke-virtual {p0}, Llk/d$a;->a()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 22
    .line 23
    .line 24
    :catch_0
    return-void

    .line 25
    :catchall_0
    move-exception p0

    .line 26
    monitor-exit v0

    .line 27
    throw p0
.end method
