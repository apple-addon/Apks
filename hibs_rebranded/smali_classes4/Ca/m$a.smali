.class public final LCa/m$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/N;
.implements Loa/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LCa/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lja/N<",
        "TT;>;",
        "Loa/c;"
    }
.end annotation


# instance fields
.field public final a:Lja/N;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/N<",
            "-TT;>;"
        }
    .end annotation
.end field

.field public final b:Lra/a;

.field public c:Loa/c;


# direct methods
.method public constructor <init>(Lja/N;Lra/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/N<",
            "-TT;>;",
            "Lra/a;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LCa/m$a;->a:Lja/N;

    .line 5
    .line 6
    iput-object p2, p0, LCa/m$a;->b:Lra/a;

    .line 7
    .line 8
    return-void
.end method

.method private a()V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, LCa/m$a;->b:Lra/a;

    .line 2
    .line 3
    invoke-interface {v0}, Lra/a;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :catchall_0
    move-exception v0

    .line 8
    invoke-static {v0}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->Y(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    :goto_0
    return-void
.end method


# virtual methods
.method public dispose()V
    .locals 1

    .line 1
    iget-object v0, p0, LCa/m$a;->c:Loa/c;

    .line 2
    .line 3
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public isDisposed()Z
    .locals 1

    .line 1
    iget-object v0, p0, LCa/m$a;->c:Loa/c;

    .line 2
    .line 3
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, LCa/m$a;->a:Lja/N;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lja/N;->onError(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LCa/m$a;->a()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, LCa/m$a;->c:Loa/c;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lsa/d;->h(Loa/c;Loa/c;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, LCa/m$a;->c:Loa/c;

    .line 10
    .line 11
    iget-object p1, p0, LCa/m$a;->a:Lja/N;

    .line 12
    .line 13
    invoke-interface {p1, p0}, Lja/N;->onSubscribe(Loa/c;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LCa/m$a;->a:Lja/N;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lja/N;->onSuccess(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LCa/m$a;->a()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
