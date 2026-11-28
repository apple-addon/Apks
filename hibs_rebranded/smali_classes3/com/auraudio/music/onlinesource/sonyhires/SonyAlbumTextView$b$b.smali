.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/animation/Animation$AnimationListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-static {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->b(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;Z)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onAnimationRepeat(Landroid/view/animation/Animation;)V
    .locals 0

    return-void
.end method

.method public onAnimationStart(Landroid/view/animation/Animation;)V
    .locals 0

    return-void
.end method
