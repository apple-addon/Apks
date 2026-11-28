.class public final LKh/o;
.super LKh/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LKh/o$a;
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
            "-TT;+TU;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lzh/i;LDh/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LKh/a;-><init>(Lzh/j;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LKh/o;->b:LDh/g;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final k(Lzh/k;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/k<",
            "-TU;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LKh/o$a;

    .line 2
    .line 3
    iget-object v1, p0, LKh/o;->b:LDh/g;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, LKh/o$a;-><init>(Lzh/k;LDh/g;)V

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
