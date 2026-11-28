.class public Lcom/apple/android/music/common/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/common/R0;
.implements Lcom/apple/android/music/common/R0$a;
.implements Ll7/b;


# static fields
.field public static final synthetic Q:I


# instance fields
.field public H:Z

.field public L:Z

.field public M:Ljava/lang/String;

.field public a:LZ6/f;

.field public b:LJ9/a;

.field public c:I

.field public d:Lcom/apple/android/music/model/CollectionItemView;

.field public e:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public f:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public g:Ljava/util/ArrayList;

.field public h:Z

.field public j:Lcom/apple/android/music/model/BaseContentItem;

.field public k:Lcom/apple/android/music/storeapi/model/BagConfig;

.field public final l:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/apple/android/music/common/activity/BaseActivity;",
            ">;"
        }
    .end annotation
.end field

.field public x:LF9/a;

.field public y:I


# direct methods
.method public constructor <init>(Landroid/content/Context;LZ6/f;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/common/r;->h:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/apple/android/music/common/r;->L:Z

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/common/r;->M:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p2, p0, Lcom/apple/android/music/common/r;->a:LZ6/f;

    .line 13
    .line 14
    new-instance p2, Ljava/lang/ref/WeakReference;

    .line 15
    .line 16
    invoke-static {p1}, LD1/v;->j(Landroid/content/Context;)Lcom/apple/android/music/common/activity/BaseActivity;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-direct {p2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iput-object p2, p0, Lcom/apple/android/music/common/r;->l:Ljava/lang/ref/WeakReference;

    .line 24
    .line 25
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iput-object p1, p0, Lcom/apple/android/music/common/r;->k:Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 30
    .line 31
    if-nez p1, :cond_0

    .line 32
    .line 33
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    new-instance p2, LVi/N;

    .line 42
    .line 43
    const/4 v0, 0x1

    .line 44
    invoke-direct {p2, p0, v0}, LVi/N;-><init>(Ljava/lang/Object;I)V

    .line 45
    .line 46
    .line 47
    new-instance p0, Lcom/apple/android/music/common/q;

    .line 48
    .line 49
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, p2, p0}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->awaitBagConfigWithTimeout(Loi/l;Loi/p;)V

    .line 53
    .line 54
    .line 55
    :cond_0
    return-void
.end method

.method public static J(Lcom/apple/android/music/model/CollectionItemView;)LKh/n;
    .locals 3

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/common/r;->O(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 8
    .line 9
    .line 10
    new-instance v0, Landroid/content/Intent;

    .line 11
    .line 12
    const-string v1, "android.intent.action.SEND"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v1, "text/plain"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 20
    .line 21
    .line 22
    const-string v1, "android.intent.extra.TEXT"

    .line 23
    .line 24
    invoke-virtual {v0, v1, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 25
    .line 26
    .line 27
    const-string v1, "android.intent.extra.SUBJECT"

    .line 28
    .line 29
    const-string v2, ""

    .line 30
    .line 31
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 32
    .line 33
    .line 34
    const-string v1, "sms_body"

    .line 35
    .line 36
    invoke-virtual {v0, v1, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 37
    .line 38
    .line 39
    const-string v1, "label"

    .line 40
    .line 41
    invoke-static {v1, p0}, Landroid/content/ClipData;->newPlainText(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Landroid/content/ClipData;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-virtual {v0, p0}, Landroid/content/Intent;->setClipData(Landroid/content/ClipData;)V

    .line 46
    .line 47
    .line 48
    invoke-static {v0}, Lzh/i;->h(Ljava/lang/Object;)LKh/n;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0

    .line 53
    :cond_0
    const/4 p0, 0x0

    .line 54
    return-object p0
.end method

.method public static O(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getShortUrl()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    :cond_0
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_1
    if-eqz v0, :cond_3

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-nez p0, :cond_3

    .line 24
    .line 25
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p0}, Landroid/net/Uri;->getQueryParameterNames()Ljava/util/Set;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-interface {v1}, Ljava/util/Set;->isEmpty()Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_2

    .line 38
    .line 39
    const-string p0, "?ls"

    .line 40
    .line 41
    invoke-virtual {v0, p0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-nez v1, :cond_3

    .line 46
    .line 47
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    return-object p0

    .line 52
    :cond_2
    invoke-virtual {p0}, Landroid/net/Uri;->getQueryParameterNames()Ljava/util/Set;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    const-string v1, "ls"

    .line 57
    .line 58
    invoke-interface {p0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    if-eqz p0, :cond_3

    .line 63
    .line 64
    const-string p0, "&ls"

    .line 65
    .line 66
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    return-object p0

    .line 71
    :cond_3
    return-object v0
.end method

.method public static P(Lcom/apple/android/music/common/activity/BaseActivity;)V
    .locals 3

    .line 1
    instance-of v0, p0, Lcom/apple/android/music/common/MainActivity;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/common/MainActivity;

    .line 6
    .line 7
    const-string v0, "owner"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {p0}, Landroidx/lifecycle/g0;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    const-string v2, "factory"

    .line 25
    .line 26
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string v2, "defaultCreationExtras"

    .line 30
    .line 31
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    new-instance v2, Lu3/d;

    .line 35
    .line 36
    invoke-direct {v2, v0, v1, p0}, Lu3/d;-><init>(Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)V

    .line 37
    .line 38
    .line 39
    const-class p0, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 40
    .line 41
    invoke-static {p0}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-interface {p0}, Lvi/d;->h()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    if-eqz v0, :cond_0

    .line 50
    .line 51
    const-string v1, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 52
    .line 53
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v2, v0, p0}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    check-cast p0, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivityViewModel;->requestPlayerSheetCollapse()V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 68
    .line 69
    const-string v0, "Local and anonymous classes can not be ViewModels"

    .line 70
    .line 71
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    throw p0

    .line 75
    :cond_1
    return-void
.end method

.method public static R(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)Z
    .locals 4

    .line 1
    instance-of v0, p0, Lcom/apple/android/music/common/E;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/common/E;

    .line 6
    .line 7
    invoke-interface {p0}, Lcom/apple/android/music/common/E;->B()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const-string v0, "0"

    .line 14
    .line 15
    invoke-interface {p0}, Lcom/apple/android/music/common/E;->B()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    invoke-interface {p0}, Lcom/apple/android/music/common/E;->B()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    const/4 v1, 0x3

    .line 45
    if-eq v0, v1, :cond_1

    .line 46
    .line 47
    const/4 v1, 0x4

    .line 48
    if-eq v0, v1, :cond_1

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    invoke-interface {p0}, Lcom/apple/android/music/common/E;->G()J

    .line 52
    .line 53
    .line 54
    move-result-wide v0

    .line 55
    const-wide/16 v2, 0x0

    .line 56
    .line 57
    cmp-long v0, v0, v2

    .line 58
    .line 59
    if-eqz v0, :cond_2

    .line 60
    .line 61
    invoke-interface {p0}, Lcom/apple/android/music/common/E;->G()J

    .line 62
    .line 63
    .line 64
    move-result-wide v0

    .line 65
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 66
    .line 67
    .line 68
    move-result-wide p0

    .line 69
    cmp-long p0, v0, p0

    .line 70
    .line 71
    if-nez p0, :cond_2

    .line 72
    .line 73
    :goto_0
    const/4 p0, 0x1

    .line 74
    return p0

    .line 75
    :cond_2
    :goto_1
    const/4 p0, 0x0

    .line 76
    return p0
.end method

.method public static T(I)Z
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    if-eq p0, v0, :cond_1

    .line 3
    .line 4
    const/16 v0, 0xe

    .line 5
    .line 6
    if-eq p0, v0, :cond_1

    .line 7
    .line 8
    const/16 v0, 0x1b

    .line 9
    .line 10
    if-eq p0, v0, :cond_1

    .line 11
    .line 12
    const/16 v0, 0x1e

    .line 13
    .line 14
    if-eq p0, v0, :cond_1

    .line 15
    .line 16
    const/16 v0, 0x1f

    .line 17
    .line 18
    if-ne p0, v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    return p0

    .line 23
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 24
    return p0
.end method

.method public static V(Landroid/view/View;LM9/s$a;)V
    .locals 2

    .line 1
    iget-object p1, p1, LM9/s$a;->a:Landroid/os/Bundle;

    .line 2
    .line 3
    const-string v0, "intent_destination_id"

    .line 4
    .line 5
    const v1, 0x7f0a02f3

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-static {p0, v0, p1}, LM9/p;->o(Landroid/view/View;ILandroid/os/Bundle;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static h0(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    :goto_0
    invoke-static {p0}, Lcom/apple/android/music/common/r;->T(I)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-eqz p0, :cond_1

    .line 14
    .line 15
    invoke-static {}, LM9/p;->l()V

    .line 16
    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public static u0(Landroid/app/Activity;)V
    .locals 6

    .line 1
    if-eqz p0, :cond_2

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 14
    .line 15
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 16
    .line 17
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->IMPORT_IN_PROGRESS:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 18
    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 26
    .line 27
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 28
    .line 29
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->RESET_SYNC_IMPORT_IN_PROGRESS:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 30
    .line 31
    if-ne v0, v1, :cond_1

    .line 32
    .line 33
    :cond_0
    const v0, 0x7f14061f

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const v0, 0x7f1405f5

    .line 38
    .line 39
    .line 40
    :goto_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    new-instance v2, Ljava/util/ArrayList;

    .line 45
    .line 46
    const/4 v3, 0x1

    .line 47
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 48
    .line 49
    .line 50
    new-instance v3, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 51
    .line 52
    const v4, 0x7f1407a7

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    const/4 v5, 0x0

    .line 60
    invoke-direct {v3, v4, v5}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    check-cast p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 67
    .line 68
    const-string v3, ""

    .line 69
    .line 70
    invoke-virtual {v1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-virtual {p0, v3, v2, v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->n0(Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    :cond_2
    return-void
.end method


# virtual methods
.method public final B(Landroid/view/View;)[Landroid/util/Pair;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            ")[",
            "Landroid/util/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/common/r;->f:Ljava/util/Map;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    const-string v2, "sectionName"

    .line 11
    .line 12
    invoke-interface {v1, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    new-instance v1, Landroid/util/Pair;

    .line 19
    .line 20
    iget-object p0, p0, Lcom/apple/android/music/common/r;->f:Ljava/util/Map;

    .line 21
    .line 22
    invoke-interface {p0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-direct {v1, v2, p0}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    :cond_0
    if-eqz p1, :cond_1

    .line 33
    .line 34
    const p0, 0x7f0a0783

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, p0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    if-eqz v1, :cond_1

    .line 42
    .line 43
    new-instance v1, Landroid/util/Pair;

    .line 44
    .line 45
    const-string v2, "kind"

    .line 46
    .line 47
    invoke-virtual {p1, p0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-direct {v1, v2, p0}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 58
    .line 59
    .line 60
    move-result p0

    .line 61
    if-nez p0, :cond_3

    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    new-array p0, p0, [Landroid/util/Pair;

    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    const/4 v1, 0x0

    .line 74
    :goto_0
    if-ge v1, p1, :cond_2

    .line 75
    .line 76
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    check-cast v2, Landroid/util/Pair;

    .line 81
    .line 82
    aput-object v2, p0, v1

    .line 83
    .line 84
    add-int/lit8 v1, v1, 0x1

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_2
    return-object p0

    .line 88
    :cond_3
    const/4 p0, 0x0

    .line 89
    return-object p0
.end method

.method public final C(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v0, "intent_key_playlist_track_count"

    .line 6
    .line 7
    iget v1, p0, Lcom/apple/android/music/common/r;->c:I

    .line 8
    .line 9
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 10
    .line 11
    .line 12
    iget p0, p0, Lcom/apple/android/music/common/r;->y:I

    .line 13
    .line 14
    add-int/lit8 p0, p0, 0x1

    .line 15
    .line 16
    const-string v0, "intent_key_fragments_to_pop"

    .line 17
    .line 18
    invoke-virtual {p1, v0, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public D(ILandroid/view/View;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)LM9/s$a;
    .locals 6

    .line 1
    const/4 v4, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move v2, p1

    .line 4
    move-object v5, p2

    .line 5
    move-object v1, p3

    .line 6
    move-object v3, p4

    .line 7
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/common/r;->E(Lcom/apple/android/music/common/activity/BaseActivity;ILcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Landroid/view/View;)LM9/s$a;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public E(Lcom/apple/android/music/common/activity/BaseActivity;ILcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Landroid/view/View;)LM9/s$a;
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p5}, Lcom/apple/android/music/common/r;->G(Lcom/apple/android/music/common/activity/BaseActivity;ILcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Landroid/view/View;)LM9/s$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public F(ILandroid/view/View;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)LM9/s$a;
    .locals 6

    .line 1
    const/4 v4, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move v2, p1

    .line 4
    move-object v5, p2

    .line 5
    move-object v1, p3

    .line 6
    move-object v3, p4

    .line 7
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/common/r;->G(Lcom/apple/android/music/common/activity/BaseActivity;ILcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Landroid/view/View;)LM9/s$a;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public G(Lcom/apple/android/music/common/activity/BaseActivity;ILcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Landroid/view/View;)LM9/s$a;
    .locals 1

    .line 1
    if-nez p4, :cond_0

    .line 2
    .line 3
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p4

    .line 7
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/common/r;->a:LZ6/f;

    .line 8
    .line 9
    instance-of v0, p1, Lcom/apple/android/music/model/PageModule;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    check-cast p1, Lcom/apple/android/music/model/PageModule;

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/model/PageModule;->getPlayActivityFeatureName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 p1, 0x0

    .line 21
    :goto_0
    new-instance v0, Landroid/os/Bundle;

    .line 22
    .line 23
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 24
    .line 25
    .line 26
    if-eqz p5, :cond_2

    .line 27
    .line 28
    invoke-static {p5, v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->e(Landroid/view/View;Landroid/os/Bundle;)V

    .line 29
    .line 30
    .line 31
    :cond_2
    const-string p5, "intent_destination_id"

    .line 32
    .line 33
    invoke-virtual {v0, p5, p2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 34
    .line 35
    .line 36
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    const-string p5, "adamId"

    .line 41
    .line 42
    invoke-virtual {v0, p5, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    const-string p2, "url"

    .line 46
    .line 47
    invoke-virtual {v0, p2, p4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    const-string p2, "medialibrary_pid"

    .line 51
    .line 52
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 53
    .line 54
    .line 55
    move-result-wide p4

    .line 56
    invoke-virtual {v0, p2, p4, p5}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 57
    .line 58
    .line 59
    const-string p2, "intent_key_content_type"

    .line 60
    .line 61
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 62
    .line 63
    .line 64
    move-result p4

    .line 65
    invoke-virtual {v0, p2, p4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 66
    .line 67
    .line 68
    const-string p2, "titleOfPage"

    .line 69
    .line 70
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p4

    .line 74
    invoke-virtual {v0, p2, p4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    const-string p2, "intent_key_recommendation_id"

    .line 78
    .line 79
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getRecommendationId()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p4

    .line 83
    invoke-virtual {v0, p2, p4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    const-string p2, "KEY_RECOMMENDATION_ID"

    .line 87
    .line 88
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getRecommendationId()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p4

    .line 92
    invoke-virtual {v0, p2, p4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    const-string p2, "intent_key_library_downloaded_music"

    .line 96
    .line 97
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->S()Z

    .line 98
    .line 99
    .line 100
    move-result p4

    .line 101
    invoke-virtual {v0, p2, p4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 102
    .line 103
    .line 104
    const-string p2, "playActivityFeatureNameSuffix"

    .line 105
    .line 106
    invoke-virtual {v0, p2, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    const-string p1, "intent_key_ignore_downloadd_mode"

    .line 110
    .line 111
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->l0()Z

    .line 112
    .line 113
    .line 114
    move-result p2

    .line 115
    invoke-virtual {v0, p1, p2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 116
    .line 117
    .line 118
    instance-of p1, p3, Lcom/apple/android/music/model/ArtistCollectionItem;

    .line 119
    .line 120
    if-eqz p1, :cond_3

    .line 121
    .line 122
    check-cast p3, Lcom/apple/android/music/model/ArtistCollectionItem;

    .line 123
    .line 124
    iget-object p1, p3, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 125
    .line 126
    if-eqz p1, :cond_3

    .line 127
    .line 128
    const-string p2, "artwork_url"

    .line 129
    .line 130
    iget-object p1, p1, Lcom/apple/android/music/model/Artwork;->url:Ljava/lang/String;

    .line 131
    .line 132
    invoke-virtual {v0, p2, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    iget-object p1, p3, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 136
    .line 137
    invoke-virtual {p1}, Lcom/apple/android/music/model/Artwork;->getBgColor()I

    .line 138
    .line 139
    .line 140
    move-result p1

    .line 141
    const-string p2, "artwork_background_color"

    .line 142
    .line 143
    invoke-virtual {v0, p2, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 144
    .line 145
    .line 146
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 147
    .line 148
    if-eqz p1, :cond_4

    .line 149
    .line 150
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/r;->C(Landroid/os/Bundle;)V

    .line 151
    .line 152
    .line 153
    :cond_4
    iget-object p0, p0, Lcom/apple/android/music/common/r;->x:LF9/a;

    .line 154
    .line 155
    if-eqz p0, :cond_5

    .line 156
    .line 157
    const-string p1, "intent_key_filter_by_entity"

    .line 158
    .line 159
    invoke-virtual {v0, p1, p0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 160
    .line 161
    .line 162
    :cond_5
    new-instance p0, LM9/s$a;

    .line 163
    .line 164
    invoke-direct {p0, v0}, LM9/s$a;-><init>(Landroid/os/Bundle;)V

    .line 165
    .line 166
    .line 167
    return-object p0
.end method

.method public final H(ILandroid/view/View;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)LM9/s$a;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p2}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->d(Landroid/view/View;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-interface {p4}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/16 v1, 0x1a

    .line 17
    .line 18
    if-eq v0, v1, :cond_1

    .line 19
    .line 20
    const v0, 0x7f0a0058

    .line 21
    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_1
    :goto_0
    const v0, 0x7f0a0059

    .line 25
    .line 26
    .line 27
    :goto_1
    invoke-virtual {p0, v0, p2, p3, p4}, Lcom/apple/android/music/common/r;->D(ILandroid/view/View;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)LM9/s$a;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    iget-object v0, p2, LM9/s$a;->a:Landroid/os/Bundle;

    .line 32
    .line 33
    invoke-virtual {p0, p3, p4}, Lcom/apple/android/music/common/r;->m0(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    const-string v2, "launchMode"

    .line 38
    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    const/4 v1, 0x1

    .line 42
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 43
    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    const/4 v1, 0x0

    .line 47
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 48
    .line 49
    .line 50
    :goto_2
    const-string v1, "intent_key_item_adapter_position"

    .line 51
    .line 52
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 53
    .line 54
    .line 55
    const-string p1, "intent_key_add_item_to_playlist_in_mode"

    .line 56
    .line 57
    invoke-virtual {p0, p3, p4}, Lcom/apple/android/music/common/r;->m0(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 58
    .line 59
    .line 60
    move-result p3

    .line 61
    invoke-virtual {v0, p1, p3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 62
    .line 63
    .line 64
    const-string p1, "intent_key_library_downloaded_music"

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->S()Z

    .line 67
    .line 68
    .line 69
    move-result p3

    .line 70
    invoke-virtual {v0, p1, p3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 71
    .line 72
    .line 73
    iget-object p1, p0, Lcom/apple/android/music/common/r;->M:Ljava/lang/String;

    .line 74
    .line 75
    if-eqz p1, :cond_3

    .line 76
    .line 77
    const-string p3, "highlightItemId"

    .line 78
    .line 79
    invoke-virtual {v0, p3, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    :cond_3
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/r;->C(Landroid/os/Bundle;)V

    .line 83
    .line 84
    .line 85
    return-object p2
.end method

.method public final I()Lcom/apple/android/music/common/activity/BaseActivity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/r;->l:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 8
    .line 9
    return-object p0
.end method

.method public final K()Lcom/apple/android/music/common/activity/BaseActivity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/r;->l:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 8
    .line 9
    return-object p0
.end method

.method public L(ILcom/apple/android/music/model/CollectionItemView;)Ljava/util/ArrayList;
    .locals 7

    .line 1
    const/4 v3, 0x0

    .line 2
    const/4 v4, 0x0

    .line 3
    const/4 v5, 0x0

    .line 4
    const/4 v6, 0x0

    .line 5
    move-object v0, p0

    .line 6
    move v2, p1

    .line 7
    move-object v1, p2

    .line 8
    invoke-virtual/range {v0 .. v6}, Lcom/apple/android/music/common/r;->N(Lcom/apple/android/music/model/CollectionItemView;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public M(Lcom/apple/android/music/model/CollectionItemView;ILjava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;
    .locals 7

    .line 1
    const/4 v4, 0x0

    .line 2
    const/4 v5, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move v2, p2

    .line 6
    move-object v3, p3

    .line 7
    move-object v6, p4

    .line 8
    invoke-virtual/range {v0 .. v6}, Lcom/apple/android/music/common/r;->N(Lcom/apple/android/music/model/CollectionItemView;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final N(Lcom/apple/android/music/model/CollectionItemView;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;
    .locals 1

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static/range {p1 .. p6}, Lcom/apple/android/music/metrics/b;->a(Lcom/apple/android/music/model/CollectionItemView;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/common/r;->e:Ljava/util/Map;

    .line 14
    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    :cond_0
    return-object v0
.end method

.method public Q()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public S()Z
    .locals 0

    .line 1
    instance-of p0, p0, Lcom/apple/android/music/library2/LibraryDownloadsEpoxyController$a;

    .line 2
    .line 3
    return p0
.end method

.method public final U(Landroidx/fragment/app/t;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;IZLcom/apple/android/music/common/actionsheet/J;)V
    .locals 9

    .line 1
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    cmp-long v0, v0, v2

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x1

    .line 11
    const/4 v3, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 15
    .line 16
    .line 17
    move-result-wide v4

    .line 18
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    invoke-static {v0, v4, v2, v3}, LF9/o;->k(Ljava/lang/String;IZLcom/apple/android/music/model/BaseContentItem;)LM6/d;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    invoke-static {v0, v4, v1, v3}, LF9/o;->k(Ljava/lang/String;IZLcom/apple/android/music/model/BaseContentItem;)LM6/d;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    :goto_0
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    if-eqz v4, :cond_7

    .line 48
    .line 49
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    check-cast v4, Lcom/apple/android/medialibrary/library/a;

    .line 54
    .line 55
    invoke-virtual {v4}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    if-eqz v4, :cond_7

    .line 60
    .line 61
    if-eqz v0, :cond_7

    .line 62
    .line 63
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 68
    .line 69
    .line 70
    move-result v5

    .line 71
    if-eq v5, v2, :cond_5

    .line 72
    .line 73
    const/4 v2, 0x2

    .line 74
    if-eq v5, v2, :cond_5

    .line 75
    .line 76
    const/4 v2, 0x3

    .line 77
    if-eq v5, v2, :cond_4

    .line 78
    .line 79
    const/4 v2, 0x4

    .line 80
    if-eq v5, v2, :cond_3

    .line 81
    .line 82
    const/4 v2, 0x5

    .line 83
    if-eq v5, v2, :cond_4

    .line 84
    .line 85
    const/16 v2, 0x1b

    .line 86
    .line 87
    if-eq v5, v2, :cond_2

    .line 88
    .line 89
    const/16 v2, 0x1e

    .line 90
    .line 91
    if-eq v5, v2, :cond_1

    .line 92
    .line 93
    move-object v2, v3

    .line 94
    goto :goto_1

    .line 95
    :cond_1
    new-instance v2, LN6/f$a;

    .line 96
    .line 97
    invoke-direct {v2}, LN6/f$a;-><init>()V

    .line 98
    .line 99
    .line 100
    sget-object v5, LN6/g$c;->MediaTypeMovie:LN6/g$c;

    .line 101
    .line 102
    invoke-virtual {v2, v5}, LN6/f$a;->c(LN6/g$c;)V

    .line 103
    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_2
    new-instance v2, LN6/f$a;

    .line 107
    .line 108
    invoke-direct {v2}, LN6/f$a;-><init>()V

    .line 109
    .line 110
    .line 111
    sget-object v5, LN6/g$c;->MediaTypeTVShow:LN6/g$c;

    .line 112
    .line 113
    invoke-virtual {v2, v5}, LN6/f$a;->c(LN6/g$c;)V

    .line 114
    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_3
    new-instance v2, LN6/i$a;

    .line 118
    .line 119
    invoke-direct {v2}, LN6/i$a;-><init>()V

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_4
    new-instance v2, LN6/a$b;

    .line 124
    .line 125
    invoke-direct {v2}, LN6/a$b;-><init>()V

    .line 126
    .line 127
    .line 128
    sget-object v5, LN6/a$a;->COMPILATION:LN6/a$a;

    .line 129
    .line 130
    invoke-virtual {v2, v5}, LN6/a$b;->b(LN6/a$a;)V

    .line 131
    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_5
    new-instance v2, LN6/f$a;

    .line 135
    .line 136
    invoke-direct {v2}, LN6/f$a;-><init>()V

    .line 137
    .line 138
    .line 139
    :goto_1
    if-eqz v2, :cond_6

    .line 140
    .line 141
    iput-boolean v1, v2, LN6/h$a;->f:Z

    .line 142
    .line 143
    invoke-virtual {v2}, LN6/h$a;->a()LN6/g;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    :cond_6
    check-cast v4, Lcom/apple/android/medialibrary/library/a;

    .line 148
    .line 149
    invoke-virtual {v4, v0, v3}, Lcom/apple/android/medialibrary/library/a;->C(LM6/d;LN6/g;)Lzh/m;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    invoke-virtual {v0, v1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    new-instance v1, Lcom/apple/android/music/common/h;

    .line 162
    .line 163
    move-object v2, p0

    .line 164
    move-object v4, p1

    .line 165
    move-object v3, p2

    .line 166
    move-object v5, p3

    .line 167
    move v6, p4

    .line 168
    move v7, p5

    .line 169
    move-object v8, p6

    .line 170
    invoke-direct/range {v1 .. v8}, Lcom/apple/android/music/common/h;-><init>(Lcom/apple/android/music/common/r;Lcom/apple/android/music/model/CollectionItemView;Landroidx/fragment/app/t;Lcom/apple/android/music/model/CollectionItemView;IZLcom/apple/android/music/common/actionsheet/J;)V

    .line 171
    .line 172
    .line 173
    new-instance v2, Lcom/apple/android/music/common/k;

    .line 174
    .line 175
    move-object v5, p0

    .line 176
    move-object v6, p2

    .line 177
    move-object v7, p3

    .line 178
    move v3, p4

    .line 179
    move v8, p5

    .line 180
    invoke-direct/range {v2 .. v8}, Lcom/apple/android/music/common/k;-><init>(ILandroidx/fragment/app/t;Lcom/apple/android/music/common/r;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v0, v1, v2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 184
    .line 185
    .line 186
    return-void

    .line 187
    :cond_7
    invoke-virtual/range {p0 .. p5}, Lcom/apple/android/music/common/r;->q0(Landroidx/fragment/app/t;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;IZ)V

    .line 188
    .line 189
    .line 190
    return-void
.end method

.method public final W(Lcom/apple/android/music/model/CollectionItemView;IZLjava/lang/String;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Landroid/view/View;Ljava/lang/String;)V
    .locals 15

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    move/from16 v0, p2

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    move-object/from16 v6, p6

    .line 8
    .line 9
    move-object/from16 v3, p7

    .line 10
    .line 11
    const/4 v4, 0x1

    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 13
    .line 14
    .line 15
    move-result-object v5

    .line 16
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->isFolder()Z

    .line 17
    .line 18
    .line 19
    move-result v7

    .line 20
    const-string v8, "intent_key_is_editing_collaboration_playlist"

    .line 21
    .line 22
    const-string v9, "launchMode"

    .line 23
    .line 24
    if-eqz v7, :cond_2

    .line 25
    .line 26
    const v7, 0x7f0a06c8

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v7, v6, v5, v1}, Lcom/apple/android/music/common/r;->D(ILandroid/view/View;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)LM9/s$a;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    iget-object v7, v5, LM9/s$a;->a:Landroid/os/Bundle;

    .line 34
    .line 35
    const-string v10, "intent_key_library_detail_title"

    .line 36
    .line 37
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v11

    .line 41
    invoke-virtual {v7, v10, v11}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v7, v9, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 45
    .line 46
    .line 47
    iget-object v9, p0, Lcom/apple/android/music/common/r;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 48
    .line 49
    if-eqz v9, :cond_0

    .line 50
    .line 51
    const-string v10, "intent_key_add_item_to_playlist"

    .line 52
    .line 53
    invoke-virtual {v7, v10, v9}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 54
    .line 55
    .line 56
    :cond_0
    iget v9, p0, Lcom/apple/android/music/common/r;->y:I

    .line 57
    .line 58
    if-eqz v9, :cond_1

    .line 59
    .line 60
    add-int/lit8 v10, v9, 0x1

    .line 61
    .line 62
    iput v10, p0, Lcom/apple/android/music/common/r;->y:I

    .line 63
    .line 64
    const-string v10, "intent_key_fragments_to_pop"

    .line 65
    .line 66
    invoke-virtual {v7, v10, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    :cond_1
    iget-boolean v9, p0, Lcom/apple/android/music/common/r;->L:Z

    .line 70
    .line 71
    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 72
    .line 73
    .line 74
    sget-object v8, Lcom/apple/android/music/library/model/LibrarySections;->PLAYLISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 75
    .line 76
    invoke-virtual {v8}, Lcom/apple/android/music/library/model/LibrarySections;->getPosition()I

    .line 77
    .line 78
    .line 79
    move-result v8

    .line 80
    const-string v9, "intent_key_library_detail_pagetype_position"

    .line 81
    .line 82
    invoke-virtual {v7, v9, v8}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 83
    .line 84
    .line 85
    const-string v8, "intent_key_is_playlist_folder"

    .line 86
    .line 87
    invoke-virtual {v7, v8, v4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 88
    .line 89
    .line 90
    move-object v7, v5

    .line 91
    goto :goto_1

    .line 92
    :cond_2
    const v7, 0x7f0a0085

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0, v7, v6, v5, v1}, Lcom/apple/android/music/common/r;->D(ILandroid/view/View;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)LM9/s$a;

    .line 96
    .line 97
    .line 98
    move-result-object v7

    .line 99
    instance-of v10, v1, Lcom/apple/android/music/model/Playlist;

    .line 100
    .line 101
    if-eqz v10, :cond_3

    .line 102
    .line 103
    move-object v10, v1

    .line 104
    check-cast v10, Lcom/apple/android/music/model/Playlist;

    .line 105
    .line 106
    iget-object v11, v7, LM9/s$a;->a:Landroid/os/Bundle;

    .line 107
    .line 108
    const-string v12, "cloudUId"

    .line 109
    .line 110
    invoke-virtual {v10}, Lcom/apple/android/music/model/Playlist;->getCloudLibraryUniversalId()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v13

    .line 114
    invoke-virtual {v11, v12, v13}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v10}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isFavoritesPlaylist()Z

    .line 118
    .line 119
    .line 120
    move-result v11

    .line 121
    iget-object v12, v7, LM9/s$a;->a:Landroid/os/Bundle;

    .line 122
    .line 123
    const-string v13, "intent_key_favorite_songs_playlist"

    .line 124
    .line 125
    invoke-virtual {v12, v13, v11}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 126
    .line 127
    .line 128
    const-string v11, "query_collaboration_data"

    .line 129
    .line 130
    invoke-virtual {v10}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getIsCollaborativeInCatalog()Z

    .line 131
    .line 132
    .line 133
    move-result v13

    .line 134
    invoke-virtual {v12, v11, v13}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 135
    .line 136
    .line 137
    const-string v11, "intent_key_is_playlist_public"

    .line 138
    .line 139
    invoke-virtual {v10}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isPublic()Z

    .line 140
    .line 141
    .line 142
    move-result v10

    .line 143
    invoke-virtual {v12, v11, v10}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 144
    .line 145
    .line 146
    iget-boolean v10, p0, Lcom/apple/android/music/common/r;->L:Z

    .line 147
    .line 148
    invoke-virtual {v12, v8, v10}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 149
    .line 150
    .line 151
    :cond_3
    iget-object v8, v7, LM9/s$a;->a:Landroid/os/Bundle;

    .line 152
    .line 153
    invoke-virtual {p0, v5, v1}, Lcom/apple/android/music/common/r;->m0(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 154
    .line 155
    .line 156
    move-result v5

    .line 157
    if-eqz v5, :cond_4

    .line 158
    .line 159
    invoke-virtual {v8, v9, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 160
    .line 161
    .line 162
    goto :goto_0

    .line 163
    :cond_4
    const/4 v4, 0x0

    .line 164
    invoke-virtual {v8, v9, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 165
    .line 166
    .line 167
    :goto_0
    move-object v4, v1

    .line 168
    check-cast v4, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 169
    .line 170
    invoke-virtual {v4}, Lcom/apple/android/music/model/PlaylistCollectionItem;->hasTrackBadges()Z

    .line 171
    .line 172
    .line 173
    move-result v4

    .line 174
    const-string v5, "hasTrackBadges"

    .line 175
    .line 176
    invoke-virtual {v8, v5, v4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 177
    .line 178
    .line 179
    :goto_1
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getParentPersistentId()J

    .line 180
    .line 181
    .line 182
    move-result-wide v4

    .line 183
    iget-object v8, v7, LM9/s$a;->a:Landroid/os/Bundle;

    .line 184
    .line 185
    const-string v9, "intent_key_new_playlist_parent_pid"

    .line 186
    .line 187
    invoke-virtual {v8, v9, v4, v5}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {p0, v8}, Lcom/apple/android/music/common/r;->C(Landroid/os/Bundle;)V

    .line 191
    .line 192
    .line 193
    iget-object v4, p0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 194
    .line 195
    if-eqz v4, :cond_5

    .line 196
    .line 197
    invoke-static {v6, v7}, Lcom/apple/android/music/common/r;->V(Landroid/view/View;LM9/s$a;)V

    .line 198
    .line 199
    .line 200
    return-void

    .line 201
    :cond_5
    iget-object v4, p0, Lcom/apple/android/music/common/r;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 202
    .line 203
    if-eqz v4, :cond_6

    .line 204
    .line 205
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->isFolder()Z

    .line 206
    .line 207
    .line 208
    move-result v4

    .line 209
    if-eqz v4, :cond_6

    .line 210
    .line 211
    invoke-static {v6, v7}, Lcom/apple/android/music/common/r;->V(Landroid/view/View;LM9/s$a;)V

    .line 212
    .line 213
    .line 214
    return-void

    .line 215
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->p0()Z

    .line 216
    .line 217
    .line 218
    move-result v4

    .line 219
    if-nez v4, :cond_9

    .line 220
    .line 221
    if-eqz p3, :cond_8

    .line 222
    .line 223
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 224
    .line 225
    .line 226
    move-result-object v8

    .line 227
    invoke-virtual {p0, v1, v0, v2, v3}, Lcom/apple/android/music/common/r;->M(Lcom/apple/android/music/model/CollectionItemView;ILjava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 228
    .line 229
    .line 230
    move-result-object v13

    .line 231
    sget-object p0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 232
    .line 233
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getRoomUrl()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object p0

    .line 237
    if-nez p0, :cond_7

    .line 238
    .line 239
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object p0

    .line 243
    :cond_7
    move-object v12, p0

    .line 244
    new-instance v14, Ljava/util/HashMap;

    .line 245
    .line 246
    invoke-direct {v14}, Ljava/util/HashMap;-><init>()V

    .line 247
    .line 248
    .line 249
    const-string p0, "navigateTo"

    .line 250
    .line 251
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    invoke-virtual {v14, p0, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    sget-object v9, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->playlist:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 259
    .line 260
    sget-object v10, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 261
    .line 262
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v11

    .line 266
    invoke-static/range {v8 .. v14}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 267
    .line 268
    .line 269
    goto :goto_2

    .line 270
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 271
    .line 272
    .line 273
    move-result-object v4

    .line 274
    invoke-virtual {p0, v1, v0, v2, v3}, Lcom/apple/android/music/common/r;->M(Lcom/apple/android/music/model/CollectionItemView;ILjava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 275
    .line 276
    .line 277
    move-result-object v2

    .line 278
    iget-object v5, p0, Lcom/apple/android/music/common/r;->f:Ljava/util/Map;

    .line 279
    .line 280
    sget-object p0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 281
    .line 282
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v3

    .line 286
    move-object v0, v4

    .line 287
    move-object/from16 v4, p5

    .line 288
    .line 289
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/metrics/b;->D(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/lang/String;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Ljava/util/Map;)V

    .line 290
    .line 291
    .line 292
    :cond_9
    :goto_2
    invoke-static {v6, v7}, Lcom/apple/android/music/common/r;->V(Landroid/view/View;LM9/s$a;)V

    .line 293
    .line 294
    .line 295
    return-void
.end method

.method public final X(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0, p1}, Lcom/apple/android/music/metrics/b;->P(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object p0, p0, Lcom/apple/android/music/common/r;->x:LF9/a;

    .line 18
    .line 19
    invoke-static {p0, v0, p1}, Lcom/apple/android/music/player/L0;->b(LF9/a;Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final Y(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Z)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    goto/16 :goto_2

    .line 5
    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    invoke-virtual {p1, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-nez p1, :cond_1

    .line 12
    .line 13
    goto/16 :goto_2

    .line 14
    .line 15
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    if-eqz v2, :cond_8

    .line 20
    .line 21
    instance-of v2, p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 22
    .line 23
    if-eqz v2, :cond_8

    .line 24
    .line 25
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isDownloaded()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_3

    .line 30
    .line 31
    sget-object v2, Lcom/apple/android/music/settings/services/MediaTransferService;->f:Lcom/apple/android/music/settings/services/MediaTransferService$b;

    .line 32
    .line 33
    sget-object v3, Lcom/apple/android/music/settings/services/MediaTransferService$b;->ONGOING:Lcom/apple/android/music/settings/services/MediaTransferService$b;

    .line 34
    .line 35
    if-ne v2, v3, :cond_3

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    new-instance p2, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 42
    .line 43
    invoke-direct {p2}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 47
    .line 48
    .line 49
    move-result-object p3

    .line 50
    invoke-virtual {p3}, Lk/d;->getResources()Landroid/content/res/Resources;

    .line 51
    .line 52
    .line 53
    move-result-object p3

    .line 54
    const v0, 0x7f140702

    .line 55
    .line 56
    .line 57
    invoke-virtual {p3, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p3

    .line 61
    iput-object p3, p2, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 62
    .line 63
    sget-object p3, Lcom/apple/android/music/settings/services/MediaTransferService;->e:Lcom/apple/android/music/download/g;

    .line 64
    .line 65
    sget-object v0, Lcom/apple/android/music/download/g;->SDCARD:Lcom/apple/android/music/download/g;

    .line 66
    .line 67
    if-ne p3, v0, :cond_2

    .line 68
    .line 69
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-virtual {p0}, Lk/d;->getResources()Landroid/content/res/Resources;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    const p3, 0x7f140700

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    goto :goto_0

    .line 85
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-virtual {p0}, Lk/d;->getResources()Landroid/content/res/Resources;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    const p3, 0x7f1406fe

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    :goto_0
    iput-object p0, p2, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 101
    .line 102
    invoke-virtual {p1, p2}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 103
    .line 104
    .line 105
    return-void

    .line 106
    :cond_3
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isDownloaded()Z

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    if-eqz v2, :cond_8

    .line 111
    .line 112
    instance-of v2, p1, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 113
    .line 114
    if-eqz v2, :cond_4

    .line 115
    .line 116
    move-object v2, p1

    .line 117
    check-cast v2, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_4
    move-object v2, v1

    .line 121
    :goto_1
    const/4 v3, 0x1

    .line 122
    if-eqz v2, :cond_5

    .line 123
    .line 124
    invoke-virtual {v2}, Lcom/apple/android/music/model/BasePlaybackItem;->getPlaybackEndpointType()I

    .line 125
    .line 126
    .line 127
    move-result v2

    .line 128
    const/4 v4, 0x2

    .line 129
    if-ne v2, v4, :cond_5

    .line 130
    .line 131
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    check-cast p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 136
    .line 137
    invoke-static {v1, p0, p1, v3}, Lcom/apple/android/music/common/actionsheet/e;->C0(Lcom/apple/android/music/common/actionsheet/J;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;Z)V

    .line 138
    .line 139
    .line 140
    return-void

    .line 141
    :cond_5
    if-eqz p3, :cond_7

    .line 142
    .line 143
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    check-cast p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 148
    .line 149
    new-instance p2, Ljava/util/ArrayList;

    .line 150
    .line 151
    const/4 p3, 0x3

    .line 152
    invoke-direct {p2, p3}, Ljava/util/ArrayList;-><init>(I)V

    .line 153
    .line 154
    .line 155
    const p3, 0x7f140b71

    .line 156
    .line 157
    .line 158
    const v2, 0x7f140b74

    .line 159
    .line 160
    .line 161
    const v4, 0x7f140b72

    .line 162
    .line 163
    .line 164
    const v5, 0x7f140b73

    .line 165
    .line 166
    .line 167
    invoke-static {p3, v2, v4, v5}, Lcom/apple/android/music/common/actionsheet/s;->a(IIII)I

    .line 168
    .line 169
    .line 170
    move-result p3

    .line 171
    invoke-virtual {p0, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object p3

    .line 175
    sget-object v2, Lcom/apple/android/music/commerce/fragments/b$e;->VERTICAL:Lcom/apple/android/music/commerce/fragments/b$e;

    .line 176
    .line 177
    new-instance v4, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 178
    .line 179
    const v5, 0x7f140b6f

    .line 180
    .line 181
    .line 182
    invoke-virtual {p0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v5

    .line 186
    new-instance v6, Lcom/apple/android/music/common/actionsheet/b;

    .line 187
    .line 188
    invoke-direct {v6, p0, v0, p1}, Lcom/apple/android/music/common/actionsheet/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    invoke-direct {v4, v5, v6}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {p2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    new-instance v4, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 198
    .line 199
    const v5, 0x7f140433

    .line 200
    .line 201
    .line 202
    invoke-virtual {p0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v5

    .line 206
    new-instance v6, Lcom/apple/android/music/common/actionsheet/c;

    .line 207
    .line 208
    invoke-direct {v6, p0, v0, p1}, Lcom/apple/android/music/common/actionsheet/c;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 209
    .line 210
    .line 211
    invoke-direct {v4, v5, v6}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 212
    .line 213
    .line 214
    const p1, 0x7f060435

    .line 215
    .line 216
    .line 217
    invoke-virtual {p0, p1}, Landroid/content/Context;->getColor(I)I

    .line 218
    .line 219
    .line 220
    move-result p1

    .line 221
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 222
    .line 223
    .line 224
    move-result-object p1

    .line 225
    iput-object p1, v4, Lcom/apple/android/music/commerce/fragments/b$d;->c:Ljava/lang/Integer;

    .line 226
    .line 227
    invoke-virtual {p2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    new-instance p1, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 231
    .line 232
    const v0, 0x7f140295

    .line 233
    .line 234
    .line 235
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    invoke-direct {p1, v0, v1}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 240
    .line 241
    .line 242
    invoke-static {p2, p1}, LI6/P;->d(Ljava/util/ArrayList;Lcom/apple/android/music/commerce/fragments/b$d;)Lcom/apple/android/music/commerce/fragments/b$c;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    iput-object p3, p1, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 247
    .line 248
    iput-object p2, p1, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 249
    .line 250
    iput-boolean v3, p1, Lcom/apple/android/music/commerce/fragments/b$c;->d:Z

    .line 251
    .line 252
    if-eqz v2, :cond_6

    .line 253
    .line 254
    iput-object v2, p1, Lcom/apple/android/music/commerce/fragments/b$c;->f:Lcom/apple/android/music/commerce/fragments/b$e;

    .line 255
    .line 256
    :cond_6
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 257
    .line 258
    .line 259
    return-void

    .line 260
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 261
    .line 262
    .line 263
    move-result-object p3

    .line 264
    invoke-static {p3, p1}, Lcom/apple/android/music/metrics/b;->N(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 265
    .line 266
    .line 267
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 268
    .line 269
    .line 270
    move-result-object p0

    .line 271
    check-cast p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 272
    .line 273
    invoke-static {p0, p1, p2}, LF9/o;->y(Landroid/content/Context;Lcom/apple/android/music/model/BaseContentItem;Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    :cond_8
    :goto_2
    return-void
.end method

.method public final Z(LM9/s$a;Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p3, p1}, Lcom/apple/android/music/common/r;->V(Landroid/view/View;LM9/s$a;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-virtual {p0, v0, p2}, Lcom/apple/android/music/common/r;->L(ILcom/apple/android/music/model/CollectionItemView;)Ljava/util/ArrayList;

    .line 15
    .line 16
    .line 17
    move-result-object v6

    .line 18
    sget-object p0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 19
    .line 20
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getRoomUrl()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    if-nez p0, :cond_1

    .line 25
    .line 26
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    :cond_1
    move-object v5, p0

    .line 31
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 32
    .line 33
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 34
    .line 35
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    sget-object p0, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionDetail;->SEE_ALL:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionDetail;

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionDetail;->getActionDetail()Ljava/util/HashMap;

    .line 42
    .line 43
    .line 44
    move-result-object v7

    .line 45
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 46
    .line 47
    .line 48
    invoke-static {p3, p1}, Lcom/apple/android/music/common/r;->V(Landroid/view/View;LM9/s$a;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final a0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v6, p2

    .line 6
    .line 7
    move/from16 v2, p3

    .line 8
    .line 9
    move-object/from16 v3, p4

    .line 10
    .line 11
    const/4 v4, 0x1

    .line 12
    instance-of v5, v1, Lcom/apple/android/music/model/ItemWrapper;

    .line 13
    .line 14
    if-eqz v5, :cond_0

    .line 15
    .line 16
    check-cast v1, Lcom/apple/android/music/model/ItemWrapper;

    .line 17
    .line 18
    invoke-interface {v1}, Lcom/apple/android/music/model/ItemWrapper;->getSourceItem()Lcom/apple/android/music/model/CollectionItemView;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    :cond_0
    move-object v8, v1

    .line 23
    const/4 v1, 0x0

    .line 24
    if-eqz v3, :cond_1

    .line 25
    .line 26
    iget-object v3, v3, Lcom/apple/android/music/common/actionsheet/J;->g:Ljava/lang/String;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    move-object v3, v1

    .line 30
    :goto_0
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    invoke-static {v5}, Lcom/apple/android/music/common/r;->P(Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 35
    .line 36
    .line 37
    if-eqz v8, :cond_50

    .line 38
    .line 39
    if-eqz v6, :cond_2

    .line 40
    .line 41
    const v5, 0x7f0a0788

    .line 42
    .line 43
    .line 44
    invoke-virtual {v6, v5}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v7

    .line 48
    instance-of v7, v7, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 49
    .line 50
    if-eqz v7, :cond_2

    .line 51
    .line 52
    invoke-virtual {v6, v5}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    check-cast v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 57
    .line 58
    move-object v11, v5

    .line 59
    goto :goto_1

    .line 60
    :cond_2
    move-object v11, v1

    .line 61
    :goto_1
    if-eqz v11, :cond_3

    .line 62
    .line 63
    invoke-virtual {v11}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->getTargetName()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    goto :goto_2

    .line 68
    :cond_3
    move-object v5, v1

    .line 69
    :goto_2
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 70
    .line 71
    .line 72
    move-result v7

    .line 73
    const/16 v9, 0x1a

    .line 74
    .line 75
    if-eq v7, v9, :cond_4b

    .line 76
    .line 77
    const/16 v9, 0x1b

    .line 78
    .line 79
    if-eq v7, v9, :cond_46

    .line 80
    .line 81
    const/16 v10, 0x1e

    .line 82
    .line 83
    if-eq v7, v10, :cond_46

    .line 84
    .line 85
    const/16 v10, 0x1f

    .line 86
    .line 87
    if-eq v7, v10, :cond_15

    .line 88
    .line 89
    const/16 v10, 0x21

    .line 90
    .line 91
    if-eq v7, v10, :cond_40

    .line 92
    .line 93
    const/16 v10, 0x28

    .line 94
    .line 95
    const-string v12, "navigateTo"

    .line 96
    .line 97
    if-eq v7, v10, :cond_3c

    .line 98
    .line 99
    const/16 v10, 0x2a

    .line 100
    .line 101
    if-eq v7, v10, :cond_15

    .line 102
    .line 103
    const/16 v10, 0x2d

    .line 104
    .line 105
    if-eq v7, v10, :cond_18

    .line 106
    .line 107
    const/16 v10, 0x34

    .line 108
    .line 109
    const-string v15, "titleOfPage"

    .line 110
    .line 111
    const v14, 0x7f0a02f3

    .line 112
    .line 113
    .line 114
    const-string v9, "intent_destination_id"

    .line 115
    .line 116
    if-eq v7, v10, :cond_38

    .line 117
    .line 118
    const/16 v10, 0x39

    .line 119
    .line 120
    if-eq v7, v10, :cond_39

    .line 121
    .line 122
    const/16 v10, 0x24

    .line 123
    .line 124
    if-eq v7, v10, :cond_15

    .line 125
    .line 126
    const/16 v10, 0x25

    .line 127
    .line 128
    if-eq v7, v10, :cond_38

    .line 129
    .line 130
    const-string v10, "kind"

    .line 131
    .line 132
    const v13, 0x7f0a0782

    .line 133
    .line 134
    .line 135
    packed-switch v7, :pswitch_data_0

    .line 136
    .line 137
    .line 138
    packed-switch v7, :pswitch_data_1

    .line 139
    .line 140
    .line 141
    goto/16 :goto_25

    .line 142
    .line 143
    :pswitch_0
    instance-of v7, v8, Lcom/apple/android/music/model/Link;

    .line 144
    .line 145
    if-eqz v7, :cond_50

    .line 146
    .line 147
    move-object v7, v8

    .line 148
    check-cast v7, Lcom/apple/android/music/model/Link;

    .line 149
    .line 150
    invoke-virtual {v7}, Lcom/apple/android/music/model/Link;->getFeature()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v7

    .line 154
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v10

    .line 158
    invoke-static {v10}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 159
    .line 160
    .line 161
    move-result-object v10

    .line 162
    invoke-virtual {v10}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v12

    .line 166
    invoke-virtual {v10}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v13

    .line 170
    if-eqz v7, :cond_4

    .line 171
    .line 172
    invoke-virtual {v7}, Ljava/lang/String;->isEmpty()Z

    .line 173
    .line 174
    .line 175
    move-result v15

    .line 176
    if-nez v15, :cond_4

    .line 177
    .line 178
    const-string v15, "replay"

    .line 179
    .line 180
    invoke-virtual {v7, v15}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 181
    .line 182
    .line 183
    move-result v7

    .line 184
    if-eqz v7, :cond_4

    .line 185
    .line 186
    move v7, v4

    .line 187
    goto :goto_3

    .line 188
    :cond_4
    const/4 v7, 0x0

    .line 189
    :goto_3
    if-eqz v12, :cond_5

    .line 190
    .line 191
    const-string v15, "replay.music.apple.com"

    .line 192
    .line 193
    invoke-virtual {v12, v15}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 194
    .line 195
    .line 196
    move-result v12

    .line 197
    if-eqz v12, :cond_5

    .line 198
    .line 199
    move v12, v4

    .line 200
    goto :goto_4

    .line 201
    :cond_5
    const/4 v12, 0x0

    .line 202
    :goto_4
    if-eqz v13, :cond_6

    .line 203
    .line 204
    const-string v15, "concerts"

    .line 205
    .line 206
    invoke-virtual {v13, v15}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 207
    .line 208
    .line 209
    move-result v13

    .line 210
    if-eqz v13, :cond_6

    .line 211
    .line 212
    goto :goto_5

    .line 213
    :cond_6
    const/4 v4, 0x0

    .line 214
    :goto_5
    if-eqz v4, :cond_7

    .line 215
    .line 216
    sget-object v11, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->category:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 217
    .line 218
    const-string v5, "categoryBrick"

    .line 219
    .line 220
    :cond_7
    invoke-static {}, Lj8/w;->c()Z

    .line 221
    .line 222
    .line 223
    iget-object v13, v0, Lcom/apple/android/music/common/r;->k:Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 224
    .line 225
    if-eqz v13, :cond_8

    .line 226
    .line 227
    invoke-virtual {v13}, Lcom/apple/android/music/storeapi/model/BagConfig;->isReplayInAppWebViewEnabled()Z

    .line 228
    .line 229
    .line 230
    move-result v13

    .line 231
    if-eqz v13, :cond_8

    .line 232
    .line 233
    if-nez v7, :cond_9

    .line 234
    .line 235
    if-eqz v12, :cond_8

    .line 236
    .line 237
    goto :goto_6

    .line 238
    :cond_8
    move-object v9, v11

    .line 239
    goto :goto_9

    .line 240
    :cond_9
    :goto_6
    invoke-static {}, LA/b;->g()Z

    .line 241
    .line 242
    .line 243
    move-result v4

    .line 244
    if-eqz v4, :cond_b

    .line 245
    .line 246
    sget-object v4, LQb/a;->a:LQb/a;

    .line 247
    .line 248
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 249
    .line 250
    .line 251
    invoke-static {}, LQb/a;->j()Z

    .line 252
    .line 253
    .line 254
    move-result v4

    .line 255
    if-nez v4, :cond_a

    .line 256
    .line 257
    goto :goto_7

    .line 258
    :cond_a
    const v1, 0x7f0a0940

    .line 259
    .line 260
    .line 261
    invoke-static {v1, v9}, LF9/f;->b(ILjava/lang/String;)Landroid/os/Bundle;

    .line 262
    .line 263
    .line 264
    move-result-object v1

    .line 265
    invoke-virtual {v1, v9, v14}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 266
    .line 267
    .line 268
    move-result v4

    .line 269
    invoke-static {v6, v4, v1}, LM9/p;->o(Landroid/view/View;ILandroid/os/Bundle;)V

    .line 270
    .line 271
    .line 272
    goto :goto_8

    .line 273
    :cond_b
    :goto_7
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 274
    .line 275
    .line 276
    move-result-object v4

    .line 277
    new-instance v6, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;

    .line 278
    .line 279
    const-string v7, "subscribe"

    .line 280
    .line 281
    invoke-direct {v6, v7, v1, v1}, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    invoke-virtual {v4, v6}, Llh/b;->f(Ljava/lang/Object;)V

    .line 285
    .line 286
    .line 287
    :goto_8
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 288
    .line 289
    .line 290
    move-result-object v1

    .line 291
    invoke-virtual {v0, v8, v2, v5, v3}, Lcom/apple/android/music/common/r;->M(Lcom/apple/android/music/model/CollectionItemView;ILjava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 292
    .line 293
    .line 294
    move-result-object v7

    .line 295
    iget-object v10, v0, Lcom/apple/android/music/common/r;->f:Ljava/util/Map;

    .line 296
    .line 297
    sget-object v0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 298
    .line 299
    move-object v6, v8

    .line 300
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v8

    .line 304
    move-object v5, v1

    .line 305
    move-object v9, v11

    .line 306
    invoke-static/range {v5 .. v10}, Lcom/apple/android/music/metrics/b;->D(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/lang/String;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Ljava/util/Map;)V

    .line 307
    .line 308
    .line 309
    return-void

    .line 310
    :goto_9
    if-eqz v4, :cond_c

    .line 311
    .line 312
    invoke-static {}, Lj8/w;->c()Z

    .line 313
    .line 314
    .line 315
    move-result v4

    .line 316
    if-eqz v4, :cond_c

    .line 317
    .line 318
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object v1

    .line 322
    invoke-static {v6, v1}, Lj8/w;->b(Landroid/view/View;Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 326
    .line 327
    .line 328
    move-result-object v1

    .line 329
    invoke-virtual {v0, v8, v2, v5, v3}, Lcom/apple/android/music/common/r;->M(Lcom/apple/android/music/model/CollectionItemView;ILjava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 330
    .line 331
    .line 332
    move-result-object v7

    .line 333
    iget-object v10, v0, Lcom/apple/android/music/common/r;->f:Ljava/util/Map;

    .line 334
    .line 335
    sget-object v0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 336
    .line 337
    move-object v6, v8

    .line 338
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 339
    .line 340
    .line 341
    move-result-object v8

    .line 342
    move-object v5, v1

    .line 343
    invoke-static/range {v5 .. v10}, Lcom/apple/android/music/metrics/b;->D(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/lang/String;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Ljava/util/Map;)V

    .line 344
    .line 345
    .line 346
    return-void

    .line 347
    :cond_c
    move-object v6, v8

    .line 348
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 349
    .line 350
    .line 351
    move-result-object v4

    .line 352
    sget-object v7, Lcom/apple/android/music/navigation/deeplink/e;->a:Lcom/apple/android/music/navigation/deeplink/e;

    .line 353
    .line 354
    const-string v7, "activity"

    .line 355
    .line 356
    invoke-static {v4, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 357
    .line 358
    .line 359
    const/16 v7, 0xc

    .line 360
    .line 361
    invoke-static {v10, v4, v1, v7}, Lcom/apple/android/music/navigation/deeplink/e;->c(Landroid/net/Uri;Landroidx/fragment/app/t;Landroid/os/Bundle;I)V

    .line 362
    .line 363
    .line 364
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 365
    .line 366
    .line 367
    move-result-object v1

    .line 368
    invoke-virtual {v0, v6, v2, v5, v3}, Lcom/apple/android/music/common/r;->M(Lcom/apple/android/music/model/CollectionItemView;ILjava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 369
    .line 370
    .line 371
    move-result-object v7

    .line 372
    iget-object v10, v0, Lcom/apple/android/music/common/r;->f:Ljava/util/Map;

    .line 373
    .line 374
    sget-object v0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 375
    .line 376
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object v8

    .line 380
    move-object v5, v1

    .line 381
    invoke-static/range {v5 .. v10}, Lcom/apple/android/music/metrics/b;->D(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/lang/String;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Ljava/util/Map;)V

    .line 382
    .line 383
    .line 384
    return-void

    .line 385
    :pswitch_1
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v7

    .line 389
    if-eqz v7, :cond_50

    .line 390
    .line 391
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 392
    .line 393
    .line 394
    move-result-object v7

    .line 395
    invoke-virtual {v7}, Ljava/lang/String;->isEmpty()Z

    .line 396
    .line 397
    .line 398
    move-result v7

    .line 399
    if-nez v7, :cond_50

    .line 400
    .line 401
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 402
    .line 403
    .line 404
    move-result-object v7

    .line 405
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 406
    .line 407
    .line 408
    move-result-object v9

    .line 409
    invoke-static {v9}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 410
    .line 411
    .line 412
    move-result-object v9

    .line 413
    invoke-static {v7, v9, v4}, Lcom/apple/android/music/utils/c1;->a(Landroid/content/Context;Landroid/net/Uri;Z)LM9/s$a;

    .line 414
    .line 415
    .line 416
    move-result-object v4

    .line 417
    iget-object v14, v4, LM9/s$a;->a:Landroid/os/Bundle;

    .line 418
    .line 419
    const-string v7, "is_store_page_intent"

    .line 420
    .line 421
    const/4 v9, 0x0

    .line 422
    invoke-virtual {v14, v7, v9}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 423
    .line 424
    .line 425
    move-result v7

    .line 426
    if-eqz v7, :cond_d

    .line 427
    .line 428
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 429
    .line 430
    .line 431
    move-result-object v0

    .line 432
    if-eqz v0, :cond_50

    .line 433
    .line 434
    const v1, 0x7f0a0a5b

    .line 435
    .line 436
    .line 437
    invoke-static {v0, v1, v14}, LM9/p;->b(Landroid/content/Context;ILandroid/os/Bundle;)V

    .line 438
    .line 439
    .line 440
    return-void

    .line 441
    :cond_d
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 442
    .line 443
    .line 444
    move-result-object v7

    .line 445
    invoke-static {v7}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 446
    .line 447
    .line 448
    move-result-object v7

    .line 449
    new-instance v9, Landroid/os/Bundle;

    .line 450
    .line 451
    invoke-direct {v9}, Landroid/os/Bundle;-><init>()V

    .line 452
    .line 453
    .line 454
    sget-object v10, Lcom/apple/android/music/utils/c1;->a:Lcom/apple/android/music/utils/d1;

    .line 455
    .line 456
    invoke-virtual {v10, v7, v9}, Lcom/apple/android/music/utils/d1;->b(Landroid/net/Uri;Landroid/os/Bundle;)V

    .line 457
    .line 458
    .line 459
    const-string v7, "page_code"

    .line 460
    .line 461
    const/4 v10, -0x1

    .line 462
    invoke-virtual {v9, v7, v10}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 463
    .line 464
    .line 465
    move-result v7

    .line 466
    const/16 v9, 0x1b

    .line 467
    .line 468
    if-ne v7, v9, :cond_f

    .line 469
    .line 470
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 471
    .line 472
    .line 473
    move-result-object v16

    .line 474
    invoke-virtual {v0, v8, v2, v5, v3}, Lcom/apple/android/music/common/r;->M(Lcom/apple/android/music/model/CollectionItemView;ILjava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 475
    .line 476
    .line 477
    move-result-object v21

    .line 478
    sget-object v0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 479
    .line 480
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getRoomUrl()Ljava/lang/String;

    .line 481
    .line 482
    .line 483
    move-result-object v0

    .line 484
    if-nez v0, :cond_e

    .line 485
    .line 486
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 487
    .line 488
    .line 489
    move-result-object v0

    .line 490
    :cond_e
    move-object/from16 v20, v0

    .line 491
    .line 492
    new-instance v0, Ljava/util/HashMap;

    .line 493
    .line 494
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 495
    .line 496
    .line 497
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 498
    .line 499
    .line 500
    move-result-object v1

    .line 501
    invoke-virtual {v0, v12, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 502
    .line 503
    .line 504
    sget-object v17, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->menuItem:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 505
    .line 506
    sget-object v18, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 507
    .line 508
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 509
    .line 510
    .line 511
    move-result-object v19

    .line 512
    move-object/from16 v22, v0

    .line 513
    .line 514
    invoke-static/range {v16 .. v22}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 515
    .line 516
    .line 517
    goto :goto_b

    .line 518
    :cond_f
    invoke-virtual {v6, v13}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 519
    .line 520
    .line 521
    move-result-object v7

    .line 522
    new-instance v12, Ljava/util/HashMap;

    .line 523
    .line 524
    invoke-direct {v12}, Ljava/util/HashMap;-><init>()V

    .line 525
    .line 526
    .line 527
    instance-of v9, v7, Lw2/b;

    .line 528
    .line 529
    if-eqz v9, :cond_10

    .line 530
    .line 531
    check-cast v7, Lw2/b;

    .line 532
    .line 533
    iget-object v9, v7, Lw2/b;->a:Ljava/lang/Object;

    .line 534
    .line 535
    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 536
    .line 537
    .line 538
    move-result-object v9

    .line 539
    iget-object v7, v7, Lw2/b;->b:Ljava/lang/Object;

    .line 540
    .line 541
    invoke-virtual {v12, v9, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 542
    .line 543
    .line 544
    goto :goto_a

    .line 545
    :cond_10
    instance-of v9, v7, Lkotlin/Pair;

    .line 546
    .line 547
    if-eqz v9, :cond_11

    .line 548
    .line 549
    check-cast v7, Lkotlin/Pair;

    .line 550
    .line 551
    invoke-virtual {v7}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 552
    .line 553
    .line 554
    move-result-object v9

    .line 555
    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 556
    .line 557
    .line 558
    move-result-object v9

    .line 559
    invoke-virtual {v7}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 560
    .line 561
    .line 562
    move-result-object v7

    .line 563
    invoke-virtual {v12, v9, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 564
    .line 565
    .line 566
    goto :goto_a

    .line 567
    :cond_11
    instance-of v9, v7, Landroid/util/Pair;

    .line 568
    .line 569
    if-eqz v9, :cond_12

    .line 570
    .line 571
    check-cast v7, Landroid/util/Pair;

    .line 572
    .line 573
    iget-object v9, v7, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 574
    .line 575
    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 576
    .line 577
    .line 578
    move-result-object v9

    .line 579
    iget-object v7, v7, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 580
    .line 581
    invoke-virtual {v12, v9, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 582
    .line 583
    .line 584
    :cond_12
    :goto_a
    const v7, 0x7f0a0787

    .line 585
    .line 586
    .line 587
    invoke-virtual {v6, v7}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 588
    .line 589
    .line 590
    move-result-object v7

    .line 591
    instance-of v9, v7, Ljava/lang/String;

    .line 592
    .line 593
    if-eqz v9, :cond_13

    .line 594
    .line 595
    move-object v1, v7

    .line 596
    check-cast v1, Ljava/lang/String;

    .line 597
    .line 598
    :cond_13
    move-object v10, v1

    .line 599
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 600
    .line 601
    .line 602
    move-result-object v7

    .line 603
    invoke-virtual {v0, v8, v2, v5, v3}, Lcom/apple/android/music/common/r;->M(Lcom/apple/android/music/model/CollectionItemView;ILjava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 604
    .line 605
    .line 606
    move-result-object v9

    .line 607
    invoke-static/range {v7 .. v12}, Lcom/apple/android/music/metrics/b;->D(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/lang/String;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Ljava/util/Map;)V

    .line 608
    .line 609
    .line 610
    :goto_b
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 611
    .line 612
    .line 613
    move-result-object v0

    .line 614
    invoke-virtual {v14, v15, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 615
    .line 616
    .line 617
    if-eqz v3, :cond_14

    .line 618
    .line 619
    const-string v0, "KEY_RECOMMENDATION_ID"

    .line 620
    .line 621
    invoke-virtual {v14, v0, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 622
    .line 623
    .line 624
    :cond_14
    invoke-static {v6, v4}, Lcom/apple/android/music/common/r;->V(Landroid/view/View;LM9/s$a;)V

    .line 625
    .line 626
    .line 627
    return-void

    .line 628
    :cond_15
    :pswitch_2
    move v11, v2

    .line 629
    move-object v13, v3

    .line 630
    move-object v3, v6

    .line 631
    move-object v2, v0

    .line 632
    goto/16 :goto_21

    .line 633
    .line 634
    :pswitch_3
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 635
    .line 636
    .line 637
    move-result-object v1

    .line 638
    if-nez v1, :cond_16

    .line 639
    .line 640
    goto/16 :goto_25

    .line 641
    .line 642
    :cond_16
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->p0()Z

    .line 643
    .line 644
    .line 645
    move-result v1

    .line 646
    if-nez v1, :cond_17

    .line 647
    .line 648
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 649
    .line 650
    .line 651
    move-result-object v7

    .line 652
    invoke-virtual {v0, v8, v2, v5, v3}, Lcom/apple/android/music/common/r;->M(Lcom/apple/android/music/model/CollectionItemView;ILjava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 653
    .line 654
    .line 655
    move-result-object v9

    .line 656
    sget-object v1, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 657
    .line 658
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 659
    .line 660
    .line 661
    move-result-object v10

    .line 662
    const/4 v12, 0x0

    .line 663
    invoke-static/range {v7 .. v12}, Lcom/apple/android/music/metrics/b;->D(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/lang/String;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Ljava/util/Map;)V

    .line 664
    .line 665
    .line 666
    :cond_17
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 667
    .line 668
    .line 669
    move-result-object v1

    .line 670
    const v2, 0x7f0a02cc

    .line 671
    .line 672
    .line 673
    invoke-virtual {v0, v2, v6, v1, v8}, Lcom/apple/android/music/common/r;->F(ILandroid/view/View;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)LM9/s$a;

    .line 674
    .line 675
    .line 676
    move-result-object v0

    .line 677
    invoke-static {v6, v0}, Lcom/apple/android/music/common/r;->V(Landroid/view/View;LM9/s$a;)V

    .line 678
    .line 679
    .line 680
    return-void

    .line 681
    :cond_18
    :pswitch_4
    move-object v2, v0

    .line 682
    move-object v3, v6

    .line 683
    goto/16 :goto_1e

    .line 684
    .line 685
    :pswitch_5
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 686
    .line 687
    .line 688
    move-result-object v1

    .line 689
    if-nez v1, :cond_19

    .line 690
    .line 691
    goto/16 :goto_25

    .line 692
    .line 693
    :cond_19
    iget-object v1, v0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 694
    .line 695
    if-nez v1, :cond_1a

    .line 696
    .line 697
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->p0()Z

    .line 698
    .line 699
    .line 700
    move-result v1

    .line 701
    if-nez v1, :cond_1a

    .line 702
    .line 703
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 704
    .line 705
    .line 706
    move-result-object v7

    .line 707
    invoke-virtual {v0, v8, v2, v5, v3}, Lcom/apple/android/music/common/r;->M(Lcom/apple/android/music/model/CollectionItemView;ILjava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 708
    .line 709
    .line 710
    move-result-object v9

    .line 711
    sget-object v1, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 712
    .line 713
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 714
    .line 715
    .line 716
    move-result-object v10

    .line 717
    const/4 v12, 0x0

    .line 718
    invoke-static/range {v7 .. v12}, Lcom/apple/android/music/metrics/b;->D(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/lang/String;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Ljava/util/Map;)V

    .line 719
    .line 720
    .line 721
    :cond_1a
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 722
    .line 723
    .line 724
    move-result-object v1

    .line 725
    const v2, 0x7f0a02cc

    .line 726
    .line 727
    .line 728
    invoke-virtual {v0, v2, v6, v1, v8}, Lcom/apple/android/music/common/r;->F(ILandroid/view/View;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)LM9/s$a;

    .line 729
    .line 730
    .line 731
    move-result-object v0

    .line 732
    invoke-static {v6, v0}, Lcom/apple/android/music/common/r;->V(Landroid/view/View;LM9/s$a;)V

    .line 733
    .line 734
    .line 735
    return-void

    .line 736
    :pswitch_6
    iget-object v5, v0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 737
    .line 738
    if-nez v5, :cond_50

    .line 739
    .line 740
    instance-of v5, v8, Lcom/apple/android/music/model/RadioStation;

    .line 741
    .line 742
    if-eqz v5, :cond_24

    .line 743
    .line 744
    invoke-virtual {v6, v13}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 745
    .line 746
    .line 747
    move-result-object v5

    .line 748
    instance-of v7, v5, Lw2/b;

    .line 749
    .line 750
    if-eqz v7, :cond_1b

    .line 751
    .line 752
    new-instance v7, Landroid/util/Pair;

    .line 753
    .line 754
    check-cast v5, Lw2/b;

    .line 755
    .line 756
    iget-object v9, v5, Lw2/b;->a:Ljava/lang/Object;

    .line 757
    .line 758
    iget-object v5, v5, Lw2/b;->b:Ljava/lang/Object;

    .line 759
    .line 760
    invoke-direct {v7, v9, v5}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 761
    .line 762
    .line 763
    goto :goto_c

    .line 764
    :cond_1b
    instance-of v7, v5, Lkotlin/Pair;

    .line 765
    .line 766
    if-eqz v7, :cond_1c

    .line 767
    .line 768
    new-instance v7, Landroid/util/Pair;

    .line 769
    .line 770
    check-cast v5, Lkotlin/Pair;

    .line 771
    .line 772
    invoke-virtual {v5}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 773
    .line 774
    .line 775
    move-result-object v9

    .line 776
    invoke-virtual {v5}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 777
    .line 778
    .line 779
    move-result-object v5

    .line 780
    invoke-direct {v7, v9, v5}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 781
    .line 782
    .line 783
    goto :goto_c

    .line 784
    :cond_1c
    instance-of v7, v5, Landroid/util/Pair;

    .line 785
    .line 786
    if-eqz v7, :cond_1d

    .line 787
    .line 788
    new-instance v7, Landroid/util/Pair;

    .line 789
    .line 790
    check-cast v5, Landroid/util/Pair;

    .line 791
    .line 792
    iget-object v9, v5, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 793
    .line 794
    iget-object v5, v5, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 795
    .line 796
    invoke-direct {v7, v9, v5}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 797
    .line 798
    .line 799
    goto :goto_c

    .line 800
    :cond_1d
    move-object v7, v1

    .line 801
    :goto_c
    iget-object v5, v0, Lcom/apple/android/music/common/r;->f:Ljava/util/Map;

    .line 802
    .line 803
    if-eqz v5, :cond_1e

    .line 804
    .line 805
    const-string v9, "sectionName"

    .line 806
    .line 807
    invoke-interface {v5, v9}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 808
    .line 809
    .line 810
    move-result v5

    .line 811
    if-eqz v5, :cond_1e

    .line 812
    .line 813
    new-instance v5, Landroid/util/Pair;

    .line 814
    .line 815
    iget-object v12, v0, Lcom/apple/android/music/common/r;->f:Ljava/util/Map;

    .line 816
    .line 817
    invoke-interface {v12, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 818
    .line 819
    .line 820
    move-result-object v12

    .line 821
    invoke-direct {v5, v9, v12}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 822
    .line 823
    .line 824
    goto :goto_d

    .line 825
    :cond_1e
    move-object v5, v1

    .line 826
    :goto_d
    new-instance v9, Ljava/util/ArrayList;

    .line 827
    .line 828
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 829
    .line 830
    .line 831
    sget-object v12, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->card:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 832
    .line 833
    if-ne v11, v12, :cond_1f

    .line 834
    .line 835
    new-instance v10, Landroid/util/Pair;

    .line 836
    .line 837
    sget-object v12, LY6/a;->NAVIGATE:LY6/a;

    .line 838
    .line 839
    invoke-virtual {v12}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 840
    .line 841
    .line 842
    move-result-object v12

    .line 843
    const-string v13, "actionSubType"

    .line 844
    .line 845
    invoke-direct {v10, v13, v12}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 846
    .line 847
    .line 848
    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 849
    .line 850
    .line 851
    goto :goto_10

    .line 852
    :cond_1f
    move-object v12, v8

    .line 853
    check-cast v12, Lcom/apple/android/music/model/RadioStation;

    .line 854
    .line 855
    new-instance v13, Landroid/util/Pair;

    .line 856
    .line 857
    invoke-virtual {v12}, Lcom/apple/android/music/model/RadioStation;->isLiveEventNow()Z

    .line 858
    .line 859
    .line 860
    move-result v14

    .line 861
    if-nez v14, :cond_21

    .line 862
    .line 863
    invoke-virtual {v12}, Lcom/apple/android/music/model/RadioStation;->isLiveRadio()Z

    .line 864
    .line 865
    .line 866
    move-result v12

    .line 867
    if-eqz v12, :cond_20

    .line 868
    .line 869
    goto :goto_e

    .line 870
    :cond_20
    const/16 v16, 0x0

    .line 871
    .line 872
    goto :goto_f

    .line 873
    :cond_21
    :goto_e
    move/from16 v16, v4

    .line 874
    .line 875
    :goto_f
    invoke-static/range {v16 .. v16}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 876
    .line 877
    .line 878
    move-result-object v12

    .line 879
    const-string v14, "isLive"

    .line 880
    .line 881
    invoke-direct {v13, v14, v12}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 882
    .line 883
    .line 884
    invoke-virtual {v9, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 885
    .line 886
    .line 887
    new-instance v12, Landroid/util/Pair;

    .line 888
    .line 889
    const-string v13, "radioStation"

    .line 890
    .line 891
    invoke-direct {v12, v10, v13}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 892
    .line 893
    .line 894
    invoke-virtual {v9, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 895
    .line 896
    .line 897
    :goto_10
    if-eqz v7, :cond_22

    .line 898
    .line 899
    invoke-virtual {v9, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 900
    .line 901
    .line 902
    :cond_22
    if-eqz v5, :cond_23

    .line 903
    .line 904
    invoke-virtual {v9, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 905
    .line 906
    .line 907
    :cond_23
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 908
    .line 909
    .line 910
    move-result v5

    .line 911
    new-array v5, v5, [Landroid/util/Pair;

    .line 912
    .line 913
    invoke-virtual {v9, v5}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 914
    .line 915
    .line 916
    move-object v7, v11

    .line 917
    move-object v11, v5

    .line 918
    goto :goto_11

    .line 919
    :cond_24
    move-object v7, v11

    .line 920
    move-object v11, v1

    .line 921
    :goto_11
    const v5, 0x7f0a0785

    .line 922
    .line 923
    .line 924
    invoke-virtual {v6, v5}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 925
    .line 926
    .line 927
    move-result-object v9

    .line 928
    instance-of v9, v9, Ljava/lang/String;

    .line 929
    .line 930
    if-eqz v9, :cond_25

    .line 931
    .line 932
    invoke-virtual {v6, v5}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 933
    .line 934
    .line 935
    move-result-object v5

    .line 936
    check-cast v5, Ljava/lang/String;

    .line 937
    .line 938
    goto :goto_12

    .line 939
    :cond_25
    move-object v5, v1

    .line 940
    :goto_12
    const v9, 0x7f0a0784

    .line 941
    .line 942
    .line 943
    invoke-virtual {v6, v9}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 944
    .line 945
    .line 946
    move-result-object v10

    .line 947
    instance-of v10, v10, Ljava/lang/String;

    .line 948
    .line 949
    if-eqz v10, :cond_26

    .line 950
    .line 951
    invoke-virtual {v6, v9}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 952
    .line 953
    .line 954
    move-result-object v1

    .line 955
    check-cast v1, Ljava/lang/String;

    .line 956
    .line 957
    :cond_26
    if-eqz v7, :cond_27

    .line 958
    .line 959
    goto :goto_13

    .line 960
    :cond_27
    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->shelfItem:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 961
    .line 962
    move-object v7, v6

    .line 963
    :goto_13
    new-instance v9, LN8/f$a;

    .line 964
    .line 965
    invoke-direct {v9}, LN8/f$a;-><init>()V

    .line 966
    .line 967
    .line 968
    iput-boolean v4, v9, LN8/f$a;->b:Z

    .line 969
    .line 970
    if-eqz v3, :cond_28

    .line 971
    .line 972
    invoke-interface {v8, v3}, Lcom/apple/android/music/model/CollectionItemView;->setRecommendationId(Ljava/lang/String;)V

    .line 973
    .line 974
    .line 975
    :cond_28
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 976
    .line 977
    .line 978
    move-result-object v10

    .line 979
    move-object v6, v3

    .line 980
    invoke-virtual {v7}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->getTargetName()Ljava/lang/String;

    .line 981
    .line 982
    .line 983
    move-result-object v3

    .line 984
    move-object v4, v5

    .line 985
    move-object v5, v1

    .line 986
    move-object v1, v8

    .line 987
    invoke-virtual/range {v0 .. v6}, Lcom/apple/android/music/common/r;->N(Lcom/apple/android/music/model/CollectionItemView;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 988
    .line 989
    .line 990
    move-result-object v0

    .line 991
    move-object v6, v1

    .line 992
    invoke-virtual {v9}, LN8/f$a;->a()LN8/f;

    .line 993
    .line 994
    .line 995
    move-result-object v5

    .line 996
    const/4 v9, 0x0

    .line 997
    move-object v8, v6

    .line 998
    move-object v6, v10

    .line 999
    move-object v10, v0

    .line 1000
    invoke-static/range {v5 .. v11}, Lcom/apple/android/music/player/L0;->F(LN8/f;Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Ljava/util/ArrayList;[Landroid/util/Pair;)V

    .line 1001
    .line 1002
    .line 1003
    return-void

    .line 1004
    :pswitch_7
    move-object v7, v3

    .line 1005
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 1006
    .line 1007
    .line 1008
    move-result-object v1

    .line 1009
    const v3, 0x7f0a06c8

    .line 1010
    .line 1011
    .line 1012
    invoke-virtual {v0, v3, v6, v1, v8}, Lcom/apple/android/music/common/r;->D(ILandroid/view/View;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)LM9/s$a;

    .line 1013
    .line 1014
    .line 1015
    move-result-object v1

    .line 1016
    iget-object v1, v1, LM9/s$a;->a:Landroid/os/Bundle;

    .line 1017
    .line 1018
    invoke-virtual {v1, v9, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 1019
    .line 1020
    .line 1021
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 1022
    .line 1023
    .line 1024
    move-result v3

    .line 1025
    const/4 v10, 0x7

    .line 1026
    if-eq v3, v10, :cond_29

    .line 1027
    .line 1028
    sget-object v3, Lcom/apple/android/music/library/model/LibrarySections;->ALBUMS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 1029
    .line 1030
    invoke-virtual {v3}, Lcom/apple/android/music/library/model/LibrarySections;->getPosition()I

    .line 1031
    .line 1032
    .line 1033
    move-result v3

    .line 1034
    goto :goto_14

    .line 1035
    :cond_29
    sget-object v3, Lcom/apple/android/music/library/model/LibrarySections;->COMPOSERS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 1036
    .line 1037
    invoke-virtual {v3}, Lcom/apple/android/music/library/model/LibrarySections;->getPosition()I

    .line 1038
    .line 1039
    .line 1040
    move-result v3

    .line 1041
    :goto_14
    const-string v10, "intent_key_library_detail_pagetype_position"

    .line 1042
    .line 1043
    invoke-virtual {v1, v10, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 1044
    .line 1045
    .line 1046
    const-string v3, "intent_key_ignore_downloadd_mode"

    .line 1047
    .line 1048
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->l0()Z

    .line 1049
    .line 1050
    .line 1051
    move-result v10

    .line 1052
    invoke-virtual {v1, v3, v10}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 1053
    .line 1054
    .line 1055
    const-string v3, "intent_key_show_albums"

    .line 1056
    .line 1057
    invoke-virtual {v1, v3, v4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 1058
    .line 1059
    .line 1060
    const-string v3, "intent_key_show_albums_for_type"

    .line 1061
    .line 1062
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 1063
    .line 1064
    .line 1065
    move-result v4

    .line 1066
    invoke-virtual {v1, v3, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 1067
    .line 1068
    .line 1069
    const-string v3, "intent_key_library_detail_title"

    .line 1070
    .line 1071
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 1072
    .line 1073
    .line 1074
    move-result-object v4

    .line 1075
    invoke-virtual {v1, v3, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1076
    .line 1077
    .line 1078
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->p0()Z

    .line 1079
    .line 1080
    .line 1081
    move-result v3

    .line 1082
    if-nez v3, :cond_2a

    .line 1083
    .line 1084
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 1085
    .line 1086
    .line 1087
    move-result-object v3

    .line 1088
    move-object v4, v9

    .line 1089
    invoke-virtual {v0, v8, v2, v5, v7}, Lcom/apple/android/music/common/r;->M(Lcom/apple/android/music/model/CollectionItemView;ILjava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 1090
    .line 1091
    .line 1092
    move-result-object v9

    .line 1093
    sget-object v0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 1094
    .line 1095
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 1096
    .line 1097
    .line 1098
    move-result-object v10

    .line 1099
    const/4 v12, 0x0

    .line 1100
    move-object v7, v3

    .line 1101
    move-object v0, v4

    .line 1102
    invoke-static/range {v7 .. v12}, Lcom/apple/android/music/metrics/b;->D(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/lang/String;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Ljava/util/Map;)V

    .line 1103
    .line 1104
    .line 1105
    goto :goto_15

    .line 1106
    :cond_2a
    move-object v0, v9

    .line 1107
    :goto_15
    invoke-virtual {v1, v0, v14}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 1108
    .line 1109
    .line 1110
    move-result v0

    .line 1111
    invoke-static {v6, v0, v1}, LM9/p;->o(Landroid/view/View;ILandroid/os/Bundle;)V

    .line 1112
    .line 1113
    .line 1114
    return-void

    .line 1115
    :pswitch_8
    move-object v7, v3

    .line 1116
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 1117
    .line 1118
    .line 1119
    move-result-object v1

    .line 1120
    if-nez v1, :cond_2b

    .line 1121
    .line 1122
    goto/16 :goto_25

    .line 1123
    .line 1124
    :cond_2b
    iget-object v1, v0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 1125
    .line 1126
    if-nez v1, :cond_30

    .line 1127
    .line 1128
    invoke-virtual {v0, v8, v2, v5, v7}, Lcom/apple/android/music/common/r;->M(Lcom/apple/android/music/model/CollectionItemView;ILjava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 1129
    .line 1130
    .line 1131
    move-result-object v22

    .line 1132
    if-eqz v6, :cond_2f

    .line 1133
    .line 1134
    const v1, 0x7f0a0781

    .line 1135
    .line 1136
    .line 1137
    invoke-virtual {v6, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 1138
    .line 1139
    .line 1140
    move-result-object v2

    .line 1141
    if-eqz v2, :cond_2f

    .line 1142
    .line 1143
    invoke-virtual {v6, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 1144
    .line 1145
    .line 1146
    move-result-object v2

    .line 1147
    instance-of v2, v2, Ljava/lang/String;

    .line 1148
    .line 1149
    if-eqz v2, :cond_2f

    .line 1150
    .line 1151
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getRoomUrl()Ljava/lang/String;

    .line 1152
    .line 1153
    .line 1154
    move-result-object v2

    .line 1155
    if-eqz v2, :cond_2c

    .line 1156
    .line 1157
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getRoomUrl()Ljava/lang/String;

    .line 1158
    .line 1159
    .line 1160
    move-result-object v2

    .line 1161
    :goto_16
    move-object/from16 v21, v2

    .line 1162
    .line 1163
    goto :goto_17

    .line 1164
    :cond_2c
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 1165
    .line 1166
    .line 1167
    move-result-object v2

    .line 1168
    goto :goto_16

    .line 1169
    :goto_17
    new-instance v2, Ljava/util/HashMap;

    .line 1170
    .line 1171
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 1172
    .line 1173
    .line 1174
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 1175
    .line 1176
    .line 1177
    move-result-object v3

    .line 1178
    invoke-virtual {v2, v12, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1179
    .line 1180
    .line 1181
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 1182
    .line 1183
    .line 1184
    move-result-object v3

    .line 1185
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 1186
    .line 1187
    .line 1188
    move-result v5

    .line 1189
    invoke-static {v3, v5}, Lcom/apple/android/music/utils/L0;->b(Landroid/content/Context;I)Ljava/lang/String;

    .line 1190
    .line 1191
    .line 1192
    move-result-object v3

    .line 1193
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1194
    .line 1195
    .line 1196
    move-result v5

    .line 1197
    if-nez v5, :cond_2d

    .line 1198
    .line 1199
    invoke-virtual {v2, v10, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1200
    .line 1201
    .line 1202
    :cond_2d
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 1203
    .line 1204
    .line 1205
    move-result-object v17

    .line 1206
    if-eqz v11, :cond_2e

    .line 1207
    .line 1208
    :goto_18
    move-object/from16 v18, v11

    .line 1209
    .line 1210
    goto :goto_19

    .line 1211
    :cond_2e
    sget-object v11, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->shelfItem:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 1212
    .line 1213
    goto :goto_18

    .line 1214
    :goto_19
    sget-object v19, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 1215
    .line 1216
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 1217
    .line 1218
    .line 1219
    move-result-object v20

    .line 1220
    invoke-virtual {v6, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 1221
    .line 1222
    .line 1223
    move-result-object v1

    .line 1224
    move-object/from16 v25, v1

    .line 1225
    .line 1226
    check-cast v25, Ljava/lang/String;

    .line 1227
    .line 1228
    const/16 v24, 0x0

    .line 1229
    .line 1230
    move-object/from16 v23, v2

    .line 1231
    .line 1232
    invoke-static/range {v17 .. v25}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 1233
    .line 1234
    .line 1235
    goto :goto_1a

    .line 1236
    :cond_2f
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 1237
    .line 1238
    .line 1239
    move-result-object v7

    .line 1240
    iget-object v12, v0, Lcom/apple/android/music/common/r;->f:Ljava/util/Map;

    .line 1241
    .line 1242
    sget-object v1, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 1243
    .line 1244
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 1245
    .line 1246
    .line 1247
    move-result-object v10

    .line 1248
    move-object/from16 v9, v22

    .line 1249
    .line 1250
    invoke-static/range {v7 .. v12}, Lcom/apple/android/music/metrics/b;->D(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/lang/String;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Ljava/util/Map;)V

    .line 1251
    .line 1252
    .line 1253
    :cond_30
    :goto_1a
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 1254
    .line 1255
    .line 1256
    move-result-object v1

    .line 1257
    instance-of v2, v8, Lcom/apple/android/music/model/ArtistCollectionItem;

    .line 1258
    .line 1259
    if-eqz v2, :cond_31

    .line 1260
    .line 1261
    move-object v2, v8

    .line 1262
    check-cast v2, Lcom/apple/android/music/model/ArtistCollectionItem;

    .line 1263
    .line 1264
    invoke-virtual {v2}, Lcom/apple/android/music/model/BaseContentItem;->getArtistId()Ljava/lang/String;

    .line 1265
    .line 1266
    .line 1267
    move-result-object v2

    .line 1268
    invoke-static {v1}, LM9/p;->j(Landroid/content/Context;)Landroidx/fragment/app/o;

    .line 1269
    .line 1270
    .line 1271
    move-result-object v3

    .line 1272
    instance-of v5, v3, Lcom/apple/android/music/profiles/GenericProfileFragment;

    .line 1273
    .line 1274
    if-eqz v5, :cond_31

    .line 1275
    .line 1276
    check-cast v3, Lcom/apple/android/music/profiles/GenericProfileFragment;

    .line 1277
    .line 1278
    invoke-virtual {v3}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 1279
    .line 1280
    .line 1281
    move-result-object v3

    .line 1282
    invoke-virtual {v3}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getId()Ljava/lang/String;

    .line 1283
    .line 1284
    .line 1285
    move-result-object v3

    .line 1286
    if-eqz v3, :cond_31

    .line 1287
    .line 1288
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1289
    .line 1290
    .line 1291
    move-result v2

    .line 1292
    if-eqz v2, :cond_31

    .line 1293
    .line 1294
    move v2, v4

    .line 1295
    goto :goto_1b

    .line 1296
    :cond_31
    const/4 v2, 0x0

    .line 1297
    :goto_1b
    instance-of v3, v8, Lcom/apple/android/music/model/CuratorCollectionItem;

    .line 1298
    .line 1299
    if-eqz v3, :cond_32

    .line 1300
    .line 1301
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 1302
    .line 1303
    .line 1304
    move-result-object v3

    .line 1305
    invoke-static {v1}, LM9/p;->j(Landroid/content/Context;)Landroidx/fragment/app/o;

    .line 1306
    .line 1307
    .line 1308
    move-result-object v1

    .line 1309
    instance-of v5, v1, Lcom/apple/android/music/profiles/GenericProfileFragment;

    .line 1310
    .line 1311
    if-eqz v5, :cond_32

    .line 1312
    .line 1313
    check-cast v1, Lcom/apple/android/music/profiles/GenericProfileFragment;

    .line 1314
    .line 1315
    invoke-virtual {v1}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 1316
    .line 1317
    .line 1318
    move-result-object v1

    .line 1319
    invoke-virtual {v1}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getId()Ljava/lang/String;

    .line 1320
    .line 1321
    .line 1322
    move-result-object v1

    .line 1323
    if-eqz v1, :cond_32

    .line 1324
    .line 1325
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1326
    .line 1327
    .line 1328
    move-result v1

    .line 1329
    if-eqz v1, :cond_32

    .line 1330
    .line 1331
    goto :goto_1c

    .line 1332
    :cond_32
    const/4 v4, 0x0

    .line 1333
    :goto_1c
    if-nez v2, :cond_50

    .line 1334
    .line 1335
    if-eqz v4, :cond_33

    .line 1336
    .line 1337
    goto/16 :goto_25

    .line 1338
    .line 1339
    :cond_33
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 1340
    .line 1341
    .line 1342
    move-result-object v1

    .line 1343
    const v2, 0x7f0a0108

    .line 1344
    .line 1345
    .line 1346
    invoke-virtual {v0, v2, v6, v1, v8}, Lcom/apple/android/music/common/r;->F(ILandroid/view/View;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)LM9/s$a;

    .line 1347
    .line 1348
    .line 1349
    move-result-object v0

    .line 1350
    invoke-static {v6, v0}, Lcom/apple/android/music/common/r;->V(Landroid/view/View;LM9/s$a;)V

    .line 1351
    .line 1352
    .line 1353
    return-void

    .line 1354
    :pswitch_9
    move-object v7, v3

    .line 1355
    if-eqz v7, :cond_34

    .line 1356
    .line 1357
    invoke-interface {v8, v7}, Lcom/apple/android/music/model/CollectionItemView;->setRecommendationId(Ljava/lang/String;)V

    .line 1358
    .line 1359
    .line 1360
    :cond_34
    const/4 v3, 0x0

    .line 1361
    move-object v4, v5

    .line 1362
    move-object v1, v8

    .line 1363
    move-object v5, v11

    .line 1364
    invoke-virtual/range {v0 .. v7}, Lcom/apple/android/music/common/r;->W(Lcom/apple/android/music/model/CollectionItemView;IZLjava/lang/String;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Landroid/view/View;Ljava/lang/String;)V

    .line 1365
    .line 1366
    .line 1367
    return-void

    .line 1368
    :pswitch_a
    move-object v13, v3

    .line 1369
    move-object v3, v6

    .line 1370
    move-object v9, v11

    .line 1371
    move v11, v2

    .line 1372
    move-object v2, v0

    .line 1373
    iget-object v0, v2, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 1374
    .line 1375
    if-eqz v0, :cond_4c

    .line 1376
    .line 1377
    invoke-virtual {v2}, Lcom/apple/android/music/common/r;->p0()Z

    .line 1378
    .line 1379
    .line 1380
    move-result v0

    .line 1381
    if-nez v0, :cond_35

    .line 1382
    .line 1383
    invoke-virtual {v2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 1384
    .line 1385
    .line 1386
    move-result-object v0

    .line 1387
    invoke-virtual {v2, v8, v11, v5, v13}, Lcom/apple/android/music/common/r;->M(Lcom/apple/android/music/model/CollectionItemView;ILjava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 1388
    .line 1389
    .line 1390
    move-result-object v7

    .line 1391
    sget-object v1, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 1392
    .line 1393
    move-object v6, v8

    .line 1394
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 1395
    .line 1396
    .line 1397
    move-result-object v8

    .line 1398
    const/4 v10, 0x0

    .line 1399
    move-object v5, v0

    .line 1400
    invoke-static/range {v5 .. v10}, Lcom/apple/android/music/metrics/b;->D(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/lang/String;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Ljava/util/Map;)V

    .line 1401
    .line 1402
    .line 1403
    move-object v8, v6

    .line 1404
    :cond_35
    if-eqz v13, :cond_36

    .line 1405
    .line 1406
    invoke-interface {v8, v13}, Lcom/apple/android/music/model/CollectionItemView;->setRecommendationId(Ljava/lang/String;)V

    .line 1407
    .line 1408
    .line 1409
    :cond_36
    invoke-virtual {v2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 1410
    .line 1411
    .line 1412
    move-result-object v0

    .line 1413
    invoke-virtual {v2, v11, v3, v0, v8}, Lcom/apple/android/music/common/r;->H(ILandroid/view/View;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)LM9/s$a;

    .line 1414
    .line 1415
    .line 1416
    move-result-object v0

    .line 1417
    invoke-static {v3, v0}, Lcom/apple/android/music/common/r;->V(Landroid/view/View;LM9/s$a;)V

    .line 1418
    .line 1419
    .line 1420
    return-void

    .line 1421
    :pswitch_b
    move-object v2, v0

    .line 1422
    instance-of v0, v8, Lab/d;

    .line 1423
    .line 1424
    if-eqz v0, :cond_50

    .line 1425
    .line 1426
    invoke-static {}, Lja/T0;->b()Z

    .line 1427
    .line 1428
    .line 1429
    move-result v0

    .line 1430
    if-nez v0, :cond_50

    .line 1431
    .line 1432
    new-instance v0, Ljava/util/HashMap;

    .line 1433
    .line 1434
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 1435
    .line 1436
    .line 1437
    const-string v3, "title"

    .line 1438
    .line 1439
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getLabel()Ljava/lang/String;

    .line 1440
    .line 1441
    .line 1442
    move-result-object v4

    .line 1443
    invoke-virtual {v0, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1444
    .line 1445
    .line 1446
    invoke-virtual {v2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 1447
    .line 1448
    .line 1449
    move-result-object v9

    .line 1450
    sget-object v10, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 1451
    .line 1452
    sget-object v11, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 1453
    .line 1454
    check-cast v8, Lab/d;

    .line 1455
    .line 1456
    const/4 v15, 0x0

    .line 1457
    const/16 v16, 0x0

    .line 1458
    .line 1459
    const-string v12, "SocialProfile"

    .line 1460
    .line 1461
    const/4 v13, 0x0

    .line 1462
    const/4 v14, 0x0

    .line 1463
    const/16 v17, 0x0

    .line 1464
    .line 1465
    invoke-static/range {v9 .. v17}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 1466
    .line 1467
    .line 1468
    invoke-virtual {v2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 1469
    .line 1470
    .line 1471
    move-result-object v0

    .line 1472
    if-eqz v0, :cond_50

    .line 1473
    .line 1474
    invoke-virtual {v2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 1475
    .line 1476
    .line 1477
    move-result-object v2

    .line 1478
    if-eqz v2, :cond_37

    .line 1479
    .line 1480
    invoke-interface {v2}, LN8/q;->getMetricPageContext()Ljava/lang/String;

    .line 1481
    .line 1482
    .line 1483
    move-result-object v2

    .line 1484
    if-eqz v2, :cond_37

    .line 1485
    .line 1486
    const-string v1, "pageContext"

    .line 1487
    .line 1488
    invoke-static {v1, v2}, LF9/g;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 1489
    .line 1490
    .line 1491
    move-result-object v1

    .line 1492
    :cond_37
    const v2, 0x7f0a0a0e

    .line 1493
    .line 1494
    .line 1495
    invoke-static {v0, v2, v1}, LM9/p;->b(Landroid/content/Context;ILandroid/os/Bundle;)V

    .line 1496
    .line 1497
    .line 1498
    return-void

    .line 1499
    :cond_38
    move-object v2, v0

    .line 1500
    move-object v3, v6

    .line 1501
    move-object v0, v9

    .line 1502
    goto :goto_1d

    .line 1503
    :cond_39
    move v13, v2

    .line 1504
    move-object v2, v0

    .line 1505
    move-object v0, v9

    .line 1506
    move-object v9, v11

    .line 1507
    move v11, v13

    .line 1508
    move-object v13, v3

    .line 1509
    move-object v3, v6

    .line 1510
    const v1, 0x7f0a0299

    .line 1511
    .line 1512
    .line 1513
    invoke-static {v1, v0}, LF9/f;->b(ILjava/lang/String;)Landroid/os/Bundle;

    .line 1514
    .line 1515
    .line 1516
    move-result-object v1

    .line 1517
    const-string v4, "adamId"

    .line 1518
    .line 1519
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 1520
    .line 1521
    .line 1522
    move-result-object v6

    .line 1523
    invoke-virtual {v1, v4, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1524
    .line 1525
    .line 1526
    move-object v4, v8

    .line 1527
    check-cast v4, Lcom/apple/android/music/model/Concert;

    .line 1528
    .line 1529
    invoke-virtual {v4}, Lcom/apple/android/music/model/BaseContentItem;->getArtistId()Ljava/lang/String;

    .line 1530
    .line 1531
    .line 1532
    move-result-object v6

    .line 1533
    const-string v7, "artist"

    .line 1534
    .line 1535
    invoke-virtual {v1, v7, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1536
    .line 1537
    .line 1538
    if-eqz v13, :cond_3a

    .line 1539
    .line 1540
    const-string v6, "intent_key_recommendation_id"

    .line 1541
    .line 1542
    invoke-virtual {v1, v6, v13}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1543
    .line 1544
    .line 1545
    :cond_3a
    invoke-virtual {v1, v0, v14}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 1546
    .line 1547
    .line 1548
    move-result v0

    .line 1549
    invoke-static {v3, v0, v1}, LM9/p;->o(Landroid/view/View;ILandroid/os/Bundle;)V

    .line 1550
    .line 1551
    .line 1552
    instance-of v0, v8, Lcom/apple/android/music/model/Concert;

    .line 1553
    .line 1554
    if-eqz v0, :cond_50

    .line 1555
    .line 1556
    invoke-virtual {v4}, Lcom/apple/android/music/model/Concert;->getArtist()Lcom/apple/android/music/model/CollectionItemView;

    .line 1557
    .line 1558
    .line 1559
    move-result-object v0

    .line 1560
    if-eqz v0, :cond_50

    .line 1561
    .line 1562
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 1563
    .line 1564
    .line 1565
    move-result-object v0

    .line 1566
    invoke-virtual {v2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 1567
    .line 1568
    .line 1569
    move-result-object v1

    .line 1570
    invoke-virtual {v2, v8, v11, v5, v13}, Lcom/apple/android/music/common/r;->M(Lcom/apple/android/music/model/CollectionItemView;ILjava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 1571
    .line 1572
    .line 1573
    move-result-object v7

    .line 1574
    iget-object v10, v2, Lcom/apple/android/music/common/r;->f:Ljava/util/Map;

    .line 1575
    .line 1576
    move-object v5, v1

    .line 1577
    move-object v6, v8

    .line 1578
    move-object v8, v0

    .line 1579
    invoke-static/range {v5 .. v10}, Lcom/apple/android/music/metrics/b;->D(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/lang/String;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Ljava/util/Map;)V

    .line 1580
    .line 1581
    .line 1582
    return-void

    .line 1583
    :goto_1d
    invoke-virtual {v2}, Lcom/apple/android/music/common/r;->p0()Z

    .line 1584
    .line 1585
    .line 1586
    move-result v1

    .line 1587
    if-nez v1, :cond_3b

    .line 1588
    .line 1589
    new-instance v1, Ljava/util/HashMap;

    .line 1590
    .line 1591
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 1592
    .line 1593
    .line 1594
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getSocialProfileFollowStatus()Lcom/apple/android/music/model/SocialProfileStatus;

    .line 1595
    .line 1596
    .line 1597
    move-result-object v4

    .line 1598
    invoke-virtual {v4}, Lcom/apple/android/music/model/SocialProfileStatus;->toString()Ljava/lang/String;

    .line 1599
    .line 1600
    .line 1601
    move-result-object v4

    .line 1602
    invoke-virtual {v1, v12, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1603
    .line 1604
    .line 1605
    invoke-virtual {v2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 1606
    .line 1607
    .line 1608
    move-result-object v16

    .line 1609
    sget-object v17, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->circle:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 1610
    .line 1611
    sget-object v18, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 1612
    .line 1613
    const/16 v21, 0x0

    .line 1614
    .line 1615
    const/16 v19, 0x0

    .line 1616
    .line 1617
    const/16 v20, 0x0

    .line 1618
    .line 1619
    move-object/from16 v22, v1

    .line 1620
    .line 1621
    invoke-static/range {v16 .. v22}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 1622
    .line 1623
    .line 1624
    :cond_3b
    const v1, 0x7f0a0096

    .line 1625
    .line 1626
    .line 1627
    invoke-static {v1, v0}, LF9/f;->b(ILjava/lang/String;)Landroid/os/Bundle;

    .line 1628
    .line 1629
    .line 1630
    move-result-object v1

    .line 1631
    const-string v2, "key_profile_id"

    .line 1632
    .line 1633
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 1634
    .line 1635
    .line 1636
    move-result-object v4

    .line 1637
    invoke-virtual {v1, v2, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1638
    .line 1639
    .line 1640
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 1641
    .line 1642
    .line 1643
    move-result-object v2

    .line 1644
    invoke-virtual {v1, v15, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1645
    .line 1646
    .line 1647
    invoke-virtual {v1, v0, v14}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 1648
    .line 1649
    .line 1650
    move-result v0

    .line 1651
    invoke-static {v3, v0, v1}, LM9/p;->o(Landroid/view/View;ILandroid/os/Bundle;)V

    .line 1652
    .line 1653
    .line 1654
    return-void

    .line 1655
    :goto_1e
    invoke-virtual {v2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 1656
    .line 1657
    .line 1658
    move-result-object v0

    .line 1659
    const v1, 0x7f0a02cc

    .line 1660
    .line 1661
    .line 1662
    invoke-virtual {v2, v1, v3, v0, v8}, Lcom/apple/android/music/common/r;->D(ILandroid/view/View;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)LM9/s$a;

    .line 1663
    .line 1664
    .line 1665
    move-result-object v0

    .line 1666
    invoke-static {v3, v0}, Lcom/apple/android/music/common/r;->V(Landroid/view/View;LM9/s$a;)V

    .line 1667
    .line 1668
    .line 1669
    return-void

    .line 1670
    :cond_3c
    move-object v2, v0

    .line 1671
    move-object v3, v6

    .line 1672
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getPieceId()Ljava/lang/String;

    .line 1673
    .line 1674
    .line 1675
    move-result-object v0

    .line 1676
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1677
    .line 1678
    .line 1679
    move-result v0

    .line 1680
    if-nez v0, :cond_3d

    .line 1681
    .line 1682
    sget-object v0, Lja/c;->a:Lja/c;

    .line 1683
    .line 1684
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1685
    .line 1686
    .line 1687
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 1688
    .line 1689
    .line 1690
    move-result-object v0

    .line 1691
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 1692
    .line 1693
    sget-object v4, Lja/c;->S:LO2/e$a;

    .line 1694
    .line 1695
    invoke-virtual {v0, v4, v1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 1696
    .line 1697
    .line 1698
    invoke-virtual {v2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 1699
    .line 1700
    .line 1701
    move-result-object v0

    .line 1702
    invoke-static {v0}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->getInstance(Landroid/content/Context;)Lcom/apple/android/music/model/notifications/NotificationsDB;

    .line 1703
    .line 1704
    .line 1705
    move-result-object v0

    .line 1706
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getPieceId()Ljava/lang/String;

    .line 1707
    .line 1708
    .line 1709
    move-result-object v1

    .line 1710
    invoke-interface {v0, v1}, Lcom/apple/android/music/model/notifications/NotificationsDB;->setBannerSetClicked(Ljava/lang/String;)V

    .line 1711
    .line 1712
    .line 1713
    :cond_3d
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 1714
    .line 1715
    .line 1716
    move-result-object v0

    .line 1717
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1718
    .line 1719
    .line 1720
    move-result v0

    .line 1721
    if-nez v0, :cond_3e

    .line 1722
    .line 1723
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 1724
    .line 1725
    .line 1726
    invoke-static {}, Lcom/apple/android/music/utils/a$a;->a()Lcom/apple/android/music/utils/a;

    .line 1727
    .line 1728
    .line 1729
    move-result-object v0

    .line 1730
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 1731
    .line 1732
    .line 1733
    move-result-object v1

    .line 1734
    new-instance v4, Lcom/apple/android/music/common/r$a;

    .line 1735
    .line 1736
    invoke-direct {v4, v2, v3}, Lcom/apple/android/music/common/r$a;-><init>(Lcom/apple/android/music/common/r;Landroid/view/View;)V

    .line 1737
    .line 1738
    .line 1739
    invoke-virtual {v0, v1, v4}, Lcom/apple/android/music/utils/a;->c(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1740
    .line 1741
    .line 1742
    :cond_3e
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getReason()Ljava/lang/String;

    .line 1743
    .line 1744
    .line 1745
    move-result-object v0

    .line 1746
    sget-object v1, Lcom/apple/android/music/model/notifications/TemplateParameters$DisplayStyle;->WARNING:Lcom/apple/android/music/model/notifications/TemplateParameters$DisplayStyle;

    .line 1747
    .line 1748
    invoke-virtual {v1}, Lcom/apple/android/music/model/notifications/TemplateParameters$DisplayStyle;->getDisplayStyle()Ljava/lang/String;

    .line 1749
    .line 1750
    .line 1751
    move-result-object v1

    .line 1752
    if-ne v0, v1, :cond_3f

    .line 1753
    .line 1754
    const-string v0, "errorBanner"

    .line 1755
    .line 1756
    :goto_1f
    move-object v4, v0

    .line 1757
    goto :goto_20

    .line 1758
    :cond_3f
    const-string v0, "upsellBanner"

    .line 1759
    .line 1760
    goto :goto_1f

    .line 1761
    :goto_20
    new-instance v7, Ljava/util/HashMap;

    .line 1762
    .line 1763
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 1764
    .line 1765
    .line 1766
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getDescription()Ljava/lang/String;

    .line 1767
    .line 1768
    .line 1769
    move-result-object v0

    .line 1770
    invoke-virtual {v7, v12, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1771
    .line 1772
    .line 1773
    invoke-virtual {v2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 1774
    .line 1775
    .line 1776
    move-result-object v1

    .line 1777
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->banner:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 1778
    .line 1779
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 1780
    .line 1781
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 1782
    .line 1783
    .line 1784
    move-result-object v5

    .line 1785
    const/4 v6, 0x0

    .line 1786
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 1787
    .line 1788
    .line 1789
    return-void

    .line 1790
    :cond_40
    move-object v13, v3

    .line 1791
    move-object v3, v6

    .line 1792
    move-object v9, v11

    .line 1793
    move v11, v2

    .line 1794
    move-object v2, v0

    .line 1795
    const/4 v6, 0x0

    .line 1796
    goto/16 :goto_23

    .line 1797
    .line 1798
    :goto_21
    iget-object v0, v2, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 1799
    .line 1800
    if-nez v0, :cond_50

    .line 1801
    .line 1802
    invoke-virtual {v2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 1803
    .line 1804
    .line 1805
    invoke-static {v8}, Lcom/apple/android/music/common/r;->h0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 1806
    .line 1807
    .line 1808
    invoke-virtual {v2, v3}, Lcom/apple/android/music/common/r;->B(Landroid/view/View;)[Landroid/util/Pair;

    .line 1809
    .line 1810
    .line 1811
    move-result-object v10

    .line 1812
    iget-object v0, v2, Lcom/apple/android/music/common/r;->a:LZ6/f;

    .line 1813
    .line 1814
    if-eqz v0, :cond_43

    .line 1815
    .line 1816
    invoke-interface {v0}, LZ6/f;->getItemCount()I

    .line 1817
    .line 1818
    .line 1819
    move-result v0

    .line 1820
    if-ge v0, v4, :cond_41

    .line 1821
    .line 1822
    goto :goto_22

    .line 1823
    :cond_41
    if-eqz v10, :cond_42

    .line 1824
    .line 1825
    array-length v0, v10

    .line 1826
    if-lez v0, :cond_42

    .line 1827
    .line 1828
    iget-object v0, v2, Lcom/apple/android/music/common/r;->a:LZ6/f;

    .line 1829
    .line 1830
    invoke-virtual {v2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 1831
    .line 1832
    .line 1833
    move-result-object v7

    .line 1834
    invoke-virtual {v2, v8, v11, v5, v13}, Lcom/apple/android/music/common/r;->M(Lcom/apple/android/music/model/CollectionItemView;ILjava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 1835
    .line 1836
    .line 1837
    move-result-object v9

    .line 1838
    move-object v5, v0

    .line 1839
    move-object v6, v8

    .line 1840
    move-object v8, v13

    .line 1841
    invoke-static/range {v5 .. v10}, Lcom/apple/android/music/player/L0;->v(LZ6/f;Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;Ljava/lang/String;Ljava/util/List;[Landroid/util/Pair;)V

    .line 1842
    .line 1843
    .line 1844
    return-void

    .line 1845
    :cond_42
    move-object v6, v13

    .line 1846
    iget-object v0, v2, Lcom/apple/android/music/common/r;->a:LZ6/f;

    .line 1847
    .line 1848
    invoke-virtual {v2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 1849
    .line 1850
    .line 1851
    move-result-object v7

    .line 1852
    invoke-virtual {v2, v8, v11, v5, v6}, Lcom/apple/android/music/common/r;->M(Lcom/apple/android/music/model/CollectionItemView;ILjava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 1853
    .line 1854
    .line 1855
    move-result-object v9

    .line 1856
    const/4 v1, 0x0

    .line 1857
    new-array v10, v1, [Landroid/util/Pair;

    .line 1858
    .line 1859
    move-object v5, v8

    .line 1860
    move-object v8, v6

    .line 1861
    move-object v6, v5

    .line 1862
    move-object v5, v0

    .line 1863
    invoke-static/range {v5 .. v10}, Lcom/apple/android/music/player/L0;->v(LZ6/f;Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;Ljava/lang/String;Ljava/util/List;[Landroid/util/Pair;)V

    .line 1864
    .line 1865
    .line 1866
    return-void

    .line 1867
    :cond_43
    :goto_22
    if-eqz v13, :cond_44

    .line 1868
    .line 1869
    invoke-interface {v8, v13}, Lcom/apple/android/music/model/CollectionItemView;->setRecommendationId(Ljava/lang/String;)V

    .line 1870
    .line 1871
    .line 1872
    :cond_44
    if-eqz v10, :cond_45

    .line 1873
    .line 1874
    array-length v0, v10

    .line 1875
    if-lez v0, :cond_45

    .line 1876
    .line 1877
    invoke-virtual {v2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 1878
    .line 1879
    .line 1880
    move-result-object v0

    .line 1881
    invoke-virtual {v2}, Lcom/apple/android/music/common/r;->p0()Z

    .line 1882
    .line 1883
    .line 1884
    move-result v1

    .line 1885
    invoke-virtual {v2, v8, v11, v5, v13}, Lcom/apple/android/music/common/r;->M(Lcom/apple/android/music/model/CollectionItemView;ILjava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 1886
    .line 1887
    .line 1888
    move-result-object v2

    .line 1889
    invoke-static {v8, v0, v1, v2, v10}, Lcom/apple/android/music/player/L0;->t(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;ZLjava/util/List;[Landroid/util/Pair;)V

    .line 1890
    .line 1891
    .line 1892
    return-void

    .line 1893
    :cond_45
    invoke-virtual {v2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 1894
    .line 1895
    .line 1896
    move-result-object v0

    .line 1897
    invoke-virtual {v2}, Lcom/apple/android/music/common/r;->p0()Z

    .line 1898
    .line 1899
    .line 1900
    move-result v1

    .line 1901
    invoke-virtual {v2, v8, v11, v5, v13}, Lcom/apple/android/music/common/r;->M(Lcom/apple/android/music/model/CollectionItemView;ILjava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 1902
    .line 1903
    .line 1904
    move-result-object v2

    .line 1905
    const/4 v6, 0x0

    .line 1906
    new-array v3, v6, [Landroid/util/Pair;

    .line 1907
    .line 1908
    invoke-static {v8, v0, v1, v2, v3}, Lcom/apple/android/music/player/L0;->t(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;ZLjava/util/List;[Landroid/util/Pair;)V

    .line 1909
    .line 1910
    .line 1911
    return-void

    .line 1912
    :cond_46
    move-object v13, v3

    .line 1913
    move-object v3, v6

    .line 1914
    move-object v9, v11

    .line 1915
    const/4 v6, 0x0

    .line 1916
    move v11, v2

    .line 1917
    move-object v2, v0

    .line 1918
    :goto_23
    invoke-virtual {v2}, Lcom/apple/android/music/common/r;->p0()Z

    .line 1919
    .line 1920
    .line 1921
    move-result v0

    .line 1922
    if-nez v0, :cond_49

    .line 1923
    .line 1924
    invoke-virtual {v2, v3}, Lcom/apple/android/music/common/r;->B(Landroid/view/View;)[Landroid/util/Pair;

    .line 1925
    .line 1926
    .line 1927
    move-result-object v0

    .line 1928
    if-eqz v0, :cond_48

    .line 1929
    .line 1930
    array-length v7, v0

    .line 1931
    if-lez v7, :cond_48

    .line 1932
    .line 1933
    new-instance v1, Ljava/util/HashMap;

    .line 1934
    .line 1935
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 1936
    .line 1937
    .line 1938
    array-length v7, v0

    .line 1939
    :goto_24
    if-ge v6, v7, :cond_48

    .line 1940
    .line 1941
    aget-object v10, v0, v6

    .line 1942
    .line 1943
    if-eqz v10, :cond_47

    .line 1944
    .line 1945
    iget-object v12, v10, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 1946
    .line 1947
    check-cast v12, Ljava/lang/String;

    .line 1948
    .line 1949
    iget-object v10, v10, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 1950
    .line 1951
    invoke-virtual {v1, v12, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1952
    .line 1953
    .line 1954
    :cond_47
    add-int/2addr v6, v4

    .line 1955
    goto :goto_24

    .line 1956
    :cond_48
    move-object v10, v1

    .line 1957
    invoke-virtual {v2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 1958
    .line 1959
    .line 1960
    move-result-object v0

    .line 1961
    invoke-virtual {v2, v8, v11, v5, v13}, Lcom/apple/android/music/common/r;->M(Lcom/apple/android/music/model/CollectionItemView;ILjava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 1962
    .line 1963
    .line 1964
    move-result-object v7

    .line 1965
    sget-object v1, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 1966
    .line 1967
    move-object v6, v8

    .line 1968
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 1969
    .line 1970
    .line 1971
    move-result-object v8

    .line 1972
    move-object v5, v0

    .line 1973
    invoke-static/range {v5 .. v10}, Lcom/apple/android/music/metrics/b;->D(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/lang/String;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Ljava/util/Map;)V

    .line 1974
    .line 1975
    .line 1976
    move-object v8, v6

    .line 1977
    :cond_49
    if-eqz v13, :cond_4a

    .line 1978
    .line 1979
    invoke-interface {v8, v13}, Lcom/apple/android/music/model/CollectionItemView;->setRecommendationId(Ljava/lang/String;)V

    .line 1980
    .line 1981
    .line 1982
    :cond_4a
    invoke-virtual {v2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 1983
    .line 1984
    .line 1985
    move-result-object v0

    .line 1986
    const v1, 0x7f0a09e4

    .line 1987
    .line 1988
    .line 1989
    invoke-virtual {v2, v1, v3, v0, v8}, Lcom/apple/android/music/common/r;->D(ILandroid/view/View;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)LM9/s$a;

    .line 1990
    .line 1991
    .line 1992
    move-result-object v0

    .line 1993
    invoke-static {v3, v0}, Lcom/apple/android/music/common/r;->V(Landroid/view/View;LM9/s$a;)V

    .line 1994
    .line 1995
    .line 1996
    return-void

    .line 1997
    :cond_4b
    move-object v13, v3

    .line 1998
    move-object v3, v6

    .line 1999
    move-object v9, v11

    .line 2000
    move v11, v2

    .line 2001
    move-object v2, v0

    .line 2002
    :cond_4c
    invoke-virtual {v2}, Lcom/apple/android/music/common/r;->p0()Z

    .line 2003
    .line 2004
    .line 2005
    move-result v0

    .line 2006
    if-nez v0, :cond_4d

    .line 2007
    .line 2008
    invoke-virtual {v2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 2009
    .line 2010
    .line 2011
    move-result-object v0

    .line 2012
    invoke-virtual {v2, v8, v11, v5, v13}, Lcom/apple/android/music/common/r;->M(Lcom/apple/android/music/model/CollectionItemView;ILjava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 2013
    .line 2014
    .line 2015
    move-result-object v7

    .line 2016
    iget-object v10, v2, Lcom/apple/android/music/common/r;->f:Ljava/util/Map;

    .line 2017
    .line 2018
    sget-object v1, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 2019
    .line 2020
    move-object v6, v8

    .line 2021
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 2022
    .line 2023
    .line 2024
    move-result-object v8

    .line 2025
    move-object v5, v0

    .line 2026
    invoke-static/range {v5 .. v10}, Lcom/apple/android/music/metrics/b;->D(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/lang/String;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Ljava/util/Map;)V

    .line 2027
    .line 2028
    .line 2029
    move-object v8, v6

    .line 2030
    :cond_4d
    instance-of v0, v8, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 2031
    .line 2032
    if-eqz v0, :cond_4e

    .line 2033
    .line 2034
    invoke-virtual {v2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 2035
    .line 2036
    .line 2037
    move-result-object v0

    .line 2038
    move-object v1, v8

    .line 2039
    check-cast v1, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 2040
    .line 2041
    invoke-static {v0}, LM9/p;->j(Landroid/content/Context;)Landroidx/fragment/app/o;

    .line 2042
    .line 2043
    .line 2044
    move-result-object v0

    .line 2045
    instance-of v4, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;

    .line 2046
    .line 2047
    if-eqz v4, :cond_4e

    .line 2048
    .line 2049
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;

    .line 2050
    .line 2051
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 2052
    .line 2053
    .line 2054
    move-result-object v0

    .line 2055
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getId()Ljava/lang/String;

    .line 2056
    .line 2057
    .line 2058
    move-result-object v0

    .line 2059
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 2060
    .line 2061
    .line 2062
    move-result-object v1

    .line 2063
    if-eqz v0, :cond_4e

    .line 2064
    .line 2065
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2066
    .line 2067
    .line 2068
    move-result v0

    .line 2069
    if-eqz v0, :cond_4e

    .line 2070
    .line 2071
    goto :goto_25

    .line 2072
    :cond_4e
    if-eqz v13, :cond_4f

    .line 2073
    .line 2074
    invoke-interface {v8, v13}, Lcom/apple/android/music/model/CollectionItemView;->setRecommendationId(Ljava/lang/String;)V

    .line 2075
    .line 2076
    .line 2077
    :cond_4f
    invoke-virtual {v2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 2078
    .line 2079
    .line 2080
    move-result-object v0

    .line 2081
    invoke-virtual {v2, v11, v3, v0, v8}, Lcom/apple/android/music/common/r;->H(ILandroid/view/View;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)LM9/s$a;

    .line 2082
    .line 2083
    .line 2084
    move-result-object v0

    .line 2085
    invoke-static {v3, v0}, Lcom/apple/android/music/common/r;->V(Landroid/view/View;LM9/s$a;)V

    .line 2086
    .line 2087
    .line 2088
    :cond_50
    :goto_25
    return-void

    .line 2089
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_2
        :pswitch_2
        :pswitch_a
        :pswitch_9
        :pswitch_a
        :pswitch_8
        :pswitch_7
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
    .end packed-switch

    .line 2090
    .line 2091
    .line 2092
    .line 2093
    .line 2094
    .line 2095
    .line 2096
    .line 2097
    .line 2098
    .line 2099
    .line 2100
    .line 2101
    .line 2102
    .line 2103
    .line 2104
    .line 2105
    .line 2106
    .line 2107
    .line 2108
    .line 2109
    .line 2110
    .line 2111
    .line 2112
    .line 2113
    .line 2114
    .line 2115
    .line 2116
    .line 2117
    .line 2118
    .line 2119
    :pswitch_data_1
    .packed-switch 0xe
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public b(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p2, p1, v0}, Lcom/apple/android/music/common/r;->c0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;Ljava/lang/Integer;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final b0(Lcom/apple/android/music/model/CollectionItemView;ILcom/apple/android/music/common/actionsheet/J;)Z
    .locals 6

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/model/ItemWrapper;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/apple/android/music/model/ItemWrapper;

    .line 6
    .line 7
    invoke-interface {p1}, Lcom/apple/android/music/model/ItemWrapper;->getSourceItem()Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :cond_0
    move-object v2, p1

    .line 12
    if-eqz v2, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0, v2}, Lcom/apple/android/music/common/r;->o0(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    iget-object p1, p0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 27
    .line 28
    if-nez p1, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    iget-object v3, p0, Lcom/apple/android/music/common/r;->j:Lcom/apple/android/music/model/BaseContentItem;

    .line 35
    .line 36
    move-object v0, p0

    .line 37
    move v4, p2

    .line 38
    move-object v5, p3

    .line 39
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/common/r;->s0(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;ILcom/apple/android/music/common/actionsheet/J;)V

    .line 40
    .line 41
    .line 42
    const/4 p0, 0x1

    .line 43
    return p0

    .line 44
    :cond_1
    const/4 p0, 0x0

    .line 45
    return p0
.end method

.method public c()Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final c0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;Ljava/lang/Integer;)V
    .locals 5

    .line 1
    if-eqz p1, :cond_5

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x1

    .line 9
    if-eq v0, v2, :cond_1

    .line 10
    .line 11
    const/4 v3, 0x2

    .line 12
    if-eq v0, v3, :cond_1

    .line 13
    .line 14
    const/16 v3, 0x9

    .line 15
    .line 16
    if-eq v0, v3, :cond_0

    .line 17
    .line 18
    const/16 v3, 0xe

    .line 19
    .line 20
    if-eq v0, v3, :cond_1

    .line 21
    .line 22
    const/16 v3, 0x1b

    .line 23
    .line 24
    if-eq v0, v3, :cond_1

    .line 25
    .line 26
    const/16 v3, 0x24

    .line 27
    .line 28
    if-eq v0, v3, :cond_1

    .line 29
    .line 30
    const/16 v3, 0x2a

    .line 31
    .line 32
    if-eq v0, v3, :cond_1

    .line 33
    .line 34
    const/16 v3, 0x1e

    .line 35
    .line 36
    if-eq v0, v3, :cond_1

    .line 37
    .line 38
    const/16 v3, 0x1f

    .line 39
    .line 40
    if-eq v0, v3, :cond_1

    .line 41
    .line 42
    sget-object p2, LF9/a;->h:LF9/a;

    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-static {p2, p0, p1}, Lcom/apple/android/music/player/L0;->q(LF9/a;Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    sget-object p2, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 57
    .line 58
    const-string p2, "context"

    .line 59
    .line 60
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-static {p0, p1, v1}, Lcom/apple/android/music/player/L0;->G(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 68
    .line 69
    .line 70
    invoke-static {p1}, Lcom/apple/android/music/common/r;->h0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 71
    .line 72
    .line 73
    const v0, 0x7f0a0783

    .line 74
    .line 75
    .line 76
    invoke-virtual {p2, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    const/4 v0, 0x0

    .line 81
    if-eqz p2, :cond_2

    .line 82
    .line 83
    new-array v2, v2, [Landroid/util/Pair;

    .line 84
    .line 85
    new-instance v3, Landroid/util/Pair;

    .line 86
    .line 87
    const-string v4, "kind"

    .line 88
    .line 89
    invoke-direct {v3, v4, p2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    aput-object v3, v2, v1

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_2
    move-object v2, v0

    .line 96
    :goto_0
    if-eqz p3, :cond_3

    .line 97
    .line 98
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 99
    .line 100
    .line 101
    move-result p2

    .line 102
    invoke-virtual {p0, p2, p1}, Lcom/apple/android/music/common/r;->L(ILcom/apple/android/music/model/CollectionItemView;)Ljava/util/ArrayList;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    :cond_3
    if-eqz v2, :cond_4

    .line 107
    .line 108
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->p0()Z

    .line 113
    .line 114
    .line 115
    move-result p0

    .line 116
    invoke-static {p1, p2, p0, v0, v2}, Lcom/apple/android/music/player/L0;->t(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;ZLjava/util/List;[Landroid/util/Pair;)V

    .line 117
    .line 118
    .line 119
    return-void

    .line 120
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 121
    .line 122
    .line 123
    move-result-object p2

    .line 124
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->p0()Z

    .line 125
    .line 126
    .line 127
    move-result p0

    .line 128
    new-array p3, v1, [Landroid/util/Pair;

    .line 129
    .line 130
    invoke-static {p1, p2, p0, v0, p3}, Lcom/apple/android/music/player/L0;->t(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;ZLjava/util/List;[Landroid/util/Pair;)V

    .line 131
    .line 132
    .line 133
    :cond_5
    return-void
.end method

.method public final d(I)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/common/r;->a:LZ6/f;

    .line 7
    .line 8
    invoke-interface {v0, p1}, LZ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    instance-of v0, p1, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 13
    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    move-object v0, p1

    .line 17
    check-cast v0, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/android/music/model/BasePlaybackItem;->getPlaybackEndpointType()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/4 v2, 0x2

    .line 24
    const/4 v3, 0x0

    .line 25
    if-eq v0, v2, :cond_1

    .line 26
    .line 27
    if-ne v0, v1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move v0, v3

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    :goto_0
    move v0, v1

    .line 33
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 34
    .line 35
    invoke-interface {p0}, LJ9/a;->C()Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    if-eqz p0, :cond_2

    .line 40
    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    return v3

    .line 47
    :cond_2
    return v1
.end method

.method public final d0(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-static {v1, p1}, Lcom/apple/android/music/metrics/b;->Q(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget-object p0, p0, Lcom/apple/android/music/common/r;->x:LF9/a;

    .line 18
    .line 19
    sget-object v2, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 20
    .line 21
    const-string v2, "context"

    .line 22
    .line 23
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const/4 v2, 0x2

    .line 27
    invoke-static {p1, v1, p0, v2, v0}, Lcom/apple/android/music/player/L0;->C(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;LF9/a;ILcom/apple/android/music/player/a1;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public e(Landroid/widget/CompoundButton;ZLcom/apple/android/music/model/CollectionItemView;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final e0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 7

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-virtual {p2, v0, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 11
    .line 12
    .line 13
    move-result-object v4

    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p1, v2}, Lcom/apple/android/music/metrics/b;->Q(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    iget-object v5, p0, Lcom/apple/android/music/common/r;->x:LF9/a;

    .line 26
    .line 27
    sget-object p0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 28
    .line 29
    const-string p0, "container"

    .line 30
    .line 31
    invoke-static {v4, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const-string p0, "context"

    .line 35
    .line 36
    invoke-static {v3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    sget-object p0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 40
    .line 41
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    invoke-static {v2}, Lcom/apple/android/music/player/L0;->i(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    if-nez p0, :cond_1

    .line 49
    .line 50
    return-void

    .line 51
    :cond_1
    invoke-static {v0, v2}, Lcom/apple/android/music/player/L0;->e(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    if-nez p0, :cond_2

    .line 56
    .line 57
    return-void

    .line 58
    :cond_2
    invoke-static {v3}, Lcom/apple/android/music/player/L0;->O(Landroid/content/Context;)LNj/G;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    new-instance v1, Lcom/apple/android/music/player/S0;

    .line 63
    .line 64
    const/4 v6, 0x0

    .line 65
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/player/S0;-><init>(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;LF9/a;Lkotlin/coroutines/Continuation;)V

    .line 66
    .line 67
    .line 68
    const/4 p1, 0x3

    .line 69
    invoke-static {p0, v0, v0, v1, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public final f(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1, p2}, Lcom/apple/android/music/common/r;->s(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final f0(Lcom/apple/android/music/model/BaseShow;Lcom/apple/android/music/common/activity/BaseActivity;Landroid/view/View;)V
    .locals 1

    .line 1
    const v0, 0x7f0a06c8

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0, p3, p2, p1}, Lcom/apple/android/music/common/r;->D(ILandroid/view/View;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)LM9/s$a;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    iget-object p0, p0, LM9/s$a;->a:Landroid/os/Bundle;

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    const-string v0, "intent_key_library_detail_title"

    .line 15
    .line 16
    invoke-virtual {p0, v0, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string p2, "intent_key_show_albums"

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    invoke-virtual {p0, p2, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 23
    .line 24
    .line 25
    const-string p2, "intent_key_show_albums_for_type"

    .line 26
    .line 27
    const/16 v0, 0x1a

    .line 28
    .line 29
    invoke-virtual {p0, p2, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 30
    .line 31
    .line 32
    instance-of p2, p1, Lcom/apple/android/music/model/TvSeason;

    .line 33
    .line 34
    if-eqz p2, :cond_0

    .line 35
    .line 36
    const-string p2, "intent_key_library_see_more_title"

    .line 37
    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getArtistName()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p0, p2, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    :cond_0
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->SHOWS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 46
    .line 47
    invoke-virtual {p1}, Lcom/apple/android/music/library/model/LibrarySections;->getPosition()I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    const-string p2, "intent_key_library_detail_pagetype_position"

    .line 52
    .line 53
    invoke-virtual {p0, p2, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 54
    .line 55
    .line 56
    const-string p1, "intent_destination_id"

    .line 57
    .line 58
    const p2, 0x7f0a02f3

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, p1, p2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    invoke-static {p3, p1, p0}, LM9/p;->o(Landroid/view/View;ILandroid/os/Bundle;)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public final g0(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/common/activity/BaseActivity;ZLandroid/view/View;)V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 2
    .line 3
    invoke-direct {v0, p3}, Lcom/apple/android/music/library/model/LibraryQueryHelper;-><init>(Z)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 7
    .line 8
    .line 9
    move-result-wide v1

    .line 10
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getShowSeasons(J)Lzh/m;

    .line 11
    .line 12
    .line 13
    move-result-object p3

    .line 14
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p3, v0}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 19
    .line 20
    .line 21
    move-result-object p3

    .line 22
    new-instance v0, Landroidx/fragment/app/f;

    .line 23
    .line 24
    invoke-direct {v0, p0, p2, p4, p1}, Landroidx/fragment/app/f;-><init>(Lcom/apple/android/music/common/r;Lcom/apple/android/music/common/activity/BaseActivity;Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 25
    .line 26
    .line 27
    invoke-static {}, LF9/o;->e()LDh/e;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {p3, v0, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public h(Landroid/view/View;)V
    .locals 8

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0a0a6b

    .line 6
    .line 7
    .line 8
    if-ne p1, v0, :cond_3

    .line 9
    .line 10
    invoke-static {}, Lja/c;->e()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    invoke-static {}, Lja/a1;->b()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-lez v0, :cond_0

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    :goto_0
    if-nez p1, :cond_2

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    new-instance v0, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;

    .line 33
    .line 34
    const-string v1, "subscribe"

    .line 35
    .line 36
    const-string v2, ""

    .line 37
    .line 38
    const-string v3, "banner"

    .line 39
    .line 40
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, v0}, Llh/b;->f(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    :goto_1
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    new-instance v0, Lcom/apple/android/music/commerce/events/ShowStorePageEvent;

    .line 52
    .line 53
    invoke-direct {v0}, Lcom/apple/android/music/commerce/events/ShowStorePageEvent;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, v0}, Llh/b;->f(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->headerItem:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 64
    .line 65
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 66
    .line 67
    const-string v4, "FUSE.UpsellBanner.Subscribe"

    .line 68
    .line 69
    const/4 v5, 0x0

    .line 70
    const/4 v6, 0x0

    .line 71
    const/4 v7, 0x0

    .line 72
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 73
    .line 74
    .line 75
    :cond_3
    return-void
.end method

.method public i0(LZ6/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/r;->a:LZ6/f;

    .line 2
    .line 3
    return-void
.end method

.method public final j0(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Ljava/lang/String;)V
    .locals 7

    .line 1
    invoke-static {p2}, Lcom/apple/android/music/common/r;->O(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_3

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v2, 0x3

    .line 20
    if-eq v0, v2, :cond_2

    .line 21
    .line 22
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    const/4 v2, 0x4

    .line 27
    if-eq v0, v2, :cond_2

    .line 28
    .line 29
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eq v0, v1, :cond_2

    .line 34
    .line 35
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    const/16 v1, 0x24

    .line 40
    .line 41
    if-ne v0, v1, :cond_1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    invoke-static {p2}, Lcom/apple/android/music/common/r;->J(Lcom/apple/android/music/model/CollectionItemView;)LKh/n;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    new-instance v0, Lcom/apple/android/music/common/l;

    .line 49
    .line 50
    invoke-direct {v0, p0, p3, p1, p4}, Lcom/apple/android/music/common/l;-><init>(Lcom/apple/android/music/common/r;Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    sget-object p0, LFh/a;->e:LFh/a$j;

    .line 54
    .line 55
    invoke-virtual {p2, v0, p0}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_2
    :goto_0
    new-instance p1, Lcom/apple/android/music/common/actionsheet/U;

    .line 60
    .line 61
    invoke-direct {p1}, Lcom/apple/android/music/common/actionsheet/U;-><init>()V

    .line 62
    .line 63
    .line 64
    new-instance p4, Landroid/os/Bundle;

    .line 65
    .line 66
    invoke-direct {p4}, Landroid/os/Bundle;-><init>()V

    .line 67
    .line 68
    .line 69
    const-string v0, "BUNDLE_KEY_ITEM"

    .line 70
    .line 71
    invoke-virtual {p4, v0, p2}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 72
    .line 73
    .line 74
    const-string p2, "BUNDLE_KEY_TITLE"

    .line 75
    .line 76
    invoke-virtual {p4, p2, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1, p4}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->I()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    const-string p2, "ShareSheet"

    .line 91
    .line 92
    invoke-virtual {p1, p0, p2}, Landroidx/fragment/app/DialogFragment;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :cond_3
    :goto_1
    invoke-static {p1, p2, v1}, LW7/c;->a(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Z)Lzh/g;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    new-instance v1, Lcom/apple/android/music/common/j;

    .line 101
    .line 102
    move-object v2, p0

    .line 103
    move-object v4, p1

    .line 104
    move-object v3, p2

    .line 105
    move-object v5, p3

    .line 106
    move-object v6, p4

    .line 107
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/common/j;-><init>(Lcom/apple/android/music/common/r;Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    new-instance p0, Lcom/apple/android/music/common/D0;

    .line 111
    .line 112
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    invoke-virtual {v0, v1, p0}, Lzh/g;->a(LDh/e;LDh/e;)LJh/b;

    .line 120
    .line 121
    .line 122
    return-void
.end method

.method public final k(ILcom/apple/android/music/model/CollectionItemView;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/r;->g:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/apple/android/music/common/R0$a;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-interface {v0, p1, p2}, Lcom/apple/android/music/common/R0$a;->k(ILcom/apple/android/music/model/CollectionItemView;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    return-void
.end method

.method public final k0(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;ILandroid/os/Bundle;)V
    .locals 1

    .line 1
    sget-object v0, LQb/a;->a:LQb/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, LQb/a;->h()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    instance-of v0, p2, Lcom/apple/android/music/model/PlaybackItem;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    move-object v0, p2

    .line 17
    check-cast v0, Lcom/apple/android/music/model/PlaybackItem;

    .line 18
    .line 19
    invoke-interface {v0}, Lcom/apple/android/music/model/PlaybackItem;->hasLyrics()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    new-instance p1, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

    .line 26
    .line 27
    invoke-direct {p1}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;-><init>()V

    .line 28
    .line 29
    .line 30
    new-instance v0, Landroid/os/Bundle;

    .line 31
    .line 32
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 33
    .line 34
    .line 35
    if-eqz p4, :cond_0

    .line 36
    .line 37
    invoke-virtual {v0, p4}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    const-string p4, "BUNDLE_KEY_ITEM"

    .line 41
    .line 42
    invoke-virtual {v0, p4, p2}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 43
    .line 44
    .line 45
    const-string p2, "BUNDLE_INITIAL_SELECTED_LINE"

    .line 46
    .line 47
    invoke-virtual {v0, p2, p3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v0}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->I()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    const-class p2, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

    .line 62
    .line 63
    invoke-virtual {p2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    invoke-virtual {p1, p0, p2}, Landroidx/fragment/app/DialogFragment;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_1
    :try_start_0
    invoke-static {p2}, Lcom/apple/android/music/common/r;->J(Lcom/apple/android/music/model/CollectionItemView;)LKh/n;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    new-instance p3, Landroidx/fragment/app/e;

    .line 76
    .line 77
    invoke-direct {p3, p0, p1}, Landroidx/fragment/app/e;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    sget-object p0, LFh/a;->e:LFh/a$j;

    .line 81
    .line 82
    invoke-virtual {p2, p3, p0}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :catch_0
    new-instance p0, Landroidx/appcompat/app/d$a;

    .line 87
    .line 88
    invoke-direct {p0, p1}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;)V

    .line 89
    .line 90
    .line 91
    const p1, 0x7f140b6a

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/d$a;->a(I)V

    .line 95
    .line 96
    .line 97
    const p1, 0x7f1407a7

    .line 98
    .line 99
    .line 100
    const/4 p2, 0x0

    .line 101
    invoke-virtual {p0, p1, p2}, Landroidx/appcompat/app/d$a;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    invoke-virtual {p0}, Landroidx/appcompat/app/d$a;->d()Landroidx/appcompat/app/d;

    .line 106
    .line 107
    .line 108
    return-void
.end method

.method public final l(Lcom/apple/android/music/common/R0$a;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/r;->g:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/common/r;->g:Ljava/util/ArrayList;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/r;->g:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public l0()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public m(I)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/common/r;->a:LZ6/f;

    .line 6
    .line 7
    invoke-interface {v0, p1}, LZ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object v0, p0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 22
    .line 23
    .line 24
    move-result-wide v0

    .line 25
    const-wide/16 v2, 0x0

    .line 26
    .line 27
    cmp-long v0, v0, v2

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 32
    .line 33
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-interface {p0, v0}, LJ9/a;->o(Ljava/lang/String;)Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    return p0

    .line 48
    :cond_1
    const/4 p0, 0x0

    .line 49
    return p0
.end method

.method public m0(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)Z
    .locals 0

    .line 1
    invoke-static {p1}, LM9/p;->k(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-nez p0, :cond_2

    .line 12
    .line 13
    :cond_0
    instance-of p0, p2, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 14
    .line 15
    if-eqz p0, :cond_1

    .line 16
    .line 17
    move-object p0, p2

    .line 18
    check-cast p0, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isOwner()Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-nez p0, :cond_2

    .line 25
    .line 26
    :cond_1
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-eqz p0, :cond_3

    .line 31
    .line 32
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    if-eqz p0, :cond_2

    .line 37
    .line 38
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    const-string p1, "0"

    .line 43
    .line 44
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    if-eqz p0, :cond_3

    .line 49
    .line 50
    :cond_2
    const/4 p0, 0x1

    .line 51
    return p0

    .line 52
    :cond_3
    const/4 p0, 0x0

    .line 53
    return p0
.end method

.method public n(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 11

    .line 1
    instance-of p2, p3, Lab/d;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    new-instance p2, Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    move-object v0, p3

    .line 11
    check-cast v0, Lab/d;

    .line 12
    .line 13
    invoke-virtual {v0}, Lab/d;->getLabel()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "title"

    .line 18
    .line 19
    invoke-virtual {p2, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 27
    .line 28
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->DISMISS:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 29
    .line 30
    move-object p2, p3

    .line 31
    check-cast p2, Lab/d;

    .line 32
    .line 33
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    const/4 v8, 0x0

    .line 37
    const/4 v9, 0x0

    .line 38
    const-string v5, "DismissX"

    .line 39
    .line 40
    const/4 v6, 0x0

    .line 41
    const/4 v7, 0x0

    .line 42
    const/4 v10, 0x0

    .line 43
    invoke-static/range {v2 .. v10}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/r;->g:Ljava/util/ArrayList;

    .line 47
    .line 48
    if-eqz p0, :cond_1

    .line 49
    .line 50
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 55
    .line 56
    .line 57
    move-result p2

    .line 58
    if-eqz p2, :cond_1

    .line 59
    .line 60
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    check-cast p2, Lcom/apple/android/music/common/R0$a;

    .line 65
    .line 66
    invoke-interface {p2, p1, p3}, Lcom/apple/android/music/common/R0$a;->k(ILcom/apple/android/music/model/CollectionItemView;)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_1
    return-void
.end method

.method public n0(Lcom/apple/android/music/model/CollectionItemView;)Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_2

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-nez p0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    const/4 p1, 0x3

    .line 25
    const/4 v0, 0x1

    .line 26
    if-eq p0, p1, :cond_1

    .line 27
    .line 28
    const/4 p1, 0x4

    .line 29
    if-eq p0, p1, :cond_1

    .line 30
    .line 31
    if-eq p0, v0, :cond_1

    .line 32
    .line 33
    const/16 p1, 0x24

    .line 34
    .line 35
    if-eq p0, p1, :cond_1

    .line 36
    .line 37
    const/4 p1, 0x2

    .line 38
    if-eq p0, p1, :cond_1

    .line 39
    .line 40
    const/16 p1, 0x1b

    .line 41
    .line 42
    if-eq p0, p1, :cond_1

    .line 43
    .line 44
    const/16 p1, 0x1e

    .line 45
    .line 46
    if-eq p0, p1, :cond_1

    .line 47
    .line 48
    const/4 p1, 0x5

    .line 49
    if-ne p0, p1, :cond_2

    .line 50
    .line 51
    :cond_1
    return v0

    .line 52
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 53
    return p0
.end method

.method public o(ILcom/apple/android/music/model/CollectionItemView;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/r;->g:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/apple/android/music/common/R0$a;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-interface {v0, p1, p2}, Lcom/apple/android/music/common/R0$a;->o(ILcom/apple/android/music/model/CollectionItemView;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    return-void
.end method

.method public final o0(Lcom/apple/android/music/model/CollectionItemView;)Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    const/16 v0, 0xe

    .line 11
    .line 12
    if-eq p0, v0, :cond_1

    .line 13
    .line 14
    const/16 v0, 0x1e

    .line 15
    .line 16
    if-eq p0, v0, :cond_1

    .line 17
    .line 18
    const/16 v0, 0x21

    .line 19
    .line 20
    if-eq p0, v0, :cond_1

    .line 21
    .line 22
    const/16 v0, 0x2a

    .line 23
    .line 24
    if-eq p0, v0, :cond_1

    .line 25
    .line 26
    const/16 v0, 0x2d

    .line 27
    .line 28
    if-eq p0, v0, :cond_1

    .line 29
    .line 30
    const/16 v0, 0x1a

    .line 31
    .line 32
    if-eq p0, v0, :cond_1

    .line 33
    .line 34
    const/16 v0, 0x1b

    .line 35
    .line 36
    if-eq p0, v0, :cond_1

    .line 37
    .line 38
    const/16 v0, 0x24

    .line 39
    .line 40
    if-eq p0, v0, :cond_1

    .line 41
    .line 42
    const/16 v0, 0x25

    .line 43
    .line 44
    if-eq p0, v0, :cond_1

    .line 45
    .line 46
    packed-switch p0, :pswitch_data_0

    .line 47
    .line 48
    .line 49
    packed-switch p0, :pswitch_data_1

    .line 50
    .line 51
    .line 52
    packed-switch p0, :pswitch_data_2

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :pswitch_0
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isFolder()Z

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    if-eqz p0, :cond_1

    .line 61
    .line 62
    :goto_0
    const/4 p0, 0x0

    .line 63
    return p0

    .line 64
    :cond_1
    :pswitch_1
    const/4 p0, 0x1

    .line 65
    return p0

    .line 66
    nop

    .line 67
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_1
        :pswitch_1
    .end packed-switch

    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    :pswitch_data_1
    .packed-switch 0x9
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

    .line 84
    :pswitch_data_2
    .packed-switch 0x37
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch
.end method

.method public final p(Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/r;->e:Ljava/util/Map;

    .line 2
    .line 3
    return-void
.end method

.method public p0()Z
    .locals 0

    .line 1
    instance-of p0, p0, Lh9/a;

    .line 2
    .line 3
    return p0
.end method

.method public q0(Landroidx/fragment/app/t;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;IZ)V
    .locals 9

    .line 1
    const/4 v7, 0x0

    .line 2
    const/4 v8, 0x0

    .line 3
    const/4 v5, 0x0

    .line 4
    move-object v0, p0

    .line 5
    move-object v1, p1

    .line 6
    move-object v2, p2

    .line 7
    move-object v3, p3

    .line 8
    move v4, p4

    .line 9
    move v6, p5

    .line 10
    invoke-virtual/range {v0 .. v8}, Lcom/apple/android/music/common/r;->r0(Landroidx/fragment/app/t;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;IZZZLcom/apple/android/music/common/actionsheet/J;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public r()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final r0(Landroidx/fragment/app/t;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;IZZZLcom/apple/android/music/common/actionsheet/J;)V
    .locals 2

    .line 1
    if-eqz p5, :cond_0

    .line 2
    .line 3
    move p5, p6

    .line 4
    move-object p6, p8

    .line 5
    invoke-virtual/range {p0 .. p6}, Lcom/apple/android/music/common/r;->U(Landroidx/fragment/app/t;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;IZLcom/apple/android/music/common/actionsheet/J;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    move p5, p6

    .line 10
    move-object p6, p8

    .line 11
    const/4 p8, 0x0

    .line 12
    const/16 v0, 0x25

    .line 13
    .line 14
    if-eqz p5, :cond_3

    .line 15
    .line 16
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 17
    .line 18
    .line 19
    move-result p3

    .line 20
    if-ne p3, v0, :cond_1

    .line 21
    .line 22
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getSocialProfileFollowStatus()Lcom/apple/android/music/model/SocialProfileStatus;

    .line 23
    .line 24
    .line 25
    move-result-object p3

    .line 26
    sget-object p5, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_NONE:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 27
    .line 28
    if-ne p3, p5, :cond_1

    .line 29
    .line 30
    goto/16 :goto_4

    .line 31
    .line 32
    :cond_1
    invoke-static {}, Lm8/e;->b()Lm8/e;

    .line 33
    .line 34
    .line 35
    move-result-object p3

    .line 36
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 40
    .line 41
    .line 42
    move-result-object p5

    .line 43
    invoke-virtual {p5}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 44
    .line 45
    .line 46
    move-result-object p5

    .line 47
    invoke-interface {p5}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->dsid()J

    .line 48
    .line 49
    .line 50
    iget-object p5, p3, Lm8/e;->a:Ljava/util/HashSet;

    .line 51
    .line 52
    if-nez p5, :cond_2

    .line 53
    .line 54
    invoke-static {p8}, Lm8/e;->a(Ljava/lang/String;)LMh/a;

    .line 55
    .line 56
    .line 57
    move-result-object p5

    .line 58
    iget-object p6, p3, Lm8/e;->b:Lm8/e$a;

    .line 59
    .line 60
    invoke-virtual {p5, p6}, Lzh/m;->f(LDh/g;)LMh/i;

    .line 61
    .line 62
    .line 63
    move-result-object p5

    .line 64
    new-instance p6, Lm8/d;

    .line 65
    .line 66
    invoke-direct {p6, p3, p2}, Lm8/d;-><init>(Lm8/e;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p5, p6}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 70
    .line 71
    .line 72
    move-result-object p3

    .line 73
    goto :goto_0

    .line 74
    :cond_2
    iget-object p3, p3, Lm8/e;->a:Ljava/util/HashSet;

    .line 75
    .line 76
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p5

    .line 80
    invoke-virtual {p3, p5}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result p3

    .line 84
    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 85
    .line 86
    .line 87
    move-result-object p3

    .line 88
    invoke-static {p3}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 89
    .line 90
    .line 91
    move-result-object p3

    .line 92
    :goto_0
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 93
    .line 94
    .line 95
    move-result-object p5

    .line 96
    invoke-virtual {p3, p5}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 97
    .line 98
    .line 99
    move-result-object p3

    .line 100
    new-instance p5, Lcom/apple/android/music/common/v;

    .line 101
    .line 102
    invoke-direct {p5, p0, p2, p1, p4}, Lcom/apple/android/music/common/v;-><init>(Lcom/apple/android/music/common/r;Lcom/apple/android/music/model/CollectionItemView;Landroidx/fragment/app/t;I)V

    .line 103
    .line 104
    .line 105
    new-instance p0, Lcom/apple/android/music/common/D0;

    .line 106
    .line 107
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p0}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    invoke-virtual {p3, p5, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    :cond_3
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getSocialProfileFollowStatus()Lcom/apple/android/music/model/SocialProfileStatus;

    .line 119
    .line 120
    .line 121
    move-result-object p4

    .line 122
    sget-object p5, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_SELF:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 123
    .line 124
    const/4 v1, 0x1

    .line 125
    if-eq p4, p5, :cond_5

    .line 126
    .line 127
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 128
    .line 129
    .line 130
    move-result p4

    .line 131
    if-ne p4, v0, :cond_5

    .line 132
    .line 133
    sget-object p3, LXa/h;->a:LXa/h$a;

    .line 134
    .line 135
    const-string p3, "activity"

    .line 136
    .line 137
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    sget-object p3, LXa/h;->d:LNj/J0;

    .line 141
    .line 142
    if-eqz p3, :cond_4

    .line 143
    .line 144
    invoke-virtual {p3}, LNj/x0;->isActive()Z

    .line 145
    .line 146
    .line 147
    move-result p3

    .line 148
    if-ne p3, v1, :cond_4

    .line 149
    .line 150
    sget-object p3, LXa/h;->d:LNj/J0;

    .line 151
    .line 152
    if-eqz p3, :cond_4

    .line 153
    .line 154
    invoke-virtual {p3, p8}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 155
    .line 156
    .line 157
    :cond_4
    new-instance p3, Ljava/lang/ref/WeakReference;

    .line 158
    .line 159
    invoke-direct {p3, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    new-instance p1, Ljava/lang/ref/WeakReference;

    .line 163
    .line 164
    invoke-direct {p1, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    sget-object p0, LXa/h;->b:LUj/d;

    .line 168
    .line 169
    sget-object p4, LNj/D$a;->a:LNj/D$a;

    .line 170
    .line 171
    new-instance p5, LXa/f;

    .line 172
    .line 173
    invoke-direct {p5, p4}, Lei/a;-><init>(Lei/e$b;)V

    .line 174
    .line 175
    .line 176
    new-instance p4, LXa/g;

    .line 177
    .line 178
    invoke-direct {p4, p2, p3, p1, p8}, LXa/g;-><init>(Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/ref/WeakReference;Ljava/lang/ref/WeakReference;Lkotlin/coroutines/Continuation;)V

    .line 179
    .line 180
    .line 181
    const/4 p1, 0x2

    .line 182
    invoke-static {p0, p5, p8, p4, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    sput-object p0, LXa/h;->d:LNj/J0;

    .line 187
    .line 188
    return-void

    .line 189
    :cond_5
    invoke-static {p6}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 193
    .line 194
    .line 195
    move-result p4

    .line 196
    const/16 p5, 0x1b

    .line 197
    .line 198
    const/4 p8, 0x0

    .line 199
    if-eq p4, p5, :cond_6

    .line 200
    .line 201
    move p4, v1

    .line 202
    goto :goto_1

    .line 203
    :cond_6
    move p4, p8

    .line 204
    :goto_1
    if-eqz p6, :cond_7

    .line 205
    .line 206
    iget-boolean p5, p6, Lcom/apple/android/music/common/actionsheet/J;->j:Z

    .line 207
    .line 208
    goto :goto_2

    .line 209
    :cond_7
    move p5, p8

    .line 210
    :goto_2
    new-instance v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;

    .line 211
    .line 212
    invoke-direct {v0, p2}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;-><init>(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 213
    .line 214
    .line 215
    if-eqz p4, :cond_8

    .line 216
    .line 217
    instance-of p4, p0, Lcom/apple/android/music/player/e1;

    .line 218
    .line 219
    if-nez p4, :cond_8

    .line 220
    .line 221
    goto :goto_3

    .line 222
    :cond_8
    move v1, p8

    .line 223
    :goto_3
    iput-boolean v1, v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->b:Z

    .line 224
    .line 225
    iget-object p4, p0, Lcom/apple/android/music/common/r;->x:LF9/a;

    .line 226
    .line 227
    iput-object p4, v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->c:LF9/a;

    .line 228
    .line 229
    iput-boolean p7, v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->h:Z

    .line 230
    .line 231
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 232
    .line 233
    .line 234
    move-result-object p4

    .line 235
    invoke-virtual {p0, p4, p2}, Lcom/apple/android/music/common/r;->m0(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 236
    .line 237
    .line 238
    move-result p2

    .line 239
    iput-boolean p2, v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->g:Z

    .line 240
    .line 241
    iput-object p3, v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->e:Lcom/apple/android/music/model/CollectionItemView;

    .line 242
    .line 243
    iput-object p6, v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->f:Lcom/apple/android/music/common/actionsheet/J;

    .line 244
    .line 245
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->Q()Z

    .line 246
    .line 247
    .line 248
    move-result p2

    .line 249
    iput-boolean p2, v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->i:Z

    .line 250
    .line 251
    iput-boolean p5, v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->j:Z

    .line 252
    .line 253
    invoke-static {v0}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->d1(Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;)Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;

    .line 254
    .line 255
    .line 256
    move-result-object p2

    .line 257
    iput-object p0, p2, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->c:Lcom/apple/android/music/common/r;

    .line 258
    .line 259
    invoke-virtual {p1}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 260
    .line 261
    .line 262
    move-result-object p0

    .line 263
    const-string p3, "actionsheet"

    .line 264
    .line 265
    invoke-virtual {p2, p0, p3}, Landroidx/fragment/app/DialogFragment;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 266
    .line 267
    .line 268
    invoke-virtual {p1}, Landroid/app/Activity;->getCurrentFocus()Landroid/view/View;

    .line 269
    .line 270
    .line 271
    move-result-object p0

    .line 272
    if-eqz p0, :cond_9

    .line 273
    .line 274
    invoke-virtual {p0}, Landroid/view/View;->clearFocus()V

    .line 275
    .line 276
    .line 277
    :cond_9
    :goto_4
    return-void
.end method

.method public s(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)Z
    .locals 6

    .line 1
    instance-of p2, p3, Lcom/apple/android/music/model/ItemWrapper;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    check-cast p3, Lcom/apple/android/music/model/ItemWrapper;

    .line 6
    .line 7
    invoke-interface {p3}, Lcom/apple/android/music/model/ItemWrapper;->getSourceItem()Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    .line 10
    move-result-object p3

    .line 11
    :cond_0
    move-object v2, p3

    .line 12
    if-eqz v2, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0, v2}, Lcom/apple/android/music/common/r;->o0(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-eqz p2, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    if-eqz p2, :cond_1

    .line 25
    .line 26
    iget-object p2, p0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 27
    .line 28
    if-nez p2, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    iget-object v3, p0, Lcom/apple/android/music/common/r;->j:Lcom/apple/android/music/model/BaseContentItem;

    .line 35
    .line 36
    const/4 v5, 0x0

    .line 37
    move-object v0, p0

    .line 38
    move v4, p1

    .line 39
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/common/r;->s0(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;ILcom/apple/android/music/common/actionsheet/J;)V

    .line 40
    .line 41
    .line 42
    const/4 p0, 0x1

    .line 43
    return p0

    .line 44
    :cond_1
    const/4 p0, 0x0

    .line 45
    return p0
.end method

.method public final s0(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;ILcom/apple/android/music/common/actionsheet/J;)V
    .locals 9

    .line 1
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/r;->n0(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 2
    .line 3
    .line 4
    move-result v5

    .line 5
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x6

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    const/16 v1, 0x25

    .line 13
    .line 14
    if-eq v0, v1, :cond_0

    .line 15
    .line 16
    packed-switch v0, :pswitch_data_0

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    :goto_0
    move v6, v0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :pswitch_0
    const/4 v0, 0x1

    .line 23
    goto :goto_0

    .line 24
    :goto_1
    const/4 v7, 0x0

    .line 25
    move-object v0, p0

    .line 26
    move-object v1, p1

    .line 27
    move-object v2, p2

    .line 28
    move-object v3, p3

    .line 29
    move v4, p4

    .line 30
    move-object v8, p5

    .line 31
    invoke-virtual/range {v0 .. v8}, Lcom/apple/android/music/common/r;->r0(Landroidx/fragment/app/t;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;IZZZLcom/apple/android/music/common/actionsheet/J;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :pswitch_data_0
    .packed-switch 0xa
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public t(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    goto/16 :goto_1

    .line 6
    .line 7
    :cond_0
    instance-of p1, p2, Lcom/apple/android/music/model/ItemWrapper;

    .line 8
    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    check-cast p2, Lcom/apple/android/music/model/ItemWrapper;

    .line 12
    .line 13
    invoke-interface {p2}, Lcom/apple/android/music/model/ItemWrapper;->getSourceItem()Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    :cond_1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_c

    .line 22
    .line 23
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-nez p1, :cond_2

    .line 34
    .line 35
    goto/16 :goto_2

    .line 36
    .line 37
    :cond_2
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    if-eqz p1, :cond_a

    .line 42
    .line 43
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 48
    .line 49
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-eqz p1, :cond_a

    .line 54
    .line 55
    instance-of p1, p2, Lcom/apple/android/music/model/BaseContentItem;

    .line 56
    .line 57
    if-eqz p1, :cond_b

    .line 58
    .line 59
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->isAvailable()Z

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    if-nez p1, :cond_3

    .line 64
    .line 65
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    new-instance p1, Lcom/apple/android/music/common/event/ShowSongRevokedDialogEvent;

    .line 70
    .line 71
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0, p1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :cond_3
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    if-nez p1, :cond_5

    .line 86
    .line 87
    move-object p1, p2

    .line 88
    check-cast p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 89
    .line 90
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isDownloading()Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-nez v0, :cond_5

    .line 95
    .line 96
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 101
    .line 102
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    .line 108
    .line 109
    invoke-static {v1}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    if-eqz v0, :cond_4

    .line 114
    .line 115
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-static {v0, p2}, Lcom/apple/android/music/metrics/b;->r(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    invoke-static {p1, p0}, LF9/o;->a(Lcom/apple/android/music/model/BaseContentItem;Landroid/content/Context;)V

    .line 127
    .line 128
    .line 129
    return-void

    .line 130
    :cond_4
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 139
    .line 140
    .line 141
    invoke-static {p0}, Lgc/d;->i(Landroid/content/Context;)V

    .line 142
    .line 143
    .line 144
    return-void

    .line 145
    :cond_5
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->isDownloaded()Z

    .line 146
    .line 147
    .line 148
    move-result p1

    .line 149
    const/4 v0, 0x0

    .line 150
    if-eqz p1, :cond_9

    .line 151
    .line 152
    sget-object p1, Lcom/apple/android/music/settings/services/MediaTransferService;->f:Lcom/apple/android/music/settings/services/MediaTransferService$b;

    .line 153
    .line 154
    sget-object v1, Lcom/apple/android/music/settings/services/MediaTransferService$b;->ONGOING:Lcom/apple/android/music/settings/services/MediaTransferService$b;

    .line 155
    .line 156
    if-ne p1, v1, :cond_7

    .line 157
    .line 158
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    new-instance p2, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 163
    .line 164
    invoke-direct {p2}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 165
    .line 166
    .line 167
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    invoke-virtual {v0}, Lk/d;->getResources()Landroid/content/res/Resources;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    const v1, 0x7f140702

    .line 176
    .line 177
    .line 178
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    iput-object v0, p2, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 183
    .line 184
    sget-object v0, Lcom/apple/android/music/settings/services/MediaTransferService;->e:Lcom/apple/android/music/download/g;

    .line 185
    .line 186
    sget-object v1, Lcom/apple/android/music/download/g;->SDCARD:Lcom/apple/android/music/download/g;

    .line 187
    .line 188
    if-ne v0, v1, :cond_6

    .line 189
    .line 190
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 191
    .line 192
    .line 193
    move-result-object p0

    .line 194
    invoke-virtual {p0}, Lk/d;->getResources()Landroid/content/res/Resources;

    .line 195
    .line 196
    .line 197
    move-result-object p0

    .line 198
    const v0, 0x7f140700

    .line 199
    .line 200
    .line 201
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object p0

    .line 205
    goto :goto_0

    .line 206
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 207
    .line 208
    .line 209
    move-result-object p0

    .line 210
    invoke-virtual {p0}, Lk/d;->getResources()Landroid/content/res/Resources;

    .line 211
    .line 212
    .line 213
    move-result-object p0

    .line 214
    const v0, 0x7f1406fe

    .line 215
    .line 216
    .line 217
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object p0

    .line 221
    :goto_0
    iput-object p0, p2, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 222
    .line 223
    invoke-virtual {p1, p2}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 224
    .line 225
    .line 226
    return-void

    .line 227
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 228
    .line 229
    .line 230
    move-result-object p1

    .line 231
    if-eqz p1, :cond_b

    .line 232
    .line 233
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 234
    .line 235
    .line 236
    move-result p1

    .line 237
    if-nez p1, :cond_8

    .line 238
    .line 239
    check-cast p2, Lcom/apple/android/music/model/BaseContentItem;

    .line 240
    .line 241
    iget-boolean p0, p0, Lcom/apple/android/music/common/r;->H:Z

    .line 242
    .line 243
    invoke-static {p2, p0}, LF9/o;->z(Lcom/apple/android/music/model/BaseContentItem;Z)V

    .line 244
    .line 245
    .line 246
    return-void

    .line 247
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 248
    .line 249
    .line 250
    move-result-object p1

    .line 251
    check-cast p2, Lcom/apple/android/music/model/BaseContentItem;

    .line 252
    .line 253
    iget-boolean p0, p0, Lcom/apple/android/music/common/r;->H:Z

    .line 254
    .line 255
    const-string v1, "activity"

    .line 256
    .line 257
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    const-string v1, "item"

    .line 261
    .line 262
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    const/16 v1, 0x30

    .line 266
    .line 267
    invoke-static {p1, p2, p0, v0, v1}, Lcom/apple/android/music/common/actionsheet/s;->f(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;ZZI)V

    .line 268
    .line 269
    .line 270
    return-void

    .line 271
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 272
    .line 273
    .line 274
    move-result-object p0

    .line 275
    check-cast p2, Lcom/apple/android/music/model/BaseContentItem;

    .line 276
    .line 277
    sget-object p1, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 278
    .line 279
    const-string p1, "context"

    .line 280
    .line 281
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    const-string p1, "downloadItem"

    .line 285
    .line 286
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    const/16 p1, 0x1c

    .line 290
    .line 291
    invoke-static {p0, p2, v0, p1}, Lcom/apple/android/music/download/controller/a;->d(Landroid/content/Context;Lcom/apple/android/music/model/BaseContentItem;ZI)V

    .line 292
    .line 293
    .line 294
    return-void

    .line 295
    :cond_a
    sget-object p0, LQb/a;->a:LQb/a;

    .line 296
    .line 297
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 298
    .line 299
    .line 300
    invoke-static {}, LQb/a;->h()Z

    .line 301
    .line 302
    .line 303
    move-result p0

    .line 304
    if-nez p0, :cond_b

    .line 305
    .line 306
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 307
    .line 308
    .line 309
    move-result-object p0

    .line 310
    new-instance p1, Lcom/apple/android/music/common/event/UpsellEvent;

    .line 311
    .line 312
    invoke-direct {p1, p2}, Lcom/apple/android/music/common/event/UpsellEvent;-><init>(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 313
    .line 314
    .line 315
    invoke-virtual {p0, p1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 316
    .line 317
    .line 318
    :cond_b
    :goto_1
    return-void

    .line 319
    :cond_c
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 320
    .line 321
    .line 322
    move-result-object p0

    .line 323
    invoke-static {p0}, Lcom/apple/android/music/common/r;->u0(Landroid/app/Activity;)V

    .line 324
    .line 325
    .line 326
    return-void
.end method

.method public final t0(Lcom/apple/android/music/model/CollectionItemView;LXa/c$b;I)V
    .locals 3

    .line 1
    new-instance v0, LXa/c;

    .line 2
    .line 3
    invoke-direct {v0}, LXa/c;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    filled-new-array {v0}, [Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Lorg/json/JSONObject;

    .line 19
    .line 20
    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 21
    .line 22
    .line 23
    :try_start_0
    new-instance v2, Lorg/json/JSONArray;

    .line 24
    .line 25
    invoke-direct {v2, v0}, Lorg/json/JSONArray;-><init>(Ljava/util/Collection;)V

    .line 26
    .line 27
    .line 28
    const-string v0, "ids"

    .line 29
    .line 30
    invoke-virtual {v1, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 31
    .line 32
    .line 33
    const-string v0, "actionType"

    .line 34
    .line 35
    invoke-virtual {p2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v1, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    .line 42
    :catch_0
    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const-string v1, "jsonBody"

    .line 47
    .line 48
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    new-instance v1, Lkb/A;

    .line 52
    .line 53
    invoke-direct {v1, v0}, Lkb/A;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    new-instance v0, LMh/a;

    .line 57
    .line 58
    invoke-direct {v0, v1}, LMh/a;-><init>(Lzh/p;)V

    .line 59
    .line 60
    .line 61
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {v0, v1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    new-instance v1, Lcom/apple/android/music/common/w;

    .line 70
    .line 71
    invoke-direct {v1, p0, p2, p1, p3}, Lcom/apple/android/music/common/w;-><init>(Lcom/apple/android/music/common/r;LXa/c$b;Lcom/apple/android/music/model/CollectionItemView;I)V

    .line 72
    .line 73
    .line 74
    new-instance p0, Lcom/apple/android/music/common/D0;

    .line 75
    .line 76
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-virtual {v0, v1, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 84
    .line 85
    .line 86
    return-void
.end method

.method public v()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final v0(Lcom/apple/android/music/model/CollectionItemView;Z)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_4

    .line 6
    .line 7
    instance-of v0, p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_3

    .line 24
    .line 25
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_2

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    check-cast p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 39
    .line 40
    const-string v0, "item"

    .line 41
    .line 42
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    const/4 v0, 0x1

    .line 46
    const/16 v1, 0x20

    .line 47
    .line 48
    invoke-static {p0, p1, p2, v0, v1}, Lcom/apple/android/music/common/actionsheet/s;->f(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;ZZI)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_3
    :goto_0
    invoke-static {p0}, Lcom/apple/android/music/common/r;->u0(Landroid/app/Activity;)V

    .line 53
    .line 54
    .line 55
    :cond_4
    :goto_1
    return-void
.end method

.method public x(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getRoomUrl()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v4

    .line 9
    const v2, 0x7f0a0089

    .line 10
    .line 11
    .line 12
    move-object v0, p0

    .line 13
    move-object v5, p1

    .line 14
    move-object v3, p2

    .line 15
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/common/r;->E(Lcom/apple/android/music/common/activity/BaseActivity;ILcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Landroid/view/View;)LM9/s$a;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    iget-object p1, p0, LM9/s$a;->a:Landroid/os/Bundle;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    if-eqz p2, :cond_0

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-interface {p2}, LN8/q;->getMetricPageType()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    const-string v1, "pageType"

    .line 36
    .line 37
    invoke-virtual {p1, v1, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const-string p2, "adamId"

    .line 41
    .line 42
    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    if-nez v1, :cond_0

    .line 47
    .line 48
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-interface {v1}, LN8/q;->getMetricPageId()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {p1, p2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    :cond_0
    instance-of p2, v3, Lcom/apple/android/music/model/PageModule;

    .line 60
    .line 61
    if-eqz p2, :cond_1

    .line 62
    .line 63
    move-object p2, v3

    .line 64
    check-cast p2, Lcom/apple/android/music/model/PageModule;

    .line 65
    .line 66
    invoke-virtual {p2}, Lcom/apple/android/music/model/PageModule;->getSectionName()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    const-string v2, "sectionName"

    .line 71
    .line 72
    invoke-virtual {p1, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p2}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 76
    .line 77
    .line 78
    invoke-virtual {p2}, Lcom/apple/android/music/model/PageModule;->getContentIds()Ljava/util/List;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    new-instance v1, Ljava/util/ArrayList;

    .line 83
    .line 84
    invoke-direct {v1, p2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 85
    .line 86
    .line 87
    const-string p2, "arrayListOfIds"

    .line 88
    .line 89
    invoke-virtual {p1, p2, v1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 90
    .line 91
    .line 92
    :cond_1
    instance-of p1, v3, LM9/t;

    .line 93
    .line 94
    if-eqz p1, :cond_2

    .line 95
    .line 96
    move-object p2, v3

    .line 97
    check-cast p2, LM9/t;

    .line 98
    .line 99
    iget-object p0, p2, LM9/t;->a:Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 100
    .line 101
    const-string p1, "intent_destination_id"

    .line 102
    .line 103
    const p2, 0x7f0a0096

    .line 104
    .line 105
    .line 106
    invoke-static {p2, p1}, LF9/f;->b(ILjava/lang/String;)Landroid/os/Bundle;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/UserProfile;->getSocialProfileId()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p2

    .line 114
    const-string v1, "key_profile_id"

    .line 115
    .line 116
    invoke-virtual {p1, v1, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    const-string p2, "intent_key_is_top_level_activity"

    .line 120
    .line 121
    const/4 v1, 0x1

    .line 122
    invoke-virtual {p1, p2, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 123
    .line 124
    .line 125
    const-string p2, "titleOfPage"

    .line 126
    .line 127
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/UserProfile;->getName()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    invoke-virtual {p1, p2, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    new-instance p0, LM9/s$a;

    .line 135
    .line 136
    invoke-direct {p0, p1}, LM9/s$a;-><init>(Landroid/os/Bundle;)V

    .line 137
    .line 138
    .line 139
    :cond_2
    invoke-virtual {v0, p0, v3, v5}, Lcom/apple/android/music/common/r;->Z(LM9/s$a;Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;)V

    .line 140
    .line 141
    .line 142
    return-void
.end method

.method public final y(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 12

    .line 1
    const/4 v0, 0x5

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 3
    .line 4
    .line 5
    invoke-static {}, LXa/c;->e()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    goto/16 :goto_0

    .line 12
    .line 13
    :cond_0
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/16 v2, 0x25

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    if-ne v1, v2, :cond_8

    .line 21
    .line 22
    move-object v1, p3

    .line 23
    check-cast v1, Lcom/apple/android/music/model/SocialProfile;

    .line 24
    .line 25
    iget-object v7, v1, Lcom/apple/android/music/model/SocialProfile;->socialProfileId:Ljava/lang/String;

    .line 26
    .line 27
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getSocialProfileFollowStatus()Lcom/apple/android/music/model/SocialProfileStatus;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    sget-object v2, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_SELF:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 32
    .line 33
    const-string v4, "action"

    .line 34
    .line 35
    if-ne v1, v2, :cond_1

    .line 36
    .line 37
    invoke-interface {p3, v2}, Lcom/apple/android/music/model/CollectionItemView;->setSocialProfileFollowStatus(Lcom/apple/android/music/model/SocialProfileStatus;)V

    .line 38
    .line 39
    .line 40
    new-instance p1, Landroid/os/Bundle;

    .line 41
    .line 42
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 43
    .line 44
    .line 45
    const-string v0, "intent_destination_id"

    .line 46
    .line 47
    const v1, 0x7f0a0096

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 51
    .line 52
    .line 53
    const-string v1, "key_profile_id"

    .line 54
    .line 55
    invoke-virtual {p1, v1, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    const v1, 0x7f0a02f3

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    invoke-static {p2, v0, p1}, LM9/p;->o(Landroid/view/View;ILandroid/os/Bundle;)V

    .line 66
    .line 67
    .line 68
    new-instance v10, Ljava/util/HashMap;

    .line 69
    .line 70
    invoke-direct {v10}, Ljava/util/HashMap;-><init>()V

    .line 71
    .line 72
    .line 73
    const-string p1, "edit"

    .line 74
    .line 75
    invoke-virtual {v10, v4, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 83
    .line 84
    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SELECT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 85
    .line 86
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v8

    .line 90
    const/4 v9, 0x0

    .line 91
    invoke-static/range {v4 .. v10}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 92
    .line 93
    .line 94
    return-void

    .line 95
    :cond_1
    sget-object v1, LQb/a;->a:LQb/a;

    .line 96
    .line 97
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    .line 99
    .line 100
    invoke-static {}, LQb/a;->j()Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    const/4 v2, 0x1

    .line 105
    if-nez v1, :cond_3

    .line 106
    .line 107
    new-instance v1, Landroid/os/Bundle;

    .line 108
    .line 109
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 110
    .line 111
    .line 112
    const-string v5, "SOCIAL_ITEM"

    .line 113
    .line 114
    invoke-virtual {v1, v5, p3}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    if-eqz v5, :cond_2

    .line 122
    .line 123
    const v6, 0x7f0a0a12

    .line 124
    .line 125
    .line 126
    invoke-static {v5, v6, v1}, LM9/p;->b(Landroid/content/Context;ILandroid/os/Bundle;)V

    .line 127
    .line 128
    .line 129
    :cond_2
    instance-of v1, p2, Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 130
    .line 131
    if-eqz v1, :cond_3

    .line 132
    .line 133
    move-object v1, p2

    .line 134
    check-cast v1, Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 135
    .line 136
    invoke-virtual {v1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 137
    .line 138
    .line 139
    move-result v5

    .line 140
    xor-int/2addr v5, v2

    .line 141
    invoke-virtual {v1, v5}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 142
    .line 143
    .line 144
    :cond_3
    sget-object v1, Lcom/apple/android/music/common/r$b;->a:[I

    .line 145
    .line 146
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getSocialProfileFollowStatus()Lcom/apple/android/music/model/SocialProfileStatus;

    .line 147
    .line 148
    .line 149
    move-result-object v5

    .line 150
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 151
    .line 152
    .line 153
    move-result v5

    .line 154
    aget v1, v1, v5

    .line 155
    .line 156
    const-string v5, "profileId"

    .line 157
    .line 158
    if-eq v1, v2, :cond_7

    .line 159
    .line 160
    const/4 v2, 0x2

    .line 161
    const-string v6, "unfollow"

    .line 162
    .line 163
    if-eq v1, v2, :cond_6

    .line 164
    .line 165
    const/4 v2, 0x3

    .line 166
    if-eq v1, v2, :cond_5

    .line 167
    .line 168
    const/4 v2, 0x4

    .line 169
    if-eq v1, v2, :cond_4

    .line 170
    .line 171
    goto/16 :goto_0

    .line 172
    .line 173
    :cond_4
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    sget-object v2, LXa/p;->a:LXa/p;

    .line 178
    .line 179
    invoke-static {v1, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    new-instance v2, LXa/n;

    .line 183
    .line 184
    invoke-direct {v2, v1, v3}, LXa/n;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 185
    .line 186
    .line 187
    sget-object v3, LXa/p;->a:LXa/p;

    .line 188
    .line 189
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 190
    .line 191
    .line 192
    new-instance v3, LXa/k;

    .line 193
    .line 194
    const-string v5, "unblock"

    .line 195
    .line 196
    invoke-direct {v3, v2, v5, v1}, LXa/k;-><init>(Loi/p;Ljava/lang/String;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    new-instance v1, LMh/a;

    .line 200
    .line 201
    invoke-direct {v1, v3}, LMh/a;-><init>(Lzh/p;)V

    .line 202
    .line 203
    .line 204
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 205
    .line 206
    .line 207
    move-result-object v2

    .line 208
    invoke-virtual {v1, v2}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 209
    .line 210
    .line 211
    move-result-object v1

    .line 212
    new-instance v2, Lcom/apple/android/music/common/o;

    .line 213
    .line 214
    invoke-direct {v2, p0, p3, p1}, Lcom/apple/android/music/common/o;-><init>(Lcom/apple/android/music/common/r;Lcom/apple/android/music/model/CollectionItemView;I)V

    .line 215
    .line 216
    .line 217
    new-instance p1, LC2/e;

    .line 218
    .line 219
    invoke-direct {p1, p2, v0}, LC2/e;-><init>(Ljava/lang/Object;I)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v1, v2, p1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 223
    .line 224
    .line 225
    new-instance v10, Ljava/util/HashMap;

    .line 226
    .line 227
    invoke-direct {v10}, Ljava/util/HashMap;-><init>()V

    .line 228
    .line 229
    .line 230
    sget-object p1, Lab/e;->unblock:Lab/e;

    .line 231
    .line 232
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object p1

    .line 236
    invoke-virtual {v10, v4, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 240
    .line 241
    .line 242
    move-result-object v4

    .line 243
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 244
    .line 245
    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SELECT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 246
    .line 247
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v8

    .line 251
    const/4 v9, 0x0

    .line 252
    invoke-static/range {v4 .. v10}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 253
    .line 254
    .line 255
    return-void

    .line 256
    :cond_5
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    sget-object v2, LXa/p;->a:LXa/p;

    .line 261
    .line 262
    invoke-static {v1, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    new-instance v2, LXa/o;

    .line 266
    .line 267
    invoke-direct {v2, v1, v3}, LXa/o;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 268
    .line 269
    .line 270
    sget-object v3, LXa/p;->a:LXa/p;

    .line 271
    .line 272
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 273
    .line 274
    .line 275
    new-instance v3, LXa/k;

    .line 276
    .line 277
    invoke-direct {v3, v2, v6, v1}, LXa/k;-><init>(Loi/p;Ljava/lang/String;Ljava/lang/String;)V

    .line 278
    .line 279
    .line 280
    new-instance v1, LMh/a;

    .line 281
    .line 282
    invoke-direct {v1, v3}, LMh/a;-><init>(Lzh/p;)V

    .line 283
    .line 284
    .line 285
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 286
    .line 287
    .line 288
    move-result-object v2

    .line 289
    invoke-virtual {v1, v2}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 290
    .line 291
    .line 292
    move-result-object v1

    .line 293
    new-instance v2, LNd/g;

    .line 294
    .line 295
    invoke-direct {v2, p0, p1, p3}, LNd/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 296
    .line 297
    .line 298
    new-instance p1, LC2/e;

    .line 299
    .line 300
    invoke-direct {p1, p2, v0}, LC2/e;-><init>(Ljava/lang/Object;I)V

    .line 301
    .line 302
    .line 303
    invoke-virtual {v1, v2, p1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 304
    .line 305
    .line 306
    new-instance v10, Ljava/util/HashMap;

    .line 307
    .line 308
    invoke-direct {v10}, Ljava/util/HashMap;-><init>()V

    .line 309
    .line 310
    .line 311
    sget-object p1, Lab/e;->removeFollowRequest:Lab/e;

    .line 312
    .line 313
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object p1

    .line 317
    invoke-virtual {v10, v4, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 318
    .line 319
    .line 320
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 321
    .line 322
    .line 323
    move-result-object v4

    .line 324
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 325
    .line 326
    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SELECT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 327
    .line 328
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v8

    .line 332
    const/4 v9, 0x0

    .line 333
    invoke-static/range {v4 .. v10}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 334
    .line 335
    .line 336
    return-void

    .line 337
    :cond_6
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object v1

    .line 341
    sget-object v2, LXa/p;->a:LXa/p;

    .line 342
    .line 343
    invoke-static {v1, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 344
    .line 345
    .line 346
    new-instance v2, LXa/o;

    .line 347
    .line 348
    invoke-direct {v2, v1, v3}, LXa/o;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 349
    .line 350
    .line 351
    sget-object v3, LXa/p;->a:LXa/p;

    .line 352
    .line 353
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 354
    .line 355
    .line 356
    new-instance v3, LXa/k;

    .line 357
    .line 358
    invoke-direct {v3, v2, v6, v1}, LXa/k;-><init>(Loi/p;Ljava/lang/String;Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    new-instance v1, LMh/a;

    .line 362
    .line 363
    invoke-direct {v1, v3}, LMh/a;-><init>(Lzh/p;)V

    .line 364
    .line 365
    .line 366
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 367
    .line 368
    .line 369
    move-result-object v2

    .line 370
    invoke-virtual {v1, v2}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 371
    .line 372
    .line 373
    move-result-object v1

    .line 374
    new-instance v2, Lcom/apple/android/music/common/n;

    .line 375
    .line 376
    invoke-direct {v2, p0, p3, p1}, Lcom/apple/android/music/common/n;-><init>(Lcom/apple/android/music/common/r;Lcom/apple/android/music/model/CollectionItemView;I)V

    .line 377
    .line 378
    .line 379
    new-instance p1, LC2/e;

    .line 380
    .line 381
    invoke-direct {p1, p2, v0}, LC2/e;-><init>(Ljava/lang/Object;I)V

    .line 382
    .line 383
    .line 384
    invoke-virtual {v1, v2, p1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 385
    .line 386
    .line 387
    new-instance v10, Ljava/util/HashMap;

    .line 388
    .line 389
    invoke-direct {v10}, Ljava/util/HashMap;-><init>()V

    .line 390
    .line 391
    .line 392
    sget-object p1, Lab/e;->unfollow:Lab/e;

    .line 393
    .line 394
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 395
    .line 396
    .line 397
    move-result-object p1

    .line 398
    invoke-virtual {v10, v4, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 399
    .line 400
    .line 401
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 402
    .line 403
    .line 404
    move-result-object v4

    .line 405
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 406
    .line 407
    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SELECT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 408
    .line 409
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 410
    .line 411
    .line 412
    move-result-object v8

    .line 413
    const/4 v9, 0x0

    .line 414
    invoke-static/range {v4 .. v10}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 415
    .line 416
    .line 417
    return-void

    .line 418
    :cond_7
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object v1

    .line 422
    sget-object v2, LXa/p;->a:LXa/p;

    .line 423
    .line 424
    invoke-static {v1, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 425
    .line 426
    .line 427
    new-instance v2, LXa/j;

    .line 428
    .line 429
    invoke-direct {v2, v1, v3}, LXa/j;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 430
    .line 431
    .line 432
    sget-object v3, LXa/p;->a:LXa/p;

    .line 433
    .line 434
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 435
    .line 436
    .line 437
    new-instance v3, LXa/k;

    .line 438
    .line 439
    const-string v5, "follow"

    .line 440
    .line 441
    invoke-direct {v3, v2, v5, v1}, LXa/k;-><init>(Loi/p;Ljava/lang/String;Ljava/lang/String;)V

    .line 442
    .line 443
    .line 444
    new-instance v1, LMh/a;

    .line 445
    .line 446
    invoke-direct {v1, v3}, LMh/a;-><init>(Lzh/p;)V

    .line 447
    .line 448
    .line 449
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 450
    .line 451
    .line 452
    move-result-object v2

    .line 453
    invoke-virtual {v1, v2}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 454
    .line 455
    .line 456
    move-result-object v1

    .line 457
    new-instance v2, Lcom/apple/android/music/common/m;

    .line 458
    .line 459
    invoke-direct {v2, p0, p3, p1}, Lcom/apple/android/music/common/m;-><init>(Lcom/apple/android/music/common/r;Lcom/apple/android/music/model/CollectionItemView;I)V

    .line 460
    .line 461
    .line 462
    new-instance p1, LC2/e;

    .line 463
    .line 464
    invoke-direct {p1, p2, v0}, LC2/e;-><init>(Ljava/lang/Object;I)V

    .line 465
    .line 466
    .line 467
    invoke-virtual {v1, v2, p1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 468
    .line 469
    .line 470
    new-instance v11, Ljava/util/HashMap;

    .line 471
    .line 472
    invoke-direct {v11}, Ljava/util/HashMap;-><init>()V

    .line 473
    .line 474
    .line 475
    sget-object p1, Lab/e;->follow:Lab/e;

    .line 476
    .line 477
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 478
    .line 479
    .line 480
    move-result-object p1

    .line 481
    invoke-virtual {v11, v4, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 482
    .line 483
    .line 484
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 485
    .line 486
    .line 487
    move-result-object v5

    .line 488
    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 489
    .line 490
    sget-object v7, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SELECT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 491
    .line 492
    const/4 v10, 0x0

    .line 493
    const/4 v8, 0x0

    .line 494
    const/4 v9, 0x0

    .line 495
    invoke-static/range {v5 .. v11}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 496
    .line 497
    .line 498
    return-void

    .line 499
    :cond_8
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 500
    .line 501
    .line 502
    move-result p1

    .line 503
    const/16 p2, 0xd

    .line 504
    .line 505
    if-ne p1, p2, :cond_c

    .line 506
    .line 507
    const-string p1, "InlineUpsellContacts"

    .line 508
    .line 509
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 510
    .line 511
    .line 512
    move-result-object p2

    .line 513
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 514
    .line 515
    .line 516
    move-result p1

    .line 517
    if-eqz p1, :cond_a

    .line 518
    .line 519
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 520
    .line 521
    .line 522
    move-result-object p1

    .line 523
    if-eqz p1, :cond_c

    .line 524
    .line 525
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 526
    .line 527
    .line 528
    move-result-object p0

    .line 529
    if-eqz p0, :cond_9

    .line 530
    .line 531
    invoke-interface {p0}, LN8/q;->getMetricPageContext()Ljava/lang/String;

    .line 532
    .line 533
    .line 534
    move-result-object p0

    .line 535
    if-eqz p0, :cond_9

    .line 536
    .line 537
    const-string p2, "pageContext"

    .line 538
    .line 539
    invoke-static {p2, p0}, LF9/g;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 540
    .line 541
    .line 542
    move-result-object v3

    .line 543
    :cond_9
    const p0, 0x7f0a0a0b

    .line 544
    .line 545
    .line 546
    invoke-static {p1, p0, v3}, LM9/p;->b(Landroid/content/Context;ILandroid/os/Bundle;)V

    .line 547
    .line 548
    .line 549
    return-void

    .line 550
    :cond_a
    const-string p0, "InlineUpsellFacebook"

    .line 551
    .line 552
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 553
    .line 554
    .line 555
    move-result-object p1

    .line 556
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 557
    .line 558
    .line 559
    move-result p0

    .line 560
    if-eqz p0, :cond_b

    .line 561
    .line 562
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 563
    .line 564
    .line 565
    return-void

    .line 566
    :cond_b
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 567
    .line 568
    .line 569
    :cond_c
    :goto_0
    return-void
.end method

.method public z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p3, p2, p1, v0}, Lcom/apple/android/music/common/r;->a0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method
