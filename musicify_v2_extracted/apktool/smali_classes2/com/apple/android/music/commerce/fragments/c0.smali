.class public final Lcom/apple/android/music/commerce/fragments/c0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnLayoutChangeListener;


# instance fields
.field public final synthetic a:Landroid/view/View;

.field public final synthetic b:Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;


# direct methods
.method public constructor <init>(Landroid/view/View;Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/c0;->a:Landroid/view/View;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/commerce/fragments/c0;->b:Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onLayoutChange(Landroid/view/View;IIIIIIII)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/c0;->a:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 4
    .line 5
    .line 6
    sub-int/2addr p5, p3

    .line 7
    mul-int/lit8 p5, p5, 0x64

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/utils/f1;->g()Landroid/util/DisplayMetrics;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    iget p2, p2, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 14
    .line 15
    div-int/2addr p5, p2

    .line 16
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/c0;->b:Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;

    .line 17
    .line 18
    iget-object p2, p0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->H:Ljava/lang/String;

    .line 19
    .line 20
    const/16 p2, 0x19

    .line 21
    .line 22
    if-ge p5, p2, :cond_1

    .line 23
    .line 24
    const/16 p2, 0x8

    .line 25
    .line 26
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 27
    .line 28
    .line 29
    iget-object p2, p0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->j:Lcom/apple/android/music/common/views/CustomTextView;

    .line 30
    .line 31
    if-eqz p2, :cond_0

    .line 32
    .line 33
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    const p4, 0x7f060081

    .line 38
    .line 39
    .line 40
    invoke-virtual {p3, p4}, Landroid/content/Context;->getColor(I)I

    .line 41
    .line 42
    .line 43
    move-result p3

    .line 44
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 45
    .line 46
    .line 47
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->y:Landroid/widget/ImageView;

    .line 48
    .line 49
    if-eqz p0, :cond_1

    .line 50
    .line 51
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    const p2, 0x7f08064c

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, p2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p0, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 63
    .line 64
    .line 65
    :cond_1
    return-void
.end method
