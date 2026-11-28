.class public final LB1/i$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LB1/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "LB1/i$d;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final b:LB1/i$d;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final c:Ljava/io/File;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final d:Ljava/util/concurrent/atomic/AtomicBoolean;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final synthetic e:LB1/i;


# direct methods
.method public constructor <init>(LB1/i;Ljava/lang/String;LB1/i$d;Ljava/io/File;Ljava/util/concurrent/atomic/AtomicBoolean;)V
    .locals 1
    .param p1    # LB1/i;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # LB1/i$d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Ljava/io/File;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LB1/i$d;",
            "Ljava/io/File;",
            "Ljava/util/concurrent/atomic/AtomicBoolean;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "taskChunk"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "downloadTempFile"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "cancel"

    .line 17
    .line 18
    invoke-static {p5, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, LB1/i$b;->e:LB1/i;

    .line 22
    .line 23
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object p2, p0, LB1/i$b;->a:Ljava/lang/String;

    .line 27
    .line 28
    iput-object p3, p0, LB1/i$b;->b:LB1/i$d;

    .line 29
    .line 30
    iput-object p4, p0, LB1/i$b;->c:Ljava/io/File;

    .line 31
    .line 32
    iput-object p5, p0, LB1/i$b;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public a()LB1/i$d;
    .locals 10
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, LB1/i$b;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v1, LA1/f;->a:LA1/f;

    .line 10
    .line 11
    iget-object v0, p0, LB1/i$b;->e:LB1/i;

    .line 12
    .line 13
    invoke-static {v0}, LB1/i;->k(LB1/i;)Ly1/n;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Ly1/n;->a()Lokhttp3/OkHttpClient;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    iget-object v3, p0, LB1/i$b;->a:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v0, p0, LB1/i$b;->b:LB1/i$d;

    .line 24
    .line 25
    invoke-virtual {v0}, LB1/i$d;->h()J

    .line 26
    .line 27
    .line 28
    move-result-wide v4

    .line 29
    iget-object v0, p0, LB1/i$b;->b:LB1/i$d;

    .line 30
    .line 31
    invoke-virtual {v0}, LB1/i$d;->h()J

    .line 32
    .line 33
    .line 34
    move-result-wide v6

    .line 35
    iget-object v0, p0, LB1/i$b;->b:LB1/i$d;

    .line 36
    .line 37
    invoke-virtual {v0}, LB1/i$d;->g()J

    .line 38
    .line 39
    .line 40
    move-result-wide v8

    .line 41
    add-long/2addr v6, v8

    .line 42
    iget-object v8, p0, LB1/i$b;->c:Ljava/io/File;

    .line 43
    .line 44
    invoke-virtual/range {v1 .. v8}, LA1/f;->d(Lokhttp3/OkHttpClient;Ljava/lang/String;JJLjava/io/File;)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, LB1/i$b;->b:LB1/i$d;

    .line 48
    .line 49
    return-object v0

    .line 50
    :cond_0
    new-instance v0, Ljava/lang/InterruptedException;

    .line 51
    .line 52
    const-string v1, "is cancel"

    .line 53
    .line 54
    invoke-direct {v0, v1}, Ljava/lang/InterruptedException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw v0
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LB1/i$b;->a()LB1/i$d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
