.class public final Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$a;,
        Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$b;,
        Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u0008\u0007\u0018\u0000 62\u00020\u0001:\u0003789B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0015\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0013\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\r0\t\u00a2\u0006\u0004\u0008\u000e\u0010\u000cJ\u0013\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\t\u00a2\u0006\u0004\u0008\u0010\u0010\u000cJ\r\u0010\u0011\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\r\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u001f\u0010 J\u001d\u0010$\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!\u00a2\u0006\u0004\u0008$\u0010%J\r\u0010&\u001a\u00020\u0006\u00a2\u0006\u0004\u0008&\u0010\u0008R\u001c\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\'8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008(\u0010)R\u001a\u0010*\u001a\u0008\u0012\u0004\u0012\u00020\r0\'8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008*\u0010)R\u001a\u0010+\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\'8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008+\u0010)R\u0017\u0010-\u001a\u00020,8\u0006\u00a2\u0006\u000c\n\u0004\u0008-\u0010.\u001a\u0004\u0008/\u00100R\"\u00101\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00081\u00102\u001a\u0004\u00083\u0010\u0015\"\u0004\u00084\u00105\u00a8\u0006:"
    }
    d2 = {
        "Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "",
        "onCleared",
        "()V",
        "Landroidx/lifecycle/H;",
        "Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$b;",
        "getCoverArtLiveResult",
        "()Landroidx/lifecycle/H;",
        "",
        "getPlayerBackgroundEnabledResult",
        "Landroid/util/Size;",
        "getPlayerSizeResult",
        "getPlayerSize",
        "()Landroid/util/Size;",
        "",
        "getPlayerAspectRatio",
        "()F",
        "isThermalThrottled",
        "()Z",
        "Landroid/graphics/Bitmap;",
        "resource",
        "LJ4/x;",
        "mediaBrowser",
        "submitBitmap",
        "(Landroid/graphics/Bitmap;LJ4/x;)V",
        "enabled",
        "enablePlayerBackgroundAnimation",
        "(Z)V",
        "",
        "width",
        "height",
        "setPlayerSize",
        "(II)V",
        "resetPlayerSize",
        "Landroidx/lifecycle/MutableLiveData;",
        "mBitmapResult",
        "Landroidx/lifecycle/MutableLiveData;",
        "mAnimationEnabledResult",
        "mPlayerSizeResult",
        "LY7/a;",
        "motionMgrRegistry",
        "LY7/a;",
        "getMotionMgrRegistry",
        "()LY7/a;",
        "batteryTemperature",
        "F",
        "getBatteryTemperature",
        "setBatteryTemperature",
        "(F)V",
        "Companion",
        "a",
        "b",
        "c",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8

.field public static final Companion:Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$a;

.field public static final PLAYER_ASPECT_RATIO_UNINITIALIZED:F

.field private static final PLAYER_SIZE_UNINITIALIZED:Landroid/util/Size;


# instance fields
.field private batteryTemperature:F

.field private final mAnimationEnabledResult:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final mBitmapResult:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$b;",
            ">;"
        }
    .end annotation
.end field

.field private final mPlayerSizeResult:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Landroid/util/Size;",
            ">;"
        }
    .end annotation
.end field

.field private final motionMgrRegistry:LY7/a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->Companion:Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$a;

    .line 7
    .line 8
    new-instance v0, Landroid/util/Size;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, v1, v1}, Landroid/util/Size;-><init>(II)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->PLAYER_SIZE_UNINITIALIZED:Landroid/util/Size;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 1

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 10
    .line 11
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->mBitmapResult:Landroidx/lifecycle/MutableLiveData;

    .line 15
    .line 16
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 17
    .line 18
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->mAnimationEnabledResult:Landroidx/lifecycle/MutableLiveData;

    .line 22
    .line 23
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 24
    .line 25
    sget-object v0, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->PLAYER_SIZE_UNINITIALIZED:Landroid/util/Size;

    .line 26
    .line 27
    invoke-direct {p1, v0}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->mPlayerSizeResult:Landroidx/lifecycle/MutableLiveData;

    .line 31
    .line 32
    new-instance p1, LY7/b;

    .line 33
    .line 34
    invoke-direct {p1}, LY7/b;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->motionMgrRegistry:LY7/a;

    .line 38
    .line 39
    return-void
.end method

