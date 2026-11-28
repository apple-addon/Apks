.class public final Lq0/V;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "androidx.compose.material.FloatingActionButtonElevationAnimatable"
    f = "FloatingActionButton.kt"
    l = {
        0x180
    }
    m = "animateElevation"
    v = 0x1
.end annotation


# instance fields
.field public a:LQ/j;

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lq0/X;

.field public d:I


# direct methods
.method public constructor <init>(Lq0/X;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq0/V;->c:Lq0/X;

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
    iput-object p1, p0, Lq0/V;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lq0/V;->d:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lq0/V;->d:I

    .line 9
    .line 10
    iget-object p1, p0, Lq0/V;->c:Lq0/X;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, Lq0/X;->a(LQ/j;Lgi/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
