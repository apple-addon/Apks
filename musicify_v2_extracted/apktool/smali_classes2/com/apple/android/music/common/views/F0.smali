.class public final synthetic Lcom/apple/android/music/common/views/F0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQ2/b$j;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/views/VocalAttenuationControl;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/views/F0;->a:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LQ2/b;FF)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/F0;->a:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e:Lq8/eg;

    .line 4
    .line 5
    iget-object p0, p0, Lq8/eg;->Y:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 6
    .line 7
    const-string p1, "imageContainer"

    .line 8
    .line 9
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-static {p2}, Lqi/a;->b(F)I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    iput p2, p1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 29
    .line 30
    const-string p1, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"

    .line 31
    .line 32
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p0
.end method
