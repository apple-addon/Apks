.class public Lcom/auraudio/music/ui/lyric/PlayLyricView$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/animation/Animation$AnimationListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/lyric/PlayLyricView;->g(I)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/lyric/PlayLyricView;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/lyric/PlayLyricView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView$b;->a:Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/view/animation/Animation;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView$b;->a:Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p1, Lcom/auraudio/music/ui/lyric/PlayLyricView;->y2:Z

    .line 5
    .line 6
    return-void
.end method

.method public onAnimationRepeat(Landroid/view/animation/Animation;)V
    .locals 0

    return-void
.end method

.method public onAnimationStart(Landroid/view/animation/Animation;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/PlayLyricView$b;->a:Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p1, Lcom/auraudio/music/ui/lyric/PlayLyricView;->y2:Z

    .line 5
    .line 6
    return-void
.end method
