.class public final LG9/r;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.medialibrary.playlistedit.anthem.AnthemSessionRepository"
    f = "AnthemSessionRepository.kt"
    l = {
        0x5e
    }
    m = "queryAnthem"
.end annotation


# instance fields
.field public a:LG9/s;

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:LG9/s;

.field public d:I


# direct methods
.method public constructor <init>(LG9/s;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG9/r;->c:LG9/s;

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
    iput-object p1, p0, LG9/r;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LG9/r;->d:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LG9/r;->d:I

    .line 9
    .line 10
    const/4 v6, 0x0

    .line 11
    const/4 v7, 0x0

    .line 12
    iget-object v0, p0, LG9/r;->c:LG9/s;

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
    invoke-virtual/range {v0 .. v10}, LG9/s;->e(Ljava/lang/String;LK9/a;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method
