.class public final Lxa/N0;
.super Lxa/a;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/N0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lxa/a<",
        "TT;TT;>;",
        "Lra/g<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final c:Lra/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/g<",
            "-TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lxa/a;-><init>(Lja/l;)V

    .line 2
    iput-object p0, p0, Lxa/N0;->c:Lra/g;

    return-void
.end method

.method public constructor <init>(Lja/l;Lra/g;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;",
            "Lra/g<",
            "-TT;>;)V"
        }
    .end annotation

    .line 3
    invoke-direct {p0, p1}, Lxa/a;-><init>(Lja/l;)V

    .line 4
    iput-object p2, p0, Lxa/N0;->c:Lra/g;

    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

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
    iget-object v0, p0, Lxa/a;->b:Lja/l;

    .line 2
    .line 3
    new-instance v1, Lxa/N0$a;

    .line 4
    .line 5
    iget-object v2, p0, Lxa/N0;->c:Lra/g;

    .line 6
    .line 7
    invoke-direct {v1, p1, v2}, Lxa/N0$a;-><init>(Lorg/reactivestreams/Subscriber;Lra/g;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lja/l;->d6(Lja/q;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
