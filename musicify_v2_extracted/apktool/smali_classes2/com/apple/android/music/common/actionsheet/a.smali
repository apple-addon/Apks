.class public final Lcom/apple/android/music/common/actionsheet/a;
.super Lq8/W2;
.source "MusicApp"


# instance fields
.field public final b:Z


# direct methods
.method public constructor <init>(Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lq8/W2;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/common/actionsheet/a;->b:Z

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final C(Landroid/widget/ImageView;Lcom/apple/android/music/model/CollectionItemView;Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final K(Landroid/widget/ImageView;Lcom/apple/android/music/model/CollectionItemView;ZZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public final h(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    const/16 p0, 0x8

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Landroid/view/View;->setVisibility(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final s(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    instance-of p0, p2, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    check-cast p2, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 6
    .line 7
    invoke-virtual {p2}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->isEnabled()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const p2, 0x7f06043b

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, p2}, Landroid/content/res/Resources;->getColor(I)I

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method

.method public final y(Landroid/widget/ImageView;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Landroid/content/ContextWrapper;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Landroid/content/ContextWrapper;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    instance-of v0, v0, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->isPlayableContent()Z

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    if-eqz p2, :cond_1

    .line 24
    .line 25
    iget-boolean p0, p0, Lcom/apple/android/music/common/actionsheet/a;->b:Z

    .line 26
    .line 27
    if-eqz p0, :cond_1

    .line 28
    .line 29
    const/4 p0, 0x0

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/16 p0, 0x8

    .line 32
    .line 33
    :goto_0
    invoke-virtual {p1, p0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 34
    .line 35
    .line 36
    return-void
.end method
