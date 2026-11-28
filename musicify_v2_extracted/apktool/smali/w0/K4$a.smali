.class public final Lw0/K4$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw0/K4;->invoke(Li1/E;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/q<",
        "LO/E0;",
        "LU0/c;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.material3.SliderKt$sliderTapModifier$1$1"
    f = "Slider.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public synthetic a:J

.field public final synthetic b:Lw0/M4;


# direct methods
.method public constructor <init>(Lw0/M4;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw0/M4;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lw0/K4$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw0/K4$a;->b:Lw0/M4;

    .line 2
    .line 3
    const/4 p1, 0x3

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LO/E0;

    .line 2
    .line 3
    check-cast p2, LU0/c;

    .line 4
    .line 5
    iget-wide p1, p2, LU0/c;->a:J

    .line 6
    .line 7
    check-cast p3, Lkotlin/coroutines/Continuation;

    .line 8
    .line 9
    new-instance v0, Lw0/K4$a;

    .line 10
    .line 11
    iget-object p0, p0, Lw0/K4$a;->b:Lw0/M4;

    .line 12
    .line 13
    invoke-direct {v0, p0, p3}, Lw0/K4$a;-><init>(Lw0/M4;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    iput-wide p1, v0, Lw0/K4$a;->a:J

    .line 17
    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Lw0/K4$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, Lw0/K4$a;->a:J

    .line 7
    .line 8
    iget-object p0, p0, Lw0/K4$a;->b:Lw0/M4;

    .line 9
    .line 10
    iget-object p1, p0, Lw0/M4;->m:LO/D0;

    .line 11
    .line 12
    sget-object v2, LO/D0;->Vertical:LO/D0;

    .line 13
    .line 14
    if-ne p1, v2, :cond_0

    .line 15
    .line 16
    const-wide v2, 0xffffffffL

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    and-long/2addr v0, v2

    .line 22
    long-to-int p1, v0

    .line 23
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-boolean p1, p0, Lw0/M4;->j:Z

    .line 29
    .line 30
    const/16 v2, 0x20

    .line 31
    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    iget-object p1, p0, Lw0/M4;->h:Lz0/A0;

    .line 35
    .line 36
    invoke-virtual {p1}, Lz0/q1;->p()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    int-to-float p1, p1

    .line 41
    shr-long/2addr v0, v2

    .line 42
    long-to-int v0, v0

    .line 43
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    sub-float/2addr p1, v0

    .line 48
    goto :goto_0

    .line 49
    :cond_1
    shr-long/2addr v0, v2

    .line 50
    long-to-int p1, v0

    .line 51
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    :goto_0
    iget-object v0, p0, Lw0/M4;->p:Lz0/z0;

    .line 56
    .line 57
    invoke-virtual {v0}, Lz0/p1;->a()F

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    sub-float/2addr p1, v0

    .line 62
    iget-object p0, p0, Lw0/M4;->q:Lz0/z0;

    .line 63
    .line 64
    invoke-virtual {p0, p1}, Lz0/p1;->o(F)V

    .line 65
    .line 66
    .line 67
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 68
    .line 69
    return-object p0
.end method
