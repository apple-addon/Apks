.class public final LG9/k;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.medialibrary.playlistedit.anthem.AnthemSessionManagerImpl"
    f = "AnthemSessionManagerImpl.kt"
    l = {
        0x50,
        0x56
    }
    m = "queryAnthem"
.end annotation


# instance fields
.field public a:LG9/g;

.field public b:LK9/a;

.field public c:Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;

.field public d:LG9/b;

.field public e:LG9/f;

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LG9/g;

.field public h:I


# direct methods
.method public constructor <init>(LG9/g;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG9/k;->g:LG9/g;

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
    .locals 11

    .line 1
    iput-object p1, p0, LG9/k;->f:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LG9/k;->h:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LG9/k;->h:I

    .line 9
    .line 10
    const/4 v6, 0x0

    .line 11
    const/4 v7, 0x0

    .line 12
    iget-object v0, p0, LG9/k;->g:LG9/g;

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
    const/4 v5, 0x0

    .line 19
    const/4 v8, 0x0

    .line 20
    const/4 v9, 0x0

    .line 21
    move-object v10, p0

    .line 22
    invoke-virtual/range {v0 .. v10}, LG9/g;->f(LK9/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lgi/c;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method
