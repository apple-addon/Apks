.class public final LU0/e;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(IILyc/l;)LU0/c;
    .locals 1
    .param p2    # Lyc/l;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Lyc/l<",
            "-",
            "LY0/e;",
            "Lac/T0;",
            ">;)",
            "LU0/c;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "migrate"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LU0/d;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1, p2}, LU0/d;-><init>(IILyc/l;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method
