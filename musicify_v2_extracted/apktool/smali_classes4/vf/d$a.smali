.class public final Lvf/d$a;
.super Lde/f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lvf/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lde/f;"
    }
.end annotation


# virtual methods
.method public final W0(Ljava/lang/Object;)F
    .locals 0

    .line 1
    check-cast p1, Lvf/d;

    .line 2
    .line 3
    iget-object p0, p1, Lvf/d;->L:Lvf/h$a;

    .line 4
    .line 5
    iget p0, p0, Lvf/h$a;->b:F

    .line 6
    .line 7
    const p1, 0x461c4000    # 10000.0f

    .line 8
    .line 9
    .line 10
    mul-float/2addr p0, p1

    .line 11
    return p0
.end method

.method public final e1(Ljava/lang/Object;F)V
    .locals 0

    .line 1
    check-cast p1, Lvf/d;

    .line 2
    .line 3
    const p0, 0x461c4000    # 10000.0f

    .line 4
    .line 5
    .line 6
    div-float/2addr p2, p0

    .line 7
    iget-object p0, p1, Lvf/d;->L:Lvf/h$a;

    .line 8
    .line 9
    iput p2, p0, Lvf/h$a;->b:F

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 12
    .line 13
    .line 14
    return-void
.end method
