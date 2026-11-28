.class public final Ljk/c$d$a;
.super Lwk/m;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ljk/c$d;-><init>(Ljk/c;Llk/d$a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic b:Ljk/c;

.field public final synthetic c:Ljk/c$d;


# direct methods
.method public constructor <init>(Ljk/c;Ljk/c$d;Lwk/G;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ljk/c$d$a;->b:Ljk/c;

    .line 2
    .line 3
    iput-object p2, p0, Ljk/c$d$a;->c:Ljk/c$d;

    .line 4
    .line 5
    invoke-direct {p0, p3}, Lwk/m;-><init>(Lwk/G;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final close()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ljk/c$d$a;->b:Ljk/c;

    .line 2
    .line 3
    iget-object v1, p0, Ljk/c$d$a;->c:Ljk/c$d;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget-boolean v2, v1, Ljk/c$d;->d:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    monitor-exit v0

    .line 11
    return-void

    .line 12
    :cond_0
    const/4 v2, 0x1

    .line 13
    :try_start_1
    iput-boolean v2, v1, Ljk/c$d;->d:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    .line 15
    monitor-exit v0

    .line 16
    invoke-super {p0}, Lwk/m;->close()V

    .line 17
    .line 18
    .line 19
    iget-object p0, p0, Ljk/c$d$a;->c:Ljk/c$d;

    .line 20
    .line 21
    iget-object p0, p0, Ljk/c$d;->a:Llk/d$a;

    .line 22
    .line 23
    invoke-virtual {p0}, Llk/d$a;->b()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception p0

    .line 28
    monitor-exit v0

    .line 29
    throw p0
.end method
