.class public final Lv5/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/animation/TypeEvaluator;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroid/animation/TypeEvaluator<",
        "[F>;"
    }
.end annotation


# instance fields
.field public a:[F


# virtual methods
.method public final evaluate(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p2, [F

    .line 2
    .line 3
    check-cast p3, [F

    .line 4
    .line 5
    iget-object p0, p0, Lv5/g;->a:[F

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    array-length p0, p2

    .line 10
    new-array p0, p0, [F

    .line 11
    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    array-length v1, p0

    .line 14
    if-ge v0, v1, :cond_1

    .line 15
    .line 16
    aget v1, p2, v0

    .line 17
    .line 18
    aget v2, p3, v0

    .line 19
    .line 20
    invoke-static {v2, v1, p1, v1}, LI6/P;->a(FFFF)F

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    aput v1, p0, v0

    .line 25
    .line 26
    add-int/lit8 v0, v0, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    return-object p0
.end method
