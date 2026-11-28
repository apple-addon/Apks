.class public final Ll0/n1;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.text.input.internal.TransformedTextFieldState"
    f = "TransformedTextFieldState.kt"
    l = {
        0x2f3
    }
    m = "collectImeNotifications"
    v = 0x1
.end annotation


# instance fields
.field public a:Lk0/e$a;

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ll0/m1;

.field public d:I


# direct methods
.method public constructor <init>(Ll0/m1;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ll0/n1;->c:Ll0/m1;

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
    iput-object p1, p0, Ll0/n1;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Ll0/n1;->d:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Ll0/n1;->d:I

    .line 9
    .line 10
    iget-object p1, p0, Ll0/n1;->c:Ll0/m1;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, Ll0/m1;->b(Ll0/h;Lgi/c;)Lfi/a;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
