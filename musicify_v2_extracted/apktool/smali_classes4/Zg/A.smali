.class public final LZg/A;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.google.firebase.sessions.SessionFirelogPublisherImpl"
    f = "SessionFirelogPublisher.kt"
    l = {
        0x5e
    }
    m = "shouldLogSession"
.end annotation


# instance fields
.field public a:LZg/z;

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:LZg/z;

.field public d:I


# direct methods
.method public constructor <init>(LZg/z;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZg/A;->c:LZg/z;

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
    iput-object p1, p0, LZg/A;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LZg/A;->d:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LZg/A;->d:I

    .line 9
    .line 10
    iget-object p1, p0, LZg/A;->c:LZg/z;

    .line 11
    .line 12
    invoke-static {p1, p0}, LZg/z;->b(LZg/z;Lgi/c;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
