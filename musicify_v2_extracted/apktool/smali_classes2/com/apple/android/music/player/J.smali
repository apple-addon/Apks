.class public final Lcom/apple/android/music/player/J;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnLayoutChangeListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/A;

.field public final synthetic b:Lq8/o9;

.field public final synthetic c:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/A;Lq8/o9;ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/J;->a:Lcom/apple/android/music/player/A;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/J;->b:Lq8/o9;

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/apple/android/music/player/J;->c:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onLayoutChange(Landroid/view/View;IIIIIIII)V
    .locals 0

    .line 1
    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/apple/android/music/player/J;->b:Lq8/o9;

    .line 5
    .line 6
    iget-object p1, p1, Lq8/o9;->X:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 7
    .line 8
    const-string p2, "bgLineFlexbox"

    .line 9
    .line 10
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-boolean p2, p0, Lcom/apple/android/music/player/J;->c:Z

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/player/J;->a:Lcom/apple/android/music/player/A;

    .line 16
    .line 17
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/player/A;->U(Lcom/apple/android/music/player/A;Lcom/google/android/flexbox/FlexboxLayout;Z)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
