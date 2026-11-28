.class public final Ln9/c;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.mediaapi.audioanalysis.AudioAnalysisHolder"
    f = "AudioAnalysisHolder.kt"
    l = {
        0xa8,
        0xab
    }
    m = "fetchAudioAnalysisInternal"
.end annotation


# instance fields
.field public a:Ln9/d;

.field public b:Lo9/g;

.field public c:Lo9/a;

.field public d:Ljava/util/ArrayList;

.field public e:Ljava/util/ArrayList;

.field public f:Z

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ln9/d;

.field public j:I


# direct methods
.method public constructor <init>(Ln9/d;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ln9/c;->h:Ln9/d;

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
    .locals 2

    .line 1
    iput-object p1, p0, Ln9/c;->g:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Ln9/c;->j:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Ln9/c;->j:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    const/4 v0, 0x0

    .line 12
    iget-object v1, p0, Ln9/c;->h:Ln9/d;

    .line 13
    .line 14
    invoke-virtual {v1, p1, p1, v0, p0}, Ln9/d;->c(Ljava/util/List;Lo9/g;ZLgi/c;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
