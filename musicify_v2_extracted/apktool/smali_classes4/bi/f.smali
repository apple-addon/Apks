.class public abstract Lbi/f;
.super Ljava/util/AbstractCollection;
.source "MusicApp"

# interfaces
.implements Ljava/util/Collection;
.implements Lpi/b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/AbstractCollection<",
        "TE;>;",
        "Ljava/util/Collection<",
        "TE;>;",
        "Lpi/b;"
    }
.end annotation


# virtual methods
.method public abstract d()I
.end method

.method public final bridge size()I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lbi/f;->d()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method
