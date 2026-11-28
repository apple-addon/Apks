.class public final LN6/e$a;
.super LN6/h$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN6/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# virtual methods
.method public final a()LN6/g;
    .locals 13

    .line 1
    new-instance v0, LN6/e;

    .line 2
    .line 3
    iget-object v1, p0, LN6/h$a;->a:LN6/l;

    .line 4
    .line 5
    iget-object v2, p0, LN6/h$a;->b:LN6/j;

    .line 6
    .line 7
    iget-object v3, p0, LN6/h$a;->c:LN6/g$a;

    .line 8
    .line 9
    iget-object v4, p0, LN6/h$a;->d:LN6/g$b;

    .line 10
    .line 11
    iget-object v5, p0, LN6/h$a;->e:LN6/d;

    .line 12
    .line 13
    iget-boolean v6, p0, LN6/h$a;->f:Z

    .line 14
    .line 15
    iget-boolean v7, p0, LN6/h$a;->g:Z

    .line 16
    .line 17
    iget v8, p0, LN6/h$a;->i:I

    .line 18
    .line 19
    iget-boolean v9, p0, LN6/h$a;->h:Z

    .line 20
    .line 21
    const/4 v10, 0x0

    .line 22
    const/4 v11, 0x0

    .line 23
    const/4 v12, 0x0

    .line 24
    invoke-direct/range {v0 .. v12}, LN6/h;-><init>(LN6/l;LN6/j;LN6/g$a;LN6/g$b;LN6/d;ZZIZZZZ)V

    .line 25
    .line 26
    .line 27
    return-object v0
.end method
