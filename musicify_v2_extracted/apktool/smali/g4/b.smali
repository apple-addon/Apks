.class public final Lg4/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ3/n;


# instance fields
.field public final a:LZ3/n;

.field public final b:Z


# direct methods
.method public constructor <init>(I)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    and-int/2addr p1, v0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    iput-boolean v0, p0, Lg4/b;->b:Z

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    new-instance p1, LZ3/H;

    .line 15
    .line 16
    const-string v0, "image/heif"

    .line 17
    .line 18
    const/4 v1, -0x1

    .line 19
    invoke-direct {p1, v1, v1, v0}, LZ3/H;-><init>(IILjava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lg4/b;->a:LZ3/n;

    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    new-instance p1, Lg4/a;

    .line 26
    .line 27
    invoke-direct {p1}, Lg4/a;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lg4/b;->a:LZ3/n;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final a(LZ3/p;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lg4/b;->a:LZ3/n;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LZ3/n;->a(LZ3/p;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final b(LZ3/o;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lg4/b;->b:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    check-cast p1, LZ3/j;

    .line 7
    .line 8
    invoke-static {p1, p0}, Lg4/c;->a(LZ3/j;Z)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0

    .line 13
    :cond_0
    iget-object p0, p0, Lg4/b;->a:LZ3/n;

    .line 14
    .line 15
    invoke-interface {p0, p1}, LZ3/n;->b(LZ3/o;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
.end method

.method public final c(LZ3/o;LZ3/E;)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lg4/b;->a:LZ3/n;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LZ3/n;->c(LZ3/o;LZ3/E;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final release()V
    .locals 0

    .line 1
    iget-object p0, p0, Lg4/b;->a:LZ3/n;

    .line 2
    .line 3
    invoke-interface {p0}, LZ3/n;->release()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final seek(JJ)V
    .locals 0

    .line 1
    iget-object p0, p0, Lg4/b;->a:LZ3/n;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2, p3, p4}, LZ3/n;->seek(JJ)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
