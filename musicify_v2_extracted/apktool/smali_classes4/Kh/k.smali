.class public final LKh/k;
.super LKh/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LKh/k$a;,
        LKh/k$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U:",
        "Ljava/lang/Object;",
        ">",
        "LKh/a<",
        "TT;TU;>;"
    }
.end annotation


# instance fields
.field public final b:LDh/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/g<",
            "-TT;+",
            "Lzh/j<",
            "+TU;>;>;"
        }
    .end annotation
.end field

.field public final c:I

.field public final d:I


# direct methods
.method public constructor <init>(Lzh/i;LDh/g;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LKh/a;-><init>(Lzh/j;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LKh/k;->b:LDh/g;

    .line 5
    .line 6
    iput p3, p0, LKh/k;->c:I

    .line 7
    .line 8
    iput p4, p0, LKh/k;->d:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final k(Lzh/k;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/k<",
            "-TU;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LKh/a;->a:Lzh/j;

    .line 2
    .line 3
    iget-object v1, p0, LKh/k;->b:LDh/g;

    .line 4
    .line 5
    invoke-static {v0, p1, v1}, LKh/s;->a(Lzh/j;Lzh/k;LDh/g;)Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v2, LKh/k$b;

    .line 13
    .line 14
    iget v3, p0, LKh/k;->c:I

    .line 15
    .line 16
    iget p0, p0, LKh/k;->d:I

    .line 17
    .line 18
    invoke-direct {v2, p1, v1, v3, p0}, LKh/k$b;-><init>(Lzh/k;LDh/g;II)V

    .line 19
    .line 20
    .line 21
    invoke-interface {v0, v2}, Lzh/j;->d(Lzh/k;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
