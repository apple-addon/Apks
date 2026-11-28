.class public final Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$s;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onLongClick(Landroid/view/View;)Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$s;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->o0:Lcom/apple/android/music/player/V0;

    .line 4
    .line 5
    invoke-static {p0, p1, v0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->g2(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;Landroid/view/View;Lcom/apple/android/music/player/i1;)V

    .line 6
    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0
.end method
