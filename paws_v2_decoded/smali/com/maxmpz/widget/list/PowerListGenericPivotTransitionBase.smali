.class public abstract Lcom/maxmpz/widget/list/PowerListGenericPivotTransitionBase;
.super Lcom/maxmpz/widget/list/PowerListTransitionBase;
.source "_"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/maxmpz/widget/list/PowerListGenericPivotTransitionBase$PowerListBackGenericPivotTransition;,
        Lcom/maxmpz/widget/list/PowerListGenericPivotTransitionBase$PowerListForwardGenericPivotTransition;
    }
.end annotation


# instance fields
.field public final A:Z


# direct methods
.method public constructor <init>(Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/widget/list/PowerListTransitionBase;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/maxmpz/widget/list/PowerListGenericPivotTransitionBase;->A:Z

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final B(Lcom/maxmpz/widget/list/PowerList;Lׅ/k32;IIZZLׅ/f32;)Z
    .locals 8

    .line 1
    iput-object p7, p0, Lcom/maxmpz/widget/list/PowerListTransitionBase;->B:Lׅ/f32;

    .line 2
    .line 3
    if-eqz p2, :cond_0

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
    if-eqz p2, :cond_1

    .line 15
    .line 16
    iget-object p1, p1, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 17
    .line 18
    invoke-virtual {p1}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object p1, p1, Lׅ/ej0;->А:Lׅ/rt;

    .line 23
    .line 24
    iget-object p1, p1, Lׅ/rt;->X:Ljava/lang/Object;

    .line 25
    .line 26
    move-object v1, p1

    .line 27
    check-cast v1, Lׅ/aj0;

    .line 28
    .line 29
    iget-boolean v7, p7, Lcom/maxmpz/widget/list/PowerListGenericPivotTransitionBase;->A:Z

    .line 30
    .line 31
    xor-int/lit8 v6, v7, 0x1

    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    const/4 v3, 0x0

    .line 35
    const/4 v4, 0x0

    .line 36
    const/4 v5, 0x0

    .line 37
    invoke-static/range {v0 .. v7}, Lׅ/pl2;->A(Lׅ/aj0;Lׅ/aj0;IIIIZZ)V

    .line 38
    .line 39
    .line 40
    const/4 p1, 0x1

    .line 41
    return p1

    .line 42
    :cond_0
    move-object p7, p0

    .line 43
    :cond_1
    const/4 p1, 0x0

    .line 44
    iput-object p1, p7, Lcom/maxmpz/widget/list/PowerListTransitionBase;->B:Lׅ/f32;

    .line 45
    .line 46
    const/4 p1, 0x0

    .line 47
    return p1
.end method
