.class public final synthetic Lw7/k0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(ZLcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lw7/k0;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lw7/k0;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 7
    .line 8
    iput p3, p0, Lw7/k0;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lw7/k0;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lw7/k0;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 6
    .line 7
    iget p0, p0, Lw7/k0;->c:I

    .line 8
    .line 9
    invoke-virtual {v0, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->onSuggestedSongClicked(I)V

    .line 10
    .line 11
    .line 12
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    .line 14
    return-object p0
.end method
