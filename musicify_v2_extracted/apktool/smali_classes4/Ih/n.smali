.class public final LIh/n;
.super LIh/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LIh/n$b;,
        LIh/n$c;,
        LIh/n$a;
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
.field public final c:Lzh/l;

.field public final d:I


# direct methods
.method public constructor <init>(Lzh/c;Lzh/l;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LIh/b;-><init>(Lzh/c;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LIh/n;->c:Lzh/l;

    .line 5
    .line 6
    iput p3, p0, LIh/n;->d:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final h(Lzh/f;)V
    .locals 3

    .line 1
    iget-object v0, p0, LIh/n;->c:Lzh/l;

    .line 2
    .line 3
    invoke-virtual {v0}, Lzh/l;->b()Lzh/l$b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v1, p1, LTh/a;

    .line 8
    .line 9
    iget v2, p0, LIh/n;->d:I

    .line 10
    .line 11
    iget-object p0, p0, LIh/b;->b:Lzh/c;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    new-instance v1, LIh/n$b;

    .line 16
    .line 17
    check-cast p1, LTh/a;

    .line 18
    .line 19
    invoke-direct {v1, p1, v0, v2}, LIh/n$b;-><init>(LTh/a;Lzh/l$b;I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v1}, Lzh/c;->g(Lzh/f;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    new-instance v1, LIh/n$c;

    .line 27
    .line 28
    invoke-direct {v1, p1, v0, v2}, LIh/n$c;-><init>(Lzh/f;Lzh/l$b;I)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, v1}, Lzh/c;->g(Lzh/f;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method
