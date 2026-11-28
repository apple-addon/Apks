.class public final Ljb/r;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.storeapi.TokenProvider"
    f = "TokenProvider.kt"
    l = {
        0x1c,
        0x1d
    }
    m = "mut"
.end annotation


# instance fields
.field public synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljb/s;

.field public c:I


# direct methods
.method public constructor <init>(Ljb/s;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljb/s;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljb/r;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ljb/r;->b:Ljb/s;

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
    iput-object p1, p0, Ljb/r;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Ljb/r;->c:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Ljb/r;->c:I

    .line 9
    .line 10
    iget-object p1, p0, Ljb/r;->b:Ljb/s;

    .line 11
    .line 12
    invoke-virtual {p1, p0}, Ljb/s;->d(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
