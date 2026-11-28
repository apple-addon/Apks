.class public final synthetic Lcom/apple/android/music/common/actionsheet/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/activity/BaseActivity;

.field public final synthetic b:Lcom/apple/android/music/model/BaseContentItem;

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/o;->a:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/o;->b:Lcom/apple/android/music/model/BaseContentItem;

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/apple/android/music/common/actionsheet/o;->c:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/o;->b:Lcom/apple/android/music/model/BaseContentItem;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, v0}, Lcom/apple/android/music/model/BaseContentItem;->setDownloaded(Z)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/o;->a:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 8
    .line 9
    invoke-static {v0, p1}, Lcom/apple/android/music/metrics/b;->H(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 10
    .line 11
    .line 12
    iget-boolean p0, p0, Lcom/apple/android/music/common/actionsheet/o;->c:Z

    .line 13
    .line 14
    invoke-static {p1, p0}, LF9/o;->z(Lcom/apple/android/music/model/BaseContentItem;Z)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
