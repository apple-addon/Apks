.class public final Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$emojiLifeCycleObserver$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/data/emoji/EmojiProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "com/apple/android/music/data/emoji/EmojiProvider$Companion$emojiLifeCycleObserver$1",
        "Landroidx/lifecycle/h;",
        "Landroidx/lifecycle/C;",
        "owner",
        "",
        "onDestroy",
        "(Landroidx/lifecycle/C;)V",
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


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic onCreate(Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/lifecycle/h;->onCreate(Landroidx/lifecycle/C;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onDestroy(Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    const-string p0, "owner"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/data/emoji/EmojiProvider;->access$getScope$cp()LNj/G;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    invoke-static {p0, p1}, LNj/H;->d(LNj/G;Ljava/util/concurrent/CancellationException;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public bridge synthetic onPause(Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/lifecycle/h;->onPause(Landroidx/lifecycle/C;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic onResume(Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/lifecycle/h;->onResume(Landroidx/lifecycle/C;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic onStart(Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/lifecycle/h;->onStart(Landroidx/lifecycle/C;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic onStop(Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/lifecycle/h;->onStop(Landroidx/lifecycle/C;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
