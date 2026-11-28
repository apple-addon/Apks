.class public final Ls8/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LB8/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ls8/a$a;
    }
.end annotation


# instance fields
.field public final a:Landroid/util/ArrayMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/ArrayMap<",
            "LB8/b;",
            "LAh/b;",
            ">;"
        }
    .end annotation
.end field

.field public final b:LIh/t;

.field public c:LIh/e$b;

.field public final d:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/util/ArrayMap;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/util/ArrayMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Ls8/a;->a:Landroid/util/ArrayMap;

    .line 10
    .line 11
    new-instance v0, LG8/v;

    .line 12
    .line 13
    invoke-direct {v0, p0}, LG8/v;-><init>(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    sget-object v1, Lzh/a;->BUFFER:Lzh/a;

    .line 17
    .line 18
    invoke-static {v0, v1}, Lzh/c;->c(Lzh/e;Lzh/a;)LIh/e;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Lzh/c;->e(Lzh/l;)LIh/n;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Lzh/c;->f()LIh/r;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    new-instance v1, LIh/t;

    .line 35
    .line 36
    invoke-direct {v1, v0}, LIh/t;-><init>(LIh/r;)V

    .line 37
    .line 38
    .line 39
    iput-object v1, p0, Ls8/a;->b:LIh/t;

    .line 40
    .line 41
    const-string v0, "DownloadErrorHandler"

    .line 42
    .line 43
    iput-object v0, p0, Ls8/a;->d:Ljava/lang/String;

    .line 44
    .line 45
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final b(LB8/a;)V
    .locals 1

    .line 1
    iget-object p0, p0, Ls8/a;->c:LIh/e$b;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LIh/e$b;->b:LEh/e;

    .line 6
    .line 7
    invoke-virtual {v0}, LEh/e;->e()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-interface {p0, p1}, Lzh/b;->c(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method
