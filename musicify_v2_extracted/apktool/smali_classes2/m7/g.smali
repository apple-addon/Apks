.class public final Lm7/g;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(IZ)I
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/utils/F;->a:Lcom/apple/android/music/utils/F;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/apple/android/music/utils/F;->b(I)F

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    new-instance v0, Lui/a;

    .line 11
    .line 12
    const v1, 0x3d23d70a    # 0.04f

    .line 13
    .line 14
    .line 15
    const v2, 0x3dcccccd    # 0.1f

    .line 16
    .line 17
    .line 18
    invoke-direct {v0, v1, v2}, Lui/a;-><init>(FF)V

    .line 19
    .line 20
    .line 21
    sget-object v1, Lm7/i$a;->a:Lm7/i$a;

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    invoke-static {p0, v0, v1, v2}, Lcom/apple/android/music/library3/librarypin/p;->l(FLui/a;Lm7/i;Z)F

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    if-nez p1, :cond_0

    .line 29
    .line 30
    const v0, 0x3ccccccd    # 0.025f

    .line 31
    .line 32
    .line 33
    sub-float/2addr p0, v0

    .line 34
    const/4 v0, 0x0

    .line 35
    invoke-static {v0, p0}, Ljava/lang/Math;->max(FF)F

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    :cond_0
    if-eqz p1, :cond_1

    .line 40
    .line 41
    const/4 p1, -0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    const/high16 p1, -0x1000000

    .line 44
    .line 45
    :goto_0
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/F;->e(FI)I

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    return p0
.end method
