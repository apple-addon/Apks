.class public final Lcom/apple/android/music/utils/LyricsCoroutinesKt$supplementBundleForLyricsShare$1$1$1$1$observer$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0008\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "com/apple/android/music/utils/LyricsCoroutinesKt$supplementBundleForLyricsShare$1$1$1$1$observer$1",
        "Landroidx/lifecycle/K;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "resp",
        "",
        "onChanged",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $bundle:Landroid/os/Bundle;

.field final synthetic $continuation:LNj/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LNj/j<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $id:Ljava/lang/String;

.field final synthetic $result:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/lifecycle/H;LNj/j;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;",
            "LNj/j<",
            "-",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/String;",
            "Landroid/os/Bundle;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/utils/LyricsCoroutinesKt$supplementBundleForLyricsShare$1$1$1$1$observer$1;->$result:Landroidx/lifecycle/H;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/utils/LyricsCoroutinesKt$supplementBundleForLyricsShare$1$1$1$1$observer$1;->$continuation:LNj/j;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/utils/LyricsCoroutinesKt$supplementBundleForLyricsShare$1$1$1$1$observer$1;->$id:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/utils/LyricsCoroutinesKt$supplementBundleForLyricsShare$1$1$1$1$observer$1;->$bundle:Landroid/os/Bundle;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onChanged(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V
    .locals 7

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-eqz p1, :cond_3

    .line 2
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object v2

    if-eqz v2, :cond_3

    iget-object v3, p0, Lcom/apple/android/music/utils/LyricsCoroutinesKt$supplementBundleForLyricsShare$1$1$1$1$observer$1;->$bundle:Landroid/os/Bundle;

    .line 3
    array-length v4, v2

    if-nez v4, :cond_0

    move v4, v0

    goto :goto_0

    :cond_0
    move v4, v1

    :goto_0
    if-nez v4, :cond_3

    .line 4
    aget-object v2, v2, v1

    .line 5
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    move-result-object v4

    const/4 v5, 0x0

    if-eqz v4, :cond_1

    sget-object v6, Lcom/apple/android/music/mediaapi/models/Type;->ALBUMS:Lcom/apple/android/music/mediaapi/models/Type;

    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    move-result-object v6

    invoke-interface {v4, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    if-eqz v4, :cond_1

    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object v4

    goto :goto_1

    :cond_1
    move-object v4, v5

    :goto_1
    if-eqz v4, :cond_3

    .line 6
    array-length v6, v4

    if-nez v6, :cond_2

    move v6, v0

    goto :goto_2

    :cond_2
    move v6, v1

    :goto_2
    if-nez v6, :cond_3

    .line 7
    aget-object v4, v4, v1

    .line 8
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getHref()Ljava/lang/String;

    .line 9
    const-string v6, "content_uri"

    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getHref()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v6, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    sget-object v4, Lcom/apple/android/music/utils/G;->f:Ljava/lang/String;

    invoke-virtual {v2, v5, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    move-result-object v1

    invoke-virtual {v3, v4, v1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    move v1, v0

    :cond_3
    if-nez v1, :cond_5

    if-eqz p1, :cond_4

    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->isCommandCompleted()Z

    move-result p1

    if-ne p1, v0, :cond_4

    goto :goto_3

    :cond_4
    return-void

    .line 12
    :cond_5
    :goto_3
    iget-object p1, p0, Lcom/apple/android/music/utils/LyricsCoroutinesKt$supplementBundleForLyricsShare$1$1$1$1$observer$1;->$result:Landroidx/lifecycle/H;

    invoke-virtual {p1, p0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    if-nez v1, :cond_6

    .line 13
    iget-object p1, p0, Lcom/apple/android/music/utils/LyricsCoroutinesKt$supplementBundleForLyricsShare$1$1$1$1$observer$1;->$continuation:LNj/j;

    new-instance v0, Ljava/util/concurrent/CancellationException;

    iget-object p0, p0, Lcom/apple/android/music/utils/LyricsCoroutinesKt$supplementBundleForLyricsShare$1$1$1$1$observer$1;->$id:Ljava/lang/String;

    const-string v1, "supplementBundleForLyricsShare(): The parent album containing song with adamId "

    const-string v2, " could not be found!"

    .line 14
    invoke-static {v1, p0, v2}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    .line 15
    invoke-direct {v0, p0}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    invoke-interface {p1, v0}, LNj/j;->q(Ljava/lang/Throwable;)Z

    return-void

    .line 16
    :cond_6
    iget-object p0, p0, Lcom/apple/android/music/utils/LyricsCoroutinesKt$supplementBundleForLyricsShare$1$1$1$1$observer$1;->$continuation:LNj/j;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-interface {p0, p1}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/utils/LyricsCoroutinesKt$supplementBundleForLyricsShare$1$1$1$1$observer$1;->onChanged(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V

    return-void
.end method
