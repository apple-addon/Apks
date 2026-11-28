.class public final Lya/g0;
.super Lya/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lya/g0$a;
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


# direct methods
.method public constructor <init>(Lja/y;Lja/y;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/y<",
            "TT;>;",
            "Lja/y<",
            "TU;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lya/a;-><init>(Lja/y;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lya/g0;->b:Lja/y;

    .line 5
    .line 6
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
    new-instance v0, Lya/g0$a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lya/g0$a;-><init>(Lja/v;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Lja/v;->onSubscribe(Loa/c;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lya/g0;->b:Lja/y;

    .line 10
    .line 11
    iget-object v1, v0, Lya/g0$a;->b:Lya/g0$a$a;

    .line 12
    .line 13
    invoke-interface {p1, v1}, Lja/y;->a(Lja/v;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lya/a;->a:Lja/y;

    .line 17
    .line 18
    invoke-interface {p1, v0}, Lja/y;->a(Lja/v;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
