.class public final LZ7/h;
.super Landroidx/paging/h$b;
.source "MusicApp"


# instance fields
.field public a:LZ6/f;

.field public b:I


# virtual methods
.method public final a()Landroidx/paging/h;
    .locals 2

    .line 1
    new-instance v0, LZ7/g;

    .line 2
    .line 3
    iget-object v1, p0, LZ7/h;->a:LZ6/f;

    .line 4
    .line 5
    iget p0, p0, LZ7/h;->b:I

    .line 6
    .line 7
    invoke-direct {v0, v1, p0}, LZ7/d;-><init>(LZ6/f;I)V

    .line 8
    .line 9
    .line 10
    iput-object v1, v0, LZ7/g;->g:LZ6/f;

    .line 11
    .line 12
    return-object v0
.end method
