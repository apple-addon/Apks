.class public final Lw0/X4;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "androidx.compose.material3.SnackbarHostState"
    f = "SnackbarHost.kt"
    l = {
        0x1ac,
        0x1af
    }
    m = "showSnackbar"
.end annotation


# instance fields
.field public a:Lw0/k5;

.field public b:LZj/a;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lw0/W4;

.field public e:I


# direct methods
.method public constructor <init>(Lw0/W4;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw0/W4;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lw0/X4;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw0/X4;->d:Lw0/W4;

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
    iput-object p1, p0, Lw0/X4;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lw0/X4;->e:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lw0/X4;->e:I

    .line 9
    .line 10
    iget-object p1, p0, Lw0/X4;->d:Lw0/W4;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, Lw0/W4;->a(Lw0/W4$b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
