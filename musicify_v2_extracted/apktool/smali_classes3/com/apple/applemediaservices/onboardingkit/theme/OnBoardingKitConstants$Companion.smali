.class public final Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0006JL\u0010\u0014\u001a\u00020\u00112\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00042\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\n\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000fH\u0087\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$Companion;",
        "",
        "<init>",
        "()V",
        "",
        "isTabletMode",
        "(Lz0/n;I)Z",
        "isTablet",
        "LO1/f;",
        "horizontalMargins",
        "inlineBottomPadding",
        "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$TabletMode;",
        "tabletMode",
        "LV0/f0;",
        "dialogShape",
        "LS/t1;",
        "windowInsets",
        "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;",
        "invoke-ZUYZQmM",
        "(ZFFLcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$TabletMode;LV0/f0;LS/t1;Lz0/n;II)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;",
        "invoke",
        "defaultTableMode",
        "(Z)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$TabletMode;",
        "La0/g;",
        "defaultDialogShape",
        "(Z)La0/g;",
        "defaultWindowInsets",
        "(ZLz0/n;I)LS/t1;",
        "onboardingkit-ui_tvRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final defaultDialogShape(Z)La0/g;
    .locals 1

    .line 1
    const/16 p0, 0x1c

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    int-to-float p0, p0

    .line 6
    invoke-static {p0}, La0/h;->a(F)La0/g;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0

    .line 11
    :cond_0
    int-to-float p0, p0

    .line 12
    const/16 p1, 0xc

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-static {p0, p0, v0, v0, p1}, La0/h;->b(FFFFI)La0/g;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public final defaultTableMode(Z)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$TabletMode;
    .locals 7

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance p0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$TabletMode$Tablet;

    .line 4
    .line 5
    const/16 p1, 0x334

    .line 6
    .line 7
    int-to-float v4, p1

    .line 8
    const/16 p1, 0x26c

    .line 9
    .line 10
    int-to-float v2, p1

    .line 11
    const/16 p1, 0x208

    .line 12
    .line 13
    int-to-float v1, p1

    .line 14
    const/16 p1, 0x2c

    .line 15
    .line 16
    int-to-float v5, p1

    .line 17
    new-instance v0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$DialogSize;

    .line 18
    .line 19
    const/4 v6, 0x0

    .line 20
    move v3, v1

    .line 21
    invoke-direct/range {v0 .. v6}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$DialogSize;-><init>(FFFFFLkotlin/jvm/internal/g;)V

    .line 22
    .line 23
    .line 24
    invoke-direct {p0, v0}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$TabletMode$Tablet;-><init>(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$DialogSize;)V

    .line 25
    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_0
    sget-object p0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$TabletMode$NotTablet;->INSTANCE:Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$TabletMode$NotTablet;

    .line 29
    .line 30
    return-object p0
.end method

.method public final defaultWindowInsets(ZLz0/n;I)LS/t1;
    .locals 0

    .line 1
    const p0, -0x3da51926

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, p0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const p0, 0x50581470

    .line 10
    .line 11
    .line 12
    invoke-interface {p2, p0}, Lz0/n;->P(I)V

    .line 13
    .line 14
    .line 15
    sget-object p0, LS/w1;->x:Ljava/util/WeakHashMap;

    .line 16
    .line 17
    invoke-static {p2}, LS/w1$a;->c(Lz0/n;)LS/w1;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    new-instance p1, LS/z0;

    .line 22
    .line 23
    iget-object p0, p0, LS/w1;->g:LS/b;

    .line 24
    .line 25
    sget p3, LS/B1;->f:I

    .line 26
    .line 27
    invoke-direct {p1, p0, p3}, LS/z0;-><init>(LS/t1;I)V

    .line 28
    .line 29
    .line 30
    invoke-interface {p2}, Lz0/n;->J()V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const p0, 0x50598015

    .line 35
    .line 36
    .line 37
    invoke-interface {p2, p0}, Lz0/n;->P(I)V

    .line 38
    .line 39
    .line 40
    sget-object p0, LS/w1;->x:Ljava/util/WeakHashMap;

    .line 41
    .line 42
    invoke-static {p2}, LS/w1$a;->c(Lz0/n;)LS/w1;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    new-instance p1, LS/z0;

    .line 47
    .line 48
    iget-object p0, p0, LS/w1;->g:LS/b;

    .line 49
    .line 50
    const/16 p3, 0x10

    .line 51
    .line 52
    invoke-direct {p1, p0, p3}, LS/z0;-><init>(LS/t1;I)V

    .line 53
    .line 54
    .line 55
    invoke-interface {p2}, Lz0/n;->J()V

    .line 56
    .line 57
    .line 58
    :goto_0
    invoke-interface {p2}, Lz0/n;->J()V

    .line 59
    .line 60
    .line 61
    return-object p1
