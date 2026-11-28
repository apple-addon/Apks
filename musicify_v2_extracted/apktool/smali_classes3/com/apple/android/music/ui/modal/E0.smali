.class public final synthetic Lcom/apple/android/music/ui/modal/E0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:F


# direct methods
.method public synthetic constructor <init>(F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/apple/android/music/ui/modal/E0;->a:F

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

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
    int-to-float v1, v1

    .line 13
    invoke-virtual {p1, v0, v1}, Lxh/W;->a(Lcom/apple/android/music/ui/modal/u0;F)V

    .line 14
    .line 15
    .line 16
    sget-object v0, Lcom/apple/android/music/ui/modal/u0;->EXPANDED:Lcom/apple/android/music/ui/modal/u0;

    .line 17
    .line 18
    iget-object v1, p1, Lxh/W;->b:LO1/c;

    .line 19
    .line 20
    iget p0, p0, Lcom/apple/android/music/ui/modal/E0;->a:F

    .line 21
    .line 22
    invoke-interface {v1, p0}, LO1/c;->A1(F)F

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    invoke-virtual {p1, v0, p0}, Lxh/W;->a(Lcom/apple/android/music/ui/modal/u0;F)V

    .line 27
    .line 28
    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    .line 31
    return-object p0
.end method
