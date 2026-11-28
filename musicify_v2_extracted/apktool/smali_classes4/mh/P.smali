.class public final Lmh/P;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "dev.chrisbanes.haze.RenderScriptBlurEffect"
    f = "RenderScriptBlurEffect.kt"
    l = {
        0xb9,
        0xc1
    }
    m = "updateSurface"
.end annotation


# instance fields
.field public a:Lmh/M;

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/String;

.field public f:F

.field public g:I

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic j:Lmh/M;

.field public k:I


# direct methods
.method public constructor <init>(Lmh/M;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lmh/P;->j:Lmh/M;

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
    .locals 2

    .line 1
    iput-object p1, p0, Lmh/P;->h:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lmh/P;->k:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lmh/P;->k:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iget-object v0, p0, Lmh/P;->j:Lmh/M;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-static {v0, v1, p1, p0}, Lmh/M;->c(Lmh/M;LY0/e;FLgi/c;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
