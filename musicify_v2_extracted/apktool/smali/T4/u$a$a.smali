.class public final LT4/u$a$a;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LT4/u$a;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.paging.FlowExtKt$simpleRunningReduce$1$1"
    f = "FlowExt.kt"
    l = {
        0x49,
        0x4c
    }
    m = "emit"
.end annotation


# instance fields
.field public a:LT4/u$a;

.field public b:Lkotlin/jvm/internal/F;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:LT4/u$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LT4/u$a<",
            "TT;>;"
        }
    .end annotation
.end field

.field public e:I


# direct methods
.method public constructor <init>(LT4/u$a;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT4/u$a<",
            "-TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LT4/u$a$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LT4/u$a$a;->d:LT4/u$a;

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
    iput-object p1, p0, LT4/u$a$a;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LT4/u$a$a;->e:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LT4/u$a$a;->e:I

    .line 9
    .line 10
    iget-object p1, p0, LT4/u$a$a;->d:LT4/u$a;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, LT4/u$a;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
