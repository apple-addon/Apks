.class public abstract Lcom/maxmpz/widget/list/PowerListZoomTransitionBase;
.super Lcom/maxmpz/widget/list/PowerListTransitionBase;
.source "_"

# interfaces
.implements Lׅ/v22;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/maxmpz/widget/list/PowerListZoomTransitionBase$PowerListZoomInTransition;,
        Lcom/maxmpz/widget/list/PowerListZoomTransitionBase$PowerListZoomOutTransition;,
        Lcom/maxmpz/widget/list/PowerListZoomTransitionBase$PowerListZoomWithTargetZoomTransition;
    }
.end annotation


# instance fields
.field public A:Z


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
.method public final A(Lcom/maxmpz/widget/list/PowerList;FF)V
    .locals 0

    .line 1
    return-void
.end method

.method public final g0(Lcom/maxmpz/widget/list/PowerList;Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/maxmpz/widget/list/PowerListTransitionBase;->g0(Lcom/maxmpz/widget/list/PowerList;Z)V

    .line 2
    .line 3
    .line 4
    sget-object p2, Lׅ/l61;->X:Lׅ/l61;

    .line 5
    .line 6
    invoke-virtual {p1, p2}, Lcom/maxmpz/widget/list/PowerList;->А(Lׅ/l61;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final В()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/list/PowerListZoomTransitionBase;->A:Z

    .line 2
    .line 3
    return v0
.end method

.method public final Х(Lcom/maxmpz/widget/list/PowerList;Lׅ/k32;Lׅ/f32;ZZZ)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    iput-object p3, p0, Lcom/maxmpz/widget/list/PowerListTransitionBase;->B:Lׅ/f32;

    .line 6
    .line 7
    move-object p3, p1

    .line 8
    iget-object p1, p3, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 9
    .line 10
    iget-object v1, p3, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 11
    .line 12
    move p3, p4

    .line 13
    move p4, p5

    .line 14
    move p5, p6

    .line 15
    move-object p6, p0

    .line 16
    invoke-virtual/range {p1 .. p6}, Lׅ/l32;->В(Lׅ/k32;ZZZLcom/maxmpz/widget/list/PowerListTransitionBase;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_7

    .line 21
    .line 22
    invoke-virtual {v1}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iget-object p2, v1, Lׅ/ej0;->А:Lׅ/rt;

    .line 27
    .line 28
    iget-object p2, p2, Lׅ/rt;->X:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast p2, Lׅ/aj0;

    .line 31
    .line 32
    invoke-static {p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iget-object p4, p1, Lׅ/aj0;->B:Lׅ/p9;

    .line 36
    .line 37
    invoke-virtual {p4}, Lׅ/p9;->B()I

    .line 38
    .line 39
    .line 40
    move-result p4

    .line 41
    iget-object p5, p1, Lׅ/aj0;->B:Lׅ/p9;

    .line 42
    .line 43
    invoke-virtual {p5}, Lׅ/p9;->А()I

    .line 44
    .line 45
    .line 46
    move-result p5

    .line 47
    instance-of v2, p2, Lׅ/jo0;

    .line 48
    .line 49
    const/4 v3, 0x1

    .line 50
    if-eqz v2, :cond_1

    .line 51
    .line 52
    move-object p5, p2

    .line 53
    check-cast p5, Lׅ/jo0;

    .line 54
    .line 55
    invoke-virtual {v1}, Lׅ/ej0;->X()I

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    invoke-virtual {p5, p4, v1, v0}, Lׅ/jo0;->a(IIZ)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    if-gt v3, p4, :cond_2

    .line 64
    .line 65
    if-gt p4, p5, :cond_2

    .line 66
    .line 67
    sub-int/2addr p5, p4

    .line 68
    add-int/2addr p5, v3

    .line 69
    div-int/lit8 p5, p5, 0x2

    .line 70
    .line 71
    add-int/2addr p5, p4

    .line 72
    invoke-static {p2, p5}, Lׅ/pl2;->В(Lׅ/aj0;I)Z

    .line 73
    .line 74
    .line 75
    move-result p4

    .line 76
    iput-boolean p4, p6, Lcom/maxmpz/widget/list/PowerListZoomTransitionBase;->A:Z

    .line 77
    .line 78
    :cond_2
    :goto_0
    instance-of p4, p1, Lׅ/vi0;

    .line 79
    .line 80
    if-eqz p4, :cond_3

    .line 81
    .line 82
    check-cast p1, Lׅ/vi0;

    .line 83
    .line 84
    xor-int/lit8 p4, p3, 0x1

    .line 85
    .line 86
    invoke-interface {p1, v0, v0, p4}, Lׅ/vi0;->с(IIZ)V

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_3
    instance-of p4, p1, Lׅ/ti0;

    .line 91
    .line 92
    if-eqz p4, :cond_4

    .line 93
    .line 94
    check-cast p1, Lׅ/ti0;

    .line 95
    .line 96
    invoke-interface {p1}, Lׅ/ti0;->у()V

    .line 97
    .line 98
    .line 99
    :cond_4
    :goto_1
    instance-of p1, p2, Lׅ/vi0;

    .line 100
    .line 101
    if-eqz p1, :cond_5

    .line 102
    .line 103
    check-cast p2, Lׅ/vi0;

    .line 104
    .line 105
    invoke-interface {p2, v0, v0, p3}, Lׅ/vi0;->с(IIZ)V

    .line 106
    .line 107
    .line 108
    return v3

    .line 109
    :cond_5
    instance-of p1, p2, Lׅ/ti0;

    .line 110
    .line 111
    if-eqz p1, :cond_6

    .line 112
    .line 113
    check-cast p2, Lׅ/ti0;

    .line 114
    .line 115
    invoke-interface {p2}, Lׅ/ti0;->у()V

    .line 116
    .line 117
    .line 118
    :cond_6
    return v3

    .line 119
    :cond_7
    const/4 p1, 0x0

    .line 120
    iput-object p1, p6, Lcom/maxmpz/widget/list/PowerListTransitionBase;->B:Lׅ/f32;

    .line 121
    .line 122
    return v0
.end method
