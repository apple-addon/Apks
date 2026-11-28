.class public final Lya/N;
.super Lya/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lya/N$a;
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


# direct methods
.method public constructor <init>(Lja/y;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/y<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lya/a;-><init>(Lja/y;)V

    .line 2
    .line 3
    .line 4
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
    iget-object v0, p0, Lya/a;->a:Lja/y;

    .line 2
    .line 3
    new-instance v1, Lya/N$a;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Lya/N$a;-><init>(Lja/v;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lja/y;->a(Lja/v;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
