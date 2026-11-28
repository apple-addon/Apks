.class public final Lcd/b;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Lcd/c;JLyc/l;)V
    .locals 1
    .param p0    # Lcd/c;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lyc/l;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build LRc/B0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcd/c<",
            "-TR;>;J",
            "Lyc/l<",
            "-",
            "Ljc/d<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcd/a;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lcd/a;-><init>(J)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lcd/a;->b()Lcd/e;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-interface {p0, p1, p3}, Lcd/c;->i(Lcd/e;Lyc/l;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static final b(Lcd/c;JLyc/l;)V
    .locals 0
    .param p0    # Lcd/c;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lyc/l;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build LRc/B0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcd/c<",
            "-TR;>;J",
            "Lyc/l<",
            "-",
            "Ljc/d<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {p1, p2}, LRc/e0;->e(J)J

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    invoke-static {p0, p1, p2, p3}, Lcd/b;->a(Lcd/c;JLyc/l;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
