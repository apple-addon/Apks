.class public final LN6/b;
.super LN6/h;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN6/b$a;
    }
.end annotation


# instance fields
.field public final p:I

.field public final q:Z

.field public final r:Z


# direct methods
.method public constructor <init>(LN6/b$a;)V
    .locals 13

    .line 1
    iget-object v1, p1, LN6/h$a;->a:LN6/l;

    .line 2
    .line 3
    iget-object v2, p1, LN6/h$a;->b:LN6/j;

    .line 4
    .line 5
    iget-object v3, p1, LN6/h$a;->c:LN6/g$a;

    .line 6
    .line 7
    iget-object v4, p1, LN6/h$a;->d:LN6/g$b;

    .line 8
    .line 9
    iget-object v5, p1, LN6/h$a;->e:LN6/d;

    .line 10
    .line 11
    iget-boolean v6, p1, LN6/h$a;->f:Z

    .line 12
    .line 13
    iget-boolean v7, p1, LN6/h$a;->g:Z

    .line 14
    .line 15
    iget v8, p1, LN6/h$a;->i:I

    .line 16
    .line 17
    iget-boolean v9, p1, LN6/h$a;->h:Z

    .line 18
    .line 19
    iget-boolean v10, p1, LN6/h$a;->j:Z

    .line 20
    .line 21
    iget-boolean v12, p1, LN6/h$a;->k:Z

    .line 22
    .line 23
    const/4 v11, 0x0

    .line 24
    move-object v0, p0

    .line 25
    invoke-direct/range {v0 .. v12}, LN6/h;-><init>(LN6/l;LN6/j;LN6/g$a;LN6/g$b;LN6/d;ZZIZZZZ)V

    .line 26
    .line 27
    .line 28
    iget p0, p1, LN6/b$a;->m:I

    .line 29
    .line 30
    iput p0, v0, LN6/b;->p:I

    .line 31
    .line 32
    iget-boolean p0, p1, LN6/b$a;->n:Z

    .line 33
    .line 34
    iput-boolean p0, v0, LN6/b;->q:Z

    .line 35
    .line 36
    iget-boolean p0, p1, LN6/b$a;->o:Z

    .line 37
    .line 38
    iput-boolean p0, v0, LN6/b;->r:Z

    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public final finalize()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public final i()Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;
    .locals 10

    .line 1
    iget-object v1, p0, LN6/h;->a:LN6/l;

    .line 2
    .line 3
    iget-object v3, p0, LN6/h;->c:LN6/g$a;

    .line 4
    .line 5
    iget-object v4, p0, LN6/h;->e:LN6/d;

    .line 6
    .line 7
    iget-boolean v5, p0, LN6/h;->f:Z

    .line 8
    .line 9
    iget-boolean v7, p0, LN6/h;->l:Z

    .line 10
    .line 11
    iget-object v2, p0, LN6/h;->b:LN6/j;

    .line 12
    .line 13
    iget-boolean v8, p0, LN6/b;->r:Z

    .line 14
    .line 15
    iget-boolean v9, p0, LN6/h;->n:Z

    .line 16
    .line 17
    iget v0, p0, LN6/b;->p:I

    .line 18
    .line 19
    iget-boolean v6, p0, LN6/b;->q:Z

    .line 20
    .line 21
    invoke-static/range {v0 .. v9}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVArtistQueryParams$SVArtistQueryParamsPtr;->create(ILN6/l;LN6/j;LN6/g$a;LN6/d;ZZZZZ)Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method
