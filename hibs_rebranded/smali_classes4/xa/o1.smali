.class public final Lxa/o1;
.super Lja/K;
.source "SourceFile"

# interfaces
.implements Lua/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/o1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lja/K<",
        "Ljava/lang/Boolean;",
        ">;",
        "Lua/b<",
        "Ljava/lang/Boolean;",
        ">;"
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

.field public final b:Lorg/reactivestreams/Publisher;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;"
        }
    .end annotation
.end field

.field public final c:Lra/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/d<",
            "-TT;-TT;>;"
        }
    .end annotation
.end field

.field public final d:I


# direct methods
.method public constructor <init>(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lra/d;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;",
            "Lra/d<",
            "-TT;-TT;>;I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/K;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lxa/o1;->a:Lorg/reactivestreams/Publisher;

    .line 5
    .line 6
    iput-object p2, p0, Lxa/o1;->b:Lorg/reactivestreams/Publisher;

    .line 7
    .line 8
    iput-object p3, p0, Lxa/o1;->c:Lra/d;

    .line 9
    .line 10
    iput p4, p0, Lxa/o1;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public Y0(Lja/N;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/N<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lxa/o1$a;

    .line 2
    .line 3
    iget v1, p0, Lxa/o1;->d:I

    .line 4
    .line 5
    iget-object v2, p0, Lxa/o1;->c:Lra/d;

    .line 6
    .line 7
    invoke-direct {v0, p1, v1, v2}, Lxa/o1$a;-><init>(Lja/N;ILra/d;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p1, v0}, Lja/N;->onSubscribe(Loa/c;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lxa/o1;->a:Lorg/reactivestreams/Publisher;

    .line 14
    .line 15
    iget-object v1, p0, Lxa/o1;->b:Lorg/reactivestreams/Publisher;

    .line 16
    .line 17
    invoke-virtual {v0, p1, v1}, Lxa/o1$a;->d(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public d()Lja/l;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/l<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lxa/n1;

    .line 2
    .line 3
    iget-object v1, p0, Lxa/o1;->a:Lorg/reactivestreams/Publisher;

    .line 4
    .line 5
    iget-object v2, p0, Lxa/o1;->b:Lorg/reactivestreams/Publisher;

    .line 6
    .line 7
    iget-object v3, p0, Lxa/o1;->c:Lra/d;

    .line 8
    .line 9
    iget v4, p0, Lxa/o1;->d:I

    .line 10
    .line 11
    invoke-direct {v0, v1, v2, v3, v4}, Lxa/n1;-><init>(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Publisher;Lra/d;I)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method
