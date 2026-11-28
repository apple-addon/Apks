.class public final synthetic Lo7/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;

.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo7/b;->a:Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;

    .line 5
    .line 6
    iput-object p2, p0, Lo7/b;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p3, p0, Lo7/b;->c:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;

    .line 9
    .line 10
    iput p4, p0, Lo7/b;->d:I

    .line 11
    .line 12
    iput-object p5, p0, Lo7/b;->e:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 7

    .line 1
    iget-object v1, p0, Lo7/b;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    iget-object v2, p0, Lo7/b;->c:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;

    .line 4
    .line 5
    iget-object v0, p0, Lo7/b;->a:Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;

    .line 6
    .line 7
    iget v3, p0, Lo7/b;->d:I

    .line 8
    .line 9
    iget-object v4, p0, Lo7/b;->e:Ljava/lang/String;

    .line 10
    .line 11
    move-object v5, p1

    .line 12
    move v6, p2

    .line 13
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->a(Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;ILjava/lang/String;Landroid/widget/CompoundButton;Z)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
