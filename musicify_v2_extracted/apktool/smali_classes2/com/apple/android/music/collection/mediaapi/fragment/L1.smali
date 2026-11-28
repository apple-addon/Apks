.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/L1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/L1;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/f;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 4
    .line 5
    const-string v0, "it"

    .line 6
    .line 7
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/L1;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->H1(Lcom/apple/android/music/collection/mediaapi/viewmodel/f;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
