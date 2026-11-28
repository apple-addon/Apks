.class public final LBa/p;
.super Lja/l;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LBa/p$a;,
        LBa/p$b;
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
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation
.end field

.field public final c:Ljava/util/Comparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Comparator<",
            "-TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LKa/b;Ljava/util/Comparator;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LKa/b<",
            "Ljava/util/List<",
            "TT;>;>;",
            "Ljava/util/Comparator<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LBa/p;->b:LKa/b;

    .line 5
    .line 6
    iput-object p2, p0, LBa/p;->c:Ljava/util/Comparator;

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
    new-instance v0, LBa/p$b;

    .line 2
    .line 3
    iget-object v1, p0, LBa/p;->b:LKa/b;

    .line 4
    .line 5
    invoke-virtual {v1}, LKa/b;->F()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, LBa/p;->c:Ljava/util/Comparator;

    .line 10
    .line 11
    invoke-direct {v0, p1, v1, v2}, LBa/p$b;-><init>(Lorg/reactivestreams/Subscriber;ILjava/util/Comparator;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p1, v0}, Lorg/reactivestreams/Subscriber;->onSubscribe(Lorg/reactivestreams/Subscription;)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, LBa/p;->b:LKa/b;

    .line 18
    .line 19
    iget-object v0, v0, LBa/p$b;->b:[LBa/p$a;

    .line 20
    .line 21
    invoke-virtual {p1, v0}, LKa/b;->Q([Lorg/reactivestreams/Subscriber;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
