.class public final synthetic Lcom/apple/android/music/ui/modal/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Loi/a;


# direct methods
.method public synthetic constructor <init>(ILoi/a;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/ui/modal/r;->a:I

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/ui/modal/r;->b:Loi/a;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/ui/modal/r;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/ui/modal/r;->b:Loi/a;

    .line 7
    .line 8
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Ljava/lang/Number;

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    const/4 v0, 0x0

    .line 19
    cmpg-float v1, p0, v0

    .line 20
    .line 21
    if-gez v1, :cond_0

    .line 22
    .line 23
    move p0, v0

    .line 24
    :cond_0
    const/high16 v0, 0x3f800000    # 1.0f

    .line 25
    .line 26
    cmpl-float v1, p0, v0

    .line 27
    .line 28
    if-lez v1, :cond_1

    .line 29
    .line 30
    move p0, v0

    .line 31
    :cond_1
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :pswitch_0
    iget-object p0, p0, Lcom/apple/android/music/ui/modal/r;->b:Loi/a;

    .line 37
    .line 38
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    .line 43
    return-object p0

    .line 44
    nop

    .line 45
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
