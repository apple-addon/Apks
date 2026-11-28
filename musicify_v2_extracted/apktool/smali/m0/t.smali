.class public final Lm0/t;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState"
    f = "TextFieldSelectionState.kt"
    l = {
        0x471
    }
    m = "detectSelectionHandleDragGestures"
    v = 0x1
.end annotation


# instance fields
.field public a:Lkotlin/jvm/internal/E;

.field public b:Lkotlin/jvm/internal/E;

.field public c:Lb0/F0;

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lm0/q;

.field public f:I


# direct methods
.method public constructor <init>(Lm0/q;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm0/t;->e:Lm0/q;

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
    iput-object p1, p0, Lm0/t;->d:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lm0/t;->f:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lm0/t;->f:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iget-object v0, p0, Lm0/t;->e:Lm0/q;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-static {v0, v1, p1, p0}, Lm0/q;->b(Lm0/q;Li1/E;ZLgi/c;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
