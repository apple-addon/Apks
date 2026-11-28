.class public final LIh/q;
.super LIh/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LIh/q$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LIh/b<",
        "TT;TT;>;"
    }
.end annotation


# instance fields
.field public final c:LDh/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/g<",
            "-",
            "Ljava/lang/Throwable;",
            "+",
            "Lzk/a<",
            "+TT;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lzh/c;LDh/g;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/c<",
            "TT;>;",
            "LDh/g<",
            "-",
            "Ljava/lang/Throwable;",
            "+",
            "Lzk/a<",
            "+TT;>;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LIh/b;-><init>(Lzh/c;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LIh/q;->c:LDh/g;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final h(Lzh/f;)V
    .locals 2

    .line 1
    new-instance v0, LIh/q$a;

    .line 2
    .line 3
    iget-object v1, p0, LIh/q;->c:LDh/g;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, LIh/q$a;-><init>(Lzh/f;LDh/g;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v0}, Lzk/b;->d(Lzk/c;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LIh/b;->b:Lzh/c;

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lzh/c;->g(Lzh/f;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
