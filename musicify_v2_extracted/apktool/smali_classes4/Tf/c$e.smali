.class public abstract LTf/c$e;
.super LTf/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LTf/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "e"
.end annotation


# virtual methods
.method public final apply(Ljava/lang/Object;)Z
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Character;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Character;->charValue()C

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, LTf/c;->c(C)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public d()LTf/c;
    .locals 1

    .line 1
    new-instance v0, LTf/c$l;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LTf/c$k;-><init>(LTf/c;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
