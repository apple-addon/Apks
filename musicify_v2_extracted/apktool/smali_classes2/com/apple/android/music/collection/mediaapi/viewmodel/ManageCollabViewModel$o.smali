.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->startListeningCloudServiceEvents()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LDh/e;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$o;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p1, Lv6/c;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object v1, p1, Lv6/c;->c:Lv6/d;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move-object v1, v0

    .line 13
    :goto_0
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    iget-object v1, p1, Lv6/c;->c:Lv6/d;

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-object v1, v0

    .line 22
    :goto_1
    sget-object v2, Lv6/d;->UPDATED_PLAYLIST:Lv6/d;

    .line 23
    .line 24
    if-eq v1, v2, :cond_3

    .line 25
    .line 26
    if-eqz p1, :cond_2

    .line 27
    .line 28
    iget-object v0, p1, Lv6/c;->c:Lv6/d;

    .line 29
    .line 30
    :cond_2
    sget-object v1, Lv6/d;->MUTATED_PLAYLIST:Lv6/d;

    .line 31
    .line 32
    if-ne v0, v1, :cond_4

    .line 33
    .line 34
    :cond_3
    iget-wide v0, p1, Lv6/c;->a:J

    .line 35
    .line 36
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$o;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getPlaylistCollectionItemView()Lcom/apple/android/music/model/Playlist;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v2}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 43
    .line 44
    .line 45
    move-result-wide v2

    .line 46
    cmp-long v0, v0, v2

    .line 47
    .line 48
    if-nez v0, :cond_4

    .line 49
    .line 50
    const/4 v0, 0x4

    .line 51
    iget p1, p1, Lv6/c;->b:I

    .line 52
    .line 53
    if-ne p1, v0, :cond_4

    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getCollabActionsLiveData()Landroidx/lifecycle/H;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    const/16 v0, 0x8

    .line 60
    .line 61
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-static {p0, p1, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->access$post(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    :cond_4
    return-void
.end method
