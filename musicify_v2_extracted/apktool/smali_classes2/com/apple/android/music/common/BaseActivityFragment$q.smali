.class public final Lcom/apple/android/music/common/BaseActivityFragment$q;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/BaseActivityFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/BaseActivityFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/BaseActivityFragment$q;->a:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onEventMainThread(Lcom/apple/android/music/events/PlayerFragmentSlideEvent;)V
    .locals 1

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment$q;->a:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 7
    .line 8
    iget p1, p1, Lcom/apple/android/music/events/PlayerFragmentSlideEvent;->a:F

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onBottomSheetSlide(F)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
