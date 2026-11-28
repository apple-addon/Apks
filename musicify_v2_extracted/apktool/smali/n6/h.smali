.class public final Ln6/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljk/f;
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljk/f;",
        "Loi/l<",
        "Ljava/lang/Throwable;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Ljk/e;

.field public final b:LNj/l;


# direct methods
.method public constructor <init>(Ljk/e;LNj/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ln6/h;->a:Ljk/e;

    .line 5
    .line 6
    iput-object p2, p0, Ln6/h;->b:LNj/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    :try_start_0
    iget-object p0, p0, Ln6/h;->a:Ljk/e;

    .line 4
    .line 5
    invoke-interface {p0}, Ljk/e;->cancel()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    :catchall_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    .line 10
    return-object p0
.end method

.method public final onFailure(Ljk/e;Ljava/io/IOException;)V
    .locals 0

    .line 1
    invoke-interface {p1}, Ljk/e;->isCanceled()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    invoke-static {p2}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object p0, p0, Ln6/h;->b:LNj/l;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final onResponse(Ljk/e;Ljk/D;)V
    .locals 0

    .line 1
    iget-object p0, p0, Ln6/h;->b:LNj/l;

    .line 2
    .line 3
    invoke-virtual {p0, p2}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
