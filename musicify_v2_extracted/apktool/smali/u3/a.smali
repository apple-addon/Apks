.class public final Lu3/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/AutoCloseable;
.implements LNj/G;


# instance fields
.field public final a:Lei/e;


# direct methods
.method public constructor <init>(Lei/e;)V
    .locals 1

    .line 1
    const-string v0, "coroutineContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lu3/a;->a:Lei/e;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final close()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object p0, p0, Lu3/a;->a:Lei/e;

    .line 3
    .line 4
    invoke-static {p0, v0}, LNj/u0;->e(Lei/e;Ljava/util/concurrent/CancellationException;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final getCoroutineContext()Lei/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lu3/a;->a:Lei/e;

    .line 2
    .line 3
    return-object p0
.end method
