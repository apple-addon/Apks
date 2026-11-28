.class public final Lcom/apple/android/music/common/views/VocalAttenuationControl$j$b$a;
.super Landroid/animation/AnimatorListenerAdapter;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/views/VocalAttenuationControl$j$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/views/VocalAttenuationControl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$j$b$a;->a:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    const-string v0, "animation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$j$b$a;->a:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e:Lq8/eg;

    .line 9
    .line 10
    iget-object p0, p0, Lq8/eg;->a0:Lcom/apple/android/music/common/views/MaskingView;

    .line 11
    .line 12
    const/4 p1, 0x4

    .line 13
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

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
    iget-object p0, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$j$b$a;->a:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e:Lq8/eg;

    .line 9
    .line 10
    iget-object p0, p0, Lq8/eg;->Z:Landroid/widget/ImageView;

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    invoke-virtual {p0, p1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
