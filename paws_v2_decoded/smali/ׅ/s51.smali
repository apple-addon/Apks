.class public final Lׅ/s51;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Landroid/view/View;

.field public B:I

.field public X:Lׅ/bj0;

.field public x:Z

.field public А:I

.field public В:I

.field public Х:Lׅ/bj0;

.field public final х:Lׅ/bx;


# direct methods
.method public constructor <init>(Z)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lׅ/s51;->B:I

    .line 6
    .line 7
    new-instance v0, Lׅ/bx;

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-direct {v0, v1, v1}, Lׅ/bx;-><init>(IZ)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lׅ/s51;->х:Lׅ/bx;

    .line 14
    .line 15
    iput-boolean p1, p0, Lׅ/s51;->x:Z

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final A(Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lׅ/s51;->Х()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/s51;->A:Landroid/view/View;

    .line 5
    .line 6
    iput p2, p0, Lׅ/s51;->А:I

    .line 7
    .line 8
    iget-boolean p2, p0, Lׅ/s51;->x:Z

    .line 9
    .line 10
    if-nez p2, :cond_0

    .line 11
    .line 12
    const/4 p2, 0x0

    .line 13
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final B(I)Lׅ/bj0;
    .locals 1

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    new-instance p1, Lׅ/bj0;

    .line 7
    .line 8
    invoke-direct {p1}, Lׅ/bj0;-><init>()V

    .line 9
    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    iget-object p1, p0, Lׅ/s51;->X:Lׅ/bj0;

    .line 13
    .line 14
    if-nez p1, :cond_1

    .line 15
    .line 16
    new-instance p1, Lׅ/bj0;

    .line 17
    .line 18
    invoke-direct {p1}, Lׅ/bj0;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lׅ/s51;->X:Lׅ/bj0;

    .line 22
    .line 23
    :cond_1
    return-object p1

    .line 24
    :cond_2
    iget-object p1, p0, Lׅ/s51;->Х:Lׅ/bj0;

    .line 25
    .line 26
    if-nez p1, :cond_3

    .line 27
    .line 28
    new-instance p1, Lׅ/bj0;

    .line 29
    .line 30
    invoke-direct {p1}, Lׅ/bj0;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Lׅ/s51;->Х:Lׅ/bj0;

    .line 34
    .line 35
    :cond_3
    return-object p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 10

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v0, v1}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget v1, p0, Lׅ/s51;->В:I

    .line 14
    .line 15
    iget v2, p0, Lׅ/s51;->B:I

    .line 16
    .line 17
    iget-object v3, p0, Lׅ/s51;->A:Landroid/view/View;

    .line 18
    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    iget v4, p0, Lׅ/s51;->А:I

    .line 22
    .line 23
    invoke-static {v3, v4}, Lcom/maxmpz/utils/AUtils;->i(Landroid/view/View;I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget v3, p0, Lׅ/s51;->А:I

    .line 29
    .line 30
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-static {v3, v4}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    const-string v4, "0x"

    .line 39
    .line 40
    invoke-static {v4, v3}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    :goto_0
    iget-boolean v4, p0, Lׅ/s51;->x:Z

    .line 45
    .line 46
    iget-object v5, p0, Lׅ/s51;->Х:Lׅ/bj0;

    .line 47
    .line 48
    iget-object v6, p0, Lׅ/s51;->X:Lׅ/bj0;

    .line 49
    .line 50
    iget-object v7, p0, Lׅ/s51;->A:Landroid/view/View;

    .line 51
    .line 52
    new-instance v8, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    const-string v9, "PowerListItem@"

    .line 55
    .line 56
    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string v0, " mPos="

    .line 63
    .line 64
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    const-string v0, " mViewPoolPos="

    .line 71
    .line 72
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    const-string v0, " mType="

    .line 79
    .line 80
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    const-string v0, " isOutOfView="

    .line 87
    .line 88
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    const-string v0, " res1="

    .line 95
    .line 96
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    const-string v0, " res2="

    .line 103
    .line 104
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    const-string v0, " mView="

    .line 111
    .line 112
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    return-object v0
.end method

.method public final А()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/s51;->Х:Lׅ/bj0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/bj0;->А()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lׅ/s51;->X:Lׅ/bj0;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Lׅ/bj0;->А()V

    .line 13
    .line 14
    .line 15
    :cond_1
    return-void
.end method

.method public final В(I)Lׅ/bj0;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lׅ/s51;->Х:Lׅ/bj0;

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    if-ne p1, v0, :cond_1

    .line 8
    .line 9
    iget-object p1, p0, Lׅ/s51;->X:Lׅ/bj0;

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_1
    const/4 p1, 0x0

    .line 13
    return-object p1
.end method

.method public final Х()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/s51;->A:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    instance-of v1, v0, Lׅ/dh0;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    move-object v1, v0

    .line 10
    check-cast v1, Lׅ/dh0;

    .line 11
    .line 12
    invoke-interface {v1}, Lׅ/dh0;->g()V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget v1, p0, Lׅ/s51;->А:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lׅ/s51;->А()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Landroid/view/ViewGroup;

    .line 25
    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    invoke-virtual {v2, v0}, Landroid/view/ViewGroup;->removeViewInLayout(Landroid/view/View;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    const/4 v2, -0x1

    .line 32
    iput v2, p0, Lׅ/s51;->А:I

    .line 33
    .line 34
    const/4 v2, 0x0

    .line 35
    iput-object v2, p0, Lׅ/s51;->A:Landroid/view/View;

    .line 36
    .line 37
    sget v3, Lׅ/u62;->B:I

    .line 38
    .line 39
    instance-of v3, v0, Lׅ/t62;

    .line 40
    .line 41
    if-eqz v3, :cond_2

    .line 42
    .line 43
    move-object v2, v0

    .line 44
    check-cast v2, Lׅ/t62;

    .line 45
    .line 46
    invoke-interface {v2}, Lׅ/t62;->M0()Lׅ/u62;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    goto :goto_0

    .line 51
    :cond_2
    const v3, 0x7f0d01d5

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v3}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    instance-of v4, v3, Lׅ/u62;

    .line 59
    .line 60
    if-eqz v4, :cond_3

    .line 61
    .line 62
    move-object v2, v3

    .line 63
    check-cast v2, Lׅ/u62;

    .line 64
    .line 65
    :cond_3
    :goto_0
    if-eqz v2, :cond_4

    .line 66
    .line 67
    invoke-virtual {v2, v0, v1}, Lׅ/u62;->А(Landroid/view/View;I)Z

    .line 68
    .line 69
    .line 70
    :cond_4
    return-void
.end method

.method public final х(Z)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/s51;->x:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_3

    .line 4
    .line 5
    iput-boolean p1, p0, Lׅ/s51;->x:Z

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/s51;->A:Landroid/view/View;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    const/4 v1, 0x4

    .line 14
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    instance-of v1, v0, Lׅ/ah0;

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    check-cast v0, Lׅ/ah0;

    .line 22
    .line 23
    invoke-interface {v0, p0}, Lׅ/ah0;->b1(Lׅ/s51;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v1, 0x0

    .line 28
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    if-eqz p1, :cond_3

    .line 32
    .line 33
    invoke-virtual {p0}, Lׅ/s51;->А()V

    .line 34
    .line 35
    .line 36
    iget p1, p0, Lׅ/s51;->В:I

    .line 37
    .line 38
    if-ltz p1, :cond_2

    .line 39
    .line 40
    const/high16 p1, -0x80000000

    .line 41
    .line 42
    iput p1, p0, Lׅ/s51;->В:I

    .line 43
    .line 44
    :cond_2
    iget-object p1, p0, Lׅ/s51;->х:Lׅ/bx;

    .line 45
    .line 46
    invoke-virtual {p1}, Lׅ/bx;->clear()V

    .line 47
    .line 48
    .line 49
    :cond_3
    return-void
.end method
