.class public final synthetic LR1/n$a;
.super Lkotlin/jvm/internal/k;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LR1/n;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1019
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/k;",
        "Loi/p<",
        "LT0/G;",
        "LT0/G;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LT0/G;

    .line 2
    .line 3
    check-cast p2, LT0/G;

    .line 4
    .line 5
    iget-object p0, p0, Lkotlin/jvm/internal/c;->receiver:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, LR1/n;

    .line 8
    .line 9
    iget-boolean v0, p0, LO0/i$c;->H:Z

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-interface {p2}, LT0/G;->a()Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    invoke-interface {p1}, LT0/G;->a()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-ne p2, p1, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 p1, 0x0

    .line 26
    if-eqz p2, :cond_3

    .line 27
    .line 28
    new-instance p2, Lkotlin/jvm/internal/F;

    .line 29
    .line 30
    invoke-direct {p2}, Lkotlin/jvm/internal/F;-><init>()V

    .line 31
    .line 32
    .line 33
    new-instance v0, LR1/o;

    .line 34
    .line 35
    invoke-direct {v0, p2, p0}, LR1/o;-><init>(Lkotlin/jvm/internal/F;LR1/n;)V

    .line 36
    .line 37
    .line 38
    invoke-static {p0, v0}, Lo1/l0;->a(LO0/i$c;Loi/a;)V

    .line 39
    .line 40
    .line 41
    iget-object p2, p2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p2, Lm1/w0;

    .line 44
    .line 45
    if-eqz p2, :cond_2

    .line 46
    .line 47
    invoke-interface {p2}, Lm1/w0;->a()LW/b0;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    :cond_2
    iput-object p1, p0, LR1/n;->T:Lm1/w0$a;

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_3
    iget-object p2, p0, LR1/n;->T:Lm1/w0$a;

    .line 55
    .line 56
    if-eqz p2, :cond_4

    .line 57
    .line 58
    invoke-interface {p2}, Lm1/w0$a;->release()V

    .line 59
    .line 60
    .line 61
    :cond_4
    iput-object p1, p0, LR1/n;->T:Lm1/w0$a;

    .line 62
    .line 63
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 64
    .line 65
    return-object p0
.end method
