.class public final Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->onCreate(Landroid/os/Bundle;)V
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
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$e;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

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
    if-eqz p1, :cond_4

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$e;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 8
    .line 9
    if-eqz v0, :cond_4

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
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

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
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 36
    .line 37
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    if-eqz v0, :cond_4

    .line 42
    .line 43
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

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
    if-eqz v0, :cond_4

    .line 58
    .line 59
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 60
    .line 61
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-nez v0, :cond_2

    .line 74
    .line 75
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->o1:Ljava/lang/String;

    .line 76
    .line 77
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 78
    .line 79
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n1:Lcom/apple/android/music/utils/W0;

    .line 86
    .line 87
    invoke-virtual {v0}, Lcom/apple/android/music/utils/W0;->invoke()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 91
    .line 92
    check-cast p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 93
    .line 94
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BaseContentItem;->overwriteLibraryDataFrom(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 95
    .line 96
    .line 97
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 98
    .line 99
    const/high16 v0, -0x40800000    # -1.0f

    .line 100
    .line 101
    invoke-interface {p1, v0}, Lcom/apple/android/music/model/CollectionItemView;->setProgress(F)V

    .line 102
    .line 103
    .line 104
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 105
    .line 106
    iget-object p1, p1, Lq8/X4;->b0:Landroid/widget/ImageView;

    .line 107
    .line 108
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 109
    .line 110
    if-eqz p0, :cond_3

    .line 111
    .line 112
    const/4 p0, 0x1

    .line 113
    goto :goto_0

    .line 114
    :cond_3
    const/4 p0, 0x0

    .line 115
    :goto_0
    invoke-virtual {p1, p0}, Landroid/view/View;->setEnabled(Z)V

    .line 116
    .line 117
    .line 118
    :cond_4
    return-void
.end method
