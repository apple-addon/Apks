.class public Lׅ/c5;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/ge0;
.implements Lׅ/fu0;
.implements Lׅ/nt0;
.implements Lׅ/lm0;
.implements Lׅ/y61;
.implements Lׅ/dd;
.implements Lׅ/mz0;
.implements Lׅ/op1;
.implements Lׅ/d40;
.implements Lׅ/a01;
.implements Lׅ/cx;
.implements Lׅ/h90;


# static fields
.field public static final X:[J

.field public static final x:Lׅ/dc0;

.field public static final y:Lׅ/sc0;


# instance fields
.field public A:Ljava/lang/Object;

.field public final synthetic B:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    fill-array-data v0, :array_0

    .line 5
    .line 6
    .line 7
    sput-object v0, Lׅ/c5;->X:[J

    .line 8
    .line 9
    new-instance v0, Lׅ/dc0;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lׅ/c5;->x:Lׅ/dc0;

    .line 15
    .line 16
    new-instance v0, Lׅ/sc0;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lׅ/c5;->y:Lׅ/sc0;

    .line 22
    .line 23
    return-void

    .line 24
    nop

    .line 25
    :array_0
    .array-data 8
        -0x1
        0x0
        -0x1
        0x0
    .end array-data
.end method

.method public constructor <init>(I)V
    .locals 5

    iput p1, p0, Lׅ/c5;->B:I

    const/4 v0, 0x1

    const/4 v1, 0x2

    const/16 v2, 0x1a

    const/4 v3, 0x0

    sparse-switch p1, :sswitch_data_0

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Lׅ/c5;->A:Ljava/lang/Object;

    return-void

    .line 7
    :sswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void

    .line 8
    :sswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt p1, v2, :cond_0

    .line 10
    new-instance p1, Lׅ/p1;

    .line 11
    invoke-direct {p1, p0}, Lׅ/o1;-><init>(Lׅ/c5;)V

    .line 12
    iput-object p1, p0, Lׅ/c5;->A:Ljava/lang/Object;

    goto :goto_0

    .line 13
    :cond_0
    new-instance p1, Lׅ/o1;

    invoke-direct {p1, p0}, Lׅ/o1;-><init>(Lׅ/c5;)V

    iput-object p1, p0, Lׅ/c5;->A:Ljava/lang/Object;

    :goto_0
    return-void

    .line 14
    :sswitch_2
    new-instance p1, Lׅ/ip1;

    sget-object v4, Lׅ/ow2;->А:Lׅ/ow2;

    new-array v1, v1, [Lׅ/jw2;

    sget-object v4, Lׅ/ec0;->Р:Lׅ/ec0;

    aput-object v4, v1, v3

    sget-object v3, Lׅ/c5;->y:Lׅ/sc0;

    aput-object v3, v1, v0

    invoke-direct {p1, v2, v1}, Lׅ/ip1;-><init>(ILjava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 15
    sget-object v0, Lׅ/bw2;->В:Ljava/nio/charset/Charset;

    iput-object p1, p0, Lׅ/c5;->A:Ljava/lang/Object;

    return-void

    .line 16
    :sswitch_3
    new-instance p1, Lׅ/ip1;

    sget-object v2, Lׅ/jn2;->А:Lׅ/jn2;

    new-array v1, v1, [Lׅ/dn2;

    sget-object v2, Lׅ/ec0;->A:Lׅ/ec0;

    aput-object v2, v1, v3

    sget-object v2, Lׅ/c5;->x:Lׅ/dc0;

    aput-object v2, v1, v0

    const/16 v0, 0x17

    invoke-direct {p1, v0, v1}, Lׅ/ip1;-><init>(ILjava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    sget-object v0, Lׅ/pm2;->В:Ljava/nio/charset/Charset;

    iput-object p1, p0, Lׅ/c5;->A:Ljava/lang/Object;

    return-void

    .line 18
    :sswitch_4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 19
    sget-object p1, Lׅ/c5;->X:[J

    iput-object p1, p0, Lׅ/c5;->A:Ljava/lang/Object;

    return-void

    :sswitch_data_0
    .sparse-switch
        0x1 -> :sswitch_4
        0x2 -> :sswitch_3
        0x3 -> :sswitch_2
        0x4 -> :sswitch_1
        0xf -> :sswitch_0
    .end sparse-switch
.end method

.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/c5;->B:I

    iput-object p2, p0, Lׅ/c5;->A:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/widget/TextView;Z)V
    .locals 1

    const/16 v0, 0x18

    iput v0, p0, Lׅ/c5;->B:I

    .line 20
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-nez p2, :cond_0

    .line 21
    new-instance p2, Lׅ/j00;

    invoke-direct {p2, p1}, Lׅ/j00;-><init>(Landroid/widget/TextView;)V

    iput-object p2, p0, Lׅ/c5;->A:Ljava/lang/Object;

    goto :goto_0

    .line 22
    :cond_0
    new-instance p2, Lׅ/i00;

    invoke-direct {p2, p1}, Lׅ/i00;-><init>(Landroid/widget/TextView;)V

    iput-object p2, p0, Lׅ/c5;->A:Ljava/lang/Object;

    :goto_0
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    const/16 v0, 0x1d

    iput v0, p0, Lׅ/c5;->B:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->toCharArray()[C

    move-result-object p1

    iput-object p1, p0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 4
    invoke-static {p1}, Ljava/util/Arrays;->sort([C)V

    return-void
.end method


# virtual methods
.method public A(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/ec1;

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Lׅ/ec1;->notifyItemRangeRemoved(II)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public B(Lcom/google/android/gms/common/ConnectionResult;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/ed;

    .line 4
    .line 5
    iget v1, p1, Lcom/google/android/gms/common/ConnectionResult;->A:I

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    move-object p1, v0

    .line 10
    check-cast p1, Lׅ/da0;

    .line 11
    .line 12
    iget-object p1, p1, Lׅ/da0;->с:Ljava/util/Set;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {v0, v1, p1}, Lׅ/ed;->y(Lׅ/ee0;Ljava/util/Set;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object v0, v0, Lׅ/ed;->P:Lׅ/ip1;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iget-object v0, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v0, Lׅ/ja0;

    .line 26
    .line 27
    invoke-interface {v0, p1}, Lׅ/ja0;->E(Lcom/google/android/gms/common/ConnectionResult;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    return-void
.end method

.method public C(I)Lׅ/n1;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public H(Lׅ/mp1;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public K(Lׅ/kw0;)V
    .locals 9

    .line 1
    iget-object v0, p1, Lׅ/kw0;->x:Lׅ/iw0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/iw0;->K:[I

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    iget-object v1, p0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 10
    .line 11
    move-object v3, v1

    .line 12
    check-cast v3, Lcom/auris/widget/player/EqKnobsList;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    iput-boolean v1, v3, Lcom/auris/widget/player/EqKnobsList;->G:Z

    .line 16
    .line 17
    if-eqz v0, :cond_3

    .line 18
    .line 19
    array-length v2, v0

    .line 20
    const/4 v4, 0x2

    .line 21
    if-lt v2, v4, :cond_3

    .line 22
    .line 23
    aget v2, v0, v1

    .line 24
    .line 25
    const/4 v8, 0x1

    .line 26
    aget v4, v0, v8

    .line 27
    .line 28
    if-eq v2, v4, :cond_3

    .line 29
    .line 30
    array-length p1, v0

    .line 31
    const/4 v2, 0x3

    .line 32
    if-lt p1, v2, :cond_2

    .line 33
    .line 34
    array-length p1, v0

    .line 35
    sub-int/2addr p1, v8

    .line 36
    invoke-static {v0, v8, p1}, Ljava/util/Arrays;->copyOfRange([III)[I

    .line 37
    .line 38
    .line 39
    move-result-object v7

    .line 40
    array-length p1, v7

    .line 41
    :goto_1
    if-ge v1, p1, :cond_1

    .line 42
    .line 43
    aget v0, v7, v1

    .line 44
    .line 45
    add-int/lit8 v0, v0, -0x1

    .line 46
    .line 47
    aput v0, v7, v1

    .line 48
    .line 49
    add-int/lit8 v1, v1, 0x1

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    iget-object v2, v3, Lcom/auris/widget/player/EqKnobsList;->u:Lcom/auris/widget/MsgBus;

    .line 53
    .line 54
    const/4 v5, 0x0

    .line 55
    const/4 v6, 0x0

    .line 56
    const v4, 0x7f0d0475

    .line 57
    .line 58
    .line 59
    invoke-interface/range {v2 .. v7}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    :cond_2
    iput-boolean v8, v3, Lcom/auris/widget/player/EqKnobsList;->F:Z

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_3
    invoke-virtual {p1}, Lׅ/kw0;->у()V

    .line 66
    .line 67
    .line 68
    :goto_2
    const/16 p1, 0x9

    .line 69
    .line 70
    invoke-virtual {v3, p1}, Lcom/auris/widget/list/PowerList;->f0(I)V

    .line 71
    .line 72
    .line 73
    iget-object p1, v3, Lcom/auris/widget/list/PowerList;->Р:Lׅ/js;

    .line 74
    .line 75
    invoke-virtual {p1}, Lׅ/js;->A()V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v3}, Lcom/auris/widget/list/PowerList;->f()V

    .line 79
    .line 80
    .line 81
    return-void
.end method

.method public O(Lׅ/mp1;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public P(Lׅ/ot0;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/i2;

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/i2;->a:Lׅ/w12;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lׅ/w12;->P(Lׅ/ot0;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public X(Landroid/view/View;Lׅ/fb2;)Lׅ/fb2;
    .locals 5

    .line 1
    iget p1, p0, Lׅ/c5;->B:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p2, Lׅ/fb2;->В:Lׅ/eb2;

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 11
    .line 12
    iget-object v1, v0, Landroidx/coordinatorlayout/widget/CoordinatorLayout;->o:Lׅ/fb2;

    .line 13
    .line 14
    invoke-static {v1, p2}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_5

    .line 19
    .line 20
    iput-object p2, v0, Landroidx/coordinatorlayout/widget/CoordinatorLayout;->o:Lׅ/fb2;

    .line 21
    .line 22
    invoke-virtual {p2}, Lׅ/fb2;->A()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    const/4 v2, 0x0

    .line 27
    const/4 v3, 0x1

    .line 28
    if-lez v1, :cond_0

    .line 29
    .line 30
    const/4 v1, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v1, 0x0

    .line 33
    :goto_0
    iput-boolean v1, v0, Landroidx/coordinatorlayout/widget/CoordinatorLayout;->C:Z

    .line 34
    .line 35
    if-nez v1, :cond_1

    .line 36
    .line 37
    invoke-virtual {v0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    if-nez v1, :cond_1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    const/4 v3, 0x0

    .line 45
    :goto_1
    invoke-virtual {v0, v3}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1}, Lׅ/eb2;->y()Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-eqz v1, :cond_2

    .line 53
    .line 54
    goto :goto_3

    .line 55
    :cond_2
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    :goto_2
    if-ge v2, v1, :cond_4

    .line 60
    .line 61
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    sget-object v4, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 66
    .line 67
    invoke-virtual {v3}, Landroid/view/View;->getFitsSystemWindows()Z

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    if-eqz v4, :cond_3

    .line 72
    .line 73
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    check-cast v3, Lׅ/dq;

    .line 78
    .line 79
    iget-object v3, v3, Lׅ/dq;->В:Lׅ/aq;

    .line 80
    .line 81
    if-eqz v3, :cond_3

    .line 82
    .line 83
    invoke-virtual {p1}, Lׅ/eb2;->y()Z

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    if-eqz v3, :cond_3

    .line 88
    .line 89
    goto :goto_3

    .line 90
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_4
    :goto_3
    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V

    .line 94
    .line 95
    .line 96
    :cond_5
    return-object p2

    .line 97
    :pswitch_0
    iget-object p1, p0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast p1, Lׅ/qh;

    .line 100
    .line 101
    iget-object v0, p1, Lׅ/qh;->O:Lׅ/ph;

    .line 102
    .line 103
    if-eqz v0, :cond_6

    .line 104
    .line 105
    iget-object v1, p1, Lׅ/qh;->K:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 106
    .line 107
    iget-object v1, v1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->t:Ljava/util/ArrayList;

    .line 108
    .line 109
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    :cond_6
    new-instance v0, Lׅ/ph;

    .line 113
    .line 114
    iget-object v1, p1, Lׅ/qh;->P:Landroid/widget/FrameLayout;

    .line 115
    .line 116
    invoke-direct {v0, v1, p2}, Lׅ/ph;-><init>(Landroid/view/View;Lׅ/fb2;)V

    .line 117
    .line 118
    .line 119
    iput-object v0, p1, Lׅ/qh;->O:Lׅ/ph;

    .line 120
    .line 121
    iget-object p1, p1, Lׅ/qh;->K:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 122
    .line 123
    iget-object p1, p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->t:Ljava/util/ArrayList;

    .line 124
    .line 125
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    if-nez v1, :cond_7

    .line 130
    .line 131
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    :cond_7
    return-object p2

    .line 135
    :pswitch_data_0
    .packed-switch 0x10
        :pswitch_0
    .end packed-switch
.end method

.method public a()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/o70;

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/o70;->h:Lׅ/d80;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/fragment/app/A;->s()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public apply()Lׅ/b3;
    .locals 2

    .line 1
    iget v0, p0, Lׅ/c5;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/b3;

    .line 9
    .line 10
    return-object v0

    .line 11
    :pswitch_0
    iget-object v0, p0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Landroidx/fragment/app/B;

    .line 14
    .line 15
    iget-object v1, v0, Landroidx/fragment/app/B;->O0:Lׅ/o70;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    iget-object v0, v1, Lׅ/o70;->i:Lׅ/p70;

    .line 20
    .line 21
    invoke-virtual {v0}, Lׅ/ao;->getActivityResultRegistry()Lׅ/b3;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-virtual {v0}, Landroidx/fragment/app/B;->requireActivity()Lׅ/p70;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Lׅ/ao;->getActivityResultRegistry()Lׅ/b3;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    :goto_0
    return-object v0

    .line 35
    :pswitch_data_0
    .packed-switch 0x1a
        :pswitch_0
    .end packed-switch
.end method

.method public b(Lׅ/mp1;)V
    .locals 0

    .line 1
    return-void
.end method

.method public c()I
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, [J

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    aget-wide v1, v0, v1

    .line 7
    .line 8
    long-to-int v0, v1

    .line 9
    return v0
.end method

.method public d(Lׅ/mp1;Ljava/lang/String;)V
    .locals 0

    .line 1
    instance-of p1, p1, Lׅ/wj;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p1, Lcom/auris/audioplayer/output/cc/CcPluginService;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public e(IILandroid/os/Bundle;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public f(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public g(Lׅ/mp1;Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lcom/auris/audioplayer/output/cc/CcPluginService;

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/auris/audioplayer/output/cc/CcPluginService;->у()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public get()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/t2;

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/t2;->B:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Landroid/content/Context;

    .line 8
    .line 9
    new-instance v1, Lׅ/kc0;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    new-instance v2, Lׅ/sc0;

    .line 15
    .line 16
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    new-instance v3, Lׅ/ft0;

    .line 20
    .line 21
    const/16 v4, 0xc

    .line 22
    .line 23
    invoke-direct {v3, v0, v1, v2, v4}, Lׅ/ft0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 24
    .line 25
    .line 26
    return-object v3
.end method

.method public h(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public i(Lׅ/mp1;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public j(IF)V
    .locals 0

    .line 1
    return-void
.end method

.method public o(Lׅ/mp1;Z)V
    .locals 0

    .line 1
    instance-of p1, p1, Lׅ/wj;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p1, Lcom/auris/audioplayer/output/cc/CcPluginService;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public p(Lׅ/mp1;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 8

    .line 1
    iget v0, p0, Lׅ/c5;->B:I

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
    invoke-virtual {p0}, Lׅ/c5;->c()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iget-object v1, p0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v1, [J

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    aget-wide v2, v1, v2

    .line 21
    .line 22
    invoke-virtual {p0}, Lׅ/c5;->с()I

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    const/4 v5, 0x3

    .line 27
    aget-wide v5, v1, v5

    .line 28
    .line 29
    new-instance v1, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    const-string v7, "ScanStats(filesAndEntriesCount="

    .line 32
    .line 33
    invoke-direct {v1, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v0, ", maxFilesId="

    .line 40
    .line 41
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v0, ", lrcFilesCount="

    .line 48
    .line 49
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v0, ", maxLrcFilesId="

    .line 56
    .line 57
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v0, ")"

    .line 64
    .line 65
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    return-object v0

    .line 73
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public x(ILׅ/x61;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/xc;

    .line 4
    .line 5
    iget-object v1, p2, Lׅ/x61;->A:Landroid/view/View;

    .line 6
    .line 7
    instance-of v2, v1, Lcom/auris/widget/player/list/AAItemView;

    .line 8
    .line 9
    if-eqz v2, :cond_3

    .line 10
    .line 11
    move-object v2, v1

    .line 12
    check-cast v2, Lcom/auris/widget/player/list/AAItemView;

    .line 13
    .line 14
    iget-object v2, v2, Lcom/auris/widget/player/list/AAItemView;->z:Lׅ/ph0;

    .line 15
    .line 16
    invoke-interface {v2}, Lׅ/ph0;->B()J

    .line 17
    .line 18
    .line 19
    move-result-wide v2

    .line 20
    const-wide/16 v4, 0x0

    .line 21
    .line 22
    cmp-long v6, v2, v4

    .line 23
    .line 24
    if-eqz v6, :cond_3

    .line 25
    .line 26
    iget-object v4, v0, Lׅ/xc;->с:Lׅ/xn0;

    .line 27
    .line 28
    if-eqz v4, :cond_0

    .line 29
    .line 30
    invoke-virtual {v4, v2, v3}, Lׅ/xn0;->B(J)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    check-cast v2, Lׅ/mh0;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v2, 0x0

    .line 38
    :goto_0
    if-eqz v2, :cond_3

    .line 39
    .line 40
    iget-object v3, v2, Lׅ/mh0;->B:Ljava/lang/String;

    .line 41
    .line 42
    if-nez v3, :cond_2

    .line 43
    .line 44
    iget-object v3, v2, Lׅ/mh0;->А:Ljava/lang/String;

    .line 45
    .line 46
    if-eqz v3, :cond_1

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    iget v3, v2, Lׅ/mh0;->В:I

    .line 50
    .line 51
    if-eqz v3, :cond_3

    .line 52
    .line 53
    check-cast v1, Lׅ/g71;

    .line 54
    .line 55
    invoke-virtual {v0, p1, p2, v1, v2}, Lׅ/xc;->v(ILׅ/x61;Lׅ/g71;Lׅ/mh0;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_2
    :goto_1
    iget v2, p2, Lׅ/x61;->А:I

    .line 60
    .line 61
    invoke-virtual {v0, p2, v1, v2, p1}, Lׅ/xc;->О(Lׅ/x61;Landroid/view/View;II)V

    .line 62
    .line 63
    .line 64
    :cond_3
    return-void
.end method

.method public y(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/auris/widget/base/DialogBehavior;

    .line 4
    .line 5
    iget-boolean v1, v0, Lcom/auris/widget/base/DialogBehavior;->c:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, v0, Lcom/auris/widget/base/DialogBehavior;->p:Lׅ/wm;

    .line 11
    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lׅ/j0;->х(Landroid/view/MotionEvent;)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    const/4 v0, 0x1

    .line 19
    if-eq p1, v0, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    return v0

    .line 23
    :cond_2
    :goto_0
    const/4 p1, 0x0

    .line 24
    return p1
.end method

.method public А(Ljava/lang/String;)Lׅ/cx0;
    .locals 7

    .line 1
    const/16 v0, 0x17

    .line 2
    .line 3
    if-eqz p1, :cond_4

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-le v1, v0, :cond_4

    .line 10
    .line 11
    new-instance v1, Ljava/util/StringTokenizer;

    .line 12
    .line 13
    const-string v2, "."

    .line 14
    .line 15
    invoke-direct {v1, p1, v2}, Ljava/util/StringTokenizer;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/util/StringTokenizer;->hasMoreTokens()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    const/4 v3, 0x0

    .line 23
    if-eqz v2, :cond_3

    .line 24
    .line 25
    new-instance v2, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    :cond_0
    invoke-virtual {v1}, Ljava/util/StringTokenizer;->nextToken()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    const/4 v6, 0x1

    .line 39
    if-ne v5, v6, :cond_1

    .line 40
    .line 41
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const/16 v4, 0x2e

    .line 45
    .line 46
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    invoke-virtual {v1}, Ljava/util/StringTokenizer;->hasMoreTokens()Z

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    if-eqz v5, :cond_2

    .line 55
    .line 56
    invoke-virtual {v4, v3}, Ljava/lang/String;->charAt(I)C

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v4, "*."

    .line 64
    .line 65
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    :goto_0
    invoke-virtual {v1}, Ljava/util/StringTokenizer;->hasMoreTokens()Z

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    if-nez v4, :cond_0

    .line 77
    .line 78
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    goto :goto_1

    .line 83
    :cond_3
    move-object v1, p1

    .line 84
    :goto_1
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    if-le v2, v0, :cond_5

    .line 89
    .line 90
    new-instance v2, Ljava/lang/StringBuilder;

    .line 91
    .line 92
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 93
    .line 94
    .line 95
    const/16 v4, 0x16

    .line 96
    .line 97
    invoke-virtual {v1, v3, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    const/16 v1, 0x2a

    .line 105
    .line 106
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    goto :goto_2

    .line 114
    :cond_4
    move-object v1, p1

    .line 115
    :cond_5
    :goto_2
    monitor-enter p0

    .line 116
    :try_start_0
    iget-object v2, p0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 117
    .line 118
    check-cast v2, Ljava/util/HashMap;

    .line 119
    .line 120
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    check-cast v2, Lׅ/b5;

    .line 125
    .line 126
    if-nez v2, :cond_7

    .line 127
    .line 128
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v2

    .line 132
    if-nez v2, :cond_6

    .line 133
    .line 134
    const-class v2, Lׅ/c5;

    .line 135
    .line 136
    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    new-instance v3, Ljava/lang/StringBuilder;

    .line 141
    .line 142
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 143
    .line 144
    .line 145
    const-string v4, "Logger name \'"

    .line 146
    .line 147
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    const-string p1, "\' exceeds maximum length of "

    .line 154
    .line 155
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    const-string p1, " characters, using \'"

    .line 162
    .line 163
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    const-string p1, "\' instead."

    .line 170
    .line 171
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    invoke-static {v2, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 179
    .line 180
    .line 181
    goto :goto_3

    .line 182
    :catchall_0
    move-exception p1

    .line 183
    goto :goto_4

    .line 184
    :cond_6
    :goto_3
    new-instance v2, Lׅ/b5;

    .line 185
    .line 186
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 187
    .line 188
    .line 189
    iput-object v1, v2, Lׅ/cx0;->B:Ljava/lang/String;

    .line 190
    .line 191
    iget-object p1, p0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 192
    .line 193
    check-cast p1, Ljava/util/HashMap;

    .line 194
    .line 195
    invoke-virtual {p1, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    :cond_7
    monitor-exit p0

    .line 199
    return-object v2

    .line 200
    :goto_4
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 201
    throw p1
.end method

.method public В(Lׅ/ot0;Z)V
    .locals 2

    .line 1
    instance-of v0, p1, Lׅ/ny1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lׅ/ny1;

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/ny1;->g:Lׅ/ot0;

    .line 9
    .line 10
    invoke-virtual {v0}, Lׅ/ot0;->К()Lׅ/ot0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {v0, v1}, Lׅ/ot0;->А(Z)V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Lׅ/f2;

    .line 21
    .line 22
    iget-object v0, v0, Lׅ/f2;->y:Lׅ/fu0;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-interface {v0, p1, p2}, Lׅ/fu0;->В(Lׅ/ot0;Z)V

    .line 27
    .line 28
    .line 29
    :cond_1
    return-void
.end method

.method public К(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/ec1;

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Lׅ/ec1;->notifyItemRangeInserted(II)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public Н(Lׅ/mp1;)V
    .locals 0

    .line 1
    instance-of p1, p1, Lׅ/wj;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p1, Lcom/auris/audioplayer/output/cc/CcPluginService;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public О(II)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/p9;

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/p9;->X:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object v1, v0, Lׅ/p9;->x:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    if-eqz p2, :cond_0

    .line 24
    .line 25
    iget-object v0, v0, Lׅ/p9;->y:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v0, Lׅ/r9;

    .line 28
    .line 29
    iget-object v0, v0, Lׅ/r9;->B:Lׅ/i7;

    .line 30
    .line 31
    iget-object v0, v0, Lׅ/i7;->X:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v0, Lׅ/fv;

    .line 34
    .line 35
    invoke-virtual {v0, p1, p2}, Lׅ/fv;->areItemsTheSame(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    return p1

    .line 40
    :cond_0
    if-nez p1, :cond_1

    .line 41
    .line 42
    if-nez p2, :cond_1

    .line 43
    .line 44
    const/4 p1, 0x1

    .line 45
    return p1

    .line 46
    :cond_1
    const/4 p1, 0x0

    .line 47
    return p1
.end method

.method public Р(Lׅ/ot0;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/f2;

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/f2;->X:Lׅ/ot0;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-ne p1, v1, :cond_0

    .line 9
    .line 10
    return v2

    .line 11
    :cond_0
    move-object v1, p1

    .line 12
    check-cast v1, Lׅ/ny1;

    .line 13
    .line 14
    iget-object v1, v1, Lׅ/ny1;->h:Lׅ/tt0;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    iget-object v0, v0, Lׅ/f2;->y:Lׅ/fu0;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-interface {v0, p1}, Lׅ/fu0;->Р(Lׅ/ot0;)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    return p1

    .line 31
    :cond_1
    return v2
.end method

.method public С(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/p9;

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/p9;->X:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object v1, v0, Lׅ/p9;->x:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    if-eqz p2, :cond_0

    .line 24
    .line 25
    iget-object p1, v0, Lׅ/p9;->y:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p1, Lׅ/r9;

    .line 28
    .line 29
    iget-object p1, p1, Lׅ/r9;->B:Lׅ/i7;

    .line 30
    .line 31
    iget-object p1, p1, Lׅ/i7;->X:Ljava/lang/Object;

    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    new-instance p1, Ljava/lang/AssertionError;

    .line 35
    .line 36
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 37
    .line 38
    .line 39
    throw p1
.end method

.method public Х(Lׅ/ot0;Landroid/view/MenuItem;)Z
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lׅ/i2;

    .line 4
    .line 5
    iget-object p1, p1, Lׅ/i2;->f:Lׅ/w12;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p1, Lׅ/w12;->B:Lcom/google/android/material/appbar/MaterialToolbar;

    .line 10
    .line 11
    iget-object p1, p1, Lcom/google/android/material/appbar/MaterialToolbar;->r:Lׅ/ft0;

    .line 12
    .line 13
    invoke-virtual {p1}, Lׅ/ft0;->q()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    return p1

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    return p1
.end method

.method public о(I)Lׅ/n1;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public р(II)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/p9;

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/p9;->X:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object v1, v0, Lׅ/p9;->x:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    if-eqz p2, :cond_0

    .line 24
    .line 25
    iget-object v0, v0, Lׅ/p9;->y:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v0, Lׅ/r9;

    .line 28
    .line 29
    iget-object v0, v0, Lׅ/r9;->B:Lׅ/i7;

    .line 30
    .line 31
    iget-object v0, v0, Lׅ/i7;->X:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v0, Lׅ/fv;

    .line 34
    .line 35
    invoke-virtual {v0, p1, p2}, Lׅ/fv;->areContentsTheSame(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    return p1

    .line 40
    :cond_0
    if-nez p1, :cond_1

    .line 41
    .line 42
    if-nez p2, :cond_1

    .line 43
    .line 44
    const/4 p1, 0x1

    .line 45
    return p1

    .line 46
    :cond_1
    new-instance p1, Ljava/lang/AssertionError;

    .line 47
    .line 48
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 49
    .line 50
    .line 51
    throw p1
.end method

.method public с()I
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, [J

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    aget-wide v1, v0, v1

    .line 7
    .line 8
    long-to-int v0, v1

    .line 9
    return v0
.end method

.method public у(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/ec1;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, p1, p2, v1}, Lׅ/ec1;->notifyItemRangeChanged(IILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public х(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/ec1;

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Lׅ/ec1;->notifyItemMoved(II)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
