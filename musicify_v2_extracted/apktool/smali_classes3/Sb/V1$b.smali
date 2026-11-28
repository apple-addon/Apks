.class public final LSb/V1$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/s;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LSb/V1;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LSb/O1;Loi/l;Lz0/n;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/s<",
        "LK/v1;",
        "Landroid/view/Surface;",
        "Ljava/lang/Integer;",
        "Ljava/lang/Integer;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.ui.component.MotionTextureViewKt$MotionTextureView$3$1$1"
    f = "MotionTextureView.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public synthetic a:LK/v1;

.field public synthetic b:Landroid/view/Surface;

.field public synthetic c:I

.field public synthetic d:I

.field public final synthetic e:LRb/q;

.field public final synthetic f:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "LRb/q;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

.field public final synthetic h:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LSb/P1;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LRb/q;Lz0/t0;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;Loi/l;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LRb/q;",
            "Lz0/t0<",
            "LRb/q;",
            ">;",
            "Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;",
            "Loi/l<",
            "-",
            "LSb/P1;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LSb/V1$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LSb/V1$b;->e:LRb/q;

    .line 2
    .line 3
    iput-object p2, p0, LSb/V1$b;->f:Lz0/t0;

    .line 4
    .line 5
    iput-object p3, p0, LSb/V1$b;->g:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 6
    .line 7
    iput-object p4, p0, LSb/V1$b;->h:Loi/l;

    .line 8
    .line 9
    const/4 p1, 0x5

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LSb/V1$b;->a:LK/v1;

    .line 7
    .line 8
    iget-object v2, p0, LSb/V1$b;->b:Landroid/view/Surface;

    .line 9
    .line 10
    iget v0, p0, LSb/V1$b;->c:I

    .line 11
    .line 12
    iget v1, p0, LSb/V1$b;->d:I

    .line 13
    .line 14
    move v3, v1

    .line 15
    iget-object v1, p0, LSb/V1$b;->e:LRb/q;

    .line 16
    .line 17
    invoke-virtual {v1, v2, v0, v3}, LRb/q;->d(Landroid/view/Surface;II)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, LSb/V1$b;->f:Lz0/t0;

    .line 21
    .line 22
    invoke-interface {v0, v1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    new-instance v0, LCk/d;

    .line 26
    .line 27
    iget-object v4, p0, LSb/V1$b;->h:Loi/l;

    .line 28
    .line 29
    iget-object v5, p0, LSb/V1$b;->f:Lz0/t0;

    .line 30
    .line 31
    iget-object v3, p0, LSb/V1$b;->g:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 32
    .line 33
    invoke-direct/range {v0 .. v5}, LCk/d;-><init>(LRb/q;Landroid/view/Surface;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;Loi/l;Lz0/t0;)V

    .line 34
    .line 35
    .line 36
    invoke-interface {p1, v0}, LK/w1;->b(LCk/d;)V

    .line 37
    .line 38
    .line 39
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    .line 41
    return-object p0
.end method

.method public final k(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LK/v1;

    .line 2
    .line 3
    check-cast p2, Landroid/view/Surface;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    check-cast p4, Ljava/lang/Number;

    .line 12
    .line 13
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result p4

    .line 17
    move-object v5, p5

    .line 18
    check-cast v5, Lkotlin/coroutines/Continuation;

    .line 19
    .line 20
    new-instance v0, LSb/V1$b;

    .line 21
    .line 22
    iget-object v1, p0, LSb/V1$b;->e:LRb/q;

    .line 23
    .line 24
    iget-object v3, p0, LSb/V1$b;->g:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 25
    .line 26
    iget-object v4, p0, LSb/V1$b;->h:Loi/l;

    .line 27
    .line 28
    iget-object v2, p0, LSb/V1$b;->f:Lz0/t0;

    .line 29
    .line 30
    invoke-direct/range {v0 .. v5}, LSb/V1$b;-><init>(LRb/q;Lz0/t0;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 31
    .line 32
    .line 33
    iput-object p1, v0, LSb/V1$b;->a:LK/v1;

    .line 34
    .line 35
    iput-object p2, v0, LSb/V1$b;->b:Landroid/view/Surface;

    .line 36
    .line 37
    iput p3, v0, LSb/V1$b;->c:I

    .line 38
    .line 39
    iput p4, v0, LSb/V1$b;->d:I

    .line 40
    .line 41
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    .line 43
    invoke-virtual {v0, p0}, LSb/V1$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0
.end method
