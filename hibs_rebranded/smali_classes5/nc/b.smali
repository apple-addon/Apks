.class public final Lnc/b;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Lyc/a;)Lnc/a;
    .locals 1
    .param p0    # Lyc/a;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lac/b0;
    .end annotation

    .annotation build Lac/h0;
        version = "1.8"
    .end annotation

    .annotation build Lac/r;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Enum<",
            "TE;>;>(",
            "Lyc/a<",
            "[TE;>;)",
            "Lnc/a<",
            "TE;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "entriesProvider"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lnc/c;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lnc/c;-><init>(Lyc/a;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static final b([Ljava/lang/Enum;)Lnc/a;
    .locals 2
    .param p0    # [Ljava/lang/Enum;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lac/b0;
    .end annotation

    .annotation build Lac/h0;
        version = "1.8"
    .end annotation

    .annotation build Lac/r;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Enum<",
            "TE;>;>([TE;)",
            "Lnc/a<",
            "TE;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "entries"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lnc/c;

    .line 7
    .line 8
    new-instance v1, Lnc/b$a;

    .line 9
    .line 10
    invoke-direct {v1, p0}, Lnc/b$a;-><init>([Ljava/lang/Enum;)V

    .line 11
    .line 12
    .line 13
    invoke-direct {v0, v1}, Lnc/c;-><init>(Lyc/a;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Lcc/a;->size()I

    .line 17
    .line 18
    .line 19
    return-object v0
.end method
