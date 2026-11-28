.class public final LBa/i;
.super Lja/l;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LBa/i$a;,
        LBa/i$d;,
        LBa/i$b;,
        LBa/i$c;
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

.field public final c:I

.field public final d:Z


# direct methods
.method public constructor <init>(LKa/b;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LKa/b<",
            "+TT;>;IZ)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LBa/i;->b:LKa/b;

    .line 5
    .line 6
    iput p2, p0, LBa/i;->c:I

    .line 7
    .line 8
    iput-boolean p3, p0, LBa/i;->d:Z

    .line 9
    .line 10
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
    iget-boolean v0, p0, LBa/i;->d:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LBa/i$d;

    .line 6
    .line 7
    iget-object v1, p0, LBa/i;->b:LKa/b;

    .line 8
    .line 9
    invoke-virtual {v1}, LKa/b;->F()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget v2, p0, LBa/i;->c:I

    .line 14
    .line 15
    invoke-direct {v0, p1, v1, v2}, LBa/i$d;-><init>(Lorg/reactivestreams/Subscriber;II)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance v0, LBa/i$b;

    .line 20
    .line 21
    iget-object v1, p0, LBa/i;->b:LKa/b;

    .line 22
    .line 23
    invoke-virtual {v1}, LKa/b;->F()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    iget v2, p0, LBa/i;->c:I

    .line 28
    .line 29
    invoke-direct {v0, p1, v1, v2}, LBa/i$b;-><init>(Lorg/reactivestreams/Subscriber;II)V

    .line 30
    .line 31
    .line 32
    :goto_0
    invoke-interface {p1, v0}, Lorg/reactivestreams/Subscriber;->onSubscribe(Lorg/reactivestreams/Subscription;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, LBa/i;->b:LKa/b;

    .line 36
    .line 37
    iget-object v0, v0, LBa/i$c;->b:[LBa/i$a;

    .line 38
    .line 39
    invoke-virtual {p1, v0}, LKa/b;->Q([Lorg/reactivestreams/Subscriber;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method
