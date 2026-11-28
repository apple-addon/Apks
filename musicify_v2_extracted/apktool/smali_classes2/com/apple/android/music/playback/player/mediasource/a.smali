.class public final synthetic Lcom/apple/android/music/playback/player/mediasource/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/function/Predicate;


# instance fields
.field public final synthetic a:LC9/d;


# direct methods
.method public synthetic constructor <init>(LC9/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/a;->a:LC9/d;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final test(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/a;->a:LC9/d;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;->a(LC9/d;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
