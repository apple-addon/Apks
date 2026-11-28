.class public final Lcom/apple/android/music/common/BaseActivityFragment$p;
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
    iput-object p1, p0, Lcom/apple/android/music/common/BaseActivityFragment$p;->a:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onEventMainThread(Lcom/apple/android/music/events/PlayerFragmentCollapsedEvent;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment$p;->a:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onBottomSheetCollapsed()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
