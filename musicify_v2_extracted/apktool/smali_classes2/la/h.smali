.class public final synthetic Lla/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lz0/D1;

.field public final synthetic b:F


# direct methods
.method public synthetic constructor <init>(Lz0/D1;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/h;->a:Lz0/D1;

    .line 5
    .line 6
    iput p2, p0, Lla/h;->b:F

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Lla/h;->a:Lz0/D1;

    .line 2
    .line 3
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const v1, 0x7f7fffff    # Float.MAX_VALUE

    .line 14
    .line 15
    .line 16
    cmpg-float v1, v0, v1

    .line 17
    .line 18
    const/high16 v2, 0x3f800000    # 1.0f

    .line 19
    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v1, 0x0

    .line 24
    cmpg-float v3, v0, v1

    .line 25
    .line 26
    if-gtz v3, :cond_1

    .line 27
    .line 28
    move v2, v1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget p0, p0, Lla/h;->b:F

    .line 31
    .line 32
    div-float/2addr v0, p0

    .line 33
    const/high16 p0, 0x43340000    # 180.0f

    .line 34
    .line 35
    invoke-static {v0, p0}, LNj/K;->b(FF)F

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    sub-float/2addr v2, p0

    .line 40
    :goto_0
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method
