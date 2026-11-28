.class public final LIh/o;
.super LIh/b;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LIh/o$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LIh/b<",
        "TT;TT;>;",
        "LDh/e<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final c:LDh/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/e<",
            "-TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LIh/k;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LIh/b;-><init>(Lzh/c;)V

    .line 2
    iput-object p0, p0, LIh/o;->c:LDh/e;

    return-void
.end method

.method public constructor <init>(LIh/p;LJ3/n;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, LIh/b;-><init>(Lzh/c;)V

    .line 4
    iput-object p2, p0, LIh/o;->c:LDh/e;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public final h(Lzh/f;)V
    .locals 2

    .line 1
    new-instance v0, LIh/o$a;

    .line 2
    .line 3
    iget-object v1, p0, LIh/o;->c:LDh/e;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, LIh/o$a;-><init>(Lzh/f;LDh/e;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LIh/b;->b:Lzh/c;

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lzh/c;->g(Lzh/f;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
