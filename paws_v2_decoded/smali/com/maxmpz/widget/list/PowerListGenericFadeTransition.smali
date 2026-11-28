.class public final Lcom/maxmpz/widget/list/PowerListGenericFadeTransition;
.super Lcom/maxmpz/widget/list/PowerListTransitionBase;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/list/TransType$TransTypeFade;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/widget/list/PowerListTransitionBase;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final B(Lcom/maxmpz/widget/list/PowerList;Lׅ/k32;IIZZLׅ/f32;)Z
    .locals 0

    .line 1
    iput-object p7, p0, Lcom/maxmpz/widget/list/PowerListTransitionBase;->B:Lׅ/f32;

    .line 2
    .line 3
    if-eqz p2, :cond_2

    .line 4
    .line 5
    move-object p3, p2

    .line 6
    iget-object p2, p1, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 7
    .line 8
    const/4 p4, 0x1

    .line 9
    move-object p7, p0

    .line 10
    invoke-virtual/range {p2 .. p7}, Lׅ/l32;->В(Lׅ/k32;ZZZLcom/maxmpz/widget/list/PowerListTransitionBase;)Z

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    if-eqz p2, :cond_3

    .line 15
    .line 16
    iget-object p1, p1, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 17
    .line 18
    invoke-virtual {p1}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    iget-object p1, p1, Lׅ/ej0;->А:Lׅ/rt;

    .line 23
    .line 24
    iget-object p1, p1, Lׅ/rt;->X:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p1, Lׅ/aj0;

    .line 27
    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    instance-of p3, p2, Lׅ/ti0;

    .line 31
    .line 32
    if-eqz p3, :cond_0

    .line 33
    .line 34
    check-cast p2, Lׅ/ti0;

    .line 35
    .line 36
    invoke-interface {p2}, Lׅ/ti0;->у()V

    .line 37
    .line 38
    .line 39
    :cond_0
    instance-of p2, p1, Lׅ/ti0;

    .line 40
    .line 41
    if-eqz p2, :cond_1

    .line 42
    .line 43
    check-cast p1, Lׅ/ti0;

    .line 44
    .line 45
    invoke-interface {p1}, Lׅ/ti0;->у()V

    .line 46
    .line 47
    .line 48
    :cond_1
    const/4 p1, 0x1

    .line 49
    return p1

    .line 50
    :cond_2
    move-object p7, p0

    .line 51
    :cond_3
    const/4 p1, 0x0

    .line 52
    iput-object p1, p7, Lcom/maxmpz/widget/list/PowerListTransitionBase;->B:Lׅ/f32;

    .line 53
    .line 54
    const/4 p1, 0x0

    .line 55
    return p1
.end method
