.class public interface abstract LM1/a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# virtual methods
.method public abstract a()LFj/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LFj/i<",
            "TT;>;"
        }
    .end annotation
.end method

.method public getCount()I
    .locals 0

    .line 1
    invoke-interface {p0}, LM1/a;->a()LFj/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, LFj/t;->z(LFj/i;)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method
