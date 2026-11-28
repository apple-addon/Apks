.class public final LG3/c$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LF3/f$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LG3/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public a:LG3/a;

.field public b:LF3/s$a;

.field public c:LF3/p$a;

.field public d:I


# virtual methods
.method public final createDataSource()LF3/f;
    .locals 8

    .line 1
    iget-object v0, p0, LG3/c$a;->c:LF3/p$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, LF3/p$a;->createDataSource()LF3/f;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    move-object v4, v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move-object v4, v1

    .line 13
    :goto_0
    iget v7, p0, LG3/c$a;->d:I

    .line 14
    .line 15
    iget-object v3, p0, LG3/c$a;->a:LG3/a;

    .line 16
    .line 17
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    if-nez v4, :cond_1

    .line 21
    .line 22
    :goto_1
    move-object v6, v1

    .line 23
    goto :goto_2

    .line 24
    :cond_1
    new-instance v1, LG3/b;

    .line 25
    .line 26
    invoke-direct {v1, v3}, LG3/b;-><init>(LG3/a;)V

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :goto_2
    new-instance v2, LG3/c;

    .line 31
    .line 32
    iget-object p0, p0, LG3/c$a;->b:LF3/s$a;

    .line 33
    .line 34
    invoke-virtual {p0}, LF3/s$a;->createDataSource()LF3/f;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    invoke-direct/range {v2 .. v7}, LG3/c;-><init>(LG3/a;LF3/f;LF3/f;LG3/b;I)V

    .line 39
    .line 40
    .line 41
    return-object v2
.end method
