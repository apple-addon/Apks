.class public final LN6/c;
.super LN6/h;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN6/c$a;
    }
.end annotation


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
    .locals 8

    .line 1
    sget-object v0, LN6/g$d;->SVComposerQueryParams:LN6/g$d;

    .line 2
    .line 3
    sget-object v1, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 4
    .line 5
    invoke-virtual {v1}, LN6/g$c;->a()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, LN6/h;->a:LN6/l;

    .line 10
    .line 11
    iget-object v4, p0, LN6/h;->c:LN6/g$a;

    .line 12
    .line 13
    iget-object v6, p0, LN6/h;->e:LN6/d;

    .line 14
    .line 15
    iget-boolean v7, p0, LN6/h;->f:Z

    .line 16
    .line 17
    iget-object v3, p0, LN6/h;->b:LN6/j;

    .line 18
    .line 19
    iget-object v5, p0, LN6/h;->d:LN6/g$b;

    .line 20
    .line 21
    invoke-static/range {v0 .. v7}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParamsBase$SVMediaLibraryQueryParamsBasePtr;->create(LN6/g$d;ILN6/l;LN6/j;LN6/g$a;LN6/g$b;LN6/d;Z)Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method
