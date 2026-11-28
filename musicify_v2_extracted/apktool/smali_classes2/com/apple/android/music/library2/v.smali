.class public final synthetic Lcom/apple/android/music/library2/v;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

.field public final synthetic b:LQ7/e;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/library2/LibraryTabbedContentFragment;LQ7/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library2/v;->a:Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library2/v;->b:LQ7/e;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 10

    .line 1
    sget v0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->W:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/library2/v;->a:Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->k:Landroidx/lifecycle/d0;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/common/banner/ActionBannerViewModel;->dismissBanner()V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/library2/v;->b:LQ7/e;

    .line 17
    .line 18
    iget-object v0, p0, LQ7/e;->g:Loi/a;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->banner:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 30
    .line 31
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->DISMISS:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 32
    .line 33
    const/4 v8, 0x0

    .line 34
    iget-object v9, p0, LQ7/e;->b:Ljava/lang/String;

    .line 35
    .line 36
    iget-object v4, p0, LQ7/e;->i:Ljava/lang/String;

    .line 37
    .line 38
    const/4 v5, 0x0

    .line 39
    const/4 v6, 0x0

    .line 40
    const/4 v7, 0x0

    .line 41
    invoke-static/range {v1 .. v9}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method
