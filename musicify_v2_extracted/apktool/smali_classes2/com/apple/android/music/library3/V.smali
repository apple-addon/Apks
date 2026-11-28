.class public final synthetic Lcom/apple/android/music/library3/V;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/library3/V;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/library3/V;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, [I

    .line 7
    .line 8
    check-cast p2, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 9
    .line 10
    check-cast p3, Ljava/lang/Boolean;

    .line 11
    .line 12
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    const-string p3, "restingColor"

    .line 17
    .line 18
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string p3, "flexbox"

    .line 22
    .line 23
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-static {p2}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->A(Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;)Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    if-eqz p2, :cond_1

    .line 31
    .line 32
    if-eqz p0, :cond_0

    .line 33
    .line 34
    const/high16 p0, 0x3f800000    # 1.0f

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 p0, 0x0

    .line 38
    :goto_0
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    const/4 p3, 0x0

    .line 43
    invoke-virtual {p2, p1, p3, p0}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->b([I[FLjava/lang/Float;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 47
    .line 48
    return-object p0

    .line 49
    :pswitch_0
    check-cast p1, LV/x;

    .line 50
    .line 51
    check-cast p2, Ljava/lang/Integer;

    .line 52
    .line 53
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 54
    .line 55
    .line 56
    check-cast p3, Lcom/apple/android/music/library/model/LibrarySections;

    .line 57
    .line 58
    const-string p0, "$this$itemsIndexed"

    .line 59
    .line 60
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    const-string p0, "<unused var>"

    .line 64
    .line 65
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    const/16 p0, 0xc

    .line 69
    .line 70
    invoke-static {p0}, LGj/a;->b(I)J

    .line 71
    .line 72
    .line 73
    move-result-wide p0

    .line 74
    new-instance p2, LV/c;

    .line 75
    .line 76
    invoke-direct {p2, p0, p1}, LV/c;-><init>(J)V

    .line 77
    .line 78
    .line 79
    return-object p2

    .line 80
    nop

    .line 81
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
