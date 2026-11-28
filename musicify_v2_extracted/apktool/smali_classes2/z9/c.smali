.class public final Lz9/c;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.mediaapi.others.MediaApiUrlUtil"
    f = "MediaApiUrlUtil.kt"
    l = {
        0x4d
    }
    m = "fetchRegexMapIfNeeded"
.end annotation


# instance fields
.field public synthetic a:Ljava/lang/Object;

.field public final synthetic b:Lz9/b;

.field public c:I


# direct methods
.method public constructor <init>(Lz9/b;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lz9/c;->b:Lz9/b;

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
    iput-object p1, p0, Lz9/c;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lz9/c;->c:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lz9/c;->c:I

    .line 9
    .line 10
    sget-object p1, Lz9/b;->a:Lz9/b;

    .line 11
    .line 12
    iget-object p1, p0, Lz9/c;->b:Lz9/b;

    .line 13
    .line 14
    invoke-virtual {p1, p0}, Lz9/b;->a(Lgi/c;)Ljava/io/Serializable;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
