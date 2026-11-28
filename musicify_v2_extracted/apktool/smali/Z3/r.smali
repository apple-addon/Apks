.class public interface abstract LZ3/r;
.super Ljava/lang/Object;
.source "MusicApp"


# virtual methods
.method public a(Landroid/net/Uri;Ljava/util/Map;)[LZ3/n;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;)[",
            "LZ3/n;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, LZ3/r;->createExtractors()[LZ3/n;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public abstract createExtractors()[LZ3/n;
.end method
