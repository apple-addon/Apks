.class public final synthetic Lfb/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lfb/c;->a:Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;

    .line 5
    .line 6
    iput-object p2, p0, Lfb/c;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p3, p0, Lfb/c;->c:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onLongClick(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lfb/c;->a:Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;

    .line 2
    .line 3
    iget-object v1, p0, Lfb/c;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    .line 5
    iget-object p0, p0, Lfb/c;->c:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v0, v1, p0, p1}, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->e(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Landroid/view/View;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method
