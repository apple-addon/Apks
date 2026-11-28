.class public final LV/Z$a;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV/Z;->a(LK/O0;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.lazy.grid.LazyGridState"
    f = "LazyGridState.kt"
    l = {
        0x1f0,
        0x1f2
    }
    m = "scroll"
    v = 0x1
.end annotation


# instance fields
.field public a:LK/O0;

.field public b:Loi/p;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:LV/Z;

.field public e:I


# direct methods
.method public constructor <init>(LV/Z;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV/Z;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LV/Z$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LV/Z$a;->d:LV/Z;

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
    iput-object p1, p0, LV/Z$a;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LV/Z$a;->e:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LV/Z$a;->e:I

    .line 9
    .line 10
    iget-object p1, p0, LV/Z$a;->d:LV/Z;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, v0, p0}, LV/Z;->a(LK/O0;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
