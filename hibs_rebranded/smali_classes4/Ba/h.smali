.class public final LBa/h;
.super LKa/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LBa/h$a;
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
.field public final a:Lorg/reactivestreams/Publisher;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;"
        }
    .end annotation
.end field

.field public final b:I

.field public final c:I


# direct methods
.method public constructor <init>(Lorg/reactivestreams/Publisher;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;II)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LKa/b;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LBa/h;->a:Lorg/reactivestreams/Publisher;

    .line 5
    .line 6
    iput p2, p0, LBa/h;->b:I

    .line 7
    .line 8
    iput p3, p0, LBa/h;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public F()I
    .locals 1

    .line 1
    iget v0, p0, LBa/h;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public Q([Lorg/reactivestreams/Subscriber;)V
    .locals 3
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
    iget-object v0, p0, LBa/h;->a:Lorg/reactivestreams/Publisher;

    .line 9
    .line 10
    new-instance v1, LBa/h$a;

    .line 11
    .line 12
    iget v2, p0, LBa/h;->c:I

    .line 13
    .line 14
    invoke-direct {v1, p1, v2}, LBa/h$a;-><init>([Lorg/reactivestreams/Subscriber;I)V

    .line 15
    .line 16
    .line 17
    invoke-interface {v0, v1}, Lorg/reactivestreams/Publisher;->subscribe(Lorg/reactivestreams/Subscriber;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
