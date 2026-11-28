.class public final Lcom/apple/android/music/player/fragment/e$a;
.super Landroid/animation/AnimatorListenerAdapter;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/e;->N1(I[I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public a:Z

.field public final synthetic b:I

.field public final synthetic c:Lcom/apple/android/music/player/fragment/e;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/e;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/e$a;->c:Lcom/apple/android/music/player/fragment/e;

    .line 2
    .line 3
    iput p2, p0, Lcom/apple/android/music/player/fragment/e$a;->b:I

    .line 4
    .line 5
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput-boolean p1, p0, Lcom/apple/android/music/player/fragment/e$a;->a:Z

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final onAnimationCancel(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lcom/apple/android/music/player/fragment/e$a;->a:Z

    .line 3
    .line 4
    return-void
.end method

.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget-boolean p1, p0, Lcom/apple/android/music/player/fragment/e$a;->a:Z

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/e$a;->c:Lcom/apple/android/music/player/fragment/e;

    .line 4
    .line 5
    iget p0, p0, Lcom/apple/android/music/player/fragment/e$a;->b:I

    .line 6
    .line 7
    invoke-virtual {v0, p0, p1}, Lcom/apple/android/music/player/fragment/e;->Y1(IZ)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