.method public static final synthetic access$getPLAYER_SIZE_UNINITIALIZED$cp()Landroid/util/Size;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->PLAYER_SIZE_UNINITIALIZED:Landroid/util/Size;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public final enablePlayerBackgroundAnimation(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->mAnimationEnabledResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final getBatteryTemperature()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->batteryTemperature:F

    .line 2
    .line 3
    return p0
.end method

.method public final getCoverArtLiveResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->mBitmapResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMotionMgrRegistry()LY7/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->motionMgrRegistry:LY7/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlayerAspectRatio()F
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->getPlayerSize()Landroid/util/Size;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->PLAYER_SIZE_UNINITIALIZED:Landroid/util/Size;

    .line 6
    .line 7
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/util/Size;->getHeight()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p0}, Landroid/util/Size;->getWidth()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    int-to-float v0, v0

    .line 25
    invoke-virtual {p0}, Landroid/util/Size;->getHeight()I

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    int-to-float p0, p0

    .line 30
    div-float/2addr v0, p0

    .line 31
    return v0

    .line 32
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 33
    return p0
.end method

.method public final getPlayerBackgroundEnabledResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->mAnimationEnabledResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlayerSize()Landroid/util/Size;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->getPlayerSizeResult()Landroidx/lifecycle/H;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Landroid/util/Size;

    .line 10
    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    sget-object p0, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->PLAYER_SIZE_UNINITIALIZED:Landroid/util/Size;

    .line 14
    .line 15
    :cond_0
    return-object p0
.end method

.method public final getPlayerSizeResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Landroid/util/Size;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->mPlayerSizeResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isThermalThrottled()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->batteryTemperature:F

    .line 2
    .line 3
    const/high16 v0, 0x42300000    # 44.0f

    .line 4
    .line 5
    cmpl-float p0, p0, v0

    .line 6
    .line 7
    if-ltz p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public onCleared()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/lifecycle/b0;->onCleared()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->mBitmapResult:Landroidx/lifecycle/MutableLiveData;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->motionMgrRegistry:LY7/a;

    .line 11
    .line 12
    invoke-interface {p0}, LY7/a;->clear()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final resetPlayerSize()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->mPlayerSizeResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->PLAYER_SIZE_UNINITIALIZED:Landroid/util/Size;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setBatteryTemperature(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->batteryTemperature:F

    .line 2
    .line 3
    return-void
.end method

.method public final setPlayerSize(II)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->mPlayerSizeResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    new-instance v0, Landroid/util/Size;

    .line 4
    .line 5
    invoke-direct {v0, p1, p2}, Landroid/util/Size;-><init>(II)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final submitBitmap(Landroid/graphics/Bitmap;LJ4/x;)V
    .locals 1

    .line 1
    const-string v0, "resource"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    invoke-virtual {p2}, LJ4/B;->O()Lz3/W;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget v0, v0, Lz3/W;->a:I

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p2}, LJ4/B;->O()Lz3/W;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    iget p2, p2, Lz3/W;->b:I

    .line 21
    .line 22
    if-eqz p2, :cond_0

    .line 23
    .line 24
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->mBitmapResult:Landroidx/lifecycle/MutableLiveData;

    .line 25
    .line 26
    new-instance p1, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$b;

    .line 27
    .line 28
    sget-object p2, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$c;->ALL_BLACK_BACKGROUND_REQUESTED:Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$c;

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    invoke-direct {p1, p2, v0}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$b;-><init>(Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$c;Landroid/graphics/Bitmap;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_0
    sget-object p2, Lcom/google/android/renderscript/Toolkit;->a:Lcom/google/android/renderscript/Toolkit;

    .line 39
    .line 40
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    div-int/lit8 p2, p2, 0x2

    .line 45
    .line 46
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    div-int/lit8 v0, v0, 0x2

    .line 51
    .line 52
    invoke-static {p1, p2, v0}, Lcom/google/android/renderscript/Toolkit;->b(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->mBitmapResult:Landroidx/lifecycle/MutableLiveData;

    .line 57
    .line 58
    new-instance p2, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$b;

    .line 59
    .line 60
    sget-object v0, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$c;->BITMAP_ACCEPTED:Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$c;

    .line 61
    .line 62
    invoke-direct {p2, v0, p1}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$b;-><init>(Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$c;Landroid/graphics/Bitmap;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0, p2}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    return-void
.end method
