.class public final Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$observeChangesForNavigationFragment$4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->observeChangesForNavigationFragment()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Lcom/apple/android/music/library/model/LibraryState;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "com/apple/android/music/medialibrary/BaseLibraryChildrenFragment$observeChangesForNavigationFragment$4",
        "Landroidx/lifecycle/K;",
        "Lcom/apple/android/music/library/model/LibraryState;",
        "libraryState",
        "",
        "onChanged",
        "(Lcom/apple/android/music/library/model/LibraryState;)V",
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
.field final synthetic this$0:Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$observeChangesForNavigationFragment$4;->this$0:Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChanged(Lcom/apple/android/music/library/model/LibraryState;)V
    .locals 6

    const-string v0, "libraryState"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$observeChangesForNavigationFragment$4;->this$0:Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;

    sget v1, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->l:I

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    sget-object v0, Lcom/apple/android/music/library/model/LibraryState;->DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eq p1, v0, :cond_1

    sget-object v3, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    if-ne p1, v3, :cond_0

    goto :goto_0

    :cond_0
    move v3, v2

    goto :goto_1

    :cond_1
    :goto_0
    move v3, v1

    .line 5
    :goto_1
    iget-object v4, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$observeChangesForNavigationFragment$4;->this$0:Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;

    .line 6
    iget-object v5, v4, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->e:Lcom/apple/android/music/library/model/LibraryState;

    if-nez v5, :cond_2

    goto :goto_2

    :cond_2
    if-eq v5, v0, :cond_4

    .line 7
    sget-object v0, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    if-ne v5, v0, :cond_3

    goto :goto_3

    :cond_3
    :goto_2
    move v1, v2

    :cond_4
    :goto_3
    if-eq v3, v1, :cond_5

    .line 8
    invoke-virtual {v4}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->t1()V

    .line 9
    :cond_5
    iget-object p0, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$observeChangesForNavigationFragment$4;->this$0:Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;

    .line 10
    iput-object p1, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->e:Lcom/apple/android/music/library/model/LibraryState;

    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/library/model/LibraryState;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment$observeChangesForNavigationFragment$4;->onChanged(Lcom/apple/android/music/library/model/LibraryState;)V

    return-void
.end method
