.class public final LN6/a$b;
.super LN6/h$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN6/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public m:I

.field public n:I

.field public o:LN6/g$a;

.field public p:Z

.field public q:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, LN6/h$a;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LN6/a$a;->ALBUM:LN6/a$a;

    .line 5
    .line 6
    invoke-virtual {v0}, LN6/a$a;->a()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    iput v0, p0, LN6/a$b;->m:I

    .line 11
    .line 12
    sget-object v0, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 13
    .line 14
    invoke-virtual {v0}, LN6/g$c;->a()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    sget-object v1, LN6/g$c;->MediaTypeMusicVideo:LN6/g$c;

    .line 19
    .line 20
    invoke-virtual {v1}, LN6/g$c;->a()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    or-int/2addr v0, v1

    .line 25
    iput v0, p0, LN6/a$b;->n:I

    .line 26
    .line 27
    sget-object v0, LN6/g$a;->None:LN6/g$a;

    .line 28
    .line 29
    iput-object v0, p0, LN6/a$b;->o:LN6/g$a;

    .line 30
    .line 31
    const/4 v0, 0x1

    .line 32
    iput-boolean v0, p0, LN6/a$b;->p:Z

    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    iput-boolean v0, p0, LN6/a$b;->q:Z

    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public final a()LN6/g;
    .locals 13

    .line 1
    new-instance v0, LN6/a;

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
    iget-boolean v10, p0, LN6/h$a;->j:Z

    .line 22
    .line 23
    iget-boolean v12, p0, LN6/h$a;->k:Z

    .line 24
    .line 25
    const/4 v11, 0x0

    .line 26
    invoke-direct/range {v0 .. v12}, LN6/h;-><init>(LN6/l;LN6/j;LN6/g$a;LN6/g$b;LN6/d;ZZIZZZZ)V

    .line 27
    .line 28
    .line 29
    iget v1, p0, LN6/a$b;->m:I

    .line 30
    .line 31
    iput v1, v0, LN6/a;->p:I

    .line 32
    .line 33
    iget v1, p0, LN6/a$b;->n:I

    .line 34
    .line 35
    iput v1, v0, LN6/a;->q:I

    .line 36
    .line 37
    iget-object v1, p0, LN6/a$b;->o:LN6/g$a;

    .line 38
    .line 39
    iput-object v1, v0, LN6/a;->r:LN6/g$a;

    .line 40
    .line 41
    iget-boolean v1, p0, LN6/a$b;->p:Z

    .line 42
    .line 43
    iput-boolean v1, v0, LN6/a;->s:Z

    .line 44
    .line 45
    iget-boolean p0, p0, LN6/a$b;->q:Z

    .line 46
    .line 47
    iput-boolean p0, v0, LN6/a;->t:Z

    .line 48
    .line 49
    return-object v0
.end method

.method public final b(LN6/a$a;)V
    .locals 1

    .line 1
    iget v0, p0, LN6/a$b;->m:I

    .line 2
    .line 3
    invoke-virtual {p1}, LN6/a$a;->a()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LN6/a$b;->m:I

    .line 9
    .line 10
    return-void
.end method

.method public final c(LN6/g$c;)V
    .locals 1

    .line 1
    iget v0, p0, LN6/a$b;->n:I

    .line 2
    .line 3
    invoke-virtual {p1}, LN6/g$c;->a()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LN6/a$b;->n:I

    .line 9
    .line 10
    return-void
.end method

.method public final d(LN6/a$a;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, LN6/a$a;->a()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iput p1, p0, LN6/a$b;->m:I

    .line 6
    .line 7
    return-void
.end method

.method public final e(LN6/g$c;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, LN6/g$c;->a()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iput p1, p0, LN6/a$b;->n:I

    .line 6
    .line 7
    return-void
.end method
