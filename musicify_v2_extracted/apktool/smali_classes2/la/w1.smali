.class public final synthetic Lla/w1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lz0/D1;

.field public final synthetic c:F

.field public final synthetic d:F


# direct methods
.method public synthetic constructor <init>(ZLz0/D1;FF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lla/w1;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lla/w1;->b:Lz0/D1;

    .line 7
    .line 8
    iput p3, p0, Lla/w1;->c:F

    .line 9
    .line 10
    iput p4, p0, Lla/w1;->d:F

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-boolean v0, p0, Lla/w1;->a:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget-object v0, p0, Lla/w1;->b:Lz0/D1;

    .line 8
    .line 9
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iget v2, p0, Lla/w1;->c:F

    .line 20
    .line 21
    div-float/2addr v0, v2

    .line 22
    iget p0, p0, Lla/w1;->d:F

    .line 23
    .line 24
    cmpg-float v2, v0, p0

    .line 25
    .line 26
    if-gez v2, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    sub-float/2addr v0, p0

    .line 30
    const p0, 0x39da740e

    .line 31
    .line 32
    .line 33
    mul-float/2addr v0, p0

    .line 34
    const/high16 p0, 0x3f000000    # 0.5f

    .line 35
    .line 36
    invoke-static {v0, v1, p0}, Lui/j;->g(FFF)F

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    :goto_0
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method
