.class public final LBa/l;
.super LKa/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LBa/l$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LKa/b<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:LKa/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LKa/b<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:Lra/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/g<",
            "-TT;>;"
        }
    .end annotation
.end field

.field public final c:Lra/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/g<",
            "-TT;>;"
        }
    .end annotation
.end field

.field public final d:Lra/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Lra/a;

.field public final f:Lra/a;

.field public final g:Lra/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/g<",
            "-",
            "Lorg/reactivestreams/Subscription;",
            ">;"
        }
    .end annotation
.end field

.field public final h:Lra/q;

.field public final i:Lra/a;


# direct methods
.method public constructor <init>(LKa/b;Lra/g;Lra/g;Lra/g;Lra/a;Lra/a;Lra/g;Lra/q;Lra/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LKa/b<",
            "TT;>;",
            "Lra/g<",
            "-TT;>;",
            "Lra/g<",
            "-TT;>;",
            "Lra/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;",
            "Lra/a;",
            "Lra/a;",
            "Lra/g<",
            "-",
            "Lorg/reactivestreams/Subscription;",
            ">;",
            "Lra/q;",
            "Lra/a;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LKa/b;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LBa/l;->a:LKa/b;

    .line 5
    .line 6
    const-string p1, "onNext is null"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Lra/g;

    .line 13
    .line 14
    iput-object p1, p0, LBa/l;->b:Lra/g;

    .line 15
    .line 16
    const-string p1, "onAfterNext is null"

    .line 17
    .line 18
    invoke-static {p3, p1}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lra/g;

    .line 23
    .line 24
    iput-object p1, p0, LBa/l;->c:Lra/g;

    .line 25
    .line 26
    const-string p1, "onError is null"

    .line 27
    .line 28
    invoke-static {p4, p1}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Lra/g;

    .line 33
    .line 34
    iput-object p1, p0, LBa/l;->d:Lra/g;

    .line 35
    .line 36
    const-string p1, "onComplete is null"

    .line 37
    .line 38
    invoke-static {p5, p1}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Lra/a;

    .line 43
    .line 44
    iput-object p1, p0, LBa/l;->e:Lra/a;

    .line 45
    .line 46
    const-string p1, "onAfterTerminated is null"

    .line 47
    .line 48
    invoke-static {p6, p1}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Lra/a;

    .line 53
    .line 54
    iput-object p1, p0, LBa/l;->f:Lra/a;

    .line 55
    .line 56
    const-string p1, "onSubscribe is null"

    .line 57
    .line 58
    invoke-static {p7, p1}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    check-cast p1, Lra/g;

    .line 63
    .line 64
    iput-object p1, p0, LBa/l;->g:Lra/g;

    .line 65
    .line 66
    const-string p1, "onRequest is null"

    .line 67
    .line 68
    invoke-static {p8, p1}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    check-cast p1, Lra/q;

    .line 73
    .line 74
    iput-object p1, p0, LBa/l;->h:Lra/q;

    .line 75
    .line 76
    const-string p1, "onCancel is null"

    .line 77
    .line 78
    invoke-static {p9, p1}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    check-cast p1, Lra/a;

    .line 83
    .line 84
    iput-object p1, p0, LBa/l;->i:Lra/a;

    .line 85
    .line 86
    return-void
.end method


# virtual methods
.method public F()I
    .locals 1

    .line 1
    iget-object v0, p0, LBa/l;->a:LKa/b;

    .line 2
    .line 3
    invoke-virtual {v0}, LKa/b;->F()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public Q([Lorg/reactivestreams/Subscriber;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lorg/reactivestreams/Subscriber<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LKa/b;->U([Lorg/reactivestreams/Subscriber;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    array-length v0, p1

    .line 9
    new-array v1, v0, [Lorg/reactivestreams/Subscriber;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    if-ge v2, v0, :cond_1

    .line 13
    .line 14
    new-instance v3, LBa/l$a;

    .line 15
    .line 16
    aget-object v4, p1, v2

    .line 17
    .line 18
    invoke-direct {v3, v4, p0}, LBa/l$a;-><init>(Lorg/reactivestreams/Subscriber;LBa/l;)V

    .line 19
    .line 20
    .line 21
    aput-object v3, v1, v2

    .line 22
    .line 23
    add-int/lit8 v2, v2, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    iget-object p1, p0, LBa/l;->a:LKa/b;

    .line 27
    .line 28
    invoke-virtual {p1, v1}, LKa/b;->Q([Lorg/reactivestreams/Subscriber;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
