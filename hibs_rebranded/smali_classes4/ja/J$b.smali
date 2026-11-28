.class public final Lja/J$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Loa/c;
.implements Ljava/lang/Runnable;
.implements LNa/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lja/J;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:Ljava/lang/Runnable;
    .annotation build Lna/f;
    .end annotation
.end field

.field public final b:Lja/J$c;
    .annotation build Lna/f;
    .end annotation
.end field

.field public volatile c:Z


# direct methods
.method public constructor <init>(Ljava/lang/Runnable;Lja/J$c;)V
    .locals 0
    .param p1    # Ljava/lang/Runnable;
        .annotation build Lna/f;
        .end annotation
    .end param
    .param p2    # Lja/J$c;
        .annotation build Lna/f;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lja/J$b;->a:Ljava/lang/Runnable;

    .line 5
    .line 6
    iput-object p2, p0, Lja/J$b;->b:Lja/J$c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Runnable;
    .locals 1

    .line 1
    iget-object v0, p0, Lja/J$b;->a:Ljava/lang/Runnable;

    .line 2
    .line 3
    return-object v0
.end method

.method public dispose()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lja/J$b;->c:Z

    .line 3
    .line 4
    iget-object v0, p0, Lja/J$b;->b:Lja/J$c;

    .line 5
    .line 6
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public isDisposed()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lja/J$b;->c:Z

    .line 2
    .line 3
    return v0
.end method

.method public run()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lja/J$b;->c:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    :try_start_0
    iget-object v0, p0, Lja/J$b;->a:Ljava/lang/Runnable;

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    invoke-static {v0}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lja/J$b;->b:Lja/J$c;

    .line 16
    .line 17
    invoke-interface {v1}, Loa/c;->dispose()V

    .line 18
    .line 19
    .line 20
    invoke-static {v0}, LHa/k;->e(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    throw v0

    .line 25
    :cond_0
    :goto_0
    return-void
.end method
