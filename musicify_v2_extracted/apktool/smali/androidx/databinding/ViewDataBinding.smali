.class public abstract Landroidx/databinding/ViewDataBinding;
.super Landroidx/databinding/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/databinding/ViewDataBinding$g;,
        Landroidx/databinding/ViewDataBinding$f;,
        Landroidx/databinding/ViewDataBinding$LiveDataListener;,
        Landroidx/databinding/ViewDataBinding$h;
    }
.end annotation


# static fields
.field public static final L:I

.field public static final M:Z = true

.field public static final Q:Landroidx/databinding/ViewDataBinding$a;

.field public static final T:Landroidx/databinding/ViewDataBinding$b;

.field public static final U:Landroidx/databinding/ViewDataBinding$c;

.field public static final V:Ljava/lang/ref/ReferenceQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/ReferenceQueue<",
            "Landroidx/databinding/ViewDataBinding;",
            ">;"
        }
    .end annotation
.end field

.field public static final W:Landroidx/databinding/ViewDataBinding$d;


# instance fields
.field public H:Z

.field public final a:Landroidx/databinding/ViewDataBinding$e;

.field public b:Z

.field public final c:[Landroidx/databinding/q;

.field public final d:Landroid/view/View;

.field public e:Landroidx/databinding/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/databinding/c<",
            "Landroidx/databinding/m;",
            "Landroidx/databinding/ViewDataBinding;",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation
.end field

.field public f:Z

.field public final g:Landroid/view/Choreographer;

.field public final h:Landroidx/databinding/o;

.field public final j:Landroid/os/Handler;

.field public final k:Landroidx/databinding/f;

.field public l:Landroidx/databinding/ViewDataBinding;

.field public x:Landroidx/lifecycle/C;

.field public y:Landroidx/databinding/ViewDataBinding$g;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    sput v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 4
    .line 5
    new-instance v0, Landroidx/databinding/ViewDataBinding$a;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Landroidx/databinding/ViewDataBinding;->Q:Landroidx/databinding/ViewDataBinding$a;

    .line 11
    .line 12
    new-instance v0, Landroidx/databinding/ViewDataBinding$b;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v0, Landroidx/databinding/ViewDataBinding;->T:Landroidx/databinding/ViewDataBinding$b;

    .line 18
    .line 19
    new-instance v0, Landroidx/databinding/ViewDataBinding$c;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    sput-object v0, Landroidx/databinding/ViewDataBinding;->U:Landroidx/databinding/ViewDataBinding$c;

    .line 25
    .line 26
    new-instance v0, Ljava/lang/ref/ReferenceQueue;

    .line 27
    .line 28
    invoke-direct {v0}, Ljava/lang/ref/ReferenceQueue;-><init>()V

    .line 29
    .line 30
    .line 31
    sput-object v0, Landroidx/databinding/ViewDataBinding;->V:Ljava/lang/ref/ReferenceQueue;

    .line 32
    .line 33
    new-instance v0, Landroidx/databinding/ViewDataBinding$d;

    .line 34
    .line 35
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 36
    .line 37
    .line 38
    sput-object v0, Landroidx/databinding/ViewDataBinding;->W:Landroidx/databinding/ViewDataBinding$d;

    .line 39
    .line 40
    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Landroid/view/View;I)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    move-object p1, v0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    instance-of v1, p1, Landroidx/databinding/f;

    .line 7
    .line 8
    if-eqz v1, :cond_3

    .line 9
    .line 10
    check-cast p1, Landroidx/databinding/f;

    .line 11
    .line 12
    :goto_0
    invoke-direct {p0}, Landroidx/databinding/a;-><init>()V

    .line 13
    .line 14
    .line 15
    new-instance v1, Landroidx/databinding/ViewDataBinding$e;

    .line 16
    .line 17
    invoke-direct {v1, p0}, Landroidx/databinding/ViewDataBinding$e;-><init>(Landroidx/databinding/ViewDataBinding;)V

    .line 18
    .line 19
    .line 20
    iput-object v1, p0, Landroidx/databinding/ViewDataBinding;->a:Landroidx/databinding/ViewDataBinding$e;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    iput-boolean v1, p0, Landroidx/databinding/ViewDataBinding;->b:Z

    .line 24
    .line 25
    iput-object p1, p0, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 26
    .line 27
    new-array p1, p3, [Landroidx/databinding/q;

    .line 28
    .line 29
    iput-object p1, p0, Landroidx/databinding/ViewDataBinding;->c:[Landroidx/databinding/q;

    .line 30
    .line 31
    iput-object p2, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 32
    .line 33
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    if-eqz p1, :cond_2

    .line 38
    .line 39
    sget-boolean p1, Landroidx/databinding/ViewDataBinding;->M:Z

    .line 40
    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    invoke-static {}, Landroid/view/Choreographer;->getInstance()Landroid/view/Choreographer;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iput-object p1, p0, Landroidx/databinding/ViewDataBinding;->g:Landroid/view/Choreographer;

    .line 48
    .line 49
    new-instance p1, Landroidx/databinding/o;

    .line 50
    .line 51
    invoke-direct {p1, p0}, Landroidx/databinding/o;-><init>(Landroidx/databinding/ViewDataBinding;)V

    .line 52
    .line 53
    .line 54
    iput-object p1, p0, Landroidx/databinding/ViewDataBinding;->h:Landroidx/databinding/o;

    .line 55
    .line 56
    return-void

    .line 57
    :cond_1
    iput-object v0, p0, Landroidx/databinding/ViewDataBinding;->h:Landroidx/databinding/o;

    .line 58
    .line 59
    new-instance p1, Landroid/os/Handler;

    .line 60
    .line 61
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 66
    .line 67
    .line 68
    iput-object p1, p0, Landroidx/databinding/ViewDataBinding;->j:Landroid/os/Handler;

    .line 69
    .line 70
    return-void

    .line 71
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 72
    .line 73
    const-string p1, "DataBinding must be created in view\'s UI Thread"

    .line 74
    .line 75
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw p0

    .line 79
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 80
    .line 81
    const-string p1, "The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent"

    .line 82
    .line 83
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    throw p0
.end method

.method public static C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;
    .locals 6

    .line 1
    new-array v2, p2, [Ljava/lang/Object;

    .line 2
    .line 3
    const/4 v5, 0x1

    .line 4
    move-object v0, p0

    .line 5
    move-object v1, p1

    .line 6
    move-object v3, p3

    .line 7
    move-object v4, p4

    .line 8
    invoke-static/range {v0 .. v5}, Landroidx/databinding/ViewDataBinding;->z(Landroidx/databinding/f;Landroid/view/View;[Ljava/lang/Object;Landroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;Z)V

    .line 9
    .line 10
    .line 11
    return-object v2
.end method

.method public static G(Landroidx/databinding/f;[Landroid/view/View;ILandroid/util/SparseIntArray;)[Ljava/lang/Object;
    .locals 6

    .line 1
    new-array v2, p2, [Ljava/lang/Object;

    .line 2
    .line 3
    const/4 p2, 0x0

    .line 4
    :goto_0
    array-length v0, p1

    .line 5
    if-ge p2, v0, :cond_0

    .line 6
    .line 7
    aget-object v1, p1, p2

    .line 8
    .line 9
    const/4 v5, 0x1

    .line 10
    const/4 v3, 0x0

    .line 11
    move-object v0, p0

    .line 12
    move-object v4, p3

    .line 13
    invoke-static/range {v0 .. v5}, Landroidx/databinding/ViewDataBinding;->z(Landroidx/databinding/f;Landroid/view/View;[Ljava/lang/Object;Landroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;Z)V

    .line 14
    .line 15
    .line 16
    add-int/lit8 p2, p2, 0x1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    return-object v2
.end method

.method public static c0(Ljava/lang/Float;)F
    .locals 0

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return p0

    .line 5
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static e0(Ljava/lang/Integer;)I
    .locals 0

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return p0

    .line 5
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static f0(Ljava/lang/Boolean;)Z
    .locals 0

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return p0

    .line 5
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static o(Landroid/view/View;)Landroidx/databinding/ViewDataBinding;
    .locals 1

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    const v0, 0x7f0a02dc

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Landroidx/databinding/ViewDataBinding;

    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return-object p0
.end method

.method public static p(Landroid/view/View;I)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Landroid/content/Context;->getColor(I)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static r([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    if-gtz v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    aget-object p0, p0, v0

    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 12
    return-object p0
.end method

.method public static t(ILjava/util/List;)Ljava/lang/Object;
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-ltz p0, :cond_1

    .line 4
    .line 5
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lt p0, v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-interface {p1, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 18
    return-object p0
.end method

.method public static w(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroidx/databinding/ViewDataBinding;",
            ">(",
            "Landroid/view/LayoutInflater;",
            "I",
            "Landroid/view/ViewGroup;",
            "Z",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    .line 1
    if-nez p4, :cond_0

    .line 2
    .line 3
    const/4 p4, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    instance-of v0, p4, Landroidx/databinding/f;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    check-cast p4, Landroidx/databinding/f;

    .line 10
    .line 11
    :goto_0
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 17
    .line 18
    const-string p1, "The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0
.end method

.method public static z(Landroidx/databinding/f;Landroid/view/View;[Ljava/lang/Object;Landroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;Z)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v3, p3

    .line 6
    .line 7
    move-object/from16 v4, p4

    .line 8
    .line 9
    invoke-static {v1}, Landroidx/databinding/ViewDataBinding;->o(Landroid/view/View;)Landroidx/databinding/ViewDataBinding;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    goto/16 :goto_12

    .line 16
    .line 17
    :cond_0
    invoke-virtual {v1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    instance-of v5, v2, Ljava/lang/String;

    .line 22
    .line 23
    if-eqz v5, :cond_1

    .line 24
    .line 25
    check-cast v2, Ljava/lang/String;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 v2, 0x0

    .line 29
    :goto_0
    const/16 v7, 0x30

    .line 30
    .line 31
    const/4 v9, 0x1

    .line 32
    const-string v10, "layout"

    .line 33
    .line 34
    const/4 v11, -0x1

    .line 35
    if-eqz p5, :cond_7

    .line 36
    .line 37
    if-eqz v2, :cond_7

    .line 38
    .line 39
    invoke-virtual {v2, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    if-eqz v5, :cond_7

    .line 44
    .line 45
    const/16 v5, 0x5f

    .line 46
    .line 47
    invoke-virtual {v2, v5}, Ljava/lang/String;->lastIndexOf(I)I

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    if-lez v5, :cond_b

    .line 52
    .line 53
    add-int/2addr v5, v9

    .line 54
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 55
    .line 56
    .line 57
    move-result v12

    .line 58
    if-ne v12, v5, :cond_2

    .line 59
    .line 60
    goto :goto_5

    .line 61
    :cond_2
    move v13, v5

    .line 62
    :goto_1
    if-ge v13, v12, :cond_4

    .line 63
    .line 64
    invoke-virtual {v2, v13}, Ljava/lang/String;->charAt(I)C

    .line 65
    .line 66
    .line 67
    move-result v14

    .line 68
    invoke-static {v14}, Ljava/lang/Character;->isDigit(C)Z

    .line 69
    .line 70
    .line 71
    move-result v14

    .line 72
    if-nez v14, :cond_3

    .line 73
    .line 74
    goto :goto_5

    .line 75
    :cond_3
    add-int/lit8 v13, v13, 0x1

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_4
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 79
    .line 80
    .line 81
    move-result v12

    .line 82
    const/4 v13, 0x0

    .line 83
    :goto_2
    if-ge v5, v12, :cond_5

    .line 84
    .line 85
    mul-int/lit8 v13, v13, 0xa

    .line 86
    .line 87
    invoke-virtual {v2, v5}, Ljava/lang/String;->charAt(I)C

    .line 88
    .line 89
    .line 90
    move-result v14

    .line 91
    sub-int/2addr v14, v7

    .line 92
    add-int/2addr v13, v14

    .line 93
    add-int/lit8 v5, v5, 0x1

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_5
    aget-object v2, p2, v13

    .line 97
    .line 98
    if-nez v2, :cond_6

    .line 99
    .line 100
    aput-object v1, p2, v13

    .line 101
    .line 102
    :cond_6
    if-nez v3, :cond_a

    .line 103
    .line 104
    goto :goto_4

    .line 105
    :cond_7
    if-eqz v2, :cond_b

    .line 106
    .line 107
    const-string v5, "binding_"

    .line 108
    .line 109
    invoke-virtual {v2, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 110
    .line 111
    .line 112
    move-result v5

    .line 113
    if-eqz v5, :cond_b

    .line 114
    .line 115
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 116
    .line 117
    .line 118
    move-result v5

    .line 119
    const/16 v12, 0x8

    .line 120
    .line 121
    const/4 v13, 0x0

    .line 122
    :goto_3
    if-ge v12, v5, :cond_8

    .line 123
    .line 124
    mul-int/lit8 v13, v13, 0xa

    .line 125
    .line 126
    invoke-virtual {v2, v12}, Ljava/lang/String;->charAt(I)C

    .line 127
    .line 128
    .line 129
    move-result v14

    .line 130
    sub-int/2addr v14, v7

    .line 131
    add-int/2addr v13, v14

    .line 132
    add-int/lit8 v12, v12, 0x1

    .line 133
    .line 134
    goto :goto_3

    .line 135
    :cond_8
    aget-object v2, p2, v13

    .line 136
    .line 137
    if-nez v2, :cond_9

    .line 138
    .line 139
    aput-object v1, p2, v13

    .line 140
    .line 141
    :cond_9
    if-nez v3, :cond_a

    .line 142
    .line 143
    :goto_4
    move v13, v11

    .line 144
    :cond_a
    move v2, v9

    .line 145
    goto :goto_6

    .line 146
    :cond_b
    :goto_5
    move v13, v11

    .line 147
    const/4 v2, 0x0

    .line 148
    :goto_6
    if-nez v2, :cond_c

    .line 149
    .line 150
    invoke-virtual {v1}, Landroid/view/View;->getId()I

    .line 151
    .line 152
    .line 153
    move-result v2

    .line 154
    if-lez v2, :cond_c

    .line 155
    .line 156
    if-eqz v4, :cond_c

    .line 157
    .line 158
    invoke-virtual {v4, v2, v11}, Landroid/util/SparseIntArray;->get(II)I

    .line 159
    .line 160
    .line 161
    move-result v2

    .line 162
    if-ltz v2, :cond_c

    .line 163
    .line 164
    aget-object v5, p2, v2

    .line 165
    .line 166
    if-nez v5, :cond_c

    .line 167
    .line 168
    aput-object v1, p2, v2

    .line 169
    .line 170
    :cond_c
    instance-of v2, v1, Landroid/view/ViewGroup;

    .line 171
    .line 172
    if-eqz v2, :cond_1b

    .line 173
    .line 174
    move-object v12, v1

    .line 175
    check-cast v12, Landroid/view/ViewGroup;

    .line 176
    .line 177
    invoke-virtual {v12}, Landroid/view/ViewGroup;->getChildCount()I

    .line 178
    .line 179
    .line 180
    move-result v14

    .line 181
    const/4 v1, 0x0

    .line 182
    const/4 v2, 0x0

    .line 183
    :goto_7
    if-ge v1, v14, :cond_1b

    .line 184
    .line 185
    invoke-virtual {v12, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 186
    .line 187
    .line 188
    move-result-object v5

    .line 189
    if-ltz v13, :cond_19

    .line 190
    .line 191
    invoke-virtual {v5}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v15

    .line 195
    instance-of v15, v15, Ljava/lang/String;

    .line 196
    .line 197
    if-eqz v15, :cond_19

    .line 198
    .line 199
    invoke-virtual {v5}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v15

    .line 203
    check-cast v15, Ljava/lang/String;

    .line 204
    .line 205
    const-string v6, "_0"

    .line 206
    .line 207
    invoke-virtual {v15, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 208
    .line 209
    .line 210
    move-result v6

    .line 211
    if-eqz v6, :cond_19

    .line 212
    .line 213
    invoke-virtual {v15, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 214
    .line 215
    .line 216
    move-result v6

    .line 217
    if-eqz v6, :cond_19

    .line 218
    .line 219
    const/16 v6, 0x2f

    .line 220
    .line 221
    invoke-virtual {v15, v6}, Ljava/lang/String;->indexOf(I)I

    .line 222
    .line 223
    .line 224
    move-result v16

    .line 225
    if-lez v16, :cond_19

    .line 226
    .line 227
    invoke-virtual {v15, v6}, Ljava/lang/String;->indexOf(I)I

    .line 228
    .line 229
    .line 230
    move-result v6

    .line 231
    add-int/2addr v6, v9

    .line 232
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    .line 233
    .line 234
    .line 235
    move-result v16

    .line 236
    add-int/lit8 v11, v16, -0x2

    .line 237
    .line 238
    invoke-virtual {v15, v6, v11}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 239
    .line 240
    .line 241
    move-result-object v6

    .line 242
    iget-object v11, v3, Landroidx/databinding/ViewDataBinding$f;->a:[[Ljava/lang/String;

    .line 243
    .line 244
    aget-object v11, v11, v13

    .line 245
    .line 246
    array-length v15, v11

    .line 247
    move v7, v2

    .line 248
    :goto_8
    if-ge v7, v15, :cond_e

    .line 249
    .line 250
    aget-object v8, v11, v7

    .line 251
    .line 252
    invoke-static {v6, v8}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 253
    .line 254
    .line 255
    move-result v8

    .line 256
    if-eqz v8, :cond_d

    .line 257
    .line 258
    goto :goto_9

    .line 259
    :cond_d
    add-int/lit8 v7, v7, 0x1

    .line 260
    .line 261
    goto :goto_8

    .line 262
    :cond_e
    const/4 v7, -0x1

    .line 263
    :goto_9
    if-ltz v7, :cond_19

    .line 264
    .line 265
    add-int/lit8 v2, v7, 0x1

    .line 266
    .line 267
    iget-object v6, v3, Landroidx/databinding/ViewDataBinding$f;->b:[[I

    .line 268
    .line 269
    aget-object v6, v6, v13

    .line 270
    .line 271
    aget v6, v6, v7

    .line 272
    .line 273
    iget-object v8, v3, Landroidx/databinding/ViewDataBinding$f;->c:[[I

    .line 274
    .line 275
    aget-object v8, v8, v13

    .line 276
    .line 277
    aget v7, v8, v7

    .line 278
    .line 279
    invoke-virtual {v12, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 280
    .line 281
    .line 282
    move-result-object v8

    .line 283
    invoke-virtual {v8}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 284
    .line 285
    .line 286
    move-result-object v8

    .line 287
    check-cast v8, Ljava/lang/String;

    .line 288
    .line 289
    const/4 v11, 0x0

    .line 290
    invoke-static {v9, v11, v8}, LJ3/F;->c(IILjava/lang/String;)Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v15

    .line 294
    move/from16 v17, v9

    .line 295
    .line 296
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    .line 297
    .line 298
    .line 299
    move-result v9

    .line 300
    invoke-virtual {v12}, Landroid/view/ViewGroup;->getChildCount()I

    .line 301
    .line 302
    .line 303
    move-result v11

    .line 304
    add-int/lit8 v18, v1, 0x1

    .line 305
    .line 306
    move v3, v1

    .line 307
    move/from16 p5, v2

    .line 308
    .line 309
    move/from16 v2, v18

    .line 310
    .line 311
    :goto_a
    if-ge v2, v11, :cond_16

    .line 312
    .line 313
    invoke-virtual {v12, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 314
    .line 315
    .line 316
    move-result-object v18

    .line 317
    move/from16 v19, v2

    .line 318
    .line 319
    invoke-virtual/range {v18 .. v18}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 320
    .line 321
    .line 322
    move-result-object v2

    .line 323
    instance-of v2, v2, Ljava/lang/String;

    .line 324
    .line 325
    if-eqz v2, :cond_f

    .line 326
    .line 327
    invoke-virtual/range {v18 .. v18}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v2

    .line 331
    check-cast v2, Ljava/lang/String;

    .line 332
    .line 333
    goto :goto_b

    .line 334
    :cond_f
    const/4 v2, 0x0

    .line 335
    :goto_b
    if-eqz v2, :cond_15

    .line 336
    .line 337
    invoke-virtual {v2, v15}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 338
    .line 339
    .line 340
    move-result v18

    .line 341
    if-eqz v18, :cond_15

    .line 342
    .line 343
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 344
    .line 345
    .line 346
    move-result v4

    .line 347
    move/from16 v18, v6

    .line 348
    .line 349
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 350
    .line 351
    .line 352
    move-result v6

    .line 353
    if-ne v4, v6, :cond_10

    .line 354
    .line 355
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 356
    .line 357
    .line 358
    move-result v4

    .line 359
    add-int/lit8 v4, v4, -0x1

    .line 360
    .line 361
    invoke-virtual {v2, v4}, Ljava/lang/String;->charAt(I)C

    .line 362
    .line 363
    .line 364
    move-result v4

    .line 365
    const/16 v6, 0x30

    .line 366
    .line 367
    if-ne v4, v6, :cond_11

    .line 368
    .line 369
    goto :goto_e

    .line 370
    :cond_10
    const/16 v6, 0x30

    .line 371
    .line 372
    :cond_11
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 373
    .line 374
    .line 375
    move-result v4

    .line 376
    if-ne v4, v9, :cond_12

    .line 377
    .line 378
    goto :goto_d

    .line 379
    :cond_12
    move v6, v9

    .line 380
    :goto_c
    if-ge v6, v4, :cond_14

    .line 381
    .line 382
    invoke-virtual {v2, v6}, Ljava/lang/String;->charAt(I)C

    .line 383
    .line 384
    .line 385
    move-result v20

    .line 386
    invoke-static/range {v20 .. v20}, Ljava/lang/Character;->isDigit(C)Z

    .line 387
    .line 388
    .line 389
    move-result v20

    .line 390
    if-nez v20, :cond_13

    .line 391
    .line 392
    goto :goto_d

    .line 393
    :cond_13
    add-int/lit8 v6, v6, 0x1

    .line 394
    .line 395
    goto :goto_c

    .line 396
    :cond_14
    move/from16 v3, v19

    .line 397
    .line 398
    goto :goto_d

    .line 399
    :cond_15
    move/from16 v18, v6

    .line 400
    .line 401
    :goto_d
    add-int/lit8 v2, v19, 0x1

    .line 402
    .line 403
    move-object/from16 v4, p4

    .line 404
    .line 405
    move/from16 v6, v18

    .line 406
    .line 407
    goto :goto_a

    .line 408
    :cond_16
    move/from16 v18, v6

    .line 409
    .line 410
    :goto_e
    if-ne v3, v1, :cond_17

    .line 411
    .line 412
    sget-object v2, Landroidx/databinding/g;->a:Landroidx/databinding/DataBinderMapperImpl;

    .line 413
    .line 414
    invoke-virtual {v2, v0, v5, v7}, Landroidx/databinding/MergedDataBinderMapper;->getDataBinder(Landroidx/databinding/f;Landroid/view/View;I)Landroidx/databinding/ViewDataBinding;

    .line 415
    .line 416
    .line 417
    move-result-object v2

    .line 418
    aput-object v2, p2, v18

    .line 419
    .line 420
    :goto_f
    move/from16 v7, p5

    .line 421
    .line 422
    move v6, v1

    .line 423
    move/from16 v1, v17

    .line 424
    .line 425
    goto :goto_11

    .line 426
    :cond_17
    sub-int/2addr v3, v1

    .line 427
    add-int/lit8 v2, v3, 0x1

    .line 428
    .line 429
    new-array v4, v2, [Landroid/view/View;

    .line 430
    .line 431
    const/4 v6, 0x0

    .line 432
    :goto_10
    if-ge v6, v2, :cond_18

    .line 433
    .line 434
    add-int v8, v1, v6

    .line 435
    .line 436
    invoke-virtual {v12, v8}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 437
    .line 438
    .line 439
    move-result-object v8

    .line 440
    aput-object v8, v4, v6

    .line 441
    .line 442
    add-int/lit8 v6, v6, 0x1

    .line 443
    .line 444
    goto :goto_10

    .line 445
    :cond_18
    sget-object v2, Landroidx/databinding/g;->a:Landroidx/databinding/DataBinderMapperImpl;

    .line 446
    .line 447
    invoke-virtual {v2, v0, v4, v7}, Landroidx/databinding/MergedDataBinderMapper;->getDataBinder(Landroidx/databinding/f;[Landroid/view/View;I)Landroidx/databinding/ViewDataBinding;

    .line 448
    .line 449
    .line 450
    move-result-object v2

    .line 451
    aput-object v2, p2, v18

    .line 452
    .line 453
    add-int/2addr v1, v3

    .line 454
    goto :goto_f

    .line 455
    :cond_19
    move/from16 v17, v9

    .line 456
    .line 457
    move v6, v1

    .line 458
    move v7, v2

    .line 459
    const/4 v1, 0x0

    .line 460
    :goto_11
    if-nez v1, :cond_1a

    .line 461
    .line 462
    move-object v1, v5

    .line 463
    const/4 v5, 0x0

    .line 464
    move-object/from16 v2, p2

    .line 465
    .line 466
    move-object/from16 v3, p3

    .line 467
    .line 468
    move-object/from16 v4, p4

    .line 469
    .line 470
    invoke-static/range {v0 .. v5}, Landroidx/databinding/ViewDataBinding;->z(Landroidx/databinding/f;Landroid/view/View;[Ljava/lang/Object;Landroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;Z)V

    .line 471
    .line 472
    .line 473
    :cond_1a
    add-int/lit8 v1, v6, 0x1

    .line 474
    .line 475
    move-object/from16 v0, p0

    .line 476
    .line 477
    move-object/from16 v3, p3

    .line 478
    .line 479
    move-object/from16 v4, p4

    .line 480
    .line 481
    move v2, v7

    .line 482
    move/from16 v9, v17

    .line 483
    .line 484
    const/16 v7, 0x30

    .line 485
    .line 486
    const/4 v11, -0x1

    .line 487
    goto/16 :goto_7

    .line 488
    .line 489
    :cond_1b
    :goto_12
    return-void
.end method


# virtual methods
.method public abstract S(IILjava/lang/Object;)Z
.end method

.method public final a0(ILjava/lang/Object;Landroidx/databinding/d;)V
    .locals 2

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Landroidx/databinding/ViewDataBinding;->c:[Landroidx/databinding/q;

    .line 5
    .line 6
    aget-object v1, v0, p1

    .line 7
    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    sget-object v1, Landroidx/databinding/ViewDataBinding;->V:Ljava/lang/ref/ReferenceQueue;

    .line 11
    .line 12
    invoke-interface {p3, p0, p1, v1}, Landroidx/databinding/d;->a(Landroidx/databinding/ViewDataBinding;ILjava/lang/ref/ReferenceQueue;)Landroidx/databinding/q;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    aput-object v1, v0, p1

    .line 17
    .line 18
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->x:Landroidx/lifecycle/C;

    .line 19
    .line 20
    if-eqz p0, :cond_1

    .line 21
    .line 22
    iget-object p1, v1, Landroidx/databinding/q;->a:Landroidx/databinding/l;

    .line 23
    .line 24
    invoke-interface {p1, p0}, Landroidx/databinding/l;->setLifecycleOwner(Landroidx/lifecycle/C;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    invoke-virtual {v1}, Landroidx/databinding/q;->a()Z

    .line 28
    .line 29
    .line 30
    iput-object p2, v1, Landroidx/databinding/q;->c:Ljava/lang/Object;

    .line 31
    .line 32
    iget-object p0, v1, Landroidx/databinding/q;->a:Landroidx/databinding/l;

    .line 33
    .line 34
    invoke-interface {p0, p2}, Landroidx/databinding/l;->addListener(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final b0()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Landroidx/databinding/ViewDataBinding;->x:Landroidx/lifecycle/C;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroidx/lifecycle/u;->b()Landroidx/lifecycle/u$b;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v1, Landroidx/lifecycle/u$b;->STARTED:Landroidx/lifecycle/u$b;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroidx/lifecycle/u$b;->a(Landroidx/lifecycle/u$b;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    monitor-enter p0

    .line 31
    :try_start_0
    iget-boolean v0, p0, Landroidx/databinding/ViewDataBinding;->b:Z

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    monitor-exit p0

    .line 36
    return-void

    .line 37
    :catchall_0
    move-exception v0

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    const/4 v0, 0x1

    .line 40
    iput-boolean v0, p0, Landroidx/databinding/ViewDataBinding;->b:Z

    .line 41
    .line 42
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    sget-boolean v0, Landroidx/databinding/ViewDataBinding;->M:Z

    .line 44
    .line 45
    if-eqz v0, :cond_3

    .line 46
    .line 47
    iget-object v0, p0, Landroidx/databinding/ViewDataBinding;->g:Landroid/view/Choreographer;

    .line 48
    .line 49
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->h:Landroidx/databinding/o;

    .line 50
    .line 51
    invoke-virtual {v0, p0}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_3
    iget-object v0, p0, Landroidx/databinding/ViewDataBinding;->j:Landroid/os/Handler;

    .line 56
    .line 57
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->a:Landroidx/databinding/ViewDataBinding$e;

    .line 58
    .line 59
    invoke-virtual {v0, p0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 64
    throw v0
.end method

.method public g0(Landroidx/lifecycle/C;)V
    .locals 3

    .line 1
    instance-of v0, p1, Landroidx/fragment/app/o;

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/databinding/ViewDataBinding;->x:Landroidx/lifecycle/C;

    .line 4
    .line 5
    if-ne v0, p1, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-interface {v0}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Landroidx/databinding/ViewDataBinding;->y:Landroidx/databinding/ViewDataBinding$g;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 17
    .line 18
    .line 19
    :cond_1
    iput-object p1, p0, Landroidx/databinding/ViewDataBinding;->x:Landroidx/lifecycle/C;

    .line 20
    .line 21
    if-eqz p1, :cond_3

    .line 22
    .line 23
    iget-object v0, p0, Landroidx/databinding/ViewDataBinding;->y:Landroidx/databinding/ViewDataBinding$g;

    .line 24
    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    new-instance v0, Landroidx/databinding/ViewDataBinding$g;

    .line 28
    .line 29
    invoke-direct {v0, p0}, Landroidx/databinding/ViewDataBinding$g;-><init>(Landroidx/databinding/ViewDataBinding;)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Landroidx/databinding/ViewDataBinding;->y:Landroidx/databinding/ViewDataBinding$g;

    .line 33
    .line 34
    :cond_2
    invoke-interface {p1}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget-object v1, p0, Landroidx/databinding/ViewDataBinding;->y:Landroidx/databinding/ViewDataBinding$g;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    .line 41
    .line 42
    .line 43
    :cond_3
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->c:[Landroidx/databinding/q;

    .line 44
    .line 45
    array-length v0, p0

    .line 46
    const/4 v1, 0x0

    .line 47
    :goto_0
    if-ge v1, v0, :cond_5

    .line 48
    .line 49
    aget-object v2, p0, v1

    .line 50
    .line 51
    if-eqz v2, :cond_4

    .line 52
    .line 53
    iget-object v2, v2, Landroidx/databinding/q;->a:Landroidx/databinding/l;

    .line 54
    .line 55
    invoke-interface {v2, p1}, Landroidx/databinding/l;->setLifecycleOwner(Landroidx/lifecycle/C;)V

    .line 56
    .line 57
    .line 58
    :cond_4
    add-int/lit8 v1, v1, 0x1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_5
    :goto_1
    return-void
.end method

.method public final h0(Landroid/view/View;)V
    .locals 1

    .line 1
    const v0, 0x7f0a02dc

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final i0([Landroid/view/View;)V
    .locals 4

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, v0, :cond_0

    .line 4
    .line 5
    aget-object v2, p1, v1

    .line 6
    .line 7
    const v3, 0x7f0a02dc

    .line 8
    .line 9
    .line 10
    invoke-virtual {v2, v3, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    add-int/lit8 v1, v1, 0x1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return-void
.end method

.method public abstract j0(ILjava/lang/Object;)Z
.end method

.method public final k(Ljava/lang/Class;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    const-string v1, "Required DataBindingComponent is null in class "

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string p0, ". A BindingAdapter in "

    .line 25
    .line 26
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string p0, " is not static and requires an object to use, retrieved from the DataBindingComponent. If you don\'t use an inflation method taking a DataBindingComponent, use DataBindingUtil.setDefaultComponent or make all BindingAdapter methods static."

    .line 37
    .line 38
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p1
.end method

.method public final k0()V
    .locals 3

    .line 1
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->c:[Landroidx/databinding/q;

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    const/4 v1, 0x0

    .line 5
    :goto_0
    if-ge v1, v0, :cond_1

    .line 6
    .line 7
    aget-object v2, p0, v1

    .line 8
    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    invoke-virtual {v2}, Landroidx/databinding/q;->a()Z

    .line 12
    .line 13
    .line 14
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    return-void
.end method

.method public abstract l()V
.end method

.method public final m()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Landroidx/databinding/ViewDataBinding;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    return-void

    .line 16
    :cond_1
    const/4 v0, 0x1

    .line 17
    iput-boolean v0, p0, Landroidx/databinding/ViewDataBinding;->f:Z

    .line 18
    .line 19
    iget-object v1, p0, Landroidx/databinding/ViewDataBinding;->e:Landroidx/databinding/c;

    .line 20
    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    invoke-virtual {v1, p0, v0}, Landroidx/databinding/c;->c(Landroidx/databinding/a;I)V

    .line 24
    .line 25
    .line 26
    :cond_2
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->l()V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Landroidx/databinding/ViewDataBinding;->e:Landroidx/databinding/c;

    .line 30
    .line 31
    if-eqz v0, :cond_3

    .line 32
    .line 33
    const/4 v1, 0x3

    .line 34
    invoke-virtual {v0, p0, v1}, Landroidx/databinding/c;->c(Landroidx/databinding/a;I)V

    .line 35
    .line 36
    .line 37
    :cond_3
    const/4 v0, 0x0

    .line 38
    iput-boolean v0, p0, Landroidx/databinding/ViewDataBinding;->f:Z

    .line 39
    .line 40
    return-void
.end method

.method public final m0(ILandroidx/lifecycle/H;)V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/databinding/ViewDataBinding;->H:Z

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    :try_start_0
    sget-object v1, Landroidx/databinding/ViewDataBinding;->T:Landroidx/databinding/ViewDataBinding$b;

    .line 6
    .line 7
    if-nez p2, :cond_0

    .line 8
    .line 9
    iget-object p2, p0, Landroidx/databinding/ViewDataBinding;->c:[Landroidx/databinding/q;

    .line 10
    .line 11
    aget-object p1, p2, p1

    .line 12
    .line 13
    if-eqz p1, :cond_3

    .line 14
    .line 15
    invoke-virtual {p1}, Landroidx/databinding/q;->a()Z

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v2, p0, Landroidx/databinding/ViewDataBinding;->c:[Landroidx/databinding/q;

    .line 20
    .line 21
    aget-object v2, v2, p1

    .line 22
    .line 23
    if-nez v2, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0, p1, p2, v1}, Landroidx/databinding/ViewDataBinding;->a0(ILjava/lang/Object;Landroidx/databinding/d;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    iget-object v3, v2, Landroidx/databinding/q;->c:Ljava/lang/Object;

    .line 30
    .line 31
    if-ne v3, p2, :cond_2

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    invoke-virtual {v2}, Landroidx/databinding/q;->a()Z

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, p1, p2, v1}, Landroidx/databinding/ViewDataBinding;->a0(ILjava/lang/Object;Landroidx/databinding/d;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    .line 39
    .line 40
    :cond_3
    :goto_0
    iput-boolean v0, p0, Landroidx/databinding/ViewDataBinding;->H:Z

    .line 41
    .line 42
    return-void

    .line 43
    :catchall_0
    move-exception p1

    .line 44
    iput-boolean v0, p0, Landroidx/databinding/ViewDataBinding;->H:Z

    .line 45
    .line 46
    throw p1
.end method

.method public final n()V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final n0(ILandroidx/databinding/h;)V
    .locals 3

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->c:[Landroidx/databinding/q;

    .line 4
    .line 5
    aget-object p0, p0, p1

    .line 6
    .line 7
    if-eqz p0, :cond_2

    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/databinding/q;->a()Z

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v0, p0, Landroidx/databinding/ViewDataBinding;->c:[Landroidx/databinding/q;

    .line 14
    .line 15
    aget-object v0, v0, p1

    .line 16
    .line 17
    sget-object v1, Landroidx/databinding/ViewDataBinding;->Q:Landroidx/databinding/ViewDataBinding$a;

    .line 18
    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0, p1, p2, v1}, Landroidx/databinding/ViewDataBinding;->a0(ILjava/lang/Object;Landroidx/databinding/d;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    iget-object v2, v0, Landroidx/databinding/q;->c:Ljava/lang/Object;

    .line 26
    .line 27
    if-ne v2, p2, :cond_3

    .line 28
    .line 29
    :cond_2
    return-void

    .line 30
    :cond_3
    invoke-virtual {v0}, Landroidx/databinding/q;->a()Z

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, p1, p2, v1}, Landroidx/databinding/ViewDataBinding;->a0(ILjava/lang/Object;Landroidx/databinding/d;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public abstract v()Z
.end method

.method public abstract x()V
.end method
