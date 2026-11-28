.class public final LD8/h;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.download.v3.lyrics.OfflineLyricsDownloaderWrapper"
    f = "OfflineLyricsDownloaderWrapper.kt"
    l = {
        0xc1
    }
    m = "updateLyricsStateInMediaLibrary"
.end annotation


# instance fields
.field public a:LD8/f;

.field public b:Ljava/lang/String;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:LD8/f;

.field public e:I


# direct methods
.method public constructor <init>(LD8/f;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LD8/h;->d:LD8/f;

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
    iput-object p1, p0, LD8/h;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LD8/h;->e:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LD8/h;->e:I

    .line 9
    .line 10
    sget-object p1, LD8/f;->a:LD8/f;

    .line 11
    .line 12
    iget-object p1, p0, LD8/h;->d:LD8/f;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p1, v0, v0, p0}, LD8/f;->e(Lcom/apple/android/music/model/BaseContentItem;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method
