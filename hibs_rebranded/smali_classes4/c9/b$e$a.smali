.class public Lc9/b$e$a;
.super Lc9/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc9/b$e;->g(I)Lokio/Sink;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Lc9/b$e;


# direct methods
.method public constructor <init>(Lc9/b$e;Lokio/Sink;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lc9/b$e$a;->b:Lc9/b$e;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lc9/c;-><init>(Lokio/Sink;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public c(Ljava/io/IOException;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lc9/b$e$a;->b:Lc9/b$e;

    .line 2
    .line 3
    iget-object p1, p1, Lc9/b$e;->e:Lc9/b;

    .line 4
    .line 5
    monitor-enter p1

    .line 6
    :try_start_0
    iget-object v0, p0, Lc9/b$e$a;->b:Lc9/b$e;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-static {v0, v1}, Lc9/b$e;->e(Lc9/b$e;Z)Z

    .line 10
    .line 11
    .line 12
    monitor-exit p1

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    throw v0
.end method
