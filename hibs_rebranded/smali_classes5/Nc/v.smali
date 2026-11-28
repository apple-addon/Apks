.class public LNc/v;
.super LNc/u;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LNc/u;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final s(Ljava/util/regex/Pattern;)LNc/o;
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
    invoke-direct {v0, p0}, LNc/o;-><init>(Ljava/util/regex/Pattern;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method
