.class public final Lh4/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ3/n;


# instance fields
.field public final a:LZ3/n;


# direct methods
.method public constructor <init>(I)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    and-int/lit8 p1, p1, 0x1

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    new-instance p1, LZ3/H;

    .line 9
    .line 10
    const-string v0, "image/jpeg"

    .line 11
    .line 12
    const v1, 0xffd8

    .line 13
    .line 14
    .line 15
    const/4 v2, 0x2

    .line 16
    invoke-direct {p1, v1, v2, v0}, LZ3/H;-><init>(IILjava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lh4/a;->a:LZ3/n;

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    new-instance p1, Lh4/b;

    .line 23
    .line 24
    invoke-direct {p1}, Lh4/b;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, Lh4/a;->a:LZ3/n;

    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final a(LZ3/p;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lh4/a;->a:LZ3/n;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LZ3/n;->a(LZ3/p;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final b(LZ3/o;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lh4/a;->a:LZ3/n;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LZ3/n;->b(LZ3/o;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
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
    iget-object p0, p0, Lh4/a;->a:LZ3/n;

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
    iget-object p0, p0, Lh4/a;->a:LZ3/n;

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
    iget-object p0, p0, Lh4/a;->a:LZ3/n;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2, p3, p4}, LZ3/n;->seek(JJ)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
