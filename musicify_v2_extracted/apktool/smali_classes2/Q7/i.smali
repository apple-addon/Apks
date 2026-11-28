.class public final LQ7/i;
.super Lcom/apple/android/music/pushnotifications/BaseDBChangeListener;
.source "MusicApp"


# instance fields
.field public final a:Lcom/apple/android/music/common/activity/TopNavigationActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/TopNavigationActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/pushnotifications/BaseDBChangeListener;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LQ7/i;->a:Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 5
    .line 6
    return-void
.end method

.method public static a(Landroidx/fragment/app/G;Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/G;->c:Landroidx/fragment/app/Q;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Q;->f()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Landroidx/fragment/app/o;

    .line 22
    .line 23
    instance-of v1, v0, Lcom/apple/android/music/common/J0;

    .line 24
    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    move-object v1, v0

    .line 28
    check-cast v1, Lcom/apple/android/music/common/J0;

    .line 29
    .line 30
    invoke-interface {v1, p1}, Lcom/apple/android/music/common/J0;->z(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_0

    .line 35
    .line 36
    invoke-interface {v1}, Lcom/apple/android/music/common/J0;->P()V

    .line 37
    .line 38
    .line 39
    :cond_0
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-static {v0, p1}, LQ7/i;->a(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    return-void
.end method

.method public static b(Landroidx/fragment/app/G;Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/G;->c:Landroidx/fragment/app/Q;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Q;->f()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Landroidx/fragment/app/o;

    .line 22
    .line 23
    instance-of v1, v0, Lcom/apple/android/music/common/J0;

    .line 24
    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    move-object v1, v0

    .line 28
    check-cast v1, Lcom/apple/android/music/common/J0;

    .line 29
    .line 30
    invoke-interface {v1, p1}, Lcom/apple/android/music/common/J0;->h0(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    invoke-interface {v1}, Lcom/apple/android/music/common/J0;->P()V

    .line 37
    .line 38
    .line 39
    :cond_1
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Landroidx/fragment/app/o;->isAdded()Z

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Landroidx/fragment/app/o;->isAdded()Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_0

    .line 50
    .line 51
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-static {v0, p1}, LQ7/i;->b(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    return-void
.end method


# virtual methods
.method public final onItemRemoved(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, LQ7/i;->a:Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0, p1}, LQ7/i;->a(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final onItemUpdatedByBannerSetId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, LQ7/i;->a:Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0, p1}, LQ7/i;->b(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
