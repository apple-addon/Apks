.class public final LBa/n;
.super Lja/l;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LBa/n$c;,
        LBa/n$a;,
        LBa/n$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lja/l<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final b:LKa/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LKa/b<",
            "+TT;>;"
        }
    .end annotation
.end field

.field public final c:Lra/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/c<",
            "TT;TT;TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LKa/b;Lra/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LKa/b<",
            "+TT;>;",
            "Lra/c<",
            "TT;TT;TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LBa/n;->b:LKa/b;

    .line 5
    .line 6
    iput-object p2, p0, LBa/n;->c:Lra/c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public e6(Lorg/reactivestreams/Subscriber;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Subscriber<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LBa/n$b;

    .line 2
    .line 3
    iget-object v1, p0, LBa/n;->b:LKa/b;

    .line 4
    .line 5
    invoke-virtual {v1}, LKa/b;->F()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, LBa/n;->c:Lra/c;

    .line 10
    .line 11
    invoke-direct {v0, p1, v1, v2}, LBa/n$b;-><init>(Lorg/reactivestreams/Subscriber;ILra/c;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p1, v0}, Lorg/reactivestreams/Subscriber;->onSubscribe(Lorg/reactivestreams/Subscription;)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, LBa/n;->b:LKa/b;

    .line 18
    .line 19
    iget-object v0, v0, LBa/n$b;->k:[LBa/n$a;

    .line 20
    .line 21
    invoke-virtual {p1, v0}, LKa/b;->Q([Lorg/reactivestreams/Subscriber;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
