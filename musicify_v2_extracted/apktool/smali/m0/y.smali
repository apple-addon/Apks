.class public final Lm0/y;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState"
    f = "TextFieldSelectionState.kt"
    l = {
        0x608,
        0x60a,
        0x60a
    }
    m = "paste"
    v = 0x1
.end annotation


# instance fields
.field public a:LM/a;

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lm0/q;

.field public d:I


# direct methods
.method public constructor <init>(Lm0/q;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm0/y;->c:Lm0/q;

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
    iput-object p1, p0, Lm0/y;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lm0/y;->d:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lm0/y;->d:I

    .line 9
    .line 10
    iget-object p1, p0, Lm0/y;->c:Lm0/q;

    .line 11
    .line 12
    invoke-virtual {p1, p0}, Lm0/q;->s(Lgi/c;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
