.class public final Lw9/Q$f;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw9/Q;->f0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.mediaapi.network.MediaApiImpl"
    f = "MediaApiImpl.kt"
    l = {
        0x499,
        0x4a7,
        0x4ae,
        0x4ae
    }
    m = "getStoreFrontIdentifier"
.end annotation


# instance fields
.field public a:Lw9/Q;

.field public b:Lx9/P0;

.field public c:Ljava/lang/Long;

.field public d:Ljava/lang/String;

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lw9/Q;

.field public g:I


# direct methods
.method public constructor <init>(Lw9/Q;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw9/Q;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lw9/Q$f;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw9/Q$f;->f:Lw9/Q;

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
    iput-object p1, p0, Lw9/Q$f;->e:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lw9/Q$f;->g:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lw9/Q$f;->g:I

    .line 9
    .line 10
    iget-object p1, p0, Lw9/Q$f;->f:Lw9/Q;

    .line 11
    .line 12
    invoke-virtual {p1, p0}, Lw9/Q;->f0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
