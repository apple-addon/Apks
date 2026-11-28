.class public final synthetic Lo7/h0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic a:Landroid/graphics/drawable/GradientDrawable;

.field public final synthetic b:Lm7/f$b;


# direct methods
.method public synthetic constructor <init>(Landroid/graphics/drawable/GradientDrawable;Lm7/f$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo7/h0;->a:Landroid/graphics/drawable/GradientDrawable;

    .line 5
    .line 6
    iput-object p2, p0, Lo7/h0;->b:Lm7/f$b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lo7/h0;->b:Lm7/f$b;

    .line 2
    .line 3
    iget-object p0, p0, Lo7/h0;->a:Landroid/graphics/drawable/GradientDrawable;

    .line 4
    .line 5
    invoke-static {p0, v0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->k(Landroid/graphics/drawable/GradientDrawable;Lm7/f$b;Landroid/animation/ValueAnimator;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
