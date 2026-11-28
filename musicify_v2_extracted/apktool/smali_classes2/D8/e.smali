.class public final LD8/e;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.download.v3.lyrics.LyricsDownloader"
    f = "LyricsDownloader.kt"
    l = {
        0x7d,
        0x83,
        0x84
    }
    m = "writeLyricsDataToFile"
.end annotation


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:Landroid/content/Context;

.field public d:Ljava/io/File;

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LD8/c;

.field public g:I


# direct methods
.method public constructor <init>(LD8/c;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LD8/e;->f:LD8/c;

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
    iput-object p1, p0, LD8/e;->e:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LD8/e;->g:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LD8/e;->g:I

    .line 9
    .line 10
    iget-object p1, p0, LD8/e;->f:LD8/c;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {p1, v0, v0, p0}, LD8/c;->a(LD8/c;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
