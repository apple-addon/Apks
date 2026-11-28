.class public final Lw0/C0;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.material3.DateInputKt$DateInputTextField$5$1"
    f = "DateInput.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/Long;

.field public final synthetic b:Lx0/M;

.field public final synthetic c:Lx0/T;

.field public final synthetic d:Ljava/util/Locale;

.field public final synthetic e:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "LE1/L;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Long;Lx0/M;Lx0/T;Ljava/util/Locale;Lz0/t0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Long;",
            "Lx0/M;",
            "Lx0/T;",
            "Ljava/util/Locale;",
            "Lz0/t0<",
            "LE1/L;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lw0/C0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw0/C0;->a:Ljava/lang/Long;

    .line 2
    .line 3
    iput-object p2, p0, Lw0/C0;->b:Lx0/M;

    .line 4
    .line 5
    iput-object p3, p0, Lw0/C0;->c:Lx0/T;

    .line 6
    .line 7
    iput-object p4, p0, Lw0/C0;->d:Ljava/util/Locale;

    .line 8
    .line 9
    iput-object p5, p0, Lw0/C0;->e:Lz0/t0;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lw0/C0;

    .line 2
    .line 3
    iget-object v4, p0, Lw0/C0;->d:Ljava/util/Locale;

    .line 4
    .line 5
    iget-object v5, p0, Lw0/C0;->e:Lz0/t0;

    .line 6
    .line 7
    iget-object v1, p0, Lw0/C0;->a:Ljava/lang/Long;

    .line 8
    .line 9
    iget-object v2, p0, Lw0/C0;->b:Lx0/M;

    .line 10
    .line 11
    iget-object v3, p0, Lw0/C0;->c:Lx0/T;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lw0/C0;-><init>(Ljava/lang/Long;Lx0/M;Lx0/T;Ljava/util/Locale;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lw0/C0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lw0/C0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lw0/C0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lw0/C0;->a:Ljava/lang/Long;

    .line 7
    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    iget-object p1, p0, Lw0/C0;->c:Lx0/T;

    .line 15
    .line 16
    iget-object v2, p0, Lw0/C0;->b:Lx0/M;

    .line 17
    .line 18
    iget-object v3, p0, Lw0/C0;->d:Ljava/util/Locale;

    .line 19
    .line 20
    iget-object p1, p1, Lx0/T;->c:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {v2, v0, v1, p1, v3}, Lx0/M;->a(JLjava/lang/String;Ljava/util/Locale;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    new-instance v0, LE1/L;

    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_0

    .line 33
    .line 34
    sget-wide v1, Lz1/W;->b:J

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    invoke-static {v1, v2}, LNj/u0;->d(II)J

    .line 46
    .line 47
    .line 48
    move-result-wide v1

    .line 49
    :goto_0
    const/4 v3, 0x4

    .line 50
    invoke-direct {v0, v3, v1, v2, p1}, LE1/L;-><init>(IJLjava/lang/String;)V

    .line 51
    .line 52
    .line 53
    sget-object p1, Lw0/D0;->a:LS/T0;

    .line 54
    .line 55
    iget-object p0, p0, Lw0/C0;->e:Lz0/t0;

    .line 56
    .line 57
    invoke-interface {p0, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 61
    .line 62
    return-object p0
.end method
