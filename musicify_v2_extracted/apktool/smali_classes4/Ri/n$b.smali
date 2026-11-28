.class public final LRi/n$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LRi/n;->z()Ljava/util/Collection;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/util/Comparator;"
    }
.end annotation


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;)I"
        }
    .end annotation

    .line 1
    check-cast p1, LEi/e;

    .line 2
    .line 3
    invoke-static {p1}, Lkj/d;->g(LEi/k;)Ldj/c;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget-object p0, p0, Ldj/c;->a:Ldj/d;

    .line 8
    .line 9
    iget-object p0, p0, Ldj/d;->a:Ljava/lang/String;

    .line 10
    .line 11
    check-cast p2, LEi/e;

    .line 12
    .line 13
    invoke-static {p2}, Lkj/d;->g(LEi/k;)Ldj/c;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object p1, p1, Ldj/c;->a:Ldj/d;

    .line 18
    .line 19
    iget-object p1, p1, Ldj/d;->a:Ljava/lang/String;

    .line 20
    .line 21
    invoke-static {p0, p1}, Lcom/apple/android/music/library3/librarypin/o;->g(Ljava/lang/Comparable;Ljava/lang/Comparable;)I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    return p0
.end method
