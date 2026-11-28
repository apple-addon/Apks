.class public final Lcom/apple/android/music/player/A$r;
.super Landroid/animation/AnimatorListenerAdapter;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/A;->j0(Lcom/apple/android/music/player/A$a;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/A$a;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/A$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/A$r;->a:Lcom/apple/android/music/player/A$a;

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
    iget-object p0, p0, Lcom/apple/android/music/player/A$r;->a:Lcom/apple/android/music/player/A$a;

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput-object p1, p0, Lcom/apple/android/music/player/A$a;->B:Landroid/animation/Animator;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lcom/apple/android/music/player/A$a;->D:Z

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/player/A$a;->F:Lcom/apple/android/music/player/x;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/player/x;->run()V

    .line 19
    .line 20
    .line 21
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/player/A$a;->F:Lcom/apple/android/music/player/x;

    .line 22
    .line 23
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
    iget-object p0, p0, Lcom/apple/android/music/player/A$r;->a:Lcom/apple/android/music/player/A$a;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/apple/android/music/player/A$a;->B:Landroid/animation/Animator;

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    iput-boolean p1, p0, Lcom/apple/android/music/player/A$a;->D:Z

    .line 12
    .line 13
    return-void
.end method
