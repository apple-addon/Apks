.class public final Lcom/apple/android/music/player/fragment/PlayerMainFragment$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player/fragment/PlayerMainFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/e<",
        "Lcom/apple/android/music/model/CollectionItemView;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerMainFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$c;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    if-eqz p1, :cond_2

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$c;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->M:Lcom/apple/android/music/model/BaseContentItem;

    .line 8
    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    invoke-interface {v0}, Lcom/apple/android/music/model/PlaybackItem;->getPersistentId()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    const-wide/16 v2, 0x0

    .line 16
    .line 17
    cmp-long v0, v0, v2

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->M:Lcom/apple/android/music/model/BaseContentItem;

    .line 22
    .line 23
    invoke-interface {v0}, Lcom/apple/android/music/model/PlaybackItem;->getPersistentId()J

    .line 24
    .line 25
    .line 26
    move-result-wide v0

    .line 27
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 28
    .line 29
    .line 30
    move-result-wide v2

    .line 31
    cmp-long v0, v0, v2

    .line 32
    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->M:Lcom/apple/android/music/model/BaseContentItem;

    .line 36
    .line 37
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->M:Lcom/apple/android/music/model/BaseContentItem;

    .line 44
    .line 45
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_2

    .line 58
    .line 59
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->M:Lcom/apple/android/music/model/BaseContentItem;

    .line 60
    .line 61
    check-cast p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 62
    .line 63
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BaseContentItem;->overwriteLibraryDataFrom(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 64
    .line 65
    .line 66
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->M:Lcom/apple/android/music/model/BaseContentItem;

    .line 67
    .line 68
    const/high16 p1, -0x40800000    # -1.0f

    .line 69
    .line 70
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setProgress(F)V

    .line 71
    .line 72
    .line 73
    :cond_2
    return-void
.end method
