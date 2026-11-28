.class public final Lcom/apple/android/music/common/activity/J;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/activity/PlayerActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/PlayerActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/activity/J;->a:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/activity/J;->a:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->S0:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 4
    .line 5
    sget-object p2, Lcom/apple/android/music/common/activity/PlayerActivity$m;->EXPAND_PLAYER:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 6
    .line 7
    if-ne p1, p2, :cond_0

    .line 8
    .line 9
    sget-object p1, Lcom/apple/android/music/common/activity/PlayerActivity$m;->COLLAPSE_PLAYER:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/PlayerActivity;->i1(Lcom/apple/android/music/common/activity/PlayerActivity$m;)V

    .line 12
    .line 13
    .line 14
    const/4 p0, 0x1

    .line 15
    return p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return p0
.end method
