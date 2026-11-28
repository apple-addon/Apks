.class public final Lcom/apple/android/music/profiles/ArtistEpoxyController$f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnLayoutChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/profiles/ArtistEpoxyController;->createAndAssignMotionManager(Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/view/TextureView;

.field public final synthetic b:LY7/d;

.field public final synthetic c:LS/B0;


# direct methods
.method public constructor <init>(Landroid/view/TextureView;LY7/d;LS/B0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController$f;->a:Landroid/view/TextureView;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController$f;->b:LY7/d;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController$f;->c:LS/B0;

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
    iget-object p2, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController$f;->a:Landroid/view/TextureView;

    .line 5
    .line 6
    invoke-virtual {p2}, Landroid/view/TextureView;->getSurfaceTextureListener()Landroid/view/TextureView$SurfaceTextureListener;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    iget-object p3, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController$f;->b:LY7/d;

    .line 11
    .line 12
    if-ne p2, p3, :cond_0

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController$f;->c:LS/B0;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, LS/B0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method
