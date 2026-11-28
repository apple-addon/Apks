.class public final synthetic Lcom/apple/android/music/common/views/P;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/common/views/P;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/common/views/P;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/views/P;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/common/views/P;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Landroid/widget/ImageView;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    instance-of v0, p0, Landroid/graphics/drawable/AnimatedVectorDrawable;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    check-cast p0, Landroid/graphics/drawable/AnimatedVectorDrawable;

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/graphics/drawable/AnimatedVectorDrawable;->isRunning()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/graphics/drawable/AnimatedVectorDrawable;->start()V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    instance-of v0, p0, Lw5/d;

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    check-cast p0, Lw5/d;

    .line 35
    .line 36
    invoke-virtual {p0}, Lw5/d;->isRunning()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_1

    .line 41
    .line 42
    invoke-virtual {p0}, Lw5/d;->start()V

    .line 43
    .line 44
    .line 45
    :cond_1
    :goto_0
    return-void

    .line 46
    :pswitch_0
    sget p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->o0:I

    .line 47
    .line 48
    const/4 p0, 0x0

    .line 49
    check-cast v0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 50
    .line 51
    invoke-virtual {v0, p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onPageContentReady(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :pswitch_1
    check-cast v0, Lcom/apple/android/music/common/views/DancingProgressBar$a$a;

    .line 56
    .line 57
    iget-object p0, v0, Lcom/apple/android/music/common/views/DancingProgressBar$a$a;->a:Lcom/apple/android/music/common/views/DancingProgressBar$a;

    .line 58
    .line 59
    iget-object v0, p0, Lcom/apple/android/music/common/views/DancingProgressBar$a;->d:Landroid/animation/ValueAnimator;

    .line 60
    .line 61
    iget-object v1, p0, Lcom/apple/android/music/common/views/DancingProgressBar$a;->e:Lcom/apple/android/music/common/views/DancingProgressBar;

    .line 62
    .line 63
    iget v1, v1, Lcom/apple/android/music/common/views/DancingProgressBar;->c:I

    .line 64
    .line 65
    filled-new-array {v1, v1}, [I

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->setIntValues([I)V

    .line 70
    .line 71
    .line 72
    iget-object p0, p0, Lcom/apple/android/music/common/views/DancingProgressBar$a;->d:Landroid/animation/ValueAnimator;

    .line 73
    .line 74
    invoke-virtual {p0}, Landroid/animation/ValueAnimator;->end()V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    nop

    .line 79
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
