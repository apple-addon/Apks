.class public final Lcom/apple/android/music/player/fragment/m$g;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/m;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/m;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/m$g;->a:Lcom/apple/android/music/player/fragment/m;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onEventMainThread(Lcom/apple/android/music/events/PlayerFragmentSlideEvent;)V
    .locals 0

    .line 1
    iget p1, p1, Lcom/apple/android/music/events/PlayerFragmentSlideEvent;->a:F

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m$g;->a:Lcom/apple/android/music/player/fragment/m;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/m;->onBottomSheetSlide(F)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
