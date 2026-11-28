.class public final LKh/w;
.super LKh/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LKh/w$a;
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
.field public final b:J


# direct methods
.method public constructor <init>(Lzh/i;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, LKh/a;-><init>(Lzh/j;)V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x1

    .line 5
    .line 6
    iput-wide v0, p0, LKh/w;->b:J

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
    new-instance v0, LKh/w$a;

    .line 2
    .line 3
    iget-wide v1, p0, LKh/w;->b:J

    .line 4
    .line 5
    invoke-direct {v0, p1, v1, v2}, LKh/w$a;-><init>(Lzh/k;J)V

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
