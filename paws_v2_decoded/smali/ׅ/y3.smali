.class public Lׅ/y3;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/y1;


# instance fields
.field public A:I

.field public final synthetic B:I

.field public X:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, Lׅ/y3;->B:I

    .line 20
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 21
    iput v0, p0, Lׅ/y3;->A:I

    const/4 v0, 0x0

    .line 22
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lׅ/y3;->X:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(BI)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/y3;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    const/4 v0, 0x6

    iput v0, p0, Lׅ/y3;->B:I

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-lez p1, :cond_0

    .line 8
    new-array p1, p1, [Ljava/lang/Object;

    iput-object p1, p0, Lׅ/y3;->X:Ljava/lang/Object;

    return-void

    .line 9
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "The max pool size must be > 0"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 4

    const/4 v0, 0x0

    iput v0, p0, Lׅ/y3;->B:I

    .line 10
    invoke-static {p1, v0}, Lׅ/z3;->х(Landroid/content/Context;I)I

    move-result v0

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    new-instance v1, Lׅ/u3;

    new-instance v2, Landroid/view/ContextThemeWrapper;

    .line 13
    invoke-static {p1, v0}, Lׅ/z3;->х(Landroid/content/Context;I)I

    move-result v3

    invoke-direct {v2, p1, v3}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    invoke-direct {v1, v2}, Lׅ/u3;-><init>(Landroid/view/ContextThemeWrapper;)V

    iput-object v1, p0, Lׅ/y3;->X:Ljava/lang/Object;

    .line 14
    iput v0, p0, Lׅ/y3;->A:I

    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/common/ConnectionResult;I)V
    .locals 1

    const/16 v0, 0xa

    iput v0, p0, Lׅ/y3;->B:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    iput-object p1, p0, Lׅ/y3;->X:Ljava/lang/Object;

    iput p2, p0, Lׅ/y3;->A:I

    return-void
.end method

.method public constructor <init>(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;I)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Lׅ/y3;->B:I

    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/y3;->X:Ljava/lang/Object;

    iput p2, p0, Lׅ/y3;->A:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    const/16 v0, 0x8

    iput v0, p0, Lׅ/y3;->B:I

    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 17
    iput-object p1, p0, Lׅ/y3;->X:Ljava/lang/Object;

    const/4 p1, 0x1

    .line 18
    iput p1, p0, Lׅ/y3;->A:I

    return-void

    .line 19
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1
.end method

.method public constructor <init>(Ljava/util/ArrayList;)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, Lׅ/y3;->B:I

    .line 23
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 24
    iput v0, p0, Lׅ/y3;->A:I

    .line 25
    iput-object p1, p0, Lׅ/y3;->X:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lׅ/ah;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lׅ/y3;->B:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lׅ/y3;->X:Ljava/lang/Object;

    .line 5
    iput-object p1, p1, Lׅ/ah;->Х:Lׅ/ah;

    .line 6
    iput-object p1, p1, Lׅ/ah;->х:Lׅ/ah;

    return-void
.end method


