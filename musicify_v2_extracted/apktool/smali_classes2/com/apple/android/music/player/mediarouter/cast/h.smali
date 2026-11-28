.class public final synthetic Lcom/apple/android/music/player/mediarouter/cast/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/mediarouter/cast/CastSender;

.field public final synthetic b:Lcom/apple/android/music/common/activity/BaseActivity;

.field public final synthetic c:Lw2/a;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/player/mediarouter/cast/CastSender;Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/h;->a:Lcom/apple/android/music/player/mediarouter/cast/CastSender;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/mediarouter/cast/h;->b:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player/mediarouter/cast/h;->c:Lw2/a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/h;->b:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/h;->a:Lcom/apple/android/music/player/mediarouter/cast/CastSender;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/h;->c:Lw2/a;

    .line 6
    .line 7
    invoke-static {v1, v0, p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->w(Lcom/apple/android/music/player/mediarouter/cast/CastSender;Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
