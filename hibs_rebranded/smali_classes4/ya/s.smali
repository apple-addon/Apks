.class public final Lya/s;
.super Lya/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lya/s$a;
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
.field public final b:Lra/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/b<",
            "-TT;-",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/y;Lra/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/y<",
            "TT;>;",
            "Lra/b<",
            "-TT;-",
            "Ljava/lang/Throwable;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lya/a;-><init>(Lja/y;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lya/s;->b:Lra/b;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public p1(Lja/v;)V
    .locals 3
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
    new-instance v1, Lya/s$a;

    .line 4
    .line 5
    iget-object v2, p0, Lya/s;->b:Lra/b;

    .line 6
    .line 7
    invoke-direct {v1, p1, v2}, Lya/s$a;-><init>(Lja/v;Lra/b;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1}, Lja/y;->a(Lja/v;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
