.class public final Lxa/A;
.super Lxa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/A$a;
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
.field public final c:Lja/i;


# direct methods
.method public constructor <init>(Lja/l;Lja/i;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;",
            "Lja/i;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lxa/a;-><init>(Lja/l;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lxa/A;->c:Lja/i;

    .line 5
    .line 6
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
    iget-object v0, p0, Lxa/a;->b:Lja/l;

    .line 2
    .line 3
    new-instance v1, Lxa/A$a;

    .line 4
    .line 5
    iget-object v2, p0, Lxa/A;->c:Lja/i;

    .line 6
    .line 7
    invoke-direct {v1, p1, v2}, Lxa/A$a;-><init>(Lorg/reactivestreams/Subscriber;Lja/i;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lja/l;->d6(Lja/q;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
