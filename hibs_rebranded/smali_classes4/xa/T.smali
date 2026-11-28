.class public final Lxa/T;
.super Lxa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/T$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lxa/a<",
        "TT;TT;>;"
    }
.end annotation


# instance fields
.field public final c:Lra/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/g<",
            "-",
            "Lorg/reactivestreams/Subscription;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lra/q;

.field public final e:Lra/a;


# direct methods
.method public constructor <init>(Lja/l;Lra/g;Lra/q;Lra/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;",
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
    invoke-direct {p0, p1}, Lxa/a;-><init>(Lja/l;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lxa/T;->c:Lra/g;

    .line 5
    .line 6
    iput-object p3, p0, Lxa/T;->d:Lra/q;

    .line 7
    .line 8
    iput-object p4, p0, Lxa/T;->e:Lra/a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public e6(Lorg/reactivestreams/Subscriber;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Subscriber<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lxa/a;->b:Lja/l;

    .line 2
    .line 3
    new-instance v1, Lxa/T$a;

    .line 4
    .line 5
    iget-object v2, p0, Lxa/T;->c:Lra/g;

    .line 6
    .line 7
    iget-object v3, p0, Lxa/T;->d:Lra/q;

    .line 8
    .line 9
    iget-object v4, p0, Lxa/T;->e:Lra/a;

    .line 10
    .line 11
    invoke-direct {v1, p1, v2, v3, v4}, Lxa/T$a;-><init>(Lorg/reactivestreams/Subscriber;Lra/g;Lra/q;Lra/a;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lja/l;->d6(Lja/q;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
