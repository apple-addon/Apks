.class public final Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$setupListeners$3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "LI7/b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0008\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "com/apple/android/music/library2/LibraryRecyclerContentFragment$setupListeners$3",
        "Landroidx/lifecycle/K;",
        "LI7/b;",
        "e",
        "",
        "onChanged",
        "(LI7/b;)V",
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
.field final synthetic this$0:Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$setupListeners$3;->this$0:Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChanged(LI7/b;)V
    .locals 1

    if-eqz p1, :cond_0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$setupListeners$3;->this$0:Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

    .line 3
    sget v0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->d0:I

    .line 4
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->onSubscriptionStatusUpdateEvent(LI7/b;)V

    :cond_0
    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LI7/b;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$setupListeners$3;->onChanged(LI7/b;)V

    return-void
.end method
