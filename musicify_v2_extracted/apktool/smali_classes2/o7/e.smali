.class public final synthetic Lo7/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo7/e;->a:Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;

    .line 5
    .line 6
    iput-object p2, p0, Lo7/e;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p3, p0, Lo7/e;->c:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;

    .line 9
    .line 10
    iput-object p4, p0, Lo7/e;->d:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 7

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lq7/e;

    .line 3
    .line 4
    move-object v5, p2

    .line 5
    check-cast v5, Lq7/d$a;

    .line 6
    .line 7
    iget-object v0, p0, Lo7/e;->a:Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;

    .line 8
    .line 9
    iget-object v1, p0, Lo7/e;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 10
    .line 11
    iget-object v2, p0, Lo7/e;->c:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;

    .line 12
    .line 13
    iget-object v3, p0, Lo7/e;->d:Ljava/lang/String;

    .line 14
    .line 15
    move v6, p3

    .line 16
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->e(Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;Ljava/lang/String;Lq7/e;Lq7/d$a;I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
