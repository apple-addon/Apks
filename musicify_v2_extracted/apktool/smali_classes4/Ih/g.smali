.class public final LIh/g;
.super LIh/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LIh/g$a;,
        LIh/g$b;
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
.field public final c:LDh/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/h<",
            "-TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lzh/c;LDh/h;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/c<",
            "TT;>;",
            "LDh/h<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LIh/b;-><init>(Lzh/c;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LIh/g;->c:LDh/h;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final h(Lzh/f;)V
    .locals 2

    .line 1
    instance-of v0, p1, LTh/a;

    .line 2
    .line 3
    iget-object v1, p0, LIh/g;->c:LDh/h;

    .line 4
    .line 5
    iget-object p0, p0, LIh/b;->b:Lzh/c;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance v0, LIh/g$a;

    .line 10
    .line 11
    check-cast p1, LTh/a;

    .line 12
    .line 13
    invoke-direct {v0, p1, v1}, LIh/g$a;-><init>(LTh/a;LDh/h;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lzh/c;->g(Lzh/f;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    new-instance v0, LIh/g$b;

    .line 21
    .line 22
    invoke-direct {v0, p1, v1}, LIh/g$b;-><init>(Lzh/f;LDh/h;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v0}, Lzh/c;->g(Lzh/f;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
