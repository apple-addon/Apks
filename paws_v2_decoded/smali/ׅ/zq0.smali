.class public final Lׅ/zq0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final synthetic A:Lcom/maxmpz/audioplayer/widget/MediaRouteButton;

.field public final B:Landroid/os/Handler;

.field public volatile А:Z

.field public final В:I


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/widget/MediaRouteButton;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/zq0;->A:Lcom/maxmpz/audioplayer/widget/MediaRouteButton;

    .line 5
    .line 6
    new-instance p1, Landroid/os/Handler;

    .line 7
    .line 8
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lׅ/zq0;->B:Landroid/os/Handler;

    .line 16
    .line 17
    iput p2, p0, Lׅ/zq0;->В:I

    .line 18
    .line 19
    return-void
.end method
