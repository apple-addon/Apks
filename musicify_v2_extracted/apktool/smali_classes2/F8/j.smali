.class public final LF8/j;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.download.v3.producer.HlsDownloadAssetHandler"
    f = "HlsDownloadAssetHandler.kt"
    l = {
        0x80
    }
    m = "setAssetData"
.end annotation


# instance fields
.field public a:LF8/k;

.field public b:Landroid/net/Uri;

.field public c:Landroid/net/Uri;

.field public d:Ljava/lang/Integer;

.field public e:Lcom/apple/android/music/playback/player/HlsPlaylistData;

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LF8/k;

.field public h:I


# direct methods
.method public constructor <init>(LF8/k;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF8/j;->g:LF8/k;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, LF8/j;->f:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LF8/j;->h:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LF8/j;->h:I

    .line 9
    .line 10
    iget-object p1, p0, LF8/j;->g:LF8/k;

    .line 11
    .line 12
    invoke-virtual {p1, p0}, LF8/k;->k(Lgi/c;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
