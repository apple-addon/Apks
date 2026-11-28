.class public final Lcom/apple/android/music/listennow/ListenNowEpoxyController$k;
.super Landroid/animation/AnimatorListenerAdapter;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/listennow/ListenNowEpoxyController;->animateLiveBadgingUpdate(Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/widget/TextView;

.field public final synthetic b:F

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public constructor <init>(FLandroid/widget/TextView;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$k;->a:Landroid/widget/TextView;

    .line 2
    .line 3
    iput p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$k;->b:F

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$k;->c:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onAnimationStart(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    const-string v0, "animation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$k;->a:Landroid/widget/TextView;

    .line 7
    .line 8
    iget v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$k;->b:F

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/view/View;->setPivotY(F)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$k;->c:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
