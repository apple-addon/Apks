.class public final LI9/d$e;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI9/d;->x(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl"
    f = "MediaApiPlaylistSessionImpl.kt"
    l = {
        0x2f0
    }
    m = "save"
.end annotation


# instance fields
.field public synthetic a:Ljava/lang/Object;

.field public final synthetic b:LI9/d;

.field public c:I


# direct methods
.method public constructor <init>(LI9/d;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI9/d;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LI9/d$e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI9/d$e;->b:LI9/d;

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
    iput-object p1, p0, LI9/d$e;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LI9/d$e;->c:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LI9/d$e;->c:I

    .line 9
    .line 10
    iget-object p1, p0, LI9/d$e;->b:LI9/d;

    .line 11
    .line 12
    invoke-virtual {p1, p0}, LI9/d;->x(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
