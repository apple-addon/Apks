.class public final Lxa/U0;
.super Lja/l;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/U0$b;,
        Lxa/U0$c;,
        Lxa/U0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lja/l<",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# instance fields
.field public final b:I

.field public final c:I


# direct methods
.method public constructor <init>(II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lja/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lxa/U0;->b:I

    .line 5
    .line 6
    add-int/2addr p1, p2

    .line 7
    iput p1, p0, Lxa/U0;->c:I

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public e6(Lorg/reactivestreams/Subscriber;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Subscriber<",
            "-",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lua/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lxa/U0$b;

    .line 6
    .line 7
    move-object v1, p1

    .line 8
    check-cast v1, Lua/a;

    .line 9
    .line 10
    iget v2, p0, Lxa/U0;->b:I

    .line 11
    .line 12
    iget v3, p0, Lxa/U0;->c:I

    .line 13
    .line 14
    invoke-direct {v0, v1, v2, v3}, Lxa/U0$b;-><init>(Lua/a;II)V

    .line 15
    .line 16
    .line 17
    invoke-interface {p1, v0}, Lorg/reactivestreams/Subscriber;->onSubscribe(Lorg/reactivestreams/Subscription;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance v0, Lxa/U0$c;

    .line 22
    .line 23
    iget v1, p0, Lxa/U0;->b:I

    .line 24
    .line 25
    iget v2, p0, Lxa/U0;->c:I

    .line 26
    .line 27
    invoke-direct {v0, p1, v1, v2}, Lxa/U0$c;-><init>(Lorg/reactivestreams/Subscriber;II)V

    .line 28
    .line 29
    .line 30
    invoke-interface {p1, v0}, Lorg/reactivestreams/Subscriber;->onSubscribe(Lorg/reactivestreams/Subscription;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    return-void
.end method
