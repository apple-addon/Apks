.class public final Lya/i0;
.super Lya/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lya/i0$a;,
        Lya/i0$c;,
        Lya/i0$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U:",
        "Ljava/lang/Object;",
        ">",
        "Lya/a<",
        "TT;TT;>;"
    }
.end annotation


# instance fields
.field public final b:Lja/y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/y<",
            "TU;>;"
        }
    .end annotation
.end field

.field public final c:Lja/y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/y<",
            "+TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/y;Lja/y;Lja/y;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/y<",
            "TT;>;",
            "Lja/y<",
            "TU;>;",
            "Lja/y<",
            "+TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lya/a;-><init>(Lja/y;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lya/i0;->b:Lja/y;

    .line 5
    .line 6
    iput-object p3, p0, Lya/i0;->c:Lja/y;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public p1(Lja/v;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/v<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lya/i0$b;

    .line 2
    .line 3
    iget-object v1, p0, Lya/i0;->c:Lja/y;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, Lya/i0$b;-><init>(Lja/v;Lja/y;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v0}, Lja/v;->onSubscribe(Loa/c;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lya/i0;->b:Lja/y;

    .line 12
    .line 13
    iget-object v1, v0, Lya/i0$b;->b:Lya/i0$c;

    .line 14
    .line 15
    invoke-interface {p1, v1}, Lja/y;->a(Lja/v;)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lya/a;->a:Lja/y;

    .line 19
    .line 20
    invoke-interface {p1, v0}, Lja/y;->a(Lja/v;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
