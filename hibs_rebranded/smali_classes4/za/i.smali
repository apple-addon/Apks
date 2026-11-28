.class public final Lza/i;
.super Lja/B;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lza/i$a;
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
.field public final a:Lja/y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/y<",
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
.method public constructor <init>(Lja/y;Lra/o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/y<",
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
    iput-object p1, p0, Lza/i;->a:Lja/y;

    .line 5
    .line 6
    iput-object p2, p0, Lza/i;->b:Lra/o;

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
    new-instance v0, Lza/i$a;

    .line 2
    .line 3
    iget-object v1, p0, Lza/i;->b:Lra/o;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, Lza/i$a;-><init>(Lja/I;Lra/o;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v0}, Lja/I;->onSubscribe(Loa/c;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lza/i;->a:Lja/y;

    .line 12
    .line 13
    invoke-interface {p1, v0}, Lja/y;->a(Lja/v;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
