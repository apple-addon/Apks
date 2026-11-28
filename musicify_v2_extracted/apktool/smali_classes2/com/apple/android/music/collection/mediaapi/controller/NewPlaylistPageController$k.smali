.class public final Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/text/TextWatcher;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;-><init>(Landroid/content/Context;Lo7/J;Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$k;->a:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final afterTextChanged(Landroid/text/Editable;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$k;->a:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->getSession()LJ9/a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    sget-object v0, LJ6/f$a;->PLAYLIST_DESCRIPTION:LJ6/f$a;

    .line 8
    .line 9
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getViewModel$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getUserPlaylistDescription()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-interface {p1, v0, v1}, LJ9/a;->setPlaylistProperty(LJ6/f$a;Ljava/lang/String;)Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 18
    .line 19
    .line 20
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getViewModel$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getUserPlaylistDescription()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$k;->a:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getViewModel$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-nez p1, :cond_1

    .line 14
    .line 15
    :cond_0
    const-string p1, ""

    .line 16
    .line 17
    :cond_1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->setUserPlaylistDescription(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
