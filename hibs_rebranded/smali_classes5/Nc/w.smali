.class public LNc/w;
.super LNc/v;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LNc/v;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final t(Ljava/lang/String;)LNc/o;
    .locals 1
    .annotation build Lpc/f;
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LNc/o;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LNc/o;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static final u(Ljava/lang/String;LNc/q;)LNc/o;
    .locals 1
    .annotation build Lpc/f;
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "option"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, LNc/o;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1}, LNc/o;-><init>(Ljava/lang/String;LNc/q;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public static final v(Ljava/lang/String;Ljava/util/Set;)LNc/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Set<",
            "+",
            "LNc/q;",
            ">;)",
            "LNc/o;"
        }
    .end annotation

    .annotation build Lpc/f;
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "options"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, LNc/o;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1}, LNc/o;-><init>(Ljava/lang/String;Ljava/util/Set;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method
