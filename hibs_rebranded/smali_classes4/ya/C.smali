.class public final Lya/C;
.super Lja/B;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lya/C$a;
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
            "Ljava/lang/Iterable<",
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
            "Ljava/lang/Iterable<",
            "+TR;>;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/B;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lya/C;->a:Lja/y;

    .line 5
    .line 6
    iput-object p2, p0, Lya/C;->b:Lra/o;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public subscribeActual(Lja/I;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TR;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lya/C;->a:Lja/y;

    .line 2
    .line 3
    new-instance v1, Lya/C$a;

    .line 4
    .line 5
    iget-object v2, p0, Lya/C;->b:Lra/o;

    .line 6
    .line 7
    invoke-direct {v1, p1, v2}, Lya/C$a;-><init>(Lja/I;Lra/o;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1}, Lja/y;->a(Lja/v;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
