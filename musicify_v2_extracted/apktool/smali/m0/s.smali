.class public final Lm0/s;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState"
    f = "TextFieldSelectionState.kt"
    l = {
        0x2a4
    }
    m = "detectCursorHandleDragGestures"
    v = 0x1
.end annotation


# instance fields
.field public a:Lkotlin/jvm/internal/E;

.field public b:Lkotlin/jvm/internal/E;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lm0/q;

.field public e:I


# direct methods
.method public constructor <init>(Lm0/q;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm0/s;->d:Lm0/q;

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
    iput-object p1, p0, Lm0/s;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lm0/s;->e:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lm0/s;->e:I

    .line 9
    .line 10
    iget-object p1, p0, Lm0/s;->d:Lm0/q;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {p1, v0, p0}, Lm0/q;->a(Lm0/q;Li1/E;Lgi/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
