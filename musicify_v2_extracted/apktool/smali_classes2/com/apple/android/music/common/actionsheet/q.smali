.class public final synthetic Lcom/apple/android/music/common/actionsheet/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/activity/BaseActivity;

.field public final synthetic b:Lcom/apple/android/music/model/BaseContentItem;

.field public final synthetic c:Lcom/apple/android/music/common/actionsheet/J;

.field public final synthetic d:Z


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/actionsheet/J;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/q;->a:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 5
    .line 6
    iput-object p3, p0, Lcom/apple/android/music/common/actionsheet/q;->b:Lcom/apple/android/music/model/BaseContentItem;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/q;->c:Lcom/apple/android/music/common/actionsheet/J;

    .line 9
    .line 10
    iput-boolean p4, p0, Lcom/apple/android/music/common/actionsheet/q;->d:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/q;->b:Lcom/apple/android/music/model/BaseContentItem;

    .line 2
    .line 3
    instance-of v0, p1, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move-object v0, p1

    .line 8
    check-cast v0, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    iget-object v1, p0, Lcom/apple/android/music/common/actionsheet/q;->a:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 13
    .line 14
    iget-object v2, p0, Lcom/apple/android/music/common/actionsheet/q;->c:Lcom/apple/android/music/common/actionsheet/J;

    .line 15
    .line 16
    iget-boolean p0, p0, Lcom/apple/android/music/common/actionsheet/q;->d:Z

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/model/BasePlaybackItem;->getPlaybackEndpointType()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const/4 v3, 0x2

    .line 25
    if-ne v0, v3, :cond_1

    .line 26
    .line 27
    invoke-static {v2, v1, p1, p0}, Lcom/apple/android/music/common/actionsheet/e;->C0(Lcom/apple/android/music/common/actionsheet/J;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;Z)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    const/4 v0, 0x0

    .line 32
    invoke-virtual {p1, v0}, Lcom/apple/android/music/model/BaseContentItem;->setInLibrary(Z)V

    .line 33
    .line 34
    .line 35
    if-eqz p0, :cond_2

    .line 36
    .line 37
    invoke-static {v1, p1}, Lcom/apple/android/music/metrics/b;->N(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_2
    invoke-static {v1, p1}, Lcom/apple/android/music/metrics/b;->H(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 42
    .line 43
    .line 44
    :goto_1
    invoke-static {p1, v2}, Lcom/apple/android/music/common/actionsheet/s;->d(Lcom/apple/android/music/model/BaseContentItem;Lcom/apple/android/music/common/actionsheet/J;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method
