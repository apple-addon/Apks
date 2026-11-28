.class public final Lׅ/xk;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/yi0;
.implements Lׅ/qt0;


# instance fields
.field public final A:I

.field public final B:I

.field public final H:[Lׅ/s51;

.field public K:Lׅ/ct;

.field public O:Lׅ/К;

.field public P:I

.field public X:I

.field public o:Z

.field public final p:Lׅ/s51;

.field public x:Z

.field public y:I

.field public О:Lׅ/vx1;

.field public final Р:Lׅ/s51;

.field public о:Lׅ/q62;

.field public р:I


# direct methods
.method public constructor <init>(IIII)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p2, p0, Lׅ/xk;->B:I

    .line 5
    .line 6
    iput p3, p0, Lׅ/xk;->A:I

    .line 7
    .line 8
    iput p4, p0, Lׅ/xk;->X:I

    .line 9
    .line 10
    iput p1, p0, Lׅ/xk;->P:I

    .line 11
    .line 12
    new-instance p1, Lׅ/s51;

    .line 13
    .line 14
    const/4 p3, 0x1

    .line 15
    invoke-direct {p1, p3}, Lׅ/s51;-><init>(Z)V

    .line 16
    .line 17
    .line 18
    const/4 p4, -0x2

    .line 19
    iput p4, p1, Lׅ/s51;->В:I

    .line 20
    .line 21
    iput-object p1, p0, Lׅ/xk;->p:Lׅ/s51;

    .line 22
    .line 23
    iget p4, p0, Lׅ/xk;->X:I

    .line 24
    .line 25
    iput p4, p0, Lׅ/xk;->y:I

    .line 26
    .line 27
    const/4 p4, -0x1

    .line 28
    const/4 v0, 0x0

    .line 29
    if-eq p2, p4, :cond_0

    .line 30
    .line 31
    new-instance p2, Lׅ/s51;

    .line 32
    .line 33
    invoke-direct {p2, p3}, Lׅ/s51;-><init>(Z)V

    .line 34
    .line 35
    .line 36
    const/4 p4, -0x5

    .line 37
    iput p4, p2, Lׅ/s51;->В:I

    .line 38
    .line 39
    iput-object p2, p0, Lׅ/xk;->Р:Lׅ/s51;

    .line 40
    .line 41
    const/4 p4, 0x2

    .line 42
    new-array p4, p4, [Lׅ/s51;

    .line 43
    .line 44
    aput-object p1, p4, v0

    .line 45
    .line 46
    aput-object p2, p4, p3

    .line 47
    .line 48
    iput-object p4, p0, Lׅ/xk;->H:[Lׅ/s51;

    .line 49
    .line 50
    return-void

    .line 51
    :cond_0
    const/4 p2, 0x0

    .line 52
    iput-object p2, p0, Lׅ/xk;->Р:Lׅ/s51;

    .line 53
    .line 54
    new-array p2, p3, [Lׅ/s51;

    .line 55
    .line 56
    aput-object p1, p2, v0

    .line 57
    .line 58
    iput-object p2, p0, Lׅ/xk;->H:[Lׅ/s51;

    .line 59
    .line 60
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/xk;->р:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_1

    .line 5
    .line 6
    iget-object v0, p0, Lׅ/xk;->О:Lׅ/vx1;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    check-cast v0, Lcom/maxmpz/widget/player/list/AAImageView;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/player/list/AAImageView;->у(Z)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iput v1, p0, Lׅ/xk;->р:I

    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public final d0(Lׅ/pt0;Lׅ/a61;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/xk;->О:Lׅ/vx1;

    .line 2
    .line 3
    instance-of v1, v0, Lׅ/qt0;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    const-string v1, "null cannot be cast to non-null type com.maxmpz.widget.list.MilkAABackgroundSupport"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast v0, Lׅ/qt0;

    .line 13
    .line 14
    invoke-interface {v0, p1, p2}, Lׅ/qt0;->d0(Lׅ/pt0;Lׅ/a61;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    instance-of v0, p2, Lׅ/xc;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    check-cast p2, Lׅ/xc;

    .line 23
    .line 24
    iget-object v0, p0, Lׅ/xk;->p:Lׅ/s51;

    .line 25
    .line 26
    iget v0, v0, Lׅ/s51;->В:I

    .line 27
    .line 28
    invoke-virtual {p2, v0, p1}, Lׅ/xc;->t(ILׅ/pt0;)I

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    const/4 p2, 0x0

    .line 33
    iput p2, p1, Lׅ/pt0;->B:I

    .line 34
    .line 35
    return-void
.end method

.method public final А()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/xk;->p:Lׅ/s51;

    .line 2
    .line 3
    iget-boolean v1, v0, Lׅ/s51;->x:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, v0, Lׅ/s51;->A:Landroid/view/View;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    return v0

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 15
    return v0
.end method

.method public final В(Lׅ/k0;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/xk;->о:Lׅ/q62;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    iget p1, p0, Lׅ/xk;->y:I

    .line 6
    .line 7
    return p1

    .line 8
    :cond_0
    iget p1, p0, Lׅ/xk;->X:I

    .line 9
    .line 10
    return p1
.end method
