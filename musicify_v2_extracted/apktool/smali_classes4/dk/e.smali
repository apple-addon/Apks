.class public interface abstract Ldk/e;
.super Ljava/lang/Object;
.source "MusicApp"


# virtual methods
.method public b()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public abstract c(Ljava/lang/String;)I
.end method

.method public abstract d()I
.end method

.method public abstract e(I)Ljava/lang/String;
.end method

.method public abstract f(I)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Ljava/lang/annotation/Annotation;",
            ">;"
        }
    .end annotation
.end method

.method public abstract g(I)Ldk/e;
.end method

.method public getAnnotations()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/annotation/Annotation;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 2
    .line 3
    return-object p0
.end method

.method public abstract getKind()Ldk/i;
.end method

.method public abstract h()Ljava/lang/String;
.end method

.method public abstract i(I)Z
.end method

.method public isInline()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method
