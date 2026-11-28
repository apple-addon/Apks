.class public final LRc/m$c;
.super LRc/m;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LRc/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# virtual methods
.method public final a(IIII)LRc/m$g;
    .locals 1

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, LRc/m$c;->b(IIII)F

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/high16 v0, 0x3f800000    # 1.0f

    .line 6
    .line 7
    cmpl-float p0, p0, v0

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    sget-object p0, LRc/m$g;->QUALITY:LRc/m$g;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    sget-object p0, LRc/m;->a:LRc/m$e;

    .line 15
    .line 16
    invoke-virtual {p0, p1, p2, p3, p4}, LRc/m$e;->a(IIII)LRc/m$g;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public final b(IIII)F
    .locals 0

    .line 1
    sget-object p0, LRc/m;->a:LRc/m$e;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, LRc/m$e;->b(IIII)F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const/high16 p1, 0x3f800000    # 1.0f

    .line 8
    .line 9
    invoke-static {p1, p0}, Ljava/lang/Math;->min(FF)F

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method
