.class public final LKc/z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/bumptech/glide/load/data/d$a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/bumptech/glide/load/data/d$a<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LOc/r$a;

.field public final synthetic b:LKc/A;


# direct methods
.method public constructor <init>(LKc/A;LOc/r$a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LKc/z;->b:LKc/A;

    .line 5
    .line 6
    iput-object p2, p0, LKc/z;->a:LOc/r$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Exception;)V
    .locals 3

    .line 1
    iget-object v0, p0, LKc/z;->b:LKc/A;

    .line 2
    .line 3
    iget-object v1, p0, LKc/z;->a:LOc/r$a;

    .line 4
    .line 5
    iget-object v0, v0, LKc/A;->f:LOc/r$a;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LKc/z;->b:LKc/A;

    .line 12
    .line 13
    iget-object p0, p0, LKc/z;->a:LOc/r$a;

    .line 14
    .line 15
    iget-object v1, v0, LKc/A;->b:LKc/j;

    .line 16
    .line 17
    iget-object v0, v0, LKc/A;->g:LKc/f;

    .line 18
    .line 19
    iget-object p0, p0, LOc/r$a;->c:Lcom/bumptech/glide/load/data/d;

    .line 20
    .line 21
    invoke-interface {p0}, Lcom/bumptech/glide/load/data/d;->d()LIc/a;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v1, v0, p1, p0, v2}, LKc/j;->g(LIc/f;Ljava/lang/Exception;Lcom/bumptech/glide/load/data/d;LIc/a;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public final f(Ljava/lang/Object;)V
    .locals 6

    .line 1
    iget-object v0, p0, LKc/z;->b:LKc/A;

    .line 2
    .line 3
    iget-object v1, p0, LKc/z;->a:LOc/r$a;

    .line 4
    .line 5
    iget-object v0, v0, LKc/A;->f:LOc/r$a;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    if-ne v0, v1, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, LKc/z;->b:LKc/A;

    .line 12
    .line 13
    iget-object p0, p0, LKc/z;->a:LOc/r$a;

    .line 14
    .line 15
    iget-object v1, v0, LKc/A;->a:LKc/i;

    .line 16
    .line 17
    iget-object v1, v1, LKc/i;->p:LKc/l;

    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    iget-object v2, p0, LOc/r$a;->c:Lcom/bumptech/glide/load/data/d;

    .line 22
    .line 23
    invoke-interface {v2}, Lcom/bumptech/glide/load/data/d;->d()LIc/a;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v1, v2}, LKc/l;->c(LIc/a;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    iput-object p1, v0, LKc/A;->e:Ljava/lang/Object;

    .line 34
    .line 35
    iget-object p0, v0, LKc/A;->b:LKc/j;

    .line 36
    .line 37
    sget-object p1, LKc/j$e;->SWITCH_TO_SOURCE_SERVICE:LKc/j$e;

    .line 38
    .line 39
    invoke-virtual {p0, p1}, LKc/j;->u(LKc/j$e;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    move-object v1, v0

    .line 44
    iget-object v0, v1, LKc/A;->b:LKc/j;

    .line 45
    .line 46
    move-object v2, v1

    .line 47
    iget-object v1, p0, LOc/r$a;->a:LIc/f;

    .line 48
    .line 49
    iget-object v3, p0, LOc/r$a;->c:Lcom/bumptech/glide/load/data/d;

    .line 50
    .line 51
    invoke-interface {v3}, Lcom/bumptech/glide/load/data/d;->d()LIc/a;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    iget-object v5, v2, LKc/A;->g:LKc/f;

    .line 56
    .line 57
    move-object v2, p1

    .line 58
    invoke-virtual/range {v0 .. v5}, LKc/j;->a(LIc/f;Ljava/lang/Object;Lcom/bumptech/glide/load/data/d;LIc/a;LIc/f;)V

    .line 59
    .line 60
    .line 61
    :cond_1
    return-void
.end method
