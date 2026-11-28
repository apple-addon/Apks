.class public Lc6/d$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc6/d;->H(Lc6/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/I<",
        "Lretrofit2/Response<",
        "Ljava/lang/Void;",
        ">;>;"
    }
.end annotation


# instance fields
.field public a:Loa/c;

.field public final synthetic b:Lc6/a;

.field public final synthetic c:Lc6/d;


# direct methods
.method public constructor <init>(Lc6/d;Lc6/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lc6/d$b;->c:Lc6/d;

    .line 2
    .line 3
    iput-object p2, p0, Lc6/d$b;->b:Lc6/a;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Lretrofit2/Response;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lretrofit2/Response<",
            "Ljava/lang/Void;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lc6/d$b;->c:Lc6/d;

    .line 2
    .line 3
    invoke-static {p1}, Lc6/d;->b(Lc6/d;)Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Lc6/f;->a(Landroid/content/Context;)Z

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lc6/d$b;->c:Lc6/d;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {p1, v0}, Lc6/d;->c(Lc6/d;Lc6/e;)Lc6/e;

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lc6/d$b;->c:Lc6/d;

    .line 17
    .line 18
    invoke-static {p1, v0}, Lc6/d;->d(Lc6/d;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    new-instance p1, Lc6/b;

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    const-string v1, ""

    .line 25
    .line 26
    invoke-direct {p1, v0, v1}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lc6/d$b;->b:Lc6/a;

    .line 30
    .line 31
    invoke-interface {v0, p1}, Lc6/a;->onSuccess(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lc6/d$b;->a:Loa/c;

    .line 35
    .line 36
    invoke-interface {p1}, Loa/c;->dispose()V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public onComplete()V
    .locals 1

    .line 1
    iget-object v0, p0, Lc6/d$b;->a:Loa/c;

    .line 2
    .line 3
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lc6/d$b;->c:Lc6/d;

    .line 2
    .line 3
    iget-object v1, p0, Lc6/d$b;->b:Lc6/a;

    .line 4
    .line 5
    invoke-static {v0, p1, v1}, Lc6/d;->e(Lc6/d;Ljava/lang/Throwable;Lc6/a;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lc6/d$b;->a:Loa/c;

    .line 9
    .line 10
    invoke-interface {p1}, Loa/c;->dispose()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public bridge synthetic onNext(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lretrofit2/Response;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lc6/d$b;->a(Lretrofit2/Response;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lc6/d$b;->a:Loa/c;

    .line 2
    .line 3
    return-void
.end method
