.class Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$37;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$37;->this$0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChanged(Ljava/lang/Boolean;)V
    .locals 11

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$37;->this$0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    iget-object v0, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    .line 4
    iget-boolean v2, v0, Lcom/apple/android/music/player/i1;->e:Z

    if-eq v2, v1, :cond_0

    .line 5
    iput-boolean v1, v0, Lcom/apple/android/music/player/i1;->e:Z

    .line 6
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$f;->d()I

    move-result v1

    const/4 v2, 0x0

    .line 7
    sget-object v3, Lcom/apple/android/music/player/i1;->i:Ljava/lang/String;

    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView$f;->a:Landroidx/recyclerview/widget/RecyclerView$g;

    invoke-virtual {v0, v2, v1, v3}, Landroidx/recyclerview/widget/RecyclerView$g;->d(IILjava/lang/Object;)V

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$37;->this$0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    if-eqz v1, :cond_2

    .line 9
    iget-object v0, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Z0:Lcom/apple/android/music/ttml/f;

    invoke-virtual {v0}, Lcom/apple/android/music/ttml/f;->b()Lcom/apple/android/music/ttml/g;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->getInstance()Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    move-result-object v0

    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->setIsPronunciationDisplayed(Z)V

    .line 11
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->o1:Ljava/lang/String;

    .line 12
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$37;->this$0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->r2(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;)LN8/e;

    move-result-object v1

    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->TOGGLE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 14
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    if-eqz p0, :cond_1

    const-string p0, "ShowPronunciation"

    :goto_0
    move-object v4, p0

    goto :goto_1

    :cond_1
    const-string p0, "HidePronunciation"

    goto :goto_0

    :goto_1
    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    .line 15
    const-string v9, "contextualAction"

    const/4 v10, 0x0

    invoke-static/range {v1 .. v10}, Lcom/apple/android/music/metrics/c;->g(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    :cond_2
    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$37;->onChanged(Ljava/lang/Boolean;)V

    return-void
.end method
