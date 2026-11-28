.class public final Lxh/h$a$b;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lxh/h$a;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgi/e;
    c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableKt$restartable$2$1"
    f = "AnchoredDraggable.kt"
    l = {
        0x2d1
    }
    m = "emit"
.end annotation


# instance fields
.field public a:Lxh/h$a;

.field public b:Ljava/lang/Object;

.field public c:LNj/r0;

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lxh/h$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lxh/h$a<",
            "TT;>;"
        }
    .end annotation
.end field

.field public f:I


# direct methods
.method public constructor <init>(Lxh/h$a;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lxh/h$a<",
            "-TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lxh/h$a$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lxh/h$a$b;->e:Lxh/h$a;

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
    iput-object p1, p0, Lxh/h$a$b;->d:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lxh/h$a$b;->f:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lxh/h$a$b;->f:I

    .line 9
    .line 10
    iget-object p1, p0, Lxh/h$a$b;->e:Lxh/h$a;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, Lxh/h$a;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
