.class public Lph/b;
.super Lph/d;
.source "MusicApp"

# interfaces
.implements Loh/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T::",
        "Loh/e<",
        "TT;>;>",
        "Lph/d;",
        "Loh/e<",
        "TT;>;"
    }
.end annotation


# virtual methods
.method public final g(Ljava/lang/String;)Lph/b;
    .locals 1

    .line 1
    const-string v0, "zip"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lph/d;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method
