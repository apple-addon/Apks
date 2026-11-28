.class public final La1/b;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(LV0/W;ILandroid/graphics/BlurMaskFilter;I)V
    .locals 3

    .line 1
    sget-wide v0, LV0/y;->b:J

    .line 2
    .line 3
    and-int/lit8 v2, p3, 0x2

    .line 4
    .line 5
    if-eqz v2, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x3

    .line 8
    :cond_0
    and-int/lit8 v2, p3, 0x4

    .line 9
    .line 10
    if-eqz v2, :cond_1

    .line 11
    .line 12
    const/4 p2, 0x0

    .line 13
    :cond_1
    and-int/lit8 p3, p3, 0x8

    .line 14
    .line 15
    if-eqz p3, :cond_2

    .line 16
    .line 17
    const/4 p3, 0x0

    .line 18
    goto :goto_0

    .line 19
    :cond_2
    const/4 p3, 0x1

    .line 20
    :goto_0
    invoke-interface {p0, v0, v1}, LV0/W;->c(J)V

    .line 21
    .line 22
    .line 23
    invoke-interface {p0, p1}, LV0/W;->e(I)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p0, p3}, LV0/W;->i(I)V

    .line 27
    .line 28
    .line 29
    invoke-interface {p0}, LV0/W;->d()Landroid/graphics/Paint;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {p0, p2}, Landroid/graphics/Paint;->setMaskFilter(Landroid/graphics/MaskFilter;)Landroid/graphics/MaskFilter;

    .line 34
    .line 35
    .line 36
    return-void
.end method
