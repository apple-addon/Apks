.class public LEa/q;
.super Lja/J;
.source "SourceFile"

# interfaces
.implements Loa/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LEa/q$g;,
        LEa/q$e;,
        LEa/q$a;,
        LEa/q$d;,
        LEa/q$b;,
        LEa/q$c;,
        LEa/q$f;
    }
.end annotation


# static fields
.field public static final e:Loa/c;

.field public static final f:Loa/c;


# instance fields
.field public final b:Lja/J;

.field public final c:LMa/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LMa/c<",
            "Lja/l<",
            "Lja/c;",
            ">;>;"
        }
    .end annotation
.end field

.field public d:Loa/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LEa/q$g;

    .line 2
    .line 3
    invoke-direct {v0}, LEa/q$g;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LEa/q;->e:Loa/c;

    .line 7
    .line 8
    invoke-static {}, Loa/d;->a()Loa/c;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sput-object v0, LEa/q;->f:Loa/c;

    .line 13
    .line 14
    return-void
.end method

.method public constructor <init>(Lra/o;Lja/J;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/o<",
            "Lja/l<",
            "Lja/l<",
            "Lja/c;",
            ">;>;",
            "Lja/c;",
            ">;",
            "Lja/J;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/J;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LEa/q;->b:Lja/J;

    .line 5
    .line 6
    invoke-static {}, LMa/h;->M8()LMa/h;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-virtual {p2}, LMa/c;->K8()LMa/c;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    iput-object p2, p0, LEa/q;->c:LMa/c;

    .line 15
    .line 16
    :try_start_0
    invoke-interface {p1, p2}, Lra/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lja/c;

    .line 21
    .line 22
    invoke-virtual {p1}, Lja/c;->C0()Loa/c;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, LEa/q;->d:Loa/c;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    return-void

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    invoke-static {p1}, LHa/k;->e(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    throw p1
.end method


# virtual methods
.method public c()Lja/J$c;
    .locals 4
    .annotation build Lna/f;
    .end annotation

    .line 1
    iget-object v0, p0, LEa/q;->b:Lja/J;

    .line 2
    .line 3
    invoke-virtual {v0}, Lja/J;->c()Lja/J$c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, LMa/h;->M8()LMa/h;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, LMa/c;->K8()LMa/c;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    new-instance v2, LEa/q$a;

    .line 16
    .line 17
    invoke-direct {v2, v0}, LEa/q$a;-><init>(Lja/J$c;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, v2}, Lja/l;->E3(Lra/o;)Lja/l;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    new-instance v3, LEa/q$e;

    .line 25
    .line 26
    invoke-direct {v3, v1, v0}, LEa/q$e;-><init>(LMa/c;Lja/J$c;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, LEa/q;->c:LMa/c;

    .line 30
    .line 31
    invoke-interface {v0, v2}, Lorg/reactivestreams/Subscriber;->onNext(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    return-object v3
.end method

.method public dispose()V
    .locals 1

    .line 1
    iget-object v0, p0, LEa/q;->d:Loa/c;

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
    iget-object v0, p0, LEa/q;->d:Loa/c;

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
