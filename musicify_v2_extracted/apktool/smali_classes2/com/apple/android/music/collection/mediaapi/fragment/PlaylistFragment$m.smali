.class public final Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lb8/c$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$m;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(F)V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$m;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->updatePreviewPlayProgress(F)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
