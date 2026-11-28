.class public final synthetic LTj/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LTj/b;

.field public final synthetic b:LNj/O;


# direct methods
.method public synthetic constructor <init>(LTj/b;LNj/O;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LTj/c;->a:LTj/b;

    .line 5
    .line 6
    iput-object p2, p0, LTj/c;->b:LNj/O;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    iget-object v0, p0, LTj/c;->a:LTj/b;

    .line 4
    .line 5
    iget-object v1, v0, LTj/b;->b:LZf/v;

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, LTj/c;->b:LNj/O;

    .line 10
    .line 11
    invoke-virtual {p0}, LNj/x0;->Y()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {v1, p0}, LZf/b;->l(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    instance-of p0, p1, Ljava/util/concurrent/CancellationException;

    .line 20
    .line 21
    if-eqz p0, :cond_1

    .line 22
    .line 23
    new-instance p0, LTj/a;

    .line 24
    .line 25
    check-cast p1, Ljava/util/concurrent/CancellationException;

    .line 26
    .line 27
    invoke-direct {p0, p1}, LTj/a;-><init>(Ljava/util/concurrent/CancellationException;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, p0}, LZf/b;->l(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-virtual {v1, p1}, LZf/b;->m(Ljava/lang/Throwable;)Z

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    if-eqz p0, :cond_2

    .line 39
    .line 40
    const/4 p0, 0x1

    .line 41
    iput-boolean p0, v0, LTj/b;->c:Z

    .line 42
    .line 43
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0
.end method
