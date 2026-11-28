.class public abstract Lf8/e;
.super Lf8/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T::",
        "Le8/d;",
        ":",
        "Le8/c;",
        ">",
        "Lf8/a<",
        "TT;>;"
    }
.end annotation


# direct methods
.method public constructor <init>([Le8/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([TT;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lf8/a;-><init>([Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public i(Ld8/e;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lf8/a;->h()[Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, [Le8/d;

    .line 6
    .line 7
    aget-object p2, v0, p2

    .line 8
    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    check-cast p2, Le8/c;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Ld8/e;->t(Le8/c;)Le8/c;

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public j(Ld8/e;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lf8/a;->h()[Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, [Le8/d;

    .line 6
    .line 7
    aget-object p2, v0, p2

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Ld8/e;->w(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public k(Ld8/e;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public l(Ld8/d;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lf8/a;->h()[Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, [Le8/d;

    .line 6
    .line 7
    aget-object p2, v0, p2

    .line 8
    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Ld8/d;->u(Le8/d;)Le8/d;

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public m(Ld8/d;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ld8/d;->t()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lf8/a;->h()[Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, [Le8/d;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    aput-object v0, p1, p2

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p0}, Lf8/a;->h()[Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, [Le8/d;

    .line 22
    .line 23
    invoke-virtual {p0}, Lf8/e;->o()Le8/d;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    aput-object v0, p1, p2

    .line 28
    .line 29
    :goto_0
    return-void
.end method

.method public n(Ld8/d;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract o()Le8/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation
.end method
