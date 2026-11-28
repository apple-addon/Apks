.class public final Lׅ/a4;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/View$OnLayoutChangeListener;


# instance fields
.field public final synthetic A:I

.field public final synthetic B:Lׅ/d4;


# direct methods
.method public constructor <init>(Lׅ/d4;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/a4;->B:Lׅ/d4;

    .line 5
    .line 6
    iput p2, p0, Lׅ/a4;->A:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onLayoutChange(Landroid/view/View;IIIIIIII)V
    .locals 0

    .line 1
    sub-int/2addr p4, p2

    .line 2
    if-lez p4, :cond_2

    .line 3
    .line 4
    sub-int/2addr p5, p3

    .line 5
    if-lez p5, :cond_2

    .line 6
    .line 7
    iget-object p1, p0, Lׅ/a4;->B:Lׅ/d4;

    .line 8
    .line 9
    iget-object p2, p1, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 10
    .line 11
    invoke-virtual {p2}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iget-object p3, p2, Lׅ/aj0;->B:Lׅ/p9;

    .line 16
    .line 17
    invoke-virtual {p3}, Lׅ/p9;->B()I

    .line 18
    .line 19
    .line 20
    move-result p3

    .line 21
    iget p4, p0, Lׅ/a4;->A:I

    .line 22
    .line 23
    if-lt p4, p3, :cond_0

    .line 24
    .line 25
    iget-object p2, p2, Lׅ/aj0;->B:Lׅ/p9;

    .line 26
    .line 27
    invoke-virtual {p2}, Lׅ/p9;->А()I

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    if-lt p4, p2, :cond_1

    .line 32
    .line 33
    :cond_0
    invoke-virtual {p1, p4}, Lcom/maxmpz/widget/list/PowerList;->A(I)V

    .line 34
    .line 35
    .line 36
    :cond_1
    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 37
    .line 38
    .line 39
    :cond_2
    return-void
.end method
