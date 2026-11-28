.class public final LN6/i$a;
.super LN6/h$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN6/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public m:J

.field public n:Z

.field public o:I

.field public p:Z

.field public final q:LN6/i$c;

.field public r:Z

.field public final s:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, LN6/h$a;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LN6/l$a;->NONE:LN6/l$a;

    .line 5
    .line 6
    invoke-static {v0}, LN6/l;->a(LN6/l$a;)LN6/l;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, LN6/h$a;->a:LN6/l;

    .line 11
    .line 12
    const-wide/16 v0, 0x0

    .line 13
    .line 14
    iput-wide v0, p0, LN6/i$a;->m:J

    .line 15
    .line 16
    sget-object v0, LN6/i$b;->USER_CREATED_PLAYLISTS:LN6/i$b;

    .line 17
    .line 18
    invoke-virtual {v0}, LN6/i$b;->a()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    sget-object v1, LN6/i$b;->APPLE_MUSIC_PLAYLISTS:LN6/i$b;

    .line 23
    .line 24
    invoke-virtual {v1}, LN6/i$b;->a()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    or-int/2addr v0, v1

    .line 29
    sget-object v1, LN6/i$b;->SMART_PLAYLISTS:LN6/i$b;

    .line 30
    .line 31
    invoke-virtual {v1}, LN6/i$b;->a()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    or-int/2addr v0, v1

    .line 36
    sget-object v1, LN6/i$b;->PERSONALIZED_PLAYLISTS:LN6/i$b;

    .line 37
    .line 38
    invoke-virtual {v1}, LN6/i$b;->a()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    or-int/2addr v0, v1

    .line 43
    sget-object v1, LN6/i$b;->COLLABORATIVE_PLAYLISTS:LN6/i$b;

    .line 44
    .line 45
    invoke-virtual {v1}, LN6/i$b;->a()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    or-int/2addr v0, v1

    .line 50
    iput v0, p0, LN6/i$a;->o:I

    .line 51
    .line 52
    sget-object v0, LN6/i$c;->ANY:LN6/i$c;

    .line 53
    .line 54
    iput-object v0, p0, LN6/i$a;->q:LN6/i$c;

    .line 55
    .line 56
    const/4 v0, 0x0

    .line 57
    iput-boolean v0, p0, LN6/i$a;->n:Z

    .line 58
    .line 59
    iput-boolean v0, p0, LN6/i$a;->r:Z

    .line 60
    .line 61
    const/4 v0, 0x1

    .line 62
    iput-boolean v0, p0, LN6/i$a;->s:Z

    .line 63
    .line 64
    return-void
.end method


# virtual methods
.method public final a()LN6/g;
    .locals 13

    .line 1
    new-instance v0, LN6/i;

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
    iget-boolean v11, p0, LN6/h$a;->l:Z

    .line 24
    .line 25
    iget-boolean v12, p0, LN6/h$a;->k:Z

    .line 26
    .line 27
    invoke-direct/range {v0 .. v12}, LN6/h;-><init>(LN6/l;LN6/j;LN6/g$a;LN6/g$b;LN6/d;ZZIZZZZ)V

    .line 28
    .line 29
    .line 30
    iget v1, p0, LN6/i$a;->o:I

    .line 31
    .line 32
    iput v1, v0, LN6/i;->p:I

    .line 33
    .line 34
    iget-wide v1, p0, LN6/i$a;->m:J

    .line 35
    .line 36
    iput-wide v1, v0, LN6/i;->q:J

    .line 37
    .line 38
    iget-boolean v1, p0, LN6/i$a;->p:Z

    .line 39
    .line 40
    iput-boolean v1, v0, LN6/i;->r:Z

    .line 41
    .line 42
    iget-object v1, p0, LN6/i$a;->q:LN6/i$c;

    .line 43
    .line 44
    iput-object v1, v0, LN6/i;->v:LN6/i$c;

    .line 45
    .line 46
    iget-boolean v1, p0, LN6/i$a;->n:Z

    .line 47
    .line 48
    iput-boolean v1, v0, LN6/i;->s:Z

    .line 49
    .line 50
    iget-boolean v1, p0, LN6/i$a;->r:Z

    .line 51
    .line 52
    iput-boolean v1, v0, LN6/i;->t:Z

    .line 53
    .line 54
    iget-boolean p0, p0, LN6/i$a;->s:Z

    .line 55
    .line 56
    iput-boolean p0, v0, LN6/i;->u:Z

    .line 57
    .line 58
    return-object v0
.end method

.method public final b(LN6/i$b;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, LN6/i$b;->a()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iput p1, p0, LN6/i$a;->o:I

    .line 6
    .line 7
    return-void
.end method
