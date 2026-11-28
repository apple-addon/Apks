.class public final Lׅ/d4;
.super Lcom/maxmpz/widget/list/PowerList;
.source "_"


# instance fields
.field public final q:I

.field public final r:Ljava/util/ArrayList;

.field public s:[Z

.field public t:I

.field public u:Ljava/util/ArrayList;

.field public v:Z

.field public final w:Lׅ/c4;


# direct methods
.method public constructor <init>(Lcom/maxmpz/widget/app/AlertDialogActivity;I)V
    .locals 5

    .line 1
    const v0, 0x7f0e00bb

    .line 2
    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {p0, p1, v1, v2, v0}, Lcom/maxmpz/widget/list/PowerList;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 7
    .line 8
    .line 9
    iput p2, p0, Lׅ/d4;->q:I

    .line 10
    .line 11
    invoke-static {p1}, Lׅ/oz1;->B(Landroid/content/Context;)Lׅ/u62;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    new-instance v0, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lׅ/d4;->r:Ljava/util/ArrayList;

    .line 21
    .line 22
    const/4 v0, -0x1

    .line 23
    iput v0, p0, Lׅ/d4;->t:I

    .line 24
    .line 25
    new-instance v0, Lׅ/c4;

    .line 26
    .line 27
    invoke-direct {v0, p1, p0, p2}, Lׅ/c4;-><init>(Lcom/maxmpz/widget/app/AlertDialogActivity;Lׅ/d4;Lׅ/u62;)V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lׅ/d4;->w:Lׅ/c4;

    .line 31
    .line 32
    const/4 p2, 0x1

    .line 33
    invoke-virtual {p0, p2}, Landroid/view/View;->setNestedScrollingEnabled(Z)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, p2}, Lcom/maxmpz/widget/list/PowerList;->setVerticalScrollBarEnabled(Z)V

    .line 37
    .line 38
    .line 39
    new-instance v3, Lׅ/m62;

    .line 40
    .line 41
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    invoke-virtual {v4}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    iget v4, v4, Landroid/util/DisplayMetrics;->density:F

    .line 50
    .line 51
    invoke-direct {v3, p2, v1, p2, v4}, Lׅ/k0;-><init>(ILׅ/xk;ZF)V

    .line 52
    .line 53
    .line 54
    new-instance p2, Lׅ/z12;

    .line 55
    .line 56
    new-instance v1, Lׅ/k90;

    .line 57
    .line 58
    new-instance v4, Lׅ/qo;

    .line 59
    .line 60
    invoke-direct {v4, p1}, Lׅ/qo;-><init>(Landroid/content/Context;)V

    .line 61
    .line 62
    .line 63
    invoke-direct {v1, v4, v2}, Lׅ/k90;-><init>(Lׅ/qo;Z)V

    .line 64
    .line 65
    .line 66
    invoke-direct {p2, v1}, Lׅ/z12;-><init>(Lׅ/fc;)V

    .line 67
    .line 68
    .line 69
    iget-object p1, p0, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 70
    .line 71
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, v3, v0, p2}, Lׅ/l32;->Х(Lׅ/aj0;Lׅ/a61;Lׅ/x61;)V

    .line 75
    .line 76
    .line 77
    return-void
.end method


