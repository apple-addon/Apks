.class public Lca/m$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lca/a;
.implements Lca/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lca/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lca/m$a$a;,
        Lca/m$a$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lca/a<",
        "TT;>;",
        "Lca/h<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lca/e;

.field public b:Lca/m$a$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lca/m<",
            "TT;>.a.b;"
        }
    .end annotation
.end field

.field public c:Lca/m$a$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lca/m<",
            "TT;>.a.a;"
        }
    .end annotation
.end field

.field public final synthetic d:Lca/m;


# direct methods
.method public constructor <init>(Lca/m;Lca/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lca/m$a;->d:Lca/m;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lca/m$a;->a:Lca/e;

    .line 7
    .line 8
    invoke-static {p1}, Lca/m;->a(Lca/m;)Lca/k;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    if-eqz p2, :cond_0

    .line 13
    .line 14
    new-instance p2, Lca/m$a$a;

    .line 15
    .line 16
    invoke-direct {p2, p0}, Lca/m$a$a;-><init>(Lca/m$a;)V

    .line 17
    .line 18
    .line 19
    iput-object p2, p0, Lca/m$a;->c:Lca/m$a$a;

    .line 20
    .line 21
    invoke-static {p1}, Lca/m;->b(Lca/m;)Lca/i;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    new-instance p1, Lca/m$a$b;

    .line 28
    .line 29
    invoke-direct {p1, p0}, Lca/m$a$b;-><init>(Lca/m$a;)V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, Lca/m$a;->b:Lca/m$a$b;

    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method public static synthetic c(Lca/m$a;)Lca/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lca/m$a;->a:Lca/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic d(Lca/m$a;Ljava/lang/Throwable;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lca/m$a;->f(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lca/m$a;->d:Lca/m;

    .line 2
    .line 3
    invoke-static {v0}, Lca/m;->c(Lca/m;)Lca/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lca/m$a;->g(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {p0, p1}, Lca/m$a;->e(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    :goto_0
    return-void
.end method

.method public b()Lca/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lca/a<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lca/m$a;->d:Lca/m;

    .line 2
    .line 3
    invoke-static {v0}, Lca/m;->d(Lca/m;)Lca/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public e(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lca/m$a;->a:Lca/e;

    .line 2
    .line 3
    invoke-virtual {v0}, Lca/e;->isCanceled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lca/m$a;->d:Lca/m;

    .line 10
    .line 11
    invoke-static {v0}, Lca/m;->a(Lca/m;)Lca/k;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lca/m$a;->d:Lca/m;

    .line 18
    .line 19
    invoke-static {v0}, Lca/m;->a(Lca/m;)Lca/k;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, Lca/m$a;->c:Lca/m$a$a;

    .line 24
    .line 25
    invoke-interface {v0, v1, p1}, Lca/k;->a(Lca/j;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    :try_start_0
    iget-object v0, p0, Lca/m$a;->d:Lca/m;

    .line 30
    .line 31
    invoke-static {v0}, Lca/m;->d(Lca/m;)Lca/a;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-interface {v0, p1}, Lca/a;->a(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Error; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :catch_0
    move-exception p1

    .line 40
    goto :goto_0

    .line 41
    :catch_1
    move-exception p1

    .line 42
    :goto_0
    const-string v0, "Observer failed without an ErrorObserver set"

    .line 43
    .line 44
    invoke-virtual {p0, p1, v0}, Lca/m$a;->f(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    :cond_1
    :goto_1
    return-void
.end method

.method public final f(Ljava/lang/Throwable;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lca/m$a;->d:Lca/m;

    .line 2
    .line 3
    invoke-static {v0}, Lca/m;->b(Lca/m;)Lca/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    iget-object p2, p0, Lca/m$a;->a:Lca/e;

    .line 10
    .line 11
    invoke-virtual {p2}, Lca/e;->isCanceled()Z

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    if-nez p2, :cond_1

    .line 16
    .line 17
    iget-object p2, p0, Lca/m$a;->d:Lca/m;

    .line 18
    .line 19
    invoke-static {p2}, Lca/m;->a(Lca/m;)Lca/k;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    if-eqz p2, :cond_0

    .line 24
    .line 25
    iget-object p2, p0, Lca/m$a;->d:Lca/m;

    .line 26
    .line 27
    invoke-static {p2}, Lca/m;->a(Lca/m;)Lca/k;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    iget-object v0, p0, Lca/m$a;->b:Lca/m$a$b;

    .line 32
    .line 33
    invoke-interface {p2, v0, p1}, Lca/k;->a(Lca/j;Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object p2, p0, Lca/m$a;->d:Lca/m;

    .line 38
    .line 39
    invoke-static {p2}, Lca/m;->b(Lca/m;)Lca/i;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    invoke-interface {p2, p1}, Lca/i;->onError(Ljava/lang/Throwable;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    :goto_0
    return-void

    .line 47
    :cond_2
    new-instance v0, Ljava/lang/RuntimeException;

    .line 48
    .line 49
    invoke-direct {v0, p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 53
    .line 54
    .line 55
    throw v0
.end method

.method public final g(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lca/m$a;->a:Lca/e;

    .line 2
    .line 3
    invoke-virtual {v0}, Lca/e;->isCanceled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    :try_start_0
    iget-object v0, p0, Lca/m$a;->d:Lca/m;

    .line 11
    .line 12
    invoke-static {v0}, Lca/m;->c(Lca/m;)Lca/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0, p1}, Lca/g;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p0, p1}, Lca/m$a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    const-string v0, "Transformer failed without an ErrorObserver set"

    .line 26
    .line 27
    invoke-virtual {p0, p1, v0}, Lca/m$a;->f(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    return-void
.end method
