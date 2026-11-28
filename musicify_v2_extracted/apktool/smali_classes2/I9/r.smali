.class public final LI9/r;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl"
    f = "MediaApiPlaylistSessionImpl.kt"
    l = {
        0x5af
    }
    m = "selectEntitiesSync"
.end annotation


# instance fields
.field public a:LI9/d;

.field public b:Ljava/util/List;

.field public c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public d:Lkotlin/jvm/internal/B;

.field public e:Z

.field public f:Z

.field public g:I

.field public h:I

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:LI9/d;

.field public l:I


# direct methods
.method public constructor <init>(LI9/d;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI9/r;->k:LI9/d;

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
    .locals 8

    .line 1
    iput-object p1, p0, LI9/r;->j:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LI9/r;->l:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LI9/r;->l:I

    .line 9
    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x0

    .line 12
    iget-object v0, p0, LI9/r;->k:LI9/d;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v4, 0x0

    .line 18
    move-object v7, p0

    .line 19
    invoke-virtual/range {v0 .. v7}, LI9/d;->m(Ljava/util/ArrayList;Lcom/apple/android/music/mediaapi/models/MediaEntity;ZIIZLgi/c;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method
