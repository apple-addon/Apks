.class public final Lcom/apple/android/music/library/fragments/D;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/D;->a:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/D;->a:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->f0:Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/banner/ActionBannerViewModel;->notifySortBubbleTipVisible(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
