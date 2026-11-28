.class public final Lxa/o0$c;
.super Lqa/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxa/o0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "T:",
        "Ljava/lang/Object;",
        ">",
        "Lqa/b<",
        "TK;TT;>;"
    }
.end annotation


# instance fields
.field public final c:Lxa/o0$d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lxa/o0$d<",
            "TT;TK;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Object;Lxa/o0$d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;",
            "Lxa/o0$d<",
            "TT;TK;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lqa/b;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lxa/o0$c;->c:Lxa/o0$d;

    .line 5
    .line 6
    return-void
.end method

.method public static H8(Ljava/lang/Object;ILxa/o0$b;Z)Lxa/o0$c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "K:",
            "Ljava/lang/Object;",
            ">(TK;I",
            "Lxa/o0$b<",
            "*TK;TT;>;Z)",
            "Lxa/o0$c<",
            "TK;TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lxa/o0$d;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p0, p3}, Lxa/o0$d;-><init>(ILxa/o0$b;Ljava/lang/Object;Z)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Lxa/o0$c;

    .line 7
    .line 8
    invoke-direct {p1, p0, v0}, Lxa/o0$c;-><init>(Ljava/lang/Object;Lxa/o0$d;)V

    .line 9
    .line 10
    .line 11
    return-object p1
.end method


# virtual methods
.method public e6(Lorg/reactivestreams/Subscriber;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Subscriber<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lxa/o0$c;->c:Lxa/o0$d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lxa/o0$d;->subscribe(Lorg/reactivestreams/Subscriber;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onComplete()V
    .locals 1

    .line 1
    iget-object v0, p0, Lxa/o0$c;->c:Lxa/o0$d;

    .line 2
    .line 3
    invoke-virtual {v0}, Lxa/o0$d;->onComplete()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lxa/o0$c;->c:Lxa/o0$d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lxa/o0$d;->onError(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lxa/o0$c;->c:Lxa/o0$d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lxa/o0$d;->onNext(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
