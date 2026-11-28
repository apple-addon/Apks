.class public final Lcom/apple/android/music/player/fragment/D$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/D;->a()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/D;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/D;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/D$a;->a:Lcom/apple/android/music/player/fragment/D;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/D$a;->a:Lcom/apple/android/music/player/fragment/D;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/D;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->U0:Z

    .line 7
    .line 8
    return-void
.end method
