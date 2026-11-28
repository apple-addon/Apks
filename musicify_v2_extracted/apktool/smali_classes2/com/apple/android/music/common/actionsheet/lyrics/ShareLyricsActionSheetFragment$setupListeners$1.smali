.class public final Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$setupListeners$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Lkotlin/Pair<",
        "+",
        "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;",
        "+",
        "Ljava/lang/Exception;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0008\n\u0018\u00002 \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u000c\u0012\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005\u0018\u00010\u00020\u0001J/\u0010\u0008\u001a\u00020\u00072\u001e\u0010\u0006\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u000c\u0012\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "com/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$setupListeners$1",
        "Landroidx/lifecycle/K;",
        "Lkotlin/Pair;",
        "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;",
        "Ljava/lang/Exception;",
        "Lkotlin/Exception;",
        "lyricsResult",
        "",
        "onChanged",
        "(Lkotlin/Pair;)V",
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
.field final synthetic this$0:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$setupListeners$1;->this$0:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lkotlin/Pair;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$setupListeners$1;->onChanged(Lkotlin/Pair;)V

    return-void
.end method

.method public onChanged(Lkotlin/Pair;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/Pair<",
            "+",
            "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;",
            "+",
            "Ljava/lang/Exception;",
            ">;)V"
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->b0:Ljava/lang/String;

    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    if-eqz p1, :cond_9

    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$setupListeners$1;->this$0:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

    .line 4
    invoke-virtual {p1}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    const-wide/16 v2, -0x1

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAdamId()J

    move-result-wide v4

    goto :goto_0

    :cond_0
    move-wide v4, v2

    :goto_0
    const/4 v1, 0x0

    .line 5
    :try_start_0
    iget-object v6, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->L:Lcom/apple/android/music/model/CollectionItemView;

    if-eqz v6, :cond_1

    .line 6
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    move-result-object v6

    const-string v7, "getId(...)"

    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v6}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v2

    goto :goto_1

    :cond_1
    const-string v6, "mItemToShare"

    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    throw v1
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    :catch_0
    :goto_1
    iget-object v6, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->Y:Ljava/lang/Boolean;

    .line 8
    sget-object v7, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_3

    cmp-long v2, v4, v2

    if-nez v2, :cond_2

    goto :goto_2

    :cond_2
    if-eqz v2, :cond_9

    .line 9
    sget-object p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->b0:Ljava/lang/String;

    goto/16 :goto_5

    .line 10
    :cond_3
    :goto_2
    invoke-virtual {p1}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    if-eqz p1, :cond_8

    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->h1()Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;

    move-result-object v2

    .line 12
    invoke-virtual {v2, p1}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->setSongInfo(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)V

    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    move-result-object v2

    invoke-virtual {v2}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getScript()Ljava/lang/String;

    move-result-object v2

    const-string v3, "getScript(...)"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    move-result v2

    iget-object v3, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->H:Ljava/lang/String;

    if-eqz v2, :cond_5

    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    move-result-object v2

    invoke-virtual {v2}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getScriptLanguages()Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;

    move-result-object v2

    const-string v4, "getScriptLanguages(...)"

    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    const-string v4, "query"

    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;->size()J

    move-result-wide v4

    const-wide/16 v6, 0x0

    :goto_3
    cmp-long v8, v6, v4

    if-gez v8, :cond_6

    .line 16
    invoke-virtual {v2, v6, v7}, Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;->get(J)Ljava/lang/String;

    move-result-object v8

    invoke-static {v8, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_4

    goto :goto_4

    :cond_4
    const-wide/16 v8, 0x1

    add-long/2addr v6, v8

    goto :goto_3

    .line 17
    :cond_5
    :goto_4
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    move-result-object p1

    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getScript()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_9

    .line 18
    :cond_6
    sget-object p1, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->b0:Ljava/lang/String;

    .line 19
    iget-object p1, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->Q:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    if-eqz p1, :cond_7

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getLyricsResult()Landroidx/lifecycle/H;

    move-result-object p1

    invoke-virtual {p1, p0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    goto :goto_5

    :cond_7
    const-string p0, "mLyricsViewModel"

    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    throw v1

    .line 21
    :cond_8
    sget-object p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->b0:Ljava/lang/String;

    :cond_9
    :goto_5
    return-void
.end method
