.class public final LI9/q;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl"
    f = "MediaApiPlaylistSessionImpl.kt"
    l = {
        0x34f
    }
    m = "resolveSocialProfileId"
.end annotation


# instance fields
.field public a:LI9/d;

.field public b:Llb/b;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:LI9/d;

.field public e:I


# direct methods
.method public constructor <init>(LI9/d;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI9/q;->d:LI9/d;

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
    iput-object p1, p0, LI9/q;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LI9/q;->e:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LI9/q;->e:I

    .line 9
    .line 10
    iget-object p1, p0, LI9/q;->d:LI9/d;

    .line 11
    .line 12
    invoke-static {p1, p0}, LI9/d;->N(LI9/d;Lgi/c;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