# virtual methods
.method public A(Lׅ/sc;)[I
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lׅ/y3;->X:Ljava/lang/Object;

    .line 3
    .line 4
    check-cast v0, [I

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, [I->clone()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, [I

    .line 13
    .line 14
    monitor-exit p0

    .line 15
    return-object p1

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    goto :goto_2

    .line 18
    :cond_0
    iget v0, p0, Lׅ/y3;->A:I

    .line 19
    .line 20
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    invoke-virtual {p1}, Lׅ/sc;->get()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, [I

    .line 26
    .line 27
    invoke-virtual {p1}, [I->clone()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, [I

    .line 32
    .line 33
    monitor-enter p0

    .line 34
    :try_start_1
    iget v1, p0, Lׅ/y3;->A:I

    .line 35
    .line 36
    if-ne v0, v1, :cond_1

    .line 37
    .line 38
    invoke-virtual {p1}, [I->clone()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, [I

    .line 43
    .line 44
    iput-object v0, p0, Lׅ/y3;->X:Ljava/lang/Object;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catchall_1
    move-exception p1

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    :goto_0
    monitor-exit p0

    .line 50
    return-object p1

    .line 51
    :goto_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 52
    throw p1

    .line 53
    :goto_2
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 54
    throw p1
.end method

.method public B()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/y3;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, [Ljava/lang/Object;

    .line 4
    .line 5
    iget v1, p0, Lׅ/y3;->A:I

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-lez v1, :cond_0

    .line 9
    .line 10
    add-int/lit8 v1, v1, -0x1

    .line 11
    .line 12
    aget-object v3, v0, v1

    .line 13
    .line 14
    const-string v4, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool"

    .line 15
    .line 16
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    aput-object v2, v0, v1

    .line 20
    .line 21
    iget v0, p0, Lׅ/y3;->A:I

    .line 22
    .line 23
    add-int/lit8 v0, v0, -0x1

    .line 24
    .line 25
    iput v0, p0, Lׅ/y3;->A:I

    .line 26
    .line 27
    return-object v3

    .line 28
    :cond_0
    return-object v2
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    iget v0, p0, Lׅ/y3;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0

    .line 11
    :pswitch_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    iget v1, p0, Lׅ/y3;->A:I

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v1, "="

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lׅ/y3;->X:Ljava/lang/Object;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    return-object v0

    .line 36
    nop

    .line 37
    :pswitch_data_0
    .packed-switch 0x4
        :pswitch_0
    .end packed-switch
.end method

.method public А()Lׅ/z3;
    .locals 7

    .line 1
    new-instance v0, Lׅ/z3;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/y3;->X:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Lׅ/u3;

    .line 6
    .line 7
    iget-object v2, v1, Lׅ/u3;->В:Landroid/view/ContextThemeWrapper;

    .line 8
    .line 9
    iget v3, p0, Lׅ/y3;->A:I

    .line 10
    .line 11
    invoke-direct {v0, v2, v3}, Lׅ/z3;-><init>(Landroid/view/ContextThemeWrapper;I)V

    .line 12
    .line 13
    .line 14
    iget-object v2, v1, Lׅ/u3;->х:Landroid/view/View;

    .line 15
    .line 16
    iget-object v3, v0, Lׅ/z3;->K:Lׅ/x3;

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    iput-object v2, v3, Lׅ/x3;->Н:Landroid/view/View;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v2, v1, Lׅ/u3;->A:Ljava/lang/CharSequence;

    .line 24
    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    iput-object v2, v3, Lׅ/x3;->A:Ljava/lang/CharSequence;

    .line 28
    .line 29
    iget-object v4, v3, Lׅ/x3;->К:Landroid/widget/TextView;

    .line 30
    .line 31
    if-eqz v4, :cond_1

    .line 32
    .line 33
    invoke-virtual {v4, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    iget-object v2, v1, Lׅ/u3;->А:Landroid/graphics/drawable/Drawable;

    .line 37
    .line 38
    if-eqz v2, :cond_2

    .line 39
    .line 40
    iput-object v2, v3, Lׅ/x3;->y:Landroid/graphics/drawable/Drawable;

    .line 41
    .line 42
    iget-object v4, v3, Lׅ/x3;->у:Landroid/widget/ImageView;

    .line 43
    .line 44
    if-eqz v4, :cond_2

    .line 45
    .line 46
    const/4 v5, 0x0

    .line 47
    invoke-virtual {v4, v5}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 48
    .line 49
    .line 50
    iget-object v4, v3, Lׅ/x3;->у:Landroid/widget/ImageView;

    .line 51
    .line 52
    invoke-virtual {v4, v2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 53
    .line 54
    .line 55
    :cond_2
    :goto_0
    iget-object v2, v1, Lׅ/u3;->X:Ljava/lang/Object;

    .line 56
    .line 57
    const/4 v4, 0x0

    .line 58
    if-eqz v2, :cond_8

    .line 59
    .line 60
    iget-object v2, v1, Lׅ/u3;->B:Landroid/view/LayoutInflater;

    .line 61
    .line 62
    iget v5, v3, Lׅ/x3;->Р:I

    .line 63
    .line 64
    invoke-virtual {v2, v5, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    if-nez v2, :cond_7

    .line 69
    .line 70
    iget-boolean v2, v1, Lׅ/u3;->y:Z

    .line 71
    .line 72
    if-eqz v2, :cond_3

    .line 73
    .line 74
    iget v2, v3, Lׅ/x3;->P:I

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_3
    iget v2, v3, Lׅ/x3;->р:I

    .line 78
    .line 79
    :goto_1
    iget-object v3, v1, Lׅ/u3;->X:Ljava/lang/Object;

    .line 80
    .line 81
    if-eqz v3, :cond_4

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_4
    new-instance v3, Lׅ/w3;

    .line 85
    .line 86
    iget-object v5, v1, Lׅ/u3;->В:Landroid/view/ContextThemeWrapper;

    .line 87
    .line 88
    const v6, 0x1020014

    .line 89
    .line 90
    .line 91
    invoke-direct {v3, v5, v2, v6, v4}, Landroid/widget/ArrayAdapter;-><init>(Landroid/content/Context;II[Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    :goto_2
    iget-object v2, v1, Lׅ/u3;->x:Landroid/content/DialogInterface$OnClickListener;

    .line 95
    .line 96
    if-nez v2, :cond_6

    .line 97
    .line 98
    iget-boolean v2, v1, Lׅ/u3;->y:Z

    .line 99
    .line 100
    if-nez v2, :cond_5

    .line 101
    .line 102
    goto :goto_3

    .line 103
    :cond_5
    throw v4

    .line 104
    :cond_6
    throw v4

    .line 105
    :cond_7
    new-instance v0, Ljava/lang/ClassCastException;

    .line 106
    .line 107
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 108
    .line 109
    .line 110
    throw v0

    .line 111
    :cond_8
    :goto_3
    const/4 v2, 0x1

    .line 112
    invoke-virtual {v0, v2}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0, v2}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v0, v4}, Landroid/app/Dialog;->setOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0, v4}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 122
    .line 123
    .line 124
    iget-object v1, v1, Lׅ/u3;->Х:Lׅ/us0;

    .line 125
    .line 126
    if-eqz v1, :cond_9

    .line 127
    .line 128
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)V

    .line 129
    .line 130
    .line 131
    :cond_9
    return-object v0
.end method

.method public В(Landroid/view/View;)Z
    .locals 1

    .line 1
    iget-object p1, p0, Lׅ/y3;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 4
    .line 5
    iget v0, p0, Lׅ/y3;->A:I

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->b(I)V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    return p1
.end method

.method public Х(Ljava/lang/Object;)Z
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/y3;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, [Ljava/lang/Object;

    .line 4
    .line 5
    const-string v1, "instance"

    .line 6
    .line 7
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget v1, p0, Lׅ/y3;->A:I

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    :goto_0
    const/4 v4, 0x1

    .line 15
    if-ge v3, v1, :cond_1

    .line 16
    .line 17
    aget-object v5, v0, v3

    .line 18
    .line 19
    if-ne v5, p1, :cond_0

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 v1, 0x0

    .line 27
    :goto_1
    if-nez v1, :cond_3

    .line 28
    .line 29
    iget v1, p0, Lׅ/y3;->A:I

    .line 30
    .line 31
    array-length v3, v0

    .line 32
    if-ge v1, v3, :cond_2

    .line 33
    .line 34
    aput-object p1, v0, v1

    .line 35
    .line 36
    add-int/2addr v1, v4

    .line 37
    iput v1, p0, Lׅ/y3;->A:I

    .line 38
    .line 39
    return v4

    .line 40
    :cond_2
    return v2

    .line 41
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 42
    .line 43
    const-string v0, "Already in the pool!"

    .line 44
    .line 45
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p1
.end method

.method public х(I)Lׅ/bb1;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/y3;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/util/SparseArray;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Lׅ/bb1;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    new-instance v1, Lׅ/bb1;

    .line 14
    .line 15
    invoke-direct {v1}, Lׅ/bb1;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p1, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-object v1
.end method
