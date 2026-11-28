.class public Lb9/c$c$a;
.super Lokio/ForwardingSink;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb9/c$c;-><init>(Lb9/c;Lc9/b$e;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lb9/c;

.field public final synthetic b:Lc9/b$e;

.field public final synthetic c:Lb9/c$c;


# direct methods
.method public constructor <init>(Lb9/c$c;Lokio/Sink;Lb9/c;Lc9/b$e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb9/c$c$a;->c:Lb9/c$c;

    .line 2
    .line 3
    iput-object p3, p0, Lb9/c$c$a;->a:Lb9/c;

    .line 4
    .line 5
    iput-object p4, p0, Lb9/c$c$a;->b:Lc9/b$e;

    .line 6
    .line 7
    invoke-direct {p0, p2}, Lokio/ForwardingSink;-><init>(Lokio/Sink;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public close()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb9/c$c$a;->c:Lb9/c$c;

    .line 2
    .line 3
    iget-object v0, v0, Lb9/c$c;->e:Lb9/c;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget-object v1, p0, Lb9/c$c$a;->c:Lb9/c$c;

    .line 7
    .line 8
    invoke-static {v1}, Lb9/c$c;->a(Lb9/c$c;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    monitor-exit v0

    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v1, p0, Lb9/c$c$a;->c:Lb9/c$c;

    .line 19
    .line 20
    const/4 v2, 0x1

    .line 21
    invoke-static {v1, v2}, Lb9/c$c;->b(Lb9/c$c;Z)Z

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, Lb9/c$c$a;->c:Lb9/c$c;

    .line 25
    .line 26
    iget-object v1, v1, Lb9/c$c;->e:Lb9/c;

    .line 27
    .line 28
    invoke-static {v1}, Lb9/c;->i(Lb9/c;)I

    .line 29
    .line 30
    .line 31
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    invoke-super {p0}, Lokio/ForwardingSink;->close()V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lb9/c$c$a;->b:Lc9/b$e;

    .line 36
    .line 37
    invoke-virtual {v0}, Lc9/b$e;->f()V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :goto_0
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    throw v1
.end method
