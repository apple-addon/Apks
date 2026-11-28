.class public final Lcom/apple/android/music/player/fragment/Z$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/widget/PopupWindow$OnDismissListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/Z;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/Z;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/Z;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/Z$a;->a:Lcom/apple/android/music/player/fragment/Z;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onDismiss()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/Z$a;->a:Lcom/apple/android/music/player/fragment/Z;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/Z;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/e;->O1()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/Z;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/e;->a2()V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/Z;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l1:Landroid/widget/PopupWindow;

    .line 17
    .line 18
    return-void
.end method
