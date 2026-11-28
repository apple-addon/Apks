.class public final Lza/r;
.super Lja/B;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lza/r$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Lja/B<",
        "TR;>;"
    }
.end annotation


# instance fields
.field public final a:Lja/Q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/Q<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:Lra/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "+TR;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/Q;Lra/o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/Q<",
            "TT;>;",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "+TR;>;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/B;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lza/r;->a:Lja/Q;

    .line 5
    .line 6
    iput-object p2, p0, Lza/r;->b:Lra/o;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public subscribeActual(Lja/I;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TR;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lza/r$a;

    .line 2
    .line 3
    iget-object v1, p0, Lza/r;->b:Lra/o;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, Lza/r$a;-><init>(Lja/I;Lra/o;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v0}, Lja/I;->onSubscribe(Loa/c;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lza/r;->a:Lja/Q;

    .line 12
    .line 13
    invoke-interface {p1, v0}, Lja/Q;->a(Lja/N;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
