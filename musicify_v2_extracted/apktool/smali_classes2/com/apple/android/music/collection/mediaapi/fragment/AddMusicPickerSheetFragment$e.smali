.class public final Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lb8/c$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$e;->a:Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(F)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v2, "Preview player progress updates "

    .line 8
    .line 9
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {v0, v1}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$e;->a:Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;

    .line 23
    .line 24
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->access$getMViewModel(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;)Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->updatePreviewPlayProgress(F)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
