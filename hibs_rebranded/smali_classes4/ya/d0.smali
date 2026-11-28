.class public final Lya/d0;
.super Lya/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lya/d0$a;,
        Lya/d0$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lya/a<",
        "TT;TT;>;"
    }
.end annotation


# instance fields
.field public final b:Lja/J;


# direct methods
.method public constructor <init>(Lja/y;Lja/J;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/y<",
            "TT;>;",
            "Lja/J;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lya/a;-><init>(Lja/y;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lya/d0;->b:Lja/J;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public p1(Lja/v;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/v<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lya/d0$a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lya/d0$a;-><init>(Lja/v;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Lja/v;->onSubscribe(Loa/c;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, v0, Lya/d0$a;->a:Lsa/g;

    .line 10
    .line 11
    iget-object v1, p0, Lya/d0;->b:Lja/J;

    .line 12
    .line 13
    new-instance v2, Lya/d0$b;

    .line 14
    .line 15
    iget-object v3, p0, Lya/a;->a:Lja/y;

    .line 16
    .line 17
    invoke-direct {v2, v0, v3}, Lya/d0$b;-><init>(Lja/v;Lja/y;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, v2}, Lja/J;->e(Ljava/lang/Runnable;)Loa/c;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p1, v0}, Lsa/g;->a(Loa/c;)Z

    .line 25
    .line 26
    .line 27
    return-void
.end method
