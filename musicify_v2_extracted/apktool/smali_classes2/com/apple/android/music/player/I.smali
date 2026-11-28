.class public final Lcom/apple/android/music/player/I;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnLayoutChangeListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/A;

.field public final synthetic b:Lq8/o9;

.field public final synthetic c:Z

.field public final synthetic d:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/A;Lq8/o9;ZI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/I;->a:Lcom/apple/android/music/player/A;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/I;->b:Lq8/o9;

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/apple/android/music/player/I;->c:Z

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/android/music/player/I;->d:I

    .line 11
    .line 12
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
    iget-object p1, p0, Lcom/apple/android/music/player/I;->b:Lq8/o9;

    .line 5
    .line 6
    iget-object p2, p1, Lq8/o9;->Y:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 7
    .line 8
    const-string p3, "karaokeLineFlexbox"

    .line 9
    .line 10
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-boolean p3, p0, Lcom/apple/android/music/player/I;->c:Z

    .line 14
    .line 15
    iget-object p4, p0, Lcom/apple/android/music/player/I;->a:Lcom/apple/android/music/player/A;

    .line 16
    .line 17
    invoke-static {p4, p2, p3}, Lcom/apple/android/music/player/A;->U(Lcom/apple/android/music/player/A;Lcom/google/android/flexbox/FlexboxLayout;Z)V

    .line 18
    .line 19
    .line 20
    iget p0, p0, Lcom/apple/android/music/player/I;->d:I

    .line 21
    .line 22
    invoke-static {p4, p0, p1}, Lcom/apple/android/music/player/A;->T(Lcom/apple/android/music/player/A;ILq8/o9;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