# virtual methods
.method public final k0([Ljava/lang/CharSequence;[Ljava/lang/CharSequence;[I[I)V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/d4;->r:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lkotlin/collections/CollectionsKt;->A(Ljava/util/List;[Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz p2, :cond_3

    .line 9
    .line 10
    array-length v3, p2

    .line 11
    array-length v4, p1

    .line 12
    if-ne v3, v4, :cond_3

    .line 13
    .line 14
    iget-object v3, p0, Lׅ/d4;->u:Ljava/util/ArrayList;

    .line 15
    .line 16
    if-nez v3, :cond_0

    .line 17
    .line 18
    new-instance v3, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v3, p0, Lׅ/d4;->u:Ljava/util/ArrayList;

    .line 24
    .line 25
    :cond_0
    array-length v4, p2

    .line 26
    const/4 v5, 0x0

    .line 27
    :goto_0
    if-ge v5, v4, :cond_2

    .line 28
    .line 29
    invoke-static {v5, v3}, Lkotlin/collections/CollectionsKt;->Р(ILjava/util/List;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v6

    .line 33
    check-cast v6, Lׅ/d31;

    .line 34
    .line 35
    if-nez v6, :cond_1

    .line 36
    .line 37
    new-instance v6, Lׅ/d31;

    .line 38
    .line 39
    invoke-direct {v6}, Lׅ/d31;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-interface {v3, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    :cond_1
    aget-object v7, p2, v5

    .line 46
    .line 47
    iput-object v7, v6, Lׅ/d31;->B:Ljava/lang/CharSequence;

    .line 48
    .line 49
    add-int/lit8 v5, v5, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    iput-boolean v2, p0, Lׅ/d4;->v:Z

    .line 53
    .line 54
    :cond_3
    if-eqz p3, :cond_7

    .line 55
    .line 56
    array-length p2, p3

    .line 57
    array-length v3, p1

    .line 58
    if-ne p2, v3, :cond_7

    .line 59
    .line 60
    iget-object p2, p0, Lׅ/d4;->u:Ljava/util/ArrayList;

    .line 61
    .line 62
    if-nez p2, :cond_4

    .line 63
    .line 64
    new-instance p2, Ljava/util/ArrayList;

    .line 65
    .line 66
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 67
    .line 68
    .line 69
    iput-object p2, p0, Lׅ/d4;->u:Ljava/util/ArrayList;

    .line 70
    .line 71
    :cond_4
    array-length v3, p3

    .line 72
    const/4 v4, 0x0

    .line 73
    :goto_1
    if-ge v4, v3, :cond_6

    .line 74
    .line 75
    invoke-static {v4, p2}, Lkotlin/collections/CollectionsKt;->Р(ILjava/util/List;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    check-cast v5, Lׅ/d31;

    .line 80
    .line 81
    if-nez v5, :cond_5

    .line 82
    .line 83
    new-instance v5, Lׅ/d31;

    .line 84
    .line 85
    invoke-direct {v5}, Lׅ/d31;-><init>()V

    .line 86
    .line 87
    .line 88
    invoke-interface {p2, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    :cond_5
    aget v6, p3, v4

    .line 92
    .line 93
    iput v6, v5, Lׅ/d31;->А:I

    .line 94
    .line 95
    add-int/lit8 v4, v4, 0x1

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_6
    iput-boolean v2, p0, Lׅ/d4;->v:Z

    .line 99
    .line 100
    :cond_7
    if-eqz p4, :cond_a

    .line 101
    .line 102
    array-length p2, p4

    .line 103
    array-length p1, p1

    .line 104
    if-ne p2, p1, :cond_a

    .line 105
    .line 106
    iget-object p1, p0, Lׅ/d4;->u:Ljava/util/ArrayList;

    .line 107
    .line 108
    if-nez p1, :cond_8

    .line 109
    .line 110
    new-instance p1, Ljava/util/ArrayList;

    .line 111
    .line 112
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 113
    .line 114
    .line 115
    iput-object p1, p0, Lׅ/d4;->u:Ljava/util/ArrayList;

    .line 116
    .line 117
    :cond_8
    array-length p2, p4

    .line 118
    :goto_2
    if-ge v1, p2, :cond_a

    .line 119
    .line 120
    invoke-static {v1, p1}, Lkotlin/collections/CollectionsKt;->Р(ILjava/util/List;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p3

    .line 124
    check-cast p3, Lׅ/d31;

    .line 125
    .line 126
    if-nez p3, :cond_9

    .line 127
    .line 128
    new-instance p3, Lׅ/d31;

    .line 129
    .line 130
    invoke-direct {p3}, Lׅ/d31;-><init>()V

    .line 131
    .line 132
    .line 133
    invoke-interface {p1, p3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    :cond_9
    aget v2, p4, v1

    .line 137
    .line 138
    iput v2, p3, Lׅ/d31;->В:I

    .line 139
    .line 140
    add-int/lit8 v1, v1, 0x1

    .line 141
    .line 142
    goto :goto_2

    .line 143
    :cond_a
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 144
    .line 145
    .line 146
    move-result p1

    .line 147
    iget-object p2, p0, Lׅ/d4;->w:Lׅ/c4;

    .line 148
    .line 149
    invoke-virtual {p2, p1}, Lׅ/a61;->p(I)V

    .line 150
    .line 151
    .line 152
    return-void
.end method

.method public final u(Lׅ/s51;)V
    .locals 5

    .line 1
    iget-object v0, p1, Lׅ/s51;->A:Landroid/view/View;

    .line 2
    .line 3
    const-string v1, "null cannot be cast to non-null type com.maxmpz.widget.base.FastLayout"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    check-cast v0, Lcom/maxmpz/widget/base/FastLayout;

    .line 9
    .line 10
    const v1, 0x7f0d01f0

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;

    .line 18
    .line 19
    iget-object v1, p0, Lׅ/d4;->s:[Z

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->isChecked()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_2

    .line 29
    .line 30
    iget-object v1, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 31
    .line 32
    invoke-virtual {v1}, Lׅ/ej0;->X()I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    iget v4, p0, Lׅ/d4;->t:I

    .line 37
    .line 38
    if-ltz v4, :cond_0

    .line 39
    .line 40
    if-ge v4, v3, :cond_0

    .line 41
    .line 42
    invoke-virtual {v1}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    iget v4, p0, Lׅ/d4;->t:I

    .line 47
    .line 48
    invoke-virtual {v1, v3, v4}, Lׅ/ej0;->у(Lׅ/aj0;I)Lׅ/s51;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    if-eqz v1, :cond_0

    .line 53
    .line 54
    iget-object v1, v1, Lׅ/s51;->A:Landroid/view/View;

    .line 55
    .line 56
    instance-of v3, v1, Lׅ/tk;

    .line 57
    .line 58
    if-eqz v3, :cond_0

    .line 59
    .line 60
    check-cast v1, Lׅ/tk;

    .line 61
    .line 62
    const/4 v3, 0x0

    .line 63
    invoke-interface {v1, v3, v2}, Lׅ/tk;->Q0(ZZ)Z

    .line 64
    .line 65
    .line 66
    :cond_0
    invoke-virtual {v0, v2}, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->setChecked(Z)V

    .line 67
    .line 68
    .line 69
    iget v0, p1, Lׅ/s51;->В:I

    .line 70
    .line 71
    iput v0, p0, Lׅ/d4;->t:I

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    invoke-virtual {v0}, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->isChecked()Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    xor-int/2addr v1, v2

    .line 79
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->setChecked(Z)V

    .line 80
    .line 81
    .line 82
    iget-object v0, p0, Lׅ/d4;->s:[Z

    .line 83
    .line 84
    if-eqz v0, :cond_2

    .line 85
    .line 86
    iget v2, p1, Lׅ/s51;->В:I

    .line 87
    .line 88
    aput-boolean v1, v0, v2

    .line 89
    .line 90
    :cond_2
    :goto_0
    invoke-super {p0, p1}, Lcom/maxmpz/widget/list/PowerList;->u(Lׅ/s51;)V

    .line 91
    .line 92
    .line 93
    return-void
.end method
