.class public final LG9/n;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.medialibrary.playlistedit.anthem.AnthemSessionManagerImpl"
    f = "AnthemSessionManagerImpl.kt"
    l = {
        0x104,
        0x10b
    }
    m = "resolveMediaEntitiesForRevisionTracks"
.end annotation


# instance fields
.field public a:LG9/g;

.field public b:Lcom/apple/android/music/mediaapi/models/anthem/Revision;

.field public c:Ljava/util/List;

.field public d:Ljava/lang/Object;

.field public e:Ljava/util/ArrayList;

.field public f:Ljava/util/LinkedHashMap;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LG9/g;

.field public j:I


# direct methods
.method public constructor <init>(LG9/g;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG9/n;->h:LG9/g;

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
    iput-object p1, p0, LG9/n;->g:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LG9/n;->j:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LG9/n;->j:I

    .line 9
    .line 10
    iget-object p1, p0, LG9/n;->h:LG9/g;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, LG9/g;->i(Lcom/apple/android/music/mediaapi/models/anthem/Revision;Lgi/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
