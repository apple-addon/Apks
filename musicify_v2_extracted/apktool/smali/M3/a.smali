.class public final LM3/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LM3/i;


# virtual methods
.method public final a(LM3/f;LM3/d;)LV3/k$a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM3/f;",
            "LM3/d;",
            ")",
            "LV3/k$a<",
            "LM3/g;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, LM3/h;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, LM3/h;-><init>(LM3/f;LM3/d;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final createPlaylistParser()LV3/k$a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LV3/k$a<",
            "LM3/g;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, LM3/h;

    .line 2
    .line 3
    sget-object v0, LM3/f;->p:LM3/f;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {p0, v0, v1}, LM3/h;-><init>(LM3/f;LM3/d;)V

    .line 7
    .line 8
    .line 9
    return-object p0
.end method
