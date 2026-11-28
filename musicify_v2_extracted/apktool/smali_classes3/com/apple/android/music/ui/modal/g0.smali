.class public final synthetic Lcom/apple/android/music/ui/modal/g0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:F


# direct methods
.method public synthetic constructor <init>(FF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/apple/android/music/ui/modal/g0;->a:F

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/ui/modal/g0;->b:F

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    check-cast p1, Lxh/W;

    .line 2
    .line 3
    const-string v0, "$this$rememberBottomSheetState"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, Lcom/apple/android/music/ui/modal/u0;->COLLAPSED:Lcom/apple/android/music/ui/modal/u0;

    .line 9
    .line 10
    iget v1, p1, Lxh/W;->a:I

    .line 11
    .line 12
    int-to-float v2, v1

    .line 13
    iget-object v3, p1, Lxh/W;->b:LO1/c;

    .line 14
    .line 15
    iget v4, p0, Lcom/apple/android/music/ui/modal/g0;->a:F

    .line 16
    .line 17
    invoke-interface {v3, v4}, LO1/c;->A1(F)F

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    sub-float/2addr v2, v4

    .line 22
    invoke-virtual {p1, v0, v2}, Lxh/W;->a(Lcom/apple/android/music/ui/modal/u0;F)V

    .line 23
    .line 24
    .line 25
    sget-object v0, Lcom/apple/android/music/ui/modal/u0;->HALF_EXPANDED:Lcom/apple/android/music/ui/modal/u0;

    .line 26
    .line 27
    sget v2, Lcom/apple/android/music/ui/modal/p0;->a:F

    .line 28
    .line 29
    int-to-float v1, v1

    .line 30
    invoke-interface {v3, v2}, LO1/c;->A1(F)F

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    sub-float/2addr v1, v2

    .line 35
    invoke-virtual {p1, v0, v1}, Lxh/W;->a(Lcom/apple/android/music/ui/modal/u0;F)V

    .line 36
    .line 37
    .line 38
    sget-object v0, Lcom/apple/android/music/ui/modal/u0;->EXPANDED:Lcom/apple/android/music/ui/modal/u0;

    .line 39
    .line 40
    iget p0, p0, Lcom/apple/android/music/ui/modal/g0;->b:F

    .line 41
    .line 42
    invoke-interface {v3, p0}, LO1/c;->A1(F)F

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    invoke-virtual {p1, v0, p0}, Lxh/W;->a(Lcom/apple/android/music/ui/modal/u0;F)V

    .line 47
    .line 48
    .line 49
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 50
    .line 51
    return-object p0
.end method
