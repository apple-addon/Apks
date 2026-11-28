.class public final synthetic LY9/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LY9/f;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(LY9/f;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LY9/d;->a:LY9/f;

    .line 5
    .line 6
    iput p2, p0, LY9/d;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 2
    .line 3
    const-string v0, "listener"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LY9/d;->a:LY9/f;

    .line 9
    .line 10
    iget p0, p0, LY9/d;->b:I

    .line 11
    .line 12
    invoke-interface {p1, v0, p0, p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackStateChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;II)V

    .line 13
    .line 14
    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    .line 17
    return-object p0
.end method
