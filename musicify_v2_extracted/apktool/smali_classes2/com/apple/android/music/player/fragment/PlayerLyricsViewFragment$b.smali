.class public final Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/l<",
        "Landroid/view/View;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$b;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Landroid/view/View;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$b;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 6
    .line 7
    iget-object v0, v0, Lq8/X4;->i0:Lq8/t2;

    .line 8
    .line 9
    iget-object v0, v0, Lq8/t2;->h0:Lq8/pb;

    .line 10
    .line 11
    iget-object v0, v0, Lq8/pb;->b0:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->v()V

    .line 14
    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {v0, v1, v1}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->w(Ljava/lang/Integer;Loi/l;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sget-object v1, Lm2/g;->a:Ljava/lang/ThreadLocal;

    .line 25
    .line 26
    const v1, 0x7f07020f

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getFloat(I)F

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const/high16 v1, 0x437f0000    # 255.0f

    .line 34
    .line 35
    mul-float/2addr v0, v1

    .line 36
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    const/16 v1, 0xff

    .line 41
    .line 42
    invoke-static {v0, v1, v1, v1}, Landroid/graphics/Color;->argb(IIII)I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 47
    .line 48
    iget-object p0, p0, Lq8/X4;->i0:Lq8/t2;

    .line 49
    .line 50
    iget-object p0, p0, Lq8/t2;->h0:Lq8/pb;

    .line 51
    .line 52
    iget-object p0, p0, Lq8/pb;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 53
    .line 54
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    const v1, 0x7f070210

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getDimension(I)F

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    const/4 v1, 0x0

    .line 66
    invoke-virtual {p0, p1, v1, v1, v0}, Landroid/widget/TextView;->setShadowLayer(FFFI)V

    .line 67
    .line 68
    .line 69
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    .line 71
    return-object p0
.end method
