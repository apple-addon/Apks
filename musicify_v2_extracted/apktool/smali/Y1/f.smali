.class public final LY1/f;
.super LY1/b;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Iterable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LY1/f$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LY1/b;",
        "Ljava/lang/Iterable<",
        "LY1/d;",
        ">;"
    }
.end annotation


# virtual methods
.method public final S()LY1/f;
    .locals 0

    .line 1
    invoke-super {p0}, LY1/b;->y()LY1/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, LY1/f;

    .line 6
    .line 7
    return-object p0
.end method

.method public final clone()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-super {p0}, LY1/b;->y()LY1/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, LY1/f;

    .line 6
    .line 7
    return-object p0
.end method

.method public final bridge synthetic e()LY1/c;
    .locals 0

    .line 1
    invoke-virtual {p0}, LY1/f;->S()LY1/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "LY1/d;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LY1/f$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput v1, v0, LY1/f$a;->b:I

    .line 8
    .line 9
    iput-object p0, v0, LY1/f$a;->a:LY1/f;

    .line 10
    .line 11
    return-object v0
.end method

.method public final bridge synthetic y()LY1/b;
    .locals 0

    .line 1
    invoke-virtual {p0}, LY1/f;->S()LY1/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
