.class public final Lcom/apple/android/music/player/fragment/O$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/O;->e(Lv5/p;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/O;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/O;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/O$a;->a:Lcom/apple/android/music/player/fragment/O;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/O$a;->a:Lcom/apple/android/music/player/fragment/O;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/O;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 4
    .line 5
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->o1:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m2()V

    .line 8
    .line 9
    .line 10
    return-void
.end method
