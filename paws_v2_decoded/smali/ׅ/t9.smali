.class public final Lׅ/t9;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/em1;
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final A:J

.field public final B:Lcom/maxmpz/audioplayer/dialogs/InfoActivity;

.field public H:Z

.field public K:Lׅ/mm1;

.field public final X:Ljava/lang/String;

.field public final x:I

.field public final y:Lcom/maxmpz/widget/base/DialogBehavior;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/dialogs/InfoActivity;JLjava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/t9;->B:Lcom/maxmpz/audioplayer/dialogs/InfoActivity;

    .line 5
    .line 6
    iput-wide p2, p0, Lׅ/t9;->A:J

    .line 7
    .line 8
    iput-object p4, p0, Lׅ/t9;->X:Ljava/lang/String;

    .line 9
    .line 10
    iput p5, p0, Lׅ/t9;->x:I

    .line 11
    .line 12
    invoke-static {p1}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Lׅ/t9;->y:Lcom/maxmpz/widget/base/DialogBehavior;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final synthetic B(Lׅ/rm1;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lׅ/t9;->H:Z

    .line 3
    .line 4
    iget-object v0, p0, Lׅ/t9;->K:Lׅ/mm1;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    check-cast v0, Lׅ/rm1;

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Lׅ/rm1;->l(Lׅ/em1;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    iput-object v0, p0, Lׅ/t9;->K:Lׅ/mm1;

    .line 15
    .line 16
    iget-object v0, p0, Lׅ/t9;->y:Lcom/maxmpz/widget/base/DialogBehavior;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {v0, v1, p1}, Lcom/maxmpz/widget/base/DialogBehavior;->d(ZZ)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final В(Lׅ/rm1;ZII)V
    .locals 1

    .line 1
    iget-object p1, p0, Lׅ/t9;->y:Lcom/maxmpz/widget/base/DialogBehavior;

    .line 2
    .line 3
    iget p1, p1, Lcom/maxmpz/widget/base/DialogBehavior;->f:I

    .line 4
    .line 5
    const/4 p4, 0x2

    .line 6
    const/4 v0, 0x0

    .line 7
    if-eq p1, p4, :cond_1

    .line 8
    .line 9
    iget-object p1, p0, Lׅ/t9;->K:Lׅ/mm1;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    check-cast p1, Lׅ/rm1;

    .line 14
    .line 15
    invoke-virtual {p1, p0}, Lׅ/rm1;->l(Lׅ/em1;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    iput-object v0, p0, Lׅ/t9;->K:Lׅ/mm1;

    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    if-eqz p2, :cond_4

    .line 22
    .line 23
    const p1, 0x7f0d0156

    .line 24
    .line 25
    .line 26
    if-eq p3, p1, :cond_2

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    iget-object p1, p0, Lׅ/t9;->K:Lׅ/mm1;

    .line 30
    .line 31
    if-eqz p1, :cond_3

    .line 32
    .line 33
    check-cast p1, Lׅ/rm1;

    .line 34
    .line 35
    invoke-virtual {p1, p0}, Lׅ/rm1;->l(Lׅ/em1;)V

    .line 36
    .line 37
    .line 38
    :cond_3
    iput-object v0, p0, Lׅ/t9;->K:Lׅ/mm1;

    .line 39
    .line 40
    iget-object p1, p0, Lׅ/t9;->B:Lcom/maxmpz/audioplayer/dialogs/InfoActivity;

    .line 41
    .line 42
    const p2, 0x7f0d05e4

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, p2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    new-instance p2, Lׅ/Н;

    .line 50
    .line 51
    const/16 p3, 0x8

    .line 52
    .line 53
    invoke-direct {p2, p3, p0}, Lׅ/Н;-><init>(ILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, p2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 57
    .line 58
    .line 59
    :cond_4
    :goto_0
    return-void
.end method
