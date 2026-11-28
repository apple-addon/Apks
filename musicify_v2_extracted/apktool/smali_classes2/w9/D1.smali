.class public final Lw9/D1;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.mediaapi.network.MediaApiImpl"
    f = "MediaApiImpl.kt"
    l = {
        0x4c2,
        0x4c3
    }
    m = "onAuthError"
.end annotation


# instance fields
.field public a:Lw9/Q;

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lw9/Q;

.field public d:I


# direct methods
.method public constructor <init>(Lw9/Q;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw9/D1;->c:Lw9/Q;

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
    iput-object p1, p0, Lw9/D1;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lw9/D1;->d:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lw9/D1;->d:I

    .line 9
    .line 10
    sget-object p1, Lw9/Q;->x:Lgk/r;

    .line 11
    .line 12
    iget-object p1, p0, Lw9/D1;->c:Lw9/Q;

    .line 13
    .line 14
    invoke-virtual {p1, p0}, Lw9/Q;->I0(Lgi/c;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
