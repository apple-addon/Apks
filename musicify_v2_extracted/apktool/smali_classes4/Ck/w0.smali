.class public final LCk/w0;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "sh.calvin.reorderable.Scroller"
    f = "Scroller.kt"
    l = {
        0xae,
        0xb4,
        0xc3
    }
    m = "scrollLoop"
.end annotation


# instance fields
.field public a:LCk/u0;

.field public b:LCk/u0$b;

.field public c:LCk/u0$a;

.field public d:Loi/a;

.field public e:F

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LCk/u0;

.field public h:I


# direct methods
.method public constructor <init>(LCk/u0;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LCk/w0;->g:LCk/u0;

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
    iput-object p1, p0, LCk/w0;->f:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LCk/w0;->h:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LCk/w0;->h:I

    .line 9
    .line 10
    iget-object p1, p0, LCk/w0;->g:LCk/u0;

    .line 11
    .line 12
    invoke-static {p1, p0}, LCk/u0;->a(LCk/u0;Lgi/c;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
