.class public final LKh/g;
.super LKh/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LKh/g$a;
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
.field public final b:Z


# direct methods
.method public constructor <init>(LKh/j;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LKh/a;-><init>(Lzh/j;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, LKh/g;->b:Z

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final k(Lzh/k;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/k<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LKh/g$a;

    .line 2
    .line 3
    iget-boolean v1, p0, LKh/g;->b:Z

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, LKh/g$a;-><init>(Lzh/k;Z)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LKh/a;->a:Lzh/j;

    .line 9
    .line 10
    invoke-interface {p0, v0}, Lzh/j;->d(Lzh/k;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
