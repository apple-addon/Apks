.class public final Lg5/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lf5/b;


# instance fields
.field public final a:LDg/a;


# direct methods
.method public constructor <init>(LDg/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lg5/b;->a:LDg/a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final F0(ZLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(Z",
            "Loi/p<",
            "-",
            "Landroidx/room/G;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lg5/b;->a:LDg/a;

    .line 2
    .line 3
    iget-object p0, p0, LDg/a;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lp5/c;

    .line 6
    .line 7
    invoke-interface {p0}, Lp5/c;->getDatabaseName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    new-instance p1, Lg5/c;

    .line 11
    .line 12
    new-instance v0, Lg5/a;

    .line 13
    .line 14
    invoke-interface {p0}, Lp5/c;->getWritableDatabase()Lp5/b;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-direct {v0, p0}, Lg5/a;-><init>(Lp5/b;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p1, v0}, Lg5/c;-><init>(Lg5/a;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {p2, p1, p3}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public final close()V
    .locals 0

    .line 1
    iget-object p0, p0, Lg5/b;->a:LDg/a;

    .line 2
    .line 3
    iget-object p0, p0, LDg/a;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lp5/c;

    .line 6
    .line 7
    invoke-interface {p0}, Ljava/io/Closeable;->close()V

    .line 8
    .line 9
    .line 10
    return-void
.end method