.end method

.method public final invoke-ZUYZQmM(ZFFLcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$TabletMode;LV0/f0;LS/t1;Lz0/n;II)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;
    .locals 7

    .line 1
    const v0, 0x484252a1

    .line 2
    .line 3
    .line 4
    invoke-interface {p7, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    and-int/lit8 v0, p9, 0x1

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    shr-int/lit8 p1, p8, 0x12

    .line 12
    .line 13
    and-int/lit8 p1, p1, 0xe

    .line 14
    .line 15
    invoke-virtual {p0, p7, p1}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$Companion;->isTabletMode(Lz0/n;I)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    :cond_0
    and-int/lit8 v0, p9, 0x2

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    sget p2, Lcom/apple/applemediaservices/onboardingkit/ui/R$dimen;->modal_margin:I

    .line 24
    .line 25
    invoke-static {p7, p2}, LE1/M;->f(Lz0/n;I)F

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    :cond_1
    move v1, p2

    .line 30
    and-int/lit8 p2, p9, 0x4

    .line 31
    .line 32
    if-eqz p2, :cond_2

    .line 33
    .line 34
    sget p2, Lcom/apple/applemediaservices/onboardingkit/ui/R$dimen;->inline_bottom_padding:I

    .line 35
    .line 36
    invoke-static {p7, p2}, LE1/M;->f(Lz0/n;I)F

    .line 37
    .line 38
    .line 39
    move-result p3

    .line 40
    :cond_2
    move v2, p3

    .line 41
    and-int/lit8 p2, p9, 0x8

    .line 42
    .line 43
    if-eqz p2, :cond_3

    .line 44
    .line 45
    invoke-virtual {p0, p1}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$Companion;->defaultTableMode(Z)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$TabletMode;

    .line 46
    .line 47
    .line 48
    move-result-object p4

    .line 49
    :cond_3
    move-object v3, p4

    .line 50
    and-int/lit8 p2, p9, 0x10

    .line 51
    .line 52
    if-eqz p2, :cond_4

    .line 53
    .line 54
    invoke-virtual {p0, p1}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$Companion;->defaultDialogShape(Z)La0/g;

    .line 55
    .line 56
    .line 57
    move-result-object p5

    .line 58
    :cond_4
    move-object v4, p5

    .line 59
    and-int/lit8 p2, p9, 0x20

    .line 60
    .line 61
    if-eqz p2, :cond_5

    .line 62
    .line 63
    and-int/lit8 p2, p8, 0xe

    .line 64
    .line 65
    shr-int/lit8 p3, p8, 0xf

    .line 66
    .line 67
    and-int/lit8 p3, p3, 0x70

    .line 68
    .line 69
    or-int/2addr p2, p3

    .line 70
    invoke-virtual {p0, p1, p7, p2}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$Companion;->defaultWindowInsets(ZLz0/n;I)LS/t1;

    .line 71
    .line 72
    .line 73
    move-result-object p6

    .line 74
    :cond_5
    move-object v5, p6

    .line 75
    new-instance v0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;

    .line 76
    .line 77
    const/4 v6, 0x0

    .line 78
    invoke-direct/range {v0 .. v6}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;-><init>(FFLcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$TabletMode;LV0/f0;LS/t1;Lkotlin/jvm/internal/g;)V

    .line 79
    .line 80
    .line 81
    invoke-interface {p7}, Lz0/n;->J()V

    .line 82
    .line 83
    .line 84
    return-object v0
.end method

.method public final isTabletMode(Lz0/n;I)Z
    .locals 0

    .line 1
    const p0, -0x7b851ab6

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    sget p0, Lcom/apple/applemediaservices/onboardingkit/ui/R$bool;->isTabletLayout:I

    .line 8
    .line 9
    invoke-static {p1, p0}, LE1/M;->e(Lz0/n;I)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    invoke-interface {p1}, Lz0/n;->J()V

    .line 14
    .line 15
    .line 16
    return p0
.end method
