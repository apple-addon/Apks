.class public final LN6/a;
.super LN6/h;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN6/a$b;,
        LN6/a$a;
    }
.end annotation


# instance fields
.field public p:I

.field public q:I

.field public r:LN6/g$a;

.field public s:Z

.field public t:Z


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
    .locals 14

    .line 1
    iget-object v2, p0, LN6/h;->a:LN6/l;

    .line 2
    .line 3
    iget-object v4, p0, LN6/h;->c:LN6/g$a;

    .line 4
    .line 5
    iget-object v6, p0, LN6/h;->e:LN6/d;

    .line 6
    .line 7
    iget-boolean v7, p0, LN6/h;->f:Z

    .line 8
    .line 9
    iget-boolean v11, p0, LN6/h;->l:Z

    .line 10
    .line 11
    iget v0, p0, LN6/a;->p:I

    .line 12
    .line 13
    iget v1, p0, LN6/a;->q:I

    .line 14
    .line 15
    iget-object v3, p0, LN6/h;->b:LN6/j;

    .line 16
    .line 17
    iget-object v5, p0, LN6/a;->r:LN6/g$a;

    .line 18
    .line 19
    iget-boolean v8, p0, LN6/a;->s:Z

    .line 20
    .line 21
    iget v9, p0, LN6/h;->h:I

    .line 22
    .line 23
    iget-boolean v10, p0, LN6/h;->i:Z

    .line 24
    .line 25
    iget-boolean v12, p0, LN6/h;->n:Z

    .line 26
    .line 27
    iget-boolean v13, p0, LN6/a;->t:Z

    .line 28
    .line 29
    invoke-static/range {v0 .. v13}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVAlbumQueryParams$SVAlbumQueryParamsPtr;->create(IILN6/l;LN6/j;LN6/g$a;LN6/g$a;LN6/d;ZZIZZZZ)Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget-object v1, p0, LN6/h;->k:LM6/d;

    .line 34
    .line 35
    if-eqz v1, :cond_0

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsNative;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    iget-object p0, p0, LN6/h;->k:LM6/d;

    .line 42
    .line 43
    iget-object p0, p0, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 44
    .line 45
    invoke-virtual {v1, p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsNative;->setItemInfo(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;)V

    .line 46
    .line 47
    .line 48
    :cond_0
    return-object v0
.end method
