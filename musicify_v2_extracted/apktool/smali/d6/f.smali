.class public final Ld6/f;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "coil.intercept.EngineInterceptor"
    f = "EngineInterceptor.kt"
    l = {
        0x4b
    }
    m = "intercept"
.end annotation


# instance fields
.field public a:Ld6/a;

.field public b:Ld6/i$a;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ld6/a;

.field public e:I


# direct methods
.method public constructor <init>(Ld6/a;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ld6/f;->d:Ld6/a;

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
    iput-object p1, p0, Ld6/f;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Ld6/f;->e:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Ld6/f;->e:I

    .line 9
    .line 10
    iget-object p1, p0, Ld6/f;->d:Ld6/a;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, Ld6/a;->a(Ld6/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
