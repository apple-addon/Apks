.class public final LF8/d;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.download.v3.producer.DownloadablesFactoryImpl"
    f = "DownloadablesFactoryImpl.kt"
    l = {
        0x109,
        0x10d,
        0x129,
        0x1be,
        0x1e7,
        0x1f2
    }
    m = "fetchAssetData"
.end annotation


# instance fields
.field public a:LF8/b;

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;

.field public f:Lz8/a;

.field public g:Ljava/lang/Object;

.field public h:Ljava/lang/Object;

.field public j:Ljava/lang/String;

.field public k:Ljava/lang/String;

.field public synthetic l:Ljava/lang/Object;

.field public final synthetic x:LF8/b;

.field public y:I


# direct methods
.method public constructor <init>(LF8/b;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF8/d;->x:LF8/b;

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
    .locals 6

    .line 1
    iput-object p1, p0, LF8/d;->l:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LF8/d;->y:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LF8/d;->y:I

    .line 9
    .line 10
    iget-object v0, p0, LF8/d;->x:LF8/b;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v4, 0x0

    .line 16
    move-object v5, p0

    .line 17
    invoke-static/range {v0 .. v5}, LF8/b;->a(LF8/b;Lcom/apple/android/music/download/controller/DownloadService;LH8/b;Ls8/a;Lu8/c;Lgi/c;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method
