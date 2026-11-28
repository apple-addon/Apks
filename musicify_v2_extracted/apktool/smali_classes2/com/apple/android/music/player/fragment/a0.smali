.class public final Lcom/apple/android/music/player/fragment/a0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/a0;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/a0;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 2
    .line 3
    sget-object p1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->o1:Ljava/lang/String;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->C2(Z)V

    .line 7
    .line 8
    .line 9
    sget-object p0, Lja/i0;->a:Lja/i0;

    .line 10
    .line 11
    monitor-enter p0

    .line 12
    :try_start_0
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 13
    .line 14
    sput-object p1, Lja/i0;->o:Ljava/lang/Boolean;

    .line 15
    .line 16
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    monitor-exit p0

    .line 19
    invoke-static {}, Lja/i0;->h()Lja/E0;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    sget-object v0, Lja/i0;->d:LO2/e$a;

    .line 24
    .line 25
    invoke-virtual {p0, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    monitor-exit p0

    .line 31
    throw p1
.end method
