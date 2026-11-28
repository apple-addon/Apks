.class public final LKh/p;
.super LKh/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LKh/p$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LKh/a<",
        "TT;TT;>;"
    }
.end annotation


# instance fields
.field public final b:Lzh/l;

.field public final c:I


# direct methods
.method public constructor <init>(Lzh/i;Lzh/l;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LKh/a;-><init>(Lzh/j;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LKh/p;->b:Lzh/l;

    .line 5
    .line 6
    iput p3, p0, LKh/p;->c:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final k(Lzh/k;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/k<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LKh/p;->b:Lzh/l;

    .line 2
    .line 3
    instance-of v1, v0, LOh/p;

    .line 4
    .line 5
    iget-object v2, p0, LKh/a;->a:Lzh/j;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-interface {v2, p1}, Lzh/j;->d(Lzh/k;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {v0}, Lzh/l;->b()Lzh/l$b;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, LKh/p$a;

    .line 18
    .line 19
    iget p0, p0, LKh/p;->c:I

    .line 20
    .line 21
    invoke-direct {v1, p1, v0, p0}, LKh/p$a;-><init>(Lzh/k;Lzh/l$b;I)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v2, v1}, Lzh/j;->d(Lzh/k;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
